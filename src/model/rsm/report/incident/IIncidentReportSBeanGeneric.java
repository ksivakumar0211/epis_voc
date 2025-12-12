package model.rsm.report.incident;

import model.util.IGenericSBean;


public interface IIncidentReportSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
	public Object multiLookupEmailIds(Object obj);
	public Object getConsignment(String un_no,String vcn);
	
}
