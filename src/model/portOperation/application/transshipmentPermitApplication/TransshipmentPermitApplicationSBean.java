package model.portOperation.application.transshipmentPermitApplication;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.hibernate.dialect.function.ConvertFunction;

import model.portOperation.application.stowagePlan.StowagePlanHdrPK;
import model.portOperation.application.transshipmentPermitApplication.CHPOI13Payload.Manifest.Trans;
import model.portOperation.application.transshipmentPermitApplication.TransshipmentPermitApplicationEBean;
import model.portOperation.application.transshipmentPermitApplication.TransshipmentPermitApplicationSTEBean;

import model.portOperation.application.transshipmentPermitApplication.TransshipmentPermitApplicationPK;
import model.portOperation.application.vesselAssesmentOfCharge.ReqAsstOfVesselCharges;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class TransshipmentPermitApplicationSBean
 */
@Stateless
public class TransshipmentPermitApplicationSBean implements TransshipmentPermitApplicationSBeanRemote, TransshipmentPermitApplicationSBeanLocal
{


	/**
	 * Default constructor.
	 */
	@PersistenceContext
	EntityManager em;

	public TransshipmentPermitApplicationSBean() {
		// TODO Auto-generated constructor stub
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

		TransshipmentPermitApplicationEBean transPermitApplicatonEBean = (TransshipmentPermitApplicationEBean) obj;

		try {
			
			String docNumber = ModelUtil.getMaxValPK("PO_T_CHPOI13_PERMIT_PCS","CHPOI13_DOCUMENT_NUMBER","TPA/",10);
			//String amndNumber = ModelUtil.getMaxValPK("PO_T_CHPOI13_PERMIT_PCS","CHPOI13_AMENDMENT_NUMBER","", 3);
			
			transPermitApplicatonEBean.setChpoi13_document_number(docNumber);
			transPermitApplicatonEBean.setChpoi13_amendment_number("0");
			transPermitApplicatonEBean.setMessage_type("F");
			transPermitApplicatonEBean.setChpoi13_closure("N");
			transPermitApplicatonEBean.setChpoi13_activity("N");
			
			
			
			em.persist(transPermitApplicatonEBean);
			em.flush();
			return new String[] { "success",
					//transPermitApplicatonEBean.getChpoi13_amendment_number() };
					transPermitApplicatonEBean.getChpoi13_document_number() };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}
	 	
	
	 /*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 11-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To edit a
	 * record in DataBase.
	 * 
	 ********************************************************************/

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		TransshipmentPermitApplicationEBean transPerApplicationEBean = (TransshipmentPermitApplicationEBean) obj;

		 try{
				
		 if(transPerApplicationEBean.getMessage_type() == null || transPerApplicationEBean.getMessage_type().equals("") || transPerApplicationEBean.getMessage_type() !="F") 
				 {
			 		transPerApplicationEBean.setMessage_type("F");			 		
			 	
				 }	
		 transPerApplicationEBean.setMessage_type("F");
		 	transPerApplicationEBean.setChpoi13_closure("N");
	 		transPerApplicationEBean.setChpoi13_activity("N");
		 
		 em.merge(transPerApplicationEBean);
		 em.flush();

		 return new String[] { "success", transPerApplicationEBean.getChpoi13_document_number()};
		 } catch (Exception e) {
		 e.printStackTrace();
		 return new String[] { "err", e.getMessage() };
		 }
		// }//end of try-catch block.

		// }
	
	}
	
