package model.vessel.transaction.vesselEndorsement;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DateFormat;
//import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;



import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.converters.basic.BooleanConverter;
import com.thoughtworks.xstream.converters.basic.ByteConverter;
import com.thoughtworks.xstream.converters.basic.DateConverter;
import com.thoughtworks.xstream.converters.basic.DoubleConverter;
import com.thoughtworks.xstream.converters.basic.FloatConverter;
import com.thoughtworks.xstream.converters.basic.IntConverter;
import com.thoughtworks.xstream.converters.basic.LongConverter;
import com.thoughtworks.xstream.converters.basic.StringConverter;
import com.thoughtworks.xstream.io.xml.DomDriver;
import com.thoughtworks.xstream.io.xml.XmlFriendlyReplacer;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.assessment.CNFASCDocumentDetailsPojo;
import model.portOperation.transaction.assessment.CNFASCDocumentExchangeDetailsPojo;
import model.portOperation.transaction.assessment.CNFASCDocumentHeaderPojo;
import model.portOperation.transaction.assessment.CNFASCDocumentReferencePojo;
import model.portOperation.transaction.assessment.CNFASCDocumentSummaryPojo;
import model.portOperation.transaction.assessment.ConfirmAsstOfCharges;
import model.portOperation.transaction.assessment.ConfirmationAdvAssChargesHeaderEBean;
import model.portOperation.transaction.assessment.PortAssessmentHeaderPojo;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.vessel.master.rate.LevyRateDetailEBean;
import model.vessel.master.rate.RateEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.termsCondition.TermsConditionEBean;
import model.vessel.transaction.endorsement.EndorsementDtailEBean;
import model.vessel.transaction.vesselAssessment.CNFASCVesselServicePojo;
import model.vessel.transaction.vesselAssessment.VesselAssessmentSaveMessageEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentSaveMessagePK;

/*
 * Session Bean implementation class VesselSailOutSBean
 */

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class VesselEndorsementSBean implements VesselEndorsementSBeanLocal, VesselEndorsementSBeanRemote{

	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTransaction;
    /**
     * Default constructor. 
     */
	
	 public VesselEndorsementSBean() {
	        // TODO Auto-generated constructor stub
	    }
	
	 @SuppressWarnings("unused")
	private String getMaxSerial()
	    {
	    	String result= null;
	    	Query query = em
	    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(BILL_ENDR_NO,INSTR(BILL_ENDR_NO,'/',1,1)+1, "+
	                                   " (INSTR(BILL_ENDR_NO,'/',1,2))-(INSTR(BILL_ENDR_NO,'/',1,1)+1))))+1,4,0) FROM VS_TH_BILL_ENDR" );
	    			//query.setParameter(1, code);
	    			//query.setParameter(2, "N");
	    					
	    			@SuppressWarnings("unchecked")
	    			ArrayList<Object> resultList = (ArrayList<Object>) query
	    					.getResultList();
	    			
	    		if(resultList==null||resultList.size()==0||resultList.get(0)==null||resultList.get(0).equals(""))	
	    		{
	    			result="0001";
	    		}
	    		else
	    		   	 result = resultList.get(0).toString();
	             	
	              
	      
	        return result;
			 
	    }
	 
	 /*********************************************************************
	   	*
	   	* Method Name:			checkMandatorySaveMssg
	   	* Date of Creation:		7-NOV-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To retrieve a Mandatory Services against zone 
	   	*                       and vesel type of particular vessel
	  	*
	   	********************************************************************/	
	    @Override
	    public Object checkMandatorySaveMssg(Object obj) {
	    	// TODO Auto-generated method stub
	    	
	    	Object[] ob =(Object[]) obj;
	    	String vslTypeCd= ob[0].toString();
	    	String zone= ob[1].toString();
	    	String portDues = null;
			String pilotage = null;
		    String berthHire = null;
		    String ret = "failure";
		    
	    	VesselAssessmentSaveMessageEBean dataset = new VesselAssessmentSaveMessageEBean();
	    	dataset = em.find(VesselAssessmentSaveMessageEBean.class,new VesselAssessmentSaveMessagePK(vslTypeCd,zone));
	    	
	    	portDues = dataset.getPort_dues_flag();
	    	pilotage = dataset.getPilotage_flag();
	    	berthHire = dataset.getBerth_hire_flag();
	    	if(dataset!= null)
	    	{
	    		if(portDues.equals(ob[2].toString())&& pilotage.equals(ob[3].toString())&& berthHire.equals(ob[4].toString()))
	        	{
	        		ret="success";
	        	}
	    	}
	    
	    	return ret;
	    }
	    
	    /*********************************************************************
	   	*
	   	* Method Name:			getSevericePlanDetail
	   	* Date of Creation:		7-NOV-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To retreive desire record for this page
	  	*
	   	********************************************************************/
	    @Override
	    public Object getRelatedInfo(Object obj) {
	    	// TODO Auto-generated method stub
	    	Object[] ob =(Object[]) obj;
	    	String vesselno =   ob[0].toString();
	    	String serv_req_id= ob[1].toString();
	    		String sql="SELECT A.COLD_MOVE_FLAG,A.BALLAST_RESHIP_UNSHIP_FLAG "+
						   " FROM VS_TD_SERVICE_PLAN A,VS_TH_SERVICE_PLAN B,VS_M_SERVICES C,VS_M_SERVICETYPE D, "+
						   " VS_VSINFO_VW E"+
						   " WHERE "+
						   " A.CALINV_VCN = B.CALINV_VCN "+
						   " AND C.SERVICE_CD = A.SERVICE_CD "+
						   " AND B.VESSEL_NO = E.VESSEL_NO "+
						   " AND D.SERVICE_TYPE_CD = C.SERVICE_TYPE_CD "+
						   " AND A.SERV_REQ_AMENDMENT_NO = "+
						   " (SELECT  MAX(C.SERV_REQ_AMENDMENT_NO) FROM VS_TD_SERVICE_PLAN C  WHERE C.SERV_REQ_ID = A.SERV_REQ_ID AND C.CALINV_VCN =A.CALINV_VCN) "+
						   " AND B.VESSEL_NO = ?1 "+
						   " and a.SERV_REQ_ID =?2";
	    		Query query = em.createNativeQuery(sql);
	    		query.setParameter(1, vesselno);
	    		query.setParameter(2, serv_req_id);
	    		@SuppressWarnings("unchecked")
	    		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();  
	    	return resultList;
	    }
	    /*********************************************************************
	   	*
	   	* Method Name:			getCounterPaymentEBean
	   	* Date of Creation:		08-OCT-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To retrieve a particular record by primary key
	   	*
	   	********************************************************************/	
	   	   	
//	   	private Object getCounterPaymentEBean(Object obj) {
//	   		// TODO Auto-generated method stub
//	   		
//	   		Object ob[] = (Object [])obj;
//	   		
//	   		System.out.println("ob[0] " + ob[0]);
//	   		System.out.println("ob[1] " + ob[1]);
//	   		
//	   		Query query = em
//					.createQuery(" SELECT cp " 
//							+ " FROM CounterPaymentEBean cp " 
//							+ " WHERE cp.type_of_transaction = ?1 " 
//							+ " AND cp.ref_endorsement_no = ?2 "						
//							+ " AND cp.ref_cfs_no = ?3 "
//							+ " AND cp.ref_cfs_amend_no = ?4 ");
//			
//	   		query.setParameter(1, "E"); // Endorsement Flag
//	   		query.setParameter(2, ob[0].toString()); // Assesment No
//	   		query.setParameter(3, ob[1].toString()); // CFS No
//	   		query.setParameter(4, "0"); // CFS Amend No
//			
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//	     	CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
//			   	
//	   		return counterPaymentEBean;		
//	   	}
		/*********************************************************************
	   	*
	   	* Method Name:			returnEDIMsgForRailway
	   	* Date of Creation:		10-OCT-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To generate the XML String
	   	*
	   	********************************************************************/	
	   	
//		private Object returnEDIMsgForVesselEndorsement(Object obj,String cfsCode) {
//			// TODO Auto-generated method stub
//			CounterPaymentEBean VesselendrEBean = (CounterPaymentEBean)obj;
//			StringBuffer  finalValueString = new StringBuffer();
//			
//			// Start of Message No Preparation:	
//			
//			    Connection conn = ModelUtil.getDSConnection();
//				CallableStatement cs = null;
//				PreparedStatement ps = null;
//				String srl = "";
//
//				try {
//					
//					cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
//					cs.registerOutParameter(1,Types.VARCHAR);
//					cs.setString(2, "DBN");
//					String portBankName=(VesselendrEBean.getPorts_bank_name()).substring(0,3);
//					System.out.println("Output :"+portBankName);
//					cs.setString(3, (VesselendrEBean.getPorts_bank_name()).substring(0,3));
//					cs.execute();			
//					srl = cs.getString(1);
//					
//					ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,SENT_OUT) VALUES (?,?)");
//					ps.setString(1,srl);
//					ps.setDate(2,new java.sql.Date(new java.util.Date().getTime()));
//					ps.execute();
//					
//					
//				
//				} catch (Exception ex) {
//					ex.printStackTrace();
//					
//					
//					
//				}finally {
//		   			try {
//		   				cs.close();
//		   				ps.close();
//		   			} catch (Exception ignore) {
//		   				ignore.printStackTrace();
//		   			}
//
//		   			try {
//		   				conn.close();
//		   			} catch (Exception ignore) {
//		   				ignore.printStackTrace();
//		   			}
//		   		}
//			
//			
//			
//			StringBuffer message_number=new StringBuffer();
//			message_number.append(srl);
//			int message_number_length =message_number.length();
//			System.out.println("LENGTH :"+message_number_length);
//			if(message_number.length()>26)
//			{
//				message_number.subSequence(0,25);
//			}else{
//				for(int i=0;i<(26-message_number_length);i++){
//					message_number.append(" ");
//				}
//			}
//			
//			finalValueString.append(message_number);
//			// End of Message No Preparation:
//			
//			// Start of Agent Code Preparation:	
//			StringBuffer agent_cd=new StringBuffer();
//			if(VesselendrEBean.getAgent_customer_id()==null){
//				agent_cd.append("");
//			}else{
//				agent_cd.append(VesselendrEBean.getAgent_customer_id());	
//			}
//			
//			int agent_cd_length = agent_cd.length();
//			if(agent_cd.length()>15)
//			{
//				agent_cd.subSequence(0,14);
//			}else{
//				for(int i=0;i<(15-agent_cd_length);i++){
//					agent_cd.append(" ");
//				}
//			}
//			finalValueString.append(agent_cd);
//
//			// End of Agent Code Preparation:
//			
//			// Start of Agent Name Preparation:	
//				StringBuffer agent_name=new StringBuffer();
//				if(VesselendrEBean.getAgent_customer_name()==null){
//					agent_name.append("");
//				}else{
//					agent_name.append(VesselendrEBean.getAgent_customer_name());	
//				}
//				
//				int agent_name_length = agent_name.length();
//				if(agent_name.length()>50)
//				{
//					agent_name.subSequence(0,49);
//				}else{
//					for(int i=0;i<(50-agent_name_length);i++){
//						agent_name.append(" ");
//					}
//				}
//				finalValueString.append(agent_name);
//
//			// End of Agent Name Preparation:
//			
//		    // Start of Account Type Preparation:	
//						StringBuffer account_type=new StringBuffer();
//						if(VesselendrEBean.getBank_account_type()==null){
//							account_type.append("");
//						}else{
//							account_type.append(VesselendrEBean.getBank_account_type());	
//						}
//						int account_type_length = account_type.length();
//						if(account_type.length()>3)
//						{
//							account_type.subSequence(0,2);
//						}else{
//							for(int i=0;i<(3-account_type_length);i++){
//								account_type.append(" ");
//							}
//						}
//						finalValueString.append(account_type);
//
//			// End of Account Type Preparation:
//						
//			// Start of Account Number Preparation:	
//						StringBuffer account_no=new StringBuffer();
//						if(VesselendrEBean.getBank_ac_no()==null){
//							account_no.append("");
//						}else{
//							account_no.append(VesselendrEBean.getBank_ac_no());	
//						}
//						int account_no_length = account_no.length();
//						if(account_no.length()>15)
//						{
//							account_no.subSequence(0,14);
//						}else{
//							for(int i=0;i<(15-account_no_length);i++){
//								account_no.append(" ");
//							}
//						}
//						finalValueString.append(account_no);
//
//			// End of Account Number Preparation:
//			
//			// Start of Service Type Preparation:	
//						StringBuffer service_type=new StringBuffer();
//						service_type.append(cfsCode);
//						int service_type_length = service_type.length();
//						if(service_type.length()>5)
//						{
//							service_type.subSequence(0,4);
//						}else{
//							for(int i=0;i<(5-service_type_length);i++){
//								service_type.append(" ");
//							}
//						}
//						finalValueString.append(service_type);
//
//			// End of Service Type Preparation:
//		   
//			// Start of Vessel Number Preparation:	
//						StringBuffer vessel_no=new StringBuffer();
//						if(VesselendrEBean.getVessel_no()==null){
//							vessel_no.append("");
//						}else{
//							vessel_no.append(VesselendrEBean.getVessel_no());	
//						}
//						
//						int vessel_no_length = vessel_no.length();
//						if(vessel_no.length()>15)
//						{
//							vessel_no.subSequence(0,14);
//						}else{
//							for(int i=0;i<(15-vessel_no_length);i++){
//								vessel_no.append(" ");
//							}
//						}
//						finalValueString.append(vessel_no);
//
//			// End of Vessel Number Preparation:
//						
//			// Start of Vessel Name Preparation:	
//						StringBuffer vessel_name=new StringBuffer();
//						if(VesselendrEBean.getVessel_name()==null)
//						{
//							vessel_name.append("");
//						}else{
//							vessel_name.append(VesselendrEBean.getVessel_name());	
//						}
//						
//						int vessel_name_length = vessel_name.length();
//						if(vessel_name.length()>50)
//						{
//							vessel_name.subSequence(0,49);
//						}else{
//							for(int i=0;i<(50-vessel_name_length);i++){
//								vessel_name.append(" ");
//							}
//						}
//						finalValueString.append(vessel_name);
//
//			// End of Vessel Name Preparation:			
//			// Start of Voyage Number Preparation:	
//						StringBuffer voyage_no=new StringBuffer();
//						if(VesselendrEBean.getVcn()==null){
//							vessel_no.append("");
//						}else{
//							vessel_no.append(VesselendrEBean.getVcn());	
//						}
//						int voyage_no_length = voyage_no.length();
//						if(voyage_no.length()>10)
//						{
//							voyage_no.subSequence(0,9);
//						}else{
//							for(int i=0;i<(10-voyage_no_length);i++){
//								voyage_no.append(" ");
//							}
//						}
//						finalValueString.append(voyage_no);
//
//			// End of Voyage Number Preparation:		
//			
//			// Start of Assessment Number Preparation:	
//						StringBuffer assesment_number=new StringBuffer();
//										
//						if(VesselendrEBean.getRef_assessment_no()==null)
//							{
//							  assesment_number.append("");
//							}
//						else {
//							assesment_number.append(VesselendrEBean.getRef_assessment_no());
//						}
//						int assesment_number_length = assesment_number.length();
//						if(assesment_number.length()>20)
//						{
//							assesment_number.subSequence(0,19);
//						}else{
//							for(int i=0;i<(20-assesment_number_length);i++){
//								assesment_number.append(" ");
//							}
//						}
//						finalValueString.append(assesment_number);
//
//			// End of Assessment Number Preparation:
//			
//				
//			// Start of Assessment Date Preparation:
//				SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
//				String assesment_date_s = s1.format(VesselendrEBean.getRef_assessment_date());
//					
//				StringBuffer assesment_date=new StringBuffer();
//				assesment_date.append(assesment_date_s);
//				int assesment_date_length = assesment_date.length();
//				if(assesment_date.length()>8)
//				{
//					assesment_date.subSequence(0,7);
//				}else{
//					for(int i=0;i<(8-assesment_date_length);i++){
//						assesment_date.append(" ");
//					}
//				}
//				finalValueString.append(assesment_date);
//
//		  // End of Assessment Date Preparation:	
//				
//		 // Start of Amount Preparation:	
//				StringBuffer amount=new StringBuffer();
//				StringBuffer amountBuff =new StringBuffer();
//				amount.append(VesselendrEBean.getRef_assess_tot_amt());
//				int amount_length = amount.length();
//				
//				if(amount.length()>14)
//				{
//					amount.subSequence(0,13);
//				}else{
//					for(int i=0;i<(14-amount_length);i++){
//						amountBuff.append("0");
//					}
//				}
//				amountBuff.append(amount);
//				finalValueString.append(amountBuff);
//
//		 // End of Amount Preparation:		
//				
//		 // Start of Sent Out Date Preparation:	
//				SimpleDateFormat s = new SimpleDateFormat("ddMMyyyyhhmm");
//				String sent_out_date_s = s.format(new Date()); 
//		        StringBuffer sent_out_date = new StringBuffer();
//		        sent_out_date.append(sent_out_date_s);
//						int sent_out_date_length = sent_out_date.length();
//						
//						if(sent_out_date_length>12)
//						{
//							sent_out_date.subSequence(0,11);
//						}else{
//							for(int i=0;i<(12-sent_out_date_length);i++){
//								sent_out_date.append(" ");
//							}
//						}
//						finalValueString.append(sent_out_date);
//
//		  // End of Sent Out Date Preparation:
//		 // Start of status Preparation:	
//						StringBuffer status=new StringBuffer();
//						status.append(" ");					
//						finalValueString.append(status);
//
//			// End of status Preparation:	
//
//		  // Start of Receipt Number Preparation:	
//						StringBuffer receipt_no=new StringBuffer();
//						receipt_no.append("");
//						int receipt_no_length = receipt_no.length();
//						if(receipt_no.length()>10)
//						{
//							receipt_no.subSequence(0,9);
//						}else{
//							for(int i=0;i<(10-receipt_no_length);i++){
//								receipt_no.append(" ");
//							}
//						}
//						finalValueString.append(receipt_no);
//			// End of Receipt Number Preparation:	
//
//			// Start of Received Date Preparation:
//					//	SimpleDateFormat s2 = new SimpleDateFormat("ddMMyyyy");
//						String received_date_s = "";//s2.format(vaEBean.getBill_asst_dt());
//							
//						StringBuffer received_date=new StringBuffer();
//						received_date.append(received_date_s);
//						int received_date_length = received_date.length();
//						if(received_date.length()>8)
//						{
//							received_date.subSequence(0,7);
//						}else{
//							for(int i=0;i<(8-received_date_length);i++){
//								received_date.append(" ");
//							}
//						}
//						finalValueString.append(received_date);
//
//		   // End of Received Date Preparation:		
//		   // Start of reason Preparation:	
//						StringBuffer reason=new StringBuffer();
//						reason.append("");
//						int reason_length = reason.length();
//						if(reason.length()>10)
//						{
//							reason.subSequence(0,9);
//						}else{
//							for(int i=0;i<(10-reason_length);i++){
//								reason.append(" ");
//							}
//						}
//						finalValueString.append(reason);
//			// End of reason Preparation:	
//			// Start of Sent Out Date Preparation:	
//						SimpleDateFormat s3 = new SimpleDateFormat("ddMMyyyyhhmm");
//						String sent_in_date_s = s3.format(new Date()); 
//				        StringBuffer sent_in_date = new StringBuffer();
//				        sent_in_date.append(sent_in_date_s);
//								int sent_in_date_length = sent_in_date.length();
//								
//								if(sent_in_date_length>12)
//								{
//									sent_in_date.subSequence(0,11);
//								}else{
//									for(int i=0;i<(12-sent_in_date_length);i++){
//										sent_in_date.append(" ");
//									}
//								}
//								finalValueString.append(sent_in_date);
//
//			// End of Sent Out Date Preparation:
//			
//			System.out.println("Total Length Of the Message :"+finalValueString.length());
//			
//			
//			return finalValueString;
//
//		}
		  /*********************************************************************
	   	*
	   	* Method Name:			getSevericePlanDetail
	   	* Date of Creation:		20-APR-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To retrieve a Severice Plan Detail record by primary key
	   	*
	   	********************************************************************/	
		

		@SuppressWarnings("unchecked")
		private Object getSevericePlanDetail(Object obj) {
			// TODO Auto-generated method stub
			Object[] ob =(Object[]) obj;
			String vcn=ob[0].toString();
			String servReqID =ob[1].toString();
			EndorsementDtailEBean actspEBean = new EndorsementDtailEBean();
			
			String eql="select a from EndorsementDtailEBean a where a.calinv_vcn =?1 and  actual_serv_id=?2 ";
			Query query = em.createQuery(eql);
			query.setParameter(1, vcn);
			query.setParameter(2, servReqID);
			
			ArrayList<EndorsementDtailEBean> resultset =(ArrayList<EndorsementDtailEBean>)query.getResultList();
			
			if(resultset.size()!=0)
			{
				for(int i = 0;resultset != null && i < resultset.size();i++)
				{
					actspEBean=(EndorsementDtailEBean)resultset.get(i);
				}
			}
			
	   					
	   		return actspEBean;
			
		}
	
		/*********************************************************************
	   	*
	   	* Method Name:			add
	   	* Date of Creation:		20-APR-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To add a record in DataBase.
	   	*
	   	********************************************************************/
		@SuppressWarnings("unchecked")
		@Override
		public Object add(Object obj) {
			// TODO Auto-generated method stub
			Object[] ob =(Object[])obj;
			VesselEndorsementEBean veEBean = (VesselEndorsementEBean) ob[0];
			EndorsementDtailEBean actspEBean = new EndorsementDtailEBean();
			@SuppressWarnings("rawtypes")
			ArrayList VesselAssessedDetailList = (ArrayList<VesselEndorsementAssessedHistoryEBean>)ob[1];
			
			//****************************************************************************************************************************//
			//************************************************** Header :Start ***********************************************************//
			//************************************************** Replacing comma *********************************************************//
			//****************************************************************************************************************************//
			
			veEBean.setTotal_bill_due_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(veEBean.getTotal_bill_due_amt()));
			veEBean.setTotal_assessed_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(veEBean.getTotal_assessed_amt()));
			veEBean.setAddl_pay_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(veEBean.getAddl_pay_amt()));
			veEBean.setRefund_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(veEBean.getRefund_amt()));
			
			//****************************************************************************************************************************//
			//************************************************** Header :End *************************************************************//
			//****************************************************************************************************************************//
			
	//		String year=null;	
	   		try {
	   			
	   			userTransaction.begin();
	   			String billendrNoformat= null;
 	   			String serviceType=veEBean.getFormat();
	   			ArrayList<Object> resultList = new ArrayList<Object>();
	   			billendrNoformat=getCFSNumber(serviceType,veEBean.getZone_id());
	   			veEBean.setBill_endr_no(billendrNoformat);
	   			
	 //============================================================================================================================================================= 
	   		 
	   			if( VesselAssessedDetailList.size()!=0)
	   			{
	   				for(int i=0; i<VesselAssessedDetailList.size();i++)
	   				{
	   					        VesselEndorsementEBean bean =(VesselEndorsementEBean)VesselAssessedDetailList.get(i);
	   					        VesselEndorsementAssessedHistoryEBean veahEBean = new VesselEndorsementAssessedHistoryEBean();
	   					        veahEBean.setBill_endr_no(billendrNoformat);
	   							veahEBean.setBill_endr_dt(ModelUtil.stringToDateTimeYYYY(veEBean.getBill_endr_dt_s()));
	   							veahEBean.setBasic_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(bean.getBasic_amt_Assessed()));
	   							veahEBean.setBerth_hire_hour(bean.getBerth_hire_hour_Assessed());
	   							veahEBean.setBill_due_amt("");
	   							veahEBean.setBill_amt("");
	   							veahEBean.setBill_paid_amt("");
	   							veahEBean.setCancel_amt("");
	   							veahEBean.setCreated_by(veEBean.getCreated_by());
	   							veahEBean.setCreated_on(veEBean.getCreated_on());
	   							veahEBean.setDredging_levy(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(bean.getDredging_levy_Assessed()));
	   							veahEBean.setDtl_remarks("");
	   							veahEBean.setEdu_cess("");
	   							veahEBean.setExmp_amt("");
	   							veahEBean.setGl_code("");
	   							veahEBean.setGross_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(bean.getGross_amt_Assessed()));
	   							veahEBean.setH_edu_cess("");
	   							veahEBean.setLevy_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(bean.getTanker_charge_Assessed()));
	   							veahEBean.setLoc_cd_from("");
	   							veahEBean.setLoc_cd_to(bean.getLoc_cd_to_Assessed());
	   							veahEBean.setNot_util_amt("");
	   							veahEBean.setOusting_prio_chrg("");
	   							veahEBean.setPort_conv_flag("");
	   							veahEBean.setPort_dues_trip("");
	   							veahEBean.setRate(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(bean.getRate_Assessed()));
	   							veahEBean.setRate_cd("");
	   							veahEBean.setServ_req_id(bean.getServ_req_id_Assessed());
	   							veahEBean.setService_cd("");
	   							veahEBean.setService_tax(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(bean.getTot_service_tax_Assessed()));
	   							veahEBean.setTds("");
	   							veahEBean.setTerms_condt_cd("");
	   							veahEBean.setTrade_notice_exmp_amt("");
	   							veahEBean.setTrade_notice_exmp_cd("");
	   							
	   							
	   							String sql="select max(sl_no) from VS_T_BILL_ENDR_ASST_HIST";
	   							Query querySrlNo= em.createNativeQuery(sql);
	   							ArrayList<Object> resultListSlNo= (ArrayList<Object>) querySrlNo.getResultList();
	   							if(resultListSlNo==null||resultListSlNo.size()==0||resultListSlNo.get(0)==null||resultListSlNo.get(0).equals(""))	
	   				    		{
	   								veahEBean.setSl_no("1");
	   				    		}
	   				    		else{
	   				    			   String slno= resultListSlNo.get(0).toString();
	   				    			   int var = Integer.parseInt(slno) +1;
	   				    			   slno =Integer.toString(var);
	   				    			   veahEBean.setSl_no(slno);
	   				    		    }
	   							    em.persist(veahEBean);
	   							    em.flush();
	   				}
	   			}	
	   			
	//==============================================================================================================================================================   			
	   		//	String gl_code="";
	   			
	           @SuppressWarnings("rawtypes")
			   ArrayList vesselEndorsementDetailList = (ArrayList)veEBean.getVesselEndorsementDetailEBean();
	          // ArrayList<VesselAssessmentDetailExemptionEBean> list= new ArrayList<VesselAssessmentDetailExemptionEBean>();
	           ArrayList<String> cfsList = new ArrayList<String>();
	           
				if(vesselEndorsementDetailList != null){
					
					for(int i = 0;vesselEndorsementDetailList != null && i < vesselEndorsementDetailList.size();i++)
					{
						VesselEndorsementDetailEBean vEBean = (VesselEndorsementDetailEBean)vesselEndorsementDetailList.get(i);
//						if (veEBean.getBilling_mode_flag().equals("E")) 
//						{
							String cfsNo= vEBean.getActual_serv_id();
							cfsList.add(cfsNo);
//						}	
						//gl_code=vEBean.getGl_code();
							
	
							//****************************************************************************************************************************//
							//************************************************** Detail :Start ***********************************************************//
							//************************************************** Replacing comma *********************************************************//
							//****************************************************************************************************************************//
							
							vEBean.setBasic_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getBasic_amt()));
							vEBean.setExmp_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getExmp_amt()));
							vEBean.setLevy_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getLevy_amt()));
							vEBean.setDetention_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getDetention_amt()));
							vEBean.setNot_util_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getNot_util_amt()));
							vEBean.setCancel_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getCancel_amt()));
							vEBean.setBill_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getBill_amt()));
							vEBean.setBill_paid_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getBill_paid_amt()));
							vEBean.setBill_due_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getBill_due_amt()));
							vEBean.setDredging_levy(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getDredging_levy()));
							vEBean.setService_tax(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getService_tax()));
							vEBean.setTds(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getTds()));
							vEBean.setOusting_prio_chrg(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getOusting_prio_chrg()));
							vEBean.setTrade_notice_exmp_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getTrade_notice_exmp_amt()));
							vEBean.setGross_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getGross_amt()));
							vEBean.setEdu_cess(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getEdu_cess()));
							vEBean.setH_edu_cess(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getH_edu_cess()));
							
							
							//****************************************************************************************************************************//
							//************************************************** Detail :End *************************************************************//
							//****************************************************************************************************************************//
						vEBean.setBill_endr_no(veEBean.getBill_endr_no());
						Object[] obarray = {veEBean.getCalinv_vcn(),vEBean.getActual_serv_id()};
						actspEBean = (EndorsementDtailEBean)getSevericePlanDetail(obarray);
						actspEBean.setBill_endr_no(veEBean.getBill_endr_no());
						actspEBean.setBill_endr_dt_s(veEBean.getBill_endr_dt_s());
						String serial_no= Integer.toString(i+1);
						vEBean.setEndr_sl_no(serial_no);
						vEBean.setCreated_by(veEBean.getCreated_by());
						vEBean.setCreated_on(veEBean.getCreated_on());
										
						String serviceKey =vEBean.getServicekey();
						if(serviceKey.equals("vs.serviceType.portDues"))
						{
							VesselBillInternalCalculationEBean vslbean = new VesselBillInternalCalculationEBean();
							//serial_no
							if(vEBean.getBerthtype().trim().equals("General"))
							{
								vslbean.setBallast_re_unship_flag("G");
							}
							else if(vEBean.getBerthtype().trim().equals("Ballast"))
							{
								vslbean.setBallast_re_unship_flag("B");
							}
							else if(vEBean.getBerthtype().trim().equals("Unshipment/Reshipment"))
							{
								vslbean.setBallast_re_unship_flag("U");
							}
							else 
							{
								vslbean.setBallast_re_unship_flag("");
							}
							
							vslbean.setCalinv_vcn(veEBean.getCalinv_vcn());
							vslbean.setEntry_sl_no(serial_no);
							
							String imoNo="ErrIMoNo";
							Query q =em.createNativeQuery("Select IMO_NUMBER from VS_VSINFO_ENDR_VW where VESSEL_NO = ?1");
							q.setParameter(1, veEBean.getVessel_no());
							ArrayList<Object> resultlst= (ArrayList<Object>)q.getResultList();
							if(resultlst==null ||resultlst.size()==0 || 
									resultlst.get(0)==null ||resultlst.get(0).equals(""))
								imoNo="ErrIMoNo";
							else
								imoNo=resultlst.get(0).toString();
							vslbean.setImo_number(imoNo);
							
							
							vslbean.setAnchorage_dt_s(veEBean.getAnchoragedate());
							vslbean.setService_type_cd("ST/3");
							vslbean.setStatus_foreign_coastal(veEBean.getStatus_foreign_coastal());
							vslbean.setVessel_no(veEBean.getVessel_no());
							vslbean.setVsl_type_cd(veEBean.getVesseltype());
							
						}
						
						 /*
				   		    * *****************************************************************************************************************************************
				   		    *                                     DOD POPULATE FOR VESSEL ENDORSEMENT :STARTS
				   		    * *****************************************************************************************************************************************			
				   		    */	
						// ----------------- Exemption :Starts :--------------------------------------------------------------------
					/*	if(serviceKey.equals("vs.serviceType.berthHire")||serviceKey.equals("vs.serviceType.MiscBerthHire")||serviceKey.equals("vs.serviceType.MiscAnchorage")|| serviceKey.equals("vs.serviceType.anchorage")||serviceKey.equals("vs.serviceType.portDues"))
						{
							
							if(vEBean.getVesselEndorsementDetailExemptionEBean()!=null)
							{
								 @SuppressWarnings("rawtypes")
								   ArrayList vesselEndorsementDetailExemptionList = (ArrayList)vEBean.getVesselEndorsementDetailExemptionEBean();
								 
								 if(vesselEndorsementDetailExemptionList != null)
		   			               {
										
										for(int j = 0;vesselEndorsementDetailExemptionList != null && j < vesselEndorsementDetailExemptionList.size();j++)
										{
											VesselEndorsementDetailExemptionEBean vexEBean = (VesselEndorsementDetailExemptionEBean)vesselEndorsementDetailExemptionList.get(j);
											  vexEBean.setBill_endr_no(vEBean.getBill_endr_no());
											  vexEBean.setEndr_sl_no(vEBean.getEndr_sl_no());
											  String serial_no2= Integer.toString(j+1);
											  vexEBean.setExmp_sl_no(serial_no2);
											 // vlEBean.setRate_cd(vEBean.getRate_cd());
											  vexEBean.setExmp_remarks(vEBean.getDtl_remarks());//discuss
											  vexEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
											  vexEBean.setCreated_by(vEBean.getCreated_by());
											  vexEBean.setCreated_on(vEBean.getCreated_on());
											
										}	
							       }
							
						     }
						
						}*///end if of servicekey
						// ----------------- Exemption :Ends :--------------------------------------------------------------------
						// ----------------- Detention :Start :--------------------------------------------------------------------
					/*	if(serviceKey.equals("vs.serviceType.berthHire")||serviceKey.equals("vs.serviceType.MiscBerthHire")||serviceKey.equals("vs.serviceType.tugHire")|| serviceKey.equals("vs.serviceType.waterSupply")||serviceKey.equals("vs.serviceType.pilotage")||serviceKey.equals("vs.serviceType.MiscPilotage"))
						{
							
							if(vEBean.getVesselEndorsementDetailDetentionEBean()!=null)
							{
								 @SuppressWarnings("rawtypes")
								   ArrayList vesselEndorsementDetailDetentionList = (ArrayList)vEBean.getVesselEndorsementDetailDetentionEBean();
								 
								 if(vesselEndorsementDetailDetentionList != null)
		   			               {
										
										for(int j = 0;vesselEndorsementDetailDetentionList != null && j < vesselEndorsementDetailDetentionList.size();j++)
										{
											VesselEndorsementDetailDetentionEBean vdetEBean = (VesselEndorsementDetailDetentionEBean)vesselEndorsementDetailDetentionList.get(j);
											  vdetEBean.setBill_endr_no(vEBean.getBill_endr_no());
											  vdetEBean.setEndr_sl_no(vEBean.getEndr_sl_no());
											  String serial_no2= Integer.toString(j+1);
											  vdetEBean.setDeten_sl_no(serial_no2);
											 // vlEBean.setRate_cd(vEBean.getRate_cd());
											  vdetEBean.setDeten_remarks(vEBean.getDtl_remarks());//discuss
											  vdetEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
											  vdetEBean.setCreated_by(vEBean.getCreated_by());
											  vdetEBean.setCreated_on(vEBean.getCreated_on());
											
											//---------------------------------- Recursive Detention :Starts:------------------------------------------------------------------------------------------
											  if(vdetEBean.getVesselEndorsementDetailDetentionDODEBean()!=null)
												{
													 @SuppressWarnings("rawtypes")
													   ArrayList vesselEndorsementDetailDetentionDODList = (ArrayList)vdetEBean.getVesselEndorsementDetailDetentionDODEBean();
													 
													 if(vesselEndorsementDetailDetentionDODList != null)
							   			               {
															
															for(int k = 0;vesselEndorsementDetailDetentionDODList != null && k < vesselEndorsementDetailDetentionDODList.size();k++)
															{
																VesselEndorsementDetailDetentionDODEBean vdetDODEBean = (VesselEndorsementDetailDetentionDODEBean)vesselEndorsementDetailDetentionDODList.get(k);
																  vdetDODEBean.setBill_endr_no(vEBean.getBill_endr_no());
																  vdetDODEBean.setEndr_sl_no(vEBean.getEndr_sl_no());
																  vdetDODEBean.setDeten_sl_no(vdetEBean.getDeten_sl_no());
																  String serial_no3= Integer.toString(k+1);
																  vdetDODEBean.setRec_deten_sl_no(serial_no3);
																 // vlEBean.setRate_cd(vEBean.getRate_cd());
																  vdetEBean.setDeten_remarks(vEBean.getDtl_remarks());//discuss
																  vdetEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
																  vdetEBean.setCreated_by(vEBean.getCreated_by());
																  vdetEBean.setCreated_on(vEBean.getCreated_on());
																  
																  
																
															}	
												       }
												
											     }
											//---------------------------------- Recursive Detention :Ends:------------------------------------------------------------------------------------------
										}	
							       }
							
						     }
						
						} */ //end if of servicekey
						// ----------------- Detention :Ends :--------------------------------------------------------------------
				/*		if(vEBean.getVesselEndorsementDetaiLevyEBean()!=null)
						{
							 @SuppressWarnings("rawtypes")
							   ArrayList vesselEndorsementDetailLevyList = (ArrayList)vEBean.getVesselEndorsementDetaiLevyEBean();
							 
							 if(vesselEndorsementDetailLevyList != null)
	   			               {
									
									for(int j = 0;vesselEndorsementDetailLevyList != null && j < vesselEndorsementDetailLevyList.size();j++)
									{
										VesselEndorsementDetaiLevyEBean vlEBean = (VesselEndorsementDetaiLevyEBean)vesselEndorsementDetailLevyList.get(j);
										vlEBean.setBill_endr_no(veEBean.getBill_endr_no());
										String endrSlNo = vEBean.getEndr_sl_no();
										System.out.println("endrSlNo :"+endrSlNo);
										vlEBean.setEndr_sl_no(endrSlNo);
										  String serial_no2= Integer.toString(j+1);
										  vlEBean.setLevy_sl_no(serial_no2);
										  System.out.println("levySlNo :"+serial_no2); 
										 // vlEBean.setRate_cd(vEBean.getRate_cd());
										  vlEBean.setLevy_remarks(vEBean.getDtl_remarks());//discuss
										  vlEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
										  vlEBean.setCreated_by(veEBean.getCreated_by());
										  vlEBean.setCreated_on(veEBean.getCreated_on());
										
									}	
						       }
						
					     }*/
						
						/*
				   		    * *****************************************************************************************************************************************
				   		    *                                     DOD POPULATE FOR VESSEL ENDORSEMENT :ENDS
				   		    * *****************************************************************************************************************************************			
				   		    */
					}
				
				}
	   	
	   			em.persist(veEBean);
	   			em.flush();
	   			
		   			
	   			try{	
	   				String service_type=veEBean.getBill_endr_no();
	   				service_type=service_type.substring(11);
	   				java.sql.Date createdOn= new java.sql.Date(veEBean.getCreated_on().getTime());
	   				Connection conn = ModelUtil.getDSConnection();
	   				CallableStatement cs = null;
	   				cs = conn.prepareCall("{call VS_TH_BILL_ENDR_INV_PROC(?,?,?,?,?,?,?)}");
	   				cs.setString(1,veEBean.getBill_endr_no() );
	   				cs.setString(2, service_type);//service_type
	   				cs.setString(3,veEBean.getParty_cd());
	   				cs.setString(4,veEBean.getVessel_no());
	   				cs.setString(5,veEBean.getZone_id());
	   				//cs.setString(6,veEBean.get);
	   				cs.setString(6,veEBean.getCreated_by() );
	   				cs.setDate(7, createdOn);
	   				cs.execute();
	   				cs.close();
	   				conn.close();
	   			}
	   			catch (SQLException e) {
	   				// TODO Auto-generated catch block			
	   				e.printStackTrace();
	   				return new String[] {null,null};
	   			}
	   			catch(Exception e)
	   			{
	   				e.printStackTrace();
	   				return new String[] {null,null};
	   			}
	   			
	   		
	   			
	   		   /*
	   			* *****************************************************************************************************************************************
	   			*                                          ADDITIONAL CFS MESSAGE FOR VESSEL ENDORSEMENT :STARTS
	   			* *****************************************************************************************************************************************			
	   		   */
	   			String cfs="";
	   			String sql="select GN_ADDITIONAL_CFS_FUNC('"+veEBean.getBill_endr_no()+"') from dual";
	   			Query query = em.createNativeQuery(sql);
	   			resultList= (ArrayList<Object>) query.getResultList();
	   			for(int i=0;resultList!=null && i<resultList.size();i++ )
	   			{
	   				if(resultList.get(i)==null || resultList.get(i).toString().trim().equals(""))
	   				{
	   					cfs ="";
	   				}
	   				else 
	   				 cfs ="Additional CFS: "+resultList.get(i).toString();
	   				 
	   			}
	   			
	   			/*
	   			* *****************************************************************************************************************************************
	   			*                                          ADDITIONAL CFS MESSAGE FOR VESSEL ENDORSEMENT :STARTS
	   			* *****************************************************************************************************************************************			
	   		   */
	   			
	   		 /*
		   		    * *****************************************************************************************************************************************
		   		    *                                      PCS MESSAGE FOR VESSEL ENDORSEMENT :STARTS
		   		    * *****************************************************************************************************************************************			
		   		    */
	   			    String[] ret=null;String amount = " ";
	   			    String service_type=veEBean.getBill_endr_no();
	   			    String pcssql="select GN_ADDI_CFS_AVAILABLE_FUNC('"+service_type+"') from dual";
					Query pcsQuery= em.createNativeQuery(pcssql);
					ArrayList<Object> pcsResultListSlNo= (ArrayList<Object>) pcsQuery.getResultList();
					if (pcsResultListSlNo==null || pcsResultListSlNo.get(0)==null)
					{
						// do Nothing
					}
					else if(pcsResultListSlNo.get(0).toString().equals("Y"))
					{
						
				   			    String pcssql1="SELECT VS_CFS_END_ADJUST_DBN_CRN_FUNC('"+service_type+"') FROM DUAL ";
								Query pcsQuery1= em.createNativeQuery(pcssql1);
								ArrayList<Object> pcsResultListSlNo1= (ArrayList<Object>) pcsQuery1.getResultList();
								if (pcsResultListSlNo1.get(0)==null || pcsResultListSlNo1.get(0).toString().equals("C"))
								{
									// do Nothing
								}
								else if(pcsResultListSlNo1.get(0).toString().equals("D"))
								{
									    								    
									    String pcssql2="SELECT VS_CFS_END_ADJUST_AMT_FUNC('"+service_type+"')  FROM DUAL ";
										Query pcsQuery2= em.createNativeQuery(pcssql2);
										ArrayList<Object> pcsResultListSlNo2= (ArrayList<Object>) pcsQuery2.getResultList();
										if (pcsResultListSlNo2==null || pcsResultListSlNo2.get(0)==null)
										{
											 // Do Nothing
										}
										else
										{
											String pcssql3="SELECT VS_ADJUST_PCS_ASS_NO_FUNC('"+service_type+"')  FROM DUAL ";
											Query pcsQuery3= em.createNativeQuery(pcssql3);
											ArrayList<Object> pcsResultListSlNo3= (ArrayList<Object>) pcsQuery3.getResultList();
											if(pcsResultListSlNo3==null || pcsResultListSlNo3.get(0)==null)
											{
												// Do Nothing
											}else{
													 amount = pcsResultListSlNo2.get(0).toString();
													//call pcs message with l_adjusted_val
													 Object[] param={veEBean.getBilling_mode_flag(),pcsResultListSlNo3.get(0),amount};
													 ret = pcsMSg(param);
											     }	 
								    	}
										
								}
								else if(pcsResultListSlNo1.get(0).toString().equals("X"))
								{
									  String pcssql5="SELECT VS_ADDI_PAY_PCS_AMT_FUNC('"+service_type+"')  FROM DUAL ";
									  Query pcsQuery5= em.createNativeQuery(pcssql5);
									  ArrayList<Object> pcsResultListSlNo5= (ArrayList<Object>) pcsQuery5.getResultList();
									if(pcsResultListSlNo5==null || pcsResultListSlNo5.get(0)==null)
									{
										// Do nothing
									}
									else{
											  String pcssql4="SELECT VS_ADDI_PAY_PCS_ASS_NO_FUNC('"+service_type+"')  FROM DUAL ";
											  Query pcsQuery4= em.createNativeQuery(pcssql4);
											  ArrayList<Object> pcsResultListSlNo4= (ArrayList<Object>) pcsQuery4.getResultList();
											  if(pcsResultListSlNo4==null ||pcsResultListSlNo4.get(0)==null)
											  {
												  // Do nothing
											  }else{
												      amount = pcsResultListSlNo5.get(0).toString();
												   // call pcs message with original amt
													  Object[] param={veEBean.getBilling_mode_flag(),pcsResultListSlNo4.get(0),amount};
												      ret = pcsMSg(param);
											  }   
									   } 
								}
					}else{
						// do Nothing
					}
	   		  /*
	   			* *****************************************************************************************************************************************
	   			*                                           PCS MESSAGE FOR VESSEL ENDORSEMENT :ENDS
	   			* *****************************************************************************************************************************************			
	   		   */
	   			
	   		  /*
	   		    * *****************************************************************************************************************************************
	   		    *                                       EDI MESSAGE FOR VESSEL ENDORSEMENT :STARTS
	   		    * *****************************************************************************************************************************************			
	   		    */
