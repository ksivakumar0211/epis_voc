package model.railwayOperation.transaction.requestForRailAssessmentCharges;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IRailAssessmentSBeanGeneric extends IGenericSBean{

	Object filteredShow(Object obj);

	Object lookUpAgent();

	

	Object lookUpVessel(String zone_id);

	Object lookUpCargo();


	Object populateTotalValue(String private_flag, String loco_flag,
			String cargo_cont_flag, String cargo_cd, String cargo_qty,
			String no_loaded_20, String no_loaded_above_20, String no_empty_20,
			String no_empty_above_20, String agent_cd,String service_date_s,String cfs_date_s);

	Object lookUpIndNo(Object obj);
	
    String lookUPVessel(String[] params);
    public String lookUPAgent(String[] params);
    String lookUPCargo(String[] params);
	
	

	

}
