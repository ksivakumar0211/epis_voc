package model.equipment.transaction.refund;

import model.util.IGenericSBean;

public interface IRefundSBeanGeneric  extends IGenericSBean  {	
	public Object populateAgentLookup();	
	public Object filteredShow(Object obj);
	
	public Object populateEndorsmentNumberLookup();
	
	public Object getEndorseHireDetailByEndorsNo(String endorsNo);
	public Object getRefundDetailByRefundNo(String refundNo);
}
