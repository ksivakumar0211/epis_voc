package model.portOperation.transaction.cargologsheet;

import model.util.IGenericSBean;

public interface ICargoLodSheetSBeanGeneric  extends IGenericSBean 
{
	public Object lookUpShift(Object ob);
	public Object lookUpLocation(Object ob);
	public Object lookUpCalinvVcn(Object ob);
	public Object lookUpBergeVcn(Object ob);
	public Object lookUpUom(Object ob);
	public Object deleteCargo(Object ob);
	public Object deleteGang(Object ob);
	public Object deleteContainer(Object ob);
	public Object deleteStoppage(Object ob);
	public Object lookUpIaEaNumnber(Object ob);
	public Object lookUpBgaId(Object ob);
	public Object lookUpReason(Object ob);
	public Object filteredShow(Object ob);
	public Object deleteEquipment(Object ob);
	public Object deletePassenger(Object ob);
	public Object deleteTanker(Object ob);
	public Object lookUpExemptedReason(Object ob);
	public Object lookUpContainerISOCode(Object ob);
	public Object lookUpEquipmentNumber(Object ob);
	public Object lookUpLicence(Object ob);
	public Object lookUpCargoCode(Object ob);
	public Object validateContainer(Object ob);
	public Object lookUpEmployee(Object ob);
	public Object lookUpDesignation(Object ob);
	public Object deleteEmployee(Object ob);
	public Object lookUpContainerLoadType(Object ob);
	public Object lookUpGang(Object ob);
	public Object getActualBerthingDates(Object ob);
	public Object lookUpIaEaNumberContainer(Object ob);
	public Object lookupResourceIndent(Object ob);
	public Object lookupOperator(Object ob);
	public Object lookUpLiterageLocation(Object ob);
	public Object populateReasonDescLookup();
	public Object getConvertedQuantity(Object ob);
	public String lookupAutoVcn(String[] params);// AUTO LOV
	public String lookupAutoCargoCode(String[] params);// AUTO LOV
	public String lookupAutoEmployee(String[] params);// AUTO LOV
	public String lookupAutoGang(String[] params);// AUTO LOV
	public String lookupAutoIaEaNumnber(String[] params);// AUTO LOV
	public String lookupAutoReason(String[] params);// AUTO LOV
	public String lookupAutoReasonStoppage(String[] params);// AUTO LOV
	public String lookupAutoOperator(String[] params);
	public Object checkExistingLogSheet(Object data);
}



