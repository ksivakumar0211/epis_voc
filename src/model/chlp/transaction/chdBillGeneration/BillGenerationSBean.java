package model.chlp.transaction.chdBillGeneration;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.finance.transaction.billGeneration.BillGenEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class BillGenerationSBean
 */
@Stateless
public class BillGenerationSBean implements BillGenerationSBeanRemote, BillGenerationSBeanLocal {

	 @PersistenceContext
	 EntityManager em;
   /**
    * Default constructor. 
    */
   public BillGenerationSBean() {
       // TODO Auto-generated constructor stub
   }
	
	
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
	
	public Object createTableWithEndorseData(String id,String vslno,String chargesType)
	{
		 String sqlString = "";
		 String p_vsl_no ="";
		 String p_agent_id="";
	
		 if(id.equals("")){p_agent_id=null;}else{p_agent_id = "'"+id+"'"; }
		 if(vslno.equals("")){p_vsl_no=null;}else{p_vsl_no = "'"+vslno+"'";}

	String q1 = " select X.TRANSACTION_NO TRANSACTION_NO, X.REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO,X.VESSEL_NO VESSEL_NO,Y.VESSEL_NAME VESSEL_NAME, X.AGENT_CUSTOMER_ID AGENT_CUSTOMER_ID, "+
				" Z.AGENT_NM AGENT_NM,sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+  
				" sum(nvl(SERVICE_AMT,0)) service_amt, sum(nvl(DL_AMT,0)) dl_amt,sum(nvl(CRANE_AMT,0)) "+
				" crane_amt, "+
				" sum(nvl(REF_ACTUAL_ST,0)) st, sum(nvl(REF_ACTUAL_EDU_CESS,0)) edu_cess, "+
				" sum(nvl(REF_ACTUAL_H_EDU_CESS,0)) h_edu_cess, "+
				" sum(nvl(REF_ACTUAL_TDS,0)) tds,nvl(X.REF_REFUND_TOT_AMT,0) total_refund,X.GL_CODE "+
				" from "+
				" GN_BILL_VW X,VS_VSINFO_ENDR_VW Y,PO_MH_AGENT Z "+
				" where X.AGENT_CUSTOMER_ID = Z.PARTY_CD "+
				" AND X.VESSEL_NO = Y.VESSEL_NO(+) "+
				" and (select UPPER(GN_ASS_PAY_CHECK_FN(X.REF_ENDORSEMENT_NO)) from dual) = 'PAYMENT DONE' "+
				" and (X.VESSEL_NO = NVL("+p_vsl_no+",X.VESSEL_NO)  OR X.VESSEL_NO IS NULL)"+
				" and X.AGENT_CUSTOMER_ID =NVL("+p_agent_id+",X.AGENT_CUSTOMER_ID)"+
//				" and substr(REF_ENDORSEMENT_NO,-3) in ('"+chargesType+"')"+
				" and substr(REF_ENDORSEMENT_NO,-4) in ('CHDE') "+
				" group by X.TRANSACTION_NO, X.VESSEL_NO, X.REF_ENDORSEMENT_NO,X.AGENT_CUSTOMER_ID, "+ 
				" Y.VESSEL_NAME,Z.AGENT_NM,nvl(X.REF_REFUND_TOT_AMT,0),X.GL_CODE  order by AGENT_NM" ;
		
		System.out.println(" GENERATED QUERY :"+q1);
	    Query query=em.createNativeQuery(q1);
	    ArrayList result=(ArrayList) query.getResultList();
	 
		 
		return result;
	}
	
	
	
	
	public Object getEndorseData(String endorsementNo,String glCode)
	{
		
		String q1 = " SELECT REF_ASSESS_AMT,REF_ASSESS_ST,REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS,REF_ASSESS_TDS,REF_ASSESS_TOT_AMT,"+
					" REF_ACTUAL_AMT,REF_ACTUAL_ST,REF_ACTUAL_EDU_CESS,REF_ACTUAL_H_EDU_CESS,REF_ACTUAL_TDS,REF_ACTUAL_TOT_AMT,"+
				    " REF_REFUND_AMT,REF_REFUND_ST,REF_REFUND_EDU_CESS,REF_REFUND_H_EDU_CESS,REF_REFUND_TDS,REF_REFUND_TOT_AMT  FROM  GN_TH_INVOICE"+ 
				    " WHERE NVL(REF_ENDORSEMENT_NO,REF_CFS_NO)='"+endorsementNo+"' and GL_CODE='"+glCode+"'";
		System.out.println("Q1---->"+q1);	
	    Query query=em.createNativeQuery(q1);
	    ArrayList result=(ArrayList) query.getResultList();
	 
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

	
	/*********************************************************************
	 *
	 * Method Name:			processAllBill
	 * Date of Creation:	24-JANUARY-2013
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				Process Bill
	 */
	
	public Object processAllBill(Object obj)
	{
				String[] ob = (String[])obj;

				String selectedEndorsementNumbersWithAgentcodeAndGLCode = (String) ob[0];
				String user = (String) ob[1] ;
				System.out.println("selectedEndorsementNumbersWithAgentcodeAndGLCode: " + selectedEndorsementNumbersWithAgentcodeAndGLCode);
				
				Hashtable<String,ArrayList<String[]>> agentTable = new Hashtable<String,ArrayList<String[]>>();
				ArrayList<String> agentIdList = new ArrayList<String>();
				ArrayList<BillGenEBean> allBillGenEBeanObjects = new ArrayList<BillGenEBean>();
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				CallableStatement cs1 = null;
				String sr1 = "";
				String sr2 = "";
				String billNoForWRE ="";
				String OldbillNoForWRE="";
				//	String billNoForOtherEndorsement="";
				String oldBillNoForOtherEndorsement="";
				String billNoForOtherEndorsement ="";
				String endorsementNoForOther="";
				String oldEndorsementNoForOther="";
				String oldRefundNoforOther = "";
				String refundNoforOther = "";
				

				
				ArrayList<String[]> ary = null;
				for(String rec: selectedEndorsementNumbersWithAgentcodeAndGLCode.split(",")){
					String[] recAry = rec.split("[|]");
					if(agentTable.containsKey(recAry[1])){
						ary = agentTable.get(recAry[1]);
					}
					else{
						ary = new ArrayList<String[]>();
					}
					ary.add(recAry);
					agentTable.put(recAry[1], ary);
				}
				
				System.out.println("SIZE OF HASHTAble "+agentTable.size() );
				
				for(String agentCode: agentTable.keySet()){
					agentIdList.add(agentCode);
				}
				
				for(int i=0;i<agentIdList.size();i++)  // Loop No-1
				{
					 billNoForWRE ="";
					 OldbillNoForWRE="";
					 oldBillNoForOtherEndorsement="";
					 billNoForOtherEndorsement="";
					 endorsementNoForOther="";
					 oldEndorsementNoForOther="";
					 oldRefundNoforOther = "";
					 refundNoforOther = "";
					
					
					
					String agentCode = (String)agentIdList.get(i);
					ArrayList<String[]> arr = new ArrayList<String[]>();
					arr = agentTable.get(agentCode);
					
					ArrayList<String[]> endWithWRE =   new ArrayList<String[]>();
					ArrayList<String[]> endWithOther =   new ArrayList<String[]>();

					for(int j=0;j<arr.size();j++) 	  // Loop No-2
					{

						if(((arr.get(j)[0]).substring(11)).equals("WRE"))   //endrs.substring(11)
					    {
					    	endWithWRE.add((String[])arr.get(j)) ;	
					    }
					    else{
					    	endWithOther.add((String[])arr.get(j));
					    }
						
					}  // End of Loop No-2
					
					
					 System.out.println(" With WRE :"+endWithWRE.size()+" For Agent "+agentCode );
					 System.out.println(" WithOut WRE :"+endWithOther.size()+" For Agent "+agentCode);
					 
					 for(int k=0;k<endWithWRE.size();k++) // Loop No -3
					 {  
						
						String endorsementNo = endWithWRE.get(k)[0];
						String glNumber = endWithWRE.get(k)[2];
						System.out.println(" endrNumber :"+ endorsementNo);
						System.out.println(" GL Number :"+ glNumber);
						
					//	String endorsementNo = (String)endorsement_wre.get(i);
						 BillGenEBean billGenEBean = new BillGenEBean();
						 Object object = new String[]{endorsementNo,glNumber};
						 
						 billGenEBean = (BillGenEBean)getBillGenEBeanObject(object);
						 String sufix = endorsementNo.substring(11);
							try {
							
								cs = conn.prepareCall("{? = call EPISVOC.GN_BILL_NO_GEN_FN(?,?)}");
								cs.registerOutParameter(1,Types.VARCHAR);
								cs.setString(2,sufix);
								cs.setTimestamp(3, new Timestamp( new java.util.Date().getTime() ) );
								cs.execute();			
								sr1 = cs.getString(1);
								
								if(OldbillNoForWRE==null || OldbillNoForWRE.equals("")){
									billNoForWRE = sr1;
								}else{
									billNoForWRE = OldbillNoForWRE; 
								}
								
								billGenEBean.setBill_no(billNoForWRE);
						    	billGenEBean.setBill_dt(new Date());
								billGenEBean.setCreated_by(user);
								billGenEBean.setCreated_on(new Date());
								
								cs1 = conn.prepareCall("{? = call EPISVOC.GN_REFUND_NO_VAL_CHECK_FN(?)}");
								cs1.registerOutParameter(1,Types.VARCHAR);
								cs1.setString(2,endorsementNo);
								cs1.execute();			
								sr2 = cs1.getString(1);
								
								if(sr2.split(",")[1].equals("0")){
									billGenEBean.setRefund_no(null);
								}else{
									billGenEBean.setRefund_no(sr2.split(",")[0]);
								}
								
								OldbillNoForWRE = billNoForWRE;
								em.persist(billGenEBean);
								em.flush();
									
								allBillGenEBeanObjects.add(billGenEBean);
						
							} catch (Exception ex) {
								try {
									conn.close();
								} catch (Exception e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
								ex.printStackTrace();
								return new Object[] { "err", ex.getMessage() };
								
							}
							finally{
								try {
									conn.close();
								} catch (SQLException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
							}
						
					
					 } // end of Loop-3
					 

					 ArrayList<String> endNo = new  ArrayList<String>();
					 for(int l=0;l<endWithOther.size();l++) //Loop No -4
					 {
						
						 String endorsementNo = (String)endWithOther.get(l)[0];
						 String glNumber = (String)endWithOther.get(l)[2];
						 
						 BillGenEBean billGenEBean = new BillGenEBean();
						 Object object = new String[]{endorsementNo,glNumber};
						 
							 billGenEBean = (BillGenEBean)getBillGenEBeanObject(object);
					
							 String sufix = "CHD";//endorsementNo.substring(11);//As Di
								try {
								cs = conn.prepareCall("{? = call EPISVOC.GN_BILL_NO_GEN_FN(?,?)}");
								cs.registerOutParameter(1,Types.VARCHAR);
								cs.setString(2,sufix);
								cs.setTimestamp(3, new Timestamp( new java.util.Date().getTime()));
								cs.execute();
								sr1 = cs.getString(1);
								
								if(oldEndorsementNoForOther ==null || oldEndorsementNoForOther.equals("")){
									endorsementNoForOther = endorsementNo ;
									billGenEBean.setBill_no(sr1);
								}else{
									if(oldEndorsementNoForOther.equals(endorsementNo)){
										billGenEBean.setBill_no(oldBillNoForOtherEndorsement);
									}else{
										billGenEBean.setBill_no(sr1);
									}
								}
								
								billGenEBean.setBill_dt(new Date());
								billGenEBean.setCreated_by(user);
								billGenEBean.setCreated_on(new Date());
								
								cs1 = conn.prepareCall("{? = call EPISVOC.GN_REFUND_NO_VAL_CHECK_FN(?,?)}");
								cs1.registerOutParameter(1,Types.VARCHAR);
								cs1.setString(2,endorsementNo);
								cs1.setString(3,glNumber);
								cs1.execute();			
								sr2 = cs1.getString(1);
								
								
								
								if(endorsementNo.equals(oldEndorsementNoForOther))	
									{
											if(oldRefundNoforOther ==null || oldRefundNoforOther.equals(""))
											{
												if(sr2.split(",")[1].equals("0")){
													billGenEBean.setRefund_no(null);
												}else{
													billGenEBean.setRefund_no(sr2.split(",")[0]);
												}
											}
											else{
												refundNoforOther = sr2.split(",")[0];
												if(refundNoforOther.equals("N")){
													billGenEBean.setRefund_no(null);
												}else{
													billGenEBean.setRefund_no(oldRefundNoforOther);
												}
											}
									}else{
										if(sr2.split(",")[1].equals("0")){
											billGenEBean.setRefund_no(null);
										}else{
											billGenEBean.setRefund_no(sr2.split(",")[0]);
										}
									}
							
								oldEndorsementNoForOther = endorsementNo;
								oldBillNoForOtherEndorsement = billGenEBean.getBill_no();
								if(billGenEBean.getRefund_no() !=null){
									oldRefundNoforOther = billGenEBean.getRefund_no();	
								}
									
								
								em.persist(billGenEBean);
								em.flush(); 
								
								endNo.add(endorsementNo);
								allBillGenEBeanObjects.add(billGenEBean);
							
								} catch (Exception ex) {
									try {
										//conn.close();
									} catch (Exception e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
								ex.printStackTrace();
								return new Object[] { "err", ex.getMessage() };
							}
						 
					 } 	 // End of Loop No -4

				}// End of Loop No-1

				
					/*
					 *  ******************   End ***********************	
					 */
						try {
							
							Object[] returnMsg = (Object[])this.generationOfEDIMsg(allBillGenEBeanObjects);
							
							if((String)returnMsg[0]=="success")
							{
								return new Object[] { "success",(String)returnMsg[1]};
							}
							else{
							
								return new Object[] { "err","Could Not Complete Task.. Please Do again"};
							}
							
						} catch (Exception e) {
							try {
								//conn.close();
							} catch (Exception e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
							e.printStackTrace();
							return new Object[] { "err", e.getMessage() };
						}

			}
	
	
	
	
	private Object getBillGenEBeanObject(Object obj)
	{
		String[] ob = (String[])obj;
		String endorsementNo = (String)ob[0];
//		String glNumber = (String)ob[1];
	
	String q1 = " select X.TRANSACTION_NO TRANSACTION_NO, X.REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO,X.VESSEL_NO VESSEL_NO,Y.VESSEL_NAME VESSEL_NAME, X.AGENT_CUSTOMER_ID AGENT_CUSTOMER_ID, "+
				" Z.AGENT_NM AGENT_NM,sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+  
				" sum(nvl(SERVICE_AMT,0)) service_amt, sum(nvl(DL_AMT,0)) dl_amt,sum(nvl(CRANE_AMT,0)) "+
				" crane_amt, "+
				" sum(nvl(REF_ACTUAL_ST,0)) st, sum(nvl(REF_ACTUAL_EDU_CESS,0)) edu_cess, "+
				" sum(nvl(REF_ACTUAL_H_EDU_CESS,0)) h_edu_cess, "+
				" sum(nvl(REF_ACTUAL_TDS,0)) tds "+
				" from "+
				" GN_BILL_ALL_RECORD_VW X,VS_VSINFO_ENDR_VW Y,PO_MH_AGENT Z "+
				" where X.AGENT_CUSTOMER_ID = Z.PARTY_CD "+
				" AND X.VESSEL_NO = Y.VESSEL_NO(+) "+
				" and (select GN_ASS_PAY_CHECK_FN(X.REF_ENDORSEMENT_NO) from dual) = 'Payment Done' "+
//				" and X.REF_ENDORSEMENT_NO ='"+endorsementNo+"' and X.GL_CODE='"+glNumber+"'"+
                " and X.REF_ENDORSEMENT_NO ='"+endorsementNo+"'"+
				" group by X.TRANSACTION_NO, X.VESSEL_NO, X.REF_ENDORSEMENT_NO,X.AGENT_CUSTOMER_ID, "+ 
				" Y.VESSEL_NAME,Z.AGENT_NM" ;
	
		System.out.println("query --->"+q1);	
		
	    Query query=em.createNativeQuery(q1);
	    
	    ArrayList result=(ArrayList) query.getResultList();
		
	    ArrayList<BillGenEBean> resultList =new ArrayList<BillGenEBean>();
		
		for(int i=0;i<result.size();i++){
			
			BillGenEBean billGenEBean = new BillGenEBean();
			billGenEBean=(BillGenEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])result.get(i),
					new String[]{"transaction_no","end_no","vessel_no","vessel_name","agent_code","agent_customer_name","tot_service_amt",
					"service_amt","dl_amt","crane_amt","st_amt","edu_cess","h_edu_cess","tds"},BillGenEBean.class.getName());
			resultList.add(billGenEBean);
		}
		
		return resultList.get(0);
	}


	@Override
	public Object generationOfEDIMsg(Object obj) {
		 
		ArrayList<BillGenEBean> billGenEBeanList = (ArrayList<BillGenEBean>)obj ;
		ArrayList<BillGenEBean> billGenEBeanWithRefundNumberList = new ArrayList<BillGenEBean>() ;
		ArrayList<BillGenEBean> billGenEBeanWithOutRefundNumberList = new ArrayList<BillGenEBean>() ;
	//	ArrayList<BillGenEBean> billGenEBeanWithClubbedRefundNumberList = new ArrayList<BillGenEBean>() ;
		
		ArrayList<CounterPaymentEBean> counterPaymentEBeanList = new ArrayList<CounterPaymentEBean>() ;
		ArrayList<CounterPaymentEBean> counterPaymentEBeanWithRefundNumberList = new ArrayList<CounterPaymentEBean>() ;
	    StringBuffer generatedEDIFileNames = new StringBuffer();
	    StringBuffer wholeReturnString = new StringBuffer();
	    
		// Start of Message No Preparation:	
	    
		
		try {
				
			for(int i=0;i<billGenEBeanList.size();i++)
			{
				BillGenEBean billGenEBean = billGenEBeanList.get(i);
				if(billGenEBean.getRefund_no() ==null || billGenEBean.getRefund_no().equals(""))
				{
					billGenEBeanWithOutRefundNumberList.add(billGenEBean);
				}
				else{
					
					billGenEBeanWithRefundNumberList.add(billGenEBean);
				}
			}
			
		 
		  // Distinct billEBean Without Refund Number for Message Purpose(14/02/2013)
			ArrayList<BillGenEBean> distinctList = new ArrayList<BillGenEBean>() ;
			//  ----- Start ----
			  /* for(int i=0;i<billGenEBeanWithOutRefundNumberList.size();i++)
			   {
				   boolean found1 = false;
				   for(int j=0;j<distinctList.size();j++)
			    	{
					   if(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(i)).getEnd_no().equals(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(j)).getEnd_no()))
			    		{
						   if(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(i)).getBill_no().equals(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(j)).getBill_no()))
						   {
							   found1 = true;
						   }
				 		}
			    	}
				   if(!found1)distinctList.add(billGenEBeanWithOutRefundNumberList.get(i));
			   }*/
			
			/* for(int i=0;i<billGenEBeanList.size();i++)
			   {
				   boolean found1 = false;
				   for(int j=0;j<distinctList.size();j++)
			    	{
					   if(((BillGenEBean)billGenEBeanList.get(i)).getEnd_no().equals(((BillGenEBean)billGenEBeanList.get(j)).getEnd_no()))
			    		{
						   if(((BillGenEBean)billGenEBeanList.get(i)).getBill_no().equals(((BillGenEBean)billGenEBeanList.get(j)).getBill_no()))
						   {
							   if(((BillGenEBean)billGenEBeanList.get(i)).getRefund_no() !=null && ((BillGenEBean)billGenEBeanList.get(j)).getRefund_no()!=null)
							   {
								   if(((BillGenEBean)billGenEBeanList.get(i)).getRefund_no().equals(((BillGenEBean)billGenEBeanList.get(j)).getRefund_no()))
								   	{
									   found1 = true;
								   	}
							   }
							 
						   }
				 		}
			    	}
				   if(!found1)distinctList.add(billGenEBeanWithOutRefundNumberList.get(i));
			   }*/
			
			
			 for(int i=0;i<billGenEBeanWithOutRefundNumberList.size();i++)
			   {
				   boolean found1 = false;
				   for(int j=0;j<distinctList.size();j++)
			    	{
					   if(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(i)).getEnd_no().equals(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(j)).getEnd_no()))
			    		{
						   if(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(i)).getBill_no().equals(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(j)).getBill_no()))
						   {
							   if(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(i)).getRefund_no() !=null && ((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(j)).getRefund_no()!=null)
							   {
								   if(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(i)).getRefund_no().equals(((BillGenEBean)billGenEBeanWithOutRefundNumberList.get(j)).getRefund_no()))
								   	{
									   found1 = true;
								   	}
							   }
							 
						   }
				 		}
			    	}
				   if(!found1)distinctList.add(billGenEBeanWithOutRefundNumberList.get(i));
			   }
			
			 
			 ArrayList<BillGenEBean> finalDistinctList = new ArrayList<BillGenEBean>() ;
			 
