package model.chlp.master.yearlyroster;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.chlp.master.shift.CHLPShiftEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
@Entity
@IdClass(CHLPYearlyShiftRosterDetailPK.class)
@Table(name="CHLP_M_YRLY_SHIFT_ROSTER_DTLS")
public class CHLPYearlyShiftRosterDetailEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String employee_roll; 
	
	@Temporal(TemporalType.DATE)
	private Date current_shift_date; 
	@Transient private String current_shift_date_s; 
	
	private String shift_id; 
	@Transient private String shift_name; 
	
	private String is_weekly_off_day; 
	private String act_deact_flag; 
	private String created_by; 
	private Date created_on; 
	private String modified_by; 
	private Date modified_on;
	
	@Transient private String designation_name;

	@Transient
	private String roll_no;		
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "shift_id", insertable = false, updatable = false)
	private CHLPShiftEBean shift;
	
	 
	public String getEmployee_roll() {
		return employee_roll;
	}
	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	}
	public Date getCurrent_shift_date() {
		return current_shift_date;
	}
	public void setCurrent_shift_date(Date current_shift_date) {
		this.current_shift_date = current_shift_date;
	}
	public String getCurrent_shift_date_s() {
		current_shift_date_s=ModelUtil.dateYYYYToString(this.current_shift_date);
		return current_shift_date_s;
	}
	public void setCurrent_shift_date_s(String current_shift_date_s) {
		this.current_shift_date_s = current_shift_date_s;
		this.current_shift_date=ModelUtil.stringToDateYYYY(current_shift_date_s);
	}
	public String getShift_id() {
		return shift_id;
	}
	public void setShift_id(String shift_id) {
		this.shift_id = shift_id;
	}
	public String getShift_name() {
		if(this.shift != null)
			return this.shift.getShift_name();
		return shift_name;
	}
	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}
	public String getIs_weekly_off_day() {
		if(this.is_weekly_off_day.equals("N"))
			return "No";
		if(this.is_weekly_off_day.equals("Y"))
			return "Yes";
		return is_weekly_off_day;
	}
	public void setIs_weekly_off_day(String is_weekly_off_day) {
		this.is_weekly_off_day = is_weekly_off_day;
	}
	public String getAct_deact_flag() {
		return act_deact_flag;
	}
	public void setAct_deact_flag(String act_deact_flag) {
		this.act_deact_flag = act_deact_flag;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public CHLPShiftEBean getShift() {
		return shift;
	}
	public void setShift(CHLPShiftEBean shift) {
		this.shift = shift;
	}
	public String getDesignation_name() {
		return designation_name;
	}
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}
	public String getRoll_no() {
		return roll_no;
	}
	public void setRoll_no(String roll_no) {
		this.roll_no = roll_no;
	}	
}
