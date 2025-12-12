package model.containerOperations.transaction.containerDemandNote;

import java.awt.Cursor;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.naming.InitialContext;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.sql.DataSource;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;


/**
 * Session Bean implementation class DemandNoteSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class ContainerDemandNoteSBean implements ContainerDemandNoteSBeanRemote, ContainerDemandNoteSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    public ContainerDemandNoteSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
    
    @SuppressWarnings("unchecked")
	@Override
	public Object add(Object obj) {

    	try 
		{
			userTransaction.begin();
			
    	Object[] ob=(Object[])obj;
    	
    	/*ContainerDemandNoteHdrDummyEBean dummy = null;
		try {
			dummy = new ContainerDemandNoteHdrDummyEBean();
			
			Query queryForTotCont = em.createQuery (" select count(p.chit_no) "+
					" from PortInContStatusEBean p " +
					" where to_date(in_date,'dd/mm/rrrr') <= to_date(?1,'dd/mm/rrrr') "+
					" or to_date(out_date,'dd/mm/rrrr') >= to_date(?1,'dd/mm/rrrr') " +
					" and p.party_cd is not null " +
					" and p.chit_no || '-' || ?2 not in (select d.demand_note_rent_id  from ContainerDemandNoteDtlEBean d) ");
			
			queryForTotCont.setParameter(1, ob[0].toString());
			queryForTotCont.setParameter(2, ob[1].toString());
			
			ArrayList<Object> resultListForContNo = (ArrayList<Object>) queryForTotCont.getResultList();
			if(resultListForContNo != null || !resultListForContNo.isEmpty())
				{
					Object ob1=(Object)resultListForContNo.get(0);
					if(ob1!=null)
					{
						dummy.setTotalNoOfCont(ob1.toString());
					}
				}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/ //--commented off by Nivedita on 27March2014

	/*	Query query = em.createQuery ("select p "+
									" from PortInContStatusEBean p "+
									" where p.party_cd is null ");
									
		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		resultList = new ArrayList<Object>();*/ //--commented off by Nivedita on 27March2014
		
		userTransaction.commit();
		
		//return new Object[]{dummy,resultList};//--commented off by Nivedita on 27March2014
		return null;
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
			return new String[] { "err", eMsg };
		}
		
	}
    
    /*********************************************************************
	*
	* Method Name:			process
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    @Override
public Object process(Object obj) {
    	
    	String params[]=(String[]) obj;
    	Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		try {
			userTransaction.setTransactionTimeout(15000);
			userTransaction.begin();
			
			cs = conn.prepareCall("{call CT_PROCESS_PKG.CT_DEMAND_NOTE_GEN(?,?)}");//CT_PROCESS_PKG.CT_DEMAND_NOTE_GEN(f_str varchar2,f_userid varchar2)
	
			cs.setString(1, params[0]);
			cs.setString(2, params[2]);
			
			
			cs.execute();
			cs.close();
			conn.close();
			
			em.flush();
			
			String hdrQuery=" SELECT c FROM ContainerDemandNoteHdrEBean c where c.process_id = '" + params[0] + "'";
			Query query = em.createQuery(hdrQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
//EDI Starts
			
			try {
				for(int i=0;resultList != null && i<resultList.size();i++)
				{
					ContainerDemandNoteHdrEBean hdr=(ContainerDemandNoteHdrEBean) resultList.get(i);
					if(hdr.getPayment_mode()==null)
					{
						Object retObj = this.getEDIMsgForContainerDemandNote(hdr);
						
						String msg = retObj.toString();

						String filename = msg.substring(17,25);
//				System.out.println("filename ::"+filename);
//				System.out.println("THE VALUE IS :"+msg);
						
					String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);  
					Object obArry[] = {hdr.getDemand_note_id()};
					
					@SuppressWarnings("unused")
					CounterPaymentEBean counterPaymentEBean= (CounterPaymentEBean)this.getCounterPaymentEBean(obArry);
					
					String fileExtn = ".dbn";
					
//					if(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) > 0)
//					{
//						fileExtn = ".crn";
//					}
//					else if (Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) < 0)
//					{
//						fileExtn = ".dbn";
//					}
					/* The above block of code decides which type of file is to be generated - End */
					
