package model.vessel.report.vs042;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;

/**
 * Session Bean implementation class VS042VesselwiseMarineBillChargesSBean
 */
@Stateless
public class VS042VesselwiseMarineBillChargesSBean implements VS042VesselwiseMarineBillChargesSBeanRemote, VS042VesselwiseMarineBillChargesSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
   
        public VS042VesselwiseMarineBillChargesSBean() {
            // TODO Auto-generated constructor stub
        }
        
    	@Override
    	public Object lookupAgent(Object obj) {
    		   		
    		String s=" SELECT v.PARTY_CD,initcap(v.AGENT_NAME) FROM VS_VSINFO_VW v " +
    				" union "+
    				" select 'All' PARTY_CD ,'All' AGENT_NAME  from dual " ;
    		
       		Query query = em.createNativeQuery(s);
       		
       		@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			ArrayList<VesselInfoViewEBean> list = new ArrayList<VesselInfoViewEBean>();
			for(int i=0;i<resultList.size();i++){
				
				VesselInfoViewEBean bean = new VesselInfoViewEBean();

				bean=(VesselInfoViewEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"party_cd","agent_name"},VesselInfoViewEBean.class.getName());

				list.add(bean);
			}
			
			return list;
	
    	}
}

