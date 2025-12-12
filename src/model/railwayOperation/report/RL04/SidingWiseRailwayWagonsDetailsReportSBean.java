package model.railwayOperation.report.RL04;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class SidingWiseRailwayWagonsDetailsReportSBean
 */
@Stateless
public class SidingWiseRailwayWagonsDetailsReportSBean implements SidingWiseRailwayWagonsDetailsReportSBeanRemote, SidingWiseRailwayWagonsDetailsReportSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public SidingWiseRailwayWagonsDetailsReportSBean() {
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
	* Method Name:			populateCargoLookup
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateSidingLookup(Object obj) {		
		Query query = em
				.createQuery(" SELECT d "
					+ " FROM SideEBean d " 				
					+ " ORDER BY d.side_desc ");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();

			return resultList;
		
	}
}
