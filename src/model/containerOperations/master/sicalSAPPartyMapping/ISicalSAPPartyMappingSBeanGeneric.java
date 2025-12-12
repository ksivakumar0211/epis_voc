package model.containerOperations.master.sicalSAPPartyMapping;

import model.util.IGenericSBean;

public interface ISicalSAPPartyMappingSBeanGeneric extends IGenericSBean{

	Object filteredShow(Object obj);

	Object lookUpParty(Object ob);

}
