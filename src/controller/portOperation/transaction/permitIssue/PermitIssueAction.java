package controller.portOperation.transaction.permitIssue;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.permitApplication.IDProof1VWEBean;
//import model.portOperation.transaction.permitApplication.IPermitApplicationSBeanGeneric;
import model.portOperation.transaction.permitApplication.ModeOfOperation1VWEBean;
import model.portOperation.transaction.permitApplication.PartyCode1ViewEBean;
import model.portOperation.transaction.permitApplication.PermitApplicationEBean;
import model.portOperation.transaction.permitApplication.PermitApplicationViewEBean;
import model.portOperation.transaction.permitApplication.PermitArea1VWEBean;
import model.portOperation.transaction.permitApplication.PermitCategory1ViewEBean;
import model.portOperation.transaction.permitApplication.PermitType1VWEBean;
import model.portOperation.transaction.permitApplication.VehicleType1EBean;
import model.portOperation.transaction.permitIssue.IPermitIssueSBeanGeneric;
import model.portOperation.transaction.permitIssue.PermitIssueSBean;
import model.portOperation.transaction.permitIssue.PhotoPassEBean;
import model.portOperation.transaction.permitIssue.PhotoViewEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class PermitIssueAction  extends CommonActionHandler{
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Photo Pass Issue.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Photo Pass Issue.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Photo Pass Issue.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Photo Pass Issue.Show";
	private static final String DETAIL_PAGE_NAME = "Port Operation.Transaction.Photo Pass Issue.Detail";
	private static final String PHOTO_SHOW_PAGE_NAME = "Port Operation.Transaction.Photo Pass Issue.photoShow";
	
	private static final long serialVersionUID = 1L;
	IPermitIssueSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc,consFlagDesc;
	
	private PermitApplicationEBean bean;
	private PhotoPassEBean photoBean;
	private PhotoViewEBean	viewBean;
	
	

	public PermitIssueAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/* Getter and Setter Methods of all Description Variables */
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getConsFlagDesc() {
		return consFlagDesc;
	}

	public void setConsFlagDesc(ArrayList<CntCombo> consFlagDesc) {
		this.consFlagDesc = consFlagDesc;
	}
	public PermitApplicationEBean getBean() {
		return bean;
	}

	public void setBean(PermitApplicationEBean bean) {
		this.bean = bean;
	}

	//PhotoPassEBean
	public PhotoPassEBean getPhotoBean() {
		return photoBean;
	}

	public void setPhotoBean(PhotoPassEBean photoBean) {
		this.photoBean = photoBean;
	}
	//PhotoPassEBean
	
	//PhotoViewEBean
	public PhotoViewEBean getViewBean() {
		return viewBean;
	}

	public void setViewBean(PhotoViewEBean viewBean) {
		this.viewBean = viewBean;
	}
	//PhotoViewEBean
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		statusFlagDesc = new ArrayList<CntCombo>();
		consFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		consFlagDesc.add(new CntCombo("N", "No"));
		consFlagDesc.add(new CntCombo("Y", "Yes"));
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPermitIssueSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PermitIssueSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPermitIssueSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		02-JULY-2012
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
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

/*		if (actn != null) {
			bean = ((PermitIssueAction) actn).getBean();
			
			 Set the Selected Zone ID - Start 
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			 Set the Selected Zone ID - End 
		}
			ControllerUtil.setAuditInfo(request, bean);
			
			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Permit Application Added Successfully");
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);	
				return "add";
			}
			
			ControllerUtil.multiEntryClean(request);
			((PermitIssueAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return show( request, response, actn); */ // Forward name
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		PermitApplicationEBean ret = (PermitApplicationEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		if (actn != null)
			((PermitIssueAction) actn).setBean(ret);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		/*if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}*/
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		/*if (actn != null)
		{
			bean = ((PermitIssueAction) actn).getBean();
			
			 Set the Selected Zone ID - Start 
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			 Set the Selected Zone ID - End 
		}
		
		PermitApplicationEBean oldBean = (PermitApplicationEBean) objLocalRemote.getByPK(new String[] {bean.getPermit_document_number(),bean.getPermit_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Permit Issue Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		*/
		////
		if (actn != null) {
			photoBean = ((PermitIssueAction) actn).getPhotoBean();
			viewBean = ((PermitIssueAction) actn).getViewBean();
		}
		ControllerUtil.setAuditInfo(request, photoBean);
		Object ret1 = objLocalRemote.upload(photoBean,viewBean);
		
		if (((String[])ret1)[0].equals("success")) {

			//Procedure Call
		/*	Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
		*/
			//Procedure Call
			ControllerUtil.setPageSuccessMessage(request,"Updloaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret1)[1]);
			//return "detail";
		}
		//////
		/*Image Upload*/
		/*if (actn != null) {
			photoBean = ((PermitIssueAction) actn).getPhotoBean();
		}
		ControllerUtil.setAuditInfo(request, photoBean);
		Object ret1 = objLocalRemote.upload(photoBean);
		
		if (((String[])ret1)[0].equals("success")) {

			
			ControllerUtil.setPageSuccessMessage(request,"Updloaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret1)[1]);
			return "detail";
		}
		
		((PermitIssueAction) actn).setBean(null);*/
		//return "detail";
		//return show(request, response, actn);
		return "photoShow";
	}
	
	/*********************************************************************
	*
	* Method Name:			detail
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String detail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		//PermitApplicationEBean ret1 = (PermitApplicationEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		PhotoViewEBean ret2 = (PhotoViewEBean) objLocalRemote.getByPK2(pkValArry[0]);
		if (actn != null) {
			((PermitIssueAction) actn).setViewBean(ret2);
		}
		//ControllerUtil.setPageName(request, DETAIL_PAGE_NAME);
		ControllerUtil.setPageName(request, DETAIL_PAGE_NAME);
		//ControllerUtil.enableViewMode(request);				
		//return "detail"; // Forward name
		return ControllerUtil.multiEntrySetForward(request, "detail");
	}
	
	/*********************************************************************
	*
	* Method Name:			detailSave
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String detailSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		
	
		return photoShow(request, response, actn);
	}
	
/*	/////////////////
	public String report(){
	String fname = "rpt_" + new java.util.Date().getTime()+".pdf";
	String repPath = "C:\\Documents and Settings\\Amritava\\Desktop";
	String repRun = "D:\\ReportServer\\ora_rep\\orant\\BIN\\RWRUN60.EXE userid=episvoc/episvoc@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcp)(HOST=10.12.1.195)(PORT=1521))(CONNECT_DATA=(SID=ORCL)))";
  String pKey= viewBean.getCard_number();

	if(repRun==null)
	{
	  repRun = new String(this.readFileData(repPath,"report.properties"));
	//  application.setAttribute("report.properties",repRun);
	}
	String param = "P_REPORT_URL="+request.getRequestURL()+" P_STAFF="+session.getAttribute("StaffNo");
	Enumeration e = request.getParameterNames();
	while(e.hasMoreElements())
	{
	    String key = (String)e.nextElement();
	    String val = request.getParameter(key);
	    if(key.equals("report"))val=repPath+"/"+val;
	    param = param + " "+key+"='"+val+"'";
	}
	String exec = repRun+" destype=file desname="+fname+" desformat=pdf PRINTJOB=NO PARAMFORM=NO BATCH=YES "+param;
	System.out.println(exec);

	Process proc = Runtime.getRuntime().exec(exec);
	proc.waitFor();
	File file = new File(fname);
	if(file.exists())
	{
	  FileInputStream is = new FileInputStream(file);
	  byte[] bytes = new byte[(int)file.length()];
	  is.read(bytes);is.close();
	  System.out.println( file.delete() );
	  System.out.println("bytes.length:"+bytes.length);
	  OutputStream s = response.getOutputStream();
	  s.write(bytes);
	  s.flush();
	}
	
	}
	
	 public byte[] readFileData(String fpath, String fname)
	  {
	    String filename = fname.replaceAll("[/]","#");
	    File file = new File(fpath+"/"+filename);
	    if(!file.exists())return null;
	    try
	    {
	      FileInputStream is = new FileInputStream(file);
	      byte[] bytes = new byte[(int)file.length()];
	      is.read(bytes);is.close();
	      return bytes;
	    }
	    catch (Exception e)
	    {
	      e.printStackTrace();
	      return null;
	    }
	  }*/
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}		
		
		String[] pk = {pkValArry[0],pkValArry[1]};
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Permit Application Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Permit Application");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Permit Application...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			photoShow
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String photoShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, PHOTO_SHOW_PAGE_NAME);
		return "photoShow"; // Forward name
	}
	

	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String applNo = request.getParameter("application_number_rs");
		String applDt = request.getParameter("application_date_s_rs");
		String applNm = request.getParameter("applicant_name_rs");
		String permitCat = request.getParameter("permit_category_rs");
		String permitTypeId = request.getParameter("permit_type_id_rs");
		String operationCode = request.getParameter("operation_code_rs");
		String permitAreaId = request.getParameter("permit_area_id_rs");
		String validFrm = request.getParameter("valid_from_s_rs");
		String validTill = request.getParameter("valid_till_s_rs");
		String statFlg = request.getParameter("statusFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(applNo == null)
			applNo ="";
		if(applDt == null)
			applDt ="";
		if(applNm == null)
			applNm ="";
		if(permitCat == null)
			permitCat ="";
		if(permitTypeId == null)
			permitTypeId ="";
		if(operationCode == null)
			operationCode ="";
		if(permitAreaId == null)
			permitAreaId ="";
		if(validFrm == null)
			validFrm ="";
		if(validTill == null)
			validTill ="";
		if(statFlg == null)
			statFlg ="";
		
		String[] obArry = {
				applNo,
				applDt,
				applNm,
				permitCat,
				permitTypeId,
				operationCode,
				permitAreaId,
				validFrm,
				validTill,
				statFlg,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PermitApplicationViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow1
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow1(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String issueNo = request.getParameter("issue_number_rs");
		String path = request.getParameter("photo_file_rs");
		String cardNo = request.getParameter("card_number_rs");
		String issueDt = request.getParameter("issue_date_rs");
		String passType = request.getParameter("pass_type_rs");		
		String permitCat = request.getParameter("permit_category_rs");
		String applNo= request.getParameter("application_number_rs");
		String applName = request.getParameter("applicant_name_rs");
		String orgName = request.getParameter("organization_name_rs");
		String permitArea = request.getParameter("permit_area_rs");
		String permitAccessNo = request.getParameter("permit_assess_number_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		
		if(issueNo == null)
			issueNo ="";
		if(path == null)
			path ="";
		if(cardNo == null)
			cardNo ="";
		if(issueDt == null)
			issueDt ="";
		if(passType == null)
			passType ="";
		if(permitCat == null)
			permitCat ="";
		if(applNo == null)
			applNo ="";
		if(applName == null)
			applName ="";
		if(orgName == null)
			orgName ="";
		if(permitArea == null)
			permitArea ="";
		if(permitAccessNo == null)
			permitAccessNo ="";
	
		String[] obArry = {
				issueNo,
				path,
				cardNo,
				issueDt,
				passType,
				permitCat,
				applNo,
				applName,
				orgName,
				permitArea,
				permitAccessNo,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow1(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PhotoViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, PHOTO_SHOW_PAGE_NAME);
		return "photoShow"; // Forward name
	}
	
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		02-JULY-2012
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
	* Method Name:			formValidate
	* Date of Creation:		02-JULY-2012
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
		
		/*if(vTask.equals("detail")) {
			return null;
		}*/
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAdd(request, response, atn, "add");
		}
		
		/* *****************************
		 * EDIT PAGE VALIDATION Starts *
		 * *****************************/
		/*if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateEdit(request, response, atn, "edit");
		}*/
		
//		if (vTask != null && vTask.length() > 0 && vTask.equals("photoShow"))
//		{
//			return validateEdit(request, response, atn, "photoShow");
//		}
		
	/*if (vTask != null && vTask.length() > 0 && vTask.equals("detailSave"))
		{
			return validateEdit(request, response, atn, "detail");
		}*/
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange , nan, wrongFormat;
		
		if (actn != null)
		{
			bean = ((PermitIssueAction) actn).getBean();
		}

		if (bean != null) 
		{
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
			
			/* 'Application Number' Field validation Starts */
			if (bean.getApplication_number() == null || bean.getApplication_number().length() <= 0) {
				addFieldError("bean.application_number","Application Number is required.");
				found = true;
			}
			else
			{
				/* Duplicate Checking for 'Application Number' */
				Boolean result =  objLocalRemote.checkApplNoForAdd(bean); 
				if(result == true)
				{
					addFieldError("bean.application_number","Application Number already exists.");
					found = true;
				}
			}
			/* 'Application Number' Field validation Ends */
		
			/* 'Application Date' Field validation Starts */
			if (bean.getApplication_date_s()== null || bean.getApplication_date_s().length() <= 0) {
				addFieldError("bean.application_date_s","Application Date is required.");
				found = true;
			}
			/* 'Application Date' Field validation Ends */
			
			/* 'Applicant Name' Field validation Starts */
			if (bean.getApplicant_name()== null || bean.getApplicant_name().length() <= 0) {
				addFieldError("bean.applicant_name","Applicant Name is required.");
				found = true;
			}
			/* 'Applicant Name' Field validation Ends */
			
			/* 'Contact Number' Field validation Starts */
			if (bean.getContact_no()== null || bean.getContact_no().length() <= 0) {
				addFieldError("bean.contact_no","Contact Number is required.");
				found = true;
			}
			/* 'Contact Number' Field validation Ends */
			
			/* 'Permit Category' Field validation Starts */
			if (bean.getPermit_category()== null || bean.getPermit_category().length() <= 0) {
				addFieldError("bean.permit_category","Permit Category is required.");
				found = true;
			}
			/* 'Permit Category' Field validation Ends */
			
			/* 'Permit Type ID' Field validation Starts */
			if (bean.getPermit_type_id()== null || bean.getPermit_type_id().length() <= 0) {
				addFieldError("bean.permit_type_id","Permit Type ID is required.");
				found = true;
			}
			/* 'Permit Type ID' Field validation Ends */
			
			/* 'Operation Code' Field validation Starts */
			if (bean.getOperation_code()== null || bean.getOperation_code().length() <= 0) {
				addFieldError("bean.operation_code","Operation Code is required.");
				found = true;
			}
			/* 'Operation Code' Field validation Ends */
			
			/* 'Vehicle Type' Field validation Starts */
			if(bean.getVehicle_no().isEmpty() == false || bean.getVehicle_no().length()>0)
			{
				if (bean.getVehicle_type()== null || bean.getVehicle_type().length() <= 0) {
					addFieldError("bean.vehicle_type","Vehicle Type is required.");
					found = true;
				}
			}
			/* 'Vehicle Type' Field validation Ends */
			
			/* 'ID Proof' Field validation Starts */
			if (bean.getId_proof()== null || bean.getId_proof().length() <= 0) {
				addFieldError("bean.id_proof","ID Proof is required.");
				found = true;
			}
			/* 'ID Proof' Field validation Ends */
			
			/* 'ID Proof Type' Field validation Starts */
			if (bean.getId_proof_type()== null || bean.getId_proof_type().length() <= 0) {
				addFieldError("bean.id_proof_type","ID Proof Type is required.");
				found = true;
			}
			/* 'ID Proof Type' Field validation Ends */
			
			/* 'Organization Name' Field validation Starts */
			if (bean.getOrganization_name()== null || bean.getOrganization_name().length() <= 0) {
				addFieldError("bean.organization_name","Organization Name is required.");
				found = true;
			}
			/* 'Organization Name' Field validation Ends */
			
			/* 'Permit Area' Field validation Starts */
			if (bean.getPermit_area_id()== null || bean.getPermit_area_id().length() <= 0) {
				addFieldError("bean.permit_area_id","Permit Area is required.");
				found = true;
			}
			/* 'Permit Area' Field validation Ends */
			
			/* 'Visit Of Purpose' Field validation Starts */
			if (bean.getVisit_purpose()== null || bean.getVisit_purpose().length() <= 0) {
				addFieldError("bean.visit_purpose","Visit Of Purpose is required.");
				found = true;
			}
			/* 'Visit Of Purpose' Field validation Ends */
			
			/* 'Valid From' Field validation Starts */
			if (bean.getValid_from_s() == null || bean.getValid_from_s().length() <= 0) {
				addFieldError("bean.valid_from_s","Valid From is required.");
				found = true;
			}
			/* 'Valid From' Field validation Ends */
			
			/* 'Valid Till' Field validation Starts */
			if (bean.getValid_till_s() == null || bean.getValid_till_s().length() <= 0) {
				addFieldError("bean.valid_till_s","Valid Till is required.");
				found = true;
			}
			/* 'Valid Till' Field validation Ends */
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		/* 'Concession Percent' Field validation Starts */
		if( bean.getConcession_pct().isEmpty() == false || bean.getConcession_pct().length() > 0)
		{
			/* Iff 'Concession Percent' is not an empty Field... */
			try
			{					
				BigDecimal av1 = new BigDecimal(bean.getConcession_pct());
				BigDecimal av2 = new BigDecimal("100");
			
				if (av1.doubleValue() <= 0
						|| av1.doubleValue() >= av2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = bean.getConcession_pct().length();
			    int indexOfDecimalPt = bean.getConcession_pct().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getConcession_pct().startsWith("0"))
			    {
				    wrongFormat = true;
			    }
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan || notInRange || wrongFormat)
			{
				ControllerUtil.setActiveTag(request, "0");
				addFieldError("bean.concession_pct","Concession Percent should be numeric and must be between 1 to 99.99");
				found = true;
			}
		}// End Of If Block.
		/* 'Concession Percent' Field validation Ends */
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		//==============================================
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Application Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getApplication_date_s().isEmpty() == false || bean.getApplication_date_s().length() > 0)
		{
			if(bean.getApplication_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Application Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.application_date_s","Application Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Application Date Validation Ends*/
		
		/* Validation Logic:: 
		 * Valid From <= Application Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if((bean.getApplication_date_s().isEmpty() == false || bean.getApplication_date_s().length() > 0) && 
				(bean.getValid_from_s().isEmpty() == false || bean.getValid_from_s().length() > 0))
		{
			if(bean.getValid_from().compareTo(bean.getApplication_date()) < 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Valid From' is Greater than or equal to Application Date*/
		if(inValidDate)
		{
			addFieldError("bean.valid_from_s","Valid From should be Greater than or equal to Application Date.");
			found = true;
		}
		/* Valid From Validation Ends*/
		
		/* Validation Logic:: 
		 * Valid Till <= Valid From */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if((bean.getApplication_date_s().isEmpty() == false || bean.getApplication_date_s().length() > 0) && 
				(bean.getValid_till_s().isEmpty() == false || bean.getValid_till_s().length() > 0))
		{
			if(bean.getValid_till().compareTo(bean.getValid_from()) <= 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Valid Till' is Greater than or equal to Valid From*/
		if(inValidDate)
		{
			addFieldError("bean.valid_till_s","Valid Till should be Greater than Valid From.");
			found = true;
		}
		/* Valid Till Validation Ends*/
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		if (found)
		{
			ControllerUtil.setPageName(request,ADD_PAGE_NAME);
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		02-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange , nan, wrongFormat;
		
		if (actn != null)
		{
			bean = ((PermitIssueAction) actn).getBean();
		}

		if (bean != null) 
		{
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
		/* 'Permit Category' Field validation Starts */
		if (bean.getPermit_category()== null || bean.getPermit_category().length() <= 0) {
			addFieldError("bean.permit_category","Permit Category is required.");
			found = true;
		}
		/* 'Permit Category' Field validation Ends */
		
		/* 'Permit Type ID' Field validation Starts */
		if (bean.getPermit_type_id()== null || bean.getPermit_type_id().length() <= 0) {
			addFieldError("bean.permit_type_id","Permit Type ID is required.");
			found = true;
		}
		/* 'Permit Type ID' Field validation Ends */
		
		/* 'Operation Code' Field validation Starts */
		if (bean.getOperation_code()== null || bean.getOperation_code().length() <= 0) {
			addFieldError("bean.operation_code","Operation Code is required.");
			found = true;
		}
		/* 'Operation Code' Field validation Ends */
		
		/* 'Vehicle Type' Field validation Starts */
		if(bean.getVehicle_no().isEmpty() == false || bean.getVehicle_no().length()>0)
		{
			if (bean.getVehicle_type()== null || bean.getVehicle_type().length() <= 0) {
				addFieldError("bean.vehicle_type","Vehicle Type is required.");
				found = true;
			}
		}
		/* 'Vehicle Type' Field validation Ends */
		
		/* 'ID Proof' Field validation Starts */
		if (bean.getId_proof()== null || bean.getId_proof().length() <= 0) {
			addFieldError("bean.id_proof","ID Proof is required.");
			found = true;
		}
		/* 'ID Proof' Field validation Ends */
		
		/* 'ID Proof Type' Field validation Starts */
		if (bean.getId_proof_type()== null || bean.getId_proof_type().length() <= 0) {
			addFieldError("bean.id_proof_type","ID Proof Type is required.");
			found = true;
		}
		/* 'ID Proof Type' Field validation Ends */
		
		/* 'Organization Name' Field validation Starts */
		if (bean.getOrganization_name()== null || bean.getOrganization_name().length() <= 0) {
			addFieldError("bean.organization_name","Organization Name is required.");
			found = true;
		}
		/* 'Organization Name' Field validation Ends */
		
		/* 'Permit Area' Field validation Starts */
		if (bean.getPermit_area_id()== null || bean.getPermit_area_id().length() <= 0) {
			addFieldError("bean.permit_area_id","Permit Area is required.");
			found = true;
		}
		/* 'Permit Area' Field validation Ends */
		
		/* 'Visit Of Purpose' Field validation Starts */
		if (bean.getVisit_purpose()== null || bean.getVisit_purpose().length() <= 0) {
			addFieldError("bean.visit_purpose","Visit Of Purpose is required.");
			found = true;
		}
		/* 'Visit Of Purpose' Field validation Ends */
		
		/* 'Valid From' Field validation Starts */
		if (bean.getValid_from_s() == null || bean.getValid_from_s().length() <= 0) {
			addFieldError("bean.valid_from_s","Valid From is required.");
			found = true;
		}
		/* 'Valid From' Field validation Ends */
		
		/* 'Valid Till' Field validation Starts */
		if (bean.getValid_till_s() == null || bean.getValid_till_s().length() <= 0) {
			addFieldError("bean.valid_till_s","Valid Till is required.");
			found = true;
		}
		/* 'Valid Till' Field validation Ends */
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		
		nan = false;
		notInRange = false; 
		wrongFormat = false;// Re-initialized flag variables to false.
		/* 'Concession Percent' Field validation Starts */
		if( bean.getConcession_pct().isEmpty() == false || bean.getConcession_pct().length() > 0)
		{
			/* Iff 'Concession Percent' is not an empty Field... */
			try
			{					
				BigDecimal av1 = new BigDecimal(bean.getConcession_pct());
				BigDecimal av2 = new BigDecimal("100");
			
				if (av1.doubleValue() <= 0
						|| av1.doubleValue() >= av2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = bean.getConcession_pct().length();
			    int indexOfDecimalPt = bean.getConcession_pct().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getConcession_pct().startsWith("0"))
			    {
				    wrongFormat = true;
			    }
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan || notInRange || wrongFormat)
			{
				ControllerUtil.setActiveTag(request, "0");
				addFieldError("bean.concession_pct","Concession Percent should be numeric and must be between 1 to 99.99");
				found = true;
			}
		}// End Of If Block.
		/* 'Concession Percent' Field validation Ends */
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		//==============================================
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		/* Validation Logic:: 
		 * Valid From <= Application Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if((bean.getApplication_date_s().isEmpty() == false || bean.getApplication_date_s().length() > 0) && 
				(bean.getValid_from_s().isEmpty() == false || bean.getValid_from_s().length() > 0))
		{
			if(bean.getValid_from().compareTo(bean.getApplication_date()) < 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Valid From' is Greater than or equal to Application Date*/
		if(inValidDate)
		{
			addFieldError("bean.valid_from_s","Valid From should be Greater than or equal to Application Date.");
			found = true;
		}
		/* Valid From Validation Ends*/
		
		/* Validation Logic:: 
		 * Valid Till <= Valid From */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if((bean.getApplication_date_s().isEmpty() == false || bean.getApplication_date_s().length() > 0) && 
				(bean.getValid_till_s().isEmpty() == false || bean.getValid_till_s().length() > 0))
		{
			if(bean.getValid_till().compareTo(bean.getValid_from()) <= 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Valid Till' is Greater than or equal to Valid From*/
		if(inValidDate)
		{
			addFieldError("bean.valid_till_s","Valid Till should be Greater than Valid From.");
			found = true;
		}
		/* Valid Till Validation Ends*/
		/* ***********************************
		 * Date Field Validation Ends 
		 * *********************************** */
		if (found)
		{
			ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPermitCategory
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPermitCategory(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePermitCategoryLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PermitCategory1ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPermitTypeID
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPermitTypeID(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePermitTypeIDLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PermitType1VWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupOperationCode
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupOperationCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateOperationCodeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ModeOfOperation1VWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVehicleType
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVehicleType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateVehicleTypeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VehicleType1EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupIDProofType
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupIDProofType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateIDProofTypeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, IDProof1VWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPartyCode
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPartyCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePartyCodeLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PartyCode1ViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPermitArea
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPermitArea(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePermitAreaLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PermitArea1VWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To upload a file in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String uploader(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Permit Issue.Upload");
		return ControllerUtil.multiEntrySetForward(request, "detail"); // M.E. ************************
	}	

	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploaderSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			photoBean = ((PermitIssueAction) actn).getPhotoBean();
		}
		ControllerUtil.setAuditInfo(request, photoBean);
		Object ret = objLocalRemote.upload(photoBean,viewBean);
		
		if (((String[])ret)[0].equals("success")) {

			//Procedure Call
		/*	Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
		*/
			//Procedure Call
			ControllerUtil.setPageSuccessMessage(request,"Updloaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "detail";
		}
		
		((PermitIssueAction) actn).setBean(null);
		return detail(request,response,actn);
	}
	
}
