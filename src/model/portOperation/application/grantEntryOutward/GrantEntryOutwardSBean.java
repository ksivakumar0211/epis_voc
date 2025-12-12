package model.portOperation.application.grantEntryOutward;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;


/**
 * Session Bean implementation class GrantEntryOutwardSBean
 */
@Stateless
public class GrantEntryOutwardSBean implements GrantEntryOutwardSBeanRemote, GrantEntryOutwardSBeanLocal{
	
	@PersistenceContext
	EntityManager em;
	
	public GrantEntryOutwardSBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	  /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		16-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		GrantEntryOutwardEBean grantEntryOutwardEBean = (GrantEntryOutwardEBean) obj;
   				
   		try {
   			String documentNumber = ModelUtil.getMaxValPK("PO_TH_CHPOE11_GRNT_OUT_PCS","CHPOE11_DOCUMENT_NUMBER","GEO/",10);
   			
   			grantEntryOutwardEBean.setChpoe11_document_number(documentNumber);
   			grantEntryOutwardEBean.setChpoe11_amendment_number(String.valueOf(0));
   			grantEntryOutwardEBean.setMessage_type("F");
   			grantEntryOutwardEBean.setChpoe11_closure("N");
   			grantEntryOutwardEBean.setChpoe11_activity("N");
   			
   			em.persist(grantEntryOutwardEBean);
   			em.flush();
   			return new String[] { "success",grantEntryOutwardEBean.getChpoe11_document_number()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		16-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		GrantEntryOutwardEBean grantEntryOutwardEBean = (GrantEntryOutwardEBean) obj;
   		
   		grantEntryOutwardEBean.setMessage_type("F");
			grantEntryOutwardEBean.setChpoe11_closure("N");
			grantEntryOutwardEBean.setChpoe11_activity("N");
   		try {
   			em.merge(grantEntryOutwardEBean);
   			em.flush();
   			return new String[] { "success",grantEntryOutwardEBean.getChpoe11_document_number()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		// TODO Auto-generated method stub
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		16-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub
   		Query query = em
				.createQuery(" SELECT a "
						+ " FROM GrantEntryOutwardEBean a "
						+ " ORDER BY a.chpoe11_document_number, a.chpoe11_amendment_number ");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		16-MAY-2012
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
   		GrantEntryOutwardEBean grantEntryOutwardEBean = new GrantEntryOutwardEBean();
   		grantEntryOutwardEBean = em.find(GrantEntryOutwardEBean.class,new GrantEntryOutwardPK(pkValArry[0],pkValArry[1]));
   					
   		return grantEntryOutwardEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		16-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	@Override
   	public Object showForAdd(Object obj) {

   		Object[] ob1 = (Object[]) obj;
   		String user = (String) ob1[0];
   		Date userLastLogindate = (Date) ob1[1];

   		Query query = em
   				.createQuery(" SELECT p FROM GrantEntryOutwardEBean p "
   						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
   						+ " ORDER BY p.created_on DESC ");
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
			
			String delQuery="SELECT d FROM GrantEntryOutwardSTEBean d";
			
			Query query = em.createQuery(delQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			for(int i=0;i<resultList.size();i++)
			{
				GrantEntryOutwardSTEBean header=(GrantEntryOutwardSTEBean)resultList.get(i);
				String docNumber=header.getChpoe11_document_number();
				String amendNumber=header.getChpoe11_amendment_number();
				
				GrantEntryOutwardSTEBean gEntryOut=(GrantEntryOutwardSTEBean) 
						em.find(GrantEntryOutwardSTEBean.class,new GrantEntryOutwardPK(docNumber,amendNumber));
				
				em.remove(gEntryOut);
				
				
			}
			
			
			GrantEntryOutwardEBean header=(GrantEntryOutwardEBean) ob; 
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
			String xsdFilePath=xsdPath+"CHPOE11.xsd";
			
			XMLParsingUtility xml = new XMLParsingUtility();
			Object obj = xml.parse(xmlFilePath,xsdFilePath,CHPOE11Payload.class);
			
			CHPOE11Payload chpoe=(CHPOE11Payload) obj;
			
			DocHdr docHeader=(DocHdr) chpoe.getDocumentHeader();
			
			Eogrant eogrant=(Eogrant) chpoe.getEogrant();
			
			

		
			
			
			GrantEntryOutwardSTEBean headerSt=new GrantEntryOutwardSTEBean();
			
			String pk = ModelUtil.getMaxValPK("PO_TH_CHPOE11_GRNT_OUT_PCS_ST","CHPOE11_DOCUMENT_NUMBER", "PCS", 10);
			headerSt.setChpoe11_document_number(pk);
			headerSt.setChpoe11_amendment_number("0");
			
			headerSt.setSender_qualifier(docHeader.getSenderIdQualifier());
			headerSt.setSender_id(docHeader.getSenderId());
			headerSt.setReceiver_id_qualifier(docHeader.getReceiverIdQualifier());
			headerSt.setReceiver_id(docHeader.getReceiverId());
			headerSt.setVersion_number(docHeader.getVersionNumber());
			headerSt.setTest_production_flag(docHeader.getTestProductionFlag());
			headerSt.setMessage_id(docHeader.getMessageId());
			headerSt.setControl_number(docHeader.getControlNumber());
			headerSt.setSent_date(docHeader.getSentDate());
			headerSt.setSent_time(docHeader.getSentTime());
			headerSt.setChpoe11_common_ref_number(docHeader.getPCSCommonRefNumber());
			
			headerSt.setMessage_type(eogrant.getMessageType());
			headerSt.setSite_id(eogrant.getSiteID());
			headerSt.setRot_no(eogrant.getRotationNo());
			headerSt.setRot_date_s(eogrant.getRotationDate());
			headerSt.setShip_agent_cd(eogrant.getShippingAgentCode());
			headerSt.setEspected_date_of_load_s(eogrant.getExpectedDateofCommencementofLoading());
			headerSt.setGrant_entry_out_dt_s(eogrant.getDateofgrantofEntryOutward());
			headerSt.setAmmendment_status(eogrant.getAmendmentStatus());
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			
			
			
			
			em.persist(headerSt);
			em.flush();
			return new String[] {"success", pk};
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
   	* Date of Creation:		03-JUL-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
	public Object filteredShow(Object obj) {
	
   		String[] ob = (String[])obj;
		
   		String chpoe11_document_number = "%" + (String)ob[0].toUpperCase() + "%";
   		String chpoe11_amendment_number = "%" + (String)ob[1].toUpperCase() + "%";
		String site_id_rs = "%" + (String)ob[2].toUpperCase() + "%";
		String rot_no_rs = "%" + (String)ob[3].toUpperCase() + "%";		
		String rot_date_s_rs = "%" + (String)ob[4].toUpperCase() + "%";
		String ship_agent_cd = "%" + (String)ob[5].toUpperCase() + "%";
		String espected_date_of_load_s = "%" + (String)ob[6].toUpperCase() + "%";
		String grant_entry_out_dt_s = "%" + (String)ob[7].toUpperCase() + "%";
	//	String ammendment_status_rs = "%" + (String)ob[8].toUpperCase() + "%";
		String status_flag = "%" + (String)ob[8].toUpperCase() + "%";
		
		
		String queryStr ="SELECT a FROM GrantEntryOutwardEBean a";
					
		queryStr += " WHERE " 
		        + " NVL(a.chpoe11_document_number,' ') LIKE ?1 "
				+ " AND a.chpoe11_amendment_number LIKE ?2 "
				+ " AND NVL(a.site_id,' ') LIKE ?3 " //AND
				+ " AND a.rot_no LIKE ?4 "
				+ " AND NVL(TO_CHAR(a.rot_date,'DD-MM-YYYY'),' ') LIKE ?5 "	
				+ " AND NVL(a.ship_agent_cd,' ') LIKE ?6 "
				+ " AND NVL(TO_CHAR(a.espected_date_of_load,'DD-MM-YYYY'),' ') LIKE ?7 "
				+ " AND NVL(TO_CHAR(a.grant_entry_out_dt,'DD-MM-YYYY'),' ') LIKE ?8 "
				/*+ " AND NVL(a.ammendment_status,' ') LIKE ?9 "*/
				+ " AND NVL(a.status_flag,' ') LIKE ?9 ";
		
		Query query = em
				.createQuery(queryStr);
		query.setParameter(1, chpoe11_document_number);
		query.setParameter(2, chpoe11_amendment_number);
		query.setParameter(3, site_id_rs);
		query.setParameter(4, rot_no_rs);
		query.setParameter(5, rot_date_s_rs);		
		query.setParameter(6, ship_agent_cd);
		query.setParameter(7, espected_date_of_load_s);
		query.setParameter(8, grant_entry_out_dt_s);
		/*query.setParameter(9, ammendment_status_rs);*/
		query.setParameter(9, status_flag);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
		
   		}
   	
   	
   	/*********************************************************************
	*
	* Method Name:			populateShippingAgentLookUp
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateShippingAgentLookUp(Object ob) {
		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}	
   	
   	
}
