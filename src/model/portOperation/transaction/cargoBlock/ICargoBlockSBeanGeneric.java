package model.portOperation.transaction.cargoBlock;

import model.util.IGenericSBean;

public interface ICargoBlockSBeanGeneric extends IGenericSBean{

	public Object filteredShow(Object obj);
	public Object populateLogSheetLookup(Object obj);
	public Object populateIaEaNumberLookup(Object obj);
	public Object populateDcNoLookup(Object obj);
	public Object populateCargoBlockTypeLookup(Object obj);
	
	
}
