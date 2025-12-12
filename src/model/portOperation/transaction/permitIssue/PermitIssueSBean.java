package model.portOperation.transaction.permitIssue;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.commons.io.FileUtils;

import model.portOperation.application.cancellationOfRotationNo.CHSAE04Payload;
import model.portOperation.application.cancellationOfRotationNo.CanRtnNo;

import model.portOperation.application.cancellationOfRotationNo.DocHdr;

import model.portOperation.transaction.permitApplication.PermitApplicationEBean;
import model.portOperation.transaction.permitApplication.PermitApplicationPK;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;

@Stateless
public class PermitIssueSBean implements PermitIssueSBeanRemote, PermitIssueSBeanLocal {
	
	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
    public PermitIssueSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		02-JULY-2012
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
		
		PermitApplicationEBean permitEBean = (PermitApplicationEBean) obj;
		
/*		try
		{			
			//Records of Permit Tab will be inserted into DB
		
			String docNumber = ModelUtil.getMaxValPK("PO_TH_PERMIT_TR","PERMIT_DOCUMENT_NUMBER","PAD/",10);
			permitEBean.setPermit_document_number(docNumber);
			permitEBean.setPermit_amendment_number("0");
			permitEBean.setPermit_fee_flag("N");
			permitEBean.setApproval_rejection_flag("N");
			permitEBean.setSurrender_flag("N");
			permitEBean.setTermination_flag("N");
			permitEBean.setFree_flag("N");
			permitEBean.setPermit_appl_closure("N");
			permitEBean.setPermit_appl_activity("N");
			
			em.persist(permitEBean);
			em.flush();
			return new String[] { "success",permitEBean.getPermit_document_number()};
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		*/
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
/*	@Override
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		
		PermitApplicationEBean permitEBean = (PermitApplicationEBean) obj;
		
		try{			
			//Records of Permit Tab will be modified into DB
			
			em.merge(permitEBean);
			em.flush();

			return new String[] { "success", permitEBean.getPermit_document_number()};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}*/
	
	@Override
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		
		PhotoPassEBean photoEBean = (PhotoPassEBean) obj;
		
