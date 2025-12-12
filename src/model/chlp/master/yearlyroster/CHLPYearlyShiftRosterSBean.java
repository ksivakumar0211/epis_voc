/*********************************************************************
 *
 * File Name:				CHLPYearlyShiftRosterSBean.java
 * Date of Creation:		12-JUN-2012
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

package model.chlp.master.yearlyroster;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CHLPYearlyShiftRosterSBean
 */
@Stateless
public class CHLPYearlyShiftRosterSBean implements CHLPYearlyShiftRosterSBeanRemote, CHLPYearlyShiftRosterSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext 	
	EntityManager em;
    public CHLPYearlyShiftRosterSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			processYearlyShiftRoster
	* Date of Creation:		12-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Process data by procedure to add record in DataBase.
	*
	********************************************************************/	    
	@Override
	public Object processYearlyShiftRoster(Object obj,Object date,Object user) {
		// TODO Auto-generated method stub
		String currentYear = (String) obj;
		String userId = (String) user;
		String rosterStartDate = (String) date;
		Connection conn = null;
		CallableStatement cs = null;

		try {
			 conn = ModelUtil.getDSConnection();
			 cs = conn.prepareCall("{call CHLP_Roster_Generation_PG.Yearly_Shift_Roster_Generation(?,?,?)}");
			 cs.setInt(1, Integer.parseInt(currentYear));
			 cs.setString(2, rosterStartDate);
			 cs.setString(3, userId);
			 cs.executeQuery();

		     return new String[] { "success", currentYear };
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
	}

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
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

	@Override
	public Object filteredShow(Object ob) {
		// TODO Auto-generated method stub
		
		Object[] obj = (Object[])ob;
		
		String employeeRoll = "%" + (String)obj[0].toString().toUpperCase() + "%";
		String shiftDate = "%" + (String)obj[1].toString().toUpperCase() + "%" ;		
		String shift = "%" + (String)obj[2].toString().toUpperCase() + "%";
		String weeklyOff = "%" + (String)obj[3].toString().toUpperCase() + "%";
		String designation = "%" + (String)obj[4].toString().toUpperCase() + "%";
		
		String q="SELECT e.roll_no,d.designation_name,c.current_shift_date,s.shift_name,c.is_weekly_off_day " +
				"FROM CHLPYearlyShiftRosterDetailEBean c,CHLPShiftEBean s,CHLPDesignationEBean d,CHLPEmployeeEBean e " +
				"WHERE c.shift_id=s.shift_id " +
				"AND c.employee_roll=e.employee_roll " +
				"AND e.designation_id=d.designation_id " +
				"AND UPPER(e.roll_no) LIKE ?1 " +
				"AND UPPER(NVL(TO_CHAR(c.current_shift_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 " +
				"AND UPPER(s.shift_name) LIKE ?3 " +
				"AND UPPER(DECODE(c.is_weekly_off_day,'Y','YES','N','NO')) LIKE ?4 " +
				"AND UPPER(d.designation_name) LIKE ?5  " +
				"ORDER BY decode(d.short_desg,'OBS',1,'TC',2,'MAI',3,'WM',4,'SM',5,'MAZ',6,7) , c.current_shift_date, c.shift_id ";
		
		Query query = em.createQuery(q);
		
		query.setParameter(1, employeeRoll);
		query.setParameter(2, shiftDate);
		query.setParameter(3, shift);
		query.setParameter(4, weeklyOff);
		query.setParameter(5, designation);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			CHLPYearlyShiftRosterDetailEBean roster=new CHLPYearlyShiftRosterDetailEBean();
			roster.setRoll_no(result[0].toString());
			roster.setDesignation_name(result[1].toString());
			roster.setCurrent_shift_date((Date)result[2]);
			roster.setShift_name(result[3].toString());
			roster.setIs_weekly_off_day(result[4].toString());
			
			newList.add(roster);
		}
		
		
		
		
		return newList;
	}

}
