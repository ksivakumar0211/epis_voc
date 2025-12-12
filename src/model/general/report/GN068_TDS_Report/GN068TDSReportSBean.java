package model.general.report.GN068_TDS_Report;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.view.EnorsementReportVwEBean;

/**
 * Session Bean implementation class GN068TDSReportSBean
 */
@Stateless
public class GN068TDSReportSBean implements GN068TDSReportSBeanRemote, GN068TDSReportSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public GN068TDSReportSBean() {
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
   	* Date of Creation:		21-Aug-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
	@Override
   	public Object populateAgentLookup(Object obj) {		
   		   			
   			String s="  select a.party_cd, a.agent_nm from PO_MH_AGENT a "+
   					 "	order by a.agent_nm ";
      		Query query = em.createNativeQuery(s);
      		
      		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
      		ArrayList<Object> newList=new ArrayList<Object>();
      		AgentRegistrationEBean report = new AgentRegistrationEBean();
      		report.setParty_cd("All");
      		report.setAgent_nm("All");
   		newList. add(report);
   		for(int i=0;i<resultList.size();i++)
   		{
   			Object[] result=(Object[]) resultList.get(i);
   			AgentRegistrationEBean rep = new AgentRegistrationEBean();
   			if(result[0]==null)rep.setParty_cd("");else
   			rep.setParty_cd(result[0].toString());
   			
   			if(result[1]==null)rep.setAgent_nm("");else
   			rep.setAgent_nm(result[1].toString());
   			
   			newList.add(rep);
   		}
   		
   		return newList;
	}	 	
   	
}
