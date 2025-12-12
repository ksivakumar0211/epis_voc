package model.chlp.transaction.endorsement;

import model.util.IGenericSBean;

public interface IEndorsementSBeanGeneric extends IGenericSBean{

	public Object filteredShow(Object obj);
	public Object showForAdd(Object obj);
	public Object processForIndentDetail(Object obj);
	public Object lookUpLevyCd(Object obj);
	public Object getAmount(Object obj);

}
