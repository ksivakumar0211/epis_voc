package model.chlp.transaction.chdBillPrinting;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class CHDBillPrintingSBean
 */
@Stateless
public class CHDBillPrintingSBean implements CHDBillPrintingSBeanRemote, CHDBillPrintingSBeanLocal {

	 @PersistenceContext
	 EntityManager em;

	/**
     * Default constructor. 
     */
    public CHDBillPrintingSBean() {
        // TODO Auto-generated constructor stub
    }
    
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object filteredShow(Object obj) {
		return null;
	}

	@Override
	public Object getByCFSNo(String cfsNo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {

		return null;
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

		 
		 /** Query modified on 24.02.2013 as instructed by Arnab. **/
		 if(frmDt.trim().equals("") && toDt.trim().equals("") && frmDt.isEmpty() && toDt.isEmpty()){
			  q1= "select a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
					 	//"a.TRANSACTION_NO TRANSACTION_NO, "+
					 	"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME AGENT_NM, "+
					 	"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
					 	"sum(nvl(SERVICE_AMT,0)) service_amt "+ 
					 	//"nvl(DL_AMT,0) dl_amt, nvl(CRANE_AMT,0) crane_amt, nvl(REF_ACTUAL_ST,0) st, "+
					 	//"nvl(REF_ACTUAL_EDU_CESS,0) edu_cess, nvl(REF_ACTUAL_H_EDU_CESS,0) h_edu_cess, "+
					 	//"nvl(REF_ACTUAL_TDS,0) tds "+
					 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
					 	"where a.TRANSACTION_NO=b.TRANSACTION_NO "+
					 	"and AGENT_CUSTOMER_ID ='"+agentId+"' "+ 
					 	//"and "+vslNumber+" "+  
					 	"and substr(END_NO,-4) in ('CHDE') " +
					 	"GROUP BY a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR'), "+
                        "substr(END_NO,-3), " +
                        //"a.TRANSACTION_NO TRANSACTION_NO, " +
                        "REF_ENDORSEMENT_NO, " +
                        "a.VESSEL_NO, VESSEL_NAME, AGENT_CODE, AGENT_CUSTOMER_NAME " ;
					 	
//					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
//					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' ";
			  
			  //"and to_date(BILL_DT) between to_date(:p_from_BILL_DT,'dd/mm/rrrr') and to_date(:p_to_BILL_DT,'dd/mm/rrrr') ";
		 }
		 else{
			  q1= "select a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
					 	//"a.TRANSACTION_NO TRANSACTION_NO, "+
					 	"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+
					 	"a.VESSEL_NO, VESSEL_NAME, AGENT_CODE AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME AGENT_NM, "+
					 	"sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+
					 	"sum(nvl(SERVICE_AMT,0)) service_amt "+ 
					 	//"nvl(DL_AMT,0) dl_amt, nvl(CRANE_AMT,0) crane_amt, nvl(REF_ACTUAL_ST,0) st, "+
					 	//"nvl(REF_ACTUAL_EDU_CESS,0) edu_cess, nvl(REF_ACTUAL_H_EDU_CESS,0) h_edu_cess, "+
					 	//"nvl(REF_ACTUAL_TDS,0) tds "+
					 	"from GN_TH_BILL a, GN_TH_INVOICE b "+
					 	"where a.TRANSACTION_NO=b.TRANSACTION_NO "+
					 	"and AGENT_CUSTOMER_ID ='"+agentId+"' "+ 
					 	"and "+vslNumber+" "+  
					 	"and substr(END_NO,-4) in ('CHDE') "+
					 	"and to_date(BILL_DT,'dd-mm-rrrr') between to_date('"+frmDt+"','dd-mm-rrrr') and to_date('"+toDt+"','dd-mm-rrrr')  " +
					 	
//					 	"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
//					 	"then 'VSL' else substr(END_NO,-3) end= '"+rptType+"' "+
	                     "GROUP BY a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR'), "+
                         "substr(END_NO,-3), " +
                         //"a.TRANSACTION_NO TRANSACTION_NO, " +
                         "REF_ENDORSEMENT_NO, " +
                         "a.VESSEL_NO, VESSEL_NAME, AGENT_CODE, AGENT_CUSTOMER_NAME " ;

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
	 * Date of Creation:	20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To populate the lookup
	 *
	 ********************************************************************/
	@Override
	public Object lookUpVessel() {
		//Query query = em.createQuery("SELECT DISTINCT a FROM VesselInfoViewEBean a" );	//query changed on 12.02.2013 as instructed by Subhabrata da.
		Query query = em.createQuery("SELECT DISTINCT a FROM VesselInfoEndorsementViewEBean a" );
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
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
