package model.portOperation.master.roomType;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class RoomTypeSBean
 */
@Stateless
public class RoomTypeSBean implements RoomTypeSBeanRemote, RoomTypeSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public RoomTypeSBean() {
        // TODO Auto-generated constructor stub
    }
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-JAN-2013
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
		
		RoomTypeEBean roomTypeEBean = (RoomTypeEBean) obj;
		
		try
		{			
					
			String roomIdCode = ModelUtil.getMaxValPK("PO_M_ROOM_TYPE","ROOM_ID_CODE","R/",10);
			roomTypeEBean.setRoom_id_code(roomIdCode);
					
			em.persist(roomTypeEBean);
			em.flush();
			return new String[] { "success",roomTypeEBean.getRoom_id_code()};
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
	* Date of Creation:		11-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		RoomTypeEBean roomTypeEBean = (RoomTypeEBean) obj;
		
		try {
			em.merge(roomTypeEBean);
			em.flush();
			return new String[] { "success",roomTypeEBean.getRoom_id_code()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	} 
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		11-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) 
	{				
		RoomTypeEBean roomTypeEBean = new RoomTypeEBean();
		roomTypeEBean = em.find(RoomTypeEBean.class,(String) obj);
					
		return roomTypeEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-JAN-2013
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
	* Date of Creation:		11-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj)
	{
		Query query = em.createQuery("SELECT s FROM RoomTypeEBean s "
				+"order by s.created_on desc ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		11-JAN-2013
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
						+ " FROM RoomTypeEBean r "
						+ " WHERE r.created_by=?1 " 
						+ " AND r.created_on >=?2 "
						+ " ORDER BY r.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateRateLookup
	* Date of Creation:		09-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object populateRateLookup(Object obj) {
		Query query = em.createQuery("SELECT s FROM RoomTypeViewEBean s ");
									
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
		}
	
}
