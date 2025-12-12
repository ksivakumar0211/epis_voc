/*********************************************************************
*
* File Name:				PreBerthingDetentionSBean.java
* Date of Creation:		    26-JUL-2011
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.vessel.transaction.preBerthingDetention;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.transaction.detentionDetails.DetentionDetailsDtlEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsDtlPK;
import model.vessel.transaction.detentionDetails.DetentionDetailsHdrEBean;


/**
 * Session Bean implementation class PreBerthingDetentionSBean
 */
@Stateless
public class PreBerthingDetentionSBean implements PreBerthingDetentionSBeanRemote, PreBerthingDetentionSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    public PreBerthingDetentionSBean() {
        // TODO Auto-generated constructor stub
    }
    
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	
    	DetentionDetailsHdrEBean detHdrEBean = (DetentionDetailsHdrEBean) obj;

		try {
			
			String dtnId = ModelUtil.getMaxValPK("VS_TH_DETENTION","DTN_ID","DND/",10);
			
			detHdrEBean.setDtn_id(dtnId);
	
			detHdrEBean.setDel_flag("N");
						
			// Detail Starts
			
			if(detHdrEBean.getDetentionDTL() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detDtlList = (ArrayList)detHdrEBean.getDetentionDTL();
				
				////// For Toltal Time Duration:Validation Starts //////
					Double total=0.0;
				////// For Toltal Time Duration:Validation Ends://////
					
				for(int srl = 0;detDtlList != null && srl < detDtlList.size();srl++)
				{
					DetentionDetailsDtlEBean detDtlEBean = (DetentionDetailsDtlEBean)detDtlList.get(srl);

					String dtlSrlNo = Integer.toString(srl + 1);
					detDtlEBean.setDtn_id(detHdrEBean.getDtn_id());
					detDtlEBean.setSl_no(dtlSrlNo);
					detDtlEBean.setDel_flag("N");
					
					////// For Toltal Time Duration:Validation Starts //////
							
					Double dtnTime=Double.parseDouble(detDtlEBean.getTotal_dtn_time());
					total=total+dtnTime;
					
				}
					detHdrEBean.setTotal_dtn_time(Double.toString(total));
					
					////// For Toltal Time Duration:Validation Ends://////
			}
			em.persist(detHdrEBean);
			em.flush();
			
			return new String[] { "success",detHdrEBean.getDtn_id()};	
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
    
    /*********************************************************************
	*
	* Method Name:			getMaxDetentionDtlSrlNo
	* Date of Creation:		12-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Srl. No. as PK depending on Voyage Code.
	*
	********************************************************************/	
	
    private int getMaxDetentionDtlSrlNo(String dtnId)
    {
    	Query query = em
		.createQuery("SELECT max(dt.sl_no) FROM DetentionDetailsDtlEBean dt WHERE dt.dtn_id=?1");
		query.setParameter(1, dtnId);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.get(0) == null)
		{
			return (0);
		}
		else
		{			
			return Integer.parseInt(resultList.get(0).toString());
		}
    }
   
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		DetentionDetailsHdrEBean detDtlHdrEBean = (DetentionDetailsHdrEBean) obj;
		
		try{			
			String dtnId = detDtlHdrEBean.getDtn_id();
			
			detDtlHdrEBean.setDel_flag("N");
			
			//Details Starts
			@SuppressWarnings("rawtypes")
			ArrayList detDtlList = (ArrayList)detDtlHdrEBean.getDetentionDTL();
			
			////// For Toltal Time Duration:Validation Starts //////
				Double total=0.0;
			////// For Toltal Time Duration:Validation Ends://////
			
			if(detDtlList != null)
			{
				int maxdetDtlSrlNo = getMaxDetentionDtlSrlNo(dtnId);
			
				for(int srl = 0;detDtlList !=null && srl < detDtlList.size();srl++)
				{					
					DetentionDetailsDtlEBean detDtlEBean = (DetentionDetailsDtlEBean)detDtlList.get(srl);
					
					if(detDtlEBean.getDtn_id() == null || detDtlEBean.getDtn_id().equals(""))
					{					
						detDtlEBean.setDtn_id(dtnId);
						detDtlEBean.setSl_no(Integer.toString((++maxdetDtlSrlNo)));
						/* Hard Code Start */
//						detDtlEBean.setCreated_by("A0001");
//						detDtlEBean.setCreated_on(new Date());
						/* Hard Code End */
						
					}
					////// For Toltal Time Duration:Validation Starts //////
					
					Double dtnTime=Double.parseDouble(detDtlEBean.getTotal_dtn_time());
					total=total+dtnTime;
					////// For Toltal Time Duration:Validation Ends://////
										
				}// end of for loop.
			
					////// For Toltal Time Duration:Validation Starts //////
					
					detDtlHdrEBean.setTotal_dtn_time(Double.toString(total));
					
					////// For Toltal Time Duration:Validation Ends://////
				
			}// end of if block.
			
			em.merge(detDtlHdrEBean);
			em.flush();

			return new String[] { "success", dtnId};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try {
			if(((String[])obj).length == 1)
			{
				DetentionDetailsHdrEBean detHdrEBean = em.find(DetentionDetailsHdrEBean.class, ((String[])obj)[0]);
				if(detHdrEBean != null)
				{
				  em.remove(detHdrEBean);
				}
			 }
			else if(((String[])obj).length == 3)
			{
				String detailBeanName = ((String[])obj)[2];
								
				if(detailBeanName.equals("PreBerthingDetentionEBean"))
				{
					DetentionDetailsDtlEBean detDtlEBean = em.find(DetentionDetailsDtlEBean.class,new DetentionDetailsDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1])
		                                            );
	  				if(detDtlEBean != null)
	  				{
	  					em.remove(detDtlEBean);
	  				}
				}
			}// end of outer most if-else block
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
//		String 	q="select a.vessel_no, d.vessel_name, e.agent_nm, a.total_dtn_time,a.dtn_id "+
//				"from DetentionDetailsHdrEBean a, "+
//				"VesselNoEBean b, "+
//				"CALINVEBean c, "+
//				"VesselProfileEBean d  , "+
//				"AgentRegistrationEBean e   "+
//				"where   b.flg_sail_out != 'Y' "+
//				"and a.vessel_no = b.vessel_no  "+
//				"and b.calinv_vcn = c.calinv_vcn "+
//				"and c.imo_number = d.imo_number "+
//				"and e.party_cd = a.party_code  "+
//				"order by a.vessel_no desc ";
//		
//		Query query = em.createQuery(q);
//		
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//		ArrayList<Object> newList=new ArrayList<Object>();
//		for(int i=0;i<resultList.size();i++)
//		{
//			Object[] ob=(Object[]) resultList.get(i);
//			DetentionDetailsHdrEBean d=new DetentionDetailsHdrEBean();
//			d.setVessel_no(ob[0].toString());
//			d.setVessel_name(ob[1].toString());
//			d.setAgent_nm(ob[2].toString());
//			d.setTotal_dtn_time(ob[3].toString());
//			d.setDtn_id(ob[4].toString());
//			newList.add(d);
//		}
//		
//		return newList;
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		DetentionDetailsHdrEBean detHdrEBean = new DetentionDetailsHdrEBean();
		detHdrEBean = em.find(DetentionDetailsHdrEBean.class, (String) obj);
		
		ModelUtil.loadData(detHdrEBean.getDetentionDTL());
		
		String q="SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
		Query qu=em.createQuery(q);
		qu.setParameter(1, detHdrEBean.getParty_code());
		@SuppressWarnings("unchecked")
		ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
		if(hl.get(0) != null)
			detHdrEBean.setAgent_nm(hl.get(0).toString());
		
		/** added by Prosenjit on 05.11.2012 **/
		String q1="SELECT v.calinv_vcn FROM VesselInfoViewEBean v WHERE v.vessel_no=?1";	
		Query qu1=em.createQuery(q1);		
		qu1.setParameter(1, detHdrEBean.getVessel_no());
		@SuppressWarnings("unchecked")
		ArrayList<Object> h2= (ArrayList<Object>) qu1.getResultList();
