package model.portOperation.transaction.bandingOfVehicles;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class BandingOfVehiclesSBean
 */
@Stateless
public class BandingOfVehiclesSBean implements BandingOfVehiclesSBeanRemote, BandingOfVehiclesSBeanLocal {

    /**
     * Default constructor. 
     */
    public BandingOfVehiclesSBean() {
        // TODO Auto-generated constructor stub
    }
    

    @PersistenceContext
	EntityManager em;	
	    	
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		BandingOfVehiclesEBean banVehicleEBean = (BandingOfVehiclesEBean) obj;
				
		try {
			String target_id = ModelUtil.getMaxValPK("PO_T_BANDING","BANDING_ID","BAN/",10);			
			banVehicleEBean.setBanding_id(target_id);
			
			if(banVehicleEBean.getBanding_type().equalsIgnoreCase("P")){
				banVehicleEBean.setBanned_vech_no("...");
				banVehicleEBean.setBanned_vech_engine_no("...");
				banVehicleEBean.setBanned_vech_chassis_no("...");
			}
			else if(banVehicleEBean.getBanding_type().equalsIgnoreCase("V")){
				banVehicleEBean.setBanned_person_nm("...");
				banVehicleEBean.setBannded_person_id_type("...");
				banVehicleEBean.setBannded_person_id("...");
			}
			
			em.persist(banVehicleEBean);
			em.flush();
			return new String[] { "success", banVehicleEBean.getBanding_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		BandingOfVehiclesEBean banVehicleEBean = (BandingOfVehiclesEBean) obj;
		
		try {
			
			if(banVehicleEBean.getBanding_type().equalsIgnoreCase("P")){
				banVehicleEBean.setBanned_vech_no("...");
				banVehicleEBean.setBanned_vech_engine_no("...");
				banVehicleEBean.setBanned_vech_chassis_no("...");
			}
			else if(banVehicleEBean.getBanding_type().equalsIgnoreCase("V")){
				banVehicleEBean.setBanned_person_nm("...");
				banVehicleEBean.setBannded_person_id_type("...");
				banVehicleEBean.setBannded_person_id("...");
			}
			
			em.merge(banVehicleEBean);
			em.flush();
			return new String[] { "success", banVehicleEBean.getBanding_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {
		
		return null;

	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		BandingOfVehiclesEBean banVehicleEBean = new BandingOfVehiclesEBean();
		banVehicleEBean = em.find(BandingOfVehiclesEBean.class,(String) obj);
					
		return banVehicleEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT b FROM BandingOfVehiclesEBean b "
						+ " WHERE b.created_by=?1 and b.created_on >=?2 "
						+ " ORDER BY b.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}    	    	
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		19-SEP-2012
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
		
		Query query = null;
		
		query = em
				.createQuery(" SELECT b FROM BandingOfVehiclesEBean b "+    						
						" WHERE UPPER(NVL(DECODE(b.banding_type,'V','Vehicle','P','Person'),' ')) LIKE ?1 "+
						//AND UPPER(NVL(DECODE(l.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?11
						" AND UPPER(NVL(b.banned_person_nm,' ')) LIKE ?2 "+
						" AND UPPER(NVL(b.bannded_person_id_type,' ')) LIKE ?3 "+
						" AND UPPER(NVL(b.bannded_person_id,' ')) LIKE ?4 "+
						" AND UPPER(NVL(b.banned_vech_no,' ')) LIKE ?5 "+
						" AND UPPER(NVL(b.banned_vech_engine_no,' ')) LIKE ?6 "+
						" AND UPPER(NVL(b.banned_vech_chassis_no,' ')) LIKE ?7 "+
						" AND UPPER(NVL(TO_CHAR(b.banned_from_dt,'dd-MM-yyyy'),' ')) LIKE ?8 "+
						" AND UPPER(NVL(TO_CHAR(b.banned_to_dt,'dd-MM-yyyy'),' ')) LIKE ?9 "+
						" AND UPPER(NVL(b.banded_by,' ')) LIKE ?10 "+	
						 " AND UPPER(NVL(b.banding_remarks,' ')) LIKE ?12 "+	
						 " AND UPPER(NVL(b.banned_revoked_by,' ')) LIKE ?11 "+ 
						 " ORDER BY b.created_on DESC ");
		
						
			query.setParameter(1, ob[0]);
			query.setParameter(2, ob[1]);
			query.setParameter(3, ob[2]);
			query.setParameter(4, ob[3]);
			query.setParameter(5, ob[4]);
			query.setParameter(6, ob[5]);
			query.setParameter(7, ob[6]);
			query.setParameter(8, ob[7]);
			query.setParameter(9, ob[8]);
			query.setParameter(10, ob[9]);
			query.setParameter(11, ob[10]);
			query.setParameter(12, ob[11]);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
   		}

}
