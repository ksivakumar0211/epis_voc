package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.cargologsheet.CargoLogSheetContainerDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;

@Entity
@Table(name="LOCMASTER_VW142")
public class CargoLogSheetLocationViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String location_cd;
	private String location_name; 
	private String active_flag;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "location_cd")
//	@Transient private CargoLogSheetContainerDetailEBean container;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "location_cd")
//	@Transient private CargoLogSheetHdrEBean logSheetHeader;
	
	public String getLocation_cd() {
		return location_cd;
	}
	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}
	public String getLocation_name() {
		return location_name;
	}
	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
//	public CargoLogSheetContainerDetailEBean getContainer() {
//		return container;
//	}
//	public void setContainer(CargoLogSheetContainerDetailEBean container) {
//		this.container = container;
//	}
//	public CargoLogSheetHdrEBean getLogSheetHeader() {
//		return logSheetHeader;
//	}
//	public void setLogSheetHeader(CargoLogSheetHdrEBean logSheetHeader) {
//		this.logSheetHeader = logSheetHeader;
//	}
}
