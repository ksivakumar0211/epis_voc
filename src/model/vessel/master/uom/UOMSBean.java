package model.vessel.master.uom;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;



import model.util.ModelUtil;
/**
 * Session Bean implementation class ServiceSBean
 */
@Stateless
public class UOMSBean implements UOMSBeanRemote, UOMSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public UOMSBean() {
        // TODO Auto-generated constructor stub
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
   		// TODO Auto-generated method stub
   		
   		UOMEBean uomEBean = (UOMEBean) obj;
   				
   		try {
   			
   			uomEBean.setDel_flag("N");
   			
   			em.persist(uomEBean);
   			em.flush();
   			return new String[] { "success",uomEBean.getUom_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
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
   		UOMEBean uomEBean = (UOMEBean) obj;
   		
   		try {
   			em.merge(uomEBean);
   			em.flush();
   			return new String[] { "success",uomEBean.getUom_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		// TODO Auto-generated method stub
   		return null;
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
   		// TODO Auto-generated method stub

   		Query query = em
   				.createQuery(" SELECT u FROM UOMEBean u "
    						+ " ORDER BY u.uom_cd");
  	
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
   		// TODO Auto-generated method stub
   		
   		UOMEBean uomEBean = new UOMEBean();
   		uomEBean = em.find(UOMEBean.class,(String) obj);
   					
   		return uomEBean;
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
   				.createQuery("SELECT u FROM UOMEBean u "
   						+ " WHERE u.created_by=?1 and u.created_on >=?2 "
   						+ " ORDER BY u.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			populateUOMClassLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMClassLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT u.uom_class_desc,u.uom_class_cd FROM UOMClassEBean u where u.del_flag='N'");
		//query.setParameter(1, "POR/1");		
			
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		
		ArrayList<UOMEBean> list = new ArrayList<UOMEBean>();
		
		
		for(int i=0;i<resultList.size();i++){	
			//Object[] obj1 =(Object[]) resultList.get(i);
	    	UOMEBean uomEBean = new UOMEBean();
	    	uomEBean=(UOMEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"uom_class_desc","uom_class_cd"},UOMEBean.class.getName());
		
		 list.add(uomEBean);
		}
		
		
		return list;
	}

 	public Boolean checkDuplicatePK(Object obj,String pageName)
	{
		
   		String uomclass_cd = (String)obj;
   		ArrayList<Object> resultList= new ArrayList<Object>();
		if(pageName.equals("add"))
		{
			Query query = em
					.createQuery(" SELECT u FROM UOMEBean u "
							+ " WHERE u.uom_cd=?1 ");
			query.setParameter(1, uomclass_cd);
			
			 resultList = (ArrayList<Object>) query.getResultList();
			 if(resultList.size()==0)
					return false;
			
		}
		else if(pageName.equals("edit"))
		{
			return false;
		}
		return true;	
	}
	
}
