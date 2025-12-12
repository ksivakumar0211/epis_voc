package controller.portOperation.application.transshipmentPermitApplication;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.transshipmentPermitApplication.ITransshipmentPermitApplicationSBeanGeneric;
import model.portOperation.application.transshipmentPermitApplication.TransshipmentPermitApplicationEBean;
import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class TransshipmentPermitApplicationAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME="Port Operation.Application.Transshipment Permit Approval Application.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Application.Transshipment Permit Approval Application.Edit";		
	private static final String SHOW_PAGE_NAME="Port Operation.Application.Transshipment Permit Approval Application.Show";
	private static final String VIEW_PAGE_NAME="Port Operation.Application.Transshipment Permit Approval Application.View";	
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Transshipment Permit Approval Application.Upload";
	
	ITransshipmentPermitApplicationSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	private TransshipmentPermitApplicationEBean bean;

	public TransshipmentPermitApplicationEBean getBean() {
		return bean;
	}

	public void setBean(TransshipmentPermitApplicationEBean bean) {
		this.bean = bean;
	}

	public TransshipmentPermitApplicationAction() // No Argument Constructor of
													// The Class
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
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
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
			bean = ((TransshipmentPermitApplicationAction) actn).getBean();
		}
		//Added new for Created_by, Created_on & Zone_id _prosenjit
		ControllerUtil.setAuditInfo(request, bean);
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);		 
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();	
		bean.setZone_id(zoneID);
		//Added new for Created_by, Created_on & Zone_id _prosenjit
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
				ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully ");
			}else {
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret1)[1]);
				return "upload";
			}
			//Procedure Call
			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((TransshipmentPermitApplicationAction) actn).setBean(null);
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
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHPOI13')}");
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
	* Date of Creation:		12-MAY-2012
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
	 * Method Name: getSBean Date of Creation: 12-MAY-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params: N/A Outputs:
	 * model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	 * Purpose: To get the instance of the session bean
	 * 
	 ********************************************************************/

	private ITransshipmentPermitApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("TransshipmentPermitApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ITransshipmentPermitApplicationSBeanGeneric) obj;

	}

	/*********************************************************************
	 * 
	 * Method Name: add Date of Creation: 12-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To display the add page.
	 * 
	 ********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.multiEntryClean(request);		// M.E. 
		ControllerUtil.setPageName(request,ADD_PAGE_NAME);	
		//ControllerUtil.setPageName(request,"Port Operation.Application.TransshipmentPermitApplication.Add");
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E.
																	
	}
	
	
	/*********************************************************************
	 * 
	 * Method Name: addSave Date of Creation: 12-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: Object Purpose: To add
	 * a record in DataBase.
	 * 
	 ********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((TransshipmentPermitApplicationAction) actn).getBean();
						
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		//bean.setCreated_by("A0001");
		//bean.setCreated_on(new Date());
		
		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();		
		 bean.setZone_id(zoneID);
	    /* Set the Selected Zone ID - End */

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Transshipment Permit Application Added Successfully "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((TransshipmentPermitApplicationAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request,ADD_PAGE_NAME);
		
		
		//showForAdd(request, response);
		return show(request,response,actn);
				
	}

	/*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 12-MAY-2012 Author Name: Data Core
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
		ControllerUtil.multiEntryClean(request);	// M.E. 

		TransshipmentPermitApplicationEBean ret = (TransshipmentPermitApplicationEBean) objLocalRemote
				.getByPK(new String[] { pkValArry[0], pkValArry[1] });
		
		if (actn != null)
		{
			((TransshipmentPermitApplicationAction) actn).setBean(ret);			
		}

		ControllerUtil.setPageName(request,EDIT_PAGE_NAME);

		if (ret.getStatus_flag().equals("S")) {
			//ret.setStatus_flag("S");
			//ret.getStatusFlagDesc();
			ControllerUtil.setPageName(request,VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}

	/*********************************************************************
	 * 
	 * Method Name: editSave Date of Creation: 07-MAY-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose: To
	 * edit a record in DataBase.
	 * 
	 ********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
				
		if (actn != null) {
			bean = ((TransshipmentPermitApplicationAction) actn).getBean();
		}

		TransshipmentPermitApplicationEBean oldBean = (TransshipmentPermitApplicationEBean) objLocalRemote
				.getByPK(new String[] { bean.getChpoi13_document_number(),bean.getChpoi13_amendment_number() });
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		///Added for ZONE-Id
		ControllerUtil.setAuditInfo(request, bean);
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		///End	
				 
		Object ret = objLocalRemote.edit(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Transshipment Permit Application Modified Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}

		return show(request, response, actn);
		
		
	}

	/*********************************************************************
	 * 
	 * Method Name: delete Date of Creation: 12-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To delete data from database.
	 * 
	 ********************************************************************/
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		/*String strPK = (String) request.getParameter("pk");
		Object ob = (Object) strPK;
		Object ret = objLocalRemote.delete(ob);       //TransshipmentPermitApplicationSBean delete() is invoked
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Transshipment Permit Application Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request,response,actn);*/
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
				al.add("Transshipment Permit Application Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Transshipment Permit Application");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can't Delete Transshipment Permit Application...");
			al.add("Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);

	}

	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 12-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Show records in show page
	 * 
	 ********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//
