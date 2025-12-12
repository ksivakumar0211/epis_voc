package model.portOperation.master.cargo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.cargoOperation.transaction.iaEaClosure.IaEaClosureEBean;
import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.chlp.master.advanceLevy.AdvanceLevyEBean;
import model.chlp.master.cargomanscale.CHLPCargoManningScaleHeaderEBean;
import model.chlp.master.commodityWiseTrafficDatum.CommodityWiseTrafficDatumEBean;
import model.chlp.master.datum.CHLPCommodityDatumEBean;
import model.chlp.transaction.incentive.IncentiveEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationDODEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentCommDODEBean;
import model.portOperation.master.posCargoType.GroupDescViewEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.master.scheduleOfFreePeriod.ScheduleOfFreePeriodEBean;
import model.portOperation.master.wharfageRateMaster.WharfageRateMasterEBean;
import model.portOperation.transaction.assessment.PortAssessmentDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetCargoDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetGangDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetTankerDetailEBean;
import model.portOperation.transaction.igmManifestation.IGMManifestationCargoDetailEBean;
import model.portOperation.transaction.portEndorsement.PortEndorsementDetailEBean;
import model.portOperation.transaction.surveyReport.SurveyReportViewEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementActualDetailEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementAssDetailEBean;
import model.railwayOperation.transaction.rakeDeparture.RakeDepartureDetailEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.railwayOperation.transaction.refund.RailRefundDtlEBean;
import model.util.IAuditEBean;
import model.vessel.master.uom.UOMEBean;
import model.railwayOperation.transaction.endorsement.EndorsementDtlEBean;

@Entity
@Table(name="VS_M_CARGOMST")
public class CargoEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String cargo_cd; // PK
	
	private String cargo_type_cd; //Subgroup Code
	@Transient
	private String cargo_type_desc; //Subgroup Description
	
	@Transient
	private String cargo_category;
	
	/* Added By Sumoy */
	private String ipa_cargo_cd;
	/* Added By Sumoy */
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_type_cd", insertable = false, updatable = false)
	private POScargoTypeEBean cargoTypeEBean;
	
	// Priyanka Starts:mapping for ScheduleOfFreePeriodEBean //
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private ScheduleOfFreePeriodEBean scheduleOfFreePeriodEBean;
	
	// Priyanka Ends:mapping for ScheduleOfFreePeriodEBean //
	
	// Priyanka Starts:mapping for WagonDetailEBean //
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private WagonDetailEBean wagonEBeanForConsignor;
	
	// Priyanka Ends:mapping for ScheduleOfFreePeriodEBean //
	
	// Priyanka Starts:mapping for Rake Departure //
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private RakeDepartureDetailEBean rakeDep;	
	
	// Priyanka Ends:mapping for Rake Departure //
	
	// Priyanka Starts:mapping for Rail-Endorsement //
		
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private EndorsementDtlEBean endorsementDtlEBean;	
	
	// Priyanka Ends:mapping for Rail-Endorsement //
	
	
	// Priyanka Starts:mapping for RailRefund //
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private RailRefundDtlEBean refundEBean;
		
	// Priyanka Ends:mapping for RailRefund //
	
	// Priyanka Starts:mapping for container gate in //
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private ContainerGateInEBean containerGateIn;
		
	// Priyanka Ends:mapping for container gate in //
		
	//CHD- Call Point Operation
		
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private CHLPCargoManningScaleHeaderEBean manScaleEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private CHLPCommodityDatumEBean datumEBean;
	
	
	/////// One-to-one Mapping for CHLP Module by Prosenjit on 03.09.2012.
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private CommodityWiseTrafficDatumEBean trafficDatumEBean;	
	
	public CommodityWiseTrafficDatumEBean getTrafficDatumEBean() {
		return trafficDatumEBean;
	}
	public void setTrafficDatumEBean(
			CommodityWiseTrafficDatumEBean trafficDatumEBean) {
		this.trafficDatumEBean = trafficDatumEBean;
	}
	/////// End of One-to-one Mapping for CHLP by Prosenjit on 03.09.2012.
	
	
	/* Achintya Starts - 21-AUG-2012 
	 * Mapping with SurveyReportViewEBean */
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private SurveyReportViewEBean surveyReportViewEBean;
		
	/* Achintya End - 21-AUG-2012 */ 
	
	private String cargo_cd_desc;
	
	private String del_flag;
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
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String man_cargo_cd; //group_cd
	@Transient private String group_desc;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "man_cargo_cd", insertable = false, updatable = false)
	@Transient private GroupDescViewEBean groupDescViewEBean;
	
	private String load_unload_time;
	private String cmb_srl_no;
	
	// Ayan Start
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private ImportExportApplicationHeaderEBean importExport;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private ImportExportApplicationContainerDetailEBean importExportContainer;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private ImportExportApplicationDODEBean importExportContainerDOD;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private CargoLogSheetTankerDetailEBean logSheetTankerDetailBean;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private CargoLogSheetGangDetailEBean cargoDetailBean;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private PortEndorsementDetailEBean endorsement;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private AdvanceLevyEBean advLevy;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private IncentiveEBean incent;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private PortAssessmentDetailEBean assessment;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private CargoLogSheetCargoDetailEBean logSheet;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private IaEaClosureEBean closure;
		
