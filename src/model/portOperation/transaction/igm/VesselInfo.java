package model.portOperation.transaction.igm;

import java.io.Serializable;
import java.util.Vector;

import model.portOperation.application.shutOutCargo.ShutcontPojo;

public class VesselInfo implements Serializable{
	public VesselInfo() {
    }
	
	private String MessageType;
	private String CustomsHouseCode;
	private String IGM_NO;
	private String IGM_DT;
	private String IMOCodeofVessel;
	private String VesselCode;
	private String VoyageNo;
	private String ShippingLineCode;
	private String ShipingAgentCode;
	private String MasterName;
	private String PortofArrival;
	private String LastPortCalled;
	private String Vesseltype;
	private String TotalNoofLines;
	private String BriefCargoDescription;
	private String ExpectedDateandtimeofArrival;
	private String Lighthousedues;
	private String SameBottomCargo;
	private String ShipStoresDeclaration;
	private String CrewListDeclaration;
	private String PassengerList;
	private String CrewEffectDeclaration;
	private String MaritimeDeclaration;
	private String TerminalOperatorCode;
	private String EntryinwardDateandTime;
	
	private Vector cargo;

	public String getMessageType() {
		return MessageType;
	}

	public void setMessageType(String messageType) {
		MessageType = messageType;
	}

	public String getCustomsHouseCode() {
		return CustomsHouseCode;
	}

	public void setCustomsHouseCode(String customsHouseCode) {
		CustomsHouseCode = customsHouseCode;
	}

	public String getIGM_NO() {
		return IGM_NO;
	}

	public void setIGM_NO(String iGM_NO) {
		IGM_NO = iGM_NO;
	}

	public String getIGM_DT() {
		return IGM_DT;
	}

	public void setIGM_DT(String iGM_DT) {
		IGM_DT = iGM_DT;
	}

	public String getIMOCodeofVessel() {
		return IMOCodeofVessel;
	}

	public void setIMOCodeofVessel(String iMOCodeofVessel) {
		IMOCodeofVessel = iMOCodeofVessel;
	}

	public String getVesselCode() {
		return VesselCode;
	}

	public void setVesselCode(String vesselCode) {
		VesselCode = vesselCode;
	}

	public String getVoyageNo() {
		return VoyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		VoyageNo = voyageNo;
	}

	public String getShippingLineCode() {
		return ShippingLineCode;
	}

	public void setShippingLineCode(String shippingLineCode) {
		ShippingLineCode = shippingLineCode;
	}

	public String getShipingAgentCode() {
		return ShipingAgentCode;
	}

	public void setShipingAgentCode(String shipingAgentCode) {
		ShipingAgentCode = shipingAgentCode;
	}

	public String getMasterName() {
		return MasterName;
	}

	public void setMasterName(String masterName) {
		MasterName = masterName;
	}

	public String getPortofArrival() {
		return PortofArrival;
	}

	public void setPortofArrival(String portofArrival) {
		PortofArrival = portofArrival;
	}

	public String getLastPortCalled() {
		return LastPortCalled;
	}

	public void setLastPortCalled(String lastPortCalled) {
		LastPortCalled = lastPortCalled;
	}

	public String getVesseltype() {
		return Vesseltype;
	}

	public void setVesseltype(String vesseltype) {
		Vesseltype = vesseltype;
	}

	public String getTotalNoofLines() {
		return TotalNoofLines;
	}

	public void setTotalNoofLines(String totalNoofLines) {
		TotalNoofLines = totalNoofLines;
	}

	public String getBriefCargoDescription() {
		return BriefCargoDescription;
	}

	public void setBriefCargoDescription(String briefCargoDescription) {
		BriefCargoDescription = briefCargoDescription;
	}

	public String getExpectedDateandtimeofArrival() {
		return ExpectedDateandtimeofArrival;
	}

	public void setExpectedDateandtimeofArrival(String expectedDateandtimeofArrival) {
		ExpectedDateandtimeofArrival = expectedDateandtimeofArrival;
	}

	public String getLighthousedues() {
		return Lighthousedues;
	}

	public void setLighthousedues(String lighthousedues) {
		Lighthousedues = lighthousedues;
	}

	public String getSameBottomCargo() {
		return SameBottomCargo;
	}

	public void setSameBottomCargo(String sameBottomCargo) {
		SameBottomCargo = sameBottomCargo;
	}

	public String getShipStoresDeclaration() {
		return ShipStoresDeclaration;
	}

	public void setShipStoresDeclaration(String shipStoresDeclaration) {
		ShipStoresDeclaration = shipStoresDeclaration;
	}

	public String getCrewListDeclaration() {
		return CrewListDeclaration;
	}

	public void setCrewListDeclaration(String crewListDeclaration) {
		CrewListDeclaration = crewListDeclaration;
	}

	public String getPassengerList() {
		return PassengerList;
	}

	public void setPassengerList(String passengerList) {
		PassengerList = passengerList;
	}

	public String getCrewEffectDeclaration() {
		return CrewEffectDeclaration;
	}

	public void setCrewEffectDeclaration(String crewEffectDeclaration) {
		CrewEffectDeclaration = crewEffectDeclaration;
	}

	public String getMaritimeDeclaration() {
		return MaritimeDeclaration;
	}

	public void setMaritimeDeclaration(String maritimeDeclaration) {
		MaritimeDeclaration = maritimeDeclaration;
	}

	public String getTerminalOperatorCode() {
		return TerminalOperatorCode;
	}

	public void setTerminalOperatorCode(String terminalOperatorCode) {
		TerminalOperatorCode = terminalOperatorCode;
	}

	public String getEntryinwardDateandTime() {
		return EntryinwardDateandTime;
	}

	public void setEntryinwardDateandTime(String entryinwardDateandTime) {
		EntryinwardDateandTime = entryinwardDateandTime;
	}

	//For Vector
	public CargoPojo[] getCargo() {
		CargoPojo[] retThingies = new CargoPojo[cargo.size()];
        if (cargo.size() > 0) cargo.copyInto(retThingies);
        return retThingies;
	}

	public void setCargo(CargoPojo[] newThingies) {
		  cargo = new Vector(newThingies.length);
          for (int i=0; i < newThingies.length; i++)
          {
        	  cargo.addElement(newThingies[i]);
          }
	}
	
	public CargoPojo getCargo(int i)
    {
        return (CargoPojo) cargo.elementAt(i);
    }

    public void setCargo(int index, CargoPojo value)
    {
    	cargo.setElementAt(value,index);
    }
	//For Vector
}