//		String[] obArry = { sesInfo.getUserInfo().getUser_id() };
//
//		@SuppressWarnings("rawtypes")
//		//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//		/*if (actn != null) {
//			bean = ((TransshipmentPermitApplicationAction) actn).getBean();
//		}
//
//		TransshipmentPermitApplicationEBean Bean_status = (TransshipmentPermitApplicationEBean) objLocalRemote
//		.getByPK(new String[] { bean.getChpoi13_document_number(),bean.getChpoi13_amendment_number() });
//		
//		//TransshipmentPermitApplicationEBean t=new TransshipmentPermitApplicationEBean();
//		if(Bean_status.getChpoi13_activity().equalsIgnoreCase("Y"))
//		{
//			Bean_status.setStatus_flag("S");
//			Bean_status.setStatusFlagDesc("S");
//		}
//		*/
//		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};	
//		
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//   
//		
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request, null, ret,TransshipmentPermitApplicationEBean.class.getName());
//		   
//		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
		

	}

	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		12-MAY-2012
	* Author Name:			Sunando Chakraborty
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
//	private String showForAdd(HttpServletRequest request,HttpServletResponse response) throws Exception {
//
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		Object[] user = { //sesInfo.getUserInfo().getUser_id(),
//				/* Hard Code Start */
//				"A0001",
//				/* Hard Code Start */
//				
//				sesInfo.getUserInfo().getLastLoginDate() };
//		
//
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
//		
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,TransshipmentPermitApplicationEBean.class.getName());
//		
//		return "add"; // Forward name
//	}
	
	

	/*********************************************************************
	 * 
	 * Method Name: execute 
	 * Date of Creation: 12-MAY-2012 
	 * Author Name: Data Core India Pvt. Ltd. 
	 * Inputs Params: javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse 
	 * Outputs: java.lang.String 
	 * Purpose: executes when no task is specified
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
	 * Method Name: lookupDestinationPort 
	 * Date of Creation: 08-Jun-2012 
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object
	 *  Purpose: To open lookup window
	 * 
	 ********************************************************************/

	public String lookupDestinationCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		//String params = request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupDestinationCode(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpContainerType
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpContainerType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpContainerType(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerISOCodeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	

	/*********************************************************************
	*
	* Method Name:			lookUpUnitOfPackage
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUnitOfPackage(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUnitOfPackage(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUnitOfQty
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUnitOfQty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUnitOfQty(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookUpUnitOfQty
	* Date of Creation:		01-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpTerminalOperatorCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpTerminalOperatorCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	

	/*********************************************************************
	 * 
	 * Method Name: formValidate 
	 * Date of Creation: 24-JUL-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse,Object Outputs: Object 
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
	* Method Name:			validateEdit
	* Date of Creation:		24-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	private Object validateEdit(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) 
	{
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Port Operation.Application.Transshipment Permit Application.add");
		else
			ControllerUtil.setPageName(request, "Port Operation.Application.Transshipment Permit Application.edit");

		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange=false , nan;
		
		if (actn != null)
		{
			bean = ((TransshipmentPermitApplicationAction) actn).getBean();
		}

		if (bean != null) 
		{
		/* ***************************************
		 * Mandatory & Duplicate Field Validation Starts 
		 * *************************************** */
			
			if (bean.getCustom_house_code() == null || bean.getCustom_house_code().length() <= 0) {
				addFieldError("bean.custom_house_code","Custom House Code is required.");
				found = true;
			}
			if (bean.getSmtp_no() == null || bean.getSmtp_no().length() <= 0) {
				addFieldError("bean.smtp_no","SMTP No is required.");
				found = true;
			}
			if (bean.getSmtp_date_s() == null || bean.getSmtp_date_s().length() <= 0) {
				addFieldError("bean.smtp_date_s","SMTP Date is required.");
				found = true;
			}
			if (bean.getIgm_no() == null || bean.getIgm_no().length() <= 0) {
				addFieldError("bean.igm_no","IGM No is required.");
				found = true;
			}
			if (bean.getIgm_date_s() == null || bean.getIgm_date_s().length() <= 0) {
				addFieldError("bean.igm_date_s","IGM Date is required.");
				found = true;
			}
			if (bean.getDestination_code() == null || bean.getDestination_code().length() <= 0) {
				addFieldError("bean.destination_code","Destination Code is required.");
				found = true;
			}
			if (bean.getBond_no() == null || bean.getBond_no().length() <= 0) {
				addFieldError("bean.bond_no","Bond No is required.");
				found = true;
			}
			if (bean.getLine_no() == null || bean.getLine_no().length() <= 0) {
				addFieldError("bean.line_no","Line No is required.");
				found = true;
			}
			if (bean.getConsignee_name() == null || bean.getConsignee_name().length() <= 0) {
				addFieldError("bean.consignee_name","Consignee Name is required.");
				found = true;
			}
			if (bean.getCargo_description() == null || bean.getCargo_description().length() <= 0) {
				addFieldError("bean.cargo_description","Cargo Description is required.");
				found = true;
			}
			if (bean.getUnit_of_packages() == null || bean.getUnit_of_packages().length() <= 0) {
				addFieldError("bean.unit_of_packages","Unit Of packages is required.");
				found = true;
			}
			if (bean.getUnit_of_qty() == null || bean.getUnit_of_qty().length() <= 0) {
				addFieldError("bean.unit_of_qty","Unit Of Quantity is required.");
				found = true;
			}
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		//================================================================
		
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
		
		
		
		
		//================================================================
		//================================================================
		
				/* SMTP Date <= Current Date */
				emptyDateField = inValidDate = false;// Initialized flag variables to false.
				
				if(bean.getSmtp_date_s().isEmpty())
				{
					emptyDateField = true;
				}
				else
				{				
					if(bean.getSmtp_date().compareTo(new Date()) > 0)
					{
						inValidDate = true;
					}
				}
				/* If 'SMTP Date' is less than or equal to Current Date*/
				if(inValidDate)
				{
					addFieldError("bean.smtp_date_s","IGM Date should be less than or equal to Current Date.");
					found = true;
				}
				/* SMTP Date Validation Ends*/
				
				
				
				
				//================================================================
		/*Container No starts*/
//		if(bean.getContainer_no().length() != 11 && bean.getContainer_no().length() != 0)
//		{
//			addFieldError("bean.container_no","Container Number should have 11 characters.");
//			found = true;			
//		}
		
		/*Container No End*/
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		nan = false;// Re-initialized flag variables to false.
		
		/* 'IGM Number' Field validation Starts */
		if( bean.getIgm_no().isEmpty() == false || bean.getIgm_no().length() > 0 )
		{
			/* Iff 'Amount To Be Credited' is not an empty Field... */
			try
			{					
				
				if(Integer.parseInt(bean.getIgm_no()) > 9999999 || Integer.parseInt(bean.getIgm_no()) < 0)
				{
					notInRange = true;
				}
				
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				nan=false;
				addFieldError("bean.igm_no","IGM Number should be between 0 to 9999999");
				found = true;
				
			}
		}
		nan=false;
		notInRange=false;
			
			/* 'IGM Number' Field validation End */	
			/* 'SMTP Number' Field validation Starts */
			if( bean.getSmtp_no().isEmpty() == false || bean.getSmtp_no().length() > 0 )
			{
				/* Iff 'Amount To Be Credited' is not an empty Field... */
				try
				{					
					
					if(Integer.parseInt(bean.getSmtp_no()) > 9999999 || Integer.parseInt(bean.getSmtp_no()) < 0)
					{
						notInRange = true;
					}
					
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if (nan || notInRange) {
					
					addFieldError("bean.smtp_no","SMTP Number should be between 0 to 9999999");
					found = true;
					
					
				}
			}
			nan=false;
			notInRange=false;
				
				/* 'SMTP Number' Field validation End */	
				/* 'LINE Number' Field validation Starts */
				if( bean.getLine_no().isEmpty() == false || bean.getLine_no().length() > 0 )
				{
					/* Iff 'Amount To Be Credited' is not an empty Field... */
					try
					{					
						
						if(Integer.parseInt(bean.getLine_no()) > 9999 || Integer.parseInt(bean.getLine_no()) < 0)
						{
							notInRange = true;
						}
						
					}
					catch(Exception ne)
					{
						nan = true;
					}
					if (nan || notInRange) {
						
						addFieldError("bean.line_no","Line Number should be between 0 to 9999");
						found = true;
						nan=false;
						
					}
				}
				nan=false;
				notInRange=false;
					
					/* 'LINE Number' Field validation End */	
					/* 'SUBLINE Number' Field validation Starts */
					if( bean.getSub_line_no().isEmpty() == false || bean.getSub_line_no().length() > 0 )
					{
						/* Iff 'Amount To Be Credited' is not an empty Field... */
						try
						{					
							
							if(Integer.parseInt(bean.getSub_line_no()) > 9999 || Integer.parseInt(bean.getSub_line_no()) < 0)
							{
								notInRange = true;
							}
							
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if (nan || notInRange) {
							
							addFieldError("bean.sub_line_no","SubLine Number should be between 0 to 9999");
							found = true;
							nan=false;
							
						}
						
					}
					nan=false;
					notInRange=false;
						/* 'SUBLINE Number' Field validation End */	
						/* 'No. Of Packages' Field validation Starts */
						if( bean.getNo_of_packages().isEmpty() == false || bean.getNo_of_packages().length() > 0 )
						{
							/* Iff 'Amount To Be Credited' is not an empty Field... */
							try
							{					
								
								if(Integer.parseInt(bean.getNo_of_packages()) > 99999999 || Integer.parseInt(bean.getNo_of_packages()) < 0)
								{
									notInRange = true;
								}
								
							}
							catch(Exception ne)
							{
								nan = true;
							}
							if (nan || notInRange) {
								
								addFieldError("bean.no_of_packages","No. Of Packages should be between 0 to 99999999");
								found = true;
								nan=false;
								
							}
						}
						nan=false;
						notInRange=false;
							
							/* 'No Of Packages' Field validation End */	
							/* 'Gross Qty or Volume' Field validation Starts */
							if( bean.getGross_qty_vol().isEmpty() == false || bean.getGross_qty_vol().length() > 0 )
							{
								/* Iff 'Amount To Be Credited' is not an empty Field... */
								try
								{					
									
									if(Double.parseDouble(bean.getGross_qty_vol()) > 999999999999.999 || Double.parseDouble(bean.getGross_qty_vol()) < 0)
									{
										notInRange = true;
									}
									
								}
								catch(Exception ne)
								{
									nan = true;
								}
								if (nan || notInRange) {
									
									addFieldError("bean.gross_qty_vol","Gross Quantity Volume should be between 0 to 999999999999.999");
									found = true;
									nan=false;
									
								}
							}
							nan=false;
							notInRange=false;
								
								/* 'Gross Qty or Volume' Field validation End */
							
		
		/* ***********************************
		 * Numeric Field Validation Ends 
		 * *********************************** */
		if (found)
		{		
						
			try {
				//showForAdd(request,response);
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
				}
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
	* Method Name:			validateAdd
	* Date of Creation:		24-JUL-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
	private Object validateAdd(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) 
	{
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Port Operation.Application.Transshipment Permit Application.add");
		else
			ControllerUtil.setPageName(request, "Port Operation.Application.Transshipment Permit Application.edit");
	
		// TODO Auto-generated method stub
		boolean found = false, emptyDateField, inValidDate, notInRange=false , nan;
		if (actn != null)
		{
			bean = ((TransshipmentPermitApplicationAction) actn).getBean();
		}
		/* ***************************************
		 * Mandatory Field Validation Starts 
		 * *************************************** */

		if (bean != null) {
			if (bean.getCustom_house_code() == null || bean.getCustom_house_code().length() <= 0) {
				addFieldError("bean.custom_house_code","Custom House Code is required.");
				found = true;
			}
			if (bean.getSmtp_no() == null || bean.getSmtp_no().length() <= 0) {
				addFieldError("bean.smtp_no","SMTP No is required.");
				found = true;
			}
			if (bean.getSmtp_date() == null) {
				addFieldError("bean.smtp_date_s","SMTP Date is required.");
				found = true;
			}
			if (bean.getIgm_no() == null || bean.getIgm_no().length() <= 0) {
				addFieldError("bean.igm_no","IGM No is required.");
				found = true;
			}
			if (bean.getIgm_date() == null) {
				addFieldError("bean.igm_date_s","IGM Date is required.");
				found = true;
			}
			if (bean.getDestination_code() == null || bean.getDestination_code().length() <= 0) {
				addFieldError("bean.destination_code","Destination Code is required.");
				found = true;
			}
			if (bean.getBond_no() == null || bean.getBond_no().length() <= 0) {
				addFieldError("bean.bond_no","Bond No is required.");
				found = true;
			}
			if (bean.getLine_no() == null || bean.getLine_no().length() <= 0) {
				addFieldError("bean.line_no","Line No is required.");
				found = true;
			}
			if (bean.getConsignee_name() == null || bean.getConsignee_name().length() <= 0) {
				addFieldError("bean.consignee_name","Consignee Name is required.");
				found = true;
			}
			if (bean.getCargo_description() == null || bean.getCargo_description().length() <= 0) {
				addFieldError("bean.cargo_description","Cargo Description is required.");
				found = true;
			}
			if (bean.getUnit_of_packages() == null || bean.getUnit_of_packages().length() <= 0) {
				addFieldError("bean.unit_of_packages","Unit Of packages is required.");
				found = true;
			}
			if (bean.getUnit_of_qty() == null || bean.getUnit_of_qty().length() <= 0) {
				addFieldError("bean.unit_of_qty","Unit Of Quantity is required.");
				found = true;
			}
			
		}
		/* ***************************************
		 * Mandatory Field Validation Ends 
		 * *************************************** */
		
		//================================================================
		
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
				
				
				
				
				//================================================================
				//================================================================
				
						/* SMTP Date <= Current Date */
						emptyDateField = inValidDate = false;// Initialized flag variables to false.
						
						if(bean.getSmtp_date_s().isEmpty())
						{
							emptyDateField = true;
						}
						else
						{				
							if(bean.getSmtp_date().compareTo(new Date()) > 0)
							{
								inValidDate = true;
							}
						}
						/* If 'SMTP Date' is less than or equal to Current Date*/
						if(inValidDate)
						{
							addFieldError("bean.smtp_date_s","SMTP Date should be less than or equal to Current Date.");
							found = true;
						}
						/* SMTP Date Validation Ends*/
						
						
						
						
						//================================================================
		
		
		/*Container No starts*/
//		if(bean.getContainer_no().length() != 11 && bean.getContainer_no().length() != 0)
//		{
//			addFieldError("bean.container_no","Container Number should have 11 characters.");
//			found = true;			
//		}
		
		/*Container No End*/
		
		
		/* ***********************************
		 * Numeric Field Validation Starts 
		 * *********************************** */
		nan = false;// Re-initialized flag variables to false.
		///////////////////////////////////////////////////////////////////////////
		/* 'IGM Number' Field validation Starts */
		if( bean.getIgm_no().isEmpty() == false || bean.getIgm_no().length() > 0 )
		{
			/* Iff 'Amount To Be Credited' is not an empty Field... */
			try
			{					
				
				if(Integer.parseInt(bean.getIgm_no()) > 9999999 || Integer.parseInt(bean.getIgm_no()) < 0)
				{
					notInRange = true;
				}
				
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if (nan || notInRange) {
				addFieldError("bean.igm_no","IGM Number should be between 0 to 9999999");
				found = true;
			}
		}
		nan=false;
		notInRange=false;
			
			/* 'IGM Number' Field validation End */	
			/* 'SMTP Number' Field validation Starts */
			if( bean.getSmtp_no().isEmpty() == false || bean.getSmtp_no().length() > 0 )
			{
				/* Iff 'Amount To Be Credited' is not an empty Field... */
				try
				{					
					
					if(Integer.parseInt(bean.getSmtp_no()) > 9999999 || Integer.parseInt(bean.getSmtp_no()) < 0)
					{
						notInRange = true;
					}
					
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if (nan || notInRange) {
					addFieldError("bean.smtp_no","SMTP Number should be between 0 to 9999999");
					found = true;
				}
			}
			nan=false;
			notInRange=false;
				
				/* 'SMTP Number' Field validation End */	
				/* 'LINE Number' Field validation Starts */
				if( bean.getLine_no().isEmpty() == false || bean.getLine_no().length() > 0 )
				{
					/* Iff 'Amount To Be Credited' is not an empty Field... */
					try
					{					
						
						if(Integer.parseInt(bean.getLine_no()) > 9999 || Integer.parseInt(bean.getLine_no()) < 0)
						{
							notInRange = true;
						}
						
					}
					catch(Exception ne)
					{
						nan = true;
					}
					if (nan || notInRange) {
						addFieldError("bean.line_no","Line Number should be between 0 to 9999");
						found = true;
					}
				}
				nan=false;
				notInRange=false;
					
					/* 'LINE Number' Field validation End */	
					/* 'SUBLINE Number' Field validation Starts */
					if( bean.getSub_line_no().isEmpty() == false || bean.getSub_line_no().length() > 0 )
					{
						/* Iff 'Amount To Be Credited' is not an empty Field... */
						try
						{					
							
							if(Integer.parseInt(bean.getSub_line_no()) > 9999 || Integer.parseInt(bean.getSub_line_no()) < 0)
							{
								notInRange = true;
							}
							
						}
						catch(Exception ne)
						{
							nan = true;
						}
						if (nan || notInRange) {
							addFieldError("bean.sub_line_no","SubLine Number should be between 0 to 9999");
							found = true;
						}
						
					}
					nan=false;
					notInRange=false;
						/* 'SUBLINE Number' Field validation End */	
						/* 'No. Of Packages' Field validation Starts */
						if( bean.getNo_of_packages().isEmpty() == false || bean.getNo_of_packages().length() > 0 )
						{
							/* Iff 'Amount To Be Credited' is not an empty Field... */
							try
							{					
								
								if(Integer.parseInt(bean.getNo_of_packages()) > 99999999 || Integer.parseInt(bean.getNo_of_packages()) < 0)
								{
									notInRange = true;
								}
								
							}
							catch(Exception ne)
							{
								nan = true;
							}
							if (nan || notInRange) {
								addFieldError("bean.no_of_packages","No. Of Packages should be between 0 to 99999999");
								found = true;
							}
						}
						nan=false;
						notInRange=false;
							
							/* 'No Of Packages' Field validation End */	
							/* 'Gross Qty or Volume' Field validation Starts */
							if( bean.getGross_qty_vol().isEmpty() == false || bean.getGross_qty_vol().length() > 0 )
							{
								/* Iff 'Amount To Be Credited' is not an empty Field... */
								try
								{					
									
									if(Double.parseDouble(bean.getGross_qty_vol()) > 999999999999.999 || Double.parseDouble(bean.getGross_qty_vol()) < 0)
									{
										notInRange = true;
									}
									
								}
								catch(Exception ne)
								{
									nan = true;
								}
								if (nan || notInRange) {
									addFieldError("bean.gross_qty_vol","Gross Quantity Volume should be between 0 to 999999999999.999");
									found = true;
								}
							}
							nan=false;
							notInRange=false;
								
								/* 'Gross Qty or Volume' Field validation End */
			
							/* ***********************************
							 * Numeric Field Validation Ends 
							 * *********************************** */
		///////////////////////////////////////////////////////////////////////////
		
		
		if (found)
		{	
			try {
				//showForAdd(request, response);
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
				}
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
				}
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
	* Method Name:			filteredShow
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			
		String smtpNO =  ControllerUtil.getFieldValueFrmFilteredSearch("smtp_no",request);
		String smtpDate =  ControllerUtil.getFieldValueFrmFilteredSearch("smtp_date_s",request);
		String igmNO =  ControllerUtil.getFieldValueFrmFilteredSearch("igm_no",request);
		String igmDate =  ControllerUtil.getFieldValueFrmFilteredSearch("igm_date_s",request);
		String cargoDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_description",request);		
		String containerNO =  ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);		
		String statusFlag =  ControllerUtil.getFieldValueFrmFilteredSearch("statusFlagDesc",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				smtpNO,
				smtpDate,
				igmNO,
				igmDate,
				cargoDesc,
				containerNO,
				statusFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,TransshipmentPermitApplicationEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	
}
		
		
		
		
		
	
	

						
