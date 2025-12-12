package model.rsm.master.dgDescription;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

@Stateless
public class DGDescriptionSBean implements DGDescriptionSBeanLocal, DGDescriptionSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public DGDescriptionSBean() {
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
		
   		DGDescriptionEBean dgDescriptionEBean = (DGDescriptionEBean) obj;
   				
   		try {
   			em.persist(dgDescriptionEBean);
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
   		DGDescriptionEBean dgDescriptionEBean = (DGDescriptionEBean) obj;
   		
   		try {
   			em.merge(dgDescriptionEBean);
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
   			String[] pks = (String[])obj;
   			if(pks.length == 2)
			{
				DGDescriptionEBean dgDescriptionEBean = em.find(DGDescriptionEBean.class, new DGDescriptionEBeanPK(pks[0], pks[1]));
				if(dgDescriptionEBean != null)
				{
				    em.remove(dgDescriptionEBean);
					return new String[] { "success"};
				}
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
   				.createQuery(" SELECT p FROM DGDescriptionEBean p "
   						//+ " WHERE p.modified_by = '" + (String)obj+ "'"
   						);
   		
     		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		String[] arr = (String[]) obj;
   		
   		DGDescriptionEBean dgDescriptionEBean = new DGDescriptionEBean();
   		dgDescriptionEBean = em.find(DGDescriptionEBean.class,(new DGDescriptionEBeanPK(arr[0], arr[1])));
   					
   		return dgDescriptionEBean;
   	}
   	
   	@Override
   	public Object getByUnNo(Object obj){
   		String unNo = (String)obj;
   		
   		Query query = em.createQuery(" SELECT c FROM DGDescriptionEBean c WHERE c.imdg_un_no=" + unNo);
   		DGDescriptionEBean dgDescriptionEBean = (DGDescriptionEBean)query.getResultList().get(0);
   		return dgDescriptionEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		20-APR-2012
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
				.createQuery(" SELECT c FROM DGDescriptionEBean c "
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
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Boolean
	* Purpose:				To check duplicate pk in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePK(Object obj){
		DGDescriptionEBean bean = (DGDescriptionEBean)obj;
		DGDescriptionEBean dgDescriptionEBean = em.find(DGDescriptionEBean.class, new DGDescriptionEBeanPK(bean.getImdg_code_or_page_no(), bean.getImdg_un_no()));
		if(dgDescriptionEBean != null){
			return true;
		}
		return false;
	}
	
	@Override
	public Object lookUpUnNo(){
//	   	Query query = em.createNamedQuery("DGDescriptionEBean.allLOV");
//   		@SuppressWarnings("unchecked")
//   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		
   		Query query = em.createQuery("SELECT p FROM DGDescriptionEBean p ");
   		@SuppressWarnings("unchecked")
   	   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		return resultList;
	}

}
