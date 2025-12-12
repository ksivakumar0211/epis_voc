package model.portOperation.master.warehouseDetails;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.master.store.StoreHdrEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class WarehouseDetailsSBean
 */
@Stateless
public class WarehouseDetailsSBean implements WarehouseDetailsSBeanRemote, WarehouseDetailsSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public WarehouseDetailsSBean() {
        // TODO Auto-generated constructor stub
    }
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		10-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		
		StoreHdrEBean storeHdrEBean = (StoreHdrEBean) obj;
		
		try
		{			
					
			String wareHouseId = ModelUtil.getMaxValPK("PO_MH_STORE_POSITION_TR","WAREHOUSE_ID","W/",10);
			storeHdrEBean.setWarehouse_id(wareHouseId);
			
			storeHdrEBean.setWarehouse_closer("N");
			storeHdrEBean.setGround_category("WAREHOUSE");
//			if(storeHdrEBean.getNo_of_bay().isEmpty() == true || storeHdrEBean.getNo_of_bay().length() <= 0)
//			{
//				storeHdrEBean.setNo_of_bay(new Integer(1).toString());
//			}
//			if(storeHdrEBean.getNo_of_row().isEmpty() == true || storeHdrEBean.getNo_of_row().length() <= 0)
//			{
//				storeHdrEBean.setNo_of_row(new Integer(1).toString());
//			}
			
			em.persist(storeHdrEBean);
			em.flush();
			return new String[] { "success",storeHdrEBean.getWarehouse_id()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		10-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		StoreHdrEBean storeHdrEBean = (StoreHdrEBean) obj;
		
		try {
			storeHdrEBean.setWarehouse_closer("N");
			storeHdrEBean.setGround_category("WAREHOUSE");
			em.merge(storeHdrEBean);
			em.flush();
			return new String[] { "success",storeHdrEBean.getWarehouse_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	} 
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		10-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) 
	{				
		StoreHdrEBean storeHdrEBean = new StoreHdrEBean();
		storeHdrEBean = em.find(StoreHdrEBean.class,(String) obj);
					
		return storeHdrEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		10-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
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
	* Date of Creation:		10-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj)
	{

		Query query = em.createQuery("SELECT s FROM StoreHdrEBean s "
				+"WHERE  s.ground_category =?1 "
				+"order by s.created_on desc ");
		
//		Query query = em.createQuery(s);
		query.setParameter(1, "WAREHOUSE");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	
   
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		10-JAN-2013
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
				.createQuery(" SELECT r " 
						+ " FROM StoreHdrEBean r "
						+ " WHERE r.created_by=?1 " 
						+ " AND r.created_on >=?2 "
						+ " AND  r.ground_category =?3 "
						+ " ORDER BY r.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		query.setParameter(3, "WAREHOUSE");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupGroundType
	* Date of Creation:		09-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupGroundType(Object obj) {
		Query query = em.createQuery("SELECT s FROM GroundTypeViewEBean s "
									+"WHERE  s.remarks =?1 ");
		query.setParameter(1, "PLOT");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
		}
}
