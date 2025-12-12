package model.portOperation.application.allotmentOfRotationNumber;

import java.io.Serializable;

import model.portOperation.application.shutOutCargo.BackToTown;

public class CHSAE02Payload implements Serializable
{
	public CHSAE02Payload() {
    }

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private DocHdr DocumentHeader;
	
	private	RotationNumberAllotDtl RotationNumberAllotmentDetails;

	public DocHdr getDocumentHeader() {
		if(DocumentHeader==null)DocumentHeader=new DocHdr();
		return DocumentHeader;
	}

	public void setDocumentHeader(DocHdr documentHeader) {
		DocumentHeader = documentHeader;
	}

	public RotationNumberAllotDtl getRotationNumberAllotmentDetails() {
		if(RotationNumberAllotmentDetails==null)RotationNumberAllotmentDetails=new RotationNumberAllotDtl();
		return RotationNumberAllotmentDetails;
	}

	public void setRotationNumberAllotmentDetails(
			RotationNumberAllotDtl rotationNumberAllotmentDetails) {
		RotationNumberAllotmentDetails = rotationNumberAllotmentDetails;
	}
	
	
}
