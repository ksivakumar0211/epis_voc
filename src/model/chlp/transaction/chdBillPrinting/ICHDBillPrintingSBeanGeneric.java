package model.chlp.transaction.chdBillPrinting;

import model.util.IGenericSBean;

public interface ICHDBillPrintingSBeanGeneric extends IGenericSBean {

	Object show(Object obj);
	Object filteredShow(Object obj);
	Object getByPK(Object obj);
	Object edit(Object obj);
	Object getByCFSNo(String cfsNo);
	Object lookUpAgent();
	Object lookUpVessel();
	Object createTableWithEndorseData(String billToPartyId, String vesselNo,String rptType,String frmDt,String toDt);
	Object getEndorseData(String rpt_id,String sub_rpt_id);
	Object lookUpReportType();

}
