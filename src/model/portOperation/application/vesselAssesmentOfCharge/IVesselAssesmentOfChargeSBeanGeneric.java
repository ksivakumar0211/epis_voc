package model.portOperation.application.vesselAssesmentOfCharge;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IVesselAssesmentOfChargeSBeanGeneric extends IGenericSBean {

	Object populatePartyFuncCodeLookup(Object object);

	//Object populateAgencyCodeLookup(Object obj);		// commented on 10.10.2012

	Object populatePartyCodeLookup(Object obj);

	Object populateUOMLookup(Object obj);

	Object populateVcnLookup(Object obj);

	Object populateUOM2Lookup(Object obj);

	Object populateLocationFromLookup(Object obj);

	Object populateLocationToLookup(Object obj);

	Object upload(Object ob);

	Object filteredShow(Object obj);

	Object populateIgmViewLookup(Object obj);

	Object populateServiceLookUp(Object ob);
	//public Object getMaxRecord(String ebean,String column);

	Object populateAgent(Object ob);//Priyanka Added as per instruction of suvashis da 
	
	Object populateService(Object ob);


//	Object populateServiceLookUp(Object ob);
//
//	Object populateSubServiceLookUp(Object ob);	
//	

}