//				String fileName = filename+".dbn"; 
					
					String fileName = filename + fileExtn; 
					
					//String fileName = filename+".dbn"; 
						File dir = new File (dirName);
						if(dir.exists())
						{
							System.out.println("Directory already exists"); 
								
						}else{
							System.out.println("New Directory creation"); 
							dir.mkdirs();
						}
						 
						File actualFile = new File (dir, fileName);
						if(actualFile.createNewFile())
							System.out.println("File is created");
					 						
						try
						{
							BufferedWriter out = new BufferedWriter(new FileWriter(actualFile));
							String outText = msg.toString();
							out.write(outText);
							out.close();
						}
						catch (IOException e)
						{
							e.printStackTrace();
						}
					}
					
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
//EDI Ends
			
////////// adding Payment Mode ='E' after EDI:Starts //////////
					String updateQuery="UPDATE ContainerDemandNoteHdrEBean set payment_mode='E' ";
					em.createQuery(updateQuery).executeUpdate();
////////// adding Payment Mode ='E' after EDI:Ends //////////	
			userTransaction.commit();
			
			return resultList;
			

		} catch (Exception ex) {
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
			try {
				cs.close();
				conn.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			
			String eMsg=getErrorOracle(ex);
			if(eMsg==null)
				eMsg=ex.getMessage();
			return new String[] { "err", eMsg };
			}
		
		} 

    	
	/*********************************************************************
   	*
   	* Method Name:			getEDIMsgForContainerDemandNote
   	* Date of Creation:		29-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve an EDI Message
   	*
   	********************************************************************/	
   	
	private Object getEDIMsgForContainerDemandNote(Object obj) {
		// TODO Auto-generated method stub
		
		ContainerDemandNoteHdrEBean hdr=(ContainerDemandNoteHdrEBean) obj;
		
		Object obArry[] = {hdr.getDemand_note_id()};
		
		CounterPaymentEBean counterPaymentEBean= (CounterPaymentEBean)this.getCounterPaymentEBean(obArry);
		
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation: InvoiceModeTransferEBean
		
		String msgNo = "";

		Query query =
				em.createNativeQuery(" SELECT EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?1,?2) FROM DUAL ");		
			
		query.setParameter(1, "DBN");
		query.setParameter(2, counterPaymentEBean.getPorts_bank_name().substring(0, 3));
			
		@SuppressWarnings("unchecked")
	   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		msgNo = resultList.get(0).toString();
			
			
		Query insertQuery =
			em.createNativeQuery(" INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,SENT_OUT,REF_NO) " 
							+ " VALUES (?1,?2,?3) ");		
				
		insertQuery.setParameter(1, msgNo);
		insertQuery.setParameter(2, new Date());
		insertQuery.setParameter(3, counterPaymentEBean.getTransaction_no());
					
		insertQuery.executeUpdate();
		
		
		StringBuffer message_number=new StringBuffer();
		
		message_number.append(msgNo);
		
		int message_number_length =message_number.length();
		
		System.out.println("LENGTH :"+message_number_length);
		
		if(message_number.length() > 26)
		{
			message_number.subSequence(0,25);
		}else{
			for(int i = 0;i < (26-message_number_length); i++)
			{
				message_number.append(" ");
			}
		}
		finalValueString.append(message_number);
		/* finalValueString <- message_number 
		 * finalValueString Length = 26 */
		// End of Message No Preparation:
		
		// Start of Agent Code Preparation:	
		
		StringBuffer agent_cd = new StringBuffer();
		if(counterPaymentEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(counterPaymentEBean.getAgent_customer_id());	
		}
				
		int agent_cd_length = agent_cd.length();
		if(agent_cd.length() > 15)
		{
			agent_cd.subSequence(0,14);
		}else{
			for(int i=0; i < (15-agent_cd_length); i++)
			{
				agent_cd.append(" ");
			}
		}
		finalValueString.append(agent_cd); 
		/* finalValueString <- message_number + agent_cd
		 * finalValueString Length = 26 + 15 = 41 */
		
		// End of Agent Code Preparation:
		
		// Start of Agent Name Preparation:
		StringBuffer agent_name = new StringBuffer();
		if(counterPaymentEBean.getAgent_customer_name() == null){
			agent_name.append("");
		}else{
			agent_name.append(counterPaymentEBean.getAgent_customer_name());	
		}
		
		int agent_name_length = agent_name.length();
		if(agent_name.length()>50)
		{
			agent_name.subSequence(0,49);
		}else{
			for(int i = 0; i < (50-agent_name_length); i++)
			{
				agent_name.append(" ");
			}
		}
		finalValueString.append(agent_name);
		/* finalValueString <- message_number + agent_cd + agent_name
		 * finalValueString Length = 41 + 50 = 91 */
		
		// End of Agent Name Preparation:
		
		// Start of Account Type Preparation:
		StringBuffer account_type=new StringBuffer();

		if(counterPaymentEBean.getBank_account_type() == null){
			account_type.append("");
		}else{
			account_type.append(counterPaymentEBean.getBank_account_type());	
		}

		int account_type_length = account_type.length();
		if(account_type.length() > 3)
		{
			account_type.subSequence(0,2);
		}else{
			for(int i = 0;i  < (3-account_type_length);i++){
				account_type.append(" ");
			}
		}
		finalValueString.append(account_type);
		/* finalValueString <- message_number + agent_cd + agent_name
		 * finalValueString Length = 91 + 3 = 94 */
		
		// End of Account Type Preparation:
		
		// Start of Account Number Preparation:	
		StringBuffer account_no = new StringBuffer();
		if(counterPaymentEBean.getBank_ac_no() == null){
			account_no.append("");
		}else{
			account_no.append(counterPaymentEBean.getBank_ac_no());	
		}
		
		int account_no_length = account_no.length();
		if(account_no.length() > 15)
		{
			account_no.subSequence(0,14);
		}else{
			for(int i = 0; i < (15-account_no_length); i++)
			{
				account_no.append(" ");
			}
		}
		finalValueString.append(account_no);
		/* finalValueString <- message_number + agent_cd + agent_name + account_no
		 * finalValueString Length = 94 + 15 = 109 */
		
		// End of Account Number Preparation:
		
		// Start of Service Type Preparation:
		StringBuffer service_type=new StringBuffer();

		if(counterPaymentEBean.getServiceType() == null){
			service_type.append("");
		}else{
			service_type.append(counterPaymentEBean.getServiceType());	
		}
		
		int service_type_length = service_type.length();
		if(service_type.length() > 5)
		{
			service_type.subSequence(0,4);
		}else{
			for(int i=0;i<(5-service_type_length);i++){
				service_type.append(" ");
			}
		}
		finalValueString.append(service_type);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type
		 * finalValueString Length = 109 + 5 = 114 */
		
		// End of Service Type Preparation:
		
		   
		// Start of Vessel Number Preparation:
		
		StringBuffer vessel_no=new StringBuffer();
		if(counterPaymentEBean.getVessel_no()==null){
			vessel_no.append("");
		}else{
			vessel_no.append(counterPaymentEBean.getVessel_no());	
		}
		
		int vessel_no_length = vessel_no.length();
		if(vessel_no.length() > 15)
		{
			vessel_no.subSequence(0,14);
		}else{
			for(int i = 0; i < (15-vessel_no_length); i++)
			{
				vessel_no.append(" ");
			}
		}
		finalValueString.append(vessel_no);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no
		 * finalValueString Length = 114 + 15 = 129 */
		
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
		if(vessel_name.length() > 50)
		{
			vessel_name.subSequence(0,49);
		}else{
			for(int i=0;i<(50-vessel_name_length);i++){
				vessel_name.append(" ");
			}
		}
		finalValueString.append(vessel_name);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name
		 * finalValueString Length = 129 + 50 = 179 */
		
		// End of Vessel Name Preparation:			
		
		// Start of Voyage Number Preparation:
		StringBuffer voyage_no=new StringBuffer();		
		if(counterPaymentEBean.getVcn()==null){
			voyage_no.append("");
		}else{
			voyage_no.append(counterPaymentEBean.getVcn());	
		}
		int voyage_no_length = voyage_no.length();
		if(voyage_no.length() > 10)
		{
			voyage_no.subSequence(0,9);
		}else{
			for(int i = 0; i < (10-voyage_no_length); i++){
				voyage_no.append(" ");
			}
		}
		finalValueString.append(voyage_no);
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * finalValueString Length = 179 + 10 = 189 */
		
		// End of Voyage Number Preparation:
		
		// Start of Assessment Number Preparation:		
		StringBuffer assesment_number=new StringBuffer();
		
		if(counterPaymentEBean.getRef_assessment_no()==null)
			{
			  assesment_number.append("");
			}
		else {
			assesment_number.append(counterPaymentEBean.getRef_assessment_no());
		}
		int assesment_number_length = assesment_number.length();
		if(assesment_number.length() > 20)
		{
			assesment_number.subSequence(0,19);
		}else{
			for(int i = 0; i < (20-assesment_number_length); i++)
			{
				assesment_number.append(" ");
			}
		}
		finalValueString.append(assesment_number);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number
		 * finalValueString Length = 189 + 20 = 209 */
		
		// End of Assessment Number Preparation:
		
		
		// Start of Assessment Date Preparation:
		SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
		String endoursement_date_s = s1.format(counterPaymentEBean.getRef_assessment_date());
			
		StringBuffer endoursement_date=new StringBuffer();
		endoursement_date.append(endoursement_date_s);
		int endoursement_date_length = endoursement_date_s.length();
		if(endoursement_date.length() > 8)
		{
			endoursement_date.subSequence(0,7);
		}else{
			for(int i = 0;i < (8-endoursement_date_length); i++)
			{
				endoursement_date.append(" ");
			}
		}
		finalValueString.append(endoursement_date);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date
		 * finalValueString Length = 209 + 8 = 217 */
		
		// End of Assessment Date Preparation:	
		
		// Start of Amount Preparation:	
		
		StringBuffer amount=new StringBuffer();
		StringBuffer amountBuff =new StringBuffer();
		amount.append(counterPaymentEBean.getRef_assess_tot_amt());
		int amount_length = amount.length();
		
		if(amount.length() > 14)
		{
			amount.subSequence(0,13);
		}else{
			for(int i = 0; i < (14-amount_length); i++)
			{
				amountBuff.append("0");
			}
		}
		amountBuff.append(amount);
		finalValueString.append(amountBuff);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff
		 * finalValueString Length = 217 + 14 = 231 */
		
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
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date
		 * finalValueString Length = 231 + 12 = 243 */
		
		// End of Sent Out Date Preparation:
		
		// Start of status Preparation:	
		
		StringBuffer status=new StringBuffer();
		status.append(" ");					
		finalValueString.append(status);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status
		 * finalValueString Length = 243 + 1 = 244 */
		
		// End of status Preparation:	

		// Start of Receipt Number Preparation:
		
		StringBuffer receipt_no=new StringBuffer();
		receipt_no.append("");
		int receipt_no_length = receipt_no.length();
		if(receipt_no.length() > 10)
		{
			receipt_no.subSequence(0,9);
		}else{
			for(int i = 0; i < (10-receipt_no_length); i++){
				receipt_no.append(" ");
			}
		}
		finalValueString.append(receipt_no);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no
		 * finalValueString Length = 244 + 10 = 254 */
		
		// End of Receipt Number Preparation:	

		// Start of Received Date Preparation:
		
//		SimpleDateFormat s2 = new SimpleDateFormat("ddMMyyyy");
		String received_date_s = "";//s2.format(vaEBean.getBill_asst_dt());
			
		StringBuffer received_date=new StringBuffer();
		received_date.append(received_date_s);
		int received_date_length = received_date.length();
		if(received_date.length() > 8)
		{
			received_date.subSequence(0,7);
		}else{
			for(int i = 0;i < (8-received_date_length); i++)
			{
				received_date.append(" ");
			}
		}
		finalValueString.append(received_date);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no + received_date
		 * finalValueString Length = 254 + 8 = 262 */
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
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no + received_date + reason
		 * finalValueString Length = 262 + 10 = 272 */
		
		// End of reason Preparation:	
		
		// Start of Sent Out Date Preparation:	
		SimpleDateFormat s3 = new SimpleDateFormat("ddMMyyyyhhmm");
		String sent_in_date_s = s3.format(new Date()); 
        StringBuffer sent_in_date = new StringBuffer();
        sent_in_date.append(sent_in_date_s);
		
        int sent_in_date_length = sent_in_date.length();
				
		if(sent_in_date_length > 12)
		{
			sent_in_date.subSequence(0,11);
		}
		else
		{
			for(int i = 0;i < (12-sent_in_date_length); i++){
				sent_in_date.append(" ");
			}
		}
		finalValueString.append(sent_in_date);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no + received_date + reason + sent_in_date
		 * finalValueString Length = 272 + 12 = 284 */
				
		// End of Sent Out Date Preparation:
				
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		return finalValueString;
		
	}	
	
	
	/*********************************************************************
   	*
   	* Method Name:			getCounterPaymentEBean
   	* Date of Creation:		29-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	   	
   	private Object getCounterPaymentEBean(Object obj) {
   		// TODO Auto-generated method stub
   		
   		try {
   			
			Object ob[] = (Object [])obj;
			
			Query query = em
					.createQuery(" SELECT cp " 
							+ " FROM CounterPaymentEBean cp " 
							+ " WHERE cp.type_of_transaction = ?1 " 
							+ " AND cp.ref_assessment_no = ?2 "
							+ " AND cp.ref_cfs_no = ?3 " );
			
			query.setParameter(1, "A"); // Assesment Flag
			query.setParameter(2, ob[0].toString()); // Assesment No
			query.setParameter(3, ob[0].toString()); // CFS No
			//query.setParameter(4, "0"); // CFS Amend No
			
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
			
			return counterPaymentEBean;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}		
   	}
   	
 

    /*********************************************************************
	*
	* Method Name:			dtlShow
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
    
    @Override
	public Object dtlShow(Object obj) {
    	
    	ContainerDemandNoteHdrEBean header = null;
		try {
			header = new ContainerDemandNoteHdrEBean();
			header = em.find(ContainerDemandNoteHdrEBean.class,(String) obj);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	Query query = em.createQuery ("select contDtl "+
				" from ContainerDemandNoteDtlEBean contDtl "+
				" where contDtl.demand_note_id=?1 ");
		query.setParameter(1, obj.toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return new Object[]{header,resultList};
		}
    
    /*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String queryStr ="Select c from ContainerDemandNoteHdrEBean c "
					//	+ " LEFT JOIN c.sical sicalLine "
						+ " WHERE NVL(UPPER(c.demand_note_id),' ') LIKE ?1 "
						+ " AND NVL(UPPER(c.sical_line_code),' ') LIKE ?2 "
				//		+ " AND NVL(UPPER(sicalLine.sical_line_name),' ') LIKE ?3 "
						+ " AND NVL(UPPER(c.total_no_of_cont),' ') LIKE ?3 "
						+ " AND NVL(UPPER(c.total_rent_charge),' ') LIKE ?4 "
						+ " AND NVL(UPPER(c.grand_total_amt),' ') LIKE ?5 "
						+ " AND UPPER(DECODE(c.confirmation_flag,'Y','Yes','Not Confirm')) LIKE ?6 "
						+ " AND c.total_rent_charge > '0'" //Condition added by nivedita
						+ " ORDER BY c.demand_note_id DESC ";
						
				
	
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		//query.setParameter(7, ob[6]);
	
		//Code below commented By Nivedita
		/*@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();*/
		//Code above commented By Nivedita
		
		////Pagination code starts (Nivedita)
		Object[] ret = ModelUtil.getEQLRangeQuery(em, queryStr, ob);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>)ret[0];
		resultList.add(ret[1]);
		//Pagination code ends (Nivedita)
		
		return resultList;			
		
	}
	
	//for confirm or rollback
	
	/*********************************************************************
	*
	* Method Name:			confirm
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
    
    @Override
	public Object confirm(Object obj) {
    	
    	String params[]=(String[]) obj;
    	
		try {
			userTransaction.begin();
//			update ct_th_rent_demand_note set confirmation_flag = 'Y' where  process_id = :f_str
					
////////// addingconfirmation_flag = 'Y':Starts //////////
					String updateQuery=" update ContainerDemandNoteHdrEBean set confirmation_flag = 'Y' where  process_id = '" + params[0] + "'";
					em.createQuery(updateQuery).executeUpdate();
////////// addingconfirmation_flag = 'Y':Ends //////////	
			userTransaction.commit();
			
			return "success";
			

		} catch (Exception ex) {
			
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SystemException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			ex.printStackTrace();
			
			String eMsg=getErrorOracle(ex);
			if(eMsg==null)
				eMsg=ex.getMessage();
			return new String[] { "err", eMsg };
		} 
	}
    
    /*********************************************************************
	*
	* Method Name:			rollback
	* Date of Creation:		30-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
 // Added By Subhajit : Start
    @Override
	public Object rollback(Object obj) {
    
    	String params[]=(String[]) obj;
    	CallableStatement cs = null;
    	Connection conn = null; 
	   	try {
	   		    userTransaction.begin();
	   		    InitialContext ctxt = new InitialContext();
	            DataSource ds = (DataSource) ctxt.lookup("java:/OracleDSVOC");
	            conn = ds.getConnection();
				cs = conn.prepareCall("{call EPISVOC.p_demand_note_rollback(?)}");
				cs.setString(1,params[0].toString());
				cs.execute();	
				cs.close();
				userTransaction.commit();
				return "success";
	
		} catch (Exception ex) {
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SystemException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			
			String eMsg=getErrorOracle(ex);
			if(eMsg==null)
				eMsg=ex.getMessage();
			return new String[] { "err", eMsg };
		} 
	   	finally
	   	{
	   		if(conn!=null)
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					String eMsg=getErrorOracle(e);
					if(eMsg==null)
						eMsg=e.getMessage();
					return new String[] { "err", eMsg };
				}
	   		
	   	}
	   	
	}
 // Added By Subhajit : End
    /*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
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

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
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
		// TODO Auto-generated method stub
		return null;
	}

	
	// Added By Ayan : Start
	@Override
	public Object getLatestProcessedFirtNight(Object obj) {
		// TODO Auto-generated method stub
		ArrayList<Object> holder = new ArrayList<Object>();
		String s="SELECT MAX(c.process_id) FROM ContainerDemandNoteHdrEBean c";
		Query query = em.createQuery(s);
		
		holder= (ArrayList<Object>) query.getResultList();
		System.out.print("size : "+holder.size());
		String processId="";
		String processId_SysDate="";
		//if(holder != null && holder.size() > 0)
		if(holder.get(0) != null){ // Condition changed by nivedita
			processId=holder.get(0).toString();
		
		}else{ // Added By Nivedita 
			String fort_night;
			Date todays_date = new Date();
			Calendar c = Calendar.getInstance();
			c.setTime(todays_date);
			int year = c.get(Calendar.YEAR);
			int month = todays_date.getMonth();
			month = month + 1; // Because Month starts from 0 but we want to have Jan as 1 , Feb as 2 and so on 
			String month_str = String.valueOf(month);
			if(month_str.length() == 1){
				month_str = "0" + month_str;
			}
			int date = todays_date.getDate();
			if(date > 0 && date <=15){
				fort_night = "1";
			}else{
				fort_night = "2";
			}
			processId_SysDate = String.valueOf(year) + month_str + fort_night;
			System.out.println("if no data is available in the table CT_TH_RENT_DEMAND_NOTE **** "+processId_SysDate);
		}// Added By Nivedita 
		return new String[] { processId, processId_SysDate };
		//return processId;
	}
	// Added By Ayan : End

	@SuppressWarnings("unchecked")
	// Added By Subhajit : Started
	/*********************************************************************
	*
	* Method Name:			validate
	* Date of Creation:		10-DEC-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To validate process id of fort night
	*
	********************************************************************/	
	@Override
	public Object validate(Object obj) {
		
		String queryStr ="select max(PROCESS_ID) from CT_TH_RENT_DEMAND_NOTE";
        Query query = em.createNativeQuery(queryStr);
		
        ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();
        if(holder==null || holder.get(0)==null || holder.get(0).equals("")||holder.size()==0)
        {
        	return "Failure";
        }
        else{
        	    Object temp = holder.get(0);
        	    if(temp.equals(obj))return "Success";else return "Failure";
            } 
	}
	// Added By Subhajit : End
	
}
