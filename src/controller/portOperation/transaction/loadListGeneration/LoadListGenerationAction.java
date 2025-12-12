/*********************************************************************
*
* File  Name:				LoadListGenerationAction.java 
* Date of Creation:		    19-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Load List Generation Page's request 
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

package controller.portOperation.transaction.loadListGeneration;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.cargoAdmission.UomVw130EBean;
import model.portOperation.transaction.loadListGeneration.ILoadListGenerationSBeanGeneric;
import model.portOperation.transaction.loadListGeneration.LoadListGenerationEBean;
import model.portOperation.transaction.loadListGeneration.LoadListGenerationIAEAViewEBean;
import model.portOperation.transaction.loadListGeneration.LoadListGenerationNonShutOutViewEBean;
import model.portOperation.transaction.loadListGeneration.LoadListGenerationShowViewEBean;
import model.portOperation.transaction.logSheetReconciliation.LogSheetReconciliationLogSheetViewEBean;
import model.portOperation.transaction.rentRequisition.VSMCargoMst1VwEBean;
import model.portOperation.transaction.storageOrder.CalinvVcnVw121EBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class LoadListGenerationAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	ILoadListGenerationSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc,cargoSourceFlagDesc;
	private LoadListGenerationEBean bean;
	
	public LoadListGenerationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		statusFlagDesc = new ArrayList<CntCombo>();
		cargoSourceFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		cargoSourceFlagDesc.add(new CntCombo("L", "Load From Ship"));
		cargoSourceFlagDesc.add(new CntCombo("D", "Direct Load"));
		cargoSourceFlagDesc.add(new CntCombo("I", "Import Store"));
		cargoSourceFlagDesc.add(new CntCombo("E", "Export Store"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ILoadListGenerationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILoadListGenerationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LoadListGenerationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILoadListGenerationSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Load List Generation.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((LoadListGenerationAction) actn).getBean();
			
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
					"Load List Generation Added Successfully - "+((String[])ret)[1]);
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);	
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
		((LoadListGenerationAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Load List Generation.Add");
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		19-JUL-2012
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
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
//		
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,LoadListGenerationShowViewEBean.class.getName());
//		}
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		19-JUL-2012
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
//			ControllerUtil.setShowPageGridData(request,null,ret,LoadListGenerationShowViewEBean.class.getName());
//		}

		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Load List Generation.Show");
		
		return "show"; // Forward name
	}
	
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
       
		String strPK = (String) request.getParameter("pk");
		
		Object ret = objLocalRemote.delete(strPK);
			
		if (((String[])ret)[0].equals("success"))
		{				
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Load List Generation Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Load List Generation");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
		}
		
		return filteredShow(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		19-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		LoadListGenerationEBean ret = (LoadListGenerationEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((LoadListGenerationAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Load List Generation.Edit");		
		/* Open Edit Page in View Mode Only when		 * 
		 * Status Flag will be
		 * 
		 * S -> Submit 
		 * 
		 * */
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, "Port Operation.Transaction.Load List Generation.View");		
			ControllerUtil.enableViewMode(request);				
		}
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		19-JUL-2012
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
			bean = ((LoadListGenerationAction) actn).getBean();
		}
		
		LoadListGenerationEBean oldBean = (LoadListGenerationEBean) objLocalRemote.getByPK(bean.getLoad_list_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Load List Generation Modified Successfully");
		}
		else
		{		
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		
		return filteredShow(request, response, actn);
	}

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		19-JUL-2012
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
	* Date of Creation:		19-JUL-2012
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
		
		
		String loadListId =  ControllerUtil.getFieldValueFrmFilteredSearch("load_list_id",request);
		String vcn =  ControllerUtil.getFieldValueFrmFilteredSearch("vcn",request);
		String cargoSource =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_source",request);
		String iaEANo =  ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no",request);
		String itemNo =  ControllerUtil.getFieldValueFrmFilteredSearch("item_no",request);
		String storeOrderId =  ControllerUtil.getFieldValueFrmFilteredSearch("store_order_id",request);		
		String locName =  ControllerUtil.getFieldValueFrmFilteredSearch("loc_name",request);
		String sbNo =  ControllerUtil.getFieldValueFrmFilteredSearch("sb_no",request);
		String sbDt_s =  ControllerUtil.getFieldValueFrmFilteredSearch("sb_dt_s",request);		
		String cargoDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_desc",request);
		String qty =  ControllerUtil.getFieldValueFrmFilteredSearch("qty",request);
		String uom =  ControllerUtil.getFieldValueFrmFilteredSearch("uom",request);
		String status =  ControllerUtil.getFieldValueFrmFilteredSearch("status",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				loadListId,
				vcn,
				cargoSource,
				iaEANo,
				itemNo,
				storeOrderId,
				locName,
				sbNo,
				sbDt_s,
				cargoDesc,
				qty,
				uom,
				status,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LoadListGenerationShowViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Load List Generation.Show");		
		
		return "show"; // Forward name
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getCargoSourceFlagDesc() {
		return cargoSourceFlagDesc;
	}

	public void setCargoSourceFlagDesc(ArrayList<CntCombo> cargoSourceFlagDesc) {
		this.cargoSourceFlagDesc = cargoSourceFlagDesc;
	}

	public LoadListGenerationEBean getBean() {
		return bean;
	}

	public void setBean(LoadListGenerationEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVCN
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the VCN lookup table/view.
	*
	********************************************************************/
	
	public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVCNLookup(null);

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
	* Method Name:			lookupLogSheet
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Log Sheet lookup table/view.
	*
	********************************************************************/
	
	public String lookupLogSheet(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLogSheetLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LogSheetReconciliationLogSheetViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupIAEA
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the IAEA lookup table/view.
	*
	********************************************************************/
	
	public String lookupIAEA(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateIAEALookup(paramLists);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LoadListGenerationIAEAViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookupSB
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the SB lookup table/view.
	*
	********************************************************************/
	
	public String lookupSB(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateSBLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LoadListGenerationNonShutOutViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCargo
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Cargo lookup table/view.
	*
	********************************************************************/
	
	public String lookupCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateCargoLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VSMCargoMst1VwEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookupUOM
	* Date of Creation:		21-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM lookup table/view.
	*
	********************************************************************/
	
	public String lookupUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUOMLookup(null);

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
	* Method Name:			validateAddEdit
	* Date of Creation:		23-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Load List Generation.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((LoadListGenerationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'VCN' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVcn(),"VCN","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vcn",chkFldErrMsg);
				found = true;
			}
			/* 'VCN' Field validation Ends */
			
			/* 'IA/EA No' Field validation Starts */	
			chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA/EA No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.ia_ea_no",chkFldErrMsg);
				found = true;
			}
			/* 'IA/EA No' Field validation Ends */
			
			
			/* 'SB No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSb_no(),"SB No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.sb_no",chkFldErrMsg);
				found = true;
			}
			/* 'SB No' Field validation Ends */
			
			/* 'Cargo' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_cd(),"Cargo","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cargo_cd",chkFldErrMsg);
				found = true;
			}
			/* 'Cargo' Field validation Ends */


			/* 'Qty' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getQty(),"Qty","MPF#15,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.qty",chkFldErrMsg);
				found = true;
			}
			/* 'Qty' Field validation Ends */
			
			/* 'UOM' Field validation Starts */	
			chkFldErrMsg = ValidateUtil.chkFld(bean.getUom(),"UOM","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.uom",chkFldErrMsg);
				found = true;
			}
			/* 'UOM' Field validation Ends */
			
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
				ControllerUtil.setPageName(request, "Port Operation.Transaction.Load List Generation.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Transaction.Load List Generation.Edit");		
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
}
