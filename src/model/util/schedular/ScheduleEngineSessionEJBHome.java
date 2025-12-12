package model.util.schedular;
import javax.ejb.EJBHome;
import java.rmi.RemoteException;
import javax.ejb.CreateException;

public interface ScheduleEngineSessionEJBHome extends EJBHome 
{
  ScheduleEngineSessionEJB create() throws RemoteException, CreateException;
}