package model.student;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.employee.EmployeeDependentEBean;
import model.util.IAuditEBean;


@Entity
@IdClass(StudentHobbyPK.class)
@Table(name="TEST_DEPENDENT_HOBBY")
public class StudentHobbyEBean implements IAuditEBean,Serializable{

	 private static final long serialVersionUID = 1L;
	 
	 @Id private String emp_id;
	 @Id private String emp_dep_id ;
	 @Id private String  hobby_id;
	 private String  hobby_name;
	
	 String created_by;
	 String modified_by; 
	 @Temporal(TemporalType.TIMESTAMP)
	 private Date created_on;
	 @Temporal(TemporalType.DATE)
	 Date modified_on;
	
	@ManyToOne
	//@JoinColumns({@JoinColumn(name="emp_dep_id", insertable=false, updatable=false)})
	
	@JoinColumns({@JoinColumn(name="emp_id",referencedColumnName="emp_id", insertable=false, updatable=false),
		          @JoinColumn(name="emp_dep_id",referencedColumnName="emp_dep_id", insertable=false, updatable=false)
		        })
    private EmployeeDependentEBean employeeDependent;

	public String getEmp_dep_id() {
		return emp_dep_id;
	}

	public void setEmp_dep_id(String emp_dep_id) {
		this.emp_dep_id = emp_dep_id;
	}

	public String getHobby_id() {
		return hobby_id;
	}

	public void setHobby_id(String hobby_id) {
		this.hobby_id = hobby_id;
	}

	public String getHobby_name() {
		return hobby_name;
	}

	public void setHobby_name(String hobby_name) {
		this.hobby_name = hobby_name;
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

	public EmployeeDependentEBean getEmployeeDependent() {
		return employeeDependent;
	}

	public void setEmployeeDependent(EmployeeDependentEBean employeeDependent) {
		this.employeeDependent = employeeDependent;
	}

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}
	
	
}
