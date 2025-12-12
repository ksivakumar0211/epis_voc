/*********************************************************************
*
* File Name:				PageSBean.java
* Date of Creation:		    17-MAY-2012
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

package model.systemAdministration.master.page;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.NotSupportedException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.systemAdministration.master.accessKey.AccessKeyEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PageSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class PageSBean implements PageSBeanRemote, PageSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
    /**
     * Default constructor. 
     */
    public PageSBean() {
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
   		
   		PageEBean pageEBean = (PageEBean) obj;
   		
   		try {
			userTransaction.begin();
			try {			
				
				String pageID = this.generatePageID(); 
				
				pageEBean.setPageid(pageID);
				
				em.persist(pageEBean);
				em.flush();
				
				AccessKeyEBean accessKeyEBean = (AccessKeyEBean)this.getAccessKeyEBean(pageEBean.getAccess_key());
				accessKeyEBean.setPageid(pageID);
				em.merge(accessKeyEBean);
				em.flush();
				
				userTransaction.commit();
				return new String[] { "success",pageEBean.getPageid()};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.	
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
   		
   	}

   	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		PageEBean pageEBean = (PageEBean) obj;
   		
   		try {
			userTransaction.begin();
			try {											
				em.merge(pageEBean);
				em.flush();
				
				userTransaction.commit();
				return new String[] { "success",pageEBean.getPageid()};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.	
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		17-MAY-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase. (Not In Use)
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
				.createQuery(" SELECT m " 
						+ " FROM ModuleEBean m " 
						+ " WHERE m.module_id IN (SELECT p.module_id FROM PageEBean p GROUP BY p.module_id) "						
						+ " ORDER BY m.english ");
		
		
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
		
		PageEBean pageEBean = em.find(PageEBean.class, obj);

		/* The following code block fetches the Parent Page Name wherever Parent Page Exists - Start */
		if(pageEBean.getParentpageid() != null)
		{
			PageEBean pageEBeanForParentPage = em.find(PageEBean.class, pageEBean.getParentpageid());
			
			if(pageEBeanForParentPage != null)
			{
				pageEBean.setParentPageDesc(pageEBeanForParentPage.getEnglish());
			}
		}// End of Outer If-Else Block.
		/* Parent Page Name - Fetch - Code Block - End*/
		
		return pageEBean;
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
	* Method Name:			populateParentPageLookup
	* Date of Creation:		15-MAY-2012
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
					+ " FROM PageEBean p LEFT JOIN p.pageEBean "
					+ " WHERE p.module_id = ?1"				
					+ " AND p.pageurl IS NULL " 
					/* Commented the following code & re-write it by AKD. */
//					+ " ORDER BY p.english "
					+ " ORDER BY p.pageEBean.english, p.english "
					);
		
		query.setParameter(1, obj);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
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
	public Object populateAccessKeyLookup(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createQuery(" SELECT a "
					+ " FROM AccessKeyEBean a "
					+ " WHERE a.module_id = ?1 "
					+ " AND a.pageid = NULL "
					+ " ORDER BY a.access_key_desc ");
		query.setParameter(1, obj);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			generatePageID
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate unique Page ID
	*
	********************************************************************/
	
	private String generatePageID()
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String pk = null;
		try {
			cs = conn.prepareCall("{? = call SA_PRIMARY_KEY_GEN_FN(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, "TC_SA_MH_PAGES");
			cs.setString(3, "P");		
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
	* Method Name:			showPages
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/		
	@Override
	public Object showPages(Object obj) {
		// TODO Auto-generated method stub
		
//		Query query = em
//		.createQuery(" SELECT p " 
//				+ " FROM PageEBean p "		
//				+ " WHERE p.pageurl IS NULL "
//				+ " AND p.module_id = ?1 "
//				+ " ORDER BY p.english");
//		
//		query.setParameter(1, obj);
//
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		Connection conn = ModelUtil.getDSConnection();

		PreparedStatement pstmt = null;
		
		String sql = " SELECT SUBSTR(SYS_CONNECT_BY_PATH(p.ENGLISH, '>'),2) pageName, p.PAGEID,p.PARENTPAGEID, " 
				+ " p.MODULE_ID,m.ENGLISH moduleDesc "
				+ " FROM TC_SA_MH_PAGES p,TC_SA_MH_MODULES m "
				+ " WHERE p.MODULE_ID = ? " 
				+ " AND m.MODULE_ID = p.MODULE_ID "
				+ " START WITH p.PARENTPAGEID IS NULL "
				+ " CONNECT BY PRIOR p.PAGEID = p.PARENTPAGEID ";
		
		try {
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, (String)obj); // Set Module ID.			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		ArrayList<Object> resultList = new ArrayList<Object>(); 
		
		try {
			PageEBean pageEBean;
			ResultSet rs = null;
			boolean r = pstmt.execute();
			if(r){ // that is if(r==true)
				rs = pstmt.getResultSet();
				while(rs != null && rs.next())
				{
					pageEBean = new PageEBean();
					
					String english = rs.getString(1);
					String pageId = rs.getString(2);
					String parentPageId = rs.getString(3);
					String moduleId = rs.getString(4);
					String moduleDesc = rs.getString(5);
					
					pageEBean.setEnglish(english);
					pageEBean.setPageid(pageId);
					pageEBean.setParentpageid(parentPageId);
					pageEBean.setModule_id(moduleId);
					pageEBean.setModuleDesc(moduleDesc);
					
					resultList.add(pageEBean);
				}// End Of While Loop.
			}// End of If-Block.
			if(rs != null)
				rs.close();
			pstmt.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}// End Of Try-Catch Block.
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}// End Of Try-Catch Block.
		
		return resultList;	
	}
	
	/*********************************************************************
	*
	* Method Name:			getAccessKeyEBean
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by its primary key
	*
	********************************************************************/	
	
	private Object getAccessKeyEBean(Object obj) {
		
		AccessKeyEBean accessKeyEBean = em.find(AccessKeyEBean.class, obj);
		
		return accessKeyEBean;
	}
}
