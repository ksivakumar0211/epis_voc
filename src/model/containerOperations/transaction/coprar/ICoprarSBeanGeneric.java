package model.containerOperations.transaction.coprar;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface ICoprarSBeanGeneric extends IGenericSBean{
	
	public Object upload(Object ob);
	public ArrayList populateVcnDetails(Object ob);
	public Object filteredShow(String[] columnsName, String[] columnsValue);

}
