package model.cargoOperation.transaction.manualEntryReqcac;

import model.util.IGenericSBean;

public interface IManEntryReqcacSBeanGeneric  extends IGenericSBean  {

	Object showForAdd(Object obj);

	Object filteredShow(Object obj);

	Object lookUpAgentCd(Object obj);

	Object lookUpRateCd(Object obj);

	Object lookUpVCN(Object ob);

	Object lookUpAgencyTypeQualifier(Object ob);

	Object lookUpAgency(Object ob);

	Object lookUpBillPartyCode(Object ob);

	//Object lookUpCargoType(Object ob);

	//Object lookUpUOM2(Object ob);

	Object lookUpCommodityCode(Object ob);

	Object lookUpConsignee(Object ob);

	Object lookUpPort(Object ob);
	
	Object lookUpExportAppl(Object ob);

	Object calculateAmount(Object obj);

	Object getConvertedQuantity(Object ob);

	Object calculateRate(Object ob);


	String lookupPortNm(String[] param);

	String lookUpAutoVCN(String[] param);

	String lookUpAutoAgency(String[] param);

	String lookUpAutoConsignee(String[] param);

	String lookupAutoPortNm(String[] param);

	String lookUpAutoCommodityCode(String[] param);

	String lookUpAutoExportAppl(String[] param);
	
	Object validateIgm(Object ob);
	Object validateShippingBill(Object ob);
	
	/** Solman no is :8000001503. **/
	Object validateSbNoDtCheck(Object ob);
	/** Solman no is :8000001503. **/
	
	public String isLicenseOrBGDateAvailable(String party_cd,String agentCategory);

}
