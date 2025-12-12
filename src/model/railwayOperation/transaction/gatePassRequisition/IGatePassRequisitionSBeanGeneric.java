package model.railwayOperation.transaction.gatePassRequisition;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface IGatePassRequisitionSBeanGeneric extends IGenericSBean{
	Object filteredShow(Object obj);
	Object lookUpAgent(Object ob);
	Object lookUpDestination(Object ob);
	Object lookUpFromORCode(Object ob);
	Object lookUpToORCode(Object ob);
	Object lookUpRakeNumber(Object ob);
	Object deleteDetail(Object obj);
	Object getWagonNumberStatus(String rake_no,String agent_cd,String gate_pass_type);
	Object lookUpIaEaNumnber(Object ob);
	Object lookUpVesselNumber(Object ob);
	
}
