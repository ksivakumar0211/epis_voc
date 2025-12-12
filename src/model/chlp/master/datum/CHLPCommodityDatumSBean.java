/*********************************************************************
*
* File Name:				CHLPCommodityDatumSBean.java
* Date of Creation:		    28-JUN-2012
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
package model.chlp.master.datum;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.master.cargomanscale.CHLPCargoManningScaleHeaderEBean;
import model.util.ModelUtil;


/**
 * Session Bean implementation class CHLPCommodityDatumSBean
 */
@Stateless
public class CHLPCommodityDatumSBean implements CHLPCommodityDatumSBeanRemote, CHLPCommodityDatumSBeanLocal {

	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public CHLPCommodityDatumSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		28-JUN-2012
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

		Query query = em.createQuery(" SELECT c FROM CHLPCommodityDatumEBean c "
				+ " WHERE c.created_by=?1 and c.created_on >=?2 "
				+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			populateManCargoTypeLookup
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/		
	@Override
	public Object populateManCargoTypeLookup() {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT cargo FROM CargoEBean cargo where cargo.del_flag <> 'Y' ORDER BY cargo_cd_desc ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
        		
		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPCommodityDatumEBean eBean = (CHLPCommodityDatumEBean) obj;
		Query query = null;
		try {
			query = em.createQuery(" SELECT c FROM CHLPCommodityDatumEBean c "
					+ " WHERE c.name_of_commodity=?1 and c.act_deact_flag =?2 ");
			query.setParameter(1, eBean.getName_of_commodity());
			query.setParameter(2, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", eBean.getName_of_commodity()};
			}

			String commodityId = ModelUtil.getMaxValPK("CHLP_M_CARGO_MANSCALE_DATUM",
					"COMMODITY_ID", "CM/", 10);
			
			eBean.setCommodity_id(commodityId);
			eBean.setAct_deact_flag("N");
			em.persist(eBean);
			em.flush();

			return new String[] { "success", eBean.getName_of_commodity()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/			
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPCommodityDatumEBean eBean = (CHLPCommodityDatumEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getName_of_commodity()}; 
			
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
	* Date of Creation:		28-JUN-2012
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
				.createQuery(" SELECT c FROM CHLPCommodityDatumEBean c "
					//	+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.name_of_commodity ");
		
		//query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<CHLPCommodityDatumEBean> resultList = (ArrayList<CHLPCommodityDatumEBean>) query.getResultList();		
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		28-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPCommodityDatumEBean eBean = 	new CHLPCommodityDatumEBean();
		eBean = em.find(CHLPCommodityDatumEBean.class, (String) obj);
		return eBean;
	}

}
