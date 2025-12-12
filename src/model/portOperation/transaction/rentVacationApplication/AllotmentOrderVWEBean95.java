package model.portOperation.transaction.rentVacationApplication;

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
@Table(name="ALLOTMENT_ORDER_VW95")
public class AllotmentOrderVWEBean95 implements  Serializable {

	private static final long serialVersionUID = 1L;

//	@Id private String allotment_order_no; // Commented by priyanka for resolving error
	@Id private String rent_req_document_no; // Added by priyanka for resolving error
	
	private String quantity; // Added by priyanka
	
	@Temporal(TemporalType.DATE) private Date allotment_order_date;//Date
	@Transient private String allotment_order_date_s;
	
	private String applicant_name;
	private String application_no;
	
	@Temporal(TemporalType.DATE) private Date application_date;//Date
	
	private String party_code;
	private String party_name;
	
	//@Temporal(TemporalType.DATE) private Date rent_start_date;//Date // Commented by Soumita as the data type is changed.
	
	private String rent_start_date;// Added by Soumita on 15.05.2013 due to change in data type.
	@Temporal(TemporalType.DATE) private Date rent_end_date;//Date
	
	private String dangerous_category_type;
	private String company_name;
	private String rent_req_amend_no;
	private String allotment_order_no;
	
	/*Getter Setters Start*/
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public Date getAllotment_order_date() {
		return allotment_order_date;
	}
	public void setAllotment_order_date(Date allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}
	public String getAllotment_order_date_s() {
		return ModelUtil.dateYYYYToString(allotment_order_date);
	}
	public void setAllotment_order_date_s(String allotment_order_date_s) {
		this.allotment_order_date_s = allotment_order_date_s;
		this.allotment_order_date = ModelUtil.stringToDateYYYY(allotment_order_date_s);
	}
	public String getApplicant_name() {
		return applicant_name;
	}
	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}
	public String getApplication_no() {
		return application_no;
	}
	public void setApplication_no(String application_no) {
		this.application_no = application_no;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getRent_start_date() {
		return rent_start_date;
	}
	public void setRent_start_date(String rent_start_date) {
		this.rent_start_date = rent_start_date;
	}
	public Date getRent_end_date() {
		return rent_end_date;
	}
	public void setRent_end_date(Date rent_end_date) {
		this.rent_end_date = rent_end_date;
	}
	public String getDangerous_category_type() {
		return dangerous_category_type;
	}
	public void setDangerous_category_type(String dangerous_category_type) {
		this.dangerous_category_type = dangerous_category_type;
	}
	public String getCompany_name() {
		return company_name;
	}
	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}
	public String getRent_req_document_no() {
		return rent_req_document_no;
	}
	public void setRent_req_document_no(String rent_req_document_no) {
		this.rent_req_document_no = rent_req_document_no;
	}
	public String getRent_req_amend_no() {
		return rent_req_amend_no;
	}
	public void setRent_req_amend_no(String rent_req_amend_no) {
		this.rent_req_amend_no = rent_req_amend_no;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	/*Getter Setters End*/
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	
	/*Amritava Start*/
//Priyanka Commented for changing in view	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "allotment_order_no")
//	
//	@Transient RentVacationApplicationEBean rentVacationAppEBean;

//	public RentVacationApplicationEBean getRentVacationAppEBean() {
//		return rentVacationAppEBean;
//	}
//	public void setRentVacationAppEBean(
//			RentVacationApplicationEBean rentVacationAppEBean) {
//		this.rentVacationAppEBean = rentVacationAppEBean;
//	}
	
	/*Amritava End*/

}
