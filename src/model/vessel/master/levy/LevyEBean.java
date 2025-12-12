/*********************************************************************
*
* File Name:				LevyEBean.java
* Date of Creation:		    24-APR-2012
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
package model.vessel.master.levy;


import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.vesselType.VesselTypeEBean;

@Entity
@Table(name = "VS_M_LEVYCLASS")

public class LevyEBean implements IAuditEBean,Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    private String levy_class_cd;
    private String levy_class_details;
    private String del_flag;
    
    
    String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String service_cd;
	
	@Transient
	private String service_desc;

	private String vsl_type_cd;
	
	@Transient
	private String vsl_type_name;
    
	
    @JoinColumn(name = "vsl_type_cd", referencedColumnName = "vsl_type_cd",insertable=false, updatable=false)
    @ManyToOne
    private VesselTypeEBean  vesselTypeEBean;
    

   
    @JoinColumn(name = "service_cd", referencedColumnName = "service_cd",insertable=false, updatable=false)
    @ManyToOne
    private ServiceEBean  serviceEBean;
    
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

	

	

	public String getLevy_class_cd() {
		return levy_class_cd;
	}

	public void setLevy_class_cd(String levy_class_cd) {
		this.levy_class_cd = levy_class_cd;
	}

	public String getLevy_class_details() {
		return levy_class_details;
	}

	public void setLevy_class_details(String levy_class_details) {
		this.levy_class_details = levy_class_details;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public VesselTypeEBean getVesselTypeEBean() {
		return vesselTypeEBean;
	}

	public void setVesselTypeEBean(VesselTypeEBean vesselTypeEBean) {
		this.vesselTypeEBean = vesselTypeEBean;
	}

	public ServiceEBean getServicesEBean() {
		return serviceEBean;
	}

	public void setServicesEBean(ServiceEBean servicesEBean) {
		this.serviceEBean = servicesEBean;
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

	public String getService_cd() {
		return service_cd;
	}

	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}

	public String getVsl_type_cd() {
		return vsl_type_cd;
	}

	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
	}

	public ServiceEBean getServiceEBean() {
		return serviceEBean;
	}

	public void setServiceEBean(ServiceEBean serviceEBean) {
		this.serviceEBean = serviceEBean;
	}

	public String getService_desc() {
		if(this.serviceEBean!=null)
		{
		return serviceEBean.getService_desc();
		}
		else
		{
			return this.service_desc;
		}
	}

	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}

	public String getVsl_type_name() {
		if(this.vesselTypeEBean!=null)
		return vesselTypeEBean.getVsl_type_name();
		else
		return 	vsl_type_name;
	}

	public void setVsl_type_name(String vsl_type_name) {
		this.vsl_type_name = vsl_type_name;
	}
	
    
}
