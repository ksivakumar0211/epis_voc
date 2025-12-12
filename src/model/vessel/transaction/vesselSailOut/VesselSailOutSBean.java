package model.vessel.transaction.vesselSailOut;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DateFormat;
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
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.transaction.containerGateIn.VesselInfoEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.vessel.transaction.vesselSailOut.VesselMovement.DocumentDetails.VesselMovementDetails;
import model.vessel.transaction.vesselSailOut.VesselMovement.DocumentHeader;
import model.vessel.transaction.vesselSailOut.VesselMovement.DocumentHeader.DocumentExchangeDetails;
import model.vessel.transaction.vesselSailOut.VesselMovement.DocumentHeader.DocumentReference;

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
 * Session Bean implementation class VesselSailOutSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class VesselSailOutSBean implements  VesselSailOutSBeanLocal,VesselSailOutSBeanRemote{

	@PersistenceContext	EntityManager em;
	@Resource private UserTransaction userTransaction;	//09.07.2013
	
    /**
     * Default constructor. 
     */
    public VesselSailOutSBean() {
        // TODO Auto-generated constructor stub
    }
	
    /*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	@Override
	public Object showForVesselSailOut(Object obj) {
		// TODO Auto-generated method stub

   		Object[] ob1 = (Object[]) obj;
   		String user = (String) ob1[0];
   		Date userLastLogindate = (Date) ob1[1]; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
   		String zoneId=ob1[2].toString();
   		Query query = em
   				.createQuery(" SELECT v FROM VesselSailOutEBean v "
   						+ " WHERE v.created_by=?1 and v.created_on >=?2 "
   						+" AND NVL(v.zone_id,'ZONE/1') = '"+zoneId+"' " //Priyanka added as per instruction of suvashish da @ 03.04.2013//
   						+ " ORDER BY v.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
	}

	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/

	@Override
	public Object edit(Object obj) {
		VesselSailOutEBean vesselSailOutEBean = (VesselSailOutEBean) obj;
				
   		
   		try {
   			userTransaction.begin();
   			vesselSailOutEBean.setDel_flag("N");
   			String vessel_no = vesselSailOutEBean.getVessel_no();
   			VesselNoEBean vBean = (VesselNoEBean)getVesselNoEBean(vessel_no);
   			vBean.setFlg_sail_out("Y");
   			em.merge(vBean);
   			em.merge(vesselSailOutEBean);
   			em.flush();
   			userTransaction.commit();
   			
   			this.generateXml(vesselSailOutEBean);
   			
   			return new String[] { "success",vesselSailOutEBean.getVessel_no()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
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
			
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
				if (eMsg != null && eMsg.contains("ORA-00001"))
				{
					 eMsg="Duplicate Record Found In The System";	
				}
				else
				{
					int se = eMsg.indexOf(":");
		            int ee = eMsg.indexOf("\n");
		            eMsg = eMsg.substring(se,ee);
				}
				
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
   		}//end of try-catch block.
   		
	}
	
   	@SuppressWarnings({ "unchecked", "rawtypes", "unused" })
	private void generateXml(VesselSailOutEBean vesselSailOutEBean)
   	{

   		/*String pcs_party_cd = null;
   		Query queryAg = em.createQuery("SELECT a.pcs_party_cd from AgentRegistrationEBean a where a.party_cd=?1");
   		queryAg.setParameter(1, vesselSailOutEBean.getAgent_code());
   		List listAg =  queryAg.getResultList();
   		if(listAg.size()>0){
   			pcs_party_cd = (String)listAg.get(0);
   		}   		
   		queryAg.getResultList().get(0);
   		*/  		
   		
   		DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
   		DateFormat ddMMyyyyHHmmss = new SimpleDateFormat("ddMMyyyyHHmmss");
   		
   		
   		String s="SELECT distinct cv FROM VesselInfoEBean cv WHERE cv.vessel_no=?1";  		
   		Query query = em.createQuery(s);
   		query.setParameter(1, vesselSailOutEBean.getVessel_no());
   		//query.setParameter(2, vesselSailOutEBean.getCalinf_amendment_number());
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		/*String s2="SELECT distinct c.cargo_tonnage FROM CALINVEBean c WHERE c.calinv_vcn= ?1";  		
   		Query query2 = em.createQuery(s2);
   		query2.setParameter(1, vesselSailOutEBean.getCalinv_vcn());
   		//query.setParameter(2, vesselSailOutEBean.getCalinf_amendment_number());   		  		
		ArrayList<Object> resultList2 = (ArrayList<Object>) query2.getResultList();*/
		
		String cargo_tonnage = null;
   		Query queryAg = em.createQuery("SELECT a.cargo_tonnage from CALINVEBean a where a.calinv_vcn= ?1");
   		queryAg.setParameter(1, vesselSailOutEBean.getCalinv_vcn());
   		List listAg =  queryAg.getResultList();
   		if(listAg.size()>0){
   			cargo_tonnage = (String)listAg.get(0);
   		}
   		queryAg.getResultList().get(0);
   		
   		
   		String commence = null;
   		Query queryCm = em.createNativeQuery("select least(import_cargo_commence_date,export_cargo_commence_date) commencementofcargooper "+
   									   //"greatest(imp_comp_date,exp_comp_date) completionofcargooper " +VesselCargoCompletionEBean
   									   " from PO_T_VESSEL_COMPLITION_CR a where a.vessel_no= ?1 ");
   		queryCm.setParameter(1, vesselSailOutEBean.getVessel_no());
   		//List listCm =  queryCm.getResultList();
   		@SuppressWarnings("unchecked")
		ArrayList<Object> listCm= (ArrayList<Object>) queryCm.getResultList();
   		if(listCm.size()>0) {  
   			if (listCm.get(0) != null){ // NULL CHECK ADDED BY RATUL
   				commence = listCm.get(0).toString(); 
   			}
   		}else commence=" ";							//////
   		//queryCm.getResultList().get(0);
   		
   		String complt = null;
   		Query queryCmpl = em.createNativeQuery("select  "+
   									   "greatest(imp_comp_date,exp_comp_date) completionofcargooper " +
   									   " from PO_T_VESSEL_COMPLITION_CR a where a.vessel_no= ?1 ");
   		queryCmpl.setParameter(1, vesselSailOutEBean.getVessel_no());
   		//List listCmpl =  queryCmpl.getResultList();
   		ArrayList<Object> listCmpl= (ArrayList<Object>) queryCmpl.getResultList();
   		if(listCmpl.size()>0 ){
   			if ( listCmpl.get(0) != null) {// NULL CHECK ADDED BY RATUL
   				complt = listCmpl.get(0).toString();
   			}
   		}else complt=" ";							//////
   		//queryCmpl.getResultList().get(0);
   		
   		String rotNum = null;
   		Query queryRotNum = em.createQuery("select v.rotation_number " +
   									   " from VesselAssesmentOfChargeHdrEBean v where v.vcn= ?1 ");
   		queryRotNum.setParameter(1, vesselSailOutEBean.getCalinv_vcn());
   		List listRotNum =  queryRotNum.getResultList();
   		if(listRotNum.size()>0){
   			if ( listRotNum.get(0) != null) {// NULL CHECK ADDED BY RATUL
   				rotNum = (String)listRotNum.get(0);
   			}
   		}
   		queryRotNum.getResultList().get(0);			//////
   		
   		String rotDt = null;
   		Query queryRotDt = em.createQuery("select v.rotation_date " +
   									   " from VesselAssesmentOfChargeHdrEBean v where v.vcn= ?1 ");
   		queryRotDt.setParameter(1, vesselSailOutEBean.getCalinv_vcn());
   		List listRotDt =  queryRotDt.getResultList();
   		if(listRotDt.size()>0){
   			if ( listRotDt.get(0) != null) {// NULL CHECK ADDED BY RATUL
   				rotDt = (String)listRotDt.get(0);
   			}
   		}else rotDt= " ";
   		queryRotDt.getResultList().get(0);			/////
   		
   		
   		String certfNo = null;
   		Query queryCertf = em.createQuery("select v.clr_certf_no " +
   									   " from VesselClearanceCertificateEBean v where v.calinv_vcn= ?1 ");
   		queryCertf.setParameter(1, vesselSailOutEBean.getCalinv_vcn());
   		List listCertf =  queryCertf.getResultList();
   		if(listCertf.size()>0){
   			if ( listCertf.get(0) != null) {// NULL CHECK ADDED BY RATUL
   				certfNo = (String)listCertf.get(0);
   			}
   		}
   		queryCertf.getResultList().get(0);//ActualBerthingDtlEBean
   		
   		String crtf_dt = null;
   		Query queryCrtfDt = em.createQuery("SELECT a.clr_certf_dt from VesselClearanceCertificateEBean a where a.vessel_no=?1");
   		queryCrtfDt.setParameter(1, vesselSailOutEBean.getVessel_no());
   		List listCrtfDt =  queryCrtfDt.getResultList();
   		if(listCrtfDt.size()>0){
   			if ( listCrtfDt.get(0) != null) {// NULL CHECK ADDED BY RATUL
   				crtf_dt = listCrtfDt.get(0).toString();
   			}
   		}else crtf_dt = " ";
   		queryCrtfDt.getResultList().get(0);
   		
   		
   		/*String actBerth = null;
   		Query queryBerth = em.createQuery("select a.actual_time_out " +
   									   " from VesselSailOutEBean a where a.vessel_no= ?1 ");
   		queryBerth.setParameter(1, vesselSailOutEBean.getVessel_no());
   		List listBerth =  queryBerth.getResultList();
   		if(listBerth.size()>0){
   			actBerth = (String)listBerth.get(0);	//////
   		}
   		queryBerth.getResultList().get(0);*/
   		
   		String pcs_party_cd = null;
   		Query queryRcv = em.createQuery("SELECT a.pcs_party_cd from AgentRegistrationEBean a where a.party_cd=?1");
   		queryRcv.setParameter(1, vesselSailOutEBean.getParty_cd());
   		List listRcv =  queryRcv.getResultList();
   		if(listRcv.size()>0){
   			if ( listRcv.get(0) != null) {// NULL CHECK ADDED BY RATUL
   				pcs_party_cd = (String)listRcv.get(0);
   			}
   			else pcs_party_cd = " ";//Added by Soumita on 15-05-2015
   		}	
   		queryRcv.getResultList().get(0);
   		
   		
		
		//if(resultList.size() > 0 )
   		if(vesselSailOutEBean!=null)
		{
   			VesselInfoEBean c=(VesselInfoEBean) resultList.get(0);
   			
			VesselMovement vesmov=new VesselMovement();
			
			VesselMovement.DocumentHeader docHdr = new VesselMovement.DocumentHeader();
			VesselMovement.DocumentDetails docDtl = new VesselMovement.DocumentDetails();
			VesselMovement.DocumentSummary docSum = new VesselMovement.DocumentSummary();
			
			VesselMovement.DocumentDetails.VesselMovementDetails vesMovDtl = new VesselMovement.DocumentDetails.VesselMovementDetails();
			
			vesMovDtl.setRecordType("A");
			vesMovDtl.setBerthNumber("VII");
			vesMovDtl.setVCN(vesselSailOutEBean.getCalinv_vcn());
			vesMovDtl.setIMONumber(c.getImo_number());
			if(c.getCall_sign()==null||c.getCall_sign()==""||c.getCall_sign()==" ")
				vesMovDtl.setCallSign("");
			else
				vesMovDtl.setCallSign(c.getCall_sign());
			vesMovDtl.setVoyageNumber(c.getVoyage_number());
			
			vesMovDtl.setTOOrDOckCode("INTUT1");
			vesMovDtl.setVesselName(vesselSailOutEBean.getVessel_name());
			
			vesMovDtl.setCountryOfVessel(c.getCountry_name());
			vesMovDtl.setSACode(vesselSailOutEBean.getParty_cd());
			vesMovDtl.setSLCode(vesselSailOutEBean.getParty_cd());
			vesMovDtl.setRotationNumber(rotNum);
			
			//c.getExpected_arrival_date() changed on 03.07.2013,instructed  by Subhabrata da.
			try {
				if(rotDt==null||rotDt.equals(" "))
					vesMovDtl.setRotationDate("");
				else
					vesMovDtl.setRotationDate(ddMMyyyy.format(rotDt));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				vesMovDtl.setRotationDate("");
				e1.printStackTrace();
			}
			//c.getExpected_departure_date() changed on 03.07.2013,instructed  by Subhabrata da.
			/*try {
				calinv.setEDTD(ddMMyyyy.format(vesselSailOutEBean.getExpected_departure_date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}*/
			//calinv.setServiceName(c.getService_name());  /// blocked on 03.07.2013,as instrcuted by Subhabrata da.
			
			//calinv.setAllotmentDate("23112012");// doubt
			/*try {
				calinv.setAllotmentDate(ddMMyyyy.format(new Date()));// modified on 01.07.2013,instructed by Subhabrata da.
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}*/
			vesMovDtl.setPortClearanceNumber(certfNo);
			try {
				if(crtf_dt==null||crtf_dt==" "||crtf_dt=="")
					vesMovDtl.setPortClearanceDate("");
				else
					vesMovDtl.setPortClearanceDate(ddMMyyyyHHmmss.format(ModelUtil.stringToDateTimeHHMMSSYYYY(crtf_dt)));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				vesMovDtl.setPortClearanceDate("");
				e1.printStackTrace();				// error 2013-04-07 19:37:00.0
			}
			vesMovDtl.setTotalWeightOfConsignment(cargo_tonnage);
			vesMovDtl.setPortOfLoading(c.getLast_port());
			vesMovDtl.setNextPortOfCall(c.getNext_port_call());
			try {
				if(c.getAnchorage_dt()==null||c.getAnchorage_dt()==""||c.getAnchorage_dt()==" ")
					vesMovDtl.setAnchoringDateTime("");
				else
					vesMovDtl.setAnchoringDateTime(ddMMyyyyHHmmss.format(ModelUtil.stringToDateTimeHHMMSSYYYY(c.getAnchorage_dt())));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				vesMovDtl.setAnchoringDateTime("");
				e1.printStackTrace();				// error 2013-03-06 03:48:00.0
			}
			try {
				if(c.getSailed_dt()==null||c.getSailed_dt()==""||c.getSailed_dt()==" ")
					vesMovDtl.setSailingDateTimeOfPort("");
				else
					vesMovDtl.setSailingDateTimeOfPort(ddMMyyyyHHmmss.format(ModelUtil.stringToDateTimeHHMMSSYYYY(c.getSailed_dt())));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				vesMovDtl.setSailingDateTimeOfPort("");
				e1.printStackTrace();				// error 2013-07-12 19:21:00.0 vessel_no=13-14/0003
			}
			try {
				if(c.getExpected_arrival_date()==null||c.getExpected_arrival_date()==""||c.getExpected_arrival_date()==" ")
					vesMovDtl.setArrivalDateTimeAtBerth("");
				else
					vesMovDtl.setArrivalDateTimeAtBerth(ddMMyyyyHHmmss.format(ModelUtil.stringToDateTimeHHMMSSYYYY(c.getExpected_arrival_date())));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				vesMovDtl.setArrivalDateTimeAtBerth("");
				e1.printStackTrace();				// error 2013-04-06 17:58:00.0
			}
			try {
				if(commence==null||commence.equals(" ")||commence.equals(""))
					vesMovDtl.setCommencementOfCargoOper("");
				else
					vesMovDtl.setCommencementOfCargoOper(ddMMyyyyHHmmss.format(commence));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				vesMovDtl.setCommencementOfCargoOper("");
				e1.printStackTrace();
			}
			try {
				if(complt==null||complt.equals(" ")||complt.equals(""))
					vesMovDtl.setCompletionOfCargoOper("");
				else
					vesMovDtl.setCompletionOfCargoOper(ddMMyyyyHHmmss.format(complt));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				vesMovDtl.setCompletionOfCargoOper("");
				e1.printStackTrace();
			}
			try {
				if(c.getBerthing_date()==null||c.getBerthing_date()=="")
					vesMovDtl.setBerthDateTime("");
				else
					vesMovDtl.setBerthDateTime(ddMMyyyyHHmmss.format(ModelUtil.stringToDateTimeHHMMSSYYYY(c.getBerthing_date())));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				vesMovDtl.setBerthDateTime("");
				e1.printStackTrace();						//err 2013-03-10 16:40:00.0
			}
			try {
				if(vesselSailOutEBean.getSailed_date()==null||vesselSailOutEBean.getSailed_date().equals("")||vesselSailOutEBean.getSailed_date().equals(" "))
					vesMovDtl.setDateTimeunberthing("");
				else
					vesMovDtl.setDateTimeunberthing(ddMMyyyyHHmmss.format(vesselSailOutEBean.getSailed_date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				vesMovDtl.setDateTimeunberthing("");
				e1.printStackTrace();
			}
			
			
			VesselMovement.DocumentHeader.DocumentReference docRef = new VesselMovement.DocumentHeader.DocumentReference();
			
			docRef.setDocumentType("VESDEP");
			docRef.setDocumentName("Vessel Movement/Vessel Departure ");
			docRef.setDocumentNumber("2013052108281418");			
			docRef.setCommonRefNumber("2013052108281418");
			docRef.setMessageType("9");
			docRef.setSenderID("tutpt001");
			
			VesselMovement.DocumentHeader.DocumentExchangeDetails docEx = new VesselMovement.DocumentHeader.DocumentExchangeDetails();
			
			ArrayList recPartyList=new ArrayList();
			//if(!pcs_party_cd.equals(null))
				recPartyList.add(pcs_party_cd.toLowerCase());
			/*else
				recPartyList.add("PCS Party code not present");*/
			docEx.setReceivingPartyDetails(recPartyList);

			ArrayList nocPartyList=new ArrayList();
			nocPartyList.add(new StringBuffer("pcst006"));
			docEx.setNotifyPartyDetails(nocPartyList);
			
			try {
				docSum.setIssuedDateTime(ddMMyyyyHHmmss.format(new Date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			docDtl.setVesselMovementDetails(vesMovDtl);
			docHdr.setDocumentReference(docRef);
			docHdr.setDocumentExchangeDetails(docEx);
			
			vesmov.setDocumentDetails(docDtl);
			vesmov.setDocumentHeader(docHdr);
			vesmov.setDocumentSummary(docSum);
			//
			/*VesselCallNumber main=new VesselCallNumber();
			// Document Header
			CALINVHeaderPojo docHead=new CALINVHeaderPojo();
			// Document Reference 
			CALINVDocumentReferencePojo docRef=new CALINVDocumentReferencePojo();
			docRef.setDocumentType("CALINV");
			docRef.setDocumentName("Allotment of VCN");			// ALLOTMENTOFVCN modified on 01.07.2013,instructed by Subhabrata da.
			docRef.setDocumentNumber(vesselSailOutEBean.getCommon_ref_number());	// modified on 01.07.2013,instructed by Subhabrata da.
			docRef.setCommonRefNumber(vesselSailOutEBean.getCommon_ref_number()); 
			docRef.setMessageType("9");						// F modified on 01.07.2013,instructed by Subhabrata da.
			docRef.setSenderID("tutpt001");						// TUT1 modified on 01.07.2013,instructed by Subhabrata da.
			// Document Reference 
			// Document Exchange Details
			CALINVDocumentExchangeDetailsPojo docEx=new CALINVDocumentExchangeDetailsPojo();
			
			
			ArrayList recPartyList=new ArrayList();
			recPartyList.add(pcs_party_cd.toLowerCase());		//lowercase on 03.07.2013,instrcuted by Subhabrata da.
			
			
			ArrayList nocPartyList=new ArrayList();
			nocPartyList.add(new StringBuffer("pcst006"));
			
			
			docEx.setReceivingPartyDetails(recPartyList);
			docEx.setNotifyPartyDetails(nocPartyList);
			
			
//			docEx.setReceivingPartyDetails(recParty);
//			docEx.setNotifyParty(nocParty);
			// Document Exchange Details
			docHead.setDocumentExchangeDetails(docEx);
			docHead.setDocumentReference(docRef);
			// Document Header
			
			//headerPojo.setCargoDetailPojoList(cargoDetailList);
			CALINVDocumentDetailsPojo docDetail=new CALINVDocumentDetailsPojo();
			
			docDetail.setVoyageDetails(calinv);
			
			CALINVCDocumentSummaryPojo docSummary = new CALINVCDocumentSummaryPojo();
			try {
				docSummary.setIssuedDateTime(ddMMyyyyHHmmss.format(new Date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			//docSummary.setIssuedDateTime("11222012");
*/			
			///main.setDocumentHeader(docHead);
			///main.setDocumentDetails(docDetail);
			///main.setDocumentSummary(docSummary);
			
			//
			@SuppressWarnings("static-access")
			XStream xstream = this.getXstreamObject();

			xstream.alias("VesselMovement", VesselMovement.class);
			xstream.alias("DocumentHeader", DocumentHeader.class);
			xstream.alias("DocumentReference", DocumentReference.class);
			xstream.alias("ReceivingParty", String.class);
			xstream.alias("NotifyParty", StringBuffer.class);
//			xstream.addImplicitCollection(CALINVDocumentExchangeDetailsPojo.class, "ReceivingPartyDetails");
//			xstream.alias("ReceivingPartyDetails", CALINVRecPartyDetailsPojo.class);
//			xstream.addImplicitCollection(CALINVDocumentExchangeDetailsPojo.class, "NotifyPartyDetails");
		
			xstream.alias("NotifyPartyDetails", DocumentExchangeDetails.class);

			xstream.alias("VesselMovementDetails", VesselMovementDetails.class);
			
			String createdXML = xstream.toXML(vesmov);
			StringBuffer wrapper = new StringBuffer(
					"<?xml version-\"1.0\" encoding-\"UTF-8\" standalone-\"yes\"?>\n");
			wrapper.append(createdXML);		
			String strxml = wrapper.toString();
			System.out.println(wrapper);
			
			String timeStamp=ddMMyyyyHHmmss.format(new Date());
			String timeStamp_s = timeStamp.substring(7,14);
			//String fileName = "CALINV"+c.getCalinv_vcn()+timeStamp+".xml";
			
			//StringBuffer serial = new StringBuffer(vesselSailOutEBean.getVessel_no().substring(6, 9));
			//serial.insert(0, "0");
			
			String fileName = "VESDEP_"+timeStamp_s+".xml";
			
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
			
			try {
			if (actualFile.createNewFile())
				System.out.println("File is created");
			
				BufferedWriter out = new BufferedWriter(new FileWriter(
						actualFile));
				
				out.write(strxml);
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
				
			}			
			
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
   	* Method Name:			show
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
//		Query query = em
//   				.createQuery(" SELECT v FROM VesselSailOutEBean v "
//   			//			+ " WHERE p.del_flag =?1 " 
////   						+ " c.created_by=?2 "
//   						+ " ORDER BY v.vessel_no ");
//   		
////   		query.setParameter(1, "N");
////   		query.setParameter(2, obj);
//   		
//   		@SuppressWarnings("unchecked")
//   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//   		return resultList;
		return null;
	}

	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on filtered query
   	*
   	********************************************************************/	
	@Override
	public Object filteredShow(Object ob) 
	{
		String[] obj = (String[])ob;
		
		String vessel_no = "%" + (String)obj[0].toUpperCase() + "%";
		String vessel_name = "%" + (String)obj[1].toUpperCase() + "%";
		String sailed_date_s = "%" + (String)obj[2].toUpperCase() + "%";
	//	String createdBy=(String)obj[3];
		String zoneId=obj[4].toString();	//Priyanka added as per instruction of suvashish da @ 03.04.2013
		String q="SELECT distinct c.vessel_no,vw.vessel_name,c.sailed_date " +
				"FROM VesselSailOutEBean c,VesselInfoViewEBean vw " +
				"WHERE c.vessel_no=vw.vessel_no " +
				"AND NVL(UPPER(c.vessel_no),' ') LIKE ?1 " +
				"AND NVL(UPPER(vw.vessel_name),' ') LIKE ?2 " +
				"AND NVL(UPPER(TO_CHAR(c.sailed_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?3 " +
				" AND NVL(c.zone_id,'ZONE/1') = '"+zoneId+"' "+ //Priyanka added as per instruction of suvashish da @ 03.04.2013
		//		"AND c.created_by=?4 "+
				"ORDER BY c.vessel_no DESC ";
		
		Query query = em.createQuery(q);
		
		query.setParameter(1, vessel_no);
		query.setParameter(2, vessel_name);
		query.setParameter(3, sailed_date_s);
	//	query.setParameter(4, createdBy);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<VesselSailOutEBean> newList = new ArrayList<VesselSailOutEBean>();
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
			Object[] result=(Object[])resultList.get(i);
			VesselSailOutEBean bean =new VesselSailOutEBean();
			if(result[0]==null)
				bean.setVessel_no("");
			else
			   bean.setVessel_no(result[0].toString());
			
			if(result[1]==null)
				bean.setVessel_name("");
			else
			bean.setVessel_name(result[1].toString());
			
			if(result[2]==null)
				bean.setSailed_date_s("");
			else
			bean.setSailed_date_s(ModelUtil.dateTimeYYYYToString((Date)result[2]));
			
			newList.add(bean);
		}

		return newList;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		VesselSailOutEBean vesselSailOutEBean = new VesselSailOutEBean();
		vesselSailOutEBean = em.find(VesselSailOutEBean.class,(String) obj);
   		
   		return vesselSailOutEBean;
		
	}
	
	/*********************************************************************
   	*
   	* Method Name:			getVesselNoEBean
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a VesselNoEBean record by vessel no
   	*
   	********************************************************************/	
	

	private Object getVesselNoEBean(Object obj) {
		// TODO Auto-generated method stub
		
		VesselNoEBean vesselNoEBean = new VesselNoEBean();
		vesselNoEBean = em.find(VesselNoEBean.class,(String) obj);
   					
   		return vesselNoEBean;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/

	@Override
	public Object lookUpVesselNumber(Object ob) {

		/* Achintya Start - 23072013 
		 * Type of Change: Query Replaced by New one
		 * Reason for change: As instructed by Suvasis Da (mail dated: 22082013)
		 * Issue ID : VS01AUG13_0013 */
		
//		Object[] param=(Object[]) ob; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
//		
//		// Priyanka added as per instruction of suvashis da @ 18.04.2013: starts //
//		
//		String s= "";
//// Commented as per instruction of suvashis da @ 20.05.2013 : starts //		
////		if(param[1].equals("ZONE/2"))
////		{
////			s=" SELECT distinct v.vessel_no,v.vessel_name,v.calinv_vcn,v.mt_mv,a.agent_nm,'','',v.grt_mt,v.nrt_mt,'',v.capt,'',v.party_cd "+
////              " FROM VesselInfoViewEBean v, AgentRegistrationEBean a " +
////              " WHERE v.party_cd=a.party_cd " +
////              " AND v.vessel_no NOT IN (SELECT v.vessel_no FROM VesselSailOutEBean v)" +
////              " AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"' "+ 
////              " ORDER BY v.vessel_no desc " ;
////		}
////		else
//		// Priyanka added as per instruction of suvashis da @ 18.04.2013: Ends //
////		{
//// Commented as per instruction of suvashis da @ 20.05.2013 : starts //		
////			s=" SELECT distinct c.vessel_no,v.vessel_name,v.calinv_vcn,v.mt_mv,a.agent_nm,c.bound_to,c.port_clr_to,c.grt,c.nrt,c.no_of_crew,c.captain_name,c.clearance_dt,c.party_cd "+
////              " FROM VesselClearanceCertificateEBean c, VesselInfoViewEBean v, AgentRegistrationEBean a WHERE v.vessel_no=c.vessel_no " +
////              " AND v.calinv_vcn=c.calinv_vcn AND c.party_cd=a.party_cd " +
////              " AND v.vessel_no NOT IN (SELECT v.vessel_no FROM VesselSailOutEBean v)" +
////              " AND NVL(c.zone_id,'ZONE/1') = '"+param[1]+"' "+ //Priyanka added as per instruction of suvashish da @ 03.04.2013//
////              " ORDER BY c.vessel_no desc " ; //added by priyanka as per instruction of suvashish da
////		} // Commented as per instruction of suvashis da @ 20.05.2013 : ends //	
////		Query query = em.createQuery(s);		
//// added as per instruction of suvashis da @ 24.06.2013 : starts //				
//		s=" SELECT distinct  c.vessel_no,v.vessel_name,v.calinv_vcn, "+
//				" v.mt_mv,v.AGENT_NAME,c.bound_to,c.port_clr_to,c.grt,c.nrt,c.no_of_crew, "+
//				" c.captain_name,c.clearance_dt,c.party_cd "+ 
//				" FROM VS_T_CLEARANCE_CERTF c, VS_VSINFO_VW v"+//, PO_MH_AGENT a "+ 
//				" WHERE v.vessel_no=c.vessel_no "+ 
//				" AND v.calinv_vcn=c.calinv_vcn "+ 
//				//" AND c.party_cd=a.party_cd "+ 
//				" AND v.vessel_no NOT IN (SELECT v.vessel_no FROM VS_T_SAIL_OUT v) "+
//				" AND NVL(c.zone_id,'ZONE/1') = '"+param[1]+"' "+ 
//				" union "+  
//				" Select v.vessel_no,v.vessel_name,v.calinv_vcn,v.mt_mv,v.AGENT_NAME,'' bound_to, "+ 
//				" '' port_clr_to,v.grt_mt,v.nrt_mt,0 no_of_crew,'' captain_name, sysdate clearance_dt, v.party_cd "+ 
//				" from VS_VSINFO_VW v "+  
//				" where v.vessel_no NOT IN (SELECT v.vessel_no FROM VS_T_SAIL_OUT v) "+ 
//				" and v.VESSEL_TYPE in ('VT/2') "+ 
//				" AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"' "+ 
//				" ORDER BY vessel_no desc  " ;
//// added as per instruction of suvashis da @ 24.06.2013 : ends //			
//		Query query = em.createNativeQuery(s);
		
		//New Query
		String s = " SELECT distinct  v.vessel_no,v.vessel_name,v.calinv_vcn, "
			+ " v.mt_mv,v.AGENT_NAME, "
			+ " (select c.bound_to from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) bound_to, "
			+ " (select c.port_clr_to from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) port_clr_to, "
			+ " v.grt_mt,v.nrt_mt, "
			+ " (select c.no_of_crew from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) no_of_crew, "
			+ " (select c.captain_name from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) captain_name, " 
			+ " (select c.clearance_dt from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) clearance_dt, "
			+ " v.PARTY_CD "
			+ " FROM VS_VSINFO_VW v "
			+ " where v.SAILED_DT is null "
			+ " and v.VESSEL_TYPE not in ('VT/2','VT/65','VT/66','VT/67','VT/68') "
			+ " and v.ANC_DIRECT_BERTH_DT is not null "
			+ " AND NVL(v.zone_id,'ZONE/1') = :p_zone_id " 
			+ " and v.vessel_no in (SELECT   vessel_no "
			+ " FROM   vs_td_berth_actual a "
			+ " WHERE   a.shifting_sl_no = (SELECT   MAX (shifting_sl_no) "
			+ " 							FROM   vs_td_berth_actual "
			+ " 							WHERE   vessel_no = a.vessel_no) "
			+ "          AND a.loc_cd_to = 'LOC/65' "
			+ " UNION "
			+ " SELECT   vessel_no "
			+ "   FROM   vs_t_vessel_arrival a "
			+ "  WHERE   NOT EXISTS (SELECT   * "
			+ "                        FROM   vs_td_berth_actual "
			+ "                       WHERE   vessel_no = a.vessel_no) "
			+ " ) "                
			+ " union "
			+ "  Select v.vessel_no,v.vessel_name,v.calinv_vcn,v.mt_mv,v.AGENT_NAME,'' bound_to, " 
			+ "  '' port_clr_to,v.grt_mt,v.nrt_mt,0 no_of_crew,'' captain_name, sysdate clearance_dt, v.party_cd " 
			+ "  from VS_VSINFO_VW v " 
			+ "  where v.SAILED_DT is null "
			+ "  and v.VESSEL_TYPE in ('VT/2','VT/65', 'VT/66', 'VT/67', 'VT/68') "
			+ "  AND NVL(v.zone_id,'ZONE/1') = :p_zone_id " 
			+ "  ORDER BY vessel_no desc "; 
		
		Query query = em
				.createNativeQuery(s);
		
		query.setParameter("p_zone_id", ((Object[]) ob)[1]);
		
		/* Achintya End - 23072013 */
		{
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			
			ArrayList<VesselSailOutEBean> list = new ArrayList<VesselSailOutEBean>();
			
			for(int i=0;i<resultList.size();i++){
				
				VesselSailOutEBean vsoEBean = new VesselSailOutEBean();
				vsoEBean=(VesselSailOutEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vessel_no","vessel_name","calinv_vcn","mv_mt_flag","agent_name","bound_to","port_clr_to","grt","nrt","no_of_crew","captain_name","clearanceDate","party_cd"},VesselSailOutEBean.class.getName());
		
			    list.add(vsoEBean);
			}
			
			return list;
		}
		
	}
	
	@Override
	public String lookUpAutoVslNo(String[] params) {
		
		String s="";
        String [] prm = {params[0],params[1]};
        
        /* Achintya Start - 23082013 
         * Type of Change: Block the following query and re-write it.
         * Reason for change: As per instruction of Suvasis Da. 
         * Issue ID : VS01AUG13_0013 */
        
//		s=" SELECT distinct  c.vessel_no,v.vessel_name,v.calinv_vcn, "+
//				" v.mt_mv,v.AGENT_NAME,c.grt,c.nrt,c.port_clr_to,c.no_of_crew, "+
//				" c.captain_name,c.clearance_dt,c.party_cd,decode(v.mt_mv,'V','MV','T','MT') "+ 
//				" FROM VS_T_CLEARANCE_CERTF c, VS_VSINFO_VW v"+//, PO_MH_AGENT a "+ 
//				" WHERE v.vessel_no=c.vessel_no "+ 
//				" AND v.calinv_vcn=c.calinv_vcn " +
//				" AND v.vessel_no NOT IN (SELECT v.vessel_no FROM VS_T_SAIL_OUT v) "+
//				" AND NVL(c.zone_id,'ZONE/1') = '"+params[2]+"' "+ 
//				" AND UPPER(c.vessel_no) like UPPER(:vessel_no)"+ 
//				" union "+  
//				" Select v.vessel_no,v.vessel_name,v.calinv_vcn,v.mt_mv,v.AGENT_NAME, "+ 
//				" v.grt_mt,v.nrt_mt,'' port_clr_to,0 no_of_crew,'' captain_name, sysdate clearance_dt,v.party_cd,decode(v.mt_mv,'V','MV','T','MT') "+ 
//				" from VS_VSINFO_VW v "+  
//				" where v.vessel_no NOT IN (SELECT v.vessel_no FROM VS_T_SAIL_OUT v) "+ 
//				" and v.VESSEL_TYPE in ('VT/2') "+ 
//				" AND NVL(v.zone_id,'ZONE/1') = '"+params[2]+"' "+ 
//				" AND UPPER(v.vessel_no) like UPPER(:vessel_no)"+ 
//				" ORDER BY vessel_no desc  " ;
           
          /* Achintya Start - 30082013
           * Type of Change: Block the following query and re-write it.
           * Reason for change: The blocked code has some error and doesn't fetch the data in proper order
           * Action Taken : Based on Suvasis Da's call & Subharata Da's Issue related mail on Prod. Server 30082013 */
        
//        s = "  SELECT distinct  v.vessel_no,v.vessel_name,v.calinv_vcn, "
//			+ " v.mt_mv,v.AGENT_NAME, "
//			+ "  (select c.bound_to from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) bound_to, "
//			+ "  (select c.port_clr_to from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) port_clr_to, "
//			+ "   v.grt_mt,v.nrt_mt, "
//			+ "  (select c.no_of_crew from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) no_of_crew, "
//			+ "  (select c.captain_name from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) captain_name, " 
//			+ "  (select c.clearance_dt from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) clearance_dt, "
//			+ "  v.PARTY_CD "
//			+ "  FROM VS_VSINFO_VW v "
//			+ "  where v.SAILED_DT is null "
//			+ "  and v.VESSEL_TYPE not in ('VT/2','VT/65','VT/66','VT/67','VT/68') "
//			+ "  and v.ANC_DIRECT_BERTH_DT is not null "
//			+ "  AND NVL(v.zone_id,'ZONE/1') = '"+params[2]+"' "
//			+ "  and v.vessel_no in ( "
//			+ "   SELECT   vessel_no "
//			+ "   FROM   vs_td_berth_actual a "
//			+ "  WHERE   a.shifting_sl_no = (SELECT   MAX (shifting_sl_no) "
//			+ "                                FROM   vs_td_berth_actual "
//			+ "                               WHERE   vessel_no = a.vessel_no) "
//			+ "          AND a.loc_cd_to = 'LOC/65' "
//			+ " UNION "
//			+ " SELECT   vessel_no "
//			+ "   FROM   vs_t_vessel_arrival a "
//			+ "  WHERE   NOT EXISTS (SELECT   * "
//			+ "                        FROM   vs_td_berth_actual "
//			+ "                       WHERE   vessel_no = a.vessel_no) "
//			+ "                        "
//			+ " )   "
//			+ " AND v.VESSEL_NO LIKE :vessel_no "
//			+ " union "
//			+ "  Select v.vessel_no,v.vessel_name,v.calinv_vcn,v.mt_mv,v.AGENT_NAME,'' bound_to, " 
//			+ "  '' port_clr_to,v.grt_mt,v.nrt_mt,0 no_of_crew,'' captain_name, sysdate clearance_dt, v.party_cd " 
//			+ "  from VS_VSINFO_VW v " 
//			+ "  where v.SAILED_DT is null "
//			+ "  and v.VESSEL_TYPE in ('VT/2','VT/65', 'VT/66', 'VT/67', 'VT/68') "
//			+ "  AND NVL(v.zone_id,'ZONE/1') = '"+params[2]+"' "
//			+ " AND v.VESSEL_NO LIKE :vessel_no  "
//			+ "  ORDER BY vessel_no desc ";
        s = "  SELECT distinct  v.vessel_no,v.vessel_name,v.calinv_vcn, "
		+ " v.mt_mv,v.AGENT_NAME,  v.grt_mt,v.nrt_mt,  "		
		+ "   (select c.port_clr_to from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) port_clr_to,  "
		+ "   (select c.no_of_crew from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) no_of_crew,  "
		+ "   (select c.captain_name from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) captain_name,  "
		+ "   (select c.clearance_dt from VS_T_CLEARANCE_CERTF c where c.vessel_no = v.vessel_no) clearance_dt, " 
		+ "  v.PARTY_CD,decode(v.mt_mv,'V','MV','T','MT') "  
		+ "   FROM VS_VSINFO_VW v  "
		+ "   where v.SAILED_DT is null  "
		+ "   and v.VESSEL_TYPE not in ('VT/2','VT/65','VT/66','VT/67','VT/68') " 
		+ "   and v.ANC_DIRECT_BERTH_DT is not null  "
		+ "   AND NVL(v.zone_id,'ZONE/1') = '"+params[2]+"' " 
		+ "   and v.vessel_no in (  "
		+ "    SELECT   vessel_no  "
		+ "    FROM   vs_td_berth_actual a  "
		+ "   WHERE   a.shifting_sl_no = (SELECT   MAX (shifting_sl_no)  "
		+ "                                 FROM   vs_td_berth_actual  "
		+ "                                WHERE   vessel_no = a.vessel_no) " 
		+ "           AND a.loc_cd_to = 'LOC/65' " 
		+ "  UNION  "
		+ "  SELECT   vessel_no  "
		+ "    FROM   vs_t_vessel_arrival a  "
		+ "   WHERE   NOT EXISTS (SELECT   *  "
		+ "                         FROM   vs_td_berth_actual  "
		+ "                        WHERE   vessel_no = a.vessel_no) " 
		+ "         "                 
		+ "  )    "
		+ "  AND v.VESSEL_NO LIKE :vessel_no " 
		+ "  union  "
		+ "   Select v.vessel_no,v.vessel_name,v.calinv_vcn,v.mt_mv,v.AGENT_NAME,v.grt_mt,v.nrt_mt,  "
		+ "   '' port_clr_to,0 no_of_crew,'' captain_name, sysdate clearance_dt, v.party_cd,decode(v.mt_mv,'V','MV','T','MT') "   
		+ "   from VS_VSINFO_VW v  "
		+ "   where v.SAILED_DT is null  "
		+ "   and v.VESSEL_TYPE in ('VT/2','VT/65', 'VT/66', 'VT/67', 'VT/68') " 
		+ " AND NVL(v.zone_id,'ZONE/1') = '"+params[2]+"' " 
		+ "  AND v.VESSEL_NO LIKE :vessel_no "  
		+ "   ORDER BY vessel_no desc";
        /* Achintya End - 30082013 */
        
        /* Achintya End - 23082013 */

		return ModelUtil.getAutoCompleteLOVNative(em,s,prm);
			
	}

	
	/*********************************************************************
	*
	* Method Name:			getAgentname
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getAgentname(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		AgentRegistrationEBean agentEBean = new AgentRegistrationEBean();
		agentEBean = em.find(AgentRegistrationEBean.class,str);
		String agentName = agentEBean.getAgent_nm();
		
		return agentName;
	}
	
	/*********************************************************************
	*
	* Method Name:			getVesselname
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getVesselname(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
		
		Query query = em
   				.createQuery(" SELECT DISTINCT v.vessel_name FROM VesselInfoEndorsementViewEBean v "
   						+ " WHERE v.vessel_no =?1 " 
//   						+ " c.created_by=?2 "
   						+ " ORDER BY v.vessel_no ");
   		
   		query.setParameter(1, str);
//   		query.setParameter(2, obj);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		String vesselName="";
   		if( resultList.size() > 0) // Priyanka Added
   		{
   		 vesselName = resultList.get(0).toString();
   		}
		return vesselName;
   		
	}
	
	@Override
	public Object getClearancedt(Object obj) {
		String str = (String)obj;
				
				Query query = em
		   				.createQuery(" SELECT v.clr_certf_dt FROM VesselClearanceCertificateEBean v "
		   						+ " WHERE v.vessel_no =?1 " 
		//   						+ " c.created_by=?2 "
		   						+ " ORDER BY v.vessel_no ");
		   		
		   		query.setParameter(1, str);
		//   		query.setParameter(2, obj);
		   		
		   		@SuppressWarnings("unchecked")
		   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		   		if(resultList.size()>0)
		   		{
		   			Object clearance_dt = resultList.get(0);
		   			return clearance_dt;
		   		}
		   		else
		   			return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Oracle error
	*
	********************************************************************/
	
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
//------------------------------ No work Method of IGeneric---------------------------------------------------
/*************************************************************************************************************	
 ************************************************************************************************************/
//------------------------------------------------------------------------------------------------------------
	
	
	/*
	 * 
	 * (non-Javadoc)
	 * @see model.util.IGenericSBean#add(java.lang.Object)
	 */
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * 
	 * (non-Javadoc)
	 * @see model.util.IGenericSBean#delete(java.lang.Object)
	 */
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

///// Endorsed vessel no should be readonly : starts : as per instruction of Suvashis da @ 19.04.2013 /////
	
	/*********************************************************************
	*
	* Method Name:			readOnlyDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object readOnlyDtl(Object ob)
	{
		String q= " select count(a) "+
				  " from "+
				  " VesselEndorsementEBean e,VesselSailOutEBean a "+
				  " where e.vessel_no=a.vessel_no " +
				  " and a.vessel_no=?1 ";
		
		Query query = em.createQuery(q);
		query.setParameter(1, ob);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if(resultList.get(0)!=null)
		{
			int count=Integer.parseInt(resultList.get(0).toString());
			return count;
		}
		else
			return 0;
	}
	
///// Endorsed vessel no should be readonly : ends : as per instruction of Suvashis da @ 19.04.2013 /////
	
	
	/* Achintya Start - 23082013 
	 * Type of Change: To Add the following method which check whether Vessel Clearence Certificate is issued or not
	 * Reason for Change: Suvasis Da told me to call the underlying SQL function for Validation Purpose on 22082013 
	 * Issue ID : VS01AUG13_0013 */ 
	/*********************************************************************
	*@author Achintya
	* Method Name:			isValidClearanceCertificate
	* Date of Creation:		23-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To check whether the Vessel Clearance Certificate is issued or not
	*
	********************************************************************/
	@Override
	public Object isValidClearanceCertificate(Object vslNo)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String valid = null;
		try {
			cs = conn.prepareCall("{? = call FN_valid_clear_certf(?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, (String)vslNo);
			
			cs.execute();
			
			valid = cs.getString(1);
			
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return valid;
	}// End of Method.
	/* Achintya End - 23082013 */

}
