package model.portOperation.transaction.permitRenewal;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.permitApplication.PermitApplicationEBean;
import model.portOperation.transaction.permitApplication.PermitApplicationPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PermitRenewalSBean
 */
@Stateless

public class PermitRenewalSBean implements PermitRenewalSBeanRemote, PermitRenewalSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext 	
	EntityManager em;
	
	
    public PermitRenewalSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		09-JULY-2012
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
   		return null;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		09-JULY-2012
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
   		
   		PermitApplicationEBean permitEBean = (PermitApplicationEBean) obj;
   		
   		try{			
   			//Records of Permit Tab will be modified into DB
   			String docNumber = permitEBean.getPermit_document_number();
			String ammendmentNumber = permitEBean.getPermit_amendment_number();
   			
			//Records of Detail Tab will be modified into DB
			ArrayList detailList = (ArrayList)permitEBean.getPermitRenewalDtl();
			if(detailList != null)
			{
				int maxRenewalNo = getMaxRenewalNo(docNumber,ammendmentNumber);
				for(int ctr = 0;detailList !=null && ctr < detailList.size();ctr++)
				{					
					PermitRenewalEBean detailEBean = (PermitRenewalEBean)detailList.get(ctr);
										
					if((detailEBean.getPermit_document_number() == null || detailEBean.getPermit_document_number().equals(""))
							&& (detailEBean.getPermit_amendment_number() == null || detailEBean.getPermit_amendment_number().equals("")))
					{					
						detailEBean.setPermit_document_number(docNumber);
						detailEBean.setPermit_amendment_number(ammendmentNumber);
						detailEBean.setPermit_renewal_number(Integer.toString((++maxRenewalNo)));
						detailEBean.setPermit_activity("N");
						detailEBean.setPermit_closure("N");
						detailEBean.setZone_id(permitEBean.getZone_id());
					}
				}// end of for loop.
			}// end of if block.
   			em.merge(permitEBean);
   			em.flush();

   			return new String[] { "success", permitEBean.getPermit_document_number()};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			getMaxRenewalNo
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
	*
	********************************************************************/	
	
    private int getMaxRenewalNo(String docNo, String ammendmentNo)
    {
    	Query query = em
		.createQuery("SELECT max(pr.permit_renewal_number) "
					+ " FROM PermitRenewalEBean pr "
					+ " where pr.permit_document_number LIKE ?1 "
					+ " and pr.permit_amendment_number LIKE ?2 ");
    	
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
   	* Method Name:			delete
   	* Date of Creation:		09-JULY-2012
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
   			if(((String[])obj).length == 4)
			{
   				String detailBeanName = ((String[])obj)[3];
							
   				if(detailBeanName.equals("PermitRenewalEBean"))
   				{
   					PermitRenewalEBean permitRenewDtlEBean = em.find(PermitRenewalEBean.class,
   							new PermitRenewalPK(((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
  				if(permitRenewDtlEBean != null)
  				{
  					em.remove(permitRenewDtlEBean);
  				}
			}
				
		}	// end of outer most if-else block.
		return new String[] { "success"};
   		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
   		}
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
	
	@SuppressWarnings("null")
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
		
				
		String s = this.getQuery("92", "EQL");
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
		ModelUtil.loadData(permitEBean.getPermitRenewalDtl());		
		return permitEBean;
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
		PermitRenewalEBean permitRenewalEBean = (PermitRenewalEBean)obj;
		
		String applicationNo = permitRenewalEBean.getRen_application_number();
		String documentNo = permitRenewalEBean.getPermit_document_number();
		String ammendNo = permitRenewalEBean.getPermit_amendment_number();
		
		Query query = em
				.createQuery(" SELECT p.permit_document_number,p.permit_amendment_number "
						+ " FROM PermitRenewalEBean p "
						+ " WHERE p.ren_application_number=?1 ");
		
		query.setParameter(1, applicationNo);
	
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
	* Method Name:			checkValidFromDt
	* Date of Creation:		05-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Object checkValidFromDt() 
	{		
		Query query = em
				.createQuery(" SELECT p.valid_till "
						+ " FROM PermitRenewalEBean p "
						+ " WHERE p.permit_renewal_number = "
						+ " (select max(pr.permit_renewal_number) from PermitRenewalEBean pr ) ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult > 0)
			return resultList.get(0);
		else 
			return null;
	}
    
}
