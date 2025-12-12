package model.portOperation.transaction.weighment;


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
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class WeighmentSBean
 */
@Stateless
public class WeighmentSBean implements WeighmentSBeanRemote, WeighmentSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public WeighmentSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		WeighmentEBean weighmentEBean = (WeighmentEBean) obj;
				
		try {
			String wighmentCode = ModelUtil.getMaxValPK("PO_T_WEIGHMENT_TR","WEIGHMENT_NO","WNO/",10);
			
			weighmentEBean.setWeighment_no(wighmentCode);
			
			em.persist(weighmentEBean);
			em.flush();
			return new String[] { "success",weighmentEBean.getWeighment_no()};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		WeighmentEBean weighmentEBean = (WeighmentEBean) obj;
		
		try {
			em.merge(weighmentEBean);
			em.flush();
			return new String[] { "success",weighmentEBean.getWeighment_no()};
		} catch (Exception e) {
//			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			return new String[] { "err", eMsg};
		}
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase (NOT IN USE).
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		try{
			WeighmentEBean weighmentEBean=(WeighmentEBean) em.find(WeighmentEBean.class, obj.toString());
			em.remove(weighmentEBean);
			return new String[] {"success", obj.toString()};
		}
   		catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
  
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
//		String queryStr = this.getQuery("105", "EQL");
//		
//		Query query = em
//				.createQuery(queryStr);
//			
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		return resultList;
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		WeighmentEBean weighmentEBean = em.find(WeighmentEBean.class, obj);

		return weighmentEBean;
	}

	/*********************************************************************
	*
	* Method Name:			lookupPermitNo
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupPermitNo(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("106", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupGatePassNo
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupGatePassNo(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("107", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDockChlan
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupDockChlan(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("108", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAssessment
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupAssessment(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("120", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDeliveryOrder
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupDeliveryOrder(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("171", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}

	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getQuery(String queryId,String queryType)
	{
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-JUN-2012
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
				.createQuery(" SELECT w " 
						+ " FROM WeighmentEBean w "
						+ " WHERE w.created_by = ?1 " 
						+ " AND w.created_on >= ?2 "
						+ " ORDER BY w.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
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
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		04-JUL-2012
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
		
		String machineId = "%" + (String)ob[0].toUpperCase() + "%";
		String weighmentDt_s = "%" + (String)ob[1].toUpperCase() + "%";
		String emptyVehicleWt = "%" + (String)ob[2] + "%";
		String loadedVehicleWt = "%" + (String)ob[3].toUpperCase() + "%";
		String weighmentNo = "%" + (String)ob[4].toUpperCase() + "%";
		
		//String queryStr = this.getQuery("105", "EQL");
		
		//using the WeighmentEBean and commented the view for show WeighmentVw105EBean.
		String queryStr = " Select w from WeighmentEBean w"+				 
				" WHERE NVL(UPPER(w.machine_id),' ') LIKE ?1 "
				 + " AND NVL(TO_CHAR(w.weighment_date,'DD-MM-YYYY HH24:MI'),' ') LIKE ?2 "
				 + " AND NVL(UPPER(w.empty_vehicle_wt),'-999') LIKE ?3 "			
				 + " AND NVL(TO_CHAR(w.loaded_vehicle_wt),'-999') LIKE ?4 "
				 + " AND NVL(UPPER(w.weighment_no),' ') LIKE ?5 " +
				 " Order by w.weighment_no desc ";
		
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, machineId);
		query.setParameter(2, weighmentDt_s);
		query.setParameter(3, emptyVehicleWt);		
		query.setParameter(4, loadedVehicleWt);
		query.setParameter(5, weighmentNo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;			
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupIaEA
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	@Override
	public Object lookupIaEA(Object obj) {
		
		Query query = em.createQuery("SELECT v FROM IaEaWeighmentVwEBean v");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	//Vehicle no validation has been added on 
	@Override
	public String vehicleNoCheck(Object obj)
	{
		WeighmentEBean gatepassLicenseEBean = (WeighmentEBean) obj;
		Query query = em
				.createNativeQuery(" select po_process_pkg.PO_VALIDATE_VEHICLE_NO(?1) from dual ");
		
		query.setParameter(1, gatepassLicenseEBean.getVehicle_no());
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String result = resultList.get(0).toString();
		return result;
	}
	
	//Checking vehicle with same vehicle no.
	public Object vehicleNo(String vehcl)
	{
		//CALINFHeaderEBean obj = (CALINFHeaderEBean)ob;
		//String amount = request.getParameter("amount");
		//if (amount==null){amount="0";}
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT MIN(TO_CHAR(WEIGHMENT_DATE,'dd-mm-rrrr HH24:MM')) WEIGHMENT_DATE FROM PO_T_WEIGHMENT_TR V WHERE V.VEHICLE_NO='"+vehcl+"' ";
		String query="";
		//Date query=new Date();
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
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			/*query_s = rs1.getString(1);
			query = ModelUtil.stringToDateTimeYYYY(query_s);*/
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
	
	public Object emptyWeight(String vehcl)
	{
		//CALINFHeaderEBean obj = (CALINFHeaderEBean)ob;
		//String amount = request.getParameter("amount");
		//if (amount==null){amount="0";}
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT EMPTY_VEHICLE_WT FROM PO_T_WEIGHMENT_TR V WHERE V.VEHICLE_NO='"+vehcl+"' ";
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
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			/*query_s = rs1.getString(1);
			query = ModelUtil.stringToDateTimeYYYY(query_s);*/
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
	
	
}// End of SBean Class
