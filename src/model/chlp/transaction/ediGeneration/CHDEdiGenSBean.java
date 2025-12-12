package model.chlp.transaction.ediGeneration;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CHDEdiGenSBean
 */
@Stateless
public class CHDEdiGenSBean implements CHDEdiGenSBeanRemote, CHDEdiGenSBeanLocal {

	 @PersistenceContext
	 EntityManager em;
    /**
     * Default constructor. 
     */
    public CHDEdiGenSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			getByCFSNo
	* Date of Creation:		20-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by CFS No.
	*
	********************************************************************/	    
	@Override
	public Object getByCFSNo(String cfsNo) {
		// TODO Auto-generated method stub
		Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_cfs_no LIKE ?1 and s.ref_endorsement_no is null");
		query.setParameter(1, cfsNo);

		return (ArrayList<CounterPaymentEBean>) query.getResultList();
	}

	/*********************************************************************
	*
	* Method Name:			getByRefundNo
	* Date of Creation:		20-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by CFS No.
	*
	********************************************************************/		
	@Override
	public Object getByRefundNo(String refundNo) {
		// TODO Auto-generated method stub
		Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_refund_no  LIKE ?1");
		query.setParameter(1, refundNo);
		return (ArrayList<CounterPaymentEBean>) query.getResultList();
	}

	/*********************************************************************
	*
	* Method Name:			getObjectForEDI
	* Date of Creation:		20-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by CFS No.
	*
	********************************************************************/		
	@Override
	public Object getObjectForEDI(String cfs_or_refund_no) {
		// TODO Auto-generated method stub
        String q = " select ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,  "+
     		   " bank_account_type,bank_ac_no, transaction_dt,sent_out_date,service_type,bank_name, "+
     		   " lpad(trim(to_char(edi_amt,'99999999990.99')),14,'0') edi_amt "+
     		   " from "+
     		   "( "+
         	   "  select ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name, "+
     		   "  bank_account_type,bank_ac_no,to_char(transaction_dt,'ddMMrrrr') transaction_dt,sent_out_date,service_type,bank_name,sum(edi_amt) edi_amt "+
     		   "  from ( "+
     		   "  select  ref_cfs_no ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,  "+
     		   "  ref_assess_tot_amt edi_amt,bank_account_type,bank_ac_no,transaction_dt,sysdate sent_out_date,substr(ref_cfs_no,-3) service_type,bank_name"+
     		   "  from GN_TH_INVOICE  "+
     		   "  WHERE  UPPER(payment_mode)= 'E' "+ 
     		   "  AND ref_endorsement_no is null  "+
     		   "  and ref_refund_no is null  "+
     		   "  union  "+
     		   "  select  ref_refund_no ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,   "+
     		   "  ref_refund_tot_amt edi_amt,ports_bank_account_type,ports_bank_ac_no,transaction_dt,sysdate sent_out_date,  "+
     		   "  decode(substr(REF_ENDORSEMENT_NO,-4),'CHDE','CHDA','')  service_type,bank_name "+
     		   "  from GN_TH_INVOICE  "+
     		   "  WHERE  UPPER(payment_mode)= 'E'  "+
     		   "  and ref_refund_no is not null  "+
     		   "  )  "+
     		   "  where ref_tran_no not in (select nvl(ref_no,'N') from GN_T_EDI_MSG)  "+
     		   "  and ref_tran_no='"+cfs_or_refund_no+"' "+
     		   "  group by ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name, "+
     		   "  bank_account_type,bank_ac_no,transaction_dt,sent_out_date,service_type,bank_name )";
		
     Query query = em.createNativeQuery(q);
     
     @SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<resultList.size();i++) {
			
			CounterPaymentEBean c = new CounterPaymentEBean();
			Object[] result=(Object[]) resultList.get(i);
			
			if(result[0]!=null)
				c.setRef_tran_no(result[0].toString());
			else
				c.setRef_tran_no("");
			
			if(result[1]!=null)
				c.setVessel_no(result[1].toString());
			else
				c.setVessel_no("");
			
			if(result[2]!=null)
				c.setVessel_name(result[2].toString());
			else
				c.setVessel_name("");
			
			if(result[3]!=null)
				c.setAgent_category(result[3].toString());
			else
				c.setAgent_category("");
			
			if(result[4]!=null)
				c.setAgent_customer_id(result[4].toString());
			else
				c.setAgent_customer_id("");
			
			if(result[5]!=null)
				c.setAgent_customer_name(result[5].toString());
			else
				c.setAgent_customer_name("");
			
			if(result[6]!=null)
				c.setBank_account_type(result[6].toString());
			else
				c.setBank_account_type("");

			if(result[7]!=null)
				c.setBank_ac_no(result[7].toString());
			else
				c.setBank_ac_no("");				
			
			if(result[8]!=null)
				  c.setTransactionDateForEdi(result[8].toString());
				else
					c.setTransactionDateForEdi("");
			
			
			if(result[10]!=null)
				c.setServiceType(result[10].toString());
			else
				c.setServiceType("");
			
			if(result[11]!=null)
				c.setBank_name(result[11].toString());
			else
				c.setBank_name("");
			
			if(result[12]!=null)
				c.setEdi_amt(result[12].toString());
			else
				c.setEdi_amt("");
			
			newList.add(c);
		}
     
    
     	return newList;
	}

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CounterPaymentEBean cntrPayEBean = (CounterPaymentEBean) obj;
	      
		try {
          //  em.merge(cntrPayEBean);
		   // em.flush();
			
		    Object retObj = this.returnEDIMsgForRailway(cntrPayEBean);
			String msg = retObj.toString();
			String filename = msg.substring(17, 25);
			String bankFolder = msg.substring(17, 20);
			String dirName = EjbProperties
					.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_OUTBOX_DIR);
			String finalDir = dirName+"/"+bankFolder ;
			String fileNameWithExtension = filename + ".dbn";
			File dir = new File(finalDir);
			if (dir.exists()) {
				System.out.println("Directory already exists");

			} else {
				System.out.println("New Directory creation");
				dir.mkdirs();
			}
			File actualFile = new File(dir, fileNameWithExtension);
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
			
			cntrPayEBean.setMsg_file_name(fileNameWithExtension);
