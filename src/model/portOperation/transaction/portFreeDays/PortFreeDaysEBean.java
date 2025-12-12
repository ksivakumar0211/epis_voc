/*********************************************************************
*
* File Name:				PortFreeDaysEBean.java
* Date of Creation:		    24-JULY-2012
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

package model.portOperation.transaction.portFreeDays;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_T_FREE_DAYS_TR") 

public class PortFreeDaysEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String free_day_id; //PK
	private String free_day_cat; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date free_frm_dt;
	//	FOR NON - DB Field
	@Transient private String free_frm_dt_s;
	@Temporal(TemporalType.TIMESTAMP)
	private Date free_to_dt;
	//	FOR NON - DB Field
	@Transient private String free_to_dt_s;
	private String remarks; 
	private String free_day_activity; 
	private String free_day_closure; 
	private String zone_id;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String categoryDesc;
	
	public String getFree_day_id() {
		return free_day_id;
	}
	public void setFree_day_id(String free_day_id) {
		this.free_day_id = free_day_id;
	}
	public String getFree_day_cat() {
		return free_day_cat;
	}
	public void setFree_day_cat(String free_day_cat) {
		this.free_day_cat = free_day_cat;
	}
	public Date getFree_frm_dt() {
		return free_frm_dt;
	}
	public void setFree_frm_dt(Date free_frm_dt) {
		this.free_frm_dt = free_frm_dt;
	}
	public String getFree_frm_dt_s() {
		this.free_frm_dt_s = ModelUtil.dateYYYYToString(free_frm_dt);
		return free_frm_dt_s;
	}
	public void setFree_frm_dt_s(String free_frm_dt_s) {
		this.free_frm_dt_s = free_frm_dt_s;
		this.free_frm_dt = ModelUtil.stringToDateYYYY(free_frm_dt_s);
	}
	public Date getFree_to_dt() {
		return free_to_dt;
	}
	public void setFree_to_dt(Date free_to_dt) {
		this.free_to_dt = free_to_dt;
	}
	public String getFree_to_dt_s() {
		this.free_to_dt_s = ModelUtil.dateYYYYToString(free_to_dt);
		return free_to_dt_s;
	}
	public void setFree_to_dt_s(String free_to_dt_s) {
		this.free_to_dt_s = free_to_dt_s;
		this.free_to_dt = ModelUtil.stringToDateYYYY(free_to_dt_s);
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getFree_day_activity() {
		return free_day_activity;
	}
	public void setFree_day_activity(String free_day_activity) {
		this.free_day_activity = free_day_activity;
	}
	public String getFree_day_closure() {
		return free_day_closure;
	}
	public void setFree_day_closure(String free_day_closure) {
		this.free_day_closure = free_day_closure;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	public String getCategoryDesc() {
		if(this.free_day_cat != null)
		{
			if(this.free_day_cat.equalsIgnoreCase("P"))
				return "Port Problem" ;
			else if(this.free_day_cat.equalsIgnoreCase("S"))
					return "Special" ;
			else
				return "....";
		}
		return categoryDesc;
	}
	public void setCategoryDesc(String categoryDesc) {
		this.categoryDesc = categoryDesc;
	}
}
