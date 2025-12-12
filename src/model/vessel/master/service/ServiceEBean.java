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

package model.vessel.master.service;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.exemption.ExemptionEBean;
import model.portOperation.master.payment.PaymentEBean;
import model.util.IAuditEBean;
import model.vessel.master.detention.DetentionEBean;
import model.vessel.master.rate.RateEBean;
import model.vessel.master.serviceType.ServiceTypeEBean;



/**
 * @author Subhajit
 *
 */

@Entity
@Table(name="VS_M_SERVICES") 

public class ServiceEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String service_cd; // PK
	
	private String service_type_cd;
	private String service_desc;
	private String del_flag;
	private String flag_one;
	private String flag_two;
	private String pcs_service_cd, pcs_vsl_service_type_cd;//added by jayanta
	private String man_code; // Priyanka Added
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Transient
	private String isExist,total_qty,uom_cd;//Added By Jayanta for Service Plan Service Description LOV
	// Priyanka Starts:mapping with detention details hdr service lov //
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "service_cd")
	@Transient private DetentionEBean dtnEBean;
	
	// Priyanka Starts:mapping with detention details hdr service lov //
	
	/*
	 *  Subhajit Starts
	 */
	@Transient
	private String blastCargoBe;
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "service_cd", insertable = false, updatable = false)
	private  RateEBean rateEBean;
	
	public RateEBean getRateEBean() {
		return rateEBean;
	}

	public void setRateEBean(RateEBean rateEBean) {
		this.rateEBean = rateEBean;
	}

	/*
	 * Subhajit Ends
	 */
	
	// Added by Ayan as instructed by Suman Da @ 09/08/2012 : Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "service_cd")
	@Transient private ExemptionEBean exemptionBean;
	
	// Added by Ayan as instructed by Suman Da @ 09/08/2012 : End
	
	
	
	/******** Prosenjit LOV Mapping for show-edit start ************/

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "service_cd")
	private  PaymentEBean serviceEBeanForServDesc;
	
	public PaymentEBean getServiceEBeanForServDesc() {
		return serviceEBeanForServDesc;
	}
	public void setServiceEBeanForServDesc(PaymentEBean serviceEBeanForServDesc) {
		this.serviceEBeanForServDesc = serviceEBeanForServDesc;
	}
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "service_cd")
//	private  VesselAssesmentOfChargeDtlEBean serviceEBeanForServices;
//			
//	public VesselAssesmentOfChargeDtlEBean getServiceEBeanForServices() {
//		return serviceEBeanForServices;
//	}
//	public void setServiceEBeanForServices(
//			VesselAssesmentOfChargeDtlEBean serviceEBeanForServices) {
//		this.serviceEBeanForServices = serviceEBeanForServices;
//	}	
	/******** Prosenjit LOV Mapping for show-edit end ************/
	
	@ManyToOne
	@JoinColumn(name = "service_type_cd", insertable = false, updatable = false)
	private ServiceTypeEBean servtypeEBean;
	
	public ServiceTypeEBean getServtypeEBean() {
		return servtypeEBean;
	}

	public void setServtypeEBean(ServiceTypeEBean servtypeEBean) {
		this.servtypeEBean = servtypeEBean;
	}

	@Transient
	private String service_type_desc;

	public String getService_type_desc() {
		if (this.servtypeEBean != null)
		{
			return this.servtypeEBean.getService_type_desc();
		}
		return service_type_desc;
	}

	public void setService_type_desc(String service_type_desc) {
		this.service_type_desc = service_type_desc;
	}

	public String getService_cd() {
		return service_cd;
	}

	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}

	public String getService_type_cd() {
		return service_type_cd;
	}

	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
	}

	public String getService_desc() {
		return service_desc;
	}

	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getFlag_one() {
		return flag_one;
	}

	public void setFlag_one(String flag_one) {
		this.flag_one = flag_one;
	}

	public String getFlag_two() {
		return flag_two;
	}

	public void setFlag_two(String flag_two) {
		this.flag_two = flag_two;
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

	public DetentionEBean getDtnEBean() {
		return dtnEBean;
	}

	public void setDtnEBean(DetentionEBean dtnEBean) {
		this.dtnEBean = dtnEBean;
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
	
	@Transient
	private String flagOneApplicationDesc;
	
	public String getFlagOneApplicationDesc() {
		if(this.flag_one != null)
		{
			if(this.flag_one.equals("Y"))
				return "Yes";
			else 
				if(this.flag_one.equals("N"))
					return "No";
				else
					return "...";
		}
		return flagOneApplicationDesc;
	}
	
	public void setFlagOneApplicationDesc(String flagOneApplicationDesc) {
		this.flagOneApplicationDesc = flagOneApplicationDesc;
	}
	
	@Transient
	private String flagtwoServiceDesc;
	
	public String getFlagtwoServiceDesc() {
		if(this.flag_two != null)
		{
			if(this.flag_two.equals("T"))
				return "Time Service";
			else 
				if(this.flag_two.equals("Q"))
					return "Quantitive Service";
				else
					return "...";
		}
		return flagtwoServiceDesc;
	}
	
	public void setFlagtwoServiceDesc(String flagtwoServiceDesc) {
		this.flagtwoServiceDesc = flagtwoServiceDesc;
	}

	public String getPcs_service_cd() {
		return pcs_service_cd;
	}

	public void setPcs_service_cd(String pcs_service_cd) {
		this.pcs_service_cd = pcs_service_cd;
	}

	public String getPcs_vsl_service_type_cd() {
		return pcs_vsl_service_type_cd;
	}

	public void setPcs_vsl_service_type_cd(String pcs_vsl_service_type_cd) {
		this.pcs_vsl_service_type_cd = pcs_vsl_service_type_cd;
	}

	public ExemptionEBean getExemptionBean() {
		return exemptionBean;
	}

	public void setExemptionBean(ExemptionEBean exemptionBean) {
		this.exemptionBean = exemptionBean;
	}

	public String getMan_code() {
		return man_code;
	}

	public void setMan_code(String man_code) {
		this.man_code = man_code;
	}

	public String getBlastCargoBe() {
		return blastCargoBe;
	}

	public void setBlastCargoBe(String blastCargoBe) {
		this.blastCargoBe = blastCargoBe;
	}

	public String getIsExist() {
		return isExist;
	}

	public void setIsExist(String isExist) {
		this.isExist = isExist;
	}

	public String getTotal_qty() {
		return total_qty;
	}

	public void setTotal_qty(String total_qty) {
		this.total_qty = total_qty;
	}

	public String getUom_cd() {
		return uom_cd;
	}

	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	
	
}
