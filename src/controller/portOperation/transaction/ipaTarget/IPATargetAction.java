package controller.portOperation.transaction.ipaTarget;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.ipaTarget.IIPATargetSBeanGeneric;
import model.portOperation.transaction.ipaTarget.IPATargetEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class IPATargetAction  extends CommonActionHandler{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IIPATargetSBeanGeneric objLocalRemote = null;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.IPA Target.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.IPA Target.Edit";	
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.IPA Target.Show";		
	
	private ArrayList<CntCombo> targetMonthDesc;
	private IPATargetEBean bean;
	
	
	public IIPATargetSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IIPATargetSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}
	public ArrayList<CntCombo> getTargetMonthDesc() {
		return targetMonthDesc;
	}
	public void setTargetMonthDesc(ArrayList<CntCombo> targetMonthDesc) {
		this.targetMonthDesc = targetMonthDesc;
	}
	public IPATargetEBean getBean() {
		return bean;
	}
	public void setBean(IPATargetEBean bean) {
		this.bean = bean;
	}
	
	
	// Default Constructor
	public IPATargetAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/* Added By Soumita on 25.01.2013 */
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	
	public String populateDropDown() {
		targetMonthDesc = new ArrayList<CntCombo>();
		
		targetMonthDesc.add(new CntCombo("SM", "--Select--"));
		targetMonthDesc.add(new CntCombo("01", "APR"));
		targetMonthDesc.add(new CntCombo("02", "MAY"));
		targetMonthDesc.add(new CntCombo("03", "JUN"));
		targetMonthDesc.add(new CntCombo("04", "JUL"));
		targetMonthDesc.add(new CntCombo("05", "AUG"));
		targetMonthDesc.add(new CntCombo("06", "SEP"));
		targetMonthDesc.add(new CntCombo("07", "OCT"));
		targetMonthDesc.add(new CntCombo("08", "NOV"));
		targetMonthDesc.add(new CntCombo("09", "DEC"));
		targetMonthDesc.add(new CntCombo("10", "JAN"));
		targetMonthDesc.add(new CntCombo("11", "FEB"));
		targetMonthDesc.add(new CntCombo("12", "MAR"));
				
		return null;
	}
	/* Adding Ends - Soumita */
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IIPATargetSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("IPATargetSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IIPATargetSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		19-SEP-2012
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
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((IPATargetAction) actn).getBean();			
		}

		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();	*/	
		
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"IPA Target Added Successfully"+((String[])ret)[1]);
		} 
		else 
		{
			/*if (((String[])ret)[1].equals("org.hibernate.exception.ConstraintViolationException: Could not execute JDBC batch update"))
				ControllerUtil.setPageErrorMessage(request, "Error : Duplicate Package Code");
			else*/
			ControllerUtil.setPageErrorMessage(request, "Error: "+ ((Object[]) ret)[1]);			
		}
		
		((IPATargetAction) actn).setBean(null);		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		IPATargetEBean ret = (IPATargetEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((IPATargetAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		19-SEP-2012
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
			bean = ((IPATargetAction) actn).getBean();
		}
		IPATargetEBean oldBean = (IPATargetEBean) objLocalRemote.getByPK(bean.getTarget_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"IPA Target Modified Successfully");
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
	* Date of Creation:		19-SEP-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				delete specified exemption 
	*
	********************************************************************/
	  /*public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens()) {
			pkValArry[i++] = stPkValues.nextToken();
		}

		Object ob = (Object) strPK;
		Object ret = objLocalRemote.delete(ob);       //PackageCodeSBean delete() is invoked
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Package Code Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		//return editEmployee(request, response, actn, pkValArry[0]);
		return show(request,response,actn);

	}*/
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		19-SEP-2012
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
	* Date of Creation:		19-SEP-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,IPATargetEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		19-SEP-2012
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
	* Date of Creation:		19-SEP-2012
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
			bean = ((IPATargetAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
	
			//* Commented by Soumita on 25.01.2013 as instructed *//
			
/*			 'Package Code' Field validation Starts 
			if (bean.getPackage_code() == null || bean.getPackage_code().length() <= 0) {
				addFieldError("bean.package_code","Package Code is Required.");
				found = true;
			}
			else{				
				Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
				if (dupPKYes){					
					addFieldError("bean.ctr_load_cd","Package Code already exists.");
					found = true;
				}
			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getPackage_code(),"Package Code","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.package_code",chkFldErrMsg);
//				found = true;
//			}else{
//				Boolean val = objLocalRemote.duplicatePackageCode(bean);
//				if(val){
//					String str = ValidateUtil.getValidateErrorMessage(bean.getPackage_code(), "Package Code", "UNIQUE");
//					addFieldError("bean.package_code", str);
//					found = true;
//				}
//			}
			 'Package Code' Field Uniqueness validation Ends 	
			
			
			
			 ***************************************
			 * Numeric Field Validation Starts 
			 * *************************************** 
			chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity(),"Quantity","PF#14,3");
			if (chkFldErrMsg != null) {
				addFieldError("bean.quantity",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTarget_year(),"Target Year","MPI#4");
			if (chkFldErrMsg != null) {
				addFieldError("bean.target_year",chkFldErrMsg);
				found = true;
			}
			if (bean.getTarget_year() == null || bean.getTarget_year().length() <= 0) {
				addFieldError("bean.target_year","Target Year is required.");
				found = true;
			}
			else if(bean.getTarget_year() != null || bean.getTarget_year().length() > 0){
				try{
					int year = Integer.parseInt(bean.getTarget_year());
					if (year < 2000 || year > 2050){					
						addFieldError("bean.target_year","Target Year should be numeric (2000-2050).");
						found = true;
					}
				}catch(Exception ex){
					addFieldError("bean.target_year","Target Year should be numeric (2000-2050).");
					found = true;
				}
			}
			
			 ***************************************
			 * Date Field Validation Starts 
			 * *************************************** 
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTarget_frm_dt(),"Target From Date","MD$LUD",bean.getTarget_to_dt(),"Target To Date"); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.target_frm_dt_s",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTarget_to_dt(),"Target To Date","MD",null,null);
			if (chkFldErrMsg != null) {				
				addFieldError("bean.target_to_dt_s",chkFldErrMsg);
				found = true;
			}
						
		}*/
		/* End of Commenting */
			
		/* Added By Soumita on 25.01.2013 */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTarget_year(),"Target Year","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.target_year",chkFldErrMsg);
					found = true;
					}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTarget_month_id(),"Target Month","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.target_month_id",chkFldErrMsg);
					found = true;
					}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_type_cd(),"Cargo Type","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.cargo_type_cd",chkFldErrMsg);
					found = true;
					}
			Boolean result =  objLocalRemote.checkForDuplicateCompositePK(bean); 
			if(result == true)
			{
				try {
					ControllerUtil.setPageErrorMessage(request,"Cargo cannot be Repeated for this Month-Year Combination");
					found = true;
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			

			/* Adding Ends - Soumita */
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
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
		
	/* Added By Soumita on 25.01.2013 */
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		19-SEP-2012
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
			bean = ((IPATargetAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
	
			
		
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTarget_year(),"Target Year","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.target_year",chkFldErrMsg);
					found = true;
					}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getTarget_month_id(),"Target Month","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.target_month_id",chkFldErrMsg);
					found = true;
					}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_type_cd(),"Cargo Type","M"); 
			if (chkFldErrMsg != null)
				{ 
					addFieldError("bean.cargo_type_cd",chkFldErrMsg);
					found = true;
					}
			
			

	
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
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
	/* Adding Ends - Soumita */
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		19-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
				
		String year =  ControllerUtil.getFieldValueFrmFilteredSearch("target_year",request);
		String month =  ControllerUtil.getFieldValueFrmFilteredSearch("target_month",request);
//		String fromdt =  ControllerUtil.getFieldValueFrmFilteredSearch("target_frm_dt_s",request);
//		String todt =  ControllerUtil.getFieldValueFrmFilteredSearch("target_to_dt_s",request);
//		String principle =  ControllerUtil.getFieldValueFrmFilteredSearch("principle_comm_id",request);
		String cargoType =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_type_cd",request);
		String quantity =  ControllerUtil.getFieldValueFrmFilteredSearch("quantity",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				year,
//				fromdt,
//				todt,
//				principle,
//				cargo,
				month,
				cargoType,
				quantity,
				
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,IPATargetEBean.class.getName());
		}
		
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/* Added By Soumita on 25.01.2013 */
	
	/*********************************************************************
	*
	* Method Name:			lookupCargoType
	* Date of Creation:		25-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupCargoType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupCargoType(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/* Adding Ends - Soumita */
}
