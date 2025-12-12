package model.vessel.report.VS112_AgentWiseMarinePendingCharges;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;



@Stateless
public class AgentWiseMarinePendingChargesReportSBean implements AgentWiseMarinePendingChargesReportSBeanLocal,AgentWiseMarinePendingChargesReportSBeanRemote{

	 /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	
    public AgentWiseMarinePendingChargesReportSBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object lookupAgent(Object obj) 
    {
		
		String s="  select distinct inv.AGENT_CUSTOMER_ID, inv.AGENT_CUSTOMER_NAME from GN_TH_INVOICE inv "+
				 "	where inv.AGENT_CATEGORY = 'ST' and inv.AGENT_CUSTOMER_ID is not null "+
				 "	order by inv.AGENT_CUSTOMER_NAME ";
   		Query query = em.createNativeQuery(s);
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		ArrayList<Object> newList=new ArrayList<Object>();
   		CounterPaymentEBean report = new CounterPaymentEBean();
   		report.setAgent_customer_id("All");
   		report.setAgent_customer_name("All");
		newList. add(report);
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			CounterPaymentEBean rep = new CounterPaymentEBean();
			
			rep.setAgent_customer_id(result[0].toString());
			rep.setAgent_customer_name(result[1].toString());
			
			newList.add(rep);
		}
		
		return newList;
	
	}
}
