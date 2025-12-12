package model.vessel.master.tug;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.transaction.servicePlan.TugEBean;

/**
 * Session Bean implementation class TugSBean
 */
@Stateless
public class TugSBean implements TugSBeanRemote, TugSBeanLocal {

    /**
     * Default constructor. 
     */
    public TugSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @PersistenceContext
	EntityManager em;	

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		TugEBean tugEBean = (TugEBean) obj;
				
		try {
			String tug_code = ModelUtil.getMaxValPK("VS_M_TUG","TUG_CD","TUG/",7);
			
			tugEBean.setTug_cd(tug_code);
			tugEBean.setDel_flag("N");
			
			em.persist(tugEBean);
			em.flush();
			return new String[] { "success",tugEBean.getTug_cd()};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		TugEBean tugEBean = (TugEBean) obj;
		
		try {
			em.merge(tugEBean);
			em.flush();
			return new String[] { "success",tugEBean.getTug_cd()};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		//String[] arr = (String[]) obj;
		TugEBean tugEBean = new TugEBean();
		try {
			tugEBean = em.find(TugEBean.class, (String) obj);
			em.remove(tugEBean);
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
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		/*String[] ob = (String[])obj;
		//String ob = (String)obj;
		
		String user = (String)ob[0];
		
		Query query = em
				.createQuery(" SELECT t FROM TugEBean t "
						//+ " WHERE c.del_flag =?1 " 
						+ " WHERE c.created_by=?2 "
						+ " ORDER BY c.created_on DESC ");				

		
//		query.setParameter(1, "N");
		query.setParameter(2, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;*/
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		TugEBean tugEBean = new TugEBean();
		tugEBean = em.find(TugEBean.class,(String) obj);
					
		return tugEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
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
				.createQuery(" SELECT c FROM TugEBean c "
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
		
		String tugCode = (String)ob[0];
		String manCode = (String)ob[1];
		String tugType = (String)ob[2];
		String tugName = (String)ob[3];
		String remark = (String)ob[4];
		String delFlag = (String)ob[5];
		
		
		tugCode  = "%" + (String)ob[0].toUpperCase() + "%";
		manCode  = "%" + (String)ob[1].toUpperCase() + "%";
		tugType  = "%" + (String)ob[2].toUpperCase() + "%";
		tugName  = "%" + (String)ob[3] + "%";
		remark  = "%" + (String)ob[4] + "%";
		delFlag  = "%" + (String)ob[5].toUpperCase() + "%";
		
		
		Query query = null;
		
		query = em
				.createQuery(" SELECT t FROM TugEBean t "+
						//" WHERE c.created_by=?2 "+						
						" WHERE UPPER(NVL(t.tug_cd,' ')) LIKE ?1 "+
						" AND UPPER(NVL(t.man_code,' ')) LIKE ?2 "+
						//" AND UPPER(NVL(DECODE(t.tug_type,'MT','MT','MB','MB','ML','ML','FC','FC'),' ')) LIKE ?3 "+	
						" AND UPPER(NVL(t.tug_type,' ')) LIKE ?3 "+
						" AND UPPER(NVL(t.tug_nm,' ')) LIKE ?4 "+
						" AND NVL(t.tug_remarks,' ') LIKE ?5 "+	
						 " AND UPPER(NVL(DECODE(t.del_flag,'N','Yes','Y','No'),' ')) LIKE ?6 "+	
						 " ORDER BY t.created_on DESC ");
		
						
			query.setParameter(1, tugCode);
			query.setParameter(2, manCode);
			query.setParameter(3, tugType);
			query.setParameter(4, tugName);
			query.setParameter(5, remark);
			query.setParameter(6, delFlag);
			
									
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
   		}

}
