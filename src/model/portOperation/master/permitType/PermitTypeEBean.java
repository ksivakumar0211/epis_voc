/*********************************************************************
*
* File Name:				PermitTypeEBean.java
* Date of Creation:		    26-JUN-2012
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

package model.portOperation.master.permitType;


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

import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.master.permitLicenseTollRate.PermitLicenseTollRateEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="PO_M_PERMIT_TYPE") 
public class PermitTypeEBean implements IAuditEBean,Serializable {
		
	private static final long serialVersionUID = 1L;
	
	
	@Id	private String permit_type_id; // PK		 
	
	private String permit_type_desc;
	private String no_of_days;
	private String active_flag;
	private String permit_amt;	
	private String currency_cd;
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String activeFlagDesc;
	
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
	
	// Prosenjit Start //
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "permit_type_id")
		@Transient private PermitLicenseTollRateEBean permitTollEBean;
	// Prosenjit End //
	
	public String getPermit_type_id() {
		return permit_type_id;
	}
	public void setPermit_type_id(String permit_type_id) {
		this.permit_type_id = permit_type_id;
	}
	public String getPermit_type_desc() {
		return permit_type_desc;
	}
	public void setPermit_type_desc(String permit_type_desc) {
		this.permit_type_desc = permit_type_desc;
	}
	public String getNo_of_days() {
		return no_of_days;
	}
	public void setNo_of_days(String no_of_days) {
		this.no_of_days = no_of_days;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getPermit_amt() {
		return permit_amt;
	}
	public void setPermit_amt(String permit_amt) {
		this.permit_amt = permit_amt;
	}
	public String getCurrency_cd() {
		return currency_cd;
	}
	public void setCurrency_cd(String currency_cd) {
		this.currency_cd = currency_cd;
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
	public PermitLicenseTollRateEBean getPermitTollEBean() {
		return permitTollEBean;
	}
	public void setPermitTollEBean(PermitLicenseTollRateEBean permitTollEBean) {
		this.permitTollEBean = permitTollEBean;
	}
	
	
		
}
