package model.portOperation.transaction.gatePass;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;



import model.util.ModelUtil;





/**
 * Session Bean implementation class GatePassSBean
 */
@Stateless
public class GatePassSBean implements GatePassSBeanRemote, GatePassSBeanLocal{

	

	@PersistenceContext
	EntityManager em;
	
	public GatePassSBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	  /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		15-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		GatePassEBean gatePassEBean = (GatePassEBean) obj;
   				
   		try {
   			String documentNumber = ModelUtil.getMaxValPK("PO_T_GATE_PASS_TR","GATE_PASS_DOCUMENT_NUMBER","GP/",10);
   			
   			gatePassEBean.setGate_pass_document_number(documentNumber);
   			gatePassEBean.setStatus_flag("S");
   			
   			String short_name = "";
   			if(gatePassEBean.getDocument_type().equals("V")){
   				short_name = gatePassEBean.getDocument_type()+ gatePassEBean.getGate_pass_area_id();	
   			}else{
   				short_name = "PP" ;
   			}
   			String sql = "select REMARKS from po_m_tabdet_pcs where TABTYPE='PF' " +
   						 "and short_name= '"+ short_name +"'";
   			Query query = em.createNativeQuery(sql);
   			@SuppressWarnings("unchecked")
			ArrayList<String> resultList = (ArrayList<String>) query.getResultList();
   	   		if(resultList.size() != 0){
   	   		gatePassEBean.setAmt_to_be_paid(resultList.get(0));
   	   		}
   	   		System.out.print("Amount : "+gatePassEBean.getAmt_to_be_paid());
   			em.persist(gatePassEBean);
   			em.flush();
   			return new String[] { "success",gatePassEBean.getGate_pass_document_number()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		15-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		GatePassEBean gatePassEBean = (GatePassEBean) obj;
   		
   		  /*  gatePassEBean.setMessage_type("F");
   		    gatePassEBean.setPaysts_closure("N");
   		    gatePassEBean.setPaysts_activity("N");*/
   		try {
   			em.merge(gatePassEBean);
   			em.flush();
   			return new String[] { "success",gatePassEBean.getGate_pass_document_number()};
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
   	* Date of Creation:		29-AUG-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
  /// show method has been Modified by PROSENJIT on 29.08.2012,as instructed by Subhabrata da.
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub
   		/*Query query = em
				.createQuery(" SELECT a "
						+ " FROM GatePassVWEBean a ");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;*/
   		
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		15-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   		
   		GatePassEBean paymentStatusEBean = new GatePassEBean();
   		paymentStatusEBean = em.find(GatePassEBean.class,(String) obj);
   					
   		return paymentStatusEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		15-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	@Override
   	public Object showForAdd(Object obj) {

   		Object[] ob1 = (Object[]) obj;
   		String user = (String) ob1[0];
   		Date userLastLogindate = (Date) ob1[1];

   		Query query = em
   				.createQuery(" SELECT p FROM GatePassEBean p "
   						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
   						+ " ORDER BY p.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}
	/*********************************************************************
	*
	* Method Name:			populateOperationCodeLookup
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	// Lookup commented by Prosenjit.
   	
   	/*@Override
	public Object populateOperationCodeLookup(Object obj) {
		
		Query query = em
		.createQuery("SELECT m FROM ModeOfOperationEBean m");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}*/
	/*********************************************************************
	*
	* Method Name:			populateVehicleTypeLookup
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVehicleTypeLookup(Object obj) {
		
		Query query = em
		.createQuery("SELECT v FROM VehicleViewEBean v");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populatePartyCodeLookup
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	// Lookup commented by Prosenjit.
	
	/*@Override
	public Object populatePartyCodeLookup(Object obj) {
		
		Query query = em
		.createQuery("SELECT p FROM PartyCodeEBean p");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}*/
	/*********************************************************************
	*
	* Method Name:			populateGatePassAreaIdLookup
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	// Lookup commented by Prosenjit.
	
	/*@Override
	public Object populateGatePassAreaIdLookup(Object obj) {
		
		Query query = em
		.createQuery("SELECT p FROM PermitAreaVEBean p");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}*/
	/*********************************************************************
	*
	* Method Name:			populateGatePassCategoryLookup
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateGatePassCategoryLookup(Object obj) {
		
		Query query = em
		.createQuery("SELECT g FROM GatePassCatViewEBean g");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateGatePassCategoryLookup
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	///// Lookup has been added by Prosenjit on 28.08.2012, as instructed by Subhabrata da.
	@Override
	public Object populateCheckpostLookup(Object obj) {
		
		Query query = em
		.createQuery("SELECT c FROM CheckpostViewEBean c");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateGatePassCategoryLookup
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	///// Lookup has been added by Prosenjit on 28.08.2012, as instructed by Subhabrata da.
	@Override
	public Object populateValidityPassLookup(Object obj) {
		
		Query query = em
		.createQuery("SELECT v FROM ValidityPassViewEBean v");
									
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}
			
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		29-AUG-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	/// filteredShow Modification has been done by PROSENJIT on 29.08.2012,as instructed by Subhabrata da.
   	@Override
	public Object filteredShow(Object obj) {
			
		String[] ob = (String[])obj;
		
							
		Query query = em
				.createQuery(" SELECT p FROM GatePassEBean p "+
						" WHERE UPPER(NVL(DECODE(p.document_type,'M','Man Type','V','Vehicle Type'),' ')) LIKE ?1 "+
						" AND UPPER(NVL(DECODE(p.concession_flag,'Y','Yes','N','No'),' ')) LIKE ?2 "+	
						" AND UPPER(NVL(p.concession_pct,'-99999')) LIKE ?3 "+	
						" AND UPPER(NVL(DECODE(p.vip_flag,'Y','Yes','N','No'),' ')) LIKE ?4 "+
						" AND UPPER(NVL(TO_CHAR(p.valid_till,'dd-MM-yyyy'),' ')) LIKE ?5 "+
						" AND UPPER(NVL(p.amt_to_be_paid,'-99999')) LIKE ?6 "+	
						" AND UPPER(NVL(DECODE(p.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?7 " +
						" ORDER BY p.created_on DESC ");
						
		
			query.setParameter(1, ob[0]);	
			query.setParameter(2, ob[1]);
			query.setParameter(3, ob[2]);
			query.setParameter(4, ob[3]);
			query.setParameter(5, ob[4]);			
			query.setParameter(6, ob[5]);
			query.setParameter(7, ob[6]);
			
										
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
   		}
	

}
