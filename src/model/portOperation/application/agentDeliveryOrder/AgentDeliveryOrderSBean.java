/*********************************************************************
*
* File Name:				AgentDeliveryOrderSBean.java
* Date of Creation:		    04-MAY-2012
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
package model.portOperation.application.agentDeliveryOrder;

import java.io.File;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrder.DocumentDetails;
import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrder.DocumentDetails.AgentDOSummary;
import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrder.DocumentDetails.AgentDOSummary.AgentDODetails;
import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrder.DocumentHeader;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class AgentDeliveryOrderSBean
 */
@Stateless
public class AgentDeliveryOrderSBean implements AgentDeliveryOrderSBeanRemote, AgentDeliveryOrderSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	String zero = "0";
	
	DateFormat  formatterYear = new SimpleDateFormat("yyyy");
    DateFormat  formatterMonth = new SimpleDateFormat("MM");
    DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
//    DateFormat ddMMyyyyHHMMSS = new SimpleDateFormat("ddMMyyyyHHMMSS");
    String year = formatterYear.format(new Date());
    String month = formatterMonth.format(new Date());
    private static DateFormat formatterHHMMSSYYYY = new SimpleDateFormat(
    		"ddMMyyyyHHmmss");	
    
	/**
     * Default constructor. 
     */
    public AgentDeliveryOrderSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-MAY-2012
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
		
		AgentDeliveryOrderEBean agentDelOrderEBean = (AgentDeliveryOrderEBean) obj;
		
		try
		{			
			//Records of Header Tab will be inserted into DB
		
			String docNumber = ModelUtil.getKeyGenXML("AGDORD","10","0");
			agentDelOrderEBean.setAgdord_document_number(docNumber);
			agentDelOrderEBean.setAgdord_ammendment_no("0");
			agentDelOrderEBean.setAgdord_document_name("AGENT DELIVERY ORDER");
			agentDelOrderEBean.setAgdord_document_type("AGDORD");
			agentDelOrderEBean.setRecord_type("F");
			
			//Records of Detail Tab will be inserted into DB
			if(agentDelOrderEBean.getAgentDeliveryOrderDtl() != null)
			{
				ArrayList detailList = (ArrayList)agentDelOrderEBean.getAgentDeliveryOrderDtl();
				
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					AgentDeliveryOrderDetailEBean detailEBean = (AgentDeliveryOrderDetailEBean)detailList.get(ctr);
					String s = detailEBean.getContainer_no();
					if(s != null){
						String upper = s.toUpperCase();
						detailEBean.setContainer_no(upper);
					}
					
					String recordNo = Integer.toString(ctr + 1);
					detailEBean.setAgdord_document_number(agentDelOrderEBean.getAgdord_document_number());
					detailEBean.setAgdord_ammendment_no(agentDelOrderEBean.getAgdord_ammendment_no());
					detailEBean.setRecord_number(recordNo);	
					detailEBean.setCreated_by(agentDelOrderEBean.getCreated_by());
					detailEBean.setCreated_on(agentDelOrderEBean.getCreated_on());
				}
			}
			
			em.persist(agentDelOrderEBean);
			em.flush();
			return new String[] { "success",agentDelOrderEBean.getAgdord_document_number()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
    /*********************************************************************
	*
	* Method Name:			getMaxRecordNo
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
	*
	********************************************************************/	
	
    private int getMaxRecordNo(String docNo, String ammendmentNo)
    {
    	Query query = em
		.createQuery("SELECT max(ad.record_number) "
					+ " FROM AgentDeliveryOrderDetailEBean ad "
					+ " where ad.agdord_document_number LIKE ?1 "
					+ " and ad.agdord_ammendment_no LIKE ?2 ");
    	
		query.setParameter(1, docNo);
		query.setParameter(2, ammendmentNo);
		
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
	* Method Name:			edit
	* Date of Creation:		04-MAY-2012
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
		
		AgentDeliveryOrderEBean agentDelOrderEBean = (AgentDeliveryOrderEBean) obj;
		
		try{			
			//Records of Header Tab will be modified into DB
			String docNumber = agentDelOrderEBean.getAgdord_document_number();
			String ammendmentNumber = agentDelOrderEBean.getAgdord_ammendment_no();
			
			if(agentDelOrderEBean.getRecord_type() == null || agentDelOrderEBean.getRecord_type() != "F")
			{
				agentDelOrderEBean.setRecord_type("F");
			}			
			
			//Records of Detail Tab will be modified into DB
			ArrayList detailList = (ArrayList)agentDelOrderEBean.getAgentDeliveryOrderDtl();
			if(detailList != null)
			{
				int maxRecNo = getMaxRecordNo(docNumber,ammendmentNumber);
			
				for(int ctr = 0;detailList !=null && ctr < detailList.size();ctr++)
				{					
					AgentDeliveryOrderDetailEBean detailEBean = (AgentDeliveryOrderDetailEBean)detailList.get(ctr);
					String s = detailEBean.getContainer_no();
					if(s != null){
						String upper = s.toUpperCase();
						detailEBean.setContainer_no(upper);
					}
					
					if((detailEBean.getAgdord_document_number() == null || detailEBean.getAgdord_document_number().equals(""))
							&& (detailEBean.getAgdord_ammendment_no() == null || detailEBean.getAgdord_ammendment_no().equals("")))
					{					
						detailEBean.setAgdord_document_number(docNumber);
						detailEBean.setAgdord_ammendment_no(ammendmentNumber);
						detailEBean.setRecord_number(Integer.toString((++maxRecNo)));
					}
				}// end of for loop.
			}// end of if block.
			em.merge(agentDelOrderEBean);
			em.flush();

			return new String[] { "success", docNumber};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		04-MAY-2012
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
				AgentDeliveryOrderEBean agentDelOrderEBean = em.find(AgentDeliveryOrderEBean.class, new AgentDeliveryOrderPK(((String[])obj)[0],((String[])obj)[1]));
				if(agentDelOrderEBean != null)
				{
				  em.remove(agentDelOrderEBean);
				}
			}
			else if(((String[])obj).length == 4)
			{
				String detailBeanName = ((String[])obj)[3];
								
				if(detailBeanName.equals("AgentDeliveryOrderDetailEBean"))
				{
					AgentDeliveryOrderDetailEBean agentDeliveryDetailEBean = em.find(AgentDeliveryOrderDetailEBean.class,new AgentDeliveryOrderDetailPK(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
	  				if(agentDeliveryDetailEBean != null)
	  				{
	  					em.remove(agentDeliveryDetailEBean);
	  				}
				}
			}// end of outer most if-else block.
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
	* Date of Creation:		05-MAY-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		18-JUNE-2012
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
		
		String docNo = (String)ob[0];
		String ammNo = (String)ob[1];
		String vcn = (String)ob[2];
		String callSignVcode = (String)ob[3];
		String imoNumber = (String)ob[4];
		String statFlag = (String)ob[5];
				
		if(docNo.equals(""))
			docNo = docNo + "%";
		else
			docNo = "%"+docNo+"%";
		
		if(ammNo.equals(""))
			ammNo = ammNo + "%";
		else
			ammNo = "%"+ammNo+"%";
		
		if(vcn.equals(""))
			vcn = vcn + "%";
		else
			vcn = "%"+vcn+"%";
		
		if(callSignVcode.equals(""))
			callSignVcode = callSignVcode + "%";
		else
			callSignVcode = "%"+callSignVcode+"%";
		
		if(imoNumber.equals(""))
			imoNumber = imoNumber + "%";
		else
			imoNumber = "%"+imoNumber+"%";
		
		if(statFlag.equals(""))
			statFlag = statFlag + "%";
		else
			statFlag = "%"+statFlag+"%";
		
		Query query = em
				.createQuery(" SELECT a "
						+ " FROM AgentDeliveryOrderEBean a "						
						+ " WHERE a.status_flag IN ('D','S')"
						+ " AND UPPER(a.agdord_document_number) LIKE ?1 " 
						+ " AND UPPER(a.agdord_ammendment_no) LIKE ?2 "
						+ " AND UPPER(a.vcn) LIKE ?3 "
						+ " AND UPPER(a.call_sign_vessel_code) LIKE ?4 "
						+ " AND UPPER(a.imo_number) LIKE ?5 "
						+ " AND UPPER(DECODE(a.status_flag,'D','Draft','S','Submit')) LIKE ?6 "
						+ " ORDER BY a.agdord_document_number");
		
		query.setParameter(1, docNo.toUpperCase());
		query.setParameter(2, ammNo.toUpperCase());
		query.setParameter(3, vcn.toUpperCase());
		query.setParameter(4, callSignVcode.toUpperCase());
		query.setParameter(5, imoNumber.toUpperCase());
		query.setParameter(6, statFlag.toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		int size = resultList.size();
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
		
		AgentDeliveryOrderEBean agentDelOrderEBean = new AgentDeliveryOrderEBean();
		agentDelOrderEBean = em.find(AgentDeliveryOrderEBean.class, new AgentDeliveryOrderPK(pkValArry[0],pkValArry[1]));
		
		ModelUtil.loadData(agentDelOrderEBean.getAgentDeliveryOrderDtl());		
				
		return agentDelOrderEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			checkBLNoAdd
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Boolean checkBLNoAdd(Object obj) 
	{
		AgentDeliveryOrderEBean agentDeliveryOrderEBean = (AgentDeliveryOrderEBean) obj;
		String BLNo = agentDeliveryOrderEBean.getBill_of_lading_no();
		Date BLDate = agentDeliveryOrderEBean.getBill_of_lading_date();
		
		Query query = em
				.createQuery(" SELECT a FROM AgentDeliveryOrderEBean a "
						+ " WHERE a.bill_of_lading_no=?1 "
						+ " and a.bill_of_lading_date=?2");
		
		query.setParameter(1, BLNo);
		query.setParameter(2, BLDate);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult > 0)
			return true;
		else			
			return false;
	}
	
	/*********************************************************************
	*
	* Method Name:			checkBLNoEdit
	* Date of Creation:		15-June-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Boolean checkBLNoEdit(Object obj) 
	{
		AgentDeliveryOrderEBean agentDeliveryOrderEBean = (AgentDeliveryOrderEBean) obj;
		String BLNo = agentDeliveryOrderEBean.getBill_of_lading_no();
		Date BLDate = agentDeliveryOrderEBean.getBill_of_lading_date();
		String documentNo = agentDeliveryOrderEBean.getAgdord_document_number();
		String ammendNo = agentDeliveryOrderEBean.getAgdord_ammendment_no();
		
		Query query = em
				.createQuery(" SELECT a.agdord_document_number,a.agdord_ammendment_no "
						+ " FROM AgentDeliveryOrderEBean a "
						+ " WHERE a.bill_of_lading_no=?1 "
						+ " and a.bill_of_lading_date=?2");
		
		query.setParameter(1, BLNo);
		query.setParameter(2, BLDate);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult > 0)
		{
			Object[] resArr = (Object[])resultList.get(0);
					
			String docNo = resArr[0].toString();
			String ammNo = resArr[1].toString();
			
			if((docNo.equals(documentNo)) && (ammNo.equals(ammendNo)))
				return false;
			return true;
		}
		else			
			return false;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePackageCodeLookup
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePackageCodeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT p "
						+ " FROM PCSPackageTypeEBean p where p.del_flag=?1 "
						+ " ORDER BY p.package_type_code");
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateContainerISOCodeLookup
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateContainerISOCodeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT c "
						+ " FROM ContainerISOCodeEBean c where c.del_flag=?1 "
						+ " ORDER BY c.cmb_srl_no");
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateVIAVCNLookup
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVIAVCNLookup(Object obj) {
		Query query = em.createQuery("SELECT p "
						+ " FROM PortInfoViewEBean p"
						+ " ORDER BY p.imo_number");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePortLoadingLookup
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortLoadingLookup(Object obj) {
		Query query = em
				.createQuery("SELECT p "
						+ " FROM PortEBean p where p.del_flag !=?1 "
						+ " ORDER BY p.cmb_srl_no");
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populatePortDischargeLookup
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortDischargeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT p "
						+ " FROM PortEBean p where p.del_flag !=?1 "
						+ " ORDER BY p.cmb_srl_no");
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateCHACodeLookup
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCHACodeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT a "
						+ " FROM AgentRegistrationEBean a where a.del_flag !=?1 "
						+ " ORDER BY a.cmb_srl_no");
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateIECodeLookup
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIECodeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT a "
						+ " FROM AgentRegistrationEBean a where a.del_flag !=?1 "
						+ " ORDER BY a.cmb_srl_no");
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To upload XML
	*
	********************************************************************/
	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try 
		{
			AgentDeliveryOrderEBean header=(AgentDeliveryOrderEBean) ob; 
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

//			String xmlFilePath=path+"AGDORD.xml";
			String xmlFilePath=path+header.getXmlPathFileName();
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"AGDORD-AgentDeliveryOrder2.xsd";
			
			XmlParser parser = new XmlParser();
			AgentDeliveryOrder agentDelivery = (AgentDeliveryOrder) parser.parse(xmlFilePath,AgentDeliveryOrder.class);
			
			AgentDeliveryOrder.DocumentHeader docHr = (AgentDeliveryOrder.DocumentHeader)agentDelivery.getDocumentHeader();
			AgentDeliveryOrder.DocumentDetails docDetails=(AgentDeliveryOrder.DocumentDetails)agentDelivery.getDocumentDetails();
			AgentDeliveryOrder.DocumentSummary docSummery=(AgentDeliveryOrder.DocumentSummary)agentDelivery.getDocumentSummary();
			
			DocumentHeader.DocumentReference docRef = (DocumentHeader.DocumentReference)docHr.getDocumentReference();
			DocumentHeader.DocumentExchangeDetails docExc = (DocumentHeader.DocumentExchangeDetails)docHr.getDocumentExchangeDetails();
			AgentDeliveryOrder.DocumentDetails.AgentDOHeader docTranHdr = (AgentDeliveryOrder.DocumentDetails.AgentDOHeader)docDetails.getAgentDOHeader();
			
			AgentDeliveryOrderSTEBean headerSt=new AgentDeliveryOrderSTEBean();		
			List<AgentDeliveryOrderDetailSTEBean> detailStList = new ArrayList<AgentDeliveryOrderDetailSTEBean>();
			
			//========XML Parsing For Header Tab==============
			
			//For Composite Primary Key Of Header Tab In DB
			headerSt.setAgdord_document_number("PCS");
			headerSt.setAgdord_ammendment_no("0");
			
			//Set data in Header Tab from Document Reference Portion of XML
			headerSt.setAgdord_document_name(docRef.getDocumentName());
			headerSt.setAgdord_document_type(docRef.getDocumentType());
			headerSt.setAgdord_common_ref_number(String.valueOf(docRef.getCommonRefNumber()));
			
			//Set data in Header Tab from Document Details->AgentDOHeader Portion of XML
			headerSt.setRecord_type(docTranHdr.getRecordType());
			headerSt.setDelivery_order_number(docTranHdr.getDeliveryOrderNumber());
			try{
				String delOrderDt = String.valueOf(docTranHdr.getDeliveryOrderDate());
				if(delOrderDt.length() == 7)delOrderDt = zero.concat(delOrderDt);
				headerSt.setDelivery_order_date(ddMMyyyy.parse(delOrderDt));
			}
			catch(Exception e1)
			{
				e1.printStackTrace();
			}
			headerSt.setDelivery_order_for_examination(docTranHdr.getDeliveryOrderExamination());
			try{
				String validUpto = String.valueOf(docTranHdr.getValidUpTo());
				if(validUpto.length() == 7)validUpto = zero.concat(validUpto);
				headerSt.setValidity_period_up_to(ddMMyyyy.parse(validUpto));
			}
			catch(Exception e2)
			{
				e2.printStackTrace();
			}
			headerSt.setVcn(docTranHdr.getVCN());
			headerSt.setImo_number(docTranHdr.getIMONumber());
			headerSt.setCall_sign_vessel_code(docTranHdr.getCallSign());
			headerSt.setVoyage_number(docTranHdr.getVoyageNumber());
			headerSt.setForeign_costal(docTranHdr.getForeignCoastalFlag());
			headerSt.setIgm_number(String.valueOf(docTranHdr.getIGMNumber()));
			try{
				String igmDt = String.valueOf(docTranHdr.getIGMDate());
				if(igmDt.length() == 7)igmDt = zero.concat(igmDt);
				headerSt.setIgm_date(ddMMyyyy.parse(igmDt));
			}catch(Exception e3)
			{
				e3.printStackTrace();
			}
			headerSt.setIgm_line_number(String.valueOf(docTranHdr.getIGMLineNumber()));
			headerSt.setIgm_sub_line_number(String.valueOf(docTranHdr.getIGMSubLineNumber()));
			headerSt.setBill_of_lading_no(docTranHdr.getBillLadingNo());
			try{
				String billLadingDt = String.valueOf(docTranHdr.getBillLadingDate());
				if(billLadingDt.length() == 7)billLadingDt = zero.concat(billLadingDt);
				headerSt.setBill_of_lading_date(ddMMyyyy.parse(billLadingDt));
			}catch(Exception e4)
			{
				e4.printStackTrace();
			}
			headerSt.setHouse_bill_of_lading(docTranHdr.getHouseBillLadingNumber());
			try{
				String houseBillLadingDt = String.valueOf(docTranHdr.getHouseBillLadingDate());
				if(houseBillLadingDt.length()==7)houseBillLadingDt = zero.concat(houseBillLadingDt);
				headerSt.setHouse_bill_of_lading_date(ddMMyyyy.parse(houseBillLadingDt));
			}catch(Exception e5)
			{
				e5.printStackTrace();
			}
			
			
			//Set data in Header Tab from DocumentSummary Portion of XML
			try{
				String msgTrlDt = String.valueOf(docSummery.getIssuedDateTime());
				if(msgTrlDt.length() == 13)msgTrlDt = zero.concat(msgTrlDt);
				Date msgTrlDate = formatterHHMMSSYYYY.parse(msgTrlDt);
				headerSt.setMsg_trailer_date(msgTrlDate);
			}catch(Exception e6)
			{
				e6.printStackTrace();
			}
			try{
				Date pcsTime = new Date(lastModified);
				headerSt.setPcs_client_time(pcsTime);
			}catch(Exception e7)
			{
				e7.printStackTrace();
			}
						
			headerSt.setStatus_flag("S");
			headerSt.setAdo_activity("N");
			headerSt.setAdo_closure("N");
			
			//For Handling Detail Data
			DocumentDetails.AgentDOSummary docTranDtl = (DocumentDetails.AgentDOSummary)docDetails.getAgentDOSummary();
			
			List<AgentDOSummary.AgentDODetails> transList = (ArrayList<AgentDOSummary.AgentDODetails>)docTranDtl.getAgentDODetails() ;
			
			//Detail Portion
			int i=1;
			for(AgentDOSummary.AgentDODetails trans: transList)
			{
				AgentDeliveryOrderDetailSTEBean detailSt = new AgentDeliveryOrderDetailSTEBean();
				
				detailSt.setAgdord_document_number(headerSt.getAgdord_document_number());
				detailSt.setAgdord_ammendment_no(headerSt.getAgdord_ammendment_no());
				detailSt.setRecord_number(Integer.toString(i));
				
				detailSt.setName_of_consignee(trans.getNameofConsignee());
				detailSt.setConsignee_address_1(trans.getConsigneeAddress1());
				detailSt.setConsignee_address_2(trans.getConsigneeAddress2());
				detailSt.setConsignee_city(trans.getConsigneeCity());
				detailSt.setConsignee_state(trans.getConsigneeState());
				detailSt.setContainerised(trans.getContainerised());
				detailSt.setPort_of_loading(trans.getPortOfLoading());
				detailSt.setPort_of_discharge(trans.getPortOfDischarge());
				detailSt.setContainer_no(trans.getContainerNo());
				detailSt.setContainer_iso_code(trans.getContISOCode());
				detailSt.setCargo_description(trans.getCargoDescription());
				detailSt.setNumber_of_packages(String.valueOf(trans.getNumberOfPackages()));
				detailSt.setPackage_code(trans.getPackageCode());
				detailSt.setMarks_and_numbers(trans.getMarksAndNumbers());
				detailSt.setFreight_paid(trans.getFreightPaid());
				detailSt.setReceipt_number(trans.getReceiptNumber());
				try{
					String recpDate = String.valueOf(trans.getReceiptDate());
					if(recpDate.length() == 7)recpDate = zero.concat(recpDate);
					detailSt.setReceipt_date(ddMMyyyy.parse(recpDate));
				}catch(Exception e8)
				{
					e8.printStackTrace();
				}
				detailSt.setStamp_duty(trans.getStampDuty());
				detailSt.setStamp_duty_paid(String.valueOf(trans.getStampDutyPaidAmount()));
				try{
					String stampDutyPaid = String.valueOf(trans.getStampDutyPaidDate());
					if(stampDutyPaid.length() == 7)stampDutyPaid = zero.concat(stampDutyPaid);
					detailSt.setStamp_duty_paid_date(ddMMyyyy.parse(stampDutyPaid));
				}catch(Exception e9)
				{
					e9.printStackTrace();
				}
				
				detailSt.setDelivery_to(trans.getDeliveryToAgent());
				detailSt.setAuthorisation_code_of_agent(trans.getAuthCodeOfAgent());
				detailSt.setCha_code(trans.getCHACode());
				detailSt.setTotal_gross_weight(String.valueOf(trans.getTotalGrossWeight()));
				detailSt.setDirect_transit(trans.getDirectOrTransit());
				detailSt.setStage(trans.getStage());
				detailSt.setIe_code(trans.getIECode());
				detailSt.setCreated_by(header.getCreated_by());
				detailSt.setCreated_on(header.getCreated_on());
				i++;
				detailStList.add(detailSt);
			}
			headerSt.setAgentDeliveryOrderDtlSt(detailStList);
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());	
			
			System.out.print(headerSt.getIgm_number());
			
			em.persist(headerSt);
			em.flush();
			return new String[] {"success", ""};
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return new String[] {"err", e.getMessage() };
		}
	}
}
			
		
	
	