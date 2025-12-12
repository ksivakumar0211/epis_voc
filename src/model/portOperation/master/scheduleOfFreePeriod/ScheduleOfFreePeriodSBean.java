package model.portOperation.master.scheduleOfFreePeriod;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;


/**
 * Session Bean implementation class ScheduleOfFreePeriodSBean
 */
@Stateless
public class ScheduleOfFreePeriodSBean implements ScheduleOfFreePeriodSBeanRemote, ScheduleOfFreePeriodSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public ScheduleOfFreePeriodSBean() {
        // TODO Auto-generated constructor stub
    }
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ScheduleOfFreePeriodEBean scheduleOfFreePeriodEBean = (ScheduleOfFreePeriodEBean) obj;
				
		try {
			String s="SELECT MAX(to_number(s.sor_slab_id)+1) " +
					"FROM PO_M_FREE_PERIOD_SOR s " ;
					
			Query query = em.createNativeQuery(s);
			@SuppressWarnings("unchecked")
			ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
			
//			int maxSlabId=0;
		
//			if(max.get(0)!=null)
//			{
//				maxSlabId = BigDecimal.to(max.get(0).toString());
//			} 
			String sorSlabId = "1";
			
			if(max.get(0) != null)
			{
				sorSlabId = max.get(0).toString();
			}
			scheduleOfFreePeriodEBean.setSor_slab_id(sorSlabId);
			scheduleOfFreePeriodEBean.setActive_deactive_flag("Y");
			em.persist(scheduleOfFreePeriodEBean);
			em.flush();
			return new String[] { "success",scheduleOfFreePeriodEBean.getSor_slab_id()};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		ScheduleOfFreePeriodEBean scheduleOfFreePeriodEBean = (ScheduleOfFreePeriodEBean) obj;
		
		try {
			em.merge(scheduleOfFreePeriodEBean);
			em.flush();
			return new String[] { "success",scheduleOfFreePeriodEBean.getSor_slab_id()};
		}catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
		
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete records 
	*
	********************************************************************/	

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		Query query = em
				.createQuery(" SELECT s FROM ScheduleOfFreePeriodEBean s "
						+ " ORDER BY s.sor_slab_id ");
		
		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		for(int i=0;i<resultList.size();i++)
   		{
   			ScheduleOfFreePeriodEBean scheduleOfFreePeriodEBean=(ScheduleOfFreePeriodEBean) resultList.get(i);
   			String q=" select t.descript from TabDetPCSEBean t where t.tabtype='FPC' and t.field_code=?1";
			Query qu=em.createQuery(q);
			qu.setParameter(1,scheduleOfFreePeriodEBean.getFree_period_cargo_cd());
			ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
			if(hl != null && !hl.isEmpty())
				scheduleOfFreePeriodEBean.setFreePeriodCargoDesc(hl.get(0).toString());
   		}
   		
   		return resultList;   	
   	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ScheduleOfFreePeriodEBean scheduleOfFreePeriodEBean = new ScheduleOfFreePeriodEBean();
		scheduleOfFreePeriodEBean = em.find(ScheduleOfFreePeriodEBean.class,(String) obj);
		
		String q=" select t.descript from TabDetPCSEBean t where t.tabtype='FPC' and t.field_code=?1";
		Query qu=em.createQuery(q);
		qu.setParameter(1,scheduleOfFreePeriodEBean.getFree_period_cargo_cd());
		
		ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
		if(hl != null && !hl.isEmpty())
		{
			scheduleOfFreePeriodEBean.setFreePeriodCargoDesc(hl.get(0).toString());
		}
		
		return scheduleOfFreePeriodEBean;
   	}
	
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em.createQuery(" SELECT s FROM ScheduleOfFreePeriodEBean s "
						+ " WHERE s.created_by=?1 and s.created_on >=?2 "
						+ " ORDER BY s.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		for(int i=0;i<resultList.size();i++)
   		{
   			ScheduleOfFreePeriodEBean scheduleOfFreePeriodEBean=(ScheduleOfFreePeriodEBean) resultList.get(i);
   			String q=" select t.descript from TabDetPCSEBean t where t.tabtype='FPC' and t.field_code=?1";
			Query qu=em.createQuery(q);
			qu.setParameter(1,scheduleOfFreePeriodEBean.getFree_period_cargo_cd());
			
			ArrayList<Object> hl= (ArrayList<Object>) qu.getResultList();
			if(hl != null && !hl.isEmpty())
				scheduleOfFreePeriodEBean.setFreePeriodCargoDesc(hl.get(0).toString());
   		}
   		
   		return resultList;   	
   	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }
	/*********************************************************************
	*
	* Method Name:			lookUpFreePeriodCargo
	* Date of Creation:		30-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookUpFreePeriodCargo(Object obj) {
		
		Query query = em.createQuery("select t from TabDetPCSEBean t where tabtype='FPC' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		30-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookUpCargo(Object obj) {
		
		Query query = em.createQuery("SELECT c FROM CargoEBean c ");
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpZone
	* Date of Creation:		30-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookUpZone(Object obj) {
		
		Query query = em.createQuery("SELECT z FROM ZoneEBean z WHERE z.active_flag='Y' ORDER BY z.zone_id ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
}
