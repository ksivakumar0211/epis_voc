package model.portOperation.transaction.igm;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import model.portOperation.application.bermanApplication.BermanApplicationHdrPK;
import model.portOperation.application.bermanApplication.BermanApplicationHdrSTEBean;
import model.portOperation.application.shutOutCargo.DocHdr;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;


/**
 * Session Bean implementation class IGMManifestSBean
 */
@Stateless

public class IGMSBean implements IGMSBeanRemote, IGMSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
		
    public IGMSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	

	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		try
		{
			//commented for using xmlKeyGeneration method by Prosenjit on 04.12.2012 as instructed by Subhabrata da.
			/*String chpoi03_document_number = ModelUtil.getMaxValPK("PO_TH_CHPOI03_IGM_SUB_PCS","CHPOI03_DOCUMENT_NUMBER","IGM/",10);*/
			String chpoi03_document_number = ModelUtil.getKeyGenXML("CHPOI03","10","0");
			
			IGMHeaderEBean header=(IGMHeaderEBean) obj;
			header.setChpoi03_document_number(chpoi03_document_number);
			header.setChpoi03_amendment_number("0");
			//header.setStatus_flag("D");
			header.setMessage_type("F");
			header.setIgm_closure("N");
			header.setIgm_activity("N");
			//em.persist(header);
			
			ArrayList<IGMCargoDetailEBean> cargo=
				(ArrayList<IGMCargoDetailEBean>) header.getCargo();
			
			//Cargo
			if(cargo != null)
			//if(conventional.size() > 0)
			{
				for(int i=0;i<cargo.size();i++)
				{
					IGMCargoDetailEBean cargoEbean=(IGMCargoDetailEBean) cargo.get(i);
					
					cargoEbean.setChpoi03_amendment_number(header.getChpoi03_amendment_number());
					cargoEbean.setChpoi03_document_number(header.getChpoi03_document_number());
					cargoEbean.setMessage_type("F");
					cargoEbean.setCreated_by(header.getCreated_by());
					cargoEbean.setCreated_on(header.getCreated_on());
					cargoEbean.setIgm_date(header.getIgm_date());
					cargoEbean.setIgm_no(header.getIgm_no());
					cargoEbean.setCustom_house_code(header.getCustom_house_code());
					String srlNo = Integer.toString(i+1);
					cargoEbean.setChpoi03_srl_no(srlNo);
					
				}
			}
			
			//Container
			ArrayList<IGMContainerDetailEBean> container=
				(ArrayList<IGMContainerDetailEBean>) header.getContainer();
			if(container != null)
			
			{
				for(int i=0;i<container.size();i++)
				{
					IGMContainerDetailEBean contEBean=(IGMContainerDetailEBean) container.get(i);
					contEBean.setChpoi03_amendment_number(header.getChpoi03_amendment_number());
					contEBean.setChpoi03_document_number(header.getChpoi03_document_number());
					contEBean.setCreated_by(header.getCreated_by());
					contEBean.setCreated_on(header.getCreated_on());
					contEBean.setIgm_date(header.getIgm_date());
					contEBean.setIgm_no(header.getIgm_no());
					contEBean.setCustom_house_code(header.getCustom_house_code());
					String srlNo = Integer.toString(i+1);
					contEBean.setChpoi03_cont_srl_no(srlNo);
					contEBean.setMessage_type("F");
					
				}
			}
			
			em.persist(header);
			em.flush();
			System.out.println("FLUSHED TO DB");
		}
		catch(Exception ex)
		{
			System.out.println("Exception Occured"+ex);
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
	    String[] pkValArry = (String[]) obj;
	    System.out.println("Testing-123123---------------->>>" + pkValArry[0] + pkValArry[1]);
	    
	    // Use a typed query with JOIN FETCH
	    @SuppressWarnings("unchecked")
		TypedQuery<IGMHeaderEBean> query = (TypedQuery<IGMHeaderEBean>) em.createQuery(
	        "SELECT DISTINCT h FROM IGMHeaderEBean h " +
	        "LEFT JOIN FETCH h.cargo c " +
	        "LEFT JOIN FETCH h.container ct " +
	        "WHERE h.chpoi03_document_number = :docNo " +
	        "AND h.chpoi03_amendment_number = :amendNo");
	    
	    query.setParameter("docNo", pkValArry[0]);
	    query.setParameter("amendNo", pkValArry[1]);
	    
	    IGMHeaderEBean headerEBean = query.getSingleResult();
	    
	    System.out.println("Testing-123123");
	    return headerEBean;
	}
