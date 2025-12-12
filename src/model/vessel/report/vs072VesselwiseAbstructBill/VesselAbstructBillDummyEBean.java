package model.vessel.report.vs072VesselwiseAbstructBill;

import java.io.Serializable;

public class VesselAbstructBillDummyEBean  implements Serializable {
	private static final long serialVersionUID = 1L;
	
	String vessel_no;
	String vessel_name;
	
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
	
}
