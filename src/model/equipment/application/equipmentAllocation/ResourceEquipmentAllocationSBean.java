package model.equipment.application.equipmentAllocation;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URLEncoder;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.Transient;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

import org.apache.wink.client.ClientResponse;
import org.apache.wink.client.Resource;
import org.apache.wink.client.RestClient;

import com.thoughtworks.xstream.XStream;




import model.equipment.application.equipmentAllocation.EquipmentAllocationOutput.Item;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailPK;

import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class ResourceEquipmentAllocationSBean
 */
@Stateless
public class ResourceEquipmentAllocationSBean implements ResourceEquipmentAllocationSBeanRemote, ResourceEquipmentAllocationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public ResourceEquipmentAllocationSBean() {
        // TODO Auto-generated constructor stub
    }    
   
       
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		return new String[] { "err", "" };
   		
   	}

   	
   	  /*********************************************************************
   		*
   		* Method Name:			edit
   		* Date of Creation:		22-MAY-2012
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
   		
   		ResourceIndentEquipmentDetailEBean  resourceIndentEquipmentDetailEBean = (ResourceIndentEquipmentDetailEBean) obj;
   		
   		try{			
   			String resourceIndentId = resourceIndentEquipmentDetailEBean.getResource_indent_id();
   			String srlNo = resourceIndentEquipmentDetailEBean.getEquip_srl_no();
   			int maxSpecificEquipSrlNo = getSpecificEquipSrlNo(resourceIndentId, srlNo);
   			maxSpecificEquipSrlNo--;
   			
   			//Details
   			List<EquipmentServicePojo> EquipmentServicePojolist = new ArrayList<EquipmentServicePojo>();
   			ArrayList resourceEquipmentAllocationDOFDList = (ArrayList)resourceIndentEquipmentDetailEBean.getResourceEquipmentAllocationDOFD();
   			if(resourceEquipmentAllocationDOFDList != null)
   			{	
   				for(int srl = 0;resourceEquipmentAllocationDOFDList !=null && srl < resourceEquipmentAllocationDOFDList.size();srl++)
   				{					
   					ResourceEquipmentAllocationDOFDEBean resourceEquipmentAllocationDOFDEBean = (ResourceEquipmentAllocationDOFDEBean)resourceEquipmentAllocationDOFDList.get(srl);
   					
   					if(resourceEquipmentAllocationDOFDEBean.getResource_indent_id() == null || resourceEquipmentAllocationDOFDEBean.getResource_indent_id().equals(""))
   					{	
   						resourceEquipmentAllocationDOFDEBean.setResource_indent_id(resourceIndentId);
   						resourceEquipmentAllocationDOFDEBean.setEquip_srl_no(srlNo);
   						resourceEquipmentAllocationDOFDEBean.setSpecific_equip_srl_no(String.valueOf(++maxSpecificEquipSrlNo));
   						resourceEquipmentAllocationDOFDEBean.setCreated_by(resourceIndentEquipmentDetailEBean.getCreated_by());
   						resourceEquipmentAllocationDOFDEBean.setCreated_on(new Date());	
   						
   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getEquip_type_cd());
   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getEquipTypeDesc());
   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getStart_time_s());
   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getEnd_time_s());
   						System.out.println(srl+": "+resourceEquipmentAllocationDOFDEBean.getLocation_cd_desc());
   						System.out.println(srl+": "+"Status:"+"BKD");
   				/*
   				 * ******************************IMPLEMENTING WEB SERVICE:STARTS ***************************************		
   				 */
