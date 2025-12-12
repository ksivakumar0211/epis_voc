package model.railwayOperation.report.RL02;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class AgentWiseRailwayWagonsDetailsReportSBean
 */
@Stateless
public class AgentWiseRailwayWagonsDetailsReportSBean implements AgentWiseRailwayWagonsDetailsReportSBeanRemote, AgentWiseRailwayWagonsDetailsReportSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public AgentWiseRailwayWagonsDetailsReportSBean() {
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
   	* Method Name:			populateAgentLookup
   	* Date of Creation:		17-DEC-2012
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
