package model.portOperation.transaction.storageOrder;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="PO_CALINV_VCN_VW121")
public class CalinvVcnVw121EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String calinv_vcn; 
	
	private String vessel_name;

	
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

}
