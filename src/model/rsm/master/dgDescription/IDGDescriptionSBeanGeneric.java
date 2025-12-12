package model.rsm.master.dgDescription;

import model.util.IGenericSBean;

public interface IDGDescriptionSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public Object getByUnNo(Object obj);
	public Object lookUpUnNo();
}
