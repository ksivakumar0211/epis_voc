package model.cargoOperation.transaction.wharfageChargesCargo;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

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

import model.cargoOperation.transaction.depositAccount.DepositAccountEBean;
import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationConventionalDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.transaction.assessment.CNFASCDocumentDetailsPojo;
import model.portOperation.transaction.assessment.CNFASCDocumentExchangeDetailsPojo;
import model.portOperation.transaction.assessment.CNFASCDocumentHeaderPojo;
import model.portOperation.transaction.assessment.CNFASCDocumentReferencePojo;
import model.portOperation.transaction.assessment.CNFASCDocumentSummaryPojo;
import model.portOperation.transaction.assessment.ConfirmAsstOfCharges;
import model.portOperation.transaction.assessment.ConfirmationAdvAssChargesCargoDetailEBean;
import model.portOperation.transaction.assessment.ConfirmationAdvAssChargesHeaderEBean;
import model.portOperation.transaction.assessment.PortAssessmentCargoDetailPojo;
import model.portOperation.transaction.assessment.PortAssessmentDetailEBean;
import model.portOperation.transaction.assessment.PortAssessmentHeaderEBean;
import model.portOperation.transaction.assessment.PortAssessmentHeaderPK;
import model.portOperation.transaction.assessment.PortAssessmentHeaderPojo;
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
 * Session Bean implementation class WharfageChargesCargoSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class WharfageChargesCargoSBean implements WharfageChargesCargoSBeanRemote, WharfageChargesCargoSBeanLocal {

	@PersistenceContext 	
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public WharfageChargesCargoSBean() {
        // TODO Auto-generated constructor stub
    }

	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public Object add(Object obj) {
		
		
		Connection conn = null;
		CallableStatement cs = null;
		try 
		{
			userTransaction.begin();
			WharfageChargesCargoEBean wharfage=(WharfageChargesCargoEBean) obj;
			
			
			ImportExportApplicationHeaderEBean importExport=new ImportExportApplicationHeaderEBean();
			String iaEaNo="";
			
			if(wharfage.getCargo_cont_type().equals("CON"))
			{
				
				/*******************************************
				 * Retriving value from @Transient fields 
				 *******************************************/
				
				wharfage.setApplication_type(wharfage.getApplication_type_conv());
				wharfage.setCha_party_cd(wharfage.getCha_party_conv_cd());
				wharfage.setVcn(wharfage.getVcn_conv());
				wharfage.setVessel_no(wharfage.getVessel_no_conv());
				wharfage.setIgm_no(wharfage.getIgm_no_conv());
				
				//wharfage.setIgm_date(wharfage.getIgm_date_conv());
				wharfage.setIgm_date_s(wharfage.getIgm_date_conv_s());
				
				wharfage.setSb_no(wharfage.getSb_no_conv());
				
				//wharfage.setSb_date(wharfage.getSb_date_conv());
				wharfage.setSb_date_s(wharfage.getSb_date_conv_s());
				
				//wharfage.setExempted_flag(wharfage.getExempted_flag_conv());
				wharfage.setTrade_type(wharfage.getTrade_type_conv());
				wharfage.setLine_no(wharfage.getLine_no_conv());
				wharfage.setSub_line_no(wharfage.getSub_line_no_conv());
				//wharfage.setExempted_flag(wharfage.getExempted_flag_conv());
				//wharfage.setHazardous(wharfage.getHazardous_conv());
				wharfage.setQuantity_in_tons(wharfage.getQuantity_in_tons_conv());
				
				double fob=0;
				double cif=0;
				if(!wharfage.getFob().equals(""))
				{
					try {
						fob=Double.parseDouble(wharfage.getFob());
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
				if(!wharfage.getCif().equals(""))
				{
					try {
						cif=Double.parseDouble(wharfage.getCif());
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
				
				if(cif > fob)
					wharfage.setFob_cif(wharfage.getCif());
				else
					wharfage.setFob_cif(wharfage.getFob());
				
				
			}
			else
			{
				/*******************************************
				 * Retriving value from @Transient fields 
				 *******************************************/

				wharfage.setApplication_type(wharfage.getApplication_type_cont());
				wharfage.setCha_party_cd(wharfage.getCha_party_cont_cd());
				wharfage.setVcn(wharfage.getVcn_cont());
				wharfage.setVessel_no(wharfage.getVessel_no_cont());
				wharfage.setIgm_no(wharfage.getIgm_no_cont());
				
				//wharfage.setIgm_date(wharfage.getIgm_date_cont());
				wharfage.setIgm_date_s(wharfage.getIgm_date_cont_s());
				
				wharfage.setSb_no(wharfage.getSb_no_cont());
				
				//wharfage.setSb_date(wharfage.getSb_date_cont());
				wharfage.setSb_date_s(wharfage.getSb_date_cont_s());
				
				//wharfage.setExempted_flag(wharfage.getExempted_flag_cont());
				wharfage.setTrade_type(wharfage.getTrade_type_cont());
				wharfage.setLine_no(wharfage.getLine_no_cont());
				wharfage.setSub_line_no(wharfage.getSub_line_no_cont());
				wharfage.setBl_no(wharfage.getBl_no());
				wharfage.setBl_date(new Date(wharfage.getBl_date_s()));
				//wharfage.setExempted_flag(wharfage.getExempted_flag_cont());
				//wharfage.setHazardous(wharfage.getHazardous_cont());
				
				
				if(wharfage.getNo_of_e20ft().length() == 0 || wharfage.getNo_of_e20ft().equals(""))
					wharfage.setNo_of_e20ft("0");
				
				if(wharfage.getNo_of_l20ft().length() == 0 || wharfage.getNo_of_l20ft().equals(""))
					wharfage.setNo_of_l20ft("0");
				
				if(wharfage.getNo_of_e40ft().length() == 0 || wharfage.getNo_of_e40ft().equals(""))
					wharfage.setNo_of_e40ft("0");
				
				if(wharfage.getNo_of_l40ft().length() == 0 || wharfage.getNo_of_l40ft().equals(""))
					wharfage.setNo_of_l40ft("0");
			}
			
			/*******************************************************
			 * Data Insertion IN Import/Export Application : Start
			 *******************************************************/
			
			importExport.setVessel_no(wharfage.getVessel_no());
			
			// PK Generation of ImportExportApplicationHeaderEBean : Start 
			
			if(wharfage.getApplication_type().equals("I") )//|| wharfage.getApplication_type().equals("T"))
				iaEaNo=this.getImportExportPrimaryKey(importExport.getVessel_no()+"/I/");
			else
				iaEaNo=this.getImportExportPrimaryKey(importExport.getVessel_no()+"/E/");
			
			// PK Generation of ImportExportApplicationHeaderEBean : End
			
			
			
			importExport.setIa_ea_no(iaEaNo);
			importExport.setIa_ea_amend_srl_no("0");
			importExport.setIa_ea_closure("N");
			importExport.setIa_ea_activity("N");
			importExport.setApplication_date(new Date());
			
			importExport.setPurpose(wharfage.getApplication_type());
			importExport.setManifest_cargo_type(wharfage.getCargo_cont_type());
			importExport.setParty_cd(wharfage.getCha_party_cd());
			importExport.setStatus_flag("S");
			importExport.setCreated_by(wharfage.getCreated_by());
			importExport.setCreated_on(wharfage.getCreated_on());
			importExport.setVcn(wharfage.getVcn());
			importExport.setVessel_in_distress(wharfage.getVessel_in_distress());
			importExport.setZone_id(wharfage.getZone_id());
			importExport.setExem_reason_cd(wharfage.getExem_reason_cd());
			importExport.setExempted(wharfage.getExempted_flag());
			importExport.setConsignee(wharfage.getConsignee_exporter_code());
			importExport.setShip_store_flag(wharfage.getShip_store_flg());
			    /**************************************************************************
				 * Date insertion in ImportExportApplicationConventionalDetailEBean : Start
				 **************************************************************************/
				if(wharfage.getCargo_cont_type().equals("CON"))
				{
					ImportExportApplicationConventionalDetailEBean conv=new ImportExportApplicationConventionalDetailEBean();
					
					conv.setIa_ea_no(importExport.getIa_ea_no());
					conv.setIa_ea_amend_srl_no(importExport.getIa_ea_amend_srl_no());
					conv.setItem_no("1");
					conv.setCargo_cd(wharfage.getCargo_code());
					conv.setCargo_category(wharfage.getCargo_category());
					conv.setHazardious_cargo(wharfage.getHazardous());
					conv.setTrade_type(wharfage.getTrade_type());
					conv.setIgm_no(wharfage.getIgm_no());
					conv.setIgm_date(wharfage.getIgm_date());
					conv.setLine_no(wharfage.getLine_no());
					conv.setSub_line_no(wharfage.getSub_line_no());
					conv.setSb_no(wharfage.getSb_no());
					conv.setSb_date(wharfage.getSb_date());
					conv.setQuantity_weight(wharfage.getQuantity());
					conv.setQty_tons(wharfage.getQuantity_in_tons());
					conv.setQuantity_uom(wharfage.getUom());
					conv.setCreated_by(wharfage.getCreated_by());
					conv.setCreated_on(wharfage.getCreated_on());
					conv.setOrg_des_port(wharfage.getOrg_des_port());
					conv.setOrg_des_country(wharfage.getOrg_des_country());
					conv.setFob_cif(wharfage.getFob_cif());
					// Putting Data in Header Table
					
					ArrayList convList=new ArrayList();
					convList.add(conv);
					
					importExport.setConventional(convList);
				}
				
				/*************************************************************************
				 * Date insertion in ImportExportApplicationConventionalDetailEBean : End
				 *************************************************************************/
			
				
				
				
				
				/**************************************************************************
				 * Date insertion in ImportExportApplicationContainerDetailEBean : Start
				 **************************************************************************/
				if(wharfage.getCargo_cont_type().equals("CNT"))
				{
					ArrayList contList=new ArrayList();
					for(int i=1;i<=4;i++)
					{
					
						ImportExportApplicationContainerDetailEBean cont=new ImportExportApplicationContainerDetailEBean();
						
						cont.setIa_ea_no(importExport.getIa_ea_no());
						cont.setIa_ea_amend_srl_no(importExport.getIa_ea_amend_srl_no());
						
						cont.setHazardious_cargo(wharfage.getHazardous());
						cont.setTrade_type(wharfage.getTrade_type());
						cont.setIgm_no(wharfage.getIgm_no());
						cont.setIgm_date(wharfage.getIgm_date());
						cont.setLine_no(wharfage.getLine_no());
						cont.setSub_line_no(wharfage.getSub_line_no());
						cont.setSb_no(wharfage.getSb_no());
						cont.setSb_date(wharfage.getSb_date());
						cont.setCreated_by(wharfage.getCreated_by());
						cont.setCreated_on(wharfage.getCreated_on());
						
	//					int noOfContainer=Integer.parseInt(wharfage.getNo_of_e20ft())+
	//										Integer.parseInt(wharfage.getNo_of_e40ft())+
	//										Integer.parseInt(wharfage.getNo_of_l20ft())+
	//										Integer.parseInt(wharfage.getNo_of_l40ft());
	//					
	//					cont.setQty_tons(Integer.toString(noOfContainer));
						
					
					
						
						if(i==1)
						{
							cont.setQty_tons(wharfage.getNo_of_e20ft());
							cont.setCtr_load_cd("E");
							cont.setContainer_srl_no("1");
							cont.setCnt_len("20");
						}
						if(i==2)
						{
							cont.setQty_tons(wharfage.getNo_of_e40ft());
							cont.setCtr_load_cd("E");
							cont.setContainer_srl_no("2");
							cont.setCnt_len("40");
						}
						if(i==3)
						{
							cont.setQty_tons(wharfage.getNo_of_l20ft());
							cont.setCtr_load_cd("F");
							cont.setContainer_srl_no("3");
							cont.setCnt_len("20");
						}
						if(i==4)
						{
							cont.setQty_tons(wharfage.getNo_of_l40ft());
							cont.setCtr_load_cd("F");
							cont.setContainer_srl_no("4");
							cont.setCnt_len("40");
						}
						
						contList.add(cont);
					}
					
					
					
					// Putting Data in Header Table
					
					
			
					importExport.setContainer(contList);
				}
				/**************************************************************************
				 * Date insertion in ImportExportApplicationContainerDetailEBean : End
				 **************************************************************************/
			
			em.persist(importExport);
			em.flush();
			
			/*******************************************************
			 * Data Insertion IN Import/Export Application : End
			 *******************************************************/
			
			wharfage.setAppl_no(iaEaNo);  // Generated after submission of ImportExportApplicationHeaderEBean
			
			/********************************************************
			 * Data Insertion IN PortAssessmentHeaderEBean : Start
			 ********************************************************/
			
			PortAssessmentHeaderEBean assess=new PortAssessmentHeaderEBean();
			
			String cfsNo=this.getCfsNo(wharfage.getZone_id());
			String pk= this.getPrimaryKey(cfsNo);
			
			String billNo=this.getBillNo();
			
			assess.setAppl_no(wharfage.getAppl_no());
			assess.setRef_assessment_no(pk);
			assess.setRef_cfs_no(cfsNo);
			assess.setBill_no(billNo);
			assess.setPayment_mode("P");
			assess.setStatus_flag("D");
			assess.setRef_assessment_date(new Date());
			assess.setAgent_customer_id(wharfage.getCha_party_cd());
			assess.setBill_to_party_id(wharfage.getCha_party_cd());
			
			//header.setRef_assessment_date_s());
			assess.setEndorsed_flag("N");
			
			
			assess.setCreated_by(wharfage.getCreated_by());
			assess.setCreated_on(wharfage.getCreated_on());
			
			assess.setRef_cfs_amend_no("0");
			assess.setVessel_no(wharfage.getVessel_no());
			assess.setVessel_name(wharfage.getVessel_name());
			assess.setVcn(wharfage.getVcn());
			assess.setAppl_name("IA_EA");
			assess.setAppl_type(wharfage.getApplication_type());
			assess.setLocation_type(wharfage.getBerth_location_type());
			if(wharfage.getCargo_cont_type().equals("CON"))
				assess.setCargo_cont_type("CARGO");
			else
				assess.setCargo_cont_type("CONTAINER");
			assess.setService_code("S/26");
			assess.setZone_id(wharfage.getZone_id());
			assess.setPenality_amt(wharfage.getPenality_amt());
			
			em.persist(assess);
			em.flush();
			
			String currentDate=ModelUtil.dateYYYYToString(new Date());
			
			conn = ModelUtil.getDSConnection();
			cs = conn.prepareCall("{call PO_PROCESS_PKG.proc_wharfage_assessment(?,?,?,?,?,?)}");
			
			cs.setString(1, assess.getAppl_no());
			cs.setString(2, assess.getAppl_name());//need to check
			cs.setString(3, assess.getRef_assessment_no());
			cs.setString(4, assess.getRef_cfs_no());
			cs.setString(5, currentDate);
			cs.setString(6, assess.getCreated_by());
			cs.execute();
			cs.close();
			conn.close();
			
			String updQury="UPDATE PortAssessmentHeaderEBean SET status_flag='S' WHERE ref_assessment_no=?1 AND ref_cfs_no=?2";
			Query q=em.createQuery(updQury);
			q.setParameter(1,assess.getRef_assessment_no());
			q.setParameter(2,assess.getRef_cfs_no());
			q.executeUpdate();
			em.flush();
			
			/********************************************************
			 * Data Insertion IN PortAssessmentHeaderEBean : End
			 ********************************************************/
			
			/********************************************************
			 * Data Insertion IN WharfageChargesCargoEBean : Start
			 ********************************************************/
			
			wharfage.setRef_assessment_no(pk);
			wharfage.setRef_cfs_no(cfsNo);
			wharfage.setRef_cfs_amend_no("0");
			wharfage.setRef_assessment_date(new Date());
			
			em.persist(wharfage);
			em.flush();
			
			/********************************************************
			 * Data Insertion IN WharfageChargesCargoEBean : End
			 ********************************************************/
			
			userTransaction.commit();
			
			if((wharfage.getCommon_ref_number().length() > 0 || !wharfage.getCommon_ref_number().equals("")) && wharfage.getDeposit_flag().equals("N"))
				generatePCSMessage(assess);
			String pks=pk+","+iaEaNo+","+cfsNo;
			return new String[] {"success", pks};
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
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
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			
			int se = eMsg.indexOf(":");
	        int ee = eMsg.indexOf("\n");
	        eMsg = eMsg.substring(se,ee);
	        int c = eMsg.lastIndexOf(":");
	        eMsg = eMsg.substring(c);
	        eMsg = eMsg.replace(":", "");
			
			return new String[] { "err", eMsg };
		}
	}
	

	
	


	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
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

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		try 
		{
			userTransaction.begin();
			String[] pk=(String[]) obj;
			WharfageChargesCargoEBean wharfage=(WharfageChargesCargoEBean) 
													em.find(WharfageChargesCargoEBean.class,
														new WharfageChargesCargoPK(pk[0],pk[1]));
			
			
			PortAssessmentHeaderEBean assess=(PortAssessmentHeaderEBean) 
													em.find(PortAssessmentHeaderEBean.class,
														new PortAssessmentHeaderPK(pk[0],pk[1]));
			
			
			
			wharfage.setAssessed_amount(assess.getRef_assess_amt());
			
			double totalServiceTax=0;
			try {
				totalServiceTax = Double.parseDouble(assess.getRef_assess_st())+
												Double.parseDouble(assess.getRef_assess_edu_cess())+
												Double.parseDouble(assess.getRef_assess_h_edu_cess());
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			 DecimalFormat df = new DecimalFormat("########");
			 
			wharfage.setService_tax(df.format(totalServiceTax));
			try {
				wharfage.setPayable_amount(df.format(Double.parseDouble(assess.getRef_assess_tot_amt())));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			try {
				wharfage.setAssessed_edu_cess(df.format(Double.parseDouble(assess.getRef_assess_edu_cess())));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			try {
				wharfage.setAssessed_higher_edu_cess(df.format(Double.parseDouble(assess.getRef_assess_h_edu_cess())));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			try {
				wharfage.setAssessed_tds(df.format(Double.parseDouble(assess.getRef_assess_tds())));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			double penalty=0;
			double assessed=0;
			try {
				penalty=Double.parseDouble(assess.getPenality_amt());
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
				System.out.println("OK");
			}
			
			try {
				assessed=Double.parseDouble(wharfage.getPayable_amount());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
				System.out.println("OK");
			}
			
			try {
				wharfage.setTotal_payable_amount(df.format((penalty+assessed)));
				wharfage.setPenality_amt(df.format(penalty));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			@SuppressWarnings("unchecked")
			ArrayList<PortAssessmentDetailEBean> assessDetailList=(ArrayList<PortAssessmentDetailEBean>) ModelUtil.getArrayListFromPersistanceBag(assess.getAssessmentDetail().toArray(), PortAssessmentDetailEBean.class.getName());
			if(assessDetailList != null)
			{
				PortAssessmentDetailEBean assessDetail=(PortAssessmentDetailEBean) assessDetailList.get(0);
				wharfage.setWharfage_rate(assessDetail.getAssess_rate());
			}
			//----------------------------------------------------------------------------------------------
			String igmsbd=wharfage.getIgmsbd();
			String key = wharfage.getReqcoc_document_number();
			if(key != null) {
				key = key.replace("-", "").replace("/", "");
			} else {
				key = "";
			}
		 	if(igmsbd!=null){
				try {
					wharfage.setIgmsbdDoc(ModelUtil.getUploadFile(igmsbd,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 }
			//--------------------------------------------------------------------------------------------------
		 	String boeleod=wharfage.getBoeleod();
		 	 if(boeleod!=null){
				try {
					wharfage.setBoeleodDoc(ModelUtil.getUploadFile(boeleod,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 } 
		 	 //--------------------------------------------------------------------------------------------------
		 	 String invod=wharfage.getInvod();
		 	 if(invod!=null){
				try {
					wharfage.setInvodDoc(ModelUtil.getUploadFile(invod,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 } 
		 	 //--------------------------------------------------------------------------------------------------
		 	 String pld=wharfage.getPld();
		 	 if(pld!=null){
				try {
					wharfage.setPldDoc(ModelUtil.getUploadFile(pld,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 } 
		 	 //--------------------------------------------------------------------------------------------------
		 	 String aod=wharfage.getAod();
		 	 if(aod!=null){
				try {
					wharfage.setAodDoc(ModelUtil.getUploadFile(pld,key,"proj.server.fileupload.dir","#"));
				} catch (Exception e) {
						e.printStackTrace();
				}
			 } 
			
			
			userTransaction.commit();
			return wharfage;
		} catch (Exception e) {
			
			e.printStackTrace();
			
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
			
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			
			return new String[] { "err", eMsg };
		}
	}

	private String getPrimaryKey(String appNo) {
		
		try {
			String query="SELECT PO_PROCESS_PKG.GEN_PO_ASSESS_NO_FN_WHARFAGE(?1) FROM DUAL";
			Query q=em.createNativeQuery(query);
			q.setParameter(1, appNo);
			@SuppressWarnings("rawtypes")
			ArrayList valueList=(ArrayList) q.getResultList();
			return valueList.get(0).toString();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}
	
	private String getCfsNo(String zoneId) {
		
		try {
			String query="SELECT PO_PROCESS_PKG.GEN_PO_WHARFAGE_CFS_NO_FN(?1) FROM DUAL";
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
	
	@SuppressWarnings("unchecked")
	private String getImportExportPrimaryKey(String prefix)
	{
		String[] vals=(String[]) prefix.split("/");
		String vesselNo=vals[0]+"/"+vals[1];
		String key="";
		//String s="SELECT '"+prefix+"'||LPAD((NVL(MAX(TO_NUMBER(SUBSTR(IA_EA_NO,14,7))),0) + 1),7,0) FROM PO_TH_IA_EA WHERE IA_EA_NO LIKE '"+vesselNo+"%' ";//AND PURPOSE LIKE '"+vals[1]+"' ";
		String s="SELECT '"+prefix+"'||(NVL(MAX(TO_NUMBER(SUBSTR(IA_EA_NO,14,7))),0) + 1) FROM PO_TH_IA_EA WHERE IA_EA_NO LIKE '"+vesselNo+"%' AND PURPOSE LIKE '"+vals[2]+"' ";
		System.out.println(s);
		Query q=em.createNativeQuery(s);
		ArrayList<Object> keyList=(ArrayList<Object>) q.getResultList();
		key=keyList.get(0).toString();
		return key;
	}
	
	private String getBillNo() {
		
		try {
			String query="SELECT PO_PROCESS_PKG.GEN_PO_BILL_NO_FN_WHARF_ASS() FROM DUAL";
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

	@Override
	public Object filteredShow(Object ob) {
	    Object[] obj = (Object[]) ob;
	    
	    // Debug: Print all parameters
	    System.out.println("=== DEBUG: Parameters received in filteredShow ===");
	    for (int i = 0; i < obj.length; i++) {
	        System.out.println("obj[" + i + "] = " + (obj[i] != null ? "'" + obj[i].toString() + "'" : "null"));
	    }
	    System.out.println("=== END DEBUG ===");
	    
	    // CORRECTED QUERY
	    String q = " SELECT DISTINCT w " +
	               " FROM WharfageChargesCargoEBean w " +
	               " LEFT JOIN w.vesselInfo v " +
	               " LEFT JOIN w.consignee c " +
	               " LEFT JOIN w.cha cha " +
	               " LEFT JOIN w.assessment ass " +
	               " LEFT JOIN w.cargo cargo " +
	               " LEFT JOIN w.endr endr " +
	               " WHERE (w.ref_cfs_no IS NULL OR UPPER(w.ref_cfs_no) LIKE ?1) " +
	               " AND (w.ref_assessment_date IS NULL OR TO_CHAR(w.ref_assessment_date,'dd-MM-yyyy HH24:mi') LIKE ?2) " +
	               " AND (w.vessel_no IS NULL OR UPPER(w.vessel_no) LIKE ?3) " +
	               " AND (v.vessel_name IS NULL OR UPPER(v.vessel_name) LIKE ?4) " +
	               " AND (w.appl_no IS NULL OR UPPER(w.appl_no) LIKE ?5) " +
	               " AND (cha.agent_nm IS NULL OR UPPER(cha.agent_nm) LIKE ?6) " +
	               " AND (c.consign_name IS NULL OR UPPER(c.consign_name) LIKE ?7) " +
	               " AND (cargo.cargo_cd_desc IS NULL OR UPPER(cargo.cargo_cd_desc) LIKE ?8) " +
	               " AND (w.quantity IS NULL OR UPPER(w.quantity) LIKE ?9) " +
	               " AND (ass.ref_assess_tot_amt IS NULL OR UPPER(ass.ref_assess_tot_amt) LIKE ?10) " +
	               " AND w.zone_id LIKE ?11 " +
	               " AND (endr.ref_endorsement_no IS NULL OR UPPER(endr.ref_endorsement_no) LIKE ?12) " +
	               " ORDER BY w.created_on DESC";
	    
	    System.out.println("Query---------------------------->" + q);
	    
	    Query query = em.createQuery(q);
	    
	    // Process parameters correctly
	    String[] processedParams = new String[12];
	    
	    for (int i = 0; i < 12; i++) {
	        String paramValue = "";
	        if (i < obj.length && obj[i] != null) {
	            paramValue = obj[i].toString().trim();
	        }
	        
	        // Special handling for different parameters
	        if (paramValue.isEmpty()) {
	            processedParams[i] = "%";  // Match all if empty
	        } else {
	            // For zone_id (parameter 11), don't add wildcards if it's a specific value
	            if (i == 10) { // zone_id is parameter 11 (0-based index 10)
	                processedParams[i] = paramValue;
	            } 
	            // For date field (parameter 2), handle differently
	            else if (i == 1) { // date field
	                processedParams[i] = paramValue + "%"; // Match starting with this date
	            }
	            // For other fields, add wildcards for partial matching
	            else {
	                processedParams[i] = "%" + paramValue.toUpperCase() + "%";
	            }
	        }
	        
	        System.out.println("Setting parameter " + (i+1) + " to: '" + processedParams[i] + "'");
	        query.setParameter(i+1, processedParams[i]);
	    }
	    
	    // Prepare parameters for pagination
	    Object[] paramsForPagination = new Object[14];
	    
	    // Copy processed parameters
	    for (int i = 0; i < 12; i++) {
	        paramsForPagination[i] = processedParams[i];
	    }
	    
	    // Add pagination parameters - you should get these from request
	    // For now, use defaults or check if they're in obj array
	    if (obj.length > 12) {
	        paramsForPagination[12] = obj[12]; // start index
	        paramsForPagination[13] = obj[13]; // page size
	    } else {
	        paramsForPagination[12] = "1";  // default start index
	        paramsForPagination[13] = "50"; // default page size
	    }
	    
	    System.out.println("Calling getEQLRangeQuery...");
	    
	    Object[] ret = ModelUtil.getEQLRangeQuery(em, q, paramsForPagination);
	    System.out.println("ret array length: " + ret.length);
	    
	    if (ret.length > 0 && ret[0] instanceof List) {
	        List<?> resultList = (List<?>) ret[0];
	        System.out.println("Number of records returned: " + resultList.size());
	    }
	    
	    @SuppressWarnings("unchecked")
	    ArrayList<Object> finalResult = (ArrayList<Object>) ret[0];
	    finalResult.add(ret[1]);
	    
	    return finalResult;
	}
	@Override
	public Object lookUpREQCAC(Object ob) {
		Object[] obj=(Object[]) ob;
		String s=" SELECT w " +
				 " FROM WharfageChargesReqcacViewEBean w " +
				 " WHERE NVL(DECODE(SUBSTR(w.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
				 " AND w.reqcoc_document_number NOT IN (SELECT NVL(p.reqcoc_document_number,'0') FROM WharfageChargesCargoEBean p)" +
				 " ORDER BY w.request_date DESC";
		
		Query query = em.createQuery(s);
		query.setParameter(1, obj[1].toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpVesselNumber(Object ob) {
		
		String s=" SELECT p FROM PortVesselInfoViewEBean p WHERE p.vessel_no IS NOT NULL " +
				 " AND NVL(DECODE(SUBSTR(p.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
				 " ORDER BY p.vessel_name ";
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;

	}
	
	@Override
	public Object lookUpCargoHandlingAgent(Object ob) {
		Query query = em.createQuery("SELECT a " +
										"FROM AgentRegistrationEBean a,AgentBankDetailsEBean b " +
										"WHERE a.del_flag='N' " +
										"and a.party_cd=b.party_cd " +
										"AND b.agent_category='CH' ORDER BY a.agent_nm ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object lookUpLocationType(Object ob) {
		
		String s="";
		if(ob.toString().equals(""))
			s="SELECT p FROM PortAssessmentLocationTypeViewEBean p";
		else
			s="SELECT p FROM PortAssessmentLocationTypeViewEBean p WHERE p.short_name='"+ob+"'";
		
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object lookUpConsignee(Object ob) {
		
		Query query = em.createQuery("SELECT p FROM ConsigneeExporterMasterEBean p ORDER BY p.consign_name");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object calculateAmount(Object obj) {
		try {
			
			WharfageChargesCargoEBean wharfage=(WharfageChargesCargoEBean) obj;
			String currentDate=ModelUtil.dateYYYYToString(new Date());
			if(wharfage.getCargo_cont_type().equals("CON"))
			{
				wharfage.setTrade_type(wharfage.getTrade_type_conv());
				wharfage.setQuantity_in_tons(wharfage.getQuantity_in_tons_conv());
				
				if(wharfage.getFob().length() > 0)
					wharfage.setFob_cif(wharfage.getFob());
				else if(wharfage.getCif().length() > 0)
					wharfage.setFob_cif(wharfage.getCif());
				else
					wharfage.setFob_cif("0");
				
				wharfage.setNo_of_e20ft("0");
				wharfage.setNo_of_l20ft("0");
				wharfage.setNo_of_e40ft("0");
				wharfage.setNo_of_l40ft("0");
				
				if(wharfage.getQuantity_in_tons().equals(""))
					wharfage.setQuantity_in_tons("0");
				
			}
			else
			{
				wharfage.setTrade_type(wharfage.getTrade_type_cont());

				wharfage.setFob_cif("0");
				
				if(wharfage.getNo_of_e20ft().length() == 0 || wharfage.getNo_of_e20ft().equals(""))
					wharfage.setNo_of_e20ft("0");
				
				if(wharfage.getNo_of_l20ft().length() == 0 || wharfage.getNo_of_l20ft().equals(""))
					wharfage.setNo_of_l20ft("0");
				
				if(wharfage.getNo_of_e40ft().length() == 0 || wharfage.getNo_of_e40ft().equals(""))
					wharfage.setNo_of_e40ft("0");
				
				if(wharfage.getNo_of_l40ft().length() == 0 || wharfage.getNo_of_l40ft().equals(""))
					wharfage.setNo_of_l40ft("0");
				
				
				int noOfContainer=0;
				try {
					noOfContainer = Integer.parseInt(wharfage.getNo_of_e20ft())+
					Integer.parseInt(wharfage.getNo_of_e40ft())+
					Integer.parseInt(wharfage.getNo_of_l20ft())+
					Integer.parseInt(wharfage.getNo_of_l40ft());
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

				wharfage.setQuantity_in_tons(Integer.toString(noOfContainer));
			}
			if(wharfage.getQuantity().equals(""))
				wharfage.setQuantity("0");
			if(wharfage.getFob_cif().equals(""))
				wharfage.setFob_cif("0");
			
			String sql="SELECT PO_PROCESS_PKG.PO_GET_WHARFAGE_CHARGE(?1,?2,?3,?4,?5,?6,?7,?8,?9,?10,?11,?12,?13,?14) FROM DUAL";
			Query query=em.createNativeQuery(sql);
			query.setParameter(1, wharfage.getCargo_code());
			query.setParameter(2, wharfage.getUom());
			query.setParameter(3, wharfage.getTrade_type());
			query.setParameter(4, wharfage.getZone_id());
			query.setParameter(5, Double.parseDouble(wharfage.getQuantity()));
			query.setParameter(6, Double.parseDouble(wharfage.getFob_cif()));
			query.setParameter(7, currentDate);
			query.setParameter(8, wharfage.getCargo_cont_type());
			query.setParameter(9, Integer.parseInt(wharfage.getNo_of_e20ft()));
			query.setParameter(10, Integer.parseInt(wharfage.getNo_of_l20ft()));
			query.setParameter(11, Integer.parseInt(wharfage.getNo_of_e40ft()));
			query.setParameter(12, Integer.parseInt(wharfage.getNo_of_l40ft()));
			query.setParameter(13, wharfage.getShip_store_flg());
			query.setParameter(14, wharfage.getHazardous());
			@SuppressWarnings("rawtypes")
			ArrayList result=(ArrayList) query.getResultList();
			String output="";
			
			if(!result.isEmpty())
				output=result.get(0).toString();
			
			
			return output;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			return null;
		}
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	private Object generatePCSMessage(PortAssessmentHeaderEBean assess) {
		
		try {
			

			DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
	   		DateFormat ddMMyyyyHHmmss = new SimpleDateFormat("ddMMyyyyHHmmss");
	   		DateFormat ddMMyyyyHHmm = new SimpleDateFormat("ddMMyyyy:HH:mm");
			
			String cnfasc="SELECT c FROM ConfirmationAdvAssChargesHeaderEBean c WHERE c.port_assessment_no=?1";
			Query query = em.createQuery(cnfasc);
			query.setParameter(1,assess.getBill_no());
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			ConfirmationAdvAssChargesHeaderEBean cnfHeader=new ConfirmationAdvAssChargesHeaderEBean();
		
			ArrayList cargoList = new ArrayList();
			if(holder.size() > 0)
			{
				cnfHeader=(ConfirmationAdvAssChargesHeaderEBean) holder.get(0);
				cargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(cnfHeader.getCargoList().toArray(), ConfirmationAdvAssChargesCargoDetailEBean.class.getName());
				
				String documentNo=cnfHeader.getCnfasc_document_number();
			//}
			// Header : Start
			
			ArrayList cargoDetailList=new ArrayList();
			PortAssessmentHeaderPojo headerPojo=new PortAssessmentHeaderPojo();
			
			
			
			
			
			
			headerPojo.setRecordType("F");
			headerPojo.setVCN(cnfHeader.getVcn());
			headerPojo.setPortGeneratedAssessmentNumber(cnfHeader.getPort_assessment_no());
			try {
				headerPojo.setAssessmentDate(ddMMyyyy.format(cnfHeader.getAssessment_date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
//			headerPojo.setAssessmentDate(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getAssessment_date()));
			try {
				headerPojo.setValidDateTime(ddMMyyyyHHmm.format(cnfHeader.getValid_till_dt()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
//			headerPojo.setValidDateTime(ModelUtil.dateTimeHHMMSSYYYYToString(cnfHeader.getValid_till_dt()));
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
				PortAssessmentCargoDetailPojo detailPojo=new PortAssessmentCargoDetailPojo();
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
				try {
					detailPojo.setDemurrageDateCalculate(ddMMyyyy.format(cargoDetail.getDate_demurrage_paid()));
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
//				detailPojo.setDemurrageDateCalculate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getDate_demurrage_paid()));
				detailPojo.setRate(cargoDetail.getRate());
			//	detailPojo.setVCDDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.get));<VCDDate>01011800</VCDDate>
				
				try {
					detailPojo.setLandingDate(ddMMyyyy.format(cargoDetail.getGeneral_landing_date()));
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
//				detailPojo.setLandingDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getGeneral_landing_date()));
				
				try {
					detailPojo.setLastFreeDate(ddMMyyyy.format(cargoDetail.getLast_free_date()));
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
//				detailPojo.setLastFreeDate(ModelUtil.dateTimeHHMMSSYYYYToString(cargoDetail.getLast_free_date()));
				detailPojo.setServiceAmt(cargoDetail.getService_amount());
				detailPojo.setRebateRate(cargoDetail.getRebate_rate());
				detailPojo.setRebateAmount(cargoDetail.getRebate_tot_amount());
				detailPojo.setWharfageEntNum(cargoDetail.getWharfage_entry_no());
				detailPojo.setServiceAmtAftRebate(cargoDetail.getService_amount_after_rebate());
				cargoDetailList.add(detailPojo);
			}
					
			// Cargo Detail : End
			
			//headerPojo.setCargoDetailPojoList(cargoDetailList);
			
			ConfirmAsstOfCharges main=new ConfirmAsstOfCharges();
			
			// Document Header
			CNFASCDocumentHeaderPojo docHead=new CNFASCDocumentHeaderPojo();
			// Document Reference 
			CNFASCDocumentReferencePojo docRef=new CNFASCDocumentReferencePojo();
			docRef.setDocumentType("CNFASC");
			docRef.setDocumentName("Confirmation of Assess Charges");
			docRef.setDocumentNumber("");
			docRef.setCommonRefNumber("");
			docRef.setMessageType("F");
			docRef.setSenderID("TUT1");
			// Document Reference 
			// Document Exchange Details
			CNFASCDocumentExchangeDetailsPojo docEx=new CNFASCDocumentExchangeDetailsPojo();
			
			
			ArrayList recPartyList=new ArrayList();
			ArrayList nocPartyList=new ArrayList();
			
//			recPartyList.add("REC1");
//			recPartyList.add("REC2");
//			
//			nocPartyList.add(new StringBuffer("NOT1"));
//			nocPartyList.add(new StringBuffer("NOT2"));
			
			docEx.setReceivingPartyDetails(recPartyList);
			docEx.setNotifyPartyDetails(nocPartyList);
			
			// Document Exchange Details
			docHead.setDocumentExchangeDetails(docEx);
			docHead.setDocumentReference(docRef);
			// Document Header
			
			//headerPojo.setCargoDetailPojoList(cargoDetailList);
			CNFASCDocumentDetailsPojo docDetail=new CNFASCDocumentDetailsPojo();
			
			docDetail.setConfirmOfChargesHeader(headerPojo);
			docDetail.setServicesDetails(cargoDetailList);
			CNFASCDocumentSummaryPojo docSummary = new CNFASCDocumentSummaryPojo();
			try {
				docSummary.setIssuedDateTime(ddMMyyyyHHmmss.format(new Date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			main.setDocumentHeader(docHead);
			main.setDocumentDetails(docDetail);
			main.setDocumentSummary(docSummary);
			
			
			
			//bject[] ob=new Object[]{headerPojo,cargoDetailList};
			
			
//			headerPojoList.add(headerPojo);
//			headerPojoList.add(cargoDetailList);
			

			
			//XStream xstream = new XStream();
			@SuppressWarnings("static-access")
			XStream xstream = this.getXstreamObject();
			//xstream.alias("ConfirmAsstOfCharges", Object[].class);
			xstream.alias("ConfirmAsstOfCharges", ConfirmAsstOfCharges.class);
			xstream.alias("DocumentHeader", CNFASCDocumentHeaderPojo.class);
			xstream.alias("DocumentReference", CNFASCDocumentReferencePojo.class);
			xstream.alias("ReceivingParty", String.class);
			xstream.alias("NotifyParty", StringBuffer.class);
			xstream.alias("ConfirmOfChargesHeader", PortAssessmentHeaderPojo.class);
			xstream.alias("ServicesDetails", List.class);
			xstream.alias("CargoService", PortAssessmentCargoDetailPojo.class);
			String createdXML = xstream.toXML(main);
			StringBuffer wrapper = new StringBuffer(
					"<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n");
			wrapper.append(createdXML);		
			String strxml = wrapper.toString();
			System.out.println(wrapper);
			
			String fileName = "CNFASC-"+documentNo+".xml";
			String dirName = EjbProperties
					.getProperty(EjbProperties.PROJ_SERVER_PCSMESSAGE_OUTBOX_DIR);
			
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
				
				out.write(strxml);
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
				String eMsg=getErrorOracle(e);
				if(eMsg==null)
					eMsg=e.getMessage();
				return new String[] { "err", eMsg };
			}
		}
		
			
			return null;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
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


	@Override
	public Object lookUpPort(Object ob) {
		Query query = em.createQuery("SELECT p FROM PortEBean p ORDER BY p.port_nm");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpExemption(Object ob) {
		
		Query query = em.createQuery("SELECT e FROM ExemptionEBean e WHERE e.active_flag='Y' ORDER BY e.exemp_desc ");
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}


	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpPayingParty(Object ob) {
		
		String s=" SELECT d," +
				 " ( "+
				 " SELECT SUM(amount) "+
				 " FROM DepositAccountEBean e "+
				 " WHERE e.agent_code=d.agent_code "+
				 " AND e.vessel_no=d.vessel_no "+
				 " ) AS amt " +
				 " FROM DepositAccountEBean d WHERE d.vessel_no=?1 ORDER BY d.trans_date";
		
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		


		
		String n=" SELECT SUM(b.ref_assess_tot_amt) "+
				 " FROM "+
				 " WharfageChargesCargoEBean a, "+
				 " PortAssessmentHeaderEBean b "+
				 " WHERE "+
				 " a.ref_assessment_no=b.ref_assessment_no "+
				 " and a.deposit_flag='Y' "+
				 " and b.vessel_no=?1";
		
		Query queryn = em.createQuery(n);
		queryn.setParameter(1, ob.toString());
		
		ArrayList<Object> nHolder= (ArrayList<Object>) queryn.getResultList();
		String expenceAmount="0";
		if(nHolder.get(0) != null)
		{
			expenceAmount=nHolder.get(0).toString();
		}
		
		
		
		@SuppressWarnings("rawtypes")
		ArrayList newList=new ArrayList();
		for(int i=0;i<holder.size();i++)
		{
			Object[] deposit=(Object[]) holder.get(i);
			DepositAccountEBean d=(DepositAccountEBean) deposit[0];
			d.setDeposit_amount(deposit[1].toString());
			d.setExpence_amount(expenceAmount);
			newList.add(d);
		}
		
		
		return newList;
	}
	
	@Override
	public String lookupPortNm(Object obj){
		Map<?,?> param=(Map<?,?>) obj;
		String sql = 
		"SELECT T.MAN_PORT_CD,T.PORT_NM,C.COUNTRY_NAME,T.PORT_CD,T.COUNTRY_CD " +
		"FROM VS_M_PORT T, VS_M_COUNTRY C " +
		"WHERE ( UPPER(T.MAN_PORT_CD) LIKE UPPER(:sl_txt) OR UPPER(T.PORT_NM) LIKE UPPER(:sl_txt) OR UPPER(C.COUNTRY_NAME) LIKE UPPER(:sl_txt) ) " +
		"AND  T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM";
		return ModelUtil.getLookupDataFromNativeSql(em,sql,param,"Port Code:80,,Port Name:200,,Country Name:200,,PCD:0,,PCSCD:0");

		
		
//		String sql = 	
//		" SELECT T.PORT_NM,T.MAN_PORT_CD,C.COUNTRY_NAME,T.PORT_CD,T.COUNTRY_CD FROM VS_M_PORT T, VS_M_COUNTRY C WHERE T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM ";
//		
//		Query q = em.createNativeQuery(sql);
//		List<Object[]> list = q.getResultList();
//		StringBuffer sb = new StringBuffer(); 
//		for(Object[] oba:list){
//			for(Object ob:oba){
//				sb.append(",,");
//				if(ob!=null)sb.append(ob);
//			}
//		}
//		String ret = "Port:200,,Port Code:100,,Country:200,,Pcd:0,,CONCD:0####"+sb.substring(2);
//		return ret;
	}


	@Override
	public String lookupAutoPort(String[] params) {
		String s=" SELECT p.port_nm,c.country_name,p.port_cd,c.country_cd " +
				 " FROM PortEBean p" +
				 " LEFT JOIN p.countryEBean c " +
				 " where ( UPPER(p.port_nm) like UPPER(:port_nm) " +
				 " OR UPPER(p.man_port_cd) like UPPER(:port_nm)  ) " +
				 " ORDER BY p.port_nm";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}


	@Override
	public String lookupAutoREQCAC(String[] params) {
		String s= " SELECT w.reqcoc_document_number,w.vessel_no,w.vessel_name,TO_CHAR(w.request_date,'dd-MM-yyyy'),v.bl_no,TO_CHAR(v.bl_date,'dd-MM-yyyy'), "+
				 " w.common_ref_number,w.agent_nm,w.igm_no, TO_CHAR(w.igm_date,'dd-MM-yyyy'),w.line_no, "+
				 " w.sub_line_no,w.sb_number,TO_CHAR(w.sb_date,'dd-MM-yyyy'),w.cargo_description,w.cargo_code, "+
				 " w.agency_code,w.appl_type_flag,w.cargo_trade,w.quantity_weight2,w.uom2,w.quantity_weight1, "+
				 " w.fob_cif_val,w.vcn,w.cargo_trade as cargoTrade,w.cargo_type,w.uom2_desc,w.no_of_package, "+
				 " w.rate,w.org_des_port,w.org_des_port_desc,w.org_des_country,w.org_des_country_desc, "+
				 " w.consignee_exporter_code,w.consignee_exporter,w.shut_out_flg,w.shut_out_flg as shutOut, "+
				 " w.old_ia_ea_no,w.ship_store,w.appl_type_flag as applType,v.consignor,v.hazardous_flag, v.igmsbd, v.boeleod, v.invod, v.pld, v.aod "+
				 " FROM WharfageChargesReqcacViewEBean w ,ManEntryReqcacEBean v "+
				 " WHERE UPPER(w.reqcoc_document_number) like UPPER(:reqcoc_document_number) " +
				 " AND NVL(DECODE(SUBSTR(w.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zoneId " +
				 " AND w.reqcoc_document_number NOT IN (SELECT NVL(p.reqcoc_document_number,'0') FROM WharfageChargesCargoEBean p)" +
				 "  and w.reqcoc_document_number=v.reqcoc_document_number ORDER BY w.request_date DESC"; 
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	

	
	@Override
	public Object lookupDocReq(String reqcoc_document_number) {
	    try {
	        userTransaction.begin();
	        
	        ManEntryReqcacEBean reqcacEBean = new ManEntryReqcacEBean();
	        WharfageChargesCargoEBean wharfageChargesCargoEBean = new WharfageChargesCargoEBean();
	        reqcacEBean = em.find(ManEntryReqcacEBean.class, (String) reqcoc_document_number);
	        
	        // Set filenames
	        wharfageChargesCargoEBean.setIgmsbd(reqcacEBean.getIgmsbd());
	        wharfageChargesCargoEBean.setBoeleod(reqcacEBean.getBoeleod());
	        wharfageChargesCargoEBean.setInvod(reqcacEBean.getInvod());
	        wharfageChargesCargoEBean.setPld(reqcacEBean.getPld());
	        wharfageChargesCargoEBean.setAod(reqcacEBean.getAod());
	        
	        // Load document files - FIXED: Set on wharfageChargesCargoEBean, not reqcacEBean
	        String key = reqcoc_document_number;
	        if(key != null) {
	        	key = key.replace("-", "").replace("/", "");
	        } else {
	        	key = "";
	        }
	        // Igmsbd
	        String igmsbd = wharfageChargesCargoEBean.getIgmsbd();
	        if (igmsbd != null) {
	            try {
	                wharfageChargesCargoEBean.setIgmsbdDoc(ModelUtil.getUploadFile(igmsbd, key, "proj.server.fileupload.dir", "#"));
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	        
	        // Boeleod
	        String boeleod = wharfageChargesCargoEBean.getBoeleod();
	        if (boeleod != null) {
	            try {
	                wharfageChargesCargoEBean.setBoeleodDoc(ModelUtil.getUploadFile(boeleod, key, "proj.server.fileupload.dir", "#"));
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	        
	        // Invod
	        String invod = wharfageChargesCargoEBean.getInvod();
	        if (invod != null) {
	            try {
	                wharfageChargesCargoEBean.setInvodDoc(ModelUtil.getUploadFile(invod, key, "proj.server.fileupload.dir", "#"));
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	        
	        // Pld
	        String pld = wharfageChargesCargoEBean.getPld();
	        if (pld != null) {
	            try {
	                wharfageChargesCargoEBean.setPldDoc(ModelUtil.getUploadFile(pld, key, "proj.server.fileupload.dir", "#"));
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	        
	        // Aod - FIXED: Was using pld variable instead of aod
	        String aod = wharfageChargesCargoEBean.getAod();
	        if (aod != null) {
	            try {
	                wharfageChargesCargoEBean.setAodDoc(ModelUtil.getUploadFile(aod, key, "proj.server.fileupload.dir", "#"));
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	        
	        userTransaction.commit();
	        return wharfageChargesCargoEBean;
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        try {
	            userTransaction.rollback();
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    }
	    return null;
	}


	@Override
	public String lookupAutoConsignee(String[] params) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Object calculatePenaltyAmount(Object obj) {
		// TODO Auto-generated method stub
		WharfageChargesCargoEBean wharfage=(WharfageChargesCargoEBean) obj;
		String totalAmount=wharfage.getAssessed_amount();
		Date serviceDate=wharfage.getService_date();
		Date cfsDate=new Date();
		
		String sql="SELECT RO_ASSESS_PENALTY_CHG_FN(?1,?2,?3) FROM DUAL";
		Query query=em.createNativeQuery(sql);
		query.setParameter(1, totalAmount);
		query.setParameter(2, serviceDate);
		query.setParameter(3, cfsDate);
		
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String output="";
		
		if(!result.isEmpty())
			output=result.get(0).toString();
		
		return output;
	}


	@Override
	public String lookUpRequestNo(Map<?,?> param){
		String s= " SELECT w.reqcoc_document_number,w.vessel_no,w.vessel_name,TO_CHAR(w.request_date,'dd-MM-yyyy'),v.bl_no,TO_CHAR(v.bl_date,'dd-MM-yyyy'),  "+
				 " w.common_ref_number,w.agent_nm,w.igm_no, TO_CHAR(w.igm_date,'dd-MM-yyyy'),w.line_no, "+
				 " w.sub_line_no,w.sb_number,TO_CHAR(w.sb_date,'dd-MM-yyyy'),w.cargo_description,w.cargo_code, "+
				 " w.agency_code,w.appl_type_flag,w.cargo_trade,w.quantity_weight2,w.uom2,w.quantity_weight1, "+
				 " w.fob_cif_val,w.vcn,w.cargo_trade as cargoTrade,w.cargo_type,w.uom2_desc,w.no_of_package, "+
				 " w.rate,w.org_des_port,w.org_des_port_desc,w.org_des_country,w.org_des_country_desc, "+
				 " w.consignee_exporter_code,w.consignee_exporter,w.shut_out_flg,w.shut_out_flg as shutOut, "+
				 " w.old_ia_ea_no,w.ship_store,w.appl_type_flag as applType,v.consignor,v.hazardous_flag, v.igmsbd, v.boeleod, v.invod, v.pld, v.aod "+
				 " FROM PO_TH_REQCAC_DATA_VW w ,PO_T_REQCOC_CR v "+
				 " WHERE UPPER(w.reqcoc_document_number) like UPPER(:sl_txt) " +
				 " AND NVL(DECODE(SUBSTR(w.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zoneId " +
				 " AND w.reqcoc_document_number NOT IN (SELECT NVL(p.reqcoc_document_number,'0') FROM PO_T_WHARFAGE_CHARGE_CR p)" +
				 " and w.reqcoc_document_number=v.reqcoc_document_number ORDER BY w.request_date DESC"; 
		System.out.println("lookUpRequestNo Query->"+s);
		return ModelUtil.getLookupDataFromNativeSql(em,s,param,"Request No:100,,Vessel No:100,,Vessel Name:200,,Request Date:100,,Common Reference No:80,,Cargo Handling Agent:150,,a:0,,b:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0,,PCD:0");
	}
}
