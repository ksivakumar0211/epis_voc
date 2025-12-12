/*********************************************************************
*
* File Name:				ConsigneeExporterMasterEBean.java
* Date of Creation:		    11-FEB-2013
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

package model.cargoOperation.master.consigneeExporterMaster;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="PO_M_CONSIGNEE_EXPORT")

public class ConsigneeExporterMasterEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id private String consignee_code; // PK
	
	private String consign_name;
	private String consign_add1;       
	private String consign_add2;       
	private String consign_add3;       
	private String consign_export_flag;
	private String active_flag;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	// Non-DB fields //
	@Transient private String consignExportFlagDesc;
	@Transient private String activeFlagDesc;
	//**************//
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "consignee_code")
	@Transient private WharfageChargesCargoEBean consig;

	
	// Ayan End
	/** Prosenjit one-to-one mapping start for ManEntryReqcacEBean **/
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "consignee_code")
	@Transient private ManEntryReqcacEBean consigneeForManReqcac;
	
	/** Prosenjit one-to-one mapping end for ManEntryReqcacEBean **/
	
	public String getConsignee_code() {
		return consignee_code;
	}
	public void setConsignee_code(String consignee_code) {
		this.consignee_code = consignee_code;
	}
	public String getConsign_name() {
		return consign_name;
	}
	public void setConsign_name(String consign_name) {
		this.consign_name = consign_name;
	}
	public String getConsign_add1() {
		return consign_add1;
	}
	public void setConsign_add1(String consign_add1) {
		this.consign_add1 = consign_add1;
	}
	public String getConsign_add2() {
		return consign_add2;
	}
	public void setConsign_add2(String consign_add2) {
		this.consign_add2 = consign_add2;
	}
	public String getConsign_add3() {
		return consign_add3;
	}
	public void setConsign_add3(String consign_add3) {
		this.consign_add3 = consign_add3;
	}
	public String getConsign_export_flag() {
		return consign_export_flag;
	}
	public void setConsign_export_flag(String consign_export_flag) {
		this.consign_export_flag = consign_export_flag;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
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
	public String getConsignExportFlagDesc() {
		if(this.consign_export_flag != null)
		{
			if(this.consign_export_flag.equals("C"))
				return "Consignee";
			else 
				if(this.consign_export_flag.equals("E"))
					return "Exporter";
			else 
					if(this.consign_export_flag.equals("B"))
						return "Both";
			else
					return "...";
		}
		return consignExportFlagDesc;
	}
	public void setConsignExportFlagDesc(String consignExportFlagDesc) {
		this.consignExportFlagDesc = consignExportFlagDesc;
	}
	public String getActiveFlagDesc() {
		if(this.active_flag != null)
		{
			if(this.active_flag.equals("Y"))
				return "Yes";
			else 
				if(this.active_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	public WharfageChargesCargoEBean getConsig() {
		return consig;
	}
	public void setConsig(WharfageChargesCargoEBean consig) {
		this.consig = consig;
	}
	public ManEntryReqcacEBean getConsigneeForManReqcac() {
		return consigneeForManReqcac;
	}
	public void setConsigneeForManReqcac(ManEntryReqcacEBean consigneeForManReqcac) {
		this.consigneeForManReqcac = consigneeForManReqcac;
	}
	
	
}
