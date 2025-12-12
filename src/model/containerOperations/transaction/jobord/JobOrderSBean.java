package model.containerOperations.transaction.jobord;

import java.io.File;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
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
import model.util.parse.XmlParser;


/**
 * Session Bean implementation class GrantEntryOutwardSBean
 */
@Stateless
public class JobOrderSBean implements JobOrderSBeanRemote, JobOrderSBeanLocal{
	
	@PersistenceContext
	EntityManager em;
	
	public JobOrderSBean() {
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
   		
   		JobOrderEBean jobOrderEBean = (JobOrderEBean) obj;
				
		
		try {			
			String docNo = ModelUtil.getMaxValPK("CT_TH_JOBORD_PCS","JOBORD_DOCUMENT_NUMBER","JOD/",10);
			
			jobOrderEBean.setJobord_document_number(docNo);
			jobOrderEBean.setJobord_amendment_number("0");
			
			/* Sets Default Value - Start */
			jobOrderEBean.setJobord_closure("N");
			jobOrderEBean.setJobord_activity("N");
			jobOrderEBean.setMessage_type("F");
			/* Sets Default Value - End */
			
			// Detail
			if(jobOrderEBean.getJobOrderDtlEBeanList() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)jobOrderEBean.getJobOrderDtlEBeanList();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					JobOrderDtlEBean jobOrderDtlEBean = (JobOrderDtlEBean)detailList.get(ctr);

					/* Set Header Composite PKs here - Start */
					jobOrderDtlEBean.setJobord_document_number(jobOrderEBean.getJobord_document_number());
					jobOrderDtlEBean.setJobord_amendment_number(jobOrderEBean.getJobord_amendment_number());
					/* Set Header Composite PKs here - End */
					
					jobOrderDtlEBean.setJobord_dtl_srlno(Integer.toString(ctr + 1)); /* Set its own Composite PK here*/
					
					jobOrderDtlEBean.setMessage_type("F"); /* Sets Default Value */ 
				} // End of for-loop
			}// End of if-block.
			
