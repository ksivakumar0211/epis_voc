package model.portOperation.transaction.trafficIncentiveGeneration;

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
//@IdClass(TrafficIncentiveGenerationPK.class)
@Table(name="CHLP_T_TRAFFIC_INCENTIVE")
public class TrafficIncentiveGenerationEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String transaction_id; 
	private String emp_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date transaction_date;
	@Transient private String transaction_date_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date process_date;
	@Transient private String process_date_s;
	
	private String shift;
	private String location;
	private String designation;
	private String cargo_cd;
	private String qty;
	private String operation_type;
	private String avg_total_basic;
	private String da_pct; 
	private String da;
	private String total_pay_plus_da;
	private String avg_pay_plus_da;
	private String process_wage;
	private String incentive_amount;
	private String remarks;
	private String total_amount;
	private String gang_no;
	public String getTransaction_id() {
		return transaction_id;
	}
	public void setTransaction_id(String transaction_id) {
		this.transaction_id = transaction_id;
	}
	public String getEmp_no() {
		return emp_no;
	}
	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}
	public Date getTransaction_date() {
		return transaction_date;
	}
	public void setTransaction_date(Date transaction_date) {
		this.transaction_date = transaction_date;
	}
	public Date getProcess_date() {
		return process_date;
	}
	public void setProcess_date(Date process_date) {
		this.process_date = process_date;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getQty() {
		return qty;
	}
	public void setQty(String qty) {
		this.qty = qty;
	}
	public String getOperation_type() {
		return operation_type;
	}
	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}
	public String getAvg_total_basic() {
		return avg_total_basic;
	}
	public void setAvg_total_basic(String avg_total_basic) {
		this.avg_total_basic = avg_total_basic;
	}
	public String getDa_pct() {
		return da_pct;
	}
	public void setDa_pct(String da_pct) {
		this.da_pct = da_pct;
	}
	public String getDa() {
		return da;
	}
	public void setDa(String da) {
		this.da = da;
	}
	public String getTotal_pay_plus_da() {
		return total_pay_plus_da;
	}
	public void setTotal_pay_plus_da(String total_pay_plus_da) {
		this.total_pay_plus_da = total_pay_plus_da;
	}
	public String getAvg_pay_plus_da() {
		return avg_pay_plus_da;
	}
	public void setAvg_pay_plus_da(String avg_pay_plus_da) {
		this.avg_pay_plus_da = avg_pay_plus_da;
	}
	public String getProcess_wage() {
		return process_wage;
	}
	public void setProcess_wage(String process_wage) {
		this.process_wage = process_wage;
	}
	public String getIncentive_amount() {
		return incentive_amount;
	}
	public void setIncentive_amount(String incentive_amount) {
		this.incentive_amount = incentive_amount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getTransaction_date_s() {
		transaction_date_s=ModelUtil.dateTimeYYYYToString(this.transaction_date);
		return transaction_date_s;
	}
	public void setTransaction_date_s(String transaction_date_s) {
		this.transaction_date_s = transaction_date_s;
		this.transaction_date=ModelUtil.stringToDateTimeYYYY(transaction_date_s);
	}
	public String getProcess_date_s() {
		process_date_s=ModelUtil.dateTimeYYYYToString(this.process_date);
		return process_date_s;
	}
	public void setProcess_date_s(String process_date_s) {
		this.process_date_s = process_date_s;
		this.process_date=ModelUtil.stringToDateTimeYYYY(process_date_s);
	}
	public String getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(String total_amount) {
		this.total_amount = total_amount;
	}
	public String getGang_no() {
		return gang_no;
	}
	public void setGang_no(String gang_no) {
		this.gang_no = gang_no;
	}
	
	
}
