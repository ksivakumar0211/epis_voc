/*********************************************************************
*
* File Name:VSBerthVesselSBean.java
* Date of Creation:		    21-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.application.cancellationOfRotationNo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

//import model.portOperation.application.cancellationOfRotationNo.CHSAE04Payload;

import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;


@Stateless
public class CancellationOfRotationNoSBean implements CancellationOfRotationNoSBeanRemote, CancellationOfRotationNoSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
    public CancellationOfRotationNoSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-MAY-2012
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
		
		CancellationOfRotationNoEBean canOfRotationNo = (CancellationOfRotationNoEBean) obj;
		
		try
		{			
			//Records of Header Tab will be inserted into DB
			//canOfRotationNo.setStatus_flag("F");
			String docNumber = ModelUtil.getMaxValPK("PO_TH_CHSAE04_CAN_ROTNO_PCS","chsae04_document_number","CRN/",10);
			
			
			String amndNumber = ModelUtil.getMaxValPK("PO_TH_CHSAE04_CAN_ROTNO_PCS","chsae04_amendment_number","", 0);
			
			
			canOfRotationNo.setChsae04_document_number(docNumber);
			canOfRotationNo.setChsae04_amendment_number(amndNumber);
			
			canOfRotationNo.setMessage_type("F");
			canOfRotationNo.setChsae04_closure("N");
			canOfRotationNo.setChsae04_activity("N");
						
			
			em.persist(canOfRotationNo);
			em.flush();
			return new String[] { "success",canOfRotationNo.getChsae04_document_number()};
		} 
		
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
    
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		
		CancellationOfRotationNoEBean canOfRotationNo = (CancellationOfRotationNoEBean) obj;
		
		try{			
			//Records of Header Tab will be modified into DB
						
			if(canOfRotationNo.getMessage_type() == null || canOfRotationNo.getMessage_type().equals(null) || canOfRotationNo.getMessage_type() != "F")
			{
				canOfRotationNo.setMessage_type("F");
			}			
			
			canOfRotationNo.setMessage_type("F");
			canOfRotationNo.setChsae04_closure("N");
			canOfRotationNo.setChsae04_activity("N");
			
			em.merge(canOfRotationNo);
			em.flush();

			return new String[] { "success", canOfRotationNo.getChsae04_document_number()};
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	
    
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try 
		{
			if(((String[])obj).length == 2)
			{
				CancellationOfRotationNoEBean canOfRotationNo = em.find(CancellationOfRotationNoEBean.class, new CancellationOfRotationNoPK(((String[])obj)[0],((String[])obj)[1]));
				if(canOfRotationNo != null)
				{
				  em.remove(canOfRotationNo);
				}
			}
			
			return new String[] { "success"};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
		
}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		String[] ob = (String[])obj;
		
		String user = (String)ob[0];
		
		Query query = em
				.createQuery(" SELECT c "
						+ " FROM CancellationOfRotationNoEBean c where c.created_by = ?1 and c.chsae04_closure !=?2 "
						+ " ORDER BY c.created_on DESC");
		query.setParameter(1,user);
		query.setParameter(2,"Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		String[] pkValArry=(String[])obj;
		
		CancellationOfRotationNoEBean canOfRotationNo = new CancellationOfRotationNoEBean();
		canOfRotationNo = em.find(CancellationOfRotationNoEBean.class, new CancellationOfRotationNoPK(pkValArry[0],pkValArry[1]));
		
		//ModelUtil.loadData(canOfRotationNo.getAgentDeliveryOrderDtl()); //Not Used Here		
				
		return canOfRotationNo;
	}
	
	
	
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM CancellationOfRotationNoEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
		
	}
	
	
	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			CancellationOfRotationNoEBean header=(CancellationOfRotationNoEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			
			if(header.getXmlPathFileName()!=null){
				try {
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","#");
					
				} catch (Exception e) {
					e.printStackTrace();
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
			}
			String fileName=key+"#"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+fileName;
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"CHSAE04.xsd";
			
			XMLParsingUtility xml = new XMLParsingUtility();
			Object obj = xml.parse(xmlFilePath,xsdFilePath,CHSAE04Payload.class);
			
			CHSAE04Payload chsa=(CHSAE04Payload) obj;
				
			DocHdr docHeader = (DocHdr)chsa.getDocumentHeader();
			CanRtnNo canRtnNo = (CanRtnNo)chsa.getCan_rtn_no();
						
			
			CancellationOfRotationNoSTEBean headerSt=new CancellationOfRotationNoSTEBean();
			
			//String pk = ModelUtil.getMaxValPK("PO_TH_CHSAE04_CAN_ROTNO_PCS_ST","CHSAE04_DOCUMENT_NUMBER", "CRN/", 10);
			//headerSt.setChsae04_document_number(pk);
			headerSt.setChsae04_document_number("PCS");
			headerSt.setChsae04_amendment_number("0");
			headerSt.setStatus_flag("S");
			
			//DOC Header Of XML
			headerSt.setSender_qualifier(docHeader.getSenderIdQualifier());
			headerSt.setSender_id(docHeader.getSenderId());
			headerSt.setReceiver_id_qualifier(docHeader.getReceiverIdQualifier());
			headerSt.setVersion_number(docHeader.getVersionNumber());
			headerSt.setTest_production_flag(docHeader.getTestProductionFlag());
			headerSt.setControl_number(docHeader.getControlNumber());
			headerSt.setSent_date(docHeader.getSentDate());
			headerSt.setChsae04_common_ref_number(docHeader.getPCSCommonRefNumber());
			
			//CanRtnNo Of XML
			headerSt.setMessage_type(canRtnNo.getMessageType());
			headerSt.setSite_id(canRtnNo.getSiteID());
			headerSt.setRotation_no(canRtnNo.getRotationNo());
			headerSt.setRotation_dt_s(canRtnNo.getRotationDate());
			
			headerSt.setCancel_status(canRtnNo.getCancellationStatus());
			headerSt.setCancel_status_date_s(canRtnNo.getCancellationStatusDate());
			
			headerSt.setChsae04_closure("N");
			headerSt.setChsae04_activity("N");
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			
			
			em.persist(headerSt);
			em.flush();
			//return new String[] {"success", pk};
			return new String[] {"success", ""};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}

	}
	
	/*******************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	

	@Override
	public Object filteredShow(Object obj) {
		
		String[] ob = (String[])obj;
		
		String siteId = "%" + (String)ob[0].toUpperCase() + "%";
		String rotationNo = "%" + (String)ob[1] + "%";		
		String rotationDt = "%" + (String)ob[2].toUpperCase() + "%";
		String cancelStatus = "%" + (String)ob[3] + "%";
		String cancelStatusDate= "%" + (String)ob[4] + "%";
		String statusFlag = "%" + (String)ob[5] + "%";
		
		/*site_id,rotation_no,rotation_dt_s,cancel_status,cancel_status_date_s,statusFlagDesc*/
		
		String queryStr = " SELECT c  FROM CancellationOfRotationNoEBean c "
						+ " WHERE NVL(UPPER(c.site_id),' ') LIKE ?1 "
						+ " AND NVL(UPPER(c.rotation_no),' ') LIKE ?2 "
						+ " AND NVL(TO_CHAR(c.rotation_dt,'DD-MM-YYYY'),' ') LIKE ?3 "
						+ " AND NVL(UPPER(c.cancel_status),' ') LIKE ?4 "
						+ " AND NVL(TO_CHAR(c.cancel_status_date,'DD-MM-YYYY'),' ') LIKE ?5 "
						+ " AND NVL(UPPER(DECODE(c.status_flag,'D','Draft','S','Submit')),' ') LIKE ?6 "
						+ " AND c.chsae04_closure != 'Y' "
						+ " ORDER BY c.created_on DESC";
				
		Query query = em
				.createQuery(queryStr);
		
	
		query.setParameter(1, siteId);
		query.setParameter(2, rotationNo);
		query.setParameter(3, rotationDt);
		query.setParameter(4, cancelStatus);
		query.setParameter(5, cancelStatusDate);
		query.setParameter(6, statusFlag);
		
		/*query.setParameter(7, "Y");*/
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		System.out.println(resultList);

		return resultList;

	}
	
}
