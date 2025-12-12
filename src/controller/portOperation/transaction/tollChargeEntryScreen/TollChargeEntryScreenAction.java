/*********************************************************************
*
* File Name:				TollChargeEntryScreenAction.java 
* Date of Creation:		    11-JULY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Toll Charge Entry Page's request 
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/
package controller.portOperation.transaction.tollChargeEntryScreen;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.portOperation.transaction.tollChargeEntryScreen.ITollChargeSBeanGeneric;
import model.portOperation.transaction.tollChargeEntryScreen.ModeOfOperationView96EBean;
import model.portOperation.transaction.tollChargeEntryScreen.PermitNoView128EBean;
import model.portOperation.transaction.tollChargeEntryScreen.PoMTollArea1View99EBean;
import model.portOperation.transaction.tollChargeEntryScreen.PoTParty1view97EBean;
import model.portOperation.transaction.tollChargeEntryScreen.PoTTollTrView102EBean;
import model.portOperation.transaction.tollChargeEntryScreen.TollCategoryView101EBean;
import model.portOperation.transaction.tollChargeEntryScreen.TollChargeEBean;
import model.portOperation.transaction.tollChargeEntryScreen.TollTypeIdView100EBean;
import model.portOperation.transaction.tollChargeEntryScreen.VehicleTypeView98EBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class TollChargeEntryScreenAction extends CommonActionHandler
{
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Toll Charge Entry Screen.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Toll Charge Entry Screen.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Toll Charge Entry Screen.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Toll Charge Entry Screen.Show";
	
	private static final long serialVersionUID = 1L;
	ITollChargeSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	private String sysDate = ModelUtil.dateTimeToString(new Date());	
	
	private TollChargeEBean bean;
	
	public TollChargeEntryScreenAction()  // No Argument Constructor of The Class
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

	

	public TollChargeEBean getBean() {
		return bean;
	}

	public void setBean(TollChargeEBean bean) {
		this.bean = bean;
	}
	
	

	public String getSysDate() {
		return sysDate;
	}

	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		statusFlagDesc = new ArrayList<CntCombo>();
	
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		statusFlagDesc.add(new CntCombo("A", "Approve")); //Priyanka Added
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ITollChargeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("TollChargeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ITollChargeSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		12-JULY-2012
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
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((TollChargeEntryScreenAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
			ControllerUtil.setAuditInfo(request, bean);
			
			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Toll Charge Added Successfully - "+((String[])ret)[1]);
			} else {
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);	
				ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
				return "add";
			}
			
			ControllerUtil.multiEntryClean(request);
			((TollChargeEntryScreenAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return show( request, response, actn); // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			reportGenerate
	* Date of Creation:		14-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String reportGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		
		request.getSession().setAttribute("PARAM", strPKs);
		return "report";
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		12-JULY-2012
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
		
		TollChargeEBean ret = (TollChargeEBean) objLocalRemote.getByPK(new String[] {pkValArry[0]});
		HttpSession session=request.getSession();
		session.setAttribute("status",ret.getStatus_flag());
		
		if (actn != null)
			((TollChargeEntryScreenAction) actn).setBean(ret);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		HttpSession session=request.getSession();
		session.setAttribute("status", null);
		
		if (actn != null)
		{
			bean = ((TollChargeEntryScreenAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
		
		TollChargeEBean oldBean = (TollChargeEBean) objLocalRemote.getByPK(new String[] {bean.getToll_document_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		if(oldBean.getStatus_flag().equalsIgnoreCase("S"))
		{
			bean.setStatus_flag(oldBean.getStatus_flag());
			
		}
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Toll Charge Modified Successfully");
		}
		else
		{		
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		12-JULY-2012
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
		
		String[] pk = {pkValArry[0]};
		
		
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Toll Charge Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Toll Charge Entry");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		12-JULY-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String toll_received_from = request.getParameter("toll_received_from_rs");
		String toll_category = request.getParameter("toll_category_rs");
		String toll_type_id = request.getParameter("toll_type_id_rs");
		String operation_code = request.getParameter("operation_code_rs");
		String vehicle_no = request.getParameter("vehicle_no_rs");
		String vehicle_type = request.getParameter("vehicle_type_rs");
		String vehicle_agent = request.getParameter("vehicle_agent_rs");
		String toll_area_id = request.getParameter("toll_area_id_rs");
		String visit_purpose = request.getParameter("visit_purpose_rs");
		String toll_date_s = request.getParameter("toll_date_s_rs");
		
		String statusFlagDesc = request.getParameter("statusFlagDesc_rs");
		
	
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(toll_received_from == null)
			toll_received_from ="";
		if(toll_category == null)
			toll_category ="";
		if(toll_type_id == null)
			toll_type_id ="";
		if(operation_code == null)
			operation_code ="";
		if(vehicle_no == null)
			vehicle_no ="";
		if(vehicle_type == null)
			vehicle_type ="";
		if(vehicle_agent == null)
			vehicle_agent ="";
		if(toll_area_id == null)
			toll_area_id ="";
		if(visit_purpose == null)
			visit_purpose ="";
		if(toll_date_s == null)
			toll_date_s ="";
		if(statusFlagDesc == null)
			statusFlagDesc ="";
		
		String[] obArry = {
				toll_received_from,
				toll_category,
				toll_type_id,
				operation_code,
				vehicle_no,
				vehicle_type,
				vehicle_agent,
				toll_area_id,
				visit_purpose,
				toll_date_s,
				statusFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PoTTollTrView102EBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		11-JULY-2012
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
	* Date of Creation:		12-JULY-2012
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
			return validateAdd(request, response, atn, "add");
		}
		
		/* *****************************
		 * EDIT PAGE VALIDATION Starts *
		 * *****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateEdit(request, response, atn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{ 
		
		boolean found = false;
		String 	chkFldErrMsg=null;
		if (actn != null)
		{
			bean = ((TollChargeEntryScreenAction) actn).getBean();
		}

		if (bean != null) 
		{
			/*if (bean.getToll_received_from() == null ||bean.getToll_received_from().length() <= 0) {
				addFieldError("bean.toll_received_from","Toll Received From is required.");
				found = true;
			}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getToll_received_from(),"Toll Received From","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.toll_received_from",chkFldErrMsg);
			found = true;
			}
			
			/*if (bean.getToll_category() == null ||bean.getToll_category().length() <= 0) {
				addFieldError("bean.toll_category","Toll Category is required.");
				found = true;
			}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getToll_category(),"Toll Category","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.toll_category",chkFldErrMsg);
			found = true;
			}
		
		/*if (bean.getToll_type_id() == null ||bean.getToll_type_id().length() <= 0) {
			addFieldError("bean.toll_type_id","Toll Type Id is required.");
			found = true;
		}*/
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getToll_type_id(),"Toll Type Id","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.toll_type_id",chkFldErrMsg);
			found = true;
			}*/
		
		/*if (bean.getOperation_code() == null ||bean.getOperation_code() .length() <= 0) {
			addFieldError("bean.operation_code","Operation Code is required.");
			found = true;
		}
		*/
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getOperation_code(),"Operation Code","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.operation_code",chkFldErrMsg);
			found = true;
			}*/
			
		/*if (bean.getVehicle_no() == null ||bean.getVehicle_no().length() <= 0) {
			addFieldError("bean.vehicle_no","Vehicle Number is required.");
			found = true;
		}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle Number","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.vehicle_no",chkFldErrMsg);
			found = true;
			}
		
		/*if (bean.getVehicle_type() == null ||bean.getVehicle_type().length() <= 0) {
			addFieldError("bean.vehicle_type","Vehicle Type is required.");
			found = true;
		}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_type(),"Vehicle Type","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.vehicle_type",chkFldErrMsg);
			found = true;
			}
		
		/*if (bean.getVehicle_agent() == null ||bean.getVehicle_agent().length() <= 0) {
			addFieldError("bean.vehicle_agent","Vehicle Agent is required.");
			found = true;
		}*/
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_agent(),"Vehicle Agent","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.vehicle_agent",chkFldErrMsg);
			found = true;
			}*/
			
		/*if (bean.getToll_area_id() == null ||bean.getToll_area_id().length() <= 0) {
			addFieldError("bean.toll_area_id","Toll Area is required.");
			found = true;
		}*/
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getToll_area_id(),"Toll Area","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.toll_area_id",chkFldErrMsg);
			found = true;
			}*/
			
		/*if (bean.getVisit_purpose() == null ||bean.getVisit_purpose().length() <= 0) {
			addFieldError("bean.visit_purpose","Visit Purpose is required.");
			found = true;
		}*/
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getVisit_purpose(),"Visit Purpose","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.visit_purpose",chkFldErrMsg);
			found = true;
			}*/
		
		/*if (bean.getPermit_no() == null ||bean.getPermit_no().length() <= 0) {
			addFieldError("bean.permit_no","Permit No is required.");
			found = true;
		}*/
		
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getPermit_no(),"Permit No","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.permit_no",chkFldErrMsg);
			found = true;
			}*/
			
			
			/*if (bean.getToll_date_s() == null || bean.getToll_date_s().length() <= 0) {
				addFieldError("bean.toll_date_s","Toll Date is required.");
				found = true;
			}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getToll_date_s(),"Toll Date","M");
			if (chkFldErrMsg != null) {
			addFieldError("bean.toll_date_s",chkFldErrMsg);
			found = true;
			}
		}
		
	
		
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
	* Date of Creation:		12-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		

		boolean found = false;
		
		if (actn != null)
		{
			bean = ((TollChargeEntryScreenAction) actn).getBean();
		}

		if (bean != null) 
		{
			if (bean.getToll_received_from() == null ||bean.getToll_received_from().length() <= 0) {
				addFieldError("bean.toll_received_from","Toll Received From is required.");
				found = true;
			}
			if (bean.getToll_category() == null ||bean.getToll_category().length() <= 0) {
				addFieldError("bean.toll_category","Toll Category is required.");
				found = true;
			}
		
	/*	if (bean.getToll_type_id() == null ||bean.getToll_type_id().length() <= 0) {
			addFieldError("bean.toll_type_id","Toll Type Id is required.");
			found = true;
		}*/
		
				/*if (bean.getOperation_code() == null ||bean.getOperation_code() .length() <= 0) {
					addFieldError("bean.operation_code","Operation Code is required.");
					found = true;
				}
				*/
			
		if (bean.getVehicle_no() == null ||bean.getVehicle_no().length() <= 0) {
			addFieldError("bean.vehicle_no","Vehicle Number is required.");
			found = true;
		}
		
		if (bean.getVehicle_type() == null ||bean.getVehicle_type().length() <= 0) {
			addFieldError("bean.vehicle_type","Vehicle Type is required.");
			found = true;
		}
		
	/*	if (bean.getVehicle_agent() == null ||bean.getVehicle_agent().length() <= 0) {
			addFieldError("bean.vehicle_agent","Vehicle Agent is required.");
			found = true;
		}*/
	/*	if (bean.getToll_area_id() == null ||bean.getToll_area_id().length() <= 0) {
			addFieldError("bean.toll_area_id","Toll Area is required.");
			found = true;
		}*/
		/*if (bean.getVisit_purpose() == null ||bean.getVisit_purpose().length() <= 0) {
			addFieldError("bean.visit_purpose","Visit Purpose is required.");
			found = true;
		}*/
		
		/*if (bean.getPermit_no() == null ||bean.getPermit_no().length() <= 0) {
			addFieldError("bean.permit_no","Permit No is required.");
			found = true;
		}*/
		
			if (bean.getToll_date_s() == null || bean.getToll_date_s().length() <= 0) {
				addFieldError("bean.toll_date_s","Toll Date is required.");
				found = true;
			}
		}
		
		
		
		
		if (found)
		{
			
			ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			HttpSession session=request.getSession();
			String status=(String)session.getAttribute("status");
			bean.setStatus_flag(status);
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupTollCategory
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupTollCategory(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateTollCategoryLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, TollCategoryView101EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupTollTypeId
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupTollTypeId(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateTollTypeIdLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, TollTypeIdView100EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupOperationCode
	* Date of Creation:		11-JULY-2012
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
			ControllerUtil.setLookupResult(request, response, ret, ModeOfOperationView96EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVehicleType
	* Date of Creation:		11-JULY-2012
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
			ControllerUtil.setLookupResult(request, response, ret, VehicleTypeView98EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupPartyCode
	* Date of Creation:		11-JULY-2012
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
			ControllerUtil.setLookupResult(request, response, ret, PoTParty1view97EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupTollArea
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupTollArea(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateTollAreaLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PoMTollArea1View99EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupPermitNo
	* Date of Creation:		16-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookupPermitNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePermitNoLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PermitNoView128EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
}
