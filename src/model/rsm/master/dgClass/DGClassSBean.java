package model.rsm.master.dgClass;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

@Stateless
public class DGClassSBean implements DGClassSBeanLocal, DGClassSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public DGClassSBean() {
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
		
   		DGClassEBean dgClassEBean = (DGClassEBean) obj;
   				
   		try {
   			em.persist(dgClassEBean);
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
   		DGClassEBean dgClassEBean = (DGClassEBean) obj;
   		
   		try {
   			em.merge(dgClassEBean);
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
 			DGClassEBean dgClassEBean = em.find(DGClassEBean.class, pk);
			if(dgClassEBean != null)
			{
			    em.remove(dgClassEBean);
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
   				.createQuery(" SELECT p FROM DGClassEBean p "
   						//+ " WHERE p.modified_by = '" + (String)obj+ "'"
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
   		
   		DGClassEBean dgClassEBean = new DGClassEBean();
   		dgClassEBean = em.find(DGClassEBean.class, pk);
   					
   		return dgClassEBean;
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
				.createQuery(" SELECT c FROM DGClassEBean c "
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
		DGClassEBean bean = (DGClassEBean)obj;
		DGClassEBean dgClassEBean = em.find(DGClassEBean.class, bean.getClass_value());
		if(dgClassEBean != null){
			return true;
		}
		return false;
	}
	
	@Override
	public Object getAllClass(){
		//Query query = em.createQuery("SELECT p FROM DGClassEBean p order by p.class_value");
		//Query query = em.createNamedQuery("DGClassEBean.allLOV");
		//@SuppressWarnings("unchecked")
   		//ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		
   		Query query2 = em.createNamedQuery("DGClassEBean.allLOV");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList2 = (ArrayList<Object>) query2.getResultList();
  
   		return resultList2;
	}

}
