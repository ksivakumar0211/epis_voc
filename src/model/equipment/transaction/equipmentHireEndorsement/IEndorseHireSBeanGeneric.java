package model.equipment.transaction.equipmentHireEndorsement;

import java.util.Date;

import model.util.IGenericSBean;

public interface IEndorseHireSBeanGeneric extends IGenericSBean{
	
	public Object populateAssmAmount(String equip_type_cd,String tonnes_per_hoist,String total_tonnes,String no_of_hoist,String packages,
			String foreignCostal,String no_of_shift, String no_of_hours, String no_of_equip_req);
	public Object populateAgentLookup();	
	public Object populateEqHireAssmIdLookup(String agent_cd, String agent_catg, String vessel_no);
	public Object filteredShow(Object obj);
	public Object getStampChargesAmount(String key, String transactionDate);

}
