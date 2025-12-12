package model.vessel.master.serviceType;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.master.service.ServiceEBean;

/**
 * Session Bean implementation class ServiceTypeSBean
 */
@Stateless
public class ServiceTypeSBean implements ServiceTypeSBeanRemote, ServiceTypeSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public ServiceTypeSBean() {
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
   		
   		ServiceTypeEBean serviceTypeEBean = (ServiceTypeEBean) obj;
   				
   		try {
   			String ServiceTypeCode = ModelUtil.getMaxValPK("VS_M_SERVICETYPE","SERVICE_TYPE_CD","ST/",4);
   			String serviceCode = ModelUtil.getMaxValPK("VS_M_SERVICES","SERVICE_CD","S/",3);
  			String servceIntCut =serviceCode.substring(2);
//   			System.out.println(servceIntCut);
   			serviceTypeEBean.setService_type_cd(ServiceTypeCode);
   			serviceTypeEBean.setDel_flag("N");
   			
           @SuppressWarnings("rawtypes")
		   ArrayList ServiceList = (ArrayList)serviceTypeEBean.getServiceEBean();
			
			if(ServiceList != null){
				
				for(int i = 0;ServiceList != null && i < ServiceList.size();i++)
				{
					ServiceEBean serviceEBean = (ServiceEBean)ServiceList.get(i);
					serviceEBean.setService_type_cd(serviceTypeEBean.getService_type_cd());
				//	int incr= Integer.parseInt(serviceCode);servceIntCut
					int incr= Integer.parseInt(servceIntCut);
					incr =incr+i;
					String incr_tostring =Integer.toString(incr);
					String servicecd= "S/"+incr_tostring;
					serviceEBean.setService_cd(servicecd);
					//serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
					//serviceEBean.setCreated_on(serviceTypeEBean.getCreated_on());
					serviceEBean.setDel_flag("N");
					//Priyanka Starts
					String manualServCd=serviceEBean.getMan_code();
					serviceEBean.setMan_code(manualServCd.toUpperCase());
					//Priyanka Ends
					
				}
			
			}
   			
   			em.persist(serviceTypeEBean);
   			em.flush();
   			return new String[] { "success",serviceTypeEBean.getService_type_cd()};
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
   		ServiceTypeEBean serviceTypeEBean = (ServiceTypeEBean) obj;
   		
   		try {
   			
   			String ServiceTypeCode  = serviceTypeEBean.getService_type_cd();
   			String serviceCode = ModelUtil.getMaxValPK("VS_M_SERVICES","SERVICE_CD","S/",3);
  			String servceIntCut =serviceCode.substring(2);
	   		   @SuppressWarnings("rawtypes")
			   ArrayList ServiceList = (ArrayList)serviceTypeEBean.getServiceEBean();
   		   
			if(ServiceList != null)
			{
				int i=0;	
				for(int ctr = 0;ServiceList !=null && ctr < ServiceList.size();ctr++)
				{	
					
					
					ServiceEBean serviceEBean = (ServiceEBean)ServiceList.get(ctr);
					if(serviceTypeEBean.getDel_flag().equals("Y"))
					{
						serviceEBean.setDel_flag("Y");
					}
					
					   serviceEBean.setService_type_cd(ServiceTypeCode);
					
					if(serviceEBean.getService_cd() == null || serviceEBean.getService_cd().equals(""))
					{	
						
						
						
						int incr= Integer.parseInt(servceIntCut);
						incr =incr+i;
						String incr_tostring =Integer.toString(incr);
						String servicecd= "S/"+incr_tostring;
						serviceEBean.setService_cd(servicecd);
						i=i+1;
					//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
					}
				}// end of for loop.
			}// end of if block.
			
   			em.merge(serviceTypeEBean);
   			em.flush();
   			return new String[] { "success",serviceTypeEBean.getService_type_cd()};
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
   				.createQuery(" SELECT s FROM ServiceTypeEBean s "
  // 						+ " WHERE s.del_flag =?1 " 
//   						+ " c.created_by=?2 "
   						+ " ORDER BY s.service_type_cd ");
   		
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
   		
   		ServiceTypeEBean serviceTypeEBean = new ServiceTypeEBean();
   		serviceTypeEBean = em.find(ServiceTypeEBean.class,(String) obj);
   		ModelUtil.loadData(serviceTypeEBean.getServiceEBean());
   					
   		return serviceTypeEBean;
   	}
   	
   

	
	

}
