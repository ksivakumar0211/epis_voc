package model.portOperation.master.partyFunctionCode;

import model.util.IGenericSBean;

public interface IPartyFunctionCodeSBeanGeneric extends IGenericSBean {
	
	public Object showForAdd(Object obj);
	public Boolean checkUnique(PartyFunctionCodeEBean bean,String pageName);


}
