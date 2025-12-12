package model.vessel.transaction.vesselArrival;

import model.util.IGenericSBean;

public interface IVesselArrivalSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object ob);
	public Object lookUpVesselNumber(Object ob);
	public Object lookUpParty(Object ob);
	public Object filteredShow(Object ob);
	public Object readOnlyDtl(Object ob); // Endorsed vessel no should be readonly : Priyanka Added as per instruction of Suvashis da @ 19.04.2013 //
}
