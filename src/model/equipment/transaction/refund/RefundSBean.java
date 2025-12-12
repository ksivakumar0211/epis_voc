package model.equipment.transaction.refund;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.transaction.equipmentHireEndorsement.EndorseHireDetailEBean;
import model.equipment.transaction.equipmentHireEndorsement.EndorseHireHeaderEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;

/**
 * Session Bean implementation class EquipmentHireAssessmentSBean
 */
@Stateless
public class RefundSBean implements RefundSBeanRemote, RefundSBeanLocal {

	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public RefundSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
       
   	@Override
   	public Object add(Object obj) {
   		

   		RefundHdrEBean  hdrEBean = (RefundHdrEBean)obj;
   		
          try {
   			
   			String refundNo = ModelUtil.getMaxValPK("EQ_TH_REFUND","REFUND_NO","REF/",10);
   			hdrEBean.setRefund_no(refundNo);
   			hdrEBean.setRefund_date(new Date());
   			//int maxHireAssmSrlNo = getSrlNo(hireAssmId);	
   						
   			// Detail			
   			if(hdrEBean.getRefundDtlEBean() != null)
   			{
   				ArrayList<RefundDtlEBean> dtlList=(ArrayList<RefundDtlEBean>) hdrEBean.getRefundDtlEBean();
   				
   				
   				for(RefundDtlEBean detail:dtlList)
   				{
   					detail.setRefund_no(refundNo);			//pk
   					detail.setCreated_by(hdrEBean.getCreated_by());
   					detail.setCreated_on(hdrEBean.getCreated_on());
   					
   					
   				}
   				
   				
   				
   				
   				
   			}
   			em.persist(hdrEBean);
   			em.flush();
   			
   			return new String[] { "success",hdrEBean.getRefund_no()};	
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   		
   	}

   	
   	  /*********************************************************************
   		*
   		* Method Name:			edit
   		* Date of Creation:		20-JULY-2012
   		* Author Name:			Data Core India Pvt. Ltd.
   		* Inputs Params:		Object
   		* Outputs:				Object
   		* Purpose:				To edit a record in DataBase.
   		*
   		********************************************************************/	
   	
   	@Override
   	public Object edit(Object obj) {

   		RefundHdrEBean  hdrEBean = (RefundHdrEBean)obj;
   		
          try {
   			
   			
   				
   			if(hdrEBean.getRefundDtlEBean() != null)
   			{
   				ArrayList<RefundDtlEBean> dtlList=(ArrayList<RefundDtlEBean>) hdrEBean.getRefundDtlEBean();
   				
   				
   				for(RefundDtlEBean detail:dtlList)
   				{
   					
   					detail.setModified_by(hdrEBean.getModified_by());
   					detail.setModified_on(hdrEBean.getModified_on());
   					
   					
   				}
   				
   				
   				
   				
   				
   			}
   			em.merge(hdrEBean);
   			em.flush();
   			
   			return new String[] { "success",hdrEBean.getRefund_no()};	
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To delete a record from DataBase.
   	*
   	********************************************************************/
   	
   	@Override
   	public Object delete(Object obj) {
   		return null;
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-JULY-2012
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
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		
   		String[] pkValArry=(String[])obj;
		
   		RefundHdrEBean hdr = new RefundHdrEBean();
		
   		hdr = em.find(RefundHdrEBean.class,pkValArry[0]);
		ModelUtil.loadData(hdr.getRefundDtlEBean());
				
	return hdr;
   	}
   
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateAgentLookup
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateAgentLookup() {
   		Query query = em.createQuery(" SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}
   	
   
   	
   
   	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		20-JULY-2012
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
   		
		/*String refund_no=(String)ob[0];
		String refund_date_s =(String)ob[1];
		String endorse_no=(String)ob[2];
		String endorse_date_s=(String)ob[3];
		String agentName=(String)ob[4];
		String tot_refund_amt=(String)ob[5];
		String tot_refund_ser_tax=(String)ob[6];*/
   		
   		String refund_no=(String)ob[0];
		String endorse_no=(String)ob[1];
		String agentName=(String)ob[2];
		String tot_refund_amt=(String)ob[3];
		String tot_refund_ser_tax=(String)ob[4];
   		
   		
   		Query query = null;
   		
   		
   		/*String 	q = (" SELECT r.refund_no,r.refund_date,r.endorse_no,r.endorse_date,a.agent_nm,r.tot_refund_amt,r.tot_refund_ser_tax "+
   				"FROM AgentRegistrationEBean a, RefundHdrEBean r WHERE "+
   				"UPPER(r.refund_no) LIKE ?1 "+
   				"AND UPPER(TO_CHAR(r.refund_date,'dd-MM-yyyy HH24:mi')) LIKE ?2 "+
   				"AND UPPER(r.endorse_no) LIKE ?3 "+
   				"AND UPPER(TO_CHAR(r.endorse_date,'dd-MM-yyyy HH24:mi')) LIKE ?4 "+
   				"AND UPPER(a.agent_nm) LIKE ?5 "+
   				"AND UPPER(r.tot_refund_amt) LIKE ?6 "+
   				"AND UPPER(r.tot_refund_ser_tax) LIKE ?7 "+
   				" AND a.party_cd = r.agent_cd " +
   				"ORDER BY r.refund_no DESC ");*/
   		String 	q = (" SELECT r.refund_no,r.endorse_no,a.agent_nm,r.tot_refund_amt,r.tot_refund_ser_tax "+
   				"FROM AgentRegistrationEBean a, RefundHdrEBean r WHERE "+
   				"UPPER(r.refund_no) LIKE ?1 "+
   				/*"AND UPPER(TO_CHAR(r.refund_date,'dd-MM-yyyy HH24:mi')) LIKE ?2 "+*/
   				"AND UPPER(r.endorse_no) LIKE ?2 "+
   			/*	"AND UPPER(TO_CHAR(r.endorse_date,'dd-MM-yyyy HH24:mi')) LIKE ?4 "+*/
   				"AND UPPER(a.agent_nm) LIKE ?3 "+
   				"AND UPPER(r.tot_refund_amt) LIKE ?4 "+
   				"AND UPPER(r.tot_refund_ser_tax) LIKE ?5 "+
   				" AND a.party_cd = r.agent_cd " +
   				"ORDER BY r.refund_no DESC ");
   			
   			query = em.createQuery(q);	
   			
   			/*query.setParameter(1, refund_no);
   			query.setParameter(2, refund_date_s);
   			query.setParameter(3, endorse_no);
   			query.setParameter(4, endorse_date_s);
   			query.setParameter(5, agentName);
   			query.setParameter(6, tot_refund_amt);
   			query.setParameter(7, tot_refund_ser_tax);*/
   			
   			query.setParameter(1, refund_no);
   			query.setParameter(2, endorse_no);
   			query.setParameter(3, agentName);
   			query.setParameter(4, tot_refund_amt);
   			query.setParameter(5, tot_refund_ser_tax);
   			
   			@SuppressWarnings("unchecked")
   			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   			
   			ArrayList<Object> newList=new ArrayList<Object>();
   			
   			for(int i=0;i<resultList.size();i++)
   			{
   				Object[] result=(Object[]) resultList.get(i);
   				RefundHdrEBean refundHdrEBean=new RefundHdrEBean();
   				
   				/*refundHdrEBean.setRefund_no(result[0].toString());
   				refundHdrEBean.setRefund_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
   				refundHdrEBean.setEndorse_no(result[2].toString());
   				refundHdrEBean.setEndorse_date_s(ModelUtil.dateYYYYToString((Date)result[3]));
   				refundHdrEBean.setAgentName(result[4].toString());
   				refundHdrEBean.setTot_refund_amt(result[5].toString());
   				refundHdrEBean.setTot_refund_ser_tax(result[6].toString());*/
   				refundHdrEBean.setRefund_no(result[0].toString());
   				refundHdrEBean.setEndorse_no(result[1].toString());
   				refundHdrEBean.setAgentName(result[2].toString());
   				refundHdrEBean.setTot_refund_amt(result[3].toString());
   				refundHdrEBean.setTot_refund_ser_tax(result[4].toString());
   				newList.add(refundHdrEBean);
   				
   			}
   			
   			return newList;
   	}

	@Override
	public Object populateEndorsmentNumberLookup() {
		ArrayList<Object> resultList=new ArrayList<Object>();
		Query query = em.createQuery(" SELECT a FROM EndorseHireHeaderEBean a " );
		Query query1 = em.createQuery(" SELECT a.endorse_no FROM RefundHdrEBean a " );
   	ArrayList<String> endorseNoList = (ArrayList<String>) query1.getResultList();
   	ArrayList<EndorseHireHeaderEBean> endHireHeaderList = (ArrayList<EndorseHireHeaderEBean>) query.getResultList();
   	for(EndorseHireHeaderEBean hire:endHireHeaderList)
   	{
   		String endorseNo=hire.getEndorse_no();
   		if(!endorseNoList.contains(endorseNo))
   		{
   			RefundHdrEBean refHdrEBean=new RefundHdrEBean();
   			refHdrEBean.setAgent_cd(hire.getAgent_cd());
   			refHdrEBean.setAgentName(hire.getAgentName());
   			refHdrEBean.setEndorse_date(hire.getEndorse_date());
   			refHdrEBean.setEndorse_no(hire.getEndorse_no());
   			refHdrEBean.setTot_refund_amt(hire.getTot_refund_amt());
   			
   			
   			resultList.add(refHdrEBean);
   		}
   	}

   	return resultList;
	}

	@Override
	public Object getEndorseHireDetailByEndorsNo(String endorsNo) {
		Query query = em.createQuery(" SELECT a FROM EndorseHireDetailEBean a WHERE a.endorse_no = ?1 " );
   	    query.setParameter(1, endorsNo);
   		Query query1 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
   	
   	ArrayList<EndorseHireDetailEBean> detailList = (ArrayList<EndorseHireDetailEBean>) query.getResultList();
	ArrayList<Object> resultList = new ArrayList<Object>();
	String percentageOfServiceTax=ModelUtil.getDataFromSystemParam("eq.ass.servicetax");
	 for(EndorseHireDetailEBean dtl:detailList)  
	 {
		 RefundDtlEBean refDtlEBean=new RefundDtlEBean();
		 query1.setParameter(1, dtl.getVcn());
		 ArrayList<VesselInfoViewEBean> vslInfoViewList = (ArrayList<VesselInfoViewEBean>) query1.getResultList();
		 if(vslInfoViewList.size()>0)
		   {
			 VesselInfoViewEBean view=vslInfoViewList.get(0);	 
			 
			 refDtlEBean.setCfs_no(dtl.getCfs_no());
			 refDtlEBean.setEq_hire_assm_id(dtl.getEq_hire_assm_id());
			 refDtlEBean.setRefund_amt(dtl.getRefund_amt());
			 float refAmt=Float.parseFloat(dtl.getRefund_amt());
			 float serviceTax = (refAmt * Float.parseFloat(percentageOfServiceTax))/100;
			 refDtlEBean.setRefund_ser_tax(String.valueOf(serviceTax));
			 
			 refDtlEBean.setRefunded("N");
			 refDtlEBean.setVcn(dtl.getVcn());
			 refDtlEBean.setVessel_name(view.getVessel_name());
			 refDtlEBean.setVessel_no(view.getVessel_no());
			 
		   }
		 
		 
		 
		 
		 resultList.add(refDtlEBean);
   }
  
   	return resultList;
	}

	@Override
	public Object getRefundDetailByRefundNo(String refundNo) {
		Query query = em.createQuery(" SELECT a FROM RefundDtlEBean a WHERE a.refund_no = ?1 " );
   	    query.setParameter(1, refundNo);
   		Query query1 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
   	
   	ArrayList<RefundDtlEBean> detailList = (ArrayList<RefundDtlEBean>) query.getResultList();
	ArrayList<Object> resultList = new ArrayList<Object>();
	String percentageOfServiceTax=ModelUtil.getDataFromSystemParam("eq.ass.servicetax");
	 for(RefundDtlEBean dtl:detailList)  
	 {
		 query1.setParameter(1, dtl.getVcn());
		 ArrayList<VesselInfoViewEBean> vslInfoViewList = (ArrayList<VesselInfoViewEBean>) query1.getResultList();
		 if(vslInfoViewList.size()>0)
		   {
			 VesselInfoViewEBean view=vslInfoViewList.get(0);	 
			 
			 
			 float refAmt=Float.parseFloat(dtl.getRefund_amt());
			 float serviceTax = (refAmt * Float.parseFloat(percentageOfServiceTax))/100;
			 dtl.setRefund_ser_tax(String.valueOf(serviceTax));
			 dtl.setVessel_name(view.getVessel_name());
			 dtl.setVessel_no(view.getVessel_no());
			 
		   }
		 
		 
		 
		 
		 resultList.add(dtl);
   }
  
   	return resultList;
	}	
   	

}
