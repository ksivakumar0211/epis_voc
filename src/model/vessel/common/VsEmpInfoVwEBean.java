package model.vessel.common;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.vessel.transaction.berthMeeting.BerthMeetingEmployeeListDtlEBean;

@Entity
@Table(name="VS_EMPINFO_VW")
public class VsEmpInfoVwEBean implements Serializable{


	private static final long serialVersionUID = 1L;
	
	
	@Id
	private String employee_roll;
	private String employee_name;
	private String department_name;
	private String designation_name;
	private String type;

	//Getter Setters Start
	
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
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
	
	public String getDepartment_name() {
		return department_name;
	}
	public void setDepartment_name(String department_name) {
		this.department_name = department_name;
	}
	public String getDesignation_name() {
		return designation_name;
	}
	public void setDesignation_name(String designation_name) {
		this.designation_name = designation_name;
	}
	
	//Getter Setter End
	
	//Berth Meeting Starts: Mapping
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="employee_roll")
	@Transient private BerthMeetingEmployeeListDtlEBean berthMeetEmpListDtlEBean;

	//Berth Meeting Ends: Mapping
	
	//Getter Setters For BerthMeetingEmployeeDtlListEBean Starts
	public BerthMeetingEmployeeListDtlEBean getBerthMeetEmpListDtlEBean() {
		return berthMeetEmpListDtlEBean;
	}

	public void setBerthMeetEmpListDtlEBean(
			BerthMeetingEmployeeListDtlEBean berthMeetEmpListDtlEBean) {
		this.berthMeetEmpListDtlEBean = berthMeetEmpListDtlEBean;
	}
	//Getter Setters For BerthMeetingEmployeeDtlListEBean Ends
	
}
