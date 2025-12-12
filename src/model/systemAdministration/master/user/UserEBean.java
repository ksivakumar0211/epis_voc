/*********************************************************************
*
* File Name:				UserEBean.java
* Date of Creation:		    07-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.systemAdministration.master.user;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.systemAdministration.transaction.moduleAllocation.ModuleAllocationEBean;
import model.util.IAuditEBean;

@Entity
@Table(name = "TC_GN_M_USER")
public class UserEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String user_id; // PK
	
	private String login_id;
	private String login_password;	
	private String email_id;
	private String theme;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String active_flag;
	private String user_name;
	private String agent_cd;
	private String ic_number;
	private String admin_user;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date start_date;
	@Temporal(TemporalType.TIMESTAMP)
	private Date end_date;
	
	private String employee_roll;
	private String ext_int_flag;
	
	@Transient
	private String reEnterLoginPassword,selectedZoneID,zoneName,themeDesc,activeFlagDesc,defaultZoneID,defaultZoneName,selectedZoneName,oldPassword;
	@Transient
	String employeeRollOrAgentCd,designation_id,designation_name,ext_int_flagDesc;
	
	public String getExt_int_flagDesc() {
		return ext_int_flagDesc;
	}
	public void setExt_int_flagDesc(String ext_int_flagDesc) {
		this.ext_int_flagDesc = ext_int_flagDesc;
	}
	@Transient
	Date lastLoginDate;
	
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
	/* *****************************************
	 * Detail Part 
	 * *****************************************/	
	@OneToMany(mappedBy="userEBean",cascade=CascadeType.ALL)
	private List<UserDetailZoneEBean> userDetailZones;
	
	/* *****************************************
	 * Detail Part 
	 * *****************************************/
		
	@OneToMany(mappedBy="usrEBean",cascade=CascadeType.ALL)
	private List<ModuleAllocationEBean> moduleAllocationEBean;
	
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public String getLogin_id() {
		return login_id;
	}
	public void setLogin_id(String login_id) {
		this.login_id = login_id;
	}
	public String getLogin_password() {
		return login_password;
	}
	public void setLogin_password(String login_password) {
		this.login_password = login_password;
	}
	public String getEmail_id() {
		return email_id;
	}
	public void setEmail_id(String email_id) {
		this.email_id = email_id;
	}
	public String getTheme() {
		return theme;
	}
	public void setTheme(String theme) {
		this.theme = theme;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getIc_number() {
		return ic_number;
	}
	public void setIc_number(String ic_number) {
		this.ic_number = ic_number;
	}
	public String getAdmin_user() {
		return admin_user;
	}
	public void setAdmin_user(String admin_user) {
		this.admin_user = admin_user;
	}
	public Date getStart_date() {
		return start_date;
	}
	public void setStart_date(Date start_date) {
		this.start_date = start_date;
	}
	public Date getEnd_date() {
		return end_date;
	}
	public void setEnd_date(Date end_date) {
		this.end_date = end_date;
	}
	public String getReEnterLoginPassword() {
		return reEnterLoginPassword;
	}
	public void setReEnterLoginPassword(String reEnterLoginPassword) {
		this.reEnterLoginPassword = reEnterLoginPassword;
	}
	public Date getLastLoginDate() {
		return lastLoginDate;
	}
	public void setLastLoginDate(Date lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}
	public String getSelectedZoneID() {
		return selectedZoneID;
	}
	public void setSelectedZoneID(String selectedZoneID) {
		this.selectedZoneID = selectedZoneID;
	}
	public List<UserDetailZoneEBean> getUserDetailZones() {
		return userDetailZones;
	}
	public void setUserDetailZones(List<UserDetailZoneEBean> userDetailZones) {
		this.userDetailZones = userDetailZones;
	}
	public String getZoneName() {
		return zoneName;
	}
	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}
	public String getThemeDesc() {
		if(this.theme != null)
		{
			if(this.theme.equals("them_1"))
				return "Blue";
			else if(this.theme.equals("them_2"))
				return "Green";
			if(this.theme.equals("them_4"))
				return "Black";
			else
				return "...";
		}
		return themeDesc;
	}
	public void setThemeDesc(String themeDesc) {
		this.themeDesc = themeDesc;
	}
	public String getActiveFlagDesc() {
		if(this.active_flag != null)
		{
			if(this.active_flag.equals("Y"))
				return "Yes";
			else if(this.active_flag.equals("N"))
				return "No";
			else 
				return "...";
		}
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	public String getEmployee_roll() {
		return employee_roll;
	}
	public void setEmployee_roll(String employee_roll) {
		this.employee_roll = employee_roll;
	}
	public String getExt_int_flag() {
		return ext_int_flag;
	}
	public void setExt_int_flag(String ext_int_flag) {		
		this.ext_int_flag = ext_int_flag;
	}
	public List<ModuleAllocationEBean> getModuleAllocationEBean() {
		return moduleAllocationEBean;
	}
	public void setModuleAllocationEBean(
			List<ModuleAllocationEBean> moduleAllocationEBean) {
		this.moduleAllocationEBean = moduleAllocationEBean;
	}
	public String getDefaultZoneID() {
		return defaultZoneID;
	}
	public void setDefaultZoneID(String defaultZoneID) {
		this.defaultZoneID = defaultZoneID;
	}
	public String getDefaultZoneName() {
		return defaultZoneName;
	}
	public void setDefaultZoneName(String defaultZoneName) {
		this.defaultZoneName = defaultZoneName;
	}
	public String getSelectedZoneName() {
		return selectedZoneName;
	}
	public void setSelectedZoneName(String selectedZoneName) {
		this.selectedZoneName = selectedZoneName;
	}
	public String getOldPassword() {
		return oldPassword;
	}
	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}
	public String getEmployeeRollOrAgentCd() {

		return employeeRollOrAgentCd;
		
	}
	public void setEmployeeRollOrAgentCd(String employeeRollOrAgentCd) {
		this.employeeRollOrAgentCd = employeeRollOrAgentCd;
	}
}
