/*********************************************************************
*
* File Name:				AccessKeySBean.java
* Date of Creation:		    15-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.systemAdministration.master.accessKey;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.systemAdministration.master.page.PageEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class AccessKeySBean
 */
@Stateless
public class AccessKeySBean implements AccessKeySBeanRemote, AccessKeySBeanLocal {

	@PersistenceContext
	EntityManager em;

	/**
     * Default constructor. 
     */
    public AccessKeySBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		AccessKeyEBean accessKeyEBean = (AccessKeyEBean) obj;
		
		try {			
			String masterID = this.generateMasterID(); 
			
			accessKeyEBean.setMaster_id(masterID);
			
			em.persist(accessKeyEBean);
			em.flush();
			return new String[] { "success",accessKeyEBean.getAccess_key()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.	
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		AccessKeyEBean accessKeyEBean = (AccessKeyEBean) obj;
		
		try {
			em.merge(accessKeyEBean);
			em.flush();
			
			return new String[] { "success",accessKeyEBean.getAccess_key()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.	
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		16-MAY-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/		
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-MAY-2012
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
				.createQuery(" SELECT a " 
						+ " FROM AccessKeyEBean a "
						+ " ORDER BY a.master_id DESC ");
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;	
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		AccessKeyEBean accessKeyEBean = em.find(AccessKeyEBean.class, obj);
		
		/* The following Part Fetches the Page ID,Parent Page ID and Page Desc, Parent Page Desc. - Start */
		Query query = em
				.createQuery(" SELECT p "
						+ " FROM PageEBean p "
						+ " WHERE p.pageid = ?1"
						+ " AND p.module_id = ?2");
		
		query.setParameter(1, accessKeyEBean.getPageid());
		query.setParameter(2, accessKeyEBean.getModule_id());
		
		@SuppressWarnings("unchecked")
		ArrayList<PageEBean> resultList = (ArrayList<PageEBean>) query
		.getResultList();
		
		if(resultList.size() > 0)
		{
			String pageName = resultList.get(0).getEnglish();
			String parentPageID = resultList.get(0).getParentpageid();
						
			accessKeyEBean.setPageDesc(pageName);
			accessKeyEBean.setParentPageID(parentPageID);
			
			Query parentPageQery = em
					.createQuery(" SELECT p "
							+ " FROM PageEBean p "
							+ " WHERE p.pageid = ?1"
							+ " AND p.module_id = ?2");
			
			parentPageQery.setParameter(1, parentPageID);
			parentPageQery.setParameter(2, accessKeyEBean.getModule_id());
			
			@SuppressWarnings("unchecked")
			ArrayList<PageEBean> parentPageResultList = (ArrayList<PageEBean>) parentPageQery
			.getResultList();
			
			if(parentPageResultList.size() > 0)
			{
				String parentPageDesc = parentPageResultList.get(0).getEnglish();
				accessKeyEBean.setParentPageDesc(parentPageDesc);
			}
			
		}
		/* The following Part Fetches the Page ID,Parent Page ID and Page Desc, Parent Page Desc. - End */
		return accessKeyEBean;
	}

	/*********************************************************************
	*
	* Method Name:			populateModuleLookup
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateModuleLookup(Object obj) {
								
		Query query = em
		.createQuery(" SELECT m "
				+ " FROM ModuleEBean m "
				+ " WHERE m.visibility = ?1 "				
				+ " ORDER BY m.english ");
		query.setParameter(1, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			generateMasterID
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate unique Master ID
	*
	********************************************************************/
	
	private String generateMasterID()
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String pk = null;
		try {
			cs = conn.prepareCall("{? = call SA_PRIMARY_KEY_GEN_FN(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, "TC_M_ACCESS_KEY_MASTER");
			cs.setString(3, "ID");		
			cs.execute();
			pk = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return pk;
	}

	/*********************************************************************
	*
	* Method Name:			populateParentPageLookup
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateParentPageLookup(Object obj) {
								
		Query query = em
		.createQuery(" SELECT p "
				+ " FROM PageEBean p "
				+ " WHERE p.module_id = ?1"				
				+ " AND p.pageid IN (SELECT a.parentpageid FROM PageEBean a) "				
				+ " ORDER BY p.english ");
		query.setParameter(1, obj);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePageLookup
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePageLookup(Object obj) {
								
		String strObj = (String)obj;
		
		String param[] = strObj.split(",");
		
		Query query = em
		.createQuery(" SELECT p "
				+ " FROM PageEBean p "
				+ " WHERE p.parentpageid = ?1"
				+ " AND p.module_id = ?2"
				+ " ORDER BY p.english ");
		
		query.setParameter(1, param[0]);
		query.setParameter(2, param[1]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

}
