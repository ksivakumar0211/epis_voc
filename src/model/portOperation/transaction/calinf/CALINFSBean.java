/*********************************************************************
*
* File Name:				CALINFSBean.java 
* Date of Creation:		    07-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Country Page's request 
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
package model.portOperation.transaction.calinf;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.calinf.VoyageRegistration.DocumentDetails.VoyageDetails;
import model.portOperation.transaction.calinf.VoyageRegistration.DocumentDetails.VoyageDetails.CargoSummary;
import model.portOperation.transaction.calinf.VoyageRegistration.DocumentDetails.VoyageDetails.CargoSummary.CargoDetails;
import model.portOperation.transaction.calinf.logTable.CALINFHeaderLTEBean;
import model.portOperation.transaction.calinv.CALINVCDocumentSummaryPojo;
import model.portOperation.transaction.calinv.CALINVDocumentDetailsPojo;
import model.portOperation.transaction.calinv.CALINVDocumentExchangeDetailsPojo;
import model.portOperation.transaction.calinv.CALINVDocumentReferencePojo;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.portOperation.transaction.calinv.CALINVHeaderPojo;
import model.portOperation.transaction.calinv.CALINVNotPartyDetailsPojo;
import model.portOperation.transaction.calinv.CALINVPojo;
import model.portOperation.transaction.calinv.VesselCallNumber;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.converters.basic.BooleanConverter;
import com.thoughtworks.xstream.converters.basic.ByteConverter;
import com.thoughtworks.xstream.converters.basic.DateConverter;
import com.thoughtworks.xstream.converters.basic.DoubleConverter;
import com.thoughtworks.xstream.converters.basic.FloatConverter;
import com.thoughtworks.xstream.converters.basic.IntConverter;
import com.thoughtworks.xstream.converters.basic.LongConverter;
import com.thoughtworks.xstream.converters.basic.StringConverter;
import com.thoughtworks.xstream.io.xml.DomDriver;
import com.thoughtworks.xstream.io.xml.XmlFriendlyReplacer;

/**
 * Session Bean implementation class CALINFSBean
 */

@Stateless
public class CALINFSBean implements CALINFSBeanRemote, CALINFSBeanLocal {

	@PersistenceContext 	
	EntityManager em;
	
	
	ModelUtil modelUtil = new ModelUtil();
	
	/**
     * Default constructor. 
     */
    public CALINFSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			getPK
	* Date of Creation:		08-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
//    private int getPK(String prefix,String table,String column)
//    {
//    	String result=null;
//    	ResultSet rs1 = null; 
//		Connection conn = ModelUtil.getDSConnection();
//
//		PreparedStatement pstmt = null;
//        String sql = "SELECT (NVL(MAX(TO_NUMBER(SUBSTR("+column+","+(prefix.length()+1)+"))),0)+1) FROM "+table+" WHERE "+column+" LIKE '"+prefix+"%' ";
//     	try {
//     		 
//	     		 pstmt = conn.prepareStatement(sql);
//			       boolean r = pstmt.execute();
//					if(r){ // that is if(r==true)
//						rs1 = pstmt.getResultSet();
//						while(rs1!=null && rs1.next()){
//							result = rs1.getString(1);
//							
//						}
//					}
//					 if(rs1!=null)
//					 {
//						 rs1.close();
//						 pstmt.close(); 
//					 }
//	         } 
//				catch (SQLException e1) 
//				{
//		         e1.printStackTrace();
//	            }
//				try {
//					
//					
//					conn.close();
//				} catch (SQLException e) {
//					e.printStackTrace();
//				}
//        
// //       List result = sess.createSQLQuery(sql).list();
////      System.out.println("PK:"+prefix+result.get(0).toString());
//		return Integer.parseInt(result);
//    }
    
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
		
		CALINFHeaderEBean calinfHeaderEBean = new CALINFHeaderEBean();
		String[] pkValArry=(String[])obj;
		calinfHeaderEBean = em.find(CALINFHeaderEBean.class,new CALINFHeaderPk(pkValArry[0],pkValArry[1]));
		ModelUtil.loadData(calinfHeaderEBean.getCalinfDetailEBean());

		
		//IMO number
		/*Query query1 = em
				.createQuery("SELECT v.vessel_name "
							 +"FROM  VesselProfileEBean v "
							 +"WHERE v.imo_number = ?1 "
		                     +"AND v.rejection_reason is not null ");*/
		/*Query query1 = em
				.createQuery("SELECT v.vessel_type_code "
							 +"FROM  CALINFVessTypeViewEBean v "
							 +"WHERE v.imo_number = ?1 ");			//commented by Prosenjit on 10.10.2012
		                     
		
		//Query qu=em.createQuery(query1);
		query1.setParameter(1, calinfHeaderEBean.getImo_number());
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> hl= (ArrayList<Object>) query1.getResultList();
		
		if(hl != null && !hl.isEmpty())
			calinfHeaderEBean.setVessel_type(hl.get(0).toString());*/
		
		//Purpose of visit
		Query query2 = em
				.createQuery("SELECT t.descript "+
								"FROM TabDetPCSEBean t "+
								"WHERE t.tabtype=?1 "+
								"AND t.short_name = ?2");
								//"order by t.short_name,t.field_code ");
				
		query2.setParameter(1, "8025");		
		query2.setParameter(2, calinfHeaderEBean.getPurpose_of_visit());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> hl2= (ArrayList<Object>) query2.getResultList();
		
