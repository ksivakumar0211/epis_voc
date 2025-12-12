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

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(PilotageIncentivesSAPPK.class)
@Table(name="VS_T_PILOTAGE_ALLOWANCE_SAP")
public class PilotageIncentivesSAPEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Temporal(TemporalType.DATE)
	@Id private Date allowance_date;
	@Temporal(TemporalType.DATE)
	private Date start_dt;  
	@Temporal(TemporalType.DATE)
	private Date end_dt;  
	public Date getStart_dt() {
		return start_dt;
	}

	public void setStart_dt(Date start_dt) {
		this.start_dt = start_dt;
	}

	public Date getEnd_dt() {
		return end_dt;
	}

	public void setEnd_dt(Date end_dt) {
		this.end_dt = end_dt;
	}
	@Transient private String pilot_name;
	public String getPilot_name() {
		return pilot_name;
	}

	public void setPilot_name(String pilot_name) {
		this.pilot_name = pilot_name;
	}
	@Id private String allowance_type,pilot_cd;
	@Temporal(TemporalType.TIMESTAMP)
	@Id private Date transaction_dt;
	@Id private String transaction_id;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String ack_flag;   
	private String allowance_value;   
	private String del_flag;  
	private String modified_by;   
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	@Transient
	private String startTime,endTime;
	
	
	@Transient private String delFlagDesc;
	
	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public String getStartTime() {
		startTime=ModelUtil.dateYYYYToString(this.start_dt);
		return startTime;
		//return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
		this.start_dt=ModelUtil.stringToDateYYYY(startTime);
		
	}

	public String getEndTime() {
		endTime=ModelUtil.dateYYYYToString(this.end_dt);
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
		this.end_dt=ModelUtil.stringToDateYYYY(endTime);
	}

	@Transient private String allowance_date_s,transaction_dt_s;
	public String getAllowance_date_s() {
		allowance_date_s=ModelUtil.dateYYYYToString(this.allowance_date);
		return allowance_date_s;
	}

	public void setAllowance_date_s(String allowance_date_s) {
		this.allowance_date_s = allowance_date_s;
		this.allowance_date=ModelUtil.stringToDateYYYY(allowance_date_s);
	}
	public String getTransaction_dt_s() {
		transaction_dt_s=ModelUtil.dateTimeYYYYToString(this.transaction_dt);
		return transaction_dt_s;
		
	}

	public void setTransaction_dt_s(String transaction_dt_s) {
		this.transaction_dt_s = transaction_dt_s;
		this.transaction_dt=ModelUtil.stringToDateTimeYYYY(transaction_dt_s);
		
	}
	
	
	public Date getTransaction_dt() {
		return transaction_dt;
	}
	public void setTransaction_dt(Date transaction_dt) {
		this.transaction_dt = transaction_dt;
	}
	public Date getAllowance_date() {
		return allowance_date;
	}
	public void setAllowance_date(Date allowance_date) {
		this.allowance_date = allowance_date;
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

	public String getTransaction_id() {
		return transaction_id;
	}
	public void setTransaction_id(String transaction_id) {
		this.transaction_id = transaction_id;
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

	public String getAck_flag() {
		return ack_flag;
	}

	public void setAck_flag(String ack_flag) {
		this.ack_flag = ack_flag;
	}

	public String getAllowance_value() {
		return allowance_value;
	}

	public void setAllowance_value(String allowance_value) {
		this.allowance_value = allowance_value;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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
	
	
	

}
