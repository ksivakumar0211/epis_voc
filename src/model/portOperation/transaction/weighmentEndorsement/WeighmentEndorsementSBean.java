package model.portOperation.transaction.weighmentEndorsement;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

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
import model.portOperation.transaction.assessment.PortAssessmentCargoDetailPojo;
import model.portOperation.transaction.assessment.PortAssessmentHeaderEBean;
import model.portOperation.transaction.assessment.PortAssessmentHeaderPojo;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementHeaderEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

/**
 * Session Bean implementation class WeighmentEndorsementSBean
 */
@Stateless

public class WeighmentEndorsementSBean implements WeighmentEndorsementSBeanRemote, WeighmentEndorsementSBeanLocal {

	@PersistenceContext 	
	EntityManager em;

	public WeighmentEndorsementSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Object filteredShow(Object ob) {
		// TODO Auto-generated method stub
		
		String[] param = (String[])ob;
		
		String ref_endorsement_no="%"+param[0]+"%";
		String appl_name_desc="%"+param[1]+"%";
		String vcn="%"+param[2]+"%";
		String vesselNo="%"+param[3]+"%";
		String vesselName="%"+param[4]+"%";
		String status="%"+param[5]+"%";
		
		String zone=param[7];
		
		String s=" SELECT p " +
				 " FROM WeighmentEndorsementEBean p " +
				 " WHERE NVL(UPPER(p.ref_endorsement_no),' ') LIKE ?1 " +
				 " AND NVL(UPPER(DECODE(p.appl_name,'IA_EA','Import/Export Application','REQCOC','Wharfage Charges')),' ') LIKE ?2 " +
				 " AND NVL(UPPER(p.vcn),' ') LIKE ?3 " +
				 " AND NVL(UPPER(p.vessel_no),' ') LIKE ?4 " +
				 " AND NVL(UPPER(p.vessel_name),' ') LIKE ?5 " +
				 " AND UPPER(NVL(DECODE(p.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?6 "+
				 " AND p.zone_id =?7 "+
				" ORDER BY p.created_on DESC ";
		
		Query query = em.createQuery(s);
		query.setParameter(1, ref_endorsement_no.toUpperCase());
		query.setParameter(2, appl_name_desc.toUpperCase());
		query.setParameter(3, vcn.toUpperCase());
		query.setParameter(4, vesselNo.toUpperCase());
		query.setParameter(5, vesselName.toUpperCase());
		query.setParameter(6, status.toUpperCase());
		query.setParameter(7, zone.toUpperCase());
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
	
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
		Connection conn = null;
		CallableStatement cs = null;
		try {
					
			WeighmentEndorsementEBean header=(WeighmentEndorsementEBean) obj;
			
			String pk="";
			String billNo = "";
			
			pk = this.getPrimaryKey(header.getZone_id());
			billNo = this.GenerateBillNo();
			
			header.setRef_endorsement_no(pk);
			header.setRef_cfs_no(pk);
			header.setStatus_flag("D");
			header.setRef_endorsement_date(new Date());
			header.setBill_no(billNo);
			//header.setRef_assessment_date_s());
			header.setEndorsed_flag("N");
			String currentDate=ModelUtil.dateYYYYToString(new Date());
			em.persist(header);
			em.flush();
			
			conn = ModelUtil.getDSConnection();
			cs = conn.prepareCall("{call PO_PROCESS_PKG.proc_weighment_endorsement(?,?,?,?)}");
			
			cs.setString(1, header.getRef_endorsement_no());
			System.out.println("date string : "+header.getRef_endorsement_date_s());
			System.out.println("date : "+header.getRef_endorsement_date());
			cs.setString(2, header.getRef_endorsement_date_s());
			cs.setString(3,header.getAppl_no() );
			cs.setString(4, header.getCreated_by());
			cs.execute();
			cs.close();
			conn.close();
			
			
			return new String[] { "success", pk };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			try {
				cs.close();
				conn.close();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
			eMsg=e.getMessage();
			/* Added by Soumita for Error handling */
			
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			
			/* Adding Ends : Soumita */
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object confirm(Object obj) {
		
		try {
			
			WeighmentEndorsementEBean header=(WeighmentEndorsementEBean) obj;
			
			String pk="";
			
			pk = header.getRef_endorsement_no();
			
//			header.setRef_endorsement_no(pk);
//			header.setRef_refund_no(pk);
			header.setStatus_flag("S");
//			header.setRef_endorsement_date(new Date());
//			header.setRef_refund_date(new Date());
						
			
			/*if(!header.getPayment_mode().equals("S"))			//** Refund DD flag will be null for EDI/PCS **//*
				header.setRef_refund_dd_cash_chq_flg(null);*/
			
			em.merge(header);
			em.flush();
			
			return new String[] {"success", header.getRef_endorsement_no()};
		}
		catch (Exception e) {
			
			try {
				
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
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
	
	private String getPrimaryKey(String zoneId) {
		
		try {
			String query="SELECT PO_PROCESS_PKG.GEN_PO_ENDORSE_NO_FN_WEIGHMENT(?1) from dual";
			Query q=em.createNativeQuery(query);
			q.setParameter(1, zoneId);
			@SuppressWarnings("rawtypes")
			ArrayList valueList=(ArrayList) q.getResultList();
			return valueList.get(0).toString();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	
	}
	
	@Override
	public Object getByPK(Object obj) {
		WeighmentEndorsementEBean header=em.find(WeighmentEndorsementEBean.class, obj.toString());
		return header;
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
	
	private String GenerateBillNo() {
		try {
			String query="SELECT PO_PROCESS_PKG.GEN_PO_BILL_NO_FN_WEIGH_END() from dual";
			Query q=em.createNativeQuery(query);
			@SuppressWarnings("rawtypes")
			ArrayList valueList=(ArrayList) q.getResultList();
			return valueList.get(0).toString();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Object lookUpApplicationNo(Object ob) {
		
		Object[] param=(Object[]) ob;
		Query query = em.createQuery("SELECT p FROM PortAssessmentApplicationNoViewEBean p WHERE p.appl_name=?1 AND p.zone_id=?2");
		query.setParameter(1, param[0]);
		query.setParameter(2, param[1]);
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
	
	@Override
	public Object lookUpBillToParty(Object ob) {
		Query query = em.createQuery("SELECT p FROM AgentRegistrationEBean p");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object edit(Object obj) {
		WeighmentEndorsementEBean header=(WeighmentEndorsementEBean) obj;
		try{
            
            
            /*
			 * NUMERIC FIELDS
			 * REF_CFS_AMEND_NO, ASSESS_QTY_IN_TON, RATE_ASSESS, REF_ASSESS_AMT, REF_ASSESS_ST,
			 *  REF_ASSESS_EDU_CESS, REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT, 
			 *  ACTUAL_QTY_IN_TON, RATE_ACTUAL, REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS, 
			 *  REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT, REF_REFUND_AMT, REF_REFUND_ST,
			 *   REF_REFUND_EDU_CESS, REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT, */
            
            	if(header.getRef_cfs_amend_no() != null){
				if(header.getRef_cfs_amend_no().equals("") && header.getRef_cfs_amend_no() != null){
					header.setRef_cfs_amend_no("0");
				}
				}
				if(header.getAssess_qty_in_ton() != null && header.getAssess_qty_in_ton().equals("")){
					header.setAssess_qty_in_ton("0");
				}
				if(header.getRate_assess()!= null && header.getRate_assess().equals("")){
					header.setRate_assess("0");
				}
				if(header.getRef_assess_amt() != null && header.getRef_assess_amt().equals("")){
					header.setRef_assess_amt("0");
				}
				if( header.getRef_assess_st() != null && header.getRef_assess_st().equals("")){
					header.setRef_assess_st("0");
				}
				if(header.getRef_assess_edu_cess() != null && header.getRef_assess_edu_cess().equals("") ){
					header.setRef_assess_edu_cess("0");
				}
				if(header.getRef_assess_h_edu_cess() != null && header.getRef_assess_h_edu_cess().equals("") ){
					header.setRef_assess_h_edu_cess("0");
				}
				if(header.getRef_assess_tds() != null && header.getRef_assess_tds().equals("")){
					header.setRef_assess_tds("0");
				}
				if(header.getRef_assess_tot_amt() != null && header.getRef_assess_tot_amt().equals("")){
					header.setRef_assess_tot_amt("0");
				}
				if(header.getActual_qty_in_ton() != null && header.getActual_qty_in_ton().equals("")){
					header.setActual_qty_in_ton("0");
				}
				if(header.getRate_actual() != null && header.getRate_actual().equals("")){
					header.setRate_actual("0");
				}
				if( header.getRef_actual_amt() != null && header.getRef_actual_amt().equals("")){
					header.setRef_actual_amt("0");
				}
				if( header.getRef_actual_st() != null && header.getRef_actual_st().equals("")){
					header.setRef_actual_st("0");
				}
				if(header.getRef_actual_edu_cess() != null && header.getRef_actual_edu_cess().equals("") ){
					header.setRef_actual_edu_cess("0");
				}
				if(header.getRef_actual_h_edu_cess() != null && header.getRef_actual_h_edu_cess().equals("")){
					header.setRef_actual_h_edu_cess("0");
				}
				if(header.getRef_actual_tds() != null && header.getRef_actual_tds().equals("")  ){
					header.setRef_actual_tds("0");
				}
				if(header.getRef_actual_tot_amt() != null && header.getRef_actual_tot_amt().equals("")){
					header.setRef_actual_tot_amt("0");
				}
				if( header.getRef_refund_amt() != null && header.getRef_refund_amt().equals("")){
					header.setRef_refund_amt("0");
				}
				if(header.getRef_refund_st() != null && header.getRef_refund_st().equals("")){
					header.setRef_refund_st("0");
				}
				if(header.getRef_refund_edu_cess() != null && header.getRef_refund_edu_cess().equals("") ){
					header.setRef_refund_edu_cess("0");
				}
				if(header.getRef_refund_h_edu_cess() != null && header.getRef_refund_h_edu_cess().equals("") ){
					header.setRef_refund_h_edu_cess("0");
				}
				if(header.getRef_refund_tds() != null && header.getRef_refund_tds().equals("") ){
					header.setRef_refund_tds("0");
				}
				if(header.getRef_refund_tot_amt() != null && header.getRef_refund_tot_amt().equals("")){
					header.setRef_refund_tot_amt("0");
				}
				em.merge(header);
				em.flush();
				
//				
//			if (header.getPayment_mode().equals("E") && header.getRef_refund_tot_amt() != "0") {
//				/*
//				 * Code to generate EDI Messages
//				 * NB - if Assessment amount > Endorsement amount refund amount is positive , hence a .crn file is created 
//				 * 		if Assessment amount < Endorsement amount refund amount is negative , hence a .dbm file is created 
//				 * ------Start----  
//				 */
//				String pk="";
//				pk = header.getRef_endorsement_no();
//				Object[] objt = {pk};
//				CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
//				
//				/* The following block of code decides which type of file is to be generated - Start */
//				String fileExtn = "";
//				
//				if(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) > 0)
//				{
//					fileExtn = ".crn";
//				}
//				else if (Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) < 0)
//				{
//					fileExtn = ".dbn";
//				}
//				/* The above block of code decides which type of file is to be generated - End */
//				
//				
//				Object retObj = this.returnEDIMsgForWeighmentEndorsement(counterPaymentEBean);
//				String msg = retObj.toString();
//				String filename = msg.substring(17, 25);
//				String dirName = EjbProperties
//						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//				String fileName = filename + fileExtn;
//				
//				if(fileExtn.length() != 0)
//				{
//					File dir = new File(dirName);
//					if (dir.exists()) {
//						System.out.println("Directory already exists");
//	
//					} else {
//						System.out.println("New Directory creation");
//						dir.mkdirs();
//					}
//					File actualFile = new File(dir, fileName);
//					if (actualFile.createNewFile())
//						System.out.println("File is created");
//					try {
//						BufferedWriter out = new BufferedWriter(new FileWriter(
//								actualFile));
//						String outText = msg.toString();
//						out.write(outText);
//						out.close();
//					} catch (IOException e) {
//						e.printStackTrace();
//					}
//				}
				/*----End----*/
				
//			}
					
			//return new String[] {"success", header.getRef_assessment_no()};
				return null;
		}
		catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			/* Added by Soumita for Error handling */
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			/* Adding Ends : Soumita */
			return new String[] { "err", eMsg };
		}	
	}
	
	@Override
	public Object ediPCSGeneration(Object obj) throws IOException {
		
		try {
			
			/****************************************************************
			 * EDI PAYMENT BLOCKED ACCORDING TO REQUIRMENT : AYAN 16/01/2013
			 ****************************************************************/
		
			WeighmentEndorsementEBean header=(WeighmentEndorsementEBean) obj;
			
//			if (header.getStatus_flag().equals("S") && header.getPayment_mode().equals("E") && header.getRef_refund_tot_amt() != "0") {
////		/*
////		 * Code to generate EDI Messages
////		 * NB - if Assessment amount > Endorsement amount refund amount is positive , hence a .crn file is created 
////		 * 		if Assessment amount < Endorsement amount refund amount is negative , hence a .dbm file is created 
////		 * ------Start----  
////		 */
//			String pk="";		pk = header.getRef_endorsement_no();
//			Object[] objt = {pk};
//			CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
//			
//			/* The following block of code decides which type of file is to be generated - Start */
//			String fileExtn = "";
//			
//			if(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) > 0)
//			{
//				fileExtn = ".crn";
//			}
//			else if (Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) < 0)
//			{
//				fileExtn = ".dbn";
//			}
//			/* The above block of code decides which type of file is to be generated - End */
//			
//			
//			Object retObj = this.returnEDIMsgForWeighmentEndorsement(counterPaymentEBean);
//			String msg = retObj.toString();
//			String filename = msg.substring(17, 25);
//			String dirName = EjbProperties
//					.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//			String fileName = filename + fileExtn;
//			
//			if(fileExtn.length() != 0)
//			{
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
//			/*----End----*/
//			
//			}

			/****************************************************************
			 * PCS PAYMENT BLOCKED ACCORDING TO REQUIRMENT : AYAN 16/01/2013
			 ****************************************************************/

			// PCS Payment : START
//			if(header.getStatus_flag().equals("S") && header.getPayment_mode().equals("P"))
//			{
//				String cnfasc="SELECT c FROM ConfirmationAdvAssChargesHeaderEBean c WHERE c.port_assessment_no=?1";
//				Query query = em.createQuery(cnfasc);
//				query.setParameter(1,header.getRef_assessment_no());
//				@SuppressWarnings("unchecked")
//				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//				ConfirmationAdvAssChargesHeaderEBean cnfHeader=new ConfirmationAdvAssChargesHeaderEBean();
//				ArrayList cargoList = new ArrayList();
//				if(holder.size() > 0)
//				{
//					cnfHeader=(ConfirmationAdvAssChargesHeaderEBean) holder.get(0);
//					cargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(cnfHeader.getCargoList().toArray(), ConfirmationAdvAssChargesCargoDetailEBean.class.getName());
//					
//					String documentNo=cnfHeader.getCnfasc_document_number();
//				//}
//				// Header : Start
//				
//				ArrayList cargoDetailList=new ArrayList();
//				PortAssessmentHeaderPojo headerPojo=new PortAssessmentHeaderPojo();
//				
//				headerPojo.setRecordType("F");
//				headerPojo.setVCN(cnfHeader.getVcn());
//				headerPojo.setPortGeneratedAssessmentNumber(cnfHeader.getPort_assessment_no());
//				headerPojo.setAssessmentDate(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getAssessment_date()));
//				headerPojo.setValidDateTime(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getValid_till_dt()));
//				headerPojo.setServiceCategory(cnfHeader.getService_category());
//				headerPojo.setCurrencyCode(cnfHeader.getCurrency_code());
//				headerPojo.setExchangeRate(cnfHeader.getExchange_rate());
//				headerPojo.setAgencyTypeQualifierCode(cnfHeader.getAgency_type_code());
//				headerPojo.setAgencyCode(cnfHeader.getAgency_code());
//				headerPojo.setImporterOrExporterCode(cnfHeader.getIe_code());
//				headerPojo.setLineCode(cnfHeader.getLine_mlo_code());
//				headerPojo.setGrossTotal(cnfHeader.getGross_total());
//				headerPojo.setRemission(cnfHeader.getRebate());
//				headerPojo.setTotalServiceTax(cnfHeader.getTot_service_tax());
//				headerPojo.setEducationCess(cnfHeader.getEducation_cess());
//				headerPojo.setHigherEducationCess(cnfHeader.getH_education_cess());
//				headerPojo.setOtherTaxes(cnfHeader.getOth_taxes());
//				headerPojo.setTotalPayableInINR(cnfHeader.getTot_payable_inr());
//				headerPojo.setApplicableTDSPercentage(cnfHeader.getApplicable_tds_percent());
//				headerPojo.setApplicableTDS(cnfHeader.getApplicable_tds());
//				headerPojo.setNetPayableInINR(cnfHeader.getNet_payable());
//				headerPojo.setMICRCode(cnfHeader.getPort_bank_micr_cd());
//				headerPojo.setIFSCCode(cnfHeader.getPort_bank_ifsc_cd());
//				headerPojo.setPortBankAccountNumber(cnfHeader.getPort_bank_acc_no());
//				headerPojo.setPDAccountNumber(cnfHeader.getPd_account_no());
//				headerPojo.setPDBalancePosition(cnfHeader.getPd_balance_position());
//				// Header : End
//				// Cargo Detail : Start
//				
//				for(int i=0;cargoList != null && i<cargoList.size();i++)
//				{
//					ConfirmationAdvAssChargesCargoDetailEBean cargoDetail=(ConfirmationAdvAssChargesCargoDetailEBean) cargoList.get(i);
//					PortAssessmentCargoDetailPojo detailPojo=new PortAssessmentCargoDetailPojo();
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
//				//	detailPojo.setVCDDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.get));<VCDDate>01011800</VCDDate>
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
//				// Cargo Detail : End
//				
//				//headerPojo.setCargoDetailPojoList(cargoDetailList);
//				Object[] ob=new Object[]{headerPojo,cargoDetailList};
////				headerPojoList.add(headerPojo);
////				headerPojoList.add(cargoDetailList);
//				
//	
//				
//				//XStream xstream = new XStream();
//				XStream xstream = this.getXstreamObject();
//				xstream.alias("ConfirmAsstOfCharges", Object[].class);
//				xstream.alias("ConfirmOfChargesHeader", PortAssessmentHeaderPojo.class);
//				xstream.alias("ServicesDetails", List.class);
//				xstream.alias("CargoService", PortAssessmentCargoDetailPojo.class);
//				String createdXML = xstream.toXML(ob);
//				StringBuffer wrapper = new StringBuffer(
//						"<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n");
//				wrapper.append(createdXML);		
//				String strxml = wrapper.toString();
//				System.out.println(wrapper);
//				
//				String fileNameForPCS = "CNFASC-"+documentNo+".xml";
//				String dirNameForPCS = EjbProperties
//						.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//				
//				File dirForPCS = new File(dirNameForPCS);
//				if (dirForPCS.exists()) {
//					System.out.println("Directory already exists");
//
//				} else {
//					System.out.println("New Directory creation");
//					dirForPCS.mkdirs();
//				}
//				File actualFileForPCS = new File(dirForPCS, fileNameForPCS);
//				if (actualFileForPCS.createNewFile())
//					System.out.println("File is created");
//				try {
//					BufferedWriter out = new BufferedWriter(new FileWriter(
//							actualFileForPCS));
//					
//					out.write(strxml);
//					out.close();
//				} catch (IOException e) {
//					e.printStackTrace();
//				}
//			}
//			
//		}
		// PCS Payment : END
			
		return new String[] {"success", header.getRef_assessment_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}
		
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
	
	/*********************************************************************
   	*
   	* Method Name:			getCounterPaymentEBean
   	* Date of Creation:		02-NOV-2012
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
						+ " AND cp.ref_endorsement_no = ?2 ");
						//+ " AND cp.ref_cfs_amend_no = ?3 ");
		
   		query.setParameter(1, "E"); // Endorsement Flag
   		query.setParameter(2, ob[0].toString()); // Ref_Endorsement_Number
   		//query.setParameter(3, "0"); // CFS Amend No
   		
		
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
   	* Method Name:			returnEDIMsgForWeighmentEndorsement
   	* Date of Creation:		10-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
   	
	private Object returnEDIMsgForWeighmentEndorsement(Object obj) {
		// TODO Auto-generated method stub
		CounterPaymentEBean weighmentAssEBean = (CounterPaymentEBean)obj;
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:	
		
		    Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				
				/* The following block of code decides which type of file is to be generated - Start */
				String fileType = "";
				
				if(Double.parseDouble(weighmentAssEBean.getRef_refund_tot_amt()) > 0)
				{
					fileType = "CRN";
				}
				else if (Double.parseDouble(weighmentAssEBean.getRef_refund_tot_amt()) < 0)
				{
					fileType = "DBN";
				}
				/* The above block of code decides which type of file is to be generated - End */
				
				
				cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, fileType);
				String portBankName=(weighmentAssEBean.getPorts_bank_name()).substring(0,3);
				System.out.println("Output :"+portBankName);
				cs.setString(3, (weighmentAssEBean.getPorts_bank_name()).substring(0,3));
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
		if(weighmentAssEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(weighmentAssEBean.getAgent_customer_id());	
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
			if(weighmentAssEBean.getAgent_customer_name()==null){
				agent_name.append("");
			}else{
				agent_name.append(weighmentAssEBean.getAgent_customer_name());	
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
					if(weighmentAssEBean.getBank_account_type()==null){
						account_type.append("");
					}else{
						account_type.append(weighmentAssEBean.getBank_account_type());	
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
					if(weighmentAssEBean.getBank_ac_no()==null){
						account_no.append("");
					}else{
						account_no.append(weighmentAssEBean.getBank_ac_no());	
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
					if(weighmentAssEBean.getVessel_no()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(weighmentAssEBean.getVessel_no());	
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
					if(weighmentAssEBean.getVessel_name()==null)
					{
						vessel_name.append("");
					}else{
						vessel_name.append(weighmentAssEBean.getVessel_name());	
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
					if(weighmentAssEBean.getVcn()==null){
						vessel_no.append("");
					}else{
						vessel_no.append(weighmentAssEBean.getVcn());	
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
									
					if(weighmentAssEBean.getRef_assessment_no()==null)
						{
						  assesment_number.append("");
						}
					else {
						assesment_number.append(weighmentAssEBean.getRef_assessment_no());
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
			String assesment_date_s = s1.format(weighmentAssEBean.getRef_assessment_date());
				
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
			
			double amt = Double.parseDouble(weighmentAssEBean.getRef_refund_tot_amt());
			if(amt<0) amt= amt * -1;
			
			amount.append(amt);
			int amount_length = amount.length();
			
			//if(amt<0) amt= amt * -1;
			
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
	
   	
	@Override
	public Object delete(Object obj) {
		try{
			String pk=(String) obj;
			WeighmentEndorsementEBean header=em.find(WeighmentEndorsementEBean.class, pk);
			em.remove(header);
			return new String[] {"success", pk};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

}
