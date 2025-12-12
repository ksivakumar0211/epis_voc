/*********************************************************************
*
* File Name:				LogSheetReconciliationSBean.java
* Date of Creation:		    08-JUN-2012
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

package model.portOperation.transaction.logSheetReconciliation;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.NotSupportedException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.util.ModelUtil;

/**
 * Session Bean implementation class LogSheetReconciliationSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class LogSheetReconciliationSBean implements LogSheetReconciliationSBeanRemote, LogSheetReconciliationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
    /**
     * Default constructor. 
     */
    public LogSheetReconciliationSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		08-JUN-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		Object []obArry = (Object[])obj;
		
		LogSheetReconciliationEBean bean = (LogSheetReconciliationEBean)obArry[0];
		
		@SuppressWarnings("rawtypes")
		ArrayList logSheetCargoList = (ArrayList)obArry[1];
		
		try {
			userTransaction.begin();
			try {
				for(int ctr = 0;ctr < logSheetCargoList.size(); ctr++ )
				{
					LogSheetReconciliationEBean logSheetReconciliationEBean = (LogSheetReconciliationEBean)logSheetCargoList.get(ctr);
					
					String reconcileNo = ModelUtil.getMaxValPK("PO_TH_RECONCILE_TR","RECONCILE_NUMBER","RCN/",10);
					
					logSheetReconciliationEBean.setReconcile_number(reconcileNo); // Set PK
					logSheetReconciliationEBean.setReconcile_date(new Date());
					
					/* The following codes are commented by Achintya on 10-AUG-2012
					 * as advised by Suman Da & Subhabrata Da 
					 * */
//					logSheetReconciliationEBean.setIgm_no(bean.getIgm_no());
//					logSheetReconciliationEBean.setIgm_date(bean.getIgm_date());					
//					logSheetReconciliationEBean.setLine_no(bean.getLine_no());
//					logSheetReconciliationEBean.setSub_line_no(bean.getSub_line_no());
//					logSheetReconciliationEBean.setCargo_desc(bean.getCargo_desc());
//					logSheetReconciliationEBean.setTonnage(bean.getTonnage());
					/* Achintya End - 10-AUG-2012 */
					
					logSheetReconciliationEBean.setIa_ea_no(bean.getIa_ea_no());
					logSheetReconciliationEBean.setIa_ea_date_s(bean.getIa_ea_date_s());
					logSheetReconciliationEBean.setItem_no(bean.getItem_no());					
					logSheetReconciliationEBean.setCargo_code(bean.getCargo_code());
					logSheetReconciliationEBean.setIaea_quantity(bean.getIaea_quantity());
					logSheetReconciliationEBean.setIaea_uom(bean.getIaea_uom());
					
					logSheetReconciliationEBean.setZone_id(bean.getZone_id());
					
					logSheetReconciliationEBean.setRecon_closure("N");// Set Default value.
					logSheetReconciliationEBean.setRecon_activity("N");// Set Default value.
					
					logSheetReconciliationEBean.setVcn(bean.getVcn());
					
					em.persist(logSheetReconciliationEBean);
					em.flush();				
				}
				userTransaction.commit();		
				return new String[] { "success",""};
			} catch (Exception e) {;
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}		
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
		
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
				
		try {
			userTransaction.begin();
			
			LogSheetReconciliationEBean logSheetReconciliationEBean = em.find(LogSheetReconciliationEBean.class, (String)obj);
			try {
				if(logSheetReconciliationEBean != null)
				{
					em.remove(logSheetReconciliationEBean);
				}
				userTransaction.commit();
				return new String[] { "success"};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			} // end of inner try-catch block;	
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} // end of outer try-catch block;		
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("24", "EQL");
		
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
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/		
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		08-JUN-2012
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
	* Method Name:			populateIGMLookup
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIGMLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("15", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;		
	}

	/*********************************************************************
	*
	* Method Name:			populateLogSheetMultiLookup
	* Date of Creation:		09-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLogSheetMultiLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String logSheetNoList = "'Z'";
				
		if(obj != null)
		{
			@SuppressWarnings("rawtypes")
			ArrayList logSheetList = (ArrayList)obj;
			
			for(int ctr = 0;logSheetList != null && ctr < logSheetList.size();ctr++)
			{
				LogSheetReconciliationEBean logSheetReconciliationEBean = (LogSheetReconciliationEBean)logSheetList.get(ctr);
				if(!(logSheetNoList.equals("'Z'")))
				{
					logSheetNoList += ",'" + logSheetReconciliationEBean.getLog_sheet_no() + "'";
					logSheetNoList += "||'" + logSheetReconciliationEBean.getCargo_description() + "'";
				}
				else
				{
					logSheetNoList = "'" + logSheetReconciliationEBean.getLog_sheet_no() + "'";
					logSheetNoList += "||'" + logSheetReconciliationEBean.getCargo_description() + "'";
				}
			}
		}
		
		String queryStr = this.getQuery("16", "EQL");
		
		queryStr += " WHERE ls.logsheet_no||ls.cargo_description NOT IN (" + logSheetNoList + ")";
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
	* Date of Creation:		09-JUN-2012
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
		
		/* The following codes are blocked by Achintya on 13-AUG-2012 
		 * as advised by Suman Da & Subhabrata Da 
		 * */
		
//		String reconcileNo = "%" + (String)ob[0].toUpperCase() + "%";
//		
//		String reconcileDt_s = "%" + (String)ob[1] + "%";		
//		String igmNo = "%" + (String)ob[2].toUpperCase() + "%";		
//		String igmDt_s = "%" + (String)ob[3] + "%";
//		String lineNo = "%" + (String)ob[4].toUpperCase() + "%";
//		String subLineNo = "%" + (String)ob[5].toUpperCase() + "%";
//		String cargoDesc = "%" + (String)ob[6].toUpperCase() + "%";
//		String tonnage = "%" + (String)ob[7].toUpperCase() + "%";
//		String logSheetNo = "%" + (String)ob[8].toUpperCase() + "%";		
//		String logSheetDt_s = "%" + (String)ob[9] + "%";		
//		String cargoSrlNo = "%" + (String)ob[10].toUpperCase() + "%";
//		String cargoDescription = "%" + (String)ob[11].toUpperCase() + "%";
//		String qty = "%" + (String)ob[12].toUpperCase() + "%";
//		String uom = "%" + (String)ob[13].toUpperCase() + "%";
//		
//		String queryStr = this.getQuery("24", "EQL");
//					
//		queryStr += " WHERE NVL(UPPER(sv.reconcile_number),' ') LIKE ?1 "
//				+ " AND NVL(UPPER(sv.igm_no),' ') LIKE ?2 "
//				+ " AND NVL(UPPER(sv.line_no),' ') LIKE ?3 "
//				+ " AND NVL(UPPER(sv.sub_line_no),' ') LIKE ?4 "
//				+ " AND NVL(UPPER(sv.cargo_desc),' ') LIKE ?5 "
//				+ " AND NVL(UPPER(sv.tonnage),' ') LIKE ?6 "
//				+ " AND NVL(UPPER(sv.log_sheet_no),' ') LIKE ?7 "
//				+ " AND NVL(UPPER(sv.cargo_srl_no),' ') LIKE ?8 "
//				+ " AND NVL(UPPER(sv.cargo_description),' ') LIKE ?9 "
//				+ " AND NVL(UPPER(sv.quantity),' ') LIKE ?10 "
//				+ " AND NVL(UPPER(sv.uom),' ') LIKE ?11 "
//				+ " AND NVL(TO_CHAR(sv.reconcile_date,'DD-MM-YYYY'),' ') LIKE ?12 "
//				+ " AND NVL(TO_CHAR(sv.igm_date,'DD-MM-YYYY'),' ') LIKE ?13 "
//				+ " AND NVL(TO_CHAR(sv.logsheet_date,'DD-MM-YYYY'),' ') LIKE ?14 ";
//		
//		Query query = em
//				.createQuery(queryStr);
//		query.setParameter(1, reconcileNo);
//		query.setParameter(2, igmNo);
//		query.setParameter(3, lineNo);		
//		query.setParameter(4, subLineNo);
//		query.setParameter(5, cargoDesc);
//		query.setParameter(6, tonnage);
//		query.setParameter(7, logSheetNo);		
//		query.setParameter(8, cargoSrlNo);
//		query.setParameter(9, cargoDescription);
//		query.setParameter(10, qty);
//		query.setParameter(11, uom);
//		query.setParameter(12, reconcileDt_s);
//		query.setParameter(13, igmDt_s);
//		query.setParameter(14, logSheetDt_s);
		
				
		String queryStr = this.getQuery("24", "EQL");
					
		queryStr += " WHERE NVL(UPPER(sv.reconcile_number),' ') LIKE ?1 "
				+ " AND NVL(TO_CHAR(sv.reconcile_date,'DD-MM-YYYY'),' ') LIKE ?2 "
				+ " AND NVL(UPPER(sv.ia_ea_no),' ') LIKE ?3 "
				+ " AND NVL(TO_CHAR(sv.ia_ea_date,'DD-MM-YYYY'),' ') LIKE ?4 "				
				+ " AND NVL(UPPER(sv.item_no),' ') LIKE ?5 "				
				+ " AND NVL(UPPER(sv.iaea_cargo_cd_desc),' ') LIKE ?6 "				
				+ " AND NVL(UPPER(sv.iaea_quantity),' ') LIKE ?7 "
				+ " AND NVL(UPPER(sv.iaea_uom_desc),' ') LIKE ?8 "
				
				+ " AND NVL(UPPER(sv.log_sheet_no),' ') LIKE ?9 "
				+ " AND NVL(TO_CHAR(sv.logsheet_date,'DD-MM-YYYY'),' ') LIKE ?10 "				
				+ " AND NVL(UPPER(sv.cargo_srl_no),' ') LIKE ?11 "
				+ " AND NVL(UPPER(sv.cargo_description),' ') LIKE ?12 "
				+ " AND NVL(UPPER(sv.quantity),' ') LIKE ?13 "
				+ " AND NVL(UPPER(sv.uom_desc),' ') LIKE ?14 "
				;
		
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
		query.setParameter(14, ob[13]);
		
		/* Achintya End - 13-AUG-2012 */
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;			
	}
	
	/*********************************************************************
	*
	* Method Name:			populateIAEALookup
	* Date of Creation:		08-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIAEALookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("176", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;		
	}


}
