/*********************************************************************
*
* File Name:				SubModuleAllocationSBean.java
* Date of Creation:		    23-NOV-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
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

package model.systemAdministration.transaction.subModuleAllocation;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.NotSupportedException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.systemAdministration.transaction.moduleAllocation.ModuleAllocationEBean;
import model.systemAdministration.transaction.moduleAllocation.ModuleAllocationPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class SubModuleAllocationSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class SubModuleAllocationSBean implements SubModuleAllocationSBeanRemote, SubModuleAllocationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public SubModuleAllocationSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ModuleAllocationEBean moduleAllocationEBean = (ModuleAllocationEBean) obj;
		try {
			userTransaction.begin();
			try {					
				
				/* ************************************************************************************************
				 * This Code Block Executes the Procedure namely (TC_SA_MOD_ACCESS_PKG.SA_MODULE_ACCESS_PR) - Start 
				 * Purpose: To Grant the Access Permission for a Specific Module for a Specific User. 
				 * ************************************************************************************************
				 * */
				
				Connection conn = ModelUtil.getDSConnection();
				
				CallableStatement cs = null;
				
				cs = conn.prepareCall("{call TC_SA_MOD_ACCESS_PKG.SA_SUB_MODULE_ACCESS_PR(?,?,?,?)}");
				
				cs.setString(1, moduleAllocationEBean.getModule_id());
				cs.setString(2, moduleAllocationEBean.getParentpageid());
				cs.setString(3, moduleAllocationEBean.getUser_id());
				cs.setString(4, moduleAllocationEBean.getCreated_by());		
				cs.execute();
							
				conn.close();
				/* This Code Block Executes the Procedure namely (TC_SA_MOD_ACCESS_PKG.SA_MODULE_ACCESS_PR) - End */
								
