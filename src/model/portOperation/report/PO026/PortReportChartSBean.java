package model.portOperation.report.PO026;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class BerthOccupancySBean
 */
@Stateless
public class PortReportChartSBean implements PortReportChartSBeanRemote, PortReportChartSBeanLocal {
	
	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public PortReportChartSBean() {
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
	* Date of Creation:		27-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateChartLookup(Object obj) {		
		
		Query query = em
				.createQuery(" SELECT r "
					+ " FROM PortReportChartEBean r where r.report_type='Administration' " 	
					+ " ORDER BY r.sub_report_desc ");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			return resultList;
		
	}
    
}
