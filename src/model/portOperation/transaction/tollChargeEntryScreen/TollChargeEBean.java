package model.portOperation.transaction.tollChargeEntryScreen;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@Table(name = "PO_T_TOLL_TR")
public class TollChargeEBean implements Serializable,IAuditEBean {
	
	private static final long serialVersionUID = 1L;
	@Id
	private String toll_document_number;
	private String toll_received_from;
	private String contact_no;
	
	private String toll_category;
	@Transient
	private String toll_category_desc;
	
	private String toll_type_id;
	@Transient
	private String toll_type_id_desc;
	
	private String operation_code; 
	@Transient
	private String operation_code_desc;
	
	private String vehicle_no;
	
	
	private String vehicle_type;
	@Transient
	private String vehicle_type_desc;
	
	private String vehicle_agent;
	
	private String party_code;
	@Transient
	private String party_code_desc;
	
	
	private String reg_no;
	
	private String toll_area_id;
	@Transient
	private String toll_area_id_desc;
	
	private String visit_purpose;
	private String toll_policy_term;
	@Temporal(TemporalType.TIMESTAMP)
	private Date toll_date;
	@Transient
	private String toll_date_s;
	private String toll_assess_number;
	@Temporal(TemporalType.TIMESTAMP)
	private Date toll_assess_date;
	@Transient
	private String toll_assess_date_s;
	private String toll_fees;
	private String permit_no;
	private String toll_assess_amt; // Priyanka Added
	@Transient
	private String permit_no_desc;
	private String status_flag;
	private String zone_id;
	
	 
    String created_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date created_on;
  	String modified_by;
  	@Temporal(TemporalType.TIMESTAMP)
  	private Date modified_on;
  	
  	
  	
  	
  	
	public String getToll_document_number() {
		return toll_document_number;
	}

	public void setToll_document_number(String toll_document_number) {
		this.toll_document_number = toll_document_number;
	}

	public String getToll_received_from() {
		return toll_received_from;
	}

	public void setToll_received_from(String toll_received_from) {
		this.toll_received_from = toll_received_from;
	}

	public String getContact_no() {
		return contact_no;
	}

	public void setContact_no(String contact_no) {
		this.contact_no = contact_no;
	}

	public String getToll_category() {
		return toll_category;
	}

	public void setToll_category(String toll_category) {
		this.toll_category = toll_category;
	}

	public String getToll_type_id() {
		return toll_type_id;
	}

	public void setToll_type_id(String toll_type_id) {
		this.toll_type_id = toll_type_id;
	}

	public String getOperation_code() {
		return operation_code;
	}

	public void setOperation_code(String operation_code) {
		this.operation_code = operation_code;
	}

	public String getVehicle_no() {
		return vehicle_no;
	}

	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}

	public String getVehicle_type() {
		return vehicle_type;
	}

	public void setVehicle_type(String vehicle_type) {
		this.vehicle_type = vehicle_type;
	}

	public String getVehicle_agent() {
		return vehicle_agent;
	}

	public void setVehicle_agent(String vehicle_agent) {
		this.vehicle_agent = vehicle_agent;
	}

	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}

	public String getReg_no() {
		return reg_no;
	}

	public void setReg_no(String reg_no) {
		this.reg_no = reg_no;
	}

	public String getToll_area_id() {
		return toll_area_id;
	}

	public void setToll_area_id(String toll_area_id) {
		this.toll_area_id = toll_area_id;
	}

	public String getVisit_purpose() {
		return visit_purpose;
	}

	public void setVisit_purpose(String visit_purpose) {
		this.visit_purpose = visit_purpose;
	}

	public String getToll_policy_term() {
		return toll_policy_term;
	}

	public void setToll_policy_term(String toll_policy_term) {
		this.toll_policy_term = toll_policy_term;
	}

	public Date getToll_date() {
		return toll_date;
	}

	public void setToll_date(Date toll_date) {
		this.toll_date = toll_date;
	}

	public String getToll_date_s() {
			toll_date_s=ModelUtil.dateTimeYYYYToString(this.toll_date);
			return toll_date_s;
	}

	public void setToll_date_s(String toll_date_s) {
		this.toll_date=ModelUtil.stringToDateTimeYYYY(toll_date_s);
		this.toll_date_s = toll_date_s;
	}

	public String getToll_assess_number() {
		return toll_assess_number;
	}

	public void setToll_assess_number(String toll_assess_number) {
		this.toll_assess_number = toll_assess_number;
	}

	public Date getToll_assess_date() {
		return toll_assess_date;
	}

	public void setToll_assess_date(Date toll_assess_date) {
		this.toll_assess_date = toll_assess_date;
	}

	public String getToll_assess_date_s() {
		toll_assess_date_s=ModelUtil.dateTimeYYYYToString(this.toll_assess_date);
		return toll_assess_date_s;
	}

	public void setToll_assess_date_s(String toll_assess_date_s) {
		this.toll_assess_date=ModelUtil.stringToDateTimeYYYY(toll_assess_date_s);
		this.toll_assess_date_s = toll_assess_date_s;
	}

	public String getToll_fees() {
		return toll_fees;
	}

	public void setToll_fees(String toll_fees) {
		this.toll_fees = toll_fees;
	}

	public String getPermit_no() {
		return permit_no;
	}

	public void setPermit_no(String permit_no) {
		this.permit_no = permit_no;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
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

	public String getToll_category_desc() {
		return toll_category_desc;
	}

	public void setToll_category_desc(String toll_category_desc) {
		this.toll_category_desc = toll_category_desc;
	}

	public String getToll_type_id_desc() {
		return toll_type_id_desc;
	}

	public void setToll_type_id_desc(String toll_type_id_desc) {
		this.toll_type_id_desc = toll_type_id_desc;
	}

	public String getOperation_code_desc() {
		return operation_code_desc;
	}

	public void setOperation_code_desc(String operation_code_desc) {
		this.operation_code_desc = operation_code_desc;
	}

	public String getVehicle_type_desc() {
		return vehicle_type_desc;
	}

	public void setVehicle_type_desc(String vehicle_type_desc) {
		this.vehicle_type_desc = vehicle_type_desc;
	}

	public String getParty_code_desc() {
		return party_code_desc;
	}

	public void setParty_code_desc(String party_code_desc) {
		this.party_code_desc = party_code_desc;
	}

	public String getToll_area_id_desc() {
		return toll_area_id_desc;
	}

	public void setToll_area_id_desc(String toll_area_id_desc) {
		this.toll_area_id_desc = toll_area_id_desc;
	}

	public String getPermit_no_desc() {
		return permit_no_desc;
	}

	public void setPermit_no_desc(String permit_no_desc) {
		this.permit_no_desc = permit_no_desc;
	}

	public String getToll_assess_amt() {
		return toll_assess_amt;
	}

	public void setToll_assess_amt(String toll_assess_amt) {
		this.toll_assess_amt = toll_assess_amt;
	}
	

}