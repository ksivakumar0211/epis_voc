package model.view;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="CHLP_NON_ALLOCATED_EMP_VW") 
public class CHLPNonAllocatedEmployeeViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String employee_roll; 
	private String roll_no;
	private String priority_srl; 
	private String designation_id; 
	private String designation_name;
	private String employee_name;
	
	public String getEmployee_roll() {
		return employee_roll;
	}
	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	}
	public String getRoll_no() {
		return roll_no;
	}
	public void setRoll_no(String roll_no) {
		this.roll_no = roll_no;
	}
	public String getPriority_srl() {
		return priority_srl;
	}
	public void setPriority_srl(String priority_srl) {
		this.priority_srl = priority_srl;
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
	public String getEmployee_name() {
		return employee_name;
	}
	public void setEmployee_name(String employee_name) {
		this.employee_name = employee_name;
	}
	

}
