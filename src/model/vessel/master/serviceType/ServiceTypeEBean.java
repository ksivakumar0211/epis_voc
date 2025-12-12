/*********************************************************************
*
* File Name:				ServiceEBean.java
* Date of Creation:		    23-APR-2012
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

package model.vessel.master.serviceType;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.termsCondition.TermsConditionEBean;

@Entity
@Table(name="VS_M_SERVICETYPE") 

public class ServiceTypeEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String service_type_cd; // PK
	
	
	private String service_type_desc;
	private String del_flag;
	private String service_category;
	
	private String pcs_service_type_cd;		//new field added on 25.10.2012 by Prosenjit,as instructed by Suvashis da.
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	
	@Transient
	private String eta,etd;//added by jayanta
	public String getService_category() {
		return service_category;
	}
	public void setService_category(String service_category) {
		this.service_category = service_category;
	}

	// suva start
	@OneToOne
	@JoinColumn(name="service_type_cd")
    @Transient
	private TermsConditionEBean termsConditionEBean;
	
	public TermsConditionEBean getTermsConditionEBean() {
		return termsConditionEBean;
	}
	public void setTermsConditionEBean(TermsConditionEBean termsConditionEBean) {
		this.termsConditionEBean = termsConditionEBean;
	}
	// suva end
	public String getService_type_desc() {
		return service_type_desc;
	}

	public void setService_type_desc(String service_type_desc) {
		this.service_type_desc = service_type_desc;
	}

	
	
	@OneToMany(mappedBy="servtypeEBean",cascade=CascadeType.ALL)
	private List<ServiceEBean> serviceEBean;
	
	
	public List<ServiceEBean> getServiceEBean() {
		return serviceEBean;
	}
	public void setServiceEBean(
			List<ServiceEBean> serviceEBean) {
		this.serviceEBean = serviceEBean;
	}

	public String getService_type_cd() {
		return service_type_cd;
	}

	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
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

	@Transient
	private String delFlagDesc;
	
	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public String getEta() {
		return eta;
	}
	public void setEta(String eta) {
		this.eta = eta;
	}
	public String getEtd() {
		return etd;
	}
	public void setEtd(String etd) {
		this.etd = etd;
	}
	public String getPcs_service_type_cd() {
		return pcs_service_type_cd;
	}
	public void setPcs_service_type_cd(String pcs_service_type_cd) {
		this.pcs_service_type_cd = pcs_service_type_cd;
	}

	
}
