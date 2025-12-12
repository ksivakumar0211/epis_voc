/*********************************************************************
 *
 * File Name:				CHLPNextDayPrioritySBean.java
 * Date of Creation:		25-MAY-2012
 * Author Name:				Data Core India Pvt. Ltd.
 * Purpose:					To represent persistent data maintained in a database.  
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

package model.chlp.transaction.nextdaypriority;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CHLPNextDayPrioritySBean
 */
@Stateless
public class CHLPNextDayPrioritySBean implements CHLPNextDayPrioritySBeanRemote, CHLPNextDayPrioritySBeanLocal {

	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public CHLPNextDayPrioritySBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			populateShiftLookup
	* Date of Creation:		25-MAY-2012
	* Date of Modification: 13-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/    
	@Override
	public Object populateShiftLookup() {
		// TODO Auto-generated method stub
		Query query = em.createQuery("SELECT s FROM CHLPShiftEBean s WHERE s.act_deact_flag='N' ");
//		String shiftSql = " SELECT * FROM CHLP_SHIFT_CHANGE_VW ";
//		Query query = em.createNativeQuery(shiftSql);
		@SuppressWarnings("unchecked")
		ArrayList<Object> shiftList = (ArrayList<Object>) query.getResultList();
			
    	return shiftList;
	}

    /*********************************************************************
	*
	* Method Name:			populateDepartmentLookup
	* Date of Creation:		25-MAY-2012
	* Date of Modification: 13-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/
	@Override
	public Object populateDepartmentLookup() {
		// TODO Auto-generated method stub
//		Query query = em.createQuery("SELECT d FROM CHLPDepartmentEBean d WHERE d.act_deact_flag='N' ORDER BY d.department_name DESC");
//		
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		String departSql = " SELECT DEPARTMENT_ID,DEPARTMENT_NAME FROM CHLP_M_DEPARTMENT WHERE DEPARTMENT_ID IN (SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION = 'CHLP DEPERTMENT ID') ";
		Query departQuery=em.createNativeQuery(departSql);
		@SuppressWarnings("unchecked")
		ArrayList<Object> departList = (ArrayList<Object>) departQuery.getResultList();
		
		return departList;
	}

    /*********************************************************************
	*
	* Method Name:			populateDesignationLookup
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/	
//	@Override
//	public Object populateDesignationLookup() {
//		// TODO Auto-generated method stub
//		Query query = em.createQuery("SELECT d FROM CHLPDesignationEBean d WHERE d.act_deact_flag='N' ORDER BY d.designation_name DESC");
//		
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		
//		return holder;
//	}

	@Override
	public Object add(Object obj) {
		return null;
		// TODO Auto-generated method stub
	}

    /*********************************************************************
	*
	* Method Name:			processNextDayPriorityRoster
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Process data by procedure to add record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object processNextDayPriorityRoster(Object obj) {
		// TODO Auto-generated method stub
		
		CHLPNextDayPriorityBean bean = (CHLPNextDayPriorityBean) obj;
		Connection conn = null;
		CallableStatement cs = null;
	//	int processStatus = -1;
		DateFormat attndateformatter = new SimpleDateFormat("dd-MMM-yyyy");
		try {
			 conn = ModelUtil.getDSConnection();
			 cs = conn.prepareCall("{call CHLP_Roster_Generation_PG.Nxt_Day_Priority_Roster(?, ?, ?, ?, ?)}");			
			 cs.setString(1, bean.getShiftId());
			 cs.setString(2, attndateformatter.format(bean.getPriorityGenDate()));
			 cs.setString(3, bean.getDepartmentId());
			 cs.setString(4, bean.getZoneId());
			 cs.setString(5, bean.getCreatedById());
			// cs.registerOutParameter(5, Types.INTEGER);
			 
			 cs.executeQuery();
			/*//  processStatus = cs.getInt(6);

//            if(processStatus == 1)
//		      {
//		        conn.rollback();
//		      }
*/			 
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} finally {
			try {
				cs.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

			try {
				conn.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}			
		}
		return new String[] { "success", bean.getShiftId() };		
	}
    
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records for Employee Long Leave details based on query
	*
	********************************************************************/			
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT c FROM CHLPNextDayPriorityEBean c "
					//	+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.designation_id,c.priority_srl ");
		
		//query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		13-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records for Next Day Priority Roster details based on query
	*
	********************************************************************/		
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		String[] ob = (String[])obj;

		String rollCall= "%" + ob[0].toUpperCase() + "%";
		
		String empNumber= "%" + ob[1].toUpperCase() + "%";
		String designation = "%" + ob[2].toUpperCase() + "%";
		String shift = "%" + ob[3].toUpperCase() + "%";
//		String priorityType = (String)ob[4];
		String prioritySerial = "%" + ob[4].toUpperCase() + "%";
		String workingDays = "%" + ob[5].toUpperCase() + "%";
		
		Query query = null;
		
		query = em
				.createQuery(" SELECT np.roll_call_date,np.priority_srl,e.roll_no,d.designation_name,s.shift_name,np.no_of_working_days " 
						+ " FROM CHLPNextDayPriorityEBean np, CHLPYearlyShiftRosterDetailEBean yr,CHLPDesignationEBean d, CHLPShiftEBean s, CHLPEmployeeEBean e  "
						+ " WHERE (NVL(TO_CHAR(np.roll_call_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?1 "
						+ " AND UPPER(e.roll_no) LIKE ?2 "
						+ " AND UPPER(d.designation_name) LIKE ?3 "
						+ " AND UPPER(s.shift_name) LIKE ?4  "
						+ " AND UPPER(np.priority_srl) LIKE ?5  "
						+ " AND UPPER(np.no_of_working_days) LIKE ?6  "
						+ " AND np.designation_id = d.designation_id  " 
						+ " AND TRUNC(yr.current_shift_date) = TRUNC(np.roll_call_date)" 
						+ " AND np.employee_roll = yr.employee_roll" 
						+ " AND yr.is_weekly_off_day = 'N'"
						+ " AND np.shift_id = s.shift_id  "
						+ " AND np.employee_roll = e.employee_roll "
						+ " ORDER BY decode(d.short_desg,'OBS',1,'TC',2,'MAI',3,'WM',4,'SM',5,'MAZ',6,7), np.roll_call_date, np.shift_id, np.priority_srl ");
		query.setParameter(1, rollCall);
		query.setParameter(2, empNumber);
		query.setParameter(3, designation);
		query.setParameter(4, shift);
//		query.setParameter(5, priorityType);
		query.setParameter(5, prioritySerial);
		query.setParameter(6, workingDays);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			CHLPNextDayPriorityEBean np = new CHLPNextDayPriorityEBean();
			np.setRoll_call_date((Date)result[0]);
			np.setPriority_srl(result[1].toString());
			np.setRoll_no(result[2].toString());
			np.setDesignation_name(result[3].toString());
			np.setShift_name(result[4].toString());
			np.setNo_of_working_days(result[5].toString());
			
			newList.add(np);
		}		

		return newList;
	}


}
