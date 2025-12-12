package model.rsm.master.dgMfag;

import model.util.IGenericSBean;


public interface IDGMfagSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getAllMfag();
}
