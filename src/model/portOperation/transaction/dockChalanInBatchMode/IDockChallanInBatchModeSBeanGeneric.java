package model.portOperation.transaction.dockChalanInBatchMode;

import model.util.IGenericSBean;

public interface IDockChallanInBatchModeSBeanGeneric  extends IGenericSBean  {
	
	public Object filteredShow(Object obj);
	public Object populateCargoAdmissionLookup(Object obj);
	public Object populatePartyLookup(Object obj);
	public Object populateGatePassLookup(Object obj);
	public Double GetAdmissionQuantity(Object obj);
	public Double GetTotalDCQTy(Object obj);

}
