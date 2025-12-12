/*********************************************************************
*
* File Name:				RentRequisitionSBean.java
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

package model.portOperation.transaction.rentRequisition;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.transaction.vesselSailOut.VesselSailOutEBean;


@Stateless
public class RentRequisitionSBean implements RentRequisitionSBeanLocal,RentRequisitionSBeanRemote{
	
	@PersistenceContext
	EntityManager em;

	/**
     * Default constructor. 
     */
    public RentRequisitionSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
   	*
   	* Method Name:			returnAccountNoAndBankNameStatus
   	* Date of Creation:		02-April-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To generate the XML String
   	*
   	********************************************************************/	
  
    @Override
    public Object returnAccountNoAndBankNameStatus(Object obj) {
   		
   		String status = null;
   		RentRequisitionEBean rentEBean = (RentRequisitionEBean)obj;
   		
   		Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
			try {
				cs = conn.prepareCall("{? = call EPISVOC.GN_AGENT_ACC_CHECK_FN(?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2, rentEBean.getParty_code());
				cs.setString(3,rentEBean.getAgent_category());
				cs.execute();			
				status = cs.getString(1);
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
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
   		
   		return status;
   		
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
		
		RentRequisitionEBean rentRequisitionEBean = (RentRequisitionEBean) obj;
		
		try {
			String rentReqDocumentNo = ModelUtil.getMaxValPK("PO_T_RENT_REQ_TR","rent_req_document_no","RR/",10);
			String rentReqAmndNo = ModelUtil.getMaxValPK("PO_T_RENT_REQ_TR","rent_req_amend_no","",3);
			
			rentRequisitionEBean.setRent_req_document_no(rentReqDocumentNo);
			rentRequisitionEBean.setRent_req_amend_no(rentReqAmndNo);
			
			rentRequisitionEBean.setApproval_rejection_flag("N");
			rentRequisitionEBean.setVacation_flag("N");
			rentRequisitionEBean.setStatus_flag("S"); // Priyanka Added as per instruction of subhabrata da @ 21.03.2013 //
			em.persist(rentRequisitionEBean);
			em.flush();
			return new String[] { "success",rentRequisitionEBean.getRent_req_document_no()};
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
		RentRequisitionEBean rentRequisitionEBean = (RentRequisitionEBean) obj;
		
		try {
			
			rentRequisitionEBean.setApproval_rejection_flag("N");
			rentRequisitionEBean.setVacation_flag("N");
			em.merge(rentRequisitionEBean);
			em.flush();
			return new String[] { "success",rentRequisitionEBean.getRent_req_document_no()};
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
				RentRequisitionEBean headerEBean = em.find(RentRequisitionEBean.class, new RentRequisitionPK(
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
		String s=this.getQuery("80", "EQL");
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
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		RentRequisitionEBean rentRequisitionEBean = new RentRequisitionEBean();
		/*String strObj = (String)obj;
		String[] pkValArry = strObj.split(",");*/
		String[] pkValArry=(String[])obj;
		rentRequisitionEBean = em.find(RentRequisitionEBean.class,new RentRequisitionPK(pkValArry[0],pkValArry[1]));
		
		
		if (rentRequisitionEBean.getLocation_code() != null && rentRequisitionEBean.getRent_basis() != null) 
		{
			String query = "SELECT l.landtype FROM LandTypeViewEBean l WHERE l.location_cd=?1 and l.rent_basis_cd=?2";
			Query queryForOpnCovr = em.createQuery(query);
			queryForOpnCovr.setParameter(1,rentRequisitionEBean.getLocation_code());
			queryForOpnCovr.setParameter(2,rentRequisitionEBean.getRent_basis());
			ArrayList<Object> openCoveFlagList = (ArrayList<Object>) queryForOpnCovr
					.getResultList();
			if (openCoveFlagList != null || !openCoveFlagList.isEmpty()) {
				String opnCov = openCoveFlagList.get(0).toString();
				rentRequisitionEBean.setOpenClosedFlag(opnCov);
				rentRequisitionEBean.setOpenClosedFlagDesc(opnCov);
			}
		}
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

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		06-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records of this session based on query
	*
	********************************************************************/
	/*
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] obArry = (Object[]) obj;
		String user = (String) obArry[0];
		Date userLastLogindate = (Date) obArry[1];
		
		Query query = em
				.createQuery(" SELECT s " 
						+ " FROM RentRequisitionEBean s "
						+ " WHERE s.created_by = ?1 " 
						+ " AND s.created_on >= ?2 "						
						+ " ORDER BY s.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}*/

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
		
		String rentReqNo = "%" + (String)ob[0].toUpperCase() + "%";
		String applicationDate = "%" + (String)ob[1] + "%";		
		String partyCode = "%" + (String)ob[2].toUpperCase() + "%";
		String rentStartDate = "%" + (String)ob[3] + "%";
		String landType= "%" + (String)ob[4] + "%";
		String rentBasis= "%" + (String)ob[5] + "%";
		String area= "%" + (String)ob[6] + "%";
		String allot_no= "%" + (String)ob[7] + "%";
		
		String zone= (String)ob[9];
		
//		String queryStr = this.getQuery("80", "EQL");
					
		String q = " select r.rent_req_document_no ,to_char(r.application_date,'dd-mm-rrrr') as application_date,r.party_code,r.rent_start_date," 
				 + " land.location_name,r.rent_basis,r.requested_area,r.allotment_order_no,r.rent_req_amend_no,r.status_flag "
				 + " FROM RentRequisitionEBean r , LandTypeViewEBean land "
				 + " WHERE NVL(UPPER(r.rent_req_document_no),' ') LIKE ?1 "
					+ " AND r.location_code =land.location_cd "
					+ " AND NVL(TO_CHAR(r.application_date,'DD-MM-YYYY'),' ') LIKE ?2 "
					+ " AND NVL(UPPER(r.party_code),' ') LIKE ?3 "
					+ " AND NVL(UPPER(r.rent_start_date),' ') LIKE ?4 "
					+ " AND NVL(UPPER(land.location_name),' ') LIKE ?5 "
					+ " AND NVL(UPPER(DECODE(r.rent_basis,'W','Weekly','M','Monthly')),' ') LIKE ?6 " 
					+ " AND NVL(UPPER(r.requested_area),' ') LIKE ?7 "
					+ " AND r.zone_id LIKE ?8"
					+ " AND NVL(UPPER(r.allotment_order_no),' ') LIKE ?9 "
					+ " ORDER BY r.application_date DESC ";
				
		System.out.println("query: "+q);
		Query query = em.createQuery(q);
		
		query.setParameter(1, rentReqNo);
		query.setParameter(2, applicationDate);
		query.setParameter(3, partyCode);
		query.setParameter(4, rentStartDate);
		query.setParameter(5, landType);
		query.setParameter(6, rentBasis);
		query.setParameter(7, area);
		query.setParameter(8, zone);
		query.setParameter(9, allot_no);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<RentRequisitionEBean> newList = new ArrayList<RentRequisitionEBean>();
		
		System.out.println(resultList);
		
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
			Object[] result=(Object[])resultList.get(i);
			RentRequisitionEBean bean =new RentRequisitionEBean();
			
			if(result[0]==null)
				bean.setRent_req_document_no("");
			else
			   bean.setRent_req_document_no(result[0].toString());
			
			if(result[1]==null)
				bean.setApplication_date_s("");
			else
			bean.setApplication_date_s(result[1].toString());
			
			if(result[2]==null)
				bean.setParty_code("");
			else
			bean.setParty_code(result[2].toString());
			
			if(result[3]==null)
				bean.setRent_start_date("");
			else
			bean.setRent_start_date(result[3].toString());
			
			if(result[4]==null)
				bean.setLocation_name("");
			else
			bean.setLocation_name(result[4].toString());
			
			if(result[5]==null)
				bean.setRentBasisDesc("");
			else
			bean.setRentBasisDesc(result[5].toString());
			
			if(result[6]==null)
				bean.setRequested_area("");
			else
			bean.setRequested_area(result[6].toString());
			
			if(result[7]==null)
				bean.setAllotment_order_no("");
			else
			bean.setAllotment_order_no(result[7].toString());
			
			if(result[8]==null)
				bean.setRent_req_amend_no("");
			else
			bean.setRent_req_amend_no(result[8].toString());
			
			if(result[9]==null)
				bean.setStatus_flag("");
			else
			bean.setStatus_flag(result[9].toString());
			
			newList.add(bean);
		}

		return newList;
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

//		String queryStr = this.getQuery("74", "EQL");
		
		//String queryStr = " Select vw.agent_nm,vw.party_cd,vw.agent_category,vw.MESSAGE_FIELD,vw.ACTIVE_FLAG from PO_T_PARTY_2VW vw where vw.active_flag = 'Y' Order by UPPER(vw.agent_nm) ";
		String queryStr = " Select vw.agent_nm,vw.party_cd,vw.agent_category,vw.MESSAGE_FIELD,vw.ACTIVE_FLAG from PO_T_PARTY_2VW vw Order by UPPER(vw.agent_nm) ";
		Query query = em.createNativeQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Party2VwEBean> list = new ArrayList<Party2VwEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			Party2VwEBean bean = new Party2VwEBean();
			bean=(Party2VwEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"agent_nm","party_cd","agent_category","message_field","active_flag"},Party2VwEBean.class.getName());
	
		    list.add(bean);
		    
		}

		return list;	
	}
	
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
	
	public String lookUpAutoAgent(String[] params){
		
		String queryStr = " Select vw.agent_nm,vw.party_cd,vw.agent_category,vw.MESSAGE_FIELD,vw.ACTIVE_FLAG from PO_T_PARTY_2VW vw where ( UPPER(vw.agent_nm) like UPPER(:agent_nm) ) Order by UPPER(vw.agent_nm) ";
		//String s="SELECT agent_nm,party_cd,agent_category,MESSAGE_FIELD FROM Party2VwEBean i where ( UPPER(i.agent_nm) like UPPER(:agent_nm) ) ORDER BY i.agent_nm";
		return ModelUtil.getAutoCompleteLOVNative(em,queryStr,params);
		//return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	
// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//
	
	@Override
	public Object getAgentCategory(Object obj) {
		// TODO Auto-generated method stub
		String party_code=obj.toString();
		Party2VwEBean bean = new Party2VwEBean();
		bean = em.find(Party2VwEBean.class,party_code);
		String agentCategory=bean.getAgent_category();
		return agentCategory;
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
		
//		String queryStr = this.getQuery("78", "EQL");
		
		String queryStr = " Select vw from VSMCargoType1VwEBean vw where vw.active_flag = 'Y' Order by UPPER(vw.cargo_type_desc) ";
		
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
		
//		String queryStr = this.getQuery("77", "EQL");
		
		String queryStr = " SELECT c FROM VSMCargoMst1VwEBean c where c.active_flag = 'Y' Order by  UPPER(c.cargo_cd_desc) ";
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
	
			public String lookUpAutoCargo(String[] params){
				
				String s="SELECT cargo_cd_desc,cargo_cd FROM VSMCargoMst1VwEBean i where ( UPPER(i.cargo_cd_desc) like UPPER(:cargo_cd_desc) ) ORDER BY i.cargo_cd_desc";
				return ModelUtil.getAutoCompleteLOV(em,s,params);	
			}
			
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//
	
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
	
	/*********************************************************************
	*
	* Method Name:			lookUpPackType
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpPackType(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("182", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpVcn(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("183", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	
	
	/*********************************************************************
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
	
// Priyanka Added as per instruction of subhabrata da @ 21.03.2013 : starts //
	
	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupVesselNo(Object obj) {
		
		Object[] param=(Object[]) obj;
		
		Query query = em.createQuery(" SELECT vslNo FROM CalinvVcnVW183EBean vslNo "+
									 " WHERE NVL(DECODE(SUBSTR(vslNo.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " );
		query.setParameter(1, param[1].toString());
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
	
		public String lookUpAutoVesselNo(String[] params){
			
			String s="SELECT vessel_no,vessel_name,vcn FROM CalinvVcnVW183EBean i where NVL(DECODE(SUBSTR(i.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zone " +
			         "AND ( UPPER(i.vessel_no) like UPPER(:vessel_no) ) ORDER BY i.vessel_no";
			return ModelUtil.getAutoCompleteLOV(em,s,params);	
		}
		
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//
	
	/*********************************************************************
	*
	* Method Name:			lookupLandType
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupLandType(Object obj) {
		
		Object[] param=(Object[]) obj;
		
		Query query = em.createQuery(" SELECT l FROM LandTypeViewEBean l Where l.landtype=?1 "+
									 " AND zone_id = ?2 " );
		
		query.setParameter(1, param[0].toString());
		query.setParameter(2, param[1].toString());
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
	
				public String lookUpAutoLandType(String[] params){
					System.out.println(params[5]);
					String s="SELECT location_name,rent_basis,base_rate,rent_basis_cd,location_cd FROM LandTypeViewEBean i " +
							" where i.zone_id LIKE :zone AND UPPER(i.landtype) = UPPER(:open_close) " +
							" AND UPPER(i.location_name) like UPPER(:location_name)  ";
					String rtn = ModelUtil.getAutoCompleteLOV(em,s,params);	
					return rtn;
				}

	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//
				
// Priyanka Added as per instruction of subhabrata da @ 21.03.2013 : ends //

				@Override
				public String isLicenseOrBGDateAvailable(String party_cd,String agent_category) {
					String isLicenseOrBGDateAvailable=null;
					try{
					Query query = em.createNativeQuery("select GN_AGENT_LICENSE_CHECK_FN (?1, ?2) from dual");
					query.setParameter(1, party_cd);
					query.setParameter(2, agent_category);
					ArrayList<Object> resultlst= (ArrayList<Object>)query.getResultList();
					if(resultlst.size()!=0)
					{
						if(resultlst.get(0)==null || resultlst.get(0).toString().trim().equals("") )
						{
							isLicenseOrBGDateAvailable="";
						}
						else
						{
							isLicenseOrBGDateAvailable=resultlst.get(0).toString().trim();
						}
					}
					}catch (Exception e) {
						e.printStackTrace();
						if(e instanceof PersistenceException)
						{
							isLicenseOrBGDateAvailable=getErrorOracle(e);
							int se = isLicenseOrBGDateAvailable.indexOf(":");
				            int ee = isLicenseOrBGDateAvailable.indexOf("\n");
				            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(se,ee);
				            int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
				            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(c);
				            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.replace(":", "");
						}
						else{
							isLicenseOrBGDateAvailable=e.getMessage();
							int se = isLicenseOrBGDateAvailable.indexOf(":");
				            int ee = isLicenseOrBGDateAvailable.indexOf("\n");
				            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(se,ee);
				            int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
				            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(c);
				            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.replace(":", "");
				           
						}
					}
					return isLicenseOrBGDateAvailable;
				}
				
		private String getErrorOracle(Throwable e){
	        final String ORACLE = "ORA";
	       
	        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
	                return e.getCause().toString();
	        } else if(e.getCause() != null){
	                return getErrorOracle(e.getCause());
	        } else {
	                return null;
	        }
	    }
}
