package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;

public class CargoLogSheetEmployeeViewPk implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String employee_roll;
	
	@Temporal(TemporalType.DATE)
	private Date current_shift_date;
	private String shift_id;
	
	public CargoLogSheetEmployeeViewPk() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public CargoLogSheetEmployeeViewPk(String employee_roll,
			Date current_shift_date, String shift_id) {
		super();
		this.employee_roll = employee_roll;
		this.current_shift_date = current_shift_date;
		this.shift_id = shift_id;
	}
	
	@Override
	public int hashCode() {
		 return (int) employee_roll.hashCode() + current_shift_date.hashCode() + shift_id.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoLogSheetEmployeeViewPk)) return false;
        CargoLogSheetEmployeeViewPk pk = (CargoLogSheetEmployeeViewPk) obj;
        
        return pk.employee_roll.equals(employee_roll) && pk.current_shift_date.equals(current_shift_date) && shift_id.equals(shift_id) ;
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
	public String getShift_id() {
		return shift_id;
	}
	public void setShift_id(String shift_id) {
		this.shift_id = shift_id;
	}

	
	
}
