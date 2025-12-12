package model.portOperation.application.cargoChargeAssesment;

import java.util.ArrayList;
import java.util.Hashtable;

import model.util.IGenericSBean;

public interface ICargoChargeAssesmentSBeanGeneric extends IGenericSBean{

	public Object deleteContainerDOD(Object ob);
	public Object deleteCommodityDOD(Object ob);
	public Object deleteDetail(Object ob);
	public Object lookUpVCN(Object ob);
	public Object lookUpAgencyTypeQualifier(Object ob);
	public Object lookUpAgency(Object ob);
	public Object lookUpBillPartyCode(Object ob);
	public Object lookUpCargoType(Object ob);
	public Object lookUpUOM1(Object ob);
	public Object lookUpUOM2(Object ob);
	public Object lookUpUOMVol(Object ob);
	public Object lookUpTypeOfPackage(Object ob);
	public Object lookUpUOMDem(Object object);
	public Object lookUpContainerStatus(Object object);
	public Object lookUpCommodityCode(Object object);
	public Object upload(Object ob);
	Object lookUpService(Object ob);
	Object lookUpSubService(Object ob);
	Object populateZoneLookup(Object obj);
			
	
}
