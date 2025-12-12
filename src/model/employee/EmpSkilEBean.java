package model.employee;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@IdClass(EmpSkilPK.class)
@Table(name="TEST_EMP_SKILS") 
public class EmpSkilEBean   implements IAuditEBean,Serializable {

	private static final long serialVersionUID = 4119131162075859949L;
	
	@Id 
	private String emp_skil_id;
	@Id private String emp_id;
	
	private String  skil, exp_in_months; 
	
	String created_by;
	String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Temporal(TemporalType.DATE)
	Date modified_on;

	@ManyToOne
	@JoinColumn(name="emp_id", insertable=false, updatable=false)
	private EmployeeEBean employee;
    
	
	public String getEmp_skil_id() {
		return emp_skil_id;
	}
	public void setEmp_skil_id(String emp_skil_id) {
		this.emp_skil_id = emp_skil_id;
	}
	public String getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}
	public String getSkil() {
		return skil;
	}
	public void setSkil(String skil) {
		this.skil = skil;
	}
	public String getExp_in_months() {
		return exp_in_months;
	}
	public void setExp_in_months(String exp_in_months) {
		this.exp_in_months = exp_in_months;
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
    public String toString() {
        return "emp id: " + getEmp_id()+ " skil id: " + getEmp_skil_id() +
               " dep name: " + getSkil();
    }

	public EmployeeEBean getEmployee() {
		return employee;
	}
	public void setEmployee(EmployeeEBean employee) {
		this.employee = employee;
	}

}
