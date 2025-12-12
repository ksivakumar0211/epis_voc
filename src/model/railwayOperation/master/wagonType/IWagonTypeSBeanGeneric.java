package model.railwayOperation.master.wagonType;

import model.util.IGenericSBean;

public interface IWagonTypeSBeanGeneric extends IGenericSBean
{
	public Object showForAdd(Object obj);
	public Boolean checkDupWagonTypeDesc(Object obj);
	public Boolean duplicatePK(Object obj);
	//Priyanka Starts:For Lov of wagon group//
	public Object lookUpWagonGroup(Object obj);
	//Priyanka Ends:For Lov of wagon group//
}
