package model.portOperation.agent.application.importExportApplication;

import java.io.Serializable;
import java.util.ArrayList;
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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.exemption.ExemptionEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.view.PortVesselInfoViewEBean;

@Entity
@IdClass(ImportExportApplicationHeaderPK.class)
@Table(name="PO_TH_IA_EA")
public class ImportExportApplicationHeaderEBean implements IAuditEBean, Serializable 
{
	private static final long serialVersionUID = 1L;
	
	@Id private String ia_ea_no; 
	@Id private String ia_ea_amend_srl_no; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date application_date; 
	@Transient private String application_date_s; 
	private String vcn; 
	
	private String party_cd; 
	@Transient private String party_name; 
	@Transient private String pcs_party_cd; 
	
	private String manifest_cargo_type; 
	@Transient private String manifest_cargo_type_desc;
	
	private String status_flag; 
	@Transient private String status_flag_desc;
	
	private String zone_id; 
	private String exempted; 
	
	private String exem_reason_cd;
	@Transient private String exem_reason_name; 
	
	private String vessel_no; 
	
	private String igm_sb_no; 
	private Date igm_sb_date; 
	@Transient private String igm_sb_date_s; 
	
	private String purpose; 
	
	private String ia_ea_activity; 
	private String ia_ea_closure; 
	private String vessel_in_distress; 
	
	private String approved_reject_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approved_reject_on; 
	@Transient private String approved_reject_on_s; 
	
	private String approved_reject_remarks; 
	
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String consignee;
	@Transient private String cargo_handling_agent_name;
	@Transient private String edi_enabled;
	
	private String ship_store_flag;
	
	@Transient private String vessel_name;
	
	// Fields Added for Change of Vessel : Start
	
	private String old_vcn;
	private String old_vessel_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date vcn_change_date;
	@Transient private String vcn_change_date_s;
	
	// Fields Added for Change of Vessel : End	
	

	
//	private String igm_no; 
//	private Date igm_date; 
//	@Transient private String igm_date_s; 
//	private String sb_no; 
//	private Date sb_date;
//	@Transient private String sb_date_s; 
//	private String manual_voyage_cd; 
//	private String agent_reg_no; 
//	private String agent_company_name; 
//	private String captain_name; 
//	private String nationality_of_captain; 
//	private String max_route_srl_no; 
//	private String boe_no; 
//	@Temporal(TemporalType.TIMESTAMP)
//	private Date boe_date; 
//	@Transient private String boe_date_s; 
//	private String port_id; 
//	private String voyage_cd; 
//	private String mode_of_creation; 
//	private String del_flag; 
	

	
	// Conventional Detail
	@OneToMany(mappedBy="importExportApplicationHeader",cascade=CascadeType.ALL)
    private List<ImportExportApplicationConventionalDetailEBean> conventional;
	
	// Container Detail
	@OneToMany(mappedBy="importExportApplicationHeader",cascade=CascadeType.ALL)
    private List<ImportExportApplicationContainerDetailEBean> container;

	// Ayan Start
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	private VesselNoEBean vslNoEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false)
	private PortVesselInfoViewEBean vesselInfoBean;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "exem_reason_cd", insertable = false, updatable = false)
	private ExemptionEBean exemption;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "consignee", insertable = false, updatable = false)
	private AgentRegistrationEBean cargoAgent;
	
	// Ayan End
	
	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getIa_ea_amend_srl_no() {
		return ia_ea_amend_srl_no;
	}

	public void setIa_ea_amend_srl_no(String ia_ea_amend_srl_no) {
		this.ia_ea_amend_srl_no = ia_ea_amend_srl_no;
	}

	public Date getApplication_date() {
		return application_date;
	}

	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}

//	public String getManual_voyage_cd() {
//		return manual_voyage_cd;
//	}
//
//	public void setManual_voyage_cd(String manual_voyage_cd) {
//		this.manual_voyage_cd = manual_voyage_cd;
//	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

