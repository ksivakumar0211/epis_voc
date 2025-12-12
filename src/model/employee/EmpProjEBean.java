package model.employee;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@Table(name="TEST_EMP_PROJECT")
public class EmpProjEBean   implements IAuditEBean,Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id 
	String staff_no;
	String proj_name;
	
	String created_by;
	String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Temporal(TemporalType.DATE)
	Date modified_on;
	
	
	
	@OneToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="staff_no")
    @Transient
	private EmployeeEBean employee;
	
	
	
	
	
	public String getStaff_no() {
		return staff_no;
	}
	public void setStaff_no(String staff_no) {
		this.staff_no = staff_no;
	}
	public String getProj_name() {
		return proj_name;
	}
	public void setProj_name(String proj_name) {
		this.proj_name = proj_name;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public EmployeeEBean getEmployee() {
		return employee;
	}
	public void setEmployee(EmployeeEBean employee) {
		this.employee = employee;
	}

}
