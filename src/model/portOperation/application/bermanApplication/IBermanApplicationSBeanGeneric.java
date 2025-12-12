package model.portOperation.application.bermanApplication;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IBermanApplicationSBeanGeneric extends IGenericSBean {

	ArrayList showForAdd(Object[] user);
	
	public Object deleteBerth(Object ob);
	public Object deleteGrab(Object ob);
	public Object deleteConsignee(Object ob);
	public Object deleteAccident(Object ob);
	public Object deleteVessel(Object ob);
	public Object deleteCargoSummery(Object ob);
	public Object deleteCargoDOD(Object ob);
	public Object deleteContainerSummery(Object ob);
	
	public Object lookupBermanVcn(Object obj);
	//public Object lookupShipAgentCd(Object obj);
	//public Object lookupLineMloCd(Object obj);
	public Object lookupOwnerProtectingAgent(Object obj);
	public Object lookupVesselType(Object obj);
	public Object lookupPurposeOfVisitDocking(Object obj);
	public Object lookupNextPortOfCall(Object obj);
	public Object lookupDestinationPort(Object obj);
	public Object lookupReasonOfReEnter(Object obj);
	public Object lookupLocationCd(Object obj);
	public Object lookupChaCode(Object obj);
	public Object lookupIeCode(Object obj);
	public Object lookupPartyNmResForWreckageRemo(Object obj);
	public Object lookupPortCodeVesselLastInspect(Object obj);
	public Object lookupPortCode(Object obj);
	public Object lookupAgentCd(Object obj);
	public Object lookupOriginCountryCd(Object obj);
	public Object lookupTransPortCd(Object obj);
	public Object lookupCargoDest(Object obj);
	public Object lookupCargoType(Object obj);
	public Object lookupContAgentCd(Object obj);
	public Object lookupCountryOfOrigin(Object obj);
	public Object lookupTranshipmentPort(Object obj);
	public Object lookupContDestination(Object obj);
	
	public Object upload(Object ob);
	
	public Object filteredShow(Object ob);

	String lookupPort(String[] param);
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	String lookupAutoDestinationPort(String[] params);
	String lookupAutoNextPortOfCall(String[] params);
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//
	
	// Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : starts//
	
	String lookupAutoCargoDest(String[] params);
	String lookupAutoTransPortCd(String[] params);

	// Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : ends//
	


	
	
	

}
