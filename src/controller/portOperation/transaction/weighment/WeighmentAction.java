package controller.portOperation.transaction.weighment;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.weighment.DeliveryOrderVW171EBean;
import model.portOperation.transaction.weighment.DockChllanVw108EBean;
import model.portOperation.transaction.weighment.GatePassVw107EBean;
import model.portOperation.transaction.weighment.IWeighmentSBeanGeneric;
import model.portOperation.transaction.weighment.IaEaWeighmentVwEBean;
import model.portOperation.transaction.weighment.PermitNoVw106EBean;
import model.portOperation.transaction.weighment.WeighmentAssessVw120EBean;
import model.portOperation.transaction.weighment.WeighmentEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.cargoOperation.common.checkForBannedVehicles.CheckForBannedVehiclesAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class WeighmentAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Weighment.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Weighment.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Weighment.Show";

	IWeighmentSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> doDcFlagDesc;
	private ArrayList<CntCombo> machineIdDesc;
	
	private WeighmentEBean bean;
	
	public ArrayList<CntCombo> getDoDcFlagDesc() {
		return doDcFlagDesc;
	}
	public void setDoDcFlagDesc(ArrayList<CntCombo> doDcFlagDesc) {
		this.doDcFlagDesc = doDcFlagDesc;
	}

	public WeighmentAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		doDcFlagDesc = new ArrayList<CntCombo>();
		machineIdDesc = new ArrayList<CntCombo>();
		
		doDcFlagDesc.add(new CntCombo("O", "Delivery Order"));
		doDcFlagDesc.add(new CntCombo("C", "Dock Challan"));
		
		machineIdDesc.add(new CntCombo("ewb1", "ewb1"));
		machineIdDesc.add(new CntCombo("ewb2", "ewb2"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPermitAreaSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IWeighmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WeighmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWeighmentSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-JUN-2012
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
		/** system date has been set through javascript onload. **/
		//bean=new WeighmentEBean();
		//bean.setWeighment_date(new Date());
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((WeighmentAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Weighment Added Successfully - <b><font color='navy'>"+((String[])ret)[1]+"</font></b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((WeighmentAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
		//return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-JUN-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,WeighmentEBean.class.getName());
		
		return "add"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-JUN-2012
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
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		WeighmentEBean ret = (WeighmentEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((WeighmentAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		27-JUN-2012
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
			bean = ((WeighmentAction) actn).getBean();
		}
		
		WeighmentEBean oldBean = (WeighmentEBean) objLocalRemote.getByPK(bean.getWeighment_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Weighment Modified Successfully");
		}
		else
		{		
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupPermitNo
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Location lookup table.
	*
	********************************************************************/
	
	public String lookupPermitNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupPermitNo(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, PermitNoVw106EBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupGatePassNo
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Location lookup table.
	*
	********************************************************************/
	
	public String lookupGatePassNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupGatePassNo(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, GatePassVw107EBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDockChlan
	* Date of Creation:		27-JUN-2012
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
				ControllerUtil.setLookupResult(request, response, ret, DockChllanVw108EBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAssessment
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Zone lookup table.
	*
	********************************************************************/
	
	public String lookupAssessment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.lookupAssessment(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, WeighmentAssessVw120EBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDeliveryOrder
	* Date of Creation:		27-JUN-2012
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
				ControllerUtil.setLookupResult(request, response, ret, DeliveryOrderVW171EBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-JUN-2012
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
	* Date of Creation:		27-JUN-2012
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


	
	public ArrayList<CntCombo> getMachineIdDesc() {
		return machineIdDesc;
	}

	public void setMachineIdDesc(ArrayList<CntCombo> machineIdDesc) {
		this.machineIdDesc = machineIdDesc;
	}

	public WeighmentEBean getBean() {
		return bean;
	}

	public void setBean(WeighmentEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName)
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((WeighmentAction) actn).getBean();
		}

		if (bean != null) 
		{
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getWeighment_date(),"Weighment Date","MD$LECDT",null,null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.weighment_date_s",chkFldErrMsg);
				found = true;
			}
		
		/** this validation not required **/
		/////////// Weighment Date should be Less than or Equal to System Date : Starts ///////////
			/*if(bean.getWeighment_date_s().trim().length() > 0)
			{
				Date weighmentDate=bean.getWeighment_date();
				Date newDate=new Date();
				int diff=weighmentDate.compareTo(newDate);
					if(diff>0)
					{
						addFieldError("bean.weighment_date_s","Weighment Date should be Less than or Equal to System Date");
						found = true;	
					}
			}*/
		 /////////// Weighment Date should be Less than or Equal to System Date : Ends ///////////
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getMachine_id(),"Machine Id","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.machine_id",chkFldErrMsg);
				found = true;
			}	
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle No","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.vehicle_no",chkFldErrMsg);
				found = true;
			}	
	/////////// Empty Vehicle Wt or Loaded Vehicle Wt is required : Starts ///////////	
			/** below validation has been commented on 21.03.2013 **/
			/*if ((bean.getEmpty_vehicle_wt() == null || bean.getEmpty_vehicle_wt().equals("") || bean.getEmpty_vehicle_wt().trim().length() <= 0)&&(bean.getLoaded_vehicle_wt() == null || bean.getLoaded_vehicle_wt().equals("") || bean.getLoaded_vehicle_wt().trim().length() <= 0))
			{
				addFieldError("bean.empty_vehicle_wt","Empty Vehicle Wt or Loaded Vehicle Wt is required.");
				addFieldError("bean.loaded_vehicle_wt","Loaded Vehicle Wt or Empty Vehicle Wt is required.");	
			}*/
	/////////// Empty Vehicle Wt or Loaded Vehicle Wt is required : Ends ///////////	
			
	/////////// Empty Vehicle Wt and Loaded Vehicle Wt is required : Starts ///////////	
			/** below validation has been commented on 21.03.2013 **/
			/*if(pageName.equals("edit"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getEmpty_vehicle_wt(),"Empty Vehicle Wt and Loaded Vehicle Wt","MPF#10,2"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.empty_vehicle_wt",chkFldErrMsg);
					found = true;
				}	
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getLoaded_vehicle_wt(),"Loaded Vehicle Wt and Empty Vehicle Wt","MPF#10,2"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.loaded_vehicle_wt",chkFldErrMsg);
					found = true;
				}	
				
			}*/
	/////////// Empty Vehicle Wt and Loaded Vehicle Wt is required : Ends ///////////
			
			/** This validation has been commented as the field has been dropped from page. **/
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getDo_dc_flag(),"Do/Dc Flag","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.do_dc_flag",chkFldErrMsg);
				found = true;
			}*/
			
			/** Empty Vehicle Wt and Loaded Vehicle Wt numeric field validation have been added on 21.03.2013 by Prosenjit. **/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEmpty_vehicle_wt(),"Empty Vehicle Wt","PF#10,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.empty_vehicle_wt",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLoaded_vehicle_wt(),"Loaded Vehicle Wt","PF#10,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.loaded_vehicle_wt",chkFldErrMsg);
				found = true;
			}
			
			/* 'Vehicle Number' Field Validation Starts */
			if(bean.getVehicle_no()!="" && !bean.getVehicle_no().isEmpty()){
				String result= objLocalRemote.vehicleNoCheck(bean);
				int vehicle = Integer.parseInt(result);
				if(vehicle == 0)
				{
					addFieldError("bean.vehicle_no","Vehicle No. should be alpha-numeric.");
					found = true;
				}
			}
			/* 'Vehicle Number' Field Validation Ends */
			
			/* Banned Vehicle Validation starts */
			if(bean.getVehicle_no()!="" && !bean.getVehicle_no().isEmpty()){
				String entryDate = bean.getWeighment_date_s().substring(0,10);
				String count=CheckForBannedVehiclesAction.bannedVehicleCount(entryDate,bean.getVehicle_no());
				int c=Integer.parseInt(count);
				if(c>0)
				{
					found = true;
					@SuppressWarnings("rawtypes")
					ArrayList al = new ArrayList();
					
					al.add("Vehicle is Banned");
					try {
						ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			 }
			/* Banned Vehicle Validation ends */
			/* Ia-Ea validation has been added on 18.03.2013. */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA/EA Application No.","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.ia_ea_no",chkFldErrMsg);
					found = true;
				}	
			/* End of Ia-Ea validation */
			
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
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		String strPKs = (String) request.getParameter("pk");
		Object ret =null;
		ret = objLocalRemote.delete(strPKs);
		if(ret==null){
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String machineId= request.getParameter("machine_id_rs");
		String weighmentDt_s= request.getParameter("weighment_date_s_rs");
		String emptyVehicleWt= request.getParameter("empty_vehicle_wt_rs");
		String loadedVehicleWt= request.getParameter("loaded_vehicle_wt_rs");
		String weighment_no= request.getParameter("weighment_no_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		
		String[] obArry = {
				machineId,
				weighmentDt_s,
				emptyVehicleWt,
				loadedVehicleWt,
				weighment_no,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
			
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			//ControllerUtil.setShowPageGridData(request,null,ret,WeighmentVw105EBean.class.getName());
			ControllerUtil.setShowPageGridData(request,null,ret,WeighmentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookupIaEA
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Zone lookup table.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupIaEA(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String params=request.getParameter("paramLists");
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupIaEA(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, IaEaWeighmentVwEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	public String ajaxCall (HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception
	{
		//CALINFHeaderEBean obj = (CALINFHeaderEBean)ob;
		String vehcl = request.getParameter("vehicle");
		//@SuppressWarnings("rawtypes")
		//ArrayList result= (ArrayList) objLocalRemote.serviceTaxAmount(amount);
		
		String result= (String) objLocalRemote.vehicleNo(vehcl);
		if(result!=null){
			/*Date weighmnt_dt ;
			
			DateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm");
			weighmnt_dt = (Date)formatter.parse(result);*///ModelUtil.stringToDateTimeYYYY(result);
			
			//String weighmnt_dt_s = ModelUtil.dateTimeYYYYToString(weighmnt_dt);
			/*String weighmnt_dt_s = ModelUtil.dateTimeYYYYToString(result);
			System.out.println(weighmnt_dt_s);*/
			
			//request.setAttribute("AjaxData",weighmnt_dt_s);
			request.setAttribute("AjaxData",result);
		}
		//else result=null;
		return "ajaxReturn";
	}
	
	public String ajaxCall2 (HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception
	{
		//CALINFHeaderEBean obj = (CALINFHeaderEBean)ob;
		String vehcl = request.getParameter("vehicle");
		//@SuppressWarnings("rawtypes")
		//ArrayList result= (ArrayList) objLocalRemote.serviceTaxAmount(amount);
		
		String result= (String) objLocalRemote.emptyWeight(vehcl);
		if(result!=null){
			
			request.setAttribute("AjaxData",result);
		}
		else result="";
		return "ajaxReturn";
	}
	
	
}// End of Action Class.


