package model.containerOperations.master.linerPartyMapping;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.master.sicalLine.SicalLineEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.ModelUtil;
/**
 * Session Bean implementation class LinerPartyMappingSBean
 */
@Stateless
public class LinerPartyMappingSBean implements LinerPartyMappingSBeanRemote, LinerPartyMappingSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	
    public LinerPartyMappingSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		try {
			em.persist(obj);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		LinerPartyMappingEBean headerEBean = (LinerPartyMappingEBean) obj;
		try {
           em.merge(headerEBean);
			em.flush();
			
			return new String[] { "success",headerEBean.getSical_line_code()};	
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
   		LinerPartyMappingEBean headerEBean = new LinerPartyMappingEBean();
   		headerEBean = em.find(LinerPartyMappingEBean.class, pk);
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
		String sical_line_code = "%" + (String)ob[0].toUpperCase() + "%";
		String party_cd = "%" + (String)ob[1].toUpperCase() + "%";
		String sap_line_cd = "%" + (String)ob[2].toUpperCase() + "%";
		String sap_paying_party_cd = "%" + (String)ob[3].toUpperCase() + "%";
		String sap_line_name = "%" + (String)ob[4].toUpperCase() + "%";
		String sap_paying_party_name ="%" + (String)ob[5].toUpperCase() + "%";		
		String user = "%" + (String)ob[6].toUpperCase() + "%";
		
		Query query = em
				.createQuery("SELECT b FROM LinerPartyMappingEBean b"
						+" WHERE UPPER(NVL(b.sical_line_code,' ')) LIKE ?1"
						+" AND UPPER(NVL(b.party_cd,' ')) LIKE ?2"
						+" AND UPPER(NVL(b.sap_line_cd,' ')) LIKE ?3"
						+" AND UPPER(NVL(b.sap_paying_party_cd,' ')) LIKE ?4"
						//+" AND UPPER(NVL(b.sap_line_name,' ')) LIKE ?5"
						//+" AND UPPER(NVL(b.sap_paying_party_name,' ')) LIKE ?6"
						+" AND b.created_by LIKE ?7"
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, sical_line_code);
		query.setParameter(2, party_cd);
		query.setParameter(3, sap_line_cd);
		query.setParameter(4, sap_paying_party_cd);
		//query.setParameter(5, sap_line_name);
		//query.setParameter(6, sap_paying_party_name);
		query.setParameter(7, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}	
	
	@Override
	public Object lookUpLine(Object ob) {
		Query query = em.createNativeQuery("select party_cd,agent_nm from po_mh_agent where party_cd in( select party_cd from po_md_agent_bank where AGENT_CATEGORY = 'LN')");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		ArrayList<AgentRegistrationEBean> lineList = new ArrayList<AgentRegistrationEBean>();
		if(resultList.size() != 0){
			for(int i = 0;i<resultList.size();i++){
			AgentRegistrationEBean	bean = new AgentRegistrationEBean();
			bean=(AgentRegistrationEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"party_cd","agent_nm"},AgentRegistrationEBean.class.getName());
			lineList.add(bean);
			}
		}
		return lineList;
	}
	
	
	@Override
	public Object lookUpParty(Object ob) {
		Query query = em.createQuery("select b from AgentRegistrationEBean b");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	
	/*********************************************************************
	*
	* Method Name:			duplicateSicalLineCd
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To check duplicateContainerNo
	*
	********************************************************************/
	
	public Boolean duplicateSicalLineCd(Object ob){
		
		LinerPartyMappingEBean obj = (LinerPartyMappingEBean)ob;
		
		Query query = em.createQuery(" SELECT s FROM LinerPartyMappingEBean s "
						+ " WHERE s.sical_line_code = ?1 ");
		
		query.setParameter(1, obj.getSical_line_code());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size()>0){
			return true;
		}else return false;
		
	}
	

}
