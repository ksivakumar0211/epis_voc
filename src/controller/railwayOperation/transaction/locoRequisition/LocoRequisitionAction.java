package controller.railwayOperation.transaction.locoRequisition;
/*********************************************************************
*
* File  Name:				LocoRequisitionAction.java
* Date of Creation:		    23-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Levy Page's request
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
**/


import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.railwayOperation.master.railwayStation.RailwayStationEBean;
import model.railwayOperation.transaction.locoRequisition.ILocoRequisitionSBeanGeneric;
import model.railwayOperation.transaction.locoRequisition.LocoRequisitionEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.view.ImportExportApplicationViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class LocoRequisitionAction  extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;

	private static final String REPORT_PAGE_NAME = "Railway Operation.Reports.Loco Requisition";
	
	ILocoRequisitionSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;     // Generate Combo for Active Flag
	
	private LocoRequisitionEBean bean;
	private String sysDate = ModelUtil.dateTimeToString(new Date());
	
	public LocoRequisitionAction () {
		super();
		objLocalRemote = getSBean();
		populateDropDown();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	

	public String populateDropDown() {
		
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.levy.ILevySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILocoRequisitionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LocoRequisitionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILocoRequisitionSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		@SuppressWarnings("unused")
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,LocoRequisitionEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Loco Requisition.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Loco Requisition.Add");		

		return "add";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		if (actn != null) {
			bean = ((LocoRequisitionAction) actn).getBean();
			
		}

		ControllerUtil.setAuditInfo(request, bean);
		
		//Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
		 
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Loco Requisition Added Successfully. Generated Loco Indent Number is : <b><font size=\"2\" color=\"blue\">"+((Object[]) ret)[1]+"</font></b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((LocoRequisitionAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Loco Requisition.Add");
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		LocoRequisitionEBean ret = (LocoRequisitionEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((LocoRequisitionAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Loco Requisition.Edit");
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		23-MAY-2012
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
			bean = ((LocoRequisitionAction) actn).getBean();
		}
		LocoRequisitionEBean oldBean = (LocoRequisitionEBean) objLocalRemote.getByPK(bean.getLoco_ind_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		
				///Added for ZONE-Id
				ControllerUtil.setAuditInfo(request, bean);
			
				 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
				 bean.setZone_id(zoneID);		
				///End
				 
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Loco Requisition Modified Successfully");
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
	* Method Name:			execute
	* Date of Creation:		23-MAY-2012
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
	* Date of Creation:		23-MAY-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		23-MAY-2012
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
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,LocoRequisitionEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupStationCode
	 * Date of Creation:        23-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Vessel Number.
	 * 
	 ********************************************************************/

	@SuppressWarnings("unchecked")
	public String lookupStationCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String paramLists = (String) request.getParameter("paramLists");
		// this paramLists contains the comma seperated paramLists value

		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupStationCode(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						RailwayStationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	/*********************************************************************
	 * 
	 * Method Name: 			lookupAgent
	 * Date of Creation:        23-MAY-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Vessel Number.
	 * 
	 ********************************************************************/

	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String paramLists = (String) request.getParameter("paramLists");
		// this paramLists contains the comma separated paramLists value

		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAgent(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	
	
	public String lookUpForVslDtl(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpForVslDtl(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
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
	* Method Name:			validateAddEdit
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Loco Requisition.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean notInRange=false;
		boolean nan =false;	
		boolean wrongFormat =false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((LocoRequisitionAction) actn).getBean();
		}

		if (bean != null) {
			
			 /***************************************
			 * Mandatory Field Validation Starts 
			 * ***************************************/
//			String s= ModelUtil.dateYYYYToString(new Date());
			 //'Indent Acceptance Date' Field validation Starts 
			chkFldErrMsg = ValidateUtil.chkFld(bean.getInd_acp_ts(),"Indent Acceptance Date","MD$GUD",bean.getInd_sub_ts(),"Indent Submission Date"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.ind_acp_ts_s",chkFldErrMsg);
					found = true;
					}
			 //'Indent Acceptance Date' Field validation End
			
			//'Indent Submission Date' Field validation Starts 
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getInd_sub_ts(),"Indent Submission Date","MD",null,null); 
			if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.ind_sub_ts_s",chkFldErrMsg);
					found = true;
					}
			 //'Indent Submission Date' Field validation End
			// Loco Number mandatory test --Start--
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLoco_no(),"Loco Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.loco_no",chkFldErrMsg);
				found = true;
			}
			//----End-----
			 //'Agent Code' Field validation Starts 
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_cd(),"Agent Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.agent_cd",chkFldErrMsg);
				found = true;
			}
			 //'Agent Code' Field validation End 
			
			 //'Cargo Quantity' Field validation Starts 

			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_qty(),"Cargo Quantity","MPF#10,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cargo_qty",chkFldErrMsg);
				found = true;
			}
			 //'Cargo Quantity' Field validation End 
			
			 //'Loco Hire Date' Field validation Starts 
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLoco_hire_ts(),"Loco Hire Date","MD$GUD",bean.getInd_acp_ts(),"Indent Acceptance Date"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.loco_hire_ts_s",chkFldErrMsg);
					found = true;
					}
			 //'Loco Hire Date' Field validation End
			
			//--Vessel mandatory start----
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}
			//-- vessel mandatory ends----
			
			
			 //'Loco Release Date' Field validation Starts 
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getLoco_rel_ts(),"Loco Release Date","MD$GUD",bean.getLoco_hire_ts(),"Loco Hire Date");
					 if (chkFldErrMsg != null)
					 {
					addFieldError("bean.loco_rel_ts_s",chkFldErrMsg);
					found = true;
					}*/
			 //'Loco Release Date' Field validation End

			if(pageName.equals("add"))
			ControllerUtil.setPageName(request, "Railway Operation.Transaction.Loco Requisition.Add");
		else
			ControllerUtil.setPageName(request, "Railway Operation.Transaction.Loco Requisition.Edit");
	        }
	
		if (found)
		{	
			try {
				showForAdd(request, response);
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

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public LocoRequisitionEBean getBean() {
		return bean;
	}

	public void setBean(LocoRequisitionEBean bean) {
		this.bean = bean;
	}

	public String getSysDate() {
		return sysDate;
	}

	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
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
	
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String locoIndNo= request.getParameter("loco_ind_no_rs");
		String indAcpTs_s= request.getParameter("ind_acp_ts_s_rs");
		String indSubTs_s= request.getParameter("ind_sub_ts_s_rs");
		String agentCd = request.getParameter("agentCd_rs");
		String cargoQty= request.getParameter("cargo_qty_rs");
		String locoHireTs_s= request.getParameter("loco_hire_ts_s_rs");
		String locoRelTs_s= request.getParameter("loco_rel_ts_s_rs");
		String delFlagDesc= request.getParameter("delFlagDesc_rs");
		
		
		if(locoIndNo == null)
		{
			locoIndNo = "";
		}
		if(indAcpTs_s == null)
		{
			indAcpTs_s = "";
		}
		if(indSubTs_s == null)
		{
			indSubTs_s = "";
		}
		if(agentCd == null)
		{
			agentCd = "";
		}
		if(cargoQty == null)
		{
			cargoQty = "";
		}
		if(locoHireTs_s == null)
		{
			locoHireTs_s = "";
		}
		if(locoRelTs_s == null)
		{
			locoRelTs_s = "";
		}
		if(delFlagDesc == null)
		{
			delFlagDesc = "";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				locoIndNo,
				indAcpTs_s,
				indSubTs_s,
				agentCd,
				cargoQty,
				locoHireTs_s,
				locoRelTs_s,
				delFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LocoRequisitionEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Railway Operation.Transaction.Loco Requisition.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			report
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String report(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		
		ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
		return "report";
	}

	/*********************************************************************
	 *
	 * Method Name:			lookUpCargo
	 * Date of Creation:		28-AUGUST-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				java.lang.String
	 * Purpose:				To display the Agent lookup table.
	 *
	 ********************************************************************/
	public String lookUpCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ArrayList ret = (ArrayList) objLocalRemote.lookUpCargo();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	
}

