package model.portOperation.transaction.salvationReport;

import model.util.IGenericSBean;

public interface ISalvationReportSBeanGeneric extends IGenericSBean {

	//public Object populateVCNLookup(Object obj);

	public Object populateSalvageUOMLookup(Object obj);

	public Object showForAdd(Object obj);

	public Object filteredShow(Object obj);
	
	/*  LOV METHOD HAS BEEN CHANGED DUE TO REWORK ON 21.08.2012. -PROSENJIT [As instructed by Shubhabrata da] */
	Object populateIaEaLookup(Object obj);
}
