package model.portOperation.transaction.ipaTarget;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.permitApplication.PermitApplicationEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class IPATargetSBean
 */
@Stateless
public class IPATargetSBean implements IPATargetSBeanRemote, IPATargetSBeanLocal {

    /**
     * Default constructor. 
     */
    public IPATargetSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @PersistenceContext
	EntityManager em;	
	    	
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		IPATargetEBean ipaTargetEBean = (IPATargetEBean) obj;
				
		try {
			String target_id = ModelUtil.getMaxValPK("PO_T_MIN_TARG","TARGET_ID","IPA/",10);
//			String target_id=getAutoGenPK(obj);
			ipaTargetEBean.setTarget_id(target_id);
			
			em.persist(ipaTargetEBean);
			em.flush();
			return new String[] { "success",ipaTargetEBean.getTarget_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		IPATargetEBean ipaTargetEBean = (IPATargetEBean) obj;
		
		try {
			em.merge(ipaTargetEBean);
			em.flush();
			return new String[] { "success",ipaTargetEBean.getTarget_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {
		
		return null;

	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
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
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		IPATargetEBean ipaTargetEBean = new IPATargetEBean();
		ipaTargetEBean = em.find(IPATargetEBean.class,(String) obj);
					
		return ipaTargetEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		19-SEP-2012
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
				.createQuery(" SELECT i FROM IPATargetEBean i "
						+ " WHERE i.created_by=?1 and i.created_on >=?2 "
						+ " ORDER BY i.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}    	    	
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		19-SEP-2012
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
		
		Query query = null;
		
		query = em
				.createQuery(" SELECT i FROM IPATargetEBean i "+    						
						" WHERE UPPER(NVL(i.target_year,' ')) LIKE ?1 "+
//						" AND UPPER(NVL(TO_CHAR(i.target_frm_dt,'dd-MM-yyyy'),' ')) LIKE ?2 "+
//						" AND UPPER(NVL(TO_CHAR(i.target_to_dt,'dd-MM-yyyy'),' ')) LIKE ?3 "+
						" AND UPPER(NVL(i.target_month,' ')) LIKE ?2 "+	
						 " AND UPPER(NVL(i.cargo_type_cd,' ')) LIKE ?3 "+	
						 " AND UPPER(NVL(i.quantity,'-99999')) LIKE ?4 "+ 
						 //" AND UPPER(NVL(DECODE(c.del_flag,'N','Yes','Y','No'),' ')) LIKE ?5 "+	
						 " ORDER BY i.created_on DESC ");
		
						
			query.setParameter(1, ob[0]);
			query.setParameter(2, ob[1]);
			query.setParameter(3, ob[2]);
			query.setParameter(4, ob[3]);
//			query.setParameter(5, ob[4]);
//			query.setParameter(6, ob[5]);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	
		
   		}
   	
   	/*********************************************************************
	*
	* Method Name:			checkForDuplicateCompositePK
	* Date of Creation:		25-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Boolean checkForDuplicateCompositePK(Object obj) 
	{
		IPATargetEBean ipaTargetEBean = (IPATargetEBean)obj;
		
		String targetYear = ipaTargetEBean.getTarget_year();
		String targetMonth = ipaTargetEBean.getTarget_month();
		String cargoType = ipaTargetEBean.getCargo_type_cd();
		
		Query query = em
				.createQuery(" SELECT p FROM IPATargetEBean p "
						+ " WHERE p.target_year=?1 "
						+ " AND p.target_month=?2 "
						+ " AND p.cargo_type_cd=?3 ");
		
		query.setParameter(1, targetYear);
		query.setParameter(2, targetMonth);
		query.setParameter(3, cargoType);
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult > 0)
			return true;
		else 
			return false;
	}
   	/*********************************************************************
	*
	* Method Name:			lookupCargoType
	* Date of Creation:		25-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/
	
	@Override
	public Object lookupCargoType(Object obj) {
		
		Query query = em.createQuery("SELECT c FROM POScargoTypeEBean c WHERE NVL(c.del_flag,'N')='N' ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	
}
