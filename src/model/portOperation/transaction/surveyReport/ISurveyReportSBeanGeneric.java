package model.portOperation.transaction.surveyReport;

import model.util.IGenericSBean;

public interface ISurveyReportSBeanGeneric extends IGenericSBean {

	public Object populateVCNLookup(Object obj);

	public Object populateUOMLookup(Object obj);

	public Object showForAdd(Object obj);

	public Object filteredShow(Object obj);
	
	public Object populateLocationLookup(Object obj);
	
	public Object populateShiftLookup(Object obj);

	public Object populateIAEALookup(Object obj);
}
