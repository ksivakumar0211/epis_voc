package model.vessel.master.service;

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
public class ServiceSBean implements ServiceSBeanRemote, ServiceSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public ServiceSBean() {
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
   		
   		ServiceEBean serviceEBean = (ServiceEBean) obj;
   				
   		try {
   			String serviceCode = ModelUtil.getMaxValPK("VS_M_SERVICES","SERVICE_CD","",4);
   			
   			serviceEBean.setService_cd(serviceCode);
   			serviceEBean.setDel_flag("N");
   			
   			em.persist(serviceEBean);
   			em.flush();
   			return new String[] { "success",serviceEBean.getService_cd()};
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
   		ServiceEBean serviceEBean = (ServiceEBean) obj;
   		
   		try {
   			em.merge(serviceEBean);
   			em.flush();
   			return new String[] { "success",serviceEBean.getService_cd()};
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
   				.createQuery(" SELECT s FROM ServiceEBean s "
   //						+ " WHERE s.del_flag =?1 " 
//   						+ " c.created_by=?2 "
   						+ " ORDER BY s.service_cd");
   		
 //  		query.setParameter(1, "N");
//   		query.setParameter(2, obj);
   		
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
   		
   		ServiceEBean serviceEBean = new ServiceEBean();
   		serviceEBean = em.find(ServiceEBean.class,(String) obj);
   					
   		return serviceEBean;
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
   				.createQuery("SELECT s FROM ServiceEBean s "
   						+ " WHERE s.created_by=?1 and s.created_on >=?2 "
   						+ " ORDER BY s.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			populateServiceTypeLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateServiceTypeLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT s.service_type_desc,s.service_type_cd FROM ServiceTypeEBean s where s.del_flag='N'");
		//query.setParameter(1, "POR/1");		
			
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		
		ArrayList<ServiceEBean> list = new ArrayList<ServiceEBean>();
		
		
		for(int i=0;i<resultList.size();i++){	
			//Object[] obj1 =(Object[]) resultList.get(i);
	    	ServiceEBean serviceEBean = new ServiceEBean();
			serviceEBean=(ServiceEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"service_type_desc","service_type_cd"},ServiceEBean.class.getName());
		
		 list.add(serviceEBean);
		}
		
		
		return list;
	}

}
