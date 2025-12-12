package model.vessel.transaction.servicePlan;

import java.util.Date;

import model.util.IGenericSBean;

public interface IServicePlanSBeanGeneric extends IGenericSBean {
	
	public Object getAllActiveVesselNumber();
	public Object getAllActivePilot();
	public Object getAllActiveServiceType(String calinv_vcn,String vesselNumber);
	public Object getAllVesselServicessByServiceTypeCd(String vesselNumber,String serviceTypeCd);
	public Object getAllServiceDetailsByServiceCode(String serviceCode,Date startDate,Date endDate);
	public Object getLocationCategory();
	public Object getLocation();
	public Object getViewByVCN(String vcn);
	public Object getAgentnm (Object obj);
	
	public Object getServiceTypeDesc(Object obj);//get service type desc from VS_M_VSLSERVICE_VW by service_type and sub_service_type
	
	public Object getServiceTypeRecords(Object obj);//get result set for a particular Service Type by service_type and sub_service_type
	public Object getServiceTypeRecordsForEdit(Object obj);//get result set for a particular Service Type by service_type and sub_service_type for Edit
	
	public Object editDetailGridDataBeforeSave(Object obj);
	
	public Object getHeaderByPk(Object obj);
	public Object getEditViewByVCN(String vcn,String partyCode);//To fetch header grid record  of edit 
	
	public Object filteredShow(Object obj);
	
	public Object deleteServicePlanDOD(Object ob);
	
	public Object getServicePlanDOD(Object ob);
	
	public Object getAllTug();
	
	public Object getServicePlanDetailByServiceTypeAndVCN(String service_type_cd,String calinv_vcn,String vesselNumber);
	
	public Object filteredShowTugHire(Object obj);
	
	public String getEtaEtdByVesselNumber(String vesselNumber);
	public Object getHeadervalue(Object obj);
	public Object lookupVesselNo(Object obj);
	public Object lookUpAgent(Object obj);
	public Object getTugDetail(Object obj);
	public Object getRefVesselAgentCode(Object obj);
	public Object getAgentCode(ServicePlanDtlEBean dtlBean);
	public Object lookuprefVslNo(Object obj);//added 26/09/2013 by subhajit
	public String isLicenseOrBGDateAvailable(String party_cd);
	
}
