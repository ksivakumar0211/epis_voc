package model.vessel.report.vs052;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

/**
 * Session Bean implementation class VS052SBean
 */
@Stateless
public class VS052SBean implements VS052SBeanRemote, VS052SBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public VS052SBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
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
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public Object populateBerthLookup(Object object) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createNativeQuery(" select berth,location_name "
			+ " from ( "
			+ " select distinct 2 sl_no, endr.LOC_CD_TO berth, mst.LOCATION_NAME from VS_MH_LOCMASTER MST, vs_td_bill_endr endr "
			+ " where mst.MAN_LOC_CD = endr.LOC_CD_TO  "
			+ " union  "
			+ " select 1 sl_no, 'All' berth, 'All' LOCATION_NAME from dual ) "
			+ " order by sl_no, location_name");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<LocationEBean> list = new ArrayList<LocationEBean>();
		for(int i=0;i<resultList.size();i++){		
			list.add((LocationEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"location_cd","location_name"},LocationEBean.class.getName()));
		}
		
		return list;
	}
}
