package model.rsm.transaction.iftdgnConsignment;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import model.util.IAuditEBean;

@Entity
@IdClass(IFTDGNConsignmentEBeanPK.class)
@Table(name="RM_T_IFTDGN_Consignment")
public class IFTDGNConsignmentEBean implements IAuditEBean, Serializable {
	
	@Id
	private String vcn;
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}


	@Id
	private String ca_code ;   
	
	private String igm_number;        			         
	private String record_type;                      	
	private String record_number;                    	
	private String container_number;                 	
	private String container_classification;         	
	private String container_iso_code ;              	
	private String shippers_own_container_flag;     	
	private String cargo_eta;                        	
	private String polor_discharge_code;             	
	private String dolor_discharge;                  	
	private String final_port_of_discharge;          	
	private String cargo_type;                       	
	private String equipment_status;                 	
	private String rsd_cert_number;                  	
	private String rsd_cert_date;                    	
	private String rsd_validity_date;                	
	private String igm_line_number;                  	
	private String igm_subline_number;               	
	private String sb_number ;                       	
	private String mlo_class ;  
	private String imo_class ; //need discussion imdg code
	private String un_imdg_number ;                 	
	private String container_or_cargo ;              	
	private String cargo_description;                	
	private String marks_and_numbers ;               	
	private String number_of_packages;              	
	private String package_type;                    	
	private String unit_of_quantity;                 	
	private String weight_of_consignment;            	
	private String weight_of_dangerous_substance;    	
	private String handling_instructions;            	
	private String ems;                              	
	private String mfag;                            	
	private String descript_of_filled_cylinders; 	    
	private String storage_instruction;              	
	private String max_flash_point;                  	
	private String min_flash_point;                  	
	private String stowage_position_on_board ;       	
	private String toal_no_of_cylinders_in_vessel;  	
	private String toal_qty_of_cylinders_in_vesel; 
	
	public String getImo_class() {
		return imo_class;
	}

	public void setImo_class(String imo_class) {
		this.imo_class = imo_class;
	}
	
	public String getCa_code() {
		return ca_code;
	}

	public void setCa_code(String ca_code) {
		this.ca_code = ca_code;
	}

	public String getIgm_number() {
		return igm_number;
	}

	public void setIgm_number(String igm_number) {
		this.igm_number = igm_number;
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

	public String getContainer_number() {
		return container_number;
	}

	public void setContainer_number(String container_number) {
		this.container_number = container_number;
	}

	public String getContainer_classification() {
		return container_classification;
	}

	public void setContainer_classification(String container_classification) {
		this.container_classification = container_classification;
	}

	public String getContainer_iso_code() {
		return container_iso_code;
	}

	public void setContainer_iso_code(String container_iso_code) {
		this.container_iso_code = container_iso_code;
	}

	public String getShippers_own_container_flag() {
		return shippers_own_container_flag;
	}

	public void setShippers_own_container_flag(String shippers_own_container_flag) {
		this.shippers_own_container_flag = shippers_own_container_flag;
	}

	public String getCargo_eta() {
		return cargo_eta;
	}

	public void setCargo_eta(String cargo_eta) {
		this.cargo_eta = cargo_eta;
	}

	public String getPolor_discharge_code() {
		return polor_discharge_code;
	}

	public void setPolor_discharge_code(String polor_discharge_code) {
		this.polor_discharge_code = polor_discharge_code;
	}

	public String getDolor_discharge() {
		return dolor_discharge;
	}

	public void setDolor_discharge(String dolor_discharge) {
		this.dolor_discharge = dolor_discharge;
	}

	public String getFinal_port_of_discharge() {
		return final_port_of_discharge;
	}

	public void setFinal_port_of_discharge(String final_port_of_discharge) {
		this.final_port_of_discharge = final_port_of_discharge;
	}

	public String getCargo_type() {
		return cargo_type;
	}

	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}

	public String getEquipment_status() {
		return equipment_status;
	}

	public void setEquipment_status(String equipment_status) {
		this.equipment_status = equipment_status;
	}

	public String getRsd_cert_number() {
		return rsd_cert_number;
	}

	public void setRsd_cert_number(String rsd_cert_number) {
		this.rsd_cert_number = rsd_cert_number;
	}

	public String getRsd_cert_date() {
		return rsd_cert_date;
	}

	public void setRsd_cert_date(String rsd_cert_date) {
		this.rsd_cert_date = rsd_cert_date;
	}

	public String getRsd_validity_date() {
		return rsd_validity_date;
	}

	public void setRsd_validity_date(String rsd_validity_date) {
		this.rsd_validity_date = rsd_validity_date;
	}

	public String getIgm_line_number() {
		return igm_line_number;
	}

	public void setIgm_line_number(String igm_line_number) {
		this.igm_line_number = igm_line_number;
	}

	public String getIgm_subline_number() {
		return igm_subline_number;
	}

	public void setIgm_subline_number(String igm_subline_number) {
		this.igm_subline_number = igm_subline_number;
	}

	public String getSb_number() {
		return sb_number;
	}

	public void setSb_number(String sb_number) {
		this.sb_number = sb_number;
	}

	public String getMlo_class() {
		return mlo_class;
	}

	public void setMlo_class(String mlo_class) {
		this.mlo_class = mlo_class;
	}

	public String getUn_imdg_number() {
		return un_imdg_number;
	}

	public void setUn_imdg_number(String un_imdg_number) {
		this.un_imdg_number = un_imdg_number;
	}

	public String getContainer_or_cargo() {
		return container_or_cargo;
	}

	public void setContainer_or_cargo(String container_or_cargo) {
		this.container_or_cargo = container_or_cargo;
	}

	public String getCargo_description() {
		return cargo_description;
	}

	public void setCargo_description(String cargo_description) {
		this.cargo_description = cargo_description;
	}

	public String getMarks_and_numbers() {
		return marks_and_numbers;
	}

	public void setMarks_and_numbers(String marks_and_numbers) {
		this.marks_and_numbers = marks_and_numbers;
	}

	public String getNumber_of_packages() {
		return number_of_packages;
	}

	public void setNumber_of_packages(String number_of_packages) {
		this.number_of_packages = number_of_packages;
	}

	public String getPackage_type() {
		return package_type;
	}

	public void setPackage_type(String package_type) {
		this.package_type = package_type;
	}

	public String getUnit_of_quantity() {
		return unit_of_quantity;
	}

	public void setUnit_of_quantity(String unit_of_quantity) {
		this.unit_of_quantity = unit_of_quantity;
	}

	public String getWeight_of_consignment() {
		return weight_of_consignment;
	}

	public void setWeight_of_consignment(String weight_of_consignment) {
		this.weight_of_consignment = weight_of_consignment;
	}

	public String getWeight_of_dangerous_substance() {
		return weight_of_dangerous_substance;
	}

	public void setWeight_of_dangerous_substance(
			String weight_of_dangerous_substance) {
		this.weight_of_dangerous_substance = weight_of_dangerous_substance;
	}

	public String getHandling_instructions() {
		return handling_instructions;
	}

	public void setHandling_instructions(String handling_instructions) {
		this.handling_instructions = handling_instructions;
	}

	public String getEms() {
		return ems;
	}

	public void setEms(String ems) {
		this.ems = ems;
	}

	public String getMfag() {
		return mfag;
	}

	public void setMfag(String mfag) {
		this.mfag = mfag;
	}

	public String getDescript_of_filled_cylinders() {
		return descript_of_filled_cylinders;
	}

	public void setDescript_of_filled_cylinders(String descript_of_filled_cylinders) {
		this.descript_of_filled_cylinders = descript_of_filled_cylinders;
	}

	public String getStorage_instruction() {
		return storage_instruction;
	}

	public void setStorage_instruction(String storage_instruction) {
		this.storage_instruction = storage_instruction;
	}

	public String getMax_flash_point() {
		return max_flash_point;
	}

	public void setMax_flash_point(String max_flash_point) {
		this.max_flash_point = max_flash_point;
	}

	public String getMin_flash_point() {
		return min_flash_point;
	}

	public void setMin_flash_point(String min_flash_point) {
		this.min_flash_point = min_flash_point;
	}

	public String getStowage_position_on_board() {
		return stowage_position_on_board;
	}

	public void setStowage_position_on_board(String stowage_position_on_board) {
		this.stowage_position_on_board = stowage_position_on_board;
	}

	public String getToal_no_of_cylinders_in_vessel() {
		return toal_no_of_cylinders_in_vessel;
	}

	public void setToal_no_of_cylinders_in_vessel(
			String toal_no_of_cylinders_in_vessel) {
		this.toal_no_of_cylinders_in_vessel = toal_no_of_cylinders_in_vessel;
	}

	public String getToal_qty_of_cylinders_in_vesel() {
		return toal_qty_of_cylinders_in_vesel;
	}

	public void setToal_qty_of_cylinders_in_vesel(
			String toal_qty_of_cylinders_in_vesel) {
		this.toal_qty_of_cylinders_in_vesel = toal_qty_of_cylinders_in_vesel;
	}


	 	




	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private static final long serialVersionUID = 1L;

	public IFTDGNConsignmentEBean() {
		super();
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
		 
	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	
	public Date getModified_on() {
		return modified_on;
	}

	@Override
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}


	@Override
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

}
