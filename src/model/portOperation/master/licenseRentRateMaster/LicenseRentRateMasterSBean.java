/*********************************************************************
*
* File Name:				LicenseRentRateMasterSBean.java
* Date of Creation:		    02-August-2012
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
package model.portOperation.master.licenseRentRateMaster;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;



/**
 * Session Bean implementation class LicenseRentRateMasterSBean
 */
@Stateless

public class LicenseRentRateMasterSBean implements LicenseRentRateMasterSBeanRemote, LicenseRentRateMasterSBeanLocal {
	
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public LicenseRentRateMasterSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		02-August-2012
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
		
		LicenseRentRateMasterEBean licenseEBean = (LicenseRentRateMasterEBean) obj;
		String maxPkstr = "";
		try
		{			
			String query = "select max(l.sor_slab_id) from LicenseRentRateMasterEBean l";
			Query q = em.createQuery(query);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) q.getResultList();
			if(resultList.get(0) != null){
				maxPkstr = resultList.get(0).toString();
			}else{
				maxPkstr = "0";
			}
			
			int maxPk = Integer.parseInt(maxPkstr);
			String sorSlabId = null;
			
			if(maxPk != 0)
				 sorSlabId = Integer.toString(maxPk+1);
			else
				 sorSlabId = "1";
			licenseEBean.setSor_slab_id(sorSlabId);
						
			String queryForLastRec = " select l " +
									 " from LicenseRentRateMasterEBean l " +
									 " where l.effective_to IS NULL" +
									 " and l.low_limit = ?1 " +
									 " AND l.high_limit = ?2 " +
									 " AND l.location_code = ?3 " +
									 " AND l.zone_id LIKE ?4 ";
		    									 
			Query qRec = em.createQuery(queryForLastRec);
			
			qRec.setParameter(1, licenseEBean.getLow_limit());
			qRec.setParameter(2, licenseEBean.getHigh_limit());
 			qRec.setParameter(3, licenseEBean.getLocation_code());
			qRec.setParameter(4, licenseEBean.getZone_id());
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList2 = (ArrayList<Object>) qRec.getResultList();
			
			if(resultList2.isEmpty() == false)
			{
				LicenseRentRateMasterEBean lastRec = (LicenseRentRateMasterEBean) resultList2.get(0);
				String toDate = licenseEBean.getEffective_from_s();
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
			}
			
			em.persist(licenseEBean);
			em.flush();
			return new String[] { "success",licenseEBean.getSor_slab_id()};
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
	* Date of Creation:		02-August-2012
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
		LicenseRentRateMasterEBean licenseEBean = (LicenseRentRateMasterEBean) obj;
		
		try {
			String queryForLastRec = "select l " +
									 "from LicenseRentRateMasterEBean l " +
									 "where l.sor_slab_id = (select max(lr.sor_slab_id) " +
									 "from LicenseRentRateMasterEBean lr " +
									 "where lr.effective_to IS NOT NULL)" +
									 " and l.low_limit = ?1 " +
									 " AND l.high_limit = ?2 " +
									 " AND l.location_code = ?3 " +
									 " AND l.zone_id LIKE ?4 ";
			
			Query qRec = em.createQuery(queryForLastRec);
			
			qRec.setParameter(1, licenseEBean.getLow_limit());
			qRec.setParameter(2, licenseEBean.getHigh_limit());
			qRec.setParameter(3, licenseEBean.getLocation_code());
			qRec.setParameter(4, licenseEBean.getZone_id());
			
			ArrayList<Object> resultList2 = (ArrayList<Object>) qRec.getResultList();
			
			if(resultList2.isEmpty() == false)
			{
				LicenseRentRateMasterEBean lastRec = (LicenseRentRateMasterEBean) resultList2.get(0);
				String toDate = licenseEBean.getEffective_from_s();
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
			}
			em.merge(licenseEBean);
			em.flush();
			return new String[] { "success",licenseEBean.getSor_slab_id()};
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
	* Date of Creation:		02-August-2012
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
				.createQuery(" SELECT l "
						+ " FROM LicenseRentRateMasterEBean l "
						+ " ORDER BY l.sor_slab_id,l.zone_id,l.location_code,l.low_limit, "
						+ " l.high_limit ASC, l.effective_from DESC,l.effective_to DESC");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList != null || resultList.get(0) != null)
		{
			for(int i=0; i< resultList.size(); i++)
			{
				Object ob = resultList.get(i);
				
				LicenseRentRateMasterEBean licenseEBean = (LicenseRentRateMasterEBean)ob;
						
				String pCatQuery="SELECT pc.descript FROM GeneralMasterDtlEBean pc WHERE pc.short_name=?1 and tabtype LIKE 'WT'";
				Query query1 = em.createQuery(pCatQuery);
				query1.setParameter(1, licenseEBean.getLocation_code());
						
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
				if(resultList1 != null || !resultList1.isEmpty())
				{
					String locationName=resultList1.get(0).toString();
					licenseEBean.setLocationDesc(locationName);
				}
			}
		}
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		02-August-2012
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
		
