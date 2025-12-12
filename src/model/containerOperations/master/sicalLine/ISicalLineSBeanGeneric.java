package model.containerOperations.master.sicalLine;

import model.util.IGenericSBean;

public interface ISicalLineSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);

	Object lookupAgent(Object obj);
	
	Boolean duplicateSicalLineCd(Object ob);
}
