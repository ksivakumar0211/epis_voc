package model.portOperation.application.bermanOutgoingXml.logTable;

import java.io.Serializable;

public class VesselRouteDetailsDtlPK implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String berman_document_number; //PK
	private String berman_ammendment_number; //PK
	private String route_number; //PK
	
	public VesselRouteDetailsDtlPK() {super();}
	
	public VesselRouteDetailsDtlPK(String route_number,String berman_document_number,String berman_ammendment_number) {
		super();
		this.berman_document_number = berman_document_number;
		this.berman_ammendment_number = berman_ammendment_number;
		this.route_number = route_number;
		
	}

	public String getBerman_document_number() {
		return berman_document_number;
	}
	public void setBerman_document_number(String berman_document_number) {
		this.berman_document_number = berman_document_number;
	}
	public String getBerman_ammendment_number() {
		return berman_ammendment_number;
	}
	public void setBerman_ammendment_number(String berman_ammendment_number) {
		this.berman_ammendment_number = berman_ammendment_number;
	}
	public String getRoute_number() {
		return route_number;
	}
	public void setRoute_number(String route_number) {
		this.route_number = route_number;
	}
	
	public int hashCode() {
        return (int) berman_document_number.hashCode() + berman_ammendment_number.hashCode() + route_number.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof VesselRouteDetailsDtlPK)) return false;
        VesselRouteDetailsDtlPK pk = (VesselRouteDetailsDtlPK) obj;
        return pk.berman_document_number.equals(berman_document_number) && pk.berman_ammendment_number.equals(berman_ammendment_number) && pk.route_number.equals(route_number);
    }
}
