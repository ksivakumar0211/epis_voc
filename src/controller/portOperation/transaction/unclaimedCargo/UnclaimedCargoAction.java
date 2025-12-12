package controller.portOperation.transaction.unclaimedCargo;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.rentRequisition.CalinvVcnVW183EBean;
import model.portOperation.transaction.unclaimedCargo.IUnclaimedCargoSBeanGeneric;
import model.portOperation.transaction.unclaimedCargo.Party1VW168EBean;
import model.portOperation.transaction.unclaimedCargo.UnclaimedCargoEBean;
import model.portOperation.transaction.unclaimedCargo.UnclaimedDcVW166EBean;
import model.portOperation.transaction.unclaimedCargo.UnclaimedIaEaVW164EBean;
import model.portOperation.transaction.unclaimedCargo.UnclaimedLogVW165EBean;
import model.portOperation.transaction.unclaimedCargo.UnclaimedShowVw167EBean;
import model.util.SessionInfo;
import model.view.ImportApplicationViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class UnclaimedCargoAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Unclaimed Cargo.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Unclaimed Cargo.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Unclaimed Cargo.Show";

	IUnclaimedCargoSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> unclaimedActivityDesc;
	
	private UnclaimedCargoEBean bean;
	
	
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

			unclaimedActivityDesc = new ArrayList<CntCombo>();
			
			unclaimedActivityDesc.add(new CntCombo("N", "Not Operated"));
			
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
		
		private IUnclaimedCargoSBeanGeneric getSBean() {
			Object obj = null;
			try {
				obj = ControllerUtil.getGenericSessionBean("UnclaimedCargoSBean");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (IUnclaimedCargoSBeanGeneric) obj;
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
				bean = ((UnclaimedCargoAction) actn).getBean();
				
			}
			
			ControllerUtil.setAuditInfo(request, bean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
			
			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Unclaimed Cargo Added Successfully - "+((String[])ret)[1]);
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);			
			}
			
			((UnclaimedCargoAction) actn).setBean(null);
			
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
				ControllerUtil.setShowPageGridData(request,null,ret,UnclaimedCargoEBean.class.getName());
			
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
					
			UnclaimedCargoEBean ret = (UnclaimedCargoEBean) objLocalRemote.getByPK(strPK);
			
			if (actn != null)
			{
				((UnclaimedCargoAction) actn).setBean(ret);			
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
				bean = ((UnclaimedCargoAction) actn).getBean();
			}
			
			UnclaimedCargoEBean oldBean = (UnclaimedCargoEBean) objLocalRemote.getByPK(bean.getUnclaimed_id());
			ControllerUtil.refheshAuditInfo(request, bean, oldBean);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
			
			Object ret = objLocalRemote.edit(bean);
			
			if (((String[])ret)[0].equals("success"))
			{
				ControllerUtil.setPageSuccessMessage(request,
						"Unclaimed Cargo Modified Successfully");
			}
			else
			{		
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);
			}
			
			return show(request, response, actn);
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
		
		@SuppressWarnings("rawtypes")
		public String lookupIaEaNo(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zone = sesInfo.getUserInfo().getSelectedZoneID();
			
			String params=request.getParameter("paramLists");
		
			ArrayList ret = (ArrayList) objLocalRemote.lookupIaEaNo(new Object[] {params,zone});
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, UnclaimedIaEaVW164EBean.class.getName());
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
		
		@SuppressWarnings("rawtypes")
		public String lookupLogSheet(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zone = sesInfo.getUserInfo().getSelectedZoneID();
			
			String params=request.getParameter("paramLists");
			
			ArrayList ret = (ArrayList) objLocalRemote.lookupLogSheet(new Object[] {params,zone});

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, UnclaimedLogVW165EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupCargoAdmission
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		@SuppressWarnings("rawtypes")
		public String lookupCargoAdmission(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zone = sesInfo.getUserInfo().getSelectedZoneID();
			
			String params=request.getParameter("paramLists");
			ArrayList ret = (ArrayList) objLocalRemote.lookupCargoAdmission(new Object[] {params,zone});

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, UnclaimedDcVW166EBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
		
		
		/*********************************************************************
		*
		* Method Name:			lookupAgent
		* Date of Creation:		27-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Zone lookup table.
		*
		********************************************************************/
		
		public String lookupAgent(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.lookupAgent(null);

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, Party1VW168EBean.class.getName());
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
				bean = ((UnclaimedCargoAction) actn).getBean();
			}

			if (bean != null) 
			{
				
				/* ***************************************
				 * Mandatory Field Validation Starts 
				 * *************************************** */
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getUnclaimed_from(),"Unclaimed From","MD",null,null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.unclaimed_from_s",chkFldErrMsg);
					found = true;
				}
				
		/////////// Unclaimed From Date should be Less than or Equal to System Date : Starts ///////////
			if(bean.getUnclaimed_from_s().trim().length() > 0)
			{
				Date unclaimedFrmDate=bean.getUnclaimed_from();
				Date newDate=new Date();
				int diff=unclaimedFrmDate.compareTo(newDate);
					if(diff>0)
					{
						addFieldError("bean.unclaimed_from_s","Unclaimed From (Date) should be Less than or Equal to System Date");
						found = true;	
					}
			}
	    /////////// Unclaimed From Date should be Less than or Equal to System Date : Ends ///////////
				
		/////////// Unclaimed upto Date should be Less than or Equal to System Date : Starts ///////////
				if(bean.getUnclaimed_upto_s().trim().length() > 0)
				{
					Date unclaimedUptoDate=bean.getUnclaimed_upto();
					Date newDate=new Date();
					int diff=unclaimedUptoDate.compareTo(newDate);
						if(diff>0)
						{
							addFieldError("bean.unclaimed_upto_s","Unclaimed Upto (Date) should be Less than or Equal to System Date");
							found = true;	
						}
				}
	    /////////// Unclaimed upto Date should be Less than or Equal to System Date : Ends ///////////
								
				if(bean.getUnclaimed_upto() != null && bean.getUnclaimed_from() != null)
				{
					if (bean.getUnclaimed_upto().compareTo(bean.getUnclaimed_from())<=0) 
					{
						addFieldError("bean.unclaimed_upto_s","Unclaimed Upto should be greater than Unclaimed From.");
						found = true;
					}
				}
				
				
				/*if(bean.getIa_ea_no()!= null && bean.getLogsheet_id()!=null && bean.getCargo_admision_doc_no()!=null)
				{
					addFieldError("bean.ia_ea_no","Either IA/EA No  or Log Sheet Id or Cargo Admission Document No should be given.");
					found = true;
				}*/
				
				if(bean.getIa_ea_no().equals(""))
					{
						if(bean.getLogsheet_id().equals(""))
							{
								if(bean.getCargo_admision_doc_no().equals(""))
								{
									addFieldError("bean.ia_ea_no","Either IA/EA No  or Log Sheet Id or Cargo Admission Document No should be given.");
									found = true;
								}
							}
					}
				
				
				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getBilling_agent_cd(),"Billing Agent","M"); 
