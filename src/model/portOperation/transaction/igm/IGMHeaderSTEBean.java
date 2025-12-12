package model.portOperation.transaction.igm;

import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;

import javax.persistence.Id;
import javax.persistence.IdClass;

import javax.persistence.OneToMany;

import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;
import model.vessel.master.vesselType.VesselTypeEBean;
@Entity
@IdClass(IGMHeaderPK.class)
@Table(name="PO_TH_CHPOI03_IGM_SUB_PCS_ST")
public class IGMHeaderSTEBean implements IAuditEBean,Serializable {
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");


	@Id private String chpoi03_document_number;
	@Id private String chpoi03_amendment_number;
	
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
	private String chpoi03_common_ref_number;
	private String message_type;
	
	private String custom_house_code;
	private String igm_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	
	private String imo_code_of_vessel;
	private String vessel_code;
	private String voyage_no;
	private String shipping_line_code;
	
	private String shipping_agent_code;
	private String master_name;
	private String port_of_arrival;
	private String last_port_called;
	private String port_called_prior_lpc;
	private String port_called_prior_loflpc;
	private String vessel_type;
	
	private String total_no_of_lines;
	private String brief_cargo_description;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date eta;
	@Transient private String eta_s;
	
	private String light_house_dues;
	
	private String same_bottom_cargo;
	@Transient private String sameBottomCargoDesc;
	
	private String ship_stores_declaration;
	@Transient private String shipStoresDeclartionDesc;
	
	private String crew_list_declaration;
	@Transient private String crewListDesc;
	
	private String passenger_list;
	@Transient private String passengerListDesc;
	
	private String crew_effect_declaration;
	@Transient private String crewEffectDeclarationDesc;
	
	private String maritime_declaration;
	@Transient private String maritimeDeclarationDesc;
	
	private String terminal_operator_code;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date entry_inward;
	@Transient private String entry_inward_s;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	
	private String status_flag;
	@Transient private String statusFlagDesc;
	