//	@Override
//	public Object getByPK(Object obj) {
//	    String[] pkValArry = (String[]) obj;
//	    IGMHeaderEBean headerEBean = em.find(IGMHeaderEBean.class,
//	        new IGMHeaderPK(pkValArry[0], pkValArry[1]));
//	    
//	    if (headerEBean != null) {
//	        try {
//	            ModelUtil.loadData(headerEBean.getCargo());
//	        } catch (Exception e) {
//	            System.err.println("Failed to load cargo: " + e.getMessage());
//	        }
//	        
//	        try {
//	            ModelUtil.loadData(headerEBean.getContainer());
//	        } catch (Exception e) {
//	            System.err.println("Failed to load container: " + e.getMessage());
//	        }
//	    }
//	    
//	    return headerEBean;
//	}
//	@Override
//	public Object getByPK(Object obj) {
//		String[] pkValArry=(String[])obj;
//		System.out.println("Testing-123123---------------->>>"+pkValArry[0]+pkValArry[1]);
//		IGMHeaderEBean headerEBean = new IGMHeaderEBean();
//		headerEBean = em.find(IGMHeaderEBean.class,new IGMHeaderPK(pkValArry[0],pkValArry[1]));
//		System.out.println("Testing-123123");
//		ModelUtil.loadData(headerEBean.getCargo());
//		
//		ModelUtil.loadData(headerEBean.getContainer());
//		return headerEBean ;
//	}
	
