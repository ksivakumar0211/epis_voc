/*********************************************************************
*
* File Name:				HazardousChargesSBean.java
* Date of Creation:		    27-SEP-2012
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

package model.containerOperations.master.hazardousCharges;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.containerOperations.master.handlingCharges.HandlingChargesEBean;
import model.containerOperations.master.rentalCharges.RentalChargesEBean;
import model.railwayOperation.master.wagonGroup.WagonGroupEBean;

/**
 * Session Bean implementation class HazardousChargesSBean
 */
@Stateless
public class HazardousChargesSBean implements HazardousChargesSBeanRemote, HazardousChargesSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public HazardousChargesSBean() {
        // TODO Auto-generated constructor stub
    }

    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		27-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
	@Override
   	public Object add(Object obj) {
		
		HazardousChargesEBean hazardEBean = (HazardousChargesEBean) obj;
   		String pk=hazardEBean.getHazardous_id();		
   		try {
   			em.persist(hazardEBean);
   			em.flush();
   			return new String[] { "success", "..."};
   		} catch (Exception e) {
   			
   		
   			
   			String msg=e.getMessage().toString();
   			if(msg.contains("ConstraintViolationException"))
   				return new String[] { "err","Record "+pk+" Already Exist" };
   				
    			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		27-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
		HazardousChargesEBean hazardEBean = (HazardousChargesEBean) obj;
   		
   		try {
   			em.merge(hazardEBean);
   			em.flush();
   			return new String[] { "success", "?"};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		try {
   			String pk = (String)obj;
   			HazardousChargesEBean hazardEBean = em.find(HazardousChargesEBean.class, pk);
			if(hazardEBean != null)
			{
			    em.remove(hazardEBean);
				return new String[] { "success"};
			}
			return new String[] { "unsuccess"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;

   	}
   		
   
	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		27-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
 
   		Query query = em
   				.createQuery(" SELECT p FROM HazardousChargesEBean p "
   	 						+ "order by p.hazardous_id"
   						);
   		
     		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		27-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   		
   		HazardousChargesEBean hazardEBean = new HazardousChargesEBean();
   		hazardEBean = em.find(HazardousChargesEBean.class,(String) obj);
   					
   		return hazardEBean;
   	}

 	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		27-SEP-2012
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
				.createQuery(" SELECT c FROM HazardousChargesEBean c "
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
