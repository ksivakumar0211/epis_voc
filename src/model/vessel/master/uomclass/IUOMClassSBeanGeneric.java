package model.vessel.master.uomclass;

import model.util.IGenericSBean;

public interface IUOMClassSBeanGeneric extends IGenericSBean {

	public Boolean checkDuplicateUOMPK(Object obj,String pageName);
	public Boolean checkDuplicateUOMClassPK(Object obj,String pageName);
}
