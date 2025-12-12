package model.railwayOperation.transaction.paymentClearance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PaymentClearanceSBean
 */
@Stateless

public class PaymentClearanceSBean implements PaymentClearanceSBeanRemote, PaymentClearanceSBeanLocal {

    /**
     * Default constructor. 
     */
    
    @PersistenceContext
     EntityManager em;

    public PaymentClearanceSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
    *
    * Method Name:            show
    * Date of Creation:        10-DEC-2012
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        Object
    * Outputs:                Object
    * Purpose:                To display records based on query
    *
    ********************************************************************/    
    
    @Override
    public Object show(Object obj) {
        // TODO Auto-generated method stub
        

        return null;
    }
    
    /*********************************************************************
    *
    * Method Name:            getByPK
    * Date of Creation:        10-DEC-2012
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        Object
    * Outputs:                Object
    * Purpose:                To retrieve a particular record by primary key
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
    * Method Name:            getByCFSNo
    * Date of Creation:        10-DEC-2012
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        Object
    * Outputs:                Object
    * Purpose:                To retrieve a particular record by CFS No.
    *
    ********************************************************************/    
    
    @SuppressWarnings("unchecked")
    public Object getByCFSNo(String cfsNo) {
                

        /*Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_cfs_no LIKE ?1 and s.type_of_transaction ='A'");*/
        Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_cfs_no LIKE ?1 and s.type_of_transaction ='A'");
        query.setParameter(1, cfsNo);


        return (ArrayList<CounterPaymentEBean>) query.getResultList();
    }
    
    /*********************************************************************
    *
    * Method Name:            checkpaymentClearTimeLimit
    * Date of Creation:        10-DEC-2012
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        Object
    * Outputs:                Object
    * Purpose:                To check Payment Clearance Time Limit.
    *
    ********************************************************************/    
    
