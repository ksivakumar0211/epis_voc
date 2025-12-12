/*********************************************************************
*
* File Name:				TermsConditionEBean.java
* Date of Creation:		    28-May-2012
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

package model.vessel.master.termsCondition;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.util.IAuditEBean;
import model.vessel.master.serviceType.ServiceTypeEBean;
import model.vessel.master.vesselType.VesselTypeEBean;

@Entity
@Table(name="VS_M_TERMS_CONDITION") 

public class TermsConditionEBean implements IAuditEBean, Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id private String terms_condt_cd; // PK
	
	
	private String terms_condt_detail;
	private String del_flag;
		
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	
	//================
	private String vsl_type_cd;
	
	@Transient
	private String vsl_type_name;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vsl_type_cd", insertable = false, updatable = false)
	
	private VesselTypeEBean vesselTypeEBean;
	
	public VesselTypeEBean getVesselTypeEBean() {
		return vesselTypeEBean;
	}

	public void setVesselTypeEBean(VesselTypeEBean vesselTypeEBean) {
		this.vesselTypeEBean = vesselTypeEBean;
	}
	
	public void setVsl_type_name(String vsl_type_name) {
		this.vsl_type_name = vsl_type_name;
	}

	public String getVsl_type_name() {
		if(this.vesselTypeEBean!=null)
		{
			return this.vesselTypeEBean.getVsl_type_name();
		}
		return vsl_type_name;
	}
	
	//=====================
	@Transient
	private String delFlagDesc;
	//
	private String service_type_cd;
	
	@Transient
	private String service_type_desc;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "service_type_cd", insertable = false, updatable = false)
	
	private ServiceTypeEBean serviceTypeEBean;

	public String getService_type_desc() {
		if(this.serviceTypeEBean!=null)
		{
			return this.serviceTypeEBean.getService_type_desc();
		}
		return service_type_desc;
	}

	public ServiceTypeEBean getServiceTypeEBean() {
		return serviceTypeEBean;
	}

	public void setServiceTypeEBean(ServiceTypeEBean serviceTypeEBean) {
		this.serviceTypeEBean = serviceTypeEBean;
	}

	public void setService_type_desc(String service_type_desc) {
		this.service_type_desc = service_type_desc;
	}
//
	public String getTerms_condt_cd() {
		return terms_condt_cd;
	}
	
	public void setTerms_condt_cd(String terms_condt_cd) {
		this.terms_condt_cd = terms_condt_cd;
	}
	
	public String getService_type_cd() {
		return service_type_cd;
	}
	
	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
	}
	
	public String getVsl_type_cd() {
		return vsl_type_cd;
	}
	
	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
	}
	
	public String getTerms_condt_detail() {
		return terms_condt_detail;
	}
	
	public void setTerms_condt_detail(String terms_condt_detail) {
		this.terms_condt_detail = terms_condt_detail;
	}
	
	public String getDel_flag() {
		return del_flag;
	}
	
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("Y"))
				return "No";
			 else 
				 if(this.del_flag.equals("N"))
						return "Yes";
				else
					return "...";
		}
		return delFlagDesc;
	}
	
	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

}
