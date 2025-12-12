package model.equipment.application.equipmentRequisition;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import com.thoughtworks.xstream.XStream;

import model.agent.master.registration.AgentBankDetailsEBean;
import model.equipment.application.equipmentAllocation.EquipmentServicePojo;
import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import model.equipment.master.equipdetails.EquipmentDetailsDetailEBean;
import model.util.ModelUtil;
import model.vessel.transaction.vesselAssessment.VesselAssessmentEBean;

/**
 * Session Bean implementation class ResourceIndentEquipmentSBean
 */
@Stateless
public class ResourceIndentEquipmentSBean implements ResourceIndentEquipmentSBeanRemote, ResourceIndentEquipmentSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public ResourceIndentEquipmentSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
    
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ResourceIndentHeaderEBean  resourceIndentHeaderEBean = (ResourceIndentHeaderEBean)obj;
		
       try {
			
//			String resourceIndentId = ModelUtil.getMaxValPK("EQ_TH_RESOURCE_INDENT","RESOURCE_INDENT_ID","RI/",10);
    	    /* Changes done by Rittwika on 18-10-2012 as per instruction by Subhojit Saha */
    	    String resourceIndentId = getMaxPK("EQA");
			int maxSrlNo = getSrlNo(resourceIndentId);	
			maxSrlNo--;
			
			resourceIndentHeaderEBean.setResource_indent_id(resourceIndentId);
						
			// Detail			
			if(resourceIndentHeaderEBean.getResourceIndentDeatil() != null)
			{
				ArrayList resourceIndentEquipDetaillList = (ArrayList)resourceIndentHeaderEBean.getResourceIndentDeatil();
				for(int srl = 0;resourceIndentEquipDetaillList != null && srl < resourceIndentEquipDetaillList.size();srl++)
				{
					ResourceIndentEquipmentDetailEBean resourceIndentEquipmentDetailEBean = (ResourceIndentEquipmentDetailEBean)resourceIndentEquipDetaillList.get(srl);					
					resourceIndentEquipmentDetailEBean.setResource_indent_id(resourceIndentHeaderEBean.getResource_indent_id());	
					resourceIndentEquipmentDetailEBean.setEquip_srl_no(String.valueOf(++maxSrlNo));
					resourceIndentEquipmentDetailEBean.setCreated_by(resourceIndentHeaderEBean.getCreated_by());
					resourceIndentEquipmentDetailEBean.setCreated_on(new Date());
				}
			}
			em.persist(resourceIndentHeaderEBean);
			em.flush();
			
			return new String[] { "success",resourceIndentHeaderEBean.getResource_indent_id()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	
	  /*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		16-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To edit a record in DataBase.
		*
		********************************************************************/	
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		ResourceIndentHeaderEBean  resourceIndentHeaderEBean = (ResourceIndentHeaderEBean) obj;
		System.out.println("resourceIndentHeaderEBean.getCalinv_amendment_number()="+resourceIndentHeaderEBean.getCalinv_amendment_number());
		
		
		try{			
			String resourceIndentId = resourceIndentHeaderEBean.getResource_indent_id();
			int maxSrlNo = getSrlNo(resourceIndentId);
			maxSrlNo--;
			
			//Details
			ArrayList resourceIndentEquipmentDetailslList = (ArrayList)resourceIndentHeaderEBean.getResourceIndentDeatil();
			if(resourceIndentEquipmentDetailslList != null)
			{	
				for(int srl = 0;resourceIndentEquipmentDetailslList !=null && srl < resourceIndentEquipmentDetailslList.size();srl++)
				{					
					ResourceIndentEquipmentDetailEBean resourceIndentEquipmentDetailEBean = (ResourceIndentEquipmentDetailEBean)resourceIndentEquipmentDetailslList.get(srl);
					
					if(resourceIndentEquipmentDetailEBean.getResource_indent_id() == null || resourceIndentEquipmentDetailEBean.getResource_indent_id().equals(""))
					{					
						resourceIndentEquipmentDetailEBean.setResource_indent_id(resourceIndentId);
						resourceIndentEquipmentDetailEBean.setEquip_srl_no(String.valueOf(++maxSrlNo));
						resourceIndentEquipmentDetailEBean.setModified_by(resourceIndentHeaderEBean.getCreated_by());
						resourceIndentEquipmentDetailEBean.setModified_on(new Date());						
					}
				}// end of for loop.
			}// end of if block.
			
			
		
			/*
			 * ******************************IMPLEMENTING WEB SERVICE:STARTS ***************************************		
			 */
//				// Subhajit:starts
			if(resourceIndentHeaderEBean.getStatus().equals("C"))
			{	
							List<EquipmentServicePojo> EquipmentServicePojolist = new ArrayList<EquipmentServicePojo>();
							ArrayList<Object>freeList=(ArrayList<Object>)sendCancelStatus(resourceIndentId);
							if(freeList != null)
				   			{	
				   				for(int srl = 0;freeList !=null && srl < freeList.size();srl++)
				   				{					
				   					ResourceEquipmentAllocationDOFDEBean resourceEquipmentAllocationDOFDEBean = (ResourceEquipmentAllocationDOFDEBean)freeList.get(srl);
				   					
				   					if(resourceEquipmentAllocationDOFDEBean.getResource_indent_id() != null )
				   					{	
				   						
				   						
				   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getEquip_type_cd());
				   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getEquipTypeDesc());
				   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getStart_time_s());
				   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getEnd_time_s());
				   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getLocation_cd_desc());
				   						System.out.println(srl+": "+"Status:"+"FRE");
							
							
										EquipmentServicePojo row = new EquipmentServicePojo(); 
										String startDateTime = resourceEquipmentAllocationDOFDEBean.getStart_time_s() ;
										String endDateTime = resourceEquipmentAllocationDOFDEBean.getEnd_time_s();
										
									/// for Start Date-----------------------------------------------------------------	
										System.out.println("startTime :"+ startDateTime);
										Date startdate=null;
										// DateFormat formatterYYYYMMDD = new SimpleDateFormat("yyyyMMdd HHmmss");
										SimpleDateFormat sdfSource = new SimpleDateFormat("dd-MM-yy HH:mm");
										 SimpleDateFormat sdfdestination = new SimpleDateFormat("yyyyMMdd HHmmss");
										try {
											startdate = sdfSource.parse(startDateTime);
										} catch (ParseException e) {
										}
										
										System.out.println("123456");
										 String date=sdfdestination.format(startdate);
										 System.out.println("equipType :"+ date);
									//---------------------------end-------------------------------	  
										 
										/// for End Date-----------------------------------------------------------------	
											System.out.println("startTime :"+ startDateTime);
											Date enddate=null;
											// DateFormat formatterYYYYMMDD = new SimpleDateFormat("yyyyMMdd HHmmss");
											SimpleDateFormat sdfSource1 = new SimpleDateFormat("dd-MM-yy HH:mm");
											 SimpleDateFormat sdfdestination1 = new SimpleDateFormat("yyyyMMdd HHmmss");
											try {
												enddate = sdfSource1.parse(endDateTime);
											} catch (ParseException e) {
											}
											
											System.out.println("123456");
											 String date1=sdfdestination1.format(enddate);
											 System.out.println("equipType :"+ date1);
										//---------------------------end-------------------------------	  
										
											String startDate= date.substring(0, 8); System.out.println("startDate :"+ startDate);
											String endDate=date1.substring(0, 8);System.out.println("endDate :"+ endDate);
											String startTime=date.substring(9); System.out.println("startTime :"+ startTime);
											String endTime=date1.substring(9); System.out.println("endTime :"+ endTime);
																
										row.setEQUIPMENT_NUMBER(resourceEquipmentAllocationDOFDEBean.getEquip_no());
										row.setLOCATION(resourceEquipmentAllocationDOFDEBean.getLocation_cd_desc());
										row.setVALID_FROM(startDate);
										row.setVALID_FROM_TIME(startTime);
										row.setVALID_TO(endDate);
										row.setVALID_TO_TIME(endTime);
										row.setSTATUS("CAN");
										
										EquipmentServicePojolist.add(row);
										
										  
										
										
									//	resourceEquipmentAllocationDOFDEBean.setZone_id("ZONE/1");  // zone_id to be added
									}
								}// end of for loop.
							}// end of if block.
							
							XStream xstream = new XStream();
						xstream.alias("EquipmentServiceDetails", EquipmentServicePojo.class);
						xstream.alias("EquipmentService", List.class);
						String createdXML = xstream.toXML(EquipmentServicePojolist);
						StringBuffer wrapper = new StringBuffer(
								"<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n");
						wrapper.append(createdXML);	
						System.out.println(createdXML);
						String strxml = wrapper.toString();
						//String url="http://10.1.11.188:8000/sap/bc/zcl_equi_update?sap-client=180";
						String url="http://10.1.11.191:8000/sap/bc/zcl_equi_update?sap-client=300";
						ModelUtil.pushXmlTruRestClient(url ,strxml);
						
		}
			// Subhajit ends
			
		    /*
			 * ******************************IMPLEMENTING WEB SERVICE :ENDS ***************************************		
			 */

			em.merge(resourceIndentHeaderEBean);
			em.flush();
			return new String[] { "success", resourceIndentId};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.		
	}

	/*********************************************************************
	*
	* Method Name:			sendCancelStatus
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To send Cancel Status.
	*
	********************************************************************/
	 public Object sendCancelStatus(String resourceIndentId) {                       

         

		 Query query = em.createQuery(" SELECT r FROM ResourceEquipmentAllocationDOFDEBean r  "

		                              + " WHERE r. resource_indent_id ='"+ resourceIndentId+"' " );
                     @SuppressWarnings("unchecked")
                     ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		             return resultList;  
    }
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		16-MAY-2012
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
			if(((String[])obj).length == 1)
			{
				ResourceIndentHeaderEBean  resourceIndentHeaderEBean = em.find(ResourceIndentHeaderEBean.class, ((String[])obj)[0]);
				
				if(resourceIndentHeaderEBean != null)
				{
				  em.remove(resourceIndentHeaderEBean);
				}
			}
			else 
			{
				ResourceIndentEquipmentDetailEBean resourceIndentEquipmentDetailEBean = em.find(ResourceIndentEquipmentDetailEBean.class,new ResourceIndentEquipmentDetailPK(
	                        ((String[])obj)[0],((String[])obj)[1]));
				if(resourceIndentEquipmentDetailEBean != null)
				{
					em.remove(resourceIndentEquipmentDetailEBean);
				}
			}		
			// end of outer most if-else block.
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;		
	}

	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
        String ob = (String)obj;	

		Query query = em.createQuery(" SELECT r FROM ResourceIndentHeaderEBean r where r.created_by='" + ob + "' ORDER BY r.created_on DESC ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			showEquipmentApproval
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Equipment approval Page
	*
	********************************************************************/
	
	@Override
	public Object showEquipmentApproval() {
		// TODO Auto-generated method stub	

		Query query = em.createQuery(" SELECT r FROM ResourceIndentHeaderEBean r WHERE r.status = 'S' ORDER BY r.created_on DESC ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			showEquipmentApplicationCancellation
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Equipment Application Cancellation Page
	*
	********************************************************************/
	
	@Override
	public Object showEquipmentApplicationCancellation() {
		// TODO Auto-generated method stub	
		ArrayList<Object> resultList = new ArrayList<Object>();
		Query query = em.createQuery(" SELECT r FROM ResourceIndentHeaderEBean r WHERE r.status in ('S','A','T','C','N') ORDER BY r.created_on DESC ");
		try{			
			resultList = (ArrayList<Object>) query.getResultList();
		}catch (Exception e) {
			resultList = null;
		}
		

		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			showEquipmentApplicationCancellationApproval
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Equipment Application Cancellation Approval Page
	*
	********************************************************************/
	
	@Override
	public Object showEquipmentApplicationCancellationApproval() {
		// TODO Auto-generated method stub	

		Query query = em.createQuery(" SELECT r FROM ResourceIndentHeaderEBean r WHERE r.status = 'T' ORDER BY r.created_on DESC ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}

	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ResourceIndentHeaderEBean  resourceIndentHeaderEBean  = new ResourceIndentHeaderEBean();
		resourceIndentHeaderEBean = em.find(ResourceIndentHeaderEBean.class, (String) obj);
		
		ModelUtil.loadData(resourceIndentHeaderEBean.getResourceIndentDeatil());
	
		return resourceIndentHeaderEBean;		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateVCNLookup
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateVCNLookup() {
		//Query query = em.createQuery(" SELECT c FROM CALINVEBean c WHERE c.status_flag = ?1 order by approved_reject_on desc" );
	  //  query.setParameter(1, "S");
		
		/*Query query = em.createQuery(" SELECT e FROM EquipmentVcnIndentVWEBean e ORDER BY e.vessel_no DESC " );
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;*/
		
		Query query = em.createNativeQuery(" SELECT e.VESSEL_NO,e.VESSEL_NAME,e.AGENT_NM,"+
                " e.CALINV_AMENDMENT_NUMBER,e.PARTY_CD,e.CALINV_VCN "+
                " FROM EQ_VCN_INDENT_VW e ORDER BY e.vessel_no DESC " );

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
		Object[] result=(Object[]) resultList.get(i);
		
		EquipmentVcnIndentVWEBean hdr=new EquipmentVcnIndentVWEBean();
		if(result[0]!=null)
			hdr.setVessel_no(result[0].toString());
		if(result[1]!=null)
			hdr.setVessel_name(result[1].toString());
		if(result[2]!=null)
			hdr.setAgent_nm(result[2].toString());
		if(result[3]!=null)
			hdr.setCalinv_amendment_number(result[3].toString());
		if(result[4]!=null)
			hdr.setParty_cd(result[4].toString());
		if(result[5]!=null)
			hdr.setCalinv_vcn(result[5].toString());
		
		newList.add(hdr);
		}
		return newList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateAgentLookup
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateAgentLookup() {
		Query query = em.createQuery(" SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 " );
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateAgentDetailLookup
	* Date of Creation:		04-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateAgentDetailLookup(String agentCategory) {
		// Query query = em.createQuery(" SELECT a FROM AgentBankDetailsEBean a WHERE a.del_flag = ?1 AND a.agent_category = ?2 " );
		Query query = em.createQuery(" SELECT a FROM AgentRegistrationEBean a,AgentBankDetailsEBean b WHERE a.del_flag = ?1 AND b.agent_category = ?2 AND a.party_cd = b.party_cd ORDER BY a.agent_nm " );
	    query.setParameter(1, "N");
	    query.setParameter(2, agentCategory);
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateAgentCategoryLookup
	* Date of Creation:		04-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateAgentCategoryLookup() {
		//Query query = em.createQuery(" SELECT DISTINCT a.agent_category, DECODE(a.agent_category,'CH','CH---Cargo handling','SV','SV---Stevedor','ST','ST---Steeming',a.agent_category)  FROM AgentBankDetailsEBean a WHERE a.del_flag = ?1 " );
		String sql="SELECT Distinct a.agent_category, decode(a.agent_category,'CH','CH---Cargo Handling','SV','SV---Stevedor','ST','ST---Steamer',a.agent_category)  FROM PO_MD_AGENT_BANK a WHERE a.del_flag = ?1 ";
		Query query = em.createNativeQuery(sql);
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
	
	ArrayList<AgentBankDetailsEBean> newList = new ArrayList<AgentBankDetailsEBean>();
	
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		AgentBankDetailsEBean agentBankDetailsEBean=new AgentBankDetailsEBean();		
		
		agentBankDetailsEBean.setAgent_category(result[0].toString());
		agentBankDetailsEBean.setAgent_category_desc(result[1].toString());			
		newList.add(agentBankDetailsEBean);			
	}
		
	return newList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateEquipmentTypeLookup
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateEquipmentTypeLookup() {
		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.del_flag = ?1 AND e.equip_type_cd IN ('C') " );
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateEquipmentSubTypeLookup
	* Date of Creation:		17-DECEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateEquipmentSubTypeLookup(String eqTypeCd) {
	/*	Query query = em.createQuery(" SELECT DISTINCT e.sub_type_cd,e.sub_type_desc FROM EquipmentDetailsDetailEBean e WHERE e.equip_type_cd = ?1 AND e.del_flag = ?2 " );
	    query.setParameter(1, eqTypeCd);
	    query.setParameter(2, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> oldResultList = (ArrayList<Object>) query.getResultList();
	
	ArrayList<EquipmentDetailsDetailEBean> resultList = new ArrayList<EquipmentDetailsDetailEBean>();
	
	for(int i=0;i<oldResultList.size();i++){		
		EquipmentDetailsDetailEBean eqDetEBean = new EquipmentDetailsDetailEBean();
		eqDetEBean.setSub_type_cd(oldResultList.get(i).toString());
		eqDetEBean.setSub_type_desc(oldResultList.get(i).toString());
		resultList.add(eqDetEBean);
	}
	*/
	ResultSet rs = null; 
	Connection con = null;	
	ArrayList<EquipmentDetailsDetailEBean> resultList = new ArrayList<EquipmentDetailsDetailEBean>();
	try {
	con = ModelUtil.getDSConnection();
	Statement st=null;
	st=con.createStatement();			

	String str= "SELECT DISTINCT e.sub_type_cd,e.sub_type_desc FROM EQ_MD_EQUIP_DETAILS e WHERE e.equip_type_cd = '" + eqTypeCd +"' AND e.del_flag = 'N' ";
	
	rs= st.executeQuery(str);	
	
	
	
	while(rs.next()){
		EquipmentDetailsDetailEBean eqDetEBean = new EquipmentDetailsDetailEBean();
		eqDetEBean.setSub_type_cd(rs.getString("sub_type_cd"));
		eqDetEBean.setSub_type_desc(rs.getString("sub_type_desc"));
		resultList.add(eqDetEBean);
	}
	
	rs.close();
	con.close();
	}catch (Exception e) {
		e.printStackTrace();
	}

	return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSrlNo
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate Srl No 
	*
	********************************************************************/
	
	public int getSrlNo(String colName) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		int srl = 0;

		try {
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GENERATE_SRL_NO_FN(?)}");
			cs.registerOutParameter(1, Types.INTEGER);
			cs.setString(2, colName);
			cs.execute();			
			srl = cs.getInt(1);
			return srl;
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
		return srl;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		07-JULY-2012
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
		
		String resource_indent_id = "%" + (String)ob[0].toUpperCase() + "%";	
		String resource_indent_date_s = "%" + (String)ob[1]+ "%";
		String vesselName = "%" + (String)ob[2].toUpperCase() + "%";
		String sa_agent_name = "%" + (String)ob[3].toUpperCase() + "%";
		String stevedor_agent_name = "%" + (String)ob[4].toUpperCase() + "%";
		String statusDesc = "%" + (String)ob[5].toUpperCase() + "%";	
		String userId = (String)ob[6];

			query = em.createQuery(" SELECT r " 
							+ " FROM ResourceIndentHeaderEBean r,AgentRegistrationEBean a,EquipmentVcnIndentVWEBean e "	
							+ " WHERE UPPER(r.resource_indent_id) LIKE ?1 " 
							+ " AND TO_CHAR(r.resource_indent_date, 'DD-MM-YYYY') LIKE ?2 "
							+ " AND UPPER(NVL(e.vessel_name,' ')) LIKE ?3 "
							+ " AND UPPER(NVL(e.agent_nm,' ')) LIKE ?4 "
							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "
							+ " AND UPPER(DECODE(r.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel','T','Want to be Cancelled','N','Cancel Rejection')) LIKE ?6 "
							+ " AND r.stevedor_agent = a.party_cd "
							+ " AND r.vcn = e.calinv_vcn "
						//	+ " AND r.calinv_amendment_number = e.calinv_amendment_number "
							+ " AND r.created_by='" + userId + "' "
							+ " ORDER BY r.resource_indent_id desc ");	
			
			query.setParameter(1, resource_indent_id);
			query.setParameter(2, resource_indent_date_s);
			query.setParameter(3, vesselName);
			query.setParameter(4, sa_agent_name);
			query.setParameter(5, stevedor_agent_name);
			query.setParameter(6, statusDesc);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShowEquipmentApplicationCancellation
	* Date of Creation:		07-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShowEquipmentApplicationCancellation(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		Query query = null;
		
		String resource_indent_id = "%" + (String)ob[0].toUpperCase() + "%";	
		String resource_indent_date_s = "%" + (String)ob[1]+ "%";
		String vcn = "%" + (String)ob[2].toUpperCase() + "%";
		String sa_agent_name = "%" + (String)ob[3].toUpperCase() + "%";
		String stevedor_agent_name = "%" + (String)ob[4].toUpperCase() + "%";
		String statusDesc = "%" + (String)ob[5].toUpperCase() + "%";
		String userId = (String)ob[6];

			query = em.createQuery(" SELECT r " 
							+ " FROM ResourceIndentHeaderEBean r,AgentRegistrationEBean a,EquipmentVcnIndentVWEBean e "	
							+ " WHERE UPPER(r.resource_indent_id) LIKE ?1 " 
							+ " AND TO_CHAR(r.resource_indent_date, 'DD-MM-YYYY') LIKE ?2 "
							+ " AND UPPER(NVL(e.vessel_name,' ')) LIKE ?3 "
							+ " AND UPPER(NVL(e.agent_nm,' ')) LIKE ?4 "
							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "
							+ " AND UPPER(DECODE(r.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel','T','Want to be Cancelled','N','Cancel Rejection')) LIKE ?6 "
							+ " AND r.stevedor_agent = a.party_cd "
							+ " AND r.vcn = e.calinv_vcn "
						//	+ " AND r.calinv_amendment_number = e.calinv_amendment_number "
							+ " AND r.status in ('S','A','T','C','N') "
							+ " AND r.created_by='" + userId + "' "
							+ " ORDER BY r.resource_indent_id desc ");		
			query.setParameter(1, resource_indent_id);
			query.setParameter(2, resource_indent_date_s);
			query.setParameter(3, vcn);
			query.setParameter(4, sa_agent_name);
			query.setParameter(5, stevedor_agent_name);
			query.setParameter(6, statusDesc);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;

	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShowEquipmentApplicationCancellationApproval
	* Date of Creation:		07-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShowEquipmentApplicationCancellationApproval(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		Query query = null;
		
		String resource_indent_id = "%" + (String)ob[0].toUpperCase() + "%";	
		String resource_indent_date_s = "%" + (String)ob[1]+ "%";
		String vesselName = "%" + (String)ob[2].toUpperCase() + "%";
		String sa_agent_name = "%" + (String)ob[3].toUpperCase() + "%";
		String stevedor_agent_name = "%" + (String)ob[4].toUpperCase() + "%";
		String statusDesc = "%" + (String)ob[5].toUpperCase() + "%";
	//	String userId = (String)ob[0];

			query = em.createQuery(" SELECT r " 
							+ " FROM ResourceIndentHeaderEBean r,AgentRegistrationEBean a,EquipmentVcnIndentVWEBean e "	
							+ " WHERE UPPER(r.resource_indent_id) LIKE ?1 " 
							+ " AND TO_CHAR(r.resource_indent_date, 'DD-MM-YYYY') LIKE ?2 "
							+ " AND UPPER(NVL(e.vessel_name,' ')) LIKE ?3 "
							+ " AND UPPER(NVL(e.agent_nm,' ')) LIKE ?4 "
							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "
							+ " AND UPPER(DECODE(r.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel','T','Want to be Cancelled','N','Cancel Rejection')) LIKE ?6 "
							+ " AND r.stevedor_agent = a.party_cd "
							+ " AND r.vcn = e.calinv_vcn "
						//	+ " AND r.calinv_amendment_number = e.calinv_amendment_number "
							+ " AND r.status = 'T' "
						//	+ " AND r.created_by='" + userId + "' "
							+ " ORDER BY r.resource_indent_id desc ");		
			query.setParameter(1, resource_indent_id);
			query.setParameter(2, resource_indent_date_s);
			query.setParameter(3, vesselName);
			query.setParameter(4, sa_agent_name);
			query.setParameter(5, stevedor_agent_name);
			query.setParameter(6, statusDesc);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;

	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShowEquipmentApproval
	* Date of Creation:		07-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShowEquipmentApproval(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		Query query = null;
		
		String resource_indent_id = "%" + (String)ob[0].toUpperCase() + "%";	
		String resource_indent_date_s = "%" + (String)ob[1]+ "%";
		String vesselName = "%" + (String)ob[2].toUpperCase() + "%";
		String sa_agent_name = "%" + (String)ob[3].toUpperCase() + "%";
		String stevedor_agent_name = "%" + (String)ob[4].toUpperCase() + "%";
		String statusDesc = "%" + (String)ob[5].toUpperCase() + "%";
	//	String userId = (String)ob[0];

			query = em.createQuery(" SELECT r " 
							+ " FROM ResourceIndentHeaderEBean r,AgentRegistrationEBean a,EquipmentVcnIndentVWEBean e "	
							+ " WHERE UPPER(r.resource_indent_id) LIKE ?1 " 
							+ " AND TO_CHAR(r.resource_indent_date, 'DD-MM-YYYY') LIKE ?2 "
							+ " AND UPPER(NVL(e.vessel_name,' ')) LIKE ?3 "
							+ " AND UPPER(NVL(e.agent_nm,' ')) LIKE ?4 "
							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "
							+ " AND UPPER(DECODE(r.status,'D','Draft','S','Submit','A','Approved','R','Rejected','C','Cancel','T','Want to be Cancelled','N','Cancel Rejection')) LIKE ?6 "
							+ " AND r.stevedor_agent = a.party_cd "
							+ " AND r.vcn = e.calinv_vcn "
						//	+ " AND r.calinv_amendment_number = e.calinv_amendment_number "
							+ " AND r.status = 'S' "
						//	+ " AND r.created_by='" + userId + "' "
							+ " ORDER BY r.resource_indent_id desc ");		
			query.setParameter(1, resource_indent_id);
			query.setParameter(2, resource_indent_date_s);
			query.setParameter(3, vesselName);
			query.setParameter(4, sa_agent_name);
			query.setParameter(5, stevedor_agent_name);
			query.setParameter(6, statusDesc);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;

	}
	
	/*********************************************************************
	* @author 	: 			Rittwika 
	* Method Name:			getMaxPK
	* Date of Creation:		18-October-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate PK
	*
	********************************************************************/
	
	public String getMaxPK(String prefix) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		String pk = " ";
		Date sysDate = new Date();

		try {
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GEN_EQ_TH_REQ_IND_FN(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setDate(2,new java.sql.Date(sysDate.getTime()));
			cs.setString(3, prefix);
			cs.executeUpdate();			
			pk = cs.getString(1);
			return pk;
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
		return pk;
	}
	
	@Override
	public String isLicenseOrBGDateAvailable(String party_cd,String agentCategory) {
		String isLicenseOrBGDateAvailable=null;
		try{
		Query query = em.createNativeQuery("select GN_AGENT_LICENSE_CHECK_FN (?1, ?2) from dual");
		query.setParameter(1, party_cd);
		query.setParameter(2, agentCategory);
		ArrayList<Object> resultlst= (ArrayList<Object>)query.getResultList();
		if(resultlst.size()!=0)
		{
			if(resultlst.get(0)==null || resultlst.get(0).toString().trim().equals("") )
			{
				isLicenseOrBGDateAvailable="";
			}
			else
			{
				isLicenseOrBGDateAvailable=resultlst.get(0).toString().trim();
			}
		}
		}catch (Exception e) {
			e.printStackTrace();
			//String eMsg="";
			if(e instanceof PersistenceException)
			{
				isLicenseOrBGDateAvailable=getErrorOracle(e);
				int se = isLicenseOrBGDateAvailable.indexOf(":");
	            int ee = isLicenseOrBGDateAvailable.indexOf("\n");
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(se,ee);
	            int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(c);
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.replace(":", "");
			}
			else{
				isLicenseOrBGDateAvailable=e.getMessage();
				int se = isLicenseOrBGDateAvailable.indexOf(":");
	            int ee = isLicenseOrBGDateAvailable.indexOf("\n");
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(se,ee);
	            int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.substring(c);
	            isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable.replace(":", "");
	           
			}
		}
		return isLicenseOrBGDateAvailable;
	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		27-NOV-2018
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Oracle error
	*
	********************************************************************/
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
       
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }
}
