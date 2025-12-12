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
@Table(name="TEST_DEPT") 
public class EmpDeptEBean  implements IAuditEBean,Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	String dept_no;
	String dept_name;
	String del_flag;
	
	
	
	String created_by;
	String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Temporal(TemporalType.DATE)
	Date modified_on;
	
	
	@OneToOne
	@JoinColumn(name="dept_no")
    @Transient
	private EmployeeEBean employee;
	
	
	
	
	public String getDept_no() {
		return dept_no;
	}
	public void setDept_no(String dept_no) {
		this.dept_no = dept_no;
	}
	public String getDept_name() {
		return dept_name;
	}
	public void setDept_name(String dept_name) {
		this.dept_name = dept_name;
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
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public EmployeeEBean getEmployee() {
		return employee;
	}
	public void setEmployee(EmployeeEBean employee) {
		this.employee = employee;
	}
	
}
