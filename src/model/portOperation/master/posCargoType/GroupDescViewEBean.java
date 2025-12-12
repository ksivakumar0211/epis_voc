package model.portOperation.master.posCargoType;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.transaction.gateIn.GateInEBean;

@Entity
@Table(name="PO_CARGO_GROUP_VW") 
public class GroupDescViewEBean implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String short_name;
	private String descript;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "short_name")
	@Transient private POScargoTypeEBean cargoTypeEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "short_name")
	@Transient private CargoEBean cargoEBean;
	
	public String getShort_name() {
		return short_name;
	}
	public void setShort_name(String short_name) {
		this.short_name = short_name;
	}
	public String getDescript() {
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	public POScargoTypeEBean getCargoTypeEBean() {
		return cargoTypeEBean;
	}
	public void setCargoTypeEBean(POScargoTypeEBean cargoTypeEBean) {
		this.cargoTypeEBean = cargoTypeEBean;
	}
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	
}
