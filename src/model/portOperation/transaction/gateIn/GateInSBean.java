/*********************************************************************
*
* File Name:				GateInSBean.java
* Date of Creation:		    03-JUL-2012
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

package model.portOperation.transaction.gateIn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;


/**
 * Session Bean implementation class GateInSBean
 */
@Stateless
public class GateInSBean implements GateInSBeanRemote, GateInSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public GateInSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		GateInEBean gateInEBean = (GateInEBean) obj;
		
		try {
			String gateInDocNo = ModelUtil.getMaxValPK("PO_T_GATE_IN_TR","GATE_IN_DOCUMENT_NO","GI/",10);
			
			gateInEBean.setGate_in_document_no(gateInDocNo);
			
			em.persist(gateInEBean);
			em.flush();
			return new String[] { "success",gateInEBean.getGate_in_document_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		GateInEBean gateInEBean = (GateInEBean) obj;
		
		try {
			em.merge(gateInEBean);
			em.flush();
			return new String[] { "success",gateInEBean.getGate_in_document_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		GateInEBean gateInEBean = em.find(GateInEBean.class, (String)obj);
		
		try {
			if(gateInEBean != null)
			{
				em.remove(gateInEBean);
			}
			return new String[] { "success"};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} // end of try-catch block;		
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("55", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		GateInEBean gateInEBean = em.find(GateInEBean.class, obj);

		return gateInEBean;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		03-JUL-2012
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
				.createQuery(" SELECT g " 
						+ " FROM GateInEBean g "
						+ " WHERE g.created_by = ?1 " 
						+ " AND g.created_on >= ?2 "
						+ " ORDER BY g.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getQuery(String queryID,String type)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String query = null;
		try {
			cs = conn.prepareCall("{? = call PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, queryID);
			cs.setString(3, type);		
			cs.execute();
			query = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return query;
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			populateOperationCodeLookup
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateOperationCodeLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("72", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			populateVehicleTypeLookup
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVehicleTypeLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("71", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populatePartyCodeLookup
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePartyCodeLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("73", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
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
		
		String gateId = "%" + (String)ob[0].toUpperCase() + "%";
			
		String gateInPerson = "%" + (String)ob[1].toUpperCase() + "%";		
		String purposeOfVisit = "%" + (String)ob[2] + "%";
		String gateInTime_s = "%" + (String)ob[3].toUpperCase() + "%";
		
		String queryStr = this.getQuery("55", "EQL");
					
		queryStr += " WHERE NVL(UPPER(g.gate_id),' ') LIKE ?1 "
				+ " AND NVL(UPPER(g.gate_in_person),' ') LIKE ?2 "
				+ " AND NVL(UPPER(g.purpose_of_visit),' ') LIKE ?3 "			
				+ " AND NVL(TO_CHAR(g.gate_in_time,'DD-MM-YYYY HH24:MI'),' ') LIKE ?4 ";
		
		Query query = em
				.createQuery(queryStr);
		query.setParameter(1, gateId);
		query.setParameter(2, gateInPerson);
		query.setParameter(3, purposeOfVisit);		
		query.setParameter(4, gateInTime_s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;			
	}

}
