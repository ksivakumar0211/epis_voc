/*********************************************************************
*
* File Name:				SalvationReportSBean.java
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

package model.portOperation.transaction.salvationReport;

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
 * Session Bean implementation class SalvationReportSBean
 */
@Stateless
public class SalvationReportSBean implements SalvationReportSBeanRemote, SalvationReportSBeanLocal {

	@PersistenceContext
	EntityManager em;

	/**
     * Default constructor. 
     */
    public SalvationReportSBean() {
        // TODO Auto-generated constructor stub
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
		
		SalvationReportEBean salvationReportEBean = (SalvationReportEBean) obj;
		
		try {
			String salvationDocumentNo = ModelUtil.getMaxValPK("PO_T_SALVATION_REPORT_TR","SALVATION_DOCUMENT_NO","SAL/",10);
			
			salvationReportEBean.setSalvation_document_no(salvationDocumentNo);
			salvationReportEBean.setSalvation_amend_no("0");
			
			salvationReportEBean.setSalvation_closer("N");
			salvationReportEBean.setSalvation_activity("N");
			salvationReportEBean.setIa_ea_flag(salvationReportEBean.getAppType());
			
			em.persist(salvationReportEBean);
			em.flush();
			return new String[] { "success",salvationReportEBean.getSalvation_document_no() + "," + salvationReportEBean.getSalvation_amend_no()};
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
		SalvationReportEBean salvationReportEBean = (SalvationReportEBean) obj;
		
		try {
			salvationReportEBean.setIa_ea_flag(salvationReportEBean.getAppType());
			em.merge(salvationReportEBean);
			em.flush();
			return new String[] { "success",salvationReportEBean.getSalvation_document_no() + "," + salvationReportEBean.getSalvation_amend_no()};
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
	* Purpose:				To delete a record from DataBase. 
	*
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		SalvationReportEBean salvationReportEBean = (SalvationReportEBean)this.getByPK(obj);
		try {
			if(salvationReportEBean != null)
			{
				em.remove(salvationReportEBean);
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
		
		Query query = em
				.createQuery(" SELECT s " 
						+ " FROM SalvationReportEBean s "
						+ " WHERE s.created_by = ?1 "
						+ " AND s.zone_id = ?2 "
						+ " AND s.salvation_closer = ?3 ");
		query.setParameter(1, user);
		query.setParameter(2, zoneId);
		query.setParameter(3, "N");
		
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
		
		String strObj = (String)obj;
		String[] pkValArry = strObj.split(",");
		
		SalvationReportEBean salvationReportEBean = new SalvationReportEBean();
		salvationReportEBean = em.find(SalvationReportEBean.class,new SalvationReportPK(pkValArry[0],pkValArry[1]));

		return salvationReportEBean;
	}

	/*********************************************************************
	*
	* Method Name:			populateVCNLookup
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	/*@Override
	public Object populateVCNLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("13", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}*/
	
	/*  LOV METHOD HAS BEEN CHANGED DUE TO REWORK ON 21.08.2012. -PROSENJIT [As instructed by Shubhabrata da] */
	@Override
	public Object populateIaEaLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("185", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			populateSalvageUOMLookup
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateSalvageUOMLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("12", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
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
	* Method Name:			showForAdd
	* Date of Creation:		06-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records of this session based on query
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] obArry = (Object[]) obj;
		String user = (String) obArry[0];
		Date userLastLogindate = (Date) obArry[1];
		
		Query query = em
				.createQuery(" SELECT s " 
						+ " FROM SalvationReportEBean s "
						+ " WHERE s.created_by = ?1 " 
						+ " AND s.created_on >= ?2 "						
						+ " ORDER BY s.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}

	/*********************************************************************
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
		
		String vcnNo = "%" + (String)ob[0].toUpperCase() + "%";
		String iaEaNo = "%" + (String)ob[1].toUpperCase() + "%";
		String itemNo = "%" + (String)ob[2].toUpperCase() + "%";
		String salvationDate_s = "%" + (String)ob[3] + "%" ;		
		String salvageQty = "%" + (String)ob[4] + "%";
		String salvageUOMDesc = "%" + (String)ob[5].toUpperCase() + "%";
		String iaEaFlagDesc = "%" + (String)ob[6].toUpperCase() + "%";
		//String salvationActivityDesc = "%" + (String)ob[5].toUpperCase() + "%";

		String queryStr = this.getQuery("14", "EQL");

		queryStr += ", UOMEBean u "
				+ " WHERE UPPER(s.vcn_no) LIKE ?1 "
				+ " AND NVL(UPPER(s.ia_ea_no),' ') LIKE ?2 "
				+ " AND NVL(UPPER(s.item_no),' ') LIKE ?3 "
				+ " AND TO_CHAR(s.salvation_date, 'DD-MM-YYYY') LIKE ?4 "
				+ " AND UPPER(s.salvage_qty) LIKE ?5 "
				+ " AND UPPER(u.uom_desc) LIKE ?6 "
				+ " AND UPPER(DECODE(s.ia_ea_flag,'I','Import','E','Export','T','Transhipment')) LIKE ?7 "
//				+ " AND UPPER(DECODE(s.salvation_activity,'Y','Yes','N','No')) LIKE ?6 "
//				+ " AND s.created_by = ?7 "
//				+ " AND s.zone_id = ?8 "						
				+ " AND s.salvage_uom = u.uom_cd ";
		Query query = em
			.createQuery(queryStr);
	
		query.setParameter(1, vcnNo);
		query.setParameter(2, iaEaNo);
		query.setParameter(3, itemNo);
		query.setParameter(4, salvationDate_s);
		query.setParameter(5, salvageQty);
		query.setParameter(6, salvageUOMDesc);
		query.setParameter(7, iaEaFlagDesc);
//		query.setParameter(6, salvationActivityDesc);
		
//		query.setParameter(7, userId);
//		query.setParameter(8, zoneId);		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	
}// End of SBean Class
