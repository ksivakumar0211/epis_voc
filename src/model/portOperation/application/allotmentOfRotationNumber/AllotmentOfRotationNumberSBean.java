/*********************************************************************
*
* File Name:				Allotment Of Rotation Number.java
* Date of Creation:		    05-JUN-2012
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

package model.portOperation.application.allotmentOfRotationNumber;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;

/**
 * Session Bean implementation class StowagePlanSBean
 */
@Stateless
public class AllotmentOfRotationNumberSBean implements AllotmentOfRotationNumberSBeanRemote, AllotmentOfRotationNumberSBeanLocal
{
	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
	
	public AllotmentOfRotationNumberSBean() {
        // TODO Auto-generated constructor stub
    }
	
	 /*********************************************************************
		*
		* Method Name:			add
		* Date of Creation:		21-MAY-2012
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
			
			AllotmentOfRotationNumberEBean allotmntrotationnoEBean = (AllotmentOfRotationNumberEBean) obj;
			
			try
			{	 
				String docNumber = ModelUtil.getMaxValPK("PO_TH_CHSAE02_ALT_ROTNO_PCS","CHSAE02_DOCUMENT_NUMBER","ARN/", 10);
				String amndNumber = ModelUtil.getMaxValPK("PO_TH_CHSAE02_ALT_ROTNO_PCS","CHSAE02_AMENDMENT_NUMBER","", 3);
				allotmntrotationnoEBean.setChsae02_document_number(docNumber);
				allotmntrotationnoEBean.setChsae02_amendment_number(amndNumber);
				allotmntrotationnoEBean.setChsae02_closure("N");
				allotmntrotationnoEBean.setChsae02_activity("N");
				allotmntrotationnoEBean.setMessage_type("F");
				
				
				em.persist(allotmntrotationnoEBean);
				em.flush();
				
				return new String[] { "success",
						allotmntrotationnoEBean.getChsae02_amendment_number() };
			} catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.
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
				AllotmentOfRotationNumberEBean header=(AllotmentOfRotationNumberEBean) ob; 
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
				String xsdFilePath=xsdPath+"CHSAE02.xsd";
				
				XMLParsingUtility xml = new XMLParsingUtility();
				Object obj = xml.parse(xmlFilePath,xsdFilePath,CHSAE02Payload.class);
				
				CHSAE02Payload chpoi=(CHSAE02Payload) obj;
							
			
			//Document Class
				DocHdr docHeader=(DocHdr) chpoi.getDocumentHeader();
				
				RotationNumberAllotDtl rotnmdtl=(RotationNumberAllotDtl) chpoi.getRotationNumberAllotmentDetails();
								
				AllotmentOfRotationNumberSTEBean headerSt=new AllotmentOfRotationNumberSTEBean();
			 
				String pk = ModelUtil.getMaxValPK("PO_TH_CHSAE02_ALT_ROTNO_PCS_ST","CHSAE02_DOCUMENT_NUMBER", "ARN/", 10);
				String amndNumber = ModelUtil.getMaxValPK("PO_T_CHPOI13_PERMIT_PCS","CHPOI13_AMENDMENT_NUMBER","", 3);
				headerSt.setChsae02_document_number(pk);
				headerSt.setChsae02_amendment_number(amndNumber);
							
				headerSt.setSender_qualifier(docHeader.getSenderIdQualifier());
				headerSt.setSender_id(docHeader.getSenderId());
				headerSt.setReceiver_id(docHeader.getReceiverId());
				headerSt.setReceiver_id_qualifier(docHeader.getReceiverIdQualifier());
				headerSt.setVersion_number(docHeader.getVersionNumber());
				headerSt.setTest_production_flag(docHeader.getTestProductionFlag());
				headerSt.setControl_number(docHeader.getControlNumber());
				headerSt.setSent_date(docHeader.getSentDate());						
				headerSt.setChsae02_common_ref_number(docHeader.getPCSCommonRefNumber());
				headerSt.setMessage_id(docHeader.getMessageId());
				headerSt.setSent_time(docHeader.getSentTime());
				
				headerSt.setMessage_type(rotnmdtl.getMessageType());
				headerSt.setSite_id(rotnmdtl.getSiteID());
				headerSt.setImo_code(rotnmdtl.getIMOCode());
				headerSt.setVessel_code(rotnmdtl.getVesselCode());
				headerSt.setVoyage_no(rotnmdtl.getVoyageNo());
				headerSt.setIgm_no(rotnmdtl.getIGMNumber());
				headerSt.setIgm_date_s(rotnmdtl.getIGMDate());
				headerSt.setShipping_line_cd(rotnmdtl.getShippingLineCode());
				headerSt.setShipping_agent_code(rotnmdtl.getShipingAgentCode());
				headerSt.setRotation_no(rotnmdtl.getRotationNumber());
				headerSt.setRotation_dt_s(rotnmdtl.getRotationDate());
				headerSt.setAmmendment_status(rotnmdtl.getAmendmentStatus());
				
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
		* Method Name:			lookupDestinationCode
		* Date of Creation:		12-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To open lookup window.
		*
		********************************************************************/
	    @Override
		public Object lookupShippingAgentCode(Object obj) {
			Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' ORDER BY a.cmb_srl_no");

			ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

			return holder;
		}
	    /*********************************************************************
		*
		* Method Name:			lookUpVcn
		* Date of Creation:		06-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		String
		* Outputs:				String
		* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
		*
		********************************************************************/
	    
