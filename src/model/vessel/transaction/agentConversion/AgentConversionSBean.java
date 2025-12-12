/*********************************************************************
*
* File Name:				AgentConversionSBean.java
* Date of Creation:		    04-JUNE-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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


package model.vessel.transaction.agentConversion;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.calinv.CALINVEBean;
import model.portOperation.transaction.calinv.CALINVPk;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.vesselNo.VesselNoEBean;

/**
 * Session Bean implementation class AgentConversionSBean
 */
@Stateless
public class AgentConversionSBean implements AgentConversionSBeanRemote, AgentConversionSBeanLocal {

	@PersistenceContext
	EntityManager em;

   
    public AgentConversionSBean() {
    }

    /*********************************************************************
	*
	* Method Name:			getAllActiveVesselNumber
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		NA
	* Outputs:				Object
	* Purpose:				To retrieve all active vessel number.
	*
	********************************************************************/
      
	@Override
	public Object getAllActiveVesselNumber() {
		ArrayList<String> list=null;
		ArrayList<Object> listFinal=new ArrayList<Object>();
		
		//Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v  ORDER BY v.calinv_vcn ");
		/*Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v  where "+
				"v.calinv_vcn NOT IN (SELECT DISTINCT(cv.calinv_vcn) FROM CALINVEBean cv where cv.conv_type in ('VSL','AGT')) ORDER BY v.calinv_vcn ");
		*/
		Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v ORDER BY v.calinv_vcn ");
		
		Query query1 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
		//Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.imo_number=?1");
		Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
		//Query query3 = em.createQuery("	select t.descript FROM  TabDetPCSEBean t where t.tabtype=?1 and t.field_code=?2");
		
		
		Query query5 = em.createQuery("	select v FROM CALINVEBean v where v.calinv_amendment_number=?1 and v.calinv_vcn=?2");
		Query query6= em.createQuery("SELECT max(c.calinv_amendment_number)  FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
		
		Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
		

		
		try{
			
		  
		    list=(ArrayList<String>) query.getResultList();
		    
		    for(String calInv:list)
		    {
		    	query6.setParameter(1, calInv);
		    	List<Integer>  rec=query6.getResultList();
		    	
		    	query5.setParameter(1, rec.get(0));
		    	query5.setParameter(2, calInv);
		    	
		    	ArrayList<CALINVEBean> calinvEBean=(ArrayList<CALINVEBean>) query5.getResultList();
		    	CALINVEBean bean=calinvEBean.get(0);
		    	query1.setParameter(1,bean.getCalinv_vcn());
		    	//query1.setParameter(1,bean.getImo_number());
		    	query2.setParameter(1, bean.getPurpose_of_visit());
		    	
		    	ArrayList<VesselInfoViewEBean> vesselView=(ArrayList<VesselInfoViewEBean>) query1.getResultList();
		    	if(vesselView.size()>0)
		    	{
		    	bean.setVslName(vesselView.get(0).getVessel_name());
		    	bean.setVessel_number(vesselView.get(0).getVessel_no());
		    	bean.setVessel_type_name(vesselView.get(0).getVesselTypeNm());
		    	}
		    	
		    	
		    	ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
		    	if(descript.size()!=0)
		    	bean.setDescript(descript.get(0));
		    	else
		    		bean.setDescript("NA");
		    	
		    	query7.setParameter(1, bean.getVessel_type());
		    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
		    	if(vsl_type_name.size()>0)
		    		bean.setVessel_type_name(vsl_type_name.get(0));
		    	else
		    		bean.setVessel_type_name("NA");
		    	
		    	listFinal.add(bean);
		    	
	    }
}catch(Exception e)
{
	e.printStackTrace();
}
return listFinal;
	
	}
    
  
	
	//Priyanka added as per instruction of suvashish da @ 03.04.2013:starts //
	/*********************************************************************
	*
	* Method Name:			getAllActiveVesselNumber
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		NA
	* Outputs:				Object
	* Purpose:				To retrieve all active vessel number.
	*
	********************************************************************/
    
    
	@Override
	public Object getAllActiveVesselNumber(Object obj) {
		
		/* Achintya Start - 27082013 
		 * Type of Change: Block the following code (SQL) and re-write it for better performance 
		 * Reason for Change: Make this LOV faster, as instructed by Suvasis Da (Issue ID: VS22AUG13_0021) */
		
		/*ArrayList<String> list=null;
		ArrayList<Object> listFinal=new ArrayList<Object>();
		Object[] param=(Object[]) obj; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		//Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v  ORDER BY v.calinv_vcn ");
		Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v  where "+
				"v.calinv_vcn NOT IN (SELECT DISTINCT(cv.calinv_vcn) FROM CALINVEBean cv where cv.conv_type in ('VSL','AGT')) ORDER BY v.calinv_vcn ");
		
		Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v " +
				" WHERE NVL(v.zone_id,'ZONE/1') = '"+param[1]+"') " +  //Priyanka added as per instruction of suvashish da @ 03.04.2013//
				" ORDER BY v.vessel_no DESC ");
		
		Query query1 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1" +
				" AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"' "); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		
		//Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.imo_number=?1");
		Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
		//Query query3 = em.createQuery("	select t.descript FROM  TabDetPCSEBean t where t.tabtype=?1 and t.field_code=?2");
		
		
		Query query5 = em.createQuery("	select v FROM CALINVEBean v where v.calinv_amendment_number=?1 and v.calinv_vcn=?2" +
				" AND v.zone_id=NVL('"+param[1]+"','ZONE/1') "); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		Query query6= em.createQuery("SELECT max(c.calinv_amendment_number)  FROM CALINVEBean c WHERE c.calinv_vcn=?1 " +
				" AND c.zone_id=NVL('"+param[1]+"','ZONE/1') "); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		
		Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
		

		
		try{
			
		  
		    list=(ArrayList<String>) query.getResultList();
		    
		    for(String calInv:list)
		    {
		    	query6.setParameter(1, calInv);
		    	List<Integer>  rec=query6.getResultList();
		    	
		    	query5.setParameter(1, rec.get(0));
		    	query5.setParameter(2, calInv);
		    	
		    	ArrayList<CALINVEBean> calinvEBean=(ArrayList<CALINVEBean>) query5.getResultList();
		    	CALINVEBean bean=calinvEBean.get(0);
		    	query1.setParameter(1,bean.getCalinv_vcn());
		    	//query1.setParameter(1,bean.getImo_number());
		    	query2.setParameter(1, bean.getPurpose_of_visit());
		    	
		    	ArrayList<VesselInfoViewEBean> vesselView=(ArrayList<VesselInfoViewEBean>) query1.getResultList();
		    	if(vesselView.size()>0)
		    	{
		    	bean.setVslName(vesselView.get(0).getVessel_name());
		    	bean.setVessel_number(vesselView.get(0).getVessel_no());
		    	bean.setVessel_type_name(vesselView.get(0).getVesselTypeNm());
		    	}
		    	
		    	
		    	ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
		    	if(descript.size()!=0)
		    	bean.setDescript(descript.get(0));
		    	else
		    		bean.setDescript("NA");
		    	
		    	query7.setParameter(1, bean.getVessel_type());
		    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
		    	if(vsl_type_name.size()>0)
		    		bean.setVessel_type_name(vsl_type_name.get(0));
		    	else
		    		bean.setVessel_type_name("NA");
		    	
		    	listFinal.add(bean);
		    	
	    }
}catch(Exception e)
{
	e.printStackTrace();
}
return listFinal;*/
		
			//New Improved Data Fetching Technique-Starts from here
			
			/* Achintya Start - 10092013
			 * Type of Change:
			 * Reason for Change: */
		
//			Query query = em
//				.createNativeQuery("SELECT v.VESSEL_NO,v.VESSEL_NAME,y.CALINV_VCN,y.IMO_NUMBER,vt.VSL_TYPE_NAME,y.purpose_of_visit,t.DESCRIPT,a.AGENT_NM, y.AGENT_CODE "
//					+ " FROM ( "
//					+ "         SELECT c.CALINV_VCN, max(c.calinv_amendment_number) max_calinv_amendment_number, c.purpose_of_visit,c.vessel_type,c.IMO_NUMBER,c.AGENT_CODE "
//					+ "         FROM PO_T_CALINV_PCS c "
//					+ "         WHERE NVL(c.zone_id,'ZONE/1')=NVL(:p_zone_id,'ZONE/1') "
//					+ "         GROUP BY c.CALINV_VCN,c.purpose_of_visit,c.vessel_type,c.IMO_NUMBER,c.AGENT_CODE " 
//					+ "     ) y, VS_M_VESSELTYPE vt, VS_VSINFO_VW v, PO_MH_AGENT a ,PO_TABDET_8025_VW t "
//					+ " WHERE vt.VSL_TYPE_CD = y.VESSEL_TYPE "
//					+ " AND NVL(v.zone_id,'ZONE/1')=NVL(:p_zone_id,'ZONE/1') "
//					+ " AND y.CALINV_VCN = v.CALINV_VCN "
//					+ " AND a.PARTY_CD = y.AGENT_CODE "
//					+ " AND t.FIELD_CODE = y.purpose_of_visit "
//					+ " ORDER BY 1 DESC, 2 ");
		
			Query query = em
				.createNativeQuery(" SELECT v.VESSEL_NO,v.VESSEL_NAME,v.CALINV_VCN,v.IMO_NUMBER,v.VESSEL_TYPENM,c.PURPOSE_OF_VISIT,p.DESCRIPT,v.AGENT_NAME,v.PARTY_CD "
					+ " FROM VS_VSINFO_VW v, PO_T_CALINV_PCS c, PO_TABDET_8025_VW p "
					+ " where v.CALINV_VCN = c.CALINV_VCN "
					+ " and (v.CALINV_VCN, c.CALINV_AMENDMENT_NUMBER) in (select n.CALINV_VCN, max(n.CALINV_AMENDMENT_NUMBER) from PO_T_CALINV_PCS n group by "
					+ " n.CALINV_VCN )  "
					+ " and c.PURPOSE_OF_VISIT = p.FIELD_CODE "
					+ " AND nvl(v.ZONE_ID,'ZONE/1') = :p_zone_id "
					+ " order by 1 desc,2 ");			
			/* Achintya End - 10092013 */
			
			query.setParameter("p_zone_id", ((Object[]) obj)[1]);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			ArrayList<CALINVEBean> list = new ArrayList<CALINVEBean>();
			for(int ctr=0;ctr<resultList.size();ctr++) list.add((CALINVEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(ctr),new String[]{"vessel_number","vslName","calinv_vcn","imo_number","vessel_type_name","purpose_of_visit","descript","agentName","agent_code"},CALINVEBean.class.getName()));				
			return list;
			
			/* Achintya End - 27082013 */
	}
	
// Priyanka added as per instruction of suvashish da @ 03.04.2013:ends //

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update agent info in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
	
		VesselNoEBean  vesselNoEBean=new VesselNoEBean();
		CALINVEBean  voyageRegApprEBean = (CALINVEBean) obj;
		CALINVEBean calinveBean=(CALINVEBean) getByPK(new String[]{voyageRegApprEBean.getCalinv_vcn()	,"0"});
		try {
			if(voyageRegApprEBean.getStatus_flag().equalsIgnoreCase("N"))
			{
			//***********START VS_T_VESSEL_NUMBER*****************
			String vesselNumber = ModelUtil.getMaxValPK("VS_T_VESSEL_NUMBER","VESSEL_NO","VSNO/",10);
			vesselNoEBean.setVessel_no(vesselNumber);
			vesselNoEBean.setCalinv_vcn(voyageRegApprEBean.getCalinv_vcn());
			vesselNoEBean.setVoyage_number(voyageRegApprEBean.getVoyage_number());
			vesselNoEBean.setParty_cd(voyageRegApprEBean.getAgent_code());
			vesselNoEBean.setCreated_by(voyageRegApprEBean.getVessel_created_by());
			vesselNoEBean.setCreated_on(voyageRegApprEBean.getVessel_no_created_on());
			vesselNoEBean.setDel_flag("N");
			em.persist(vesselNoEBean);
			}
			//***********END VS_T_VESSEL_NUMBER*****************
			em.flush();
			voyageRegApprEBean.setCalinv_amendment_number("1");
			em.persist(voyageRegApprEBean);
			em.flush();
			calinveBean.setStatus_flag("N");
			em.merge(calinveBean);
			em.flush();
			return new String[] { "success",vesselNoEBean.getVessel_no()};
		} catch (Exception e) {
			
			em.getTransaction().rollback();
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CALINVEBean voyageRegApprEBean = (CALINVEBean) obj;
		
		VesselNoEBean vesselNoEBean=new VesselNoEBean();
		vesselNoEBean=em.find(VesselNoEBean.class,voyageRegApprEBean.getVessel_number());
		
		if(!(vesselNoEBean.getCalinv_vcn().equals(voyageRegApprEBean.getCalinv_vcn())))
		vesselNoEBean.setCalinv_vcn(voyageRegApprEBean.getCalinv_vcn());
		vesselNoEBean.setModified_by(voyageRegApprEBean.getModified_by());
		vesselNoEBean.setModified_on(voyageRegApprEBean.getModified_on());
		
				try {
					
					
					em.merge(vesselNoEBean);
					
					em.merge(voyageRegApprEBean);
					em.flush();
					return new String[] { "success",voyageRegApprEBean.getCalinv_vcn()};
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					return new String[] { "err", e.getMessage() };
				}//end of try-catch block.

		}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To show  a record from DataBase.
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		Query query = em
				.createQuery("SELECT max(c.calinv_amendment_number) "
						+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 and c.conv_type=?2 ");
		Query queryRec = em
				.createQuery("SELECT c "
						+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 and c.calinv_amendment_number=?2 and c.conv_type=?3 ORDER BY c.calinv_amendment_number DESC");
		
		ArrayList<Object> resultList = new ArrayList<Object>();
		Query query2=em.createQuery("select a.vessel_no from VesselNoEBean a");
		ArrayList<String> vesselNumberList=(ArrayList<String>) query2.getResultList();
		for(String vesselNumber:vesselNumberList)
		{
			Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.vessel_no=?1");
			query1.setParameter(1,vesselNumber);
			ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
			
			
			Query query3=em.createQuery("select a from CALINVEBean a,VesselNoEBean b where a.calinv_vcn=b.calinv_vcn  and b.vessel_no=?1");
			query3.setParameter(1,vesselNumber);
			ArrayList<CALINVEBean> voyageRegApprEBean=(ArrayList<CALINVEBean>) query3.getResultList();
			if(voyageRegApprEBean.size()>0)
			{
				String vcn=voyageRegApprEBean.get(0).getCalinv_vcn();
				query.setParameter(1, vcn);
				query.setParameter(2, "AGT");
				List<Integer>  rec=query.getResultList();
				
				queryRec.setParameter(1, vcn);
				queryRec.setParameter(2, rec);
				queryRec.setParameter(3, "AGT");
				System.out.println("VesselNumber::"+vesselNumber+"         VCN::"+vcn+"    MaxAm::"+rec);
				
				ArrayList<CALINVEBean> res=(ArrayList<CALINVEBean>)queryRec.getResultList();
				if(res.size()>0)
				{
			CALINVEBean voyageRegApprEBeanTemp= res.get(0);
			if(vesselName.size()==0)
			voyageRegApprEBeanTemp.setVessel_name("NA");
			else
			voyageRegApprEBeanTemp.setVessel_name(vesselName.get(0));
			
			voyageRegApprEBeanTemp.setVessel_number(vesselNumber);
			

			Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
			query7.setParameter(1, voyageRegApprEBeanTemp.getVessel_type());
	    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
	    	if(vsl_type_name.size()>0)
	    		voyageRegApprEBeanTemp.setVessel_type_name(vsl_type_name.get(0));
	    	else
	    		voyageRegApprEBeanTemp.setVessel_type_name("NA");
			
			resultList.add(voyageRegApprEBeanTemp);
			}}
		}
		

		return resultList;
	}

	 /*********************************************************************
		*
		* Method Name:			getEditRecordByPK
		* Date of Creation:		04-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		java.lang.String
		* Outputs:				Object
		* Purpose:				To retrieve CALINF info for Edit.
		*
		********************************************************************/
	@Override
	public Object getEditRecordByPK(String vesselNumber) {
		ArrayList<CALINVEBean> resultList = new ArrayList<CALINVEBean>();

		Query query1 = em.createQuery("select a.vessel_name from VesselProfileEBean a,"
				+" VesselNoEBean c,"
				+" CALINVEBean e,"
				+" CALINFHeaderEBean f"
				+" where  c.calinv_vcn =e.calinv_vcn" 
				+" and e.calinf_document_number=f.calinf_document_number"
				+" and e.calinf_amendment_number=f.calinf_amendment_number"
				+" and f.imo_number= a.imo_number"
				+" and c.vessel_no=?1");
				query1.setParameter(1,vesselNumber);
				
		ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
		
		Query query3=em.createQuery("select a from CALINVEBean a,VesselNoEBean b where a.calinv_vcn=b.calinv_vcn and a.voyage_number=b.voyage_number and a.agent_code=b.party_cd and b.vessel_no=?1");
		query3.setParameter(1,vesselNumber);
		ArrayList<CALINVEBean> voyageRegApprEBean=(ArrayList<CALINVEBean>) query3.getResultList();
		if(voyageRegApprEBean.size()>0)
		{
			CALINVEBean voyageRegApprEBeanTemp= voyageRegApprEBean.get(0);
		if(vesselName.size()==0)
		voyageRegApprEBeanTemp.setVessel_name("NA");
		else
		voyageRegApprEBeanTemp.setVessel_name(vesselName.get(0));
		
		voyageRegApprEBeanTemp.setVessel_number(vesselNumber);
		
		

		Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
		query7.setParameter(1, voyageRegApprEBeanTemp.getVessel_type());
    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
    	if(vsl_type_name.size()>0)
    		voyageRegApprEBeanTemp.setVessel_type_name(vsl_type_name.get(0));
    	else
    		voyageRegApprEBeanTemp.setVessel_type_name("NA");
		
		resultList.add(voyageRegApprEBeanTemp);
		}
		
		
		
		return resultList.get(0);
	}

    
  

	
	/*********************************************************************
	*
	* Method Name:			populateAgentCodeLookUp
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateAgentCodeLookUp(Object obj) {
		
		Query query = em
				.createQuery("SELECT a "
					+"FROM  AgentRegistrationEBean a ,AgentBankDetailsEBean b "
                    +"Where a.party_cd = b.party_cd and b.agent_category = 'ST' and a.del_flag=?1 and NVL(a.party_cd, ' ')!=?2 "
					+"order by a.cmb_srl_no");
		
		query.setParameter(1, "N");	
		query.setParameter(2, (String)obj);	
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();	
		
		return resultList;
	}
	
	

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		
		
		CALINVEBean bean = new CALINVEBean();
		String[] pkValArry=(String[])obj;
		bean = em.find(CALINVEBean.class,new CALINVPk(pkValArry[0],pkValArry[1]));
		
		
		
		Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
		Query query2 = em.createQuery("SELECT v.vessel_no FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
	    	query1.setParameter(1,bean.getCalinv_vcn());
	    	query2.setParameter(1,bean.getCalinv_vcn());
	    	ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
	    	if(vesselName.size()!=0)
	    	bean.setVslName(vesselName.get(0));
	    	else
	    		bean.setVslName("NA");
	    	
	    	ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
	    	if(descript.size()!=0)
	    	bean.setVessel_number(descript.get(0));
	    	else
	    		bean.setDescript("NA");
	    	

			Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
			query7.setParameter(1, bean.getVessel_type());
	    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
	    	if(vsl_type_name.size()>0)
	    		bean.setVessel_type_name(vsl_type_name.get(0));
	    	else
	    		bean.setVessel_type_name("NA");
	    	
	    	Query query8 = em.createQuery(" SELECT vc FROM AgentConvVwEBean vc WHERE vc.vsl_no = ?1 ");
			
			query8.setParameter(1, bean.getVessel_number());
			
			ArrayList<AgentConvVwEBean> vwList=(ArrayList<AgentConvVwEBean>) query8.getResultList();
	    	if(vwList.size()>0)
	    	{
	    		AgentConvVwEBean agConvVw=vwList.get(0);
	    		
	    		bean.setConvAgentCd(agConvVw.getPrev_agent_code());
	    		bean.setAgentName(agConvVw.getPrev_agent_name());
	    		
	    		bean.setAgent_code(agConvVw.getAgent_code());
	    		bean.setAgentName2(agConvVw.getAgent_name());
	      	
	    	}
					
		return bean;
	}
	

	/*********************************************************************
	*
	* Method Name:			getPreviousRecordByVcnAndAmendment
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.lang.String
	* Outputs:				Object
	* Purpose:				To retrieve record before update
	*
	********************************************************************/	
	
	@Override
	public Object getPreviousRecordByVcnAndAmendment(String vcnNo, String amn) {	
		
			ArrayList<Object> resultList = new ArrayList<Object>();
			Query query1 = em.createQuery("select c  from CALINVEBean c where c.calinv_vcn=?1 and c.calinv_amendment_number<=?2 and c.conv_type=?3 ORDER BY c.calinv_amendment_number DESC");		
				query1.setParameter(1, vcnNo);
				query1.setParameter(2, amn);
				query1.setParameter(3, "AGT");
			   
				ArrayList<CALINVEBean> result = (ArrayList<CALINVEBean>) query1.getResultList();
				Query query2 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
				for(CALINVEBean calinv:result)
				{
					
					
					query2.setParameter(1, calinv.getCalinv_vcn());
					ArrayList<VesselInfoViewEBean> vslView=(ArrayList<VesselInfoViewEBean>) query2.getResultList();
					
					if(vslView.size()>0)
					{
					calinv.setVessel_name(vslView.get(0).getVessel_name());
					calinv.setVessel_number(vslView.get(0).getVessel_no());
					}
					else
					{
						calinv.setVessel_name("NA");
						calinv.setVessel_number("NA");
					}
					

					Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
					query7.setParameter(1, calinv.getVessel_type());
			    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
			    	if(vsl_type_name.size()>0)
			    		calinv.setVessel_type_name(vsl_type_name.get(0));
			    	else
			    		calinv.setVessel_type_name("NA");
					
			    	Query query8 = em.createQuery(" SELECT vc FROM AgentConvVwEBean vc WHERE vc.vsl_no = ?1 ");
					
					query8.setParameter(1, calinv.getVessel_number());
					
					ArrayList<AgentConvVwEBean> vwList=(ArrayList<AgentConvVwEBean>) query8.getResultList();
			    	if(vwList.size()>0)
			    	{
			    		AgentConvVwEBean agConvVw=vwList.get(0);
			    		
			    		calinv.setConvAgentCd(agConvVw.getPrev_agent_code());
			    		calinv.setAgentName(agConvVw.getPrev_agent_name());
			    		
			    		calinv.setAgent_code(agConvVw.getAgent_code());
			    		calinv.setAgentName2(agConvVw.getAgent_name());
			      	
			    	}
			    	
					resultList.add(calinv);
					
				}
				
				
			   return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			getPreviousRecordByVcnForShowGrid
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.lang.String
	* Outputs:				Object
	* Purpose:				To retrieve record before update for data grid
	*
	********************************************************************/	
	
	@Override
	public Object getPreviousRecordByVcnForShowGrid(String vcn) {
		ArrayList<Object> resultList = new ArrayList<Object>();
		Query query = em
			.createQuery("SELECT max(c.calinv_amendment_number) "
					+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 and c.conv_type=?2");
		Query query1 = em.createQuery("select c  from CALINVEBean c where c.calinv_vcn=?1 and c.calinv_amendment_number<=?2 and c.conv_type=?3 ORDER BY c.calinv_amendment_number DESC");
		Query query2 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
			query.setParameter(1, vcn);
			query.setParameter(2, "AGT");
			List<Integer>  rec=query.getResultList();
			/*Session session = (Session)em.getDelegate();
		    Criteria criteria = session.createCriteria(CALINVEBean.class);
		   criteria.add(Restrictions.and(Restrictions.eq("calinv_vcn", vcn), Restrictions.lt("calinv_amendment_number",rec.get(0))));*/
			query1.setParameter(1, vcn);
			query1.setParameter(2, rec.get(0));
			query1.setParameter(3, "AGT");
			
			ArrayList<CALINVEBean> result = (ArrayList<CALINVEBean>) query1.getResultList();
			
			for(CALINVEBean calinv:result)
			{
				
				
				query2.setParameter(1, calinv.getCalinv_vcn());
				ArrayList<VesselInfoViewEBean> vslView=(ArrayList<VesselInfoViewEBean>) query2.getResultList();
				
				if(vslView.size()>0)
				{
				calinv.setVessel_name(vslView.get(0).getVessel_name());
				calinv.setVessel_number(vslView.get(0).getVessel_no());
				}
				else
				{
					calinv.setVessel_name("NA");
					calinv.setVessel_number("NA");
				}

				Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
				query7.setParameter(1, calinv.getVessel_type());
		    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
		    	if(vsl_type_name.size()>0)
		    		calinv.setVessel_type_name(vsl_type_name.get(0));
		    	else
		    		calinv.setVessel_type_name("NA");
				
				resultList.add(calinv);
				
			}
			
			
		   return resultList;
			
	}
	
	/*********************************************************************
	*
	* Method Name:			updateAgentConversion
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update agent info
	*
	********************************************************************/	
	@Override
	public Object updateAgentConversion(Object obj) {
	
		Query query= em.createQuery("SELECT max(c.calinv_amendment_number) "
				+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
		CALINVEBean  voyageRegApprEBean = (CALINVEBean) obj;
		
		try{
			query.setParameter(1, voyageRegApprEBean.getCalinv_vcn());
			ArrayList<String> maxamand=(ArrayList<String>) query.getResultList();
			int n=Integer.parseInt(maxamand.get(0).trim())+1;
			voyageRegApprEBean.setCalinv_amendment_number(String.valueOf(n));
			voyageRegApprEBean.setConv_type("AGT");
			em.persist(voyageRegApprEBean);
			em.flush();
			return new String[] { "success",voyageRegApprEBean.getCalinv_vcn()};
		} catch (Exception e) {
			
			em.getTransaction().rollback();
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			getRecordByCalInvAndMaxAmandmentNumber
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve record by calinv and max.  AmandmentNumber
	*
	********************************************************************/	
	@Override
	public Object getRecordByCalInvAndMaxAmandmentNumber(String calinv) {

		CALINVEBean bean = new CALINVEBean();
		String[] pkValArry=new String[2];
		pkValArry[0]=calinv;
		
		Query query= em.createQuery("SELECT max(c.calinv_amendment_number) "
				+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
		query.setParameter(1, calinv);
		ArrayList<String> maxamand=(ArrayList<String>) query.getResultList();
		pkValArry[1]=maxamand.get(0).trim();
		bean = em.find(CALINVEBean.class,new CALINVPk(pkValArry[0],pkValArry[1]));
		
		Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.imo_number=?1");
		Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
		Query query3 = em.createQuery("	select t.descript FROM  TabDetPCSEBean t where t.tabtype=?1 and t.field_code=?2");
		
	
			
	    	query1.setParameter(1,bean.getImo_number());
	    	query2.setParameter(1, bean.getPurpose_of_visit());
	    	query3.setParameter(1, "4037");
	    	query3.setParameter(2, bean.getBerthing());
	    	
	    	ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
	    	if(vesselName.size()!=0)
	    	bean.setVslName(vesselName.get(0));
	    	else
	    		bean.setVslName("NA");
	    	
	    	ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
	    	if(descript.size()!=0)
	    	bean.setDescript(descript.get(0));
	    	else
	    		bean.setDescript("NA");
	    	
	    	ArrayList<String> priority=(ArrayList<String>) query3.getResultList();
	    	if(priority.size()!=0)
	    	bean.setBerthingPriority(priority.get(0));
	    	else
	    		bean.setBerthingPriority("NA");
	    	

			Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
			query7.setParameter(1, bean.getVessel_type());
	    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
	    	if(vsl_type_name.size()>0)
	    		bean.setVessel_type_name(vsl_type_name.get(0));
	    	else
	    		bean.setVessel_type_name("NA");
			
			
	    	
	    	
		return bean;
	}	

	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		13-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	
	@Override
	public Object filteredShow(Object obj)
	{
		
	String[] ob = (String[])obj;
	
	String vesselNo= (String)ob[0];
	String vesselNm= (String)ob[1];
//	String calinvVcn= (String)ob[2];
//	String vesselTypeNm= (String)ob[3];
//	String imo= (String)ob[4];
	String agentNm = (String)ob[2];
	String convAgentNm = (String)ob[3];
	String conv_date_s=(String)ob[4];
	String remarks = (String)ob[5];
	String zoneId=ob[7].toString(); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
	
	Query query = null;
	
	
//	String 	q = (" SELECT v.vessel_no,v.vessel_name,v.calinv_vcn,v.vessel_type,v.imo_number,v.party_name,v.conv_date,v.calinv_amendment_number "+
//			"FROM VsCalinvAGTViewEBean v  WHERE "+
//			"UPPER(v.vessel_no) LIKE ?1 "+
//			"AND UPPER(v.vessel_name) LIKE ?2 "+
//			"AND UPPER(v.calinv_vcn) LIKE ?3 "+
//			"AND UPPER(v.vessel_type) LIKE ?4 "+
//			"AND UPPER(v.imo_number) LIKE ?5 "+
//			"AND UPPER(v.party_name) LIKE ?6 "+
//			" AND NVL(v.zone_id,'ZONE/1') = '"+zoneId+"' "+ //Priyanka added as per instruction of suvashish da @ 03.04.2013//
//			"AND UPPER(TO_CHAR(v.conv_date,'dd-MM-yyyy HH24:mi')) LIKE ?7 ");
//	query = em.createQuery(q);		
	
	String 	q = (" SELECT vc.vsl_no,v.vessel_name,vc.prev_agent_name as Agent,vc.agent_name as conv_agent,TO_CHAR(vc.conv_date,'dd-MM-yyyy HH24:mi')," +
			" c.remarks,c.calinv_vcn,c.calinv_amendment_number "+
			" FROM VS_VSINFO_VW v, VS_AGT_CONVT_VW  vc,PO_T_CALINV_PCS c "+ 
			" where vc.calinv_vcn=v.calinv_vcn "+
			" AND vc.calinv_vcn=c.calinv_vcn "+
			" and c.STATUS_FLAG = 'S' "+
			" and vc.AGENT_NAME is not null "+
			" and "+ 
			" NVL(UPPER(v.vessel_no),' ') LIKE ?1 "+
			" AND NVL(UPPER(v.vessel_name),' ') LIKE ?2 "+
//			" AND UPPER(v.calinv_vcn) LIKE ?3 "+
//			" AND UPPER(v.vessel_type) LIKE ?4 "+
//			" AND UPPER(v.imo_number) LIKE ?5 "+
			" AND NVL(UPPER(vc.prev_agent_name),' ') LIKE ?3 "+
			" AND NVL(UPPER(vc.agent_name),' ') LIKE ?4 "+
			"AND NVL(TO_CHAR(vc.conv_date,'dd-MM-yyyy HH24:mi'),' ') LIKE ?5 "+ 
			" AND NVL(UPPER(c.remarks),' ') LIKE ?6 "+
			" AND NVL(v.zone_id,'ZONE/1') = '"+zoneId+"' "+ //Priyanka added as per instruction of suvashish da @ 03.04.2013//
			" order by vc.VSL_NO desc ");
	
	
		query = em.createNativeQuery(q);	
		
		query.setParameter(1, vesselNo);
		query.setParameter(2, vesselNm);
//		query.setParameter(3, calinvVcn);
//		query.setParameter(4, vesselTypeNm);
//		query.setParameter(5, imo);
		query.setParameter(3, agentNm);
		query.setParameter(4, convAgentNm);
		query.setParameter(5, conv_date_s);
		query.setParameter(6, remarks);
		

	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	
	ArrayList<Object> newList=new ArrayList<Object>();
	
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		CALINVEBean calinvEBean=new CALINVEBean();
		
		if(result[0]!=null)
		{
			calinvEBean.setVessel_number(result[0].toString());
		}
		if(result[1]!=null)
		{
			calinvEBean.setVessel_name(result[1].toString());
		}
				
//		calinvEBean.setVessel_type_name(result[3].toString());
//		calinvEBean.setImo_number(result[4].toString());
		
		if(result[2]!=null)
		{
			calinvEBean.setAgentName(result[2].toString());
		}
		if(result[3]!=null)
		{
			calinvEBean.setConvAgentName(result[3].toString());
		}
		if(result[4]!=null)
		{
//			calinvEBean.setConv_date_s(ModelUtil.dateYYYYToString((Date)result[4]));// Priyanka commented @ 19.06.2013 as per instruction of suvashis da for resolving bug //
			calinvEBean.setConv_date_s(result[4].toString()); // Priyanka added @ 19.06.2013 as per instruction of suvashis da for resolving bug //
		}
// Priyanka commented @ 19.06.2013 as per instruction of suvashis da for resolving bug :starts //
//		if(result[4]!=null)
//		{
//			calinvEBean.setConv_date((Date)result[4]);
//		}
// Priyanka commented @ 19.06.2013 as per instruction of suvashis da for resolving bug :ends //
		if(result[5]!=null)
		{
			calinvEBean.setRemarks(result[5].toString());
		}
		if(result[6]!=null)
		{
			calinvEBean.setCalinv_vcn(result[6].toString());
		}
		if(result[7]!=null)
		{
			calinvEBean.setCalinv_amendment_number(result[7].toString());
		}
		newList.add(calinvEBean);
		
	}
	
	return newList;
	
}
	
	

}