//			update_GN_TH_INVOICE_With_EDI_File_Name(cntrPayEBean);
			return new String[] { "success",fileNameWithExtension};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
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

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		20-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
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

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		20-JAN-2013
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
		
		String ref_tran_no = (String)ob[0];
		String vessel_no = (String)ob[1];
		String vessel_name = (String)ob[2];
		String agent_category = (String)ob[3];
		String agent_customer_id = (String)ob[4];	
		String agent_customer_name = (String)ob[5];
		String edi_amt = (String)ob[6];
		
		
		ref_tran_no   = "%" + (String)ob[0].toUpperCase() + "%";
		vessel_no   = "%" + (String)ob[1].toUpperCase() + "%";
		vessel_name   = "%" + (String)ob[2].toUpperCase() + "%";
		agent_category   = "%" + (String)ob[3].toUpperCase() + "%";
		agent_customer_id  = "%" + (String)ob[4].toUpperCase() + "%";
		agent_customer_name  = "%" + (String)ob[5].toUpperCase() + "%";
		edi_amt  = "%" + (String)ob[6].toUpperCase() + "%";
		

		Query query = null;
			
		String q= "select ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,"+
				  "	sum(edi_amt) edi_amt"+
				  " from ("+ 
				  " select nvl(ref_cfs_no,ref_refund_no) ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name, "+
				  " nvl(ref_assess_tot_amt,ref_refund_tot_amt) edi_amt "+
				  " from GN_TH_INVOICE "+
				  " WHERE  UPPER(payment_mode)= 'E' "+ 
				  " and substr(REF_CFS_NO,-3) = 'CHD' "+
				  " and REF_CFS_NO is not null and type_of_transaction = 'A' "+
				  " )"+
				  " where ref_tran_no not in (select ref_no from GN_T_EDI_MSG) "+
				  " and ref_tran_no like nvl('"+ref_tran_no+"',ref_tran_no) " +
				  " and vessel_no like nvl('"+vessel_no+"',vessel_no) " +
				  " and vessel_name like nvl('"+vessel_name+"',vessel_name) " +
				  " and agent_category like nvl('"+agent_category+"',agent_category) " +
				  " and agent_customer_id like nvl('"+agent_customer_id+"',agent_customer_id) " +
				  " and agent_customer_name like nvl('"+agent_customer_name+"',agent_customer_name) " +
				  " and edi_amt like nvl('"+edi_amt+"',edi_amt) " +
				  " group by ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name";
		
		
		 query=em.createNativeQuery(q);
	 
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<CounterPaymentEBean> list = new ArrayList<CounterPaymentEBean>();
		for(int i=0;i<resultList.size();i++)
		{
			CounterPaymentEBean c = new CounterPaymentEBean();
			c=(CounterPaymentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"ref_tran_no","vessel_no","vessel_name","agent_category","agent_customer_id","agent_customer_name","edi_amt"},CounterPaymentEBean.class.getName());
		    list.add(c);
		}
		
		
		return list;
	}
	
