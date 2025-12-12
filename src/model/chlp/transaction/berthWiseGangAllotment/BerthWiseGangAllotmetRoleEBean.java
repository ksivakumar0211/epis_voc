package model.chlp.transaction.berthWiseGangAllotment;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.designation.CHLPDesignationVWEBean;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.util.IAuditEBean;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(BerthWiseGangAllotmetRolePK.class)
@Table(name="CHLP_TD_BRTHWSE_GNG_ALTMNT_ROL")
public class BerthWiseGangAllotmetRoleEBean implements IAuditEBean, Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String berth_gang_allot_id; 
	@Id private String employee_roll; 
	@Transient private String employee_name;
	@Transient private String roll_no;
	
	private String desig_id_actual; 
	@Transient private String desig_id_actual_name;
	
	private String desig_id_in_operation; 
	@Transient private String desig_id_in_operation_name;
	
	private String act_deact_flag; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String is_reliever;
	@Transient private String is_reliever_desc;
	
	private String work_level;
	
	@Transient private String vcn;
	@Transient private String priority_desg;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="berth_gang_allot_id",referencedColumnName="berth_gang_allot_id",insertable=false, updatable=false)
				  }
				)
	private BerthWiseGangAllotmentHeaderEBean header;
	
	// Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "desig_id_actual", insertable = false, updatable = false)
	private CHLPDesignationEBean actual;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "desig_id_in_operation", insertable = false, updatable = false)
	private CHLPDesignationVWEBean operationTime;
//	private CHLPDesignationEBean operationTime;	
	
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "employee_roll", insertable = false, updatable = false)
//	private CHLPEmployeeEBean employee;

	// Ayan End
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "employee_roll", referencedColumnName = "employee_roll",insertable=false, updatable=false)
    @ManyToOne
	private CHLPEmployeeEBean employeeEBean;
	
	
	public String getBerth_gang_allot_id() {
		return berth_gang_allot_id;
	}

	public void setBerth_gang_allot_id(String berth_gang_allot_id) {
		this.berth_gang_allot_id = berth_gang_allot_id;
	}

	public String getEmployee_roll() {
		return employee_roll;
	}

	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	}

	public String getDesig_id_actual() {
		return desig_id_actual;
	}

	public void setDesig_id_actual(String desig_id_actual) {
		this.desig_id_actual = desig_id_actual;
	}

	public String getDesig_id_in_operation() {
		return desig_id_in_operation;
	}

	public void setDesig_id_in_operation(String desig_id_in_operation) {
		this.desig_id_in_operation = desig_id_in_operation;
	}

	public String getAct_deact_flag() {
		return act_deact_flag;
	}

	public void setAct_deact_flag(String act_deact_flag) {
		this.act_deact_flag = act_deact_flag;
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

	public String getDesig_id_actual_name() {
		if(this.actual != null)
			return this.actual.getDesignation_name();
		return desig_id_actual_name;
	}

	public void setDesig_id_actual_name(String desig_id_actual_name) {
		this.desig_id_actual_name = desig_id_actual_name;
	}

	public String getDesig_id_in_operation_name() {
		if(this.operationTime != null)
			return this.operationTime.getDesignation_name();
		return desig_id_in_operation_name;
	}

	public void setDesig_id_in_operation_name(String desig_id_in_operation_name) {
		this.desig_id_in_operation_name = desig_id_in_operation_name;
	}

	public String getPriority_desg() {
		if(this.operationTime != null){
			if(this.operationTime.getShort_desg().equals("OBS")){
				priority_desg = "1";
			}else if(this.operationTime.getShort_desg().equals("TC")){
				priority_desg = "2";
			}else if(this.operationTime.getShort_desg().equals("MAI")){
				priority_desg = "3";
			}else if(this.operationTime.getShort_desg().equals("WM")){
				priority_desg = "4";
			}else if(this.operationTime.getShort_desg().equals("SM")){
				priority_desg = "5";
			}else{
				priority_desg = "6";
			}
		}
		return priority_desg;
	}

	public void setPriority_desg(String priority_desg) {
		this.priority_desg = priority_desg;
	}

	public CHLPDesignationEBean getActual() {
		return actual;
	}

	public void setActual(CHLPDesignationEBean actual) {
		this.actual = actual;
	}

	public CHLPDesignationVWEBean getOperationTime() {
		return operationTime;
	}

	public void setOperationTime(CHLPDesignationVWEBean operationTime) {
		this.operationTime = operationTime;
	}

	public BerthWiseGangAllotmentHeaderEBean getHeader() {
		return header;
	}

	public void setHeader(BerthWiseGangAllotmentHeaderEBean header) {
		this.header = header;
	}
	public String getEmployee_name() {
		if(this.employeeEBean != null)
			return this.employeeEBean.getEmployee_name();		
		return employee_name;
	}

	public void setEmployee_name(String employee_name) {
		this.employee_name = employee_name;
	}

	public String getRoll_no() {
		if(this.employeeEBean != null)
			return this.employeeEBean.getRoll_no();
		return roll_no;
	}

	public void setRoll_no(String roll_no) {
		this.roll_no = roll_no;
	}

	public String getIs_reliever() {
		return is_reliever;
	}

	public void setIs_reliever(String is_reliever) {
		this.is_reliever = is_reliever;
	}

	public String getWork_level() {
		return work_level;
	}

	public void setWork_level(String work_level) {
		this.work_level = work_level;
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getIs_reliever_desc() {
		if(this.is_reliever != null)
		{		
		if(this.is_reliever.equals("Y"))
			return "Yes";
		else if(this.is_reliever.equals("N"))
			return "No";
		else
			return "...";
		}
		return is_reliever_desc;
	}

	public void setIs_reliever_desc(String is_reliever_desc) {
		this.is_reliever_desc = is_reliever_desc;
	}

	/**
	 * @return the employeeEBean
	 */
	public CHLPEmployeeEBean getEmployeeEBean() {
		return employeeEBean;
	}

	/**
	 * @param employeeEBean the employeeEBean to set
	 */
	public void setEmployeeEBean(CHLPEmployeeEBean employeeEBean) {
		this.employeeEBean = employeeEBean;
	}
	

}
