package model.portOperation.transaction.changeOfCargoOwnership;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryDODEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryDetailEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryHeaderEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ChangeOfCargoOwnershipSBean
 */
@Stateless
public class ChangeOfCargoOwnershipSBean implements ChangeOfCargoOwnershipSBeanRemote, ChangeOfCargoOwnershipSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	
    public ChangeOfCargoOwnershipSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		try {
			ChangeOfCargoOwnershipEBean header = new ChangeOfCargoOwnershipEBean();
			header= em.find(ChangeOfCargoOwnershipEBean.class, (String)obj);
			return header;
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		30-JUL-2012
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
		
		//String ownership_change_id = "%" + (String)ob[0].toUpperCase() + "%";
		String ia_ea_no = "%" + (String)ob[0].toUpperCase() + "%";
		String item_no ="%" + (String)ob[1].toUpperCase() + "%";		
		String purpose = "%" + (String)ob[2].toUpperCase() + "%";
		String change_date_s = "%" + (String)ob[3].toUpperCase() + "%";
		String from_agent_cd = "%" + (String)ob[4].toUpperCase() + "%";
		String to_agent_cd = "%" + (String)ob[5].toUpperCase() + "%";
		String user = "%" + (String)ob[6].toUpperCase() + "%";
		
		Query query = em
				.createQuery("SELECT b FROM ChangeOfCargoOwnershipEBean b"
						//+" WHERE UPPER(NVL(b.ownership_change_id,' ')) LIKE ?1"
						+" WHERE UPPER(NVL(b.ia_ea_no,' ')) LIKE ?1"	
						+" AND UPPER(NVL(b.item_no,'-99999')) LIKE ?2"
						+" AND UPPER(NVL(DECODE(b.purpose,'I','Import','E','Export','T','Transhipment'),' ')) LIKE ?3"
						+" AND UPPER(NVL(TO_CHAR(b.change_date, 'DD-MM-YYYY'),' ')) LIKE ?4"
						+" AND UPPER(NVL(b.frm_agent_cd,' ')) LIKE ?5"
						+" AND UPPER(NVL(b.to_agent_cd,' ')) LIKE ?6"
						+" AND b.created_by LIKE ?7"
						+" ORDER BY b.created_on DESC");
		
		//query.setParameter(1, ownership_change_id);
		query.setParameter(1, ia_ea_no);
		query.setParameter(2, item_no);
		query.setParameter(3, purpose);
		query.setParameter(4, change_date_s);
		query.setParameter(5, from_agent_cd);
		query.setParameter(6, to_agent_cd);
		query.setParameter(7, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		ChangeOfCargoOwnershipEBean headerEBean = (ChangeOfCargoOwnershipEBean) obj;
		try {
         
			em.merge(headerEBean);
			em.flush();
			
			return new String[] { "success",headerEBean.getOwnership_change_id()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.

	}

	@Override
	public Object lookUpIAEA(Object ob) {
		Query query = em.createQuery("SELECT u FROM IaEaViewEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpFromAgent(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpToAgent(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}


	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-JUN-2012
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
				.createQuery(" SELECT c " 
						+ " FROM ChangeOfCargoOwnershipEBean c "
						+ " WHERE c.created_by = ?1 " 
						+ " AND c.created_on >= ?2 "
						+ " ORDER BY c.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}// End of Method.}
	
	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		try
		{
			String ownership_change_id = ModelUtil.getMaxValPK("PO_T_CARGO_OWNERSHIP_CHANGE","OWNERSHIP_CHANGE_ID","OCI/",10);
			
			ChangeOfCargoOwnershipEBean header=(ChangeOfCargoOwnershipEBean) obj;
			header.setOwnership_change_id(ownership_change_id);
			header.setOwnership_change_activity("N");
			header.setOwnership_change_closure("N");
			
			em.persist(header);
			return new String[] { "success",header.getOwnership_change_id()};	
		}catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-AUG-2012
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
				ChangeOfCargoOwnershipEBean changeOfCargoOwnershipEBean = em.find(ChangeOfCargoOwnershipEBean.class, ((String[])obj)[0]);
				if(changeOfCargoOwnershipEBean != null)
				{
				     em.remove(changeOfCargoOwnershipEBean);
					
				}
			}
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}

	
}