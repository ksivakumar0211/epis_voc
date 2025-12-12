package model.chlp.transaction.paymentModeTransfer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class CHDPaymentModeTransferSBean
 */
@Stateless
public class CHDPaymentModeTransferSBean implements CHDPaymentModeTransferSBeanRemote, CHDPaymentModeTransferSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	 EntityManager em;
	
    public CHDPaymentModeTransferSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		29-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
    
	@Override
	public Object show(Object obj) {
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		29-JUL-2013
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
	* Method Name:			edit
	* Date of Creation:		29-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	@SuppressWarnings({ "unchecked", "rawtypes", "static-access", "null" })	
	@Override
	public Object edit(Object obj) {

		CounterPaymentEBean cntrPayEBean = (CounterPaymentEBean) obj;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement ps = null;
	
		try {
			ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET  PAYMENT_MODE = ?  WHERE REF_CFS_NO =?");
			ps.setString(1,"E");
			ps.setString(2,cntrPayEBean.getRef_cfs_no());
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
	}


	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		29-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/		
	@Override
	public Object filteredShow(Object obj) {

		String[] ob = (String[])obj;
		
		String ref_tran_no = (String)ob[0];
		String ref_assessment_date_s = (String)ob[1];
		String vessel_no = (String)ob[2];
		String vessel_name = (String)ob[3];
		String agent_category = (String)ob[4];
		String agent_customer_id = (String)ob[5];	
		String agent_customer_name = (String)ob[6];
		String edi_amt = (String)ob[7];
		
		
		ref_tran_no   = "%" + (String)ob[0].toUpperCase() + "%";
		ref_assessment_date_s = "%" + (String)ob[1].toUpperCase() + "%";
		vessel_no   = "%" + (String)ob[2].toUpperCase() + "%";
		vessel_name   = "%" + (String)ob[3].toUpperCase() + "%";
		agent_category   = "%" + (String)ob[4].toUpperCase() + "%";
		agent_customer_id  = "%" + (String)ob[5].toUpperCase() + "%";
		agent_customer_name  = "%" + (String)ob[6].toUpperCase() + "%";
		edi_amt  = "%" + (String)ob[7].toUpperCase() + "%";

		String q= "select ref_tran_no, TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI') ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,"+
				  "	sum(edi_amt) edi_amt"+
				  " from ("+ 
				  " select nvl(ref_cfs_no,ref_refund_no) ref_tran_no,ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name, "+
				  " nvl(ref_assess_tot_amt,ref_refund_tot_amt) edi_amt "+
				  " from GN_TH_INVOICE "+
				  " WHERE  UPPER(payment_mode)= 'P' "+ 
				  " and substr(REF_CFS_NO,-3) = 'CHD' "+
				  " and REF_CFS_NO is not null and type_of_transaction = 'A' "+
				  " and nvl(payment_realised_flag,'N') != 'Y' "+
				  " )"+
				  " where ref_tran_no like nvl('"+ref_tran_no+"',ref_tran_no) " +
				  " and to_char(ref_assessment_date,'dd-mm-rrrr hh24:mi') like nvl('"+ref_assessment_date_s+"',ref_assessment_date) " +
				  " and nvl(vessel_no,'X')  like nvl('"+vessel_no+"',vessel_no) " +
				  " and nvl(vessel_name,'Y') like nvl('"+vessel_name+"',vessel_name) " +
				  " and agent_category like nvl('"+agent_category+"',agent_category) " +
				  " and agent_customer_id like nvl('"+agent_customer_id+"',agent_customer_id) " +
				  " and agent_customer_name like nvl('"+agent_customer_name+"',agent_customer_name) " +
				  " and edi_amt like nvl('"+edi_amt+"',edi_amt) " +
				  " group by ref_tran_no,ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name";
		
		System.out.println("QUERY---->"+q);
		
		Query query =em.createNativeQuery(q);
		 
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<CounterPaymentEBean> list = new ArrayList<CounterPaymentEBean>();
		for(int i=0;i<resultList.size();i++)
		{
			CounterPaymentEBean c = new CounterPaymentEBean();
			c=(CounterPaymentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"ref_tran_no","ref_assessment_date_s","vessel_no","vessel_name","agent_category","agent_customer_id","agent_customer_name","edi_amt"},CounterPaymentEBean.class.getName());
		    list.add(c);
		}
		
		return list;		
	}

	/*********************************************************************
	*
	* Method Name:			getByCFSNo
	* Date of Creation:		29-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by CFS No.
	*
	********************************************************************/		
	@Override
	public Object getByCFSNo(String cfsNo) {

		Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_cfs_no LIKE ?1");
		query.setParameter(1, cfsNo);


		return (ArrayList<CounterPaymentEBean>) query.getResultList();
	}

}