//				em.persist(moduleAllocationEBean);
//				em.flush();
				
				userTransaction.commit();
				
				return new String[] { "success",moduleAllocationEBean.getUser_id() + "," + moduleAllocationEBean.getModule_id()};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.	
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase. (Not in Use)
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		Object ob[] = (Object[])obj;
		try {
			userTransaction.begin();
			try {	
//				ModuleAllocationEBean moduleAllocationEBean = (ModuleAllocationEBean)getByPK(obj);
				
				/* ********************************************************************************************************
				 *  This Code Block Executes the Procedure namely (TC_SA_MOD_ACCESS_PKG.SA_SUB_MODULE_ACCESS_REVOKE_PR) - Start 
				 * Purpose: To Revoke the Access Permission for a Specific Module for a Specific User. 
				 * ******************************************************************************************************** 
				 * */
				Connection conn = ModelUtil.getDSConnection();
				
				CallableStatement cs = null;
				
				cs = conn.prepareCall("{call TC_SA_MOD_ACCESS_PKG.SA_SUB_MODULE_ACCESS_REVOKE_PR(?,?,?)}");
				
//				cs.setString(1, moduleAllocationEBean.getModule_id());
//				cs.setString(2, moduleAllocationEBean.getUser_id());
					
				cs.setString(1, ob[1].toString());
				cs.setString(2, ob[2].toString());
				cs.setString(3, ob[0].toString());
				
				cs.execute();
							
				conn.close();
				/* This Code Block Executes the Procedure namely (TC_SA_MOD_ACCESS_PKG.SA_MODULE_ACCESS_REVOKE_PR) - End */
				
				
//				if(moduleAllocationEBean != null)
//				{
//					em.remove(moduleAllocationEBean);
//				}	
				
				userTransaction.commit();
				return new String[] { "success"};
			} catch (Exception e) {
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block;
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query (Not in Use)
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
				.createQuery(" SELECT ma " 
						+ " FROM ModuleAllocationEBean ma "
//						+ " ORDER BY ma.userName,ma.moduleDesc "
						);		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records on Add page based on query
	*
	********************************************************************/	
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
				.createQuery(" SELECT ma " 
						+ " FROM ModuleAllocationEBean ma "		
						+ " ORDER BY ma.created_on DESC ");		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ModuleAllocationEBean moduleAllocationEBean = em.find(ModuleAllocationEBean.class,new ModuleAllocationPK(
	            ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
		
		return moduleAllocationEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateUserLookup
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUserLookup(Object obj) {
								
		Query query = em
		.createQuery(" SELECT u "
				+ " FROM UserEBean u "
				+ " WHERE u.active_flag = ?1 "				
				+ " ORDER BY u.user_name ");
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populateModuleLookup
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateModuleLookup(Object obj) {
		
//		Query query = em
//			.createQuery(" SELECT m "
//				+ " FROM ModuleEBean m "
//				+ " WHERE m.visibility = ?1 " 
////				+ " AND m.module_id NOT IN ( SELECT ma.module_id FROM ModuleAllocationEBean ma WHERE ma.user_id = ?2 )" 				
//				+ " ORDER BY m.english ");
//		query.setParameter(1, "Y");
////		query.setParameter(2, obj);
					
		Query query = em
			.createQuery(" SELECT b "
				+ " FROM ModuleEBean b "
				+ " WHERE b.visibility = ?1 "
				+ " AND b.module_id IN ( " 
				+ " 					SELECT a.module_id " 
				+ "		 				FROM PageEBean a"
				+ " 					WHERE a.parentpageid IS NULL "
				+ " 					AND	(a.visible = 'Y' OR a.visible IS NULL) "
				+ " 					AND a.pageid NOT IN ( "
				+ " 										SELECT m.parentpageid " 
				+ " 										FROM ModuleAllocationEBean m " 
				+ " 										WHERE m.user_id = ?2 " 
				+ "											) "
				+ "						) "
				+ " ORDER BY b.english ");
		query.setParameter(1, "Y");
		query.setParameter(2, obj.toString());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String ob[] = (String[])obj;
		
		
//		String userName = (String)ob[0];
//		String moduleDesc = (String)ob[1];
		
		Query query = em
				.createQuery(" SELECT ma " 
						+ " FROM ModuleAllocationEBean ma,UserEBean u,ModuleEBean m,PageEBean p "
						+ " WHERE ma.user_id = u.user_id " 
						+ " AND ma.module_id = m.module_id "
						+ " AND ma.parentpageid = p.pageid "
						+ " AND UPPER(NVL(u.user_name,' ')) LIKE ?1 "
						+ " AND UPPER(NVL(m.english,' ')) LIKE ?2 "
						+ " AND UPPER(NVL(p.english,' ')) LIKE ?3 "
						+ " AND UPPER(NVL(u.login_id,' ')) LIKE ?4 "
						+ " ORDER BY u.login_id,u.user_name,m.english ");		
		
		query.setParameter(1, ob[1]);
		query.setParameter(2, ob[2]);
		query.setParameter(3, ob[3]);
		query.setParameter(4, ob[0]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populateSubModuleLookup
	* Date of Creation:		23-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the Sub Module lookup
	*
	********************************************************************/
	@Override
	public Object populateSubModuleLookup(Object obj) {
		// TODO Auto-generated method stub

		String obStr = (String)obj;
	
		String obStrArry[] = obStr.split(",");
			
		Query query = em
			.createQuery(" SELECT p "
				+ " FROM PageEBean p "
				+ " WHERE p.parentpageid IS NULL " 
				+ " AND p.pageid NOT IN ( SELECT m.parentpageid " 
				+ " 					  FROM ModuleAllocationEBean m " 
				+ " 					  WHERE m.module_id = ?1 " 
				+ " 					  AND m.user_id = ?2 "
				+ " 					) "
				+ " AND p.module_id = ?1 " 	
				+ "	AND	(p.visible = 'Y' OR p.visible IS NULL) "
				+ " ORDER BY p.english ");
				
		query.setParameter(1, obStrArry[1]); // Module ID
		query.setParameter(2, obStrArry[0]); // User ID
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}	
} // End Of Class
