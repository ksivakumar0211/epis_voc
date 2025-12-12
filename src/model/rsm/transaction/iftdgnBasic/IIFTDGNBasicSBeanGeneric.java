package model.rsm.transaction.iftdgnBasic;

import model.util.IGenericSBean;


public interface IIFTDGNBasicSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	public Boolean duplicatePK(Object obj);
	public String duplicateVCN(Object obj);
	public Object filteredShow(String[] columnsName, String[] columnsValue);
}
