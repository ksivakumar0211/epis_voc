package model.portOperation.transaction.licenseApplication;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeHdrEBean;
import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeHdrPK;
import model.portOperation.master.permitType.PermitTypeEBean;
import model.portOperation.transaction.calinf.CALINFDetailEBean;
import model.portOperation.transaction.calinf.CALINFDetailPk;
import model.portOperation.transaction.calinf.CALINFDetailSTEBean;
import model.portOperation.transaction.calinf.CALINFHeaderEBean;
import model.portOperation.transaction.calinf.CALINFHeaderPk;
import model.portOperation.transaction.calinf.CALINFHeaderSTEBean;
import model.portOperation.transaction.calinf.VoyageRegistration;
import model.portOperation.transaction.calinf.VoyageRegistration.DocumentDetails.VoyageDetails;
import model.portOperation.transaction.calinf.VoyageRegistration.DocumentDetails.VoyageDetails.CargoSummary;
import model.portOperation.transaction.calinf.VoyageRegistration.DocumentDetails.VoyageDetails.CargoSummary.CargoDetails;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class LicenseApplicationSBean
 */
@Stateless
public class LicenseApplicationSBean implements LicenseApplicationSBeanRemote, LicenseApplicationSBeanLocal {

	@PersistenceContext 	
	EntityManager em;
	
	/**
     * Default constructor. 
     */
    public LicenseApplicationSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		LicenseApplicationEBean headerEBean = new LicenseApplicationEBean();
		String[] pkValArry=(String[])obj;			
		headerEBean = em.find(LicenseApplicationEBean.class,new LicenseApplicationPK(pkValArry[0],pkValArry[1]));

		//ModelUtil.loadData(headerEBean.getVesselDetailLstEBean());			
		//ModelUtil.loadData(headerEBean.getRouteDetailLstEBean());
		
