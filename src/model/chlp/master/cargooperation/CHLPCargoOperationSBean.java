/*********************************************************************
*
* File Name:				CHLPCargoOperationSBean.java
* Date of Creation:		    23-AUG-2012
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

package model.chlp.master.cargooperation;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CHLPCargoOperationSBean
 */
@Stateless
public class CHLPCargoOperationSBean implements CHLPCargoOperationSBeanRemote, CHLPCargoOperationSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	
    /**
     * Default constructor. 
     */
    public CHLPCargoOperationSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			populateCargoTypeLookup
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/	    
	@Override
	public Object populateCargoTypeLookup() {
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
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPCargoOperationEBean eBean = (CHLPCargoOperationEBean) obj;
		Query query = null;
		try {
			
			String dustIndicator=eBean.getDust_ind();
			if(dustIndicator.equalsIgnoreCase("true"))
				eBean.setDust_ind("Y");
			else
				eBean.setDust_ind("N");
			
			query = em.createQuery(" SELECT c FROM CHLPCargoOperationEBean c "
					+ " WHERE c.operation_desc=?1 and c.cargo_cd =?2 and c.dust_ind =?3 and c.act_deact_flag =?4 ");
			query.setParameter(1, eBean.getOperation_desc());
			query.setParameter(2, eBean.getCargo_cd());
			query.setParameter(3, eBean.getDust_ind());
			query.setParameter(4, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", eBean.getCargoDesc() + " : " + eBean.getOperation_desc() };
			}

			String operationCode = ModelUtil.getMaxValPK("CHLP_M_CARGO_OP_TYPE",
					"OPERATION_CD", "COP/", 10);
			
			eBean.setOperation_cd(operationCode);
			eBean.setAct_deact_flag("N");
			em.persist(eBean);
			em.flush();

			return new String[] { "success", eBean.getCargoDesc() + eBean.getOperation_desc() };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/			
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPCargoOperationEBean eBean = (CHLPCargoOperationEBean) obj;
		try {
          	   String dustIndicator=eBean.getDust_ind();
			   if(dustIndicator.equalsIgnoreCase("true"))
				  eBean.setDust_ind("Y");
			   else
				  eBean.setDust_ind("N");
			
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getCargoDesc() + eBean.getOperation_desc()};
			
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
	* Date of Creation:		23-AUG-2012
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
				.createQuery(" SELECT c FROM CHLPCargoOperationEBean c "
					//	+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.created_on asc ");
		
		//query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPCargoOperationEBean eBean = new CHLPCargoOperationEBean();
		eBean = em.find(CHLPCargoOperationEBean.class, (String) obj);
		return eBean;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		23-AUG-2012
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

		Query query = em.createQuery(" SELECT c FROM CHLPCargoOperationEBean c "
				+ " WHERE c.created_by=?1 and c.created_on >=?2 "
				+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

}
