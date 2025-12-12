/*********************************************************************
*
* File  Name:				LogSheetReconciliationAction.java 
* Date of Creation:		    08-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Log Sheet Reconciliation Page's request 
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

package controller.portOperation.transaction.logSheetReconciliation;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.logSheetReconciliation.ILogSheetReconciliationSBeanGeneric;
import model.portOperation.transaction.logSheetReconciliation.LogSheetReconciliationEBean;
import model.portOperation.transaction.logSheetReconciliation.LogSheetReconciliationIGMViewEBean;
import model.portOperation.transaction.logSheetReconciliation.LogSheetReconciliationImportExportApplicationViewEBean;
import model.portOperation.transaction.logSheetReconciliation.LogSheetReconciliationLogSheetViewEBean;
import model.portOperation.transaction.logSheetReconciliation.LogSheetReconciliationViewEBean;
import model.util.SessionInfo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class LogSheetReconciliationAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ILogSheetReconciliationSBeanGeneric objLocalRemote = null;
	private LogSheetReconciliationEBean bean;
	
	
	public LogSheetReconciliationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list (Not in Use)
	*
	********************************************************************/
	
	public String populateDropDown() {
				
		return null;
	}

	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ISalvationReportSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILogSheetReconciliationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LogSheetReconciliationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILogSheetReconciliationSBeanGeneric) obj;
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

		ControllerUtil.multiEntryCleanForMultiEntryLookup(request);// M.E.LOV. ************************
		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Log Sheet Reconciliation.Add");

		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		11-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((LogSheetReconciliationAction) actn).getBean();			
		}		
		
		/* Set the Selected Zone ID - Start */

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		
		/* Set the Selected Zone ID - End */
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		
		// Log Sheet List
		@SuppressWarnings("rawtypes")
		ArrayList logSheetCargoList = ControllerUtil.multiEntryCollectAll("logSheetReconciliation_grid_id",request);// M.E. ************************
		
		
		/********************************
		 * MULTI ENTRY END
		 ********************************/
		Object obArry[] = {bean,logSheetCargoList};
		
		Object ret = objLocalRemote.add(obArry);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Log Sheet Reconciliation Added Successfully");
			return filteredShow(request,response,actn);			

		} else {			
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, "Port Operation.Transaction.Log Sheet Reconciliation.Add");
			return "add"; // Forward name
		}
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
//		ArrayList ret = (ArrayList) objLocalRemote.show(null);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,LogSheetReconciliationViewEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Log Sheet Reconciliation.Show");
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupIGM
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the IGM lookup table.
	*
	********************************************************************/
	
	public String lookupIGM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateIGMLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LogSheetReconciliationIGMViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		08-JUN-2012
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

	public LogSheetReconciliationEBean getBean() {
		return bean;
	}

	public void setBean(LogSheetReconciliationEBean bean) {
		this.bean = bean;
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		14-JUN-2012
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
			return (validateAddEdit(request, response, atn, "add"));
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupZones
	* Date of Creation:		13-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Cargo Log Sheet Multi-lookup table.
	*
	********************************************************************/
	
	public String multiLookupLogSheet(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		Object ob = ControllerUtil.adjustMultiEntryLookup("lookup_logSheet", new String[]{"logsheet_no","log_sheet_date_s","shift","location","cargo_srl_no","cargo_description","quantity","uom_desc","uom","location_cd"},
							LogSheetReconciliationLogSheetViewEBean.class, actn, "logSheetReconciliation_grid_id", request);
		Object[] obArry = (Object[])ob;
		boolean openLookup = (Boolean)obArry[0];
		
		if(openLookup)
		{
			@SuppressWarnings("rawtypes")
			ArrayList logSheetList = ControllerUtil.multiEntryCollectAll("logSheetReconciliation_grid_id",request);// M.E. ************************
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.populateLogSheetMultiLookup(logSheetList);
			
			ControllerUtil.setLookupResult(request, response, ret, LogSheetReconciliationLogSheetViewEBean.class.getName());
			return "mlookup";
		} else {
			
			@SuppressWarnings("rawtypes")
			ArrayList resultList = (ArrayList)obArry[1];
			  
			for(int ctr = 0; ctr < resultList.size(); ctr++)
			{
				LogSheetReconciliationLogSheetViewEBean logSheetViewEBean = (LogSheetReconciliationLogSheetViewEBean)resultList.get(ctr);
				
				LogSheetReconciliationEBean logSheetReconciliationEBean = new LogSheetReconciliationEBean();
				
				logSheetReconciliationEBean.setLog_sheet_no(logSheetViewEBean.getLogsheet_no());
				logSheetReconciliationEBean.setLogsheet_date_s(logSheetViewEBean.getLog_sheet_date_s());				
				logSheetReconciliationEBean.setShift(logSheetViewEBean.getShift());
				logSheetReconciliationEBean.setLocation(logSheetViewEBean.getLocation_cd());
				
				logSheetReconciliationEBean.setCargo_srl_no(logSheetViewEBean.getCargo_srl_no());
				logSheetReconciliationEBean.setCargo_description(logSheetViewEBean.getCargo_description());				
				logSheetReconciliationEBean.setQuantity(logSheetViewEBean.getQuantity());
				logSheetReconciliationEBean.setUom(logSheetViewEBean.getUom());
				
				ControllerUtil.multiEntryAddEdit(actn,logSheetReconciliationEBean,"logSheetReconciliation_grid_id",request,
						LogSheetReconciliationEBean.class.getName(),null,null,null);// M.E.
				
				Thread.sleep(50);	
			}// End of For Loop
		}
//		Thread.sleep(1000);	
		String[] gridIds={"logSheetReconciliation_grid_id"};
		String[] ebeanClassName={LogSheetReconciliationEBean.class.getName()};
				
			  
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		13-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/* The following codes are blocked by Achintya on 13-AUG-2012 
		 * as advised by Suman Da & Subhabrata Da 
		 * */
		
//		String reconcileNo = request.getParameter("reconcile_number_rs");
//		String reconcileDt_s = request.getParameter("reconcile_date_s_rs");
//		String igmNo = request.getParameter("igm_no_rs");
//		String igmDt_s = request.getParameter("igm_date_s_rs");
//		String lineNo = request.getParameter("line_no_rs");		
//		String subLineNo = request.getParameter("sub_line_no_rs");
//		String cargoDesc = request.getParameter("cargo_desc_rs");
//		String tonnage = request.getParameter("tonnage_rs");
//		
//		String logSheetNo = request.getParameter("log_sheet_no_rs");
//		String logSheetDt_s = request.getParameter("logsheet_date_s_rs");
//		String cargoSrlNo = request.getParameter("cargo_srl_no_rs");
//		
//		String cargoDescription = request.getParameter("cargo_description_rs");
//		String qty = request.getParameter("quantity_rs");
//		String uom = request.getParameter("uom_rs");
//		
//		if(reconcileNo == null)
//		{
//			reconcileNo = "";
//		}
//		if(reconcileDt_s == null)
//		{
//			reconcileDt_s = "";
//		}
//		if(igmNo == null)
//		{
//			igmNo = "";
//		}
//		if(igmDt_s == null)
//		{
//			igmDt_s = "";
//		}
//		if(lineNo == null)
//		{
//			lineNo = "";
//		}		
//		if(subLineNo == null)
//		{
//			subLineNo = "";
//		}
//		if(cargoDesc == null)
//		{
//			cargoDesc = "";
//		}		
//		if(tonnage == null)
//		{
//			tonnage = "";
//		}		
//		if(logSheetNo == null)
//		{
//			logSheetNo = "";
//		}		
//		if(logSheetDt_s == null)
//		{
//			logSheetDt_s = "";
//		}
//		if(cargoSrlNo == null)
//		{
//			cargoSrlNo = "";
//		}		
//		if(cargoDescription == null)
//		{
//			cargoDescription = "";
//		}		
//		if(qty == null)
//		{
//			qty = "";
//		}
//		if(uom == null)
//		{
//			uom = "";
//		}
//		
//		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//
//		String[] obArry = {
//				reconcileNo,
//				reconcileDt_s,
//				igmNo,
//				igmDt_s,
//				lineNo,
//				subLineNo,
//				cargoDesc,
//				tonnage,
//				logSheetNo,
//				logSheetDt_s,
//				cargoSrlNo,
//				cargoDescription,
//				qty,
//				uom,
//				sesInfo.getUserInfo().getUser_id(),
//				sesInfo.getUserInfo().getSelectedZoneID()
//				  };
	
		
		
		String reconcileNumber =  ControllerUtil.getFieldValueFrmFilteredSearch("reconcile_number",request);
		String reconcileDate_s =  ControllerUtil.getFieldValueFrmFilteredSearch("reconcile_date_s",request);
		String iaEANo =  ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no",request);
		String iaEADate_s =  ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_date_s",request);		
		String itemNo =  ControllerUtil.getFieldValueFrmFilteredSearch("item_no",request);
		String iaeaCargoCdDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("iaea_cargo_cd_desc",request);
		String iaEAQty =  ControllerUtil.getFieldValueFrmFilteredSearch("iaea_quantity",request);
		String iaEAUOMDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("iaea_uom_desc",request);
		
		String logSheetNo =  ControllerUtil.getFieldValueFrmFilteredSearch("log_sheet_no",request);
		String logSheetDate_s =  ControllerUtil.getFieldValueFrmFilteredSearch("logsheet_date_s",request);
		String cargoSrlNo =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_srl_no",request);
		String cargoDescription =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_description",request);
		String quantity =  ControllerUtil.getFieldValueFrmFilteredSearch("quantity",request);
		String uomDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("uom_desc",request);
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				reconcileNumber,
				reconcileDate_s,
				iaEANo,
				iaEADate_s,
				itemNo,
				iaeaCargoCdDesc,
				iaEAQty,
				iaEAUOMDesc,
				
				logSheetNo,
				logSheetDate_s,
				cargoSrlNo,
				cargoDescription,
				quantity,
				uomDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		/* Achintya End - 13-AUG-2012 */
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LogSheetReconciliationViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Log Sheet Reconciliation.Show");
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
				
		@SuppressWarnings("rawtypes")
		ArrayList logSheetList = ControllerUtil.multiEntryCollectAll("logSheetReconciliation_grid_id",request);// M.E. ************************
		if(logSheetList.size() <= 0) 
		{
			try {
				ControllerUtil.setPageErrorMessage(request, "Can't Submit, First Select atleast one Cargo Log Sheet Data From Cargo Log Sheet List");
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
								
			ControllerUtil.setActiveTag(request, "1");
			found = true;
		}
		

		if (found) 
		{		
			String[] gridIds={"logSheetReconciliation_grid_id"};
			String[] ebeanClassName={LogSheetReconciliationEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, "Port Operation.Transaction.Log Sheet Reconciliation.Add");
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Transaction.Log Sheet Reconciliation.Edit");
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
	* Date of Creation:		05-JUL-2011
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
			al.add("Log Sheet Reconciliation Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Log Sheet Reconciliation");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);				
		}
		
		return filteredShow(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupIGM
	* Date of Creation:		08-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the IGM lookup table.
	*
	********************************************************************/
	
	public String lookupIAEA(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateIAEALookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LogSheetReconciliationImportExportApplicationViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}