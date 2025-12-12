/*********************************************************************
*
* File Name:				PageLevelRoleAllocationSBean.java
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


package model.systemAdministration.transaction.pageLevelRoleAllocation;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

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

import model.systemAdministration.master.accessKey.AccessKeyEBean;
import model.systemAdministration.transaction.userRoleAllocation.RoleAccessEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PageLevelRoleAllocationSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class PageLevelRoleAllocationSBean implements PageLevelRoleAllocationSBeanRemote, PageLevelRoleAllocationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public PageLevelRoleAllocationSBean() {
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
		
		RoleAccessEBean roleAccessEBean = (RoleAccessEBean) obj;
		
		String accessKey =  roleAccessEBean.getAccess_key();
		String sqlAK = //systemAdministration.transaction.copyUserRights.execute.save
		"SELECT P.ACCESS_KEY FROM TC_SA_MH_PAGES P WHERE P.PAGEID ="+ 
		"(SELECT T.PAGEID FROM TC_M_ACCESS_KEY_MASTER T WHERE T.ACCESS_KEY=:access_key)"+
		"AND (SELECT COUNT(*) FROM TC_SA_MH_PAGES WHERE ACCESS_KEY=:access_key)=0";
		
		Query qryAK = em.createNativeQuery(sqlAK);
		qryAK.setParameter("access_key", accessKey);
		List<?> lstAK = qryAK.getResultList();
		if(lstAK.size()>0)accessKey = lstAK.get(0).toString();
		
		try {
			userTransaction.begin();
			try {							
				/* ************************************************************************************************
				 * This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_USER_RIGHTS_PR) - Start 
				 * Purpose: Grant Access using Roles.
				 * ************************************************************************************************
				 * */
						
				Connection conn = ModelUtil.getDSConnection();
					
				CallableStatement cs = null;
					
				cs = conn.prepareCall("{call TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_USER_RIGHTS_PR(?,?,?,?)}");
				
				cs.setString(1, roleAccessEBean.getModuleID());
				cs.setString(2, roleAccessEBean.getRole_id());
				cs.setString(3, accessKey);
				cs.setString(4, roleAccessEBean.getCreated_by());
				
				System.out.println("TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_USER_RIGHTS_PR("
				+"'"+roleAccessEBean.getModuleID()+"',"
				+"'"+roleAccessEBean.getRole_id()+"',"
				+"'"+accessKey+"',"
				+"'"+roleAccessEBean.getCreated_by()+"')");
								
				cs.execute();
									
				conn.close();
				/* This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_USER_RIGHTS_PR) - End */
				
				
				if(lstAK.size()>0){
					
					String eql = "select a from RoleAccessEBean a where a.role_id='"+roleAccessEBean.getRole_id()+"' and a.access_key='"+accessKey+"'";
					System.out.println(eql);
					Query q = em.createQuery(eql);
					if(q.getResultList().size()==0){
						RoleAccessEBean pbean = new RoleAccessEBean();
						pbean.setSrl_no(this.generateSrlNo());
						pbean.setRole_id(roleAccessEBean.getRole_id());
						pbean.setAccess_key(accessKey);
						pbean.setActive_flag("Y");
						pbean.setCreated_by(roleAccessEBean.getCreated_by());
						pbean.setCreated_on(roleAccessEBean.getCreated_on());
						em.persist(pbean);
						em.flush();
					}
				}
				
				String srlNo = this.generateSrlNo(); 
				
				roleAccessEBean.setSrl_no(srlNo);
				roleAccessEBean.setActive_flag("Y");
				em.persist(roleAccessEBean);
				em.flush();
				
				
				
				userTransaction.commit();
				return new String[] { "success",""};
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
				RoleAccessEBean roleAccessEBean = (RoleAccessEBean)getByPK(ob[0]);
				
				/* ******************************************************************************************************
				 * This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_USER_RIGHTS_REV_PR) - Start 
				 * Purpose: Revoke Access  From Role Level. 
				 * ******************************************************************************************************
				 * */
						
				Connection conn = ModelUtil.getDSConnection();
					
				CallableStatement cs = null;
					
				cs = conn.prepareCall("{call TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_USER_RIGHTS_REV_PR(?,?,?)}");
				
				cs.setString(1, (String)ob[1]); // Module ID
				cs.setString(2, roleAccessEBean.getRole_id());
				cs.setString(3, roleAccessEBean.getAccess_key());
								
				cs.execute();
									
				conn.close();
				/* This Code Block Executes the Procedure namely (TC_SA_ROLE_MOD_ACCESS_PKG.SA_ROLE_USER_RIGHTS_REV_PR) - End */
		
				if(roleAccessEBean != null)
				{
					em.remove(roleAccessEBean);
				}
				
				userTransaction.commit();
				return new String[] { "success"};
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
		}// End of Outer most try-catch Block.
		
	}// End of Method.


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
		return null;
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
		
		RoleAccessEBean roleAccessEBean = em.find(RoleAccessEBean.class, obj);
		
		return roleAccessEBean;
		
	}

	/*********************************************************************
	*
	* Method Name:			populateUserLookup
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
	* Date of Creation:		22-MAR-2013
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
				+ " ORDER BY m.english ");
		query.setParameter(1, "Y");
		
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
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateSubModuleLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String strObj = (String)obj;
		String[] param = strObj.split(",");
		
		Query query = em
			.createQuery(" SELECT p "
				+ " FROM PageEBean P "
				+ " WHERE p.parentpageid IS NULL " 
				+ " AND p.module_id = ?1 "
				+ "	AND	(p.visible = 'Y' OR p.visible IS NULL) "
				+ " ORDER BY p.english ");
		query.setParameter(1, param[1]);
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
			.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populatePageLookup
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePageLookup(Object obj) {
								
		String strObj = (String)obj;
		String[] param = strObj.split(",");
		
		String queryStr = " SELECT p "
				+ " FROM PageEBean p "
				+ " WHERE p.module_id = ?1 "
				+ " AND p.parentpageid = ?2 "
				+ "	AND	(p.visible = 'Y' OR p.visible IS NULL) "				 
				+ " ORDER BY p.english "; 		
		
		Query query = em
				.createQuery(queryStr);
		
		query.setParameter(1, param[1]);
		query.setParameter(2, param[2]);	
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			showAccessKeys
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object showAccessKeys(Object obj) {
		// TODO Auto-generated method stub
		
		String[] param = (String[])obj;
		
		Connection conn = ModelUtil.getDSConnection();

		PreparedStatement pstmt = null;
		
		String sql = " SELECT a.*, (SELECT COUNT(*) FROM TC_SA_MH_ROLE_ACCESS ua WHERE ua.ROLE_ID = ? AND ua.ACCESS_KEY = a.ACCESS_KEY) status, "
				+ " (SELECT u.SRL_NO FROM TC_SA_MH_ROLE_ACCESS u WHERE u.ROLE_ID = ? AND u.ACCESS_KEY = a.ACCESS_KEY) srlNo"
				+ " FROM TC_M_ACCESS_KEY_MASTER a " 
				+ " WHERE a.module_id = ? " 
				+ " AND a.pageid IN (SELECT p.pageid FROM TC_SA_MH_PAGES p WHERE p.parentpageid = ? ) " 
				+ " OR a.pageid = ? " 
				+ " ORDER BY a.access_key_desc ";
		
		try {
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, param[0]); // Set Role ID.
			pstmt.setString(2, param[0]); // Set Role ID.
			pstmt.setString(3, param[1]); // Set Module ID.
			pstmt.setString(4, param[2]); // Set Page ID.
			pstmt.setString(5, param[2]); // Set Page ID.
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		ArrayList<Object> resultList = new ArrayList<Object>(); 
		
		try {
			AccessKeyEBean accessKeyEBean;
			ResultSet rs = null;
			boolean r = pstmt.execute();
			if(r){ // that is if(r==true)
				rs = pstmt.getResultSet();
				while(rs != null && rs.next())
				{
					accessKeyEBean = new AccessKeyEBean();
					
					String masterId = rs.getString(1);
					String accessKey = rs.getString(2);
					String accessKeyDesc = rs.getString(3);
					String pageId = rs.getString(4);
					String moduleId = rs.getString(5);
					
					String status = rs.getString(6);
					String srlNo = rs.getString(7);
					
					accessKeyEBean.setMaster_id(masterId);
					accessKeyEBean.setAccess_key(accessKey);
					accessKeyEBean.setAccess_key_desc(accessKeyDesc);
					accessKeyEBean.setPageid(pageId);
					accessKeyEBean.setModule_id(moduleId);
					
					accessKeyEBean.setGrantAccessKeyStatus(status);
					accessKeyEBean.setSrlNo(srlNo);
					
//					/* The following filed Sets from Param Values (Not From SQL) */
					accessKeyEBean.setRoleID(param[0]); // Set the Role ID
					accessKeyEBean.setModule_id(param[1]);//Set the Module ID					
					accessKeyEBean.setParamPageID(param[2]);//Set the Page ID coming as a Parameter.
					accessKeyEBean.setSubModuleId(param[3]); // Set the Sub Module ID					
					accessKeyEBean.setRoleDesc(param[4]);//Set the Module ID					
					accessKeyEBean.setModuleDesc(param[5]);//Set the Page ID coming as a Parameter.
					accessKeyEBean.setPageDesc(param[6]); // Set the Sub Module ID
					accessKeyEBean.setSubModuleDesc(param[7]); // Set the Sub Module Name
					
					resultList.add(accessKeyEBean);
				}// End Of While Loop.
			}// End of If-Block.
			if(rs != null)
				rs.close();
			pstmt.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}// End Of Try-Catch Block.
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}// End Of Try-Catch Block.
		
		return resultList;
	}// End of Method
	
	/*********************************************************************
	*
	* Method Name:			getAccessKeyEBeanByPK
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record (AccessKeyEBean) by primary key
	*
	********************************************************************/		
	@Override
	public Object getAccessKeyEBeanByPK(Object obj) {
		// TODO Auto-generated method stub
		
		AccessKeyEBean accessKeyEBean = em.find(AccessKeyEBean.class, obj);
		
		return accessKeyEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			generateSrlNo
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate unique Serial No
	*
	********************************************************************/
	
	private String generateSrlNo()
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String pk = null;
		try {
			cs = conn.prepareCall("{? = call SA_PRIMARY_KEY_GEN_FN(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, "TC_SA_MH_ROLE_ACCESS");
			cs.setString(3, "");		
			cs.execute();
			pk = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return pk;
	}
}
