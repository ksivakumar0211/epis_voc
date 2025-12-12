package model.portOperation.transaction.allotmentOrderGeneration;

import java.util.ArrayList;

import model.util.IGenericSBean;
//extends IGenericSBean 
public interface IAllotmentOrderGenerationSBeanGeneric extends IGenericSBean {

	//Look Up Methods Start
			public Object lookUpParty(Object ob);
			public Object lookUpService(Object ob);
			public Object lookUpCargoType(Object ob);
			public Object lookUpCargo(Object ob);
			public Object lookUpLocMaster(Object ob);
			public Object lookUpUom(Object ob);
			
			public Object lookUpPosition(Object ob);
			public Object lookUpUomDetail(Object ob);
			//public Object lookUpRoute(Object ob);
	//Look Up Methods End
			
			//public Object show(Object ob);
			public Object filteredShow(Object ob);
			//public Object getByPK(Object obj);
			//Object edit(Object obj);
			//public Object showForAdd(Object obj);
			
			// Priyanka Added as per instruction of subhabrata da @ 23.03.2013 : starts //
				
				public Object lookupReqNo(Object object);
				public Object lookupPlotNo(Object object);
				String lookupAutoPlotNo(String[] params);
				String lookupAutoReqNo(String[] params); // Priyanka Added as per instruction of subhabrata da @ 28.03.2013  //
				
			// Priyanka Added as per instruction of subhabrata da @ 21.03.2013 : ends //
	
}
