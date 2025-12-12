package model.vessel.transaction.vesselSailOut;

import model.util.IGenericSBean;

public interface IVesselSailOutSBeanGeneric extends IGenericSBean {

	public Object showForVesselSailOut(Object obj);
	public Object lookUpVesselNumber(Object ob);
	public Object getAgentname(Object obj);
	public Object getVesselname(Object obj);
	public String lookUpAutoVslNo(String[] params);
	public Object getClearancedt(Object obj);
	public Object filteredShow(Object obj);
	public Object readOnlyDtl(Object ob); // Endorsed vessel no should be readonly : Priyanka Added as per instruction of Suvashis da @ 19.04.2013 //
	public Object isValidClearanceCertificate(Object ob);
}
