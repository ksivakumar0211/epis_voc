package model.portOperation.application.bermanOutgoingXml;


public class BermanDocumentDetailsPojo {
	
	public BermanDocumentDetailsPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	private BermanPojo BerthAllotmentDetails;
	public BermanPojo getBerthAllotmentDetails() {
		if(BerthAllotmentDetails == null)
			BerthAllotmentDetails = new BermanPojo();
		return BerthAllotmentDetails;
	}
	public void setBerthAllotmentDetails(BermanPojo berthAllotmentDetails) {
		BerthAllotmentDetails = berthAllotmentDetails;
	}
	

}