	/*********************************************************************
	*
	* Method Name:			Upload
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
	*
	********************************************************************/	
	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			TransshipmentPermitApplicationEBean header=(TransshipmentPermitApplicationEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			
			if(header.getXmlPathFileName()!=null){
				try {
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","_");
					
				} catch (Exception e) {
					e.printStackTrace();
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
			}
			String fileName=key+"_"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+fileName;
			
//			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
//			String xsdFilePath=xsdPath+"CHPOI13.xsd";
			
			//XMLParsingUtility xml = new XMLParsingUtility();
			//Object obj = xml.parse(xmlFilePath,xsdFilePath,CHPOI13Payload.class);
			XmlParser xml = new XmlParser();
			Object obj = xml.parse(xmlFilePath,CHPOI13Payload.class);
			
			CHPOI13Payload chpoi=(CHPOI13Payload) obj;
						
		
		//Document Class
			CHPOI13Payload.DocumentHeader docHeader=(CHPOI13Payload.DocumentHeader) chpoi.getDocumentHeader();
			
			CHPOI13Payload.Manifest manf=(CHPOI13Payload.Manifest) chpoi.getManifest();
			Trans trn=(Trans) manf.getTrans();
			
			TransshipmentPermitApplicationSTEBean headerSt=new TransshipmentPermitApplicationSTEBean();
			
			//String amndNumber = ModelUtil.getMaxValPK("PO_T_CHPOI13_PERMIT_PCS","CHPOI13_AMENDMENT_NUMBER","", 3);
			headerSt.setChpoi13_amendment_number("0");			
			headerSt.setChpoi13_document_number("PCS");
			headerSt.setStatus_flag("S");
			
						
			headerSt.setSender_qualifier(docHeader.getSenderIdQualifier());
			headerSt.setSender_id(docHeader.getSenderId());
			headerSt.setReceiver_id(docHeader.getReceiverId());
			headerSt.setReceiver_id_qualifier(docHeader.getReceiverIdQualifier());
			headerSt.setVersion_number(docHeader.getVersionNumber());
			headerSt.setTest_production_flag(docHeader.getTestProductionFlag());
			headerSt.setControl_number(docHeader.getControlNumber());
			headerSt.setSent_date(docHeader.getSentDate());						
			headerSt.setChpoi13_common_ref_number(docHeader.getPCSCommonRefNumber());
			headerSt.setMessage_id(docHeader.getMessageId());
			headerSt.setSent_time(docHeader.getSentTime());
			
			
			headerSt.setMessage_type(trn.getMessageType());
			headerSt.setCustom_house_code(trn.getCustomsHouseCode());
			headerSt.setSmtp_no(((Integer)trn.getSMTPNo()).toString());
			headerSt.setSmtp_date_s(trn.getSMTPDate());
			headerSt.setIgm_date_s(trn.getIGMDate());
			headerSt.setIgm_no(((Integer)trn.getIGMNo()).toString());
			headerSt.setDestination_code(trn.getDestinationCode());
			headerSt.setCarrier_code(trn.getCarrierCode());
			headerSt.setBond_no(trn.getBondNo());
			//headerSt.setLine_no(trn.getLineNumber());
			headerSt.setLine_no(((Short)trn.getLineNumber()).toString());
			headerSt.setSub_line_no(((Short)trn.getSubLineNumber()).toString());
			headerSt.setConsignee_name(trn.getConsigneeName());
			headerSt.setCargo_description(trn.getCargoDesc());
			headerSt.setContainer_no(trn.getContainerNo());
			headerSt.setContainer_type(trn.getContainerType());
			headerSt.setSeal_no(trn.getSealNo());
			headerSt.setNo_of_packages(((Long)trn.getNoofPackages()).toString());
			headerSt.setUnit_of_packages(trn.getUnitofPackages());
			//headerSt.setGross_qty_vol(trn.getGrossQtyVolume());
			headerSt.setGross_qty_vol(((Double)trn.getGrossQtyVolume()).toString());
			headerSt.setUnit_of_qty(trn.getUnitofQty());
			headerSt.setTerminal_op_code(trn.getTerminalOperatorCode());
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			headerSt.setZone_id(header.getZone_id());
			
			em.persist(headerSt);
			em.flush();
			return new String[] {"success", "PCS"};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
  
		

	/*********************************************************************
	 * 
	 * Method Name: delete Date of Creation: 11-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To delete
	 * a record from DataBase.
	 * 
	 ********************************************************************/
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub

		try {
			if (((String[]) obj).length == 2) {
				TransshipmentPermitApplicationEBean transPerApplicationEBean = em.find(TransshipmentPermitApplicationEBean.class,new TransshipmentPermitApplicationPK(((String[])obj)[0],((String[])obj)[1]));
				if (transPerApplicationEBean != null)
				{
					em.remove(transPerApplicationEBean);
				}
			}

			// end of outer most if-else block.
			return new String[] { "success" };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpContainerType
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To open lookup window.
	*
	********************************************************************/
    
    @Override
	public Object lookUpContainerType(Object ob) {

 	   	Query query = em.createQuery("SELECT p FROM ContainerISOCodeEBean p WHERE p.del_flag= ?1 ORDER BY cmb_srl_no");
		query.setParameter(1,"N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
    /*********************************************************************
	*
	* Method Name:			lookupDestinationCode
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To open lookup window.
	*
	********************************************************************/
    @Override
	public Object lookupDestinationCode(Object obj) {
		Query query = em
				.createQuery("SELECT port FROM PortEBean port WHERE port.del_flag='N' ORDER BY port.cmb_srl_no");

		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

    
    /*********************************************************************
	*
	* Method Name:			lookUpUnitOfPackage
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To open lookup window.
	*
	********************************************************************/
    
    @Override
	public Object lookUpUnitOfPackage(Object ob) {
    	
    	Query query = em.createQuery("SELECT p FROM UOMEBean p WHERE p.del_flag= ?1 ORDER BY uom_desc");
		query.setParameter(1,"N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
    
    /*********************************************************************
   	*
   	* Method Name:			lookUpUnitOfPackage
   	* Date of Creation:		01-JUN-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To open lookup window.
   	*
   	********************************************************************/
       
       @Override
   	public Object lookUpTerminalOperatorCode(Object ob) {

       	Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag= ?1 ORDER BY cmb_srl_no");
   		query.setParameter(1,"N");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
   		
   		return resultList;
   	}
    
    /*********************************************************************
	*
	* Method Name:			lookUpUnitOfQty
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To open lookup window.
	*
	********************************************************************/
    
    @Override
	public Object lookUpUnitOfQty(Object ob) {
 
    	Query query = em.createQuery("SELECT p FROM UOMEBean p WHERE p.del_flag= ?1 ORDER BY uom_desc");
		query.setParameter(1,"N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 11-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To display
	 * records based on query
	 * 
	 ********************************************************************/
    
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		return null;
	}
	
	/*********************************************************************
	 * 
	 * Method Name: getByPK Date of Creation: 11-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To
	 * retrieve a particular record by primary key
	 * 
	 ********************************************************************/

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub

		String[] pkValArry = (String[]) obj;

		TransshipmentPermitApplicationEBean transPermitAppEBean = new TransshipmentPermitApplicationEBean();
		transPermitAppEBean = em.find(TransshipmentPermitApplicationEBean.class,new TransshipmentPermitApplicationPK(pkValArry[0],pkValArry[1]));
		return transPermitAppEBean;
	}

//	@Override
//	public Object showForAdd(Object obj) {
//		Object[] ob1 = (Object[]) obj;
//		String user = (String) ob1[0];
//		Date userLastLogindate = (Date) ob1[1];
//
//		Query query = em.createQuery(" SELECT c FROM TransshipmentPermitApplicationEBean c "
//						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
//						+ " ORDER BY c.created_on DESC ");
//		query.setParameter(1, user);
//		query.setParameter(2, userLastLogindate);
//
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		return resultList;				
//		
//	}
	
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
		String user = (String)ob[7];	
		//String queryStr = this.getQuery("126", "EQL");
					
		String queryStr = " SELECT t " 
				+" FROM TransshipmentPermitApplicationEBean t "				
				+" WHERE NVL(t.smtp_no,'-99999') LIKE ?1"
				+ " AND UPPER(NVL(TO_CHAR(t.smtp_date,'DD-MM-YYYY'),' ')) LIKE ?2 "
				+ " AND NVL(t.igm_no,'-99999') LIKE ?3 "
				+ " AND UPPER(NVL(TO_CHAR(t.igm_date,'DD-MM-YYYY'),' ')) LIKE ?4 "
				//" AND UPPER(NVL(TO_CHAR(v.igm_date,'dd-MM-yyyy'),' ')) LIKE ?4 "+ 
				+ " AND NVL(UPPER(t.cargo_description),' ') LIKE ?5 "
				+ " AND NVL(UPPER(t.container_no),' ') LIKE ?6 "
				//+ " AND NVL(UPPER(t.status_flag),' ') LIKE ?7 "
				+" AND UPPER(NVL(DECODE(t.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?7 "
				//+ " AND t.created_by = ?8 and t.chpoi13_closure != ?9  or t.chpoi13_closure is null"
				+ " AND t.created_by = ?8 and nvl(t.chpoi13_closure,'N') != ?9 "
				+ " ORDER BY t.created_on desc" ;
				
		
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);		
		
		query.setParameter(8, user);
		query.setParameter(9, "Y");
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;			
	}

	
}
