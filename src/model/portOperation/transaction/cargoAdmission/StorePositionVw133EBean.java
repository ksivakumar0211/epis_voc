package model.portOperation.transaction.cargoAdmission;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@Table(name="STORE_POSITION_VW133")
public class StorePositionVw133EBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id private String position_id; 
	
	private String warehouse_desc; 
	private String bay_desc; 
	private String active_flag;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "position_id")
	@Transient private CargoAdmissionEBean cargoAdmissionEBean;
	
	
	public String getPosition_id() {
		return position_id;
	}
	public void setPosition_id(String position_id) {
		this.position_id = position_id;
	}
	public String getWarehouse_desc() {
		return warehouse_desc;
	}
	public void setWarehouse_desc(String warehouse_desc) {
		this.warehouse_desc = warehouse_desc;
	}
	public String getBay_desc() {
		return bay_desc;
	}
	public void setBay_desc(String bay_desc) {
		this.bay_desc = bay_desc;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public CargoAdmissionEBean getCargoAdmissionEBean() {
		return cargoAdmissionEBean;
	}
	public void setCargoAdmissionEBean(CargoAdmissionEBean cargoAdmissionEBean) {
		this.cargoAdmissionEBean = cargoAdmissionEBean;
	} 

}