//   				// Subhajit:starts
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
   						
   						
//   						String startDate="20120925";
//   						String endDate="20120926";
//   						String startTime="114200";
//   						String endTime="114200";
//   						String location="VESSEL";
   						
   						//row.setACT_DEACT_FLAG();
   						row.setEQUIPMENT_NUMBER(resourceEquipmentAllocationDOFDEBean.getEquip_no());
   						row.setLOCATION(resourceEquipmentAllocationDOFDEBean.getLocation_cd_desc());
   						//row.setLOCATION(location);
   						row.setVALID_FROM(startDate);
   						row.setVALID_FROM_TIME(startTime);
   						row.setVALID_TO(endDate);
   						row.setVALID_TO_TIME(endTime);
   						row.setSTATUS("BKD");
   						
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
			String strxml = wrapper.toString();
		//	String url="http://10.1.11.188:8000/sap/bc/zcl_equi_update?sap-client=180";
		//	String url="http://10.1.11.189:8000/sap/bc/zcl_equi_update?sap-client=200";
			String url="http://10.1.11.191:8000/sap/bc/zcl_equi_update?sap-client=300";
			ModelUtil.pushXmlTruRestClient(url ,strxml);
			// Subhajit ends
			
			    /*
				 * ******************************IMPLEMENTING WEB SERVICE :ENDS ***************************************		
				 */
			
						
   			em.merge(resourceIndentEquipmentDetailEBean);
   			em.flush();

   			return new String[] { "success", resourceIndentId};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.		
   	}

   	   
   	
   	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		23-MAY-2012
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
				ResourceEquipmentAllocationDOFDEBean resourceEquipmentAllocationDOFDEBean = em.find(ResourceEquipmentAllocationDOFDEBean.class,new ResourceEquipmentAllocationDOFDPK(
	                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
				if(resourceEquipmentAllocationDOFDEBean != null)
				{
					em.remove(resourceEquipmentAllocationDOFDEBean);
				}
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;		
	}


   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		22-MAY-2012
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

   		Query query = em.createQuery(" SELECT r FROM ResourceIndentEquipmentDetailEBean r  "
   				+ " WHERE r.resource_indent_id IN ( SELECT h.resource_indent_id FROM ResourceIndentHeaderEBean h WHERE h.status = 'A')" 
   				+ " ORDER BY r.created_on DESC" );
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;		
   	}
   	
   	
   	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		String[] pkValArry=(String[])obj;
		
		ResourceIndentEquipmentDetailEBean  resourceIndentEquipmentDetailEBean  = new ResourceIndentEquipmentDetailEBean();
		resourceIndentEquipmentDetailEBean = em.find(ResourceIndentEquipmentDetailEBean.class, new ResourceIndentEquipmentDetailPK(pkValArry[0],pkValArry[1]));
		
		ModelUtil.loadData(resourceIndentEquipmentDetailEBean.getResourceEquipmentAllocationDOFD());
	
		return resourceIndentEquipmentDetailEBean;		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateEquipmentDetailsLookup
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateEquipmentDetailsLookup() {
		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsDetailEBean e WHERE e.del_flag = ?1 " );
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSrlNo
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate Srl No 
	*
	********************************************************************/
	
	public int getSpecificEquipSrlNo(String resourceIndentId, String equipSrlNo) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		int srl = 0;

		try {
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GENERATE_SPEC_SRL_NO_FN(?,?)}");
			cs.registerOutParameter(1, Types.INTEGER);
			cs.setString(2, resourceIndentId);
			cs.setInt(3, Integer.parseInt(equipSrlNo));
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
		String equip_srl_no = "%" + (String)ob[1].toUpperCase() + "%";
		String no_of_equip_req = "%" + (String)ob[2].toUpperCase() + "%";
		String equipTypeDesc = "%" + (String)ob[3].toUpperCase() + "%";	
		String vesselNm = "%" + (String)ob[4].toUpperCase() + "%";
		String start_time_s = "%" + (String)ob[5]+ "%";
		String end_time_s = "%" + (String)ob[6]+ "%";
	//	String userId = (String)ob[0];

		/*	query = em.createQuery(" SELECT r " 
							+ " FROM ResourceIndentEquipmentDetailEBean r,EquipmentDetailsHeaderEBean e, ResourceIndentHeaderEBean s, EquipmentVcnIndentVWEBean b "	
							+ " WHERE UPPER(r.resource_indent_id) LIKE ?1 " 
							+ " AND UPPER(NVL(r.equip_srl_no,0)) LIKE ?2 "
							+ " AND UPPER(NVL(r.no_of_equip_req,0)) LIKE ?3 "
							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?4 "
							+ " AND UPPER(NVL(b.vessel_name,' ')) LIKE ?5"
							+ " AND TO_CHAR(r.start_time, 'DD-MM-YYYY') LIKE ?6 "
							+ " AND TO_CHAR(r.end_time, 'DD-MM-YYYY') LIKE ?7 "
							+ " AND r.equip_type_cd = e.equip_type_cd "
							+ " AND r.resource_indent_id = s.resource_indent_id "
							+ " AND s.vcn = b.calinv_vcn "
							+ " AND r.resource_indent_id IN ( SELECT h.resource_indent_id FROM ResourceIndentHeaderEBean h WHERE h.status = 'A') "
						//	+ " AND r.created_by='" + userId + "' "
							+ " ORDER BY r.created_on DESC ");	
			
			query.setParameter(1, resource_indent_id);
			query.setParameter(2, equip_srl_no);
			query.setParameter(3, no_of_equip_req);
			query.setParameter(4, equipTypeDesc);
			query.setParameter(5, vesselNm);
			query.setParameter(6, start_time_s);
			query.setParameter(7, end_time_s);*/
			
			query = em.createQuery(" SELECT r " 
					+ " FROM ResourceIndentEquipmentDetailEBean r,EquipmentDetailsHeaderEBean e, ResourceIndentHeaderEBean s " //,EquipmentVcnIndentVWEBean b 	"
					+ " WHERE UPPER(r.resource_indent_id) LIKE ?1 " 
					+ " AND UPPER(NVL(r.equip_srl_no,0)) LIKE ?2 "
					+ " AND UPPER(NVL(r.no_of_equip_req,0)) LIKE ?3 "
					+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?4 "
					//+ " AND UPPER(NVL(b.vessel_name,' ')) LIKE ?5"
					+ " AND TO_CHAR(r.start_time, 'DD-MM-YYYY') LIKE ?5 "
					+ " AND TO_CHAR(r.end_time, 'DD-MM-YYYY') LIKE ?6 "
					+ " AND r.equip_type_cd = e.equip_type_cd "
					+ " AND r.resource_indent_id = s.resource_indent_id "
					//+ " AND s.vcn = b.calinv_vcn "
					+ " AND (r.resource_indent_id IN ( SELECT h.resource_indent_id FROM ResourceIndentHeaderEBean h WHERE h.status = 'A') OR "
					+ " r.resource_indent_id IN ( SELECT d.resource_indent_id FROM ResourceEquipmentAllocationDOFDEBean d )) "	
				/* 	
				   code is blocked since payment_realised_flag is not generating (SIT MOM)
					+ " AND r.resource_indent_id IN ( SELECT k.resource_indent_id FROM EquipmentHireAssessmentHeaderEBean k, CounterPaymentEBean l WHERE k.eq_hire_assm_id = l.ref_assessment_no AND l.payment_realised_flag = 'Y' ) "
				
				*/
				//	+ " AND r.created_by='" + userId + "' "
					+ " ORDER BY r.created_on DESC ");
			
			query.setParameter(1, resource_indent_id);
			query.setParameter(2, equip_srl_no);
			query.setParameter(3, no_of_equip_req);
			query.setParameter(4, equipTypeDesc);
			//query.setParameter(5, vesselNm);
			query.setParameter(5, start_time_s);
			query.setParameter(6, end_time_s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}


	@Override
	public Object populateLocationDetailsLookup() {
		Query query = em.createQuery(" SELECT e FROM LocationEBean e WHERE e.del_flag = ?1 AND e.location_cd IN (" + ModelUtil.getDataFromSystemParam("eq.location.all") + ")" );
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	return resultList;
	}
	/* Subhajit Start - 27092012,
	 * For webservice */

	/*********************************************************************
	*
	* Method Name:			connect
	* Date of Creation:		24-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To take XML from SAP end
	*
	********************************************************************/
	private String connect(Object Obj1)
		    throws Exception
		  {
		    Object[] param=(Object[])Obj1;
			String equipType = param[0].toString();
			String startDate = param[1].toString();
			String endDate = param[2].toString();
			String locationCd = param[3].toString();
			String startTime = param[4].toString();
			String endTime= param[5].toString();
			String equipSubType = param[6].toString();
			
			//String csvFile = "D:\\TC_Project\\tptServices1.csv";
		    String responseXml = "";
		    Resource resource = null;
		    Properties props = new Properties();
		    /*int lineNumber = 0;
		    int tokenNumber = 0;
		    String line = "";
		    BufferedReader br = new BufferedReader(new FileReader(csvFile));
		    String URL = "";
		    List paramArr = new ArrayList();

		    StringTokenizer st = null;
		    while ((line = br.readLine()) != null) {
		      lineNumber++;
		      System.out.println("****************************************************************************************************************************************");
		      System.out.println("#################################################### Line to be Processed is :: " + line + " ##############################################");
		      System.out.println("****************************************************************************************************************************************");
		      st = new StringTokenizer(line, ",");
		      ArrayList tokenArr = new ArrayList();
		      while (st.hasMoreTokens()) {
		        tokenNumber++;
		        String str = st.nextToken();
		        tokenArr.add(str);

		        System.out.print(str + "  ");
		      }

		      if (!tokenArr.isEmpty()) {
		        String serviceNumber = (String)tokenArr.get(0);
		        String selectedContxt = (String)tokenArr.get(1);
		        int paramSize = tokenArr.size() - 2;
		        for (int paramCnt = 2; paramCnt < tokenArr.size(); paramCnt++) {
		          paramArr.add((String)tokenArr.get(paramCnt));
		        }
*/
		     //   String URL = "http://10.1.11.188:8000/sap/bc/" + "zequipment_list" + "?sap-client=";
		      //    String URL = "http://10.1.11.189:8000/sap/bc/" + "zequipment_list" + "?sap-client=";
		        String URL = "http://10.1.11.191:8000/sap/bc/" + "zequipment_list" + "?sap-client=";

		        String paramUrl = "300/type="+equipType+"/startdate=" + startDate + "/starttime=" + startTime +"/enddate=" + endDate +"/endtime=" + endTime + "/sub=" + equipSubType;
		        System.out.println("param : "+paramUrl);
		       // for (int cnt = 1; cnt <= paramArr.size(); cnt++);
		        System.out.println("Created URL is :: " + URL);

		        RestClient restClient = new RestClient();
		        System.out.println(restClient);
		       
		      //  resource = restClient.resource( "http://10.1.11.188:8000/sap/bc/"+ "zequipment_list" + "?sap-client="+URLEncoder.encode(paramUrl, "UTF-8"));
		      //    resource = restClient.resource( "http://10.1.11.189:8000/sap/bc/"+ "zequipment_list" + "?sap-client="+URLEncoder.encode(paramUrl, "UTF-8"));
		        resource = restClient.resource( "http://10.1.11.191:8000/sap/bc/"+ "zequipment_list" + "?sap-client="+URLEncoder.encode(paramUrl, "UTF-8"));
		        System.out.println("11resource : " + resource);
		        resource.header("Proxy-Connection", new String[] { "Keep-Alive" });
		        resource.contentType("text/plain");
		        resource.accept(new String[] { "*/*" });
		        ClientResponse response = resource.get();
		        responseXml = (String)response.getEntity(String.class);
		        System.out.println("Response : " + responseXml);
		  //   }

		  //  }

		    return responseXml;
		  }
   	/* Subhajit End - 27092012,

	/* Achintya Start - 24092012,
	 * For multilookup from XML */

	/*********************************************************************
	*
	* Method Name:			populateEquipmentTypeMultiLookup
	* Date of Creation:		24-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the MULTI SELECT lookup
	*
	********************************************************************/
@Override
	public Object populateEquipmentTypeMultiLookup(Object obj, Object Obj1) {
		// TODO Auto-generated method stub
		
		try {
			/*String fileName = "zequipment_list.xml";
			String path = "c:/XML/";
			
			String xmlFilePath = path+fileName;
						
			XmlParser xmlParser = new XmlParser();
			Object object = xmlParser.parse(xmlFilePath, EquipmentAllocationOutput.class);
			
			EquipmentAllocationOutput equipmentAllocationOutput = (EquipmentAllocationOutput) object;*/
			
			
			String resXml = connect(Obj1);
//		String check=" <?xml version=\"1.0\"?>\\n<asx:abap xmlns:asx=\"http://www.sap.com/abapxml\" version=\"1.0\"><asx:values><OUTPUT/></asx:values></asx:abap>";
//			
//			if(resXml.equals(check))
//			{
//				return null;
//			}
			 JAXBContext jaxbContext=null; 
			 jaxbContext = JAXBContext.newInstance(EquipmentAllocationOutput.class);
			 InputStream is=null;
			 Pattern p;
			 	        	     try
			 	        	     {
			 	        	        
			 	        	    	 p = Pattern.compile ("<OUTPUT>\\s*(.+?)\\s*</OUTPUT>" );
			 	        	     }
			 	        	     catch (PatternSyntaxException e)
			 	        	     {
			 	        	        System.err.println ("Regex syntax error: " + e.getMessage ());
			 	        	        System.err.println ("Error description: " + e.getDescription ());
			 	        	        System.err.println ("Error index: " + e.getIndex ());
			 	        	        System.err.println ("Erroneous pattern: " + e.getPattern ());
			 	        	         
			 	        	        return new Object();
			 	        	     }
			 	        	     Matcher m = p.matcher (resXml);
			 	        	     System.out.println ("Matcher = " + m);
			 	        	     System.out.println ("Text = " + resXml);
			 	        	     
			 	        	     
			 	        	     String res = "";
			 	        	     while (m.find ())
			 	        	     {
			 	        	        System.out.println ("Found " + m.group());
			 	        	        res = m.group();
			 	        	        System.out.println ("  starting at index " + m.start () +
			 	        	                            " and ending at index " + m.end ());
			 	        	         
			 	        	        System.out.println ();
			 	        	     }
			 Unmarshaller jaxbUnmarshaller=null;
			 jaxbUnmarshaller = jaxbContext.createUnmarshaller();


			 is = new ByteArrayInputStream(res.getBytes());
			
			EquipmentAllocationOutput equipmentAllocationOutput =  (EquipmentAllocationOutput)jaxbUnmarshaller.unmarshal(is);
			
			
			List<Item> items = (ArrayList<Item>) equipmentAllocationOutput.getItem();
			
			
			@SuppressWarnings({ "rawtypes", "unchecked" })
			List <EquipmentAllocationXMLToMLOVEBean> resultlist = new ArrayList();
			
			for(int ctr = 0; ctr < items.size(); ctr++)
			{
				EquipmentAllocationXMLToMLOVEBean equipmentAllocationXMLToMLOVEBean = new EquipmentAllocationXMLToMLOVEBean();
				
				Item item = (Item)items.get(ctr);
				
				equipmentAllocationXMLToMLOVEBean.setEquipment_type(item.getEQUIPMENTTYPE());
				equipmentAllocationXMLToMLOVEBean.setEqui_type_desc(item.getEQUITYPEDESC());
				equipmentAllocationXMLToMLOVEBean.setEquipment_no(item.getEQUIPMENTNO());
				equipmentAllocationXMLToMLOVEBean.setEqui_descritpion(item.getEQUIDESCRITPION());
				
				resultlist.add(equipmentAllocationXMLToMLOVEBean);
			}

			return resultlist;			
		} catch (Exception e) {
			System.out.println("No Available List:"+ e.getMessage());
			// TODO Auto-generated catch block
			e.printStackTrace();
		    return null;
		}
		//return null;
	}	
	/* Achintya End - 24092012 */
}
