package model.containerOperations.master.wharfageCharges;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

@Stateless
public class WharfageChargesSBean implements WharfageChargesSBeanLocal, WharfageChargesSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public WharfageChargesSBean() {
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
		
   		WharfageChargesEBean wharfageChargesEBean = (WharfageChargesEBean) obj;
   				
   		try {
   			em.persist(wharfageChargesEBean);
   			em.flush();
   			return new String[] { "success", "..."};
   		} catch (Exception e) {
    			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		WharfageChargesEBean wharfageChargesEBean = (WharfageChargesEBean) obj;
   		
   		try {
   			em.merge(wharfageChargesEBean);
   			em.flush();
   			return new String[] { "success", "?"};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		try {
   			String pk = (String)obj;
 			WharfageChargesEBean wharfageChargesEBean = em.find(WharfageChargesEBean.class, pk);
			if(wharfageChargesEBean != null)
			{
			    em.remove(wharfageChargesEBean);
				return new String[] { "success"};
			}
			return new String[] { "unsuccess"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;

   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
 
   		Query query = em
   				.createQuery(" SELECT p FROM WharfageChargesEBean p "
   						//+ " WHERE p.modified_by = '" + (String)obj+ "'"
   						+ "order by p.ct_length_in_foot"
   						);
   		
     		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		String pk = (String) obj;
   		
   		WharfageChargesEBean wharfageChargesEBean = new WharfageChargesEBean();
   		wharfageChargesEBean = em.find(WharfageChargesEBean.class, pk);
   					
   		return wharfageChargesEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		04-May-2012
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
				.createQuery(" SELECT c FROM WharfageChargesEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			duplicatePK
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Boolean
	* Purpose:				To check duplicate pk in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePK(Object obj){
		WharfageChargesEBean bean = (WharfageChargesEBean)obj;
		WharfageChargesEBean wharfageChargesEBean = em.find(WharfageChargesEBean.class, bean.getWharfage_id());
		if(wharfageChargesEBean != null){
			return true;
		}
		return false;
	}


}
