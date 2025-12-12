package model.portOperation.transaction.allotmentOrderGeneration;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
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

import model.portOperation.transaction.rentRequisition.RentRequisitionEBean;
import model.portOperation.transaction.rentRequisition.RentRequisitionPK;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class AllotmentOrderGenerationSBean implements AllotmentOrderGenerationSBeanRemote,AllotmentOrderGenerationSBeanLocal {

	@PersistenceContext 	
	EntityManager em;
	@Resource private UserTransaction userTransaction;
	public AllotmentOrderGenerationSBean() {
		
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
		CounterPaymentEBean counterPaymentEBean=new CounterPaymentEBean();
		if(resultList.size() > 0)
			counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		08-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a particular record
   	*
   	********************************************************************/	
   	
	@Override
	public Object add(Object obj) {

		RentRequisitionEBean rentRequisitionEBean = (RentRequisitionEBean) obj;
		Connection conn = null;
		CallableStatement cs = null;	
			try {
				userTransaction.begin();
//				String rentReqDocumentNo = ModelUtil.getMaxValPK("PO_T_RENT_REQ_TR","rent_req_document_no","RR/",10);
				String rentReqAmndNo = ModelUtil.getMaxValPK("PO_T_RENT_REQ_TR","rent_req_amend_no","",3);
				rentRequisitionEBean.setCaution_deposit_opbal(rentRequisitionEBean.getAdvance_amount());// AS REQUIRED BY SUBHABRATA DA @17/05/2013
				
				/* Commented by Soumita on 24.06.2013 as instructed by Subhabrata Da */
				/*if(rentRequisitionEBean.getRent_basis().equals("W"))
				{
					double rate = (Double.parseDouble(rentRequisitionEBean.getRate()));
				//int opBal = (Integer.parseInt(rentRequisitionEBean.getQuantity()))*(Integer.parseInt(rentRequisitionEBean.getRate()))*(Integer.parseInt(rentRequisitionEBean.getW_val()));
					double opBal = (Double.parseDouble(rentRequisitionEBean.getQuantity()))*rate*(Double.parseDouble(rentRequisitionEBean.getW_val()));
				String cautionOpBal = Double.toString(opBal);
				rentRequisitionEBean.setCaution_deposit_opbal(cautionOpBal);
				}*/
				/* Commenting Ends: Soumita */
				
				/* New calculation added by Soumita on 24.06.2013 as instructed by Subhabrata Da */
				/*double rate = (Double.parseDouble(rentRequisitionEBean.getRate()));
				double opBal = (Double.parseDouble(rentRequisitionEBean.getQuantity()))*rate*(Double.parseDouble(rentRequisitionEBean.getMulti_fact()));
				String cautionOpBal = Double.toString(opBal);
				rentRequisitionEBean.setCaution_deposit_opbal(cautionOpBal);*/
				/* Adding Ends : Soumita */
				
				/* Added By Soumita on 26.06.2013 as per new modifications instructed by Subhabrata da */
				if(rentRequisitionEBean.getGround_category().equals("WAREHOUSE")&& !rentRequisitionEBean.getBay_from().equals(null))
				{
					int no_of_bay = 0;
					int length = 0;
					int breadth = 0;
					int area = 0;
					if(rentRequisitionEBean.getBay_to() != null && rentRequisitionEBean.getBay_from() != null){
						if(!rentRequisitionEBean.getBay_to().equals("") && !rentRequisitionEBean.getBay_from().equals("")){
							no_of_bay = (Integer.parseInt(rentRequisitionEBean.getBay_to()) - Integer.parseInt(rentRequisitionEBean.getBay_from())) + 1;
						}
					}
					if(rentRequisitionEBean.getUnit_length() != null){
						if(!rentRequisitionEBean.getUnit_length().equals("")){
							length = no_of_bay * Integer.parseInt(rentRequisitionEBean.getUnit_length());
						}
					}
					if(rentRequisitionEBean.getUnit_width() != null){
						if(!rentRequisitionEBean.getUnit_width().equals("")){
							breadth = 2 * Integer.parseInt(rentRequisitionEBean.getUnit_width());
							area = length * breadth;
						}
					}
					
					rentRequisitionEBean.setQuantity(String.valueOf(area));
				}
				/* Adding Ends : Soumita */
				
//				rentRequisitionEBean.setRent_req_document_no(rentReqDocumentNo);
				rentRequisitionEBean.setRent_req_amend_no(Integer.toString(Integer.parseInt(rentReqAmndNo)));
				
				String allotOrderNo = this.getKey(rentRequisitionEBean.getLocation_code(),rentRequisitionEBean.getZone_id());
				rentRequisitionEBean.setAllotment_order_no(allotOrderNo);
				
				rentRequisitionEBean.setApproval_rejection_flag("N");
				rentRequisitionEBean.setVacation_flag("N");
				rentRequisitionEBean.setStatus_flag("A");
				
//				em.persist(rentRequisitionEBean);
				em.merge(rentRequisitionEBean);
				em.flush();
				
				userTransaction.commit();	
				
				conn = ModelUtil.getDSConnection();
				cs = conn.prepareCall("{call PO_PROCESS_PKG.proc_populate_rental_allotment(?)}");
				cs.setString(1, rentRequisitionEBean.getAllotment_order_no());
				cs.execute();
				cs.close();
				conn.close();
				
			if (rentRequisitionEBean.getPayment_mode().equalsIgnoreCase("E")) 
			{
				/* EDI Message Generation has been commented on 26.01.2013
				 * by Prosenjit, as instructed by Subhabrata da.
				 */
				//un commented by Priyanka, as instructed by Subhabrata da.
				Object[] objt = { rentRequisitionEBean.getAllotment_order_no() };
				CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this
						.getCounterPaymentEBean(objt);
				Object retObj = this
						.returnEDIMsgForAllotmentOrder(counterPaymentEBean);
				String msg = retObj.toString();
				String filename = msg.substring(17, 25);
//				String dirName = EjbProperties
//						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR); //Priyanka commented for resolving bug
				String dirName = EjbProperties
						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR); //Priyanka added for resolving bug
				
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
			}
			
			return new String[] { "success",rentRequisitionEBean.getRent_req_document_no(),rentRequisitionEBean.getAllotment_order_no()};
		} catch (Exception e) {
			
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
	* Method Name:			getKey
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getKey(String location_code,String zone) 
		{
			Query q=em.createNativeQuery("SELECT PO_PROCESS_PKG.PO_GET_ALLOTMENT_NO('"+location_code+"','"+zone+"') FROM DUAL");
			
			ArrayList<Object> resultList = (ArrayList<Object>) q.getResultList();
			
			if(resultList.get(0)!=null)
			{
			return resultList.get(0).toString();
			}
			else 
				return null;
			
		}// End of Method.

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		
		RentRequisitionEBean rentRequisitionEBean = (RentRequisitionEBean) obj;
		
		try {
			userTransaction.begin();
			//Records of Header Tab will be modified into DB
			String docNumber = rentRequisitionEBean.getRent_req_document_no();
			String ammendmentNumber = rentRequisitionEBean.getRent_req_amend_no();
//			String allotOrderNo = this.getKey();
//			
//			if(rentRequisitionEBean.getAllotment_order_no().equals("") && rentRequisitionEBean.getAllotment_order_no() != null) {
//				rentRequisitionEBean.setAllotment_order_no(allotOrderNo);
//			} by Priyanka, as instructed by Subhabrata da.
			
			rentRequisitionEBean.setApproval_rejection_flag("N");
			rentRequisitionEBean.setVacation_flag("N");
			rentRequisitionEBean.setStatus_flag("A");   	//After Status Will Be Approved Automatically
			
			/** Line added by prosenjit on 25.01.2013 **/
			if(rentRequisitionEBean.getPayment_mode().equalsIgnoreCase("E")){
					rentRequisitionEBean.setDd_chq_csh_flag(null);
			}
			/** End of Addition **/
			
			/*String allotOrder = ModelUtil.getMaxValPK("PO_TH_DLYSUM_PCS","ALLOTMENT_ORDER_NO","ALTORD",10);
			rentRequisitionEBean.setAllotment_order_no(allotOrder);*/
			
			@SuppressWarnings("rawtypes")
			ArrayList detailList = (ArrayList)rentRequisitionEBean.getAllotOrderGenEBean();
			
			if(detailList != null) {
				int maxAllotOrderDtlNo = getMaxAllotOrderDtlNo(docNumber,ammendmentNumber);
				
				for(int ctr = 0;detailList !=null && ctr < detailList.size();ctr++)
				{
					AllotmentOrderGenerationEBean detailEBean = (AllotmentOrderGenerationEBean) detailList.get(ctr);
					if((detailEBean.getRent_req_document_no() == null || detailEBean.getRent_req_document_no().equals(""))
							&& (detailEBean.getRent_req_amend_no() == null || detailEBean.getRent_req_amend_no().equals("")))
					{					
						detailEBean.setRent_req_document_no(docNumber);
						detailEBean.setRent_req_amend_no(ammendmentNumber);
						detailEBean.setAllot_order_dtl_no(Integer.toString((++maxAllotOrderDtlNo)));					
					}
				}// end of for loop.
			}// end of if block.
			
			em.merge(rentRequisitionEBean);
			em.flush();
			userTransaction.commit();
			
			/* EDI Message Generation has been commented on 26.01.2013
			 * by Prosenjit, as instructed by Subhabrata da.
			 */
			
//			if (rentRequisitionEBean.getStatus_flag().equals("A")) {
//				
//				Object[] objt = {rentRequisitionEBean.getAllotment_order_no()};
//				CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
//				Object retObj = this.returnEDIMsgForAllotmentOrder(counterPaymentEBean);
//				String msg = retObj.toString();
//				String filename = msg.substring(17, 25);
//				String dirName = EjbProperties
//						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//				String fileName = filename + ".dbn";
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
//			}
		
			return new String[] { "success",rentRequisitionEBean.getRent_req_document_no()};
		} catch (Exception e) {
			
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	/*********************************************************************
   	*
   	* Method Name:			returnEDIMsgForAllotmentOrder
   	* Date of Creation:		10-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
   	
	@SuppressWarnings("unused")
	private Object returnEDIMsgForAllotmentOrder(Object obj) {
		// TODO Auto-generated method stub
		CounterPaymentEBean rentEBean = (CounterPaymentEBean)obj;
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
//				String portBankName=(rentEBean.getPorts_bank_name()).substring(0,3);
				String bankName=(rentEBean.getBank_name()).substring(0,3);
				System.out.println("Output :"+bankName);
//				System.out.println("Output :"+portBankName);
//				cs.setString(3, (rentEBean.getPorts_bank_name()).substring(0,3));
				cs.setString(3, (rentEBean.getBank_name()).substring(0,3));
				cs.execute();			
				srl = cs.getString(1);
// Priyanka Commented
//				ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,REF_NO,SENT_OUT) VALUES (?,?,?)");
//				ps.setString(1,srl);
//				ps.setString(2,rentEBean.getRef_cfs_no()); //Priyanka added
//				ps.setDate(3,new java.sql.Date(new java.util.Date().getTime()));
//				ps.execute();
				
// Priyanka Added : STARTS
				ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,REF_NO,SENT_OUT,FILE_NAME,AGENT_NAME,ACCOUNT_TYPE,ACCOUNT_NO,VESSEL_NO,VESSEL_NAME) VALUES (?,?,?,?,?,?,?,?,?)");
				ps.setString(1,srl);
				ps.setString(2, rentEBean.getRef_cfs_no());
		 		ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
		 		ps.setString(4, srl.substring(17,25)+".dbn");
		 		ps.setString(5,rentEBean.getAgent_customer_name());
		 		ps.setString(6, rentEBean.getBank_account_type());
		 		ps.setString(7, rentEBean.getBank_ac_no());
		 		ps.setString(8, rentEBean.getVessel_no());
		 		ps.setString(9, rentEBean.getVessel_name());
				
				ps.execute();
				
// Priyanka Added : ENDS				
			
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
		if(rentEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(rentEBean.getAgent_customer_id());	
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
			if(rentEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(rentEBean.getAgent_customer_name());	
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
					if(rentEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(rentEBean.getBank_account_type());	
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
					if(rentEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(rentEBean.getBank_ac_no());	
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
					if(rentEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(rentEBean.getVessel_no());	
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
					if(rentEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(rentEBean.getVessel_name());	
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
					if(rentEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(rentEBean.getVcn());	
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
									
					if(rentEBean.getRef_assessment_no()==null)
						{
						  assesment_number.append("");
						}
					else {
						assesment_number.append(rentEBean.getRef_assessment_no());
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
			String assesment_date_s = s1.format(rentEBean.getRef_assessment_date());
				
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
			amount.append(rentEBean.getRef_assess_tot_amt());
			int amount_length = amount.length();
			if(amount.toString().equals("null"))
			{
				for(int i=0;i<(14);i++){
					amountBuff.append("0");
			}
			}
				else{
			if(amount.length()>14)
			{
				amount.subSequence(0,13);
			}else{
				for(int i=0;i<(14-amount_length);i++){
					amountBuff.append("0");
				}
			}
					
			amountBuff.append(amount);
				}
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
	}
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		try 
		{
			userTransaction.begin();
			if(((String[])obj).length == 2)
			{
				RentRequisitionEBean rentRequisitionEBean = em.find(RentRequisitionEBean.class, new RentRequisitionPK(((String[])obj)[0],((String[])obj)[1]));
				if(rentRequisitionEBean != null)
				{
				  em.remove(rentRequisitionEBean);
				}
			}
			else if(((String[])obj).length == 4)
			{
				String detailBeanName = ((String[])obj)[3];
								
				if(detailBeanName.equals("AllotmentOrderGenerationEBean"))
				{
					AllotmentOrderGenerationEBean allotmentOrderGenEBean = em.find(AllotmentOrderGenerationEBean.class,new AllotmentOrderGenerationPK(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
	  				if(allotmentOrderGenEBean != null)
	  				{
	  					em.remove(allotmentOrderGenEBean);
	  				}
				}
			}// end of outer most if-else block.
			
			userTransaction.commit();
			return new String[] { "success"};
		} 
		catch (Exception e) 
		{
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
		}// end of try-catch block;
		//return null;
	}
	
	/**********************************************************************
	*
	* Method Name:			getMaxAllotOrderDtlNo
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
	*
	*********************************************************************/	
	
    private int getMaxAllotOrderDtlNo(String docNo, String ammendmentNo)
    {
    	Query query = em
		.createQuery("SELECT max(al.allot_order_dtl_no) "
					+ " FROM AllotmentOrderGenerationEBean al "
					+ " where al.rent_req_document_no LIKE ?1 "
					+ " and al.rent_req_amend_no LIKE ?2 ");
    	
		query.setParameter(1, docNo);
		query.setParameter(2, ammendmentNo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		if(resultList.get(0) == null)
		{
			return (0);
		}
		else
		{
			return Integer.parseInt((String) resultList.get(0));
		}
    }
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		RentRequisitionEBean rentRequisitionEBean = new RentRequisitionEBean();
		/*String strObj = (String)obj;
		String[] pkValArry = strObj.split(",");*/
	try {
		userTransaction.begin();
		String[] pkValArry=(String[])obj;
		rentRequisitionEBean = em.find(RentRequisitionEBean.class,new RentRequisitionPK(pkValArry[0],pkValArry[1]));
		
		/* Added by Soumita on 26.06.2013 for openCoveredFlag transient field */
		Query query = em
				.createQuery("SELECT r.open_covered  " +
							"FROM  RentRequisitionViewForAllotmentEBean r "+
			                 "WHERE r.request_no=?1 "	);

		query.setParameter(1, rentRequisitionEBean.getRent_req_document_no());
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> openClose= (ArrayList<Object>) query.getResultList();
		rentRequisitionEBean.setOpenClosedFlagDesc(openClose.get(0).toString());
		/* Adding Ends : Soumita */
		
		ModelUtil.loadData(rentRequisitionEBean.getAllotOrderGenEBean());
		userTransaction.commit();
		return rentRequisitionEBean;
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
	
	/*******************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShow(Object obj) {
		
		String[] ob = (String[])obj;
		
		String allotmentNO = "%" + (String)ob[0] + "%";	
		String allotmentDt = "%" + (String)ob[1].toUpperCase() + "%";
		String agent = "%" + (String)ob[2].toUpperCase() + "%";
		String plotNO = "%" + (String)ob[3].toUpperCase() + "%";
		String area= "%" + (String)ob[4] + "%";
		String advAmount = "%" + (String)ob[5].toUpperCase() + "%";
		String payRefNo = "%" + (String)ob[6].toUpperCase() + "%";
		String payRefDt = "%" + (String)ob[7].toUpperCase() + "%";
		
		String zone = (String)ob[9];

		String q = " SELECT r.allotment_order_no,to_char(r.allotment_order_date,'dd-mm-rrrr') as allotment_order_date_s,a.agent_nm,gr.warehouse_desc, "
				+" r.quantity,r.caution_deposit_opbal,r.instrument_no,to_char(r.instrument_date,'dd-mm-rrrr') as instrument_date_s,r.rent_req_amend_no,r.rent_req_document_no " 
				+ " FROM RentRequisitionEBean r,GroundAllotmentViewEBean gr,AgentRegistrationEBean a "
				+ " WHERE NVL(UPPER(r.allotment_order_no),' ') LIKE ?1"
				+ " AND NVL(TO_CHAR(r.allotment_order_date,'DD-MM-YYYY'),' ') LIKE ?2 "
				+ " AND NVL(UPPER(a.agent_nm),' ') LIKE ?3"
				+ " AND NVL(UPPER(gr.warehouse_desc),' ') LIKE ?4 "
				+ " AND NVL(UPPER(r.quantity),' ') LIKE ?5 "
				+ " AND NVL(UPPER(r.caution_deposit_opbal),' ') LIKE ?6 "
				+ " AND NVL(UPPER(r.instrument_no),' ') LIKE ?7 "
				+ " AND NVL(TO_CHAR(r.instrument_date,'DD-MM-YYYY'),' ') LIKE ?8 " 
				+ " AND r.zone_id LIKE ?9 "
				+ " AND r.position_id= gr.position_id "
				+ " AND r.party_code = a.party_cd "
				+ " ORDER BY r.created_on DESC ";
			
		System.out.println("query: "+q);
		Query query = em.createQuery(q);
		
		query.setParameter(1, allotmentNO);
		query.setParameter(2, allotmentDt);
		query.setParameter(3, agent);
		query.setParameter(4, plotNO);
		query.setParameter(5, area);
		query.setParameter(6, advAmount);
		query.setParameter(7, payRefNo);
		query.setParameter(8, payRefDt);
		query.setParameter(9, zone);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<RentRequisitionEBean> newList = new ArrayList<RentRequisitionEBean>();	
		
		System.out.println(resultList);
		
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
			Object[] result=(Object[])resultList.get(i);
			RentRequisitionEBean bean =new RentRequisitionEBean();
			
			if(result[0]==null)
				bean.setAllotment_order_no("");
			else
			   bean.setAllotment_order_no(result[0].toString());
			
			if(result[1]==null)
				bean.setAllotment_order_date_s("");
			else
			bean.setAllotment_order_date_s(result[1].toString());
			
			if(result[2]==null)
				bean.setAgent_name("");
			else
			bean.setAgent_name(result[2].toString());
			
			if(result[3]==null)
				bean.setGroundLocDesc("");
			else
			bean.setGroundLocDesc(result[3].toString());
			
			if(result[4]==null)
				bean.setQuantity("");
			else
			bean.setQuantity(result[4].toString());
			
			if(result[5]==null)
				bean.setCaution_deposit_opbal("");
			else
			bean.setCaution_deposit_opbal(result[5].toString());
			
			if(result[6]==null)
				bean.setInstrument_no("");
			else
			bean.setInstrument_no(result[6].toString());
			
			if(result[7]==null)
				bean.setInstrument_date_s("");
			else
			bean.setInstrument_date_s(result[7].toString());
			
			if(result[8]==null)
				bean.setRent_req_amend_no("");
			else
			bean.setRent_req_amend_no(result[8].toString());
			
			if(result[9]==null)
				bean.setRent_req_document_no("");
			else
			bean.setRent_req_document_no(result[9].toString());
			
			newList.add(bean);
		}

		return newList;
	}	
		

	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getQuery(String queryId,String queryType)
	{
	try {
		userTransaction.begin();
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				query = rs1.getString(1);
			}
			rs1.close();
			stmt1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		userTransaction.commit();
		return query;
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
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			getKey
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getKey()
	{
//		Connection conn = ModelUtil.getDSConnection();
//		PreparedStatement pstmt = null;
//		String sql = "SELECT PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_T_RENT_REQ_TR','AO') FROM DUAL";
//		//String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
//		String query="";
//		try 
//		{
//			pstmt = conn.prepareStatement(sql);
//		} 
//		catch (SQLException e1) 
//		{
//			e1.printStackTrace();
//		}
//		try 
//		{
//			Statement stmt1 = conn.createStatement();
//
//			ResultSet rs1 = pstmt.executeQuery(sql);
//			while(rs1!=null && rs1.next()){
//				query = rs1.getString(1);
//			}
//			rs1.close();
//			stmt1.close();
//		} 
//		catch (SQLException e) 
//		{
//			e.printStackTrace();
//		}
//		try 
//		{
//			conn.close();
//		} 
//		catch (SQLException e) 
//		{
//			e.printStackTrace();
//		}
//		
//		return query;
		
		return null;
	
	}// End of Method.
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		
//		String s="SELECT r FROM RentRequisitionEBean v ORDER BY v.created_on DESC";
//		Query query = em.createQuery(s);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		return null;
	}
	
	//Rent Requisition Look Up
	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpParty(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("74", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpService(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("75", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpCargoType(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("78", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpCargo(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("77", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocMaster
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpLocMaster(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("79", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUom
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpUom(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("76", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	//Allotment Order Generation Lookup
	
	/*********************************************************************
	*
	* Method Name:			lookUpPosition
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpPosition(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("103", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUomDetail
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpUomDetail(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("104", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	// Priyanka Added as per instruction of subhabrata da @ 23.03.2013 : starts //	
	/*********************************************************************
	*
	* Method Name:			lookupReqNo
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupReqNo(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] param=(Object[]) obj;
		
		Query query = em.createQuery(" SELECT reqNo FROM RentRequisitionViewForAllotmentEBean reqNo "+
									 " WHERE NVL(DECODE(SUBSTR(reqNo.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
									 " AND reqNo.request_no IN (SELECT vw.request_no "+ 
																" FROM RentRequisitionEBean r,RentRequisitionViewForAllotmentEBean vw "+
																" WHERE r.rent_req_document_no=vw.request_no "+
																" AND r.status_flag!='A')");
		query.setParameter(1, param[1].toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	// Priyanka Added as per instruction of subhabrata da @ 28.03.2013 : ends //
		@Override
		public String lookupAutoReqNo(String[] params){
		
			String s= " SELECT reqNo.request_no,reqNo.requested_area,reqNo.party_name,reqNo.land_type,reqNo.min_rate,reqNo.rate_uom,reqNo.rent_basis_desc,reqNo.vessel_no,reqNo.vessel_name,reqNo.cargo_cd_desc,reqNo.open_covered," +
					" reqNo.rent_basis,to_char(reqNo.application_date,'dd-mm-rrrr'),reqNo.rent_start_date," +
					" reqNo.party_code,reqNo.cargo_code," +
					" reqNo.land_type_code,reqNo.open_covered,reqNo.rent_basis,reqNo.vcn,reqNo.agent_category,reqNo.multi_fact " +
					" FROM RentRequisitionViewForAllotmentEBean reqNo "+
					" where NVL(DECODE(SUBSTR(reqNo.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zone"+
				 	" AND reqNo.request_no IN (SELECT vw.request_no "+ 
					" FROM RentRequisitionEBean r,RentRequisitionViewForAllotmentEBean vw "+
					"WHERE UPPER(request_no) LIKE UPPER(:request_no) "+
					" AND r.rent_req_document_no=vw.request_no "+
					" AND r.status_flag!='A')" ;
			
			return ModelUtil.getAutoCompleteLOV(em,s,params);	
		}
	
	/*********************************************************************
	*
	* Method Name:			lookupPlotNo
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupPlotNo(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em.createQuery("SELECT plotNo FROM GroundAllotmentViewEBean plotNo WHERE plotNo.warehouse_type=?1 " );
		query.setParameter(1, obj.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	// Priyanka Added as per instruction of subhabrata da @ 23.03.2013 : ends //
	@Override
	public String lookupAutoPlotNo(String[] params){
		
		String x="SELECT plotNo FROM GroundAllotmentViewEBean plotNo WHERE plotNo.warehouse_type=?1 AND UPPER(plotNo.warehouse_desc) like UPPER(:warehouse_desc)";
		
		
		String s=   "SELECT warehouse_desc,total_area,warehouse_id,advance_amt_rate,ground_category," +
					"warehouse_type,warehouse_type_desc,w_val,m_val,position_id,unit_length,unit_width,max_bay,total_area,rate,rate_uom "+
					"FROM GroundAllotmentViewEBean g "+
					"WHERE UPPER(warehouse_desc) LIKE UPPER(:warehouse_desc) "+
					"AND g.warehouse_type=:location_code ";	
		
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	
}
