/*********************************************************************
*
* File Name:				CHLPSpecialOperationSBean.java
* Date of Creation:		    08-JUN-2012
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

package model.chlp.master.spop;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CHLPSpecialOperationSBean
 */
@Stateless
public class CHLPSpecialOperationSBean implements CHLPSpecialOperationSBeanRemote, CHLPSpecialOperationSBeanLocal {

	@PersistenceContext
	EntityManager em;	

    /**
     * Default constructor. 
     */
    public CHLPSpecialOperationSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		08-JUN-2012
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

		Query query = em
				.createQuery(" SELECT c FROM CHLPSpecialOperationEBean c "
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
	* Method Name:			add
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPSpecialOperationEBean eBean = (CHLPSpecialOperationEBean) obj;
		Query query = null;
		try {
			query = em.createQuery(" SELECT c FROM CHLPSpecialOperationEBean c "
					+ " WHERE c.special_op_desc=?1 and c.act_deact_flag =?2 ");
			query.setParameter(1, eBean.getSpecial_op_desc());
			query.setParameter(2, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", eBean.getSpecial_op_desc() };
			}
			
			  String specialOperationId = ModelUtil.getMaxValPK("chlp_m_special_operation","special_op_id","SPOP/",10);
			  eBean.setSpecial_op_id(specialOperationId);
			  eBean.setAct_deact_flag("N");
			  
			  em.persist(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getSpecial_op_id()};
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPSpecialOperationEBean eBean = (CHLPSpecialOperationEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getSpecial_op_id()};
			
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
	* Date of Creation:		08-JUN-2012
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
				.createQuery(" SELECT c FROM CHLPSpecialOperationEBean c "
						//+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.special_op_desc ");
		
		//query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/		
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPSpecialOperationEBean eBean = new CHLPSpecialOperationEBean();
		eBean = em.find(CHLPSpecialOperationEBean.class, (String) obj);		
		return eBean;
	}

	
    /*********************************************************************
	*
	* Method Name:			populateRelieverLookup
	* Date of Creation:		31-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/			
	@Override
	public Object populateRelieverLookup() {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT rel FROM CHLPCombDesigViewEBean rel ORDER BY sl_no desc ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

}
