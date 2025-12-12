package model.portOperation.transaction.licenseRenewal;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.licenseApplication.LicenseApplicationEBean;
import model.portOperation.transaction.licenseApplication.LicenseApplicationPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class LicenseRenewalSBean
 */
@Stateless
public class LicenseRenewalSBean implements LicenseRenewalSBeanRemote, LicenseRenewalSBeanLocal {
	
	@PersistenceContext 	
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public LicenseRenewalSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		09-JULY-2012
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
		ModelUtil.loadData(headerEBean.getLicenseRenewalDetailEBean());					
		
		return headerEBean ;
	}		
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	   	   	 
//		try {								       
//			
//			//userTransaction.begin();
//			LicenseApplicationEBean headerEBean = (LicenseApplicationEBean) obj;		
//			
//			String licenseDocNo = ModelUtil.getMaxValPK("PO_TH_LICENSE_TR","LICENSE_DOCUMENT_NUMBER","LDN/",10);
////			String calinfDocNo = ModelUtil.getKeyGenXML("CALINF","10","0");
//				
//		    
//		       		       
//			headerEBean.setLicense_document_number(licenseDocNo);		       		       
//		    headerEBean.setLicense_amendment_number("0");
//		    headerEBean.setApproval_rejection_flag("N");
//		    if(headerEBean.getConcession_flag().equalsIgnoreCase("Y"))
//		    	headerEBean.setConcession_flag("Y");
//		    else
//		    	headerEBean.setConcession_flag("N");
//		    
//		    //headerEBean.setStatus_flag("D");
//		    //headerEBean.setRecord_type("F");
//		       		       
//			
//			/*@SuppressWarnings("rawtypes")
//			ArrayList calinfApplicationList = (ArrayList)calinfHeaderEBean.getCalinfDetailEBean();
//			
//			//Records of Detail Tab will be inserted into DB
//			if(calinfApplicationList != null){
//				
//				for(int i = 0; calinfApplicationList != null && i < calinfApplicationList.size();i++)
//				{
//					CALINFDetailEBean calinfDetailEBean = (CALINFDetailEBean)calinfApplicationList.get(i);
//					String serialno = Integer.toString(i+1);
//					calinfDetailEBean.setCalinf_dtl_srl_no(serialno);
//					calinfDetailEBean.setCalinf_document_number(calinfHeaderEBean.getCalinf_document_number());
//					calinfDetailEBean.setCalinf_amendment_number(calinfHeaderEBean.getCalinf_amendment_number());
//					calinfDetailEBean.setCreated_by(calinfHeaderEBean.getCreated_by());
//					calinfDetailEBean.setCreated_on(calinfHeaderEBean.getCreated_on());
//					calinfDetailEBean.setRecord_type(calinfHeaderEBean.getRecord_type());								
//					System.out.println("HEADER DOCUMENT NO. ======> "+calinfDetailEBean);		
//				}
//			
//			}*/
//			
//			em.persist(headerEBean);
//			//em.flush();
//			//userTransaction.commit();
//			
//			return new String[] { "success",headerEBean.getLicense_document_number() };
//			
//		} catch (Exception e) {	
//			
//			e.printStackTrace();
//			return new String[]{"Error",e.getMessage()};
//			
//		} //end of try-catch block.   
		return null;
	}
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		09-JULY-2012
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
	* Date of Creation:		09-JULY-2012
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
		//LicenseRenewalDetailEBean dtlbean = (LicenseRenewalDetailEBean)headerEBean.getLicenseRenewalDetailEBean();
		try{	
			
			//userTransaction.begin();
			
			String license_doc_no  = headerEBean.getLicense_document_number();
			String license_amend_no = headerEBean.getLicense_amendment_number();
			//headerEBean.setApproval_rejection_flag("A");
			//headerEBean.setSurrender_flag("N");
		    //headerEBean.setTermination_flag("N");
			//headerEBean.setLicense_card_number(headerEBean.getLicense_card_number());
			
		    
//		    if(headerEBean.getRecord_type() == null || headerEBean.getRecord_type() != "F")
//			{
//		    	headerEBean.setRecord_type("F");
//			}			
			
			
			@SuppressWarnings("rawtypes")
			ArrayList licenseRenewalDtlList = (ArrayList)headerEBean.getLicenseRenewalDetailEBean();
			if(licenseRenewalDtlList != null)
			{
				int maxCalinfSrlNo = getMaxCalinfSrlNo(license_doc_no,license_amend_no);
			
				for(int count = 0; licenseRenewalDtlList !=null && count < licenseRenewalDtlList.size(); count++)
				{					
					LicenseRenewalDetailEBean licenseRenewalDtlEBean = (LicenseRenewalDetailEBean)licenseRenewalDtlList.get(count);
					
					if(licenseRenewalDtlEBean.getLicense_document_number() == null || licenseRenewalDtlEBean.getLicense_document_number().equals("")
							&& licenseRenewalDtlEBean.getLicense_amendment_number() == null || licenseRenewalDtlEBean.getLicense_amendment_number().equals(""))
					{					
						licenseRenewalDtlEBean.setLicense_document_number(license_doc_no);
						licenseRenewalDtlEBean.setLicense_amendment_number(license_amend_no);				
						licenseRenewalDtlEBean.setLicense_renewal_number(Integer.toString((++maxCalinfSrlNo)));
					}	
					
					licenseRenewalDtlEBean.setCreated_by(headerEBean.getCreated_by());
					licenseRenewalDtlEBean.setCreated_on(headerEBean.getCreated_on());
					licenseRenewalDtlEBean.setStatus_flag(headerEBean.getStatus_flag());
					licenseRenewalDtlEBean.setZone_id(headerEBean.getZone_id());
					
					if(licenseRenewalDtlEBean.getApproval_rejection_flag().equalsIgnoreCase("R")){
						licenseRenewalDtlEBean.setApproval_rejection_date(new Date());
						if(licenseRenewalDtlEBean.getModified_by() != null)
							licenseRenewalDtlEBean.setApproval_rejection_by(licenseRenewalDtlEBean.getModified_by());
						else
							licenseRenewalDtlEBean.setApproval_rejection_by(licenseRenewalDtlEBean.getCreated_by());
					}
					else if(licenseRenewalDtlEBean.getApproval_rejection_flag().equalsIgnoreCase("A")){
						licenseRenewalDtlEBean.setApproval_rejection_date(new Date());
						if(licenseRenewalDtlEBean.getModified_by() != null)
							licenseRenewalDtlEBean.setApproval_rejection_by(licenseRenewalDtlEBean.getModified_by());
						else
							licenseRenewalDtlEBean.setApproval_rejection_by(licenseRenewalDtlEBean.getCreated_by());
					}
					
				}	// end of for loop.
			}	// end of if block.
			
					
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
	* Date of Creation:		09-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Calinf Srl. No. as PK depending on Detail.
	*
	********************************************************************/	
	
    private int getMaxCalinfSrlNo(String calinf_document_number,String calinf_amendment_number)
    {
    	Query query = em
		.createQuery("SELECT max(c.license_renewal_number) "
				+ " FROM LicenseRenewalDetailEBean c WHERE c.license_document_number LIKE ?1 "
				+ " AND c.license_amendment_number LIKE ?2");
		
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
	* Date of Creation:		09-JULY-2012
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
	* Date of Creation:		09-JULY-2012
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
//			if(((String[])obj).length == 2)
//			{
//				LicenseApplicationEBean headerEBean = em.find(LicenseApplicationEBean.class, new LicenseApplicationPK(
//													((String[])obj)[0],((String[])obj)[1])
//													);
//				if(headerEBean != null)
//				{
//				  em.remove(headerEBean);
//				  em.flush();
//				  //userTransaction.commit();
//				}
//			}
//			else
			
			if(((String[])obj).length == 4)
				{
				String detailBeanName = ((String[])obj)[3];
								
				if(detailBeanName.equals("LicenseRenewalDetailEBean"))
				{
					LicenseRenewalDetailEBean licenseRenewDtlEBean = em.find(LicenseRenewalDetailEBean.class,new LicenseRenewalDetailPK(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2])
		                                            );
	  				if(licenseRenewDtlEBean != null)
	  				{
	  					em.remove(licenseRenewDtlEBean);
	  					//em.flush();
	  					//userTransaction.commit();
	  				}
				}
					
			}	// end of outer most if-else block.
			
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
   	* Date of Creation:		09-JULY-2012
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
		String LicenseCardNo = (String)ob[10];
		String statusFlag = (String)ob[11];
		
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
		LicenseCardNo  = "%" + (String)ob[10].toUpperCase() + "%";
		statusFlag = "%" + (String)ob[11].toUpperCase() + "%";
				
		Query query = null;
		
//		String 	q = ("SELECT l.application_number, l.application_date, l.applicant_name, a.license_category, " +
//				" b.license_type, p.agent_nm, c.location_name, l.valid_from, l.valid_till, l.status_flag  " +
//				" FROM LicenseApplicationEBean l, LicenseCategoryViewEBean a, " +
//				" LicenseTypeViewEBean b, PartyView1EBean p, PermitAreaView1EBean m, LocationViewEBean c " +
//				" WHERE l.license_category=a.license_category_cd AND l.license_type_id=b.license_type_id AND " +
//				" l.party_code=p.party_cd AND l.license_area_id=m.permit_area_id AND l.operation_code=c.location_cd "+	
//				" AND UPPER(NVL(l.application_number,' ')) LIKE ?1 "+
//				" AND UPPER(NVL(TO_CHAR(l.application_date,'dd-MM-yyyy'),' ')) LIKE ?2 "+ 
//				" AND UPPER(NVL(l.applicant_name,' ')) LIKE ?3 "+	
//				" AND UPPER(NVL(a.license_category,' ')) LIKE ?4 "+					 				 
//				 " AND UPPER(NVL(b.license_type,' ')) LIKE ?5 "+ 
//				 " AND UPPER(NVL(p.agent_nm,' ')) LIKE ?6 "+				 
//				" AND UPPER(NVL(m.permit_area,' ')) LIKE ?7 "+	
//				" AND UPPER(NVL(c.location_name,' ')) LIKE ?8 "+	
//				" AND UPPER(NVL(TO_CHAR(l.valid_from,'dd-MM-yyyy'),' ')) LIKE ?9 "+ 
//				" AND UPPER(NVL(TO_CHAR(l.valid_till,'dd-MM-yyyy'),' ')) LIKE ?10" + 				
//				 //" AND UPPER(NVL(DECODE(v.service_category,'I','Import','E','Export','B','Both','T','Transshipment'),' ')) LIKE ?7 "+
//				 " AND UPPER(NVL(DECODE(l.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?11 "+
//				 //" AND c.created_by=?8 AND c.zone_id=?9 "+
//				 " ORDER BY l.created_on DESC ");
		
		String q = this.getQuery("88", "EQL");
		
		q = q	+	" WHERE UPPER(NVL(l.application_number,' ')) LIKE ?1 "+
				" AND UPPER(NVL(TO_CHAR(l.application_date,'dd-MM-yyyy'),' ')) LIKE ?2 "+ 
				" AND UPPER(NVL(l.applicant_name,' ')) LIKE ?3 "+	
				" AND UPPER(NVL(l.license_category,' ')) LIKE ?4 "+					 				 
				 " AND UPPER(NVL(l.license_type,' ')) LIKE ?5 "+ 
				 " AND UPPER(NVL(l.party,' ')) LIKE ?6 "+				 
				" AND UPPER(NVL(l.license_area_id,' ')) LIKE ?7 "+	
				" AND UPPER(NVL(l.operation,' ')) LIKE ?8 "+	
				" AND UPPER(NVL(TO_CHAR(l.valid_from,'dd-MM-yyyy'),' ')) LIKE ?9 "+ 
				" AND UPPER(NVL(TO_CHAR(l.valid_till,'dd-MM-yyyy'),' ')) LIKE ?10" + 
				" AND UPPER(NVL(l.license_card_number,' ')) LIKE ?11 "+		
				 " AND UPPER(NVL(DECODE(l.status_flag,'D','Draft','S','Submit'),' ')) LIKE ?12 " ;
				 
			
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
			query.setParameter(11, LicenseCardNo);
			query.setParameter(12, statusFlag);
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
	* Date of Creation:		09-JULY-2012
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
