package model.portOperation.transaction.calinv;

public class CALINVDocumentDetailsPojo {
	public CALINVDocumentDetailsPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	private CALINVPojo VoyageDetails;
//	private PortAssessmentDetailPojo ServicesDetails;
	
	
	public CALINVPojo getVoyageDetails() {
		if(VoyageDetails == null)
			VoyageDetails = new CALINVPojo();
		return VoyageDetails;
	}
	public void setVoyageDetails(CALINVPojo voyageDetails) {
		VoyageDetails = voyageDetails;
	}
	
	

	
	
}
