package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;

@Entity
@IdClass(CargoChargeAssesmentDetailPK.class)
@Table(name="PO_TD_REQCOC_CARGO_PCS_ST")
public class CargoChargeAssesmentDetailSTEBean implements IAuditEBean, Serializable{
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	@Id private String reqcoc_cargo_number;
	@Id private String reqcoc_document_number;
	@Id private String reqcoc_amendment_number;
	
	private String record_type;
	private String record_number;
	private String service_type;
	private String sub_service_type;
	private String cargo_type;
	private String handling_type;
	private String quantity_weight1;
	private String uom1;
	private String quantity_weight2;
	private String uom2;	
	private String volume;
	private String unit_of_volume;
	private String uom_demurrage;
	private String cargo_value_cif;
	private String cargo_value_fob;
	private String no_of_package;
	private String type_of_package;
	private String weight_demurrage;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_demurrage_paid;
@Transient private String date_demurrage_paid_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date landing_date;
	@Transient private String landing_date_s;
	
	private String no_of_do;
	private String back_to_town;
	private String disposal_mode;
	private String area_occupied;
	private String is_charitable;
	private String icd_code;
	private String destination;
	private String mode_of_operation;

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
	private CargoChargeAssesmentSTEBean cargoChargeAssesmentHeader;
	
	@OneToMany(mappedBy="cargoChargeAssesmentDetail",cascade=CascadeType.ALL)
    private List<CargoChargeAssesmentCommDODSTEBean> commDOD;
    
    @OneToMany(mappedBy="cargoChargeAssesmentDetail",cascade=CascadeType.ALL)
    private List<CargoChargeAssesmentContDODSTEBean> contDOD;
    
    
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
	public String getUom_demurrage() {
		return uom_demurrage;
	}
	public void setUom_demurrage(String uom_demurrage) {
		this.uom_demurrage = uom_demurrage;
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
	public Date getDate_demurrage_paid() {
		return date_demurrage_paid;
	}
	public void setDate_demurrage_paid(Date date_demurrage_paid) {
		this.date_demurrage_paid = date_demurrage_paid;
	}
	public String getDate_demurrage_paid_s() {
		date_demurrage_paid_s=this.pcsDateFormatString(this.date_demurrage_paid);
		return date_demurrage_paid_s;
	}
	public void setDate_demurrage_paid_s(String date_demurrage_paid_s) {
		this.date_demurrage_paid_s = date_demurrage_paid_s;
		this.date_demurrage_paid=this.stringPcsDateFormat(date_demurrage_paid_s);
	}
	public Date getLanding_date() {
		return landing_date;
	}
	public void setLanding_date(Date landing_date) {
		this.landing_date = landing_date;
	}
	public String getLanding_date_s() {
		landing_date_s=this.pcsDateFormatString(this.landing_date);
		return landing_date_s;
	}
	public void setLanding_date_s(String landing_date_s) {
		this.landing_date_s = landing_date_s;
		this.landing_date=this.stringPcsDateFormat(landing_date_s);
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
	public CargoChargeAssesmentSTEBean getCargoChargeAssesmentHeader() {
		return cargoChargeAssesmentHeader;
	}
	public void setCargoChargeAssesmentHeader(
			CargoChargeAssesmentSTEBean cargoChargeAssesmentHeader) {
		this.cargoChargeAssesmentHeader = cargoChargeAssesmentHeader;
	}
	public List<CargoChargeAssesmentCommDODSTEBean> getCommDOD() {
		return commDOD;
	}
	public void setCommDOD(List<CargoChargeAssesmentCommDODSTEBean> commDOD) {
		this.commDOD = commDOD;
	}
	public List<CargoChargeAssesmentContDODSTEBean> getContDOD() {
		return contDOD;
	}
	public void setContDOD(List<CargoChargeAssesmentContDODSTEBean> contDOD) {
		this.contDOD = contDOD;
	}
	private String pcsDateFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateFormat.format(date);
		return s;
	}
	
	private Date stringPcsDateFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateFormat.parse(date_s);
		} catch (Exception e) {					// ParseException has been commented on 24.11.2012.
		}
		return date;
	}
	
	

}
