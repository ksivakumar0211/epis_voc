package model.portOperation.transaction.storageOrder;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import model.util.ModelUtil;

/**
 * Session Bean implementation class StorageOrderSbean
 */
@Stateless
public class StorageOrderSBean implements StorageOrderSBeanRemote, StorageOrderSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public StorageOrderSBean() {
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
		
		StorageOrderEBean storageOrderEBean = (StorageOrderEBean) obj;
				
		try {
			String storeOrderId = ModelUtil.getMaxValPK("PO_T_STORE_ORDER","STORE_ORDER_ID","SO/",10);
			
			storageOrderEBean.setStore_order_id(storeOrderId);
			storageOrderEBean.setStore_order_closer("N");
			storageOrderEBean.setActive_flag("Y");
			em.persist(storageOrderEBean);
			em.flush();
			return new String[] { "success",storageOrderEBean.getStore_order_id()};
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

		StorageOrderEBean storageOrderEBean = (StorageOrderEBean) obj;
		storageOrderEBean.setStore_order_closer("N");
		storageOrderEBean.setActive_flag("Y");
		try {
			em.merge(storageOrderEBean);
			em.flush();
			return new String[] { "success",storageOrderEBean.getStore_order_id()};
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
			StorageOrderEBean storageOrderEBean=(StorageOrderEBean) em.find(StorageOrderEBean.class, obj.toString());
			em.remove(storageOrderEBean);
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
		
		StorageOrderEBean storageOrderEBean = em.find(StorageOrderEBean.class, obj);

		return storageOrderEBean;
	}

	/*********************************************************************
	*
	* Method Name:			lookupVCN
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupVCN(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("121", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupParty
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupParty(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("122", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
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
		
		String queryStr = this.getQuery("123", "EQL");
		if((obj.toString().equals("I")) || (obj.toString().equals("T")))
			{
				queryStr += " WHERE i.ia_ea_no LIKE '%I/%' ";		// query modified by Prosenjit on 27.09.12,instructed by Subhabrata da.
			}
		else if(obj.toString().equals("E"))
			{
				queryStr += " WHERE i.ia_ea_no LIKE '%E/%' ";		// query modified by Prosenjit on 27.09.12,instructed by Subhabrata da.
			}
		Query query = em.createQuery(queryStr);
			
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
		
		String queryStr = this.getQuery("124", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupGatePass
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupGatePass(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("125", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUom
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupUom(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("127", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}

	
	/*********************************************************************
	*
	* Method Name:			lookupDemurrageInvoiceReference
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupDemurrageInvoiceReference(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("129", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}

	/*********************************************************************
	*
	* Method Name:			lookupForUnclaimed
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupForUnclaimed(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("170", "EQL");
		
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
				.createQuery(" SELECT s " 
						+ " FROM StorageOrderEBean s "
						+ " WHERE s.created_by = ?1 " 
						+ " AND s.created_on >= ?2 "
						+ " ORDER BY s.created_on DESC ");
		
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
		
//		Query query = null;
//		
//		String 	q = (" SELECT s FROM StorageOrderEBean s,Party1Vw122EBean p "+
//					 " WHERE NVL(UPPER(s.vcn),' ') LIKE ?1 "+
//				  	 " AND NVL(TO_CHAR(s.store_order_date,'DD-MM-YYYY'),' ') LIKE ?2 "+
//				 	 " AND NVL(UPPER(p.agent_nm),' ') LIKE ?3 "+
//				 	 " AND NVL(TO_CHAR(s.order_type),' ') LIKE ?4 "+
//					 " AND NVL(TO_CHAR(s.cargo_desc),' ') LIKE ?5 " +
//					 " AND s.party_cd=p.party_cd ");
//		
//		query = em.createQuery(q);
		
		String vcn = "%" + (String)ob[0].toUpperCase() + "%";
		String storeOrderDt_s = "%" + (String)ob[1].toUpperCase() + "%";
		String agentNm = "%" + (String)ob[2].toUpperCase() + "%";
		String iaEaNo = "%" + (String)ob[3].toUpperCase() + "%";
		String itemNo = "%" + (String)ob[4].toUpperCase() + "%";
		String orderType = "%" + (String)ob[5].toUpperCase() + "%";
		String cargoDesc = "%" + (String)ob[6].toUpperCase() + "%";
		String quantity = "%" + (String)ob[7].toUpperCase() + "%";
		String uom = "%" + (String)ob[8].toUpperCase() + "%";
		
		String queryStr = this.getQuery("135", "EQL");
					
		queryStr += " WHERE NVL(UPPER(s.vcn),' ') LIKE ?1 "+
			  	" AND NVL(s.store_order_date,' ') LIKE ?2 "+
			 	" AND NVL(UPPER(s.party_cd),' ') LIKE ?3 "+
			 	" AND NVL(UPPER(s.ia_ea_no),' ') LIKE ?4 "+
			 	" AND NVL(UPPER(s.item_no),' ') LIKE ?5 "+
			 	" AND NVL(UPPER(s.order_type),' ') LIKE ?6 "+
				" AND NVL(UPPER(s.cargo_desc),' ') LIKE ?7 " +
				" AND NVL(UPPER(s.quantity),' ') LIKE ?8 " +
				" AND NVL(UPPER(s.uom),' ') LIKE ?9 " ;
		
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, vcn);
		query.setParameter(2, storeOrderDt_s );
		query.setParameter(3, agentNm);
		query.setParameter(4, iaEaNo);		
		query.setParameter(5, itemNo);		
		query.setParameter(6, orderType);
		query.setParameter(7, cargoDesc);
		query.setParameter(8, quantity);
		query.setParameter(9, uom);
		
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
	public Object lookupAllotmentOrder(Object obj) {
		
		Query query = em.createQuery("SELECT v FROM StoreOrderAllotmentVwEBean v");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
}// End of SBean Class
