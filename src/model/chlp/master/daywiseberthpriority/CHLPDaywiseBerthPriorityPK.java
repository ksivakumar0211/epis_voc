/*********************************************************************
*
* File Name:				CHLPDaywiseBerthPriorityPK.java
* Date of Creation:		    21-MAY-2012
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
package model.chlp.master.daywiseberthpriority;

import java.io.Serializable;


public class CHLPDaywiseBerthPriorityPK implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -971286789554271648L;
	
	private String day_of_the_week, position_cd;

	public CHLPDaywiseBerthPriorityPK() {
		super();
	}
	
	/**
	 * @param day_of_the_week
	 * @param position_cd
	 */
	public CHLPDaywiseBerthPriorityPK(String day_of_the_week, String position_cd) {
		super();
		this.day_of_the_week = day_of_the_week;
		this.position_cd = position_cd;
	}

	/**
	 * @return the day_of_the_week
	 */
	public String getDay_of_the_week() {
		return day_of_the_week;
	}

	/**
	 * @param day_of_the_week the day_of_the_week to set
	 */
	public void setDay_of_the_week(String day_of_the_week) {
		this.day_of_the_week = day_of_the_week;
	}

	/**
	 * @return the position_cd
	 */
	public String getPosition_cd() {
		return position_cd;
	}

	/**
	 * @param position_cd the position_cd to set
	 */
	public void setPosition_cd(String position_cd) {
		this.position_cd = position_cd;
	}

	public int hashCode() {
        return (int) day_of_the_week.hashCode() + position_cd.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null)
    		return false;
        if (obj == this)
        	return true;
        if (!(obj instanceof CHLPDaywiseBerthPriorityPK))
        	return false;
        
        CHLPDaywiseBerthPriorityPK pk = (CHLPDaywiseBerthPriorityPK) obj;
        return pk.day_of_the_week.equals(day_of_the_week) && pk.position_cd.equals(position_cd);
    }
	

}
