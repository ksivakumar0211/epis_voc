/*********************************************************************
*
* File Name:				ModuleAllocationToRoleSBean.java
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

package model.systemAdministration.transaction.moduleAllocationToRole;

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
import model.util.ModelUtil;

/**
 * Session Bean implementation class ModuleAllocationToRoleSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class ModuleAllocationToRoleSBean implements ModuleAllocationToRoleSBeanRemote, ModuleAllocationToRoleSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;

	/**
     * Default constructor. 
     */
    public ModuleAllocationToRoleSBean() {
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
				 * This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_MOD_ACC_PR) - Start 
				 * Purpose: To Grant the Access Permission for a Specific Module for a Specific Role. 
				 * ************************************************************************************************
				 * */
				
				Connection conn = ModelUtil.getDSConnection();
				
				CallableStatement cs = null;
				
				cs = conn.prepareCall("{call TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_MOD_ACC_PR(?,?,?)}");
				
				cs.setString(1, moduleAllocationToRoleEBean.getModule_id());
				cs.setString(2, moduleAllocationToRoleEBean.getRole_id());
				cs.setString(3, moduleAllocationToRoleEBean.getCreated_by());		
				cs.execute();
							
				conn.close();
				/* This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_MOD_ACC_PR) - End */
								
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
				/* ********************************************************************************************************
				 *  This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_MOD_ACC_REV_PR) - Start 
				 * Purpose: To Revoke the Access Permission for a Specific Module for a Specific Role. 
				 * ******************************************************************************************************** 
				 * */
				Connection conn = ModelUtil.getDSConnection();
				
				CallableStatement cs = null;
				
				cs = conn.prepareCall("{call TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_MOD_ACC_REV_PR(?,?)}");
				
				cs.setString(1, ob[1].toString());
				cs.setString(2, ob[0].toString());
				cs.execute();
							
				conn.close();
				/* This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_MOD_ACC_REV_PR) - End */
								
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
				.createQuery(" SELECT ma " 
						+ " FROM ModuleAllocationToRoleEBean ma "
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
		
		String[] ob = (String[])obj;
				
		Query query = em
			.createNativeQuery(" SELECT DISTINCT rm.role_id,rm.module_id,r.role_desc,m.english "
				+ " FROM TC_SA_MH_ROLEMODULE rm,TC_SA_M_ROLE r,TC_SA_MH_MODULES m "
				+ " WHERE rm.role_id = r.role_id "
				+ " AND rm.module_id = m.module_id "
				+ " AND UPPER(NVL(r.role_desc,' ')) LIKE ?1 "
				+ " AND UPPER(NVL(m.english,' ')) LIKE ?2 "
				+ " ORDER BY r.role_desc,m.english ");
		
		query.setParameter(1, ob[0]); // Role Desc
		query.setParameter(2, ob[1]); // Module Name
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<ModuleAllocationToRoleEBean> finalResultList = new ArrayList<ModuleAllocationToRoleEBean>();
		
		for(int ctr = 0; ctr < resultList.size(); ctr++)
		{
			Object obArry[] = (Object [])resultList.get(ctr);
			
			ModuleAllocationToRoleEBean moduleAllocationToRoleEBean = new ModuleAllocationToRoleEBean();
			
			moduleAllocationToRoleEBean.setRole_id(obArry[0].toString());
			moduleAllocationToRoleEBean.setModule_id(obArry[1].toString());
			moduleAllocationToRoleEBean.setParentpageid(Integer.toString(ctr));
			
			moduleAllocationToRoleEBean.setRoleDesc(obArry[2].toString());
			moduleAllocationToRoleEBean.setModuleDesc(obArry[3].toString());
			
			finalResultList.add(moduleAllocationToRoleEBean);
		}
		return finalResultList;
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
		.createQuery(" SELECT m "
				+ " FROM ModuleEBean m "
				+ " WHERE m.visibility = ?1 " 
				+ " AND m.module_id NOT IN ( SELECT mar.module_id FROM ModuleAllocationToRoleEBean mar WHERE mar.role_id = ?2 )" 				
				+ " ORDER BY m.english ");
		query.setParameter(1, "Y");
		query.setParameter(2, obj);
		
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
				.createNativeQuery(" SELECT DISTINCT rm.role_id,rm.module_id,r.role_desc,m.english "
					+ " FROM TC_SA_MH_ROLEMODULE rm,TC_SA_M_ROLE r,TC_SA_MH_MODULES m "
					+ " WHERE rm.role_id = r.role_id "
					+ " AND rm.module_id = m.module_id "
					+ " ORDER BY r.role_desc,m.english ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<ModuleAllocationToRoleEBean> finalResultList = new ArrayList<ModuleAllocationToRoleEBean>();
		
		for(int ctr = 0; ctr < resultList.size(); ctr++)
		{
			Object obArry[] = (Object [])resultList.get(ctr);
			
			ModuleAllocationToRoleEBean moduleAllocationToRoleEBean = new ModuleAllocationToRoleEBean();
			
			moduleAllocationToRoleEBean.setRole_id(obArry[0].toString());
			moduleAllocationToRoleEBean.setModule_id(obArry[1].toString());
			moduleAllocationToRoleEBean.setParentpageid(Integer.toString(ctr));
			

			moduleAllocationToRoleEBean.setRoleDesc(obArry[2].toString());
			moduleAllocationToRoleEBean.setModuleDesc(obArry[3].toString());
			
			finalResultList.add(moduleAllocationToRoleEBean);
		}
		
		return finalResultList;	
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
}// End of Class.