			em.persist(jobOrderEBean);
			em.flush();
			return new String[] { "success",jobOrderEBean.getJobord_document_number() + "," + jobOrderEBean.getJobord_amendment_number()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.	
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
			.createQuery(" SELECT COUNT(jod.jobord_dtl_srlno) " 
				+ " FROM JobOrderDtlEBean jod "
				+ " WHERE jod.jobord_document_number = ?1 "
				+ " AND jod.jobord_amendment_number = ?2 ");
		
		query.setParameter(1, docNo);
		query.setParameter(2, ammendNo);
					
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return Integer.parseInt(resultList.get(0).toString());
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
   		JobOrderEBean jobOrderEBean = (JobOrderEBean) obj;
   		
   		
		
		/* Sets Default Value - Start */
		jobOrderEBean.setJobord_closure("N");
		jobOrderEBean.setJobord_activity("N");
		jobOrderEBean.setMessage_type("F");
		/* Sets Default Value - End */
		
		try {					
			// Detail
						if(jobOrderEBean.getJobOrderDtlEBeanList() != null)
						{
							/* Fetch Maximum Item Srl No. */
							int maxItemSrlNo = this.getMaxValItemSrlNo(jobOrderEBean.getJobord_document_number(),jobOrderEBean.getJobord_amendment_number());
							
							@SuppressWarnings("rawtypes")
							ArrayList detailList = (ArrayList)jobOrderEBean.getJobOrderDtlEBeanList();
							for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
							{
								JobOrderDtlEBean jobOrderDtlEBean = (JobOrderDtlEBean)detailList.get(ctr);

								/* Set Header Composite PKs here - Start */
								jobOrderDtlEBean.setJobord_document_number(jobOrderEBean.getJobord_document_number());
								jobOrderDtlEBean.setJobord_amendment_number(jobOrderEBean.getJobord_amendment_number());
								/* Set Header Composite PKs here - End */
								
								jobOrderDtlEBean.setJobord_dtl_srlno(Integer.toString(maxItemSrlNo + 1)); /* Set its own Composite PK here*/
								
								jobOrderDtlEBean.setMessage_type("F"); /* Sets Default Value */ 
							} // End of for-loop
						}// End of if-block.
						
						em.merge(jobOrderEBean);
						em.flush();
						return new String[] { "success",jobOrderEBean.getJobord_document_number() + "," + jobOrderEBean.getJobord_amendment_number()};
					} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   	// TODO Auto-generated method stub
		
   			try {
   				if(((String[])obj).length == 2)
   				{
   					JobOrderEBean jobOrderEBean = em.find(JobOrderEBean.class,new JobOrderPK(
   		                        ((String[])obj)[0],((String[])obj)[1]));
   					if(jobOrderEBean != null)
   					{
   					  em.remove(jobOrderEBean);
   					}
   				}
   				else
   				{	
   					JobOrderDtlEBean jobOrderDtlEBean = em.find(JobOrderDtlEBean.class,new JobOrderDtlPK(
   			                       ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
   					if(jobOrderDtlEBean != null)
   					{
   						em.remove(jobOrderDtlEBean);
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
						+ " FROM JobOrderEBean a "
						+ " ORDER BY a.jobord_document_number, a.jobord_amendment_number ");
   		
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
   		JobOrderEBean jobOrderEBean = em.find(JobOrderEBean.class,new JobOrderPK(
	            ((String[])obj)[0],((String[])obj)[1]));
		
		ModelUtil.loadData(jobOrderEBean.getJobOrderDtlEBeanList());
		
		return jobOrderEBean;
   	}
   	
   
   	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			
			JobOrderEBean header=(JobOrderEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			
			if(header.getXmlPathFileName()!=null)
			{
				try 
				{
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","#");
				} 
				catch (Exception e) 
				{
					e.printStackTrace();
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
			}
			//To get the last modified date of the given XML file
			File f= ModelUtil.getUploadFile(header.getXmlPathFileName(),key,"proj.server.xmlPath","#");
			Long lastModified = f.lastModified();
			//=====================================================
			String fileName=key+"#"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
	
			String xmlFilePath=path+"JobOrder.xml";
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"JobOrder.xsd";
			
			XmlParser parser = new XmlParser();
			JobOrderPayLoad jobOrder = (JobOrderPayLoad) parser.parse(xmlFilePath,JobOrderPayLoad.class);
			
			JobOrderPayLoad.DocumentHeader.DocumentReference documentReference = jobOrder.getDocumentHeader().getDocumentReference();
			
			
			
			JobOrderPayLoad.DocumentDetails.JobOrderHeader jobOrderHeader = jobOrder.getDocumentDetails().getJobOrderHeader();
			
			
			
			
			List<JobOrderPayLoad.DocumentDetails.JobOrderDetails.JobOrder> jobOrderList = jobOrder.getDocumentDetails().getJobOrderDetails().getJobOrder();
			
			JobOrderSTEBean headerSt=new JobOrderSTEBean();
			
			String pk = ModelUtil.getMaxValPK("CT_TH_JOBORD_PCS_ST","JOBORD_DOCUMENT_NUMBER", "PCS", 10);
			headerSt.setJobord_document_number(pk);
			headerSt.setJobord_amendment_number("0");
			headerSt.setSender_id(documentReference.getSenderID());
			headerSt.setJobord_common_ref_number(String.valueOf(documentReference.getCommonRefNumber()));
			//headerSt.setMessage_type(String.valueOf(documentReference.getMessageType()));
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			
			
			headerSt.setCfs_code(jobOrderHeader.getCFSCode());
			headerSt.setImo_no(	jobOrderHeader.getIMONumber());
			headerSt.setJob_order_date_s(String.valueOf(jobOrderHeader.getJobOrderDate()));
			headerSt.setJob_order_no(jobOrderHeader.getJobOrderNumber());
			headerSt.setJobord_closure("N");
			headerSt.setJobord_activity("N");
			headerSt.setMessage_type("F");
			headerSt.setPort_code(jobOrderHeader.getPortCode());
			headerSt.setStatus_flag("D");
			headerSt.setTerminal_op_code(jobOrderHeader.getDockOrTOCode());
			headerSt.setVcn(jobOrderHeader.getVCNNumber());
			headerSt.setVessel_code(jobOrderHeader.getCallSign());
			headerSt.setVessel_name(jobOrderHeader.getVesselName());
			headerSt.setVoyge_number(jobOrderHeader.getVoyageNumber());
			
			
			List detailList=new ArrayList();
			for(int i=0;i<jobOrderList.size();i++)
			{
				
				JobOrderSTDtlEBean jobOrderSTDtlEBean=new JobOrderSTDtlEBean();
				
				jobOrderSTDtlEBean.setCont_no(jobOrderList.get(i).getContainerNumber());
				jobOrderSTDtlEBean.setCont_type_code(jobOrderList.get(i).getContClassificationCode());
				jobOrderSTDtlEBean.setCreated_by(headerSt.getCreated_by());
				jobOrderSTDtlEBean.setCreated_on(headerSt.getCreated_on());
			//	jobOrderSTDtlEBean.setDate_of_shifting(date_of_shifting);
				jobOrderSTDtlEBean.setDate_of_shifting_s(String.valueOf(jobOrderList.get(i).getDateOfShifting()));
				jobOrderSTDtlEBean.setIso_code(jobOrderList.get(i).getContISOCode());
			//	jobOrderSTDtlEBean.setIssue_move_date(issue_move_date);
				jobOrderSTDtlEBean.setIssue_move_date_s(String.valueOf(jobOrderList.get(i).getDateOfIssue()));
				jobOrderSTDtlEBean.setJobord_amendment_number(headerSt.getJobord_amendment_number());
				jobOrderSTDtlEBean.setJobord_document_number(headerSt.getJobord_document_number());
				jobOrderSTDtlEBean.setJobord_dtl_srlno(Integer.toString(i + 1));
				jobOrderSTDtlEBean.setMessage_type("F");
				jobOrderSTDtlEBean.setScanning_status(jobOrderList.get(i).getScanningStatus());
				
				
				detailList.add(jobOrderSTDtlEBean);
			}
			if(detailList.size() > 0)
				headerSt.setJobOrderSTDtlEBeanList(detailList);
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
		
   		/*String jobord_document_number = "%" + (String)ob[0].toUpperCase() + "%";
   		String jobord_amendment_number = "%" + (String)ob[1].toUpperCase() + "%";
		String vcn = "%" + (String)ob[2].toUpperCase() + "%";
		String port_code = "%" + (String)ob[3].toUpperCase() + "%";		
		String terminal_op_code = "%" + (String)ob[4].toUpperCase() + "%";
		String cfs_code = "%" + (String)ob[5].toUpperCase() + "%";*/
		
		
		
		String queryStr ="SELECT a FROM JobOrderEBean a";
					
		queryStr += " WHERE " 
		        + " NVL(a.jobord_document_number,' ') LIKE ?1 "
				+ " AND a.jobord_amendment_number LIKE ?2 "
				+ " AND NVL(a.vcn,' ') LIKE ?3 " //AND
				+ " AND NVL(a.port_code,' ') LIKE ?4 "
				+ " AND NVL(a.terminal_op_code,' ') LIKE ?5 "	
				+ " AND NVL(a.cfs_code,' ') LIKE ?6 "
				+ " AND NVL(UPPER(DECODE(a.status_flag,'D','Draft','S','Submit')),' ') LIKE ?7 ";
				
		
		Query query = em
				.createQuery(queryStr);
		/*query.setParameter(1, jobord_document_number);
		query.setParameter(2, jobord_amendment_number);
		query.setParameter(3, vcn);
		query.setParameter(4, port_code);
		query.setParameter(5, terminal_op_code);		
		query.setParameter(6, cfs_code);*/
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
		
   		}
	/*********************************************************************
	*
	* Method Name:			populateOperationCodeLookup
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVcnDetails(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = "SELECT d FROM JobordVcnVWEBean d";
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	

}
