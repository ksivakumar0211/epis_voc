package model.equipment.application.equipmentRequisition;

import model.util.IGenericSBean;

public interface IResourceRequisitionSBeanGeneric extends IGenericSBean  {
	
	public Object populateVCNLookup();
	public Object populateAgentLookup();
	public Object populateEquipmentTypeLookup();
	public Object populateEquipmentSubTypeLookup(String eqTypeCd);
	public Object showEquipmentApproval();
	public Object showEquipmentApplicationCancellation();
	public Object showEquipmentApplicationCancellationApproval();
	public Object filteredShow(Object obj);
	public Object filteredShowEquipmentApplicationCancellation(Object obj);
	public Object filteredShowEquipmentApplicationCancellationApproval(Object obj);
	public Object filteredShowEquipmentApproval(Object obj);
	public Object populateAgentDetailLookup(String agentCategory);
	public Object populateAgentCategoryLookup();
	
	public String isLicenseOrBGDateAvailable(String party_cd,String agentCategory);


}
