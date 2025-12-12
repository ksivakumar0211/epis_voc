package controller.portOperation.transaction.storageOrder;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.storageOrder.AssessDemurrageVw129;
import model.portOperation.transaction.storageOrder.CalinvVcnVw121EBean;
import model.portOperation.transaction.storageOrder.GatePassVw125EBean;
import model.portOperation.transaction.storageOrder.IStorageOrderSBeanGeneric;
import model.portOperation.transaction.storageOrder.IaEaVw123EBean;
import model.portOperation.transaction.storageOrder.Logsheet124EBean;
import model.portOperation.transaction.storageOrder.Party1Vw122EBean;
import model.portOperation.transaction.storageOrder.StorageOrderEBean;
import model.portOperation.transaction.storageOrder.StoreOrderAllotmentVwEBean;
import model.portOperation.transaction.storageOrder.StoreOrderVw135EBean;
import model.portOperation.transaction.storageOrder.UnclaimedVw170EBean;
import model.portOperation.transaction.storageOrder.UomVw127EBean;


import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class StorageOrderAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Storage Order.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Storage Order.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Storage Order.Show";

	IStorageOrderSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> ietFlagDesc;
	private ArrayList<CntCombo> orderTypeDesc;
	
	private StorageOrderEBean bean;
	
	public StorageOrderAction() {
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
			
			ietFlagDesc = new ArrayList<CntCombo>();
			
			ietFlagDesc.add(new CntCombo("I", "Import"));
			ietFlagDesc.add(new CntCombo("E", "Export")); 
			ietFlagDesc.add(new CntCombo("T", "Transshipment")); 
			
			orderTypeDesc = new ArrayList<CntCombo>();
			
			orderTypeDesc.add(new CntCombo("D", "Direct Delivery/Shipment"));
			orderTypeDesc.add(new CntCombo("R", "Rental Plot"));
			orderTypeDesc.add(new CntCombo("S", "Transit Area"));
			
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
		
		private IStorageOrderSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("StorageOrderSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (IStorageOrderSBeanGeneric) obj;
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
				bean = ((StorageOrderAction) actn).getBean();
				
			}
			
			ControllerUtil.setAuditInfo(request, bean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
			
			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				String id = ((String[])ret)[1];
				ControllerUtil.setPageSuccessMessage(request,
						"Storage Order Added Successfully -  <b><font color='navy'>"+id+"</font></b>");
			} else {
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);	
				ControllerUtil.setPageErrorMessage(request, ""
						+ ((Object[]) ret)[1]);	
			}
			
			((StorageOrderAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
			
			showForAdd(request, response);
			
			return "add"; // Forward name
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
				ControllerUtil.setShowPageGridData(request,null,ret,StorageOrderEBean.class.getName());
			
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
					
			StorageOrderEBean ret = (StorageOrderEBean) objLocalRemote.getByPK(strPK);
			
			if (actn != null)
			{
				((StorageOrderAction) actn).setBean(ret);			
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
				bean = ((StorageOrderAction) actn).getBean();
			}
			
			StorageOrderEBean oldBean = (StorageOrderEBean) objLocalRemote.getByPK(bean.getStore_order_id());
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
			
			Object ret = objLocalRemote.edit(bean);
			
			if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"Storage Order Modified Successfully");
			}
			else
			{		
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);
				ControllerUtil.setPageErrorMessage(request, ""
						+ ((Object[]) ret)[1]);
			}
			
			return show(request, response, actn);
		}
		
		
		/*********************************************************************
		*
		* Method Name:			lookupVCN
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Location lookup table.
		*
		********************************************************************/
		
		public String lookupVCN(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupVCN(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, CalinvVcnVw121EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupParty
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Location lookup table.
		*
		********************************************************************/
		
		public String lookupParty(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupParty(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, Party1Vw122EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupIaEaNo
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupIaEaNo(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			String params=request.getParameter("paramLists");
			@SuppressWarnings("rawtypes")
//			ArrayList ret = (ArrayList) objLocalRemote.lookupIaEaNo(null);
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupIaEaNo(params);
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, IaEaVw123EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupLogSheet
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupLogSheet(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupLogSheet(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, Logsheet124EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupGatePass
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupGatePass(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupGatePass(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, GatePassVw125EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		
		/*********************************************************************
		*
		* Method Name:			lookupUom
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupUom(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupUom(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, UomVw127EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupDemurrageInvoiceReference
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupDemurrageInvoiceReference(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupDemurrageInvoiceReference(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, AssessDemurrageVw129.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupForUnclaimed
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupForUnclaimed(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupForUnclaimed(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, UnclaimedVw170EBean.class.getName());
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
		
		private Object validateAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName)
		{
			// TODO Auto-generated method stub
			
			boolean found = false;
			String chkFldErrMsg = null;
			if (actn != null)
			{
				bean = ((StorageOrderAction) actn).getBean();
			}

			if (bean != null) 
			{
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getStore_order_date(),"IA/EA Date","MD",null,null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.store_order_date_s",chkFldErrMsg);
					found = true;
				}
		/////////// Store Order Date should be Less than or Equal to System Date : Starts ///////////
				if(bean.getStore_order_date_s().trim().length() > 0)
				{
					Date storeOrderDate=bean.getStore_order_date();
					Date newDate=new Date();
					int diff=storeOrderDate.compareTo(newDate);
						if(diff>0)
						{
							addFieldError("bean.store_order_date_s","Store Order Date should be Less than or Equal to System Date");
							found = true;	
						}
				}
	 /////////// Store Order Date should be Less than or Equal to System Date : Ends ///////////
					
				chkFldErrMsg = ValidateUtil.chkFld(bean.getVcn(),"VCN","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.vcn",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getAgentNm(),"Agent","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.agentNm",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getI_e_t_flag(),"IET Flag","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.i_e_t_flag",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA/EA No","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.ia_ea_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getOrder_type(),"Order Type","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.order_type",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_desc(),"Cargo Description","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.cargo_desc",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getCargoTypeDesc(),"Cargo Type Description","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.cargoTypeDesc",chkFldErrMsg);
					found = true;
				}
				
		if(!bean.getOrder_type().equals("D"))
		{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getAlloc_from_date_s(),"Allocation From Date","MD",null,null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.alloc_from_date_s",chkFldErrMsg);
					found = true;
				}
				if(bean.getAlloc_to_date() != null && bean.getAlloc_from_date() != null)
				{
					if (bean.getAlloc_to_date().compareTo(bean.getAlloc_from_date())<=0) 
					{
						addFieldError("bean.alloc_to_date_s","Allocation To date should be greater than Allocation From date.");
						found = true;
					}
				}
				
				/**(Started)Edited By:       Nivedita Sadhu
				* Date of Edition: 24-SEPTEMBER-2012
				* As Instructed By: Suman Ranjan Guha
				* Description :     The following fields are non mandatory on condition*/
				
	/*			chkFldErrMsg = ValidateUtil.chkFld(bean.getWeight_demurrage(),"Weight Demurrage","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.weight_demurrage",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getUom_demurrage(),"UOM Demurrage","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.uom_demurrage",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getInvoice_no(),"Invoice No","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.invoice_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getInvoice_dt(),"Invoice No","MD",null,null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.invoice_dt_s",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_no(),"Reference No","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.reference_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getReference_dt(),"Reference Date","MD",null,null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.reference_dt_s",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getType_of_invoice(),"Type of Invoice","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.type_of_invoice",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getWarehouse_type(),"Warehouse Type","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.warehouseTypeDesc",chkFldErrMsg);
					found = true;
				}*/
				
				/**(Ended)Edited By:       Nivedita Sadhu
				* Date of Edition: 24-SEPTEMBER-2012
				* As Instructed By: Suman Ranjan Guha
				* Description :     The following fields are non mandatory on condition*/
				
		}
				if (bean.getUom() == null || bean.getUom().equals("") || bean.getUom().trim().length() <= 0)
				{
					addFieldError("bean.uomDesc","UOM is required.");
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity(),"Admission Quantity","MPF#14,3");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.quantity",chkFldErrMsg);
					found = true;
				}
				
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
		
			String vcn= request.getParameter("vcn_rs");
			String storeOrderDt_s= request.getParameter("store_order_date_rs");
			String agentNm= request.getParameter("party_cd_rs");
			String iaEaNo= request.getParameter("ia_ea_no_rs");
			String itemNo= request.getParameter("item_no_rs");
			String orderType= request.getParameter("order_type_rs");
			String cargoDesc= request.getParameter("cargo_desc_rs");
			String quantity= request.getParameter("quantity_rs");
			String uom= request.getParameter("uom_rs");
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
			
			String[] obArry = {
					vcn,
					storeOrderDt_s,
					agentNm,
					iaEaNo,
					itemNo,
					orderType,
					cargoDesc,
					quantity,
					uom,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
			
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,StoreOrderVw135EBean.class.getName());
			}
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return "show"; // Forward name

		}
		public ArrayList<CntCombo> getIetFlagDesc() {
			return ietFlagDesc;
		}
		public void setIetFlagDesc(ArrayList<CntCombo> ietFlagDesc) {
			this.ietFlagDesc = ietFlagDesc;
		}
		public ArrayList<CntCombo> getOrderTypeDesc() {
			return orderTypeDesc;
		}
		public void setOrderTypeDesc(ArrayList<CntCombo> orderTypeDesc) {
			this.orderTypeDesc = orderTypeDesc;
		}
		public StorageOrderEBean getBean() {
			return bean;
		}
		public void setBean(StorageOrderEBean bean) {
			this.bean = bean;
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupAllotmentOrder
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupAllotmentOrder(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			String params=request.getParameter("paramLists");
			@SuppressWarnings("rawtypes")
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAllotmentOrder(params);
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, StoreOrderAllotmentVwEBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			openReport
		* Date of Creation:		13-December-2012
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
}// End of Action Class.


