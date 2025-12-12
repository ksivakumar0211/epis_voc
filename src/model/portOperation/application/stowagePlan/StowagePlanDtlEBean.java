/*********************************************************************
*
* File Name:				StowagePlanDtlEBean.java
* Date of Creation:		    04-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II; Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/
package model.portOperation.application.stowagePlan;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumns;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import model.util.IAuditEBean;

@Entity
@IdClass(StowagePlanDtlPK.class)
@Table(name="PO_TD_STOPLN_PCS") 

public class StowagePlanDtlEBean implements IAuditEBean, Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id private String stopln_document_number;
	@Id private String stopln_amendment_number;   
	@Id private String dtl_sl_number;			 //Composite PK
	
	private String record_type;
	private String equipment_status; 
	private String container_number;
	private String bl_sb_no;
	private String vessel_bay;
	private String vessel_row; 
	private String vessel_tier;
	private String vessel_sub_tier; 
	private String deck_hold_indicator;
	private String discharge_hook_no;
	private String load_hook_no; 
	private String hook_discharge_sequence; 
	private String hook_load_sequence; 
	private String discharge_operational_unit_no; 
	private String load_operational_unit;
	private String operational_unit_discharge_seq; 
	private String operational_unit_load_seq; 
	private String call_discharge_status;
	private String call_load_status; 
	private String discharge_container_no; 
	private String load_container_number;
	private String weight_category_pre_stowage;
	private String port_discharge_stowage;
	private String weight_category_stowage;
	private Date message_date;
	private String unit_of_quantity;
	private String weight_quantity; 
	private String number_of_packages;
	private String container_temperature;
	private String unit_of_temperature; 
	private String dimension_code; 
	private String over_dim_length; 
	private String over_dim_width;
	private String over_dim_height; 
	private String imo_class;
	private String un_imdg_no;
	private String flash_point;
	private String goods_description; 
	private String created_by;	
	private String modified_by;
	
	
	private String import_remain_flag;
	
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	//Added By Rittwika Starts
//	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumns({
//			@JoinColumn(name = "dtl_sl_number", referencedColumnName="dtl_sl_number", insertable=false, updatable=false),
//			@JoinColumn(name = "stopln_document_number", referencedColumnName="stopln_document_number", insertable=false, updatable=false),
//			@JoinColumn(name = "stopln_amendment_number", referencedColumnName="stopln_amendment_number", insertable=false, updatable=false)
//		})
//	@Transient private StowagePlanningHdrEBean stowagePlEBean;
//	
//	public StowagePlanningHdrEBean getStowagePlEBean() {
//		return stowagePlEBean;
//	}
//	public void setStowagePlEBean(StowagePlanningHdrEBean stowagePlEBean) {
//		this.stowagePlEBean = stowagePlEBean;
//	}	
	
	//Added By Rittwika Ends
	/* ********************************************************************
	 * Mapping For StowagePlanHeader with Composite PK Starts Here
	 * ********************************************************************/
	 
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="stopln_document_number", referencedColumnName="stopln_document_number", insertable=false, updatable=false),
			@JoinColumn(name="stopln_amendment_number", referencedColumnName="stopln_amendment_number", insertable=false, updatable=false)
				})
    private StowagePlanHdrEBean stowagePlanHdr;

	
	/* ********************************************************************
	 * Mapping For StowagePlanHeader with Composite PK Ends Here
	 * ********************************************************************/
	
	
	/* getter setter starts*/
		
	public StowagePlanHdrEBean getStowagePlanHdr() {
		return stowagePlanHdr;
	}
	public void setStowagePlanHdr(StowagePlanHdrEBean stowagePlanHdr) {
		this.stowagePlanHdr = stowagePlanHdr;
	}
	public String getStopln_document_number() {
		return stopln_document_number;
	}
	public void setStopln_document_number(String stopln_document_number) {
		this.stopln_document_number = stopln_document_number;
	}
	public String getStopln_amendment_number() {
		return stopln_amendment_number;
	}
	public void setStopln_amendment_number(String stopln_amendment_number) {
		this.stopln_amendment_number = stopln_amendment_number;
	}
	public String getDtl_sl_number() {
		return dtl_sl_number;
	}
	public void setDtl_sl_number(String dtl_sl_number) {
		this.dtl_sl_number = dtl_sl_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getEquipment_status() {
		return equipment_status;
	}
	public void setEquipment_status(String equipment_status) {
		this.equipment_status = equipment_status;
	}
	public String getContainer_number() {
		return container_number;
	}
	public void setContainer_number(String container_number) {
		this.container_number = container_number;
	}
	public String getBl_sb_no() {
		return bl_sb_no;
	}
	public void setBl_sb_no(String bl_sb_no) {
		this.bl_sb_no = bl_sb_no;
	}
	public String getVessel_bay() {
		return vessel_bay;
	}
	public void setVessel_bay(String vessel_bay) {
		this.vessel_bay = vessel_bay;
	}
	public String getVessel_row() {
		return vessel_row;
	}
	public void setVessel_row(String vessel_row) {
		this.vessel_row = vessel_row;
	}
	public String getVessel_tier() {
		return vessel_tier;
	}
	public void setVessel_tier(String vessel_tier) {
		this.vessel_tier = vessel_tier;
	}
	public String getVessel_sub_tier() {
		return vessel_sub_tier;
	}
	public void setVessel_sub_tier(String vessel_sub_tier) {
		this.vessel_sub_tier = vessel_sub_tier;
	}
	public String getDeck_hold_indicator() {
		return deck_hold_indicator;
	}
	public void setDeck_hold_indicator(String deck_hold_indicator) {
		this.deck_hold_indicator = deck_hold_indicator;
	}
	public String getDischarge_hook_no() {
		return discharge_hook_no;
	}
	public void setDischarge_hook_no(String discharge_hook_no) {
		this.discharge_hook_no = discharge_hook_no;
	}
	public String getLoad_hook_no() {
		return load_hook_no;
	}
	public void setLoad_hook_no(String load_hook_no) {
		this.load_hook_no = load_hook_no;
	}
	public String getHook_discharge_sequence() {
		return hook_discharge_sequence;
	}
	public void setHook_discharge_sequence(String hook_discharge_sequence) {
		this.hook_discharge_sequence = hook_discharge_sequence;
	}
	public String getHook_load_sequence() {
		return hook_load_sequence;
	}
	public void setHook_load_sequence(String hook_load_sequence) {
		this.hook_load_sequence = hook_load_sequence;
	}
	public String getDischarge_operational_unit_no() {
		return discharge_operational_unit_no;
	}
	public void setDischarge_operational_unit_no(
			String discharge_operational_unit_no) {
		this.discharge_operational_unit_no = discharge_operational_unit_no;
	}
	public String getLoad_operational_unit() {
		return load_operational_unit;
	}
	public void setLoad_operational_unit(String load_operational_unit) {
		this.load_operational_unit = load_operational_unit;
	}
	public String getOperational_unit_discharge_seq() {
		return operational_unit_discharge_seq;
	}
	public void setOperational_unit_discharge_seq(
			String operational_unit_discharge_seq) {
		this.operational_unit_discharge_seq = operational_unit_discharge_seq;
	}
	public String getOperational_unit_load_seq() {
		return operational_unit_load_seq;
	}
	public void setOperational_unit_load_seq(String operational_unit_load_seq) {
		this.operational_unit_load_seq = operational_unit_load_seq;
	}
	public String getCall_discharge_status() {
		return call_discharge_status;
	}
	public void setCall_discharge_status(String call_discharge_status) {
		this.call_discharge_status = call_discharge_status;
	}
	public String getCall_load_status() {
		return call_load_status;
	}
	public void setCall_load_status(String call_load_status) {
		this.call_load_status = call_load_status;
	}
	public String getDischarge_container_no() {
		return discharge_container_no;
	}
	public void setDischarge_container_no(String discharge_container_no) {
		this.discharge_container_no = discharge_container_no;
	}
	public String getLoad_container_number() {
		return load_container_number;
	}
	public void setLoad_container_number(String load_container_number) {
		this.load_container_number = load_container_number;
	}
	public String getWeight_category_pre_stowage() {
		return weight_category_pre_stowage;
	}
	public void setWeight_category_pre_stowage(String weight_category_pre_stowage) {
		this.weight_category_pre_stowage = weight_category_pre_stowage;
	}
	public String getPort_discharge_stowage() {
		return port_discharge_stowage;
	}
	public void setPort_discharge_stowage(String port_discharge_stowage) {
		this.port_discharge_stowage = port_discharge_stowage;
	}
	public String getWeight_category_stowage() {
		return weight_category_stowage;
	}
	public void setWeight_category_stowage(String weight_category_stowage) {
		this.weight_category_stowage = weight_category_stowage;
	}
	public Date getMessage_date() {
		return message_date;
	}
	public void setMessage_date(Date message_date) {
		this.message_date = message_date;
	}
	public String getUnit_of_quantity() {
		return unit_of_quantity;
	}
	public void setUnit_of_quantity(String unit_of_quantity) {
		this.unit_of_quantity = unit_of_quantity;
	}
	public String getWeight_quantity() {
		return weight_quantity;
	}
	public void setWeight_quantity(String weight_quantity) {
		this.weight_quantity = weight_quantity;
	}
	public String getNumber_of_packages() {
		return number_of_packages;
	}
	public void setNumber_of_packages(String number_of_packages) {
		this.number_of_packages = number_of_packages;
	}
	public String getContainer_temperature() {
		return container_temperature;
	}
	public void setContainer_temperature(String container_temperature) {
		this.container_temperature = container_temperature;
	}
	public String getUnit_of_temperature() {
		return unit_of_temperature;
	}
	public void setUnit_of_temperature(String unit_of_temperature) {
		this.unit_of_temperature = unit_of_temperature;
	}
	public String getDimension_code() {
		return dimension_code;
	}
	public void setDimension_code(String dimension_code) {
		this.dimension_code = dimension_code;
	}
	public String getOver_dim_length() {
		return over_dim_length;
	}
	public void setOver_dim_length(String over_dim_length) {
		this.over_dim_length = over_dim_length;
	}
	public String getOver_dim_width() {
		return over_dim_width;
	}
	public void setOver_dim_width(String over_dim_width) {
		this.over_dim_width = over_dim_width;
	}
	public String getOver_dim_height() {
		return over_dim_height;
	}
	public void setOver_dim_height(String over_dim_height) {
		this.over_dim_height = over_dim_height;
	}
	public String getImo_class() {
		return imo_class;
	}
	public void setImo_class(String imo_class) {
		this.imo_class = imo_class;
	}
	public String getUn_imdg_no() {
		return un_imdg_no;
	}
	public void setUn_imdg_no(String un_imdg_no) {
		this.un_imdg_no = un_imdg_no;
	}
	public String getFlash_point() {
		return flash_point;
	}
	public void setFlash_point(String flash_point) {
		this.flash_point = flash_point;
	}
	public String getGoods_description() {
		return goods_description;
	}
	public void setGoods_description(String goods_description) {
		this.goods_description = goods_description;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getImport_remain_flag() {
		return import_remain_flag;
	}
	public void setImport_remain_flag(String import_remain_flag) {
		this.import_remain_flag = import_remain_flag;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	
	/* getter setter end*/
	
	
	

}
