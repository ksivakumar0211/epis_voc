package model.portOperation.master.packageCode;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeHdrEBean;
import model.portOperation.master.permitType.PermitTypeEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PackageCodeSBean
 */
@Stateless
public class PackageCodeSBean implements PackageCodeSBeanRemote, PackageCodeSBeanLocal {

    /**
     * Default constructor. 
     */
    public PackageCodeSBean() {
        // TODO Auto-generated constructor stub
    }
  
    	@PersistenceContext
    	EntityManager em;	
    	    	
        /*********************************************************************
    	*
    	* Method Name:			add
    	* Date of Creation:		02-MAY-2012
    	* Author Name:			Prosenjit Dutta
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To add a record in DataBase.
    	*
    	********************************************************************/
    	@Override
    	public Object add(Object obj) {
    		// TODO Auto-generated method stub
    		
    		PackageCodeEBean packageCodeEBean = (PackageCodeEBean) obj;
    				
    		try {
    			//String exemp_cd = ModelUtil.getMaxValPK("PO_M_PACKAGE_PCS","PACKAGE_CODE","PKG/",10);
    			
    			//packageCodeEBean.setExemption_code(exemp_cd);
    			packageCodeEBean.setDel_flag("Y");
    			
    			em.persist(packageCodeEBean);
    			em.flush();
    			return new String[] { "success",packageCodeEBean.getPackage_code()};
    		} catch (Exception e) {
    			// TODO Auto-generated catch block
    			e.printStackTrace();
    			return new String[] { "err", e.getMessage() };
    		}//end of try-catch block.
    	}
        
    	/*********************************************************************
    	*
    	* Method Name:			edit
    	* Date of Creation:		02-MAY-2012
    	* Author Name:			Prosenjit Dutta
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To update/edit a record in DataBase.
    	*
    	********************************************************************/
    	@Override
    	public Object edit(Object obj) {
    		// TODO Auto-generated method stub
    		
    		PackageCodeEBean packageCodeEBean = (PackageCodeEBean) obj;
    		
    		try {
    			em.merge(packageCodeEBean);
    			em.flush();
    			return new String[] { "success",packageCodeEBean.getPackage_code()};
    		} catch (Exception e) {
    			// TODO Auto-generated catch block
    			e.printStackTrace();
    			return new String[] { "err", e.getMessage() };
    		}//end of try-catch block.
    		
    	}

    	/*********************************************************************
    	*
    	* Method Name:			delete
    	* Date of Creation:		02-MAY-2012
    	* Author Name:			Prosenjit Dutta
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To update/edit a record in DataBase.
    	*
    	********************************************************************/
    	@Override
    	public Object delete(Object obj) {

    		//String[] arr = (String[]) obj;
    		PackageCodeEBean packageCodeEBean = new PackageCodeEBean();
    		try {
    			packageCodeEBean = em.find(PackageCodeEBean.class, (String) obj);
    			em.remove(packageCodeEBean);
    			em.flush();
    		} catch (Exception e) {
    			e.printStackTrace();
    			return new String[] { "ERR", e.getMessage() };
    		}
    		return null;

    	}
    	
    	
        /*********************************************************************
    	*
    	* Method Name:			show
    	* Date of Creation:		02-MAY-2012
    	* Author Name:			Prosenjit Dutta
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To display records based on query
    	*
    	********************************************************************/	
    	@Override
    	public Object show(Object obj) {
    		// TODO Auto-generated method stub

//    		Query query = em
//    				.createQuery(" SELECT c FROM PackageCodeEBean c "
//    						+ " ORDER BY c.created_on DESC ");
//    		
//    		@SuppressWarnings("unchecked")
//    		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

    		//return resultList;
    		return null;
    	}
    	
    	/*********************************************************************
    	*
    	* Method Name:			getByPK
    	* Date of Creation:		02-MAY-2012
    	* Author Name:			Prosenjit Dutta
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To retrieve a particular record by primary key for Edit
    	*
    	********************************************************************/	
    	
