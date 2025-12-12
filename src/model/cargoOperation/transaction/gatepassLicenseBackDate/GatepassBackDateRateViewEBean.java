package model.cargoOperation.transaction.gatepassLicenseBackDate;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.cargoOperation.transaction.gatepassLicense.GatepassLicenseEBean;

@Entity
@Table(name="PO_M_GATE_PASS_SOR_CR_BD_VW") 
public class GatepassBackDateRateViewEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String rate_code;
	private String pass_description;
	private String pass_period;
	private String pass_period_desc;
	private String pass_head_count;
	private String pass_head_count_desc;
	private String pass_rate;
	private String in_out;	
	private String category_cd;
	private String in_out_desc;
	private String category_desc;	
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "rate_code")
	@Transient private GatepassLicenseEBean gatepassForAgent;
	
	public GatepassLicenseEBean getGatepassForAgent() {
		return gatepassForAgent;
	}
	public void setGatepassForAgent(
			GatepassLicenseEBean gatepassForAgent) {
		this.gatepassForAgent = gatepassForAgent;
	}
	
	public String getRate_code() {
		return rate_code;
	}
	public void setRate_code(String rate_code) {
		this.rate_code = rate_code;
	}
	public String getPass_description() {
		return pass_description;
	}
	public void setPass_description(String pass_description) {
		this.pass_description = pass_description;
	}
	public String getPass_period() {
		return pass_period;
	}
	public void setPass_period(String pass_period) {
		this.pass_period = pass_period;
	}
	public String getPass_period_desc() {
		return pass_period_desc;
	}
	public void setPass_period_desc(String pass_period_desc) {
		this.pass_period_desc = pass_period_desc;
	}
	public String getPass_head_count() {
		return pass_head_count;
	}
	public void setPass_head_count(String pass_head_count) {
		this.pass_head_count = pass_head_count;
	}
	public String getPass_head_count_desc() {
		return pass_head_count_desc;
	}
	public void setPass_head_count_desc(String pass_head_count_desc) {
		this.pass_head_count_desc = pass_head_count_desc;
	}
	public String getPass_rate() {
		return pass_rate;
	}
	public void setPass_rate(String pass_rate) {
		this.pass_rate = pass_rate;
	}
	public String getIn_out() {
		return in_out;
	}
	public void setIn_out(String in_out) {
		this.in_out = in_out;
	}
	public String getCategory_cd() {
		return category_cd;
	}
	public void setCategory_cd(String category_cd) {
		this.category_cd = category_cd;
	}
	public String getIn_out_desc() {
		return in_out_desc;
	}
	public void setIn_out_desc(String in_out_desc) {
		this.in_out_desc = in_out_desc;
	}
	public String getCategory_desc() {
		return category_desc;
	}
	public void setCategory_desc(String category_desc) {
		this.category_desc = category_desc;
	}

}
