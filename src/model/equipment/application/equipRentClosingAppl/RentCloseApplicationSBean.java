package model.equipment.application.equipRentClosingAppl;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class RentCloseApplicationSBean
 */
@Stateless
public class RentCloseApplicationSBean implements RentCloseApplicationSBeanRemote, RentCloseApplicationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public RentCloseApplicationSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		09-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	
   	public Object add(Object obj) {

   		RentCloseApplicationEBean rentCloseApplicationEBean = (RentCloseApplicationEBean) obj;

   		try {
   			String rentClApplId = ModelUtil.getMaxValPK("EQ_T_RENT_CLOSE_APPL","RENT_CLOSE_APPL_ID","RCAI/",10);
   			
   			rentCloseApplicationEBean.setRent_close_appl_id(rentClApplId);	
   			rentCloseApplicationEBean.setClose_appl_date(new Date());

   			em.persist(rentCloseApplicationEBean);
   			em.flush();
   			return new String[] { "success", rentCloseApplicationEBean.getRent_close_appl_id() };
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}// end of try-catch block.
   	}
   	

   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		09-JULY-2012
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
   		
   		Query query = em.createQuery(" SELECT r FROM RentCloseApplicationEBean r "
   						+ " WHERE r.created_by=?1 and r.created_on >=?2 "
   						+ " ORDER BY r.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		09-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {			
   		
   		Query query = em.createQuery(" SELECT r FROM RentCloseApplicationEBean r ORDER BY r.rent_close_appl_id ");
   			
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		09-JULY-2012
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
   			RentCloseApplicationEBean  rentCloseApplicationEBean = em.find(RentCloseApplicationEBean.class, ((String[])obj)[0]);
   				
   				if(rentCloseApplicationEBean != null)
   				{
   				  em.remove(rentCloseApplicationEBean);
   				}			
   			return new String[] { "success"};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}// end of try-catch block;		
   	
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		09-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub

   		RentCloseApplicationEBean rentCloseApplicationEBean = new RentCloseApplicationEBean();
   		rentCloseApplicationEBean = em.find(RentCloseApplicationEBean.class, (String) obj);

   		return rentCloseApplicationEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		09-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		RentCloseApplicationEBean rentCloseApplicationEBean = (RentCloseApplicationEBean) obj;
   		
   		try {
   			em.merge(rentCloseApplicationEBean);
   			em.flush();
   			return new String[] { "success",rentCloseApplicationEBean.getRent_close_appl_id()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.		
   	
   		}	
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateAgentLookup
   	* Date of Creation:		09-JULY-2012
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
   	* Method Name:			populateRentOrderNoLookup
   	* Date of Creation:		10-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateRentOrderNoLookup(String userId) {
   		Query query = em.createQuery(" SELECT r FROM RentOrderCloseViewEBean r"
   			                       +  " WHERE r.created_by = ?1 " 
   			                       +  " AND r.rent_closing_flag IS NULL " );
   	    query.setParameter(1, userId);
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}
   	
      	
   	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		10-JULY-2012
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
   		Query query = null;
   		
   		String close_appl_date_s = "%" + (String)ob[0]+ "%";   		
   		String equip_rent_order_no = "%" + (String)ob[1].toUpperCase() + "%";
   		String rent_order_srl_no = "%" + (String)ob[2].toUpperCase() + "%";
   		String applicant_name = "%" + (String)ob[3].toUpperCase() + "%";
   		String statusDesc = "%" + (String)ob[4].toUpperCase() + "%";
   		String userId = (String)ob[5].toUpperCase(); 		

   			query = em.createQuery(" SELECT r " 
   							+ " FROM RentCloseApplicationEBean r "							
   							+ " WHERE TO_CHAR(r.close_appl_date, 'DD-MM-YYYY') LIKE ?1 "
   							+ " AND UPPER(r.equip_rent_order_no) LIKE ?2 " 
   							+ " AND UPPER(r.rent_order_srl_no) LIKE ?3 "
   							+ " AND UPPER(NVL(r.applicant_name,' ')) LIKE ?4 "
   							+ " AND UPPER(DECODE(r.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel')) LIKE ?5 "
   							+ " AND UPPER(r.created_by) = ?6 "   							
   							+ " ORDER BY r.rent_close_appl_id ");		
   			query.setParameter(1, close_appl_date_s);
   			query.setParameter(2, equip_rent_order_no);
   			query.setParameter(3, rent_order_srl_no);
   			query.setParameter(4, applicant_name);
   			query.setParameter(5, statusDesc);
   			query.setParameter(6, userId);	
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}	
   	
   	
	/*********************************************************************
   	*
   	* Method Name:			filteredShowAplApproval
   	* Date of Creation:		11-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object filteredShowAplApproval(Object obj) {
   		// TODO Auto-generated method stub
   		
   		String[] ob = (String[])obj;
   		Query query = null;
   		
   		String close_appl_date_s = "%" + (String)ob[0]+ "%";   		
   		String equip_rent_order_no = "%" + (String)ob[1].toUpperCase() + "%";
   		String rent_order_srl_no = "%" + (String)ob[2].toUpperCase() + "%";
   		String applicant_name = "%" + (String)ob[3].toUpperCase() + "%";
   		String statusDesc = "%" + (String)ob[4].toUpperCase() + "%";

   			query = em.createQuery(" SELECT r " 
   							+ " FROM RentCloseApplicationEBean r "							
   							+ " WHERE TO_CHAR(r.close_appl_date, 'DD-MM-YYYY') LIKE ?1 "
   							+ " AND UPPER(r.equip_rent_order_no) LIKE ?2 " 
   							+ " AND UPPER(r.rent_order_srl_no) LIKE ?3 "
   							+ " AND UPPER(r.applicant_name) LIKE ?4 "
   							+ " AND UPPER(DECODE(r.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel')) LIKE ?5 "
   							+ " AND r.status = 'S' "
   							+ " ORDER BY r.rent_close_appl_id ");		
   			query.setParameter(1, close_appl_date_s);
   			query.setParameter(2, equip_rent_order_no);
   			query.setParameter(3, rent_order_srl_no);
   			query.setParameter(4, applicant_name);
   			query.setParameter(5, statusDesc);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			filteredShowAplApproval
   	* Date of Creation:		17-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object filteredShowRentClose(Object obj) {
   		// TODO Auto-generated method stub
   		
   		String[] ob = (String[])obj;
   		Query query = null;
   		
   		String close_appl_date_s = "%" + (String)ob[0]+ "%";   		
   		String equip_rent_order_no = "%" + (String)ob[1].toUpperCase() + "%";
   		String rent_order_srl_no = "%" + (String)ob[2].toUpperCase() + "%";
   		String applicant_name = "%" + (String)ob[3].toUpperCase() + "%";
   		String statusDesc = "%" + (String)ob[4].toUpperCase() + "%";

   			query = em.createQuery(" SELECT r " 
   							+ " FROM RentCloseApplicationEBean r "							
   							+ " WHERE TO_CHAR(r.close_appl_date, 'DD-MM-YYYY') LIKE ?1 "
   							+ " AND UPPER(r.equip_rent_order_no) LIKE ?2 " 
   							+ " AND UPPER(r.rent_order_srl_no) LIKE ?3 "
   							+ " AND UPPER(r.applicant_name) LIKE ?4 "
   							+ " AND UPPER(DECODE(r.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel')) LIKE ?5 "
   							+ " AND r.status = 'A' "
   							+ " ORDER BY r.rent_close_appl_id ");		
   			query.setParameter(1, close_appl_date_s);
   			query.setParameter(2, equip_rent_order_no);
   			query.setParameter(3, rent_order_srl_no);
   			query.setParameter(4, applicant_name);
   			query.setParameter(5, statusDesc);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

}