//	@Override
//	public Object getByPK(Object obj) {
//	    String[] pkValArry = (String[]) obj;
//	    System.out.println("Testing-123123---------------->>>" + pkValArry[0] + pkValArry[1]);
//	    IGMHeaderEBean headerEBean = em.find(IGMHeaderEBean.class, 
//	        new IGMHeaderPK(pkValArry[0], pkValArry[1]));
//	    
//	    if (headerEBean != null) {
//	        // Use JOIN FETCH to avoid lazy loading issues
//	        String queryStr = "SELECT DISTINCT h FROM IGMHeaderEBean h " +
//	                         "LEFT JOIN FETCH h.cargo c " +
//	                         "LEFT JOIN FETCH h.container ct " +
//	                         "WHERE h.chpoi03_document_number = :docNo " +
//	                         "AND h.chpoi03_amendment_number = :amendNo";
//	        
//	        try {
//	            headerEBean = (IGMHeaderEBean) em.createQuery(queryStr)
//	                .setParameter("docNo", pkValArry[0])
//	                .setParameter("amendNo", pkValArry[1])
//	                .getSingleResult();
//	        } catch (Exception e) {
//	            // Handle exception or fall back to lazy loading with try-catch
//	            System.err.println("Error loading associations: " + e.getMessage());
//	        }
//	    }
//	    
//	    System.out.println("Testing-123123");
//	    ModelUtil.loadData1(headerEBean.getContainer());
//	    return headerEBean;
//	}
		
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		09-MAY-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To edit a record in DataBase.
		*
		********************************************************************/	
		
		@Override
		public Object edit(Object obj) {
			// TODO Auto-generated method stub
			
			IGMHeaderEBean headerEBean = (IGMHeaderEBean) obj;
			headerEBean.setChpoi03_amendment_number("0");
			//headerEBean.setStatus_flag("D");
			headerEBean.setMessage_type("F");
			headerEBean.setIgm_closure("N");
			headerEBean.setIgm_activity("N");
			try {
				
	            /* Get Actual Data in doc_from Field */
	         /*   if(DLApplHdrEBean.getDocFrom().equals("CONV"))
	            {
	            	DLApplHdrEBean.setDoc_from("Muara Conventional Terminal");
	            }
	            else if(DLApplHdrEBean.getDocFrom().equals("CONT"))
	            {
	            	DLApplHdrEBean.setDoc_from("Muara Container Terminal");
	            }*/
	      
	            
	            // Container Details
				if(headerEBean.getContainer() != null)
				{								
					ArrayList containerList = (ArrayList)headerEBean.getContainer();
					for(int ctr = 0;containerList != null && ctr < containerList.size();ctr++)
					{
						IGMContainerDetailEBean containerDetailEBean = (IGMContainerDetailEBean)containerList.get(ctr);
						int maxSrlNo = getPKMaxVal("","PO_TD_CHPOI03_IGM_CARGO_PCS","CHPOI03_SRL_NO");
						if((containerDetailEBean.getChpoi03_document_number() == null || containerDetailEBean.getChpoi03_document_number().equals("")) && (containerDetailEBean.getChpoi03_amendment_number() == null || containerDetailEBean.getChpoi03_amendment_number().equals("")))
						{
							containerDetailEBean.setChpoi03_document_number(headerEBean.getChpoi03_document_number());
							containerDetailEBean.setChpoi03_amendment_number(headerEBean.getChpoi03_amendment_number());
							containerDetailEBean.setChpoi03_cont_srl_no(Integer.toString(++maxSrlNo));
							containerDetailEBean.setCreated_by(headerEBean.getCreated_by());
							containerDetailEBean.setCreated_on(headerEBean.getCreated_on());
							containerDetailEBean.setModified_by(headerEBean.getModified_by());
							containerDetailEBean.setModified_on(headerEBean.getModified_on());
						}
						containerDetailEBean.setCreated_by(headerEBean.getCreated_by());
						containerDetailEBean.setCreated_on(headerEBean.getCreated_on());
						containerDetailEBean.setModified_by(headerEBean.getModified_by());
						containerDetailEBean.setModified_on(headerEBean.getModified_on());
						containerDetailEBean.setIgm_date(headerEBean.getIgm_date());
						containerDetailEBean.setIgm_no(headerEBean.getIgm_no());
						containerDetailEBean.setMessage_type("F");
						containerDetailEBean.setCustom_house_code(headerEBean.getCustom_house_code());
					}
				}
				
				// Cargo Details
				if(headerEBean.getCargo()!= null)
				{
					int maxSrlNo = getPKMaxVal("","PO_TD_CHPOI03_IGM_CARGO_PCS","CHPOI03_SRL_NO");
					
					ArrayList cargoList = (ArrayList)headerEBean.getCargo();
					
					for(int ctr = 0;cargoList != null && ctr < cargoList.size();ctr++)
					{
						IGMCargoDetailEBean cargoEBean = (IGMCargoDetailEBean)cargoList.get(ctr);
		
						if((cargoEBean.getChpoi03_document_number() == null || cargoEBean.getChpoi03_document_number().equals("")) && (cargoEBean.getChpoi03_amendment_number() == null || cargoEBean.getChpoi03_amendment_number().equals("")))
						{
							cargoEBean.setChpoi03_document_number(headerEBean.getChpoi03_document_number());
							cargoEBean.setChpoi03_amendment_number(headerEBean.getChpoi03_amendment_number());
							cargoEBean.setChpoi03_srl_no(Integer.toString(++maxSrlNo));
							cargoEBean.setCreated_by(headerEBean.getCreated_by());
							cargoEBean.setCreated_on(headerEBean.getCreated_on());
							cargoEBean.setModified_by(headerEBean.getModified_by());
							cargoEBean.setModified_on(headerEBean.getModified_on());
						}					
						cargoEBean.setMessage_type("F");
						cargoEBean.setCreated_by(headerEBean.getCreated_by());
						cargoEBean.setCreated_on(headerEBean.getCreated_on());
						cargoEBean.setModified_by(headerEBean.getModified_by());
						cargoEBean.setModified_on(headerEBean.getModified_on());
						cargoEBean.setIgm_date(headerEBean.getIgm_date());
						cargoEBean.setIgm_no(headerEBean.getIgm_no());
						cargoEBean.setCustom_house_code(headerEBean.getCustom_house_code());
					}
				}
	            
	            
	            em.merge(headerEBean);
				em.flush();
				
				return new String[] { "success",headerEBean.getChpoi03_document_number()};	
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.

		}

		/*********************************************************************
		*
		* Method Name:			delete
		* Date of Creation:		30-NOV-2011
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
					IGMHeaderEBean headerBean = em.find(IGMHeaderEBean.class,new IGMHeaderPK(
		                        ((String[])obj)[0],((String[])obj)[1]));
					if(headerBean != null)
					{
					  em.remove(headerBean);
					}
				}
				else if(((String[])obj).length == 4) /* Detail Delete Section */
				{
					String detailBeanName = ((String[])obj)[3];
					
					if(detailBeanName.equals("IGMCargoDetailEBean")) /* Cargo Detail */
					{
						IGMCargoDetailEBean cargoDtlEBean = em.find(IGMCargoDetailEBean.class,new IGMCargoDetailPK(
			                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
						if(cargoDtlEBean != null)
						{
						  em.remove(cargoDtlEBean);
						}
					}				
					else if(detailBeanName.equals("IGMContainerDetailEBean")) /* Container Detail */
					{
						IGMContainerDetailEBean containerDtlEBean = em.find(IGMContainerDetailEBean.class,new IGMContainerDetailPK(
			                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
						if(containerDtlEBean != null)
						{
						  em.remove(containerDtlEBean);
						}
					}				
				}
				
				
				return new String[] { "success"};
			} catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block;
		}
		
		/*********************************************************************
		*
		* Method Name:			getPKMaxVal
		* Date of Creation:		09-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve the Maximum Value of PK Field (Excluding prefix, if any)
		*
		********************************************************************/
		private int getPKMaxVal(String prefix,String table,String column)
	    {
	    	String result=null;
	    	ResultSet rs1 = null; 
			Connection conn = ModelUtil.getDSConnection();

			PreparedStatement pstmt = null;
	        String sql = "SELECT (NVL(MAX(TO_NUMBER(SUBSTR("+column+","+(prefix.length()+1)+"))),0)+1) FROM "+table+" WHERE "+column+" LIKE '"+prefix+"%' ";
	     	try {
	     		pstmt = conn.prepareStatement(sql);
	     		boolean r = pstmt.execute();
	     		if(r)
	     		{ // that is if(r==true)
	     			rs1 = pstmt.getResultSet();
		     		while(rs1!=null && rs1.next())
		     		{
		     			result = rs1.getString(1);							
					}
	     		}
				if(rs1!=null)
				{
					rs1.close();
					pstmt.close();
				}
		        }
	     	catch (SQLException e1)
	     	{
	     		e1.printStackTrace();
	     	}
	     	try {
	     		conn.close();
	     		}
	     	catch (SQLException e) {
	     		e.printStackTrace();
	     		}        
			return Integer.parseInt(result);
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
		
		String[] ob = (String[])obj;
		
		String user = (String)ob[0];
		Query query = em
				.createQuery(" SELECT b FROM IGMHeaderEBean b"
						+ " WHERE b.created_by = ?1 "
						+ " ORDER BY b.created_on DESC");
		query.setParameter(1, user);
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePortOfArrivalLookup
	* Date of Creation:		10-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortOfArrivalLookup(Object obj) {
		Query query = em
				.createQuery("SELECT p "
						+ " FROM PortEBean p where p.del_flag=?1 )"
						+ "ORDER BY p.cmb_srl_no");
		query.setParameter(1, "N");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		System.out.println("size : "+resultList.size());
		return resultList;
	}
	
	@Override
	public Object lookUpShippingAgent(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpPortOfArrival(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpLastPortCalled(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpPcpl(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpPcpllpc(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpVesselType(Object ob) {
		Query query = em.createQuery("SELECT u FROM VesselTypeEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpLoadPort(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpDestPort(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpCargoNature(Object ob) {
		Query query = em.createQuery("SELECT u FROM POScargoTypeEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	// LOV modified by PROSENJIT on 23.08.2012, as instructed by Subhbrata da.
	@Override
	public Object lookUpIMOCallSign(Object ob) {
		Query query = em.createQuery("SELECT i FROM IgmVCNViewEBean i");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	// End of modification.
	
	@Override
	public Object lookUpVoyageNo(Object ob) {
		Query query = em.createQuery("SELECT DISTINCT u FROM CALINVEBean u WHERE u.imo_number = '" + ob +"'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpTerminalOperator(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpMLO(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpCarrierAgencyCd(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpDischargePort(Object ob) {
		Query query = em.createQuery("SELECT u FROM PortEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOMWt(Object ob) {
		//Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y' AND u.uom_class_cd in (select s.pval from SystemParamsEBean s where s.pkey = 'uom.class.code.for.weight')");
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOMVol(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			
			/** deleting value from STEBean if any exists,by Prosenjit on 17.12.2012. **/
			String delQuery="SELECT b FROM IGMHeaderSTEBean b";
			
			Query query = em.createQuery(delQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			for(int i=0;i<resultList.size();i++)
			{
				IGMHeaderSTEBean header=(IGMHeaderSTEBean)resultList.get(i);
				String docNumber = header.getChpoi03_document_number();
				String amendNumber=header.getChpoi03_amendment_number();
				
				IGMHeaderSTEBean bermanST=(IGMHeaderSTEBean) 
						em.find(IGMHeaderSTEBean.class,new IGMHeaderPK(docNumber,amendNumber));
				
				em.remove(bermanST);
								
			}	
			/** End **/
			
			
			IGMHeaderEBean header=(IGMHeaderEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());

			//Registry Tonnage
			if(header.getXmlPathFileName()!=null){
				try {
					//serverPath = 
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","_");
					
				} catch (Exception e) {
					e.printStackTrace();
					//throw e;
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
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+fileName;
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"CHPOI03.xsd";
			
			XMLParsingUtility xml = new XMLParsingUtility();
			Object obj = xml.parse(xmlFilePath,xsdFilePath,CHPOI03Payload.class);
			
			CHPOI03Payload chpoi=(CHPOI03Payload) obj;
				
			DocDtl docDetails=(DocDtl) chpoi.getDocumentDetails();
			VesselInfo vesInfo=(VesselInfo) docDetails.getVesinfo();
			CargoPojo[] cargoList=(CargoPojo[]) vesInfo.getCargo();
			
			//following code has been commented by Prosenjit on 24.11.2012.
			/*if(cargoList.length != 0 ){
				for(int i = 0;i<cargoList.length;i++){
					CargoPojo cargo = cargoList[i];
					ContainerPojo[] containerList  = (ContainerPojo[])cargo.getContainer();
					
					AddressPojo[] address1List = (AddressPojo[])cargo.getAddress1();
					AddressPojo[] address2List = (AddressPojo[])cargo.getAddress2();
				}
			}*/
			DocHdr docHeader=(DocHdr) chpoi.getDocumentHeader();
			
			IGMHeaderSTEBean headerSt=new IGMHeaderSTEBean();
			
			//String pk = ModelUtil.getMaxValPK("PO_TH_CHPOI03_IGM_SUB_PCS_ST","CHPOI03_DOCUMENT_NUMBER", "PCS/", 10);
			headerSt.setChpoi03_document_number("PCS");
			headerSt.setChpoi03_amendment_number("0");
			headerSt.setStatus_flag("S");
			
			headerSt.setSender_qualifier(docHeader.getSenderIdQualifier());
			headerSt.setSender_id(docHeader.getSenderId());
			headerSt.setReceiver_id_qualifier(docHeader.getReceiverIdQualifier());
			headerSt.setReceiver_id(docHeader.getReceiverId());
			headerSt.setVersion_number(docHeader.getVersionNumber());
			headerSt.setTest_production_flag(docHeader.getTestProductionFlag());
			headerSt.setMessage_id(docHeader.getMessageId());
			headerSt.setControl_number(docHeader.getControlNumber());
			headerSt.setSent_date(docHeader.getSentDate());
			headerSt.setSent_time(docHeader.getSentTime());
			headerSt.setChpoi03_common_ref_number(docHeader.getPCSCommonRefNumber());
			
			
			headerSt.setMessage_type(vesInfo.getMessageType());
			headerSt.setCustom_house_code(vesInfo.getCustomsHouseCode());
			headerSt.setIgm_no(vesInfo.getIGM_NO());
			headerSt.setIgm_date_s(vesInfo.getIGM_DT());
			headerSt.setImo_code_of_vessel(vesInfo.getIMOCodeofVessel());
			headerSt.setVessel_code(vesInfo.getVesselCode());
			headerSt.setVoyage_no(vesInfo.getVoyageNo());
			headerSt.setShipping_line_code(vesInfo.getShippingLineCode());
			headerSt.setShipping_agent_code(vesInfo.getShipingAgentCode());
			headerSt.setMaster_name(vesInfo.getMasterName());
			headerSt.setPort_of_arrival(vesInfo.getPortofArrival());
			headerSt.setLast_port_called(vesInfo.getLastPortCalled());
			headerSt.setVessel_type(vesInfo.getVesseltype());
			headerSt.setTotal_no_of_lines(vesInfo.getTotalNoofLines());
			headerSt.setBrief_cargo_description(vesInfo.getBriefCargoDescription());
			headerSt.setEta_s(vesInfo.getExpectedDateandtimeofArrival());
			headerSt.setLight_house_dues(vesInfo.getLighthousedues());
			headerSt.setSame_bottom_cargo(vesInfo.getSameBottomCargo());
			headerSt.setShip_stores_declaration(vesInfo.getShipStoresDeclaration());
			headerSt.setCrew_list_declaration(vesInfo.getCrewEffectDeclaration());
			headerSt.setPassenger_list(vesInfo.getPassengerList());
			headerSt.setCrew_effect_declaration(vesInfo.getCrewEffectDeclaration());
			headerSt.setMaritime_declaration(vesInfo.getMaritimeDeclaration());
			headerSt.setTerminal_operator_code(vesInfo.getTerminalOperatorCode());
			headerSt.setEntry_inward_s(vesInfo.getEntryinwardDateandTime());
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			
			ArrayList<IGMCargoDetailSTEBean> cargoDetailList=new ArrayList<IGMCargoDetailSTEBean>();
			for(int i = 0;i<cargoList.length;i++){
				CargoPojo cargo = cargoList[i];
				
				IGMCargoDetailSTEBean cargoDetailEBean = new IGMCargoDetailSTEBean();
				
				int srlNo = i+1;
				//pk
				cargoDetailEBean.setChpoi03_document_number(headerSt.getChpoi03_document_number());
				cargoDetailEBean.setChpoi03_amendment_number(headerSt.getChpoi03_amendment_number());
				cargoDetailEBean.setChpoi03_srl_no(String.valueOf(srlNo));
				//pk
				
				cargoDetailEBean.setMessage_type(cargo.getMessageType());
				cargoDetailEBean.setCustom_house_code(cargo.getCustomsHouseCode());
				cargoDetailEBean.setImo_code_of_vessel(cargo.getIMOCodeofVessel());
				cargoDetailEBean.setVessel_code(cargo.getVesselCode());
				cargoDetailEBean.setVoyage_no(cargo.getVoyageNo());
				cargoDetailEBean.setIgm_no(cargo.getIGMNo());
				cargoDetailEBean.setIgm_date_s(cargo.getIGMDate());
				cargoDetailEBean.setLine_no(cargo.getLineNo());
				cargoDetailEBean.setSub_line_no(cargo.getSublineNo());
				cargoDetailEBean.setBl_no(cargo.getBLNo());
				cargoDetailEBean.setBl_date_s(cargo.getBLDate());
				cargoDetailEBean.setPort_of_loading(cargo.getPortofLoading());
				cargoDetailEBean.setPort_of_destination(cargo.getPortofDestination());
				cargoDetailEBean.setImporter_name(cargo.getImportersName());
				cargoDetailEBean.setName_of_any_other_np(cargo.getNameofanyotherNotifiedParty());
				cargoDetailEBean.setNature_of_cargo(cargo.getNatureofCargo());
				cargoDetailEBean.setItem_type(cargo.getItemType());
				cargoDetailEBean.setCargo_movement(cargo.getCargoMovement());
				cargoDetailEBean.setNumber_of_packages(cargo.getNumberofPackages());
				cargoDetailEBean.setType_of_packages(cargo.getTypeofPackages());
				cargoDetailEBean.setGross_weight(cargo.getGrossweight());
				cargoDetailEBean.setUnit_of_weight(cargo.getUnitofWeight());
				cargoDetailEBean.setMarks_of_numbers(cargo.getMarksofNumbers());
				cargoDetailEBean.setGoods_description(cargo.getGoodsDescription());
				cargoDetailEBean.setUno_code(cargo.getUNOCode());
				cargoDetailEBean.setImo_code(cargo.getIMOCodde());
				
				cargoDetailEBean.setCreated_by(header.getCreated_by());
				cargoDetailEBean.setCreated_on(header.getCreated_on());
				
				//ContainerPojo cont = cargo.getContainer(0);
				
				AddressPojo[] address1List = (AddressPojo[])cargo.getAddress1();
				/** address 2 field comented on 08.07.2013, as per UAT from Tuticorin. **/
				//AddressPojo[] address2List = (AddressPojo[])cargo.getAddress2();
				
				/** following if clause added on 22.11.2012,by Prosenjit for optional DOD list **/
				//try{
				if(( ContainerPojo[])cargo.getContainer() != null ){
					ContainerPojo[] containerList  = (ContainerPojo[])cargo.getContainer();
				ArrayList<IGMContainerDetailSTEBean> contList = new ArrayList<IGMContainerDetailSTEBean>();
				for(int j = 0;j<containerList.length;j++){
					ContainerPojo container = containerList[j];
					
					IGMContainerDetailSTEBean containerDetailBean = new IGMContainerDetailSTEBean();
					
					int srl = j+1;
					//pk
					containerDetailBean.setChpoi03_document_number(headerSt.getChpoi03_document_number());
					containerDetailBean.setChpoi03_amendment_number(headerSt.getChpoi03_amendment_number());
					containerDetailBean.setChpoi03_cont_srl_no(String.valueOf(srl));
					//pk
					
					containerDetailBean.setMessage_type(container.getMessageType());
					containerDetailBean.setCustom_house_code(container.getCustomsHouseCode());
					containerDetailBean.setImo_code_of_vessel(container.getIMOCodeofVessel());
					containerDetailBean.setVessel_code(container.getVesselCode());
					containerDetailBean.setVoyage_no(container.getVoyageNo());
					containerDetailBean.setIgm_date_s(container.getIGMDate());
					containerDetailBean.setLine_no(container.getLineNumber());
					containerDetailBean.setSub_line_no(container.getSublineNumber());
					containerDetailBean.setContainer_no(container.getContainerNo());
					containerDetailBean.setContainer_seal_no(container.getContainerSealNo());
					containerDetailBean.setContainer_seal_no(container.getContainerSealNo());
					containerDetailBean.setContainer_status(container.getContainerStatus());
					containerDetailBean.setTotal_no_of_packages_in_cont(container.getTotalNoofPackagesinContainer());
					containerDetailBean.setContainer_weight(container.getContainerweight());
					containerDetailBean.setIso_code(container.getISOCode());
					containerDetailBean.setSoc_flag(container.getSOCFlag());
					containerDetailBean.setIgm_no(headerSt.getIgm_no());
					containerDetailBean.setCreated_by(header.getCreated_by());
					containerDetailBean.setCreated_on(header.getCreated_on());
					
					contList.add(containerDetailBean);
					}
					if(contList.size() > 0 ){
						headerSt.setContainer(contList);
					}
				}
				/*}catch(Exception e){		//commented out.
					ContainerPojo[] containerList  = (ContainerPojo[])cargo.getContainer();
					ArrayList<IGMContainerDetailSTEBean> contList = new ArrayList<IGMContainerDetailSTEBean>();
					for(int j = 0;j<containerList.length;j++){
						ContainerPojo container = containerList[i];
						
						IGMContainerDetailSTEBean containerDetailBean = new IGMContainerDetailSTEBean();
						
						int srl = j+1;
						//pk
						containerDetailBean.setChpoi03_document_number(headerSt.getChpoi03_document_number());
						containerDetailBean.setChpoi03_amendment_number(headerSt.getChpoi03_amendment_number());
						containerDetailBean.setChpoi03_cont_srl_no(String.valueOf(srl));
						//pk
						
						containerDetailBean.setMessage_type(container.getMessageType());
						containerDetailBean.setCustom_house_code(container.getCustomsHouseCode());
						containerDetailBean.setImo_code_of_vessel(container.getIMOCodeofVessel());
						containerDetailBean.setVessel_code(container.getVesselCode());
						containerDetailBean.setVoyage_no(container.getVoyageNo());
						containerDetailBean.setIgm_date_s(container.getIGMDate());
						containerDetailBean.setLine_no(container.getLineNumber());
						containerDetailBean.setSub_line_no(container.getSublineNumber());
						containerDetailBean.setContainer_no(container.getContainerNo());
						containerDetailBean.setContainer_seal_no(container.getContainerSealNo());
						containerDetailBean.setContainer_seal_no(container.getContainerSealNo());
						containerDetailBean.setContainer_status(container.getContainerStatus());
						containerDetailBean.setTotal_no_of_packages_in_cont(container.getTotalNoofPackagesinContainer());
						containerDetailBean.setContainer_weight(container.getContainerweight());
						containerDetailBean.setIso_code(container.getISOCode());
						containerDetailBean.setSoc_flag(container.getSOCFlag());
						containerDetailBean.setIgm_no(headerSt.getIgm_no());
						containerDetailBean.setCreated_by(header.getCreated_by());
						containerDetailBean.setCreated_on(header.getCreated_on());
						
						contList.add(containerDetailBean);
						}
						if(contList.size() > 0 ){
							headerSt.setContainer(contList);
						}
				}*/
				for(int k= 0 ;k<address1List.length;k++){
					AddressPojo address1 = address1List[k];
					cargoDetailEBean.setAddress_1(address1.getAddress1());
					cargoDetailEBean.setAddress_2(address1.getAddress2());
					cargoDetailEBean.setAddress_3(address1.getAddress3());
				}
				
				
				/*for(int p= 0 ;p<address2List.length;p++){
					AddressPojo address2 = address2List[p];
					cargoDetailEBean.setNp_address_1(address2.getAddress1());
					cargoDetailEBean.setNp_address_2(address2.getAddress2());
					cargoDetailEBean.setNp_address_3(address2.getAddress3());
				}*/
				
				cargoDetailList.add(cargoDetailEBean);
			}
			
			if(cargoDetailList.size() > 0)
				headerSt.setCargo(cargoDetailList);
			em.persist(headerSt);
			em.flush();
			//return new String[] {"success", pk};
			return new String[] {"success", null};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-JUNE-2012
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
		
		String chpoi03_document_number = "%" + (String)ob[0].toUpperCase().trim() + "%";
		String chpoi03_amendment_number ="%" + (String)ob[1].toUpperCase().trim() + "%";		
		String igm_no = "%" + (String)ob[2].toUpperCase().trim() + "%";
		String igm_date_s = "%" + (String)ob[3].toUpperCase().trim() + "%";
		//Date igm_date = ModelUtil.stringToDate(igm_date_s);
		String imo_code_of_vessel = "%" + (String)ob[4].toUpperCase().trim() + "%";
		String statusFlagDesc = "%" + (String)ob[5].toUpperCase().trim() + "%";
		String user = "%" + (String)ob[6].toUpperCase().trim() + "%";
		
		Query query = em
				.createQuery("SELECT b FROM IGMHeaderEBean b"
						+" WHERE UPPER(NVL(b.chpoi03_document_number,' ')) LIKE ?1"
						+" AND UPPER(NVL(b.chpoi03_amendment_number,'-99999')) LIKE ?2"
						+" AND UPPER(NVL(b.igm_no,'-99999')) LIKE ?3"
						+" AND UPPER(NVL(TO_CHAR(b.igm_date, 'DD-MM-YYYY'),' ')) LIKE ?4"
						+" AND UPPER(NVL(b.imo_code_of_vessel,' ')) LIKE ?5"
						+" AND UPPER(DECODE(b.status_flag,'D','Draft','S','Submit')) LIKE ?6"
						
						/* Achintya Start - 27012014
						 * Type of Change: Block the Created by Validation.
						 * Reason for Change: To resolve the bug...
						 * Issue ID: CR27JAN14_0207 
						 * */
						//+" AND b.created_by LIKE ?7"
						/* Achintya End - 27012014 */
						
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, chpoi03_document_number);
		query.setParameter(2, chpoi03_amendment_number);
		query.setParameter(3, igm_no);
		query.setParameter(4, igm_date_s);
		query.setParameter(5, imo_code_of_vessel);
		query.setParameter(6, statusFlagDesc);
		
		/* Achintya Start - 27012014
		 * Type of Change: Block the Created by Field set.
		 * Reason for Change: To resolve the bug...
		 * Issue ID: CR27JAN14_0207 
		 * */
//		query.setParameter(7, user);
		/* Achintya End - 27012014 */
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	

	/*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		05-JUN-2012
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
	
	// Validation added by PROSENJIT on 23.08.2012, as instructed by Subhabrata da.
		public Object checkAlphaNumeric(Object ob) {
    	
		IGMContainerDetailEBean obj = (IGMContainerDetailEBean)ob;
    	
    	Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql= "SELECT po_process_pkg.PO_VALIDATE_CONT_NO('"+obj.getContainer_no()+"') from dual";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1 != null && rs1.next()){
				query = rs1.getString(1);
			}
			rs1.close();
			stmt1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return query;
    	
    }
	
}
