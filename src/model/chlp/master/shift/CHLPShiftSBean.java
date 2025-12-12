/*********************************************************************
*
* File Name:				CHLPShiftSBean.java
* Date of Creation:		    02-MAY-2012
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

package model.chlp.master.shift;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;


/**
 * Session Bean implementation class CHLPShiftSBean
 */
@Stateless
public class CHLPShiftSBean implements CHLPShiftSBeanRemote, CHLPShiftSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	
    /**
     * Default constructor. 
     */
    public CHLPShiftSBean() {
        // TODO Auto-generated constructor stub
    }
    
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		02-MAY-2012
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
				.createQuery(" SELECT c FROM CHLPShiftEBean c "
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
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPShiftEBean eBean = 	(CHLPShiftEBean) obj;
		try {
			  String shiftId = ModelUtil.getMaxValPK("chlp_m_shift","shift_id","",1);
			  eBean.setShift_id(shiftId);
			  eBean.setAct_deact_flag("N");
			  
			  em.persist(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getShift_id()};
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}		

	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPShiftEBean eBean = 	(CHLPShiftEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getShift_id()}; 
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}		

	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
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
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/				
	@Override
	public Object show(Object obj) {
		Query query = em
				.createQuery(" SELECT c FROM CHLPShiftEBean c "
					//	+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.shift_name ");
		
		//query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<CHLPShiftEBean> resultList = (ArrayList<CHLPShiftEBean>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/			
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPShiftEBean eBean = 	new CHLPShiftEBean();
		eBean = em.find(CHLPShiftEBean.class, (String) obj);
		return eBean;
	}

}
