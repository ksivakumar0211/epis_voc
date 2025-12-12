package model.portOperation.transaction.rentRequisitionApproval;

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

import model.portOperation.transaction.rentRequisition.RentRequisitionEBean;
import model.portOperation.transaction.rentRequisition.RentRequisitionPK;
import model.util.ModelUtil;

@Stateless
public class RentRequisitionApprovalSBean implements RentRequisitionApprovalSBeanRemote,RentRequisitionApprovalSBeanLocal{


	@PersistenceContext 	
	EntityManager em;
	
	public RentRequisitionApprovalSBean() {
		
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		
//		String s="SELECT r FROM RentRequisitionEBean v ORDER BY v.created_on DESC";
//		Query query = em.createQuery(s);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		
		RentRequisitionEBean rentRequisitionEBean = (RentRequisitionEBean) obj;
		
		try {
			rentRequisitionEBean.setApproval_rejection_flag(rentRequisitionEBean.getStatus_flag());
			rentRequisitionEBean.setVacation_flag("N");
			em.merge(rentRequisitionEBean);
			em.flush();
			return new String[] { "success",rentRequisitionEBean.getRent_req_document_no()};
		} catch (Exception e) {
			
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		RentRequisitionEBean rentRequisitionEBean = new RentRequisitionEBean();
		/*String strObj = (String)obj;
		String[] pkValArry = strObj.split(",");*/
		String[] pkValArry=(String[])obj;
		rentRequisitionEBean = em.find(RentRequisitionEBean.class,new RentRequisitionPK(pkValArry[0],pkValArry[1]));

		return rentRequisitionEBean;
	}
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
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
	}// End of Method.

	/*******************************************************************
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
		String[] ob = (String[])obj;
		
		String applicationNO = "%" + (String)ob[0].toUpperCase() + "%";
		
		String applicationDate = "%" + (String)ob[1] + "%";		
		String applicantName = "%" + (String)ob[2].toUpperCase() + "%";	
		String partyCode = "%" + (String)ob[3].toUpperCase() + "%";
		String rentStartDate = "%" + (String)ob[4] + "%";
		String rentEndDate = "%" + (String)ob[5] + "%";
		String noOfPeriods = "%" + (String)ob[6].toUpperCase() + "%";
		String statusFlag = "%" + (String)ob[7].toUpperCase() + "%";
		String routedTo = "%" + (String)ob[8].toUpperCase() + "%";
		
		String queryStr = this.getQuery("80", "EQL");
					
		queryStr += " WHERE NVL(UPPER(r.application_no),' ') LIKE ?1 "
				+ " AND NVL(TO_CHAR(r.application_date,'DD-MM-YYYY'),' ') LIKE ?2 "
				+ " AND NVL(UPPER(r.applicant_name),' ') LIKE ?3 "
				+ " AND NVL(UPPER(r.party_code),' ') LIKE ?4 "
				+ " AND NVL(TO_CHAR(r.rent_start_date,'DD-MM-YYYY'),' ') LIKE ?5 "
				+ " AND NVL(TO_CHAR(r.rent_end_date,'DD-MM-YYYY'),' ') LIKE ?6 "
				+ " AND NVL(UPPER(r.no_of_periods),'-9999') LIKE ?7 "
				+ " AND NVL(UPPER(DECODE(r.status_flag,'D','Draft','S','Submit','A','Approved','T','Return','R','Rejected','N','Pending')),' ') LIKE ?8 "
				+ " AND NVL(UPPER(r.routed_to),' ') LIKE ?9 "		
				+ " AND r.status_flag != 'D' "	
				+ " ORDER BY r.created_on DESC ";
		
		/*select * from PO_T_RENT_REQ_TR r

		WHERE      NVL(UPPER(r.application_no),' ') LIKE '%%' 
		           AND NVL(UPPER(r.applicant_name),' ') LIKE '%%' 
		           AND NVL(UPPER(r.party_code),' ') LIKE '%%' 
		           AND NVL(UPPER(r.no_of_periods),' ') LIKE '%%' 
		           AND NVL(UPPER(r.status_flag),' ') LIKE '%%' 
		           AND NVL(UPPER(r.routed_to),' ') LIKE '%%' 
		           AND NVL(TO_CHAR(r.application_date,'DD-MM-YYYY'),' ') LIKE '%%' 
		           AND NVL(TO_CHAR(r.rent_start_date,'DD-MM-YYYY'),' ') LIKE '%%' 
		           AND NVL(TO_CHAR(r.rent_end_date,'DD-MM-YYYY'),' ') LIKE '%%' 
		            ORDER BY r.created_on DESC 
		 */		
		Query query = em
				.createQuery(queryStr);
		query.setParameter(1, applicationNO);
		query.setParameter(2, applicationDate);
		query.setParameter(3, applicantName);
		query.setParameter(4, partyCode);
		query.setParameter(5, rentStartDate);
		query.setParameter(6, rentEndDate);
		query.setParameter(7, noOfPeriods);
		query.setParameter(8, statusFlag);
		query.setParameter(9, routedTo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpParty(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("74", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpService(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("75", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpCargoType(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("78", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpCargo(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("77", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocMaster
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpLocMaster(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("79", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUom
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpUom(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("76", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*******************************************************************
	*
	* Method Name:			lookUpRoute
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpRoute(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("82", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

}
