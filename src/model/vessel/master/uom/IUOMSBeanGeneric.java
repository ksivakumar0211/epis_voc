package model.vessel.master.uom;

import model.util.IGenericSBean;

public interface IUOMSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);
	public Object populateUOMClassLookUp(Object obj);
	public Boolean checkDuplicatePK(Object obj,String pageName);
}