//	   		   			if(cfsList.size()!=0){
//	   		   				String pk="";
//	   					   				for(int i=0;cfsList !=null && i< cfsList.size();i++)
//	   					   				{
//	   					   					pk = cfsList.get(i).toString();
//	   					   					String cfsCode=pk.substring(11);
//	   													if (veEBean.getBilling_mode_flag().equals("E")) 
//	   													{
//	   														/*
//	   														 * Code to generate EDI Messages
//	   														 * ------Start----  
//	   														 */
//	   														
//	   														Object obArry[] = {veEBean.getBill_endr_no(),pk};
//	   														CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(obArry);
//	   														Object retObj = this.returnEDIMsgForVesselEndorsement(counterPaymentEBean,cfsCode);
//	   														String msg = retObj.toString();
//	   														String filename = msg.substring(17, 25);
//	   														String dirName = EjbProperties
//	   																.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//	   														String fileExtn = "";
//	   														
//	   														if(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) > 0)
//	   														{
//	   															fileExtn = ".crn";
//	   														}
//	   														else if (Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) < 0)
//	   														{
//	   															fileExtn = ".dbn";
//	   														}
//	   														   														
//	   														String fileName = filename + fileExtn; 
//	   														File dir = new File(dirName);
//	   														if (dir.exists()) {
//	   															System.out.println("Directory already exists");
//	   										
//	   														} else {
//	   															System.out.println("New Directory creation");
//	   															dir.mkdirs();
//	   														}
//	   														File actualFile = new File(dir, fileName);
//	   														if (actualFile.createNewFile())
//	   															System.out.println("File is created");
//	   														try {
//	   															BufferedWriter out = new BufferedWriter(new FileWriter(
//	   																	actualFile));
//	   															String outText = msg.toString();
//	   															out.write(outText);
//	   															out.close();
//	   														} catch (IOException e) {
//	   															e.printStackTrace();
//	   														}
	   										//				/*----End----*/
	   														
	   												// }
	   					   			//	}				
	   		   		//	}	//	
	   					
	   		   /*
	   			* *****************************************************************************************************************************************
	   			*                                           EDI MESSAGE FOR VESSEL ENDORSEMENT :ENDS
	   			* *****************************************************************************************************************************************			
	   		   */
	   		     userTransaction.commit();
	   		     if(ret==null)
	   		     {
	   		    	return new String[] { "success",veEBean.getBill_endr_no(),cfs};
	   		     }else if(ret[0].equals(" "))
	   		     {
	   		    	return new String[] { "err", ret[1] };
	   		     }else
	   			  return new String[] { "success",veEBean.getBill_endr_no(),cfs};
	   		} catch (Exception e) {
	   			// TODO Auto-generated catch block
	   			e.printStackTrace();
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
	   		
	   			return new String[] { "err", e.getMessage() };
	   		}//end of try-catch block.
		
		}
		@SuppressWarnings({ "unchecked", "rawtypes", "unused" })
		private String[] pcsMSg(Object obj)
		{
			// PCS Payment : START
			Object[] objct = (Object[])obj;
			
			if(objct[0].equals("P"))
			{
				DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
		   		DateFormat ddMMyyyyHHmm = new SimpleDateFormat("ddMMyyyy:HH:mm");
				
				String cnfasc="SELECT c FROM ConfirmationAdvAssChargesHeaderEBean c WHERE c.port_assessment_no=?1";
				Query query1 = em.createQuery(cnfasc);
				query1.setParameter(1,objct[1]);
				ArrayList<Object> holder= (ArrayList<Object>) query1.getResultList();
				String cnfVslDetail ="";
				
				 cnfVslDetail=" select '"+objct[2].toString()+"' as amount, "+
									" b.PCS_VSL_SERVICE_TYPE_CD, "+
									" PCS_SERVICE_CD, "+
									" RATE, "+
									" BERTH_HIRE_HOUR, "+
									" (select UOM_DESC from vs_m_uom x where x.UOM_CD= c.UOM_CD)  "+
									" from VS_TD_BILL_ASST a,VS_M_SERVICES b,VS_TD_SERVICE_PLAN c "+
									" where a.SERVICE_CD=b.SERVICE_CD "+
									" and b.SERVICE_CD=c.SERVICE_CD "+
									" and c.BILL_ASST_NO=a.BILL_ASST_NO "+
									" and a.BILL_ASST_NO=?1";
				
				Query query2 = em.createNativeQuery(cnfVslDetail);
				query2.setParameter(1,objct[1]);
				ArrayList<Object> holderDetail= (ArrayList<Object>) query2.getResultList();
				ArrayList servDetailList=new ArrayList();
				for(int i=0;i<holderDetail.size();i++)
				{
					Object[] ob=(Object[]) holderDetail.get(i);
					CNFASCVesselServicePojo vsl=new CNFASCVesselServicePojo();
					vsl.setRecordNumber(Integer.toString(i+1));
					vsl.setRecordType("N");
					if(ob[1] != null)
						vsl.setServiceType(ob[1].toString());
					if(ob[2] != null)
						vsl.setSubServiceType(ob[2].toString());
					vsl.setOperationType("N");
					if(ob[4] != null)
						vsl.setQuantity1(ob[4].toString());
					if(ob[5] != null)
						vsl.setUnitOfMeasurement1(ob[5].toString());
					if(ob[3] != null)
						vsl.setRate(ob[3].toString());
					if(ob[0] != null)
						vsl.setServiceAmt(ob[0].toString());
					vsl.setRebateRate(".01");
					vsl.setRebateAmount(".01");
					vsl.setServiceAmtAftRebate(".01");
					vsl.setContainerNumber("N");
					vsl.setContainerType("NN");
										
					servDetailList.add(vsl);
				}
				
				ConfirmationAdvAssChargesHeaderEBean cnfHeader=new ConfirmationAdvAssChargesHeaderEBean();
				
				PortAssessmentHeaderPojo headerPojo=new PortAssessmentHeaderPojo();
				
				if(holder.size() > 0)
				{
					cnfHeader=(ConfirmationAdvAssChargesHeaderEBean) holder.get(0);
					
					String documentNo=cnfHeader.getCnfasc_document_number();
				
				
				headerPojo.setRecordType("N");
				headerPojo.setVCN(cnfHeader.getVcn());
				headerPojo.setPortGeneratedAssessmentNumber(cnfHeader.getPort_assessment_no());
				try {
					headerPojo.setAssessmentDate(ddMMyyyy.format(cnfHeader.getAssessment_date()));
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			
				try {
					headerPojo.setValidDateTime(ddMMyyyyHHmm.format(cnfHeader.getValid_till_dt()));
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				headerPojo.setServiceCategory(cnfHeader.getService_category());
				headerPojo.setCurrencyCode(cnfHeader.getCurrency_code());
				headerPojo.setExchangeRate(cnfHeader.getExchange_rate());
				headerPojo.setAgencyTypeQualifierCode(cnfHeader.getAgency_type_code());
				headerPojo.setAgencyCode(cnfHeader.getAgency_code());
				headerPojo.setImporterOrExporterCode(cnfHeader.getIe_code());
				headerPojo.setLineCode(cnfHeader.getLine_mlo_code());
				headerPojo.setGrossTotal(cnfHeader.getGross_total());
				headerPojo.setRemission(cnfHeader.getRebate());
				headerPojo.setTotalServiceTax(cnfHeader.getTot_service_tax());
				headerPojo.setEducationCess(cnfHeader.getEducation_cess());
				headerPojo.setHigherEducationCess(cnfHeader.getH_education_cess());
				headerPojo.setOtherTaxes(cnfHeader.getOth_taxes());
				headerPojo.setTotalPayableInINR(cnfHeader.getTot_payable_inr());
				headerPojo.setApplicableTDSPercentage(cnfHeader.getApplicable_tds_percent());
				headerPojo.setApplicableTDS(cnfHeader.getApplicable_tds());
				headerPojo.setNetPayableInINR(cnfHeader.getNet_payable());
				headerPojo.setMICRCode(cnfHeader.getPort_bank_micr_cd());
				headerPojo.setIFSCCode(cnfHeader.getPort_bank_ifsc_cd());
				headerPojo.setPortBankAccountNumber(cnfHeader.getPort_bank_acc_no());
				headerPojo.setPDAccountNumber(cnfHeader.getPd_account_no());
				headerPojo.setPDBalancePosition(cnfHeader.getPd_balance_position());
	
				
				model.portOperation.transaction.assessment.ConfirmAsstOfCharges main=new model.portOperation.transaction.assessment.ConfirmAsstOfCharges();
				// Document Header
				CNFASCDocumentHeaderPojo docHead=new CNFASCDocumentHeaderPojo();
				// Document Reference 
				CNFASCDocumentReferencePojo docRef=new CNFASCDocumentReferencePojo();
				docRef.setDocumentType("CNFASC");
				docRef.setDocumentName("Confirmation of Assess Charges");
				docRef.setDocumentNumber(cnfHeader.getDocument_no());
				docRef.setCommonRefNumber(cnfHeader.getCommon_ref_no());
				docRef.setMessageType("9");
				docRef.setSenderID("tutpt001");
				// Document Reference 
				// Document Exchange Details
				CNFASCDocumentExchangeDetailsPojo docEx=new CNFASCDocumentExchangeDetailsPojo();
				
				
				ArrayList recPartyList=new ArrayList();
				ArrayList nocPartyList=new ArrayList();
				StringBuilder np = new StringBuilder();
				np.append("pcst006");
				nocPartyList.add(np);
				recPartyList.add("stjfs001");
				
				docEx.setReceivingPartyDetails(recPartyList);
				docEx.setNotifyPartyDetails(nocPartyList);
				
				// Document Exchange Details
				docHead.setDocumentExchangeDetails(docEx);
				docHead.setDocumentReference(docRef);
				DateFormat ddMMyyyyHHmmss = new SimpleDateFormat("ddMMyyyyHHmmss");
				CNFASCDocumentSummaryPojo docSummary = new CNFASCDocumentSummaryPojo();
				try {
					docSummary.setIssuedDateTime(ddMMyyyyHHmmss.format(new Date()));
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
				CNFASCDocumentDetailsPojo docDetail=new CNFASCDocumentDetailsPojo();
				docDetail.setConfirmOfChargesHeader(headerPojo);
				docDetail.setServicesDetails(servDetailList);
				main.setDocumentHeader(docHead);
				main.setDocumentDetails(docDetail);
				main.setDocumentSummary(docSummary);
				
				
				
		
				@SuppressWarnings("static-access")
				XStream xstream = this.getXstreamObject();
				xstream.alias("ConfirmAsstOfCharges", ConfirmAsstOfCharges.class);
				xstream.alias("DocumentHeader", CNFASCDocumentHeaderPojo.class);
				xstream.alias("DocumentReference", CNFASCDocumentReferencePojo.class);
				xstream.alias("ReceivingParty", String.class);
				xstream.alias("NotifyParty", StringBuilder.class);
				xstream.alias("ConfirmOfChargesHeader", PortAssessmentHeaderPojo.class);
				xstream.alias("ServicesDetails", List.class);
				xstream.alias("VesselService", CNFASCVesselServicePojo.class);
				xstream.alias("DocumentSummary", CNFASCDocumentSummaryPojo.class);
     			String createdXML = xstream.toXML(main);
     			StringBuffer wrapper = new StringBuffer(
    					"<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\" ?>\n");
				wrapper.append(createdXML);		
				String strxml = wrapper.toString();
				System.out.println(wrapper);
				
				DateFormat ts = new SimpleDateFormat("mmssSSS");
				String timeStamp=ts.format(new Date());
				
				String fileName = "CNFASC_"+timeStamp+".xml";
				String dirName = EjbProperties
						.getProperty(EjbProperties.PROJ_SERVER_PCSMESSAGE_OUTBOX_DIR);
				
				
				System.out.println("PCS Outbox Dir : " + dirName);
				
				File dir = new File(dirName);
				if (dir.exists()) {
					System.out.println("Directory already exists");

				} else {
					System.out.println("New Directory creation");
					dir.mkdirs();
				}
				File actualFile = new File(dir, fileName);
				try {
					if (actualFile.createNewFile())
						System.out.println("File is created");
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				try {
					BufferedWriter out = new BufferedWriter(new FileWriter(
							actualFile));
					
					out.write(strxml);
					out.close();
				} catch (IOException e) {
					e.printStackTrace();
					String eMsg=getErrorOracle(e);
					if(eMsg==null)
						eMsg=e.getMessage();
					return new String[] { "pcsErr", eMsg };
				}
			 }
			}
			// PCS Payment : END
			return null;
		}
		public static XStream getXstreamObject(){
			XmlFriendlyReplacer replacer = new XmlFriendlyReplacer("ddd", "_");
			XStream xstream = new XStream(new DomDriver("UTF-8", replacer));
			
			xstream.registerConverter(new FloatConverter());
			xstream.registerConverter(new StringConverter());
			
			xstream.registerConverter(new DoubleConverter());

			xstream.registerConverter(new IntConverter());
			
			xstream.registerConverter(new DateConverter());
			xstream.registerConverter(new BooleanConverter());
			xstream.registerConverter(new ByteConverter());
			
			xstream.registerConverter(new LongConverter());
			
			return xstream;

		}
		@SuppressWarnings("unused")
		private String getSerialKey(String pk)
		{
			
			String num=pk;
			int slno_sp=Integer.parseInt(num.trim());
			String sno_sp=String.valueOf(++slno_sp);
				int len1=(num.length()-sno_sp.length());
				for(int k=0;k<len1;k++)
				{
					sno_sp="0"+sno_sp;
				}
				return pk=sno_sp;
		}
		
		private String getCFSNumber(String serviceCode ,String zone)
	    {
		 String year=null;
		 String EQL ="SELECT f.fin_year_desc FROM VesselFinancialYearEBean f " +
				    "WHERE f.start_date <= ?1 AND f.end_date >=?1 ";
		Query query = em.createQuery(EQL);
		query.setParameter(1,new Date());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		if(resultList==null || resultList.size()==0 ||resultList.get(0)==null ||resultList.get(0).toString().trim().equals(""))
		{
			 year="Erryrfmt";
		}
		else
		{
			 year=resultList.get(0).toString();
		}
		
	    year=year+"/";
		String yr =year+"%" ;
		String serviceCode1="%"+serviceCode ;
		
//=========================================================== ZONE A CFS ============================================================================		
	    String result= null;
	    if(zone.equals("ZONE/1"))
	    {
	    Query query1 = em
	    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(BILL_ENDR_NO,INSTR(BILL_ENDR_NO,'/',1,1)+1, "+
	                                   " (INSTR(BILL_ENDR_NO,'/',1,2))-(INSTR(BILL_ENDR_NO,'/',1,1)+1))))+1,4,0) FROM VS_TH_BILL_ENDR" +
	                                   " WHERE BILL_ENDR_NO like '"+yr+"' AND BILL_ENDR_NO like '"+serviceCode1+"' " );
	    			@SuppressWarnings("unchecked")
	    			ArrayList<Object> resultList1 = (ArrayList<Object>) query1
	    					.getResultList();
	    			
	    		if(resultList1==null||resultList1.size()==0||resultList1.get(0)==null||resultList1.get(0).equals(""))	
	    		{
	    			result = year+"0001"+"/"+serviceCode;
	    		}
	    		else
	    		   	 result = year+resultList1.get(0).toString()+"/"+serviceCode;
	    }
	    else //=========================================================== ZONE B CFS ============================================================================	    		
	    	if(zone.equals("ZONE/2"))
	    	{
	    		 String splt[]=year.split("-");
	    		 String firstyr =splt[0];
	    		 String frmt = "ZB-"+firstyr+"/%";
	    		 year="ZB-"+firstyr+"/";
	    		 Query query1 = em
			    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(BILL_ENDR_NO,INSTR(BILL_ENDR_NO,'/',1,1)+1, "+
			                                   " (INSTR(BILL_ENDR_NO,'/',1,2))-(INSTR(BILL_ENDR_NO,'/',1,1)+1))))+1,4,0) FROM VS_TH_BILL_ENDR" +
			                                   " WHERE BILL_ENDR_NO like '"+frmt+"' AND BILL_ENDR_NO like '"+serviceCode1+"' " );
			    			@SuppressWarnings("unchecked")
			    			ArrayList<Object> resultList1 = (ArrayList<Object>) query1
			    					.getResultList();
			    			
			    		if(resultList1==null||resultList1.size()==0||resultList1.get(0)==null||resultList1.get(0).equals(""))	
			    		{
			    			result = year+"0001"+"/"+serviceCode;
			    		}
			    		else
			    		   	 result = year+resultList1.get(0).toString()+"/"+serviceCode;
	    	}	
	        return result;
			 
	    }
		
		/*********************************************************************
	   	*
	   	* Method Name:			resetTotalAssessedAmtandRefundAmt
	   	* Date of Creation:		29-AUG-2014
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To display Total Assessment Amount and 
	   	*                       Additional Assessment/Refund Amount as per Invoice.
	   	*
	   	********************************************************************/
		@Override
		public void resetTotalAssessedAmtandRefundAmt(VesselEndorsementEBean veEBean) {
	   		try {
	   			
				//================================ 8000001015 ======================  suva
				String hsql  = /* " select asst_total, "+
								" case when add_asst_total is not null   "+
								"        then add_asst_total             "+           
								"     else add_refund_total              "+
								" end add_total                          "+
								" from                                   "+
								" (                                      "+
								*/
								" select asst_total, "+ 
								" (select nvl(sum(nvl(ninv.ref_assess_tot_amt,0)- nvl(ninv.ref_refund_tot_amt,0)),0)  "+  
								" from gn_th_invoice ninv, gn_end_additional_cfs_hist ac    "+
								" where ninv.ref_cfs_no = ac.CFS_NO         "+
								" and ac.ENDORSEMENT_NO = x.endr_no) add_asst_total,  "+
								" (select sum(nvl(ninv.ref_refund_tot_amt,0)- nvl(ninv.ref_assess_tot_amt,0))  from gn_th_invoice ninv   "+
								" where ninv.ref_endorsement_no = x.endr_no" +
								" and ninv.type_of_transaction = 'E') add_refund_total   "+
								" from(                                                         "+
								" select hist.BILL_ENDR_NO endr_no, inv.VESSEL_NO, sum(nvl(inv.ref_assess_tot_amt,0)) asst_total  "+
								" from gn_th_invoice inv, vs_t_bill_endr_asst_hist hist "+
								" where inv.ref_cfs_no = hist.serv_req_id               "+
								" and hist.bill_endr_no = '"+veEBean.getBill_endr_no()  +"'           "+
								" and inv.gl_code != 'R748'                             "+
								" group by hist.BILL_ENDR_NO, inv.VESSEL_NO             "+
								" )x                                                    ";								
								//" )               ";

				Query hquery = em.createNativeQuery(hsql);
				@SuppressWarnings("unchecked")
				ArrayList<Object> hresultList = (ArrayList<Object>) hquery.getResultList();

				for(int i=0;hresultList!=null && i<hresultList.size();i++)
				{
					Object[] result=(Object[]) hresultList.get(0);
					
					if(result[0]!=null){
						veEBean.setTotal_assessed_amt(result[0].toString());
					}	
					if(result[1]!=null){
						veEBean.setAddl_pay_amt(result[1].toString());
					}
					if(result[2]!=null){
						veEBean.setRefund_amt(result[2].toString());
					}
				}		
				
				//=============================END 8000001015 =====================	   		
	   		} catch (Exception e) {
	   			// TODO Auto-generated catch block
	   			e.printStackTrace();
	   		}//end of try-catch block.
		}
		
		/*********************************************************************
	   	*
	   	* Method Name:			edit
	   	* Date of Creation:		20-APR-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To update/edit a record in DataBase.
	   	*
	   	********************************************************************/
		@Override
		public Object edit(Object obj) {
			// TODO Auto-generated method stub
			VesselEndorsementEBean veEBean = (VesselEndorsementEBean) obj;
				
	   		try {

	   			userTransaction.begin();		
	           @SuppressWarnings("rawtypes")
			   ArrayList vesselEndorsementDetailList = (ArrayList)veEBean.getVesselEndorsementDetailEBean();
				
				if(vesselEndorsementDetailList != null)
				{
					
					for(int i = 0;vesselEndorsementDetailList != null && i < vesselEndorsementDetailList.size();i++)
					{
						VesselEndorsementDetailEBean vEBean = (VesselEndorsementDetailEBean)vesselEndorsementDetailList.get(i);
						vEBean.setCreated_by(veEBean.getCreated_by());
						vEBean.setCreated_on(veEBean.getCreated_on());
						vEBean.setModified_by(veEBean.getModified_by());
						vEBean.setModified_on(veEBean.getModified_on());
					
									
				   }
				}
				
				
	   			em.merge(veEBean);
	   			em.flush();
	   			userTransaction.commit();
	   			return new String[] { "success",veEBean.getBill_endr_no()};
	   		} catch (Exception e) {
	   			// TODO Auto-generated catch block
	   			e.printStackTrace();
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
	   			return new String[] { "err", e.getMessage() };
	   		}//end of try-catch block.
  		
		}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
	try
	{
		userTransaction.begin();
		VesselEndorsementEBean veEBean = new VesselEndorsementEBean();
		veEBean = em.find(VesselEndorsementEBean.class,(String) obj);
   		ModelUtil.loadData(veEBean.getVesselEndorsementDetailEBean());
   		
   		for(int ctr = 0;veEBean.getVesselEndorsementDetailEBean() !=null && ctr < veEBean.getVesselEndorsementDetailEBean().size();ctr++)
		{
			ModelUtil.loadData(((VesselEndorsementDetailEBean)veEBean.getVesselEndorsementDetailEBean().get(ctr)).getVesselEndorsementDetaiLevyEBean());
		}//End of For loop
   		
   		userTransaction.commit();
   		
   		resetTotalAssessedAmtandRefundAmt(veEBean);
   		return veEBean;
	 }
	 catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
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
			return null; 
		}//end of try-catch block.
 
	}

	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	
	@SuppressWarnings("unused")
	@Override
	public Object filteredShow(Object obj)
	{
	
	String[] ob = (String[])obj;
//	DecimalFormat decim = new DecimalFormat("#0.00");
	String vesselNo= (String)ob[0];
	String vesselNm= (String)ob[1];
	String agent=(String)ob[2];
	String bill_endr_no =(String)ob[3];
	String bill_endr_dt_s= (String)ob[4];
	String billing_mode_flag_desc= (String)ob[5];
	String total_bill_due_amt= (String)ob[6];
	String user_id = (String)ob[7];
	String selectedZoneID= (String)ob[8];
	String serivceTypeExtn=(String)ob[9];
	serivceTypeExtn ="%"+serivceTypeExtn;
	System.out.println("serivceTypeExtn :"+serivceTypeExtn);
	
	
	vesselNo  = "%" + (String)ob[0].toUpperCase() + "";
	vesselNm  = "%" + (String)ob[1].toUpperCase() + "%";
	agent  = "%" + (String)ob[2].toUpperCase() + "%";
	bill_endr_no  = "%" + (String)ob[3].toUpperCase() + "%";
	bill_endr_dt_s  = "%" + (String)ob[4].toUpperCase() + "%";
	billing_mode_flag_desc  = "%" + (String)ob[5].toUpperCase() + "%";
	total_bill_due_amt  = "%" + (String)ob[6].toUpperCase() + "%";
	
	
	
	Query query = null;
	
	String 	q = "SELECT DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,va.bill_endr_no,TO_CHAR(va.bill_endr_dt,'dd-MM-yyyy HH24:MI') billEndrDt "+
				",va.billing_mode_flag,va.total_bill_due_amt "+
				" FROM VS_TH_BILL_ENDR va,VS_VSINFO_ENDR_VW vs,PO_MH_AGENT a "+
				" WHERE UPPER(va.vessel_no) LIKE ?1 "+
				" AND UPPER(vs.vessel_name) LIKE ?2 "+
				" AND UPPER(a.agent_nm) LIKE ?3 "+
				" AND UPPER(va.bill_endr_no) LIKE ?4 "+ 
				" AND va.BILL_ENDR_NO like '"+serivceTypeExtn+"' "+
				" AND UPPER(NVL(TO_CHAR(va.bill_endr_dt,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?5 "+
				" AND UPPER(DECODE(va.billing_mode_flag,'P','PCS','E','EDI','S','SAP')) LIKE ?6 "+
				" AND UPPER(va.total_bill_due_amt) LIKE ?7 "+ 
				" AND vs.vessel_no = va.vessel_no "+ 
				" AND va.party_cd = a.party_cd "+
			//	" AND va.created_by =?8 "+
				" AND NVL(va.zone_id,'ZONE/1') = ?8 "+
				" ORDER BY va.vessel_no desc,billEndrDt  ";
		
		query = em.createNativeQuery(q);	
		
		query.setParameter(1, vesselNo);
		query.setParameter(2, vesselNm);
		query.setParameter(3, agent);
		query.setParameter(4, bill_endr_no);
		query.setParameter(5, bill_endr_dt_s);
		query.setParameter(6, billing_mode_flag_desc);
		query.setParameter(7, total_bill_due_amt);
	//	query.setParameter(8, user_id);
		query.setParameter(8, selectedZoneID);//9
		
		

	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	ArrayList<Object> newList=new ArrayList<Object>();
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		
		VesselEndorsementEBean veEBean=new VesselEndorsementEBean();
		
		veEBean.setVessel_no(result[0].toString());
		veEBean.setVessel_name(result[1].toString());
		veEBean.setAgent(result[2].toString());
		veEBean.setBill_endr_no(result[3].toString());
//		java.sql.Date dt = (java.sql.Date) result[4];
//		java.util.Date date =new java.util.Date(dt.getTime()) ;
//		veEBean.setBill_endr_dt(date);
//		String date =ModelUtil.dateTimeYYYYToString((Date) result[4]);
//		System.out.println("date :" +date);
		veEBean.setBill_endr_dt_s(result[4].toString());
		veEBean.setBilling_mode_flag(result[5].toString());
		veEBean.setTotal_bill_due_amt(ModelUtil.formatLakh(Double.parseDouble(result[6].toString())));
		
		newList.add(veEBean);
	}
	
	return newList;
	
}
	/*********************************************************************
	*
	* Method Name:			lookUpTermAndCondition
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/

	@Override
	public Object lookUpTermAndCondition(Object obj) {
		// TODO Auto-generated method stub
		
		String param= (String)obj;
		String eql="SELECT t.terms_condt_detail,t.terms_condt_cd FROM TermsConditionEBean t WHERE t.del_flag='N'" ;
		Query query = em.createQuery(eql);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
	
		if(param.equals("header"))
				{
				ArrayList<VesselEndorsementEBean> list = new ArrayList<VesselEndorsementEBean>();
				
				for(int i=0;i<resultList.size();i++){
					
					VesselEndorsementEBean veEBean = new VesselEndorsementEBean();
					veEBean=(VesselEndorsementEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"terms_condt_Details","terms_condt_cd"},VesselEndorsementEBean.class.getName());
			
				    list.add(veEBean);
				    
				}
				return list;
		}else if(param.equals("detail"))
		{
       ArrayList<VesselEndorsementDetailEBean> list = new ArrayList<VesselEndorsementDetailEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			VesselEndorsementDetailEBean veEBean = new VesselEndorsementDetailEBean();
			veEBean=(VesselEndorsementDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"terms_condt_details","terms_condt_cd"},VesselEndorsementDetailEBean.class.getName());
	
		    list.add(veEBean);
		}
		 return list;
		}
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/

	@Override
	public Object lookUpVesselNumber(Object ob) {
		
	//	String cancelservice=ob.toString();
		String s="";
//		if(cancelservice.equals("true"))
//		{
//		     s="SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,a.agent_nm,v.party_cd,v.vessel_typenm,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,v.reduced_grt_mt "+
//	             " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a ,VesselAssessmentEBean b" +
//	             "  WHERE v.calinv_vcn = b.calinv_vcn AND v.party_cd=a.party_cd " ;
//	            // " AND v.vessel_no NOT IN (SELECT v.vessel_no FROM VesselEndorsementEBean v)" + //Priyanka Commented
//	            // " AND v.vessel_no NOT IN (SELECT v.vessel_no FROM ActualBerthingHdrEBean v) "; //Priyanka Commented
//		}else
//		{
			 s="SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,a.agent_nm,v.party_cd,v.vessel_typenm,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,v.reduced_grt_mt "+
		             " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a ,VesselAssessmentEBean b" +
		             "  WHERE v.calinv_vcn = b.calinv_vcn AND NVL(v.zone_id,'ZONE/1')='"+ob.toString()+"' " +
		             " and v.vessel_no in (select vnum.vessel_no from VesselNumberEBean vnum where vnum.flg_sail_out = 'Y' or vnum.cancel_flag ='Y') "+
		             " and v.vessel_no in (select lig.vessel_no from LighterageOperationHeaderEBean lig) "+
		             " and (v.vessel_no, v.party_cd) not in (select endr.vessel_no, endr.party_cd from VesselEndorsementEBean endr where endr.bill_endr_no like '%LGE') "+
		             "AND v.party_cd=a.party_cd order by v.vessel_no desc  " ;
//		             " AND v.vessel_no NOT IN (SELECT v.vessel_no FROM VesselEndorsementEBean v)"; //Priyanka Commented
//		}
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			result[0]= result[0];
			result[1]=result[1];
			Object flag=result[2];
			if(flag==null||flag.equals(""))
			{
				result[2]="";
			}else
				if(flag.equals("V"))
				{
					result[2]="MV";
				}
				else
					if(flag.equals("T"))
					{
						result[2]="MV";
					}
			result[3]=result[3];
			result[4]=result[4];
			result[5]=result[5];
			result[6]=result[6];
			result[7]=result[7];
			result[8]=result[8];
			result[9]=result[9];
			Object flag2=result[10];
			if(flag2==null||flag2.equals(""))
			{
				result[10]="";
			}else
				if(flag2.equals("F"))
				{
					result[10]="Foreign";
				}
				else
					if(flag2.equals("C"))
					{
						result[10]="Coastal";
					}
			
			result[11]=result[11];
		
			
			newList.add(result);
		}
		
		ArrayList<VesselEndorsementEBean> list = new ArrayList<VesselEndorsementEBean>();
		
		for(int i=0;i<newList.size();i++){
			
			VesselEndorsementEBean veEBean = new VesselEndorsementEBean();
			veEBean=(VesselEndorsementEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])newList.get(i),new String[]{"vessel_no","vessel_name","mv_mt_flag","calinv_vcn","agent","party_cd","vesseltype","grt_mt","nrt","loa","voyagestatus","reduced_grt_mt"},VesselEndorsementEBean.class.getName());
	
		    list.add(veEBean);
		}
		
		return list;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpTradeNoticeExemptionAmount
	* Date of Creation:		7-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/

	@Override
	public Object lookUpTradeNoticeExemptionAmount(Object ob) {
		
		
		String eql=null;
		
		eql="select e.exemp_details,e.exemp_cd,e.rate_per from TradeNoticeExemptionEBean e where e.del_flag='N' " ;
		
		Query query = em.createQuery(eql);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<VesselEndorsementDetailEBean> list = new ArrayList<VesselEndorsementDetailEBean>();
		
		for(int i=0;i<resultList.size();i++)
		{
			
			VesselEndorsementDetailEBean vedEBean = new VesselEndorsementDetailEBean();
			vedEBean=(VesselEndorsementDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"exmpDetail","trade_notice_exmp_cd","exmpRate"},VesselEndorsementDetailEBean.class.getName());
	
		    list.add(vedEBean);
		}
		
		return list;
	}
	

	/*********************************************************************
	*
	* Method Name:			getHourBasicTankarCranageAddlForEdit
	* Date of Creation:		7-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate  data
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public Object getHourBasicTankarCranageAddlForEdit(Object ob)
	{
		String[]obj=(String[])ob;
		 String endrNo=obj[0];
		 String endr_no=obj[1];
		 
		 String hour="";
		 String basic="0";
		 String tankar="0";
		 String cranage="0";
		 String addl="0";
		
		/*String sqlnative="SELECT " +
   		         "CASE "+
		         "  WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
		         " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
		         " 'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+
		         "  else 0 end HOUR,"+
		         "       CASE "+
					"          WHEN a.service_cd = 'S/9' "+
					"             THEN nvl(a.basic_amt,'0') "+
					"          ELSE nvl((a.basic_amt - a.exmp_amt),'0') "+
					"       END basic_amt, "+ 
			     " CASE "+
			     " WHEN a.service_cd = 'S/9' "+
			     " THEN nvl(a.levy_amt,'0') "+
			     "    ELSE 0 "+
			     " END tanker_charge,"+ 
			      " CASE "+         
			      "    WHEN a.service_cd = 'S/9' "+
			      "      THEN nvl(a.exmp_amt,'0') "+ 
			      "   ELSE 0  "+
			      " END cranage_charges, "+ 
			     "  CASE "+ 
			      "   WHEN a.service_cd = 'S/9' "+
			      "     THEN nvl(a.ousting_prio_chrg,'0') "+ //0  "+   
			      "  ELSE nvl(a.levy_amt,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0') "+
			     " END addl_charges "+
			     " FROM vs_td_bill_endr a, vs_th_bill_endr b "+
			     " WHERE a.bill_endr_no = b.bill_endr_no "+
			     " AND b.bill_endr_no = '"+endrNo+"' "+
			     " AND a.endr_sl_no='"+endr_no+"' ";*/
		
		
		String sqlnative =" SELECT "+
				" CASE "+
				" WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
				" 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
				" 'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+
				" else 0 end HOUR, "+
				" CASE "+
				" WHEN a.service_cd = 'S/9' then "+
				" case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0')> 0 then "+
				" nvl(a.basic_amt,'0') "+
				" else "+
				" ceil(nvl(a.basic_amt,'0')) "+
				" end "+
				" ELSE "+
				" case when nvl(a.levy_amt,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0') > 0 then "+
				" nvl((a.basic_amt - a.exmp_amt),'0') "+
				" else "+
				" ceil(nvl((a.basic_amt - a.exmp_amt),'0')) "+
				" end "+
				" END basic_amt, "+
				" CASE "+
				" WHEN a.service_cd = 'S/9' "+
				" THEN nvl(a.levy_amt,'0') "+
				" ELSE 0 "+
				" END tanker_charge, "+
				" CASE "+
				" WHEN a.service_cd = 'S/9' "+
				" THEN nvl(a.exmp_amt,'0') "+
				" ELSE 0 "+
				" END cranage_charges, "+
				" CASE "+
				" WHEN a.service_cd = 'S/9' "+
				" THEN "+
				" nvl(a.ousting_prio_chrg,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0') "+
				" ELSE "+
				" nvl(a.levy_amt,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0') "+
				" END addl_charges "+
				" FROM vs_td_bill_endr a, vs_th_bill_endr b "+
				" WHERE a.bill_endr_no = b.bill_endr_no "+
				" AND b.bill_endr_no = '"+endrNo+"' "+
				" AND a.endr_sl_no='"+endr_no+"' ";
   
System.out.println("sqlnative= "+sqlnative);
   
   Query qry=em.createNativeQuery(sqlnative);
   ArrayList<Object> list = (ArrayList<Object>)qry.getResultList(); 
   for(int s=0;list!=null && s<list.size();s++)
   {
   	Object[] result = (Object[])list.get(s);
   	
   	if(result[0].toString().equals("0"))
   		hour=" ";
   	else	
   	hour=result[0].toString();
   	basic=result[1].toString();
   	tankar=result[2].toString();
   	cranage=result[3].toString();
   	addl=result[4].toString();
   	
   }
      return new Object[]{hour,basic,tankar,cranage,addl};
	}

