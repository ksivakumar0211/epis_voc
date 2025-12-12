package model.rsm.transaction.agentDGDeclaration;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBeanPK;
import model.rsm.transaction.dgShiftingEBean.DGShiftingSBean;
import model.rsm.util.FilteredSql;

@Stateless
public class AgentDGDeclarationSBean implements AgentDGDeclarationSBeanLocal, AgentDGDeclarationSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public AgentDGDeclarationSBean() {
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		14-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
		
   		AgentDGDeclarationEBean agentDGDeclarationEBean = (AgentDGDeclarationEBean) obj;
   		
   		DGShiftingEBeanPK dgShiftingEBeanPK = new DGShiftingEBeanPK(agentDGDeclarationEBean.getVcn(), agentDGDeclarationEBean.getImdg_un_no());
   		DGShiftingEBean	dgShiftingEBean = em.find(DGShiftingEBean.class, dgShiftingEBeanPK);
   		
   		if(dgShiftingEBean == null){
   			dgShiftingEBean = new DGShiftingEBean();
	   		dgShiftingEBean.setVcn(agentDGDeclarationEBean.getVcn());
	   		dgShiftingEBean.setImdg_un_no(agentDGDeclarationEBean.getImdg_un_no());
	   		dgShiftingEBean.setCa_code_agent(agentDGDeclarationEBean.getCa_code());
	   		em.persist(dgShiftingEBean);
   		}
   		else{
   			dgShiftingEBean.setCa_code_agent(agentDGDeclarationEBean.getCa_code());
   			em.merge(dgShiftingEBean);
   		}
		
   		try {
   			em.persist(agentDGDeclarationEBean);
   			em.flush();
   			return new String[] { "success", "..."};
   		} catch (Exception e) {
    			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		14-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		AgentDGDeclarationEBean agentDGDeclarationEBean = (AgentDGDeclarationEBean) obj;
   		
   		DGShiftingEBeanPK dgShiftingEBeanPK = new DGShiftingEBeanPK(agentDGDeclarationEBean.getVcn(), agentDGDeclarationEBean.getImdg_un_no());
   		DGShiftingEBean	dgShiftingEBean = em.find(DGShiftingEBean.class, dgShiftingEBeanPK);
   		
   		if(dgShiftingEBean == null){
   			dgShiftingEBean = new DGShiftingEBean();
	   		dgShiftingEBean.setVcn(agentDGDeclarationEBean.getVcn());
	   		dgShiftingEBean.setImdg_un_no(agentDGDeclarationEBean.getImdg_un_no());
	   		dgShiftingEBean.setCa_code_agent(agentDGDeclarationEBean.getCa_code());
	   		em.persist(dgShiftingEBean);
   		}
   		else{
   			dgShiftingEBean.setCa_code_agent(agentDGDeclarationEBean.getCa_code());
   			em.merge(dgShiftingEBean);
   		}
   		
   		try {
   			em.merge(agentDGDeclarationEBean);
   			em.flush();
   			return new String[] { "success", "?"};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		try {
   			String[] arr = (String[]) obj;
   	   		
   	   		AgentDGDeclarationEBean agentDGDeclarationEBean = new AgentDGDeclarationEBean();
   	   		agentDGDeclarationEBean = em.find(AgentDGDeclarationEBean.class, new AgentDGDeclarationEBeanPK(arr[0], arr[1]));
  			if(agentDGDeclarationEBean != null)
			{
			    em.remove(agentDGDeclarationEBean);
				return new String[] { "success"};
			}
			return new String[] { "unsuccess"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;

   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		14-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
 
   		Query query = em
   				.createQuery(" SELECT p FROM AgentDGDeclarationEBean p "
   						//+ " WHERE p.modified_by = '" + (String)obj+ "'"
   						);
   		
     		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		14-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		String[] arr = (String[]) obj;
   		
   		AgentDGDeclarationEBean agentDGDeclarationEBean = new AgentDGDeclarationEBean();
   		agentDGDeclarationEBean = em.find(AgentDGDeclarationEBean.class, new AgentDGDeclarationEBeanPK(arr[0], arr[1]));
   					
   		return agentDGDeclarationEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		04-May-2012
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
				.createQuery(" SELECT c FROM AgentDGDeclarationEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			duplicatePK
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Boolean
	* Purpose:				To check duplicate pk in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePK(Object obj){
		AgentDGDeclarationEBean bean = (AgentDGDeclarationEBean)obj;
		AgentDGDeclarationEBean agentDGDeclarationEBean = em.find(AgentDGDeclarationEBean.class, new AgentDGDeclarationEBeanPK(bean.getVcn(), bean.getImdg_un_no()));
		if(agentDGDeclarationEBean != null){
			return true;
		}
		return false;
	}
	
	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		return FilteredSql.filteredShow(columnsName, columnsValue, "AgentDGDeclarationEBean", em);
	}
	
	@Override
	public Object populateVCNLookup() {
		//Query query = em.createQuery(" SELECT c FROM CALINVEBean c WHERE c.status_flag = ?1 order by approved_reject_on desc" );
	  //  query.setParameter(1, "S");
		
		Query query = em.createQuery(" SELECT e FROM EquipmentVcnIndentVWEBean e " );
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}

}
