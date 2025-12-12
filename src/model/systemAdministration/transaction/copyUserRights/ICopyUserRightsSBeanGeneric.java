package model.systemAdministration.transaction.copyUserRights;

import model.util.IGenericSBean;

public interface ICopyUserRightsSBeanGeneric extends IGenericSBean {

	public Object populateUserLookup(Object obj);

	public Object copyUserRights(Object obj);
}
