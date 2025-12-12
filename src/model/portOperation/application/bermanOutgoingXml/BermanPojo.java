package model.portOperation.application.bermanOutgoingXml;

import java.util.ArrayList;

import com.thoughtworks.xstream.annotations.XStreamImplicit;

public class BermanPojo {
	
	private String RecordType;
	private String VCN;
	private String IMONumber;
	private String CallSign;
	private String VoyageNumber;
	private String VesselType;
	private String SACode;
	private String LineCode;
	private String DockORTOCode;
	/*private String Portcode;
	private String EDTA;
	private String EDTD;
	private String ServiceName;
	private String AllotmentDate;*/
	//private String BerthCodes;
	@XStreamImplicit(itemFieldName = "Berth")
	private ArrayList BerthCodes;
	
	private String Side;
	private String AllotmentDateTime;
	private String ReasonforChangeofBerth;
	private String TentativeorFinal;
	
	
	public String getRecordType() {
		return RecordType;
	}
	public void setRecordType(String recordType) {
		if(recordType==null)
			recordType="";
		RecordType = recordType;
	}
	public String getVCN() {
		return VCN;
	}
	public void setVCN(String vCN) {
		if(vCN==null)
			vCN="";
		VCN = vCN;
	}
	public String getIMONumber() {
		return IMONumber;
	}
	public void setIMONumber(String iMONumber) {
		if(iMONumber==null)
			iMONumber="";
		IMONumber = iMONumber;
	}
	public String getCallSign() {
		return CallSign;
	}
	public void setCallSign(String callSign) {
		if(callSign==null)
			callSign="";
		CallSign = callSign;
	}
	public String getVoyageNumber() {
		return VoyageNumber;
	}
	public void setVoyageNumber(String voyageNumber) {
		if(voyageNumber==null)
			voyageNumber="";
		VoyageNumber = voyageNumber;
	}
	public String getVesselType() {
		return VesselType;
	}
	public void setVesselType(String vesselType) {
		if(vesselType==null)
			vesselType="";
		VesselType = vesselType;
	}
	public String getSACode() {
		return SACode;
	}
	public void setSACode(String sACode) {
		if(sACode==null)
			sACode="";
		SACode = sACode;
	}
	public String getLineCode() {
		return LineCode;
	}
	public void setLineCode(String lineCode) {
		if(lineCode==null)
			lineCode="";
		LineCode = lineCode;
	}
	public String getDockORTOCode() {
		return DockORTOCode;
	}
	public void setDockORTOCode(String dockORTOCode) {
		if(dockORTOCode==null)
			dockORTOCode="";
		DockORTOCode = dockORTOCode;
	}
	public ArrayList getBerthCodes() {
		return BerthCodes;
	}
	public void setBerthCodes(ArrayList berthCodes) {
		//if(berthCodes==null) berthCodes="";
		BerthCodes = berthCodes;
	}
	public String getSide() {
		return Side;
	}
	public void setSide(String side) {
		if(side==null)
			side="";
		Side = side;
	}
	public String getAllotmentDateTime() {
		return AllotmentDateTime;
	}
	public void setAllotmentDateTime(String allotmentDateTime) {
		if(allotmentDateTime==null)
			allotmentDateTime="";
		AllotmentDateTime = allotmentDateTime;
	}
	public String getReasonforChangeofBerth() {
		return ReasonforChangeofBerth;
	}
	public void setReasonforChangeofBerth(String reasonforChangeofBerth) {
		ReasonforChangeofBerth = reasonforChangeofBerth;
	}
	public String getTentativeorFinal() {
		return TentativeorFinal;
	}
	public void setTentativeorFinal(String tentativeorFinal) {
		TentativeorFinal = tentativeorFinal;
	}
	
	
}
