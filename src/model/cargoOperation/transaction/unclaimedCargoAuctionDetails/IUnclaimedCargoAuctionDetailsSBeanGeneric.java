package model.cargoOperation.transaction.unclaimedCargoAuctionDetails;

import model.util.IGenericSBean;

public interface IUnclaimedCargoAuctionDetailsSBeanGeneric extends IGenericSBean{
	public Object showForAdd(Object obj);
	
	public Object filteredShow(Object obj);
	
	public Object lookupUnclaimNo(Object ob);
}
