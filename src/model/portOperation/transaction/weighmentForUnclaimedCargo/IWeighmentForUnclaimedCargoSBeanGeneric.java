package model.portOperation.transaction.weighmentForUnclaimedCargo;

import java.io.IOException;

import model.util.IGenericSBean;

public interface IWeighmentForUnclaimedCargoSBeanGeneric extends IGenericSBean{
	Object filteredShow(Object ob);

	Object lookUpApplicationNo(Object ob);

	Object lookUpPaymentMode(Object ob);

	Object lookUpBillToParty(Object ob);

	Object ediPCSGeneration(Object obj) throws IOException;
}
