package model.containerOperations.util.eir;

import java.util.List;

import model.util.IGenericSBean;

public interface IEirSBeanGeneric extends IGenericSBean{
	
	String processEirData(List<String> list, String param);
}
