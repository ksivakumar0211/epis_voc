package model.chlp.transaction.nextdaypriority;

import java.sql.SQLException;

import model.util.IGenericSBean;

public interface ICHLPNextDayPrioritySBeanGeneric extends IGenericSBean {

	public Object populateShiftLookup();
	public Object populateDepartmentLookup();
	//public Object populateDesignationLookup();
	public Object processNextDayPriorityRoster(Object obj);
	public Object filteredShow(Object obj);
}
