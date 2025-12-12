package model.rsm.transaction.dgShiftedToDestination;

import model.util.IGenericSBean;

public interface IDGShiftedToDestinationSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getByValues(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
}
