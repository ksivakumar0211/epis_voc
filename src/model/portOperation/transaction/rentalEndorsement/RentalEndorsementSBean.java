package model.portOperation.transaction.rentalEndorsement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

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
 * Session Bean implementation class RentalEndorsementSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class RentalEndorsementSBean implements RentalEndorsementSBeanRemote, RentalEndorsementSBeanLocal {


    /**
     * Default constructor. 
     */
    public RentalEndorsementSBean() {
        // TODO Auto-generated constructor stub
    }
    @PersistenceContext EntityManager em;
    @Resource private UserTransaction userTransaction;
    
    /*********************************************************************
   	*
   	* Method Name:			getCounterPaymentEBean
   	* Date of Creation:		08-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************//*	
   	   	
   	private Object getCounterPaymentEBean(Object obj) {
   		// TODO Auto-generated method stub
   		
   		Object ob[] = (Object [])obj;
   		
   		Query query = em
				.createQuery(" SELECT cp " 
						+ " FROM CounterPaymentEBean cp " 
						+ " WHERE cp.type_of_transaction = ?1 " 
						//+ " AND cp.ref_cfs_no = ?2 "		commented,on 02.11.2012 as instructed by Subhabrata da.
						+ " AND cp.ref_endorsement_no = ?2 "
						+ " AND cp.ref_cfs_amend_no = ?3 " +
						" order by cp.transaction_dt desc "		);
		
   		query.setParameter(1, "E"); 				// Endorsement Flag
   		query.setParameter(2, ob[0].toString()); 	// ref_endorsement_no
   		query.setParameter(3, "0"); 				// CFS Amend No
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
     	CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}*/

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
   		
   		//Object ob[] = (Object [])obj;
   		
   		RentalEndorseHeaderEBean header=(RentalEndorseHeaderEBean) obj;
   		
   		Query query = em
				.createQuery(" SELECT cp " 
						+ " FROM CounterPaymentEBean cp " 
						+ " WHERE cp.type_of_transaction = ?1 " 
						+ " AND cp.ref_cfs_no = ?2 "
						/*+ " AND cp.ref_endorsement_no = ?2 "*/
						+ " AND cp.ref_cfs_amend_no = ?3 " );
						//" order by cp.transaction_dt desc "		);
		
   		query.setParameter(1, "E"); 				// Endorsement Flag
   		query.setParameter(2, header.getAppl_no()); 	// ref_endorsement_no
   		query.setParameter(3, "0"); 				// CFS Amend No
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
     	CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}

   	@SuppressWarnings("unchecked")
	/*********************************************************************
   	*
   	* Method Name:			returnEDIMsgForRailway
   	* Date of Creation:		10-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************//*	
   	
	private Object returnEDIMsgForDemurrageEndorsement(Object obj) {
		// TODO Auto-generated method stub
		
		CounterPaymentEBean demurrageEndorsEBean = (CounterPaymentEBean)obj;		
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No. Preparation:			
		    Connection conn = ModelUtil.getDSConnection(); 
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				
				 The following block of code decides which type of file is to be generated - Start 
				String fileType = "";
				
				if(Double.parseDouble(demurrageEndorsEBean.getRef_refund_tot_amt()) > 0)
				{
					fileType = "CRN";
				}
				else if (Double.parseDouble(demurrageEndorsEBean.getRef_refund_tot_amt()) < 0)
				{
					fileType = "DBN";
				}
				 The above block  - End 
				
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, fileType);
				String portBankName=(demurrageEndorsEBean.getPorts_bank_name()).substring(0,3);
				System.out.println("Output :"+portBankName);
				cs.setString(3, (demurrageEndorsEBean.getPorts_bank_name()).substring(0,3));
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
		// End of Message No. Preparation:
		
		// Start of Agent Code Preparation:	
		StringBuffer agent_cd=new StringBuffer();
		if(demurrageEndorsEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(demurrageEndorsEBean.getAgent_customer_id());	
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
			if(demurrageEndorsEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(demurrageEndorsEBean.getAgent_customer_name());	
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
					if(demurrageEndorsEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(demurrageEndorsEBean.getBank_account_type());	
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
					if(demurrageEndorsEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(demurrageEndorsEBean.getBank_ac_no());	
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
					service_type.append("WRS");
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
					if(demurrageEndorsEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(demurrageEndorsEBean.getVessel_no());	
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
					if(demurrageEndorsEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(demurrageEndorsEBean.getVessel_name());	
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
					if(demurrageEndorsEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(demurrageEndorsEBean.getVcn());	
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
									
					if(demurrageEndorsEBean.getRef_assessment_no()==null)
						{
						  assesment_number.append("");
						}
					else {
						assesment_number.append(demurrageEndorsEBean.getRef_assessment_no());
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
			//assessment date commented on 02.11.2012 as instructed by Subhabrata da.
			//String assesment_date_s = s1.format(demurrageEndorsEBean.getRef_assessment_date());
			
			String assesment_date_s = s1.format(demurrageEndorsEBean.getRef_endorsement_date());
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
			//assessment total amount commented on 02.11.2012 as instructed by Subhabrata da.
			//amount.append(demurrageEndorsEBean.getRef_assess_tot_amt());
			
			int l1 = demurrageEndorsEBean.getRef_refund_tot_amt().length();
			int l2 = demurrageEndorsEBean.getRef_refund_tot_amt().trim().length();
			
			System.out.println("before trim-"+l1+"; after trim-"+l2);
			//String str = demurrageEndorsEBean.getRef_refund_tot_amt().substring(1, demurrageEndorsEBean.getRef_refund_tot_amt().length()-1);
			
			double amt = Double.parseDouble(demurrageEndorsEBean.getRef_refund_tot_amt());
			
			if(amt<0) amt= amt * -1;
			
			amount.append(amt);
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

	}*/
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		26-JUL-2011
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
   		
   		/*  Commented by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
//		Connection conn = null;
//		CallableStatement cs = null;
		/*try {
			userTransaction.begin();
			RentalEndorseHeaderEBean header=(RentalEndorseHeaderEBean) obj;
			
			String pk="";
			
			pk = this.getPrimaryKey();
			System.out.println(pk);
			header.setRef_endorsement_no(pk);
			header.setRef_refund_no(pk);
			header.setStatus_flag("D");
			header.setRef_endorsement_date(new Date());
			header.setRef_refund_date(new Date());
			//String currentDate = ModelUtil.dateYYYYToString(new Date());
			
			if(!header.getPayment_mode().equals("S"))			*//** Refund DD flag will be null for EDI/PCS **//*
				header.setRef_refund_dd_cash_chq_flg(null);*/
   		/* Soumita : Commenting Ends */
		
   		/*  Added by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		try {
			userTransaction.begin();
			RentalEndorseHeaderEBean header=(RentalEndorseHeaderEBean) obj;
			
			/*//String endrNo = header.getRef_endorsement_no();
			Query query = em.createQuery(" Select r "+
											   " from RentalEndorseHeaderEBean r "+
											   " where r.ref_endorsement_no = (select max(ref_endorsement_no) from RentalEndorseHeaderEBean) ");*/
	
			String appl = header.getAppl_no();
			Query query = em.createQuery(" Select r "+
											   " from RentalEndorseHeaderEBean r "+
											   " where r.appl_no = ?1 ");
	
			query.setParameter(1, appl);
			
			ArrayList<RentalEndorseHeaderEBean> resultList = (ArrayList<RentalEndorseHeaderEBean>) query.getResultList();
						
			/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
			String s = resultList.get(0).getGl_code();
			if(s!=null)
				header.setGl_code(s.toString());
			header.setRef_endorsement_no(resultList.get(0).getRef_endorsement_no().toString());
			header.setRef_endorsement_date(resultList.get(0).getRef_endorsement_date());
			if(resultList.get(0).getRef_refund_no()!=null)
				header.setRef_refund_no(resultList.get(0).getRef_refund_no().toString());
			if(resultList.get(0).getRef_refund_date()!=null)
				header.setRef_refund_date(resultList.get(0).getRef_refund_date());
			
			if(resultList.get(0).getType_of_transaction()!=null)
				header.setType_of_transaction(resultList.get(0).getType_of_transaction().toString());
			if(resultList.get(0).getZone_id()!=null)
				header.setZone_id(resultList.get(0).getZone_id().toString());
			
			if(resultList.get(0).getRef_assess_dd_cash_chq_flg()!=null)
				header.setRef_assess_dd_cash_chq_flg(resultList.get(0).getRef_assess_dd_cash_chq_flg().toString());
			if(resultList.get(0).getRef_assess_inst_no()!=null)
				header.setRef_assess_inst_no(resultList.get(0).getRef_assess_inst_no().toString());
			if(resultList.get(0).getRef_assess_inst_date()!=null)
				header.setRef_assess_inst_date(resultList.get(0).getRef_assess_inst_date());
			
			if(resultList.get(0).getRef_actual_dd_cash_chq_flg()!=null)
				header.setRef_actual_dd_cash_chq_flg(resultList.get(0).getRef_actual_dd_cash_chq_flg().toString());
			if(resultList.get(0).getRef_actual_inst_no()!=null)
				header.setRef_actual_inst_no(resultList.get(0).getRef_actual_inst_no().toString());
			if(resultList.get(0).getRef_actual_inst_date()!=null)
				header.setRef_actual_inst_date(resultList.get(0).getRef_actual_inst_date());
			
			if(resultList.get(0).getRef_refund_dd_cash_chq_flg()!=null)
				header.setRef_refund_dd_cash_chq_flg(resultList.get(0).getRef_refund_dd_cash_chq_flg().toString());
			if(resultList.get(0).getRef_refund_inst_no()!=null)
				header.setRef_refund_inst_no(resultList.get(0).getRef_refund_inst_no().toString());
			if(resultList.get(0).getRef_refund_inst_date()!=null)
				header.setRef_refund_inst_date(resultList.get(0).getRef_refund_inst_date());
			
			/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
			if(resultList.get(0).getRef_assess_amt()!=null)
				header.setRef_assess_amt(resultList.get(0).getRef_assess_amt().toString());
			if(resultList.get(0).getRef_actual_amt()!=null)
				header.setRef_actual_amt(resultList.get(0).getRef_actual_amt().toString());
			if(resultList.get(0).getRef_refund_amt()!=null)
				header.setRef_refund_amt(resultList.get(0).getRef_refund_amt().toString());
			
			if(resultList.get(0).getRef_assess_st()!=null)
				header.setRef_assess_st(resultList.get(0).getRef_assess_st().toString());
			if(resultList.get(0).getRef_actual_st()!=null)
				header.setRef_actual_st(resultList.get(0).getRef_actual_st().toString());
			if(resultList.get(0).getRef_refund_st()!=null)
				header.setRef_refund_st(resultList.get(0).getRef_refund_st().toString());
			
			if(resultList.get(0).getRef_assess_edu_cess()!=null)
				header.setRef_assess_edu_cess(resultList.get(0).getRef_assess_edu_cess().toString());
			if(resultList.get(0).getRef_actual_edu_cess()!=null)
				header.setRef_actual_edu_cess(resultList.get(0).getRef_actual_edu_cess().toString());
			if(resultList.get(0).getRef_refund_edu_cess()!=null)
				header.setRef_refund_edu_cess(resultList.get(0).getRef_refund_edu_cess().toString());
			
			if(resultList.get(0).getRef_assess_h_edu_cess()!=null)
				header.setRef_assess_h_edu_cess(resultList.get(0).getRef_assess_h_edu_cess().toString());
			if(resultList.get(0).getRef_actual_h_edu_cess()!=null)
				header.setRef_actual_h_edu_cess(resultList.get(0).getRef_actual_h_edu_cess().toString());
			if(resultList.get(0).getRef_refund_h_edu_cess()!=null)
				header.setRef_refund_h_edu_cess(resultList.get(0).getRef_refund_h_edu_cess().toString());
			
			if(resultList.get(0).getRef_assess_tds()!=null)
				header.setRef_assess_tds(resultList.get(0).getRef_assess_tds().toString());
			if(resultList.get(0).getRef_actual_tds()!=null)
				header.setRef_actual_tds(resultList.get(0).getRef_actual_tds().toString());
			if(resultList.get(0).getRef_refund_tds()!=null)
				header.setRef_refund_tds(resultList.get(0).getRef_refund_tds().toString());
			
			if(resultList.get(0).getRef_assess_tot_amt()!=null)
				header.setRef_assess_tot_amt(resultList.get(0).getRef_assess_tot_amt().toString());
			if(resultList.get(0).getRef_actual_tot_amt()!=null)
				header.setRef_actual_tot_amt(resultList.get(0).getRef_actual_tot_amt().toString());
			if(resultList.get(0).getRef_refund_tot_amt()!=null)
				header.setRef_refund_tot_amt(resultList.get(0).getRef_refund_tot_amt().toString());
			
			if(resultList.get(0).getAppl_no()!=null)
				header.setRef_assessment_no(resultList.get(0).getAppl_no());
			/* Adding Ends : Soumita */
			
			header.setStatus_flag("S");
			
			em.merge(header);
			em.flush();

			userTransaction.commit();
			
			/*userTransaction.begin();
			
			StringBuffer generatedEDIFileNames = new StringBuffer();
			CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(header);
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
			userTransaction.commit();*/
			
			return new String[] { "success", header.getRef_endorsement_no(), header.getAppl_no() };
			
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			
			/* Added for Error handling */
