package model.chlp.transaction.advanceLevyCharge;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IAdvanceLevyChargeSBeanGeneric extends IGenericSBean {

	public Object populateStevedoreAgentLookup(Object obj);
	
	public Object populateStevedoreAgent(String agentCd);

	public Object populateVCNLookup(Object obj);

	public ArrayList runProcess(Object obj);

	public Object filteredShow(Object obj);

	public Object showForAdd(Object obj);

	public Object populateModeOfOperationLookup(Object obj);

	public Object populateOpAreaCodeLookup(Object obj);

	public Object getLevySOR(Object obj);

	public Object populateNatureOfCargoLookup(Object obj);

	public Object chkNatureOfCargoAvailableStatus(Object obj);
	
	public Object returnSameTransactionStatus(Object obj);
}
