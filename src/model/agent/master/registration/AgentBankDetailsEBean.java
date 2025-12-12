package model.agent.master.registration;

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

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(AgentBankDetailsPK.class)
@Table(name="PO_MD_AGENT_BANK") 
public class AgentBankDetailsEBean implements IAuditEBean,Serializable {
	
	
	private static final long serialVersionUID = 1L;
	@Id private String agent_bank_code,party_cd;
	
	private String cmb_srl_no;
	private String account_type;
	private String account_number;
	private String bank_name;
	private String branch_name;
	private String micr_code;
	private String del_flag;
	private String edidate, edimode, pcsuserid;		//new fields added on 29.11.2012. by Prosenjit as instructed by Subhabrata da.
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	//*********************Added by Jayanta Start*************************************************
	private String agent_category,service_cat_license_no,bank_guarantee_ref,account_lock;
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_from, license_to,bg_valid_from, bg_valid_to;
	@Transient
	private String license_from_s, license_to_s,bg_valid_from_s, bg_valid_to_s,agent_category_desc;
	
	String port_bank_name;
	String port_branch_name;
	String port_account_number;
	String port_account_type;
	String port_micr_code ;
	String edi_payment;
	
	@Transient
	String ediPaymentDesc;

	//***************************Added by Jayanta End***********************************************************
	@ManyToOne
	@JoinColumn(name="party_cd", referencedColumnName="party_cd", insertable=false, updatable=false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	
	
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	public String getAgent_bank_code() {
		return agent_bank_code;
	}
	public void setAgent_bank_code(String agent_bank_code) {
		this.agent_bank_code = agent_bank_code;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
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
	public String getLicense_from_s() {
		license_from_s=ModelUtil.dateTimeYYYYToString(this.license_from);
		return license_from_s;
	}
	public void setLicense_from_s(String license_from_s) {
		this.license_from=ModelUtil.stringToDateTimeYYYY(license_from_s);
		this.license_from_s = license_from_s;
	}
	public String getLicense_to_s() {
		license_to_s=ModelUtil.dateTimeYYYYToString(this.license_to);
		return license_to_s;
	}
	public void setLicense_to_s(String license_to_s) {
		this.license_to=ModelUtil.stringToDateTimeYYYY(license_to_s);
		this.license_to_s = license_to_s;
	}
	public String getBg_valid_from_s() {
		bg_valid_from_s=ModelUtil.dateTimeYYYYToString(this.bg_valid_from);
		return bg_valid_from_s;
	}
	public void setBg_valid_from_s(String bg_valid_from_s) {
		this.bg_valid_from=ModelUtil.stringToDateTimeYYYY(bg_valid_from_s);
		this.bg_valid_from_s = bg_valid_from_s;
	}
	public String getBg_valid_to_s() {
		bg_valid_to_s=ModelUtil.dateTimeYYYYToString(this.bg_valid_to);
		return bg_valid_to_s;
	}
	public void setBg_valid_to_s(String bg_valid_to_s) {
		this.bg_valid_to=ModelUtil.stringToDateTimeYYYY(bg_valid_to_s);
		this.bg_valid_to_s = bg_valid_to_s;
	}
	public String getAgent_category_desc() {
		return agent_category_desc;
	}
	public void setEdi_payment(String edi_payment) {
		this.edi_payment = edi_payment;
	}
	public void setAgent_category_desc(String agent_category_desc) {
		this.agent_category_desc = agent_category_desc;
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
	
	public String getEdiPaymentDesc() {
		if(this.edi_payment != null)
		{
			if(this.edi_payment.equals("Y"))
				return "Yes";
			else 
				if(this.edi_payment.equals("N"))
					return "No";
				else
					return "...";
		}
		return ediPaymentDesc;
	}
	public void setEdiPaymentDesc(String ediPaymentDesc) {
		this.ediPaymentDesc = ediPaymentDesc;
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
	
	
	
}