	private String igm_closure;
	private String igm_activity;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	public String getSameBottomCargoDesc() {
		if(this.same_bottom_cargo != null)
		{
			if(this.same_bottom_cargo.equals("N"))
				return "No";
			else 
				if(this.same_bottom_cargo.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return sameBottomCargoDesc;
	}
	public void setSameBottomCargoDesc(String sameBottomCargoDesc) {
		this.sameBottomCargoDesc = sameBottomCargoDesc;
	}
	
	public String getShipStoresDeclartionDesc() {
		if(this.ship_stores_declaration != null)
		{
			if(this.ship_stores_declaration.equals("N"))
				return "No";
			else 
				if(this.ship_stores_declaration.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return shipStoresDeclartionDesc;
	}
	public void setShipStoresDeclartionDesc(String shipStoresDeclartionDesc) {
		this.shipStoresDeclartionDesc = shipStoresDeclartionDesc;
	}
	
	public String getCrewListDesc() {
		if(this.crew_list_declaration != null)
		{
			if(this.crew_list_declaration.equals("N"))
				return "No";
			else 
				if(this.crew_list_declaration.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return crewListDesc;
	}
	public void setCrewListDesc(String crewListDesc) {
		this.crewListDesc = crewListDesc;
	}
	
	public String getPassengerListDesc() {
		if(this.passenger_list != null)
		{
			if(this.passenger_list.equals("N"))
				return "No";
			else 
				if(this.passenger_list.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return passengerListDesc;
	}
	public void setPassengerListDesc(String passengerListDesc) {
		this.passengerListDesc = passengerListDesc;
	}
	public String getCrewEffectDeclarationDesc() {
		if(this.crew_effect_declaration != null)
		{
			if(this.crew_effect_declaration.equals("N"))
				return "No";
			else 
				if(this.crew_effect_declaration.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return crewEffectDeclarationDesc;
	}
	public void setCrewEffectDeclarationDesc(String crewEffectDeclarationDesc) {
		this.crewEffectDeclarationDesc = crewEffectDeclarationDesc;
	}
	public String getMaritimeDeclarationDesc() {
		if(this.maritime_declaration != null)
		{
			if(this.maritime_declaration.equals("N"))
				return "No";
			else 
				if(this.maritime_declaration.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return maritimeDeclarationDesc;
	}
	public void setMaritimeDeclarationDesc(String maritimeDeclarationDesc) {
		this.maritimeDeclarationDesc = maritimeDeclarationDesc;
	}
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			else 
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	
	//Cargo Detail
	@OneToMany(mappedBy="igmManifestHeader",cascade=CascadeType.ALL)
    private List<IGMCargoDetailSTEBean> cargo;
	
	//Container Detail
	@OneToMany(mappedBy="igmManifestHeader",cascade=CascadeType.ALL)
    private List<IGMContainerDetailSTEBean> container;
	
	
	//Getter and Setter Methods
	
	
	
	public String getChpoi03_document_number() {
		return chpoi03_document_number;
	}
	public void setChpoi03_document_number(String chpoi03_document_number) {
		this.chpoi03_document_number = chpoi03_document_number;
	}
	public String getChpoi03_amendment_number() {
		return chpoi03_amendment_number;
	}
	public void setChpoi03_amendment_number(String chpoi03_amendment_number) {
		this.chpoi03_amendment_number = chpoi03_amendment_number;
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
	public String getChpoi03_common_ref_number() {
		return chpoi03_common_ref_number;
	}
	public void setChpoi03_common_ref_number(String chpoi03_common_ref_number) {
		this.chpoi03_common_ref_number = chpoi03_common_ref_number;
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
	public String getImo_code_of_vessel() {
		return imo_code_of_vessel;
	}
	public void setImo_code_of_vessel(String imo_code_of_vessel) {
		this.imo_code_of_vessel = imo_code_of_vessel;
	}
	public String getVessel_code() {
		return vessel_code;
	}
	public void setVessel_code(String vessel_code) {
		this.vessel_code = vessel_code;
	}
	public String getVoyage_no() {
		return voyage_no;
	}
	public void setVoyage_no(String voyage_no) {
		this.voyage_no = voyage_no;
	}
	public String getShipping_line_code() {
		return shipping_line_code;
	}
	public void setShipping_line_code(String shipping_line_code) {
		this.shipping_line_code = shipping_line_code;
	}
	public String getShipping_agent_code() {
		return shipping_agent_code;
	}
	public void setShipping_agent_code(String shipping_agent_code) {
		this.shipping_agent_code = shipping_agent_code;
	}

	public String getMaster_name() {
		return master_name;
	}
	public void setMaster_name(String master_name) {
		this.master_name = master_name;
	}
	public String getPort_of_arrival() {
		return port_of_arrival;
	}
	public void setPort_of_arrival(String port_of_arrival) {
		this.port_of_arrival = port_of_arrival;
	}
	public String getLast_port_called() {
		return last_port_called;
	}
	public void setLast_port_called(String last_port_called) {
		this.last_port_called = last_port_called;
	}
	public String getPort_called_prior_lpc() {
		return port_called_prior_lpc;
	}
	public void setPort_called_prior_lpc(String port_called_prior_lpc) {
		this.port_called_prior_lpc = port_called_prior_lpc;
	}
	public String getPort_called_prior_loflpc() {
		return port_called_prior_loflpc;
	}
	public void setPort_called_prior_loflpc(String port_called_prior_loflpc) {
		this.port_called_prior_loflpc = port_called_prior_loflpc;
	}
	public String getVessel_type() {
		return vessel_type;
	}
	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
	}
	public String getTotal_no_of_lines() {
		return total_no_of_lines;
	}
	public void setTotal_no_of_lines(String total_no_of_lines) {
		this.total_no_of_lines = total_no_of_lines;
	}
	public String getBrief_cargo_description() {
		return brief_cargo_description;
	}
	public void setBrief_cargo_description(String brief_cargo_description) {
		this.brief_cargo_description = brief_cargo_description;
	}
	public Date getEta() {
		return eta;
	}
	public void setEta(Date eta) {
		this.eta = eta;
	}
	public String getLight_house_dues() {
		return light_house_dues;
	}
	public void setLight_house_dues(String light_house_dues) {
		this.light_house_dues = light_house_dues;
	}
	public String getSame_bottom_cargo() {
		return same_bottom_cargo;
	}
	public void setSame_bottom_cargo(String same_bottom_cargo) {
		this.same_bottom_cargo = same_bottom_cargo;
	}
	public String getShip_stores_declaration() {
		return ship_stores_declaration;
	}
	public void setShip_stores_declaration(String ship_stores_declaration) {
		this.ship_stores_declaration = ship_stores_declaration;
	}
	public String getCrew_list_declaration() {
		return crew_list_declaration;
	}
	public void setCrew_list_declaration(String crew_list_declaration) {
		this.crew_list_declaration = crew_list_declaration;
	}
	public String getPassenger_list() {
		return passenger_list;
	}
	public void setPassenger_list(String passenger_list) {
		this.passenger_list = passenger_list;
	}
	public String getCrew_effect_declaration() {
		return crew_effect_declaration;
	}
	public void setCrew_effect_declaration(String crew_effect_declaration) {
		this.crew_effect_declaration = crew_effect_declaration;
	}
	public String getMaritime_declaration() {
		return maritime_declaration;
	}
	public void setMaritime_declaration(String maritime_declaration) {
		this.maritime_declaration = maritime_declaration;
	}
	public String getTerminal_operator_code() {
		return terminal_operator_code;
	}
	public void setTerminal_operator_code(String terminal_operator_code) {
		this.terminal_operator_code = terminal_operator_code;
	}
	
	public Date getEntry_inward() {
		return entry_inward;
	}
	public void setEntry_inward(Date entry_inward) {
		this.entry_inward = entry_inward;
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
	public Date getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getIgm_closure() {
		return igm_closure;
	}
	public void setIgm_closure(String igm_closure) {
		this.igm_closure = igm_closure;
	}
	public String getIgm_activity() {
		return igm_activity;
	}
	public void setIgm_activity(String igm_activity) {
		this.igm_activity = igm_activity;
	}
	
	public String getIgm_date_s() {
		igm_date_s=this.pcsDateFormatString(this.igm_date);
		return igm_date_s;
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=this.stringPcsDateFormat(igm_date_s);
	}
	
	public String getEta_s() {
		eta_s=this.pcsDateFormatString(this.eta);
		return eta_s;
	}

	public void setEta_s(String eta_s) {
		this.eta_s = eta_s;
		this.eta=this.stringPcsDateFormat(eta_s);
	}
	

	public String getEntry_inward_s() {
		entry_inward_s=this.pcsDateFormatString(this.entry_inward);
		return entry_inward_s;
	}

	public void setEntry_inward_s(String entry_inward_s) {
		this.entry_inward_s = entry_inward_s;
		this.entry_inward=this.stringPcsDateFormat(entry_inward_s);
	}
	
	public List<IGMCargoDetailSTEBean> getCargo() {
		return cargo;
	}
	public void setCargo(List<IGMCargoDetailSTEBean> cargo) {
		this.cargo = cargo;
	}
	public List<IGMContainerDetailSTEBean> getContainer() {
		return container;
	}
	public void setContainer(List<IGMContainerDetailSTEBean> container) {
		this.container = container;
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
	
	private String pcsDateFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateFormat.format(date);
		return s;
	}
	
	private Date stringPcsDateFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateFormat.parse(date_s);
		} catch (Exception e) {				//ParseException has been commented on 22.11.2012 by Prosenjit
		}
		return date;
	}
	
	//Getter and Setter Methods

}
