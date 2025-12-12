package model.portOperation.application.vesselAssesmentOfCharge;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.transaction.gatepassLicense.GatepassLicenseEBean;
import model.portOperation.application.vesselAssesmentOfCharge.ReqAsstOfVesselCharges.DocumentDetails.AssessmentOfChargesHeader;
import model.portOperation.application.vesselAssesmentOfCharge.ReqAsstOfVesselCharges.DocumentDetails.AssessmentOfChargesHeader.VesselRouteDetails;
import model.portOperation.application.vesselAssesmentOfCharge.ReqAsstOfVesselCharges.DocumentDetails.AssessmentOfChargesHeader.VesselRouteDetails.VesselRoute;
import model.portOperation.application.vesselAssesmentOfCharge.ReqAsstOfVesselCharges.DocumentDetails.VesselServiceDetails;
import model.portOperation.application.vesselAssesmentOfCharge.ReqAsstOfVesselCharges.DocumentDetails.VesselServiceDetails.Service;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;
import model.vessel.transaction.actualBerthing.ActualBerthingHdrEBean;
import model.view.VesselCalinvVCNViewEBean;

/**
 * Session Bean implementation class VesselAssesmentOfChargeSBean
 */
@Stateless
public class VesselAssesmentOfChargeSBean implements VesselAssesmentOfChargeSBeanRemote, VesselAssesmentOfChargeSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public VesselAssesmentOfChargeSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
   	*
   	* Method Name:			getMaxRecord
   	* Date of Creation:		08-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
