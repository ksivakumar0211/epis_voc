/*********************************************************************
*
* File Name:				SelectionOfCargoForBillingSBean.java
* Date of Creation:		    09-JUL-2012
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


package model.portOperation.transaction.selectionOfCargoForBilling;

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
 * Session Bean implementation class SelectionOfCargoForBillingSBean
 */
@Stateless
public class SelectionOfCargoForBillingSBean implements SelectionOfCargoForBillingSBeanRemote, SelectionOfCargoForBillingSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public SelectionOfCargoForBillingSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		10-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		SelectionOfCargoForBillingEBean selectionOfCargoForBillingEBean = (SelectionOfCargoForBillingEBean) obj;
		
		try {
			String assessDocNo = ModelUtil.getMaxValPK("PO_T_UNCLAIMED_CAR_CHG_TR","ASSESS_DOC_NO","ULB/",10);
			
			selectionOfCargoForBillingEBean.setAssess_doc_no(assessDocNo);
			
			em.persist(selectionOfCargoForBillingEBean);
			em.flush();
			return new String[] { "success",selectionOfCargoForBillingEBean.getAssess_doc_no()};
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

		SelectionOfCargoForBillingEBean selectionOfCargoForBillingEBean = (SelectionOfCargoForBillingEBean) obj;
		
		try {
			em.merge(selectionOfCargoForBillingEBean);
			em.flush();
			return new String[] { "success",selectionOfCargoForBillingEBean.getAssess_doc_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		SelectionOfCargoForBillingEBean selectionOfCargoForBillingEBean = em.find(SelectionOfCargoForBillingEBean.class, (String)obj);
		try {
			if(selectionOfCargoForBillingEBean != null)
			{
				em.remove(selectionOfCargoForBillingEBean);
			}			
			return new String[] { "success"};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();			
			return new String[] { "err", e.getMessage() };
		} // end of inner try-catch block;		
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		09-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("91", "EQL");
		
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
	* Date of Creation:		09-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		SelectionOfCargoForBillingEBean selectionOfCargoForBillingEBean = em.find(SelectionOfCargoForBillingEBean.class, obj);

		return selectionOfCargoForBillingEBean;
	}

	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		09-JUL-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		12-JUL-2012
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
			
		String queryStr = this.getQuery("91", "EQL");
					
		queryStr += " WHERE NVL(UPPER(c.i_e_t_flag),' ') LIKE ?1 "
				+ " AND NVL(UPPER(c.logsheet_id),' ') LIKE ?2 "
				+ " AND NVL(UPPER(c.logsheet_srlno),' ') LIKE ?3 "
				+ " AND NVL(UPPER(c.dock_challanno),' ') LIKE ?4 "
				+ " AND NVL(UPPER(c.store_order_id),' ') LIKE ?5 "
				+ " AND NVL(UPPER(c.cargo_code),' ') LIKE ?6 "
				+ " AND NVL(UPPER(c.foreign_costal),' ') LIKE ?7 "
				+ " AND NVL(UPPER(c.fob_cif_value),' ') LIKE ?8 "
				+ " AND NVL(UPPER(c.weight_qty),' ') LIKE ?9 "
				+ " AND NVL(UPPER(c.uom),' ') LIKE ?10 "
				+ " AND NVL(UPPER(c.wharfage_demurrage_charge),' ') LIKE ?11 "
				+ " AND NVL(UPPER(c.from_date),' ') LIKE ?12 "
				+ " AND NVL(UPPER(c.to_date),' ') LIKE ?13 ";
		
		Query query = em
				.createQuery(queryStr);
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);		
		query.setParameter(8, ob[7]);
		
		query.setParameter(9, ob[8]);
		query.setParameter(10, ob[9]);
		query.setParameter(11, ob[10]);		
		query.setParameter(12, ob[11]);
		
		query.setParameter(13, ob[12]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;			
	}
	
	/*********************************************************************
	*
	* Method Name:			populateLogSheetLookup
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLogSheetLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("85", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			populateDockChallanLookup
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateDockChallanLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("86", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			populateStoreOrderLookup
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateStoreOrderLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("87", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			populateUOMLookup
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateUOMLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("89", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			populateCargoLookup
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateCargoLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("90", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		12-JUL-2012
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
				.createQuery(" SELECT c " 
						+ " FROM SelectionOfCargoForBillingEBean c "
						+ " WHERE c.created_by = ?1 " 
						+ " AND c.created_on >= ?2 "
						+ " ORDER BY c.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}// End of Method.
}