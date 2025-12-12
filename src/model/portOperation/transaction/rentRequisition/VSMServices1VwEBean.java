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
@Table(name="VS_M_SERVICES_1VW")
public class VSMServices1VwEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	private String 	service_cd;
	private String service_desc;
	private String active_flag;
	@Transient private String activeFlagDesc;
	
	public String getService_cd() {
		return service_cd;
	}
	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}
	public String getService_desc() {
		return service_desc;
	}
	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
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
		@JoinColumn(name = "service_cd")
		@Transient private RentRequisitionEBean rentRequisitionEBean;

		public RentRequisitionEBean getRentRequisitionEBean() {
			return rentRequisitionEBean;
		}
		public void setRentRequisitionEBean(RentRequisitionEBean rentRequisitionEBean) {
			this.rentRequisitionEBean = rentRequisitionEBean;
		}
		
   //Amritava End
		

}
