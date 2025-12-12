package model.portOperation.transaction.licenseRentDemandNoteGeneration;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.IGenericSBean;

public interface ILicenseRentDemandNoteGenerationSBeanGeneric extends IGenericSBean {

	public Object filteredShow(Object obj);
	public Object lookUpParty(Object obj);
	public Object getZone();
	public void setZone(Object obj);
	public Object getCounterPaymentEBean(Object[] objt);
	public Object returnEDIMsgForDemurrageEndorsement(Object ob);

}
