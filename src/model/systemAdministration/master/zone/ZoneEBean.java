/*********************************************************************
*
* File Name:				ZoneEBean.java
* Date of Creation:		    14-MAY-2012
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

package model.systemAdministration.master.zone;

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

import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentEBean;
import model.portOperation.master.demurrageRate.DemurrageRateEBean;
import model.portOperation.master.licenseRentRateMaster.LicenseRentRateMasterEBean;
import model.portOperation.master.permitArea.PermitAreaEBean;
import model.portOperation.master.scheduleOfFreePeriod.ScheduleOfFreePeriodEBean;
import model.portOperation.master.wharfageRateMaster.WharfageRateMasterEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryHeaderEBean;
import model.systemAdministration.master.user.UserDetailZoneEBean;
import model.util.IAuditEBean;

@Entity
@Table(name = "TC_SA_M_ZONE")
public class ZoneEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String zone_id; // PK
	
	private String zone;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String active_flag;
	
	
	@OneToMany(mappedBy="zoneEBean",cascade=CascadeType.ALL)
	private List<UserDetailZoneEBean> userDetailZones;
	
	/* Achintya Start - Mapped With Permit Area */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "zone_id")
	@Transient private PermitAreaEBean permitAreaEBean;
	/* Achintya Start - Mapped With Permit Area */
	
	/* Priyanka Start - Mapped With ScheduleOfFreePeriodEBean */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "zone_id")
	@Transient private ScheduleOfFreePeriodEBean scheduleOfFreePeriodEBean;
	/* Priyanka Start - Mapped With ScheduleOfFreePeriodEBean */
	
	// Rittwika Start
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "zone_id")
	@Transient private LicenseRentRateMasterEBean licenseBean;	
	
	public LicenseRentRateMasterEBean getLicenseBean() {
		return licenseBean;
	}

	public void setLicenseBean(LicenseRentRateMasterEBean licenseBean) {
		this.licenseBean = licenseBean;
	}
		
	// Rittwika End	
	
	//One-to-one mapping start -prosenjit
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name="zone_id")
		@Transient	private DemurrageRateEBean demurrageRateEBean;
		
	//One-to-one mapping End -prosenjit
		
		//One-to-one mapping added on 27.08.2012 as instructed by Subhabrata da. -prosenjit
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name="zone_id")
			@Transient	private CargoChargeAssessmentEntryHeaderEBean cargoChargeEntryEBean;
				
		//One-to-one mapping End -prosenjit
		//One-to-one mapping added on 27.08.2012 as instructed by Subhabrata da. -prosenjit
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name="zone_id")
			@Transient	private CargoChargeAssesmentEBean cargoChargeAssessEBean;
				
		//One-to-one mapping End -prosenjit
		//One-to-one mapping added on 17.10.2012 as instructed by Subhabrata da. -prosenjit
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name="zone_id")
			@Transient	private WharfageRateMasterEBean wharfageRateMasterEBean;
				
		//One-to-one mapping End -prosenjit
		
	
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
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
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public List<UserDetailZoneEBean> getUserDetailZones() {
		return userDetailZones;
	}
	public void setUserDetailZones(List<UserDetailZoneEBean> userDetailZones) {
		this.userDetailZones = userDetailZones;
	}
	public PermitAreaEBean getPermitAreaEBean() {
		return permitAreaEBean;
	}
	public void setPermitAreaEBean(PermitAreaEBean permitAreaEBean) {
		this.permitAreaEBean = permitAreaEBean;
	}
	public ScheduleOfFreePeriodEBean getScheduleOfFreePeriodEBean() {
		return scheduleOfFreePeriodEBean;
	}
	public void setScheduleOfFreePeriodEBean(
			ScheduleOfFreePeriodEBean scheduleOfFreePeriodEBean) {
		this.scheduleOfFreePeriodEBean = scheduleOfFreePeriodEBean;
	}

	public DemurrageRateEBean getDemurrageRateEBean() {
		return demurrageRateEBean;
	}

	public void setDemurrageRateEBean(DemurrageRateEBean demurrageRateEBean) {
		this.demurrageRateEBean = demurrageRateEBean;
	}

	public CargoChargeAssessmentEntryHeaderEBean getCargoChargeEntryEBean() {
		return cargoChargeEntryEBean;
	}

	public void setCargoChargeEntryEBean(
			CargoChargeAssessmentEntryHeaderEBean cargoChargeEntryEBean) {
		this.cargoChargeEntryEBean = cargoChargeEntryEBean;
	}

	public CargoChargeAssesmentEBean getCargoChargeAssessEBean() {
		return cargoChargeAssessEBean;
	}

	public void setCargoChargeAssessEBean(
			CargoChargeAssesmentEBean cargoChargeAssessEBean) {
		this.cargoChargeAssessEBean = cargoChargeAssessEBean;
	}

	public WharfageRateMasterEBean getWharfageRateMasterEBean() {
		return wharfageRateMasterEBean;
	}

	public void setWharfageRateMasterEBean(
			WharfageRateMasterEBean wharfageRateMasterEBean) {
		this.wharfageRateMasterEBean = wharfageRateMasterEBean;
	}
}
