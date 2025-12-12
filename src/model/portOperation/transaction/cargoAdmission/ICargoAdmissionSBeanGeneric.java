package model.portOperation.transaction.cargoAdmission;

import model.util.IGenericSBean;

public interface ICargoAdmissionSBeanGeneric extends IGenericSBean {
	
	public Object lookupEA(Object obj);

	public Object lookupPackage(Object obj);
	
	public Object lookupUom(Object obj);

	public Object lookupPosition(Object obj);
	
	public Object lookupSb(Object obj);
	
	public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);

}