			 //distinctList billGenEBeanWithRefundNumberList
			 for(BillGenEBean bean:distinctList){
				 boolean found = false;
				 for(BillGenEBean rbean:billGenEBeanWithRefundNumberList){
					 if(bean.getEnd_no().equals(rbean.getEnd_no()))found=true;
				 }
				 if(!found)finalDistinctList.add(bean);
			 }
				
			//  ----- End -------
			
			   // Code to generate Show message Details
			   //------------   Start  --------------------	
			   
			   wholeReturnString.append("<table>") ;
					for(int i=0;i<finalDistinctList.size();i++)
					{
						BillGenEBean billGenEBean = finalDistinctList.get(i);
						 {
							 if(billGenEBean.getBill_no() !=null || billGenEBean.getBill_no() !="")
							 {
								 wholeReturnString.append("<tr><td class=pageSuccMsg>") ;
								 wholeReturnString.append(" Agent Name 	: <b><font color=\"blue\">"+billGenEBean.getAgent_customer_name()+"</font></b>");
								 wholeReturnString.append(" Endorsement No : <b><font color=\"blue\">"+billGenEBean.getEnd_no()+"</font></b>");
								 wholeReturnString.append(" Bill No : <b><font color=\"blue\">"+billGenEBean.getBill_no()+"</font></b></td></tr>");
							 }
						}
					 
					}
				 //---------------  End  ---------------------	
			
			   
			
