package model.tools.changePassword;

import model.util.IGenericSBean;

public interface IChangePasswordSBeanGeneric extends IGenericSBean {

	public Object checkEmailIdExists(Object obj);

	public Object generateEncryptedPassword(Object obj);
}
