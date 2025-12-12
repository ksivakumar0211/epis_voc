/*********************************************************************
*
* File Name:				LoadListGenerationSBean.java
* Date of Creation:		    20-JUL-2012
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

package model.portOperation.transaction.loadListGeneration;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class LoadListGenerationSBean
 */
@Stateless
public class LoadListGenerationSBean implements LoadListGenerationSBeanRemote, LoadListGenerationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public LoadListGenerationSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		LoadListGenerationEBean loadListGenerationEBean = (LoadListGenerationEBean) obj;
		
		try {
			String loadListID = ModelUtil.getMaxValPK("PO_T_LOAD_LIST","LOAD_LIST_ID","LD/",10);
			
			loadListGenerationEBean.setLoad_list_id(loadListID); // Set PK.
			
			loadListGenerationEBean.setActivity_flag("N");
			loadListGenerationEBean.setClosure_flag("N");
			
			em.persist(loadListGenerationEBean);
			em.flush();
			return new String[] { "success",loadListGenerationEBean.getLoad_list_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			/* Added by Soumita for Error handling */
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			/* Adding Ends : Soumita */
			return new String[] { "err", eMsg };
		}//end of try-catch block.
	}


	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		LoadListGenerationEBean loadListGenerationEBean = (LoadListGenerationEBean) obj;
		
		try {
			em.merge(loadListGenerationEBean);
			em.flush();
			return new String[] { "success",loadListGenerationEBean.getLoad_list_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			/* Added by Soumita for Error handling */
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			/* Adding Ends : Soumita */
			return new String[] { "err", eMsg };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		LoadListGenerationEBean loadListGenerationEBean = em.find(LoadListGenerationEBean.class, (String)obj);
		
		try {
			if(loadListGenerationEBean != null)
			{
				em.remove(loadListGenerationEBean);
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
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("149", "EQL");
		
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
	* Date of Creation:		20-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		LoadListGenerationEBean loadListGenerationEBean = em.find(LoadListGenerationEBean.class, obj);

		return loadListGenerationEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		20-JUL-2012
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
	* Method Name:			populateIAEALookup
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIAEALookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("147", "EQL");
		
		queryStr += " WHERE l.application_type = ?1 ";
		
		String cargoSourceFlag = (String)obj;
		
		String appType = "";
		
		if(cargoSourceFlag.equals("L"))
		{
			appType = "T";
		}
		else if(cargoSourceFlag.equals("D") || cargoSourceFlag.equals("E"))
		{
			appType = "E";
		}
		else if(cargoSourceFlag.equals("I"))
		{
			appType = "I";
		}
		
		
		
		Query query = em
				.createQuery(queryStr);			
		query.setParameter(1, appType);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}
		
	/*********************************************************************
	*
	* Method Name:			populateLogSheetLookup
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLogSheetLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("16", "EQL");
		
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
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVCNLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("121", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			populateSBLookup
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateSBLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("148", "EQL");
		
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
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCargoLookup(Object obj) {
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
	* Method Name:			populateUOMLookup
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMLookup(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("130", "EQL");
		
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
						
		String queryStr = this.getQuery("149", "EQL");
					
		queryStr += " WHERE NVL(UPPER(lv.load_list_id),' ') LIKE ?1 "
				+ " AND NVL(UPPER(lv.vcn),' ') LIKE ?2 "
				+ " AND NVL(UPPER(lv.cargo_source),' ') LIKE ?3 "				
				+ " AND NVL(UPPER(lv.ia_ea_no),' ') LIKE ?4 "		
				+ " AND NVL(UPPER(lv.item_no),' ') LIKE ?5 "		
				+ " AND NVL(UPPER(lv.store_order_id),' ') LIKE ?6 "				
				+ " AND NVL(UPPER(lv.loc_name),' ') LIKE ?7 "		
				+ " AND NVL(UPPER(lv.sb_no),' ') LIKE ?8 "										
				+ " AND NVL(TO_CHAR(lv.sb_dt,'DD-MM-YYYY'),' ') LIKE ?9 "		
				+ " AND NVL(UPPER(lv.cargo_desc),' ') LIKE ?10 "				
				+ " AND NVL(UPPER(lv.qty),' ') LIKE ?11 "
				+ " AND NVL(UPPER(lv.uom),' ') LIKE ?12 "
				+ " AND NVL(UPPER(lv.status),' ') LIKE ?13 ";
		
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
	
}// End of SBean Class.
