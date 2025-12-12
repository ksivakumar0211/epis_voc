package model.employee;

import java.io.Serializable;

public class EmpSkilPK  implements Serializable {
	
    private String emp_id,emp_skil_id;
    
	public EmpSkilPK(String emp_id, String emp_skil_id) {
		super();
		this.emp_id = emp_id;
		this.emp_skil_id = emp_skil_id;
	}

	public EmpSkilPK() {super();}

	public String getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}

	public String getEmp_skil_id() {
		return emp_skil_id;
	}

	public void setEmp_skil_id(String emp_skil_id) {
		this.emp_skil_id = emp_skil_id;
	}
	public int hashCode() {
        return (int) emp_id.hashCode() + emp_skil_id.hashCode();
    }

    public boolean equals(Object obj) {
    	
        if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof EmpDependentPK)) return false;

        EmpSkilPK pk = (EmpSkilPK) obj;
        return pk.emp_id.equals(emp_id) && pk.emp_skil_id.equals(emp_skil_id);
    }
}
