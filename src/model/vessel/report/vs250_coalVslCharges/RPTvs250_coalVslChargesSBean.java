package model.vessel.report.vs250_coalVslCharges;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

/**
 * Session Bean implementation class RPTvs250_coalVslChargesSBean
 */
@Stateless
public class RPTvs250_coalVslChargesSBean implements RPTvs250_coalVslChargesSBeanRemote, RPTvs250_coalVslChargesSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public RPTvs250_coalVslChargesSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @Override
	public Object lookupBerth(Object obj) 
    {
		
		String s=" select distinct vw.BERTHING_BERTH_CODE berth, mst.LOCATION_NAME from vs_mh_locmaster mst, vs_vsinfo_vw vw "+ 
				" where mst.MAN_LOC_CD = vw.BERTHING_BERTH_CODE "+ 
				" and nvl(vw.zone_id,'ZONE/1') = ?1 "+ 
				" and vw.cargo_desc  like '%COAL%' "+
				" union "+
				" select 'All' BERTHING_BERTH_CODE ,'All' LOCATION_NAME  from dual " ;
				
				
		Query query = em.createNativeQuery(s);
		query.setParameter(1, obj);
		   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<LocationEBean> list = new ArrayList<LocationEBean>();

		for(int i=0;i<resultList.size();i++){
			
			LocationEBean bean = new LocationEBean();

			bean=(LocationEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"berthForRptVs250","location_name"},LocationEBean.class.getName());

			list.add(bean);
		}
		
		return list;

	}
}

