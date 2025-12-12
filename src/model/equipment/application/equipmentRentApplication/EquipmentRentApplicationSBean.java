package model.equipment.application.equipmentRentApplication;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import model.util.ModelUtil;

/**
 * Session Bean implementation class EquipmentRentApplicationSBean
 */
@Stateless
public class EquipmentRentApplicationSBean implements EquipmentRentApplicationSBeanRemote, EquipmentRentApplicationSBeanLocal {
     
	@PersistenceContext
	EntityManager em;
	
	
    /**
     * Default constructor. 
     */
    public EquipmentRentApplicationSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		28-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	
   	public Object add(Object obj) {

   		EquipmentRentApplicationEBean equipmentRentApplicationEBean = (EquipmentRentApplicationEBean) obj;

   		try {
   			String rentApplId = ModelUtil.getMaxValPK("EQ_T_RENT_APPL","EQUIP_RENT_APPL_ID","ER/",10);
   			
   			equipmentRentApplicationEBean.setEquip_rent_appl_id(rentApplId);	
   			equipmentRentApplicationEBean.setAppl_date(new Date());

   			em.persist(equipmentRentApplicationEBean);
   			em.flush();
   			return new String[] { "success", equipmentRentApplicationEBean.getEquip_rent_appl_id() };
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}// end of try-catch block.
   	}
   	

   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		28-JUNE-2012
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
   		
   		Query query = em.createQuery(" SELECT e FROM EquipmentRentApplicationEBean e "
   						+ " WHERE e.created_by=?1 and e.created_on >=?2 "
   						+ " ORDER BY e.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		28-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {			
   		
   		Query query = em.createQuery(" SELECT e FROM EquipmentRentApplicationEBean e ORDER BY e.equip_rent_appl_id ");
   			
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		28-JUNE-2012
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
   			EquipmentRentApplicationEBean  equipmentRentApplicationEBean = em.find(EquipmentRentApplicationEBean.class, ((String[])obj)[0]);
   				
   				if(equipmentRentApplicationEBean != null)
   				{
   				  em.remove(equipmentRentApplicationEBean);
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
   	* Date of Creation:		28-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub

   		EquipmentRentApplicationEBean equipmentRentApplicationEBean = new EquipmentRentApplicationEBean();
   		equipmentRentApplicationEBean = em.find(EquipmentRentApplicationEBean.class, (String) obj);

   		return equipmentRentApplicationEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		28-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		EquipmentRentApplicationEBean equipmentRentApplicationEBean = (EquipmentRentApplicationEBean) obj;
   		
   		try {
   			em.merge(equipmentRentApplicationEBean);
   			em.flush();
   			return new String[] { "success",equipmentRentApplicationEBean.getEquip_rent_appl_id()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.		
   	
   		}	
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateAgentLookup
   	* Date of Creation:		28-JUNE-2012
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
   	* Method Name:			populateEquipmentTypeLookup
   	* Date of Creation:		28-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateEquipmentTypeLookup() {
   		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.del_flag = ?1 " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		28-JUNE-2012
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
   		
   		String appl_date_s = "%" + (String)ob[0]+ "%";   		
   		String applicantName = "%" + (String)ob[1].toUpperCase() + "%";
   		String no_of_equip_req = "%" + (String)ob[2].toUpperCase() + "%";
   		String equipTypeDesc = "%" + (String)ob[3].toUpperCase() + "%";
   		String stevedor_agent_name = "%" + (String)ob[4].toUpperCase() + "%";
   		String statusDesc = "%" + (String)ob[5].toUpperCase() + "%";   		

   			query = em.createQuery(" SELECT era " 
   							+ " FROM EquipmentRentApplicationEBean era,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "							
   							+ " WHERE TO_CHAR(era.appl_date, 'DD-MM-YYYY') LIKE ?1 "
   							+ " AND UPPER(NVL(era.applicant_name,' ')) LIKE ?2 " 
   							+ " AND UPPER(NVL(era.no_of_equip_req,0)) LIKE ?3 "
   							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?4 "
   							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "
   							+ " AND UPPER(DECODE(era.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel')) LIKE ?6 "
   							+ " AND era.stevedor_agent = a.party_cd "
   							+ " AND era.equip_type_cd = e.equip_type_cd "
   							+ " ORDER BY era.equip_rent_appl_id ");		
   			query.setParameter(1, appl_date_s);
   			query.setParameter(2, applicantName);
   			query.setParameter(3, no_of_equip_req);
   			query.setParameter(4, equipTypeDesc);
   			query.setParameter(5, stevedor_agent_name);
   			query.setParameter(6, statusDesc);	
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}	
   	
   	
	/*********************************************************************
   	*
   	* Method Name:			filteredShowAplApproval
   	* Date of Creation:		02-JULY-2012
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
   		
   		String appl_date_s = "%" + (String)ob[0]+ "%";   		
   		String applicantName = "%" + (String)ob[1].toUpperCase() + "%";
   		String no_of_equip_req = "%" + (String)ob[2].toUpperCase() + "%";
   		String equipTypeDesc = "%" + (String)ob[3].toUpperCase() + "%";
   		String stevedor_agent_name = "%" + (String)ob[4].toUpperCase() + "%";
   		String statusDesc = "%" + (String)ob[5].toUpperCase() + "%";   		

   			query = em.createQuery(" SELECT era " 
   							+ " FROM EquipmentRentApplicationEBean era,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "							
   							+ " WHERE TO_CHAR(era.appl_date, 'DD-MM-YYYY') LIKE ?1 "
   							+ " AND UPPER(NVL(era.applicant_name,' ')) LIKE ?2 " 
   							+ " AND UPPER(NVL(era.no_of_equip_req,0)) LIKE ?3 "
   							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?4 "
   							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "
   							+ " AND UPPER(DECODE(era.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel')) LIKE ?6 "
   							+ " AND era.stevedor_agent = a.party_cd "
   							+ " AND era.equip_type_cd = e.equip_type_cd "
   							+ " AND era.status = 'S' "
   							+ " ORDER BY era.equip_rent_appl_id ");		
   			query.setParameter(1, appl_date_s);
   			query.setParameter(2, applicantName);
   			query.setParameter(3, no_of_equip_req);
   			query.setParameter(4, equipTypeDesc);
   			query.setParameter(5, stevedor_agent_name);
   			query.setParameter(6, statusDesc);	
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

}
