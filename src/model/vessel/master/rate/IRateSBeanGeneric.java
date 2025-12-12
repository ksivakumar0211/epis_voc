package model.vessel.master.rate;

import model.util.IGenericSBean;

public interface IRateSBeanGeneric extends IGenericSBean{
	
	public Object copyrow(Object obj);
	
	public Object populateServiceLookUp(Object obj);
	public Object populateUomLookUp(Object obj);
	public Object populateVesselTypeLookUp(Object obj);
	public Object populateLocationLookUp(Object obj);
	public Object populateApplicationRateLookUp(Object obj);
	public Object populatePortLookUp(Object obj);
	public Object populateLevyClassLookUp(Object obj);
	//public Object populateCargoLookUp(Object obj);
	
	
	public Object getLocCatname(Object obj);
	public Object getLocname(Object obj);
	public Object getUOMname(Object obj);
	public Object getPortname(Object obj);
	public Object getRatename(Object obj);
	public Object getVesselname(Object obj);
	public Object getServicename(Object obj);
	public Object getLevyname(Object obj);
//	public Object getCargotypenow(Object obj);
	public Object getLevyratename(Object obj);
	public Object getServicekey(Object obj);
	
}
