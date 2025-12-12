/*********************************************************************
*
* File Name:				UserSBean.java
* Date of Creation:		    07-MAY-2012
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

package model.systemAdministration.master.user;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class UserSBean
 */
@Stateless
public class UserSBean implements UserSBeanRemote, UserSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public UserSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		UserEBean userEBean = (UserEBean) obj;
		
		userEBean.setLogin_password((String)this.generateEncryptedPassword(userEBean.getLogin_password()));
		
		if(userEBean.getExt_int_flag().equals("I"))
			userEBean.setEmployee_roll(userEBean.getEmployeeRollOrAgentCd());
		else
			userEBean.setAgent_cd(userEBean.getEmployeeRollOrAgentCd());
		
		
		try {			
			String userID = this.generateUserID(); 
			
			userEBean.setUser_id(userID);
			userEBean.setActive_flag("Y");
			
			// User Detail Zone
			if(userEBean.getUserDetailZones() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList userDetailZoneList = (ArrayList)userEBean.getUserDetailZones();
				for(int ctr = 0;userDetailZoneList != null && ctr < userDetailZoneList.size();ctr++)
				{
					UserDetailZoneEBean userDetailZoneEBean = (UserDetailZoneEBean)userDetailZoneList.get(ctr);

					userDetailZoneEBean.setUser_id(userEBean.getUser_id());
				}
			}
			
			em.persist(userEBean);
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
	* Method Name:			edit
	* Date of Creation:		07-MAY-2011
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
		
		String empRollOrAgentCd = userEBean.getEmployeeRollOrAgentCd();
		if(empRollOrAgentCd.length() > 0 && empRollOrAgentCd != null)
		{
			if(userEBean.getExt_int_flag().equals("I"))
			{	
				userEBean.setEmployee_roll(empRollOrAgentCd);
			}
			else
			{
				userEBean.setAgent_cd(empRollOrAgentCd);
			}
		}
		
//		userEBean.setLogin_password((String)this.generateEncryptedPassword(userEBean.getLogin_password()));
		
		try {						
			// User Detail Zone
			if(userEBean.getUserDetailZones() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList userDetailZoneList = (ArrayList)userEBean.getUserDetailZones();
				for(int ctr = 0;userDetailZoneList != null && ctr < userDetailZoneList.size();ctr++)
				{
					UserDetailZoneEBean userDetailZoneEBean = (UserDetailZoneEBean)userDetailZoneList.get(ctr);

					if(userDetailZoneEBean.getUser_id() != null && userDetailZoneEBean.getUser_id().length() <= 0)
					{//If New Zone Added
						userDetailZoneEBean.setUser_id(userEBean.getUser_id());
					}
				}
			}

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
	* Date of Creation:		07-MAY-2012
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
	* Date of Creation:		07-MAY-2012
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
				.createNativeQuery( " SELECT u.USER_ID,u.login_id,u.USER_NAME, "+
						      " (select d.DESIGNATION_NAME from CHLP_M_EMPLOYEE e,CHLP_M_DESIGNATION d "+
							  "	 where e.DESIGNATION_ID = d.DESIGNATION_ID and  e.EMPLOYEE_ROLL= u.EMPLOYEE_ROLL) DESIGNATION_NAME, "+
							  "	 u.EMPLOYEE_ROLL, "+
							  "	 decode(u.EXT_INT_FLAG,'I','Internal','E','External') EXT_INT_FLAG, "+
							  "	 decode(u.THEME,'them_1','Blue','them_2','Green','them_3','Black') THEME, "+
							  "	 decode(u.ACTIVE_FLAG,'Y','Yes','N','No') ACTIVE_FLAG  "+
							  "	 FROM TC_GN_M_USER u "+
							  "	 WHERE u.active_flag = 'Y' "+
							  "  ORDER BY u.login_id DESC ");
		
	//	query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
        ArrayList<UserEBean> list = new ArrayList<UserEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			UserEBean bean = new UserEBean();
			bean=(UserEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"user_id","login_id","user_name","designation_name","employeeRollOrAgentCd","ext_int_flagDesc","themeDesc","activeFlagDesc"},UserEBean.class.getName());
	
		    list.add(bean);
		}
		
		return list;	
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
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		UserEBean userEBean = em.find(UserEBean.class, obj);
		String loginid=userEBean.getLogin_id();
		Query query = em.createNativeQuery(" SELECT  (select d.DESIGNATION_NAME from CHLP_M_EMPLOYEE e,CHLP_M_DESIGNATION d "+
										   " where e.DESIGNATION_ID = d.DESIGNATION_ID and  e.EMPLOYEE_ROLL= u.EMPLOYEE_ROLL) DESIGNATION_NAME "+
										   " FROM TC_GN_M_USER u "+
										   " WHERE u.active_flag = 'Y' "+
											" and login_id = '"+loginid+"' "+
											" ORDER BY u.login_id DESC ");
		
		ArrayList<Object> resultset =(ArrayList<Object>) query.getResultList();
		
		if(resultset.size()!=0)
		{
			if(resultset.get(0)==null)
			{
				userEBean.setDesignation_name(" ");
			}
			else
			   userEBean.setDesignation_name(resultset.get(0).toString());
		}
		else
		{
			userEBean.setDesignation_name(" ");
		}
		
