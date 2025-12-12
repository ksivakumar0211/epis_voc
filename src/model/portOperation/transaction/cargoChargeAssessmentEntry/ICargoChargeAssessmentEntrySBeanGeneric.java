package model.portOperation.transaction.cargoChargeAssessmentEntry;

import model.util.IGenericSBean;

public interface ICargoChargeAssessmentEntrySBeanGeneric extends IGenericSBean{

	public Object getByPK(Object obj);

	public Object show(Object obj);

	public Object lookUpParty(Object ob);

	public Object lookUpCargo(Object ob);

	public Object lookUpService(Object ob);

	Object populateZoneLookup(Object obj);

	Object lookupWareHouseType(Object ob);

}
