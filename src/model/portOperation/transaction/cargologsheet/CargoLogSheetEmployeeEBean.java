package model.portOperation.transaction.cargologsheet;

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

import model.chlp.master.employee.CHLPEmployeeEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


@Entity
@IdClass(CargoLogSheetEmployeePK.class)
@Table(name="PO_TD_LOGSHEET_EMP_TR")
public class CargoLogSheetEmployeeEBean implements IAuditEBean, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String emp_srlno; 
	@Id private String log_sheet_no; 
	
	private String empno; 
	@Transient private String emp_name; 
	
	private String job; 
	@Transient private String job_name; 
	
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	private String remarks;

	private String gang_no;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="log_sheet_no",referencedColumnName="log_sheet_no",insertable=false,updatable=false)
				  }
				)
	private CargoLogSheetHdrEBean cargologSheetHeader;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="empno",insertable=false,updatable=false)
	private CHLPEmployeeEBean employeeNo;
	
	
	
	public String getEmp_srlno() {
		return emp_srlno;
	}

	public void setEmp_srlno(String emp_srlno) {
		this.emp_srlno = emp_srlno;
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getEmpno() {
		return empno;
	}

	public void setEmpno(String empno) {
		this.empno = empno;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getEmp_name() {
		if(this.employeeNo != null)
			return this.employeeNo.getEmployee_name();
		return emp_name;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public String getJob_name() {
		if(this.employeeNo != null)
			return this.employeeNo.getDesignation_name();
		return job_name;
	}

	public void setJob_name(String job_name) {
		this.job_name = job_name;
	}

	public CargoLogSheetHdrEBean getCargologSheetHeader() {
		return cargologSheetHeader;
	}

	public void setCargologSheetHeader(CargoLogSheetHdrEBean cargologSheetHeader) {
		this.cargologSheetHeader = cargologSheetHeader;
	}

	public CHLPEmployeeEBean getEmployeeNo() {
		return employeeNo;
	}

	public void setEmployeeNo(CHLPEmployeeEBean employeeNo) {
		this.employeeNo = employeeNo;
	}

	public String getGang_no() {
		return gang_no;
	}

	public void setGang_no(String gang_no) {
		this.gang_no = gang_no;
	}
}