//		for(int i=0;resultset!=null && i< resultset.size();i++)
//		{
//			Object[] result =(Object[]) resultset.get(i);
//			
//			userEBean.setDesignation_id(result[0].toString());
//			userEBean.setDesignation_name(result[1].toString());
//			
//		}
		
		ModelUtil.loadData(userEBean.getUserDetailZones());

		return userEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByLoginID
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get the User Details of a Logged User.
	*
	********************************************************************/
	@Override
	public Object getByLoginID(Object obj) {

		System.out.println("Checking Login User......." + ((UserEBean) obj).getLogin_id());
		
		Query query = em.createQuery(" SELECT u " 
				+ " FROM UserEBean u "
				+ " WHERE u.login_id = ?1 ");
		query.setParameter(1, ((UserEBean) obj).getLogin_id());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> ulist = (ArrayList<Object>) query.getResultList();
		
		if (ulist.size() > 0) {
			
			UserEBean userEBean = ((UserEBean)ulist.get(0));
			
			/* The following Code Block Fetches the Default Zone Details - Start */
			Query defZoneFetchQuery = em
					.createQuery(" SELECT z "
							+ " FROM UserDetailZoneEBean uz,ZoneEBean z "
							+ " WHERE uz.user_id = ?1 " 
							+ " AND uz.default_zone = ?2 "
							+ " AND z.zone_id = uz.zone_id ");
			
			defZoneFetchQuery.setParameter(1, userEBean.getUser_id());
			defZoneFetchQuery.setParameter(2, "Y");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> zoneList = (ArrayList<Object>) defZoneFetchQuery.getResultList();
						
			if(zoneList.size() > 0)
			{
				ZoneEBean zoneEBean = ((ZoneEBean)zoneList.get(0));
				
				userEBean.setDefaultZoneID(zoneEBean.getZone_id());
				userEBean.setDefaultZoneName(zoneEBean.getZone());
				
				userEBean.setSelectedZoneID(zoneEBean.getZone_id());
				userEBean.setSelectedZoneName(zoneEBean.getZone());
			}
			/* Default Zone Details Fetch - End */
			
			ModelUtil.loadData(userEBean.getUserDetailZones());
			
			return userEBean;
		} else {
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			getAccessPKs
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Access Keys for a Specific User.
	*
	********************************************************************/
	@Override
	public Object getAccessPKs(Object obj) {
		String user = "";
		if (obj != null) {
			user = (String) obj;
		}

		/* Achintya Start - 29032013 
		 * Reason: To implement Role Based Access Control 
		 * Note: Following code block is blocked only when Role Based Access Control is required ... */
		
//		Query query = em
//				.createQuery("SELECT u FROM UserAccessEBean u where u.userid=?1 ");
//		query.setParameter(1, user);
		
		/* The following block of code is only required for Role Based Access Control 
		 * Block Start */
		Query query = em
			.createQuery("SELECT racv FROM " 
				+ " RoleAccessControlViewEBean racv " 
				+ " WHERE racv.userid=?1 ");
		query.setParameter(1, user);

		/* Code - Block End */
		/* Achintya End - 29032013 */
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateZonesLookup
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateZonesLookup(Object obj) {
		
		UserEBean userEBean = (UserEBean) obj;
		String zoneIdList = "'Z'";
		
		if(userEBean.getUserDetailZones() != null)
		{
			@SuppressWarnings("rawtypes")
			ArrayList zoneList = (ArrayList)userEBean.getUserDetailZones();
			
			for(int ctr = 0;zoneList != null && ctr < zoneList.size();ctr++)
			{
				UserDetailZoneEBean userDetailZoneEBean = (UserDetailZoneEBean)zoneList.get(ctr);
				if(!(zoneIdList.equals("'Z'")))
				{
					zoneIdList += ",'" + userDetailZoneEBean.getZone_id() + "'";
				}
				else
				{
					zoneIdList = "'" + userDetailZoneEBean.getZone_id() + "'";
				}
			}
		}
				
		Query query = em
		.createQuery(" SELECT z "
				+ " FROM ZoneEBean z "
				+ " WHERE z.active_flag = ?1 " 
				+ " AND z.zone_id NOT IN (" + zoneIdList + ") "
				+ " ORDER BY z.zone ");
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			generateUserID
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate unique User ID
	*
	********************************************************************/
	
	private String generateUserID()
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String pk = null;
		try {
			cs = conn.prepareCall("{? = call SA_PRIMARY_KEY_GEN_FN(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, "TC_GN_M_USER");
			cs.setString(3, "U");		
			cs.execute();
			pk = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return pk;
	}

//	/*********************************************************************
//	*
//	* Method Name:			populateEmployeeLookup
//	* Date of Creation:		14-MAY-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		Object
//	* Outputs:				Object
//	* Purpose:				To populate the lookup
//	*
//	********************************************************************/
//	@Override
//	public Object populateEmployeeLookup(Object obj) {
//		
//		Query query = em
//			.createQuery(" SELECT e "
//				+ " FROM CHLPEmployeeEBean e "
//				+ " WHERE e.act_deact_flag = ?1 "				
//				+ " ORDER BY e.employee_name ");
//		query.setParameter(1, "N");
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		return resultList;
//	}

	/*********************************************************************
	*
	* Method Name:			checkLoginIdExists
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Check Whether Login Id is exists or not.
	*
	********************************************************************/
	@Override
	public Object checkLoginIdExists(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
				.createQuery(" SELECT u "
					+ " FROM UserEBean u "
					+ " WHERE u.login_id = ?1 ");
		query.setParameter(1, obj);
			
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
		Query query;
		
		if(((String)obArry[2]).equals("add"))
		{ // For Add Page.
			query = em
				.createQuery(" SELECT u "
					+ " FROM UserEBean u "
					+ " WHERE u.email_id = ?1 ");
		
			query.setParameter(1, obArry[0]);		
		}
		else
		{ // For Edit Page.
			query = em
					.createQuery(" SELECT u "
						+ " FROM UserEBean u "
						+ " WHERE u.email_id = ?1 " 
						+ " AND u.user_id <> ?2");
			
			query.setParameter(1, obArry[0]);
			query.setParameter(2, obArry[1]);
		}
		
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
	* Date of Creation:		01-JUN-2012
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

	/*********************************************************************
	*
	* Method Name:			populateEmployeeLookup
	* Date of Creation:		22-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUserNameLookup(Object obj) {
		// TODO Auto-generated method stub
		
		ArrayList<Object> finalResultList = new ArrayList<Object>();
		
		if(obj.toString().equals("I"))
		{		
			Query query1 = em
					.createQuery( "  SELECT e.employee_name,e.employee_roll,e.designation_id,d.designation_name "+
								  "	 FROM CHLPEmployeeEBean e,CHLPDesignationEBean d "+
								  "	 WHERE e.act_deact_flag = 'N' "+
								  "	 AND e.designation_id = d.designation_id  "+
								  "	 AND e.employee_roll NOT IN (  "+
									                               "  SELECT u.employee_roll "+
									                               "  FROM UserEBean u "+
									                               " WHERE u.ext_int_flag = 'I' "+
									                              "  AND u.employee_roll IS NOT NULL "+
									                              "  ) "+
									" ORDER BY e.employee_name" );
			//query1.setParameter(1, "N");
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList1 = (ArrayList<Object>) query1
						.getResultList();
			
			for(int ctr = 0; ctr < resultList1.size(); ctr++)
			{
				
				Object resultset[] = (Object[])resultList1.get(ctr);
				//CHLPEmployeeEBean chlpEmployeeEBean = (CHLPEmployeeEBean)resultList1.get(ctr);
				
				UserNamePOJO userNamePOJO = new UserNamePOJO();
				
				if(resultset[0]==null)
				{
					userNamePOJO.setUserName(" ");
				}else
				userNamePOJO.setUserName(resultset[0].toString());
				
				if(resultset[1]==null)
				{
					userNamePOJO.setEmployeeRollOrAgentCd(" ");
				}else
				userNamePOJO.setEmployeeRollOrAgentCd(resultset[1].toString());
				
				if(resultset[2]==null)
				{
					userNamePOJO.setDesignation_id(" ");
				}else
				userNamePOJO.setDesignation_id(resultset[2].toString());
				
				if(resultset[3]==null)
				{
					userNamePOJO.setDesignation_name(" ");
				}else
				userNamePOJO.setDesignation_name(resultset[3].toString());
				
				finalResultList.add(userNamePOJO);
			}
		}
		else
		{
			Query query2 = em
				.createQuery(" SELECT a "
					+ " FROM AgentRegistrationEBean a "
					+ " WHERE a.del_flag = ?1 "		
					+ " AND a.party_cd NOT IN ( "
					+ "							SELECT u.agent_cd "
					+ "						 	FROM UserEBean u "
					+ "							WHERE u.ext_int_flag = 'E' "
					+ " 						AND u.agent_cd IS NOT NULL "
					+ "						  ) "
					+ " ORDER BY a.agent_nm ");
			
			query2.setParameter(1, "N");
				
			@SuppressWarnings("unchecked")
			ArrayList<AgentRegistrationEBean> resultList2 = (ArrayList<AgentRegistrationEBean>) query2
					.getResultList();
			
			for(int ctr = 0; ctr < resultList2.size(); ctr++)
			{
				AgentRegistrationEBean agentRegistrationEBean = (AgentRegistrationEBean)resultList2.get(ctr);
				
				UserNamePOJO userNamePOJO = new UserNamePOJO();
				
				userNamePOJO.setUserName(agentRegistrationEBean.getAgent_nm());
				userNamePOJO.setEmployeeRollOrAgentCd(agentRegistrationEBean.getParty_cd());
				
				
				finalResultList.add(userNamePOJO);
			}
		}
		
		

//		return resultList;
		return finalResultList;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			chkLoginIdExistsForOtherUsrs
	* Date of Creation:		14-JUN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Check Whether Login Id is already taken by any other user.
	*
	********************************************************************/
	@Override
	public Object chkLoginIdExistsForOtherUsrs(Object obj) {
		// TODO Auto-generated method stub
		
		Object []obArry = (Object[])obj;
		Query query = em
				.createQuery(" SELECT u "
					+ " FROM UserEBean u "
					+ " WHERE u.login_id = ?1 "
					+ " AND u.user_id != ?2 ");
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
	
	
}// End of Class