		LicenseRentRateMasterEBean licenseEBean = new LicenseRentRateMasterEBean();
		licenseEBean = em.find(LicenseRentRateMasterEBean.class,(String) obj);
		
		String pCatQuery="SELECT pc.descript FROM GeneralMasterDtlEBean pc WHERE pc.short_name=?1 and tabtype LIKE 'WT'";
		Query query1 = em.createQuery(pCatQuery);
		query1.setParameter(1, licenseEBean.getLocation_code());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
		if(resultList1 != null || !resultList1.isEmpty())
		{
			String locationName=resultList1.get(0).toString();
			licenseEBean.setLocationDesc(locationName);
		}
					
		return licenseEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		02-August-2012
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
				.createQuery(" SELECT l " +
						" FROM LicenseRentRateMasterEBean l" +
						" WHERE l.created_by=?1 and l.created_on >=?2 " +
						" ORDER BY l.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		
		if(resultList != null || resultList.get(0) != null)
		{
			for(int i=0; i< resultList.size(); i++)
			{
				Object ob = resultList.get(i);
				
				LicenseRentRateMasterEBean licenseEBean = (LicenseRentRateMasterEBean)ob;
						
				String pCatQuery="SELECT pc.descript FROM GeneralMasterDtlEBean pc WHERE pc.short_name=?1 and tabtype LIKE 'WT'";
				Query query1 = em.createQuery(pCatQuery);
				query1.setParameter(1, licenseEBean.getLocation_code());
						
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
				if(resultList1 != null || !resultList1.isEmpty())
				{
					String locationName=resultList1.get(0).toString();
					licenseEBean.setLocationDesc(locationName);
				}
			}
		}

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateLocationLookup
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLocationLookup(Object obj) {
		Query query = em
				.createQuery("SELECT s" + 
						" FROM GeneralMasterDtlEBean s " +
						" WHERE s.tabtype LIKE ?1");
		
		query.setParameter(1, "WT");
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateUOMLookup
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMLookup(Object obj) {
		
		Query query = em.createQuery(" SELECT a " +
				   " FROM UOMEBean a " +
				   " WHERE a.uom_class_cd = 'UT/1' " +
				   " AND a.del_flag LIKE ?1");
		
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateUOMTimeLookup
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMTimeLookup(Object obj) {
		
		Query query = em.createQuery(" SELECT a " +
				   " FROM UOMEBean a " +
				   " WHERE a.uom_class_cd = 'UT/3' " +
				   " AND a.del_flag LIKE ?1");
		
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateZoneLookup
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateZoneLookup(Object obj) {
		
		Query query = em.createQuery(" SELECT z " +
				   " FROM ZoneEBean z " +
				   " WHERE z.active_flag LIKE ?1");
		
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			checkValidFromDtAdd
	* Date of Creation:		02-August-2012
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
		LicenseRentRateMasterEBean licenseEBean = (LicenseRentRateMasterEBean) obj;
				
		Query query = em
				.createQuery(" SELECT l.effective_from " +
						 " FROM LicenseRentRateMasterEBean l " +
						 " WHERE l.low_limit = ?1 " +
						 " AND l.high_limit = ?2 " +
						 " AND l.location_code = ?3 " +
						 " AND l.zone_id LIKE ?4 " +
						 " AND l.sor_slab_id = " +
											 " (select max(lr.sor_slab_id) " +
											 " from LicenseRentRateMasterEBean lr" +
											 " where lr.low_limit = ?1 " +
											 " and lr.high_limit = ?2 " +
											 " and lr.location_code = ?3 " +
											 " and lr.zone_id LIKE ?4)");
		
		query.setParameter(1, licenseEBean.getLow_limit());
		query.setParameter(2, licenseEBean.getHigh_limit());
		query.setParameter(3, licenseEBean.getLocation_code());
		query.setParameter(4, licenseEBean.getZone_id());
		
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
	* Date of Creation:		02-August-2012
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
		LicenseRentRateMasterEBean licenseEBean = (LicenseRentRateMasterEBean) obj;
				
		Query query = em
				.createQuery(" SELECT l.effective_from,l.effective_to " +
						 " FROM LicenseRentRateMasterEBean l " +
						 " WHERE l.low_limit = ?2 " +
						 " AND l.high_limit = ?3 " +
						 " AND l.location_code = ?4 " +
						 " AND l.zone_id LIKE ?5 " +						 
						 " AND l.sor_slab_id <> ?1" +
						 " AND l.sor_slab_id = " +
												 " (select max(lr.sor_slab_id) " +
												 " from LicenseRentRateMasterEBean lr" +
												 " where lr.low_limit = ?2 " +
												 " and lr.high_limit = ?3 " +
												 " and lr.location_code = ?4 " +
												 " and lr.zone_id LIKE ?5" +
												 " and lr.effective_to IS NOT NULL)");

		
		query.setParameter(1, licenseEBean.getSor_slab_id());
		query.setParameter(2, licenseEBean.getLow_limit());
		query.setParameter(3, licenseEBean.getHigh_limit());
		query.setParameter(4, licenseEBean.getLocation_code());
		query.setParameter(5, licenseEBean.getZone_id());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult >0 )
			return resultList;
		else 
			return null;
	}

}
