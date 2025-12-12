package model.portOperation.master.posCargoType;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.master.exemption.ExemptionEBean;

/**
 * Session Bean implementation class POScargoTypeSBean
 */
@Stateless
public class POScargoTypeSBean implements POScargoTypeSBeanRemote, POScargoTypeSBeanLocal 
{
	@PersistenceContext
	EntityManager em;
	/**
     * Default constructor. 
     */
    public POScargoTypeSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		POScargoTypeEBean posCargoType = (POScargoTypeEBean) obj;
		
		try 
		{
//			String cargoTypeCode = ModelUtil.getMaxValPK("VS_M_CARGOTYPE","CARGO_TYPE_CD","CRTY/",10);
//			posCargoType.setCargo_type_cd(cargoTypeCode);
			posCargoType.setDel_flag("N");
			
			em.persist(posCargoType);
			em.flush();
			return new String[] { "success",posCargoType.getCargo_type_cd()};
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}
	
	public Object checkSubGroupCd(Object obj){
		
		POScargoTypeEBean cargoTypeEBean = (POScargoTypeEBean) obj;
		
		Query query = em
				.createQuery(" SELECT e FROM cargoTypeEBean e WHERE e.cargo_type_cd = ?1 ");
		
		query.setParameter(1, cargoTypeEBean.getCargo_type_cd());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return "duplicate";
		else
			return null;
	}
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		POScargoTypeEBean posCargoType = (POScargoTypeEBean) obj;
		
		try 
		{
			em.merge(posCargoType);
			em.flush();
			return new String[] { "success",posCargoType.getCargo_type_cd()};
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record in DataBase.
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
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		String q=" SELECT c FROM POScargoTypeEBean c ORDER BY c.created_on DESC";
		Query query = em.createQuery(q);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		//POScargoTypeEBean posCargoType = new POScargoTypeEBean();
		POScargoTypeEBean posCargoType = em.find(POScargoTypeEBean.class,(String) obj);
		String q="SELECT c FROM GroupDescViewEBean c " +
				 "WHERE c.short_name=?1" ;
		
		Query query = em.createQuery(q);
		query.setParameter(1, posCargoType.getCargo_category());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList(); 
		GroupDescViewEBean groupDescViewObj = (GroupDescViewEBean)resultList.get(0);
		posCargoType.setGroup_desc(groupDescViewObj.getDescript())	;
		return posCargoType;
		
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records added after last login
	*
	********************************************************************/

	@Override
	public Object showForAdd(Object obj) 
	{
		
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];
		
		String q="SELECT c FROM POScargoTypeEBean c " +
				 "WHERE c.created_by=?1 and c.created_on >=?2 " +
				 "ORDER BY c.created_on DESC";
		
		Query query = em.createQuery(q);
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object lookUpConfig(Object obj) {
		//Query query = em.createQuery("SELECT c FROM TabDetPCSEBean c WHERE c.tabtype='CC' ORDER BY c.short_name ");
		Query query = em.createQuery("SELECT c FROM GroupDescViewEBean c ORDER BY c.short_name ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object checkDuplicateDescription(Object obj) {
		
		Object[] ob=(Object[]) obj;
		String pk=ob[0].toString();
		String param=ob[1].toString().trim().toUpperCase().replaceAll("\\s+", " "); 
		
		
		Query query;
		if (pk.equals("")) {
			String s = "SELECT c FROM POScargoTypeEBean c WHERE UPPER(c.cargo_type_desc) LIKE ?1";
			query = em.createQuery(s);
			query.setParameter(1, param);
		}
		else
		{
			String s = "SELECT c FROM POScargoTypeEBean c WHERE UPPER(c.cargo_type_desc) LIKE ?1 AND c.cargo_type_cd != ?2";
			query = em.createQuery(s);
			query.setParameter(1, param);
			query.setParameter(2, pk);
		}
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		if(holder.isEmpty())
			return false;
		else
			return true;

	}

}
