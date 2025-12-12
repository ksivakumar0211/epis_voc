/*********************************************************************
*
* File Name:				LevySBean.java
* Date of Creation:		    03-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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

package model.vessel.master.levy;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class LevySBean
 */
@Stateless
public class LevySBean implements LevySBeanRemote, LevySBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public LevySBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		LevyEBean levyEBean = (LevyEBean) obj;
				
		try {
			String lavyClassCode = ModelUtil.getMaxValPK("VS_M_LEVYCLASS","LEVY_CLASS_CD","LEVY/",10);
			levyEBean.setLevy_class_cd(lavyClassCode);
			//countryEBean.setCountry_cd(countryCode);
			levyEBean.setDel_flag("N");
			
			em.persist(levyEBean);
			em.flush();
			return new String[] { "success",levyEBean.getLevy_class_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		LevyEBean levyEBean = (LevyEBean) obj;
		
		try {
			em.merge(levyEBean);
			em.flush();
			return new String[] { "success",levyEBean.getLevy_class_cd()};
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
	* Date of Creation:		03-MAY-2012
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
				.createQuery(" SELECT le FROM LevyEBean le "
						+ " ORDER BY le.levy_class_cd ");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		LevyEBean levyEBean = new LevyEBean();
		levyEBean = em.find(LevyEBean.class,(String) obj);
					
		return levyEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		03-MAY-2012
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
				.createQuery(" SELECT le FROM LevyEBean le "
						+ " WHERE le.created_by=?1 and le.created_on >=?2 "
						+ " ORDER BY le.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getAllVesselServicess
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve  all active vessel service 
	*
	********************************************************************/
	@Override
	public Object getAllVesselServicess() {
		
		Query query = em
				.createQuery(" SELECT s FROM ServiceEBean s "
						+ " WHERE s.del_flag =?1 " 
						+ " ORDER BY s.service_desc asc ");
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
		return list;
	}
	
	/*********************************************************************
	*
	* Method Name:			getAllVesselTepe
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Outputs:				Object
	* Purpose:				To retrieve  all active vessel type 
	*
	********************************************************************/
	
	@Override
	public Object getAllVesselTepe() {
		
		Query query = em
				.createQuery(" SELECT v FROM VesselTypeEBean v "
						+ " WHERE v.del_flag =?1 " 
						+ " ORDER BY v.vsl_type_name asc ");
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
		return list;
	}

}
