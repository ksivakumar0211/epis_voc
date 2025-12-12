package model.agent.master.registration;

import java.util.ArrayList;
import java.util.List;


import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


import model.util.ModelUtil;
import model.agent.master.registration.AgentRegistrationEBean;
/**
 * Session Bean implementation class AgentRegistrationSBean
 */
@Stateless
public class AgentRegistrationSBean implements AgentRegistrationSBeanRemote, AgentRegistrationSBeanLocal {


	@PersistenceContext
	EntityManager em;	
	
	/**
     * Default constructor. 
     */
    public AgentRegistrationSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		AgentRegistrationEBean agentRegistrationEBean = (AgentRegistrationEBean) obj;
				
		try {
			String agent_cd = ModelUtil.getMaxValPK("PO_MH_AGENT","AGENT_CD","AC/",10);
			agentRegistrationEBean.setAgent_cd(agent_cd);
			
			String party_cd = ModelUtil.getMaxValPK("PO_MH_AGENT","PARTY_CD","PC/",10);
			
			agentRegistrationEBean.setParty_cd(party_cd);
			//agentRegistrationEBean.setDel_flag("N");
			
			
			
			
			if(agentRegistrationEBean.getAgentBankDetailsEBean() != null)
			{
				ArrayList agentBankDtlList = (ArrayList)agentRegistrationEBean.getAgentBankDetailsEBean();
				String agent_bank_code = "";
				//List<AgentBankDetailsEBean> arr = new  ArrayList<AgentBankDetailsEBean>();
				for(int ctr = 0;agentBankDtlList != null && ctr < agentBankDtlList.size();ctr++)
				{
					AgentBankDetailsEBean agentBankDtlEBean = (AgentBankDetailsEBean)agentBankDtlList.get(ctr);
	
					agentBankDtlEBean.setParty_cd(agentRegistrationEBean.getParty_cd());
					/*if(ctr == 0){
					agent_bank_code = ModelUtil.getMaxValPK("PO_MD_AGENT_BANK","AGENT_BANK_CODE","",1);
					agentBankDtlEBean.setAgent_bank_code(agent_bank_code);
					}else{
						int iBankCode = Integer.parseInt(agent_bank_code);
						iBankCode = iBankCode + 1;
						agentBankDtlEBean.setAgent_bank_code(String.valueOf(iBankCode));
					}*/
					agentBankDtlEBean.setAgent_bank_code(Integer.toString(ctr + 1));
					//arr.add(agentBankDtlEBean);
				}
				//agentRegistrationEBean.setAgentBankDetailsEBean(arr);
			}
			
			if(agentRegistrationEBean.getAgentSignatoryDetailsEBean() != null)
			{
				ArrayList agentSignatoryDtlList = (ArrayList)agentRegistrationEBean.getAgentSignatoryDetailsEBean();
				
				for(int ctr = 0;agentSignatoryDtlList != null && ctr < agentSignatoryDtlList.size();ctr++)
				{
					AgentSignatoryDetailsEBean agentSignatoryDtlEBean = (AgentSignatoryDetailsEBean)agentSignatoryDtlList.get(ctr);
	
					agentSignatoryDtlEBean.setParty_cd(agentRegistrationEBean.getParty_cd());
/*					String agent_sig_code = ModelUtil.getMaxValPK("PO_MD_AGENT_SIG","AGENT_SIG_CODE","",1);
					agentSignatoryDtlEBean.setAgent_sig_code(agent_sig_code);
*/
					agentSignatoryDtlEBean.setAgent_sig_code(Integer.toString(ctr + 1));
				}
			}
						
			em.persist(agentRegistrationEBean);
			em.flush();
			return new String[] { "success",agentRegistrationEBean.getParty_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		AgentRegistrationEBean agentRegistrationEBean = (AgentRegistrationEBean) obj;
		
		try {
			
			if(agentRegistrationEBean.getAgentBankDetailsEBean() != null)
			{
				ArrayList agentBankDetailList = (ArrayList)agentRegistrationEBean.getAgentBankDetailsEBean();
				
				for(int ctr = 0;agentBankDetailList != null && ctr < agentBankDetailList.size();ctr++)
				{
					AgentBankDetailsEBean agentBankDetailsEBean = (AgentBankDetailsEBean)agentBankDetailList.get(ctr);
	
					if(agentBankDetailsEBean.getParty_cd() != null || agentBankDetailsEBean.getParty_cd().equals(""))
					{
						agentBankDetailsEBean.setParty_cd(agentRegistrationEBean.getParty_cd());
						
							
					}
					
				}
			}
			
			if(agentRegistrationEBean.getAgentSignatoryDetailsEBean() != null)
			{
				ArrayList agentSignatoryDtlList = (ArrayList)agentRegistrationEBean.getAgentSignatoryDetailsEBean();
				
				for(int ctr = 0;agentSignatoryDtlList != null && ctr < agentSignatoryDtlList.size();ctr++)
				{
					AgentSignatoryDetailsEBean agentSignatoryDetailsEBean = (AgentSignatoryDetailsEBean)agentSignatoryDtlList.get(ctr);
	
					if(agentSignatoryDetailsEBean.getParty_cd() != null || agentSignatoryDetailsEBean.getParty_cd().equals(""))
					{
						agentSignatoryDetailsEBean.setParty_cd(agentRegistrationEBean.getParty_cd());					
							
					}
					
				}
			}
			
			em.merge(agentRegistrationEBean);
			em.flush();
			return new String[] { "success",agentRegistrationEBean.getParty_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		
		try {			
			if(((String[])obj).length == 1)
			{
				AgentRegistrationEBean agentRegistrationEBean = em.find(AgentRegistrationEBean.class, ((String[])obj)[0]);
				if(agentRegistrationEBean != null)
				{
				  em.remove(agentRegistrationEBean);
				}
			}
			else if(((String[])obj).length == 3) /* Detail Delete Section */
			{
				String detailBeanName = ((String[])obj)[2];
				
				if(detailBeanName.equals("agentBankDetailsEBean")) /* Container Detail */
				{
					AgentBankDetailsEBean agentBankDetailsEBean = em.find(AgentBankDetailsEBean.class,new AgentBankDetailsPK(
		                        ((String[])obj)[0],((String[])obj)[1]));
					if(agentBankDetailsEBean != null)
					{
					  em.remove(agentBankDetailsEBean);
					}
				}				
				else if(detailBeanName.equals("agentSignatoryDetailsEBean")) /* Conventional Cargo Detail */
				{
					AgentSignatoryDetailsEBean agentSignatoryDetailsEBean = em.find(AgentSignatoryDetailsEBean.class,new AgentSignatoryDetailsEBeanPK(
		                        ((String[])obj)[0],((String[])obj)[1]));
					if(agentSignatoryDetailsEBean != null)
					{
					  em.remove(agentSignatoryDetailsEBean);
					}
				}				
			}
			
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;

	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		Query query = em
				.createQuery(" SELECT c FROM AgentRegistrationEBean c "
						//+ " WHERE c.del_flag =?1 " 
						//+ " c.created_by=?2 "
						+ " ORDER BY c.party_cd ");				

		
//		query.setParameter(1, "N");
//		query.setParameter(2, obj);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
			Query query=em.createQuery("SELECT p.descript FROM TabDetPCSEBean p WHERE p.short_name=?1 ");	
			String[] pkValArry=(String[])obj;
			
			AgentRegistrationEBean agentRegistrationEBean = new AgentRegistrationEBean();
			
			agentRegistrationEBean = em.find(AgentRegistrationEBean.class,pkValArry[0]);
			ArrayList<AgentBankDetailsEBean> bankDetailBeanList= new ArrayList<AgentBankDetailsEBean>();
			bankDetailBeanList.addAll(agentRegistrationEBean.getAgentBankDetailsEBean());
			for(AgentBankDetailsEBean bankBean:bankDetailBeanList)
			{
				query.setParameter(1, bankBean.getAgent_category());
				ArrayList<String> agentCat=(ArrayList<String>)query.getResultList();
				if(agentCat!=null&&agentCat.size()>0)
				{
					bankBean.setAgent_category_desc(agentCat.get(0));
					
				}
				
			}
			
			/*for(int ctr = 0;agentRegistrationEBean.getAgentBankDetailsEBean() !=null && ctr < agentRegistrationEBean.getAgentBankDetailsEBean().size();ctr++)
			{
				ModelUtil.loadData(agentRegistrationEBean.getAgentBankDetailsEBean().get(ctr));
			}	*/

			ModelUtil.loadData(agentRegistrationEBean.getAgentBankDetailsEBean());
			
			ModelUtil.loadData(agentRegistrationEBean.getAgentSignatoryDetailsEBean());
			
		
					
		return agentRegistrationEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
//	@Override
//	public Object showForAdd(Object obj) {
//
//		Object[] ob1 = (Object[]) obj;
//		String user = (String) ob1[0];
//		Date userLastLogindate = (Date) ob1[1];
//
//		Query query = em
//				.createQuery(" SELECT c FROM AgentRegistrationEBean c "
//						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
//						+ " ORDER BY c.created_on DESC ");
//		query.setParameter(1, user);
//		query.setParameter(2, userLastLogindate);
//
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		return resultList;
//	}
	
	
  	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		03-JUL-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
	public Object filteredShow(Object obj) {
	
   		String[] ob = (String[])obj;
		
   		String agent_nm = "%" + (String)ob[0].toUpperCase() + "%";
   		String place = "%" + (String)ob[1].toUpperCase() + "%";
		String city = "%" + (String)ob[2].toUpperCase() + "%";
		String tel_no1 = "%" + (String)ob[3].toUpperCase() + "%";		
		String mail_id = "%" + (String)ob[4].toUpperCase() + "%";
		String statusFlag = "%" + (String)ob[5].toUpperCase() + "%";
		String cont_person_nm = "%" + (String)ob[6].toUpperCase() + "%";
		
		
		
		String queryStr ="SELECT a FROM AgentRegistrationEBean a";
					
		queryStr += " WHERE " 
		        + " NVL(a.agent_nm,' ') LIKE ?1 "
				+ " AND NVL(a.place,' ') LIKE ?2 "
				+ " AND NVL(a.city,' ') LIKE ?3 " //AND
				+ " AND NVL(a.tel_no1,' ') LIKE ?4 "
				+ " AND NVL(a.mail_id,' ') LIKE ?5 "	
				+ " AND NVL(a.del_flag,' ') LIKE ?6 "
				+ " AND NVL(a.cont_person_nm,' ') LIKE ?7 ";
		
		Query query = em
				.createQuery(queryStr);
		query.setParameter(1, agent_nm);
		query.setParameter(2, place);
		query.setParameter(3, city);
		query.setParameter(4, tel_no1);
		query.setParameter(5, mail_id);		
		query.setParameter(6, statusFlag);
		query.setParameter(7, cont_person_nm);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
		
   		}


	@Override
	public Object getAgentCategory() {
		Query query = em.createQuery(" SELECT t FROM TabDetPCSEBean t WHERE t.tabtype=?1 ORDER BY descript ");	
		query.setParameter(1, "AC");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}


}
