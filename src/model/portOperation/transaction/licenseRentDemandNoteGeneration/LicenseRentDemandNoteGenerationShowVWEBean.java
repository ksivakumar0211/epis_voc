package model.portOperation.transaction.licenseRentDemandNoteGeneration;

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
@IdClass(LicenseRentDemandNoteGenerationPK.class)
@Table(name="po_demand_note_vw_179")
public class LicenseRentDemandNoteGenerationShowVWEBean implements  Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id	private String process_id;
	@Id	private String party_code;
	
	private String run_date;
	private String assessment_date;
	/*@Temporal(TemporalType.DATE) private Date run_date;//Date (Used Instead Of Created On)*/	
	/*@Temporal(TemporalType.DATE) private Date assessment_date;//DATE (Used Instead Of Assess Date)*/
	
	private String allotment_order_no;
	@Transient private String ia_ea_no;
	private String party_name;
	
	private String rent_amount;

	private String demand_note_type;
	@Transient private String demandNoteTypeDesc;
	private String grand_total_amt;
	private String status_flag;
	@Transient private String statusFlagDesc;
	
	private String demand_note_id;			//New field added on 26.01.2013 by Prosenjit.
	
	private String cfs_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date payment_date;
	@Transient private String payment_date_s;
	
	
	/*Getter Setters Start*/
	
	public String getProcess_id() {
		return process_id;
	}
	public void setProcess_id(String process_id) {
		this.process_id = process_id;
	}
	public String getRun_date() {
		return run_date;
	}
	public void setRun_date(String run_date) {
		this.run_date = run_date;
	}
	public String getAssessment_date() {
		return assessment_date;
	}
	public void setAssessment_date(String assessment_date) {
		this.assessment_date = assessment_date;
	}
	public String getDemand_note_type() {
		return demand_note_type;
	}

	public void setDemand_note_type(String demand_note_type) {
		this.demand_note_type = demand_note_type;
	}

	public String getDemandNoteTypeDesc() {
		if(this.demand_note_type != null) {
			
			if(this.demand_note_type.equals("R"))
			return "Rental Plot";
		
			if(this.demand_note_type.equals("D"))
			return "Port Transit Area";
		}
		return demandNoteTypeDesc;
	}

	public void setDemandNoteTypeDesc(String demandNoteTypeDesc) {
		this.demandNoteTypeDesc = demandNoteTypeDesc;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getStatusFlagDesc() {
		if(this.status_flag != null) {
		
			if(this.status_flag.equals("D"))
			return "Draft";
		
			if(this.status_flag.equals("S"))
			return "Submit";
		}
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	/*public Date getRun_date() {
		return run_date;
	}
	public void setRun_date(Date run_date) {
		this.run_date = run_date;
	}
	public Date getAssessment_date() {
		return assessment_date;
	}
	public void setAssessment_date(Date assessment_date) {
		this.assessment_date = assessment_date;
	}
	public String getAssessment_date_s() {
		return ModelUtil.dateYYYYToString(this.assessment_date);
	}
	public void setAssessment_date_s(String assessment_date_s) {
		this.assessment_date_s = assessment_date_s;
		this.assessment_date=ModelUtil.stringToDateYYYY(assessment_date_s);
	}*/
	public String getAllotment_order_no() {
		return allotment_order_no;
	}
	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getRent_amount() {
		return rent_amount;
	}
	public void setRent_amount(String rent_amount) {
		this.rent_amount = rent_amount;
	}
	/*Getter Setters End*/
	public String getDemand_note_id() {
		return demand_note_id;
	}
	public void setDemand_note_id(String demand_note_id) {
		this.demand_note_id = demand_note_id;
	}
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getGrand_total_amt() {
		return grand_total_amt;
	}
	public void setGrand_total_amt(String grand_total_amt) {
		this.grand_total_amt = grand_total_amt;
	}
	public String getCfs_no() {
		return cfs_no;
	}
	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}
	public Date getPayment_date() {
		return payment_date;
	}
	public void setPayment_date(Date payment_date) {
		this.payment_date = payment_date;
	}
	public String getPayment_date_s() {
		this.payment_date_s = ModelUtil.dateTimeYYYYToString(payment_date);
		return payment_date_s;
	}
	public void setPayment_date_s(String payment_date_s) {
		this.payment_date_s = payment_date_s;
		this.payment_date = ModelUtil.stringToDateTimeYYYY(payment_date_s);
	}
	
	

}
