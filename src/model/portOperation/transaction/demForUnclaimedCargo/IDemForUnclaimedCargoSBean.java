package model.portOperation.transaction.demForUnclaimedCargo;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface IDemForUnclaimedCargoSBean extends IGenericSBean{

	Object lookUpApplicationNo(Object ob);

	Object lookUpBillToParty(Object ob);

	Object lookUpLocationType(Object ob);

	Object filteredShow(Object ob);

	Object lookUpPaymentMode(Object ob);

	Object deleteAssessmentDetail(Object ob);

	Object lookUpCargoContainerType(Object ob);
	
	public String getBillNo();


	

}
