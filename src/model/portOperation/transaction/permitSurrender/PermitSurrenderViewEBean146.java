package model.portOperation.transaction.permitSurrender;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.transaction.permitApplication.PermitApplicationPK;
import model.util.ModelUtil;


@Entity
@IdClass(PermitApplicationPK.class)
@Table(name="PO_TH_permit_TR_VW146") 
public class PermitSurrenderViewEBean146 implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String permit_document_number; 
	@Id private String permit_amendment_number; //Composite PK
	
	private String application_number;
	
	@Temporal(TemporalType.TIMESTAMP) private Date application_date;
	//	FOR NON - DB Field
	@Transient private String application_date_s;
	
	private String applicant_name; 
	private String permit_category; 
	private String permit_type; 
	private String operation; 
	private String permit_area_id; 
	private String valid_from; 	
	private String valid_till; 
	private String party; 
	private String surrender_flag; 
	private String surrender_desc; 
	private String surrender_dt; 
	private String termination_flag; 
	private String termination_desc;
	private String termination_dt; 
			
	public String getPermit_document_number() {
		return permit_document_number;
	}
	public void setPermit_document_number(String permit_document_number) {
		this.permit_document_number = permit_document_number;
	}
	public String getPermit_amendment_number() {
		return permit_amendment_number;
	}
	public void setPermit_amendment_number(String permit_amendment_number) {
		this.permit_amendment_number = permit_amendment_number;
	}
	public String getApplication_number() {
		return application_number;
	}
	public void setApplication_number(String application_number) {
		this.application_number = application_number;
	}
	public Date getApplication_date() {
		return application_date;
	}
	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}
	public String getApplication_date_s() {
		application_date_s = ModelUtil.dateYYYYToString(this.application_date);
		return application_date_s;
	}
	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date = ModelUtil.stringToDateYYYY(application_date_s);
	}
	public String getApplicant_name() {
		return applicant_name;
	}
	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}	
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}	
	public String getParty() {
		return party;
	}
	public void setParty(String party) {
		this.party = party;
	}
	public String getSurrender_flag() {
		return surrender_flag;
	}
	public void setSurrender_flag(String surrender_flag) {
		this.surrender_flag = surrender_flag;
	}
	public String getSurrender_desc() {
		return surrender_desc;
	}
	public void setSurrender_desc(String surrender_desc) {
		this.surrender_desc = surrender_desc;
	}
	public String getTermination_flag() {
		return termination_flag;
	}
	public void setTermination_flag(String termination_flag) {
		this.termination_flag = termination_flag;
	}
	public String getTermination_desc() {
		return termination_desc;
	}
	public void setTermination_desc(String termination_desc) {
		this.termination_desc = termination_desc;
	}
	public String getPermit_category() {
		return permit_category;
	}
	public void setPermit_category(String permit_category) {
		this.permit_category = permit_category;
	}
	public String getPermit_type() {
		return permit_type;
	}
	public void setPermit_type(String permit_type) {
		this.permit_type = permit_type;
	}
	public String getPermit_area_id() {
		return permit_area_id;
	}
	public void setPermit_area_id(String permit_area_id) {
		this.permit_area_id = permit_area_id;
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
	public String getSurrender_dt() {
		return surrender_dt;
	}
	public void setSurrender_dt(String surrender_dt) {
		this.surrender_dt = surrender_dt;
	}
	public String getTermination_dt() {
		return termination_dt;
	}
	public void setTermination_dt(String termination_dt) {
		this.termination_dt = termination_dt;
	}
}
