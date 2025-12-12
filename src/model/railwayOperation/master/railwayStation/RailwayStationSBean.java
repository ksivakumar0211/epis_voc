/*********************************************************************
*
* File Name:				RailwayStationSBean.java
* Date of Creation:		    10-JUL-2012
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

package model.railwayOperation.master.railwayStation;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.railwayOperation.master.sideType.SideTypeEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class RailwayStationSBean
 */
@Stateless
public class RailwayStationSBean implements RailwayStationSBeanRemote, RailwayStationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public RailwayStationSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		10-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		RailwayStationEBean railwayStationEBean = (RailwayStationEBean) obj;
				
		try {
//			String stncd = this.getAutoGenPK();
			String stncd = ModelUtil.getMaxValPK("RO_M_STATION","STN_CD","STN/",5);
			railwayStationEBean.setStn_cd(stncd);
			railwayStationEBean.setDel_flag("N");
						
			em.persist(railwayStationEBean);
			em.flush();
			return new String[] { "success",railwayStationEBean.getStn_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}


	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		10-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		RailwayStationEBean railwayStationEBean = (RailwayStationEBean) obj;
		
		try {
			em.merge(railwayStationEBean);
			em.flush();
			return new String[] { "success",railwayStationEBean.getStn_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		10-JUL-2011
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
	* Date of Creation:		10-JUL-2012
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
						+ " FROM RailwayStationEBean r "						
					//	+ " WHERE r.created_by = ?1 "
						+ " ORDER BY r.man_stn_cd DESC ");
	//	query.setParameter(1, (String)obj);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		10-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		RailwayStationEBean railwayStationEBean = new RailwayStationEBean();
		railwayStationEBean = em.find(RailwayStationEBean.class,(String) obj);
					
		return railwayStationEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getAutoGenPK
	* Date of Creation:		10-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a max primary key
	*
	********************************************************************/	
	
	private String getAutoGenPK()
	{
//		Query query = em
//				.createQuery(" SELECT MAX(r.stn_cd) " 
//						+ " FROM RailwayStationEBean r ");
//
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		String maxPk = "STN/1"; /* Default value; when no data in the Table. */
//		if(resultList.get(0) != null)
//		{
//			maxPk = "STN/" + Integer.toString(Integer.parseInt(((String) resultList.get(0)).substring(4)) + 1);
//		}
//		
//		return maxPk;
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		10-JUL-2012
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
						+ " FROM RailwayStationEBean r "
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
	

	/*********************************************************************
	*
	* Method Name:			lookupZone
	* Date of Creation:		12-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupZone(Object obj) {
		
		Query query = em.createQuery("SELECT s FROM OwingRailwayEBean s WHERE s.or_cd<>'NULL' ORDER BY s.or_desc ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
}// End of Class.
