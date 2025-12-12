/*********************************************************************
*
* File Name:				ReasonMasterSBean.java
* Date of Creation:		    30-APR-2012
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

package model.portOperation.master.reasonMaster;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class ReasonMasterSBean
 */
@Stateless
public class ReasonMasterSBean implements ReasonMasterSBeanRemote, ReasonMasterSBeanLocal 
{

	@PersistenceContext
	EntityManager em;
	/**
     * Default constructor. 
     */
    public ReasonMasterSBean() {
        // TODO Auto-generated constructor stub
    }
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		30-APR-2012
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
		
		ReasonMasterEBean reasonEBean = (ReasonMasterEBean) obj;
		
		try
		{			
			String reasonCode = ModelUtil.getMaxValPK("PO_M_REASON ","REASON_CD","RES/",10);
			reasonEBean.setReason_cd(reasonCode);
			reasonEBean.setDel_flag("N");
			//Duplicate Checking has been added by Prosenjit on 05.12.2012,as instructed by Subhabrata da.
			String duplicate = (String)checkFromDt(reasonEBean);
			if(duplicate == null )
			{
				em.persist(reasonEBean);
				em.flush();
				return new String[] { "success",reasonEBean.getReason_cd()};
			}
			else
			{
				return new String[] { "err", " Duplicate Reason Description." };
			}
			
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
	* Date of Creation:		30-APR-2012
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
		ReasonMasterEBean reasonEBean = (ReasonMasterEBean) obj;
		
		try {
				em.merge(reasonEBean);
				em.flush();
				return new String[] { "success",reasonEBean.getReason_cd()};
			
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
	* Date of Creation:		30-APR-2012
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
				.createQuery(" SELECT r "
						+ " FROM ReasonMasterEBean r "
						+ " ORDER BY r.reason_cd ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		30-APR-2012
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
		
		ReasonMasterEBean reasonEBean = new ReasonMasterEBean();
		reasonEBean = em.find(ReasonMasterEBean.class,(String) obj);
					
		return reasonEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		30-APR-2012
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
				.createQuery(" SELECT r FROM ReasonMasterEBean r "
						+ " WHERE r.created_by=?1 and r.created_on >=?2 "
						+ " ORDER BY r.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	public Object checkFromDt(Object obj){
		
		ReasonMasterEBean rsnEBean = (ReasonMasterEBean) obj;
		
		Query query = em
				.createQuery(" SELECT r FROM ReasonMasterEBean r WHERE r.reason_desc = ?1 ");
		
		query.setParameter(1, rsnEBean.getReason_desc());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return "duplicate";
		else
			return null;
		
	}

}

