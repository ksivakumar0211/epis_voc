/*********************************************************************
*
* File Name:				LogSheetReconciliationIGMViewEBean.java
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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name = "PO_T_RECONCILE_IGM_VW")
public class LogSheetReconciliationIGMViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String igm_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient
	String igm_date_s;
	
	private String line_no;
	private String sub_line_no;
	private String cargo_desc;
	private String tonnage;
	
	private String vcn;
	
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public Date getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}
	public String getIgm_date_s() {
		return ModelUtil.dateYYYYToString(this.igm_date);
//		return igm_date_s;
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date = ModelUtil.stringToDateYYYY(igm_date_s);
		this.igm_date_s = igm_date_s;
	}
	public String getLine_no() {
		return line_no;
	}
	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}
	public String getSub_line_no() {
		return sub_line_no;
	}
	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getTonnage() {
		return tonnage;
	}
	public void setTonnage(String tonnage) {
		this.tonnage = tonnage;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
}
