package model.portOperation.master.cargo;

import model.util.IGenericSBean;

public interface ICargoSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);

	Object populateCargoTypeLookup(Object obj);

	Object lookUpGroupDesc(Object obj);

	Object lookUpSubGroupDesc(Object obj);

	Object lookUpUOMCargo(Object obj);

	
}
