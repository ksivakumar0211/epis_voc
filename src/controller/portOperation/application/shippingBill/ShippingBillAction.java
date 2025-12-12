/*********************************************************************
*
* File  Name:				ShippingBillAction.java 
* Date of Creation:		    16-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Shipping Bill Page's request 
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


package controller.portOperation.application.shippingBill;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.shippingBill.IShippingBillSBeanGeneric;
import model.portOperation.application.shippingBill.ShippingBillDetailEBean;
import model.portOperation.application.shippingBill.ShippingBillHdrEBean;
import model.portOperation.application.shippingBill.ShippingBillUOMViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ShippingBillAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/* Sets the Page Name - Start */
	private static final String ADD_PAGE_NAME	 = "Port Operation.Application.Shipping Bill.Add";
	private static final String EDIT_PAGE_NAME	 = "Port Operation.Application.Shipping Bill.Edit";
	private static final String VIEW_PAGE_NAME 	 = "Port Operation.Application.Shipping Bill.View";
	private static final String SHOW_PAGE_NAME	 = "Port Operation.Application.Shipping Bill.Show";	
	private static final String UPLOAD_PAGE_NAME = "Port Operation.Application.Shipping Bill.XML Upload";	
	/* Sets the Page Name - End */
	
	IShippingBillSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	private ShippingBillHdrEBean bean;
	private ShippingBillDetailEBean selectedShippingBillDetailEBean;
	
	public ShippingBillAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		16-JUL-2012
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
	* Method Name:			getSBean
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IShippingBillSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IShippingBillSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ShippingBillSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IShippingBillSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************

		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Add");		

		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ShippingBillAction) actn).getBean();			
		}		
		
		ControllerUtil.setAuditInfo(request, bean);
		
		/* Set the Selected Zone ID - Start */

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		
		/* Set the Selected Zone ID - End */
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Detail List
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("detail_grid_id",request);// M.E. ************************
		bean.setShippingBillDetails(detailList);
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Shipping Bill Added Successfully "+((String[])ret)[1]);
			return show(request,response,actn);			

		} else {			
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Add");		
			return "add"; // Forward name
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(null);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,ShippingBillHdrEBean.class.getName());
//		}
		
		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Show");		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       		
		String strPKs = (String) request.getParameter("pk");
		
		String[] pkValArry = strPKs.split(",");
		ShippingBillHdrEBean ret = (ShippingBillHdrEBean) objLocalRemote.getByPK(pkValArry);
		
		@SuppressWarnings("rawtypes")
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getShippingBillDetails().toArray(), ShippingBillDetailEBean.class.getName());
		
		ret.setShippingBillDetails(null);
		
		if (ret != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"detail_grid_id",detailList,ShippingBillDetailEBean.class.getName());			
			
		}
		ControllerUtil.multiEntryArrangeAll("detail_grid_id", request, detailList,actn);// M.E. ************************
						
		if (actn != null)
		{
			((ShippingBillAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Edit");		
		
		/* Open Edit Page in View Mode Only when		 * 
		 * Status Flag will be
		 * 
		 * S -> Submit 
		 * 
		 * */
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.View");
			ControllerUtil.enableViewMode(request);				
		}
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		16-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ShippingBillAction) actn).getBean();			
		}

		ShippingBillHdrEBean oldBean = (ShippingBillHdrEBean) objLocalRemote.getByPK(new String[]{bean.getChpoe05_document_number(),bean.getChpoe05_ammend_number()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
				
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Zone List
		@SuppressWarnings("rawtypes")
		ArrayList detailList = ControllerUtil.multiEntryCollectAll("detail_grid_id",request);// M.E. ************************
		bean.setShippingBillDetails(detailList);
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
				
		Object ret = objLocalRemote.edit(bean);
		
				
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Shipping Bill Modified Successfully");		
		} 
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Edit");		
			
			return "edit"; // Forward name
		}
				
		ControllerUtil.multiEntryClean(request);
		((ShippingBillAction) actn).setBean(null);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		17-JUL-2012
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
	* Date of Creation:		17-JUL-2012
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
		
							/* ****************************
							 * ADD PAGE VALIDATION Starts *
							 * ****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
		return (validateAddEdit(request, response, actn, "add"));
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForDetailOnAddPage")) {
		return (validateDetailForAddEdit(request, response, actn, "add"));
		}		
							/* ****************************
							 * ADD PAGE VALIDATION Ends *
							 * ****************************/
		/* ********************************************************************************************* */
							/* ****************************
							 * EDIT PAGE VALIDATION Starts *
							 * ****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
		return (validateAddEdit(request, response, actn, "edit"));
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForDetailOnEditPage")) {
		return (validateDetailForAddEdit(request, response, actn, "edit"));
		}		
							/* ****************************
							 * EDIT PAGE VALIDATION Starts *
							 * ****************************/
		
		return null;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ShippingBillHdrEBean getBean() {
		return bean;
	}

	public void setBean(ShippingBillHdrEBean bean) {
		this.bean = bean;
	}

	public ShippingBillDetailEBean getSelectedShippingBillDetailEBean() {
		return selectedShippingBillDetailEBean;
	}

	public void setSelectedShippingBillDetailEBean(
			ShippingBillDetailEBean selectedShippingBillDetailEBean) {
		this.selectedShippingBillDetailEBean = selectedShippingBillDetailEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUnitOfQuantity
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM lookup table/view.
	*
	********************************************************************/
	
	public String lookupUnitOfQuantity(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUOMLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ShippingBillUOMViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPortOfDestination
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Port lookup table.
	*
	********************************************************************/
	
	public String lookupPortOfDestination(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePortLookup(null);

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
	* Method Name:			lookupPortOfOrigin
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Port lookup table.
	*
	********************************************************************/
	
	public String lookupPortOfOrigin(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePortLookup(null);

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
	* Method Name:			lookupIEC
	* Date of Creation:		16-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Port lookup table.
	*
	********************************************************************/
	
	public String lookupIEC(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateIECLookup(null);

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
	* Method Name:			lookupUnitOfMeasurement
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM lookup table/view.
	*
	********************************************************************/
	
	public String lookupUnitOfMeasurement(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUOMLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ShippingBillUOMViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetailAddPage
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForDetailAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Add");		
		
		return onGridClickForDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetailEditPage
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForDetailEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Edit");		
				
		return onGridClickForDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetail
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((ShippingBillAction)actn).getSelectedShippingBillDetailEBean(), "detail_grid_id", "bean", "selectedShippingBillDetailEBean", request);
		ControllerUtil.setActiveTag(request, "1");		
		
		String[] gridIds={"detail_grid_id"};
		String[] ebeanClassName={ShippingBillDetailEBean.class.getName()};
								
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String strPKs = (String) request.getParameter("pk");
		
		String[] pkValArry = strPKs.split(",");
		
		
		if(pkValArry.length > 1)
		{
			ShippingBillHdrEBean shippingBillHdrEBean = (ShippingBillHdrEBean) objLocalRemote.getByPK(pkValArry);
			
			/* Open Edit Page in View Mode Only when		 * 
			 * Status Flag will be
			 * 
			 * S -> Submit 
			 * 
			 * */
			if(shippingBillHdrEBean.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.View");
				ControllerUtil.enableViewMode(request);				
			}			
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDetailOnAddPage
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Detail Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Add");		
		String ret = onOkClickForDetail(request,response,actn);
		return ret;
		
	}

	/*********************************************************************
	*
	* Method Name:			onOkClickForDetailOnEditPage
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Edit");		
		String ret = onOkClickForDetail(request,response,actn);
		return ret;
		
	}

	/*********************************************************************
	*
	* Method Name:			onOkClickForDetail
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForDetailOnAddPage() and onOkClickForDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
		
	private String onOkClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		selectedShippingBillDetailEBean = ((ShippingBillAction) actn).getSelectedShippingBillDetailEBean();
		
		ControllerUtil.multiEntryAddEdit(actn,selectedShippingBillDetailEBean,"detail_grid_id",request,
				ShippingBillDetailEBean.class.getName(),null,null,null);// M.E.
						
		((ShippingBillAction) actn).setSelectedShippingBillDetailEBean(null);
		
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.			
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Shipping Bill.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((ShippingBillAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* ***************************************
			 * Date Field Validation Starts 
			 * *************************************** */
			
			/* 'SB Date' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSb_date(),"SB Date","MD$LCD",null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.sb_date_s",chkFldErrMsg);
				found = true;
			}		
			/* 'SB Date' Field validation Ends */	
			
			/* ***************************************
			 * Date Field Validation Ends 
			 * *************************************** */
			
			
			/* 'Site ID' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSite_id(),"Site ID","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.site_id",chkFldErrMsg);
				found = true;
			}
			/* 'Site ID' Field validation Ends */

						
			/* 'Port Of Origin' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSite_id(),"Port Of Origin","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.port_of_origin",chkFldErrMsg);
				found = true;
			}
			/* 'Port Of Origin' Field validation Ends */
			
			/* 'IEC' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSite_id(),"IEC","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.iec",chkFldErrMsg);
				found = true;
			}
			/* 'IEC' Field validation Ends */
			
			/* 'Exporter Name' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSite_id(),"Exporter Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.exporter_name",chkFldErrMsg);
				found = true;
			}
			/* 'Exporter Name' Field validation Ends */
			
			/* 'Address 1' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSite_id(),"Address 1","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.address1",chkFldErrMsg);
				found = true;
			}
			/* 'Address 1' Field validation Ends */

			/* ***************************
			 * NUMERIC VALIDATION STRATS 
			 * ****************************/
			
			/* 'SB No' Field validation Starts */							
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSb_no(),"SB No","MPI#7");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.sb_no",chkFldErrMsg);
				found = true;
			}			
			/* 'SB No' Field validation Ends */		
			
			/* ***************************
			 * NUMERIC VALIDATION ENDS 
			 * ****************************/
			
			/* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
			
			/* 'Total FOB Value' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTotal_fob_value(),"Total FOB Value","MPF#14,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.total_fob_value",chkFldErrMsg);
				found = true;
			}			
			/* 'Total FOB Value' Field validation Ends */
			
			/* ***********************************
			 * Decimal Field Validation Ends 
			 * *********************************** */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			/* ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
			
			/* ***************************************
			 * NON-Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* ***************************
			 * NUMERIC VALIDATION STRATS 
			 * ****************************/
			
			/* 'Total No. Of Packages' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTotal_no_of_pkgs(),"Total No. Of Packages","PI#8");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.total_no_of_pkgs",chkFldErrMsg);
				found = true;
			}
			/* 'Total No. Of Packages' Field validation Ends */			
			
			/* ***************************
			 * NUMERIC VALIDATION ENDS 
			 * ****************************/
			
			/* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
			
			/* 'Gross Quantity' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGross_quantity(),"Gross Quantity","PF#16,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gross_quantity",chkFldErrMsg);
				found = true;
			}
			/* 'Gross Quantity' Field validation Ends */
			
			/* ***********************************
			 * Decimal Field Validation Ends 
			 * *********************************** */			
			
			/* ***************************************
			 * NON-Mandatory Field Validation Ends 
			 * *************************************** */
		}
		if (found)
		{				
			String[] gridIds={"detail_grid_id"};
			String[] ebeanClassName={ShippingBillDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Edit");		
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
	* Method Name:			validateDetailForAddEdit
	* Date of Creation:		17-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Detail Tab of Shipping Bill.  
	*
	********************************************************************/
	
	private Object validateDetailForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
				
		if (actn != null)
		{			
			selectedShippingBillDetailEBean = ((ShippingBillAction) actn).getSelectedShippingBillDetailEBean();
		}

		if (selectedShippingBillDetailEBean != null) 
		{
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'ITC HS' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(selectedShippingBillDetailEBean.getItc_hs(),"ITC HS","M");
			if (chkFldErrMsg != null) {				
				addFieldError("selectedShippingBillDetailEBean.itc_hs",chkFldErrMsg);
				found = true;
			}			
			/* 'ITC HS' Field validation Ends */
			
			/* 'Item Description' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(selectedShippingBillDetailEBean.getItem_description(),"Item Description","M");
			if (chkFldErrMsg != null) {				
				addFieldError("selectedShippingBillDetailEBean.item_description",chkFldErrMsg);
				found = true;
			}
			/* 'Item Description' Field validation Ends */
			
			/* 'Unit Of Measurement' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(selectedShippingBillDetailEBean.getUnit_of_measurement(),"Unit Of Measurement","M");
			if (chkFldErrMsg != null) {				
				addFieldError("selectedShippingBillDetailEBean.unit_of_measurement",chkFldErrMsg);
				found = true;
			}
			/* 'Unit Of Measurement' Field validation Ends */
			
			
			/* ***************************
			 * NUMERIC VALIDATION STRATS 
			 * ****************************/
			
			/* 'Invoice Serial No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(selectedShippingBillDetailEBean.getInvoice_serial_number(),"Invoice Serial No","MPI#2");
			if (chkFldErrMsg != null) {				
				addFieldError("selectedShippingBillDetailEBean.invoice_serial_number",chkFldErrMsg);
				found = true;
			}			
			/* 'Invoice Serial No' Field validation Ends */		
			
			/* 'Item No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(selectedShippingBillDetailEBean.getItem_no(),"Item No","MPI#4");
			if (chkFldErrMsg != null) {				
				addFieldError("selectedShippingBillDetailEBean.item_no",chkFldErrMsg);
				found = true;
			}			
			/* 'Item No' Field validation Ends */		
			
			/* ***************************
			 * NUMERIC VALIDATION ENDS 
			 * ****************************/
			
			/* ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ */
			
			/* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
			
			/* 'Quantity' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(selectedShippingBillDetailEBean.getQuantity(),"Quantity","MPF#16,3");
			if (chkFldErrMsg != null) {				
				addFieldError("selectedShippingBillDetailEBean.quantity",chkFldErrMsg);
				found = true;
			}
			/* 'Quantity' Field validation Ends */
			
			
			/* 'FOB Value' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(selectedShippingBillDetailEBean.getFob_value(),"FOB Value","MPF#16,3");
			if (chkFldErrMsg != null) {				
				addFieldError("selectedShippingBillDetailEBean.fob_value",chkFldErrMsg);
				found = true;
			}
			/* 'FOB Value' Field validation Ends */
			
			/* ***********************************
			 * Decimal Field Validation Ends 
			 * *********************************** */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		}	
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found) 
		{		
			String[] gridIds={"detail_grid_id"};
			String[] ebeanClassName={ShippingBillDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Edit");		
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else 
		{
			return null;
		}//End of If-Else Block.
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		
		String[] pkValArry = strPKs.split(",");
		
		Object ret = objLocalRemote.delete(pkValArry);
			
		if (((String[])ret)[0].equals("success"))
		{				
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Shipping Bill Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Shipping Bill");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
		}		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForDetailOnAddPage
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab on Add Page
	*
	********************************************************************/
		
	public String onGridDeleteClickForDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Add");		
		
		return onGridDeleteClickForDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForDetailOnEditPage
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab on Edit Page
	*
	********************************************************************/
		
	public String onGridDeleteClickForDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Edit");		
		
		return onGridDeleteClickForDetail(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForDetail
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String onGridDeleteClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ShippingBillDetailEBean.class, "detail_grid_id", "bean", request);//M.E.
		
		String strPKs = (String) request.getParameter("pk");
		
		String[] pkValArry = strPKs.split(",");
		
		Object ret = null;
		
		if(pkValArry.length > 1)
		{				
			ret = objLocalRemote.delete(pkValArry);
		}

		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);			
		}
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}// End of Method	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			
		String sbNo =  ControllerUtil.getFieldValueFrmFilteredSearch("sb_no",request);
		String sbDate_s =  ControllerUtil.getFieldValueFrmFilteredSearch("sb_date_s",request);
		String grossQty =  ControllerUtil.getFieldValueFrmFilteredSearch("gross_quantity",request);
		String unitOfQtyDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("unitOfQuantityDesc",request);
		String totalFOBValue =  ControllerUtil.getFieldValueFrmFilteredSearch("total_fob_value",request);		
		String exporterName =  ControllerUtil.getFieldValueFrmFilteredSearch("exporter_name",request);
		String statusFlagDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("statusFlagDesc",request);		
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				sbNo,
				sbDate_s,
				grossQty,
				unitOfQtyDesc,
				totalFOBValue,
				exporterName,
				statusFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ShippingBillHdrEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, "Port Operation.Application.Shipping Bill.Show");		
		
		return "show"; // Forward name
	}// End of Method.
	
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		30-AUG-2012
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
	* Date of Creation:		30-AUG-2012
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
			bean = ((ShippingBillAction) actn).getBean();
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
			ControllerUtil.setPageSuccessMessage(request,"XML uploaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((ShippingBillAction) actn).setBean(null);
		
		return show(request,response,actn);
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		24-MAY-2012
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
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('CHPOE05')}");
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
	
	/*********************************************************************
	*
	* Method Name:			generateReport
	* Date of Creation:		31-JAN-2014
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report from Show Page.
	*
	********************************************************************/
	
	public String generateReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String pkArry[] = request.getParameter("pk").split(",");
		bean = new ShippingBillHdrEBean();
		bean.setChpoe05_document_number(pkArry[0]);
		bean.setChpoe05_ammend_number(pkArry[1]);
		return "reportFrmShowPage";
	}
}// End of Action Class.
