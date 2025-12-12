package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
//@IdClass(CargoLogSheetEmployeeViewPk.class)
@Table(name="PO_EMP_VW_187")
public class CargoLogSheetEmployeeViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String employee_roll;
	private String employee_name;
	private String designation_id;
	private String designation_name;
	
//	@Temporal(TemporalType.DATE)
//	@Id private Date current_shift_date;
//	@Transient private String current_shift_date_s;
//	
//	@Id private String shift_id;
	
	
	private String department_id;
	private String department_name;
	
	public String getEmployee_roll() {
		return employee_roll;
	}
	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	}
	public String getEmployee_name() {
		return employee_name;
	}
	public void setEmployee_name(String employee_name) {
		this.employee_name = employee_name;
	}
	public String getDesignation_id() {
		return designation_id;
	}
	public void setDesignation_id(String designation_id) {
		this.designation_id = designation_id;
	}
	public String getDesignation_name() {
		return designation_name;
	}
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}
//	public Date getCurrent_shift_date() {
//		return current_shift_date;
//	}
//	public void setCurrent_shift_date(Date current_shift_date) {
//		this.current_shift_date = current_shift_date;
//	}
//	public String getCurrent_shift_date_s() {
//		return current_shift_date_s;
//	}
//	public void setCurrent_shift_date_s(String current_shift_date_s) {
//		this.current_shift_date_s = current_shift_date_s;
//	}
//	public String getShift_id() {
//		return shift_id;
//	}
//	public void setShift_id(String shift_id) {
//		this.shift_id = shift_id;
//	}
	public String getDepartment_id() {
		return department_id;
	}
	public void setDepartment_id(String department_id) {
		this.department_id = department_id;
	}
	public String getDepartment_name() {
		return department_name;
	}
	public void setDepartment_name(String department_name) {
		this.department_name = department_name;
	}
}
