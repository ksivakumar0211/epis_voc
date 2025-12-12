package model.containerOperations.master.linerPartyMapping;

import model.util.IGenericSBean;

public interface ILinerPartyMappingSBeanGeneric extends IGenericSBean{
	public Object filteredShow(Object obj);

	Object lookUpLine(Object ob);

	Object lookUpParty(Object ob);

	Boolean duplicateSicalLineCd(Object ob);

	
}
