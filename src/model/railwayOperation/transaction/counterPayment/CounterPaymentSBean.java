package model.railwayOperation.transaction.counterPayment;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.UserTransaction;


import model.util.ModelUtil;

import org.apache.wink.client.Resource; 
import org.apache.wink.client.RestClient;

import com.thoughtworks.xstream.XStream;

/**
 * Session Bean implementation class CounterPaymentSBean
 */
@Stateless
public class CounterPaymentSBean implements CounterPaymentSBeanRemote, CounterPaymentSBeanLocal {

    /**
     * Default constructor. 
     */
	 @PersistenceContext
	 EntityManager em;

	 
    public CounterPaymentSBean() {
        // TODO Auto-generated constructor stub
    }
    
   

    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-AUG-2012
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
	* Method Name:			getByPK
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
				
		CounterPaymentEBean cntrPayEBean = new CounterPaymentEBean();
		cntrPayEBean = em.find(CounterPaymentEBean.class,(String) obj);

		return cntrPayEBean ;
	}

	/*********************************************************************
	*
	* Method Name:			getByCFSNo
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by CFS No.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public Object getByCFSNo(String cfsNo) {
				

		Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_cfs_no LIKE ?1");
		query.setParameter(1, cfsNo);


		return (ArrayList<CounterPaymentEBean>) query.getResultList();
	}
	
	
	
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			getByCFSNoAndTypeOfTransaction
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by CFS No. And Type Of Transaction
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public Object getByCFSNoAndTypeOfTransaction(String cfsNo,String typeOfTransaction) {
				

		Query query = em.createQuery(" SELECT s FROM CounterPaymentEBean s where s.ref_cfs_no LIKE ?1"+
										"AND s.type_of_transaction LIKE ?2 ");
		query.setParameter(1, cfsNo);
		query.setParameter(2, typeOfTransaction);

		return (ArrayList<CounterPaymentEBean>) query.getResultList();
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		CounterPaymentEBean cntrPayEBean = (CounterPaymentEBean) obj;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement ps = null; 
		
		try {
			ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET  REF_ASSESS_DD_CASH_CHQ_FLG = ?,REF_ASSESS_INST_NO =?,REF_ASSESS_INST_DATE=?,PAYMENT_REALISED_FLAG = ?  WHERE REF_CFS_NO =?");
			ps.setString(1,cntrPayEBean.getRef_assess_dd_cash_chq_flg());
			ps.setString(2,cntrPayEBean.getRef_assess_inst_no());
			ps.setTimestamp(3,new Timestamp(new java.util.Date().getTime()));
			ps.setString(4,"Y" );
			ps.setString(5,cntrPayEBean.getRef_cfs_no());
			ps.execute();
			return new String[] { "success"};	
		
		} catch (Exception ex) {
			ex.printStackTrace();
			return new String[] { "err", ex.getMessage() };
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
		
			
		//	try {
				/*	cntrPayEBean.setPayment_ack_received_on(new java.util.Date());
            em.merge(cntrPayEBean);
		    em.flush();
			
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yy");
			
			String Transaction_date = ""; 
			if(cntrPayEBean.getTransaction_dt()!=null){Transaction_date=formatter.format(cntrPayEBean.getTransaction_dt());}
			String Assessment_date = "";
			if(cntrPayEBean.getRef_assessment_date()!=null){Assessment_date=formatter.format(cntrPayEBean.getRef_assessment_date());}
			String Endorsement_date = "";
			if(cntrPayEBean.getRef_endorsement_date()!=null){Endorsement_date=formatter.format(cntrPayEBean.getRef_endorsement_date());}
			String Refund_date = "";
			if(cntrPayEBean.getRef_refund_date()!=null){Refund_date=formatter.format(cntrPayEBean.getRef_refund_date());}

			String Assessment_inst_date = "";
			if(cntrPayEBean.getRef_assess_inst_date()!=null){Assessment_inst_date=formatter.format(cntrPayEBean.getRef_assess_inst_date());}

			String Act_inst_date = "";
			if(cntrPayEBean.getRef_actual_inst_date()!=null){Act_inst_date=formatter.format(cntrPayEBean.getRef_actual_inst_date());}

			String Refund_inst_date = "";
			if(cntrPayEBean.getRef_refund_inst_date()!=null){Refund_inst_date=formatter.format(cntrPayEBean.getRef_refund_inst_date());}

			String Ref_date = "";
			if(cntrPayEBean.getReference_dt()!=null){Ref_date=formatter.format(cntrPayEBean.getReference_dt());}
			
			String Ref_inst_date = "";
			if(cntrPayEBean.getReference_inst_date()!=null){Ref_inst_date=formatter.format(cntrPayEBean.getReference_inst_date());}

			String exchange_date = "";
			if(cntrPayEBean.getExchange_dt()!=null){exchange_date=formatter.format(cntrPayEBean.getExchange_dt());}
			
			String msg_gen_on_date = "";
			if(cntrPayEBean.getMsg_generated_on()!=null){msg_gen_on_date=formatter.format(cntrPayEBean.getMsg_generated_on());}

			String payment_realised_on_date = "";
			if(cntrPayEBean.getPayment_realised_on()!=null){payment_realised_on_date=formatter.format(cntrPayEBean.getPayment_realised_on());}
			
			String payment_ack_received_on_date = "";
			if(cntrPayEBean.getPayment_ack_received_on()!=null){payment_ack_received_on_date=formatter.format(cntrPayEBean.getPayment_ack_received_on());}

			String create_on_date = "";
			if(cntrPayEBean.getCreated_on()!=null){create_on_date=formatter.format(cntrPayEBean.getCreated_on());}
			
			String modified_on_date = "";
			if(cntrPayEBean.getModified_on()!=null){modified_on_date=formatter.format(cntrPayEBean.getModified_on());}

			String transaction_send_on_date = "";
			if(cntrPayEBean.getTransaction_send_on()!=null){transaction_send_on_date=formatter.format(cntrPayEBean.getTransaction_send_on());}
			
			XStream xstream = new XStream();
			xstream.alias("InvoiceDetail", CounterPaymentEBean.class);
			xstream.aliasField("bill_no",CounterPaymentEBean.class,"bill_no");
			
			xstream.omitField(CounterPaymentEBean.class,"transaction_dt");
			xstream.omitField(CounterPaymentEBean.class,"transaction_dt_s");
			
			xstream.omitField(CounterPaymentEBean.class,"ref_assessment_date");
			xstream.omitField(CounterPaymentEBean.class,"ref_assessment_date_s");
			
			xstream.omitField(CounterPaymentEBean.class,"ref_endorsement_date_s");
			xstream.omitField(CounterPaymentEBean.class,"ref_endorsement_date");
			
			xstream.omitField(CounterPaymentEBean.class,"ref_refund_date_s");
			xstream.omitField(CounterPaymentEBean.class,"ref_refund_date");
			
			xstream.omitField(CounterPaymentEBean.class,"ref_assess_inst_date_s");
			xstream.omitField(CounterPaymentEBean.class,"ref_assess_inst_date");
			
			xstream.omitField(CounterPaymentEBean.class,"ref_actual_inst_date_s");
			xstream.omitField(CounterPaymentEBean.class,"ref_actual_inst_date");
			
			xstream.omitField(CounterPaymentEBean.class,"ref_refund_inst_date_s");
			xstream.omitField(CounterPaymentEBean.class,"ref_refund_inst_date");
			
			xstream.omitField(CounterPaymentEBean.class,"reference_dt_s");
			xstream.omitField(CounterPaymentEBean.class,"reference_dt");
			
			xstream.omitField(CounterPaymentEBean.class,"ref_refund_date");
			
			xstream.omitField(CounterPaymentEBean.class,"exchange_dt_s");
			xstream.omitField(CounterPaymentEBean.class,"exchange_dt");
			
			xstream.omitField(CounterPaymentEBean.class,"reference_inst_date");
			xstream.omitField(CounterPaymentEBean.class,"reference_inst_date_s");
			
			xstream.omitField(CounterPaymentEBean.class,"msg_generated_on_s");
			xstream.omitField(CounterPaymentEBean.class,"msg_generated_on");
			
			xstream.omitField(CounterPaymentEBean.class,"created_on");
			xstream.omitField(CounterPaymentEBean.class,"modified_on");
			
			xstream.omitField(CounterPaymentEBean.class,"transaction_send_on");
			xstream.omitField(CounterPaymentEBean.class,"transaction_send_on_s");
			
			xstream.omitField(CounterPaymentEBean.class,"payment_ack_received_on");
			xstream.omitField(CounterPaymentEBean.class,"payment_ack_received_on_s");
			
			xstream.omitField(CounterPaymentEBean.class,"serviceType");
			
			String fgxml= xstream.toXML(cntrPayEBean);
			
			String finalXML1 = fgxml.replace("<transDate></transDate>", "<transaction_dt>"+Transaction_date+"</transaction_dt>");
			String finalXML2 = finalXML1.replace("<refAssDate></refAssDate>", "<ref_assessment_date>"+Assessment_date+"</ref_assessment_date>");
			String finalXML3 = finalXML2.replace("<refEndsDate></refEndsDate>", "<ref_endorsement_date>"+Endorsement_date+"</ref_endorsement_date>");
			String finalXML4 = finalXML3.replace("<refRefundDate></refRefundDate>", "<ref_refund_date>"+Refund_date+"</ref_refund_date>");
			
			String finalXML5 = finalXML4.replace("<refAssInstDate></refAssInstDate>", "<ref_assess_inst_date>"+Assessment_inst_date+"</ref_assess_inst_date>");
			String finalXML6 = finalXML5.replace("<refActInstDate></refActInstDate>", "<ref_actual_inst_date>"+Act_inst_date+"</ref_actual_inst_date>");
			String finalXML7 = finalXML6.replace("<refRefundInstDate></refRefundInstDate>", "<ref_refund_inst_date>"+Refund_inst_date+"</ref_refund_inst_date>");
			
			String finalXML8 = finalXML7.replace("<refDate></refDate>", "<reference_dt>"+Ref_date+"</reference_dt>");
			String finalXML9 = finalXML8.replace("<refInstDate></refInstDate>", "<reference_inst_date>"+Ref_inst_date+"</reference_inst_date>");
			String finalXML10 = finalXML9.replace("<exchangeDate></exchangeDate>", "<exchange_dt>"+exchange_date+"</exchange_dt>");
			String finalXML11= finalXML10.replace("<msgGenDate></msgGenDate>", "<msg_generated_on>"+msg_gen_on_date+"</msg_generated_on>");
			
			String finalXML12 = finalXML11.replace("<payRealzDate></payRealzDate>", "<payment_realised_on>"+payment_realised_on_date+"</payment_realised_on>");
			String finalXML13= finalXML12.replace("<payAckRecvDate></payAckRecvDate>", "<payment_ack_received_on>"+payment_ack_received_on_date+"</payment_ack_received_on>");
			
			String finalXML14= finalXML13.replace("<creatDate></creatDate>", "<created_on>"+create_on_date+"</created_on>");
			String finalXML15= finalXML14.replace("<ModDate></ModDate>", "<modified_on>"+modified_on_date+"</modified_on>");
			
			String finalXML16= finalXML15.replace("<tranSendOnDate></tranSendOnDate>", "<transaction_send_on>"+transaction_send_on_date+"</transaction_send_on>");
			
			String finalXML17 =finalXML16.replaceAll("__","_") ;
			String finalXML18 = finalXML17.toUpperCase();
			String finalXML19 = "<InvoicePayload>\n"+finalXML18+"\n</InvoicePayload>";
			String finalXML20 = finalXML19.replaceAll("INVOICEDETAIL","InvoiceDetail");
			System.out.println("GENERATED XML --->"+finalXML20);
			
			// create the rest client instance
			RestClient client = new RestClient();
			
			// create the resource instance to interact with
			Resource resource = client.resource("http://10.1.11.188:8000/sap/bc/zassesment?sap-client=180");
			
			// issue the request
			String response = (resource).contentType("text/plain").accept("text/plain").post(String.class, finalXML20);
			
			System.out.println("WS-response" + response.toString());*/
			
		/*	return new String[] { "success",cntrPayEBean.getTransaction_no()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
*/
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-AUG-2012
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
		
		if(vessel_no == null || vessel_no.equals(""))
		  {
			 vessel_no ="X";
		  }
		if(vessel_name == null || vessel_name.equals(""))
		  {
			vessel_name ="X";
		  }
		
		ref_tran_no   = "%" + (String)ob[0].toUpperCase() + "%";
		vessel_no   = "%" + (String)ob[1].toUpperCase() + "%";
		vessel_name   = "%" + (String)ob[2].toUpperCase() + "%";
		agent_category   = "%" + (String)ob[3].toUpperCase() + "%";
		agent_customer_id  = "%" + (String)ob[4].toUpperCase() + "%";
		agent_customer_name  = "%" + (String)ob[5].toUpperCase() + "%";
		edi_amt  = "%" + (String)ob[6].toUpperCase() + "%";
		
		/*String 	q = ("SELECT c "+
						 " FROM CounterPaymentEBean c "+
						 " WHERE c.type_of_transaction = 'A' and UPPER(c.payment_mode)= 'S' AND c.transaction_send_to_sap is null "+
				 		 " and  nvl(c.payment_realised_flag,'N') != 'Y' "+
						 " and UPPER(NVL(c.agent_customer_name,' ')) LIKE ?1 " +
						 " AND UPPER(NVL(c.ref_cfs_no,' ')) LIKE ?2 "+
						 " AND UPPER(NVL(c.ref_assess_tot_amt,'-99999')) LIKE ?3 "+
						 " AND UPPER(NVL(c.agent_customer_id,' ')) LIKE ?4 "+
						 " AND UPPER(NVL(c.vessel_no,' ')) LIKE ?5 "+
						 " AND UPPER(NVL(c.vessel_name,' ')) LIKE ?6 "+
						 " AND (UPPER(c.ref_assess_dd_cash_chq_flg) = 'P' OR UPPER(c.ref_assess_dd_cash_chq_flg) is null) "+
						 " AND (UPPER(c.ref_refund_dd_cash_chq_flg) = 'P' OR UPPER(c.ref_refund_dd_cash_chq_flg) is null) "+
						 " AND (UPPER(c.reference_dd_cash_chq_flg)  = 'P' OR UPPER(c.reference_dd_cash_chq_flg) is null) "+
						 " ORDER BY c.created_on DESC");
						
			
			query = em.createQuery(q);	
	
			query.setParameter(1, customer_name);
			query.setParameter(2, cfsNo);
			query.setParameter(3, refAssessTotAmt);
			query.setParameter(4, customer_id);
			query.setParameter(5, vessel_no);
			query.setParameter(6, vessel_name);*/
		
		
		String q=  " select ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,"+
				 " edi_amt" +
				 " from " +				
				 " (select ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,"+
				  "	sum(edi_amt) edi_amt"+
				  " from ("+ 
				  " select nvl(ref_cfs_no,ref_refund_no) ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name, "+
				  " nvl(ref_assess_tot_amt,ref_refund_tot_amt) edi_amt "+
				  " from GN_TH_INVOICE "+
				  " WHERE  UPPER(payment_mode)= 'S' "+ 
				  " and substr(REF_CFS_NO,-4) <> 'CHDA' "+
				  " and REF_CFS_NO is not null and type_of_transaction = 'A' "+
				  " and nvl(payment_realised_flag,'N') != 'Y' "+
				  " and REF_ASSESS_DD_CASH_CHQ_FLG is null " +
				  " and REF_ASSESS_INST_NO is null " +
				  " and REF_ASSESS_INST_DATE is null " +
				  " )"+
				  " where ref_tran_no like nvl('"+ref_tran_no+"',ref_tran_no) " +
				  " and nvl(vessel_no,'X') like nvl('"+vessel_no+"',vessel_no) "+
				  " and NVL(vessel_name,'X') like nvl('"+vessel_name+"',vessel_name) " +
				  " and agent_category like nvl('"+agent_category+"',agent_category) " +
				  " and agent_customer_id like nvl('"+agent_customer_id+"',agent_customer_id) " +
				  " and agent_customer_name like nvl('"+agent_customer_name+"',agent_customer_name) " +
				  " group by ref_tran_no,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name)" +
				  " where edi_amt like nvl('"+edi_amt+"',edi_amt) and edi_amt > 0 " ;

			

		@SuppressWarnings("unchecked")
		Query query =em.createNativeQuery(q);
		 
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
}
