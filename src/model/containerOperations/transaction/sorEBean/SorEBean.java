package model.containerOperations.transaction.sorEBean;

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
@Table(name = "CT_M_SOR_TRANSACTION")
public class SorEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	private String transaction_no;
	
	private String cont_log_srlno;
	private String log_sheet_no;
	
	private String container_no;
	
	private String vcn;
	private String hours;
	
	private String transaction_type;
	private String transaction_type_id;

	//these are used transaction type id
	@Transient private String loading_status;
	@Transient private String security_wall;
	@Transient private String hazardous;
	@Transient private String handling_operation;
	@Transient private String movement;
	@Transient private String origin;
	@Transient private String container_length_in_foot;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date from_date;
	@Temporal(TemporalType.TIMESTAMP)
	private Date to_date;
	@Transient private String from_date_s;
	@Transient private String to_date_s;
	
	
	private String agent_cd;
	private String rate;
	private String assesment_no, endorsement_no,currency;
	
	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	public String getTransaction_no() {
		return transaction_no;
	}

	public void setTransaction_no(String transaction_no) {
		this.transaction_no = transaction_no;
	}

	public String getTransaction_type_id() {
		return transaction_type_id;
	}

	public void setTransaction_type_id(String transaction_type_id) {
		this.transaction_type_id = transaction_type_id;
	}

	public String getContainer_length_in_foot() {
		return container_length_in_foot;
	}

	public void setContainer_length_in_foot(String container_length_in_foot) {
		this.container_length_in_foot = container_length_in_foot;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getMovement() {
		return movement;
	}

	public void setMovement(String movement) {
		this.movement = movement;
	}

		
	public String getLoading_status() {
		return loading_status;
	}

	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
	}

	public String getSecurity_wall() {
		return security_wall;
	}

	public void setSecurity_wall(String security_wall) {
		this.security_wall = security_wall;
	}

	public String getHazardous() {
		return hazardous;
	}

	public void setHazardous(String hazardous) {
		this.hazardous = hazardous;
	}

	public String getHandling_operation() {
		return handling_operation;
	}

	public void setHandling_operation(String handling_operation) {
		this.handling_operation = handling_operation;
	}

		
	
	
	public String getCont_log_srlno() {
		return cont_log_srlno;
	}

	public void setCont_log_srlno(String cont_log_srlno) {
		this.cont_log_srlno = cont_log_srlno;
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getHours() {
		return hours;
	}

	public void setHours(String hours) {
		this.hours = hours;
	}


	public String getTransaction_type() {
		return transaction_type;
	}

	public void setTransaction_type(String transaction_type) {
		this.transaction_type = transaction_type;
	}

	public Date getFrom_date() {
		return from_date;
	}

	public void setFrom_date(Date from_date) {
		this.from_date = from_date;
	}

	public Date getTo_date() {
		return to_date;
	}

	public void setTo_date(Date to_date) {
		this.to_date = to_date;
	}

	

	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	public String getFrom_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.from_date);
	}

	public void setFrom_date_s(String from_date_s) {
		this.from_date=ModelUtil.stringToDateTimeYYYY(from_date_s);
		this.from_date_s = from_date_s;
	}

	public String getTo_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.to_date);
	}

	public void setTo_date_s(String to_date_s) {
		this.to_date=ModelUtil.stringToDateTimeYYYY(to_date_s);
		this.to_date_s = to_date_s;
	}

	private String modified_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String created_by;
	
	
	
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

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public String getAssesment_no() {
		return assesment_no;
	}

	public void setAssesment_no(String assesment_no) {
		this.assesment_no = assesment_no;
	}

	public String getEndorsement_no() {
		return endorsement_no;
	}

	public void setEndorsement_no(String endorsement_no) {
		this.endorsement_no = endorsement_no;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}
	

}
