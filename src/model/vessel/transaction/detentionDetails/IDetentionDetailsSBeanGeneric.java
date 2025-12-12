package model.vessel.transaction.detentionDetails;

import model.util.IGenericSBean;

public interface IDetentionDetailsSBeanGeneric  extends IGenericSBean{
	
	public Object lookupVslNo(Object obj);
	public Object filteredShow(Object obj);
	public Object lookupDetention(Object obj);
	public Object lookupService(Object obj);
	public Object deleteDetentionDetail(Object obj);
	public Object getVesselNameAndMTMVFlagAgentVcn(Object obj) ;
	public Object getServiceAndDescSerReqIDSerAmnd(Object obj);
	
}
