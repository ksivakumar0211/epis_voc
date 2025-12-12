package model.rsm.transaction.dgUnloaded;

import model.util.IGenericSBean;

public interface IDGUnloadedSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getByValues(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
}
