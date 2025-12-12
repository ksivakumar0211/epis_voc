package model.containerOperations.master.wharfageCharges;

import model.util.IGenericSBean;


public interface IWharfageChargesSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);

}
