package model.finance.transaction.refundOrderGeneration;

public interface IReportRefundOrderGenerationSBean {
		
		Object show(Object obj);

		Object filteredShow(Object obj);
		
		Object getByPK(Object obj);
		
		Object edit(Object obj);
		
		Object getByCFSNo(String cfsNo);
		
		Object lookUpAgent();
		
		Object lookUpVessel(String zoneId,String paramLists);
		
		//Object createTableWithEndorseData(String billToPartyId, String vesselNo,String rptType,String frmDt,String toDt);
		
		Object createTableWithEndorseData(String billToPartyId, String vesselNo,String rptType,String frmDt,String toDt, String agentCd, String extIntFlag);
		
		Object getEndorseData(String rpt_id,String sub_rpt_id);

}
