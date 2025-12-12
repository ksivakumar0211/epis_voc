/*********************************************************************
*
* File Name:				TollChargeSBean.java
* Date of Creation:		    11-JULY-2012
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
package model.portOperation.transaction.tollChargeEntryScreen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;


@Stateless
public class TollChargeSBean implements TollChargeSBeanRemote, TollChargeSBeanLocal {
	
	@PersistenceContext
	EntityManager em;

	private final DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		TollChargeEBean tollEBean = (TollChargeEBean) obj;
		
		try
		{	
			/* Added by Soumita to set Toll_date field */
			Date date=new Date();
			String today = dateFormat.format(date);
			date=ModelUtil.stringToDateYYYY(today);
			tollEBean.setToll_date(date);
			/* adding ends : Soumita */
			String docNumber = ModelUtil.getMaxValPK("PO_T_TOLL_TR","TOLL_DOCUMENT_NUMBER","TCE/",10);
			tollEBean.setToll_document_number(docNumber);
			tollEBean.setStatus_flag("S");			
			em.persist(tollEBean);
			em.flush();
			return new String[] { "success",tollEBean.getToll_document_number()};
		}
		catch (Exception e) 
		{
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
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object edit(Object obj) {
		

		// TODO Auto-generated method stub
		
		TollChargeEBean tollEBean = (TollChargeEBean) obj;
		
		try{
			tollEBean.setStatus_flag(tollEBean.getStatus_flag());
			em.merge(tollEBean);
			em.flush();

			return new String[] { "success", tollEBean.getToll_document_number()};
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
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		12-JULY-2012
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
			if(((String[])obj).length == 1)
			{
				TollChargeEBean tollEBean = em.find(TollChargeEBean.class,((String[])obj)[0]);
				if(tollEBean != null)
				{
				  em.remove(tollEBean);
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
	* Date of Creation:		12-JULY-2012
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

		@Override
		public Object getByPK(Object obj) {
		
		String[] pkValArry=(String[])obj;
		
		

		TollChargeEBean tollEBean = new TollChargeEBean();
		tollEBean = em.find(TollChargeEBean.class, pkValArry[0]);
		
		String tollCategoryQuery="SELECT tc.toll_category FROM TollCategoryView101EBean tc WHERE tc.toll_category_cd=?1";
		Query query1 = em.createQuery(tollCategoryQuery);
		query1.setParameter(1, tollEBean.getToll_category());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
		if(resultList1 != null || !resultList1.isEmpty())
		{
			
			tollEBean.setToll_category_desc(resultList1.get(0).toString());
		}
		
		
		/*String tollTypeIdQuery="SELECT t.permit_type_desc FROM TollTypeIdView100EBean t WHERE t.permit_type_id=?1";
		Query query2 = em.createQuery(tollTypeIdQuery);
		query2.setParameter(1, tollEBean.getToll_type_id());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList2 = (ArrayList<Object>) query2.getResultList();
		if(resultList2 != null || !resultList2.isEmpty())
		{
			
			tollEBean.setToll_type_id_desc(resultList2.get(0).toString());
		}*/
		
		/*String operationCodeQuery="SELECT t.mode_of_operation FROM ModeOfOperationView96EBean t WHERE t.mode_of_operation_id=?1";
		Query query3 = em.createQuery(operationCodeQuery);
		query3.setParameter(1, tollEBean.getOperation_code());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList3 = (ArrayList<Object>) query3.getResultList();
		if(resultList3 != null || !resultList3.isEmpty())
		{
			
			tollEBean.setOperation_code_desc(resultList3.get(0).toString());
		}*/
		
		
		String vehicleTypeQuery="SELECT t.veh_type FROM VehicleTypeView98EBean t WHERE t.veh_type_id=?1";
		Query query4 = em.createQuery(vehicleTypeQuery);
		query4.setParameter(1, tollEBean.getVehicle_type());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList4 = (ArrayList<Object>) query4.getResultList();
		if(resultList4 != null || !resultList4.isEmpty())
		{
			
			tollEBean.setVehicle_type_desc(resultList4.get(0).toString());
		}
		
		/*String partyCodeQuery="SELECT t.agent_nm FROM PoTParty1view97EBean t WHERE t.party_cd=?1";
		Query query5 = em.createQuery(partyCodeQuery);
		query5.setParameter(1, tollEBean.getParty_code());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList5 = (ArrayList<Object>) query5.getResultList();
		if(resultList5 != null || !resultList5.isEmpty())
		{
			
			tollEBean.setParty_code_desc(resultList5.get(0).toString());
		}
		*/
		
		/*String tollAreaQuery="SELECT t.permit_area FROM PoMTollArea1View99EBean t WHERE t.permit_area_id=?1";
		Query query6 = em.createQuery(tollAreaQuery);
		query6.setParameter(1, tollEBean.getToll_area_id());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList6 = (ArrayList<Object>) query6.getResultList();
		if(resultList6 != null || !resultList6.isEmpty())
		{
			
			tollEBean.setToll_area_id_desc(resultList6.get(0).toString());
		}*/
		
		/*String permitNoQuery="SELECT p.applicant_name FROM PermitNoView128EBean p WHERE p.permit_card_number=?1";
		Query query7= em.createQuery(permitNoQuery);
		query7.setParameter(1, tollEBean.getPermit_no());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList7 = (ArrayList<Object>) query7.getResultList();
		if(resultList7 != null || !resultList7.isEmpty())
		{
			
			tollEBean.setPermit_no_desc(resultList7.get(0).toString());
		}*/
		
		
		return tollEBean;
	}
	

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		12-JULY-2012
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
		//=======================================================
		String toll_received_from = (String)ob[0];
		String toll_category = (String)ob[1];
		String toll_type_id = (String)ob[2];
		String operation_code = (String)ob[3];
		String vehicle_no = (String)ob[4];
		String vehicle_type = (String)ob[5];
		String vehicle_agent = (String)ob[6];
		String toll_area_id =(String)ob[7];
		String visit_purpose = (String)ob[8];
		String toll_date_s = (String)ob[9];
		String statusFlagDesc = (String)ob[10];
		
		if(toll_received_from.equals(""))		
			toll_received_from += "%";
		else
			toll_received_from = "%"+toll_received_from+"%";
		
		if(toll_category.equals(""))		
			toll_category += "%";
		else
			toll_category = "%"+toll_category+"%";
		
		if(toll_type_id.equals(""))		
			toll_type_id += "%";
		else
			toll_type_id = "%"+toll_type_id+"%";
		
		if(operation_code.equals(""))		
			operation_code += "%";
		else
			operation_code = "%"+operation_code+"%";
		
		
		if(vehicle_no.equals(""))		
			vehicle_no += "%";
		else
			vehicle_no = "%"+vehicle_no+"%";
		
		
		if(vehicle_type.equals(""))		
			vehicle_type += "%";
		else
			vehicle_type = "%"+vehicle_type+"%";
		
		
		if(vehicle_agent.equals(""))		
			vehicle_agent += "%";
		else
			vehicle_agent = "%"+vehicle_agent+"%";
		
		
		if(toll_area_id.equals(""))		
			toll_area_id += "%";
		else
			toll_area_id = "%"+toll_area_id+"%";
		
		if(visit_purpose.equals(""))		
			visit_purpose += "%";
		else
			visit_purpose = "%"+visit_purpose+"%";
		
		
		if(toll_date_s.equals(""))		
			toll_date_s += "%";
		else
			toll_date_s = "%"+toll_date_s+"%";
		
		if(statusFlagDesc.equals(""))		
			statusFlagDesc += "%";
		else
			statusFlagDesc = "%"+statusFlagDesc+"%";
		   
		//SELECT p FROM PoTTollTrView102EBean p WHERE p.status_flag IN ('Draft','Submit') AND UPPER(NVL(p.toll_received_from,'0')) LIKE ?1 AND UPPER(NVL(p.toll_category,'0')) LIKE ?2 AND UPPER(NVL(p.toll_type_id,'0')) LIKE ?3 AND UPPER(NVL(p.operation,'0')) LIKE ?4 AND UPPER(NVL(p.vehicle_no,'0')) LIKE ?5 AND UPPER(NVL(p.vehicle_type,'0')) LIKE ?6 AND UPPER(NVL(p.vehicle_agent,'0')) LIKE ?7 AND UPPER(NVL(p.toll_area_id,'0')) LIKE ?8 AND UPPER(NVL(p.visit_purpose,'0')) LIKE ?9 AND UPPER(NVL(TO_CHAR(p.toll_date_s,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?10 AND UPPER(NVL(DECODE(p.status_flag,'D','Draft','S','Submit'),'0')) LIKE ?11 ORDER BY p.toll_document_number
		String s = this.getQuery("102", "EQL");
		Query query = em.createQuery(s);
		
		
		query.setParameter(1, toll_received_from.toUpperCase());
		query.setParameter(2, toll_category.toUpperCase());
		query.setParameter(3, toll_type_id.toUpperCase());
		query.setParameter(4, operation_code.toUpperCase());
		query.setParameter(5, vehicle_no.toUpperCase());
		query.setParameter(6, vehicle_type.toUpperCase());
		query.setParameter(7, vehicle_agent.toUpperCase());
		query.setParameter(8, toll_area_id.toUpperCase());
		query.setParameter(9, visit_purpose.toUpperCase());
		query.setParameter(10, toll_date_s.toUpperCase());
		query.setParameter(11, statusFlagDesc.toUpperCase());
	
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	@Override
	public Object populateTollCategoryLookup(Object obj) {
		String s = this.getQuery("101", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	@Override
	public Object populateTollTypeIdLookup(Object obj) {
		
		String s = this.getQuery("100", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	@Override
	public Object populateOperationCodeLookup(Object obj) {
		String s = this.getQuery("96", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	@Override
	public Object populateVehicleTypeLookup(Object obj) {
		String s = this.getQuery("98", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	@Override
	public Object populatePartyCodeLookup(Object obj) {
		String s = this.getQuery("97", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	@Override
	public Object populateTollAreaLookup(Object obj) {
		String s = this.getQuery("99", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	@Override
	public Object populatePermitNoLookup(Object obj) {
		String s = this.getQuery("128", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		11-JULY-2012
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
	* Method Name:			getErrorOracle
	* Date of Creation:		07-OCT-2012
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
	

	

	
}
