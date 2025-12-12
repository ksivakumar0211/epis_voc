package model.view;

import java.io.Serializable;


public class BerthWiseVesselMovementViewEPk implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String movement_type;
	private String vessel_no;
	public BerthWiseVesselMovementViewEPk() {
		super();
		// TODO Auto-generated constructor stub
	}
	public BerthWiseVesselMovementViewEPk(String movement_type, String vessel_no) {
		super();
		this.movement_type = movement_type;
		this.vessel_no = vessel_no;
	}
	
	@Override
	public int hashCode() {
		 return (int) movement_type.hashCode() + vessel_no.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof BerthWiseVesselMovementViewEPk)) return false;
        BerthWiseVesselMovementViewEPk pk = (BerthWiseVesselMovementViewEPk) obj;
        
        return pk.movement_type.equals(movement_type) && pk.vessel_no.equals(vessel_no);
	}
	
	public String getMovement_type() {
		return movement_type;
	}
	public void setMovement_type(String movement_type) {
		this.movement_type = movement_type;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
}
