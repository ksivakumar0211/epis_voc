/*********************************************************************
*
* File Name:				CHLPDailyAttendanceSTEBean.java
* Date of Creation:		    30-MAY-2012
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

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name="CHLP_EMP_ATTN_LOADING_ST") 
public class CHLPDailyAttendanceSTEBean implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = -2229894151665093315L;
    
	@Id private String load_id; //PK
	private String rdr_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date time_of_attendance;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_of_attendance;
	
	private String emp_roll_no;
	private String cms_mode;
	
	/**
	 * @return the load_id
	 */
	public String getLoad_id() {
		return load_id;
	}
	/**
	 * @param load_id the load_id to set
	 */
	public void setLoad_id(String load_id) {
		this.load_id = load_id;
	}
	/**
	 * @return the rdr_no
	 */
	public String getRdr_no() {
		return rdr_no;
	}
	/**
	 * @param rdr_no the rdr_no to set
	 */
	public void setRdr_no(String rdr_no) {
		this.rdr_no = rdr_no;
	}
	/**
	 * @return the time_of_attendance
	 */
	public Date getTime_of_attendance() {
		return time_of_attendance;
	}
	/**
	 * @param time_of_attendance the time_of_attendance to set
	 */
	public void setTime_of_attendance(Date time_of_attendance) {
		this.time_of_attendance = time_of_attendance;
	}
	/**
	 * @return the date_of_attendance
	 */
	public Date getDate_of_attendance() {
		return date_of_attendance;
	}
	/**
	 * @param date_of_attendance the date_of_attendance to set
	 */
	public void setDate_of_attendance(Date date_of_attendance) {
		this.date_of_attendance = date_of_attendance;
	}
	/**
	 * @return the emp_roll_no
	 */
	public String getEmp_roll_no() {
		return emp_roll_no;
	}
	/**
	 * @param emp_roll_no the emp_roll_no to set
	 */
	public void setEmp_roll_no(String emp_roll_no) {
		this.emp_roll_no = emp_roll_no;
	}
	/**
	 * @return the cms_mode
	 */
	public String getCms_mode() {
		return cms_mode;
	}
	/**
	 * @param cms_mode the cms_mode to set
	 */
	public void setCms_mode(String cms_mode) {
		this.cms_mode = cms_mode;
	}

}
