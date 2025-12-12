package model.cargoOperation.transaction.revokingOfVehicle;

import java.util.ArrayList;
import model.util.IGenericSBean;


public interface IRevokingOfVehicleSBeanGeneric extends IGenericSBean{

	
	public Object showForAdd(Object obj);
	public Object noOfTimes(String ob);
	public Object previousBandedFrom(String amount);
	public Object filteredShow(Object obj);
}
