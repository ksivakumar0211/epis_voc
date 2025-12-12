package model.portOperation.transaction.cargoLogSheetFinalizationVsWise;

import java.util.ArrayList;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.util.IGenericSBean;

public interface ICargoLogSheetFinalizationVsWiseSBeanGeneric extends IGenericSBean{

	Object filteredShow(Object obj);

	Object lookUpVesselNo(Object ob);

	ArrayList<CargoLogSheetHdrEBean> getHeaderList(String vcn);

	Object edit(ArrayList<CargoLogSheetHdrEBean> list);

	Object lookUpVcn(Object object);

	String lookupAutoVcn(String[] params);

}
