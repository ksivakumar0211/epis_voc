/*********************************************************************
*
* File Name:				ExemptionAction.java 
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


package controller.portOperation.master.exemption;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.exemption.ExemptionEBean;
import model.portOperation.master.exemption.IExemptionSBeanGeneric;
import model.util.SessionInfo;
import model.vessel.master.service.ServiceEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ExemptionAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IExemptionSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	private ExemptionEBean bean;
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public ExemptionEBean getBean() {
		return bean;
	}
	public void setBean(ExemptionEBean bean) {
		this.bean = bean;
	}
	
	
	// Default Constructor
	public ExemptionAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-APR-2012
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
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IExemptionSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ExemptionSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IExemptionSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ExemptionEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Master.Exemption.Show");
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Port Operation.Master.Exemption.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		25-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ExemptionAction) actn).getBean();			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request, "Exemption Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);			
		}
		
		((ExemptionAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Port Operation.Master.Exemption.Add");
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		ExemptionEBean ret = (ExemptionEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((ExemptionAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Port Operation.Master.Exemption.Edit");
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		25-APR-2012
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
			bean = ((ExemptionAction) actn).getBean();
		}
		ExemptionEBean oldBean = (ExemptionEBean) objLocalRemote.getByPK(bean.getExemption_code());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, "Exemption Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				delete specified exemption 
	*
	********************************************************************/
	  public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		/*StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}*/

		Object ob = (Object) strPK;
		Object ret = objLocalRemote.delete(ob);       
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Exemption Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		//return editEmployee(request, response, actn, pkValArry[0]);
		return show(request,response,actn);

	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-APR-2012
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
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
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
			ControllerUtil.setShowPageGridData(request,null,ret,ExemptionEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		27-APR-2012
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
	* Date of Creation:		27-APR-2012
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
			bean = ((ExemptionAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			
			
			/* 'Exempt Code' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getMan_code(),"Exempt Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.man_code",chkFldErrMsg);
				found = true;
			}
			/* 'Description' Field validation Ends */
			
			/* 'Description' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getExemp_desc(),"Description","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.exemp_desc",chkFldErrMsg);
				found = true;
			}
			/* 'Description' Field validation Ends */	
			
			/* 'Effective Date' field validation starts */
			
			
			/*String s= ModelUtil.dateToString(new Date());			
			
			if ( bean.getIgm_date() != null || bean.getIgm_date_s() != null) {
				if( bean.getIgm_date_s().equals(s)){
					System.out.println(bean.getIgm_date_s());
				}
				else if(bean.getIgm_date().before(new Date())){
				addFieldError("bean.igm_date_s","IGM Date should not be before the System Date.");
				found = true;
				}
			}*/				
			
			/*if (bean.getExemp_from_date()== null || bean.getExemp_from_date_s()== null || bean.getExemp_from_date_s().length() <= 0) {
				addFieldError("bean.exemp_from_date_s","Exemption From Date is Required.");
				found = true;
			}
			
			if (bean.getExemp_to_date()== null || bean.getExemp_to_date_s()== null || bean.getExemp_to_date_s().length() <= 0) {
				addFieldError("bean.exemp_to_date_s","Exemption To Date is Required.");
				found = true;
			}			
			else if (bean.getExemp_from_date().after(bean.getExemp_to_date()) || bean.getExemp_from_date().equals(bean.getExemp_to_date())){
				addFieldError("bean.exemp_from_date_s","Exemption From Date should be before Exemption To Date.");
				found = true;
			}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getExemp_from_date(),"Effective Date","MD",null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.exemp_from_date_s",chkFldErrMsg);
				found = true;
			}
			/* 'Effective Date' field validation ends */
			
			
			/* 'Service Type' field validation starts */
			/*if (bean.getExemp_service_code() == null || bean.getExemp_service_code().length() <= 0) {
				addFieldError("bean.exemp_service_code","Exemption Service Description is Required.");
				found = true;
			}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getExemp_service_code_desc(),"Service Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.exemp_service_code",chkFldErrMsg);
				found = true;
			}
			
			/* 'Service Type' field validation ends */
			
			/* 'Exemption Percentage' field validation starts */
			/*if(bean.getExemp_pct() != null && bean.getExemp_pct().trim().length() != 0 && !bean.getExemp_pct().equals("") ){
				try{
					Integer srlNo = Integer.parseInt(bean.getExemp_pct().toString());
					if(srlNo < 0)
					{
						addFieldError("bean.exemp_pct", "Please Enter a positive Number for Exemption Percentage");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.exemp_pct", "Please enter a Numeric value for Exemption Percentage");
					found = true;
				}
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getExemp_pct(),"Exemption Percentage","PF#5,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.exemp_pct",chkFldErrMsg);
				found = true;
			}
			/* 'Exemption Percentage' field validation ends */
			/* 'Priority Sequence' field validation starts */
			/*if(bean.getCmb_srl_no() != null && bean.getCmb_srl_no().trim().length() != 0 && !bean.getCmb_srl_no().equals("")){
				try{
					Integer srlNo = Integer.parseInt(bean.getCmb_srl_no().toString());
					if(srlNo < 0)
					{
						addFieldError("bean.cmb_srl_no", "Please Enter a positive Number for Priority Sequence");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.cmb_srl_no", "Please Enter a Numeric value for Priority Sequence");
					found = true;
				}
			}*/
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getCmb_srl_no(),"Priority Sequence","PI#6");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.cmb_srl_no",chkFldErrMsg);
//				found = true;
//			}
			/* 'Priority Sequence' field validation ends */
						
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
			  ControllerUtil.setPageName(request, "Port Operation.Master.Exemption.Add");	
			}
			
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, "Port Operation.Master.Exemption.Edit");	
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
		
		String exempDesc = request.getParameter("exemp_desc_rs");
		String exempFrmDt = request.getParameter("exemp_from_date_s_rs");
		String exempToDt = request.getParameter("exemp_to_date_s_rs");
		String exempPct = request.getParameter("exemp_pct_rs");
		String exempServ= request.getParameter("exemp_service_code_rs");
		String delFlag = request.getParameter("delFlagDesc_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(exempDesc == null)
		{
			exempDesc = "";
		}
		if(exempFrmDt == null)
		{
			exempFrmDt = "";
		}
		if(exempToDt == null)
		{
			exempToDt = "";
		}
		if(exempPct == null)
		{
			exempPct = "";
		}
		if(exempServ == null)
		{
			exempServ = "";
		}
		if(delFlag == null)
		{
			delFlag = "";
		}		
		
		String[] obArry = {
				exempDesc,
				exempFrmDt,
				exempToDt,
				exempPct,
				exempServ,
				delFlag,
				
				//delFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ExemptionEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, "Port Operation.Master.Exemption.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		09-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpService(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupService(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ServiceEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}


}
