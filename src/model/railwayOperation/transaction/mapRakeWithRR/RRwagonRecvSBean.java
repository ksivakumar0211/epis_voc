package model.railwayOperation.transaction.mapRakeWithRR;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;


/**
 * Session Bean implementation class RRwagonRecvSBean
 */
@Stateless
public class RRwagonRecvSBean implements RRwagonRecvSBeanRemote, RRwagonRecvSBeanLocal {

    /**
     * Default constructor. 
     */
    public RRwagonRecvSBean() {
        // TODO Auto-generated constructor stub
    }
    @PersistenceContext
	EntityManager em;
	
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	
    	RRwagonRecvEBean rrEBean = (RRwagonRecvEBean) obj;
			
   		try {
   			em.persist(rrEBean);
   			em.flush();
   			return new String[] { "success",rrEBean.getRake_no()};
   		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
    
    
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		RRwagonRecvEBean rrEBean = (RRwagonRecvEBean) obj;
   		try {
   			em.merge(rrEBean);
   			em.flush();
   			return new String[] { "success",rrEBean.getRake_no()};
   		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
		
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT r FROM RRwagonRecvEBean r "
						+ " WHERE r.created_by=?1 and r.created_on >=?2 "
						+ " ORDER BY r.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String agentNm = "%" + (String)ob[0].toUpperCase() + "%";
		String rakeNo = "%" + (String)ob[1].toUpperCase() + "%";
		String arrivalDt = "%" + (String)ob[2].toUpperCase() + "%";
		String rrNo = "%" + (String)ob[3].toUpperCase() + "%";
		String rrDt = "%" + (String)ob[4].toUpperCase() + "%";
		
		Query query = null;
		
		String 	q = (" SELECT a.agent_nm,r.rake_no,r.arrvial_dt,r.rr_no,r.rr_dt " +
					 " from RRwagonRecvEBean r,AgentRegistrationEBean a " +
					 " WHERE a.party_cd=r.agent_cd " +
					 " AND NVL(UPPER(a.agent_nm),' ') LIKE ?1 "+
					 " AND NVL(UPPER(r.rake_no),' ') LIKE ?2 "+
					 " AND NVL(TO_CHAR(r.arrvial_dt,'dd-MM-yyyy HH24:mi'),' ') LIKE ?3 "+
				  	 " AND NVL(UPPER(r.rr_no),' ') LIKE ?4 "+
				  	 " AND NVL(TO_CHAR(r.rr_dt,'dd-MM-yyyy HH24:mi'),' ') LIKE ?5 ");
			
			query = em.createQuery(q);
		
		query.setParameter(1, agentNm);
		query.setParameter(2, rakeNo );
		query.setParameter(3, arrivalDt);
		query.setParameter(4, rrNo);
		query.setParameter(5, rrDt);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			RRwagonRecvEBean rrEBean=new RRwagonRecvEBean();
			if(result[0] != null)
				rrEBean.setAgentNm(result[0].toString());
			if(result[1] != null)
				rrEBean.setRake_no(result[1].toString());
			if(result[2] != null)
				rrEBean.setArrvial_dt_s(result[2].toString());
			if(result[3] != null)
				rrEBean.setRr_no(result[3].toString());
			if(result[4] != null)
				rrEBean.setRr_dt_s(result[4].toString());
			
			newList.add(rrEBean);
		}
		
		return newList;
		
	}
		
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		RRwagonRecvEBean rrEBean = new RRwagonRecvEBean();
		rrEBean = em.find(RRwagonRecvEBean.class,(String) obj);
					
		return rrEBean;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		23-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	
	@Override
   	public Object delete(Object obj) {
   		try{
   			RRwagonRecvEBean rrEBean=(RRwagonRecvEBean) em.find(RRwagonRecvEBean.class, obj.toString());
			em.remove(rrEBean);
			return new String[] {"success", obj.toString()};
		}
   		catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpAgent(Object ob) {

		/*Query query = em.createQuery("SELECT agent FROM AgentRegistrationEBean agent where agent.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;*/
	Query query = em.createNativeQuery("select B.AGENT_CATEGORY,A.AGENT_NM,A.PARTY_CD FROM PO_MH_AGENT A,PO_MD_AGENT_BANK B WHERE A.PARTY_CD=B.PARTY_CD AND  A.DEL_FLAG ='N' ORDER BY B.AGENT_CATEGORY,A.AGENT_NM ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<AgentRegistrationEBean> newList = new ArrayList<AgentRegistrationEBean>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			AgentRegistrationEBean agentRegistrationEBean=new AgentRegistrationEBean();		
			
			agentRegistrationEBean.setAgent_category(result[0].toString());
			agentRegistrationEBean.setAgent_nm(result[1].toString());
			agentRegistrationEBean.setParty_cd(result[2].toString());
			newList.add(agentRegistrationEBean);			
		}
			
		return newList;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpRake
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpRake(Object ob) {

		String s="";
		
		if(ob.toString().equals(""))
		{
			/*s=("SELECT a from RakeGenerationHdrEBean a" +
			   " WHERE  a.departure_flag='N' " +
			   " AND a.rake_no not in (select c.rake_no from RRwagonRecvEBean c) ");*/
			
			s=("SELECT a from RakeGenerationHdrEBean a" +
					   " WHERE  a.endr_bill_no is null ");
			
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			
			s=("SELECT a from RakeGenerationHdrEBean a " +
			   " WHERE a.agent_cd=?1 " +
			   " AND a.endr_bill_no is null  AND a.rake_no not in (select c.rake_no from RRwagonRecvEBean c)");
			
			Query query = em.createQuery(s);
			query.setParameter(1, ob);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpRR
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpRR(Object ob) {
		
	    String obj = (String)ob;
		
		String agent_cd =  obj.split(",")[0];
		String  rake_no =  obj.split(",")[1];
	

		String s="";
		
			s=("SELECT rr FROM RailReceiptEBean rr where rr.agent_cd=?1 and rr.rake_no=?2 ");
			Query query = em.createQuery(s);
			query.setParameter(1, agent_cd);
			query.setParameter(2, rake_no);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }
}
	
	


