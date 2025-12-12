package model.portOperation.application.letExportOrderApplication;

import java.util.Date;//Not used yet
import model.util.IGenericSBean;

public interface ILetExportOrderApplicationSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object upload(Object obj);
	public Object filteredShow(Object obj);

}
