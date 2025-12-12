package model.portOperation.transaction.cargoChargeAssessmentEntry;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="PO_T_CARGO_VW")
public class CargoViewEBean implements Serializable{

	
	private static final long serialVersionUID = 1L;
	@Id 
	private String cargo_cd; 
	private String cargo_cd_desc;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "cargo_cd")
	@Transient private CargoChargeAssessmentEntryHeaderEBean cargoChargeAssessmentEntryHeaderEBean;

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}

	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}

	public CargoChargeAssessmentEntryHeaderEBean getCargoChargeAssessmentEntryHeaderEBean() {
		return cargoChargeAssessmentEntryHeaderEBean;
	}

	public void setCargoChargeAssessmentEntryHeaderEBean(
			CargoChargeAssessmentEntryHeaderEBean cargoChargeAssessmentEntryHeaderEBean) {
		this.cargoChargeAssessmentEntryHeaderEBean = cargoChargeAssessmentEntryHeaderEBean;
	}	
	
}
