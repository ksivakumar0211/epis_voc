package controller.model.cargoOperation.transaction.gatepassLicense;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity
@Table(name="PO_TH_DEPOSIT_ACCOUNT_PASS_CR")
public class DepositAccountPassCollectionBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	// DB fields start
	@Id
	private String trans_no;
	
	private Date trans_date;
	
	private String agent_code;
	private String vessel_no;
	private String igm_no;
	private String instr_type;
	private String instr_no;
	
	//@Temporal(TemporalType.TIMESTAMP)
	private Date instr_date;
	
	
	private String branch_name;
	private String branch;
	private String amount;
	
	private String created_by;
	//@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	//@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;  
	
	private String zone_id;
	private String balance;
	private String agent_category;
	//DB fields end
	public String getTrans_no() {
		return trans_no;
	}
	public void setTrans_no(String trans_no) {
		this.trans_no = trans_no;
	}
	public Date getTrans_date() {
		return trans_date;
	}
	public void setTrans_date(Date trans_date) {
		this.trans_date = trans_date;
	}
	/*public String getTrans_date_s() {
		return trans_date_s;
	}
	public void setTrans_date_s(String trans_date_s) {
		this.trans_date_s = trans_date_s;
	}*/
	public String getAgent_code() {
		return agent_code;
	}
	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public String getInstr_type() {
		return instr_type;
	}
	public void setInstr_type(String instr_type) {
		this.instr_type = instr_type;
	}
	public String getInstr_no() {
		return instr_no;
	}
	public void setInstr_no(String instr_no) {
		this.instr_no = instr_no;
	}
	public Date getInstr_date() {
		return instr_date;
	}
	public void setInstr_date(Date instr_date) {
		this.instr_date = instr_date;
	}
	/*public String getInstr_date_s() {
		return instr_date_s;
	}
	public void setInstr_date_s(String instr_date_s) {
		this.instr_date_s = instr_date_s;
	}*/
	public String getBranch_name() {
		return branch_name;
	}
	public void setBranch_name(String branch_name) {
		this.branch_name = branch_name;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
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
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getBalance() {
		return balance;
	}
	public void setBalance(String balance) {
		this.balance = balance;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}

}
