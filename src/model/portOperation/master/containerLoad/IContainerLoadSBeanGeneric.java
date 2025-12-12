package model.portOperation.master.containerLoad;

import model.util.IGenericSBean;

public interface IContainerLoadSBeanGeneric extends IGenericSBean  {
	
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object filteredShow(Object obj);
}
