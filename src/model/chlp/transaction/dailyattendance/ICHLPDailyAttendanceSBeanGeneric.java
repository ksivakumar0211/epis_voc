package model.chlp.transaction.dailyattendance;

import java.sql.SQLException;
import java.util.List;

import model.util.IGenericSBean;

public interface ICHLPDailyAttendanceSBeanGeneric extends IGenericSBean {
	
	public Object addST(List<CHLPDailyAttendanceSTEBean> objList, String zoneId, String userId);
	public Object processAttendanceData(Object obj, String zoneId, String userId) throws SQLException;
	public Object filteredShow(Object obj);
}
