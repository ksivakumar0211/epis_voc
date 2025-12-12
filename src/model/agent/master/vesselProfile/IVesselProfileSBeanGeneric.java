package model.agent.master.vesselProfile;

import java.util.ArrayList;
import java.util.Map;

import model.util.IGenericSBean;

public interface IVesselProfileSBeanGeneric extends IGenericSBean 
{
	public Object deleteInsurance(Object ob);
	public Object deleteGear(Object ob);
	public Object lookUpVesselType(Object ob);
	public Object lookUpPort(Object ob);
	public Object lookUpCountry(Object ob);
	public Object lookUpParty(Object ob);
	public Object checkUniqueImoNumber(Object ob);
	public Object upload(Object ob);
	public Object filteredShow(Object ob);
	
	String lookupPort(String[] param);
	
	String lookupAutoPort(String[] params);

	String lookupPorts(Map<?,?> params);
	
	
}