    	@Override
    	public Object getByPK(Object obj) {
    		// TODO Auto-generated method stub
    		
    		PackageCodeEBean packageCodeEBean = new PackageCodeEBean();
    		packageCodeEBean = em.find(PackageCodeEBean.class,(String) obj);
    					
    		return packageCodeEBean;
    	}
    	
    	/*********************************************************************
    	*
    	* Method Name:			showForAdd
    	* Date of Creation:		02-MAY-2012
    	* Author Name:			Prosenjit Dutta.
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To display records based on query for Add
    	*
    	********************************************************************/
    	@Override
    	public Object showForAdd(Object obj) {

    		Object[] ob1 = (Object[]) obj;
    		String user = (String) ob1[0];
    		Date userLastLogindate = (Date) ob1[1];

    		Query query = em
    				.createQuery(" SELECT c FROM PackageCodeEBean c "
    						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
    						+ " ORDER BY c.created_on DESC ");
    		
    		query.setParameter(1, user);
    		query.setParameter(2, userLastLogindate);

    		@SuppressWarnings("unchecked")
    		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

    		return resultList;
    	}    	    	
    	
    	/*********************************************************************
	   	*
	   	* Method Name:			filteredShow
	   	* Date of Creation:		21-MAY-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To display records based on query
	   	*
	   	********************************************************************/
	   	
	   	@Override
		public Object filteredShow(Object obj) {
			// TODO Auto-generated method stub
			
			String[] ob = (String[])obj;
			
			/*
			 * 
			String user = (String)str[0];
			String zone = (String)str[2];
			
			 */
			
			String packageCode = (String)ob[0];
			String packageDesc = (String)ob[1];	
			String manCd = (String)ob[2];
			String pcsPackageCode = (String)ob[3];
			String delFlag = (String)ob[4];
			
			
			packageCode  = "%" + (String)ob[0].toUpperCase() + "%";
			packageDesc  = "%" + (String)ob[1].toUpperCase() + "%";
			manCd  = "%" + (String)ob[2].toUpperCase() + "%";
			pcsPackageCode  = "%" + (String)ob[3].toUpperCase() + "%";
			delFlag  = "%" + (String)ob[4].toUpperCase() + "%";
			
			
			Query query = null;
			
			query = em
    				.createQuery(" SELECT c FROM PackageCodeEBean c "+    						
    						" WHERE UPPER(NVL(c.package_code,' ')) LIKE ?1 "+
    						" AND UPPER(NVL(c.package_desc,' ')) LIKE ?2 "+	
    						 " AND UPPER(NVL(c.man_code,' ')) LIKE ?3 "+	
    						 " AND UPPER(NVL(c.pcs_package_code,' ')) LIKE ?4 "+ 
    						 //" AND UPPER(c.del_flag) LIKE ?5 "+
    						 " AND UPPER(NVL(DECODE(c.del_flag,'N','Yes','Y','No'),' ')) LIKE ?5 "+	
    						 " ORDER BY c.created_on DESC ");
			
							
				query.setParameter(1, packageCode);
				query.setParameter(2, packageDesc);
				query.setParameter(3, manCd);
				query.setParameter(4, pcsPackageCode);
				query.setParameter(5, delFlag);
				
				
				//query.setParameter(7, delFlagDesc);
				
								
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			return resultList;
			
	   		}
	   	
	   	public Boolean duplicatePackageCode(Object ob){
			
	   		PackageCodeEBean obj = (PackageCodeEBean)ob;
			
			Query query = em
					.createQuery(" SELECT p FROM PackageCodeEBean p "
							+ " WHERE UPPER(p.package_code) = ?1 ");
			
			query.setParameter(1, obj.getPackage_code().toUpperCase());
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			if(resultList.size()>0){
				return true;
			}else return false;
			
		}

}