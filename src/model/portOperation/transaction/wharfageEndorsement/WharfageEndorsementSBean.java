package model.portOperation.transaction.wharfageEndorsement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;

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

import model.cargoOperation.transaction.gateInMovement.GateInMovementEBean;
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
 * Session Bean implementation class WharfageEndorsementSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class WharfageEndorsementSBean implements WharfageEndorsementSBeanRemote, WharfageEndorsementSBeanLocal {
	
	@PersistenceContext
	EntityManager em;	
	@Resource private UserTransaction userTransaction;
	
//	DecimalFormat df = new DecimalFormat("###############"); // Added By Ayan @25/04/2013
	
	DecimalFormat dftwo = new DecimalFormat("0.00");
	DecimalFormat dfthree = new DecimalFormat("0.000");
	
    /**
     * Default constructor. 
     */
    public WharfageEndorsementSBean() {
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		30-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object add(Object obj) 
	{
		/*  Commented by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		/*WharfageEndorsementHeaderEBean warfEndEBean = (WharfageEndorsementHeaderEBean) obj;
		try {
			userTransaction.begin();
			try {
				//Query added to delete the draft data from PO_TH_WHARF_ENDORSEMENT on /03/2013
				String queryToDelDraft = "delete from PO_TH_WHARF_ENDORSEMENT where status_flag='D'";
				Query query = em.createNativeQuery(queryToDelDraft);
				query.executeUpdate();
				//Query added to delete the draft data from PO_TH_WHARF_ENDORSEMENT on /03/2013
				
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
				warfEndEBean.setBill_to_party_id(warfEndEBean.getAgent_customer_id());
				warfEndEBean.setCargo_cont_type("CARGO");
				em.persist(warfEndEBean);
				em.flush();
				userTransaction.commit();
				userTransaction.begin();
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
		}*/
		
		/*  Added by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
		 * 
		 */
		try {
			userTransaction.begin();
			WharfageEndorsementHeaderEBean header=(WharfageEndorsementHeaderEBean) obj;
			
			String endrNo = header.getRef_endorsement_no();
			Query query = em.createQuery(" Select w "+
										 " from WharfageEndorsementHeaderEBean w "+
											 //  " where w.ref_endorsement_no = (select max(ref_endorsement_no) from WharfageEndorsementHeaderEBean) ");
					                     " where w.ref_endorsement_no=?1");
			query.setParameter(1, endrNo);
			ArrayList<WharfageEndorsementHeaderEBean> resultList = (ArrayList<WharfageEndorsementHeaderEBean>) query.getResultList();
			
			//Object[] result=(Object[]) resultList.get(0);
			
			header.setRef_endorsement_no(resultList.get(0).getRef_endorsement_no().toString());
			header.setRef_endorsement_date(resultList.get(0).getRef_endorsement_date());
			if(resultList.get(0).getRef_assessment_no()!=null)
				header.setRef_assessment_no(resultList.get(0).getRef_assessment_no().toString());
			if(resultList.get(0).getRef_refund_no()!=null)
				header.setRef_refund_no(resultList.get(0).getRef_refund_no().toString());
			if(resultList.get(0).getRef_refund_date()!=null)
				header.setRef_refund_date(resultList.get(0).getRef_refund_date());
			if(resultList.get(0).getBill_no()!=null)
				header.setBill_no(resultList.get(0).getBill_no().toString());
			if(resultList.get(0).getRef_assess_amt()!=null)
				header.setRef_assess_amt(resultList.get(0).getRef_assess_amt().toString());
			if(resultList.get(0).getRef_assess_st()!=null)
				header.setRef_assess_st(resultList.get(0).getRef_assess_st().toString());
			if(resultList.get(0).getRef_assess_edu_cess()!=null)
				header.setRef_assess_edu_cess(resultList.get(0).getRef_assess_edu_cess().toString());
			if(resultList.get(0).getRef_assess_h_edu_cess()!=null)
				header.setRef_assess_h_edu_cess(resultList.get(0).getRef_assess_h_edu_cess().toString());
			if(resultList.get(0).getRef_assess_tds()!=null)
				header.setRef_assess_tds(resultList.get(0).getRef_assess_tds().toString());
			
			if(resultList.get(0).getRef_actual_amt()!=null)
				header.setRef_actual_amt(resultList.get(0).getRef_actual_amt().toString());
			if(resultList.get(0).getRef_actual_st()!=null)
				header.setRef_actual_st(resultList.get(0).getRef_actual_st().toString());
			if(resultList.get(0).getRef_actual_edu_cess()!=null)
				header.setRef_actual_edu_cess(resultList.get(0).getRef_actual_edu_cess().toString());
			if(resultList.get(0).getRef_actual_h_edu_cess()!=null)
				header.setRef_actual_h_edu_cess(resultList.get(0).getRef_actual_h_edu_cess().toString());
			if(resultList.get(0).getRef_actual_tds()!=null)
				header.setRef_actual_tds(resultList.get(0).getRef_actual_tds().toString());
			
			if(resultList.get(0).getRef_refund_amt()!=null)
				header.setRef_refund_amt(resultList.get(0).getRef_refund_amt().toString());
			if(resultList.get(0).getRef_refund_st()!=null)
				header.setRef_refund_st(resultList.get(0).getRef_refund_st().toString());
			if(resultList.get(0).getRef_refund_edu_cess()!=null)
				header.setRef_refund_edu_cess(resultList.get(0).getRef_refund_edu_cess().toString());
			if(resultList.get(0).getRef_refund_h_edu_cess()!=null)
				header.setRef_refund_h_edu_cess(resultList.get(0).getRef_refund_h_edu_cess().toString());
			if(resultList.get(0).getRef_refund_tds()!=null)
				header.setRef_refund_tds(resultList.get(0).getRef_refund_tds().toString());
			
			if(resultList.get(0).getRef_refund_tot_amt()!=null)
				header.setRef_refund_tot_amt(resultList.get(0).getRef_refund_tot_amt().toString());
			if(resultList.get(0).getGl_code()!=null)
				header.setGl_code(resultList.get(0).getGl_code().toString());
			if(resultList.get(0).getType_of_transaction()!=null)
				header.setType_of_transaction(resultList.get(0).getType_of_transaction().toString());
			
			String vesselNo=header.getVessel_no();
			String zoneId="";
			if(vesselNo.startsWith("ZB"))
				zoneId="ZONE/2";
			else
				zoneId="ZONE/1";
			header.setZone_id(zoneId);
			header.setStatus_flag("S");
						
			em.merge(header);
			em.flush();
			userTransaction.commit();
			return new String[] {"success", header.getRef_endorsement_no(),header.getRef_endorsement_date_s()};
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
	
	/*  Commented by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
	 * 
	 */
	/*@Override
	public Object confirm(Object obj) {
		
		try {
			userTransaction.begin();
			WharfageEndorsementHeaderEBean header=(WharfageEndorsementHeaderEBean) obj;
			
			String pk="";
			
			pk = header.getRef_endorsement_no();
			
//			header.setRef_endorsement_no(pk);
			//header.setRef_refund_no(pk);
			header.setStatus_flag("S");
			header.setRef_endorsement_date(new Date());
			header.setRef_refund_date(new Date());
			
			
			if(!header.getPayment_mode().equals("S"))			*//** Refund DD flag will be null for EDI/PCS **//*
				header.setRef_refund_dd_cash_chq_flg(null);
			
			em.merge(header);
			em.flush();
			userTransaction.commit();
			return new String[] {"success", header.getRef_endorsement_no()};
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
			
			String eMsg = getErrorOracle(e);
			if(eMsg == null)
				eMsg=e.getMessage();
			 Added  for Error handling 
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			 Adding Ends  			
			
			return new String[] { "err", e.getMessage() };
		}
	}*/
	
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

	/*  Added by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
	 * 
	 */
	@SuppressWarnings({ "unchecked" })
	@Override
	public Object populateDetail(Object obj) {
		WharfageEndorsementHeaderEBean warfEndEBean = (WharfageEndorsementHeaderEBean) obj;
		try {
			userTransaction.begin();
			try {
				//Query added to delete the draft data from PO_TH_WHARF_ENDORSEMENT on /03/2013
				String queryToDelDraft = "delete from PO_TH_WHARF_ENDORSEMENT where status_flag='D' AND CREATED_ON=SYSDATE-2";
				Query query = em.createNativeQuery(queryToDelDraft);
				query.executeUpdate();
				//Query added to delete the draft data from PO_TH_WHARF_ENDORSEMENT on /03/2013
				String vesselNo=warfEndEBean.getVessel_no();
				String zoneId="";
				if(vesselNo.startsWith("ZB"))
					zoneId="ZONE/2";
				else
					zoneId="ZONE/1";
				String endorseNo = getEndorseNo(zoneId);
				String refundNo = getEndorseNo(zoneId);
				String billNo = getBillNo();
				warfEndEBean.setRef_endorsement_no(endorseNo);
				warfEndEBean.setRef_endorsement_date(new Date());
				warfEndEBean.setRef_refund_no(refundNo);
				warfEndEBean.setRef_refund_date(new Date());
				warfEndEBean.setBill_no(billNo);
				warfEndEBean.setType_of_transaction("E");
				warfEndEBean.setStatus_flag("D");
				/*if(warfEndEBean.getPayment_mode().equalsIgnoreCase("E") || 
						warfEndEBean.getPayment_mode().equalsIgnoreCase("P"))
				{
					warfEndEBean.setRef_refund_dd_cash_chq_flg("");
				}*/
				warfEndEBean.setBill_to_party_id(warfEndEBean.getAgent_customer_id());
				warfEndEBean.setCargo_cont_type("CARGO");
				em.persist(warfEndEBean);
				em.flush();
				userTransaction.commit();
				userTransaction.begin();
				callProcess(warfEndEBean.getRef_endorsement_no(),warfEndEBean.getRef_endorsement_date_s(),warfEndEBean.getAppl_no(),warfEndEBean.getCreated_by());
				userTransaction.commit();
				userTransaction.begin();
				
				warfEndEBean = em.find(WharfageEndorsementHeaderEBean.class, warfEndEBean.getRef_endorsement_no());
				
				if(warfEndEBean.getRef_assess_st() == null)
					warfEndEBean.setRef_assess_st("0");
				if(warfEndEBean.getRef_assess_edu_cess() == null)
					warfEndEBean.setRef_assess_edu_cess("0");
				if(warfEndEBean.getRef_assess_h_edu_cess() == null)
					warfEndEBean.setRef_assess_h_edu_cess("0");
				double ass_st_inc_cess =Double.parseDouble(warfEndEBean.getRef_assess_st()) + Double.parseDouble(warfEndEBean.getRef_assess_edu_cess()) + Double.parseDouble(warfEndEBean.getRef_assess_h_edu_cess());
				warfEndEBean.setRef_assess_st(warfEndEBean.getRef_assess_st());
				warfEndEBean.setRef_assess_edu_cess(warfEndEBean.getRef_assess_edu_cess());
				warfEndEBean.setRef_assess_h_edu_cess(warfEndEBean.getRef_assess_h_edu_cess());
				
				if(warfEndEBean.getRef_actual_h_edu_cess() == null)
					warfEndEBean.setRef_actual_h_edu_cess("0");
				if(warfEndEBean.getRef_actual_st() == null)
					warfEndEBean.setRef_actual_st("0");
				if(warfEndEBean.getRef_actual_edu_cess() == null)
					warfEndEBean.setRef_actual_edu_cess("0");
				double act_st_inc_cess =Double.parseDouble(warfEndEBean.getRef_actual_h_edu_cess()) + Double.parseDouble(warfEndEBean.getRef_actual_st()) + Double.parseDouble(warfEndEBean.getRef_actual_edu_cess());
				warfEndEBean.setRef_actual_st(warfEndEBean.getRef_actual_st());
				warfEndEBean.setRef_actual_edu_cess(warfEndEBean.getRef_actual_edu_cess());
				warfEndEBean.setRef_actual_h_edu_cess(warfEndEBean.getRef_actual_h_edu_cess());
				double ref_st_inc_cess =ass_st_inc_cess - act_st_inc_cess;
				
				if(warfEndEBean.getRef_assess_tot_amt() == null)
					warfEndEBean.setRef_assess_tot_amt("0");
				//double ass_total = Double.parseDouble(warfEndEBean.getRef_assess_tot_amt()) + ass_st_inc_cess;
				if(warfEndEBean.getRef_actual_tot_amt() == null)
					warfEndEBean.setRef_actual_tot_amt("0");
				//double act_total = Double.parseDouble(warfEndEBean.getRef_actual_tot_amt()) + act_st_inc_cess;
				double ref_total = Double.parseDouble(warfEndEBean.getRef_assess_tot_amt()) - Double.parseDouble(warfEndEBean.getRef_actual_tot_amt());
				
				warfEndEBean.setAss_st_inc_cess(Double.toString(ass_st_inc_cess));
				warfEndEBean.setAct_st_inc_cess(Double.toString(act_st_inc_cess));
				warfEndEBean.setRef_st_inc_cess(Double.toString(ref_st_inc_cess));
				
				//warfEndEBean.setAss_total(String.valueOf(ass_total));
				//warfEndEBean.setAct_total(String.valueOf(act_total));
				warfEndEBean.setRef_assess_tot_amt(warfEndEBean.getRef_assess_tot_amt());
				warfEndEBean.setRef_actual_tot_amt(warfEndEBean.getRef_actual_tot_amt());
				warfEndEBean.setRef_total(dftwo.format(ref_total));
				
				
				/* Commented by Soumita as instructed by Subhabrata Da via e-mail on 15-06-2013 */
				/*Query query1 = em.createNativeQuery("select "+ 
							"REF_CFS_NO CFS_NO, "+
							//"REF_ASSESSMENT_DATE cfs_date, "+//blocked by ayan @10/04/2013
							"TO_CHAR(REF_ASSESSMENT_DATE,'dd-MM-yyyy') cfs_date, " +//added by ayan @10/04/2013
							"(select AGENT_NM from po_mh_agent where PARTY_CD=CONSIGNEE_EXPORTER_CODE) CONSIGNEE_EXPORTER_CODE, "+
							"(select PORT_NM from vs_m_port where PORT_CD=ORG_DES_PORT) ORG_DES_PORT, "+
							"IGM_NO, "+
							"IGM_DATE, "+
							"SB_NO, "+
							"SB_DATE, "+
							"decode(TRADE_TYPE,'F','Foreign','C','Costal') Foreign_costal, "+
							"(select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CARGO_CODE, "+
							"decode(SHIP_STORE_FLG,'Y','Yes','N','No') SHIP_STORE_FLG "+
							"from "+
							"PO_T_WHARFAGE_CHARGE_CR a "+
							"where  APPL_NO='" + warfEndEBean.getAppl_no() +"'");
*/				

				/* Added by Soumita as instructed by Subhabrata Da via e-mail on 15-06-2013*/
				Query query1 = em.createNativeQuery("SELECT ref_cfs_no cfs_no,"+
													"TO_CHAR (ref_assessment_date,'dd-MM-yyyy') cfs_date,"+
						" (SELECT CONSIGN_NAME FROM PO_M_CONSIGNEE_EXPORT WHERE CONSIGNEE_CODE = consignee_exporter_code) consignee_exporter_code,"+
						" (SELECT port_nm FROM vs_m_port WHERE port_cd = org_des_port) org_des_port,"+
						" igm_no, "+
						" igm_date,"+
						" sb_no,"+
						 "sb_date,"+
						" DECODE (trade_type, 'F', 'Foreign', 'C', 'Coastal') foreign_costal,"+
						"(SELECT cargo_cd_desc FROM vs_m_cargomst WHERE cargo_cd = cargo_code) cargo_code,"+
						" DECODE (ship_store_flg, 'Y', 'Yes', 'N', 'No') ship_store_flg , a.igmsbd, a.boeleod, a.invod, a.pld, a.aod,a.reqcoc_document_number "+
						" FROM po_t_wharfage_charge_cr a"+
						" WHERE appl_no = '"+warfEndEBean.getAppl_no()+"'");

				ArrayList<Object> resultList = (ArrayList<Object>) query1.getResultList();
				
				System.out.println("************ "+ resultList.size());
				if(resultList.size() != 0){
					Object[] result1=(Object[]) resultList.get(0);
				
					if(result1[0]!=null)
						warfEndEBean.setCfs_no(result1[0].toString());
					if(result1[1]!=null)
						warfEndEBean.setCfs_date_s(result1[1].toString());
					if(result1[2]!=null)
						warfEndEBean.setConsignee(result1[2].toString());
					if(result1[3]!=null)
						warfEndEBean.setOrigin_dest(result1[3].toString());
					if(result1[4]!=null)
						warfEndEBean.setIgm_no(result1[4].toString());//modified by ayan@10/04/2013
					if(result1[5]!=null)
						warfEndEBean.setIgm_dt_s(result1[5].toString());
					if(result1[6]!=null)
						warfEndEBean.setSb_no(result1[6].toString());
					if(result1[7]!=null)
						warfEndEBean.setSb_dt_s(result1[7].toString());
					
					if(result1[8]!=null)
						warfEndEBean.setForeign_coastal(result1[8].toString());
					if(result1[9]!=null)
						warfEndEBean.setCargo(result1[9].toString());
					if(result1[10]!=null)
						warfEndEBean.setShip_store_flag(result1[10].toString());
					if(result1[11]!=null)
						warfEndEBean.setIgmsbd(result1[11].toString());
					if(result1[12]!=null)
						warfEndEBean.setBoeleod(result1[12].toString());
					if(result1[13]!=null)
						warfEndEBean.setInvod(result1[13].toString());
					if(result1[14]!=null)
						warfEndEBean.setPld(result1[14].toString());
					if(result1[15]!=null)
						warfEndEBean.setAod(result1[15].toString());
					if(result1[16]!=null)
						warfEndEBean.setReqcoc_document_number(result1[16].toString());
					//----------------------------------------------------------------------------------------------
					String igmsbd=warfEndEBean.getIgmsbd();
					String key = warfEndEBean.getReqcoc_document_number();
					if(key != null) {
						key = key.replace("-", "").replace("/", "");
					} else {
						key = "";
					}
					System.out.println("igmsbd------------------------------------>>"+ igmsbd);
				 	if(igmsbd!=null){
						try {
							System.out.println("key"+ key);
							warfEndEBean.setIgmsbdDoc(ModelUtil.getUploadFile(igmsbd,key,"proj.server.fileupload.dir","#"));
						} catch (Exception e) {
								e.printStackTrace();
						}
					 }
					//--------------------------------------------------------------------------------------------------
				 	String boeleod=warfEndEBean.getBoeleod();
				 	System.out.println("boeleod------------------------------------>>"+ boeleod);
				 	 if(boeleod!=null){
						try {
							warfEndEBean.setBoeleodDoc(ModelUtil.getUploadFile(boeleod,key,"proj.server.fileupload.dir","#"));
						} catch (Exception e) {
								e.printStackTrace();
						}
					 } 
				 	 //--------------------------------------------------------------------------------------------------
				 	 String invod=warfEndEBean.getInvod();
				 	 System.out.println("invod------------------------------------>>"+ invod);
				 	 if(invod!=null){
						try {
							warfEndEBean.setInvodDoc(ModelUtil.getUploadFile(invod,key,"proj.server.fileupload.dir","#"));
						} catch (Exception e) {
								e.printStackTrace();
						}
					 } 
				 	 //--------------------------------------------------------------------------------------------------
				 	 String pld=warfEndEBean.getPld();
				 	 System.out.println("pld------------------------------------>>"+ pld);
				 	 if(pld!=null){
						try {
							warfEndEBean.setPldDoc(ModelUtil.getUploadFile(pld,key,"proj.server.fileupload.dir","#"));
						} catch (Exception e) {
								e.printStackTrace();
						}
					 } 
				 	 //--------------------------------------------------------------------------------------------------
				 	 String aod=warfEndEBean.getAod();
				 	 System.out.println("aod------------------------------------>>"+ aod);
				 	 if(aod!=null){
						try {
							warfEndEBean.setAodDoc(ModelUtil.getUploadFile(pld,key,"proj.server.fileupload.dir","#"));
						} catch (Exception e) {
								e.printStackTrace();
						}
					 } 
				}
				
				
				ModelUtil.loadData(warfEndEBean.getAssessmentDetail());
				ModelUtil.loadData(warfEndEBean.getActualDetail());
				
				WharfageEndorsementActualDetailEBean actualBean = new WharfageEndorsementActualDetailEBean();
				WharfageEndorsementAssDetailEBean assDetail = new WharfageEndorsementAssDetailEBean();
				if(warfEndEBean.getActualDetail().size() != 0 ){
				actualBean = warfEndEBean.getActualDetail().get(0);
				}
				if(warfEndEBean.getAssessmentDetail().size() != 0 ){
				assDetail = warfEndEBean.getAssessmentDetail().get(0);
				}
				
				if(assDetail.getQty_tons() == null)
					assDetail.setQty_tons("0");
				if(actualBean.getQty_tons() == null)
					actualBean.setQty_tons("0");
				//warfEndEBean.setRefund_qty_tons(String.valueOf(Double.parseDouble(assDetail.getQty_tons()) - Double.parseDouble(actualBean.getQty_tons())));
				assDetail.setQty_tons(assDetail.getQty_tons());
				actualBean.setQty_tons(actualBean.getQty_tons());
				warfEndEBean.setRefund_qty_tons(dfthree.format(Double.parseDouble(assDetail.getQty_tons()) - Double.parseDouble(actualBean.getQty_tons())));
				
				warfEndEBean.setRefund_quantity_uom(actualBean.getQuantity_uom());
				warfEndEBean.setRefund_quantityUomDesc(actualBean.getQuantityUomDesc());
				
				if(assDetail.getQuantity_weight() == null)
					assDetail.setQuantity_weight("0");
				if(actualBean.getQuantity_weight() == null)
					actualBean.setQuantity_weight("0");
				//warfEndEBean.setRefund_quantity_weight(String.valueOf(Double.parseDouble(assDetail.getQuantity_weight()) - Double.parseDouble(actualBean.getQuantity_weight())));
				assDetail.setQuantity_weight(assDetail.getQuantity_weight());
				actualBean.setQuantity_weight(actualBean.getQuantity_weight());
				warfEndEBean.setRefund_quantity_weight(dfthree.format(Double.parseDouble(assDetail.getQuantity_weight()) - Double.parseDouble(actualBean.getQuantity_weight())));
				
				if(assDetail.getFob_cif() == null)
					assDetail.setFob_cif("0");
				if(actualBean.getFob_cif() == null)
					actualBean.setFob_cif("0");
				assDetail.setFob_cif(assDetail.getFob_cif());
				actualBean.setFob_cif(actualBean.getFob_cif());
				String x=dftwo.format(Double.parseDouble(assDetail.getFob_cif()) - Double.parseDouble(actualBean.getFob_cif()));
				warfEndEBean.setRefund_fob_cif(dftwo.format(Double.parseDouble(assDetail.getFob_cif()) - Double.parseDouble(actualBean.getFob_cif())));
				
				if(assDetail.getAssess_rate() == null)
					assDetail.setAssess_rate("0");
				if(actualBean.getAssess_rate() == null)
					actualBean.setAssess_rate("0");
			
				assDetail.setAssess_rate(String.valueOf(Double.parseDouble(assDetail.getAssess_rate())));
				actualBean.setAssess_rate(String.valueOf(Double.parseDouble(actualBean.getAssess_rate())));
				warfEndEBean.setRefund_rate(String.valueOf(Double.parseDouble(actualBean.getAssess_rate())));
				
				if(assDetail.getAssess_amt() == null)
					assDetail.setAssess_amt("0");
				if(actualBean.getAssess_amt() == null)
					actualBean.setAssess_amt("0");
				assDetail.setAssess_amt(assDetail.getAssess_amt());
				actualBean.setAssess_amt(actualBean.getAssess_amt());
				warfEndEBean.setRefund_amount(((dftwo.format(Double.parseDouble(assDetail.getAssess_amt()) - Double.parseDouble(actualBean.getAssess_amt())))));
				
				Query query2 = em.createQuery(" Select w"+
											  " from WharfageEndorsementHeaderEBean w "+
											  " where w.ref_endorsement_no=?1");
				query2.setParameter(1, endorseNo);
				ArrayList<Object> resultList1 = (ArrayList<Object>) query2.getResultList();
				ArrayList<WharfageEndorsementHeaderEBean> newList=new ArrayList<WharfageEndorsementHeaderEBean>();
				
				for(int i=0;i<resultList1.size();i++)
				{
					WharfageEndorsementHeaderEBean result= (WharfageEndorsementHeaderEBean) resultList1.get(0);
					newList.add(result);	
				}
								
				Query query3 = em.createQuery(" Select act from WharfageEndorsementActualDetailEBean act "+
											  " where act.ref_endorsement_no=?1");
				query3.setParameter(1, endorseNo);
				ArrayList<Object> resultList2 = (ArrayList<Object>) query3.getResultList();
				ArrayList<WharfageEndorsementActualDetailEBean> actuallist = new ArrayList<WharfageEndorsementActualDetailEBean>();
				
				for(int i=0;i<resultList2.size();i++){
					
					WharfageEndorsementActualDetailEBean act = (WharfageEndorsementActualDetailEBean) resultList2.get(0);
					actuallist.add(act);
				}
				
				Query query4 = em.createQuery(" Select ass from WharfageEndorsementAssDetailEBean ass where ass.ref_endorsement_no=?1");
				query4.setParameter(1, endorseNo);
				ArrayList<Object> resultList3 = (ArrayList<Object>) query4.getResultList();
				ArrayList<WharfageEndorsementAssDetailEBean> assesslist = new ArrayList<WharfageEndorsementAssDetailEBean>();
				
				for(int i=0;i<resultList3.size();i++){
					
					WharfageEndorsementAssDetailEBean assess = (WharfageEndorsementAssDetailEBean) resultList3.get(0);
					assesslist.add(assess);
				}
				
				Object[] obList={newList,actuallist,assesslist};
				
				userTransaction.commit();
				
				return obList;
				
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
	* Date of Creation:		30-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		WharfageEndorsementHeaderEBean warfEndEBean = (WharfageEndorsementHeaderEBean) obj;
		
		try {
			userTransaction.begin();
			try {
//				String pk="";
//				
//	            pk = warfEndEBean.getRef_endorsement_no();
				em.merge(warfEndEBean);// The values are updated in the DB , so that the trigger can be fired using the values from the TABLE. 
				em.flush();

				/****************************************************************
				 * EDI PAYMENT BLOCKED ACCORDING TO REQUIRMENT : AYAN 16/01/2013
				 ****************************************************************/

//				if (warfEndEBean.getPayment_mode().equals("E") && warfEndEBean.getRef_refund_tot_amt() != "0") 
//				{
//					/*
//					 * Code to generate EDI Messages
//					 * NB - if Assessment amount > Endorsement amount refund amount is positive , hence a .crn file is created 
//					 * 		if Assessment amount < Endorsement amount refund amount is negative , hence a .dbm file is created 
//					 * ------Start----  
//					 */
//					Object[] objt = {pk};
//					CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
//					
//					/* The following block of code decides which type of file is to be generated - Start */
//					String fileExtn = "";
//				
//					if(Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) > 0)
//					{
//						fileExtn = ".crn";
//					}
//					else if (Double.parseDouble(counterPaymentEBean.getRef_refund_tot_amt()) < 0)
//					{
//						fileExtn = ".dbn";
//					}
//					/* The above block of code decides which type of file is to be generated - End */
//				
//					Object retObj = this.returnEDIMsgForWharfageEndorsement(counterPaymentEBean);
//					String msg = retObj.toString();
//					String filename = msg.substring(17, 25);
//					String dirName = EjbProperties
//							.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//					String fileName = filename + fileExtn;
//								
//					if(fileExtn.length() != 0)
//					{
//						File dir = new File(dirName);
//						if (dir.exists()) {
//							System.out.println("Directory already exists");
//		
//						} else {
//							System.out.println("New Directory creation");
//							dir.mkdirs();
//						}
//						File actualFile = new File(dir, fileName);
//						if (actualFile.createNewFile())
//							System.out.println("File is created");
//						try {
//							BufferedWriter out = new BufferedWriter(new FileWriter(
//									actualFile));
//							String outText = msg.toString();
//							out.write(outText);
//							out.close();
//						} 
//						catch (IOException e) {
//							e.printStackTrace();
//						}
//					}
//					/*----End----*/
//				}
				
				/****************************************************************
				 * PCS PAYMENT BLOCKED ACCORDING TO REQUIRMENT : AYAN 16/01/2013
				 ****************************************************************/
				
				// PCS Payment : START
//				if(warfEndEBean.getStatus_flag().equals("S") && warfEndEBean.getPayment_mode().equals("P"))
//				{
//					String cnfasc="SELECT c FROM ConfirmationAdvAssChargesHeaderEBean c WHERE c.port_assessment_no=?1";
//					Query query = em.createQuery(cnfasc);
//					query.setParameter(1,warfEndEBean.getRef_endorsement_no());
//			
//					ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//					ConfirmationAdvAssChargesHeaderEBean cnfHeader=new ConfirmationAdvAssChargesHeaderEBean();
//					ArrayList cargoList = new ArrayList();
//					if(holder.size() > 0)
//					{
//						cnfHeader=(ConfirmationAdvAssChargesHeaderEBean) holder.get(0);
//						cargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(cnfHeader.getCargoList().toArray(), ConfirmationAdvAssChargesCargoDetailEBean.class.getName());
//						
//						String documentNo=cnfHeader.getCnfasc_document_number();
//
//						// Header : Start
//					
//						ArrayList cargoDetailList=new ArrayList();
//						PortEndorsementHeaderPojo headerPojo=new PortEndorsementHeaderPojo();
//						
//						headerPojo.setRecordType("F");
//						headerPojo.setVCN(cnfHeader.getVcn());
//						headerPojo.setPortGeneratedAssessmentNumber(cnfHeader.getPort_assessment_no());
//						headerPojo.setAssessmentDate(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getAssessment_date()));
//						headerPojo.setValidDateTime(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getValid_till_dt()));
//						headerPojo.setServiceCategory(cnfHeader.getService_category());
//						headerPojo.setCurrencyCode(cnfHeader.getCurrency_code());
//						headerPojo.setExchangeRate(cnfHeader.getExchange_rate());
//						headerPojo.setAgencyTypeQualifierCode(cnfHeader.getAgency_type_code());
//						headerPojo.setAgencyCode(cnfHeader.getAgency_code());
//						headerPojo.setImporterOrExporterCode(cnfHeader.getIe_code());
//						headerPojo.setLineCode(cnfHeader.getLine_mlo_code());
//						headerPojo.setGrossTotal(cnfHeader.getGross_total());
//						headerPojo.setRemission(cnfHeader.getRebate());
//						headerPojo.setTotalServiceTax(cnfHeader.getTot_service_tax());
//						headerPojo.setEducationCess(cnfHeader.getEducation_cess());
//						headerPojo.setHigherEducationCess(cnfHeader.getH_education_cess());
//						headerPojo.setOtherTaxes(cnfHeader.getOth_taxes());
//						headerPojo.setTotalPayableInINR(cnfHeader.getTot_payable_inr());
//						headerPojo.setApplicableTDSPercentage(cnfHeader.getApplicable_tds_percent());
//						headerPojo.setApplicableTDS(cnfHeader.getApplicable_tds());
//						headerPojo.setNetPayableInINR(cnfHeader.getNet_payable());
//						headerPojo.setMICRCode(cnfHeader.getPort_bank_micr_cd());
//						headerPojo.setIFSCCode(cnfHeader.getPort_bank_ifsc_cd());
//						headerPojo.setPortBankAccountNumber(cnfHeader.getPort_bank_acc_no());
//						headerPojo.setPDAccountNumber(cnfHeader.getPd_account_no());
//						headerPojo.setPDBalancePosition(cnfHeader.getPd_balance_position());
//						// Header : End
//						// Cargo Detail : Start
//					
//						for(int i=0;cargoList != null && i<cargoList.size();i++)
//						{
//							ConfirmationAdvAssChargesCargoDetailEBean cargoDetail=(ConfirmationAdvAssChargesCargoDetailEBean) cargoList.get(i);
//							PortEndorsementCargoDetailPojo detailPojo=new PortEndorsementCargoDetailPojo();
//							
//							detailPojo.setRecordType(cargoDetail.getRecord_type());
//							detailPojo.setRecordNumber(cargoDetail.getRecord_number());
//							detailPojo.setServiceType(cargoDetail.getService_type());
//							detailPojo.setSubServiceType(cargoDetail.getSub_service_type());
//							detailPojo.setQuantity1(cargoDetail.getQuantity_weight1());
//							detailPojo.setUnitOfMeasurement1(cargoDetail.getUom1());
//							detailPojo.setQuantity2(cargoDetail.getQuantity_weight2());
//							detailPojo.setUnitOfMeasurement2(cargoDetail.getUom2());
//							detailPojo.setCargoValue(cargoDetail.getCargo_value_cif_fob());
//							detailPojo.setNoOfPackage(cargoDetail.getNo_of_package());
//							detailPojo.setPackageType(cargoDetail.getType_of_package());
//							detailPojo.setDemurrageWt(cargoDetail.getWeight_demurrage());
//							detailPojo.setDemurrageUOM(cargoDetail.getUom_demurrage());
//							detailPojo.setDemurrageDateCalculate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getDate_demurrage_paid()));
//							detailPojo.setRate(cargoDetail.getRate());
//							detailPojo.setLandingDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getGeneral_landing_date()));
//							detailPojo.setLastFreeDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getLast_free_date()));
//							detailPojo.setServiceAmt(cargoDetail.getService_amount());
//							detailPojo.setRebateRate(cargoDetail.getRebate_rate());
//							detailPojo.setRebateAmount(cargoDetail.getRebate_tot_amount());
//							detailPojo.setWharfageEntNum(cargoDetail.getWharfage_entry_no());
//							detailPojo.setServiceAmtAftRebate(cargoDetail.getService_amount_after_rebate());
//							cargoDetailList.add(detailPojo);
//						}	
//						// Cargo Detail : End
//
//						Object[] ob=new Object[]{headerPojo,cargoDetailList};
//	
//						XStream xstream = this.getXstreamObject();
//						xstream.alias("ConfirmAsstOfCharges", Object[].class);
//						xstream.alias("ConfirmOfChargesHeader", PortEndorsementHeaderPojo.class);
//						xstream.alias("ServicesDetails", List.class);
//						xstream.alias("CargoService", PortEndorsementCargoDetailPojo.class);
//						String createdXML = xstream.toXML(ob);
//						StringBuffer wrapper = new StringBuffer(
//								"<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n");
//						wrapper.append(createdXML);		
//						String strxml = wrapper.toString();
//						System.out.println(wrapper);
//						
//						String fileNames = "CNFASC-"+documentNo+".xml";
//						String dirNames = EjbProperties
//							.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
//					
//						File dir = new File(dirNames);
//						if (dir.exists()) {
//							System.out.println("Directory already exists");
//						} 
//						else {
//							System.out.println("New Directory creation");
//							dir.mkdirs();
//						}
//						File actualFile = new File(dir, fileNames);
//						if (actualFile.createNewFile())
//							System.out.println("File is created");
//						try {
//							BufferedWriter out = new BufferedWriter(new FileWriter(
//									actualFile));
//						out.write(strxml);
//						out.close();
//						} 
//						catch (IOException e) {
//							e.printStackTrace();
//						}
//					}//End Of For Loop
//				}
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
	* Date of Creation:		30-OCTOBER-2012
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
	* Date of Creation:		30-OCTOBER-2012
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
	* Date of Creation:		30-OCTOBER-2012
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
		//String carCon = (String)ob[5];
		//String paymentMode = (String)ob[6];
		String agent = (String)ob[6];
		String cargo = (String)ob[7];
		String status = (String)ob[7];
		String zoneId = (String)ob[8];
		String vesselNo = (String)ob[9];
		String vesselName = (String)ob[10];
		String billNo = (String)ob[11];
		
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
		
		agent = "%"+agent+"%";
		cargo = "%"+cargo+"%";
		status = "%"+status+"%";
		vesselNo = "%"+vesselNo+"%";
		vesselName = "%"+vesselName+"%";
		billNo = "%"+billNo+"%";
		
		query = em.createQuery(" SELECT w.ref_endorsement_no,w.ref_endorsement_date,w.ref_assess_tot_amt," 
							 + " w.ref_actual_tot_amt,w.ref_refund_tot_amt,a.agent_nm,c.cargo_cd_desc,w.vessel_no,w.vessel_name," +
							 " (select min(x.bill_no) from CounterPaymentEBean x where x.ref_endorsement_no=w.ref_endorsement_no ) " 
							 + " FROM WharfageEndorsementHeaderEBean w,AgentRegistrationEBean a,WharfageChargesCargoEBean b,CargoEBean c "
							 + " WHERE NVL(UPPER(w.ref_endorsement_no),' ') LIKE ?1 " 
							 + " AND NVL(UPPER(to_char(w.ref_endorsement_date,'dd-MM-yyyy')),' ') LIKE ?2 "
							 + " AND NVL(UPPER(w.ref_assess_tot_amt),' ') LIKE ?3 "
							 + " AND NVL(UPPER(w.ref_actual_tot_amt),' ') LIKE ?4 "
							 + " AND NVL(UPPER(w.ref_refund_tot_amt),' ') LIKE ?5 "
							 + " AND w.appl_no NOT IN (SELECT ia_ea_no FROM UnclaimedCargoEBean u WHERE u.ia_ea_no = w.appl_no)"
							 + " AND NVL(UPPER(a.agent_nm),' ') LIKE ?6 "
							 + " AND NVL(UPPER(c.cargo_cd_desc),' ') LIKE ?7 " 
							 + " AND NVL(UPPER(DECODE(w.status_flag,'D','DRAFT','S','SUBMIT')),' ') LIKE ?8 " 
							 + " AND w.zone_id LIKE ?9 " 
							 + " AND NVL(UPPER(w.vessel_no),' ') LIKE ?10 " 
							 + " AND NVL(UPPER(w.vessel_name),' ') LIKE ?11 " 
							 + " AND NVL(UPPER(c.cargo_cd_desc),' ') LIKE ?7 " 
							 + " AND NVL(UPPER(w.bill_no),' ') LIKE ?12 " 
							 + " AND w.agent_customer_id = a.party_cd "
							 + " AND w.appl_no=b.appl_no "
							 + " AND b.cargo_code=c.cargo_cd "
							 + " ORDER BY w.ref_endorsement_no ");	
		
		query.setParameter(1, refEndorsementNo.toUpperCase());
		query.setParameter(2, refEndorsementDate.toUpperCase());
		query.setParameter(3, refAssessTotAmt.toUpperCase());
		query.setParameter(4, refActualTotAmt.toUpperCase());
		query.setParameter(5, refRefundTotAmt.toUpperCase());
		
		query.setParameter(6, agent.toUpperCase());
		query.setParameter(7, cargo.toUpperCase());
		query.setParameter(8, status.toUpperCase());
		query.setParameter(9, zoneId);
		query.setParameter(10, vesselNo);
		query.setParameter(11, vesselName);
		query.setParameter(12, billNo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			WharfageEndorsementHeaderEBean header=new WharfageEndorsementHeaderEBean();
			header.setRef_endorsement_no(result[0].toString());
			header.setRef_endorsement_date((Date)result[1]);
			header.setRef_endorsement_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
			if(result[2]!=null)
			header.setRef_assess_tot_amt(result[2].toString());
			if(result[3]!=null)
			header.setRef_actual_tot_amt(result[3].toString());
			if(result[4]!=null)
				header.setRef_refund_tot_amt(result[4].toString());
			header.setAgent_customer_name(result[5].toString());
			header.setCargo(result[6].toString());
			if(result[7]!=null)
				header.setVessel_no(result[7].toString());
			if(result[8]!=null)
				header.setVessel_name(result[8].toString());
			if(result[9]!=null)
				header.setBill_no(result[9].toString());
			newList.add(header);
		}


		return newList;
	}
			
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		30-OCTOBER-2012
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
			
			if(warfEndEBean.getRef_assess_st() == null)
				warfEndEBean.setRef_assess_st("0");
			if(warfEndEBean.getRef_assess_edu_cess() == null)
				warfEndEBean.setRef_assess_edu_cess("0");
			if(warfEndEBean.getRef_assess_h_edu_cess() == null)
				warfEndEBean.setRef_assess_h_edu_cess("0");
			double ass_st_inc_cess =Double.parseDouble(warfEndEBean.getRef_assess_st()) + Double.parseDouble(warfEndEBean.getRef_assess_edu_cess()) + Double.parseDouble(warfEndEBean.getRef_assess_h_edu_cess());
			warfEndEBean.setRef_assess_st(warfEndEBean.getRef_assess_st());
			warfEndEBean.setRef_assess_edu_cess(warfEndEBean.getRef_assess_edu_cess());
			warfEndEBean.setRef_assess_h_edu_cess(warfEndEBean.getRef_assess_h_edu_cess());
			
			if(warfEndEBean.getRef_actual_h_edu_cess() == null)
				warfEndEBean.setRef_actual_h_edu_cess("0");
			if(warfEndEBean.getRef_actual_st() == null)
				warfEndEBean.setRef_actual_st("0");
			if(warfEndEBean.getRef_actual_edu_cess() == null)
				warfEndEBean.setRef_actual_edu_cess("0");
			double act_st_inc_cess =Double.parseDouble(warfEndEBean.getRef_actual_h_edu_cess()) + Double.parseDouble(warfEndEBean.getRef_actual_st()) + Double.parseDouble(warfEndEBean.getRef_actual_edu_cess());
			warfEndEBean.setRef_actual_st(warfEndEBean.getRef_actual_st());
			warfEndEBean.setRef_actual_edu_cess(warfEndEBean.getRef_actual_edu_cess());
			warfEndEBean.setRef_actual_h_edu_cess(warfEndEBean.getRef_actual_h_edu_cess());
			double ref_st_inc_cess =ass_st_inc_cess - act_st_inc_cess;
			
			if(warfEndEBean.getRef_assess_tot_amt() == null)
				warfEndEBean.setRef_assess_tot_amt("0");
			//double ass_total = Double.parseDouble(warfEndEBean.getRef_assess_tot_amt()) + ass_st_inc_cess;
			if(warfEndEBean.getRef_actual_tot_amt() == null)
				warfEndEBean.setRef_actual_tot_amt("0");
			//double act_total = Double.parseDouble(warfEndEBean.getRef_actual_tot_amt()) + act_st_inc_cess;
			double ref_total = Double.parseDouble(warfEndEBean.getRef_assess_tot_amt()) - Double.parseDouble(warfEndEBean.getRef_actual_tot_amt());
			
			warfEndEBean.setAss_st_inc_cess(Double.toString(ass_st_inc_cess));
			warfEndEBean.setAct_st_inc_cess(Double.toString(act_st_inc_cess));
			warfEndEBean.setRef_st_inc_cess(Double.toString(ref_st_inc_cess));
			
			//warfEndEBean.setAss_total(String.valueOf(ass_total));
			//warfEndEBean.setAct_total(String.valueOf(act_total));
			warfEndEBean.setRef_assess_tot_amt(warfEndEBean.getRef_assess_tot_amt());
			warfEndEBean.setRef_actual_tot_amt(warfEndEBean.getRef_actual_tot_amt());
			warfEndEBean.setRef_total(Double.toString(ref_total));
			//----------------------------------------------------------------------------------------------
			String igmsbd=warfEndEBean.getIgmsbd();
			String key = warfEndEBean.getReqcoc_document_number();
			if(key != null) {
				key = key.replace("-", "").replace("/", "");
			} else {
				key = "";
			}
		 	if(igmsbd!=null){
				try {
					warfEndEBean.setIgmsbdDoc(ModelUtil.getUploadFile(igmsbd,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 }
			//--------------------------------------------------------------------------------------------------
		 	String boeleod=warfEndEBean.getBoeleod();
		 	 if(boeleod!=null){
				try {
					warfEndEBean.setBoeleodDoc(ModelUtil.getUploadFile(boeleod,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 } 
		 	 //--------------------------------------------------------------------------------------------------
		 	 String invod=warfEndEBean.getInvod();
		 	 if(invod!=null){
				try {
					warfEndEBean.setInvodDoc(ModelUtil.getUploadFile(invod,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 } 
		 	 //--------------------------------------------------------------------------------------------------
		 	 String pld=warfEndEBean.getPld();
		 	 if(pld!=null){
				try {
					warfEndEBean.setPldDoc(ModelUtil.getUploadFile(pld,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 } 
		 	 //--------------------------------------------------------------------------------------------------
		 	 String aod=warfEndEBean.getAod();
		 	 if(aod!=null){
				try {
					warfEndEBean.setAodDoc(ModelUtil.getUploadFile(pld,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 }
			/* Commented by Soumita as instructed by Subhabrata Da via e-mail */
			/*Query query = em.createNativeQuery("select "+ 
						"REF_CFS_NO CFS_NO, "+
						//"REF_ASSESSMENT_DATE cfs_date, "+//blocked by ayan @10/04/2013
						"TO_CHAR(REF_ASSESSMENT_DATE,'dd-MM-yyyy') cfs_date, " +//added by ayan @10/04/2013
						"(select AGENT_NM from po_mh_agent where PARTY_CD=CONSIGNEE_EXPORTER_CODE) CONSIGNEE_EXPORTER_CODE, "+
						"(select PORT_NM from vs_m_port where PORT_CD=ORG_DES_PORT) ORG_DES_PORT, "+
						"IGM_NO, "+
						"IGM_DATE, "+
						"SB_NO, "+
						"SB_DATE, "+
						"decode(TRADE_TYPE,'F','Foreign','C','Costal') Foreign_costal, "+
						"(select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE) CARGO_CODE, "+
						"decode(SHIP_STORE_FLG,'Y','Yes','N','No') SHIP_STORE_FLG "+
						"from "+
						"PO_T_WHARFAGE_CHARGE_CR a "+
						"where  APPL_NO='" + warfEndEBean.getAppl_no() +"'");*/
			
			/* Added by Soumita as instructred by Subhabrata Da via e-mail*/
			Query query = em.createNativeQuery("SELECT ref_cfs_no cfs_no,"+
					"TO_CHAR (ref_assessment_date,'dd-MM-yyyy') cfs_date,"+
					" (SELECT CONSIGN_NAME FROM PO_M_CONSIGNEE_EXPORT WHERE CONSIGNEE_CODE = consignee_exporter_code) consignee_exporter_code,"+
					" (SELECT port_nm FROM vs_m_port WHERE port_cd = org_des_port) org_des_port,"+
					" igm_no, "+
					" igm_date,"+
					" sb_no,"+
					"sb_date,"+
					" DECODE (trade_type, 'F', 'Foreign', 'C', 'Coastal') foreign_costal,"+
					"(SELECT cargo_cd_desc FROM vs_m_cargomst WHERE cargo_cd = cargo_code) cargo_code,"+
					" DECODE (ship_store_flg, 'Y', 'Yes', 'N', 'No') ship_store_flg"+
					" FROM po_t_wharfage_charge_cr a"+
					" WHERE appl_no = '"+warfEndEBean.getAppl_no()+"'");

			
			
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			System.out.println("************ "+ resultList.size());
			if(resultList.size() != 0){
				Object[] result=(Object[]) resultList.get(0);
				/* Commented By Soumita on 29.03.2013 as per cargo_mom_3 */
				
			//WharfageEndorsementHeaderEBean objNew = (WharfageEndorsementHeaderEBean)resultList.get(0);
			//WharfageEndorsementHeaderEBean objNew = new WharfageEndorsementHeaderEBean();
				
			/*warfEndEBean.setCfs_no(objNew.getCfs_no());
			warfEndEBean.setCfs_date_s(objNew.getCfs_date_s());
			warfEndEBean.setConsignee(objNew.getConsignee());
			warfEndEBean.setOrigin_dest(objNew.getOrigin_dest());
			warfEndEBean.setIgm_dt_s(objNew.getIgm_no());
			warfEndEBean.setIgm_dt_s(objNew.getIgm_dt_s());
			warfEndEBean.setSb_dt_s(objNew.getSb_dt_s());
			warfEndEBean.setSb_no(objNew.getSb_no());
			warfEndEBean.setForeign_coastal(objNew.getForeign_coastal());
			warfEndEBean.setCargo(objNew.getCargo());
			warfEndEBean.setShip_store_flag(objNew.getShip_store_flag());*/
				
			/* Added By Soumita on 29.03.2013 as per cargo_mom_3 */
				if(result[0]!=null)
					warfEndEBean.setCfs_no(result[0].toString());
				if(result[1]!=null)
					warfEndEBean.setCfs_date_s(result[1].toString());
				if(result[2]!=null)
					warfEndEBean.setConsignee(result[2].toString());
				if(result[3]!=null)
					warfEndEBean.setOrigin_dest(result[3].toString());
				if(result[4]!=null)
					warfEndEBean.setIgm_no(result[4].toString());//modified by ayan@10/04/2013
				if(result[5]!=null)
					warfEndEBean.setIgm_dt_s(result[5].toString());
				if(result[6]!=null)
					warfEndEBean.setSb_no(result[6].toString());
				if(result[7]!=null)
					warfEndEBean.setSb_dt_s(result[7].toString());
				
				if(result[8]!=null)
					warfEndEBean.setForeign_coastal(result[8].toString());
				if(result[9]!=null)
					warfEndEBean.setCargo(result[9].toString());
				if(result[10]!=null)
					warfEndEBean.setShip_store_flag(result[10].toString());
				
			}
			
			
			ModelUtil.loadData(warfEndEBean.getAssessmentDetail());
			ModelUtil.loadData(warfEndEBean.getActualDetail());
			
			WharfageEndorsementActualDetailEBean actualBean = new WharfageEndorsementActualDetailEBean();
			WharfageEndorsementAssDetailEBean assDetail = new WharfageEndorsementAssDetailEBean();
			if(warfEndEBean.getActualDetail().size() != 0 ){
			actualBean = warfEndEBean.getActualDetail().get(0);
			}
			if(warfEndEBean.getAssessmentDetail().size() != 0 ){
			assDetail = warfEndEBean.getAssessmentDetail().get(0);
			}
			
			if(assDetail.getQty_tons() == null)
				assDetail.setQty_tons("0");
			if(actualBean.getQty_tons() == null)
				actualBean.setQty_tons("0");
			//warfEndEBean.setRefund_qty_tons(String.valueOf(Double.parseDouble(assDetail.getQty_tons()) - Double.parseDouble(actualBean.getQty_tons())));
			assDetail.setQty_tons(assDetail.getQty_tons());
			actualBean.setQty_tons(actualBean.getQty_tons());
			warfEndEBean.setRefund_qty_tons(Double.toString(Double.parseDouble(assDetail.getQty_tons()) - Double.parseDouble(actualBean.getQty_tons())));
			
			warfEndEBean.setRefund_quantity_uom(actualBean.getQuantity_uom());
			warfEndEBean.setRefund_quantityUomDesc(actualBean.getQuantityUomDesc());
			
			if(assDetail.getQuantity_weight() == null)
				assDetail.setQuantity_weight("0");
			if(actualBean.getQuantity_weight() == null)
				actualBean.setQuantity_weight("0");
			//warfEndEBean.setRefund_quantity_weight(String.valueOf(Double.parseDouble(assDetail.getQuantity_weight()) - Double.parseDouble(actualBean.getQuantity_weight())));
			assDetail.setQuantity_weight(assDetail.getQuantity_weight());
			actualBean.setQuantity_weight(actualBean.getQuantity_weight());
			warfEndEBean.setRefund_quantity_weight(Double.toString(Double.parseDouble(assDetail.getQuantity_weight()) - Double.parseDouble(actualBean.getQuantity_weight())));
			
			if(assDetail.getFob_cif() == null)
				assDetail.setFob_cif("0");
			if(actualBean.getFob_cif() == null)
				actualBean.setFob_cif("0");
			assDetail.setFob_cif(assDetail.getFob_cif());
			actualBean.setFob_cif(actualBean.getFob_cif());
			warfEndEBean.setRefund_fob_cif(Double.toString(Double.parseDouble(assDetail.getFob_cif()) - Double.parseDouble(actualBean.getFob_cif())));
			
			if(assDetail.getAssess_rate() == null)
				assDetail.setAssess_rate("0");
			if(actualBean.getAssess_rate() == null)
				actualBean.setAssess_rate("0");
			// Commented by Soumita on 29.04.2013 to include 2 decimal places.
			//warfEndEBean.setRefund_rate(df.format(Double.parseDouble(actualBean.getAssess_rate())));
			assDetail.setAssess_rate(String.valueOf(Double.parseDouble(assDetail.getAssess_rate())));
			actualBean.setAssess_rate(String.valueOf(Double.parseDouble(actualBean.getAssess_rate())));
			warfEndEBean.setRefund_rate(String.valueOf(Double.parseDouble(actualBean.getAssess_rate())));
			
			if(assDetail.getAssess_amt() == null)
				assDetail.setAssess_amt("0");
			if(actualBean.getAssess_amt() == null)
				actualBean.setAssess_amt("0");
			assDetail.setAssess_amt(assDetail.getAssess_amt());
			actualBean.setAssess_amt(actualBean.getAssess_amt());
			warfEndEBean.setRefund_amount(((Double.toString(Double.parseDouble(assDetail.getAssess_amt()) - Double.parseDouble(actualBean.getAssess_amt())))));
			
			
			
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
	* Date of Creation:		30-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Endorsement Number through function.
	*
	********************************************************************/
	private String getEndorseNo(String zoneId)
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql="SELECT PO_PROCESS_PKG.GEN_PO_ENDORSE_NO_FN('"+zoneId+"') FROM DUAL";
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
	* Date of Creation:		30-OCTOBER-2012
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
	public Object lookUpVessel(Object ob) {
		
		Object[] param=(Object[]) ob;
		
		Query query = em.createQuery("SELECT p FROM PortVesselInfoViewEBean p " +
									 "WHERE NVL(DECODE(SUBSTR(p.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
									 "ORDER BY p.vessel_no DESC ");
		query.setParameter(1, param[1].toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object lookUpApplicationNo(String params) {
		
		Query query = em.createQuery("SELECT p FROM PortAssessmentApplicationNoViewEBean p where p.vcn like ?1 "+
									 " and p.appl_no not in (select w.appl_no from WharfageEndorsementHeaderEBean w where w.status_flag='S')"+
									 " order by p.appl_no desc");
		query.setParameter(1, params);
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
	* @author 	: 			Rittwika 
	* Method Name:			callProcess
	* Date of Creation:		31-OCTOBER-2012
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
   	* Date of Creation:		05-NOV-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************//*	
   	   	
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
   	
   	*//*********************************************************************
   	*
   	* Method Name:			returnEDIMsgForWharfageEndorsement
   	* Date of Creation:		05-NOV-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************//*	
   	
	private Object returnEDIMsgForWharfageEndorsement(Object obj) {
		CounterPaymentEBean wharfEndEBean = (CounterPaymentEBean)obj;
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:	
		
		    Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			PreparedStatement ps = null;
			String srl = "";

			try {
				 The following block of code decides which type of file is to be generated - Start 
				String fileType = "";
				
				if(Double.parseDouble(wharfEndEBean.getRef_refund_tot_amt()) > 0)
				{
					fileType = "CRN";
				}
				else if (Double.parseDouble(wharfEndEBean.getRef_refund_tot_amt()) < 0)
				{
					fileType = "DBN";
				}
				 The above block of code decides which type of file is to be generated - End 
				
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

	}*/
	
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

	@Override
	public String lookUpAutoVessel(String[] params) {
		String s=" SELECT vessel_no,vessel_name,calinv_vcn " +
				 " FROM PortVesselInfoViewEBean p " +
				 " WHERE NVL(DECODE(SUBSTR(p.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zone " +
				 " AND UPPER(vessel_no) LIKE (:vesselNo)" +
				 " ORDER BY p.vessel_no DESC ";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}

	@Override
	public String lookUpAutoApplicationNo(String[] params) {
		String s="SELECT appl_no,appl_name,party_name,appl_type,agent_customer_id,assess_qty,actual_qty,location_type,message_field " +
				"FROM PortAssessmentApplicationNoViewEBean p " +
				"where p.vcn like :vcn " +
				" and p.appl_no not in (select w.appl_no from WharfageEndorsementHeaderEBean w where w.status_flag='S')"+
				"AND UPPER(appl_no) LIKE UPPER(:applNo) order by p.appl_no desc";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
}
