package model.chlp.transaction.berthWiseGangAllotment;



import model.util.IGenericSBean;

public interface IBerthWiseGangAllotmentSBeanGeneric extends IGenericSBean {

	public Object filteredShow(Object ob);
	public Object deleteGangAllotment(Object ob);
	public Object deleteRel(Object ob);
	public Object lookUpShift(Object ob);
	public Object lookUpDesignation(Object ob);
	public Object lookUpEmployee(Object ob);
	public Object lookUpAgentIndentDetail(Object ob);
	public Object lookUpIndentCode(Object ob);
	public Object lookUpEmployeeRollActualDesignation(Object ob);
	public Object manualAdd(Object ob);
	public Object manualRelAdd(Object ob);
	public Object lookUpVcnForReliver(Object ob);
	public Object showNonAllocatedEmployeeList(Object ob);
	public Object showBerthWiseGangAllotmentList(Object ob);
	public Object lookUpVcnForReliverSt(Object ob);
			
}
