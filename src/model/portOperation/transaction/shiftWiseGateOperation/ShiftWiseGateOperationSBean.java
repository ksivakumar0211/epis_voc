package model.portOperation.transaction.shiftWiseGateOperation;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.calinf.CALINFHeaderEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ShiftWiseGateOperationSBean
 */
@Stateless
public class ShiftWiseGateOperationSBean implements ShiftWiseGateOperationSBeanRemote, ShiftWiseGateOperationSBeanLocal {

    /**
     * Default constructor. 
     */
    public ShiftWiseGateOperationSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @PersistenceContext 	
	EntityManager em;
	

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ShiftWiseGateOperationEBean shiftWiseEBean = (ShiftWiseGateOperationEBean) obj;
				
		try {
			String gate_op_id = ModelUtil.getMaxValPK("PO_T_GATE_OPERATION","GATE_OPERATION_ID","GO/",10);
			
			shiftWiseEBean.setGate_operation_id(gate_op_id);
			//shiftWiseEBean.setActive_flag("Y");
			
			em.persist(shiftWiseEBean);
			em.flush();
			return new String[] { "success", gate_op_id};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		ShiftWiseGateOperationEBean shiftWiseEBean = (ShiftWiseGateOperationEBean) obj;
		
		try {
			em.merge(shiftWiseEBean);
			em.flush();
			return new String[] { "success", shiftWiseEBean.getGate_operation_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		27-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		//String[] arr = (String[]) obj;
		ShiftWiseGateOperationEBean exempEBean = new ShiftWiseGateOperationEBean();
		try {
			exempEBean = em.find(ShiftWiseGateOperationEBean.class, (String) obj);
			em.remove(exempEBean);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
		return null;

	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		String[] ob = (String[])obj;
		
		String user = (String)ob[0];
		
		Query query = em
				.createQuery(" SELECT s FROM ShiftWiseGateOperationEBean s "
						//+ " WHERE c.del_flag =?1 " 
						+ " WHERE s.created_by=?2 "
						+ " ORDER BY s.created_on DESC ");				

		
		query.setParameter(2, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ShiftWiseGateOperationEBean shiftWiseEBean = new ShiftWiseGateOperationEBean();
		shiftWiseEBean = em.find(ShiftWiseGateOperationEBean.class,(String) obj);
					
		return shiftWiseEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-SEP-2012
	* Author Name:			Prosenjit Dutta.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT s FROM ShiftWiseGateOperationEBean s "
						+ " WHERE s.created_by=?1 and s.created_on >=?2 "
						+ " ORDER BY s.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		28-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
//		String exempDesc = (String)ob[0];
//		String exempFrmDt = (String)ob[1];
//		String exempToDt = (String)ob[2];
//		String exempPct = (String)ob[3];
//		String exempServ = (String)ob[4];
//		String delFlag = (String)ob[5];
//		
//		
		ob[0]  = "%" + (String)ob[0].toUpperCase() + "%";
		ob[1]  = "%" + (String)ob[1].toUpperCase() + "%";
		ob[2]  = "%" + (String)ob[2].toUpperCase() + "%";
		ob[3]  = "%" + (String)ob[3].toUpperCase() + "%";
		ob[4]  = "%" + (String)ob[4].toUpperCase() + "%";
		ob[5]  = "%" + (String)ob[5].toUpperCase() + "%";
		
		
		Query query = null;
		
		query = em
				.createQuery(" SELECT s.gate_operation_date, g.descript, s.gate_supervisor, s.gate_sentry, " +
						" c.shift_name, s.closure_flg, s.gate_operation_id "+
						" FROM ShiftWiseGateOperationEBean s,GateIDNameViewEBean g,CHLPShiftEBean c "+
						" WHERE s.gate_id = g.short_name AND s.shift = c.shift_id " +
						" AND UPPER(NVL(TO_CHAR(s.gate_operation_date,'dd-MM-yyyy'),' ')) LIKE ?1 "+ 
						" AND UPPER(NVL(g.descript,' ')) LIKE ?2 "+
						" AND UPPER(NVL(s.gate_supervisor,' ')) LIKE ?3 "+
						" AND UPPER(NVL(s.gate_sentry,' ')) LIKE ?4 " +
						" AND UPPER(NVL(c.shift_name,' ')) LIKE ?5 "+
						" AND UPPER(NVL(DECODE(s.closure_flg,'O','Open','C','Close'),' ')) LIKE ?6 "+	
						" ORDER BY s.created_on DESC ");
		
						
			query.setParameter(1, ob[0]);
			query.setParameter(2, ob[1]);
			query.setParameter(3, ob[2]);
			query.setParameter(4, ob[3]);
			query.setParameter(5, ob[4]);
			query.setParameter(6, ob[5]);
			
										
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList = new ArrayList<Object>();
		for(int i=0; i<resultList.size(); i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			ShiftWiseGateOperationEBean shiftWiseGateEBean = new ShiftWiseGateOperationEBean();
			
			shiftWiseGateEBean.setGate_operation_date_s(ModelUtil.dateYYYYToString((Date)result[0]));
			shiftWiseGateEBean.setGate_id_name(result[1].toString());
			shiftWiseGateEBean.setGate_supervisor(result[2].toString());
			shiftWiseGateEBean.setGate_sentry(result[3].toString());
			
			shiftWiseGateEBean.setShift_name(result[4].toString());						
			shiftWiseGateEBean.setClosure_flg(result[5].toString());
			
			shiftWiseGateEBean.setGate_operation_id(result[6].toString());
			
			/*if(shiftWiseGateEBean.getStatus_flag().equalsIgnoreCase("D"))
				shiftWiseGateEBean.setStatusDesc("Draft");
			else if(shiftWiseGateEBean.getStatus_flag().equalsIgnoreCase("S"))
				shiftWiseGateEBean.setStatusDesc("Submit");*/

			newList.add(shiftWiseGateEBean);
		}
		
		return newList;
		
   		}


	@Override
	public Object populateGateID(Object obj) {
		
		Query query = em.createQuery("SELECT g FROM GateIDNameViewEBean g");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	@Override
	public Object populateShift(Object obj) {
		
		Query query = em.createQuery("SELECT c FROM CHLPShiftEBean c");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

}
