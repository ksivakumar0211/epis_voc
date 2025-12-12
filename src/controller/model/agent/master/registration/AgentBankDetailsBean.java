package controller.model.agent.master.registration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="PO_MD_AGENT_BANK") 
public class AgentBankDetailsBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private AgentBankDetailsBeanPK agentBankDetailsBeanPK;
	
	private String cmb_srl_no, account_type, account_number, bank_name, branch_name, micr_code, del_flag, created_by, modified_by, default_flag, agent_category, service_cat_license_no, bank_guarantee_ref, account_lock, port_bank_name, port_branch_name, port_account_number, port_account_type, port_micr_code, edi_payment, edidate, edimode, pcsuserid;
	
	private Date created_on, modified_on, bg_valid_from, bg_valid_to, license_from, license_to;
	


	public AgentBankDetailsBeanPK getAgentBankDetailsBeanPK() {
		return agentBankDetailsBeanPK;
	}

	public void setAgentBankDetailsBeanPK(
			AgentBankDetailsBeanPK agentBankDetailsBeanPK) {
		this.agentBankDetailsBeanPK = agentBankDetailsBeanPK;
	}

	public String getCmb_srl_no() {
		return cmb_srl_no;
	}

	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}

	public String getAccount_type() {
		return account_type;
	}

	public void setAccount_type(String account_type) {
		this.account_type = account_type;
	}

	public String getAccount_number() {
		return account_number;
	}

	public void setAccount_number(String account_number) {
		this.account_number = account_number;
	}

	public String getBank_name() {
		return bank_name;
	}

	public void setBank_name(String bank_name) {
		this.bank_name = bank_name;
	}

	public String getBranch_name() {
		return branch_name;
	}

	public void setBranch_name(String branch_name) {
		this.branch_name = branch_name;
	}

	public String getMicr_code() {
		return micr_code;
	}

	public void setMicr_code(String micr_code) {
		this.micr_code = micr_code;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public String getDefault_flag() {
		return default_flag;
	}

	public void setDefault_flag(String default_flag) {
		this.default_flag = default_flag;
	}

	public String getAgent_category() {
		return agent_category;
	}

	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}

	public String getService_cat_license_no() {
		return service_cat_license_no;
	}

	public void setService_cat_license_no(String service_cat_license_no) {
		this.service_cat_license_no = service_cat_license_no;
	}

	public String getBank_guarantee_ref() {
		return bank_guarantee_ref;
	}

	public void setBank_guarantee_ref(String bank_guarantee_ref) {
		this.bank_guarantee_ref = bank_guarantee_ref;
	}

	public String getAccount_lock() {
		return account_lock;
	}

	public void setAccount_lock(String account_lock) {
		this.account_lock = account_lock;
	}

	public String getPort_bank_name() {
		return port_bank_name;
	}

	public void setPort_bank_name(String port_bank_name) {
		this.port_bank_name = port_bank_name;
	}

	public String getPort_branch_name() {
		return port_branch_name;
	}

	public void setPort_branch_name(String port_branch_name) {
		this.port_branch_name = port_branch_name;
	}

	public String getPort_account_number() {
		return port_account_number;
	}

	public void setPort_account_number(String port_account_number) {
		this.port_account_number = port_account_number;
	}

	public String getPort_account_type() {
		return port_account_type;
	}

	public void setPort_account_type(String port_account_type) {
		this.port_account_type = port_account_type;
	}

	public String getPort_micr_code() {
		return port_micr_code;
	}

	public void setPort_micr_code(String port_micr_code) {
		this.port_micr_code = port_micr_code;
	}

	public String getEdi_payment() {
		return edi_payment;
	}

	public void setEdi_payment(String edi_payment) {
		this.edi_payment = edi_payment;
	}

	public String getEdidate() {
		return edidate;
	}

	public void setEdidate(String edidate) {
		this.edidate = edidate;
	}

	public String getEdimode() {
		return edimode;
	}

	public void setEdimode(String edimode) {
		this.edimode = edimode;
	}

	public String getPcsuserid() {
		return pcsuserid;
	}

	public void setPcsuserid(String pcsuserid) {
		this.pcsuserid = pcsuserid;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public Date getBg_valid_from() {
		return bg_valid_from;
	}

	public void setBg_valid_from(Date bg_valid_from) {
		this.bg_valid_from = bg_valid_from;
	}

	public Date getBg_valid_to() {
		return bg_valid_to;
	}

	public void setBg_valid_to(Date bg_valid_to) {
		this.bg_valid_to = bg_valid_to;
	}

	public Date getLicense_from() {
		return license_from;
	}

	public void setLicense_from(Date license_from) {
		this.license_from = license_from;
	}

	public Date getLicense_to() {
		return license_to;
	}

	public void setLicense_to(Date license_to) {
		this.license_to = license_to;
	}


	

	
}
