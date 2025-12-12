/*********************************************************************
*
* File Name:				PermitTypeAction.java 
* Date of Creation:		    26-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Country Page's request 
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


package controller.portOperation.master.permitType;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.portOperation.master.permitType.IPermitTypeSBeanGeneric;
import model.portOperation.master.permitType.PermitTypeEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PermitTypeAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final String ADD_PAGE_NAME ="Port Operation.Master.Permit Type.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Master.Permit Type.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Master.Permit Type.Show";
	private static final long serialVersionUID = 1L;
	
	IPermitTypeSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> activeFlagDesc;
	private PermitTypeEBean bean;
	
	public ArrayList<CntCombo> getActiveFlagDesc() {
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(ArrayList<CntCombo> activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	public PermitTypeEBean getBean() {
		return bean;
	}
	public void setBean(PermitTypeEBean bean) {
		this.bean = bean;
	}
	
	
	// Default Constructor
	public PermitTypeAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		activeFlagDesc = new ArrayList<CntCombo>();
		
		activeFlagDesc.add(new CntCombo("Y", "Yes"));
		activeFlagDesc.add(new CntCombo("N", "No"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPermitTypeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PermitTypeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPermitTypeSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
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
//		//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,ExemptionEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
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
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((PermitTypeAction) actn).getBean();			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */  //Hard code has been blocked.
		/*bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());*/
		/* Hard Code End */
		Object ret = objLocalRemote.add(bean);
		
		// Duplicate checking starts for Permit Description in the table for Manual Entry 
