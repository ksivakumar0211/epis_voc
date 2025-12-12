package model.railwayOperation.report.RL05;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class GateInOutPassRailwayWagonsReportSBean
 */
@Stateless
public class GateInOutPassRailwayWagonsReportSBean implements GateInOutPassRailwayWagonsReportSBeanRemote, GateInOutPassRailwayWagonsReportSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public GateInOutPassRailwayWagonsReportSBean() {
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
   	* Date of Creation:		19-DEC-2012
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
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateRakeNoLookup
   	* Date of Creation:		19-DEC-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	@Override
   	public Object populateRakeNoLookup(Object obj) {		
   		Query query = em.createQuery(" SELECT d FROM GatePassRakeEBean d ");		
   		

   			@SuppressWarnings("unchecked")
   			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		
   			
//   			ArrayList<Object> newList=new ArrayList<Object>();
//   			for(int i=0;i<resultList.size();i++)
//   			{
//   				Object[] result=(Object[]) resultList.get(i);
//   				GatePassRakeEBean gatepssHdr=new GatePassRakeEBean();
//   				
//   				gatepssHdr.setRake_no(result[0].toString());
//   					
//   				newList.add(gatepssHdr);
//   			}
   			
//   			return newList;
   			return resultList;
   		
   	}
}

