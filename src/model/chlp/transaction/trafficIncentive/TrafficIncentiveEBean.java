package model.chlp.transaction.trafficIncentive;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.chlp.master.employee.CHLPEmployeeEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;

@Entity
@IdClass(TrafficIncentivePK.class)
@Table(name="CHLP_T_TRAFFIC_INCENTIVE_VW")
public class TrafficIncentiveEBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String transaction_id;
	@Id private String emp_no;
	@Transient private String emp_name;
	//For Employee (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "emp_no", referencedColumnName="employee_roll",insertable = false, updatable = false)
	@ManyToOne
	private CHLPEmployeeEBean employeeEBean;
	//For Employee (ends)
	
	@Temporal(TemporalType.DATE)
	private Date transaction_date;
	@Transient private String transaction_date_s;

	@Temporal(TemporalType.DATE)
	private Date incentive_date;
	@Transient private String incentive_date_s;
	
	@Id private String shift;
	
	@Id private String cargo_cd;
	private String cargo_desc;
	
	private String qty;
	
	@Id private String operation_type;
	@Transient private String operationTypeDesc;
	
	private String datum;
	private String process_wage;
	private String process_wage_pmt;
	private String incentive_amount;
	private String gang_number;
	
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
	public String getEmp_name() {
		if (this.employeeEBean != null)
		{
			return this.employeeEBean.getEmployee_name();
		}
		return emp_name;
	}
	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}
	public Date getTransaction_date() {
		return transaction_date;
	}
	public void setTransaction_date(Date transaction_date) {
		this.transaction_date = transaction_date;
	}
	public String getTransaction_date_s() {
		transaction_date_s=ModelUtil.dateToString(this.transaction_date);
		return transaction_date_s;
	}
	public void setTransaction_date_s(String transaction_date_s) {
		this.transaction_date_s = transaction_date_s;
		this.transaction_date=ModelUtil.stringToDate(transaction_date_s);
	}
	public Date getIncentive_date() {
		return incentive_date;
	}
	public void setIncentive_date(Date incentive_date) {
		this.incentive_date = incentive_date;
	}
	public String getIncentive_date_s() {
		incentive_date_s=ModelUtil.dateToString(this.incentive_date);
		return incentive_date_s;
	}
	public void setIncentive_date_s(String incentive_date_s) {
		this.incentive_date_s = incentive_date_s;
		this.incentive_date=ModelUtil.stringToDate(incentive_date_s);
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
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
	public String getOperationTypeDesc() {
		
		if(this.operation_type != null)
		{
			if(this.operation_type.equals("G"))
				return "Grab";
			else 
				if(this.operation_type.equals("S"))
					return "Sling";
				else
					if(this.operation_type.equals("B"))
						return "Bulk";
					else
						return "...";
		}
		return operationTypeDesc;
	}
	public void setOperationTypeDesc(String operationTypeDesc) {
		this.operationTypeDesc = operationTypeDesc;
	}
	public String getDatum() {
		return datum;
	}
	public void setDatum(String datum) {
		this.datum = datum;
	}
	public String getProcess_wage() {
		return process_wage;
	}
	public void setProcess_wage(String process_wage) {
		this.process_wage = process_wage;
	}
	public String getProcess_wage_pmt() {
		return process_wage_pmt;
	}
	public void setProcess_wage_pmt(String process_wage_pmt) {
		this.process_wage_pmt = process_wage_pmt;
	}
	public String getIncentive_amount() {
		return incentive_amount;
	}
	public void setIncentive_amount(String incentive_amount) {
		this.incentive_amount = incentive_amount;
	}
	public String getGang_number() {
		return gang_number;
	}
	public void setGang_number(String gang_number) {
		this.gang_number = gang_number;
	}
	public CHLPEmployeeEBean getEmployeeEBean() {
		return employeeEBean;
	}
	public void setEmployeeEBean(CHLPEmployeeEBean employeeEBean) {
		this.employeeEBean = employeeEBean;
	}
	
	
}
