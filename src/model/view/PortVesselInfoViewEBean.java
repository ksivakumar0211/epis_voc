package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.cargoOperation.transaction.iaEaClosure.IaEaClosureEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;

@Entity
@Table(name="PO_VESSEL_INFO_VW")
public class PortVesselInfoViewEBean implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id	private String calinv_vcn; 
	private String vessel_name;
	private String status_foreign_coastal; 
	private String status_foreign_coastal_desc;
	private String vessel_type_code;
	private String vessel_type;
	private String vessel_no;
	
	//Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "calinv_vcn")
	@Transient private CargoLogSheetHdrEBean cargoLogSheet;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "calinv_vcn")
	@Transient private ImportExportApplicationHeaderEBean iaEa;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vessel_no",referencedColumnName="vessel_no")
	@Transient private IaEaClosureEBean closure;
	
	//Ayan End
	
	
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}
	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}
	public String getStatus_foreign_coastal_desc() {
		return status_foreign_coastal_desc;
	}
	public void setStatus_foreign_coastal_desc(String status_foreign_coastal_desc) {
		this.status_foreign_coastal_desc = status_foreign_coastal_desc;
	}
	public String getVessel_type_code() {
		return vessel_type_code;
	}
	public void setVessel_type_code(String vessel_type_code) {
		this.vessel_type_code = vessel_type_code;
	}
	public String getVessel_type() {
		return vessel_type;
	}
	public void setVessel_type(String vessel_type) {
		this.vessel_type = vessel_type;
	}
	public CargoLogSheetHdrEBean getCargoLogSheet() {
		return cargoLogSheet;
	}
	public void setCargoLogSheet(CargoLogSheetHdrEBean cargoLogSheet) {
		this.cargoLogSheet = cargoLogSheet;
	}
	public ImportExportApplicationHeaderEBean getIaEa() {
		return iaEa;
	}
	public void setIaEa(ImportExportApplicationHeaderEBean iaEa) {
		this.iaEa = iaEa;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public IaEaClosureEBean getClosure() {
		return closure;
	}
	public void setClosure(IaEaClosureEBean closure) {
		this.closure = closure;
	}

}
