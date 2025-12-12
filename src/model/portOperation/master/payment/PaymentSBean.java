package model.portOperation.master.payment;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class PaymentSBean
 */
@Stateless
public class PaymentSBean implements PaymentSBeanRemote, PaymentSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;	
	
	
    public PaymentSBean() {
        // TODO Auto-generated constructor stub
    }
    
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		PaymentEBean payEBean = (PaymentEBean) obj;
				
		try {
			String charge_id = ModelUtil.getMaxValPK("PO_T_PAYMENT_HEAD","CHRGE_ID","CHR/",10);
			
			payEBean.setChrge_id(charge_id);
			payEBean.setDel_flag("Y");
			
			em.persist(payEBean);
			em.flush();
			return new String[] { "success",payEBean.getChrge_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		PaymentEBean payEBean = (PaymentEBean) obj;
		
		try {
			em.merge(payEBean);
			em.flush();
			return new String[] { "success",payEBean.getChrge_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		//String[] arr = (String[]) obj;
		PaymentEBean payEBean = new PaymentEBean();
		try {
			payEBean = em.find(PaymentEBean.class, (String) obj);
			em.remove(payEBean);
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
	* Date of Creation:		11-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

//		String[] ob = (String[])obj;
//		//String ob = (String)obj;
//		
//		String user = (String)ob[0];
//		
//		Query query = em
//				.createQuery(" SELECT p FROM PaymentEBean p "
//						//+ " WHERE c.del_flag =?1 " 
//						+ " WHERE p.created_by=?1 "
//						+ " ORDER BY p.created_on DESC ");				
//
//		
////		query.setParameter(1, "N");
//		query.setParameter(1, user);
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		11-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		PaymentEBean payEBean = new PaymentEBean();
		payEBean = em.find(PaymentEBean.class,(String) obj);
					
		return payEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		11-JUN-2012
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
				.createQuery(" SELECT p FROM PaymentEBean p "
						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
						+ " ORDER BY p.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateServiceLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateServiceLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT s " +
					"FROM  ServiceEBean s");
						//"WHERE s.service_cd=?1 order by s.service_desc ");
		
		//query.setParameter(1, "8025");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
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
		
		/*
		 * 
		String user = (String)str[0];
		String zone = (String)str[2];
		
		 */
		
		String chrgDesc = (String)ob[0];
		String chrgBase = (String)ob[1];
		String chrgPrct = (String)ob[2];
		String upperLmt = (String)ob[3];
		String lowerLmt = (String)ob[4];
		String effectFrmDt = (String)ob[5];
		String effectToDt = (String)ob[6];
		String servDesc = (String)ob[7];
		String glAcnt = (String)ob[8];
		String fiscalYr = (String)ob[9];
		String costCntr = (String)ob[10];
		String compCd = (String)ob[11];
		String delFlag = (String)ob[12];
		
		
		chrgDesc  = "%" + (String)ob[0].toUpperCase() + "%";
		chrgBase  = "%" + (String)ob[1] + "%";
		chrgPrct  = "%" + (String)ob[2] + "%";
		upperLmt  = "%" + (String)ob[3] + "%";
		lowerLmt  = "%" + (String)ob[4] + "%";
		effectFrmDt  = "%" + (String)ob[5].toUpperCase() + "%";
		effectToDt  = "%" + (String)ob[6].toUpperCase() + "%";
		servDesc  = "%" + (String)ob[7].toUpperCase() + "%";
		glAcnt  = "%" + (String)ob[8].toUpperCase() + "%";
		fiscalYr  = "%" + (String)ob[9].toUpperCase() + "%";
		costCntr  = "%" + (String)ob[10].toUpperCase() + "%";
		compCd  = "%" + (String)ob[11].toUpperCase() + "%";
		delFlag  = "%" + (String)ob[12].toUpperCase() + "%";
		
				
		Query query = em
				.createQuery(" SELECT p FROM PaymentEBean p "+
						//+ " WHERE c.del_flag =?1 " 
						//+ " WHERE p.created_by=?1 "
						" WHERE UPPER(NVL(p.chrge_desc,' ')) LIKE ?1 "+
						" AND NVL(p.chrge_base,'-9999') LIKE ?2 "+	
						" AND NVL(p.chrge_percent,'-9999') LIKE ?3 "+	
						 " AND NVL(p.upper_limit,'-9999') LIKE ?4 "+	
						 " AND NVL(p.lower_limit,'-9999') LIKE ?5 "+ 
						 	//" AND UPPER(e.del_flag) LIKE ?5 "+	
						 " AND UPPER(NVL(TO_CHAR(p.effect_from_dt,'dd-MM-yyyy'),' ')) LIKE ?6"+
						 " AND UPPER(NVL(TO_CHAR(p.effect_to_dt,'dd-MM-yyyy'),' ')) LIKE ?7"+
						 " AND UPPER(NVL(p.service_desc,' ')) LIKE ?8 "+
						" AND UPPER(NVL(p.gl_account,' ')) LIKE ?9 "+	
						" AND UPPER(NVL(p.fiscal_year,' ')) LIKE ?10 "+	
						" AND UPPER(NVL(p.cost_center,' ')) LIKE ?11 "+	
						" AND UPPER(NVL(p.company_code,' ')) LIKE ?12 "+ 
							 //" AND UPPER(e.del_flag) LIKE ?5 "+
						" AND UPPER(NVL(DECODE(p.del_flag,'N','Yes','Y','No'),' ')) LIKE ?13 "+							
						" ORDER BY p.created_on DESC ");		
		
						
			query.setParameter(1, chrgDesc);
			query.setParameter(2, chrgBase);
			query.setParameter(3, chrgPrct);
			query.setParameter(4, upperLmt);
			query.setParameter(5, lowerLmt);
			query.setParameter(6, effectFrmDt);
			query.setParameter(7, effectToDt);
			query.setParameter(8, servDesc);
			query.setParameter(9, glAcnt);
			query.setParameter(10, fiscalYr);
			query.setParameter(11, costCntr);
			query.setParameter(12, compCd);
			query.setParameter(13, delFlag);
			
			
			//query.setParameter(7, delFlagDesc);
			
										
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
   		}


}
