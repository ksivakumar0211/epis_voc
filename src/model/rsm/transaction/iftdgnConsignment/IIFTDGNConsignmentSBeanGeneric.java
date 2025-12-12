package model.rsm.transaction.iftdgnConsignment;

import model.util.IGenericSBean;


public interface IIFTDGNConsignmentSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
}
