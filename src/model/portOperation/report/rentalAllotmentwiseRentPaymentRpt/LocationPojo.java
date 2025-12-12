package model.portOperation.report.rentalAllotmentwiseRentPaymentRpt;

import java.io.Serializable;

public class LocationPojo implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String land_type_code;
	private String land_type;
	public String getLand_type_code() {
		return land_type_code;
	}
	public void setLand_type_code(String land_type_code) {
		this.land_type_code = land_type_code;
	}
	public String getLand_type() {
		return land_type;
	}
	public void setLand_type(String land_type) {
		this.land_type = land_type;
	}
	
	
}
