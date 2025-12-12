package model.finance.transaction.vesselBillGeneration;


import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.wink.common.internal.providers.entity.StreamingOutputProvider;

import model.finance.transaction.billGeneration.BillGenEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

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
import java.util.List;

/**
 * Session Bean implementation class VesselBillGenSBean
 */
@Stateless
public class VesselBillGenSBean implements VesselBillGenSBeanRemote, VesselBillGenSBeanLocal {
	
	 @PersistenceContext
	 EntityManager em;

    /**
     * Default constructor. 
     */
    public VesselBillGenSBean() {
        // TODO Auto-generated constructor stub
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
			
							ArrayList<BillGenEBean> allBillGenEBeanObjects =  new ArrayList<BillGenEBean>();
					
					
							String[] ob = (String[])obj;

							String selectedEndorsementNumbersWithAgentcodeAndGLCode = (String) ob[0];
							String selectedEndorsementFromShowPage = (String) ob[2];
							System.out.println("SELECTED Endorsements -->"+selectedEndorsementFromShowPage);
							String user = (String) ob[1] ;
							System.out.println("selectedEndorsementNumbersWithAgentcodeAndGLCode: " + selectedEndorsementNumbersWithAgentcodeAndGLCode);
							
							Hashtable<String,ArrayList<String[]>> agentTable = new Hashtable<String,ArrayList<String[]>>();
							ArrayList<String> agentIdList = new ArrayList<String>();
							Connection conn = null;
							CallableStatement cs = null;
							CallableStatement cs1 = null;
							CallableStatement cs2 = null;
							CallableStatement cs3 = null;
							String sr1 = "";
							String sr2 = "";
							String sr3 = "";
							String billNoForWRE ="";
							String OldbillNoForWRE="";
							//	String billNoForOtherEndorsement="";
							String oldBillNoForOtherEndorsement="";
							String billNoForOtherEndorsement ="";
							String endorsementNoForOther="";
							String oldEndorsementNoForOther="";
							String oldRefundNoforOther = "";
							String refundNoforOther = "";
							StringBuffer wholeReturnString = new StringBuffer();
							wholeReturnString.append("<table>") ;

							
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
								
								 

								 ArrayList<String> endNo = new  ArrayList<String>();
								 for(int l=0;l<endWithOther.size();l++) //Loop No -3
								 {
									
									 String endorsementNo = (String)endWithOther.get(l)[0];
									 String glNumber = (String)endWithOther.get(l)[2];
									 
									 BillGenEBean billGenEBean = new BillGenEBean();
									 Object object = new String[]{endorsementNo,glNumber};
									 
									 billGenEBean = (BillGenEBean)getBillGenEBeanObject(object);
									   try    {
											    conn = ModelUtil.getDSConnection();
										   	    String sufix = endorsementNo.substring(11);
												cs = conn.prepareCall("{? = call EPISVOC.VS_BILL_NO_GEN_FN(?,?)}");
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
												
											//  System.out.println("------------------------------------->start"+ l);	
											
												if(endorsementNo.equals(oldEndorsementNoForOther))	
													{
															if(oldRefundNoforOther ==null || oldRefundNoforOther.equals(""))
															{
																if(sr2.split(",")[1].equals("0") || sr2.split(",")[0].equalsIgnoreCase("x")  ){
																//	System.out.println(" Endorsement numbers are equal. Old refund number is null . Generated refund no set to NULL . loop no "+l);
																	billGenEBean.setRefund_no(null);
																}else{
																//	System.out.println("Endorsement numbers are equal. Old refund is null . Loop No "+l+" New and assigned refund number :"+sr2.split(",")[0]);
																	billGenEBean.setRefund_no(sr2.split(",")[0]);
																	oldRefundNoforOther = billGenEBean.getRefund_no();
																	
																}
															}
															else{
																refundNoforOther = sr2.split(",")[0];
																if(refundNoforOther.equals("N")){
																//	System.out.println(" Endorsement numbers are equal. Old refund number is not null . Generated and assigned refund no set to NULL . loop no "+l);
																	billGenEBean.setRefund_no(null);
																
																}else{
																//	System.out.println(" endorsement numbers are equal .Old refund number is not null.Assigned Value is  "+oldRefundNoforOther +" Loop No is "+l);
																	billGenEBean.setRefund_no(oldRefundNoforOther);
																	oldRefundNoforOther = billGenEBean.getRefund_no();
																}
															}
													}else{
														if(sr2.split(",")[1].equals("0") || sr2.split(",")[0].equalsIgnoreCase("x")){
														//	System.out.println(" Endorsement numbers are NOT equal .Old Refund Number "+oldRefundNoforOther +" Loop number  "+l+". New Refund Number "+sr2.split(",")[0] );
															billGenEBean.setRefund_no(null);
															oldRefundNoforOther ="";
														}else{
														//	System.out.println(" Endorsement numbers are NOT equal .Old Refund Number "+oldRefundNoforOther +" Loop number "+l+". New Refund Number "+sr2.split(",")[0] );
															billGenEBean.setRefund_no(sr2.split(",")[0]);
															oldRefundNoforOther =sr2.split(",")[0];
														}
														//oldRefundNoforOther =sr2.split(",")[0];
														
														if(billGenEBean.getRefund_no() != null )
														{
															cs2 = conn.prepareCall("{call EPISVOC.VS_STAMP_CHARGE_POST_PROC(?,?,?,?,?,?)}");
															cs2.setString(1,billGenEBean.getEnd_no());
															cs2.setString(2,billGenEBean.getRefund_no());
															cs2.setTimestamp(3, new Timestamp( new java.util.Date().getTime()));
															cs2.setString(4,user);
															cs2.setTimestamp(5, new Timestamp( new java.util.Date().getTime()));
															cs2.setString(6,billGenEBean.getBill_no());
															cs2.execute();
															
														}	
														
													}
											
												oldEndorsementNoForOther = endorsementNo;
												oldBillNoForOtherEndorsement = billGenEBean.getBill_no();
												em.merge(billGenEBean);
												em.flush(); 
												
												endNo.add(endorsementNo);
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
										}finally{
											try {
												conn.close();
											} catch (SQLException e) {
												// TODO Auto-generated catch block
												e.printStackTrace();
											}
										}
											
								 } 	 // End of Loop No -3
								 
								 
								 
							}// End of Loop No-1
							
