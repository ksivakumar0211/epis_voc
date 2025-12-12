/*********************************************************************
*
* File Name:				MiscellaneousAssessmentSBean.java
* Date of Creation:		    05-NOV-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/


package model.portOperation.transaction.miscellaneousAssessment;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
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
import javax.transaction.NotSupportedException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;


/**
 * Session Bean implementation class MiscellaneousAssessmentSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class MiscellaneousAssessmentSBean implements MiscellaneousAssessmentSBeanRemote, MiscellaneousAssessmentSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public MiscellaneousAssessmentSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		07-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		MiscellaneousAssessmentEBean miscellaneousAssessmentEBean = (MiscellaneousAssessmentEBean) obj;
				
		try {
			userTransaction.begin();
			try {				
				miscellaneousAssessmentEBean.setMisc_assessment_no(this.getMiscAssNo()); // PK
				miscellaneousAssessmentEBean.setMisc_assessment_date(new Date());
				
				miscellaneousAssessmentEBean.setBill_no(this.getBillNumber());
				
				miscellaneousAssessmentEBean.setType_of_transaction("A"); /* A - Assessment */
				miscellaneousAssessmentEBean.setService_code("S/80");
				miscellaneousAssessmentEBean.setPayment_flag("N"); /* N - No */
				miscellaneousAssessmentEBean.setStatus_flag("D"); /* D - Draft*/
				
				if(!miscellaneousAssessmentEBean.getPayment_mode().equals("S"))
				{ /* This block executes iff Payment Mode is not Counter */
					miscellaneousAssessmentEBean.setRef_assess_dd_cash_chq_flg(null);
				}
												
				em.persist(miscellaneousAssessmentEBean);
				em.flush();
				
				Object obArry[] = {
							miscellaneousAssessmentEBean.getRef_assess_amt(),
							miscellaneousAssessmentEBean.getMisc_assessment_no(),
							miscellaneousAssessmentEBean.getMisc_assessment_date(),
							miscellaneousAssessmentEBean.getCreated_by()
								};
				this.runProcedureMiscAssesment(obArry);
				
				userTransaction.commit();
				return new String[] { "success",miscellaneousAssessmentEBean.getMisc_assessment_no()};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// End of Outer try-catch block.
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		07-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		MiscellaneousAssessmentEBean miscellaneousAssessmentEBean = (MiscellaneousAssessmentEBean) obj;
		
		try {		
			userTransaction.begin();
			
			try {
				em.merge(miscellaneousAssessmentEBean);
				em.flush();
				
				/* EDI Message Generation - Start */
				
				if(miscellaneousAssessmentEBean.getStatus_flag().equals("S") && miscellaneousAssessmentEBean.getPayment_mode().equals("E"))
				{	
					
					Object retObj = this.getEDIMsgForMiscellaneousAssessment(miscellaneousAssessmentEBean);
					
					String msg = retObj.toString();

					String filename = msg.substring(17,25);
					
					String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);  
				
					String fileExtn = null;
					
					if(miscellaneousAssessmentEBean.getDr_cr_flag().equals("D"))
					{
						fileExtn = ".dbn";
					}
					else if(miscellaneousAssessmentEBean.getDr_cr_flag().equals("C"))
					{
						fileExtn = ".crn";
					}
					
					String fileName = filename + fileExtn; 
					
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
				/* EDI Message Generation - End */
							
				userTransaction.commit();
				return new String[] { "success",miscellaneousAssessmentEBean.getMisc_assessment_no()};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block.
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of Outer try-catch block.		
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		07-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try {
			userTransaction.begin();
			MiscellaneousAssessmentEBean miscellaneousAssessmentEBean = em.find(MiscellaneousAssessmentEBean.class, (String)obj);
			try {
				if(miscellaneousAssessmentEBean != null)
				{
					em.remove(miscellaneousAssessmentEBean);
				}
				userTransaction.commit();
				return new String[] { "success"};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			} // end of try-catch block;		
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// End of Outer try-catch block.
	}// End of Method.


	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		06-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
				.createQuery(" SELECT ma " 
						+ " FROM MiscellaneousAssessmentEBean ma "						
						+ " ORDER BY ma.misc_assessment_no DESC ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		06-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		MiscellaneousAssessmentEBean miscellaneousAssessmentEBean = em.find(MiscellaneousAssessmentEBean.class, obj);


		String glQuery="SELECT gl.gl_description FROM GLCodeEBean gl WHERE gl.gl_code = ?1 ";
		Query query1 = em.createQuery(glQuery);
		query1.setParameter(1, miscellaneousAssessmentEBean.getGl_code());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
		if( resultList1 != null || !resultList1.isEmpty() )
		{
			String glDesc = resultList1.get(0).toString();
			miscellaneousAssessmentEBean.setGl_code_desc(glDesc);
		}
		
		return miscellaneousAssessmentEBean;
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		07-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT ma " 
						+ " FROM MiscellaneousAssessmentEBean ma "
						+ " WHERE ma.created_by = ?1 " 
						+ " AND ma.created_on >= ?2 "
						+ " ORDER BY ma.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object filteredShow(Object obj) {		
		// TODO Auto-generated method stub
		
		String ob[] = (String[])obj;
		
		Query query = em
				.createQuery(" SELECT ma " 
						+ " FROM MiscellaneousAssessmentEBean ma "
						+ " WHERE NVL(UPPER(ma.misc_assessment_no),' ') LIKE ?1 " 						
						+ " AND NVL(TO_CHAR(ma.misc_assessment_date,'DD-MM-YYYY'),' ') LIKE ?2 "
						+ " AND NVL(UPPER(ma.bill_no),' ') LIKE  ?3 "						
						+ " AND NVL(UPPER(ma.bill_to_party_id),' ') LIKE  ?4 "																						
						+ " AND NVL(UPPER(DECODE(ma.status_flag,'D','Draft','S','Submit')),' ') LIKE ?5"
						+ " AND NVL(UPPER(DECODE(ma.dr_cr_flag,'D','Debit Note','S','Credit Note')),' ') LIKE ?6"
						+ " ORDER BY ma.misc_assessment_no DESC ");
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);		
		query.setParameter(6, ob[5]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			populatePaymentModeLookup
	* Date of Creation:		06-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePaymentModeLookup(Object obj) {
		
		Query query = em
			.createQuery(" SELECT p "
				+ " FROM PortAssessmentPaymentModeViewEBean p ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			populateBillToPartyLookup
	* Date of Creation:		06-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateBillToPartyLookup(Object obj) {
		
		Query query = em
			.createQuery(" SELECT a "
				+ " FROM AgentRegistrationEBean a "
				+ " WHERE a.del_flag = ?1 "				
				+ " ORDER BY a.agent_nm ");
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			populateGLCodeLookup
	* Date of Creation:		20-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	// method added for GL Code by Prosenjit on 20.11.2012,as instructed by Subhabrata da.
	@Override
	public Object populateGLCodeLookup(Object obj) {
		
		Query query = em.createQuery(" SELECT gl FROM GLCodeEBean gl ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			getMiscAssNo
	* Date of Creation:		07-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate Miscellaneous Assessment Number
	*
	********************************************************************/
	
	private String getMiscAssNo()
	{
		String miscAssNo = null;

		Query query = em.
			createNativeQuery(" SELECT PO_PROCESS_PKG.GEN_PO_MISC_NO_FN() FROM DUAL ");
		query.executeUpdate();
		
		miscAssNo = query.getResultList().get(0).toString();
		
		return miscAssNo;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			getBillNumber
	* Date of Creation:		07-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate Bill Number
	*
	********************************************************************/
	
	private String getBillNumber()
	{
		String billNo = null;

		Query query = em.
			createNativeQuery(" SELECT PO_PROCESS_PKG.GEN_PO_BILL_NO_MISC() FROM DUAL ");
		query.executeUpdate();
		
		billNo = query.getResultList().get(0).toString();
		
		return billNo;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			getBillNumber
	* Date of Creation:		07-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Void
	* Purpose:				To run function "PO_PROCESS_PKG.PROC_MISC_ASSESSMENT()"
	*
	********************************************************************/
	
	private void runProcedureMiscAssesment(Object obj)
	{
		Object obArry[] = (Object[])obj;
		
		Query query = em.
			createNativeQuery(" call PO_PROCESS_PKG.PROC_MISC_ASSESSMENT(?,?,?,?) ");
		
		query.setParameter(1, (String)obArry[0]);
		query.setParameter(2, (String)obArry[1]);
		query.setParameter(3, (Date)obArry[2]);
		query.setParameter(4, (String)obArry[3]);
		
		query.executeUpdate();
	}// End of Method.
	
	
	/*********************************************************************
   	*
   	* Method Name:			getEDIMsgForMiscellaneousAssessment
   	* Date of Creation:		08-NOV-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve an EDI Message
   	*
   	********************************************************************/	
   	
	private Object getEDIMsgForMiscellaneousAssessment(Object obj) {
		// TODO Auto-generated method stub
		
		MiscellaneousAssessmentEBean miscellaneousAssessmentEBean = (MiscellaneousAssessmentEBean) obj;
		
		CounterPaymentEBean counterPaymentEBean= (CounterPaymentEBean)this.getCounterPaymentEBean(miscellaneousAssessmentEBean.getMisc_assessment_no());
		
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:
		
		String msgNo = "";
		
		String fileExtnType = "";
		
		if(miscellaneousAssessmentEBean.getDr_cr_flag().equals("D"))
		{
			fileExtnType = "DBN";
		}
		else if(miscellaneousAssessmentEBean.getDr_cr_flag().equals("C"))
		{
			fileExtnType = "CRN";
		}

		Query query =
			em.createNativeQuery(" SELECT EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?1,?2) FROM DUAL ");		
		
		query.setParameter(1, fileExtnType);
		query.setParameter(2, counterPaymentEBean.getPorts_bank_name().substring(0, 3));
		
		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		msgNo = resultList.get(0).toString();
		
		Query insertQuery =
				em.createNativeQuery(" INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,SENT_OUT,REF_NO)" 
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
		String assesment_date_s = s1.format(counterPaymentEBean.getRef_assessment_date());
			
		StringBuffer assesment_date=new StringBuffer();
		assesment_date.append(assesment_date_s);
		int assesment_date_length = assesment_date.length();
		if(assesment_date.length() > 8)
		{
			assesment_date.subSequence(0,7);
		}else{
			for(int i = 0;i < (8-assesment_date_length); i++)
			{
				assesment_date.append(" ");
			}
		}
		finalValueString.append(assesment_date);
		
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
   	* Date of Creation:		08-NOV-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	   	
   	private Object getCounterPaymentEBean(Object obj) {
   		// TODO Auto-generated method stub
   		
   		Query query = em
				.createQuery(" SELECT cp " 
						+ " FROM CounterPaymentEBean cp " 
						+ " WHERE cp.type_of_transaction = ?1 " 
						+ " AND cp.ref_assessment_no = ?2 "	
						+ " AND cp.ref_cfs_amend_no = ?4 ");
		
   		query.setParameter(1, "A"); // Assesment Flag
   		query.setParameter(2, obj.toString()); // Assesment No
   		query.setParameter(4, "0"); // CFS Amend No
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}
   	
}// End of SBean Class.
