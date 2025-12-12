package model.portOperation.application.cancellationOfRotationNo;

import java.util.Date;//Not used yet
import model.util.IGenericSBean;

public interface ICancellationOfRotationNoSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Object upload(Object obj);
	public Object filteredShow(Object obj);

}
