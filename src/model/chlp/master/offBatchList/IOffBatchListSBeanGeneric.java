package model.chlp.master.offBatchList;

import model.util.IGenericSBean;

public interface IOffBatchListSBeanGeneric extends IGenericSBean {

	public Object populateDesignationLookup(Object obj);

	public Object populateBatchListGrid(Object obj);

	public Object populateEmployeeStatus(Object obj);
}
