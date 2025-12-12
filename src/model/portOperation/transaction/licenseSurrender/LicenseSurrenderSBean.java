package model.portOperation.transaction.licenseSurrender;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.licenseApplication.LicenseApplicationEBean;
import model.portOperation.transaction.licenseApplication.LicenseApplicationPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class LicenseSurrenderSBean
 */
@Stateless
public class LicenseSurrenderSBean implements LicenseSurrenderSBeanRemote, LicenseSurrenderSBeanLocal {

	@PersistenceContext 	
	EntityManager em;
	
	/**
     * Default constructor. 
     */
    public LicenseSurrenderSBean() {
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
		
		LicenseApplicationEBean headerEBean = new LicenseApplicationEBean();
		String[] pkValArry=(String[])obj;			
		
		headerEBean = em.find(LicenseApplicationEBean.class,new LicenseApplicationPK(pkValArry[0],pkValArry[1]));
						
		return headerEBean ;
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
    	     		
    	return null;
	}
    
    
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
		
		LicenseApplicationEBean headerEBean = (LicenseApplicationEBean) obj;
		
		try{	
			
			//userTransaction.begin();
			
			String license_doc_no  = headerEBean.getLicense_document_number();
			String license_amend_no = headerEBean.getLicense_amendment_number();
			//headerEBean.setApproval_rejection_flag("N");
			//headerEBean.setStatus_flag("S");
			
			if(headerEBean.getTrans_surndr_flag()!=null ){
				if(headerEBean.getTrans_surndr_flag().equalsIgnoreCase("S")){
				headerEBean.setSurrender_flag("Y");
				headerEBean.setSurrender_dt(headerEBean.getTrans_surndr_date());
				headerEBean.setSurrender_reason(headerEBean.getTrans_surndr_resn());
			}		    				
		    else {
		    	headerEBean.setSurrender_flag("N");
		    	headerEBean.setSurrender_dt(null);
				headerEBean.setSurrender_reason("");
		    }
			}
			
		    if(headerEBean.getTrans_surndr_flag()!=null ){
		    	if(headerEBean.getTrans_surndr_flag().equalsIgnoreCase("T")){
		    	headerEBean.setTermination_flag("Y");
		    	headerEBean.setTermination_dt(headerEBean.getTrans_surndr_date());
				headerEBean.setTermination_reason(headerEBean.getTrans_surndr_resn());
		    }
		    else {
		    	headerEBean.setTermination_flag("N");
		    	headerEBean.setTermination_dt(null);
				headerEBean.setTermination_reason("");
		    }
		    }
			
			
		    
			/*headerEBean.setSurrender_flag("N");
		    headerEBean.setTermination_flag("N");*/
		    
//		    if(headerEBean.getRecord_type() == null || headerEBean.getRecord_type() != "F")
//			{
//		    	headerEBean.setRecord_type("F");
//			}			
			
			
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
			
			return new String[] { "success", license_doc_no, license_amend_no };
		} catch (Exception e) {

			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
		}	//end of try-catch block.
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
		
		try {
			//userTransaction.begin();
			if(((String[])obj).length == 2)
			{
				LicenseApplicationEBean headerEBean = em.find(LicenseApplicationEBean.class, new LicenseApplicationPK(
													((String[])obj)[0],((String[])obj)[1])
													);
				if(headerEBean != null)
				{
				  em.remove(headerEBean);
				  em.flush();
				  //userTransaction.commit();
				}
			}
//			else if(((String[])obj).length == 4)
//			{
//				String detailBeanName = ((String[])obj)[3];
//								
//				if(detailBeanName.equals("CALINFDetailEBean"))
//				{
//					CALINFDetailEBean calinfDetailEBean = em.find(CALINFDetailEBean.class,new CALINFDetailPk(
//	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2])
//		                                            );
//	  				if(calinfDetailEBean != null)
//	  				{
//	  					em.remove(calinfDetailEBean);
//	  					//em.flush();
//	  					//userTransaction.commit();
//	  				}
//				}
//					
//			}	// end of outer most if-else block.
			
			return new String[] { "success"};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
	
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
			
	    }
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
			
		String queryStr = this.getQuery("126", "EQL");
					
		queryStr += " WHERE NVL(UPPER(c.application_number),' ') LIKE ?1 "
				+ " AND UPPER(NVL(TO_CHAR(c.application_date,'DD-MM-YYYY'),' ')) LIKE ?2 "
				//+ " AND UPPER(NVL(TO_CHAR(t.smtp_date,'DD-MM-YYYY'),' ')) LIKE ?2 "
				+ " AND NVL(UPPER(c.applicant_name),' ') LIKE ?3 "
				+ " AND NVL(UPPER(c.license_category),' ') LIKE ?4 "
				+ " AND NVL(UPPER(c.license_type),' ') LIKE ?5 "
				+ " AND NVL(UPPER(c.party),' ') LIKE ?6 "				
				+ " AND NVL(UPPER(c.license_area_id),' ') LIKE ?7 "
				+ " AND NVL(UPPER(c.operation),' ') LIKE ?8 "
				+ " AND UPPER(NVL(TO_CHAR(c.valid_from,'DD-MM-YYYY'),' ')) LIKE ?9 "
				+ " AND UPPER(NVL(TO_CHAR(c.valid_till,'DD-MM-YYYY'),' ')) LIKE ?10 "
				//+ " AND NVL(UPPER(c.surrender_flag),' ') LIKE ?11 "
				+ " AND NVL(UPPER(c.surrender_desc),' ') LIKE ?11 "
				+ " AND NVL(UPPER(c.termination_desc),' ') LIKE ?12 ";
				
		
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);		
		query.setParameter(8, ob[7]);
		
		query.setParameter(9, ob[8]);
		query.setParameter(10, ob[9]);
		query.setParameter(11, ob[10]);		
		query.setParameter(12, ob[11]);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;			
	}
   	
   	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private String getQuery(String queryID,String type)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String query = null;
		try {
			cs = conn.prepareCall("{? = call PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, queryID);
			cs.setString(3, type);		
			cs.execute();
			query = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return query;
	}// End of Method.

}
