package model.chlp.transaction.showcausenpunish;

import java.util.ArrayList;

import model.chlp.transaction.nextdaypriority.CHLPLongAbsentEBean;
import model.util.IGenericSBean;

public interface ICHLPShowcauseNPunishSBeanGeneric extends IGenericSBean {
	
	public ArrayList<CHLPShowcauseNPunishEBean> getShowCauseDetails(String obj);
	public ArrayList<CHLPLongAbsentEBean> getLongAbsentDetails(String obj);
	public Object getByPKForLongAbsent(Object obj);
	public Object updateActionTaken(Object obj);
	public Object filteredShow(Object obj);
}
