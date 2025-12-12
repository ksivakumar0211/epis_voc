package model.cargoOperation.master.gatePassLicenceRate;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.portOperation.master.exemption.ExemptionEBean;

/**
 * Session Bean implementation class GatePassLicenceRateSBean
 */
@Stateless
public class GatePassLicenceRateSBean implements GatePassLicenceRateSBeanRemote, GatePassLicenceRateSBeanLocal {
	
	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public GatePassLicenceRateSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-FEB-2013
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
		
		GatePassLicenceRateEBean gatePassLicenceRateEBean = (GatePassLicenceRateEBean) obj;
		
		try
		{	
			//gatePassLicenceRateEBean.setActive_flag("Y");
			em.persist(gatePassLicenceRateEBean);
			em.flush();
			return new String[] { "success",gatePassLicenceRateEBean.getRate_id()};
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
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		GatePassLicenceRateEBean gatePassLicenceRateEBean = (GatePassLicenceRateEBean) obj;
		
		try {
			em.merge(gatePassLicenceRateEBean);
			em.flush();
			return new String[] { "success",gatePassLicenceRateEBean.getRate_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	} 
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) 
	{				
		GatePassLicenceRateEBean gatePassLicenceRateEBean = new GatePassLicenceRateEBean();
		gatePassLicenceRateEBean = em.find(GatePassLicenceRateEBean.class,(String) obj);
					
		return gatePassLicenceRateEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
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
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj)
	{
		Query query = em.createQuery("SELECT c FROM GatePassLicenceRateEBean c "
				+"order by c.created_on desc ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		11-FEB-2013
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

		Query query = em
				.createQuery(" SELECT r " 
						+ " FROM GatePassLicenceRateEBean r "
						+ " WHERE r.created_by=?1 " 
						+ " AND r.created_on >=?2 "
						+ " ORDER BY r.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	public Boolean checkForDuplicatePK(Object obj){
		
		GatePassLicenceRateEBean gatePassLicenceRateEBean = (GatePassLicenceRateEBean) obj;
		
		Query query = em
				.createQuery(" SELECT e FROM GatePassLicenceRateEBean e WHERE e.rate_id = ?1 ");
		
		query.setParameter(1, gatePassLicenceRateEBean.getRate_id());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return true;
		else
			return false;
	}
	
	
}


