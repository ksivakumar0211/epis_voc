package model.containerOperations.transaction.coprar;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;



import model.containerOperations.util.FilteredSql;
import model.util.EjbProperties;
import model.util.ModelUtil;


import model.util.parse.XmlParser;

/**
 * Session Bean implementation class CoprarSBean
 */
@Stateless
public class CoprarSBean implements CoprarSBeanRemote, CoprarSBeanLocal {
	@PersistenceContext
	EntityManager em;	
	
	/**
     * Default constructor. 
     */
    public CoprarSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		CoprarEBean coprarEBean = (CoprarEBean) obj;
				
		try {
			String coprar_document_number = ModelUtil.getMaxValPK("CT_TH_COPRAR_PCS","COPRAR_DOCUMENT_NUMBER","COP/",10);
			coprarEBean.setCoprar_document_number(coprar_document_number);
			
			coprarEBean.setCoprar_amendment_number(String.valueOf(0));
			coprarEBean.setCoprar_closure("N");
			coprarEBean.setCoprar_activity("N");
			coprarEBean.setMessage_type("F");
			
			
			
			if(coprarEBean.getCoprarDtlEBeanList() != null)
			{
				ArrayList coprarDtlEBeanList = (ArrayList)coprarEBean.getCoprarDtlEBeanList();
				
				
				for(int ctr = 0;coprarDtlEBeanList != null && ctr < coprarDtlEBeanList.size();ctr++)
				{
					CoprarDtlEBean coprarDtlEBean = (CoprarDtlEBean)coprarDtlEBeanList.get(ctr);
	
					coprarDtlEBean.setCoprar_document_number(coprarEBean.getCoprar_document_number());
					
					coprarDtlEBean.setCoprar_amendment_number(coprarEBean.getCoprar_amendment_number());
					
					coprarDtlEBean.setCoprar_dtl_srlno(Integer.toString(ctr + 1));
					
					coprarDtlEBean.setMessage_type(coprarEBean.getMessage_type());
					
					coprarDtlEBean.setCreated_by(coprarEBean.getCreated_by());
					
					coprarDtlEBean.setCreated_on(coprarEBean.getCreated_on());
					
				}
				
			}
			
			
						
			em.persist(coprarEBean);
			em.flush();
			return new String[] { "success",coprarEBean.getCoprar_document_number()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		CoprarEBean coprarEBean = (CoprarEBean) obj;
		
		try {
			
			coprarEBean.setCoprar_document_number(coprarEBean.getCoprar_document_number().split(",")[0]);
			coprarEBean.setCoprar_amendment_number(coprarEBean.getCoprar_amendment_number().split(",")[0]);
			
			if(coprarEBean.getCoprarDtlEBeanList() != null){
				ArrayList coprarDtlEBeanList = (ArrayList)coprarEBean.getCoprarDtlEBeanList();
				
				for(int i=0;coprarDtlEBeanList  !=null & i< coprarDtlEBeanList.size();i++){
					CoprarDtlEBean coprarDtlEBean = (CoprarDtlEBean)coprarDtlEBeanList.get(i);
					coprarDtlEBean.setModified_by(coprarEBean.getModified_by());
					coprarDtlEBean.setModified_on(coprarEBean.getModified_on());
					coprarDtlEBean.setMessage_type(coprarEBean.getMessage_type());
				}
				
			}
			
		
			
			em.merge(coprarEBean);
			em.flush();
			
			 
			return new String[] { "success",coprarEBean.getCoprar_document_number()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		
	
		return null;
	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
				.createQuery(" SELECT a "
						+ " FROM CoprarEBean a "
						+ " ORDER BY a.coprar_document_number, a.coprar_amendment_number ");		

		

		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
				
			String[] pkValArry=(String[])obj;
			
			CoprarEBean coprarEBean = new CoprarEBean();
			
			coprarEBean = em.find(CoprarEBean.class,new CoprarPK(pkValArry[0],pkValArry[1]));
			
			
			

			ModelUtil.loadData(coprarEBean.getCoprarDtlEBeanList());
			
			
			
		
					
		return coprarEBean;
	}
 	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			
		/*	String delQuery="SELECT d FROM CoprarEBean d";
			
			Query query = em.createQuery(delQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			for(int i=0;i<resultList.size();i++)
			{
				CoprarEBean header=(CoprarEBean)resultList.get(i);
				String docNumber=header.getCoprar_document_number();
				String amendNumber=header.getCoprar_amendment_number();
				
				CoprarEBean coprarSTEBean=(CoprarEBean) 
						em.find(CoprarEBean.class,new CoprarPK(docNumber,amendNumber));
				
				em.remove(header);
				
				
			}*/
			
			
			CoprarEBean header=(CoprarEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			
			if(header.getXmlPathFileName()!=null){
				try {
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","#");
					
				} catch (Exception e) {
					e.printStackTrace();
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
			}
			String fileName=key+"#"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+"AdvContainerList.xml";//header.getXmlPath_file();//
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"AdvContainerList.xsd";
			
			XmlParser parser = new XmlParser();
			AdvContainerList advContainerList = (AdvContainerList) parser.parse(xmlFilePath,
					AdvContainerList.class);
			
			
			
			AdvContainerList.DocumentHeader documentHeader= (AdvContainerList.DocumentHeader)advContainerList.getDocumentHeader();
			
			AdvContainerList.DocumentDetails documentDetails= (AdvContainerList.DocumentDetails)advContainerList.getDocumentDetails();
			
			// Header Retrieval
			AdvContainerList.DocumentDetails.COPRARHeader coprarHeader= documentDetails.getCOPRARHeader();
			
			// Detail List Retrieval
			AdvContainerList.DocumentDetails.COPRARDetailsSummary coprarDetailsSummary= documentDetails.getCOPRARDetailsSummary();
			
			List<AdvContainerList.DocumentDetails.COPRARDetailsSummary.COPRARItem> coprarItemList= (List<AdvContainerList.DocumentDetails.COPRARDetailsSummary.COPRARItem>)coprarDetailsSummary.getCOPRARItem();
			
			CoprarSTEBean headerSt=new CoprarSTEBean();
			List<CoprarDtlSTEBean> cargoDtlList = new ArrayList<CoprarDtlSTEBean>();
			AdvContainerList.DocumentHeader.DocumentReference documentReference = documentHeader.getDocumentReference();
			
			String pk = ModelUtil.getMaxValPK("CT_TH_COPRAR_PCS_ST","COPRAR_DOCUMENT_NUMBER", "COP/", 10);
			headerSt.setCoprar_amendment_number("0");
			headerSt.setCoprar_document_number(pk);//"PCS"
			
			headerSt.setCoprar_common_ref_number(String.valueOf(documentReference.getCommonRefNumber()));
			//documentReference.getDocumentName();
			//documentReference.getDocumentNumber();
			//documentReference.getDocumentType();
			headerSt.setCoprar_closure("N");
			headerSt.setCoprar_activity("N");
			headerSt.setMessage_type("F");
			headerSt.setStatus_flag("D");
			//documentReference.getMessageType();
			headerSt.setSender_id(documentReference.getSenderID());
			
		
			int i = 1;
			
			List<CoprarDtlSTEBean> coprarDtlEBeanList = new ArrayList<CoprarDtlSTEBean>();
			
			for(AdvContainerList.DocumentDetails.COPRARDetailsSummary.COPRARItem coprarItemOb:coprarItemList){
				
				CoprarDtlSTEBean coprarDtlSTEBean = new CoprarDtlSTEBean();
				coprarDtlSTEBean.setAgent_cont_seal_no(coprarItemOb.getSAContSealNumber());
				coprarDtlSTEBean.setArrival_mode(coprarItemOb.getArrivalMode());
				coprarDtlSTEBean.setBl_no(coprarItemOb.getBLNumber());
				coprarDtlSTEBean.setCargo_desc(coprarItemOb.getCargoDesc());
				coprarDtlSTEBean.setCargo_type(coprarItemOb.getCargoType());
				coprarDtlSTEBean.setCont_agent_code(coprarItemOb.getCACode());
				coprarDtlSTEBean.setCont_gross_weight(String.valueOf(coprarItemOb.getContainerGrossWeight()));
				coprarDtlSTEBean.setCont_no(coprarItemOb.getContainerNumber());
				coprarDtlSTEBean.setCont_tare_weight(String.valueOf(coprarItemOb.getContainerTareWeight()));
				coprarDtlSTEBean.setCont_type(coprarItemOb.getContainerStatus());
				coprarDtlSTEBean.setCoprar_amendment_number(headerSt.getCoprar_amendment_number());
				coprarDtlSTEBean.setCoprar_document_number(headerSt.getCoprar_document_number());
				coprarDtlSTEBean.setCoprar_dtl_srlno(Integer.toString(i +1));
				//coprarDtlSTEBean.setCreated_by(coprarItemOb.getC);
				//coprarDtlSTEBean.setCoprarEBean(coprarEBean);
			//	coprarDtlSTEBean.setCreated_on(created_on);
				coprarDtlSTEBean.setCustom_cont_seal_no(coprarItemOb.getCustomsContSealNumber());
				coprarDtlSTEBean.setDestination_port(coprarItemOb.getPortOfDischarge());
				coprarDtlSTEBean.setDimention_code(coprarItemOb.getDimCode());
				coprarDtlSTEBean.setDischarge_port(coprarItemOb.getPortOfDischarge());
				coprarDtlSTEBean.setDisposal_mode(coprarItemOb.getDisposalMode());
				coprarDtlSTEBean.setEquip_status_code(coprarItemOb.getEquipmentStatusCode());
				coprarDtlSTEBean.setHouse_bl_no(coprarItemOb.getHouseBLNumber());
				coprarDtlSTEBean.setIcd_indicator(coprarItemOb.getICDIndicator());
				coprarDtlSTEBean.setIgm_line_no(String.valueOf(coprarItemOb.getIGMLineNumber()));
				coprarDtlSTEBean.setIgm_sub_line_no(String.valueOf(coprarItemOb.getIGMSubLineNumber()));
				coprarDtlSTEBean.setImo_class(coprarItemOb.getIMOClass());
				coprarDtlSTEBean.setIso_code(coprarItemOb.getContainerISOCode());
				coprarDtlSTEBean.setLoading_port(coprarItemOb.getPortOfLoading());
				coprarDtlSTEBean.setMax_temperature(String.valueOf(coprarItemOb.getMaxTempt()));
				coprarDtlSTEBean.setMessage_type(headerSt.getMessage_type());
				coprarDtlSTEBean.setMin_temperature(String.valueOf(coprarItemOb.getMinTempt()));
				//coprarDtlSTEBean.setModified_by(modified_by);
				//coprarDtlSTEBean.setModified_on(modified_on);
				coprarDtlSTEBean.setOrigin_port(coprarItemOb.getPortOfOrigin());
				coprarDtlSTEBean.setOver_dim_height(String.valueOf(coprarItemOb.getOverDimHigth()));
				coprarDtlSTEBean.setOver_dim_length(String.valueOf(coprarItemOb.getOverDimLength()));
				coprarDtlSTEBean.setOver_dim_width(String.valueOf(coprarItemOb.getOverDimWidth()));
				coprarDtlSTEBean.setPlace_of_staffing(coprarItemOb.getPlaceOfStuffing());
				coprarDtlSTEBean.setSoc_flag(coprarItemOb.getSOCFlag());
				coprarDtlSTEBean.setUn_no(coprarItemOb.getUNNumber());
				coprarDtlSTEBean.setUnit_of_temperature(coprarItemOb.getTempUnit());
				coprarDtlSTEBean.setCreated_by(header.getCreated_by());
				coprarDtlSTEBean.setCreated_on(header.getCreated_on());
				coprarDtlEBeanList.add(coprarDtlSTEBean);
				
				i++;
				
			}
		
			
			
			headerSt.setCoprarDtlEBeanList(coprarDtlEBeanList);
			
			
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			
			headerSt.setVcn(coprarHeader.getVCN());
			headerSt.setImo_no(coprarHeader.getIMONumber());
			headerSt.setVessel_code(coprarHeader.getCallSign());
			headerSt.setVoyge_number(coprarHeader.getVoyageNumber());
			headerSt.setTerminal_op_dock_code(coprarHeader.getTOOrDockCode());
			headerSt.setCountry_code(coprarHeader.getFlagCountryCode());
			headerSt.setAgent_code(coprarHeader.getSACode());
			headerSt.setIgm_no(String.valueOf(coprarHeader.getIGMNumber()));
			headerSt.setIgm_date_s(String.valueOf(coprarHeader.getIGMDate()));
			headerSt.setRotation_no(String.valueOf(coprarHeader.getRotationNumber()));
			headerSt.setRotation_date_s(String.valueOf(coprarHeader.getRotationNumberDate()));
			headerSt.setTot_no_of_cont(String.valueOf(coprarHeader.getTotNoContainer()));
			
			
			
			em.persist(headerSt);
			em.flush();
			return new String[] {"success", "PCS"};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}
 	
 	/*********************************************************************
	*
	* Method Name:			populateOperationCodeLookup
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public ArrayList populateVcnDetails(Object obj) {
		// TODO Auto-generated method stub
		
		String queryStr = "SELECT d FROM CoprarVcnVWEBean d";
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		return FilteredSql.filteredShow(columnsName, columnsValue, "CoprarEBean", em);
	}

}
