package model.vessel.report.VS091_PreBerthingDetention;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentBankDetailsEBean;
import model.util.ModelUtil;
import model.vessel.master.detention.DetentionEBean;


/**
 * Session Bean implementation class BerthPlanReportSBean
 */
@Stateless
public class PreBerthingDetentionRptSBean implements PreBerthingDetentionRptSBeanRemote, PreBerthingDetentionRptSBeanLocal{

	/**
     * Default constructor. 
     */
    public PreBerthingDetentionRptSBean() {
        // TODO Auto-generated constructor stub
    }
   
    @PersistenceContext
	EntityManager em;
    
	
    /*********************************************************************
	*
	* Method Name:			lookupReasonDesc
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupReasonDesc(Object obj) {
		// TODO Auto-generated method stub
		
//				Query query = em.createNativeQuery(" Select dtnm.DTN_CD, dtnm.DTN_DETAIL "+
//													" from VS_M_DETENTION dtnm "+
//													" where dtnm.DEL_FLAG ='N' and dtnm.SERVICE_CD ='S/81' "+
//													" union "+
//													" select 'All' DTN_CD ,'All' DTN_DETAIL  from dual ");
				
				Query query = em.createNativeQuery(" select DTN_CD, DTN_DETAIL from "+ 
				 " ( "+
				 " Select dtnm.DTN_CD, dtnm.DTN_DETAIL, 2 DTN_ODR "+
				 " from VS_M_DETENTION dtnm "+
				 " where dtnm.DEL_FLAG ='N' and dtnm.SERVICE_CD ='S/81' "+ 
				 " union "+
				 " select 'All' DTN_CD ,'All'DTN_DETAIL,1 DTN_ODR   from dual "+
				 " ) "+
				 " order by DTN_ODR,dtn_detail");
				
				//query.setParameter(1, obj);
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				ArrayList<DetentionEBean> list = new ArrayList<DetentionEBean>();
				for(int i=0;i<resultList.size();i++){
					
					DetentionEBean bean = new DetentionEBean();

					bean=(DetentionEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"dtn_cd","dtn_detail"},DetentionEBean.class.getName());

					list.add(bean);
				}
				
				return list;
		
	}

	/*********************************************************************
	*
	* Method Name:			lookUpBank
	* Date of Creation:		04-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookUpBank(Object obj) 
	{
					Query query = em.createNativeQuery("select distinct BANK_NAME,account_type from PO_MD_AGENT_BANK where bank_name is not null ");
			//query.setParameter(1, obj);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			ArrayList<AgentBankDetailsEBean> list = new ArrayList<AgentBankDetailsEBean>();
			for(int i=0;i<resultList.size();i++){
			
				AgentBankDetailsEBean bean = new AgentBankDetailsEBean();
			
			    bean=(AgentBankDetailsEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"bank_name","account_type"},AgentBankDetailsEBean.class.getName());
			
			   list.add(bean);
			}
			
			return list;
	}

}
