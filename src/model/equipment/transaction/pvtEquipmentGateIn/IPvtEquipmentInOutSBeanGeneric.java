package model.equipment.transaction.pvtEquipmentGateIn;

import java.util.Date;

import model.util.IGenericSBean;

public interface IPvtEquipmentInOutSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	public Object populateAgentLookup();
	public Object populateEquipmentTypeLookup();	
	public Object filteredShow(Object obj);
	public Object filteredShowLicenseExpiry(Object obj);
	public Object populatePvtEquipLicenseGentInfoLookup();
	public Object populatePvtEquipLicenseGentInfoBackDatedLookup(String inDate);
	
	public Object populateLocationLookup();
	public Object getByID(String Id);
	public long getNoOfPeriod(String applId);
	
	String populatePvtEquipLicenseGentInfoLookupAuto(String[] params);
	String populatePvtEquipLicenseGentInfoBackdatedAuto(String[] params);

	String populateLocationLookupAuto(String[] params);
	String populateEqTypeLookupAuto(String[] params);

}
