package model.portOperation.transaction.unclaimedCargo;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.transaction.rentRequisition.CalinvVcnVW183EBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_UNCLAIMED_CARGO")
public class UnclaimedCargoEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String unclaimed_id;
	
	private String ia_ea_no;
	private String item_no;
	private String logsheet_id; 
	private String cargo_log_srlno; 
	private String cargo_admision_doc_no; 
	private String dc_doc_number; 
	private String billing_agent_cd; 
	private String paying_agent_cd; 
	private String unclaimed_closure;
	private String zone_id;
	
	private String unclaimed_activity; 
	@Transient private String unclaimedActivityDesc;
	
	private String vessel_no;
	@Transient private String vesselName;
	private String quantity;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date unclaimed_from;
	@Transient private String unclaimed_from_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date unclaimed_upto;
	@Transient private String unclaimed_upto_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	private CalinvVcnVW183EBean calinvVcnVW183EBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "billing_agent_cd", insertable = false, updatable = false)
	private Party1VW168EBean partyVwEBeanForBillingAgent;
	
	@Transient private String billingAgentNm;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "paying_agent_cd", insertable = false, updatable = false)
	private Party1VW168EBean partyVwEBeanForPayingAgent;
	
	@Transient private String payingAgentNm;
	
	
	public String getUnclaimed_id() {
		return unclaimed_id;
	}
	public void setUnclaimed_id(String unclaimed_id) {
		this.unclaimed_id = unclaimed_id;
	}
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getLogsheet_id() {
		return logsheet_id;
	}
	public void setLogsheet_id(String logsheet_id) {
		this.logsheet_id = logsheet_id;
	}
	public String getCargo_log_srlno() {
		return cargo_log_srlno;
	}
	public void setCargo_log_srlno(String cargo_log_srlno) {
		this.cargo_log_srlno = cargo_log_srlno;
	}
	public String getCargo_admision_doc_no() {
		return cargo_admision_doc_no;
	}
	public void setCargo_admision_doc_no(String cargo_admision_doc_no) {
		this.cargo_admision_doc_no = cargo_admision_doc_no;
	}
	public String getDc_doc_number() {
		return dc_doc_number;
	}
	public void setDc_doc_number(String dc_doc_number) {
		this.dc_doc_number = dc_doc_number;
	}
	public String getBilling_agent_cd() {
		return billing_agent_cd;
	}
	public void setBilling_agent_cd(String billing_agent_cd) {
		this.billing_agent_cd = billing_agent_cd;
	}
	public String getPaying_agent_cd() {
		return paying_agent_cd;
	}
	public void setPaying_agent_cd(String paying_agent_cd) {
		this.paying_agent_cd = paying_agent_cd;
	}
	public String getUnclaimed_activity() {
		return unclaimed_activity;
	}
	public void setUnclaimed_activity(String unclaimed_activity) {
		this.unclaimed_activity = unclaimed_activity;
	}
	public String getUnclaimed_closure() {
		return unclaimed_closure;
	}
	public void setUnclaimed_closure(String unclaimed_closure) {
		this.unclaimed_closure = unclaimed_closure;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public Date getUnclaimed_from() {
		return unclaimed_from;
	}
	public void setUnclaimed_from(Date unclaimed_from) {
		this.unclaimed_from = unclaimed_from;
	}
	public String getUnclaimed_from_s() {
		unclaimed_from_s=ModelUtil.dateTimeYYYYToString(this.unclaimed_from);
		return unclaimed_from_s;
	}
	public void setUnclaimed_from_s(String unclaimed_from_s) {
		this.unclaimed_from_s = unclaimed_from_s;
		this.unclaimed_from=ModelUtil.stringToDateTimeYYYY(unclaimed_from_s);
	}
	public Date getUnclaimed_upto() {
		return unclaimed_upto;
	}
	public void setUnclaimed_upto(Date unclaimed_upto) {
		this.unclaimed_upto = unclaimed_upto;
	}
	public String getUnclaimed_upto_s() {
		unclaimed_upto_s=ModelUtil.dateTimeYYYYToString(this.unclaimed_upto);
		return unclaimed_upto_s;
	}
	public void setUnclaimed_upto_s(String unclaimed_upto_s) {
		this.unclaimed_upto_s = unclaimed_upto_s;
		this.unclaimed_upto=ModelUtil.stringToDateTimeYYYY(unclaimed_upto_s);
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public Party1VW168EBean getPartyVwEBeanForBillingAgent() {
		return partyVwEBeanForBillingAgent;
	}
	public void setPartyVwEBeanForBillingAgent(
			Party1VW168EBean partyVwEBeanForBillingAgent) {
		this.partyVwEBeanForBillingAgent = partyVwEBeanForBillingAgent;
	}
	public String getBillingAgentNm() {
		if (this.partyVwEBeanForBillingAgent != null)
		{
			return this.partyVwEBeanForBillingAgent.getAgent_nm();
		}
		return billingAgentNm;
	}
	public void setBillingAgentNm(String billingAgentNm) {
		this.billingAgentNm = billingAgentNm;
	}
	public Party1VW168EBean getPartyVwEBeanForPayingAgent() {
		return partyVwEBeanForPayingAgent;
	}
	public void setPartyVwEBeanForPayingAgent(
			Party1VW168EBean partyVwEBeanForPayingAgent) {
		this.partyVwEBeanForPayingAgent = partyVwEBeanForPayingAgent;
	}
	public String getPayingAgentNm() {
		if (this.partyVwEBeanForPayingAgent != null)
		{
			return this.partyVwEBeanForPayingAgent.getAgent_nm();
		}
		return payingAgentNm;
	}
	public void setPayingAgentNm(String payingAgentNm) {
		this.payingAgentNm = payingAgentNm;
	}
	public String getUnclaimedActivityDesc() {
		if(this.unclaimed_activity != null)
		{
			if(this.unclaimed_activity.equals("N"))
				return "Not Operated";
					else
						return "...";
		}
		return unclaimedActivityDesc;
	}
	public void setUnclaimedActivityDesc(String unclaimedActivityDesc) {
		this.unclaimedActivityDesc = unclaimedActivityDesc;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public CalinvVcnVW183EBean getCalinvVcnVW183EBean() {
		return calinvVcnVW183EBean;
	}
	public void setCalinvVcnVW183EBean(CalinvVcnVW183EBean calinvVcnVW183EBean) {
		this.calinvVcnVW183EBean = calinvVcnVW183EBean;
	}

	
	

}
