package model.railwayOperation.master.wagonGroup;

import model.util.IGenericSBean;

public interface IWagonGroupSBeanGeneric extends IGenericSBean{
	
	public Object showForAdd(Object obj);

	public Object chkDuplicateWagonGroup(Object ob);
	
	public Object chkDuplicateWagonGroupDesc(Object ob);

}
