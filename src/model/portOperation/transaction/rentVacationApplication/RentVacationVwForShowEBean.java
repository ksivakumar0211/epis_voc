package model.portOperation.transaction.rentVacationApplication;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@IdClass(RentVacationApplicationPK.class)
@Table(name="PO_T_RENT_VAC_TR_VW94")
public class RentVacationVwForShowEBean  implements  Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String rent_vac_document_no; 
	@Id private String rent_vac_amend_no; 
	
	private String application_no; 
	private String applicant_name; 
	private String party_name; 
	private String status_flag_desc; 
	private String allotment_order_no; 
	private String vacation_flag; 
	private String status_flag;
	
	@Temporal(TemporalType.DATE)
	private Date application_date; 
	@Transient private String application_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date allotment_order_date; 
	@Transient private String allotment_order_date_s;
	
	@Temporal(TemporalType.DATE)
	private Date vacation_on; 
	@Transient private String vacation_on_s;
	
	
	public String getRent_vac_document_no() {
		return rent_vac_document_no;
	}
	public void setRent_vac_document_no(String rent_vac_document_no) {
		this.rent_vac_document_no = rent_vac_document_no;
	}
	public String getRent_vac_amend_no() {
		return rent_vac_amend_no;
	}
	public void setRent_vac_amend_no(String rent_vac_amend_no) {
		this.rent_vac_amend_no = rent_vac_amend_no;
	}
	public String getApplication_no() {
		return application_no;
	}
	public void setApplication_no(String application_no) {
		this.application_no = application_no;
	}
	public String getApplicant_name() {
		return applicant_name;
	}
	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getStatus_flag_desc() {
		return status_flag_desc;
	}
	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public String getVacation_flag() {
		return vacation_flag;
	}
	public void setVacation_flag(String vacation_flag) {
		this.vacation_flag = vacation_flag;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getApplication_date_s() {
		application_date_s=ModelUtil.dateYYYYToString(this.application_date);
		return application_date_s;
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date=ModelUtil.stringToDateYYYY(application_date_s);
	}
	public Date getAllotment_order_date() {
		return allotment_order_date;
	}
	public void setAllotment_order_date(Date allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}
	public String getAllotment_order_date_s() {
		allotment_order_date_s=ModelUtil.dateYYYYToString(this.allotment_order_date);
		return allotment_order_date_s;
	}
	public void setAllotment_order_date_s(String allotment_order_date_s) {
		this.allotment_order_date_s = allotment_order_date_s;
		this.allotment_order_date=ModelUtil.stringToDateYYYY(allotment_order_date_s);
	}
	public Date getVacation_on() {
		return vacation_on;
	}
	public void setVacation_on(Date vacation_on) {
		this.vacation_on = vacation_on;
	}
	public String getVacation_on_s() {
		vacation_on_s=ModelUtil.dateYYYYToString(this.vacation_on);
		return vacation_on_s;
	}
	public void setVacation_on_s(String vacation_on_s) {
		this.vacation_on_s = vacation_on_s;
		this.vacation_on=ModelUtil.stringToDateYYYY(vacation_on_s);
	}

}
