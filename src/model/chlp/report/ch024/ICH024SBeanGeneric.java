package model.chlp.report.ch024;
import java.util.ArrayList;

import model.util.IGenericSBean;

public interface ICH024SBeanGeneric extends IGenericSBean{
	public Object populateLocationLookup(Object obj);
	public Object populateAgentLookup(Object obj);
	public Object populateCargoLookup(Object obj);
	Object populateResourceIndentLookup(Object obj);

}
