package model.rsm.master.dgInstructions;

import model.util.IGenericSBean;

public interface IDGInstructionsSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
}