//    public Object getMaxRecord(String ebean,String column)
//    {
//    	int result;
//    	Query query = em
//    			.createQuery(" SELECT MAX(g."+column+")FROM "+ebean+" g ");  // WHERE g."+colmn+"=?1 
//    		//	query.setParameter(1, code);
//    			//query.setParameter(2, "N");
//    					
//    			@SuppressWarnings("unchecked")
//    			ArrayList<Object> resultList = (ArrayList<Object>) query
//    					.getResultList();
//    			
//    		if(resultList==null||resultList.size()==0||resultList.get(0)==null)	
//    		{
//    			result=1;
//    		}
//    		else{
//             	 result = Integer.parseInt(resultList.get(0).toString());
//             	 result++;
//               }
//      
//        return Integer.toString(result);
//		 
//    }
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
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
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		try
		{
			//commented for using xmlKeyGeneration method by Prosenjit on 04.12.2012 as instructed by Subhabrata da.	
			/*String reqvacDocumentNumber = ModelUtil.getMaxValPK("PO_TH_REQVAC_PCS","REQVAC_DOCUMENT_NUMBER","RQV/",10);*/
			String reqvacDocumentNumber = ModelUtil.getKeyGenXML("REQVAC","10","0");
			
			VesselAssesmentOfChargeHdrEBean hdrBean=(VesselAssesmentOfChargeHdrEBean) obj;
			hdrBean.setReqvac_document_number(reqvacDocumentNumber);
			hdrBean.setReqvac_amendment_number("0");
			hdrBean.setRecord_type("F");
			hdrBean.setReqvac_closure("N");
			hdrBean.setReqvac_activity("N");
			// payment mode modified by Prosenjit on 9.10.2012,as instructed by Suvashis da.
			hdrBean.setPayment_mode("E");
			// end of Modification.
			
			//Added By Nivedita (27/7/2012)
			hdrBean.setService_category("V");
			//Added by Nivedita (27/7/2012)
			
						
			//Getting Vessel Details
			ArrayList<VesselAssesmentOfChargeDtlEBean> vslDetail=
				(ArrayList<VesselAssesmentOfChargeDtlEBean>) hdrBean.getVesselDetailLstEBean();
			
			
			if(vslDetail != null)
			{
				for(int count=0;count<vslDetail.size();count++)
				{
					VesselAssesmentOfChargeDtlEBean vslDtlEbean=(VesselAssesmentOfChargeDtlEBean) vslDetail.get(count);
					
					vslDtlEbean.setReqvac_document_number(hdrBean.getReqvac_document_number());
					vslDtlEbean.setReqvac_amendment_number(hdrBean.getReqvac_amendment_number());
					vslDtlEbean.setRecord_type("F");
					vslDtlEbean.setCreated_by(hdrBean.getCreated_by());
					vslDtlEbean.setCreated_on(hdrBean.getCreated_on());
										
					String srlNo = Integer.toString(count+1);
					vslDtlEbean.setReqvac_vessel_number(srlNo);
					
				}
			}
			
			//Getting Route Details
			ArrayList<VesselAssesmentOfChargeDtlRouteEBean> routeDetail=
				(ArrayList<VesselAssesmentOfChargeDtlRouteEBean>) hdrBean.getRouteDetailLstEBean();
			
			if(routeDetail != null)			
			{
				for(int count=0;count<routeDetail.size();count++)
				{
					VesselAssesmentOfChargeDtlRouteEBean routeDtlEBean=(VesselAssesmentOfChargeDtlRouteEBean) routeDetail.get(count);
					
					routeDtlEBean.setReqvac_document_number(hdrBean.getReqvac_document_number());
					routeDtlEBean.setReqvac_amendment_number(hdrBean.getReqvac_amendment_number());
					routeDtlEBean.setRecord_type("F");
					routeDtlEBean.setCreated_by(hdrBean.getCreated_by());
					routeDtlEBean.setCreated_on(hdrBean.getCreated_on());
					
					String srlNo = Integer.toString(count+1);
					routeDtlEBean.setReqvac_route_no(srlNo);
					//routeDtlEBean.setMessage_type("F");					
				}
			}
			
			em.persist(hdrBean);
			return new String[] { "success",hdrBean.getReqvac_document_number() };
					}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return new String[]{"Error",ex.getMessage()};
		}
		
		
	}

		/*********************************************************************
		*
		* Method Name:			getByPK
		* Date of Creation:		09-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve a particular record by primary key
		*
		********************************************************************/	
		@Override
		public Object getByPK(Object obj) {		
			
			VesselAssesmentOfChargeHdrEBean headerEBean = new VesselAssesmentOfChargeHdrEBean();
			String[] pkValArry=(String[])obj;			
			headerEBean = em.find(VesselAssesmentOfChargeHdrEBean.class,new VesselAssesmentOfChargeHdrPK(pkValArry[0],pkValArry[1]));
	
			ModelUtil.loadData(headerEBean.getVesselDetailLstEBean());			
			ModelUtil.loadData(headerEBean.getRouteDetailLstEBean());
			
			// IGM No.			
//			Query query = em
//					.createQuery(" SELECT igm " 
//						+ " From BermanIGMViewEBean igm "
//						+ " WHERE igm.ship_agent_cd = ?1 "
//						+ " AND igm.ship_agent_cd = ?2 ");
						
			//query.setParameter(1, "N");
					
			//Query qu=em.createQuery(query1);
			//query1.setParameter(1, calinfHeaderEBean.getParty_code());
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> hl= (ArrayList<Object>) query.getResultList();
//			
//			if(hl != null && !hl.isEmpty())
//				headerEBean.setVslName(hl.get(0).toString());
			
			
			if (headerEBean.getVesselDetailLstEBean() != null && headerEBean.getVesselDetailLstEBean().isEmpty()==false) 
			{
				@SuppressWarnings("rawtypes")
				ArrayList dtnDetailList = new ArrayList();
				try {
					dtnDetailList = (ArrayList) ModelUtil
							.getArrayListFromPersistanceBag(
									headerEBean.getVesselDetailLstEBean(),
									VesselAssesmentOfChargeDtlEBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}		
				
				// Service LOV in Vessel Details.
				for (int i = 0; i < dtnDetailList.size(); i++) {
					VesselAssesmentOfChargeDtlEBean dtlEBean = (VesselAssesmentOfChargeDtlEBean) dtnDetailList.get(i);
					Query query4 = em
							.createQuery("SELECT s.service_desc  " +
											"FROM  ServiceEBean s "+
					                      	"WHERE s.pcs_vsl_service_type_cd = ?1 "+
											"AND s.pcs_service_cd = ?2");
											//"order by t.short_name,t.field_code ");
	
					query4.setParameter(1, dtlEBean.getService_type() );	
					query4.setParameter(2, dtlEBean.getSub_service_type() );
					
					@SuppressWarnings("unchecked")
					ArrayList<Object> dl= (ArrayList<Object>) query4.getResultList();
					
					if(dl != null && !dl.isEmpty())
						dtlEBean.setServiceTypeDesc(dl.get(0).toString());				
				}
			}	
			
			return headerEBean ;
		}		
	 	
		
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		09-MAY-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To edit a record in DataBase.
		*
		********************************************************************/	
		
		@Override
		public Object edit(Object obj) {
			// TODO Auto-generated method stub
			
			VesselAssesmentOfChargeHdrEBean headerEBean = (VesselAssesmentOfChargeHdrEBean) obj;
			
			try {
				
				String reqvacDocumentNumber  = headerEBean.getReqvac_document_number();
				String reqvacAmendNumber = headerEBean.getReqvac_amendment_number();
				headerEBean.setService_category("V");
				if(headerEBean.getRecord_type() == null || headerEBean.getRecord_type() != "F")
				{
					headerEBean.setRecord_type("F");
				}			
				// payment mode modified by Prosenjit on 9.10.2012,as instructed by Suvashis da.
				headerEBean.setPayment_mode("E");
				// end of Modification.
				
								
				///// Vessel Details
				if(headerEBean.getVesselDetailLstEBean()!= null)
				{
					int maxVslSrlNo = getPKMaxVal("","PO_TD_REQVAC_VESSEL_PCS","REQVAC_VESSEL_NUMBER");
					
					@SuppressWarnings("rawtypes")
					ArrayList vesselList = (ArrayList)headerEBean.getVesselDetailLstEBean();
					
					for( int ctr = 0; vesselList != null && ctr < vesselList.size(); ctr++ )
					{
						VesselAssesmentOfChargeDtlEBean vslDtlEbean = (VesselAssesmentOfChargeDtlEBean)vesselList.get(ctr);
		
						if((vslDtlEbean.getReqvac_document_number() == null || vslDtlEbean.getReqvac_document_number().equals("")) && (vslDtlEbean.getReqvac_amendment_number() == null || vslDtlEbean.getReqvac_amendment_number().equals("")))
						{
							vslDtlEbean.setReqvac_document_number(reqvacDocumentNumber);
							vslDtlEbean.setReqvac_amendment_number(reqvacAmendNumber);
							
							vslDtlEbean.setReqvac_vessel_number(Integer.toString(++maxVslSrlNo));
						}					
						
						vslDtlEbean.setCreated_by(headerEBean.getCreated_by());
						vslDtlEbean.setCreated_on(headerEBean.getCreated_on());
						vslDtlEbean.setRecord_type(headerEBean.getRecord_type());
						
					}
				}

				
	            ///// Route Details
				if(headerEBean.getRouteDetailLstEBean() != null)
				{								
					int maxRouteSrlNo = getPKMaxVal("","PO_TD_REQVAC_ROUTE_PCS","REQVAC_ROUTE_NO");
					
					@SuppressWarnings("rawtypes")
					ArrayList routeList = (ArrayList)headerEBean.getRouteDetailLstEBean();
					
					for( int ctr = 0; routeList != null && ctr < routeList.size(); ctr++ )
					{
						VesselAssesmentOfChargeDtlRouteEBean routeDtlEBean = (VesselAssesmentOfChargeDtlRouteEBean)routeList.get(ctr);
						
						if((routeDtlEBean.getReqvac_document_number() == null || routeDtlEBean.getReqvac_document_number().equals("")) && (routeDtlEBean.getReqvac_amendment_number() == null || routeDtlEBean.getReqvac_amendment_number().equals("")))
						{
							routeDtlEBean.setReqvac_document_number(reqvacDocumentNumber);
							routeDtlEBean.setReqvac_amendment_number(reqvacAmendNumber);
							
							routeDtlEBean.setReqvac_route_no(Integer.toString(++maxRouteSrlNo));
						}
						routeDtlEBean.setCreated_by(headerEBean.getCreated_by());
						routeDtlEBean.setCreated_on(headerEBean.getCreated_on());
						routeDtlEBean.setRecord_type(headerEBean.getRecord_type());
						
					}
				}
	            
	            em.merge(headerEBean);
				em.flush();
				
				return new String[] { "success",headerEBean.getReqvac_document_number() };	
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.

		}

		/*********************************************************************
		*
		* Method Name:			delete
		* Date of Creation:		30-NOV-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To delete a record from DataBase.
		*
		********************************************************************/	
		
		@Override
		public Object delete(Object obj) {
			// TODO Auto-generated method stub
			
			try {
				if(((String[])obj).length == 2)
				{
					VesselAssesmentOfChargeHdrEBean headerBean = em.find(VesselAssesmentOfChargeHdrEBean.class,new VesselAssesmentOfChargeHdrPK(
		                        										((String[])obj)[0],((String[])obj)[1]));
					if(headerBean != null)
					{
					  em.remove(headerBean);
					}
				}
				
				else if(((String[])obj).length == 4) /* Detail Delete Section */
				{
					String detailBeanName = ((String[])obj)[3];
					
					if(detailBeanName.equals("VesselAssesmentOfChargeDtlEBean")) 	/* Vessel Detail */
					{
						VesselAssesmentOfChargeDtlEBean vslDtlEBean = em.find(VesselAssesmentOfChargeDtlEBean.class,new VesselAssesmentOfChargeDtlPK(
			                        									((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
						if( vslDtlEBean != null )
						{
						  em.remove(vslDtlEBean);
						}
					}	
					
					else if(detailBeanName.equals("VesselAssesmentOfChargeDtlRouteEBean"))  /* Route Detail */
					{
						VesselAssesmentOfChargeDtlRouteEBean routeDtlEBean = em.find(VesselAssesmentOfChargeDtlRouteEBean.class,new VesselAssesmentOfChargeDtlRoutePK(
			                        											((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
						if(routeDtlEBean != null)
						{
						  em.remove(routeDtlEBean);
						}
					}				
				}
								
				return new String[] { "success"};
				
			} catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block;
		}
		
		/*********************************************************************
		*
		* Method Name:			upload
		* Date of Creation:		05-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the XML
		*
		********************************************************************/
		@Override
		public Object upload(Object ob) {
			// TODO Auto-generated method stub
			try {
				
				/** deleting value from STEBean if any exists,by Prosenjit on 17.12.2012. **/
				String delGearQuery="DELETE FROM VesselAssesmentOfChargeDtlSTEBean v";
				Query gearQuery = em.createQuery(delGearQuery);
				gearQuery.executeUpdate();
				
				String delRoutQuery="DELETE FROM VesselAssesmentOfChargeDtlRouteSTEBean v";
				Query routQuery = em.createQuery(delRoutQuery);
				routQuery.executeUpdate();
				
				String delInsQuery="DELETE FROM VesselAssesmentOfChargeHdrSTEBean v";
				Query insQuery = em.createQuery(delInsQuery);
				insQuery.executeUpdate();
				/** End **/
				
				
				VesselAssesmentOfChargeHdrEBean header=(VesselAssesmentOfChargeHdrEBean) ob; 
				Date d=new Date();
				String key=Long.toString(d.getTime());
				
				//Registry Tonnage
				if(header.getXmlPathFileName()!=null){
					try {
						//serverPath = 
						ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","_");
						
					} catch (Exception e) {
						e.printStackTrace();
						//throw e;
						return "error";
					}
					header.setXmlPath_file(header.getXmlPathFileName());
					System.out.println(header.getXmlPathFileName());

					// Added/modified on 16.10.2012/28.11.2012 by Prosenjit.
					if( !header.getXmlPath_file().endsWith(".xml") && !header.getXmlPath_file().endsWith(".XML") ){
						return new String[] { "err"," Please upload appropriate XML file"};
					}
					
				}
				String fileName=key+"_"+header.getXmlPathFileName();
				String path = EjbProperties.getProperty("proj.server.xmlPath");
				String xmlFilePath=path+fileName;
				
				//String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
				//String xsdFilePath=xsdPath+"REQVAC-ReqForAssessment.xsd";
				
				//XMLParsingUtility xml = new XMLParsingUtility();
				XmlParser xml = new XmlParser();
				Object obj = xml.parse(xmlFilePath,ReqAsstOfVesselCharges.class);
				//Object obj = xml.parse(xmlFilePath,xsdFilePath,ReqAsstOfVesselCharges.class);
				
				ReqAsstOfVesselCharges rq=(ReqAsstOfVesselCharges) obj;
								
				VesselAssesmentOfChargeHdrSTEBean headerSt=new VesselAssesmentOfChargeHdrSTEBean();
				
				
				//DocHdr docHeader=(DocHdr) rq.getDocumentHeader();
				ReqAsstOfVesselCharges.DocumentHeader docHeader=(ReqAsstOfVesselCharges.DocumentHeader) rq.getDocumentHeader();
					//DocRefrnc ref=(DocRefrnc) docHeader.getDocumentReference();
					//DocExchngDtl exchange=(DocExchngDtl) docHeader.getDocumentExchangeDetails();
						//RecivPartDtl rcivDtl = (RecivPartDtl)exchange.getReceivingPartyDetails();
						//NotPartDtl notDtl = (NotPartDtl)exchange.getNotifyPartyDetails();
						
				
				//DocDtl docDtl=(DocDtl) rq.getDocumentDetails();
				ReqAsstOfVesselCharges.DocumentDetails docDtl=(ReqAsstOfVesselCharges.DocumentDetails) rq.getDocumentDetails();
					//AssmntOfChrgHdr charge = (AssmntOfChrgHdr)docDtl.getAssessmentOfChargesHeader();
				 AssessmentOfChargesHeader charge = (AssessmentOfChargesHeader)docDtl.getAssessmentOfChargesHeader();
					//VslRouteDtl vslRoutDtl = (VslRouteDtl)charge.getVesselRouteDetails();
				 	VesselRouteDetails vslRoutDtl = (VesselRouteDetails)charge.getVesselRouteDetails();
				 	//List<VesselRouteDetails> vslRoutDtl = (ArrayList<VesselRouteDetails>) charge.getVesselRouteDetails();
				 	
							//VesselRoutePojo[] vslRoutList = (VesselRoutePojo[])vslRoutDtl.getVesselRoute();
				 		//VesselRoute vslRoutList = (VesselRoute)vslRoutDtl.getVesselRoute();
				 	/** following code has been commented on 23.11.2012 for 'Null' validation checking. **/
				 	/**if(vslRoutDtl != null){
				 		List<VesselRoute> vslRoutList = (ArrayList<VesselRoute>)vslRoutDtl.getVesselRoute();
				 	}**/
					//VslSrvcDtl vslSrv = (VslSrvcDtl)docDtl.getVesselServiceDetails();
				 	VesselServiceDetails vslSrv = (VesselServiceDetails)docDtl.getVesselServiceDetails();
						//ServicePojo[] srvcList = (ServicePojo[])vslSrv.getService();
						//Service srvcList = (Service)vslSrv.getService();
				 		List<Service> srvcList = (ArrayList<Service>)vslSrv.getService();
						
				
				//DocSum docSum=(DocSum) rq.getDocumentSummary();
				ReqAsstOfVesselCharges.DocumentSummary docSum=(ReqAsstOfVesselCharges.DocumentSummary) rq.getDocumentSummary();
				
																
				//String pk = ModelUtil.getMaxValPK("PO_TH_REQVAC_PCS_ST","REQVAC_DOCUMENT_NUMBER","RQV/",10);
				//String pk = ModelUtil.getKeyGenXML("REQVAC","10","0");
				headerSt.setReqvac_document_number("PCS");
				headerSt.setReqvac_amendment_number("0");
				headerSt.setStatus_flag("S");
				
				headerSt.setRecord_type(charge.getRecordType());
				headerSt.setPcs_ref_no_of_calinf(charge.getPCSRefNumber());
				headerSt.setVcn(charge.getVCN());
				//headerSt.setIgm_no(charge.getIGMNumber());
				/** following code added on 23.11.2012 for null field validation checking. **/
				if(charge.getIGMNumber() == 0)
					headerSt.setIgm_no(null);
				else 
					headerSt.setIgm_no(((Integer)charge.getIGMNumber()).toString());
				
				//if(charge.getIGMDate() != null )
				headerSt.setIgm_date_s(charge.getIGMDate());
				
				if(charge.getRotationNumber() == 0)
					headerSt.setRotation_number(null);
				else
					headerSt.setRotation_number(((Integer)charge.getRotationNumber()).toString());
				
				//if(charge.getRotationDate() != null)
				headerSt.setRotation_date_s(charge.getRotationDate());
				headerSt.setService_category(charge.getServiceCategory());
				headerSt.setCurrency_code(charge.getCurrencyCode());
				headerSt.setAgency_qualifier_code(charge.getAgencyTypeQualifierCode());
				headerSt.setAgency_code(charge.getAgencyCode());
				headerSt.setTrade(charge.getTrade());
				headerSt.setTrade_status(charge.getTradeStatusChange());
				
				//if(charge.getExpectedStateChangeDate() != null)  //not needed due to 'ParseException' changed to 'Exception' in STEBean.
					headerSt.setExpct_status_change_date_s(charge.getExpectedStateChangeDate());
				headerSt.setTds_deducted(charge.getTDS());
				headerSt.setTerminal_dock_code(charge.getDockOrTOCode());
				headerSt.setPayment_mode(charge.getPaymentMode());
				headerSt.setPd_account_no(charge.getPDAccountNumber());
				//headerSt.setExpect_stay_of_vessel(charge.getExpectedVesselBerthStay());
				headerSt.setExpect_stay_of_vessel(((Float)charge.getExpectedVesselBerthStay()).toString());
				//if(charge.getLastVesselVisitDate() != null)
					headerSt.setDate_of_last_visit_vessel_s(charge.getLastVesselVisitDate());
				
				headerSt.setTonnage_on_deck(((Float)charge.getDeckTonnage()).toString());
				headerSt.setHarbour_type(charge.getHarbourType());
				headerSt.setChannel_route(charge.getChannelRoute());
				headerSt.setAplicnt_bank_micr_code(charge.getBankMICRCode());
				headerSt.setAplicnt_bank_accnt(charge.getBankAccountNumber());
				headerSt.setAplicnt_bank_ifcs_code(charge.getBankIFSC());
				headerSt.setEnter_in_ballast(charge.getEnterInBallast());
				headerSt.setBerth_type(charge.getBerthType());
				headerSt.setOperation(charge.getOperation());
				headerSt.setParty_code(charge.getBillToPartyCode());				
				
				headerSt.setCreated_by(header.getCreated_by());
				headerSt.setCreated_on(header.getCreated_on());
				headerSt.setZone_id(header.getZone_id());
				
				// Route detail - code modified on 21.11.2012 by Prosenjit,as instructed by Suman da.				
				if(vslRoutDtl != null){
			 		List<VesselRoute> vslRoutList = (ArrayList<VesselRoute>)vslRoutDtl.getVesselRoute();
			 					
				ArrayList<VesselAssesmentOfChargeDtlRouteSTEBean> routeDetailList=new ArrayList<VesselAssesmentOfChargeDtlRouteSTEBean>();
				//for(int i=0;i<vslRoutList.length;i++)
				int i =1;
				for(VesselRoute vslRout : vslRoutList  )
				{
					//VesselRoutePojo vslRout = (VesselRoutePojo)vslRoutList[i];					
					VesselAssesmentOfChargeDtlRouteSTEBean routDetailEBean=new VesselAssesmentOfChargeDtlRouteSTEBean();
					
					//pk
					routDetailEBean.setReqvac_document_number(headerSt.getReqvac_document_number());
					routDetailEBean.setReqvac_amendment_number(headerSt.getReqvac_amendment_number());
					routDetailEBean.setReqvac_route_no(Integer.toString(i++));
					//pk			
					//routDetailEBean.setRecord_number(vslRout.getRecordNumber());
					routDetailEBean.setRecord_number(((Integer)vslRout.getRecordNumber()).toString());
					routDetailEBean.setRoute_no(vslRout.getRouteNumber());
					
					routDetailEBean.setRecord_type("A");
					routDetailEBean.setCreated_by(headerSt.getCreated_by());
					routDetailEBean.setCreated_on(headerSt.getCreated_on());
					
					routeDetailList.add(routDetailEBean);
				}
				if(routeDetailList.size() > 0)
					headerSt.setRouteDetailLstEBean(routeDetailList);				
				}
				
				//Vessel detail
				ArrayList<VesselAssesmentOfChargeDtlSTEBean> vesselDetailList=new ArrayList<VesselAssesmentOfChargeDtlSTEBean>();
				//for(int i=0;i<srvcList.length;i++)
				int j=1;
				for( Service vslRout : srvcList )
				{
					//ServicePojo vslRout = (ServicePojo)srvcList[i];					
					VesselAssesmentOfChargeDtlSTEBean vslDetailEBean=new VesselAssesmentOfChargeDtlSTEBean();
					
					//pk
					vslDetailEBean.setReqvac_document_number(headerSt.getReqvac_document_number());
					vslDetailEBean.setReqvac_amendment_number(headerSt.getReqvac_amendment_number());
					vslDetailEBean.setReqvac_vessel_number(Integer.toString(j++));
					//pk	
					vslDetailEBean.setRecord_type(vslRout.getRecordType());
					//vslDetailEBean.setRecord_number(vslRout.getRecordNumber());
					vslDetailEBean.setRecord_number(((Integer)vslRout.getRecordNumber()).toString());
					vslDetailEBean.setService_type(vslRout.getServiceType());
					vslDetailEBean.setSub_service_type(vslRout.getSubServiceType());					
					vslDetailEBean.setQuantity_1(((Double)vslRout.getQuantity1()).toString());
					vslDetailEBean.setUom_uqc_1(vslRout.getUnitOfMeasurement1());
					
					if(vslRout.getQuantity2() != null)
						vslDetailEBean.setQuentity_2(((Long)vslRout.getQuantity2()).toString());
					if(vslRout.getUnitOfMeasurement2()!=null)
						vslDetailEBean.setUom_uqc_2(vslRout.getUnitOfMeasurement2());
					vslDetailEBean.setFrom_location(vslRout.getFromLocation());
					vslDetailEBean.setTo_location(vslRout.getToLocation());
					vslDetailEBean.setTug_used_indicator(vslRout.getTugUsedIndicator());
					vslDetailEBean.setPort_dock_movment_indicator(vslRout.getPortDockMovtIndicator());
					vslDetailEBean.setLash_dumb_barge_indicator(vslRout.getBargeIndicator());
					
					vslDetailEBean.setCreated_by(headerSt.getCreated_by());
					vslDetailEBean.setCreated_on(headerSt.getCreated_on());
					
					vesselDetailList.add(vslDetailEBean);
				}
				if(vesselDetailList.size() > 0)
					headerSt.setVesselDetailLstEBean(vesselDetailList);
				
				em.persist(headerSt);
				em.flush();
				return new String[] {"success", headerSt.getReqvac_document_number()};
			} 
			catch (Exception e) 
			{
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
			
		}
		
		/*********************************************************************
		*
		* Method Name:			getPKMaxVal
		* Date of Creation:		09-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve the Maximum Value of PK Field (Excluding prefix, if any)
		*
		********************************************************************/
		private int getPKMaxVal(String prefix,String table,String column)
	    {
	    	String result=null;
	    	ResultSet rs1 = null; 
			Connection conn = ModelUtil.getDSConnection();

			PreparedStatement pstmt = null;
	        String sql = "SELECT (NVL(MAX(TO_NUMBER(SUBSTR("+column+","+(prefix.length()+1)+"))),0)+1) FROM "+table+" WHERE "+column+" LIKE '"+prefix+"%' ";
	     	try {
	     		pstmt = conn.prepareStatement(sql);
	     		boolean r = pstmt.execute();
	     		if(r)
	     		{ // that is if(r==true)
	     			rs1 = pstmt.getResultSet();
		     		while(rs1!=null && rs1.next())
		     		{
		     			result = rs1.getString(1);
					}
	     		}
				if(rs1!=null)
				{
					rs1.close();
					pstmt.close();
				}
		        }
	     	catch (SQLException e1)
	     	{
	     		e1.printStackTrace();
	     	}
	     	try {
	     		conn.close();
	     		}
	     	catch (SQLException e) {
	     		e.printStackTrace();
	     		}        
			return Integer.parseInt(result);
	    }
		
	    /*********************************************************************
		*
		* Method Name:			populateVesselTypeLookup
		* Date of Creation:		01-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup
		*
		********************************************************************/
		@Override
		public Object populatePartyFuncCodeLookup(Object obj) {
			
			Query query = em
						.createQuery("SELECT p  "
								 +"FROM  PartyFunctionCodeEBean p "
				                 //+"WHERE NVL( p.del_flag=?1 )!=?2 "
				                 +"WHERE p.del_flag=?1 "
								 +" ORDER BY p.cmb_srl_no ");
			
			query.setParameter(1, "N");		
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
					
			return resultList;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			populateAgencyCodeLookup
		* Date of Creation:		01-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup
		*
		********************************************************************/
		/* method commented due to rework on 10.10.2012,as said by Suvashis da. */
//		@Override
//		public Object populateAgencyCodeLookup(Object obj) {
//			
//			Query query = em
//			.createQuery("SELECT a  "
//					 +"FROM  AgentRegistrationEBean a "
//	                 //+"WHERE NVL( p.del_flag=?1 )!=?2 "
//	                 +"WHERE a.del_flag=?1 "
//					 +" ORDER BY a.cmb_srl_no ");
//			
//			query.setParameter(1, "N");			
//				
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//			
//			
//			return resultList;
//			
//		}
		
		/*********************************************************************
		*
		* Method Name:			populateAgencyCodeLookup
		* Date of Creation:		01-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup
		*
		********************************************************************/
		@Override
		public Object populatePartyCodeLookup(Object obj) {
			
			// query modified on 9.10.2012 by Prosenjit,as instructed by Suvashis da.
			
			Query query = em
			.createQuery("SELECT a  "
					 +"FROM  AgentRegistrationEBean a , AgentBankDetailsEBean b  " +
					 " Where a.party_cd = b.party_cd and b.agent_category = ?1 "		);
	                 //+"WHERE NVL( p.del_flag=?1 )!=?2 "
	                 //+"WHERE a.del_flag=?1 "
					 //+" ORDER BY a.cmb_srl_no ");
			
			query.setParameter(1, "ST");			
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			
			return resultList;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			populateUOMLookup
		* Date of Creation:		01-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup
		*
		********************************************************************/
		@Override
		public Object populateUOMLookup(Object obj) {
			
			Query query = em
			.createQuery("SELECT u  "
					 +"FROM  UOMEBean u "
	                 //+"WHERE NVL( p.del_flag=?1 )!=?2 "
	                 +"WHERE u.del_flag=?1 "
					 +" ORDER BY u.uom_desc ");
			
			query.setParameter(1, "N");			
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			
			return resultList;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			populateUOMLookup
		* Date of Creation:		01-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup
		*
		********************************************************************/
		@Override
		public Object populateUOM2Lookup(Object obj) {
			
			Query query = em
			.createQuery("SELECT u  "
					 +"FROM  UOMEBean u "
	                 //+"WHERE NVL( p.del_flag=?1 )!=?2 "
	                 +"WHERE u.del_flag=?1 "
					 +" ORDER BY u.uom_desc ");
			
			query.setParameter(1, "N");			
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
						
			return resultList;			
		}
		
		/*********************************************************************
		*
		* Method Name:			populateUOMLookup
		* Date of Creation:		01-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup
		*
		********************************************************************/
		@Override
		public Object populateLocationFromLookup(Object obj) {
			
			Query query = em
			.createQuery("SELECT po  "
					 +"FROM  LocationEBean po "
	                 //+"WHERE NVL( p.del_flag=?1 )!=?2 "
	                 +"WHERE po.del_flag=?1 ");
					 
			
			query.setParameter(1, "N");			
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
						
			return resultList;			
		}
		
		/*********************************************************************
		*
		* Method Name:			populateUOMLookup
		* Date of Creation:		01-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup
		*
		********************************************************************/
		@Override
		public Object populateLocationToLookup(Object obj) {
			
			Query query = em
			.createQuery("SELECT po  "
					 +"FROM  LocationEBean po "
	                 //+"WHERE NVL( p.del_flag=?1 )!=?2 "
	                 +"WHERE po.del_flag=?1 ");
			
			query.setParameter(1, "N");			
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
						
			return resultList;			
		}
		
		/*********************************************************************
		*
		* Method Name:			populateUOMLookup
		* Date of Creation:		01-AUG-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup
		*
		********************************************************************/
		@Override
		public Object populateVcnLookup(Object obj) {
			
			// query modified on 9.10.2012 by Prosenjit,as instructed by Suvashis da.
			
			//String zonefiltr=obj.toString();//commented by Ananya
			/***********Added by Ananya on 02-11-2015 as per mail sent on 30-10-2015  sub:Request for vessel Assessment of charge screen -reg1 solmon id:8000001407***********/
			
			Object ob[] =(Object[])obj;
			String zonefiltr=ob[0].toString();
			String index=ob[1].toString();
			String searchfld=ob[2].toString();
			String searchVal=ob[3].toString();
			String tableAlias = "";
						
			/*************Ended by Ananya on 02-11-2015 as per mail sent on 30-10-2015********/
			
			
			/**************Commented by Ananya******************************************************************/
			/*Query query = em
			.createQuery("Select a from VesselCalinvVCNViewEBean a, VesselInfoViewEBean b where a.calinv_vcn = b.calinv_vcn and nvl(a.zone_id,'ZONE/1')='"+zonefiltr+"' order by b.vessel_no desc ");//order by vcn.vessel_no desc
			
	                 //+"WHERE NVL( p.del_flag=?1 )!=?2 "
	                 //+"WHERE ca.calinf_closure =?1 "
					 //+"AND ca.imo_number = vs.imo_number ");
			
			//query.setParameter(1, "Y");	
			//query.setParameter(1, "N");
			//ca.calinv_vcn, vs.vessel_name		
			*/
			/**************Commented by Ananya Ends******************************************************************/
				
			/***************Added by Ananya*************************************/
			
			if(searchfld.equalsIgnoreCase("VESSEL_NO"))
			{
				searchfld="vessel_no";
				tableAlias = "b.";
			}
			else if(searchfld.equalsIgnoreCase("VESSEL_NAME"))
			{
				searchfld="vessel_name";
				tableAlias = "a.";
			}
			
			else if(searchfld.equalsIgnoreCase("CALINV_VCN"))
			{
				searchfld="calinv_vcn";
				tableAlias = "a.";
			}
			
						
			else if(searchfld.equalsIgnoreCase("TRADE TYPE"))
			{
				searchfld="status_foreign_coastal_desc";
				tableAlias = "a.";
			}
			
			String s = "";
			if(searchfld.equals(""))
			{
				
				s= " SELECT b.vessel_no , a.vessel_name as VESSEL_NAME, " +
						" a.calinv_vcn as CALINV_VCN," +
						" a.status_foreign_coastal_desc, a.status_foreign_coastal as STATUS_FOREIGN_COASTAL," +
						" a.CALINF_DOCUMENT_NUMBER" +
						" FROM vs_calinv_vcn_vw a, vs_t_vessel_number b " +
						" where nvl(b.FLG_SAIL_OUT,'N') !='Y' "+
						" and a.calinv_vcn = b.calinv_vcn " +
						" AND NVL(a.zone_id,'ZONE/1')='"+zonefiltr+"' " +
						" order by b.vessel_no desc";
				
			}else{
				s= " SELECT b.vessel_no , a.vessel_name as VESSEL_NAME, " +
						" a.calinv_vcn as CALINV_VCN," +
						" a.status_foreign_coastal_desc, a.status_foreign_coastal as STATUS_FOREIGN_COASTAL," +
						" a.CALINF_DOCUMENT_NUMBER" +
						" FROM vs_calinv_vcn_vw a, vs_t_vessel_number b " +
						" where nvl(b.FLG_SAIL_OUT,'N') !='Y' "+
						" and a.calinv_vcn = b.calinv_vcn " +
						" AND NVL(a.zone_id,'ZONE/1')='"+zonefiltr+"' " +
						" AND upper("+tableAlias+searchfld+") LIKE upper('"+searchVal+"') "+
						" order by b.vessel_no desc ";
			}
			
			
			
			ArrayList<Object> resultList= new ArrayList<Object>();
			String[] params={index,searchfld,searchVal};
	        resultList = ModelUtil.getNativeResultsetLookupPagination(em,s,params);
			
			
			/**Commented by Ananya *****/
			//@SuppressWarnings("unchecked")
			//ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();	
			
	        ArrayList<VesselCalinvVCNViewEBean> newList = new ArrayList<VesselCalinvVCNViewEBean>();	
			
			
	        for(int ctr = 0;ctr < resultList.size();ctr++){
				
	        	VesselCalinvVCNViewEBean vesselCalinvVCNViewEBean = new VesselCalinvVCNViewEBean();
	        	vesselCalinvVCNViewEBean=(VesselCalinvVCNViewEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(ctr),new String[]{"vessel_no","vessel_name","calinv_vcn","status_foreign_coastal_desc","status_foreign_coastal","calinf_document_number"},VesselCalinvVCNViewEBean.class.getName());
	        	newList.add(vesselCalinvVCNViewEBean);
			}
			
	        /***************Ended by Ananya*************************************/
			//return resultList; //commented by Ananya
	        return newList;
		}
		
		// New lookup method added on 9.10.2012 by Prosenjit, as instructed by Suvashis da.
		@Override
		public Object populateIgmViewLookup(Object obj) {
			
			Query query = em
						.createQuery("SELECT igm FROM BermanIGMViewEBean igm ");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			return resultList;			
		}
		
		/*********************************************************************
		*
		* Method Name:			populateServiceLookUp
		* Date of Creation:		12-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup
		*
		********************************************************************/
		@Override
		public Object populateServiceLookUp(Object ob) {
			Query query =null;
			if(ob.toString().equals("ZONE/1"))
			{
			 query = em.createQuery("select a " +
                    " from ServiceEBean a, ServiceTypeEBean b where " +
                    " a.service_type_cd = b.service_type_cd " +
                    " and b.service_category = ?1 and a.service_type_cd!= 'ST/10' " +
                    " and a.pcs_service_cd is not null "+
                    " and a.pcs_vsl_service_type_cd is not null "+
                    "order by a.service_desc "	);
			}else if(ob.toString().equals("ZONE/2"))
			{
				query = em.createQuery("select a " +
	                    " from ServiceEBean a, ServiceTypeEBean b where " +
	                    " a.service_type_cd = b.service_type_cd " +
	                    " and b.service_category = ?1 and a.service_type_cd!= 'ST/10' " +
	                    " and a.pcs_service_cd is not null "+
	                    " and a.pcs_vsl_service_type_cd is not null "+
	                    "and a.service_cd in ('S/6','S/59','S/60') "+
	                    "order by a.service_desc ");
			}
			query.setParameter(1, "V");	
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			return resultList;
		}						
		
		/*********************************************************************
	   	*
	   	* Method Name:			filteredShow
	   	* Date of Creation:		21-MAY-2012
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
						
			String pcsRefNoCalinf = "%" + ob[0].toUpperCase() + "%";
			String vesselName = "%" + ob[1].toUpperCase() + "%";
			String vessel_no = "%" + ob[2].toUpperCase() + "%";
			String vcn = "%" + ob[3].toUpperCase() + "%";
			String zone = ob[5];
			
			/*
			String q = 
			"SELECT v FROM VesselAssesmentOfChargeHdrEBean v "+		
			" WHERE "+
			" UPPER(NVL(v.pcs_ref_no_of_calinf,' ')) LIKE ?1 "+
			" AND UPPER(NVL(v.vcn,' ')) LIKE ?2 "+	
			" AND NVL(v.igm_no,'-99999') LIKE ?3 "+	
			" AND UPPER(NVL(TO_CHAR(v.igm_date,'dd-MM-yyyy HH24:MI'),' ')) LIKE ?4 "+ 
			" AND NVL(v.rotation_number,'-99999') LIKE ?5 "+ 
			" AND UPPER(NVL(TO_CHAR(v.rotation_date,'dd-MM-yyyy HH24:MI'),' ')) LIKE ?6"+ 
			" AND UPPER(NVL(v.service_category,' ')) LIKE ?7 "+
			" AND UPPER(NVL(v.currency_code,' ')) LIKE ?8 "+ 
			" AND UPPER(NVL(DECODE(v.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?9 "+
			" ORDER BY vesselInfoViewEBean.vessel_no DESC ";
			*/
			
			String sql = 
			"SELECT\n" +
			"P.REQVAC_DOCUMENT_NUMBER,TO_CHAR(P.REQVAC_AMENDMENT_NUMBER),P.STATUS_FLAG,\n" + 
			"V.VESSEL_NO,V.VESSEL_NAME,P.PCS_REF_NO_OF_CALINF,P.VCN,TO_CHAR(P.IGM_NO), TO_CHAR(P.IGM_DATE,'DD-MM-YYYY') IGM_DATE,TO_CHAR(P.ROTATION_NUMBER),\n" + 
			"TO_CHAR(P.ROTATION_DATE,'DD-MM-YYYY') ROTATION_DATE,P.SERVICE_CATEGORY,P.CURRENCY_CODE,\n" + 
			"DECODE(P.STATUS_FLAG,'D','DRAFT','SUBMIT') STATUS_DESC,P.PAYMENT_MODE\n" + 
			"FROM PO_TH_REQVAC_PCS P, VS_VSINFO_VW V\n" + 
			"WHERE\n" + 
			"P.VCN=V.CALINV_VCN(+)\n" + 		///modified As per UAT Observation on 07.07.2013,at Tuticorin.
			"AND UPPER(NVL(V.VESSEL_NO,' ')) LIKE ?1\n" + 
			"AND UPPER(NVL(V.VESSEL_NAME,' ')) LIKE ?2\n" + 
			"AND UPPER(NVL(P.PCS_REF_NO_OF_CALINF,' ')) LIKE ?3\n" + 
			"AND UPPER(NVL(P.VCN,' ')) LIKE ?4\n"+
			"AND NVL(P.ZONE_ID,'ZONE/1') = ?5\n" + 
			"ORDER BY V.VESSEL_NO DESC";
			
			//String[] params = new String[]{pcsRefNoCalinf,vesselName,igmNo,igmDate,rotationNo,rotationDate,serviceCat,curencyCd,status,ob[ob.length-2],ob[ob.length-1]};
			String[] params = new String[]{vessel_no,vesselName,pcsRefNoCalinf,vcn,zone,ob[ob.length-2],ob[ob.length-1]};
			//Object[] ret = ModelUtil.getEQLRangeQuery(em, q, params);

			System.out.println(sql);
			
			Object[] ret = ModelUtil.getNativeRangeQuery(em, sql, params);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>)ret[0];
			ArrayList<Object> newList=new ArrayList<Object>();
			for(int i=0;i<resultList.size();i++)
			{
				Object[] result=(Object[]) resultList.get(i);
				VesselAssesmentOfChargeHdrEBean bean = new VesselAssesmentOfChargeHdrEBean();
				bean.setReqvac_document_number((String)result[0]);
				bean.setReqvac_amendment_number((String)result[1]);
				bean.setStatus_flag((String)result[2]);
				bean.setVessel_no((String)result[3]);
				bean.setVessel_name((String)result[4]);
				bean.setPcs_ref_no_of_calinf((String)result[5]);
				bean.setVcn((String)result[6]);
				bean.setIgm_no((String)result[7]);
				if(result[8]!=null)
				bean.setIgm_date_s((String)result[8]);
				bean.setRotation_number((String)result[9]);
				if(result[10]!=null)
				bean.setRotation_date_s((String)result[10]);
				bean.setService_category((String)result[11]);
				bean.setCurrency_code((String)result[12]);
				bean.setStatusDesc((String)result[13]);
				bean.setPayment_mode((String)result[14]);
				newList.add(bean);
			}
			newList.add(ret[1]);
			return newList;			
   		}
	//Priyanka added as per instruction of suvashis da:starts   	
   	/*********************************************************************
	*
	* Method Name:			populateAgent
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object populateAgent(Object obj) {
	
		String q=  " select a.PARTY_CD, "+
				" (Select b.AGENT_NM from PO_MH_AGENT b where b.PARTY_CD = a.PARTY_CD ) as AGENT, "+
				" (Select b.PCS_PARTY_CD from PO_MH_AGENT b where b.PARTY_CD = a.PARTY_CD ) as PCS_PARTY_CD  "+ 
				" from VS_VSINFO_VW a "+
				" where a.CALINV_VCN = ?1 ";
		
			Query query = em.createNativeQuery(q);
			query.setParameter(1, obj.toString());
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			ArrayList<VesselAssesmentOfChargeHdrEBean> list = new ArrayList<VesselAssesmentOfChargeHdrEBean>();
			
			for(int i=0;i<holder.size();i++){
				Object[] ob=(Object[]) holder.get(i);
				VesselAssesmentOfChargeHdrEBean hdrEBean = new VesselAssesmentOfChargeHdrEBean();
				if(ob[0] != null)
					hdrEBean.setAgency_code(ob[0].toString());
				if(ob[1] != null)
					hdrEBean.setAgentNm(ob[1].toString());
				if(ob[2] != null)
					hdrEBean.setPcsPartyCode(ob[2].toString());
				else
					hdrEBean.setPcsPartyCode(" ");
				
			    list.add(hdrEBean);
			}
			
			return list;
		}
	//Priyanka added as per instruction of suvashis da:ends
	
  	/*********************************************************************
	*
	* Method Name:			populateService
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/
	@Override
	public Object populateService(Object ob)
	{
		String vcn=(String)ob;
		String q="Select a.GRT_MT, ceil((a.EXPECTED_DEPARTURE_DATE - a.EXPECTED_ARRIVAL_DATE) * 24)  from VS_VSINFO_VW a where a.CALINV_VCN =?1  ";
		
			Query query = em.createNativeQuery(q);
			query.setParameter(1, vcn);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		    return holder;
		
	}
	
}