//		if(h1 != null && !h1.isEmpty())
		if(hl.get(0) != null)
			detHdrEBean.setVcn(h2.get(0).toString());
		
		String q2="SELECT v.imo_number FROM VesselInfoViewEBean v WHERE v.vessel_no=?1";		
		Query qu2=em.createQuery(q2);
		qu2.setParameter(1, detHdrEBean.getVessel_no());
		@SuppressWarnings("unchecked")
		ArrayList<Object> h3= (ArrayList<Object>) qu2.getResultList();
//		if(h2 != null && !h2.isEmpty())
		if(h3.get(0) != null)
			detHdrEBean.setImoNumber(h3.get(0).toString());
		
		String q3="SELECT v.vessel_typenm FROM VesselInfoViewEBean v WHERE v.vessel_no=?1";		
		Query qu3=em.createQuery(q3);		
		qu3.setParameter(1, detHdrEBean.getVessel_no());
		@SuppressWarnings("unchecked")
		ArrayList<Object> h4= (ArrayList<Object>) qu3.getResultList();
//		if(h3 != null && !h3.isEmpty())
		if(h4.get(0) != null)
			detHdrEBean.setVslTypeName(h4.get(0).toString());
		
//		String q4="SELECT v.anchorage_dt FROM VesselInfoViewEBean v WHERE v.vessel_no=?1";		
//		Query qu4=em.createQuery(q4);
//		qu4.setParameter(1, detHdrEBean.getVessel_no());
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> h5= (ArrayList<Object>) qu4.getResultList();
//		if(h4 != null && !h4.isEmpty())
//		if(h5.get(0) != null)
//			detHdrEBean.setAnchorageDate_s(h5.get(0).toString());
		
		String q5="SELECT v.mt_mv FROM VesselInfoViewEBean v WHERE v.vessel_no=?1";		
		Query qu5=em.createQuery(q5);		
		qu5.setParameter(1, detHdrEBean.getVessel_no());
		@SuppressWarnings("unchecked")
		ArrayList<Object> h6= (ArrayList<Object>) qu5.getResultList();
