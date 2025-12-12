/*********************************************************************
*
* File Name:				UserRoleAllocationSBean.java
* Date of Creation:		    26-MAR-2013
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

package model.systemAdministration.transaction.userRoleAllocation;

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

import model.systemAdministration.master.user.UserEBean;

/**
 * Session Bean implementation class UserRoleAllocationSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class UserRoleAllocationSBean implements UserRoleAllocationSBeanRemote, UserRoleAllocationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
	
    public UserRoleAllocationSBean() {
        // TODO Auto-generated constructor stub
    }


    @SuppressWarnings("unchecked")
	@Override
    public ArrayList<Object> populateUser(String role_id){
    	
    	String sql = 
		"SELECT UR.USERID,U.LOGIN_ID,U.USER_NAME\n" +
		"FROM TC_SA_MH_USER_ROLE UR, TC_GN_M_USER U\n" + 
		"WHERE UR.USERID=U.USER_ID AND UR.ROLE_ID = ?1";
   		Query nq = em.createNativeQuery(sql);
    	nq.setParameter(1, role_id);
   		ArrayList<Object[]> nresultList = (ArrayList<Object[]>)nq.getResultList();
   		ArrayList<Object> resultList = new ArrayList<Object>();
   		for(Object[] data:nresultList){
   			UserRoleAllocationEBean bean = new UserRoleAllocationEBean();
   			bean.setRole_id(role_id);
   			bean.setUserid((String)data[0]);
   			bean.setLoginID((String)data[1]);
   			bean.setUserName((String)data[2]);
   			resultList.add(bean);
   		}
    	return resultList;
    }
    
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		Object []obArry = (Object[])obj;
		
		UserRoleAllocationEBean bean = (UserRoleAllocationEBean)obArry[0];
		
		@SuppressWarnings("rawtypes")
		ArrayList userList = (ArrayList)obArry[1];
		
		try {
			userTransaction.begin();
			try
			{
				for(int ctr = 0;ctr < userList.size(); ctr++ )
				{
					UserRoleAllocationEBean userRoleAllocationEBean = (UserRoleAllocationEBean)userList.get(ctr);
					userRoleAllocationEBean.setRole_id(bean.getRole_id());
					userRoleAllocationEBean.setCreated_by(bean.getCreated_by());
					userRoleAllocationEBean.setCreated_on(bean.getCreated_on());
					em.merge(userRoleAllocationEBean);
					em.flush();					
				}
				
				userTransaction.commit();		
				return new String[] { "success",""};
				
			} catch (Exception e) {;
			// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}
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

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		
		
		try {
			userTransaction.begin();
			UserRoleAllocationEBean bean = em.find(UserRoleAllocationEBean.class, obj);
			em.remove(bean);
			userTransaction.commit();		
			return new String[] { "success",""};
			
		} catch (Exception e) {;
			e.printStackTrace();
			try{
			userTransaction.rollback();
			}catch(Exception ei){}
			return new String[] { "err", e.getMessage()	};		
		}
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			populateUserMultiLookup
	* Date of Creation:		23-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the multi-lookup
	*
	********************************************************************/
	@Override
	public Object populateUserMultiLookup(Object object) {
		// TODO Auto-generated method stub
		
		@SuppressWarnings("rawtypes")
		ArrayList usrList = (ArrayList)object;
		
		String sql = 
		"SELECT S.USER_ID,S.LOGIN_ID,P.EMPLOYEE_ROLL,EMPLOYEE_NAME,DESIGNATION_NAME\n" +
		"FROM CHLP_M_EMPLOYEE P,CHLP_M_DEPARTMENT Q,CHLP_M_DESIGNATION R,TC_GN_M_USER S\n" + 
		"WHERE P.DEPARTMENT_ID = Q.DEPARTMENT_ID(+)\n" + 
		"AND P.DESIGNATION_ID = R.DESIGNATION_ID(+)\n" + 
		"AND S.EMPLOYEE_ROLL = P.EMPLOYEE_ROLL(+)\n" + 
		/* Achintya Start - 19062013 
		 * Type of Change: Following line is blocked
		 * Reason for Change: To fetch all the Internal & External users */		 
		 
		//"AND S.EXT_INT_FLAG = 'I'\n" +		
		/* Achintya End - 19062013 */
		"AND S.ACTIVE_FLAG = 'Y'\n" + 
		"AND S.USER_ID != 'A0001'\n"; 
		
		if(usrList!=null){
			String userIdList = "'Z'";
			for(int ctr = 0;ctr < usrList.size();ctr++)
			{
				UserRoleAllocationEBean userRoleAllocationEBean = (UserRoleAllocationEBean)usrList.get(ctr);
				userIdList += ",'" + userRoleAllocationEBean.getUserid() + "'";
				if((ctr>0 && ctr % 500==0) || (ctr==usrList.size()-1) ){
					sql += "AND S.USER_ID NOT IN (" + userIdList + ")\n";
					userIdList = "'Z'";
				}
			}
		}
		sql += "ORDER BY P.EMPLOYEE_ROLL";
		System.out.println(sql);
		
		Query nquery = em.createNativeQuery(sql);
		@SuppressWarnings("unchecked")
		ArrayList<Object[]> nresultList = (ArrayList<Object[]>) nquery.getResultList();
		ArrayList<Object> resultList = new ArrayList<Object>();
		for(Object[] data: nresultList){
			UserEBean bean = new UserEBean();
			bean.setUser_id((String)data[0]);
			bean.setLogin_id((String)data[1]);
			bean.setEmployee_roll((String)data[2]);
			bean.setUser_name((String)data[3]);
			bean.setDesignation_name((String)data[4]);
			resultList.add(bean);
		}
		return resultList;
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

}
