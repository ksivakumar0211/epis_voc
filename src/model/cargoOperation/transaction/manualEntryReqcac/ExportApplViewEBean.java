package model.cargoOperation.transaction.manualEntryReqcac;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_EA_LIST_VW") 
public class ExportApplViewEBean implements Serializable  {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String ia_ea_no;
	private String vessel_name;
	private String cargo_desc;

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getCargo_desc() {
		return cargo_desc;
	}

	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	
	
}
