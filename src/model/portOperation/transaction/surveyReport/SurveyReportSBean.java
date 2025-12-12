/*********************************************************************
*
* File Name:				SurveyReportSBean.java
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

package model.portOperation.transaction.surveyReport;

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
 * Session Bean implementation class SurveyReportSBean
 */
@Stateless
public class SurveyReportSBean implements SurveyReportSBeanRemote, SurveyReportSBeanLocal {

	@PersistenceContext
	EntityManager em;

	/**
     * Default constructor. 
     */
    public SurveyReportSBean() {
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
		
		SurveyReportEBean surveyReportEBean = (SurveyReportEBean) obj;
		
		try {
			String surveyDocumentNo = ModelUtil.getMaxValPK("PO_T_SURVEY_REPORT_TR","SURVEY_DOCUMENT_NO","SUR/",10);
			
			surveyReportEBean.setSurvey_document_no(surveyDocumentNo);
			surveyReportEBean.setSurvey_amend_no("0");
			
			surveyReportEBean.setSurvey_closer("N");
			surveyReportEBean.setSurvey_activity("N");
			
			em.persist(surveyReportEBean);
			em.flush();
			return new String[] { "success",surveyReportEBean.getSurvey_document_no() + "," + surveyReportEBean.getSurvey_amend_no()};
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
		SurveyReportEBean surveyReportEBean = (SurveyReportEBean) obj;
		
		try {
			em.merge(surveyReportEBean);
			em.flush();
			return new String[] { "success",surveyReportEBean.getSurvey_document_no() + "," + surveyReportEBean.getSurvey_amend_no()};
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
		return null;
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
						+ " FROM SurveyReportEBean s "
						+ " WHERE s.created_by = ?1 "
						+ " AND s.zone_id = ?2 "
						+ " AND s.survey_closer = ?3 ");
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
		
		SurveyReportEBean surveyReportEBean = new SurveyReportEBean();
		surveyReportEBean = em.find(SurveyReportEBean.class,new SurveyReportPK(pkValArry[0],pkValArry[1]));

		return surveyReportEBean;
	}
	/*********************************************************************
	*
	* Method Name:			populateShiftLookup
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateShiftLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("18", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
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
	@Override
	public Object populateVCNLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("20", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
	/*********************************************************************
	*
	* Method Name:			populateLocationLookup
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLocationLookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("21", "EQL");
		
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
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("19", "EQL");
		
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
						+ " FROM SurveyReportEBean s "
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
		
		/* The following code block is commented by Achintya on 17-AUG-2012, as instructed by Subhabrata Da. */
		/*String vcnNo = (String)ob[0];
		String surveyDate_s = (String)ob[1];		
		Date surveyDate = ModelUtil.stringToDateYYYY(surveyDate_s);
		
		String surveyQty = (String)ob[2];
		String surveyUOMDesc = (String)ob[3];
		String iaEaFlagDesc = (String)ob[4];
		
		
		String userId = (String)ob[5];
		String zoneId = (String)ob[6];
		String shift = (String)ob[7];
		String locationDesc = (String)ob[8];
		
		String iaEaFlag = "";
		if(iaEaFlagDesc.equals("Import"))
		{
			iaEaFlag = "I";
		}
		else if(iaEaFlagDesc.equals("Export"))
		{
			iaEaFlag = "E";
		}
		else if(iaEaFlagDesc.equals("Transhipment"))
		{
			iaEaFlag = "T";
		}
		
		vcnNo += "%";			
		surveyQty += "%";
		surveyUOMDesc += "%";
		iaEaFlag += "%";
		shift += "%";
		locationDesc += "%";
		
		String queryStr = this.getQuery("17", "EQL");
		
		Query query = null;
		if(surveyDate != null)
		{
			queryStr += ", UOMEBean u "
					+ " WHERE s.vcn_no LIKE ?1 "
					+ " AND s.survey_date = ?2 "
					+ " AND s.quantity LIKE ?3 "
					+ " AND u.uom_desc LIKE ?4 "
					+ " AND s.ia_ea_flag LIKE ?5 "
					//+ " AND s.created_by = ?6 "
					//+ " AND s.zone_id = ?7 "						
					+ " AND s.uom = u.uom_cd";
			query = em
				.createQuery(queryStr);
		
			query.setParameter(1, vcnNo);
			query.setParameter(2, surveyDate);
			query.setParameter(3, surveyQty);
			query.setParameter(4, surveyUOMDesc);
			query.setParameter(5, iaEaFlag);
			
		//	query.setParameter(6, userId);
		//	query.setParameter(7, zoneId);			
		}
		else
		{
			queryStr += ", UOMEBean u "
					+ " WHERE s.vcn_no LIKE ?1 "
					+ " AND s.quantity LIKE ?3 "
					+ " AND u.uom_desc LIKE ?4 "
					+ " AND s.ia_ea_flag LIKE ?5 "
			//		+ " AND s.created_by = ?6 "
			//		+ " AND s.zone_id = ?7 "							
					+ " AND s.uom = u.uom_cd"
			;
			query = em
					.createQuery(queryStr);			
			
				query.setParameter(1, vcnNo);
				query.setParameter(3, surveyQty);
				query.setParameter(4, surveyUOMDesc);
				query.setParameter(5, iaEaFlag);
				
		//		query.setParameter(6, userId);
		//		query.setParameter(7, zoneId);
		}*/
		
		String queryStr = this.getQuery("17", "EQL");
		
		queryStr += ", UOMEBean u, CargoEBean c "
				+ " WHERE NVL(UPPER(s.vcn_no), ' ') LIKE ?1 "
				+ " AND NVL(UPPER(s.ia_ea_no), ' ') LIKE ?2 "
				+ " AND NVL(UPPER(s.item_no), ' ') LIKE ?3 "
				+ " AND NVL(UPPER(c.cargo_cd_desc), ' ') LIKE ?4 "
				+ " AND NVL(UPPER(s.quantity), ' ') LIKE ?5 "
				+ " AND NVL(UPPER(u.uom_desc), ' ') LIKE ?6 "			
				+ " AND s.uom = u.uom_cd "
				+ " AND s.cargo_code = c.cargo_cd ";
		
		Query query = em
			.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		
		/*Achintya End - 17-AUG-2012 */
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/* Achintya Start - 17-AUG-2012, as instructed by Subhabarata Da */
	
	/*********************************************************************
	*
	* Method Name:			populateIAEALookup
	* Date of Creation:		17-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIAEALookup(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("184", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
}// End of SBean Class
