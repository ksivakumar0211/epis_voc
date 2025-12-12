package model.portOperation.transaction.portEndorsement;

import model.util.IGenericSBean;

public interface IPortEndorsementSBeanGeneric extends IGenericSBean{

	public Object lookUpIaEa(Object ob);
	public Object lookUpService(Object ob);
	public Object filteredShow(Object obj);
}