		//CALINV vcn			
//		Query query = em
//				.createQuery("SELECT vs "
//						 +"FROM  CALINVEBean ca,VesselProfileEBean vs "
//		                 //+"WHERE NVL( p.del_flag=?1 )!=?2 "
//		                 +"WHERE ca.calinf_closure =?1 "
//						 +"AND ca.imo_number = vs.imo_number ");
//					
//		query.setParameter(1, "N");
//				
//		//Query qu=em.createQuery(query1);
//		//query1.setParameter(1, calinfHeaderEBean.getParty_code());
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> hl= (ArrayList<Object>) query.getResultList();
//		
//		if(hl != null && !hl.isEmpty())
//			headerEBean.setVslName(hl.get(0).toString());
		
		
		
		
		return headerEBean ;
	}		
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM LicenseApplicationEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	   	   	 
		try {								       
			
			//userTransaction.begin();
			LicenseApplicationEBean headerEBean = (LicenseApplicationEBean) obj;		
			
			String licenseDocNo = ModelUtil.getMaxValPK("PO_TH_LICENSE_TR","LICENSE_DOCUMENT_NUMBER","LDN/",10);
//			String calinfDocNo = ModelUtil.getKeyGenXML("CALINF","10","0");
				
		    
		       		       
			headerEBean.setLicense_document_number(licenseDocNo);		       		       
		    headerEBean.setLicense_amendment_number("0");
		    headerEBean.setApproval_rejection_flag("N");
		    if(headerEBean.getConcession_flag().equalsIgnoreCase("Y"))
		    	headerEBean.setConcession_flag("Y");
		    else
		    	headerEBean.setConcession_flag("N");
		    
		    headerEBean.setSurrender_flag("N");
		    headerEBean.setTermination_flag("N");
		       		       
			
			/*@SuppressWarnings("rawtypes")
			ArrayList calinfApplicationList = (ArrayList)calinfHeaderEBean.getCalinfDetailEBean();
			
			//Records of Detail Tab will be inserted into DB
			if(calinfApplicationList != null){
				
				for(int i = 0; calinfApplicationList != null && i < calinfApplicationList.size();i++)
				{
					CALINFDetailEBean calinfDetailEBean = (CALINFDetailEBean)calinfApplicationList.get(i);
					String serialno = Integer.toString(i+1);
					calinfDetailEBean.setCalinf_dtl_srl_no(serialno);
					calinfDetailEBean.setCalinf_document_number(calinfHeaderEBean.getCalinf_document_number());
					calinfDetailEBean.setCalinf_amendment_number(calinfHeaderEBean.getCalinf_amendment_number());
					calinfDetailEBean.setCreated_by(calinfHeaderEBean.getCreated_by());
					calinfDetailEBean.setCreated_on(calinfHeaderEBean.getCreated_on());
					calinfDetailEBean.setRecord_type(calinfHeaderEBean.getRecord_type());								
					System.out.println("HEADER DOCUMENT NO. ======> "+calinfDetailEBean);		
				}
			
			}*/
			
			em.persist(headerEBean);
			em.flush();
			//userTransaction.commit();
			
			return new String[] { "success",headerEBean.getLicense_document_number() };
			
		} catch (Exception e) {	
			
//			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			return new String[] { "err", eMsg};
			
		} //end of try-catch block.   
		
	}
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePermitDescription(Object ob){
		
		LicenseApplicationEBean obj = (LicenseApplicationEBean)ob;
		
		Query query = em
				.createQuery(" SELECT l FROM LicenseApplicationEBean l "
						+ " WHERE UPPER(l.application_number) =?1 ");
		
		query.setParameter(1, obj.getApplication_number().toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size()>0){
			return true;
		}else return false;
		
	}
    
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		LicenseApplicationEBean headerEBean = (LicenseApplicationEBean) obj;
		
		try{	
			
			//userTransaction.begin();
			
			String license_doc_no  = headerEBean.getLicense_document_number();
			String license_amend_no = headerEBean.getLicense_amendment_number();
			headerEBean.setApproval_rejection_flag("N");
			//headerEBean.setCalinf_amendment_number("0");
			
			/*if(headerEBean.getConcession_flag().equalsIgnoreCase("Y"))
		    	headerEBean.setConcession_flag("Y");
		    else
		    	headerEBean.setConcession_flag("N");*/
			
			headerEBean.setSurrender_flag("N");
		    headerEBean.setTermination_flag("N");
		    
//		    if(headerEBean.getRecord_type() == null || headerEBean.getRecord_type() != "F")
//			{
//		    	headerEBean.setRecord_type("F");
//			}			
			
			
			/*@SuppressWarnings("rawtypes")
			ArrayList calinfApplicationList = (ArrayList)headerEBean.getCalinfDetailEBean();
			if(calinfApplicationList != null)
			{
				int maxCalinfSrlNo = getMaxCalinfSrlNo(calinf_doc_no,calinf_amend_no);
			
				for(int ctr = 0;calinfApplicationList !=null && ctr < calinfApplicationList.size();ctr++)
				{					
					CALINFDetailEBean calinfDetailEBean = (CALINFDetailEBean)calinfApplicationList.get(ctr);
					
					if(calinfDetailEBean.getCalinf_document_number() == null || calinfDetailEBean.getCalinf_document_number().equals("")
							&& calinfDetailEBean.getCalinf_amendment_number() == null || calinfDetailEBean.getCalinf_amendment_number().equals(""))
					{					
						calinfDetailEBean.setCalinf_document_number(calinf_doc_no);
						calinfDetailEBean.setCalinf_amendment_number(calinf_amend_no);				
						calinfDetailEBean.setCalinf_dtl_srl_no(Integer.toString((++maxCalinfSrlNo)));
					}	
						calinfDetailEBean.setRecord_type(headerEBean.getRecord_type());
						calinfDetailEBean.setCreated_by(headerEBean.getCreated_by());
						calinfDetailEBean.setCreated_on(headerEBean.getCreated_on());
					
				}	// end of for loop.
			}	// end of if block.*/
			
					
			em.merge(headerEBean);
			em.flush();
			//userTransaction.commit();
			
			return new String[] { "success", license_doc_no, license_amend_no };
		} catch (Exception e) {

//			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			return new String[] { "err", eMsg};
			
		}	//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			getMaxCalinfSrlNo
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Calinf Srl. No. as PK depending on Detail.
	*
	********************************************************************/	
	
    private int getMaxCalinfSrlNo(String calinf_document_number,String calinf_amendment_number)
    {
    	Query query = em
		.createQuery("SELECT max(c.calinf_dtl_srl_no) "
				+ " FROM CALINFDetailEBean c WHERE c.calinf_document_number LIKE ?1 "
				+ " AND c.calinf_amendment_number LIKE ?2");
		
    	query.setParameter(1, calinf_document_number);
		query.setParameter(2, calinf_amendment_number);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		if(resultList.get(0) == null)
		{
			return (0);
		}
		else
		{
			return Integer.parseInt((String) resultList.get(0));
		}
    }
	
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
	* Method Name:			delete
	* Date of Creation:		08-MAY-2012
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
			//userTransaction.begin();
			if(((String[])obj).length == 2)
			{
				LicenseApplicationEBean headerEBean = em.find(LicenseApplicationEBean.class, new LicenseApplicationPK(
													((String[])obj)[0],((String[])obj)[1])
													);
				if(headerEBean != null)
				{
				  em.remove(headerEBean);
				  em.flush();
				  //userTransaction.commit();
				}
			}
