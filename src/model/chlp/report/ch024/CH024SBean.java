package model.chlp.report.ch024;

import java.util.ArrayList;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;

/**
 * Session Bean implementation class CH024SBean
 */
@Stateless
public class CH024SBean implements CH024SBeanRemote, CH024SBeanLocal {
	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
	public CH024SBean() {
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
	
	// New LOV method added on 11.03.2013.
	@Override
	public Object populateResourceIndentLookup(Object obj) {		
		
		//CHLPAgentIndentHeaderEBean ob =(CHLPAgentIndentHeaderEBean)obj;
		//CHLPAgentIndentHeaderEBean ob = new CHLPAgentIndentHeaderEBean();
		String obj_s[] = (String [])obj;
		Query query = em
				.createQuery(" SELECT c "
					+ " FROM CHLPAgentIndentHeaderEBean c " +
					" where c.type_of_indent='N' " +
					//" AND TO_DATE(c.expected_date_of_work,'DD-MM-RRRR')=TO_DATE('"+obj_s[0]+"','DD-MM-RRRR') " +
					" AND c.expected_date_of_work =  to_date('"+obj_s[0]+"','DD/MM/RRRR') " +
					" AND c.shift_asked='"+obj_s[1]+"' " +
					" ORDER BY c.indent_code " );
		
		/*" AND TO_CHAR(c.expected_date_of_work,'DD-MM-RRRR')=TO_CHAR('"+ob.getExpected_date_of_work()+"','DD-MM-RRRR') " +
		" AND c.shift_asked='"+ob.getShift_asked()+"' " );*/

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			return resultList;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateLocationLookup
	* Date of Creation:		07-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLocationLookup(Object obj) {		
		Query query = em
				.createQuery(" SELECT d "
					+ " FROM LocationEBean d " 
					+ " ORDER BY d.location_name ");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();

			return resultList;
		
	}


/*********************************************************************
*
* Method Name:			populateCargoLookup
* Date of Creation:		07-DEC-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To populate the lookup
*
********************************************************************/
@Override
public Object populateCargoLookup(Object obj) {		
	Query query = em
			.createQuery(" SELECT d "
				+ " FROM CargoEBean d " 				
				+ " ORDER BY d.cargo_cd_desc ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	
}

/*********************************************************************
*
* Method Name:			populateAgentLookup
* Date of Creation:		07-DEC-2012
* Author Name:			Data Core India Pvt. Ltd.
* Inputs Params:		Object
* Outputs:				Object
* Purpose:				To populate the lookup
*
********************************************************************/
@Override
public Object populateAgentLookup(Object obj) {		
	Query query = em
			.createQuery(" SELECT d "
				+ " FROM AgentRegistrationEBean d " 				
				+ " ORDER BY d.agent_nm ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	
}

}





