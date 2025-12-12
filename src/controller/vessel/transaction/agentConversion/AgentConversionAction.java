/*********************************************************************
*
* File  Name:				AgentConversionAction.java
* Date of Creation:		    02-JUNE-2012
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

package controller.vessel.transaction.agentConversion;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.transaction.agentConversion.IAgentConversionSBeanGeneric;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AgentConversionAction extends CommonActionHandler{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Vessel.Transaction.Agent Conversion.Add";
	private static final String EDIT_PAGE_NAME ="Vessel.Transaction.Agent Conversion.Edit";	
	private static final String SHOW_PAGE_NAME ="Vessel.Transaction.Agent Conversion.Show";
	private static final String VIEW_PAGE_NAME ="Vessel.Transaction.Agent Conversion.View";
	
	
	IAgentConversionSBeanGeneric objLocalRemote = null;
	
	
	private String sysDate = ModelUtil.dateTimeHHMMSSYYYYToString(new Date());	
	private CALINVEBean bean;
	private String prevAgentCode;
	
	
	
	public CALINVEBean getBean() {
		return bean;
	}
	public void setBean(CALINVEBean bean) {
		this.bean = bean;
	}
	
	
	
	// Default Constructor
	public AgentConversionAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IAgentConversionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AgentConversionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAgentConversionSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		02-JUNE-2012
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
	* Method Name:			show
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		@SuppressWarnings("unused")
		String[] obArry = {
			sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CALINVEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request,SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			showGrid
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in grid of show page
	*
	********************************************************************/	
	
	public String showGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
		CALINVEBean ret = (CALINVEBean) objLocalRemote.getByPK(pkValArry);
		String calinv=ret.getCalinv_vcn();
		String amendment=ret.getCalinv_amendment_number();
		
		ArrayList retList = (ArrayList) objLocalRemote.getPreviousRecordByVcnForShowGrid(calinv);
		
		if (actn != null)
		{
			ControllerUtil.setShowPageGridData(request,null,retList,CALINVEBean.class.getName());
			((AgentConversionAction) actn).setBean(ret);			
		}
		
		
	
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		return "edit";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
//	commented by priyanka as per mail @ 21.06.2013 for resolving a bug :starts //
//		Date sysdate= new Date();
//		DateFormat formatter = new java.text.SimpleDateFormat("dd-mm-yyyy HH:mm");
//		String sysdt=formatter.format(sysdate);
//		commented by priyanka as per mail @ 21.06.2013 for resolving a bug :ends //
		CALINVEBean calinvBean = new CALINVEBean();
		calinvBean.setConv_date(new Date()); //added by priyanka as per mail @ 21.06.2013 for resolving a bug //
//		calinvBean.setConv_date_s(sysdt); //commented by priyanka as per mail @ 21.06.2013 for resolving a bug //
		((AgentConversionAction) actn).setBean(calinvBean);

		return "add";
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		try{
		if (actn != null) {
			bean = ((AgentConversionAction) actn).getBean();
		}
		
		
		CALINVEBean beanForUpdate = (CALINVEBean) objLocalRemote.getRecordByCalInvAndMaxAmandmentNumber(bean.getCalinv_vcn());
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();
	
		
		beanForUpdate.setConv_date_s(bean.getConv_date_s());
		beanForUpdate.setAgent_code(bean.getAgent_code());
		beanForUpdate.setRemarks(bean.getRemarks());
		beanForUpdate.setApproved_reject_by(sesInfo.getUserInfo().getUser_id());
		beanForUpdate.setApproved_reject_on(new Date());
		
		// Priyanka added as per instruction of suvashish da @ 03.04.2013//
		beanForUpdate.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		Object ret = objLocalRemote.updateAgentConversion(beanForUpdate);
	
	if (((String[])ret)[0].equals("success"))
	{	
		ControllerUtil.setPageSuccessMessage(request,
				"Agent Conversion process completed successfully");
	} else {
		ControllerUtil.setPageErrorMessage(request, "Error:"
				+ ((Object[]) ret)[1]);			
	}
	((AgentConversionAction) actn).setBean(null);
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}catch(Exception e){e.printStackTrace();}
	
	return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
		CALINVEBean ret = (CALINVEBean) objLocalRemote.getByPK(pkValArry);
		String calinv=ret.getCalinv_vcn();
		String amendment=ret.getCalinv_amendment_number();
		
		ArrayList retList = (ArrayList) objLocalRemote.getPreviousRecordByVcnAndAmendment(calinv,amendment);
		
		if (actn != null)
		{
			ControllerUtil.setShowPageGridData(request,null,retList,CALINVEBean.class.getName());
			((AgentConversionAction) actn).setBean(ret);			
		}
		
		
	
		ControllerUtil.setPageName(request,VIEW_PAGE_NAME);
		return "edit";
		
		
		
	}
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgentCode
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpAgentCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings(value = "rawtypes")
		String params=(String) request.getParameter("paramLists");
		String []pArr=params.split(",");
		
		ArrayList ret = (ArrayList) objLocalRemote.populateAgentCodeLookUp(pArr[1]);
		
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
	* Method Name:			getAllActiveVesselNumber
	* Date of Creation:		02-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Vessel Number.
	*
	********************************************************************/	
	
	public String getAllActiveVesselNumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("rawtypes")
		
