package model.portOperation.transaction.assessment;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import model.util.IAuditEBean;

@Entity
@IdClass(ConfirmationAdvAssChargesCargoDetailPK.class)
@Table(name="PO_TD_CNFASC_CARGO_PCS")
public class ConfirmationAdvAssChargesCargoDetailEBean implements IAuditEBean,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String cnfasc_cargo_number; 
	@Id private String cnfasc_document_number; 
	@Id private String cnfasc_amendment_number; 
	private String record_type; 
	private String record_number; 
	private String service_type;
	private String sub_service_type;
	private String quantity_weight1;
	private String uom1;
	private String quantity_weight2;
	private String uom2;
	private String cargo_value_cif_fob;
	private String no_of_package;
	private String type_of_package;
	private String weight_demurrage;
	private String uom_demurrage;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date date_demurrage_paid;
	
	private String rate;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date vessel_discharge_completion;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date general_landing_date;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date last_free_date;
	
	private String service_amount;
	private String rebate_rate;
	private String rebate_tot_amount;
	private String wharfage_entry_no;
	private String service_amount_after_rebate;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="cnfasc_document_number",referencedColumnName="cnfasc_document_number",insertable=false, updatable=false),
				 	@JoinColumn(name="cnfasc_amendment_number",referencedColumnName="cnfasc_amendment_number",insertable=false, updatable=false)
				  }
				)
	private ConfirmationAdvAssChargesHeaderEBean cnfHeader;
	
	public String getCnfasc_cargo_number() {
		return cnfasc_cargo_number;
	}

	public void setCnfasc_cargo_number(String cnfasc_cargo_number) {
		this.cnfasc_cargo_number = cnfasc_cargo_number;
	}

	public String getCnfasc_document_number() {
		return cnfasc_document_number;
	}

	public void setCnfasc_document_number(String cnfasc_document_number) {
		this.cnfasc_document_number = cnfasc_document_number;
	}

	public String getCnfasc_amendment_number() {
		return cnfasc_amendment_number;
	}

	public void setCnfasc_amendment_number(String cnfasc_amendment_number) {
		this.cnfasc_amendment_number = cnfasc_amendment_number;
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

	public String getCargo_value_cif_fob() {
		return cargo_value_cif_fob;
	}

	public void setCargo_value_cif_fob(String cargo_value_cif_fob) {
		this.cargo_value_cif_fob = cargo_value_cif_fob;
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

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public Date getVessel_discharge_completion() {
		return vessel_discharge_completion;
	}

	public void setVessel_discharge_completion(Date vessel_discharge_completion) {
		this.vessel_discharge_completion = vessel_discharge_completion;
	}

	public Date getGeneral_landing_date() {
		return general_landing_date;
	}

	public void setGeneral_landing_date(Date general_landing_date) {
		this.general_landing_date = general_landing_date;
	}

	public Date getLast_free_date() {
		return last_free_date;
	}

	public void setLast_free_date(Date last_free_date) {
		this.last_free_date = last_free_date;
	}

	public String getService_amount() {
		return service_amount;
	}

	public void setService_amount(String service_amount) {
		this.service_amount = service_amount;
	}

	public String getRebate_rate() {
		return rebate_rate;
	}

	public void setRebate_rate(String rebate_rate) {
		this.rebate_rate = rebate_rate;
	}

	public String getRebate_tot_amount() {
		return rebate_tot_amount;
	}

	public void setRebate_tot_amount(String rebate_tot_amount) {
		this.rebate_tot_amount = rebate_tot_amount;
	}

	public String getWharfage_entry_no() {
		return wharfage_entry_no;
	}

	public void setWharfage_entry_no(String wharfage_entry_no) {
		this.wharfage_entry_no = wharfage_entry_no;
	}

	public String getService_amount_after_rebate() {
		return service_amount_after_rebate;
	}

	public void setService_amount_after_rebate(String service_amount_after_rebate) {
		this.service_amount_after_rebate = service_amount_after_rebate;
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

	public ConfirmationAdvAssChargesHeaderEBean getCnfHeader() {
		return cnfHeader;
	}

	public void setCnfHeader(ConfirmationAdvAssChargesHeaderEBean cnfHeader) {
		this.cnfHeader = cnfHeader;
	}
}
