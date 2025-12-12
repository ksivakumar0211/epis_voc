/*********************************************************************
*
* File Name:				PackageCodeAction.java 
* Date of Creation:		    20-APR-2012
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


package controller.portOperation.master.packageCode;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.vesselAssesmentOfCharge.VesselAssesmentOfChargeHdrEBean;
import model.portOperation.master.packageCode.PackageCodeEBean;
import model.portOperation.master.packageCode.IPackageCodeSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PackageCodeAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IPackageCodeSBeanGeneric objLocalRemote = null;
	
	private static final String  ADD_PAGE_NAME="Port Operation. Master. Package Code.Add";
	private static final String EDIT_PAGE_NAME="Port Operation. Master. Package Code.Edit";	
	private static final String SHOW_PAGE_NAME="Port Operation. Master. Package Code.Show";		
	
	private ArrayList<CntCombo> delFlagDesc;
	private PackageCodeEBean bean;
	
	
	public IPackageCodeSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IPackageCodeSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public PackageCodeEBean getBean() {
		return bean;
	}
	public void setBean(PackageCodeEBean bean) {
		this.bean = bean;
	}
	
	
	// Default Constructor
	public PackageCodeAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		02-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("Y", "Yes"));
		delFlagDesc.add(new CntCombo("N", "No"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		02-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPackageCodeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PackageCodeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPackageCodeSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		02-MAY-2012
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
//		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,PackageCodeEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		02-MAY-2012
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
	* Date of Creation:		02-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((PackageCodeAction) actn).getBean();			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		//String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		/*bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());*/
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Package Code Added Successfully");
		} 
		else 
		{
			/*if (((String[])ret)[1].equals("org.hibernate.exception.ConstraintViolationException: Could not execute JDBC batch update"))
				ControllerUtil.setPageErrorMessage(request, "Error : Duplicate Package Code");
			else*/
			ControllerUtil.setPageErrorMessage(request, "Error: "+ ((Object[]) ret)[1]);			
		}
		
		((PackageCodeAction) actn).setBean(null);		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-MAY-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		PackageCodeEBean ret = (PackageCodeEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((PackageCodeAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		02-MAY-2012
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
			bean = ((PackageCodeAction) actn).getBean();
			/* Hard Code Start */
			//bean.setCreated_by("A0001");
			//bean.setCreated_on(new Date());
			/* Hard Code End */
		}
		PackageCodeEBean oldBean = (PackageCodeEBean) objLocalRemote.getByPK(bean.getPackage_code());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Package Code Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: "+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		02-MAY-2012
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
//		Object ret = objLocalRemote.delete(ob);       //PackageCodeSBean delete() is invoked
//		if (ret == null) {
//			ControllerUtil.setPageSuccessMessage(request,
//					"Package Code Deleted Successfully ");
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
	* Date of Creation:		02-MAY-2012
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
	* Date of Creation:		02-MAY-2012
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
				 		  sesInfo.getUserInfo().getLastLoginDate() 
				 		  };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,PackageCodeEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		02-MAY-2012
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
	* Method Name:			validateAddEdit
	* Date of Creation:		02-MAY-2012
	* Author Name:			Prosenjit Dutta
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
			bean = ((PackageCodeAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Package Code' Field validation Starts */
			/*if (bean.getPackage_code() == null || bean.getPackage_code().length() <= 0) {
				addFieldError("bean.package_code","Package Code is Required.");
				found = true;
			}
			else{				
				Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
				if (dupPKYes){					
					addFieldError("bean.ctr_load_cd","Package Code already exists.");
					found = true;
				}
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPackage_code(),"Package Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.package_code",chkFldErrMsg);
				found = true;
			}else{
				Boolean val = objLocalRemote.duplicatePackageCode(bean);
				if(val){
					String str = ValidateUtil.getValidateErrorMessage(bean.getPackage_code(), "Package Code", "UNIQUE");
					addFieldError("bean.package_code", str);
					found = true;
				}
			}
			/* 'Package Code' Field validation Ends */	
			
			/* 'Priority Sequence' Field validation Ends */
			/*if(bean.getCmb_srl_no() != null && bean.getCmb_srl_no().trim().length() != 0){
				try
				{
					Integer srlNo = Integer.parseInt(bean.getCmb_srl_no().toString());
					if(srlNo < 0)
					{
						addFieldError("bean.cmb_srl_no", "Please Enter a positive Priority Sequence number");
						found = true;
					}
				}
				catch(Exception ex)
				{
					addFieldError("bean.cmb_srl_no", "Please Enter a Numeric value for Priority Sequence");
					found = true;
				}
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCmb_srl_no(),"Priority Sequence","PI#6");
			if (chkFldErrMsg != null) {
				addFieldError("bean.cmb_srl_no",chkFldErrMsg);
				found = true;
			}
			/* 'Priority Sequence' Field validation Ends */
			
						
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
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String packageCode = request.getParameter("package_code_rs");
		String packageDesc = request.getParameter("package_desc_rs");
		String manCd = request.getParameter("man_code_rs");
		String pcsPackageCode= request.getParameter("pcs_package_code_rs");
		String delFlag = request.getParameter("delFlagDesc_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(packageCode == null)
		{
			packageCode = "";
		}
		if(packageDesc == null)
		{
			packageDesc = "";
		}
		if(manCd == null)
		{
			manCd = "";
		}
		if(pcsPackageCode == null)
		{
			pcsPackageCode = "";
		}
		if(delFlag == null)
		{
			delFlag = "";
		}		
		
		String[] obArry = {
				packageCode,
				packageDesc,
				manCd,
				pcsPackageCode,
				delFlag,
				
				//delFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PackageCodeEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}


}
