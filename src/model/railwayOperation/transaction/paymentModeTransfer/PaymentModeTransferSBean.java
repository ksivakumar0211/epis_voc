package model.railwayOperation.transaction.paymentModeTransfer;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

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

import model.portOperation.transaction.assessment.ConfirmationAdvAssChargesCargoDetailEBean;
import model.portOperation.transaction.assessment.ConfirmationAdvAssChargesHeaderEBean;
import model.portOperation.transaction.wharfageEndorsement.PortEndorsementCargoDetailPojo;
import model.portOperation.transaction.wharfageEndorsement.PortEndorsementHeaderPojo;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PaymentModeTransferSBean
 */
@Stateless
public class PaymentModeTransferSBean implements PaymentModeTransferSBeanRemote, PaymentModeTransferSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	 EntityManager em;
	
    public PaymentModeTransferSBean() {
    }
    
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		05-DEC-2012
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
	* Date of Creation:		05-DEC-2012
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
	* Date of Creation:		05-DEC-2012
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
		
		
		
		
		
		
		/*  ConfirmationAdvAssChargesHeaderEBean cnfHeader=new ConfirmationAdvAssChargesHeaderEBean();	
		    try{
			String pk = null;			
            pk = cntrPayEBean.getTransaction_no();  

    		em.merge(cntrPayEBean);
    		em.flush();
                      
			if (cntrPayEBean.getPayment_mode().equals("E") && cntrPayEBean.getRef_refund_tot_amt() != "0") 
			{
				
				 * Code to generate EDI Messages
				 * NB - if Assessment amount > Endorsement amount refund amount is positive , hence a .crn file is created 
				 * 		if Assessment amount < Endorsement amount refund amount is negative , hence a .dbm file is created 
				 * ------Start----  
				 
				Object[] objt = {pk};
				CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
				
				 The following block of code decides which type of file is to be generated - Start 
				String fileExtn = "";
				if(counterPaymentEBean != null){
					if(counterPaymentEBean.getRef_refund_tot_amt() != null || 
							counterPaymentEBean.getRef_refund_tot_amt().length()>0)
					{
						if(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) > 0)
						{
							fileExtn = ".crn";
						}
						else if (Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) < 0)
						{
							fileExtn = ".dbn";
						}
					}
				}
				 The above block of code decides which type of file is to be generated - End 
			
				Object retObj = this.returnEDIMsgForWharfageEndorsement(counterPaymentEBean);
				String msg = retObj.toString();
				String filename = msg.substring(17, 25);
				String dirName = EjbProperties
						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
				String fileName = filename + fileExtn;
							
				if(fileExtn.length() != 0)
				{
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
					} 
					catch (IOException e) {
						e.printStackTrace();
					}
					cntrPayEBean.setMsg_file_name(fileName);
					cntrPayEBean.setMsg_generated_on(new Date());
				}
				----End----
			}
			if(cntrPayEBean.getPayment_mode().equalsIgnoreCase("P"))
			{
				//XML Generation for PCS Mode
				String cnfasc="SELECT c FROM ConfirmationAdvAssChargesHeaderEBean c WHERE c.port_assessment_no=?1";
				Query query = em.createQuery(cnfasc);
				query.setParameter(1,cntrPayEBean.getRef_cfs_no());
		
				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
				
				ArrayList cargoList = new ArrayList();
				if(holder.size() > 0)
				{
					cnfHeader=(ConfirmationAdvAssChargesHeaderEBean) holder.get(0);
					cargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(cnfHeader.getCargoList().toArray(), ConfirmationAdvAssChargesCargoDetailEBean.class.getName());
					
					String documentNo=cnfHeader.getCnfasc_document_number();

					// Header : Start
				
					ArrayList cargoDetailList=new ArrayList();
					PortEndorsementHeaderPojo headerPojo=new PortEndorsementHeaderPojo();
					
					headerPojo.setRecordType("F");
					headerPojo.setVCN(cnfHeader.getVcn());
					headerPojo.setPortGeneratedAssessmentNumber(cnfHeader.getPort_assessment_no());
					headerPojo.setAssessmentDate(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getAssessment_date()));
					headerPojo.setValidDateTime(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getValid_till_dt()));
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
					// Header : End
					// Cargo Detail : Start
				
					for(int i=0;cargoList != null && i<cargoList.size();i++)
					{
						ConfirmationAdvAssChargesCargoDetailEBean cargoDetail=(ConfirmationAdvAssChargesCargoDetailEBean) cargoList.get(i);
						PortEndorsementCargoDetailPojo detailPojo=new PortEndorsementCargoDetailPojo();
						
						detailPojo.setRecordType(cargoDetail.getRecord_type());
						detailPojo.setRecordNumber(cargoDetail.getRecord_number());
						detailPojo.setServiceType(cargoDetail.getService_type());
						detailPojo.setSubServiceType(cargoDetail.getSub_service_type());
						detailPojo.setQuantity1(cargoDetail.getQuantity_weight1());
						detailPojo.setUnitOfMeasurement1(cargoDetail.getUom1());
						detailPojo.setQuantity2(cargoDetail.getQuantity_weight2());
						detailPojo.setUnitOfMeasurement2(cargoDetail.getUom2());
						detailPojo.setCargoValue(cargoDetail.getCargo_value_cif_fob());
						detailPojo.setNoOfPackage(cargoDetail.getNo_of_package());
						detailPojo.setPackageType(cargoDetail.getType_of_package());
						detailPojo.setDemurrageWt(cargoDetail.getWeight_demurrage());
						detailPojo.setDemurrageUOM(cargoDetail.getUom_demurrage());
						detailPojo.setDemurrageDateCalculate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getDate_demurrage_paid()));
						detailPojo.setRate(cargoDetail.getRate());
						detailPojo.setLandingDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getGeneral_landing_date()));
						detailPojo.setLastFreeDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getLast_free_date()));
						detailPojo.setServiceAmt(cargoDetail.getService_amount());
						detailPojo.setRebateRate(cargoDetail.getRebate_rate());
						detailPojo.setRebateAmount(cargoDetail.getRebate_tot_amount());
						detailPojo.setWharfageEntNum(cargoDetail.getWharfage_entry_no());
						detailPojo.setServiceAmtAftRebate(cargoDetail.getService_amount_after_rebate());
						cargoDetailList.add(detailPojo);
					}//End of For Loop	
					// Cargo Detail : End

					Object[] ob=new Object[]{headerPojo,cargoDetailList};

					XStream xstream = this.getXstreamObject();
					xstream.alias("ConfirmAsstOfCharges", Object[].class);
					xstream.alias("ConfirmOfChargesHeader", PortEndorsementHeaderPojo.class);
					xstream.alias("ServicesDetails", List.class);
					xstream.alias("CargoService", PortEndorsementCargoDetailPojo.class);
					String createdXML = xstream.toXML(ob);
					StringBuffer wrapper = new StringBuffer(
							"<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n");
					wrapper.append(createdXML);		
					String strxml = wrapper.toString();
					System.out.println(wrapper);
					
					String fileNames = "CNFASC-"+documentNo+".xml";
					String dirNames = EjbProperties
						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
				
					File dir = new File(dirNames);
					if (dir.exists()) {
						System.out.println("Directory already exists");
					} 
					else {
						System.out.println("New Directory creation");
						dir.mkdirs();
					}
					File actualFile = new File(dir, fileNames);
					if (actualFile.createNewFile())
						System.out.println("File is created");
					try {
						BufferedWriter out = new BufferedWriter(new FileWriter(
								actualFile));
					out.write(strxml);
					out.close();
					} 
					catch (IOException e) {
						e.printStackTrace();
					}
					cntrPayEBean.setMsg_file_name(fileNames);
					cntrPayEBean.setMsg_generated_on(new Date());
				}//End Of inner If Structure
			}//End of Outer If Structure
//			String sql = "select i " +
//       		     "from InvoiceModeTransferEBean i " +
//       		     "where i.new_mode is null " +
//       		     "and i.transaction_no = ?1";
//	       Query q = em.createQuery(sql);
//	       q.setParameter(1, pk);
//	       ArrayList<Object> resultList = (ArrayList<Object>) q.getResultList();
//	       
//	       if(resultList.size() > 0){  
//				
//				String sqlUpdate = "update GN_TH_INVOICE_MODE_TRANSFER " +
//							 "set NEW_MODE = ?1, " +
//							 "OLD_MODE = ?2 " +
//							 "where TRANSACTION_NO = ?3";
//				
//				Query query = em.createNativeQuery(sqlUpdate);
//				query.setParameter(1,cntrPayEBean.getPayment_mode());
//				query.setParameter(2,mode);
//				query.setParameter(3,cntrPayEBean.getTransaction_no() );
//				
//				query.executeUpdate();
//				em.flush();
//            }			
			return new String[] { "success",cntrPayEBean.getTransaction_no()};				
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
*/	}
	
	
	/*********************************************************************
	*
	* Method Name:			editPCStoCHDD
	* Date of Creation:		05-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	
	@SuppressWarnings({ "unchecked", "rawtypes", "static-access", "null" })
	@Override
	public Object editPCStoCHDD(Object obj) {
		
		CounterPaymentEBean cntrPayEBean = (CounterPaymentEBean) obj;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement ps = null;
	
		try {
			ps = conn.prepareStatement("UPDATE GN_TH_INVOICE SET  PAYMENT_MODE = ?  WHERE REF_CFS_NO =?");
			ps.setString(1,"S");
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
	* Date of Creation:		05-DEC-2012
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
		
		
/*		String 	q = ("select a "+
				   " from CounterPaymentEBean a" +
				//   " LEFT OUTER JOIN a.invoiceModeTransferEBean b "+
				   " where nvl(a.payment_realised_flag,'N') != 'Y' "+
				   " And a.payment_mode = 'P'"+
				   " And a.type_of_transaction = 'A'"+
				   " And (UPPER(nvl(a.vessel_no,'')) LIKE ?1 or UPPER(nvl(a.vessel_no,'')) is null)"+
				   " And (UPPER(nvl(a.vessel_name,'')) LIKE ?2 or UPPER(nvl(a.vessel_name,'')) is null)"+
				   " And UPPER(nvl(a.ref_cfs_no,'')) LIKE ?3 "+
				   " And UPPER(nvl(decode(a.payment_mode,'E','EDI','P','PCS'),'')) LIKE ?4"+
				   " And UPPER(nvl(a.agent_customer_name,'')) LIKE ?5"+
				   " And (nvl(to_char(a.msg_generated_on,'DD-MM-RRRR'),'') LIKE ?6 or  nvl(to_char(a.msg_generated_on,'DD-MM-RRRR'),'') is null)"+
				   " ORDER BY a.created_on DESC");
		query = em.createQuery(q);
		
		query.setParameter(1, vesselNo);
		query.setParameter(2, vesselName);
		query.setParameter(3, cfsNo);
		query.setParameter(4, paymentMode);
		query.setParameter(5, agentName);
		query.setParameter(6, msgGeneratedOn);*/
		
		String q= "select ref_tran_no, TO_CHAR(ref_assessment_date,'DD-MM-RRRR HH24:MI') ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,"+
				  "	sum(edi_amt) edi_amt"+
				  " from ("+ 
				  " select nvl(ref_cfs_no,ref_refund_no) ref_tran_no,ref_assessment_date,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name, "+
				  //" nvl(ref_assess_tot_amt,ref_refund_tot_amt) edi_amt "+
				  " (nvl(ref_assess_tot_amt,0)-nvl(ref_refund_tot_amt,0)) edi_amt "+
				  " from GN_TH_INVOICE "+
				  " WHERE  UPPER(payment_mode)= 'P' "+ 
				  " and substr(REF_CFS_NO,-4) <> 'CHDA' "+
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
	
	public static XStream getXstreamObject()
	{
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
	
	/*********************************************************************
   	*
   	* Method Name:			getCounterPaymentEBean
   	* Date of Creation:		07-DEC-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	   	
   	private Object getCounterPaymentEBean(Object obj) {
   		
   		Object ob[] = (Object [])obj;
   		
   		Query query = em
				.createQuery(" SELECT cp " 
						+ " FROM CounterPaymentEBean cp " 
						+ " WHERE cp.transaction_no = ?1 ");
		
   		query.setParameter(1, ob[0].toString()); // Ref_CFS_Number
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		CounterPaymentEBean counterPaymentEBean = new CounterPaymentEBean();
		if(resultList.size() != 0){
     	counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		}
   		return counterPaymentEBean;		
   	}
   	
	/*********************************************************************
   	*
   	* Method Name:			returnEDIMsgForWharfageEndorsement
   	* Date of Creation:		07-DEC-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
   	
	private Object returnEDIMsgForWharfageEndorsement(Object obj) {
		CounterPaymentEBean wharfEndEBean = (CounterPaymentEBean)obj;
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:	
		
		    Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				/* The following block of code decides which type of file is to be generated - Start */
				String fileType = "";
				
				if(Double.parseDouble(wharfEndEBean.getRef_refund_tot_amt()) > 0)
				{
					fileType = "CRN";
				}
				else if (Double.parseDouble(wharfEndEBean.getRef_refund_tot_amt()) < 0)
				{
					fileType = "DBN";
				}
				/* The above block of code decides which type of file is to be generated - End */
				
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, fileType);
				String portBankName=(wharfEndEBean.getPorts_bank_name()).substring(0,3);
				System.out.println("Output :"+portBankName);
				cs.setString(3, (wharfEndEBean.getPorts_bank_name()).substring(0,3));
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
		if(wharfEndEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(wharfEndEBean.getAgent_customer_id());	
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
			if(wharfEndEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(wharfEndEBean.getAgent_customer_name());	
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
			if(wharfEndEBean.getBank_account_type()==null){
				account_type.append("");
			}else{
				account_type.append(wharfEndEBean.getBank_account_type());	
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
			if(wharfEndEBean.getBank_ac_no()==null){
				account_no.append("");
			}else{
				account_no.append(wharfEndEBean.getBank_ac_no());	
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
			if(wharfEndEBean.getVessel_no()==null){
				vessel_no.append("");
			}else{
				vessel_no.append(wharfEndEBean.getVessel_no());	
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
			if(wharfEndEBean.getVessel_name()==null)
			{
				vessel_name.append("");
			}else{
				vessel_name.append(wharfEndEBean.getVessel_name());	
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
			if(wharfEndEBean.getVcn()==null){
				vessel_no.append("");
			}else{
				vessel_no.append(wharfEndEBean.getVcn());	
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
		
		// Start of Endorsement Number Preparation:	
			StringBuffer endorsement_number=new StringBuffer();
							
			if(wharfEndEBean.getRef_endorsement_no()== null)
			{
				endorsement_number.append("");
			}
			else {
				endorsement_number.append(wharfEndEBean.getRef_endorsement_no());
			}
			int endorsement_number_length = endorsement_number.length();
			if(endorsement_number.length()>20)
			{
				endorsement_number.subSequence(0,19);
			}else{
				for(int i=0;i<(20-endorsement_number_length);i++){
					endorsement_number.append(" ");
				}
			}
			finalValueString.append(endorsement_number);

		// End of Endorsement Number Preparation:
		
			
		// Start of Endorsement Date Preparation:
			SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
			String endorsement_date_s = s1.format(wharfEndEBean.getRef_endorsement_date());
				
			StringBuffer endorsement_date=new StringBuffer();
			endorsement_date.append(endorsement_date_s);
			int endorsement_date_length = endorsement_date.length();
			if(endorsement_date.length()>8)
			{
				endorsement_date.subSequence(0,7);
			}else{
				for(int i=0;i<(8-endorsement_date_length);i++){
					endorsement_date.append(" ");
				}
			}
			finalValueString.append(endorsement_date);

		// End of Endorsement Date Preparation:	
			
		// Start of Amount Preparation:	
			StringBuffer amount=new StringBuffer();
			StringBuffer amountBuff =new StringBuffer();
			
			double amt = Double.parseDouble(wharfEndEBean.getRef_refund_tot_amt());
			if(amt<0) amt= amt * -1;
			
			amount.append(amt);
			int amount_length = amount.length();
			
			
			if(amt<0) amt= amt * -1;
			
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
//			SimpleDateFormat s2 = new SimpleDateFormat("ddMMyyyy");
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
				

		Query query = em.createQuery(" select s from CounterPaymentEBean s where s.ref_cfs_no LIKE ?1 " +
										" AND type_of_transaction = 'A' and (REF_ASSESS_TOT_AMT > 0 or REF_REFUND_TOT_AMT > 0) ");
		query.setParameter(1, cfsNo);


		return (ArrayList<CounterPaymentEBean>) query.getResultList();
	}
	
}
