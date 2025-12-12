package model.portOperation.transaction.assessment;

import java.io.Serializable;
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
import model.util.IAuditEBean;

@Entity
@IdClass(ConfirmationAdvAssChargesHeaderPK.class)
@Table(name="PO_TH_CNFASC_PCS")
public class ConfirmationAdvAssChargesHeaderEBean implements IAuditEBean,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String cnfasc_document_number;
	@Id private String cnfasc_amendment_number;
	private String record_type;
	private String vcn;
	private String port_assessment_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date assessment_date; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date valid_till_dt; 
	
	private String service_category; 
	private String currency_code;
	private String exchange_rate;
	private String agency_type_code;
	private String agency_code; 
	private String ie_code;
	private String line_mlo_code;
	private String gross_total;
	private String rebate;
	private String tot_service_tax;
	private String education_cess;
	private String h_education_cess;
	private String oth_taxes;
	private String tot_payable_inr;
	private String applicable_tds_percent;
	private String applicable_tds;
	private String net_payable;
	private String port_bank_micr_cd;
	private String port_bank_ifsc_cd;
	private String port_bank_acc_no;
	private String pd_account_no; 
	private String pd_balance_position;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	
	private String status_flag;
	private String cnfasc_closure;
	private String cnfasc_activity;
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String zone_id;
	
	private String document_no; 
	private String common_ref_no; 

	// Cargo Detail
	@OneToMany(mappedBy="cnfHeader",cascade=CascadeType.ALL)
    private List<ConfirmationAdvAssChargesCargoDetailEBean> cargoList;
	
	public String getCnfasc_document_number() {
		return cnfasc_document_number;
	}

	public void setCnfasc_document_number(String cnfasc_document_number) {
		this.cnfasc_document_number = cnfasc_document_number;
	}

	public String getCnfasc_amendment_number() {
		return cnfasc_amendment_number;
	}

	public void setCnfasc_amendment_number(String cnfasc_amendment_number) {
		this.cnfasc_amendment_number = cnfasc_amendment_number;
	}

	public String getRecord_type() {
		return record_type;
	}

	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getPort_assessment_no() {
		return port_assessment_no;
	}

	public void setPort_assessment_no(String port_assessment_no) {
		this.port_assessment_no = port_assessment_no;
	}

	public Date getAssessment_date() {
		return assessment_date;
	}

	public void setAssessment_date(Date assessment_date) {
		this.assessment_date = assessment_date;
	}

	public Date getValid_till_dt() {
		return valid_till_dt;
	}

	public void setValid_till_dt(Date valid_till_dt) {
		this.valid_till_dt = valid_till_dt;
	}

	public String getService_category() {
		return service_category;
	}

	public void setService_category(String service_category) {
		this.service_category = service_category;
	}

	public String getCurrency_code() {
		return currency_code;
	}

	public void setCurrency_code(String currency_code) {
		this.currency_code = currency_code;
	}

	public String getExchange_rate() {
		return exchange_rate;
	}

	public void setExchange_rate(String exchange_rate) {
		this.exchange_rate = exchange_rate;
	}

	public String getAgency_type_code() {
		return agency_type_code;
	}

	public void setAgency_type_code(String agency_type_code) {
		this.agency_type_code = agency_type_code;
	}

	public String getAgency_code() {
		return agency_code;
	}

	public void setAgency_code(String agency_code) {
		this.agency_code = agency_code;
	}

	public String getIe_code() {
		return ie_code;
	}

	public void setIe_code(String ie_code) {
		this.ie_code = ie_code;
	}

	public String getLine_mlo_code() {
		return line_mlo_code;
	}

	public void setLine_mlo_code(String line_mlo_code) {
		this.line_mlo_code = line_mlo_code;
	}

	public String getGross_total() {
		return gross_total;
	}

	public void setGross_total(String gross_total) {
		this.gross_total = gross_total;
	}

	public String getRebate() {
		return rebate;
	}

	public void setRebate(String rebate) {
		this.rebate = rebate;
	}

	public String getTot_service_tax() {
		return tot_service_tax;
	}

	public void setTot_service_tax(String tot_service_tax) {
		this.tot_service_tax = tot_service_tax;
	}

	public String getEducation_cess() {
		return education_cess;
	}

	public void setEducation_cess(String education_cess) {
		this.education_cess = education_cess;
	}

	public String getH_education_cess() {
		return h_education_cess;
	}

	public void setH_education_cess(String h_education_cess) {
		this.h_education_cess = h_education_cess;
	}

	public String getOth_taxes() {
		return oth_taxes;
	}

	public void setOth_taxes(String oth_taxes) {
		this.oth_taxes = oth_taxes;
	}

	public String getTot_payable_inr() {
		return tot_payable_inr;
	}

	public void setTot_payable_inr(String tot_payable_inr) {
		this.tot_payable_inr = tot_payable_inr;
	}

	public String getApplicable_tds_percent() {
		return applicable_tds_percent;
	}

	public void setApplicable_tds_percent(String applicable_tds_percent) {
		this.applicable_tds_percent = applicable_tds_percent;
	}

	public String getApplicable_tds() {
		return applicable_tds;
	}

	public void setApplicable_tds(String applicable_tds) {
		this.applicable_tds = applicable_tds;
	}

	public String getNet_payable() {
		return net_payable;
	}

	public void setNet_payable(String net_payable) {
		this.net_payable = net_payable;
	}

	public String getPort_bank_micr_cd() {
		return port_bank_micr_cd;
	}

	public void setPort_bank_micr_cd(String port_bank_micr_cd) {
		this.port_bank_micr_cd = port_bank_micr_cd;
	}

	public String getPort_bank_ifsc_cd() {
		return port_bank_ifsc_cd;
	}

	public void setPort_bank_ifsc_cd(String port_bank_ifsc_cd) {
		this.port_bank_ifsc_cd = port_bank_ifsc_cd;
	}

	public String getPort_bank_acc_no() {
		return port_bank_acc_no;
	}

	public void setPort_bank_acc_no(String port_bank_acc_no) {
		this.port_bank_acc_no = port_bank_acc_no;
	}

	public String getPd_account_no() {
		return pd_account_no;
	}

	public void setPd_account_no(String pd_account_no) {
		this.pd_account_no = pd_account_no;
	}

	public String getPd_balance_position() {
		return pd_balance_position;
	}

	public void setPd_balance_position(String pd_balance_position) {
		this.pd_balance_position = pd_balance_position;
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

	public String getCnfasc_closure() {
		return cnfasc_closure;
	}

	public void setCnfasc_closure(String cnfasc_closure) {
		this.cnfasc_closure = cnfasc_closure;
	}

	public String getCnfasc_activity() {
		return cnfasc_activity;
	}

	public void setCnfasc_activity(String cnfasc_activity) {
		this.cnfasc_activity = cnfasc_activity;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public List<ConfirmationAdvAssChargesCargoDetailEBean> getCargoList() {
		return cargoList;
	}

	public void setCargoList(
			List<ConfirmationAdvAssChargesCargoDetailEBean> cargoList) {
		this.cargoList = cargoList;
	}

	public String getDocument_no() {
		return document_no;
	}

	public void setDocument_no(String document_no) {
		this.document_no = document_no;
	}

	public String getCommon_ref_no() {
		return common_ref_no;
	}

	public void setCommon_ref_no(String common_ref_no) {
		this.common_ref_no = common_ref_no;
	}
}
