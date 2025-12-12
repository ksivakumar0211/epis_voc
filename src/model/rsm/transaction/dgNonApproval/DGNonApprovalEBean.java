package model.rsm.transaction.dgNonApproval;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;


@Entity
@IdClass(DGNonApprovalEBeanPK.class)
@Table(name="RM_T_DG_Non_Approved")
public class DGNonApprovalEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	private String vcn;
	@Id
	private String imdg_un_no;
	
	private String imdg_code_or_page_no;
	private String ca_code_agent;
	private String ca_code_pcs;
	
	private String agent_name;
	private String agent_phone;
	private String agent_address;
	private String agent_email_id;
	private String marine_dept_email_id;
	private String fire_n_safety_dept_email_id;
	private String remarks;
	
	
	private String mail_sent;
	private String mail_sent_history;
	
	public String getMail_sent_history() {
		return mail_sent_history;
	}

	public void setMail_sent_history(String mail_sent_history) {
		this.mail_sent_history = mail_sent_history;
	}

	public String getMail_sent() {
		return mail_sent;
	}

	public void setMail_sent(String mail_sent) {
		this.mail_sent = mail_sent;
	}

	public String getAgent_name() {
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}

	public String getAgent_phone() {
		return agent_phone;
	}

	public void setAgent_phone(String agent_phone) {
		this.agent_phone = agent_phone;
	}

	public String getAgent_address() {
		return agent_address;
	}

	public void setAgent_address(String agent_address) {
		this.agent_address = agent_address;
	}

	public String getAgent_email_id() {
		return agent_email_id;
	}

	public void setAgent_email_id(String agent_email_id) {
		this.agent_email_id = agent_email_id;
	}

	public String getMarine_dept_email_id() {
		return marine_dept_email_id;
	}

	public void setMarine_dept_email_id(String marine_dept_email_id) {
		this.marine_dept_email_id = marine_dept_email_id;
	}

	public String getFire_n_safety_dept_email_id() {
		return fire_n_safety_dept_email_id;
	}

	public void setFire_n_safety_dept_email_id(String fire_n_safety_dept_email_id) {
		this.fire_n_safety_dept_email_id = fire_n_safety_dept_email_id;
	}
	
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	
	


	
		
				
	public String getImdg_code_or_page_no() {
		return imdg_code_or_page_no;
	}

	public void setImdg_code_or_page_no(String imdg_code_or_page_no) {
		this.imdg_code_or_page_no = imdg_code_or_page_no;
	}
	
	
	public String getCa_code_pcs() {
		return ca_code_pcs;
	}

	public void setCa_code_pcs(String ca_code_pcs) {
		this.ca_code_pcs = ca_code_pcs;
	}

	public String getCa_code_agent() {
		return ca_code_agent;
	}

	public void setCa_code_agent(String ca_code_agent) {
		this.ca_code_agent = ca_code_agent;
	}
	
	
	
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	
	public String getImdg_un_no() {
		return imdg_un_no;
	}

	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
	}

	
	//--
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Override
	public String getCreated_by() {
		return created_by;
	}

	@Override
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	@Override
	public Date getCreated_on() {
		return created_on;
	}
	
	@Override
	public String getModified_by() {
		return modified_by;
	}

	@Override
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
	@Override
	public Date getModified_on() {
		return modified_on;
	}

	@Override
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}


	@Override
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

}
