package model.cargoOperation.master.gatePassLicenceRate;

import model.util.IGenericSBean;

public interface IGatePassLicenceRateSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean checkForDuplicatePK(Object obj);
}
