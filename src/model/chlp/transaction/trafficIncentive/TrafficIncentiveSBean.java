package model.chlp.transaction.trafficIncentive;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.portOperation.transaction.igm.IGMHeaderPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class TrafficIncentiveSBean
 */
@Stateless
public class TrafficIncentiveSBean implements TrafficIncentiveSBeanRemote, TrafficIncentiveSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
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

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String incentive_date_s = "%" + (String)ob[0].toUpperCase() + "%";
		String shift = "%" + (String)ob[1].toUpperCase() + "%";
		String emp_no = "%" + (String)ob[2].toUpperCase() + "%";
		String datum = "%" + (String)ob[3].toUpperCase() + "%";
		String incentive_amount = "%" + (String)ob[4].toUpperCase() + "%";
				
		Query query = em
				.createQuery("SELECT b FROM TrafficIncentiveEBean b"
						+" WHERE UPPER(NVL(TO_CHAR(b.incentive_date, 'DD-MM-YYYY'),' ')) LIKE ?1"
						+" AND UPPER(NVL(b.shift,' ')) LIKE ?2"
						+" AND UPPER(NVL(b.emp_no,' ')) LIKE ?3"
						+" AND UPPER(NVL(b.datum,'-99999')) LIKE ?4"
						+" AND UPPER(NVL(b.incentive_amount,'-99999')) LIKE ?5");
		
		query.setParameter(1, incentive_date_s);
		query.setParameter(2, shift);
		query.setParameter(3, emp_no);
		query.setParameter(4, datum);
		query.setParameter(5, incentive_amount);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		28-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		String[] pkValArry=(String[])obj;
		
		TrafficIncentiveEBean headerEBean = new TrafficIncentiveEBean();
		headerEBean = em.find(TrafficIncentiveEBean.class,new TrafficIncentivePK(pkValArry[0],pkValArry[1],pkValArry[2],pkValArry[3],pkValArry[4]));

		return headerEBean ;
	}
	
}
