package model.portOperation.transaction.rentRequisition;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="LOCMASTER_vw")
public class LocMasterVwEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	private String location_cd;
	private String location_name;
	private String active_flag;
	@Transient private String activeFlagDesc;
	private String uom_cd; //Priyanka added
	private String uom; //Priyanka added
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
			@JoinColumn(name = "location_cd")
			@Transient private RentRequisitionEBean rentRequisitionEBean;

			
	//Amritava End
			public String getUom_cd() {
				return uom_cd;
			}
			public void setUom_cd(String uom_cd) {
				this.uom_cd = uom_cd;
			}
			public String getUom() {
				return uom;
			}
			public void setUom(String uom) {
				this.uom = uom;
			}
			public RentRequisitionEBean getRentRequisitionEBean() {
				return rentRequisitionEBean;
			}
			public void setRentRequisitionEBean(RentRequisitionEBean rentRequisitionEBean) {
				this.rentRequisitionEBean = rentRequisitionEBean;
			}
}
