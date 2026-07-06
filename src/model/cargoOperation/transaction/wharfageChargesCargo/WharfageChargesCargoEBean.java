package model.cargoOperation.transaction.wharfageChargesCargo;

import java.io.File;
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
import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.exemption.ExemptionEBean;
import model.portOperation.transaction.assessment.PortAssessmentHeaderEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoEndorsementViewEBean;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;
import model.view.PortAssessmentLocationTypeViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(WharfageChargesCargoPK.class)
@Table(name="PO_T_WHARFAGE_CHARGE_CR")
public class WharfageChargesCargoEBean implements IAuditEBean, Serializable 
{
	/**
	 *  
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String ref_assessment_no;
	@Id private String ref_cfs_no;
	private String ref_cfs_amend_no;
	
	@Temporal(TemporalType.DATE)
	private Date ref_assessment_date;
	@Transient private String ref_assessment_date_s;
	@Transient private String request_date_s;
	
	private String reqcoc_document_number;
	private String common_ref_number;
	private String appl_no; 
	
	private String application_type;
	@Transient private String application_type_desc;
	@Transient private String application_type_conv;
	@Transient private String application_type_cont;
	
	
	private String vcn;
	@Transient private String vcn_conv;
	@Transient private String vcn_cont;
	
	private String vessel_no; 
	@Transient private String vessel_no_conv;
	@Transient private String vessel_no_cont;
	
	@Transient private String vessel_name;
	@Transient private String vessel_name_conv;
	@Transient private String vessel_name_cont;
	
	private String cargo_cont_type;
	@Transient private String cargo_cont_type_desc;
	
	private String igm_no;
	@Transient private String igm_no_conv;
	@Transient private String igm_no_cont;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	@Temporal(TemporalType.DATE)
	@Transient private Date igm_date_conv;
	@Transient private String igm_date_conv_s;
	
	@Temporal(TemporalType.DATE)
	@Transient private Date igm_date_cont;
	@Transient private String igm_date_cont_s;
	
	private String line_no;
	@Transient private String line_no_conv;
	@Transient private String line_no_cont;
	
	private String sub_line_no;
	@Transient private String sub_line_no_conv;
	@Transient private String sub_line_no_cont;
	
	private String sb_no;
	@Transient private String sb_no_conv;
	@Transient private String sb_no_cont;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	@Transient private String sb_date_s;
	
	@Temporal(TemporalType.DATE)
	@Transient private Date sb_date_conv;
	@Transient private String sb_date_conv_s;
	
	@Temporal(TemporalType.DATE)
	@Transient private Date sb_date_cont;
	@Transient private String sb_date_cont_s;
	
	private String cha_party_cd;
	@Transient private String cha_party_conv_cd;
	@Transient private String cha_party_conv_name;
	@Transient private String cha_party_cont_cd;
	@Transient private String cha_party_cont_name;
	
	private String trade_type;
	@Transient private String trade_type_conv;
	@Transient private String trade_type_conv_desc;
	@Transient private String trade_type_cont;
	@Transient private String trade_type_cont_desc;
	
	private String cargo_code;
	@Transient private String cargo_description;
	
	private String cargo_category;
	private String quantity;
	
	private String quantity_in_tons;
	@Transient private String quantity_in_tons_conv;
	@Transient private String quantity_in_tons_cont;
	
	private String uom;
	@Transient private String uom_name;
	
	private String fob_cif;
	@Transient private String fob;
	@Transient private String cif;
	
	private String zone_id; 
	private String custom_no;
	private String delivery_order;
	private String permission_no;
	
	@Temporal(TemporalType.DATE)
	private Date permission_date;
	@Transient private String permission_date_s;
	
	private String berth_location_type;
	@Transient private String berth_location_type_description;
	
	private String gl_code;
	private String no_of_e20ft;
	private String no_of_l20ft;
	private String no_of_e40ft;
	private String no_of_l40ft;
	
	private String consignee_exporter_code;
	@Transient private String consignee_exporter_name;
	
	private String ship_store_flg;
	private String vessel_in_distress;
	
	private String hazardous;
	@Transient private String hazardous_conv;
	@Transient private String hazardous_cont;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String exempted_flag;
	@Transient private String exempted_flag_conv;
	@Transient private String exempted_flag_cont;
	
	private String exem_reason_cd;
	@Transient private String exem_reason_name; 
	
	@Temporal(TemporalType.DATE)
	private Date service_date;
	@Transient private String service_date_s;
	
	private String deposit_flag;
	
	private String org_des_country;
	@Transient private String org_des_country_name;
	
	private String org_des_port;
	@Transient private String org_des_port_name;
	
	private String no_of_packages;
	
	private String consignor; // Added according to Solman ID 8000002349
	
	private String paying_agent;
	@Transient private String paying_agent_name;
	
	@Transient private String deposit_amount;
	@Transient private String balance_amount;
	@Transient private String expence_amount;
	
	@Transient private String assessed_amount;
	@Transient private String service_tax;
	@Transient private String payable_amount;
	@Transient private String wharfage_rate;
	@Transient private String assessed_edu_cess;
	@Transient private String assessed_higher_edu_cess;
	@Transient private String assessed_tds;
	@Transient private String penality_amt;
	@Transient private String total_payable_amount;
	@Transient private String endorsement_no;
	@Transient private String bill_no;
	
	private String shut_out;
	@Transient private String shut_out_temp;
	private String old_ia_ea_no;
	@Transient private String total_amount;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cha_party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean cha;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom", insertable = false, updatable = false)
	private UOMEBean unit;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_code", insertable = false, updatable = false)
	private CargoEBean cargo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "berth_location_type", insertable = false, updatable = false)
	private PortAssessmentLocationTypeViewEBean locationType;
	
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "consignee_exporter_code", insertable = false, updatable = false)
//	private AgentRegistrationEBean consignee;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false)
	private VesselInfoEndorsementViewEBean vesselInfo;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "consignee_exporter_code", insertable = false, updatable = false)
	private ConsigneeExporterMasterEBean consignee;

	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "exem_reason_cd", insertable = false, updatable = false)
	private ExemptionEBean exemption;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "org_des_port", insertable = false, updatable = false)
	private PortEBean port;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "org_des_country", insertable = false, updatable = false)
	private CountryEBean country;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "paying_agent", insertable = false, updatable = false)
	private AgentRegistrationEBean payee;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@ManyToOne
	@JoinColumns
			(
			  {
			 	@JoinColumn(name="ref_assessment_no",referencedColumnName="ref_assessment_no",insertable=false, updatable=false),
			 	@JoinColumn(name="ref_cfs_no",referencedColumnName="ref_cfs_no",insertable=false, updatable=false)
			  }
			)
	private PortAssessmentHeaderEBean assessment;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "ref_assessment_no", referencedColumnName = "ref_assessment_no",insertable=false, updatable=false)
    @ManyToOne
	private WharfageEndorsementHeaderEBean endr;
	
	@Transient private String igmsbdDoc_msg;
	@Transient private File igmsbdDoc;//The actual file:auto populated
	@Transient private String igmsbdDocContentType; //The content type of the file:auto populated
	@Transient private String igmsbdDocFileName; //The uploaded file name:auto populated	
	String igmsbd;// to be stored in the table
	
	@Transient private String boeleodDoc_msg;
	@Transient private File boeleodDoc;//The actual file:auto populated
	@Transient private String boeleodDocContentType; //The content type of the file:auto populated
	@Transient private String boeleodDocFileName; //The uploaded file name:auto populated	
	String boeleod;// to be stored in the table
	
	@Transient private String invodDoc_msg;
	@Transient private File invodDoc;//The actual file:auto populated
	@Transient private String invodDocContentType; //The content type of the file:auto populated
	@Transient private String invodDocFileName; //The uploaded file name:auto populated	
	String invod;// to be stored in the table
	
	@Transient private String pldDoc_msg;
	@Transient private File pldDoc;//The actual file:auto populated
	@Transient private String pldDocContentType; //The content type of the file:auto populated
	@Transient private String pldDocFileName; //The uploaded file name:auto populated	
	String pld;// to be stored in the table
	
	@Transient private String aodDoc_msg;
	@Transient private File aodDoc;//The actual file:auto populated
	@Transient private String aodDocContentType; //The content type of the file:auto populated
	@Transient private String aodDocFileName; //The uploaded file name:auto populated	
	String aod;// to be stored in the table
	
	private String bl_no;
	@Temporal(TemporalType.DATE)
	private Date bl_date;
	@Transient String bl_date_s; 
	
	public String getRef_assessment_no() {
		return ref_assessment_no;
	}

	public void setRef_assessment_no(String ref_assessment_no) {
		this.ref_assessment_no = ref_assessment_no;
	}

	public String getRef_cfs_no() {
		return ref_cfs_no;
	}

	public void setRef_cfs_no(String ref_cfs_no) {
		this.ref_cfs_no = ref_cfs_no;
	}

	public String getRef_cfs_amend_no() {
		return ref_cfs_amend_no;
	}

	public void setRef_cfs_amend_no(String ref_cfs_amend_no) {
		this.ref_cfs_amend_no = ref_cfs_amend_no;
	}

	public Date getRef_assessment_date() {
		return ref_assessment_date;
	}

	public void setRef_assessment_date(Date ref_assessment_date) {
		this.ref_assessment_date = ref_assessment_date;
	}

	public String getRef_assessment_date_s() {
		ref_assessment_date_s=ModelUtil.dateYYYYToString(this.ref_assessment_date);
		return ref_assessment_date_s;
	}

	public void setRef_assessment_date_s(String ref_assessment_date_s) {
		this.ref_assessment_date_s = ref_assessment_date_s;
		this.ref_assessment_date=ModelUtil.stringToDateYYYY(ref_assessment_date_s);
	}
	
	public String getReqcoc_document_number() {
		return reqcoc_document_number;
	}

	public void setReqcoc_document_number(String reqcoc_document_number) {
		this.reqcoc_document_number = reqcoc_document_number;
	}

	public String getCommon_ref_number() {
		return common_ref_number;
	}

	public void setCommon_ref_number(String common_ref_number) {
		this.common_ref_number = common_ref_number;
	}

	public String getAppl_no() {
		return appl_no;
	}

	public void setAppl_no(String appl_no) {
		this.appl_no = appl_no;
	}

	public String getApplication_type() {
		return application_type;
	}

	public void setApplication_type(String application_type) {
		this.application_type = application_type;
	}

	public String getApplication_type_desc() {
		if(this.application_type != null)
		{
			if(this.application_type.equals("I"))
				return "Import";
			if(this.application_type.equals("E"))
				return "Export";
		}
		return application_type_desc;
	}

	public void setApplication_type_desc(String application_type_desc) {
		this.application_type_desc = application_type_desc;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getCargo_cont_type() {
		return cargo_cont_type;
	}

	public void setCargo_cont_type(String cargo_cont_type) {
		this.cargo_cont_type = cargo_cont_type;
	}

	public String getCargo_cont_type_desc() {
		if(this.cargo_cont_type != null)
		{
			if(this.cargo_cont_type.equals("CON"))
				return "Conventional";
			if(this.cargo_cont_type.equals("CNT"))
				return "Container";
		}
		return cargo_cont_type_desc;
	}

	public void setCargo_cont_type_desc(String cargo_cont_type_desc) {
		this.cargo_cont_type_desc = cargo_cont_type_desc;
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

	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateYYYYToString(this.igm_date);
		return igm_date_s;
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDateYYYY(igm_date_s);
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

	public String getSb_no() {
		return sb_no;
	}

	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}

	public Date getSb_date() {
		return sb_date;
	}

	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}

	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateYYYYToString(this.sb_date);
		return sb_date_s;
	}

	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDateYYYY(sb_date_s);
	}
	
	public String getCha_party_cd() {
		return cha_party_cd;
	}

	public void setCha_party_cd(String cha_party_cd) {
		this.cha_party_cd = cha_party_cd;
	}

	public String getTrade_type() {
		return trade_type;
	}

	public void setTrade_type(String trade_type) {
		this.trade_type = trade_type;
	}

	public String getCargo_description() {
		if(this.cargo != null)
			return this.cargo.getCargo_cd_desc();
		return cargo_description;
	}

	public void setCargo_description(String cargo_description) {
		this.cargo_description = cargo_description;
	}

	public String getCargo_category() {
		return cargo_category;
	}

	public void setCargo_category(String cargo_category) {
		this.cargo_category = cargo_category;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getQuantity_in_tons() {
		return quantity_in_tons;
	}

	public void setQuantity_in_tons(String quantity_in_tons) {
		this.quantity_in_tons = quantity_in_tons;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getUom_name() {
		if(this.unit != null)
			return this.unit.getUom_desc();
		return uom_name;
	}

	public void setUom_name(String uom_name) {
		this.uom_name = uom_name;
	}

	public String getFob_cif() {
		return fob_cif;
	}

	public void setFob_cif(String fob_cif) {
		this.fob_cif = fob_cif;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public String getCustom_no() {
		return custom_no;
	}

	public void setCustom_no(String custom_no) {
		this.custom_no = custom_no;
	}

	public String getDelivery_order() {
		return delivery_order;
	}

	public void setDelivery_order(String delivery_order) {
		this.delivery_order = delivery_order;
	}

	public String getPermission_no() {
		return permission_no;
	}

	public void setPermission_no(String permission_no) {
		this.permission_no = permission_no;
	}

	public Date getPermission_date() {
		return permission_date;
	}

	public void setPermission_date(Date permission_date) {
		this.permission_date = permission_date;
	}

	public String getPermission_date_s() {
		permission_date_s=ModelUtil.dateYYYYToString(this.permission_date);
		return permission_date_s;
	}

	public void setPermission_date_s(String permission_date_s) {
		this.permission_date_s = permission_date_s;
		this.permission_date=ModelUtil.stringToDateYYYY(permission_date_s);
	}

	public String getBerth_location_type() {
		return berth_location_type;
	}

	public void setBerth_location_type(String berth_location_type) {
		this.berth_location_type = berth_location_type;
	}

	public String getGl_code() {
		return gl_code;
	}

	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}

	public String getNo_of_e20ft() {
		return no_of_e20ft;
	}

	public void setNo_of_e20ft(String no_of_e20ft) {
		this.no_of_e20ft = no_of_e20ft;
	}

	public String getNo_of_l20ft() {
		return no_of_l20ft;
	}

	public void setNo_of_l20ft(String no_of_l20ft) {
		this.no_of_l20ft = no_of_l20ft;
	}

	public String getNo_of_e40ft() {
		return no_of_e40ft;
	}

	public void setNo_of_e40ft(String no_of_e40ft) {
		this.no_of_e40ft = no_of_e40ft;
	}

	public String getNo_of_l40ft() {
		return no_of_l40ft;
	}

	public void setNo_of_l40ft(String no_of_l40ft) {
		this.no_of_l40ft = no_of_l40ft;
	}

	public String getConsignee_exporter_code() {
		return consignee_exporter_code;
	}

	public void setConsignee_exporter_code(String consignee_exporter_code) {
		this.consignee_exporter_code = consignee_exporter_code;
	}

	public String getShip_store_flg() {
		return ship_store_flg;
	}

	public void setShip_store_flg(String ship_store_flg) {
		this.ship_store_flg = ship_store_flg;
	}

	public String getVessel_in_distress() {
		return vessel_in_distress;
	}

	public void setVessel_in_distress(String vessel_in_distress) {
		this.vessel_in_distress = vessel_in_distress;
	}

	public String getHazardous() {
		return hazardous;
	}

	public void setHazardous(String hazardous) {
		this.hazardous = hazardous;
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

	public AgentRegistrationEBean getCha() {
		return cha;
	}

	public void setCha(AgentRegistrationEBean cha) {
		this.cha = cha;
	}

	public UOMEBean getUnit() {
		return unit;
	}

	public void setUnit(UOMEBean unit) {
		this.unit = unit;
	}

	public String getCargo_code() {
		return cargo_code;
	}

	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}

	public String getBerth_location_type_description() {
		if(this.locationType != null)
			return this.locationType.getDescript();
		return berth_location_type_description;
	}

	public void setBerth_location_type_description(
			String berth_location_type_description) {
		this.berth_location_type_description = berth_location_type_description;
	}

	public CargoEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}

	public PortAssessmentLocationTypeViewEBean getLocationType() {
		return locationType;
	}

	public void setLocationType(PortAssessmentLocationTypeViewEBean locationType) {
		this.locationType = locationType;
	}

	public String getApplication_type_conv() {
		if(this.application_type!= null)
			return this.application_type;
		return application_type_conv;
	}

	public void setApplication_type_conv(String application_type_conv) {
		this.application_type_conv = application_type_conv;
	}

	public String getApplication_type_cont() {
		if(this.application_type != null)
			return this.application_type;
		return application_type_cont;
	}

	public void setApplication_type_cont(String application_type_cont) {
		this.application_type_cont = application_type_cont;
	}

	public String getVcn_conv() {
		if(this.vcn != null)
			return this.vcn;
		return vcn_conv;
	}

	public void setVcn_conv(String vcn_conv) {
		this.vcn_conv = vcn_conv;
	}

	public String getVcn_cont() {
		if(this.vcn != null)
			return this.vcn;
		return vcn_cont;
	}

	public void setVcn_cont(String vcn_cont) {
		this.vcn_cont = vcn_cont;
	}

	public String getVessel_no_conv() {
		if(this.vessel_no != null)
			return this.vessel_no;
		return vessel_no_conv;
	}

	public void setVessel_no_conv(String vessel_no_conv) {
		this.vessel_no_conv = vessel_no_conv;
	}

	public String getVessel_no_cont() {
		if(this.vessel_no != null)
			return this.vessel_no;
		return vessel_no_cont;
	}

	public void setVessel_no_cont(String vessel_no_cont) {
		this.vessel_no_cont = vessel_no_cont;
	}

	public String getIgm_no_conv() {
		if(this.igm_no != null)
			return this.igm_no;
		return igm_no_conv;
	}

	public void setIgm_no_conv(String igm_no_conv) {
		this.igm_no_conv = igm_no_conv;
	}

	public String getIgm_no_cont() {
		if(this.igm_no != null)
			return this.igm_no;
		return igm_no_cont;
	}

	public void setIgm_no_cont(String igm_no_cont) {
		this.igm_no_cont = igm_no_cont;
	}

	public String getIgm_date_conv_s() {
		if(this.igm_date != null)
			igm_date_conv_s=ModelUtil.dateYYYYToString(this.igm_date);
		else
			igm_date_conv_s=ModelUtil.dateYYYYToString(this.igm_date_conv);
		return igm_date_conv_s;
	}

	public void setIgm_date_conv_s(String igm_date_conv_s) {
		this.igm_date_conv_s = igm_date_conv_s;
		this.igm_date_conv=ModelUtil.stringToDateYYYY(igm_date_conv_s);
	}
	
	public String getIgm_date_cont_s() {
		if(this.igm_date != null)
			igm_date_cont_s=ModelUtil.dateYYYYToString(this.igm_date);
		else
			igm_date_cont_s=ModelUtil.dateYYYYToString(this.igm_date_cont);
		return igm_date_cont_s;
	}

	public void setIgm_date_cont_s(String igm_date_cont_s) {
		this.igm_date_cont_s = igm_date_cont_s;
		this.igm_date_cont=ModelUtil.stringToDateYYYY(igm_date_cont_s);
	}

	public String getLine_no_conv() {
		if(this.line_no != null)
			return this.line_no;
		return line_no_conv;
	}

	public void setLine_no_conv(String line_no_conv) {
		this.line_no_conv = line_no_conv;
	}

	public String getLine_no_cont() {
		if(this.line_no != null)
			return this.line_no;
		return line_no_cont;
	}

	public void setLine_no_cont(String line_no_cont) {
		this.line_no_cont = line_no_cont;
	}

	public String getSub_line_no_conv() {
		if(this.sub_line_no != null)
			return this.sub_line_no;
		return sub_line_no_conv;
	}

	public void setSub_line_no_conv(String sub_line_no_conv) {
		this.sub_line_no_conv = sub_line_no_conv;
	}

	public String getSub_line_no_cont() {
		if(this.sub_line_no != null)
			return this.sub_line_no;
		return sub_line_no_cont;
	}

	public void setSub_line_no_cont(String sub_line_no_cont) {
		this.sub_line_no_cont = sub_line_no_cont;
	}

	public String getSb_no_conv() {
		if(this.sb_no != null)
			return this.sb_no;
		return sb_no_conv;
	}

	public void setSb_no_conv(String sb_no_conv) {
		this.sb_no_conv = sb_no_conv;
	}

	public String getSb_no_cont() {
		if(this.sb_no != null)
			return this.sb_no;
		return sb_no_cont;
	}

	public void setSb_no_cont(String sb_no_cont) {
		this.sb_no_cont = sb_no_cont;
	}

	public String getSb_date_conv_s() {
		if(this.sb_date != null)
			sb_date_conv_s=ModelUtil.dateYYYYToString(this.sb_date);
		else
			sb_date_conv_s=ModelUtil.dateYYYYToString(this.sb_date_conv);
		return sb_date_conv_s;
	}

	public void setSb_date_conv_s(String sb_date_conv_s) {
		this.sb_date_conv_s = sb_date_conv_s;
		this.sb_date_conv=ModelUtil.stringToDateYYYY(sb_date_conv_s);
	}
	
	public String getSb_date_cont_s() {
		if(this.sb_date != null)
			sb_date_cont_s=ModelUtil.dateYYYYToString(this.sb_date);
		else
			sb_date_cont_s=ModelUtil.dateYYYYToString(this.sb_date_cont);
		return sb_date_cont_s;
	}

	public void setSb_date_cont_s(String sb_date_cont_s) {
		this.sb_date_cont_s = sb_date_cont_s;
		this.sb_date_cont=ModelUtil.stringToDateYYYY(sb_date_cont_s);
	}

	public String getCha_party_conv_name() {
		if(this.cha != null)
			return this.cha.getAgent_nm();
		return cha_party_conv_name;
	}

	public void setCha_party_conv_name(String cha_party_conv_name) {
		this.cha_party_conv_name = cha_party_conv_name;
	}

	public String getCha_party_cont_name() {
		if(this.cha != null)
			return this.cha.getAgent_nm();
		return cha_party_cont_name;
	}

	public void setCha_party_cont_name(String cha_party_cont_name) {
		this.cha_party_cont_name = cha_party_cont_name;
	}

	public String getTrade_type_conv() {
		if(this.trade_type != null)
			return this.trade_type;
		return trade_type_conv;
	}

	public void setTrade_type_conv(String trade_type_conv) {
		this.trade_type_conv = trade_type_conv;
	}

	public String getTrade_type_conv_desc() {
		if(this.trade_type != null)
		{
			if(this.trade_type.equals("F"))
				return "Foreign";
			if(this.trade_type.equals("C"))
				return "Costal";
		}
		return trade_type_conv_desc;
	}

	public void setTrade_type_conv_desc(String trade_type_conv_desc) {
		this.trade_type_conv_desc = trade_type_conv_desc;
	}

	public String getTrade_type_cont() {
		if(this.trade_type != null)
			return this.trade_type;
		return trade_type_cont;
	}

	public void setTrade_type_cont(String trade_type_cont) {
		this.trade_type_cont = trade_type_cont;
	}

	public String getTrade_type_cont_desc() {
		if(this.trade_type != null)
		{
			if(this.trade_type.equals("F"))
				return "Foreign";
			if(this.trade_type.equals("C"))
				return "Costal";
		}
		return trade_type_cont_desc;
	}

	public void setTrade_type_cont_desc(String trade_type_cont_desc) {
		this.trade_type_cont_desc = trade_type_cont_desc;
	}

	public String getCha_party_conv_cd() {
		if(this.cha_party_cd != null)
			return this.cha_party_cd;
		return cha_party_conv_cd;
	}

	public void setCha_party_conv_cd(String cha_party_conv_cd) {
		this.cha_party_conv_cd = cha_party_conv_cd;
	}

	public String getCha_party_cont_cd() {
		if(this.cha_party_cd != null)
			return this.cha_party_cd;
		return cha_party_cont_cd;
	}

	public void setCha_party_cont_cd(String cha_party_cont_cd) {
		this.cha_party_cont_cd = cha_party_cont_cd;
	}

	public Date getIgm_date_conv() {
		return igm_date_conv;
	}

	public void setIgm_date_conv(Date igm_date_conv) {
		this.igm_date_conv = igm_date_conv;
	}

	public Date getIgm_date_cont() {
		return igm_date_cont;
	}

	public void setIgm_date_cont(Date igm_date_cont) {
		this.igm_date_cont = igm_date_cont;
	}

	public Date getSb_date_conv() {
		return sb_date_conv;
	}

	public void setSb_date_conv(Date sb_date_conv) {
		this.sb_date_conv = sb_date_conv;
	}

	public Date getSb_date_cont() {
		return sb_date_cont;
	}

	public void setSb_date_cont(Date sb_date_cont) {
		this.sb_date_cont = sb_date_cont;
	}

	public String getExempted_flag() {
		return exempted_flag;
	}

	public void setExempted_flag(String exempted_flag) {
		this.exempted_flag = exempted_flag;
	}

	public String getExempted_flag_conv() {
		return exempted_flag_conv;
	}

	public void setExempted_flag_conv(String exempted_flag_conv) {
		this.exempted_flag_conv = exempted_flag_conv;
	}

	public String getExempted_flag_cont() {
		return exempted_flag_cont;
	}

	public void setExempted_flag_cont(String exempted_flag_cont) {
		this.exempted_flag_cont = exempted_flag_cont;
	}

	public String getHazardous_conv() {
		return hazardous_conv;
	}

	public void setHazardous_conv(String hazardous_conv) {
		this.hazardous_conv = hazardous_conv;
	}

	public String getHazardous_cont() {
		return hazardous_cont;
	}

	public void setHazardous_cont(String hazardous_cont) {
		this.hazardous_cont = hazardous_cont;
	}

	public String getConsignee_exporter_name() {
		if(this.consignee != null)
			return this.consignee.getConsign_name();
		return consignee_exporter_name;
	}

	public void setConsignee_exporter_name(String consignee_exporter_name) {
		this.consignee_exporter_name = consignee_exporter_name;
	}

	public ConsigneeExporterMasterEBean getConsignee() {
		return consignee;
	}

	public void setConsignee(ConsigneeExporterMasterEBean consignee) {
		this.consignee = consignee;
	}

	public String getVessel_name_conv() {
		if(this.vesselInfo != null)
			return this.vesselInfo.getVessel_name();
		return vessel_name_conv;
	}

	public void setVessel_name_conv(String vessel_name_conv) {
		this.vessel_name_conv = vessel_name_conv;
	}

	public String getVessel_name_cont() {
		if(this.vesselInfo != null)
			return this.vesselInfo.getVessel_name();
		return vessel_name_cont;
	}

	public void setVessel_name_cont(String vessel_name_cont) {
		this.vessel_name_cont = vessel_name_cont;
	}

	public String getQuantity_in_tons_conv() {
		if(this.quantity_in_tons != null)
			return this.quantity_in_tons;
		return quantity_in_tons_conv;
	}

	public void setQuantity_in_tons_conv(String quantity_in_tons_conv) {
		this.quantity_in_tons_conv = quantity_in_tons_conv;
	}

	public String getQuantity_in_tons_cont() {
		return quantity_in_tons_cont;
	}

	public void setQuantity_in_tons_cont(String quantity_in_tons_cont) {
		this.quantity_in_tons_cont = quantity_in_tons_cont;
	}

	public String getFob() {
		if(this.fob_cif != null)
			return fob_cif;
		return fob;
	}

	public void setFob(String fob) {
		this.fob = fob;
	}

	public String getCif() {
		if(this.fob_cif != null)
			return fob_cif;
		return cif;
	}

	public void setCif(String cif) {
		this.cif = cif;
	}

	public VesselInfoEndorsementViewEBean getVesselInfo() {
		return vesselInfo;
	}

	public void setVesselInfo(VesselInfoEndorsementViewEBean vesselInfo) {
		this.vesselInfo = vesselInfo;
	}

	public String getVessel_name() {
		if(this.vesselInfo != null)
			return this.vesselInfo.getVessel_name();
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getExem_reason_cd() {
		return exem_reason_cd;
	}

	public void setExem_reason_cd(String exem_reason_cd) {
		this.exem_reason_cd = exem_reason_cd;
	}

	public String getExem_reason_name() {
		if(this.exemption != null)
			return this.exemption.getExemp_desc();
		return exem_reason_name;
	}

	public void setExem_reason_name(String exem_reason_name) {
		this.exem_reason_name = exem_reason_name;
	}

	public Date getService_date() {
		return service_date;
	}

	public void setService_date(Date service_date) {
		this.service_date = service_date;
	}

	public String getService_date_s() {
		service_date_s=ModelUtil.dateYYYYToString(this.service_date);
		return service_date_s;
	}

	public void setService_date_s(String service_date_s) {
		this.service_date_s = service_date_s;
		this.service_date=ModelUtil.stringToDateYYYY(service_date_s);
	}

	public String getDeposit_flag() {
		return deposit_flag;
	}

	public void setDeposit_flag(String deposit_flag) {
		this.deposit_flag = deposit_flag;
	}

	public String getOrg_des_country() {
		return org_des_country;
	}

	public void setOrg_des_country(String org_des_country) {
		this.org_des_country = org_des_country;
	}

	public String getOrg_des_country_name() {
		if(this.country != null)
			return this.country.getCountry_name();
		return org_des_country_name;
	}

	public void setOrg_des_country_name(String org_des_country_name) {
		this.org_des_country_name = org_des_country_name;
	}

	public String getOrg_des_port() {
		return org_des_port;
	}

	public void setOrg_des_port(String org_des_port) {
		this.org_des_port = org_des_port;
	}

	public String getOrg_des_port_name() {
		if(this.port != null)
			return this.port.getPort_nm();
		return org_des_port_name;
	}

	public void setOrg_des_port_name(String org_des_port_name) {
		this.org_des_port_name = org_des_port_name;
	}

	public ExemptionEBean getExemption() {
		return exemption;
	}

	public void setExemption(ExemptionEBean exemption) {
		this.exemption = exemption;
	}

	public PortEBean getPort() {
		return port;
	}

	public void setPort(PortEBean port) {
		this.port = port;
	}

	public CountryEBean getCountry() {
		return country;
	}

	public void setCountry(CountryEBean country) {
		this.country = country;
	}

	public String getAssessed_amount() {
		return assessed_amount;
	}

	public void setAssessed_amount(String assessed_amount) {
		this.assessed_amount = assessed_amount;
	}

	public String getService_tax() {
		return service_tax;
	}

	public void setService_tax(String service_tax) {
		this.service_tax = service_tax;
	}

	public String getPayable_amount() {
		return payable_amount;
	}

	public void setPayable_amount(String payable_amount) {
		this.payable_amount = payable_amount;
	}

	public String getWharfage_rate() {
		return wharfage_rate;
	}

	public void setWharfage_rate(String wharfage_rate) {
		this.wharfage_rate = wharfage_rate;
	}

	public String getAssessed_edu_cess() {
		return assessed_edu_cess;
	}

	public void setAssessed_edu_cess(String assessed_edu_cess) {
		this.assessed_edu_cess = assessed_edu_cess;
	}

	public String getAssessed_higher_edu_cess() {
		return assessed_higher_edu_cess;
	}

	public void setAssessed_higher_edu_cess(String assessed_higher_edu_cess) {
		this.assessed_higher_edu_cess = assessed_higher_edu_cess;
	}

	public String getAssessed_tds() {
		return assessed_tds;
	}

	public void setAssessed_tds(String assessed_tds) {
		this.assessed_tds = assessed_tds;
	}

	public String getNo_of_packages() {
		return no_of_packages;
	}

	public void setNo_of_packages(String no_of_packages) {
		this.no_of_packages = no_of_packages;
	}

	public String getPaying_agent() {
		return paying_agent;
	}

	public void setPaying_agent(String paying_agent) {
		this.paying_agent = paying_agent;
	}

	public String getPaying_agent_name() {
		if(this.payee != null)
			return this.payee.getAgent_nm();
		return paying_agent_name;
	}

	public void setPaying_agent_name(String paying_agent_name) {
		this.paying_agent_name = paying_agent_name;
	}

	public AgentRegistrationEBean getPayee() {
		return payee;
	}

	public void setPayee(AgentRegistrationEBean payee) {
		this.payee = payee;
	}

	public String getPenality_amt() {
		return penality_amt;
	}

	public void setPenality_amt(String penality_amt) {
		this.penality_amt = penality_amt;
	}

	public String getTotal_payable_amount() {
		return total_payable_amount;
	}

	public void setTotal_payable_amount(String total_payable_amount) {
		this.total_payable_amount = total_payable_amount;
	}

	public String getDeposit_amount() {
		return deposit_amount;
	}

	public void setDeposit_amount(String deposit_amount) {
		this.deposit_amount = deposit_amount;
	}

	public String getBalance_amount() {
		return balance_amount;
	}

	public void setBalance_amount(String balance_amount) {
		this.balance_amount = balance_amount;
	}

	public String getExpence_amount() {
		return expence_amount;
	}

	public void setExpence_amount(String expence_amount) {
		this.expence_amount = expence_amount;
	}

	public String getRequest_date_s() {
		return request_date_s;
	}

	public void setRequest_date_s(String request_date_s) {
		this.request_date_s = request_date_s;
	}

	public String getShut_out_temp() {
		if(this.shut_out != null)
			return this.shut_out;
		return shut_out_temp;
	}

	public void setShut_out_temp(String shut_out_temp) {
		this.shut_out_temp = shut_out_temp;
	}

	public String getShut_out() {
		return shut_out;
	}

	public void setShut_out(String shut_out) {
		this.shut_out = shut_out;
	}

	public String getOld_ia_ea_no() {
		return old_ia_ea_no;
	}

	public void setOld_ia_ea_no(String old_ia_ea_no) {
		this.old_ia_ea_no = old_ia_ea_no;
	}

	public PortAssessmentHeaderEBean getAssessment() {
		return assessment;
	}

	public void setAssessment(PortAssessmentHeaderEBean assessment) {
		this.assessment = assessment;
	}

	public String getTotal_amount() {
		if(this.assessment != null)
			return this.assessment.getRef_assess_tot_amt();
		return total_amount;
	}

	public void setTotal_amount(String total_amount) {
		this.total_amount = total_amount;
	}
	
	public WharfageEndorsementHeaderEBean getEndr() {
		return endr;
	}

	public void setEndr(WharfageEndorsementHeaderEBean endr) {
		this.endr = endr;
	}

	public String getEndorsement_no() {
		if(this.endr != null)
			return this.endr.getRef_endorsement_no();
		return endorsement_no;
	}

	public void setEndorsement_no(String endorsement_no) {
		this.endorsement_no = endorsement_no;
	}
	
	public String getBill_no() {
		if(this.assessment != null)
			return this.assessment.getBill_no();
		return bill_no;
	}

	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
	}

	public String getConsignor() {
		return consignor;
	}

	public void setConsignor(String consignor) {
		this.consignor = consignor;
	}
	
	public String getIgmsbdDoc_msg() {
	    return igmsbdDoc_msg;
	}

	public void setIgmsbdDoc_msg(String igmsbdDoc_msg) {
	    this.igmsbdDoc_msg = igmsbdDoc_msg;
	}

	public File getIgmsbdDoc() {
	    return igmsbdDoc;
	}

	public void setIgmsbdDoc(File igmsbdDoc) {
	    this.igmsbdDoc = igmsbdDoc;
	}

	public String getIgmsbdDocContentType() {
	    return igmsbdDocContentType;
	}

	public void setIgmsbdDocContentType(String igmsbdDocContentType) {
	    this.igmsbdDocContentType = igmsbdDocContentType;
	}

	public String getIgmsbdDocFileName() {
	    return igmsbdDocFileName;
	}

	public void setIgmsbdDocFileName(String igmsbdDocFileName) {
	    this.igmsbdDocFileName = igmsbdDocFileName;
	}

	public String getIgmsbd() {
	    return igmsbd;
	}

	public void setIgmsbd(String igmsbd) {
	    this.igmsbd = igmsbd;
	}

	// -------------------------------------------------------------

	public String getBoeleodDoc_msg() {
	    return boeleodDoc_msg;
	}

	public void setBoeleodDoc_msg(String boeleodDoc_msg) {
	    this.boeleodDoc_msg = boeleodDoc_msg;
	}

	public File getBoeleodDoc() {
	    return boeleodDoc;
	}

	public void setBoeleodDoc(File boeleodDoc) {
	    this.boeleodDoc = boeleodDoc;
	}

	public String getBoeleodDocContentType() {
	    return boeleodDocContentType;
	}

	public void setBoeleodDocContentType(String boeleodDocContentType) {
	    this.boeleodDocContentType = boeleodDocContentType;
	}

	public String getBoeleodDocFileName() {
	    return boeleodDocFileName;
	}

	public void setBoeleodDocFileName(String boeleodDocFileName) {
	    this.boeleodDocFileName = boeleodDocFileName;
	}

	public String getBoeleod() {
	    return boeleod;
	}

	public void setBoeleod(String boeleod) {
	    this.boeleod = boeleod;
	}

	// -------------------------------------------------------------

	public String getInvodDoc_msg() {
	    return invodDoc_msg;
	}

	public void setInvodDoc_msg(String invodDoc_msg) {
	    this.invodDoc_msg = invodDoc_msg;
	}

	public File getInvodDoc() {
	    return invodDoc;
	}

	public void setInvodDoc(File invodDoc) {
	    this.invodDoc = invodDoc;
	}

	public String getInvodDocContentType() {
	    return invodDocContentType;
	}

	public void setInvodDocContentType(String invodDocContentType) {
	    this.invodDocContentType = invodDocContentType;
	}

	public String getInvodDocFileName() {
	    return invodDocFileName;
	}

	public void setInvodDocFileName(String invodDocFileName) {
	    this.invodDocFileName = invodDocFileName;
	}

	public String getInvod() {
	    return invod;
	}

	public void setInvod(String invod) {
	    this.invod = invod;
	}

	// -------------------------------------------------------------

	public String getAodDoc_msg() {
	    return aodDoc_msg;
	}

	public void setAodDoc_msg(String aodDoc_msg) {
	    this.aodDoc_msg = aodDoc_msg;
	}

	public File getAodDoc() {
	    return aodDoc;
	}

	public void setAodDoc(File aodDoc) {
	    this.aodDoc = aodDoc;
	}

	public String getAodDocContentType() {
	    return aodDocContentType;
	}

	public void setAodDocContentType(String aodDocContentType) {
	    this.aodDocContentType = aodDocContentType;
	}

	public String getAodDocFileName() {
	    return aodDocFileName;
	}

	public void setAodDocFileName(String aodDocFileName) {
	    this.aodDocFileName = aodDocFileName;
	}

	public String getAod() {
	    return aod;
	}

	public void setAod(String aod) {
	    this.aod = aod;
	}

	public String getPldDoc_msg() {
	    return pldDoc_msg;
	}

	public void setPldDoc_msg(String pldDoc_msg) {
	    this.pldDoc_msg = pldDoc_msg;
	}

	public File getPldDoc() {
	    return pldDoc;
	}

	public void setPldDoc(File pldDoc) {
	    this.pldDoc = pldDoc;
	}

	public String getPldDocContentType() {
	    return pldDocContentType;
	}

	public void setPldDocContentType(String pldDocContentType) {
	    this.pldDocContentType = pldDocContentType;
	}

	public String getPldDocFileName() {
	    return pldDocFileName;
	}

	public void setPldDocFileName(String pldDocFileName) {
	    this.pldDocFileName = pldDocFileName;
	}

	public String getPld() {
	    return pld;
	}

	public void setPld(String pld) {
	    this.pld = pld;
	}
	
	public String getBl_no() {
		return bl_no;
	}
	public void setBl_no(String bl_no) {
		this.bl_no = bl_no;
	}
	public Date getBl_date() {
	    return bl_date;
	}

	public void setBl_date(Date bl_date) {
	    this.bl_date = bl_date;
	}

	public String getBl_date_s() {
	    return bl_date_s;
	}
	public void setBl_date_s(String bl_date_s) {
	    this.bl_date_s = bl_date_s;
	}
}