/*********************************************************************
*
* Method Name:			populateVesselReAssessmentDtl
* Date of Creation:		22-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To populate Detail data
*
********************************************************************/ 

@SuppressWarnings({ "unchecked" })
@Override
public Object populateVesselEndorsementDtl(Object obj) {
	
	Object[] ob = (Object[])obj;
	String vessel_no=ob[0].toString();
	String party_code=ob[1].toString();
	String serivcekey=ob[2].toString();
	String servicetype=null;
	String sql= " select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY='"+serivcekey+"'";
	Query nativequery = em.createNativeQuery(sql);
	ArrayList<Object> servicekeyset = (ArrayList<Object>)nativequery.getResultList();
	
	
	if(servicekeyset==null||servicekeyset.size()==0||servicekeyset.get(0)==null||servicekeyset.get(0).equals(""))	
	{
		servicetype="";
	}
	else
		servicetype = servicekeyset.get(0).toString();
		
	if(serivcekey.equals("vs.serviceType.berthHire"))
	{
		servicetype=servicetype+","+"ST/23";
	}
	
	if(serivcekey.equals("vs.serviceType.anchorage"))
	{
		servicetype=servicetype+","+"ST/24";
	}
	
	if(serivcekey.equals("vs.serviceType.pilotage"))
	{
		servicetype=servicetype+","+"ST/7";
	}
	
	if(servicetype.equals("ST/19"))//For Lighterage Operation Endorsement
	{
		
		try{	
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
//			cs = conn.prepareCall("{call PROCEDURE EPISVOC.vs_agent_conv_proc(?,?)}");//Priyanka Commented
			cs = conn.prepareCall("{call EPISVOC.vs_agent_conv_proc(?,?)}"); //Priyanka Added
			cs.setString(1, vessel_no);
			cs.setString(2, servicetype);
			cs.execute();
			cs.close();
			conn.close();
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
			return new String[] {null,null};
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return new String[] {null,null};
		}
	}
	
//	if(vessel_cancel.equals("true"))
//	{
//		vessel_cancel="Y";
//	}
//	else if(vessel_cancel.equals("false"))
//	{
//		vessel_cancel="N";
//	}
	
	String stageEndrNo=null;
	try{	
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		String type="E";
		cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_SERVICE_ENDR_CALC_PROC(?,?,?,?,?)}");
		//VS_SERVICE_ENDR_CALC_PROC(P_VESSEL_NO VARCHAR2,P_CAL_TYPE CHAR,P_PARTY_CD VARCHAR2,P_TRN_CD OUT VARCHAR2,P_SERVICE_CAT VARCHAR2 DEFAULT NULL)
		cs.setString(1, vessel_no);
		cs.setString(2, type);
		cs.setString(3, party_code);
		cs.registerOutParameter(4, Types.VARCHAR);
		//cs.setString(4, vessel_cancel);
		cs.setString(5, servicetype);
		cs.execute();
		stageEndrNo = cs.getString(4);
		cs.close();
		conn.close();
	}
	catch (SQLException e) {
		// TODO Auto-generated catch block			
		e.printStackTrace();
		return new String[] {null,null};
	}
	catch(Exception e)
	{
		e.printStackTrace();
		return new String[] {null,null};
	}
		
		String exchange_rate="0";
   		String eql="select p from VesselEndorsementStageEBean p where p.bill_endr_no=?1 ";//p.calinv_vcn=?1 and p.asst_reasst_flag=?2
   		Query query = em.createQuery(eql);
   		query.setParameter(1, stageEndrNo);
   		//query.setParameter(2, "A");
   		ArrayList<VesselEndorsementDetailStageEBean> detaillist = new ArrayList<VesselEndorsementDetailStageEBean>();
	    ArrayList<VesselEndorsementDetaiLevyStageEBean> LevyDODlist2=new ArrayList<VesselEndorsementDetaiLevyStageEBean>();
	    ArrayList<VesselEndorsementDetailExemptionStageEBean> ExempDODlist2=new ArrayList<VesselEndorsementDetailExemptionStageEBean>();
	    ArrayList<VesselEndorsementDetailDetentionStageEBean> DetentionDODlist2=new ArrayList<VesselEndorsementDetailDetentionStageEBean>();
	    ArrayList<VesselEndorsementDetailDetentionDODStageEBean> ReccrDetentionDODlist2=new ArrayList<VesselEndorsementDetailDetentionDODStageEBean>();
	    
   		ArrayList<VesselEndorsementStageEBean> veEBeanResultset = (ArrayList<VesselEndorsementStageEBean>)query.getResultList();
   		if(veEBeanResultset.size()!=0)
	         {
		   		 for(int i=0;veEBeanResultset!=null && i<veEBeanResultset.size();i++)
				   		{
		   			            VesselEndorsementStageEBean veEBean = (VesselEndorsementStageEBean)veEBeanResultset.get(i);
		   			            exchange_rate=veEBean.getExchange_sl_no();
		   			        	String detaileql="select p from VesselEndorsementDetailStageEBean p where p.bill_endr_no=?1 order by p.hour_calc_st_dt";
		   			        	Query query1 = em.createQuery(detaileql);
		   			    		query1.setParameter(1, veEBean.getBill_endr_no());
		   			    		ArrayList<VesselEndorsementDetailStageEBean> vedEBeanResultset = (ArrayList<VesselEndorsementDetailStageEBean>)query1.getResultList();
		   			    		if(vedEBeanResultset.size()!=0)
		   			    		{
				   			    		for(int j=0;vedEBeanResultset!=null && j<vedEBeanResultset.size();j++)
						   			    		{
						   			    			    VesselEndorsementDetailStageEBean vedEBean =(VesselEndorsementDetailStageEBean)vedEBeanResultset.get(j);
						   			    			    String endr_no=vedEBean.getEndr_sl_no();
						   			    			    System.out.println("endr_no= "+endr_no);
						   			    			   /* String sqlnative="SELECT " +
						   			    			    		         "CASE "+
																         "  WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
																         " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
																         " 'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+
																         "  else 0 end HOUR,"+
																         "       CASE "+
																			"          WHEN a.service_cd = 'S/9' "+
																			"             THEN nvl(a.basic_amt,'0') "+
																			"          ELSE nvl((a.basic_amt - a.exmp_amt),'0') "+
																			"       END basic_amt, "+ 
																	     " CASE "+
																	     " WHEN a.service_cd = 'S/9' "+
																	     " THEN nvl(a.levy_amt,'0') "+
																	     "    ELSE 0 "+
																	     " END tanker_charge,"+ 
																	      " CASE "+         
																	      "    WHEN a.service_cd = 'S/9' "+
																	      "      THEN nvl(a.exmp_amt,'0') "+ 
																	      "   ELSE 0  "+
																	      " END cranage_charges, "+ 
																	     "  CASE "+ 
																	      "   WHEN a.service_cd = 'S/9' "+
																	      "     THEN nvl(a.ousting_prio_chrg,'0') "+ // 0  "+   
																	      "  ELSE nvl(a.levy_amt,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0') "+
																	     " END addl_charges "+
																	     " FROM vs_td_bill_endr_st a, vs_th_bill_endr_st b "+
																	     " WHERE a.bill_endr_no = b.bill_endr_no "+
																	     " AND b.bill_endr_no = '"+stageEndrNo+"' "+
																	     " AND a.endr_sl_no='"+endr_no+"' ";*/
						   			    			    
						   			    			    
											       String  sqlnative=	" SELECT  "+
											   			    			" CASE "+
											   			    			" WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
											   			    			" 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
											   			    			" 'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+
											   			    			" else 0 end HOUR, "+
											   			    			" CASE "+
											   			    			" WHEN a.service_cd = 'S/9' then "+
											   			    			" case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0')> 0 then "+
											   			    			" nvl(a.basic_amt,'0') "+
											   			    			" else "+
											   			    			" ceil(nvl(a.basic_amt,'0')) "+
											   			    			" end "+
											   			    			" ELSE "+
											   			    			" case when nvl(a.levy_amt,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0') > 0 then "+
											   			    			" nvl((a.basic_amt - a.exmp_amt),'0') "+
											   			    			" else "+
											   			    			" ceil(nvl((a.basic_amt - a.exmp_amt),'0')) "+
											   			    			" end "+
											   			    			" END basic_amt, "+
											   			    			" CASE "+
											   			    			" WHEN a.service_cd = 'S/9' "+
											   			    			" THEN nvl(a.levy_amt,'0') "+
											   			    			" ELSE 0 "+
											   			    			" END tanker_charge, "+
											   			    			" CASE "+
											   			    			" WHEN a.service_cd = 'S/9' "+
											   			    			" THEN nvl(a.exmp_amt,'0') "+
											   			    			" ELSE 0 "+
											   			    			" END cranage_charges, "+
											   			    			" CASE "+
											   			    			" WHEN a.service_cd = 'S/9' "+
											   			    			" THEN "+
											   			    			" nvl(a.ousting_prio_chrg,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0') "+
											   			    			" ELSE "+
											   			    			" nvl(a.levy_amt,'0')+nvl(a.detention_amt,'0')+nvl(a.not_util_amt,'0') "+
											   			    			" END addl_charges "+
											   			    			" FROM vs_td_bill_endr_st a, vs_th_bill_endr_st b "+
											   			    			" WHERE a.bill_endr_no = b.bill_endr_no "+
											   			    			" AND b.bill_endr_no = '"+stageEndrNo+"' "+
											   			    			" AND a.endr_sl_no='"+endr_no+"' ";
						   			    			    
						   			    			 System.out.println("sqlnative= "+sqlnative);
						   			    			    
						   			    			    Query qry=em.createNativeQuery(sqlnative);
						   			    			    ArrayList<Object> list = (ArrayList<Object>)qry.getResultList(); 
						   			    			    for(int s=0;list!=null && s<list.size();s++)
						   			    			    {
						   			    			    	Object[] result = (Object[])list.get(s);
						   			    			    	
						   			    			    	if(result[0].toString().equals("0"))
						   			    			    		vedEBean.setHour("");
						   			    			    	else	
						   			    			    	vedEBean.setHour(result[0].toString());
						   			    			    	vedEBean.setBasic_amount(result[1].toString());
						   			    			    	vedEBean.setTanker_charge(result[2].toString());
						   			    			    	vedEBean.setCranage_charges(result[3].toString());
						   			    			    	vedEBean.setAddl_charges(result[4].toString());
						   			    			    	
						   			    			    }
						   			    			   
						   			    			    
						   			    			    detaillist.add(vedEBean);
						   			    			 	String detailLevyeql="select p from VesselEndorsementDetaiLevyStageEBean p where p.bill_endr_no=?1 and p.endr_sl_no=?2 ";
						   		   			        	Query query2 = em.createQuery(detailLevyeql);
						   		   			    		query2.setParameter(1, stageEndrNo);
						   		   			    	    query2.setParameter(2, vedEBean.getEndr_sl_no());
						   		   			    		ArrayList<VesselEndorsementDetaiLevyStageEBean> vedELBeanResultset = (ArrayList<VesselEndorsementDetaiLevyStageEBean>)query2.getResultList();
						   		   			    		if(vedELBeanResultset.size()!=0)
						   		   			    		{
								   		   			    		 for(int k=0;vedELBeanResultset!=null && k<vedELBeanResultset.size();k++)
								   		   			    		 {
								   		   			    		    VesselEndorsementDetaiLevyStageEBean vedLevyEBean =(VesselEndorsementDetaiLevyStageEBean)vedELBeanResultset.get(k); 
								   		   			    		     LevyDODlist2.add(vedLevyEBean);
								   		   			    		 }
						   		   			    		}
						   		   			    		
						   		   			    		
							   		   			    	String detailexempeql="select p from VesselEndorsementDetailExemptionStageEBean p where p.bill_endr_no=?1 and p.endr_sl_no=?2 ";
						   		   			        	Query query3 = em.createQuery(detailexempeql);
						   		   			    		query3.setParameter(1, stageEndrNo);
						   		   			    	    query3.setParameter(2, vedEBean.getEndr_sl_no());
						   		   			    		ArrayList<VesselEndorsementDetailExemptionStageEBean> vedEEBeanResultset = (ArrayList<VesselEndorsementDetailExemptionStageEBean>)query3.getResultList();
						   		   			    		if(vedEEBeanResultset.size()!=0)
						   		   			    		{
								   		   			    		 for(int k=0;vedEEBeanResultset!=null && k<vedEEBeanResultset.size();k++)
								   		   			    		 {
								   		   			    		    VesselEndorsementDetailExemptionStageEBean vedExempEBean =(VesselEndorsementDetailExemptionStageEBean)vedEEBeanResultset.get(k); 
									   		   			    	    ExempDODlist2.add(vedExempEBean);
								   		   			    		 }
						   		   			    		}
						   		   			    		
						   		   			    	String detaildeteneql="select p from VesselEndorsementDetailDetentionStageEBean p where p.bill_endr_no=?1 and p.endr_sl_no=?2 ";
					   		   			        	Query query4 = em.createQuery(detaildeteneql);
					   		   			    		query4.setParameter(1, stageEndrNo);
					   		   			    	    query4.setParameter(2, vedEBean.getEndr_sl_no());
					   		   			    		ArrayList<VesselEndorsementDetailDetentionStageEBean> vedDEBeanResultset = (ArrayList<VesselEndorsementDetailDetentionStageEBean>)query4.getResultList();
					   		   			    		if(vedDEBeanResultset.size()!=0)
					   		   			    		{
							   		   			    		 for(int k=0;vedDEBeanResultset!=null && k<vedDEBeanResultset.size();k++)
							   		   			    		 {
								   		   			    		    VesselEndorsementDetailDetentionStageEBean vedDetenEBean =(VesselEndorsementDetailDetentionStageEBean)vedDEBeanResultset.get(k); 
								   		   			    	        DetentionDODlist2.add(vedDetenEBean);
							   		   			    	      
										   		   			    	String reccurdeteneql="select p from VesselEndorsementDetailDetentionDODStageEBean p where p.bill_endr_no=?1 and p.endr_sl_no=?2 and p.deten_sl_no=?3";
									   		   			        	Query query5 = em.createQuery(reccurdeteneql);
									   		   			    		query5.setParameter(1, stageEndrNo);
									   		   			    	    query5.setParameter(2, vedEBean.getEndr_sl_no());
									   		   			    	    query5.setParameter(3, vedDetenEBean.getDeten_sl_no());
									   		   			    		ArrayList<VesselEndorsementDetailDetentionDODStageEBean> vedRDEBeanResultset = (ArrayList<VesselEndorsementDetailDetentionDODStageEBean>)query5.getResultList();
									   		   			    		if(vedRDEBeanResultset.size()!=0)
									   		   			    		{
											   		   			    		 for(int l=0;vedRDEBeanResultset!=null && l<vedRDEBeanResultset.size();l++)
											   		   			    		 {
											   		   			    		   VesselEndorsementDetailDetentionDODStageEBean vedReccurDetenEBean =(VesselEndorsementDetailDetentionDODStageEBean)vedRDEBeanResultset.get(l); 
											   		   			    	       ReccrDetentionDODlist2.add(vedReccurDetenEBean);
											   		   			    		 }
									   		   			    		}
							   		   			    	      
							   		   			    		 }
					   		   			    		}
					   		   			    		
					   		   			    	
						   		   			    		
						   			    			
						   			    		}//detail for ends
		   			    		} 	//detail if ends	
		   			        
		   			   
				   		} // header for ends
	           }	// header if ends    
   		  Object oblist[] ={detaillist,LevyDODlist2,ExempDODlist2,DetentionDODlist2,ReccrDetentionDODlist2,exchange_rate};
   		  this.delete(stageEndrNo);
   		
   		return oblist;
}

/*********************************************************************
*
* Method Name:			populateTradeNoticeExemptionAmountCalc
* Date of Creation:		02-NOV-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To populate Detail data
*
********************************************************************/ 

@Override
public Object populateTradeNoticeExemptionAmountCalc(Object obj) 
{
	Object[] ob =(Object[]) obj;
	String billAmt =  ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(ob[0].toString());
	String rate= ob[1].toString();
		String sql="select VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','"+rate+"','S','Y') service_tax, "+  
				   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','"+rate+"','E','Y') edu_cess, "+
				   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','"+rate+"','H','Y') hedu_cess, "+
				   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','"+rate+"','D','Y') TDS, "+
				   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','"+rate+"','X','Y') exemption_amt, "+
				   "VS_EXEMPTION_AMT_CALC_FN ('"+billAmt+"','"+rate+"','T','Y') total_amt "+
				   "from dual " ;
		Query query = em.createNativeQuery(sql);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList(); 
	return resultList;
}

/*********************************************************************
*
* Method Name:			delete
* Date of Creation:		06-NOV-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To delete a record from DataBase.
*
********************************************************************/		
@Override
public Object delete(Object obj) {
	// TODO Auto-generated method stub
	
	VesselEndorsementStageEBean headerEBean = new VesselEndorsementStageEBean();
	try {
		userTransaction.begin();
			 headerEBean = em.find(VesselEndorsementStageEBean.class, (String) obj);
			 			 
			if(headerEBean != null)
			{
			  em.remove(headerEBean);
			  em.flush();
			}
			userTransaction.commit();	
		return new String[] { "success"};
		
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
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
		String eMsg=getErrorOracle(e);
		if(eMsg==null)
			eMsg=e.getMessage();
		return new String[] { "err", e.getMessage() };
		
    }
}
/*********************************************************************
*
* Method Name:			getErrorOracle
* Date of Creation:		06-NOV-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To show Oracle Error.
*
********************************************************************/	
private String getErrorOracle(Throwable e){
    final String ORACLE = "ORA";
   
    if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
            return e.getCause().toString();
    } else if(e.getCause() != null){
            return getErrorOracle(e.getCause());
    } else {
            return null;
    }
}

