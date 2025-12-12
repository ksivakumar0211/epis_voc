package model.chlp.report.ch022;

import java.util.ArrayList;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class CH022SBean
 */
@Stateless
public class CH022SBean implements CH022SBeanRemote, CH022SBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public CH022SBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateEmployeeLookup
	* Date of Creation:		08-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateEmployeeLookup(Object obj) {		
		Query query = em
				.createQuery(" SELECT d "
					+ " FROM CHLPEmployeeEBean d " 				
					+ " ORDER BY d.employee_name ");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();

			return resultList;
		
	}
}


