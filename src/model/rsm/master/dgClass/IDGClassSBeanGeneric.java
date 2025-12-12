package model.rsm.master.dgClass;

import model.util.IGenericSBean;


public interface IDGClassSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getAllClass();
}