			ArrayList<BillGenEBean> billGenEBeanObjectWithDistinctRefundNoList = new ArrayList<BillGenEBean>();
			
			// Create an ArrayList that will hold all the billGenEBean Object with distinct Refund Number
			//------   Start   -----
			    for(int i=0;i<billGenEBeanWithRefundNumberList.size();i++)
			    {
			    	boolean found = false;
			    	
			    	for(int j=0;j<billGenEBeanObjectWithDistinctRefundNoList.size();j++)
			    	{
			    		if(((BillGenEBean)billGenEBeanWithRefundNumberList.get(i)).getRefund_no().equals(((BillGenEBean)billGenEBeanObjectWithDistinctRefundNoList.get(j)).getRefund_no()))
			    		{
			    			found = true;
			    		}
			    	}
		    		if(!found)billGenEBeanObjectWithDistinctRefundNoList.add(billGenEBeanWithRefundNumberList.get(i));
			    }
			
			//-----  End  -----
			
			
			
			
			for(int j=0;j<billGenEBeanObjectWithDistinctRefundNoList.size();j++)
			{
					
				BillGenEBean billGenEBeanWithRefund = billGenEBeanObjectWithDistinctRefundNoList.get(j);
				counterPaymentEBeanList =  ((ArrayList<CounterPaymentEBean>)getRecordsForEdi(billGenEBeanWithRefund.getRefund_no()));
		
				if(counterPaymentEBeanList!=null && counterPaymentEBeanList.size()>0)				
				counterPaymentEBeanWithRefundNumberList.add(counterPaymentEBeanList.get(0));
				
			}
			
			
			for(int k=0;k<counterPaymentEBeanWithRefundNumberList.size();k++)
			{
			    
				CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)counterPaymentEBeanWithRefundNumberList.get(k);
				Object retObj = this.returnEDIMsgStringForCommomEDI(counterPaymentEBean);
				String msg = retObj.toString();
				String filename = msg.substring(17, 25);
				String bankFolder = msg.substring(17, 20);
				String dirName = EjbProperties
						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR);
				String finalDir = dirName+"/"+bankFolder ;
				String fileName = filename + ".crn";
				File dir = new File(finalDir);
				if (dir.exists()) {
					System.out.println("Directory already exists");

				} else {
					System.out.println("New Directory creation");
					dir.mkdirs();
				}
				File actualFile = new File(dir, fileName);
				if (actualFile.createNewFile())
					System.out.println("File is created");
				try {
					BufferedWriter out = new BufferedWriter(new FileWriter(
							actualFile));
					String outText = msg.toString();
					out.write(outText);
					out.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
				wholeReturnString.append("<tr><td class=pageSuccMsg>");
				wholeReturnString.append(" Agent Name 	: <b><font color=\"blue\">"+counterPaymentEBean.getAgent_customer_name()+"</font></b>");
				wholeReturnString.append(" Endorsement No : <b><font color=\"blue\">"+counterPaymentEBean.getRef_endorsement_no()+"</font></b>");
				wholeReturnString.append(" Bill No : <b><font color=\"blue\">"+counterPaymentEBean.getBill_no()+"</font></b>");
				wholeReturnString.append(" Refund No : <b><font color=\"blue\">"+counterPaymentEBean.getRef_refund_no()+"</font></b>");
				wholeReturnString.append(" EDI File(if generated) : <b><font color=\"blue\">"+fileName+"</font></b>");
				wholeReturnString.append("</td></tr>") ;
				generatedEDIFileNames = generatedEDIFileNames.append(fileName) ;
				counterPaymentEBean.setMsg_file_name(fileName);
//				update_GN_TH_INVOICE_With_EDI_File_Name(counterPaymentEBean);
					

			}
			wholeReturnString.append("</table>") ;
			System.out.println("THE GENERATED EDI FILE NAMEWS ARE...."+generatedEDIFileNames.toString());
			return new String[] { "success",wholeReturnString.toString()};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new Object[] { "err", e.getMessage() };
		}
	}
	
	/*********************************************************************
   	*
   	* Method Name:			update_GN_TH_INVOICE_With_EDI_File_Name
   	* Date of Creation:		28-JANUARY-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
	
	private void update_GN_TH_INVOICE_With_EDI_File_Name(Object obj){
		CounterPaymentEBean railassEBean = (CounterPaymentEBean)obj;
		
		    Connection conn = ModelUtil.getDSConnection();
			PreparedStatement ps = null;
		
			try {
				ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET  MSG_FILE_NAME = ?,MSG_GENERATED_ON =? WHERE TRANSACTION_NO =?");
				ps.setString(1,railassEBean.getMsg_file_name());
				ps.setTimestamp(2,new Timestamp(new java.util.Date().getTime()));
				ps.setString(3, railassEBean.getTransaction_no());
				ps.execute();
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
	   			try {
	   				ps.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}

	   			try {
	   				conn.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}
	   		}
		
	}
	
	
	
	/*********************************************************************
   	*
   	* Method Name:			returnEDIMsgStringForCommomEDI
   	* Date of Creation:		28-JANUARY-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
   	
	private Object returnEDIMsgStringForCommomEDI(Object obj) {
		// TODO Auto-generated method stub
		CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)obj;
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:	
		
		    Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			CallableStatement cs1 = null;
			PreparedStatement ps = null;
			String srl = "";
			String dbnOrCrn = "";
			String resultantAmount = "";			

			try {
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
			    cs.setString(2, "CRN");
				cs.setString(3, (counterPaymentEBean.getBank_name()).substring(0,3));
				cs.execute();			
				srl = cs.getString(1);
				
				ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,REF_NO,SENT_OUT,FILE_NAME,AGENT_NAME,ACCOUNT_TYPE,ACCOUNT_NO,VESSEL_NO,VESSEL_NAME) VALUES (?,?,?,?,?,?,?,?,?)");
				ps.setString(1,srl);
				ps.setString(2, counterPaymentEBean.getRef_refund_no());
				ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
				ps.setString(4, srl.substring(17,25)+".crn");
		 		ps.setString(5,counterPaymentEBean.getAgent_customer_name());
		 		ps.setString(6, counterPaymentEBean.getBank_account_type());
		 		ps.setString(7, counterPaymentEBean.getBank_ac_no());
		 		ps.setString(8, counterPaymentEBean.getVessel_no());
		 		ps.setString(9, counterPaymentEBean.getVessel_name());
				
				ps.execute();
				
				/*
				 *  Added By : DIPAN RC
				 *  Date     : 12/12/2013
				 *  This code block check whether there is a Resultant Refund OR Resultant Additional payment against this particular Endorsement No.
				 *  In Case of Resultant Refund "C" will be returned by the function
				 *  In case of Additional Payment "D" will be returned by the function
				 */
				cs1 = conn.prepareCall("{? = call EPISVOC.CHLP_CFS_END_ADJ_DBN_CRN_FUNC(?)}");
				cs1.registerOutParameter(1,Types.VARCHAR);
			    cs1.setString(2, counterPaymentEBean.getRef_endorsement_no());
				cs1.execute();			
				dbnOrCrn = cs1.getString(1);
				
				if(dbnOrCrn.equalsIgnoreCase("C"))
				{
					String ref_adj_amount_qry ="SELECT ADJUST_CFS_REFUND_AMT FROM CHLP_T_ADJUSTMENT_CFS_END WHERE END_NO = :p_END_NO ";
					Query query=em.createNativeQuery(ref_adj_amount_qry);		
					query.setParameter("p_END_NO", counterPaymentEBean.getRef_endorsement_no());
					
					@SuppressWarnings("unchecked")
					ArrayList<Object> ref_adj_amount_List = (ArrayList<Object>) query.getResultList();
					resultantAmount=ref_adj_amount_List.get(0).toString();					
				}
				
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
	   			try {
	   				cs.close();
	   				cs1.close();
	   				ps.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}

	   			try {
	   				conn.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}
	   		}
		
		
		
		StringBuffer message_number=new StringBuffer();
		message_number.append(srl);
		int message_number_length =message_number.length();
		System.out.println("LENGTH :"+message_number_length);
		if(message_number.length()>26)
		{
			message_number.subSequence(0,25);
		}else{
			for(int i=0;i<(26-message_number_length);i++){
				message_number.append(" ");
			}
		}
		
		finalValueString.append(message_number);
		// End of Message No Preparation:
		
		// Start of Agent Code Preparation:	
		StringBuffer agent_cd=new StringBuffer();
		if(counterPaymentEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(counterPaymentEBean.getAgent_customer_id());	
		}
		
		int agent_cd_length = agent_cd.length();
		if(agent_cd.length()>15)
		{
			agent_cd.subSequence(0,14);
		}else{
			for(int i=0;i<(15-agent_cd_length);i++){
				agent_cd.append(" ");
			}
		}
		finalValueString.append(agent_cd);

		// End of Agent Code Preparation:
		
		// Start of Agent Name Preparation:	
			StringBuffer agent_name=new StringBuffer();
			if(counterPaymentEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(counterPaymentEBean.getAgent_customer_name());	
			}
			
			int agent_name_length = agent_name.length();
			if(agent_name.length()>50)
			{
				agent_name.subSequence(0,49);
			}else{
				for(int i=0;i<(50-agent_name_length);i++){
					agent_name.append(" ");
				}
			}
			finalValueString.append(agent_name);

		// End of Agent Name Preparation:
		
	    // Start of Account Type Preparation:	
					StringBuffer account_type=new StringBuffer();
					if(counterPaymentEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(counterPaymentEBean.getBank_account_type());	
					}
					int account_type_length = account_type.length();
					if(account_type.length()>3)
					{
						account_type.subSequence(0,2);
					}else{
						for(int i=0;i<(3-account_type_length);i++){
							account_type.append(" ");
						}
					}
					finalValueString.append(account_type);

		// End of Account Type Preparation:
					
		// Start of Account Number Preparation:	
					StringBuffer account_no=new StringBuffer();
					if(counterPaymentEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(counterPaymentEBean.getBank_ac_no());	
					}
					int account_no_length = account_no.length();
					if(account_no.length()>15)
					{
						account_no.subSequence(0,14);
					}else{
						for(int i=0;i<(15-account_no_length);i++){
							account_no.append(" ");
						}
					}
					finalValueString.append(account_no);

		// End of Account Number Preparation:
		
		// Start of Service Type Preparation:	
					StringBuffer service_type=new StringBuffer();
					if(counterPaymentEBean.getServiceType()==null){
						service_type.append("");
					}else{
						service_type.append(counterPaymentEBean.getServiceType());	
					}
					
				//	service_type.append("RLY");
					int service_type_length = service_type.length();
					if(service_type.length()>5)
					{
						service_type.subSequence(0,4);
					}else{
						for(int i=0;i<(5-service_type_length);i++){
							service_type.append(" ");
						}
					}
					finalValueString.append(service_type);

		// End of Service Type Preparation:
	   
		// Start of Vessel Number Preparation:	
					StringBuffer vessel_no=new StringBuffer();
					if(counterPaymentEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(counterPaymentEBean.getVessel_no());	
					}
					
					int vessel_no_length = vessel_no.length();
					if(vessel_no.length()>15)
					{
						vessel_no.subSequence(0,14);
					}else{
						for(int i=0;i<(15-vessel_no_length);i++){
							vessel_no.append(" ");
						}
					}
					finalValueString.append(vessel_no);

		// End of Vessel Number Preparation:
					
		// Start of Vessel Name Preparation:	
					StringBuffer vessel_name=new StringBuffer();
					if(counterPaymentEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(counterPaymentEBean.getVessel_name());	
					}
					
					int vessel_name_length = vessel_name.length();
					if(vessel_name.length()>50)
					{
						vessel_name.subSequence(0,49);
					}else{
						for(int i=0;i<(50-vessel_name_length);i++){
							vessel_name.append(" ");
						}
					}
					finalValueString.append(vessel_name);

		// End of Vessel Name Preparation:			
		// Start of Voyage Number Preparation:	
					StringBuffer voyage_no=new StringBuffer();
					if(counterPaymentEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(counterPaymentEBean.getVcn());	
					}
					int voyage_no_length = voyage_no.length();
					if(voyage_no.length()>10)
					{
						voyage_no.subSequence(0,9);
					}else{
						for(int i=0;i<(10-voyage_no_length);i++){
							voyage_no.append(" ");
						}
					}
					finalValueString.append(voyage_no);

		// End of Voyage Number Preparation:	
		
		// Start of CFS/Refund Number Preparation:
				StringBuffer refund_number=new StringBuffer();
				if(counterPaymentEBean.getRef_refund_no()==null)
				{
					refund_number.append("");
				}
			else {
					refund_number.append(counterPaymentEBean.getRef_refund_no());
				}
				
				int refund_number_length = refund_number.length();
				
				if(refund_number.length()>20)
				{
					refund_number.subSequence(0,19);
				}else{
					for(int i=0;i<(20-refund_number_length);i++){
						refund_number.append(" ");
					}
				}
				finalValueString.append(refund_number);
				
		// End Refund Number
			
		// Start of Refund Date Preparation:
			SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
		//	String refund_date_s = counterPaymentEBean.getRef_refund_date_s(); //s1.format(railassEBean.getTransaction_dt());//// s1.format(ModelUtil.stringToDateYYYY());
			String refund_date_s = s1.format(counterPaymentEBean.getRef_refund_date()) ;//counterPaymentEBean.getRef_refund_date_s(); //  ; //
			StringBuffer refund_date=new StringBuffer();
			
			System.out.println("refund_date_s AFTER FORMAT"+refund_date_s);		
			
			refund_date.append(refund_date_s);
			int refund_date_length = refund_date.length();
			if(refund_date.length()>8)
			{
				refund_date.subSequence(0,7);
			}else{
				for(int i=0;i<(8-refund_date_length);i++){
					refund_date.append(" ");
				}
			}
			finalValueString.append(refund_date);

	    // End of Assessment Date Preparation:	
			
	    // Start of Refund Amount Preparation:	
			StringBuffer amount=new StringBuffer();
			StringBuffer amountBuff =new StringBuffer();
			DecimalFormat df = new DecimalFormat("##########0.00"); 
			if(dbnOrCrn.equalsIgnoreCase("C"))
			{
			   amount.append(df.format(Double.parseDouble(resultantAmount)));
			}else{
			   amount.append(df.format(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt())));	
			}
			int amount_length = amount.length();
			
			if(amount.length()>14)
			{
				amount.subSequence(0,13);
			}else{
				for(int i=0;i<(14-amount_length);i++){
					amountBuff.append("0");
				}
			}
			amountBuff.append(amount);
			finalValueString.append(amountBuff);

	 // End of Refund Amount Preparation:		
			
	 // Start of Sent Out Date Preparation:	
			SimpleDateFormat s = new SimpleDateFormat("ddMMyyyyhhmm");
			String sent_out_date_s = s.format(new Date()); 
	        StringBuffer sent_out_date = new StringBuffer();
	        sent_out_date.append(sent_out_date_s);
					int sent_out_date_length = sent_out_date.length();
					
					if(sent_out_date_length>12)
					{
						sent_out_date.subSequence(0,11);
					}else{
						for(int i=0;i<(12-sent_out_date_length);i++){
							sent_out_date.append(" ");
						}
					}
					finalValueString.append(sent_out_date);

	  // End of Sent Out Date Preparation:
