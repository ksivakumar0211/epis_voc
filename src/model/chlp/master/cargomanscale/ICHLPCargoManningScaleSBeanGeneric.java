package model.chlp.master.cargomanscale;

import model.util.IGenericSBean;

public interface ICHLPCargoManningScaleSBeanGeneric extends IGenericSBean {

	public Object populateDesignationLookup();
	public Object populateCargoTypeLookup();
	public Object populateRelieverLookup();
	public Object populateCargoOperationLookup(Object ob);	

}
