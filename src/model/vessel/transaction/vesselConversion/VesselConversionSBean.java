package model.vessel.transaction.vesselConversion;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.vesselProfile.VesselProfileEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.portOperation.transaction.calinv.CALINVPk;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.vesselNo.VesselNoEBean;

/**
 * Session Bean implementation class VesselConversionSBean
 */
@Stateless
public class VesselConversionSBean implements VesselConversionSBeanRemote, VesselConversionSBeanLocal {

	@PersistenceContext
	EntityManager em;

   
    public VesselConversionSBean() {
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
   
    
	@SuppressWarnings("unchecked")
	@Override
	public Object getAllActiveVesselNumber() {
	ArrayList<String> list=null;
	ArrayList<Object> listFinal=new ArrayList<Object>();
	
	/*SELECT v.calinv_vcn FROM VS_VSINFO_VW v  where 
	v.calinv_vcn NOT IN (SELECT DISTINCT(cv.CALINV_VCN) FROM PO_T_CALINV_PCS cv where CONV_TYPE in ('VSL','AGT'))
	ORDER BY v.calinv_vcn */
	Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
	Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
	Query query3 = em.createQuery("	select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");
	
	Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v  where "+
	"v.calinv_vcn NOT IN (SELECT DISTINCT(cv.calinv_vcn) FROM CALINVEBean cv where cv.conv_type in ('VSL')) ORDER BY v.calinv_vcn ");
	Query query5 = em.createQuery("	select v FROM CALINVEBean v where v.calinv_amendment_number=?1 and v.calinv_vcn=?2");
	Query query6= em.createQuery("SELECT max(c.calinv_amendment_number) "
					+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");

	
	try{
		
	    list=(ArrayList<String>) query.getResultList();
	    
	    for(String calInv:list)
	    {
	    	query6.setParameter(1, calInv);
			List<Integer>  rec=query6.getResultList();
	    	
	    	query5.setParameter(1, rec.get(0));
	    	query5.setParameter(2, calInv);
			ArrayList<CALINVEBean> voyageRegApprEBean=(ArrayList<CALINVEBean>) query5.getResultList();
	    	CALINVEBean bean=voyageRegApprEBean.get(0);
	    	query0.setParameter(1,bean.getCalinv_vcn());
	    	//query1.setParameter(1,bean.getCalinv_vcn());
	    	query2.setParameter(1, bean.getPurpose_of_visit());
//	    	query3.setParameter(1, "4037");
//	    	query3.setParameter(2, bean.getBerthing());
			ArrayList<VesselInfoViewEBean> vesselInfoViewList=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
	    	if(vesselInfoViewList.size()>0)
	    	{
	    		VesselInfoViewEBean vesselInfoView=vesselInfoViewList.get(0);
	    	bean.setVslName(vesselInfoView.getVessel_name());
	    	bean.setVessel_number(vesselInfoView.getVessel_no());
	    	bean.setGrt_mt(vesselInfoView.getGrt_mt());
	    	}
	    	else
	    		bean.setVslName("NA");
			ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
	    	if(descript.size()!=0)
	    	bean.setDescript(descript.get(0));
	    	else
	    		bean.setDescript("NA");
	    	query3.setParameter(1, bean.getVessel_type());
			ArrayList<String> vslTypeNameList=(ArrayList<String>) query3.getResultList();
	    	if(vslTypeNameList.size()>0)
	    	bean.setVessel_type_name(vslTypeNameList.get(0));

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
	   
	    
		@SuppressWarnings("unchecked")
		@Override
		public Object getAllActiveVesselNumber(Object obj) {
		/* Achintya Start - 22082013 
		 * Type of Change: Block the following code (SQL) and re-write it for better performance 
		 * Reason for Change: Make this LOV faster, as instructed by Suvasis Da (Issue ID: VS22AUG13_0020) */
//		ArrayList<String> list=null;
//		ArrayList<Object> listFinal=new ArrayList<Object>();
//		Object[] param=(Object[]) obj; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
//		/*SELECT v.calinv_vcn FROM VS_VSINFO_VW v  where 
//		v.calinv_vcn NOT IN (SELECT DISTINCT(cv.CALINV_VCN) FROM PO_T_CALINV_PCS cv where CONV_TYPE in ('VSL','AGT'))
//		ORDER BY v.calinv_vcn */
//		Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1" +
//				" AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"' " +
//						" ORDER BY v.vessel_no DESC ");  //Priyanka added as per instruction of suvashish da @ 03.04.2013//
//		
//		Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
//		Query query3 = em.createQuery("	select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");
//		
//		Query query = em.createQuery("SELECT v.calinv_vcn FROM VesselInfoViewEBean v  where "+
//		"v.calinv_vcn NOT IN (SELECT DISTINCT(cv.calinv_vcn) FROM CALINVEBean cv where cv.conv_type = 'VSL') ");
//		Query query5 = em.createQuery("	select v FROM CALINVEBean v where v.calinv_amendment_number=?1 and v.calinv_vcn=?2");
//		Query query6= em.createQuery("SELECT max(c.calinv_amendment_number) "
//						+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
//
//		
//		try{
//			
//		    list=(ArrayList<String>) query.getResultList();
//		    
//		    for(String calInv:list)
//		    {
//		    	query6.setParameter(1, calInv);
//				List<Integer>  rec=query6.getResultList();
//		    	
//		    	query5.setParameter(1, rec.get(0));
//		    	query5.setParameter(2, calInv);
//				ArrayList<CALINVEBean> voyageRegApprEBean=(ArrayList<CALINVEBean>) query5.getResultList();
//		    	CALINVEBean bean=voyageRegApprEBean.get(0);
//		    	query0.setParameter(1,bean.getCalinv_vcn());
//		    	//query1.setParameter(1,bean.getCalinv_vcn());
//		    	query2.setParameter(1, bean.getPurpose_of_visit());
////		    	query3.setParameter(1, "4037");
////		    	query3.setParameter(2, bean.getBerthing());
//				ArrayList<VesselInfoViewEBean> vesselInfoViewList=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
//				if (!vesselInfoViewList.isEmpty()) //Priyanka added as per instruction of suvashish da @ 03.04.2013//
//				{
//					if (vesselInfoViewList.size() > 0) {
//						VesselInfoViewEBean vesselInfoView = vesselInfoViewList
//								.get(0);
//						bean.setVslName(vesselInfoView.getVessel_name());
//						bean.setVessel_number(vesselInfoView.getVessel_no());
//						bean.setGrt_mt(vesselInfoView.getGrt_mt());
//					} else
//						bean.setVslName("NA");
//					ArrayList<String> descript = (ArrayList<String>) query2
//							.getResultList();
//					if (descript.size() != 0)
//						bean.setDescript(descript.get(0));
//					else
//						bean.setDescript("NA");
//					query3.setParameter(1, bean.getVessel_type());
//					ArrayList<String> vslTypeNameList = (ArrayList<String>) query3
//							.getResultList();
//					if (vslTypeNameList.size() > 0)
//						bean.setVessel_type_name(vslTypeNameList.get(0));
//					listFinal.add(bean);
//				}
//		    	
//		    }
//	}catch(Exception e)
//	{
//		e.printStackTrace();
//	}
//	return listFinal;
			/* Achintya Start - 06092013 
			 * Type of Change: Block the following query and re-write it
			 * Reason for Change: Suvasis make this alterations through Team viewer because duplicate Voyage No is fetched by the blocked Query.
			 * I've done the mailing confirmation from Suvasis Da regarding this query change for Issue ID: VS22AUG13_0020.
			 * */
//			Query query = em
//				.createNativeQuery("SELECT X.VESSEL_NO,X.VESSEL_NAME,X.CALINV_VCN,X.IMO_NUMBER,X.VESSEL_TYPE,Y.PURPOSE_OF_VISIT,k.AGENT_NM,k.PARTY_CD,n.VSL_TYPE_NAME,o.DESCRIPT,X.GRT_MT,X.STATUS_FOREIGN_COASTAL "
//					+ " FROM "
//					+ " ( "
//					+ " SELECT v.VESSEL_NO,v.VESSEL_NAME,v.CALINV_VCN,v.IMO_NUMBER,v.VESSEL_TYPE,v.GRT_MT,v.STATUS_FOREIGN_COASTAL "
//					+ " FROM VS_VSINFO_VW v "
//					+ " where v.calinv_vcn NOT IN (SELECT DISTINCT(cv.calinv_vcn) FROM PO_T_CALINV_PCS cv where cv.conv_type = 'VSL') "
//					+ " AND v.ZONE_ID = :p_zone_id "
//					+ " ) X, (SELECT CALINV_VCN,VESSEL_TYPE,PURPOSE_OF_VISIT,AGENT_CODE,max(calinv_amendment_number)  max_calinv_amendment_number "
//					+ " FROM PO_T_CALINV_PCS "
//					+ " GROUP BY CALINV_VCN,VESSEL_TYPE,PURPOSE_OF_VISIT,AGENT_CODE) Y,PO_TABDET_8025_VW o,VS_M_VESSELTYPE n,PO_MH_AGENT k "
//					+ " WHERE  X.calinv_vcn = Y.calinv_vcn "
//					+ " AND o.FIELD_CODE = Y.PURPOSE_OF_VISIT "
//					+ " AND n.VSL_TYPE_CD = Y.VESSEL_TYPE "
//					+ " AND k.PARTY_CD = Y.AGENT_CODE" 
//					+ " ORDER BY 1 DESC,2 ");
			Query query = em
					.createNativeQuery("SELECT v.VESSEL_NO,v.VESSEL_NAME,v.CALINV_VCN,v.IMO_NUMBER,v.VESSEL_TYPE,c.PURPOSE_OF_VISIT,v.AGENT_NAME,v.PARTY_CD, "
					+ " v.VESSEL_TYPENM,p.DESCRIPT,v.GRT_MT,v.STATUS_FOREIGN_COASTAL   "
					+ "  FROM VS_VSINFO_VW v, PO_T_CALINV_PCS c, PO_TABDET_8025_VW p "
					+ "  where v.CALINV_VCN = c.CALINV_VCN "
					+ "  and (v.CALINV_VCN, c.CALINV_AMENDMENT_NUMBER) in (select n.CALINV_VCN, max(n.CALINV_AMENDMENT_NUMBER) from PO_T_CALINV_PCS n group by " 
					+ "  n.CALINV_VCN )    "
					+ "  and c.PURPOSE_OF_VISIT = p.FIELD_CODE "
					+ "  AND v.ZONE_ID = :p_zone_id  "
					+ "  order by 1 desc,2  ");
			/* Achintya End - 06092013 */
			query.setParameter("p_zone_id", ((Object[]) obj)[1]);
			
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			ArrayList<CALINVEBean> list = new ArrayList<CALINVEBean>();
			for(int ctr=0;ctr<resultList.size();ctr++) list.add((CALINVEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(ctr),new String[]{"vessel_number","vslName","calinv_vcn","imo_number","vessel_type","purpose_of_visit","agentName","agent_code","vessel_type_name","descript","grt_mt","status_foreign_coastal"},CALINVEBean.class.getName()));				
			return list;
		}
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:ends //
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
			em.flush();
			}
			//***********END VS_T_VESSEL_NUMBER*****************
			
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
	@SuppressWarnings("unchecked")
	@Override
	public Object show(Object obj) {
		Query query = em
				.createQuery("SELECT max(c.calinv_amendment_number) "
						+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 and c.conv_type=?2");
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
				query.setParameter(2, "VSL");
				List<Integer>  rec=query.getResultList();
				
				queryRec.setParameter(1, vcn);
				queryRec.setParameter(2, rec);
				queryRec.setParameter(3, "VSL");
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
	@SuppressWarnings("unchecked")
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
					+"FROM  AgentRegistrationEBean a "
                    +"WHERE a.del_flag=?1 "
					+"order by a.cmb_srl_no");
		
		query.setParameter(1, "N");	
			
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
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getByPK(Object obj) {
		
		
		CALINVEBean bean = new CALINVEBean();
		String[] pkValArry=(String[])obj;
		bean = em.find(CALINVEBean.class,new CALINVPk(pkValArry[0],pkValArry[1]));
		
		
		
		Query query1 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.imo_number=?1 and v.calinv_vcn=?2 ");
	//	Query query2 = em.createQuery("SELECT v.vessel_no FROM VesselInfoViewEBean v where v.imo_number=?1");
		
		Query query3 = em.createQuery("	select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");
		Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
		
	    	query1.setParameter(1,bean.getImo_number());
	    	query1.setParameter(2,bean.getCalinv_vcn());
	    	//query2.setParameter(1,bean.getImo_number());
	    	ArrayList<VesselInfoViewEBean> vesselInfoViewList=(ArrayList<VesselInfoViewEBean>) query1.getResultList();
	    	if(vesselInfoViewList.size()>0)
	    	{
	    	VesselInfoViewEBean vesselInfoView=vesselInfoViewList.get(0);
	    	bean.setVslName(vesselInfoView.getVessel_name());
	    	bean.setVessel_number(vesselInfoView.getVessel_no());
	    	bean.setGrt_mt(vesselInfoView.getGrt_mt());
//	    	bean.setStatus_foreign_coastal_reg(vesselInfoView.getStatus_foreign_coastal());
	    	}
	    	query2.setParameter(1, bean.getPurpose_of_visit());
	    	ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
	    	if(descript.size()!=0)
	    	bean.setDescript(descript.get(0));
	    	else
	    		bean.setDescript("NA");
	    	
	    	query3.setParameter(1, bean.getVessel_type());
			ArrayList<String> vslTypeNameList = (ArrayList<String>) query3.getResultList();
			if(vslTypeNameList.size()>0)
				bean.setVessel_type_name(vslTypeNameList.get(0));
			
		
			Query query4 = em.createQuery(" SELECT vc FROM VoyageConvVwEBean vc WHERE vc.calinv_vcn = ?1 ");
		
			query4.setParameter(1, bean.getCalinv_vcn());
			
			ArrayList<VoyageConvVwEBean> vwList=(ArrayList<VoyageConvVwEBean>) query4.getResultList();
	    	if(vwList.size()>0)
	    	{
	    		VoyageConvVwEBean voyageConvVw=vwList.get(0);
	      	bean.setStatus_foreign_coastal(voyageConvVw.getStatus_foreign_coastal());
	    	bean.setStatus_foreign_coastal_reg(voyageConvVw.getPrev_status());
//	    	bean.setConv_date(voyageConvVw.getConv_date());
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
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getPreviousRecordByVcnAndAmendment(String vcnNo, String amn) {	
		
			ArrayList<Object> resultList = new ArrayList<Object>();
			Query query1 = em.createQuery("select c  from CALINVEBean c where c.calinv_vcn=?1 and c.calinv_amendment_number<=?2 and c.conv_type=?3 ORDER BY c.calinv_amendment_number DESC");		
				query1.setParameter(1, vcnNo);
				query1.setParameter(2, amn);
				query1.setParameter(3, "VSL");
				Query query3 = em.createQuery("	select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");
				Query query4 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
				ArrayList<CALINVEBean> result = (ArrayList<CALINVEBean>) query1.getResultList();
				Query query2 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
				for(CALINVEBean calinv:result)
				{
					
					query3.setParameter(1, calinv.getVessel_type());
					ArrayList<String> vslTypeNameList = (ArrayList<String>) query3.getResultList();
					if(vslTypeNameList.size()>0)
						calinv.setVessel_type_name(vslTypeNameList.get(0));
					
					query4.setParameter(1, calinv.getPurpose_of_visit());
					ArrayList<String> descript=(ArrayList<String>) query4.getResultList();
			    	if(descript.size()!=0)
			    		calinv.setDescript(descript.get(0));
					
					
					query2.setParameter(1, calinv.getCalinv_vcn());
					ArrayList<VesselInfoViewEBean> vslView=(ArrayList<VesselInfoViewEBean>) query2.getResultList();
					
					if(vslView.size()>0)
					{
					calinv.setVessel_name(vslView.get(0).getVessel_name());
					calinv.setVessel_number(vslView.get(0).getVessel_no());
					calinv.setGrt_mt(vslView.get(0).getGrt_mt());
					}
					else
					{
						calinv.setVessel_name("NA");
						calinv.setVessel_number("NA");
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
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getPreviousRecordByVcnForShowGrid(String vcn) {
		ArrayList<Object> resultList = new ArrayList<Object>();
		Query query = em
			.createQuery("SELECT max(c.calinv_amendment_number) "
					+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 and c.conv_type=?2");
		Query query1 = em.createQuery("select c  from CALINVEBean c where c.calinv_vcn=?1 and c.calinv_amendment_number<=?2 and c.conv_type=?3 ORDER BY c.calinv_amendment_number DESC");
		Query query2 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
			query.setParameter(1, vcn);
			query.setParameter(2, "VSL");
			Query query3 = em.createQuery("	select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");
			List<Integer>  rec=query.getResultList();
			/*Session session = (Session)em.getDelegate();
		    Criteria criteria = session.createCriteria(CALINVEBean.class);
		   criteria.add(Restrictions.and(Restrictions.eq("calinv_vcn", vcn), Restrictions.lt("calinv_amendment_number",rec.get(0))));*/
			query1.setParameter(1, vcn);
			query1.setParameter(2, rec.get(0));
			query1.setParameter(3, "VSL");
			
			ArrayList<CALINVEBean> result = (ArrayList<CALINVEBean>) query1.getResultList();
			
			for(CALINVEBean calinv:result)
			{
				
				
				query3.setParameter(1, calinv.getVessel_type());
				ArrayList<String> vslTypeNameList=(ArrayList<String>) query3.getResultList();
		    	if(vslTypeNameList.size()>0)
		    		calinv.setVessel_type_name(vslTypeNameList.get(0));
				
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
	@SuppressWarnings("unchecked")
	@Override
	public Object updateVesselConversion(Object obj) {

		CALINVEBean  voyageRegApprEBean = (CALINVEBean) obj;
		Query query= em.createQuery("SELECT max(c.calinv_amendment_number)  FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
		Query query1=em.createQuery("Select v from VesselProfileEBean v where v.imo_number=?1");
		
		try{
			query.setParameter(1, voyageRegApprEBean.getCalinv_vcn());
			ArrayList<String> maxamand=(ArrayList<String>) query.getResultList();
			int n=Integer.parseInt(maxamand.get(0).trim())+1;
			voyageRegApprEBean.setCalinv_amendment_number(String.valueOf(n));
			voyageRegApprEBean.setConv_type("VSL");
			
			//*************To update GRT & Vessel Name into Vessel Profile***********************************
			query1.setParameter(1, voyageRegApprEBean.getImo_number());
			ArrayList<VesselProfileEBean> profileList=(ArrayList<VesselProfileEBean>) query1.getResultList();
			if(profileList.size()>0)
			{
			VesselProfileEBean profile=profileList.get(0);
			profile.setGrt_mt(voyageRegApprEBean.getGrt_mt());
			profile.setVessel_name(voyageRegApprEBean.getVessel_name());
			em.merge(profile);
			em.flush();
			}
			//**********************************************************************************
			
			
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
	@SuppressWarnings("unchecked")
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
	
	@SuppressWarnings("unchecked")
	@Override
	public Object filteredShow(Object obj)
	{
		
	String[] ob = (String[])obj;
	
	String vesselNo= (String)ob[0];
	String vesselNm= (String)ob[1];
	String status_foreign_coastal= '%'+(String)ob[2]+'%';
	String status_foreign_coastal_reg= '%'+(String)ob[3]+'%';
	String conv_date_s=(String)ob[4];
	String remarks=(String)ob[5];
	
	String zoneId=ob[7].toString();
	
	
//	Query query1 =em.createQuery(" select vc.vessel_no,vc.vessel_name," +
//			                     " c.status_foreign_coastal," +
//			                     " v.status_foreign_coastal," +
//			                     " vc.conv_date," +
//			                     " c.remarks " +
//			                     " from VesselInfoViewEBean v,VsCalinvVSLViewEBean vc,CALINVEBean c " +
//			                     " where vc.calinv_vcn=v.calinv_vcn" +
//			                     " AND vc.calinv_vcn=c.calinv_vcn" +
//			                     " AND NVL(UPPER(vc.vessel_no),' ') LIKE ?1 "+
//			                     " AND NVL(UPPER(vc.vessel_name),' ') LIKE ?2 "+
//			                     " AND NVL(UPPER(c.status_foreign_coastal),' ') LIKE ?3 "+
//			                     " AND NVL(UPPER(v.status_foreign_coastal),' ') LIKE ?4 "+
//			                     " AND NVL(UPPER(To_char(vc.conv_date,'dd-MM-yyyy HH:mm')),' ') LIKE ?5 "+
//                                 " AND NVL(UPPER(c.remarks),' ') LIKE ?6" +
//                                 " AND NVL(c.zone_id,'ZONE/1') = '"+zoneId+"'"+ //Priyanka added as per instruction of suvashish da @ 03.04.2013//
//                                 " Order by vc.vessel_no desc");
	
	Query query1 =em.createNativeQuery(" select vc.VSL_NO,v.vessel_name, "+
			" vc.STATUS_FOREIGN_COASTAL, "+
			" vc.PREV_STATUS, "+
			" To_char(vc.conv_date,'dd-MM-yyyy hh24:mi'), "+
			" c.remarks, "+ 
			" c.calinv_vcn, "+
			" c.calinv_amendment_number "+
			" from VS_VSINFO_VW v,VS_VOYAGE_CONVT_VW vc,PO_T_CALINV_PCS c "+
			" where vc.calinv_vcn=v.calinv_vcn "+
			" AND vc.calinv_vcn=c.calinv_vcn "+
			" AND NVL(UPPER(vc.VSL_NO),' ') LIKE ?1 "+ 
			" AND NVL(UPPER(v.vessel_name),' ') LIKE ?2 "+ 
			" AND NVL(UPPER(vc.PREV_STATUS),' ') LIKE ?3 "+ 
			" AND NVL(UPPER(vc.STATUS_FOREIGN_COASTAL),' ') LIKE ?4 "+  
			" AND NVL(To_char(vc.conv_date,'dd-MM-yyyy hh24:mi'),' ') LIKE ?5 "+ 
			" AND NVL(UPPER(c.remarks),' ') LIKE ?6 "+
			" AND NVL(c.zone_id,'ZONE/1') = '"+zoneId+"' "+
			" and c.STATUS_FLAG = 'S' "+
			" and vc.STATUS_FOREIGN_COASTAL is not null "+
			" Order by vc.VSL_NO desc ");
	
	query1.setParameter(1, vesselNo);
	query1.setParameter(2, vesselNm);
	query1.setParameter(3, status_foreign_coastal);
	query1.setParameter(4, status_foreign_coastal_reg);
	query1.setParameter(5, conv_date_s);
	query1.setParameter(6, remarks);
	
	ArrayList<Object> resultSet =(ArrayList<Object>)query1.getResultList();
	ArrayList<CALINVEBean> list = new ArrayList<CALINVEBean>();
	for(int i=0;resultSet !=null && i<resultSet.size();i++)
	{
		CALINVEBean bean = new CALINVEBean();
		Object result[]=(Object[])resultSet.get(i);
		if(result[0]==null)
		{
			bean.setVessel_number("");
		}else
		bean.setVessel_number(result[0].toString());
		
		if(result[1]==null)
		{
			bean.setVessel_name("");
		}else
		bean.setVessel_name(result[1].toString());
		
		if(result[2]==null)
		{
			bean.setStatus_foreign_coastal("");
		}else if(result[2].toString().equals("F"))
		  bean.setStatus_foreign_coastal("Foreign");
		else if(result[2].toString().equals("C"))
			bean.setStatus_foreign_coastal("Coastal");
		else
			bean.setStatus_foreign_coastal("");
		
		if(result[3]==null)
		{
			bean.setStatus_foreign_coastal_reg("");
		}else if(result[3].toString().equals("F"))
		bean.setStatus_foreign_coastal_reg("Foreign");
		else if(result[3].toString().equals("C"))
			bean.setStatus_foreign_coastal_reg("Coastal");
		
		if(result[4]==null)
		{
			bean.setConv_date_s("");
		}else
//		bean.setConv_date_s(ModelUtil.dateTimeYYYYToString((Date)result[4])); // Priyanka commented @ 19.06.2013 as per instruction of suvashis da for resolving bug //
			bean.setConv_date_s(result[4].toString()); // Priyanka added @ 19.06.2013 as per instruction of suvashis da for resolving bug //
		
		if(result[5]==null)
		{
			bean.setRemarks("");
		}else
		bean.setRemarks(result[5].toString());
		
		// Priyanka Added @ 17.06.2013 as per instruction of suvashis da for resolving bug : starts //
		if(result[6]!=null)
		{
			bean.setCalinv_vcn(result[6].toString());
		}
		if(result[7]!=null)
		{
			bean.setCalinv_amendment_number(result[7].toString());
		}
		
		// Priyanka Added @ 17.06.2013 as per instruction of suvashis da for resolving bug : ends //
		list.add(bean);
	}
	
	return list;
	
}


}
