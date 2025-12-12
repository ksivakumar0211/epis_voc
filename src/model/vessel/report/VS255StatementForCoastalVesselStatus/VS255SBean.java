/*********************************************************************
*
* File Name:				VS116SBean.java
* Date of Creation:		    16-AUG-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.vessel.report.VS255StatementForCoastalVesselStatus;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;

/**
 * Session Bean implementation class VS116SBean
 */
@Stateless
public class VS255SBean implements VS255SBeanRemote, VS255SBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public VS255SBean() {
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
	
	/*********************************************************************
	*
	* Method Name:			populateVesselLookup
	* Date of Creation:		16-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVesselLookup(Object object) {
		// TODO Auto-generated method stub
		
		String sql="select distinct imo_number,vessel_name from vs_vsinfo_vw where nvl(zone_id,'ZONE/1')='"+object+"' order by vessel_name";
		Query query = em.createNativeQuery(sql);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<VesselInfoViewEBean> list = new ArrayList<VesselInfoViewEBean>();
		for(int ctr=0;ctr<resultList.size();ctr++) list.add((VesselInfoViewEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(ctr),new String[]{"imo_number","vessel_name"},VesselInfoViewEBean.class.getName()));				
		return list;
	}
}
