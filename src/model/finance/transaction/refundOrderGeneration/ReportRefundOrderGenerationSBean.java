package model.finance.transaction.refundOrderGeneration;

import java.text.DecimalFormat;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ReportRefundOrderGenerationSBean
 */
@Stateless
public class ReportRefundOrderGenerationSBean implements ReportRefundOrderGenerationSBeanRemote, ReportRefundOrderGenerationSBeanLocal {

	
	 @PersistenceContext
	 EntityManager em;
  /**
   * Default constructor. 
   */
  public ReportRefundOrderGenerationSBean() {
      // TODO Auto-generated constructor stub
  }
	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object filteredShow(Object obj) {
		String[] ob = (String[])obj;
		
		String billToPartyDesc = (String)ob[0];
		String cfsNo = (String)ob[1];
		String refEndorsementNo = (String)ob[2];
		String refRefundNo = (String)ob[3];
		String refAssessTotAmt = (String)ob[4];	
		String refActualTotAmt = (String)ob[5];
		String refRefundTotAmt = (String)ob[6];
		
		
		billToPartyDesc   = "%" + (String)ob[0].toUpperCase() + "%";
		cfsNo   = "%" + (String)ob[1].toUpperCase() + "%";
		refEndorsementNo   = "%" + (String)ob[2].toUpperCase() + "%";
		refRefundNo   = "%" + (String)ob[3].toUpperCase() + "%";
		refAssessTotAmt  = "%" + (String)ob[4].toUpperCase() + "%";
		refActualTotAmt  = "%" + (String)ob[5].toUpperCase() + "%";
		refRefundTotAmt  = "%" + (String)ob[6].toUpperCase() + "%";
		

		Query query = null;
		
		String q1 = " SELECT TRANSACTION_NO,REF_ENDORSEMENT_NO,VESSEL_NO,VESSEL_NAME,REF_CFS_NO,BILL_TO_PARTY_ID,BILL_TO_PARTY_DESC,REF_ACTUAL_TOT_AMT,REF_REFUND_TOT_AMT FROM GN_TH_INVOICE "+
					" where REF_ENDORSEMENT_NO is not null "+ 
					" and bill_no is null "+
					" and REF_ENDORSEMENT_NO in (select REF_ENDR_NO from GN_ALL_ASS_ENDR "+ 
					" where REF_CFS_NO in (select REF_NO from GN_T_EDI_MSG where ACK_STATUS = 'Y')) ";
		
		 query=em.createNativeQuery(q1);
		 ArrayList result=(ArrayList) query.getResultList();
		
		ArrayList<CounterPaymentEBean> resultList =new ArrayList<CounterPaymentEBean>();
		
		for(int i=0;i<result.size();i++){
			
			CounterPaymentEBean counterPaymentEBean = new CounterPaymentEBean();
			counterPaymentEBean=(CounterPaymentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])result.get(i),new String[]{"transaction_no","ref_endorsement_no","vessel_no","vessel_name","ref_cfs_no","bill_to_party_id","bill_to_party_desc","ref_actual_tot_amt","ref_refund_tot_amt"},CounterPaymentEBean.class.getName());
			resultList.add(counterPaymentEBean);
		}
		
	
		return resultList;
	}

	@Override
	public Object getByCFSNo(String cfsNo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		DecimalFormat df = new DecimalFormat("#0.00");
		
		CounterPaymentEBean cntrPayEBean = new CounterPaymentEBean();
		cntrPayEBean = em.find(CounterPaymentEBean.class,(String) obj);
  
		double ass_amt=0.00; ass_amt = Double.parseDouble(cntrPayEBean.getRef_assess_amt());
		cntrPayEBean.setRef_assess_amt(df.format(ass_amt)); 
		
		double st_amt=0.00; st_amt = Double.parseDouble(cntrPayEBean.getRef_assess_st());
		cntrPayEBean.setRef_assess_st(df.format(st_amt)); 
		
		double edu_cess_amt=0.00; edu_cess_amt = Double.parseDouble(cntrPayEBean.getRef_assess_edu_cess());
		cntrPayEBean.setRef_assess_edu_cess(df.format(edu_cess_amt));
		
		double h_edu_cess_amt=0.00; h_edu_cess_amt = Double.parseDouble(cntrPayEBean.getRef_assess_h_edu_cess());
		cntrPayEBean.setRef_assess_h_edu_cess(df.format(h_edu_cess_amt));
		
		double tds_amt=0.00; tds_amt = Double.parseDouble(cntrPayEBean.getRef_assess_tds());
		cntrPayEBean.setRef_assess_tds(df.format(tds_amt));
		
		double total_ass_amt=0.00; total_ass_amt = Double.parseDouble(cntrPayEBean.getRef_assess_tot_amt());
		cntrPayEBean.setRef_assess_tot_amt(df.format(total_ass_amt));
		
		
		
		return cntrPayEBean ;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public Object createTableWithEndorseData(String agentId,String vslno,String rptType,String frmDt,String toDt,String agentCd, String extIntFlag)
	{
		//start   added dipika for user access control in report dated on 19/04/2018 
		 String cond = " ";
		
		 if(extIntFlag!=null && extIntFlag.equals("E") && agentCd!=null) {
			 cond = " and AGENT_CUSTOMER_ID = '"+agentCd+"' ";
			
		 }
		//end  added dipika for user access control in report dated on 19/04/2018 
		 
		/*String q1 = " SELECT TRANSACTION_NO,REF_ENDORSEMENT_NO,VESSEL_NO,VESSEL_NAME,REF_CFS_NO,BILL_TO_PARTY_ID,BILL_TO_PARTY_DESC,REF_ACTUAL_TOT_AMT,REF_REFUND_TOT_AMT FROM GN_TH_INVOICE "+
				" where REF_ENDORSEMENT_NO is not null "+ 
				" and bill_no is null "+
				" and REF_ENDORSEMENT_NO in (select REF_ENDR_NO from GN_ALL_ASS_ENDR "+ 
				" where REF_CFS_NO in (select REF_NO from GN_T_EDI_MSG where ACK_STATUS = 'Y')"+
				" and VESSEL_NO ='"+vslno+"' and BILL_TO_PARTY_ID ='"+id+"') ";*/
		String vslNumber = "";
		String q1 = "";
		/** below commented on 01.03.2013 by Prosenjit. **/
		 /*if(vslno.equals("") && vslno.isEmpty())
		    {
			 vslNumber = "a.VESSEL_NO is null";
		    }
		 else{
			 vslNumber = "a.VESSEL_NO ='"+vslno+"'";
		 }*/
		/** end of comment **/
		/** below query not required **/
		 
		/*String q1 ="select (select BILL_NO from GN_TH_INVOICE where TRANSACTION_NO = X.TRANSACTION_NO) BILL_NO, substr(X.REF_ENDORSEMENT_NO ,length(X.REF_ENDORSEMENT_NO)-2,length(X.REF_ENDORSEMENT_NO)) SUB_REPPORT_ID,"+
				 " X.TRANSACTION_NO TRANSACTION_NO, X.REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO,X.VESSEL_NO VESSEL_NO,Y.VESSEL_NAME VESSEL_NAME, X.AGENT_CUSTOMER_ID AGENT_CUSTOMER_ID,"+ 
				 " Z.AGENT_NM AGENT_NM,sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt,"+ 
				 " sum(nvl(SERVICE_AMT,0)) service_amt, sum(nvl(DL_AMT,0)) dl_amt,sum(nvl(CRANE_AMT,0)) crane_amt,"+ 
				 " sum(nvl(REF_ACTUAL_ST,0)) st, sum(nvl(REF_ACTUAL_EDU_CESS,0)) edu_cess,"+ 
				 " sum(nvl(REF_ACTUAL_H_EDU_CESS,0)) h_edu_cess,"+ 
				 " sum(nvl(REF_ACTUAL_TDS,0)) tds"+ 
				 " from"+ 
				 " GN_BILL_VW X,VS_VSINFO_ENDR_VW Y,PO_MH_AGENT Z"+ 
				 " where (select BILL_NO from GN_TH_INVOICE where TRANSACTION_NO = X.TRANSACTION_NO) is not null"+ 
				 " and X.AGENT_CUSTOMER_ID = Z.PARTY_CD "+
				 " AND X.VESSEL_NO = Y.VESSEL_NO(+) "+
				 //"--and (select GN_ASS_PAY_CHECK_FN(X.REF_ENDORSEMENT_NO) from dual) = 'Payment Done' "+
				 " and "+sqlString+"  and X.AGENT_CUSTOMER_ID ='"+id+"' "+
				 " group by X.TRANSACTION_NO, X.VESSEL_NO, X.REF_ENDORSEMENT_NO,X.AGENT_CUSTOMER_ID, "+
				 "Y.VESSEL_NAME,Z.AGENT_NM";*/
		 
		/* String q1 ="select b.REF_REFUND_NO,"+
					" substr(END_NO,-3) SUB_REPPORT_ID,"+
					" a.TRANSACTION_NO TRANSACTION_NO,"+
					" REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO,"+
					" a.VESSEL_NO, VESSEL_NAME, AGENT_CODE AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME AGENT_NM,"+
					 " nvl(REF_ACTUAL_TOT_AMT,0) tot_amt,"+
					 " nvl(SERVICE_AMT,0) service_amt, "+
					 " nvl(DL_AMT,0) dl_amt, nvl(CRANE_AMT,0) crane_amt, nvl(REF_ACTUAL_ST,0) st,"+ 
					 " nvl(REF_ACTUAL_EDU_CESS,0) edu_cess, nvl(REF_ACTUAL_H_EDU_CESS,0) h_edu_cess,"+
					 " nvl(REF_ACTUAL_TDS,0) tds"+
					 " from GN_TH_BILL a, GN_TH_INVOICE b"+
					" where a.TRANSACTION_NO=b.TRANSACTION_NO"+
					 " and a.VESSEL_NO ='"+vslno+"'  and AGENT_CUSTOMER_ID ='"+agentId+"'";*/

		 /** Query modified on 12.02.2013 as instructed by Subhabrata da. **/
		/** Query again modified on 01.03.2013 by Prosenjit, as instructed by Subhabrata da. **/
		 /*if(frmDt.trim().equals("") && toDt.trim().equals("") && frmDt.isEmpty() && toDt.isEmpty()){
			  q1= "select a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
					 	"a.TRANSACTION_NO TRANSACTION_NO, "+
					 	"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME AGENT_NM, "+
					 	"nvl(REF_ACTUAL_TOT_AMT,0) tot_amt, "+
					 	"nvl(SERVICE_AMT,0) service_amt, "+ 
					 	"nvl(DL_AMT,0) dl_amt, nvl(CRANE_AMT,0) crane_amt, nvl(REF_ACTUAL_ST,0) st, "+
					 	"nvl(REF_ACTUAL_EDU_CESS,0) edu_cess, nvl(REF_ACTUAL_H_EDU_CESS,0) h_edu_cess, "+
					 	"nvl(REF_ACTUAL_TDS,0) tds "+
					 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
					 	"where a.TRANSACTION_NO=b.TRANSACTION_NO "+
					 	"and a.REFUND_NO is not null "+
					 	"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+ 
					 	"and a.VESSEL_NO =NVL('"+vslno+"',a.VESSEL_NO) "+
					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' " +
					 	//Order by added on 04.03.2013,as instructed by Subhabrata da/Nirmalendu da.
					 	" ORDER BY a.BILL_DT DESC";
					 	
		 }
		 else{
			  q1= "select a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
					 	"a.TRANSACTION_NO TRANSACTION_NO, "+
					 	"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME AGENT_NM, "+
					 	"nvl(REF_ACTUAL_TOT_AMT,0) tot_amt, "+
					 	"nvl(SERVICE_AMT,0) service_amt, "+ 
					 	"nvl(DL_AMT,0) dl_amt, nvl(CRANE_AMT,0) crane_amt, nvl(REF_ACTUAL_ST,0) st, "+
					 	"nvl(REF_ACTUAL_EDU_CESS,0) edu_cess, nvl(REF_ACTUAL_H_EDU_CESS,0) h_edu_cess, "+
					 	"nvl(REF_ACTUAL_TDS,0) tds "+
					 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
					 	"where a.TRANSACTION_NO=b.TRANSACTION_NO " +
					 	"and a.REFUND_NO is not null "+
					 	"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+ 
					 	"and a.VESSEL_NO =NVL('"+vslno+"',a.VESSEL_NO) "+
					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' "+
					 	"and to_date(BILL_DT,'dd-mm-rrrr') between to_date('"+frmDt+"','dd-mm-rrrr') and to_date('"+toDt+"','dd-mm-rrrr') "+
					 	//Order by added on 04.03.2013,as instructed by Subhabrata da/Nirmalendu da.
					 	" ORDER BY a.BILL_DT DESC";
		 }*/
		if(frmDt.trim().equals("") && toDt.trim().equals("") && frmDt.isEmpty() && toDt.isEmpty()){
			  q1= "select a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
					 	"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME AGENT_NM, "+
					 	"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
					 	"sum(nvl(REF_REFUND_TOT_AMT,0)) refund_amt "+ 
					 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
					 	"where a.TRANSACTION_NO=b.TRANSACTION_NO "+
					 	"and a.REFUND_NO is not null "+
					 	"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+ 
					 	
					 	//"and a.VESSEL_NO =NVL('"+vslno+"',a.VESSEL_NO) "+	  ///modified on 20.06.2013.
					 	"AND nvl(a.vessel_no,'z') = NVL ('"+vslno+"', nvl(a.vessel_no,'z')) "+
					 	" "+cond+" "+   //added dipika dated on 19/04/2018 for user access control
					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' " +
					 	"group by a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') , "+
					 	"substr(END_NO,-3), REF_ENDORSEMENT_NO , "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE, AGENT_CUSTOMER_NAME "+
					 	//Order by added on 04.03.2013,as instructed by Subhabrata da/Nirmalendu da.
					 	//" ORDER BY TO_CHAR(a.BILL_DT,'DD-MM-RRRR') DESC";
			            " ORDER BY a.REFUND_NO";
					 	
		 }
		 else{
			  q1= "select a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
					 	"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME AGENT_NM, "+
					 	"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
					 	"sum(nvl(REF_REFUND_TOT_AMT,0)) refund_amt "+ 
					 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
					 	"where a.TRANSACTION_NO=b.TRANSACTION_NO " +
					 	"and a.REFUND_NO is not null "+
					 	"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+ 
					 	
					 	//"and a.VESSEL_NO =NVL('"+vslno+"',a.VESSEL_NO) "+	  ///modified on 20.06.2013.
					 	"AND nvl(a.vessel_no,'z') = NVL ('"+vslno+"', nvl(a.vessel_no,'z')) "+
					 	
					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' "+
					 	"and to_date(BILL_DT,'dd-mm-rrrr') between to_date('"+frmDt+"','dd-mm-rrrr') and to_date('"+toDt+"','dd-mm-rrrr') "+
					 	" "+cond+" "+   //added dipika dated on 19/04/2018 for user access control
					 	"group by a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') , "+
					 	"substr(END_NO,-3), REF_ENDORSEMENT_NO , "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE, AGENT_CUSTOMER_NAME "+
					 	//Order by added on 04.03.2013,as instructed by Subhabrata da/Nirmalendu da.
					 	//" ORDER BY TO_CHAR(a.BILL_DT,'DD-MM-RRRR') DESC";
					 	" ORDER BY a.REFUND_NO";
		 }
		 
		 System.out.println("Generated Query......"+q1); 
	    
		Query query=em.createNativeQuery(q1);
	    @SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
	 
		 
		return result;
	}
	
	
	
	
	public Object getEndorseData(String rpt_id,String sub_rpt_id)
	{
		
		/*String q1 = " SELECT REF_ASSESS_AMT,REF_ASSESS_ST,REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS,REF_ASSESS_TDS,REF_ASSESS_TOT_AMT,"+
					" REF_ACTUAL_AMT,REF_ACTUAL_ST,REF_ACTUAL_EDU_CESS,REF_ACTUAL_H_EDU_CESS,REF_ACTUAL_TDS,REF_ACTUAL_TOT_AMT FROM GN_TH_INVOICE"+ 
				    " WHERE REF_ENDORSEMENT_NO='"+endorsementNo+"'";*/
		String q1 = " SELECT REPORT_PATH FROM GN_MD_RPT_NO_DESC_MAPPING WHERE REPORT_ID="+rpt_id+" AND SUB_REPORT_ID = "+sub_rpt_id+"";
			
	    Query query=em.createNativeQuery(q1);
	    @SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList().get(0);
	 
		return result;
	}
	
	
	/*********************************************************************
	 *
	 * Method Name:			lookUpAgent
	 * Date of Creation:	20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To populate the lookup
	 *
	 ********************************************************************/

	@Override
	public Object lookUpAgent() {
		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 " );
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	 *
	 * Method Name:			lookUpVessel
	 * Date of Creation:		20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To populate the lookup
	 *
	 ********************************************************************/

	@Override
	public Object lookUpVessel(String zoneId,String paramLists) {
	
	Query query =null;
		
		if(paramLists.equals("VSL"))
		{
			query = em.createQuery("SELECT DISTINCT a FROM VesselInfoEndorsementViewEBean a WHERE a.zone_id ='"+zoneId+"' and a.vessel_no IN (SELECT DISTINCT b.vessel_no FROM CounterPaymentEBean b WHERE b.ref_refund_no IS NOT NULL) order by a.vessel_no desc" );
		}
		else{
     		//Query query = em.createQuery("SELECT DISTINCT a FROM VesselInfoViewEBean a" );	//query changed on 12.02.2013 as instructed by Subhabrata da.
            query = em.createQuery("SELECT DISTINCT a FROM VesselInfoEndorsementViewEBean a WHERE a.zone_id ='"+zoneId+"'  order by a.vessel_no desc" );
			
		 }
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}


}
