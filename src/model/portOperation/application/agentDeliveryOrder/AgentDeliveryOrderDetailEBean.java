/*********************************************************************
*
* File Name:				AgentDeliveryOrderDetailEBean.java
* Date of Creation:		    04-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II; Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.application.agentDeliveryOrder;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumns;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
import model.portOperation.master.pcsPackageType.PCSPackageTypeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;

@Entity
@IdClass(AgentDeliveryOrderDetailPK.class)
@Table(name="PO_TD_AGDORD_BL_PCS") 

public class AgentDeliveryOrderDetailEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String agdord_document_number;
	@Id private String agdord_ammendment_no;   
	@Id private String record_number;			 //Composite PK
	
	private String name_of_consignee; 
	private String consignee_address_1; 
	private String consignee_address_2; 
	private String consignee_city; 
	private String consignee_state; 
	private String port_of_loading; 
	private String port_of_discharge; 
	private String containerised; 
	private String container_no; 
	private String container_iso_code; 
	private String cargo_description; 
	private String number_of_packages; 
	private String package_code; 
	private String marks_and_numbers; 
	private String freight_paid; 
	private String receipt_number; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date receipt_date;
	
	//	FOR NON - DB Field
	@Transient
	private String receipt_date_s;
	
	private String stamp_duty; 
	private String stamp_duty_paid;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date stamp_duty_paid_date;
	
	//	FOR NON - DB Field
	@Transient
	private String stamp_duty_paid_date_s;
	
	private String delivery_to;
	private String authorisation_code_of_agent; 
	private String cha_code; 
	private String total_gross_weight; 
	private String direct_transit; 
	private String stage; 
	private String ie_code; 
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String containerisedDesc;
	@Transient
	private String freightPaidDesc;
	@Transient
	private String directTransitDesc;
	@Transient
	private String stageDesc;
	@Transient
	private String stampDutyDesc;
	
	//This Transient Field Has been used against Package Code LOV
	@Transient
	private String packageTypeDesc,pcsPackageTypeDesc;
	//This Transient Field Has been used against Package Code LOV
	@Transient
	private String contISOCodeDesc,pcsCtrIsoCdDesc;
	//This Transient Field Has been used against Port of Loading LOV
	@Transient
	private String portLoadingDesc,pcsPortDesc;
	//This Transient Field Has been used against Port of Discharge LOV
	@Transient
	private String portDischargeDesc,pcsPortDesc2;
	//This Transient Field Has been used against CHA Code LOV
	@Transient
	private String agNameDesc,pcsPartyCodeDesc;
	//This Transient Field Has been used against IE Code LOV
	@Transient
	private String agNmDesc,pcsPartyCodeDesc2;

	/* ********************************************************************
	 * Mapping For AgentDeliveryOrderHeader with Composite PK Starts Here
	 * ********************************************************************/
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="agdord_document_number", referencedColumnName="agdord_document_number", insertable=false, updatable=false),
			@JoinColumn(name="agdord_ammendment_no", referencedColumnName="agdord_ammendment_no", insertable=false, updatable=false)
				})
    private AgentDeliveryOrderEBean agentDeliveryOrderHdr;

	
	/* ********************************************************************
	 * Mapping For AgentDeliveryOrderHeader with Composite PK Ends Here
	 * ********************************************************************/
	
	public AgentDeliveryOrderEBean getAgentDeliveryOrderHdr() {
		return agentDeliveryOrderHdr;
	}
	public void setAgentDeliveryOrderHdr(AgentDeliveryOrderEBean agentDeliveryOrderHdr) {
		this.agentDeliveryOrderHdr = agentDeliveryOrderHdr;
	}
	
	/* ***********************************************************************
	 * Mapping for LOV Starts Here
	 * ***********************************************************************/
	
	//LOV for Package Code
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "package_code", insertable = false, updatable = false)
	private PCSPackageTypeEBean pcsPckTypeEBean;
	
	//LOV for ISO Code of Container
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "container_iso_code", insertable = false, updatable = false)
	private ContainerISOCodeEBean contISOCodeEBean;
	
	//LOV for Port of Loading LOV
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_of_loading", insertable = false, updatable = false)
	private PortEBean portEBean;
	
	//LOV for Port of Discharge LOV
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_of_discharge", insertable = false, updatable = false)
	private PortEBean portDischargeEBean;
	
	//LOV for CHA Code LOV
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cha_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agRegEBean;
	
	//LOV for IE Code LOV
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ie_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agRegistrationEBean;
	
	/* ***********************************************************************
	 * Mapping for LOV Ends Here
	 * ***********************************************************************/
	
	public PCSPackageTypeEBean getPcsPckTypeEBean() {
		return pcsPckTypeEBean;
	}
	public void setPcsPckTypeEBean(PCSPackageTypeEBean pcsPckTypeEBean) {
		this.pcsPckTypeEBean = pcsPckTypeEBean;
	}	
	public ContainerISOCodeEBean getContISOCodeEBean() {
		return contISOCodeEBean;
	}
	public void setContISOCodeEBean(ContainerISOCodeEBean contISOCodeEBean) {
		this.contISOCodeEBean = contISOCodeEBean;
	}
	public PortEBean getPortEBean() {
		return portEBean;
	}
	public void setPortEBean(PortEBean portEBean) {
		this.portEBean = portEBean;
	}
	public PortEBean getPortDischargeEBean() {
		return portDischargeEBean;
	}
	public void setPortDischargeEBean(PortEBean portDischargeEBean) {
		this.portDischargeEBean = portDischargeEBean;
	}
	public AgentRegistrationEBean getAgRegEBean() {
		return agRegEBean;
	}
	public void setAgRegEBean(AgentRegistrationEBean agRegEBean) {
		this.agRegEBean = agRegEBean;
	}
	public AgentRegistrationEBean getAgRegistrationEBean() {
		return agRegistrationEBean;
	}
	public void setAgRegistrationEBean(AgentRegistrationEBean agRegistrationEBean) {
		this.agRegistrationEBean = agRegistrationEBean;
	}
	public String getContainerisedDesc() {
		if(this.containerised != null)
		{
			if(this.containerised.equals("Y"))
				return "Yes";
			else
				if(this.containerised.equals("N"))
					return "No";
				else
					return "...";
		}
		return containerisedDesc;
	}	
	public void setContainerisedDesc(String containerisedDesc) {
		this.containerisedDesc = containerisedDesc;
	}
	public String getFreightPaidDesc() {
		if(this.freight_paid != null)
		{
			if(this.freight_paid.equals("Y"))
				return "Yes";
			else
				if(this.freight_paid.equals("N"))
					return "No";
				else
					return "...";
		}
		return freightPaidDesc;
	}
	public void setFreightPaidDesc(String freightPaidDesc) {
		this.freightPaidDesc = freightPaidDesc;
	}
	public String getDirectTransitDesc() {
		if(this.direct_transit != null)
		{
			if(this.direct_transit.equals("D"))
				return "Direct";
			else
				if(this.direct_transit.equals("T"))
					return "Transit";
				else
					return "...";
		}
		return directTransitDesc;
	}
	public void setDirectTransitDesc(String directTransitDesc) {
		this.directTransitDesc = directTransitDesc;
	}
	public String getStageDesc() {
		if(this.stage != null)
		{
			if(this.stage.equals("F"))
				return "Full Delivery";
			else
				if(this.stage.equals("P"))
					return "Part Delivery";
				else
					return "...";
		}
		return stageDesc;
	}
	public void setStageDesc(String stageDesc) {
		this.stageDesc = stageDesc;
	}
	public String getStampDutyDesc() {
		if(this.stamp_duty != null)
		{
			if(this.stamp_duty.equals("Y"))
				return "Yes";
			else
				if(this.stamp_duty.equals("N"))
					return "No";
				else
					return "...";
		}
		return stampDutyDesc;
	}
	public void setStampDutyDesc(String stampDutyDesc) {
		this.stampDutyDesc = stampDutyDesc;
	}
	
	public String getAgdord_document_number() {
		return agdord_document_number;
	}
	public void setAgdord_document_number(String agdord_document_number) {
		this.agdord_document_number = agdord_document_number;
	}
	public String getAgdord_ammendment_no() {
		return agdord_ammendment_no;
	}
	public void setAgdord_ammendment_no(String agdord_ammendment_no) {
		this.agdord_ammendment_no = agdord_ammendment_no;
	}
	public String getRecord_number() {
		return record_number;
	}
	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}
	public String getName_of_consignee() {
		return name_of_consignee;
	}
	public void setName_of_consignee(String name_of_consignee) {
		this.name_of_consignee = name_of_consignee;
	}
	public String getConsignee_address_1() {
		return consignee_address_1;
	}
	public void setConsignee_address_1(String consignee_address_1) {
		this.consignee_address_1 = consignee_address_1;
	}
	public String getConsignee_address_2() {
		return consignee_address_2;
	}
	public void setConsignee_address_2(String consignee_address_2) {
		this.consignee_address_2 = consignee_address_2;
	}
	public String getConsignee_city() {
		return consignee_city;
	}
	public void setConsignee_city(String consignee_city) {
		this.consignee_city = consignee_city;
	}
	public String getConsignee_state() {
		return consignee_state;
	}
	public void setConsignee_state(String consignee_state) {
		this.consignee_state = consignee_state;
	}
	public String getPort_of_loading() {
		return port_of_loading;
	}
	public void setPort_of_loading(String port_of_loading) {
		this.port_of_loading = port_of_loading;
	}
	public String getPort_of_discharge() {
		return port_of_discharge;
	}
	public void setPort_of_discharge(String port_of_discharge) {
		this.port_of_discharge = port_of_discharge;
	}
	public String getContainerised() {
		return containerised;
	}
	public void setContainerised(String containerised) {
		this.containerised = containerised;
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getContainer_iso_code() {
		return container_iso_code;
	}
	public void setContainer_iso_code(String container_iso_code) {
		this.container_iso_code = container_iso_code;
	}
	public String getCargo_description() {
		return cargo_description;
	}
	public void setCargo_description(String cargo_description) {
		this.cargo_description = cargo_description;
	}
	public String getNumber_of_packages() {
		return number_of_packages;
	}
	public void setNumber_of_packages(String number_of_packages) {
		this.number_of_packages = number_of_packages;
	}
	public String getPackage_code() {
		return package_code;
	}
	public void setPackage_code(String package_code) {
		this.package_code = package_code;
	}
	public String getMarks_and_numbers() {
		return marks_and_numbers;
	}
	public void setMarks_and_numbers(String marks_and_numbers) {
		this.marks_and_numbers = marks_and_numbers;
	}
	public String getFreight_paid() {
		return freight_paid;
	}
	public void setFreight_paid(String freight_paid) {
		this.freight_paid = freight_paid;
	}
	public String getReceipt_number() {
		return receipt_number;
	}
	public void setReceipt_number(String receipt_number) {
		this.receipt_number = receipt_number;
	}
	public Date getReceipt_date() {
		return receipt_date;
	}
	public void setReceipt_date(Date receipt_date) {
		this.receipt_date = receipt_date;
	}
	public String getStamp_duty() {
		return stamp_duty;
	}
	public void setStamp_duty(String stamp_duty) {
		this.stamp_duty = stamp_duty;
	}
	public String getStamp_duty_paid() {
		return stamp_duty_paid;
	}
	public void setStamp_duty_paid(String stamp_duty_paid) {
		this.stamp_duty_paid = stamp_duty_paid;
	}
	public Date getStamp_duty_paid_date() {
		return stamp_duty_paid_date;
	}
	public void setStamp_duty_paid_date(Date stamp_duty_paid_date) {
		this.stamp_duty_paid_date = stamp_duty_paid_date;
	}
	public String getDelivery_to() {
		return delivery_to;
	}
	public void setDelivery_to(String delivery_to) {
		this.delivery_to = delivery_to;
	}
	public String getAuthorisation_code_of_agent() {
		return authorisation_code_of_agent;
	}
	public void setAuthorisation_code_of_agent(String authorisation_code_of_agent) {
		this.authorisation_code_of_agent = authorisation_code_of_agent;
	}
	public String getCha_code() {
		return cha_code;
	}
	public void setCha_code(String cha_code) {
		this.cha_code = cha_code;
	}
	public String getTotal_gross_weight() {
		return total_gross_weight;
	}
	public void setTotal_gross_weight(String total_gross_weight) {
		this.total_gross_weight = total_gross_weight;
	}
	public String getDirect_transit() {
		return direct_transit;
	}
	public void setDirect_transit(String direct_transit) {
		this.direct_transit = direct_transit;
	}
	public String getStage() {
		return stage;
	}
	public void setStage(String stage) {
		this.stage = stage;
	}
	public String getIe_code() {
		return ie_code;
	}
	public void setIe_code(String ie_code) {
		this.ie_code = ie_code;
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
	public String getReceipt_date_s() {
		return ModelUtil.dateYYYYToString(this.receipt_date);
	}
	public void setReceipt_date_s(String receipt_date_s) {
		this.receipt_date=ModelUtil.stringToDateYYYY(receipt_date_s);
	}
	public String getStamp_duty_paid_date_s() {
		return ModelUtil.dateYYYYToString(this.stamp_duty_paid_date);
	}
	public void setStamp_duty_paid_date_s(String stamp_duty_paid_date_s) {
		this.stamp_duty_paid_date=ModelUtil.stringToDateYYYY(stamp_duty_paid_date_s);
	}
	public String getPackageTypeDesc() {
		if(this.pcsPckTypeEBean != null)
		{
			return this.pcsPckTypeEBean.getPackage_type_desc();
		}
		return packageTypeDesc;
	}
	public void setPackageTypeDesc(String packageTypeDesc) {
		this.packageTypeDesc = packageTypeDesc;
		
	}
	public String getPcsPackageTypeDesc() {
		if(this.pcsPckTypeEBean != null)
		{
			return this.pcsPckTypeEBean.getPcs_package_type_code();
		}
		return pcsPackageTypeDesc;
	}
	public void setPcsPackageTypeDesc(String pcsPackageTypeDesc) {
		this.pcsPackageTypeDesc = pcsPackageTypeDesc;
	}
	public String getContISOCodeDesc() {
		if(this.contISOCodeEBean != null)
		{
			return this.contISOCodeEBean.getCtr_desc();
		}
		return contISOCodeDesc;
	}
	public void setContISOCodeDesc(String contISOCodeDesc) {
		this.contISOCodeDesc = contISOCodeDesc;
	}
	
	public String getPcsCtrIsoCdDesc() {
		if(this.contISOCodeEBean != null)
		{
			return this.contISOCodeEBean.getPcs_ctr_iso_cd();
		}
		return pcsCtrIsoCdDesc;
	}
	public void setPcsCtrIsoCdDesc(String pcsCtrIsoCdDesc) {
		this.pcsCtrIsoCdDesc = pcsCtrIsoCdDesc;
	}
	public String getPortLoadingDesc() {
		if(this.portEBean != null)
		{
			return this.portEBean.getPort_nm();
		}
		return portLoadingDesc;
	}
	public void setPortLoadingDesc(String portLoadingDesc) {
		this.portLoadingDesc = portLoadingDesc;
	}
	public String getPcsPortDesc() {
		if(this.portEBean != null)
		{
			return this.portEBean.getPcs_port_cd();
		}
		return pcsPortDesc;
	}
	public void setPcsPortDesc(String pcsPortDesc) {
		this.pcsPortDesc = pcsPortDesc;
	}
	public String getPortDischargeDesc() {
		if(this.portDischargeEBean != null)
		{
			return this.portDischargeEBean.getPort_nm();
		}
		return portDischargeDesc;
	}
	public void setPortDischargeDesc(String portDischargeDesc) {
		this.portDischargeDesc = portDischargeDesc;
	}
	public String getPcsPortDesc2() {
		if(this.portDischargeEBean != null)
		{
			return this.portDischargeEBean.getPcs_port_cd();
		}
		return pcsPortDesc2;
	}
	public void setPcsPortDesc2(String pcsPortDesc2) {
		this.pcsPortDesc2 = pcsPortDesc2;
	}
	public String getAgNameDesc() {
		if(this.agRegEBean != null)
		{
			return this.agRegEBean.getAgent_nm();
		}
		return agNameDesc;
	}
	public void setAgNameDesc(String agNameDesc) {
		this.agNameDesc = agNameDesc;
	}
	public String getPcsPartyCodeDesc() {
		if(this.agRegEBean != null)
		{
			return this.agRegEBean.getPcs_party_cd();
		}
		return pcsPartyCodeDesc;
	}
	public void setPcsPartyCodeDesc(String pcsPartyCodeDesc) {
		this.pcsPartyCodeDesc = pcsPartyCodeDesc;
	}
	public String getAgNmDesc() {
		if(this.agRegistrationEBean != null)
		{
			return this.agRegistrationEBean.getAgent_nm();
		}
		return agNmDesc;
	}
	public void setAgNmDesc(String agNmDesc) {
		this.agNmDesc = agNmDesc;
	}
	public String getPcsPartyCodeDesc2() {
		if(this.agRegistrationEBean != null)
		{
			return this.agRegistrationEBean.getPcs_party_cd();
		}
		return pcsPartyCodeDesc2;
	}
	public void setPcsPartyCodeDesc2(String pcsPartyCodeDesc2) {
		this.pcsPartyCodeDesc2 = pcsPartyCodeDesc2;
	}
}
