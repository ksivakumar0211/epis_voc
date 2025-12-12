package model.employee;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.student.StudentFriendEBean;
import model.student.StudentHobbyEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(EmpDependentPK.class)
@Table(name="TEST_EMP_DEPENDENT")
public class EmployeeDependentEBean  implements IAuditEBean,Serializable {

	private static final long serialVersionUID = 1L;
	@Id private String emp_dep_id;
	@Id private String emp_id;
	
	private String name,gender,relation; 

	@ManyToOne
	@JoinColumns({@JoinColumn(name="emp_id", insertable=false, updatable=false)})
    private EmployeeEBean employee;
	
	@OneToMany(mappedBy="employeeDependent",cascade=CascadeType.ALL)
    private List<StudentFriendEBean> friend;
	
	@OneToMany(mappedBy="employeeDependent",cascade=CascadeType.ALL)
    private List<StudentHobbyEBean> hobby; 
	

	String created_by;
	String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Temporal(TemporalType.DATE)
	Date modified_on;
	
	// FOR NON -DB Field
	@Transient
	String gender_desc;
	@Transient
	String relation_desc;
	
	public String getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}
	public String getEmp_dep_id() {
		return emp_dep_id;
	}
	public void setEmp_dep_id(String emp_dep_id) {
		this.emp_dep_id = emp_dep_id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getRelation() {
		return relation;
	}
	public void setRelation(String relation) {
		this.relation = relation;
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
	public String getGender_desc() {
		if(this.gender!=null){
			if(this.gender.equals("M"))
			  return "Male";
			else if(this.gender.equals("F"))
				return "Female";
			else
				return "Others";
		}
		
		return "...";

	}
	public void setGender_desc(String gender_desc) {
		this.gender_desc = gender_desc;
	}
	public String getRelation_desc() {
		if(this.relation!=null){
			if(this.relation.equals("FAT"))
			  return "Father";
			else if(this.relation.equals("MOT"))
				return "Mother";
			else if(this.relation.equals("BRO"))
				return "Brother";
			else if(this.relation.equals("SIS"))
				return "Sister";
			else if(this.relation.equals("DTR"))
				return "Daughter";
			else if(this.relation.equals("SON"))
				return "Son";
			else if(this.relation.equals("WIF"))
				return "Wife";
		}
		
		return "...";
	}
	public void setRelation_desc(String relation_desc) {
		this.relation_desc = relation_desc;
	}
    public String toString() {
        return "emp id: " + getEmp_id()+ " dep id: " + getEmp_dep_id() +
               " dep name: " + getName();
    }

	public EmployeeEBean getEmployee() {
		return employee;
	}
	public void setEmployee(EmployeeEBean employee) {
		this.employee = employee;
	}
	public List<StudentFriendEBean> getFriend() {
		return friend;
	}
	public void setFriend(List<StudentFriendEBean> friend) {
		this.friend = friend;
	}
	public List<StudentHobbyEBean> getHobby() {
		return hobby;
	}
	public void setHobby(List<StudentHobbyEBean> hobby) {
		this.hobby = hobby;
	}
    
}
