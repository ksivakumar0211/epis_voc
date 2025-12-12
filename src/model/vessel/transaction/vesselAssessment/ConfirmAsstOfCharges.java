package model.vessel.transaction.vesselAssessment;

import java.util.ArrayList;

import model.portOperation.transaction.assessment.PortAssessmentHeaderPojo;

public class ConfirmAsstOfCharges {
	
	public ConfirmAsstOfCharges() {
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