		if(hl2 != null && !hl2.isEmpty())
			calinfHeaderEBean.setDescript(hl2.get(0).toString());
		
		
		//Berthing type
		Query query3 = em
						.createQuery("SELECT t.descript " +
									"FROM  TabDetPCSEBean t "+
				                    "WHERE t.tabtype=?1 "+
									"AND t.field_code = ?2");
				                     //"order by t.short_name,t.field_code ");	
						
		query3.setParameter(1, "4037");
		query3.setParameter(2, calinfHeaderEBean.getBerthing());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> hl3= (ArrayList<Object>) query3.getResultList();
		
		if(hl3 != null && !hl3.isEmpty())
			calinfHeaderEBean.setBerthingPriority(hl3.get(0).toString());
		
				
		if (calinfHeaderEBean.getCalinfDetailEBean() != null && calinfHeaderEBean.getCalinfDetailEBean().isEmpty()==false) 
		{
			@SuppressWarnings("rawtypes")
			ArrayList dtnDetailList = new ArrayList();
			try {
				dtnDetailList = (ArrayList) ModelUtil
						.getArrayListFromPersistanceBag(
								calinfHeaderEBean.getCalinfDetailEBean(),
								CALINFDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}		
			
			//Cargo type
//			for (int i = 0; i < dtnDetailList.size(); i++) {
//				CALINFDetailEBean dtlEBean = (CALINFDetailEBean) dtnDetailList.get(i);
//				Query query4 = em
//						.createQuery("SELECT t.descript  " +
//										"FROM  TabDetPCSEBean t "+
//				                      	"WHERE t.tabtype=?1 "+
//										"AND t.field_code = ?2");
//										//"order by t.short_name,t.field_code ");
//
//				query4.setParameter(1, "7085");	
//				query4.setParameter(2, dtlEBean.getCargo_type());
//				
//				@SuppressWarnings("unchecked")
//				ArrayList<Object> dl= (ArrayList<Object>) query4.getResultList();
//				
//				if(dl != null && !dl.isEmpty())
//					dtlEBean.setDescript(dl.get(0).toString());				
//			}
		}	
		
		return calinfHeaderEBean;
				
	}
	
	public Boolean checkDuplicate(Object obj)
	{
		
		Object[]ob =(Object[])obj;
		Object voyageNumber=null;
		Query query3 = em
				.createQuery("SELECT c.voyage_number " +
							"FROM  CALINFHeaderEBean c "+
		                    "WHERE c.imo_number=?1 ");
							
				
          query3.setParameter(1, ob[0].toString());


     @SuppressWarnings("unchecked")
     ArrayList<Object> dataSet= (ArrayList<Object>) query3.getResultList();
     if(dataSet.size()==0)    	 
		return false;
     else
	     {
    	    for(int i=0;i<dataSet.size();i++)
    	    {
		    	 voyageNumber =dataSet.get(i);
		    	 if(voyageNumber==null)
		    	 {
		    		 continue;
		    	 }
		    	 else if(voyageNumber.equals(ob[1].toString()))
		    	 {
		    		 return true;
		    	 }else
		    		 continue;
    	    }	 
	     }
    
		 return false;
	
       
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
			
			// Below records of Header Tab will be inserted into DB
			
//			String calinfDocNo = ModelUtil.getMaxValPK("PO_TH_CALINF_PCS","CALINF_DOCUMENT_NUMBER","CAF/",10);
			String calinfDocNo = ModelUtil.getKeyGenXML("CALINF","10","0");
			CALINFHeaderEBean calinfHeaderEBean = (CALINFHeaderEBean) obj;			
		    
		       		       
		       calinfHeaderEBean.setCalinf_document_number(calinfDocNo);			       
		       calinfHeaderEBean.setCalinf_amendment_number("0");
		       calinfHeaderEBean.setRecord_type("F");
		       calinfHeaderEBean.setCalinf_closure("N");	       
			
			@SuppressWarnings("rawtypes")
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
			
			}
			
			em.persist(calinfHeaderEBean);
//			if(calinfHeaderEBean.getStatus_flag().equals("S"))
//				this.generateXml(calinfHeaderEBean); // Added By Ayan
			//Added by Priyanka as per instruction of suvashis da
			em.flush();
			Query query = em.createQuery("select a.calinv_vcn from CALINVEBean a where a.calinf_document_number=?1");
			query.setParameter(1, calinfHeaderEBean.getCalinf_document_number());
			@SuppressWarnings("unchecked")
			String vcn = query.getResultList().get(0).toString();
			
			return new String[] { "success",calinfHeaderEBean.getCalinf_document_number(),vcn };
			
		} catch (Exception e) {	
			
			e.printStackTrace();
			return new String[]{"Error",e.getMessage()};
			
		} //end of try-catch block.   
		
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
		
		CALINFHeaderEBean calinfHeaderEBean = (CALINFHeaderEBean) obj;
		
		try{	
			
			String calinf_doc_no  = calinfHeaderEBean.getCalinf_document_number();
			String calinf_amend_no = calinfHeaderEBean.getCalinf_amendment_number();
			
			calinfHeaderEBean.setCalinf_closure("N");
		    if(calinfHeaderEBean.getRecord_type() == null || calinfHeaderEBean.getRecord_type() != "F")
			{
		    	calinfHeaderEBean.setRecord_type("F");
			}			
			
			
			@SuppressWarnings("rawtypes")
			ArrayList calinfApplicationList = (ArrayList)calinfHeaderEBean.getCalinfDetailEBean();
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
						calinfDetailEBean.setRecord_type(calinfHeaderEBean.getRecord_type());
						calinfDetailEBean.setCreated_by(calinfHeaderEBean.getCreated_by());
						calinfDetailEBean.setCreated_on(calinfHeaderEBean.getCreated_on());
					
				}	// end of for loop.
			}	// end of if block.
			
					
			em.merge(calinfHeaderEBean);
			em.flush();
			
