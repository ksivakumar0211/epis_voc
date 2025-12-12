/*********************************************************************
 *
 * File Name:				CHLPEmployeeSBean.java
 * Date of Creation:		10-MAY-2012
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

package model.chlp.master.employee;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class CHLPEmployeeSBean
 */
@Stateless
public class CHLPEmployeeSBean implements CHLPEmployeeSBeanRemote,
		CHLPEmployeeSBeanLocal {

	@PersistenceContext
	EntityManager em;

	/**
	 * Default constructor.
	 */
	public CHLPEmployeeSBean() {
		// TODO Auto-generated constructor stub
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		10-MAY-2012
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

		Query query = em.createQuery(" SELECT c FROM CHLPEmployeeEBean c "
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
	* Method Name:			getDepartmentDetail
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/
	@Override
	public Object getDepartmentDetail() {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT c FROM CHLPDepartmentEBean c "
						+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.department_name ");
		
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			getDesignationDetail
	* Date of Creation:		10-MAY-2012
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
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPEmployeeEBean eBean = (CHLPEmployeeEBean) obj;
		Query query = null;
		try {
			query = em.createQuery(" SELECT c FROM CHLPEmployeeEBean c "
					+ " WHERE c.employee_roll=?1 and c.act_deact_flag =?2 ");
			query.setParameter(1, eBean.getEmployee_roll());
			query.setParameter(2, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", eBean.getEmployee_roll() };
			}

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
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPEmployeeEBean eBean = 	(CHLPEmployeeEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getEmployee_roll()}; 
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		10-MAY-2012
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
	* Date of Creation:		10-MAY-2012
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
				.createQuery(" SELECT c FROM CHLPEmployeeEBean c "
					//	+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.employee_name ");
		
		//query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/				
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPEmployeeEBean eBean = 	new CHLPEmployeeEBean();
		eBean = em.find(CHLPEmployeeEBean.class, (String) obj);
		return eBean;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		09-NOV-2012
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
		
		Query query =  em.createQuery(
		          " SELECT distinct emp.employee_roll,emp.employee_name,dept.department_name,desg.designation_name,emp.act_deact_flag " 
		          + " FROM CHLPEmployeeEBean emp, CHLPDepartmentEBean dept,CHLPDesignationEBean desg "
		          + " WHERE NVL(UPPER(emp.employee_roll),' ') LIKE ?1 "
		          + " AND NVL(UPPER(emp.employee_name),' ') LIKE ?2  "
		          + " AND NVL(UPPER(dept.department_name),' ') LIKE ?3  "						
		          + " AND NVL(UPPER(desg.designation_name),' ')LIKE ?4 "
//		          + " AND UPPER(DECODE(emp.act_deact_flag,'N','Yes','Y','No','S','Suspended')) LIKE ?5 "
                  + " AND NVL(UPPER(emp.act_deact_flag),' ')LIKE ?5 "
		          + " AND emp.department_id = dept.department_id "
		          + " AND emp.designation_id = desg.designation_id "
		          + " ORDER BY emp.employee_roll ");
		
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
			
			CHLPEmployeeEBean employee=new CHLPEmployeeEBean();
			employee.setEmployee_roll(result[0].toString());
			employee.setEmployee_name(result[1].toString());
			employee.setDepartment_name(result[2].toString());
			employee.setDesignation_name(result[3].toString());
			employee.setAct_deact_flag(result[4].toString());
			
			newList.add(employee);
		}

		return newList;
	}
	
}
