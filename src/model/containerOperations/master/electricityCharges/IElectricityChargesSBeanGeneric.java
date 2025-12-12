package model.containerOperations.master.electricityCharges;

import model.util.IGenericSBean;


public interface IElectricityChargesSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);

}
