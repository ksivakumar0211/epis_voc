/*********************************************************************
*
* File Name:				ExemptionEBean.java
* Date of Creation:		    27-APR-2012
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

package model.portOperation.master.exemption;


import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.service.ServiceEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_M_EXEMPTION") 

public class ExemptionEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	
	@Id	private String exemption_code; // PK		 
	
	private String cmb_srl_no;
	private String man_code;
	private String exemp_desc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date exemp_from_date;
	@Transient String exemp_from_date_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date exemp_to_date;
	@Transient String exemp_to_date_s; 
	
	private String exemp_pct;
	
	private String exemp_service_code;
	@Transient String exemp_service_code_desc;
	
	private String active_flag;
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	// Ayan Start
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "exemption_code")
		@Transient private ImportExportApplicationHeaderEBean importExport;
		
		// Added by Ayan as per instruction of Suman Da @ 08/09/2012 : Start
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "exemp_service_code", insertable = false, updatable = false)
		private ServiceEBean serviceBean;
		
		// Added by Ayan as per instruction of Suman Da @ 08/09/2012 : Start
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "exemption_code")
		@Transient private WharfageChargesCargoEBean wharf;
		
		
	// Ayan End
	
	public String getDelFlagDesc() {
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
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public String getExemption_code() {
		return exemption_code;
	}
	public void setExemption_code(String exemption_code) {
		this.exemption_code = exemption_code;
	}
	public String getCmb_srl_no() {
		return cmb_srl_no;
	}
	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}
	public String getMan_code() {
		return man_code;
	}
	public void setMan_code(String man_code) {
		this.man_code = man_code;
	}
	public String getExemp_desc() {
		return exemp_desc;
	}
	public void setExemp_desc(String exemp_desc) {
		this.exemp_desc = exemp_desc;
	}
	public Date getExemp_from_date() {
		return exemp_from_date;
	}
	public void setExemp_from_date(Date exemp_from_date) {
		this.exemp_from_date = exemp_from_date;
	}
	
//	public String getExemp_from_date_s() {
//		return ModelUtil.dateTimeToString(this.exemp_from_date);
//		//return dob_s;
//	}
//
//	public void setExemp_from_date_s(String exemp_from_date_s) {
//		this.exemp_from_date=ModelUtil.stringToDateTime(exemp_from_date_s);
//		//this.dob_s = dob_s;
//	}
	
//	public String getExemp_from_date_s() {
//		return ModelUtil.dateToString(this.exemp_from_date);
//	}
//
//	public void setExemp_from_date_s(String exemp_from_date_s) {
//		this.exemp_from_date=ModelUtil.stringToDate(exemp_from_date_s);
//	}
	
	public String getExemp_from_date_s() {
		return ModelUtil.dateYYYYToString(this.exemp_from_date);		
	}

	public void setExemp_from_date_s(String exemp_from_date_s) {
		this.exemp_from_date=ModelUtil.stringToDateYYYY(exemp_from_date_s);		
	}
	
	public Date getExemp_to_date() {
		return exemp_to_date;
	}
	public void setExemp_to_date(Date exemp_to_date) {
		this.exemp_to_date = exemp_to_date;
	}
	
	public String getExemp_to_date_s() {
		return ModelUtil.dateYYYYToString(this.exemp_to_date);		
	}

	public void setExemp_to_date_s(String exemp_to_date_s) {
		this.exemp_to_date=ModelUtil.stringToDateYYYY(exemp_to_date_s);		
	}
//	public String getExemp_to_date_s() {
//		return ModelUtil.dateToString(this.exemp_to_date);		
//	}
//
//	public void setExemp_to_date_s(String exemp_to_date_s) {
//		this.exemp_to_date=ModelUtil.stringToDate(exemp_to_date_s);		
//	}
	
//	public String getExemp_to_date_s() {
//		return ModelUtil.dateTimeToString(this.exemp_to_date);
//		//return dob_s;
//	}
//
//	public void setExemp_to_date_s(String exemp_to_date_s) {
//		this.exemp_to_date=ModelUtil.stringToDateTime(exemp_to_date_s);
//		//this.dob_s = dob_s;
//	}
	public String getExemp_pct() {
		return exemp_pct;
	}
	public void setExemp_pct(String exemp_pct) {
		this.exemp_pct = exemp_pct;
	}
	public String getExemp_service_code() {
		return exemp_service_code;
	}
	public void setExemp_service_code(String exemp_service_code) {
		this.exemp_service_code = exemp_service_code;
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
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public ImportExportApplicationHeaderEBean getImportExport() {
		return importExport;
	}

	public void setImportExport(ImportExportApplicationHeaderEBean importExport) {
		this.importExport = importExport;
	}

	public ServiceEBean getServiceBean() {
		return serviceBean;
	}

	public void setServiceBean(ServiceEBean serviceBean) {
		this.serviceBean = serviceBean;
	}

	public String getExemp_service_code_desc() {
		if(this.serviceBean != null)
			return this.serviceBean.getService_desc();
		return exemp_service_code_desc;
	}

	public void setExemp_service_code_desc(String exemp_service_code_desc) {
		this.exemp_service_code_desc = exemp_service_code_desc;
	}

	public WharfageChargesCargoEBean getWharf() {
		return wharf;
	}

	public void setWharf(WharfageChargesCargoEBean wharf) {
		this.wharf = wharf;
	}
	
	
}