//			if(calinfHeaderEBean.getStatus_flag().equals("S"))
//				this.generateXml(calinfHeaderEBean); // Added By Ayan
			
			return new String[] { "success", calinf_doc_no,calinf_amend_no };
			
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
		
		try {
			if(((String[])obj).length == 2)
			{
				CALINFHeaderEBean calinfHeaderEBean = em.find(CALINFHeaderEBean.class, new CALINFHeaderPk(
													((String[])obj)[0],((String[])obj)[1])
													);
				if(calinfHeaderEBean != null)
				{
				  em.remove(calinfHeaderEBean);
				}
			}
			else if(((String[])obj).length == 4)
			{
				String detailBeanName = ((String[])obj)[3];
								
				if(detailBeanName.equals("CALINFDetailEBean"))
				{
					CALINFDetailEBean calinfDetailEBean = em.find(CALINFDetailEBean.class,new CALINFDetailPk(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2])
		                                            );
	  				if(calinfDetailEBean != null)
	  				{
	  					em.remove(calinfDetailEBean);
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
	* Method Name:			populateIMONumberLookUp
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
		@Override
		public Object populateIMONumberLookUp(Object obj) {
			
			Query query = em
			.createQuery("SELECT v "
						 +"FROM  CALINFVessTypeViewEBean v ");
	                     //+"WHERE v.rejection_reason is not null  ");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			return resultList;
		}
	
	/*********************************************************************
	*
	* Method Name:			populateVesselTypeLookup
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
//	@Override
//	public Object populateVesselTypeLookup(Object obj) {
//		
//		Query query = em
//				.createQuery("SELECT a "
//						+"FROM  VesselTypeEBean a "
//						+"WHERE a.del_flag=?1 "
//						+"order by a.cmb_srl_no");
//		
//		query.setParameter(1, "N");		
//			
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//		
//		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();
//		
//		return resultList;		
//	}
	
	/*********************************************************************
	*
	* Method Name:			populateAgentCodeLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateAgentCodeLookUp(Object obj) {
		
		// Query modified on 8.10.2012 by Prosenjit,as instructed by Suvashis da.		
		Query query = em
				.createQuery("SELECT a "
					+"FROM AgentRegistrationEBean a, AgentBankDetailsEBean b " +
					" Where a.party_cd = b.party_cd and b.agent_category = ?1 "		);
                    //+"WHERE a.del_flag=?1 "
					//+"order by a.cmb_srl_no");
		
		//query.setParameter(1, "N");
		query.setParameter(1, "ST");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateMLOCodeLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateMLOCodeLookUp(Object obj) {
		
		// Query modified on 8.10.2012 by Prosenjit,as instructed by Suvashis da.		
		Query query = em
				.createQuery("SELECT a "
						+"FROM  AgentRegistrationEBean a , AgentBankDetailsEBean b " +
					" Where a.party_cd = b.party_cd and b.agent_category = ?1 "		);
	                    //+"WHERE a.del_flag=?1 "
						//+"order by a.cmb_srl_no");
			
			//query.setParameter(1, "N");	
			query.setParameter(1, "ST");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();			
		
			return resultList;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePortLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT p "
					+"FROM  PortEBean p "
					+"WHERE p.del_flag=?1 order by p.port_nm");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
	}

	/*********************************************************************
	*
	* Method Name:			populatePortLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortDeptLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT p "
					+"FROM  PortEBean p "
					+"WHERE p.del_flag=?1 order by p.port_nm");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
					
		return resultList;
		
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	
	public String populateAutoPortDeptLookUp(String[] params) {
		
		String s="SELECT i.port_nm, i.pcs_port_cd,i.port_cd FROM PortEBean i where UPPER(i.port_nm) like UPPER(:port_nm) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	// Subhajit Starts as per instruction of selva Madam @ 016.04.2013 : starts//	
	public String populateAutoPortDeptLookUp1(String[] params) {
		
		String s="SELECT i.pcs_port_cd,i.port_nm,i.port_cd FROM PortEBean i where UPPER(i.pcs_port_cd) like UPPER(:port_cd) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//

	/*********************************************************************
	*
	* Method Name:			populatePortLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortLastLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT p "
					+"FROM  PortEBean p "
					+"WHERE p.del_flag=?1 "
					+"order by p.port_nm");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	
	public String populateAutoPortLastLookUp(String[] params){
		
		String s="SELECT port_nm,pcs_port_cd,port_cd FROM PortEBean i where UPPER(i.port_nm) like UPPER(:port_nm) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	// Subhajit Starts as per instruction of selva Madam @ 016.04.2013 : starts//	
		public String populateAutoPortLastLookUp1(String[] params) {
			
			String s="SELECT i.pcs_port_cd,i.port_nm,i.port_cd FROM PortEBean i where UPPER(i.pcs_port_cd) like UPPER(:port_cd) ORDER BY i.port_nm";
			return ModelUtil.getAutoCompleteLOV(em,s,params);	
		}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//
	/*********************************************************************
	*
	* Method Name:			populateVoyageLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVisitPurposeLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT t " +
						"FROM  TabDetPCSEBean t "+
						"WHERE t.tabtype=?1 order by t.short_name,t.field_code ");
		
		query.setParameter(1, "8025");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}
    
	/*********************************************************************
	*
	* Method Name:			populateVoyageLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateBerthingTypeLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT t " +
					"FROM  TabDetPCSEBean t "+
                     "WHERE t.tabtype=?1 order by t.short_name,t.field_code ");	
		
		query.setParameter(1, "4037");		
					
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		return resultList;
	}	
	
	/*********************************************************************
	*
	* Method Name:			populateVoyageLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortOilCessLookUp(Object obj) {
		
		Query query = em
				.createQuery("SELECT p " +
						"FROM PortEBean p "+
                      	"WHERE p.del_flag = ?1 "+
						"order by p.port_nm ");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		return resultList;
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	public String populateAutoPortOilCessLookUp(String[] params){
		
		String s="SELECT port_nm,pcs_port_cd,port_cd FROM PortEBean i where UPPER(i.port_nm) like UPPER(:port_nm) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	// Subhajit Starts as per instruction of selva Madam @ 016.04.2013 : starts//	
			public String populateAutoPortOilCessLookUp1(String[] params) {
				
				String s="SELECT i.pcs_port_cd,i.port_nm,i.port_cd FROM PortEBean i where UPPER(i.pcs_port_cd) like UPPER(:port_cd) ORDER BY i.port_nm";
				return ModelUtil.getAutoCompleteLOV(em,s,params);	
			}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//

	/*********************************************************************
	*
	* Method Name:			populateVoyageLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCargoTypeLookUp(Object obj) {
		
		
				//.createQuery("select p.cargo_type_cd, p.cargo_type_desc, p.pcs_cargo_type_cd "+
		Query query = em.createQuery("select p "+
								"from POScargoTypeEBean p "+
								"where p.del_flag = ?1 ");
				
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateAgentCodeLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIETypeLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT a "
					+"FROM  AgentRegistrationEBean a "
                    +"WHERE a.del_flag=?1 "
					+"order by a.cmb_srl_no");
		
		query.setParameter(1, "N");	
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		
		return resultList;
	
	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the XML
	*
	********************************************************************/
	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			
			/** deleting value from STEBean if any exists,by Prosenjit on 17.12.2012. **/
			String delInsQuery="DELETE FROM CALINFHeaderSTEBean c";
			Query insQuery = em.createQuery(delInsQuery);
			insQuery.executeUpdate();
			
			String delGearQuery="DELETE FROM CALINFDetailSTEBean c";
			Query gearQuery = em.createQuery(delGearQuery);
			gearQuery.executeUpdate();
			
			/** End **/
			
			CALINFHeaderEBean header=(CALINFHeaderEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());
						
			if(header.getXmlPathFileName()!=null){
				try {
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","_");
					
				} catch (Exception e) {
					e.printStackTrace();					
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
				System.out.println(header.getXmlPathFileName());
				
				// Added/modified on 16.10.2012/28.11.2012 by Prosenjit.
				if( !header.getXmlPath_file().endsWith(".xml") && !header.getXmlPath_file().endsWith(".XML") ){
					return new String[] { "err"," Please upload appropriate XML file"};
				}
				
			}
			String fileName=key+"_"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath"); ///29.06.2013 added.
			String xmlFilePath=path+fileName;
			//String xmlFilePath=path+"CALINF_9977.xml";			
			
			//String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			//String xsdFilePath=xsdPath+"CALINF-VoyageRegistration.xsd";
			
			//XMLParsingUtility xml = new XMLParsingUtility();
			XmlParser xml = new XmlParser();
			Object obj = xml.parse(xmlFilePath,VoyageRegistration.class);//xml.parse(xmlFilePath,xsdFilePath,VesselPro.class);
			//VoyageRegistration vr=(VoyageRegistration)xml.parse(xmlFilePath,VoyageRegistration.class);
			VoyageRegistration vr=(VoyageRegistration) obj;
			
			
			
//			DocHedr docHeader=(DocHedr) vr.getDocumentHeader();
//			DocRef ref=(DocRef) docHeader.getDocumentReference();
//			DocExDtl exchange=(DocExDtl) docHeader.getDocumentExchangeDetails();		
//			DocDetail docDtl=(DocDetail) vr.getDocumentDetails();
//			VoyageDtl voyge = (VoyageDtl)docDtl.getVoyageDetails();
//			CargoSum cargSum = (CargoSum)voyge.getCargoSummary();	
//			DocSummary docSum=(DocSummary) vr.getDocumentSummary();
			
						
			CALINFHeaderSTEBean headerSt=new CALINFHeaderSTEBean();
			ArrayList<CALINFDetailSTEBean> cargoDetailList=new ArrayList<CALINFDetailSTEBean>();
			
			VoyageRegistration.DocumentHeader docHdr = (VoyageRegistration.DocumentHeader) vr.getDocumentHeader();
			//VoyageDetails voyge = new VoyageDetails();	
			VoyageRegistration.DocumentDetails docDtl = (VoyageRegistration.DocumentDetails) vr.getDocumentDetails();
				VoyageDetails voyge = (VoyageDetails)docDtl.getVoyageDetails();
					CargoSummary cargSum = (CargoSummary)voyge.getCargoSummary();			
					//CargoDetails cargoDtlLst=(CargoDetails) cargSum.getCargoDetails();
					List<CargoDetails> cargoDtlLst= (ArrayList<CargoDetails>) cargSum.getCargoDetails();
					
			VoyageRegistration.DocumentSummary docSum = (VoyageRegistration.DocumentSummary)vr.getDocumentSummary();
			//List<VoyageRegistration.DocumentDetails.VoyageDetails.CargoSummary.CargoDetails> cargoDtlLst
			//List<CargoDetails> cargoDtlLst= (ArrayList<CargoDetails>) cargSum.getCargoDetails();
						
//			ArrayList recList=docHdr.getDocumentExchangeDetails().getReceivingPartyDetails()
//			String pk = ModelUtil.getMaxValPK("PO_TH_CALINF_PCS_ST","CALINF_DOCUMENT_NUMBER", "CAF/", 10);
//			String pk = ModelUtil.getKeyGenXML("CALINF","10","0");
			headerSt.setCalinf_document_number("PCS");
			headerSt.setCalinf_amendment_number("0");
			headerSt.setStatus_flag("S");
			headerSt.setCommon_ref_number(Long.toString(docHdr.getDocumentReference().getCommonRefNumber()));
			headerSt.setRecord_type(voyge.getRecordType());
			headerSt.setVoyage_number(voyge.getVoyageNumber());
			headerSt.setImo_number(String.valueOf(voyge.getIMONumber()));
			//headerSt.setVessel_type(((Short)voyge.getTypeOfVessel()).toString());
			headerSt.setVessel_type(String.valueOf(voyge.getTypeOfVessel()));
			headerSt.setCall_sign(voyge.getCallSign());
			headerSt.setAgent_code(voyge.getSACode());
			headerSt.setLine_mlo_code(voyge.getLineCode());
			headerSt.setTerminal_dock_code(voyge.getDockORTOCode());
			headerSt.setPort_code(voyge.getPortcode());
			headerSt.setExpected_arrival_date_s(voyge.getEDTA());
			headerSt.setExpected_departure_date_s(voyge.getEDTD());
			headerSt.setDeparture_port(voyge.getOriginalPortOfDep());
			headerSt.setLast_port(voyge.getLastPortOfCall());
			headerSt.setExpected_draft(String.valueOf(voyge.getExpectedDraftInMeter()));
			//headerSt.setPurpose_of_visit(String.valueOf(voyge.getPurposeOfvisit()));
			//headerSt.setPurpose_of_visit(((Float)voyge.getPurposeOfvisit()).toString());
			headerSt.setPurpose_of_visit(voyge.getPurposeOfvisit());
			//---- added on 08-12-2016  START
			String pcsCargoCd = voyge.getCargoDesc();
			String cargoDesc = null;
			if(pcsCargoCd!=null && pcsCargoCd.trim().length()>0)
				cargoDesc = getCargoDescInRespectofPCSCode(pcsCargoCd);
			if(cargoDesc!=null && cargoDesc.trim().length()>0)
				headerSt.setCargo_desc(cargoDesc);
			else
				headerSt.setCargo_desc(pcsCargoCd);
				
			headerSt.setCargo_tonnage(voyge.getOtherCargoTonnage());
			//---- added on 08-12-2016  END
			headerSt.setVoyage_type(voyge.getVoyageType());
			headerSt.setShip_operation_type(voyge.getOperationType());
			headerSt.setStatus_foreign_coastal(voyge.getStatus());
			headerSt.setBallast_cargo_bc(voyge.getBallastWithCargo());
			headerSt.setBerthing(((Byte)voyge.getBerthing()).toString());
			headerSt.setBerth_type(voyge.getBerthType());
			headerSt.setDumb_vsl_barge_tug(voyge.getDumbVesselBargeTug());
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			headerSt.setZone_id(header.getZone_id());
			
			int i = 1;
			//for(int i=0;i<cargoDtlLst.;i++)
			for(CargoDetails cargo : cargoDtlLst  )
			{
				//CargoDetailsPojo cargo=(CargoDetailsPojo) cargoDtlLst[i];
				CALINFDetailSTEBean detail=new CALINFDetailSTEBean();
								
				detail.setRecord_type(cargo.getRecordType());
				//detail.setCargo_type(((Byte)cargo.getTypeOfCargo()).toString());				
				detail.setCargo_type(cargo.getTypeOfCargo());
				//pk
				detail.setCalinf_document_number(headerSt.getCalinf_document_number());
				detail.setCalinf_amendment_number(headerSt.getCalinf_amendment_number());
				detail.setCalinf_dtl_srl_no(Integer.toString(i++));
				//pk
				detail.setCreated_by(headerSt.getCreated_by());
				detail.setCreated_on(headerSt.getCreated_on());
				
				cargoDetailList.add(detail);
			}
			
//			CALINFDetailSTEBean detail=new CALINFDetailSTEBean();
//			
//			detail.setRecord_type(cargoDtlLst.getRecordType());
//			//detail.setCargo_type(((Byte)cargo.getTypeOfCargo()).toString());				
//			detail.setCargo_type(cargoDtlLst.getTypeOfCargo());
//			//pk
//			detail.setCalinf_document_number(headerSt.getCalinf_document_number());
//			detail.setCalinf_amendment_number(headerSt.getCalinf_amendment_number());
//			detail.setCalinf_dtl_srl_no(Integer.toString(0));
//			//pk
//			cargoDetailList.add(detail);
			
			if(cargoDetailList.size() > 0)
				headerSt.setCalinfDetailEBean(cargoDetailList);
			
			em.persist(headerSt);
			em.flush();
		
			// Added By Ayan
			String documentNumber=callProcedure("CALINF").toString();
			
			CALINFHeaderLTEBean calinfHeaderEBean = new CALINFHeaderLTEBean();
			
			calinfHeaderEBean = em.find(CALINFHeaderLTEBean.class,new CALINFHeaderPk(documentNumber,"0"));
			
			if(calinfHeaderEBean.getStatus_flag().equals("S"))
				this.generateXml(calinfHeaderEBean); 
			
			// Added By Ayan
			
			return new String[] {"success", headerSt.getCalinf_document_number()};
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}
	
	
	private Object callProcedure(String messageName)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;

		try {
			cs = conn.prepareCall("{call XML_PROCESS_DATA.FIND_XML_WISE_TAB_PROC(?,?)}");
			cs.setString(1, messageName);
			cs.registerOutParameter(2, Types.VARCHAR);
			cs.execute();
			
			String documentNumber = cs.getString(2);
			
			return documentNumber;
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			try {
				cs.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

			try {
				conn.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}
		}
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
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
		String vcn = (String)ob[0];
		String imoNO = (String)ob[1];
		String vesselName = (String)ob[2];
		String vesselType = (String)ob[3];	
		String agentName = (String)ob[4];
		String expectedArrivalDate = (String)ob[5];
		//String purposeOfVisit = (String)ob[5];
		String statusFlag = (String)ob[6];	
		String vslNo=(String)ob[7];	 //Priyanka added for resolving a bug as per in struction of suvashis da @ 02-04-2013
		
		vcn  = "%" + (String)ob[0].toUpperCase() + "%";
		imoNO  = "%" + (String)ob[1].toUpperCase() + "%";
		vesselName  = "%" + (String)ob[2].toUpperCase() + "%";
		vesselType  = "%" + (String)ob[3].toUpperCase() + "%";
		agentName  = "%" + (String)ob[4].toUpperCase() + "%";
		expectedArrivalDate  = "%" + (String)ob[5].toUpperCase() + "%";
		//purposeOfVisit  = "%" + (String)ob[5].toUpperCase() + "%";
		statusFlag = "%" + (String)ob[6].toUpperCase() + "%";
		vslNo= "%" + (String)ob[7].toUpperCase() + "%";//Priyanka added for resolving a bug as per in struction of suvashis da @ 02-04-2013
		String zoneId=ob[9].toString(); 
		
		Query query = null;
		
		String 	q =(" select calinv_vcn, imo_number, vessel_name, vsl_type_name, agent_nm, expected_arrival_date, "+
					" status_flag, calinf_document_number, calinf_amendment_number,vessel_no from "+
					" ( "+
					" SELECT (select nv.calinv_vcn from PO_T_CALINV_PCS nv where nv.CALINV_AMENDMENT_NUMBER = '0' "+
					" and nv.CALINF_DOCUMENT_NUMBER = c.CALINF_DOCUMENT_NUMBER "+
					" and nv.CALINV_AMENDMENT_NUMBER = c.CALINF_AMENDMENT_NUMBER) as calinv_vcn, "+
					" c.imo_number, v.vessel_name, v.vsl_type_name, a.agent_nm, c.expected_arrival_date, "+
					" c.status_flag, c.calinf_document_number, c.calinf_amendment_number,c.vessel_no , c.ZONE_ID "+
					" FROM PO_TH_CALINF_PCS c, PO_MH_AGENT a, PO_M_TABDET_PCS t, PO_CALINF_VESSTYPE_VW v "+
					"  WHERE c.purpose_of_visit = t.short_name "+
					"  AND t.tabtype= ?8 "+
					"  AND c.agent_code = a.party_cd "+
					"  AND c.imo_number = v.imo_number "+
					//"  AND c.vessel_type = v.vessel_type_code "+		//commented on 29.06.2013, as instructed by Subhabrata da, for PCS implementation.
					"  ) "+
					"  where UPPER(NVL(calinv_vcn,' ')) LIKE ?1 "+
					"  AND UPPER(NVL(imo_number,' ')) LIKE ?2 "+
					"  AND UPPER(NVL(vessel_name,' ')) LIKE ?3 "+
					"  AND UPPER(NVL(vsl_type_name,' ')) LIKE ?4 "+
					"  AND UPPER(NVL(agent_nm,' ')) LIKE ?5 "+
					"  AND UPPER(NVL(TO_CHAR(expected_arrival_date,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?6 "+
					"  AND UPPER(NVL(vessel_no,' ')) LIKE ?7 "+
					"  AND zone_id=NVL(?9,'ZONE/1') "+
					"  ORDER BY calinv_vcn desc " ); 
			
			query = em.createNativeQuery(q);	
			
			query.setParameter(1,vcn );
			query.setParameter(2, imoNO);
			query.setParameter(3, vesselName);
			query.setParameter(4, vesselType);
			query.setParameter(5, agentName);
			query.setParameter(6, expectedArrivalDate);
			query.setParameter(7, vslNo);
			query.setParameter(8, "8025");
			query.setParameter(9, zoneId); //Priyanka added for resolving a bug as per in struction of suvashis da @ 02-04-2013
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			CALINFHeaderEBean calinfHdr=new CALINFHeaderEBean();
			if(result[0]!=null)
				calinfHdr.setVcn(result[0].toString());
			if(result[1]!=null)
				calinfHdr.setImo_number(result[1].toString());
			if(result[2]!=null)
				calinfHdr.setVslName(result[2].toString());
			if(result[3]!=null)
				calinfHdr.setVslTypeName(result[3].toString());
			if(result[4]!=null)
				calinfHdr.setAgentName(result[4].toString());
			//calinfHdr.setExpected_arrival_date_s(result[3].toString());
			//calinfHdr.setExpected_arrival_date((Date)result[5]);
			if(result[5]!=null)
				calinfHdr.setExpected_arrival_date_s(ModelUtil.dateTimeToString((Date)result[5]));
		//	calinfHdr.setDescript(result[5].toString());						
			calinfHdr.setStatus_flag(result[6].toString());
			
			calinfHdr.setCalinf_document_number(result[7].toString());			//Pk field
			calinfHdr.setCalinf_amendment_number(result[8].toString());
			
			if(calinfHdr.getStatus_flag().equalsIgnoreCase("D"))
				calinfHdr.setStatusDesc("Draft");
			else if(calinfHdr.getStatus_flag().equalsIgnoreCase("S"))
				calinfHdr.setStatusDesc("Submit");
			
			calinfHdr.setVessel_no((String)result[9]);
				
			newList.add(calinfHdr);
		}
		
		return newList;
		//return resultList;
		
   		}
   	
   	@SuppressWarnings({ "unchecked", "rawtypes" })
	private void generateXml(CALINFHeaderLTEBean calinfHeader)
   	{
   		DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
   		DateFormat ddMMyyyyHHmmss = new SimpleDateFormat("ddMMyyyyHHmmss");
   		String s="SELECT distinct c FROM CALINVEBean c WHERE c.calinf_document_number=?1 AND c.calinv_amendment_number=?2";
   		
   		
   		String pcs_party_cd = null;
   		Query queryAg = em.createQuery("SELECT a.pcs_party_cd from AgentRegistrationEBean a where a.party_cd=?1");
   		queryAg.setParameter(1, calinfHeader.getAgent_code());
   		List listAg =  queryAg.getResultList();
   		if(listAg.size()>0){
   			pcs_party_cd = (String)listAg.get(0);
   		}
   		
   		queryAg.getResultList().get(0);
   		
   		
   		Query query = em.createQuery(s);
   		query.setParameter(1, calinfHeader.getCalinf_document_number());
   		query.setParameter(2, calinfHeader.getCalinf_amendment_number());
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if(resultList.size() > 0 )
		{
			
			CALINVEBean c=(CALINVEBean) resultList.get(0);
		
			CALINVPojo calinv=new CALINVPojo();
			
			calinv.setRecordType("A");		// c.getRecord_type() modified on 01.07.2013,instructed by Subhabrata da.
			calinv.setVCN(c.getCalinv_vcn());
			calinv.setIMONumber(c.getImo_number());
			calinv.setCallSign(c.getCall_sign());
			calinv.setVoyageNumber(c.getVoyage_number());
			calinv.setVesselType(calinfHeader.getVessel_type());
			
			calinv.setSACode(calinfHeader.getAgent_code());// doubt
			calinv.setLineCode(calinfHeader.getLine_mlo_code());
			
			calinv.setDockORTOCode(calinfHeader.getTerminal_dock_code());// doubt
			calinv.setPortcode(calinfHeader.getPort_code());
			
			//c.getExpected_arrival_date() changed on 03.07.2013,instructed  by Subhabrata da.
			try {
				calinv.setEDTA(ddMMyyyy.format(calinfHeader.getExpected_arrival_date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			//c.getExpected_departure_date() changed on 03.07.2013,instructed  by Subhabrata da.
			try {
				calinv.setEDTD(ddMMyyyy.format(calinfHeader.getExpected_departure_date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			//calinv.setServiceName(c.getService_name());  /// blocked on 03.07.2013,as instrcuted by Subhabrata da.
			
			//calinv.setAllotmentDate("23112012");// doubt
			try {
				calinv.setAllotmentDate(ddMMyyyy.format(new Date()));// modified on 01.07.2013,instructed by Subhabrata da.
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			//
			VesselCallNumber main=new VesselCallNumber();
			// Document Header
			CALINVHeaderPojo docHead=new CALINVHeaderPojo();
			// Document Reference 
			CALINVDocumentReferencePojo docRef=new CALINVDocumentReferencePojo();
			docRef.setDocumentType("CALINV");
			docRef.setDocumentName("Allotment of VCN");			// ALLOTMENTOFVCN modified on 01.07.2013,instructed by Subhabrata da.
			docRef.setDocumentNumber(calinfHeader.getCommon_ref_number());	// modified on 01.07.2013,instructed by Subhabrata da.
			docRef.setCommonRefNumber(calinfHeader.getCommon_ref_number()); 
			docRef.setMessageType("9");						// F modified on 01.07.2013,instructed by Subhabrata da.
			docRef.setSenderID("tutpt001");						// TUT1 modified on 01.07.2013,instructed by Subhabrata da.
			// Document Reference 
			// Document Exchange Details
			CALINVDocumentExchangeDetailsPojo docEx=new CALINVDocumentExchangeDetailsPojo();
			
			
			ArrayList recPartyList=new ArrayList();
			recPartyList.add(pcs_party_cd.toLowerCase());		//lowercase on 03.07.2013,instrcuted by Subhabrata da.
			
			
			ArrayList nocPartyList=new ArrayList();
			nocPartyList.add(new StringBuffer("pcst006"));
			
			
			docEx.setReceivingPartyDetails(recPartyList);
			docEx.setNotifyPartyDetails(nocPartyList);
			
			
//			docEx.setReceivingPartyDetails(recParty);
//			docEx.setNotifyParty(nocParty);
			// Document Exchange Details
			docHead.setDocumentExchangeDetails(docEx);
			docHead.setDocumentReference(docRef);
			// Document Header
			
			//headerPojo.setCargoDetailPojoList(cargoDetailList);
			CALINVDocumentDetailsPojo docDetail=new CALINVDocumentDetailsPojo();
			
			docDetail.setVoyageDetails(calinv);
			
			CALINVCDocumentSummaryPojo docSummary = new CALINVCDocumentSummaryPojo();
			try {
				docSummary.setIssuedDateTime(ddMMyyyyHHmmss.format(new Date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			//docSummary.setIssuedDateTime("11222012");
			
			main.setDocumentHeader(docHead);
			main.setDocumentDetails(docDetail);
			main.setDocumentSummary(docSummary);
			
			//
			@SuppressWarnings("static-access")
			XStream xstream = this.getXstreamObject();

			xstream.alias("VesselCallNumber", VesselCallNumber.class);
			xstream.alias("DocumentHeader", CALINVHeaderPojo.class);
			xstream.alias("DocumentReference", CALINVDocumentReferencePojo.class);
			xstream.alias("ReceivingParty", String.class);
			xstream.alias("NotifyParty", StringBuffer.class);
//			xstream.addImplicitCollection(CALINVDocumentExchangeDetailsPojo.class, "ReceivingPartyDetails");
//			xstream.alias("ReceivingPartyDetails", CALINVRecPartyDetailsPojo.class);
//			xstream.addImplicitCollection(CALINVDocumentExchangeDetailsPojo.class, "NotifyPartyDetails");
		
			xstream.alias("NotifyPartyDetails", CALINVNotPartyDetailsPojo.class);

			xstream.alias("VoyageDetails", CALINVPojo.class);
			
			String createdXML = xstream.toXML(main);
			
			/** below xml type changed as instructed by suvashis da. **/
			StringBuffer wrapper = new StringBuffer(
					"<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n");
			wrapper.append(createdXML);		
			String strxml = wrapper.toString();
			System.out.println(wrapper);
			
			String timeStamp=ddMMyyyyHHmmss.format(new Date());
			
			//String fileName = "CALINV"+c.getCalinv_vcn()+timeStamp+".xml";
			/** CALINV name has been modified on 03.07.2013,as instructed by Subhabrata da. **/
			
			StringBuffer serial = new StringBuffer(calinfHeader.getCalinf_document_number().substring(4, 10));
			serial.insert(0, "0");
			
			String fileName = "CALINV_"+serial+".xml";
			
			String dirName = EjbProperties
					.getProperty(EjbProperties.PROJ_SERVER_PCSMESSAGE_OUTBOX_DIR);
			
			File dir = new File(dirName);
			if (dir.exists()) {
				System.out.println("Directory already exists");

			} else {
				System.out.println("New Directory creation");
				dir.mkdirs();
			}
			File actualFile = new File(dir, fileName);
			
			try {
			if (actualFile.createNewFile())
				System.out.println("File is created");
			
				BufferedWriter out = new BufferedWriter(new FileWriter(
						actualFile));
				
				out.write(strxml);
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
				
			}
			
			
		}
   	}
   	
   	public static XStream getXstreamObject(){
		XmlFriendlyReplacer replacer = new XmlFriendlyReplacer("ddd", "_");
		XStream xstream = new XStream(new DomDriver("UTF-8", replacer));
		
		xstream.registerConverter(new FloatConverter());
		xstream.registerConverter(new StringConverter());
		
		xstream.registerConverter(new DoubleConverter());

		xstream.registerConverter(new IntConverter());
		
		xstream.registerConverter(new DateConverter());
		xstream.registerConverter(new BooleanConverter());
		xstream.registerConverter(new ByteConverter());
		
		xstream.registerConverter(new LongConverter());
		
		return xstream;

	}
   	
   	//PRIYANKA STARTS AS PER INSTRUCTION OF SVASHIS DA //
   	
   	/*********************************************************************
	*
	* Method Name:			lookupCargo
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object lookupCargo(Object obj) {
		
		Query query = em.createQuery("SELECT c "
									+"FROM  CargoEBean c "
									+"order by c.cargo_cd_desc");
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
	}
	//---- added on 08-12-2016  START
	@SuppressWarnings("unchecked")
	@Override
	public String getCargoDescInRespectofPCSCode(String pcsCargoCode) {
		
		Query query = em.createQuery("SELECT c.cargo_cd_desc "
									+"FROM  CargoEBean c "
									+"WHERE pcs_cargo_cd = '"+pcsCargoCode+"' "
									+"order by c.cargo_cd_desc");
			
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String cargoDesc = null;
		if(resultList!=null && resultList.size()>0)
			cargoDesc = (String) query.getResultList().get(0);
		
		
		return cargoDesc;
		
	}
	//---- added on 08-12-2016  END
	
	
	@Override
	@SuppressWarnings("unchecked")
	public String lookupPort(String[] param){
		String sql = 
		"SELECT T.MAN_PORT_CD,T.PORT_NM,C.COUNTRY_NAME,T.PORT_CD,T.PCS_PORT_CD FROM VS_M_PORT T, VS_M_COUNTRY C WHERE T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM";
		
		Query q = em.createNativeQuery(sql);
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer(); 
		for(Object[] oba:list){
			for(Object ob:oba){
				sb.append(",,");
				if(ob!=null)sb.append(ob);
			}
		}
		String ret = "Port Code:80,,Port Name:200,,Country Name:200,,PCD:0,,PCSCD:0####"+sb.substring(2);
		return ret;
	}

	
	
	

}
