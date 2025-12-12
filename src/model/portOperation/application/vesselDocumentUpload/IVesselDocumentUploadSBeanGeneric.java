package model.portOperation.application.vesselDocumentUpload;

import java.util.Map;

import model.util.IGenericSBean;

public interface IVesselDocumentUploadSBeanGeneric extends IGenericSBean{

	public Object showForAdd(Object obj);
	//public Object upload(Object obj);
	public Object filteredShow(Object obj);
	
	String lookupVessel(Map<?,?> params);
	String lookupReqIdCfsNbl(Map<?,?> params,String vesselno);
	String lookupReqIdCfsBl(Map<?,?> params);
	
	String lookupDocmentType(Map<?,?> params);
	
}
