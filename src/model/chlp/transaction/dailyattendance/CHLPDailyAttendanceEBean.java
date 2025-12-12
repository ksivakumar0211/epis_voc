/*********************************************************************
*
* File Name:				CHLPDailyAttendanceEBean.java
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

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.master.shift.CHLPShiftEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(CHLPDailyAttendancePK.class)
@Table(name="CHLP_T_EMP_ATTENDANCE_DTLS")
public class CHLPDailyAttendanceEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3423285560342238296L;
	
	/* Composite Pk */
	@Id private String employee_roll; 
	@Id 
	@Temporal(TemporalType.TIMESTAMP)
	private Date attendance_date;
	/* Composite Pk */
	
	private String shift_id;
	
	@Transient
	private String shift_name;	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date reporting_time;

	@Transient
	String attendance_date_s;
	
	@Transient
	String reporting_time_s;
	
	private String is_holiday;
	private String is_weekly_off_day;
	private String is_ot;
	private String act_deact_flag;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String roll_no;	
	
	private String zone_id;

	@Transient
	private String actDeactFlagDesc;
	
	@Transient
	private String isHolidayDesc;
	
	@Transient
	private String isWeeklyOffDayDesc;
	
	@Transient private String designation_name;
	
	
    @JoinColumn(name = "shift_id", referencedColumnName = "shift_id",insertable=false, updatable=false)
    @ManyToOne
    private CHLPShiftEBean  shiftEBean;	    

    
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

	public String getAttendance_date_s() {
		return ModelUtil.dateYYYYToString(this.attendance_date);
	}

	public void setAttendance_date_s(String attendance_date_s) {
		this.attendance_date = ModelUtil.stringToDateYYYY(attendance_date_s);
		this.attendance_date_s = attendance_date_s;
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
	 * @return the shift_name
	 */
	public String getShift_name() {
		if(this.shiftEBean != null)
		return this.shiftEBean.getShift_name();
		else
		return shift_name;
	}

	/**
	 * @param shift_name the shift_name to set
	 */
	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}

	/**
	 * @return the reporting_time
	 */
	public Date getReporting_time() {
		return reporting_time;
	}

	/**
	 * @param reporting_time the reporting_time to set
	 */
	public void setReporting_time(Date reporting_time) {
		this.reporting_time = reporting_time;
	}
	
	public String getReporting_time_s() {
		return ModelUtil.dateTimeHHMMSSYYYYToString(this.reporting_time).substring(ModelUtil.dateTimeHHMMSSYYYYToString(this.reporting_time).indexOf(" "));
	}

	public void setReporting_time_s(String reporting_time_s) {
		this.reporting_time = ModelUtil.stringToDateTimeHHMMSSYYYY(reporting_time_s);
		this.reporting_time_s = reporting_time_s;
	}

	/**
	 * @return the is_holiday
	 */
	public String getIs_holiday() {
		return is_holiday;
	}

	/**
	 * @param is_holiday the is_holiday to set
	 */
	public void setIs_holiday(String is_holiday) {
		this.is_holiday = is_holiday;
	}

	/**
	 * @return the is_weekly_off_day
	 */
	public String getIs_weekly_off_day() {
		return is_weekly_off_day;
	}

	/**
	 * @param is_weekly_off_day the is_weekly_off_day to set
	 */
	public void setIs_weekly_off_day(String is_weekly_off_day) {
		this.is_weekly_off_day = is_weekly_off_day;
	}

	/**
	 * @return the is_ot
	 */
	public String getIs_ot() {
		return is_ot;
	}

	/**
	 * @param is_ot the is_ot to set
	 */
	public void setIs_ot(String is_ot) {
		this.is_ot = is_ot;
	}

	/**
	 * @return the act_deact_flag
	 */
	public String getAct_deact_flag() {
		return act_deact_flag;
	}

	/**
	 * @param act_deact_flag the act_deact_flag to set
	 */
	public void setAct_deact_flag(String act_deact_flag) {
		this.act_deact_flag = act_deact_flag;
	}

	/**
	 * @return the zone_id
	 */
	public String getZone_id() {
		return zone_id;
	}

	/**
	 * @param zone_id the zone_id to set
	 */
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	/**
	 * @return the actDeactFlagDesc
	 */
	public String getActDeactFlagDesc() {
		
		if(this.act_deact_flag != null)
		{
			if(this.act_deact_flag.equals("N"))
				return "Yes";
			else 
				if(this.act_deact_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		
		return actDeactFlagDesc;
	}

	/**
	 * @param actDeactFlagDesc the actDeactFlagDesc to set
	 */
	public void setActDeactFlagDesc(String actDeactFlagDesc) {
		this.actDeactFlagDesc = actDeactFlagDesc;
		
	}

	/**
	 * @return the isHolidayDesc
	 */
	public String getIsHolidayDesc() {
		
		if(this.is_holiday != null)
		{
			if(this.is_holiday.equals("Y"))
				return "Yes";
			else 
				if(this.is_holiday.equals("N"))
					return "No";
				else
					return "...";
		}
		
		return isHolidayDesc;
	}

	/**
	 * @param isHolidayDesc the isHolidayDesc to set
	 */
	public void setIsHolidayDesc(String isHolidayDesc) {
		this.isHolidayDesc = isHolidayDesc;
	}

	/**
	 * @return the isWeeklyOffDayDesc
	 */
	public String getIsWeeklyOffDayDesc() {
		
		if(this.is_weekly_off_day != null)
		{
			if(this.is_weekly_off_day.equals("Y"))
				return "Yes";
			else 
				if(this.is_weekly_off_day.equals("N"))
					return "No";
				else
					return "...";
		}
		
		return isWeeklyOffDayDesc;
	}

	/**
	 * @param isWeeklyOffDayDesc the isWeeklyOffDayDesc to set
	 */
	public void setIsWeeklyOffDayDesc(String isWeeklyOffDayDesc) {
		this.isWeeklyOffDayDesc = isWeeklyOffDayDesc;
	}

	/**
	 * @return the shiftEBean
	 */
	public CHLPShiftEBean getShiftEBean() {
		return shiftEBean;
	}

	/**
	 * @param shiftEBean the shiftEBean to set
	 */
	public void setShiftEBean(CHLPShiftEBean shiftEBean) {
		this.shiftEBean = shiftEBean;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_by()
	 */
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_by(java.lang.String)
	 */
	@Override
	public void setCreated_by(String created_by) {
		// TODO Auto-generated method stub
		this.created_by = created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_by()
	 */
	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_by(java.lang.String)
	 */
	@Override
	public void setModified_by(String modified_by) {
		// TODO Auto-generated method stub
		this.modified_by = modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_on()
	 */
	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_on(java.util.Date)
	 */
	@Override
	public void setCreated_on(Date created_on) {
		// TODO Auto-generated method stub
		this.created_on = created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_on()
	 */
	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return modified_on;
	}
	
	/**
	 * @return the roll_no
	 */
	public String getRoll_no() {
		return roll_no;
	}

	/**
	 * @param roll_no the roll_no to set
	 */
	public void setRoll_no(String roll_no) {
		this.roll_no = roll_no;
	}
	
	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_on(java.util.Date)
	 */
	@Override
	public void setModified_on(Date modified_on) {
		// TODO Auto-generated method stub
		this.modified_on = modified_on;
	}

	public String getDesignation_name() {
		return designation_name;
	}

	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}

}
