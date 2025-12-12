package model.portOperation.transaction.rentRequisition;
import model.util.IGenericSBean;

public interface IRentRequisitionSBeanGeneric extends IGenericSBean {
	
	public Object lookUpParty(Object ob);
	public Object lookUpService(Object ob);
	public Object lookUpCargoType(Object ob);
	public Object lookUpCargo(Object ob);
	public Object lookUpLocMaster(Object ob);
	public Object lookUpUom(Object ob);
	public Object lookUpRoute(Object ob);
	public Object lookUpPackType(Object obj);
	public Object lookUpVcn(Object obj);
	public Object getAgentCategory(Object obj);
	//public Object showForAdd(Object obj);
	public Object filteredShow(Object ob);
	/*
	public Object deleteCargo(Object ob);
	public Object deleteGang(Object ob);
	public Object deleteContainer(Object ob);
	public Object deleteStoppage(Object ob);
	
	*/
	public Object lookupVesselNo(Object obj); // Priyanka Added as per instruction of subhabrata da @ 21.03.2013
	public Object lookupLandType(Object obj); // Priyanka Added as per instruction of subhabrata da @ 21.03.2013
	public Object returnAccountNoAndBankNameStatus(Object obj);
	
	String lookUpAutoVesselNo(String[] params); //Priyanka Starts as per instruction of Suman da @ 17.05.2013//
	String lookUpAutoAgent(String[] params); //Priyanka Starts as per instruction of Suman da @ 17.05.2013//
	String lookUpAutoCargo(String[] params); //Priyanka Starts as per instruction of Suman da @ 17.05.2013//
	String lookUpAutoLandType(String[] params); //Priyanka Starts as per instruction of Suman da @ 17.05.2013//
	
	public String isLicenseOrBGDateAvailable(String party_code,String agent_category);
}
