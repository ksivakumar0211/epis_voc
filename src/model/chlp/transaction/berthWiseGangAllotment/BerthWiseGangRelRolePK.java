package model.chlp.transaction.berthWiseGangAllotment;

import java.io.Serializable;

public class BerthWiseGangRelRolePK implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String indent_code; 
	private String employee_roll;
	
	
	public BerthWiseGangRelRolePK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public BerthWiseGangRelRolePK(String indent_code, String employee_roll) {
		super();
		this.indent_code = indent_code;
		this.employee_roll = employee_roll;
	}
	
	public int hashCode() {
        return (int) indent_code.hashCode() + employee_roll.hashCode() ;
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof BerthWiseGangRelRolePK)) 
        	return false;
        if (obj == null) 
        	return false;
        BerthWiseGangRelRolePK pk = (BerthWiseGangRelRolePK) obj;
        return pk.indent_code.equals(indent_code) && pk.employee_roll.equals(employee_roll);
    }

	public String getIndent_code() {
		return indent_code;
	}
	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}
	public String getEmployee_roll() {
		return employee_roll;
	}
	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	} 
	
}
