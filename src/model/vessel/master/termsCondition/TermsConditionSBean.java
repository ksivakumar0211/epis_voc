/*********************************************************************
*
* File Name:				TermsConditionSBean.java
* Date of Creation:		    24-APR-2012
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


package model.vessel.master.termsCondition;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.master.detention.DetentionEBean;

/**
 * Session Bean implementation class TermsConditionSBean
 */
@Stateless
public class TermsConditionSBean implements TermsConditionSBeanRemote, TermsConditionSBeanLocal{

	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
	public TermsConditionSBean(){
		
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		TermsConditionEBean termsCondtEBean = (TermsConditionEBean) obj;
				
		try {
			String termsCondtCode = ModelUtil.getMaxValPK("VS_M_TERMS_CONDITION","TERMS_CONDT_CD","TAC/",10);
			
			termsCondtEBean.setTerms_condt_cd(termsCondtCode);
			termsCondtEBean.setDel_flag("N");
			
			em.persist(termsCondtEBean);
			em.flush();
			return new String[] { "success",termsCondtEBean.getTerms_condt_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		TermsConditionEBean termsCondtEBean = (TermsConditionEBean)obj;
		
		try {
			em.merge(termsCondtEBean);
			em.flush();
			return new String[] { "success",termsCondtEBean.getTerms_condt_cd()};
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
	* Date of Creation:		28-MAY-2012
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
				.createQuery(" SELECT d FROM TermsConditionEBean d "
						+ " ORDER BY d.terms_condt_cd ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		TermsConditionEBean termsConditionEBean = new TermsConditionEBean();
		termsConditionEBean = em.find(TermsConditionEBean.class,(String) obj);
					
		return termsConditionEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		28-MAY-2012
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
				.createQuery(" SELECT d FROM TermsConditionEBean d "
						+ " WHERE d.created_by=?1 and d.created_on >=?2 "
						+ " ORDER BY d.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookUpServiceType(Object obj) {
		
		Query query = em.createQuery("SELECT s FROM ServiceTypeEBean s WHERE s.del_flag='N' ORDER BY s.service_type_desc ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object lookUpVesselType(Object obj) {
		
		Query query = em.createQuery("SELECT v FROM VesselTypeEBean v WHERE v.del_flag='N' ORDER BY v.vsl_type_name ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
}
