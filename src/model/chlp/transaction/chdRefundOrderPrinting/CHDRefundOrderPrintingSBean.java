package model.chlp.transaction.chdRefundOrderPrinting;

import java.text.DecimalFormat;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CHDRefundOrderPrintingSBean
 */
@Stateless
public class CHDRefundOrderPrintingSBean implements CHDRefundOrderPrintingSBeanRemote, CHDRefundOrderPrintingSBeanLocal {

	 @PersistenceContext
	 EntityManager em;
    /**
     * Default constructor. 
     */
    public CHDRefundOrderPrintingSBean() {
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
	
	public Object createTableWithEndorseData(String agentId,String vslno,String rptType,String frmDt,String toDt)
	{
		
		String vslNumber = "";
		String q1 = "";
		 if(vslno.equals("") && vslno.isEmpty())
		    {
			 vslNumber = "a.VESSEL_NO is null";
		    }
		 else{
			 vslNumber = "a.VESSEL_NO ='"+vslno+"'";
		 }
		 
		/** Query modified on 12.02.2013 as instructed by Subhabrata da. **/
		 if(frmDt.trim().equals("") && toDt.trim().equals("") && frmDt.isEmpty() && toDt.isEmpty()){
			  q1= "select a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
//					 	"a.TRANSACTION_NO TRANSACTION_NO, "+
					 	"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME AGENT_NM, "+
					 	"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
					 	"sum(nvl(SERVICE_AMT,0)) service_amt, "+ 
					 	"sum(nvl(DL_AMT,0)) dl_amt, sum(nvl(CRANE_AMT,0)) crane_amt, sum(nvl(REF_ACTUAL_ST,0)) st, "+
					 	"sum(nvl(REF_ACTUAL_EDU_CESS,0)) edu_cess, sum(nvl(REF_ACTUAL_H_EDU_CESS,0)) h_edu_cess, "+
					 	"sum(nvl(REF_ACTUAL_TDS,0)) tds "+
					 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
					 	"where a.TRANSACTION_NO=b.TRANSACTION_NO "+
					 	"and AGENT_CUSTOMER_ID ='"+agentId+"' "+ 
					 	"and "+vslNumber+" "+  
					 	"and substr(END_NO,-4) in ('CHDE') " +
					 	"and b.REF_REFUND_AMT > 0 " +
					 	"group by a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR'), " +
					 	"substr(END_NO,-3) ,REF_ENDORSEMENT_NO , " +
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE , AGENT_CUSTOMER_NAME ";
			  
//					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
//					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' ";
				
			  //"and to_date(BILL_DT) between to_date(:p_from_BILL_DT,'dd/mm/rrrr') and to_date(:p_to_BILL_DT,'dd/mm/rrrr') ";
		 }
		 else{
			  q1= "select a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
//					 	"a.TRANSACTION_NO TRANSACTION_NO, "+
					 	"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME AGENT_NM, "+
					 	"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
					 	"sum(nvl(SERVICE_AMT,0)) service_amt, "+ 
					 	"sum(nvl(DL_AMT,0)) dl_amt, sum(nvl(CRANE_AMT,0)) crane_amt, sum(nvl(REF_ACTUAL_ST,0)) st, "+
					 	"sum(nvl(REF_ACTUAL_EDU_CESS,0)) edu_cess, sum(nvl(REF_ACTUAL_H_EDU_CESS,0)) h_edu_cess, "+
					 	"sum(nvl(REF_ACTUAL_TDS,0)) tds "+
					 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
					 	"where a.TRANSACTION_NO=b.TRANSACTION_NO "+
					 	"and AGENT_CUSTOMER_ID ='"+agentId+"' "+ 
					 	"and "+vslNumber+" "+
					 	"and substr(END_NO,-4) in ('CHDE') "+
					 	"and b.REF_REFUND_AMT > 0 " +
					 	
					 	
//					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
//					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' "+
					 	
					 	"and to_date(BILL_DT,'dd-mm-rrrr') between to_date('"+frmDt+"','dd-mm-rrrr') and to_date('"+toDt+"','dd-mm-rrrr') " +
					 	"group by a.REFUND_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR'), " +
					 	"substr(END_NO,-3) ,REF_ENDORSEMENT_NO , " +
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE , AGENT_CUSTOMER_NAME ";
		 }
		 
	    
	    
		Query query=em.createNativeQuery(q1);
	    @SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
	 
		 
		return result;
	}
	
	
	
	
	public Object getEndorseData(String rpt_id,String sub_rpt_id)
	{
		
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
	public Object lookUpVessel() {
		
		Query query = em.createQuery("SELECT DISTINCT a FROM VesselInfoEndorsementViewEBean a" );

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

}
