package model.portOperation.transaction.calinf;

import model.util.IGenericSBean;

public interface ICALINFSBeanGeneric extends IGenericSBean{

	//Object populateIMONumberLookUp(Object obj);

	//Object populateVesselTypeLookup(Object obj);

	Object populateAgentCodeLookUp(Object obj);

	Object populateMLOCodeLookUp(Object obj);

	Object populatePortLookUp(Object obj);

	Object populateVisitPurposeLookUp(Object obj);

	Object populateBerthingTypeLookUp(Object obj);
	
	Object delete(Object obj);

	Object populateIMONumberLookUp(Object obj);

	Object populatePortDeptLookUp(Object obj);

	Object populatePortLastLookUp(Object obj);

	Object populateCargoTypeLookUp(Object obj);

	Object populateIETypeLookUp(Object obj);

	Object populatePortOilCessLookUp(Object obj);

	Object upload(Object ob);

	Object filteredShow(Object obj);

	Object lookupCargo(Object obj);

	String lookupPort(String[] param);
	
	Boolean checkDuplicate(Object obj);
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	
	String populateAutoPortDeptLookUp(String[] params);
	String populateAutoPortDeptLookUp1(String[] params); //subhajit has added this taking client requirement.
	String populateAutoPortLastLookUp(String[] params);
	String populateAutoPortLastLookUp1(String[] params);
	String populateAutoPortOilCessLookUp(String[] params);
	String populateAutoPortOilCessLookUp1(String[] params);
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//
	//---- added on 08-12-2016  START
	public String getCargoDescInRespectofPCSCode(String pcsCargoCode);
	//---- added on 08-12-2016  END
}
