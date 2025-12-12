package model.containerOperations.transaction.assessment;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@Table(name = "CT_TD_ENDORSEMENT")
public class AssessmentDetailEBean implements IAuditEBean, Serializable{
	
	  private static final long serialVersionUID = 1L;
	  @Id
	  private String  cfs_no;
	  @Temporal(TemporalType.TIMESTAMP)
	  private Date  cfs_date;
	  @Transient
	  private String  cfs_date_s;
	  private String  assessment_no;
	  @Temporal(TemporalType.TIMESTAMP)
	  private Date  assessment_date;
	  @Transient
	  private String  assessment_date_s;
	  private String  currency;
	  private String  remarks;
	  private String  transaction_type_id;
	  private String  service_charge;
	  private String  hours;
	  private String  container_length_in_foot;
	  
	  private String service_consumed;
	  private Date service_consumed_date;
	  @Transient
	  private String service_consumed_date_s;
	  private String hours_consumed;
	  
	  @Transient
	  private String r_currency,e_currency,h_currency,w_currency,h_loading_status,h_origin,h_hazardous,h_operations,w_zone,w_loading_status,w_origin,e_loading_status,in_date_time_s,out_date_time_s;
	  
	  @Transient
	  private String h_to_origin;
	  
	  @Transient
	  private String r_service_id,e_service_id,h_service_id,w_service_id;
	  @Transient
	  private String r_service_charges,e_service_charges,h_service_charges,w_service_charges,srl_no;
	  
	  @Transient
	  private String expectedDateIn,expectedDateOut,actualDateIn,actualDateOut;
	
	  @Transient
	  private String actual_amount,refunf_amount,assessment_amount;
	  
	  @Transient
	  private String location_cd,location_name;
	  
	  @Transient
		private String rental_hazardous_amt,handling_hazardous_amt,transhipment_charge;
	  
	  @ManyToOne
		@JoinColumn(name = "assessment_no", insertable = false, updatable = false)
		private AssessmentHeaderEBean assessmentHeaderEBeans;
	  
	 	  
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String created_by;
	
	private String gl_value;
	
	public String getGl_value() {
		return gl_value;
	}

