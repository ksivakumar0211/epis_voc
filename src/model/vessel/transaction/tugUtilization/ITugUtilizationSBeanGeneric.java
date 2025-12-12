package model.vessel.transaction.tugUtilization;

import java.util.Map;

import model.util.IGenericSBean;

public interface ITugUtilizationSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);
	public Object filteredShow(Object obj);
	public String lookUpTug(String[] params);
	public String lookUpAutoTug(String[] params);
	public String lookUpIndentNo(String[] params);
	public String lookUpAutoIndentNo(String[] params);
	String lookUpIndentNos(Object ob);
	String lookUpTugs(Map<?, ?> param);
	
}