//		ArrayList ret = (ArrayList) objLocalRemote.getAllActiveVesselNumber(); //Priyanka added as per instruction of suvashish da @ 03.04.2013

		//Priyanka added as per instruction of suvashish da @ 03.04.2013:starts
		
		String params=(String) request.getParameter("paramLists"); 
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList ret = (ArrayList) objLocalRemote.getAllActiveVesselNumber(new Object[]{params,zoneId});
		
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:ends
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CALINVEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

		
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		06-JUNE-2012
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
		
		 /************** Add Page **************/ 
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		
		 /************** Edit Page **************/ 
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		06-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
	private Object validateAddEdit(HttpServletRequest request,HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		if (actn != null)
		{
			bean = ((AgentConversionAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Vessel Number' Field validation Starts */
			if (bean.getVessel_number() == null || bean.getVessel_number() .length() <= 0) {
				addFieldError("bean.vessel_number","Vessel Number is required.");
				found = true;
			}
			/* 'Vessel Number' Field validation End */
			
			/* 'Converted Shipping Agent' Field validation Starts */
			 
			 if (bean.getAgentName2() == null ||bean.getAgentName2() .length() <= 0) {
					addFieldError("bean.agentName2","Converted Agent is required.");
					found = true;
				}
			 
			 /* 'Converted Shipping Agent' Field validation End */
			 
			 /* 'Converted date' Field validation Starts */
			 if (bean.getConv_date_s() == null || bean.getConv_date_s().length() <= 0) {
					addFieldError("bean.conv_date_s","Converted date is required.");
					found = true;
				}
				/*if (bean.getConv_date() != null && bean.getConv_date().before(new Date()) ) {
					addFieldError("bean.conv_date_s","Converted date should not be before the system date.");
					found = true;
				}*/
			
				 /* 'Converted date' Field validation End */
			
									
		}
		
		if (found)
		{	
		
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			else if(pageName.equals("edit"))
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
	
	
	
	public String getSysDate() {
		return sysDate;
	}
	public void setSysDate(String sysDate) {
		this.sysDate = sysDate;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		13-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/


	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vesselNo= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_number",request);
		String vesselNm =ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
//		String calinvVcn=ControllerUtil.getFieldValueFrmFilteredSearch("calinv_vcn",request);
//		String vesselTypeNm= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_type_name",request);
//		String imo= ControllerUtil.getFieldValueFrmFilteredSearch("imo_number",request);
		String agentNm= ControllerUtil.getFieldValueFrmFilteredSearch("agentName",request);
		String convAgentNm= ControllerUtil.getFieldValueFrmFilteredSearch("convAgentName",request);
		String conv_date_s= ControllerUtil.getFieldValueFrmFilteredSearch("conv_date_s",request);
		String remarks= ControllerUtil.getFieldValueFrmFilteredSearch("remarks",request);

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				vesselNm,
//				calinvVcn,
//				vesselTypeNm,
//				imo,
				agentNm,
				convAgentNm,
				conv_date_s,
				remarks,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CALINVEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	public String getPrevAgentCode() {
		return prevAgentCode;
	}
	public void setPrevAgentCode(String prevAgentCode) {
		this.prevAgentCode = prevAgentCode;
	}
	
	
}