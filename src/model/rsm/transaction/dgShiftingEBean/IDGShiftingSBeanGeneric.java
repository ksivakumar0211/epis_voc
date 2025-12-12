package model.rsm.transaction.dgShiftingEBean;

import model.util.IGenericSBean;


public interface IDGShiftingSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
}
