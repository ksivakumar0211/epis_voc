package model.chlp.master.employee;

import model.util.IGenericSBean;

public interface ICHLPEmployeeSBeanGeneric extends IGenericSBean {	
	public Object showForAdd(Object obj);
	public Object getDepartmentDetail();
	public Object getDesignationDetail();
	public Object filteredShow(Object obj);
}
