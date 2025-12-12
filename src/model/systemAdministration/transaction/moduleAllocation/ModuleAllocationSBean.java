/*********************************************************************
*
* File Name:				ModuleAllocationSBean.java
* Date of Creation:		    18-MAY-2012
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

package model.systemAdministration.transaction.moduleAllocation;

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

import model.util.ModelUtil;

/**
 * Session Bean implementation class ModuleAllocationSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class ModuleAllocationSBean implements ModuleAllocationSBeanRemote, ModuleAllocationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public ModuleAllocationSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		16-MAY-2012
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
				
				cs = conn.prepareCall("{call TC_SA_MOD_ACCESS_PKG.SA_MODULE_ACCESS_PR(?,?,?)}");
				
				cs.setString(1, moduleAllocationEBean.getModule_id());
				cs.setString(2, moduleAllocationEBean.getUser_id());
				cs.setString(3, moduleAllocationEBean.getCreated_by());		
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
	* Date of Creation:		19-MAY-2012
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
	* Date of Creation:		18-MAY-2012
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
				 *  This Code Block Executes the Procedure namely (TC_SA_MOD_ACCESS_PKG.SA_MODULE_ACCESS_REVOKE_PR) - Start 
				 * Purpose: To Revoke the Access Permission for a Specific Module for a Specific User. 
				 * ******************************************************************************************************** 
				 * */
				Connection conn = ModelUtil.getDSConnection();
				
				CallableStatement cs = null;
				
				cs = conn.prepareCall("{call TC_SA_MOD_ACCESS_PKG.SA_MODULE_ACCESS_REVOKE_PR(?,?)}");
				
//				cs.setString(1, moduleAllocationEBean.getModule_id());
//				cs.setString(2, moduleAllocationEBean.getUser_id());
					
				cs.setString(1, ob[1].toString());
				cs.setString(2, ob[0].toString());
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
	* Date of Creation:		17-MAY-2012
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
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records on Add page based on query
	*
	********************************************************************/	
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		
//		Query query = em
//				.createQuery(" SELECT ma " 
//						+ " FROM ModuleAllocationEBean ma "		
//						+ " ORDER BY ma.created_on DESC ");		
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		Query query = em
				.createNativeQuery(" SELECT DISTINCT x.user_id,x.module_id, y.user_name, z.english,y.login_id " 
						+ " FROM ("
						+ " SELECT ma.user_id,ma.module_id " 
						+ " FROM TC_SA_MH_USERMODULE ma,TC_GN_M_USER u,TC_SA_MH_MODULES m "
						+ " WHERE ma.user_id = u.user_id " 
						+ " AND ma.module_id = m.module_id "
						+ " ORDER BY u.user_name,m.english" 
						+ "      ) x,TC_GN_M_USER y,TC_SA_MH_MODULES z"
						+ " WHERE y.user_id = x.user_id "
						+ " AND z.module_id = x.module_id"
						+ " ORDER BY y.user_name, z.english ");
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		ArrayList<ModuleAllocationEBean> finalResultList = new ArrayList<ModuleAllocationEBean>();
		
		for(int ctr = 0; ctr <resultList.size(); ctr++)
		{
			Object obArry[] = (Object [])resultList.get(ctr);
			
			ModuleAllocationEBean modAllocationEBean = new ModuleAllocationEBean();
			
			modAllocationEBean.setUser_id(obArry[0].toString());
			modAllocationEBean.setModule_id(obArry[1].toString());
			
			modAllocationEBean.setUserName(obArry[2].toString());
			modAllocationEBean.setModuleDesc(obArry[3].toString());
			
			modAllocationEBean.setParentpageid(Integer.toString(ctr));
			
			modAllocationEBean.setLoginId(obArry[4].toString());
			
			finalResultList.add(modAllocationEBean);
			
		}
		

		return finalResultList;	
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		19-MAY-2012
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
	* Date of Creation:		17-MAY-2012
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
	* Date of Creation:		17-MAY-2012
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
				+ " AND m.module_id NOT IN ( SELECT ma.module_id FROM ModuleAllocationEBean ma WHERE ma.user_id = ?2 )" 				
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
	* Method Name:			filteredShow
	* Date of Creation:		18-MAY-2012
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
		
		String userName = (String)ob[0];
		String moduleDesc = (String)ob[1];
		String loginId = (String)ob[2];
		
