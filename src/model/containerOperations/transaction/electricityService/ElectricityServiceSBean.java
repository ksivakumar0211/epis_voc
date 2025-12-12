package model.containerOperations.transaction.electricityService;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.containerOperations.transaction.assessment.AssessmentDetailEBean;
import model.containerOperations.transaction.assessment.AssessmentHeaderEBean;
import model.containerOperations.transaction.sorEBean.SorEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;

@Stateless
public class ElectricityServiceSBean implements ElectricityServiceSBeanLocal, ElectricityServiceSBeanRemote{
	@PersistenceContext
	EntityManager em;
    public ElectricityServiceSBean() {
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		30-AUGUST-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
		
   		SorEBean sorEBean = (SorEBean) obj;
   				
   		try {
   			em.persist(sorEBean);
   			em.flush();
   			return new String[] { "success", "..."};
   		} catch (Exception e) {
    			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		30-AUGUST-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		AssessmentDetailEBean dtlEBean = (AssessmentDetailEBean) obj;
   		try {
   			em.merge(dtlEBean);
   			em.flush();
   			return new String[] { "success", "?"};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}
   	}

   	@Override
   	public Object delete(Object obj) {
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		30-AUGUST-2012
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
   	* Date of Creation:		30-AUGUST-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		
   		return null;
   	}
   	
   
   	
	/*@Override
	public Object filteredShow(Object obj) {
		String[] ob = (String[])obj;
		
	
		 String cfs_no= (String)ob[0];
		 String assessment_no= (String)ob[1];
		 String transaction_type_id= (String)ob[2];
		 String container_length_in_foot=(String)ob[3];
		 String service_charge=(String)ob[4];
		 String currency=(String)ob[5];
		 String service_consumed_date_s=(String)ob[6];
		 String service_consumed= (String)ob[7];
		
		
		Query query = null;
		String 	q = (" SELECT d.cfs_no,d.assessment_no,d.transaction_type_id,d.container_length_in_foot,d.service_charge,d.currency,d.service_consumed_date,d.service_consumed "+
				" FROM AssessmentDetailEBean d WHERE "+
				" NVL(UPPER(d.cfs_no),' ') LIKE ?1 "+
				" AND NVL(UPPER(d.assessment_no),' ') LIKE  ?2 "+
				" AND NVL(UPPER(d.transaction_type_id),' ') LIKE  ?3 "+
				" AND NVL(UPPER(d.container_length_in_foot),' ') LIKE  ?4 "+
				" AND NVL(UPPER(d.service_charge),' ') LIKE  ?5 "+
				" AND NVL(UPPER(d.currency),' ') LIKE  ?6 "+
				"AND NVL(UPPER(TO_CHAR(d.service_consumed_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?7 " +
				" AND NVL(UPPER(d.service_consumed),' ') LIKE  ?8 "+
				" AND NVL(UPPER(d.transaction_type_id),' ') LIKE '%RC%' "+
				" ORDER BY d.cfs_no DESC ");
		
			
			query = em.createQuery(q);	
			
			query.setParameter(1, cfs_no);
			query.setParameter(2, assessment_no);
			query.setParameter(3, transaction_type_id);
			query.setParameter(4, container_length_in_foot);
			query.setParameter(5, service_charge);
			query.setParameter(6, currency);
			query.setParameter(7, service_consumed_date_s);
			query.setParameter(8, service_consumed);
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			AssessmentDetailEBean assDtlEBean=new AssessmentDetailEBean();
			if(result[0]!=null)
			assDtlEBean.setCfs_no(result[0].toString());
			if(result[1]!=null)
			assDtlEBean.setAssessment_no(result[1].toString());
			if(result[2]!=null)
			assDtlEBean.setTransaction_type_id(result[2].toString());
			if(result[3]!=null)
			assDtlEBean.setContainer_length_in_foot(result[3].toString());
			if(result[4]!=null)
			assDtlEBean.setService_charge(result[4].toString());
			if(result[5]!=null)
			assDtlEBean.setCurrency(result[5].toString());
			if(result[6]!=null)
			assDtlEBean.setService_consumed_date_s(ModelUtil.dateTimeHHMMSSYYYYToString((Date)result[6]));
			if(result[7]!=null)
			assDtlEBean.setService_consumed(result[7].toString());
			
			newList.add(assDtlEBean);
		}
		
		return newList;
	}*/
   	@Override
   	public Object filteredShow(Object obj) {
		String[] ob = (String[])obj;
		
	
		 String cfs_no= (String)ob[0];
		 String assessment_no= (String)ob[1];
		 String transaction_type_id= (String)ob[2];
		 String container_length_in_foot=(String)ob[3];
		 String service_charge=(String)ob[4];
		 String currency=(String)ob[5];
		 String hours=(String)ob[6];
		 String hours_consumed= (String)ob[7];
		 String service_consumed_date_s=(String)ob[8];
		 String service_consumed= (String)ob[9];
		
		
		Query query = null;
	//	Query query=em.createQuery("SELECT ade FROM  AssessmentDetailEBean ade where ade.assessment_no=?1");
		String 	q = (" SELECT d.cfs_no,d.assessment_no,d.transaction_type_id,d.container_length_in_foot,d.service_charge,d.currency,hours,d.hours_consumed,d.service_consumed_date,d.service_consumed,d.gl_value "+
				" FROM AssessmentDetailEBean d WHERE "+
				" NVL(UPPER(d.cfs_no),' ') LIKE ?1 "+
				" AND NVL(UPPER(d.assessment_no),' ') LIKE  ?2 "+
				" AND NVL(UPPER(d.transaction_type_id),' ') LIKE  ?3 "+
				" AND NVL(UPPER(d.container_length_in_foot),' ') LIKE  ?4 "+
				" AND NVL(UPPER(d.service_charge),' ') LIKE  ?5 "+
				" AND NVL(UPPER(d.currency),' ') LIKE  ?6 "+
				" AND NVL(UPPER(d.hours),' ') LIKE  ?7 "+
				" AND NVL(UPPER(d.hours_consumed),' ') LIKE  ?8 "+
				"AND NVL(UPPER(TO_CHAR(d.service_consumed_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?9 " +
				" AND NVL(UPPER(d.service_consumed),' ') LIKE  ?10 "+
				" AND NVL(UPPER(d.transaction_type_id),' ') LIKE 'EC%' "+
				" ORDER BY d.cfs_no DESC ");
		/*
		 String q="SELECT c " +
					"FROM CurrencyExchangeRateEBean c " +
					"WHERE NVL(UPPER(c.exchange_rate),' ') LIKE ?1 " +
					"AND NVL(UPPER(TO_CHAR(c.exchange_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?2 " +
					"AND c.created_by=?3";
		 */
			
			query = em.createQuery(q);	
			
			query.setParameter(1, cfs_no);
			query.setParameter(2, assessment_no);
			query.setParameter(3, transaction_type_id);
			query.setParameter(4, container_length_in_foot);
			query.setParameter(5, service_charge);
			query.setParameter(6, currency);
			query.setParameter(7, hours);
			query.setParameter(8, hours_consumed);
			query.setParameter(9, service_consumed_date_s);
			query.setParameter(10, service_consumed);
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			AssessmentDetailEBean assDtlEBean=new AssessmentDetailEBean();
			if(result[0]!=null)
			assDtlEBean.setCfs_no(result[0].toString());
			if(result[1]!=null)
			assDtlEBean.setAssessment_no(result[1].toString());
			if(result[2]!=null)
			assDtlEBean.setTransaction_type_id(result[2].toString());
			if(result[3]!=null)
			assDtlEBean.setContainer_length_in_foot(result[3].toString());
			if(result[4]!=null)
			assDtlEBean.setService_charge(result[4].toString());
			if(result[5]!=null)
			assDtlEBean.setCurrency(result[5].toString());
			if(result[6]!=null)
			assDtlEBean.setHours(result[6].toString());
			if(result[7]!=null)
			assDtlEBean.setHours_consumed(result[7].toString());
			if(result[8]!=null)
			assDtlEBean.setService_consumed_date_s(ModelUtil.dateTimeHHMMSSYYYYToString((Date)result[8]));
			if(result[9]!=null)
			assDtlEBean.setService_consumed(result[9].toString());
			if(result[10]!=null)
				assDtlEBean.setGl_value(result[10].toString());
			
			
			newList.add(assDtlEBean);
		}
		
		return newList;
	}
	


