/*********************************************************************
 *
 * File Name:				CHLPWeeklyOffSBean.java
 * Date of Creation:		15-MAY-2012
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

package model.chlp.master.weeklyoff;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.master.employee.CHLPEmployeeEBean;

/**
 * Session Bean implementation class CHLPWeeklyOffSBean
 */
@Stateless
public class CHLPWeeklyOffSBean implements CHLPWeeklyOffSBeanRemote, CHLPWeeklyOffSBeanLocal {

	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public CHLPWeeklyOffSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		15-MAY-2012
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

		Query query = em.createQuery(" SELECT c FROM CHLPWeeklyOffEBean c "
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
	* Method Name:			getEmployeeNumber
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/		
	@Override
	public Object getEmployeeNumber() {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT c FROM CHLPEmployeeEBean c "
						+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.employee_roll ");
		
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			getDesignationDetail
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/	
	@Override
	public Object getDesignationDetail() {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT c FROM CHLPDesignationEBean c "
						+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.designation_name ");
		
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPWeeklyOffEBean eBean = (CHLPWeeklyOffEBean) obj;
		Query query = null;
		try {
			query = em.createQuery(" SELECT c FROM CHLPWeeklyOffEBean c "
					+ " WHERE c.employee_roll=?1 and c.act_deact_flag =?2 ");
			query.setParameter(1, eBean.getEmployee_roll());
			query.setParameter(2, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", eBean.getEmployee_roll() };
			}
            
			eBean.setOff_batch_start_day(new Date());
			eBean.setAct_deact_flag("N");

			em.persist(eBean);
			em.flush();
			return new String[] { "success", eBean.getEmployee_roll() };

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/			
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
//		CHLPWeeklyOffEBean eBean = 	(CHLPWeeklyOffEBean) obj;
//		try {
//			  em.merge(eBean);
//			  em.flush();
//			  return new String[] { "success",eBean.getEmployee_roll()}; 
//			
//		} catch (Exception e) {
//			// TODO: handle exception
//			e.printStackTrace();
//			return new String[] { "err", e.getMessage() };
//		}	
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		15-MAY-2012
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
	* Date of Creation:		15-MAY-2012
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
				.createQuery(" SELECT c FROM CHLPWeeklyOffEBean c "
					//	+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.designation_id ");
		
		//query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/					
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPWeeklyOffEBean eBean = 	new CHLPWeeklyOffEBean();
		eBean = em.find(CHLPWeeklyOffEBean.class, (String) obj);
		return eBean;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object filteredShow(Object obj) {		
		// TODO Auto-generated method stub
		
		String ob[] = (String[])obj;
		
		Query query =  em.createNativeQuery(
		          " SELECT  emp.roll_no,emp.employee_name,desg.designation_name,wkoff.day_of_the_week,wkoff.act_deact_flag " 
		          + " FROM CHLP_M_YEARLY_WEEKLY_OFF_dtls wkoff, CHLP_M_EMPLOYEE emp, chlp_m_designation desg "
		          + " WHERE NVL(UPPER(emp.roll_no),' ') LIKE ?1 "
		          + " AND NVL(UPPER(emp.employee_name),' ') LIKE ?2  "
		          + " AND NVL(UPPER(desg.designation_name),' ') LIKE ?3  "
		          + " AND NVL(UPPER(wkoff.day_of_the_week),' ') LIKE ?4  "
                  + " AND NVL(UPPER(wkoff.act_deact_flag),' ') LIKE ?5 "
		          + " AND emp.employee_roll = wkoff.employee_roll "
		          + " AND wkoff.designation_id = desg.designation_id "
		          + " ORDER BY decode(desg.SHORT_DESG,'OBS',1,'TC',2,'MAI',3,'WM',4,'SM',5,'MAZ',6,7) ");
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
	
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			CHLPWeeklyOffEBean wkoff=new CHLPWeeklyOffEBean();
			wkoff.setRoll_no(result[0].toString());
			wkoff.setEmployee_name(result[1].toString());
			wkoff.setDesignation_name(result[2].toString());
			wkoff.setDay_of_the_week(result[3].toString());
			wkoff.setAct_deact_flag(result[4].toString());
			
			newList.add(wkoff);
		}

		return newList;
	}
	

}
