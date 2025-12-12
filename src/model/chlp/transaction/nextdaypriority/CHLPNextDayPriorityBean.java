/*********************************************************************
*
* File Name:				CHLPNextDayPriorityBean.java
* Date of Creation:		    25-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent form bean data.  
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
package model.chlp.transaction.nextdaypriority;

import java.io.Serializable;
import java.util.Date;

import model.util.IAuditEBean;
import model.util.ModelUtil;

public class CHLPNextDayPriorityBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6651600568823595988L;
	
	private String shiftId;
	private String shiftName;
	//private String designationId;
	//private String designationName;
	private String departmentId;
	private String departmentName;
	private String zoneId;
	private String createdById;
	private Date priorityGenDate;
	private String priorityGenDate_s;

	/**
	 * @return the shiftId
	 */
	public String getShiftId() {
		return shiftId;
	}
	/**
	 * @param shiftId the shiftId to set
	 */
	public void setShiftId(String shiftId) {
		this.shiftId = shiftId;
	}
	
	
	/**
	 * @return the shiftName
	 */
	public String getShiftName() {
		return shiftName;
	}
	/**
	 * @param shiftName the shiftName to set
	 */
	public void setShiftName(String shiftName) {
		this.shiftName = shiftName;
	}
	
	
	/**
	 * @return the designationId
	 */
//	public String getDesignationId() {
//		return designationId;
//	}
	/**
	 * @param designationId the designationId to set
	 */
//	public void setDesignationId(String designationId) {
//		this.designationId = designationId;
//	}
	
	
	/**
	 * @return the designationName
	 */
//	public String getDesignationName() {
//		return designationName;
//	}
	/**
	 * @param designationName the designationName to set
	 */
//	public void setDesignationName(String designationName) {
//		this.designationName = designationName;
//	}
	
	
	/**
	 * @return the departmentId
	 */
	public String getDepartmentId() {
		return departmentId;
	}
	/**
	 * @param departmentId the departmentId to set
	 */
	public void setDepartmentId(String departmentId) {
		this.departmentId = departmentId;
	}
	
	
	/**
	 * @return the departmentName
	 */
	public String getDepartmentName() {
		return departmentName;
	}
	/**
	 * @param departmentName the departmentName to set
	 */
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	
	/**
	 * @return the zoneId
	 */
	public String getZoneId() {
		return zoneId;
	}
	/**
	 * @param zoneId the zoneId to set
	 */
	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}
	/**
	 * @return the createdById
	 */
	public String getCreatedById() {
		return createdById;
	}
	/**
	 * @param createdById the createdById to set
	 */
	public void setCreatedById(String createdById) {
		this.createdById = createdById;
	}

	/**
	 * @return the priorityGenDate
	 */
	public Date getPriorityGenDate() {
		return priorityGenDate;
	}

	/**
	 * @param priorityGenDate the priorityGenDate to set
	 */
	public void setPriorityGenDate(Date priorityGenDate) {
		this.priorityGenDate = priorityGenDate;
	}
	
	/**
	 * @return the priorityGenDate_s
	 */
	public String getPriorityGenDate_s() {
		priorityGenDate_s = ModelUtil.dateYYYYToString(this.priorityGenDate);
		return priorityGenDate_s;
	}
	/**
	 * @param priorityGenDate_s the priorityGenDate_s to set
	 */
	public void setPriorityGenDate_s(String priorityGenDate_s) {
		this.priorityGenDate_s = priorityGenDate_s;
		this.priorityGenDate = ModelUtil.stringToDateYYYY(priorityGenDate_s);
	}
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setCreated_by(String created_by) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setModified_by(String modified_by) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setCreated_on(Date created_on) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void setModified_on(Date modified_on) {
		// TODO Auto-generated method stub
		
	}
   	
}
