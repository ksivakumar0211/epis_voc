/*********************************************************************
*
* File Name:				DetentionDetailsSBean.java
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

package model.vessel.transaction.detentionDetails;

import java.text.DecimalFormat;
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
import model.vessel.common.VesselInfoViewEBean;



/**
 * Session Bean implementation class DetentionDetailsSBean
 */
@Stateless
public class DetentionDetailsSBean implements DetentionDetailsSBeanRemote, DetentionDetailsSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    public DetentionDetailsSBean() {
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
				ArrayList detDtlList = (ArrayList)detHdrEBean.getDetentionDTL();
				
				////// For Toltal Time Duration:Validation Starts //////
					Double total=0.0;
					Double dtnTime=0.0;
				////// For Toltal Time Duration:Validation Ends://////
					
				for(int srl = 0;detDtlList != null && srl < detDtlList.size();srl++)
				{
					DetentionDetailsDtlEBean detDtlEBean = (DetentionDetailsDtlEBean)detDtlList.get(srl);

					String dtlSrlNo = Integer.toString(srl + 1);
					detDtlEBean.setDtn_id(detHdrEBean.getDtn_id());
					detDtlEBean.setSl_no(dtlSrlNo);
					detDtlEBean.setDel_flag("N");
					
					////// For Toltal Time Duration:Validation Starts //////
					DecimalFormat decim = new DecimalFormat("#.##");	
					if(detDtlEBean.getTotal_dtn_time().equals(""))
						dtnTime=0.0;
						else
							dtnTime =Double.parseDouble(decim.format(Double.parseDouble(detDtlEBean.getTotal_dtn_time())));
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
		.createQuery("SELECT max(dt.sl_no)+1 FROM DetentionDetailsDtlEBean dt WHERE dt.dtn_id=?1");
		query.setParameter(1, dtnId);
		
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
			ArrayList detDtlList = (ArrayList)detDtlHdrEBean.getDetentionDTL();
			
			////// For Toltal Time Duration:Validation Starts //////
				Double total=0.0;
				Double dtnTime=0.0;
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
						detDtlEBean.setSl_no(Integer.toString((maxdetDtlSrlNo)));
						/* Hard Code Start */
//						detDtlEBean.setCreated_by("A0001");
//						detDtlEBean.setCreated_on(new Date());
						/* Hard Code End */
						
					}
					////// For Toltal Time Duration:Validation Starts //////
					DecimalFormat decim = new DecimalFormat("#.##");	
					if(detDtlEBean.getTotal_dtn_time().equals(""))
						dtnTime=0.0;
						else
							dtnTime =Double.parseDouble(decim.format(Double.parseDouble(detDtlEBean.getTotal_dtn_time())));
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
								
				if(detailBeanName.equals("DetentionDetailsDtlEBean"))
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
		ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
		if(hl != null && !hl.isEmpty())
			detHdrEBean.setAgent_nm(hl.get(0).toString());
		
		String viewQuery="SELECT view FROM VesselInfoViewEBean view WHERE view.vessel_no=?1";
		Query viewQuery1 = em.createQuery(viewQuery);
		viewQuery1.setParameter(1, detHdrEBean.getVessel_no());
		ArrayList<Object> viewResultList = (ArrayList<Object>) viewQuery1.getResultList();
		
		if(viewResultList != null || !viewResultList.isEmpty())
		{
			VesselInfoViewEBean vslInfoViewEBean  = (VesselInfoViewEBean)viewResultList.get(0);
			
			String vesselName=vslInfoViewEBean.getVessel_name();
			String imoNo=vslInfoViewEBean.getImo_number();
			Date anchDt=vslInfoViewEBean.getAnchorage_dt();
			String mvMt=vslInfoViewEBean.getMt_mv();
			String vcn=vslInfoViewEBean.getCalinv_vcn();
			String vslTypeNm=vslInfoViewEBean.getVessel_typenm();
			String voyageNo=vslInfoViewEBean.getVoyage_number();
			
			detHdrEBean.setVslName(vesselName);
			detHdrEBean.setImoNumber(imoNo);
			detHdrEBean.setAnchorageDate_s(anchDt.toString());
			detHdrEBean.setMt_mv(mvMt);
			detHdrEBean.setCalinv_vcn(vcn);
			detHdrEBean.setVslTypeName(vslTypeNm);
			detHdrEBean.setVoyageNo(voyageNo);
		}
		
		if (detHdrEBean.getDetentionDTL() != null && !detHdrEBean.getDetentionDTL().isEmpty()) {
			ArrayList dtnDetail = new ArrayList();
			try {
				dtnDetail = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(
								detHdrEBean.getDetentionDTL(),
								DetentionDetailsDtlEBean.class.getName());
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
					Double diff = (double) difference / (3600 * 1000);
					System.out.println("Diff==" + diff);
					dtl.setTotal_dtn_time(Double.toString(diff));
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				/////////////////////For Date Validation/////////////////////
			}
		}
		return detHdrEBean;
	}
		
//--------------Start: Subhajit-----------------------------------------------------------------------	
	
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
	