//				if (chkFldErrMsg != null) 
//				{ 
//					addFieldError("bean.billingAgentNm",chkFldErrMsg);
//					found = true;
//				}
				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getPaying_agent_cd(),"Paying Agent","M"); 
//				if (chkFldErrMsg != null) 
//				{ 
//					addFieldError("bean.payingAgentNm",chkFldErrMsg);
//					found = true;
//				}
				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA/EA No","M"); 
//				if (chkFldErrMsg != null) 
//				{ 
//					addFieldError("bean.ia_ea_no",chkFldErrMsg);
//					found = true;
//				}
			
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getItem_no(),"Item No","M"); 
//				if (chkFldErrMsg != null) 
//				{ 
//					addFieldError("bean.item_no",chkFldErrMsg);
//					found = true;
//				}
				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getLogsheet_id(),"Logsheet Id","M"); 
//				if (chkFldErrMsg != null) 
//				{ 
//					addFieldError("bean.logsheet_id",chkFldErrMsg);
//					found = true;
//				}
				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_log_srlno(),"Cargo Log Srl No","M"); 
//				if (chkFldErrMsg != null) 
//				{ 
//					addFieldError("bean.cargo_log_srlno",chkFldErrMsg);
//					found = true;
//				}
				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_admision_doc_no(),"Cargo Admision Document No","M"); 