//			else
//			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
//			}
			/* Adding Ends */
			
			return new String[] { "err", eMsg };
		}
		
		/* Soumita : adding Ends */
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
			PreparedStatement ps = null;
			String srl = "";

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
			amount.append(df.format(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt())));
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


		
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		
		return finalValueString;

	}
	
   	/*  Added by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
	 * 
	 */
	/*********************************************************************
	* @author 	: 			Soumita Chanda 
	* Method Name:			callProcess
	* Date of Creation:		06-MAY-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To call process
	*
	********************************************************************/
	
	public String callProcess(String eNo,String vDate,String zone, String demandNoteType,String allotNo,String userId) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;		
		/*String edNo = eNo;
		String eDt = eDate;
		
		String user = userId;*/

		try {
			cs = conn.prepareCall("{call PO_PROCESS_PKG.proc_rental_vacation(?,?,?,?,?,?)}");
			cs.setString(1,eNo);
			cs.setString(2,vDate);
			cs.setString(3, zone);
			cs.setString(4, demandNoteType);
			cs.setString(5, allotNo);
			cs.setString(6, userId);
			cs.executeUpdate();	
			cs.close();
			conn.close();
			return null;
		} catch (Exception ex) {
			ex.printStackTrace();
			return new String(ex.toString());
		} finally {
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
	}	
	
	/*********************************************************************
   	*
   	* Method Name:			populateDetail
   	* Date of Creation:		06-MAY-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/	
	@SuppressWarnings( "unchecked")
	@Override
	public Object populateDetail(Object obj) {
		// TODO Auto-generated method stub

		try {
			userTransaction.begin();
			RentalEndorseHeaderEBean header=(RentalEndorseHeaderEBean) obj;
			
			String pk="";
			
			pk = this.getPrimaryKey(header.getZone_id());
			System.out.println(pk);
			header.setRef_endorsement_no(pk);
			header.setRef_refund_no(pk);
			header.setStatus_flag("D");
			header.setRef_endorsement_date(new Date());
			header.setRef_refund_date(new Date());
						
			if(!header.getPayment_mode().equals("S"))			/** Refund DD flag will be null for EDI/PCS **/
				header.setRef_refund_dd_cash_chq_flg(null);
			
			em.persist(header);
			em.flush();
			userTransaction.commit();		
			userTransaction.begin();
			callProcess(header.getRef_endorsement_no(),header.getVacation_date_s(),header.getZone_id(),"R",header.getAppl_no(),header.getCreated_by());
			userTransaction.commit();
			userTransaction.begin();
			header=(RentalEndorseHeaderEBean) em.find(RentalEndorseHeaderEBean.class, obj.toString());
			
					Query query2 = em.createQuery(" Select r "+
							  " from RentalEndorseHeaderEBean r "+
							  " where r.ref_endorsement_no=?1");
					query2.setParameter(1, pk);
					ArrayList<Object> resultList1 = (ArrayList<Object>) query2.getResultList();
					ArrayList<RentalEndorseHeaderEBean> newList=new ArrayList<RentalEndorseHeaderEBean>();
					
					for(int i=0;i<resultList1.size();i++)
					{
						RentalEndorseHeaderEBean result= (RentalEndorseHeaderEBean) resultList1.get(0);
					newList.add(result);	
					}
					
								
					userTransaction.commit();
					return newList;
					} catch (SecurityException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (IllegalStateException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (NotSupportedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (SystemException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (RollbackException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (HeuristicMixedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (HeuristicRollbackException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					return null;
				}
	/* Soumita : adding Ends */
	
	@Override
	public Object edit(Object obj) {
		
		RentalEndorseHeaderEBean header=(RentalEndorseHeaderEBean) obj;
		try{
			userTransaction.begin();
			/*String pk="";
			pk = header.getRef_endorsement_no();*/
			
			
			em.merge(header);
			em.flush();
			
			/****************************************************************
			 * EDI PAYMENT BLOCKED ACCORDING TO REQUIRMENT : AYAN 16/01/2013
			 ****************************************************************/
			
			/*
			 * Code to generate EDI Messages
			 * ------Start----  
			 */
//			if (header.getStatus_flag().equals("S") && header.getPayment_mode().equals("E")) {
//				
//				/* The following block of code decides which type of file is to be generated - Start */
//				String fileExtn = "";
//				
//				if(Double.parseDouble(header.getRef_refund_tot_amt()) > 0)
//				{
//					fileExtn = ".crn";
//				}
//				else //if (Double.parseDouble(header.getRef_refund_tot_amt()) < 0)
//				{
//					fileExtn = ".dbn";
//				}
//				/* The above block - End */
//				
//				Object[] objt = {pk};
//				
//				CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
//				
//				Object retObj = this.returnEDIMsgForDemurrageEndorsement(counterPaymentEBean);
//				String msg = retObj.toString();
//				String filename = msg.substring(17, 25);
//				String dirName = EjbProperties
//						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//				String fileName = filename + fileExtn;
//				File dir = new File(dirName);
//				if (dir.exists()) {
//					System.out.println("Directory already exists");
//
//				} else {
//					System.out.println("New Directory creation");
//					dir.mkdirs();
//				}
//				File actualFile = new File(dir, fileName);
//				if (actualFile.createNewFile())
//					System.out.println("File is created");
//				try {
//					BufferedWriter out = new BufferedWriter(new FileWriter(
//							actualFile));
//					String outText = msg.toString();
//					out.write(outText);
//					out.close();
//				} catch (IOException e) {
//					e.printStackTrace();
//				}
//				
//			}
			/*
			 * Code to generate EDI Messages
			 * ------End----  
			 */
			/****************************************************************
			 * PCS PAYMENT BLOCKED ACCORDING TO REQUIRMENT : AYAN 16/01/2013
			 ****************************************************************/
			// PCS Payment - XML Generate : START
//			if(header.getStatus_flag().equals("S") && header.getPayment_mode().equals("P"))
//			{
//				String cnfasc="SELECT c FROM ConfirmationAdvAssChargesHeaderEBean c WHERE c.port_assessment_no=?1";
//				Query query = em.createQuery(cnfasc);
//				query.setParameter(1,header.getRef_endorsement_no());
//				
//				@SuppressWarnings("unchecked")
//				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//				ConfirmationAdvAssChargesHeaderEBean cnfHeader = new ConfirmationAdvAssChargesHeaderEBean();
//				
//				ArrayList cargoList = new ArrayList();
//				if(holder.size() > 0)
//				{
//					cnfHeader=(ConfirmationAdvAssChargesHeaderEBean) holder.get(0);
//					cargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(cnfHeader.getCargoList().toArray(), ConfirmationAdvAssChargesCargoDetailEBean.class.getName());
//								
//					String documentNo = cnfHeader.getCnfasc_document_number();
//					//}
//					// Header : Start
//							
//					ArrayList cargoDetailList=new ArrayList();
//					PortAssessmentHeaderPojo headerPojo = new PortAssessmentHeaderPojo();
//							
//					headerPojo.setRecordType("F");
//					headerPojo.setVCN(cnfHeader.getVcn());
//					headerPojo.setPortGeneratedAssessmentNumber(cnfHeader.getPort_assessment_no());
//					headerPojo.setAssessmentDate(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getAssessment_date()));
//					headerPojo.setValidDateTime(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getValid_till_dt()));
//					headerPojo.setServiceCategory(cnfHeader.getService_category());
//					headerPojo.setCurrencyCode(cnfHeader.getCurrency_code());
//					headerPojo.setExchangeRate(cnfHeader.getExchange_rate());
//					headerPojo.setAgencyTypeQualifierCode(cnfHeader.getAgency_type_code());
//					headerPojo.setAgencyCode(cnfHeader.getAgency_code());
//					headerPojo.setImporterOrExporterCode(cnfHeader.getIe_code());
//					headerPojo.setLineCode(cnfHeader.getLine_mlo_code());
//					headerPojo.setGrossTotal(cnfHeader.getGross_total());
//					headerPojo.setRemission(cnfHeader.getRebate());
//					headerPojo.setTotalServiceTax(cnfHeader.getTot_service_tax());
//					headerPojo.setEducationCess(cnfHeader.getEducation_cess());
//					headerPojo.setHigherEducationCess(cnfHeader.getH_education_cess());
//					headerPojo.setOtherTaxes(cnfHeader.getOth_taxes());
//					headerPojo.setTotalPayableInINR(cnfHeader.getTot_payable_inr());
//					headerPojo.setApplicableTDSPercentage(cnfHeader.getApplicable_tds_percent());
//					headerPojo.setApplicableTDS(cnfHeader.getApplicable_tds());
//					headerPojo.setNetPayableInINR(cnfHeader.getNet_payable());
//					headerPojo.setMICRCode(cnfHeader.getPort_bank_micr_cd());
//					headerPojo.setIFSCCode(cnfHeader.getPort_bank_ifsc_cd());
//					headerPojo.setPortBankAccountNumber(cnfHeader.getPort_bank_acc_no());
//					headerPojo.setPDAccountNumber(cnfHeader.getPd_account_no());
//					headerPojo.setPDBalancePosition(cnfHeader.getPd_balance_position());
//					// Header : End
//					// Cargo Detail : Start
//							
//				for(int i=0;cargoList != null && i<cargoList.size();i++)
//				{
//					ConfirmationAdvAssChargesCargoDetailEBean cargoDetail=(ConfirmationAdvAssChargesCargoDetailEBean) cargoList.get(i);
//					PortAssessmentCargoDetailPojo detailPojo=new PortAssessmentCargoDetailPojo();
//					
//					detailPojo.setRecordType(cargoDetail.getRecord_type());
//					detailPojo.setRecordNumber(cargoDetail.getRecord_number());
//					detailPojo.setServiceType(cargoDetail.getService_type());
//					detailPojo.setSubServiceType(cargoDetail.getSub_service_type());
//					detailPojo.setQuantity1(cargoDetail.getQuantity_weight1());
//					detailPojo.setUnitOfMeasurement1(cargoDetail.getUom1());
//					detailPojo.setQuantity2(cargoDetail.getQuantity_weight2());
//					detailPojo.setUnitOfMeasurement2(cargoDetail.getUom2());
//					detailPojo.setCargoValue(cargoDetail.getCargo_value_cif_fob());
//					detailPojo.setNoOfPackage(cargoDetail.getNo_of_package());
//					detailPojo.setPackageType(cargoDetail.getType_of_package());
//					detailPojo.setDemurrageWt(cargoDetail.getWeight_demurrage());
//					detailPojo.setDemurrageUOM(cargoDetail.getUom_demurrage());
//					detailPojo.setDemurrageDateCalculate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getDate_demurrage_paid()));
//					detailPojo.setRate(cargoDetail.getRate());
//					//	detailPojo.setVCDDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.get));<VCDDate>01011800</VCDDate>
//					detailPojo.setLandingDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getGeneral_landing_date()));
//					detailPojo.setLastFreeDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getLast_free_date()));
//					detailPojo.setServiceAmt(cargoDetail.getService_amount());
//					detailPojo.setRebateRate(cargoDetail.getRebate_rate());
//					detailPojo.setRebateAmount(cargoDetail.getRebate_tot_amount());
//					detailPojo.setWharfageEntNum(cargoDetail.getWharfage_entry_no());
//					detailPojo.setServiceAmtAftRebate(cargoDetail.getService_amount_after_rebate());
//					cargoDetailList.add(detailPojo);
//				}
//									
//				// Rental Detail : End
//							
//				Object[] ob=new Object[]{headerPojo,cargoDetailList};
//			
//							
//				//XStream xstream = new XStream();
//					XStream xstream = this.getXstreamObject();
//					xstream.alias("ConfirmAsstOfCharges", Object[].class);
//					xstream.alias("ConfirmOfChargesHeader", PortAssessmentHeaderPojo.class);
//					xstream.alias("ServicesDetails", List.class);
//					xstream.alias("CargoService", PortAssessmentCargoDetailPojo.class);
//					String createdXML = xstream.toXML(ob);
//					StringBuffer wrapper = new StringBuffer(
//						"<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n");
//					wrapper.append(createdXML);		
//					String strxml = wrapper.toString();
//					System.out.println(wrapper);
//							
//					String fileName = "CNFASC-"+documentNo+".xml";
//					String dirName = EjbProperties
//							.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//							
//					File dir = new File(dirName);
//					if (dir.exists()) {
//						System.out.println("Directory already exists");
//
//					} else {
//							System.out.println("New Directory creation");
//							dir.mkdirs();
//					}
//					File actualFile = new File(dir, fileName);
//					if (actualFile.createNewFile())
//							System.out.println("File is created");
//					try {
//							BufferedWriter out = new BufferedWriter(new FileWriter(actualFile));
//							out.write(strxml);
//							out.close();
//					} catch (IOException e) {
//							e.printStackTrace();
//						}
//					}
//					}
				// PCS Payment : END
			
			userTransaction.commit();
			return new String[] {"success", header.getRef_endorsement_no()};
		}
		catch (Exception e) {
			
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
			
			String eMsg = getErrorOracle(e);
			if(eMsg == null)
				eMsg=e.getMessage();
			/* Added  for Error handling */
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			/* Adding Ends  */			
			
			return new String[] { "err", e.getMessage() };
		}
	}
	
	/*  Commented by Soumita on 07.05.2013 as per new spec sent by Subhabrata da
	 * 
	 */
	/*@Override
	public Object confirm(Object obj) {
		
		try {
			userTransaction.begin();
			RentalEndorseHeaderEBean header=(RentalEndorseHeaderEBean) obj;
			
			String pk="";
			
			pk = header.getRef_endorsement_no();
			
//			header.setRef_endorsement_no(pk);
			//header.setRef_refund_no(pk);
			header.setStatus_flag("S");
			header.setRef_endorsement_date(new Date());
			header.setRef_refund_date(new Date());
	
			
			if(!header.getPayment_mode().equals("S"))			*//** Refund DD flag will be null for EDI/PCS **//*
				header.setRef_refund_dd_cash_chq_flg(null);
			
			em.merge(header);
			em.flush();
			userTransaction.commit();
			return new String[] {"success", header.getRef_endorsement_no()};
		}
		catch (Exception e) {
			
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
			
			String eMsg = getErrorOracle(e);
			if(eMsg == null)
				eMsg=e.getMessage();
			 Added  for Error handling 
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			 Adding Ends  			
			
			return new String[] { "err", e.getMessage() };
		}
	}*/
	/* Soumita : Commenting Ends */
	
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
	
	
	
	@Override
	public Object delete(Object obj) {
		try{
			userTransaction.begin();
			
			String pk=(String) obj;
			RentalEndorseHeaderEBean header=(RentalEndorseHeaderEBean) em.find(RentalEndorseHeaderEBean.class, pk);
			em.remove(header);
			
			userTransaction.commit();
			return new String[] {"success", pk};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

	@Override
	public Object show(Object obj) {
		String s="SELECT d FROM DemurrageEndorsementHdrEBean d ORDER BY d.created_on DESC";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		
		RentalEndorseHeaderEBean header;
		try{
			userTransaction.begin();
		header=(RentalEndorseHeaderEBean) em.find(RentalEndorseHeaderEBean.class, obj.toString());
		
		/* Commented by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		/*Query query = em
				.createQuery("SELECT a.party_name  " +
								"FROM  PortAssessmentApplicationNoViewEBean a "+
		                      	"WHERE a.agent_customer_id=?1 "	);

		query.setParameter(1, header.getAgent_customer_id());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> d= (ArrayList<Object>) query.getResultList();
		if(d != null && !d.isEmpty())
			header.setAgent_customer_name(d.get(0).toString());*/
		/* Commenting Ends : Soumita */
		
		ModelUtil.loadData(header.getActualDetailEBean());
		ModelUtil.loadData(header.getAssessmentDetailEBean());
		
		/* Commented by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		/*// for Actual Details.
		if (header.getActualDetailEBean() != null && header.getActualDetailEBean().isEmpty()==false) 
		{
			ArrayList dtnDetailList = new ArrayList();
			try {
				dtnDetailList = (ArrayList) ModelUtil
						.getArrayListFromPersistanceBag(
								header.getActualDetailEBean(), RentalEndorseDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}		
			
			// for Party Code-Agent Name.
			for (int i = 0; i < dtnDetailList.size(); i++) {
				RentalEndorseDetailEBean actualDtlEBean = (RentalEndorseDetailEBean) dtnDetailList.get(i);
				Query query1 = em
						.createQuery("SELECT a.agent_nm  " +
										"FROM  AgentRegistrationEBean a "+
				                      	"WHERE a.party_cd=?1 "	);

				query1.setParameter(1, actualDtlEBean.getParty_code());
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> d1= (ArrayList<Object>) query1.getResultList();
				
				if(d1 != null && !d1.isEmpty())
					actualDtlEBean.setPartyDesc(d1.get(0).toString());				
			}
		}	
		
		
		// for Assessment Details.
				if (header.getAssessmentDetailEBean() != null && header.getAssessmentDetailEBean().isEmpty()==false) 
				{
					ArrayList dtnDetailList = new ArrayList();
					try {
						dtnDetailList = (ArrayList) ModelUtil
								.getArrayListFromPersistanceBag(
										header.getAssessmentDetailEBean(), RentalAssessEndorseDetailEBean.class.getName());
					} catch (Exception e) {
						e.printStackTrace();
					}		
					
					// for Party Code-Agent Name.
					for (int i = 0; i < dtnDetailList.size(); i++) {
						RentalAssessEndorseDetailEBean assessDtlEBean = (RentalAssessEndorseDetailEBean) dtnDetailList.get(i);
						Query query2 = em
								.createQuery("SELECT a.agent_nm  " +
												"FROM  AgentRegistrationEBean a "+
						                      	"WHERE a.party_cd=?1 "	);

						query2.setParameter(1, assessDtlEBean.getParty_code());
						
						@SuppressWarnings("unchecked")
						ArrayList<Object> d2= (ArrayList<Object>) query2.getResultList();
						
						if(d2 != null && !d2.isEmpty())
							assessDtlEBean.setPartyDesc(d2.get(0).toString());				
					}
				}*/
		/* Commenting Ends : Soumita */
		
		userTransaction.commit();
		return header;
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (RollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicMixedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicRollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public Object deleteAssessmentDetail(Object ob) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object lookUpApplicationNo(Object ob) {
		
		Object[] param=(Object[]) ob;
		
		Query query = em.createQuery("SELECT p FROM PortAssessmentApplicationNoViewEBean p WHERE p.appl_name=?1"+
									 " AND NVL(DECODE(SUBSTR(w.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?2 " );
		query.setParameter(1, param[0].toString());
		query.setParameter(2, param[1].toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object lookUpBillToParty(Object ob) {
		Query query = em.createQuery("SELECT p FROM AgentRegistrationEBean p");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	
	@Override
	public Object lookUpLocationType(Object ob) {
		
		Query query = em.createQuery("SELECT p FROM PortAssessmentLocationTypeViewEBean p");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object lookUpCargoContainerType(Object ob) {
		Query query = em.createQuery("SELECT p FROM PortAssessmentCargoContainerViewEBean p");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object lookUpPaymentMode(Object ob) {
		Query query = em.createQuery("SELECT p FROM PortAssessmentPaymentModeViewEBean p");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	private String getPrimaryKey(String zone_id) {		
			try {
				String query="SELECT PO_PROCESS_PKG.GEN_PO_ENDORSE_NO_FN_RENTAL(?1) FROM DUAL";
				Query q = em.createNativeQuery(query);
				q.setParameter(1,zone_id);
				@SuppressWarnings("rawtypes")
				ArrayList valueList = (ArrayList) q.getResultList();
				return valueList.get(0).toString();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return null;
			}
	}
	
	
	public String getBillNo() {		
		try {
			String query="SELECT PO_PROCESS_PKG.GEN_PO_BILLNO_FN_RENTAL_END() FROM DUAL";
			Query q = em.createNativeQuery(query);
			@SuppressWarnings("rawtypes")
			ArrayList valueList = (ArrayList) q.getResultList();
			return valueList.get(0).toString();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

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

	@Override
	public Object filteredShow(Object ob) {
		// TODO Auto-generated method stub
	
		/* Commented by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		/*String[] param = (String[])ob;
		
//		String appName="%"+param[0]+"%";
		String vcn="%"+param[0]+"%";
		String vesselNo="%"+param[1]+"%";
		String vesselName="%"+param[2]+"%";
		String agent="%"+param[3]+"%";
//		String billToParty="%"+param[5]+"%";
		String status="%"+param[4]+"%";
		
		String s=" SELECT d " +
				 " FROM RentalEndorseHeaderEBean d " +
				 " LEFT JOIN d.allotmentOrderVacationVw agent " +
//				 " LEFT JOIN d.billToParty bill " +
//				 " WHERE NVL(UPPER(DECODE(d.appl_name,'IA_EA','Import/Export Application','REQCOC','Wharfage Charges')),' ') LIKE ?1 " +
				 " WHERE NVL(UPPER(d.vcn),' ') LIKE ?1 " +
				 " AND NVL(UPPER(d.vessel_no),' ') LIKE ?2 " +
				 " AND NVL(UPPER(d.vessel_name),' ') LIKE ?3 " +
				 " AND NVL(UPPER(agent.agent_nm),' ') LIKE ?4 " +
//				 " AND NVL(UPPER(bill.agent_nm),' ') LIKE ?6 " +
				 " AND NVL(UPPER(DECODE(d.status_flag,'D','Draft','S','Submit')),' ') LIKE ?5 " +
				 " ORDER BY d.created_on DESC ";
		
		Query query = em.createQuery(s);
//		query.setParameter(1, appName.toUpperCase());
		query.setParameter(1, vcn.toUpperCase());
		query.setParameter(2, vesselNo.toUpperCase());
		query.setParameter(3, vesselName.toUpperCase());
		query.setParameter(4, agent.toUpperCase());
//		query.setParameter(6, billToParty.toUpperCase());
		query.setParameter(5, status.toUpperCase());*/
		/* Commenting Ends : Soumita */
		
		/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013 */
		String[] param = (String[])ob;
		
		String appl_no="%"+param[0]+"%";
		String ref_endorsement_no="%"+param[1]+"%";//Added by Soumita on 27.01.2014 against CR17JAN14_0173
		String vacation_date_s="%"+param[2]+"%";
		String allotment_order_date="%"+param[3]+"%";
		String agent_customer_name="%"+param[4]+"%";
		String category="%"+param[5]+"%";
		String plot="%"+param[6]+"%";
		String vacationStatusDesc="%"+param[7]+"%";
		String ref_refund_no="%"+param[8]+"%";
		String ref_refund_tot_amt="%"+param[9]+"%";//Added by Soumita on 30.09.2013
		String msg_file_name="%"+param[10]+"%";
		
		String zone=param[11];
		
		String s=" SELECT d.appl_no,d.ref_endorsement_no,d.vacation_date,agent.allotment_order_date,agent.agent_nm,agent.warehouse_type_desc, " +
				 " agent.plot,d.vacation_status,c.ref_refund_no,agent.advance_amt,c.msg_file_name,d.ref_endorsement_no,d.status_flag "+
				 " FROM RentalEndorseHeaderEBean d,CounterPaymentEBean c " +
				 " LEFT JOIN d.allotmentOrderVacationVw agent " +
				 " WHERE NVL(UPPER(d.appl_no),' ') LIKE ?1 " +
				 " AND NVL(UPPER(d.ref_endorsement_no),' ') LIKE ?2 " +//Added by Soumita on 27.01.2014 against CR17JAN14_0173
				 " AND NVL(UPPER(TO_CHAR(d.vacation_date,'dd-MM-yyyy')),' ') LIKE ?3 " +
				 " AND NVL(UPPER(TO_CHAR(agent.allotment_order_date,'dd-MM-yyyy')),' ') LIKE ?4 " +
				 " AND NVL(UPPER(agent.agent_nm),' ') LIKE ?5 " +
				 " AND NVL(UPPER(agent.warehouse_type_desc),' ') LIKE ?6 " +
				 " AND NVL(UPPER(agent.plot),' ') LIKE ?7 " +
				 " AND NVL(UPPER(DECODE(d.vacation_status,' ','Occupied','Y','Vacant')),' ') LIKE ?8 " +
				 " AND NVL(UPPER(d.ref_refund_no),' ') LIKE ?9 " +
				 " AND NVL(UPPER(agent.advance_amt),' ') LIKE ?10 " +//Added by Soumita on 30.09.2013
				// " AND NVL(UPPER(c.msg_file_name),' ') LIKE ?11 " +//05-12-2019
				 " AND d.status_flag = 'S'"+
				// " AND d.zone_id LIKE ?12 "+//05-12-2019
				 " AND d.zone_id LIKE ?11 "+//05-12-2019
				 " and c.transaction_dt=(select min(transaction_dt) from CounterPaymentEBean c1 where "+// Added by Soumita as per Issue ID - CR27DEC13_0164
				 " d.ref_endorsement_no=c1.ref_endorsement_no "+// Added by Soumita as per Issue ID - CR27DEC13_0164
				 " and c1.type_of_transaction='E') "+// Added by Soumita as per Issue ID - CR27DEC13_0164
				 //" AND d.appl_no=c.ref_cfs_no "+//Commented by Soumita on 25-10-2013 as per Issue ID - CR25OCT13_0084 
				 " AND d.ref_endorsement_no=c.ref_endorsement_no "+ // Added by Soumita as per Issue ID - CR25OCT13_0084
				 " AND c.type_of_transaction='E' "+
				 " ORDER BY d.created_on DESC ";
		
		Query query = em.createQuery(s);
		
		query.setParameter(1, appl_no.toUpperCase());
		query.setParameter(2, ref_endorsement_no.toUpperCase());//Added by Soumita on 27.01.2014 against CR17JAN14_0173
		query.setParameter(3, vacation_date_s.toUpperCase());
		query.setParameter(4, allotment_order_date.toUpperCase());
		query.setParameter(5, agent_customer_name.toUpperCase());
		query.setParameter(6, category.toUpperCase());
		query.setParameter(7, plot.toUpperCase());
		query.setParameter(8, vacationStatusDesc.toUpperCase());
		query.setParameter(9, ref_refund_no.toUpperCase());
		query.setParameter(10, ref_refund_tot_amt.toUpperCase());//Added by Soumita on 30.09.2013
		//query.setParameter(11, msg_file_name.toUpperCase());//05-12-2019
		//query.setParameter(12, zone);//05-12-2019
		query.setParameter(11, zone);//05-12-2019
		/* Adding Ends : Soumita */
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			RentalEndorseHeaderEBean header=new RentalEndorseHeaderEBean();
			header.setAppl_no(result[0].toString());
			header.setRef_endorsement_no(result[1].toString());//Added by Soumita on 27.01.2014 against CR17JAN14_0173
			header.setVacation_date((Date)result[2]);
			header.setVacation_date_s(ModelUtil.dateYYYYToString((Date)result[2]));
			if(result[3]!=null)
			header.setAllotment_order_date(ModelUtil.dateYYYYToString((Date)result[3]));
			if(result[4]!=null)
			header.setAgent_customer_name(result[4].toString());
			if(result[5]!=null)
				header.setCategory(result[5].toString());
			if(result[6]!=null)
				header.setPlot(result[6].toString());
			if(result[7]!=null)
				header.setVacation_status(result[7].toString());
			if(result[8]!=null)
				header.setRef_refund_no(result[8].toString());
			if(result[9]!=null)
				header.setRef_refund_tot_amt(result[9].toString());//Added by Soumita on 30.09.2013
			if(result[10]!=null)
				header.setMsg_file_name(result[10].toString());
			if(result[11]!=null)
				header.setRef_endorsement_no(result[11].toString());
			if(result[12]!=null)
				header.setStatus_flag(result[12].toString());
			
			newList.add(header);
		}
		
		return newList;
	}
    
	@Override
	public Object lookUpAllotmentOrderNo(Object ob) {
		
		Object[] param=(Object[]) ob;
		
		Query query = em.createQuery("SELECT p "+
									 "FROM AllotmentOrderVacationVwEBean p where p.vacation_on is null"+
									 " AND NVL(DECODE(SUBSTR(p.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
									 " AND p.allotment_order_no NOT IN (SELECT r.appl_no FROM RentalEndorseHeaderEBean r where r.status_flag='S') "+
									 " Order by p.allotment_order_date desc,to_number(substr(p.allotment_order_no,7,4)) desc ,substr(p.allotment_order_no,-2) " );
		query.setParameter(1, param[1].toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public String lookUpAutoAllotmentOrderNo(String[] params) {
		
		String s=" SELECT allotment_order_no,agent_nm,warehouse_type_desc,party_code,TO_CHAR(allotment_order_date,'dd-MM-yyyy'),rent_basis,imp_exp_flag,area,advance_amt,vcn,vessel_no,vessel_name,plot,rent_basis_desc,message_field " +
				 " FROM AllotmentOrderVacationVwEBean p " +
				 " WHERE UPPER(allotment_order_no) LIKE UPPER(:allot) " +
				 " AND p.allotment_order_no NOT IN (SELECT r.appl_no FROM RentalEndorseHeaderEBean r where r.status_flag='S') "+
				 " AND NVL(DECODE(SUBSTR(p.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zoneId "+
				 " ORDER BY p.allotment_order_date desc,to_number(substr(p.allotment_order_no,7,4)) desc ,substr(p.allotment_order_no,-2) ";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	

}