	public void setGl_value(String gl_value) {
		this.gl_value = gl_value;
	}
	
	
	
	
	public String getCfs_no() {
		return cfs_no;
	}

	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}

	public Date getCfs_date() {
		return cfs_date;
	}

	public void setCfs_date(Date cfs_date) {
		this.cfs_date = cfs_date;
	}

	public String getCfs_date_s() {
		return cfs_date_s;
	}

	public void setCfs_date_s(String cfs_date_s) {
		this.cfs_date_s = cfs_date_s;
	}

	public String getAssessment_no() {
		return assessment_no;
	}

	public void setAssessment_no(String assessment_no) {
		this.assessment_no = assessment_no;
	}

	public Date getAssessment_date() {
		return assessment_date;
	}

	public void setAssessment_date(Date assessment_date) {
		this.assessment_date = assessment_date;
	}

	public String getAssessment_date_s() {
		return assessment_date_s;
	}

	public void setAssessment_date_s(String assessment_date_s) {
		this.assessment_date_s = assessment_date_s;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getTransaction_type_id() {
		return transaction_type_id;
	}

	public void setTransaction_type_id(String transaction_type_id) {
		this.transaction_type_id = transaction_type_id;
	}

	public String getService_charge() {
		return service_charge;
	}

	public void setService_charge(String service_charge) {
		this.service_charge = service_charge;
	}

	public String getHours() {
		return hours;
	}

	public void setHours(String hours) {
		this.hours = hours;
	}

	@Override
	public String getCreated_by() {
		return created_by;
	}

	@Override
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	@Override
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

	public AssessmentHeaderEBean getAssessmentHeaderEBeans() {
		return assessmentHeaderEBeans;
	}

	public void setAssessmentHeaderEBeans(
			AssessmentHeaderEBean assessmentHeaderEBeans) {
		this.assessmentHeaderEBeans = assessmentHeaderEBeans;
	}

	public String getR_currency() {
		return r_currency;
	}

	public void setR_currency(String r_currency) {
		this.r_currency = r_currency;
	}

	public String getE_currency() {
		return e_currency;
	}

	public void setE_currency(String e_currency) {
		this.e_currency = e_currency;
	}

	public String getH_currency() {
		return h_currency;
	}

	public void setH_currency(String h_currency) {
		this.h_currency = h_currency;
	}

	public String getW_currency() {
		return w_currency;
	}

	public void setW_currency(String w_currency) {
		this.w_currency = w_currency;
	}

	public String getR_service_id() {
		return r_service_id;
	}

	public void setR_service_id(String r_service_id) {
		this.r_service_id = r_service_id;
	}

	public String getE_service_id() {
		return e_service_id;
	}

	public void setE_service_id(String e_service_id) {
		this.e_service_id = e_service_id;
	}

	public String getH_service_id() {
		return h_service_id;
	}

	public void setH_service_id(String h_service_id) {
		this.h_service_id = h_service_id;
	}

	public String getW_service_id() {
		return w_service_id;
	}

	public void setW_service_id(String w_service_id) {
		this.w_service_id = w_service_id;
	}

	public String getR_service_charges() {
		return r_service_charges;
	}

	public void setR_service_charges(String r_service_charges) {
		this.r_service_charges = r_service_charges;
	}

	public String getE_service_charges() {
		return e_service_charges;
	}

	public void setE_service_charges(String e_service_charges) {
		this.e_service_charges = e_service_charges;
	}

	public String getH_service_charges() {
		return h_service_charges;
	}

	public void setH_service_charges(String h_service_charges) {
		this.h_service_charges = h_service_charges;
	}

	public String getW_service_charges() {
		return w_service_charges;
	}

	public void setW_service_charges(String w_service_charges) {
		this.w_service_charges = w_service_charges;
	}

	public String getContainer_length_in_foot() {
		return container_length_in_foot;
	}

	public void setContainer_length_in_foot(String container_length_in_foot) {
		this.container_length_in_foot = container_length_in_foot;
	}

	public String getSrl_no() {
		return srl_no;
	}

	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}

	public String getService_consumed() {
		return service_consumed;
	}

	public void setService_consumed(String service_consumed) {
		this.service_consumed = service_consumed;
	}

	public Date getService_consumed_date() {
		return service_consumed_date;
	}

	public void setService_consumed_date(Date service_consumed_date) {
		this.service_consumed_date = service_consumed_date;
	}

	public String getService_consumed_date_s() {

		service_consumed_date_s=ModelUtil.dateTimeYYYYToString(service_consumed_date);
		return service_consumed_date_s;
	}

	public void setService_consumed_date_s(String service_consumed_date_s) {
		this.service_consumed_date_s = service_consumed_date_s;
		this.service_consumed_date=ModelUtil.stringToDateTimeYYYY(service_consumed_date_s);
	}

	public String getHours_consumed() {
		return hours_consumed;
	}

	public void setHours_consumed(String hours_consumed) {
		this.hours_consumed = hours_consumed;
	}

	public String getActual_amount() {
		return actual_amount;
	}

	public void setActual_amount(String actual_amount) {
		this.actual_amount = actual_amount;
	}

	public String getRefunf_amount() {
		return refunf_amount;
	}

	public void setRefunf_amount(String refunf_amount) {
		this.refunf_amount = refunf_amount;
	}

	public String getAssessment_amount() {
		return assessment_amount;
	}

	public void setAssessment_amount(String assessment_amount) {
		this.assessment_amount = assessment_amount;
	}

	public String getH_loading_status() {
		return h_loading_status;
	}

	public void setH_loading_status(String h_loading_status) {
		this.h_loading_status = h_loading_status;
	}

	public String getH_origin() {
		return h_origin;
	}

	public void setH_origin(String h_origin) {
		this.h_origin = h_origin;
	}

	public String getH_hazardous() {
		return h_hazardous;
	}

	public void setH_hazardous(String h_hazardous) {
		this.h_hazardous = h_hazardous;
	}

	public String getH_operations() {
		return h_operations;
	}

	public void setH_operations(String h_operations) {
		this.h_operations = h_operations;
	}

	public String getW_zone() {
		return w_zone;
	}

	public void setW_zone(String w_zone) {
		this.w_zone = w_zone;
	}

	public String getW_loading_status() {
		return w_loading_status;
	}

	public void setW_loading_status(String w_loading_status) {
		this.w_loading_status = w_loading_status;
	}

	public String getW_origin() {
		return w_origin;
	}

	public void setW_origin(String w_origin) {
		this.w_origin = w_origin;
	}
	
	  public String getH_to_origin() {
		return h_to_origin;
	  }

	  public void setH_to_origin(String h_to_origin) {
			this.h_to_origin = h_to_origin;
	   }

	public String getE_loading_status() {
		return e_loading_status;
	}

	public void setE_loading_status(String e_loading_status) {
		this.e_loading_status = e_loading_status;
	}

	public String getIn_date_time_s() {
		return in_date_time_s;
	}

	public void setIn_date_time_s(String in_date_time_s) {
		this.in_date_time_s = in_date_time_s;
	}

	public String getOut_date_time_s() {
			return out_date_time_s;
	}
 
	public void setOut_date_time_s(String out_date_time_s) {
			this.out_date_time_s = out_date_time_s;
	}

	public String getExpectedDateIn() {
		return expectedDateIn;
	}

	public void setExpectedDateIn(String expectedDateIn) {
		this.expectedDateIn = expectedDateIn;
	}

	public String getExpectedDateOut() {
		return expectedDateOut;
	}

	public void setExpectedDateOut(String expectedDateOut) {
		this.expectedDateOut = expectedDateOut;
	}

	public String getActualDateIn() {
		return actualDateIn;
	}

	public void setActualDateIn(String actualDateIn) {
		this.actualDateIn = actualDateIn;
	}

	public String getActualDateOut() {
		return actualDateOut;
	}

	public void setActualDateOut(String actualDateOut) {
		this.actualDateOut = actualDateOut;
	}

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getLocation_name() {
		return location_name;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}

	public String getRental_hazardous_amt() {
		return rental_hazardous_amt;
	}

	public void setRental_hazardous_amt(String rental_hazardous_amt) {
		this.rental_hazardous_amt = rental_hazardous_amt;
	}

	public String getHandling_hazardous_amt() {
		return handling_hazardous_amt;
	}

	public void setHandling_hazardous_amt(String handling_hazardous_amt) {
		this.handling_hazardous_amt = handling_hazardous_amt;
	}

	public String getTranshipment_charge() {
		return transhipment_charge;
	}

	public void setTranshipment_charge(String transhipment_charge) {
		this.transhipment_charge = transhipment_charge;
	}
	

}
