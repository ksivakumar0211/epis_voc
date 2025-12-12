package controller.portOperation.transaction.gateInOut;


import java.text.SimpleDateFormat;
import java.util.ArrayList;

import java.util.Date;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.gateIn.GateInPartyViewEBean;
import model.portOperation.transaction.gateIn.GateInVehicleTypeViewEBean;
import model.portOperation.transaction.gateInOut.DeliveryOrderVW199EBean;
import model.portOperation.transaction.gateInOut.DockChallanVW198EBean;
import model.portOperation.transaction.gateInOut.GateInOutEBean;
import model.portOperation.transaction.gateInOut.GateInOutShowViewEBean;
import model.portOperation.transaction.gateInOut.GateInoutIdViewEBean;
import model.portOperation.transaction.gateInOut.GateInoutPermitNoVwEBean;
import model.portOperation.transaction.gateInOut.IGateInOutSBeanGeneric;

import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class GateInOutAction  extends CommonActionHandler {
	
	/**
	 * 
	 */
	
	private static final String ADD_PAGE_NAME ="Port Operation.Transaction.Gate In/Out.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Gate In/Out.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Gate In/Out.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Gate In/Out.View";
	
	private static final long serialVersionUID = 1L;
	
	IGateInOutSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> gateInoutFlagDesc;
	
	private GateInOutEBean bean;
	
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	public ArrayList<CntCombo> getGateInoutFlagDesc() {
		return gateInoutFlagDesc;
	}

	public void setGateInoutFlagDesc(ArrayList<CntCombo> gateInoutFlagDesc) {
		this.gateInoutFlagDesc = gateInoutFlagDesc;
	}

	public GateInOutEBean getBean() {
		return bean;
	}
	
	public void setBean(GateInOutEBean ret) {
		this.bean = ret;
	}
	
	public GateInOutAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		statusFlagDesc = new ArrayList<CntCombo>();
		gateInoutFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit")); 
		
		//gateInoutFlagDesc.add(new CntCombo("S", "--Select--"));
		gateInoutFlagDesc.add(new CntCombo("I", "In"));
		gateInoutFlagDesc.add(new CntCombo("O", "Out")); 
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPermitAreaSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IGateInOutSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GateInOutSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGateInOutSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((GateInOutAction) actn).getBean();
			
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		/* Set the Selected Zone ID - Start */

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
//		String curDate = this.currentDateTime();
//		bean.setGate_inout_time_s(curDate);
		/* Set the Selected Zone ID - End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request, "Gate In/Out Added Successfully - "+((String[])ret)[1]);
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
		((GateInOutAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
		
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
						sesInfo.getUserInfo().getUser_id(),
						sesInfo.getUserInfo().getLastLoginDate() 
								};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,GateInOutEBean.class.getName());
		
		return "add"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-SEP-2012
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
	* Method Name:			edit
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		GateInOutEBean ret = (GateInOutEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((GateInOutAction) actn).setBean(ret);			
		}		
		
		//ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when
		 * Status Flag will be
		 * 
		 * S -> Submit 
		 * D -> Draft
		 * */
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
		else if(ret.getStatus_flag().equals("D")){
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			ControllerUtil.disableViewMode(request);
		}
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-SEP-2012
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
			bean = ((GateInOutAction) actn).getBean();
		}
		
		GateInOutEBean oldBean = (GateInOutEBean) objLocalRemote.getByPK(bean.getGate_inout_document_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		/* Set the Selected Zone ID - Start */

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		/* Set the Selected Zone ID - End */
		String curDate = this.currentDateTime();
		bean.setGate_inout_time_s(curDate);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, "Gate In/Out Modified Successfully");
		}
		else
		{		
//			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
		return filteredShow(request, response, actn);
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		28-SEP-2012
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
	* Date of Creation:		28-SEP-2012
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
	* Method Name:			lookupGateID
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Operation lookup table/view.
	*
	********************************************************************/
	
	public String lookupGateID(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateGateID(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GateInoutIdViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVechileType
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Vehicle lookup table/view.
	*
	********************************************************************/
	
	public String lookupVehicleType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVehicleTypeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GateInVehicleTypeViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPartyCode
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Party lookup table/view.
	*
	********************************************************************/
	
	public String lookupPartyCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePartyCodeLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GateInPartyViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPermitNumber
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Party lookup table/view.
	*
	********************************************************************/
	
	public String lookupPermitNumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		String param[] = request.getParameter("paramLists").toString().split(" ");
		
//		Date param_dt = ModelUtil.stringToDateYYYY(param);
		
		//Added as instructed by Subhabrata da 
		/*Date dNow = new Date();
	    SimpleDateFormat ft = new SimpleDateFormat ("dd-MM-yy HH:mm");
	    String curDate = ft.format(dNow);
	    System.out.println("Current Date: " + ft.format(dNow));*/
		String curDate = this.currentDateTime();
	    String param[] = curDate.split(" ");
	  //Added as instructed by Subhabrata da 

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePermitNumberLookup(param[0]);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GateInoutPermitNoVwEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String currentDateTime(){
		Date dNow = new Date();
	    SimpleDateFormat ft = new SimpleDateFormat ("dd-MM-yyyy HH:mm");
	    String curDate = ft.format(dNow);
	    System.out.println("Current Date: " + ft.format(dNow));
	    
	    return curDate;
	}
	/*********************************************************************
	*
	* Method Name:			lookupDockChlan
	* Date of Creation:		22-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Zone lookup table.
	*
	********************************************************************/
	
	public String lookupDockChlan(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupDockChlan(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, DockChallanVW198EBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDeliveryOrder
	* Date of Creation:		22-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Zone lookup table.
	*
	********************************************************************/
	
	public String lookupDeliveryOrder(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupDeliveryOrder(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, DeliveryOrderVW199EBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Gate In.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((GateInOutAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Gate ID' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_id(),"Gate ID","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gate_id",chkFldErrMsg);
				found = true;
			}			
			/* 'Gate ID' Field validation Ends */
			
			/** Validation inserted by Soumita, as instructed by Subhabrata Da **/
			
			/* 'Permit/ Gate pass/ Toll No' Field validation Starts */
		
			//Commented by nivedita on 10/12/2012 as instrusted by Subhabrata da
			/*	chkFldErrMsg = ValidateUtil.chkFld(bean.getPermit_no(),"Permit/ Gate pass/ Toll No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.permit_no",chkFldErrMsg);
				found = true;
			}*/
			//Commented by nivedita on 10/12/2012 as instrusted by Subhabrata da
			
			/* 'Permit/ Gate pass/ Toll No' Field validation Ends */
			
			/* 'Gate In/Out Time' Field validation Starts */
			// Commented by Ayan as instructed by Suman Da @29/11/2012 : Start
//			String inOutdate = ModelUtil.dateYYYYToString(bean.getGate_inout_time());
////					.dateToString(bean.getGate_inout_time());
//			if (!inOutdate.equals(bean.getGateOperationDate())) {
//				addFieldError("bean.gate_inout_time_s","Gate In/Out Time should be same as Gate Operation Date");
//				found = true;
//			}
			// Commented by Ayan as instructed by Suman Da @29/11/2012 : End
			/* 'Gate In/Out Time' Field validation Ends */
			
			/** following validations are commented on 30.10.2012,as instructed by Suman da. **/
			
			/* 'Gate In Person' Field validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_in_person(),"Person Name","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.gate_in_person",chkFldErrMsg);
//				found = true;
//			}
			/* 'Gate In Person' Field validation Ends */
			
			/* 'Gate In Contact No' Field validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_in_contact_no(),"Person Contact No","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.gate_in_contact_no",chkFldErrMsg);
//				found = true;
//			}
			/* 'Gate In Contact No' Field validation Ends */
			
			/* 'Purpose Of Visit' Field validation Starts */
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getPurpose_of_visit(),"Purpose Of Visit","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.purpose_of_visit",chkFldErrMsg);
//				found = true;
//			}
			/* 'Purpose Of Visit' Field validation Ends */
			
			/* 'Gate In/Out Flag' Field validation Starts */
//			if(bean.getGate_inout_flag() != null && bean.getGate_inout_flag().equalsIgnoreCase("S"))
//			{
//				addFieldError("bean.gate_inout_flag","Gate In/Out is required.");
//				found = true;
//			}
			/* 'Gate In/Out Flag' Field validation Ends */

			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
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
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		// this method is used for Filtered Show() by sending all Parameters together as they are in the show jsp.
		Object resultObject = ControllerUtil.getFieldValueFrmFilteredSearchMultiple("gate_name,gate_inout_flag,gate_in_person,gate_in_contact_no,purpose_of_visit,gate_inout_time_s,status_flag",request);
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(resultObject);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GateInOutShowViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
		
		/* below codes are commented because the Delete buttons of the Submit records are Disabled
		 * in the show jsp,and so are not needed. */
		
//		String strPKs = (String) request.getParameter("pk");
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		Object ret =null;
//		if(pkValArry.length > 0)
//			{
//				int i = 0;
//				while (stPkValues.hasMoreTokens())
//				 pkValArry[i++] = stPkValues.nextToken();			
//			}		
//			
//		String[] pk = {pkValArry[0],pkValArry[1]};
//		
//		if(pkValArry[1].equalsIgnoreCase("D") || pkValArry[1].equalsIgnoreCase("Draft"))
//		{
			Object ret = objLocalRemote.delete(strPK);
			//ret = objLocalRemote.delete(pk);
				
			if (((String[])ret)[0].equals("success"))
			{				
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Gate In/Out Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
					
			} else {
	
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Gate In/Out");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
			}
//		}
//		else
//		{
////			ControllerUtil.setPageErrorMessage(request, "Can not Delete this CALINF, the Application Status is not in Draft mode...");
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			/*al.add("Can't Delete License Application...");
//			al.add("Status is not in Draft Mode");*/
//			al.add("Only Draft Records can be deleted");
//			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
//		}
		
		return filteredShow(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			openReport
	* Date of Creation:		14-December-2012
	* Author Name:			Soumita Chanda 
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/	
	public String openReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
				
		request.getSession().setAttribute("PARAM", strPKs.split(",")[0]);
		return "report";
	}

}
