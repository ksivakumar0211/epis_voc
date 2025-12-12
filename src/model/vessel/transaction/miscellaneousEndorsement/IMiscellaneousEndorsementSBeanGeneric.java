package model.vessel.transaction.miscellaneousEndorsement;

import model.util.IGenericSBean;

public interface IMiscellaneousEndorsementSBeanGeneric   extends IGenericSBean {

	public Object lookUpAgent(Object obj);

	public Object lookUpIncomeCd(Object obj);

	public Object getserviceTax(Object obj);
	
	public Object lookUpVesselNumber(Object obj);

	public Object filteredShow(Object obj);

	

}
