/*********************************************************************
*
* File Name:				ChangePasswordSBean.java
* Date of Creation:		    25-JUN-2012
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

package model.tools.changePassword;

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
 * Session Bean implementation class ChangePasswordSBean
 */
@Stateless
public class ChangePasswordSBean implements ChangePasswordSBeanRemote, ChangePasswordSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public ChangePasswordSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		25-JUN-2011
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
		
		userEBean.setLogin_password((String)this.generateEncryptedPassword(userEBean.getLogin_password()));
		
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

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		07-MAY-2012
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
	* Method Name:			checkEmailIdExists
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Check Whether Email Id is exists or not.
	*
	********************************************************************/
	@Override
	public Object checkEmailIdExists(Object obj) {
		// TODO Auto-generated method stub
		
		Object obArry[] = (Object[])obj;
		Query query = em
			.createQuery(" SELECT u "
					+ " FROM UserEBean u "
					+ " WHERE u.email_id = ?1 " 
					+ " AND u.user_id <> ?2");
			
		query.setParameter(1, obArry[0]);
		query.setParameter(2, obArry[1]);
		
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
	
	/*********************************************************************
	*
	* Method Name:			generateEncryptedPassword
	* Date of Creation:		26-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate MD5 Encrypted Password 
	*
	********************************************************************/
	@Override
	public Object generateEncryptedPassword(Object actualPassword)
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

}// End of SBean Class
