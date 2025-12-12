package model.portOperation.application.shutOutCargo;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
 * Session Bean implementation class ShutOutCargoSBean
 */
@Stateless
public class ShutOutCargoSBean implements ShutOutCargoSBeanRemote, ShutOutCargoSBeanLocal {

	@PersistenceContext 	
	EntityManager em;
    /**
     * Default constructor. 
     */
    public ShutOutCargoSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		ShutOutCargoHeaderEBean header=(ShutOutCargoHeaderEBean) obj;
		try {
			String pk = ModelUtil.getMaxValPK("PO_TH_CHPOE09_SHUT_OUT_PCS","CHPOE09_DOCUMENT_NUMBER", "DSC/", 10);
			header.setChpoe09_document_number(pk);
			header.setChpoe09_amendment_number("0");
			header.setChpoe09_closure("N");
			header.setChpoe09_activity("N");
			header.setMessage_type("F");
			// Detail
			if(header.getShutOutDetail() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList=(ArrayList) header.getShutOutDetail();
				for(int i=0;i<detailList.size();i++)
				{
					ShutOutCargoDetailEBean detail=(ShutOutCargoDetailEBean) detailList.get(i);
					detail.setChpoe09_document_number(header.getChpoe09_document_number());
					detail.setChpoe09_amendment_number(header.getChpoe09_amendment_number());
					detail.setChpoe09_cont_srl_no(Integer.toString(i+1));
					detail.setCreated_by(header.getCreated_by());
					detail.setCreated_on(header.getCreated_on());
					detail.setMessage_type(header.getMessage_type());
					detail.setSite_id(header.getSite_id());
					detail.setSb_no(header.getSb_no());
					detail.setSb_date(header.getSb_date());
				}
			}
			
			em.persist(header);
			em.flush();
			return new String[] {"success", pk};
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		ShutOutCargoHeaderEBean header=(ShutOutCargoHeaderEBean) obj;
		try 
		{
			// Detail
			if (header.getShutOutDetail() != null) 
			{
				int maxSerialNo=this.getMaxDetailSerialNumber(header.getChpoe09_document_number(), header.getChpoe09_amendment_number());
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList) header.getShutOutDetail();
				for (int i = 0; i < detailList.size(); i++) 
				{
					ShutOutCargoDetailEBean detail = (ShutOutCargoDetailEBean) detailList.get(i);
					if(detail.getChpoe09_cont_srl_no()==null || detail.getChpoe09_cont_srl_no().length() < 1)
					{
						detail.setChpoe09_document_number(header.getChpoe09_document_number());
						detail.setChpoe09_amendment_number(header.getChpoe09_amendment_number());
						maxSerialNo=maxSerialNo+1;
						detail.setChpoe09_cont_srl_no(Integer.toString(maxSerialNo));
						detail.setCreated_by(header.getCreated_by());
						detail.setCreated_on(header.getCreated_on());
					}
					detail.setMessage_type(header.getMessage_type());
					detail.setSite_id(header.getSite_id());
					detail.setSb_no(header.getSb_no());
					detail.setSb_date(header.getSb_date());
					detail.setModified_by(header.getModified_by());
					detail.setModified_on(header.getModified_on());
				}
			}
			em.merge(header);
			em.flush();
			return new String[] {"success", header.getChpoe09_document_number()};
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	private int getMaxDetailSerialNumber(String documentNumber,String amendmendNumber)
	{
		String s="SELECT MAX(detail.chpoe09_cont_srl_no) " +
				"FROM ShutOutCargoDetailEBean detail " +
				"WHERE detail.chpoe09_document_number=?1 " +
				"AND detail.chpoe09_amendment_number=?2 ";
		//String s=this.getQuery("2", "EQL");
		
		Query query = em.createQuery(s);
		
		query.setParameter(1, documentNumber);
		query.setParameter(2, amendmendNumber);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNo=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNo = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNo;
	}

	@Override
	public Object delete(Object obj) {
		try
		{
			String[] pk=(String[]) obj;
			ShutOutCargoHeaderEBean header=
					(ShutOutCargoHeaderEBean) em.find(ShutOutCargoHeaderEBean.class, 
							new ShutOutCargoHeaderPK(pk[0],pk[1]));
			em.remove(header);
			return new String[] {"success", pk[0]};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object show(Object obj) {
		
		
		//String s="SELECT s FROM ShutOutCargoHeaderEBean s ORDER BY s.created_on DESC";
		String s=this.getQuery("1", "EQL");
		
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		String[] pk=(String[]) obj;
		ShutOutCargoHeaderEBean header=(ShutOutCargoHeaderEBean) 
							em.find(ShutOutCargoHeaderEBean.class,new ShutOutCargoHeaderPK(pk[0],pk[1]));
		ModelUtil.loadData(header.getShutOutDetail());
		
		return header;
	}

	@Override
	public Object deleteDetail(Object ob) {
		try
		{
			String[] pk=(String[]) ob;
			ShutOutCargoDetailEBean detail=
					(ShutOutCargoDetailEBean) em.find(ShutOutCargoDetailEBean.class, 
							new ShutOutCargoDetailPK(pk[0],pk[1],pk[2]));
			em.remove(detail);
			return new String[] {"success", pk[0]};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	private String getQuery(String queryId,String queryType)
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				query = rs1.getString(1);
			}
			rs1.close();
			stmt1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return query;
	}

	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
//			String detQuery="DELETE FROM ShutOutCargoDetailSTEBean s";
//			Query det = em.createQuery(detQuery);
//			det.executeUpdate();
//			
//			String delQuery="DELETE FROM ShutOutCargoHeaderSTEBean s";
//			Query del = em.createQuery(delQuery);
//			del.executeUpdate();
//			
			
//			Query query = em.createQuery(delQuery);
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//			for(int i=0;i<resultList.size();i++)
//			{
//				ShutOutCargoHeaderSTEBean header=(ShutOutCargoHeaderSTEBean)resultList.get(i);
//				String docNumber=header.getChpoe09_document_number();
//				String amendNumber=header.getChpoe09_amendment_number();
//				
//				ShutOutCargoHeaderSTEBean shut=(ShutOutCargoHeaderSTEBean) 
//						em.find(ShutOutCargoHeaderSTEBean.class,new ShutOutCargoHeaderPK(docNumber,amendNumber));
//				
//				em.remove(shut);
//				
//				
//			}
			
			
			ShutOutCargoHeaderEBean header=(ShutOutCargoHeaderEBean) ob; 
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
			String xsdFilePath=xsdPath+"CHPOE09.xsd";
			
			XMLParsingUtility xml = new XMLParsingUtility();
			Object obj = xml.parse(xmlFilePath,xsdFilePath,CHPOE09Payload.class);
			
			callProcedureForVespro("CHPOE09");
			
			CHPOE09Payload chpoe=(CHPOE09Payload) obj;
			
			
			
//			BackToTown backToTown=(BackToTown) chpoe.getBackToTown();
//			Shutout shutOut=(Shutout) backToTown.getShutout();
//			List<Shutcont> shutContList=(List<Shutcont>) shutOut.getShutcont();
//			DocumentHeader docHeader=(DocumentHeader) chpoe.getDocumentHeader();
			
			BackToTown backToTown=(BackToTown) chpoe.getBack_to_town();
			ShutOutCargoHdr shutOut=(ShutOutCargoHdr) backToTown.getShutout();
			//List<ShutcontPojo> shutContList=(List<ShutcontPojo>) shutOut.getShutcont();

			ShutcontPojo[] shutContList=(ShutcontPojo[]) shutOut.getShutcont();
			DocHdr docHeader=(DocHdr) chpoe.getDocumentHeader();
			
			ShutOutCargoHeaderSTEBean headerSt=new ShutOutCargoHeaderSTEBean();
			
			String pk = ModelUtil.getMaxValPK("PO_TH_CHPOE09_SHUT_OUT_PCS_ST","CHPOE09_DOCUMENT_NUMBER", "PCS", 10);
			headerSt.setChpoe09_document_number(pk);
			headerSt.setChpoe09_amendment_number("0");
			
			headerSt.setSender_qualifier(docHeader.getSenderIdQualifier());
			headerSt.setSender_id(docHeader.getSenderId());
			headerSt.setReceiver_id_qualifier(docHeader.getReceiverIdQualifier());
			headerSt.setVersion_number(docHeader.getVersionNumber());
			headerSt.setTest_production_flag(docHeader.getTestProductionFlag());
			headerSt.setControl_number(docHeader.getControlNumber());
			headerSt.setSent_date(docHeader.getSentDate());
			headerSt.setChpoe09_common_ref_number(docHeader.getPCSCommonRefNumber());
			
			headerSt.setMessage_type(shutOut.getDocumentMessageTypeCode());
			headerSt.setSite_id(shutOut.getCustomsOfficeSiteIDCode());
			headerSt.setSb_no(shutOut.getShippingBillID());
			headerSt.setSb_date_s(shutOut.getShippingBillDate());
			headerSt.setNature_of_cargo(shutOut.getNatureOfCargoCode());
			headerSt.setQty_shut_out(shutOut.getShutoutQuantity().toString());
			headerSt.setUnit_qty(shutOut.getUnitOfQuantity());
			headerSt.setCargo_back_to_town(shutOut.getWhetherCargoBackToTownIndicator());
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			
			List shutOutDetailList=new ArrayList();
			for(int i=0;i<shutContList.length;i++)
			{
				ShutcontPojo cont=(ShutcontPojo) shutContList[i];
				ShutOutCargoDetailSTEBean detail=new ShutOutCargoDetailSTEBean();
				detail.setMessage_type(cont.getDocumentMessageTypeCode());
				detail.setSite_id(cont.getCustomsOfficeSiteIDCode());
				detail.setSb_no(cont.getShippingBillID());
				detail.setSb_date_s(cont.getShippingBillDate());
				detail.setContainer_no(cont.getContainerID());
				detail.setPkg_no(cont.getPackageNumber());
				
				detail.setChpoe09_document_number(headerSt.getChpoe09_document_number());
				detail.setChpoe09_amendment_number(headerSt.getChpoe09_amendment_number());
				detail.setChpoe09_cont_srl_no(Integer.toString(i+1));
				detail.setCreated_by(header.getCreated_by());
				detail.setCreated_on(header.getCreated_on());
				shutOutDetailList.add(detail);
			}
			if(shutOutDetailList.size() > 0)
				headerSt.setShutOutDetail(shutOutDetailList);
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

	private Object callProcedureForVespro(String messageName)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;

		try {
			cs = conn.prepareCall("{call XML_PROCESS_DATA.FIND_XML_WISE_TAB_PROC(?)}");
			cs.setString(1, messageName);
			cs.execute();
			return null;
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			try {
				cs.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

			try {
				conn.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}
		}
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Object filteredShow(Object ob) {
		String[] param = (String[])ob;
		
		String docNumber= param[0];
		if(docNumber.equals(""))
			docNumber=docNumber+"%";
		else
			docNumber="%"+docNumber+"%";
		
		String siteId= param[1];
		if(siteId.equals(""))
			siteId=siteId+"%";
		else
			siteId="%"+siteId+"%";
		
		String sbNo= param[2];
		if(sbNo.equals(""))
			sbNo=sbNo+"%";
		else
			sbNo="%"+sbNo+"%";
		
		String sbDateString= param[3];
		if(sbDateString.equals(""))
			sbDateString=sbDateString+"%";
		else
			sbDateString="%"+sbDateString+"%";
		
		String status= param[4];
		if(status.equals(""))
			status=status+"%";
		else
			status="%"+status+"%";
		
		Query query = null;
		String q="SELECT s " +
				"FROM ShutOutCargoHeaderEBean s " +
				"WHERE UPPER(s.chpoe09_document_number) LIKE ?1 " +
				"AND UPPER(s.site_id) LIKE ?2 " +
				"AND UPPER(s.sb_no) LIKE ?3 " +
				"AND UPPER(TO_CHAR(s.sb_date,'dd-MM-yyyy HH24:mi')) LIKE ?4 " +
				"AND UPPER(DECODE(s.status_flag,'D','Draft','S','Submit','A','Approved','B','Return','N','Rejected')) LIKE ?5 " +
				"ORDER BY s.created_on DESC";
		
		query = em.createQuery(q);
		query.setParameter("1", docNumber.toUpperCase());
		query.setParameter("2", siteId.toUpperCase());
		query.setParameter("3", sbNo.toUpperCase());
		query.setParameter("4", sbDateString.toUpperCase());
		query.setParameter("5", status.toUpperCase());

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateUomLookup
	* Date of Creation:		22-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUomLookup(Object obj) {
		
		Query query = em
		.createQuery("SELECT u FROM UOMEBean u");
        	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		return resultList;		
	}
	
}
