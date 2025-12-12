package model.portOperation.transaction.wharfageForUnclaimedCargo;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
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
import model.portOperation.transaction.wharfageEndorsement.PortEndorsementCargoDetailPojo;
import model.portOperation.transaction.wharfageEndorsement.PortEndorsementHeaderPojo;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementHeaderEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;


/**
 * Session Bean implementation class WharfageForUnclaimedCargoSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class WharfageForUnclaimedCargoSBean implements WharfageForUnclaimedCargoSBeanRemote, WharfageForUnclaimedCargoSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	@Resource private UserTransaction userTransaction;
    /**
     * Default constructor. 
     */
    public WharfageForUnclaimedCargoSBean() {
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) 
	{
		WharfageEndorsementHeaderEBean warfEndEBean = (WharfageEndorsementHeaderEBean) obj;
		try {
			userTransaction.begin();
			try {
				String endorseNo = getEndorseNo();
				String refundNo = getEndorseNo();
				String billNo = getBillNo();
				warfEndEBean.setRef_endorsement_no(endorseNo);
				warfEndEBean.setRef_endorsement_date(new Date());
				warfEndEBean.setRef_refund_no(refundNo);
				warfEndEBean.setRef_refund_date(new Date());
				warfEndEBean.setBill_no(billNo);
				warfEndEBean.setType_of_transaction("E");
				warfEndEBean.setStatus_flag("D");
				if(warfEndEBean.getPayment_mode().equalsIgnoreCase("E") || 
						warfEndEBean.getPayment_mode().equalsIgnoreCase("P"))
				{
					warfEndEBean.setRef_refund_dd_cash_chq_flg("");
				}
				em.persist(warfEndEBean);
				em.flush();
//				userTransaction.commit();
//				userTransaction.begin();
				String result = callProcess(warfEndEBean.getRef_endorsement_no(),warfEndEBean.getRef_endorsement_date_s(),warfEndEBean.getAppl_no(),warfEndEBean.getCreated_by());
				userTransaction.commit();
				if(result == null){
					return new String[] { "success",warfEndEBean.getRef_endorsement_no()};
				}else{
					String eMsg= null;
					int se = result.indexOf(":");
			        int ee = result.indexOf("\n");
			        eMsg = result.substring(se,ee);
			        int c = eMsg.lastIndexOf(":");
			        eMsg = eMsg.substring(c);
			        eMsg = eMsg.replace(":", "");
					return new String[] { "err", eMsg};
				}
			}
			catch (Exception e) {
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block.	
		} catch (IllegalStateException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked", "static-access" })
	@Override
	public Object edit(Object obj) 
	{
		WharfageEndorsementHeaderEBean warfEndEBean = (WharfageEndorsementHeaderEBean) obj;
		
		try {
			userTransaction.begin();
			try {
				String pk="";
				
	            pk = warfEndEBean.getRef_endorsement_no();
				em.merge(warfEndEBean);// The values are updated in the DB , so that the trigger can be fired using the values from the TABLE. 
				em.flush();
				
				if (warfEndEBean.getPayment_mode().equals("E") && warfEndEBean.getStatus_flag().equals("S")) //warfEndEBean.getRef_refund_tot_amt() != "0"
				{
					/*
					 * Code to generate EDI Messages
					 * NB - if Assessment amount > Endorsement amount refund amount is positive , hence a .crn file is created 
					 * 		if Assessment amount < Endorsement amount refund amount is negative , hence a .dbm file is created 
					 * ------Start----  
					 */
					
					
					/* The following block of code decides which type of file is to be generated - Start */
					String fileExtn = "";
				
					if(Double.parseDouble(warfEndEBean.getRef_refund_tot_amt()) > 0)
					{
						fileExtn = ".crn";
					}
					else if (Double.parseDouble(warfEndEBean.getRef_refund_tot_amt()) < 0)
					{
						fileExtn = ".dbn";
					}
					/* The above block of code decides which type of file is to be generated - End */
				
					Object[] objt = {pk};
					CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
					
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
					}
					/*----End----*/
				}
				// PCS Payment : START
				if(warfEndEBean.getStatus_flag().equals("S") && warfEndEBean.getPayment_mode().equals("P"))
				{
					String cnfasc="SELECT c FROM ConfirmationAdvAssChargesHeaderEBean c WHERE c.port_assessment_no=?1";
					Query query = em.createQuery(cnfasc);
					query.setParameter(1,warfEndEBean.getRef_endorsement_no());
			
					ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
					ConfirmationAdvAssChargesHeaderEBean cnfHeader=new ConfirmationAdvAssChargesHeaderEBean();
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
						}	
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
					}//End Of For Loop
				}
				// PCS Payment : END

			userTransaction.commit();
			
			return new String[] { "success",warfEndEBean.getRef_endorsement_no()};
			} catch (Exception e) {
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.		
		} catch (IllegalStateException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		try {
			userTransaction.begin();
			String pk = obj.toString();
			try {			
					WharfageEndorsementHeaderEBean warfEndEBean = em.find(WharfageEndorsementHeaderEBean.class, pk);
					
					if(warfEndEBean != null)
					{
					  em.remove(warfEndEBean);
					}
				
				userTransaction.commit();
				
				return new String[] { "success"};
			} catch (Exception e) {
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block;		
		} catch (IllegalStateException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-NOV-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	
	@Override
	public Object filteredShow(Object obj) {
		String[] ob = (String[])obj;
		Query query = null;
		
		String refEndorsementNo = (String)ob[0];
		String refEndorsementDate = (String)ob[1];
		String refAssessTotAmt = (String)ob[2];
		String refActualTotAmt = (String)ob[3];
		String refRefundTotAmt = (String)ob[4];
		
		
		if(refEndorsementNo.equals(""))		
			refEndorsementNo += "%";
		else
			refEndorsementNo = "%"+refEndorsementNo+"%";
		
		if(refEndorsementDate.equals(""))		
			refEndorsementDate += "%";
		else
			refEndorsementDate = "%"+refEndorsementDate+"%";
		
		if(refAssessTotAmt.equals(""))		
			refAssessTotAmt += "%";
		else
			refAssessTotAmt = "%"+refAssessTotAmt+"%";
		
		if(refActualTotAmt.equals(""))		
			refActualTotAmt += "%";
		else
			refActualTotAmt = "%"+refActualTotAmt+"%";
		
		if(refRefundTotAmt.equals(""))		
			refRefundTotAmt += "%";
		else
			refRefundTotAmt = "%"+refRefundTotAmt+"%";
		
		
		query = em.createQuery(" SELECT w " 
				+ " FROM WharfageEndorsementHeaderEBean w "
				+ " WHERE UPPER(w.ref_endorsement_no) LIKE ?1 " 
				+ " AND UPPER(to_char(w.ref_endorsement_date,'dd-MM-yyyy')) LIKE ?2 "
				+ " AND UPPER(w.ref_assess_tot_amt) LIKE ?3 "
				+ " AND UPPER(w.ref_actual_tot_amt) LIKE ?4 "
				+ " AND UPPER(w.ref_refund_tot_amt) LIKE ?5 "
				+ " AND appl_no IN (SELECT ia_ea_no FROM UnclaimedCargoEBean u WHERE u.ia_ea_no = w.appl_no)"
				+ " ORDER BY w.ref_endorsement_no ");	
		
		query.setParameter(1, refEndorsementNo.toUpperCase());
		query.setParameter(2, refEndorsementDate.toUpperCase());
		query.setParameter(3, refAssessTotAmt.toUpperCase());
		query.setParameter(4, refActualTotAmt.toUpperCase());
		query.setParameter(5, refRefundTotAmt.toUpperCase());
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
			
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		WharfageEndorsementHeaderEBean warfEndEBean = new WharfageEndorsementHeaderEBean();
		
		try {
			userTransaction.begin();
			
			warfEndEBean = em.find(WharfageEndorsementHeaderEBean.class, (String) obj);
			ModelUtil.loadData(warfEndEBean.getAssessmentDetail());
			ModelUtil.loadData(warfEndEBean.getActualDetail());

			userTransaction.commit();
		} catch (SecurityException e) {	
			e.printStackTrace();
		} catch (IllegalStateException e) {
			e.printStackTrace();
		} catch (NotSupportedException e) {
			e.printStackTrace();
		} catch (SystemException e) {
			e.printStackTrace();
		} catch (RollbackException e) {
			e.printStackTrace();
		} catch (HeuristicMixedException e) {
			e.printStackTrace();
		} catch (HeuristicRollbackException e) {
			e.printStackTrace();
		}
		return warfEndEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getEndorseNo
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Endorsement Number through function.
	*
	********************************************************************/
	private String getEndorseNo()
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql="SELECT PO_PROCESS_PKG.GEN_PO_ENDORSE_NO_FN() FROM DUAL";
		String endorseNo = "";
		try 
		{
			pstmt = conn.prepareStatement(sql);		
			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				endorseNo = rs1.getString(1);
			}
			rs1.close();
			pstmt.close();
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		finally{
			try 
			{
				pstmt.close();
				conn.close();
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
				
		}
		return endorseNo;
	}
	
	/*********************************************************************
	*
	* Method Name:			getBillNo
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Endorsement Number through function.
	*
	********************************************************************/
	private String getBillNo()
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql="SELECT PO_PROCESS_PKG.GEN_PO_BILL_NO_FN_WEIGH_END() FROM DUAL";
		String billNo = "";
		try 
		{
			pstmt = conn.prepareStatement(sql);		
			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				billNo = rs1.getString(1);
			}
			rs1.close();
			pstmt.close();
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		finally{
			try 
			{
				pstmt.close();
				conn.close();
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
				
		}
		return billNo;
	}
	
	@Override
	public Object lookUpApplicationNo() {
		
		Query query = em.createQuery("SELECT p FROM UnclaimBillApplNoVwEBean p");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object lookUpLocationType(Object ob) {
		
		Query query = em.createQuery("SELECT p FROM PortAssessmentLocationTypeViewEBean p");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object lookUpCargoContainerType(Object ob) {
		Query query = em.createQuery("SELECT p FROM PortAssessmentCargoContainerViewEBean p");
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
	
	/*********************************************************************
	* Method Name:			callProcess
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To call process
	*
	********************************************************************/
	
	public String callProcess(String eNo,String eDate,String appNo, String uId) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;		
		String edNo = eNo;
		String eDt = eDate;
		String applNo = appNo;
		String userId = uId;

		try {
			cs = conn.prepareCall("{call PO_PROCESS_PKG.PROC_WHARFAGE_ENDORSEMENT(?,?,?,?)}");
			cs.setString(1,edNo);
			cs.setString(2,eDt);
			cs.setString(3, applNo);
			cs.setString(4, userId);
			cs.executeUpdate();	
			cs.close();
			conn.close();
			return null;
		} catch (Exception ex) {
			ex.printStackTrace();
			return new String(ex.toString());
		} finally {
			try {
				cs.close();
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
	
	@Override
	public Object deleteAssessmentDetail(Object ob) {
		return null;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			getCounterPaymentEBean
   	* Date of Creation:		26-NOV-2012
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
						+ " WHERE cp.type_of_transaction = ?1 " 
						+ " AND cp.ref_endorsement_no = ?2 ");
		
   		query.setParameter(1, "E"); // Endorsement Flag
   		query.setParameter(2, ob[0].toString()); // Ref_CFS_Number
//   	query.setParameter(3, "0"); // CFS Amend No
   		
		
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
   	* Date of Creation:		26-NOV-2012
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
