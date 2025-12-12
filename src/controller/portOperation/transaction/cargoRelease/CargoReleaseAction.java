package controller.portOperation.transaction.cargoRelease;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.cargoAdmission.UomVw130EBean;
import model.portOperation.transaction.cargoRelease.CargoReleaseEBean;
import model.portOperation.transaction.cargoRelease.CargoReleaseIgmVw152EBean;
import model.portOperation.transaction.cargoRelease.CargoReleaseVw155EBean;
import model.portOperation.transaction.cargoRelease.ICargoReleaseSBeanGeneric;
import model.portOperation.transaction.cargoRelease.SbShutoutVw153EBean;
import model.portOperation.transaction.cargoRelease.StoreordCargoReleaseVw154EBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CargoReleaseAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Cargo Release.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Release.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Release.Show";

	ICargoReleaseSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> ietFlagDesc;
	private ArrayList<CntCombo> shipmentReleaseFlagDesc;
	
	private CargoReleaseEBean bean;
	
	public ArrayList<CntCombo> getIetFlagDesc() {
		return ietFlagDesc;
	}
	public void setIetFlagDesc(ArrayList<CntCombo> ietFlagDesc) {
		this.ietFlagDesc = ietFlagDesc;
	}
	public ArrayList<CntCombo> getShipmentReleaseFlagDesc() {
		return shipmentReleaseFlagDesc;
	}
	public void setShipmentReleaseFlagDesc(
			ArrayList<CntCombo> shipmentReleaseFlagDesc) {
		this.shipmentReleaseFlagDesc = shipmentReleaseFlagDesc;
	}
	public CargoReleaseEBean getBean() {
		return bean;
	}
	public void setBean(CargoReleaseEBean bean) {
		this.bean = bean;
	}
	public CargoReleaseAction() {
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
			ietFlagDesc.add(new CntCombo("T", "Transhipment"));
			
			shipmentReleaseFlagDesc = new ArrayList<CntCombo>();
			
			shipmentReleaseFlagDesc.add(new CntCombo("N", "No"));		// modified on 17.12.2012
			shipmentReleaseFlagDesc.add(new CntCombo("Y", "Yes"));
			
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
		
		private ICargoReleaseSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("CargoReleaseSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (ICargoReleaseSBeanGeneric) obj;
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
				bean = ((CargoReleaseAction) actn).getBean();
				
			}
			
			ControllerUtil.setAuditInfo(request, bean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
			
			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				String id = ((String[])ret)[1];
				ControllerUtil.setPageSuccessMessage(request,
						"Cargo Release Added Successfully -  <b><font color='navy'>"+id+"</font></b>");
			} else {
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);	
				ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
			}
			
			((CargoReleaseAction) actn).setBean(null);
			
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
				ControllerUtil.setShowPageGridData(request,null,ret,CargoReleaseEBean.class.getName());
			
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
					
			CargoReleaseEBean ret = (CargoReleaseEBean) objLocalRemote.getByPK(strPK);
			
			if (actn != null)
			{
				((CargoReleaseAction) actn).setBean(ret);			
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
				bean = ((CargoReleaseAction) actn).getBean();
			}
			
			CargoReleaseEBean oldBean = (CargoReleaseEBean) objLocalRemote.getByPK(bean.getRelease_id());
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
			
			Object ret = objLocalRemote.edit(bean);
			
			if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"Cargo Release Modified Successfully");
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
		* Method Name:			lookupSb
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Location lookup table.
		*
		********************************************************************/
		
		public String lookupSb(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupSb(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, SbShutoutVw153EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupStoreOrder
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Location lookup table.
		*
		********************************************************************/
		
		public String lookupStoreOrder(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupStoreOrder(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, StoreordCargoReleaseVw154EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupIgm
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupIgm(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			String params=request.getParameter("paramLists");
			@SuppressWarnings("rawtypes")
			//ArrayList ret = (ArrayList) objLocalRemote.lookupIgm(null);
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupIgm(params);
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, CargoReleaseIgmVw152EBean.class.getName());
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
				bean = ((CargoReleaseAction) actn).getBean();
			}

			if (bean != null) 
			{
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRelease_date_s(),"Release Date","MD",null, null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.release_date_s",chkFldErrMsg);
					found = true;
				}
				
		/////////// Release Date should be Less than System Date : Starts ///////////
			//Commented by Nivedita as instructed by Subhabrata da
				/*	if(bean.getRelease_date() != null)
				{
					Date admissionDate=bean.getRelease_date();
					Date newDate=new Date();
					int diff=newDate.compareTo(admissionDate);
						if(diff>0)
						{
							addFieldError("bean.release_date_s","Release Date should be Less than System Date");
							found = true;	
						}
				}*/
			//Commented by Nivedita as instructed by Subhabrata da
		/////////// Release Date should be Less than System Date : Ends ///////////
									
				chkFldErrMsg = ValidateUtil.chkFld(bean.getStore_order_id(),"Store Order","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.store_order_id",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getI_e_t_flag(),"IET Flag ","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.i_e_t_flag",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA/EA No ","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.ia_ea_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_date_s(),"IA/EA Date ","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.ia_ea_date_s",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getItem_no(),"Item No ","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.item_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_cd(),"Cargo Description","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.cargoDesc",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity(),"Admission Quantity","MPF#14,3");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.quantity",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getUom(),"UOM","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.uomDesc",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getShipment_release_flg(),"Shipment Release Flag","M"); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.shipment_release_flg",chkFldErrMsg);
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
			
			String releaseId =  ControllerUtil.getFieldValueFrmFilteredSearch("release_id",request);
			String releaseDate =  ControllerUtil.getFieldValueFrmFilteredSearch("release_date",request);
			String storeOrderId =  ControllerUtil.getFieldValueFrmFilteredSearch("store_order_id",request);
//			String ietFlag =  ControllerUtil.getFieldValueFrmFilteredSearch("i_e_t_flag",request);
			String iaEaNo =  ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no",request);		
			String iaEaDt =  ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_date",request);
			String itemNo =  ControllerUtil.getFieldValueFrmFilteredSearch("item_no",request);
			String cargo =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo",request);
			String quantity =  ControllerUtil.getFieldValueFrmFilteredSearch("quantity",request);
			String uom =  ControllerUtil.getFieldValueFrmFilteredSearch("uom_desc",request);
//			String shipmentReleaseFlag =  ControllerUtil.getFieldValueFrmFilteredSearch("shipment_release_flg",request);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

			String[] obArry = {
					releaseId,
					releaseDate,
					storeOrderId,
//					ietFlag,
					iaEaNo,
					iaEaDt,
					itemNo,
					cargo,
					quantity,
					uom,
//					shipmentReleaseFlag,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,CargoReleaseVw155EBean.class.getName());
			}
			
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			
			return "show"; // Forward name
		}
		
		
		
		
	}// End of Action Class.


