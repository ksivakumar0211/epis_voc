/*********************************************************************
*
* File Name:				SubModuleAllocationToRoleSBean.java
* Date of Creation:		    23-MAR-2013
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

package model.systemAdministration.transaction.subModuleAllocationToRole;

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

import model.systemAdministration.transaction.moduleAllocation.ModuleAllocationPK;
import model.systemAdministration.transaction.moduleAllocationToRole.ModuleAllocationToRoleEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class SubModuleAllocationToRoleSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class SubModuleAllocationToRoleSBean implements SubModuleAllocationToRoleSBeanRemote, SubModuleAllocationToRoleSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public SubModuleAllocationToRoleSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ModuleAllocationToRoleEBean moduleAllocationToRoleEBean = (ModuleAllocationToRoleEBean) obj;
		try {
			userTransaction.begin();
			try {					
				
				/* ************************************************************************************************
				 * This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_SUB_MOD_ACC_PR) - Start 
				 * Purpose: To Grant the Access Permission for a Specific Module for a Specific Role. 
				 * ************************************************************************************************
				 * */
				
				Connection conn = ModelUtil.getDSConnection();
				
				CallableStatement cs = null;
				
				cs = conn.prepareCall("{call TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_SUB_MOD_ACC_PR(?,?,?,?)}");
				
				cs.setString(1, moduleAllocationToRoleEBean.getModule_id());
				cs.setString(2, moduleAllocationToRoleEBean.getParentpageid());
				cs.setString(3, moduleAllocationToRoleEBean.getRole_id());
				cs.setString(4, moduleAllocationToRoleEBean.getCreated_by());		
				cs.execute();
							
				conn.close();
				/* This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_SUB_MOD_ACC_PR) - End */
				
				userTransaction.commit();
				
				return new String[] { "success",moduleAllocationToRoleEBean.getRole_id() + "," + moduleAllocationToRoleEBean.getModule_id()};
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
	* Date of Creation:		23-MAR-2013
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
	* Date of Creation:		23-MAR-2013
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
//				ModuleAllocationToRoleEBean moduleAllocationToRoleEBean = (ModuleAllocationToRoleEBean)getByPK(obj);
				
				/* ********************************************************************************************************
				 *  This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_SUB_MOD_ACC_REV_PR) - Start 
				 * Purpose: To Revoke the Access Permission for a Specific Module for a Specific Role. 
				 * ******************************************************************************************************** 
				 * */
				Connection conn = ModelUtil.getDSConnection();
				
				CallableStatement cs = null;
				
				cs = conn.prepareCall("{call TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_SUB_MOD_ACC_REV_PR(?,?,?)}");
								
				cs.setString(1, ob[1].toString());
				cs.setString(2, ob[2].toString());
				cs.setString(3, ob[0].toString());
				
				cs.execute();
							
				conn.close();
				/* This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_SUB_MOD_ACC_REV_PR) - End */
			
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
	* Date of Creation:		23-MAR-2013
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
				.createQuery(" SELECT mar " 
						+ " FROM ModuleAllocationToRoleEBean mar "
						);		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ModuleAllocationToRoleEBean moduleAllocationToRoleEBean = em.find(ModuleAllocationToRoleEBean.class,new ModuleAllocationPK(
	            ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
		
		return moduleAllocationToRoleEBean;
	}

	/*********************************************************************
	*
	* Method Name:			populateRoleLookup
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateRoleLookup(Object object) {
		// TODO Auto-generated method stub
		Query query = em
			.createQuery(" SELECT r "
				+ " FROM RoleEBean r "
				+ " WHERE r.active_flag = ?1 "				
				+ " ORDER BY r.role_desc ");
		query.setParameter(1, "Y");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
			.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populateModuleLookup
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateModuleLookup(Object obj) {
						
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
				+ " 										FROM ModuleAllocationToRoleEBean m " 
				+ " 										WHERE m.role_id = ?2 " 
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
	* Method Name:			populateSubModuleLookup
	* Date of Creation:		23-MAR-2013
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
				+ " 					  FROM ModuleAllocationToRoleEBean m " 
				+ " 					  WHERE m.module_id = ?1 " 
				+ " 					  AND m.role_id = ?2 "
				+ " 					) "
				+ " AND p.module_id = ?1 " 	
				+ "	AND	(p.visible = 'Y' OR p.visible IS NULL) "
				+ " ORDER BY p.english ");
				
		query.setParameter(1, obStrArry[1]); // Module ID
		query.setParameter(2, obStrArry[0]); // Role ID
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}	
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		23-MAR-2013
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
				.createQuery(" SELECT mar " 
						+ " FROM ModuleAllocationToRoleEBean mar "		
						+ " ORDER BY mar.created_on DESC ");		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		23-MAR-2013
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
		
		
		Query query = em
			.createQuery(" SELECT mar " 
				+ " FROM ModuleAllocationToRoleEBean mar LEFT JOIN mar.roleEBean r LEFT JOIN mar.moduleEBean m LEFT JOIN mar.pageEBean p"
				+ " WHERE UPPER(NVL(r.role_desc,' ')) LIKE ?1 "
				+ " AND UPPER(NVL(m.english,' ')) LIKE ?2 "
				+ " AND UPPER(NVL(p.english,' ')) LIKE ?3 "				
				+ " ORDER BY r.role_desc,m.english,p.english ");		
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
}// End of Class.
