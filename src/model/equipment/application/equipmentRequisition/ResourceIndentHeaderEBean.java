package model.equipment.application.equipmentRequisition;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@Table(name="EQ_TH_RESOURCE_INDENT")
public class ResourceIndentHeaderEBean implements IAuditEBean,Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String resource_indent_id;
	
	private String sa_agent,stevedor_agent,imp_exp_flag,vcn,approved_reject_by,rejection_reason,status,zone_id,cancel_approved_by,cancel_reason,calinv_amendment_number,agent_category,chargeble,basis_of_reqrm;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date resource_indent_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approved_reject_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cancel_approved_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cancel_date_by_agent;

	String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String statusDesc;
	
	@Transient
	private String importExportDesc;
	
	@Transient
	String foreignCostalFlag;
	
	@Transient
	String foreignCostalFlagDesc;
	
	@Transient
	String resource_indent_date_s;
	
	@Transient
	String approved_reject_on_s;
	
	@Transient
	String cancel_approved_on_s;
	
	@Transient
	String cancel_date_by_agent_s;
	
	@Transient
	String sa_agent_name;	

	@Transient
	String stevedor_agent_name;
	@Transient private String vessel_name;
	@Transient private String vessel_no;
	
	@Transient private String agentCategoryDesc;
	
	@Transient
	String chargebleDesc;
	
	@Transient
	String basisOfReqrmDesc;

	@OneToMany(mappedBy="resourceIndentHeader",cascade=CascadeType.ALL)
    private List<ResourceIndentEquipmentDetailEBean> resourceIndentDeatil;
	
	//LOV for VCN
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumns({@JoinColumn(name="vcn",referencedColumnName="calinv_vcn",insertable=false, updatable=false),
		@JoinColumn(name="calinv_amendment_number", referencedColumnName="calinv_amendment_number", insertable=false, updatable=false)})	
	private EquipmentVcnIndentVWEBean equipmentVcnIndentVWEBean;
	//private CALINVEBean calINVEBean;
	
	//LOV for SA AGENT
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "stevedor_agent", referencedColumnName = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	

	public String getResource_indent_id() {
		return resource_indent_id;
	}

	public void setResource_indent_id(String resource_indent_id) {
		this.resource_indent_id = resource_indent_id;
	}

	public String getSa_agent() {
		return sa_agent;
	}

	public void setSa_agent(String sa_agent) {
		this.sa_agent = sa_agent;
	}

	public String getStevedor_agent() {
		return stevedor_agent;
	}

	public void setStevedor_agent(String stevedor_agent) {
		this.stevedor_agent = stevedor_agent;
	}

	public String getImp_exp_flag() {
		return imp_exp_flag;
	}

	public void setImp_exp_flag(String imp_exp_flag) {
		this.imp_exp_flag = imp_exp_flag;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getApproved_reject_by() {
		return approved_reject_by;
	}

	public void setApproved_reject_by(String approved_reject_by) {
		this.approved_reject_by = approved_reject_by;
	}

	public String getRejection_reason() {
		return rejection_reason;
	}

	public void setRejection_reason(String rejection_reason) {
		this.rejection_reason = rejection_reason;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getResource_indent_date() {
		return resource_indent_date;
	}

	public void setResource_indent_date(Date resource_indent_date) {
		this.resource_indent_date = resource_indent_date;
	}

	public Date getApproved_reject_on() {
		return approved_reject_on;
	}

	public void setApproved_reject_on(Date approved_reject_on) {
		this.approved_reject_on = approved_reject_on;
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

	

	public String getResource_indent_date_s() {
		return ModelUtil.dateTimeToString(this.resource_indent_date);		
	}

	public void setResource_indent_date_s(String resource_indent_date_s) {
		this.resource_indent_date = ModelUtil.stringToDateTime(resource_indent_date_s);		
	}

	public String getApproved_reject_on_s() {
		return approved_reject_on_s;
	}

	public void setApproved_reject_on_s(String approved_reject_on_s) {
		this.approved_reject_on_s = approved_reject_on_s;
	}

	public List<ResourceIndentEquipmentDetailEBean> getResourceIndentDeatil() {
		return resourceIndentDeatil;
	}

	public void setResourceIndentDeatil(List<ResourceIndentEquipmentDetailEBean> resourceIndentDeatil) {
		this.resourceIndentDeatil = resourceIndentDeatil;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

/*	public CALINVEBean getCalINVEBean() {
		return calINVEBean;
	}

	public void setCalINVEBean(CALINVEBean calINVEBean) {
		this.calINVEBean = calINVEBean;
	}*/

	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}	
	
	public String getSa_agent_name() {		
		if(this.equipmentVcnIndentVWEBean != null)
		{
			return this.equipmentVcnIndentVWEBean.getAgent_nm();
		}
		return sa_agent_name;
	}

	public void setSa_agent_name(String sa_agent_name) {
		this.sa_agent_name = sa_agent_name;
	}

	public String getCancel_approved_by() {
		return cancel_approved_by;
	}

	public void setCancel_approved_by(String cancel_approved_by) {
		this.cancel_approved_by = cancel_approved_by;
	}

	public String getCancel_reason() {
		return cancel_reason;
	}

	public void setCancel_reason(String cancel_reason) {
		this.cancel_reason = cancel_reason;
	}

	public Date getCancel_approved_on() {
		return cancel_approved_on;
	}

	public void setCancel_approved_on(Date cancel_approved_on) {
		this.cancel_approved_on = cancel_approved_on;
	}

	public String getCancel_approved_on_s() {
		return ModelUtil.dateTimeToString(this.cancel_approved_on);			
	}

	public void setCancel_approved_on_s(String cancel_approved_on_s) {
		this.cancel_approved_on = ModelUtil.stringToDateTime(cancel_approved_on_s);			
	}
	
	public String getCancel_date_by_agent_s() {
		return ModelUtil.dateTimeToString(this.cancel_date_by_agent);			
	}

	public void setCancel_date_by_agent_s(String cancel_date_by_agent_s) {
		this.cancel_date_by_agent = ModelUtil.stringToDateTime(cancel_date_by_agent_s);			
	}
	
	public Date getCancel_date_by_agent() {
		return cancel_date_by_agent;
	}

	public void setCancel_date_by_agent(Date cancel_date_by_agent) {
		this.cancel_date_by_agent = cancel_date_by_agent;
	}

	public String getStatusDesc() {		
		if(this.status != null)
		{
			if(this.status.equals("S"))
				return "SUBMIT";
			else if(this.status.equals("D"))
				return "DRAFT";
			else if(this.status.equals("A"))
				return "APPROVED";
			else if(this.status.equals("R"))
				return "REJECTED";
			else if(this.status.equals("T"))
				return "TO BE CANCEL";
			else if(this.status.equals("C"))
				return "CANCELLED";
			else if(this.status.equals("N"))
				return "CANCEL REJECTED";
			else
				return "...";
		}
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public String getImportExportDesc() {
		if(this.imp_exp_flag != null)
		{
			if(this.imp_exp_flag.equals("I"))
				return "IMPORT";
			else if(this.imp_exp_flag.equals("E"))
				return "EXPORT";			
			else
				return "...";
		}
		return importExportDesc;
	}

	public void setImportExportDesc(String importExportDesc) {
		this.importExportDesc = importExportDesc;
	}

	public String getCalinv_amendment_number() {
		return calinv_amendment_number;
	}

	public void setCalinv_amendment_number(String calinv_amendment_number) {
		this.calinv_amendment_number = calinv_amendment_number;
	}
	
	public String getStevedor_agent_name() {
		if(this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return stevedor_agent_name;
	}

	public void setStevedor_agent_name(String stevedor_agent_name) {
		this.stevedor_agent_name = stevedor_agent_name;
	}

	public EquipmentVcnIndentVWEBean getEquipmentVcnIndentVWEBean() {
		return equipmentVcnIndentVWEBean;
	}

	public void setEquipmentVcnIndentVWEBean(EquipmentVcnIndentVWEBean equipmentVcnIndentVWEBean) {
		this.equipmentVcnIndentVWEBean = equipmentVcnIndentVWEBean;
	}

	public String getVessel_name() {
		if(this.equipmentVcnIndentVWEBean != null)
		{
			return this.equipmentVcnIndentVWEBean.getVessel_name();
		}
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getVessel_no() {
		if(this.equipmentVcnIndentVWEBean != null)
		{
			return this.equipmentVcnIndentVWEBean.getVessel_no();
		}
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getAgent_category() {
		return agent_category;
	}

	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}

	public String getAgentCategoryDesc() {
		if(this.agent_category != null)
		{
			if(this.agent_category.equals("CH"))
				return "CH---Cargo handling";
			else if(this.agent_category.equals("SV"))
				return "SV---Stevedor";	
			else if(this.agent_category.equals("ST"))
				return "ST---Steeming";	
			else
				return agent_category;
		}
		return agentCategoryDesc;
	}

	public void setAgentCategoryDesc(String agentCategoryDesc) {
		this.agentCategoryDesc = agentCategoryDesc;
	}
	
	

	public String getForeignCostalFlag() {
		if(this.equipmentVcnIndentVWEBean != null)
		{
			return this.equipmentVcnIndentVWEBean.getStatus_foreign_coastal();
		}
		return foreignCostalFlag;
	}

	public void setForeignCostalFlag(String foreignCostalFlag) {
		this.foreignCostalFlag = foreignCostalFlag;
	}

	public String getForeignCostalFlagDesc() {
		if(this.equipmentVcnIndentVWEBean != null)
		{
			//return this.equipmentVcnIndentVWEBean.getStatus_foreign_coastal();
			if(this.equipmentVcnIndentVWEBean.getStatus_foreign_coastal().equals("F"))
				return "Foreign";
			else 
				if(this.equipmentVcnIndentVWEBean.getStatus_foreign_coastal().equals("C"))
					return "Costal";
				else
					return "...";
		}
		return foreignCostalFlagDesc;
	}

	public void setForeignCostalFlagDesc(String foreignCostalFlagDesc) {
		this.foreignCostalFlagDesc = foreignCostalFlagDesc;
	}

	public String getChargeble() {		
		return chargeble;
	}

	public void setChargeble(String chargeble) {
		this.chargeble = chargeble;
	}

	public String getChargebleDesc() {
		if(this.chargeble != null)
		{
			if(this.chargeble.equals("Y"))
				return "Yes";
			else 
				if(this.chargeble.equals("N"))
					return "No";
				else
					return "...";
		}
		return chargebleDesc;
	}

	public void setChargebleDesc(String chargebleDesc) {
		this.chargebleDesc = chargebleDesc;
	}

	public String getBasis_of_reqrm() {		
		return basis_of_reqrm;
	}

	public void setBasis_of_reqrm(String basis_of_reqrm) {
		this.basis_of_reqrm = basis_of_reqrm;
	}

	public String getBasisOfReqrmDesc() {
		if(this.basis_of_reqrm != null)
		{
			if(this.basis_of_reqrm.equals("U/31"))
				return "Shift";
			else 
				if(this.basis_of_reqrm.equals("U/6"))
					return "Hours";
				else 
					if(this.basis_of_reqrm.equals("U/100"))
						return "Tonnes Per Hoist";
				else
					return "...";
		}
		return basisOfReqrmDesc;
	}

	public void setBasisOfReqrmDesc(String basisOfReqrmDesc) {
		this.basisOfReqrmDesc = basisOfReqrmDesc;
	}	
	
	
	
	
	
}