	@Override
	public Object getHeaderByPK(Object obj) {
		String pks = (String) obj;
		Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
		Query query1 = em.createQuery(" Select a.agent_nm from	AgentRegistrationEBean a where  a.party_cd=?1");
   		AssessmentHeaderEBean assHBean = new AssessmentHeaderEBean();
   		assHBean = em.find(AssessmentHeaderEBean.class, pks);
   		query0.setParameter(1, assHBean.getVcn());
   		ArrayList<VesselInfoViewEBean> vsslViewList=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
   		if(vsslViewList!=null&&vsslViewList.size()>0)
   		{
   			VesselInfoViewEBean view=vsslViewList.get(0);
   			assHBean.setVessel_name(view.getVessel_name());
   			assHBean.setVessel_number(view.getVessel_no());
   			query1.setParameter(1, view.getParty_cd());
   			ArrayList<String> agentNameList=(ArrayList<String>) query1.getResultList();
   			if(agentNameList!=null&&agentNameList.size()>0)
   	   		{
   				assHBean.setAgent_name(agentNameList.get(0));
   	   		}
   		}
   		
   					
   		return assHBean;
	}

	@Override
	public Object getDetailByPK(Object obj) {
		String pks = (String) obj;
   		AssessmentDetailEBean assDetailBean = new AssessmentDetailEBean();
   		assDetailBean = em.find(AssessmentDetailEBean.class, pks);
   		return assDetailBean;
	}
	
	
}
