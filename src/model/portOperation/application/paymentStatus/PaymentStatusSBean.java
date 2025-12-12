package model.portOperation.application.paymentStatus;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.application.vesselAssesmentOfCharge.ReqAsstOfVesselCharges;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;
import model.util.parse.XmlParser;




/**
 * Session Bean implementation class PaymentStatusSBean
 */
@Stateless
public class PaymentStatusSBean implements PaymentStatusSBeanRemote, PaymentStatusSBeanLocal{

	

	@PersistenceContext
	EntityManager em;
	
	public PaymentStatusSBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	  /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		15-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		PaymentStatusEBean paymentStatusEBean = (PaymentStatusEBean) obj;
   				
   		try {
   		//commented for using xmlKeyGeneration method by Prosenjit on 04.12.2012 as instructed by Subhabrata da.
   			/*String documentNumber = ModelUtil.getMaxValPK("PO_TH_PAYSTS_PCS","PAYSTS_DOCUMENT_NUMBER","PS/",10);*/
   			String documentNumber = ModelUtil.getKeyGenXML("PAYSTS","10","0");
   			
   			paymentStatusEBean.setPaysts_document_number(documentNumber);
   			paymentStatusEBean.setPaysts_amendment_number(String.valueOf(0));
   			paymentStatusEBean.setMessage_type("F");
   			paymentStatusEBean.setPaysts_closure("N");
   			paymentStatusEBean.setPaysts_activity("N");
   			
   			em.persist(paymentStatusEBean);
   			em.flush();
   			return new String[] { "success",paymentStatusEBean.getPaysts_document_number()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		15-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		PaymentStatusEBean paymentStatusEBean = (PaymentStatusEBean) obj;
   		
   		paymentStatusEBean.setMessage_type("F");
			paymentStatusEBean.setPaysts_closure("N");
			paymentStatusEBean.setPaysts_activity("N");
   		try {
   			em.merge(paymentStatusEBean);
   			em.flush();
   			return new String[] { "success",paymentStatusEBean.getPaysts_document_number()};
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
   	* Date of Creation:		15-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub
   		/*Query query = em
				.createQuery(" SELECT a "
						+ " FROM PaymentStatusEBean a "
						+ " ORDER BY a.paysts_document_number, a.paysts_amendment_number ");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;*/
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		15-MAY-2012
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
   		PaymentStatusEBean paymentStatusEBean = new PaymentStatusEBean();
   		paymentStatusEBean = em.find(PaymentStatusEBean.class,new PaymentStatusPK(pkValArry[0],pkValArry[1]));
   					
   		return paymentStatusEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		15-MAY-2012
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
   				.createQuery(" SELECT p FROM PaymentStatusEBean p "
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
			
			String delQuery="SELECT d FROM PaymentStatusSTEBean d";
			
			Query query = em.createQuery(delQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			for(int i=0;i<resultList.size();i++)
			{
				PaymentStatusSTEBean header=(PaymentStatusSTEBean)resultList.get(i);
				String docNumber=header.getPaysts_document_number();
				String amendNumber=header.getPaysts_amendment_number();
				
				PaymentStatusSTEBean gEntryOut=(PaymentStatusSTEBean) 
						em.find(PaymentStatusSTEBean.class,new PaymentStatusPK(docNumber,amendNumber));
				
				em.remove(gEntryOut);
								
			}			
			
			PaymentStatusEBean header=(PaymentStatusEBean) ob; 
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
			
			//String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			//String xsdFilePath=xsdPath+"PAYSTS-PaymentStatus.xsd";
			
			//XMLParsingUtility xml = new XMLParsingUtility();
			//Object obj = xml.parse(xmlFilePath,xsdFilePath,PaymentStatus.class);
			XmlParser xml = new XmlParser();
			Object obj = xml.parse(xmlFilePath,PaymentStatus.class);
			
			PaymentStatus payStat=(PaymentStatus) obj;
			
			/**following field added on 22.11.2012 by Prosenjit.**/
			PaymentStatus.DocumentHeader.DocumentReference docReference = (PaymentStatus.DocumentHeader.DocumentReference)payStat.getDocumentHeader().getDocumentReference();
			/**end of addition**/
			
			PaymentStatus.DocumentDetails.PaymentStatusDetails payStatDtl = (PaymentStatus.DocumentDetails.PaymentStatusDetails)payStat.getDocumentDetails().getPaymentStatusDetails();			
			PaymentStatusSTEBean headerSt=new PaymentStatusSTEBean();
			
			//String pk = ModelUtil.getMaxValPK("PO_TH_CHPOE11_GRNT_OUT_PCS_ST","CHPOE11_DOCUMENT_NUMBER", "PCS", 10);
			headerSt.setPaysts_document_number("PCS");
			headerSt.setPaysts_amendment_number("0");
			headerSt.setStatus_flag("S");
			
			headerSt.setCommon_ref_number(String.valueOf(payStat.getDocumentHeader().getDocumentReference().getCommonRefNumber()));
			headerSt.setPcs_client_time_s(String.valueOf(payStat.getDocumentSummary().getIssuedDateTime()));
			
			headerSt.setBill_number(payStatDtl.getBillNumber());
			//headerSt.setBank_reference_id(String.valueOf(payStatDtl.getBankReferenceId()));
			headerSt.setBank_reference_id(payStatDtl.getBankReferenceId());
			headerSt.setBank_transaction_status(payStatDtl.getBankTransactionStatus());
			headerSt.setBank_transaction_date_s(payStatDtl.getBankTransactionDate());
			headerSt.setPd_account_no(payStatDtl.getPDAccountNo());
			headerSt.setService_category(payStatDtl.getServiceCategory());
			headerSt.setGross_amount(String.valueOf(payStatDtl.getGrossAmount()));
			headerSt.setTds_amount(String.valueOf(payStatDtl.getTDSAmount()));
			headerSt.setNet_amount(String.valueOf(payStatDtl.getNetAmount()));
			
			/**new field added on 08.07.2013 by Prosenjit.**/
			headerSt.setRemarks(payStatDtl.getRemarks());
			headerSt.setVcn(payStatDtl.getVcn());
			/**end of addition.**/
			
			/**new field added on 22.11.2012 by Prosenjit.**/
			headerSt.setMessage_type(String.valueOf(docReference.getMessageType()));
			/**end of addition.**/
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			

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
	* Method Name:			filteredShow
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
  	// Filter search added by Prosenjit on 17.11.2012,as instructed by Suman da.
	@Override
	public Object filteredShow(Object obj) {
				
		String[] ob = (String[])obj;
		
		String queryStr = "SELECT p "
						+ " FROM PaymentStatusEBean p " +
						" WHERE UPPER(NVL(p.bill_number,' ')) LIKE ?1 " +
						" AND UPPER(NVL(p.bank_reference_id,' ')) LIKE ?2 " +
						" AND UPPER(NVL(p.bank_transaction_status,' ')) LIKE ?3 " +
						" AND NVL(TO_CHAR(p.bank_transaction_date,'DD-MM-RRRR'),' ') LIKE ?4 " +
						" AND UPPER(NVL(p.pd_account_no,' ')) LIKE ?5 " +
						" AND UPPER(NVL(p.service_category,' ')) LIKE ?6 " +
						" AND UPPER(NVL(p.gross_amount,'-999')) LIKE ?7 " +
						" AND UPPER(NVL(p.tds_amount,'-999')) LIKE ?8 " +
						" AND UPPER(NVL(p.net_amount,'-999')) LIKE ?9 " +
						" AND UPPER(NVL(DECODE(p.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?10 "
						+ "ORDER BY p.paysts_document_number, p.paysts_amendment_number desc ";
		
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);
		query.setParameter(8, ob[7]);
		query.setParameter(9, ob[8]);
		query.setParameter(10, ob[9]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;		
	}
}
