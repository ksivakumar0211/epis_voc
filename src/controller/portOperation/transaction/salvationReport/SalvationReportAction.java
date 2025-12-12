/*********************************************************************
*
* File  Name:				SalvationReportAction.java 
* Date of Creation:		    04-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Salvation Report Page's request 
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


package controller.portOperation.transaction.salvationReport;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.salvationReport.ISalvationReportSBeanGeneric;
import model.portOperation.transaction.salvationReport.SalvationReportEBean;
import model.portOperation.transaction.salvationReport.SalvationReportIaEaViewEBean;
import model.portOperation.transaction.salvationReport.SalvationReportViewEBean;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class SalvationReportAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Transaction.Salvation Report.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Salvation Report.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Salvation Report.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Salvation Report.View";
	private static final String UPLOAD_PAGE_NAME="Port Operation.Transaction.Salvation Report.Upload";
	
	ISalvationReportSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> importExportFlagDesc;
	private SalvationReportEBean bean;
	
	
	public SalvationReportAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		04-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
				
		importExportFlagDesc = new ArrayList<CntCombo>();
		
		importExportFlagDesc.add(new CntCombo("I", "Import"));
		importExportFlagDesc.add(new CntCombo("E", "Export"));
		importExportFlagDesc.add(new CntCombo("T", "Transhipment")); 
				
		return null;
	}

	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		04-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ISalvationReportSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISalvationReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SalvationReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISalvationReportSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		04-JUN-2012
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
	* Date of Creation:		04-JUN-2012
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
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, atn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, atn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-JUN-2012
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
	* Date of Creation:		04-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((SalvationReportAction) actn).getBean();			
		}
		
		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		/* Set the Selected Zone ID - End */
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Salvation Report Added Successfully - "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((SalvationReportAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		showForAdd(request, response);
		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		04-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		SalvationReportEBean ret = (SalvationReportEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((SalvationReportAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when		 * 
		 * Salvation Activity will be Y -> Yes		 * 
		 * */
		if(ret.getSalvation_activity().equals("Y"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);
		}
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		04-JUN-2012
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
			bean = ((SalvationReportAction) actn).getBean();
		}			
		
		String strPK = bean.getSalvation_document_no() + "," + bean.getSalvation_amend_no();

		SalvationReportEBean oldBean = (SalvationReportEBean) objLocalRemote.getByPK(strPK);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, "Salvation Report Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		04-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		/* The following Block is commented because of Filtered Show - Start */
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		Object[] obArry = {
//				sesInfo.getUserInfo().getUser_id(),
//				sesInfo.getUserInfo().getSelectedZoneID()
//						};
//				
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,SalvationReportEBean.class.getName());
//		}
			
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vcnNo = request.getParameter("vcn_no_rs");
		String iaEaNo = request.getParameter("ia_ea_no_rs");
		String itemNo = request.getParameter("item_no_rs");
		String salvationDate_s = request.getParameter("salvation_date_s_rs");
		String salvageQty = request.getParameter("salvage_qty_rs");
		String salvageUOMDesc = request.getParameter("salvageUOMDesc_rs");
		String iaEaFlagDesc = request.getParameter("iaEaFlagDesc_rs");
		
		
		if(vcnNo == null)
		{
			vcnNo = "";
		}
		if(iaEaNo == null)
		{
			iaEaNo = "";
		}
		if(itemNo == null)
		{
			itemNo = "";
		}
		if(salvationDate_s == null)
		{
			salvationDate_s = "";
		}
		if(salvageQty == null)
		{
			salvageQty = "";
		}
		if(salvageUOMDesc == null)
		{
			salvageUOMDesc = "";
		}
		if(iaEaFlagDesc == null)
		{
			iaEaFlagDesc = "";
		}
			
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				vcnNo,
				iaEaNo,
				itemNo,
				salvationDate_s,
				salvageQty,
				salvageUOMDesc,
				iaEaFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,SalvationReportViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name

	}

	public SalvationReportEBean getBean() {
		return bean;
	}

	public void setBean(SalvationReportEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getImportExportFlagDesc() {
		return importExportFlagDesc;
	}

	public void setImportExportFlagDesc(ArrayList<CntCombo> importExportFlagDesc) {
		this.importExportFlagDesc = importExportFlagDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVCN
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the VCN lookup table.
	*
	********************************************************************/
	/*public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVCNLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CalinvVCNViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}*/
	
	
	/*  LOV METHOD HAS BEEN CHANGED DUE TO REWORK ON 21.08.2012. -PROSENJIT [As instructed by Shubhabrata da] */
	public String lookUpIaEaNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateIaEaLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, SalvationReportIaEaViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupSalvageUOM
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM lookup table.
	*
	********************************************************************/
	
	public String lookupSalvageUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateSalvageUOMLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((SalvationReportAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'VCN' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"Import/Export Application Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.ia_ea_no",chkFldErrMsg);
				found = true;
			}
			/* 'VCN' Field validation Ends */
			
			/* 'Salvage UOM' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSalvage_uom(),"Salvage UOM","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.salvage_uom",chkFldErrMsg);
				found = true;
			}
			/* 'Salvage UOM' Field validation Ends */
			
			/* ***************************************
			 * Date Field Validation Starts 
			 * *************************************** */
			
			/* 'Salvation Date' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSalvation_date(),"Salvation Date","MD$LCD",null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.salvation_date_s",chkFldErrMsg);
				found = true;
			}	
			/* 'Salvation Date' Field validation Ends */
			
			/* ***************************************
			 * Date Field Validation Ends 
			 * *************************************** */
			
			/* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
			
			/* 'Salvage Qty' Field validation Starts */			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSalvage_qty(),"Salvage Quantity","MPF#14,5");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.salvage_qty",chkFldErrMsg);
				found = true;
			}				
			/* 'Salvage Qty' Field validation Ends */			
			
			/* ***********************************
			 * Decimal Field Validation Ends 
			 * *********************************** */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
		}
		if (found)
		{	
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
	* Method Name:			showForAdd
	* Date of Creation:		06-JUN-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,SalvationReportEBean.class.getName());
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		13-AUG-2011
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
			al.add("Salvation Report Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Salvation Report");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
		}
		
		return filteredShow(request,response,actn);
	}
}// End of Action Class.
