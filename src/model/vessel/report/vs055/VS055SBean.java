package model.vessel.report.vs055;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class VS055SBean
 */
@Stateless
public class VS055SBean implements VS055SBeanRemote, VS055SBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public VS055SBean() {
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
			.createNativeQuery(" select sl_no,party_cd,agent_nm " 
			 + " from "
			 + " ( "
			 + " select distinct 2 sl_no,  inv.AGENT_CUSTOMER_ID party_cd, inv.AGENT_CUSTOMER_NAME agent_nm  "
			 + " from GN_TH_INVOICE inv  "
			 + " where inv.AGENT_CATEGORY = 'ST' " 
			 + " union  "
			 + " select 1 sl_no, 'All' party_cd ,'All' agent_nm  from dual "
			 + " ) "
			 + " order by sl_no,agent_nm");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<AgentRegistrationEBean> list = new ArrayList<AgentRegistrationEBean>();
		for(int i=0;i<resultList.size();i++){
		
//			AgentRegistrationEBean bean = new AgentRegistrationEBean();
			
//			bean=(AgentRegistrationEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"party_cd","agent_nm"},AgentRegistrationEBean.class.getName());
			
			list.add((AgentRegistrationEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"cmb_srl_no","party_cd","agent_nm"},AgentRegistrationEBean.class.getName()));
		}
		
		return list;
	}

}
