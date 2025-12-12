package controller.chlp.application.casualLabourRequisition;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.application.agentIndent.CHLPShiftAskedVWEBean;
import model.chlp.application.casualLabourRequisition.ICasualLabourRequisitionSBeanGeneric;
import model.chlp.master.datum.CHLPCommodityDatumEBean;
import model.chlp.transaction.advanceLevyCharge.AdvanceLevyChargeVCNForIndentViewEBean;
import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.LocationPositionEBean;
import model.view.CHLPModeOfOperationZoneBViewEBean;
import model.view.CHLPTypeOfOperationZoneBViewEBean;
import model.view.CHLPVCNWiseCargoViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CasualLabourRequisitionAction extends CommonActionHandler {

	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ICasualLabourRequisitionSBeanGeneric objLocalRemote = null;
	private CHLPAgentIndentHeaderEBean bean;

	private static final String  ADD_PAGE_NAME="CHD-Call Point Operation.Application.Casual Labour Requisition.Add";
	private static final String EDIT_PAGE_NAME="CHD-Call Point Operation.Application.Casual Labour Requisition.Edit";
	private static final String VIEW_PAGE_NAME="CHD-Call Point Operation.Application.Casual Labour Requisition.View";
	private static final String SHOW_PAGE_NAME="CHD-Call Point Operation.Application.Casual Labour Requisition.Show";
	
	private ArrayList<CntCombo> typeOfIndentDesc;
	private ArrayList<CntCombo> isReliverDesc;
	private ArrayList<CntCombo> hookPointDesc;
	private ArrayList<CntCombo> dustAllowDesc;
	private ArrayList<CntCombo> craneAllowDesc;
	
	public CasualLabourRequisitionAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				To populate the dropdown list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		typeOfIndentDesc = new ArrayList<CntCombo>();
		isReliverDesc = new ArrayList<CntCombo>();
		hookPointDesc = new ArrayList<CntCombo>();
		dustAllowDesc = new ArrayList<CntCombo>();
		craneAllowDesc = new ArrayList<CntCombo>();
		
		typeOfIndentDesc.add(new CntCombo("L", "Casual Labour")); 
		
		isReliverDesc.add(new CntCombo("N", "NO")); 
		isReliverDesc.add(new CntCombo("Y", "YES"));
		
		hookPointDesc.add(new CntCombo("H", "Hook Point"));
		hookPointDesc.add(new CntCombo("C", "C&F")); 
		hookPointDesc.add(new CntCombo("", "Select")); 
		
		dustAllowDesc.add(new CntCombo("Y", "YES"));
		dustAllowDesc.add(new CntCombo("N", "NO")); 
		
		craneAllowDesc.add(new CntCombo("Y", "YES"));
		craneAllowDesc.add(new CntCombo("N", "NO")); 
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICasualLabourRequisitionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CasualLabourRequisitionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICasualLabourRequisitionSBeanGeneric) obj;
	}

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		String vTask = (String) request.getParameter("task");
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("processForCasualLabour")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		return null;
	}

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((CasualLabourRequisitionAction) actn).getBean();
		}
		if (bean.getVcn() == null || bean.getVcn().equals("") || bean.getVcn().length() <= 0) 
		{
			addFieldError("bean.vcn","VCN is required");
			found = true;
		}
		if (bean.getManning_scale_id() == null || bean.getManning_scale_id().equals("") || bean.getManning_scale_id().length() <= 0) 
		{
			addFieldError("bean.manning_scale_id","Type of Cargo is required");
			found = true;
		}
		if (bean.getShift_asked_name() == null || bean.getShift_asked_name().equals("") || bean.getShift_asked_name().length() <= 0) 
		{
			addFieldError("bean.shift_asked_name","Shift Asked is required");
			found = true;
		}
		if (bean.getPosition_name() == null || bean.getPosition_name().equals("") || bean.getPosition_name().length() <= 0) 
		{
			addFieldError("bean.position_name","Position is required");
			found = true;
		}		
		if (bean.getStevedor_agent_name() == null || bean.getStevedor_agent_name().equals("") || bean.getStevedor_agent_name().length() <= 0) 
		{
			addFieldError("bean.stevedor_agent_name","Stevadore Agent is required");
			found = true;
		}
		if (bean.getCommodity_name() == null || bean.getCommodity_name().equals("") || bean.getCommodity_name().length() <= 0) 
		{
			addFieldError("bean.commodity_name","Commodity is required");
			found = true;
		}
		if (bean.getExpected_date_of_work_s() == null || bean.getExpected_date_of_work_s().equals("") || bean.getExpected_date_of_work_s().length() <= 0) 
		{
			addFieldError("bean.expected_date_of_work_s","Expected Date of work is required");
			found = true;
		}
		
		if (bean.getMode_of_operation_name() == null || bean.getMode_of_operation_name().equals("") || bean.getMode_of_operation_name().length() <= 0) 
		{
			addFieldError("bean.mode_of_operation_name","Mode of Operation is required");
			found = true;
		}
		
		if (bean.getType_of_operation() == null || bean.getType_of_operation().equals("") || bean.getType_of_operation().length() <= 0) 
		{
			addFieldError("bean.type_of_operation","Type of Operation is required");
			found = true;
		}
		if (bean.getWorking_zone_name() == null || bean.getWorking_zone_name().equals("") || bean.getWorking_zone_name().length() <= 0) 
		{
			addFieldError("bean.working_zone_name","Working Zone is required");
			found = true;
		}		
		
		String chkFldErrMsg=ValidateUtil.chkFld(bean.getQty(), "Quantity","MPI#14$G","0","Zero");
		if (chkFldErrMsg != null) {
			addFieldError("bean.qty",chkFldErrMsg);
			found = true;
		}
		if (bean.getExpected_date_of_work_ss() != null) 
		{
			Date expDate=ModelUtil.stringToDateYYYY(bean.getExpected_date_of_work_ss());
			Date newExpDate=bean.getExpected_date_of_work();
			if (expDate != null && newExpDate != null) 
			{
				int diff = newExpDate.compareTo(expDate);
				if (diff < 0) {
					addFieldError("bean.expected_date_of_work_s",
							"Expect Date of Work should be greater than Applied Date");
					found = true;
				}
			}
		}
		String vTask = (String) request.getParameter("task");
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave"))  {
			
			chkFldErrMsg=ValidateUtil.chkFld(bean.getNo_of_casual_labour(), "No. of Casual Labour","MPI#4$G","0","Zero");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_casual_labour",chkFldErrMsg);
				found = true;
			}
			
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found)
		{	
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Display show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String indentCd= request.getParameter("indent_code_rs");
		String indentDate= request.getParameter("expected_date_of_work_s_rs");
		String shift= request.getParameter("shift_asked_rs");
		String vcn= request.getParameter("vcn_rs");
//		String agentNm= request.getParameter("sa_agent_name_rs");
		String stevedorAgentName=request.getParameter("stevedor_agent_name_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				indentCd,
				indentDate,
				shift,				
				vcn,
//				agentNm,
				stevedorAgentName,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getAgent_cd(),
				sesInfo.getUserInfo().getSelectedZoneID(),
				sesInfo.getUserInfo().getExt_int_flag()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPAgentIndentHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		bean=new CHLPAgentIndentHeaderEBean();
		bean.setWorking_zone("ZONE/2");
		bean.setWorking_zone_name("ZONE B");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	

	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		if (actn != null) {
			bean = ((CasualLabourRequisitionAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		bean.setType_of_indent("L");
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,"Casual Labour Requisition Added Successfully with Indent Code : " + ((Object[]) ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((CasualLabourRequisitionAction) actn).setBean(null);
		return show(request,response,actn);
		//return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");

		CHLPAgentIndentHeaderEBean ret = (CHLPAgentIndentHeaderEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((CasualLabourRequisitionAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		ControllerUtil.enableViewMode(request);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null) {
			bean = ((CasualLabourRequisitionAction) actn).getBean();
		}
		
		String pk = bean.getIndent_code();
		CHLPAgentIndentHeaderEBean oldBean = (CHLPAgentIndentHeaderEBean) objLocalRemote.getByPK(pk);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			processForCasualLabour
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String processForCasualLabour(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((CasualLabourRequisitionAction) actn).getBean();
		}
		Object ret = objLocalRemote.processForCasualLabour(bean);
		bean.setNo_of_casual_labour(ret.toString());
		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		16-AUG-2012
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
		
		Object ret = objLocalRemote.delete(strPKs);
		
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
			al.add(((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpShiftAsked
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpShiftAsked(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateShiftAskedLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPShiftAskedVWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateVCNLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, EquipmentVcnIndentVWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCargoManningScaleLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPVCNWiseCargoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpWorkingZone
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpWorkingZone(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateWorkingZoneLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ZoneEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateAgentLookup(params);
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
	* Method Name:			lookUpBerth
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpBerth(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateBerthLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationPositionEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpModeOfOperation
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpModeOfOperation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateModOfOperationLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPModeOfOperationZoneBViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpSpecialOperation
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpTypeOfOperation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateTypeOfOperationLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPTypeOfOperationZoneBViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCommodity
	* Date of Creation:		14-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCommodity(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCommodityLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPCommodityDatumEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVCNForIndent
	* Date of Creation:		19-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVCNForIndent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVCNForIndent(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AdvanceLevyChargeVCNForIndentViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	
	/*********************************************************************
	*
	* Method Name:			checkLevy
	* Date of Creation:		07-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String checkLevy(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		bean=((CasualLabourRequisitionAction) actn).getBean();
		String vcn=bean.getVcn();
		String stevadore=bean.getStevedor_agent();
		String shippingAgent=bean.getSa_agent();
		String ret = (String) objLocalRemote.checkLevy(new String[]{vcn,stevadore,shippingAgent});
		if(ret.equals(""))
		{
			ControllerUtil.setPageErrorMessage(request, "Levy is not Available. So you can not procced.");
			((CasualLabourRequisitionAction) actn).setBean(null);
		}
		return "add"; // Forward name
	}
	
	public CHLPAgentIndentHeaderEBean getBean() {
		return bean;
	}

	public void setBean(CHLPAgentIndentHeaderEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getTypeOfIndentDesc() {
		return typeOfIndentDesc;
	}

	public void setTypeOfIndentDesc(ArrayList<CntCombo> typeOfIndentDesc) {
		this.typeOfIndentDesc = typeOfIndentDesc;
	}

	public ArrayList<CntCombo> getIsReliverDesc() {
		return isReliverDesc;
	}

	public void setIsReliverDesc(ArrayList<CntCombo> isReliverDesc) {
		this.isReliverDesc = isReliverDesc;
	}

	public ArrayList<CntCombo> getHookPointDesc() {
		return hookPointDesc;
	}

	public void setHookPointDesc(ArrayList<CntCombo> hookPointDesc) {
		this.hookPointDesc = hookPointDesc;
	}

	public ArrayList<CntCombo> getDustAllowDesc() {
		return dustAllowDesc;
	}

	public void setDustAllowDesc(ArrayList<CntCombo> dustAllowDesc) {
		this.dustAllowDesc = dustAllowDesc;
	}

	public ArrayList<CntCombo> getCraneAllowDesc() {
		return craneAllowDesc;
	}

	public void setCraneAllowDesc(ArrayList<CntCombo> craneAllowDesc) {
		this.craneAllowDesc = craneAllowDesc;
	}

	
}
