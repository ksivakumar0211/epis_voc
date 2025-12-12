package model.portOperation.transaction.calinv;

public class CALINVPojo {

	private String RecordType;
	private String VCN;
	private String IMONumber;
	private String CallSign;
	private String VoyageNumber;
	private String VesselType;
	private String SACode;
	private String LineCode;
	private String DockORTOCode;
	private String Portcode;
	private String EDTA;
	private String EDTD;
	private String ServiceName;
	private String AllotmentDate;
	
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
	public String getPortcode() {
		return Portcode;
	}
	public void setPortcode(String portcode) {
		if(portcode==null)
			portcode="";
		Portcode = portcode;
	}
	public String getEDTA() {
		return EDTA;
	}
	public void setEDTA(String eDTA) {
		if(eDTA==null)
			eDTA="";
		EDTA = eDTA;
	}
	public String getEDTD() {
		return EDTD;
	}
	public void setEDTD(String eDTD) {
		if(eDTD==null)
			eDTD="";
		EDTD = eDTD;
	}
	public String getServiceName() {
		return ServiceName;
	}
	public void setServiceName(String serviceName) {
		if(serviceName==null)
			serviceName="";
		ServiceName = serviceName;
	}
	public String getAllotmentDate() {
		return AllotmentDate;
	}
	public void setAllotmentDate(String allotmentDate) {
		if(allotmentDate==null)
			allotmentDate="";
		AllotmentDate = allotmentDate;
	}
	
}
