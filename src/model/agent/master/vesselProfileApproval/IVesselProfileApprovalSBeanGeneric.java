package model.agent.master.vesselProfileApproval;


public interface IVesselProfileApprovalSBeanGeneric{
	
	public Object show(Object obj);
	public Object getByPK(Object obj);
	Object edit(Object obj);
	public Object lookUpVesselType(Object ob);
	public Object lookUpPort(Object ob);
	public Object lookUpCountry(Object ob);
	public Object lookUpParty(Object ob);
	public Object checkUniqueImoNumber(Object ob);
	public Object filteredShow(Object ob);
}