//	public String getAgent_reg_no() {
//		return agent_reg_no;
//	}
//
//	public void setAgent_reg_no(String agent_reg_no) {
//		this.agent_reg_no = agent_reg_no;
//	}
//
//	public String getAgent_company_name() {
//		return agent_company_name;
//	}
//
//	public void setAgent_company_name(String agent_company_name) {
//		this.agent_company_name = agent_company_name;
//	}

	public String getManifest_cargo_type() {
		return manifest_cargo_type;
	}

	public void setManifest_cargo_type(String manifest_cargo_type) {
		this.manifest_cargo_type = manifest_cargo_type;
	}

//	public String getCaptain_name() {
//		return captain_name;
//	}
//
//	public void setCaptain_name(String captain_name) {
//		this.captain_name = captain_name;
//	}
//
//	public String getNationality_of_captain() {
//		return nationality_of_captain;
//	}
//
//	public void setNationality_of_captain(String nationality_of_captain) {
//		this.nationality_of_captain = nationality_of_captain;
//	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

//	public String getMax_route_srl_no() {
//		return max_route_srl_no;
//	}
//
//	public void setMax_route_srl_no(String max_route_srl_no) {
//		this.max_route_srl_no = max_route_srl_no;
//	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getExempted() {
		return exempted;
	}

	public void setExempted(String exempted) {
		this.exempted = exempted;
	}

//	public String getBoe_no() {
//		return boe_no;
//	}
//
//	public void setBoe_no(String boe_no) {
//		this.boe_no = boe_no;
//	}
//
//	public Date getBoe_date() {
//		return boe_date;
//	}
//
//	public void setBoe_date(Date boe_date) {
//		this.boe_date = boe_date;
//	}

	public String getExem_reason_cd() {
		return exem_reason_cd;
	}

	public void setExem_reason_cd(String exem_reason_cd) {
		this.exem_reason_cd = exem_reason_cd;
	}

