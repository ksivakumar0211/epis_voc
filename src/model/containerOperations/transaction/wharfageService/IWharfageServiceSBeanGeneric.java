package model.containerOperations.transaction.wharfageService;

import model.util.IGenericSBean;


public interface IWharfageServiceSBeanGeneric extends IGenericSBean{
	//public Object showForAdd(Object obj);
	//public Boolean duplicatePK(Object obj);
	//public Object getAllEms();
	//public Object filteredShow(String[] columnsName, String[] columnsValue);
	public Object filteredShow(Object obj);
 	public Object getHeaderByPK(Object obj);
 	public Object getDetailByPK(Object obj);
}
