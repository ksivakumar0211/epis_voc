package model.portOperation.report.billReprint;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IBillReprintingOptionSBeanGeneric extends IGenericSBean{

	Object lookupChargesType(Object object);

	String billExist(String bill);

	Object lookupBillNo(Object obj,String agentCd,String extIntFlg);

	String lookUpAutoChargesType(String[] params);

	String lookupAutoBillNo(String[] params);
	

}
