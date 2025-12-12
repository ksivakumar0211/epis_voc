package model.student;

import java.io.Serializable;

public class StudentHobbyPK implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String emp_id;
	private String emp_dep_id ;
	private String  hobby_id;
	 
	 
	public StudentHobbyPK(String emp_id, String emp_dep_id, String hobby_id) {
		super();
		this.emp_id = emp_id;
		this.emp_dep_id = emp_dep_id;
		this.hobby_id = hobby_id;
	}

	public StudentHobbyPK() {super();}
	
	public StudentHobbyPK(String emp_dep_id, String hobby_id) {
		super();
		this.emp_dep_id = emp_dep_id;
		this.hobby_id = hobby_id;
	}
	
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
	
	
	public int hashCode() {
        return (int) emp_id.hashCode() + emp_dep_id.hashCode() + hobby_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof StudentHobbyPK)) return false;
        StudentHobbyPK pk = (StudentHobbyPK) obj;
        return pk.emp_id.equals(emp_id) && pk.emp_dep_id.equals(emp_dep_id) && pk.hobby_id.equals(hobby_id);
    }

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	
	
}
