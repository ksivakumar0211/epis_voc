/*********************************************************************
*
* File Name:				CHLPShowcauseNPunishSBean.java
* Date of Creation:		    26-MAY-2012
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

package model.chlp.transaction.showcausenpunish;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.transaction.nextdaypriority.CHLPLongAbsentEBean;
import model.util.ModelUtil;


/**
 * Session Bean implementation class CHLPShowcauseNPunishSBean
 */
@Stateless
public class CHLPShowcauseNPunishSBean implements CHLPShowcauseNPunishSBeanRemote, CHLPShowcauseNPunishSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public CHLPShowcauseNPunishSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPShowcauseNPunishEBean eBean = (CHLPShowcauseNPunishEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getShowcause_id()};
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-MAY-2012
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
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records for Employee Long Leave details based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT c FROM CHLPLongAbsentEBean c "
						+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.created_on desc ");
		
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/			
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPShowcauseNPunishEBean eBean = new CHLPShowcauseNPunishEBean();
		eBean = em.find(CHLPShowcauseNPunishEBean.class, (String) obj);
		return eBean;
	}

	/*********************************************************************
	*
	* Method Name:			getShowCauseDetails
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records for Employee Show Cause details based on query
	*
	********************************************************************/	
	@Override
	public ArrayList<CHLPShowcauseNPunishEBean> getShowCauseDetails(String longAbsentId) {
		// TODO Auto-generated method stub
		ArrayList<CHLPShowcauseNPunishEBean> holder= null;
		try {
			Query query = em.createQuery("SELECT sc FROM CHLPShowcauseNPunishEBean sc WHERE sc.long_absent_id =?1 and sc.act_deact_flag=?2 ORDER BY sc.created_on DESC");			
			query.setParameter(1, longAbsentId);
			query.setParameter(2, "N");
			holder= (ArrayList<CHLPShowcauseNPunishEBean>) query.getResultList();

		  } catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();			
	    }
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			getLongAbsentDetails
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records for Employee Long Absent details based on query
	*
	********************************************************************/		
	@Override
	public ArrayList<CHLPLongAbsentEBean> getLongAbsentDetails(String longAbsentId) {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT c FROM CHLPLongAbsentEBean c "
						+ " WHERE c.long_absent_id =?1 and c.act_deact_flag=?2 " 
						+ " ORDER BY c.created_on desc ");
		
		query.setParameter(1, longAbsentId);
		query.setParameter(2, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<CHLPLongAbsentEBean> resultList = (ArrayList<CHLPLongAbsentEBean>) query.getResultList();
		
		return resultList;
	}	

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record for Long Absent Details by primary key
	*
	********************************************************************/				
	@Override
	public Object getByPKForLongAbsent(Object obj) {
		// TODO Auto-generated method stub
		CHLPLongAbsentEBean eBean = new CHLPLongAbsentEBean();
		eBean = em.find(CHLPLongAbsentEBean.class, (String) obj);
		return eBean;
	}

	/*********************************************************************
	*
	* Method Name:			updateActionTaken
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/			
	@Override
	public Object updateActionTaken(Object obj) {
		// TODO Auto-generated method stub
		CHLPLongAbsentEBean eBean = (CHLPLongAbsentEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getLong_absent_id()};
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		11-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records for Employee Long Leave details based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		String[] ob = (String[])obj;
		
		String empNumber = (String)ob[0];
		String absentFrom = (String)ob[1];
		Date absentFromDate = ModelUtil.stringToDateYYYY(absentFrom);
		String absentTo = (String)ob[2];
		Date absentToDate = ModelUtil.stringToDateYYYY(absentTo);
		String actionTakenDesc = (String)ob[3];
		

		empNumber += "%";
		actionTakenDesc += "%";
		Query query = null;
		if(absentFromDate != null && absentToDate != null){
		query = em
				.createQuery(" SELECT la " 
						+ " FROM CHLPLongAbsentEBean la "
						+ " WHERE la.employee_roll like ?1 "
						+ " AND la.absent_from_date = ?2 "
						+ " AND la.absent_to_date = ?3 "
						+ " AND la.is_action_taken like ?4  "
						+ " ORDER BY la.created_on desc ");
		query.setParameter(1, empNumber);
		query.setParameter(2, absentFromDate);
		query.setParameter(3, absentToDate);
		query.setParameter(4, actionTakenDesc);
		}else {
			query = em
					.createQuery(" SELECT la " 
							+ " FROM CHLPLongAbsentEBean la "
							+ " WHERE la.employee_roll like ?1 "
							+ " AND la.is_action_taken like ?2  "
							+ " ORDER BY la.created_on desc ");
			query.setParameter(1, empNumber);
			query.setParameter(2, actionTakenDesc);			
		}
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
}
