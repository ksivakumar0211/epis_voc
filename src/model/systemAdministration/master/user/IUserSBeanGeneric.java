package model.systemAdministration.master.user;

import model.util.IGenericSBean;

public interface IUserSBeanGeneric extends IGenericSBean {

	public Object getByLoginID(Object obj);

	public Object getAccessPKs(Object obj);

	public Object populateZonesLookup(Object obj);

//	public Object populateEmployeeLookup(Object obj);

	public Object checkLoginIdExists(Object obj);

	public Object checkEmailIdExists(Object obj);

	public Object generateEncryptedPassword(Object obj);

	public Object populateUserNameLookup(Object obj);

	public Object chkLoginIdExistsForOtherUsrs(Object obj);
}
