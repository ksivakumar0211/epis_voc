package controller.portOperation.transaction.cargoAdmission;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.cargoAdmission.CargoAdmissionEBean;
import model.portOperation.transaction.cargoAdmission.CargoAdmissionVwEBean;
import model.portOperation.transaction.cargoAdmission.ChpoeSbPcsVwEBean;
import model.portOperation.transaction.cargoAdmission.ICargoAdmissionSBeanGeneric;
import model.portOperation.transaction.cargoAdmission.IaEaVw131EBean;
import model.portOperation.transaction.cargoAdmission.PackageTypeVw132EBean;
import model.portOperation.transaction.cargoAdmission.StorePositionVw133EBean;
import model.portOperation.transaction.cargoAdmission.UomVw130EBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CargoAdmissionAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Cargo Admission.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Admission.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Admission.Show";

	ICargoAdmissionSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> activityFlagDesc;
	private ArrayList<CntCombo> closureFlagDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	
	private CargoAdmissionEBean bean;
	
	public CargoAdmissionAction() {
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
			
			activityFlagDesc = new ArrayList<CntCombo>();
			closureFlagDesc = new ArrayList<CntCombo>();
			statusFlagDesc = new ArrayList<CntCombo>();
			statusFlagDesc.add(new CntCombo("S", "Submit"));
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
		
		private ICargoAdmissionSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("CargoAdmissionSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (ICargoAdmissionSBeanGeneric) obj;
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
				bean = ((CargoAdmissionAction) actn).getBean();
				
			}
			
			ControllerUtil.setAuditInfo(request, bean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
			
			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				String id = ((String[])ret)[1];
				ControllerUtil.setPageSuccessMessage(request,
						"Cargo Admission Added Successfully -  <b><font color='navy'>"+id+"</font></b>");
			} else {
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);	
				ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
			}
			
			((CargoAdmissionAction) actn).setBean(null);
			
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
				ControllerUtil.setShowPageGridData(request,null,ret,CargoAdmissionEBean.class.getName());
			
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
					
			CargoAdmissionEBean ret = (CargoAdmissionEBean) objLocalRemote.getByPK(strPK);
			
			if (actn != null)
			{
				((CargoAdmissionAction) actn).setBean(ret);			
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
				bean = ((CargoAdmissionAction) actn).getBean();
			}
			
			CargoAdmissionEBean oldBean = (CargoAdmissionEBean) objLocalRemote.getByPK(bean.getCargo_admision_doc_no());
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
			
			Object ret = objLocalRemote.edit(bean);
			
			if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"Cargo Admission Modified Successfully");
			}
			else
			{		
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);
				ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
			}
			
			return show(request, response, actn);
		}
		
		
		/*********************************************************************
		*
		* Method Name:			lookupEA
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Location lookup table.
		*
		********************************************************************/
		
		public String lookupEA(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupEA(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, IaEaVw131EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupPackage
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Location lookup table.
		*
		********************************************************************/
		
		public String lookupPackage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupPackage(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, PackageTypeVw132EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupPosition
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupPosition(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupPosition(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, StorePositionVw133EBean.class.getName());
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
					ControllerUtil.setLookupResult(request, response, ret, UomVw130EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupSb
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupSb(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupSb(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, ChpoeSbPcsVwEBean.class.getName());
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
				bean = ((CargoAdmissionAction) actn).getBean();
			}

			if (bean != null) 
			{
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getEa_appl_no(),"EA Application No","M");
				if (chkFldErrMsg != null) 
				{
					addFieldError("bean.ea_appl_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getEa_date_s(),"EA Date","MD",null, null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.ea_date_s",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getAdmission_date_s(),"Admission Date","MD",null, null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.admission_date_s",chkFldErrMsg);
					found = true;
				}
				
		/////////// Admission Date should be Greater than System Date : Starts ///////////
				if(bean.getAdmission_date() != null)
				{
					Date admissionDate=bean.getAdmission_date();
					Date newDate=new Date();
					int diff=newDate.compareTo(admissionDate);
						if(diff>0)
						{
							addFieldError("bean.admission_date_s","Admission Date should be Greater than System Date");
							found = true;	
						}
				}
	   /////////// Admission Date should be Greater than System Date : Ends ///////////
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getItem_no(),"Item No","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.item_no",chkFldErrMsg);
					found = true;
				}
							
				chkFldErrMsg = ValidateUtil.chkFld(bean.getAdmission_qty(),"Admission Quantity","MPF#14,5");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.admission_qty",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getUom(),"UOM","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.uomDesc",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getPackage_cd(),"Package","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.packageDesc",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSb_no(),"SB No","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.sb_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSb_dt_s(),"Admission Date","MD",null, null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.sb_dt_s",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getCargoDesc(),"Cargo Description","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.cargoDesc",chkFldErrMsg);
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
		
			String eaApplNo =  ControllerUtil.getFieldValueFrmFilteredSearch("ea_appl_no",request);
			String eaDate =  ControllerUtil.getFieldValueFrmFilteredSearch("ea_date",request);
			String admissionQty =  ControllerUtil.getFieldValueFrmFilteredSearch("admission_qty",request);
			String admissionDate =  ControllerUtil.getFieldValueFrmFilteredSearch("admission_date",request);
			String uom =  ControllerUtil.getFieldValueFrmFilteredSearch("uom",request);		
			String uomDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("uom_desc",request);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

			String[] obArry = {
					eaApplNo,
					eaDate,
					admissionQty,
					admissionDate,
					uom,
					uomDesc,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,CargoAdmissionVwEBean.class.getName());
			}
			
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			
			return "show"; // Forward name
		}
		
		public ArrayList<CntCombo> getActivityFlagDesc() {
			return activityFlagDesc;
		}
		public void setActivityFlagDesc(ArrayList<CntCombo> activityFlagDesc) {
			this.activityFlagDesc = activityFlagDesc;
		}
		public ArrayList<CntCombo> getClosureFlagDesc() {
			return closureFlagDesc;
		}
		public void setClosureFlagDesc(ArrayList<CntCombo> closureFlagDesc) {
			this.closureFlagDesc = closureFlagDesc;
		}
		public ArrayList<CntCombo> getStatusFlagDesc() {
			return statusFlagDesc;
		}
		public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
			this.statusFlagDesc = statusFlagDesc;
		}
		public CargoAdmissionEBean getBean() {
			return bean;
		}
		public void setBean(CargoAdmissionEBean bean) {
			this.bean = bean;
		}
		
		
	}// End of Action Class.