	    @Override
		public Object lookUpImoCode(Object ob) {
	    	Query query = em.createQuery("SELECT v FROM VesProCalINVEBean v");
						
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			
			return resultList;
		}

	  
		
		 /*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		21-MAY-2012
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
			
			AllotmentOfRotationNumberEBean allotmntrotationnoEBean = (AllotmentOfRotationNumberEBean) obj;

			 try{
					
			 if(allotmntrotationnoEBean.getMessage_type() == null || allotmntrotationnoEBean.getMessage_type().equals("") || allotmntrotationnoEBean.getMessage_type() !="F") 
					 {
				 allotmntrotationnoEBean.setMessage_type("F");
				 		
				 	
					 }
			 	allotmntrotationnoEBean.setChsae02_closure("N");
				allotmntrotationnoEBean.setChsae02_activity("N");
				allotmntrotationnoEBean.setMessage_type("F");
			
			 em.merge(allotmntrotationnoEBean);
			 em.flush();

			 return new String[] { "success", allotmntrotationnoEBean.getChsae02_document_number()};
			 } catch (Exception e) {
			 e.printStackTrace();
			 return new String[] { "err", e.getMessage() };
			 }
		}
		
		/*********************************************************************
		*
		* Method Name:			delete
		* Date of Creation:		21-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To delete a record from DataBase.
		* 
		********************************************************************/	
		@Override
		public Object delete(Object obj) {
			// TODO Auto-generated method stub
			
			AllotmentOfRotationNumberEBean allotmntrotationnoEBean=new AllotmentOfRotationNumberEBean();

			try {
				
				if(((String[])obj).length == 2){	 
 allotmntrotationnoEBean = em.find(AllotmentOfRotationNumberEBean.class, new AllotmentOfRotationNumberPK
				(((String[])obj)[0],((String[])obj)[1]));
					if (allotmntrotationnoEBean != null) {
						em.remove(allotmntrotationnoEBean);
						em.flush();
					}
				}
				

				// end of outer most if-else block.
				return new String[] { "success" };
			} catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
		}
		
		
		
		

