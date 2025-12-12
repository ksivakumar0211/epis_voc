/*********************************************************************
*
* File Name:				ShippingBillSBean.java
* Date of Creation:		    16-JUL-2012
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


package model.portOperation.application.shippingBill;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.application.shippingBill.CHPOE05Payload.DocumentHeader;
import model.portOperation.application.shippingBill.CHPOE05Payload.Shippingbill;
import model.portOperation.application.shippingBill.CHPOE05Payload.Shippingbill.Sbmaster;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class ShippingBillSBean
 */
@Stateless
public class ShippingBillSBean implements ShippingBillSBeanRemote, ShippingBillSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public ShippingBillSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ShippingBillHdrEBean shippingBillHdrEBean = (ShippingBillHdrEBean) obj;
				
		
		try {			
			
			//commented for using xmlKeyGeneration method by Prosenjit on 04.12.2012 as instructed by Subhabrata da.
			/*String docNo = ModelUtil.getMaxValPK("PO_TH_CHPOE05_SB_PCS","CHPOE05_DOCUMENT_NUMBER","SB/",10);*/
			String docNo = ModelUtil.getKeyGenXML("CHPOE05","10","0");
			
			shippingBillHdrEBean.setChpoe05_document_number(docNo);
			shippingBillHdrEBean.setChpoe05_ammend_number("0");
			
			/* Sets Default Value - Start */
			shippingBillHdrEBean.setSb_closure("N");
			shippingBillHdrEBean.setSb_activity("N");
			shippingBillHdrEBean.setMessage_type("F");
			/* Sets Default Value - End */
			
			// Detail
			if(shippingBillHdrEBean.getShippingBillDetails() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)shippingBillHdrEBean.getShippingBillDetails();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					ShippingBillDetailEBean shippingBillDetailEBean = (ShippingBillDetailEBean)detailList.get(ctr);

					/* Set Header Composite PKs here - Start */
					shippingBillDetailEBean.setChpoe05_document_number(shippingBillHdrEBean.getChpoe05_document_number());
					shippingBillDetailEBean.setChpoe05_ammend_number(shippingBillHdrEBean.getChpoe05_ammend_number());
					/* Set Header Composite PKs here - End */
					
					shippingBillDetailEBean.setChpoe05_item_srlno(Integer.toString(ctr + 1)); /* Set its own Composite PK here*/
					
					shippingBillDetailEBean.setMessage_type("F"); /* Sets Default Value */ 
				} // End of for-loop
			}// End of if-block.
			
			em.persist(shippingBillHdrEBean);
			em.flush();
			return new String[] { "success",shippingBillHdrEBean.getChpoe05_document_number() + "," + shippingBillHdrEBean.getChpoe05_ammend_number()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.		
	}

	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		18-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		ShippingBillHdrEBean shippingBillHdrEBean = (ShippingBillHdrEBean) obj;
						
		try {					
			// Detail
			if(shippingBillHdrEBean.getShippingBillDetails() != null)
			{
				/* Fetch Maximum Item Srl No. */
				int maxItemSrlNo = this.getMaxValItemSrlNo(shippingBillHdrEBean.getChpoe05_document_number(),shippingBillHdrEBean.getChpoe05_ammend_number());
				
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)shippingBillHdrEBean.getShippingBillDetails();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					ShippingBillDetailEBean shippingBillDetailEBean = (ShippingBillDetailEBean)detailList.get(ctr);
					
					if((shippingBillDetailEBean.getChpoe05_document_number() == null || shippingBillDetailEBean.getChpoe05_document_number().equals("")) 
							&& (shippingBillDetailEBean.getChpoe05_ammend_number() == null || shippingBillDetailEBean.getChpoe05_ammend_number().equals("")))
					{ /* This Block Executes Only when, a new detail record is Created from an edit page. */
						
						/* Set Header Composite PKs here - Start */
						shippingBillDetailEBean.setChpoe05_document_number(shippingBillHdrEBean.getChpoe05_document_number());
						shippingBillDetailEBean.setChpoe05_ammend_number(shippingBillHdrEBean.getChpoe05_ammend_number());
						/* Set Header Composite PKs here - End */
						
						shippingBillDetailEBean.setChpoe05_item_srlno(Integer.toString(maxItemSrlNo + 1)); /* Set its own Composite PK here*/
						shippingBillDetailEBean.setMessage_type("F"); /* Sets Default Value */
					} // End of if-block. 
				} // End of for-loop
				
			}// End of Outer-if block.
			
			em.merge(shippingBillHdrEBean);
			em.flush();
			return new String[] { "success",shippingBillHdrEBean.getChpoe05_document_number() + "," + shippingBillHdrEBean.getChpoe05_ammend_number()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		19-JUL-2012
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
				ShippingBillHdrEBean shippingBillHdrEBean = em.find(ShippingBillHdrEBean.class,new ShippingBillHdrPK(
	                        ((String[])obj)[0],((String[])obj)[1]));
				if(shippingBillHdrEBean != null)
				{
				  em.remove(shippingBillHdrEBean);
				}
			}
			else
			{	
				ShippingBillDetailEBean shippingBillDetailEBean = em.find(ShippingBillDetailEBean.class,new ShippingBillDetailPK(
		                       ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
				if(shippingBillDetailEBean != null)
				{
					em.remove(shippingBillDetailEBean);
				}				
			}// end of outer most if-else block.
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		16-JUL-2012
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
			.createQuery(" SELECT h " 
				+ " FROM ShippingBillHdrEBean h "
				+ " ORDER BY h.chpoe05_document_number DESC ");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ShippingBillHdrEBean shippingBillHdrEBean = em.find(ShippingBillHdrEBean.class,new ShippingBillHdrPK(
	            ((String[])obj)[0],((String[])obj)[1]));
		
		ModelUtil.loadData(shippingBillHdrEBean.getShippingBillDetails());
		
		return shippingBillHdrEBean;
	}

	/*********************************************************************
	*
	* Method Name:			populateUOMLookup
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMLookup(Object obj) {
		// TODO Auto-generated method stub

		Query query = em
			.createQuery(" SELECT u "
				+ " FROM ShippingBillUOMViewEBean u "
				+ " WHERE u.active_flag = ?1 ");
		query.setParameter(1, "Y");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populatePortLookup
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortLookup(Object obj) {
		// TODO Auto-generated method stub

		Query query = em
			.createQuery(" SELECT p "
				+ " FROM PortEBean p "
				+ " WHERE p.del_flag = ?1 ");
		
		query.setParameter(1, "N");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateIECLookup
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIECLookup(Object obj) {
		// TODO Auto-generated method stub

		Query query = em
			.createQuery(" SELECT a "
				+ " FROM AgentRegistrationEBean a "
				+ " WHERE a.del_flag = ?1 ");
		
		query.setParameter(1, "N");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getMaxValItemSrlNo
	* Date of Creation:		18-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve the Maximum Value of PK Field (Item Srl No)
	*
	********************************************************************/
	
	private Integer getMaxValItemSrlNo(String docNo,String ammendNo)
	{
		Query query = em
			.createQuery(" SELECT COUNT(sbd.chpoe05_item_srlno) " 
				+ " FROM ShippingBillDetailEBean sbd "
				+ " WHERE sbd.chpoe05_document_number = ?1 "
				+ " AND sbd.chpoe05_ammend_number = ?2 ");
		
		query.setParameter(1, docNo);
		query.setParameter(2, ammendNo);
					
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return Integer.parseInt(resultList.get(0).toString());
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		19-JUL-2012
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
		
		
		Query query = em
			.createQuery(" SELECT s "
				+ " FROM ShippingBillHdrEBean s LEFT JOIN s.shippingBillUOMViewEBean u "
				+ " WHERE NVL(UPPER(s.sb_no),' ') LIKE ?1 "
				+ " AND NVL(TO_CHAR(s.sb_date,'DD-MM-YYYY'),' ') LIKE ?2 "
				+ " AND NVL(UPPER(s.gross_quantity),' ') LIKE ?3 "				
				+ " AND NVL(UPPER(u.uom_desc),' ') LIKE ?4 "
				+ " AND NVL(UPPER(s.total_fob_value),' ') LIKE ?5 "
				+ " AND NVL(UPPER(s.exporter_name),' ') LIKE ?6 "
				+ " AND NVL(UPPER(DECODE(s.status_flag,'D','Draft','S','Submit')),' ') LIKE ?7 "		
				/* Achintya Start - 27012014 
				 * Type of Change: Block the following Created by Validation.
				 * Reason for Change: To resolve Show Page Bug- To fetch the data in show page.
				 * Issue ID: CR27JAN14_0207 */
				 
//				+ " AND s.created_by = ?8 "
				/* Achintya End - 27012014 */
				+ " ORDER BY s.chpoe05_document_number DESC,s.chpoe05_ammend_number DESC "
				);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);
		
		/* Achintya Start - 27012014 
		 * Type of Change: Block the following value set in Created by Field.
		 * Reason for Change: To resolve Show Page Bug- To fetch the data in show page.
		 * Issue ID: CR27JAN14_0207 */		
//		query.setParameter(8, ob[7]);
		/* Achintya End - 27012014 */
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;			
	}

	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		30-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To upload XML
	*
	********************************************************************/
	
	@Override
	public Object upload(Object obj) {
		// TODO Auto-generated method stub
		
	
		try {
			
			String queryStr = " DELETE FROM ShippingBillDetailSTEBean h ";
			Query query = em.createQuery(queryStr);
			query.executeUpdate();
			
			queryStr = " DELETE FROM ShippingBillHdrSTEBean h ";
			query = em.createQuery(queryStr);
			query.executeUpdate();
					
			ShippingBillHdrEBean shippingBillHdrEBean=(ShippingBillHdrEBean) obj; 
			
			Date d=new Date();
			String key=Long.toString(d.getTime());

			if(shippingBillHdrEBean.getXmlPathFileName()!=null)
			{
				try 
				{
					ModelUtil.storeUploadedFile(shippingBillHdrEBean.getXmlPathFileName(),shippingBillHdrEBean.getXmlPath(),key,"proj.server.xmlPath","_");
				} 
				catch (Exception e) 
				{
					e.printStackTrace();
					return "error";
				}
				shippingBillHdrEBean.setXmlPath_file(shippingBillHdrEBean.getXmlPathFileName());
			}
			
			//To get the last modified date of the given XML file
			File f= ModelUtil.getUploadFile(shippingBillHdrEBean.getXmlPathFileName(),key,"proj.server.xmlPath","_");
			Long lastModified = f.lastModified();
			//=====================================================
			
			String fileName = key + "_" + shippingBillHdrEBean.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath = path+fileName;
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath = xsdPath + "CHPOE05.xsd";
			
			XmlParser xml = new XmlParser();
			Object object = xml.parse(xmlFilePath, CHPOE05Payload.class);
			
			CHPOE05Payload chpoe05Payload=(CHPOE05Payload) object;
			
			
			DocumentHeader documentHeader = chpoe05Payload.getDocumentHeader();
			
	        Shippingbill shippingbill = chpoe05Payload.getShippingbill();
	        Sbmaster sbMaster = shippingbill.getSbmaster();
	        
	        ShippingBillHdrSTEBean shippingBillHdrSTEBean = new ShippingBillHdrSTEBean(sbMaster);
	        String sbDate = (sbMaster.sbDate).substring(0, 2)+"-"+(sbMaster.sbDate).substring(2, 4)+"-"+(sbMaster.sbDate).substring(4);
	        shippingBillHdrSTEBean.setChpoe05_document_number("PCS");
	        shippingBillHdrSTEBean.setChpoe05_ammend_number("0");
	        shippingBillHdrSTEBean.setSb_date(ModelUtil.stringToDate(sbDate));
	        shippingBillHdrSTEBean.setCreated_by(shippingBillHdrEBean.getCreated_by());
	        shippingBillHdrSTEBean.setCreated_on(shippingBillHdrEBean.getCreated_on());
	        shippingBillHdrSTEBean.setModified_by(shippingBillHdrEBean.getModified_by());
	        shippingBillHdrSTEBean.setModified_on(shippingBillHdrEBean.getModified_on());
	        if(shippingBillHdrSTEBean.getShippingBillDetailSTEBean().size() != 0){
	        	for(int i = 0;i<shippingBillHdrSTEBean.getShippingBillDetailSTEBean().size();i++){
	        		ShippingBillDetailSTEBean detailObj = shippingBillHdrSTEBean.getShippingBillDetailSTEBean().get(i);
	        		detailObj.setCreated_by(shippingBillHdrEBean.getCreated_by());
	        		detailObj.setCreated_on(shippingBillHdrEBean.getCreated_on());
	        		detailObj.setModified_by(shippingBillHdrEBean.getModified_by());
	        		detailObj.setModified_on(shippingBillHdrEBean.getModified_on());
	        		
	        		detailObj.setChpoe05_document_number("PCS");
	        		detailObj.setChpoe05_ammend_number("0");
	        		//detailObj.setChpoe05_item_srlno(chpoe05_item_srlno)
	        	}
	        }
	        em.persist(shippingBillHdrSTEBean);
			em.flush();
			return new String[] {"success", null};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
}
