package model.portOperation.master.generalMaster;

import model.util.IGenericSBean;

public interface IGeneralMasterSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);
	public Boolean checkUnique(GeneralMasterHdrEBean bean,String pageName);
}
