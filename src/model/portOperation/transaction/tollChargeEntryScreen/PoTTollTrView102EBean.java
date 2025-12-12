package model.portOperation.transaction.tollChargeEntryScreen;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name = "PO_T_TOLL_TR_VW102")
public class PoTTollTrView102EBean implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	private String toll_document_number;
	private String toll_received_from;
	private String vehicle_no;
	private String vehicle_type;
	private String vehicle_agent;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date toll_date;
	@Transient
	private String toll_date_s;
	
	private String toll_category;
	private String toll_type_id;
	private String operation;
	private String toll_area_id;
	private String status_flag;
	private String party;
	private String visit_purpose;
	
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
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public String getToll_area_id() {
		return toll_area_id;
	}
	public void setToll_area_id(String toll_area_id) {
		this.toll_area_id = toll_area_id;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getParty() {
		return party;
	}
	public void setParty(String party) {
		this.party = party;
	}
	public String getVisit_purpose() {
		return visit_purpose;
	}
	public void setVisit_purpose(String visit_purpose) {
		this.visit_purpose = visit_purpose;
	}
	
	
}
