package model.chlp.transaction.incentive;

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

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.chlp.master.shift.CHLPShiftEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(IncentivePK.class)
@Table(name="CHLP_T_INCENTIVE_ALLOWANCE_ST")
public class IncentiveSTEBean  implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String vcn; 
	
	@Id private String cargo; 
	@Transient private String cargo_name; 
	
	@Id private String emp_no;
	@Transient private String emp_name;
	
	private String actual_desg;
	@Transient private String actual_desg_name;
	
	private String operatoin_desg;
	@Transient private String operatoin_desg_name;
	
	@Temporal(TemporalType.DATE)
	@Id private Date incentive_dt;
	@Transient private String incentive_dt_s;
	
	private String shift;
	@Transient private String shift_name;
	
	private String tot_ton_handled;
	private String incentive_amt;
	
	private String dust_allow;
	@Transient private String dust_allow_desc;
	
	private String crane_allow;
	@Transient private String crane_allow_desc;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@Id private String stevedor_agent;
	@Transient private String stevedor_agent_name;
	
	@Transient private String month;
	@Transient private String year;
	
	@Transient private String fromDate;
	@Transient private String toDate;

	@Transient private String fromDate1;
	@Transient private String toDate1;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "cargo", referencedColumnName = "cargo_cd", insertable = false, updatable = false)
	@ManyToOne
	private CargoEBean cargoBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "emp_no", referencedColumnName = "employee_roll",insertable=false, updatable=false)
    @ManyToOne
	private CHLPEmployeeEBean employeeBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "actual_desg", insertable = false, updatable = false)
	private CHLPDesignationEBean desigBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "operatoin_desg", insertable = false, updatable = false)
	private CHLPDesignationEBean operationDesig;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "shift", insertable = false, updatable = false)
	private CHLPShiftEBean shiftBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "stevedor_agent", referencedColumnName="party_cd", insertable = false, updatable = false)
	@ManyToOne
	private AgentRegistrationEBean agent;
	
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public String getCargo_name() {
		if(this.cargoBean != null)
			return this.cargoBean.getCargo_cd_desc();
		return cargo_name;
	}

	public void setCargo_name(String cargo_name) {
		this.cargo_name = cargo_name;
	}

	public String getEmp_no() {
		return emp_no;
	}

	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}

	public String getEmp_name() {
		if(this.employeeBean != null)
			return this.employeeBean.getEmployee_name();
		return emp_name;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public String getActual_desg() {
		return actual_desg;
	}

	public void setActual_desg(String actual_desg) {
		this.actual_desg = actual_desg;
	}

	public String getActual_desg_name() {
		if(this.desigBean != null)
			return this.desigBean.getDesignation_name();
		return actual_desg_name;
	}

	public void setActual_desg_name(String actual_desg_name) {
		this.actual_desg_name = actual_desg_name;
	}

	public String getOperatoin_desg() {
		return operatoin_desg;
	}

	public void setOperatoin_desg(String operatoin_desg) {
		this.operatoin_desg = operatoin_desg;
	}

	public String getOperatoin_desg_name() {
		if(this.operationDesig != null)
			return this.operationDesig.getDesignation_name();
		return operatoin_desg_name;
	}

	public void setOperatoin_desg_name(String operatoin_desg_name) {
		this.operatoin_desg_name = operatoin_desg_name;
	}

	public Date getIncentive_dt() {
		return incentive_dt;
	}

	public void setIncentive_dt(Date incentive_dt) {
		this.incentive_dt = incentive_dt;
	}

	public String getIncentive_dt_s() {
		incentive_dt_s=ModelUtil.dateYYYYToString(this.incentive_dt);
		return incentive_dt_s;
	}

	public void setIncentive_dt_s(String incentive_dt_s) {
		this.incentive_dt_s = incentive_dt_s;
		this.incentive_dt=ModelUtil.stringToDateYYYY(incentive_dt_s);
	}

	public String getShift() {
		return shift;
	}

	public void setShift(String shift) {
		this.shift = shift;
	}

	public String getShift_name() {
		if(this.shiftBean != null)
			return this.shiftBean.getShift_name();
		return shift_name;
	}

	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}

	public String getTot_ton_handled() {
		return tot_ton_handled;
	}

	public void setTot_ton_handled(String tot_ton_handled) {
		this.tot_ton_handled = tot_ton_handled;
	}

	public String getIncentive_amt() {
		return incentive_amt;
	}

	public void setIncentive_amt(String incentive_amt) {
		this.incentive_amt = incentive_amt;
	}

	public String getDust_allow() {
		return dust_allow;
	}

	public void setDust_allow(String dust_allow) {
		this.dust_allow = dust_allow;
	}

	public String getCrane_allow() {
		return crane_allow;
	}

	public void setCrane_allow(String crane_allow) {
		this.crane_allow = crane_allow;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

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

	public String getDust_allow_desc() {
		if(this.dust_allow != null)
		{
			if(this.dust_allow.equals("N"))
				return "No";
			if(this.dust_allow.equals("Y"))
				return "Yes";
		}
		return dust_allow_desc;
	}

	public void setDust_allow_desc(String dust_allow_desc) {
		this.dust_allow_desc = dust_allow_desc;
	}

	public String getCrane_allow_desc() {
		if(this.crane_allow != null)
		{
			if(this.crane_allow.equals("N"))
				return "No";
			if(this.crane_allow.equals("Y"))
				return "Yes";
		}
		return crane_allow_desc;
	}

	public void setCrane_allow_desc(String crane_allow_desc) {
		this.crane_allow_desc = crane_allow_desc;
	}

	public CargoEBean getCargoBean() {
		return cargoBean;
	}

	public void setCargoBean(CargoEBean cargoBean) {
		this.cargoBean = cargoBean;
	}

	public CHLPEmployeeEBean getEmployeeBean() {
		return employeeBean;
	}

	public void setEmployeeBean(CHLPEmployeeEBean employeeBean) {
		this.employeeBean = employeeBean;
	}

	public CHLPDesignationEBean getDesigBean() {
		return desigBean;
	}

	public void setDesigBean(CHLPDesignationEBean desigBean) {
		this.desigBean = desigBean;
	}

	public CHLPDesignationEBean getOperationDesig() {
		return operationDesig;
	}

	public void setOperationDesig(CHLPDesignationEBean operationDesig) {
		this.operationDesig = operationDesig;
	}

	public CHLPShiftEBean getShiftBean() {
		return shiftBean;
	}

	public void setShiftBean(CHLPShiftEBean shiftBean) {
		this.shiftBean = shiftBean;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getStevedor_agent() {
		return stevedor_agent;
	}

	public void setStevedor_agent(String stevedor_agent) {
		this.stevedor_agent = stevedor_agent;
	}

	public String getStevedor_agent_name() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return stevedor_agent_name;
	}

	public void setStevedor_agent_name(String stevedor_agent_name) {
		this.stevedor_agent_name = stevedor_agent_name;
	}

	public AgentRegistrationEBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}

	public String getFromDate1() {
		return fromDate1;
	}

	public void setFromDate1(String fromDate1) {
		this.fromDate1 = fromDate1;
	}

	public String getToDate1() {
		return toDate1;
	}

	public void setToDate1(String toDate1) {
		this.toDate1 = toDate1;
	}

	
}
