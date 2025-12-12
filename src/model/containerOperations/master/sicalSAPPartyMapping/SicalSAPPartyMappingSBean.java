package model.containerOperations.master.sicalSAPPartyMapping;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;



/**
 * Session Bean implementation class SicalSAPPartyMappingSBean
 */
@Stateless
public class SicalSAPPartyMappingSBean implements SicalSAPPartyMappingSBeanRemote, SicalSAPPartyMappingSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	
    public SicalSAPPartyMappingSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		SicalSAPPartyMappingEBean beanObj = (SicalSAPPartyMappingEBean) obj;
		try {
			String duplicate = (String)checkDuplicatePk(beanObj);
			if(duplicate == null)
			{
				em.persist(beanObj);
				em.flush();
				return new String[] { "success",beanObj.getSical_party_cd()};
			}
			else
			{
				return new String[] { "err", " Duplicate Sical SAP Party Mapping." };
			}
		}catch(Exception e){
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		SicalSAPPartyMappingEBean headerEBean = (SicalSAPPartyMappingEBean) obj;
		try {
            em.merge(headerEBean);
			em.flush();
			
			return new String[] { "success",headerEBean.getSical_party_cd()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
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
		String pk = (String) obj;
   		SicalSAPPartyMappingEBean headerEBean = new SicalSAPPartyMappingEBean();
   		headerEBean = em.find(SicalSAPPartyMappingEBean.class, pk);
   		return headerEBean;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-JUNE-2012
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
		String sical_party_cd = "%" + (String)ob[0].toUpperCase() + "%";
		String sical_party_name = "%" + (String)ob[1].toUpperCase() + "%";
		String sical_sap_party_cd = "%" + (String)ob[2].toUpperCase() + "%";
		String remarks = "%" + (String)ob[3].toUpperCase() + "%";
		
		//String user = "%" + (String)ob[4].toUpperCase() + "%";
		
		Query query = em
				.createQuery("SELECT b FROM SicalSAPPartyMappingEBean b"
						+" WHERE UPPER(NVL(b.sical_party_cd,' ')) LIKE ?1"
						+" AND UPPER(NVL(b.sical_party_name,' ')) LIKE ?2"
						+" AND UPPER(NVL(b.sical_sap_party_cd,' ')) LIKE ?3"
						+" AND UPPER(NVL(b.remarks,' ')) LIKE ?4"
						//+" AND b.created_by LIKE ?5"
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, sical_party_cd);
		query.setParameter(2, sical_party_name);
		query.setParameter(3, sical_sap_party_cd);
		query.setParameter(4, remarks);
		//query.setParameter(5, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}	
	
	@Override
	public Object lookUpParty(Object ob) {
		Query query = em.createQuery("select b from AgentRegistrationEBean b");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	public Object checkDuplicatePk(Object obj){
		
		SicalSAPPartyMappingEBean beanObj = (SicalSAPPartyMappingEBean) obj;
		
		Query query = em
				.createQuery(" SELECT e FROM SicalSAPPartyMappingEBean e WHERE e.sical_party_cd = ?1 ");
		
		query.setParameter(1, beanObj.getSical_party_cd());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return "duplicate";
		else
			return null;
	}
}