//public Object populateVesselEndorsementDtl(Object obj) {
//	// TODO Auto-generated method stub
//	Object pkey ="";
//	
//	
//	DecimalFormat decim = new DecimalFormat("#0.00");
//	Object berth="";
//	Double grt_mt=0.00;
//	Double perQyt=0.00;
//	Double inr_rate=0.00;
//	Double usd_rate=0.00;
//	String inr="";
//	String usd="";
//	String unitappliper="";
//	String statusForeignCostal="";
//	Double applicableRateShift=0.00;
//	Double unitperqtyLevy=0.00;
//	Double cargoHdleRate=0.00;
//	Double totallevyamt=0.00;
//	String rateuom ="";
//	String flagusdToinr="";
//	Double mininrcharge=0.00;
//	Double minusdcharge=0.00;
//	Double totalqty=0.00;
//	String exempcode="";
//	String exempdetail="";
//	Double exemperqty=0.00;
//	String exempuomkey="";
//	Double basicAmt=0.00;
//	Double rate_inr_out=0.00;
//	Double rate_usd_out=0.00;
//	Double rate_inr_out_min=0.00;
//	Double rate_usd_out_min=0.00;
//	String out_convt_usd_to_inr_flag="";
//	String berthtype="";
//	String levycd="";
//	int levyslno=0;
//	String uomcd="";
//	Double unitperqty=0.00;
//	String appliratecd="";
//	String levydetail="";
//	String uompkey="";
//	String loccatfrom="";
//	String loccdto="";
//	String nonperiodholiflag="";
//	String servplanloc_cat_cd1="";
//	String servplanlocationcd2="";
//	String partteherofflag="";
//	Double levyrate_inr=0.00;
//	Double levyrate_usd=0.00;
//	String dustcargoflag="";
//	Double cargohandlecharge=0.00;
//	String vessel_no="";
//	String exchangedt="";
//	Double exchangeusdrate_in_inr=0.00;
//	String cancelservicecd="";
//	String paidamt="";
//	String ratecode="";
//	String notutilized=""; 
//	Double cancelINR=0.00;
//	Double cancelUSD=0.00;
//    Double cancellationAmt=0.00;
//    Double detentionAmt=0.00;
//    String detentioncd="";
//    String detentionUom="";
//    Double detentionperqty=0.00;
//    Double detentionapplicableupto=0.00;
//    Double detentionINR=0.00;
//    Double detentionUSD=0.00;	
//    String dtn_cd="";
//    int	days=0;
//    int	hours=0;
//    int	minutes=0;
//    int total_Service_detention_time=0;
//    String uomdtnPkey ="";
//    String uomredtnPkey ="";
//    Double amount_First_unit=0.0;
//    String recursive_detncd="";
//    String detn_cd="";
//    String uomRecursCd="";
//    Double detentionRecursperqty=0.00;
//    Double recursiveINR=0.00;
//    Double recursiveUSD=0.00;
//    String uomrecursvedtnPkey ="";
//    int roundedamt=0;
//    Double amount_Next_unit=0.0;
//    Double Charge_for_first_h12_hour=0.0; 
//    Double Charge_for_next_h12_hour=0.0;  
//    Double Charge_for_thereafter=0.0; 
//   // String[] paramlist;
//	
//	String param=(String) obj;
//	String sql= "select a.ACTUAL_SERV_ID, a.SERVICE_CD,C.SERVICE_DESC ,a.RATE_CD, d.RATE_DETAILS,a.PORT_CONV_FLAG,C.SERVICE_TYPE_CD,a.TOTAL_QTY, "+
//					" a.BERTH_TYPE_FLAG,a.LOC_CAT_CD1,a.LOCATION_CD2, 'N',a.NOT_UTILIZED_FLAG "+
//					" from VS_TD_SERVICE_ACTUAL a, "+ 
//					" VS_M_SERVICES C, vs_m_normal_rate d "+
//					" where a.SERVICE_CD = c.SERVICE_CD "+
//					" and a.RATE_CD = d.RATE_CD "+
//					" and a.CALINV_VCN =?1 " +
//					" UNION "+
//					" ( "+
//					" select a.SERV_REQ_ID, a.SERVICE_CD,C.SERVICE_DESC ,a.RATE_CD, d.RATE_DETAILS,a.PORT_CONV_FLAG,C.SERVICE_TYPE_CD,a.TOTAL_QTY, "+
//					" a.BERTH_TYPE_FLAG,a.LOC_CAT_CD1,a.LOCATION_CD2, a.CANCEL_SERVICE_CD, 'N' "+
//					" from VS_TD_SERVICE_PLAN a, "+
//					" VS_M_SERVICES C, vs_m_normal_rate d "+
//					" where a.SERVICE_CD = c.SERVICE_CD "+ 
//					" and a.RATE_CD = d.RATE_CD "+
//					" and a.CALINV_VCN =?1 "+
//					" AND nvl(a.CANCEL_SERVICE_CD,'N')!='N' "+ 
//					" and (a.SERV_REQ_ID, a.SERV_REQ_AMENDMENT_NO) in (select a.SERV_REQ_ID, max(a.SERV_REQ_AMENDMENT_NO) from "+ 
//					" VS_TD_SERVICE_PLAN a group by a.SERV_REQ_ID) "+
//					" ) ";
//	
//	
//	Query query = em.createNativeQuery(sql);
//	query.setParameter(1, param);
//	ArrayList<Object> resultlist= (ArrayList<Object>) query.getResultList();
//	
//	ArrayList list=new ArrayList();
//	ArrayList list2=new ArrayList();
//	if(resultlist==null || resultlist.size()==0)
//	{
//		System.out.println(sql+"......... :resultset has either returned null value or 'size == 0'...Developer Please check" );
//		
//		
//		Object oblist[] ={null,null};
//		return oblist;
//		
//	}
//	for(int i=0;resultlist!=null && i<resultlist.size();i++)
//	{
//		VesselEndorsementDetailEBean veDtlEBean=new VesselEndorsementDetailEBean();
//		Object[] ob=(Object[]) resultlist.get(i);
//		
//		String servreqid=ob[0].toString();
//		veDtlEBean.setActual_serv_id(ob[0].toString());
//		veDtlEBean.setService_cd(ob[1].toString());
//		veDtlEBean.setService_desc(ob[2].toString());
//		if(ob[3]==null || ob[3].toString().trim().equals(""))
//		{
//			 ratecode="";
//			 veDtlEBean.setRate_cd("");
//		}
//		else
//		{
//		  ratecode=ob[3].toString();  // 
//		  veDtlEBean.setRate_cd(ob[3].toString());
//		}
//		veDtlEBean.setRate_Details(ob[4].toString());
//		if(ob[5]==null || ob[5].toString().trim().equals(""))
//		{
//		  ob[5]="N";
//		  veDtlEBean.setPort_conv_flag(ob[5].toString());
//		} 
//		else
//			veDtlEBean.setPort_conv_flag(ob[5].toString());
//		String portConvflag=ob[5].toString();
//		String servicetype=ob[6].toString();
//		if(ob[7]==null || ob[7].toString().trim().equals("") )
//		{
//			totalqty=0.00;
//		}else
//		 totalqty=Double.parseDouble(ob[7].toString());
//		
//		 if(ob[8]==null || ob[8].toString().trim().equals("") )
//			{
//			 berthtype="";
//			}
//		 else
//			 berthtype=ob[8].toString();
//		 
//		 if(ob[9]==null || ob[9].toString().trim().equals("") )
//			{
//			 servplanloc_cat_cd1="";
//			}
//		 else
//			 servplanloc_cat_cd1=ob[9].toString();
//		 
//		 if(ob[10]==null || ob[10].toString().trim().equals("") )
//			{
//			 servplanlocationcd2="";
//			}
//		 else
//			 servplanlocationcd2=ob[10].toString();
//		 
//		 if(ob[11]==null || ob[11].toString().trim().equals("") || ob[11].toString().trim().equals("N"))
//			{
//			 cancelservicecd="";
//			}
//		 else
//			 cancelservicecd=ob[11].toString();
//		 
//		 if(ob[12]==null || ob[12].toString().trim().equals("") || ob[12].toString().trim().equals("N"))
//			{
//			 notutilized="";
//			}
//		 else
//			 notutilized=Double.toString(Double.parseDouble(ob[12].toString()));
//		 
//		Double Exemption_amt=0.00;
//	//	veDtlEBean.setExmp_amt(Double.toString(Exemption_amt));
//		
//		
//		if(portConvflag==null ||portConvflag.trim().equals("")||portConvflag.equals("N"))// port convenience flag check :starts
//		{
//						/*
//						 * ************** System @param fetching:Starts*******************************
//						 */
//						Query query1=em.createNativeQuery(" select x.PKEY from TC_GN_M_SYSTEMPARAMS x where x.PVAL = '"+servicetype+"'  and PKEY like 'vs%' ");
//						ArrayList<Object> newResultList = (ArrayList<Object>) query1
//								.getResultList();
//						if(newResultList==null ||newResultList.size()==0 )
//						{
//						    pkey ="";
//						    
//						}
//						else{
//							pkey = newResultList.get(0);
//						}
//						
//						
//						/*
//						 * ************** System @param fetching:Ends*******************************
//						 */
//						
//						/*
//						 * ************** Fetching data from view :Starts*******************************
//						 */
//						
//						 String sql3="select v.GRT_MT,v.STATUS_FOREIGN_COASTAL,v.VESSEL_NO "+
//									 " from VS_VSINFO_ENDR_VW v "+
//									  " where v.CALINV_VCN=?1";
//						 
//						 Query query3 = em.createNativeQuery(sql3);
//						 query3.setParameter(1,param );
//						 ArrayList<Object> resultListview = (ArrayList<Object>) query3
//									.getResultList();
//						int size= resultListview.size();
//						if(resultListview==null || resultListview.size()==0)
//						{
//							grt_mt=0.00;
//							statusForeignCostal="";
//							vessel_no="";
//						}
//						for(int v=0;resultListview!=null && v< size;v++ )
//						{
//							Object[] result = (Object[])resultListview.get(v);
//							if(result[0]==null || result[0].toString().trim().equals(""))
//							{
//								grt_mt=0.00;
//							}
//							else
//							  grt_mt= Double.parseDouble(result[0].toString());
//							
//							if(result[1]==null || result[1].toString().trim().equals(""))
//							{	
//								statusForeignCostal="";
//							}
//							else
//							   statusForeignCostal= result[1].toString();
//							
//							if(result[2]==null || result[2].toString().trim().equals(""))
//							{	
//								vessel_no="";
//							}
//							else
//								vessel_no= result[2].toString();
//							
//						}
//						 
//						 
//						 /*
//						  * ************** Fetching data from view :Ends*******************************
//						  */
//				if(pkey.equals("vs.serviceType.waterSupply"))//serviceType // ST/9 //1
//				 {
//				
//						 
//				if(cancelservicecd.length()>0)
//   				{
//					Object[] obarray={"",""};
//   					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//   					if(result==null || result.size()==0)
//   					{
//   						obarray[0]="";
//   						obarray[1]="";
//   					}			
//   					else	
//   					{
//   						for(int j=0;result!=null && j< result.size();j++)
//   						{
//   			                obarray = (Object[])result.get(i);
//   						}    
//   					}
//   					if(obarray[0]==null ||obarray[0].toString().equals(""))
//   					{
//   						cancelINR=0.00;
//   					}
//   					else
//   					  cancelINR=Double.parseDouble(obarray[0].toString());
//   					
//   					if(obarray[1]==null ||obarray[1].toString().equals(""))
//   					{
//   						cancelUSD=0.00;
//   					}
//   					else
//   						cancelUSD=Double.parseDouble(obarray[1].toString());
//					
//					if(statusForeignCostal.equals("F"))
//					{
//						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//						cancellationAmt = cancelUSD* exchangeusdrate_in_inr;
//					}
//					else if(statusForeignCostal.equals("C"))
//					{
//						cancellationAmt=cancelINR;
//					}
//   							veDtlEBean.setBasic_amt("0.00");
//		   					veDtlEBean.setLevy_amt("0.00");
//		   					veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//		   					veDtlEBean.setDetention_amt("0.00");
//		   					veDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//		   					veDtlEBean.setBill_amt(decim.format(cancellationAmt));
//		   					veDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//		   					veDtlEBean.setNot_util_amt("0.00");
//   				}
//				else
//				if(notutilized.length() > 0)
//				{
//					    veDtlEBean.setBasic_amt("0.00");
//	   					veDtlEBean.setLevy_amt("0.00");
//	   					veDtlEBean.setExmp_amt("0.00");
//	   					veDtlEBean.setDetention_amt("0.00");
//	   					veDtlEBean.setCancel_amt("0.00");
//	   					veDtlEBean.setBill_amt(decim.format(Double.parseDouble(notutilized)));
//	   					veDtlEBean.setBill_due_amt(decim.format(Double.parseDouble(notutilized)));
//	   					veDtlEBean.setNot_util_amt(decim.format(Double.parseDouble(notutilized)));
//				}
//				else
//				{
//					
//					   /*
//					  * ----------------------- BASIC CALCULATION:STARTS------------------------------------------
//					  */ 
//  				    basicAmt=0.00;
//  					ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//				     int size3=resultlst.size();
//				     if(resultlst==null || size3==0)
//				     {
//				    	 perQyt=0.00;
//				    	 inr_rate=0.00;
//				    	 usd_rate=0.00;
//				    	 rateuom="";
//				    	 flagusdToinr=""; 
//				    	 mininrcharge=0.00;
//				    	 minusdcharge=0.00;
//				    	 rate_inr_out = 0.00;
//				    	 rate_usd_out = 0.00;
//				    	 out_convt_usd_to_inr_flag ="";
//				    	 rate_inr_out_min = 0.00;
//				    	 rate_usd_out_min = 0.00;
//				    	
//				     }
//				     for(int r=0;resultlst!=null && r<size3;r++)
//				     {
//				    	 Object[] obr= (Object[])resultlst.get(r);
//				    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//							{
//				    		 perQyt=0.00;
//							}
//				    	 else
//				    	     perQyt =Double.parseDouble(obr[0].toString());
//				    	 
//				    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//							{
//				    		 inr_rate=0.00;
//							}
//				    	 else
//				    	     inr_rate =Double.parseDouble(obr[1].toString());
//				    	 
//				    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//							{
//				    		 usd_rate=0.00;
//							}
//				    	 else
//				    	     usd_rate =Double.parseDouble(obr[2].toString());
//				    	 
//				    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//							{
//				    		 rateuom="";
//							}
//				    	 else
//				    	  rateuom =obr[3].toString();
//				    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//				    		 
//				    		  flagusdToinr="N";
//				    	  }
//				    	  else if(obr[4].toString().trim().equals("Y"))
//				    	    flagusdToinr="Y";
//				    	  
//				    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//				    	  {
//				    		  mininrcharge=0.00;
//				    	  }
//				    	  else
//				    	    mininrcharge=Double.parseDouble(obr[5].toString());
//				    	  
//				    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//				    	  {
//				    		  minusdcharge=0.00;
//				    	  }
//				    	  else
//				    	     minusdcharge= Double.parseDouble(obr[6].toString());
//				    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//				    	  {
//				    	     rate_inr_out = 0.00;
//				    	  }
//				    	  else
//				    		  rate_inr_out= Double.parseDouble(obr[7].toString());
//				    	  
//				    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//				    	  {
//				    	     rate_usd_out = 0.00;
//				    	  }
//				    	  else
//				    		  rate_usd_out= Double.parseDouble(obr[8].toString());
//				    	  
//				    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//				    	  {
//				    	     out_convt_usd_to_inr_flag ="N";
//				    	  }
//				    	  else
//				    		  out_convt_usd_to_inr_flag=obr[9].toString();
//				    	  
//				    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//				    	  {
//				    		  rate_inr_out_min = 0.00;
//				    	  }
//				    	  else
//				    		  rate_inr_out_min= Double.parseDouble(obr[10].toString());
//				    	  
//				    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//				    	  {
//				    		  rate_usd_out_min = 0.00;
//				    	  }
//				    	  else
//				    		  rate_usd_out_min= Double.parseDouble(obr[11].toString());
//				    	  
//				     }
// 					     basicAmt=0.00;
// 					     
// 					     
// 					    Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"'  and PKEY like 'vs%' ");
//						ArrayList<Object> uompercentResultlist1= (ArrayList<Object>) uompercentQuery.getResultList();
//						String uomPkey ="";
//						if(uompercentResultlist1==null ||uompercentResultlist1.size()==0 || 
//						   uompercentResultlist1.get(0)==null ||uompercentResultlist1.get(0).equals(""))
//						{
//						  uomPkey ="";
//						}	     
//						else
//						{
//							uomPkey= uompercentResultlist1.get(0).toString();
//						}
//						
//						
//						if(uomPkey.equals("vs.uom.litre"))
//						{
//													
//							basicAmt =totalqty*perQyt;
//						}
//						else if(uomPkey.equals("vs.uom.trip"))
//						{
// 					       basicAmt= totalqty * perQyt;
//						}
//						
//						
// 					     
//						if(statusForeignCostal.equals("F"))
//						 {
//						  
//	   						  if(flagusdToinr.equals("Y"))
//	   						  {
//	   							 basicAmt= basicAmt* usd_rate;
//			   						if(minusdcharge >basicAmt)
//									   {
//										   basicAmt=minusdcharge;
//									   }
//	   						  }
//	   						  else if(flagusdToinr.equals("N"))
//	   						  {
//			   					//---- Conversation of exchange rate:Starts------------
//	   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//	   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//	   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//	   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//	   							  {
//	   								  exchangedt ="";
//	   							  }
//	   							  else
//	   							  {
//	   								  exchangedt=result.get(0).toString();
//	   									   							
//	   							  }
//	   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																				 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																				  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																				  "and DEL_FLAG='N'");
//	   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//	   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//			   							  {
//			   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//                                                                                       " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//			   							      
//			   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//			   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//			   							    {
//			   							    	exchangeusdrate_in_inr=0.00;
//			   							    }
//			   							    else{
//					   							    exchangeusdrate_in_inr=Double.parseDouble(result2.get(0).toString());
//					   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   } 
//			   							    }
//			   							  }
//			   							  else
//			   							  {
//			   								exchangeusdrate_in_inr=Double.parseDouble(result1.get(0).toString());
//			   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//					   						if(minusdcharge >basicAmt)
//											   {
//												   basicAmt=minusdcharge;
//											   }   								
//			   							  }
//			   						   
//	   						  }	
//						 }else if(statusForeignCostal.equals("C"))
//						 {
//							 basicAmt= basicAmt* inr_rate;
//							 if(mininrcharge >basicAmt)
//							   {
//								   basicAmt=mininrcharge;
//							   }
//						 }
//						 else
//						 {
//							 basicAmt=0.00;
//						 }
//						
//						veDtlEBean.setBasic_amt(decim.format(basicAmt));
//						
//						 /*
//	  					  * ----------------------- BASIC CALCULATION:ENDS------------------------------------------
//	  					  */ 
//  					
//  					
//  				     /*
// 					  * ----------------------- DETENTION CALCULATION:STARTS------------------------------------------
// 					  */ 
// 				        ArrayList<Object> detentionResultlst=  (ArrayList<Object>)forDetentionQueryResultset(ratecode );
//	   				     if(detentionResultlst==null || detentionResultlst.size()==0)
//	 			        {
//	 			        	veDtlEBean.setDetention_amt(decim.format(detentionAmt));
//
//	 			        }
// 				        for(int r=0;detentionResultlst!=null && r<detentionResultlst.size();r++)
//				        {
//				   				        	Object[] obr= (Object[])detentionResultlst.get(r);
//					   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//												 {
//									   				  detentioncd="";
//											     }
//										         else
//										    	      detentioncd=obr[0].toString();
//					   				        	
//					   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//												 {
//					   				        		detentionUom="";
//											     }
//										         else
//										    	      detentionUom=obr[1].toString();
//				   				        	
//					   				           if(obr[2]==null || obr[2].toString().trim().equals(""))
//												 {
//					   				        	   detentionperqty=0.00;
//												 }
//									    	     else 
//									    		     detentionperqty=Double.parseDouble(obr[2].toString());
//				   				         
//						   				       if(obr[3]==null || obr[3].toString().trim().equals(""))
//												{
//						   				    	   detentionapplicableupto=0.00;
//												}
//									    	    else 
//									    		   detentionapplicableupto=Double.parseDouble(obr[3].toString());
//				   				  
//						   				      if(obr[4]==null || obr[4].toString().trim().equals(""))
//												{
//						   				    	   detentionINR=0.00;
//												}
//									    	   else 
//									    		   detentionINR=Double.parseDouble(obr[4].toString());
//				   				      
//							   				   if(obr[5]==null || obr[5].toString().trim().equals(""))
//												{
//						  				    	   detentionUSD=0.00;
//												}
//									    	   else 
//									    		   detentionUSD=Double.parseDouble(obr[5].toString());
//							   				 Object[] paramlist={servreqid,vessel_no};
//							   				   
//							   				ArrayList<Object> detentionDurationResultlst=	(ArrayList<Object>)forDetentionDurationQueryResultset(paramlist);
//							   				if(detentionDurationResultlst==null || detentionDurationResultlst.size()==0)
//							   				{
////							   					veDtlEBean.setDetention_amt("0.0"); 
//							   					dtn_cd="";
//							   					days=0;
//							   					hours=0;
//							   					minutes=0;
//							   				}
//							   			 for(int t=0;detentionDurationResultlst!=null && t<detentionDurationResultlst.size();t++)
//									        {
//							   				    Object[] obrDtn= (Object[])detentionResultlst.get(t);
//							   				    
//							   				 if(obrDtn[0]==null || obrDtn[0].toString().trim().equals(""))
//											 {
//							   					dtn_cd="";
//										     }
//									         else
//									        	 dtn_cd=obrDtn[0].toString();
//							   				 
//							   				if(obrDtn[1]==null || obrDtn[1].toString().trim().equals(""))
//											 {
//							   					days=0;
//											 }
//								    	     else 
//								    	    	 days=Integer.parseInt(obrDtn[1].toString());
//							   				
//							   				if(obrDtn[2]==null || obrDtn[2].toString().trim().equals(""))
//											 {
//							   					hours=0;
//											 }
//								    	     else 
//								    	    	 hours=Integer.parseInt(obrDtn[2].toString());
//							   				
//							   				if(obrDtn[3]==null || obrDtn[3].toString().trim().equals(""))
//											 {
//							   					minutes=0;
//											 }
//								    	     else 
//								    	    	 minutes=Integer.parseInt(obrDtn[3].toString());
//							   				
//							   				
//							   	                total_Service_detention_time = total_Service_detention_time + (days*24*60) + (hours*60) + minutes; 
//							   	                
//							   	                
//							   				 
//									        }
//							   			Double amt = total_Service_detention_time - (detentionperqty*60);
//							   			
//							   			String str_amt = Double.toString(amt);
//										
//										int indexOfDecimalPt = str_amt.indexOf('.');
//										if(indexOfDecimalPt > 0)
//												{
//											      String leftamt= str_amt.substring(0,indexOfDecimalPt-1);
//											      String fractionamt=str_amt.substring(indexOfDecimalPt+1);
//											      int lamt=Integer.parseInt(leftamt);
//											      int ramt=Integer.parseInt(fractionamt);
//											      if(ramt>0)								      
//											       roundedamt =lamt+1;
//											        amt=Double.parseDouble(Integer.toString(roundedamt));
//											      
//												}
//										
//							   			Query uomQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+detentionUom+"'  and PKEY like 'vs%' ");
//										ArrayList<Object> uomResultlist= (ArrayList<Object>) uomQuery.getResultList();
//										uomdtnPkey ="";
//										if(uomResultlist==null ||uomResultlist.size()==0 || 
//												uomResultlist.get(0)==null ||uomResultlist.get(0).equals(""))
//										{
//											uomdtnPkey ="";
//										}	     
//										else
//										{
//											uomdtnPkey= uomResultlist.get(0).toString();
//										}	
//										
//										if(uomdtnPkey.equals("vs.uom.hour") )
//										{
//											if(statusForeignCostal.equals("F"))
//											 {
//												exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//												detentionINR=detentionUSD * exchangeusdrate_in_inr;
//											 }
//											
//											Double	total_detention_amount= amt*detentionINR;		
//											veDtlEBean.setDetention_amt(decim.format(total_detention_amount));
//											
//										}		
//							
//				        }
// 				        
// 				          /*
//	   					  * ----------------------- DETENTION CALCULATION:STARTS------------------------------------------
//	   					  */
//					
//					
//					veDtlEBean.setLevy_amt("0.00");
//					veDtlEBean.setExmp_amt("0.00");
//   					veDtlEBean.setCancel_amt("0.00");
//   					veDtlEBean.setBill_amt(decim.format(basicAmt));
//   					veDtlEBean.setBill_due_amt(decim.format(basicAmt));
//   					veDtlEBean.setNot_util_amt("0.00");
//   				
//				}
//				///----------------------------------------------
//	   				
//		  }
//				else	
//				  if(pkey.equals("vs.serviceType.anchorage"))//serviceType // ST/6 //2
//						{
//			
//   				  if(cancelservicecd.length()>0)
//     				{
//  					Object[] obarray={"",""};
//     					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//     					if(result==null || result.size()==0)
//     					{
//     						obarray[0]="";
//     						obarray[1]="";
//     					}			
//     					else	
//       					{
//       						for(int j=0;result!=null && j< result.size();j++)
//       						{
//       			                obarray = (Object[])result.get(i);
//       						}    
//       					}
//     					
//     					if(obarray[0]==null ||obarray[0].toString().equals(""))
//     					{
//     						cancelINR=0.00;
//     					}
//     					else
//     					  cancelINR=Double.parseDouble(obarray[0].toString());
//     					
//     					if(obarray[1]==null ||obarray[1].toString().equals(""))
//     					{
//     						cancelUSD=0.00;
//     					}
//     					else
//     						cancelUSD=Double.parseDouble(obarray[1].toString());
//  					
//  					if(statusForeignCostal.equals("F"))
//  					{
//  						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//  						cancellationAmt = cancelUSD * exchangeusdrate_in_inr;
//  					}
//  					else if(statusForeignCostal.equals("C"))
//  					{
//  						cancellationAmt=cancelINR;
//  					}
//     						veDtlEBean.setBasic_amt("0.00"); 
//  		   					veDtlEBean.setLevy_amt("0.00");
//  		   					veDtlEBean.setExmp_amt("0.00");
//  		   				    veDtlEBean.setDetention_amt("0.00");
//  		   					veDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//  		   					veDtlEBean.setBill_amt(decim.format(cancellationAmt));
//  		   					veDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//  		   					veDtlEBean.setNot_util_amt("0.00");
//     				}
//  				else
//  				if(notutilized.length() > 0)
//  				{
//  					    veDtlEBean.setBasic_amt("0.00");
//  	   					veDtlEBean.setLevy_amt("0.00");
//  	   					veDtlEBean.setExmp_amt("0.00");
//  	   				    veDtlEBean.setDetention_amt("0.00");
//  	   					veDtlEBean.setCancel_amt("0.00");
//  	   					veDtlEBean.setBill_amt(decim.format(Double.parseDouble(notutilized)));
//  	   					veDtlEBean.setBill_due_amt(decim.format(Double.parseDouble(notutilized)));
//  	   					veDtlEBean.setNot_util_amt(decim.format(Double.parseDouble(notutilized)));
//  				}
//  				else
//  				{
//  					     
//     					
//  					    /*
//					     * ----------------------- BASIC CALCULATION:STARTS------------------------------------------
//					     */
//  					
//				     basicAmt=0.00;
//				     
//				     // for Basic Calculation for anchorage--------------------------------------------------------------------									
//					
//					
//				     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//				     int size3=resultlst.size();
//				     if(resultlst==null || size3==0)
//				     {
//				    	 perQyt=0.00;
//				    	 inr_rate=0.00;
//				    	 usd_rate=0.00;
//				    	 rateuom="";
//				    	 flagusdToinr=""; 
//				    	 mininrcharge=0.00;
//				    	 minusdcharge=0.00;
//				    	 rate_inr_out = 0.00;
//				    	 rate_usd_out = 0.00;
//				    	 out_convt_usd_to_inr_flag ="";
//				    	 rate_inr_out_min = 0.00;
//				    	 rate_usd_out_min = 0.00;
//				    	
//				     }
//				     for(int r=0;resultlst!=null && r<size3;r++)
//				     {
//				    	 Object[] obr= (Object[])resultlst.get(r);
//				    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//							{
//				    		 perQyt=0.00;
//							}
//				    	 else
//				    	     perQyt =Double.parseDouble(obr[0].toString());
//				    	 
//				    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//							{
//				    		 inr_rate=0.00;
//							}
//				    	 else
//				    	     inr_rate =Double.parseDouble(obr[1].toString());
//				    	 
//				    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//							{
//				    		 usd_rate=0.00;
//							}
//				    	 else
//				    	     usd_rate =Double.parseDouble(obr[2].toString());
//				    	 
//				    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//							{
//				    		 rateuom="";
//							}
//				    	 else
//				    	  rateuom =obr[3].toString();
//				    	 
//				    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//					    		 
//				    		  flagusdToinr="N";
//				    	  }
//				    	  else if(obr[4].toString().trim().equals("Y"))
//				    	    flagusdToinr="Y";
//				    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//				    	  {
//				    		  mininrcharge=0.00;
//				    	  }
//				    	  else
//				    	    mininrcharge=Double.parseDouble(obr[5].toString());
//				    	  
//				    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//				    	  {
//				    		  minusdcharge=0.00;
//				    	  }
//				    	  else
//				    	     minusdcharge= Double.parseDouble(obr[6].toString());
//				    	  
//				    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//				    	  {
//				    	     rate_inr_out = 0.00;
//				    	  }
//				    	  else
//				    		  rate_inr_out= Double.parseDouble(obr[7].toString());
//				    	  
//				    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//				    	  {
//				    	     rate_usd_out = 0.00;
//				    	  }
//				    	  else
//				    		  rate_usd_out= Double.parseDouble(obr[8].toString());
//				    	  
//				    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//				    	  {
//				    	     out_convt_usd_to_inr_flag ="N";
//				    	  }
//				    	  else
//				    		  out_convt_usd_to_inr_flag=obr[9].toString();
//				    	  
//				    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//				    	  {
//				    		  rate_inr_out_min = 0.00;
//				    	  }
//				    	  else
//				    		  rate_inr_out_min= Double.parseDouble(obr[10].toString());
//				    	  
//				    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//				    	  {
//				    		  rate_usd_out_min = 0.00;
//				    	  }
//				    	  else
//				    		  rate_usd_out_min= Double.parseDouble(obr[11].toString());
//				    }
//				     
//				     //----------------new addedd-------------------------------------------
//				     
//				     
//				     Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"' AND PKEY LIKE 'vs%'");
//						ArrayList<Object> uompercentResultlist1= (ArrayList<Object>) uompercentQuery.getResultList();
//						String uomPkey ="";
//						if(uompercentResultlist1==null ||uompercentResultlist1.size()==0 || 
//						   uompercentResultlist1.get(0)==null ||uompercentResultlist1.get(0).equals(""))
//						{
//						  uomPkey ="";
//						}	     
//						else
//						{
//							uomPkey= uompercentResultlist1.get(0).toString();
//						}
//						
//					
//						if(uomPkey.equals("vs.uom.hour"))
//						{
//							int roundedhour=0; 
//							 
//							BigDecimal hour  = totalServicePeriodInHr(servreqid);
//							String hr = String.valueOf(hour);//Double.toString(hour);
//							
//							roundedhour = Integer.parseInt(hr);
//							int indexOfDecimalPt = hr.indexOf('.');
//							if(indexOfDecimalPt > 0)
//									{
//								      String lefthr= hr.substring(0,indexOfDecimalPt-1);
//								      String fractionhr=hr.substring(indexOfDecimalPt+1);
//								      int lhr=Integer.parseInt(lefthr);
//								      int rhr=Integer.parseInt(fractionhr);
//								      if(rhr>0)								      
//								       roundedhour =lhr+1;
//								      
//									}
//							else   {
//						           roundedhour =Integer.parseInt(hr);
//					               }
//					   			basicAmt= roundedhour * grt_mt * perQyt;
//						}
//				     
//				     
//				     
//				     
//				     
//				     //-----------------------------------------end----------------------
//				    
//				     
//				     
//						     
//				     
//		//		        basicAmt=0.00;
//		//		        basicAmt= grt_mt* perQyt;
//				     if(berthtype.equals("I"))   
//				     
//				     {
//						    
////						  if(statusForeignCostal.equals("F"))
////						 {
////							   basicAmt= basicAmt* usd_rate;
////							   if(minusdcharge >basicAmt)
////							   {
////								   basicAmt=minusdcharge;
////							   }
////							   									   
////						 }
//				    	 
//				    	 if(statusForeignCostal.equals("F"))
//						 {
//   						  
//	   						  if(flagusdToinr.equals("Y"))
//	   						  {
//	   							 basicAmt= basicAmt* usd_rate;
//			   						if(minusdcharge >basicAmt)
//									   {
//										   basicAmt=minusdcharge;
//									   }
//	   						  }
//	   						  else if(flagusdToinr.equals("N"))
//	   						  {
//			   					//---- Conversation of exchange rate:Starts------------
//	   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//	   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//	   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//	   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//	   							  {
//	   								  exchangedt ="";
//	   							  }
//	   							  else
//	   							  {
//	   								  exchangedt=result.get(0).toString();
//	   									   							
//	   							  }
//	   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																				 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																				  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																				  "and DEL_FLAG='N'");
//	   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//	   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//			   							  {
//			   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//                                                                                          " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//			   							      
//			   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//			   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//			   							    {
//			   							    	exchangeusdrate_in_inr=0.00;
//			   							    }
//			   							    else{
//					   							    exchangeusdrate_in_inr=Double.parseDouble(result2.get(0).toString());
//					   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   } 
//			   							    }
//			   							  }
//			   							  else
//			   							  {
//			   								exchangeusdrate_in_inr=Double.parseDouble(result1.get(0).toString());
//			   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//					   						if(minusdcharge >basicAmt)
//											   {
//												   basicAmt=minusdcharge;
//											   }   								
//			   							  }
//			   						   
//	   						  }	
//						 }else if(statusForeignCostal.equals("C"))
//						 {
//							 basicAmt= basicAmt* inr_rate;
//							 if(mininrcharge >basicAmt)
//							   {
//								   basicAmt=mininrcharge;
//							   }
//							 
//						 }
//						 else
//						 {
//							 basicAmt=0.00;
//						 }
//						   
//						     
//				   
//				     }
//				     else if(berthtype.equals("O"))
//				     {
////				    	 if(statusForeignCostal.equals("F"))
////						 {
////							   basicAmt= basicAmt* rate_usd_out;
////							   if(rate_usd_out_min >basicAmt)
////							   {
////								   basicAmt=rate_usd_out_min;
////							   }
////							   									   
////						 }
//				    	 
//				    	 if(statusForeignCostal.equals("F"))
//						 {
//   						  
//	   						  if(out_convt_usd_to_inr_flag.equals("Y"))
//	   						  {
//	   							 basicAmt= basicAmt* rate_usd_out;
//			   						if(rate_usd_out_min >basicAmt)
//									   {
//										   basicAmt=rate_usd_out_min;
//									   }
//	   						  }
//	   						  else if(out_convt_usd_to_inr_flag.equals("N"))
//	   						  {
//			   					//---- Conversation of exchange rate:Starts------------
//	   							 Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//	   									 										"from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");
//	   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//	   							if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//	   							  {
//	   								  exchangedt ="";
//	   							  }
//	   							  else
//	   							  {
//	   								  exchangedt=result.get(0).toString();
//	   									   								
//	   							  }
//	   							Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																				 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																				  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																				  "and DEL_FLAG='N'");
//	   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//	   							  if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//			   							  {
//			   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//                                                                                           " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//			   							      
//			   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//			   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//			   							    {
//			   							    	exchangeusdrate_in_inr=0.00;
//			   							    }
//			   							    else{
//					   							    exchangeusdrate_in_inr=Double.parseDouble(result2.get(0).toString());
//					   							    basicAmt= basicAmt* rate_usd_out * exchangeusdrate_in_inr;
//							   						if(rate_usd_out_min >basicAmt)
//													   {
//														   basicAmt=rate_usd_out_min;
//													   } 
//			   							    }
//			   							  }
//			   							  else
//			   							  {
//			   								exchangeusdrate_in_inr=Double.parseDouble(result1.get(0).toString());
//			   							    basicAmt= basicAmt* rate_usd_out * exchangeusdrate_in_inr;
//					   						if(rate_usd_out_min >basicAmt)
//											   {
//												   basicAmt=rate_usd_out_min;
//											   }   								
//			   							  }
//			   						   
//	   						  }	
//						 }else if(statusForeignCostal.equals("C"))
//						 {
//							 basicAmt= basicAmt* rate_inr_out;
//							 if(rate_inr_out_min >basicAmt)
//							   {
//								   basicAmt=rate_inr_out_min;
//							   }
//							 
//						 }
//						 else
//						 {
//							 basicAmt=0.00;
//						 }
//				     }
//				     veDtlEBean.setBasic_amt(decim.format(basicAmt));
//				     
//				        /*
//					     * ----------------------- BASIC CALCULATION:ENDS------------------------------------------
//					     */
//  					
//  					
//					    /*
//					     * ----------------------- EXEMPTION CALCULATION:STARTS------------------------------------------
//					     */
//										    
//					    ArrayList<Object> Exempresultlst= (ArrayList<Object>)ForExemptionQueryResultset(ob[3]);
//					 if(Exempresultlst==null || Exempresultlst.size()==0)
//				        {
//				        	veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//				        	veDtlEBean.setExempcode(exempcode);
//				        	veDtlEBean.setExempdetail(exempdetail);
//				        }
//				        for(int r=0;Exempresultlst!=null && r<Exempresultlst.size();r++)
//				        {
//				        	Object[] obr= (Object[])Exempresultlst.get(r);
//				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//							{
//				        		exempcode="";
//							}
//				    	   else
//				    		exempcode=obr[0].toString();
//				        	
//				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//							{
//				        		exempdetail="";
//							}
//				    	   else
//				        	exempdetail=obr[1].toString();
//				      	   				        		   				        	
//				        	if(obr[2]==null || obr[2].toString().trim().equals(""))
//							{
//				        		exemperqty=0.00;
//							}
//				    	   else
//				        	exemperqty=Double.parseDouble(obr[2].toString());
//				        	if(obr[3]==null || obr[3].toString().trim().equals(""))
//							{
//				        		exempuomkey="";
//							}
//				    	   else
//				    		   exempuomkey=obr[3].toString();
//				        	
//				        	
//				        	if(exempuomkey.equals("vs.uom.percent")){
//				        		Exemption_amt= basicAmt * (exemperqty/100);
//				        	    }
//				        	
//				        	veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//				        	veDtlEBean.setExempcode(exempcode);
//				        	veDtlEBean.setExempdetail(exempdetail);
//				        	
//				        
//				        }
//				        /*
//					     * ----------------------- EXEMPTION CALCULATION:ENDS------------------------------------------
//					     */
//				         veDtlEBean.setLevy_amt("0.00");
//				     
//				     
//     					veDtlEBean.setCancel_amt("0.00");
//     					veDtlEBean.setDetention_amt("0.00");
//     					veDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+Double.parseDouble(veDtlEBean.getLevy_amt())));
//     					veDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+Double.parseDouble(veDtlEBean.getLevy_amt())));
//     					veDtlEBean.setNot_util_amt("0.00");
//  				}
//									
//				 }
//				else		
//				  if(pkey.equals("vs.serviceType.portDues"))//serviceType // ST/3 //3
//					{
//					  	
//			   				  if(cancelservicecd.length()>0)
//			     				{
//			  					Object[] obarray={"",""};
//			     					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//			     					if(result==null || result.size()==0)
//			     					{
//			     						obarray[0]="";
//			     						obarray[1]="";
//			     					}			
//			     					else	
//			       					{
//			       						for(int j=0;result!=null && j< result.size();j++)
//			       						{
//			       			                obarray = (Object[])result.get(i);
//			       						}    
//			       					}
//			     					
//			     					if(obarray[0]==null ||obarray[0].toString().equals(""))
//			     					{
//			     						cancelINR=0.00;
//			     					}
//			     					else
//			     					  cancelINR=Double.parseDouble(obarray[0].toString());
//			     					
//			     					if(obarray[1]==null ||obarray[1].toString().equals(""))
//			     					{
//			     						cancelUSD=0.00;
//			     					}
//			     					else
//			     						cancelUSD=Double.parseDouble(obarray[1].toString());
//			  					
//			  					if(statusForeignCostal.equals("F"))
//			  					{
//			  						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//			  						cancellationAmt = cancelUSD * exchangeusdrate_in_inr;
//			  					}
//			  					else if(statusForeignCostal.equals("C"))
//			  					{
//			  						cancellationAmt=cancelINR;
//			  					}
//			     						veDtlEBean.setBasic_amt("0.00");
//			  		   					veDtlEBean.setLevy_amt("0.00");
//			  		   					veDtlEBean.setExmp_amt("0.00");
//			  		   				    veDtlEBean.setDetention_amt("0.00");
//			  		   					veDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//			  		   					veDtlEBean.setBill_amt(decim.format(cancellationAmt));
//			  		   					veDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//			  		   					veDtlEBean.setNot_util_amt("0.00");
//			     				}
//			  				else
//			  				if(notutilized.length() > 0)
//			  				{
//			  					    veDtlEBean.setBasic_amt("0.00");
//			  	   					veDtlEBean.setLevy_amt("0.00");
//			  	   					veDtlEBean.setExmp_amt("0.00");
//			  	   				    veDtlEBean.setDetention_amt("0.00");
//			  	   					veDtlEBean.setCancel_amt("0.00");
//			  	   					veDtlEBean.setBill_amt(decim.format(Double.parseDouble(notutilized)));
//			  	   					veDtlEBean.setBill_due_amt(decim.format(Double.parseDouble(notutilized)));
//			  	   					veDtlEBean.setNot_util_amt(decim.format(Double.parseDouble(notutilized)));
//			  				}
//			  				else
//			  				{
//			  							  					
//			  					 /*
//			   					  * ----------------------- BASIC CALCULATION:STARTS------------------------------------------
//			   					  */   	
//			  					basicAmt=0.00;
//			  				   // for Basic Calculation for PortDues--------------------------------------------------------------------									
//								
//								
//							     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//							     int size3=resultlst.size();
//							     if(resultlst==null || size3==0)
//							     {
//							    	 perQyt=0.00;
//							    	 inr_rate=0.00;
//							    	 usd_rate=0.00;
//							    	 rateuom="";
//							    	 flagusdToinr=""; 
//							    	 mininrcharge=0.00;
//							    	 minusdcharge=0.00;
//							    	 rate_inr_out = 0.00;
//							    	 rate_usd_out = 0.00;
//							    	 out_convt_usd_to_inr_flag ="";
//							    	 rate_inr_out_min = 0.00;
//							    	 rate_usd_out_min = 0.00;
//							    	
//							     }
//							     for(int r=0;resultlst!=null && r<size3;r++)
//							     {
//							    	 Object[] obr= (Object[])resultlst.get(r);
//							    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//										{
//							    		 perQyt=0.00;
//										}
//							    	 else
//							    	     perQyt =Double.parseDouble(obr[0].toString());
//							    	 
//							    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//										{
//							    		 inr_rate=0.00;
//										}
//							    	 else
//							    	     inr_rate =Double.parseDouble(obr[1].toString());
//							    	 
//							    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//										{
//							    		 usd_rate=0.00;
//										}
//							    	 else
//							    	     usd_rate =Double.parseDouble(obr[2].toString());
//							    	 
//							    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//										{
//							    		 rateuom="";
//										}
//							    	 else
//							    	  rateuom =obr[3].toString();
//							    	 
//							    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//								    		 
//							    		  flagusdToinr="N";
//							    	  }
//							    	  else if(obr[4].toString().trim().equals("Y"))
//							    	    flagusdToinr="Y";
//							    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//							    	  {
//							    		  mininrcharge=0.00;
//							    	  }
//							    	  else
//							    	    mininrcharge=Double.parseDouble(obr[5].toString());
//							    	  
//							    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//							    	  {
//							    		  minusdcharge=0.00;
//							    	  }
//							    	  else
//							    	     minusdcharge= Double.parseDouble(obr[6].toString());
//							    	 
//							    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//							    	  {
//							    	     rate_inr_out = 0.00;
//							    	  }
//							    	  else
//							    		  rate_inr_out= Double.parseDouble(obr[7].toString());
//							    	  
//							    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//							    	  {
//							    	     rate_usd_out = 0.00;
//							    	  }
//							    	  else
//							    		  rate_usd_out= Double.parseDouble(obr[8].toString());
//							    	  
//							    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//							    	  {
//							    	     out_convt_usd_to_inr_flag ="N";
//							    	  }
//							    	  else
//							    		  out_convt_usd_to_inr_flag=obr[9].toString();
//							    	  
//							    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//							    	  {
//							    		  rate_inr_out_min = 0.00;
//							    	  }
//							    	  else
//							    		  rate_inr_out_min= Double.parseDouble(obr[10].toString());
//							    	  
//							    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//							    	  {
//							    		  rate_usd_out_min = 0.00;
//							    	  }
//							    	  else
//							    		  rate_usd_out_min= Double.parseDouble(obr[11].toString());
//							    }
//									     
//							     
//							        basicAmt=0.00;
//									     basicAmt= grt_mt* perQyt;
//									     if(statusForeignCostal.equals("F"))
//										 {
//				   						  
//					   						  if(flagusdToinr.equals("Y"))
//					   						  {
//					   							 basicAmt= basicAmt* usd_rate;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   }
//					   						  }
//					   						  else if(flagusdToinr.equals("N"))
//					   						  {
//							   					//---- Conversation of exchange rate:Starts------------
//					   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//					   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//					   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//					   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//					   							  {
//					   								  exchangedt ="";
//					   							  }
//					   							  else
//					   							  {
//					   								  exchangedt=result.get(0).toString();
//					   									   							
//					   							  }
//					   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																								 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																								  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																								  "and DEL_FLAG='N'");
//					   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//					   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//							   							  {
//							   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//			                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//							   							      
//							   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//							   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//							   							    {
//							   							    	exchangeusdrate_in_inr=0.00;
//							   							    }
//							   							    else{
//									   							    exchangeusdrate_in_inr=Double.parseDouble(result2.get(0).toString());
//									   							    basicAmt= basicAmt * usd_rate *exchangeusdrate_in_inr;
//											   						if(minusdcharge >basicAmt)
//																	   {
//																		   basicAmt=minusdcharge;
//																	   } 
//							   							    }
//							   							  }
//							   							  else
//							   							  {
//							   								exchangeusdrate_in_inr=Double.parseDouble(result1.get(0).toString());
//							   							    basicAmt= basicAmt * usd_rate * exchangeusdrate_in_inr;
//									   						if(minusdcharge >basicAmt)
//															   {
//																   basicAmt=minusdcharge;
//															   }   								
//							   							  }
//							   						   
//					   						  }	
//										 }else if(statusForeignCostal.equals("C"))
//									 {
//										 basicAmt= basicAmt * inr_rate;
//										 if(mininrcharge >basicAmt)
//										   {
//											   basicAmt=mininrcharge;
//										   }
//										 
//									 }
//									 else
//									 {
//										 basicAmt=0.00;
//									 }
//									   
//									     veDtlEBean.setBasic_amt(decim.format(basicAmt));
//									     
//									     /*
//					   					  * ----------------------- BASIC CALCULATION:ENDS------------------------------------------
//					   					  */ 
//									     
//									     
//									     /*
//					   					     * ----------------------- EXEMPTION CALCULATION:STARTS------------------------------------------
//					   					     */
//					   					    ArrayList<Object> Exempresultlst= (ArrayList<Object>)ForExemptionQueryResultset(ob[3]);
//					   				        if(Exempresultlst==null || Exempresultlst.size()==0)
//					   				        {
//					   				        	veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//					   				        	veDtlEBean.setExempcode(exempcode);
//					   				        	veDtlEBean.setExempdetail(exempdetail);
//					   				        }
//					   					    for(int r=0;Exempresultlst!=null && r<Exempresultlst.size();r++)
//									        {
//					   				        	Object[] obr= (Object[])Exempresultlst.get(r);
//					   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//												{
//					   				        		exempcode="";
//												}
//									    	   else
//									    		exempcode=obr[0].toString();
//					   				        	
//					   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//												{
//					   				        		exempdetail="";
//												}
//									    	   else
//					   				        	exempdetail=obr[1].toString();
//					   				        				   				        	
//					   				        	if(obr[2]==null || obr[2].toString().trim().equals(""))
//												{
//					   				        		exemperqty=0.00;
//												}
//									    	   else
//					   				        	exemperqty=Double.parseDouble(obr[2].toString());
//					   				        	if(obr[3]==null || obr[3].toString().trim().equals(""))
//												{
//					   				        		exempuomkey="";
//												}
//									    	   else
//									    		   exempuomkey=obr[3].toString();
//					   				        	
//					   				        	
//					   				        	if(exempuomkey.equals("vs.uom.percent")){
//					   				        		Exemption_amt= basicAmt * (exemperqty/100);
//					   				        	    }
//					   				        	
//					   				        	veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//					   				        	veDtlEBean.setExempcode(exempcode);
//					   				        	veDtlEBean.setExempdetail(exempdetail);
//					   				        	
//									        }
//									        /*
//					   					     * ----------------------- EXEMPTION CALCULATION:ENDS------------------------------------------
//					   					     */
//					   				        
//					   				   
//					   				     /*
//					   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//					   					  */
//					   				     Double levyamt=0.00;
//					   				     totallevyamt=0.00;
//					   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//					   				  
//					   				if(levyResultlst==null || levyResultlst.size()==0)
//								     {
//								    	 veDtlEBean.setLevy_amt("0.00");
//								     }
//					   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//								        {
//									   			    Object[] obr= (Object[])levyResultlst.get(r);
//									   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//															{
//									   				     	   levycd="";
//															}
//												    	   else
//												    		   levycd=obr[0].toString();
//									   				     	
//									   				     if(obr[1]==null)
//															{
//									   				    	   levyslno=0;
//															}
//												    	   else
//												    		   levyslno=Integer.parseInt(obr[1].toString());
//						
//									   				   
//									   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//														{
//								   				    	   uomcd="";
//														}
//											    	   else 
//											    		   uomcd=obr[2].toString();
//									   				   
//									   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//														{
//								   				    	   unitperqty=0.00;
//														}
//											    	   else 
//											    		   unitperqty=Double.parseDouble(obr[3].toString());
//									   				 
//									   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//														{
//								   				    	   appliratecd="";
//														}
//											    	   else 
//											    		   appliratecd=obr[4].toString();
//									   				 
//									   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//													{
//							   				    	   levydetail="";
//													}
//										    	   else 
//										    		   levydetail=obr[5].toString();
//									   				
//									   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//													{
//							   				    	   uompkey="";
//													}
//										    	   else 
//										    		   uompkey=obr[6].toString();
//									   				
//									   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//													{
//							   				    	   loccatfrom="";
//													}
//										    	   else 
//										    		   loccatfrom=obr[7].toString();
//									   				
//									   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//													{
//									   					loccdto="";
//													}
//										    	   else 
//										    		   loccdto=obr[8].toString();
//									   				
//									   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//													{
//							   				    	   nonperiodholiflag="";
//													}
//										    	   else 
//										    		   nonperiodholiflag=obr[9].toString();
//						    		   
//						    		   
//									   				if(uompkey.equals("vs.uom.percent"))
//									   				{
//									   					
//									   					if(appliratecd.equals(""))
//									   					{
//									   					  levyamt = basicAmt* (unitperqty/100);
//									   					   VesselEndorsementDetaiLevyEBean vaLevyDtlEBean=new VesselEndorsementDetaiLevyEBean();
//									   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//									   					   vaLevyDtlEBean.setLevy_cd(levycd);
//									   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//									   					   vaLevyDtlEBean.setRate_cd(ratecode);
//									   					   vaLevyDtlEBean.setEndr_sl_no("");
//														   vaLevyDtlEBean.setBill_endr_no("");
//														   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//														   vaLevyDtlEBean.setActual_serv_id(servreqid);
//														//   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//														
//														
//														list2.add(vaLevyDtlEBean);
//									   					}							   					
//									   					
//									   				
//									   				}
//									   				
//									   			    totallevyamt += levyamt;
//									   			   
//				   				        	         
//								        
//								                
//						                 }
//									     
//					   				     veDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//
//					   				     /*
//					   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//					   					  */   
//									     
//									     
//									     /*
//					   					  * ----------------------- DETENTION CALCULATION:STARTS------------------------------------------
//					   					  */ 
//					   				        ArrayList<Object> detentionResultlst=  (ArrayList<Object>)forDetentionQueryResultset(ratecode );
//						   				     if(detentionResultlst==null || detentionResultlst.size()==0)
//						 			        {
//						 			        	veDtlEBean.setDetention_amt(decim.format(detentionAmt));
//					
//						 			        }
//					   				        for(int r=0;detentionResultlst!=null && r<detentionResultlst.size();r++)
//									        {
//									   				        	Object[] obr= (Object[])detentionResultlst.get(r);
//										   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//																	 {
//														   				  detentioncd="";
//																     }
//															         else
//															    	      detentioncd=obr[0].toString();
//										   				        	
//										   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//																	 {
//										   				        		detentionUom="";
//																     }
//															         else
//															    	      detentionUom=obr[1].toString();
//									   				        	
//										   				           if(obr[2]==null || obr[2].toString().trim().equals(""))
//																	 {
//										   				        	   detentionperqty=0.00;
//																	 }
//														    	     else 
//														    		     detentionperqty=Double.parseDouble(obr[2].toString());
//									   				         
//											   				       if(obr[3]==null || obr[3].toString().trim().equals(""))
//																	{
//											   				    	   detentionapplicableupto=0.00;
//																	}
//														    	    else 
//														    		   detentionapplicableupto=Double.parseDouble(obr[3].toString());
//									   				  
//											   				      if(obr[4]==null || obr[4].toString().trim().equals(""))
//																	{
//											   				    	   detentionINR=0.00;
//																	}
//														    	   else 
//														    		   detentionINR=Double.parseDouble(obr[4].toString());
//									   				      
//												   				   if(obr[5]==null || obr[5].toString().trim().equals(""))
//																	{
//											  				    	   detentionUSD=0.00;
//																	}
//														    	   else 
//														    		   detentionUSD=Double.parseDouble(obr[5].toString());
//												   				 Object[] paramlist={servreqid,vessel_no};
//												   				   
//												   				ArrayList<Object> detentionDurationResultlst=	(ArrayList<Object>)forDetentionDurationQueryResultset(paramlist);
//												   				if(detentionDurationResultlst==null || detentionDurationResultlst.size()==0)
//												   				{
////												   					veDtlEBean.setDetention_amt("0.0"); 
//												   					dtn_cd="";
//												   					days=0;
//												   					hours=0;
//												   					minutes=0;
//												   				}
//												   			 for(int t=0;detentionDurationResultlst!=null && t<detentionDurationResultlst.size();t++)
//														        {
//												   				    Object[] obrDtn= (Object[])detentionResultlst.get(t);
//												   				    
//												   				 if(obrDtn[0]==null || obrDtn[0].toString().trim().equals(""))
//																 {
//												   					dtn_cd="";
//															     }
//														         else
//														        	 dtn_cd=obrDtn[0].toString();
//												   				 
//												   				if(obrDtn[1]==null || obrDtn[1].toString().trim().equals(""))
//																 {
//												   					days=0;
//																 }
//													    	     else 
//													    	    	 days=Integer.parseInt(obrDtn[1].toString());
//												   				
//												   				if(obrDtn[2]==null || obrDtn[2].toString().trim().equals(""))
//																 {
//												   					hours=0;
//																 }
//													    	     else 
//													    	    	 hours=Integer.parseInt(obrDtn[2].toString());
//												   				
//												   				if(obrDtn[3]==null || obrDtn[3].toString().trim().equals(""))
//																 {
//												   					minutes=0;
//																 }
//													    	     else 
//													    	    	 minutes=Integer.parseInt(obrDtn[3].toString());
//												   				
//												   				
//												   	                total_Service_detention_time = total_Service_detention_time + (days*24*60) + (hours*60) + minutes; 
//												   	                
//												   	                
//												   				 
//														        }
//												   			
//												   			Double amt=Double.parseDouble(Integer.toString(total_Service_detention_time))/60;
//												   			
//												   			if(amt>=12)
//												   			{
//												   				
//												   				if(statusForeignCostal.equals("F"))
//																 {
//												   					exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//											   		        		detentionINR=detentionUSD * exchangeusdrate_in_inr;
//																 }
//			
//												   				Double first_12_hour_charge= (detentionINR) /  detentionapplicableupto;
//												   				Charge_for_first_h12_hour = detentionperqty * first_12_hour_charge ;
//												   				Double reamt= amt-detentionapplicableupto;
//												   		        if(reamt >= detentionapplicableupto)
//												   		        {
//													   		        	if(statusForeignCostal.equals("F"))
//																		 {
//													   		        		exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//													   		        		detentionINR=detentionUSD * exchangeusdrate_in_inr;
//																		 }
//															   		        	
//													   		        	Double next_12_hour_charge= detentionINR /  detentionapplicableupto;
//													   		        	Charge_for_next_h12_hour= detentionapplicableupto * next_12_hour_charge;
//													   	       		    Double thirdamt = reamt- detentionapplicableupto;
//													   	       		 if(thirdamt >0)
//													   	       		 { 
//													   	       			 
//															   	       		if(statusForeignCostal.equals("F"))
//																			 {
//															   	       		    exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//															   	       			detentionINR=detentionUSD * exchangeusdrate_in_inr;
//																			 }
//													   	       		     Double thereAfter_charge=detentionINR /  detentionapplicableupto; 
//													   	       		     Charge_for_thereafter= thirdamt*  thereAfter_charge;
//													   	       		 }
//												               }
//														        else {
//															        	
//															        	    if(statusForeignCostal.equals("F"))
//																			 {
//															        	    	exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//															        	    	detentionINR=detentionUSD * exchangeusdrate_in_inr;
//																			 }
//															   		        	
//													   		        	   Double next_12_hour_charge= detentionINR /  detentionapplicableupto;
//															        	   Charge_for_next_h12_hour = reamt * next_12_hour_charge;
//														              }
//												   		 }
//												   	   else
//												   		 {
//												   		        	
//												   		        	if(statusForeignCostal.equals("F"))
//																	 {
//												   		        		exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//												   		        		detentionINR=detentionUSD * exchangeusdrate_in_inr;
//																	 }
//				
//													   				Double first_12_hour_charge= (detentionINR) /  detentionapplicableupto;
//												   		        	Charge_for_first_h12_hour =amt* first_12_hour_charge;
//												   		 }
//												   			
//																
//															
//												Double	total_detention_amount= ( Charge_for_first_h12_hour+ Charge_for_next_h12_hour+  Charge_for_thereafter  );		
//												veDtlEBean.setDetention_amt(decim.format(total_detention_amount));
//									        } //for loop end beginning
//					   				        
//					   				          /*
//						   					  * ----------------------- DETENTION CALCULATION:ENDS------------------------------------------
//						   					  */
//					   				    
//			     					
//			     					veDtlEBean.setCancel_amt("0.00");
//			     					veDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//			     					veDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//			     					veDtlEBean.setNot_util_amt("0.00");
//			     					
//				   				   
//			     					
//			     					
//			  				}
//			   				
//			   						
//			   						///----------------------------------------------
//			   				     
//							   //  veDtlEBean.setBill_due_amt(Double.toString((basicAmt-Exemption_amt)+totallevyamt));
//								
//					}
//				 else if(pkey.equals("vs.serviceType.berthHire"))//serviceType // ST/5 //4
//					{
//			  				  
//   				 if(cancelservicecd.length()>0)
//  				{
//					Object[] obarray={"",""};
//  					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//  					if(result==null || result.size()==0)
//  					{
//  						obarray[0]="";
//  						obarray[1]="";
//  					}			
//  					else	
//   					{
//   						for(int j=0;result!=null && j< result.size();j++)
//   						{
//   			                obarray = (Object[])result.get(i);
//   						}    
//   					}
//  					
//  					if(obarray[0]==null ||obarray[0].toString().equals(""))
//  					{
//  						cancelINR=0.00;
//  					}
//  					else
//  					  cancelINR=Double.parseDouble(obarray[0].toString());
//  					
//  					if(obarray[1]==null ||obarray[1].toString().equals(""))
//  					{
//  						cancelUSD=0.00;
//  					}
//  					else
//  						cancelUSD=Double.parseDouble(obarray[1].toString());
//					
//					if(statusForeignCostal.equals("F"))
//					{
//						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//						cancellationAmt = cancelUSD * exchangeusdrate_in_inr;
//					}
//					else if(statusForeignCostal.equals("C"))
//					{
//						cancellationAmt=cancelINR;
//					}
//  						    veDtlEBean.setBasic_amt("0.00");
//		   					veDtlEBean.setLevy_amt("0.00");
//		   					veDtlEBean.setExmp_amt("0.00");
//		   					veDtlEBean.setDetention_amt("0.00");
//		   					veDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//		   					veDtlEBean.setBill_amt(decim.format(cancellationAmt));
//		   					veDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//		   					veDtlEBean.setNot_util_amt("0.00");
//  				}
//				else
//				if(notutilized.length() > 0)
//				{
//					    veDtlEBean.setBasic_amt("0.00");
//	   					veDtlEBean.setLevy_amt("0.00");
//	   					veDtlEBean.setExmp_amt("0.00");
//	   					veDtlEBean.setDetention_amt("0.00");
//	   					veDtlEBean.setCancel_amt("0.00");
//	   					veDtlEBean.setBill_amt(decim.format(Double.parseDouble(notutilized)));
//	   					veDtlEBean.setBill_due_amt(decim.format(Double.parseDouble(notutilized)));
//	   					veDtlEBean.setNot_util_amt(decim.format(Double.parseDouble(notutilized)));
//				}
//				else
//				{
//					 /*
//  					  * ----------------------- BASIC CALCULATION:STARTS------------------------------------------
//  					  */
//							
//					 // for Basic Calculation for berthHire--------------------------------------------------------------------									
//						
//						
//					 ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//				     int size3=resultlst.size();
//				     if(resultlst==null || size3==0)
//				     {
//				    	 perQyt=0.00;
//				    	 inr_rate=0.00;
//				    	 usd_rate=0.00;
//				    	 rateuom="";
//				    	 flagusdToinr=""; 
//				    	 mininrcharge=0.00;
//				    	 minusdcharge=0.00;
//				    	 rate_inr_out = 0.00;
//				    	 rate_usd_out = 0.00;
//				    	 out_convt_usd_to_inr_flag ="";
//				    	 rate_inr_out_min = 0.00;
//				    	 rate_usd_out_min = 0.00;
//				    	
//				     }
//
//				     for(int r=0;resultlst!=null && r<size3;r++)
//				     {
//				    	 Object[] obr= (Object[])resultlst.get(r);
//				    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//							{
//				    		 perQyt=0.00;
//							}
//				    	 else
//				    	     perQyt = Double.parseDouble(obr[0].toString());
//				    	 
//				    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//							{
//				    		 inr_rate=0.00;
//							}
//				    	 else
//				    	     inr_rate =Double.parseDouble(obr[1].toString());
//				    	 
//				    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//							{
//				    		 usd_rate=0.00;
//							}
//				    	 else
//				    	     usd_rate =Double.parseDouble(obr[2].toString());
//				    	 
//				    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//							{
//				    		 rateuom="";
//							}
//				    	 else
//				    	  rateuom =obr[3].toString();
//				    	 
//				    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//					    		 
//				    		  flagusdToinr="N";
//				    	  }
//				    	  else if(obr[4].toString().trim().equals("Y"))
//				    	    flagusdToinr="Y";
//				    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//				    	  {
//				    		  mininrcharge=0.00;
//				    	  }
//				    	  else
//				    	    mininrcharge=Double.parseDouble(obr[5].toString());
//				    	  
//				    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//				    	  {
//				    		  minusdcharge=0.00;
//				    	  }
//				    	  else
//				    	     minusdcharge=Double.parseDouble(obr[6].toString());
//				    	 
//				    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//				    	  {
//				    	     rate_inr_out = 0.00;
//				    	  }
//				    	  else
//				    		  rate_inr_out= Double.parseDouble(obr[7].toString());
//				    	  
//				    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//				    	  {
//				    	     rate_usd_out = 0.00;
//				    	  }
//				    	  else
//				    		  rate_usd_out= Double.parseDouble(obr[8].toString());
//				    	  
//				    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//				    	  {
//				    	     out_convt_usd_to_inr_flag ="N";
//				    	  }
//				    	  else
//				    		  out_convt_usd_to_inr_flag=obr[9].toString();
//				    	  
//				    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//				    	  {
//				    		  rate_inr_out_min = 0.00;
//				    	  }
//				    	  else
//				    		  rate_inr_out_min= Double.parseDouble(obr[10].toString());
//				    	  
//				    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//				    	  {
//				    		  rate_usd_out_min = 0.00;
//				    	  }
//				    	  else
//				    		  rate_usd_out_min= Double.parseDouble(obr[11].toString());
//				     }
//  					      basicAmt=0.00;
//  					   
//  					 
//  					    
//  					    Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"'  and PKEY like 'vs%' ");
//						ArrayList<Object> uompercentResultlist1= (ArrayList<Object>) uompercentQuery.getResultList();
//						String uomPkey ="";
//						if(uompercentResultlist1==null ||uompercentResultlist1.size()==0 || 
//						   uompercentResultlist1.get(0)==null ||uompercentResultlist1.get(0).equals(""))
//						{
//						  uomPkey ="";
//						}	     
//						else
//						{
//							uomPkey= uompercentResultlist1.get(0).toString();
//						}
//						
//					
//						if(uomPkey.equals("vs.uom.hour"))
//						{
//							int roundedhour=0; 
//							 
//							BigDecimal hour  = totalServicePeriodInHr(servreqid);
//							String hr = hour.toString();
//							
//							int indexOfDecimalPt = hr.indexOf('.');
//							if(indexOfDecimalPt > 0)
//									{
//								      String lefthr= hr.substring(0,indexOfDecimalPt-1);
//								      String fractionhr=hr.substring(indexOfDecimalPt+1);
//								      int lhr=Integer.parseInt(lefthr);
//								      int rhr=Integer.parseInt(fractionhr);
//								      if(rhr>0)								      
//								       roundedhour =lhr+1;
//								      
//									}
//							else   {
//								    roundedhour =Integer.parseInt(hr);
//							       }
//					   			basicAmt= roundedhour * grt_mt * perQyt;
//						}
//						else if(uomPkey.equals("vs.uom.grt"))
//						{
//  					     basicAmt= grt_mt* perQyt;
//						}
//						
//						
//  					     
//						if(statusForeignCostal.equals("F"))
//						 {
// 						  
//	   						  if(flagusdToinr.equals("Y"))
//	   						  {
//	   							 basicAmt= basicAmt* usd_rate;
//			   						if(minusdcharge >basicAmt)
//									   {
//										   basicAmt=minusdcharge;
//									   }
//	   						  }
//	   						  else if(flagusdToinr.equals("N"))
//	   						  {
//			   					//---- Conversation of exchange rate:Starts------------
//	   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//	   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//	   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//	   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//	   							  {
//	   								  exchangedt ="";
//	   							  }
//	   							  else
//	   							  {
//	   								  exchangedt=result.get(0).toString();
//	   									   							
//	   							  }
//	   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																				 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																				  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																				  "and DEL_FLAG='N'");
//	   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//	   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//			   							  {
//			   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//                                                                                        " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//			   							      
//			   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//			   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//			   							    {
//			   							    	exchangeusdrate_in_inr=0.00;
//			   							    }
//			   							    else{
//					   							    exchangeusdrate_in_inr=Double.parseDouble(result2.get(0).toString());
//					   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   } 
//			   							    }
//			   							  }
//			   							  else
//			   							  {
//			   								exchangeusdrate_in_inr=Double.parseDouble(result1.get(0).toString());
//			   							    basicAmt= basicAmt* usd_rate * exchangeusdrate_in_inr;
//					   						if(minusdcharge >basicAmt)
//											   {
//												   basicAmt=minusdcharge;
//											   }   								
//			   							  }
//			   						   
//	   						  }	
//						 }else if(statusForeignCostal.equals("C"))
//						 {
//							 basicAmt= basicAmt* inr_rate;
//							 if(mininrcharge >basicAmt)
//							   {
//								   basicAmt=mininrcharge;
//							   }
//						 }
//						 else
//						 {
//							 basicAmt=0.00;
//						 }
//  					     
//  					veDtlEBean.setBasic_amt(decim.format(basicAmt));
//  					
//  					 /*
// 					  * ----------------------- BASIC CALCULATION:ENDS------------------------------------------
// 					  */
//  					
//  					
//  				   /*
//					     * ----------------------- EXEMPTION CALCULATION:STARTS------------------------------------------
//					     */
//					    ArrayList<Object> Exempresultlst= (ArrayList<Object>)ForExemptionQueryResultset(ob[3]);
//					 if(Exempresultlst==null || Exempresultlst.size()==0 )
//			        {
//			        	veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//			        	veDtlEBean.setExempcode(exempcode);
//			        	veDtlEBean.setExempdetail(exempdetail);
//			        }
//				        for(int r=0;Exempresultlst!=null && r<Exempresultlst.size();r++)
//			        {
//				        	Object[] obr= (Object[])Exempresultlst.get(r);
//				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//						{
//				        		exempcode="";
//						}
//			    	   else
//			    		exempcode=obr[0].toString();
//				        	
//				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//						{
//				        		exempdetail="";
//						}
//			    	   else
//				        	exempdetail=obr[1].toString();
//				        	   				        	
//				        	if(obr[2]==null || obr[2].toString().trim().equals(""))
//						{
//				        		exemperqty=0.00;
//						}
//			    	   else
//				        	exemperqty=Double.parseDouble(obr[2].toString());
//				        	if(obr[3]==null || obr[3].toString().trim().equals(""))
//						{
//				        		exempuomkey="";
//						}
//			    	   else
//			    		   exempuomkey=obr[3].toString();
//				        	
//				        	
//				        	if(exempuomkey.equals("vs.uom.percent")){
//				        		Exemption_amt= basicAmt * (exemperqty/100);
//				        	    }
//				        	
//				        	veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//				        	veDtlEBean.setExempcode(exempcode);
//				        	veDtlEBean.setExempdetail(exempdetail);
//				        	
//				        
//			        }
//			            /*
//					     * ----------------------- EXEMPTION CALCULATION:ENDS------------------------------------------
//					     */
//  					
//				     /*
//  					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//  					  */
//  				     Double levyamt=0.00;
//  				     totallevyamt=0.00;
//  				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//  				  
//  				if(levyResultlst==null || levyResultlst.size()==0)
//			     {
//			    	 veDtlEBean.setLevy_amt("0.00");
//			     }
//  				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//			        {
//				   			    Object[] obr= (Object[])levyResultlst.get(r);
//				   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//										{
//				   				     	   levycd="";
//										}
//							    	   else
//							    		   levycd=obr[0].toString();
//				   				     	
//				   				     if(obr[1]==null)
//										{
//				   				    	   levyslno=0;
//										}
//							    	   else
//							    		   levyslno=Integer.parseInt(obr[1].toString());
//	
//	
//				   				   
//				   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//									{
//			   				    	   uomcd="";
//									}
//						    	   else 
//						    		   uomcd=obr[2].toString();
//				   				   
//				   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//									{
//			   				    	   unitperqty=0.00;
//									}
//						    	   else 
//						    		   unitperqty= Double.parseDouble(obr[3].toString());
//				   				 
//				   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//									{
//			   				    	   appliratecd="";
//									}
//						    	   else 
//						    		   appliratecd=obr[4].toString();
//				   				 
//				   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//								{
//		   				    	   levydetail="";
//								}
//					    	   else 
//					    		   levydetail=obr[5].toString();
//				   				
//				   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//								{
//		   				    	   uompkey="";
//								}
//					    	   else 
//					    		   uompkey=obr[6].toString();
//				   				
//				   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//								{
//		   				    	   loccatfrom="";
//								}
//					    	   else 
//					    		   loccatfrom=obr[7].toString();
//				   				
//				   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//								{
//				   					loccdto="";
//								}
//					    	   else 
//					    		   loccdto=obr[8].toString();
//				   				
//				   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//								{
//		   				    	   nonperiodholiflag="";
//								}
//					    	   else 
//					    		   nonperiodholiflag=obr[9].toString();
//	    		   
//	    		   if(levyslno>1)
//	    		       {
//							   				if(uompkey.equals("vs.uom.percent"))
//							   				{
//							   					
//							   					if(appliratecd.equals(""))
//							   					{
//							   					  levyamt = basicAmt* (unitperqty/100);
//							   					   VesselEndorsementDetaiLevyEBean vaLevyDtlEBean=new VesselEndorsementDetaiLevyEBean();
//							   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//							   					   vaLevyDtlEBean.setLevy_cd(levycd);
//							   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//							   					   vaLevyDtlEBean.setRate_cd(ratecode);
//							   					   vaLevyDtlEBean.setEndr_sl_no("");
//												   vaLevyDtlEBean.setBill_endr_no("");
//												   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//												   vaLevyDtlEBean.setActual_serv_id(servreqid);
//												 //  vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//												
//												
//												list2.add(vaLevyDtlEBean);
//							   					}							   					
//							   					
//							   				
//							   				}
//							   				
//							   			    totallevyamt += levyamt;
//							   			   
//		  				        	         
//						        
//						                
//				                 }
//							     
//			   				        veDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//			           }
//  				     /*
//  					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//  					  */  
//  					
//  					veDtlEBean.setCancel_amt("0.00");
//  					veDtlEBean.setDetention_amt("0.00");
//  					veDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//  					veDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//  					veDtlEBean.setNot_util_amt("0.00");
//				}
//		        	
//   					
//   					
//   					
//   					
//					}
//					else if(pkey.equals("vs.serviceType.pilotage"))//serviceType // ST/4 //5
//					{
//							
//				   				  if(cancelservicecd.length()>0)
//				     				{
//				  					Object[] obarray={"",""};
//				     					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//				     					if(result==null || result.size()==0)
//				     					{
//				     						obarray[0]="";
//				     						obarray[1]="";
//				     					}			
//				     					else	
//				       					{
//				       						for(int j=0;result!=null && j< result.size();j++)
//				       						{
//				       			                obarray = (Object[])result.get(i);
//				       						}    
//				       					}
//				     					
//				     					if(obarray[0]==null ||obarray[0].toString().equals(""))
//				     					{
//				     						cancelINR=0.00;
//				     					}
//				     					else
//				     					  cancelINR=Double.parseDouble(obarray[0].toString());
//				     					
//				     					if(obarray[1]==null ||obarray[1].toString().equals(""))
//				     					{
//				     						cancelUSD=0.00;
//				     					}
//				     					else
//				     						cancelUSD=Double.parseDouble(obarray[1].toString());
//				  					
//				  					if(statusForeignCostal.equals("F"))
//				  					{
//				  						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//				  						cancellationAmt = cancelUSD * exchangeusdrate_in_inr;
//				  					}
//				  					else if(statusForeignCostal.equals("C"))
//				  					{
//				  						cancellationAmt=cancelINR;
//				  					}
//				     						veDtlEBean.setBasic_amt("0.00");
//				  		   					veDtlEBean.setLevy_amt("0.00");
//				  		   					veDtlEBean.setExmp_amt("0.00");
//				  		   				    veDtlEBean.setDetention_amt("0.00");
//				  		   					veDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//				  		   					veDtlEBean.setBill_amt(decim.format(cancellationAmt));
//				  		   					veDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//				  		   					veDtlEBean.setNot_util_amt("0.00");
//				     				}
//				  				else
//				  				if(notutilized.length() > 0)
//				  				{
//				  					    veDtlEBean.setBasic_amt("0.00");
//				  	   					veDtlEBean.setLevy_amt("0.00");
//				  	   					veDtlEBean.setExmp_amt("0.00");
//				  	   					veDtlEBean.setCancel_amt("0.00");
//				  	   				    veDtlEBean.setDetention_amt("0.00");
//				  	   					veDtlEBean.setBill_amt(decim.format(Double.parseDouble(notutilized)));
//				  	   					veDtlEBean.setBill_due_amt(decim.format(Double.parseDouble(notutilized)));
//				  	   					veDtlEBean.setNot_util_amt(decim.format(Double.parseDouble(notutilized)));
//				  				}
//				  				else
//				  				{       
//				  					
//				  					
//									
//									
//									 /*
//				   					  * ----------------------- BASIC CALCULATION:STARTS------------------------------------------
//				   					  */
//																			
//										     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//										     int size3=resultlst.size();
//										     if(resultlst==null || size3==0)
//										     {
//										    	 perQyt=0.00;
//										    	 inr_rate=0.00;
//										    	 usd_rate=0.00;
//										    	 rateuom="";
//										    	 flagusdToinr=""; 
//										    	 mininrcharge=0.00;
//										    	 minusdcharge=0.00;
//										    	 rate_inr_out = 0.00;
//										    	 rate_usd_out = 0.00;
//										    	 out_convt_usd_to_inr_flag ="";
//										    	 rate_inr_out_min = 0.00;
//										    	 rate_usd_out_min = 0.00;
//										    	
//										     }
//
//										     for(int r=0;resultlst!=null && r<size3;r++)
//										     {
//										    	 Object[] obr= (Object[])resultlst.get(r);
//										    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//													{
//										    		 perQyt=0.00;
//													}
//										    	 else
//										    	     perQyt = Double.parseDouble(obr[0].toString());
//										    	 
//										    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//													{
//										    		 inr_rate=0.00;
//													}
//										    	 else
//										    	     inr_rate = Double.parseDouble(obr[1].toString());
//										    	 
//										    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//													{
//										    		 usd_rate=0.00;
//													}
//										    	 else
//										    	     usd_rate = Double.parseDouble(obr[2].toString());
//										    	 
//										    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//													{
//										    		 rateuom="";
//													}
//										    	 else
//										    	  rateuom =obr[3].toString();
//										    	 
//										    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//											    		 
//										    		  flagusdToinr="N";
//										    	  }
//										    	  else if(obr[4].toString().trim().equals("Y"))
//										    	    flagusdToinr="Y";
//										    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//										    	  {
//										    		  mininrcharge=0.00;
//										    	  }
//										    	  else
//										    	    mininrcharge= Double.parseDouble(obr[5].toString());
//										    	  
//										    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//										    	  {
//										    		  minusdcharge=0.00;
//										    	  }
//										    	  else
//										    	     minusdcharge= Double.parseDouble(obr[6].toString());
//										    	 
//										    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//										    	  {
//										    	     rate_inr_out = 0.00;
//										    	  }
//										    	  else
//										    		  rate_inr_out= Double.parseDouble(obr[7].toString());
//										    	  
//										    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//										    	  {
//										    	     rate_usd_out = 0.00;
//										    	  }
//										    	  else
//										    		  rate_usd_out= Double.parseDouble(obr[8].toString());
//										    	  
//										    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//										    	  {
//										    	     out_convt_usd_to_inr_flag ="N";
//										    	  }
//										    	  else
//										    		  out_convt_usd_to_inr_flag=obr[9].toString();
//										    	  
//										    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//										    	  {
//										    		  rate_inr_out_min = 0.00;
//										    	  }
//										    	  else
//										    		  rate_inr_out_min= Double.parseDouble(obr[10].toString());
//										    	  
//										    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//										    	  {
//										    		  rate_usd_out_min = 0.00;
//										    	  }
//										    	  else
//										    		  rate_usd_out_min= Double.parseDouble(obr[11].toString());
//										     }
//						   					      basicAmt=0.00;
//						   					     basicAmt= grt_mt* perQyt;
//						   					  if(statusForeignCostal.equals("F"))
//												 {
//						   						  
//							   						  if(flagusdToinr.equals("Y"))
//							   						  {
//							   							 basicAmt= basicAmt* usd_rate;
//									   						if(minusdcharge >basicAmt)
//															   {
//																   basicAmt=minusdcharge;
//															   }
//							   						  }
//							   						  else if(flagusdToinr.equals("N"))
//							   						  {
//									   					//---- Conversation of exchange rate:Starts------------
//							   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//							   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//							   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//							   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//							   							  {
//							   								  exchangedt ="";
//							   							  }
//							   							  else
//							   							  {
//							   								  exchangedt=result.get(0).toString();
//							   									   							
//							   							  }
//							   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																										 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																										  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																										  "and DEL_FLAG='N'");
//							   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//							   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//									   							  {
//									   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//					                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//									   							      
//									   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//									   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//									   							    {
//									   							    	exchangeusdrate_in_inr=0.00;
//									   							    }
//									   							    else{
//											   							    exchangeusdrate_in_inr=Double.parseDouble(result2.get(0).toString());
//											   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;//
//													   						if(minusdcharge >basicAmt)
//																			   {
//																				   basicAmt=minusdcharge;
//																			   } 
//									   							    }
//									   							  }
//									   							  else
//									   							  {
//									   								exchangeusdrate_in_inr=Double.parseDouble(result1.get(0).toString());
//									   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//											   						if(minusdcharge >basicAmt)
//																	   {
//																		   basicAmt=minusdcharge;
//																	   }   								
//									   							  }
//									   						   
//							   						  }	
//												 }else if(statusForeignCostal.equals("C"))
//												 {
//													 basicAmt= basicAmt* inr_rate;
//													 if(mininrcharge >basicAmt)
//													   {
//														   basicAmt=mininrcharge;
//													   }
//												 }
//												 else
//												 {
//													 basicAmt=0.00;
//												 }
//						   					     
//						   					veDtlEBean.setBasic_amt(decim.format(basicAmt));
//						   				     /*
//						   					  * ----------------------- BASIC CALCULATION:ENDS------------------------------------------
//						   					  */
//						   					
//						   					veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//						   		
//										
//										 /*
//					   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//					   					  */
//					   				     Double levyamt=0.00;
//					   				     totallevyamt=0.00;
//					   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//					   				  
//					   				if(levyResultlst==null || levyResultlst.size()==0)
//								     {
//								    	 veDtlEBean.setLevy_amt("0.00");
//								     }
//					   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//								        {
//									   			    Object[] obr= (Object[])levyResultlst.get(r);
//									   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//															{
//									   				     	   levycd="";
//															}
//												    	   else
//												    		   levycd=obr[0].toString();
//									   				     	
//									   				     if(obr[1]==null)
//															{
//									   				    	   levyslno=0;
//															}
//												    	   else
//												    		   levyslno=Integer.parseInt(obr[1].toString());
//						
//									   				   
//									   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//														{
//								   				    	   uomcd="";
//														}
//											    	   else 
//											    		   uomcd=obr[2].toString();
//									   				   
//									   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//														{
//								   				    	   unitperqty=0.00;
//														}
//											    	   else 
//											    		   unitperqty=Double.parseDouble(obr[3].toString());
//									   				 
//									   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//														{
//								   				    	   appliratecd="";
//														}
//											    	   else 
//											    		   appliratecd=obr[4].toString();
//									   				 
//									   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//													{
//							   				    	   levydetail="";
//													}
//										    	   else 
//										    		   levydetail=obr[5].toString();
//									   				
//									   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//													{
//							   				    	   uompkey="";
//													}
//										    	   else 
//										    		   uompkey=obr[6].toString();
//									   				
//									   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//													{
//							   				    	   loccatfrom="";
//													}
//										    	   else 
//										    		   loccatfrom=obr[7].toString();
//									   				
//									   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//													{
//									   					loccdto="";
//													}
//										    	   else 
//										    		   loccdto=obr[8].toString();
//									   				
//									   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//													{
//							   				    	   nonperiodholiflag="";
//													}
//										    	   else 
//										    		   nonperiodholiflag=obr[9].toString();
//						    		                
//									   				if(obr[10]==null || obr[10].toString().trim().equals(""))
//													{
//							   				    	   levyrate_inr=0.00;
//													}
//										    	   else 
//										    		   levyrate_inr=Double.parseDouble(obr[10].toString());
//									   				
//									   				if(obr[11]==null || obr[11].toString().trim().equals(""))
//													{
//									   					levyrate_usd=0.00;
//													}
//										    	   else 
//										    		   levyrate_usd=Double.parseDouble(obr[11].toString());
//									   				
//									   				if(levyrate_inr>0.00 || levyrate_usd>0.00)
//									   				{
//									   					if(statusForeignCostal.equals("F"))
//									   					{
//									   						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//									   						levyamt =levyrate_usd * exchangeusdrate_in_inr;
//									   						VesselEndorsementDetaiLevyEBean vaLevyDtlEBean=new VesselEndorsementDetaiLevyEBean();
//									   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//									   					   vaLevyDtlEBean.setLevy_cd(levycd);
//									   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//									   					   vaLevyDtlEBean.setRate_cd(ratecode);
//									   					   vaLevyDtlEBean.setEndr_sl_no("");
//														   vaLevyDtlEBean.setBill_endr_no("");
//														   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//														   vaLevyDtlEBean.setActual_serv_id(servreqid);
//														  // vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//														   list2.add(vaLevyDtlEBean);
//									   					}
//									   					else if(statusForeignCostal.equals("C"))
//									   					{
//									   						levyamt=levyrate_inr;
//									   					   VesselEndorsementDetaiLevyEBean vaLevyDtlEBean=new VesselEndorsementDetaiLevyEBean();
//									   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//									   					   vaLevyDtlEBean.setLevy_cd(levycd);
//									   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//									   					   vaLevyDtlEBean.setRate_cd(ratecode);
//									   					   vaLevyDtlEBean.setEndr_sl_no("");
//														   vaLevyDtlEBean.setBill_endr_no("");
//														   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//														   vaLevyDtlEBean.setActual_serv_id(servreqid);
//														   //vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//														   list2.add(vaLevyDtlEBean);
//									   					}
//									   				}
//						    		   
//									   				else if(uompkey.equals("vs.uom.percent"))
//									   				{
//									   					
//									   					if(appliratecd.equals(""))
//									   					{
//									   					  levyamt = basicAmt* (unitperqty/100);
//									   					   VesselEndorsementDetaiLevyEBean vaLevyDtlEBean=new VesselEndorsementDetaiLevyEBean();
//									   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//									   					   vaLevyDtlEBean.setLevy_cd(levycd);
//									   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//									   					   vaLevyDtlEBean.setRate_cd(ratecode);
//									   					   vaLevyDtlEBean.setEndr_sl_no("");
//														   vaLevyDtlEBean.setBill_endr_no("");
//														   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//														   vaLevyDtlEBean.setActual_serv_id(servreqid);
//														  // vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//														   list2.add(vaLevyDtlEBean);											
//														
//														
//									   					}							   					
//									   					
//									   				
//									   				}
//									   			
//									   			   
//									   			    totallevyamt += levyamt;
//									   			   
//				   				        	         
//								        
//								                
//						                 }
//									     
//					   				     veDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//
//					   				     /*
//					   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//					   					  */ 
//				  					  
//					   				  /*
//					   					  * ----------------------- DETENTION CALCULATION:STARTS------------------------------------------
//					   					  */ 
//					   				        ArrayList<Object> detentionResultlst=  (ArrayList<Object>)forDetentionQueryResultset(ratecode );
//						   				     if(detentionResultlst==null || detentionResultlst.size()==0 )
//						 			        {
//						 			        	veDtlEBean.setDetention_amt(decim.format(detentionAmt));
//					
//						 			        }
//					   				        for(int r=0;detentionResultlst!=null && r<detentionResultlst.size();r++)
//									        {
//									   				        	Object[] obr= (Object[])detentionResultlst.get(r);
//										   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//																	 {
//														   				  detentioncd="";
//																     }
//															         else
//															    	      detentioncd=obr[0].toString();
//										   				        	
//										   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//																	 {
//										   				        		detentionUom="";
//																     }
//															         else
//															    	      detentionUom=obr[1].toString();
//									   				        	
//										   				           if(obr[2]==null || obr[2].toString().trim().equals(""))
//																	 {
//										   				        	   detentionperqty=0.00;
//																	 }
//														    	     else 
//														    		     detentionperqty=Double.parseDouble(obr[2].toString());
//									   				         
//											   				       if(obr[3]==null || obr[3].toString().trim().equals(""))
//																	{
//											   				    	   detentionapplicableupto=0.00;
//																	}
//														    	    else 
//														    		   detentionapplicableupto=Double.parseDouble(obr[3].toString());
//									   				  
//											   				      if(obr[4]==null || obr[4].toString().trim().equals(""))
//																	{
//											   				    	   detentionINR=0.00;
//																	}
//														    	   else 
//														    		   detentionINR=Double.parseDouble(obr[4].toString());
//									   				      
//												   				   if(obr[5]==null || obr[5].toString().trim().equals(""))
//																	{
//											  				    	   detentionUSD=0.00;
//																	}
//														    	   else 
//														    		   detentionUSD=Double.parseDouble(obr[5].toString());
//												   				 Object[] paramlist={servreqid,vessel_no};
//												   				   
//												   				ArrayList<Object> detentionDurationResultlst=	(ArrayList<Object>)forDetentionDurationQueryResultset(paramlist);
//												   				if(detentionDurationResultlst==null || detentionDurationResultlst.size()==0)
//												   				{
////												   					veDtlEBean.setDetention_amt("0.0"); 
//												   					dtn_cd="";
//												   					days=0;
//												   					hours=0;
//												   					minutes=0;
//												   				}
//												   			 for(int t=0;detentionDurationResultlst!=null && t<detentionDurationResultlst.size();t++)
//														        {
//												   				    Object[] obrDtn= (Object[])detentionResultlst.get(t);
//												   				    
//												   				 if(obrDtn[0]==null || obrDtn[0].toString().trim().equals(""))
//																 {
//												   					dtn_cd="";
//															     }
//														         else
//														        	 dtn_cd=obrDtn[0].toString();
//												   				 
//												   				if(obrDtn[1]==null || obrDtn[1].toString().trim().equals(""))
//																 {
//												   					days=0;
//																 }
//													    	     else 
//													    	    	 days=Integer.parseInt(obrDtn[1].toString());
//												   				
//												   				if(obrDtn[2]==null || obrDtn[2].toString().trim().equals(""))
//																 {
//												   					hours=0;
//																 }
//													    	     else 
//													    	    	 hours=Integer.parseInt(obrDtn[2].toString());
//												   				
//												   				if(obrDtn[3]==null || obrDtn[3].toString().trim().equals(""))
//																 {
//												   					minutes=0;
//																 }
//													    	     else 
//													    	    	 minutes=Integer.parseInt(obrDtn[3].toString());
//												   				
//												   				
//												   	                total_Service_detention_time = total_Service_detention_time + (days*24*60) + (hours*60) + minutes; 
//												   	                
//												   	                
//												   				 
//														        }
//												   			
//												   			
//																
//																Double amt = total_Service_detention_time - (detentionperqty*60);
//																String str_amt = Double.toString(amt);
//																
//																int indexOfDecimalPt = str_amt.indexOf('.');
//																if(indexOfDecimalPt > 0)
//																		{
//																	      String leftamt= str_amt.substring(0,indexOfDecimalPt-1);
//																	      String fractionamt=str_amt.substring(indexOfDecimalPt+1);
//																	      int lamt=Integer.parseInt(leftamt);
//																	      int ramt=Integer.parseInt(fractionamt);
//																	      if(ramt>0)								      
//																	       roundedamt =lamt+1;
//																	        amt=Double.parseDouble(Integer.toString(roundedamt));
//																	      
//																		}
//																
//																
//																Query uomQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+detentionUom+"'  and PKEY like 'vs%' ");
//																ArrayList<Object> uomResultlist= (ArrayList<Object>) uomQuery.getResultList();
//																uomdtnPkey ="";
//																if(uomResultlist==null ||uomResultlist.size()==0 || 
//																		uomResultlist.get(0)==null ||uomResultlist.get(0).equals(""))
//																{
//																	uomdtnPkey ="";
//																}	     
//																else
//																{
//																	uomdtnPkey= uomResultlist.get(0).toString();
//																}	
//																
//																if(uomdtnPkey.equals("vs.uom.hour") )
//																{
//																	if(statusForeignCostal.equals("F"))
//																	 {
//																		exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//																		detentionINR=detentionUSD * exchangeusdrate_in_inr;
//																	 }
//																	
//																	amount_First_unit = detentionperqty * detentionINR;
//																	
//																	Double reamt = amt-detentionperqty;
//																	
//																	if(reamt>0) 
//																	{
//																				
//																				ArrayList<Object> recursiveResultlst=  (ArrayList<Object>)forRecursiveDetentionQueryResultset(ratecode );
//															   				     if(recursiveResultlst==null || recursiveResultlst.size()==0)
//															 			        {
//															   				       recursive_detncd="";
//															   				       detn_cd="";
//															   				       uomRecursCd="";
//															   				       detentionRecursperqty=0.00;
//															   				       recursiveINR=0.00;
//															   				       recursiveUSD=0.00;
//														
//															 			        }
//															   				     
//															   				  for(int j=0;recursiveResultlst!=null && j<recursiveResultlst.size();j++)
//																		        {
//																		   			
//														   				         Object[] obrrecsveDtn= (Object[])detentionResultlst.get(j);
//																   				    
//																   				 if(obrrecsveDtn[0]==null || obrrecsveDtn[0].toString().trim().equals(""))
//																				 {
//																   					recursive_detncd="";
//																			     }
//																		         else
//																		        	 recursive_detncd=obrrecsveDtn[0].toString();
//																   				 
//																   				 if(obrrecsveDtn[1]==null || obrrecsveDtn[1].toString().trim().equals(""))
//																				 {
//																   					detn_cd="";
//																			     }
//																		         else
//																		        	 detn_cd=obrrecsveDtn[1].toString();
//																   				 
//																   				if(obrrecsveDtn[2]==null || obrrecsveDtn[2].toString().trim().equals(""))
//																				 {
//																   					uomRecursCd="";
//																			     }
//																		         else
//																		        	 uomRecursCd=obrrecsveDtn[2].toString();
//																   				
//																   				if(obrrecsveDtn[3]==null || obrrecsveDtn[3].toString().trim().equals(""))
//																				 {
//																   					 detentionRecursperqty=0.00;
//																			     }
//																		         else
//																		        	 detentionRecursperqty=Double.parseDouble(obrrecsveDtn[3].toString());
//																   				
//																   				if(obrrecsveDtn[4]==null || obrrecsveDtn[4].toString().trim().equals(""))
//																				 {
//																   					recursiveINR=0.00;
//																			     }
//																		         else
//																		        	 recursiveINR=Double.parseDouble(obrrecsveDtn[4].toString());
//																   				
//																   				if(obrrecsveDtn[5]==null || obrrecsveDtn[5].toString().trim().equals(""))
//																				 {
//																   					recursiveUSD=0.00;
//																			     }
//																		         else
//																		        	 recursiveUSD=Double.parseDouble(obrrecsveDtn[5].toString());
//																   				
//																   				Query uomrecursiveQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+uomRecursCd+"'  and PKEY like 'vs%' ");
//																				ArrayList<Object> uomrecursiveResultlist= (ArrayList<Object>) uomrecursiveQuery.getResultList();
//																				uomrecursvedtnPkey ="";
//																				if(uomrecursiveResultlist==null ||uomrecursiveResultlist.size()==0 || 
//																						uomrecursiveResultlist.get(0)==null ||uomrecursiveResultlist.get(0).equals(""))
//																				{
//																					uomrecursvedtnPkey ="";
//																				}	     
//																				else
//																				{
//																					uomrecursvedtnPkey= uomrecursiveResultlist.get(0).toString();
//																				}	
//																   				
//																						if(uomrecursvedtnPkey.equals("vs.uom.hour"))
//																						{
//																							
//																							if(statusForeignCostal.equals("F"))
//																							 {
//																								exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//																								recursiveINR=recursiveUSD * exchangeusdrate_in_inr;
//																							 }
//																							
//																							amount_Next_unit = reamt * (recursiveINR/detentionRecursperqty); 
//																						}//end of checking if minutes
//																				
//															                }//end of for loop of recursive detention
//
//																	
//																	}//end of reamt checking		     
//																	
//													            }//end of if hour checking
//															
//												Double	total_detention_amount= (amount_First_unit + amount_Next_unit);		
//												veDtlEBean.setDetention_amt(decim.format(total_detention_amount));
//									        }
//					   				         
//					   				     /*
//					   					  * ----------------------- DETENTION CALCULATION:ENDS------------------------------------------
//					   					  */ 
//				     					
//				     					veDtlEBean.setCancel_amt("0.00");
//				     					veDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//				     					veDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//				     					veDtlEBean.setNot_util_amt("0.00");
//				     					
//				     				    
//				  				}		
//						
//						
//					}
//					else if(pkey.equals("vs.serviceType.shifting"))//ServiceType //ST/7 // 6
//					{
//						  
//			   				  if(cancelservicecd.length()>0)
//			     				{
//			  					Object[] obarray={"",""};
//			     					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//			     					if(result==null || result.size()==0)
//			     					{
//			     						obarray[0]="";
//			     						obarray[1]="";
//			     					}			
//			     					else	
//			       					{
//			       						for(int j=0;result!=null && j< result.size();j++)
//			       						{
//			       			                obarray = (Object[])result.get(i);
//			       						}    
//			       					}
//			     					
//			     					if(obarray[0]==null ||obarray[0].toString().equals(""))
//			     					{
//			     						cancelINR=0.00;
//			     					}
//			     					else
//			     					  cancelINR=Double.parseDouble(obarray[0].toString());
//			     					
//			     					if(obarray[1]==null ||obarray[1].toString().equals(""))
//			     					{
//			     						cancelUSD=0.00;
//			     					}
//			     					else
//			     						cancelUSD=Double.parseDouble(obarray[1].toString());
//			  					
//			  					if(statusForeignCostal.equals("F"))
//			  					{
//			  						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//			  						cancellationAmt = cancelUSD * exchangeusdrate_in_inr;
//			  					}
//			  					else if(statusForeignCostal.equals("C"))
//			  					{
//			  						cancellationAmt=cancelINR;
//			  					}
//			     						veDtlEBean.setBasic_amt("0.00");
//			  		   					veDtlEBean.setLevy_amt("0.00");
//			  		   					veDtlEBean.setExmp_amt("0.00");
//			  		   				    veDtlEBean.setDetention_amt("0.00");
//			  		   					veDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//			  		   					veDtlEBean.setBill_amt(decim.format(cancellationAmt));
//			  		   					veDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//			  		   					veDtlEBean.setNot_util_amt("0.00");
//			     				}
//			  				else
//			  				if(notutilized.length() > 0)
//			  				{
//			  					    veDtlEBean.setBasic_amt("0.00");
//			  	   					veDtlEBean.setLevy_amt("0.00");
//			  	   					veDtlEBean.setExmp_amt("0.00");
//			  	   					veDtlEBean.setCancel_amt("0.00");
//			  	   				    veDtlEBean.setDetention_amt("0.00");
//			  	   					veDtlEBean.setBill_amt(decim.format(Double.parseDouble(notutilized)));
//			  	   					veDtlEBean.setBill_due_amt(decim.format(Double.parseDouble(notutilized)));
//			  	   					veDtlEBean.setNot_util_amt(decim.format(Double.parseDouble(notutilized)));
//			  				}
//			  				else
//			  				{
//			  					  
//
//								 /*
//			   					  * ----------------------- BASIC CALCULATION:STARTS------------------------------------------
//			   					  */
//								
//								  // for Basic Calculation for Shifting--------------------------------------------------------------------									
//								
//								
//							     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//							     int size3=resultlst.size();
//							     if(resultlst==null || size3==0)
//							     {
//							    	 perQyt=0.00;
//							    	 inr_rate=0.00;
//							    	 usd_rate=0.00;
//							    	 rateuom="";
//							    	 flagusdToinr=""; 
//							    	 mininrcharge=0.00;
//							    	 minusdcharge=0.00;
//							    	 rate_inr_out = 0.00;
//							    	 rate_usd_out = 0.00;
//							    	 out_convt_usd_to_inr_flag ="";
//							    	 rate_inr_out_min = 0.00;
//							    	 rate_usd_out_min = 0.00;
//							    	
//							     }
//							     for(int r=0;resultlst!=null && r<size3;r++)
//							     {
//							    	 Object[] obr= (Object[])resultlst.get(r);
//							    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//										{
//							    		 perQyt=0.00;
//										}
//							    	 else
//							    	     perQyt =Double.parseDouble(obr[0].toString());
//							    	 
//							    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//										{
//							    		 inr_rate=0.00;
//										}
//							    	 else
//							    	     inr_rate =Double.parseDouble(obr[1].toString());
//							    	 
//							    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//										{
//							    		 usd_rate=0.00;
//										}
//							    	 else
//							    	     usd_rate =Double.parseDouble(obr[2].toString());
//							    	 
//							    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//										{
//							    		 rateuom="";
//										}
//							    	 else
//							    	  rateuom =obr[3].toString();
//							    	 
//							    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//								    		 
//							    		  flagusdToinr="N";
//							    	  }
//							    	  else if(obr[4].toString().trim().equals("Y"))
//							    	    flagusdToinr="Y";
//							    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//							    	  {
//							    		  mininrcharge=0.00;
//							    	  }
//							    	  else
//							    	    mininrcharge=Double.parseDouble(obr[5].toString());
//							    	  
//							    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//							    	  {
//							    		  minusdcharge=0.00;
//							    	  }
//							    	  else
//							    	     minusdcharge= Double.parseDouble(obr[6].toString());
//							    	 
//							    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//							    	  {
//							    	     rate_inr_out = 0.00;
//							    	  }
//							    	  else
//							    		  rate_inr_out= Double.parseDouble(obr[7].toString());
//							    	  
//							    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//							    	  {
//							    	     rate_usd_out = 0.00;
//							    	  }
//							    	  else
//							    		  rate_usd_out= Double.parseDouble(obr[8].toString());
//							    	  
//							    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//							    	  {
//							    	     out_convt_usd_to_inr_flag ="N";
//							    	  }
//							    	  else
//							    		  out_convt_usd_to_inr_flag=obr[9].toString();
//							    	  
//							    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//							    	  {
//							    		  rate_inr_out_min = 0.00;
//							    	  }
//							    	  else
//							    		  rate_inr_out_min= Double.parseDouble(obr[10].toString());
//							    	  
//							    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//							    	  {
//							    		  rate_usd_out_min = 0.00;
//							    	  }
//							    	  else
//							    		  rate_usd_out_min= Double.parseDouble(obr[11].toString());
//							    }
//									     
//							     
//							              basicAmt=0.00;
//							              if(statusForeignCostal.equals("F"))
//											 {
//					   						  
//						   						  if(flagusdToinr.equals("Y"))
//						   						  {
//						   							 basicAmt= basicAmt* usd_rate;
//								   						if(minusdcharge >basicAmt)
//														   {
//															   basicAmt=minusdcharge;
//														   }
//						   						  }
//						   						  else if(flagusdToinr.equals("N"))
//						   						  {
//								   					//---- Conversation of exchange rate:Starts------------
//						   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//						   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//						   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//						   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//						   							  {
//						   								  exchangedt ="";
//						   							  }
//						   							  else
//						   							  {
//						   								  exchangedt=result.get(0).toString();
//						   									   							
//						   							  }
//						   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																									 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																									  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																									  "and DEL_FLAG='N'");
//						   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//						   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//								   							  {
//								   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//				                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//								   							      
//								   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//								   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//								   							    {
//								   							    	exchangeusdrate_in_inr=0.00;
//								   							    }
//								   							    else{
//										   							    exchangeusdrate_in_inr=Double.parseDouble(result2.get(0).toString());
//										   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//												   						if(minusdcharge >basicAmt)
//																		   {
//																			   basicAmt=minusdcharge;
//																		   } 
//								   							    }
//								   							  }
//								   							  else
//								   							  {
//								   								exchangeusdrate_in_inr=Double.parseDouble(result1.get(0).toString());
//								   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//										   						if(minusdcharge >basicAmt)
//																   {
//																	   basicAmt=minusdcharge;
//																   }   								
//								   							  }
//								   						   
//						   						  }	
//											 }else if(statusForeignCostal.equals("C"))
//									 {
//										 basicAmt= basicAmt* inr_rate;
//										 if(mininrcharge >basicAmt)
//										   {
//											   basicAmt=mininrcharge;
//										   }
//										 
//									 }
//									 else
//									 {
//										 basicAmt=0.00;
//									 }
//									   
//									     veDtlEBean.setBasic_amt(decim.format(basicAmt));
//									    
//									     /*
//					   					  * ----------------------- BASIC CALCULATION:ENDS------------------------------------------
//					   					  */
//									     
//									     veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//				
//								
//									     /*
//					   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//					   					  */
//					   				     Double levyamt=0.00;
//					   				     totallevyamt=0.00;
//					   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//					   				 
//					   				if(levyResultlst==null || levyResultlst.size()==0)
//								     {
//								    	 veDtlEBean.setLevy_amt("0.00");
//								     }
//					   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//								        {
//									   			    Object[] obr= (Object[])levyResultlst.get(r);
//									   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//															{
//									   				     	   levycd="";
//															}
//												    	   else
//												    		   levycd=obr[0].toString();
//									   				     	
//									   				     if(obr[1]==null)
//															{
//									   				    	   levyslno=0;
//															}
//												    	   else
//												    		   levyslno=Integer.parseInt(obr[1].toString());
//						
//									   				   
//									   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//														{
//								   				    	   uomcd="";
//														}
//											    	   else 
//											    		   uomcd=obr[2].toString();
//									   				   
//									   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//														{
//								   				    	   unitperqty=0.00;
//														}
//											    	   else 
//											    		   unitperqty=Double.parseDouble(obr[3].toString());
//									   				 
//									   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//														{
//								   				    	   appliratecd="";
//														}
//											    	   else 
//											    		   appliratecd=obr[4].toString();
//									   				 
//									   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//													{
//							   				    	   levydetail="";
//													}
//										    	   else 
//										    		   levydetail=obr[5].toString();
//									   				
//									   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//													{
//							   				    	   uompkey="";
//													}
//										    	   else 
//										    		   uompkey=obr[6].toString();
//									   				
//									   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//													{
//							   				    	   loccatfrom="";
//													}
//										    	   else 
//										    		   loccatfrom=obr[7].toString();
//									   				
//									   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//													{
//									   					loccdto="";
//													}
//										    	   else 
//										    		   loccdto=obr[8].toString();
//									   				
//									   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//													{
//							   				    	   nonperiodholiflag="";
//													}
//										    	   else 
//										    		   nonperiodholiflag=obr[9].toString();
//									   				
//									   				if(obr[13]==null || obr[13].toString().trim().equals(""))
//													{
//							   				    	   dustcargoflag="";
//													}
//										    	   else 
//										    		   dustcargoflag=obr[13].toString();
//									   				
//									   				if(obr[14]==null || obr[14].toString().trim().equals(""))
//													{
//							   				    	   cargohandlecharge=0.00;
//													}
//										    	   else 
//										    		   cargohandlecharge=Double.parseDouble(obr[14].toString());
//						    		   
//						    		              
//									   		
//						    		               //---------- Common levy calculation for all (shifting service)
//									   				if(uompkey.equals("vs.uom.percent"))
//									   				{
//									   					if(appliratecd.equals(""))
//									   					{
//									   						
//									   					  levyamt = basicAmt* (unitperqty/100);
//									   					   
//									   					}	
//									   					else if(appliratecd.length()>0)
//									   					{
//									   						Query applicableRateQuery = em.createNativeQuery("select (a.UNIT_APPLICABLE_PER * "+grt_mt+") "+
//						                                            " from VS_M_NORMAL_RATE a where a.RATE_CD ='"+appliratecd+"' ");
//															applicableRateQuery.setParameter(1, ob[3].toString());
//															ArrayList<Object> applicableRateResultlist1= (ArrayList<Object>) applicableRateQuery.getResultList();
//															if(applicableRateResultlist1==null ||applicableRateResultlist1.size()==0 || applicableRateResultlist1.get(0)==null ||applicableRateResultlist1.get(0).equals(""))
//															{
//															applicableRateShift = 0.00;
//															}
//															else
//															{
//															applicableRateShift=Double.parseDouble(applicableRateResultlist1.get(0).toString());
//															}
//															levyamt=applicableRateShift * (unitperqtyLevy/100);
//															//vaLevyDtlEBean.setLevy_amt(Double.toString(levyamt));
//									   						
//									   					}
//									   				 if(loccdto.length()!=0)
//							    		               {
//							    		            	   Query locCdToQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+loccdto+"'  and PKEY like 'vs%' ");
//							    		            	   ArrayList<Object> lockeyresult =(ArrayList<Object>)locCdToQuery.getResultList();
//							    		            	   
//							    		            	   if(lockeyresult!=null)
//							    		            	   {
//							    		            		   if(lockeyresult.get(0).toString().equals("vs.locMaster.berth8"))
//							    		            		   {
//							    		            			   if(dustcargoflag.equals("Y"))
//							    		            			   {
//							    		            				   levyamt += cargohandlecharge * 1;// hard code// 1= Cargo tonnnage  in respective dusty cargo    
//							    		            				   /*  to do*/
//							    		            			   }
//							    		            		   }
//							    		            	   }
//							    		               }
//									   				   VesselEndorsementDetaiLevyEBean vaLevyDtlEBean=new VesselEndorsementDetaiLevyEBean();				   					
//									   				   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//								   					   vaLevyDtlEBean.setLevy_cd(levycd);
//								   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//								   					   vaLevyDtlEBean.setRate_cd(ratecode);
//								   					   vaLevyDtlEBean.setEndr_sl_no("");
//													   vaLevyDtlEBean.setBill_endr_no("");
//													   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//													   vaLevyDtlEBean.setActual_serv_id(servreqid);
//													   //vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//												
//													   list2.add(vaLevyDtlEBean);
//									   				}
//									   				
//									   			    totallevyamt += levyamt;
//									
//						                 }
//									     
//					   				     veDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//
//					   				     /*
//					   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//					   					  */ 
//			     					veDtlEBean.setCancel_amt("0.00");
//			     					veDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//			     					veDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//			     					veDtlEBean.setNot_util_amt("0.00");
//			     					veDtlEBean.setDetention_amt("0.00");
//			  				}
//			   				
//							     
//					}
//					else if(pkey.equals("vs.serviceType.tugHire")) //ServiceType //ST/8 // 7
//					{
//				   				    
//	   				    if(cancelservicecd.length()>0)
//	     				{
//	  					Object[] obarray={"",""};
//	     					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//	     					if(result==null || result.size()==0 )
//	     					{
//	     						obarray[0]="";
//	     						obarray[1]="";
//	     					}			
//	     					else	
//	       					{
//	       						for(int j=0;result!=null && j< result.size();j++)
//	       						{
//	       			                obarray = (Object[])result.get(i);
//	       						}    
//	       					}
//	     					
//	     					if(obarray[0]==null ||obarray[0].toString().equals(""))
//	     					{
//	     						cancelINR=0.00;
//	     					}
//	     					else
//	     					  cancelINR=Double.parseDouble(obarray[0].toString());
//	     					
//	     					if(obarray[1]==null ||obarray[1].toString().equals(""))
//	     					{
//	     						cancelUSD=0.00;
//	     					}
//	     					else
//	     						cancelUSD=Double.parseDouble(obarray[1].toString());
//	  					
//	  					if(statusForeignCostal.equals("F"))
//	  					{
//	  						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//	  						cancellationAmt = cancelUSD* exchangeusdrate_in_inr;
//	  					}
//	  					else if(statusForeignCostal.equals("C"))
//	  					{
//	  						cancellationAmt=cancelINR;
//	  					}
//	     						veDtlEBean.setBasic_amt("0.00");
//	  		   					veDtlEBean.setLevy_amt("0.00");
//	  		   					veDtlEBean.setExmp_amt("0.00");
//	  		   				    veDtlEBean.setDetention_amt("0.00");
//	  		   					veDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//	  		   					veDtlEBean.setBill_amt(decim.format(cancellationAmt));
//	  		   					veDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//	  		   					veDtlEBean.setNot_util_amt("0.00");
//	     				}
//	  				else
//	  				if(notutilized.length() > 0)
//	  				{
//	  					    veDtlEBean.setBasic_amt("0.00");
//	  	   					veDtlEBean.setLevy_amt("0.00");
//	  	   					veDtlEBean.setExmp_amt("0.00");
//	  	   					veDtlEBean.setCancel_amt("0.00");
//	  	   				    veDtlEBean.setDetention_amt("0.00");
//	  	   					veDtlEBean.setBill_amt(decim.format(Double.parseDouble(notutilized)));
//	  	   					veDtlEBean.setBill_due_amt(decim.format(Double.parseDouble(notutilized)));
//	  	   					veDtlEBean.setNot_util_amt(decim.format(Double.parseDouble(notutilized)));
//	  				}
//	  				else
//	  				{
//	  					  
//	  					/*
//	   					  * ----------------------- BASIC CALCULATION:STARTS------------------------------------------
//	   					  */
//						// Calculation of Basic Amount for tughire----------
//						
//						 ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//					     int size3=resultlst.size();
//					     if(resultlst==null || size3==0)
//					     {
//					    	 perQyt=0.00;
//					    	 inr_rate=0.00;
//					    	 usd_rate=0.00;
//					    	 rateuom="";
//					    	 flagusdToinr=""; 
//					    	 mininrcharge=0.00;
//					    	 minusdcharge=0.00;
//					    	 rate_inr_out = 0.00;
//					    	 rate_usd_out = 0.00;
//					    	 out_convt_usd_to_inr_flag ="";
//					    	 rate_inr_out_min = 0.00;
//					    	 rate_usd_out_min = 0.00;
//					    	
//					     }
//					     for(int r=0;resultlst!=null && r<size3;r++)
//					     {
//					    	 Object[] obr= (Object[])resultlst.get(r);
//					    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//								{
//					    		 perQyt=0.00;
//								}
//					    	 else
//					    	     perQyt =Double.parseDouble(obr[0].toString());
//					    	 
//					    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//								{
//					    		 inr_rate=0.00;
//								}
//					    	 else
//					    	     inr_rate =Double.parseDouble(obr[1].toString());
//					    	 
//					    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//								{
//					    		 usd_rate=0.00;
//								}
//					    	 else
//					    	     usd_rate =Double.parseDouble(obr[2].toString());
//					    	 
//					    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//								{
//					    		 rateuom="";
//								}
//					    	 else
//					    	  rateuom =obr[3].toString();
//					    	 
//					    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//						    		 
//					    		  flagusdToinr="N";
//					    	  }
//					    	  else if(obr[4].toString().trim().equals("Y"))
//					    	    flagusdToinr="Y";
//					    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//					    	  {
//					    		  mininrcharge=0.00;
//					    	  }
//					    	  else
//					    	    mininrcharge=Double.parseDouble(obr[5].toString());
//					    	  
//					    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//					    	  {
//					    		  minusdcharge=0.00;
//					    	  }
//					    	  else
//					    	     minusdcharge= Double.parseDouble(obr[6].toString());
//					    	 
//					    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//					    	  {
//					    	     rate_inr_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_inr_out= Double.parseDouble(obr[7].toString());
//					    	  
//					    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//					    	  {
//					    	     rate_usd_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out= Double.parseDouble(obr[8].toString());
//					    	  
//					    	  if(obr[9]==null || obr[9].toString().trim().equals("")|| obr[9].toString().trim().equals("N"))
//					    	  {
//					    	     out_convt_usd_to_inr_flag ="N";
//					    	  }
//					    	  else
//					    		  out_convt_usd_to_inr_flag=obr[9].toString();
//					    	  
//					    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//					    	  {
//					    		  rate_inr_out_min = 0.00;
//					    	  }
//					    	  else
//					    		  rate_inr_out_min= Double.parseDouble(obr[10].toString());
//					    	  
//					    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//					    	  {
//					    		  rate_usd_out_min = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out_min= Double.parseDouble(obr[11].toString());
//					     }
//	   					     basicAmt=0.00;
//	   					     
//	   					     
//	   					    Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"'  and PKEY like 'vs%' ");
//							ArrayList<Object> uompercentResultlist1= (ArrayList<Object>) uompercentQuery.getResultList();
//							String uomPkey ="";
//							if(uompercentResultlist1==null ||uompercentResultlist1.size()==0 || 
//							   uompercentResultlist1.get(0)==null ||uompercentResultlist1.get(0).equals(""))
//							{
//							  uomPkey ="";
//							}	     
//							else
//							{
//								uomPkey= uompercentResultlist1.get(0).toString();
//							}
//							
//							
//							if(uomPkey.equals("vs.uom.hour"))
//							{
//								int roundedhour=0;
//								BigDecimal hour  = totalServicePeriodInHr(servreqid);
//								String hr = hour.toString();
//								
//								int indexOfDecimalPt = hr.indexOf('.');
//								if(indexOfDecimalPt > 0)
//										{
//									      String lefthr= hr.substring(0,indexOfDecimalPt-1);
//									      String fractionhr=hr.substring(indexOfDecimalPt+1);
//									      int lhr=Integer.parseInt(lefthr);
//									      int rhr=Integer.parseInt(fractionhr);
//									      if(rhr>0)								      
//									       roundedhour =lhr+1;
//									      
//										}
//								else  {
//								    roundedhour =Integer.parseInt(hr);
//							       }
//						   			basicAmt= roundedhour * perQyt;
//							}
////							else if(uomPkey.equals("vs.uom.grt"))
////							{
////	   					     basicAmt= grt_mt* perQyt;
////							}
//							
//							
//	   					     
//							if(statusForeignCostal.equals("F"))
//							 {
//	   						  
//		   						  if(flagusdToinr.equals("Y"))
//		   						  {
//		   							 basicAmt= basicAmt* usd_rate;
//				   						if(minusdcharge >basicAmt)
//										   {
//											   basicAmt=minusdcharge;
//										   }
//		   						  }
//		   						  else if(flagusdToinr.equals("N"))
//		   						  {
//				   					//---- Conversation of exchange rate:Starts------------
//		   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//		   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//		   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//		   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//		   							  {
//		   								  exchangedt ="";
//		   							  }
//		   							  else
//		   							  {
//		   								  exchangedt=result.get(0).toString();
//		   									   							
//		   							  }
//		   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																					 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																					  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																					  "and DEL_FLAG='N'");
//		   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//		   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//				   							  {
//				   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//                                                                                            " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//				   							      
//				   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//				   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//				   							    {
//				   							    	exchangeusdrate_in_inr=0.00;
//				   							    }
//				   							    else{
//						   							    exchangeusdrate_in_inr=Double.parseDouble(result2.get(0).toString());
//						   							    basicAmt= basicAmt * usd_rate *exchangeusdrate_in_inr;
//								   						if(minusdcharge >basicAmt)
//														   {
//															   basicAmt=minusdcharge;
//														   } 
//				   							    }
//				   							  }
//				   							  else
//				   							  {
//				   								exchangeusdrate_in_inr=Double.parseDouble(result1.get(0).toString());
//				   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//						   						if(minusdcharge >basicAmt)
//												   {
//													   basicAmt=minusdcharge;
//												   }   								
//				   							  }
//				   						   
//		   						  }	
//							 }else if(statusForeignCostal.equals("C"))
//							 {
//								 basicAmt= basicAmt* inr_rate;
//								 if(mininrcharge >basicAmt)
//								   {
//									   basicAmt=mininrcharge;
//								   }
//							 }
//							 else
//							 {
//								 basicAmt=0.00;
//							 }
//	   					     
//	   					veDtlEBean.setBasic_amt(decim.format(basicAmt));
//	   				     /*
//	   					  * ----------------------- BASIC CALCULATION:ENDS------------------------------------------
//	   					  */
//	   					
//	   					veDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//	   					
//	   					
//	   					 /*
//	   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//	   					  */
//	   				     Double levyamt=0.00;
//	   				     totallevyamt=0.00;
//	   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//	   				  
//	   				if(levyResultlst==null || levyResultlst.size()==0)
//				     {
//				    	 veDtlEBean.setLevy_amt("0.00");
//				     }
//	   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//				        {
//					   			    
//						   					  Object[] obr= (Object[])levyResultlst.get(r);
//										   		if(obr[0]==null || obr[0].toString().trim().equals(""))
//													{
//										   				  levycd="";
//													}
//											    else
//													levycd=obr[0].toString();
//										   				     	
//										   				     if(obr[1]==null)
//																{
//										   				    	   levyslno=0;
//																}
//													    	   else
//													    		   levyslno=Integer.parseInt(obr[1].toString());
//							
//							
//										   				   
//										   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//															{
//									   				    	   uomcd="";
//															}
//												    	   else 
//												    		   uomcd=obr[2].toString();
//										   				   
//										   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//															{
//									   				    	   unitperqty=0.00;
//															}
//												    	   else 
//												    		   unitperqty=Double.parseDouble(obr[3].toString());
//										   				 
//										   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//															{
//									   				    	   appliratecd="";
//															}
//												    	   else 
//												    		   appliratecd=obr[4].toString();
//										   				 
//										   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//														{
//								   				    	   levydetail="";
//														}
//											    	   else 
//											    		   levydetail=obr[5].toString();
//										   				
//										   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//														{
//								   				    	   uompkey="";
//														}
//											    	   else 
//											    		   uompkey=obr[6].toString();
//										   				
//										   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//														{
//								   				    	   loccatfrom="";
//														}
//											    	   else 
//											    		   loccatfrom=obr[7].toString();
//										   				
//										   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//														{
//								   				    	   loccdto="";
//														}
//											    	   else 
//											    		   loccdto=obr[8].toString();
//										   				
//										   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//														{
//								   				    	   nonperiodholiflag="";
//														}
//											    	   else 
//											    		   nonperiodholiflag=obr[9].toString();
//										   				
//										   				if(obr[10]==null || obr[10].toString().trim().equals(""))
//														{
//								   				    	   levyrate_inr=0.00;
//														}
//											    	   else 
//											    		   levyrate_inr=Double.parseDouble(obr[10].toString());
//										   				
//										   				if(obr[11]==null || obr[11].toString().trim().equals(""))
//														{
//										   					levyrate_usd=0.00;
//														}
//											    	   else 
//											    		   levyrate_usd=Double.parseDouble(obr[11].toString());
//										   				
//										   				if(obr[12]==null || obr[12].toString().trim().equals(""))
//														{
//								   				    	   partteherofflag="";
//														}
//											    	   else 
//											    		   partteherofflag=obr[12].toString();
//										   				
//										   
//										   				
//										   			 levyamt=0.00;   				
//										   				
//										  if(uompkey.equals("vs.uom.hour") )	
//										  {
//											  int roundedhour=0; 
//											  int levyhour=0;
//											  
//											  BigDecimal hour  = totalServicePeriodInHr(servreqid);
//											  String hr = hour.toString();
//											
//											int indexOfDecimalPt = hr.indexOf('.');
//											if(indexOfDecimalPt > 0)
//													{
//												      String lefthr= hr.substring(0,indexOfDecimalPt-1);
//												      String fractionhr=hr.substring(indexOfDecimalPt+1);
//												      int lhr=Integer.parseInt(lefthr);
//												      int rhr=Integer.parseInt(fractionhr);
//												      if(rhr>0)								      
//												       roundedhour =lhr+1;
//												      
//													}
//											else   {
//											    roundedhour =Integer.parseInt(hr);
//										       }
//											 
//											if(partteherofflag.equals("Y"))
//											{
//												levyhour=roundedhour;
//											}
//											else
//											{
//												levyhour = Integer.parseInt(hour.toString());
//											}
//											 if(statusForeignCostal.equals("F"))
//											 {
//												 exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//												 levyamt=	unitperqty*	levyrate_usd* exchangeusdrate_in_inr *levyhour;	
//												 
//											 }				
//											 else if(statusForeignCostal.equals("C"))
//											 {
//												 levyamt=	unitperqty*	levyrate_inr *levyhour;	
//												 
//											 }
//											 
//											 totallevyamt +=levyamt;
//											 VesselEndorsementDetaiLevyEBean vaLevyDtlEBean=new VesselEndorsementDetaiLevyEBean();
//											   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//						   					   vaLevyDtlEBean.setLevy_cd(levycd);
//						   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//						   					   vaLevyDtlEBean.setRate_cd(ratecode);
//						   					   vaLevyDtlEBean.setEndr_sl_no("");
//											   vaLevyDtlEBean.setBill_endr_no("");
//											   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//											   vaLevyDtlEBean.setActual_serv_id(servreqid);
//											  // vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//						                       list2.add(vaLevyDtlEBean); 
//										  }
//							    		   
//										  if(levyslno==2 && loccatfrom.length()>0 && servplanloc_cat_cd1!=loccatfrom )	
//										  {
//											 // to do
//											 
//											//  totallevyamt +=levyamt;
//										  }
//										   else
//							    		       {
//													   				if(uompkey.equals("vs.uom.percent"))
//													   				{
//													   					
//													   					if(appliratecd.equals(""))
//													   					{
//													   					  levyamt = basicAmt* (unitperqty/100);
//													   					   VesselEndorsementDetaiLevyEBean vaLevyDtlEBean=new VesselEndorsementDetaiLevyEBean();
//													   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//													   					   vaLevyDtlEBean.setLevy_cd(levycd);
//													   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//													   					   vaLevyDtlEBean.setRate_cd(ratecode);
//													   					   vaLevyDtlEBean.setEndr_sl_no("");
//																		   vaLevyDtlEBean.setBill_endr_no("");
//																		   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//																		   vaLevyDtlEBean.setActual_serv_id(servreqid);
//																		 //  vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//													                       list2.add(vaLevyDtlEBean);			
//															        	}							   					
//													 	              
//													   				}
//															    totallevyamt += levyamt;
//													 
//										                 }
//													     
//									   				        veDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//									   				        
//									   				      
//				        }   //end of levy for       
//				           
//	   				     /*
//	   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//	   					  */ 
//	   				  
//	   				     /*
//	   					  * ----------------------- DETENTION CALCULATION:STARTS------------------------------------------
//	   					  */ 
//	   				        ArrayList<Object> detentionResultlst=  (ArrayList<Object>)forDetentionQueryResultset(ratecode );
//		   				     if(detentionResultlst==null || detentionResultlst.size()==0 )
//		 			        {
//		 			        	veDtlEBean.setDetention_amt(decim.format(detentionAmt));
//	
//		 			        }
//	   				        for(int r=0;detentionResultlst!=null && r<detentionResultlst.size();r++)
//					        {
//					   				        	Object[] obr= (Object[])detentionResultlst.get(r);
//						   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//													 {
//										   				  detentioncd="";
//												     }
//											         else
//											    	      detentioncd=obr[0].toString();
//						   				        	
//						   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//													 {
//						   				        		detentionUom="";
//												     }
//											         else
//											    	      detentionUom=obr[1].toString();
//					   				        	
//						   				           if(obr[2]==null || obr[2].toString().trim().equals(""))
//													 {
//						   				        	   detentionperqty=0.00;
//													 }
//										    	     else 
//										    		     detentionperqty=Double.parseDouble(obr[2].toString());
//					   				         
//							   				       if(obr[3]==null || obr[3].toString().trim().equals(""))
//													{
//							   				    	   detentionapplicableupto=0.00;
//													}
//										    	    else 
//										    		   detentionapplicableupto=Double.parseDouble(obr[3].toString());
//					   				  
//							   				      if(obr[4]==null || obr[4].toString().trim().equals(""))
//													{
//							   				    	   detentionINR=0.00;
//													}
//										    	   else 
//										    		   detentionINR=Double.parseDouble(obr[4].toString());
//					   				      
//								   				   if(obr[5]==null || obr[5].toString().trim().equals(""))
//													{
//							  				    	   detentionUSD=0.00;
//													}
//										    	   else 
//										    		   detentionUSD=Double.parseDouble(obr[5].toString());
//								   				 Object[] paramlist={servreqid,vessel_no};
//								   				   
//								   				ArrayList<Object> detentionDurationResultlst=	(ArrayList<Object>)forDetentionDurationQueryResultset(paramlist);
//								   				if(detentionDurationResultlst==null || detentionDurationResultlst.size()==0)
//								   				{
////								   					veDtlEBean.setDetention_amt("0.0"); 
//								   					dtn_cd="";
//								   					days=0;
//								   					hours=0;
//								   					minutes=0;
//								   				}
//								   			 for(int t=0;detentionDurationResultlst!=null && t<detentionDurationResultlst.size();t++)
//										        {
//								   				    Object[] obrDtn= (Object[])detentionResultlst.get(t);
//								   				    
//								   				 if(obrDtn[0]==null || obrDtn[0].toString().trim().equals(""))
//												 {
//								   					dtn_cd="";
//											     }
//										         else
//										        	 dtn_cd=obrDtn[0].toString();
//								   				 
//								   				if(obrDtn[1]==null || obrDtn[1].toString().trim().equals(""))
//												 {
//								   					days=0;
//												 }
//									    	     else 
//									    	    	 days=Integer.parseInt(obrDtn[1].toString());
//								   				
//								   				if(obrDtn[2]==null || obrDtn[2].toString().trim().equals(""))
//												 {
//								   					hours=0;
//												 }
//									    	     else 
//									    	    	 hours=Integer.parseInt(obrDtn[2].toString());
//								   				
//								   				if(obrDtn[3]==null || obrDtn[3].toString().trim().equals(""))
//												 {
//								   					minutes=0;
//												 }
//									    	     else 
//									    	    	 minutes=Integer.parseInt(obrDtn[3].toString());
//								   				
//								   				
//								   	                total_Service_detention_time = total_Service_detention_time + (days*24*60) + (hours*60) + minutes; 
//								   	                
//								   	                
//								   				 
//										        }
//								   			
//								   			Query uomQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+detentionUom+"'  and PKEY like 'vs%' ");
//											ArrayList<Object> uomResultlist= (ArrayList<Object>) uomQuery.getResultList();
//											uomdtnPkey ="";
//											if(uomResultlist==null ||uomResultlist.size()==0 || 
//													uomResultlist.get(0)==null ||uomResultlist.get(0).equals(""))
//											{
//												uomdtnPkey ="";
//											}	     
//											else
//											{
//												uomdtnPkey= uomResultlist.get(0).toString();
//											}	
//											
//											if(uomdtnPkey.equals("vs.uom.hour") )
//											{
//												if(statusForeignCostal.equals("F"))
//												 {
//													exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//													detentionINR=detentionUSD * exchangeusdrate_in_inr;
//												 }
//												
//												amount_First_unit = detentionperqty * detentionINR;
//												Double amt = total_Service_detention_time - (detentionperqty*60);
//												if(amt>0) 
//												{
//													
//													ArrayList<Object> recursiveResultlst=  (ArrayList<Object>)forRecursiveDetentionQueryResultset(ratecode );
//								   				     if(recursiveResultlst==null || recursiveResultlst.size()==0)
//								 			        {
//								   				       recursive_detncd="";
//								   				       detn_cd="";
//								   				       uomRecursCd="";
//								   				       detentionRecursperqty=0.00;
//								   				       recursiveINR=0.00;
//								   				       recursiveUSD=0.00;
//							
//								 			        }
//							   				        for(int j=0;recursiveResultlst!=null && j<recursiveResultlst.size();j++)
//											        {
//											   			
//							   				         Object[] obrrecsveDtn= (Object[])detentionResultlst.get(j);
//									   				    
//									   				 if(obrrecsveDtn[0]==null || obrrecsveDtn[0].toString().trim().equals(""))
//													 {
//									   					recursive_detncd="";
//												     }
//											         else
//											        	 recursive_detncd=obrrecsveDtn[0].toString();
//									   				 
//									   				 if(obrrecsveDtn[1]==null || obrrecsveDtn[1].toString().trim().equals(""))
//													 {
//									   					detn_cd="";
//												     }
//											         else
//											        	 detn_cd=obrrecsveDtn[1].toString();
//									   				 
//									   				if(obrrecsveDtn[2]==null || obrrecsveDtn[2].toString().trim().equals(""))
//													 {
//									   					uomRecursCd="";
//												     }
//											         else
//											        	 uomRecursCd=obrrecsveDtn[2].toString();
//									   				
//									   				if(obrrecsveDtn[3]==null || obrrecsveDtn[3].toString().trim().equals(""))
//													 {
//									   					 detentionRecursperqty=0.00;
//												     }
//											         else
//											        	 detentionRecursperqty=Double.parseDouble(obrrecsveDtn[3].toString());
//									   				
//									   				if(obrrecsveDtn[4]==null || obrrecsveDtn[4].toString().trim().equals(""))
//													 {
//									   					recursiveINR=0.00;
//												     }
//											         else
//											        	 recursiveINR=Double.parseDouble(obrrecsveDtn[4].toString());
//									   				
//									   				if(obrrecsveDtn[5]==null || obrrecsveDtn[5].toString().trim().equals(""))
//													 {
//									   					recursiveUSD=0.00;
//												     }
//											         else
//											        	 recursiveUSD=Double.parseDouble(obrrecsveDtn[5].toString());
//									   				
//									   				Query uomrecursiveQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+uomRecursCd+"'  and PKEY like 'vs%' ");
//													ArrayList<Object> uomrecursiveResultlist= (ArrayList<Object>) uomrecursiveQuery.getResultList();
//													uomrecursvedtnPkey ="";
//													if(uomrecursiveResultlist==null ||uomrecursiveResultlist.size()==0 || 
//															uomrecursiveResultlist.get(0)==null ||uomrecursiveResultlist.get(0).equals(""))
//													{
//														uomrecursvedtnPkey ="";
//													}	     
//													else
//													{
//														uomrecursvedtnPkey= uomrecursiveResultlist.get(0).toString();
//													}	
//									   				
//													if(uomrecursvedtnPkey.equals("vs.uom.minutes"))
//													{
//														Double reamt =amt/detentionRecursperqty;
//														
//														String str_reamt = Double.toString(reamt);
//														
//														int indexOfDecimalPt = str_reamt.indexOf('.');
//														if(indexOfDecimalPt > 0)
//																{
//															      String leftamt= str_reamt.substring(0,indexOfDecimalPt-1);
//															      String fractionamt=str_reamt.substring(indexOfDecimalPt+1);
//															      int lamt=Integer.parseInt(leftamt);
//															      int ramt=Integer.parseInt(fractionamt);
//															      if(ramt>0)								      
//															       roundedamt =lamt+1;
//															      reamt=Double.parseDouble(Integer.toString(roundedamt));
//																}
//														if(statusForeignCostal.equals("F"))
//														 {
//															exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//															recursiveINR=recursiveUSD * exchangeusdrate_in_inr;
//														 }
//														
//														amount_Next_unit = reamt* recursiveINR; 
//													}
//													
//												    }
//
//											    }
//											}	
//											
//								Double	total_detention_amount= (amount_First_unit + amount_Next_unit);		
//								veDtlEBean.setDetention_amt(decim.format(total_detention_amount));
//					        }
//	   				         
//	   				     /*
//	   					  * ----------------------- DETENTION CALCULATION:ENDS------------------------------------------
//	   					  */ 
//	     					
//	     					veDtlEBean.setCancel_amt("0.00");
//	     					veDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//	     					veDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//	     					veDtlEBean.setNot_util_amt("0.00");
//	     					 
//	  				}
//	   			
//					}	
//				  
//				  /*
//				   * ************** Implementation/populate of levy Grid DOD:Ends*******************************
//				   */
//		}	// port convenience flag check :ends
//		else
//		{
//			veDtlEBean.setBasic_amt("0.00");
//			veDtlEBean.setLevy_amt("0.00");
//			veDtlEBean.setExmp_amt("0.00");
//			veDtlEBean.setDetention_amt("0.00");
//			veDtlEBean.setCancel_amt("0.00");
//			veDtlEBean.setNot_util_amt("0.00");
//			veDtlEBean.setBill_amt("0.00");
//			veDtlEBean.setBill_paid_amt("0.00");
//			veDtlEBean.setBill_due_amt("0.00");
//		}
//		veDtlEBean.setServicekey(pkey.toString());
//		list.add(veDtlEBean);
//	}
//	
//	/*
//	 Double price = 32.0;
//     DecimalFormat decim = new DecimalFormat("#.##");
//     Double price2 = Double.parseDouble(decim.format(price));
//
//	 */
//	
//	Object oblist[] ={list,list2};
//	return oblist;
//}
/*********************************************************************
*
* Method Name:			ForExcahngeRateQueryResultset
* Date of Creation:		22-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				Query For ReAssessment Query
*
********************************************************************/


