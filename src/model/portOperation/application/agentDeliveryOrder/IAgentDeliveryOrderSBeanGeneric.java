package model.portOperation.application.agentDeliveryOrder;


import model.util.IGenericSBean;

public interface IAgentDeliveryOrderSBeanGeneric extends IGenericSBean 
{
	public Object populatePackageCodeLookup(Object obj);
	public Object populateContainerISOCodeLookup(Object obj);
	public Boolean checkBLNoAdd(Object obj);
	public Boolean checkBLNoEdit(Object obj);
	public Object populateVIAVCNLookup(Object obj);
	public Object populatePortLoadingLookup(Object obj);
	public Object populatePortDischargeLookup(Object obj);
	public Object populateCHACodeLookup(Object obj);
	public Object populateIECodeLookup(Object obj);
	public Object filteredShow(Object obj);
	public Object upload(Object ob);
}
