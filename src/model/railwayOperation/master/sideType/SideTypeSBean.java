package model.railwayOperation.master.sideType;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class SideTypeSBean
 */
@Stateless
public class SideTypeSBean implements SideTypeSBeanRemote, SideTypeSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public SideTypeSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		20-JUL-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		SideTypeEBean sideTypeEBean = (SideTypeEBean) obj;
   				
   		try {
   			String SideTypeCode = ModelUtil.getMaxValPK("RO_M_SIDE_TYPE","SIDE_TYPE_CD","SIDT/",6);
 			String sideCode = ModelUtil.getMaxValPK("RO_M_SIDE","SIDE_CD","SID/",5);
  			String sideIntCut =sideCode.substring(4);
  			sideTypeEBean.setSide_type_cd(SideTypeCode);
  			sideTypeEBean.setFlg_del("N");
   			
           @SuppressWarnings("rawtypes")
		   ArrayList SideList = (ArrayList)sideTypeEBean.getSideEBean();
			
			if(SideList != null){
				
				for(int i = 0;SideList != null && i < SideList.size();i++)
				{
					SideEBean sideEBean = (SideEBean)SideList.get(i);
					sideEBean.setSide_type_cd(sideTypeEBean.getSide_type_cd());
					int incr= Integer.parseInt(sideIntCut);
					incr =incr+i;
					String incr_tostring =Integer.toString(incr);
					String sidecd= "SID/"+incr_tostring;
					sideEBean.setSide_cd(sidecd);
					sideEBean.setFlg_del("Y");
					
				}
			
			}
   			
   			em.persist(sideTypeEBean);
   			em.flush();
   			return new String[] { "success",sideTypeEBean.getSide_type_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-JUL-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		SideTypeEBean sideTypeEBean = (SideTypeEBean) obj;
   		
   		try {
   			
   			String SideTypeCode  = sideTypeEBean.getSide_type_cd();
   			String sideCode = ModelUtil.getMaxValPK("RO_M_SIDE","SIDE_CD","SID/",5);
  			String sideIntCut =sideCode.substring(4);
	   		   @SuppressWarnings("rawtypes")
			   ArrayList SideList = (ArrayList)sideTypeEBean.getSideEBean();
   		   
			if(SideList != null)
			{
				int i=0;	
				for(int ctr = 0;SideList !=null && ctr < SideList.size();ctr++)
				{	
					
					
					SideEBean sideEBean = (SideEBean)SideList.get(ctr);
					if(sideTypeEBean.getFlg_del().equals("Y"))
					{
						sideEBean.setFlg_del("Y");
					}
					
					sideEBean.setSide_type_cd(SideTypeCode);
					
					if(sideEBean.getSide_cd() == null || sideEBean.getSide_cd().equals(""))
					{	
						int incr= Integer.parseInt(sideIntCut);
						incr =incr+i;
						String incr_tostring =Integer.toString(incr);
						String sidecd= "SID/"+incr_tostring;
						sideEBean.setSide_cd(sidecd);
						i=i+1;
					}
				}// end of for loop.
			}// end of if block.
			
   			em.merge(sideTypeEBean);
   			em.flush();
   			return new String[] { "success",sideTypeEBean.getSide_type_cd()};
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
   	* Date of Creation:		20-JUL-2012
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
   				.createQuery(" SELECT s FROM SideTypeEBean s "
   						+ " ORDER BY s.side_type_cd ");
   		
    		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		20-JUL-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   		
   		SideTypeEBean sideTypeEBean = new SideTypeEBean();
   		sideTypeEBean = em.find(SideTypeEBean.class,(String) obj);
   		ModelUtil.loadData(sideTypeEBean.getSideEBean());
   					
   		return sideTypeEBean;
   	}
   	

}
