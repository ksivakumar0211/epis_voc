package model.chlp.master.yearlyroster;

import model.util.IGenericSBean;

public interface ICHLPYearlyShiftRosterSBeanGeneric extends IGenericSBean {
	
	public Object processYearlyShiftRoster(Object obj,Object rosterStartDate,Object user);

	public Object filteredShow(Object obj);

}
