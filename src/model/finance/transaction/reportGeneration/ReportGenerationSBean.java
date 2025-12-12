package model.finance.transaction.reportGeneration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.transaction.depositAccount.DepositAccountEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ReportGenerationSBean
 */
@Stateless
public class ReportGenerationSBean implements ReportGenerationSBeanRemote, ReportGenerationSBeanLocal {

	
	 @PersistenceContext
	 EntityManager em;
   /**
    * Default constructor. 
    */
   public ReportGenerationSBean() {
       // TODO Auto-generated constructor stub
   }
	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object filteredShow(Object obj) {
		/*String[] ob = (String[])obj;
		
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
		
	
		return resultList;*/
		return null;
	}

	@Override
	public Object getByCFSNo(String cfsNo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		/*DecimalFormat df = new DecimalFormat("#0.00");
		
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
		
		
		
		return cntrPayEBean ;*/
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public Object createTableWithEndorseData(String agentId,String vslno,String rptType,String frmDt,String toDt,String agentCd, String extIntFlag)
	{
		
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
		 /*String q1 ="select a.BILL_NO,"+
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
					 " and "+sqlString+" and AGENT_CUSTOMER_ID ='"+id+"'";*/
		 
		 /** Query modified on 12.02.2013 by Prosenjit, as instructed by Subhabrata da. **/
		/** Query again modified on 01.03.2013 by Prosenjit, as instructed by Subhabrata da. **/
		 /*if(frmDt.trim().equals("") && toDt.trim().equals("") && frmDt.isEmpty() && toDt.isEmpty()){
			  q1= "select a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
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
					 	"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+ 
					 	"and a.VESSEL_NO =NVL('"+vslno+"',a.VESSEL_NO) "+
					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' " +
					 	//Order by added on 04.03.2013,as instructed by Subhabrata da/Nirmalendu da.
					 	" ORDER BY a.BILL_DT DESC";
					 	
		 }
		 else{
			  q1= "select a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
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
					 	"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+ 
					 	"and a.VESSEL_NO =NVL('"+vslno+"',a.VESSEL_NO) "+  
					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' "+
					 	"and to_date(BILL_DT,'dd-mm-rrrr') between to_date('"+frmDt+"','dd-mm-rrrr') and to_date('"+toDt+"','dd-mm-rrrr') " +
					 	//Order by added on 04.03.2013,as instructed by Subhabrata da/Nirmalendu da.
					 	" ORDER BY a.BILL_DT DESC";
		 }*/
		
		 /** New Query has been added on 08.03.2013, as instructed by Nirmalendu da. [version-4]**/
		/*if(frmDt.trim().equals("") && toDt.trim().equals("") && frmDt.isEmpty() && toDt.isEmpty()){
			if(rptType.trim().equalsIgnoreCase("VSL")){
				q1 = query_return(agentId,vslno,rptType);
			}
			else
				q1= "select a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
						 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
						 	//"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+	//commented on 18.07.2013
						 	"a.VESSEL_NO, VESSEL_NAME, " +
						 	"AGENT_CODE AGENT_CUSTOMER_ID, " +				//added on 18.07.2013
						 	"AGENT_CUSTOMER_NAME AGENT_NM, "+
						 	"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
						 	"sum(NVL(B.REF_REFUND_TOT_AMT,0)) refund_amt "+
						 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
						 	"where a.BILL_NO not in (select BILL_NO from GN_TH_BILL_PRINT where nvl(PRINT_FLAG,'N') ='Y') "+
						 	"And a.TRANSACTION_NO=b.TRANSACTION_NO  " +
						 	"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+ 
						 	//"and a.VESSEL_NO =NVL('"+vslno+"',a.VESSEL_NO) "+
						 	"and (a.VESSEL_NO =nvl('"+vslno+"',a.VESSEL_NO) or a.VESSEL_NO is null) "+
						 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
						 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' " +
						 	"group by a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') , "+
						 	"substr(END_NO,-3),  "+		//REF_ENDORSEMENT_NO coment, 19.07.2013
						 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE, AGENT_CUSTOMER_NAME "+
						 	" ORDER BY BILL_NO DESC";
		 }
		 else{
			 if(rptType.trim().equalsIgnoreCase("VSL")){
					q1 = query_return_dt(agentId,vslno,rptType,frmDt,toDt);
				}
			 else 
			 q1= "select a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
					 	//"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
					 	"a.VESSEL_NO, VESSEL_NAME, " +
					 	"AGENT_CODE AGENT_CUSTOMER_ID, " +
					 	"AGENT_CUSTOMER_NAME AGENT_NM, "+
					 	"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
					 	"sum(NVL(B.REF_REFUND_TOT_AMT,0)) refund_amt "+
					 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
					 	"where a.BILL_NO not in (select BILL_NO from GN_TH_BILL_PRINT where nvl(PRINT_FLAG,'N') ='Y') " +
					 	"and a.TRANSACTION_NO=b.TRANSACTION_NO "+
					 	"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+ 
					 	//"and a.VESSEL_NO =NVL('"+vslno+"',a.VESSEL_NO) "+
					    "and (a.VESSEL_NO =nvl('"+vslno+"',a.VESSEL_NO) or a.VESSEL_NO is null) "+
					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' " +
					 	"and to_date(BILL_DT,'dd-mm-rrrr') between to_date('"+frmDt+"','dd-mm-rrrr') and to_date('"+toDt+"','dd-mm-rrrr') " +
					 	"group by a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') , "+
					 	"substr(END_NO,-3),  "+			//REF_ENDORSEMENT_NO coment, 19.07.2013
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE, AGENT_CUSTOMER_NAME "+
			            " ORDER BY BILL_NO DESC";
		 }*/
		
		/** New Query has been added on 25.10.2013, as instructed by Nirmalendu da. [version-5]**/
		q1 = query_return(agentId,vslno,rptType,frmDt,toDt,agentCd,extIntFlag);
		
		System.out.println("Generated Query...... "+q1); 
		 
 		Query query=em.createNativeQuery(q1);
	    @SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
	 
		 
		return result;
	}
	
	public String query_return(String agentId,String vslno,String rptType,String frmDt,String toDt,String agentCd, String extIntFlag){
		
		 String cond = " ";
		 String condelse = " ";
		 if(extIntFlag!=null && extIntFlag.equals("E") && agentCd!=null) {
			 cond = " where AGENT_CUSTOMER_ID = '"+agentCd+"' ";
			 condelse = " and AGENT_CUSTOMER_ID = '"+agentCd+"' ";
		 }


		if(rptType.trim().equalsIgnoreCase("VSL"))
			return "select "+
					"BILL_NO,BILL_DT,SUB_REPPORT_ID, END_NO,VESSEL_NO,VESSEL_NAME,AGENT_CUSTOMER_ID,AGENT_NM,TOT_AMT, "+
					"CASE WHEN substr(END_NO,-3) in "+
					"('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					"THEN case "+
					"when (SELECT SUM(ADJUST_CFS_REFUND_AMT) FROM GN_ADJUST_CFS_END_VW WHERE "+
					"ENDORSEMENT_NO = end_no AND DBN_CRN_FLAG ='C') > 0 "+
					"then (SELECT SUM(ADJUST_CFS_REFUND_AMT) FROM GN_ADJUST_CFS_END_VW WHERE "+
					"ENDORSEMENT_NO = end_no AND DBN_CRN_FLAG ='C') "+
					"when (SELECT SUM(ADJUST_CFS_REFUND_AMT) FROM GN_ADJUST_CFS_END_VW WHERE "+
					"ENDORSEMENT_NO = end_no AND DBN_CRN_FLAG ='D') > 0 "+
					"then 0 "+
					"else REFUND_AMT "+
					"end "+
					"ELSE REFUND_AMT "+
					"END REFUND_AMT "+
					"from "+
					"(select a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					"substr(END_NO,-3) SUB_REPPORT_ID,END_NO,  "+
					"a.VESSEL_NO, VESSEL_NAME, "+
					"AGENT_CODE AGENT_CUSTOMER_ID, " +
					"AGENT_CUSTOMER_NAME AGENT_NM, "+
					"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
					"sum(NVL(B.REF_REFUND_TOT_AMT,0)) refund_amt "+
					"from GN_TH_BILL a, GN_TH_INVOICE b "+
					"where a.TRANSACTION_NO=b.TRANSACTION_NO "+
					"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+
					"and (a.VESSEL_NO =nvl('"+vslno+"',a.VESSEL_NO) or a.VESSEL_NO is null) "+
					"and CASE when substr(END_NO,-3) in "+
					"('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') then 'VSL' "+
					"else substr(END_NO,-3) end = '"+rptType+"' "+
					"and to_date(BILL_DT,'dd-mm-rrrr') between "+
					"NVL(to_date('"+frmDt+"','dd-mm-rrrr'),to_date('01-01-1990','dd-mm-rrrr')) and NVL(to_date('"+toDt+"','dd-mm-rrrr'),to_date(sysdate,'dd-mm-rrrr')) "+
					"group by a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') , "+
					"substr(END_NO,-3),END_NO,a.VESSEL_NO, VESSEL_NAME, AGENT_CODE, AGENT_CUSTOMER_NAME) "+
					" "+cond+" "+
					" ORDER BY BILL_NO DESC ";
		
			else return "select a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
				 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
				 	//"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
				 	"a.VESSEL_NO, VESSEL_NAME, " +
				 	"AGENT_CODE AGENT_CUSTOMER_ID, " +
				 	"AGENT_CUSTOMER_NAME AGENT_NM, "+
				 	"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
				 	"sum(NVL(B.REF_REFUND_TOT_AMT,0)) refund_amt "+
				 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
				 	"where a.BILL_NO not in (select BILL_NO from GN_TH_BILL_PRINT where nvl(PRINT_FLAG,'N') ='Y') " +
				 	"and a.TRANSACTION_NO=b.TRANSACTION_NO "+
				 	"and b.AGENT_CUSTOMER_ID =NVL('"+agentId+"',b.AGENT_CUSTOMER_ID) "+ 
				 	//"and a.VESSEL_NO =NVL('"+vslno+"',a.VESSEL_NO) "+
				    "and (a.VESSEL_NO =nvl('"+vslno+"',a.VESSEL_NO) or a.VESSEL_NO is null) "+
				 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
				 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' " +
				 	"and to_date(BILL_DT,'dd-mm-rrrr') between " +
				 	"NVL(to_date('"+frmDt+"','dd-mm-rrrr'),to_date('01-01-1990','dd-mm-rrrr')) and NVL(to_date('"+toDt+"','dd-mm-rrrr'),to_date(sysdate,'dd-mm-rrrr')) " +
					" "+condelse+" "+
				 	"group by a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') , "+
				 	"substr(END_NO,-3),  "+			//REF_ENDORSEMENT_NO coment, 19.07.2013
				 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE, AGENT_CUSTOMER_NAME "+
			        " ORDER BY BILL_NO DESC ";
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
	
	public void flagToCountPrintBill(String billNo,String billDt_s,String vesNo,String agntCd,String userId) {
		// TODO Auto-generated method stub
		
		/**String cfsDate_s = ModelUtil.dateYYYYToString(cfsDate);**/
		
		//query modified on 25.03.2013.
		/*String sql="UPDATE PO_T_GATEPASS_LICENSE_CR SET REM_CLOSE_DAY_FLG='Y' "+
				   " WHERE TO_CHAR(CFS_DATE, 'DD-MM-YYYY')='"+cfsDate_s+"' AND LOCATION='"+loc+"'";*/
		

		/**int MILLIS_IN_DAY = 1000 * 60 * 60 * 24;
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		String nextDate = dateFormat.format(cfsDate.getTime() + MILLIS_IN_DAY);**/
		
		/** Update query modified on 01.04.2013,as instructed by Subhabrata da **/
		/*String sql="UPDATE PO_T_GATEPASS_LICENSE_CR SET REM_CLOSE_DAY_FLG='Y' "+
				   "WHERE TO_CHAR(CFS_DATE, 'DD-MM-YYYY HH24:MI') BETWEEN '"+cfsDate_s+" 06:00' "+
				   "AND '"+nextDate+" 05:59' "+				   
				   "AND LOCATION='"+loc+"' ";*/
		java.sql.Date billDt = new java.sql.Date(ModelUtil.stringToDateYYYY(billDt_s).getTime());
		
		String billDate_s = "";
		String month="";System.out.println("MONTH="+billDt_s.substring(3, 5));
		if(billDt_s.substring(3, 5).equals("01")) month="Jan";
		else if(billDt_s.substring(3, 5).equals("02")) month="Feb";
		else if(billDt_s.substring(3, 5).equals("03")) month="Mar";
		else if(billDt_s.substring(3, 5).equals("04")) month="Apr";
		else if(billDt_s.substring(3, 5).equals("05")) month="May";
		else if(billDt_s.substring(3, 5).equals("06")) month="Jun";
		else if(billDt_s.substring(3, 5).equals("07")) month="Jul";
		else if(billDt_s.substring(3, 5).equals("08")) month="Aug";
		else if(billDt_s.substring(3, 5).equals("09")) month="Sep";
		else if(billDt_s.substring(3, 5).equals("10")) month="Oct";
		else if(billDt_s.substring(3, 5).equals("11")) month="Nov";
		else if(billDt_s.substring(3, 5).equals("12")) month="Dec";
		
		billDate_s = billDate_s+billDt_s.substring(0, 3)+month+billDt_s.substring(5, 10);
		
		
		if(vesNo==null) vesNo="null";
		if(agntCd==null) agntCd="null";
		
		
		try{
		String sql="INSERT INTO GN_TH_BILL_PRINT (BILL_NO,BILL_DT,VESSEL_NO,AGENT_CODE,CREATED_BY,CREATED_ON,PRINT_FLAG) "+
				   "VALUES ('"+billNo+"','"+billDate_s+"','"+vesNo+"','"+agntCd+"','"+userId+"',sysdate,'Y')";
		System.out.println(sql);
		Query insQuery = em.createNativeQuery(sql);
		insQuery.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}
		/** New update query added on 01.04.2013,for 'Equipment Remitance Slip' generation . **/		
		/*String sql_2="UPDATE EQ_T_PRIV_EQUIP_LIC_ASS SET REM_CLOSE_DAY_FLG='Y' "+
				   "WHERE CFS_DATE " + //to_date(TO_CHAR(CFS_DATE,'DD-MM-RRRR HH:MI:SS AM'),'DD-MM-RRRR HH:MI:SS AM') " +
				   "BETWEEN to_date('"+cfsDate_s+" 06:00:00 AM','DD-MM-RRRR HH:MI:ss AM') "+
				   "AND to_date('"+nextDate+" 05:59:00 AM','DD-MM-RRRR HH:MI:ss AM') "+	   
				   "AND LOCATION='"+loc+"' ";
		
		Query insQuery2 = em.createNativeQuery(sql_2);
		insQuery2.executeUpdate();*/
		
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
	
	///// Added on 27.06.2013 ,as mailed by Suman da.
	@Override
	public String lookUpAutoAgent(String[] params) {
		System.out.println("Agent param = "+params[0]);
		String s="SELECT a.agent_nm,a.party_cd  " +
				" FROM AgentRegistrationEBean a" +
				" Where Upper(a.agent_nm) like UPPER(:agent) " +
				" And a.del_flag = 'N' ";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}

	
	/*********************************************************************
	 *
	 * Method Name:			lookUpVessel
	 * Date of Creation:	20-JULY-2012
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
			query = em.createQuery("SELECT DISTINCT a FROM VesselInfoEndorsementViewEBean a WHERE a.zone_id ='"+zoneId+"' and a.vessel_no IN (SELECT DISTINCT b.vessel_no FROM CounterPaymentEBean b WHERE b.bill_no IS NOT NULL) order by a.vessel_no desc" );
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			return resultList;
		}
		/*else{
     		//Query query = em.createQuery("SELECT DISTINCT a FROM VesselInfoViewEBean a" );	//query changed on 12.02.2013 as instructed by Subhabrata da.
            query = em.createQuery("SELECT DISTINCT a FROM VesselInfoEndorsementViewEBean a WHERE a.zone_id ='"+zoneId+"'  order by a.vessel_no desc" );
			
		 }*/
		/** Query has been modified as required by Suman da, on 27.06.2013 **/
		else{
		
			query = em.createQuery("select a.vessel_no, c.vessel_name, a.bill_no, a.bill_dt, " +
					" b.agent_customer_name "+
				"from  "+
				"BillGenEBean a, CounterPaymentEBean b, VesselInfoEndorsementViewEBean c "+
				"where b.zone_id ='"+zoneId+"'  "+
				"and b.agent_customer_name in (select agent_nm from AgentRegistrationEBean where party_cd = agent_code) "+
				"and a.transaction_no=b.transaction_no "+
				"and b.vessel_no=c.vessel_no "+
				"order by a.bill_dt desc,a.bill_no desc " );
		
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
				ArrayList<Object> newList=new ArrayList<Object>();
				for(int i=0;i<resultList.size();i++)
				{
					Object[] result=(Object[]) resultList.get(i);
					CounterPaymentEBean eBean = new CounterPaymentEBean();
					
					eBean.setVessel_no(result[0].toString());			
					//manEBean.setCreated_on((Date)result[1]);
					//eBean.setTrans_date_s(ModelUtil.dateTimeYYYYToString((Date)result[1]));
					
					if(result[1]!=null)
						eBean.setVessel_name(result[1].toString());
					
					if(result[2]!=null)
						eBean.setBill_no(result[2].toString());
					
					if(result[3]!=null)
						eBean.setBill_date_s(ModelUtil.dateTimeHHMMSSYYYYToString((Date)result[3]));
					
					if(result[4]!=null)
						eBean.setAgent_customer_name(result[4].toString());
					
					newList.add(eBean);
				}
		
				return newList;
			}
	}
	
	///// Added on 27.06.2013 ,as mailed by Suman da.
	@Override
	public String lookUpAutoVessel(String[] params) {
		System.out.println("PARAMETER = "+params[1]);		
		String[] paramNew = {params[0],params[1],params[2],params[3]};		
		System.out.println("--->>"+params[5]);
		
		if(params[5].equalsIgnoreCase("VSL")){
			String s1 = "SELECT DISTINCT a.vessel_no,a.vessel_name FROM VesselInfoEndorsementViewEBean a WHERE a.zone_id =:zoneId " +
					"and a.vessel_no IN (SELECT DISTINCT b.vessel_no FROM CounterPaymentEBean b WHERE b.bill_no IS NOT NULL) " +
					"and Upper(a.vessel_no) like UPPER(:vessel) " +
					"order by a.vessel_no desc" ;
			
			return ModelUtil.getAutoCompleteLOV(em,s1,paramNew);
		}else {
			String s2="select a.vessel_no, c.vessel_name, a.bill_no, to_char(a.bill_dt, 'dd-mm-rrrr hh24:mi:ss'), "+
					"b.agent_customer_name "+
					"from  "+
					"BillGenEBean a, CounterPaymentEBean b, VesselInfoEndorsementViewEBean c "+
					"where b.zone_id =:zoneId "+
					"and b.agent_customer_name in (select agent_nm from AgentRegistrationEBean where party_cd = agent_code) "+
					"and a.transaction_no=b.transaction_no "+
					"and b.vessel_no=c.vessel_no " +
					"and Upper(a.vessel_no) like UPPER(:vessel) " +
					"order by a.bill_dt desc,a.bill_no desc ";
			
			return ModelUtil.getAutoCompleteLOV(em,s2,paramNew);	
		}
	}
	
	///// Added on 28.06.2013 ,as mailed by Suman da.
	@Override
	public String lookUpAutoVesselForVSL(String[] params) {
		System.out.println("PARAMETER = "+params[0]);
		
		String[] paramNew = {params[1],params[2]};
		String s="SELECT DISTINCT a FROM VesselInfoEndorsementViewEBean a " +
				"WHERE a.zone_id ='"+params[0]+"' " +
				"and Upper(a.vessel_no) like UPPER(:vessel) " +
				"and a.vessel_no IN " +
				"(SELECT DISTINCT b.vessel_no FROM CounterPaymentEBean b WHERE b.bill_no IS NOT NULL) " +
				"order by a.vessel_no desc ";
		
		return ModelUtil.getAutoCompleteLOV(em,s,paramNew);	
	}

	/*********************************************************************
	 *
	 * Method Name:			lookUpReportType
	 * Date of Creation:	06-February-2013
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To populate the lookup
	 *
	 ********************************************************************/
	@Override
	public Object lookUpReportType() {
		Query query = em.createQuery("SELECT r FROM ReportTypeViewEBean r" );
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	///// Added on 27.06.2013 ,as mailed by Suman da.
	@Override
	public String lookUpAutoReportType(String[] params) {

		String s="SELECT r.bill_type,r.type_cd " +
				" FROM ReportTypeViewEBean r" +
				" Where Upper(r.bill_type) like UPPER(:bill) ";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}


	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}


}
