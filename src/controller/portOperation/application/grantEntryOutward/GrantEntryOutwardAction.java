package controller.portOperation.application.grantEntryOutward;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.grantEntryOutward.GrantEntryOutwardEBean;
import model.portOperation.application.grantEntryOutward.IGrantEntryOutwardSBeanGeneric;
import model.portOperation.transaction.licenseApplication.OperationModeViewEBean61;

import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;


import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class GrantEntryOutwardAction extends CommonActionHandler{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IGrantEntryOutwardSBeanGeneric objLocalRemote = null;
	
	private GrantEntryOutwardEBean bean;
	private ArrayList<CntCombo> statusFlagDesc;
	

	



	public GrantEntryOutwardAction() {
		super();
		populateDropDown();
		objLocalRemote =  getSBean();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		statusFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		 
				
		return null;
	}

	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		14-MAY-2012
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
	* Method Name:			getSBean
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				controller.portOperation.application.grantEntryOutward
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private IGrantEntryOutwardSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GrantEntryOutwardSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGrantEntryOutwardSBeanGeneric) obj;
	}
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		05-JUN-2012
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
		ControllerUtil.setPageName(request, "Port Operation.Application.Grant Entry Of Outward.XML Upload");
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		05-JUN-2012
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
			bean = ((GrantEntryOutwardAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			
			//Procedure Call
			Object ret1 = procCall();
			if (((String[])ret1)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
			}
			//Procedure Call Complete
			
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((GrantEntryOutwardAction) actn).setBean(null);
		return show(request,response,actn);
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
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHPOE11')}");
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
	* Method Name:			add
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Port Operation.Application.Grant Entry Of Outward.Add");

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() };


		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);

		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,GrantEntryOutwardEBean.class.getName());

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((GrantEntryOutwardAction) actn).getBean();
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id()
				   };				

		ControllerUtil.setAuditInfo(request, bean);

		bean.setCreated_by(obArry[0]);
		bean.setCreated_on(new Date());

		
		Object ret = objLocalRemote.add(bean);

		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Grant Entry Outward Added Successfully "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((GrantEntryOutwardAction) actn).setBean(null);

		ControllerUtil.setPageName(request, "Port Operation.Application.Grant Entry Of Outward.Add");

		showForAdd(request, response);

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub

		String vTask = (String) request.getParameter("task");

		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave"))
		{
			return validateAddEdit(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, actn, "edit");
		}

		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Payment Status.
	*
	********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false;
		// Added by PROSENJIT on 22.08.2012
		String chkFldErrMsg = null;
		// End.
		
		if (actn != null)
		{
			bean = ((GrantEntryOutwardAction) actn).getBean();
		}

		if (bean != null) {

			// Validation added by PROSENJIT on 22.08.2012 , after discussion with Subhabrata da.
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRot_no(),"Rotation Number","MPI#7");
			if (chkFldErrMsg != null) {
				addFieldError("bean.rot_no",chkFldErrMsg);
				found = true;
			}
			// End of addition.
			
			
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

			String s= ModelUtil.dateYYYYToString(new Date());
			if (bean.getSite_id() == null || bean.getSite_id().length() <= 0) {
				addFieldError("bean.site_id","Site Id is required.");
				found = true;
			}
			// Commented out by PROSENJIT on 22.08.2012
			/*if (bean.getRot_no() == null || bean.getRot_no().length() <= 0) {
				addFieldError("bean.rot_no","Rotation No is required.");
				found = true;
			}*/
			// End.
			/*else{
				if(.isNaN(bean.getRot_no())){
					
				}
			}*/
			if (bean.getRot_date() == null ) {
				addFieldError("bean.rot_date_s","Rotation Date is required.");
				found = true;
			}else{
				if( bean.getRot_date_s().equals(s)){
					System.out.println(bean.getRot_date_s());
				}
				else if(bean.getRot_date().after(new Date())){
				addFieldError("bean.rot_date_s","Rotation Date should not be Future Date");
				found = true;
			
				}
			}
		
			if (bean.getShip_agent_cd() == null || bean.getShip_agent_cd().length() <= 0) {
				addFieldError("bean.ship_agent_cd","Shipping Agent Code  is required.");
				found = true;
			}
			if (bean.getEspected_date_of_load() == null ) {
				addFieldError("bean.espected_date_of_load_s","Expected Date of Commencement of Loading is required.");
				found = true;
			}else{
				if( bean.getEspected_date_of_load_s().equals(s)){
					
					/*addFieldError("bean.getEspected_date_of_load","Expected Date of Loading must be Future Date");
					found = true;*/
				}else if(bean.getEspected_date_of_load().before(new Date())){
						addFieldError("bean.espected_date_of_load_s","Expected Date of Loading must be Future Date");
						found = true;
					
					}
				
			}
		
			if (bean.getGrant_entry_out_dt() == null) {
				addFieldError("bean.grant_entry_out_dt_s","Date of grant of Entry Outward   is required.");
				found = true;
			}else{
				if( bean.getGrant_entry_out_dt_s().equals(s)){
					
					addFieldError("bean.getGrant_entry_out_dt","Expected Date of Loading must be Future Date");
					found = true;
				}else if(bean.getGrant_entry_out_dt().before(new Date())){
					addFieldError("bean.grant_entry_out_dt_s","Expected Date of Loading must be Future Date");
					found = true;
				
				}
			}
			/*if (bean.getAmmendment_status() == null || bean.getAmmendment_status().length() <= 0) {
				addFieldError("bean.ammendment_status","Amendment Status is required.");
				found = true;
			}*/
			
			
			/* Date field validation starts*/
			
		/*	String s= ModelUtil.dateYYYYToString(new Date());
			if (bean.getRot_date()!= null ) {
				if( bean.getRot_date_s().equals(s)){
					System.out.println(bean.getRot_date_s());
				}
				else if(bean.getRot_date().after(new Date())){
				addFieldError("bean.getRot_date_s","Rotation Date should not be Future Date");
				found = true;
			
				}
			}
			if (bean.getEspected_date_of_load()!= null ) {
				
				if( bean.getEspected_date_of_load_s().equals(s)){
					
					addFieldError("bean.getEspected_date_of_load","Expected Date of Loading must be Future Date");
					found = true;
				}else if(bean.getEspected_date_of_load().before(new Date())){
					addFieldError("bean.getEspected_date_of_load_s","Expected Date of Loading must not be Past Date");
					found = true;
				
				}
				
			}
			if (bean.getGrant_entry_out_dt()!= null ) {
				
				if( bean.getGrant_entry_out_dt_s().equals(s)){
					
					addFieldError("bean.getGrant_entry_out_dt","Expected Date of Loading must be Future Date");
					found = true;
				}else if(bean.getGrant_entry_out_dt().before(new Date())){
					addFieldError("bean.getGrant_entry_out_dt_s","Expected Date of Loading must not be Past Date");
					found = true;
				
				}
				
			}*/
				
			if ( bean.getEspected_date_of_load()!= null && bean.getGrant_entry_out_dt()!= null ){ 
				
				if(bean.getEspected_date_of_load().after(bean.getGrant_entry_out_dt()))
				{
				addFieldError("bean.grant_entry_out_dt_s","Grant Entry Out Date should not be Before the Expected Date of Loading");
				found = true;
			
				}
			}
			
			
			
			/* Date field validation ends*/

		}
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
				ControllerUtil.setPageName(request, "Port Operation.Application.Grant Entry Of Outward.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Grant Entry Of Outward.Edit");		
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
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String chpoe11_document_number = (request.getParameter("chpoe11_document_number_rs") == null)?"" : request.getParameter("chpoe11_document_number_rs");
		String chpoe11_amendment_number = (request.getParameter("chpoe11_amendment_number_rs") == null)?"" : request.getParameter("chpoe11_amendment_number_rs");
		String site_id_rs = (request.getParameter("site_id_rs") == null)?"" : request.getParameter("site_id_rs");
		String rot_no_rs = (request.getParameter("rot_no_rs") == null)?"" : request.getParameter("rot_no_rs");
		String rot_date_s_rs = (request.getParameter("rot_date_s_rs") == null)?"" : request.getParameter("rot_date_s_rs");
		
		String ship_agent_cd = (request.getParameter("ship_agent_cd_rs") == null)?"" : request.getParameter("ship_agent_cd_rs");
		String espected_date_of_load_s = (request.getParameter("espected_date_of_load_s_rs") == null)?"" : request.getParameter("espected_date_of_load_s_rs");
		String grant_entry_out_dt_s = (request.getParameter("grant_entry_out_dt_s_rs") == null)?"" : request.getParameter("grant_entry_out_dt_s_rs");
		//String ammendment_status_rs = (request.getParameter("ammendment_status_rs") == null)?"" : request.getParameter("ammendment_status_rs");
		String status_flag = (request.getParameter("status_flag_rs") == null)?"" : request.getParameter("status_flag_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				chpoe11_document_number,
				chpoe11_amendment_number,
				site_id_rs,
				rot_no_rs,
				rot_date_s_rs,
				ship_agent_cd,
				espected_date_of_load_s,
				grant_entry_out_dt_s,
			//	ammendment_status_rs,
				status_flag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GrantEntryOutwardEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Application.Grant Entry Of Outward.Show");
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-MAY-2012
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
		ArrayList ret = (ArrayList) objLocalRemote.show(new String[]{obArry[0]});
//
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GrantEntryOutwardEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, "Port Operation.Application.Grant Entry Of Outward.Show");
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-MAY-2012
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
		ControllerUtil.multiEntryClean(request);

		GrantEntryOutwardEBean ret = (GrantEntryOutwardEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		
		if (actn != null)
		{
			((GrantEntryOutwardAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, "Port Operation.Application.Grant Entry Of Outward.Edit");
		if(ret.getStatus_flag().equals("S"))
		{
			
			ControllerUtil.enableViewMode(request);				
		}
		
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((GrantEntryOutwardAction) actn).getBean();
		}
		GrantEntryOutwardEBean oldBean = (GrantEntryOutwardEBean) objLocalRemote.getByPK(new String[] {bean.getChpoe11_document_number(),bean.getChpoe11_amendment_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Grant Entry Outward Application Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	public GrantEntryOutwardEBean getBean() {
		return bean;
	}

	public void setBean(GrantEntryOutwardEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpShippingAgent
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	 
	
	public String lookUpShippingAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateShippingAgentLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

}
