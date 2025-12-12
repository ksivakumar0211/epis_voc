/*********************************************************************
*
* File Name:				OffBatchListSBean.java
* Date of Creation:		    23-JUL-2013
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

package model.chlp.master.offBatchList;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.NotSupportedException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.util.ModelUtil;

/**
 * Session Bean implementation class OffBatchListSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class OffBatchListSBean implements OffBatchListSBeanRemote, OffBatchListSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public OffBatchListSBean() {
        // TODO Auto-generated constructor stub
    }

    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] ob = (Object[])obj;
		try {
			userTransaction.begin();
			try {
				for (int ctr = 0; ctr < ob.length; ctr++) em.merge((OffBatchListSTEBean)ob[ctr]);
				
				em.flush();
				userTransaction.commit();
				
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;			
				cs = conn.prepareCall("{call CHLP_OFF_BATCH_LIST_GEN.OFF_BAT_LIST_SET(?)}");				
				cs.setString(1, ((OffBatchListSTEBean)ob[0]).getId().getDesignation_id());
				cs.execute();
				
				cs.close();
				conn.close();
				
				return new String[] { "success",Integer.toString(ob.length)};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		23-JUL-2013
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
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			populateDesignationLookup
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateDesignationLookup(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createQuery(" SELECT d "
				+ " FROM CHLPDesignationVWEBean d "				
				+ " ORDER BY decode(d.short_desg,'OBS',1,'TC',2,'MAI',3,'WM',4,'SM',5,'MAZ',6,7) ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
			.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateBatchListGrid
	* Date of Creation:		23-JUL-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateBatchListGrid(Object obj) {
		// TODO Auto-generated method stub

		try {
			userTransaction.begin();
			try {
				
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;			
				cs = conn.prepareCall("{call CHLP_OFF_BATCH_LIST_GEN.OFF_BAT_LIST_GET(?)}");				
				cs.setString(1, obj.toString());
				cs.execute();
				cs.close();
				conn.close();
				
				Query query = em
						.createQuery(" SELECT bl "
							+ " FROM OffBatchListSTEBean bl "
							+ " WHERE bl.id.designation_id = ?1"
							);
					query.setParameter(1, obj.toString());
					
					@SuppressWarnings("unchecked")
					ArrayList<Object> resultList = (ArrayList<Object>) query
						.getResultList();
					userTransaction.commit();
					return resultList;		
					
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new ArrayList<Object>();
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new ArrayList<Object>();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new ArrayList<Object>();
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new ArrayList<Object>();
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new ArrayList<Object>();
		}
		
	}


	@Override
	public Object populateEmployeeStatus(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createNativeQuery(" select ROLL_NO,EMPLOYEE_NAME,case when RECORD_STATUS = 'I' then "
				+ " 'New Joining As '||initcap(DESIGNATION_NAME) "
				+ " else  "
				+ " 'Promoted To '||initcap(DESIGNATION_NAME)  "
				+ " end status  "
				+ " from CHLP_M_EMPLOYEE a,CHLP_M_DESIGNATION b  " 
				+ " where a.RECORD_STATUS IN ('I','U')  "
				+ " and a.DESIGNATION_ID = b.DESIGNATION_ID  "
				+ " and a.DESIGNATION_ID = :p_DESIGNATION_ID  "
				);
		
		query.setParameter("p_DESIGNATION_ID", obj.toString());
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
			.getResultList();

		return resultList;
		
	}
}
