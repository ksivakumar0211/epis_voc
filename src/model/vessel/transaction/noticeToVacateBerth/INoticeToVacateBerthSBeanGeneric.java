package model.vessel.transaction.noticeToVacateBerth;

import model.util.IGenericSBean;

public interface INoticeToVacateBerthSBeanGeneric extends IGenericSBean {

	public Object populateVesselInfoLookup(Object obj);

	public Object showForAdd(Object obj);

	public Object filteredShow(Object obj);
}
