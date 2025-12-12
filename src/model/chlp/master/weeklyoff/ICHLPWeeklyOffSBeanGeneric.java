package model.chlp.master.weeklyoff;

import model.util.IGenericSBean;

public interface ICHLPWeeklyOffSBeanGeneric extends IGenericSBean {
	public Object showForAdd(Object obj);
	public Object getEmployeeNumber();
	public Object getDesignationDetail();
	public Object filteredShow(Object obj);

}
