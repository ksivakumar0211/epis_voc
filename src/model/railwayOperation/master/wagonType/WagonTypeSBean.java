/*********************************************************************
*
* File Name:				WagonTypeSBean.java
* Date of Creation:		    12-JUL-2012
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

package model.railwayOperation.master.wagonType;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class WagonTypeSBean
 */
@Stateless
public class WagonTypeSBean implements WagonTypeSBeanRemote, WagonTypeSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public WagonTypeSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		WagonTypeEBean wagonTypeEBean = (WagonTypeEBean) obj;
				
		try {
//			String wagontypecd = this.getAutoGenPK();
//			
//			wagonTypeEBean.setWagon_type_cd(wagontypecd);
			wagonTypeEBean.setDel_flag("N");
						
			em.persist(wagonTypeEBean);
			em.flush();
			return new String[] { "success",wagonTypeEBean.getWagon_type_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		WagonTypeEBean wagonTypeEBean = (WagonTypeEBean) obj;
		
		try {
			em.merge(wagonTypeEBean);
			em.flush();
			return new String[] { "success",wagonTypeEBean.getWagon_type_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		12-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase. (Not In Use)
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
	* Date of Creation:		12-JUL-2012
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
				.createQuery(" SELECT r " 
						+ " FROM WagonTypeEBean r "						
					//	+ " WHERE r.created_by = ?1 "
						+ " ORDER BY r.wagon_type_desc DESC ");
	//	query.setParameter(1, (String)obj);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		WagonTypeEBean wagonTypeEBean = new WagonTypeEBean();
		wagonTypeEBean = em.find(WagonTypeEBean.class,(String) obj);
					
		return wagonTypeEBean;
	}
	
//	/*********************************************************************
//	*
//	* Method Name:			getAutoGenPK
//	* Date of Creation:		12-JUL-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		Object
//	* Outputs:				Object
//	* Purpose:				To retrieve a max primary key
//	*
//	********************************************************************/	
//	
//	private String getAutoGenPK()
//	{
//		Query query = em
//				.createQuery(" SELECT MAX(r.wagon_type_cd) " 
//						+ " FROM WagonTypeEBean r ");
//		
//				
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		String maxPk = "WT/1"; /* Default value; when no data in the Table. */
//		if(resultList.get(0) != null)
//		{
//			maxPk = "WT/" + Integer.toString(Integer.parseInt(((String) resultList.get(0)).substring(3)) + 1);
//		}
//		
//		return maxPk;
//	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		12-JUL-2012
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
						+ " FROM WagonTypeEBean r "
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

	
public Boolean checkDupWagonTypeDesc(Object obj){
		
	WagonTypeEBean wTypeEBean = (WagonTypeEBean) obj;
				
		Query query = em
				.createQuery(" SELECT t FROM WagonTypeEBean t "+
						" WHERE t.wagon_type_desc = ?1 " );

		
		query.setParameter(1, wTypeEBean.getWagon_type_desc());

						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if(resultList.size() > 0)
			return true;
		else			
			return false;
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
public Boolean duplicatePK(Object obj){
	
	WagonTypeEBean wTypeEBean = (WagonTypeEBean) obj;
				
		Query query = em
				.createQuery(" SELECT t FROM WagonTypeEBean t "+
						" WHERE t.wagon_type_cd = ?1 " );

		
		query.setParameter(1, wTypeEBean.getWagon_type_cd());

						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if(resultList.size() > 0)
			return true;
		else			
			return false;
	}

//Priyanka Starts:for implementing wagon group lov//
	
	/*********************************************************************
	*
	* Method Name:			lookUpWagonGroup
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the PK is already present in DataBase
	*
	********************************************************************/
	
	@Override
	public Object lookUpWagonGroup(Object obj) {
		// TODO Auto-generated method stub
		String s="SELECT w FROM WagonGroupEBean w WHERE w.del_flag='N'";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}
//Priyanka Ends:for implementing wagon group lov//

}// End of Class.
