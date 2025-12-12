package model.cargoOperation.transaction.transDemandNtGen;

import model.util.IGenericSBean;

public interface ITransDemandNtGenSBeanGeneric extends IGenericSBean{

	public Object filteredShow(Object obj);
	public Object lookUpParty(Object obj);
	public Object getZone();
	public void setZone(Object obj);
	public Object getCounterPaymentEBean(Object[] objt);
	public Object returnEDIMsgForDemurrageEndorsement(Object ob);
	public Object confirm(Object obj);
	public String lookUpAutoParty(String[] params);

}