//				if (chkFldErrMsg != null) 
//				{ 
//					addFieldError("bean.cargo_admision_doc_no",chkFldErrMsg);
//					found = true;
//				}
				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getUnclaimed_upto(),"Unclaimed Upto","MD",null,null); 
//				if (chkFldErrMsg != null) 
//				{ 
//					addFieldError("bean.unclaimed_upto_s",chkFldErrMsg);
//					found = true;
//				}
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
		
			String unclaimedId =  ControllerUtil.getFieldValueFrmFilteredSearch("unclaimed_id",request);
			String iaEaNo =  ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no",request);
			String itemNo =  ControllerUtil.getFieldValueFrmFilteredSearch("item_no",request);
			String logSheetId =  ControllerUtil.getFieldValueFrmFilteredSearch("logsheet_id",request);		
			String cargoLogSrlNo =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_log_srlno",request);
			String cargoAdmissionDocNo =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_admision_doc_no",request);
			String dcDocNo =  ControllerUtil.getFieldValueFrmFilteredSearch("dc_doc_number",request);
			String unclaimedFrom =  ControllerUtil.getFieldValueFrmFilteredSearch("unclaimed_from",request);
			String unclaimedTo =  ControllerUtil.getFieldValueFrmFilteredSearch("unclaimed_upto",request);
			String unclaimedActivity =  ControllerUtil.getFieldValueFrmFilteredSearch("unclaimed_activity",request);
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

			String[] obArry = {
					unclaimedId,
					iaEaNo,
					itemNo,
					logSheetId,
					cargoLogSrlNo,
					cargoAdmissionDocNo,
					dcDocNo,
					unclaimedFrom,
					unclaimedTo,
					unclaimedActivity,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,UnclaimedShowVw167EBean.class.getName());
			}
			
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			
			return "show"; // Forward name
		}
///////////////////////////////////////////////////////////////////////////////		
		public UnclaimedCargoEBean getBean() {
			return bean;
		}
		public void setBean(UnclaimedCargoEBean bean) {
			this.bean = bean;
		}
		public UnclaimedCargoAction() {
			super();
			populateDropDown();
			objLocalRemote = getSBean();
			
		}
		
		public ArrayList<CntCombo> getUnclaimedActivityDesc() {
			return unclaimedActivityDesc;
		}
		public void setUnclaimedActivityDesc(ArrayList<CntCombo> unclaimedActivityDesc) {
			this.unclaimedActivityDesc = unclaimedActivityDesc;
		}	
		
		/*********************************************************************
		*
		* Method Name:			lookupVesselNo
		* Date of Creation:		03-july-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the Voyage lookup table.
		*
		********************************************************************/
			
		@SuppressWarnings("rawtypes")
		public String lookupVesselNo(HttpServletRequest request,
								HttpServletResponse response, Object actn) throws Exception {
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zone = sesInfo.getUserInfo().getSelectedZoneID();
			
			String params=request.getParameter("paramLists");
			ArrayList ret = (ArrayList) objLocalRemote.lookupVesselNo(new Object[] {params,zone});
							
				if (ret != null)
					try {
						ControllerUtil.setLookupResult(request, response, ret, CalinvVcnVW183EBean.class.getName());
					
					} catch (Exception e) {
						e.printStackTrace();
					}
					return "lookup"; 				// Forward name
		}
		
	}// End of Action Class.
