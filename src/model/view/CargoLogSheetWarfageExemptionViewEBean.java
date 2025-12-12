package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.cargologsheet.CargoLogSheetCargoDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetContainerDetailEBean;
@Entity
@Table(name="PO_TABDET_WHARFAGE_EXEMP_VW141")
public class CargoLogSheetWarfageExemptionViewEBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String field_code;
	private String descript;
	private String active_flag;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "field_code")
	@Transient private CargoLogSheetContainerDetailEBean container;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "field_code")
	@Transient private CargoLogSheetCargoDetailEBean cargo;
	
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
	public CargoLogSheetContainerDetailEBean getContainer() {
		return container;
	}
	public void setContainer(CargoLogSheetContainerDetailEBean container) {
		this.container = container;
	}
	public CargoLogSheetCargoDetailEBean getCargo() {
		return cargo;
	}
	public void setCargo(CargoLogSheetCargoDetailEBean cargo) {
		this.cargo = cargo;
	}

}
