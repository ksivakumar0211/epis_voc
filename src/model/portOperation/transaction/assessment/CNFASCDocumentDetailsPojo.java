package model.portOperation.transaction.assessment;

import java.util.ArrayList;

public class CNFASCDocumentDetailsPojo {

	public CNFASCDocumentDetailsPojo() {
		super();
		// TODO Auto-generated constructor stub
	}
	private PortAssessmentHeaderPojo ConfirmOfChargesHeader;
//	private PortAssessmentDetailPojo ServicesDetails;
	
	private ArrayList ServicesDetails;

	public PortAssessmentHeaderPojo getConfirmOfChargesHeader() {
		if(ConfirmOfChargesHeader == null)
			ConfirmOfChargesHeader = new PortAssessmentHeaderPojo();
		return ConfirmOfChargesHeader;
	}
	public void setConfirmOfChargesHeader(
			PortAssessmentHeaderPojo confirmOfChargesHeader) {
		ConfirmOfChargesHeader = confirmOfChargesHeader;
	}
	public ArrayList getServicesDetails() {
		return ServicesDetails;
	}
	public void setServicesDetails(ArrayList servicesDetails) {
		ServicesDetails = servicesDetails;
	}
	
	

}
