/*********************************************************************
*
* File  Name:				SurveyReportAction.java 
* Date of Creation:		    04-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Survey Report Page's request 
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


package controller.portOperation.transaction.surveyReport;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.vesselAssesmentOfCharge.CalinvVCNViewEBean;
import model.portOperation.transaction.surveyReport.ISurveyReportSBeanGeneric;
import model.portOperation.transaction.surveyReport.SurveyReportEBean;
import model.portOperation.transaction.surveyReport.SurveyReportIAEAViewEBean;
import model.portOperation.transaction.surveyReport.SurveyReportViewEBean;
import model.portOperation.transaction.surveyReport.SurveyShiftEBean;
import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class SurveyReportAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	ISurveyReportSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> importExportFlagDesc;
	private SurveyReportEBean bean;
	
	
	public SurveyReportAction() {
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
	* Outputs:				model.util.IGenericSBean.ISurveyReportSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ISurveyReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("SurveyReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ISurveyReportSBeanGeneric) obj;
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
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Survey Report.Add");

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
			bean = ((SurveyReportAction) actn).getBean();			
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
					"Survey Report Added Successfully - "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((SurveyReportAction) actn).setBean(null);

		ControllerUtil.setPageName(request, "Port Operation.Transaction.Survey Report.Add");

		showForAdd(request, response);
		
		return "add";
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
		String str = strPKs.split(",")[0];
		request.getSession().setAttribute("PARAM",str );
		return "report";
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
				
		SurveyReportEBean ret = (SurveyReportEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((SurveyReportAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Survey Report.Edit");
		
		/* Open Edit Page in View Mode Only when		 * 
		 * Survey Activity will be Y -> Yes		 * 
		 * */
		if(ret !=null){
			if(ret.getSurvey_activity().equals("Y"))
			{
				ControllerUtil.setPageName(request, "Port Operation.Transaction.Survey Report.View");
				ControllerUtil.enableViewMode(request);
			}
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
			bean = ((SurveyReportAction) actn).getBean();
		}			
		
		String strPK = bean.getSurvey_document_no() + "," + bean.getSurvey_amend_no();

		SurveyReportEBean oldBean = (SurveyReportEBean) objLocalRemote.getByPK(strPK);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Survey Report Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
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
//			ControllerUtil.setShowPageGridData(request,null,ret,SurveyReportEBean.class.getName());
//		}
			
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Survey Report.Show");
		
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
		
