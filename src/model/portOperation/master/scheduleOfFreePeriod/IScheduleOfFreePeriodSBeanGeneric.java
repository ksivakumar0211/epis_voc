package model.portOperation.master.scheduleOfFreePeriod;

import model.util.IGenericSBean;

public interface IScheduleOfFreePeriodSBeanGeneric extends IGenericSBean {

	Object showForAdd(Object obj);

	Object lookUpFreePeriodCargo(Object obj);

	Object lookUpCargo(Object obj);

	Object lookUpZone(Object obj);

}
