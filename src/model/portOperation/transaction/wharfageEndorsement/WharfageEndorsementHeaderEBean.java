package model.portOperation.transaction.wharfageEndorsement;

import java.io.File;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_TH_WHARF_ENDORSEMENT") 

public class WharfageEndorsementHeaderEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String ref_endorsement_no;  
	@Temporal(TemporalType.TIMESTAMP) private Date ref_endorsement_date;
	
	//NON DB FIELD
	@Transient private String ref_endorsement_date_s;
	private String ref_assessment_no; 
	private String ref_refund_no; 
	@Temporal(TemporalType.TIMESTAMP) private Date ref_refund_date;
	
	//NON DB FIELD 
	@Transient private String ref_refund_date_s;
	private String vcn;  
	private String vessel_no;
	private String vessel_name; 
	private String appl_name;
	@Transient private String appl_name_desc;
	private String appl_no; 
	private String appl_type; 
	@Transient private String appl_type_desc;
	private String location_type;
	@Transient private String location_type_name;
	private String cargo_cont_type;  
	@Transient private String cargo_cont_type_name;
	private String bill_no; 
	private String ref_assess_amt;  
	private String ref_assess_st;  
	private String ref_assess_edu_cess;  
	private String ref_assess_h_edu_cess;   
	private String ref_assess_tds;
	private String ref_assess_tot_amt; 
	private String ref_assess_dd_cash_chq_flg; 
	private String ref_assess_inst_no;  
	@Temporal(TemporalType.TIMESTAMP) private Date ref_assess_inst_date; 
	
	@Transient private String assess_qty;
	@Transient private String actual_qty;
	
	
	//Added on 25/3/2013
	@Transient private String cfs_no, cfs_date_s, consignee, origin_dest, igm_no, igm_dt_s, sb_no, sb_dt_s,
	foreign_coastal,cargo, ship_store_flag;
	
	@Transient  private String refund_qty_tons,refund_quantity_uom,refund_quantityUomDesc,refund_assess_rate;
	@Transient private String refund_amount,refund_quantity_weight,refund_fob_cif,refund_rate;
	
	@Transient private String ass_st_inc_cess,act_st_inc_cess,ref_st_inc_cess,ass_total,act_total,ref_total;
	//Added on 25/3/2013
	
	//NON DB FIELD
	@Transient private String ref_assess_inst_date_s;
	private String ref_actual_amt; 
	private String ref_actual_st;  
	private String ref_actual_edu_cess;  
	private String ref_actual_h_edu_cess; 
	private String ref_actual_tds; 
	private String ref_actual_tot_amt;
	private String ref_actual_dd_cash_chq_flg; 
	private String ref_actual_inst_no;  
	@Temporal(TemporalType.TIMESTAMP) private Date ref_actual_inst_date; 
	
	//NON DB FIELD
	@Transient private String ref_actual_inst_date_s;
	private String ref_refund_amt; 
	private String ref_refund_st;  
	private String ref_refund_edu_cess; 
	private String ref_refund_h_edu_cess; 
	private String ref_refund_tds; 
	private String ref_refund_tot_amt; 
	private String ref_refund_dd_cash_chq_flg;  
	private String ref_refund_inst_no;  
	@Temporal(TemporalType.TIMESTAMP) private Date ref_refund_inst_date;
	
	//NON DB FIELD 
	@Transient private String ref_refund_inst_date_s;
	private String payment_mode; 
	@Transient private String payment_mode_desc;
	private String agent_customer_id;
	@Transient private String agent_customer_name;
	private String bill_to_party_id;  
	@Transient private String bill_to_party_name;
	private String service_code; 
	@Transient private String service_code_name;
	private String sub_service_code; 
	private String gl_code; 
	private String type_of_transaction;
	private String zone_id;  
	private String created_by;  
	@Temporal(TemporalType.TIMESTAMP) private Date created_on; 
	private String modified_by;  
	@Temporal(TemporalType.TIMESTAMP) private Date modified_on;  
	private String status_flag;  
	@Transient private String status_flag_desc;
	private String payment_flag;
	@Transient private String payment_flag_desc;
	
	@OneToMany(mappedBy="endorseHeader",cascade=CascadeType.ALL)
    private List<WharfageEndorsementAssDetailEBean> assessmentDetail;
	
	@OneToMany(mappedBy="endorsementHeader",cascade=CascadeType.ALL)
    private List<WharfageEndorsementActualDetailEBean> actualDetail;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "location_type", insertable = false, updatable = false)
	private PortAssessmentLocationTypeViewEBean locationType;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_cont_type", insertable = false, updatable = false)
	private PortAssessmentCargoContainerViewEBean cargoContainerType;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "payment_mode", insertable = false, updatable = false)
	private PortAssessmentPaymentModeViewEBean payment;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_customer_id", insertable = false, updatable = false)
	private AgentRegistrationEBean agentCustomer;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "bill_to_party_id", insertable = false, updatable = false)
	private AgentRegistrationEBean billToParty;
	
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
	
	private String reqcoc_document_number;
	
	public String getRef_endorsement_no() {
		return ref_endorsement_no;
	}
	public void setRef_endorsement_no(String ref_endorsement_no) {
		this.ref_endorsement_no = ref_endorsement_no;
	}
	public Date getRef_endorsement_date() {
		return ref_endorsement_date;
	}
	public void setRef_endorsement_date(Date ref_endorsement_date) {
		this.ref_endorsement_date = ref_endorsement_date;
	}
	public String getRef_assessment_no() {
		return ref_assessment_no;
	}
	public void setRef_assessment_no(String ref_assessment_no) {
		this.ref_assessment_no = ref_assessment_no;
	}
	public String getRef_refund_no() {
		return ref_refund_no;
	}
	public void setRef_refund_no(String ref_refund_no) {
		this.ref_refund_no = ref_refund_no;
	}
	public Date getRef_refund_date() {
		return ref_refund_date;
	}
	public void setRef_refund_date(Date ref_refund_date) {
		this.ref_refund_date = ref_refund_date;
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
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getAppl_name() {
		return appl_name;
	}
	public void setAppl_name(String appl_name) {
		this.appl_name = appl_name;
	}
	public String getAppl_no() {
		return appl_no;
	}
	public void setAppl_no(String appl_no) {
		this.appl_no = appl_no;
	}
	public String getAppl_type() {
		return appl_type;
	}
	public void setAppl_type(String appl_type) {
		this.appl_type = appl_type;
	}
	public String getLocation_type() {
		return location_type;
	}
	public void setLocation_type(String location_type) {
		this.location_type = location_type;
	}
	public String getCargo_cont_type() {
		return cargo_cont_type;
	}
	public void setCargo_cont_type(String cargo_cont_type) {
		this.cargo_cont_type = cargo_cont_type;
	}
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
	}
	public String getRef_assess_amt() {
		return ref_assess_amt;
	}
	public void setRef_assess_amt(String ref_assess_amt) {
		this.ref_assess_amt = ref_assess_amt;
	}
	public String getRef_assess_st() {
		return ref_assess_st;
	}
	public void setRef_assess_st(String ref_assess_st) {
		this.ref_assess_st = ref_assess_st;
	}
	public String getRef_assess_edu_cess() {
		return ref_assess_edu_cess;
	}
	public void setRef_assess_edu_cess(String ref_assess_edu_cess) {
		this.ref_assess_edu_cess = ref_assess_edu_cess;
	}
	public String getRef_assess_h_edu_cess() {
		return ref_assess_h_edu_cess;
	}
	public void setRef_assess_h_edu_cess(String ref_assess_h_edu_cess) {
		this.ref_assess_h_edu_cess = ref_assess_h_edu_cess;
	}
	public String getRef_assess_tds() {
		return ref_assess_tds;
	}
	public void setRef_assess_tds(String ref_assess_tds) {
		this.ref_assess_tds = ref_assess_tds;
	}
	public String getRef_assess_tot_amt() {
		return ref_assess_tot_amt;
	}
	public void setRef_assess_tot_amt(String ref_assess_tot_amt) {
		this.ref_assess_tot_amt = ref_assess_tot_amt;
	}
	public String getRef_assess_dd_cash_chq_flg() {
		return ref_assess_dd_cash_chq_flg;
	}
	public void setRef_assess_dd_cash_chq_flg(String ref_assess_dd_cash_chq_flg) {
		this.ref_assess_dd_cash_chq_flg = ref_assess_dd_cash_chq_flg;
	}
	public String getRef_assess_inst_no() {
		return ref_assess_inst_no;
	}
	public void setRef_assess_inst_no(String ref_assess_inst_no) {
		this.ref_assess_inst_no = ref_assess_inst_no;
	}
	public Date getRef_assess_inst_date() {
		return ref_assess_inst_date;
	}
	public void setRef_assess_inst_date(Date ref_assess_inst_date) {
		this.ref_assess_inst_date = ref_assess_inst_date;
	}
	public String getRef_actual_amt() {
		return ref_actual_amt;
	}
	public void setRef_actual_amt(String ref_actual_amt) {
		this.ref_actual_amt = ref_actual_amt;
	}
	public String getRef_actual_st() {
		return ref_actual_st;
	}
	public void setRef_actual_st(String ref_actual_st) {
		this.ref_actual_st = ref_actual_st;
	}
	public String getRef_actual_edu_cess() {
		return ref_actual_edu_cess;
	}
	public void setRef_actual_edu_cess(String ref_actual_edu_cess) {
		this.ref_actual_edu_cess = ref_actual_edu_cess;
	}
	public String getRef_actual_h_edu_cess() {
		return ref_actual_h_edu_cess;
	}
	public void setRef_actual_h_edu_cess(String ref_actual_h_edu_cess) {
		this.ref_actual_h_edu_cess = ref_actual_h_edu_cess;
	}
	public String getRef_actual_tds() {
		return ref_actual_tds;
	}
	public void setRef_actual_tds(String ref_actual_tds) {
		this.ref_actual_tds = ref_actual_tds;
	}
	public String getRef_actual_tot_amt() {
		return ref_actual_tot_amt;
	}
	public void setRef_actual_tot_amt(String ref_actual_tot_amt) {
		this.ref_actual_tot_amt = ref_actual_tot_amt;
	}
	public String getRef_actual_dd_cash_chq_flg() {
		return ref_actual_dd_cash_chq_flg;
	}
	public void setRef_actual_dd_cash_chq_flg(String ref_actual_dd_cash_chq_flg) {
		this.ref_actual_dd_cash_chq_flg = ref_actual_dd_cash_chq_flg;
	}
	public String getRef_actual_inst_no() {
		return ref_actual_inst_no;
	}
	public void setRef_actual_inst_no(String ref_actual_inst_no) {
		this.ref_actual_inst_no = ref_actual_inst_no;
	}
	public Date getRef_actual_inst_date() {
		return ref_actual_inst_date;
	}
	public void setRef_actual_inst_date(Date ref_actual_inst_date) {
		this.ref_actual_inst_date = ref_actual_inst_date;
	}
	public String getRef_refund_amt() {
		return ref_refund_amt;
	}
	public void setRef_refund_amt(String ref_refund_amt) {
		this.ref_refund_amt = ref_refund_amt;
	}
	public String getRef_refund_st() {
		return ref_refund_st;
	}
	public void setRef_refund_st(String ref_refund_st) {
		this.ref_refund_st = ref_refund_st;
	}
	public String getRef_refund_edu_cess() {
		return ref_refund_edu_cess;
	}
	public void setRef_refund_edu_cess(String ref_refund_edu_cess) {
		this.ref_refund_edu_cess = ref_refund_edu_cess;
	}
	public String getRef_refund_h_edu_cess() {
		return ref_refund_h_edu_cess;
	}
	public void setRef_refund_h_edu_cess(String ref_refund_h_edu_cess) {
		this.ref_refund_h_edu_cess = ref_refund_h_edu_cess;
	}
	public String getRef_refund_tds() {
		return ref_refund_tds;
	}
	public void setRef_refund_tds(String ref_refund_tds) {
		this.ref_refund_tds = ref_refund_tds;
	}
	public String getRef_refund_tot_amt() {
		return ref_refund_tot_amt;
	}
	public void setRef_refund_tot_amt(String ref_refund_tot_amt) {
		this.ref_refund_tot_amt = ref_refund_tot_amt;
	}
	public String getRef_refund_dd_cash_chq_flg() {
		return ref_refund_dd_cash_chq_flg;
	}
	public void setRef_refund_dd_cash_chq_flg(String ref_refund_dd_cash_chq_flg) {
		this.ref_refund_dd_cash_chq_flg = ref_refund_dd_cash_chq_flg;
	}
	public String getRef_refund_inst_no() {
		return ref_refund_inst_no;
	}
	public void setRef_refund_inst_no(String ref_refund_inst_no) {
		this.ref_refund_inst_no = ref_refund_inst_no;
	}
	public Date getRef_refund_inst_date() {
		return ref_refund_inst_date;
	}
	public void setRef_refund_inst_date(Date ref_refund_inst_date) {
		this.ref_refund_inst_date = ref_refund_inst_date;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getAgent_customer_id() {
		return agent_customer_id;
	}
	public void setAgent_customer_id(String agent_customer_id) {
		this.agent_customer_id = agent_customer_id;
	}
	public String getBill_to_party_id() {
		return bill_to_party_id;
	}
	public void setBill_to_party_id(String bill_to_party_id) {
		this.bill_to_party_id = bill_to_party_id;
	}
	public String getService_code() {
		return service_code;
	}
	public void setService_code(String service_code) {
		this.service_code = service_code;
	}
	public String getSub_service_code() {
		return sub_service_code;
	}
	public void setSub_service_code(String sub_service_code) {
		this.sub_service_code = sub_service_code;
	}
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getType_of_transaction() {
		return type_of_transaction;
	}
	public void setType_of_transaction(String type_of_transaction) {
		this.type_of_transaction = type_of_transaction;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getPayment_flag() {
		return payment_flag;
	}
	public void setPayment_flag(String payment_flag) {
		this.payment_flag = payment_flag;
	}
	public String getRef_endorsement_date_s() {
		this.ref_endorsement_date_s = ModelUtil.dateYYYYToString(ref_endorsement_date);
		return ref_endorsement_date_s;
	}
	public void setRef_endorsement_date_s(String ref_endorsement_date_s) {
		this.ref_endorsement_date_s = ref_endorsement_date_s;
		this.ref_endorsement_date = ModelUtil.stringToDateYYYY(ref_endorsement_date_s);
	}
	public String getRef_refund_date_s() {
		this.ref_refund_date_s = ModelUtil.dateTimeYYYYToString(ref_refund_date);
		return ref_refund_date_s;
	}
	public void setRef_refund_date_s(String ref_refund_date_s) {
		this.ref_refund_date_s = ref_refund_date_s;
		this.ref_refund_date = ModelUtil.stringToDateTimeYYYY(ref_refund_date_s);
	}
	public String getRef_assess_inst_date_s() {
		this.ref_assess_inst_date_s = ModelUtil.dateTimeYYYYToString(ref_assess_inst_date);
		return ref_assess_inst_date_s;
	}
	public void setRef_assess_inst_date_s(String ref_assess_inst_date_s) {
		this.ref_assess_inst_date_s = ref_assess_inst_date_s;
		this.ref_assess_inst_date =  ModelUtil.stringToDateTimeYYYY(ref_assess_inst_date_s);
	}
	public String getRef_actual_inst_date_s() {
		this.ref_actual_inst_date_s = ModelUtil.dateTimeYYYYToString(ref_actual_inst_date);
		return ref_actual_inst_date_s;
	}
	public void setRef_actual_inst_date_s(String ref_actual_inst_date_s) {
		this.ref_actual_inst_date_s = ref_actual_inst_date_s;
		this.ref_actual_inst_date = ModelUtil.stringToDateTimeYYYY(ref_actual_inst_date_s);
	}
	public String getRef_refund_inst_date_s() {
		this.ref_refund_inst_date_s = ModelUtil.dateTimeYYYYToString(ref_refund_inst_date);
		return ref_refund_inst_date_s;
	}
	public void setRef_refund_inst_date_s(String ref_refund_inst_date_s) {
		this.ref_refund_inst_date_s = ref_refund_inst_date_s;
		this.ref_refund_inst_date = ModelUtil.stringToDateTimeYYYY(ref_refund_inst_date_s);
	} 
	public String getAppl_name_desc() {
		if(this.appl_name != null)
		{
			if(this.appl_name.equals("IA_EA"))
				return "Import/Export Application";
			if(this.appl_name.equals("REQCOC"))
				return "Wharfage Charges";
		}
		return appl_name_desc;
	}
	public void setAppl_name_desc(String appl_name_desc) {
		this.appl_name_desc = appl_name_desc;
	}
	public String getAppl_type_desc() {
		if(this.appl_type != null)
		{
			if(this.appl_type.equals("I"))
				return "Import";
			if(this.appl_type.equals("E"))
				return "Export";
			if(this.appl_type.equals("T"))
				return "Transhipment";
		}
		return appl_type_desc;
	}
	public void setAppl_type_desc(String appl_type_desc) {
		this.appl_type_desc = appl_type_desc;
	}
	public String getLocation_type_name() {
		if(this.locationType != null)
			return this.locationType.getDescript();
		return location_type_name;
	}
	public void setLocation_type_name(String location_type_name) {
		this.location_type_name = location_type_name;
	}
	public String getCargo_cont_type_name() {
		if(this.cargoContainerType != null)
			return this.cargoContainerType.getDescript();
		return cargo_cont_type_name;
	}
	public void setCargo_cont_type_name(String cargo_cont_type_name) {
		this.cargo_cont_type_name = cargo_cont_type_name;
	}
	public String getPayment_mode_desc() {
		if(this.payment != null)
			return this.payment.getDescript();
		return payment_mode_desc;
	}
	public void setPayment_mode_desc(String payment_mode_desc) {
		this.payment_mode_desc = payment_mode_desc;
	}
	public String getAgent_customer_name() {
		if(this.agentCustomer != null)
			return this.agentCustomer.getAgent_nm();
		return agent_customer_name;
	}
	public void setAgent_customer_name(String agent_customer_name) {
		this.agent_customer_name = agent_customer_name;
	}
	public String getBill_to_party_name() {
		if(this.billToParty != null)
			return this.billToParty.getAgent_nm();
		return bill_to_party_name;
	}
	public void setBill_to_party_name(String bill_to_party_name) {
		this.bill_to_party_name = bill_to_party_name;
	}
	public String getService_code_name() {
		return service_code_name;
	}
	public void setService_code_name(String service_code_name) {
		this.service_code_name = service_code_name;
	}
	public String getStatus_flag_desc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			if(this.status_flag.equals("S"))
				return "Submit";
		}
		return status_flag_desc;
	}
	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}
	public String getPayment_flag_desc() {
		return payment_flag_desc;
	}
	public void setPayment_flag_desc(String payment_flag_desc) {
		this.payment_flag_desc = payment_flag_desc;
	}
	public PortAssessmentLocationTypeViewEBean getLocationType() {
		return locationType;
	}
	public void setLocationType(PortAssessmentLocationTypeViewEBean locationType) {
		this.locationType = locationType;
	}
	public PortAssessmentCargoContainerViewEBean getCargoContainerType() {
		return cargoContainerType;
	}
	public void setCargoContainerType(
			PortAssessmentCargoContainerViewEBean cargoContainerType) {
		this.cargoContainerType = cargoContainerType;
	}
	public PortAssessmentPaymentModeViewEBean getPayment() {
		return payment;
	}
	public void setPayment(PortAssessmentPaymentModeViewEBean payment) {
		this.payment = payment;
	}
	public AgentRegistrationEBean getAgentCustomer() {
		return agentCustomer;
	}
	public void setAgentCustomer(AgentRegistrationEBean agentCustomer) {
		this.agentCustomer = agentCustomer;
	}
	public AgentRegistrationEBean getBillToParty() {
		return billToParty;
	}
	public void setBillToParty(AgentRegistrationEBean billToParty) {
		this.billToParty = billToParty;
	}
	public List<WharfageEndorsementAssDetailEBean> getAssessmentDetail() {
		return assessmentDetail;
	}
	public void setAssessmentDetail(
			List<WharfageEndorsementAssDetailEBean> assessmentDetail) {
		this.assessmentDetail = assessmentDetail;
	}
	public List<WharfageEndorsementActualDetailEBean> getActualDetail() {
		return actualDetail;
	}
	public void setActualDetail(
			List<WharfageEndorsementActualDetailEBean> actualDetail) {
		this.actualDetail = actualDetail;
	}
	public String getAssess_qty() {
		return assess_qty;
	}
	public void setAssess_qty(String assess_qty) {
		this.assess_qty = assess_qty;
	}
	public String getActual_qty() {
		return actual_qty;
	}
	public void setActual_qty(String actual_qty) {
		this.actual_qty = actual_qty;
	}
	public String getCfs_no() {
		return cfs_no;
	}
	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}
	public String getCfs_date_s() {
		return cfs_date_s;
	}
	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date_s = cfs_date_s;
	}
	public String getConsignee() {
		return consignee;
	}
	public void setConsignee(String consignee) {
		this.consignee = consignee;
	}
	public String getOrigin_dest() {
		return origin_dest;
	}
	public void setOrigin_dest(String origin_dest) {
		this.origin_dest = origin_dest;
	}
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public String getIgm_dt_s() {
		return igm_dt_s;
	}
	public void setIgm_dt_s(String igm_dt_s) {
		this.igm_dt_s = igm_dt_s;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public String getSb_dt_s() {
		return sb_dt_s;
	}
	public void setSb_dt_s(String sb_dt_s) {
		this.sb_dt_s = sb_dt_s;
	}
	public String getForeign_coastal() {
		return foreign_coastal;
	}
	public void setForeign_coastal(String foreign_coastal) {
		this.foreign_coastal = foreign_coastal;
	}
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	public String getShip_store_flag() {
		return ship_store_flag;
	}
	public void setShip_store_flag(String ship_store_flag) {
		this.ship_store_flag = ship_store_flag;
	}
	public String getRefund_qty_tons() {
		return refund_qty_tons;
	}
	public void setRefund_qty_tons(String refund_qty_tons) {
		this.refund_qty_tons = refund_qty_tons;
	}
	public String getRefund_quantity_uom() {
		return refund_quantity_uom;
	}
	public void setRefund_quantity_uom(String refund_quantity_uom) {
		this.refund_quantity_uom = refund_quantity_uom;
	}
	public String getRefund_quantityUomDesc() {
		return refund_quantityUomDesc;
	}
	public void setRefund_quantityUomDesc(String refund_quantityUomDesc) {
		this.refund_quantityUomDesc = refund_quantityUomDesc;
	}
	public String getRefund_assess_rate() {
		return refund_assess_rate;
	}
	public void setRefund_assess_rate(String refund_assess_rate) {
		this.refund_assess_rate = refund_assess_rate;
	}
	public String getRefund_amount() {
		return refund_amount;
	}
	public void setRefund_amount(String refund_amount) {
		this.refund_amount = refund_amount;
	}
	public String getRefund_quantity_weight() {
		return refund_quantity_weight;
	}
	public void setRefund_quantity_weight(String refund_quantity_weight) {
		this.refund_quantity_weight = refund_quantity_weight;
	}
	public String getRefund_fob_cif() {
		return refund_fob_cif;
	}
	public void setRefund_fob_cif(String refund_fob_cif) {
		this.refund_fob_cif = refund_fob_cif;
	}
	public String getRefund_rate() {
		return refund_rate;
	}
	public void setRefund_rate(String refund_rate) {
		this.refund_rate = refund_rate;
	}
	public String getAss_st_inc_cess() {
		return ass_st_inc_cess;
	}
	public void setAss_st_inc_cess(String ass_st_inc_cess) {
		this.ass_st_inc_cess = ass_st_inc_cess;
	}
	public String getAct_st_inc_cess() {
		return act_st_inc_cess;
	}
	public void setAct_st_inc_cess(String act_st_inc_cess) {
		this.act_st_inc_cess = act_st_inc_cess;
	}
	public String getRef_st_inc_cess() {
		return ref_st_inc_cess;
	}
	public void setRef_st_inc_cess(String ref_st_inc_cess) {
		this.ref_st_inc_cess = ref_st_inc_cess;
	}
	public String getAss_total() {
		return ass_total;
	}
	public void setAss_total(String ass_total) {
		this.ass_total = ass_total;
	}
	public String getAct_total() {
		return act_total;
	}
	public void setAct_total(String act_total) {
		this.act_total = act_total;
	}
	public String getRef_total() {
		return ref_total;
	}
	public void setRef_total(String ref_total) {
		this.ref_total = ref_total;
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
	public String getReqcoc_document_number() {
		return reqcoc_document_number;
	}
	public void setReqcoc_document_number(String reqcoc_document_number) {
		this.reqcoc_document_number = reqcoc_document_number;
	}
	
	//Getter and Setter Methods
	
	
}
