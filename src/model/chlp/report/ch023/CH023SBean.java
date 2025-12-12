package model.chlp.report.ch023;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class CH023SBean
 */
@Stateless
public class CH023SBean implements CH023SBeanRemote, CH023SBeanLocal {
	
	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public CH023SBean() {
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
	
//	/*********************************************************************
//	*
//	* Method Name:			populateLocationLookup
//	* Date of Creation:		07-DEC-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		Object
//	* Outputs:				Object
//	* Purpose:				To populate the lookup
//	*
//	********************************************************************/
//	@Override
//	public Object populateLocationLookup(Object obj) {		
//		Query query = em
//				.createQuery(" SELECT d "
//					+ " FROM LocationEBean d " 				
//					+ " ORDER BY d.location_name ");
//
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> resultList = (ArrayList<Object>) query
//					.getResultList();
//
//			return resultList;
//		
//	}


///*********************************************************************
//*
//* Method Name:			populateCargoLookup
//* Date of Creation:		07-DEC-2012
//* Author Name:			Data Core India Pvt. Ltd.
//* Inputs Params:		Object
//* Outputs:				Object
//* Purpose:				To populate the lookup
//*
//********************************************************************/
//@Override
//public Object populateCargoLookup(Object obj) {		
//	Query query = em
//			.createQuery(" SELECT d "
//				+ " FROM CargoEBean d " 				
//				+ " ORDER BY d.cargo_cd_desc ");
//
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		return resultList;
//	
//}

///*********************************************************************
//*
//* Method Name:			populateAgentLookup
//* Date of Creation:		07-DEC-2012
//* Author Name:			Data Core India Pvt. Ltd.
//* Inputs Params:		Object
//* Outputs:				Object
//* Purpose:				To populate the lookup
//*
//********************************************************************/
//@Override
//public Object populateAgentLookup(Object obj) {		
//	Query query = em
//			.createQuery(" SELECT d "
//				+ " FROM AgentRegistrationEBean d " 				
//				+ " ORDER BY d.agent_nm ");
//
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		return resultList;
//	
//}
	
	/*********************************************************************
	//*
	//* Method Name:			lookupResourceIndent
	//* Date of Creation:		07-DEC-2012
	//* Author Name:			Data Core India Pvt. Ltd.
	//* Inputs Params:		    Object
	//* Outputs:				Object
	//* Purpose:				To populate the lookup
	//*
	//********************************************************************/
	@Override
	public Object lookupResourceIndent(Object ob) {
		Object[] param=(Object[])ob;
		String date=param[0].toString();
		String shift=param[1].toString();
		String eql ="select distinct e "+
					" from CHLPAgentIndentHeaderEBean e " +
					" where e.type_of_indent in ('S','L') " +
					" AND to_char(e.expected_date_of_work,'dd/mm/rrrr')=?1 and e.shift_asked=?2 "+
					" ORDER BY e.indent_code ";
		Query query = em.createQuery(eql);
		query.setParameter(1, date);
		query.setParameter(2, shift);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
		
		
	}

}



