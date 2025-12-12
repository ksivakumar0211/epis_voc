package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

public class DocDetail implements Serializable{
    public DocDetail() {
    }
    private VesProDetail VesselProfileDetails;

    public void setVesselProfileDetails(VesProDetail vesselProfileDetails) {
        this.VesselProfileDetails = vesselProfileDetails;
    }

    public VesProDetail getVesselProfileDetails() {
        if(VesselProfileDetails==null) VesselProfileDetails = new VesProDetail();  
        return VesselProfileDetails;
    }
}
