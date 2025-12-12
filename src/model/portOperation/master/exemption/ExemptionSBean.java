package model.portOperation.master.exemption;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
/**
 * Session Bean implementation class ExemptionSBean
 */
@Stateless
public class ExemptionSBean implements ExemptionSBeanRemote, ExemptionSBeanLocal {


	@PersistenceContext
	EntityManager em;	
	
	/**
     * Default constructor. 
     */
    public ExemptionSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ExemptionEBean exemptionEBean = (ExemptionEBean) obj;
				
		try {
			String exemp_cd = ModelUtil.getMaxValPK("PO_M_EXEMPTION","EXEMPTION_CODE","EXE/",10);
			
			exemptionEBean.setExemption_code(exemp_cd);
			exemptionEBean.setActive_flag("Y");
			// Duplicate Checking has been added by Prosenjit on 05.12.2012,as instructed by Subhabrata da.
			String duplicate = (String)checkFromDt(exemptionEBean);
			if(duplicate == null)
			{
				em.persist(exemptionEBean);
				em.flush();
				return new String[] { "success",exemptionEBean.getExemption_code()};
			}
			else
			{
				return new String[] { "err", " Duplicate Exemption Description." };
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		ExemptionEBean exemptionEBean = (ExemptionEBean) obj;
		
		try {			
				em.merge(exemptionEBean);
				em.flush();
				return new String[] { "success",exemptionEBean.getExemption_code()};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		//String[] arr = (String[]) obj;
		ExemptionEBean exempEBean = new ExemptionEBean();
		try {
			exempEBean = em.find(ExemptionEBean.class, (String) obj);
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
	* Date of Creation:		27-APR-2012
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
		//String ob = (String)obj;
		
		String user = (String)ob[0];
		
		Query query = em
				.createQuery(" SELECT c FROM ExemptionEBean c "
						//+ " WHERE c.del_flag =?1 " 
						+ " WHERE c.created_by=?2 "
						+ " ORDER BY c.created_on DESC ");				

		
//		query.setParameter(1, "N");
		query.setParameter(2, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
		//return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ExemptionEBean exemptionEBean = new ExemptionEBean();
		exemptionEBean = em.find(ExemptionEBean.class,(String) obj);
					
		return exemptionEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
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
				.createQuery(" SELECT c FROM ExemptionEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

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
		
		String exempDesc = (String)ob[0];
		String exempFrmDt = (String)ob[1];
		String exempToDt = (String)ob[2];
		String exempPct = (String)ob[3];
		String exempServ = (String)ob[4];
		String delFlag = (String)ob[5];
		
		
		exempDesc  = "%" + (String)ob[0].toUpperCase() + "%";
		exempFrmDt  = "%" + (String)ob[1].toUpperCase() + "%";
		exempToDt  = "%" + (String)ob[2].toUpperCase() + "%";
		exempPct  = "%" + (String)ob[3] + "%";
		exempServ  = "%" + (String)ob[4] + "%";
		delFlag  = "%" + (String)ob[5].toUpperCase() + "%";
		
		
		Query query = null;
		
		query = em
				.createQuery(" SELECT e FROM ExemptionEBean e "+
						//" WHERE c.created_by=?2 "+						
						" WHERE UPPER(NVL(e.exemp_desc,' ')) LIKE ?1 "+
						" AND UPPER(NVL(TO_CHAR(e.exemp_from_date,'dd-MM-yyyy'),' ')) LIKE ?2"+ 
						" AND UPPER(NVL(TO_CHAR(e.exemp_to_date,'dd-MM-yyyy'),' ')) LIKE ?3"+
						" AND NVL(e.exemp_pct,'-9999') LIKE ?4 "+	
						 " AND NVL(e.exemp_service_code,'-9999') LIKE ?5 "+ 
						 //" AND UPPER(e.del_flag) LIKE ?5 "+
						 " AND UPPER(NVL(DECODE(e.active_flag,'N','Yes','Y','No'),' ')) LIKE ?6 "+	
						 " ORDER BY e.created_on DESC ");
		
						
			query.setParameter(1, exempDesc);
			query.setParameter(2, exempFrmDt);
			query.setParameter(3, exempToDt);
			query.setParameter(4, exempPct);
			query.setParameter(5, exempServ);
			query.setParameter(6, delFlag);
			
			
			//query.setParameter(7, delFlagDesc);
			
										
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
   		}


	@Override
	public Object lookupService(Object obj) {
		
		Query query = em.createQuery("SELECT s FROM ServiceEBean s WHERE s.del_flag='N'");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	
	public Object checkFromDt(Object obj){
		
		ExemptionEBean exempEBean = (ExemptionEBean) obj;
		
		Query query = em
				.createQuery(" SELECT e FROM ExemptionEBean e WHERE e.exemp_desc = ?1 ");
		
		query.setParameter(1, exempEBean.getExemp_desc());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return "duplicate";
		else
			return null;
	}


}
