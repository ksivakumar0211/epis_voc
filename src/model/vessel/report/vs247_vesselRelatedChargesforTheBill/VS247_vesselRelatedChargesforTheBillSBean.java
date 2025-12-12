package model.vessel.report.vs247_vesselRelatedChargesforTheBill;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

/**
 * Session Bean implementation class VS247_vesselRelatedChargesforTheBillSBean
 */
@Stateless
public class VS247_vesselRelatedChargesforTheBillSBean implements VS247_vesselRelatedChargesforTheBillSBeanRemote, VS247_vesselRelatedChargesforTheBillSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public VS247_vesselRelatedChargesforTheBillSBean() {
        // TODO Auto-generated constructor stub
    }
    
    
    @Override
	public Object lookupBerth(Object obj) {
		
		String s=" select distinct endr.LOC_CD_TO berth, mst.LOCATION_NAME from vs_mh_locmaster mst, vs_td_bill_endr endr " +
					" where mst.MAN_LOC_CD = endr.LOC_CD_TO "+
					" union "+
					" select 'All' LOC_CD_TO ,'All' LOCATION_NAME  from dual " ;
							
   		Query query = em.createNativeQuery(s);
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<LocationEBean> list = new ArrayList<LocationEBean>();
		for(int i=0;i<resultList.size();i++){
			
			LocationEBean bean = new LocationEBean();

			bean=(LocationEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"berthForRptVs247","location_name"},LocationEBean.class.getName());

			list.add(bean);
		}
		
		return list;

	}
}


