package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryDetailEBean;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryHeaderEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;

@Entity
@Table(name="WAREHOUSE_TYPE_VW111") 
public class CargoOccupancyWareHouseTypeViewEBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String field_code; 
	private String descript; 
	private String active_flag;
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "field_code")
	@Transient private CargoOccupancyHeaderEBean occupancyHeader;
	
	// Ayan End
	
	// Priyanka Starts
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "field_code")
	@Transient private CargoChargeAssessmentEntryDetailEBean cargoChargeAssessmentEntryDetail;
	
	// Priyanka Ends
	
	// Priyanka Starts
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "field_code")
	@Transient private CargoChargeAssessmentEntryHeaderEBean cargoChargeAssessmentEntryHdr;
	
	// Priyanka Ends
	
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
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public CargoOccupancyHeaderEBean getOccupancyHeader() {
		return occupancyHeader;
	}
	public void setOccupancyHeader(CargoOccupancyHeaderEBean occupancyHeader) {
		this.occupancyHeader = occupancyHeader;
	}
	public CargoChargeAssessmentEntryDetailEBean getCargoChargeAssessmentEntryDetail() {
		return cargoChargeAssessmentEntryDetail;
	}
	public void setCargoChargeAssessmentEntryDetail(
			CargoChargeAssessmentEntryDetailEBean cargoChargeAssessmentEntryDetail) {
		this.cargoChargeAssessmentEntryDetail = cargoChargeAssessmentEntryDetail;
	}
	public CargoChargeAssessmentEntryHeaderEBean getCargoChargeAssessmentEntryHdr() {
		return cargoChargeAssessmentEntryHdr;
	}
	public void setCargoChargeAssessmentEntryHdr(
			CargoChargeAssessmentEntryHeaderEBean cargoChargeAssessmentEntryHdr) {
		this.cargoChargeAssessmentEntryHdr = cargoChargeAssessmentEntryHdr;
	}

}
