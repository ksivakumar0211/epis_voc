package model.vessel.transaction.currencyExchangeRate;

import model.util.IGenericSBean;

public interface ICurrencyExchangeRateSBeanGeneric extends IGenericSBean {
	public Object showForCurrencyExchangeRate(Object obj);
	public Object filteredShow(Object obj);
	public Boolean checkForDuplicateDate(Object obj);
}
