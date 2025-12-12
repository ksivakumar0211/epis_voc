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
@Table(name="TC_GN_M_USER_vw")
public class TCGNMUserVwEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	private String user_id;
	private String user_name;
	private String active_flag;
	@Transient private String activeFlagDesc;
	
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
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
			@JoinColumn(name = "user_id")
			@Transient private RentRequisitionEBean rentRequisitionEBean;

			public RentRequisitionEBean getRentRequisitionEBean() {
				return rentRequisitionEBean;
			}
			public void setRentRequisitionEBean(RentRequisitionEBean rentRequisitionEBean) {
				this.rentRequisitionEBean = rentRequisitionEBean;
			}
			
	   //Amritava End
	
}
