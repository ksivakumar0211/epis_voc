package model.containerOperations.master.vesselMapping;

import model.util.IGenericSBean;

public interface IVesselMappingSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);

	Object lookupAgent(Object obj);
	
	Boolean duplicateVesselMappingCd(Object ob);
}
