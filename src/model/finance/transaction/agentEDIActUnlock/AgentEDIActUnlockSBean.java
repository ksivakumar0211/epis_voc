package model.finance.transaction.agentEDIActUnlock;


import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentBankDetailsEBean;
import model.agent.master.registration.AgentBankDetailsPK;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.GroupDescViewEBean;

/**
 * Session Bean implementation class AgentEDIActUnlockSBean
 */
@Stateless

public class AgentEDIActUnlockSBean implements AgentEDIActUnlockSBeanRemote, AgentEDIActUnlockSBeanLocal {


	
	@PersistenceContext
	EntityManager em;
	
    public AgentEDIActUnlockSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		//AgentEDIActUnlockVwEBean agentEDIActUnlockVwEBean = (AgentEDIActUnlockVwEBean) obj;
		AgentBankDetailsEBean agentBankDetailsEBean = (AgentBankDetailsEBean)obj;
		try {
			em.merge(agentBankDetailsEBean);
			em.flush();
			return new String[] { "success",agentBankDetailsEBean.getAgent_bank_code()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		}	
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
		String[] pkValArry=(String[])obj;
		//AgentEDIActUnlockVwEBean bean = em.find(AgentEDIActUnlockVwEBean.class,(String) obj);
		//AgentBankDetailsEBean bean = em.find(AgentBankDetailsEBean.class,pkValArry[0]);
		AgentBankDetailsEBean bean = em.find(AgentBankDetailsEBean.class,new AgentBankDetailsPK(pkValArry[0],pkValArry[1]));
		return bean;
	}

	
	public Object filteredShow(Object obj){
		String[] ob = (String[]) obj;
		
		String agent_bank_code = "%" + (String)ob[0] + "%" ;
		String party_cd = "%" + (String)ob[1] + "%" ;
		String agent_nm = "%" + (String)ob[2] + "%" ;
		String bank_name = "%" + (String)ob[3] + "%" ;
		String branch_name = "%" + (String)ob[4] + "%" ;
		String account_number = "%" + (String)ob[5] + "%" ;
		String agent_category = "%" + (String)ob[6] + "%" ;
		String account_lock = "%" + (String)ob[7] + "%" ;
		
		String queryStr = "SELECT a from AgentEDIActUnlockVwEBean a";
		
		queryStr+=" WHERE "
				+ " NVL(a.agent_bank_code,' ') LIKE ?1 "
				+ " AND NVL(a.party_cd,' ') LIKE ?2 "
				+ " AND NVL(a.agent_nm,' ') LIKE ?3 "
				+ " AND NVL(a.bank_name,' ') LIKE ?4 "
				+ " AND NVL(a.branch_name,' ') LIKE ?5 "
				+ " AND NVL(a.account_number,' ') LIKE ?6 "
				+ " AND NVL(a.agent_category,' ') LIKE ?7 "
				+ " AND NVL(a.account_lock,' ') LIKE ?8 ";
		

		
		
		Query query = em.createQuery(queryStr);
		query.setParameter(1, agent_bank_code);
		query.setParameter(2, party_cd);
		query.setParameter(3, agent_nm);
		query.setParameter(4, bank_name);
		query.setParameter(5, branch_name);
		query.setParameter(6, account_number);
		query.setParameter(7, agent_category);
		query.setParameter(8, account_lock);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
		
	}
	
	
	
	
	
}
