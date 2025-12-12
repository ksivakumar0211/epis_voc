package model.rsm.master.dgEms;

import model.util.IGenericSBean;


public interface IDGEmsSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getAllEms();
}
