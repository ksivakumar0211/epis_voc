/*********************************************************************
*
* File Name:				WharfageRateMasterSBean.java
* Date of Creation:		    26-JULY-2012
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
package model.portOperation.master.wharfageRateMaster;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.master.reasonMaster.ReasonMasterEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class WharfageRateMasterSBean
 */
@Stateless
public class WharfageRateMasterSBean implements WharfageRateMasterSBeanRemote, WharfageRateMasterSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public WharfageRateMasterSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		
		WharfageRateMasterEBean wharfEBean = (WharfageRateMasterEBean) obj;
		
		try
		{			
			String query = "select max(w.sor_slab_id) from WharfageRateMasterEBean w";
			Query q = em.createQuery(query);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) q.getResultList();
			String maxPkstr = resultList.get(0).toString();
			
			int maxPk = Integer.parseInt(maxPkstr);
			String sorSlabId = null;
			
			if(maxPk != 0)
				 sorSlabId = Integer.toString(maxPk+1);
			else
				 sorSlabId = "1";
			wharfEBean.setSor_slab_id(sorSlabId);
			
			/** Logic has been changed on 01.06.2013,as instructed by Subhabrata da. **/
			
			//String cargoCode = wharfEBean.getCargo_cd();
			
			/*String queryForLastRec = "select w " +
									 "from WharfageRateMasterEBean w " +
									 "where w.cargo_cd LIKE ?1 " +
									 "and w.effective_to IS NULL";*/
			String queryForLastRec = "select max(w.sor_slab_id) " +		// Duplicate record checking having similar combination.
								 "from WharfageRateMasterEBean w " +
								 "where w.cargo_cd LIKE ?1 " +
								 "and w.advelorum_flag LIKE ?2 " +
								 "and w.zone_id LIKE ?3 " +
								 "and w.foreign_coastal_flag LIKE ?4 " +
								 "and w.effective_to IS NULL";
			Query qRec = em.createQuery(queryForLastRec);
			
			qRec.setParameter(1, wharfEBean.getCargo_cd());
			qRec.setParameter(2, wharfEBean.getAdvelorum_flag());
			qRec.setParameter(3, wharfEBean.getZone_id());
			qRec.setParameter(4, wharfEBean.getForeign_coastal_flag());
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList2 = (ArrayList<Object>) qRec.getResultList();
			//System.out.println("resultList2.get(0).toString(): "+resultList2.get(0).toString());
			if(resultList2.isEmpty() == false)
			{
				if(resultList2.get(0) != null){
				//WharfageRateMasterEBean lastRec = (WharfageRateMasterEBean) resultList2.get(0);
				WharfageRateMasterEBean lastWharfEBean = (WharfageRateMasterEBean) getByPK(resultList2.get(0).toString());
				String toDate = wharfEBean.getEffective_from_s();
				// Create a date formatter using your format string
		        DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	
		        // Parse the given date string into a Date object.
		        // Note: This can throw a ParseException.
		        Date myDate = dateFormat.parse(toDate);
	
		        // Use the Calendar class to subtract one day
		        Calendar calendar = Calendar.getInstance();
		        calendar.setTime(myDate);
		        calendar.add(Calendar.DAY_OF_YEAR, -1);
	
		        // Use the date formatter to produce a formatted date string
		        Date previousDate = calendar.getTime();
			
		        lastWharfEBean.setEffective_to(previousDate);
			
				em.merge(lastWharfEBean);
			}
		}
			
			em.persist(wharfEBean);
			em.flush();
			return new String[] { "success",wharfEBean.getSor_slab_id()};
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		WharfageRateMasterEBean wharfEBean = (WharfageRateMasterEBean) obj;
		
		try {
			String cargoCode = wharfEBean.getCargo_cd();
			
			/*String queryForLastRec = "select w " +
									 "from WharfageRateMasterEBean w " +
									 "where w.cargo_cd LIKE ?1 " +
									 "and sor_slab_id = (select max(wf.sor_slab_id) " +
									 "from WharfageRateMasterEBean wf " +
									 "where wf.effective_to IS NOT NULL)";
			Query qRec = em.createQuery(queryForLastRec);
			qRec.setParameter(1, cargoCode);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList2 = (ArrayList<Object>) qRec.getResultList();
			
			if(resultList2.isEmpty() == false)
			{
				WharfageRateMasterEBean lastRec = (WharfageRateMasterEBean) resultList2.get(0);
				String toDate = wharfEBean.getEffective_from_s();
				// Create a date formatter using your format string
		        DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	
		        // Parse the given date string into a Date object.
		        // Note: This can throw a ParseException.
		        Date myDate = dateFormat.parse(toDate);
	
		        // Use the Calendar class to subtract one day
		        Calendar calendar = Calendar.getInstance();
		        calendar.setTime(myDate);
		        calendar.add(Calendar.DAY_OF_YEAR, -1);
	
		        // Use the date formatter to produce a formatted date string
		        Date previousDate = calendar.getTime();
			
				lastRec.setEffective_to(previousDate);
			
				em.merge(lastRec);
			}*/
			em.merge(wharfEBean);
			em.flush();
			return new String[] { "success",wharfEBean.getSor_slab_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	@Override
	public Object delete(Object obj) 
	{
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) 
	{
		// TODO Auto-generated method stub

		Query query = em
				.createQuery(" SELECT w "
						+ " FROM WharfageRateMasterEBean w "
						+ " ORDER BY w.cargo_cd,w.effective_from DESC");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) 
	{
		// TODO Auto-generated method stub
		
		WharfageRateMasterEBean wharfEBean = new WharfageRateMasterEBean();
		wharfEBean = em.find(WharfageRateMasterEBean.class,(String) obj);
					
		return wharfEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) 
	{

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT w FROM WharfageRateMasterEBean w "
						+ " WHERE w.created_by=?1 and w.created_on >=?2 "
						+ " ORDER BY w.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateCargoLookup
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCargoLookup(Object obj) {
		Query query = em
				.createQuery("SELECT c "
						+ " FROM CargoEBean c where c.del_flag=?1 "
						+ " ORDER BY c.cargo_cd");
		
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateUOMLookup
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMLookup(Object obj) {
		
		Query query = em.createQuery(" SELECT a " +
				   " FROM UOMEBean a,UOMClassEBean b " +
				   " WHERE a.uom_class_cd = b.uom_class_cd " +
				   " AND a.uom_class_cd = 'UT/2' " +
				   " AND a.del_flag LIKE ?1");
		
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateCargoLookup
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateZoneLookUp(Object obj) {
		
		Query query = em.createQuery("SELECT z From ZoneEBean z ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			checkValidFromDtAdd
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Object checkValidFromDtAdd(Object obj) 
	{		
		WharfageRateMasterEBean wharfEBean = (WharfageRateMasterEBean) obj;
		String cargo = wharfEBean.getCargo_cd();
		String foreign_coastal = wharfEBean.getForeign_coastal_flag();
		String zone_id = wharfEBean.getZone_id();
		
		Query query = em
				.createQuery(" SELECT w.effective_from " +
						 " FROM WharfageRateMasterEBean w " +
						 " WHERE w.cargo_cd LIKE ?1 " +
						 " AND w.foreign_coastal_flag = ?2 " +
						 " AND w.zone_id = ?3 " +
						 " AND w.sor_slab_id = " +
						 " (select max(wf.sor_slab_id) " +
						 " from WharfageRateMasterEBean wf" +
						 " where wf.cargo_cd LIKE ?1" +
						 " and wf.foreign_coastal_flag = ?2 " +
						 " AND wf.zone_id = ?3)");
		query.setParameter(1, cargo);
		query.setParameter(2, foreign_coastal);
		query.setParameter(3, zone_id);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult > 0)
			return resultList.get(0);
		else 
			return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			checkValidFromDtEdit
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Object checkValidFromDtEdit(Object obj) 
	{		
		WharfageRateMasterEBean wharfEBean = (WharfageRateMasterEBean) obj;
		String cargo = wharfEBean.getCargo_cd();
		String pk = wharfEBean.getSor_slab_id();
		
		Query query = em
				.createQuery(" SELECT w.effective_from,w.effective_to " +
						 " FROM WharfageRateMasterEBean w " +
						 " WHERE w.cargo_cd LIKE ?1 " +
						 " AND w.sor_slab_id = " +
						 " (select max(wf.sor_slab_id) " +
						 " from WharfageRateMasterEBean wf" +
						 " where wf.cargo_cd LIKE ?1" +
						 " and wf.effective_to IS NOT NULL)" +
						 " AND w.sor_slab_id <> ?2");
		query.setParameter(1, cargo);
		query.setParameter(2, pk);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult >0 )
			return resultList;
		else 
			return null;
	}
}
