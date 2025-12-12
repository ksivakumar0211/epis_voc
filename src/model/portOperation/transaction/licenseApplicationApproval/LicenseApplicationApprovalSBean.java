package model.portOperation.transaction.licenseApplicationApproval;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.calinf.CALINFDetailSTEBean;
import model.portOperation.transaction.calinf.CALINFHeaderEBean;
import model.portOperation.transaction.calinf.CALINFHeaderSTEBean;
import model.portOperation.transaction.calinf.VoyageRegistration;
import model.portOperation.transaction.calinf.VoyageRegistration.DocumentDetails.VoyageDetails;
import model.portOperation.transaction.calinf.VoyageRegistration.DocumentDetails.VoyageDetails.CargoSummary;
import model.portOperation.transaction.calinf.VoyageRegistration.DocumentDetails.VoyageDetails.CargoSummary.CargoDetails;
import model.portOperation.transaction.licenseApplication.LicenseApplicationEBean;
import model.portOperation.transaction.licenseApplication.LicenseApplicationPK;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class licenseApplicationApprovalSBean
 */
@Stateless
public class LicenseApplicationApprovalSBean implements LicenseApplicationApprovalSBeanRemote, LicenseApplicationApprovalSBeanLocal {

    /**
     * Default constructor. 
     */
    public LicenseApplicationApprovalSBean() {
        // TODO Auto-generated constructor stub
    }
    @PersistenceContext 	
	EntityManager em;
	
	   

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

		//ModelUtil.loadData(headerEBean.getVesselDetailLstEBean());			
		//ModelUtil.loadData(headerEBean.getRouteDetailLstEBean());
		
				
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
	* Method Name:			add
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePermitDescription(Object ob){
		
		LicenseApplicationEBean obj = (LicenseApplicationEBean)ob;
		
		Query query = em
				.createQuery(" SELECT l FROM LicenseApplicationEBean l "
						+ " WHERE UPPER(l.application_number) =?1 ");
		
		query.setParameter(1, obj.getApplication_number().toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size()>0){
			return true;
		}else return false;
		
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
			
//			if(headerEBean.getApproval_rejection_flag().equalsIgnoreCase("R")){
				headerEBean.setApproval_rejection_date(new Date());
				headerEBean.setApproval_rejection_by(headerEBean.getModified_by());
//			}
			//headerEBean.setSurrender_flag("N");
		    //headerEBean.setTermination_flag("N");
		    //headerEBean.setStatus_flag("S");
			
		    					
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
	* Method Name:			getMaxCalinfSrlNo
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Calinf Srl. No. as PK depending on Detail.
	*
	********************************************************************/	
	
    /*private int getMaxCalinfSrlNo(String calinf_document_number,String calinf_amendment_number)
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
    }*/
	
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
		
		String applicationNO = (String)ob[0];
		String applicationDate = (String)ob[1];	
		String applicantName = (String)ob[2];
		String licenseCat = (String)ob[3];
		String licenseType = (String)ob[4];
		String party = (String)ob[5];	
		String permitArea = (String)ob[6];
		String operation = (String)ob[7];
		String validFrom = (String)ob[8];
		String validTo = (String)ob[9];	
		String statusFlag = (String)ob[10];
		String approveFlag = (String)ob[11];
		
		applicationNO  = "%" + (String)ob[0].toUpperCase() + "%";
		applicationDate  = "%" + (String)ob[1].toUpperCase() + "%";
		applicantName  = "%" + (String)ob[2].toUpperCase() + "%";
		licenseCat  = "%" + (String)ob[3].toUpperCase() + "%";
		licenseType  = "%" + (String)ob[4].toUpperCase() + "%";
		party = "%" + (String)ob[5].toUpperCase() + "%";
		permitArea  = "%" + (String)ob[6].toUpperCase() + "%";
		operation  = "%" + (String)ob[7].toUpperCase() + "%";
		validFrom  = "%" + (String)ob[8].toUpperCase() + "%";
		validTo  = "%" + (String)ob[9].toUpperCase() + "%";
		statusFlag = "%" + (String)ob[10].toUpperCase() + "%";
		approveFlag = "%" + (String)ob[11].toUpperCase() + "%";
				
		Query query = null;
		
		String q = this.getQuery("81", "EQL");
		
		//" WHERE l.status_flag = ?13" +
		q = q	+ " WHERE UPPER(NVL(l.application_number,' ')) LIKE ?1 "+
				" AND UPPER(NVL(TO_CHAR(l.application_date,'dd-MM-yyyy'),' ')) LIKE ?2 "+ 
				" AND UPPER(NVL(l.applicant_name,' ')) LIKE ?3 "+	
				" AND UPPER(NVL(l.license_category,' ')) LIKE ?4 "+					 				 
				 " AND UPPER(NVL(l.license_type,' ')) LIKE ?5 "+ 
				 " AND UPPER(NVL(l.party,' ')) LIKE ?6 "+				 
				" AND UPPER(NVL(l.license_area_id,' ')) LIKE ?7 "+	
				" AND UPPER(NVL(l.operation,' ')) LIKE ?8 "+	
				" AND UPPER(NVL(TO_CHAR(l.valid_from,'dd-MM-yyyy'),' ')) LIKE ?9 "+ 
				" AND UPPER(NVL(TO_CHAR(l.valid_till,'dd-MM-yyyy'),' ')) LIKE ?10" + 
				" AND UPPER(NVL(l.status_flag,' ')) LIKE ?11 " +
				" AND UPPER(NVL(l.approval_rejection_flag,' ')) LIKE ?12 " ;
//				 " AND UPPER(NVL(DECODE(l.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?11 " +
//				 " AND UPPER(NVL(DECODE(l.approval_rejection_flag,'N','Pending','A','Approved','R','Rejected'),' ')) LIKE ?12 " ;
				 
			
			query = em.createQuery(q);	
			
			query.setParameter(1, applicationNO);
			query.setParameter(2, applicationDate);
			query.setParameter(3, applicantName);
			query.setParameter(4, licenseCat);
			query.setParameter(5, licenseType);
			query.setParameter(6, party);
			query.setParameter(7, permitArea);
			query.setParameter(8, operation);
			query.setParameter(9, validFrom);
			query.setParameter(10, validTo);
			query.setParameter(11, statusFlag);
			query.setParameter(12, approveFlag);
			//query.setParameter(13, "S");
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