//		String vcnNo = request.getParameter("vcn_no_rs");
//		String surveyDate_s = request.getParameter("survey_date_s_rs");
//		String surveyQty = request.getParameter("quantity_rs");
//		String surveyUOMDesc = request.getParameter("surveyUOMDesc_rs");
//		String iaEaFlagDesc = request.getParameter("iaEaFlagDesc_rs");
//		String shift = request.getParameter("shift_rs");
//		String locationDesc = request.getParameter("locationDesc_rs");
//		
//		if(vcnNo == null)
//		{
//			vcnNo = "";
//		}
//		if(surveyDate_s == null)
//		{
//			surveyDate_s = "";
//		}
//		if(surveyQty == null)
//		{
//			surveyQty = "";
//		}
//		if(surveyUOMDesc == null)
//		{
//			surveyUOMDesc = "";
//		}
//		if(iaEaFlagDesc == null)
//		{
//			iaEaFlagDesc = "";
//		}
//		if(shift == null)
//		{
//			shift = "";
//		}
//		if(locationDesc == null)
//		{
//			locationDesc = "";
//		}
//		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//
//		String[] obArry = {
//				vcnNo,
//				surveyDate_s,
//				surveyQty,
//				surveyUOMDesc,
//				iaEaFlagDesc,
//				sesInfo.getUserInfo().getUser_id(),
//				sesInfo.getUserInfo().getSelectedZoneID(),				
//				shift,
//				locationDesc
//				  };
	
		String vcnNo = ControllerUtil.getFieldValueFrmFilteredSearch("vcn_no", request);
		String iaEANo = ControllerUtil.getFieldValueFrmFilteredSearch("ia_ea_no", request);
		String itemNo = ControllerUtil.getFieldValueFrmFilteredSearch("item_no", request);
		
		String cargoDesc = ControllerUtil.getFieldValueFrmFilteredSearch("cargoDesc", request);
		String qty = ControllerUtil.getFieldValueFrmFilteredSearch("quantity", request);
		String surveyUOMDesc = ControllerUtil.getFieldValueFrmFilteredSearch("surveyUOMDesc", request);
		
		String[] obArry = {
				vcnNo,
				iaEANo,
				itemNo,
				cargoDesc,
				qty,
				surveyUOMDesc
				  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,SurveyReportViewEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Survey Report.Show");		
		
		return "show"; // Forward name

	}

	public SurveyReportEBean getBean() {
		return bean;
	}

	public void setBean(SurveyReportEBean bean) {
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
	
	public String lookupVCN(HttpServletRequest request,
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
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupSurveyUOM
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM lookup table.
	*
	********************************************************************/
	
	public String lookupSurveyUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateUOMLookup(null);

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
	* Method Name:			lookupSurveyLocation
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM lookup table.
	*
	********************************************************************/
	
	public String lookupSurveyLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupSurveyShift
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM lookup table.
	*
	********************************************************************/
	
	public String lookupSurveyShift(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateShiftLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, SurveyShiftEBean.class.getName());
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
		
		boolean found = false, nan = false, notInRange = false, emptyDateField = false, inValidDate = false;
		
		String chkFldErrMsg  = null;
		
		if (actn != null)
		{
			bean = ((SurveyReportAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* *************************************************************
			 * Achintya Start - 17-AUG-2012, as instructed by Subhabrata Da 
			 * ************************************************************* */
						
//			/* 'VCN No' Field validation Starts */
//			if (bean.getVcn_no() == null || bean.getVcn_no().length() <= 0) {
//				addFieldError("bean.vcn_no","VCN No is required.");
//				found = true;
//			}
//			/* 'VCN No' Field validation Ends */
			/* *************************************************************
			 * Achintya Start - 17-AUG-2012, as instructed by Subhabrata Da 
			 * ************************************************************* */
			
			/* 'Import/Export Application No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"Import/Export Application No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.ia_ea_no",chkFldErrMsg);
				found = true;
			}	
			/* 'Import/Export Application No' Field validation Ends */
			
			/* Achintya End - 17-AUG-2012 */
			
			if (bean.getCargo_code() == null || bean.getCargo_code().length() <= 0) {
				addFieldError("bean.getCargo_code","Cargo Code is required.");
				found = true;
			}
			if (bean.getShift() == null || bean.getShift().length() <= 0) {
				addFieldError("bean.getShift","Shift is required.");
				found = true;
			}
			if (bean.getLocation() == null || bean.getLocation().length() <= 0) {
				addFieldError("bean.getLocation","Location is required.");
				found = true;
			}

			
			/* 'Survey UOM' Field validation Starts */
			if (bean.getUom() == null || bean.getUom().length() <= 0) {
				addFieldError("bean.uom","Survey UOM is required.");
				found = true;
			}
			/* 'Survey UOM' Field validation Ends */
			
			/* ***************************************
			 * Date Field Validation Starts 
			 * *************************************** */
			
			/* 'Survey Date' Field validation Starts */
			if(bean.getSurvey_date_s().isEmpty())
			{
				emptyDateField = true;
			}
			else
			{				
				if(bean.getSurvey_date().compareTo(new Date()) > 0)
				{
						inValidDate = true;
				}
			}
			/* If 'Survey Date' is either empty or or greater than System Date */
			if(emptyDateField || inValidDate)
			{
				addFieldError("bean.survey_date_s","Survey Date can't be empty and should be less than Current Date.");
				found = true;
			}
			/* 'Survey Date' Field validation Ends */
			
			/* The following validation is commented by Achintya on 23-AUG-2012
			 * Reason: Start Operation Time should be same or one date more than Survey Date, as requested by Subhabrarta Da. */
			
//			/* 'start_opr_time_s Date' Field validation Starts */
//			if(bean.getStart_opr_time_s().isEmpty())
//			{
//				emptyDateField = true;
//			}
//			else
//			{				
//				if(bean.getStart_opr_time().compareTo(new Date()) > 0)
//				{
//						inValidDate = true;
//				}
//			}
//			/* If 'start_opr_time_s' is either empty or or greater than System Date */
//			if(emptyDateField || inValidDate)
//			{
//				addFieldError("bean.start_opr_time_s","Start Operation date can't be empty and should be less than Current Date.");
//				found = true;
//			}
//			/* 'start_opr_time_s ' Field validation Ends */
			
			
			/* 'start_opr_time_s Date' Field validation Starts */
			
			
			if(bean.getStart_opr_time_s().isEmpty())
			{
				emptyDateField = true;
			}
			else
			{	
				if(!(bean.getSurvey_date_s().isEmpty()))
				{
					Calendar surveyDt = Calendar.getInstance(); 
					
					surveyDt.setTime(bean.getSurvey_date());
					
					surveyDt.add(Calendar.DATE, 1);
					
					System.out.println(surveyDt.getTime());
					Calendar startOprTime = Calendar.getInstance(); 
					
					startOprTime.setTime(bean.getStart_opr_time());
					
					startOprTime.set( Calendar.HOUR_OF_DAY, 0 );
					startOprTime.set( Calendar.MINUTE, 0 );
					startOprTime.set( Calendar.SECOND, 0 );
					startOprTime.set( Calendar.MILLISECOND, 0 );
					
					
					if(!(startOprTime.getTime().equals(bean.getSurvey_date())))
					{
							if(!((startOprTime.getTime()).equals(surveyDt.getTime())))								
									inValidDate = true;
							
					}
				}
			}
			/* If 'start_opr_time_s' is either empty or or greater than System Date */
			if(emptyDateField)
			{
				addFieldError("bean.start_opr_time_s","Start Operation Time is required.");
				found = true;
			}
			else if(inValidDate)
			{
				addFieldError("bean.start_opr_time_s","Start Operation Time should be same or one date more than Survey Date");
				found = true;
			}
			/* 'start_opr_time_s ' Field validation Ends */
			
			/* Achintya End- 23-AUG-2012 */
			
			/* 'start_opr_time_s Date' Field validation Starts */
			if(bean.getEnd_opr_time_s().isEmpty())
			{
				emptyDateField = true;
			}
			else
			{				
				if(bean.getEnd_opr_time().compareTo(new Date()) > 0)
				{
						inValidDate = true;
				}
			}
			/* If 'getEnd_opr_time_s' is either empty or or greater than System Date */
			if(emptyDateField || inValidDate)
			{
				addFieldError("bean.end_opr_time_s","End Operation date can't be empty and should be less than Current Date.");
				found = true;
			}
			/* 'start_opr_time_s ' Field validation Ends */
			
			
			/* *************************************************************
			 * Achintya Start - 17-AUG-2012, as instructed by Subhabrata Da 
			 * ************************************************************* */
						
			/* 'Last Landing Date' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLld(),"Last Landing Date","MD",null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.lld_s",chkFldErrMsg);
				found = true;
			}	
			/* 'Last Landing Date' Field validation Ends */
			
			/* **************************
			 * Achintya End - 17-AUG-2012 
			 * ************************** */
			
			/* ***************************************
			 * Date Field Validation Ends 
			 * *************************************** */
			
			/* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
			
			/* 'Survey Qty' Field validation Starts */
			try
			{				
				/* This field can take (14,5) and +ve */
				if(Double.parseDouble(bean.getQuantity()) > 999999999.99999 || Double.parseDouble(bean.getQuantity()) < 0)
				{
					notInRange = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}			
			if (nan || notInRange) {
				addFieldError("bean.quantity","Survey Qty should be between 0 to 999999999.99999");
				found = true;
			}
			/* 'Survey Qty' Field validation Ends */			
			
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
				ControllerUtil.setPageName(request, "Port Operation.Transaction.Survey Report.Add");
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Transaction.Survey Report.Edit");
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
			ControllerUtil.setShowPageGridData(request,null,ret,SurveyReportEBean.class.getName());
		
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Survey Report.Add");

		return "add"; // Forward name
	}
	
	/* Achintya Start - 17-AUG-2012, as instructed by Subhabarata Da */
	
	/*********************************************************************
	*
	* Method Name:			lookupIAEA
	* Date of Creation:		17-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Import/Export Application lookup table.
	*
	********************************************************************/
	
	public String lookupIAEA(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateIAEALookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, SurveyReportIAEAViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/* Achintya End - 17-AUG-2012 */
}// End of Action Class.