/*	 // Start of status Preparation:	
					StringBuffer status=new StringBuffer();
					status.append(" ");					
					finalValueString.append(status);

		// End of status Preparation:	

	  // Start of Receipt Number Preparation:	
					StringBuffer receipt_no=new StringBuffer();
					receipt_no.append("");
					int receipt_no_length = receipt_no.length();
					if(receipt_no.length()>10)
					{
						receipt_no.subSequence(0,9);
					}else{
						for(int i=0;i<(10-receipt_no_length);i++){
							receipt_no.append(" ");
						}
					}
					finalValueString.append(receipt_no);
		// End of Receipt Number Preparation:	

		// Start of Received Date Preparation:
					SimpleDateFormat s2 = new SimpleDateFormat("ddMMyyyy");
					String received_date_s = "";//s2.format(vaEBean.getBill_asst_dt());
						
					StringBuffer received_date=new StringBuffer();
					received_date.append(received_date_s);
					int received_date_length = received_date.length();
					if(received_date.length()>8)
					{
						received_date.subSequence(0,7);
					}else{
						for(int i=0;i<(8-received_date_length);i++){
							received_date.append(" ");
						}
					}
					finalValueString.append(received_date);

	   // End of Received Date Preparation:		
	   // Start of reason Preparation:	
					StringBuffer reason=new StringBuffer();
					reason.append("");
					int reason_length = reason.length();
					if(reason.length()>10)
					{
						reason.subSequence(0,9);
					}else{
						for(int i=0;i<(10-reason_length);i++){
							reason.append(" ");
						}
					}
					finalValueString.append(reason);
		// End of reason Preparation:	
		// Start of Sent Out Date Preparation:	
					SimpleDateFormat s3 = new SimpleDateFormat("ddMMyyyyhhmm");
					String sent_in_date_s ="";       //s3.format(new Date()); 
			        StringBuffer sent_in_date = new StringBuffer();
			        sent_in_date.append(sent_in_date_s);
							int sent_in_date_length = sent_in_date.length();
							
							if(sent_in_date_length>12)
							{
								sent_in_date.subSequence(0,11);
							}else{
								for(int i=0;i<(12-sent_in_date_length);i++){
									sent_in_date.append(" ");
								}
							}
							finalValueString.append(sent_in_date);

		// End of Sent Out Date Preparation:
	*/	
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		
		return finalValueString;

	}
	/*********************************************************************
	*
	* Method Name:			getByRefundNo
	* Date of Creation:		28-JANUARY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by CFS No.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public Object getByRefundNo(String refundNo) {
				

		Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_refund_no LIKE ?1");
		query.setParameter(1, refundNo);


		return (ArrayList<CounterPaymentEBean>) query.getResultList();
	}

	/*********************************************************************
	*
	* Method Name:			lookUpServicesSuffix
	* Date of Creation:		05-FEBRUARY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by CFS No.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public Object lookUpServicesSuffix(String refundNo) {
				
     		
        Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_refund_no LIKE ?1");
		query.setParameter(1, refundNo);


		return (ArrayList<CounterPaymentEBean>) query.getResultList();
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getRecordsForEdi
	* Date of Creation:		05-FEBRUARY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by CFS No.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	private Object getRecordsForEdi(String refundNo) {
	
		
		   String q = "select TRANSACTION_NO ,BILL_NO,REF_ENDORSEMENT_NO,AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME, "+
        		   " BANK_AC_NO,BANK_ACCOUNT_TYPE, PORTS_BANK_AC_NO ,BANK_NAME,VESSEL_NO, VESSEL_NAME, REF_REFUND_NO,REF_REFUND_DATE, substr(REF_ENDORSEMENT_NO, -3,2)||'R' service,sum(REF_REFUND_TOT_AMT) "+
        		   " from gn_th_invoice "+
        		   " where REF_REFUND_NO is not null and REF_ENDORSEMENT_NO is not null "+
        		   "  and REF_REFUND_NO = '"+refundNo+"'"+
        		   " and REF_REFUND_NO not in (select REF_NO from GN_T_EDI_MSG) "+
        		   " group by TRANSACTION_NO,BILL_NO,REF_ENDORSEMENT_NO,AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME, "+ 
        		   " BANK_AC_NO,BANK_ACCOUNT_TYPE, PORTS_BANK_AC_NO ,BANK_NAME,VESSEL_NO, VESSEL_NAME, REF_REFUND_NO,REF_REFUND_DATE,substr(REF_ENDORSEMENT_NO, -3,2)||'R'";

		    Query query=em.createNativeQuery(q);
		    
		    ArrayList result=(ArrayList) query.getResultList();
			
		    ArrayList<CounterPaymentEBean> resultList =new ArrayList<CounterPaymentEBean>(); 
		   
		    for(int i=0;i<result.size();i++){
				
		    	CounterPaymentEBean counterPaymentEBean = new CounterPaymentEBean();
		    	counterPaymentEBean=(CounterPaymentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])result.get(i),
						new String[]{"transaction_no","bill_no","ref_endorsement_no","agent_category","agent_customer_id","agent_customer_name","bank_ac_no","bank_account_type","ports_bank_ac_no","bank_name","vessel_no","vessel_name",
						"ref_refund_no","ref_refund_date","serviceType","ref_refund_tot_amt"},CounterPaymentEBean.class.getName());
				resultList.add(counterPaymentEBean);
			}
			
			return resultList;
	
	}
	
	public String getPaymentStatus(String endorsementNo)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		PreparedStatement ps = null;
		String srl = "";

		try {
			cs = conn.prepareCall("{? = call EPISVOC.GN_ASS_PAY_CHECK_FN(?)}");
			cs.registerOutParameter(1,Types.VARCHAR);
		    cs.setString(2,endorsementNo);
			cs.execute();			
			srl = cs.getString(1);
			
		
		} catch (Exception ex) {
			ex.printStackTrace();
		}finally {
   			try {
   				cs.close();
   			} catch (Exception ignore) {
   				ignore.printStackTrace();
   			}

   			try {
   				conn.close();
   			} catch (Exception ignore) {
   				ignore.printStackTrace();
   			}
   		} 
		
	       return srl ;
		}
	
	  //***********************************************
		public Object seperateEndorsementsWithStatus(String params)
		{
			String[] endorsements = params.split(",");
			ArrayList<String> dEbdorsementList = new ArrayList<String>();
			ArrayList<String> cEbdorsementList = new ArrayList<String>();
			ArrayList<String> xEbdorsementList = new ArrayList<String>();
//			ArrayList<String> nEbdorsementList = new ArrayList<String>();
			
			
			
			System.out.println(" Number of endorsements :"+endorsements.length);
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				
//				for(int i=0;i<endorsements.length;i++)
//				{
					cs = conn.prepareCall("{? = call EPISVOC.CHLP_CFS_END_ADJ_DBN_CRN_FUNC(?)}");
					cs.registerOutParameter(1,Types.VARCHAR);
				    cs.setString(2,endorsements[0].toString().substring(0,endorsements[0].toString().indexOf("|")));
					cs.execute();			
					srl = cs.getString(1);
			        if(srl.equalsIgnoreCase("D"))
			         {
			        	dEbdorsementList.add(endorsements[0].toString().substring(0,endorsements[0].toString().indexOf("|")));
			         }
			        else if(srl.equalsIgnoreCase("C"))
		        	{
		        		cEbdorsementList.add(endorsements[0].toString().substring(0,endorsements[0].toString().indexOf("|")));
		        	}
		        	else if(srl.equalsIgnoreCase("X")) { /// add by sumoy
		        		System.out.println("X endorsment:"+endorsements[0].toString().substring(0,endorsements[0].toString().indexOf("|")));
		        		xEbdorsementList.add(endorsements[0].toString().substring(0,endorsements[0].toString().indexOf("|")));
		        	}
//			        	else{
//			        		nEbdorsementList.add(endorsements[i]); 
//			        	}
			       
//				}
				System.out.println(" D Endorsements :"+dEbdorsementList.size());
				System.out.println(" C Endorsements :"+cEbdorsementList.size());
				System.out.println(" X Endorsements :"+xEbdorsementList.size());
//				System.out.println(" Normal Endorsements :"+nEbdorsementList.size());
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
	   			try {
	   				cs.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}

	   			try {
	   				conn.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}
	   		} 
//			Object obj = new Object[]{dEbdorsementList,cEbdorsementList,nEbdorsementList};
			Object obj = new Object[]{dEbdorsementList,cEbdorsementList,xEbdorsementList};
			return obj;
		}


		//*****************************************************************************************
		public Object processAllBillForDCases(ArrayList endorsementList,String user)
		       {
				
								BillGenEBean allBillGenEBeanObjects =  new BillGenEBean();
								Connection conn = null;
								CallableStatement cs = null;
								PreparedStatement ps =null;
								String sr1 = "";
								StringBuffer wholeReturnString = new StringBuffer();
								wholeReturnString.append("<table>") ;
								for(int i=0;i<endorsementList.size();i++)  // Loop No-1
								{
									 String endorsementNo = (String)endorsementList.get(i);
//									 if(!endorsementNo.substring(11).equals("WRE"))
//	                                 {
										 
										// BillGenEBean billGenEBean = new BillGenEBean();
										 Object object = new String[]{endorsementNo};
										 
//										 allBillGenEBeanObjects  = (ArrayList<BillGenEBean>)getBillGenEBeanObject(object);
										 allBillGenEBeanObjects = (BillGenEBean)getBillGenEBeanObject(object);
										 String sufix = "CHD";//endorsementNo.substring(11);										 
										 
	                                       try{
	                                    	    conn = ModelUtil.getDSConnection();
												cs = conn.prepareCall("{? = call EPISVOC.GN_BILL_NO_GEN_FN(?,?)}");
												cs.registerOutParameter(1,Types.VARCHAR);
												cs.setString(2,sufix);
												cs.setTimestamp(3, new Timestamp( new java.util.Date().getTime()));
												cs.execute();
												sr1 = cs.getString(1);
												
//										        for(int j=0;j<allBillGenEBeanObjects.size();j++)
//										        {
									        	    BillGenEBean billGenEBean = allBillGenEBeanObjects;
										        	billGenEBean.setBill_no(sr1);
										        	billGenEBean.setBill_dt(new Date());
													billGenEBean.setCreated_by(user);
													billGenEBean.setCreated_on(new Date());
													em.merge(billGenEBean);
													em.flush(); 
										        	
//										        }
												
												
												ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET BILL_NO=?,CREATED_BY=?,CREATED_ON=?  WHERE REF_ENDORSEMENT_NO=?");
												ps.setString(1,sr1);
												ps.setString(2,user);
												ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
												ps.setString(4, endorsementNo);
										 		
												ps.execute();
		
	                                       }catch(Exception ex){
	                                    	   try {
													conn.close();
													cs.close();
													ps.close();
												} catch (Exception e) {
													// TODO Auto-generated catch block
													e.printStackTrace();
												}
											ex.printStackTrace();
											return new Object[] { "err", ex.getMessage() };
	                                       }finally{
												try {
													conn.close();
												} catch (SQLException e) {
													// TODO Auto-generated catch block
													e.printStackTrace();
												}
											}
//	                                 }
									 
									 wholeReturnString.append("<tr><td class=pageSuccMsg>") ;
									 wholeReturnString.append(" Endorsement No : <b><font color=\"blue\">"+endorsementNo+"</font></b>");
									 wholeReturnString.append(" Bill No : <b><font color=\"blue\">"+sr1+"</font></b>");
									 wholeReturnString.append("</td></tr>") ;
									 
								}// End of Loop No-1
								wholeReturnString.append("</table>") ;
				
								return new Object[] { "success", wholeReturnString.toString() };

		}

		//***********************************************************************************************
		 private Object generateEDIFileForCTypeRec(CounterPaymentEBean counterPaymentEBean)
			{
				String finalFilename = null;
//				if(Integer.parseInt(counterPaymentEBean.getRef_refund_tot_amt()) >= 50)
//					{
					  
					try {
						Object retObj = this
								.returnEDIMsgStringForCommomEDI(counterPaymentEBean);
						String msg = retObj.toString();
						String filename = msg.substring(17, 25);
						String bankFolder = msg.substring(17, 20);
						String dirName = EjbProperties
								.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR);
						String finalDir = dirName + "/" + bankFolder;
						finalFilename = filename + ".crn";
						File dir = new File(finalDir);
						if (dir.exists()) {
							System.out.println("Directory already exists");

						} else {
							System.out.println("New Directory creation");
							dir.mkdirs();
						}
						File actualFile = new File(dir, finalFilename);
						try 
						   {
								if (actualFile.createNewFile())
									System.out.println("File is created");
			
								BufferedWriter out = new BufferedWriter(new FileWriter(
										actualFile));
								String outText = msg.toString();
								out.write(outText);
								out.close();
						   }
						    catch (IOException e) {
								e.printStackTrace();
								return new Object[] { "err", e.getMessage() };
					         }
						
					       } catch (Exception e) {
						        e.printStackTrace();
						        return new Object[] { "err", e.getMessage() };
					            }
					
//				          }
				   return new Object[] {"success",finalFilename};
			
		    }		
	//*****************************************************************************************
		public Object processAllBillForCCases(ArrayList endorsementList,String user)
	    {
			                BillGenEBean allBillGenEBeanObjects =  new BillGenEBean();
			                CounterPaymentEBean counterPaymentEBean = new CounterPaymentEBean() ;
							Connection conn = null;
							CallableStatement cs = null;
							CallableStatement cs1 = null;
							CallableStatement cs2 = null;
							PreparedStatement ps =null;
							String sr1 = "";
							String sr2 = "";
							String ediFileName="";
							String refundNo = "";
							StringBuffer wholeReturnString = new StringBuffer();
							wholeReturnString.append("<table>") ;
							for(int i=0;i<endorsementList.size();i++)  // Loop No-1
							{
								 String endorsementNo = (String)endorsementList.get(i);
								 String glNumber ="x";   // Set garbage value in GL code to call Refund Number Generation Function
//								 if(!endorsementNo.substring(11).equals("WRE"))
//	                              {
									 
									 Object object = new String[]{endorsementNo};
//									 allBillGenEBeanObjects  = (ArrayList<BillGenEBean>)getBillGenEBeanObject(object);
									 allBillGenEBeanObjects = (BillGenEBean)getBillGenEBeanObject(object);
									 String sufix = "CHD";//endorsementNo.substring(11);
									 
	                                try{
	                             	        conn = ModelUtil.getDSConnection();
											cs = conn.prepareCall("{? = call EPISVOC.GN_BILL_NO_GEN_FN(?,?)}");
											cs.registerOutParameter(1,Types.VARCHAR);
											cs.setString(2,sufix);
											cs.setTimestamp(3, new Timestamp( new java.util.Date().getTime()));
											cs.execute();
											sr1 = cs.getString(1);
											
											cs1 = conn.prepareCall("{? = call EPISVOC.GN_REFUND_NO_VAL_CHECK_FN(?,?)}");
											cs1.registerOutParameter(1,Types.VARCHAR);
											cs1.setString(2,endorsementNo);
											cs1.setString(3,glNumber);
											cs1.execute();			
											sr2 = cs1.getString(1);
											refundNo = sr2.split(",")[0];
											
//											 for(int j=0;j<allBillGenEBeanObjects.size();j++)
//										        {
											        BillGenEBean billGenEBean = allBillGenEBeanObjects;
										        	billGenEBean.setBill_no(sr1);
										        	
										        	if(refundNo.equalsIgnoreCase("x"))
										        	{
										        		billGenEBean.setRefund_no("");
										        	}else{
										        		billGenEBean.setRefund_no(refundNo);
										        	}
										        	
										        	billGenEBean.setBill_dt(new Date());
													billGenEBean.setCreated_by(user);
													billGenEBean.setCreated_on(new Date());
													em.merge(billGenEBean);
													em.flush(); 
										        	
//										        }
											
											
											ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET BILL_NO=?,REF_REFUND_NO =?,REF_REFUND_DATE =?,CREATED_BY=?,CREATED_ON=?  WHERE REF_ENDORSEMENT_NO=?");
											ps.setString(1,sr1);
											ps.setString(2,refundNo);
											ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
											ps.setString(4,user);
											ps.setTimestamp(5,new Timestamp(new java.util.Date().getTime()));
											ps.setString(6, endorsementNo);
											ps.execute();
											
											
//											cs2 = conn.prepareCall("{call EPISVOC.VS_STAMP_CHARGE_POST_PROC(?,?,?,?,?,?)}");
//											cs2.setString(1,endorsementNo);
//											cs2.setString(2,refundNo);
//											cs2.setTimestamp(3, new Timestamp( new java.util.Date().getTime()));
//											cs2.setString(4,user);
//											cs2.setTimestamp(5, new Timestamp( new java.util.Date().getTime()));
//											cs2.setString(6,sr1);
//											cs2.execute();
											
											
											
											counterPaymentEBean = ((ArrayList<CounterPaymentEBean>)getRecordsForEdi(refundNo)).get(0);
											
											Object[] returnMsg = (Object[])this.generateEDIFileForCTypeRec(counterPaymentEBean);
											if((String)returnMsg[0]=="success")
											{ 
												ediFileName = (String)returnMsg[1];
											}else{
												return new Object[] { "err","Error has occured"};
											}
							
	                                   }catch(Exception ex){
	                             	   try {
												conn.close();
												cs.close();
												ps.close();
											} catch (Exception e) {
												// TODO Auto-generated catch block
												e.printStackTrace();
											}
										ex.printStackTrace();
										return new Object[] { "err", ex.getMessage() };
	                                }finally{
											try {
												conn.close();
											} catch (SQLException e) {
												// TODO Auto-generated catch block
												e.printStackTrace();
											}
										}
	                                
	                             wholeReturnString.append("<tr><td class=pageSuccMsg>") ;
	   							 wholeReturnString.append(" Endorsement No : <b><font color=\"blue\">"+endorsementNo+"</font></b>");
	   							 wholeReturnString.append(" Bill No : <b><font color=\"blue\">"+sr1+"</font></b>");
	   							 wholeReturnString.append(" Refund No : <b><font color=\"blue\">"+refundNo+"</font></b>");
	   							 wholeReturnString.append(" EDI File Name : <b><font color=\"blue\">"+ediFileName+"</font></b>");
	   							 wholeReturnString.append("</td></tr>") ;
//	                          }
								 
							}// End of Loop No-1
							wholeReturnString.append("</table>") ;
							return new Object[] { "success", wholeReturnString.toString() };

	}

		
		/*****************************************************  Added by Sumoy *******/
		
		//*****************************************************************************************
		public Object processAllBillForXCases(ArrayList endorsementList,String user)
	    {
			                BillGenEBean allBillGenEBeanObjects =  new BillGenEBean();
			                CounterPaymentEBean counterPaymentEBean = new CounterPaymentEBean() ;
							Connection conn = null;
							CallableStatement cs = null;
							CallableStatement cs1 = null;
							CallableStatement cs2 = null;
							PreparedStatement ps =null;
							String sr1 = "";
							String sr2 = "";
							String ediFileName="";
							String refundNo = "";
							StringBuffer wholeReturnString = new StringBuffer();
							wholeReturnString.append("<table>") ;
							for(int i=0;i<endorsementList.size();i++)  // Loop No-1
							{
								 String endorsementNo = (String)endorsementList.get(i);
								 String glNumber ="x";   // Set garbage value in GL code to call Refund Number Generation Function
//								 if(!endorsementNo.substring(11).equals("WRE"))
//	                              {
									 
									 Object object = new String[]{endorsementNo};
//									 allBillGenEBeanObjects  = (ArrayList<BillGenEBean>)getBillGenEBeanObject(object);
									 allBillGenEBeanObjects = (BillGenEBean)getBillGenEBeanObject(object);
									 String sufix = "CHD";//endorsementNo.substring(11);
									 
	                                try{
	                             	        conn = ModelUtil.getDSConnection();
											cs = conn.prepareCall("{? = call EPISVOC.GN_BILL_NO_GEN_FN(?,?)}");
											cs.registerOutParameter(1,Types.VARCHAR);
											cs.setString(2,sufix);
											cs.setTimestamp(3, new Timestamp( new java.util.Date().getTime()));
											cs.execute();
											sr1 = cs.getString(1);
											
											cs1 = conn.prepareCall("{? = call EPISVOC.GN_REFUND_NO_VAL_CHECK_FN(?,?)}");
											cs1.registerOutParameter(1,Types.VARCHAR);
											cs1.setString(2,endorsementNo);
											cs1.setString(3,glNumber);
											cs1.execute();			
											sr2 = cs1.getString(1);
											refundNo = sr2.split(",")[0];
											
//											 for(int j=0;j<allBillGenEBeanObjects.size();j++)
//										        {
											        BillGenEBean billGenEBean = allBillGenEBeanObjects;
										        	billGenEBean.setBill_no(sr1);
										        	
										        	if(refundNo.equalsIgnoreCase("X") || refundNo.equalsIgnoreCase("N") )
										        	{
										        		billGenEBean.setRefund_no("");
										        	}else{
										        		billGenEBean.setRefund_no(refundNo);
										        	}
										        	
										        	billGenEBean.setBill_dt(new Date());
													billGenEBean.setCreated_by(user);
													billGenEBean.setCreated_on(new Date());
													em.merge(billGenEBean);
													em.flush(); 
										        	
//										        }
											
											
											ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET BILL_NO=?,REF_REFUND_NO =?,REF_REFUND_DATE =?,CREATED_BY=?,CREATED_ON=?  WHERE REF_ENDORSEMENT_NO=?");
											ps.setString(1,sr1);
											ps.setString(2,refundNo);
											ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
											ps.setString(4,user);
											ps.setTimestamp(5,new Timestamp(new java.util.Date().getTime()));
											ps.setString(6, endorsementNo);
											ps.execute();
											
											
//																					
											
										//	counterPaymentEBean = ((ArrayList<CounterPaymentEBean>)getRecordsForEdi(refundNo)).get(0);
											
										//	Object[] returnMsg = (Object[])this.generateEDIFileForCTypeRec(counterPaymentEBean);
										/*	if((String)returnMsg[0]=="success")
											{ 
												ediFileName = (String)returnMsg[1];
											}else{
												return new Object[] { "err","Error has occured"};
											}*/
							
	                                   }catch(Exception ex){
	                             	   try {
												conn.close();
												cs.close();
												ps.close();
											} catch (Exception e) {
												// TODO Auto-generated catch block
												e.printStackTrace();
											}
										ex.printStackTrace();
										return new Object[] { "err", ex.getMessage() };
	                                }finally{
											try {
												conn.close();
											} catch (SQLException e) {
												// TODO Auto-generated catch block
												e.printStackTrace();
											}
										}
	                                
	                             wholeReturnString.append("<tr><td class=pageSuccMsg>") ;
	   							 wholeReturnString.append(" Endorsement No : <b><font color=\"blue\">"+endorsementNo+"</font></b>");
	   							 wholeReturnString.append(" Bill No : <b><font color=\"blue\">"+sr1+"</font></b>");
	   							 wholeReturnString.append(" Refund No : <b><font color=\"blue\">"+refundNo+"</font></b>");
	   							 wholeReturnString.append(" EDI File Name : <b><font color=\"blue\">"+ediFileName+"</font></b>");
	   							 wholeReturnString.append("</td></tr>") ;
//	                          }
								 
							}// End of Loop No-1
							wholeReturnString.append("</table>") ;
							return new Object[] { "success", wholeReturnString.toString() };

	}
