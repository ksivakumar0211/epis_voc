package model.rsm.transaction.incidentEntry;

import model.util.IGenericSBean;


public interface IIncidentEntrySBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
	public Object getAllUnNumber();
	public Object getAllVCN(String un_no);
	public Object getConsignment(String un_no,String vcn);
	
	
	
	
}