//		Object ret = null;
//		Boolean val = objLocalRemote.duplicatePermitDescription(bean);
//		if(val){
//			ControllerUtil.setPageErrorMessage(request, "Permit Type Description is already Exist");
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//			return ControllerUtil.multiEntrySetForward(request, "add");
//		}
//		else {
//			ret = objLocalRemote.add(bean);
//		}
		// Duplicate checking ends for Permit Description in the table for Manual Entry
		
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Permit Type Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);			
		}
		
		((PermitTypeAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		PermitTypeEBean ret = (PermitTypeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((PermitTypeAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((PermitTypeAction) actn).getBean();
			/* Hard Code Start */
			//bean.setCreated_by("A0001");
			//bean.setCreated_on(new Date());
			/* Hard Code End */
		}
		PermitTypeEBean oldBean = (PermitTypeEBean) objLocalRemote.getByPK(bean.getPermit_type_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Permit Type Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				delete specified exemption 
	*
	********************************************************************/
//	  public String delete(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		String strPK = (String) request.getParameter("pk");
//		/*StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		int i = 0;
//		while (stPkValues.hasMoreTokens()) {
//			pkValArry[i++] = stPkValues.nextToken();
//		}*/
//
//		Object ob = (Object) strPK;
//		Object ret = objLocalRemote.delete(ob);       //ExemptionSBean delete() is invoked
//		if (ret == null) {
//			ControllerUtil.setPageSuccessMessage(request,
//					"Exemption Deleted Successfully ");
//		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);
//		}
//		//return editEmployee(request, response, actn, pkValArry[0]);
//		return show(request,response,actn);
//
//	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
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
	* Method Name:			showForAdd
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = { sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				//"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,PermitTypeEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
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
			return validateAdd(request, response, actn, "add");
		}
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((PermitTypeAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			
			
			/** 'Permit Type Code' Field validation Starts **/
			/*if (bean.getPermit_type_desc() == null || bean.getPermit_type_desc().length() <= 0) {
				addFieldError("bean.permit_type_desc","Permit Type Description is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPermit_type_desc(),"Permit Type Description","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.permit_type_desc",chkFldErrMsg);
				found = true;
			}else{
				Boolean val = objLocalRemote.duplicatePermitDescription(bean);
				if(val){
					String str = ValidateUtil.getValidateErrorMessage(bean.getPermit_type_desc(), "Permit Type Description", "UNIQUE");
					addFieldError("bean.permit_type_desc", str);
					found = true;
				}
			}
			/** 'Permit Type Code' Field validation Ends **/	
			
			/* 'Permit Amount' Decimal Field validation Starts */	        
	        /*if( bean.getPermit_amt() != null && bean.getPermit_amt().trim().length() > 0  )  //|| !bean.getExpected_draft().equals("")
			{
	        	try {
					Long var = Long.parseLong(bean.getPermit_amt());
					if(var < 0)
					{
						addFieldError("bean.permit_amt", "Please Enter positive value for Permit Amount");
						found = true;
					}
					else if(bean.getPermit_amt().length() > 8)
					{
						addFieldError("bean.permit_amt", "Please Enter maximum 8 digits for Numeric value");
						found = true;
					}
	        	}
				catch(Exception e){
		        try {
					Double expDouble = Double.parseDouble(bean.getPermit_amt());
					if(expDouble < 0.0)
					{
						addFieldError("bean.permit_amt", "Please Enter positive value for Permit Amount");
						found = true;
					}
					else
					{
						String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
						CharSequence inputStr = bean.getPermit_amt().toString();
				        //CharSequence inputStr = "write your input string that need to be validated";
				        Pattern pattern = Pattern.compile(rgString);
				        Matcher matcher = null;
				        matcher = pattern.matcher(inputStr);
			        
			        if (matcher.matches()) {
			            System.out.println("Matched");
			        } else {
			            System.out.println("Not Matched");
			            //addFieldError("bean.expected_draft","Please enter maximum 2 digit after Decimal point");
			            addFieldError("bean.permit_amt","Please enter in \"xxxxxxxx.xx\" Format for Decimal value");
						found = true;				
			        		}
						}
					}
					catch(NumberFormatException ex)
					{
						addFieldError("bean.permit_amt", "Please Enter a Decimal value for Permit Amount");
						found = true;
					}
				}	
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPermit_amt(),"Permit Amount","PF#10,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.permit_amt",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_days(),"No. of Days","PI#4");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_days",chkFldErrMsg);
				found = true;
			}
	        /* 'Permit Amount' Decimal Field validation ends */
			
									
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
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	/* Method Added By Soumita.....*/
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		26-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((PermitTypeAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			
			
			/** 'Permit Type Code' Field validation Starts **/
			/*if (bean.getPermit_type_desc() == null || bean.getPermit_type_desc().length() <= 0) {
				addFieldError("bean.permit_type_desc","Permit Type Description is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPermit_type_desc(),"Permit Type Description","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.permit_type_desc",chkFldErrMsg);
				found = true;
//			}else{
//				Boolean val = objLocalRemote.duplicatePermitDescription(bean);
//				if(val){
//					String str = ValidateUtil.getValidateErrorMessage(bean.getPermit_type_desc(), "Permit Type Description", "UNIQUE");
//					addFieldError("bean.permit_type_desc", str);
//					found = true;
//				}
			}
			/** 'Permit Type Code' Field validation Ends **/	
			
			/* 'Permit Amount' Decimal Field validation Starts */	        
	        /*if( bean.getPermit_amt() != null && bean.getPermit_amt().trim().length() > 0  )  //|| !bean.getExpected_draft().equals("")
			{
	        	try {
					Long var = Long.parseLong(bean.getPermit_amt());
					if(var < 0)
					{
						addFieldError("bean.permit_amt", "Please Enter positive value for Permit Amount");
						found = true;
					}
					else if(bean.getPermit_amt().length() > 8)
					{
						addFieldError("bean.permit_amt", "Please Enter maximum 8 digits for Numeric value");
						found = true;
					}
	        	}
				catch(Exception e){
		        try {
					Double expDouble = Double.parseDouble(bean.getPermit_amt());
					if(expDouble < 0.0)
					{
						addFieldError("bean.permit_amt", "Please Enter positive value for Permit Amount");
						found = true;
					}
					else
					{
						String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
						CharSequence inputStr = bean.getPermit_amt().toString();
				        //CharSequence inputStr = "write your input string that need to be validated";
				        Pattern pattern = Pattern.compile(rgString);
				        Matcher matcher = null;
				        matcher = pattern.matcher(inputStr);
			        
			        if (matcher.matches()) {
			            System.out.println("Matched");
			        } else {
			            System.out.println("Not Matched");
			            //addFieldError("bean.expected_draft","Please enter maximum 2 digit after Decimal point");
			            addFieldError("bean.permit_amt","Please enter in \"xxxxxxxx.xx\" Format for Decimal value");
						found = true;				
			        		}
						}
					}
					catch(NumberFormatException ex)
					{
						addFieldError("bean.permit_amt", "Please Enter a Decimal value for Permit Amount");
						found = true;
					}
				}	
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPermit_amt(),"Permit Amount","PF#10,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.permit_amt",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_days(),"No. of Days","PI#4");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_days",chkFldErrMsg);
				found = true;
			}
	        /* 'Permit Amount' Decimal Field validation ends */
			
									
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(pageName.equals("edit"))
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
	/* Method Adding Ends-Soumita.....*/
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		26-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String permitDesc = request.getParameter("permit_type_desc_rs");
		String noOfDays = request.getParameter("no_of_days_rs");
		String permitAmt = request.getParameter("permit_amt_rs");
		String curCd = request.getParameter("currency_cd_rs");		
		String activeFlag = request.getParameter("activeFlagDesc_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(permitDesc == null)
		{
			permitDesc = "";
		}
		if(noOfDays == null)
		{
			noOfDays = "";
		}
		if(permitAmt == null)
		{
			permitAmt = "";
		}
		if(curCd == null)
		{
			curCd = "";
		}
		if(activeFlag == null)
		{
			activeFlag = "";
		}		
		
		String[] obArry = {
				permitDesc,
				noOfDays,
				permitAmt,
				curCd,
				activeFlag,
				
				//delFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PermitTypeEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}


}
