/*********************************************************************
*
* File Name:				PortFreeDaysView156EBean.java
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

import model.util.ModelUtil;

@Entity
@Table(name="PO_T_FREE_DAYS_vw156") 

public class PortFreeDaysView156EBean implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String free_day_id; //PK
	private String category; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date free_frm_dt;
	//	FOR NON - DB Field
	@Transient private String free_frm_dt_s;
	@Temporal(TemporalType.TIMESTAMP)
	private Date free_to_dt; 
	//	FOR NON - DB Field
	@Transient private String free_to_dt_s;
	private String remarks; 
	private String status;
	
	public String getFree_day_id() {
		return free_day_id;
	}
	public void setFree_day_id(String free_day_id) {
		this.free_day_id = free_day_id;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}
