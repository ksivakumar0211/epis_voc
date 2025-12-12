/*********************************************************************
*
* File Name:				CHLPDaywiseBerthPrioritySBean.java
* Date of Creation:		    21-MAY-2012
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

package model.chlp.master.daywiseberthpriority;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.vessel.master.location.LocationPositionEBean;

/**
 * Session Bean implementation class CHLPDaywiseBerthPrioritySBean
 */
@Stateless
public class CHLPDaywiseBerthPrioritySBean implements CHLPDaywiseBerthPrioritySBeanRemote, CHLPDaywiseBerthPrioritySBeanLocal {

	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public CHLPDaywiseBerthPrioritySBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/            
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em.createQuery(" SELECT c FROM CHLPDaywiseBerthPriorityEBean c "
				+ " WHERE c.created_by=?1 and c.created_on >=?2 "
				+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			populatePositionLookup
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/	
	@Override
	public Object populatePositionLookup() {
		// TODO Auto-generated method stub
	////// Ayan Starts Commented on 13/07/2012 as discussed with Dipan Da over ph //////		
		
//		Query query = em.createQuery(" SELECT loc FROM LocationPositionEBean loc,CHLPDepartmentEBean d  " +
//				                     " WHERE loc.del_flag='N' " +
//				                     " AND d.department_name = 'Cargo Handling Labour Pool' " +
//				                     " AND loc.department_cd = d.department_id " +
//				                     " ORDER BY loc.created_on DESC ");
		
	////// Ayan Starts Commented on 13/07/2012 as discussed with Dipan Da over ph //////
		
		// Modification Start -- Dipan //
		
		String departId=" SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION = 'CHLP DEPERTMENT ID' ";
		Query departQuery=em.createNativeQuery(departId);
		@SuppressWarnings("unchecked")
		ArrayList<Object> departList = (ArrayList<Object>) departQuery.getResultList();
		String departmentId = departList.get(0).toString();	
	
		Query query = em.createQuery(" SELECT loc FROM LocationPositionEBean loc,CHLPDepartmentEBean d  " +
                " WHERE loc.del_flag = ?1 " +
                " AND d.department_id = ?2 " +
                " AND loc.department_cd = d.department_id " +
                " ORDER BY loc.created_on DESC ");
		
		query.setParameter(1, "N");
		query.setParameter(2, departmentId);
		
		// Modification End -- Dipan //
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPDaywiseBerthPriorityEBean eBean = (CHLPDaywiseBerthPriorityEBean) obj;
		Query query = null;
		try {
			query = em.createQuery(" SELECT c FROM CHLPDaywiseBerthPriorityEBean c "
					+ " WHERE c.day_of_the_week=?1 and c.position_cd =?2 and c.act_deact_flag =?3 ");
			query.setParameter(1, eBean.getDay_of_the_week());
			query.setParameter(2, eBean.getPosition_cd());
			query.setParameter(3, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", eBean.getDay_of_the_week() + " : " + eBean.getPosition_name() };
			}
			
			eBean.setAct_deact_flag("N");
			em.persist(eBean);
			em.flush();

			return new String[] { "success", eBean.getDay_of_the_week() + eBean.getPosition_cd() };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.

	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPDaywiseBerthPriorityEBean eBean = 	(CHLPDaywiseBerthPriorityEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getDay_of_the_week() + eBean.getPosition_cd()}; 
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/		
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT c FROM CHLPDaywiseBerthPriorityEBean c "
					//	+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.created_on asc ");
		
		//query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<CHLPDaywiseBerthPriorityEBean> resultList = (ArrayList<CHLPDaywiseBerthPriorityEBean>) query.getResultList();
		
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPDaywiseBerthPriorityEBean eBean = 	new CHLPDaywiseBerthPriorityEBean();
		eBean = em.find(CHLPDaywiseBerthPriorityEBean.class, (CHLPDaywiseBerthPriorityPK) obj);
		return eBean;
	}

	@Override
	public Object getPositionName(String posCode) {
		// TODO Auto-generated method stub
		
		ArrayList<LocationPositionEBean> holder= null;
		try {
			
////// Ayan Starts Commented on 13/07/2012 as discussed with Dipan Da over ph //////			
//			Query query = em.createQuery(" SELECT loc FROM LocationPositionEBean loc,CHLPDepartmentEBean d  " +
//                                         " WHERE loc.position_cd = ?1 " +
//					                     " AND loc.del_flag =?2    " +
//                                         " AND d.department_name = 'Cargo Handling Labour Pool' " +
//                                         " AND loc.department_cd = d.department_id " +
//                                         " ORDER BY loc.created_on DESC ");
///// Ayan Ends Commented on 13/07/2012 as discussed with Dipan Da over ph //////

			// Modification Start -- Dipan //
			String departId=" SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION = 'CHLP DEPERTMENT ID' ";
			Query departQuery=em.createNativeQuery(departId);
			@SuppressWarnings("unchecked")
			ArrayList<Object> departList = (ArrayList<Object>) departQuery.getResultList();
			String departmentId = departList.get(0).toString();	
			
			
			Query query = em.createQuery(" SELECT loc FROM LocationPositionEBean loc,CHLPDepartmentEBean d  " +
                    " WHERE loc.position_cd = ?1 " +
                    " AND loc.del_flag = ?2    " +
                    " AND d.department_id = ?3 " +
                    " AND loc.department_cd = d.department_id " +
                    " ORDER BY loc.created_on DESC ");

			query.setParameter(1, posCode);
			query.setParameter(2, "N");
			query.setParameter(3, departmentId);
			holder= (ArrayList<LocationPositionEBean>) query.getResultList();
			// Modification End -- Dipan //
			
		  } catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();			
	    }
		return holder;
	}

}
