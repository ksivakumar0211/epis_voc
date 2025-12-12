package model.rsm.master.emergencyPhoneNo;

import model.util.IGenericSBean;


public interface IEmergencyPhoneNoSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
}