    public Boolean checkpaymentClearTimeLimit(Object obj){
        
        CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) obj;
        if(counterPaymentEBean.getRef_tran_no()!=null && counterPaymentEBean.getRef_tran_no().substring(0,1).equals("R"))
            return false;
        else{
        
            Query query = em
                    .createQuery(" select (sysdate - a.ref_assessment_date) from CounterPaymentEBean a " +
                                    "where a.ref_cfs_no=?1 ");
            
            query.setParameter(1, counterPaymentEBean.getRef_tran_no());
                                        
            @SuppressWarnings("unchecked")
            ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
            
            if( Double.parseDouble(resultList.get(0).toString()) > 1)
                return true;
            else
                return false;
        }
    }
    
    
    /*********************************************************************
    *
    * Method Name:            getByRefundNo
    * Date of Creation:        20-March-2013
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        Object
    * Outputs:                Object
    * Purpose:                To retrieve a particular record by CFS No.
    *
    ********************************************************************/    
    
    @SuppressWarnings("unchecked")
    public Object getByRefundNo(String refundNo) {
        
        String qString=" SELECT SUBSTR(MAX(REF_ENDORSEMENT_NO),-3) "+
                       " FROM GN_TH_INVOICE "+ 
                       " WHERE REF_REFUND_NO=?1";
        Query q=em.createNativeQuery(qString);
        q.setParameter("1", refundNo);
        
        String postfix=q.getResultList().get(0).toString();
        
        if(postfix.equals("WRE"))
        {
            String qWreString=    " SELECT "+
                                " VESSEL_NO||'/'||AGENT_CUSTOMER_ID REF_ENDORSEMENT_NO, "+
                                " MAX(TRANSACTION_NO), "+
                                " MAX(TO_CHAR(TRANSACTION_DT,'DD-MM-RRRR HH24:MI')) TRANSACTION_DT_S, "+
                                " MAX(VCN), "+
                                " MAX(VESSEL_NO), "+
                                " MAX(VESSEL_NAME), "+
                                " MAX(BILL_NO), "+
                                " MAX(REF_ASSESSMENT_NO), "+
                                " MAX(TO_CHAR(REF_ASSESSMENT_DATE,'DD-MM-RRRR HH24:MI')) REF_ASSESSMENT_DATE_S, "+
                                " MAX(REF_CFS_NO), "+
                                " MAX(REF_CFS_AMEND_NO), "+
                                " MAX(TO_CHAR(REF_ENDORSEMENT_DATE,'DD-MM-RRRR HH24:MI')) REF_ENDORSEMENT_DATE_S, "+
                                " MAX(REF_REFUND_NO), "+
                                " MAX(TO_CHAR(REF_REFUND_DATE,'DD-MM-RRRR HH24:MI')) REF_REFUND_DATE_S, "+
                                " SUM(REF_ASSESS_AMT), "+
                                " SUM(REF_ASSESS_ST), "+
                                " SUM(REF_ASSESS_EDU_CESS), "+
                                " SUM(REF_ASSESS_H_EDU_CESS), "+
                                " SUM(REF_ASSESS_TDS), "+
                                " SUM(REF_ASSESS_TOT_AMT), "+
                                " MAX(REF_ASSESS_DD_CASH_CHQ_FLG), "+
                                " MAX(REF_ASSESS_INST_NO), "+
                                " MAX(TO_CHAR(REF_ASSESS_INST_DATE,'DD-MM-RRRR HH24:MI')) REF_ASSESS_INST_DATE_S, "+
                                " SUM(REF_ACTUAL_AMT), "+
                                " SUM(REF_ACTUAL_ST), "+
                                " SUM(REF_ACTUAL_EDU_CESS), "+
                                " SUM(REF_ACTUAL_H_EDU_CESS), "+
                                " SUM(REF_ACTUAL_TDS), "+
                                " SUM(REF_ACTUAL_TOT_AMT), "+
                                " MAX(REF_ACTUAL_DD_CASH_CHQ_FLG), "+
                                " MAX(REF_ACTUAL_INST_NO), "+
                                " MAX(TO_CHAR(REF_ACTUAL_INST_DATE,'DD-MM-RRRR HH24:MI')) REF_ACTUAL_INST_DATE_S, "+
                                " SUM(REF_REFUND_AMT), "+
                                " SUM(REF_REFUND_ST), "+
                                " SUM(REF_REFUND_EDU_CESS), "+
                                " SUM(REF_REFUND_H_EDU_CESS), "+
                                " SUM(REF_REFUND_TDS), "+
                                " SUM(REF_REFUND_TOT_AMT), "+
                                " MAX(REF_REFUND_DD_CASH_CHQ_FLG), "+
                                " MAX(REF_REFUND_INST_NO), "+
                                " MAX(TO_CHAR(REF_REFUND_INST_DATE,'DD-MM-RRRR HH24:MI')) REF_REFUND_INST_DATE_S, "+
                                " MAX(REFERENCE_NO), "+
                                " MAX(REFERENCE_DT), "+
                                " SUM(REFERENCE_AMT), "+
                                " SUM(REFERENCE_ST), "+
                                " SUM(REFERENCE_EDU_CESS), "+
                                " SUM(REFERENCE_H_EDU_CESS), "+
                                " SUM(REFERENCE_TDS), "+
                                " SUM(REFERENCE_TOT_AMT), "+
                                " MAX(REFERENCE_DD_CASH_CHQ_FLG), "+
                                " MAX(REFERENCE_INST_NO), "+
                                " MAX(TO_CHAR(REFERENCE_INST_DATE,'DD-MM-RRRR HH24:MI')) REFERENCE_INST_DATE_S, "+
                                " MAX(PAYMENT_MODE), "+
                                " MAX(AGENT_CATEGORY), "+
                                " MAX(AGENT_CUSTOMER_ID), "+
                                " MAX(AGENT_CUSTOMER_NAME), "+
                                " MAX(BILL_TO_PARTY_ID), "+
                                " MAX(BILL_TO_PARTY_DESC), "+
                                " MAX(SERVICE_CODE), "+
                                " MAX(SUB_SERVICE_CODE), "+
                                " MAX(BANK_NAME), "+
                                " MAX(BANK_BRANCH_NAME), "+
                                " MAX(BANK_CODE_IFSC), "+
                                " MAX(BANK_AC_NO), "+
                                " MAX(GL_CODE), "+
                                " MAX(PORTS_BANK_AC_NO), "+
                                " MAX(CURRENCY_EXCHANGE_RATE), "+
                                " MAX(TO_CHAR(EXCHANGE_DT,'DD-MM-RRRR HH24:MI')) EXCHANGE_DT_S, "+
                                " MAX(TYPE_OF_TRANSACTION), "+
                                " MAX(MSG_GENERATED_ON), "+
                                " MAX(MSG_FILE_NAME), "+
                                " MAX(PAYMENT_REALISED_FLAG), "+
                                " MAX(TO_CHAR(PAYMENT_REALISED_ON,'DD-MM-RRRR HH24:MI')) PAYMENT_REALISED_ON_s, "+
                                " MAX(TO_CHAR(PAYMENT_ACK_RECEIVED_ON,'DD-MM-RRRR HH24:MI')) PAYMENT_ACK_RECEIVED_ON_S, "+
                                " MAX(TRANSACTION_SEND_TO_SAP), "+
                                " MAX(TO_CHAR(TRANSACTION_SEND_ON,'DD-MM-RRRR HH24:MI')) TRANSACTION_SEND_ON_S, "+
                                " MAX(ZONE_ID), "+
//                                " MAX(CREATED_BY), "+
//                                " MAX(TO_CHAR(CREATED_ON,'DD-MM-RRRR HH24:MI')) CREATED_ON_S, "+
//                                " MAX(MODIFIED_BY), "+
//                                " MAX(TO_CHAR(MODIFIED_ON,'DD-MM-RRRR HH24:MI')) MODIFIED_ON_S, "+
                                " MAX(BANK_ACCOUNT_TYPE), "+
                                " MAX(PORTS_BANK_NAME), "+
                                " MAX(PORTS_BANK_BRANCH_NAME), "+
                                " MAX(PORTS_BANK_CODE_IFSC), "+
                                " MAX(PORTS_BANK_ACCOUNT_TYPE), "+
                                " MAX(REMARKS), "+
                                " MAX(CASH_BOOK_REF_NO), "+
                                " MAX(SECOND_TRAN_SEND_TO_SAP), "+
                                " MAX(SAP_REF_NO) "+
                                " FROM GN_TH_INVOICE "+
                                " WHERE REF_REFUND_NO=?1 " +
                                " AND TYPE_OF_TRANSACTION='E' "+
                                " GROUP BY VESSEL_NO||'/'||AGENT_CUSTOMER_ID ";
            
            Query qWre=em.createNativeQuery(qWreString);
            qWre.setParameter("1", refundNo);
            ArrayList<Object> wreList=(ArrayList<Object>) qWre.getResultList();
            
            
            CounterPaymentEBean c=new CounterPaymentEBean();
            c=(CounterPaymentEBean)ModelUtil.getObjectFromObjecArrayOfString(
                    (Object[])wreList.get(0),new String[]{"ref_endorsement_no","transaction_no","transaction_dt_s","vcn","vessel_no","vessel_name","bill_no","ref_assessment_no","ref_assessment_date_s","ref_cfs_no","ref_cfs_amend_no","ref_endorsement_date_s","ref_refund_no","ref_refund_date_s","ref_assess_amt","ref_assess_st","ref_assess_edu_cess","ref_assess_h_edu_cess","ref_assess_tds","ref_assess_tot_amt","ref_assess_dd_cash_chq_flg","ref_assess_inst_no","ref_assess_inst_date_s","ref_actual_amt","ref_actual_st","ref_actual_edu_cess","ref_actual_h_edu_cess","ref_actual_tds","ref_actual_tot_amt","ref_actual_dd_cash_chq_flg","ref_actual_inst_no","ref_actual_inst_date_s","ref_refund_amt","ref_refund_st","ref_refund_edu_cess","ref_refund_h_edu_cess","ref_refund_tds","ref_refund_tot_amt","ref_refund_dd_cash_chq_flg","ref_refund_inst_no","ref_refund_inst_date_s","reference_no","reference_dt_s","reference_amt","reference_st","reference_edu_cess","reference_h_edu_cess","reference_tds","reference_tot_amt","reference_dd_cash_chq_flg","reference_inst_no","reference_inst_date_s","payment_mode","agent_category","agent_customer_id","agent_customer_name","bill_to_party_id","bill_to_party_desc","service_code","sub_service_code","bank_name","bank_branch_name","bank_code_ifsc","bank_ac_no","gl_code","ports_bank_ac_no","currency_exchange_rate","exchange_dt_s","type_of_transaction","msg_generated_on","msg_file_name","payment_realised_flag","payment_realised_on_s","payment_ack_received_on_s","transaction_send_to_sap","transaction_send_on_s","zone_id","bank_account_type","ports_bank_name","ports_bank_branch_name","ports_bank_code_ifsc","ports_bank_account_type","remarks","cash_book_ref_no","second_tran_send_to_sap","sap_ref_no"}
                        ,CounterPaymentEBean.class.getName());
            
            ArrayList wList=new ArrayList<CounterPaymentEBean>();
            wList.add(c);
            return wList;
        }
        else
        {
            Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_refund_no LIKE ?1 and s.type_of_transaction ='E'");
            query.setParameter(1, refundNo);
    
            return (ArrayList<CounterPaymentEBean>) query.getResultList();
        }
    }
    
    /*********************************************************************
    *
    * Method Name:            getByCFSNoAndTypeOfTransaction
    * Date of Creation:        10-DEC-2012
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        Object
    * Outputs:                Object
    * Purpose:                To retrieve a particular record by CFS No. And Type Of Transaction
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
    * Method Name:            edit
    * Date of Creation:        10-DEC-2012
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        Object
    * Outputs:                Object
    * Purpose:                To edit a record in DataBase.
    *
    ********************************************************************/    
    
    @Override
    public Object edit(Object obj) {
        // TODO Auto-generated method stub
            
        CounterPaymentEBean cntrPayEBean = (CounterPaymentEBean) obj;
        Connection conn = ModelUtil.getDSConnection();
        PreparedStatement ps = null; 
       // SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy"); 
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm"); 
        
        HashMap<String, String> existCFSInstNoMap = new HashMap<String, String>();
         
        try {
            Date realiseDate = dateFormat.parse(cntrPayEBean.getPayment_realised_date_s());
            Date assessinstDate = dateFormat.parse(cntrPayEBean.getRef_assess_inst_date_s());
            
            Query query = em
                    .createQuery(" select distinct ref_cfs_no, ref_assess_inst_no from CounterPaymentEBean " +
                                    "where ref_cfs_no is not null and ref_assess_inst_no is not null ");
            
            @SuppressWarnings("unchecked")
            ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
            
            for(int i=0;i<resultList.size();i++)
            {
                Object[] result=(Object[]) resultList.get(i);                
                existCFSInstNoMap.put((String)result[0], (String)result[1]);
            }
            
            existCFSInstNoMap.remove(cntrPayEBean.getRef_cfs_no());
            String existInstNoList = "";
            
            ArrayList<String>valList = new ArrayList<String>(existCFSInstNoMap.values());

            String newInstNo = cntrPayEBean.getRef_assess_inst_no().trim();
            
            ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET  PAYMENT_REALISED_ON = ?," +
                    "PAYMENT_REALISED_FLAG =?,REF_ASSESS_INST_NO=?,REF_ASSESS_INST_DATE = ?," +
                    "REMARKS=?,MODIFIED_BY=?,MODIFIED_ON=?  WHERE REF_CFS_NO =?");
            
            ps.setTimestamp(1,new Timestamp(realiseDate.getTime()));
            ps.setString(2,cntrPayEBean.getPayment_realised_flag());
            ps.setString(3,newInstNo);
            ps.setTimestamp(4,new Timestamp(assessinstDate.getTime()));
            ps.setString(5,cntrPayEBean.getRemarks());
            ps.setString(6, cntrPayEBean.getModified_by());
			ps.setTimestamp(7, new Timestamp(cntrPayEBean.getModified_on().getTime()));
            ps.setString(8,cntrPayEBean.getRef_cfs_no());
            
            if(valList.contains(newInstNo)){
                return new String[] { "error",cntrPayEBean.getRef_tran_no(),cntrPayEBean.getPaymentModeDesc(),cntrPayEBean.getRemarks(),cntrPayEBean.getMsg_file_name() };                
    
            }else{            
                ps.execute();
                return new String[] { "success",cntrPayEBean.getRef_tran_no(),cntrPayEBean.getPaymentModeDesc(),cntrPayEBean.getRemarks(),cntrPayEBean.getMsg_file_name()};    
            }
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
    * Method Name:            edit
    * Date of Creation:        10-DEC-2012
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        Object
    * Outputs:                Object
    * Purpose:                To edit a record in DataBase.
    *
    ********************************************************************/    
    
    @Override
    public Object editRefund(Object obj) {
        // TODO Auto-generated method stub
            
        CounterPaymentEBean cntrPayEBean = (CounterPaymentEBean) obj;
        Connection conn = ModelUtil.getDSConnection();
        PreparedStatement ps = null; 
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm"); 
         
        try {
            Date realiseDate = dateFormat.parse(cntrPayEBean.getPayment_realised_date_s());
            Date assessinstDate = dateFormat.parse(cntrPayEBean.getRef_refund_inst_date_s());
            
            //ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET  PAYMENT_REALISED_ON = ?,PAYMENT_REALISED_FLAG =?,REF_REFUND_INST_NO=?,REF_REFUND_INST_DATE = ?,REMARKS=?  WHERE REF_ENDORSEMENT_NO =?");
            ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET  PAYMENT_REALISED_ON = ?,PAYMENT_REALISED_FLAG =?,REF_REFUND_INST_NO=?,REF_REFUND_INST_DATE = ?,REMARKS=?,MODIFIED_BY=?,MODIFIED_ON=?  WHERE REF_REFUND_NO =?");
            ps.setTimestamp(1,new Timestamp(realiseDate.getTime()));
            ps.setString(2,cntrPayEBean.getPayment_realised_flag());
            ps.setString(3,cntrPayEBean.getRef_refund_inst_no());
            ps.setTimestamp(4,new Timestamp(assessinstDate.getTime()));
            ps.setString(5,cntrPayEBean.getRemarks());
            //ps.setString(6,cntrPayEBean.getRef_endorsement_no());
            ps.setString(6, cntrPayEBean.getModified_by());
			ps.setTimestamp(7, new Timestamp(cntrPayEBean.getModified_on().getTime()));
            ps.setString(8,cntrPayEBean.getRef_refund_no());
            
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
    * Method Name:            filteredShow
    * Date of Creation:        10-DEC-2012
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        Object
    * Outputs:                Object
    * Purpose:                To display records based on query
    *
    ********************************************************************/    
    @Override
    public Object filteredShow(Object obj) {
        // TODO Auto-generated method stub
        
        String[] ob = (String[])obj;
        String queryPart= null;
        
        String ref_tran_no = (String)ob[0];
        String ref_assessment_date_s = (String)ob[1];
        String vessel_no = (String)ob[2];
        String vessel_name = (String)ob[3];
        String agent_category = (String)ob[4];
        String agent_customer_id = (String)ob[5];    
        String agent_customer_name = (String)ob[6];
        String edi_amt = (String)ob[7];
        String payment_realised_flag = (String)ob[8];
        String payment_realised_on_s = (String)ob[9];
        
        
        
        String ref_assess_inst_no = (String)ob[10];
        String ref_assess_inst_date_s=(String)ob[11];
        String paymentModeDesc=(String)ob[12];
        String msgFileName = (String)ob[13];
        
        
        ref_tran_no             = "%" + (String)ob[0].toUpperCase() + "%";
        ref_assessment_date_s = "%" + (String)ob[1].toUpperCase() + "%";
        vessel_no             = "%" + (String)ob[2].toUpperCase() + "%";
        vessel_name             = "%" + (String)ob[3].toUpperCase() + "%";
        agent_category         = "%" + (String)ob[4].toUpperCase() + "%";
        agent_customer_id        = "%" + (String)ob[5].toUpperCase() + "%";
        agent_customer_name   = "%" + (String)ob[6].toUpperCase() + "%";
        edi_amt                = "%" + (String)ob[7].toUpperCase() + "%";
        payment_realised_flag = "%" + (String)ob[8].toUpperCase() + "%";
        payment_realised_on_s = "%" + (String)ob[9].toUpperCase() + "%";
        
        /*if(payment_realised_on_s.equals("")){payment_realised_on_s = "%" + (String)ob[9].toUpperCase() + "%";}
        else{
            payment_realised_on_s = "to_date(%"+(String)ob[9].toUpperCase()+"%)";
            
        }*/
        
    
        ref_assess_inst_no    = "%" + (String)ob[10].toUpperCase() + "%" ;
        ref_assess_inst_date_s= "%" + (String)ob[11].toUpperCase() + "%" ;
        paymentModeDesc       = "%" + (String)ob[12].toUpperCase() + "%" ;
        msgFileName =             "%" + (String)ob[13].toUpperCase() + "%" ;
        
        
        
        /*String q= "select ref_tran_no,ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,payment_realised_flag,payment_realised_on,"+
                  "    ref_assess_inst_no,ref_assess_inst_date,remarks,payment_mode,msg_file_name,edi_amt" +
                  " from ( "+
                  "select ref_tran_no, ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,DECODE(nvl(payment_realised_flag,'N'),'N','No','Y','Yes') payment_realised_flag,to_char(payment_realised_on,'DD-MM-RRRR HH24:MI') payment_realised_on,"+
                  "    ref_assess_inst_no, ref_assess_inst_date,remarks,DECODE(payment_mode,'E','EDI','P','PCS','S','DD/Cheque',NULL) payment_mode,msg_file_name,edi_amt" +
                  " from " +
                  " (select ref_tran_no,TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI') ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,payment_realised_flag,payment_realised_on,"+
                  "    ref_assess_inst_no,TO_CHAR(ref_assess_inst_date,'DD-MM-RRRR HH24:MI') ref_assess_inst_date,remarks,payment_mode,msg_file_name,sum(edi_amt) edi_amt"+
                  " from ("+ 
                  " select ref_cfs_no ref_tran_no,ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,nvl(payment_realised_flag,'N') payment_realised_flag,payment_realised_on, "+
                  "  ref_assess_inst_no,ref_assess_inst_date,remarks,payment_mode,msg_file_name,nvl(ref_assess_tot_amt,ref_refund_tot_amt) edi_amt "+
                  " from GN_TH_INVOICE "+
                  " WHERE  substr(REF_CFS_NO,-3) <> 'CHD' "+
                  " and REF_CFS_NO is not null and type_of_transaction = 'A' "+
                  " )"+
                  " where ref_tran_no like nvl('"+ref_tran_no+"',ref_tran_no) " +
                  " and nvl(vessel_no,'X') like nvl('"+vessel_no+"',vessel_no) " +
                  " and nvl(vessel_name,'X') like nvl('"+vessel_name+"',vessel_name) " +
                  " and agent_category like nvl('"+agent_category+"',agent_category) " +
                  " and agent_customer_id like nvl('"+agent_customer_id+"',agent_customer_id) " +
                  " and agent_customer_name like nvl('"+agent_customer_name+"',agent_customer_name) " +
                  " and to_char(ref_assessment_date,'dd-mm-rrrr hh24:mi') like nvl('"+ref_assessment_date_s+"',ref_assessment_date) " +
                  " and payment_realised_flag like nvl('"+payment_realised_flag+"',payment_realised_flag) " +
                  " and nvl(payment_realised_on,sysdate) like  nvl('"+payment_realised_on_s+"',nvl(payment_realised_on,sysdate))"+
                  " and nvl(ref_assess_inst_no,'N') like nvl('"+ref_assess_inst_no+"',nvl(ref_assess_inst_no,'N')) " +
                  " and nvl(ref_assess_inst_date,sysdate) like nvl('"+ref_assess_inst_date_s+"',nvl(ref_assess_inst_date,sysdate)) " +
                  " and nvl(payment_mode,'N') like nvl('"+paymentModeDesc+"',nvl(payment_mode,'N')) " +
                  " group by ref_tran_no,TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI'),vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,payment_realised_flag,payment_realised_on,ref_assess_inst_no,TO_CHAR(ref_assess_inst_date,'DD-MM-RRRR HH24:MI'),remarks,payment_mode,msg_file_name ) "+
                  " where edi_amt like nvl('"+edi_amt+"',edi_amt) and edi_amt > 0 " +
                  " union "+
                  " select ref_tran_no, ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name, DECODE(nvl(payment_realised_flag,'N'),'N','No','Y','Yes') payment_realised_flag,to_char(payment_realised_on,'DD-MM-RRRR HH24:MI') payment_realised_on,"+
                  " ref_assess_inst_no, ref_assess_inst_date,remarks,DECODE(payment_mode,'E','EDI','P','PCS','S','DD/Cheque',NULL) payment_mode,msg_file_name,edi_amt "+
                  " from "+ 
                  " (select ref_tran_no,TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI') ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,payment_realised_flag,payment_realised_on,"+
                  "    ref_assess_inst_no,TO_CHAR(ref_assess_inst_date,'DD-MM-RRRR HH24:MI') ref_assess_inst_date,remarks,payment_mode,msg_file_name,sum(edi_amt) edi_amt "+
                  " from ( "+
                  " select ref_refund_no ref_tran_no,ref_refund_date ref_assessment_date,a.vessel_no,a.vessel_name,agent_category,agent_customer_id,agent_customer_name,nvl(payment_realised_flag,'N') payment_realised_flag,payment_realised_on, "+
                  " ref_refund_inst_no ref_assess_inst_no,ref_refund_inst_date ref_assess_inst_date,remarks,nvl(payment_mode,'N') payment_mode,msg_file_name,nvl(ref_assess_tot_amt,ref_refund_tot_amt) edi_amt "+
                  " from GN_TH_INVOICE a,GN_T_EDI_MSG b "+
                  " WHERE  substr(REF_ENDORSEMENT_NO,-4) <> 'CHDE' "+ 
                  " and a.REF_REFUND_NO = b.REF_NO "+ 
                  " and REF_REFUND_NO is not null "+ 
                  " and type_of_transaction = 'E' "+ 
                  " and ref_REFUND_no in "+ 
                  " (select REF_NO from GN_T_EDI_MSG where substr(REF_NO, 1,1) ='R' ) "+
                  " ) "+
                  " where ref_tran_no like nvl('"+ref_tran_no+"',ref_tran_no) "+ 
                   " and nvl(vessel_no,'X') like nvl('"+vessel_no+"',vessel_no) "+ 
                   " and nvl(vessel_name,'X') like nvl('"+vessel_name+"',vessel_name) "+ 
                  " and agent_category like nvl('"+agent_category+"',agent_category) "+ 
                   " and agent_customer_id like nvl('"+agent_customer_id+"',agent_customer_id) "+ 
                   " and agent_customer_name like nvl('"+agent_customer_name+"',agent_customer_name) "+
                   " and payment_realised_flag like nvl('"+payment_realised_flag+"',payment_realised_flag) " +
                  " group by ref_tran_no,TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI'),vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,payment_realised_flag,payment_realised_on,ref_assess_inst_no,TO_CHAR(ref_assess_inst_date,'DD-MM-RRRR HH24:MI'),remarks,payment_mode,msg_file_name ) "+ 
                   " where edi_amt like nvl('"+edi_amt+"',edi_amt) and edi_amt > 0 AND payment_mode ='E') " +
                     " order by TO_date(ref_assessment_date,'DD-MM-RRRR HH24:MI') desc ";*/
        
        
        
        String q1= " select "+
                " ref_tran_no,ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,payment_realised_flag,payment_realised_on, "+
                " ref_assess_inst_no,ref_assess_inst_date,remarks,payment_mode,msg_file_name,edi_amt "+
                " from "+ 
                " ( "+ 
                " select ref_tran_no, "+
                " ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,DECODE(nvl(payment_realised_flag,'N'),'N','No','Y','Yes') "+
                " payment_realised_flag,to_char(payment_realised_on,'DD-MM-RRRR HH24:MI') "+
                " payment_realised_on, "+
                "  ref_assess_inst_no, "+
                " ref_assess_inst_date,remarks,DECODE(payment_mode,'E','EDI','P','PCS','S','DD/Cheque',NULL) "+ 
                " payment_mode,msg_file_name, "+
                " CASE WHEN  "+
                " (SELECT SUM(ADJUST_CFS_REFUND_AMT) FROM GN_ADJUST_CFS_END_VW WHERE CFS_NO = "+
                " ref_tran_no AND DBN_CRN_FLAG ='D') > 0 THEN "+
                " (SELECT SUM(ADJUST_CFS_REFUND_AMT) FROM GN_ADJUST_CFS_END_VW WHERE CFS_NO = "+
                " ref_tran_no AND DBN_CRN_FLAG ='D') "+
                " ELSE "+
                " edi_amt "+
                " END edi_amt "+
                " from  "+
                " ( "+
                " select ref_tran_no,TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI') "+
                " ref_assessment_date,vessel_no, "+
                " vessel_name,agent_category,agent_customer_id,agent_customer_name,payment_realised_flag,payment_realised_on, "+
                " ref_assess_inst_no,TO_CHAR(ref_assess_inst_date,'DD-MM-RRRR HH24:MI') "+
                " ref_assess_inst_date,remarks, "+
                " payment_mode,msg_file_name,sum(edi_amt) edi_amt "+
                " from  "+
                "  ( "+
                " select x.ref_cfs_no "+
                " ref_tran_no,(select max(m.ref_assessment_date) from gn_th_invoice m where m.ref_cfs_no = x.ref_cfs_no) ref_assessment_date," +
                " vessel_no,vessel_name,agent_category,agent_customer_id, "+
                " agent_customer_name,nvl(payment_realised_flag,'N') "+
                " payment_realised_flag,payment_realised_on,  "+
                " ref_assess_inst_no,ref_assess_inst_date,remarks,payment_mode,msg_file_name, "+
                " (nvl(ref_assess_tot_amt,0)-nvl(ref_refund_tot_amt,0))  edi_amt  "+
                "  from GN_TH_INVOICE x "+
                "  WHERE  substr(REF_CFS_NO,-3) <> 'CHD'  "+
                " and REF_CFS_NO is not null and type_of_transaction = 'A'  "+
                "  ) "+
                " where ref_tran_no like nvl('"+ref_tran_no+"',ref_tran_no)  "+
                " and nvl(vessel_no,'X') like nvl('"+vessel_no+"',vessel_no)  "+
                "  and nvl(vessel_name,'X') like nvl('"+vessel_name+"',vessel_name)  "+
                "  and agent_category like nvl('"+agent_category+"',agent_category)  "+
                " and agent_customer_id like nvl('"+agent_customer_id+"',agent_customer_id)  "+
                " and agent_customer_name like nvl('"+agent_customer_name+"',agent_customer_name)  "+
                " and to_char(ref_assessment_date,'dd-mm-rrrr hh24:mi') like "+
                " nvl('"+ref_assessment_date_s+"',ref_assessment_date)  "+
                " and payment_realised_flag like nvl('"+payment_realised_flag+"',payment_realised_flag)  "+
                "  and nvl(payment_realised_on,sysdate) like  "+
                " nvl('"+payment_realised_on_s+"',nvl(payment_realised_on,sysdate)) "+
                " and nvl(ref_assess_inst_no,'N') like "+
                " nvl('"+ref_assess_inst_no+"',nvl(ref_assess_inst_no,'N'))  "+
                " and nvl(ref_assess_inst_date,sysdate) like "+
                " nvl('"+ref_assess_inst_date_s+"',nvl(ref_assess_inst_date,sysdate))  "+
                " and nvl(payment_mode,'N') like nvl('"+paymentModeDesc+"',nvl(payment_mode,'N'))  "+
                " and ref_tran_no not in (select cfs_no from GN_ADJUST_CFS_END_VW WHERE "+
                " CFS_NO = ref_tran_no AND DBN_CRN_FLAG ='C') "+
                " group by ref_tran_no,TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI'),vessel_no,vessel_name, "+
                " agent_category,agent_customer_id,agent_customer_name,payment_realised_flag, "+
                "  payment_realised_on,ref_assess_inst_no,TO_CHAR(ref_assess_inst_date,'DD-MM-RRRR HH24:MI'), "+
                " remarks,payment_mode,msg_file_name  "+
                "  )  "+
                "  where edi_amt like nvl('"+edi_amt+"',edi_amt) and edi_amt > 0  "+
                " union  "+
                " select ref_tran_no, "+
                " ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name, "+
                " DECODE(nvl(payment_realised_flag,'N'),'N','No','Y','Yes') "+
                " payment_realised_flag,to_char(payment_realised_on,'DD-MM-RRRR HH24:MI') "+
                " payment_realised_on, "+
                "  ref_assess_inst_no, "+
                " ref_assess_inst_date,remarks,DECODE(payment_mode,'E','EDI','P','PCS','S','DD/Cheque',NULL) "+
                " payment_mode,msg_file_name, "+
                "  CASE WHEN  "+
                " (SELECT SUM(ADJUST_CFS_REFUND_AMT) FROM GN_ADJUST_CFS_END_VW WHERE "+
                " ENDORSEMENT_NO IN (SELECT DISTINCT REF_ENDORSEMENT_NO FROM GN_TH_INVOICE WHERE "+
                " REF_REFUND_NO = ref_tran_no ) AND DBN_CRN_FLAG ='C') > 0 THEN "+
                " (SELECT SUM(ADJUST_CFS_REFUND_AMT) FROM GN_ADJUST_CFS_END_VW WHERE "+
                " ENDORSEMENT_NO IN (SELECT DISTINCT REF_ENDORSEMENT_NO FROM GN_TH_INVOICE WHERE "+
                " REF_REFUND_NO = ref_tran_no ) AND DBN_CRN_FLAG ='C') "+
                "  ELSE "+
                " edi_amt  "+
                "  END edi_amt  "+
                "  from  "+
                " (  "+
                " select ref_tran_no,TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI')  "+
                " ref_assessment_date,vessel_no,vessel_name,agent_category, "+
                " agent_customer_id,agent_customer_name,payment_realised_flag,payment_realised_on, "+
                " ref_assess_inst_no,TO_CHAR(ref_assess_inst_date,'DD-MM-RRRR HH24:MI')  "+
                " ref_assess_inst_date,remarks,payment_mode,  "+
                "  msg_file_name,sum(edi_amt) edi_amt  "+
                " from (  "+
                "  select ref_refund_no ref_tran_no,(select max(m.ref_refund_date) from gn_th_invoice m where m.ref_refund_no = a.ref_refund_no)  "+
                " ref_assessment_date,a.vessel_no,a.vessel_name,agent_category,agent_customer_id,agent_customer_name,nvl(payment_realised_flag,'N') "+
                " payment_realised_flag,payment_realised_on,  "+
                " ref_refund_inst_no ref_assess_inst_no,ref_refund_inst_date "+
                " ref_assess_inst_date,remarks, "+
                "  nvl(payment_mode,'N') payment_mode,msg_file_name, "+
                "  (nvl(ref_refund_tot_amt,0) - nvl(ref_assess_tot_amt,0)) edi_amt "+
                "  from GN_TH_INVOICE a,GN_T_EDI_MSG b  "+
                "  WHERE  substr(REF_ENDORSEMENT_NO,-4) <> 'CHDE'  "+
                "  and a.REF_REFUND_NO = b.REF_NO  "+
                "  and REF_REFUND_NO is not null  "+
                "  and type_of_transaction = 'E'  "+
                "  and ref_REFUND_no in  "+
                "  (select REF_NO from GN_T_EDI_MSG where substr(REF_NO, 1,1) ='R' )  "+
                "  )  "+
                "  where ref_tran_no like nvl('"+ref_tran_no+"',ref_tran_no)  "+
                " and nvl(vessel_no,'X') like nvl('"+vessel_no+"',vessel_no)  "+
                " and nvl(vessel_name,'X') like nvl('"+vessel_name+"',vessel_name)  "+
                "  and agent_category like nvl('"+agent_category+"',agent_category)  "+
                "  and agent_customer_id like nvl('"+agent_customer_id+"',agent_customer_id)  "+
                " and agent_customer_name like nvl('"+agent_customer_name+"',agent_customer_name)  "+
                " and to_char(ref_assessment_date,'dd-mm-rrrr hh24:mi') like "+
                " nvl('"+ref_assessment_date_s+"',ref_assessment_date)  "+
                "  and payment_realised_flag like nvl('"+payment_realised_flag+"',payment_realised_flag)  "+
                "  and nvl(payment_realised_on,sysdate) like  "+
                " nvl('"+payment_realised_on_s+"',nvl(payment_realised_on,sysdate)) "+
                " and nvl(ref_assess_inst_no,'N') like "+
                " nvl('"+ref_assess_inst_no+"',nvl(ref_assess_inst_no,'N'))  "+
                " and nvl(ref_assess_inst_date,sysdate) like "+
                " nvl('"+ref_assess_inst_date_s+"',nvl(ref_assess_inst_date,sysdate))  "+
                " and nvl(payment_mode,'N') like nvl('"+paymentModeDesc+"',nvl(payment_mode,'N'))  "+
                " group by ref_tran_no,TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI'),vessel_no,vessel_name, "+
                " agent_category,agent_customer_id,agent_customer_name,payment_realised_flag,payment_realised_on, "+
                " ref_assess_inst_no,TO_CHAR(ref_assess_inst_date,'DD-MM-RRRR HH24:MI'), "+
                " remarks,payment_mode,msg_file_name  "+
                " )  "+
                " where edi_amt like nvl('"+edi_amt+"',edi_amt) and edi_amt > 0 AND payment_mode ='E')  "+
                //" order by TO_date(ref_assessment_date,'DD-MM-RRRR HH24:MI') desc ";
                " order by ref_assessment_date desc ";
        
        
        
        
        System.out.println("Payment Clearance Query--->"+q1);    
        
        String[] params = new String[]{ob[ob.length-2],ob[ob.length-1]};

        Object[] ret = ModelUtil.getNativeRangeQuery(em, q1, params);
        
        @SuppressWarnings("unchecked")
        ArrayList<Object> resultList = (ArrayList<Object>)ret[0];
    
        ArrayList<Object> list = new ArrayList<Object>();
        for(int i=0;i<resultList.size();i++)
        {
            CounterPaymentEBean c = new CounterPaymentEBean();
            c=(CounterPaymentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"ref_tran_no","ref_assessment_date_s","vessel_no","vessel_name","agent_category","agent_customer_id","agent_customer_name","payment_realised_flag","payment_realised_on_s","ref_assess_inst_no","ref_assess_inst_date_s","remarks","paymentModeDesc","msg_file_name","edi_amt"},CounterPaymentEBean.class.getName());
            if(c.getRef_assess_inst_no()==null || c.getRef_assess_inst_no().equals(" ") || c.getRef_assess_inst_no().equals(""))
            {
                String test=c.getMsg_file_name();
                System.out.println(test);
                c.setRef_assess_inst_no(c.getMsg_file_name());
                c.setMsg_file_name(c.getMsg_file_name());
            }
            list.add(c);
        }
        list.add(ret[1]);
        return list;
    }
    
}
