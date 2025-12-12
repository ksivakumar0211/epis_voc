package model.portOperation.transaction.unclaimedCargo;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import model.util.ModelUtil;

/**
 * Session Bean implementation class UnclaimedCargoSBean
 */
@Stateless
public class UnclaimedCargoSBean implements UnclaimedCargoSBeanRemote, UnclaimedCargoSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public UnclaimedCargoSBean() {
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
		
		UnclaimedCargoEBean unclaimedCargoEBean = (UnclaimedCargoEBean) obj;
				
		try {
			String unclaimedId = ModelUtil.getMaxValPK("PO_T_UNCLAIMED_CARGO","UNCLAIMED_ID","UC/",10);
			
			unclaimedCargoEBean.setUnclaimed_id(unclaimedId);
			unclaimedCargoEBean.setUnclaimed_upto(new Date());
			unclaimedCargoEBean.setUnclaimed_activity("N");
			unclaimedCargoEBean.setUnclaimed_closure("N");
			em.persist(unclaimedCargoEBean);
			em.flush();
			return new String[] { "success",unclaimedCargoEBean.getUnclaimed_id()};
		} catch (Exception e) {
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

		UnclaimedCargoEBean unclaimedCargoEBean = (UnclaimedCargoEBean) obj;
		unclaimedCargoEBean.setUnclaimed_activity("N");
		unclaimedCargoEBean.setUnclaimed_closure("N");
		try {
			em.merge(unclaimedCargoEBean);
			em.flush();
			return new String[] { "success",unclaimedCargoEBean.getUnclaimed_id()};
		} catch (Exception e) {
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
			UnclaimedCargoEBean unclaimedCargoEBean=(UnclaimedCargoEBean) em.find(UnclaimedCargoEBean.class, obj.toString());
			em.remove(unclaimedCargoEBean);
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
		
		UnclaimedCargoEBean unclaimedCargoEBean = em.find(UnclaimedCargoEBean.class, obj);

		return unclaimedCargoEBean;
	}

	
	/*********************************************************************
	*
	* Method Name:			lookupIaEaNo
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupIaEaNo(Object obj) {
		// TODO Auto-generated method stub
		
		//String queryStr = this.getQuery("164", "EQL");

		Object[] param=(Object[]) obj;
		
		Query query = em.createQuery(" SELECT i FROM UnclaimedIaEaVW164EBean i "+
				 " WHERE NVL(DECODE(SUBSTR(i.vcn,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " );
		
		query.setParameter(1, param[1].toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLogSheet
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupLogSheet(Object obj) {
		// TODO Auto-generated method stub
		
		//String queryStr = this.getQuery("165", "EQL");
		
		Object[] param=(Object[]) obj;
		
		Query query = em.createQuery(" select l from UnclaimedLogVW165EBean l "+
									 " WHERE NVL(DECODE(SUBSTR(l.vcn,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 ");
			
		query.setParameter(1, param[1].toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCargoAdmission
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupCargoAdmission(Object obj) {
		// TODO Auto-generated method stub
		
		//String queryStr = this.getQuery("166", "EQL");
		Object[] param=(Object[]) obj;
		
		String s = " SELECT d from UnclaimedDcVW166EBean d "+
				   " WHERE NVL(DECODE(SUBSTR(d.package_desc,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " ;
		
		Query query = em.createQuery(s);
		
		query.setParameter(1, param[1].toString());
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupAgent(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("168", "EQL");
		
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
				.createQuery(" SELECT u " 
						+ " FROM UnclaimedCargoEBean u "
						+ " WHERE u.created_by = ?1 " 
						+ " AND u.created_on >= ?2 "
						+ " ORDER BY u.created_on DESC ");
		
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
		
		String queryStr = this.getQuery("167", "EQL");
		
		queryStr += " WHERE NVL(UPPER(u.unclaimed_id),' ') LIKE ?1 "
				+ " AND NVL(UPPER(u.ia_ea_no),' ') LIKE ?2 "
				+ " AND NVL(UPPER(u.item_no),' ') LIKE ?3 "
				+ " AND NVL(UPPER(u.logsheet_id),' ') LIKE ?4 "
				+ " AND NVL(UPPER(u.cargo_log_srlno),' ') LIKE ?4 "
				+ " AND NVL(UPPER(u.cargo_admision_doc_no),' ') LIKE ?5 "
				+ " AND NVL(UPPER(u.dc_doc_number),' ') LIKE ?6 "
				+ " AND NVL(UPPER(u.unclaimed_from),' ') LIKE ?7 "
				+ " AND NVL(UPPER(u.unclaimed_upto),' ') LIKE ?8 "
				+ " AND NVL(UPPER(u.unclaimed_activity),' ') LIKE ?9 ";
	
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);
		query.setParameter(8, ob[7]);
		query.setParameter(9, ob[8]);
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;			
	}
	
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

}// End of SBean Class

