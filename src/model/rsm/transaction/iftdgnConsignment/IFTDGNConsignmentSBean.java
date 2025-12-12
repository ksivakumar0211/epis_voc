package model.rsm.transaction.iftdgnConsignment;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.rsm.util.FilteredSql;
import model.rsm.util.JaxbUtil;

@Stateless
public class IFTDGNConsignmentSBean implements IFTDGNConsignmentSBeanLocal, IFTDGNConsignmentSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public IFTDGNConsignmentSBean() {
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
		
   		IFTDGNConsignmentEBean iftdgnConsignmentEBean = (IFTDGNConsignmentEBean) obj;
   		//iftdgnConsignmentEBean = (IFTDGNConsignmentEBean)IFTDGNBasicJaxb.xmlToObject(fileName, IFTDGNConsignmentEBean.class);
   				
   		try {
   			em.persist(iftdgnConsignmentEBean);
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
   		IFTDGNConsignmentEBean iftdgnConsignmentEBean = (IFTDGNConsignmentEBean) obj;
   		
   		try {
   			em.merge(iftdgnConsignmentEBean);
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
 			IFTDGNConsignmentEBean iftdgnConsignmentEBean = em.find(IFTDGNConsignmentEBean.class, pk);
			if(iftdgnConsignmentEBean != null)
			{
			    em.remove(iftdgnConsignmentEBean);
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
   				.createQuery(" SELECT p FROM IFTDGNConsignmentEBean p "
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
   		String[] arr = (String[]) obj;
   		
   		IFTDGNConsignmentEBean iftdgnConsignmentEBean = new IFTDGNConsignmentEBean();
   		iftdgnConsignmentEBean = em.find(IFTDGNConsignmentEBean.class, new IFTDGNConsignmentEBeanPK(arr[0], arr[1]));
   					
   		return iftdgnConsignmentEBean;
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
   		Query query = em
   				.createQuery("SELECT p FROM IFTDGNConsignmentEBean p");
   		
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
		IFTDGNConsignmentEBean bean = (IFTDGNConsignmentEBean)obj;
		IFTDGNConsignmentEBean iftdgnConsignmentEBean = em.find(IFTDGNConsignmentEBean.class, bean.getVcn());
		if(iftdgnConsignmentEBean != null){
			return true;
		}
		return false;
	}
	
	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		return FilteredSql.filteredShow(columnsName, columnsValue, "IFTDGNConsignmentEBean", em);
	}

}
