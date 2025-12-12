package model.chlp.master.yearlyroster;

import java.io.Serializable;
import java.util.Date;

public class CHLPYearlyShiftRosterDetailPK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String employee_roll; 
	private Date current_shift_date; 
	
	public CHLPYearlyShiftRosterDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public CHLPYearlyShiftRosterDetailPK(String employee_roll,
			Date current_shift_date) {
		super();
		this.employee_roll = employee_roll;
		this.current_shift_date = current_shift_date;
	}

	public int hashCode() {
        return (int) employee_roll.hashCode() + current_shift_date.hashCode() ;
    }

    public boolean equals(Object obj) {
        if (obj == this) 
        	return true;
        if (!(obj instanceof CHLPYearlyShiftRosterDetailPK)) 
        	return false;
        if (obj == null) 
        	return false;
        CHLPYearlyShiftRosterDetailPK pk = (CHLPYearlyShiftRosterDetailPK) obj;
        return pk.employee_roll.equals(employee_roll) && pk.current_shift_date.equals(current_shift_date);
    }
	
	public String getEmployee_roll() {
		return employee_roll;
	}

	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	}

	public Date getCurrent_shift_date() {
		return current_shift_date;
	}

	public void setCurrent_shift_date(Date current_shift_date) {
		this.current_shift_date = current_shift_date;
	}


}
