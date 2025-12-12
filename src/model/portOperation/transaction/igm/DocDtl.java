package model.portOperation.transaction.igm;

import java.io.Serializable;

import model.portOperation.application.shutOutCargo.ShutOutCargoHdr;

public class DocDtl implements Serializable{
	public DocDtl() {
    }
	
	private VesselInfo vesinfo;

	public VesselInfo getVesinfo() {
		return vesinfo;
	}

	public void setVesinfo(VesselInfo vesinfo) {
		if(vesinfo==null) vesinfo = new VesselInfo();  
		this.vesinfo = vesinfo;
	}
	
	
}