Query query = em.createQuery("SELECT vslNo FROM VesselInfoViewEBean vslNo ORDER BY vslNo.vessel_no");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getVesselNameAndMTMVFlagAgentVcn
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				get Transient variable data for edit operation
	*
	********************************************************************/


	@Override
	public Object getVesselNameAndMTMVFlagAgentVcn(Object obj) 
	{
		
		String vesselno = (String)obj;
		String s="SELECT v.vessel_name,v.mt_mv,a.agent_nm,v.calinv_vcn "+
	            " FROM VesselInfoViewEBean v, AgentRegistrationEBean a " +
	            " WHERE v.party_cd=a.party_cd " +
	            " AND v.vessel_no=?1" ;
		Query query = em.createQuery(s);
		query.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			result[0]= result[0];
			Object flag=result[1];
			if(flag==null||flag.equals(""))
			{
				result[1]="...";
			}else
				if(flag.equals("V"))
				{
					result[1]="MV";
				}
				else
					if(flag.equals("T"))
					{
						result[1]="MV";
					}
			result[2]=result[2];
				
		}
		
		
		
		return resultList;
	}
	
	//--------------End: Subhajit-----------------------------------------------------------------------
	
	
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
		query.setParameter(1, obj);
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
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupService(Object obj) {
		String vesselno=(String)obj;
		Query query = em.createNativeQuery("Select b.SERVICE_DESC,a.SERV_REQ_ID, "+
									  "	a.SERV_REQ_AMENDMENT_NO,a.SERVICE_CD , to_char(a.START_DATE,'dd-MM-yyyy hh24:mi'), to_char(a.END_DATE,'dd-MM-yyyy hh24:mi')"+       
									  "	FROM  VS_TD_SERVICE_PLAN  a , VS_M_SERVICES b, VS_TH_SERVICE_PLAN c "+
									  "	WHERE  a.SERVICE_CD = b.SERVICE_CD "+
									  " AND  a.CALINV_VCN = c.CALINV_VCN "+
									  "	AND    c. VESSEL_NO = ?1 "+
									  "	AND  nvl(a.CANCEL_SERVICE_CD, 'N') = 'N' "+
									  "	AND    (a.SERV_REQ_ID, a. SERV_REQ_AMENDMENT_NO) in (Select  d.SERV_REQ_ID, "+
									  "	MAX(d. SERV_REQ_AMENDMENT_NO)    FROM  VS_TD_SERVICE_PLAN  d,  VS_TH_SERVICE_PLAN e "+
									  "	WHERE  d.CALINV_VCN = d.CALINV_VCN "+
									  "	AND    e.VESSEL_NO = ?1 "+
									  " AND  b.SERVICE_TYPE_CD in ('ST/4','ST/21','ST/8')"+
									  "	group by  d.SERV_REQ_ID)");
		
		query.setParameter(1, vesselno);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		ArrayList<DetentionDetailsDtlEBean> list = new ArrayList<DetentionDetailsDtlEBean>();
        for(int i=0;i<holder.size();i++){
			
	        DetentionDetailsDtlEBean ddEBean = new DetentionDetailsDtlEBean();
	        ddEBean=(DetentionDetailsDtlEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])holder.get(i),new String[]{"service_desc","serv_req_id","serv_req_amendment_no","service_cd","start_time_transient","end_time_transient",},DetentionDetailsDtlEBean.class.getName());
	
		    list.add(ddEBean);
		}
		
		return list;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getServiceAndDescSerReqIDSerAmnd()
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getServiceAndDescSerReqIDSerAmnd(Object obj) {
		
		String[]param=(String[])obj;
		String vesselno = param[0];
		String startdate=(String)param[1];
		String enddate=(String)param[2];
		
		String s="Select  a.SERVICE_CD, b.SERVICE_DESC,a.SERV_REQ_ID, "+
				"	a.SERV_REQ_AMENDMENT_NO  "+      
				"	FROM      VS_TD_SERVICE_PLAN  a , VS_M_SERVICES b, VS_TH_SERVICE_PLAN c "+
				"	WHERE  a.SERVICE_CD = b.SERVICE_CD "+
				"	AND  a.CALINV_VCN = c.CALINV_VCN "+
				"	AND    c. VESSEL_NO = ?1 "+
				"	AND to_char(a.START_DATE,'dd-MM-yyyy HH24:mi')=?2 "+
				"	AND to_char(a.END_DATE,'dd-MM-yyyy HH24:mi')=?3 "+
				"	AND  nvl(a.CANCEL_SERVICE_CD, 'N') = 'N' "+
				"	AND    (a.SERV_REQ_ID, a. SERV_REQ_AMENDMENT_NO) in (Select  d.SERV_REQ_ID, "+
				"	MAX(d. SERV_REQ_AMENDMENT_NO)    FROM  VS_TD_SERVICE_PLAN  d,  VS_TH_SERVICE_PLAN e "+
				"	WHERE  d.CALINV_VCN = d.CALINV_VCN "+
				"	AND    e.VESSEL_NO = ?1 "+
				"	group by  d.SERV_REQ_ID) " ;
		Query query = em.createNativeQuery(s);
		query.setParameter(1, vesselno);
		query.setParameter(2, startdate);
		query.setParameter(3, enddate);
		
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			
		return resultList;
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
		
		Query query = em.createQuery(" SELECT d.vessel_no,v.vessel_name,a.agent_nm,d.total_dtn_time,d.dtn_id,d.party_code "+	
						 " FROM DetentionDetailsHdrEBean d,AgentRegistrationEBean a,VesselInfoViewEBean v "+
						 " WHERE UPPER(d.vessel_no) LIKE ?1 "+
						 " AND UPPER(v.vessel_name) LIKE ?2 "+
						 " AND UPPER(a.agent_nm) LIKE ?3 "+
						 " AND d.total_dtn_time LIKE ?4 "+
						 " AND d.vessel_no=v.vessel_no "+
						 " AND d.party_code=a.party_cd "+
						 " ORDER BY to_number(substr(d.vessel_no,7)) desc,d.dtn_id ");
		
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
