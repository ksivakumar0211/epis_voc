package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;

@Entity
@Table(name="PACKAGE_TYPE_VW113") 
public class CargoOccupancyPackageTypeViewEBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String package_type_code; 
	private String package_type_desc; 
	private String active_flag;
	
	// Ayan Start

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "package_type_code")
	@Transient private CargoOccupancyHeaderEBean occupancyHeader;
		
	// Ayan End
	
	
	public String getPackage_type_code() {
		return package_type_code;
	}
	public void setPackage_type_code(String package_type_code) {
		this.package_type_code = package_type_code;
	}
	public String getPackage_type_desc() {
		return package_type_desc;
	}
	public void setPackage_type_desc(String package_type_desc) {
		this.package_type_desc = package_type_desc;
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

}
