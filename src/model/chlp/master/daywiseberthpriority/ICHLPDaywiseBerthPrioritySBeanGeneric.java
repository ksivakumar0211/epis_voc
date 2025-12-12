package model.chlp.master.daywiseberthpriority;

import model.util.IGenericSBean;

public interface ICHLPDaywiseBerthPrioritySBeanGeneric extends IGenericSBean {
	public Object showForAdd(Object obj);
	public Object populatePositionLookup();
	public Object getPositionName(String obj);

}
