package model.portOperation.transaction.demandNotePayment;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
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

import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationDetailEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationPK;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class DemandNotePaymentSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class DemandNotePaymentSBean implements DemandNotePaymentSBeanRemote, DemandNotePaymentSBeanLocal {

	@PersistenceContext	EntityManager em;
	@Resource private UserTransaction userTransaction;
	private String zone;
    /**
     * Default constructor. 
     */
    public DemandNotePaymentSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
LicenseRentDemandNoteGenerationEBean licenseDemandEBean = (LicenseRentDemandNoteGenerationEBean) obj;
		
		try{
			userTransaction.begin();
			
			em.merge(licenseDemandEBean);
			em.flush();
			
			/*
			 * Code to generate EDI Messages
			 * ------Start----  
			 */
			if (licenseDemandEBean.getStatus_flag().equals("S")) {
				
				 //The following block of code decides which type of file is to be generated - Start 
				String fileExtn = "";
				
				if(Double.parseDouble(licenseDemandEBean.getRent_amount()) > 0)
				{
					fileExtn = ".crn";
				}
				else if (Double.parseDouble(licenseDemandEBean.getRent_amount()) < 0)
				{
					fileExtn = ".dbn";
				}
				 //The above block - End 
				
				Object[] objt = {licenseDemandEBean.getProcess_id(),licenseDemandEBean.getParty_cd(),licenseDemandEBean.getAllotment_order_no()};
				
				CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
				
				Object retObj = this.returnEDIMsgForDemurrageEndorsement(counterPaymentEBean);
				String msg = retObj.toString();
				String filename = msg.substring(17, 25);
				String dirName = EjbProperties
						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
				String fileName = filename + fileExtn;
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
			/*
			 * Code to generate EDI Messages
			 * ------End----  
			 */

			

			
			userTransaction.commit();			
			//String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
			
			//return new String[] {"success", licenseDemandEBean.getProcess_id()+"#"+dirName};
			return new String[] {"success", licenseDemandEBean.getProcess_id()};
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
			
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			/* Added for Error handling */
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

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		String[] pkValArry=(String[])obj;
		try{
		userTransaction.begin();
		
		LicenseRentDemandNoteGenerationEBean licenseRentDemandNoteEBean = new LicenseRentDemandNoteGenerationEBean();
		licenseRentDemandNoteEBean = em.find(LicenseRentDemandNoteGenerationEBean.class, new LicenseRentDemandNoteGenerationPK(pkValArry[0],pkValArry[1],pkValArry[2]));
		
		ModelUtil.loadData(licenseRentDemandNoteEBean.getDtlBean());
		
		// added by Prosenjit on 09.11.2012 for Details transient.
		if (licenseRentDemandNoteEBean.getDtlBean() != null && licenseRentDemandNoteEBean.getDtlBean().isEmpty()==false) 
		{
			@SuppressWarnings("rawtypes")
			ArrayList dtnDetailList = new ArrayList();
			try {
				dtnDetailList = (ArrayList) ModelUtil
							.getArrayListFromPersistanceBag(
									licenseRentDemandNoteEBean.getDtlBean(), LicenseRentDemandNoteGenerationDetailEBean.class.getName());
			} catch (Exception e) {
					e.printStackTrace();
			}		
					
			// for Party Code-Agent Name.
			for (int i = 0; i < dtnDetailList.size(); i++) {
				LicenseRentDemandNoteGenerationDetailEBean dtlEBean = (LicenseRentDemandNoteGenerationDetailEBean) dtnDetailList.get(i);
				Query query1 = em
							.createQuery("SELECT a.agent_nm  " +
										"FROM  AgentRegistrationEBean a "+
						                 "WHERE a.party_cd=?1 "	);

				query1.setParameter(1, dtlEBean.getParty_code());
						
				@SuppressWarnings("unchecked")
				ArrayList<Object> d1= (ArrayList<Object>) query1.getResultList();
						
				if(d1 != null && !d1.isEmpty())
						dtlEBean.setPartyDesc(d1.get(0).toString());				
				}
		}	
		//end of addition.		
		
		
		String demandNoteId=licenseRentDemandNoteEBean.getProcess_id();
		String demandNoteDate=licenseRentDemandNoteEBean.getAssess_date_s();
		String paymentDate=ModelUtil.dateYYYYToString(new Date());
		String rentAmount="0";
		
		try {
			String sql="SELECT PO_PROCESS_PKG.FUNC_DEMAND_PENALITY('"+demandNoteId+"','"+demandNoteDate+"','"+paymentDate+"') FROM DUAL";
			Query query=em.createNativeQuery(sql);
			@SuppressWarnings("rawtypes")
			ArrayList result=(ArrayList) query.getResultList();
			if(!result.isEmpty())
				rentAmount=result.get(0).toString();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		licenseRentDemandNoteEBean.setPenality_amt(rentAmount);
		
		
		
		
		
		userTransaction.commit();
		return licenseRentDemandNoteEBean;
		}catch (SecurityException e) {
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
	public Object filteredShow(Object obj) {
		String[] ob = (String[])obj;
		
		String processId = "%" + (String)ob[0].toUpperCase() + "%";
		String runDate = "%" + (String)ob[1] + "%";		
		String assessmentDate = "%" + (String)ob[2].toUpperCase() + "%";	
		String allotmentOrderNo = "%" + (String)ob[3].toUpperCase() + "%";
		String partyName = "%" + (String)ob[4] + "%";	
		String totalAmount = "%" + (String)ob[5] + "%";
		String statusFlag = "%" + (String)ob[6].toUpperCase() + "%";
		String demandNoteTypeFlag = "%" + (String)ob[7].toUpperCase() + "%";
		
		String queryStr = this.getQuery("179", "EQL");
					
		/*queryStr += " WHERE NVL(TO_CHAR(dn.process_id),' ') LIKE ?1 "
				+ " AND NVL(TO_CHAR(dn.run_date,'DD-MM-YYYY'),' ') LIKE ?2 "
				+ " AND NVL(TO_CHAR(dn.assessment_date,'DD-MM-YYYY'),' ') LIKE ?3 "
				+ " AND NVL(UPPER(dn.allotment_order_no),' ') LIKE ?4 "
				+ " AND NVL(UPPER(dn.party_name),' ') LIKE ?5 ";*/
		queryStr += " WHERE NVL(UPPER(dn.process_id),' ') LIKE ?1 "
				+ " AND NVL(dn.run_date,' ') LIKE ?2 "
				+ " AND NVL(UPPER(dn.assessment_date),' ') LIKE ?3 "
				+ " AND NVL(UPPER(dn.allotment_order_no),' ') LIKE ?4 "
				+ " AND NVL(UPPER(dn.party_name),' ') LIKE ?5 "
				+ " AND NVL(UPPER(dn.rent_amount),' ') LIKE ?6 "
				+ " AND NVL(UPPER(DECODE(dn.status_flag,'D','Draft','S','Submit')),' ') LIKE ?7 "
				+ " AND NVL(UPPER(DECODE(dn.demand_note_type,'R','Rental Plot','D','Port Transit Area')),' ') LIKE ?8 ";
			
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, processId);
		query.setParameter(2, runDate);
		query.setParameter(3, assessmentDate);
		query.setParameter(4, allotmentOrderNo);
		query.setParameter(5, partyName);
		query.setParameter(6, totalAmount);
		query.setParameter(7, statusFlag);
		query.setParameter(8, demandNoteTypeFlag);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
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
	
	public Object getCounterPaymentEBean(Object[] obj) {
   		// TODO Auto-generated method stub
   		
   		Object ob[] = (Object [])obj;
   		
   		Query query = em
				.createQuery(" SELECT cp " 
						+ " FROM CounterPaymentEBean cp " 
						+ " WHERE cp.type_of_transaction = ?1 " 
						+ " AND cp.ref_cfs_no = ?2 "
						+ " AND cp.ref_assessment_no = ?3 "
						+ " AND cp.ref_cfs_amend_no = ?4 " +
						//" AND cp.created_on = ?5 " +
						" order by cp.transaction_dt desc" );
						
		
   		query.setParameter(1, "A"); 				// Assessment Flag
   		query.setParameter(2, ob[2].toString()); 	// Allotment Order No. in PO_DEMAND_NOTE_DATA
   		query.setParameter(3, ob[0].toString());	// Process Id in PO_DEMAND_NOTE_DATA
   		query.setParameter(4, "0"); 				// CFS Amend No
   		//query.setParameter(5, ModelUtil.stringToDateTimeYYYY(ob[3].toString())); 
   		
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
     	CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}
	
	public Object returnEDIMsgForDemurrageEndorsement(Object obj) {
		// TODO Auto-generated method stub
		CounterPaymentEBean demandNoteAssesmntEBean = (CounterPaymentEBean)obj;
		
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No. Preparation:			
		    Connection conn = ModelUtil.getDSConnection(); 
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				
				/* The following block of code decides which type of file is to be generated - Start */
				String fileType = "";
				
				if(Double.parseDouble(demandNoteAssesmntEBean.getRef_assess_tot_amt()) > 0)
				{
					fileType = "CRN";
				}
				else if (Double.parseDouble(demandNoteAssesmntEBean.getRef_assess_tot_amt()) < 0)
				{
					fileType = "DBN";
				}
				/* The above block of code decides which type of file is to be generated - End */
				
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, fileType);
				String portBankName=(demandNoteAssesmntEBean.getPorts_bank_name()).substring(0,3);
				System.out.println("Output :"+portBankName);
				cs.setString(3, (demandNoteAssesmntEBean.getPorts_bank_name()).substring(0,3));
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
		if(demandNoteAssesmntEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(demandNoteAssesmntEBean.getAgent_customer_id());	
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
			if(demandNoteAssesmntEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(demandNoteAssesmntEBean.getAgent_customer_name());	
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
					if(demandNoteAssesmntEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(demandNoteAssesmntEBean.getBank_account_type());	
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
					if(demandNoteAssesmntEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(demandNoteAssesmntEBean.getBank_ac_no());	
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
					if(demandNoteAssesmntEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(demandNoteAssesmntEBean.getVessel_no());	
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
					if(demandNoteAssesmntEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(demandNoteAssesmntEBean.getVessel_name());	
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
					if(demandNoteAssesmntEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(demandNoteAssesmntEBean.getVcn());	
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
									
					if(demandNoteAssesmntEBean.getRef_assessment_no()==null)
						{
						  assesment_number.append("");
						}
					else {
						assesment_number.append(demandNoteAssesmntEBean.getRef_assessment_no());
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
			
			String assesment_date_s = s1.format(demandNoteAssesmntEBean.getRef_assessment_date());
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
			
			/*int l1 = demandNoteAssesmntEBean.getRef_refund_tot_amt().length();
			int l2 = demandNoteAssesmntEBean.getRef_refund_tot_amt().trim().length();
			
			System.out.println("before trim-"+l1+"; after trim-"+l2);*/
			//String str = demurrageEndorsEBean.getRef_refund_tot_amt().substring(1, demurrageEndorsEBean.getRef_refund_tot_amt().length()-1);
			
			double amt = Double.parseDouble(demandNoteAssesmntEBean.getRef_assess_tot_amt());
			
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

	}
	
	private String getQuery(String queryId,String queryType)
	{
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}

	@Override
	public void setZone(Object ob) {
		// TODO Auto-generated method stub
		this.zone=ob.toString();
	}
}