		/*********************************************************************
		*
		* Method Name:			show
		* Date of Creation:		21-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To display records based on query
		*
		********************************************************************/	
		@Override
		public Object show(Object obj) {
			// TODO Auto-generated method stub
			// TODO Auto-generated method stub
			String[] ob = (String[])obj;		
			String user = (String)ob[0];
			Query query = em
					.createQuery(" SELECT a "
							+ " FROM AllotmentOfRotationNumberEBean a WHERE a.created_by = ?1 and a.chsae02_closure!=?2"
							+ " ORDER BY a.created_on DESC");
			query.setParameter(1, user);
			query.setParameter(2, "Y");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			return resultList;
		}
		/*********************************************************************
		*
		* Method Name:			showForAdd
		* Date of Creation:		21-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To display records based on query
		*
		********************************************************************/	
		@Override
		public Object showForAdd(Object obj) {
			// TODO Auto-generated method stub
			Object[] ob1 = (Object[]) obj;
			String user = (String) ob1[0];
			Date userLastLogindate = (Date) ob1[1];

			Query query = em
					.createQuery(" SELECT a FROM AllotmentOfRotationNumberEBean a "
							+ " WHERE a.created_by=?1 and a.created_on >=?2 "
							+" ORDER BY a.created_on DESC ");
			query.setParameter(1, user);
			query.setParameter(2, userLastLogindate);

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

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
			String imoCode = "%" + (String)ob[1] + "%";		
			String vesselCode = "%" + (String)ob[2].toUpperCase() + "%";	
			String voyageNo = "%" + (String)ob[3].toUpperCase() + "%";
			String igmNo = "%" + (String)ob[4] + "%";
			String igmDate= "%" + (String)ob[5] + "%";
			String shippingLineCd= "%" + (String)ob[6] + "%";
			String shippingAgentCode= "%" + (String)ob[7] + "%";
			String rotationNo= "%" + (String)ob[8] + "%";
			String rotationDt= "%" + (String)ob[9] + "%";
			String ammendmentStatus= "%" + (String)ob[10] + "%";
			String statusFlag = "%" + (String)ob[11] + "%";
			
			
			String queryStr = " SELECT a FROM AllotmentOfRotationNumberEBean a "
							+ " WHERE NVL(UPPER(a.site_id),' ') LIKE ?1 "
							+ " AND NVL(UPPER(a.imo_code),' ') LIKE ?2 "
							+ " AND NVL(UPPER(a.vessel_code),' ') LIKE ?3 "
							+ " AND NVL(UPPER(a.voyage_no),' ') LIKE ?4 "
							+ " AND NVL(UPPER(a.igm_no),' ') LIKE ?5 "
							+ " AND NVL(TO_CHAR(a.igm_date,'DD-MM-YYYY'),' ') LIKE ?6 "
							+ " AND NVL(UPPER(a.shipping_line_cd),' ') LIKE ?7 "
							+ " AND NVL(UPPER(a.shipping_agent_code),' ') LIKE ?8 "
							+ " AND NVL(UPPER(a.rotation_no),' ') LIKE ?9 "
							+ " AND NVL(TO_CHAR(a.rotation_dt,'DD-MM-YYYY'),' ') LIKE ?10 "
							+ " AND NVL(UPPER(a.ammendment_status),' ') LIKE ?11 "
							+ " AND NVL(UPPER(DECODE(a.status_flag,'D','Draft','S','Submit')),' ') LIKE ?12 "
							+ " AND a.chsae02_closure != 'Y' "
							+ " ORDER BY a.created_on DESC";
			
			
			/*String queryStr = this.getQuery("80", "EQL");*/
			
			Query query = em
					.createQuery(queryStr);
				
			query.setParameter(1, siteId);
			query.setParameter(2, imoCode);
			query.setParameter(3, vesselCode);
			query.setParameter(4, voyageNo);
			query.setParameter(5, igmNo);
			query.setParameter(6, igmDate);
			query.setParameter(7, shippingLineCd);
			query.setParameter(8, shippingAgentCode);
			query.setParameter(9, rotationNo);
			query.setParameter(10, rotationDt);
			query.setParameter(11, ammendmentStatus);
			query.setParameter(12, statusFlag);
			
			/*query.setParameter(7, "Y");*/
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			System.out.println(resultList);

			return resultList;
		}


		/*********************************************************************
		*
		* Method Name:			getByPK
		* Date of Creation:		21-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve a particular record by primary key
		*
		********************************************************************/	
		
		@Override
		public Object getByPK(Object obj) {
			// TODO Auto-generated method stub
			
			String[] pkValArry = (String[]) obj;

			AllotmentOfRotationNumberEBean allotmntrotationnoEBean = new AllotmentOfRotationNumberEBean();
			allotmntrotationnoEBean = em.find(AllotmentOfRotationNumberEBean.class,new AllotmentOfRotationNumberPK(pkValArry[0],pkValArry[1]));
			return allotmntrotationnoEBean;
		}


}
