package controller.portOperation.application.allotmentOfRotationNumber;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.allotmentOfRotationNumber.AllotmentOfRotationNumberEBean;
import model.portOperation.application.allotmentOfRotationNumber.IAllotmentOfRotationNumberSBeanGeneric;
import model.portOperation.application.dailyTransactionSummary.VesProCalINVEBean;

import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class AllotmentOfRotationNumberAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	private static final String EDIT_PAGE_NAME="Port Operation.Application.Allotment Of Rotation Number.Edit";	
	private static final String ADD_PAGE_NAME="Port Operation.Application.Allotment Of Rotation Number.Add";
	private static final String SHOW_PAGE_NAME="Port Operation.Application.Allotment Of Rotation Number.Show";
	private static final String VIEW_PAGE_NAME="Port Operation.Application.Allotment Of Rotation Number.View";
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Allotment Of Rotation Number.Upload";
	
	
	IAllotmentOfRotationNumberSBeanGeneric objLocalRemote = null;		
	private ArrayList<CntCombo> statusFlagDesc;
	private AllotmentOfRotationNumberEBean bean;
	
	
	public AllotmentOfRotationNumberEBean getBean() {
		return bean;
	}

	public void setBean(AllotmentOfRotationNumberEBean bean) {
		this.bean = bean;
	}

	public AllotmentOfRotationNumberAction() 		// No Argument Constructor of The Class													
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		04-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);	// M.E. 
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); 	// M.E. 
	}	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		06-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String lookUpImoCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{				
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpImoCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesProCalINVEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		04-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((AllotmentOfRotationNumberAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
			//Procedure Call
			ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((AllotmentOfRotationNumberAction) actn).setBean(null);
		return show(request,response,actn);
		//return ControllerUtil.multiEntrySetForward(request, "add");
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Procedure Call To Insert data from ST to LT table.
	*
	********************************************************************/
	
	public Object procCall() {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHSAE02')}");
				cs.execute();
				conn.close();
				
					
				return new String[] { "success",""};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}// End of Method.
	//XML Upload ends
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		statusFlagDesc = new ArrayList<CntCombo>();
		
		/*Status Flag Drop Down Starts Here*/
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		return null;
		
		/*Status Flag Drop Down End Here*/
	
	}
	
	
	/*********************************************************************
	 * 
	 * Method Name: getSBean Date of Creation: 21-MAY-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params: N/A Outputs:
	 * model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	 * Purpose: To get the instance of the session bean
	 * 
	 ********************************************************************/

	private IAllotmentOfRotationNumberSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AllotmentOfRotationNumberSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAllotmentOfRotationNumberSBeanGeneric) obj;

	}

	/*********************************************************************
	 * 
	 * Method Name: add Date of Creation: 21-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To display the add page.
	 * 
	 ********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryClean(request);	// M.E. 
		ControllerUtil.setPageName(request,ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request,"add"); 	// M.E.
																	
	}
	

	/*********************************************************************
	 * 
	 * Method Name: addSave Date of Creation: 21-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: Object Purpose: To add
	 * a record in DataBase.
	 * 
	 ********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((AllotmentOfRotationNumberAction) actn).getBean();
		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		/* Set the Selected Zone ID - End */
		
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Allotment Of Rotation Number Added Successfully "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "add";
		}
		((AllotmentOfRotationNumberAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		return show(request,response,actn);
		
		
	}

	/*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 21-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To display the edit page.
	 * 
	 ********************************************************************/
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);		// M.E. 

		AllotmentOfRotationNumberEBean ret = (AllotmentOfRotationNumberEBean) objLocalRemote
				.getByPK(new String[] { pkValArry[0], pkValArry[1] });
		
		if (actn != null)
		{
			((AllotmentOfRotationNumberAction) actn).setBean(ret);			
		}

		ControllerUtil.setPageName(request,EDIT_PAGE_NAME);

		if (ret.getStatus_flag().equals("S")) {
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	

	/*********************************************************************
	 * 
	 * Method Name: editSave Date of Creation: 21-MAY-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose: To
	 * edit a record in DataBase.
	 * 
	 ********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((AllotmentOfRotationNumberAction) actn).getBean();
		}
		
		AllotmentOfRotationNumberEBean oldBean = (AllotmentOfRotationNumberEBean) objLocalRemote
			.getByPK(new String[] { bean.getChsae02_document_number(),bean.getChsae02_amendment_number() });
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		Object ret = objLocalRemote.edit(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Allotment Of Rotation Number Modified Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}

		return show(request, response, actn);
		
		
	}

	/*********************************************************************
	 * 
	 * Method Name: delete Date of Creation: 21-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To delete data from database.
	 * 
	 ********************************************************************/

	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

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
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Allotment Of Rotation Number Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Allotment Of Rotation Number");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can't Delete Allotment Of Rotation Number...");
			al.add("Application Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}

	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 21-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Show records in show page
	 * 
	 ********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = { sesInfo.getUserInfo().getUser_id() };

		//@SuppressWarnings("rawtypes")
		//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
		
		
		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		
				
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,AllotmentOfRotationNumberEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";

	}
	
	/*******************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,
	* 						Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page 
	* 						Filtered Parameters.  
	*
	********************************************************************/
		
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*site_id,imo_code,vessel_code,voyage_no,igm_no,igm_date_s,shipping_line_cd,shipping_agent_code,rotation_no,rotation_dt_s,ammendment_status,statusFlagDesc*/
		
		String siteId= request.getParameter("site_id_rs");
		String imoCode= request.getParameter("imo_code_rs");
		String vesselCode= request.getParameter("vessel_code_rs");
		String voyageNo= request.getParameter("voyage_no_rs");
		String igmNo= request.getParameter("igm_no_rs");
		String igmDate= request.getParameter("igm_date_s_rs");
		String shippingLineCd= request.getParameter("shipping_line_cd_rs");
		String shippingAgentCode= request.getParameter("shipping_agent_code_rs");
		String rotationNo= request.getParameter("rotation_no_rs");
		String rotationDt= request.getParameter("rotation_dt_s_rs");
		String ammendmentStatus= request.getParameter("ammendment_status_rs");
		String statusFlag= request.getParameter("statusFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(siteId == null)
		{
			siteId = "";
		}
		if(imoCode == null)
		{
			imoCode = "";
		}
		
		if(vesselCode == null)
		{
			vesselCode = "";
		}
		
		if(voyageNo == null)
		{
			voyageNo = "";
		}
		
		if(igmNo == null)
		{
			igmNo = "";
		}
		
		if(igmDate == null)
		{
			igmDate = "";
		}
		if(shippingLineCd == null)
		{
			shippingLineCd = "";
		}
		if(shippingAgentCode == null)
		{
			shippingAgentCode = "";
		}
		if(rotationNo == null)
		{
			rotationNo = "";
		}
		if(rotationDt == null)
		{
			rotationDt = "";
		}
		if(ammendmentStatus == null) 
		{
			ammendmentStatus = "";
		}
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		
		String[] obArry = {
				siteId,
				imoCode,
				vesselCode,
				voyageNo,
				igmNo,
				igmDate,
				shippingLineCd,
				shippingAgentCode,
				rotationNo,
				rotationDt,
				ammendmentStatus,
				statusFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,AllotmentOfRotationNumberEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}

	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		21-MAY-2012
	* Author Name:			Sunando Chakraborty
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				//"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,AllotmentOfRotationNumberEBean.class.getName());
		
		return "add"; // Forward name
	}
	/*********************************************************************
	 * 
	 * Method Name: lookupShippingAgentCode Date of Creation: 08-Jun-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupShippingAgentCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		//String params = request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupShippingAgentCode(null);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	

	/*********************************************************************
	 * 
	 * Method Name: execute Date of Creation: 21-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse Outputs: java.lang.String Purpose:
	 * executes when no task is specified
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
	 * Method Name: formValidate 
	 * Date of Creation: 21-MAY-2012 
	 * Author Name: Data Core India Pvt. Ltd. 
	 * Inputs Params: javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: Object 
	 * Purpose: To validate the input forms
	 * 
	 ********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
			String vTask = (String) request.getParameter("task");
			
			/* ****************************
			 * ADD PAGE VALIDATION Starts *
			 * ****************************/

			if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
				return validateAdd(request, response, actn, "add");
			}
			if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
				return validateEdit(request, response, actn, "edit");
			}
			
			return null;
		}	
	
	/*********************************************************************
	 * 
	 * Method Name: validateEdit Date of Creation: 21-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse Outputs: java.lang.String Purpose:
	 * executes when no task is specified
	 * 
	 ********************************************************************/
	
	
	private Object validateEdit(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange=false , nan;
		
		if (actn != null)
		{
			bean = ((AllotmentOfRotationNumberAction) actn).getBean();
		}

		if (bean != null) 
		{
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
			
			if (bean.getSite_id() == null || bean.getSite_id().length() <= 0) {
				addFieldError("bean.site_id","Site Id is required.");
				found = true;
			}
					
			
			if (bean.getRotation_no() == null || bean.getRotation_no().length() <= 0) {
				addFieldError("bean.rotation_no","Rotation No is required.");
				found = true;
			}
			if (bean.getRotation_dt_s() == null || bean.getRotation_dt_s().length() <= 0) {
				addFieldError("bean.rotation_dt_s","Rotation Dt is required.");
				found = true;
			}
			
			
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		/* ***************************************
		 * Future Date Validation starts 
		 * *************************************** */
		/* IGM Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getIgm_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getIgm_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'IGM Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.igm_date_s","IGM Date should be less than or equal to Current Date.");
			found = true;
		}
		/* IGM Date Validation Ends*/
		/* Rotation Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getRotation_dt_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getRotation_dt().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'IGM Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.rotation_dt_s","Rotation Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Rotation Date Validation Ends*/
		
		/* ***************************************
		 * Future Date Validation Ends 
		 * *************************************** */
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		nan = false;// Re-initialized flag variables to false.
		
		/* 'IGM Number' Field validation Starts */
		if( bean.getIgm_no().isEmpty() == false || bean.getIgm_no().length() > 0)
		{
			
			try
			{					
				Integer.parseInt(bean.getIgm_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.igm_no","IGM Number should be numeric.");
				found = true;			
			}
		}// End Of If Block.
		/* 'IGM Number' Field validation Ends */
		
		/* 'Rotation Number' Field validation Starts */
		if( bean.getRotation_no().isEmpty() == false || bean.getRotation_no().length() > 0)
		{
			
			try
			{					
				Integer.parseInt(bean.getRotation_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.rotation_no","Rotation Number should be numeric.");
				found = true;			
			}
		}
		
		/* 'Rotation Number' Field validation Ends */		
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		if (found)
		{		
						
			try {
				showForAdd(request,response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	
	
	private Object validateAdd(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		boolean found = false, emptyDateField, inValidDate, notInRange=false , nan;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((AllotmentOfRotationNumberAction) actn).getBean();
		}
		if (bean != null) 
		{
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
			
			if (bean.getSite_id() == null || bean.getSite_id().length() <= 0) {
				addFieldError("bean.site_id","Site Id is required.");
				found = true;
			}
//			if (bean.getRotation_no() == null || bean.getRotation_no().length() <= 0) {
//				addFieldError("bean.rotation_no","Rotation No is required.");
//				found = true;
//			}
			if (bean.getRotation_dt_s() == null || bean.getRotation_dt_s().length() <= 0) {
				addFieldError("bean.rotation_dt_s","Rotation Dt is required.");
				found = true;
			}
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
		/* ***************************************
		 * Future Date Validation starts 
		 * *************************************** */
		/* IGM Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getIgm_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getIgm_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'IGM Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.igm_date_s","IGM Date should be less than or equal to Current Date.");
			found = true;
		}
		/* IGM Date Validation Ends*/
		/* Rotation Date <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(bean.getRotation_dt_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getRotation_dt().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'IGM Date' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.rotation_dt_s","Rotation Date should be less than or equal to Current Date.");
			found = true;
		}
		/* Rotation Date Validation Ends*/
		
		/* ***************************************
		 * Future Date Validation Ends 
		 * *************************************** */
		
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		nan = false;// Re-initialized flag variables to false.
		
		/* 'IGM Number' Field validation Starts */
//		if( bean.getIgm_no().isEmpty() == false || bean.getIgm_no().length() > 0)
//		{
//			
//			try
//			{					
//				Integer.parseInt(bean.getIgm_no());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("bean.igm_no","IGM Number should be numeric.");
//				found = true;			
//			}
//		}// End Of If Block.
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_no(),"IGM Number","PI#7");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.igm_no",chkFldErrMsg);
			found = true;
		}
		
		/* 'IGM Number' Field validation Ends */
		
		/* 'Rotation Number' Field validation Starts */
//		if( bean.getRotation_no().isEmpty() == false || bean.getRotation_no().length() > 0)
//		{
//			
//			try
//			{					
//				Integer.parseInt(bean.getRotation_no());
//			}
//			catch(Exception ne)
//			{
//				nan = true;
//			}
//			if(nan)
//			{
//				addFieldError("bean.rotation_no","Rotation Number should be numeric.");
//				found = true;			
//			}
//		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getRotation_no(),"Rotation Number","MPI#7");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.rotation_no",chkFldErrMsg);
			found = true;
		}
		
		/* 'Rotation Number' Field validation Ends */		
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */		
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
				
		
	}
	

	}
