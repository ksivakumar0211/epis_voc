package model.agent.master.registration;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import java.util.Date;
import model.util.IAuditEBean;

@Entity
@IdClass(AgentSignatoryDetailsEBeanPK.class)
@Table(name="PO_MD_AGENT_SIG") 
public class AgentSignatoryDetailsEBean implements IAuditEBean,Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String agent_sig_code,party_cd;
	
	
	private String sig_auth_name;
	private String sig_auth_desig;
	private String sig_auth_add;
	private String sig_auth_ph;
	private String sig_auth_email;
	private String sig_auth_status;
	private String del_flag;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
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
	
	public String getAgent_sig_code() {
		return agent_sig_code;
	}
	public void setAgent_sig_code(String agent_sig_code) {
		this.agent_sig_code = agent_sig_code;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getSig_auth_name() {
		return sig_auth_name;
	}
	public void setSig_auth_name(String sig_auth_name) {
		this.sig_auth_name = sig_auth_name;
	}
	public String getSig_auth_desig() {
		return sig_auth_desig;
	}
	public void setSig_auth_desig(String sig_auth_desig) {
		this.sig_auth_desig = sig_auth_desig;
	}
	public String getSig_auth_add() {
		return sig_auth_add;
	}
	public void setSig_auth_add(String sig_auth_add) {
		this.sig_auth_add = sig_auth_add;
	}
	public String getSig_auth_ph() {
		return sig_auth_ph;
	}
	public void setSig_auth_ph(String sig_auth_ph) {
		this.sig_auth_ph = sig_auth_ph;
	}
	public String getSig_auth_email() {
		return sig_auth_email;
	}
	public void setSig_auth_email(String sig_auth_email) {
		this.sig_auth_email = sig_auth_email;
	}
	public String getSig_auth_status() {
		return sig_auth_status;
	}
	public void setSig_auth_status(String sig_auth_status) {
		this.sig_auth_status = sig_auth_status;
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


}
