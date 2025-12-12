/*********************************************************************
*
* File Name:				ResetPasswordSBean.java
* Date of Creation:		    15-JUN-2012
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

package model.systemAdministration.transaction.resetPassword;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.systemAdministration.master.user.UserEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ResetPasswordSBean
 */
@Stateless
public class ResetPasswordSBean implements ResetPasswordSBeanRemote, ResetPasswordSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public ResetPasswordSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		15-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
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
	* Date of Creation:		15-JUN-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		UserEBean userEBean = (UserEBean) obj;
		
		//Password = Encrypted Login ID
		userEBean.setLogin_password((String)this.generateEncryptedPassword(userEBean.getLogin_id()));
		
		try {
			em.merge(userEBean);
			em.flush();
			return new String[] { "success",userEBean.getUser_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		15-JUN-2012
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
	* Date of Creation:		15-JUN-2012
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
				.createQuery(" SELECT u " 
						+ " FROM UserEBean u "
						+ " WHERE u.active_flag = ?1 "
						+ " ORDER BY u.login_id ");
		
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		15-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		UserEBean userEBean = em.find(UserEBean.class, obj);
		
		ModelUtil.loadData(userEBean.getUserDetailZones());

		return userEBean;		
	}
	
	/*********************************************************************
	*
	* Method Name:			generateEncryptedPassword
	* Date of Creation:		16-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate MD5 Encrypted Password 
	*
	********************************************************************/
	
	private Object generateEncryptedPassword(Object actualPassword)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String encryptedPassword = null;
		try {
			cs = conn.prepareCall("{? = call MD5(?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, (String)actualPassword);
			
			cs.execute();
			
			encryptedPassword = cs.getString(1);
			
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return encryptedPassword;
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		16-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query/filtered criteria.
	*
	********************************************************************/	
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		Query query = em
				.createQuery(" SELECT u " 
						+ " FROM UserEBean u "
						+ " WHERE UPPER(NVL(u.login_id,' ')) LIKE ?1 "
						+ " AND UPPER(NVL(u.user_name,' ')) LIKE ?2 "
						+ " AND UPPER(NVL(u.email_id, ' ')) LIKE ?3 "
						+ " AND UPPER(DECODE(u.theme,'them_1','Blue','them_2','Green','them_4','Black')) LIKE ?4 "
						+ " AND UPPER(DECODE(u.active_flag,'Y','Yes','N','No')) LIKE ?5 "
						+ " ORDER BY u.login_id ");
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

}// End of SBean Class.
