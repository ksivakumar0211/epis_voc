/*********************************************************************
*
* File Name:				CHLPLeaveSBean.java
* Date of Creation:		    08-MAY-2012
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

package model.chlp.master.leave;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;


/**
 * Session Bean implementation class CHLPLeaveSBean
 */
@Stateless
public class CHLPLeaveSBean implements CHLPLeaveSBeanRemote, CHLPLeaveSBeanLocal {
	
	@PersistenceContext
	EntityManager em;	

    /**
     * Default constructor. 
     */
    public CHLPLeaveSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/            
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM CHLPLeaveEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;		
	}

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPLeaveEBean eBean = (CHLPLeaveEBean) obj;
		try {
			  String leaveId = ModelUtil.getMaxValPK("chlp_m_leave","leave_id","",1);
			  eBean.setLeave_id(leaveId);
			  eBean.setAct_deact_flag("N");
			  
			  em.persist(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getLeave_id()};
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPLeaveEBean eBean = (CHLPLeaveEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getLeave_id()}; 
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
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
				.createQuery(" SELECT c FROM CHLPLeaveEBean c "
					//	+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.leave_description ");
		
	//	query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/			
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPLeaveEBean eBean = new CHLPLeaveEBean();
		eBean = em.find(CHLPLeaveEBean.class, (String) obj);
		return eBean;
	}

    
}
