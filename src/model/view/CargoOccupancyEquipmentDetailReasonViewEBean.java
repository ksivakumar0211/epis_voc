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
@Table(name="REASON_VW118")
public class CargoOccupancyEquipmentDetailReasonViewEBean implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String reason_cd; 
	private String reason_desc; 
	private String active_flag;
	
	// Ayan Start

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "reason_cd")
	@Transient private CargoOccupancyEquipmentDetailEBean occupancyEquipmentDetail;
		
	// Ayan End
	
	public String getReason_cd() {
		return reason_cd;
	}
	public void setReason_cd(String reason_cd) {
		this.reason_cd = reason_cd;
	}
	public String getReason_desc() {
		return reason_desc;
	}
	public void setReason_desc(String reason_desc) {
		this.reason_desc = reason_desc;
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
