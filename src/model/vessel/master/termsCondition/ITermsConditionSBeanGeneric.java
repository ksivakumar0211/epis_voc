package model.vessel.master.termsCondition;

import model.util.IGenericSBean;

public interface ITermsConditionSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);
	public Object lookUpServiceType(Object obj);
	public Object lookUpVesselType(Object obj);
}
