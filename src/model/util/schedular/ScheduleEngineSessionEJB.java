package model.util.schedular;
import java.rmi.RemoteException;
import java.util.List;
import javax.ejb.EJBObject;

public interface ScheduleEngineSessionEJB extends EJBObject 
{
  String[] add(Object bean) throws RemoteException;
  List getList(Object ob) throws RemoteException;
  String[] edit(Object ob) throws RemoteException;
  String[] delete(Object ob) throws RemoteException;
  Object getDetail(Object ob) throws RemoteException;
  Object startScheduleEngine(long minOfScheduleRefresh,long minOfScheduleRefreshIfSchEmpty) throws RemoteException;
  Object stopScheduleEngine() throws RemoteException;
  Object getScheduleEngineStatus() throws RemoteException;
  Object getReport(Object ob) throws RemoteException;
}