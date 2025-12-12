package model.portOperation.application.transshipmentPermitApplication;

import java.io.File;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.persistence.Table;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(TransshipmentPermitApplicationPK.class)
@Table(name = "PO_T_CHPOI13_PERMIT_PCS")
public class TransshipmentPermitApplicationEBean implements IAuditEBean,
		Serializable {

	private static final long serialVersionUID = 1L;


	/* Variable Declaration */
	@Id
	private String chpoi13_document_number; // Pk
	@Id
	private String chpoi13_amendment_number; // Pk
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/*Destination Code LOV starts*/
	//private String destination_code;
	@Transient
	private String pcs_port_cd;
	@Transient
	private String port_nm;

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "destination_code", insertable = false, updatable = false)
	
	private PortEBean portBean_dest;
	/*Destination Code LOV End*/
	
	

	@Transient
	private String statusFlagDesc;


	private String sender_qualifier;
	private String sender_id;
	private String receiver_id_qualifier;
	private String receiver_id;
	private String version_number;
	private String test_production_flag;
	private String message_id;
	private String control_number;
	private String sent_date;
	private String sent_time;
	private String chpoi13_common_ref_number;
	private String message_type;
	private String custom_house_code;
	private String smtp_no;
	
	private String destination_code;
	private String carrier_code;
	private String bond_no;
	private String line_no;
	private String sub_line_no;
	private String consignee_name;
	private String cargo_description;
	private String container_no;
	private String container_type;
	private String seal_no;
	private String no_of_packages;
	private String unit_of_packages;
	private String gross_qty_vol;
	private String unit_of_qty;
	private String terminal_op_code;
	private String pcs_client_time;
	private String msg_trailer_date;
	private String chpoi13_closure;
	private String chpoi13_activity;
	private String status_flag;
	private String igm_no;
	private String zone_id;
	
	@Temporal(TemporalType.DATE)
	private Date smtp_date;
	@Transient String smtp_date_s; 
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient String igm_date_s;

	@Transient
	private String pcs_uom_cd;
	@Transient
	private String uom_desc;
	// LOV for Unit of Quantity
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unit_of_qty", insertable = false, updatable = false)
	private UOMEBean uomEBean;

	@Transient
	private String pcs_uom_cd1;
	@Transient
	private String uom_desc1;

	// LOV for Unit Of Packages
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unit_of_packages", insertable = false, updatable = false)
	private UOMEBean uomEBean1;

	// LOV for Container Type

	@Transient
	private String pcs_ctr_iso_cd;
	@Transient
	private String ctr_desc;

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "container_type", insertable = false, updatable = false)
	private ContainerISOCodeEBean contEBean;

	
	// LOV for Terminal Operator Code
	@Transient
	private String pcs_party_cd;
	@Transient
	private String agent_nm;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "terminal_op_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentEBean;
	
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	
	/****************Date Field - String TypeCast start **************************/
	
	public String getIgm_date_s() {
		return ModelUtil.dateYYYYToString(this.igm_date);
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date=ModelUtil.stringToDateYYYY(igm_date_s);
	}	
	

	public String getSmtp_date_s() {
		return ModelUtil.dateYYYYToString(this.smtp_date);
	}

	public void setSmtp_date_s(String smtp_date_s) {
		this.smtp_date = ModelUtil.stringToDateYYYY(smtp_date_s);
	}

	/****************Date Field - String TypeCast end **************************/
	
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

	public String getChpoi13_document_number() {
		return chpoi13_document_number;
	}

	public void setChpoi13_document_number(String chpoi13_document_number) {
		this.chpoi13_document_number = chpoi13_document_number;
	}

	public String getChpoi13_amendment_number() {
		return chpoi13_amendment_number;
	}

	public void setChpoi13_amendment_number(String chpoi13_amendment_number) {
		this.chpoi13_amendment_number = chpoi13_amendment_number;
	}

	public String getSender_qualifier() {
		return sender_qualifier;
	}

	public void setSender_qualifier(String sender_qualifier) {
		this.sender_qualifier = sender_qualifier;
	}

	public String getSender_id() {
		return sender_id;
	}

	public void setSender_id(String sender_id) {
		this.sender_id = sender_id;
	}

	public String getReceiver_id_qualifier() {
		return receiver_id_qualifier;
	}

	public void setReceiver_id_qualifier(String receiver_id_qualifier) {
		this.receiver_id_qualifier = receiver_id_qualifier;
	}

	public String getReceiver_id() {
		return receiver_id;
	}

	public void setReceiver_id(String receiver_id) {
		this.receiver_id = receiver_id;
	}

	public String getVersion_number() {
		return version_number;
	}

	public void setVersion_number(String version_number) {
		this.version_number = version_number;
	}

	public String getTest_production_flag() {
		return test_production_flag;
	}

	public void setTest_production_flag(String test_production_flag) {
		this.test_production_flag = test_production_flag;
	}

	public String getMessage_id() {
		return message_id;
	}

	public void setMessage_id(String message_id) {
		this.message_id = message_id;
	}

	public String getControl_number() {
		return control_number;
	}

	public void setControl_number(String control_number) {
		this.control_number = control_number;
	}

	public String getSent_date() {
		return sent_date;
	}

	public void setSent_date(String sent_date) {
		this.sent_date = sent_date;
	}

	public String getSent_time() {
		return sent_time;
	}

	public void setSent_time(String sent_time) {
		this.sent_time = sent_time;
	}

	public String getChpoi13_common_ref_number() {
		return chpoi13_common_ref_number;
	}

	public void setChpoi13_common_ref_number(String chpoi13_common_ref_number) {
		this.chpoi13_common_ref_number = chpoi13_common_ref_number;
	}

	public String getMessage_type() {
		return message_type;
	}

	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}

	public String getCustom_house_code() {
		return custom_house_code;
	}

	public void setCustom_house_code(String custom_house_code) {
		this.custom_house_code = custom_house_code;
	}

	public String getSmtp_no() {
		return smtp_no;
	}

	public void setSmtp_no(String smtp_no) {
		this.smtp_no = smtp_no;
	}

	public Date getSmtp_date() {
		return smtp_date;
	}

	public void setSmtp_date(Date smtp_date) {
		this.smtp_date = smtp_date;
	}

	public String getDestination_code() {
		return destination_code;
	}

	public void setDestination_code(String destination_code) {
		this.destination_code = destination_code;
	}

	public String getCarrier_code() {
		return carrier_code;
	}

	public void setCarrier_code(String carrier_code) {
		this.carrier_code = carrier_code;
	}

	public String getBond_no() {
		return bond_no;
	}

	public void setBond_no(String bond_no) {
		this.bond_no = bond_no;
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

	public String getConsignee_name() {
		return consignee_name;
	}

	public void setConsignee_name(String consignee_name) {
		this.consignee_name = consignee_name;
	}

	public String getCargo_description() {
		return cargo_description;
	}

	public void setCargo_description(String cargo_description) {
		this.cargo_description = cargo_description;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getContainer_type() {
		return container_type;
	}

	public void setContainer_type(String container_type) {
		this.container_type = container_type;
	}

	public String getSeal_no() {
		return seal_no;
	}

	public void setSeal_no(String seal_no) {
		this.seal_no = seal_no;
	}

	public String getNo_of_packages() {
		return no_of_packages;
	}

	public void setNo_of_packages(String no_of_packages) {
		this.no_of_packages = no_of_packages;
	}

	public String getUnit_of_packages() {
		return unit_of_packages;
	}

	public void setUnit_of_packages(String unit_of_packages) {
		this.unit_of_packages = unit_of_packages;
	}

	public String getGross_qty_vol() {
		return gross_qty_vol;
	}

	public void setGross_qty_vol(String gross_qty_vol) {
		this.gross_qty_vol = gross_qty_vol;
	}

	public String getUnit_of_qty() {
		return unit_of_qty;
	}

	public void setUnit_of_qty(String unit_of_qty) {
		this.unit_of_qty = unit_of_qty;
	}

	public String getTerminal_op_code() {
		return terminal_op_code;
	}

	public void setTerminal_op_code(String terminal_op_code) {
		this.terminal_op_code = terminal_op_code;
	}

	public String getPcs_client_time() {
		return pcs_client_time;
	}

	public void setPcs_client_time(String pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}

	public String getMsg_trailer_date() {
		return msg_trailer_date;
	}

	public void setMsg_trailer_date(String msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}

	public String getChpoi13_closure() {
		return chpoi13_closure;
	}

	public void setChpoi13_closure(String chpoi13_closure) {
		this.chpoi13_closure = chpoi13_closure;
	}

	public String getChpoi13_activity() {
		return chpoi13_activity;
	}

	public void setChpoi13_activity(String chpoi13_activity) {
		this.chpoi13_activity = chpoi13_activity;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public String getIgm_no() {
		return igm_no;
	}

	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}

	public Date getIgm_date() {
		return igm_date;
	}

	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}


	// StatusFlagDesc Getter Setters

	public String getStatusFlagDesc() {
		if (this.status_flag != null) {
			if (this.status_flag.equals("D")) {

				return "Draft";
			} else if (this.status_flag.equals("S")) {

				return "Submit";
			} else
				return "...";
		}

		return statusFlagDesc;
	}

	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;

	}
	

	public String getPcs_uom_cd() {
		if(this.uomEBean!=null){
			return this.uomEBean.getPcs_uom_cd();
		}
		return pcs_uom_cd;
	}

	public void setPcs_uom_cd(String pcs_uom_cd) {
		this.pcs_uom_cd = pcs_uom_cd;
	}

	public String getUom_desc() {
		if(this.uomEBean!=null){
			return this.uomEBean.getUom_desc();
		}
		return uom_desc;
		
	}

	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}

	public UOMEBean getUomEBean() {
		return uomEBean;
	}

	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}

	
	public String getPcs_uom_cd1() {
		if(this.uomEBean1!=null){
			return this.uomEBean1.getPcs_uom_cd();
		}
		return pcs_uom_cd1;
	}

	public void setPcs_uom_cd1(String pcs_uom_cd1) {
		this.pcs_uom_cd1 = pcs_uom_cd1;
	}

	public String getUom_desc1() {
		if(this.uomEBean1!=null){
			return this.uomEBean1.getUom_desc();
		}
		return uom_desc1;
	}

	public void setUom_desc1(String uom_desc1) {
		this.uom_desc1 = uom_desc1;
	}

	public UOMEBean getUomEBean1() {
		return uomEBean1;
	}

	public void setUomEBean1(UOMEBean uomEBean1) {
		this.uomEBean1 = uomEBean1;
	}

	public ContainerISOCodeEBean getContEBean() {
		return contEBean;
	}

	public void setContEBean(ContainerISOCodeEBean contEBean) {
		this.contEBean = contEBean;
	}

	public AgentRegistrationEBean getAgentEBean() {
		return agentEBean;
	}

	public void setAgentEBean(AgentRegistrationEBean agentEBean) {
		this.agentEBean = agentEBean;
	}

	public String getPcs_ctr_iso_cd() {
		if(this.contEBean!=null){
			return this.contEBean.getPcs_ctr_iso_cd();
		}
		return pcs_ctr_iso_cd;
	}

	public void setPcs_ctr_iso_cd(String pcs_ctr_iso_cd) {
		this.pcs_ctr_iso_cd = pcs_ctr_iso_cd;
	}

	public String getCtr_desc() {
		if(this.contEBean!=null){
			return this.contEBean.getCtr_desc();
		}
		return ctr_desc;
	}

	public void setCtr_desc(String ctr_desc) {
		this.ctr_desc = ctr_desc;
	}

	public String getPcs_party_cd() {
		if(this.agentEBean!=null){
			return this.agentEBean.getPcs_party_cd();
		}
		return pcs_party_cd;
	}

	public void setPcs_party_cd(String pcs_party_cd) {
		this.pcs_party_cd = pcs_party_cd;
	}

	public String getAgent_nm() {
		if(this.agentEBean!=null){
			return this.agentEBean.getAgent_nm();
		}
		return agent_nm;
	}

	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}

	public String getXmlPath_msg() {
		return xmlPath_msg;
	}

	public void setXmlPath_msg(String xmlPath_msg) {
		this.xmlPath_msg = xmlPath_msg;
	}

	public File getXmlPath() {
		return xmlPath;
	}

	public void setXmlPath(File xmlPath) {
		this.xmlPath = xmlPath;
	}

	public String getXmlPathContentType() {
		return xmlPathContentType;
	}

	public void setXmlPathContentType(String xmlPathContentType) {
		this.xmlPathContentType = xmlPathContentType;
	}

	public String getXmlPathFileName() {
		return xmlPathFileName;
	}

	public void setXmlPathFileName(String xmlPathFileName) {
		this.xmlPathFileName = xmlPathFileName;
	}

	public String getXmlPath_file() {
		return xmlPath_file;
	}

	public void setXmlPath_file(String xmlPath_file) {
		this.xmlPath_file = xmlPath_file;
	}

	public PortEBean getPortBean_dest() {
		return portBean_dest;
	}

	public String getPcs_port_cd() {
		if(this.portBean_dest!=null){
			return this.portBean_dest.getPcs_port_cd();
		}		
		return pcs_port_cd;
	}

	public void setPcs_port_cd(String pcs_port_cd) {
		this.pcs_port_cd = pcs_port_cd;
	}

	public String getPort_nm() {
		if(this.portBean_dest!=null){
			return this.portBean_dest.getPort_nm();
		}		
		return port_nm;
	}

	public void setPort_nm(String port_nm) {
		this.port_nm = port_nm;
	}

	public void setPortBean_dest(PortEBean portBean_dest) {
		this.portBean_dest = portBean_dest;
	}
	
	

}
