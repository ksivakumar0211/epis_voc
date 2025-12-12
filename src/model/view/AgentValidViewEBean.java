package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


@Entity
@IdClass(AgentValidViewPk.class)
@Table(name="po_agent_valid_vw")
public class AgentValidViewEBean implements  Serializable{
	
private static final long serialVersionUID = 1L;
	
	@Id private String party_cd;
	@Id private String agent_category;
	private String agent_nm,del_flag,account_lock,edi_payment,edidate,edimode,pcs_party_cd ;
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_from;
	@Temporal(TemporalType.TIMESTAMP)
	private Date license_to;
	@Temporal(TemporalType.TIMESTAMP)
	private Date bg_valid_from;
	@Temporal(TemporalType.TIMESTAMP)
	private Date bg_valid_to;
	
	private String active_flag;
	@Transient private String activeFlagDesc;
	
	private String message_field; //added by Sumoy
	
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	
	public String getAccount_lock() {
		return account_lock;
	}
	public void setAccount_lock(String account_lock) {
		this.account_lock = account_lock;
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
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public String getMessage_field() {
		return message_field;
	}
	public void setMessage_field(String message_field) {
		this.message_field = message_field;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getActiveFlagDesc() {
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	public String getPcs_party_cd() {
		return pcs_party_cd;
	}
	public void setPcs_party_cd(String pcs_party_cd) {
		this.pcs_party_cd = pcs_party_cd;
	}
	
	
	

}
