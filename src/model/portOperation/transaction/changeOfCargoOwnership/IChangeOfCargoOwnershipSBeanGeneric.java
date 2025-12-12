package model.portOperation.transaction.changeOfCargoOwnership;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface IChangeOfCargoOwnershipSBeanGeneric extends IGenericSBean{

	Object filteredShow(Object obj);

	Object lookUpIAEA(Object obj);

	Object lookUpFromAgent(Object obj);

	Object lookUpToAgent(Object obj);

	Object showForAdd(Object obj);

}
