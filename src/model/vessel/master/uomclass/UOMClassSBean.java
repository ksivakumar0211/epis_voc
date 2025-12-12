package model.vessel.master.uomclass;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;



import model.portOperation.master.partyFunctionCode.PartyFunctionCodeEBean;
import model.util.ModelUtil;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.uom.UOMEBean;
/**
 * Session Bean implementation class ServiceSBean
 */
@Stateless
public class UOMClassSBean implements UOMClassSBeanLocal, UOMClassSBeanRemote {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public UOMClassSBean() {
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
   		
   		UOMClassEBean uomClassEBean = (UOMClassEBean) obj;
   				
   		try {
   			
   			String uomClassCode = ModelUtil.getMaxValPK("VS_M_UOMCLASS","UOM_CLASS_CD","UT/",4);
   			String uomCode = ModelUtil.getMaxValPK("VS_M_UOM","UOM_CD","U/",3);
  			String uomIntCut =uomCode.substring(2);
   			
  			uomClassEBean.setUom_class_cd(uomClassCode);
   			uomClassEBean.setDel_flag("N");
   			
   			@SuppressWarnings("rawtypes")
 		    ArrayList UOMList = (ArrayList)uomClassEBean.getUomEBean1();
 			
 			if(UOMList != null){
 				
 				for(int i = 0;UOMList != null && i < UOMList.size();i++)
 				{
 					UOMEBean uomEBean = (UOMEBean)UOMList.get(i);
 					uomEBean.setUom_class_cd(uomClassEBean.getUom_class_cd());
 					
 					int incr= Integer.parseInt(uomIntCut);
					incr =incr+i;
					String incr_tostring =Integer.toString(incr);
					String uomcd= "U/"+incr_tostring;
					uomEBean.setUom_cd(uomcd);
 					uomEBean.setDel_flag("N");
 					
 				}
 			}	
   			
   			em.persist(uomClassEBean);
   			em.flush();
   			return new String[] { "success",uomClassEBean.getUom_class_cd()};
   			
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
   		UOMClassEBean uomClassEBean = (UOMClassEBean) obj;
   		
	 try {
		   			
		   			String UOMClassCode  = uomClassEBean.getUom_class_cd();
		   			
		   			String uomCode = ModelUtil.getMaxValPK("VS_M_UOM","UOM_CD","U/",3);
		  			String uomIntCut =uomCode.substring(2);
		   		  			
		   			
			   		   @SuppressWarnings("rawtypes")
					   ArrayList UOMList = (ArrayList)uomClassEBean.getUomEBean1();
		   		   
					if(UOMList != null)
					{
									
						for(int ctr = 0;UOMList !=null && ctr < UOMList.size();ctr++)
						{					
							UOMEBean uomEBean = (UOMEBean)UOMList.get(ctr);
							if(uomClassEBean.getDel_flag().equals("Y"))
							{
								uomEBean.setDel_flag("Y");
							}
							uomEBean.setUom_class_cd(UOMClassCode);
							if(uomEBean.getUom_cd() == null || uomEBean.getUom_cd().equals(""))
							{	
								int incr= Integer.parseInt(uomIntCut);
								incr =incr+ctr;
								String incr_tostring =Integer.toString(incr);
								String uomcd= "U/"+incr_tostring;
								uomEBean.setUom_cd(uomcd);
								ctr=ctr+1;
							//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
							}
						}// end of for loop.
					}// end of if block.
		   			em.merge(uomClassEBean);
		   			em.flush();
		   			return new String[] { "success",uomClassEBean.getUom_class_cd()};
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
   				.createQuery(" SELECT u FROM UOMClassEBean u "
    						+ " ORDER BY u.uom_class_cd");
   		
    		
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
   		
   		UOMClassEBean uomClassEBean = new UOMClassEBean();
   		uomClassEBean = em.find(UOMClassEBean.class,(String) obj);
   		ModelUtil.loadData(uomClassEBean.getUomEBean1());
   					
   		return uomClassEBean;
   	}
   	
	/*********************************************************************
   	*
   	* Method Name:			checkDuplicateUOMClassPK
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To check duplicate value of a particular record by 
   	*                       primary key
   	*
   	********************************************************************/	
   	
   	@SuppressWarnings("unchecked")
	public Boolean checkDuplicateUOMClassPK(Object obj,String pageName)
	{
		
   		String uomclass_cd = (String)obj;
   		ArrayList<Object> resultList= new ArrayList<Object>();
		if(pageName.equals("add"))
		{
			Query query = em
					.createQuery(" SELECT u FROM UOMClassEBean u "
							+ " WHERE u.uom_class_cd=?1 ");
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
   	
   	/*********************************************************************
   	*
   	* Method Name:			checkDuplicateUOMPK
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To check duplicate value of a particular record by 
   	*                       primary key
   	*
   	********************************************************************/	
   	
   	@SuppressWarnings("unchecked")
	public Boolean checkDuplicateUOMPK(Object obj,String pageName)
	{
		
   		String uom_cd = (String)obj;
   		ArrayList<Object> resultList= new ArrayList<Object>();
		if(pageName.equals("add"))
		{
			Query query = em
					.createQuery(" SELECT u FROM UOMEBean u "
							+ " WHERE u.uom_cd=?1 ");
			query.setParameter(1, uom_cd);
			
			 resultList = (ArrayList<Object>) query.getResultList();
			 if(resultList.size()==0)
					return false;
			
		}
		else if(pageName.equals("edit"))
		{
			Query query = em
					.createQuery(" SELECT u.uom_cd FROM UOMEBean u "
							+ " WHERE u.uom_cd=?1 ");
			query.setParameter(1, uom_cd);
			
			 resultList = (ArrayList<Object>) query.getResultList();
			 if(resultList.size()==0)
			   return false;
//			 else if(resultList.get(0)!= null)
//			      {
//			    	 String uomcd =resultList.get(0).toString();
//			    	  if(uomcd.equals(uom_cd))
//			    	  {
//			    		  return false;
//			    	  }
//			    	 
//			      }
		}
		return true;	
	}

}