//		@OneToOne(cascade = CascadeType.ALL)
//		@JoinColumn(name = "cargo_cd")
//		@Transient private TrafficIncentiveGenerationStEBean incentive;
		
		
	// Ayan End
	/***********Prosenjit Start Mapping for Cargo -> ManEntryReqcacEBean *************/	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "cargo_cd")
		@Transient private ManEntryReqcacEBean cargoManualEntryEBean;	
		
		public ManEntryReqcacEBean getCargoManualEntryEBean() {
			return cargoManualEntryEBean;
		}
		public void setCargoManualEntryEBean(ManEntryReqcacEBean cargoManualEntryEBean) {
			this.cargoManualEntryEBean = cargoManualEntryEBean;
		}

	/***********Prosenjit End Mapping for Cargo -> ManEntryReqcacEBean *************/
	// Rittwika Start
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private WharfageRateMasterEBean wharfBean;	
	
	public WharfageRateMasterEBean getWharfBean() {
		return wharfBean;
	}
	public void setWharfBean(WharfageRateMasterEBean wharfBean) {
		this.wharfBean = wharfBean;
	}
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private WharfageEndorsementAssDetailEBean wharfAssBean;
	
	public WharfageEndorsementAssDetailEBean getWharfAssBean() {
		return wharfAssBean;
	}
	public void setWharfAssBean(WharfageEndorsementAssDetailEBean wharfAssBean) {
		this.wharfAssBean = wharfAssBean;
	}
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private WharfageEndorsementActualDetailEBean wharfActualBean;
	
	public WharfageEndorsementActualDetailEBean getWharfActualBean() {
		return wharfActualBean;
	}
	public void setWharfActualBean(
			WharfageEndorsementActualDetailEBean wharfActualBean) {
		this.wharfActualBean = wharfActualBean;
	}		
	// Rittwika End	
	
	//Nivedita Added - Prosenjit Modified.
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private CargoChargeAssesmentCommDODEBean cargoChargeAssesmentCommDODEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private IGMManifestationCargoDetailEBean igmManCargoBean;
	//Nivedita Added

	
	
	// Added by Ayan
	private String pcs_cargo_cd;
	
	//Added by Nivedita
	private String cargo_uom;
	@Transient private String cargo_uom_desc;
	
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="cargo_uom" , insertable=false , updatable=false)
	private UOMEBean uomEBean;
	
	private String conv_factor;
	private String norms;
	private String datum;
	//Added by Nivedita

	
	// Detail
	@OneToMany(mappedBy="cargo",cascade=CascadeType.ALL)
    private List<CargoDetailEBean> detailList;
	
	
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getCargo_type_cd() {
		return cargo_type_cd;
	}
	public void setCargo_type_cd(String cargo_type_cd) {
		this.cargo_type_cd = cargo_type_cd;
	}
	public String getCargo_type_desc() {
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getCargo_type_desc();
		}
		return cargo_type_desc;
	}
	public void setCargo_type_desc(String cargo_type_desc) {
		this.cargo_type_desc = cargo_type_desc;
	}
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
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
	public String getMan_cargo_cd() {
		return man_cargo_cd;
	}
	public void setMan_cargo_cd(String man_cargo_cd) {
		this.man_cargo_cd = man_cargo_cd;
	}
	public String getLoad_unload_time() {
		return load_unload_time;
	}
	public void setLoad_unload_time(String load_unload_time) {
		this.load_unload_time = load_unload_time;
	}
	public String getCmb_srl_no() {
		return cmb_srl_no;
	}
	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}
	public POScargoTypeEBean getCargoTypeEBean() {
		return cargoTypeEBean;
	}
	public void setCargoTypeEBean(POScargoTypeEBean cargoTypeEBean) {
		this.cargoTypeEBean = cargoTypeEBean;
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
	public ImportExportApplicationContainerDetailEBean getImportExportContainer() {
		return importExportContainer;
	}
	public void setImportExportContainer(
			ImportExportApplicationContainerDetailEBean importExportContainer) {
		this.importExportContainer = importExportContainer;
	}
	public ImportExportApplicationDODEBean getImportExportContainerDOD() {
		return importExportContainerDOD;
	}
	public void setImportExportContainerDOD(
			ImportExportApplicationDODEBean importExportContainerDOD) {
		this.importExportContainerDOD = importExportContainerDOD;
	}
	public String getPcs_cargo_cd() {
		return pcs_cargo_cd;
	}
	public void setPcs_cargo_cd(String pcs_cargo_cd) {
		this.pcs_cargo_cd = pcs_cargo_cd;
	}
	public CargoChargeAssesmentCommDODEBean getCargoChargeAssesmentCommDODEBean() {
		return cargoChargeAssesmentCommDODEBean;
	}
	public void setCargoChargeAssesmentCommDODEBean(
			CargoChargeAssesmentCommDODEBean cargoChargeAssesmentCommDODEBean) {
		this.cargoChargeAssesmentCommDODEBean = cargoChargeAssesmentCommDODEBean;
	}
	public IGMManifestationCargoDetailEBean getIgmManCargoBean() {
		return igmManCargoBean;
	}
	public void setIgmManCargoBean(IGMManifestationCargoDetailEBean igmManCargoBean) {
		this.igmManCargoBean = igmManCargoBean;
	}
	public CargoLogSheetTankerDetailEBean getLogSheetTankerDetailBean() {
		return logSheetTankerDetailBean;
	}
	public void setLogSheetTankerDetailBean(
			CargoLogSheetTankerDetailEBean logSheetTankerDetailBean) {
		this.logSheetTankerDetailBean = logSheetTankerDetailBean;
	}
	public ScheduleOfFreePeriodEBean getScheduleOfFreePeriodEBean() {
		return scheduleOfFreePeriodEBean;
	}
	public void setScheduleOfFreePeriodEBean(
			ScheduleOfFreePeriodEBean scheduleOfFreePeriodEBean) {
		this.scheduleOfFreePeriodEBean = scheduleOfFreePeriodEBean;
	}
	public CHLPCargoManningScaleHeaderEBean getManScaleEBean() {
		return manScaleEBean;
	}
	public void setManScaleEBean(CHLPCargoManningScaleHeaderEBean manScaleEBean) {
		this.manScaleEBean = manScaleEBean;
	}
	public WagonDetailEBean getWagonEBeanForConsignor() {
		return wagonEBeanForConsignor;
	}
	public void setWagonEBeanForConsignor(WagonDetailEBean wagonEBeanForConsignor) {
		this.wagonEBeanForConsignor = wagonEBeanForConsignor;
	}
	public RakeDepartureDetailEBean getRakeDep() {
		return rakeDep;
	}
	public void setRakeDep(RakeDepartureDetailEBean rakeDep) {
		this.rakeDep = rakeDep;
	}
	public SurveyReportViewEBean getSurveyReportViewEBean() {
		return surveyReportViewEBean;
	}
	public void setSurveyReportViewEBean(SurveyReportViewEBean surveyReportViewEBean) {
		this.surveyReportViewEBean = surveyReportViewEBean;
	}
	public CargoLogSheetGangDetailEBean getCargoDetailBean() {
		return cargoDetailBean;
	}
	public void setCargoDetailBean(CargoLogSheetGangDetailEBean cargoDetailBean) {
		this.cargoDetailBean = cargoDetailBean;
	}
	/**
	 * @return the datumEBean
	 */
	public CHLPCommodityDatumEBean getDatumEBean() {
		return datumEBean;
	}
	/**
	 * @param datumEBean the datumEBean to set
	 */
	public void setDatumEBean(CHLPCommodityDatumEBean datumEBean) {
		this.datumEBean = datumEBean;
	}
	public PortEndorsementDetailEBean getEndorsement() {
		return endorsement;
	}
	public void setEndorsement(PortEndorsementDetailEBean endorsement) {
		this.endorsement = endorsement;
	}
	
	
	public EndorsementDtlEBean getEndorsementDtlEBean() {
		return endorsementDtlEBean;
	}
	public void setEndorsementDtlEBean(EndorsementDtlEBean endorsementDtlEBean) {
		this.endorsementDtlEBean = endorsementDtlEBean;
	}
	public AdvanceLevyEBean getAdvLevy() {
		return advLevy;
	}
	public void setAdvLevy(AdvanceLevyEBean advLevy) {
		this.advLevy = advLevy;
	}
	
	public RailRefundDtlEBean getRefundEBean() {
		return refundEBean;
	}


	public void setRefundEBean(RailRefundDtlEBean refundEBean) {
		this.refundEBean = refundEBean;
	}
	public IncentiveEBean getIncent() {
		return incent;
	}
	public void setIncent(IncentiveEBean incent) {
		this.incent = incent;
	}
	public PortAssessmentDetailEBean getAssessment() {
		return assessment;
	}
	public void setAssessment(PortAssessmentDetailEBean assessment) {
		this.assessment = assessment;
	}
	public CargoLogSheetCargoDetailEBean getLogSheet() {
		return logSheet;
	}
	public void setLogSheet(CargoLogSheetCargoDetailEBean logSheet) {
		this.logSheet = logSheet;
	}
	
	
	//Added By Debjit
	
	public String getCargo_category() {
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getCargo_category();
		}
		return cargo_category;
	}
	public void setCargo_category(String cargo_category) {
		this.cargo_category = cargo_category;
	}
	public ContainerGateInEBean getContainerGateIn() {
		return containerGateIn;
	}
	public void setContainerGateIn(ContainerGateInEBean containerGateIn) {
		this.containerGateIn = containerGateIn;
	}
