package model.portOperation.transaction.cargoRelease;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CargoReleaseSBean
 */
@Stateless
public class CargoReleaseSBean implements CargoReleaseSBeanRemote, CargoReleaseSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public CargoReleaseSBean() {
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
		
		CargoReleaseEBean cargoReleaseEBean = (CargoReleaseEBean) obj;
				
		try {
			String releaseNo = ModelUtil.getMaxValPK("PO_T_CARGO_RELEASE_TR","RELEASE_ID","CRI/",10);
			
			cargoReleaseEBean.setRelease_id(releaseNo);
			cargoReleaseEBean.setRelease_closer("N");
			cargoReleaseEBean.setRelease_activity("N");
			
			if(cargoReleaseEBean.getI_e_t_flag().equals("Import"))
				cargoReleaseEBean.setI_e_t_flag("I");
			if(cargoReleaseEBean.getI_e_t_flag().equals("Export"))
				cargoReleaseEBean.setI_e_t_flag("E");
			if(cargoReleaseEBean.getI_e_t_flag().equals("Transhipment"))
				cargoReleaseEBean.setI_e_t_flag("T");
			
			em.persist(cargoReleaseEBean);
			em.flush();
			return new String[] { "success",cargoReleaseEBean.getRelease_id()};
		} catch (Exception e) {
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

		CargoReleaseEBean cargoReleaseEBean = (CargoReleaseEBean) obj;
		cargoReleaseEBean.setRelease_closer("N");
		cargoReleaseEBean.setRelease_activity("N");
		
		if(cargoReleaseEBean.getI_e_t_flag().equals("Import"))
			cargoReleaseEBean.setI_e_t_flag("I");
		if(cargoReleaseEBean.getI_e_t_flag().equals("Export"))
			cargoReleaseEBean.setI_e_t_flag("E");
		if(cargoReleaseEBean.getI_e_t_flag().equals("Transhipment"))
			cargoReleaseEBean.setI_e_t_flag("T");
		
		try {
			em.merge(cargoReleaseEBean);
			em.flush();
			return new String[] { "success",cargoReleaseEBean.getRelease_id()};
		} catch (Exception e) {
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
			CargoReleaseEBean cargoReleaseEBean=(CargoReleaseEBean) em.find(CargoReleaseEBean.class, obj.toString());
			em.remove(cargoReleaseEBean);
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
		
		CargoReleaseEBean cargoReleaseEBean = em.find(CargoReleaseEBean.class, obj);

		return cargoReleaseEBean;
	}

	/*********************************************************************
	*
	* Method Name:			lookupEA
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupSb(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("153", "EQL");
		
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupStoreOrder
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupStoreOrder(Object obj) {
		// TODO Auto-generated method stub

		String queryStr = this.getQuery("154", "EQL");
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupIgm
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupIgm(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = this.getQuery("152", "EQL");
		
		if((obj.toString().equals("I")) || (obj.toString().equals("T")))
		{
			queryStr += " WHERE i.ia_ea_no LIKE 'IA/%' ";
		}
		else if(obj.toString().equals("E"))
		{
			queryStr += " WHERE i.ia_ea_no LIKE 'EA/%' ";
		}
	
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
		
		String queryStr = this.getQuery("130", "EQL");
		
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
				.createQuery(" SELECT c " 
						+ " FROM CargoReleaseEBean c "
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
		
		String queryStr = this.getQuery("155", "EQL");
		
		queryStr += " WHERE NVL(UPPER(c.release_id),' ') LIKE ?1 "
				+ " AND NVL(UPPER(c.release_date),' ') LIKE ?2 "
				+ " AND NVL(UPPER(c.store_order_id),' ') LIKE ?3 "
//				+ " AND NVL(UPPER(c.i_e_t_flag),' ') LIKE ?4 "
				+ " AND NVL(UPPER(c.ia_ea_no),' ') LIKE ?4 "
				+ " AND NVL(UPPER(c.ia_ea_date),' ') LIKE ?5 "
				+ " AND NVL(UPPER(c.item_no),' ') LIKE ?6 "
				+ " AND NVL(UPPER(c.cargo),' ') LIKE ?7 "
				+ " AND NVL(UPPER(c.quantity),' ') LIKE ?8 "
				+ " AND NVL(UPPER(c.uom_desc),' ') LIKE ?9 ";
//				+ " AND NVL(UPPER(c.shipment_release_flg),' ') LIKE ?10 ";
				
		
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
//		query.setParameter(10, ob[9]);
//		query.setParameter(11, ob[10]);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;			
	}
}// End of SBean Class
