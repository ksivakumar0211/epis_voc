package model.vessel.transaction.serviceCancellation;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.ModelUtil;
import model.vessel.common.ServiceReqViewEBean;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.common.VslServiceViewEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.serviceType.ServiceTypeEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlPK;
import model.vessel.transaction.servicePlan.ServicePlanHdrEBean;

/**
 * Session Bean implementation class ServiceCancellationSBean
 */
@Stateless
public class ServiceCancellationSBean implements ServiceCancellationSBeanRemote, ServiceCancellationSBeanLocal {

	@PersistenceContext
	EntityManager em;

	/*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
	
	@Override
	public Object add(Object obj) {
		try{
		ServicePlanHdrEBean hdrEBean=(ServicePlanHdrEBean)obj;
		em.merge(hdrEBean);
		em.flush();
		
		return new String[] { "success",hdrEBean.getCalinv_vcn()};
		
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
	}
	
	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
	

	@Override
	public Object edit(Object obj) {
				boolean onlyDetail=false;
		try{
				ServicePlanHdrEBean hdrEBean=(ServicePlanHdrEBean)obj;
		
	   			em.merge(hdrEBean);
	   			em.flush();
			
			
   			
   			return new String[] { "success",hdrEBean.getCalinv_vcn()};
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
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	

	@Override
	public Object show(Object obj) {
		return null;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		28-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	

	@Override
	public Object getByPK(Object obj) {
		String pk= obj.toString();
		ServicePlanHdrEBean hdr=(ServicePlanHdrEBean) em.find(ServicePlanHdrEBean.class, obj.toString());
		ModelUtil.loadData(hdr.getServicePlanDtlEBeans());
		
		for(int i = 0;hdr.getServicePlanDtlEBeans() !=null && i < hdr.getServicePlanDtlEBeans().size();i++)
		{
			ModelUtil.loadData(((ServicePlanDtlEBean)hdr.getServicePlanDtlEBeans().get(i)).getServicePlanDtlOfDtlEBeans());
		}
		
		return hdr;
	}
	  /*********************************************************************
		*
		* Method Name:			getAllActiveVesselNumber
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		NA
		* Outputs:				Object
		* Purpose:				To retrieve all active vessel number.
		*
		********************************************************************/
	    
	  
	@Override
	public Object getAllActiveVesselNumber() {
		Query query = em.createQuery(" select vw.vessel_no,vw.vessel_name,vw.calinv_vcn,vw.imo_number,v.vsl_type_name, " +
									" ag.agent_nm,vw.expected_arrival_date,vw.vessel_type,vw.voyage_number,vw.party_cd " +
									" from VesselInfoViewEBean vw, AgentRegistrationEBean ag, VesselTypeEBean v " +
									" where vw.party_cd = ag.party_cd " +
									" and vw.vessel_type = v.vsl_type_cd ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newHolder=new ArrayList<Object>();
		for(int i=0;i<holder.size();i++)
		{
			Object[] ob=(Object[]) holder.get(i);
			ServicePlanHdrEBean servHdr=new ServicePlanHdrEBean();
			
			if(ob[0] != null)
			servHdr.setVessel_no(ob[0].toString());
			
			if(ob[1] != null)
			servHdr.setVslName(ob[1].toString());
			
			if(ob[2] != null)
			servHdr.setCalinv_vcn(ob[2].toString());
			
			if(ob[3] != null)
			servHdr.setImo_number(ob[3].toString());
			
			if(ob[4] != null)
			servHdr.setVessel_type(ob[4].toString());
			
			if(ob[5] != null)
			servHdr.setAgentName(ob[5].toString());
			
			if(ob[6] != null)
			servHdr.setExpected_arrival_date_s(ob[6].toString());
			
			if(ob[7] != null)
			servHdr.setVsl_type_cd(ob[7].toString());
			
			if(ob[8] != null)
			servHdr.setVoyageNo(ob[8].toString());
			
			newHolder.add(servHdr);
		}
		
	
		return newHolder;
}

		/*********************************************************************
		*
		* Method Name:			getAllVesselServicess
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve  all active vessel service 
		*
		********************************************************************/
		@Override
		public Object getAllVesselServicessByServiceTypeCd(String serviceTypeCd) {
			
//			Query query = em
//					.createQuery(" SELECT s FROM ServiceEBean s "
//							+ " WHERE s.del_flag =?1 and s.service_type_cd=?2 " 
//							+ " ORDER BY s.service_cd ");
//			query.setParameter(1, "N");
//			query.setParameter(2, serviceTypeCd);
			
			Query q=em.createNativeQuery("SELECT s.SERVICE_CD,s.SERVICE_DESC FROM VS_M_SERVICES  s "+
										 " WHERE s.del_flag =?1 and s.service_type_cd=?2 "+
										 " and s.SERVICE_CD in (select pval from TC_GN_M_SYSTEMPARAMS where pkey like 'vs.services.cancel%')");

			
			@SuppressWarnings("unchecked")
			ArrayList<Object> list=(ArrayList<Object>) q.getResultList();
			
			ArrayList<ServiceEBean> newList= new ArrayList<ServiceEBean>();
			
			for(int i=0;i<list.size();i++)
			{
				Object[] ob=(Object[]) list.get(i);
				
				ServiceEBean serviceEBean=new ServiceEBean();

			if(ob[0]!=null)
			{
				serviceEBean.setService_cd(ob[0].toString());
			}
			if(ob[1]!=null)
			{
				serviceEBean.setService_desc(ob[1].toString());
			}
		}
			
			return newList;
		}

		
		/*********************************************************************
		*
		* Method Name:			getViewByVCN
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve  all active vessel service according to hdr
		*
		********************************************************************/
		
		@Override
		public Object getViewByVCN(String vcn) {
//			Query query = em.createQuery(" SELECT s FROM ServiceReqViewEBean s  WHERE s.vcn=?1 ");
//			query.setParameter(1, vcn);
//			
//			Query query1 = em.createQuery(" SELECT s FROM ServiceEBean s  WHERE s.pcs_service_cd=?1 and s.pcs_vsl_service_type_cd=?2");
//			Query query2 = em.createQuery(" SELECT d FROM ServicePlanDtlEBean d WHERE d.del_flag=?1 ORDER BY d.calinv_vcn ");
//			query2.setParameter(1, "N");
//			ArrayList<ServicePlanDtlEBean> dtlBeanList=(ArrayList<ServicePlanDtlEBean>) query2.getResultList();
			
			
//			Query query3 = em
//					.createQuery(" SELECT s.service_cd FROM ServiceEBean s "
//							+ " WHERE s.pcs_service_cd=?1 and s.pcs_vsl_service_type_cd=?2 " 
//							+ " ORDER BY s.service_cd ");			
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> list=(ArrayList<Object>) q.getResultList();
//			ArrayList<Object> finalList=new ArrayList<Object>();
//			
//			for( Object obj:list)
//			{
//				boolean b=false;
//				ServiceReqViewEBean srv=(ServiceReqViewEBean)obj;
//				
//
//				q.setParameter(1, srv.getSub_service_type());
//				q.setParameter(2, srv.getService_type());
//				ArrayList<String> serviceCsList=(ArrayList<String>) query3.getResultList();
//				if(serviceCsList.size()>0)
//				{	
//				
//						
//						for(ServicePlanDtlEBean dtlBean:dtlBeanList)
//						{
//							
//							if(serviceCsList.get(0).equals(dtlBean.getService_cd()))
//							{
//								
//								b=true;
//								break;
//							}
//							
//						}
//				}
//				query1.setParameter(1, srv.getSub_service_type());
//				query1.setParameter(2, srv.getService_type());
//				
//				ArrayList<ServiceEBean> ServiceEBeanList=(ArrayList<ServiceEBean>) query1.getResultList();
//				if(ServiceEBeanList.size()>0)
//				{
//					srv.setService_cd(ServiceEBeanList.get(0).getService_cd());
//					srv.setService_desc(ServiceEBeanList.get(0).getService_desc());
//				}
//				
//				if(!b)
//					
//					finalList.add(srv);
//			}
//			
//			return finalList;
			
			Query q=em.createNativeQuery(" SELECT VCN,PARTY_CODE,REQVAC_DOCUMENT_NUMBER,REQVAC_AMENDMENT_NUMBER,SERVICE_TYPE, " +
					" SUB_SERVICE_TYPE,QUANTITY_1,UOM_UQC_1,QUENTITY_2,UOM_UQC_2,FROM_LOCATION,TO_LOCATION,TUG_USED_INDICATOR, " +
					" PORT_DOCK_MOVMENT_INDICATOR,LASH_DUMB_BARGE_INDICATOR,DATE_OF_LAST_VISIT_VESSEL,ENTER_IN_BALLAST, " +
					" TONNAGE_ON_DECK,BERTH_TYPE " +
					" FROM VS_PCS_SERVICE_REQ_VW s,VS_M_SERVICES a" +
					" WHERE s.SERVICE_TYPE = a.PCS_VSL_SERVICE_TYPE_CD" +
					" AND s.SUB_SERVICE_TYPE = a.PCS_SERVICE_CD" +
					" AND a.SERVICE_CD in " +
					"(SELECT b.SERVICE_CD " +
					" FROM VS_M_SERVICES b,TC_GN_M_SYSTEMPARAMS c " +
					" WHERE b.SERVICE_CD = c.PVAL" +
					" AND pkey like 'vs.services.cancel%')" +
					" AND s.vcn=?1" );
			
			q.setParameter(1, vcn);
			
			ArrayList<Object> servList= (ArrayList<Object>) q.getResultList();
			
			ArrayList<ServiceReqViewEBean> newList= new ArrayList<ServiceReqViewEBean>();
			
			for(int i=0;i<servList.size();i++)
			{
				Object[] ob=(Object[]) servList.get(i);
				
				ServiceReqViewEBean servBean=new ServiceReqViewEBean();
				
//VCN,PARTY_CODE,REQVAC_DOCUMENT_NUMBER,REQVAC_AMENDMENT_NUMBER,SERVICE_TYPE,SUB_SERVICE_TYPE,QUANTITY_1,UOM_UQC_1,QUENTITY_2,
//UOM_UQC_2,FROM_LOCATION,TO_LOCATION,TUG_USED_INDICATOR,PORT_DOCK_MOVMENT_INDICATOR,LASH_DUMB_BARGE_INDICATOR,
//DATE_OF_LAST_VISIT_VESSEL,ENTER_IN_BALLAST,TONNAGE_ON_DECK,BERTH_TYPE
				
			if(ob[0]!=null)
			{
			servBean.setVcn(ob[0].toString());
			}
			if(ob[1]!=null)
			{
			servBean.setParty_code(ob[1].toString());
			}
			if(ob[2]!=null)
			{
			servBean.setReqvac_document_number(ob[2].toString());
			}
			if(ob[3]!=null)
			{
			servBean.setReqvac_amendment_number(ob[3].toString());
			}
			if(ob[4]!=null)
			{
			servBean.setService_type(ob[4].toString());
			}
			if(ob[5]!=null)
			{
			servBean.setSub_service_type(ob[5].toString());
			}
			if(ob[6]!=null)
			{
			servBean.setQuantity_1(ob[6].toString());
			}
			if(ob[7]!=null)
			{
			servBean.setUom_uqc_1(ob[7].toString());
			}
			if(ob[8]!=null)
			{
			servBean.setQuentity_2(ob[8].toString());
			}
			if(ob[9]!=null)
			{
			servBean.setUom_uqc_2(ob[9].toString());
			}
			if(ob[10]!=null)
			{
			servBean.setFrom_location(ob[10].toString());
			}
			if(ob[11]!=null)
			{
			servBean.setTo_location(ob[11].toString());
			}
			if(ob[12]!=null)
			{
			servBean.setTug_used_indicator(ob[12].toString());
			}
			if(ob[13]!=null)
			{
			servBean.setPort_dock_movment_indicator(ob[13].toString());
			}
			if(ob[14]!=null)
			{
			servBean.setLash_dumb_barge_indicator(ob[14].toString());
			}
			if(ob[15]!=null)
			{
			servBean.setDate_of_last_visit_vessel((Date)(ob[15]));
			}
			if(ob[16]!=null)
			{
			servBean.setEnter_in_ballast(ob[16].toString());
			}
			if(ob[17]!=null)
			{
			servBean.setTonnage_on_deck(ob[17].toString());
			}
			if(ob[18]!=null)
			{
			servBean.setBerth_type(ob[18].toString());
			}
			
			newList.add(servBean);
		}
			return newList;
		}

		
		/*********************************************************************
		*
		* Method Name:			getServiceTypeRecords
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve  all active vessel service 
		*
		********************************************************************/
		@Override
		public Object getServiceTypeRecords(Object obj) {
			
			Object[] ob1 = (Object[]) obj;
	   		String serviceType=(String) ob1[0];
	   		String subServiceType=(String) ob1[1];
	   		String vcn=(String) ob1[2];
	   		
	   		ServicePlanDtlEBean dtlEBean=new ServicePlanDtlEBean();
	   		Query query = em.createQuery(" SELECT s FROM ServiceReqViewEBean s WHERE s.service_type=?1 and  s.sub_service_type=?2 and s.vcn=?3");
	   		query.setParameter(1, serviceType);
			query.setParameter(2, subServiceType);
			query.setParameter(3, vcn);
	   		Query query1 = em.createQuery(" SELECT s FROM VslServiceViewEBean s  WHERE s.pcs_vsl_service_type_cd=?1 and s.pcs_service_cd=?2 ");
	   		
			@SuppressWarnings("unchecked")
			ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
			if(list.size()>0)
			{
				ServiceReqViewEBean recViewBean=(ServiceReqViewEBean) list.get(0);
				
//				dtlEBean.setBerth_type_flag(recViewBean.getBerth_type());
//				dtlEBean.setTotal_qty(recViewBean.getQuantity_1());
//				dtlEBean.setReqvac_document_number(recViewBean.getReqvac_document_number());
//				dtlEBean.setReqvac_amendment_number(recViewBean.getReqvac_amendment_number());
//				dtlEBean.setLast_visit_dt(recViewBean.getDate_of_last_visit_vessel());
				
				
				query1.setParameter(1, recViewBean.getService_type());
				query1.setParameter(2, recViewBean.getSub_service_type());
				
				ArrayList<Object> list2=(ArrayList<Object>) query1.getResultList();
					if(list2.size()>0)
					{
						VslServiceViewEBean srvView=(VslServiceViewEBean)list2.get(0);
						dtlEBean.setService_type(srvView.getService_type_desc());
						dtlEBean.setService_type_cd(srvView.getService_type_cd());
						
						dtlEBean.setService_cd(srvView.getService_cd());
						dtlEBean.setService_desc(srvView.getService_desc());
					}
					
					
				
			}
			ArrayList<Object> resList=new ArrayList<Object>();
			resList.add(dtlEBean);
			
			return resList;
			
		}

		/*********************************************************************
		*
		* Method Name:			getAllActiveServiceType
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve  all active vessel service 
		*
		********************************************************************/


		@Override
		public Object getAllActiveServiceType() {
//			Query query = em
//					.createQuery(" SELECT s FROM ServiceEBean s "
//							+ " WHERE s.del_flag =?1 " 
//							+ " ORDER BY s.service_type_cd ");
//			query.setParameter(1, "N");
			
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
//			return list;
//		}
			
			Query q=em.createNativeQuery(" SELECT s.service_desc,s.service_cd,s.service_type_cd,st.service_type_desc " +
										 " from vs_m_services s,vs_m_servicetype st "+
										 " WHERE s.service_type_cd=st.service_type_cd " +
										 " AND s.del_flag =?1 "+
										 " and s.SERVICE_CD in (select pval from TC_GN_M_SYSTEMPARAMS where pkey like 'vs.services.cancel%')");
			
			q.setParameter(1, "N");
			
	@SuppressWarnings("unchecked")
	ArrayList<Object> list=(ArrayList<Object>) q.getResultList();
	
	ArrayList<ServiceEBean> newList= new ArrayList<ServiceEBean>();
	
	for(int i=0;i<list.size();i++)
	{
	Object[] ob=(Object[]) list.get(i);
	
	ServiceEBean serviceEBean=new ServiceEBean();
	
	if(ob[0]!=null)
	{
	serviceEBean.setService_desc(ob[0].toString());
	}
	if(ob[1]!=null)
	{
	serviceEBean.setService_cd(ob[1].toString());
	}
	if(ob[2]!=null)
	{
	serviceEBean.setService_type_cd(ob[2].toString());
	}
	if(ob[3]!=null)
	{
	serviceEBean.setService_type_desc(ob[3].toString());
	}
	newList.add(serviceEBean);
	}
	
	return newList;
	}

		/*********************************************************************
		*
		* Method Name:			getHeaderByPk
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve  all active vessel service 
		*
		********************************************************************/

		@Override
		public Object getHeaderByPk(Object obj) {
			
	   		String calInv=(String) obj;
			ArrayList<Object> listFinal=new ArrayList<Object>();
			Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.imo_number=?1");
			Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.imo_number=?1");
			Query query5 = em.createQuery("	select v FROM CALINVEBean v where v.calinv_amendment_number=?1 and v.calinv_vcn=?2");
			Query query6= em.createQuery("SELECT max(c.calinv_amendment_number)  FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
			try{
			    	ServicePlanHdrEBean planHdrEBean=new ServicePlanHdrEBean();
			    	planHdrEBean.setCalinv_vcn(calInv);
			    	
			    	query6.setParameter(1, calInv);
			    	List<Integer>  rec=query6.getResultList();
			    	query5.setParameter(1, rec.get(0));
			    	query5.setParameter(2, calInv);
			    	
			    	ArrayList<CALINVEBean> calinvEBean=(ArrayList<CALINVEBean>) query5.getResultList();
			    	CALINVEBean bean=calinvEBean.get(0);
			    	query0.setParameter(1,bean.getImo_number());
			    	query1.setParameter(1,bean.getImo_number());
			    
			    	ArrayList<VesselInfoViewEBean> view=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
			    	if(view.size()!=0)
			    	{
			    	planHdrEBean.setImo_number(bean.getImo_number());
			    	planHdrEBean.setVessel_no(view.get(0).getVessel_no());
			    	planHdrEBean.setVslName(view.get(0).getVessel_name());
			    	planHdrEBean.setExpected_arrival_date_s(ModelUtil.dateTimeToString(view.get(0).getExpected_arrival_date()));
			    	planHdrEBean.setVsl_type_cd(view.get(0).getVessel_type());
			    	planHdrEBean.setAgentName(bean.getAgentName());
			    	}
			    	Query query7 = em.createQuery("SELECT v.vsl_type_name FROM VesselTypeEBean v where v.vsl_type_cd=?1");
					query7.setParameter(1, planHdrEBean.getVsl_type_cd());
			    	ArrayList<String> vsl_type_name=(ArrayList<String>) query7.getResultList();
			    	if(vsl_type_name.size()>0)
			    		planHdrEBean.setVessel_type(vsl_type_name.get(0));
			    	else
			    		planHdrEBean.setVessel_type("NA");
			    	listFinal.add(planHdrEBean);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return listFinal;
			
		}

		/*********************************************************************
		*
		* Method Name:			getEditViewByVCN
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve  all active vessel service 
		*
		********************************************************************/


		@Override
		public Object getEditViewByVCN(String vcn) {
			ArrayList<Object> listFinal=new ArrayList<Object>();
			Query query = em
					.createQuery(" SELECT d FROM ServicePlanDtlEBean d WHERE d.calinv_vcn=?1 AND d.cancel_service_cd is not null "
							+ " ORDER BY d.calinv_vcn ");
			query.setParameter(1, vcn);
			
			
			Query query1 = em.createQuery(" SELECT s FROM ServiceTypeEBean s WHERE s.service_type_cd=?1 ");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
			for(Object obj:list)
			{
				ServicePlanDtlEBean dtl=(ServicePlanDtlEBean) obj;
				query1.setParameter(1, dtl.getServiceEBean().getService_type_cd());
				ArrayList<ServiceTypeEBean> serviceTypeList=(ArrayList<ServiceTypeEBean>) query1.getResultList();
				if(serviceTypeList.size()>0)
					dtl.setService_type(serviceTypeList.get(0).getService_type_desc());
				listFinal.add(dtl);
			}
			return listFinal;
		}

		/*********************************************************************
		*
		* Method Name:			getServiceTypeRecordsForEdit
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve  all active vessel service 
		*
		********************************************************************/
		
		@Override
		public Object getServiceTypeRecordsForEdit(Object obj) {
			Object[] ob1 = (Object[]) obj;
			ServicePlanDtlPK dtlPk=new ServicePlanDtlPK();//,ob1[1],ob1[2]
			dtlPk.setCalinv_vcn(ob1[0].toString());
			dtlPk.setServ_req_id(ob1[1].toString());
			dtlPk.setServ_req_amendment_no(ob1[2].toString());
			ServicePlanDtlEBean detail=(ServicePlanDtlEBean) em.find(ServicePlanDtlEBean.class, dtlPk);

			Query query = em
					.createQuery(" SELECT d FROM ServicePlanDtlEBean d WHERE d.calinv_vcn=?1 "
							+ " ORDER BY d.calinv_vcn ");
			query.setParameter(1,ob1[0].toString());
			
			ArrayList<ServicePlanDtlEBean> detailList=(ArrayList<ServicePlanDtlEBean>) query.getResultList();
			ModelUtil.loadData(detailList);
			
			for(int i = 0;detailList !=null && i < detailList.size();i++)
			{
				ModelUtil.loadData(((ServicePlanDtlEBean)detailList.get(i)).getServicePlanDtlOfDtlEBeans());
			}
			
			
		
				Query query1 = em.createQuery(" SELECT s FROM VslServiceViewEBean s  WHERE s.service_cd=?1 ");
				query1.setParameter(1, detail.getServiceEBean().getService_cd());
				ArrayList<VslServiceViewEBean> serviceTypeList=(ArrayList<VslServiceViewEBean>) query1.getResultList();
				if(serviceTypeList.size()>0)
					detail.setService_type(serviceTypeList.get(0).getService_type_desc());
				
			ArrayList<Object> resList=new ArrayList<Object>();
			resList.add(detail);
			
			return resList;
		}

		/*********************************************************************
		*
		* Method Name:			lookupCancelServiceReqId
		* Date of Creation:		22-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve  all active vessel service 
		*
		********************************************************************/

//		@Override
//		public Object lookupCancelServiceReqId(Object obj) {
//			Object[] ob= (Object[]) obj.toString().split(",");
//			Query query = em.createQuery(" SELECT p FROM ServicePlanDtlEBean p,ServiceEBean s "
//							+ " WHERE p.service_cd = s.service_cd"
//							+ " AND s.service_type_cd = ?1 "
//							+ " AND P.calinv_vcn = ?2 "
//							+ " AND p.serv_req_id not in "
//							+ " (SELECT a.serv_req_id from ActualServiceDtlEBean a WHERE a.calinv_vcn = ?2)");
//					
//			query.setParameter(1, ob[0].toString());
//			query.setParameter(2, ob[1].toString());
//			
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
//			return list;
//		}
		 @Override
	        public Object lookupCancelServiceReqId(Object obj) {
	            Object[] ob= (Object[]) obj;
	            String[] param=ob[0].toString().split(",");
	            Query query = em.createQuery(" SELECT p FROM ServicePlanDtlEBean p,ServiceEBean s "
	                            + " WHERE p.service_cd = s.service_cd"
	                            + " AND s.service_type_cd = ?1 "
	                            + " AND p.cancel_service_cd is null "
	                            + " AND (p.serv_req_id,p.serv_req_amendment_no) IN "
	                            + " (SELECT t.serv_req_id,MAX(t.serv_req_amendment_no) FROM ServicePlanDtlEBean t GROUP BY t.serv_req_id) "
	                            + " AND p.calinv_vcn = ?2 "
	                            + " AND INSTR(?3,p.serv_req_id) = 0 "
//	                            + " AND p.serv_req_id <> NVL(?3,p.serv_req_id) "
//								+ " AND p.serv_req_id not in (?3) "
	                            + " AND p.serv_req_id not in "
	                            + " (SELECT a.serv_req_id from ActualServiceDtlEBean a WHERE a.calinv_vcn = ?2) ");
	                   
	            query.setParameter(1, param[0].toString());
	            query.setParameter(2, param[1].toString());
	            query.setParameter(3, ob[1].toString());
	            @SuppressWarnings("unchecked")
	            ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
	            return list;
	        }
		/*********************************************************************
	   	*
	   	* Method Name:			getDtlByPK
	   	* Date of Creation:		28-MAY-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To retrieve a particular record by primary key
	   	*
	   	********************************************************************/	

		@Override
		public Object getDtlByPK(Object obj) {
			
			Object[] ob= (Object[]) obj;
			ServicePlanDtlEBean dtl=em.find(ServicePlanDtlEBean.class, new ServicePlanDtlPK (ob[0].toString(),ob[1].toString(),ob[2].toString()));
			return dtl;
		}
		
		/*********************************************************************
	   	*
	   	* Method Name:			filteredShow
	   	* Date of Creation:		21-MAY-2012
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
		String calinvVcn= (String)ob[2];
		String vesselTypeNm= (String)ob[3];
		String imo= (String)ob[4];
		String agentNm = (String)ob[5];
		
		
		vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
		vesselNm  = "%" + (String)ob[1].toUpperCase() + "%";
		calinvVcn  = "%" + (String)ob[2].toUpperCase() + "%";
		vesselTypeNm  = "%" + (String)ob[3].toUpperCase() + "%";
		imo  = "%" + (String)ob[4].toUpperCase() + "%";
		agentNm = "%" + (String)ob[5].toUpperCase() + "%";
		
		Query query = null;
		
		String 	q = (" SELECT distinct(vw.vessel_no),vw.vessel_name,vw.calinv_vcn,vw.imo_number,v.vsl_type_name, " +
					 " ag.agent_nm,vw.expected_arrival_date,vw.vessel_type,vw.party_cd " +
					 " FROM VesselInfoViewEBean vw,AgentRegistrationEBean ag,VesselTypeEBean v,ServicePlanDtlEBean s " +
					 " WHERE vw.party_cd = ag.party_cd " +
					 " AND vw.calinv_vcn=s.calinv_vcn "+
					 " AND vw.vessel_type = v.vsl_type_cd "+
					 " AND s.cancel_service_cd is not null "+
					 " AND UPPER(vw.vessel_no) LIKE ?1 "+
					 " AND UPPER(vw.vessel_name) LIKE ?2 "+
					 " AND UPPER(vw.calinv_vcn) LIKE ?3 "+
					 " AND UPPER(vw.imo_number) LIKE ?4 "+
					 " AND UPPER(v.vsl_type_name) LIKE ?5 "+
					 " AND UPPER(ag.agent_nm) LIKE ?6 "+
					 " ORDER BY vw.vessel_no desc ");
			
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
			query.setParameter(2, vesselNm);
			query.setParameter(3, calinvVcn);
			query.setParameter(4, vesselTypeNm);
			query.setParameter(5, imo);
			query.setParameter(6, agentNm);
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			ServicePlanHdrEBean servHdr=new ServicePlanHdrEBean();
			if(result[0] != null)
			servHdr.setVessel_no(result[0].toString());
			if(result[1] != null)
			servHdr.setVslName(result[1].toString());
			if(result[2] != null)
			servHdr.setCalinv_vcn(result[2].toString());
			if(result[3] != null)
			servHdr.setVessel_type(result[3].toString());
			if(result[4] != null)
			servHdr.setImo_number(result[4].toString());
			if(result[5] != null)
			servHdr.setAgentName(result[5].toString());
			
			newList.add(servHdr);
		}
		
		return newList;
		
	}
		

}




