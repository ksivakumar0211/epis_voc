/*********************************************************************
*
* File Name:				CHLPDailyAttendancePK.java
* Date of Creation:		    06-JUN-2012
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
package model.chlp.transaction.dailyattendance;

import java.io.Serializable;
import java.util.Date;


public class CHLPDailyAttendancePK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8982454064089399629L;
	
	private String employee_roll;
	private Date attendance_date;

	/**
	 * 
	 */
	public CHLPDailyAttendancePK() {
		// TODO Auto-generated constructor stub
		super();
	}

	/**
	 * @param employee_roll
	 * @param attendance_date
	 */
	public CHLPDailyAttendancePK(String employee_roll, Date attendance_date) {
		super();
		this.employee_roll = employee_roll;
		this.attendance_date = attendance_date;
	}

	/**
	 * @return the employee_roll
	 */
	public String getEmployee_roll() {
		return employee_roll;
	}

	/**
	 * @param employee_roll the employee_roll to set
	 */
	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	}

	/**
	 * @return the attendance_date
	 */
	public Date getAttendance_date() {
		return attendance_date;
	}

	/**
	 * @param attendance_date the attendance_date to set
	 */
	public void setAttendance_date(Date attendance_date) {
		this.attendance_date = attendance_date;
	}
	
	public int hashCode() {
        return (int) employee_roll.hashCode() + attendance_date.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof CHLPDailyAttendancePK))
        	return false;
        
        CHLPDailyAttendancePK pk = (CHLPDailyAttendancePK) obj;
        return pk.employee_roll.equals(employee_roll) && pk.attendance_date.equals(attendance_date);
    }	

}
