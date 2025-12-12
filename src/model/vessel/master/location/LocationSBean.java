package model.vessel.master.location;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;
/**
 * Session Bean implementation class LocationSBean
 */
@Stateless
public class LocationSBean implements LocationSBeanRemote, LocationSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext 	
	EntityManager em;
	
    public LocationSBean() {
        // TODO Auto-generated constructor stub
    }
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		1-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) 
    {
    	LocationCategoryEBean locCatEBean = (LocationCategoryEBean) obj;
		
		try {
			String locCatCd = this.getMaxValofPK("VS_M_LOCATION_CATEGORY","LOC_CAT_CD","LCAT/",6);
			String locCd = this.getMaxValofPK("VS_MH_LOCMASTER","LOCATION_CD","LOC/",6);
			String posCd = this.getMaxValofPK("VS_MD_LOC_POSITION","POSITION_CD","POS/",5);
			
			String locIntCut =locCd.substring(4);
			String posPk =posCd.substring(4);
			int posIncr=Integer.parseInt(posPk);
			posIncr++;
			locCatEBean.setLoc_cat_cd(locCatCd);
			locCatEBean.setDel_flag("N");
			int count=0;
		// Detail : Location
			
       @SuppressWarnings("rawtypes")
	   ArrayList locList = (ArrayList)locCatEBean.getLocation();
		
		if(locList != null)
		{
			
			for(int i = 0;locList != null && i < locList.size();i++)
			{
				LocationEBean locEBean = (LocationEBean)locList.get(i);
				
				locEBean.setLoc_cat_cd(locCatCd);
				
				int incr= Integer.parseInt(locIntCut);
				incr =incr+i;
				String incr_tostring =Integer.toString(incr);
				String locationCd= "LOC/"+incr_tostring;
				locEBean.setLocation_cd(locationCd);
				locEBean.setLoc_cat_cd(locCatEBean.getLoc_cat_cd());
				locEBean.setDel_flag("N");
				locEBean.setModified_by(locCatEBean.getModified_by());
				locEBean.setModified_on(locCatEBean.getModified_on());
				
				// DOD : Location Position
				ArrayList locDtlList = (ArrayList)locCatEBean.getLocation().get(i).getLocDOD();
				if(locEBean.getLocDOD() != null)
				{
					for(int j = 0;locDtlList != null && j < locDtlList.size();j++)
					{
					LocationPositionEBean locPosEBean = (LocationPositionEBean)locDtlList.get(j);
					
					locPosEBean.setLoc_cat_cd(locCatCd);
					
					posIncr =posIncr+count;
					String incrDtl_tostring =Integer.toString(posIncr);
					String positionCd= "POS/"+incrDtl_tostring;
					locPosEBean.setPosition_cd(positionCd);
					locPosEBean.setLocation_cd(locEBean.getLocation_cd());
					locPosEBean.setDel_flag("N");
					locPosEBean.setModified_by(locEBean.getModified_by());
					locPosEBean.setModified_on(locEBean.getModified_on());
					count++;
					}
		
				}
			}	
		}
			
			em.persist(locCatEBean);
			em.flush();
			return new String[] { "success",locCatEBean.getLoc_cat_cd()};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
    
    /*****************************************************************************************
   	*
   	* Method Name:			getMaxLocationCd
   	* Date of Creation:		1-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		String
   	* Outputs:				String
   	* Purpose:				To generate Srl. No. as PK depending on Location Category Code.
   	*
   	*****************************************************************************************/	
   	
       private int getMaxLocationCd(String locCatCd)
       {
       	Query query = em.createQuery("SELECT max(loc.loc_cd)+1 FROM LocationEBean loc WHERE loc.loc_cat_cd=?1");
   		query.setParameter(1, locCatCd);
   		
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		
   		if(resultList.get(0) == null)
   		{
   			return (0);
   		}
   		else
   		{			
   			return Integer.parseInt(resultList.get(0).toString());
   		}
       }
       /*****************************************************************************************
      	*
      	* Method Name:			getMaxPositionCd
      	* Date of Creation:		1-JUNE-2012
      	* Author Name:			Data Core India Pvt. Ltd.
      	* Inputs Params:		String
      	* Outputs:				String
      	* Purpose:				To generate Srl. No. as PK depending on Location Category Code.
      	*
      	*****************************************************************************************/	
      	
          private int getMaxPositionCd(String locCd)
          {
          	Query query = em.createQuery("SELECT max(locPos.position_cd)+1 FROM LocationPositionEBean locPos WHERE locPos.loc_cd=?1");
      		query.setParameter(1, locCd);
      		
      		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
      		
      		if(resultList.get(0) == null)
      		{
      			return (0);
      		}
      		else
      		{			
      			return Integer.parseInt(resultList.get(0).toString());
      		}
          }
          
        /*********************************************************************
      	*
      	* Method Name:			edit
      	* Date of Creation:		26-JUL-2011
      	* Author Name:			Data Core India Pvt. Ltd.
      	* Inputs Params:		Object
      	* Outputs:				Object
      	* Purpose:				To edit a record in DataBase.
      	*
      	********************************************************************/	
      	
      	@Override
      	public Object edit(Object obj) 
      	{
      		// TODO Auto-generated method stub
      		LocationCategoryEBean locCatEBean = (LocationCategoryEBean) obj;
       		
       		try {
       			
       			String locCatCode  = locCatEBean.getLoc_cat_cd();
       			//String locCd = ModelUtil.getMaxValPK("VS_MH_LOCMASTER","LOCATION_CD","LOC/",6);
    			//String posCd = ModelUtil.getMaxValPK("VS_MD_LOC_POSITION","POSITION_CD","POS/",5);
       			
       			String locCd = this.getMaxValofPK("VS_MH_LOCMASTER","LOCATION_CD","LOC/",6);
    			String posCd = this.getMaxValofPK("VS_MD_LOC_POSITION","POSITION_CD","POS/",5);
    			
    			String locIntCut =locCd.substring(4);
    			String posPk =posCd.substring(4);
    			int incr= Integer.parseInt(locIntCut);
    			int posIncr=Integer.parseInt(posPk);
				posIncr++;
    			int count=0;
    	   		   @SuppressWarnings("rawtypes")
    			   ArrayList locList = (ArrayList)locCatEBean.getLocation();
       		   
    			if(locList != null)
    			{
    				
    				for(int ctr = 0;locList !=null && ctr < locList.size();ctr++)
    				{	
    					LocationEBean locEBean = (LocationEBean)locList.get(ctr);
    					
    					locEBean.setLoc_cat_cd(locCatCode);
    					
    					if(locCatEBean.getDel_flag().equalsIgnoreCase("Y"))
						{
							locEBean.setDel_flag("Y");
						}
    					
    					if(locEBean.getLocation_cd() == null || locEBean.getLocation_cd().equals(""))
    					{	
    						incr =incr+ctr;
    						String incr_tostring =Integer.toString(incr);
    						String locationCd= "LOC/"+incr_tostring;
    						locEBean.setLocation_cd(locationCd);
    						locEBean.setModified_by(locCatEBean.getModified_by());
    						locEBean.setModified_on(locCatEBean.getModified_on());
    					}
    					
    					// DOD : Location Position
    					ArrayList locDtlList = (ArrayList)locCatEBean.getLocation().get(ctr).getLocDOD();
    					if(locDtlList != null)
    					{
    						for(int j = 0;locDtlList != null && j < locDtlList.size();j++)
    						{
    							LocationPositionEBean locPosEBean = (LocationPositionEBean)locDtlList.get(j);
    							
    							locPosEBean.setLoc_cat_cd(locCatCode);
    							locPosEBean.setLocation_cd(locEBean.getLocation_cd());
    							
    							if(locEBean.getDel_flag().equalsIgnoreCase("Y"))
	    						{
	    							locPosEBean.setDel_flag("Y");
	    						}
    	    					
    	    					if(locPosEBean.getPosition_cd() == null || locPosEBean.getPosition_cd().equals(""))
    	    					{
    	    						posIncr =posIncr+count;
    	    						String incrincrDtl_tostring =Integer.toString(posIncr);
    	    						String possitionCd= "POS/"+incrincrDtl_tostring;
    	    						locPosEBean.setPosition_cd(possitionCd);
    	    						locPosEBean.setModified_by(locEBean.getModified_by());
    	    						locPosEBean.setModified_on(locEBean.getModified_on());
    	    						count++;
    	    					}
    						}
    					}
    				}// end of for loop.
    			}// end of if block.
    			
       			em.merge(locCatEBean);
       			em.flush();
       			return new String[] { "success",locCatEBean.getLoc_cat_cd()};
       		} catch (Exception e) {
    			e.printStackTrace();
    			String eMsg="";
    			if(e instanceof PersistenceException)
    			{
    				eMsg=getErrorOracle(e);
    			}
    			else{
    				eMsg=e.getMessage();
    			}
    			return new String[] { "err", eMsg };
    		}
    	}
      	
    	/*********************************************************************
    	*
    	* Method Name:			show
    	* Date of Creation:		26-JUL-2011
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To display records based on query
    	*
    	********************************************************************/	
      	
      	@Override
    	public Object show(Object obj) 
    	{
    		String s="SELECT loc FROM LocationCategoryEBean loc ORDER BY loc.created_on DESC";
    		Query query = em.createQuery(s);
    		@SuppressWarnings("unchecked")
    		ArrayList<Object> resultList = (ArrayList<Object>) query
    				.getResultList();

    		return resultList;
    	}
      	
      	/*********************************************************************
    	*
    	* Method Name:			getByPK
    	* Date of Creation:		26-JUL-2011
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To display records based on query
    	*
    	********************************************************************/	
      	
      	@Override
    	public Object getByPK(Object obj) 
    	{
    		String pk= obj.toString();
    		LocationCategoryEBean locCat=(LocationCategoryEBean) em.find(LocationCategoryEBean.class, obj.toString());
    		ModelUtil.loadData(locCat.getLocation());
    		
    		for(int pos = 0;locCat.getLocation() !=null && pos < locCat.getLocation().size();pos++)
    		{
    			ModelUtil.loadData(((LocationEBean)locCat.getLocation().get(pos)).getLocDOD());
    		}//End of For loop
    		
    		return locCat;
    	}
      	
  	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete records 
	*
	********************************************************************/	
  	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
		
		/*********************************************************************
		*
		* Method Name:			lookUpPort
		* Date of Creation:		25-APRIL-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup table
		*
		********************************************************************/	
		
		
		@Override
		public Object lookUpPort(Object obj) {
			
			Query query = em.createQuery("SELECT p FROM PortEBean p WHERE p.del_flag='N' ORDER BY p.port_nm ");
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			return holder;
		}
		
		/*********************************************************************
		*
		* Method Name:			lookUpDept
		* Date of Creation:		25-APRIL-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup table
		*
		********************************************************************/	
		
		@Override
		public Object lookUpDept(Object ob) {
			
			String q="SELECT dept FROM CHLPDepartmentEBean dept";
			Query qu=em.createQuery(q);
			ArrayList<Object> holder= (ArrayList<Object>) qu.getResultList();
			return holder;
		}
		
		/*********************************************************************
		*
		* Method Name:			getMaxValofPK
		* Date of Creation:		25-APRIL-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup table
		*
		********************************************************************/	
		
		private String getMaxValofPK(String tableName,String columnName,String prefixText,int lengthOfPK){
			String nextPK=null;
			
			String maxVal = null;
			int prfxLen=prefixText.length();
			int deff = lengthOfPK -prfxLen;
			
			//Connection conn = getDSConnection();
			Connection conn = ModelUtil.getDSConnection();
			PreparedStatement pstmt = null;

			String sql = "SELECT MAX(TO_NUMBER(SUBSTR("+columnName+","+(prfxLen+1)+")))+1 FROM "+tableName;
			
			try {
				pstmt = conn.prepareStatement(sql);
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			try {
				Statement stmt1 = conn.createStatement();

				ResultSet rs1 = pstmt.executeQuery(sql);
				while(rs1!=null && rs1.next()){
					maxVal = rs1.getString(1);
					
				}

				rs1.close();
				stmt1.close();


			} catch (SQLException e) {
				e.printStackTrace();
			}
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			if(maxVal != null)
				return prefixText+maxVal;
			else 
				return prefixText+"1";
			
		}
	
		/*********************************************************************
		*
		* Method Name:			getErrorOracle
		* Date of Creation:		28-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To get Actual oracle error msg
		*
		********************************************************************/	
		
		private String getErrorOracle(Throwable e){
	        final String ORACLE = "ORA";
	        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
	                return e.getCause().toString();
	        } else if(e.getCause() != null){
	                return getErrorOracle(e.getCause());
	        } else {
	                return null;
	        }
	    }

}
