/*********************************************************************
*
* File Name:				ServiceUomMapSBean.java
* Date of Creation:		    09-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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

package model.vessel.master.servUomMap;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class ServiceUomMapSBean
 */
@Stateless
public class ServiceUomMapSBean implements ServiceUomMapSBeanRemote, ServiceUomMapSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public ServiceUomMapSBean() {
        
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		ServiceUomMapEBean  uomMapEBean = (ServiceUomMapEBean) obj;
		
		try {
			String lavyClassCode = ModelUtil.getMaxValPK("VS_T_SERVICE_UOM_MAP","SERVICE_UOM_MAP_CD","MAP/",10);
			uomMapEBean.setService_uom_map_cd(lavyClassCode);
			uomMapEBean.setDel_flag("N");
			
			em.persist(uomMapEBean);
			em.flush();
			return new String[] { "success",uomMapEBean.getService_uom_map_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		ServiceUomMapEBean  uomMapEBean = (ServiceUomMapEBean) obj;
		
		try {
			em.merge(uomMapEBean);
			em.flush();
			return new String[] { "success",uomMapEBean.getService_uom_map_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	@Override
	public Object delete(Object obj) {
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		
				Query query = em
						.createQuery(" SELECT sue FROM ServiceUomMapEBean sue "
								+ " ORDER BY sue.service_type_cd ");
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

				return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
	ServiceUomMapEBean  uomMapEBean = new ServiceUomMapEBean();
	uomMapEBean = em.find(ServiceUomMapEBean.class,(String) obj);
	
	return uomMapEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		09-MAY-2012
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
				.createQuery(" SELECT sume FROM ServiceUomMapEBean sume "
						+ " WHERE sume.created_by=?1 and sume.created_on >=?2 "
						+ " ORDER BY sume.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
		
		
	}

	/*********************************************************************
	*
	* Method Name:			getAllUMOList
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve  all active UMO 
	*
	********************************************************************/
	
	@Override
	public Object getAllUMOList() {
		Query query = em
				.createQuery(" SELECT umo FROM UOMEBean umo "
						+ " WHERE umo.del_flag =?1 " 
						+ " ORDER BY umo.uom_desc asc");
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
		return list;
	}

	/*********************************************************************
	*
	* Method Name:			getAllUMOListByServiceCd
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.lang.String
	* Outputs:				Object
	* Purpose:				To retrieve all UMO list by specific service code
	*
	********************************************************************/
	@Override
	public Object getAllUMOListByServiceCd(String serviceCd) {

		
		Query query = em
				.createQuery(" SELECT umo FROM ServiceUomMapEBean umo "
						+ " WHERE umo.service_type_cd=?1" 
						+ " ORDER BY umo.uom_cd");
		query.setParameter(1, serviceCd);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
		return list;
	}

	@Override
	public Object getAllActiveServiceType() {
		Query query = em
				.createQuery(" SELECT s FROM ServiceTypeEBean s "
						+ " WHERE s.del_flag =?1 " 
						+ " ORDER BY s.service_type_desc asc");
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> list=(ArrayList<Object>) query.getResultList();
		return list;
	}

}
