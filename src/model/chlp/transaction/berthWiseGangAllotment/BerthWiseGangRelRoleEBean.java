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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(BerthWiseGangRelRolePK.class)
@Table(name="CHLP_TD_BRTHWSE_GNG_REL_ROL")
public class BerthWiseGangRelRoleEBean implements IAuditEBean, Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String indent_code; 
	@Transient private String indent_name;
	
	@Id private String employee_roll; 
	@Transient private String employee_name;
	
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
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="indent_code",referencedColumnName="indent_code",insertable=false, updatable=false)
				  }
				)
	private BerthWiseGangAllotmentHeaderEBean header;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "desig_id_actual", insertable = false, updatable = false)
	private CHLPDesignationEBean actual;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "desig_id_in_operation", insertable = false, updatable = false)
	private CHLPDesignationEBean operationTime;
	
//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "employee_roll", insertable = false, updatable = false)
//	private CHLPEmployeeEBean employee;


	public String getIndent_code() {
		return indent_code;
	}

	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}

	public String getIndent_name() {
		return indent_name;
	}

	public void setIndent_name(String indent_name) {
		this.indent_name = indent_name;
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

	public String getDesig_id_actual_name() {
		if(this.actual != null)
			return this.actual.getDesignation_name();
		return desig_id_actual_name;
	}

	public void setDesig_id_actual_name(String desig_id_actual_name) {
		this.desig_id_actual_name = desig_id_actual_name;
	}

	public String getDesig_id_in_operation() {
		return desig_id_in_operation;
	}

	public void setDesig_id_in_operation(String desig_id_in_operation) {
		this.desig_id_in_operation = desig_id_in_operation;
	}

	public String getDesig_id_in_operation_name() {
		if(this.operationTime != null)
			return this.operationTime.getDesignation_name();
		return desig_id_in_operation_name;
	}

	public void setDesig_id_in_operation_name(String desig_id_in_operation_name) {
		this.desig_id_in_operation_name = desig_id_in_operation_name;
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

	public CHLPDesignationEBean getActual() {
		return actual;
	}

	public BerthWiseGangAllotmentHeaderEBean getHeader() {
		return header;
	}

	public void setHeader(BerthWiseGangAllotmentHeaderEBean header) {
		this.header = header;
	}

	public void setActual(CHLPDesignationEBean actual) {
		this.actual = actual;
	}

	public CHLPDesignationEBean getOperationTime() {
		return operationTime;
	}

	public void setOperationTime(CHLPDesignationEBean operationTime) {
		this.operationTime = operationTime;
	}

	public String getEmployee_name() {
		return employee_name;
	}

	public void setEmployee_name(String employee_name) {
		this.employee_name = employee_name;
	}
}
