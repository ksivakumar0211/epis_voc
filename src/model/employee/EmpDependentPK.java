package model.employee;//TEST

import java.io.Serializable;

public class EmpDependentPK implements Serializable {
	private String emp_id;
	private String emp_dep_id;

	public EmpDependentPK() {
		super();
	}

	public EmpDependentPK(String emp_id, String emp_dep_id) {
		super();
		this.emp_id = emp_id;
		this.emp_dep_id = emp_dep_id;
	}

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
	public int hashCode() {
        return (int) emp_id.hashCode() + emp_dep_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof EmpDependentPK)) return false;
        EmpDependentPK pk = (EmpDependentPK) obj;
        return pk.emp_id.equals(emp_id) && pk.emp_dep_id.equals(emp_dep_id);
    }


}