//		Query query = em
//				.createQuery(" SELECT DISTINCT ma.user_id,ma.module_id " 
//						+ " FROM ModuleAllocationEBean ma,UserEBean u,ModuleEBean m "
//						+ " WHERE ma.user_id = u.user_id " 
//						+ " AND ma.module_id = m.module_id "
//						+ " AND UPPER(NVL(u.user_name,' ')) LIKE ?1 "
//						+ " AND UPPER(NVL(m.english,' ')) LIKE ?2 "
//						+ " ORDER BY u.user_name,m.english ");		
//		query.setParameter(1, userName);
//		query.setParameter(2, moduleDesc);
		
		
//		Query query = em
//				.createNativeQuery("SELECT DISTINCT user_id,module_id " 
//						+ " FROM ("
//						+ " SELECT ma.user_id,ma.module_id " 
//						+ " FROM TC_SA_MH_USERMODULE ma,TC_GN_M_USER u,TC_SA_MH_MODULES m "
//						+ " WHERE ma.user_id = u.user_id " 
//						+ " AND ma.module_id = m.module_id "
//						+ " AND UPPER(NVL(u.user_name,' ')) LIKE ?1 "
//						+ " AND UPPER(NVL(m.english,' ')) LIKE ?2 "
//						+ " ORDER BY u.user_name,m.english" 
//						+ "      )");		
//		query.setParameter(1, userName);
//		query.setParameter(2, moduleDesc);
		
		
		
		
		Query query = em
				.createNativeQuery("SELECT DISTINCT x.user_id,x.module_id, y.user_name, z.english,y.login_id " 
						+ " FROM ("
						+ " SELECT ma.user_id,ma.module_id " 
						+ " FROM TC_SA_MH_USERMODULE ma,TC_GN_M_USER u,TC_SA_MH_MODULES m "
						+ " WHERE ma.user_id = u.user_id " 
						+ " AND ma.module_id = m.module_id "
						+ " AND UPPER(NVL(u.user_name,' ')) LIKE ?1 "
						+ " AND UPPER(NVL(m.english,' ')) LIKE ?2 "
						+ " AND UPPER(NVL(u.login_id,' ')) LIKE ?3 "
						+ " ORDER BY u.user_name,m.english" 
						+ "      ) x,TC_GN_M_USER y,TC_SA_MH_MODULES z"
						+ " WHERE y.user_id = x.user_id "
						+ " AND z.module_id = x.module_id"
						+ " ORDER BY y.login_id,y.user_name, z.english ");
		
		query.setParameter(1, userName);
		query.setParameter(2, moduleDesc);
		query.setParameter(3, loginId);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		ArrayList<ModuleAllocationEBean> finalResultList = new ArrayList<ModuleAllocationEBean>();
		
		for(int ctr = 0; ctr <resultList.size(); ctr++)
		{
			Object obArry[] = (Object [])resultList.get(ctr);
			
			ModuleAllocationEBean modAllocationEBean = new ModuleAllocationEBean();
			
			modAllocationEBean.setUser_id(obArry[0].toString());
			modAllocationEBean.setModule_id(obArry[1].toString());
			
			modAllocationEBean.setUserName(obArry[2].toString());
			modAllocationEBean.setModuleDesc(obArry[3].toString());
			
			modAllocationEBean.setParentpageid(Integer.toString(ctr));
			
			modAllocationEBean.setLoginId(obArry[4].toString());
			
			finalResultList.add(modAllocationEBean);
			
		}
		
		return finalResultList;
	}	
} // End Of Class
