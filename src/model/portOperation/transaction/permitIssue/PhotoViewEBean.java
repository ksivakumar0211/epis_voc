package model.portOperation.transaction.permitIssue;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;




@Entity
@Table(name="PO_PHOTO_PASS_VW")
public class PhotoViewEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	

	private String issue_number;
	private String photo_file;
	private String card_number;
	
	private String issue_date;//Date
	
	
	private String pass_type;
	private String permit_category;
	@Id private String application_number;
	private String applicant_name;
	private String organization_name;
	private String permit_area;
	private String permit_assess_number;
	private String reference_doc_number;
	private String valid_from;
	private String valid_till;
	private String approval_rejection_by;
	//Getter & Setter Start 
	
	public String getIssue_number() {
		return issue_number;
	}
	public void setIssue_number(String issue_number) {
		this.issue_number = issue_number;
	}
	public String getPhoto_file() {
		return photo_file;
	}
	public void setPhoto_file(String photo_file) {
		this.photo_file = photo_file;
	}
	public String getCard_number() {
		return card_number;
	}
	public void setCard_number(String card_number) {
		this.card_number = card_number;
	}
	
	public String getIssue_date() {
		return issue_date;
	}

	public void setIssue_date(String issue_date) {
		this.issue_date = issue_date;
	}
	
	public String getPass_type() {
		return pass_type;
	}
	public void setPass_type(String pass_type) {
		this.pass_type = pass_type;
	}
	public String getPermit_category() {
		return permit_category;
	}
	public void setPermit_category(String permit_category) {
		this.permit_category = permit_category;
	}
	public String getApplication_number() {
		return application_number;
	}
	public void setApplication_number(String application_number) {
		this.application_number = application_number;
	}
	public String getApplicant_name() {
		return applicant_name;
	}
	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}
	public String getOrganization_name() {
		return organization_name;
	}
	public void setOrganization_name(String organization_name) {
		this.organization_name = organization_name;
	}
	public String getPermit_area() {
		return permit_area;
	}
	public void setPermit_area(String permit_area) {
		this.permit_area = permit_area;
	}
	public String getPermit_assess_number() {
		return permit_assess_number;
	}
	public void setPermit_assess_number(String permit_assess_number) {
		this.permit_assess_number = permit_assess_number;
	}
	public String getReference_doc_number() {
		return reference_doc_number;
	}
	public void setReference_doc_number(String reference_doc_number) {
		this.reference_doc_number = reference_doc_number;
	}
	public String getValid_from() {
		return valid_from;
	}
	public void setValid_from(String valid_from) {
		this.valid_from = valid_from;
	}
	public String getValid_till() {
		return valid_till;
	}
	public void setValid_till(String valid_till) {
		this.valid_till = valid_till;
	}
	public String getApproval_rejection_by() {
		return approval_rejection_by;
	}
	public void setApproval_rejection_by(String approval_rejection_by) {
		this.approval_rejection_by = approval_rejection_by;
	}

			
		
	//Getter Setters End

}
