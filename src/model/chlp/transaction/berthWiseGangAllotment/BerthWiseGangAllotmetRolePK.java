package model.chlp.transaction.berthWiseGangAllotment;

import java.io.Serializable;

public class BerthWiseGangAllotmetRolePK implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String berth_gang_allot_id; 
	private String employee_roll;
	
	
	public BerthWiseGangAllotmetRolePK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public BerthWiseGangAllotmetRolePK(String berth_gang_allot_id,
			String employee_roll) {
		super();
		this.berth_gang_allot_id = berth_gang_allot_id;
		this.employee_roll = employee_roll;
	}

	
	public int hashCode() {
        return (int) berth_gang_allot_id.hashCode() + employee_roll.hashCode() ;
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof BerthWiseGangAllotmetRolePK)) 
        	return false;
        if (obj == null) 
        	return false;
        BerthWiseGangAllotmetRolePK pk = (BerthWiseGangAllotmetRolePK) obj;
        return pk.berth_gang_allot_id.equals(berth_gang_allot_id) && pk.employee_roll.equals(employee_roll);
    }

	public String getBerth_gang_allot_id() {
		return berth_gang_allot_id;
	}
	public void setBerth_gang_allot_id(String berth_gang_allot_id) {
		this.berth_gang_allot_id = berth_gang_allot_id;
	}
	public String getEmployee_roll() {
		return employee_roll;
	}
	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	} 

}
