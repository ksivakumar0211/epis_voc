package model.portOperation.transaction.licenseApplication;

import model.util.IGenericSBean;

public interface ILicenseApplicationSBeanGeneric extends IGenericSBean {
		

	Object upload(Object ob);

	Object filteredShow(Object obj);

	Object populateLicenseCategoryLookUp(Object obj);

	Object populateLicenseTypeLookup(Object obj);

	Object populateIDProofLookUp(Object obj);

	Object populatePartyLookUp(Object obj);

	Object populateLicenseAreaLookUp(Object obj);

	Object populateOperationLookUp(Object obj);

	Boolean duplicatePermitDescription(Object bean);

	Object showForAdd(Object obj);

}
