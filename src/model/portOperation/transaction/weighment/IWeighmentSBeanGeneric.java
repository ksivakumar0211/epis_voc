package model.portOperation.transaction.weighment;

import model.util.IGenericSBean;

public interface IWeighmentSBeanGeneric extends IGenericSBean {
	
	public Object lookupDockChlan(Object obj);

	public Object lookupPermitNo(Object obj);
	
	public Object lookupGatePassNo(Object obj);

	public Object lookupAssessment(Object obj);
	
	public Object lookupDeliveryOrder(Object obj);
	
	public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);

	public Object lookupIaEA(Object obj);

	String vehicleNoCheck(Object obj);

	public Object vehicleNo(String vehcl);

	public Object emptyWeight(String vehcl);

}
