package model.portOperation.transaction.permitIssue;

import model.portOperation.transaction.permitApplication.PermitApplicationEBean;
import model.util.IGenericSBean;

public interface IPermitIssueSBeanGeneric extends IGenericSBean {
	
	public Object filteredShow(Object obj);
	public Object populatePermitCategoryLookup(Object obj);
	public Object populatePermitTypeIDLookup(Object obj);
	public Object populateOperationCodeLookup(Object obj);
	public Object populateVehicleTypeLookup(Object obj);
	public Object populateIDProofTypeLookup(Object obj);
	public Object populatePartyCodeLookup(Object obj);
	public Object populatePermitAreaLookup(Object obj);
	public Boolean checkApplNoForAdd(Object obj);
	public Object upload(Object obj,Object obj1);
	public Object filteredShow1(Object obj);
	public Object getByPK2(Object obj);


}