		try{			
			//Records of Permit Tab will be modified into DB
			
			em.merge(photoEBean);
			em.flush();

			return new String[] { "success", photoEBean.getApplication_number()};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		02-JULY-2012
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
				PermitApplicationEBean permitEBean = em.find(PermitApplicationEBean.class, new PermitApplicationPK(((String[])obj)[0],((String[])obj)[1]));
				if(permitEBean != null)
				{
				  em.remove(permitEBean);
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
	* Date of Creation:		02-JULY-2012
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
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	
	//@SuppressWarnings("null")
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String applNo = (String)ob[0];
		String applDt = (String)ob[1];
		String applNm = (String)ob[2];
		String permitCat = (String)ob[3];
		String permitTypeId = (String)ob[4];
		String operationCode = (String)ob[5];
		String permitAreaId = (String)ob[6];
		String validFrm = (String)ob[7];
		String validTill = (String)ob[8];
		String statFlg = (String)ob[9];
		
		if(applNo.equals(""))		
			applNo += "%";
		else
			applNo = "%"+applNo+"%";
		
		if(applDt.equals(""))		
			applDt += "%";
		else
			applDt = "%"+applDt+"%";
		
		if(applNm.equals(""))		
			applNm += "%";
		else
			applNm = "%"+applNm+"%";
		
		if(permitCat.equals(""))		
			permitCat += "%";
		else
			permitCat = "%"+permitCat+"%";
		
		if(permitTypeId.equals(""))		
			permitTypeId += "%";
		else
			permitTypeId = "%"+permitTypeId+"%";
		
		if(operationCode.equals(""))		
			operationCode += "%";
		else
			operationCode = "%"+operationCode+"%";
		
		if(permitAreaId.equals(""))		
			permitAreaId += "%";
		else
			permitAreaId = "%"+permitAreaId+"%";
		
		if(validFrm.equals(""))		
			validFrm += "%";
		else
			validFrm = "%"+validFrm+"%";
		
		if(validTill.equals(""))		
			validTill += "%";
		else
			validTill = "%"+validTill+"%";
		
		if(statFlg.equals(""))		
			statFlg += "%";
		else
			statFlg = "%"+statFlg+"%";
		
		//String s = this.getQuery("41", "EQL");
		String s = this.getQuery("175", "EQL");
		Query query = em.createQuery(s);
		
		query.setParameter(1, applNo.toUpperCase());
		query.setParameter(2, applDt.toUpperCase());
		query.setParameter(3, applNm.toUpperCase());
		query.setParameter(4, permitCat.toUpperCase());
		query.setParameter(5, permitTypeId.toUpperCase());
		query.setParameter(6, operationCode.toUpperCase());
		query.setParameter(7, permitAreaId.toUpperCase());
		query.setParameter(8, validFrm.toUpperCase());
		query.setParameter(9, validTill.toUpperCase());
		query.setParameter(10, statFlg.toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	
	//@SuppressWarnings("null")
	@Override
	public Object filteredShow1(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
	
		String issueNo= (String)ob[0];
		String path= (String)ob[1];
		String cardNo= (String)ob[2];
		String issueDt= (String)ob[3];
		String passType= (String)ob[4];
		String permitCat= (String)ob[5];
		String applNo= (String)ob[6];
		String applName= (String)ob[7];
		String orgName= (String)ob[8];
		String permitArea= (String)ob[9];
		String permitAccessNo = (String)ob[10];
		
		if(issueNo.equals(""))		
			issueNo += "%";
		else
			issueNo = "%"+issueNo+"%";
		
		if(path.equals(""))		
			path += "%";
		else
			path = "%"+path+"%";
		
		if(cardNo.equals(""))		
			cardNo += "%";
		else
			cardNo = "%"+cardNo+"%";
		
		if(issueDt.equals(""))		
			issueDt += "%";
		else
			issueDt = "%"+issueDt+"%";
		
		if(passType.equals(""))		
			passType += "%";
		else
			passType = "%"+passType+"%";
		
		if(permitCat.equals(""))		
			permitCat += "%";
		else
			permitCat = "%"+permitCat+"%";
		
		if(applNo.equals(""))		
			applNo += "%";
		else
			applNo = "%"+applNo+"%";
		///////////////
		if(applName.equals(""))		
			applName += "%";
		else
			applName = "%"+applName+"%";
		
		if(orgName.equals(""))		
			orgName += "%";
		else
			orgName = "%"+orgName+"%";
		
		if(permitArea.equals(""))		
			permitArea += "%";
		else
			permitArea = "%"+permitArea+"%";
		
		if(permitAccessNo.equals(""))		
			permitAccessNo += "%";
		else
			permitAccessNo = "%"+permitAccessNo+"%";
		
		//<!-- issue_number,issue_date,reference_doc_number,application_number,
		//application_date,pass_type,card_number -->
//		String s = "select p from PhotoPassEBean p";
//		Query query = em.createQuery(s);
				
		String queryStr = "Select r from PhotoViewEBean r " +
				"WHERE NVL(UPPER(r.issue_number),' ') LIKE ?1 "
				+ " AND NVL(UPPER(r.photo_file),' ') LIKE ?2 "
				+ " AND NVL(UPPER(r.card_number),' ') LIKE ?3 "
				+" AND NVL(UPPER(r.issue_date),' ') LIKE ?4 "
				+ " AND NVL(UPPER(r.pass_type),' ') LIKE ?5 "
				+ " AND NVL(UPPER(r.permit_category),' ') LIKE ?6 "
				+ " AND NVL(UPPER(r.application_number),' ') LIKE ?7 "
				+ " AND NVL(UPPER(r.applicant_name),' ') LIKE ?8 "
				+ " AND NVL(UPPER(r.organization_name),' ') LIKE ?9 "
				+ " AND NVL(UPPER(r.permit_area),' ') LIKE ?10 "
				+ " AND NVL(UPPER(r.permit_assess_number),' ') LIKE ?11 ";
		
			System.out.println(queryStr);	
		
		Query query = em.createQuery(queryStr);

		query.setParameter(1, issueNo.toUpperCase());
		query.setParameter(2, path.toUpperCase());
		query.setParameter(3, cardNo.toUpperCase());
		query.setParameter(4, issueDt.toUpperCase());
		query.setParameter(5, passType.toUpperCase());
		query.setParameter(6, permitCat.toUpperCase());
		query.setParameter(7, applNo.toUpperCase());
		query.setParameter(8, applName.toUpperCase());
		query.setParameter(9, orgName.toUpperCase());
		query.setParameter(10, permitArea.toUpperCase());
		query.setParameter(11, permitAccessNo.toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get EQL through procedure.
	*
	********************************************************************/
//	private String getQuery2()
//	{
//		Connection conn = ModelUtil.getDSConnection();
//		PreparedStatement pstmt = null;
//		
//		String query="";
//		try 
//		{
//			pstmt = conn.prepareStatement(sql);
//		} 
//		catch (SQLException e1) 
//		{
//			e1.printStackTrace();
//		}
//		try 
//		{
//			Statement stmt1 = conn.createStatement();
//
//			ResultSet rs1 = pstmt.executeQuery(sql);
//			while(rs1!=null && rs1.next()){
//				query = rs1.getString(1);
//			}
//			rs1.close();
//			stmt1.close();
//		} 
//		catch (SQLException e) 
//		{
//			e.printStackTrace();
//		}
//		try 
//		{
//			conn.close();
//		} 
//		catch (SQLException e) 
//		{
//			e.printStackTrace();
//		}
//		return query;
//	}
	

	
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get EQL through procedure.
	*
	********************************************************************/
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
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@SuppressWarnings("null")
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		String[] pkValArry=(String[])obj;
		
		PermitApplicationEBean permitEBean = new PermitApplicationEBean();
		permitEBean = em.find(PermitApplicationEBean.class, new PermitApplicationPK(pkValArry[0],pkValArry[1]));
		
		String pCatQuery="SELECT pc.permit_category FROM PermitCategory1ViewEBean pc WHERE pc.permit_category_cd=?1";
		Query query1 = em.createQuery(pCatQuery);
		query1.setParameter(1, permitEBean.getPermit_category());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
		if(resultList1 != null || !resultList1.isEmpty())
		{
			String permitCategoryName=resultList1.get(0).toString();
			permitEBean.setPermitCategoryDesc(permitCategoryName);
		}
		
		String pTypeQuery="SELECT pt.permit_type_desc FROM PermitType1VWEBean pt WHERE pt.permit_type_id=?1";
		Query query2 = em.createQuery(pTypeQuery);
		query2.setParameter(1, permitEBean.getPermit_type_id());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList2 = (ArrayList<Object>) query2.getResultList();
		if(resultList2 != null || !resultList2.isEmpty())
		{
			String permitTypeName=resultList2.get(0).toString();
			permitEBean.setPermitTypeDesc(permitTypeName);
		}
		
		String oCodeQuery="SELECT op.mode_of_operation FROM ModeOfOperation1VWEBean op WHERE op.mode_of_operation_id=?1";
		Query query3 = em.createQuery(oCodeQuery);
		query3.setParameter(1, permitEBean.getOperation_code());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList3 = (ArrayList<Object>) query3.getResultList();
		if(resultList3 != null || !resultList3.isEmpty())
		{
			String operationName=resultList3.get(0).toString();
			permitEBean.setModeOfOperationDesc(operationName);
		}
		
		String vTypeQuery="SELECT vt.veh_type FROM VehicleType1EBean vt WHERE vt.veh_type_id=?1";
		Query query4 = em.createQuery(vTypeQuery);
		query4.setParameter(1, permitEBean.getVehicle_type());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList4 = (ArrayList<Object>) query4.getResultList();
		if(resultList4 != null || !resultList4.isEmpty())
		{
			String vehicleName=resultList4.get(0).toString();
			permitEBean.setVehTypeDesc(vehicleName);
		}
		
		String idProofTypeQuery="SELECT id.id_proof FROM IDProof1VWEBean id WHERE id.id_proof_cd=?1";
		Query query5 = em.createQuery(idProofTypeQuery);
		query5.setParameter(1, permitEBean.getId_proof_type());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList5 = (ArrayList<Object>) query5.getResultList();
		if(resultList5 != null || !resultList5.isEmpty())
		{
			String idProofName=resultList5.get(0).toString();
			permitEBean.setIdProofTypeDesc(idProofName);
		}
		
		String partyCodeQuery="SELECT p.agent_nm FROM PartyCode1ViewEBean p WHERE p.party_cd=?1";
		Query query6 = em.createQuery(partyCodeQuery);
		query6.setParameter(1, permitEBean.getParty_code());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList6 = (ArrayList<Object>) query6.getResultList();
		if(resultList6 != null || !resultList6.isEmpty())
		{
			String partyCdName=resultList6.get(0).toString();
			permitEBean.setAgName(partyCdName);
		}
		
		String permitAreaQuery="SELECT parea.permit_area FROM PermitArea1VWEBean parea WHERE parea.permit_area_id=?1";
		Query query7 = em.createQuery(permitAreaQuery);
		query7.setParameter(1, permitEBean.getPermit_area_id());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList7 = (ArrayList<Object>) query7.getResultList();
		if(resultList7 != null || !resultList7.isEmpty())
		{
			String permitAreaName=resultList7.get(0).toString();
			permitEBean.setPermitAreaDesc(permitAreaName);
		}
		
		return permitEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK2
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK2(Object obj) {
		// TODO Auto-generated method stub
		
		/*PhotoPassEBean photoPass = new PhotoPassEBean();
		photoPass = em.find(PhotoPassEBean.class,(String) obj);*/
				
		PhotoViewEBean photoPass = new PhotoViewEBean();
		photoPass = em.find(PhotoViewEBean.class,(String) obj);
		return photoPass;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePermitCategoryLookup
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePermitCategoryLookup(Object obj) {
		
		String s = this.getQuery("50", "EQL");
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePermitTypeIDLookup
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePermitTypeIDLookup(Object obj) {
		
		String s = this.getQuery("39", "EQL");
		Query query = em.createQuery(s);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateOperationCodeLookup
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateOperationCodeLookup(Object obj) {
		
		String s = this.getQuery("52", "EQL");
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateVehicleTypeLookup
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVehicleTypeLookup(Object obj) {
		
		String s = this.getQuery("40", "EQL");
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateIDProofTypeLookup
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIDProofTypeLookup(Object obj) {
		
		String s = this.getQuery("53", "EQL");
		Query query = em.createQuery(s);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePartyCodeLookup
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePartyCodeLookup(Object obj) {

		String s = this.getQuery("54", "EQL");
		Query query = em.createQuery(s);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePermitAreaLookup
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePermitAreaLookup(Object obj) {

		String s = this.getQuery("38", "EQL");
		Query query = em.createQuery(s);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			checkApplNoForAdd
	* Date of Creation:		05-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Boolean checkApplNoForAdd(Object obj) 
	{
		PermitApplicationEBean permitApplEBean = (PermitApplicationEBean)obj;
		
		String applicationNo = permitApplEBean.getApplication_number();
		
		Query query = em
				.createQuery(" SELECT p FROM PermitApplicationEBean p "
						+ " WHERE p.application_number=?1 ");
		
		query.setParameter(1, applicationNo);
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult > 0)
			return true;
		else 
			return false;
	}
	
	@Override
	public Object upload(Object obj,Object obj1) {
		// TODO Auto-generated method stub
		try {
			PhotoPassEBean header=(PhotoPassEBean) obj; 
			PhotoViewEBean bean=(PhotoViewEBean)obj1;
			Date d=new Date();
			//String key=Long.toString(d.getTime());
			String []arr=getPhotoKey();
			String issueNo=arr[0];
			String key=arr[1];
			String ext ="";
			
			if(header.getPicPathFileName()!=null){
				try {
					//ModelUtil.storeUploadedFile(header.getPicPathFileName(),header.getPicPath(),key,"proj.server.xmlPath","");
					 ext = this.storeUploadedFile(header.getPicPathFileName(),header.getPicPath(),key,"proj.server.imgPath",".");
					
				} catch (Exception e) {
					e.printStackTrace();
					return "error";
				}
				header.setPicPathFileName(header.getPicPathFileName());
			}
		/*	String fileName=key+"#"+header.getPicPathFileName();*/
			String fileName=key;
			String path = EjbProperties.getProperty("proj.server.imgPath");
			/*String xmlFilePath=path+fileName;*/
			String xmlFilePath=path;
			
			//String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			//String xsdFilePath=xsdPath+"CHSAE04.xsd";
			
			//XMLParsingUtility xml = new XMLParsingUtility();
			//Object obj = xml.parse(xmlFilePath,xsdFilePath,CHSAE04Payload.class);
			
			//CHSAE04Payload chsa=(CHSAE04Payload) obj;
			header.setIssue_number(issueNo);
			header.setIssue_date(d);
			header.setReference_doc_number(bean.getReference_doc_number());
			header.setApplication_number(bean.getApplication_number());
			//header.setIssue_date(bean.getIssue_date());
			header.setPass_type(bean.getPass_type());
			header.setCard_number(key);
			header.setPhoto_path(path);
			header.setPhoto_file_name(fileName+ext);
			header.setCreated_by(header.getCreated_by());
			header.setCreated_on(header.getCreated_on());
			
			
			em.persist(header);
			em.flush();
			//return new String[] {"success", pk};
			return new String[] {"success", ""};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}

	}
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		27-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String[] getPhotoKey()
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt1 = null,pstmt2 = null;
		
		String issueNo="select PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_T_PHOTO_PASS_ISSUE_TR','ISN') from dual";
		String cardNo="select PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_T_PHOTO_PASS_ISSUE_TR','PCN') from dual";
		String [] query ={"",""};
		try 
		{
			pstmt1 = conn.prepareStatement(issueNo);
			pstmt2 = conn.prepareStatement(cardNo);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt1.executeQuery(issueNo);
			ResultSet rs2 = pstmt2.executeQuery(cardNo);
			while((rs1!=null && rs1.next())&&(rs2!=null && rs2.next())){
				query[0] = rs1.getString(1);
				query[1] = rs2.getString(1);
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
	}// End of Method.

	public String storeUploadedFile(String fileName, File file,
			String id, String FilePathKey, String seperator) throws Exception {

		if (id != null && seperator == null)
			return null;
		String filePath = null;

		// String path = EjbProperties
		// .getProperty(EjbProperties.PROJ_SERVER_FILEUPLOAD_DIR);

		String path = EjbProperties.getProperty(FilePathKey);

	
		int length=-1;
		String ext="";
		String[] extension = fileName.split("\\.");	
		length=extension.length;
		System.out.println("length="+length);
		if(length>1)        
		           ext=extension[length-1];
		System.out.println("ext="+ext);
		System.out.println("fileName="+fileName);
		/*String[] extension = fileName.split(".");	
		int length=extension.length;
		String ext=extension[length-1];
		System.out.println("ext="+ext);*/
		String fullFileName = null;
		if (id != null)
			//fullFileName = path + id + seperator + fileName;
			fullFileName = path + id + seperator + ext;
		else
			/*fullFileName = path + fileName;*/
			fullFileName = path + seperator + ext;
		createUploadedDir(path);

		File theFile = new File(fullFileName);
		FileUtils.copyFile(file, theFile);
		//filePath = fullFileName;
		filePath = seperator + ext;
		return filePath;
	}
	
	private boolean createUploadedDir(String dir) throws Exception {

		try {
			int v = dir.lastIndexOf("/");
			String strDirectoy = null;
			if (v == (dir.length() - 1))
				strDirectoy = dir.substring(0, dir.length() - 1);

			// determining if folder exist or not
			/*
			 * boolean exists = (new File("filename")).exists(); if (exists) {
			 * // File or directory exists } else { // File or directory does
			 * not exist }
			 */

			boolean success = (new File(strDirectoy)).mkdir();
			System.out.println("file Upoad directory created>" + success);
			return success;
		} catch (Exception e) {// Catch exception if any
			System.err.println("Error in creating uploaded Direcrory: "
					+ e.getMessage());
		}
		return false;

	}

    
}
