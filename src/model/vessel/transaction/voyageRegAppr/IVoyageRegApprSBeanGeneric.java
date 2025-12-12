package model.vessel.transaction.voyageRegAppr;

import model.util.IGenericSBean;

public interface IVoyageRegApprSBeanGeneric extends IGenericSBean {
	public Object showForAdd(Object obj);
	public Object getAllVCN(Object obj);
	public Object getEditRecordByPK(String vesselNumber);
	public Object getPreviousRecordByVcnAndAmendment(String vcn,String amn);
	public Object getPreviousRecordByVcnForShowGrid(String vcn);
	
	public Object populateVesselTypeLookup(Object obj);

	public Object populateAgentCodeLookUp(Object obj);

	public Object populateMLOCodeLookUp(Object obj);

	public Object populatePortLookUp(Object obj);

	public Object populateVisitPurposeLookUp(Object obj);

	public Object populateBerthingTypeLookUp(Object obj);
	


	public Object populateIMONumberLookUp(Object obj);

	public Object populatePortDeptLookUp(Object obj);

	public Object populatePortLastLookUp(Object obj);

	public Object populateCargoTypeLookUp(Object obj);

	public Object populateIETypeLookUp(Object obj);

	public Object populatePortOilCessLookUp(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object getCombineRecordsByPk(Object obj);
	
	public Object populateCargoDtl(Object ob);
	
	String lookupPort(String[] param);
	
	String populateAutoPortLastLookUp(String[] params); // Priyanka added as per instruction of suvashis da @ 09.04.2013
	String populateAutoPortLookUp(String[] params); // Priyanka added as per instruction of suvashis da @ 09.04.2013
	
	
	//Priyanka added @ 26-06-2014 for voyage registration approval page//
	
	public Object getPreviousRecordByVcnAndAmendmentForVoyageApproval(String vcn,String amn); 
	public Object getPreviousRecordByVcnForShowGridForVoyageApproval(String vcn);
	public Object getCombineRecordsByPkForVoyageApproval(Object obj);
	
	//Priyanka added @ 26-06-2014 for voyage registration approval page//
	
	
	
	
	
	
	
	
	
}
