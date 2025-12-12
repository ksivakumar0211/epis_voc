package model.cargoOperation.transaction.banningOfVehicle;

import java.util.ArrayList;

import model.util.IGenericSBean;

public interface IBanningOfVehicleSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);
	public Boolean checkForDuplicatePK(Object obj);
	public Object lookUpAgent(Object ob);
	public Object noOfTimes(String ob);
	public Object previousBandedFrom(String amount);
	public Object filteredShow(Object obj);

}
