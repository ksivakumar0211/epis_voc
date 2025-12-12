package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;

public class DocDtl implements Serializable{
	public DocDtl(){
		
	}
	public AssOfCargoChargesHdr AssessmentOfChargesHeader;
	public CargoServDet CargoServiceDetails;
	
	public AssOfCargoChargesHdr getAssessmentOfChargesHeader() {
		return AssessmentOfChargesHeader;
	}
	public void setAssessmentOfChargesHeader(
			AssOfCargoChargesHdr assessmentOfChargesHeader) {
		AssessmentOfChargesHeader = assessmentOfChargesHeader;
	}
	public CargoServDet getCargoServiceDetails() {
		return CargoServiceDetails;
	}
	public void setCargoServiceDetails(CargoServDet cargoServiceDetails) {
		CargoServiceDetails = cargoServiceDetails;
	}
	
	
}
