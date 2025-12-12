/*********************************************************************
*
* File Name:LetExportOrderApplicationSBean.java
* Date of Creation:		    10-MAY-2012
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

package model.portOperation.application.letExportOrderApplication;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;


@Stateless
public class LetExportOrderApplicationSBean implements LetExportOrderApplicationSBeanRemote, LetExportOrderApplicationSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
    public LetExportOrderApplicationSBean() {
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
		
		LetExportOrderApplicationEBean letExpOrderAppEBean = (LetExportOrderApplicationEBean) obj;
		
		try
		{			
			//Records of Header Tab will be inserted into DB
			//letExpOrderAppEBean.setStatus_flag("F");
			
			//commented for using xmlKeyGeneration method by Prosenjit on 04.12.2012 as instructed by Subhabrata da.
			/*String docNumber = ModelUtil.getMaxValPK("PO_T_CHPOE07_LEO_PCS","CHPOE07_DOCUMENT_NUMBER","LEO/",10);
			String amndNumber = ModelUtil.getMaxValPK("PO_T_CHPOE07_LEO_PCS","CHPOE07_AMENDMENT_NUMBER","", 0);*/
			String docNumber = ModelUtil.getKeyGenXML("CHPOE07","10","0");
			
			letExpOrderAppEBean.setChpoe07_document_number(docNumber);
			letExpOrderAppEBean.setChpoe07_amendment_number("0");	//modified on 04.12.2012 as instructed by Subhabrata da.
			
			letExpOrderAppEBean.setMessage_type("F");
			letExpOrderAppEBean.setLeo_closure("N");
			letExpOrderAppEBean.setLeo_activity("N");
						
			
			em.persist(letExpOrderAppEBean);
			em.flush();
			return new String[] { "success",letExpOrderAppEBean.getChpoe07_document_number()};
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
		
		LetExportOrderApplicationEBean letExpOrderAppEBean = (LetExportOrderApplicationEBean) obj;
		
		try{			
			//Records of Header Tab will be modified into DB
						
			if(letExpOrderAppEBean.getMessage_type() == null || letExpOrderAppEBean.getMessage_type().equals(null) || letExpOrderAppEBean.getMessage_type() != "F")
			{
				letExpOrderAppEBean.setMessage_type("F");
			}			
				
			em.merge(letExpOrderAppEBean);
			em.flush();

			return new String[] { "success", letExpOrderAppEBean.getChpoe07_document_number() };
			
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
				LetExportOrderApplicationEBean letExpOrderAppEBean = em.find(LetExportOrderApplicationEBean.class, new LetExportOrderApplicationPK(((String[])obj)[0],((String[])obj)[1]));
				if(letExpOrderAppEBean != null)
				{
				  em.remove(letExpOrderAppEBean);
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
		
		Object[] obArry = (Object[]) obj;
		String user = (String) obArry[0];
		String zoneId = (String) obArry[1];
		
		Query query = em
				.createQuery(" SELECT l "
						+ " FROM LetExportOrderApplicationEBean l where l.leo_closure != ?1 "
						+ " ORDER BY l.created_on DESC");
		query.setParameter(1, "Y");
		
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
		
		LetExportOrderApplicationEBean letExpOrderAppEBean = new LetExportOrderApplicationEBean();
		letExpOrderAppEBean = em.find(LetExportOrderApplicationEBean.class, new LetExportOrderApplicationPK(pkValArry[0],pkValArry[1]));
		
		//ModelUtil.loadData(letExpOrderAppEBean.getAgentDeliveryOrderDtl()); //Not Used Here		
				
		return letExpOrderAppEBean;
	}
	
	
	
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT l FROM LetExportOrderApplicationEBean l "
						+ " WHERE l.created_by=?1 and l.created_on >=?2"
						+ " ORDER BY l.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		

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
		
		String siteId = "%" + (String)ob[0].toUpperCase() + "%";
		String sbNo = "%" + (String)ob[1] + "%";		
		String sbDate = "%" + (String)ob[2].toUpperCase() + "%";	
		String rotationNo = "%" + (String)ob[3].toUpperCase() + "%";
		String rotationDt = "%" + (String)ob[4] + "%";
		String natureOfCargo= "%" + (String)ob[5] + "%";
		String statusFlag = "%" + (String)ob[6] + "%";
		
		
		String queryStr = " SELECT l  FROM LetExportOrderApplicationEBean l "
						+ " WHERE NVL(UPPER(l.site_id),' ') LIKE ?1 "
						+ " AND NVL(UPPER(l.sb_no),' ') LIKE ?2 "
						+ " AND NVL(TO_CHAR(l.sb_date,'DD-MM-YYYY'),' ') LIKE ?3 "
						+ " AND NVL(UPPER(l.rotation_no),' ') LIKE ?4 "
						+ " AND NVL(TO_CHAR(l.rotation_dt,'DD-MM-YYYY'),' ') LIKE ?5 "
						+ " AND NVL(TO_CHAR(l.nature_of_cargo),' ') LIKE ?6 "
						+ " AND NVL(UPPER(DECODE(l.status_flag,'D','Draft','S','Submit')),' ') LIKE ?7 "
						/*+ " AND NVL(UPPER(DECODE(l.status_flag,'D','Draft','S','Submit','A','Approved','T','Return','N','Rejected')),' ') LIKE ?8 "*/
						+ " AND NVL(l.leo_closure,' ') != 'Y' "
						/*+ " AND l.leo_closure != ?7 "*/ 
						+ " ORDER BY l.created_on DESC";
		
		
		/*String queryStr = this.getQuery("80", "EQL");*/
		
		Query query = em
				.createQuery(queryStr);
			
		query.setParameter(1, siteId);
		query.setParameter(2, sbNo);
		query.setParameter(3, sbDate);
		query.setParameter(4, rotationNo);
		query.setParameter(5, rotationDt);
		query.setParameter(6, natureOfCargo);
		query.setParameter(7, statusFlag);
		
		/*query.setParameter(7, "Y");*/
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		System.out.println(resultList);

		return resultList;
	}

	/********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		30-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To Upload Data From XML File
	*
	********************************************************************/	
	
	@Override
	public Object upload(Object obj) {
		
		try {
			
			/** deleting value from STEBean if any exists,by Prosenjit on 17.12.2012. **/
			String delInsQuery="DELETE FROM LetExportOrderApplicationSTEBean l";
			Query insQuery = em.createQuery(delInsQuery);
			insQuery.executeUpdate();
			 
			/** End **/
			
			LetExportOrderApplicationEBean header = (LetExportOrderApplicationEBean) obj;			
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			
			if(header.getXmlPathFileName()!=null) {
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
			//String xmlFilePath=path+"DLYSUM.xml";
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"CHPOE07.xsd";
			
			//XmlParser parser = new XmlParser();
			//CHPOE07Payload letExportOrder = (CHPOE07Payload) parser.parse(xmlFilePath,CHPOE07Payload.class);
			
			XMLParsingUtility xml = new XMLParsingUtility();
			Object obj1 = xml.parse(xmlFilePath,xsdFilePath,CHPOE07Payload.class);
			CHPOE07Payload chpoi07=(CHPOE07Payload) obj1;
			
			CHPOE07Payload.DocumentHeader docHdr= chpoi07.getDocumentHeader();
			CHPOE07Payload.Leo leo = (CHPOE07Payload.Leo) chpoi07.getLeo();
			
			LetExportOrderApplicationSTEBean headerSt = new LetExportOrderApplicationSTEBean();
			
			headerSt.setChpoe07_document_number("PCS");
			headerSt.setChpoe07_amendment_number("0");
			headerSt.setStatus_flag("S");
			
			/*Leo XML DaTa*/
	
			headerSt.setMessage_type(String.valueOf(leo.getMessageType()));
			headerSt.setSite_id(String.valueOf(leo.getSiteID()));
			headerSt.setSb_no(String.valueOf(leo.getSBNo()));
			headerSt.setSb_date_s(String.valueOf(leo.getSBDate()));
			headerSt.setRotation_no(String.valueOf(leo.getRotationNo()));
			headerSt.setRotation_dt_s(String.valueOf(leo.getRotationDate()));
			headerSt.setLeo_dt_s(String.valueOf(leo.getLEODate()));
			headerSt.setNature_of_cargo(String.valueOf(leo.getNatureOfCargo()));
			
			headerSt.setLeo_closure("N");
			headerSt.setLeo_activity("N");
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			
			em.persist(headerSt);
			em.flush();
			/*return new String[] {"success", pk};*/
			return new String[] {"success", ""};

		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}	

	
}
