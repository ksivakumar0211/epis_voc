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
@Table(name="PO_CALINV_VCN_VW_183")
public class CalinvVcnVW183EBean implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	private String vcn;
	private String vessel_no;
	private String vessel_name;
	
	
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	
	/*Amritava Start*/
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vcn")
	@Transient private RentRequisitionEBean rentRequisitionEBean;

	public RentRequisitionEBean getRentRequisitionEBean() {
		return rentRequisitionEBean;
	}
	public void setRentRequisitionEBean(RentRequisitionEBean rentRequisitionEBean) {
		this.rentRequisitionEBean = rentRequisitionEBean;
	}
	
	/*Amriatva End*/

	

}
