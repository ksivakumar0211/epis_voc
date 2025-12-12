/*********************************************************************
*
* File  Name:				VoyageRegApprAction.java
* Date of Creation:		    14-MAY-2012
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

package controller.vessel.transaction.vesselConversion;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.transaction.vesselConversion.IVesselConversionSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselConversionAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Vessel.Transaction.Voyage Conversion.Add";
	private static final String EDIT_PAGE_NAME ="Vessel.Transaction.Voyage Conversion.Edit";	
	private static final String SHOW_PAGE_NAME ="Vessel.Transaction.Voyage Conversion.Show";
	private static final String VIEW_PAGE_NAME ="Vessel.Transaction.Voyage Conversion.View";
	
	
	IVesselConversionSBeanGeneric objLocalRemote = null;
	
	
	private String sysDate = ModelUtil.dateTimeHHMMSSYYYYToString(new Date());	
	private CALINVEBean bean;
	public ArrayList<CntCombo> getVoyageStatusDesc1() {
		return voyageStatusDesc1;
	}
	public void setVoyageStatusDesc1(ArrayList<CntCombo> voyageStatusDesc1) {
		this.voyageStatusDesc1 = voyageStatusDesc1;
	}
	private ArrayList<CntCombo> voyageStatusDesc,voyageStatusDesc1;
	
	
	
	public CALINVEBean getBean() {
		return bean;
	}
	public void setBean(CALINVEBean bean) {
		this.bean = bean;
	}
	
	
	
	// Default Constructor
	public VesselConversionAction() {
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
		voyageStatusDesc = new ArrayList<CntCombo>();
		voyageStatusDesc1 = new ArrayList<CntCombo>();
		
		voyageStatusDesc.add(new CntCombo("F", "Foreign"));
		voyageStatusDesc.add(new CntCombo("C", "Coastal"));
		
		voyageStatusDesc1.add(new CntCombo(" ", " "));
		voyageStatusDesc1.add(new CntCombo("F", "Foreign"));
		voyageStatusDesc1.add(new CntCombo("C", "Coastal"));
		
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
	
	private IVesselConversionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselConversionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselConversionSBeanGeneric) obj;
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
			((VesselConversionAction) actn).setBean(ret);			
		}
			
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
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
		
		//added by priyanka as per mail @ 21.06.2013 for resolving a bug :starts //
		CALINVEBean bean = new CALINVEBean();
		bean.setConv_date(new Date()); 
		((VesselConversionAction) actn).setBean(bean);
		//added by priyanka as per mail @ 21.06.2013 for resolving a bug :ends //
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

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
			bean = ((VesselConversionAction) actn).getBean();
		}
		
		String page=request.getParameter("page");
		CALINVEBean beanForUpdate = (CALINVEBean) objLocalRemote.getRecordByCalInvAndMaxAmandmentNumber(bean.getCalinv_vcn());
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		beanForUpdate.setConv_date_s(bean.getConv_date_s());
		beanForUpdate.setRemarks(bean.getRemarks());
		beanForUpdate.setApproved_reject_by(sesInfo.getUserInfo().getUser_id());
		beanForUpdate.setApproved_reject_on(new Date());
		beanForUpdate.setGrt_mt(bean.getGrt_mt());
		beanForUpdate.setVessel_name(bean.getVslName());
		beanForUpdate.setStatus_foreign_coastal(bean.getStatus_foreign_coastal());
		
//		Priyanka added as per instruction of suvashish da @ 03.04.2013 //
		beanForUpdate.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		Object ret = objLocalRemote.updateVesselConversion(beanForUpdate);
	
	if (((String[])ret)[0].equals("success"))
	{
		if(page.equals("add"))
		{
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		ControllerUtil.setPageSuccessMessage(request,"Voyage Conversion process completed successfully");
		((VesselConversionAction) actn).setBean(null);
		return "add";
		}
		else
		{
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			ControllerUtil.setPageSuccessMessage(request,"Voyage Conversion modified successfully");
			((VesselConversionAction) actn).setBean(null);
			return "show";
			
		}
	} else {
		if(page.equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);		
			return "add";
			
		}else{
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);		
			return "show";
		}
		
			
	}
	
	
		}catch(Exception e){e.printStackTrace();}
	
	return ""; // Forward name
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
			((VesselConversionAction) actn).setBean(ret);			
		}
		
		
	
		ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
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
		ArrayList ret = (ArrayList) objLocalRemote.populateAgentCodeLookUp(null);
		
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
//		ArrayList ret = (ArrayList) objLocalRemote.getAllActiveVesselNumber();//Priyanka added as per instruction of suvashish da @ 03.04.2013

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
			bean = ((VesselConversionAction) actn).getBean();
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
			 
			/* if (bean.getAgentName2() == null ||bean.getAgentName2() .length() <= 0) {
					addFieldError("bean.agentName2","Converted Shipping Agent is required.");
					found = true;
				}*/
			 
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
		String status_foreign_coastal=ControllerUtil.getFieldValueFrmFilteredSearch("status_foreign_coastal",request);
		if(status_foreign_coastal.equalsIgnoreCase("Foreign") ||status_foreign_coastal.equalsIgnoreCase("Foreig")
				|| status_foreign_coastal.equalsIgnoreCase("Forei") ||status_foreign_coastal.equalsIgnoreCase("Fore")
				||status_foreign_coastal.equalsIgnoreCase("For")||status_foreign_coastal.equalsIgnoreCase("Fo")
				||status_foreign_coastal.equalsIgnoreCase("F"))
		{
			status_foreign_coastal="F";
		}
		else
			if(status_foreign_coastal.equalsIgnoreCase("Coastal")||status_foreign_coastal.equalsIgnoreCase("Coasta") 
					||status_foreign_coastal.equalsIgnoreCase("Coast") ||status_foreign_coastal.equalsIgnoreCase("Coas")
					||status_foreign_coastal.equalsIgnoreCase("Coa")||status_foreign_coastal.equalsIgnoreCase("Co")
					||status_foreign_coastal.equalsIgnoreCase("C"))
			{
				status_foreign_coastal="C";
			}
			else
			{
				status_foreign_coastal="";
			}
			
		String status_foreign_coastal_reg= ControllerUtil.getFieldValueFrmFilteredSearch("status_foreign_coastal_reg",request);
		if(status_foreign_coastal_reg.equalsIgnoreCase("Foreign") ||status_foreign_coastal_reg.equalsIgnoreCase("Foreig")
				|| status_foreign_coastal_reg.equalsIgnoreCase("Forei") ||status_foreign_coastal_reg.equalsIgnoreCase("Fore")
				||status_foreign_coastal_reg.equalsIgnoreCase("For")||status_foreign_coastal_reg.equalsIgnoreCase("Fo")
				||status_foreign_coastal_reg.equalsIgnoreCase("F"))
		{
			status_foreign_coastal_reg="F";
		}
		else
			if(status_foreign_coastal_reg.equalsIgnoreCase("Coastal")||status_foreign_coastal_reg.equalsIgnoreCase("Coasta") 
					||status_foreign_coastal_reg.equalsIgnoreCase("Coast") ||status_foreign_coastal_reg.equalsIgnoreCase("Coas")
					||status_foreign_coastal_reg.equalsIgnoreCase("Coa")||status_foreign_coastal_reg.equalsIgnoreCase("Co")
					||status_foreign_coastal_reg.equalsIgnoreCase("C"))
			{
				status_foreign_coastal_reg="C";
			}
			else
			{
				status_foreign_coastal_reg="";
			}
		String conv_date_s= ControllerUtil.getFieldValueFrmFilteredSearch("conv_date_s",request);
		String remarks= ControllerUtil.getFieldValueFrmFilteredSearch("remarks",request);
		

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				vesselNm,
				status_foreign_coastal,
				status_foreign_coastal_reg,
				conv_date_s,
				remarks,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList<CALINVEBean> ret = (ArrayList<CALINVEBean>) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CALINVEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	public ArrayList<CntCombo> getVoyageStatusDesc() {
		return voyageStatusDesc;
	}
	public void setVoyageStatusDesc(ArrayList<CntCombo> voyageStatusDesc) {
		this.voyageStatusDesc = voyageStatusDesc;
	}
	
}