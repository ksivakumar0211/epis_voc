/*********************************************************************
*
* File Name:				CHLPNextDayPriorityPK.java
* Date of Creation:		    13-JUN-2012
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

import java.io.Serializable;
import java.util.Date;

public class CHLPNextDayPriorityPK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3416464434428937744L;
	
	private String employee_roll, shift_id;
	private Date priority_gen_date;
	

	/**
	 * 
	 */
	public CHLPNextDayPriorityPK() {
		// TODO Auto-generated constructor stub
		super();
	}
	
	/**
	 * @param employee_roll
	 * @param shift_id
	 * @param priority_gen_date
	 */
	public CHLPNextDayPriorityPK(String employee_roll, String shift_id,
			Date priority_gen_date) 
	{
		super();
		this.employee_roll = employee_roll;
		this.shift_id = shift_id;
		this.priority_gen_date = priority_gen_date;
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
	 * @return the shift_id
	 */
	public String getShift_id() {
		return shift_id;
	}


	/**
	 * @param shift_id the shift_id to set
	 */
	public void setShift_id(String shift_id) {
		this.shift_id = shift_id;
	}


	/**
	 * @return the priority_gen_date
	 */
	public Date getPriority_gen_date() {
		return priority_gen_date;
	}


	/**
	 * @param priority_gen_date the priority_gen_date to set
	 */
	public void setPriority_gen_date(Date priority_gen_date) {
		this.priority_gen_date = priority_gen_date;
	}

	public int hashCode() {
        return (int) employee_roll.hashCode() + shift_id.hashCode() + priority_gen_date.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof CHLPNextDayPriorityPK))
        	return false;
        
        CHLPNextDayPriorityPK pk = (CHLPNextDayPriorityPK) obj;
        return pk.employee_roll.equals(employee_roll) && pk.shift_id.equals(shift_id) && pk.priority_gen_date.equals(priority_gen_date);
    }

}