//	public String getPort_id() {
//		return port_id;
//	}
//
//	public void setPort_id(String port_id) {
//		this.port_id = port_id;
//	}
//
//	public String getVoyage_cd() {
//		return voyage_cd;
//	}
//
//	public void setVoyage_cd(String voyage_cd) {
//		this.voyage_cd = voyage_cd;
//	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getIgm_sb_no() {
		return igm_sb_no;
	}

	public void setIgm_sb_no(String igm_sb_no) {
		this.igm_sb_no = igm_sb_no;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

//	public String getMode_of_creation() {
//		return mode_of_creation;
//	}
//
//	public void setMode_of_creation(String mode_of_creation) {
//		this.mode_of_creation = mode_of_creation;
//	}

	public String getApproved_reject_by() {
		return approved_reject_by;
	}

	public void setApproved_reject_by(String approved_reject_by) {
		this.approved_reject_by = approved_reject_by;
	}

	public Date getApproved_reject_on() {
		return approved_reject_on;
	}

	public void setApproved_reject_on(Date approved_reject_on) {
		this.approved_reject_on = approved_reject_on;
	}

	public String getApproved_reject_remarks() {
		return approved_reject_remarks;
	}

	public void setApproved_reject_remarks(String approved_reject_remarks) {
		this.approved_reject_remarks = approved_reject_remarks;
	}

//	public String getDel_flag() {
//		return del_flag;
//	}
//
//	public void setDel_flag(String del_flag) {
//		this.del_flag = del_flag;
//	}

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

	public List<ImportExportApplicationConventionalDetailEBean> getConventional() {
		return conventional;
	}

	public void setConventional(
			List<ImportExportApplicationConventionalDetailEBean> conventional) {
		this.conventional = conventional;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setConventionalDetails(ImportExportApplicationConventionalDetailEBean conv) {
		conventional=new ArrayList();
		this.conventional.add(conv);
	}

	public List<ImportExportApplicationContainerDetailEBean> getContainer() {
		return container;
	}

	public void setContainer(
			List<ImportExportApplicationContainerDetailEBean> container) {
		this.container = container;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setContainerDetails(ImportExportApplicationContainerDetailEBean cont) {
		container=new ArrayList();
		this.container.add(cont);
	}

	public String getApplication_date_s() {
		application_date_s=ModelUtil.dateTimeYYYYToString(this.application_date);
		return application_date_s;
	}

	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date=ModelUtil.stringToDateTimeYYYY(application_date_s);
	}

	
//	public String getBoe_date_s() {
//		boe_date_s=ModelUtil.dateTimeYYYYToString(this.boe_date);
//		return boe_date_s;
//	}
//
//	public void setBoe_date_s(String boe_date_s) {
//		this.boe_date_s = boe_date_s;
//		this.boe_date=ModelUtil.stringToDateTimeYYYY(boe_date_s);
//	}

	public String getExem_reason_name() {
		if(this.exemption != null)
			return this.exemption.getExemp_desc();
		return exem_reason_name;
	}

	public void setExem_reason_name(String exem_reason_name) {
		this.exem_reason_name = exem_reason_name;
	}

	public String getParty_name() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return party_name;
	}

	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}

	public String getApproved_reject_on_s() {
		approved_reject_on_s=ModelUtil.dateTimeYYYYToString(this.approved_reject_on);
		return approved_reject_on_s;
	}

	public void setApproved_reject_on_s(String approved_reject_on_s) {
		this.approved_reject_on_s = approved_reject_on_s;
		this.approved_reject_on=ModelUtil.stringToDateTimeYYYY(approved_reject_on_s);
	}

	public VesselNoEBean getVslNoEBean() {
		return vslNoEBean;
	}

	public void setVslNoEBean(VesselNoEBean vslNoEBean) {
		this.vslNoEBean = vslNoEBean;
	}

	public ExemptionEBean getExemption() {
		return exemption;
	}

	public void setExemption(ExemptionEBean exemption) {
		this.exemption = exemption;
	}

	public AgentRegistrationEBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}

	public String getStatus_flag_desc() {
		if(this.status_flag.equals("D"))
			return "Draft";
		if(this.status_flag.equals("S"))
			return "Submit";
		if(this.status_flag.equals("A"))
			return "Approved";
		if(this.status_flag.equals("N"))
			return "Rejected";
		if(this.status_flag.equals("B"))
			return "Return";
		
		return status_flag_desc;
	}

	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}

	public String getPcs_party_cd() {
		if(this.agent != null)
			return this.agent.getPcs_party_cd();
		return pcs_party_cd;
	}

	public void setPcs_party_cd(String pcs_party_cd) {
		this.pcs_party_cd = pcs_party_cd;
	}

	public String getVessel_in_distress() {
		return vessel_in_distress;
	}

	public void setVessel_in_distress(String vessel_in_distress) {
		this.vessel_in_distress = vessel_in_distress;
	}

	public Date getIgm_sb_date() {
		return igm_sb_date;
	}

	public void setIgm_sb_date(Date igm_sb_date) {
		this.igm_sb_date = igm_sb_date;
	}

	public String getIgm_sb_date_s() {
		igm_sb_date_s=ModelUtil.dateTimeYYYYToString(this.igm_sb_date);
		return igm_sb_date_s;
	}

	public void setIgm_sb_date_s(String igm_sb_date_s) {
		this.igm_sb_date_s = igm_sb_date_s;
		this.igm_sb_date=ModelUtil.stringToDateTimeYYYY(igm_sb_date_s);
	}

	public String getIa_ea_activity() {
		return ia_ea_activity;
	}

	public void setIa_ea_activity(String ia_ea_activity) {
		this.ia_ea_activity = ia_ea_activity;
	}

	public String getIa_ea_closure() {
		return ia_ea_closure;
	}

	public void setIa_ea_closure(String ia_ea_closure) {
		this.ia_ea_closure = ia_ea_closure;
	}

	public String getManifest_cargo_type_desc() {
		if(this.manifest_cargo_type.equals("CON"))
			return "Conventional";
		if(this.manifest_cargo_type.equals("CNT"))
			return "Container";
		if(this.manifest_cargo_type.equals("COM"))
			return "Combi";
		return manifest_cargo_type_desc;
	}

	public void setManifest_cargo_type_desc(String manifest_cargo_type_desc) {
		this.manifest_cargo_type_desc = manifest_cargo_type_desc;
	}

	public String getOld_vcn() {
		return old_vcn;
	}

	public void setOld_vcn(String old_vcn) {
		this.old_vcn = old_vcn;
	}

	public Date getVcn_change_date() {
		return vcn_change_date;
	}

	public void setVcn_change_date(Date vcn_change_date) {
		this.vcn_change_date = vcn_change_date;
	}

	public String getVcn_change_date_s() {
		vcn_change_date_s=ModelUtil.dateTimeYYYYToString(this.vcn_change_date);
		return vcn_change_date_s;
	}

	public void setVcn_change_date_s(String vcn_change_date_s) {
		this.vcn_change_date_s = vcn_change_date_s;
		this.vcn_change_date=ModelUtil.stringToDateTimeYYYY(vcn_change_date_s);
	}

	public String getOld_vessel_no() {
		return old_vessel_no;
	}

	public void setOld_vessel_no(String old_vessel_no) {
		this.old_vessel_no = old_vessel_no;
	}

	public String getConsignee() {
		return consignee;
	}

	public void setConsignee(String consignee) {
		this.consignee = consignee;
	}

	public String getCargo_handling_agent_name() {
		if(this.cargoAgent != null)
			return this.cargoAgent.getAgent_nm();
		return cargo_handling_agent_name;
	}

	public void setCargo_handling_agent_name(String cargo_handling_agent_name) {
		this.cargo_handling_agent_name = cargo_handling_agent_name;
	}

	public AgentRegistrationEBean getCargoAgent() {
		return cargoAgent;
	}

	public void setCargoAgent(AgentRegistrationEBean cargoAgent) {
		this.cargoAgent = cargoAgent;
	}

	public String getShip_store_flag() {
		return ship_store_flag;
	}

	public void setShip_store_flag(String ship_store_flag) {
		this.ship_store_flag = ship_store_flag;
	}

	public String getEdi_enabled() {
		if(this.edi_enabled != null)
		{
			if(this.edi_enabled.equals("Y"))
				return "Yes";
			if(this.edi_enabled.equals("N"))
				return "No";
		}
		return edi_enabled;
	}

	public void setEdi_enabled(String edi_enabled) {
		this.edi_enabled = edi_enabled;
	}

	public String getVessel_name() {
		if(this.vesselInfoBean != null)
			return this.vesselInfoBean.getVessel_name();
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public PortVesselInfoViewEBean getVesselInfoBean() {
		return vesselInfoBean;
	}

	public void setVesselInfoBean(PortVesselInfoViewEBean vesselInfoBean) {
		this.vesselInfoBean = vesselInfoBean;
	}

//	public String getIgm_no() {
//		return igm_no;
//	}
//
//	public void setIgm_no(String igm_no) {
//		this.igm_no = igm_no;
//	}
//
//	public Date getIgm_date() {
//		return igm_date;
//	}
//
//	public void setIgm_date(Date igm_date) {
//		this.igm_date = igm_date;
//	}
//
//	public String getIgm_date_s() {
//		igm_date_s=ModelUtil.dateTimeYYYYToString(this.igm_date);
//		return igm_date_s;
//	}
//
//	public void setIgm_date_s(String igm_date_s) {
//		this.igm_date_s = igm_date_s;
//		this.igm_date=ModelUtil.stringToDateTimeYYYY(igm_date_s);
//	}
//
//	public String getSb_no() {
//		return sb_no;
//	}
//
//	public void setSb_no(String sb_no) {
//		this.sb_no = sb_no;
//	}
//
//	public Date getSb_date() {
//		return sb_date;
//	}
//
//	public void setSb_date(Date sb_date) {
//		this.sb_date = sb_date;
//	}
//
//	public String getSb_date_s() {
//		sb_date_s=ModelUtil.dateTimeYYYYToString(this.sb_date);
//		return sb_date_s;
//	}
//
//	public void setSb_date_s(String sb_date_s) {
//		this.sb_date_s = sb_date_s;
//		this.sb_date=ModelUtil.stringToDateTimeYYYY(sb_date_s);
//	}

}
