package model.equipment.application.privateEquipmentApplication;

import model.util.IGenericSBean;

public interface IPvtEqOperationApplicationSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object populateAgentLookup();
	public Object populateEquipmentTypeLookup();
	public Object filteredShow(Object obj);
	public Object filteredShowAplApproval(Object obj);
	
	public String isLicenseOrBGDateAvailable(String party_cd,String agentCategory);


}
