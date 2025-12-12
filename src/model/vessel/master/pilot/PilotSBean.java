package model.vessel.master.pilot;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
/**
 * Session Bean implementation class PilotSBean
 */
@Stateless
public class PilotSBean implements PilotSBeanRemote, PilotSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public PilotSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		PilotEBean pilotEBean = (PilotEBean) obj;
   				
   		try {
   			String pilotCode = ModelUtil.getMaxValPK("VS_M_PILOT","PILOT_CD","",4);
   			
   			pilotEBean.setPilot_cd(pilotCode);
   			pilotEBean.setDel_flag("N");
   			
   			em.persist(pilotEBean);
   			em.flush();
   			return new String[] { "success",pilotEBean.getPilot_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		PilotEBean pilotEBean = (PilotEBean) obj;
   		
   		try {
   			em.merge(pilotEBean);
   			em.flush();
   			return new String[] { "success",pilotEBean.getPilot_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		// TODO Auto-generated method stub
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-APR-2012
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
   				.createQuery(" SELECT p FROM PilotEBean p "
   			//			+ " WHERE p.del_flag =?1 " 
//   						+ " c.created_by=?2 "
   						+ " ORDER BY p.pilot_cd ");
   		
//   		query.setParameter(1, "N");
//   		query.setParameter(2, obj);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   		
   		PilotEBean pilotEBean = new PilotEBean();
   		pilotEBean = em.find(PilotEBean.class,(String) obj);
   					
   		return pilotEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		20-APR-2012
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
   				.createQuery(" SELECT p FROM PilotEBean p "
   						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
   						+ " ORDER BY p.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}

}
