package model.vessel.transaction.serviceCancellation;


import model.util.IGenericSBean;

public interface IServiceCancellationSBeanGeneric extends IGenericSBean {
	
	public Object getAllActiveVesselNumber();
	public Object getAllActiveServiceType();
	public Object getAllVesselServicessByServiceTypeCd(String serviceTypeCd);
	public Object getViewByVCN(String vcn);	
	public Object getHeaderByPk(Object obj);
	public Object getEditViewByVCN(String vcn);//To fetch header grid record  of edit 
	public Object lookupCancelServiceReqId(Object obj);
	public Object getDtlByPK(Object obj);
	public Object filteredShow(Object obj);
	public Object getServiceTypeRecords(Object obj);
	public Object getServiceTypeRecordsForEdit(Object obj);
}
