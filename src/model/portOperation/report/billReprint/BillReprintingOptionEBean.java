package model.portOperation.report.billReprint;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="GN_TH_BILL_PRINT")
public class BillReprintingOptionEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String bill_no;
	
	@Temporal(TemporalType.DATE)
	private Date bill_dt;
	
	@Transient private String bill_dt_s;
	
	private String vessel_no;
	private String agent_code;
	private String print_flag;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String vesselNumber;
	@Transient private String agentName;
	
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
	}
	public Date getBill_dt() {
		return bill_dt;
	}
	public void setBill_dt(Date bill_dt) {
		this.bill_dt = bill_dt;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getAgent_code() {
		return agent_code;
	}
	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}
	public String getPrint_flag() {
		return print_flag;
	}
	public void setPrint_flag(String print_flag) {
		this.print_flag = print_flag;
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
	public String getBill_dt_s() {
		bill_dt_s = ModelUtil.dateYYYYToString(this.bill_dt);
		return bill_dt_s;
	}
	public void setBill_dt_s(String bill_dt_s) {
		this.bill_dt_s = bill_dt_s;
		this.bill_dt = ModelUtil.stringToDateYYYY(bill_dt_s);
	}
	public String getVesselNumber() {
		return vesselNumber;
	}
	public void setVesselNumber(String vesselNumber) {
		this.vesselNumber = vesselNumber;
	}
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	

}
