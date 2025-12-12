/*********************************************************************
*
* File Name:				TabDetPCSEBean.java
* Date of Creation:		    09-MAY-2012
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


package model.portOperation.master.configuration;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Transient;

import java.util.Date;
import java.util.List;

//import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.application.grantEntryOutward.GrantEntryOutwardEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.calinf.CALINFDetailEBean;
import model.portOperation.transaction.calinf.CALINFHeaderEBean;
import model.util.IAuditEBean;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@IdClass(TabDetPCSPk.class)
@Table(name="PO_M_TABDET_PCS") 
public class TabDetPCSEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
		
	@Id	private String tabtype; 	
	@Id private String field_code;		// composite pk
	private String descript;
	private String short_name;
	private String remarks;	
	private String del_flag;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "short_name")
	@Transient private POScargoTypeEBean cargoTypeEBean;
	
	/*
	 *  One to One mapping for Calinf  -prosenjit
	 */
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name="tabtype")
	
    @Transient
	private CALINFHeaderEBean calinfHeaderEBeanForVisitPurpose;

//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name="tabtype")
    
    @Transient
	private CALINFHeaderEBean calinfHeaderEBeanForBerthingPriority;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name="tabtype")
    
    @Transient
	private CALINFDetailEBean calinfDetailEBeanForVisitPurpose;
	
	public CALINFHeaderEBean getCalinfHeaderEBeanForVisitPurpose() {
		return calinfHeaderEBeanForVisitPurpose;
	}
	public void setCalinfHeaderEBeanForVisitPurpose(
			CALINFHeaderEBean calinfHeaderEBeanForVisitPurpose) {
		this.calinfHeaderEBeanForVisitPurpose = calinfHeaderEBeanForVisitPurpose;
	}
		
	public CALINFHeaderEBean getCalinfHeaderEBeanForBerthingPriority() {
		return calinfHeaderEBeanForBerthingPriority;
	}
	public void setCalinfHeaderEBeanForBerthingPriority(
			CALINFHeaderEBean calinfHeaderEBeanForBerthingPriority) {
		this.calinfHeaderEBeanForBerthingPriority = calinfHeaderEBeanForBerthingPriority;
	}
	public CALINFDetailEBean getCalinfDetailEBeanForVisitPurpose() {
		return calinfDetailEBeanForVisitPurpose;
	}
	public void setCalinfDetailEBeanForVisitPurpose(
			CALINFDetailEBean calinfDetailEBeanForVisitPurpose) {
		this.calinfDetailEBeanForVisitPurpose = calinfDetailEBeanForVisitPurpose;
	}
	
	/*
	 *  One to One mapping for Calinf  -prosenjit
	 */
	
	/******************Getter - Setter methods*************************/		
	
	public String getTabtype() {
		return tabtype;
	}
	public void setTabtype(String tabtype) {
		this.tabtype = tabtype;
	}
	public String getField_code() {
		return field_code;
	}
	public void setField_code(String field_code) {
		this.field_code = field_code;
	}
	public String getDescript() {
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	public String getShort_name() {
		return short_name;
	}
	public void setShort_name(String short_name) {
		this.short_name = short_name;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	public POScargoTypeEBean getCargoTypeEBean() {
		return cargoTypeEBean;
	}
	public void setCargoTypeEBean(POScargoTypeEBean cargoTypeEBean) {
		this.cargoTypeEBean = cargoTypeEBean;
	}


}
