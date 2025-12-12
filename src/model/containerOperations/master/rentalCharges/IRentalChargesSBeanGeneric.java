package model.containerOperations.master.rentalCharges;

import model.util.IGenericSBean;


public interface IRentalChargesSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);

}
