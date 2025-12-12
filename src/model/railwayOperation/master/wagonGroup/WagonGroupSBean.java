package model.railwayOperation.master.wagonGroup;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;





/**
 * Session Bean implementation class WagonGroupSBean
 */
@Stateless
public class WagonGroupSBean implements WagonGroupSBeanRemote, WagonGroupSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public WagonGroupSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		WagonGroupEBean wagonGroupEBean = (WagonGroupEBean) obj;
				
		try {
			
			wagonGroupEBean.setDel_flag("N");
			
			em.persist(wagonGroupEBean);
			em.flush();
			return new String[] { "success",wagonGroupEBean.getWagon_group()};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		WagonGroupEBean wagonGroupEBean = (WagonGroupEBean) obj;
		
		try {
			em.merge(wagonGroupEBean);
			em.flush();
			return new String[] { "success",wagonGroupEBean.getWagon_group()};
		}catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
		
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete records 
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
	* Date of Creation:		23-APR-2012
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
				.createQuery(" SELECT w FROM WagonGroupEBean w "
						+ " ORDER BY w.wagon_group ");
		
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
		
		WagonGroupEBean wagonGroupEBean = new WagonGroupEBean();
		wagonGroupEBean = em.find(WagonGroupEBean.class,(String) obj);
					
		return wagonGroupEBean;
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
				.createQuery(" SELECT w FROM WagonGroupEBean w "
						+ " WHERE w.created_by=?1 and w.created_on >=?2 "
						+ " ORDER BY w.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			chkDuplicateWagonGroup
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the PK is already present in DataBase
	*
	********************************************************************/
	@Override
		public Object chkDuplicateWagonGroup(Object ob) {	
		
		String s="SELECT w.wagon_group FROM WagonGroupEBean w WHERE w.wagon_group=?1";
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		if(holder.size() > 0)
			return false;
		else
			return true;

	}
	
	/*********************************************************************
	*
	* Method Name:			chkDuplicateWagonGroupDesc
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the PK is already present in DataBase
	*
	********************************************************************/
	@Override
		public Object chkDuplicateWagonGroupDesc(Object ob) {	
		
		String s="SELECT w.wagon_group_desc FROM WagonGroupEBean w WHERE w.wagon_group_desc=?1";
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		if(holder.size() > 0)
			return false;
		else
			return true;

	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }

}
    

