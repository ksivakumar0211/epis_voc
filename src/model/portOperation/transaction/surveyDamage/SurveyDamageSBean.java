package model.portOperation.transaction.surveyDamage;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class SurveyDamageSBean
 */
@Stateless
public class SurveyDamageSBean implements SurveyDamageSBeanRemote, SurveyDamageSBeanLocal {

    
	@PersistenceContext 	
	EntityManager em;
	
	
	/**
     * Default constructor. 
     */
    public SurveyDamageSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		SurveyDamageEBean headerEBean = new SurveyDamageEBean();
		//String[] pkValArry=(String[])obj;			
		headerEBean = em.find(SurveyDamageEBean.class,(String)obj);

		//ModelUtil.loadData(headerEBean.getVesselDetailLstEBean());			
				
		return headerEBean ;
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
				.createQuery(" SELECT c FROM SurveyDamageEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	   	   	 
		try {								       
			
			//userTransaction.begin();
			SurveyDamageEBean headerEBean = (SurveyDamageEBean) obj;		
			
			String licenseDocNo = ModelUtil.getMaxValPK("PO_T_SURVEY_DAMAGE_CRG","DAM_SURV_ID","DAM/",10);
//			String calinfDocNo = ModelUtil.getKeyGenXML("CALINF","10","0");
			headerEBean.setDam_surv_id(licenseDocNo);	
			//headerEBean.setIgm_date(ModelUtil.stringToDateTime(headerEBean.getIgm_date_s()));
			//headerEBean.setSb_date(ModelUtil.stringToDateTime(headerEBean.getSb_date_s()));
					       		       
		    
			/*@SuppressWarnings("rawtypes")
			ArrayList calinfApplicationList = (ArrayList)calinfHeaderEBean.getCalinfDetailEBean();
			
			//Records of Detail Tab will be inserted into DB
			if(calinfApplicationList != null){
				
				for(int i = 0; calinfApplicationList != null && i < calinfApplicationList.size();i++)
				{
					CALINFDetailEBean calinfDetailEBean = (CALINFDetailEBean)calinfApplicationList.get(i);
					String serialno = Integer.toString(i+1);
					calinfDetailEBean.setCalinf_dtl_srl_no(serialno);
					calinfDetailEBean.setCalinf_document_number(calinfHeaderEBean.getCalinf_document_number());
					calinfDetailEBean.setCalinf_amendment_number(calinfHeaderEBean.getCalinf_amendment_number());
					calinfDetailEBean.setCreated_by(calinfHeaderEBean.getCreated_by());
					calinfDetailEBean.setCreated_on(calinfHeaderEBean.getCreated_on());
					calinfDetailEBean.setRecord_type(calinfHeaderEBean.getRecord_type());								
					System.out.println("HEADER DOCUMENT NO. ======> "+calinfDetailEBean);		
				}
			
			}*/
			
			em.persist(headerEBean);
			em.flush();
			//userTransaction.commit();
			
			return new String[] { "success",headerEBean.getDam_surv_id() };
			
		} catch (Exception e) {	
			
			e.printStackTrace();
			return new String[]{"Error",e.getMessage()};
			
		} //end of try-catch block.   
		
	}
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	/*public Boolean duplicatePermitDescription(Object ob){
		
		SurveyDamageEBean obj = (SurveyDamageEBean)ob;
		
		Query query = em
				.createQuery(" SELECT l FROM LicenseApplicationEBean l "
						+ " WHERE UPPER(l.application_number) =?1 ");
		
		query.setParameter(1, obj.getApplication_number().toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size()>0){
			return true;
		}else return false;
		
	}*/
    
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		SurveyDamageEBean headerEBean = (SurveyDamageEBean) obj;
		
		try{	
			
			//userTransaction.begin();
			
			String id  = headerEBean.getDam_surv_id();
			//String license_amend_no = headerEBean.getLicense_amendment_number();
			//headerEBean.setApproval_rejection_flag("N");
			//headerEBean.setCalinf_amendment_number("0");
			
			
			/*@SuppressWarnings("rawtypes")
			ArrayList calinfApplicationList = (ArrayList)headerEBean.getCalinfDetailEBean();
			if(calinfApplicationList != null)
			{
				int maxCalinfSrlNo = getMaxCalinfSrlNo(calinf_doc_no,calinf_amend_no);
			
				for(int ctr = 0;calinfApplicationList !=null && ctr < calinfApplicationList.size();ctr++)
				{					
					CALINFDetailEBean calinfDetailEBean = (CALINFDetailEBean)calinfApplicationList.get(ctr);
					
					if(calinfDetailEBean.getCalinf_document_number() == null || calinfDetailEBean.getCalinf_document_number().equals("")
							&& calinfDetailEBean.getCalinf_amendment_number() == null || calinfDetailEBean.getCalinf_amendment_number().equals(""))
					{					
						calinfDetailEBean.setCalinf_document_number(calinf_doc_no);
						calinfDetailEBean.setCalinf_amendment_number(calinf_amend_no);				
						calinfDetailEBean.setCalinf_dtl_srl_no(Integer.toString((++maxCalinfSrlNo)));
					}	
						calinfDetailEBean.setRecord_type(headerEBean.getRecord_type());
						calinfDetailEBean.setCreated_by(headerEBean.getCreated_by());
						calinfDetailEBean.setCreated_on(headerEBean.getCreated_on());
					
				}	// end of for loop.
			}	// end of if block.*/
			
					
			em.merge(headerEBean);
			em.flush();
			//userTransaction.commit();
			
			return new String[] { "success", id };
		} catch (Exception e) {

			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		}	//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			getMaxCalinfSrlNo
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Calinf Srl. No. as PK depending on Detail.
	*
	********************************************************************/	
	
