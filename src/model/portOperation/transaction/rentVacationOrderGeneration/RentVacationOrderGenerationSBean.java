/*********************************************************************
*
* File Name:				RentVacationOrderGenerationSBean.java
* Date of Creation:		    04-JUN-2012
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

package model.portOperation.transaction.rentVacationOrderGeneration;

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

import model.portOperation.transaction.rentVacationApplication.RentVacationApplicationEBean;
import model.portOperation.transaction.rentVacationApplication.RentVacationApplicationPK;
import model.util.ModelUtil;

@Stateless
public class RentVacationOrderGenerationSBean implements RentVacationOrderGenerationSBeanLocal,RentVacationOrderGenerationSBeanRemote {

	
	@PersistenceContext
	EntityManager em;
		
	public RentVacationOrderGenerationSBean() {
		super();
	}

	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		RentVacationApplicationEBean rentVacationEBean = (RentVacationApplicationEBean) obj;
		
		try {
			String rentVacDocumentNo = ModelUtil.getMaxValPK("PO_T_RENT_VAC_TR","rent_vac_document_no","RVA/",10);
			String rentVacAmndNo = ModelUtil.getMaxValPK("PO_T_RENT_VAC_TR","rent_vac_amend_no","",3);
			
			rentVacationEBean.setRent_vac_document_no(rentVacDocumentNo);
			rentVacationEBean.setRent_vac_amend_no(rentVacAmndNo);
			
			rentVacationEBean.setApproval_rejection_flag("N");
			rentVacationEBean.setVacation_flag("N");
			rentVacationEBean.setStatus_flag("S");
			
			em.persist(rentVacationEBean);
			em.flush();
			return new String[] { "success",rentVacationEBean.getRent_vac_document_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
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
		// TODO Auto-generated method stub
		RentVacationApplicationEBean rentVacationEBean = (RentVacationApplicationEBean) obj;
		
		try {
							
			String vacOrderNo = this.getKey();
			
			rentVacationEBean.setStatus_flag("A");
			
			rentVacationEBean.setApproval_rejection_flag("A");
			if(rentVacationEBean.getVacation_flag().equals("Y")) {
				rentVacationEBean.setVacation_order_no(vacOrderNo);
			}
			
			rentVacationEBean.setVacation_on(new java.util.Date());
			
			rentVacationEBean.setApproval_rejection_flag(rentVacationEBean.getApproval_rejection_flag());
			/*rentVacationEBean.setVacation_flag("N");*/
			em.merge(rentVacationEBean);
			em.flush();
			return new String[] { "success",rentVacationEBean.getRent_vac_document_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.		
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase. (Not in Use)
	*
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try {
			//userTransaction.begin();
			if(((String[])obj).length == 2)
			{
				RentVacationApplicationEBean headerEBean = em.find(RentVacationApplicationEBean.class, new RentVacationApplicationPK(
													((String[])obj)[0],((String[])obj)[1])
													);
				if(headerEBean != null)
				{
				  em.remove(headerEBean);
				  em.flush();
				  //userTransaction.commit();
				}
			}
//			else if(((String[])obj).length == 4)
//			{
//				String detailBeanName = ((String[])obj)[3];
//								
//				if(detailBeanName.equals("CALINFDetailEBean"))
//				{
//					CALINFDetailEBean calinfDetailEBean = em.find(CALINFDetailEBean.class,new CALINFDetailPk(
//	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2])
//		                                            );
//	  				if(calinfDetailEBean != null)
//	  				{
//	  					em.remove(calinfDetailEBean);
//	  					//em.flush();
//	  					//userTransaction.commit();
//	  				}
//				}
//					
//			}	// end of outer most if-else block.
			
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
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] obArry = (Object[]) obj;
		String user = (String) obArry[0];
		String zoneId = (String) obArry[1];
		
		/*Query query = em
				.createQuery(" SELECT r " 
						+ " FROM RentRequisitionEBean r "
						+ " WHERE r.created_by = ?1 "
						+ " AND r.zone_id = ?2 "
						+ " AND r.survey_closer = ?3 ");*/
		String s=this.getQuery("94", "EQL");
		Query query = em.createQuery(s);
		/*query.setParameter(1, user);
		query.setParameter(2, zoneId);
		query.setParameter(3, "N");*/
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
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
		RentVacationApplicationEBean rentVacationEBean = new RentVacationApplicationEBean();
		/*String strObj = (String)obj;
		String[] pkValArry = strObj.split(",");*/
		String[] pkValArry=(String[])obj;
		rentVacationEBean = em.find(RentVacationApplicationEBean.class,new RentVacationApplicationPK(pkValArry[0],pkValArry[1]));

		return rentVacationEBean;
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
		
		String allotmentOrderNO = "%" + (String)ob[0].toUpperCase() + "%";
		String allotmentOrderDate = "%" + (String)ob[1] + "%";		
		String partyCode = "%" + (String)ob[2].toUpperCase() + "%";	
		String applicationNo = "%" + (String)ob[3].toUpperCase() + "%";
		String applicationDate = "%" + (String)ob[4] + "%";
		String applicantName = "%" + (String)ob[5].toUpperCase() + "%";
		String partyName = "%" + (String)ob[6].toUpperCase() + "%";
		String vacationReason = "%" + (String)ob[7].toUpperCase() + "%";
		String statusFlag = "%" + (String)ob[8].toUpperCase() + "%";
		String vacationFlag = "%" + (String)ob[9].toUpperCase() + "%";
		/*String routedTo = "%" + (String)ob[10].toUpperCase() + "%";*/
		
		String queryStr = this.getQuery("174", "EQL");
					
		queryStr += " WHERE NVL(TO_CHAR(rv.allotment_order_no),' ') LIKE ?1 "
				+ " AND NVL(TO_CHAR(rv.allotment_order_date,'DD-MM-YYYY'),' ') LIKE ?2 "
				+ " AND NVL(UPPER(rv.party_code),' ') LIKE ?3 "
				+ " AND NVL(UPPER(rv.application_no),' ') LIKE ?4 "
				+ " AND NVL(TO_CHAR(rv.application_date,'DD-MM-YYYY'),' ') LIKE ?5 "
				+ " AND NVL(UPPER(rv.applicant_name),' ') LIKE ?6 "
				+ " AND NVL(UPPER(rv.party_name),' ') LIKE ?7 "
				+ " AND NVL(UPPER(rv.vacation_reason),' ') LIKE ?8 "
				+ " AND NVL(UPPER(DECODE(rv.status_flag,'D','Draft','S','Submit','A','Approved','T','Return','R','Rejected','N','Pending')),' ') LIKE ?9 "
				+ " AND NVL(UPPER(DECODE(rv.vacation_flag,'Y','Yes','N','No')),' ') LIKE ?10";
		
				/*+ " AND NVL(UPPER(r.routed_to),' ') LIKE ?11 "*/		
				/*+ " ORDER BY rv.created_on DESC ";*/
		
		Query query = em
				.createQuery(queryStr);
		query.setParameter(1, allotmentOrderNO);
		query.setParameter(2, allotmentOrderDate);
		query.setParameter(3, partyCode);
		query.setParameter(4, applicationNo);
		query.setParameter(5, applicationDate);
		query.setParameter(6, applicantName);
		query.setParameter(7, partyName);
		query.setParameter(8, vacationReason);
		query.setParameter(9, statusFlag);
		query.setParameter(10, vacationFlag);
		/*query.setParameter(11, routedTo);*/
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		System.out.println(resultList);

		return resultList;
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAllotMentOrder
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	/*@Override*/
	public Object lookUpAllotMentOrder(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("95", "EQL");
		
		Query query = em
				.createQuery(queryStr);
		/*Query query = em
				.createQuery("SELECT alto FROM AllotmentOrderVWEBean95 alto");*/
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			getKey
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getKey()
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql = "SELECT PO_COMMON_UTILITY_PKG.PO_PRIMARY_KEY_GEN_FUNC('PO_T_RENT_VAC_TR','VO') FROM DUAL";
		/*String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";*/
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
}
