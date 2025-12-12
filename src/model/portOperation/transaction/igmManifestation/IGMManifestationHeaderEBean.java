package model.portOperation.transaction.igmManifestation;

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
	import javax.persistence.Table;
	import javax.persistence.Temporal;
	import javax.persistence.TemporalType;
	import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
	import model.portOperation.master.posCargoType.POScargoTypeEBean;
	import model.student.SubjectPK;
	import model.util.IAuditEBean;
	import model.util.ModelUtil;
	import model.vessel.master.port.PortEBean;
	import model.vessel.master.uom.UOMEBean;
import model.vessel.master.uomclass.UOMClassEBean;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.vessel.master.vesselType.VesselTypeEBean;

	@Entity
	@IdClass(IGMManifestationHeaderPK.class)
	@Table(name="PO_TH_CHPOI03_IGM_SUB_PCS")
	public class IGMManifestationHeaderEBean implements IAuditEBean,Serializable{
		private static final long serialVersionUID = 1L;
		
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
		
		
		private String imo_code_of_vessel;
		private String vessel_code;
		private String voyage_no;
		private String shipping_line_code;
		
		private String shipping_agent_code;
		@Transient private String shipping_agent_desc;
		@Transient private String pcs_shipping_agent_desc;
		//For Shipping Agent (starts)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "shipping_agent_code", insertable = false, updatable = false)
		private AgentRegistrationEBean shippingAgentEBean;
		//For Shipping Agent (ends)
		
		private String master_name;
		
		private String port_of_arrival;
		@Transient private String port_of_arrival_desc;
		@Transient private String pcs_port_of_arrival_desc;
		//For Port Of Arrival (starts)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "port_of_arrival", insertable = false, updatable = false)
		private PortEBean portOfArrivalBean;
		//For Port Of Arrival (ends)
		
	/*	@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "port_of_arrival", insertable = false, updatable = false)
		@Transient private PortEBean portEBean;*/
		
		private String last_port_called;
		@Transient private String last_port_called_desc;
		@Transient private String pcs_last_port_called_desc;
		//For Last Port Called (starts)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "last_port_called", insertable = false, updatable = false)
		private PortEBean lastPortCalledBean;
		//For Last Port Called (ends)
		
		private String port_called_prior_lpc;
		@Transient private String port_called_prior_lpc_desc;
		@Transient private String pcs_port_called_prior_lpc_desc;
		//For Port called prior to Last port (starts)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "last_port_called", insertable = false, updatable = false)
		private PortEBean pcplastPortCalledBean;
		//For Port called prior to Last port (ends)
		
		private String port_called_prior_loflpc;
		@Transient private String port_called_prior_loflpc_desc;
		@Transient private String pcs_port_called_prior_loflpc_desc;
		//For Port called prior to Last port (starts)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "port_called_prior_loflpc", insertable = false, updatable = false)
		private PortEBean pcpllpcBean;
		//For Port called prior to Last port (ends)
		
		private String vessel_type;
		@Transient private String vessel_type_desc;
		@Transient private String pcs_vsl_type_cd;
		//For Port called prior to Last port (starts)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "vessel_type", insertable = false, updatable = false)
		private VesselTypeEBean vesselTypeEBean;
		//For Port called prior to Last port (ends)
		
		private String total_no_of_lines;
		private String brief_cargo_description;
		
		@Temporal(TemporalType.TIMESTAMP)
		private Date eta;
		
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
		
		//Fields on show start
		@Transient private String line_no;
		@Transient private String marks_of_numbers;
		@Transient private String goods_description;
		
		private String vcn;
		@Transient private String vesselName;
		
		//Fields on show end
		
		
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
	    private List<IGMManifestationCargoDetailEBean> cargo;
		
		//Container Detail
		@OneToMany(mappedBy="igmManifestHeader",cascade=CascadeType.ALL)
	    private List<IGMManifestationContainerDetailEBean> container;
		
		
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
		public String getShipping_agent_desc() {
			if (this.shippingAgentEBean != null)
			{
				return this.shippingAgentEBean.getAgent_nm();
			}
			return shipping_agent_desc;
		}
		public void setShipping_agent_desc(String shipping_agent_desc) {
			this.shipping_agent_desc = shipping_agent_desc;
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
		public String getPort_of_arrival_desc() {
			if (this.portOfArrivalBean != null)
			{
				return this.portOfArrivalBean.getPort_nm();
			}
			return port_of_arrival_desc;
		}
		public void setPort_of_arrival_desc(String port_of_arrival_desc) {
			this.port_of_arrival_desc = port_of_arrival_desc;
		}
		public String getLast_port_called() {
			return last_port_called;
		}
		public void setLast_port_called(String last_port_called) {
			this.last_port_called = last_port_called;
		}
		public String getLast_port_called_desc() {
			if (this.lastPortCalledBean != null)
			{
				return this.lastPortCalledBean.getPort_nm();
			}
			return last_port_called_desc;
		}
		public void setLast_port_called_desc(String last_port_called_desc) {
			this.last_port_called_desc = last_port_called_desc;
		}
		public String getPort_called_prior_lpc() {
			return port_called_prior_lpc;
		}
		public void setPort_called_prior_lpc(String port_called_prior_lpc) {
			this.port_called_prior_lpc = port_called_prior_lpc;
		}
		public String getPort_called_prior_lpc_desc() {
			if (this.pcplastPortCalledBean != null)
			{
				return this.pcplastPortCalledBean.getPort_nm();
			}
			return port_called_prior_lpc_desc;
		}
		public void setPort_called_prior_lpc_desc(String port_called_prior_lpc_desc) {
			this.port_called_prior_lpc_desc = port_called_prior_lpc_desc;
		}
		public String getPort_called_prior_loflpc() {
			return port_called_prior_loflpc;
		}
		public void setPort_called_prior_loflpc(String port_called_prior_loflpc) {
			this.port_called_prior_loflpc = port_called_prior_loflpc;
		}
		public String getPort_called_prior_loflpc_desc() {
			if (this.pcpllpcBean != null)
			{
				return this.pcpllpcBean.getPort_nm();
			}
			return port_called_prior_loflpc_desc;
		}
		public void setPort_called_prior_loflpc_desc(
				String port_called_prior_loflpc_desc) {
			this.port_called_prior_loflpc_desc = port_called_prior_loflpc_desc;
		}
		public String getVessel_type() {
			return vessel_type;
		}
		public void setVessel_type(String vessel_type) {
			this.vessel_type = vessel_type;
		}
		public String getVessel_type_desc() {
			return vessel_type_desc;
		}
		public void setVessel_type_desc(String vessel_type_desc) {
			this.vessel_type_desc = vessel_type_desc;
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
	
		
		public List<IGMManifestationCargoDetailEBean> getCargo() {
			return cargo;
		}
		public void setCargo(List<IGMManifestationCargoDetailEBean> cargo) {
			this.cargo = cargo;
		}
		public List<IGMManifestationContainerDetailEBean> getContainer() {
			return container;
		}
		public void setContainer(List<IGMManifestationContainerDetailEBean> container) {
			this.container = container;
		}
		public String getIgm_date_s() {
			return ModelUtil.dateTimeToString(this.igm_date);
		}

		public void setIgm_date_s(String igm_date_s) {
			this.igm_date=ModelUtil.stringToDateTime(igm_date_s);
		}
		
		public String getEta_s() {
			return ModelUtil.dateTimeToString(this.eta);
		}

		public void setEta_s(String eta_s) {
			this.eta=ModelUtil.stringToDateTime(eta_s);
		}
		

		public String getEntry_inward_s() {
			return ModelUtil.dateTimeToString(this.entry_inward);
		}

		public void setEntry_inward_s(String entry_inward_s) {
			this.entry_inward=ModelUtil.stringToDateTime(entry_inward_s);
		}
		
		public String getLine_no() {
			return line_no;
		}
		public void setLine_no(String line_no) {
			this.line_no = line_no;
		}
		public String getMarks_of_numbers() {
			return marks_of_numbers;
		}
		public void setMarks_of_numbers(String marks_of_numbers) {
			this.marks_of_numbers = marks_of_numbers;
		}
		public String getGoods_description() {
			return goods_description;
		}
		public void setGoods_description(String goods_description) {
			this.goods_description = goods_description;
		}
		public String getPcs_shipping_agent_desc() {
			if (this.shippingAgentEBean != null)
			{
				return this.shippingAgentEBean.getPcs_party_cd();
			}
			return pcs_shipping_agent_desc;
		}
		public void setPcs_shipping_agent_desc(String pcs_shipping_agent_desc) {
			this.pcs_shipping_agent_desc = pcs_shipping_agent_desc;
		}
		public AgentRegistrationEBean getShippingAgentEBean() {
			return shippingAgentEBean;
		}
		public void setShippingAgentEBean(AgentRegistrationEBean shippingAgentEBean) {
			this.shippingAgentEBean = shippingAgentEBean;
		}
		public String getPcs_port_of_arrival_desc() {
			if (this.portOfArrivalBean != null)
			{
				return this.portOfArrivalBean.getPcs_port_cd();
			}
			return pcs_port_of_arrival_desc;
		}
		public void setPcs_port_of_arrival_desc(String pcs_port_of_arrival_desc) {
			this.pcs_port_of_arrival_desc = pcs_port_of_arrival_desc;
		}
		public PortEBean getPortOfArrivalBean() {
			return portOfArrivalBean;
		}
		public void setPortOfArrivalBean(PortEBean portOfArrivalBean) {
			this.portOfArrivalBean = portOfArrivalBean;
		}
		public String getPcs_last_port_called_desc() {
			if (this.lastPortCalledBean != null)
			{
				return this.lastPortCalledBean.getPcs_port_cd();
			}
			return pcs_last_port_called_desc;
		}
		public void setPcs_last_port_called_desc(String pcs_last_port_called_desc) {
			this.pcs_last_port_called_desc = pcs_last_port_called_desc;
		}
		public PortEBean getLastPortCalledBean() {
			return lastPortCalledBean;
		}
		public void setLastPortCalledBean(PortEBean lastPortCalledBean) {
			this.lastPortCalledBean = lastPortCalledBean;
		}
		public String getPcs_port_called_prior_lpc_desc() {
			if (this.pcplastPortCalledBean != null)
			{
				return this.pcplastPortCalledBean.getPcs_port_cd();
			}
			return pcs_port_called_prior_lpc_desc;
		}
		public void setPcs_port_called_prior_lpc_desc(
				String pcs_port_called_prior_lpc_desc) {
			this.pcs_port_called_prior_lpc_desc = pcs_port_called_prior_lpc_desc;
		}
		public PortEBean getPcplastPortCalledBean() {
			return pcplastPortCalledBean;
		}
		public void setPcplastPortCalledBean(PortEBean pcplastPortCalledBean) {
			this.pcplastPortCalledBean = pcplastPortCalledBean;
		}
		public String getPcs_port_called_prior_loflpc_desc() {
			if (this.pcpllpcBean != null)
			{
				return this.pcpllpcBean.getPcs_port_cd();
			}
			return pcs_port_called_prior_loflpc_desc;
		}
		public void setPcs_port_called_prior_loflpc_desc(
				String pcs_port_called_prior_loflpc_desc) {
			this.pcs_port_called_prior_loflpc_desc = pcs_port_called_prior_loflpc_desc;
		}
		public PortEBean getPcpllpcBean() {
			return pcpllpcBean;
		}
		public void setPcpllpcBean(PortEBean pcpllpcBean) {
			this.pcpllpcBean = pcpllpcBean;
		}
		public String getPcs_vsl_type_cd() {
			if (this.vesselTypeEBean != null)
			{
				return this.vesselTypeEBean.getPcs_vsl_type_cd();
			}
			return pcs_vsl_type_cd;
		}
		public void setPcs_vsl_type_cd(String pcs_vsl_type_cd) {
			this.pcs_vsl_type_cd = pcs_vsl_type_cd;
		}
		public VesselTypeEBean getVesselTypeEBean() {
			return vesselTypeEBean;
		}
		public void setVesselTypeEBean(VesselTypeEBean vesselTypeEBean) {
			this.vesselTypeEBean = vesselTypeEBean;
		}

		public String getVcn() {
			return vcn;
		}
		public void setVcn(String vcn) {
			this.vcn = vcn;
		}
		
		public String getVesselName() {
			return vesselName;
		}
		public void setVesselName(String vesselName) {
			this.vesselName = vesselName;
		}
		
		
}
