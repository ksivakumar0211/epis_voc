package model.systemAdministration.transaction.accessControl;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.systemAdministration.master.user.UserEBean;

/**
 * Session Bean implementation class AccessControlSBean
 */
@Stateless
public class AccessControlSBean implements AccessControlSBeanRemote, AccessControlSBeanLocal {
	
	
	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public AccessControlSBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	/*********************************************************************
	//*
	//* Method Name:			lookupUSER
	//* Date of Creation:		07-DEC-2012
	//* Author Name:			Data Core India Pvt. Ltd.
	//* Inputs Params:		    Object
	//* Outputs:				Object
	//* Purpose:				To populate the lookup
	//*
	//********************************************************************/
	@Override
	public Object lookupUSER(Object ob) {
//		Object[] param=(Object[])ob;
//		String user_id=param[0].toString();
//		String userName=param[1].toString();
		String eql ="SELECT a"+
					" FROM UserEBean a" +
					" order by a.user_name ";
		Query query = em.createQuery(eql);
//		query.setParameter(1, user_id);
//		query.setParameter(2, userName);
		@SuppressWarnings("unchecked")
		ArrayList<UserEBean> holder= (ArrayList<UserEBean>) query.getResultList();
		return holder;
		
		
	}

    
    
    
    
    
    
}
