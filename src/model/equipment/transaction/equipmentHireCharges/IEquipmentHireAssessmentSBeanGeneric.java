package model.equipment.transaction.equipmentHireCharges;

import model.util.IGenericSBean;

public interface IEquipmentHireAssessmentSBeanGeneric  extends IGenericSBean  {	
	public Object populateResourceIndentLookup();
	public Object populateAgentLookup();
	public Object populateEquipmentTypeLookup(String resIndId, String selectedEqType, String foreignCoastal);	
	public Object filteredShow(Object obj);
	public Object populateAssmAmount(String equip_type_cd,String tonnes_per_hoist,String total_tonnes,String no_of_hoist,String packages,
			String foreignCostal,String no_of_shift, String no_of_hours, String no_of_equip_req,String rate_cd);
	public Object getPenaltyPer(String resource_indent_id);
	public String getAccountCheck(String agentCode,String agentCategory);
	public Object getGenPenaltyRate(String AssessDate);
	
	public double getPenaltyAmount(Float penaltyAmt,String start_time_s);
}
