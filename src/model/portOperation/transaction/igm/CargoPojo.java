package model.portOperation.transaction.igm;

import java.io.Serializable;
import java.util.Vector;

public class CargoPojo implements Serializable{
	public CargoPojo() {
    }
	
	private String MessageType;
	private String CustomsHouseCode;
	private String IMOCodeofVessel;
	private String VesselCode;
	private String VoyageNo;
	private String IGMNo;
	private String IGMDate;
	private String LineNo;
	private String SublineNo;
	private String BLNo;
	private String BLDate;
	private String PortofLoading;
	private String PortofDestination;
	private String ImportersName;
	
	private Vector Address1;
	
	private String NameofanyotherNotifiedParty;
	
	private Vector Address2;
	
	private String NatureofCargo;
	private String ItemType;
	private String CargoMovement;
	private String NumberofPackages;
	private String TypeofPackages;
	private String Grossweight;
	private String UnitofWeight;
	private String MarksofNumbers;
	private String GoodsDescription;
	private String UNOCode;
	private String IMOCodde;
	
	private Vector container;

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

	public String getIGMNo() {
		return IGMNo;
	}

	public void setIGMNo(String iGMNo) {
		IGMNo = iGMNo;
	}

	public String getIGMDate() {
		return IGMDate;
	}

	public void setIGMDate(String iGMDate) {
		IGMDate = iGMDate;
	}

	public String getLineNo() {
		return LineNo;
	}

	public void setLineNo(String lineNo) {
		LineNo = lineNo;
	}

	public String getSublineNo() {
		return SublineNo;
	}

	public void setSublineNo(String sublineNo) {
		SublineNo = sublineNo;
	}

	public String getBLNo() {
		return BLNo;
	}

	public void setBLNo(String bLNo) {
		BLNo = bLNo;
	}

	public String getBLDate() {
		return BLDate;
	}

	public void setBLDate(String bLDate) {
		BLDate = bLDate;
	}

	public String getPortofLoading() {
		return PortofLoading;
	}

	public void setPortofLoading(String portofLoading) {
		PortofLoading = portofLoading;
	}

	public String getPortofDestination() {
		return PortofDestination;
	}

	public void setPortofDestination(String portofDestination) {
		PortofDestination = portofDestination;
	}

	public String getImportersName() {
		return ImportersName;
	}

	public void setImportersName(String importersName) {
		ImportersName = importersName;
	}

	public String getNameofanyotherNotifiedParty() {
		return NameofanyotherNotifiedParty;
	}

	public void setNameofanyotherNotifiedParty(String nameofanyotherNotifiedParty) {
		NameofanyotherNotifiedParty = nameofanyotherNotifiedParty;
	}

	public String getNatureofCargo() {
		return NatureofCargo;
	}

	public void setNatureofCargo(String natureofCargo) {
		NatureofCargo = natureofCargo;
	}

	public String getItemType() {
		return ItemType;
	}

	public void setItemType(String itemType) {
		ItemType = itemType;
	}

	public String getCargoMovement() {
		return CargoMovement;
	}

	public void setCargoMovement(String cargoMovement) {
		CargoMovement = cargoMovement;
	}

	public String getNumberofPackages() {
		return NumberofPackages;
	}

	public void setNumberofPackages(String numberofPackages) {
		NumberofPackages = numberofPackages;
	}

	public String getTypeofPackages() {
		return TypeofPackages;
	}

	public void setTypeofPackages(String typeofPackages) {
		TypeofPackages = typeofPackages;
	}

	public String getGrossweight() {
		return Grossweight;
	}

	public void setGrossweight(String grossweight) {
		Grossweight = grossweight;
	}

	public String getUnitofWeight() {
		return UnitofWeight;
	}

	public void setUnitofWeight(String unitofWeight) {
		UnitofWeight = unitofWeight;
	}

	public String getMarksofNumbers() {
		return MarksofNumbers;
	}

	public void setMarksofNumbers(String marksofNumbers) {
		MarksofNumbers = marksofNumbers;
	}

	public String getGoodsDescription() {
		return GoodsDescription;
	}

	public void setGoodsDescription(String goodsDescription) {
		GoodsDescription = goodsDescription;
	}

	public String getUNOCode() {
		return UNOCode;
	}

	public void setUNOCode(String uNOCode) {
		UNOCode = uNOCode;
	}

	public String getIMOCodde() {
		return IMOCodde;
	}

	public void setIMOCodde(String iMOCodde) {
		IMOCodde = iMOCodde;
	}

	
	//For Container Vector (starts)
	public ContainerPojo[] getContainer() {
		if(container==null)return null;			//this code added to handle 'null' by Prosenjit as instructed by Kaushik da.
		ContainerPojo[] retThingies = new ContainerPojo[container.size()];
        if (container.size() > 0){
        	container.copyInto(retThingies);
        	return retThingies;
        }else 
        	return null;
	}

	public void setContainer(ContainerPojo[] newThingies) {
		container = new Vector(newThingies.length);
          for (int i=0; i < newThingies.length; i++)
          {
        	  container.addElement(newThingies[i]);
          }
	}
	
	public ContainerPojo getContainer(int i)
    {
        return (ContainerPojo) container.elementAt(i);
    }

    public void setContainer(int index, ContainerPojo value)
    {
    	container.setElementAt(value,index);
    }
	//For Container Vector (ends)
    
  //For Address1 Vector (starts)
  	public AddressPojo[] getAddress1() {
  		AddressPojo[] retThingies = new AddressPojo[Address1.size()];
          if (Address1.size() > 0) Address1.copyInto(retThingies);
          return retThingies;
  	}

  	public void setAddress1(AddressPojo[] newThingies) {
  		Address1 = new Vector(newThingies.length);
            for (int i=0; i < newThingies.length; i++)
            {
            	Address1.addElement(newThingies[i]);
            }
  	}
  	
  	public AddressPojo getAddress1(int i)
      {
          return (AddressPojo) Address1.elementAt(i);
      }

      public void setAddress1(int index, AddressPojo value)
      {
    	  Address1.setElementAt(value,index);
      }
  	//For Address1 Vector (ends)
      
    //For Address2 Vector (starts)
    	public AddressPojo[] getAddress2() {
    		AddressPojo[] retThingies = new AddressPojo[Address2.size()];
            if (Address2.size() > 0) Address2.copyInto(retThingies);
            return retThingies;
    	}

    	public void setAddress2(AddressPojo[] newThingies) {
    		Address2 = new Vector(newThingies.length);
              for (int i=0; i < newThingies.length; i++)
              {
            	  Address2.addElement(newThingies[i]);
              }
    	}
    	
    	public AddressPojo getAddress2(int i)
        {
            return (AddressPojo) Address2.elementAt(i);
        }

        public void setAddress2(int index, AddressPojo value)
        {
        	Address2.setElementAt(value,index);
        }
    	//For Address2 Vector (ends)
	
	
}