//@SuppressWarnings("unchecked")
//private Double ForExcahngeRateQueryResultset(Object ob)
//{
////--------------------------------- Assignments & Declaration ------------------------------------------	
//String vessel_no =(String)ob;
//String exchangedt ="";
//Double exchangeusdrate_in_inr=0.00;
////------------------------------------------------------------------------------------------------------
//	Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//                  "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//    ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//    if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//          {
//            exchangedt ="";
//          }
//    else
//          {
//             exchangedt=result.get(0).toString();
//				
//          }
////--------------------------------------------------------------------------------------------------------    
//    
//			Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//									 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//									  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//									  "and DEL_FLAG='N'");
//			ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//			if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//			{
//						Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//						                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//						
//						ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//						if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//						exchangeusdrate_in_inr=0.00;
//						else
//						exchangeusdrate_in_inr=Double.parseDouble(result2.get(0).toString());
//			}
//			else
//			{
//				 exchangeusdrate_in_inr=Double.parseDouble(result1.get(0).toString());
//			}
//	
//	return exchangeusdrate_in_inr;
//}

@SuppressWarnings("unchecked")
private Double ForExcahngeRateQueryResultset(Object ob)
{
	String anchorage =(String)ob;
	Double exchangeusdrate_in_inr=0.00;
	
	String sql=" SELECT exchange_rate "+
                " FROM VS_T_USD_EXCHANGE_RATE "+
                " WHERE TO_char(exchange_date,'dd-mm-rrrr HH24:MI:SS') ='"+anchorage+"' "+
                " AND del_flag = 'N' ";	
	Query querymaxusdRate = em.createNativeQuery(sql);
	 ArrayList<Object> result=(ArrayList<Object>)querymaxusdRate.getResultList();
   if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
         {
			   Query exchangerateQuery= em.createNativeQuery(" SELECT a.exchange_rate FROM (SELECT   exchange_rate "+
                                                             " FROM VS_T_USD_EXCHANGE_RATE WHERE  del_flag = 'N' "+
                                                             " ORDER BY exchange_date DESC) a WHERE ROWNUM = 1 ");  
			   
				ArrayList<Object> result1=(ArrayList<Object>)exchangerateQuery.getResultList();
				if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
				     {
					    exchangeusdrate_in_inr =0.00;
				     }
				else
				     {
					    exchangeusdrate_in_inr= Double.parseDouble(result1.get(0).toString());
							
				     }
         }
   else
         {
	       exchangeusdrate_in_inr=Double.parseDouble(result.get(0).toString());
				
         }
	
	return exchangeusdrate_in_inr;
}

