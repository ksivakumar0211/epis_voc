package model.chlp.master.commodityWiseTrafficDatum;

import model.util.IGenericSBean;

public interface ICommodityWiseTrafficDatumSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object populateManCargoTypeLookup();
	Object delete(Object obj);

}
