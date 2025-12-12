package model.portOperation.transaction.assessment;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.portOperation.transaction.gateIn.GateInEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;

@Entity
@IdClass(PortAssessmentHeaderPK.class)
@Table(name="PO_TH_ASSESSMENT")
public class PortAssessmentHeaderEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String ref_assessment_no; 
	@Id private String ref_cfs_no;
	
	private Date ref_assessment_date; 
	@Transient private String ref_assessment_date_s; 
	
	
	private String ref_cfs_amend_no;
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
	private String penality_amt;
	
	private Date ref_assess_inst_date;
	@Transient private String ref_assess_inst_date_s;
	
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
	private Date created_on;
	
	private String modified_by;
	private Date modified_on;
	
	private String status_flag;
	@Transient private String status_flag_desc;
	
	private String endorsed_flag;
	@Transient private String endorsed_flag_desc;
	
	
	@OneToMany(mappedBy="assessmentHeader",cascade=CascadeType.ALL)
    private List<PortAssessmentDetailEBean> assessmentDetail;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_customer_id", insertable = false, updatable = false)
	private AgentRegistrationEBean agentCustomer;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "bill_to_party_id", insertable = false, updatable = false)
	private AgentRegistrationEBean billToParty;
	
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
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumns
	(
	  {
	 	@JoinColumn(name="ref_assessment_no",referencedColumnName="ref_assessment_no",insertable=false, updatable=false),
	 	@JoinColumn(name="ref_cfs_no",referencedColumnName="ref_cfs_no",insertable=false, updatable=false)
	  }
	)
	@Transient private WharfageChargesCargoEBean wharf;
	
	public String getRef_assessment_no() {
		return ref_assessment_no;
	}
	public void setRef_assessment_no(String ref_assessment_no) {
		this.ref_assessment_no = ref_assessment_no;
	}
	public Date getRef_assessment_date() {
		return ref_assessment_date;
	}
	public void setRef_assessment_date(Date ref_assessment_date) {
		this.ref_assessment_date = ref_assessment_date;
	}
	public String getRef_assessment_date_s() {
		ref_assessment_date_s=ModelUtil.dateTimeYYYYToString(this.ref_assessment_date);
		return ref_assessment_date_s;
	}
	public void setRef_assessment_date_s(String ref_assessment_date_s) {
		this.ref_assessment_date_s = ref_assessment_date_s;
		this.ref_assessment_date=ModelUtil.stringToDateTimeYYYY(ref_assessment_date_s);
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
	public String getRef_assess_inst_date_s() {
		ref_assess_inst_date_s=ModelUtil.dateYYYYToString(this.ref_assess_inst_date);
		return ref_assess_inst_date_s;
	}
	public void setRef_assess_inst_date_s(String ref_assess_inst_date_s) {
		this.ref_assess_inst_date_s = ref_assess_inst_date_s;
		this.ref_assess_inst_date=ModelUtil.stringToDateYYYY(ref_assess_inst_date_s);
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
	public String getEndorsed_flag() {
		return endorsed_flag;
	}
	public void setEndorsed_flag(String endorsed_flag) {
		this.endorsed_flag = endorsed_flag;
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
	public String getEndorsed_flag_desc() {
		return endorsed_flag_desc;
	}
	public void setEndorsed_flag_desc(String endorsed_flag_desc) {
		this.endorsed_flag_desc = endorsed_flag_desc;
	}
	public List<PortAssessmentDetailEBean> getAssessmentDetail() {
		return assessmentDetail;
	}
	public void setAssessmentDetail(List<PortAssessmentDetailEBean> assessmentDetail) {
		this.assessmentDetail = assessmentDetail;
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
	public String getPayment_mode_desc() {
		if(this.payment != null)
			return this.payment.getDescript();
		return payment_mode_desc;
	}
	public void setPayment_mode_desc(String payment_mode_desc) {
		this.payment_mode_desc = payment_mode_desc;
	}
	public PortAssessmentPaymentModeViewEBean getPayment() {
		return payment;
	}
	public void setPayment(PortAssessmentPaymentModeViewEBean payment) {
		this.payment = payment;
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
	public String getService_code_name() {
		return service_code_name;
	}
	public void setService_code_name(String service_code_name) {
		this.service_code_name = service_code_name;
	}
	public String getPenality_amt() {
		return penality_amt;
	}
	public void setPenality_amt(String penality_amt) {
		this.penality_amt = penality_amt;
	}
	public WharfageChargesCargoEBean getWharf() {
		return wharf;
	}
	public void setWharf(WharfageChargesCargoEBean wharf) {
		this.wharf = wharf;
	}
}