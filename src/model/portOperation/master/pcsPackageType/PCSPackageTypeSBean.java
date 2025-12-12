/*********************************************************************
*
* File Name:				PCSPackageTypeSBean.java
* Date of Creation:		    26-APR-2012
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
package model.portOperation.master.pcsPackageType;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class PCSPackageTypeSBean
 */
@Stateless

public class PCSPackageTypeSBean implements PCSPackageTypeSBeanRemote, PCSPackageTypeSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	/**
     * Default constructor. 
     */
    public PCSPackageTypeSBean() {
        // TODO Auto-generated constructor stub
    }
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-APR-2012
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
		
		PCSPackageTypeEBean pcsPackageEBean = (PCSPackageTypeEBean) obj;
		
		try
		{	
			pcsPackageEBean.setDel_flag("N");
			
			em.persist(pcsPackageEBean);
			em.flush();
			return new String[] {"success",pcsPackageEBean.getPackage_type_code()};
		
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
	* Date of Creation:		26-APR-2012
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
		PCSPackageTypeEBean pcsPackageEBean = (PCSPackageTypeEBean) obj;
		
		try 
		{
			
			em.merge(pcsPackageEBean);
			em.flush();
			return new String[] { "success",pcsPackageEBean.getPackage_type_code()};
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
	* Date of Creation:		26-APR-2012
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
				.createQuery(" SELECT p "
						+ " FROM PCSPackageTypeEBean p "
						+ " ORDER BY p.package_type_code ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-APR-2012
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
		
		PCSPackageTypeEBean pcsPackageEBean = new PCSPackageTypeEBean();
		pcsPackageEBean = em.find(PCSPackageTypeEBean.class,(String) obj);
					
		return pcsPackageEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		26-APR-2012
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
				.createQuery(" SELECT p FROM PCSPackageTypeEBean p "
						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
						+ " ORDER BY p.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			duplicatePK
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the PK is already present in DataBase
	*
	********************************************************************/
	@Override
	public Boolean duplicatePK(Object obj) 
	{
		PCSPackageTypeEBean pcsPackageEBean = (PCSPackageTypeEBean) obj;
		String pkVal = pcsPackageEBean.getPackage_type_code();
		
		Query query = em
				.createQuery(" SELECT p FROM PCSPackageTypeEBean p "
						+ " WHERE p.package_type_code=?1 ");
		query.setParameter(1, pcsPackageEBean.getPackage_type_code());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		int sizeOfResult = resultList.size();
		
		if(resultList.size() > 0)
			return true;
		else			
			return false;
	}
}
