package model.railwayOperation.report.RL01;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class CargoWiseRailwayWagonsDetailsReportSBean
 */
@Stateless
public class CargoWiseRailwayWagonsDetailsReportSBean implements CargoWiseRailwayWagonsDetailsReportSBeanRemote, CargoWiseRailwayWagonsDetailsReportSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public CargoWiseRailwayWagonsDetailsReportSBean() {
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
	* Date of Creation:		08-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCargoLookup(Object obj) {		
		Query query = em
				.createQuery(" SELECT d "
					+ " FROM CargoEBean d " 				
					+ " ORDER BY d.cargo_cd_desc ");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();

			return resultList;
		
	}
}
