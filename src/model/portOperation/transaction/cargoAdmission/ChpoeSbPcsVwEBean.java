package model.portOperation.transaction.cargoAdmission;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_CHPOE05_SB_PCS_VW145")
public class ChpoeSbPcsVwEBean implements Serializable {

private static final long serialVersionUID = 1L;

	@Id private String invoice_serial_number;
	
	private String sb_date;
	private String exporter_name; 
	private String marks_numbers; 
	private String sb_no; 
	private String item_no;
	private String itc_hs;
	private String item_description;
	private String quantity;
	private String unit_of_measurement;
	private String fob_value;
	
	
	public String getInvoice_serial_number() {
		return invoice_serial_number;
	}
	public void setInvoice_serial_number(String invoice_serial_number) {
		this.invoice_serial_number = invoice_serial_number;
	}
	public String getSb_date() {
		return sb_date;
	}
	public void setSb_date(String sb_date) {
		this.sb_date = sb_date;
	}
	public String getExporter_name() {
		return exporter_name;
	}
	public void setExporter_name(String exporter_name) {
		this.exporter_name = exporter_name;
	}
	public String getMarks_numbers() {
		return marks_numbers;
	}
	public void setMarks_numbers(String marks_numbers) {
		this.marks_numbers = marks_numbers;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getItc_hs() {
		return itc_hs;
	}
	public void setItc_hs(String itc_hs) {
		this.itc_hs = itc_hs;
	}
	public String getItem_description() {
		return item_description;
	}
	public void setItem_description(String item_description) {
		this.item_description = item_description;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getUnit_of_measurement() {
		return unit_of_measurement;
	}
	public void setUnit_of_measurement(String unit_of_measurement) {
		this.unit_of_measurement = unit_of_measurement;
	}
	public String getFob_value() {
		return fob_value;
	}
	public void setFob_value(String fob_value) {
		this.fob_value = fob_value;
	}

}
