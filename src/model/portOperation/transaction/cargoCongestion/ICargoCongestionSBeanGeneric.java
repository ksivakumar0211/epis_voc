package model.portOperation.transaction.cargoCongestion;

import model.util.IGenericSBean;

public interface ICargoCongestionSBeanGeneric extends IGenericSBean
{
	public Object filteredShow(Object obj);
	public Object populateIaEaNoLookup(Object obj);
}
