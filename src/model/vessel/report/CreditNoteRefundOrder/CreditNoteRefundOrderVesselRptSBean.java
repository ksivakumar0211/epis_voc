package model.vessel.report.CreditNoteRefundOrder;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.view.EnorsementReportVwEBean;

/**
 * Session Bean implementation class CreditNoteRefundOrderVesselRptSBean
 */
@Stateless
public class CreditNoteRefundOrderVesselRptSBean implements CreditNoteRefundOrderVesselRptSBeanRemote, CreditNoteRefundOrderVesselRptSBeanLocal {


	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public CreditNoteRefundOrderVesselRptSBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object lookupVesselNo(String agentCd) {
		// TODO Auto-generated method stub
    	
    	/*if(agentCd!=null)
    		agentCd="'"+agentCd+"'";*/
    	if(agentCd==null)
    		agentCd="";
    	
    	
    		String sql=" select distinct(g.vessel_no),g.vessel_name "+
						" from gn_th_invoice g "+
						" where  g.agent_category = 'ST'  "+
						//" and g.type_of_transaction = 'E'  "+
						" and g.ref_refund_no is not null  "+
						" and g.agent_customer_id = nvl('"+agentCd+"', g.agent_customer_id) "+
						" order by g.vessel_no ";
    		
    		Query query = em.createNativeQuery(sql);
    		
    		/*@SuppressWarnings("unchecked")
    		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
    		ArrayList<CounterPaymentEBean> list = new ArrayList<CounterPaymentEBean>();
    		for(int ctr=0;ctr<resultList.size();ctr++)
    			list.add((CounterPaymentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(ctr),new String[]{"vessel_no","vessel_name"},CounterPaymentEBean.class.getName()));				
    		return list;*/
    		
    		@SuppressWarnings("unchecked")
    		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
    		ArrayList<Object> newList=new ArrayList<Object>();
    		
    		for(int i=0;i<resultList.size();i++)
    		{
    			Object[] result=(Object[]) resultList.get(i);
    			CounterPaymentEBean rep = new CounterPaymentEBean();
    			if(result[0]!=null)
    			rep.setVessel_no(result[0].toString());
    			if(result[1]!=null)
    			rep.setVessel_name(result[1].toString());
    			
    			newList.add(rep);
    		}

    		return newList;
    	}
 

    /*********************************************************************
	*
	* Method Name:			getValueFromEBean
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve value in edit page
	*
	********************************************************************/	
		//to get agent cd value in edit page
	   
	/*   @Override
		public String getAgentCd(String agentCd) {
			String desc = null;
			try{
				Query query = em.createNativeQuery(" select get_user_agent_fn ('"+agentCd+"') from dual");
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				if(resultList != null && resultList.size()>0)
					desc = (String)resultList.get(0);
				
				return desc;
				
			}catch (Exception e) {
				e.printStackTrace();
				return null;
			}
				
		}
		*/

  }
