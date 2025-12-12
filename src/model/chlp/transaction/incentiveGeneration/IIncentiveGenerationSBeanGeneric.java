package model.chlp.transaction.incentiveGeneration;

import model.util.IGenericSBean;

public interface IIncentiveGenerationSBeanGeneric extends IGenericSBean {
	public Object generateIncentive(Object ob,Object ob1);
	public Object confirm(Object ob);
}
