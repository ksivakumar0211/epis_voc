package model.portOperation.agent.application.importExportApplication;

import model.util.IGenericSBean;

public interface IImportExportApplicationSBeanGeneric extends IGenericSBean 
{
	public Object deleteConventional(Object ob);
	public Object deleteContainer(Object ob);
	public Object deleteContainerDOD(Object ob);
	public Object lookUpVesselNumber(Object ob);
	public Object lookUpParty(Object ob);
	public Object lookUpExemption(Object ob);
	public Object lookUpCargo(Object ob);
	public Object lookUpUom(Object ob);
	public Object lookUpPort(Object ob);
	public Object lookUpContainer(Object ob);
	public Object lookUpContainerLoad(Object ob);
	public Object lookUpContainerISOCode(Object ob);
	public Object lookUpPackage(Object ob);
	public Object filteredShow(Object ob);
	public Object calculateAmount(Object ob);
	public Object validateContainer(Object ob);
	public Object lookUpCargoHandlingAgent(Object ob);
	public Object getAdveloramFlagDesc(Object ob);
	
	// Methods for  Change Of Vessel : Start
	
	public Object filteredShowForChangeOfVessel(Object ob);
	public Object editChangeOfVessel(Object ob);
	public Object lookUpCountry(Object ob);
	
	// Methods for  Change Of Vessel : End
}
