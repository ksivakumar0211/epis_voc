/*********************************************************************
*
* File Name:				OwingRailwaySBean.java
* Date of Creation:		    21-JUN-2012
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

package model.railwayOperation.master.owingRailway;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class OwingRailwaySBean
 */
@Stateless
public class OwingRailwaySBean implements OwingRailwaySBeanRemote, OwingRailwaySBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public OwingRailwaySBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		22-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		OwingRailwayEBean owingRailwayEBean = (OwingRailwayEBean) obj;
				
		try {
//			String orCd = this.getAutoGenPK();
			
//			owingRailwayEBean.setOr_cd(orCd);
						
			em.persist(owingRailwayEBean);
			em.flush();
			return new String[] { "success",owingRailwayEBean.getOr_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		OwingRailwayEBean owingRailwayEBean = (OwingRailwayEBean) obj;
		
		try {
			em.merge(owingRailwayEBean);
			em.flush();
			return new String[] { "success",owingRailwayEBean.getOr_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		22-JUN-2011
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
	* Date of Creation:		21-JUN-2012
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
				.createQuery(" SELECT o " 
						+ " FROM OwingRailwayEBean o "					
					//	+ " WHERE o.created_by = ?1 "
						+ " ORDER BY o.or_cd DESC ");
		//query.setParameter(1, (String)obj);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		22-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		OwingRailwayEBean owingRailwayEBean = new OwingRailwayEBean();
		owingRailwayEBean = em.find(OwingRailwayEBean.class,(String) obj);
					
		return owingRailwayEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getAutoGenPK
	* Date of Creation:		22-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a max primary key
	*
	********************************************************************/	
	
	private String getAutoGenPK()
	{
		Query query = em
				.createQuery(" SELECT MAX(o.or_cd) " 
						+ " FROM OwingRailwayEBean o ");
		
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		String maxPk = "OR/1"; /* Default value; when no data in the Table. */
		if(resultList.get(0) != null)
		{
			maxPk = "OR/" + Integer.toString(Integer.parseInt(((String) resultList.get(0)).substring(3)) + 1);
		}
		
		return maxPk;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		22-JUN-2012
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
				.createQuery(" SELECT o " 
						+ " FROM OwingRailwayEBean o "
						+ " WHERE o.created_by=?1 " 
						+ " AND o.created_on >=?2 "
						+ " ORDER BY o.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			checkUniqueOrCd
	* Date of Creation:		22-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To check unique Owing Railway Code
	*
	********************************************************************/
	
	@Override
	public Object checkUniqueOrCd(Object ob) {
		
		String s="SELECT OwingRailway.or_cd FROM OwingRailwayEBean OwingRailway WHERE OwingRailway.or_cd=?1";
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		if(holder.size() > 0)
			return false;
		else
			return true;

	}
}// End of Class.
