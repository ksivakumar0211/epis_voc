package model.containerOperations.master.handlingCharges;

import model.util.IGenericSBean;


public interface IHandlingChargesSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);

}
