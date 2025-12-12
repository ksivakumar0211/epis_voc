
/*********************************************************************
*
* File Name:				DailyTransactionSummarySBean.java
* Date of Creation:		    16-MAY-2012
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

package model.portOperation.application.dailyTransactionSummary;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.vesselProfile.VesselProfileEBean;

import model.portOperation.application.dailyTransactionSummary.DailyTransaction.DocumentDetails;
import model.portOperation.application.dailyTransactionSummary.DailyTransaction.DocumentDetails.DailyTransSumDetails;
import model.portOperation.application.dailyTransactionSummary.DailyTransaction.DocumentHeader;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.systemAdministration.master.accessKey.AccessKeyEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class DailyTransactionSummarySBean
 */
@Stateless
public class DailyTransactionSummarySBean implements DailyTransactionSummarySBeanRemote, DailyTransactionSummarySBeanLocal {

	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
    public DailyTransactionSummarySBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			lookUpPortCode
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To open lookup window.
	*
	********************************************************************/
    
    @Override
	public Object lookUpPortCode(Object ob) {

		/*Query query = em.createQuery("SELECT p FROM PortEBean p WHERE p.del_flag= ?1 ORDER BY p.cmb_srl_no ");*/
    	Query query = em.createQuery("SELECT p FROM PortEBean p WHERE p.del_flag= ?1");
		query.setParameter(1,"N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
    
    
    
    /*********************************************************************
    *
    * Method Name:			Detail Lookup
    * Date of Creation:		24-MAY-2012
    * Author Name:			Data Core India Pvt. Ltd.
    * Inputs Params:		Object
    * Outputs:				Object
    * Purpose:				To open lookup window in the details table.
    *
    ********************************************************************/
    
    public Object lookUpVcn(Object ob) {
    	
    	Query query = em.createQuery("SELECT v FROM VesProCalINVEBean v");//VesProCalINVEBean is basically a View
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		return resultList;
    	
    }
    		
    /*public Object lookUpVcn(Object ob) {

		//Query query = em.createQuery("SELECT c FROM CALINVEBean, VS_TH_VESPRO_VESSEL_DETAILS v c WHERE c.del_flag= ?1 ORDER BY c.cmb_srl_no ");
		//query.setParameter(1,"N");
		
		//Select a.CALINV_VCN, b.VESSEL_NAME, IMO_NO from PO_T_CALINV_PCS a, VS_TH_VESPRO_VESSEL_DETAILS b where a.CALINV_CLOSURE!='Y' and a.IMO_NUMBER=B.IMO_NO
		
		//String[] param = (String[])ob;
		
		Connection conn = ModelUtil.getDSConnection();

		PreparedStatement pstmt = null;
		
		String sql = "Select a.CALINV_VCN,a.IMO_NUMBER,b.VESSEL_NAME" + 
					 "from PO_T_CALINV_PCS a, VS_TH_VESPRO_VESSEL_DETAILS b" +
					 "where a.CALINF_CLOSURE!='Y' and a.IMO_NUMBER=B.IMO_NUMBER";
		
//		String sql = " SELECT a.*, (SELECT COUNT(*) FROM TC_SA_MH_USER_ACCESS ua WHERE ua.USERID = ? AND ua.ACCESS_KEY = a.ACCESS_KEY) status, "
//				+ " (SELECT u.SRL_NO FROM TC_SA_MH_USER_ACCESS u WHERE u.USERID = ? AND u.ACCESS_KEY = a.ACCESS_KEY) srlNo"
//				+ " FROM TC_M_ACCESS_KEY_MASTER a " 
//				+ " WHERE a.module_id = ? " 
//				+ " AND a.pageid IN (SELECT p.pageid FROM TC_SA_MH_PAGES p WHERE p.parentpageid = ? ) " 
//				+ " OR a.pageid = ? " 
//				+ " ORDER BY a.access_key_desc ";
		
		try {
			pstmt = conn.prepareStatement(sql);
			
//			pstmt.setString(1, param[2]); // Set User ID.
//			pstmt.setString(2, param[2]); // Set User ID.
//			pstmt.setString(3, param[0]); // Set Module ID.
//			pstmt.setString(4, param[1]); // Set Page ID.
//			pstmt.setString(5, param[1]); // Set User ID.
			
			//pstmt.setString(1, "Y");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = new ArrayList<Object>(); 
		
		try {
			CALINVEBean calInvEBean;
			VesselProfileEBean vesselProfEBean;
			DailyTransactionSummaryDtlEBean dailyTranSumDtlEBean;
			
			ResultSet rs = null;
			boolean r = pstmt.execute();
			if(r){ // that is if(r==true)
				rs = pstmt.getResultSet();
				while(rs != null && rs.next())
				{
//					calInvEBean = new CALINVEBean();//Fetched Table
//					vesselProfEBean = new VesselProfileEBean();//Fetched Table
					
					dailyTranSumDtlEBean = new DailyTransactionSummaryDtlEBean();//Storing Table
					
					String via = rs.getString(1);
					String imono = rs.getString(2);
					String accessKeyDesc = rs.getString(3);
					String pageId = rs.getString(4);
					String moduleId = rs.getString(5);
					
					String status = rs.getString(6);
					String srlNo = rs.getString(7);
					
					accessKeyEBean.setMaster_id(masterId);
					accessKeyEBean.setAccess_key(accessKey);
					accessKeyEBean.setAccess_key_desc(accessKeyDesc);
					accessKeyEBean.setPageid(pageId);
					accessKeyEBean.setModule_id(moduleId);
					
					accessKeyEBean.setGrantAccessKeyStatus(status);
					accessKeyEBean.setSrlNo(srlNo);
					accessKeyEBean.setUserId(param[2]);// Set the User ID
				
					resultList.add(accessKeyEBean);
				}// End Of While Loop.
			}// End of If-Block.
			if(rs != null)
				rs.close();
			pstmt.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}// End Of Try-Catch Block.
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}// End Of Try-Catch Block.
		
		return resultList; 
		
	}
   */
    
    /*********************************************************************
	*
	* Method Name:			lookUpPartyCode
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To open lookup window.
	*
	********************************************************************/
    
    @Override
	public Object lookUpPartyCode(Object ob) {

		Query query = em.createQuery("SELECT p FROM AgentRegistrationEBean p WHERE p.del_flag= ?1 ORDER BY p.cmb_srl_no ");
		query.setParameter(1,"N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		return resultList;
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
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		
		DailyTransactionSummaryHdrEBean dailyTranSummaryHdrEBean = (DailyTransactionSummaryHdrEBean) obj;
		
		try
		{			
			//Records of Header Tab will be inserted into DB
			
			String docNumber = ModelUtil.getMaxValPK("PO_TH_DLYSUM_PCS","DLYSUM_DOCUMENT_NUMBER","DS/",10);
			
			
			String amndNumber = ModelUtil.getMaxValPK("PO_TD_DLYSUM_PCS","DLYSUM_AMENDMENT_NUMBER","", 3);
						
			dailyTranSummaryHdrEBean.setDlysum_document_number(docNumber);
			dailyTranSummaryHdrEBean.setDlysum_amendment_number(amndNumber);
			dailyTranSummaryHdrEBean.setRecord_type("F");
			dailyTranSummaryHdrEBean.setDlysum_closure("N");
			dailyTranSummaryHdrEBean.setDlysum_activity("N");
			
			//Records of Detail Tab will be inserted into DB
			if(dailyTranSummaryHdrEBean.getDailyTransactionSummaryDtl() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)dailyTranSummaryHdrEBean.getDailyTransactionSummaryDtl();
				
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					DailyTransactionSummaryDtlEBean detailEBean = (DailyTransactionSummaryDtlEBean)detailList.get(ctr);
					detailEBean.setVcn(detailEBean.getCalinv_vcn());
					detailEBean.setImo_no(detailEBean.getImo_number());
	
					String dtsNumber = Integer.toString(ctr + 1);//Incremented for the detail table
					detailEBean.setDlysum_document_number((dailyTranSummaryHdrEBean.getDlysum_document_number()));
					detailEBean.setDlysum_amendment_number((dailyTranSummaryHdrEBean.getDlysum_amendment_number()));
					detailEBean.setDts_number(dtsNumber);
					
					detailEBean.setCreated_by(dailyTranSummaryHdrEBean.getCreated_by());
					detailEBean.setCreated_on(dailyTranSummaryHdrEBean.getCreated_on());
				}
			}
			
			em.persist(dailyTranSummaryHdrEBean);
			em.flush();
			return new String[] { "success",dailyTranSummaryHdrEBean.getDlysum_document_number()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
    /**********************************************************************
	*
	* Method Name:			getMaxRecordNo
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
	*
	*********************************************************************/	
	
    private int getMaxDtsNo(String docNo, String ammendmentNo)
    {
    	Query query = em
		.createQuery("SELECT max(ds.dts_number) "
					+ " FROM DailyTransactionSummaryDtlEBean ds "
					+ " where ds.dlysum_document_number LIKE ?1 "
					+ " and ds.dlysum_amendment_number LIKE ?2 ");
    	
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
	* Date of Creation:		16-MAY-2012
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
		
		DailyTransactionSummaryHdrEBean dailyTranSummaryHdrEBean = (DailyTransactionSummaryHdrEBean) obj;
		
		try{			
			//Records of Header Tab will be modified into DB
			String docNumber = dailyTranSummaryHdrEBean.getDlysum_document_number();
			String ammendmentNumber = dailyTranSummaryHdrEBean.getDlysum_amendment_number();
			
			dailyTranSummaryHdrEBean.setRecord_type("F");
			dailyTranSummaryHdrEBean.setDlysum_closure("N");
			dailyTranSummaryHdrEBean.setDlysum_activity("N");
			
			/*if(dailyTranSummaryHdrEBean.getRecord_type() == null || dailyTranSummaryHdrEBean.getRecord_type() != "F")
			{
				dailyTranSummaryHdrEBean.setRecord_type("F");
			}			*/
			
			//Records of Detail Tab will be modified into DB
			ArrayList detailList = (ArrayList)dailyTranSummaryHdrEBean.getDailyTransactionSummaryDtl();
			if(detailList != null)
			{
				int maxDtsNo = getMaxDtsNo(docNumber,ammendmentNumber);
			
				for(int ctr = 0;detailList !=null && ctr < detailList.size();ctr++)
				{					
					DailyTransactionSummaryDtlEBean detailEBean = (DailyTransactionSummaryDtlEBean)detailList.get(ctr);
					detailEBean.setVcn(detailEBean.getCalinv_vcn());
					detailEBean.setImo_no(detailEBean.getImo_number());
					
					if((detailEBean.getDlysum_document_number() == null || detailEBean.getDlysum_document_number().equals(""))
							&& (detailEBean.getDlysum_amendment_number() == null || detailEBean.getDlysum_amendment_number().equals("")))
					{					
						detailEBean.setDlysum_document_number(docNumber);
						detailEBean.setDlysum_amendment_number(ammendmentNumber);
						detailEBean.setDts_number(Integer.toString((++maxDtsNo)));
					}
				}// end of for loop.
			}// end of if block.
			em.merge(dailyTranSummaryHdrEBean);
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
	* Date of Creation:		16-MAY-2012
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
				DailyTransactionSummaryHdrEBean dailyTranSummaryHdrEBean = em.find(DailyTransactionSummaryHdrEBean.class, new DailyTransactionSummaryHdrPK(((String[])obj)[0],((String[])obj)[1]));
				if(dailyTranSummaryHdrEBean != null)
				{
				  em.remove(dailyTranSummaryHdrEBean);
				}
			}
			else if(((String[])obj).length == 4)
			{
				String detailBeanName = ((String[])obj)[3];
								
				if(detailBeanName.equals("DailyTransactionSummaryDtlEBean"))
				{
					DailyTransactionSummaryDtlEBean dailyTransactionDetailEBean = em.find(DailyTransactionSummaryDtlEBean.class,new DailyTransactionSummaryDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
	  				if(dailyTransactionDetailEBean != null)
	  				{
	  					em.remove(dailyTransactionDetailEBean);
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
		Query query = em.createQuery(" SELECT d "	+ " FROM DailyTransactionSummaryHdrEBean d");
		//Query query = em.createQuery("SELECT d FROM DailyTransactionSummaryHdrEBean d ORDER BY d.created_on DESC");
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
		
		String bankCode = "%" + (String)ob[0].toUpperCase() + "%";
		String portCode = "%" + (String)ob[1].toUpperCase() + "%";
		String portAccntNo = "%" + (String)ob[2].toUpperCase() + "%";
		String creditedAmt = "%" + (String)ob[3].toUpperCase() + "%";
		String debitedAmt = "%" + (String)ob[4].toUpperCase() + "%";
		String balanceAmt = "%" + (String)ob[5].toUpperCase() + "%";
		String chequeDepositeNotCredit = "%" + (String)ob[6].toUpperCase() + "%";
		String dateOfTrans = "%" + (String)ob[7].toUpperCase() + "%";
		String msgGenerationDate = "%" + (String)ob[8].toUpperCase() + "%";
		String msgGenerationTime = "%" + (String)ob[9].toUpperCase() + "%";
		String statusFlag = "%" + (String)ob[10] + "%";
		
		
		String queryStr = " SELECT d  FROM DailyTransactionSummaryHdrEBean d "
						+ " WHERE NVL(UPPER(d.bank_code),' ') LIKE ?1 "
						+ " AND NVL(UPPER(d.port_code),' ') LIKE ?2 "
						+ " AND NVL(UPPER(d.port_accnt_no),' ') LIKE ?3 "
						+ " AND NVL(UPPER(d.credited_amt),' ') LIKE ?4 "
						+ " AND NVL(UPPER(d.debited_amt),' ') LIKE ?5 "
						+ " AND NVL(UPPER(d.balance_amt),' ') LIKE ?6 "
						+ " AND NVL(UPPER(d.cheque_deposite_not_credite),' ') LIKE ?7 "
						+ " AND NVL(TO_CHAR(d.date_of_trans,'DD-MM-YYYY'),' ') LIKE ?8 "
						+ " AND NVL(TO_CHAR(d.msg_generation_date,'DD-MM-YYYY'),' ') LIKE ?9 "
						+ " AND NVL(TO_CHAR(d.msg_generation_time,'DD-MM-YYYY'),' ') LIKE ?10 "
						+ " AND NVL(UPPER(DECODE(d.status_flag,'D','Draft','S','Submit')),' ') LIKE ?11 ";
		
		Query query = em
				.createQuery(queryStr);
			
		query.setParameter(1, bankCode);
		query.setParameter(2, portCode);
		query.setParameter(3, portAccntNo);
		query.setParameter(4, creditedAmt);
		query.setParameter(5, debitedAmt);
		query.setParameter(6, balanceAmt);
		query.setParameter(7, chequeDepositeNotCredit);
		query.setParameter(8, dateOfTrans);
		query.setParameter(9, msgGenerationDate);
		query.setParameter(10, msgGenerationTime);
		query.setParameter(11,statusFlag);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		System.out.println(resultList);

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
		
		DailyTransactionSummaryHdrEBean dailyTranSummaryHdrEBean = new DailyTransactionSummaryHdrEBean();
		dailyTranSummaryHdrEBean = em.find(DailyTransactionSummaryHdrEBean.class, new DailyTransactionSummaryHdrPK(pkValArry[0],pkValArry[1]));
		
		ModelUtil.loadData(dailyTranSummaryHdrEBean.getDailyTransactionSummaryDtl());		
				
		return dailyTranSummaryHdrEBean;
	}

	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			
			DailyTransactionSummaryHdrEBean header=(DailyTransactionSummaryHdrEBean) ob; 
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
			//String xmlFilePath=path+"DLYSUM.xml";
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"DLYSUM-DailyTransactionSummary.xsd";
			
			XmlParser parser = new XmlParser();
			DailyTransaction dailyTrans = (DailyTransaction) parser.parse(xmlFilePath,DailyTransaction.class);
			//DailyTransaction dailyTrans = (DailyTransaction) parser.parse(xmlFilePath,DailyTransaction.class);
									
			//DailyTransaction.Documentheader docHr= (DailyTransaction.Documentheader)dailyTrans.getDocumentHeader().getDocumentheader();
			
			DailyTransaction.DocumentHeader docHdr = (DailyTransaction.DocumentHeader)dailyTrans.getDocumentHeader();
			DailyTransaction.DocumentDetails docDtl = (DailyTransaction.DocumentDetails)dailyTrans.getDocumentDetails();
			DailyTransaction.DocumentSummary docSum = (DailyTransaction.DocumentSummary)dailyTrans.getDocumentSummary();
			
			
			DocumentHeader.DocumentReference docRef = (DocumentHeader.DocumentReference)docHdr.getDocumentReference();
			DocumentHeader.DocumentExchangeDetails docExg = (DocumentHeader.DocumentExchangeDetails)docHdr.getDocumentExchangeDetails();
			
			
			
			DailyTransactionSummaryHdrSTEBean headerSt=new DailyTransactionSummaryHdrSTEBean();
			
			List<DailyTransactionSummaryDtlSTEBean> detailStList = new ArrayList<DailyTransactionSummaryDtlSTEBean>();
			
			//String pk = ModelUtil.getMaxValPK("PO_TH_POCHE06_GD_ARIV_PCS_ST","CHPOE11_DOCUMENT_NUMBER", "PCS", 10);
			headerSt.setDlysum_document_number("PCS");
			headerSt.setDlysum_amendment_number("0");
			headerSt.setStatus_flag("S");
			
			//Setting The Header Elements
			
			
			//For Handling Header Data
			DocumentDetails.DailyTransSumHeader docTranHdr = (DocumentDetails.DailyTransSumHeader)docDtl.getDailyTransSumHeader();
			
			//Header Portion
			headerSt.setRecord_type(docTranHdr.getRecordType());
			headerSt.setBank_code(docTranHdr.getBankCode());
			headerSt.setPort_code(docTranHdr.getPortCode());
			headerSt.setPort_accnt_no(docTranHdr.getPortAccNumber());
			headerSt.setCredited_amt(String.valueOf(docTranHdr.getAmtToBeCredited()));
			headerSt.setDebited_amt(String.valueOf(docTranHdr.getAmtToBeDebited()));
			headerSt.setBalance_amt(String.valueOf(docTranHdr.getAmtToBeDebited()));
			headerSt.setCheque_deposite_not_credite(String.valueOf(docTranHdr.getCheckDeposited()));
			headerSt.setDate_of_trans_s(String.valueOf(docTranHdr.getDateOfTransaction()));
			headerSt.setMsg_generation_date_s(String.valueOf(docTranHdr.getMsgGenerationDate()));
			headerSt.setMsg_generation_time_s(String.valueOf(docTranHdr.getMsgGenerationTime()));
			
			
			//For Handling Detail Data
			DocumentDetails.DailyTransSumDetails docTranDtl = (DocumentDetails.DailyTransSumDetails) docDtl.getDailyTransSumDetails();
						
			List<DailyTransSumDetails.Transaction> transList = (ArrayList<DailyTransSumDetails.Transaction>) docTranDtl.getTransaction();
			
			//Detail Portion
			int i =1;
			for(DailyTransSumDetails.Transaction trans : transList) {
				
				DailyTransactionSummaryDtlSTEBean detailSt = new DailyTransactionSummaryDtlSTEBean();
				
				detailSt.setDlysum_document_number(headerSt.getDlysum_document_number());
				detailSt.setDlysum_amendment_number(headerSt.getDlysum_amendment_number());
				detailSt.setDts_number(Integer.toString(i));
				
				detailSt.setVcn(String.valueOf(trans.getVCN()));
				detailSt.setImo_no(String.valueOf(trans.getIMONumber()));
				detailSt.setBill_no(trans.getBillNumber());
				detailSt.setBill_date_s(String.valueOf(trans.getBillDate()));
				detailSt.setTransaction_type(trans.getTransactionType());
				//detailSt.setParty_code(String.valueOf(trans.getPartyCode()));
				detailSt.setParty_code(trans.getPartyCode());
				detailSt.setParty_name(trans.getPartyName());
				detailSt.setTotal_amt(String.valueOf(trans.getTotalAmount()));
				detailSt.setMode_of_transaction(trans.getModeOfTransaction());
				detailSt.setDd_cheque_accnt_no(String.valueOf(trans.getDDOrChequeNumber()));
				detailSt.setDd_cheque_date_s(String.valueOf(trans.getDDOrChequeDate()));
				detailSt.setBank_scroll_no(String.valueOf(trans.getBankScrollNumber()));
				detailSt.setBank_scroll_date_s(String.valueOf(trans.getBankScrollDate()));
				detailSt.setPayment_date_s(String.valueOf(trans.getDateOfPayment()));
				detailSt.setChecksum(String.valueOf(trans.getChecksum()));		
				i++;
				detailStList.add(detailSt);
				detailSt.setCreated_by(header.getCreated_by());
				detailSt.setCreated_on(header.getCreated_on());
				
			}
			
			
			headerSt.setDlyTranSumDtlSt(detailStList);
			//headerSt.setDlyTranSumDtlSt((List<DailyTransactionSummaryDtlSTEBean>)detailSt);
			//headerSt.setDlyTranSumDtlSt(detailSt);			
			//headerSt.setGoodsArrivalPortCargoDtlEBean(cargoDtlList);
			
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
	
	
}
