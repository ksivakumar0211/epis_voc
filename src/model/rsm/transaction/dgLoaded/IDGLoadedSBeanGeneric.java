package model.rsm.transaction.dgLoaded;

import model.util.IGenericSBean;

public interface IDGLoadedSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getByValues(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
}
