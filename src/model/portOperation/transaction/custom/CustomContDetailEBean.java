package model.portOperation.transaction.custom;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;


@Entity
@IdClass(CustomContDetailPK.class)
@Table(name="PO_TD_CUSTOM_DOC_CONT")
public class CustomContDetailEBean implements IAuditEBean,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String custom_doc_id;
	@Id private String srl_no;
	
	private String line_no;
	private String sub_line_no;
	private String container_no;
	private String container_seal_no;
	
	private String container_agent_code;
	@Transient private String container_agent_desc;
	//For Container Agent(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "container_agent_code", insertable = false, updatable = false)
	private AgentRegistrationEBean containerAgentBean;
	//For Container Agent(ends)
	
	private String container_status;
	@Transient private String containerStatusDesc;
	
	private String total_no_of_packages_in_cont;
	private String container_weight;
	
	private String iso_code;
	
	private String soc_flag;
	@Transient private String socFlagDesc;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@ManyToOne
	@JoinColumns(
		{
		 @JoinColumn(name="custom_doc_id",referencedColumnName="custom_doc_id",insertable=false, updatable=false)
		}
	)
	private CustomHeaderEBean customHeader;

	//Getter Setter Methods starts
	
	public String getCustom_doc_id() {
		return custom_doc_id;
	}

	public void setCustom_doc_id(String custom_doc_id) {
		this.custom_doc_id = custom_doc_id;
	}

	public String getSrl_no() {
		return srl_no;
	}

	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}

	public String getLine_no() {
		return line_no;
	}

	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}

	public String getSub_line_no() {
		return sub_line_no;
	}

	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getContainer_seal_no() {
		return container_seal_no;
	}

	public void setContainer_seal_no(String container_seal_no) {
		this.container_seal_no = container_seal_no;
	}

	public String getContainer_agent_code() {
		return container_agent_code;
	}

	public void setContainer_agent_code(String container_agent_code) {
		this.container_agent_code = container_agent_code;
	}

	public String getContainer_agent_desc() {
		return container_agent_desc;
	}

	public void setContainer_agent_desc(String container_agent_desc) {
		this.container_agent_desc = container_agent_desc;
	}

	public AgentRegistrationEBean getContainerAgentBean() {
		return containerAgentBean;
	}

	public void setContainerAgentBean(AgentRegistrationEBean containerAgentBean) {
		this.containerAgentBean = containerAgentBean;
	}

	public String getContainer_status() {
		return container_status;
	}

	public void setContainer_status(String container_status) {
		this.container_status = container_status;
	}

	public String getContainerStatusDesc() {
		if(this.container_status != null)
		{
			if(this.container_status.equals("NOR"))
				return "Normal";
			else 
				if(this.container_status.equals("REF"))
					return "Reffer";
				else
					return "...";
		}
		return containerStatusDesc;
	}

	public void setContainerStatusDesc(String containerStatusDesc) {
		this.containerStatusDesc = containerStatusDesc;
	}

	public String getTotal_no_of_packages_in_cont() {
		return total_no_of_packages_in_cont;
	}

	public void setTotal_no_of_packages_in_cont(String total_no_of_packages_in_cont) {
		this.total_no_of_packages_in_cont = total_no_of_packages_in_cont;
	}

	public String getContainer_weight() {
		return container_weight;
	}

	public void setContainer_weight(String container_weight) {
		this.container_weight = container_weight;
	}

	public String getIso_code() {
		return iso_code;
	}

	public void setIso_code(String iso_code) {
		this.iso_code = iso_code;
	}

	public String getSoc_flag() {
		return soc_flag;
	}

	public void setSoc_flag(String soc_flag) {
		this.soc_flag = soc_flag;
	}

	public String getSocFlagDesc() {
		if(this.soc_flag != null)
		{
			if(this.soc_flag.equals("N"))
				return "No";
			else 
				if(this.soc_flag.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return socFlagDesc;
	}

	public void setSocFlagDesc(String socFlagDesc) {
		this.socFlagDesc = socFlagDesc;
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

	public CustomHeaderEBean getCustomHeader() {
		return customHeader;
	}

	public void setCustomHeader(CustomHeaderEBean customHeader) {
		this.customHeader = customHeader;
	}

	//Getter Setter Methods ends
	
}