//			else if(((String[])obj).length == 4)
//			{
//				String detailBeanName = ((String[])obj)[3];
//								
//				if(detailBeanName.equals("CALINFDetailEBean"))
//				{
//					CALINFDetailEBean calinfDetailEBean = em.find(CALINFDetailEBean.class,new CALINFDetailPk(
//	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2])
//		                                            );
//	  				if(calinfDetailEBean != null)
//	  				{
//	  					em.remove(calinfDetailEBean);
//	  					//em.flush();
//	  					//userTransaction.commit();
//	  				}
//				}
//					
//			}	// end of outer most if-else block.
			
			return new String[] { "success"};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
	
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
	    }
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateIMONumberLookUp
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
		@Override
		public Object populateLicenseCategoryLookUp(Object obj) {
			
//			Query query = em
//			.createQuery("SELECT v "
//						 +"FROM  LicenseCategoryViewEBean v ");
//	                     //+"WHERE v.rejection_reason is not null  ");
			
			String queryStr = this.getQuery("64", "EQL");
			
			queryStr = queryStr + " WHERE l.active_flag = ?1";
			
			Query query = em.createQuery(queryStr);
			query.setParameter(1, "Y");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			return resultList;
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
	public Object populateLicenseTypeLookup(Object obj) {
		
//		Query query = em
//				.createQuery("SELECT a "
//						+"FROM  LicenseTypeViewEBean a ");
						//+"WHERE a.del_flag=?1 "
						//+"order by a.cmb_srl_no");
		
		//query.setParameter(1, "N");		
		
		String queryStr = this.getQuery("63", "EQL");
		queryStr = queryStr + " WHERE t.active_flag = ?1";
		
		Query query = em.createQuery(queryStr);
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();
		
		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateAgentCodeLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIDProofLookUp(Object obj) {
		
//		Query query = em
//				.createQuery("SELECT a "
//					+"FROM  LocationViewEBean a ");
                    //+"WHERE a.del_flag=?1 "
					//+"order by a.cmb_srl_no");
		
		//query.setParameter(1, "N");
		
		String queryStr = this.getQuery("60", "EQL");
		queryStr = queryStr + " WHERE i.active_flag = ?1";
		
		Query query = em.createQuery(queryStr);
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();	
		
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateMLOCodeLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePartyLookUp(Object obj) {
		
//		Query query = em
//				.createQuery("SELECT a "
//						+"FROM  PartyView1EBean a ");
	                    //+"WHERE a.del_flag=?1 "
						//+"order by a.cmb_srl_no");
			
			//query.setParameter(1, "N");	
		String queryStr = this.getQuery("59", "EQL");
		queryStr = queryStr + " WHERE p.active_flag = ?1";
		
		Query query = em.createQuery(queryStr);
		query.setParameter(1, "Y");
		
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();			
		
			return resultList;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePortLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLicenseAreaLookUp(Object obj) {
		
//		Query query = em
//		.createQuery("SELECT p "
//					+"FROM  PermitAreaView1EBean p ");
					//+"WHERE p.del_flag=?1 order by p.cmb_srl_no");
		
		//query.setParameter(1, "N");		
		
		String queryStr = this.getQuery("62", "EQL");
		queryStr = queryStr + " WHERE p.active_flag = ?1";
		
		Query query = em.createQuery(queryStr);
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();
				
		return resultList;
		
	}

	/*********************************************************************
	*
	* Method Name:			populatePortLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateOperationLookUp(Object obj) {
		
//		Query query = em
//		.createQuery("SELECT p "
//					+"FROM  OperationModeViewEBean p ");
					//+"WHERE p.del_flag=?1 order by p.cmb_srl_no");
		
		//query.setParameter(1, "N");		

		String queryStr = this.getQuery("61", "EQL");
		queryStr = queryStr + " WHERE o.active_flag = ?1";
		
		Query query = em.createQuery(queryStr);
		query.setParameter(1, "Y");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
				
		return resultList;
		
	}

	
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		08-JUN-2012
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
			CALINFHeaderEBean header=(CALINFHeaderEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			//Registry Tonnage
			if(header.getXmlPathFileName()!=null){
				try {
					//serverPath = 
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","#");
					
				} catch (Exception e) {
					e.printStackTrace();
					//throw e;
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
				System.out.println(header.getXmlPathFileName());
			}
			String fileName=key+"#"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+"CALINF_9977.xml";
			//String xmlFilePath=path+fileName;
			
			//String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			//String xsdFilePath=xsdPath+"CALINF-VoyageRegistration.xsd";
			
			//XMLParsingUtility xml = new XMLParsingUtility();
			XmlParser xml = new XmlParser();
			Object obj = xml.parse(xmlFilePath,VoyageRegistration.class);
			//VoyageRegistration vr=(VoyageRegistration)xml.parse(xmlFilePath,VoyageRegistration.class);
			VoyageRegistration vr=(VoyageRegistration) obj;
			
			
			
//			DocHedr docHeader=(DocHedr) vr.getDocumentHeader();
//			DocRef ref=(DocRef) docHeader.getDocumentReference();
//			DocExDtl exchange=(DocExDtl) docHeader.getDocumentExchangeDetails();
//			
//			DocDetail docDtl=(DocDetail) vr.getDocumentDetails();
//			VoyageDtl voyge = (VoyageDtl)docDtl.getVoyageDetails();
//			CargoSum cargSum = (CargoSum)voyge.getCargoSummary();
//			
//			DocSummary docSum=(DocSummary) vr.getDocumentSummary();
			
						
			CALINFHeaderSTEBean headerSt=new CALINFHeaderSTEBean();
			ArrayList<CALINFDetailSTEBean> cargoDetailList=new ArrayList<CALINFDetailSTEBean>();
			
			VoyageRegistration.DocumentHeader docHdr = (VoyageRegistration.DocumentHeader) vr.getDocumentHeader();
			//VoyageDetails voyge = new VoyageDetails();	
			VoyageRegistration.DocumentDetails docDtl = (VoyageRegistration.DocumentDetails) vr.getDocumentDetails();
				VoyageDetails voyge = (VoyageDetails)docDtl.getVoyageDetails();
					CargoSummary cargSum = (CargoSummary)voyge.getCargoSummary();			
					//CargoDetails cargoDtlLst=(CargoDetails) cargSum.getCargoDetails();
					List<CargoDetails> cargoDtlLst= (ArrayList<CargoDetails>) cargSum.getCargoDetails();
					
			VoyageRegistration.DocumentSummary docSum = (VoyageRegistration.DocumentSummary)vr.getDocumentSummary();
			//List<VoyageRegistration.DocumentDetails.VoyageDetails.CargoSummary.CargoDetails> cargoDtlLst
			//List<CargoDetails> cargoDtlLst= (ArrayList<CargoDetails>) cargSum.getCargoDetails();
						
			
//			String pk = ModelUtil.getMaxValPK("PO_TH_CALINF_PCS_ST","CALINF_DOCUMENT_NUMBER", "CAF/", 10);
//			String pk = ModelUtil.getKeyGenXML("CALINF","10","0");
			headerSt.setCalinf_document_number("PCS");
			headerSt.setCalinf_amendment_number("0");
			headerSt.setStatus_flag("S");
			
			headerSt.setRecord_type(voyge.getRecordType());
			headerSt.setVoyage_number(voyge.getVoyageNumber());
			headerSt.setImo_number(String.valueOf(voyge.getIMONumber()));
			//headerSt.setVessel_type(((Short)voyge.getTypeOfVessel()).toString());
			headerSt.setVessel_type(String.valueOf(voyge.getTypeOfVessel()));
			headerSt.setCall_sign(voyge.getCallSign());
			headerSt.setAgent_code(voyge.getSACode());
			headerSt.setLine_mlo_code(voyge.getLineCode());
			headerSt.setTerminal_dock_code(voyge.getDockORTOCode());
			headerSt.setPort_code(voyge.getPortcode());
			headerSt.setExpected_arrival_date_s(voyge.getEDTA());
			headerSt.setExpected_departure_date_s(voyge.getEDTD());
			headerSt.setDeparture_port(voyge.getOriginalPortOfDep());
			headerSt.setLast_port(voyge.getLastPortOfCall());
			headerSt.setExpected_draft(String.valueOf(voyge.getExpectedDraftInMeter()));
			//headerSt.setPurpose_of_visit(String.valueOf(voyge.getPurposeOfvisit()));
			//headerSt.setPurpose_of_visit(((Float)voyge.getPurposeOfvisit()).toString());
			headerSt.setPurpose_of_visit(voyge.getPurposeOfvisit());
			headerSt.setVoyage_type(voyge.getVoyageType());
			headerSt.setShip_operation_type(voyge.getOperationType());
			headerSt.setStatus_foreign_coastal(voyge.getStatus());
			headerSt.setBallast_cargo_bc(voyge.getBallastWithCargo());
			headerSt.setBerthing(((Byte)voyge.getBerthing()).toString());
			headerSt.setBerth_type(voyge.getBerthType());
			headerSt.setDumb_vsl_barge_tug(voyge.getDumbVesselBargeTug());
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
						
			int i = 1;
			//for(int i=0;i<cargoDtlLst.;i++)
			for(CargoDetails cargo : cargoDtlLst  )
			{
				//CargoDetailsPojo cargo=(CargoDetailsPojo) cargoDtlLst[i];
				CALINFDetailSTEBean detail=new CALINFDetailSTEBean();
								
				detail.setRecord_type(cargo.getRecordType());
				//detail.setCargo_type(((Byte)cargo.getTypeOfCargo()).toString());				
				detail.setCargo_type(cargo.getTypeOfCargo());
				//pk
				detail.setCalinf_document_number(headerSt.getCalinf_document_number());
				detail.setCalinf_amendment_number(headerSt.getCalinf_amendment_number());
				detail.setCalinf_dtl_srl_no(Integer.toString(i++));
				//pk
				detail.setCreated_by(headerSt.getCreated_by());
				detail.setCreated_on(headerSt.getCreated_on());
				
				cargoDetailList.add(detail);
			}
			
//			CALINFDetailSTEBean detail=new CALINFDetailSTEBean();
//			
//			detail.setRecord_type(cargoDtlLst.getRecordType());
//			//detail.setCargo_type(((Byte)cargo.getTypeOfCargo()).toString());				
//			detail.setCargo_type(cargoDtlLst.getTypeOfCargo());
//			//pk
//			detail.setCalinf_document_number(headerSt.getCalinf_document_number());
//			detail.setCalinf_amendment_number(headerSt.getCalinf_amendment_number());
//			detail.setCalinf_dtl_srl_no(Integer.toString(0));
//			//pk
//			cargoDetailList.add(detail);
			
			if(cargoDetailList.size() > 0)
				headerSt.setCalinfDetailEBean(cargoDetailList);
			
			em.persist(headerSt);
			//em.flush();
			return new String[] {"success", headerSt.getCalinf_document_number()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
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
		
		String applicationNO = (String)ob[0];
		String applicationDate = (String)ob[1];	
		String applicantName = (String)ob[2];
		String licenseCat = (String)ob[3];
		String licenseType = (String)ob[4];
		String party = (String)ob[5];	
		String permitArea = (String)ob[6];
		String operation = (String)ob[7];
		String validFrom = (String)ob[8];
		String validTo = (String)ob[9];	
		String statusFlag = (String)ob[10];
		
		applicationNO  = "%" + (String)ob[0].toUpperCase() + "%";
		applicationDate  = "%" + (String)ob[1].toUpperCase() + "%";
		applicantName  = "%" + (String)ob[2].toUpperCase() + "%";
		licenseCat  = "%" + (String)ob[3].toUpperCase() + "%";
		licenseType  = "%" + (String)ob[4].toUpperCase() + "%";
		party = "%" + (String)ob[5].toUpperCase() + "%";
		permitArea  = "%" + (String)ob[6].toUpperCase() + "%";
		operation  = "%" + (String)ob[7].toUpperCase() + "%";
		validFrom  = "%" + (String)ob[8].toUpperCase() + "%";
		validTo  = "%" + (String)ob[9].toUpperCase() + "%";
		statusFlag = "%" + (String)ob[10].toUpperCase() + "%";
				
		Query query = null;
		
//		String 	q = ("SELECT l.application_number, l.application_date, l.applicant_name, a.license_category, " +
//				" b.license_type, p.agent_nm, c.location_name, l.valid_from, l.valid_till, l.status_flag  " +
//				" FROM LicenseApplicationEBean l, LicenseCategoryViewEBean a, " +
//				" LicenseTypeViewEBean b, PartyView1EBean p, PermitAreaView1EBean m, LocationViewEBean c " +
//				" WHERE l.license_category=a.license_category_cd AND l.license_type_id=b.license_type_id AND " +
//				" l.party_code=p.party_cd AND l.license_area_id=m.permit_area_id AND l.operation_code=c.location_cd "+	
//				" AND UPPER(NVL(l.application_number,' ')) LIKE ?1 "+
//				" AND UPPER(NVL(TO_CHAR(l.application_date,'dd-MM-yyyy'),' ')) LIKE ?2 "+ 
//				" AND UPPER(NVL(l.applicant_name,' ')) LIKE ?3 "+	
//				" AND UPPER(NVL(a.license_category,' ')) LIKE ?4 "+					 				 
//				 " AND UPPER(NVL(b.license_type,' ')) LIKE ?5 "+ 
//				 " AND UPPER(NVL(p.agent_nm,' ')) LIKE ?6 "+				 
//				" AND UPPER(NVL(m.permit_area,' ')) LIKE ?7 "+	
//				" AND UPPER(NVL(c.location_name,' ')) LIKE ?8 "+	
//				" AND UPPER(NVL(TO_CHAR(l.valid_from,'dd-MM-yyyy'),' ')) LIKE ?9 "+ 
//				" AND UPPER(NVL(TO_CHAR(l.valid_till,'dd-MM-yyyy'),' ')) LIKE ?10" + 				
//				 //" AND UPPER(NVL(DECODE(v.service_category,'I','Import','E','Export','B','Both','T','Transshipment'),' ')) LIKE ?7 "+
//				 " AND UPPER(NVL(DECODE(l.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?11 "+
//				 //" AND c.created_by=?8 AND c.zone_id=?9 "+
//				 " ORDER BY l.created_on DESC ");
		
		String q = this.getQuery("58", "EQL");
		
		q = q	+	" WHERE UPPER(NVL(l.application_number,' ')) LIKE ?1 "+
				" AND UPPER(NVL(TO_CHAR(l.application_date,'dd-MM-yyyy'),' ')) LIKE ?2 "+ 
				" AND UPPER(NVL(l.applicant_name,' ')) LIKE ?3 "+	
				" AND UPPER(NVL(l.license_category,' ')) LIKE ?4 "+					 				 
				 " AND UPPER(NVL(l.license_type,' ')) LIKE ?5 "+ 
				 " AND UPPER(NVL(l.party,' ')) LIKE ?6 "+				 
				" AND UPPER(NVL(l.license_area_id,' ')) LIKE ?7 "+	
				" AND UPPER(NVL(l.operation,' ')) LIKE ?8 "+	
				" AND UPPER(NVL(TO_CHAR(l.valid_from,'dd-MM-yyyy'),' ')) LIKE ?9 "+ 
				" AND UPPER(NVL(TO_CHAR(l.valid_till,'dd-MM-yyyy'),' ')) LIKE ?10" + 
				 " AND UPPER(NVL(DECODE(l.status_flag,'D','Draft','S','Submit','A','Approved'),' ')) LIKE ?11 " ;
				 
			
			query = em.createQuery(q);	
			
			query.setParameter(1, applicationNO);
			query.setParameter(2, applicationDate);
			query.setParameter(3, applicantName);
			query.setParameter(4, licenseCat);
			query.setParameter(5, licenseType);
			query.setParameter(6, party);
			query.setParameter(7, permitArea);
			query.setParameter(8, operation);
			query.setParameter(9, validFrom);
			query.setParameter(10, validTo);
			query.setParameter(11, statusFlag);
			/*query.setParameter(8, user);
			query.setParameter(9, zone);*/

			
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		/*ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			LicenseApplicationEBean header = new LicenseApplicationEBean();
			
			header.setApplication_number(result[0].toString());
			header.setApplication_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
			header.setApplicant_name(result[2].toString());
			header.setLicenseCategory(result[3].toString());
			header.setLicenseTypeId(result[4].toString());			
			header.setAgentName(result[5].toString());
			header.setPermitArea(result[6].toString());	
			header.setLocationName2(result[7].toString());
			header.setValid_from_s(ModelUtil.dateYYYYToString((Date)result[8]));
			header.setValid_till_s(ModelUtil.dateYYYYToString((Date)result[9]));
			header.setStatusDesc(result[10].toString());
						
			if(header.getStatusDesc().equalsIgnoreCase("D"))
				header.setStatusDesc("Draft");
			else if(header.getStatusDesc().equalsIgnoreCase("S"))
				header.setStatusDesc("Submit");
				
			newList.add(header);
		}
		
		return newList;*/
		return resultList;
		
   		}
   	
   	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getQuery(String queryID,String type)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String query = null;
		try {
			cs = conn.prepareCall("{? = call PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, queryID);
			cs.setString(3, type);		
			cs.execute();
			query = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return query;
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		07-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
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
}