						/*
						 *  ******************   End ***********************	
						 */
							try {
								
								Object[] returnMsg = (Object[])this.generationOfEDIMsg(allBillGenEBeanObjects);
								
								System.out.println("In Normal cases ###"+(String)returnMsg[1]);
								
								if((String)returnMsg[0]=="success")
								{
									return new Object[] { "success",(String)returnMsg[1]};
								}
								else{
								
									return new Object[] { "err","Could Not Complete Task.. Please Check Agent Bank account again"};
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
//*****************************************************************************************
	public Object processAllBillForDCases(ArrayList endorsementList,String user)
	       {
			
							ArrayList<BillGenEBean> allBillGenEBeanObjects =  new ArrayList<BillGenEBean>();
							Connection conn = null;
							CallableStatement cs = null;
							PreparedStatement ps =null;
							String sr1 = "";
							StringBuffer wholeReturnString = new StringBuffer();
							wholeReturnString.append("<table>") ;
							for(int i=0;i<endorsementList.size();i++)  // Loop No-1
							{
								 String endorsementNo = (String)endorsementList.get(i);
								 if(!endorsementNo.substring(11).equals("WRE"))
                                 {
									 
									// BillGenEBean billGenEBean = new BillGenEBean();
									 Object object = new String[]{endorsementNo};
									 
									 allBillGenEBeanObjects  = (ArrayList<BillGenEBean>)getBillGenEBeanObjectForOthers(object);
									 
									 
                                       try{
                                    	    conn = ModelUtil.getDSConnection();
									   	    String sufix = endorsementNo.substring(11);
											cs = conn.prepareCall("{? = call EPISVOC.VS_BILL_NO_GEN_FN(?,?)}");
											cs.registerOutParameter(1,Types.VARCHAR);
											cs.setString(2,sufix);
											cs.setTimestamp(3, new Timestamp( new java.util.Date().getTime()));
											cs.execute();
											sr1 = cs.getString(1);
											
									        for(int j=0;j<allBillGenEBeanObjects.size();j++)
									        {
									        	BillGenEBean billGenEBean = allBillGenEBeanObjects.get(j);
									        	billGenEBean.setBill_no(sr1);
									        	billGenEBean.setBill_dt(new Date());
												billGenEBean.setCreated_by(user);
												billGenEBean.setCreated_on(new Date());
												em.merge(billGenEBean);
												em.flush(); 
									        	
									        }
											
											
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
                                 }
								 
								 wholeReturnString.append("<tr><td class=pageSuccMsg>") ;
								 wholeReturnString.append(" Endorsement No : <b><font color=\"blue\">"+endorsementNo+"</font></b>");
								 wholeReturnString.append(" Bill No : <b><font color=\"blue\">"+sr1+"</font></b>");
								 wholeReturnString.append("</td></tr>") ;
								 
							}// End of Loop No-1
							wholeReturnString.append("</table>") ;
			
							return new Object[] { "success", wholeReturnString.toString() };

	}
//*****************************************************************************************
	public Object processAllBillForCCases(ArrayList endorsementList,String user)
    {
						ArrayList<BillGenEBean> allBillGenEBeanObjects =  new ArrayList<BillGenEBean>();
		                CounterPaymentEBean counterPaymentEBean = new CounterPaymentEBean() ;
						Connection conn = null;
						CallableStatement cs = null;
						CallableStatement cs1 = null;
						CallableStatement cs2 = null;
						PreparedStatement ps =null;
						PreparedStatement ps1 =null;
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
							 if(!endorsementNo.substring(11).equals("WRE"))
                              {
								 
								 Object object = new String[]{endorsementNo};
								 allBillGenEBeanObjects  = (ArrayList<BillGenEBean>)getBillGenEBeanObjectForOthers(object);

								 
                                try{
                             	        conn = ModelUtil.getDSConnection();
								   	    String sufix = endorsementNo.substring(11);
										cs = conn.prepareCall("{? = call EPISVOC.VS_BILL_NO_GEN_FN(?,?)}");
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
										
										 for(int j=0;j<allBillGenEBeanObjects.size();j++)
									        {
									        	BillGenEBean billGenEBean = allBillGenEBeanObjects.get(j);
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
									        	
									        }
										
										
										ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET BILL_NO=?,REF_REFUND_NO =?,REF_REFUND_DATE =?,CREATED_BY=?,CREATED_ON=?  WHERE REF_ENDORSEMENT_NO=?");
										ps.setString(1,sr1);
										ps.setString(2,refundNo);
										ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
										ps.setString(4,user);
										ps.setTimestamp(5,new Timestamp(new java.util.Date().getTime()));
										ps.setString(6, endorsementNo);
										ps.execute();
										
										if(refundNo.equals("") || refundNo==null)
										{
											ps1 = conn.prepareStatement("UPDATE GN_TH_INVOICE SET REF_REFUND_DATE =NULL  WHERE REF_REFUND_NO IS NULL ");
											ps1.execute();
										}
										
										cs2 = conn.prepareCall("{call EPISVOC.VS_STAMP_CHARGE_POST_PROC(?,?,?,?,?,?)}");
										cs2.setString(1,endorsementNo);
										cs2.setString(2,refundNo);
										cs2.setTimestamp(3, new Timestamp( new java.util.Date().getTime()));
										cs2.setString(4,user);
										cs2.setTimestamp(5, new Timestamp( new java.util.Date().getTime()));
										cs2.setString(6,sr1);
										cs2.execute();
										
										
										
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
                          }
							 
						}// End of Loop No-1
						wholeReturnString.append("</table>") ;
						return new Object[] { "success", wholeReturnString.toString() };

}
//*****************************************************************************************    
    public Object getEndorsementWithGL(String id,String vslno,String chargesType,String endorsementNo)
	{
		 String sqlString = "";
		 String p_vsl_no ="";
		 String p_agent_id="";
		 String[] endorsements = endorsementNo.split(",");
		 StringBuffer sb = new StringBuffer();
		 String finalEndorsementParam ="";
		 
		 for(int i=0;i<endorsements.length;i++)
		 	{
			   sb.append(",'"+endorsements[i]+"'");
		 	}
		 
		 finalEndorsementParam = sb.toString().substring(1);
	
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
			//	" and (select UPPER(GN_ASS_PAY_CHECK_FN(X.REF_ENDORSEMENT_NO)) from dual) = 'PAYMENT DONE' "+
				" and (X.VESSEL_NO = NVL("+p_vsl_no+",X.VESSEL_NO)  OR X.VESSEL_NO IS NULL)"+
				" and X.AGENT_CUSTOMER_ID =NVL("+p_agent_id+",X.AGENT_CUSTOMER_ID)"+
				" and substr(REF_ENDORSEMENT_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE','MSE')"+
			//	" and REF_ENDORSEMENT_NO = '"+endorsementNo+"' "+
				" and REF_ENDORSEMENT_NO in ("+finalEndorsementParam+")"+
			    " and REF_ENDORSEMENT_NO not in (select END_NO FROM VS_T_ADJUSTMENT_CFS_END) "+
				" group by X.TRANSACTION_NO, X.VESSEL_NO, X.REF_ENDORSEMENT_NO,X.AGENT_CUSTOMER_ID, "+ 
				" Y.VESSEL_NAME,Z.AGENT_NM,nvl(X.REF_REFUND_TOT_AMT,0),X.GL_CODE  order by AGENT_NM" ;
		
		 
	
		 
		 
		System.out.println(" GENERATED QUERY :"+q1);
	    Query query=em.createNativeQuery(q1);
	    ArrayList result=(ArrayList) query.getResultList();
	 
		 
		return result;
	}
    
    private Object getBillGenEBeanObject(Object obj)
	{
		String[] ob = (String[])obj;
		String endorsementNo = (String)ob[0];
		String glNumber = (String)ob[1];
	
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
				" and X.REF_ENDORSEMENT_NO ='"+endorsementNo+"' and X.GL_CODE='"+glNumber+"'"+
				" group by X.TRANSACTION_NO, X.VESSEL_NO, X.REF_ENDORSEMENT_NO,X.AGENT_CUSTOMER_ID, "+ 
				" Y.VESSEL_NAME,Z.AGENT_NM" ;
	
	//	System.out.println("query --->"+q1);	
		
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
    
    
    //*************************************************************************************************
    
    private Object getBillGenEBeanObjectForOthers(Object obj)
   	{
   		String[] ob = (String[])obj;
   		String endorsementNo = (String)ob[0];
   	//	String glNumber = (String)ob[1];
   	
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
   				" and X.REF_ENDORSEMENT_NO ='"+endorsementNo+"' "+// and X.GL_CODE='"+glNumber+"'"+
   				" group by X.TRANSACTION_NO, X.VESSEL_NO, X.REF_ENDORSEMENT_NO,X.AGENT_CUSTOMER_ID, "+ 
   				" Y.VESSEL_NAME,Z.AGENT_NM" ;
   	
   	//	System.out.println("query --->"+q1);	
   		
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
   		
   		return resultList;
   	}
       
    //*************************************************************************************************
    
    
    @Override
	public Object generationOfEDIMsg(Object obj) {
		 
		ArrayList<BillGenEBean> billGenEBeanList = (ArrayList<BillGenEBean>)obj ;
		ArrayList<BillGenEBean> billGenEBeanWithRefundNumberList = new ArrayList<BillGenEBean>() ;
		ArrayList<BillGenEBean> billGenEBeanWithOutRefundNumberList = new ArrayList<BillGenEBean>() ;
		
		ArrayList<CounterPaymentEBean> counterPaymentEBeanList = new ArrayList<CounterPaymentEBean>() ;
		ArrayList<CounterPaymentEBean> counterPaymentEBeanWithRefundNumberList = new ArrayList<CounterPaymentEBean>() ;
	    StringBuffer generatedEDIFileNames = new StringBuffer();
	  //  StringBuffer wholeReturnString = new StringBuffer();
	    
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
			   
			  /* wholeReturnString.append("<table>") ;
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
					 
					}*/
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
						String finalFilename = null;
						if(Integer.parseInt(counterPaymentEBean.getRef_refund_tot_amt()) >= 50)
							{
							  
							Object retObj = this.returnEDIMsgStringForCommomEDI(counterPaymentEBean);
							String msg = retObj.toString();
							String filename = msg.substring(17, 25);
							String bankFolder = msg.substring(17, 20);
							String dirName = EjbProperties
									.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR);
							String finalDir = dirName+"/"+bankFolder ;
							finalFilename = filename + ".crn";
							File dir = new File(finalDir);
							if (dir.exists()) {
								System.out.println("Directory already exists");
			
							} else {
								System.out.println("New Directory creation");
								dir.mkdirs();
							}
							File actualFile = new File(dir, finalFilename);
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
							
						}
						
				generatedEDIFileNames = generatedEDIFileNames.append(finalFilename) ;
				counterPaymentEBean.setMsg_file_name(finalFilename);
			}
			return new String[] { "success","Generated Successfully"};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new Object[] { "err", e.getMessage() };
		}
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
	public Object getRecordsForEdi(String refundNo) {
	
		
		   String q = "select BILL_NO,REF_ENDORSEMENT_NO,AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME, "+
        		   " BANK_AC_NO,BANK_ACCOUNT_TYPE, PORTS_BANK_AC_NO ,BANK_NAME,VESSEL_NO, VESSEL_NAME, " +
        		   " REF_REFUND_NO,TO_DATE(REF_REFUND_DATE,'DD/MM/RRRR HH24:MI') REF_REFUND_DATE, " +
        		   " substr(REF_ENDORSEMENT_NO, -3,2)||'R' service," +
           /**** Start ************** Stump Charges as well as adjustment Refund case has been incorporated ***********/
        		  // " sum(REF_REFUND_TOT_AMT) "+           // old code
        		   " sum(nvl(REF_REFUND_TOT_AMT,0)-nvl(REF_ASSESS_TOT_AMT,0)) REF_REFUND_TOT_AMT "+
           /**** End ************** Stump Charges as well as adjustment Refund case has been incorporated ***********/
        		   " from gn_th_invoice "+
        		   " where REF_REFUND_NO is not null and REF_ENDORSEMENT_NO is not null "+
        		   "  and REF_REFUND_NO = '"+refundNo+"'"+
        		   " and REF_REFUND_NO not in (select REF_NO from GN_T_EDI_MSG) "+
        		   " group by BILL_NO,REF_ENDORSEMENT_NO,AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME, "+ 
        		   " BANK_AC_NO,BANK_ACCOUNT_TYPE, PORTS_BANK_AC_NO ,BANK_NAME,VESSEL_NO, VESSEL_NAME, REF_REFUND_NO," +
        		   " TO_DATE(REF_REFUND_DATE,'DD/MM/RRRR HH24:MI') ,substr(REF_ENDORSEMENT_NO, -3,2)||'R'";

		    Query query=em.createNativeQuery(q);
		    
		    ArrayList result=(ArrayList) query.getResultList();
			
		    ArrayList<CounterPaymentEBean> resultList =new ArrayList<CounterPaymentEBean>(); 
		   
		    for(int i=0;i<result.size();i++){
				
		    	CounterPaymentEBean counterPaymentEBean = new CounterPaymentEBean();
		    	counterPaymentEBean=(CounterPaymentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])result.get(i),
						new String[]{"bill_no","ref_endorsement_no","agent_category","agent_customer_id","agent_customer_name","bank_ac_no","bank_account_type","ports_bank_ac_no","bank_name","vessel_no","vessel_name",
						"ref_refund_no","ref_refund_date","serviceType","ref_refund_tot_amt"},CounterPaymentEBean.class.getName());
				resultList.add(counterPaymentEBean);
			}
			
			return resultList;
	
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
			CallableStatement cs2 = null;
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
				 *  Added By : Debjit Moitra
				 *  Date     : 03/07/2013
				 *  This code block check whether there is a Resultant Refund OR Resultant Additional payment against this particular Endorsement No.
				 *  In Case of Resultant Refund "C" will be returned by the function
				 *  In case of Additional Payment "D" will be returned by the function
				 */
				cs1 = conn.prepareCall("{? = call EPISVOC.VS_CFS_END_ADJUST_DBN_CRN_FUNC(?)}");
				cs1.registerOutParameter(1,Types.VARCHAR);
			    cs1.setString(2, counterPaymentEBean.getRef_endorsement_no());
				cs1.execute();			
				dbnOrCrn = cs1.getString(1);
				
				if(dbnOrCrn.equalsIgnoreCase("C"))
				{
					cs2 = conn.prepareCall("{? = call EPISVOC.VS_CFS_END_ADJUST_AMT_FUNC(?)}");
					cs2.registerOutParameter(1,Types.VARCHAR);
				    cs2.setString(2, counterPaymentEBean.getRef_endorsement_no());
					cs2.execute();			
					resultantAmount = cs2.getString(1);
				}
				
				
				
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
	   			try {
	   				cs.close();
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
			String refund_date_s = s1.format(counterPaymentEBean.getRef_refund_date()) ;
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
		//	if(dbnOrCrn.equalsIgnoreCase("C"))
		//	{
		//		amount.append(df.format(Double.parseDouble(resultantAmount)));
		//	}else{
				amount.append(df.format(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt())));	
		//	}
			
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

	
		
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		
		return finalValueString;

	}
	
