package model.vessel.transaction.berthPilotageMovementMod;
import model.util.IGenericSBean;

public interface IBerthPilotageMovementModSBeanGeneric extends IGenericSBean{
	
public Object lookUpVesselNumber(Object ob);
public Object getView(Object ob);
public Object createViewReplace(Object ob);
public Object getAnchorageHour(Object ob);
public Object populate(Object ob);
}
