package model.vessel.transaction.vesselAssessment;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DateFormat;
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

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.assessment.CNFASCDocumentDetailsPojo;
import model.portOperation.transaction.assessment.CNFASCDocumentExchangeDetailsPojo;
import model.portOperation.transaction.assessment.CNFASCDocumentHeaderPojo;
import model.portOperation.transaction.assessment.CNFASCDocumentReferencePojo;
import model.portOperation.transaction.assessment.CNFASCDocumentSummaryPojo;
import model.portOperation.transaction.assessment.ConfirmAsstOfCharges;
import model.portOperation.transaction.assessment.ConfirmationAdvAssChargesHeaderEBean;
import model.portOperation.transaction.assessment.PortAssessmentHeaderPojo;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.vessel.master.rate.LevyRateDetailEBean;
import model.vessel.master.rate.RateEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.termsCondition.TermsConditionEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlPK;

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




/**
 * Session Bean implementation class VesselSailOutSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class VesselAssessmentSBean implements  VesselAssessmentSBeanLocal,VesselAssessmentSBeanRemote{

	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTransaction;
    /**
     * Default constructor. 
     */
    public VesselAssessmentSBean() {
        // TODO Auto-generated constructor stub
    }
	
    /*********************************************************************
   	*
   	* Method Name:			getMaxSerial
   	* Date of Creation:		7-AUG-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To get Maximum serial number for each record 
   	*                       set
  	*
   	********************************************************************/
    private String getMaxSerial()
    {
    	String result= null;
    	Query query = em
    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(BILL_ASST_NO,INSTR(BILL_ASST_NO,'/',1,1)+1, "+
                                   " (INSTR(BILL_ASST_NO,'/',1,2))-(INSTR(BILL_ASST_NO,'/',1,1)+1))))+1,4,0) FROM VS_TH_BILL_ASST" );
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
    @SuppressWarnings("rawtypes")
	@Override
    public Object[] checkMandatorySaveMssg(Object obj) {
    	// TODO Auto-generated method stub
    	
    	Object[] ob =(Object[]) obj;
    	String vesselno= ob[0].toString();
    	String zone= ob[1].toString();
    	String portDues = null;
		String pilotage = null;
	    String berthHire = null;
	    String ret = "failure";
	    
	    String sql ="select v.VESSEL_TYPE from VS_VSINFO_VW v where v.VESSEL_NO='"+vesselno+"'";
	    Query query =em.createNativeQuery(sql);
	    ArrayList resultset =(ArrayList) query.getResultList();
	    String vslTypeCd="";
	    if(resultset==null || resultset.size()==0)
	    {
	    	vslTypeCd="";
	    }
	    else
	    {
	    	vslTypeCd=resultset.get(0).toString();
	    	System.out.println("vslTypeCd :" +vslTypeCd );
	    }
	    
    	VesselAssessmentSaveMessageEBean dataset = new VesselAssessmentSaveMessageEBean();
    	dataset = em.find(VesselAssessmentSaveMessageEBean.class,new VesselAssessmentSaveMessagePK(vslTypeCd,zone));
    	if(dataset==null)
    	{
    		ret="success";
    		return new Object[]{ret,portDues,pilotage,berthHire};
    	}
    	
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
    
    	return new Object[]{ret,portDues,pilotage,berthHire};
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
   	   	
   	private Object getCounterPaymentEBean(Object obj) {
   		// TODO Auto-generated method stub
   		
   		Object ob[] = (Object [])obj;
   		
   		Query query = em
				.createQuery(" SELECT cp " 
						+ " FROM CounterPaymentEBean cp " 
						+ " WHERE cp.type_of_transaction = ?1 " 
						+ " AND cp.ref_cfs_no = ?2 "
						+ " AND cp.ref_cfs_amend_no = ?3 ");
		
   		query.setParameter(1, "A"); // Endorsement Flag
   		query.setParameter(2, ob[0].toString()); // Ref_CFS_Number
   		query.setParameter(3, "0"); // CFS Amend No
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
     	CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}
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
   	
	private Object returnEDIMsgForVesselAssessment(Object obj,String cfsCode) {
		// TODO Auto-generated method stub
		CounterPaymentEBean VesselassEBean = (CounterPaymentEBean)obj;
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:	
		
		    Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, "DBN");
				String portBankName=(VesselassEBean.getPorts_bank_name()).substring(0,3);
				System.out.println("Output :"+portBankName);
				cs.setString(3, (VesselassEBean.getPorts_bank_name()).substring(0,3));
				cs.execute();			
				srl = cs.getString(1);
				
				ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,SENT_OUT) VALUES (?,?)");
				ps.setString(1,srl);
				ps.setDate(2,new java.sql.Date(new java.util.Date().getTime()));
				ps.execute();
				
				
			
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
		if(VesselassEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(VesselassEBean.getAgent_customer_id());	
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
			if(VesselassEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(VesselassEBean.getAgent_customer_name());	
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
					if(VesselassEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(VesselassEBean.getBank_account_type());	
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
					if(VesselassEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(VesselassEBean.getBank_ac_no());	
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
					service_type.append(cfsCode);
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
					if(VesselassEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(VesselassEBean.getVessel_no());	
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
					if(VesselassEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(VesselassEBean.getVessel_name());	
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
					if(VesselassEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(VesselassEBean.getVcn());	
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
		
		// Start of Assessment Number Preparation:	
					StringBuffer assesment_number=new StringBuffer();
									
					if(VesselassEBean.getRef_assessment_no()==null)
						{
						  assesment_number.append("");
						}
					else {
						assesment_number.append(VesselassEBean.getRef_assessment_no());
					}
					int assesment_number_length = assesment_number.length();
					if(assesment_number.length()>20)
					{
						assesment_number.subSequence(0,19);
					}else{
						for(int i=0;i<(20-assesment_number_length);i++){
							assesment_number.append(" ");
						}
					}
					finalValueString.append(assesment_number);

		// End of Assessment Number Preparation:
		
			
		// Start of Assessment Date Preparation:
			SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
			String assesment_date_s = s1.format(VesselassEBean.getRef_assessment_date());
				
			StringBuffer assesment_date=new StringBuffer();
			assesment_date.append(assesment_date_s);
			int assesment_date_length = assesment_date.length();
			if(assesment_date.length()>8)
			{
				assesment_date.subSequence(0,7);
			}else{
				for(int i=0;i<(8-assesment_date_length);i++){
					assesment_date.append(" ");
				}
			}
			finalValueString.append(assesment_date);

	  // End of Assessment Date Preparation:	
			
	 // Start of Amount Preparation:	
			StringBuffer amount=new StringBuffer();
			StringBuffer amountBuff =new StringBuffer();
			amount.append(VesselassEBean.getRef_assess_tot_amt());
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

	 // End of Amount Preparation:		
			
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
	 // Start of status Preparation:	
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
				//	SimpleDateFormat s2 = new SimpleDateFormat("ddMMyyyy");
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
					String sent_in_date_s = s3.format(new Date()); 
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
		
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		
		return finalValueString;

	}
	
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
	

	private Object getSevericePlanDetail(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob =(Object[]) obj;
		ServicePlanDtlEBean spEBean = new ServicePlanDtlEBean();
		spEBean = em.find(ServicePlanDtlEBean.class,new ServicePlanDtlPK(ob[0].toString(),ob[1].toString(),ob[2].toString()));
   					
   		return spEBean;
		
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
	@SuppressWarnings({ "rawtypes", "unchecked", "unused" })
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		VesselAssessmentEBean vaEBean = (VesselAssessmentEBean) obj;
		ServicePlanDtlEBean spEBean = new ServicePlanDtlEBean();
		
		//###########################################################################################################
		    //@@@@@@@@@@@@@@@@@@@@@@@@ Status Assigned according to vesselNo : 15/10/2013 :Starts @@@@@@@@@@
		//###########################################################################################################
		
		String vsslno = vaEBean.getVessel_no();
		
		String eql="SELECT v.status_foreign_coastal FROM VesselInfoViewEBean v where v.vessel_no=?1" ;
		Query query = em.createQuery(eql);
		query.setParameter(1, vsslno);
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		if(resultList==null || resultList.get(0)==null ||resultList.get(0).toString().trim().equals(""))
		{
			vaEBean.setStatus_foreign_coastal("");
		}else vaEBean.setStatus_foreign_coastal(resultList.get(0).toString().trim());
		
		//###########################################################################################################
	        //@@@@@@@@@@@@@@@@@@@@@@@@ Status Assigned according to vesselNo : 15/10/2013 :Ends @@@@@@@@@@@@
	    //###########################################################################################################
		
		
		//############################# FOR INVALID NUMBER VALIDATION:START ##################
		if(vaEBean.getReduced_grt_mt()==null || vaEBean.getReduced_grt_mt().equals(" "))
		{
			vaEBean.setReduced_grt_mt("");
		}
		if(vaEBean.getGrt_mt()==null || vaEBean.getGrt_mt().equals(" "))
		{
			vaEBean.setGrt_mt("");
		}
		if(vaEBean.getTotal_bill_due_amt()==null || vaEBean.getTotal_bill_due_amt().equals(" "))
		{
			vaEBean.setTotal_bill_due_amt("");
		}
		if( vaEBean.getExchange_sl_no()==null || vaEBean.getExchange_sl_no().equals(" "))
		{
			vaEBean.setExchange_sl_no("");
		}
		
		//############################# FOR INVALID NUMBER VALIDATION:END ##################
		
		//****************************************************************************************************************************//
		//************************************************** Header :Start ***********************************************************//
		//************************************************** Replacing comma *********************************************************//
		//****************************************************************************************************************************//
		
		 vaEBean.setTotal_bill_due_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vaEBean.getTotal_bill_due_amt()));
		 vaEBean.setExchange_sl_no(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vaEBean.getExchange_sl_no()));
		
		
		//****************************************************************************************************************************//
		//************************************************** Header :End *************************************************************//
		//****************************************************************************************************************************//
		
		//String year=null;	
   		try {
   			
   			userTransaction.begin();
   			Date billassDt = vaEBean.getBill_asst_dt();
   		//	String billassNo= ModelUtil.getMaxValPK("VS_TH_BILL_ASST","BILL_ASST_NO","",4);
//   			String billassNo= getMaxSerial();
//   			
//   			String EQL ="SELECT f.fin_year_desc FROM VesselFinancialYearEBean f " +
//   					    "WHERE f.start_date <= ?1 AND f.end_date >=?1 ";
//   			Query query = em.createQuery(EQL);
//   			query.setParameter(1,billassDt);
//   			@SuppressWarnings("unchecked")
//   			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
//   			if(resultList==null || resultList.size()==0 ||resultList.get(0)==null ||resultList.get(0).toString().trim().equals(""))
//   			{
//   				 year="Erryrfmt";
//   			}
//   			else
//   			{
//   				 year=resultList.get(0).toString();
//   			}
   			
   			String billassNoformat =null; //ModelUtil.getMaxValPK("VS_TD_SERVICE_PLAN","SERV_REQ_ID","",10);
//			String serial=null;
//			String year=null;
//   			boolean fetchedManCode=false;
//   			if(!fetchedManCode)
//			{
   				billassNoformat=getCFSNumber("VSL",vaEBean.getZone_id());
			   //servReqId=servReqId+"/"+manCode;
//			   fetchedManCode=true;
//			}
//			}else
//			{
//				String cfsArr[]=billassNoformat.split("/");
//				year=cfsArr[0];
//				serial=getSerialKey(cfsArr[1]);
//				billassNoformat=year+"/"+serial+"/"+"VSL";
//				
//			}
   			
   			//String billassNoformat= year+"/"+billassNo+"/VSL";
   			
   			vaEBean.setBill_asst_no(billassNoformat);
   			vaEBean.setAsst_reasst_flag("A");
   			
           ArrayList vesselAssessmentDetailList = (ArrayList)vaEBean.getVesselAssessmentDetailEBean();
        //   ArrayList<VesselAssessmentDetailExemptionEBean> list= new ArrayList<VesselAssessmentDetailExemptionEBean>();
           ArrayList<String> cfsList = new ArrayList<String>();
            
			if(vesselAssessmentDetailList != null){
				
				for(int i = 0;vesselAssessmentDetailList != null && i < vesselAssessmentDetailList.size();i++)
				{
					VesselAssessmentDetailEBean vEBean = (VesselAssessmentDetailEBean)vesselAssessmentDetailList.get(i);
					if (vaEBean.getBilling_mode_flag().equals("E")) 
					{
						String cfsNo= vEBean.getServ_req_id();
						cfsList.add(cfsNo);
					}	
					vEBean.setBill_asst_no(vaEBean.getBill_asst_no());
					Object[] obarray = {vaEBean.getCalinv_vcn(),vEBean.getServ_req_id(),vEBean.getServ_req_amendment_no()};
					spEBean = (ServicePlanDtlEBean)getSevericePlanDetail(obarray);
					spEBean.setBill_asst_no(vaEBean.getBill_asst_no());
					spEBean.setBill_asst_dt_s(vaEBean.getBill_asst_dt_s());
					em.merge(spEBean);
					String serial_no= Integer.toString(i+1);
					vEBean.setAsst_sl_no(serial_no);
					vEBean.setCreated_by(vaEBean.getCreated_by());
					vEBean.setCreated_on(vaEBean.getCreated_on());
					
					//############################# FOR INVALID NUMBER VALIDATION:START ##################
						if(vEBean.getAsst_sl_no()==null || vEBean.getAsst_sl_no().equals(" "))
						{
							vEBean.setAsst_sl_no("");
						}
						if(vEBean.getPort_dues_trip()==null || vEBean.getPort_dues_trip().equals(" "))
						{
							vEBean.setPort_dues_trip("");
						}
						if(vEBean.getBerth_hire_hour()==null || vEBean.getBerth_hire_hour().equals(" "))
						{
							vEBean.setBerth_hire_hour("");
						}
						if(vEBean.getServ_req_amendment_no()==null || vEBean.getServ_req_amendment_no().equals(" "))
						{
							vEBean.setServ_req_amendment_no("");
						}
						if(vEBean.getBasic_amt()==null || vEBean.getBasic_amt().equals(" "))
						{
							vEBean.setBasic_amt("");
						}
						if(vEBean.getExmp_amt()==null || vEBean.getExmp_amt().equals(" "))
						{
							vEBean.setExmp_amt("");
						}
						if( vEBean.getLevy_amt()==null || vEBean.getLevy_amt().equals(" "))
						{
							vEBean.setLevy_amt("");
						}
						if(vEBean.getNot_util_amt()==null ||vEBean.getNot_util_amt().equals(" "))
						{
							vEBean.setNot_util_amt("");
						}
						if(vEBean.getCancel_amt()==null || vEBean.getCancel_amt().equals(" "))
						{
							vEBean.setCancel_amt("");
						}
						if(vEBean.getBill_amt()==null || vEBean.getBill_amt().equals(" "))
						{
							vEBean.setBill_amt("");
						}
						if(vEBean.getBill_paid_amt()==null || vEBean.getBill_paid_amt().equals(" "))
						{
							vEBean.setBill_paid_amt("");
						}
						if(vEBean.getBill_due_amt()==null || vEBean.getBill_due_amt().equals(" "))
						{
							vEBean.setBill_due_amt("");
						}
						if(vEBean.getDredging_levy()==null || vEBean.getDredging_levy().equals(" "))
						{
							vEBean.setDredging_levy("");
						}
						if(vEBean.getOusting_prio_chrg()==null || vEBean.getOusting_prio_chrg().equals(" "))
						{
							vEBean.setOusting_prio_chrg("");
						}
						if(vEBean.getTrade_notice_exmp_amt()==null || vEBean.getTrade_notice_exmp_amt().equals(" "))
						{
							vEBean.setTrade_notice_exmp_amt("");
						}
						if(vEBean.getGross_amt()==null || vEBean.getGross_amt().equals(" "))
						{
							vEBean.setGross_amt("");
						}
						if(vEBean.getPenalty_amt()==null || vEBean.getPenalty_amt().equals(" "))
						{
							vEBean.setPenalty_amt("");
						}
						if(vEBean.getService_tax()==null || vEBean.getService_tax().equals(" "))
						{
							vEBean.setService_tax("");
						}
						if(vEBean.getTds()==null || vEBean.getTds().equals(" "))
						{
							vEBean.setTds("");
						}
						if(vEBean.getEdu_cess()==null || vEBean.getEdu_cess().equals(" "))
						{
							vEBean.setEdu_cess("");
						}
						if(vEBean.getH_edu_cess()==null || vEBean.getH_edu_cess().equals(" "))
						{
							vEBean.setH_edu_cess("");
						}
					
					//############################# FOR INVALID NUMBER VALIDATION:END ##################
						
						//****************************************************************************************************************************//
						//************************************************** Detail :Start ***********************************************************//
						//************************************************** Replacing comma *********************************************************//
						//****************************************************************************************************************************//
					
						 vEBean.setBasic_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getBasic_amt()));
						 vEBean.setExmp_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getExmp_amt()));
						 vEBean.setLevy_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getLevy_amt()));
						 vEBean.setNot_util_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getNot_util_amt()));
						 vEBean.setCancel_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getCancel_amt()));
						 vEBean.setBill_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getBill_amt()));
						 vEBean.setBill_paid_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getBill_paid_amt()));
						 vEBean.setBill_due_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getBill_due_amt()));
						 vEBean.setDredging_levy(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getDredging_levy()));
						 vEBean.setOusting_prio_chrg(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getOusting_prio_chrg()));
						 vEBean.setTrade_notice_exmp_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getTrade_notice_exmp_amt()));
						 vEBean.setGross_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getGross_amt()));
						 vEBean.setPenalty_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getPenalty_amt()));
						 vEBean.setService_tax(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getService_tax()));
						 vEBean.setTds(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getTds()));
						 vEBean.setEdu_cess(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getEdu_cess()));
						 vEBean.setH_edu_cess(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vEBean.getH_edu_cess()));
						 
						
						//****************************************************************************************************************************//
						//************************************************** Detail :End *************************************************************//
						//****************************************************************************************************************************//
					
					String serviceKey =vEBean.getServicekey();
					if(serviceKey.equals("vs.serviceType.berthHire")||serviceKey.equals("vs.serviceType.MiscBerthHire")||serviceKey.equals("vs.serviceType.MiscAnchorage")|| serviceKey.equals("vs.serviceType.anchorage")||serviceKey.equals("vs.serviceType.portDues"))
					{
//					     if(vEBean.getExempcode()==null || vEBean.getExempcode().equals(""))
//					     {
//						       // Do nothing--------------------------------
//					     }
//					     else{
//					    	 
//					    	 VesselAssessmentDetailExemptionEBean vexEBean = new VesselAssessmentDetailExemptionEBean();
//								vexEBean.setBill_asst_no(vaEBean.getBill_asst_no());
//								vexEBean.setAsst_sl_no(vEBean.getAsst_sl_no());
//								vexEBean.setExem_rate_cd(vEBean.getExempcode());//discuss
//								vexEBean.setExmp_amt(vEBean.getExmp_amt());
//								vexEBean.setServ_req_id(vEBean.getServ_req_id());
//								vexEBean.setServ_req_amendment_no(vEBean.getServ_req_amendment_no());
//								String exempslno =ModelUtil.getMaxValPK("VS_TDOFD_ASST_EXEMPTION","EXMP_SL_NO","",1);
//								vexEBean.setExmp_sl_no(exempslno);
//								vexEBean.setRate_cd(vEBean.getRate_cd());
//								vexEBean.setExmp_remarks(vEBean.getDtl_remarks());//discuss
//								vexEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
//								vexEBean.setCreated_by(vaEBean.getCreated_by());
//								vexEBean.setCreated_on(vaEBean.getCreated_on());
//							    list.add(vexEBean);
//								vEBean.setVesselAssessmentDetailExemptionEBean(list);
//					     }
						
						if(vEBean.getVesselAssessmentDetailExemptionEBean()!=null)
						{
							 ArrayList vesselAssessmentDetailExemptionList = (ArrayList)vEBean.getVesselAssessmentDetailExemptionEBean();
							 
							 if(vesselAssessmentDetailExemptionList != null)
	   			               {
									
									for(int j = 0;vesselAssessmentDetailExemptionList != null && j < vesselAssessmentDetailExemptionList.size();j++)
									{
										VesselAssessmentDetailExemptionEBean vexEBean = (VesselAssessmentDetailExemptionEBean)vesselAssessmentDetailExemptionList.get(j);
										  vexEBean.setBill_asst_no(vaEBean.getBill_asst_no());
										  vexEBean.setAsst_sl_no(vEBean.getAsst_sl_no());
										  String serial_no2= Integer.toString(j+1);
										  vexEBean.setExmp_sl_no(serial_no2);
										 // vlEBean.setRate_cd(vEBean.getRate_cd());
										  vexEBean.setExmp_remarks(vEBean.getDtl_remarks());//discuss
										  vexEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
										  vexEBean.setCreated_by(vaEBean.getCreated_by());
										  vexEBean.setCreated_on(vaEBean.getCreated_on());
										  
										//############################# FOR INVALID NUMBER VALIDATION:START ##################
											if( vexEBean.getExmp_amt()==null || vexEBean.getExmp_amt().equals(" "))
											{
												vexEBean.setExmp_amt("");
											}
											if(vexEBean.getExmp_amt()==null || vexEBean.getServ_req_amendment_no().equals(" "))
											{
												vexEBean.setServ_req_amendment_no("");
											}
											if(vexEBean.getExmp_amt()==null || vexEBean.getAsst_sl_no().equals(" "))
											{
												vexEBean.setAsst_sl_no("");
											}
											if( vexEBean.getExmp_amt()==null || vexEBean.getExmp_sl_no().equals(" "))
											{
												vexEBean.setExmp_sl_no("");
											}
																						
											//############################# FOR INVALID NUMBER VALIDATION:END ##################
										
											//****************************************************************************************************************************//
											//************************************************** Exemption Detail :Start ***********************************************************//
											//************************************************** Replacing comma *********************************************************//
											//****************************************************************************************************************************//
										
											   vexEBean.setExmp_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vexEBean.getExmp_amt()));
																				
											
											//****************************************************************************************************************************//
											//************************************************** Exemption Detail :End *************************************************************//
											//****************************************************************************************************************************//
									}	
						       }
						
					     }
					
					}//end if of servicekey
					if(vEBean.getVesselAssessmentDetailLevyEBean()!=null)
					{
						 ArrayList vesselAssessmentDetailLevyList = (ArrayList)vEBean.getVesselAssessmentDetailLevyEBean();
						 
						 if(vesselAssessmentDetailLevyList != null)
   			               {
								
								for(int j = 0;vesselAssessmentDetailLevyList != null && j < vesselAssessmentDetailLevyList.size();j++)
								{
									VesselAssessmentDetailLevyEBean vlEBean = (VesselAssessmentDetailLevyEBean)vesselAssessmentDetailLevyList.get(j);
									vlEBean.setBill_asst_no(vaEBean.getBill_asst_no());
									vlEBean.setAsst_sl_no(vEBean.getAsst_sl_no());
									  String serial_no2= Integer.toString(j+1);
									  vlEBean.setLevy_sl_no(serial_no2);
									 // vlEBean.setRate_cd(vEBean.getRate_cd());
									  vlEBean.setLevy_remarks(vEBean.getDtl_remarks());//discuss
									  vlEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
									  vlEBean.setCreated_by(vaEBean.getCreated_by());
									  vlEBean.setCreated_on(vaEBean.getCreated_on());
									  
										//############################# FOR INVALID NUMBER VALIDATION:START ##################
										if(vlEBean.getLevy_sl_no()==null || vlEBean.getLevy_sl_no().equals(" "))
										{
											vlEBean.setLevy_sl_no("");
										}
										if(vlEBean.getServ_req_amendment_no()==null || vlEBean.getServ_req_amendment_no().equals(" "))
										{
											vlEBean.setServ_req_amendment_no("");
										}
										if(vlEBean.getAsst_sl_no()==null || vlEBean.getAsst_sl_no().equals(" "))
										{
											vlEBean.setAsst_sl_no("");
										}
										if(vlEBean.getLevy_amt()==null || vlEBean.getLevy_amt().equals(" "))
										{
											vlEBean.setLevy_amt("");
										}
																					
										//############################# FOR INVALID NUMBER VALIDATION:END ##################
										//****************************************************************************************************************************//
										//************************************************** Levy Detail :Start ***********************************************************//
										//************************************************** Replacing comma *********************************************************//
										//****************************************************************************************************************************//
									
										   vlEBean.setLevy_amt(ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(vlEBean.getLevy_amt()));
																			
										
										//****************************************************************************************************************************//
										//************************************************** Levy Detail :End *************************************************************//
										//****************************************************************************************************************************//
									
								}	
					       }
					
				     }
										
				}
			
			}
   //			em.merge(spEBean);
   			em.persist(vaEBean);
   			em.flush();
   			
   			/*
   		    * *****************************************************************************************************************************************
   		    *                                       PCS MESSAGE FOR VESSEL ASSESSMENT :STARTS
   		    * *****************************************************************************************************************************************			
   		    */
   			
			// PCS Payment : START
			if(vaEBean.getBilling_mode_flag().equals("P"))
			{
				DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
		   		DateFormat ddMMyyyyHHmm = new SimpleDateFormat("ddMMyyyy:HH:mm");
				
				String cnfasc="SELECT c FROM ConfirmationAdvAssChargesHeaderEBean c WHERE c.port_assessment_no=?1";
				Query query1 = em.createQuery(cnfasc);
				query1.setParameter(1,vaEBean.getBill_asst_no());
				ArrayList<Object> holder= (ArrayList<Object>) query1.getResultList();
				
				String cnfVslDetail=" select a.GROSS_AMT, "+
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
				query2.setParameter(1,vaEBean.getBill_asst_no());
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
					//vsl.setRebateRate(rebateRate)
					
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
//				recPartyList.add("REC1");
//				recPartyList.add("REC2");
//				
//				nocPartyList.add(new StringBuffer("NOT1"));
//				nocPartyList.add(new StringBuffer("NOT2"));
				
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
				if (actualFile.createNewFile())
					System.out.println("File is created");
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
					return new String[] { "err", eMsg };
				}
			 }
			}
			// PCS Payment : END
			
		   /*
			* *****************************************************************************************************************************************
			*                                           PCS MESSAGE FOR VESSEL ASSESSMENT :ENDS
			* *****************************************************************************************************************************************			
		   */	
			
   /*
    * *****************************************************************************************************************************************
    *                                       EDI MESSAGE FOR VESSEL ASSESSMENT :STARTS
    * *****************************************************************************************************************************************			
    */
