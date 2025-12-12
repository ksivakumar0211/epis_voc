package model.portOperation.master.vehicleTypeMaster;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.rentRequisition.RentRequisitionEBean;

@Entity
@Table(name="VS_M_UOM_VW")
public class VSMUOMVWEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
		
	@Id
	private String uom_cd;
	private String uom_desc;
	private String active_flag;
	@Transient private String activeFlagDesc;
	
	
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getUom_desc() {
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	public String getActiveFlagDesc() {
		if (this.active_flag != null) {
			if (this.active_flag.equals("Y"))
				return "Yes";
			else if (this.active_flag.equals("N"))
				return "No";
			else
				return "...";
		}
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	
	//Amritava Start
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name = "uom_cd")
			@Transient private VehicleTypeMasterEBean vehicleTypeMasterEBean;
			@Transient private RentRequisitionEBean rentRequisitionEBean;
   //Amritava End

	//VehicleTypeMasterEBean Getters Setters Starts

	public VehicleTypeMasterEBean getVehicleTypeMasterEBean() {
			return vehicleTypeMasterEBean;
		}
	public void setVehicleTypeMasterEBean(
			VehicleTypeMasterEBean vehicleTypeMasterEBean) {
			this.vehicleTypeMasterEBean = vehicleTypeMasterEBean;
		}
	//VehicleTypeMasterEBean Getters Setters Ends

	//RentRequisitionEBean Getters Setters Starts
	public RentRequisitionEBean getRentRequisitionEBean() {
		return rentRequisitionEBean;
	}
	public void setRentRequisitionEBean(RentRequisitionEBean rentRequisitionEBean) {
		this.rentRequisitionEBean = rentRequisitionEBean;
	}
	//RentRequisitionEBean Getters Setters Ends
}
