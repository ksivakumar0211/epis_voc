package controller.portOperation.application.vesselDocumentUpload;

import java.util.ArrayList;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.agent.master.vesselProfile.VesselProfileEBean;
import model.portOperation.application.letExportOrderApplication.LetExportOrderApplicationEBean;
import model.portOperation.application.vesselDocumentUpload.IVesselDocumentUploadSBeanGeneric;
import model.portOperation.application.vesselDocumentUpload.VesselDocumentUploadEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselDocumentUploadAction extends CommonActionHandler 
{
	private static final long serialVersionUID = 1L;
	IVesselDocumentUploadSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusDesc;
	
    private VesselDocumentUploadEBean bean;
	
	private static final String ADD_PAGE_NAME = "Port Operation.Application.Vessel Document Upload.Add";
	private static final String EDIT_PAGE_NAME = "Port Operation.Application.Vessel Document Upload.Edit";	
	private static final String SHOW_PAGE_NAME = "Port Operation.Application.Vessel Document Upload.Show";
	
	
	public VesselDocumentUploadAction()  // No Argument Constructor of The Class
	{
		super();
		//populateDropDown();
		objLocalRemote = getSBean();
	}


	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}


	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}

	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
						
		/*Detail Tab Drop Down Starts Here*/
		statusDesc = new ArrayList<CntCombo>();
			
		statusDesc.add(new CntCombo("N", "New"));
		statusDesc.add(new CntCombo("C", "Verified & Confirmed by Operational Department"));
		statusDesc.add(new CntCombo("V", "Verified by Finance Department"));         //status flag 
		
		
		/*Detail Tab Drop Down Ends Here*/
		
		return null;
	}


	public VesselDocumentUploadEBean getBean() {
		return bean;
	}
	public void setBean(VesselDocumentUploadEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselDocumentUploadSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselDocumentUploadSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselDocumentUploadSBeanGeneric) obj;

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((VesselDocumentUploadAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		//bean.setZone_id(zoneID);		
		//String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		//bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Document Upload Added Successfully "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);
			return "add";
		}
		
		((VesselDocumentUploadAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		//showForAdd(request, response);		
		return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	@SuppressWarnings("unused")
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");	
		
		ArrayList<CntCombo> testarray = statusDesc;
		//statusDesc = new ArrayList<CntCombo>();
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		/*
		Object ob = objLocalRemote.getByPK(strPK);
		VesselDocumentUploadEBean ret = null;
		if(ob!=null)
		ret = (VesselDocumentUploadEBean)ob;
		*/
		
		VesselDocumentUploadEBean ret = null;
		try{
			ret = (VesselDocumentUploadEBean) objLocalRemote.getByPK(strPK);
			//================================================================================
			String vslUpload=ret.getUpload_document_path();
			
			String stflag=ret.getStatus();
			
			if(stflag.equals("N")){
				statusDesc = new ArrayList<CntCombo>();
				
				statusDesc.add(new CntCombo("N", "New"));
				statusDesc.add(new CntCombo("C", "Verified & Confirmed by Operational Department"));
				statusDesc.add(new CntCombo("V", "Verified by Finance Department")); 
			}else if(stflag.equals("C")){
					//statusDesc.remove(0);
					//statusDesc.remove(1);
				statusDesc = new ArrayList<CntCombo>();
				statusDesc.add(new CntCombo("C", "Verified & Confirmed by Operational Department"));
				statusDesc.add(new CntCombo("V", "Verified by Finance Department"));
				}else if(stflag.equals("V")){
					//statusDesc.remove(0);
					//statusDesc.remove(1);
					//statusDesc.remove(2);
					statusDesc = new ArrayList<CntCombo>();
					statusDesc.add(new CntCombo("V", "Verified by Finance Department"));

				}
			
			if(vslUpload !=null){
				try {
				
					ret.setUploadDocumentPath(ModelUtil.getUploadFile(vslUpload,strPK,"proj.server.fileupload.dir","#"));
					
				} catch (Exception e) {
						System.out.println("set Filein Bean : "+e.getMessage());
				}
			}
			//====================================================================
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
		if (actn != null)
		{
			((VesselDocumentUploadAction) actn).setBean(ret);			
		}
		////////////////////////////////////////
		// File Operation  : Start
		////////////////////////////////////////
		String key=strPK;
		
		if(ret.getUploadDocumentPath() !=null){
			ControllerUtil.setFileToDownload(ret.getUploadDocumentPath(),
					ret.getUpload_document_path(),
					key,request);
		}
		else
		{
			ret.setUploadDocumentPath_msg("No File Found");
		}
		////////////////////////////////////////
		// File Operation  : End
		////////////////////////////////////////
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((VesselDocumentUploadAction) actn).getBean();
		}
		
		String pk = bean.getTran_no();
		VesselDocumentUploadEBean oldBean = (VesselDocumentUploadEBean) objLocalRemote.getByPK(pk);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		//String slNo=oldBean.getSrl_no();
		//bean.setSrl_no(slNo);
		
		
				
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Document Upload Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		
		String tranNo=(String) request.getParameter("tran_no_rs");
		String vesselNo=(String) request.getParameter("vessel_no_rs");
		String vesselName=(String) request.getParameter("vsl_name_rs");
		String vesselDate=(String) request.getParameter("upload_date_s_rs");
		String docRefNo=(String) request.getParameter("document_ref_no_rs");
		String reqstId=(String) request.getParameter("request_id_cfs_no_rs");
		String service=(String) request.getParameter("service_rs");
		String documentType=(String) request.getParameter("document_type_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String user = sesInfo.getUserInfo().getLogin_id();
		System.out.println("Action"+user);
		
		
		if(tranNo==null)
			tranNo="";
		if(vesselNo==null)
			vesselNo="";
		if(vesselName==null)
			vesselName="";
		if(vesselDate==null)
			vesselDate="";
		if(docRefNo==null)
			docRefNo="";
		if(reqstId==null)
			reqstId="";
		if(service==null)
			service="";
		if(documentType==null)
			documentType="";
		if(user==null)
			user="";
		
		
		String[] param={tranNo,vesselNo,vesselName,vesselDate,docRefNo,reqstId,service,documentType,user};
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselDocumentUploadEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { //sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselDocumentUploadAction.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
		
		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LetExportOrderApplicationEBean.class.getName());
		}*/
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, atn, "edit");
		}
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Agent Delivery Order.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false,nan=false,notInRange=false,emptyDateField = false, inValidDate = false;
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Port Operation.Application.Vessel Document Upload.Add");
		else
			ControllerUtil.setPageName(request, "Port Operation.Application.Vessel Document Upload.Edit");
		
		
		if (actn != null)
		{
			bean = ((VesselDocumentUploadAction) actn).getBean();
		}

		if (bean != null) 
		{
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
			
			/* 'Document Reference No ' Field validation Starts */
			if (bean.getDocument_ref_no() == null || bean.getDocument_ref_no().length() <= 0) {
				addFieldError("bean.document_ref_no","Document Reference No is required.");
				found = true;
			}
			/* 'Document Reference No' Field validation Ends */
			
			/* 'Vessel No' Field validation Starts */
			/*if (bean.getVessel_no() == null || bean.getVessel_no().length() <= 0) {
				addFieldError("bean.vessel_no","Vessel No is required.");
				found = true;
			}*/
			/* 'Vessel No' Field validation Ends */
			
			/* 'Vessel Name ' Field validation Starts */
			/*if (bean.getVsl_name() == null || bean.getVsl_name().length() <= 0) {
				addFieldError("bean.vsl_name","Vessel Name is required.");
				found = true;
			}*/
			/* 'Vessel Name ' Field validation Ends */

			/* 'Date of Upload' Field validation Starts */
			if (bean.getUpload_date_s() == null || bean.getUpload_date_s().length() <= 0) {
				addFieldError("bean.upload_date_s","Date of Upload is required.");
				found = true;
			}
			
			
			/* 'Date of Upload' Field validation Ends */
			
			/* 'Upload Document' Field validation Starts */
			if (bean.getUploadDocumentPath() == null || bean.getUploadDocumentPath().length() <= 0) {
				addFieldError("bean.uploadDocumentPath","Document Upload is required.");
				found = true;
			}
			
			
			/* 'Upload Document' Field validation Ends */
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		/* Validation Logic:: 
		 * Date of Upload <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getUpload_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getUpload_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Date of Upload' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.upload_date_s","Date of Upload should be less than or equal to Current Date.");
			found = true;
		}
		/* SB Date Validation Ends*/
		
		
		
		
		
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		
		
		
		
		if (found)
		{		
						
			try {
				showForAdd(request,response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false,nan=false,notInRange=false,emptyDateField = false, inValidDate = false;
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Port Operation.Application.Vessel Document Upload.Add");
		else
			ControllerUtil.setPageName(request, "Port Operation.Application.Vessel Document Upload.Edit");
		
		
		if (actn != null)
		{
			bean = ((VesselDocumentUploadAction) actn).getBean();
		}

		if (bean != null) 
		{
		

			/* 'Date of Upload' Field validation Starts */
			if (bean.getUpload_date_s() == null || bean.getUpload_date_s().length() <= 0) {
				addFieldError("bean.upload_date_s","Date of Upload is required.");
				found = true;
			}
			
			
			
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		/* Validation Logic:: 
		 * Date of Upload <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getUpload_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getUpload_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Date of Upload' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.upload_date_s","Date of Upload should be less than or equal to Current Date.");
			found = true;
		}
		/* SB Date Validation Ends*/
		
		
		
		
		
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		
		
		
		
		if (found)
		{		
						
			try {
				showForAdd(request,response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			generateDocument
	* Date of Creation:		31-JAN-2014
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Document from Show Page.
	*
	********************************************************************/
	
	/*public String generateReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		//String pkArry[] = request.getParameter("pk").split(",");
		String strPK = (String) request.getParameter("pk");
		
		VesselDocumentUploadEBean ret = null;
		try{
			ret = (VesselDocumentUploadEBean) objLocalRemote.getByPK(strPK);
			//================================================================================
			String vslUpload=ret.getUpload_document_path();
			if(vslUpload !=null){
				try {
				
					ret.setUploadDocumentPath(ModelUtil.getUploadFile(vslUpload,strPK,"proj.server.fileupload.dir","#"));
					
				} catch (Exception e) {
						System.out.println("set Filein Bean : "+e.getMessage());
				}
			}
			//====================================================================
		}catch(Exception e){
			e.printStackTrace();
		}
		bean = new LetExportOrderApplicationEBean();
		bean.setChpoe07_document_number(pkArry[0]);
		bean.setChpoe07_amendment_number(pkArry[1]);
		return "reportFrmShowPage";
	}*/
	
	public String lookupVessel(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupVessel(request.getParameterMap()));
	}
	
	public String lookupReqIdCfs(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//request.setAttribute("AjaxData_NoPrint","Y");
		String vesselno=request.getParameter("bean.vessel_no");
		
		 //if(offerDate.equals(null) || offerDate.equals("") ){
		
		if(vesselno!=null && vesselno.toString().trim().length() > 0){
			
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupReqIdCfsNbl(request.getParameterMap(),vesselno));
		}
		else{
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupReqIdCfsBl(request.getParameterMap()));
		}
	}
	
	public String lookupDocmentType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		request.setAttribute("AjaxData_NoPrint","Y");
		return ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupDocmentType(request.getParameterMap()));
	}
	
	
}
