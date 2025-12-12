package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.portOperation.master.pcsPackageType.PCSPackageTypeEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.serviceType.ServiceTypeEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(CargoChargeAssesmentDetailPK.class)
@Table(name="PO_TD_REQCOC_CARGO_PCS")
public class CargoChargeAssesmentDetailEBean implements IAuditEBean, Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id private String reqcoc_cargo_number;
	@Id private String reqcoc_document_number;
	@Id private String reqcoc_amendment_number;
	
	private String record_type;
	private String record_number;
	
	private String service_type;
	@Transient private String service_type_desc;
	//For Service Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "service_type", insertable = false, updatable = false)
	private ServiceTypeEBean serviceTypeEBean;
	//For Service Lookup (starts)
	
	private String sub_service_type;
	@Transient private String sub_service_type_desc;
	//For Service Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "sub_service_type", insertable = false, updatable = false)
	private ServiceEBean serviceEBean;
	//For Service Lookup (starts)
	
	private String cargo_type;
	@Transient private String cargo_type_desc;
	@Transient private String pcs_cargo_type_desc;
	//For Cargo Type Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_type", insertable = false, updatable = false)
	private POScargoTypeEBean cargoTypeEBean;
	//For CargoType Lookup (starts)
	
	private String handling_type;
	@Transient private String handlingTypeDesc;
	
	private String quantity_weight1;
	
	private String uom1;
	@Transient private String uom_desc;
	@Transient private String pcs_uom_desc;
	//For Unit Of Measurement1 Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom1", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	//For Unit Of Measurement1 Lookup (ends)
	
	private String quantity_weight2;
	
	private String uom2;
	@Transient private String uom2_desc;
	@Transient private String pcs_uom2_desc;
	//For Unit Of Measurement2 Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom2", insertable = false, updatable = false)
	private UOMEBean uom2EBean;
	//For Unit Of Measurement2 Lookup (ends)
	
	private String volume;
	
	private String unit_of_volume;
	@Transient private String unit_of_volume_desc;
	@Transient private String pcs_uom_of_volume_desc;
	
	//For Unit Of Volume Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unit_of_volume", insertable = false, updatable = false)
	private UOMEBean uomVolEBean;
	//For Unit Of Volume Lookup (ends)
	
	private String uom_demurrage;
	@Transient private String uom_demurrage_desc;
	@Transient private String pcs_uom_demurrage_desc;
	
	//For Unit Of Measurement Demmurage Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_demurrage", insertable = false, updatable = false)
	private UOMEBean uomDemurrageEBean;
	//For Unit Of Measurement Demmurage Lookup (ends)
	
	private String cargo_value_cif;
	private String cargo_value_fob;
	private String no_of_package;
	
	private String type_of_package;
	@Transient private String type_of_package_desc;
	@Transient private String pcs_type_of_package_desc;
	//For Type Of Package Lookup (starts)
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "type_of_package", insertable = false, updatable = false)
	private PCSPackageTypeEBean packageTypeEBean;
	//For Type Of Package Lookup (starts)
	
	private String weight_demurrage;
	
	/// Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da.
	@Temporal(TemporalType.DATE)
	private Date date_demurrage_paid;
	@Transient private String date_demurrage_paid_s;
	
	@Temporal(TemporalType.DATE)
	private Date landing_date;
	@Transient private String landing_date_s;
	/// End of modification.
	
	private String no_of_do;
	
	private String back_to_town;
	@Transient private String backToTownDesc;
	
	private String disposal_mode;
	@Transient private String disposalModeDesc;
	
	private String area_occupied;
	
	private String is_charitable;
	@Transient private String isCharitableDesc;
	
	private String icd_code;
	private String destination;
	private String mode_of_operation;
	@Transient private String modeOfOperationDesc;

	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@ManyToOne
	@JoinColumns(
		{
		@JoinColumn(name="reqcoc_document_number",referencedColumnName="reqcoc_document_number",insertable=false, updatable=false),
		@JoinColumn(name="reqcoc_amendment_number",referencedColumnName="reqcoc_amendment_number",insertable=false, updatable=false)
		}
	)
	private CargoChargeAssesmentEBean cargoChargeAssesmentHeader;
	
	@OneToMany(mappedBy="cargoChargeAssesmentDetail",cascade=CascadeType.ALL)
    private List<CargoChargeAssesmentCommDODEBean> commDOD;
    
    @OneToMany(mappedBy="cargoChargeAssesmentDetail",cascade=CascadeType.ALL)
    private List<CargoChargeAssesmentContDODEBean> contDOD;
	
	//Getter And Setter Methods starts
	
	public String getReqcoc_cargo_number() {
		return reqcoc_cargo_number;
	}
	public void setReqcoc_cargo_number(String reqcoc_cargo_number) {
		this.reqcoc_cargo_number = reqcoc_cargo_number;
	}
	public String getReqcoc_document_number() {
		return reqcoc_document_number;
	}
	public void setReqcoc_document_number(String reqcoc_document_number) {
		this.reqcoc_document_number = reqcoc_document_number;
	}
	public String getReqcoc_amendment_number() {
		return reqcoc_amendment_number;
	}
	public void setReqcoc_amendment_number(String reqcoc_amendment_number) {
		this.reqcoc_amendment_number = reqcoc_amendment_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getRecord_number() {
		return record_number;
	}
	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}
	public String getService_type() {
		return service_type;
	}
	public void setService_type(String service_type) {
		this.service_type = service_type;
	}
	public String getSub_service_type() {
		return sub_service_type;
	}
	public void setSub_service_type(String sub_service_type) {
		this.sub_service_type = sub_service_type;
	}
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}
	public String getHandling_type() {
		return handling_type;
	}
	public void setHandling_type(String handling_type) {
		this.handling_type = handling_type;
	}
	public String getQuantity_weight1() {
		return quantity_weight1;
	}
	public void setQuantity_weight1(String quantity_weight1) {
		this.quantity_weight1 = quantity_weight1;
	}
	public String getUom1() {
		return uom1;
	}
	public void setUom1(String uom1) {
		this.uom1 = uom1;
	}
	public String getQuantity_weight2() {
		return quantity_weight2;
	}
	public void setQuantity_weight2(String quantity_weight2) {
		this.quantity_weight2 = quantity_weight2;
	}
	public String getUom2() {
		return uom2;
	}
	public void setUom2(String uom2) {
		this.uom2 = uom2;
	}
	public String getVolume() {
		return volume;
	}
	public void setVolume(String volume) {
		this.volume = volume;
	}
	public String getUnit_of_volume() {
		return unit_of_volume;
	}
	public void setUnit_of_volume(String unit_of_volume) {
		this.unit_of_volume = unit_of_volume;
	}
	public String getCargo_value_cif() {
		return cargo_value_cif;
	}
	public void setCargo_value_cif(String cargo_value_cif) {
		this.cargo_value_cif = cargo_value_cif;
	}
	public String getCargo_value_fob() {
		return cargo_value_fob;
	}
	public void setCargo_value_fob(String cargo_value_fob) {
		this.cargo_value_fob = cargo_value_fob;
	}
	public String getNo_of_package() {
		return no_of_package;
	}
	public void setNo_of_package(String no_of_package) {
		this.no_of_package = no_of_package;
	}
	public String getType_of_package() {
		return type_of_package;
	}
	public void setType_of_package(String type_of_package) {
		this.type_of_package = type_of_package;
	}
	public String getWeight_demurrage() {
		return weight_demurrage;
	}
	public void setWeight_demurrage(String weight_demurrage) {
		this.weight_demurrage = weight_demurrage;
	}
	public String getUom_demurrage() {
		return uom_demurrage;
	}
	public void setUom_demurrage(String uom_demurrage) {
		this.uom_demurrage = uom_demurrage;
	}
	public Date getDate_demurrage_paid() {
		return date_demurrage_paid;
	}
	public void setDate_demurrage_paid(Date date_demurrage_paid) {
		this.date_demurrage_paid = date_demurrage_paid;
	}
	public Date getLanding_date() {
		return landing_date;
	}
	public void setLanding_date(Date landing_date) {
		this.landing_date = landing_date;
	}
	public String getNo_of_do() {
		return no_of_do;
	}
	public void setNo_of_do(String no_of_do) {
		this.no_of_do = no_of_do;
	}
	public String getBack_to_town() {
		return back_to_town;
	}
	public void setBack_to_town(String back_to_town) {
		this.back_to_town = back_to_town;
	}
	public String getDisposal_mode() {
		return disposal_mode;
	}
	public void setDisposal_mode(String disposal_mode) {
		this.disposal_mode = disposal_mode;
	}
	public String getArea_occupied() {
		return area_occupied;
	}
	public void setArea_occupied(String area_occupied) {
		this.area_occupied = area_occupied;
	}
	public String getIs_charitable() {
		return is_charitable;
	}
	public void setIs_charitable(String is_charitable) {
		this.is_charitable = is_charitable;
	}
	public String getIcd_code() {
		return icd_code;
	}
	public void setIcd_code(String icd_code) {
		this.icd_code = icd_code;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getMode_of_operation() {
		return mode_of_operation;
	}
	public void setMode_of_operation(String mode_of_operation) {
		this.mode_of_operation = mode_of_operation;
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
	public String getHandlingTypeDesc() {
		if(this.handling_type != null)
		{
			if(this.handling_type.equals("M"))
				return "Mechanical";
			else 
				if(this.handling_type.equals("C"))
					return "Conventional";
				else
					return "...";
		}
		return handlingTypeDesc;
	}
	public void setHandlingTypeDesc(String handlingTypeDesc) {
		this.handlingTypeDesc = handlingTypeDesc;
	}
	public String getDisposalModeDesc() {
		if(this.disposal_mode != null)
		{
			if(this.disposal_mode.equals("L"))
				return "Loose";
			else 
				if(this.disposal_mode.equals("B"))
					return "Bag";
				else
					return "...";
		}
		return disposalModeDesc;
	}
	public void setDisposalModeDesc(String disposalModeDesc) {
		this.disposalModeDesc = disposalModeDesc;
	}
	
	public String getIsCharitableDesc() {
		if(this.is_charitable != null)
		{
			if(this.is_charitable.equals("Y"))
				return "Yes";
			else 
				if(this.is_charitable.equals("N"))
					return "No";
				else
					return "...";
		}
		return isCharitableDesc;
	}
	
	public void setIsCharitableDesc(String isCharitableDesc) {
		this.isCharitableDesc = isCharitableDesc;
	}
	
	
	public String getBackToTownDesc() {
		if(this.back_to_town != null)
		{
			if(this.back_to_town.equals("Y"))
				return "Yes";
			else 
				if(this.back_to_town.equals("N"))
					return "No";
				else
					return "...";
		}
		return backToTownDesc;
	}
	public void setBackToTownDesc(String backToTownDesc) {
		this.backToTownDesc = backToTownDesc;
	}
	public String getModeOfOperationDesc() {
		if(this.mode_of_operation != null)
		{
			if(this.mode_of_operation.equals("A"))
				return "mechanical";
			else 
				if(this.mode_of_operation.equals("B"))
					return "Manual";
				else
					return "...";
		}
		return modeOfOperationDesc;
	}
	public void setModeOfOperationDesc(String modeOfOperationDesc) {
		this.modeOfOperationDesc = modeOfOperationDesc;
	}
	public CargoChargeAssesmentEBean getCargoChargeAssesmentHeader() {
		return cargoChargeAssesmentHeader;
	}
	public void setCargoChargeAssesmentHeader(
			CargoChargeAssesmentEBean cargoChargeAssesmentHeader) {
		this.cargoChargeAssesmentHeader = cargoChargeAssesmentHeader;
	}
	public List<CargoChargeAssesmentCommDODEBean> getCommDOD() {
		return commDOD;
	}
	public void setCommDOD(List<CargoChargeAssesmentCommDODEBean> commDOD) {
		this.commDOD = commDOD;
	}
	public List<CargoChargeAssesmentContDODEBean> getContDOD() {
		return contDOD;
	}
	public void setContDOD(List<CargoChargeAssesmentContDODEBean> contDOD) {
		this.contDOD = contDOD;
	}
	
	/// Date field modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da.
	public String getDate_demurrage_paid_s() {
		date_demurrage_paid_s=ModelUtil.dateYYYYToString(this.date_demurrage_paid);
		return date_demurrage_paid_s;
	}
	public void setDate_demurrage_paid_s(String date_demurrage_paid_s) {
		this.date_demurrage_paid_s = date_demurrage_paid_s;
		this.date_demurrage_paid=ModelUtil.stringToDateYYYY(date_demurrage_paid_s);
	}
	public String getLanding_date_s() {
		landing_date_s=ModelUtil.dateYYYYToString(this.landing_date);
		return landing_date_s;
	}
	public void setLanding_date_s(String landing_date_s) {
		this.landing_date_s = landing_date_s;
		this.landing_date=ModelUtil.stringToDateYYYY(landing_date_s);
	}
	/// End of modification.
	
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
	
	
	public String getPcs_cargo_type_desc() {
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getPcs_cargo_type_cd();
		}
		return pcs_cargo_type_desc;
	}
	public void setPcs_cargo_type_desc(String pcs_cargo_type_desc) {
		this.pcs_cargo_type_desc = pcs_cargo_type_desc;
	}
	
	public String getPcs_type_of_package_desc() {
		if (this.packageTypeEBean != null)
		{
			return this.packageTypeEBean.getPcs_package_type_code();
		}
		return pcs_type_of_package_desc;
	}
	public void setPcs_type_of_package_desc(String pcs_type_of_package_desc) {
		this.pcs_type_of_package_desc = pcs_type_of_package_desc;
	}
	public POScargoTypeEBean getCargoTypeEBean() {
		return cargoTypeEBean;
	}
	public void setCargoTypeEBean(POScargoTypeEBean cargoTypeEBean) {
		this.cargoTypeEBean = cargoTypeEBean;
	}
	public String getUom_desc() {
		if (this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getPcs_uom_desc() {
		if (this.uomEBean != null)
		{
			return this.uomEBean.getPcs_uom_cd();
		}
		return pcs_uom_desc;
	}
	public void setPcs_uom_desc(String pcs_uom_desc) {
		this.pcs_uom_desc = pcs_uom_desc;
	}
	
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	public String getUom2_desc() {
		if (this.uom2EBean != null)
		{
			return this.uom2EBean.getUom_desc();
		}
		return uom2_desc;
	}
	public void setUom2_desc(String uom2_desc) {
		this.uom2_desc = uom2_desc;
	}
	
	public String getPcs_uom2_desc() {
		if (this.uom2EBean != null)
		{
			return this.uom2EBean.getPcs_uom_cd();
		}
		return pcs_uom2_desc;
	}
	public void setPcs_uom2_desc(String pcs_uom2_desc) {
		this.pcs_uom2_desc = pcs_uom2_desc;
	}
	
	public UOMEBean getUom2EBean() {
		return uom2EBean;
	}
	public void setUom2EBean(UOMEBean uom2eBean) {
		uom2EBean = uom2eBean;
	}
	public String getUnit_of_volume_desc() {
		if (this.uomVolEBean != null)
		{
			return this.uomVolEBean.getUom_desc();
		}
		return unit_of_volume_desc;
	}
	public void setUnit_of_volume_desc(String unit_of_volume_desc) {
		this.unit_of_volume_desc = unit_of_volume_desc;
	}
	public String getPcs_uom_of_volume_desc() {
		if (this.uomVolEBean != null)
		{
			return this.uomVolEBean.getPcs_uom_cd();
		}
		return pcs_uom_of_volume_desc;
	}
	public void setPcs_uom_of_volume_desc(String pcs_uom_of_volume_desc) {
		this.pcs_uom_of_volume_desc = pcs_uom_of_volume_desc;
	}
	public UOMEBean getUomVolEBean() {
		return uomVolEBean;
	}
	public void setUomVolEBean(UOMEBean uomVolEBean) {
		this.uomVolEBean = uomVolEBean;
	}
	
	public String getUom_demurrage_desc() {
		if (this.uomDemurrageEBean != null)
		{
			return this.uomDemurrageEBean.getUom_desc();
		}
		return uom_demurrage_desc;
	}
	public void setUom_demurrage_desc(String uom_demurrage_desc) {
		this.uom_demurrage_desc = uom_demurrage_desc;
	}
	
	public String getPcs_uom_demurrage_desc() {
		if (this.uomDemurrageEBean != null)
		{
			return this.uomDemurrageEBean.getPcs_uom_cd();
		}
		return pcs_uom_demurrage_desc;
	}
	public void setPcs_uom_demurrage_desc(String pcs_uom_demurrage_desc) {
		this.pcs_uom_demurrage_desc = pcs_uom_demurrage_desc;
	}
	
	public UOMEBean getUomDemurrageEBean() {
		return uomDemurrageEBean;
	}
	public void setUomDemurrageEBean(UOMEBean uomDemurrageEBean) {
		this.uomDemurrageEBean = uomDemurrageEBean;
	}
	
	public String getType_of_package_desc() {
		if (this.packageTypeEBean != null)
		{
			return this.packageTypeEBean.getPackage_type_desc();
		}
		return type_of_package_desc;
	}
	public void setType_of_package_desc(String type_of_package_desc) {
		this.type_of_package_desc = type_of_package_desc;
	}
	public PCSPackageTypeEBean getPackageTypeEBean() {
		return packageTypeEBean;
	}
	public void setPackageTypeEBean(PCSPackageTypeEBean packageTypeEBean) {
		this.packageTypeEBean = packageTypeEBean;
	}
	
	public String getService_type_desc() {
		if (this.serviceTypeEBean != null)
		{
			return this.serviceTypeEBean.getService_type_desc();
		}
		return service_type_desc;
	}
	public void setService_type_desc(String service_type_desc) {
		this.service_type_desc = service_type_desc;
	}
	public ServiceTypeEBean getServiceTypeEBean() {
		return serviceTypeEBean;
	}
	public void setServiceTypeEBean(ServiceTypeEBean serviceTypeEBean) {
		this.serviceTypeEBean = serviceTypeEBean;
	}
	
	public String getSub_service_type_desc() {
		if (this.serviceEBean != null)
		{
			return this.serviceEBean.getService_desc();
		}
		return sub_service_type_desc;
	}
	public void setSub_service_type_desc(String sub_service_type_desc) {
		this.sub_service_type_desc = sub_service_type_desc;
	}
	public ServiceEBean getServiceEBean() {
		return serviceEBean;
	}
	public void setServiceEBean(ServiceEBean serviceEBean) {
		this.serviceEBean = serviceEBean;
	}
	
	@Transient private String statusDraftSubmit;

	public String getStatusDraftSubmit() {
		return statusDraftSubmit;
	}
	public void setStatusDraftSubmit(String statusDraftSubmit) {
		this.statusDraftSubmit = statusDraftSubmit;
	}
	
	//Getter And Setter Methods ends
	
}
