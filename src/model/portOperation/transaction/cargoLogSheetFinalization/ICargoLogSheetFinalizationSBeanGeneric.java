package model.portOperation.transaction.cargoLogSheetFinalization;

import model.util.IGenericSBean;

public interface ICargoLogSheetFinalizationSBeanGeneric extends IGenericSBean{
	public Object lookUpShift(Object ob);
	public Object lookUpLocation(Object ob);
	public Object lookUpCalinvVcn(Object ob);
	public Object lookUpBergeVcn(Object ob);
	public Object lookUpUom(Object ob);
	public Object deleteCargo(Object ob);
	public Object deleteGang(Object ob);
	public Object deleteContainer(Object ob);
	public Object deleteStoppage(Object ob);
	public Object lookUpIaEaNumnber(Object ob);
	public Object lookUpBgaId(Object ob);
	public Object lookUpReason(Object ob);
	public Object filteredShow(Object ob);

}