	public Object createTableWithEndorseData(String id,String vslno,String chargesType)
	{
		 String sqlString = "";
		 String p_vsl_no ="";
		 String p_agent_id="";
		 String p_vesselChargesType="'PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE'";
	
		 if(id.equals("")){p_agent_id=null;}else{p_agent_id = "'"+id+"'"; }
		 if(vslno.equals("")){p_vsl_no=null;}else{p_vsl_no = "'"+vslno+"'";}

		 
		 String q1 =" select REF_ENDORSEMENT_NO,VESSEL_NO,VESSEL_NAME, AGENT_CUSTOMER_ID, "+
				 	" AGENT_NM,to_char(tot_amt,'9,99,99,990.99') tot_amt,to_char(service_amt,'9,99,99,990.99')  service_amt, "+ 
				 	" to_char(dl_amt,'9,99,99,990.99')  dl_amt,to_char(crane_amt,'9,99,99,990.99') crane_amt,to_char(st,'9,99,99,990.99') st, "+ 
				 	" to_char(edu_cess,'9,99,99,990.99') edu_cess,to_char(h_edu_cess,'9,99,99,990.99')  h_edu_cess, "+  
				 	" to_char(tds,'9,99,99,990.99') tds,to_char(total_refund,'9,99,99,990.99')  total_refund, status "+  
				 	" from "+
				 	"(" +
        			" select X.REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO,X.VESSEL_NO VESSEL_NO,Y.VESSEL_NAME VESSEL_NAME, X.AGENT_CUSTOMER_ID AGENT_CUSTOMER_ID, "+
					" Z.AGENT_NM AGENT_NM,sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+  
					" sum(nvl(SERVICE_AMT,0)) service_amt, sum(nvl(DL_AMT,0)) dl_amt,sum(nvl(CRANE_AMT,0)) "+
					" crane_amt, "+
					" sum(nvl(REF_ACTUAL_ST,0)) st, sum(nvl(REF_ACTUAL_EDU_CESS,0)) edu_cess, "+
					" sum(nvl(REF_ACTUAL_H_EDU_CESS,0)) h_edu_cess, "+
					" sum(nvl(REF_ACTUAL_TDS,0)) tds," +
					" case "+
					" when (select VS_CFS_END_ADJUST_DBN_CRN_FUNC(X.REF_ENDORSEMENT_NO) from dual) = 'C' then "+
					" (select VS_CFS_END_ADJUST_AMT_FUNC(X.REF_ENDORSEMENT_NO) from dual) "+
					" when (select VS_CFS_END_ADJUST_DBN_CRN_FUNC(X.REF_ENDORSEMENT_NO) from dual) = 'D' then "+
					" 0 "+
					" else "+
					" CASE WHEN sum(nvl(X.REF_REFUND_TOT_AMT,0)) > 0 THEN (sum(nvl(X.REF_REFUND_TOT_AMT,0)) - (SELECT GN_STAMP_CHG_CALC_FUNC(X.REF_ENDORSEMENT_NO) FROM DUAL)) "+
					"ELSE sum(nvl(X.REF_REFUND_TOT_AMT,0)) END "+
					" end total_refund, "+
					" (select UPPER(GN_ASS_PAY_CHECK_FN(X.REF_ENDORSEMENT_NO)) from dual) status "+
					" from "+
					" GN_BILL_VW X,VS_VSINFO_ENDR_VW Y,PO_MH_AGENT Z "+
					" where X.AGENT_CUSTOMER_ID = Z.PARTY_CD "+
					" AND X.VESSEL_NO = Y.VESSEL_NO(+) "+
					" and (X.VESSEL_NO = NVL("+p_vsl_no+",X.VESSEL_NO)  OR X.VESSEL_NO IS NULL)"+
					" and X.AGENT_CUSTOMER_ID =NVL("+p_agent_id+",X.AGENT_CUSTOMER_ID)"+
					" and substr(REF_ENDORSEMENT_NO,-3) in ("+p_vesselChargesType+")"+
					" group by X.VESSEL_NO, X.REF_ENDORSEMENT_NO,X.AGENT_CUSTOMER_ID, "+ 
					" Y.VESSEL_NAME,Z.AGENT_NM  order by AGENT_NM )"+ 
		            " UNION "+
					" select REF_ENDORSEMENT_NO,VESSEL_NO,VESSEL_NAME, AGENT_CUSTOMER_ID, "+
				 	" AGENT_NM,to_char(tot_amt,'9,99,99,990.99') tot_amt,to_char(service_amt,'9,99,99,990.99')  service_amt, "+ 
				 	" to_char(dl_amt,'9,99,99,990.99')  dl_amt,to_char(crane_amt,'9,99,99,990.99') crane_amt,to_char(st,'9,99,99,990.99') st, "+ 
				 	" to_char(edu_cess,'9,99,99,990.99') edu_cess,to_char(h_edu_cess,'9,99,99,990.99')  h_edu_cess, "+  
				 	" to_char(tds,'9,99,99,990.99') tds,to_char(total_refund,'9,99,99,990.99')  total_refund, status "+  
				 	" from "+
				 	"(" +
        			" select X.REF_ENDORSEMENT_NO REF_ENDORSEMENT_NO,X.VESSEL_NO VESSEL_NO,Y.VESSEL_NAME VESSEL_NAME, X.AGENT_CUSTOMER_ID AGENT_CUSTOMER_ID, "+
					" Z.AGENT_NM AGENT_NM,sum(nvl(REF_ACTUAL_TOT_AMT,0)) tot_amt, "+  
					" sum(nvl(SERVICE_AMT,0)) service_amt, sum(nvl(DL_AMT,0)) dl_amt,sum(nvl(CRANE_AMT,0)) "+
					" crane_amt, "+
					" sum(nvl(REF_ACTUAL_ST,0)) st, sum(nvl(REF_ACTUAL_EDU_CESS,0)) edu_cess, "+
					" sum(nvl(REF_ACTUAL_H_EDU_CESS,0)) h_edu_cess, "+
					" sum(nvl(REF_ACTUAL_TDS,0)) tds," +
					" case "+
					//" when (select VS_CFS_END_ADJUST_DBN_CRN_FUNC(X.REF_ENDORSEMENT_NO) from dual) = 'C' then "+
					" when VS_CFS_END_ADJUST_DBN_CRN_FUNC(X.REF_ENDORSEMENT_NO)  = 'C' then "+
					//" (select VS_CFS_END_ADJUST_AMT_FUNC(X.REF_ENDORSEMENT_NO) from dual) "+
					" VS_CFS_END_ADJUST_AMT_FUNC(X.REF_ENDORSEMENT_NO)  "+
					//" when (select VS_CFS_END_ADJUST_DBN_CRN_FUNC(X.REF_ENDORSEMENT_NO) from dual) = 'D' then "+
					" when VS_CFS_END_ADJUST_DBN_CRN_FUNC(X.REF_ENDORSEMENT_NO)  = 'D' then "+
					" 0 "+
					" else "+
					" CASE WHEN sum(nvl(X.REF_REFUND_TOT_AMT,0)) > 0 " +
					//"THEN (sum(nvl(X.REF_REFUND_TOT_AMT,0)) - (SELECT GN_STAMP_CHG_CALC_FUNC(X.REF_ENDORSEMENT_NO) FROM DUAL)) "+
					"THEN (sum(nvl(X.REF_REFUND_TOT_AMT,0)) - GN_STAMP_CHG_CALC_FUNC(X.REF_ENDORSEMENT_NO)) "+
					"ELSE sum(nvl(X.REF_REFUND_TOT_AMT,0)) END "+
					" end total_refund, "+
					//" (select UPPER(GN_ASS_PAY_CHECK_FN(X.REF_ENDORSEMENT_NO)) from dual) status "+
					" UPPER(GN_ASS_PAY_CHECK_FN(X.REF_ENDORSEMENT_NO)) status "+
					" from "+
					" GN_BILL_VW X,VS_VSINFO_ENDR_VW Y,PO_MH_AGENT Z "+
					" where X.AGENT_CUSTOMER_ID = Z.PARTY_CD "+
					" AND X.VESSEL_NO = Y.VESSEL_NO(+) "+
					" and (X.VESSEL_NO = NVL("+p_vsl_no+",X.VESSEL_NO)  OR X.VESSEL_NO IS NULL)"+
					" and X.AGENT_CUSTOMER_ID =NVL("+p_agent_id+",X.AGENT_CUSTOMER_ID)"+
					" and substr(REF_ENDORSEMENT_NO,-3) in ('MSE')"+
					" and REF_ENDORSEMENT_NO in (select ENDR_NO from VS_TH_MISC_END where MARINE_TRAFIC_FLAG ='M' and vessel_no = NVL("+p_vsl_no+",VESSEL_NO)) "+
					" group by X.VESSEL_NO, X.REF_ENDORSEMENT_NO,X.AGENT_CUSTOMER_ID, "+ 
					" Y.VESSEL_NAME,Z.AGENT_NM  order by AGENT_NM )";
		            
		 
		System.out.println(" GENERATED QUERY :"+q1);
	    Query query=em.createNativeQuery(q1);
	    ArrayList result=(ArrayList) query.getResultList();
	 
		 
		return result;
	}
    
	
	public Object getEndorseData(String endorsementNo,String glCode)
	{
		
		String endorsementSuffix = endorsementNo.substring(11);
		String queryforShow = null;
		
		
		if(endorsementSuffix.equals("PDE") || endorsementSuffix.equals("PLE") || endorsementSuffix.equals("BHE") || endorsementSuffix.equals("ANE") || endorsementSuffix.equals("LGE") || endorsementSuffix.equals("POE") || endorsementSuffix.equals("TGE") || endorsementSuffix.equals("WTE")  || endorsementSuffix.equals("MSE"))
		{
			
		/*	queryforShow = " SELECT ASS_AMT,ASS_ST,ASS_EDU_CESS,ASS_H_EDU_CESS,ASS_TDS,ASS_TOT_AMT, "+ 
					" case when DBN_CRN_FLAG = 'C' then ACT_AMT when DBN_CRN_FLAG = 'D' then ASS_AMT else ACT_AMT end ACT_AMT, "+  
					" case when DBN_CRN_FLAG = 'C' then ACT_ST when DBN_CRN_FLAG = 'D' then ASS_ST else ACT_ST end ACT_ST, "+ 
					" case when DBN_CRN_FLAG = 'C' then ACT_EDU_CESS when DBN_CRN_FLAG = 'D' then ASS_EDU_CESS else ACT_EDU_CESS end ACT_EDU_CESS, "+ 
					" case when DBN_CRN_FLAG = 'C' then ACT_H_EDU_CESS when DBN_CRN_FLAG = 'D' then ASS_H_EDU_CESS else ACT_H_EDU_CESS end ACT_H_EDU_CESS, "+ 
					" case when DBN_CRN_FLAG = 'C' then ACT_TDS when DBN_CRN_FLAG = 'D' then ASS_TDS else ACT_TDS end ACT_TDS, "+ 
					" case when DBN_CRN_FLAG = 'C' then ACT_TOT_AMT when DBN_CRN_FLAG = 'D' then ASS_TOT_AMT else ACT_TOT_AMT end ACT_TOT_AMT, "+ 
					" case when DBN_CRN_FLAG = 'C' then (select sum(ADJ_CFS_REFUND_AMT) from VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') when DBN_CRN_FLAG = 'D' then 0 else REFUND_AMT end REFUND_AMT, "+    
					" case when DBN_CRN_FLAG = 'C' then (select ADJ_CFS_REFUND_ST_AMT from VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') when DBN_CRN_FLAG = 'D' then 0 else REFUND_ST end REFUND_ST, "+ 
		            " case when DBN_CRN_FLAG = 'C' then (select ADJ_CFS_REFUND_EDU_AMT from VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') when DBN_CRN_FLAG = 'D' then 0 else REFUND_EDU_CESS end REFUND_EDU_CESS, "+ 
		            " case when DBN_CRN_FLAG = 'C' then (select ADJ_CFS_REFUND_HEDU_AMT from VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') when DBN_CRN_FLAG = 'D' then 0 else REFUND_H_EDU_CESS end REFUND_H_EDU_CESS, "+ 
		            " case when DBN_CRN_FLAG = 'C' then (select ADJ_CFS_REFUND_TDS_AMT from VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') when DBN_CRN_FLAG = 'D' then 0 else REFUND_TDS end REFUND_TDS, "+ 
					" case when DBN_CRN_FLAG = 'C' then (select VS_CFS_END_ADJUST_AMT_FUNC('"+endorsementNo+"') from dual) when DBN_CRN_FLAG = 'D' then 0 "+" " +
					" else ( CASE WHEN REFUND_TOT_AMT > 0 THEN (REFUND_TOT_AMT -(SELECT GN_STAMP_CHG_CALC_FUNC('"+endorsementNo+"') FROM DUAL)) ELSE REFUND_TOT_AMT END ) " +
					" end REFUND_TOT_AMT "+  
					" FROM "+ 
					" ( "+ 
					" SELECT X.ASS_AMT,X.ASS_ST,X.ASS_EDU_CESS,X.ASS_H_EDU_CESS,X.ASS_TDS,X.ASS_TOT_AMT, "+  
					" Y.ACT_AMT,Y.ACT_ST,Y.ACT_EDU_CESS,Y.ACT_H_EDU_CESS,Y.ACT_TDS,Y.ACT_TOT_AMT,Y.REFUND_AMT,Y.REFUND_ST, "+ 
					" Y.REFUND_EDU_CESS,Y.REFUND_H_EDU_CESS,Y.REFUND_TDS,Y.REFUND_TOT_AMT,X.DBN_CRN_FLAG "+ 
					" FROM  "+   
					" (SELECT VESSEL_NO,AGENT_CUSTOMER_ID ,SUBSTR('"+endorsementNo+"',-3) TRAN_TYPE, "+  
					" SUM(REF_ASSESS_AMT) ASS_AMT, SUM(REF_ASSESS_ST) ASS_ST,SUM(REF_ASSESS_EDU_CESS) ASS_EDU_CESS,SUM(REF_ASSESS_H_EDU_CESS) ASS_H_EDU_CESS, "+    
					" SUM(REF_ASSESS_TDS) ASS_TDS,SUM(REF_ASSESS_TOT_AMT) ASS_TOT_AMT,  "+ 
					" (select VS_CFS_END_ADJUST_DBN_CRN_FUNC('"+endorsementNo+"') from dual) DBN_CRN_FLAG "+   
					" FROM  GN_TH_INVOICE "+    
					" WHERE VESSEL_NO = (SELECT DISTINCT VESSEL_NO "+  
					                " FROM GN_TH_INVOICE WHERE REF_ENDORSEMENT_NO = '"+endorsementNo+"') "+    
					                " AND AGENT_CUSTOMER_ID = (SELECT DISTINCT AGENT_CUSTOMER_ID  "+ 
					                                        " FROM GN_TH_INVOICE WHERE REF_ENDORSEMENT_NO = '"+endorsementNo+"') "+    
					                                        " AND SUBSTR(REF_CFS_NO,-3) =  "+ 
					                                                        " (SELECT DECODE(SUBSTR('"+endorsementNo+"',-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC'   )  FROM DUAL)  "+   
					                                                        " GROUP BY VESSEL_NO,AGENT_CUSTOMER_ID ,SUBSTR('"+endorsementNo+"',-3)) X, "+    
					" (SELECT VESSEL_NO,AGENT_CUSTOMER_ID ,SUBSTR('"+endorsementNo+"',-3) TRAN_TYPE, "+ 
					" SUM(NVL(REF_ACTUAL_AMT,0)) ACT_AMT,SUM(NVL(REF_ACTUAL_ST,0)) ACT_ST,SUM(NVL(REF_ACTUAL_EDU_CESS,0)) ACT_EDU_CESS, "+  
					" SUM(NVL(REF_ACTUAL_H_EDU_CESS,0)) ACT_H_EDU_CESS,SUM(NVL(REF_ACTUAL_TDS,0)) ACT_TDS,SUM(NVL(REF_ACTUAL_TOT_AMT,0)) ACT_TOT_AMT, "+ 
					" SUM(NVL(REF_REFUND_AMT,0)) REFUND_AMT,SUM(nvl(REF_REFUND_ST,0)) REFUND_ST,SUM(nvl(REF_REFUND_EDU_CESS,0)) REFUND_EDU_CESS, "+ 
					" SUM(nvl(REF_REFUND_H_EDU_CESS,0)) REFUND_H_EDU_CESS,SUM(nvl(REF_REFUND_TDS,0)) REFUND_TDS,SUM(nvl(REF_REFUND_TOT_AMT,0)) REFUND_TOT_AMT "+  
					" FROM  GN_TH_INVOICE "+    
					" WHERE REF_ENDORSEMENT_NO ='"+endorsementNo+"' "+    
					" GROUP BY VESSEL_NO,AGENT_CUSTOMER_ID ,SUBSTR('"+endorsementNo+"',-3)) Y "+    
					" WHERE X.VESSEL_NO = Y.VESSEL_NO "+    
					" AND X.AGENT_CUSTOMER_ID = Y.AGENT_CUSTOMER_ID "+    
					" AND X.TRAN_TYPE = Y.TRAN_TYPE "+ 
					" )"; */

			queryforShow = " SELECT "+
		  						" case when DBN_CRN_FLAG = 'C' then ASS_AMT "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_AMT - REFUND_AMT  "+ 
		  						" else ASS_AMT"+ 
		  						" end ASS_AMT,"+ 
		  						" case when DBN_CRN_FLAG = 'C' then ASS_ST "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_ST - REFUND_ST "+ 
		  						" else ASS_ST "+ 
		  						" end ASS_ST, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then ASS_EDU_CESS "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_EDU_CESS - REFUND_EDU_CESS "+ 
		  						" else ASS_EDU_CESS "+ 
		  						" end ASS_EDU_CESS,"+ 
		  						" case when DBN_CRN_FLAG = 'C' then ASS_H_EDU_CESS "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_H_EDU_CESS - REFUND_H_EDU_CESS "+ 
		  						" else ASS_H_EDU_CESS "+ 
		  						" end ASS_H_EDU_CESS, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then ASS_TDS "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_TDS - REFUND_TDS "+ 
		  						" else ASS_TDS "+ 
		  						" end ASS_TDS, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then ASS_TOT_AMT "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_TOT_AMT - REFUND_TOT_AMT "+ 
		  						" else ASS_TOT_AMT "+ 
		  						" end ASS_TOT_AMT, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then ACT_AMT "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_AMT - REFUND_AMT "+ 
		  						" else ACT_AMT "+ 
		  						" end ACT_AMT, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then ACT_ST "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_ST - REFUND_ST "+ 
		  						" else ACT_ST "+ 
		  						" end ACT_ST, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then ACT_EDU_CESS "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_EDU_CESS - REFUND_EDU_CESS "+ 
		  						" else ACT_EDU_CESS "+ 
		  						" end ACT_EDU_CESS, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then ACT_H_EDU_CESS "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_H_EDU_CESS - REFUND_H_EDU_CESS "+ 
		  						" else ACT_H_EDU_CESS "+ 
		  						" end ACT_H_EDU_CESS, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then ACT_TDS "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_TDS - REFUND_TDS "+ 
		  						" else ACT_TDS "+ 
		  						" end ACT_TDS,"+ 
		  						" case when DBN_CRN_FLAG = 'C' then ACT_TOT_AMT "+ 
		  						" when DBN_CRN_FLAG = 'D' then ASS_TOT_AMT - REFUND_TOT_AMT "+ 
		  						" else ACT_TOT_AMT "+ 
		  						" end ACT_TOT_AMT, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then (select sum(ADJ_CFS_REFUND_AMT) from "+ 
		  						" VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') "+ 
		  						" when DBN_CRN_FLAG = 'D' then 0 "+ 
		  						" else REFUND_AMT  "+ 
		  						" end REFUND_AMT, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then (select ADJ_CFS_REFUND_ST_AMT from "+ 
		  						" VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') "+ 
		  						" when DBN_CRN_FLAG = 'D' then 0 "+ 
		  						" else REFUND_ST "+ 
		  						" end REFUND_ST, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then (select ADJ_CFS_REFUND_EDU_AMT from "+ 
		  						" VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') "+ 
		  						" when DBN_CRN_FLAG = 'D' then 0 "+ 
		  						" else REFUND_EDU_CESS "+ 
		  						" end REFUND_EDU_CESS, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then (select ADJ_CFS_REFUND_HEDU_AMT from "+ 
		  						" VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') "+ 
		  						" when DBN_CRN_FLAG = 'D' then 0 "+ 
		  						" else REFUND_H_EDU_CESS "+ 
		  						" end REFUND_H_EDU_CESS, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then (select ADJ_CFS_REFUND_TDS_AMT from "+ 
		  						" VS_T_ADJUSTMENT_CFS_END where END_NO = '"+endorsementNo+"' and DBN_CRN_FLAG = 'C') "+ 
		  						" when DBN_CRN_FLAG = 'D' then 0 "+ 
		  						" else REFUND_TDS "+ 
		  						" end REFUND_TDS, "+ 
		  						" case when DBN_CRN_FLAG = 'C' then (select "+ 
		  						" VS_CFS_END_ADJUST_AMT_FUNC('"+endorsementNo+"') from dual) "+ 
		  						" when DBN_CRN_FLAG = 'D' then 0 "+ 
		  						" else ( CASE WHEN REFUND_TOT_AMT > 0 THEN (REFUND_TOT_AMT -(SELECT "+ 
		  						" GN_STAMP_CHG_CALC_FUNC('"+endorsementNo+"') FROM DUAL)) "+ 
		  						" ELSE REFUND_TOT_AMT "+ 
		  						" END ) "+ 
		  						" end REFUND_TOT_AMT "+ 
		  						" FROM "+ 
		  						" ( "+ 
		  						" SELECT X.ASS_AMT,X.ASS_ST,X.ASS_EDU_CESS,X.ASS_H_EDU_CESS,X.ASS_TDS,X.ASS_TOT_AMT, "+ 
		  						" Y.ACT_AMT,Y.ACT_ST,Y.ACT_EDU_CESS,Y.ACT_H_EDU_CESS,Y.ACT_TDS,Y.ACT_TOT_AMT,Y.REFUND_AMT,Y.REFUND_ST,"+ 
		  						" Y.REFUND_EDU_CESS,Y.REFUND_H_EDU_CESS,Y.REFUND_TDS,Y.REFUND_TOT_AMT,X.DBN_CRN_FLAG "+ 
		  						" FROM "+ 
		  						" (SELECT VESSEL_NO,AGENT_CUSTOMER_ID ,SUBSTR('"+endorsementNo+"',-3) TRAN_TYPE, "+ 
		  						" SUM(REF_ASSESS_AMT) ASS_AMT, SUM(REF_ASSESS_ST) ASS_ST,SUM(REF_ASSESS_EDU_CESS)"+ 
		  						" ASS_EDU_CESS,SUM(REF_ASSESS_H_EDU_CESS) ASS_H_EDU_CESS, "+ 
		  						" SUM(REF_ASSESS_TDS) ASS_TDS,SUM(REF_ASSESS_TOT_AMT) ASS_TOT_AMT,  "+ 
		  						" (select VS_CFS_END_ADJUST_DBN_CRN_FUNC('"+endorsementNo+"') from dual) DBN_CRN_FLAG "+ 
		  						" FROM  GN_TH_INVOICE "+ 
		  						" WHERE VESSEL_NO = (SELECT DISTINCT VESSEL_NO "+ 
		  						" FROM GN_TH_INVOICE WHERE REF_ENDORSEMENT_NO = '"+endorsementNo+"') "+ 
		  						" AND AGENT_CUSTOMER_ID = (SELECT DISTINCT AGENT_CUSTOMER_ID  "+ 
		  						" FROM GN_TH_INVOICE WHERE REF_ENDORSEMENT_NO = '"+endorsementNo+"') "+ 
		  						" AND SUBSTR(REF_CFS_NO,-3) = "+ 
		  						" (SELECT  "+ 
		  						" DECODE(SUBSTR('"+endorsementNo+"',-3),'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC' "+ 
		  						" )  FROM DUAL)  "+ 
		  						" GROUP BY VESSEL_NO,AGENT_CUSTOMER_ID ,SUBSTR('"+endorsementNo+"',-3)) X, "+ 
		  						" (SELECT VESSEL_NO,AGENT_CUSTOMER_ID ,SUBSTR('"+endorsementNo+"',-3) TRAN_TYPE,"+ 
		  						" SUM(NVL(REF_ACTUAL_AMT,0)) ACT_AMT,SUM(NVL(REF_ACTUAL_ST,0))"+ 
		  						" ACT_ST,SUM(NVL(REF_ACTUAL_EDU_CESS,0)) ACT_EDU_CESS, "+ 
		  						" SUM(NVL(REF_ACTUAL_H_EDU_CESS,0)) ACT_H_EDU_CESS,SUM(NVL(REF_ACTUAL_TDS,0))"+ 
		  						" ACT_TDS,SUM(NVL(REF_ACTUAL_TOT_AMT,0)) ACT_TOT_AMT, "+ 
		  						" SUM(NVL(REF_REFUND_AMT,0)) REFUND_AMT,SUM(nvl(REF_REFUND_ST,0)) "+ 
		  						" REFUND_ST,SUM(nvl(REF_REFUND_EDU_CESS,0)) REFUND_EDU_CESS, "+ 
		  						" SUM(nvl(REF_REFUND_H_EDU_CESS,0)) REFUND_H_EDU_CESS,SUM(nvl(REF_REFUND_TDS,0))"+ 
		  						" REFUND_TDS,SUM(nvl(REF_REFUND_TOT_AMT,0)) REFUND_TOT_AMT "+ 
		  						" FROM  GN_TH_INVOICE "+ 
		  						" WHERE REF_ENDORSEMENT_NO ='"+endorsementNo+"' "+ 
		  						" GROUP BY VESSEL_NO,AGENT_CUSTOMER_ID ,SUBSTR('"+endorsementNo+"',-3)) Y "+ 
		  						" WHERE X.VESSEL_NO = Y.VESSEL_NO "+ 
		  						"  AND X.AGENT_CUSTOMER_ID = Y.AGENT_CUSTOMER_ID "+ 
		  						"  AND X.TRAN_TYPE = Y.TRAN_TYPE "+ 
		  						"  )";
		}		
		
		
		System.out.println("Q1---->"+queryforShow);	
	    Query query=em.createNativeQuery(queryforShow);
	    ArrayList result=(ArrayList) query.getResultList();
	 
		return result;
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
	public Object lookUpVessel(Object obj) {
		Query query = em.createQuery("SELECT DISTINCT a FROM VesselInfoEndorsementViewEBean a where a.vessel_no IN ( SELECT DISTINCT b.vessel_no FROM CounterPaymentEBean b WHERE b.ref_endorsement_no IS NOT NULL AND b.bill_no IS NULL ) AND nvl(a.zone_id,'ZONE/1')='"+obj.toString()+"' order by a.vessel_no desc ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	/**********************************************************/
	public String lookUPVessel(String[] params) {
		String s1 = "SELECT DISTINCT a.vessel_no,a.vessel_name FROM VesselInfoEndorsementViewEBean a WHERE UPPER(vessel_no) like UPPER(:vessel_no) AND a.vessel_no IN ( SELECT DISTINCT b.vessel_no FROM CounterPaymentEBean b WHERE b.ref_endorsement_no IS NOT NULL AND b.bill_no IS NULL ) and UPPER(zone_id) like UPPER(:zoneid) ORDER BY a.vessel_no DESC" ;
	//	String s="SELECT vessel_name,vessel_no FROM VesselInfoViewEBean where UPPER(vessel_name) like UPPER(:vessel_name) and UPPER(zone_id) like UPPER(:zoneid) ORDER BY vessel_no desc";
		return ModelUtil.getAutoCompleteLOV(em,s1,params);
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
	
	
	public String getBillCheckStatus(String endorsementNo)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		PreparedStatement ps = null;
		String srl = "";

		try {
			cs = conn.prepareCall("{? = call EPISVOC.fin_bill_check_with_endr_fn(?)}");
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
		ArrayList<String> nEbdorsementList = new ArrayList<String>();
		
		
		
		System.out.println(" Number of endorsements :"+endorsements.length);
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		PreparedStatement ps = null;
		String srl = "";

		try {
			
			for(int i=0;i<endorsements.length;i++)
			{
				cs = conn.prepareCall("{? = call EPISVOC.VS_CFS_END_ADJUST_DBN_CRN_FUNC(?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
			    cs.setString(2,endorsements[i]);
				cs.execute();			
				srl = cs.getString(1);
		        if(srl.equalsIgnoreCase("D"))
		         {
		        	dEbdorsementList.add(endorsements[i]);
		         }
		        else{
		        	if(srl.equalsIgnoreCase("C"))
		        	{
		        		cEbdorsementList.add(endorsements[i]);
		        	}else{
		        		nEbdorsementList.add(endorsements[i]); 
		        	}
		        }
			}
			System.out.println(" D Endorsements :"+dEbdorsementList.size());
			System.out.println(" C Endorsements :"+cEbdorsementList.size());
			System.out.println(" Normal Endorsements :"+nEbdorsementList.size());
		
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
		Object obj = new Object[]{dEbdorsementList,cEbdorsementList,nEbdorsementList};
		return obj;
	}
	
//***********************************************************************************************
 public Object generateEDIFileForCTypeRec(CounterPaymentEBean counterPaymentEBean)
	{
		String finalFilename = null;
		if(Integer.parseInt(counterPaymentEBean.getRef_refund_tot_amt()) >= 50)
			{
			  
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
			
		          }
		   return new Object[] {"success",finalFilename};
	
    }
 
//****************************************************************************
 public String getMessage(String vslNo)
  {
	 String sql = " SELECT DISTINCT "+
                  " VESSEL_NO,AGENT_CUSTOMER_NAME,BILL_NO,REF_REFUND_NO,REF_ENDORSEMENT_NO,MSG_FILE_NAME "+
                  " FROM GN_TH_INVOICE WHERE VESSEL_NO ='"+vslNo+"'"+
                  " AND SUBSTR(REF_ENDORSEMENT_NO,-3) IN ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
                  " AND TYPE_OF_TRANSACTION = 'E' "+
                  " UNION "+
                  " SELECT DISTINCT "+
                  " VESSEL_NO,AGENT_CUSTOMER_NAME,BILL_NO,REF_REFUND_NO,REF_ENDORSEMENT_NO,MSG_FILE_NAME "+
                  " FROM GN_TH_INVOICE WHERE VESSEL_NO ='"+vslNo+"'"+
                  " AND SUBSTR(REF_ENDORSEMENT_NO,-3) IN ('MSE') "+
                  " AND REF_ENDORSEMENT_NO IN (SELECT ENDR_NO FROM VS_TH_MISC_END WHERE MARINE_TRAFIC_FLAG = 'M')"+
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
