package model.vessel.transaction.tugIndent;



import java.util.Map;

import model.util.IGenericSBean;

public interface ITugIndentSBeanGeneric extends IGenericSBean {

	public Object showForAdd(Object obj);
	public Object filteredShow(Object obj);
	public String lookUpVslNo(String[] params);
	public String lookUpAutoVslNo(String[] params);
	public String lookUpAgent(String[] params);
	public String lookUpAutoAgent(String[] params);
	String lookUpVslNos(Object obj);
	String lookUpAgents(Map<?, ?> param);
	
	

}