//   			if(cfsList.size()!=0){
//   				String pk="";
//			   				for(int i=0;cfsList !=null && i< cfsList.size();i++)
//			   				{
//			   					pk = cfsList.get(i).toString();
//			   					String cfsCode=pk.substring(11);
//											if (vaEBean.getBilling_mode_flag().equals("E")) 
//											{
//												/*
//												 * Code to generate EDI Messages
//												 * ------Start----  
//												 */
//												Object[] objt = {pk};
//												CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
//												Object retObj = this.returnEDIMsgForVesselAssessment(counterPaymentEBean,cfsCode);
//												String msg = retObj.toString();
//												String filename = msg.substring(17, 25);
//												String dirName = EjbProperties
//														.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//												String fileName = filename + ".dbn";
//												File dir = new File(dirName);
//												if (dir.exists()) {
//													System.out.println("Directory already exists");
//								
//												} else {
//													System.out.println("New Directory creation");
//													dir.mkdirs();
//												}
//												File actualFile = new File(dir, fileName);
//												if (actualFile.createNewFile())
//													System.out.println("File is created");
//												try {
//													BufferedWriter out = new BufferedWriter(new FileWriter(
//															actualFile));
//													String outText = msg.toString();
//													out.write(outText);
//													out.close();
//												} catch (IOException e) {
//													e.printStackTrace();
//												}
//								//				/*----End----*/
//												
//										 }
//			   				}				
//   			}		
			
   /*
	* *****************************************************************************************************************************************
	*                                           EDI MESSAGE FOR VESSEL ASSESSMENT :ENDS
	* *****************************************************************************************************************************************			
   */
			userTransaction.commit();
   			return new String[] { "success",vaEBean.getBill_asst_no()};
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
    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(BILL_ASST_NO,INSTR(BILL_ASST_NO,'/',1,1)+1, "+
                                   " (INSTR(BILL_ASST_NO,'/',1,2))-(INSTR(BILL_ASST_NO,'/',1,1)+1))))+1,4,0) FROM VS_TH_BILL_ASST" +
                                   " WHERE BILL_ASST_NO like '"+yr+"' AND BILL_ASST_NO like '"+serviceCode1+"' " );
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
		    			.createNativeQuery("SELECT lpad(max(to_number(SUBSTR(BILL_ASST_NO,INSTR(BILL_ASST_NO,'/',1,1)+1, "+
		                                   " (INSTR(BILL_ASST_NO,'/',1,2))-(INSTR(BILL_ASST_NO,'/',1,1)+1))))+1,4,0) FROM VS_TH_BILL_ASST" +
		                                   " WHERE BILL_ASST_NO like '"+frmt+"' AND BILL_ASST_NO like '"+serviceCode1+"' " );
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
		VesselAssessmentEBean vaEBean = (VesselAssessmentEBean) obj;
			
   		try {
   			
   			userTransaction.begin();		
           @SuppressWarnings("rawtypes")
		   ArrayList vesselAssessmentDetailList = (ArrayList)vaEBean.getVesselAssessmentDetailEBean();
			
			if(vesselAssessmentDetailList != null)
			{
				
				for(int i = 0;vesselAssessmentDetailList != null && i < vesselAssessmentDetailList.size();i++)
				{
					VesselAssessmentDetailEBean vEBean = (VesselAssessmentDetailEBean)vesselAssessmentDetailList.get(i);
					vEBean.setCreated_by(vaEBean.getCreated_by());
					vEBean.setCreated_on(vaEBean.getCreated_on());
					vEBean.setModified_by(vaEBean.getModified_by());
					vEBean.setModified_on(vaEBean.getModified_on());
				
								
			   }
			}
			
			
   			em.merge(vaEBean);
   			em.flush();
   			userTransaction.commit();
   			return new String[] { "success",vaEBean.getBill_asst_no()};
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
    
	
	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
   		return null;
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
	
	//DecimalFormat decim = new DecimalFormat("#0.00");
	String[] ob = (String[])obj;
	
	String vesselNo= (String)ob[0];
	String vesselNm= (String)ob[1];
	String agent=(String)ob[2];
	String bill_asst_no =(String)ob[3];
	String bill_asst_dt_s= (String)ob[4];
	String billing_mode_flag_desc= (String)ob[5];
	String total_bill_due_amt= (String)ob[6];
	String user_id = (String)ob[7];
	String selectedZoneID= (String)ob[8];
	String flag=(String)ob[9];
	String filter=(String)ob[10];
	
	vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
	vesselNm  = "%" + (String)ob[1].toUpperCase() + "%";
	agent  = "%" + (String)ob[2].toUpperCase() + "%";
	bill_asst_no  = "%" + (String)ob[3].toUpperCase() + "%";
	bill_asst_dt_s  = "%" + (String)ob[4].toUpperCase() + "%";
	billing_mode_flag_desc  = "%" + (String)ob[5].toUpperCase() + "%";
	total_bill_due_amt  = "%" + (String)ob[6].toUpperCase() + "%";
	//flag  = "%" + (String)ob[7].toUpperCase() + "%";
	
	
	Query query = null;
	String 	q=null;
	
	if(filter.equals("all"))
	{
	 	q = ("SELECT DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,va.bill_asst_no,va.bill_asst_dt,va.billing_mode_flag,va.total_bill_due_amt"+
				 " FROM VesselAssessmentEBean va,VesselInfoViewEBean vs,AgentRegistrationEBean a "+
				 " WHERE UPPER(va.vessel_no) LIKE ?1 "+
				 " AND UPPER(vs.vessel_name) LIKE ?2 "+
				 " AND UPPER(a.agent_nm) LIKE ?3 "+
				 " AND UPPER(va.bill_asst_no) LIKE ?4 "+
				 " AND UPPER(NVL(TO_CHAR(va.bill_asst_dt,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?5 "+
				 " AND UPPER(DECODE(va.billing_mode_flag,'P','PCS','E','EDI','S','SAP')) LIKE ?6 "+
				 " AND UPPER(va.total_bill_due_amt) LIKE ?7 "+
				 " AND va.asst_reasst_flag= ?8 "+
				 " AND vs.vessel_no = va.vessel_no "+
				 " AND va.party_cd = a.party_cd "+
			//	 " AND va.created_by = ?9 "+
				 " AND NVL(va.zone_id,'ZONE/1') = ?9 "+//10
				 " ORDER BY va.vessel_no desc ");
	}else if(filter.equals("tugHire"))
	{
		q = ("SELECT DISTINCT(va.vessel_no),vs.vessel_name,a.agent_nm,va.bill_asst_no,va.bill_asst_dt,va.billing_mode_flag,va.total_bill_due_amt"+
				 " FROM VesselAssessmentEBean va,VesselInfoViewEBean vs,AgentRegistrationEBean a,VesselAssessmentDetailEBean vad"+
				 " WHERE UPPER(va.vessel_no) LIKE ?1 "+
				 " AND UPPER(vs.vessel_name) LIKE ?2 "+
				 " AND UPPER(a.agent_nm) LIKE ?3 "+
				 " AND UPPER(va.bill_asst_no) LIKE ?4 "+
				 " AND UPPER(NVL(TO_CHAR(va.bill_asst_dt,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?5 "+
				 " AND UPPER(DECODE(va.billing_mode_flag,'P','PCS','E','EDI','S','SAP')) LIKE ?6 "+
				 " AND UPPER(va.total_bill_due_amt) LIKE ?7 "+
				 " AND va.asst_reasst_flag= ?8 "+
				 " AND vs.vessel_no = va.vessel_no "+
				 " AND va.bill_asst_no = vad.bill_asst_no "+
				 " AND va.party_cd = a.party_cd "+
				 " AND vad.serv_req_id like '%TUG%' "+
				 " AND NVL(va.zone_id,'ZONE/1') = ?9 "+//10
				 " ORDER BY va.vessel_no desc ");
	}
		query = em.createQuery(q);	
		
		query.setParameter(1, vesselNo);
		query.setParameter(2, vesselNm);
		query.setParameter(3, agent);
		query.setParameter(4, bill_asst_no);
		query.setParameter(5, bill_asst_dt_s);
		query.setParameter(6, billing_mode_flag_desc);
		query.setParameter(7, total_bill_due_amt);
		query.setParameter(8, flag);
	//	query.setParameter(9, user_id);
		query.setParameter(9, selectedZoneID);//10
		
		

	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	ArrayList<Object> newList=new ArrayList<Object>();
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		
		VesselAssessmentEBean vaEBean=new VesselAssessmentEBean();
		
		vaEBean.setVessel_no(result[0].toString());
		vaEBean.setVessel_name(result[1].toString());
		vaEBean.setAgent(result[2].toString());
		vaEBean.setBill_asst_no(result[3].toString());
		vaEBean.setBill_asst_dt((Date) result[4]);
		vaEBean.setBilling_mode_flag(result[5].toString());
		//vaEBean.setTotal_bill_due_amt(decim.format(Double.parseDouble(result[6].toString())));
		vaEBean.setTotal_bill_due_amt(ModelUtil.formatLakh(Double.parseDouble(result[6].toString())));
		
		newList.add(vaEBean);
	}
	
	return newList;
	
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
		
		VesselAssessmentEBean vaEBean = new VesselAssessmentEBean();
      try {
   			
   		  userTransaction.begin();
		
		vaEBean = em.find(VesselAssessmentEBean.class,(String) obj);
   		ModelUtil.loadData(vaEBean.getVesselAssessmentDetailEBean());
   		
   		for(int ctr = 0;vaEBean.getVesselAssessmentDetailEBean() !=null && ctr < vaEBean.getVesselAssessmentDetailEBean().size();ctr++)
		{
			ModelUtil.loadData(((VesselAssessmentDetailEBean)vaEBean.getVesselAssessmentDetailEBean().get(ctr)).getVesselAssessmentDetailLevyEBean());
		}//End of For loop
   	    userTransaction.commit();
   		return vaEBean;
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
				ArrayList<VesselAssessmentEBean> list = new ArrayList<VesselAssessmentEBean>();
				
				for(int i=0;i<resultList.size();i++){
					
					VesselAssessmentEBean vaEBean = new VesselAssessmentEBean();
					vaEBean=(VesselAssessmentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"terms_condt_Details","terms_condt_cd"},VesselAssessmentEBean.class.getName());
			
				    list.add(vaEBean);
				    
				}
				return list;
		}else if(param.equals("detail"))
		{
       ArrayList<VesselAssessmentDetailEBean> list = new ArrayList<VesselAssessmentDetailEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			VesselAssessmentDetailEBean vaEBean = new VesselAssessmentDetailEBean();
			vaEBean=(VesselAssessmentDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"terms_condt_details","terms_condt_cd"},VesselAssessmentDetailEBean.class.getName());
	
		    list.add(vaEBean);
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
		Object[] obj=(Object[])ob;
		String param =(String)obj[0];
		String zonefiltr=(String)obj[1];
		String eql=null;
		if(param.equals("_DISABLED"))
		{
		eql="SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,a.agent_nm,v.party_cd,v.vessel_typenm,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,v.reduced_grt_mt "+
	             " FROM VesselInfoViewEBean v, AgentRegistrationEBean a,ServicePlanHdrEBean b " +
	             " WHERE v.calinv_vcn = b.calinv_vcn AND v.party_cd=a.party_cd AND nvl(v.zone_id,'ZONE/1')='"+zonefiltr+"' " +
	             "AND v.vessel_no NOT IN (SELECT v.vessel_no FROM VesselAssessmentEBean v)" ;
		}
		else if(param.equals("_ENABLED"))
		{
			eql="SELECT distinct v.vessel_no,v.vessel_name,v.mt_mv,v.calinv_vcn,a.agent_nm,v.party_cd,v.vessel_typenm,v.grt_mt,v.nrt_mt,v.loa_meter,v.status_foreign_coastal,v.reduced_grt_mt "+
		             " FROM VesselInfoViewEBean v, AgentRegistrationEBean a,ServicePlanHdrEBean b " +
		             " WHERE v.calinv_vcn = b.calinv_vcn AND v.party_cd=a.party_cd AND nvl(v.zone_id,'ZONE/1')='"+zonefiltr+"' "+
		             " AND v.vessel_no  IN (SELECT v.vessel_no FROM VesselAssessmentEBean v )" ;
		}
		Query query = em.createQuery(eql);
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
		
		ArrayList<VesselAssessmentEBean> list = new ArrayList<VesselAssessmentEBean>();
		
		for(int i=0;i<newList.size();i++){
			
			VesselAssessmentEBean vaEBean = new VesselAssessmentEBean();
			vaEBean=(VesselAssessmentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])newList.get(i),new String[]{"vessel_no","vessel_name","mv_mt_flag","calinv_vcn","agent","party_cd","vesseltype","grt_mt","nrt","loa","voyagestatus","reduced_grt_mt"},VesselAssessmentEBean.class.getName());
	
		    list.add(vaEBean);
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
		
		
		ArrayList<VesselAssessmentDetailEBean> list = new ArrayList<VesselAssessmentDetailEBean>();
		
		for(int i=0;i<resultList.size();i++)
		{
			
			VesselAssessmentDetailEBean vadEBean = new VesselAssessmentDetailEBean();
			vadEBean=(VesselAssessmentDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"exmpDetail","trade_notice_exmp_cd","exmpRate"},VesselAssessmentDetailEBean.class.getName());
	
		    list.add(vadEBean);
		}
		
		return list;
	}

	/*********************************************************************
	*
	* Method Name:			populateVesselAssessmentDtl
	* Date of Creation:		02-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Detail data
	 * @throws SQLException 
	*
	********************************************************************/ 
	
	@SuppressWarnings("unchecked")
	public Object populateVesselAssessmentDtl(Object obj) 
	{
		//VesselAssessmentHeaderStageEBean vaEBean = new VesselAssessmentHeaderStageEBean();
		String stageAssNo=null;
		Object[] ob=(Object[])obj;
		String vessel_no=ob[0].toString();
		String party_cd=ob[1].toString();
		String servicecat =ob[2].toString();
		
	try{	
		if(servicecat.equals(""))
		{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		String type="A";
		//cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_SERVICE_AMT_CALC_PROC(?,?,?)}");
		cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_SERVICE_ASST_CALC_PROC(?,?,?,?)}");
		cs.setString(1,vessel_no);
		cs.setString(2, type);
		cs.setString(3, party_cd);
		cs.registerOutParameter(4, Types.VARCHAR);
		cs.execute();
		stageAssNo = cs.getString(4);
		cs.close();
		conn.close();
		}
		else{
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			String type="A";
			//cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_SERVICE_AMT_CALC_PROC(?,?,?)}");
			cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_SERVICE_ASST_CALC_PROC(?,?,?,?,?)}");
			cs.setString(1,vessel_no);
			cs.setString(2, type);
			cs.setString(3, party_cd);
			cs.registerOutParameter(4, Types.VARCHAR);
			cs.setString(5, servicecat);
			cs.execute();
			stageAssNo = cs.getString(4);
			cs.close();
			conn.close();
		}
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
   		String eql="select p from VesselAssessmentHeaderStageEBean p where p.bill_asst_no=?1 ";//p.calinv_vcn=?1 and p.asst_reasst_flag=?2
   		Query query = em.createQuery(eql);
   		query.setParameter(1, stageAssNo);
   		//query.setParameter(2, "A");
   		ArrayList<VesselAssessmentDetailStageEBean> detaillist = new ArrayList<VesselAssessmentDetailStageEBean>();
	    ArrayList<VesselAssessmentDODLevyStageEBean> LevyDODlist2=new ArrayList<VesselAssessmentDODLevyStageEBean>();
	    ArrayList<VesselAssessmentDODExemptionStageEBean> ExempDODlist2=new ArrayList<VesselAssessmentDODExemptionStageEBean>();
	    
   		ArrayList<VesselAssessmentHeaderStageEBean> vaEBeanResultset = (ArrayList<VesselAssessmentHeaderStageEBean>)query.getResultList();
   		if(vaEBeanResultset.size()!=0)
	         {
		   		 for(int i=0;vaEBeanResultset!=null && i<vaEBeanResultset.size();i++)
				   		{
		   			        VesselAssessmentHeaderStageEBean vaEBean = (VesselAssessmentHeaderStageEBean)vaEBeanResultset.get(i);
		   			         
		   			            exchange_rate=vaEBean.getExchange_sl_no();
		   			            String detaileql="select p from VesselAssessmentDetailStageEBean p where p.bill_asst_no=?1 ";
		   			        	Query query1 = em.createQuery(detaileql);
		   			    		query1.setParameter(1, vaEBean.getBill_asst_no());
		   			    		ArrayList<VesselAssessmentDetailStageEBean> vadEBeanResultset = (ArrayList<VesselAssessmentDetailStageEBean>)query1.getResultList();
		   			    		if(vadEBeanResultset.size()!=0)
		   			    		{
				   			    		for(int j=0;vaEBeanResultset!=null && j<vadEBeanResultset.size();j++)
						   			    		{
						   			    			    VesselAssessmentDetailStageEBean vadEBean =(VesselAssessmentDetailStageEBean)vadEBeanResultset.get(j);
						   			    			    String asst_no=vadEBean.getAsst_sl_no();
						   			    			    System.out.println("asst_no= "+asst_no);
						   			    			 /*String sqlnative="SELECT " +
			   			    			    		         "CASE "+
													         "  WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
													         " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
													         " 'S/57','S/58','S/59','S/60') then nvl(a.berth_hire_hour,'0') "+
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
														      "     THEN 0  "+   
														      "  ELSE nvl(a.levy_amt,'0') "+
														     " END addl_charges "+
														     " FROM vs_td_bill_asst_st a, vs_th_bill_asst_st b "+
														     " WHERE a.bill_asst_no = b.bill_asst_no "+
														     " AND b.bill_asst_no = '"+stageAssNo+"' "+
														     " AND a.asst_sl_no='"+asst_no+"' ";
			   			    			    */
						   			    			    
						   			    			 String sqlnative= "SELECT "+
						   			    			" CASE "+
						   			    			" WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
						   			    			" 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
						   			    			" 'S/57','S/58','S/59','S/60') then nvl(a.berth_hire_hour,'0') "+
						   			    			" else 0 end HOUR, "+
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
						   			    			" nvl(a.ousting_prio_chrg,'0')+nvl(a.penalty_amt,'0') "+
						   			    			" ELSE "+
						   			    			" nvl(a.levy_amt,'0')+nvl(a.penalty_amt,'0') "+
						   			    			" END addl_charges "+
						   			    			" FROM vs_td_bill_asst_st a, vs_th_bill_asst_st b "+
						   			    			" WHERE a.bill_asst_no = b.bill_asst_no "+
						   			    			" AND b.bill_asst_no ='"+stageAssNo+"' "+
						   			    			" AND a.asst_sl_no='"+asst_no+"' ";

			   			    			 System.out.println("sqlnative= "+sqlnative);
			   			    			    
			   			    			    Query qry=em.createNativeQuery(sqlnative);
			   			    			    ArrayList<Object> list = (ArrayList<Object>)qry.getResultList(); 
			   			    			    for(int s=0;list!=null && s<list.size();s++)
			   			    			    {
			   			    			    	Object[] result = (Object[])list.get(s);
			   			    			    	
			   			    			    	if(result[0].toString().equals("0"))
			   			    			    		vadEBean.setHour("");
			   			    			    	else	
			   			    			    		vadEBean.setHour(result[0].toString());
			   			    			    	vadEBean.setBasic_amount(result[1].toString());
			   			    			    	vadEBean.setTanker_charge(result[2].toString());
			   			    			    	vadEBean.setCranage_charges(result[3].toString());
			   			    			    	vadEBean.setAddl_charges(result[4].toString());
			   			    			    	
			   			    			    }
						   			    			    detaillist.add(vadEBean);
						   			    			 	String detailLevyeql="select p from VesselAssessmentDODLevyStageEBean p where p.bill_asst_no=?1 and p.asst_sl_no=?2 ";
						   		   			        	Query query2 = em.createQuery(detailLevyeql);
						   		   			    		query2.setParameter(1, stageAssNo);
						   		   			    	    query2.setParameter(2, vadEBean.getAsst_sl_no());
						   		   			    		ArrayList<VesselAssessmentDODLevyStageEBean> vadELBeanResultset = (ArrayList<VesselAssessmentDODLevyStageEBean>)query2.getResultList();
						   		   			    		if(vadELBeanResultset.size()!=0)
						   		   			    		{
								   		   			    		 for(int k=0;vadELBeanResultset!=null && k<vadELBeanResultset.size();k++)
								   		   			    		 {
								   		   			    		     VesselAssessmentDODLevyStageEBean vadLevyEBean =(VesselAssessmentDODLevyStageEBean)vadELBeanResultset.get(k); 
								   		   			    		     LevyDODlist2.add(vadLevyEBean);
								   		   			    		 }
						   		   			    		}
						   		   			    		
						   		   			    		
							   		   			    	String detailexempeql="select p from VesselAssessmentDODExemptionStageEBean p where p.bill_asst_no=?1 and p.asst_sl_no=?2 ";
						   		   			        	Query query3 = em.createQuery(detailexempeql);
						   		   			    		query3.setParameter(1, stageAssNo);
						   		   			    	    query3.setParameter(2, vadEBean.getAsst_sl_no());
						   		   			    		ArrayList<VesselAssessmentDODExemptionStageEBean> vadEEBeanResultset = (ArrayList<VesselAssessmentDODExemptionStageEBean>)query3.getResultList();
						   		   			    		if(vadEEBeanResultset.size()!=0)
						   		   			    		{
								   		   			    		 for(int k=0;vadEEBeanResultset!=null && k<vadEEBeanResultset.size();k++)
								   		   			    		 {
									   		   			    		VesselAssessmentDODExemptionStageEBean vadExempEBean =(VesselAssessmentDODExemptionStageEBean)vadEEBeanResultset.get(k); 
									   		   			    	    ExempDODlist2.add(vadExempEBean);
								   		   			    		 }
						   		   			    		}
						   		   			    		
						   			    			
						   			    		}
		   			    		} 		
		   			        
		   			   
				   		}
	           }	    
   		  Object oblist[] ={detaillist,LevyDODlist2,ExempDODlist2,exchange_rate};
   		  this.delete(stageAssNo);
   		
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
    	String billAmt =ModelUtil.unformatLakhIntegerLongDoubleBigDecimal(ob[0].toString());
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
	* Method Name:			populateVesselReAssessmentDtl
	* Date of Creation:		02-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Detail data
	*
	********************************************************************/ 
	
	@SuppressWarnings("unchecked")
	public Object populateVesselReAssessmentDtl(Object obj) 
	{
		//VesselAssessmentHeaderStageEBean vaEBean = new VesselAssessmentHeaderStageEBean();
		String stageAssNo=null;
		try{	
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			String type="R";
			cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_SERVICE_AMT_CALC_PROC(?,?,?)}");
			cs.setString(1, obj.toString());
			cs.setString(2, type);
			cs.registerOutParameter(3, Types.VARCHAR);
			cs.execute();
			stageAssNo = cs.getString(3);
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
		
		String eql="select p from VesselAssessmentHeaderStageEBean p where p.bill_asst_no=?1 ";//p.calinv_vcn=?1 and p.asst_reasst_flag=?2
   		Query query = em.createQuery(eql);
   		query.setParameter(1, stageAssNo);
   		//query.setParameter(2, "A");
   		ArrayList<VesselAssessmentDetailStageEBean> detaillist = new ArrayList<VesselAssessmentDetailStageEBean>();
	    ArrayList<VesselAssessmentDODLevyStageEBean> LevyDODlist2=new ArrayList<VesselAssessmentDODLevyStageEBean>();
	    ArrayList<VesselAssessmentDODExemptionStageEBean> ExempDODlist2=new ArrayList<VesselAssessmentDODExemptionStageEBean>();
	    
   		ArrayList<VesselAssessmentHeaderStageEBean> vaEBeanResultset = (ArrayList<VesselAssessmentHeaderStageEBean>)query.getResultList();
   		if(vaEBeanResultset.size()!=0)
	         {
		   		 for(int i=0;vaEBeanResultset!=null && i<vaEBeanResultset.size();i++)
				   		{
		   			        VesselAssessmentHeaderStageEBean vaEBean = (VesselAssessmentHeaderStageEBean)vaEBeanResultset.get(i);
		   			         
		   			        	String detaileql="select p from VesselAssessmentDetailStageEBean p where p.bill_asst_no=?1 ";
		   			        	Query query1 = em.createQuery(detaileql);
		   			    		query1.setParameter(1, vaEBean.getBill_asst_no());
		   			    		ArrayList<VesselAssessmentDetailStageEBean> vadEBeanResultset = (ArrayList<VesselAssessmentDetailStageEBean>)query1.getResultList();
		   			    		if(vadEBeanResultset.size()!=0)
		   			    		{
				   			    		for(int j=0;vaEBeanResultset!=null && j<vadEBeanResultset.size();j++)
						   			    		{
						   			    			    VesselAssessmentDetailStageEBean vadEBean =(VesselAssessmentDetailStageEBean)vadEBeanResultset.get(j);
						   			    			    String asst_no=vadEBean.getAsst_sl_no();
						   			    			    System.out.println("asst_no= "+asst_no);
						   			    			    detaillist.add(vadEBean);
						   			    			 	String detailLevyeql="select p from VesselAssessmentDODLevyStageEBean p where p.bill_asst_no=?1 and p.asst_sl_no=?2 ";
						   		   			        	Query query2 = em.createQuery(detailLevyeql);
						   		   			    		query2.setParameter(1, stageAssNo);
						   		   			    	    query2.setParameter(2, vadEBean.getAsst_sl_no());
						   		   			    		ArrayList<VesselAssessmentDODLevyStageEBean> vadELBeanResultset = (ArrayList<VesselAssessmentDODLevyStageEBean>)query2.getResultList();
						   		   			    		if(vadELBeanResultset.size()!=0)
						   		   			    		{
								   		   			    		 for(int k=0;vadELBeanResultset!=null && k<vadELBeanResultset.size();k++)
								   		   			    		 {
								   		   			    		     VesselAssessmentDODLevyStageEBean vadLevyEBean =(VesselAssessmentDODLevyStageEBean)vadELBeanResultset.get(k); 
								   		   			    		     LevyDODlist2.add(vadLevyEBean);
								   		   			    		 }
						   		   			    		}	
						   		   			    		
						   		   			    		
						   		   			    	String detailexempeql="select p from VesselAssessmentDODExemptionStageEBean p where p.bill_asst_no=?1 and p.asst_sl_no=?2 ";
					   		   			        	Query query3 = em.createQuery(detailexempeql);
					   		   			    		query3.setParameter(1, stageAssNo);
					   		   			    	    query3.setParameter(2, vadEBean.getAsst_sl_no());
					   		   			    		ArrayList<VesselAssessmentDODExemptionStageEBean> vadEEBeanResultset = (ArrayList<VesselAssessmentDODExemptionStageEBean>)query3.getResultList();
					   		   			    		if(vadEEBeanResultset.size()!=0)
					   		   			    		{
							   		   			    		 for(int k=0;vadEEBeanResultset!=null && k<vadEEBeanResultset.size();k++)
							   		   			    		 {
								   		   			    		VesselAssessmentDODExemptionStageEBean vadExempEBean =(VesselAssessmentDODExemptionStageEBean)vadEEBeanResultset.get(k); 
								   		   			    	    ExempDODlist2.add(vadExempEBean);
							   		   			    		 }
					   		   			    		}
						   			    			
						   			    		}
		   			    		} 		
		   			        
		   			   
				   		}
	           }	    
   		  Object oblist[] ={detaillist,LevyDODlist2,ExempDODlist2};
   		  this.delete(stageAssNo);
   		
   		return oblist;
   		
   		
		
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
		
		VesselAssessmentHeaderStageEBean headerEBean = new VesselAssessmentHeaderStageEBean();
		try {
			userTransaction.begin();
				 headerEBean = em.find(VesselAssessmentHeaderStageEBean.class, (String) obj);
				 			 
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

//	@SuppressWarnings({ "unchecked", "rawtypes", "unused" })
//	@Override
//	public Object populateVesselAssessmentDtl(Object obj) {
//		// TODO Auto-generated method stub
//		Object pkey ="";
//		
//		
//		DecimalFormat decim = new DecimalFormat("#0.00");
//		Object berth="";
//		Double grt_mt=0.00;
//		Double perQyt=0.00;
//		Double inr_rate=0.00;
//		Double usd_rate=0.00;
//		String inr="";
//		String usd="";
//		String unitappliper="";
//		String statusForeignCostal="";
//		Double applicableRateShift=0.00;
//		Double unitperqtyLevy=0.00;
//		Double cargoHdleRate=0.00;
//		Double totallevyamt=0.00;
//		String rateuom ="";
//    	String flagusdToinr="";
//    	Double mininrcharge=0.00;
//    	Double minusdcharge=0.00;
//    	Double totalqty=0.00;
//    	String exempcode="";
//    	String exempdetail="";
//    	Double exemperqty=0.00;
//		String exempuomkey="";
//		Double basicAmt=0.00;
//		Double rate_inr_out=0.00;
//		Double rate_usd_out=0.00;
//		Double rate_inr_out_min=0.00;
//		Double rate_usd_out_min=0.00;
//		String out_convt_usd_to_inr_flag="";
//		String berthtype="";
//		String levycd="";
//		int levyslno=0;
//		String uomcd="";
//		Double unitperqty=0.00;
//		String appliratecd="";
//		String levydetail="";
//		String uompkey="";
//		String loccatfrom="";
//		String loccdto="";
//		String nonperiodholiflag="";
//		String servplanloc_cat_cd1="";
//		String servplanlocationcd2="";
//		String partteherofflag="";
//		Double levyrate_inr=0.00;
//		Double levyrate_usd=0.00;
//		String dustcargoflag="";
//		Double cargohandlecharge=0.00;
//		String vessel_no="";
//		String exchangedt="";
//		Double exchangeusdrate_in_inr=0.00;
//		String ratecode="";
//		
//		String param=(String) obj;
//		String sql= " select a.SERV_REQ_ID, a.SERVICE_CD,C.SERVICE_DESC ,a.RATE_CD, d.RATE_DETAILS,a.PORT_CONV_FLAG,C.SERVICE_TYPE_CD,a.TOTAL_QTY,a.SERV_REQ_AMENDMENT_NO,a.BERTH_TYPE_FLAG,a.LOC_CAT_CD1,a.LOCATION_CD2"+
//					"	from VS_TD_SERVICE_PLAN a, "+
//					"	VS_M_SERVICES C, vs_m_normal_rate d "+
//					"	where a.SERVICE_CD = c.SERVICE_CD "+
//					"	and a.RATE_CD = d.RATE_CD "+
//					"	and a.CALINV_VCN =?1 "+
//					"	and (a.SERV_REQ_ID, a.SERV_REQ_AMENDMENT_NO) in (select a.SERV_REQ_ID, max(a.SERV_REQ_AMENDMENT_NO) from "+
//	                "   VS_TD_SERVICE_PLAN a group by a.SERV_REQ_ID) ";
//		
//		
//		Query query = em.createNativeQuery(sql);
//		query.setParameter(1, param);
//		ArrayList<Object> resultlist= (ArrayList<Object>) query.getResultList();
//		
//		ArrayList list=new ArrayList();
//		ArrayList list2=new ArrayList();
//		if(resultlist==null ||resultlist.size()==0)
//		{
//			System.out.println(sql+"......... :resultset has either returned null value or 'size == 0'...Developer Please check" );
//			
//			Object oblist[] ={null,null};
//			return oblist;
//		}
//		for(int i=0;resultlist!=null && i<resultlist.size();i++)
//		{
//			VesselAssessmentDetailEBean vaDtlEBean=new VesselAssessmentDetailEBean();
//			Object[] ob=(Object[]) resultlist.get(i);
//			
//			String servreqid=ob[0].toString();
//			vaDtlEBean.setServ_req_id(ob[0].toString());
//			vaDtlEBean.setService_cd(ob[1].toString());
//			vaDtlEBean.setService_desc(ob[2].toString());
//			if(ob[3]==null || ob[3].toString().trim().equals(""))
//			{
//				ratecode="";
//				vaDtlEBean.setRate_cd("");
//			}
//			else
//			{
//			 ratecode=ob[3].toString();
//			vaDtlEBean.setRate_cd(ob[3].toString());
//			}
//			vaDtlEBean.setRate_Details(ob[4].toString());
//			if(ob[5]==null || ob[5].toString().trim().equals(""))
//			{
//			  ob[5]="N";
//			  vaDtlEBean.setPort_conv_flag(ob[5].toString());
//			} 
//			else
//				vaDtlEBean.setPort_conv_flag(ob[5].toString());
//			String portConvflag=ob[5].toString();
//			String servicetype=ob[6].toString();
//			if(ob[7]==null || ob[7].toString().trim().equals("") )
//			{
//				totalqty=0.00;
//			}else
//			 totalqty=Double.parseDouble(decim.format(Double.parseDouble(ob[7].toString())));
//			 vaDtlEBean.setServ_req_amendment_no(ob[8].toString());
//			 if(ob[9]==null || ob[9].toString().trim().equals("") )
//				{
//				 berthtype="";
//				}
//			 else
//				 berthtype=ob[9].toString();
//			 
//			 if(ob[10]==null || ob[10].toString().trim().equals("") )
//				{
//				 servplanloc_cat_cd1="";
//				}
//			 else
//				 servplanloc_cat_cd1=ob[10].toString();
//			 
//			 if(ob[11]==null || ob[11].toString().trim().equals("") )
//				{
//				 servplanlocationcd2="";
//				}
//			 else
//				 servplanlocationcd2=ob[11].toString();
//			 
//			 
//			Double Exemption_amt=0.00;
//		//	vaDtlEBean.setExmp_amt(Double.toString(Exemption_amt));
//			
//			
//			if(portConvflag==null ||portConvflag.trim().equals("")||portConvflag.equals("N"))// port convenience flag check :starts
//			{
//							/*
//							 * ************** System @param fetching:Starts*******************************
//							 */
//							Query query1=em.createNativeQuery(" select x.PKEY from TC_GN_M_SYSTEMPARAMS x where x.PVAL = '"+servicetype+"' AND PKEY LIKE 'vs%'");
//							ArrayList<Object> newResultList = (ArrayList<Object>) query1
//									.getResultList();
//							if(newResultList==null ||newResultList.size()==0 )
//							{
//							    pkey ="";
//							    
//							}
//							else{
//								pkey = newResultList.get(0);
//							}
//							
//							
//							/*
//							 * ************** System @param fetching:Ends*******************************
//							 */
//							
//							/*
//							 * ************** Fetching data from view :Starts*******************************
//							 */
//							
//							 String sql3="select v.GRT_MT,v.STATUS_FOREIGN_COASTAL,v.VESSEL_NO "+
//										 " from VS_VSINFO_VW v "+
//										  " where v.CALINV_VCN=?1";
//							 
//							 Query query3 = em.createNativeQuery(sql3);
//							 query3.setParameter(1,param );
//							 ArrayList<Object> resultListview = (ArrayList<Object>) query3
//										.getResultList();
//							int size= resultListview.size();
//							if(resultListview==null || size==0 )
//							{
//								grt_mt=0.00;
//								statusForeignCostal="";
//								vessel_no="";
//							}
//							for(int v=0;resultListview!=null && v< size;v++ )
//							{
//								Object[] result = (Object[])resultListview.get(v);
//								if(result[0]==null || result[0].toString().trim().equals(""))
//								{
//									grt_mt=0.00;
//								}
//								else
//								  grt_mt= Double.parseDouble(decim.format(Double.parseDouble(result[0].toString())));
//								
//								if(result[1]==null || result[1].toString().trim().equals(""))
//								{	
//									statusForeignCostal="";
//								}
//								else
//								   statusForeignCostal= result[1].toString();
//								
//								if(result[2]==null || result[2].toString().trim().equals(""))
//								{	
//									vessel_no="";
//								}
//								else
//									vessel_no= result[2].toString();
//								
//							}
//							 
//							 
//							 /*
//							  * ************** Fetching data from view :Ends*******************************
//							  */
//					if(pkey.equals("vs.serviceType.waterSupply"))//serviceType // ST/9 //1
//					 {
//						 ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//						 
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
//
//					     for(int r=0;resultlst!=null && r<size3;r++)
//					     {
//					    	 Object[] obr= (Object[])resultlst.get(r);
//					    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//								{
//					    		 perQyt=0.00;
//								}
//					    	 else
//					    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//					    	 
//					    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//								{
//					    		 inr_rate=0.00;
//								}
//					    	 else
//					    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//					    	 
//					    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//								{
//					    		 usd_rate=0.00;
//								}
//					    	 else
//					    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//					    	 
//					    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//								{
//					    		 rateuom="";
//								}
//					    	 else
//					    	  rateuom =obr[3].toString();
//					    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//					    		 
//					    		  flagusdToinr="N";
//					    	  }
//					    	  else if(obr[4].toString().trim().equals("Y"))
//					    	    flagusdToinr="Y";
//					    	  
//					    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//					    	  {
//					    		  mininrcharge=0.00;
//					    	  }
//					    	  else
//					    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//					    	  
//					    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//					    	  {
//					    		  minusdcharge=0.00;
//					    	  }
//					    	  else
//					    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//					    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//					    	  {
//					    	     rate_inr_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//					    	  
//					    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//					    	  {
//					    	     rate_usd_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
//					    	  
//					    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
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
//					    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//					    	  
//					    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//					    	  {
//					    		  rate_usd_out_min = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//					    	  
//					     }
//	   					     basicAmt=0.00;
//	   					     
//	   					     
//	   					    Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"' AND PKEY LIKE 'vs%'");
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
//							if(uomPkey.equals("vs.uom.litre"))
//							{
//														
//								basicAmt =totalqty*perQyt;
//							}
//							else if(uomPkey.equals("vs.uom.trip"))
//							{
//	   					       basicAmt= totalqty * perQyt;
//							}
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
//                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//				   							      
//				   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//				   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//				   							    {
//				   							    	exchangeusdrate_in_inr=0.00;
//				   							    }
//				   							    else{
//						   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//						   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//								   						if(minusdcharge >basicAmt)
//														   {
//															   basicAmt=minusdcharge;
//														   } 
//				   							    }
//				   							  }
//				   							  else
//				   							  {
//				   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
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
//	   					vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//	   					vaDtlEBean.setLevy_amt("0.00");
//	   					vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//	   					vaDtlEBean.setBill_due_amt(decim.format(basicAmt));
//	   					vaDtlEBean.setBill_amt(decim.format(basicAmt));
//										
//					 }
//					else	
//					  if(pkey.equals("vs.serviceType.anchorage"))//serviceType // ST/6 //2
//							{
//							  
//						  
//						   basicAmt=0.00;
//						    /*
//	   					     * ----------------------- BASIC CALCULATION:STARTS------------------------------------------
//	   					     */
//						   
//						     // for Basic Calculation for anchorage--------------------------------------------------------------------									
//							
//							
//						     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//						     int size3=resultlst.size();
//						     if(resultlst==null || size3==0)
//						     {
//						    	 perQyt=0.00;
//						    	 inr_rate=0.00;
//						    	 usd_rate=0.00;
//						    	 rateuom="";
//						    	 flagusdToinr=""; 
//						    	 mininrcharge=0.00;
//						    	 minusdcharge=0.00;
//						    	 rate_inr_out = 0.00;
//						    	 rate_usd_out = 0.00;
//						    	 out_convt_usd_to_inr_flag ="";
//						    	 rate_inr_out_min = 0.00;
//						    	 rate_usd_out_min = 0.00;
//						    	 
//						     }
//
//						     for(int r=0;resultlst!=null && r<size3;r++)
//						     {
//						    	 Object[] obr= (Object[])resultlst.get(r);
//						    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//									{
//						    		 perQyt=0.00;
//									}
//						    	 else
//						    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//						    	 
//						    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//									{
//						    		 inr_rate=0.00;
//									}
//						    	 else
//						    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//						    	 
//						    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//									{
//						    		 usd_rate=0.00;
//									}
//						    	 else
//						    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//						    	 
//						    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//									{
//						    		 rateuom="";
//									}
//						    	 else
//						    	  rateuom =obr[3].toString();
//						    	 
//						    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//							    		 
//						    		  flagusdToinr="N";
//						    	  }
//						    	  else if(obr[4].toString().trim().equals("Y"))
//						    	    flagusdToinr="Y";
//						    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//						    	  {
//						    		  mininrcharge=0.00;
//						    	  }
//						    	  else
//						    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//						    	  
//						    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//						    	  {
//						    		  minusdcharge=0.00;
//						    	  }
//						    	  else
//						    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//						    	  
//						    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//						    	  {
//						    	     rate_inr_out = 0.00;
//						    	  }
//						    	  else
//						    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//						    	  
//						    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//						    	  {
//						    	     rate_usd_out = 0.00;
//						    	  }
//						    	  else
//						    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
//						    	  
//						    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//						    	  {
//						    	     out_convt_usd_to_inr_flag ="N";
//						    	  }
//						    	  else
//						    		  out_convt_usd_to_inr_flag=obr[9].toString();
//						    	  
//						    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//						    	  {
//						    		  rate_inr_out_min = 0.00;
//						    	  }
//						    	  else
//						    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//						    	  
//						    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//						    	  {
//						    		  rate_usd_out_min = 0.00;
//						    	  }
//						    	  else
//						    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//						    }
//							//----------------new addedd-------------------------------------------
//						     
//						     
//						     Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"' AND PKEY LIKE 'vs%'");
//								ArrayList<Object> uompercentResultlist1= (ArrayList<Object>) uompercentQuery.getResultList();
//								String uomPkey ="";
//								if(uompercentResultlist1==null ||uompercentResultlist1.size()==0 || 
//								   uompercentResultlist1.get(0)==null ||uompercentResultlist1.get(0).equals(""))
//								{
//								  uomPkey ="";
//								}	     
//								else
//								{
//									uomPkey= uompercentResultlist1.get(0).toString();
//								}
//								
//							
//								if(uomPkey.equals("vs.uom.hour"))
//								{
//									int roundedhour=0; 
//									 
//									BigDecimal hour  = totalServicePeriodInHr(servreqid);
//									String hr = String.valueOf(hour);//Double.toString(hour);
//									
//									roundedhour = Integer.parseInt(hr);
//									int indexOfDecimalPt = hr.indexOf('.');
//									if(indexOfDecimalPt > 0)
//											{
//										      String lefthr= hr.substring(0,indexOfDecimalPt-1);
//										      String fractionhr=hr.substring(indexOfDecimalPt+1);
//										      int lhr=Integer.parseInt(lefthr);
//										      int rhr=Integer.parseInt(fractionhr);
//										      if(rhr>0)								      
//										       roundedhour =lhr+1;
//										      
//											}
//									else   {
//								           roundedhour =Integer.parseInt(hr);
//							               }
//							   			basicAmt= roundedhour * grt_mt * perQyt;
//								}
//						     
//						     
//						     
//						     
//						     
//						     //-----------------------------------------end----------------------
//						     
//						    //    basicAmt=0.00;
//						      //  basicAmt= grt_mt* perQyt;
//						     if(berthtype.equals("I"))   
//						     
//						     {
//								    
////								  if(statusForeignCostal.equals("F"))
////								 {
////									   basicAmt= basicAmt* usd_rate;
////									   if(minusdcharge >basicAmt)
////									   {
////										   basicAmt=minusdcharge;
////									   }
////									   									   
////								 }
//						    	 
//						    	 if(statusForeignCostal.equals("F"))
//								 {
//		   						  
//			   						  if(flagusdToinr.equals("Y"))
//			   						  {
//			   							 basicAmt= basicAmt* usd_rate;
//					   						if(minusdcharge >basicAmt)
//											   {
//												   basicAmt=minusdcharge;
//											   }
//			   						  }
//			   						  else if(flagusdToinr.equals("N"))
//			   						  {
//					   					//---- Conversation of exchange rate:Starts------------
//			   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//			   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//			   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//			   							  if(result==null)
//			   							  {
//			   								  exchangedt ="";
//			   							  }
//			   							  else
//			   							  {
//			   								  exchangedt=result.get(0).toString();
//			   									   							
//			   							  }
//			   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																						 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																						  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																						  "and DEL_FLAG='N'");
//			   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//					   							if(result1==null)
//					   							  {
//					   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//	                                                                                               " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//					   							      
//					   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//					   							    if(result2==null)
//					   							    {
//					   							    	exchangeusdrate_in_inr=0.00;
//					   							    }
//					   							    else{
//							   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//							   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//									   						if(minusdcharge >basicAmt)
//															   {
//																   basicAmt=minusdcharge;
//															   } 
//					   							    }
//					   							  }
//					   							  else
//					   							  {
//					   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
//					   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   }   								
//					   							  }
//					   						   
//			   						  }	
//								 }else if(statusForeignCostal.equals("C"))
//								 {
//									 basicAmt= basicAmt* inr_rate;
//									 if(mininrcharge >basicAmt)
//									   {
//										   basicAmt=mininrcharge;
//									   }
//									 
//								 }
//								 else
//								 {
//									 basicAmt=0.00;
//								 }
//								   
//								     
//						   
//						     }
//						     else if(berthtype.equals("O"))
//						     {
////						    	 if(statusForeignCostal.equals("F"))
////								 {
////									   basicAmt= basicAmt* rate_usd_out;
////									   if(rate_usd_out_min >basicAmt)
////									   {
////										   basicAmt=rate_usd_out_min;
////									   }
////									   									   
////								 }
//						    	 
//						    	 if(statusForeignCostal.equals("F"))
//								 {
//		   						  
//			   						  if(flagusdToinr.equals("Y"))
//			   						  {
//			   							 basicAmt= basicAmt* usd_rate;
//					   						if(minusdcharge >basicAmt)
//											   {
//												   basicAmt=minusdcharge;
//											   }
//			   						  }
//			   						  else if(flagusdToinr.equals("N"))
//			   						  {
//					   					//---- Conversation of exchange rate:Starts------------
//			   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//			   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//			   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//			   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//			   							  {
//			   								  exchangedt ="";
//			   							  }
//			   							  else
//			   							  {
//			   								  exchangedt=result.get(0).toString();
//			   									   							
//			   							  }
//			   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																						 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																						  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																						  "and DEL_FLAG='N'");
//			   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//			   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//					   							  {
//					   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//	                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//					   							      
//					   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//					   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//					   							    {
//					   							    	exchangeusdrate_in_inr=0.00;
//					   							    }
//					   							    else{
//							   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//							   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//									   						if(minusdcharge >basicAmt)
//															   {
//																   basicAmt=minusdcharge;
//															   } 
//					   							    }
//					   							  }
//					   							  else
//					   							  {
//					   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
//					   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   }   								
//					   							  }
//					   						   
//			   						  }	
//								 }else if(statusForeignCostal.equals("C"))
//								 {
//									 basicAmt= basicAmt* rate_inr_out;
//									 if(rate_inr_out_min >basicAmt)
//									   {
//										   basicAmt=rate_inr_out_min;
//									   }
//									 
//								 }
//								 else
//								 {
//									 basicAmt=0.00;
//								 }
//						     }
//						     vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//						   /*
//	   					     * ----------------------- BASIC CALCULATION:ENDS------------------------------------------
//	   					     */
//						   
//						   
//						  
//						    /*
//	   					     * ----------------------- EXEMPTION CALCULATION:STARTS------------------------------------------
//	   					     */
//											    
//	   					    ArrayList<Object> Exempresultlst= (ArrayList<Object>)ForExemptionQueryResultset(ob[3]);
//	   					 if(Exempresultlst==null ||Exempresultlst.size()==0)
//	   				        {
//	   				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//	   				        	vaDtlEBean.setExempcode(exempcode);
//	   				        	vaDtlEBean.setExempdetail(exempdetail);
//	   				        }
//	   				        for(int r=0;Exempresultlst!=null && r<Exempresultlst.size();r++)
//					        {
//	   				        	Object[] obr= (Object[])Exempresultlst.get(r);
//	   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//								{
//	   				        		exempcode="";
//								}
//					    	   else
//					    		exempcode=obr[0].toString();
//	   				        	
//	   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//								{
//	   				        		exempdetail="";
//								}
//					    	   else
//	   				        	exempdetail=obr[1].toString();
//	   				      	   				        		   				        	
//	   				        	if(obr[2]==null || obr[2].toString().trim().equals(""))
//								{
//	   				        		exemperqty=0.00;
//								}
//					    	   else
//	   				        	exemperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//	   				        	if(obr[3]==null || obr[3].toString().trim().equals(""))
//								{
//	   				        		exempuomkey="";
//								}
//					    	   else
//					    		   exempuomkey=obr[3].toString();
//	   				        	
//	   				        	
//	   				        	if(exempuomkey.equals("vs.uom.percent")){
//	   				        		Exemption_amt= basicAmt * (exemperqty/100);
//	   				        	    }
//	   				        	
//	   				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//	   				        	vaDtlEBean.setExempcode(exempcode);
//	   				        	vaDtlEBean.setExempdetail(exempdetail);
//	   				        	
//	   				        
//					        }
//					        /*
//	   					     * ----------------------- EXEMPTION CALCULATION:ENDS------------------------------------------
//	   					     */
//	   				        
//	   				        vaDtlEBean.setLevy_amt("0.00");
//				        	vaDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)));
//				        	vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));			
//							}
//					else		
//					  if(pkey.equals("vs.serviceType.portDues"))//serviceType // ST/3 //3
//						{
//						  // for Basic Calculation for PortDues--------------------------------------------------------------------									
//							
//							
//						     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//						     int size3=resultlst.size();
//						     if(resultlst==null || size3==0)
//						     {
//						    	 perQyt=0.00;
//						    	 inr_rate=0.00;
//						    	 usd_rate=0.00;
//						    	 rateuom="";
//						    	 flagusdToinr=""; 
//						    	 mininrcharge=0.00;
//						    	 minusdcharge=0.00;
//						    	 rate_inr_out = 0.00;
//						    	 rate_usd_out = 0.00;
//						    	 out_convt_usd_to_inr_flag ="";
//						    	 rate_inr_out_min = 0.00;
//						    	 rate_usd_out_min = 0.00;
//						    	 
//						     }
//
//						     for(int r=0;resultlst!=null && r<size3;r++)
//						     {
//						    	 Object[] obr= (Object[])resultlst.get(r);
//						    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//									{
//						    		 perQyt=0.00;
//									}
//						    	 else
//						    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//						    	 
//						    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//									{
//						    		 inr_rate=0.00;
//									}
//						    	 else
//						    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//						    	 
//						    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//									{
//						    		 usd_rate=0.00;
//									}
//						    	 else
//						    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//						    	 
//						    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//									{
//						    		 rateuom="";
//									}
//						    	 else
//						    	  rateuom =obr[3].toString();
//						    	 
//						    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//							    		 
//						    		  flagusdToinr="N";
//						    	  }
//						    	  else if(obr[4].toString().trim().equals("Y"))
//						    	    flagusdToinr="Y";
//						    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//						    	  {
//						    		  mininrcharge=0.00;
//						    	  }
//						    	  else
//						    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//						    	  
//						    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//						    	  {
//						    		  minusdcharge=0.00;
//						    	  }
//						    	  else
//						    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//						    	 
//						    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//						    	  {
//						    	     rate_inr_out = 0.00;
//						    	  }
//						    	  else
//						    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//						    	  
//						    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//						    	  {
//						    	     rate_usd_out = 0.00;
//						    	  }
//						    	  else
//						    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
//						    	  
//						    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//						    	  {
//						    	     out_convt_usd_to_inr_flag ="N";
//						    	  }
//						    	  else
//						    		  out_convt_usd_to_inr_flag=obr[9].toString();
//						    	  
//						    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//						    	  {
//						    		  rate_inr_out_min = 0.00;
//						    	  }
//						    	  else
//						    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//						    	  
//						    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//						    	  {
//						    		  rate_usd_out_min = 0.00;
//						    	  }
//						    	  else
//						    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//						    }
//								     
//						     
//						        basicAmt=0.00;
//								     basicAmt= grt_mt* perQyt;
//								     if(statusForeignCostal.equals("F"))
//									 {
//			   						  
//				   						  if(flagusdToinr.equals("Y"))
//				   						  {
//				   							 basicAmt= basicAmt* usd_rate;
//						   						if(minusdcharge >basicAmt)
//												   {
//													   basicAmt=minusdcharge;
//												   }
//				   						  }
//				   						  else if(flagusdToinr.equals("N"))
//				   						  {
//						   					//---- Conversation of exchange rate:Starts------------
//				   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//				   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//				   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//				   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//				   							  {
//				   								  exchangedt ="";
//				   							  }
//				   							  else
//				   							  {
//				   								  exchangedt=result.get(0).toString();
//				   									   							
//				   							  }
//				   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																							 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																							  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																							  "and DEL_FLAG='N'");
//				   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//				   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//						   							  {
//						   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//		                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//						   							      
//						   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//						   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//						   							    {
//						   							    	exchangeusdrate_in_inr=0.00;
//						   							    }
//						   							    else{
//								   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//								   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//										   						if(minusdcharge >basicAmt)
//																   {
//																	   basicAmt=minusdcharge;
//																   } 
//						   							    }
//						   							  }
//						   							  else
//						   							  {
//						   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
//						   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//								   						if(minusdcharge >basicAmt)
//														   {
//															   basicAmt=minusdcharge;
//														   }   								
//						   							  }
//						   						   
//				   						  }	
//									 }else if(statusForeignCostal.equals("C"))
//								 {
//									 basicAmt= basicAmt* inr_rate;
//									 if(mininrcharge >basicAmt)
//									   {
//										   basicAmt=mininrcharge;
//									   }
//									 
//								 }
//								 else
//								 {
//									 basicAmt=0.00;
//								 }
//								   
//								     vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//								     
//								     
//								     /*
//				   					     * ----------------------- EXEMPTION CALCULATION:STARTS------------------------------------------
//				   					     */
//				   					    ArrayList<Object> Exempresultlst= (ArrayList<Object>)ForExemptionQueryResultset(ob[3]);
//				   				        if(Exempresultlst==null ||Exempresultlst.size()==0)
//				   				        {
//				   				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//				   				        	vaDtlEBean.setExempcode(exempcode);
//				   				        	vaDtlEBean.setExempdetail(exempdetail);
//				   				        }
//				   					    for(int r=0;Exempresultlst!=null && r<Exempresultlst.size();r++)
//								        {
//				   				        	Object[] obr= (Object[])Exempresultlst.get(r);
//				   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//											{
//				   				        		exempcode="";
//											}
//								    	   else
//								    		exempcode=obr[0].toString();
//				   				        	
//				   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//											{
//				   				        		exempdetail="";
//											}
//								    	   else
//				   				        	exempdetail=obr[1].toString();
//				   				        				   				        	
//				   				        	if(obr[2]==null || obr[2].toString().trim().equals(""))
//											{
//				   				        		exemperqty=0.00;
//											}
//								    	   else
//				   				        	exemperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//				   				        	if(obr[3]==null || obr[3].toString().trim().equals(""))
//											{
//				   				        		exempuomkey="";
//											}
//								    	   else
//								    		   exempuomkey=obr[3].toString();
//				   				        	
//				   				        	
//				   				        	if(exempuomkey.equals("vs.uom.percent")){
//				   				        		Exemption_amt= basicAmt * (exemperqty/100);
//				   				        	    }
//				   				        	
//				   				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//				   				        	vaDtlEBean.setExempcode(exempcode);
//				   				        	vaDtlEBean.setExempdetail(exempdetail);
//				   				        	
//								        }
//								        /*
//				   					     * ----------------------- EXEMPTION CALCULATION:ENDS------------------------------------------
//				   					     */
//				   				        
//				   				   
//				   				     /*
//				   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//				   					  */
//				   				     Double levyamt=0.00;
//				   				     totallevyamt=0.00;
//				   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//				   				 
//				   				if(levyResultlst==null || levyResultlst.size()==0)
//				   				  {
//				   					vaDtlEBean.setLevy_amt("0.00");
//				   					
//				   				  }
//				   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//							        {
//								   			    Object[] obr= (Object[])levyResultlst.get(r);
//								   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//														{
//								   				     	   levycd="";
//														}
//											    	   else
//											    		   levycd=obr[0].toString();
//								   				     	
//								   				     if(obr[1]==null)
//														{
//								   				    	   levyslno=0;
//														}
//											    	   else
//											    		   levyslno=Integer.parseInt(obr[1].toString());
//					
//								   				   
//								   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//													{
//							   				    	   uomcd="";
//													}
//										    	   else 
//										    		   uomcd=obr[2].toString();
//								   				   
//								   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//													{
//							   				    	   unitperqty=0.00;
//													}
//										    	   else 
//										    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
//								   				 
//								   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//													{
//							   				    	   appliratecd="";
//													}
//										    	   else 
//										    		   appliratecd=obr[4].toString();
//								   				 
//								   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//												{
//						   				    	   levydetail="";
//												}
//									    	   else 
//									    		   levydetail=obr[5].toString();
//								   				
//								   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//												{
//						   				    	   uompkey="";
//												}
//									    	   else 
//									    		   uompkey=obr[6].toString();
//								   				
//								   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//												{
//						   				    	   loccatfrom="";
//												}
//									    	   else 
//									    		   loccatfrom=obr[7].toString();
//								   				
//								   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//												{
//								   					loccdto="";
//												}
//									    	   else 
//									    		   loccdto=obr[8].toString();
//								   				
//								   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//												{
//						   				    	   nonperiodholiflag="";
//												}
//									    	   else 
//									    		   nonperiodholiflag=obr[9].toString();
//					    		   
//					    		   
//								   				if(uompkey.equals("vs.uom.percent"))
//								   				{
//								   					
//								   					if(appliratecd.equals(""))
//								   					{
//								   					  levyamt = basicAmt* (unitperqty/100);
//								   					 VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//								   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//								   					   vaLevyDtlEBean.setLevy_cd(levycd);//
//								   					   vaLevyDtlEBean.setRate_cd(ratecode);
//								   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//								   					   vaLevyDtlEBean.setAsst_sl_no("");
//													   vaLevyDtlEBean.setBill_asst_no("");
//													   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//													   vaLevyDtlEBean.setServ_req_id(servreqid);
//													   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//													
//													
//													list2.add(vaLevyDtlEBean);
//								   					}							   					
//								   					
//								   				
//								   				}
//								   				
//								   			    totallevyamt += levyamt;
//								   			   
//			   				        	         
//							        
//							                
//					                 }
//								     
//				   				     vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//
//				   				     /*
//				   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//				   					  */   
//								     vaDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//								     vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//									
//						}
//					 else if(pkey.equals("vs.serviceType.berthHire"))//serviceType // ST/5 //4
//						{
//								
//						 // for Basic Calculation for berthHire--------------------------------------------------------------------									
//							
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
//
//					     for(int r=0;resultlst!=null && r<size3;r++)
//					     {
//					    	 Object[] obr= (Object[])resultlst.get(r);
//					    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//								{
//					    		 perQyt=0.00;
//								}
//					    	 else
//					    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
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
//					    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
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
//	   					      basicAmt=0.00;
//	   					   
//	   					 
//	   					    
//	   					    Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"' AND PKEY LIKE 'vs%'");
//							ArrayList<Object> uompercentResultlist1= (ArrayList<Object>) uompercentQuery.getResultList();
//							String uomPkey ="";
//							System.out.println("grt_mt-------"+grt_mt+"-------");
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
//								 
//								BigDecimal hour  = totalServicePeriodInHr(servreqid);
//								
//								String hr = String.valueOf(hour);//Double.toString(hour);
//								roundedhour = Integer.parseInt(hr);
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
//								else   {
//								           roundedhour =Integer.parseInt(hr);
//							            }
//						   			basicAmt= roundedhour * grt_mt * perQyt;
//							}
//							else if(uomPkey.equals("vs.uom.grt"))
//							{
//	   					     basicAmt= grt_mt* perQyt;
//							}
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
//                                                                                             " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//				   							      
//				   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//				   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//				   							    {
//				   							    	exchangeusdrate_in_inr=0.00;
//				   							    }
//				   							    else{
//						   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//						   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//								   						if(minusdcharge >basicAmt)
//														   {
//															   basicAmt=minusdcharge;
//														   } 
//				   							    }
//				   							  }
//				   							  else
//				   							  {
//				   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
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
//	   					vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//	   					
//	   				   /*
//   					     * ----------------------- EXEMPTION CALCULATION:STARTS------------------------------------------
//   					     */
//   					    ArrayList<Object> Exempresultlst= (ArrayList<Object>)ForExemptionQueryResultset(ob[3]);
//   					 if(Exempresultlst==null ||Exempresultlst.size()==0)
//				        {
//				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//				        	vaDtlEBean.setExempcode(exempcode);
//				        	vaDtlEBean.setExempdetail(exempdetail);
//				        }
//   				        for(int r=0;Exempresultlst!=null && r<Exempresultlst.size();r++)
//				        {
//   				        	Object[] obr= (Object[])Exempresultlst.get(r);
//   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//							{
//   				        		exempcode="";
//							}
//				    	   else
//				    		exempcode=obr[0].toString();
//   				        	
//   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//							{
//   				        		exempdetail="";
//							}
//				    	   else
//   				        	exempdetail=obr[1].toString();
//   				        	   				        	
//   				        	if(obr[2]==null || obr[2].toString().trim().equals(""))
//							{
//   				        		exemperqty=0.00;
//							}
//				    	   else
//   				        	exemperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//   				        	if(obr[3]==null || obr[3].toString().trim().equals(""))
//							{
//   				        		exempuomkey="";
//							}
//				    	   else
//				    		   exempuomkey=obr[3].toString();
//   				        	
//   				        	
//   				        	if(exempuomkey.equals("vs.uom.percent")){
//   				        		Exemption_amt= basicAmt * (exemperqty/100);
//   				        	    }
//   				        	
//   				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//   				        	vaDtlEBean.setExempcode(exempcode);
//   				        	vaDtlEBean.setExempdetail(exempdetail);
//   				        	
//   				        
//				        }
//				        /*
//   					     * ----------------------- EXEMPTION CALCULATION:ENDS------------------------------------------
//   					     */
//	   					
//   				         /*
//	   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//	   					  */
//	   				     Double levyamt=0.00;
//	   				     totallevyamt=0.00;
//	   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//	   				  
//	   				if(levyResultlst==null || levyResultlst.size()==0)
//	   				  {
//	   					vaDtlEBean.setLevy_amt("0.00");
//	   					
//	   				  }
//	   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//				        {
//					   			    Object[] obr= (Object[])levyResultlst.get(r);
//					   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//											{
//					   				     	   levycd="";
//											}
//								    	   else
//								    		   levycd=obr[0].toString();
//					   				     	
//					   				     if(obr[1]==null)
//											{
//					   				    	   levyslno=0;
//											}
//								    	   else
//								    		   levyslno=Integer.parseInt(obr[1].toString());
//		
//		
//					   				   
//					   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//										{
//				   				    	   uomcd="";
//										}
//							    	   else 
//							    		   uomcd=obr[2].toString();
//					   				   
//					   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//										{
//				   				    	   unitperqty=0.00;
//										}
//							    	   else 
//							    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
//					   				 
//					   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//										{
//				   				    	   appliratecd="";
//										}
//							    	   else 
//							    		   appliratecd=obr[4].toString();
//					   				 
//					   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//									{
//			   				    	   levydetail="";
//									}
//						    	   else 
//						    		   levydetail=obr[5].toString();
//					   				
//					   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//									{
//			   				    	   uompkey="";
//									}
//						    	   else 
//						    		   uompkey=obr[6].toString();
//					   				
//					   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//									{
//			   				    	   loccatfrom="";
//									}
//						    	   else 
//						    		   loccatfrom=obr[7].toString();
//					   				
//					   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//									{
//					   					loccdto="";
//									}
//						    	   else 
//						    		   loccdto=obr[8].toString();
//					   				
//					   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//									{
//			   				    	   nonperiodholiflag="";
//									}
//						    	   else 
//						    		   nonperiodholiflag=obr[9].toString();
//		    		   
//		    		   if(levyslno>1)
//		    		       {
//								   				if(uompkey.equals("vs.uom.percent"))
//								   				{
//								   					
//								   					if(appliratecd.equals(""))
//								   					{
//								   					  levyamt = basicAmt* (unitperqty/100);
//								   					   VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//								   					   vaLevyDtlEBean.setLevy_amt(Double.toString(Double.parseDouble(decim.format(levyamt))));
//								   					   vaLevyDtlEBean.setLevy_cd(levycd);
//								   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//								   					   vaLevyDtlEBean.setRate_cd(ratecode);
//								   					   vaLevyDtlEBean.setAsst_sl_no("");
//													   vaLevyDtlEBean.setBill_asst_no("");
//													   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//													   vaLevyDtlEBean.setServ_req_id(servreqid);
//													   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//													
//													
//													list2.add(vaLevyDtlEBean);
//								   					}							   					
//								   					
//								   				
//								   				}
//								   				
//								   			    totallevyamt += levyamt;
//								   			   
//			  				        	         
//							        
//							                
//					                 }
//								     
//				   				        vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//				           }
//	   				     /*
//	   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//	   					  */   
//					     vaDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//					     vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//	   					
//	   					
//	   					
//	   					
//						}
//						else if(pkey.equals("vs.serviceType.pilotage"))//serviceType // ST/4 //5
//						{
//							
//										/*
//										 * ************** Implementation/populate of levy Grid DOD:Starts*******************************
//										 */
//										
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
//										    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//										    	 
//										    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//													{
//										    		 inr_rate=0.00;
//													}
//										    	 else
//										    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//										    	 
//										    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//													{
//										    		 usd_rate=0.00;
//													}
//										    	 else
//										    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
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
//										    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//										    	  
//										    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//										    	  {
//										    		  minusdcharge=0.00;
//										    	  }
//										    	  else
//										    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//										    	 
//										    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//										    	  {
//										    	     rate_inr_out = 0.00;
//										    	  }
//										    	  else
//										    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//										    	  
//										    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//										    	  {
//										    	     rate_usd_out = 0.00;
//										    	  }
//										    	  else
//										    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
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
//										    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//										    	  
//										    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//										    	  {
//										    		  rate_usd_out_min = 0.00;
//										    	  }
//										    	  else
//										    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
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
//											   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//											   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//													   						if(minusdcharge >basicAmt)
//																			   {
//																				   basicAmt=minusdcharge;
//																			   } 
//									   							    }
//									   							  }
//									   							  else
//									   							  {
//									   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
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
//						   					vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//						   					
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
//					   				  {
//					   					vaDtlEBean.setLevy_amt("0.00");
//					   					
//					   				  }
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
//											    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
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
//										    		   levyrate_inr=Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//									   				
//									   				if(obr[11]==null || obr[11].toString().trim().equals(""))
//													{
//									   					levyrate_usd=0.00;
//													}
//										    	   else 
//										    		   levyrate_usd=Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//									   				
//									   				
//									   				
//									   				if(levyrate_inr>0.00 || levyrate_usd>0.00)
//									   				{
//									   					if(statusForeignCostal.equals("F"))
//									   					{
//									   					 VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//									   						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//									   						levyamt =levyrate_usd * exchangeusdrate_in_inr;
//									   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//									   					   vaLevyDtlEBean.setLevy_cd(levycd);
//									   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//									   					   vaLevyDtlEBean.setRate_cd(ratecode);
//									   					   vaLevyDtlEBean.setAsst_sl_no("");
//														   vaLevyDtlEBean.setBill_asst_no("");
//														   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//														   vaLevyDtlEBean.setServ_req_id(servreqid);
//														   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//														   list2.add(vaLevyDtlEBean);
//									   					}
//									   					else if(statusForeignCostal.equals("C"))
//									   					{
//									   						VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//									   						levyamt=levyrate_inr;
//									   					    vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//									   					   vaLevyDtlEBean.setLevy_cd(levycd);
//									   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//									   					   vaLevyDtlEBean.setRate_cd(ratecode);
//									   					   vaLevyDtlEBean.setAsst_sl_no("");
//														   vaLevyDtlEBean.setBill_asst_no("");
//														   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//														   vaLevyDtlEBean.setServ_req_id(servreqid);
//														   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//														   list2.add(vaLevyDtlEBean);
//									   					}
//									   				}
//						    		   
//									   				else if(uompkey.equals("vs.uom.percent"))
//									   				{
//									   					
//									   					if(appliratecd.equals(""))
//									   					{
//									   					  VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//									   						levyamt = basicAmt* (unitperqty/100);
//									   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//									   					   vaLevyDtlEBean.setLevy_cd(levycd);
//									   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//									   					   vaLevyDtlEBean.setRate_cd(ratecode);
//									   					   vaLevyDtlEBean.setAsst_sl_no("");
//														   vaLevyDtlEBean.setBill_asst_no("");
//														   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//														   vaLevyDtlEBean.setServ_req_id(servreqid);
//														   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//														   list2.add(vaLevyDtlEBean);
//														
//														
//														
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
//					   				     vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//					   				     vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//					   				     /*
//					   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//					   					  */   
//									     vaDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//									     vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//										
//										
//							
//							
//						}
//						else if(pkey.equals("vs.serviceType.shifting"))//ServiceType //ST/7 // 6
//						{
//							
//							  // for Basic Calculation for Shifting--------------------------------------------------------------------									
//							
//							
//						     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//						     int size3=resultlst.size();
//						     if(resultlst==null || size3==0)
//						     {
//						    	 perQyt=0.00;
//						    	 inr_rate=0.00;
//						    	 usd_rate=0.00;
//						    	 rateuom="";
//						    	 flagusdToinr=""; 
//						    	 mininrcharge=0.00;
//						    	 minusdcharge=0.00;
//						    	 rate_inr_out = 0.00;
//						    	 rate_usd_out = 0.00;
//						    	 out_convt_usd_to_inr_flag ="";
//						    	 rate_inr_out_min = 0.00;
//						    	 rate_usd_out_min = 0.00;
//						    	 
//						     }
//
//						     for(int r=0;resultlst!=null && r<size3;r++)
//						     {
//						    	 Object[] obr= (Object[])resultlst.get(r);
//						    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//									{
//						    		 perQyt=0.00;
//									}
//						    	 else
//						    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//						    	 
//						    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//									{
//						    		 inr_rate=0.00;
//									}
//						    	 else
//						    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//						    	 
//						    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//									{
//						    		 usd_rate=0.00;
//									}
//						    	 else
//						    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//						    	 
//						    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//									{
//						    		 rateuom="";
//									}
//						    	 else
//						    	  rateuom =obr[3].toString();
//						    	 
//						    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//							    		 
//						    		  flagusdToinr="N";
//						    	  }
//						    	  else if(obr[4].toString().trim().equals("Y"))
//						    	    flagusdToinr="Y";
//						    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//						    	  {
//						    		  mininrcharge=0.00;
//						    	  }
//						    	  else
//						    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//						    	  
//						    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//						    	  {
//						    		  minusdcharge=0.00;
//						    	  }
//						    	  else
//						    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//						    	 
//						    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//						    	  {
//						    	     rate_inr_out = 0.00;
//						    	  }
//						    	  else
//						    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//						    	  
//						    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//						    	  {
//						    	     rate_usd_out = 0.00;
//						    	  }
//						    	  else
//						    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
//						    	  
//						    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//						    	  {
//						    	     out_convt_usd_to_inr_flag ="N";
//						    	  }
//						    	  else
//						    		  out_convt_usd_to_inr_flag=obr[9].toString();
//						    	  
//						    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//						    	  {
//						    		  rate_inr_out_min = 0.00;
//						    	  }
//						    	  else
//						    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//						    	  
//						    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//						    	  {
//						    		  rate_usd_out_min = 0.00;
//						    	  }
//						    	  else
//						    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//						    }
//								     
//						     
//						              basicAmt=0.00;
//						              if(statusForeignCostal.equals("F"))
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
//									   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//									   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//											   						if(minusdcharge >basicAmt)
//																	   {
//																		   basicAmt=minusdcharge;
//																	   } 
//							   							    }
//							   							  }
//							   							  else
//							   							  {
//							   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
//							   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//									   						if(minusdcharge >basicAmt)
//															   {
//																   basicAmt=minusdcharge;
//															   }   								
//							   							  }
//							   						   
//					   						  }	
//										 }else if(statusForeignCostal.equals("C"))
//								 {
//									 basicAmt= basicAmt* inr_rate;
//									 if(mininrcharge >basicAmt)
//									   {
//										   basicAmt=mininrcharge;
//									   }
//									 
//								 }
//								 else
//								 {
//									 basicAmt=0.00;
//								 }
//								   
//								     vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//								  
//			
//							
//								     /*
//				   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//				   					  */
//				   				     Double levyamt=0.00;
//				   				     totallevyamt=0.00;
//				   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//				   				  
//				   				if(levyResultlst==null || levyResultlst.size()==0)
//				   				  {
//				   					vaDtlEBean.setLevy_amt("0.00");
//				   					
//				   				  }
//				   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//							        {
//								   			    Object[] obr= (Object[])levyResultlst.get(r);
//								   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//														{
//								   				     	   levycd="";
//														}
//											    	   else
//											    		   levycd=obr[0].toString();
//								   				     	
//								   				     if(obr[1]==null)
//														{
//								   				    	   levyslno=0;
//														}
//											    	   else
//											    		   levyslno=Integer.parseInt(obr[1].toString());
//					
//								   				   
//								   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//													{
//							   				    	   uomcd="";
//													}
//										    	   else 
//										    		   uomcd=obr[2].toString();
//								   				   
//								   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//													{
//							   				    	   unitperqty=0.00;
//													}
//										    	   else 
//										    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
//								   				 
//								   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//													{
//							   				    	   appliratecd="";
//													}
//										    	   else 
//										    		   appliratecd=obr[4].toString();
//								   				 
//								   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//												{
//						   				    	   levydetail="";
//												}
//									    	   else 
//									    		   levydetail=obr[5].toString();
//								   				
//								   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//												{
//						   				    	   uompkey="";
//												}
//									    	   else 
//									    		   uompkey=obr[6].toString();
//								   				
//								   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//												{
//						   				    	   loccatfrom="";
//												}
//									    	   else 
//									    		   loccatfrom=obr[7].toString();
//								   				
//								   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//												{
//								   					loccdto="";
//												}
//									    	   else 
//									    		   loccdto=obr[8].toString();
//								   				
//								   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//												{
//						   				    	   nonperiodholiflag="";
//												}
//									    	   else 
//									    		   nonperiodholiflag=obr[9].toString();
//								   				
//								   				if(obr[13]==null || obr[13].toString().trim().equals(""))
//												{
//						   				    	   dustcargoflag="";
//												}
//									    	   else 
//									    		   dustcargoflag=obr[13].toString();
//								   				
//								   				if(obr[14]==null || obr[14].toString().trim().equals(""))
//												{
//						   				    	   cargohandlecharge=0.00;
//												}
//									    	   else 
//									    		   cargohandlecharge=Double.parseDouble(decim.format(Double.parseDouble(obr[14].toString())));
//					    		   
//					    		              
//								   		
//					    		               //---------- Common levy calculation for all (shifting service)
//								   				if(uompkey.equals("vs.uom.percent"))
//								   				{
//								   					if(appliratecd.equals(""))
//								   					{
//								   						
//								   					  levyamt = basicAmt* (unitperqty/100);
//								   					   
//								   					}	
//								   					else if(appliratecd.length()>0)
//								   					{
//								   						Query applicableRateQuery = em.createNativeQuery("select (a.UNIT_APPLICABLE_PER * "+grt_mt+") "+
//					                                            " from VS_M_NORMAL_RATE a where a.RATE_CD ='"+appliratecd+"' ");
//														applicableRateQuery.setParameter(1, ob[3].toString());
//														ArrayList<Object> applicableRateResultlist1= (ArrayList<Object>) applicableRateQuery.getResultList();
//														if(applicableRateResultlist1==null ||applicableRateResultlist1.size()==0 || applicableRateResultlist1.get(0)==null ||applicableRateResultlist1.get(0).equals(""))
//														{
//														applicableRateShift = 0.00;
//														}
//														else
//														{
//														applicableRateShift= Double.parseDouble(decim.format(Double.parseDouble(applicableRateResultlist1.get(0).toString())));
//														}
//														levyamt=applicableRateShift * (unitperqtyLevy/100);
//														//vaLevyDtlEBean.setLevy_amt(Double.toString(levyamt));
//								   						
//								   					}
//								   				 if(loccdto.length()!=0)
//						    		               {
//						    		            	   Query locCdToQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+loccdto+"' AND PKEY LIKE 'vs%'");
//						    		            	   ArrayList<Object> lockeyresult =(ArrayList<Object>)locCdToQuery.getResultList();
//						    		            	   
//						    		            	   if(lockeyresult!=null)
//						    		            	   {
//						    		            		   if(lockeyresult.get(0).toString().equals("vs.locMaster.berth8"))
//						    		            		   {
//						    		            			   if(dustcargoflag.equals("Y"))
//						    		            			   {
//						    		            				   levyamt += cargohandlecharge * 1;// hard code// 1= Cargo tonnnage  in respective dusty cargo    
//						    		            				   /*  to do*/
//						    		            			   }
//						    		            		   }
//						    		            	   }
//						    		               }
//								   				VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();				   					
//								   				   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//							   					   vaLevyDtlEBean.setLevy_cd(levycd);
//							   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//							   					   vaLevyDtlEBean.setRate_cd(ratecode);
//							   					   vaLevyDtlEBean.setAsst_sl_no("");
//												   vaLevyDtlEBean.setBill_asst_no("");
//												   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//												   vaLevyDtlEBean.setServ_req_id(servreqid);
//												   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//											
//												   list2.add(vaLevyDtlEBean);
//								   				}
//								   				
//								   			    totallevyamt += levyamt;
//								
//					                 }
//								     
//				   				     vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//				   				     vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//				   				     /*
//				   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//				   					  */   
//								     vaDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//								     vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//		     
//								     
//						}
//						else if(pkey.equals("vs.serviceType.tugHire")) //ServiceType //ST/8 // 7
//						{
//							// Calculation of Basic Amount for tughire----------
//							
//							 ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//						     int size3=resultlst.size();
//						     if(resultlst==null || size3==0)
//						     {
//						    	 perQyt=0.00;
//						    	 inr_rate=0.00;
//						    	 usd_rate=0.00;
//						    	 rateuom="";
//						    	 flagusdToinr=""; 
//						    	 mininrcharge=0.00;
//						    	 minusdcharge=0.00;
//						    	 rate_inr_out = 0.00;
//						    	 rate_usd_out = 0.00;
//						    	 out_convt_usd_to_inr_flag ="";
//						    	 rate_inr_out_min = 0.00;
//						    	 rate_usd_out_min = 0.00;
//						    	 
//						     }
//
//						     for(int r=0;resultlst!=null && r<size3;r++)
//						     {
//						    	 Object[] obr= (Object[])resultlst.get(r);
//						    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//									{
//						    		 perQyt=0.00;
//									}
//						    	 else
//						    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//						    	 
//						    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//									{
//						    		 inr_rate=0.00;
//									}
//						    	 else
//						    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//						    	 
//						    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//									{
//						    		 usd_rate=0.00;
//									}
//						    	 else
//						    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//						    	 
//						    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//									{
//						    		 rateuom="";
//									}
//						    	 else
//						    	  rateuom =obr[3].toString();
//						    	 
//						    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//							    		 
//						    		  flagusdToinr="N";
//						    	  }
//						    	  else if(obr[4].toString().trim().equals("Y"))
//						    	    flagusdToinr="Y";
//						    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//						    	  {
//						    		  mininrcharge=0.00;
//						    	  }
//						    	  else
//						    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//						    	  
//						    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//						    	  {
//						    		  minusdcharge=0.00;
//						    	  }
//						    	  else
//						    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//						    	 
//						    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//						    	  {
//						    	     rate_inr_out = 0.00;
//						    	  }
//						    	  else
//						    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//						    	  
//						    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//						    	  {
//						    	     rate_usd_out = 0.00;
//						    	  }
//						    	  else
//						    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
//						    	  
//						    	  if(obr[9]==null || obr[9].toString().trim().equals("")|| obr[9].toString().trim().equals("N"))
//						    	  {
//						    	     out_convt_usd_to_inr_flag ="N";
//						    	  }
//						    	  else
//						    		  out_convt_usd_to_inr_flag=obr[9].toString();
//						    	  
//						    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//						    	  {
//						    		  rate_inr_out_min = 0.00;
//						    	  }
//						    	  else
//						    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//						    	  
//						    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//						    	  {
//						    		  rate_usd_out_min = 0.00;
//						    	  }
//						    	  else
//						    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//						     }
//		   					     basicAmt=0.00;
//		   					     
//		   					     
//		   					    Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"' AND PKEY LIKE 'vs%'");
//								ArrayList<Object> uompercentResultlist1= (ArrayList<Object>) uompercentQuery.getResultList();
//								String uomPkey ="";
//								if(uompercentResultlist1==null ||uompercentResultlist1.size()==0 || 
//								   uompercentResultlist1.get(0)==null ||uompercentResultlist1.get(0).equals(""))
//								{
//								  uomPkey ="";
//								}	     
//								else
//								{
//									uomPkey= uompercentResultlist1.get(0).toString();
//								}
//								
//								
//								if(uomPkey.equals("vs.uom.hour"))
//								{
//									int roundedhour=0;
//									BigDecimal hour  = totalServicePeriodInHr(servreqid);
//									String hr = String.valueOf(hour);//Double.toString(hour);
//									
//									int indexOfDecimalPt = hr.indexOf('.');
//									if(indexOfDecimalPt > 0)
//											{
//										      String lefthr= hr.substring(0,indexOfDecimalPt-1);
//										      String fractionhr=hr.substring(indexOfDecimalPt+1);
//										      int lhr=Integer.parseInt(lefthr);
//										      int rhr=Integer.parseInt(fractionhr);
//										      if(rhr>0)								      
//										       roundedhour =lhr+1;
//										      
//											}
//									else   {
//								             roundedhour =Integer.parseInt(hr);
//							                }
//							   			basicAmt= roundedhour * perQyt;
//								}
////								else if(uomPkey.equals("vs.uom.grt"))
////								{
////		   					     basicAmt= grt_mt* perQyt;
////								}
//								
//								
//		   					     
//								if(statusForeignCostal.equals("F"))
//								 {
//		   						  
//			   						  if(flagusdToinr.equals("Y"))
//			   						  {
//			   							 basicAmt= basicAmt* usd_rate;
//					   						if(minusdcharge >basicAmt)
//											   {
//												   basicAmt=minusdcharge;
//											   }
//			   						  }
//			   						  else if(flagusdToinr.equals("N"))
//			   						  {
//					   					//---- Conversation of exchange rate:Starts------------
//			   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//			   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//			   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//			   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//			   							  {
//			   								  exchangedt ="";
//			   							  }
//			   							  else
//			   							  {
//			   								  exchangedt=result.get(0).toString();
//			   									   							
//			   							  }
//			   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																						 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																						  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																						  "and DEL_FLAG='N'");
//			   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//			   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//					   							  {
//					   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//	                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//					   							      
//					   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//					   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//					   							    {
//					   							    	exchangeusdrate_in_inr=0.00;
//					   							    }
//					   							    else{
//							   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//							   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//									   						if(minusdcharge >basicAmt)
//															   {
//																   basicAmt=minusdcharge;
//															   } 
//					   							    }
//					   							  }
//					   							  else
//					   							  {
//					   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
//					   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   }   								
//					   							  }
//					   						   
//			   						  }	
//								 }else if(statusForeignCostal.equals("C"))
//								 {
//									 basicAmt= basicAmt* inr_rate;
//									 if(mininrcharge >basicAmt)
//									   {
//										   basicAmt=mininrcharge;
//									   }
//								 }
//								 else
//								 {
//									 basicAmt=0.00;
//								 }
//		   					     
//		   					vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//		   					vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//		   					
//		   					
//		   					/*
//		   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//		   					  */
//		   				     Double levyamt=0.00;
//		   				     totallevyamt=0.00;
//		   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//		   				 
//		   				if(levyResultlst==null || levyResultlst.size()==0)
//		   				  {
//		   					vaDtlEBean.setLevy_amt("0.0");
//		   					
//		   				  }
//		   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//					        {
//						   			    
//							   					  Object[] obr= (Object[])levyResultlst.get(r);
//											   		if(obr[0]==null || obr[0].toString().trim().equals(""))
//														{
//											   				  levycd="";
//														}
//												    else
//														levycd=obr[0].toString();
//											   				     	
//											   				     if(obr[1]==null)
//																	{
//											   				    	   levyslno=0;
//																	}
//														    	   else
//														    		   levyslno=Integer.parseInt(obr[1].toString());
//								
//								
//											   				   
//											   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//																{
//										   				    	   uomcd="";
//																}
//													    	   else 
//													    		   uomcd=obr[2].toString();
//											   				   
//											   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//																{
//										   				    	   unitperqty=0.00;
//																}
//													    	   else 
//													    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
//											   				 
//											   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//																{
//										   				    	   appliratecd="";
//																}
//													    	   else 
//													    		   appliratecd=obr[4].toString();
//											   				 
//											   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//															{
//									   				    	   levydetail="";
//															}
//												    	   else 
//												    		   levydetail=obr[5].toString();
//											   				
//											   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//															{
//									   				    	   uompkey="";
//															}
//												    	   else 
//												    		   uompkey=obr[6].toString();
//											   				
//											   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//															{
//									   				    	   loccatfrom="";
//															}
//												    	   else 
//												    		   loccatfrom=obr[7].toString();
//											   				
//											   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//															{
//									   				    	   loccdto="";
//															}
//												    	   else 
//												    		   loccdto=obr[8].toString();
//											   				
//											   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//															{
//									   				    	   nonperiodholiflag="";
//															}
//												    	   else 
//												    		   nonperiodholiflag=obr[9].toString();
//											   				
//											   				if(obr[10]==null || obr[10].toString().trim().equals(""))
//															{
//									   				    	   levyrate_inr=0.00;
//															}
//												    	   else 
//												    		   levyrate_inr=Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//											   				
//											   				if(obr[11]==null || obr[11].toString().trim().equals(""))
//															{
//											   					levyrate_usd=0.00;
//															}
//												    	   else 
//												    		   levyrate_usd=Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//											   				
//											   				if(obr[12]==null || obr[12].toString().trim().equals(""))
//															{
//									   				    	   partteherofflag="";
//															}
//												    	   else 
//												    		   partteherofflag=obr[12].toString();
//											   				
//											   
//											   				
//											   			 levyamt=0.00;   				
//											   				
//											  if(uompkey.equals("vs.uom.hour") )	
//											  {
//												  int roundedhour=0; 
//												  int levyhour=0;
//													BigDecimal hour  = totalServicePeriodInHr(servreqid);
//													String hr = String.valueOf(hour);//Double.toString(hour);
//												
//												int indexOfDecimalPt = hr.indexOf('.');
//												if(indexOfDecimalPt > 0)
//														{
//													      String lefthr= hr.substring(0,indexOfDecimalPt-1);
//													      String fractionhr=hr.substring(indexOfDecimalPt+1);
//													      int lhr=Integer.parseInt(lefthr);
//													      int rhr=Integer.parseInt(fractionhr);
//													      if(rhr>0)								      
//													       roundedhour =lhr+1;
//													      
//														}
//												else   {
//												           roundedhour =Integer.parseInt(hr);
//											           }
//												 
//												if(partteherofflag.equals("Y"))
//												{
//													levyhour=roundedhour;
//												}
//												else
//												{
//													levyhour = Integer.parseInt(String.valueOf(hour));
//												}
//												 if(statusForeignCostal.equals("F"))
//												 {
//													 exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//													 levyamt=	unitperqty*	levyrate_usd* Double.parseDouble(decim.format(exchangeusdrate_in_inr)) *levyhour;	
//													 
//												 }				
//												 else if(statusForeignCostal.equals("C"))
//												 {
//													 levyamt=	unitperqty*	levyrate_inr *levyhour;	
//												 }
//												 
//												 totallevyamt +=levyamt;
//												  VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//												   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//							   					   vaLevyDtlEBean.setLevy_cd(levycd);
//							   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//							   					   vaLevyDtlEBean.setRate_cd(ratecode);
//							   					   vaLevyDtlEBean.setAsst_sl_no("");
//												   vaLevyDtlEBean.setBill_asst_no("");
//												   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//												   vaLevyDtlEBean.setServ_req_id(servreqid);
//												   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//							                       list2.add(vaLevyDtlEBean);
//							   					  
//											  }
//								    		   
//											  if(levyslno==2 && loccatfrom.length()>0 && servplanloc_cat_cd1!=loccatfrom )	
//											  {
//												 // to do
//												 
//												//  totallevyamt +=levyamt;
//											  }
//											   else
//								    		       {
//														   				if(uompkey.equals("vs.uom.percent"))
//														   				{
//														   					
//														   					if(appliratecd.equals(""))
//														   					{
//														   					  levyamt = basicAmt* (unitperqty/100);
//														   					 VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//														   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//														   					   vaLevyDtlEBean.setLevy_cd(levycd);
//														   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//														   					   vaLevyDtlEBean.setRate_cd(ratecode);
//														   					   vaLevyDtlEBean.setAsst_sl_no("");
//																			   vaLevyDtlEBean.setBill_asst_no("");
//																			   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//																			   vaLevyDtlEBean.setServ_req_id(servreqid);
//																			   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//														                       list2.add(vaLevyDtlEBean);			
//																        	}							   					
//														 	
//														   				}
//																    totallevyamt += levyamt;
//														 
//											                 }
//														     
//										   				        vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//										   				        
//										   				     
//					        }   //end of levy for       
//					           
//		   				     /*
//		   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//		   					  */   
//						     vaDtlEBean.setBill_due_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//						     vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)+totallevyamt));
//		   					
//		   					
//						}	
//					  
//					  /*
//					   * ************** Implementation/populate of levy Grid DOD:Ends*******************************
//					   */
//			}	// port convenience flag check :ends
//			else
//			{
//				vaDtlEBean.setBasic_amt("0.00");
//				vaDtlEBean.setLevy_amt("0.00");
//				vaDtlEBean.setExmp_amt("0.00");
//				vaDtlEBean.setCancel_amt("0.00");
//				vaDtlEBean.setBill_amt("0.00");
//				vaDtlEBean.setBill_paid_amt("0.00");
//				vaDtlEBean.setBill_due_amt("0.00");
//			}
//			vaDtlEBean.setServicekey(pkey.toString());
//			list.add(vaDtlEBean);
//		}
//		
//		/*
//		 Double price = 32.0;
//         DecimalFormat decim = new DecimalFormat("#.##");
//         Double price2 = Double.parseDouble(decim.format(price));
//
//		 */
//		
//		Object oblist[] ={list,list2};
//		return oblist;
//	}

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
//	
//	SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss"); 
//	
//	   Query hourQuery = em.createNativeQuery("SELECT to_char(S.START_DATE,'dd-MM-yyyy hh:mm:ss'),to_char(S.END_DATE,'dd-MM-yyyy hh:mm:ss') "+
//                 " FROM VS_TD_SERVICE_PLAN S "+
//                 " WHERE S.SERV_REQ_ID=?1"+
//                 " and (S.SERV_REQ_ID, S.SERV_REQ_AMENDMENT_NO) in "+
//                 " (select c.SERV_REQ_ID, max(c.SERV_REQ_AMENDMENT_NO) from VS_TD_SERVICE_PLAN c where "+
//                 " c.SERV_REQ_ID = ?1 group by c.SERV_REQ_ID) "
//                 );	     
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
//		}
//		
//		long startdateMilliSec = startdate.getTime();
//		long enddateMilliSec = enddate.getTime();
//		
//		/*Double hours = Double.longBitsToDouble((enddateMilliSec - startdateMilliSec) / (60 * 60 * 1000));*/
//		long diff = ((enddateMilliSec/1000) - (startdateMilliSec/1000))/(60 * 60);
//		BigDecimal hours = BigDecimal.valueOf(diff);
//				
//		System.out.println("hours---"+diff+"---"+hours);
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
//					            " from  VS_M_NORMAL_RATE  a ,  VS_TD_SERVICE_PLAN b "+
//					            " where a.RATE_CD = b.RATE_CD "+
//					            " and b.SERV_REQ_ID = ?1"+ 
//					            " and (b.SERV_REQ_ID, b.SERV_REQ_AMENDMENT_NO) in "+ 
//					            " (select c.SERV_REQ_ID, max(c.SERV_REQ_AMENDMENT_NO) from VS_TD_SERVICE_PLAN c where "+ 
//					            " c.SERV_REQ_ID = ?1"+
//					            " group by c.SERV_REQ_ID) ");	
//	
//    q1.setParameter(1,serviceReqID);
//   ArrayList<Object> resultlst= (ArrayList<Object>) q1.getResultList();
//	
//	
//	return resultlst;
//}
//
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
//
//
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
	ArrayList<VesselAssessmentEBean> list = new ArrayList<VesselAssessmentEBean>();
	
	for(int i=0;i<cargoList.size();i++){
		
		VesselAssessmentEBean vaEBean = new VesselAssessmentEBean();
		vaEBean=(VesselAssessmentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])cargoList.get(i),new String[]{"svagent","imp_exp","cargodesc","ton"},VesselAssessmentEBean.class.getName());

	    list.add(vaEBean);
	}
	
	return list;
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
					Query query1=em.createNativeQuery(" select x.PKEY from TC_GN_M_SYSTEMPARAMS x where x.PVAL = '"+servicetypecd+"'");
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
public Object getRate(Object obj1,Object obj2,Object obj3,Object obj4) {
	// TODO Auto-generated method stub
	String rate="";
	try
	{
			
					
					String Ratecd = (String)obj1;
					String voyageStatus=(String)obj2;
					String servreqid=(String)obj3;
					String ammendmentno=(String)obj4;
					String harbourType= "I";
					
			        String sql="select distinct(HARBOUR_TYPE) from VS_TD_SERVICE_PLAN " +
					           " where SERV_REQ_ID = '"+servreqid+"' and SERV_REQ_AMENDMENT_NO='"+ammendmentno+"' ";
			        Query query = em.createNativeQuery(sql);
			        ArrayList<Object> resultSet =(ArrayList<Object>)query.getResultList();
			        if(resultSet==null || resultSet.get(0)==null )
			        {
			        	harbourType="I";
			        }
			        else
			        {
			        	harbourType=resultSet.get(0).toString();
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
            " FROM VesselInfoViewEBean v, AgentRegistrationEBean a " +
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
		//result[6]=result[6];//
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
		            " FROM VesselInfoViewEBean v, AgentRegistrationEBean a " +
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
	            " FROM VesselInfoViewEBean v, AgentRegistrationEBean a " +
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
* Method Name:			populateVesselReAssessmentDtl
* Date of Creation:		22-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To populate Detail data
*
********************************************************************/ 

//@SuppressWarnings({ "unchecked", "rawtypes", "unused" })
//@Override
//public Object populateVesselReAssessmentDtl(Object obj) {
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
//	Double cancelINR=0.00;
//	Double cancelUSD=0.00;
//    Double cancellationAmt=0.00;	
//	
//	String param=(String) obj;
//	String sql= " select a.SERV_REQ_ID, a.SERVICE_CD,C.SERVICE_DESC ,a.RATE_CD, d.RATE_DETAILS,a.PORT_CONV_FLAG,C.SERVICE_TYPE_CD,a.TOTAL_QTY," +
//			    " a.SERV_REQ_AMENDMENT_NO,a.BERTH_TYPE_FLAG,a.LOC_CAT_CD1,a.LOCATION_CD2,a.CANCEL_SERVICE_CD "+
//				"	from VS_TD_SERVICE_PLAN a, "+
//				"	VS_M_SERVICES C, vs_m_normal_rate d "+
//				"	where a.SERVICE_CD = c.SERVICE_CD "+
//				"	and a.RATE_CD = d.RATE_CD "+
//				"	and a.CALINV_VCN =?1 "+
//				"	and (a.SERV_REQ_ID, a.SERV_REQ_AMENDMENT_NO) in (select a.SERV_REQ_ID, max(a.SERV_REQ_AMENDMENT_NO) from "+
//                "   VS_TD_SERVICE_PLAN a group by a.SERV_REQ_ID) ";
//	
//	
//	Query query = em.createNativeQuery(sql);
//	query.setParameter(1, param);
//	ArrayList<Object> resultlist= (ArrayList<Object>) query.getResultList();
//	
//	ArrayList list=new ArrayList();
//	ArrayList list2=new ArrayList();
//	if(resultlist==null ||resultlist.size()==0)
//	{
//		System.out.println(sql+"......... :resultset has either returned null value or 'size == 0'...Developer Please check" );
//		
//		Object oblist[] ={null,null};
//		return oblist;
//	}
//	for(int i=0;resultlist!=null && i<resultlist.size();i++)
//	{
//		VesselAssessmentDetailEBean vaDtlEBean=new VesselAssessmentDetailEBean();
//		Object[] ob=(Object[]) resultlist.get(i);
//		
//		String servreqid=ob[0].toString();
//		vaDtlEBean.setServ_req_id(ob[0].toString());
//		vaDtlEBean.setService_cd(ob[1].toString());
//		vaDtlEBean.setService_desc(ob[2].toString());
//		if(ob[3]==null || ob[3].toString().trim().equals(""))
//		{
//			 ratecode="";
//			 vaDtlEBean.setRate_cd("");
//		}
//		else
//		{
//		  ratecode=ob[3].toString();  // 
//		  vaDtlEBean.setRate_cd(ob[3].toString());
//		}
//		vaDtlEBean.setRate_Details(ob[4].toString());
//		if(ob[5]==null || ob[5].toString().trim().equals(""))
//		{
//		  ob[5]="N";
//		  vaDtlEBean.setPort_conv_flag(ob[5].toString());
//		} 
//		else
//			vaDtlEBean.setPort_conv_flag(ob[5].toString());
//		String portConvflag=ob[5].toString();
//		String servicetype=ob[6].toString();
//		if(ob[7]==null || ob[7].toString().trim().equals("") )
//		{
//			totalqty=0.00;
//		}else
//		 totalqty=Double.parseDouble(decim.format(Double.parseDouble(ob[7].toString())));
//		 vaDtlEBean.setServ_req_amendment_no(ob[8].toString());
//		 if(ob[9]==null || ob[9].toString().trim().equals("") )
//			{
//			 berthtype="";
//			}
//		 else
//			 berthtype=ob[9].toString();
//		 
//		 if(ob[10]==null || ob[10].toString().trim().equals("") )
//			{
//			 servplanloc_cat_cd1="";
//			}
//		 else
//			 servplanloc_cat_cd1=ob[10].toString();
//		 
//		 if(ob[11]==null || ob[11].toString().trim().equals("") )
//			{
//			 servplanlocationcd2="";
//			}
//		 else
//			 servplanlocationcd2=ob[11].toString();
//		 
//		 if(ob[12]==null || ob[12].toString().trim().equals("") )
//			{
//			 cancelservicecd="";
//			}
//		 else
//			 cancelservicecd=ob[12].toString();
//		 
//		Double Exemption_amt=0.00;
//	//	vaDtlEBean.setExmp_amt(Double.toString(Exemption_amt));
//		
//		
//		if(portConvflag==null ||portConvflag.trim().equals("")||portConvflag.equals("N"))// port convenience flag check :starts
//		{
//						/*
//						 * ************** System @param fetching:Starts*******************************
//						 */
//						Query query1=em.createNativeQuery(" select x.PKEY from TC_GN_M_SYSTEMPARAMS x where x.PVAL = '"+servicetype+"' AND PKEY LIKE 'vs%'");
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
//									 " from VS_VSINFO_VW v "+
//									  " where v.CALINV_VCN=?1";
//						 
//						 Query query3 = em.createNativeQuery(sql3);
//						 query3.setParameter(1,param );
//						 ArrayList<Object> resultListview = (ArrayList<Object>) query3
//									.getResultList();
//						int size= resultListview.size();
//						if(resultListview==null || size==0 )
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
//							  grt_mt= Double.parseDouble(decim.format(Double.parseDouble(result[0].toString())));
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
//					ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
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
//				    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//				    	 
//				    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//							{
//				    		 inr_rate=0.00;
//							}
//				    	 else
//				    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//				    	 
//				    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//							{
//				    		 usd_rate=0.00;
//							}
//				    	 else
//				    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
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
//				    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//				    	  
//				    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//				    	  {
//				    		  minusdcharge=0.00;
//				    	  }
//				    	  else
//				    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//				    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//				    	  {
//				    	     rate_inr_out = 0.00;
//				    	  }
//				    	  else
//				    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//				    	  
//				    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//				    	  {
//				    	     rate_usd_out = 0.00;
//				    	  }
//				    	  else
//				    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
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
//				    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//				    	  
//				    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//				    	  {
//				    		  rate_usd_out_min = 0.00;
//				    	  }
//				    	  else
//				    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//				    	  
//				     }
//   					     basicAmt=0.00;
//   					     
//   					     
//   					    Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"' AND PKEY LIKE 'vs%' ");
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
//   					       basicAmt= totalqty * perQyt;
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
//                                                                                         " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//			   							      
//			   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//			   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//			   							    {
//			   							    	exchangeusdrate_in_inr=0.00;
//			   							    }
//			   							    else{
//					   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//					   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   } 
//			   							    }
//			   							  }
//			   							  else
//			   							  {
//			   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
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
//						
//				// resultset from assessment 		
//				ArrayList<Object> resultset = (ArrayList<Object>)ForReAssessmentQueryResultset(servreqid);
//				if(resultset==null || resultset.size()==0 || resultset.get(0)==null || resultset.get(0).toString().trim().equals(""))
//				{
//				  paidamt = "";
//				}
//				else
//				{
//					paidamt= resultset.get(0).toString();
//				}
//				
//				
//				///--------------------------------------------
//				
//				if(cancelservicecd.equals(""))// when No Service cancellation booked
//   				{
//   				  // No cancellation and No Bill due or paid or New same service entered	
//   					if(paidamt.equals(""))
//   					{
//   							vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//		   					vaDtlEBean.setLevy_amt("0.00");
//		   					vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//		   					vaDtlEBean.setCancel_amt("0.00");
//		   					vaDtlEBean.setBill_amt(decim.format(basicAmt));
//		   					vaDtlEBean.setBill_due_amt("0.00");
//		   					vaDtlEBean.setBill_paid_amt("0.00");
//   					}
//   					else
//   					{
//   						vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//	   					vaDtlEBean.setLevy_amt("0.00");
//	   					vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//	   					vaDtlEBean.setCancel_amt("0.00");
//	   					Double detailTotal =Double.parseDouble(decim.format(basicAmt));
//	   					vaDtlEBean.setBill_amt(decim.format(basicAmt));
//	   					vaDtlEBean.setBill_paid_amt(decim.format(Double.parseDouble(paidamt)));
//	   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(paidamt)));
//   					}
//   				}
//   				else if(cancelservicecd.length()>0)
//   				{
//   					
//   					Object[] obarray={"",""};
// 					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
// 					if(result==null || result.size()==0 )
// 					{
// 						obarray[0]="";
// 						obarray[1]="";
// 					}			
// 					else	
// 			         obarray = (Object[])result.get(0);
// 					
// 					if(obarray[0]==null ||obarray[0].toString().equals(""))
// 					{
// 						cancelINR=0.00;
// 					}
// 					else
// 					  cancelINR=Double.parseDouble(decim.format(obarray[0].toString()));
// 					
// 					if(obarray[1]==null ||obarray[1].toString().equals(""))
// 					{
// 						cancelUSD=0.00;
// 					}
// 					else
// 						cancelUSD=Double.parseDouble(decim.format(obarray[1].toString()));
//					
//					if(statusForeignCostal.equals("F"))
//					{
//						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//						cancellationAmt = cancelUSD* Double.parseDouble(decim.format(exchangeusdrate_in_inr));
//					}
//					else if(statusForeignCostal.equals("C"))
//					{
//						cancellationAmt=cancelINR;
//					}
//   							vaDtlEBean.setBasic_amt("0.00");
//		   					vaDtlEBean.setLevy_amt("0.00");
//		   					vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//		   					vaDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//		   					vaDtlEBean.setBill_amt(decim.format(cancellationAmt));
//		   					vaDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//		   					vaDtlEBean.setBill_paid_amt("0.00");
//   					
//   					
//   				}
//				
//				///----------------------------------------------
//	   				
//		  }
//				else	
//				  if(pkey.equals("vs.serviceType.anchorage"))//serviceType // ST/6 //2
//						{
//						  
//					  
//					   basicAmt=0.00;
//					     /*
//   					     * ----------------------- BASIC CALCULATION:STARTS------------------------------------------
//   					     */
//					   
//					     // for Basic Calculation for anchorage--------------------------------------------------------------------									
//						
//						
//					     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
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
//
//					     for(int r=0;resultlst!=null && r<size3;r++)
//					     {
//					    	 Object[] obr= (Object[])resultlst.get(r);
//					    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//								{
//					    		 perQyt=0.00;
//								}
//					    	 else
//					    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//					    	 
//					    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//								{
//					    		 inr_rate=0.00;
//								}
//					    	 else
//					    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//					    	 
//					    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//								{
//					    		 usd_rate=0.00;
//								}
//					    	 else
//					    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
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
//					    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//					    	  
//					    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//					    	  {
//					    		  minusdcharge=0.00;
//					    	  }
//					    	  else
//					    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//					    	  
//					    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//					    	  {
//					    	     rate_inr_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//					    	  
//					    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//					    	  {
//					    	     rate_usd_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
//					    	  
//					    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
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
//					    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//					    	  
//					    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//					    	  {
//					    		  rate_usd_out_min = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//					    }
//							     
//					   //----------------new addedd-------------------------------------------
//					     
//					     
//					     Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"' AND PKEY LIKE 'vs%'");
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
//								 
//								BigDecimal hour  = totalServicePeriodInHr(servreqid);
//								String hr = String.valueOf(hour);//Double.toString(hour);
//								
//								roundedhour = Integer.parseInt(hr);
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
//								else   {
//							           roundedhour =Integer.parseInt(hr);
//						               }
//						   			basicAmt= roundedhour * grt_mt * perQyt;
//							}
//					     
//					     
//					     
//					     
//					     
//					     //-----------------------------------------end----------------------
//					     
//					     
//					     
////					        basicAmt=0.00;
////					        basicAmt= grt_mt* perQyt;
//					     
//					     if(berthtype.equals("I"))   
//					     
//					     {
//							    
////							  if(statusForeignCostal.equals("F"))
////							 {
////								   basicAmt= basicAmt* usd_rate;
////								   if(minusdcharge >basicAmt)
////								   {
////									   basicAmt=minusdcharge;
////								   }
////								   									   
////							 }
//					    	 
//					    	 if(statusForeignCostal.equals("F"))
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
//                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//				   							      
//				   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//				   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//				   							    {
//				   							    	exchangeusdrate_in_inr=0.00;
//				   							    }
//				   							    else{
//						   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//						   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//								   						if(minusdcharge >basicAmt)
//														   {
//															   basicAmt=minusdcharge;
//														   } 
//				   							    }
//				   							  }
//				   							  else
//				   							  {
//				   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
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
//								 
//							 }
//							 else
//							 {
//								 basicAmt=0.00;
//							 }
//							   
//							     
//					   
//					     }
//					     else if(berthtype.equals("O"))
//					     {
////					    	 if(statusForeignCostal.equals("F"))
////							 {
////								   basicAmt= basicAmt* rate_usd_out;
////								   if(rate_usd_out_min >basicAmt)
////								   {
////									   basicAmt=rate_usd_out_min;
////								   }
////								   									   
////							 }
//					    	 
//					    	 if(statusForeignCostal.equals("F"))
//							 {
//	   						  
//		   						  if(out_convt_usd_to_inr_flag.equals("Y"))
//		   						  {
//		   							 basicAmt= basicAmt* rate_usd_out;
//				   						if(rate_usd_out_min >basicAmt)
//										   {
//											   basicAmt=rate_usd_out_min;
//										   }
//		   						  }
//		   						  else if(out_convt_usd_to_inr_flag.equals("N"))
//		   						  {
//				   					//---- Conversation of exchange rate:Starts------------
//		   							 Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//		   									 										"from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");
//		   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//		   							if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//		   							  {
//		   								  exchangedt ="";
//		   							  }
//		   							  else
//		   							  {
//		   								  exchangedt=result.get(0).toString();
//		   									   								
//		   							  }
//		   							Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																					 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																					  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																					  "and DEL_FLAG='N'");
//		   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//		   							  if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//				   							  {
//				   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//                                                                                               " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//				   							      
//				   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//				   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//				   							    {
//				   							    	exchangeusdrate_in_inr=0.00;
//				   							    }
//				   							    else{
//						   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//						   							    basicAmt= basicAmt* rate_usd_out *exchangeusdrate_in_inr;
//								   						if(rate_usd_out_min >basicAmt)
//														   {
//															   basicAmt=rate_usd_out_min;
//														   } 
//				   							    }
//				   							  }
//				   							  else
//				   							  {
//				   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
//				   							    basicAmt= basicAmt* rate_usd_out *exchangeusdrate_in_inr;
//						   						if(rate_usd_out_min >basicAmt)
//												   {
//													   basicAmt=rate_usd_out_min;
//												   }   								
//				   							  }
//				   						   
//		   						  }	
//							 }else if(statusForeignCostal.equals("C"))
//							 {
//								 basicAmt= basicAmt* rate_inr_out;
//								 if(rate_inr_out_min >basicAmt)
//								   {
//									   basicAmt=rate_inr_out_min;
//								   }
//								 
//							 }
//							 else
//							 {
//								 basicAmt=0.00;
//							 }
//					     }
//					     vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//					    /*
//   					     * ----------------------- BASIC CALCULATION:ENDS------------------------------------------
//   					     */
//					   
//					   
//					  
//					    /*
//   					     * ----------------------- EXEMPTION CALCULATION:STARTS------------------------------------------
//   					     */
//										    
//   					    ArrayList<Object> Exempresultlst= (ArrayList<Object>)ForExemptionQueryResultset(ob[3]);
//   					 if(Exempresultlst==null || Exempresultlst.size()==0)
//   				        {
//   				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//   				        	vaDtlEBean.setExempcode(exempcode);
//   				        	vaDtlEBean.setExempdetail(exempdetail);
//   				        }
//   				        for(int r=0;Exempresultlst!=null && r<Exempresultlst.size();r++)
//				        {
//   				        	Object[] obr= (Object[])Exempresultlst.get(r);
//   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//							{
//   				        		exempcode="";
//							}
//				    	   else
//				    		exempcode=obr[0].toString();
//   				        	
//   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//							{
//   				        		exempdetail="";
//							}
//				    	   else
//   				        	exempdetail=obr[1].toString();
//   				      	   				        		   				        	
//   				        	if(obr[2]==null || obr[2].toString().trim().equals(""))
//							{
//   				        		exemperqty=0.00;
//							}
//				    	   else
//   				        	exemperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//   				        	if(obr[3]==null || obr[3].toString().trim().equals(""))
//							{
//   				        		exempuomkey="";
//							}
//				    	   else
//				    		   exempuomkey=obr[3].toString();
//   				        	
//   				        	
//   				        	if(exempuomkey.equals("vs.uom.percent")){
//   				        		Exemption_amt= basicAmt * (exemperqty/100);
//   				        	    }
//   				        	
//   				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//   				        	vaDtlEBean.setExempcode(exempcode);
//   				        	vaDtlEBean.setExempdetail(exempdetail);
//   				        	
//   				        
//				        }
//				        /*
//   					     * ----------------------- EXEMPTION CALCULATION:ENDS------------------------------------------
//   					     */
//   				     vaDtlEBean.setLevy_amt("0.00");
//   				     
//   				// resultset from assessment 		
//   					ArrayList<Object> resultset = (ArrayList<Object>)ForReAssessmentQueryResultset(servreqid);
//   					if(resultset==null || resultset.size()==0 || resultset.get(0)== null || resultset.get(0).toString().trim().equals(""))
//   					{
//   					  paidamt = "";
//   					}
//   					else
//   					{
//   						
//   							paidamt= resultset.get(0).toString();
//   					}
//   				   ///--------------------------------------------
//   						
//   						if(cancelservicecd.equals(""))// when No Service cancellation booked
//   		   				{
//   		   				  // No cancellation and No Bill due or paid or New same service entered	
//   		   					if(paidamt.equals(""))
//   		   					{
//   		   							
//   				   					vaDtlEBean.setCancel_amt("0.00");
//   				   				    Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//   				   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//   				   				    vaDtlEBean.setBill_paid_amt("0.00");
//   				   				  	vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(vaDtlEBean.getBill_paid_amt())));
//   				   					
//   				   				   // vaDtlEBean.setBill_paid_amt();
//   		   					}
//   		   					else
//   		   					{
//   		   						
//   			   					vaDtlEBean.setCancel_amt("0.00");
//   			   					Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//   			   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//   			   				    vaDtlEBean.setBill_paid_amt(decim.format(Double.parseDouble(paidamt)));
//   			   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(paidamt)));
//   		   					}
//   		   				}
//   		   				else if(cancelservicecd.length()>0)
//   		   				{
//   		   					
//   		   				Object[] obarray={"",""};
//   	 					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//   	 					if(result==null || result.size()==0)
//   	 					{
//   	 						obarray[0]="";
//   	 						obarray[1]="";
//   	 					}			
//   	 					else	
//   	 			         obarray = (Object[])result.get(0);
//   	 					
//   	 					if(obarray[0]==null ||obarray[0].toString().equals(""))
//   	 					{
//   	 						cancelINR=0.00;
//   	 					}
//   	 					else
//   	 					  cancelINR=Double.parseDouble(decim.format(obarray[0].toString()));
//   	 					
//   	 					if(obarray[1]==null ||obarray[1].toString().equals(""))
//   	 					{
//   	 						cancelUSD=0.00;
//   	 					}
//   	 					else
//   	 						cancelUSD=Double.parseDouble(decim.format(obarray[1].toString()));
//   						
//   						if(statusForeignCostal.equals("F"))
//   						{
//   							exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//   							cancellationAmt = cancelUSD* Double.parseDouble(decim.format(exchangeusdrate_in_inr));
//   						}
//   						else if(statusForeignCostal.equals("C"))
//   						{
//   							cancellationAmt=cancelINR;
//   						}
//   	   							vaDtlEBean.setBasic_amt("0.00");
//   			   					vaDtlEBean.setLevy_amt("0.00");
//   			   					vaDtlEBean.setExmp_amt("0.00");
//   			   					vaDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//   			   					vaDtlEBean.setBill_amt(decim.format(cancellationAmt));
//   			   					vaDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//   			   					vaDtlEBean.setBill_paid_amt("0.00");
//   	   				   		   					
//   		   				}
//   						
//   						///----------------------------------------------
//   				        
//			        	//vaDtlEBean.setBill_due_amt();
//									
//						}
//				else		
//				  if(pkey.equals("vs.serviceType.portDues"))//serviceType // ST/3 //3
//					{
//					  // for Basic Calculation for PortDues--------------------------------------------------------------------									
//						
//						
//					     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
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
//
//					     for(int r=0;resultlst!=null && r<size3;r++)
//					     {
//					    	 Object[] obr= (Object[])resultlst.get(r);
//					    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//								{
//					    		 perQyt=0.00;
//								}
//					    	 else
//					    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//					    	 
//					    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//								{
//					    		 inr_rate=0.00;
//								}
//					    	 else
//					    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//					    	 
//					    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//								{
//					    		 usd_rate=0.00;
//								}
//					    	 else
//					    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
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
//					    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//					    	  
//					    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//					    	  {
//					    		  minusdcharge=0.00;
//					    	  }
//					    	  else
//					    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//					    	 
//					    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//					    	  {
//					    	     rate_inr_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//					    	  
//					    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//					    	  {
//					    	     rate_usd_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
//					    	  
//					    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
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
//					    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//					    	  
//					    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//					    	  {
//					    		  rate_usd_out_min = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//					    }
//							     
//					     
//					        basicAmt=0.00;
//							     basicAmt= grt_mt* perQyt;
//							     if(statusForeignCostal.equals("F"))
//								 {
//		   						  
//			   						  if(flagusdToinr.equals("Y"))
//			   						  {
//			   							 basicAmt= basicAmt* usd_rate;
//					   						if(minusdcharge >basicAmt)
//											   {
//												   basicAmt=minusdcharge;
//											   }
//			   						  }
//			   						  else if(flagusdToinr.equals("N"))
//			   						  {
//					   					//---- Conversation of exchange rate:Starts------------
//			   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//			   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//			   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//			   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//			   							  {
//			   								  exchangedt ="";
//			   							  }
//			   							  else
//			   							  {
//			   								  exchangedt=result.get(0).toString();
//			   									   							
//			   							  }
//			   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																						 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																						  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																						  "and DEL_FLAG='N'");
//			   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//			   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//					   							  {
//					   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//	                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//					   							      
//					   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//					   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//					   							    {
//					   							    	exchangeusdrate_in_inr=0.00;
//					   							    }
//					   							    else{
//							   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//							   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//									   						if(minusdcharge >basicAmt)
//															   {
//																   basicAmt=minusdcharge;
//															   } 
//					   							    }
//					   							  }
//					   							  else
//					   							  {
//					   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
//					   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   }   								
//					   							  }
//					   						   
//			   						  }	
//								 }else if(statusForeignCostal.equals("C"))
//							 {
//								 basicAmt= basicAmt* inr_rate;
//								 if(mininrcharge >basicAmt)
//								   {
//									   basicAmt=mininrcharge;
//								   }
//								 
//							 }
//							 else
//							 {
//								 basicAmt=0.00;
//							 }
//							   
//							     vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//							     
//							     
//							     /*
//			   					     * ----------------------- EXEMPTION CALCULATION:STARTS------------------------------------------
//			   					     */
//			   					    ArrayList<Object> Exempresultlst= (ArrayList<Object>)ForExemptionQueryResultset(ob[3]);
//			   				        if(Exempresultlst==null || Exempresultlst.size()==0)
//			   				        {
//			   				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//			   				        	vaDtlEBean.setExempcode(exempcode);
//			   				        	vaDtlEBean.setExempdetail(exempdetail);
//			   				        }
//			   					    for(int r=0;Exempresultlst!=null && r<Exempresultlst.size();r++)
//							        {
//			   				        	Object[] obr= (Object[])Exempresultlst.get(r);
//			   				        	if(obr[0]==null || obr[0].toString().trim().equals(""))
//										{
//			   				        		exempcode="";
//										}
//							    	   else
//							    		exempcode=obr[0].toString();
//			   				        	
//			   				        	if(obr[1]==null || obr[1].toString().trim().equals(""))
//										{
//			   				        		exempdetail="";
//										}
//							    	   else
//			   				        	exempdetail=obr[1].toString();
//			   				        				   				        	
//			   				        	if(obr[2]==null || obr[2].toString().trim().equals(""))
//										{
//			   				        		exemperqty=0.00;
//										}
//							    	   else
//			   				        	exemperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//			   				        	if(obr[3]==null || obr[3].toString().trim().equals(""))
//										{
//			   				        		exempuomkey="";
//										}
//							    	   else
//							    		   exempuomkey=obr[3].toString();
//			   				        	
//			   				        	
//			   				        	if(exempuomkey.equals("vs.uom.percent")){
//			   				        		Exemption_amt= basicAmt * (exemperqty/100);
//			   				        	    }
//			   				        	
//			   				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//			   				        	vaDtlEBean.setExempcode(exempcode);
//			   				        	vaDtlEBean.setExempdetail(exempdetail);
//			   				        	
//							        }
//							        /*
//			   					     * ----------------------- EXEMPTION CALCULATION:ENDS------------------------------------------
//			   					     */
//			   				        
//			   				   
//			   				     /*
//			   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//			   					  */
//			   				     Double levyamt=0.00;
//			   				     totallevyamt=0.00;
//			   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//			   				 
//			   				  if(levyResultlst==null || levyResultlst.size()==0)
//			   				  {
//			   					vaDtlEBean.setLevy_amt("0.00");
//			   					
//			   				  }
//			   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//						        {
//							   			    Object[] obr= (Object[])levyResultlst.get(r);
//							   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//													{
//							   				     	   levycd="";
//													}
//										    	   else
//										    		   levycd=obr[0].toString();
//							   				     	
//							   				     if(obr[1]==null)
//													{
//							   				    	   levyslno=0;
//													}
//										    	   else
//										    		   levyslno=Integer.parseInt(obr[1].toString());
//				
//							   				   
//							   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//												{
//						   				    	   uomcd="";
//												}
//									    	   else 
//									    		   uomcd=obr[2].toString();
//							   				   
//							   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//												{
//						   				    	   unitperqty=0.00;
//												}
//									    	   else 
//									    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
//							   				 
//							   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//												{
//						   				    	   appliratecd="";
//												}
//									    	   else 
//									    		   appliratecd=obr[4].toString();
//							   				 
//							   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//											{
//					   				    	   levydetail="";
//											}
//								    	   else 
//								    		   levydetail=obr[5].toString();
//							   				
//							   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//											{
//					   				    	   uompkey="";
//											}
//								    	   else 
//								    		   uompkey=obr[6].toString();
//							   				
//							   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//											{
//					   				    	   loccatfrom="";
//											}
//								    	   else 
//								    		   loccatfrom=obr[7].toString();
//							   				
//							   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//											{
//							   					loccdto="";
//											}
//								    	   else 
//								    		   loccdto=obr[8].toString();
//							   				
//							   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//											{
//					   				    	   nonperiodholiflag="";
//											}
//								    	   else 
//								    		   nonperiodholiflag=obr[9].toString();
//				    		   
//				    		   
//							   				if(uompkey.equals("vs.uom.percent"))
//							   				{
//							   					
//							   					if(appliratecd.equals(""))
//							   					{
//							   					  levyamt = basicAmt* (unitperqty/100);
//							   					   VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//							   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//							   					   vaLevyDtlEBean.setLevy_cd(levycd);
//							   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//							   					   vaLevyDtlEBean.setRate_cd(ratecode);
//							   					   vaLevyDtlEBean.setAsst_sl_no("");
//												   vaLevyDtlEBean.setBill_asst_no("");
//												   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//												   vaLevyDtlEBean.setServ_req_id(servreqid);
//												   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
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
//			   				     vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//
//			   				     /*
//			   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//			   					  */   
//			   				    
//			   				// resultset from assessment 		
//			   					ArrayList<Object> resultset = (ArrayList<Object>)ForReAssessmentQueryResultset(servreqid);
//			   					if(resultset==null || resultset.size()==0 || resultset.get(0)==null || resultset.get(0).toString().trim().equals(""))
//			   					{
//			   					  paidamt = "";
//			   					}
//			   					else
//			   					{
//			   						paidamt= resultset.get(0).toString();
//			   					}
//			   				  ///--------------------------------------------
//			   						
//			   						if(cancelservicecd.equals(""))// when No Service cancellation booked
//			   		   				{
//			   		   				  // No cancellation and No Bill due or paid or New same service entered	
//			   		   					if(paidamt.equals(""))
//			   		   					{
//			   		   							
//			   				   					vaDtlEBean.setCancel_amt("0.00");
//			   				   				    Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//			   				   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//			   				   				    vaDtlEBean.setBill_paid_amt("0.00");
//			   				   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(vaDtlEBean.getBill_paid_amt())));
//			   				   					
//			   				   				   // vaDtlEBean.setBill_paid_amt();
//			   		   					}
//			   		   					else
//			   		   					{
//			   		   						
//			   			   					vaDtlEBean.setCancel_amt("0.00");
//			   			   					Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//			   			   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//			   			   				    vaDtlEBean.setBill_paid_amt(decim.format(Double.parseDouble(paidamt)));
//			   			   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(paidamt)));
//			   		   					}
//			   		   				}
//			   		   				else if(cancelservicecd.length()>0)
//			   		   				{
//			   		   								   		   						
//			   		   				Object[] obarray={"",""};
//			   	 					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//			   	 					if(result==null || result.size()==0)
//			   	 					{
//			   	 						obarray[0]="";
//			   	 						obarray[1]="";
//			   	 					}			
//			   	 					else	
//			   	 			         obarray = (Object[])result.get(0);
//			   	 					
//			   	 					if(obarray[0]==null ||obarray[0].toString().equals(""))
//			   	 					{
//			   	 						cancelINR=0.00;
//			   	 					}
//			   	 					else
//			   	 					  cancelINR=Double.parseDouble(decim.format(obarray[0].toString()));
//			   	 					
//			   	 					if(obarray[1]==null ||obarray[1].toString().equals(""))
//			   	 					{
//			   	 						cancelUSD=0.00;
//			   	 					}
//			   	 					else
//			   	 						cancelUSD=Double.parseDouble(decim.format(obarray[1].toString()));
//			   						
//			   						if(statusForeignCostal.equals("F"))
//			   						{
//			   							exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//			   							cancellationAmt = cancelUSD* Double.parseDouble(decim.format(exchangeusdrate_in_inr));
//			   						}
//			   						else if(statusForeignCostal.equals("C"))
//			   						{
//			   							cancellationAmt=cancelINR;
//			   						}
//			   	   							vaDtlEBean.setBasic_amt("0.00");
//			   			   					vaDtlEBean.setLevy_amt("0.00");
//			   			   					vaDtlEBean.setExmp_amt("0.00");
//			   			   					vaDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//			   			   					vaDtlEBean.setBill_amt(decim.format(cancellationAmt));
//			   			   					vaDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//			   			   					vaDtlEBean.setBill_paid_amt("0.00");
//			   	   					
//			   		   				}
//			   						
//			   						///----------------------------------------------
//			   				     
//							   //  vaDtlEBean.setBill_due_amt(Double.toString((basicAmt-Exemption_amt)+totallevyamt));
//								
//					}
//				 else if(pkey.equals("vs.serviceType.berthHire"))//serviceType // ST/5 //4
//					{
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
//
//				     for(int r=0;resultlst!=null && r<size3;r++)
//				     {
//				    	 Object[] obr= (Object[])resultlst.get(r);
//				    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//							{
//				    		 perQyt=0.00;
//							}
//				    	 else
//				    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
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
//				     }
//   					      basicAmt=0.00;
//   					   
//   					 
//   					    
//   					    Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"' AND PKEY LIKE 'vs%'");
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
//						else if(uomPkey.equals("vs.uom.grt"))
//						{
//   					     basicAmt= grt_mt* perQyt;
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
//                                                                                         " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//			   							      
//			   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//			   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//			   							    {
//			   							    	exchangeusdrate_in_inr=0.00;
//			   							    }
//			   							    else{
//					   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//					   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//							   						if(minusdcharge >basicAmt)
//													   {
//														   basicAmt=minusdcharge;
//													   } 
//			   							    }
//			   							  }
//			   							  else
//			   							  {
//			   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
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
//   					   vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//   					
//   				        /*
//					     * ----------------------- EXEMPTION CALCULATION:STARTS------------------------------------------
//					     */
//					    ArrayList<Object> Exempresultlst= (ArrayList<Object>)ForExemptionQueryResultset(ob[3]);
//					 if(Exempresultlst==null || Exempresultlst.size()==0)
//			        {
//			        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//			        	vaDtlEBean.setExempcode(exempcode);
//			        	vaDtlEBean.setExempdetail(exempdetail);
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
//				        	exemperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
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
//				        	vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//				        	vaDtlEBean.setExempcode(exempcode);
//				        	vaDtlEBean.setExempdetail(exempdetail);
//				        	
//				        
//			        }
//			        /*
//					     * ----------------------- EXEMPTION CALCULATION:ENDS------------------------------------------
//					     */
//   					
//				     /*
//   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//   					  */
//   				     Double levyamt=0.00;
//   				     totallevyamt=0.00;
//   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//   				  
//   				 if(levyResultlst==null || levyResultlst.size()==0)
//  				  {
//  					vaDtlEBean.setLevy_amt("0.00");
//  					
//  				  }
//   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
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
//						    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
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
//							   					   VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//							   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//							   					   vaLevyDtlEBean.setLevy_cd(levycd);
//							   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//							   					   vaLevyDtlEBean.setRate_cd(ratecode);
//							   					   vaLevyDtlEBean.setAsst_sl_no("");
//												   vaLevyDtlEBean.setBill_asst_no("");
//												   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//												   vaLevyDtlEBean.setServ_req_id(servreqid);
//												   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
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
//			   				        vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//			           }
//   				     /*
//   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//   					  */ 
//   				  
//   			// resultset from assessment 		
//  				ArrayList<Object> resultset = (ArrayList<Object>)ForReAssessmentQueryResultset(servreqid);
//  				if(resultset==null || resultset.size()==0 || resultset.get(0)==null || resultset.get(0).toString().trim().equals(""))
//  				{
//  				  paidamt = "";
//  				}
//  				else
//  				{
//  					paidamt= resultset.get(0).toString();
//  				}
//   				 ///--------------------------------------------
//						
//						if(cancelservicecd.equals(""))// when No Service cancellation booked
//		   				{
//		   				  // No cancellation and No Bill due or paid or New same service entered	
//		   					if(paidamt.equals(""))
//		   					{
//		   							
//				   					vaDtlEBean.setCancel_amt("0.00");
//				   				    Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//				   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//				   				    vaDtlEBean.setBill_paid_amt("0.00");
//				   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(vaDtlEBean.getBill_paid_amt())));
//				   					
//				   				   // vaDtlEBean.setBill_paid_amt();
//		   					}
//		   					else
//		   					{
//		   						
//			   					vaDtlEBean.setCancel_amt("0.00");
//			   					Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//			   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//			   					vaDtlEBean.setBill_paid_amt(decim.format(Double.parseDouble(paidamt)));
//			   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(paidamt)));
//		   					}
//		   				}
//		   				else if(cancelservicecd.length()>0)
//		   				{
//		   						   						
//		   					Object[] obarray={"",""};
//	   	 					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//	   	 					if(result==null || result.size()==0)
//	   	 					{
//	   	 						obarray[0]="";
//	   	 						obarray[1]="";
//	   	 					}			
//	   	 					else	
//	   	 			         obarray = (Object[])result.get(0);
//	   	 					
//	   	 					if(obarray[0]==null ||obarray[0].toString().equals(""))
//	   	 					{
//	   	 						cancelINR=0.00;
//	   	 					}
//	   	 					else
//	   	 					  cancelINR=Double.parseDouble(decim.format(obarray[0].toString()));
//	   	 					
//	   	 					if(obarray[1]==null ||obarray[1].toString().equals(""))
//	   	 					{
//	   	 						cancelUSD=0.00;
//	   	 					}
//	   	 					else
//	   	 						cancelUSD=Double.parseDouble(decim.format(obarray[1].toString()));
//	   						
//	   						if(statusForeignCostal.equals("F"))
//	   						{
//	   							exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//	   							cancellationAmt = cancelUSD* Double.parseDouble(decim.format(exchangeusdrate_in_inr));
//	   						}
//	   						else if(statusForeignCostal.equals("C"))
//	   						{
//	   							cancellationAmt=cancelINR;
//	   						}
//	   	   							vaDtlEBean.setBasic_amt("0.00");
//	   			   					vaDtlEBean.setLevy_amt("0.00");
//	   			   					vaDtlEBean.setExmp_amt("0.00");
//	   			   					vaDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//	   			   					vaDtlEBean.setBill_amt(decim.format(cancellationAmt));
//	   			   					vaDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//	   			   					vaDtlEBean.setBill_paid_amt("0.00");
//	   	   				   		   					
//		   					
//		   					
//		   				}
//						
//						///----------------------------------------------
//				    // vaDtlEBean.setBill_due_amt(Double.toString(Double.parseDouble(decim.format((basicAmt-Exemption_amt)+totallevyamt))));
//		        	
//   					
//   					
//   					
//   					
//					}
//					else if(pkey.equals("vs.serviceType.pilotage"))//serviceType // ST/4 //5
//					{
//						
//									/*
//									 * ************** Implementation/populate of levy Grid DOD:Starts*******************************
//									 */
//									
//																		
//									     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
//									     int size3=resultlst.size();
//									     if(resultlst==null || size3==0)
//									     {
//									    	 perQyt=0.00;
//									    	 inr_rate=0.00;
//									    	 usd_rate=0.00;
//									    	 rateuom="";
//									    	 flagusdToinr=""; 
//									    	 mininrcharge=0.00;
//									    	 minusdcharge=0.00;
//									    	 rate_inr_out = 0.00;
//									    	 rate_usd_out = 0.00;
//									    	 out_convt_usd_to_inr_flag ="";
//									    	 rate_inr_out_min = 0.00;
//									    	 rate_usd_out_min = 0.00;
//									    	
//									     }
//
//									     for(int r=0;resultlst!=null && r<size3;r++)
//									     {
//									    	 Object[] obr= (Object[])resultlst.get(r);
//									    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//												{
//									    		 perQyt=0.00;
//												}
//									    	 else
//									    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//									    	 
//									    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//												{
//									    		 inr_rate=0.00;
//												}
//									    	 else
//									    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//									    	 
//									    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//												{
//									    		 usd_rate=0.00;
//												}
//									    	 else
//									    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
//									    	 
//									    	 if(obr[3]==null || obr[3].toString().trim().equals(""))
//												{
//									    		 rateuom="";
//												}
//									    	 else
//									    	  rateuom =obr[3].toString();
//									    	 
//									    	  if(obr[4]== null ||obr[4].toString().trim().equals("")||obr[4].toString().trim().equals("N")){
//										    		 
//									    		  flagusdToinr="N";
//									    	  }
//									    	  else if(obr[4].toString().trim().equals("Y"))
//									    	    flagusdToinr="Y";
//									    	  if(obr[5]==null || obr[5].toString().trim().equals("") )
//									    	  {
//									    		  mininrcharge=0.00;
//									    	  }
//									    	  else
//									    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//									    	  
//									    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//									    	  {
//									    		  minusdcharge=0.00;
//									    	  }
//									    	  else
//									    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//									    	 
//									    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//									    	  {
//									    	     rate_inr_out = 0.00;
//									    	  }
//									    	  else
//									    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//									    	  
//									    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//									    	  {
//									    	     rate_usd_out = 0.00;
//									    	  }
//									    	  else
//									    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
//									    	  
//									    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
//									    	  {
//									    	     out_convt_usd_to_inr_flag ="N";
//									    	  }
//									    	  else
//									    		  out_convt_usd_to_inr_flag=obr[9].toString();
//									    	  
//									    	  if(obr[10]==null || obr[10].toString().trim().equals("") )
//									    	  {
//									    		  rate_inr_out_min = 0.00;
//									    	  }
//									    	  else
//									    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//									    	  
//									    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//									    	  {
//									    		  rate_usd_out_min = 0.00;
//									    	  }
//									    	  else
//									    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//									     }
//					   					      basicAmt=0.00;
//					   					     basicAmt= grt_mt* perQyt;
//					   					  if(statusForeignCostal.equals("F"))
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
//										   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//										   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;//
//												   						if(minusdcharge >basicAmt)
//																		   {
//																			   basicAmt=minusdcharge;
//																		   } 
//								   							    }
//								   							  }
//								   							  else
//								   							  {
//								   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
//								   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//										   						if(minusdcharge >basicAmt)
//																   {
//																	   basicAmt=minusdcharge;
//																   }   								
//								   							  }
//								   						   
//						   						  }	
//											 }else if(statusForeignCostal.equals("C"))
//											 {
//												 basicAmt= basicAmt* inr_rate;
//												 if(mininrcharge >basicAmt)
//												   {
//													   basicAmt=mininrcharge;
//												   }
//											 }
//											 else
//											 {
//												 basicAmt=0.00;
//											 }
//					   					
//					   					
//					   					vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//					   					vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//					   		
//									
//									 /*
//				   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//				   					  */
//				   				     Double levyamt=0.00;
//				   				     totallevyamt=0.00;
//				   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//				   				 
//				   				 if(levyResultlst==null || levyResultlst.size()==0)
//				   				  {
//				   					vaDtlEBean.setLevy_amt("0.00");
//				   					
//				   				  }
//				   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//							        {
//								   			    Object[] obr= (Object[])levyResultlst.get(r);
//								   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//														{
//								   				     	   levycd="";
//														}
//											    	   else
//											    		   levycd=obr[0].toString();
//								   				     	
//								   				     if(obr[1]==null)
//														{
//								   				    	   levyslno=0;
//														}
//											    	   else
//											    		   levyslno=Integer.parseInt(obr[1].toString());
//					
//								   				   
//								   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//													{
//							   				    	   uomcd="";
//													}
//										    	   else 
//										    		   uomcd=obr[2].toString();
//								   				   
//								   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//													{
//							   				    	   unitperqty=0.00;
//													}
//										    	   else 
//										    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
//								   				 
//								   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//													{
//							   				    	   appliratecd="";
//													}
//										    	   else 
//										    		   appliratecd=obr[4].toString();
//								   				 
//								   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//												{
//						   				    	   levydetail="";
//												}
//									    	   else 
//									    		   levydetail=obr[5].toString();
//								   				
//								   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//												{
//						   				    	   uompkey="";
//												}
//									    	   else 
//									    		   uompkey=obr[6].toString();
//								   				
//								   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//												{
//						   				    	   loccatfrom="";
//												}
//									    	   else 
//									    		   loccatfrom=obr[7].toString();
//								   				
//								   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//												{
//								   					loccdto="";
//												}
//									    	   else 
//									    		   loccdto=obr[8].toString();
//								   				
//								   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//												{
//						   				    	   nonperiodholiflag="";
//												}
//									    	   else 
//									    		   nonperiodholiflag=obr[9].toString();
//					    		                
//								   				if(obr[10]==null || obr[10].toString().trim().equals(""))
//												{
//						   				    	   levyrate_inr=0.00;
//												}
//									    	   else 
//									    		   levyrate_inr=Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//								   				
//								   				if(obr[11]==null || obr[11].toString().trim().equals(""))
//												{
//								   					levyrate_usd=0.00;
//												}
//									    	   else 
//									    		   levyrate_usd=Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//								   				
//								   				if(levyrate_inr>0.00 || levyrate_usd>0.00)
//								   				{
//								   					if(statusForeignCostal.equals("F"))
//								   					{
//								   						exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//								   						levyamt =levyrate_usd * exchangeusdrate_in_inr;
//								   					   VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//								   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//								   					   vaLevyDtlEBean.setLevy_cd(levycd);
//								   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//								   					   vaLevyDtlEBean.setRate_cd(ratecode);
//								   					   vaLevyDtlEBean.setAsst_sl_no("");
//													   vaLevyDtlEBean.setBill_asst_no("");
//													   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//													   vaLevyDtlEBean.setServ_req_id(servreqid);
//													   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//													   list2.add(vaLevyDtlEBean);
//								   					}
//								   					else if(statusForeignCostal.equals("C"))
//								   					{
//								   						levyamt=levyrate_inr;
//								   					   VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//								   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//								   					   vaLevyDtlEBean.setLevy_cd(levycd);
//								   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//								   					   vaLevyDtlEBean.setRate_cd(ratecode);
//								   					   vaLevyDtlEBean.setAsst_sl_no("");
//													   vaLevyDtlEBean.setBill_asst_no("");
//													   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//													   vaLevyDtlEBean.setServ_req_id(servreqid);
//													   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//													   list2.add(vaLevyDtlEBean);
//								   					}
//								   				}
//					    		   
//								   				else if(uompkey.equals("vs.uom.percent"))
//								   				{
//								   					
//								   					if(appliratecd.equals(""))
//								   					{
//								   					  levyamt = basicAmt* (unitperqty/100);
//								   					   VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//								   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//								   					   vaLevyDtlEBean.setLevy_cd(levycd);
//								   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//								   					   vaLevyDtlEBean.setRate_cd(ratecode);
//								   					   vaLevyDtlEBean.setAsst_sl_no("");
//													   vaLevyDtlEBean.setBill_asst_no("");
//													   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//													   vaLevyDtlEBean.setServ_req_id(servreqid);
//													   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//													   list2.add(vaLevyDtlEBean);											
//													
//													
//								   					}							   					
//								   					
//								   				
//								   				}
//								   			
//								   			   
//								   			    totallevyamt += levyamt;
//								   			   
//			   				        	         
//							        
//							                
//					                 }
//								     
//				   				     vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//
//				   				     /*
//				   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//				   					  */ 
//				   				     
//				   				// resultset from assessment 		
//				   					ArrayList<Object> resultset = (ArrayList<Object>)ForReAssessmentQueryResultset(servreqid);
//				   					if(resultset==null || resultset.size()==0 || resultset.get(0)==null || resultset.get(0).toString().trim().equals(""))
//				   					{
//				   					  paidamt = "";
//				   					}
//				   					else
//				   					{
//				   						paidamt= resultset.get(0).toString();
//				   					}  
//				   				  ///--------------------------------------------
//				   						
//				   						if(cancelservicecd.equals(""))// when No Service cancellation booked
//				   		   				{
//				   		   				  // No cancellation and No Bill due or paid or New same service entered	
//				   		   					if(paidamt.equals(""))
//				   		   					{
//				   		   							
//				   				   					vaDtlEBean.setCancel_amt("0.00");
//				   				   				    //Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//				   				   				    Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt + totallevyamt)));
//				   				   					//vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//				   				   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt + totallevyamt)));
//				   				   				    vaDtlEBean.setBill_paid_amt("0.00");
//				   				   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(vaDtlEBean.getBill_paid_amt())));
//				   				   					
//				   				   				   // vaDtlEBean.setBill_paid_amt();
//				   		   					}
//				   		   					else
//				   		   					{
//				   		   						
//				   			   					vaDtlEBean.setCancel_amt("0.00");
//				   			   					//Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//				   			   					//vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//				   			   					Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt + totallevyamt)));
//				   			   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt + totallevyamt)));
//				   			   				    vaDtlEBean.setBill_paid_amt(decim.format(Double.parseDouble(paidamt)));
//				   			   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(paidamt)));
//				   		   					}
//				   		   				}
//				   		   				else if(cancelservicecd.length()>0)
//				   		   				{
//				   		   									   		   						
//				   		   				Object[] obarray={"",""};
//				   	 					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//				   	 					if(result==null || result.size()==0)
//				   	 					{
//				   	 						obarray[0]="";
//				   	 						obarray[1]="";
//				   	 					}			
//				   	 					else	
//				   	 			         obarray = (Object[])result.get(0);
//				   	 					
//				   	 					if(obarray[0]==null ||obarray[0].toString().equals(""))
//				   	 					{
//				   	 						cancelINR=0.00;
//				   	 					}
//				   	 					else
//				   	 					  cancelINR=Double.parseDouble(decim.format(obarray[0].toString()));
//				   	 					
//				   	 					if(obarray[1]==null ||obarray[1].toString().equals(""))
//				   	 					{
//				   	 						cancelUSD=0.00;
//				   	 					}
//				   	 					else
//				   	 						cancelUSD=Double.parseDouble(decim.format(obarray[1].toString()));
//				   						
//				   						if(statusForeignCostal.equals("F"))
//				   						{
//				   							exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//				   							cancellationAmt = cancelUSD* Double.parseDouble(decim.format(exchangeusdrate_in_inr));
//				   						}
//				   						else if(statusForeignCostal.equals("C"))
//				   						{
//				   							cancellationAmt=cancelINR;
//				   						}
//				   	   							vaDtlEBean.setBasic_amt("0.00");
//				   			   					vaDtlEBean.setLevy_amt("0.00");
//				   			   					vaDtlEBean.setExmp_amt("0.00");
//				   			   					vaDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//				   			   					vaDtlEBean.setBill_amt(decim.format(cancellationAmt));
//				   			   					vaDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//				   			   					vaDtlEBean.setBill_paid_amt("0.00");
//				   	   				   		   					
//				   		   					
//				   		   				}
//				   						
//				   						///----------------------------------------------
//								    // vaDtlEBean.setBill_due_amt(Double.toString(Double.parseDouble(decim.format((basicAmt-Exemption_amt)+totallevyamt))));
//									
//									
//						
//						
//					}
//					else if(pkey.equals("vs.serviceType.shifting"))//ServiceType //ST/7 // 6
//					{
//						
//						  // for Basic Calculation for Shifting--------------------------------------------------------------------									
//						
//						
//					     ArrayList<Object> resultlst= (ArrayList<Object>)ForBasicAmtQueryResultset(servreqid);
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
//					    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//					    	 
//					    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//								{
//					    		 inr_rate=0.00;
//								}
//					    	 else
//					    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//					    	 
//					    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//								{
//					    		 usd_rate=0.00;
//								}
//					    	 else
//					    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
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
//					    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//					    	  
//					    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//					    	  {
//					    		  minusdcharge=0.00;
//					    	  }
//					    	  else
//					    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//					    	 
//					    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//					    	  {
//					    	     rate_inr_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//					    	  
//					    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//					    	  {
//					    	     rate_usd_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
//					    	  
//					    	  if(obr[9]==null || obr[9].toString().trim().equals("")||obr[9].toString().trim().equals("N") )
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
//					    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//					    	  
//					    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//					    	  {
//					    		  rate_usd_out_min = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//					    }
//							     
//					     
//					              basicAmt=0.00;
//					              if(statusForeignCostal.equals("F"))
//									 {
//			   						  
//				   						  if(flagusdToinr.equals("Y"))
//				   						  {
//				   							 basicAmt= basicAmt* usd_rate;
//						   						if(minusdcharge >basicAmt)
//												   {
//													   basicAmt=minusdcharge;
//												   }
//				   						  }
//				   						  else if(flagusdToinr.equals("N"))
//				   						  {
//						   					//---- Conversation of exchange rate:Starts------------
//				   							  Query exchangerateQuery= em.createNativeQuery("select to_char(trunc(ANCHORAGE_DT),'dd-MM-yy') " +
//				   							  		                                "from VS_T_VESSEL_ARRIVAL where VESSEL_NO='"+vessel_no+"'");  
//				   							  ArrayList<Object> result=(ArrayList<Object>)exchangerateQuery.getResultList();
//				   							  if(result==null || result.size()==0 ||result.get(0)==null|| result.get(0).toString().trim().equals(""))
//				   							  {
//				   								  exchangedt ="";
//				   							  }
//				   							  else
//				   							  {
//				   								  exchangedt=result.get(0).toString();
//				   									   							
//				   							  }
//				   							  Query queryusdRatequery = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE "+
//																							 " where trunc(EXCHANGE_DATE) = (select trunc(max(EXCHANGE_DATE)) from VS_T_USD_EXCHANGE_RATE "+  
//																							  " where trunc(EXCHANGE_DATE) <= to_date('"+exchangedt+"','dd-MM-yy') ) "+
//																							  "and DEL_FLAG='N'");
//				   							   ArrayList<Object> result1=(ArrayList<Object>)queryusdRatequery.getResultList();
//				   							if(result1==null || result1.size()==0 ||result1.get(0)==null|| result1.get(0).toString().trim().equals(""))
//						   							  {
//						   							      Query querymaxusdRate = em.createNativeQuery("select EXCHANGE_RATE from VS_T_USD_EXCHANGE_RATE where EXCHANGE_DATE "+
//		                                                                                              " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//						   							      
//						   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//						   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//						   							    {
//						   							    	exchangeusdrate_in_inr=0.00;
//						   							    }
//						   							    else{
//								   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//								   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//										   						if(minusdcharge >basicAmt)
//																   {
//																	   basicAmt=minusdcharge;
//																   } 
//						   							    }
//						   							  }
//						   							  else
//						   							  {
//						   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
//						   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//								   						if(minusdcharge >basicAmt)
//														   {
//															   basicAmt=minusdcharge;
//														   }   								
//						   							  }
//						   						   
//				   						  }	
//									 }else if(statusForeignCostal.equals("C"))
//							 {
//								 basicAmt= basicAmt* inr_rate;
//								 if(mininrcharge >basicAmt)
//								   {
//									   basicAmt=mininrcharge;
//								   }
//								 
//							 }
//							 else
//							 {
//								 basicAmt=0.00;
//							 }
//							   
//							     vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//							     vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//		
//						
//							     /*
//			   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//			   					  */
//			   				     Double levyamt=0.00;
//			   				     totallevyamt=0.00;
//			   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//			   				  
//			   				 if(levyResultlst==null || levyResultlst.size()==0)
//			   				  {
//			   					vaDtlEBean.setLevy_amt("0.00");
//			   					
//			   				  }
//			   				  for(int r=0;levyResultlst!=null && r<levyResultlst.size();r++)
//						        {
//							   			    Object[] obr= (Object[])levyResultlst.get(r);
//							   				     	if(obr[0]==null || obr[0].toString().trim().equals(""))
//													{
//							   				     	   levycd="";
//													}
//										    	   else
//										    		   levycd=obr[0].toString();
//							   				     	
//							   				     if(obr[1]==null)
//													{
//							   				    	   levyslno=0;
//													}
//										    	   else
//										    		   levyslno=Integer.parseInt(obr[1].toString());
//				
//							   				   
//							   				   if(obr[2]==null || obr[2].toString().trim().equals(""))
//												{
//						   				    	   uomcd="";
//												}
//									    	   else 
//									    		   uomcd=obr[2].toString();
//							   				   
//							   				 if(obr[3]==null || obr[3].toString().trim().equals(""))
//												{
//						   				    	   unitperqty=0.00;
//												}
//									    	   else 
//									    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
//							   				 
//							   				 if(obr[4]==null || obr[4].toString().trim().equals(""))
//												{
//						   				    	   appliratecd="";
//												}
//									    	   else 
//									    		   appliratecd=obr[4].toString();
//							   				 
//							   				if(obr[5]==null || obr[5].toString().trim().equals(""))
//											{
//					   				    	   levydetail="";
//											}
//								    	   else 
//								    		   levydetail=obr[5].toString();
//							   				
//							   				if(obr[6]==null || obr[6].toString().trim().equals(""))
//											{
//					   				    	   uompkey="";
//											}
//								    	   else 
//								    		   uompkey=obr[6].toString();
//							   				
//							   				if(obr[7]==null || obr[7].toString().trim().equals(""))
//											{
//					   				    	   loccatfrom="";
//											}
//								    	   else 
//								    		   loccatfrom=obr[7].toString();
//							   				
//							   				if(obr[8]==null || obr[8].toString().trim().equals(""))
//											{
//							   					loccdto="";
//											}
//								    	   else 
//								    		   loccdto=obr[8].toString();
//							   				
//							   				if(obr[9]==null || obr[9].toString().trim().equals(""))
//											{
//					   				    	   nonperiodholiflag="";
//											}
//								    	   else 
//								    		   nonperiodholiflag=obr[9].toString();
//							   				
//							   				if(obr[13]==null || obr[13].toString().trim().equals(""))
//											{
//					   				    	   dustcargoflag="";
//											}
//								    	   else 
//								    		   dustcargoflag=obr[13].toString();
//							   				
//							   				if(obr[14]==null || obr[14].toString().trim().equals(""))
//											{
//					   				    	   cargohandlecharge=0.00;
//											}
//								    	   else 
//								    		   cargohandlecharge=Double.parseDouble(decim.format(Double.parseDouble(obr[14].toString())));
//				    		   
//				    		              
//							   		
//				    		               //---------- Common levy calculation for all (shifting service)
//							   				if(uompkey.equals("vs.uom.percent"))
//							   				{
//							   					if(appliratecd.equals(""))
//							   					{
//							   						
//							   					  levyamt = basicAmt* (unitperqty/100);
//							   					   
//							   					}	
//							   					else if(appliratecd.length()>0)
//							   					{
//							   						Query applicableRateQuery = em.createNativeQuery("select (a.UNIT_APPLICABLE_PER * "+grt_mt+") "+
//				                                            " from VS_M_NORMAL_RATE a where a.RATE_CD ='"+appliratecd+"' ");
//													applicableRateQuery.setParameter(1, ob[3].toString());
//													ArrayList<Object> applicableRateResultlist1= (ArrayList<Object>) applicableRateQuery.getResultList();
//													if(applicableRateResultlist1==null ||applicableRateResultlist1.size()==0 || applicableRateResultlist1.get(0)==null ||applicableRateResultlist1.get(0).equals(""))
//													{
//													applicableRateShift = 0.00;
//													}
//													else
//													{
//													applicableRateShift= Double.parseDouble(decim.format(Double.parseDouble(applicableRateResultlist1.get(0).toString())));
//													}
//													levyamt=applicableRateShift * (unitperqtyLevy/100);
//													//vaLevyDtlEBean.setLevy_amt(Double.toString(levyamt));
//							   						
//							   					}
//							   				 if(loccdto.length()!=0)
//					    		               {
//					    		            	   Query locCdToQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+loccdto+"' AND PKEY LIKE 'vs%'");
//					    		            	   ArrayList<Object> lockeyresult =(ArrayList<Object>)locCdToQuery.getResultList();
//					    		            	   
//					    		            	   if(lockeyresult!=null)
//					    		            	   {
//					    		            		   if(lockeyresult.get(0).toString().equals("vs.locMaster.berth8"))
//					    		            		   {
//					    		            			   if(dustcargoflag.equals("Y"))
//					    		            			   {
//					    		            				   levyamt += cargohandlecharge * 1;// hard code// 1= Cargo tonnnage  in respective dusty cargo    
//					    		            				   /*  to do*/
//					    		            			   }
//					    		            		   }
//					    		            	   }
//					    		               }
//							   				   VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();				   					
//							   				   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//						   					   vaLevyDtlEBean.setLevy_cd(levycd);
//						   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//						   					   vaLevyDtlEBean.setRate_cd(ratecode);
//						   					   vaLevyDtlEBean.setAsst_sl_no("");
//											   vaLevyDtlEBean.setBill_asst_no("");
//											   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//											   vaLevyDtlEBean.setServ_req_id(servreqid);
//											   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//										
//											   list2.add(vaLevyDtlEBean);
//							   				}
//							   				
//							   			    totallevyamt += levyamt;
//							
//				                 }
//							     
//			   				     vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//
//			   				     /*
//			   					  * ----------------------- LEVY CALCULATION:ENDS------------------------------------------
//			   					  */   
//			   				     
//			   				// resultset from assessment 		
//			   					ArrayList<Object> resultset = (ArrayList<Object>)ForReAssessmentQueryResultset(servreqid);
//			   					if(resultset==null || resultset.size()==0 || resultset.get(0)==null || resultset.get(0).toString().trim().equals(""))
//			   					{
//			   					  paidamt = "";
//			   					}
//			   					else
//			   					{
//			   						paidamt= resultset.get(0).toString();
//			   					} 
//			   				  ///--------------------------------------------
//			   						
//			   						if(cancelservicecd.equals(""))// when No Service cancellation booked
//			   		   				{
//			   		   				  // No cancellation and No Bill due or paid or New same service entered	
//			   		   					if(paidamt.equals(""))
//			   		   					{
//			   		   							
//			   				   					vaDtlEBean.setCancel_amt("0.00");
//			   				   				    Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//			   				   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//			   				   				    vaDtlEBean.setBill_paid_amt("0.00");
//			   				   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(vaDtlEBean.getBill_paid_amt())));
//			   				   					
//			   				   				   // vaDtlEBean.setBill_paid_amt();
//			   		   					}
//			   		   					else
//			   		   					{
//			   		   						
//			   			   					vaDtlEBean.setCancel_amt("0.00");
//			   			   					Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
//			   			   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
//			   			   					vaDtlEBean.setBill_paid_amt(decim.format(Double.parseDouble(paidamt)));
//			   			   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(paidamt)));
//			   		   					}
//			   		   				}
//			   		   				else if(cancelservicecd.length()>0)
//			   		   				{
//			   		   								   		   						
//			   		   				Object[] obarray={"",""};
//			   	 					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//			   	 					if(result==null || result.size()==0)
//			   	 					{
//			   	 						obarray[0]="";
//			   	 						obarray[1]="";
//			   	 					}			
//			   	 					else	
//			   	 			         obarray = (Object[])result.get(0);
//			   	 					
//			   	 					if(obarray[0]==null ||obarray[0].toString().equals(""))
//			   	 					{
//			   	 						cancelINR=0.00;
//			   	 					}
//			   	 					else
//			   	 					  cancelINR=Double.parseDouble(decim.format(obarray[0].toString()));
//			   	 					
//			   	 					if(obarray[1]==null ||obarray[1].toString().equals(""))
//			   	 					{
//			   	 						cancelUSD=0.00;
//			   	 					}
//			   	 					else
//			   	 						cancelUSD=Double.parseDouble(decim.format(obarray[1].toString()));
//			   						
//			   						if(statusForeignCostal.equals("F"))
//			   						{
//			   							exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//			   							cancellationAmt = cancelUSD* Double.parseDouble(decim.format(exchangeusdrate_in_inr));
//			   						}
//			   						else if(statusForeignCostal.equals("C"))
//			   						{
//			   							cancellationAmt=cancelINR;
//			   						}
//			   	   							vaDtlEBean.setBasic_amt("0.00");
//			   			   					vaDtlEBean.setLevy_amt("0.00");
//			   			   					vaDtlEBean.setExmp_amt("0.00");
//			   			   					vaDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//			   			   					vaDtlEBean.setBill_amt(decim.format(cancellationAmt));
//			   			   					vaDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//			   			   					vaDtlEBean.setBill_paid_amt("0.00");
//			   	   				   		   					
//			   		   					
//			   		   				}
//			   						
//			   						///----------------------------------------------
//							    // vaDtlEBean.setBill_due_amt(Double.toString(Double.parseDouble(decim.format((basicAmt-Exemption_amt)+totallevyamt))));
//	     
//							     
//					}
//					else if(pkey.equals("vs.serviceType.tugHire")) //ServiceType //ST/8 // 7
//					{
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
//
//
//					     for(int r=0;resultlst!=null && r<size3;r++)
//					     {
//					    	 Object[] obr= (Object[])resultlst.get(r);
//					    	 if(obr[0]==null || obr[0].toString().trim().equals(""))
//								{
//					    		 perQyt=0.00;
//								}
//					    	 else
//					    	     perQyt =Double.parseDouble(decim.format(Double.parseDouble(obr[0].toString())));
//					    	 
//					    	 if(obr[1]==null || obr[1].toString().trim().equals(""))
//								{
//					    		 inr_rate=0.00;
//								}
//					    	 else
//					    	     inr_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[1].toString())));
//					    	 
//					    	 if(obr[2]==null || obr[2].toString().trim().equals(""))
//								{
//					    		 usd_rate=0.00;
//								}
//					    	 else
//					    	     usd_rate =Double.parseDouble(decim.format(Double.parseDouble(obr[2].toString())));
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
//					    	    mininrcharge=Double.parseDouble(decim.format(Double.parseDouble(obr[5].toString())));
//					    	  
//					    	  if(obr[6]==null || obr[6].toString().trim().equals("") )
//					    	  {
//					    		  minusdcharge=0.00;
//					    	  }
//					    	  else
//					    	     minusdcharge= Double.parseDouble(decim.format(Double.parseDouble(obr[6].toString())));
//					    	 
//					    	  if(obr[7]==null || obr[5].toString().trim().equals("") )
//					    	  {
//					    	     rate_inr_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_inr_out= Double.parseDouble(decim.format(Double.parseDouble(obr[7].toString())));
//					    	  
//					    	  if(obr[8]==null || obr[8].toString().trim().equals("") )
//					    	  {
//					    	     rate_usd_out = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out= Double.parseDouble(decim.format(Double.parseDouble(obr[8].toString())));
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
//					    		  rate_inr_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//					    	  
//					    	  if(obr[11]==null || obr[11].toString().trim().equals("") )
//					    	  {
//					    		  rate_usd_out_min = 0.00;
//					    	  }
//					    	  else
//					    		  rate_usd_out_min= Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
//					     }
//	   					     basicAmt=0.00;
//	   					     
//	   					     
//	   					    Query uompercentQuery=em.createNativeQuery("SELECT PKEY FROM TC_GN_M_SYSTEMPARAMS WHERE PVAL='"+rateuom+"' AND PKEY LIKE 'vs%'");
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
//								String hr = String.valueOf(hour);//Double.toString(hour);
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
//								else   {
//							           roundedhour =Integer.parseInt(hr);
//						            }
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
//                                                                                             " = (select max(EXCHANGE_DATE) from VS_T_USD_EXCHANGE_RATE where DEL_FLAG='N'  ) ");
//				   							      
//				   							   ArrayList<Object> result2=(ArrayList<Object>)querymaxusdRate.getResultList();
//				   							if(result2==null || result2.size()==0 ||result2.get(0)==null|| result2.get(0).toString().trim().equals(""))
//				   							    {
//				   							    	exchangeusdrate_in_inr=0.00;
//				   							    }
//				   							    else{
//						   							    exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result2.get(0).toString())));
//						   							    basicAmt= basicAmt* usd_rate *exchangeusdrate_in_inr;
//								   						if(minusdcharge >basicAmt)
//														   {
//															   basicAmt=minusdcharge;
//														   } 
//				   							    }
//				   							  }
//				   							  else
//				   							  {
//				   								exchangeusdrate_in_inr=Double.parseDouble(decim.format(Double.parseDouble(result1.get(0).toString())));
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
//	   					vaDtlEBean.setBasic_amt(decim.format(basicAmt));
//	   					vaDtlEBean.setExmp_amt(decim.format(Exemption_amt));
//	   					
//	   					
//	   					/*
//	   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//	   					  */
//	   				     Double levyamt=0.00;
//	   				     totallevyamt=0.00;
//	   				     ArrayList<Object> levyResultlst=  (ArrayList<Object>)ForLevyQueryResultset( ob[3]);
//	   				  
//	   				 if(levyResultlst==null || levyResultlst.size()==0)
//	   				  {
//	   					vaDtlEBean.setLevy_amt("0.00");
//	   					
//	   				  }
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
//												    		   unitperqty=Double.parseDouble(decim.format(Double.parseDouble(obr[3].toString())));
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
//											    		   levyrate_inr=Double.parseDouble(decim.format(Double.parseDouble(obr[10].toString())));
//										   				
//										   				if(obr[11]==null || obr[11].toString().trim().equals(""))
//														{
//										   					levyrate_usd=0.00;
//														}
//											    	   else 
//											    		   levyrate_usd=Double.parseDouble(decim.format(Double.parseDouble(obr[11].toString())));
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
//												BigDecimal hour  = totalServicePeriodInHr(servreqid);
//												String hr = String.valueOf(hour);//Double.toString(hour);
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
//										             roundedhour =Integer.parseInt(hr);
//									               }
//											 
//											if(partteherofflag.equals("Y"))
//											{
//												levyhour=roundedhour;
//											}
//											else
//											{
//												levyhour = Integer.parseInt(String.valueOf(hour));
//											}
//											 if(statusForeignCostal.equals("F"))
//											 {
//												 exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//												 levyamt=	unitperqty*	levyrate_usd*Double.parseDouble(decim.format(exchangeusdrate_in_inr))*levyhour;	
//												 
//											 }				
//											 else if(statusForeignCostal.equals("C"))
//											 {
//												 levyamt=	unitperqty*	levyrate_inr *levyhour;	
//												 
//											 }
//											 
//											 totallevyamt +=levyamt;
//											   VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//											   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//						   					   vaLevyDtlEBean.setLevy_cd(levycd);
//						   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//						   					   vaLevyDtlEBean.setRate_cd(ratecode);
//						   					   vaLevyDtlEBean.setAsst_sl_no("");
//											   vaLevyDtlEBean.setBill_asst_no("");
//											   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//											   vaLevyDtlEBean.setServ_req_id(servreqid);
//											   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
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
//													   					   VesselAssessmentDetailLevyEBean vaLevyDtlEBean=new VesselAssessmentDetailLevyEBean();
//													   					   vaLevyDtlEBean.setLevy_amt(decim.format(levyamt));
//													   					   vaLevyDtlEBean.setLevy_cd(levycd);
//													   					   vaLevyDtlEBean.setLevy_detail(levydetail);
//													   					   vaLevyDtlEBean.setRate_cd(ratecode);
//													   					   vaLevyDtlEBean.setAsst_sl_no("");
//																		   vaLevyDtlEBean.setBill_asst_no("");
//																		   vaLevyDtlEBean.setLevy_sl_no(Integer.toString(levyslno));
//																		   vaLevyDtlEBean.setServ_req_id(servreqid);
//																		   vaLevyDtlEBean.setServ_req_amendment_no(ob[8].toString());
//													                       list2.add(vaLevyDtlEBean);			
//															        	}							   					
//													 	              
//													   				}
//															    totallevyamt += levyamt;
//													 
//										                 }
//													     
//									   				        vaDtlEBean.setLevy_amt(decim.format(totallevyamt)); 
//									   				        
//									   				      
//				        }   //end of levy for       
//				           
//	   				     /*
//	   					  * ----------------------- LEVY CALCULATION:STARTS------------------------------------------
//	   					  */ 
//	   				  
//	   			// resultset from assessment 		
//	  				ArrayList<Object> resultset = (ArrayList<Object>)ForReAssessmentQueryResultset(servreqid);
//	  				if(resultset==null || resultset.size()==0 || resultset.get(0)==null || resultset.get(0).toString().trim().equals(""))
//	  				{
//	  				  paidamt = "";
//	  				}
//	  				else
//	  				{
//	  					paidamt= resultset.get(0).toString();
//	  				}
//	   				 ///--------------------------------------------
// 						
// 						if(cancelservicecd.equals(""))// when No Service cancellation booked
// 		   				{
// 		   				  // No cancellation and No Bill due or paid or New same service entered	
// 		   					if(paidamt.equals(""))
// 		   					{
// 		   							
// 				   					vaDtlEBean.setCancel_amt("0.00");
// 				   				    Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
// 				   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
// 				   				    vaDtlEBean.setBill_paid_amt("0.00");
// 				   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(vaDtlEBean.getBill_paid_amt())));
// 				   					
// 				   				   // vaDtlEBean.setBill_paid_amt();
// 		   					}
// 		   					else
// 		   					{
// 		   						
// 			   					vaDtlEBean.setCancel_amt("0.00");
// 			   					Double detailTotal =Double.parseDouble(decim.format((basicAmt-Exemption_amt)));
// 			   					vaDtlEBean.setBill_amt(decim.format((basicAmt-Exemption_amt)));
// 			   					vaDtlEBean.setBill_paid_amt(decim.format(Double.parseDouble(paidamt)));
// 			   					vaDtlEBean.setBill_due_amt(decim.format(detailTotal-Double.parseDouble(paidamt)));
// 		   					}
// 		   				}
// 		   				else if(cancelservicecd.length()>0)
// 		   				{
// 		   							   							
// 		   				Object[] obarray={"",""};
//   	 					ArrayList<Object> result =(ArrayList<Object>)ForCancellationQueryResultset(ratecode);
//   	 					if(result==null || result.size()==0)
//   	 					{
//   	 						obarray[0]="";
//   	 						obarray[1]="";
//   	 					}			
//   	 					else	
//   	 			         obarray = (Object[])result.get(0);
//   	 					
//   	 					if(obarray[0]==null ||obarray[0].toString().equals(""))
//   	 					{
//   	 						cancelINR=0.00;
//   	 					}
//   	 					else
//   	 					  cancelINR=Double.parseDouble(decim.format(obarray[0].toString()));
//   	 					
//   	 					if(obarray[1]==null ||obarray[1].toString().equals(""))
//   	 					{
//   	 						cancelUSD=0.00;
//   	 					}
//   	 					else
//   	 						cancelUSD=Double.parseDouble(decim.format(obarray[1].toString()));
//   						
//   						if(statusForeignCostal.equals("F"))
//   						{
//   							exchangeusdrate_in_inr=ForExcahngeRateQueryResultset(vessel_no);
//   							cancellationAmt = cancelUSD* Double.parseDouble(decim.format(exchangeusdrate_in_inr));
//   						}
//   						else if(statusForeignCostal.equals("C"))
//   						{
//   							cancellationAmt=cancelINR;
//   						}
//   	   							vaDtlEBean.setBasic_amt("0.00");
//   			   					vaDtlEBean.setLevy_amt("0.00");
//   			   					vaDtlEBean.setExmp_amt("0.00");
//   			   					vaDtlEBean.setCancel_amt(decim.format(cancellationAmt));
//   			   					vaDtlEBean.setBill_amt(decim.format(cancellationAmt));
//   			   					vaDtlEBean.setBill_due_amt(decim.format(cancellationAmt));
//   			   					vaDtlEBean.setBill_paid_amt("0.00");
//   	   				   		   					
// 		   					 		   					
// 		   				}
// 						
// 						///----------------------------------------------
//					   //  vaDtlEBean.setBill_due_amt(Double.toString(Double.parseDouble(decim.format((basicAmt-Exemption_amt)+totallevyamt))));
//	   					
//	   					
//					}	
//				  
//				  /*
//				   * ************** Implementation/populate of levy Grid DOD:Ends*******************************
//				   */
//		}	// port convenience flag check :ends
//		else
//		{
//			vaDtlEBean.setBasic_amt("0.00");
//			vaDtlEBean.setLevy_amt("0.00");
//			vaDtlEBean.setExmp_amt("0.00");
//			vaDtlEBean.setCancel_amt("0.00");
//			vaDtlEBean.setBill_amt("0.00");
//			vaDtlEBean.setBill_paid_amt("0.00");
//			vaDtlEBean.setBill_due_amt("0.00");
//		}
//		vaDtlEBean.setServicekey(pkey.toString());
//		list.add(vaDtlEBean);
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
//
/*********************************************************************
//*
//* Method Name:			ForExcahngeRateQueryResultset
//* Date of Creation:		22-JUNE-2012
//* Author Name:			Data Core India Pvt. Ltd.
//* Inputs Params:		Object
//* Outputs:				Object
//* Purpose:				Query For ReAssessment Query
//*
//********************************************************************/


@SuppressWarnings("unchecked")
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
//
///*********************************************************************
//*
//* Method Name:			ForReAssessmentQueryResultset
//* Date of Creation:		22-JUNE-2012
//* Author Name:			Data Core India Pvt. Ltd.
//* Inputs Params:		Object
//* Outputs:				Object
//* Purpose:				Query For ReAssessment Query
//*
//********************************************************************/
//
//@SuppressWarnings("unchecked")
//private Object ForReAssessmentQueryResultset(Object ob)
//{
//	String servicereqid=(String)ob;
//	
//	Query q1=em.createNativeQuery("select sum(a.BILL_DUE_AMT) "+
//                                  " from VS_TD_BILL_ASST a "+
//								  " where a.SERV_REQ_ID=?1 ") ;
////								  " and  a.BILL_ASST_NO in "+
////								  " (select max(b.BILL_ASST_NO) "+
////								  " from VS_TD_BILL_ASST b where b.SERV_REQ_ID =?1)");	
//	q1.setParameter(1,servicereqid);
//   ArrayList<Object> resultlst= (ArrayList<Object>) q1.getResultList();
//	
//	
//	return resultlst;
//}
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
* Method Name:			re-add
* Date of Creation:		22-JUNE-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To add a record in DataBase.
*
********************************************************************/

@Override
public Object readd(Object obj) {
	VesselAssessmentEBean vaEBean = (VesselAssessmentEBean) obj;
	ServicePlanDtlEBean spEBean = new ServicePlanDtlEBean();
	String year=null;	
		try {
			userTransaction.begin();
			Date billassDt = vaEBean.getBill_asst_dt();
		//	String billassNo= ModelUtil.getMaxValPK("VS_TH_BILL_ASST","BILL_ASST_NO","",4);
			String billassNo= getMaxSerial();
			
			String EQL ="SELECT f.fin_year_desc FROM VesselFinancialYearEBean f " +
					    "WHERE f.start_date <= ?1 AND f.end_date >=?1 ";
			Query query = em.createQuery(EQL);
			query.setParameter(1,billassDt);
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
			
			String billassNoformat= year+"/"+billassNo+"/VSL";
			
			vaEBean.setBill_asst_no(billassNoformat);
			vaEBean.setAsst_reasst_flag("R");
       @SuppressWarnings("rawtypes")
	   ArrayList vesselAssessmentDetailList = (ArrayList)vaEBean.getVesselAssessmentDetailEBean();
   //    ArrayList<VesselAssessmentDetailExemptionEBean> list= new ArrayList<VesselAssessmentDetailExemptionEBean>();
       ArrayList<String> cfsList = new ArrayList<String>();
       
		if(vesselAssessmentDetailList != null){
			
			for(int i = 0;vesselAssessmentDetailList != null && i < vesselAssessmentDetailList.size();i++)
			{
				VesselAssessmentDetailEBean vEBean = (VesselAssessmentDetailEBean)vesselAssessmentDetailList.get(i);
				if (vaEBean.getBilling_mode_flag().equals("E")) 
				{
					String cfsNo= vEBean.getServ_req_id();
					cfsList.add(cfsNo);
				}	
				Object[] obarray = {vaEBean.getCalinv_vcn(),vEBean.getServ_req_id(),vEBean.getServ_req_amendment_no()};
				spEBean = (ServicePlanDtlEBean)getSevericePlanDetail(obarray);
				spEBean.setBill_asst_no(vaEBean.getBill_asst_no());
				spEBean.setBill_asst_dt_s(vaEBean.getBill_asst_dt_s());
				em.merge(spEBean);
				vEBean.setBill_asst_no(vaEBean.getBill_asst_no());
				String serial_no= Integer.toString(i+1);
				vEBean.setAsst_sl_no(serial_no);
				vEBean.setCreated_by(vaEBean.getCreated_by());
				vEBean.setCreated_on(vaEBean.getCreated_on());
				
				String serviceKey =vEBean.getServicekey();
				if(serviceKey.equals("vs.serviceType.berthHire")||serviceKey.equals("vs.serviceType.MiscBerthHire")||serviceKey.equals("vs.serviceType.MiscAnchorage")|| serviceKey.equals("vs.serviceType.anchorage")||serviceKey.equals("vs.serviceType.portDues"))
				{
//				     if(vEBean.getExempcode()==null || vEBean.getExempcode().equals(""))
//				     {
//					       // Do nothing--------------------------------
//				     }
//				     else{
//				    	 
//				    	 VesselAssessmentDetailExemptionEBean vexEBean = new VesselAssessmentDetailExemptionEBean();
//				    	    vexEBean.setBill_asst_no(vaEBean.getBill_asst_no());
//							vexEBean.setAsst_sl_no(vEBean.getAsst_sl_no());
//							vexEBean.setExem_rate_cd(vEBean.getExempcode());//discuss
//							vexEBean.setExmp_amt(vEBean.getExmp_amt());
//							vexEBean.setServ_req_id(vEBean.getServ_req_id());
//							vexEBean.setServ_req_amendment_no(vEBean.getServ_req_amendment_no());
//							String exempslno =ModelUtil.getMaxValPK("VS_TDOFD_ASST_EXEMPTION","EXMP_SL_NO","",1);
//							vexEBean.setExmp_sl_no(exempslno);
//							vexEBean.setRate_cd(vEBean.getRate_cd());
//							vexEBean.setExmp_remarks(vEBean.getDtl_remarks());//discuss
//							vexEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
//							vexEBean.setCreated_by(vaEBean.getCreated_by());
//							vexEBean.setCreated_on(vaEBean.getCreated_on());
//						    list.add(vexEBean);
//							vEBean.setVesselAssessmentDetailExemptionEBean(list);
//				     }
					
					if(vEBean.getVesselAssessmentDetailExemptionEBean()!=null)
					{
						 @SuppressWarnings("rawtypes")
						   ArrayList vesselAssessmentDetailExemptionList = (ArrayList)vEBean.getVesselAssessmentDetailExemptionEBean();
						 
						 if(vesselAssessmentDetailExemptionList != null)
   			               {
								
								for(int j = 0;vesselAssessmentDetailExemptionList != null && j < vesselAssessmentDetailExemptionList.size();j++)
								{
									VesselAssessmentDetailExemptionEBean vexEBean = (VesselAssessmentDetailExemptionEBean)vesselAssessmentDetailExemptionList.get(j);
									  vexEBean.setBill_asst_no(vaEBean.getBill_asst_no());
									  vexEBean.setAsst_sl_no(vEBean.getAsst_sl_no());
									  String serial_no2= Integer.toString(j+1);
									  vexEBean.setExmp_sl_no(serial_no2);
									 // vlEBean.setRate_cd(vEBean.getRate_cd());
									  vexEBean.setExmp_remarks(vEBean.getDtl_remarks());//discuss
									  vexEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
									  vexEBean.setCreated_by(vaEBean.getCreated_by());
									  vexEBean.setCreated_on(vaEBean.getCreated_on());
									
								}	
					       }
					
				     }
				
				}// end if for service Key
				if(vEBean.getVesselAssessmentDetailLevyEBean()!=null)
				{
					 @SuppressWarnings("rawtypes")
					   ArrayList vesselAssessmentDetailLevyList = (ArrayList)vEBean.getVesselAssessmentDetailLevyEBean();
					 
					 if(vesselAssessmentDetailLevyList != null)
			               {
							
							for(int j = 0;vesselAssessmentDetailLevyList != null && j < vesselAssessmentDetailLevyList.size();j++)
							{
								VesselAssessmentDetailLevyEBean vlEBean = (VesselAssessmentDetailLevyEBean)vesselAssessmentDetailLevyList.get(j);
								vlEBean.setBill_asst_no(vaEBean.getBill_asst_no());
								vlEBean.setAsst_sl_no(vEBean.getAsst_sl_no());
								  String serial_no2= Integer.toString(j+1);
								  vlEBean.setLevy_sl_no(serial_no2);
								 // vlEBean.setRate_cd(vEBean.getRate_cd());
								  vlEBean.setLevy_remarks(vEBean.getDtl_remarks());//discuss
								  vlEBean.setTerms_condt_cd(vEBean.getTerms_condt_cd());//discuss
								  vlEBean.setCreated_by(vaEBean.getCreated_by());
								  vlEBean.setCreated_on(vaEBean.getCreated_on());
								
							}	
				       }
				
			     }
									
			}
		
		}
			//em.merge(spEBean);
			em.persist(vaEBean);
			em.flush();
			
			/*
			    * *****************************************************************************************************************************************
			    *                                       EDI MESSAGE FOR VESSEL ASSESSMENT :STARTS
			    * *****************************************************************************************************************************************			
			    */
			   			if(cfsList.size()!=0){
			   				String pk="";
						   				for(int i=0;cfsList !=null && i< cfsList.size();i++)
						   				{
						   					pk = cfsList.get(i).toString();
						   					String cfsCode=pk.substring(11);
														if (vaEBean.getBilling_mode_flag().equals("E")) 
														{
															/*
															 * Code to generate EDI Messages
															 * ------Start----  
															 */
															Object[] objt = {pk};
															CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
															Object retObj = this.returnEDIMsgForVesselAssessment(counterPaymentEBean,cfsCode);
															String msg = retObj.toString();
															String filename = msg.substring(17, 25);
															String dirName = EjbProperties
																	.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
															String fileName = filename + ".dbn";
															File dir = new File(dirName);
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
											//				/*----End----*/
															
													 }
						   				}				
			   			}		
						
			   /*
				* *****************************************************************************************************************************************
				*                                           EDI MESSAGE FOR VESSEL ASSESSMENT :ENDS
				* *****************************************************************************************************************************************			
			   */
			   			
			userTransaction.commit();
			return new String[] { "success",vaEBean.getBill_asst_no()};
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
	Query query =em.createNativeQuery("Select to_char(anc_direct_berth_dt,'dd-mm-yyyy HH24:MI') from VS_VSINFO_VW where VESSEL_NO = ?1");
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
	
//	Query query4 =em.createNativeQuery("");
//	query.setParameter(1, vesselno);
//	@SuppressWarnings("unchecked")
//	ArrayList<Object> resultlst4= (ArrayList<Object>)query4.getResultList();
//	if(resultlst4==null ||resultlst4.size()==0 || 
//			resultlst4.get(0)==null ||resultlst4.get(0).equals(""))
//		exemptionCode="";
//	else
//		exemptionCode=resultlst4.get(0).toString();
	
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

@SuppressWarnings("rawtypes")
@Override
public Object checkFlag(Object obj) {
	// TODO Auto-generated method stub
	String vessel_no=(String)obj;
	
	String sql="select * from VS_TH_BILL_ASST where VESSEL_NO='"+vessel_no+"' ";
	
	Query query =em.createNativeQuery(sql);
	
	ArrayList resultset= (ArrayList)query.getResultList();
	
	if(resultset.size()>0)
	{
		return "Y";
	}
	else
	  return "N";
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
public Object covertedAgentDatePrevAnchDtStatus(Object obj, String param)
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
	
//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Voyage status rectified : Started :15/01/14 @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	
	ArrayList<Object> resultset = new ArrayList<Object>(); 
	if(param.length()>3)
	{
		    String[] editParam = param.split(",");
			if(editParam[0].equals("edit"))
				{
					Query query = em.createNativeQuery("select           "+
							" nvl(decode(ast.STATUS_FOREIGN_COASTAL,'F','Foreign','C','Coastal'),' '), "+
							" nvl(decode(ast.status_foreign_coastal,'F','Foreign','C','Coastal'),' '), "+
							" nvl(to_char(vw.conv_date,'dd-mm-rrrr HH24:MI'),' ') "+
							" from VS_VOYAGE_CONVT_VW vw, vs_th_bill_asst ast "+
							" where vw.VSL_NO = ast.vessel_no "+
							" and vsl_no='"+vesselNo+"' "+ 
							" and BILL_ASST_NO = '"+editParam[1]+"' ");
							
				    resultset =(ArrayList<Object>)query.getResultList();
				}
	 }
	 else 
		{
				Query query = em.createNativeQuery("select "+ 
						" nvl(decode(info.STATUS_FOREIGN_COASTAL,'F','Foreign','C','Coastal'),' '), "+
						" nvl(decode(info.status_foreign_coastal,'F','Foreign','C','Coastal'),' '), "+
						" nvl(to_char(vw.conv_date,'dd-mm-rrrr HH24:MI'),' ') "+
						" from VS_VOYAGE_CONVT_VW vw, vs_vsinfo_vw info "+
						" where vw.VSL_NO = info.vessel_no "+
						" and vsl_no='"+vesselNo+"' ");
						
				resultset =(ArrayList<Object>)query.getResultList();
		}
	
//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Voyage status rectified : Ended :15/01/14 @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	
	
	
	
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
	
//	Query query3 = em.createNativeQuery("select nvl(to_char(c.ANCHORAGE_DT,'dd-mm-rrrr'),' ') from VS_T_BILL_INTERNAL_CALC c,VS_VSINFO_ENDR_VW b where "+
//										" c.IMO_NUMBER = b.IMO_NUMBER "+
//										" and ENTRY_SL_NO ='1'"+
//										" and b.STATUS_FOREIGN_COASTAL ='C' "+
//										" and b.VESSEL_NO ='"+vesselNo+"' ");
//	
//ArrayList<Object> resultset3 =(ArrayList<Object>)query3.getResultList();
//	
//	for(int i=0; resultset3!=null && i< resultset.size(); i++)
//	{
//		if(resultset3.size()==0)
//		{
//			prevAnchorDt=" ";
//		}
//		else
//		{
//			Object result = (Object) resultset3.get(i);		
//			prevAnchorDt=result.toString();
//		}		
//}
	
	
	return new String[]{prevStatus,voyConDt,partcd,prevAgent,convAgcode,convagent,agentConDt,prevAnchDt,tripNo,previousVesselNo};
}

/*********************************************************************
*
* Method Name:			getServiceTax
* Date of Creation:		7-NOV-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To get service Tax
*
********************************************************************/

@SuppressWarnings("unchecked")
public Object[] getServiceTax(Object ob)
{
	 Object[]obj=(Object[])ob;
	 String asstNo=obj[0].toString();
	 String asstsl_no=obj[1].toString();	
	 
	 String servicetax="0";
	 String eduCess= "0";
	 String hEduCess="0";
	 String tds="0";
	 String gross_amt="0";
		
	 String sqlnative="";
     Boolean flag=false;
	 
	 String sql="Select count(*) from VS_TD_BILL_ASST_ADJ where bill_asst_no = '"+asstNo+"'  ";
	 Query query=em.createNativeQuery(sql);
	 ArrayList<Object> holder = (ArrayList<Object>)query.getResultList();
	 
	 if(holder==null || holder.size()==0 || holder.get(0)==null || Integer.parseInt(holder.get(0).toString())==0)
	 {
		flag=false; 
	 }else 
		 flag=true;
	 
	 if(flag==true)
	 {
		 sqlnative="SELECT a.edu_Cess,a.h_edu_Cess,a.tds,a.service_tax,a.gross_amt  " +
				   " FROM VS_TD_BILL_ASST_ADJ a, vs_th_bill_asst b " +
				   " WHERE a.bill_asst_no = b.bill_asst_no " +
				   " AND b.bill_asst_no = '"+asstNo+"' "+
				   " AND a.asst_sl_no= '"+asstsl_no+"' ";
	 }
	 else
	 {
		 sqlnative="SELECT a.edu_Cess,a.h_edu_Cess,a.tds,a.service_tax,a.gross_amt  " +
				   " FROM vs_td_bill_asst a, vs_th_bill_asst b " +
				   " WHERE a.bill_asst_no = b.bill_asst_no " +
				   " AND b.bill_asst_no = '"+asstNo+"' "+
				   " AND a.asst_sl_no= '"+asstsl_no+"' ";
	 }
	 
	 Query qry=em.createNativeQuery(sqlnative);
	 ArrayList<Object> list = (ArrayList<Object>)qry.getResultList(); 
	 for(int s=0;list!=null && s<list.size();s++)
	 {
	 	Object[] result = (Object[])list.get(s);
	 	
	 	if(result[0]==null ||result[0].toString().trim().equals(""))
	 		eduCess="0";
	 	else
	 		eduCess=result[0].toString();
	 	
	 	if(result[1]==null ||result[1].toString().trim().equals(""))
	 		hEduCess="0";
	 	else
	 		hEduCess=result[1].toString();
	 	
		if(result[2]==null ||result[2].toString().trim().equals(""))
			tds="0";
	 	else
	 		tds=result[2].toString();
		
		if(result[3]==null ||result[3].toString().trim().equals(""))
			servicetax="0";
	 	else
	 		servicetax=result[3].toString();
		
		if(result[4]==null ||result[4].toString().trim().equals(""))
			gross_amt="0";
	 	else
	 		gross_amt=result[4].toString();
	 		 	
		
	 }
	   return new Object[]{eduCess,hEduCess,tds,servicetax,gross_amt};
	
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
	 String asstNo=obj[0];
	 String asstsl_no=obj[1];
	 
	 String hour="";
	 String basic="0";
	 String tankar="0";
	 String cranage="0";
	 String addl="0";
	
	/*String sqlnative="SELECT " +
		         "CASE "+
	         "  WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', "+
	         " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', "+
	         " 'S/57','S/58','S/59','S/60') then nvl(a.berth_hire_hour,'0') "+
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
		      "     THEN 0  "+   
		      "  ELSE nvl(a.levy_amt,'0') "+
		     " END addl_charges "+
		     " FROM vs_td_bill_asst a, vs_th_bill_asst b "+
		     " WHERE a.bill_asst_no = b.bill_asst_no "+
		     " AND b.bill_asst_no = '"+asstNo+"' "+
		     " AND a.asst_sl_no='"+asstsl_no+"' ";*/
	 String sqlnative="";
	 Boolean flag=false;
	 
	 String sql="Select count(*) from VS_TD_BILL_ASST_ADJ where bill_asst_no = '"+asstNo+"'  ";
	 Query query=em.createNativeQuery(sql);
	 ArrayList<Object> holder = (ArrayList<Object>)query.getResultList();
	 
	 if(holder==null || holder.size()==0 ||holder.get(0)==null || Integer.parseInt(holder.get(0).toString())==0)
	 {
		flag=false; 
	 }else 
		 flag=true;
	 
	 if(flag==true)
	 {
		 sqlnative="SELECT " +
				  " CASE " +
				  " WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', " +
				  " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', " +
				  " 'S/57','S/58','S/59','S/60') then nvl(a.berth_hire_hour,'0') " +
				  " else 0 end HOUR, " +
				  " CASE " +
				  " WHEN a.service_cd = 'S/9' then " +
				  " case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')> 0 then " +
				  " nvl(a.basic_amt,'0') " +
				  " else " +
				  " ceil(nvl(a.basic_amt,'0')) " +
				  " end " +
				  " ELSE " +
				  " case when nvl(a.levy_amt,'0') > 0 then " +
				  " nvl((a.basic_amt - a.exmp_amt),'0') " +
				  " else " +
				  " ceil(nvl((a.basic_amt - a.exmp_amt),'0')) " +
				  " end " +
				  " END basic_amt, " +
				  " CASE " +
				  " WHEN a.service_cd = 'S/9' " +
				  " THEN nvl(a.levy_amt,'0') " +
				  " ELSE 0 " +
				  " END tanker_charge, " +
				  " CASE " +
				  " WHEN a.service_cd = 'S/9' " +
				  " THEN nvl(a.exmp_amt,'0') " +
				  " ELSE 0 " +
				  " END cranage_charges, " +
				  " CASE " +
				  " WHEN a.service_cd = 'S/9' " +
				  " THEN " +
				  " nvl(a.ousting_prio_chrg,'0')+nvl(a.penalty_amt,'0') " +
				  " ELSE " +
				  " nvl(a.levy_amt,'0')+nvl(a.penalty_amt,'0') " +
				  " END addl_charges " +
				  " FROM VS_TD_BILL_ASST_ADJ a, vs_th_bill_asst b " +
				  " WHERE a.bill_asst_no = b.bill_asst_no " +
				  " AND b.bill_asst_no = '"+asstNo+"' "+
				  " AND a.asst_sl_no= '"+asstsl_no+"' ";

	 }else
	 {
	  sqlnative="SELECT " +
	 				  " CASE " +
	 				  " WHEN a.service_cd in ('S/9','S/40', 'S/41','S/42','S/43','S/44','S/45','S/47','S/15','S/16','S/18', " +
	 				  " 'S/31','S/32','S/33','S/34','S/35','S/52','S/53','S/54','S/55','S/56', " +
	 				  " 'S/57','S/58','S/59','S/60') then nvl(a.berth_hire_hour,'0') " +
	 				  " else 0 end HOUR, " +
	 				  " CASE " +
	 				  " WHEN a.service_cd = 'S/9' then " +
	 				  " case when nvl(a.ousting_prio_chrg,'0')+nvl(a.levy_amt,'0')> 0 then " +
	 				  " nvl(a.basic_amt,'0') " +
	 				  " else " +
	 				  " ceil(nvl(a.basic_amt,'0')) " +
	 				  " end " +
	 				  " ELSE " +
	 				  " case when nvl(a.levy_amt,'0') > 0 then " +
	 				  " nvl((a.basic_amt - a.exmp_amt),'0') " +
	 				  " else " +
	 				  " ceil(nvl((a.basic_amt - a.exmp_amt),'0')) " +
	 				  " end " +
	 				  " END basic_amt, " +
	 				  " CASE " +
	 				  " WHEN a.service_cd = 'S/9' " +
	 				  " THEN nvl(a.levy_amt,'0') " +
	 				  " ELSE 0 " +
	 				  " END tanker_charge, " +
	 				  " CASE " +
	 				  " WHEN a.service_cd = 'S/9' " +
	 				  " THEN nvl(a.exmp_amt,'0') " +
	 				  " ELSE 0 " +
	 				  " END cranage_charges, " +
	 				  " CASE " +
	 				  " WHEN a.service_cd = 'S/9' " +
	 				  " THEN " +
	 				  " nvl(a.ousting_prio_chrg,'0')+nvl(a.penalty_amt,'0') " +
	 				  " ELSE " +
	 				  " nvl(a.levy_amt,'0')+nvl(a.penalty_amt,'0') " +
	 				  " END addl_charges " +
	 				  " FROM vs_td_bill_asst a, vs_th_bill_asst b " +
	 				  " WHERE a.bill_asst_no = b.bill_asst_no " +
	 				  " AND b.bill_asst_no = '"+asstNo+"' "+
					  " AND a.asst_sl_no= '"+asstsl_no+"' ";
	 }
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
* Method Name:			getAgent
* Date of Creation:		7-NOV-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To populate  data
*
********************************************************************/
public Object getAgent(Object obj) 
{
	String agent="";
	AgentRegistrationEBean bean = new AgentRegistrationEBean();
	bean = em.find(AgentRegistrationEBean.class,(String) obj);
	agent=bean.getAgent_nm();
	return agent;
}

/*********************************************************************
*
* Method Name:			agentLockingValidationMethod
* Date of Creation:		7-NOV-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To validate data
*
********************************************************************/
@SuppressWarnings("unchecked")
@Override
public Object agentLockingValidationMethod(Object obj) {
	// TODO Auto-generated method stub
	Object[] param =(Object[])obj;
	String agentCode=param[0].toString();
	String agentCatagory=param[1].toString();
	String message ="";
	
	 String sql="Select GN_AGENT_VALID_CHK_FN('"+agentCode+"','"+agentCatagory+"','M') from Dual ";
	 Query query=em.createNativeQuery(sql);
	 ArrayList<Object> holder = (ArrayList<Object>)query.getResultList();
	 
	 if(holder==null || holder.size()==0 ||holder.get(0)==null || holder.get(0).toString().equals(""))
	 {
		 message=""; 
	 }else 
		 message=holder.get(0).toString();
	
	return message;
}

}