/************************  End by Sumoy *****/
		
		
		
		//****************************************************************************
		 public String getMessage(String vslNo)
		  {
			 String sql = " SELECT DISTINCT "+
		                  " VESSEL_NO,AGENT_CUSTOMER_NAME,BILL_NO,REF_REFUND_NO,REF_ENDORSEMENT_NO,MSG_FILE_NAME "+
		                  " FROM GN_TH_INVOICE WHERE VESSEL_NO ='"+vslNo+"'"+
		                  " AND SUBSTR(REF_ENDORSEMENT_NO,-4) IN ('CHDE') "+
		                  " AND TYPE_OF_TRANSACTION = 'E' "; 
			 
			 StringBuffer wholeReturnString = new StringBuffer();
			 wholeReturnString.append("<table>") ;
			 
			 Query query=em.createNativeQuery(sql);
			 ArrayList result=(ArrayList) query.getResultList();
			 
			 for(int i=0;i<result.size();i++)
			 {
				 wholeReturnString.append("<tr>");
				 Object[] row = (Object[])result.get(i);
				 wholeReturnString.append("<td>Agent Name: <font color=\"blue\">"+(String)row[1]+"</font> Endorsement No: <font color=\"blue\">"+(String)row[4]+"</font>  Bill Number:<font color=\"blue\">"+(String)row[2]+"</font>  ");
				 if((String)row[3]!=null) wholeReturnString.append("Refund Number:<font color=\"blue\">"+(String)row[3]+"</font> ");
				 if((String)row[5]!=null && (String)row[3]!=null) wholeReturnString.append("EDI File Name:<font color=\"blue\">"+(String)row[5]+"</font>  ");
				 wholeReturnString.append("</td></tr>");
			 }
			 wholeReturnString.append("</table>");   	 
			 return wholeReturnString.toString();
		  }		
	
}
