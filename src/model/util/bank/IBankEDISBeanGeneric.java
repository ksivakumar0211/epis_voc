package model.util.bank;

import model.util.IGenericSBean;

public interface IBankEDISBeanGeneric extends IGenericSBean{
	
	void updateEDI(String edi, String fileName);
	String[] processCall(String process);

}
