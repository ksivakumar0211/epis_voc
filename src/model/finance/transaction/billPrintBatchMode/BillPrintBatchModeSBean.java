package model.finance.transaction.billPrintBatchMode;

import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class BillPrintBatchModeSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class BillPrintBatchModeSBean implements BillPrintBatchModeSBeanRemote, BillPrintBatchModeSBeanLocal {

	
	 @PersistenceContext EntityManager em;
	 @Resource private UserTransaction userTransaction;
	 
  /**
   * Default constructor. 
   */
  public BillPrintBatchModeSBean() {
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
		
		 /** New Query has been added on 08.03.2013, as instructed by Nirmalendu da. **/
		if(frmDt.trim().equals("") && toDt.trim().equals("") && frmDt.isEmpty() && toDt.isEmpty()){
			  q1= "select a.BILL_NO,TO_CHAR(a.BILL_DT,'DD-MM-RRRR') BILL_DT, "+
					 	"substr(END_NO,-3) SUB_REPPORT_ID, "+
					 	//"REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO, "+			18.07.2013
					 	"a.VESSEL_NO, VESSEL_NAME, " +
					 	"AGENT_CODE AGENT_CUSTOMER_ID, " +					//18.07.2013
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
		 }
		 
		System.out.println("Generated Query......"+q1); 
		 
		 
		Query query=em.createNativeQuery(q1);
	    @SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
	 
		System.out.println("COUNT = "+result.size());
		result.add(result.size());
	    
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
	
	public void flagToCountPrintBill(String[] billNo,String[] billDt_s,String[] vesNo,String[] agntCd,String userId) {
		// TODO Auto-generated method stub
		
		
		//ayan
		//java.sql.Date billDt = new java.sql.Date(ModelUtil.stringToDateYYYY(billDt_s).getTime());
		
		
		String month="";//System.out.println("MONTH="+billDt_s.substring(3, 5));
		try{
			userTransaction.begin();
		for(int i=0;i<billNo.length;i++){
			String billDate_s = "";
			if(vesNo[i]==" "||vesNo[i].equals(" "))vesNo[i]="";	//added on 13.11.2013.
			
			if(billDt_s[i].substring(3, 5).equals("01")) month="Jan";
			else if(billDt_s[i].substring(3, 5).equals("02")) month="Feb";
			else if(billDt_s[i].substring(3, 5).equals("03")) month="Mar";
			else if(billDt_s[i].substring(3, 5).equals("04")) month="Apr";
			else if(billDt_s[i].substring(3, 5).equals("05")) month="May";
			else if(billDt_s[i].substring(3, 5).equals("06")) month="Jun";
			else if(billDt_s[i].substring(3, 5).equals("07")) month="Jul";
			else if(billDt_s[i].substring(3, 5).equals("08")) month="Aug";
			else if(billDt_s[i].substring(3, 5).equals("09")) month="Sep";
			else if(billDt_s[i].substring(3, 5).equals("10")) month="Oct";
			else if(billDt_s[i].substring(3, 5).equals("11")) month="Nov";
			else if(billDt_s[i].substring(3, 5).equals("12")) month="Dec";
			
			billDate_s = billDate_s+billDt_s[i].substring(0, 3)+month+billDt_s[i].substring(5, 10);
		
			String sql="INSERT INTO GN_TH_BILL_PRINT (BILL_NO,BILL_DT,VESSEL_NO,AGENT_CODE,CREATED_BY,CREATED_ON,PRINT_FLAG) "+
					   "VALUES ('"+billNo[i]+"','"+billDate_s+"','"+vesNo[i]+"','"+agntCd[i]+"','"+userId+"',sysdate,'Y')";
			System.out.println(sql);
			Query insQuery = em.createNativeQuery(sql);
			insQuery.executeUpdate();
			
			}
		
		  userTransaction.commit();
		
		}catch(Exception e){
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		/** New update query added on 01.04.2013,for 'Equipment Remitance Slip' generation . **/		
		
		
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
		
			query = em.createQuery("select DISTINCT a.vessel_no, c.vessel_name, a.bill_no, a.bill_dt, " +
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
			String s2="select DISTINCT a.vessel_no, c.vessel_name, a.bill_no, to_char(a.bill_dt, 'dd-mm-rrrr hh24:mi:ss'), "+
					"b.agent_customer_name "+
					"from  "+
					"BillGenEBean a, CounterPaymentEBean b, VesselInfoEndorsementViewEBean c "+
					"where b.zone_id =:zoneId "+
					"and b.agent_customer_name in (select agent_nm from AgentRegistrationEBean where party_cd = agent_code) "+
					"and a.transaction_no=b.transaction_no "+
					"and b.vessel_no=c.vessel_no " +
					"and Upper(a.vessel_no) like UPPER(:vessel) " +
					"order by to_char(a.bill_dt, 'dd-mm-rrrr hh24:mi:ss') desc,a.bill_no desc ";
			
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
		Query query = em.createQuery("SELECT r FROM ReportTypeViewEBean r where type_cd not like ('VSL')" );
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	///// Added on 27.06.2013 ,as mailed by Suman da.
	@Override
	public String lookUpAutoReportType(String[] params) {

		String s="SELECT r.bill_type,r.type_cd " +
				" FROM ReportTypeViewEBean r where type_cd not like ('VSL')" +
				" And Upper(r.bill_type) like UPPER(:bill) ";
		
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
