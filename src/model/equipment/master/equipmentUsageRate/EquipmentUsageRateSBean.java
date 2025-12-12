package model.equipment.master.equipmentUsageRate;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;


/**
 * Session Bean implementation class EquipmentUsageRateSBean
 */
@Stateless
public class EquipmentUsageRateSBean implements EquipmentUsageRateSBeanRemote, EquipmentUsageRateSBeanLocal {
	
	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public EquipmentUsageRateSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		26-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		EquipmentUsageRateEBean equipmentUsageRateEBean = (EquipmentUsageRateEBean) obj;
   				
   		try {
   			String rateCd = ModelUtil.getMaxValPK("EQ_M_RATE","RATE_CD","UR/",10);
   			equipmentUsageRateEBean.setRate_cd(rateCd);   			
   			equipmentUsageRateEBean.setDel_flag("N");
   			
   			em.persist(equipmentUsageRateEBean);
   			em.flush();
   			return new String[] { "success",equipmentUsageRateEBean.getRate_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		26-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		EquipmentUsageRateEBean equipmentUsageRateEBean = (EquipmentUsageRateEBean) obj;
   		
   		try {
   			em.merge(equipmentUsageRateEBean);
   			em.flush();
   			return new String[] { "success",equipmentUsageRateEBean.getRate_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		// TODO Auto-generated method stub
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		26-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub

   		Query query = em.createQuery(" SELECT e FROM EquipmentUsageRateEBean e ORDER BY e.rate_cd ");
   			
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		26-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   		
   		EquipmentUsageRateEBean equipmentUsageRateEBean = new EquipmentUsageRateEBean();
   		equipmentUsageRateEBean = em.find(EquipmentUsageRateEBean.class,(String) obj);
   					
   		return equipmentUsageRateEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		26-MAY-2012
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
   				.createQuery(" SELECT e FROM EquipmentUsageRateEBean e "
   						+ " WHERE e.created_by=?1 and e.created_on >=?2 "
   						+ " ORDER BY e.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			populateUOMLookup
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To populate the UOM.
	*
	********************************************************************/
   	@Override
	public Object populateUOMLookup() {
		Query query = em.createQuery(" SELECT u FROM UOMEBean u WHERE u.del_flag = ?1 " );
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
   	
   	/*********************************************************************
	*
	* Method Name:			populateRefTypeLookup
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To populate the Equipment or Vehicle cd.
	*
	********************************************************************/
   	@Override
	public Object populateRefTypeLookup(String equipVehicleFlag) {
   		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.del_flag = ?1 " );
   		if(equipVehicleFlag.equals("V"))
   		{
		  query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.del_flag = ?1 " );
   		}
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
   	

}
