package model.portOperation.master.packageCode;

import model.util.IGenericSBean;

public interface IPackageCodeSBeanGeneric  extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	Object delete(Object obj);
	Object filteredShow(Object obj);
	public Boolean duplicatePackageCode(Object ob);

}
