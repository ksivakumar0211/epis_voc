/*********************************************************************
*
* File Name:				LogSheetReconciliationLogSheetViewEBean.java
* Date of Creation:		    08-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database.  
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

package model.portOperation.transaction.logSheetReconciliation;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(LogSheetReconciliationLogSheetViewPK.class)
@Table(name = "PO_T_RECONCILE_LOGSHEET_VW")
public class LogSheetReconciliationLogSheetViewEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String logsheet_no, cargo_description; /* Composite PK */
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date log_sheet_date;
	@Transient
	String log_sheet_date_s;
	
	private String shift;
	private String location;
	private String cargo_srl_no;
	private String quantity;
	private String uom;	
	private String uom_desc;
	private String location_cd;
	
	public String getLogsheet_no() {
		return logsheet_no;
	}
	public void setLogsheet_no(String logsheet_no) {
		this.logsheet_no = logsheet_no;
	}
	public Date getLog_sheet_date() {
		return log_sheet_date;
	}
	public void setLog_sheet_date(Date log_sheet_date) {
		this.log_sheet_date = log_sheet_date;
	}
	public String getLog_sheet_date_s() {
		return ModelUtil.dateYYYYToString(this.log_sheet_date);
//		return log_sheet_date_s;
	}
	public void setLog_sheet_date_s(String log_sheet_date_s) {
		this.log_sheet_date = ModelUtil.stringToDateYYYY(log_sheet_date_s);
		this.log_sheet_date_s = log_sheet_date_s;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getCargo_srl_no() {
		return cargo_srl_no;
	}
	public void setCargo_srl_no(String cargo_srl_no) {
		this.cargo_srl_no = cargo_srl_no;
	}
	public String getCargo_description() {
		return cargo_description;
	}
	public void setCargo_description(String cargo_description) {
		this.cargo_description = cargo_description;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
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
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getLocation_cd() {
		return location_cd;
	}
	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}	
}
