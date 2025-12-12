package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;

@Entity
@Table(name="PO_BARGE_VCN_VW") 
public class BergeVCNViewEBean  implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id private String calinv_vcn; 
	private String vessel_name;
	private String vessel_no;
	
	//Ayan Start
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "calinv_vcn")
		@Transient private CargoLogSheetHdrEBean cargoLogSheetForBerge;
		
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
	public CargoLogSheetHdrEBean getCargoLogSheetForBerge() {
		return cargoLogSheetForBerge;
	}
	public void setCargoLogSheetForBerge(CargoLogSheetHdrEBean cargoLogSheetForBerge) {
		this.cargoLogSheetForBerge = cargoLogSheetForBerge;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

}
