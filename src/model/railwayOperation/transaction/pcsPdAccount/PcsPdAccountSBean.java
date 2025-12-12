package model.railwayOperation.transaction.pcsPdAccount;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.assessment.ConfirmationAdvAssChargesCargoDetailEBean;
import model.portOperation.transaction.assessment.ConfirmationAdvAssChargesHeaderEBean;
import model.portOperation.transaction.wharfageEndorsement.PortEndorsementCargoDetailPojo;
import model.portOperation.transaction.wharfageEndorsement.PortEndorsementHeaderPojo;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;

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

/**
 * Session Bean implementation class PcsPdAccountSBean
 */
@Stateless

public class PcsPdAccountSBean implements PcsPdAccountSBeanRemote, PcsPdAccountSBeanLocal {

    /**
     * Default constructor. 
     */
	 @PersistenceContext
	 EntityManager em;
	
    public PcsPdAccountSBean() {
    }
    

    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-NOV-2012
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
	* Date of Creation:		28-NOV-2012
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
	* Date of Creation:		28-NOV-2012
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
	* Date of Creation:		28-NOV-2012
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
	* Date of Creation:		28-NOV-2012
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
		ConfirmationAdvAssChargesHeaderEBean cnfHeader=new ConfirmationAdvAssChargesHeaderEBean();		      
		try 
		{
//			Connection con = ModelUtil.getDSConnection();
//			ResultSet rst = null;
//			String billNo = cntrPayEBean.getBill_no();
//			String transacDate = null;
//			try{
//				PreparedStatement pstmt = null;
//				String sql = "Select BANK_TRANSACTION_DATE " +
//						 	 "from PO_TH_PAYSTS_PCS " +
//						 	 "where bill_number LIKE ?1";
//			
//				pstmt = con.prepareStatement(sql);
//				pstmt.setString(1, billNo);
//				rst = pstmt.executeQuery();
//				
//				while(rst != null && rst.next())
//				{
//					transacDate = rst.getString(0);
//				}
//				rst.close();
//				pstmt.close();
//				con.close();
//			}catch(Exception e){
//				e.printStackTrace();
//			}
			
			if(cntrPayEBean.getMode_of_payment().equalsIgnoreCase("P"))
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
						.getProperty(EjbProperties.PROJ_SERVER_PCSMESSAGE_OUTBOX_DIR);
				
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
//					if (transacDate != null || transacDate.length() > 0 )
//					{
//						cntrPayEBean.setPayment_realised_flag("Y");
//						cntrPayEBean.setPayment_realised_on(new Date());
//					}
				}//End Of inner If Structure
			}//End of Outer If Structure
			if(cntrPayEBean.getMode_of_payment().equalsIgnoreCase("D"))
			{
//				if (transacDate!= null || transacDate.length() > 0 )
//				{
//					cntrPayEBean.setPayment_realised_flag("Y");
//					cntrPayEBean.setPayment_realised_on(new Date());	
//				}
				String sql = "update PO_TH_CNFASC_PCS " +
							 "set PD_ACCOUNT_NO = ?1 " +
							 "where PORT_ASSESSMENT_NO = ?2";
				
				Query query = em.createNativeQuery(sql);
				query.setParameter(1,cntrPayEBean.getReference_no());
				query.setParameter(2,cntrPayEBean.getRef_cfs_no() );
				
				query.executeUpdate();
				em.flush();
			}
			em.merge(cntrPayEBean);
			em.flush();
			return new String[] { "success",cntrPayEBean.getTransaction_no()};				
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.

	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShow(Object obj) {
		
		String[] ob = (String[])obj;
		
		String cfsNo = (String)ob[0];
		String billToPartyDesc = (String)ob[1];		
		String refEndorsementNo = (String)ob[2];
		String refRefundNo = (String)ob[3];
		String refAssessTotAmt = (String)ob[4];	
		String refActualTotAmt = (String)ob[5];
		String refRefundTotAmt = (String)ob[6];
		
		cfsNo = "%" + (String)ob[0].toUpperCase() + "%";
		billToPartyDesc = "%" + (String)ob[1].toUpperCase() + "%";		
		refEndorsementNo = "%" + (String)ob[2].toUpperCase() + "%";
		refRefundNo = "%" + (String)ob[3].toUpperCase() + "%";
		refAssessTotAmt = "%" + (String)ob[4].toUpperCase() + "%";
		refActualTotAmt = "%" + (String)ob[5].toUpperCase() + "%";
		refRefundTotAmt = "%" + (String)ob[6].toUpperCase() + "%";
		

		Query query = null;		
		String 	q = ("SELECT c "+
				 " FROM CounterPaymentEBean c "+
				 " WHERE UPPER(nvl(c.ref_cfs_no,' ')) LIKE ?1 " +
				 " AND UPPER(nvl(c.bill_to_party_desc,' ')) LIKE ?2 "+
				 " AND UPPER(nvl(c.ref_endorsement_no,' ')) LIKE ?3 " +
				 " AND UPPER(NVL(c.ref_refund_no,' ')) LIKE ?4" +
				 " AND UPPER(NVL(c.ref_assess_tot_amt,'-99999')) LIKE ?5" +
				 " AND UPPER(NVL(c.ref_actual_tot_amt,'-99999')) LIKE ?6 " +
				 " AND UPPER(NVL(c.ref_refund_tot_amt,'-99999')) LIKE ?7 " +
				 " AND UPPER(c.payment_mode)= 'P' " +
				 " AND c.transaction_send_to_sap is null" +
				 " ORDER BY c.created_on DESC");
		query = em.createQuery(q);
		
		query.setParameter(1, cfsNo);
		query.setParameter(2, billToPartyDesc);		
		query.setParameter(3, refEndorsementNo);
		query.setParameter(4, refRefundNo);
		query.setParameter(5, refAssessTotAmt);
		query.setParameter(6, refActualTotAmt);
		query.setParameter(7, refRefundTotAmt);
		System.out.println(query.toString());
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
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
}
