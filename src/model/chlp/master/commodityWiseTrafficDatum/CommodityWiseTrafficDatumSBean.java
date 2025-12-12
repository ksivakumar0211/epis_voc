package model.chlp.master.commodityWiseTrafficDatum;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CommodityWiseTrafficDatumSBean
 */
@Stateless
public class CommodityWiseTrafficDatumSBean implements CommodityWiseTrafficDatumSBeanRemote, CommodityWiseTrafficDatumSBeanLocal {

	@PersistenceContext
	EntityManager em;

	
	/**
     * Default constructor. 
     */
    public CommodityWiseTrafficDatumSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CommodityWiseTrafficDatumEBean eBean = 	new CommodityWiseTrafficDatumEBean();
		eBean = em.find(CommodityWiseTrafficDatumEBean.class, (String) obj);
		return eBean;
	}
    
    /*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/                
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em.createQuery(" SELECT c FROM CommodityWiseTrafficDatumEBean c "
				+ " WHERE c.created_by=?1 and c.created_on >=?2 "
				+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			populateManCargoTypeLookup
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/		
	@Override
	public Object populateManCargoTypeLookup() {
		// TODO Auto-generated method stub
		Query query = em.createQuery(" SELECT c FROM CargoEBean c ORDER BY c.cargo_cd_desc ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
        		
		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		CommodityWiseTrafficDatumEBean trafficBean = (CommodityWiseTrafficDatumEBean) obj;
		//Query query = null;
		
		try {
			/*query = em.createQuery(" SELECT c FROM CommodityWiseTrafficDatumEBean c "
					+ " WHERE c.name_of_commodity=?1 and c.act_deact_flag =?2 ");
			query.setParameter(1, eBean.getName_of_commodity());
			query.setParameter(2, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", eBean.getName_of_commodity()};
			}*/

			String commodityId = ModelUtil.getMaxValPK("CHLP_M_CARGO_TRAFFIC_DATUM","COMMODITY_ID", "CM/", 10);
			
			trafficBean.setCommodity_id(commodityId);
			trafficBean.setAct_deact_flag("N");
			
			em.persist(trafficBean);
			em.flush();

			return new String[] { "success", trafficBean.getCommodity_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/			
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CommodityWiseTrafficDatumEBean trafficBean = (CommodityWiseTrafficDatumEBean) obj;
		try {
			  em.merge(trafficBean);
			  em.flush();
			  
			  return new String[] { "success",trafficBean.getCommodity_id()}; 
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}		
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-Sep-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/		
	
	/** Query modified on 13.06.2013 by prosenjit,as instructed by Subhabrata da. **/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		/*Query query = em
				.createQuery(" SELECT c FROM CommodityWiseTrafficDatumEBean c ");
					//	+ " WHERE c.act_deact_flag =?1 " 
						//+ " ORDER BY c.name_of_commodity ");*/
		//query.setParameter(1, "N");
		
		/** query modified on 12.06.2013 **/
		Query query = em
				.createNativeQuery(" select commodity_id, "+
					" (select CARGO_CD_DESC from vs_m_cargomst where cargo_cd=a.cargo_cd) cargo, DATUM, "+
					" chlp_gang_wise_incentive.get_traffic_incentive_slab(CARGO_CD,OPERATION_TYPE,1,1) slab1, "+
					" chlp_gang_wise_incentive.get_traffic_incentive_slab(CARGO_CD,OPERATION_TYPE,1,2) slab2, "+
					" chlp_gang_wise_incentive.get_traffic_incentive_slab(CARGO_CD,OPERATION_TYPE,1,3) slab3, "+
					" a.operation_type, a.act_deact_flag from CHLP_M_CARGO_TRAFFIC_DATUM a ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
		
		ArrayList<Object> newList = new ArrayList<Object>();
		for(int i=0; i<resultList.size();i++){
			
			Object[] result = (Object[])resultList.get(i);
			CommodityWiseTrafficDatumEBean eBean = new CommodityWiseTrafficDatumEBean();
			
			eBean.setCommodity_id(result[0].toString());
			
			if(result[1]!=null)
				eBean.setCargoDesc(result[1].toString());
			if(result[2]!=null)
				eBean.setDatum(result[2].toString());
			
			if(result[3]!=null)
				eBean.setSlab1(result[3].toString());			
			if(result[4]!=null)
				eBean.setSlab2(result[4].toString());
			if(result[5]!=null)
				eBean.setSlab3(result[5].toString());
			
			if(result[6]!=null)
				eBean.setOperation_type(result[6].toString());
			
			if(result[7]!=null)
				eBean.setAct_deact_flag(result[7].toString());
			
			if(eBean.getOperation_type().equalsIgnoreCase("S"))
				eBean.setOperationTypeDesc("Sling");
			else if(eBean.getOperation_type().equalsIgnoreCase("G"))
				eBean.setOperationTypeDesc("Grab");
			else if(eBean.getOperation_type().equalsIgnoreCase("B"))
				eBean.setOperationTypeDesc("Bulk");
			
			if(eBean.getAct_deact_flag().equalsIgnoreCase("Y"))
				eBean.setActDeactFlagDesc("No");
			else if(eBean.getAct_deact_flag().equalsIgnoreCase("N"))
				eBean.setActDeactFlagDesc("Yes");
			
			newList.add(eBean);
		}
		
		
		return newList;
	}

	

}
