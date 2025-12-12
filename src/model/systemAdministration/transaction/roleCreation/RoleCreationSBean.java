/*********************************************************************
*
* File Name:				RoleCreationSBean.java
* Date of Creation:		    25-MAR-2013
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

package model.systemAdministration.transaction.roleCreation;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class RoleCreationSBean
 */
@Stateless
public class RoleCreationSBean implements RoleCreationSBeanRemote, RoleCreationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public RoleCreationSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		25-MAR-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		RoleEBean roleEBean = (RoleEBean) obj;
		
		try {
			roleEBean.setRole_id(this.generateRoleID()); // Set PK
			roleEBean.setActive_flag("Y"); /* Set the Active Flag to Yes (by default)*/
			
			em.persist(roleEBean);
			em.flush();
			return new String[] { "success",roleEBean.getRole_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		25-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase. (Not in Use)
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		RoleEBean roleEBean = (RoleEBean) obj;
		
		try {
			em.merge(roleEBean);
			em.flush();
			return new String[] { "success",roleEBean.getRole_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		25-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase. (Not in Use).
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
	* Date of Creation:		25-MAR-2013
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
			.createQuery(" SELECT r "
				+ " FROM RoleEBean r "						
				+ " ORDER BY r.role_desc ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		25-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		RoleEBean roleEBean = new RoleEBean();
		roleEBean = em.find(RoleEBean.class,(String) obj);
					
		return roleEBean;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		25-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records on Add page based on query
	*
	********************************************************************/	
	@Override
	public Object showForAdd(Object object) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createQuery(" SELECT r "
				+ " FROM RoleEBean r "						
				+ " ORDER BY r.created_on ");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			generateUserID
	* Date of Creation:		25-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate unique Role ID
	*
	********************************************************************/
	
	private String generateRoleID()
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String pk = null;
		try {
			cs = conn.prepareCall("{? = call SA_PRIMARY_KEY_GEN_FN(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, "TC_SA_M_ROLE");
			cs.setString(3, "R");		
			cs.execute();
			pk = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		return pk;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		25-MAR-2013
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
				.createQuery(" SELECT r " 
						+ " FROM RoleEBean r "
						+ " WHERE UPPER(NVL(r.role_desc,' ')) LIKE ?1 "
						+ " ORDER BY r.role_desc ");
		
		query.setParameter(1, ob[0]); // Role Desc
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}	
	
	/*********************************************************************
	*
	* Method Name:			duplicateRoleChk
	* Date of Creation:		20-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Checks whether the given Role (Description) is Already Exists for different Role ID. 
	*
	********************************************************************/
	@Override
	public Object duplicateRoleChk(Object obj)
	{
		Object []obArry = (Object[])obj;
		
		String condSqlString = "";
		
		if(obArry[1] != null) condSqlString = " AND r.role_id != ?2 ";
		
		Query query = em
				.createQuery(" SELECT r "
					+ " FROM RoleEBean r "
					+ " WHERE r.role_desc = ?1 "
					+ condSqlString);
		
		query.setParameter(1, obArry[0]);
		if(obArry[1] != null) query.setParameter(2, obArry[1]);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		if(resultList.size() <= 0)
		{
			return "Not Exsists";
		}
		else
		{
			return "Exsists";
		}
	}
	
	
} // End Of Class
