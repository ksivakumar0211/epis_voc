package model.equipment.transaction.pvtEquipLicenseAssmt;

import model.util.IGenericSBean;

public interface IPvtEqLicenseAssessmentSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object populateAgentLookup();
	public Object populateEquipmentTypeLookup();
	public Object populatePvtEquipApplInformationLookup();
	public Object populateLocationLookup();
	public Object filteredShow(Object obj);
	public Object filteredShowForDaily(Object obj);
	public Object populateRateInformationLookup(String equipVehicleFlag,String equipTypeCd,String insideSecurityWall, String period);
	public double getServiceTax();
	public double getTds();
	public Object getAccountCheck(String agentCode,String agentCategory);
	public Object getCorospondingLicenseId(String licenseAssessmentId);
	public String checkPenalty(String applicationDate,String equipNo);
	
	public double getPenaltyAmount(Double amt,String cfs_dt);
}
