package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyEquipmentDetailEBean;

@Entity
@Table(name="EQUIP_TYPE_VW117")
public class CargoOccupancyEquipmentTypeViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String equip_type_cd; 
	private String equip_type_desc; 
	private String active_flag;
	
	// Ayan Start

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "equip_type_cd")
	@Transient private CargoOccupancyEquipmentDetailEBean occupancyEquipmentDetail;
		
	// Ayan End
	
	public String getEquip_type_cd() {
		return equip_type_cd;
	}
	public void setEquip_type_cd(String equip_type_cd) {
		this.equip_type_cd = equip_type_cd;
	}
	public String getEquip_type_desc() {
		return equip_type_desc;
	}
	public void setEquip_type_desc(String equip_type_desc) {
		this.equip_type_desc = equip_type_desc;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public CargoOccupancyEquipmentDetailEBean getOccupancyEquipmentDetail() {
		return occupancyEquipmentDetail;
	}
	public void setOccupancyEquipmentDetail(
			CargoOccupancyEquipmentDetailEBean occupancyEquipmentDetail) {
		this.occupancyEquipmentDetail = occupancyEquipmentDetail;
	}
	
}
