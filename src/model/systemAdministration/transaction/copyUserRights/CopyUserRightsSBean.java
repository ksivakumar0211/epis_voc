/*********************************************************************
*
* File Name:				CopyUserRightsSBean.java
* Date of Creation:		    23-MAY-2012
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

package model.systemAdministration.transaction.copyUserRights;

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

import model.systemAdministration.master.user.UserAccessEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CopyUserRightsSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class CopyUserRightsSBean implements CopyUserRightsSBeanRemote, CopyUserRightsSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public CopyUserRightsSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase. (Not in Use)
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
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
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase. (Not in Use)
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
	* Date of Creation:		23-MAY-2012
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
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key. (Not in Use)
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			populateUserLookup
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUserLookup(Object obj) {
				
		Object obArry[] = (Object[])obj;
		
		String strObj = (String)obArry[0];
		
		String param[] = strObj.split(",");
		
		Query query = null;
		if(param[0].equals("FROM_USER_LOV"))
		{
			query = em
					.createQuery(" SELECT u "
							+ " FROM UserEBean u "
							+ " WHERE u.active_flag = ?1 " 
							+ " AND u.user_id IN (SELECT DISTINCT(ua.userid) FROM UserAccessEBean ua) "				
							+ " ORDER BY u.user_name ");
			query.setParameter(1, "Y");
		}
		else if(param[0].equals("TO_USER_LOV"))
		{
			String userIdList = "'Z'";
			
			@SuppressWarnings("rawtypes")
			ArrayList toUserList = (ArrayList)obArry[1];
			
			for(int ctr = 0; ctr < toUserList.size();  ctr++)
			{
				UserAccessEBean userAccessEBean = (UserAccessEBean)toUserList.get(ctr);
				if(!(userIdList.equals("'Z'")))
				{
					userIdList += ",'" + userAccessEBean.getToUserId()+ "'";
				}
				else
				{
					userIdList = "'" + userAccessEBean.getToUserId() + "'";
				}
			}
			
			query = em
					.createQuery(" SELECT u "
							+ " FROM UserEBean u "
							+ " WHERE u.active_flag = ?1 " 
							+ " AND u.user_id <> ?2 "
							+ " AND u.user_id <> 'A0001' " /* ADMINT will never appear in To User Name */
							+ " AND u.user_id NOT IN (" + userIdList + ") "
							+ " ORDER BY u.user_name ");
			query.setParameter(1, "Y");
			query.setParameter(2, param[1]);
		} 

		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			copyUserRights
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To Copy User Rights From One User to Others in DataBase.
	*
	********************************************************************/
	@Override
	public Object copyUserRights(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] ob = (Object[])obj;

		@SuppressWarnings("rawtypes")
		ArrayList toUserList = (ArrayList)ob[1];		
		
		try {
			userTransaction.begin();
			try {
				for(int ctr = 0;toUserList != null && ctr < toUserList.size();ctr++)
				{
					UserAccessEBean userAccessEBean = (UserAccessEBean)toUserList.get(ctr);
						

					/* ************************************************************************************************
					 * This Code Block Executes the Procedure namely (TC_SA_MOD_ACCESS_PKG.SA_COPY_USER_ACCESS_PR) - Start 
					 * Purpose: To Copy the User Rights From One User to Others. 
					 * ************************************************************************************************
					 * */
							
					Connection conn = ModelUtil.getDSConnection();
						
					CallableStatement cs = null;
						
					cs = conn.prepareCall("{call TC_SA_MOD_ACCESS_PKG.SA_COPY_USER_ACCESS_PR(?,?)}");
							
					cs.setString(1, userAccessEBean.getUserid());
					cs.setString(2, userAccessEBean.getToUserId());
									
					cs.execute();
										
					conn.close();
					/* This Code Block Executes the Procedure namely (TC_SA_MOD_ACCESS_PKG.SA_COPY_USER_ACCESS_PR) - End */						
				}// End of For Loop.
				userTransaction.commit();
					
				return new String[] { "success",""};
			} catch (Exception e) {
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
	}// End of Method.
}// End of Class
