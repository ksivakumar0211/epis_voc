/*********************************************************************
*
* File  Name:				SelectionOfCargoForBillingAction.java 
* Date of Creation:		    09-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Selection Of Cargo For Billing Page's request 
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


package controller.portOperation.transaction.selectionOfCargoForBilling;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.selectionOfCargoForBilling.ISelectionOfCargoForBillingSBeanGeneric;
import model.portOperation.transaction.selectionOfCargoForBilling.SelectionOfCargoForBillingCargoViewEBean;
import model.portOperation.transaction.selectionOfCargoForBilling.SelectionOfCargoForBillingDCViewEBean;
import model.portOperation.transaction.selectionOfCargoForBilling.SelectionOfCargoForBillingEBean;
import model.portOperation.transaction.selectionOfCargoForBilling.SelectionOfCargoForBillingLogSheetViewEBean;
import model.portOperation.transaction.selectionOfCargoForBilling.SelectionOfCargoForBillingShowViewEBean;
import model.portOperation.transaction.selectionOfCargoForBilling.SelectionOfCargoForBillingStoreOrderViewEBean;
import model.portOperation.transaction.selectionOfCargoForBilling.SelectionOfCargoForBillingUOMViewEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class SelectionOfCargoForBillingAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	ISelectionOfCargoForBillingSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> ietFlagDesc,foreignCostalFlagDesc,wharfageDemurrageChargeDesc,wharfageExemptionFlagDesc;
	private SelectionOfCargoForBillingEBean bean;

	public SelectionOfCargoForBillingAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		09-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		ietFlagDesc = new ArrayList<CntCombo>();
		foreignCostalFlagDesc = new ArrayList<CntCombo>(); 
		wharfageDemurrageChargeDesc = new ArrayList<CntCombo>();
		wharfageExemptionFlagDesc = new ArrayList<CntCombo>();
		
		ietFlagDesc.add(new CntCombo("I", "Import"));
		ietFlagDesc.add(new CntCombo("E", "Export"));
		ietFlagDesc.add(new CntCombo("T", "Transhipment"));
		
		foreignCostalFlagDesc.add(new CntCombo("F", "Foreign"));
		foreignCostalFlagDesc.add(new CntCombo("C", "Costal"));
		
		wharfageDemurrageChargeDesc.add(new CntCombo("W", "Wharfage"));
		wharfageDemurrageChargeDesc.add(new CntCombo("D", "Demurrage"));
		wharfageDemurrageChargeDesc.add(new CntCombo("B", "Both"));
		
		wharfageExemptionFlagDesc.add(new CntCombo("Y", "Yes"));
		wharfageExemptionFlagDesc.add(new CntCombo("N", "No"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		09-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ISelectionOfCargoForBillingSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISelectionOfCargoForBillingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SelectionOfCargoForBillingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISelectionOfCargoForBillingSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Selection Of Cargo For Port Billing.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((SelectionOfCargoForBillingAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		/* Set the Selected Zone ID - Start */

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		
		/* Set the Selected Zone ID - End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Selection Of Cargo For Billing Added Successfully - "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((SelectionOfCargoForBillingAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Selection Of Cargo For Port Billing.Add");		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}

	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		09-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//				
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,SelectionOfCargoForBillingShowViewEBean.class.getName());
//		}

		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Selection Of Cargo For Port Billing.Show");
		return "show"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		SelectionOfCargoForBillingEBean ret = (SelectionOfCargoForBillingEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((SelectionOfCargoForBillingAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Selection Of Cargo For Port Billing.Edit");
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		09-JUL-2012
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
			bean = ((SelectionOfCargoForBillingAction) actn).getBean();
		}
		
		SelectionOfCargoForBillingEBean oldBean = (SelectionOfCargoForBillingEBean) objLocalRemote.getByPK(bean.getAssess_doc_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Selection Of Cargo For Billing Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return filteredShow(request, response, actn);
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
			
		String ietFlag =  ControllerUtil.getFieldValueFrmFilteredSearch("i_e_t_flag",request);
		String logSheetID =  ControllerUtil.getFieldValueFrmFilteredSearch("logsheet_id",request);
		String logSheetSrlNo =  ControllerUtil.getFieldValueFrmFilteredSearch("logsheet_srlno",request);
		String dockChallanNo =  ControllerUtil.getFieldValueFrmFilteredSearch("dock_challanno",request);
		String storeOrderID =  ControllerUtil.getFieldValueFrmFilteredSearch("store_order_id",request);		
		String cargoCode =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_code",request);
		String foreignCostal =  ControllerUtil.getFieldValueFrmFilteredSearch("foreign_costal",request);		
		String fobCIFValue =  ControllerUtil.getFieldValueFrmFilteredSearch("fob_cif_value",request);		
		String weightQty =  ControllerUtil.getFieldValueFrmFilteredSearch("weight_qty",request);
		String uom =  ControllerUtil.getFieldValueFrmFilteredSearch("uom",request);		
		String wharfageDemurrageCharge =  ControllerUtil.getFieldValueFrmFilteredSearch("wharfage_demurrage_charge",request);
		String fromDate =  ControllerUtil.getFieldValueFrmFilteredSearch("from_date",request);
		String toDate =  ControllerUtil.getFieldValueFrmFilteredSearch("to_date",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				ietFlag,
				logSheetID,
				logSheetSrlNo,
				dockChallanNo,
				storeOrderID,
				cargoCode,
				foreignCostal,
				fobCIFValue,
				weightQty,
				uom,
				wharfageDemurrageCharge,
				fromDate,
				toDate,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,SelectionOfCargoForBillingShowViewEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Selection Of Cargo For Port Billing.Show");
		
		return "show"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		09-JUL-2012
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
	* Date of Creation:		12-JUL-2012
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

	public SelectionOfCargoForBillingEBean getBean() {
		return bean;
	}

	public void setBean(SelectionOfCargoForBillingEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getIetFlagDesc() {
		return ietFlagDesc;
	}

	public void setIetFlagDesc(ArrayList<CntCombo> ietFlagDesc) {
		this.ietFlagDesc = ietFlagDesc;
	}

	public ArrayList<CntCombo> getForeignCostalFlagDesc() {
		return foreignCostalFlagDesc;
	}

	public void setForeignCostalFlagDesc(ArrayList<CntCombo> foreignCostalFlagDesc) {
		this.foreignCostalFlagDesc = foreignCostalFlagDesc;
	}

	public ArrayList<CntCombo> getWharfageDemurrageChargeDesc() {
		return wharfageDemurrageChargeDesc;
	}

	public void setWharfageDemurrageChargeDesc(
			ArrayList<CntCombo> wharfageDemurrageChargeDesc) {
		this.wharfageDemurrageChargeDesc = wharfageDemurrageChargeDesc;
	}

	public ArrayList<CntCombo> getWharfageExemptionFlagDesc() {
		return wharfageExemptionFlagDesc;
	}

	public void setWharfageExemptionFlagDesc(
			ArrayList<CntCombo> wharfageExemptionFlagDesc) {
		this.wharfageExemptionFlagDesc = wharfageExemptionFlagDesc;
	}

	/*********************************************************************
	*
	* Method Name:			lookupLogSheet
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Log Sheet table/view.
	*
	********************************************************************/
	
	public String lookupLogSheet(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLogSheetLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, SelectionOfCargoForBillingLogSheetViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDockChallan
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Doc Challan table/view.
	*
	********************************************************************/
	
	public String lookupDockChallan(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateDockChallanLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, SelectionOfCargoForBillingDCViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupStoreOrder
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Store Order table/view.
	*
	********************************************************************/
	
	public String lookupStoreOrder(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateStoreOrderLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, SelectionOfCargoForBillingStoreOrderViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUOM
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM table/view.
	*
	********************************************************************/
	
	public String lookupUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUOMLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, SelectionOfCargoForBillingUOMViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCargo
	* Date of Creation:		11-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM table/view.
	*
	********************************************************************/
	
	public String lookupCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateCargoLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, SelectionOfCargoForBillingCargoViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		12-JUL-2012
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
			bean = ((SelectionOfCargoForBillingAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
						
			/* 'Asses Date' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAssess_date(),"Asses Date","MD",null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.assess_date_s",chkFldErrMsg);
				found = true;
			}			
			/* 'Asses Date' Field validation Ends */
			
			/* 'Log Sheet Srl No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLogsheet_srlno(),"Log Sheet Srl No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.logsheet_srlno",chkFldErrMsg);
				found = true;
			}
			/* 'Log Sheet Srl No' Field validation Ends */

			/* 'Dock Challan No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDock_challanno(),"Dock Challan No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.dock_challanno",chkFldErrMsg);
				found = true;
			}
			/* 'Dock Challan No' Field validation Ends */	
			
			/* 'Store Order ID' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getStore_order_id(),"Store Order ID","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.store_order_id",chkFldErrMsg);
				found = true;
			}			
			/* 'Store Order ID' Field validation Ends */
			
			/* 'UOM' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUom(),"UOM","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.uom",chkFldErrMsg);
				found = true;
			}			
			/* 'UOM' Field validation Ends */
			
			/* 'Cargo' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_code(),"Cargo","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cargo_code",chkFldErrMsg);
				found = true;
			}
			/* 'Cargo' Field validation Ends */
			
			/* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
			
			/* 'Weight Qty' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getWeight_qty(),"Weight Qty","MPF#10,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.weight_qty",chkFldErrMsg);
				found = true;
			}			
			/* 'Weight Qty' Field validation Ends */
			
			
			/* 'FOB/CIF Value' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getFob_cif_value(),"FOB/CIF Value","MPF#10,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.fob_cif_value",chkFldErrMsg);
				found = true;
			}
			/* 'FOB/CIF Value' Field validation Ends */			
			
			
			/* ***********************************
			 * Decimal Field Validation Ends 
			 * *********************************** */
			
			/* Conditional Validation Starts 
			 * Iff Wharfage/Demurrage Charge is either Demurrage or Wharfage and Demurrage both Simultaneously. */
			if(!bean.getWharfage_demurrage_charge().equals("W"))
			{
				/* 'From Date' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getFrom_date(),"From Date","MD",null,null);
				if (chkFldErrMsg != null) {				
					addFieldError("bean.from_date_s",chkFldErrMsg);
					found = true;
				}				
				/* 'From Date' Field validation Ends */
				
				/* 'To Date' Field validation Starts */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getTo_date(),"To Date","MD",null,null);
				if (chkFldErrMsg != null) {				
					addFieldError("bean.to_date_s",chkFldErrMsg);
					found = true;
				}				
				/* 'To Date' Field validation Ends */				
			}
			/* Conditional Validation Ends */
			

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
				ControllerUtil.setPageName(request, "Port Operation.Transaction.Selection Of Cargo For Port Billing.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Transaction.Selection Of Cargo For Port Billing.Edit");		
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
	* Method Name:			showForAdd
	* Date of Creation:		12-JUL-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,SelectionOfCargoForBillingEBean.class.getName());
		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Selection Of Cargo For Port Billing.Add");		

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		12-JUL-2011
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
		
		Object ret = objLocalRemote.delete(strPK);
			
		if (((String[])ret)[0].equals("success"))
		{				
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Selection Of Cargo For Billing Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Selection Of Cargo For Billing");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
		}
		
		return filteredShow(request,response,actn);
	}
}// End of Action Class.
