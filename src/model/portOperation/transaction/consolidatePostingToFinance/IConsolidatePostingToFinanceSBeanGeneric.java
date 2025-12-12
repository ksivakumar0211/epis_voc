package model.portOperation.transaction.consolidatePostingToFinance;

import model.util.IGenericSBean;

public interface IConsolidatePostingToFinanceSBeanGeneric extends IGenericSBean {

	public Object populateBillToPartyLookup(Object obj);

	public Object populateApplicationTypeLookup(Object obj);

	public Object filteredShow(Object obj);
}
