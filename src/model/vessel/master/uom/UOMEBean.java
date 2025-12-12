/*********************************************************************
*
* File Name:				UOMEBean.java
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

package model.vessel.master.uom;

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

import model.cargoOperation.transaction.iaEaClosure.IaEaClosureEBean;
import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.cargoOperation.transaction.wharfageChargesCargo.WharfageChargesCargoEBean;
import model.chlp.master.advanceLevy.AdvanceLevyEBean;
import model.equipment.master.equipdetails.EquipmentDetailsDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationDODEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDetailEBean;
import model.portOperation.application.shutOutCargo.ShutOutCargoHeaderEBean;
import model.portOperation.application.transshipmentPermitApplication.TransshipmentPermitApplicationEBean;
import model.portOperation.application.outOfCharge.OutOfChargeHdrEBean;
import model.portOperation.transaction.portEndorsement.PortEndorsementDetailEBean;
import model.portOperation.transaction.surveyReport.SurveyReportEBean;
import model.portOperation.transaction.surveyReport.SurveyReportViewEBean;
import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeDtlEBean;
import model.portOperation.master.demurrageRate.DemurrageRateEBean;
import model.portOperation.master.licenseRentRateMaster.LicenseRentRateMasterEBean;
import model.portOperation.master.store.StoreHdrEBean;
import model.portOperation.master.wharfageRateMaster.WharfageRateMasterEBean;
import model.portOperation.transaction.assessment.PortAssessmentDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetEquipmentDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetTankerDetailEBean;
import model.portOperation.transaction.salvationReport.SalvationReportEBean;
import model.portOperation.transaction.salvationReport.SalvationReportViewEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementActualDetailEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementAssDetailEBean;
import model.util.IAuditEBean;
import model.vessel.master.uomclass.UOMClassEBean;

@Entity
@Table(name="VS_M_UOM") 

public class UOMEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String uom_cd; // PK
	
	private String uom_class_cd;
	private String uom_desc;
	private String pcs_uom_cd;
	private String pcs_uom_desc;
	
	private String del_flag;
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_class_cd", insertable = false, updatable = false)
	private UOMClassEBean uomClassEBean;
	
	@ManyToOne
	@JoinColumn(name = "uom_class_cd", insertable = false, updatable = false)
	private UOMClassEBean uomClassEBean1;
	
	/* Achintya Start - 05/06/2012 */
	
	/* Deepak Start*/
	  
	/* Mapping With SalvationReportEBean - Start */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private SalvationReportEBean salvationReportEBean;
	/* Mapping With SalvationReportEBean - End */
	
	/* Mapping With SalvationReportViewEBean - Start */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private SalvationReportViewEBean salvationReportViewEBean;
	/* Mapping With SalvationReportViewEBean - End */
	
	/* Achintya End - 05/06/2012 */
	/* Mapping With SurveyReportEBean - Start */
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private SurveyReportEBean surveyReportEBean;
	/* Mapping With SurveyReportEBean - End */
	
	/* Mapping With SurveyReportViewEBean - Start */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private SurveyReportViewEBean surveyReportViewEBean;
	/* Mapping With SurveyReportViewEBean - End */
	
	//One-to-one mapping start -prosenjit
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name="uom_cd")
			@Transient	private DemurrageRateEBean demurrageRateEBean;
			
	//One-to-one mapping End -prosenjit ShutOutCargoHeaderEBean
	//One-to-one mapping start -prosenjit { Date=22.08.2012 }
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name="uom_cd")
			@Transient	private ShutOutCargoHeaderEBean shutOutEBean;
			
	//One-to-one mapping End -prosenjit
	public SurveyReportEBean getSurveyReportEBean() {
		return surveyReportEBean;
	}

	public void setSurveyReportEBean(SurveyReportEBean surveyReportEBean) {
		this.surveyReportEBean = surveyReportEBean;
	}

	public SurveyReportViewEBean getSurveyReportViewEBean() {
		return surveyReportViewEBean;
	}

	public void setSurveyReportViewEBean(SurveyReportViewEBean surveyReportViewEBean) {
		this.surveyReportViewEBean = surveyReportViewEBean;
	}
	/* Deepak End*/
	//Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private CargoLogSheetHdrEBean cargoLogSheetForUom;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private CargoLogSheetEquipmentDetailEBean logSheetEquipmentDetailBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private CargoLogSheetTankerDetailEBean logSheetTankerDetailBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private CargoLogSheetTankerDetailEBean tempBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private PortEndorsementDetailEBean endorsement;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private AdvanceLevyEBean advLevy;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private PortAssessmentDetailEBean portAssDetail;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private CargoOccupancyDetailEBean occupancyDetail;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private WharfageChargesCargoEBean wharfageCargo;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private IaEaClosureEBean filed;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private IaEaClosureEBean actual;
	
	
	//Ayan End
	
	/*  ***************************************************************************
	 *  Rittwika Starts:mapping for Out Of Charge:Unit of Quantity LOV
	 *  ************************************************************************/
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "uom_cd")
		@Transient private OutOfChargeHdrEBean oocEBean;
		
		public OutOfChargeHdrEBean getOocEBean() 
		{
			return oocEBean;
		}

		public void setOocEBean(OutOfChargeHdrEBean oocEBean) 
		{
			this.oocEBean = oocEBean;
		}
		
	/*  ***************************************************************************
	 *  Rittwika Ends:mapping for Out Of Charge:Unit of Quantity LOV
	 *  ************************************************************************/
	// Rittwika Start
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private WharfageRateMasterEBean wharfBean;	
	
	public WharfageRateMasterEBean getWharfBean() {
		return wharfBean;
	}
	public void setWharfBean(WharfageRateMasterEBean wharfBean) {
		this.wharfBean = wharfBean;
	}
		
	// Rittwika End	
	
		
	// Rittwika Start
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private LicenseRentRateMasterEBean licenseBean;	
	
	public LicenseRentRateMasterEBean getLicenseBean() {
		return licenseBean;
	}

	public void setLicenseBean(LicenseRentRateMasterEBean licenseBean) {
		this.licenseBean = licenseBean;
	}
		
	// Rittwika End	
	
	// Rittwika Start
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private LicenseRentRateMasterEBean licenseTimeBean;	
	
	public LicenseRentRateMasterEBean getLicenseTimeBean() {
		return licenseTimeBean;
	}

	public void setLicenseTimeBean(LicenseRentRateMasterEBean licenseTimeBean) {
		this.licenseTimeBean = licenseTimeBean;
	}
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private WharfageEndorsementActualDetailEBean wharfAssBean;
	
	public WharfageEndorsementActualDetailEBean getWharfAssBean() {
		return wharfAssBean;
	}

	public void setWharfAssBean(WharfageEndorsementActualDetailEBean wharfAssBean) {
		this.wharfAssBean = wharfAssBean;
	}
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private WharfageEndorsementAssDetailEBean wharfActualBean;
	
	public WharfageEndorsementAssDetailEBean getWharfActualBean() {
		return wharfActualBean;
	}

	public void setWharfActualBean(WharfageEndorsementAssDetailEBean wharfActualBean) {
		this.wharfActualBean = wharfActualBean;
	}
	// Rittwika End	

	public UOMClassEBean getUomClassEBean1() {
		return uomClassEBean1;
	}

	public void setUomClassEBean1(UOMClassEBean uomClassEBean1) {
		this.uomClassEBean1 = uomClassEBean1;
	}

			// Ayan Start
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name = "uom_cd")
			@Transient private ImportExportApplicationHeaderEBean importExport;
			
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name = "uom_cd")
			@Transient private ImportExportApplicationDODEBean importExportContainerDOD;
			
	// Ayan End
			
			// Sunando Start
						@OneToOne(cascade = CascadeType.ALL)
						@JoinColumn(name = "uom_cd")
						@Transient private TransshipmentPermitApplicationEBean transship;
						 public TransshipmentPermitApplicationEBean getTransship() {
								return transship;
							}

							public void setTransship(TransshipmentPermitApplicationEBean transship) {
								this.transship = transship;
							}
					
						
				// Sunando End
			
	/* *****************************************
	 * Equipment Detail Part Start Subhajit Saha
	 * *****************************************/		
	 
	

	@OneToOne(cascade = CascadeType.ALL)
	 @JoinColumn(name = "uom_cd")
	 @Transient private EquipmentDetailsDetailEBean equipmentDetailsDetail;
	
	/* *****************************************
	 * Equipment Detail Part End Subhajit Saha
	 * *****************************************/
	 
	 /***********Prosenjit Start Mapping for VesselAssesmentOfChargeDtlEBean LOV show-edit*************/
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "uom_cd")
		@Transient private VesselAssesmentOfChargeDtlEBean vesselAssesmentDetailEBeanForUOM;					
		
		public VesselAssesmentOfChargeDtlEBean getVesselAssesmentDetailEBeanForUOM() {
			return vesselAssesmentDetailEBeanForUOM;
		}
	
		public void setVesselAssesmentDetailEBeanForUOM(
				VesselAssesmentOfChargeDtlEBean vesselAssesmentDetailEBeanForUOM) {
			this.vesselAssesmentDetailEBeanForUOM = vesselAssesmentDetailEBeanForUOM;
		}
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "uom_cd")
		@Transient private VesselAssesmentOfChargeDtlEBean vesselAssesmentDetailEBeanForUOM2;					
		
		public VesselAssesmentOfChargeDtlEBean getVesselAssesmentDetailEBeanForUOM2() {
			return vesselAssesmentDetailEBeanForUOM2;
		}
	
		public void setVesselAssesmentDetailEBeanForUOM2(
				VesselAssesmentOfChargeDtlEBean vesselAssesmentDetailEBeanForUOM2) {
			this.vesselAssesmentDetailEBeanForUOM2 = vesselAssesmentDetailEBeanForUOM2;
		}

	/***********Prosenjit End Mapping for VesselAssesmentOfChargeDtlEBean LOV show-edit*************/
	/***********Prosenjit Start Mapping for Cargo -> ManEntryReqcacEBean *************/	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "uom_cd")
		@Transient private ManEntryReqcacEBean cargoManualEntryEBean;	
		
		public ManEntryReqcacEBean getCargoManualEntryEBean() {
			return cargoManualEntryEBean;
		}
		public void setCargoManualEntryEBean(ManEntryReqcacEBean cargoManualEntryEBean) {
			this.cargoManualEntryEBean = cargoManualEntryEBean;
		}
	/***********Prosenjit End Mapping for Cargo -> ManEntryReqcacEBean *************/	
		
		
    /* ***************************************************************************
	 *  Rittwika Starts:mapping for Store Master Header:UOM LOV
	 *  ************************************************************************/
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "uom_cd")
		@Transient private StoreHdrEBean storeHdrEBean;
		
		public StoreHdrEBean getStoreHdrEBean() {
			return storeHdrEBean;
		}
	
		public void setStoreHdrEBean(StoreHdrEBean storeHdrEBean) {
			this.storeHdrEBean = storeHdrEBean;
		}
				
	/*  ***************************************************************************
	 *  Rittwika Ends:mapping for Store Master Header:UOM LOV
	 *  ************************************************************************/

	//	Added By Nivedita 25/May/2012
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name="uom_cd")
		@Transient
		private CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetailEBean1;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name="uom_cd")
		@Transient
		private CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetailEBean2;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name="uom_cd")
		@Transient
		private CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetailEBean3;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name="uom_cd")
		@Transient
		private CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetailEBean4;

		//Added By Nivedita 25/May/2012

	public String getUom_cd() {
		return uom_cd;
	}

	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}

	public String getUom_class_cd() {
		return uom_class_cd;
	}

	public void setUom_class_cd(String uom_class_cd) {
		this.uom_class_cd = uom_class_cd;
	}

	public String getUom_desc() {
		return uom_desc;
	}

	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}

	public String getPcs_uom_cd() {
		return pcs_uom_cd;
	}

	public void setPcs_uom_cd(String pcs_uom_cd) {
		this.pcs_uom_cd = pcs_uom_cd;
	}

	public String getPcs_uom_desc() {
		return pcs_uom_desc;
	}

	public void setPcs_uom_desc(String pcs_uom_desc) {
		this.pcs_uom_desc = pcs_uom_desc;
	}

	public UOMClassEBean getUomClassEBean() {
		return uomClassEBean;
	}

	public void setUomClassEBean(UOMClassEBean uomClassEBean) {
		this.uomClassEBean = uomClassEBean;
	}

	@Transient
	private String uom_class_desc;

	public String getUom_class_desc() {
		if (this.uomClassEBean != null)
		{
			return this.uomClassEBean.getUom_class_desc();
		}
		return uom_class_desc;
	}
	
	public void setUom_class_desc(String uom_class_desc) {
		this.uom_class_desc = uom_class_desc;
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

	public ImportExportApplicationHeaderEBean getImportExport() {
		return importExport;
	}

	public void setImportExport(ImportExportApplicationHeaderEBean importExport) {
		this.importExport = importExport;
	}

	public ImportExportApplicationDODEBean getImportExportContainerDOD() {
		return importExportContainerDOD;
	}

	public void setImportExportContainerDOD(
			ImportExportApplicationDODEBean importExportContainerDOD) {
		this.importExportContainerDOD = importExportContainerDOD;
	}

	public EquipmentDetailsDetailEBean getEquipmentDetailsDetail() {
		return equipmentDetailsDetail;
	}

	public void setEquipmentDetailsDetail(EquipmentDetailsDetailEBean equipmentDetailsDetail) {
		this.equipmentDetailsDetail = equipmentDetailsDetail;
	}

	public CargoChargeAssesmentDetailEBean getCargoChargeAssesmentDetailEBean1() {
		return cargoChargeAssesmentDetailEBean1;
	}

	public void setCargoChargeAssesmentDetailEBean1(
			CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetailEBean1) {
		this.cargoChargeAssesmentDetailEBean1 = cargoChargeAssesmentDetailEBean1;
	}

	public CargoChargeAssesmentDetailEBean getCargoChargeAssesmentDetailEBean2() {
		return cargoChargeAssesmentDetailEBean2;
	}

	public void setCargoChargeAssesmentDetailEBean2(
			CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetailEBean2) {
		this.cargoChargeAssesmentDetailEBean2 = cargoChargeAssesmentDetailEBean2;
	}

	public CargoChargeAssesmentDetailEBean getCargoChargeAssesmentDetailEBean3() {
		return cargoChargeAssesmentDetailEBean3;
	}

	public void setCargoChargeAssesmentDetailEBean3(
			CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetailEBean3) {
		this.cargoChargeAssesmentDetailEBean3 = cargoChargeAssesmentDetailEBean3;
	}

	public CargoChargeAssesmentDetailEBean getCargoChargeAssesmentDetailEBean4() {
		return cargoChargeAssesmentDetailEBean4;
	}

	public void setCargoChargeAssesmentDetailEBean4(
			CargoChargeAssesmentDetailEBean cargoChargeAssesmentDetailEBean4) {
		this.cargoChargeAssesmentDetailEBean4 = cargoChargeAssesmentDetailEBean4;
	}

	public SalvationReportEBean getSalvationReportEBean() {
		return salvationReportEBean;
	}

	public void setSalvationReportEBean(SalvationReportEBean salvationReportEBean) {
		this.salvationReportEBean = salvationReportEBean;
	}

	public SalvationReportViewEBean getSalvationReportViewEBean() {
		return salvationReportViewEBean;
	}

	public void setSalvationReportViewEBean(
			SalvationReportViewEBean salvationReportViewEBean) {
		this.salvationReportViewEBean = salvationReportViewEBean;
	}

	public CargoLogSheetHdrEBean getCargoLogSheetForUom() {
		return cargoLogSheetForUom;
	}

	public void setCargoLogSheetForUom(CargoLogSheetHdrEBean cargoLogSheetForUom) {
		this.cargoLogSheetForUom = cargoLogSheetForUom;
	}

	public CargoLogSheetEquipmentDetailEBean getLogSheetEquipmentDetailBean() {
		return logSheetEquipmentDetailBean;
	}

	public void setLogSheetEquipmentDetailBean(
			CargoLogSheetEquipmentDetailEBean logSheetEquipmentDetailBean) {
		this.logSheetEquipmentDetailBean = logSheetEquipmentDetailBean;
	}

	public CargoLogSheetTankerDetailEBean getLogSheetTankerDetailBean() {
		return logSheetTankerDetailBean;
	}

	public void setLogSheetTankerDetailBean(
			CargoLogSheetTankerDetailEBean logSheetTankerDetailBean) {
		this.logSheetTankerDetailBean = logSheetTankerDetailBean;
	}

	public DemurrageRateEBean getDemurrageRateEBean() {
		return demurrageRateEBean;
	}

	public void setDemurrageRateEBean(DemurrageRateEBean demurrageRateEBean) {
		this.demurrageRateEBean = demurrageRateEBean;
	}

	public CargoLogSheetTankerDetailEBean getTempBean() {
		return tempBean;
	}

	public void setTempBean(CargoLogSheetTankerDetailEBean tempBean) {
		this.tempBean = tempBean;
	}

	public ShutOutCargoHeaderEBean getShutOutEBean() {
		return shutOutEBean;
	}

	public void setShutOutEBean(ShutOutCargoHeaderEBean shutOutEBean) {
		this.shutOutEBean = shutOutEBean;
	}

	public PortEndorsementDetailEBean getEndorsement() {
		return endorsement;
	}

	public void setEndorsement(PortEndorsementDetailEBean endorsement) {
		this.endorsement = endorsement;
	}

	public AdvanceLevyEBean getAdvLevy() {
		return advLevy;
	}

	public void setAdvLevy(AdvanceLevyEBean advLevy) {
		this.advLevy = advLevy;
	}

	public PortAssessmentDetailEBean getPortAssDetail() {
		return portAssDetail;
	}

	public void setPortAssDetail(PortAssessmentDetailEBean portAssDetail) {
		this.portAssDetail = portAssDetail;
	}

	public CargoOccupancyDetailEBean getOccupancyDetail() {
		return occupancyDetail;
	}

	public void setOccupancyDetail(CargoOccupancyDetailEBean occupancyDetail) {
		this.occupancyDetail = occupancyDetail;
	}

	public WharfageChargesCargoEBean getWharfageCargo() {
		return wharfageCargo;
	}

	public void setWharfageCargo(WharfageChargesCargoEBean wharfageCargo) {
		this.wharfageCargo = wharfageCargo;
	}

	public IaEaClosureEBean getFiled() {
		return filed;
	}

	public void setFiled(IaEaClosureEBean filed) {
		this.filed = filed;
	}

	public IaEaClosureEBean getActual() {
		return actual;
	}

	public void setActual(IaEaClosureEBean actual) {
		this.actual = actual;
	}
	
	
}