//	/*********************************************************************
//	*
//	* Method Name:			totalServicePeriodInHr
//	* Date of Creation:		22-JUNE-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		Object
//	* Outputs:				Object
//	* Purpose:				Query For Hour calculation
//	*
//	********************************************************************/	
//	
//@SuppressWarnings("unchecked")
//private BigDecimal totalServicePeriodInHr(String servreqid)
//	{
//		 
//	Date startdate=null;
//	Date enddate=null;
//	String strStartDate =null;
//	String strEndDate =null;
//	SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");
//	
//	   Query hourQuery = em.createNativeQuery("SELECT to_char(S.START_DATE,'dd-MM-yyyy hh:mm:ss'),to_char(S.END_DATE,'dd-MM-yyyy hh:mm:ss') "+
//                 " FROM VS_TD_SERVICE_ACTUAL S "+
//                 " WHERE S.ACTUAL_SERV_ID=?1");	     
//
//		hourQuery.setParameter(1, servreqid);
//		ArrayList<Object> hourResultlist1= (ArrayList<Object>) hourQuery.getResultList();
//		if(hourResultlist1==null || hourResultlist1.size()==0)
//		{
//			
//		}
//		else{
//			 
//			Object[] hourobj = (Object[])hourResultlist1.get(0);
//			strStartDate=hourobj[0].toString();
//			strEndDate =hourobj[1].toString();
//			 
//			try {
//				startdate = sdf.parse(strStartDate);
//			} catch (ParseException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			
//			try {
//				enddate = sdf.parse(strEndDate);
//			} catch (ParseException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//
//			
//		}
//		
//		long startdateMilliSec = startdate.getTime();
//		long enddateMilliSec = enddate.getTime();
//		long diff=(enddateMilliSec - startdateMilliSec);System.out.println("diff :"+diff);
//		long hr = diff/ (60 * 60 * 1000);System.out.println("hr :" +hr);
//		
//		BigDecimal hours = new BigDecimal(hr);System.out.println("d :" +hours);
//
//		
////		Double hours = Double.longBitsToDouble(hr);
//		return hours;
//	}
//
//	/*********************************************************************
//	*
//	* Method Name:			ForBasicAmtQueryResultset
//	* Date of Creation:		22-JUNE-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		Object
//	* Outputs:				Object
//	* Purpose:				Query For Exemption Detail
//	*
//	********************************************************************/	
//	
//@SuppressWarnings("unchecked")
//private Object ForBasicAmtQueryResultset(Object ob)
//{
//	String serviceReqID=(String)ob;
//	
//	Query q1=em.createNativeQuery(" select a.UNIT_APPLICABLE_PER," +
//								"a.INSIDE_RATE_INR,a.INSIDE_RATE_USD,a.UOM_CD,a.IN_CONVT_USD_TO_INR_FLAG,a.INSIDE_MIN_CHARGE_INR,a.INSIDE_MIN_CHARGE_USD," +
//								"a.OUTSIDE_RATE_INR,a.OUTSIDE_RATE_USD,a.OUT_CONVT_USD_TO_INR_FLAG,a.OUTSIDE_MIN_CHARGE_INR,a.OUTSIDE_MIN_CHARGE_USD "+
//					            " from  VS_M_NORMAL_RATE  a ,  VS_TD_SERVICE_ACTUAL b "+
//					            " where a.RATE_CD = b.RATE_CD "+
//					            " and b.ACTUAL_SERV_ID = ?1" );	
//    q1.setParameter(1,serviceReqID);
//   ArrayList<Object> resultlst= (ArrayList<Object>) q1.getResultList();
//	
//	
//	return resultlst;
//}
//
//
///*********************************************************************
//*
//* Method Name:			forDetentionQueryResultset
//* Date of Creation:		22-JUNE-2012
//* Author Name:			Data Core India Pvt. Ltd.
//* Inputs Params:		Object
//* Outputs:				Object
//* Purpose:				Query For Exemption Detail
//*
//********************************************************************/	
//
//@SuppressWarnings("unchecked")
//private Object forDetentionQueryResultset(Object ob)
//{
//String ratecode=(String)ob;
//
//Query q1=em.createNativeQuery("select a.DETEN_CHRG_CD, a.UOM_CD, a.UNIT_APPLICABLE_PER, a.UNIT_APPLICABLE_UPTO, a.DETEN_CHRG_INR, a.DETEN_CHRG_USD "+
//							  " from VS_M_DETENTION_RATE a "+
//							  " where a.RATE_CD=?1" );	
//q1.setParameter(1,ratecode);
//ArrayList<Object> resultlst= (ArrayList<Object>) q1.getResultList();
//
//
//return resultlst;
//}
//
///*********************************************************************
//*
//* Method Name:			forRecursiveDetentionQueryResultset
//* Date of Creation:		22-JUNE-2012
//* Author Name:			Data Core India Pvt. Ltd.
//* Inputs Params:		Object
//* Outputs:				Object
//* Purpose:				Query For Exemption Detail
//*
//********************************************************************/	
//
//@SuppressWarnings("unchecked")
//private Object forRecursiveDetentionQueryResultset(Object ob)
//{
//String ratecode=(String)ob;
//
//Query q1=em.createNativeQuery("select RECUR_DETEN_CHRG_CD,a.DETEN_CHRG_CD,  a.UOM_CD, a.UNIT_APPLICABLE_PER,a.RECUR_DETEN_CHRG_INR,  a.RECUR_DETEN_CHRG_USD "+
//							  " from VS_M_RECUR_DETEN_RATE a ,VS_M_DETENTION_RATE b  "+
//							  " where a.DETEN_CHRG_CD=b.DETEN_CHRG_CD "+
//							  " and b.RATE_CD = ? " );
//								
//q1.setParameter(1,ratecode);
//ArrayList<Object> resultlst= (ArrayList<Object>) q1.getResultList();
//
//
//return resultlst;
//}
//
///*********************************************************************
//*
//* Method Name:			forRecursiveDetentionQueryResultset
//* Date of Creation:		22-JUNE-2012
//* Author Name:			Data Core India Pvt. Ltd.
//* Inputs Params:		Object
//* Outputs:				Object
//* Purpose:				Query For Exemption Detail
//*
//********************************************************************/	
//
//@SuppressWarnings("unchecked")
//private Object forDetentionDurationQueryResultset(Object ob)
//{
//	Object[] param=(Object[])ob;
//	
//	Query q1=em.createNativeQuery("SELECT B.DTN_CD, "+
//								  " trunc(B.END_TIME-B.START_TIME) days, "+
//								  "	mod( trunc( (B.END_TIME-B.START_TIME) * 24 ), 24) HOURS, "+
//								  "	mod( trunc( (B.END_TIME-B.START_TIME) * 1440 ), 60 ) MINUTES "+
//								  "	FROM   VS_TH_DETENTION A, VS_TD_DETENTION B, VS_M_DETENTION  C "+
//								  "	WHERE  A.DTN_ID = B.DTN_ID "+
//								  "	AND    B.DTN_CD = C.DTN_CD "+
//								  "	AND    A.VESSEL_NO = ?1 "+
//								  "	AND   NVL(C.PORT_CONV_FLAG,'N')!='Y' "+
//								  "	AND    B.DEL_FLAG ='N' "+
//								  "	AND    B.ACTUAL_SERV_ID = ?2 " );
//									
//	q1.setParameter(1,param[0].toString());
//	q1.setParameter(2,param[1].toString());
//	ArrayList<Object> resultlst= (ArrayList<Object>) q1.getResultList();
//	
//	
//	return resultlst;
//}

