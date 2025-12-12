package model.rsm.master.equipmentRequired;

import model.util.IGenericSBean;

public interface IEquipmentRequiredSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
}
