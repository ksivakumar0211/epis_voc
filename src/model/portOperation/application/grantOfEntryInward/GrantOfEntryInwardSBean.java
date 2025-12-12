package model.portOperation.application.grantOfEntryInward;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderPK;
import model.portOperation.application.grantOfEntryInward.GrantOfEntryInwardEBean;
import model.portOperation.application.grantOfEntryInward.GrantOfEntryInwardPK;
import model.portOperation.application.shutOutCargo.BackToTown;
import model.portOperation.application.shutOutCargo.CHPOE09Payload;
import model.portOperation.application.shutOutCargo.DocHdr;
import model.portOperation.application.shutOutCargo.ShutOutCargoDetailSTEBean;
import model.portOperation.application.shutOutCargo.ShutOutCargoHdr;
import model.portOperation.application.shutOutCargo.ShutOutCargoHeaderEBean;
import model.portOperation.application.shutOutCargo.ShutOutCargoHeaderPK;
import model.portOperation.application.shutOutCargo.ShutOutCargoHeaderSTEBean;
import model.portOperation.application.shutOutCargo.ShutcontPojo;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;

/**
 * Session Bean implementation class GrantOfEntryInwardSBean
 */
@Stateless
public class GrantOfEntryInwardSBean implements GrantOfEntryInwardSBeanRemote,
		GrantOfEntryInwardSBeanLocal {

	@PersistenceContext
	EntityManager em;

	public GrantOfEntryInwardSBean() {
		// TODO Auto-generated constructor stub
	}

	/*********************************************************************
	 * Method Name: add Date of Creation: 16-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To add a
	 * record in DataBase.
	 ********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub

		GrantOfEntryInwardEBean grantOfEntryInwardEBean = (GrantOfEntryInwardEBean) obj;

		try {
			String chsai02_document_number = ModelUtil.getMaxValPK(
					"PO_TH_CHSAI02_GRNT_IN_PCS", "CHSAI02_DOCUMENT_NUMBER",
					"GEI/", 10);

			grantOfEntryInwardEBean
					.setChsai02_document_number(chsai02_document_number);
			grantOfEntryInwardEBean.setChsai02_amendment_number(String
					.valueOf(0));
			grantOfEntryInwardEBean.setMessage_type("F");
			grantOfEntryInwardEBean.setChsai02_closure("N");
			grantOfEntryInwardEBean.setChsai02_activity("N");

			em.persist(grantOfEntryInwardEBean);
			em.flush();
			return new String[] { "success",
					grantOfEntryInwardEBean.getChsai02_document_number() };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}

	/*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 16-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To
	 * update/edit a record in DataBase.
	 * 
	 ********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		GrantOfEntryInwardEBean grantOfEntryInwardEBean = (GrantOfEntryInwardEBean) obj;

		grantOfEntryInwardEBean.setMessage_type("F");
		grantOfEntryInwardEBean.setChsai02_closure("N");
		grantOfEntryInwardEBean.setChsai02_activity("N");
		try {
			em.merge(grantOfEntryInwardEBean);
			em.flush();
			return new String[] { "success",
					grantOfEntryInwardEBean.getChsai02_document_number() };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.

	}

	@Override
	public Object delete(Object obj) {
		try{
			String[] pk=(String[]) obj;
			GrantOfEntryInwardEBean grantOfEntryInward=
					(GrantOfEntryInwardEBean) em.find(GrantOfEntryInwardEBean.class, 
							new GrantOfEntryInwardPK(pk[0],pk[1]));
			em.remove(grantOfEntryInward);
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 16-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To display
	 * records based on query
	 * 
	 ********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT a "
						+ " FROM GrantOfEntryInwardEBean a "
						+ " ORDER BY a.chsai02_document_number, a.chsai02_amendment_number ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/********************************************************************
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
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String customHouseCode = "%" + (String)ob[0].toUpperCase() + "%";
		String igmNo = "%" + (String)ob[1] + "%";		
		String igmDate = "%" + (String)ob[2].toUpperCase() + "%";	
		String dateOfEntryInward = "%" + (String)ob[3].toUpperCase() + "%";
		String statusFlag = "%" + (String)ob[4] + "%";
		
		
		String queryStr = " SELECT ge FROM GrantOfEntryInwardEBean ge "
						+ " WHERE NVL(UPPER(ge.custom_house_code),' ') LIKE ?1 "
						+ " AND NVL(UPPER(ge.igm_no),' ') LIKE ?2 "
						+ " AND NVL(TO_CHAR(ge.igm_date,'DD-MM-YYYY'),' ') LIKE ?3 "
						+ " AND NVL(TO_CHAR(ge.date_of_entry_inward,'DD-MM-YYYY'),' ') LIKE ?4 "
						+ " AND NVL(UPPER(DECODE(ge.status_flag,'D','Draft','S','Submit')),' ') LIKE ?5 "
						+ " ORDER BY ge.chsai02_document_number, ge.chsai02_amendment_number";
		
		
		/*String queryStr = this.getQuery("80", "EQL");*/
		
		Query query = em
				.createQuery(queryStr);
			
		query.setParameter(1, customHouseCode);
		query.setParameter(2, igmNo);
		query.setParameter(3, igmDate);
		query.setParameter(4, dateOfEntryInward);
		query.setParameter(5, statusFlag);

		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		System.out.println(resultList);

		return resultList;
	}

	/*********************************************************************
	 * 
	 * Method Name: getByPK Date of Creation: 16-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To
	 * retrieve a particular record by primary key
	 * 
	 ********************************************************************/

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		String[] pkValArry = (String[]) obj;
		GrantOfEntryInwardEBean grantOfEntryInwardEBean = new GrantOfEntryInwardEBean();
		grantOfEntryInwardEBean = em.find(GrantOfEntryInwardEBean.class,
				new GrantOfEntryInwardPK(pkValArry[0], pkValArry[1]));

		return grantOfEntryInwardEBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: showForAdd Date of Creation: 16-MAY-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To
	 * display records based on query
	 * 
	 ********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT p FROM GrantOfEntryInwardEBean p "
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
String delQuery="SELECT d FROM GrantOfEntryInwardSTEBean d";
			
			Query query = em.createQuery(delQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			for(int i=0;i<resultList.size();i++)
			{
				GrantOfEntryInwardSTEBean header=(GrantOfEntryInwardSTEBean)resultList.get(i);
				String docNumber=header.getChsai02_document_number();
				String amendNumber=header.getChsai02_amendment_number();
				
				GrantOfEntryInwardSTEBean grant=(GrantOfEntryInwardSTEBean) 
						em.find(GrantOfEntryInwardSTEBean.class,new GrantOfEntryInwardPK(docNumber,amendNumber));
				
				em.remove(grant);

			}
			
			GrantOfEntryInwardEBean header=(GrantOfEntryInwardEBean) ob; 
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
			String xsdFilePath=xsdPath+"CHSAI02.xsd";
			
			XMLParsingUtility xml = new XMLParsingUtility();
			Object obj = xml.parse(xmlFilePath,xsdFilePath,CHSAI02Payload.class);
			
			CHSAI02Payload chsai=(CHSAI02Payload) obj;
			
			EntryinDetail entryinDetail=(EntryinDetail) chsai.getEntryin();			
			DocHdr docHeader=(DocHdr) chsai.getDocumentHeader();
			
			GrantOfEntryInwardSTEBean headerSt=new GrantOfEntryInwardSTEBean();
			
			//String pk = ModelUtil.getMaxValPK("PO_TH_CHSAI02_GRNT_IN_PCS_ST","CHSAI02_DOCUMENT_NUMBER", "PCS/", 10);
			headerSt.setChsai02_document_number("PCS");
			headerSt.setChsai02_amendment_number("0");
			headerSt.setStatus_flag("S");
			
			headerSt.setSender_qualifier(docHeader.getSenderIdQualifier());
			headerSt.setSender_id(docHeader.getSenderId());
			headerSt.setReceiver_id_qualifier(docHeader.getReceiverIdQualifier());
			headerSt.setReceiver_id(docHeader.getReceiverId());
			headerSt.setVersion_number(docHeader.getVersionNumber());
			headerSt.setTest_production_flag(docHeader.getTestProductionFlag());
			headerSt.setControl_number(docHeader.getControlNumber());
			headerSt.setSent_date(docHeader.getSentDate());
			headerSt.setSent_time(docHeader.getSentTime());
			headerSt.setChsai02_common_ref_number(docHeader.getPCSCommonRefNumber());
			
			headerSt.setMessage_type(entryinDetail.getMessageType());
			headerSt.setCustom_house_code(entryinDetail.getCustomHouseCode());
			headerSt.setIgm_no(entryinDetail.getIGMNO());
			headerSt.setIgm_date_s(entryinDetail.getIGMDate());
			headerSt.setDate_of_entry_inward_s(entryinDetail.getDateofEntryinward());
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());					
			
			em.persist(headerSt);
			em.flush();
			return new String[] {"success", ""};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}			
	}

}