    private int getMaxCalinfSrlNo(String calinf_document_number,String calinf_amendment_number)
    {
    	Query query = em
		.createQuery("SELECT max(c.calinf_dtl_srl_no) "
				+ " FROM CALINFDetailEBean c WHERE c.calinf_document_number LIKE ?1 "
				+ " AND c.calinf_amendment_number LIKE ?2");
		
    	query.setParameter(1, calinf_document_number);
		query.setParameter(2, calinf_amendment_number);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		if(resultList.get(0) == null)
		{
			return (0);
		}
		else
		{
			return Integer.parseInt((String) resultList.get(0));
		}
    }
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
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
	* Method Name:			delete
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/		
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		SurveyDamageEBean headerEBean = new SurveyDamageEBean();
		try {
			
//				//SurveyDamageEBean headerEBean = em.find(SurveyDamageEBean.class, new LicenseApplicationPK(((String[])obj)[0],((String[])obj)[1]));
				headerEBean = em.find(SurveyDamageEBean.class, (String) obj);
				if(headerEBean != null)
				{
				  em.remove(headerEBean);
				  em.flush();
				  
				}
			return new String[] { "success"};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
	
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
	    }
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateIMONumberLookUp
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
		@Override
		public Object populateIaEaNoLookUp(Object obj) {
			
//			Query query = em
//			.createQuery("SELECT v "
//						 +"FROM  LicenseCategoryViewEBean v ");
//	                     //+"WHERE v.rejection_reason is not null  ");
			
			//String queryStr = this.getQuery("64", "EQL");
			
			String queryStr = " Select d FROM SurveyDamageViewEBean d ";
								//"WHERE l.active_flag = ?1";
			
			Query query = em.createQuery(queryStr);
			//query.setParameter(1, "Y");
			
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
						
		Query query = null;
		
		String q = "Select d FROM SurveyDamageEBean d"+
					" WHERE UPPER(NVL(TO_CHAR(d.dam_dt,'dd-MM-yyyy'),' ')) LIKE ?1 "+ 	
					" AND UPPER(NVL(d.ia_ea_no,' ')) LIKE ?2 "+					
					" AND UPPER(NVL(d.item_no,'-99999')) LIKE ?3 " +
					" AND UPPER(NVL(d.igm_no,'-99999')) LIKE ?4 "+					 				 
					" AND UPPER(NVL(TO_CHAR(d.igm_date,'dd-MM-yyyy'),' ')) LIKE ?5 "+
					" AND UPPER(NVL(d.line_no,'-99999')) LIKE ?6 "+				 
					" AND UPPER(NVL(d.sub_line_no,'-99999')) LIKE ?7 "+	
					" AND UPPER(NVL(d.sb_no,'-99999')) LIKE ?8 "+					 
					" AND UPPER(NVL(TO_CHAR(d.sb_date,'dd-MM-yyyy'),' ')) LIKE ?9"  ;
				 
			
			query = em.createQuery(q);	
			
			query.setParameter(1, ob[0]);
			query.setParameter(2, ob[1]);
			query.setParameter(3, ob[2]);	
			query.setParameter(4, ob[3]);
			query.setParameter(5, ob[4]);
			query.setParameter(6, ob[5]);
			query.setParameter(7, ob[6]);
			query.setParameter(8, ob[7]);
			query.setParameter(9, ob[8]);
//			query.setParameter(9, ob[9]);
//			query.setParameter(10, validTo);
//			query.setParameter(11, statusFlag);
			/*query.setParameter(8, user);
			query.setParameter(9, zone);*/

			
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		/*ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			LicenseApplicationEBean header = new LicenseApplicationEBean();
			
			header.setApplication_number(result[0].toString());
			header.setApplication_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
			header.setApplicant_name(result[2].toString());
			header.setLicenseCategory(result[3].toString());
			header.setLicenseTypeId(result[4].toString());			
			header.setAgentName(result[5].toString());
			header.setPermitArea(result[6].toString());	
			header.setLocationName2(result[7].toString());
			header.setValid_from_s(ModelUtil.dateYYYYToString((Date)result[8]));
			header.setValid_till_s(ModelUtil.dateYYYYToString((Date)result[9]));
			header.setStatusDesc(result[10].toString());
						
			if(header.getStatusDesc().equalsIgnoreCase("D"))
				header.setStatusDesc("Draft");
			else if(header.getStatusDesc().equalsIgnoreCase("S"))
				header.setStatusDesc("Submit");
				
			newList.add(header);
		}
		
		return newList;*/
		return resultList;
		
   		}
   	
   	

}
