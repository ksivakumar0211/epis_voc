package controller.railwayOperation.transaction.gatePassRequisition;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.railwayStation.RailwayStationEBean;
import model.railwayOperation.transaction.gatePassRequisition.IGatePassRequisitionSBeanGeneric;


import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingEBean;
import model.railwayOperation.transaction.railReceipt.WagonEBean;
import model.railwayOperation.transaction.rakeDeparture.GatePassRakeEBean;
import model.railwayOperation.transaction.rakeDeparture.GatePassRakeHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.ImportExportApplicationViewEBean;
import model.view.PortVesselInfoViewEBean;


import controller.common.pageControl.CntCombo;
import controller.railwayOperation.transaction.assesment.AssesmentAction;
import controller.railwayOperation.transaction.railReceipt.RailReceiptAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class GatePassRequisitionAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;

	IGatePassRequisitionSBeanGeneric objLocalRemote = null;
	
	//Added by Soumita//
	private static final String ADD_PAGE_NAME="Railway Operation.Transaction.Request For Rail Assessment Charges.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Transaction.Request For Rail Assessment Charges.Edit";
	private static final String SHOW_PAGE_NAME="Railway Operation.Transaction.Request For Rail Assessment Charges.Show";
	//Adding ends//
	
	private GatePassRakeHdrEBean bean;
	private GatePassRakeEBean detailBean;
	private ArrayList<CntCombo> gateInOutFlagDesc;
	
	public GatePassRequisitionAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	
	public String populateDropDown() 
	{	
		//gateInOutFlagDesc = new ArrayList<CntCombo>();
		
		gateInOutFlagDesc = new ArrayList<CntCombo>();
		gateInOutFlagDesc.add(new CntCombo("I", "Gate IN"));
		gateInOutFlagDesc.add(new CntCombo("O", "Gate OUT"));
		
		return null;

	}
	
	
	

	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.railwayOperation.transaction.gatePassRequisition.IGatePassRequisitionSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IGatePassRequisitionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GatePassRequisitionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGatePassRequisitionSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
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
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String gate_pass_no = request.getParameter("gate_pass_no_rs");
		String agent_cd = request.getParameter("agent_cd_rs");
		String gate_pass_sub_date = request.getParameter("gate_pass_sub_date_rs");
		String gate_pass_accp_date = request.getParameter("gate_pass_accp_date_rs");
		
		if(gate_pass_no == null)
		{
			gate_pass_no = "";
		}
		if(agent_cd == null)
		{
			agent_cd = "";
		}
		if(gate_pass_sub_date == null)
		{
			gate_pass_sub_date = "";
		}
		if(gate_pass_accp_date == null)
		{
			gate_pass_accp_date = "";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				gate_pass_no,
				agent_cd,
				gate_pass_sub_date,
				gate_pass_accp_date,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,GatePassRakeHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVesselNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNumber(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortVesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return ControllerUtil.multiEntrySetForward(request, "add"); 
	}
	
	//Look Ups Starts
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		22-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgent(null);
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
	* Method Name:			lookUpRakeNumber
	* Date of Creation:		22-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookUpRakeNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpRakeNumber(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, RakeGenerationHdrEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDestination
	* Date of Creation:		22-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpDestination(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpDestination(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, RailwayStationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpFromORCode
	* Date of Creation:		22-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpFromORCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpFromORCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, OwingRailwayEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpToORCode
	* Date of Creation:		22-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpToORCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpToORCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, OwingRailwayEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	//Look Ups Ends
	
	
	
	//Detail starts
	/*********************************************************************
	*
	* Method Name:			okClickAddDetail
	* Date of Creation:		13-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//		ControllerUtil.setActiveTag(request, "2");
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForDetail
	* Date of Creation:		13-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		detailBean = ((GatePassRequisitionAction) actn).getDetailBean();
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"detailGrid",request,
				GatePassRakeEBean.class.getName(),null,null,null);// M.E.
		
		((GatePassRequisitionAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetail
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on CargoList page
	*
	********************************************************************/
	public String onGridClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		
		ControllerUtil.multiEntryGet(actn, ((GatePassRequisitionAction)actn).getDetailBean(), "detailGrid", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		String[] gridIds=null;
		String[] ebeanClassName= null;
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			if(ControllerUtil.multiEntryGetForward(request).equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditDetail
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDetail
	* Date of Creation:		13-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Cargo Edit Page
	*
	********************************************************************/	
	public String onGridDeleteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
	ControllerUtil.multiEntryDelete(actn, GatePassRakeEBean.class, "detailGrid", "bean", request);//M.E.
	ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	
	String strPKs = (String) request.getParameter("pk");
	StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
	String[] pkValArry = new String[stPkValues.countTokens() + 1];
	Object ret = null;
	
	if(pkValArry.length > 1)
	{
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
					
		pkValArry[i] = "GatePassRakeEBean";
		
		ret = objLocalRemote.deleteDetail(pkValArry);
	}
	
	if (ret == null || ((String[])ret)[0].equals("success"))
	{
		ArrayList al = new ArrayList();
		al.add("Placement For Loading Detail Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		
	} 
	else
	{
		ArrayList al = new ArrayList();
		al.add("Cannot Delete Placement For Loading Detail");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
	}
	
	ControllerUtil.setActiveTag(request, "1");
	
	
	return ControllerUtil.multiEntryGetForward(request);
	}
	
	//Detail Ends
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
			bean = ((GatePassRequisitionAction)actn).getBean();
		ControllerUtil.setAuditInfo(request, bean);
		ArrayList<GatePassRakeEBean> all =ControllerUtil.multiEntryCollectAll("detailGrid",request);
		bean.setDetailList(all);
		
		Object ret = null;
		ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Gate Pass Generation is done Successfully. Generated Gate Pass Number is <br> <table><tr><td><b><font size=\"2\" color=\"blue\">"+((Object[]) ret)[1]+"</td></tr></table></font></b>");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		((GatePassRequisitionAction) actn).setBean(null);
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
		
	
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-AUG-2011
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
			bean = ((GatePassRequisitionAction) actn).getBean();
		}		
		GatePassRakeHdrEBean oldBean = (GatePassRakeHdrEBean) objLocalRemote.getByPK(bean.getGate_pass_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		// Cargo Details
		ArrayList<GatePassRakeEBean> detailList = ControllerUtil.multiEntryCollectAll("detailGrid",request);// M.E. ************************
		bean.setDetailList(detailList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Placement For Loading Modified Successfully");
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
	* Method Name:			edit
	* Date of Creation:		14-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		GatePassRakeHdrEBean ret = (GatePassRakeHdrEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((GatePassRequisitionAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDetailList().toArray(), GatePassRakeEBean.class.getName());
		ret.setDetailList(null);
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "detailGrid",detailList,GatePassRakeEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("detailGrid", request, detailList,actn);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-JULY-2012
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
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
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
		// TODO Auto-generated method stub
		
		//Soumita starts adding//
		
		String vTask = (String) request.getParameter("task");
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
		return validateAddEdit(request, response, actn, "add");
		}
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
			if (vTask != null && vTask.equals("okClickAddDetail"))
			
			
		{
		return validateDetailForAddEdit(request, response, actn, "add");
		}
	
		/* ADD PAGE :: DETAIL VALIDATION ENDS */
		
				/* *****************************
				 * EDIT PAGE VALIDATION Starts *
				 * *****************************/
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
		return validateAddEdit(request, response, actn, "edit");
		}
		
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("okClickEditDetail"))
		{
		return validateDetailForAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean notInRange=false;
		boolean nan =false;
		boolean wrongFormat =false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((GatePassRequisitionAction) actn).getBean();
		}

		if (bean != null) 
		{
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Agent Code ' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent(),"Agent Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.agent",chkFldErrMsg);
				found = true;
			}
			/* 'Agent Code ' Field validation Ends */
			
			
			/* 'IA/EA Number ' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getIa_ea_no(),"IA/EA Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.ia_ea_no",chkFldErrMsg);
				found = true;
			}
			/* 'IA/EA Number' Field validation Ends */
			
			/* 'Gate Pass Submission Date ' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_pass_sub_date(),"Gate Pass Submission Date","MD",null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.gate_pass_sub_date_s",chkFldErrMsg);
				found = true;
			}
			/* 'Gate Pass Submission Date ' Field validation Ends */
			
			/* 'Gate Pass Acceptance Date ' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_pass_accp_date(),"Gate Pass Acceptance Date","MD$GUD",bean.getGate_pass_sub_date(),"Gate Pass Submission Date"); 
			if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.gate_pass_accp_date_s",chkFldErrMsg);
					found = true;
					}
			/* 'Gate Pass Acceptance Date ' Field validation Ends */
			
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
			
			
			//************************************************
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		 if(Integer.parseInt(bean.getAvailable_wagon_no())<Integer.parseInt(bean.getNo_of_wagon()))
		 {
			 try {
				ControllerUtil.setPageErrorMessage(request, "Can't Generate Gate Pass. No of Wagon is not available ");
				found = true;
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 }
		
		/* ~~~~~~~~~~~~~~~~~~~~~
		 * Detail Validations :: 
		 * ~~~~~~~~~~~~~~~~~~~~~
		 * The following parts Validates that atleast one record exists for each detail,
		 * When the User Wants to Submit the record Permanently...
		 * ------------------------------------------------------------------------------*/
		if(bean.getAgent_cd()!= null)
		{				
			try {
				@SuppressWarnings("rawtypes")
				ArrayList detailList = ControllerUtil.multiEntryCollectAll("detailGrid",request);// M.E. ************************
				
				
				if(detailList.size() <= 0) /* Detail Validations */
				{
					if(bean.getAgent_cd() == null || bean.getAgent_cd().length() <= 0)
					{
						ControllerUtil.setActiveTag(request, "0");
					}
					else
					{
					   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Detail ");
										
					   ControllerUtil.setActiveTag(request, "1");
					   found = true;
					}
				}
				
	
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		/* Detail Validations */
             
		if (found)
		{		
			String[] gridIds={"detailGrid"};
			String[] ebeanClassName={WagonEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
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
	* Method Name:			lookUpIaEaNumnber
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpIaEaNumnber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpIaEaNumnber(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ImportExportApplicationViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateDetailForAddEdit
	* Date of Creation:		09-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateDetailForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean=((GatePassRequisitionAction) actn).getBean();
			detailBean = ((GatePassRequisitionAction) actn).getDetailBean();
		}

		if (detailBean != null)
		{
			/* 'Rake Number' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getRake_no(),"Rake Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("detailBean.rake_no",chkFldErrMsg);
				found = true;
			}
			/* 'Rake Number' Field validation Ends */
			
			/* 'From Owing Code' Field Validation Starts */
			
		/*	chkFldErrMsg = ValidateUtil.chkFld(detailBean.getFrom_or_cd(),"From Owing Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("detailBean.from_or_cd",chkFldErrMsg);
				found = true;
			}*/
			/* 'From Owing Code' Field validation Ends */
			
			/* 'To Owing Code' Field Validation Starts */
			
		/*	chkFldErrMsg = ValidateUtil.chkFld(detailBean.getTo_or_cd(),"To Owing Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("detailBean.to_or_cd",chkFldErrMsg);
				found = true;
			}*/
			/* 'To Owing Code' Field validation Ends */
		
			
			/*'Origin/Destination Station' Field Validation Starts */
			
				chkFldErrMsg = ValidateUtil.chkFld(detailBean.getDestination_stn(),"Origin/Destination Station","M");
				if (chkFldErrMsg != null) {				
					addFieldError("detailBean.destination_stn",chkFldErrMsg);
					found = true;
				}
				/* ''Origin/Destination Station' Field validation Ends */
				
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"wagon_grid_id"};
			String[] ebeanClassName={WagonEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	//Soumita ends adding//
	
	
	/*********************************************************************
	 *
	 * Method Name:			ajaxCall
	 * Date of Creation:		28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				Get records through ajax call
	 *
	 ********************************************************************/

	public Object ajaxCall(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		String rake_no=request.getParameter("rake_no");
		String agent_cd=request.getParameter("agent_cd");
		String gate_pass_type = request.getParameter("gate_in_gate_out_pass_flag");
		String returnData=null; 
				
		
		String result= (String) objLocalRemote.getWagonNumberStatus(rake_no,agent_cd,gate_pass_type);
		
		System.out.println("No of Wagon Return is --->"+result);

		returnData= result;
		
		ControllerUtil.setAjaxReturnData(request,response,returnData);
		return "ajaxReturn";
	}
	
	
	
	public GatePassRakeHdrEBean getBean() {
		return bean;
	}

	public void setBean(GatePassRakeHdrEBean bean) {
		this.bean = bean;
	}

	public GatePassRakeEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(GatePassRakeEBean detailBean) {
		this.detailBean = detailBean;
	}

	public IGatePassRequisitionSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IGatePassRequisitionSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}


	public ArrayList<CntCombo> getGateInOutFlagDesc() {
		return gateInOutFlagDesc;
	}


	public void setGateInOutFlagDesc(ArrayList<CntCombo> gateInOutFlagDesc) {
		this.gateInOutFlagDesc = gateInOutFlagDesc;
	}

}
