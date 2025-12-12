package model.vessel.transaction.pilotageIncentives;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;
import model.vessel.transaction.pilotageCertificateForShifting.PilotageCertificateForShiftingDtlPK;



@Entity
@IdClass(PilotageIncentivesPK.class)
@Table(name="VS_T_PILOTAGE_ALLOWANCE")
public class PilotageIncentivesEBean implements Serializable{

private static final long serialVersionUID = 1L;
	
	@Id	private String allowance_type,pilot_cd; 
	@Temporal(TemporalType.DATE)
	@Id	private Date allowance_date;
	private String allowance_value;
	
	@Transient private String pilot_name;
	
	public String getPilot_name() {
		return pilot_name;
	}
	public void setPilot_name(String pilot_name) {
		this.pilot_name = pilot_name;
	}
	public String getAllowance_type() {
		return allowance_type;
	}
	public void setAllowance_type(String allowance_type) {
		this.allowance_type = allowance_type;
	}
	public String getPilot_cd() {
		return pilot_cd;
	}
	public void setPilot_cd(String pilot_cd) {
		this.pilot_cd = pilot_cd;
	}
	public Date getAllowance_date() {
		return allowance_date;
	}
	public void setAllowance_date(Date allowance_date) {
		this.allowance_date = allowance_date;
	}
	public String getAllowance_value() {
		return allowance_value;
	}
	public void setAllowance_value(String allowance_value) {
		this.allowance_value = allowance_value;
	}   
	
	@Transient private String allowance_date_s;
	public String getAllowance_date_s() {
		allowance_date_s=ModelUtil.dateYYYYToString(this.allowance_date);
		return allowance_date_s;
	}

	public void setAllowance_date_s(String allowance_date_s) {
		this.allowance_date_s = allowance_date_s;
		this.allowance_date=ModelUtil.stringToDateYYYY(allowance_date_s);
	}
	 
}