//	public TrafficIncentiveGenerationStEBean getIncentive() {
//		return incentive;
//	}
//	public void setIncentive(TrafficIncentiveGenerationStEBean incentive) {
//		this.incentive = incentive;
//	}
	public String getCargo_uom() {
		return cargo_uom;
	}
	public void setCargo_uom(String cargo_uom) {
		this.cargo_uom = cargo_uom;
	}
	public String getConv_factor() {
		return conv_factor;
	}
	public void setConv_factor(String conv_factor) {
		this.conv_factor = conv_factor;
	}
	public String getNorms() {
		return norms;
	}
	public void setNorms(String norms) {
		this.norms = norms;
	}
	public String getDatum() {
		return datum;
	}
	public void setDatum(String datum) {
		this.datum = datum;
	}
	public String getCargo_uom_desc() {
		if(uomEBean != null){
			return this.uomEBean.getUom_desc();		
		}
		return cargo_uom_desc;
	}
	public void setCargo_uom_desc(String cargo_uom_desc) {
		this.cargo_uom_desc = cargo_uom_desc;
	}
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	public String getGroup_desc() {
		if(groupDescViewEBean != null){
			return this.groupDescViewEBean.getDescript();
		}
		return group_desc;
	}
	public void setGroup_desc(String group_desc) {
		this.group_desc = group_desc;
	}
	public GroupDescViewEBean getGroupDescViewEBean() {
		return groupDescViewEBean;
	}
	public void setGroupDescViewEBean(GroupDescViewEBean groupDescViewEBean) {
		this.groupDescViewEBean = groupDescViewEBean;
	}
	public IaEaClosureEBean getClosure() {
		return closure;
	}
	public void setClosure(IaEaClosureEBean closure) {
		this.closure = closure;
	}
	public List<CargoDetailEBean> getDetailList() {
		return detailList;
	}
	public void setDetailList(List<CargoDetailEBean> detailList) {
		this.detailList = detailList;
	}
	
	/* Added By Sumoy */
	
	public String getIpa_cargo_cd() {
		return ipa_cargo_cd;
	}
	public void setIpa_cargo_cd(String ipa_cargo_cd) {
		this.ipa_cargo_cd = ipa_cargo_cd;
	}
	
	/* Added By Sumoy */
	
}
