package model.cargoOperation.master.consigneeExporterMaster;

import model.util.IGenericSBean;

public interface IConsigneeExporterMasterSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean checkForDuplicatePK(Object obj);
}
