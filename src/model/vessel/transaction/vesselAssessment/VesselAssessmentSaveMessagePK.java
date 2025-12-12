package model.vessel.transaction.vesselAssessment;

import java.io.Serializable;

public class VesselAssessmentSaveMessagePK implements Serializable{
	
	private static final long serialVersionUID = 1L;

    private String vsl_type_cd;
    
    private String zone_id;
    



	public VesselAssessmentSaveMessagePK() {super();}

	public VesselAssessmentSaveMessagePK(String vsl_type_cd, String zone_id ) {
		super();
	
		this.vsl_type_cd = vsl_type_cd;
		this.zone_id = zone_id;
	}

	public String getVsl_type_cd() {
		return vsl_type_cd;
	}

	public void setVsl_type_cd(String vsl_type_cd) {
		this.vsl_type_cd = vsl_type_cd;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public int hashCode() {
        return (int) vsl_type_cd.hashCode()+ zone_id.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof VesselAssessmentSaveMessagePK)) return false;
        VesselAssessmentSaveMessagePK pk = (VesselAssessmentSaveMessagePK) obj;
        return pk.vsl_type_cd.equals(vsl_type_cd) && pk.zone_id.equals(zone_id);
    }
}