/*********************************************************************
*
* Method Name:			ForExemptionQueryResultset
* Date of Creation:		22-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				Query For Exemption Detail
*
********************************************************************/

@SuppressWarnings("unchecked")
public Object ForExemptionQueryResultset(Object ob)
{
	Object[] obj=(Object[])ob;
	String ratecd=(String)obj[0];
	String exempcd=(String)obj[1];
	
	Query q1=em.createNativeQuery("select e.EXEM_RATE_DETAILS "+
								  " from VS_M_EXEMPTION_RATE e "+
								  " where e.RATE_CD=?1 and e.EXEM_CD=?2 ");	
	
   q1.setParameter(1,ratecd);
   q1.setParameter(2,exempcd);
   ArrayList<Object> resultlst= (ArrayList<Object>) q1.getResultList();
	
	
	return resultlst;
}


///*********************************************************************
//*
//* Method Name:			ForLevyQueryResultset
//* Date of Creation:		22-JUNE-2012
//* Author Name:			Data Core India Pvt. Ltd.
//* Inputs Params:		Object
//* Outputs:				Object
//* Purpose:				Query For Exemption Detail
//*
//********************************************************************/
//
//@SuppressWarnings("unchecked")
//private Object ForLevyQueryResultset(Object ob)
//{
//	String ratecd=(String)ob;
//	
//	Query q1=em.createNativeQuery("select l.LEVY_CD,l.LEVY_SL,l.UOM_CD,l.UNIT_APPLICABLE_PER,l.APPLICABLE_RATE_CD," +
//			                      "l.LEVY_DETAILS,s.PKEY,l.LOC_CAT_FROM, l.LOC_CD_TO, l.NON_WORK_PRD_HLD_FLAG,"+
//			                      "l.LEVY_RATE_INR,l.LEVY_RATE_USD,l.PART_THEREOF_FLAG,l.DUST_CARGO_FLAG,l.CARGO_HANDLE_RATE_PER_MT "+
//								  " from VS_M_LEVY_RATE l ,TC_GN_M_SYSTEMPARAMS s "+
//								  " where l.RATE_CD=?1 "+
//								  " and PKEY like 'vs%' "+
//								  " and l.UOM_CD=s.PVAL order by l.PRIORITY_NO");	
//									    q1.setParameter(1,ratecd);
//   ArrayList<Object> resultlst= (ArrayList<Object>) q1.getResultList();
//	
//	
//	return resultlst;
//}
//
//
///*********************************************************************
//*
//* Method Name:			ForCancellationQueryResultset
//* Date of Creation:		22-JUNE-2012
//* Author Name:			Data Core India Pvt. Ltd.
//* Inputs Params:		Object
//* Outputs:				Object
//* Purpose:				Query For ReAssessment Query
//*
//********************************************************************/
//
//@SuppressWarnings("unchecked")
//private Object ForCancellationQueryResultset(Object ob)
//{
//	String ratecode=(String)ob;
//	
//	Query q1=em.createNativeQuery("select a.MIN_CHARGE_INR, a.MIN_CHARGE_USD  from VS_M_CANCELLATION_RATE a where a.RATE_CD =? ");	
//	q1.setParameter(1,ratecode);
//   ArrayList<Object> resultlst= (ArrayList<Object>) q1.getResultList();
//	
//	
//	return resultlst;
//}

/*********************************************************************
*
* Method Name:			forCargoList
* Date of Creation:		22-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				Query For Exemption Detail
*
********************************************************************/

@SuppressWarnings("unchecked")
public Object forCargoList(Object ob)
{
	String param=(String) ob;
	String qc= " Select a.SV_AGENT,a.IMP_EXP,a.CARGO_DESC,a.TOT_CAR_TONN  from VS_BERMAN_CAR_RPTVW a "+
               "  where a.vcn=?1 ";
	System.out.println("sql01--"+qc);
	Query queryc = em.createNativeQuery(qc);
	queryc.setParameter(1, param);
	ArrayList<Object> cargoList= (ArrayList<Object>) queryc.getResultList();
	ArrayList<VesselEndorsementEBean> list = new ArrayList<VesselEndorsementEBean>();
	
	for(int i=0;i<cargoList.size();i++){
		
		VesselEndorsementEBean vaEBean = new VesselEndorsementEBean();
		vaEBean=(VesselEndorsementEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])cargoList.get(i),new String[]{"svagent","imp_exp","cargodesc","ton"},VesselEndorsementEBean.class.getName());

	    list.add(vaEBean);
	}
	
	return list;

}

/*********************************************************************
*
* Method Name:			getGRT
* Date of Creation:		22-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				get Transient variable data for edit operation
*
********************************************************************/


@Override
public Object getGRT(Object obj,int i) 
{
	String result="";
	String vesselno = (String)obj;
	if(i==1)
	{
			
			
			String s="SELECT v.grt_mt "+
		            " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a " +
		            " WHERE v.party_cd=a.party_cd " +
		            " AND v.vessel_no=?1" ;
			Query query = em.createQuery(s);
			query.setParameter(1, vesselno);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			if(resultList==null || resultList.get(0)==null)
			{
				result="";
			}
			else
			{
				result=resultList.get(0).toString();
			}
	
	}
	else if(i==2)
	{
		
		String s="SELECT v.reduced_grt_mt "+
	            " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a " +
	            " WHERE v.party_cd=a.party_cd " +
	            " AND v.vessel_no=?1" ;
		Query query = em.createQuery(s);
		query.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		if(resultList==null || resultList.get(0)==null)
		{
			result="";
		}
		else
		{
			result=resultList.get(0).toString();
		}
	}
	
	return result;
}
	/*********************************************************************
	*
	* Method Name:			getRateLevyServiceDetailAndTermCondnAndServiceKey
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				get Transient variable data for edit operation
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	@Override
	public Object getRateLevyServiceDetailAndTermCondnAndServiceKey(Object obj,int flag) {
		// TODO Auto-generated method stub
		try
		{
				  if(flag==1)
					{
				      String str = (String)obj;
						
						RateEBean rateEBean = new RateEBean();
						rateEBean = em.find(RateEBean.class,str);
						String rateDetail = rateEBean.getRate_details();
						return  rateDetail;
					}
					else if(flag==2)
					{
				       String str = (String)obj;
						
				       LevyRateDetailEBean levyEBean = new LevyRateDetailEBean();
						levyEBean = em.find(LevyRateDetailEBean.class,str);
						String LevyDetail = levyEBean.getLevy_details();
						return  LevyDetail;
					}
					else if(flag==3)
					{
						String str = (String)obj;
						
						ServiceEBean serviceEBean = new ServiceEBean();
						serviceEBean = em.find(ServiceEBean.class,str);
						String serviceName = serviceEBean.getService_desc();
						return  serviceName;
					}
					else if(flag==4)
					{
	                    String str = (String)obj;
						
	                    TermsConditionEBean termsndcondEBean = new TermsConditionEBean();
	                    termsndcondEBean = em.find(TermsConditionEBean.class,str);
						String detail = termsndcondEBean.getTerms_condt_detail();
						return  detail;
						
					}
					else if(flag==5)
					{
						
						String str = (String)obj;
					    String pkey ="";
						ServiceEBean serviceEBean = new ServiceEBean();
						serviceEBean = em.find(ServiceEBean.class,str);
						String servicetypecd = serviceEBean.getService_type_cd();
						Query query1=em.createNativeQuery(" select x.PKEY from TC_GN_M_SYSTEMPARAMS x where x.PVAL = '"+servicetypecd+"'  and PKEY like 'vs%' ");
						ArrayList<Object> newResultList = (ArrayList<Object>) query1
								.getResultList();
						if(newResultList==null ||newResultList.size()==0 )
						{
						    pkey ="";
						}
						else{
							pkey = newResultList.get(0).toString();
						}
						
						return  pkey;
					}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getRate
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				get Transient variable data for edit operation
	*
	********************************************************************/


	@SuppressWarnings("unchecked")
	@Override
	public Object getRate(Object obj1,Object obj2,Object obj3) {
		// TODO Auto-generated method stub
		String rate="";
		try
		{
				
						
						String Ratecd = (String)obj1;
						String voyageStatus=(String)obj2;
						String servreqid=(String)obj3;
						String harbourType= "I";
						
				        String sql="select distinct(HARBOUR_TYPE) from VS_TD_SERVICE_PLAN " +
						           " where SERV_REQ_ID = '"+servreqid+"'";
				        Query query = em.createNativeQuery(sql);
				        ArrayList<Object> resultSet =(ArrayList<Object>)query.getResultList();
				        if(resultSet==null)
				        {
				        	harbourType="I";
				        }
				        else{
						        if( resultSet.size()==0)
						        {
						        	harbourType="I";
						        }
						        else
						        {
							        if(  resultSet.get(0)==null || resultSet.get(0).equals(" ")) 
							        {
							        	harbourType="I";
							        }
							        else
							        {
							        	harbourType=resultSet.get(0).toString();
							        }
						        }
				        }
						
						RateEBean rateEBean = new RateEBean();
						rateEBean = em.find(RateEBean.class,Ratecd);
						if(voyageStatus.equals("Foreign"))
						{
							if(harbourType.equals("I"))
							{
							  rate=rateEBean.getInside_rate_usd();
							} 
							else
							{
							  rate=rateEBean.getOutside_rate_usd();
							}
						}
						else if(voyageStatus.equals("Coastal"))
						{
							if(harbourType.equals("I"))
							{
							rate=rateEBean.getInside_rate_inr();
							} 
							else
							{
							  rate=rateEBean.getOutside_rate_inr();
							}
						}
						else
						{
							rate="";
						}
				
		}
		catch(Exception e)
		{
			e.printStackTrace();
			
		}
		return rate;
	}

	/*********************************************************************
	*
	* Method Name:			getVesselNameAndMTMVFlagAgent
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				get Transient variable data for edit operation
	*
	********************************************************************/


	@Override
	public Object getVesselNameAndMTMVFlagAgent(Object obj) 
	{
		
		String vesselno = (String)obj;
		String s="SELECT v.vessel_name,v.mt_mv,a.agent_nm,v.vessel_typenm,v.nrt_mt,v.loa_meter,v.status_foreign_coastal "+
	            " FROM VesselInfoEndorsementViewEBean v, AgentRegistrationEBean a " +
	            " WHERE v.party_cd=a.party_cd " +
	            " AND v.vessel_no=?1" ;
		Query query = em.createQuery(s);
		query.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			result[0]= result[0];//vessel_name
			Object flag=result[1];//mt_mv
			if(flag==null||flag.equals(""))
			{
				result[1]="";
			}else
				if(flag.equals("V"))
				{
					result[1]="MV";
				}
				else
					if(flag.equals("T"))
					{
						result[1]="MV";
					}
			result[2]=result[2];//agent_nm
			result[3]=result[3];//vessel_typenm
			result[4]=result[4];//nrt_mt
			result[5]=result[5];//loa_meter
	//		result[6]=result[6];//
			Object flag2=result[6];//status_foreign_coastal
			if(flag2==null||flag2.equals(""))
			{
				result[6]="";
			}else
				if(flag2.equals("F"))
				{
					result[6]="Foreign";
				}
				else
					if(flag2.equals("C"))
					{
						result[6]="Coastal";
					}
				
		}
		
		
		
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getHeadervalue
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Query to get back required header tab values
	*
	********************************************************************/
	@Override
	public Object getHeadervalue(Object obj) {
		
		String vesselno = (String)obj;
		String anchorageDate="";
		String berthingType="";
		String berthCode="";
		String conversionType="";
		String location="";
		String exemptionCode="";
		String exchangeRate="";
		String flag="";
	//---------------------------------- Anchorage Date---------------------------------------------------------	
		Query query =em.createNativeQuery("Select to_char(ANC_DIRECT_BERTH_DT,'dd-mm-yyyy HH24:MI') from VS_VSINFO_VW where VESSEL_NO = ?1");
		query.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultlst= (ArrayList<Object>)query.getResultList();
		if(resultlst==null ||resultlst.size()==0 || 
				resultlst.get(0)==null ||resultlst.get(0).equals(""))
			anchorageDate="";
		else
			anchorageDate=resultlst.get(0).toString();
		
	//---------------------------------- Berth Type---------------------------------------------------------
		
		Query query1 =em.createNativeQuery("Select distinct BERTH_TYPE_FLAG from VS_TD_BERTH_PLAN where VESSEL_NO = ?1");
		query1.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultlst1= (ArrayList<Object>)query1.getResultList();
		if(resultlst1==null ||resultlst1.size()==0 || 
				resultlst1.get(0)==null ||resultlst1.get(0).equals(""))
			berthingType="";
		else
			berthingType=resultlst1.get(0).toString();
		
		if(berthingType==null||berthingType.equals(""))
		{
			berthingType="";
		}else
			if(berthingType.equals("N"))
			{
				berthingType="Normal";
			}
			else
				if(berthingType.equals("P"))
				{
					berthingType="Priority";
				}
				else
					if(berthingType.equals("O"))
					{
						berthingType="Outsting";
					}
					else
						if(berthingType.equals("C"))
						{
							berthingType="Cold Move";
						}
		
	//----------------------------------- Conversion Type----------------------------------------------------
		
		Query query2 =em.createNativeQuery(" Select max(CONV_TYPE) from PO_T_CALINV_PCS a,VS_VSINFO_VW b "+  
										   " Where a. CALINV_VCN = b. CALINV_VCN "+
										   " And  b.VESSEL_NO = ?1 And  nvl(CONV_TYPE, 'N') != 'N' ");
		query2.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultlst2= (ArrayList<Object>)query2.getResultList();
		if(resultlst2==null ||resultlst2.size()==0 || 
				resultlst2.get(0)==null ||resultlst2.get(0).equals(""))
			conversionType="";
		else
			conversionType=resultlst2.get(0).toString();
		
	//------------------------------------------ Location ------------------------------------------------------
		
		Query query3 =em.createNativeQuery("select l.LOCATION_NAME from VS_TD_BERTH_PLAN v ,VS_MH_LOCMASTER l "+
	                                       " where v.LOC_CD_TO=l.LOCATION_CD and v.VESSEL_NO=?1 ");
		query3.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultlst3= (ArrayList<Object>)query3.getResultList();
		if(resultlst3==null ||resultlst3.size()==0 || 
				resultlst3.get(0)==null ||resultlst3.get(0).equals(""))
			location="";
		else
			location=resultlst3.get(0).toString();

	//-------------------------------------------- exemption Code -----------------------------------------------
		
//		Query query4 =em.createNativeQuery("");
//		query.setParameter(1, vesselno);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultlst4= (ArrayList<Object>)query4.getResultList();
//		if(resultlst4==null ||resultlst4.size()==0 || 
//				resultlst4.get(0)==null ||resultlst4.get(0).equals(""))
//			exemptionCode="";
//		else
//			exemptionCode=resultlst4.get(0).toString();
		
	//-------------------------------------------- exchange Rate -----------------------------------------------
		
		Query query5 =em.createNativeQuery(" select v.STATUS_FOREIGN_COASTAL "+
										   " from VS_VSINFO_VW v "+
										   " where v.VESSEL_NO=?1");
		query5.setParameter(1, vesselno);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultlst5= (ArrayList<Object>)query5.getResultList();
		if(resultlst5==null ||resultlst5.size()==0 || 
				resultlst5.get(0)==null ||resultlst5.get(0).equals(""))
			flag="";
		else
			flag=resultlst5.get(0).toString();
		
		if(flag.equals("F"))
		{
			
			exchangeRate = Double.toString(ForExcahngeRateQueryResultset(anchorageDate));
			
		}
		else
		{
			 exchangeRate="";
		}
		//---------------------------------- Berth Code---------------------------------------------------------
		
			Query query6 =em.createNativeQuery("select l.MAN_LOC_CD from VS_TD_BERTH_PLAN v ,VS_MH_LOCMASTER l "+
			                " where v.LOC_CD_TO=l.LOCATION_CD and v.VESSEL_NO=?1");
			query6.setParameter(1, vesselno);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultlst6= (ArrayList<Object>)query6.getResultList();
			if(resultlst6==null ||resultlst6.size()==0 || 
			resultlst6.get(0)==null ||resultlst6.get(0).equals(""))
			berthCode="";
			else
			berthCode=resultlst6.get(0).toString();
		
			return new Object[]{anchorageDate,berthingType,conversionType,location,exemptionCode,exchangeRate,berthCode};
	}

	/*********************************************************************
	*
	* Method Name:			exchangeRateCheck
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Query to check Exchange rate avalibilty
	*
	********************************************************************/
	@Override
	public Object exchangeRateCheck(Object obj1) {
		// TODO Auto-generated method stub
		
		
		String vesselNo=obj1.toString(); 
		String s= " Select EXCHANGE_RATE from  VS_T_USD_EXCHANGE_RATE usd, vs_vsinfo_vw vw "+
                  " where to_date(vw.ANC_DIRECT_BERTH_DT,'dd-mm-rrrr') = to_date(usd.EXCHANGE_DATE, 'dd-mm-rrrr') "+
                  " and vw.VESSEL_NO = '"+vesselNo+"'" ;
		Query query = em.createNativeQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		if(resultList.size()==0 || resultList==null || resultList.get(0)== null || resultList.get(0).toString().trim().equals(""))
			return null;
		else
		return "success";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpAgent(Object obj)
	{
		//String vesselNo=obj.toString(); Commented by Soumita as per mail sent on 14-02-2018
		
		/*Commented by Soumita as per mail sent on 14-02-2018*/
		/*Query query = em.createNativeQuery( " select a.PARTY_CD, a.AGENT_NM, b.AGENT_CATEGORY "+
										    " from PO_MH_AGENT a, PO_MD_AGENT_BANK b "+
											" where a.PARTY_CD = b.PARTY_CD "+
											" and (a.PARTY_CD) in (select distinct(c.AGENT_CODE) from PO_T_CALINV_PCS c, VS_T_VESSEL_NUMBER d "+
											" where c.CALINV_VCN = d.CALINV_VCN "+
											" and d.VESSEL_NO = '"+vesselNo+"') "+
											" and b.AGENT_CATEGORY = 'ST' "+
											" order by a.PARTY_CD, b.AGENT_CATEGORY ");*/
		
		/*Added by Soumita as per mail sent on 14-02-2018*/
		Query query = em.createNativeQuery( " select a.PARTY_CD, a.AGENT_NM "+
											" from PO_MH_AGENT a "+
											" where a.AGENT_NM  is not null "+
											" order by a.AGENT_NM ");
		
	ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newHolder=new ArrayList<Object>();
		for(int i=0;i<holder.size();i++)
		{
			Object[] ob=(Object[]) holder.get(i);
			VesselEndorsementEBean bean=new VesselEndorsementEBean();
			
				if(ob[0] != null)
					bean.setParty_cd(ob[0].toString());
				
				if(ob[1] != null)
					bean.setAgent(ob[1].toString());
						
			newHolder.add(bean);
		}
	
		return newHolder;
	}

	
	/*********************************************************************
	*
	* Method Name:			forassessedDetailList
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the Vessel assessment detail table
	*
	********************************************************************/	
	@Override
	public Object forassessedDetailList(Object obj) {
		// TODO Auto-generated method stub
		Object[] param=(Object[]) obj;
		String vesselno=param[0].toString();
		String partycode=param[1].toString();
		String servicetype=param[2].toString();
	//	DecimalFormat decim = new DecimalFormat("#0.00");
		String total_assessedAmt="0";
		
		/*String qc= "SELECT a.serv_req_id, (select ser.service_desc from vs_m_services ser where ser.service_cd= a.service_cd) as service_desc, a.loc_cd_to, CASE "+
			       "  WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
			       " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
			       " 'S/57','S/58','S/59','S/60','S/13') then a.BERTH_HIRE_HOUR "+
			       "  else 0 end HOUR,a.rate, "+ // a.serv_req_id, a.loc_cd_to, a.rate,
					"       CASE "+
					"          WHEN a.service_cd = 'S/9' "+
					"             THEN a.basic_amt "+
					"          ELSE a.basic_amt - a.exmp_amt "+
					"       END basic_amt, "+                     //basic_amt
					"       a.dredging_levy, "+                   //dredging_levy
					"       CASE "+
					"          WHEN a.service_cd = 'S/9' "+
					"             THEN a.levy_amt "+
					 "         ELSE 0 "+
					 "      END tanker_charge, "+                //tanker_charge
					 "      CASE          "+
					 "          WHEN a.service_cd = 'S/9' "+
					 "            THEN a.exmp_amt "+
					 "         ELSE 0  "+
					  "     END cranage_charges, "+             //cranage_charges
					  "     CASE  "+
					  "        WHEN a.service_cd = 'S/9' "+
					  "           THEN 0     "+
					  "        ELSE nvl(a.levy_amt,'0')"+
					  "     END addl_charges, (a.service_tax + a.edu_cess + a.h_edu_cess) service_tax, "+ //addl_charges,gross_amt
					  "     a.gross_amt,  "+
					  "  nvl(to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi'),' '), "+
                      "  nvl(to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi'),' ')  "+
      				  " FROM vs_td_bill_asst a, vs_th_bill_asst b "+
					  " WHERE a.bill_asst_no = b.bill_asst_no "+
					  " AND b.vessel_no = ?1 "+//12-13/1115
					  " AND b.party_cd = ?2  "+ // 100045
					  " AND a.serv_req_id like ?3 " ;//+ // S/6
					//  " AND a.rate IS NOT NULL " ;
		*/
		
			String qc= "SELECT a.serv_req_id, (select ser.service_desc from vs_m_services ser where ser.service_cd= a.service_cd) as service_desc, a.loc_cd_to, CASE "+
			       "  WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
			       " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
			       " 'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+ 
		" else 0 end HOUR, a.rate, "+ 
		" CASE "+ 
		" WHEN a.service_cd = 'S/9' then "+ 
		" case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')> 0 then "+ 
		" nvl(a.basic_amt,'0') "+ 
		" else "+ 
		" ceil(nvl(a.basic_amt,'0')) "+ 
		" end "+ 
		" ELSE "+ 
		" case when nvl(a.levy_amt,'0') > 0 then "+ 
		" nvl((a.basic_amt - a.exmp_amt),'0') "+ 
		" else "+ 
		" ceil(nvl((a.basic_amt - a.exmp_amt),'0')) "+ 
		" end "+ 
		" END basic_amt, "+ 
		" a.dredging_levy, "+ 
		" CASE "+ 
		" WHEN a.service_cd = 'S/9' "+ 
		" THEN nvl(a.levy_amt,'0') "+ 
		" ELSE 0 "+ 
		" END tanker_charge, "+ 
		" CASE "+ 
		" WHEN a.service_cd = 'S/9' "+ 
		" THEN nvl(a.exmp_amt,'0') "+ 
		" ELSE 0 "+ 
		" END cranage_charges, "+ 
		" CASE "+ 
		" WHEN a.service_cd = 'S/9' "+ 
		" THEN "+ 
		" nvl(a.ousting_prio_chrg,'0') "+ 
		" ELSE "+ 
		" nvl(a.levy_amt,'0') "+ 
		" END addl_charges , (a.service_tax + a.edu_cess + a.h_edu_cess) service_tax, "+ //addl_charges,gross_amt
		 // "     a.gross_amt,  "+
		 " (a.gross_amt-nvl(a.penalty_amt,0)) gross_amt, "+
		  "  nvl(to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi'),' '), "+
         "  nvl(to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi'),' '),a.ser_wise_ex_rate  "+
			  " FROM vs_td_bill_asst a, vs_th_bill_asst b "+
		  " WHERE a.bill_asst_no = b.bill_asst_no "+
		  " AND b.vessel_no = ?1 "+//12-13/1115
		  " AND b.party_cd = ?2  "+ // 100045
		  " AND a.serv_req_id like ?3 " ;//+ // S/6
		
		
		
					   		
		System.out.println("sql01--"+qc);
		Query queryc = em.createNativeQuery(qc);
		queryc.setParameter(1, vesselno);
		queryc.setParameter(2, partycode);
		queryc.setParameter(3, servicetype);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) queryc.getResultList();
		ArrayList<VesselEndorsementEBean> assessedDetailList=new ArrayList<VesselEndorsementEBean>();
		ArrayList<String> totalAssessedAmtList=new ArrayList<String>();
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			VesselEndorsementEBean veEBean=new VesselEndorsementEBean();
			if(result[0]==null)
				veEBean.setServ_req_id_Assessed("");	
			else	
			 veEBean.setServ_req_id_Assessed(result[0].toString());
			
			if(result[1]==null)
				veEBean.setService_desc_Assessed("");	
			else	
			 veEBean.setService_desc_Assessed(result[1].toString());
			
			if(result[2]==null)
				veEBean.setLoc_cd_to_Assessed("");	
			else	
			 veEBean.setLoc_cd_to_Assessed(result[2].toString());
			

			if(result[3]==null || result[3].toString().equals("0") )
				veEBean.setBerth_hire_hour_Assessed("");	
			else	
			 veEBean.setBerth_hire_hour_Assessed(result[3].toString());
			
			if(result[4]==null)
			 veEBean.setRate_Assessed("");	
			else	
			veEBean.setRate_Assessed(result[4].toString());
			
			if(result[5]==null)
			veEBean.setBasic_amt_Assessed("0");	
			else
			veEBean.setBasic_amt_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[5].toString())));
			
			if(result[6]==null)
				veEBean.setDredging_levy_Assessed("0");	
			else
			veEBean.setDredging_levy_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[6].toString())));
			
			if(result[7]==null)
				veEBean.setTanker_charge_Assessed("0");	
			else
			veEBean.setTanker_charge_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[7].toString())));
			
			if(result[8]==null)
				veEBean.setCranage_charges_Assessed("0");	
			else
			veEBean.setCranage_charges_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[8].toString())));
			
			if(result[9]==null)
				veEBean.setAddl_charges("0");	
			else
			veEBean.setAddl_charges(ModelUtil.formatLakh(Double.parseDouble(result[9].toString())));
			
			if(result[10]==null)
				veEBean.setTot_service_tax_Assessed("0");	
			else
			veEBean.setTot_service_tax_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[10].toString())));
			
			if(result[11]==null)
			{
				veEBean.setGross_amt_Assessed("0");	
				total_assessedAmt="0";
				totalAssessedAmtList.add(total_assessedAmt);
			}	
			else
			{
			 veEBean.setGross_amt_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[11].toString())));
			 total_assessedAmt=ModelUtil.formatLakh(Double.parseDouble(result[11].toString()));
			 if(total_assessedAmt.trim().equals(""))
			 {
				 total_assessedAmt="0";
			 }
			 totalAssessedAmtList.add(total_assessedAmt);
			}
			
			if(result[14]==null)
				result[14]="0";
					
			veEBean.setAsst_hour_calc_st_dt_s(result[12].toString());
			veEBean.setAsst_hour_calc_end_dt_s(result[13].toString());
			veEBean.setSer_wise_ex_rate_Assessed(result[14].toString());
			
			assessedDetailList.add(veEBean);
		}
