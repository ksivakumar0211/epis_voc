package model.student;

import java.io.Serializable;

import javax.persistence.Id;

import model.employee.EmpDependentPK;

public class StudentFriendPK  implements Serializable {

	 private String emp_id;
	 private String emp_dep_id ;
	 private String  frnd_id;
	 
	 
	public StudentFriendPK(String emp_id, String emp_dep_id, String frnd_id) {
		super();
		this.emp_id = emp_id;
		this.emp_dep_id = emp_dep_id;
		this.frnd_id = frnd_id;
	}

	public StudentFriendPK() {super();}
	
	public StudentFriendPK(String emp_dep_id, String frnd_id) {
		super();
		this.emp_dep_id = emp_dep_id;
		this.frnd_id = frnd_id;
	}
	
	public String getEmp_dep_id() {
		return emp_dep_id;
	}
	public void setEmp_dep_id(String emp_dep_id) {
		this.emp_dep_id = emp_dep_id;
	}
	public String getFrnd_id() {
		return frnd_id;
	}
	public void setFrnd_id(String frnd_id) {
		this.frnd_id = frnd_id;
	}
	
	
	public int hashCode() {
        return (int) emp_id.hashCode() + emp_dep_id.hashCode() + frnd_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof StudentFriendPK)) return false;
        StudentFriendPK pk = (StudentFriendPK) obj;
        return pk.emp_id.equals(emp_id) && pk.emp_dep_id.equals(emp_dep_id) && pk.frnd_id.equals(frnd_id);
    }

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	
}