//		if(h5 != null && !h5.isEmpty())
		if(h6.get(0) != null)
			detHdrEBean.setMt_mv(h6.get(0).toString());
		
		String q6="SELECT v.vessel_name FROM VesselInfoViewEBean v WHERE v.vessel_no=?1";		
		Query qu6=em.createQuery(q6);		
		qu6.setParameter(1, detHdrEBean.getVessel_no());
		@SuppressWarnings("unchecked")
		ArrayList<Object> h7= (ArrayList<Object>) qu6.getResultList();
//		if(h6 != null && !h6.isEmpty())
		if(h7.get(0) != null)
			detHdrEBean.setVslName(h7.get(0).toString());
		
		
		/** end by Prosenjit on 05.11.2012 **/
		
		
		if (detHdrEBean.getDetentionDTL() != null && !detHdrEBean.getDetentionDTL().isEmpty()) {
			@SuppressWarnings("rawtypes")
			ArrayList dtnDetail = new ArrayList();
			try {
				dtnDetail = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(detHdrEBean.getDetentionDTL(),DetentionDetailsDtlEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			for (int i = 0; i < dtnDetail.size(); i++) {
				DetentionDetailsDtlEBean dtl = (DetentionDetailsDtlEBean) dtnDetail.get(i);
				
				String fromDateString = dtl.getStart_time_s();
				String toDateString = dtl.getEnd_time_s();
				/////////////////////For Date Validation/////////////////////
				SimpleDateFormat format = new SimpleDateFormat(
						"dd-MM-yyyy HH:mm");
				try {
						Date date1 = format.parse(fromDateString);
						Date date2 = format.parse(toDateString);
						long difference = date2.getTime() - date1.getTime();
						
						long diffSec = (long) difference / 1000;
						long diffMin = (long) diffSec / 60;
						
						int hr=(int) (diffMin/60);
						int min=(int) (diffMin%60);
						
						String hour =  ((hr < 10) ? "0"+hr : hr).toString();
						String minute = ((min < 10) ? "0"+min : min).toString();
						
						String dtnDurationWords=hour+":"+minute;
						
						dtl.setTotalDtnTimeDisplay(dtnDurationWords.toString());
						dtl.setTotal_dtn_time(Long.toString(diffMin));
					
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				/////////////////////For Date Validation/////////////////////
			}
		}
		return detHdrEBean;
	}
		
	
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupVslNo(Object obj)
	{
		Object[] param=(Object[]) obj;
		
		Query query = em.createQuery("SELECT vslNo FROM VesselInfoViewEBean vslNo " +
				" Where NVL(vslNo.zone_id,'ZONE/1') = '"+param[1]+"' "+
				" AND vslno.anchorage_dt IS NOT NULL "+
//				" AND vslno.sailed_dt IS NULL "+
				" and vslno.vessel_no not in (select distinct dtn.vessel_no from DetentionDetailsHdrEBean dtn ) "+
				" ORDER BY vslno.vessel_no desc ");
//				" ORDER BY vslNo.vessel_no ");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			lookupDetention
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupDetention(Object obj) {
		
		Query query = em.createQuery("SELECT d FROM DetentionEBean d WHERE d.del_flag='N' AND d.service_cd=?1 ORDER BY d.dtn_detail ");
		query.setParameter(1, "S/81");
		//query.setParameter(1, obj);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}


	
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/
	
	@Override
	public Object lookupService(Object obj) {
		
		Query query = em.createQuery("SELECT serv FROM ServiceEBean serv WHERE serv.del_flag='N' ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String vslNo = (String)ob[0];
		String vesselName = (String)ob[1];
		String agNM = (String)ob[2];
		String totalDtnTime = (String)ob[3];
		
		vslNo = "%" + (String)ob[0].toUpperCase() + "%";
		vesselName = "%" + (String)ob[1].toUpperCase() + "%";
		agNM  = "%" + (String)ob[2].toUpperCase() + "%";
		totalDtnTime = "%" + (String)ob[3].toUpperCase() + "%";
		
		String zoneId=ob[5].toString();
				
		Query query = em.createQuery(" SELECT d.vessel_no,v.vessel_name,a.agent_nm,d.total_dtn_time,d.dtn_id,d.party_code "+	
						 " FROM DetentionDetailsHdrEBean d,AgentRegistrationEBean a,VesselInfoViewEBean v "+
						 " WHERE UPPER(d.vessel_no) LIKE ?1 "+
						 " AND UPPER(v.vessel_name) LIKE ?2 "+
						 " AND UPPER(a.agent_nm) LIKE ?3 "+
						 " AND d.total_dtn_time LIKE ?4 "+
						 " AND d.vessel_no=v.vessel_no "+
						 " AND d.party_code=a.party_cd "+
						 " AND NVL(d.zone_id,'ZONE/1') = '"+zoneId+"'"+
						 " ORDER BY d.vessel_no desc,d.dtn_id ");
		
		query.setParameter(1, vslNo);
		query.setParameter(2, vesselName);
		query.setParameter(3, agNM);
		query.setParameter(4, totalDtnTime);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] data=(Object[]) resultList.get(i);
			DetentionDetailsHdrEBean d=new DetentionDetailsHdrEBean();
			
			d.setVessel_no(data[0].toString().toUpperCase());
			d.setVessel_name(data[1].toString().toUpperCase());
			d.setAgent_nm(data[2].toString().toUpperCase());
			d.setTotal_dtn_time(data[3].toString().toUpperCase());
			d.setDtn_id(data[4].toString());
			
			newList.add(d);
		}
		
		return newList;
		
		
	}

////////////////////////////Delete For Detail : Starts ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			deleteDetentionDetail
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete detail
	*
	********************************************************************/
	
	@Override
	public Object deleteDetentionDetail(Object obj) {
		try{
			String[] pk=(String[]) obj;
			DetentionDetailsDtlEBean detDetail=
					(DetentionDetailsDtlEBean) em.find(DetentionDetailsDtlEBean.class, 
							new DetentionDetailsDtlPK(pk[0],pk[1]));
			em.remove(detDetail);
			return new String[] {"success", pk[0]};
			}
		catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}

////////////////////////////Delete For Detail : Ends ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }

}
