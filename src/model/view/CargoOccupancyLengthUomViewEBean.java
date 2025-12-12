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
@Table(name="VS_M_UOM_VW190") 
public class CargoOccupancyLengthUomViewEBean implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String uom_cd; 
	private String uom_desc; 
	private String active_flag;
	
	// Ayan Start

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private CargoOccupancyHeaderEBean occupancyLength;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "uom_cd")
	@Transient private CargoOccupancyHeaderEBean occupancyWidth;
	
	// Ayan End
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public CargoOccupancyHeaderEBean getOccupancyLength() {
		return occupancyLength;
	}
	public void setOccupancyLength(CargoOccupancyHeaderEBean occupancyLength) {
		this.occupancyLength = occupancyLength;
	}
	public CargoOccupancyHeaderEBean getOccupancyWidth() {
		return occupancyWidth;
	}
	public void setOccupancyWidth(CargoOccupancyHeaderEBean occupancyWidth) {
		this.occupancyWidth = occupancyWidth;
	}
	
}
