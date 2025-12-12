package model.general.report.gn070;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class GN070SBean
 */
@Stateless
public class GN070SBean implements GN070SBeanRemote, GN070SBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public GN070SBean() {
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
	
	@Override
	public Object populateAgentLookup(Object object) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createNativeQuery(" SELECT sl_no,AgentName,AgentCode "
				+ " FROM " 
				+ " ( "
				+ " select 2 sl_no,TRIM(ag.AGENT_NM) AgentName,ag.PARTY_CD AgentCode "
				+ " FROM PO_MH_AGENT ag "
				+ " WHERE ag.PARTY_CD <> '0' "
				+ " UNION "
				+ " SELECT 1 sl_no, 'All' AgentName, 'All' AgentCode FROM dual "
				+ " ) "
				+ " ORDER BY 1, 2");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<AgentRegistrationEBean> list = new ArrayList<AgentRegistrationEBean>();
		for(int i=0;i<resultList.size();i++){	
			list.add((AgentRegistrationEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"cmb_srl_no","agent_nm","party_cd"},AgentRegistrationEBean.class.getName()));
		}
		
		return list;
	}

	@Override
	public Object populateBankLookup(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createNativeQuery(" SELECT sl_no,BankName "
				 + " FROM "
				 + " (    "    
				 + "     SELECT 2 sl_no, inv.bank_name BankName "
				 + "     FROM GN_TH_INVOICE inv   "
				 + "     UNION  "
				 + "     SELECT 1 sl_no, 'All' BankName FROM dual "
				 + " ) "
				 + " ORDER BY 1,2 ");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
		ArrayList<CounterPaymentEBean> list = new ArrayList<CounterPaymentEBean>();
		for(int i=0;i<resultList.size();i++){	
			list.add((CounterPaymentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"bill_no","bank_name"},CounterPaymentEBean.class.getName()));
		}
			
		return list;		
	}

}