//		ArrayList<VesselEndorsementEBean> list = new ArrayList<VesselEndorsementEBean>();
		
//		for(int i=0;i<assessedDetailList.size();i++){
//			
//			VesselEndorsementEBean vaEBean = new VesselEndorsementEBean();
//			vaEBean=(VesselEndorsementEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])assessedDetailList.get(i),new String[]{"servReqIdAssess","rateAssess","billAmtAssess","servicetaxAssess","eduCessAssess","hEduCessAssess","grossAMTAssess"},VesselEndorsementEBean.class.getName());
//
//		    list.add(vaEBean);
//		}
		if(resultList==null || resultList.size()==0 )
		{
			totalAssessedAmtList.add(total_assessedAmt);
		}
	
		return new Object[]{assessedDetailList,totalAssessedAmtList};
		
	}
	
	/*********************************************************************
	*
	* Method Name:			forassessedDetailListView
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the Vessel assessment detail table
	*
	********************************************************************/	
	@Override
	public Object forassessedDetailListView(Object obj) {
		// TODO Auto-generated method stub
		Object[] param=(Object[]) obj;
		String vesselno=param[0].toString();
		String partycode=param[1].toString();
		String servicetype=param[2].toString();
		String endorsementNo=param[3].toString();
	//	DecimalFormat decim = new DecimalFormat("#0.00");
		String total_assessedAmt="0";
		
		/*String qc= "SELECT a.serv_req_id, (select ser.service_desc from vs_m_services ser where ser.service_cd= a.service_cd) as service_desc, a.loc_cd_to, CASE "+
			       "  WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
			       " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
			       " 'S/57','S/58','S/59','S/60','S/13') then a.BERTH_HIRE_HOUR "+
			       "  else 0 end HOUR,a.rate, "+ // a.serv_req_id, a.loc_cd_to, a.rate,
					"       CASE "+
					"          WHEN a.service_cd = 'S/9' "+
					"             THEN a.basic_amt "+
					"          ELSE a.basic_amt - a.exmp_amt "+
					"       END basic_amt, "+                     //basic_amt
					"       a.dredging_levy, "+                   //dredging_levy
					"       CASE "+
					"          WHEN a.service_cd = 'S/9' "+
					"             THEN a.levy_amt "+
					 "         ELSE 0 "+
					 "      END tanker_charge, "+                //tanker_charge
					 "      CASE          "+
					 "          WHEN a.service_cd = 'S/9' "+
					 "            THEN a.exmp_amt "+
					 "         ELSE 0  "+
					  "     END cranage_charges, "+             //cranage_charges
					  "     CASE  "+
					  "        WHEN a.service_cd = 'S/9' "+
					  "           THEN 0     "+
					  "        ELSE nvl(a.levy_amt,'0')"+
					  "     END addl_charges, (a.service_tax + a.edu_cess + a.h_edu_cess) service_tax, "+ //addl_charges,gross_amt
					  "     a.gross_amt,  "+
					  "  nvl(to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi'),' '), "+
                      "  nvl(to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi'),' ')  "+
      				  " FROM vs_td_bill_asst a, vs_th_bill_asst b "+
					  " WHERE a.bill_asst_no = b.bill_asst_no "+
					  " AND b.vessel_no = ?1 "+//12-13/1115
					  " AND b.party_cd = ?2  "+ // 100045
					  " AND a.serv_req_id like ?3 " ;//+ // S/6
					//  " AND a.rate IS NOT NULL " ;
		*/
		
		String sql= "SELECT VS_CFS_END_ADJUST_DBN_CRN_FUNC ('"+endorsementNo+"') FROM DUAL";
		String flag=null;
		String qc="";
		Query querySQL = em.createNativeQuery(sql);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultListSQL= (ArrayList<Object>) querySQL.getResultList();
		if(resultListSQL==null || resultListSQL.get(0)==null || resultListSQL.get(0).toString().trim().equals(""))
		{
			flag="";
		}
		else
		{
			flag=resultListSQL.get(0).toString().trim();
		}
		
		if(flag.equals("X")) //Original Sql
		{
		qc=   " SELECT a.serv_req_id, (select ser.service_desc from vs_m_services ser where ser.service_cd= a.service_cd) as service_desc, a.loc_cd_to, CASE "+
	          " WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
	          " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
	          " 'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+
	          " else 0 end HOUR, a.rate, "+
	          " CASE "+
	          " WHEN a.service_cd = 'S/9' then "+
	          " case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')> 0 then "+
	          " nvl(a.basic_amt,'0') "+
	          " else "+
	          " ceil(nvl(a.basic_amt,'0')) "+
	          " end "+
	          " ELSE "+
	          " case when nvl(a.levy_amt,'0') > 0 then "+
	          " nvl((a.basic_amt - a.exmp_amt),'0') "+
	          " else "+
	          " ceil(nvl((a.basic_amt - a.exmp_amt),'0')) "+
	          " end "+
	          " END basic_amt, "+
	          " a.dredging_levy, "+
	          " CASE "+
	          " WHEN a.service_cd = 'S/9' "+
	          " THEN nvl(a.levy_amt,'0') "+
	          " ELSE 0 "+
	          " END tanker_charge, "+
	          " CASE "+
	          " WHEN a.service_cd = 'S/9' "+
	          " THEN nvl(a.exmp_amt,'0') "+
	          " ELSE 0 "+
	          " END cranage_charges, "+
	          " CASE "+
	          " WHEN a.service_cd = 'S/9' "+
	          " THEN "+
	          " nvl(a.ousting_prio_chrg,'0') "+
	          " ELSE "+
	          " nvl(a.levy_amt,'0') "+
	          " END addl_charges , (a.service_tax + a.edu_cess + a.h_edu_cess) service_tax, "+
	          //" a.gross_amt, "+ 
	          " (a.gross_amt-nvl(a.penalty_amt,0)) gross_amt, "+
	          " nvl(to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi'),' '), "+
	          " nvl(to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi'),' '),a.ser_wise_ex_rate  "+
	          " FROM vs_td_bill_asst a, vs_th_bill_asst b "+
	          " WHERE a.bill_asst_no = b.bill_asst_no "+
	          " AND b.vessel_no = ?1 "+
	          " AND b.party_cd = ?2  "+
	          " AND a.serv_req_id like ?3 ";
		}
		else if(flag.equals("C"))
		{
			qc="   SELECT a.serv_req_id, (select ser.service_desc from vs_m_services ser where ser.service_cd= a.service_cd) as service_desc, a.loc_cd_to, CASE "+
		       "   WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
		       "  'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
		       "  'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+
		       "  else 0 end HOUR, a.rate, "+ 
		       "  CASE "+
		       "  WHEN a.service_cd = 'S/9' then "+
		       "  case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')> 0 then "+
		       "  nvl(a.basic_amt,'0') "+
		       "  else "+
		       "  ceil(nvl(a.basic_amt,'0')) "+
		       "  end "+
		       "  ELSE "+
		       "  case when nvl(a.levy_amt,'0') > 0 then "+
		       "  nvl((a.basic_amt - a.exmp_amt),'0') "+
		       "  else "+
		       "  ceil(nvl((a.basic_amt - a.exmp_amt),'0')) "+
		       "  end "+
		       "  END basic_amt, "+ 
		       "  a.dredging_levy, "+
		       "  CASE "+
		       "  WHEN a.service_cd = 'S/9' "+
		       "  THEN nvl(a.levy_amt,'0') "+
		       "  ELSE 0 "+
		       "  END tanker_charge, "+
		       "  CASE "+
		       "  WHEN a.service_cd = 'S/9' "+
		       "  THEN nvl(a.exmp_amt,'0') "+
		       "  ELSE 0 "+
		      "   END cranage_charges, "+
		      "   CASE "+
		      "   WHEN a.service_cd = 'S/9' "+
		      "   THEN "+
		      "   nvl(a.ousting_prio_chrg,'0') "+
		      "   ELSE "+
		      "   nvl(a.levy_amt,'0') "+
		      "   END addl_charges , (a.service_tax + a.edu_cess + a.h_edu_cess) service_tax, "+
		      //"       a.gross_amt, "+
		      "   (a.gross_amt-nvl(a.penalty_amt,0)) gross_amt, "+
		      "   nvl(to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi'),' '), "+
		      "   nvl(to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi'),' '),a.ser_wise_ex_rate "+ 
		      "   FROM vs_td_bill_asst a, vs_th_bill_asst b "+
		      "   WHERE a.bill_asst_no = b.bill_asst_no "+
		      "   and a.SERV_REQ_ID not in (  "+     
		      "   select CFS_NO from GN_END_ADDITIONAL_CFS_HIST "+
		      "   where endorsement_no "+
		      "   in (select END_NO from VS_T_ADJUSTMENT_CFS_END  where END_NO = '"+endorsementNo+"'))"+ // p_endorsement_no))"+
		      "   AND b.vessel_no = ?1 "+
		      "   AND b.party_cd = ?2 "+ 
		      "   AND a.serv_req_id like ?3 ";
		}
		else if(flag.equals("D"))
		{
			qc=" SELECT a.serv_req_id, (select ser.service_desc from vs_m_services ser where ser.service_cd= a.service_cd) as service_desc, a.loc_cd_to, CASE "+
         " WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
         " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
         " 'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+
         " else 0 end HOUR, a.rate, "+
         " CASE "+ 
         " WHEN a.service_cd = 'S/9' then "+
         " case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')> 0 then "+
         " nvl(a.basic_amt,'0') "+
         " else "+
         " ceil(nvl(a.basic_amt,'0')) "+ 
         " end "+
         " ELSE "+
         " case when nvl(a.levy_amt,'0') > 0 then "+
         " nvl((a.basic_amt - a.exmp_amt),'0') "+
         " else "+
         " ceil(nvl((a.basic_amt - a.exmp_amt),'0')) "+
         " end "+
         " END basic_amt, "+
         " a.dredging_levy, "+ 
         " CASE "+
         " WHEN a.service_cd = 'S/9' "+
         " THEN nvl(a.levy_amt,'0') "+
         " ELSE 0 "+
         " END tanker_charge, "+
         " CASE "+
         " WHEN a.service_cd = 'S/9' "+
         " THEN nvl(a.exmp_amt,'0') "+
         " ELSE 0 "+
         " END cranage_charges, "+
         " CASE "+
         " WHEN a.service_cd = 'S/9'"+ 
         " THEN "+
         " nvl(a.ousting_prio_chrg,'0') "+
         " ELSE "+
         " nvl(a.levy_amt,'0') "+
         " END addl_charges , (a.service_tax + a.edu_cess + a.h_edu_cess) service_tax, "+
         //"    a.gross_amt, "+  
         "   (a.gross_amt-nvl(a.penalty_amt,0)) gross_amt, "+
         " nvl(to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi'),' '), "+
         " nvl(to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi'),' '),a.ser_wise_ex_rate  "+
         " FROM vs_td_bill_asst a, vs_th_bill_asst b "+
         " WHERE a.bill_asst_no = b.bill_asst_no "+
         " and a.SERV_REQ_ID not in (  "+     
         " select CFS_NO from GN_END_ADDITIONAL_CFS_HIST "+
         " where endorsement_no "+
         " in (select END_NO from VS_T_ADJUSTMENT_CFS_END  where END_NO = '"+endorsementNo+"')) "+//p_endorsement_no
         " AND b.vessel_no = ?1 "+
         " AND b.party_cd = ?2  "+
         " AND a.serv_req_id like ?3 "+
         " UNION "+
         " SELECT a.serv_req_id, (select ser.service_desc from vs_m_services ser where ser.service_cd= a.service_cd) as service_desc, a.loc_cd_to, CASE "+
         "  WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
         " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
         " 'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+
         " else 0 end HOUR, a.rate, "+
         " CASE "+
         " WHEN a.service_cd = 'S/9' then "+
         " case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')> 0 then "+
         " nvl(a.basic_amt,'0') "+
         " else "+
         " ceil(nvl(a.basic_amt,'0')) "+
         " end "+
         " ELSE "+
         " case when nvl(a.levy_amt,'0') > 0 then "+
         " nvl((a.basic_amt - a.exmp_amt),'0') "+ 
         " else "+
         " ceil(nvl((a.basic_amt - a.exmp_amt),'0')) "+
         " end "+
         " END basic_amt, "+
         " a.dredging_levy, "+ 
         " CASE "+
         " WHEN a.service_cd = 'S/9' "+
         " THEN nvl(a.levy_amt,'0') "+
         " ELSE 0 "+
         " END tanker_charge, "+
         " CASE "+
         " WHEN a.service_cd = 'S/9' "+
         " THEN nvl(a.exmp_amt,'0') "+ 
         " ELSE 0 "+
         " END cranage_charges, "+
         " CASE "+
         " WHEN a.service_cd = 'S/9' "+
         " THEN "+
         " nvl(a.ousting_prio_chrg,'0') "+
         " ELSE "+
         " nvl(a.levy_amt,'0') "+
         " END addl_charges , (a.service_tax + a.edu_cess + a.h_edu_cess) service_tax, "+
         //"    a.gross_amt, "+ 
         " (a.gross_amt-nvl(a.penalty_amt,0)) gross_amt, "+
         " nvl(to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi'),' '), "+
         "  nvl(to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi'),' '),a.ser_wise_ex_rate "+ 
         " FROM VS_TD_BILL_ASST_ADJ a, vs_th_bill_asst b "+
         " WHERE a.bill_asst_no = b.bill_asst_no  "+
         "  AND b.vessel_no = ?1 "+
         " AND b.party_cd = ?2 "+ 
         " AND a.serv_req_id like ?3 ";
		}
		/*String qc= "SELECT a.serv_req_id, (select ser.service_desc from vs_m_services ser where ser.service_cd= a.service_cd) as service_desc, a.loc_cd_to, CASE "+
			       "  WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
			       " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
			       " 'S/57','S/58','S/59','S/60','S/13') then nvl(a.berth_hire_hour,'0') "+ 
		" else 0 end HOUR, a.rate, "+ 
		" CASE "+ 
		" WHEN a.service_cd = 'S/9' then "+ 
		" case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')> 0 then "+ 
		" nvl(a.basic_amt,'0') "+ 
		" else "+ 
		" ceil(nvl(a.basic_amt,'0')) "+ 
		" end "+ 
		" ELSE "+ 
		" case when nvl(a.levy_amt,'0') > 0 then "+ 
		" nvl((a.basic_amt - a.exmp_amt),'0') "+ 
		" else "+ 
		" ceil(nvl((a.basic_amt - a.exmp_amt),'0')) "+ 
		" end "+ 
		" END basic_amt, "+ 
		" a.dredging_levy, "+ 
		" CASE "+ 
		" WHEN a.service_cd = 'S/9' "+ 
		" THEN nvl(a.levy_amt,'0') "+ 
		" ELSE 0 "+ 
		" END tanker_charge, "+ 
		" CASE "+ 
		" WHEN a.service_cd = 'S/9' "+ 
		" THEN nvl(a.exmp_amt,'0') "+ 
		" ELSE 0 "+ 
		" END cranage_charges, "+ 
		" CASE "+ 
		" WHEN a.service_cd = 'S/9' "+ 
		" THEN "+ 
		" nvl(a.ousting_prio_chrg,'0') "+ 
		" ELSE "+ 
		" nvl(a.levy_amt,'0') "+ 
		" END addl_charges , (a.service_tax + a.edu_cess + a.h_edu_cess) service_tax, "+ //addl_charges,gross_amt
		  "     a.gross_amt,  "+
		  "  nvl(to_char(a.hour_calc_st_dt,'dd-mm-rrrr hh24:mi'),' '), "+
         "  nvl(to_char(a.hour_calc_end_dt,'dd-mm-rrrr hh24:mi'),' ')  "+
			  " FROM vs_td_bill_asst a, vs_th_bill_asst b "+
		  " WHERE a.bill_asst_no = b.bill_asst_no "+
		  " AND b.vessel_no = ?1 "+//12-13/1115
		  " AND b.party_cd = ?2  "+ // 100045
		  " AND a.serv_req_id like ?3 " ;//+ // S/6
*/		
		
		
					   		
		System.out.println("sql01--"+qc);
		Query queryc = em.createNativeQuery(qc);
		queryc.setParameter(1, vesselno);
		queryc.setParameter(2, partycode);
		queryc.setParameter(3, servicetype);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) queryc.getResultList();
		ArrayList<VesselEndorsementEBean> assessedDetailList=new ArrayList<VesselEndorsementEBean>();
		ArrayList<String> totalAssessedAmtList=new ArrayList<String>();
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			VesselEndorsementEBean veEBean=new VesselEndorsementEBean();
			if(result[0]==null)
				veEBean.setServ_req_id_Assessed("");	
			else	
			 veEBean.setServ_req_id_Assessed(result[0].toString());
			
			if(result[1]==null)
				veEBean.setService_desc_Assessed("");	
			else	
			 veEBean.setService_desc_Assessed(result[1].toString());
			
			if(result[2]==null)
				veEBean.setLoc_cd_to_Assessed("");	
			else	
			 veEBean.setLoc_cd_to_Assessed(result[2].toString());
			

			if(result[3]==null || result[3].toString().equals("0") )
				veEBean.setBerth_hire_hour_Assessed("");	
			else	
			 veEBean.setBerth_hire_hour_Assessed(result[3].toString());
			
			if(result[4]==null)
			 veEBean.setRate_Assessed("");	
			else	
			veEBean.setRate_Assessed(result[4].toString());
			
			if(result[5]==null)
			veEBean.setBasic_amt_Assessed("0");	
			else
			veEBean.setBasic_amt_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[5].toString())));
			
			if(result[6]==null)
				veEBean.setDredging_levy_Assessed("0");	
			else
			veEBean.setDredging_levy_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[6].toString())));
			
			if(result[7]==null)
				veEBean.setTanker_charge_Assessed("0");	
			else
			veEBean.setTanker_charge_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[7].toString())));
			
			if(result[8]==null)
				veEBean.setCranage_charges_Assessed("0");	
			else
			veEBean.setCranage_charges_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[8].toString())));
			
			if(result[9]==null)
				veEBean.setAddl_charges("0");	
			else
			veEBean.setAddl_charges(ModelUtil.formatLakh(Double.parseDouble(result[9].toString())));
			
			if(result[10]==null)
				veEBean.setTot_service_tax_Assessed("0");	
			else
			veEBean.setTot_service_tax_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[10].toString())));
			
			if(result[11]==null)
			{
				veEBean.setGross_amt_Assessed("0");	
				total_assessedAmt="0";
				totalAssessedAmtList.add(total_assessedAmt);
			}	
			else
			{
			 veEBean.setGross_amt_Assessed(ModelUtil.formatLakh(Double.parseDouble(result[11].toString())));
			 total_assessedAmt=ModelUtil.formatLakh(Double.parseDouble(result[11].toString()));
			 if(total_assessedAmt.trim().equals(""))
			 {
				 total_assessedAmt="0";
			 }
			 totalAssessedAmtList.add(total_assessedAmt);
			}
			
					
			veEBean.setAsst_hour_calc_st_dt_s(result[12].toString());
			veEBean.setAsst_hour_calc_end_dt_s(result[13].toString());
			
			if(result[14]==null)
				result[14] = 0;
			veEBean.setSer_wise_ex_rate_Assessed(result[14].toString());
			
			assessedDetailList.add(veEBean);
		}
//		ArrayList<VesselEndorsementEBean> list = new ArrayList<VesselEndorsementEBean>();
		
//		for(int i=0;i<assessedDetailList.size();i++){
//			
//			VesselEndorsementEBean vaEBean = new VesselEndorsementEBean();
//			vaEBean=(VesselEndorsementEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])assessedDetailList.get(i),new String[]{"servReqIdAssess","rateAssess","billAmtAssess","servicetaxAssess","eduCessAssess","hEduCessAssess","grossAMTAssess"},VesselEndorsementEBean.class.getName());
//
//		    list.add(vaEBean);
//		}
		//================================SUVA   old  ====================== 
		//=============================END SUVA  old =====================
		
		if(resultList==null || resultList.size()==0 )
		{
			totalAssessedAmtList.add(total_assessedAmt);
		}
	
		return new Object[]{assessedDetailList,totalAssessedAmtList};
		
	}
	
	/*********************************************************************
	*
	* Method Name:			covertedAgentDatePrevAnchDtStatus
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get specific Transient field value the lookup table
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	public Object covertedAgentDatePrevAnchDtStatus(Object obj)
	{
		String vesselNo = (String)obj;
		String prevStatus="";
	//	String status="";
		String voyConDt="";
		String partcd="";
		String prevAgent="";
		String convagent="";
		String agentConDt="";
		String prevAnchorDt="";
		String convAgcode="";
		
		Query query = em.createNativeQuery("Select nvl(decode(prev_status,'F','Foreign','C','Coastal'),' '),nvl(decode(status_foreign_coastal,'F','Foreign','C','Coastal'),' '),nvl(to_char(conv_date,'dd-mm-rrrr HH24:MI'),' ') from VS_VOYAGE_CONVT_VW  where vsl_no='"+vesselNo+"' ");
		ArrayList<Object> resultset =(ArrayList<Object>)query.getResultList();
		
		Query query1 = em.createNativeQuery("Select nvl(prev_agent_code,' '),nvl(prev_agent_name,' '),nvl(agent_code,' '),nvl(agent_name,' '),nvl(to_char(conv_date,'dd-mm-rrrr HH24:MI'),' ') from VS_AGT_CONVT_VW where vsl_no='"+vesselNo+"' ");
		ArrayList<Object> resultset1 =(ArrayList<Object>)query1.getResultList();
		
		for(int i=0; resultset!=null && i< resultset.size(); i++)
		{
			Object[] result = (Object[]) resultset.get(i);
			
			prevStatus=result[0].toString();
	//		status=result[1].toString();
			voyConDt=result[2].toString();
			
			
		}
		
		for(int i=0; resultset1!=null && i< resultset1.size(); i++)
		{
			Object[] result = (Object[]) resultset1.get(i);
			
			partcd=result[0].toString();
			prevAgent=result[1].toString();
			convAgcode=result[2].toString();
			convagent=result[3].toString();
			agentConDt=result[4].toString();
			
		}
		
		//###############################################################################################################################################//	
		String tripNo=null;
		String previousVesselNo=null; 
		Date previousAnchoredDate=null;
		Date previousAnchoredTime=null;
		java.sql.Date anchorageDt =null;
		String imoNo=null;
		String prevAnchDt=null;
		
		Query query3 = em.createNativeQuery("Select nvl(ANC_DIRECT_BERTH_DT, EXPECTED_ARRIVAL_DATE) anchorage_dt,IMO_NUMBER from VS_VSINFO_VW where vessel_no='"+vesselNo+"' ");
		ArrayList<Object> resultset3 =(ArrayList<Object>)query3.getResultList();
		
		for(int i=0; resultset3!=null && i< resultset3.size(); i++)
		{
			Object[] result = (Object[]) resultset3.get(i);
			
			previousAnchoredDate=(Date)result[0];
		    anchorageDt = new java.sql.Date(previousAnchoredDate.getTime());
			imoNo=result[1].toString();
			
			
		}
		
		try{	
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_PORT_DUES_TRIP_PROC(?,?,?,?,?,?,?)}");
			//VS_SERVICE_ENDR_CALC_PROC(P_VESSEL_NO VARCHAR2,P_CAL_TYPE CHAR,P_PARTY_CD VARCHAR2,P_TRN_CD OUT VARCHAR2,P_SERVICE_CAT VARCHAR2 DEFAULT NULL)
			cs.setString(1, vesselNo);
			cs.setString(2, imoNo);
			cs.setDate(3, anchorageDt);
			cs.registerOutParameter(4, Types.VARCHAR);
			cs.registerOutParameter(5, Types.VARCHAR);
			cs.registerOutParameter(6, Types.VARCHAR);
			cs.registerOutParameter(7, Types.DATE);
			cs.execute();
			tripNo = cs.getString(4);
			cs.getString(5);
			previousVesselNo=cs.getString(6);
			previousAnchoredDate=cs.getDate(7);
			if(previousAnchoredDate==null ||previousAnchoredDate.equals("null"))
			{
				prevAnchDt="";
			}else
			{
				DateFormat df1 = new SimpleDateFormat("dd-MM-yyyy");
				prevAnchDt =df1.format(previousAnchoredDate);
				previousAnchoredTime=cs.getTime(7);
				prevAnchDt=prevAnchDt+" "+(previousAnchoredTime.toString()).substring(0, 5);
				//System.out.println("previousAnchoredDate :" +dt);
			}
			cs.close();
			conn.close();
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
			return new String[] {null,null};
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return new String[] {null,null};
		}
		
		
	//###############################################################################################################################################//	
		
		/*Query query3 = em.createNativeQuery("select nvl(to_char(c.ANCHORAGE_DT,'dd-mm-rrrr'),' ') from VS_T_BILL_INTERNAL_CALC c,VS_VSINFO_ENDR_VW b where "+
											" c.IMO_NUMBER = b.IMO_NUMBER "+
											" and ENTRY_SL_NO ='1'"+
											" and b.STATUS_FOREIGN_COASTAL ='C' "+
											" and b.VESSEL_NO ='"+vesselNo+"' ");
		
   ArrayList<Object> resultset3 =(ArrayList<Object>)query3.getResultList();
		
		for(int i=0; resultset3!=null && i< resultset.size(); i++)
		{
			if(resultset3.size()==0)
			{
				prevAnchorDt=" ";
			}
			else
			{
				Object result = (Object) resultset3.get(i);		
				prevAnchorDt=result.toString();
			}		
	}*/
		
		
		return new String[]{prevStatus,voyConDt,partcd,prevAgent,convAgcode,convagent,agentConDt,prevAnchDt,tripNo,previousVesselNo};
	}

	public Object getAgent(Object obj) 
	{
		String agent="";
		AgentRegistrationEBean bean = new AgentRegistrationEBean();
		bean = em.find(AgentRegistrationEBean.class,(String) obj);
		agent=bean.getAgent_nm();
		return agent;
	}

	@Override
	public Object getValidCertificate(Object obj) {
		// TODO Auto-generated method stub
		String vesselNo=obj.toString();
		String retnOPut="";
		String sql= "SELECT valid_certf_fn('"+vesselNo+"') FROM DUAL";
		Query querySQL = em.createNativeQuery(sql);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultListSQL= (ArrayList<Object>) querySQL.getResultList();
		if(resultListSQL!=null)
		{
			retnOPut =resultListSQL.get(0).toString();
		}
		
		return retnOPut;
	}
}
