package model.finance.transaction.billPrintBatchMode;

import model.util.IGenericSBean;

public interface IBillPrintBatchModeSBeanGeneric extends IGenericSBean {


	Object show(Object obj);

	Object filteredShow(Object obj);

	Object getByPK(Object obj);

	Object edit(Object obj);

	Object getByCFSNo(String cfsNo);

	Object lookUpAgent();

	Object lookUpVessel(String zoneId,String paramLists);

	Object createTableWithEndorseData(String billToPartyId, String vesselNo,String rptType,String frmDt,String toDt);

	Object getEndorseData(String rpt_id,String sub_rpt_id);

	Object lookUpReportType();

	String lookUpAutoReportType(String[] strings);

	String lookUpAutoVessel(String[] params);

	String lookUpAutoAgent(String[] params);

	String lookUpAutoVesselForVSL(String[] params);

	void flagToCountPrintBill(String[] s,String[] s1,String[] s2,String[] s3, String userId);



}