//	private void update_GN_TH_INVOICE_With_EDI_File_Name(Object obj){
//		CounterPaymentEBean chdassEBean = (CounterPaymentEBean)obj;
//		
//		    Connection conn = ModelUtil.getDSConnection();
//			PreparedStatement ps = null;
//		
//			try {
//				ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET  MSG_FILE_NAME = ?,MSG_GENERATED_ON =? WHERE TRANSACTION_NO =?");
//				ps.setString(1,chdassEBean.getMsg_file_name());
//				ps.setTimestamp(2,new Timestamp(new java.util.Date().getTime()));
//				ps.setString(3, chdassEBean.getTransaction_no());
//				ps.execute();
//			
//			} catch (Exception ex) {
//				ex.printStackTrace();
//			}finally {
//	   			try {
//	   				ps.close();
//	   			} catch (Exception ignore) {
//	   				ignore.printStackTrace();
//	   			}
//
//	   			try {
//	   				conn.close();
//	   			} catch (Exception ignore) {
//	   				ignore.printStackTrace();
//	   			}
//	   		}
//		
//	}
	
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
   	
	private Object returnEDIMsgForRailway(Object obj) {
		// TODO Auto-generated method stub
		CounterPaymentEBean chdassEBean = (CounterPaymentEBean)obj;
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:	
		
		    Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				
				if(chdassEBean.getRef_tran_no().startsWith("R")){cs.setString(2, "CRN");}
				else{cs.setString(2, "DBN");}
				cs.setString(3, (chdassEBean.getBank_name()).substring(0,3));
				cs.execute();			
				srl = cs.getString(1);
								
				ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,REF_NO,SENT_OUT,FILE_NAME,AGENT_NAME,ACCOUNT_TYPE,ACCOUNT_NO,VESSEL_NO,VESSEL_NAME) VALUES (?,?,?,?,?,?,?,?,?)");
				ps.setString(1,srl);
				ps.setString(2, chdassEBean.getRef_tran_no());
		 		ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
		 		ps.setString(4, srl.substring(17,25)+".dbn");
		 		ps.setString(5,chdassEBean.getAgent_customer_name());
		 		ps.setString(6, chdassEBean.getBank_account_type());
		 		ps.setString(7, chdassEBean.getBank_ac_no());
		 		ps.setString(8, chdassEBean.getVessel_no());
		 		ps.setString(9, chdassEBean.getVessel_name());
			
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
			if(chdassEBean.getAgent_customer_id()==null){
				agent_cd.append("");
			}else{
				agent_cd.append(chdassEBean.getAgent_customer_id());	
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
				if(chdassEBean.getAgent_customer_name()==null){
					agent_name.append("");
				}else{
					agent_name.append(chdassEBean.getAgent_customer_name());	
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
						if(chdassEBean.getBank_account_type()==null){
							account_type.append("");
						}else{
							account_type.append(chdassEBean.getBank_account_type());	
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
						if(chdassEBean.getBank_ac_no()==null){
							account_no.append("");
						}else{
							account_no.append(chdassEBean.getBank_ac_no());	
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
						if(chdassEBean.getServiceType()==null){
							service_type.append("");
						}else{
							service_type.append(chdassEBean.getServiceType());	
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
						if(chdassEBean.getVessel_no()==null){
							vessel_no.append("");
						}else{
							vessel_no.append(chdassEBean.getVessel_no());	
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
						if(chdassEBean.getVessel_name()==null)
						{
							vessel_name.append("");
						}else{
							vessel_name.append(chdassEBean.getVessel_name());	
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
						if(chdassEBean.getVcn()==null){
							vessel_no.append("");
						}else{
							vessel_no.append(chdassEBean.getVcn());	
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
						//StringBuffer assesment_number=new StringBuffer();
						StringBuffer cfs_or_refund_number=new StringBuffer();
										
						if(chdassEBean.getRef_tran_no()==null)
							{
							cfs_or_refund_number.append("");
							}
						else {
							cfs_or_refund_number.append(chdassEBean.getRef_tran_no());
						}
						int cfs_or_refund_number_length = cfs_or_refund_number.length();
						if(cfs_or_refund_number.length()>20)
						{
							cfs_or_refund_number.subSequence(0,19);
						}else{
							for(int i=0;i<(20-cfs_or_refund_number_length);i++){
								cfs_or_refund_number.append(" ");
							}
						}
						finalValueString.append(cfs_or_refund_number);

			// End of CFS/Refund Number Preparation:
			
				
			// Start of Assessment Date(Transaction Date) Preparation:
				SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
				String assesment_date_s = chdassEBean.getTransactionDateForEdi() ; 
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
				
				amount.append(chdassEBean.getEdi_amt());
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
		
						
	/*					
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
					// Start of Sent In Date Preparation:	
						//	SimpleDateFormat s3 = new SimpleDateFormat("ddMMyyyyhhmm");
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

			// End of Sent In Date Preparation:   */
			
			System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		
		return finalValueString;
	}

}
