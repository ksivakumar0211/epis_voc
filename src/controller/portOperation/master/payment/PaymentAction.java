/*********************************************************************
*
* File Name:				PaymentAction.java 
* Date of Creation:		    11-JUN-2012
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


package controller.portOperation.master.payment;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.payment.IPaymentSBeanGeneric;
import model.portOperation.master.payment.PaymentEBean;
import model.util.SessionInfo;
import model.vessel.master.service.ServiceEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PaymentAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Master.Payment.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Master.Payment.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Master.Payment.Show";
		
	
	IPaymentSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	private PaymentEBean bean;
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public PaymentEBean getBean() {
		return bean;
	}
	public void setBean(PaymentEBean bean) {
		this.bean = bean;
	}
	
	
	// Default Constructor
	public PaymentAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		11-JUN-2012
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
	* Date of Creation:		11-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPaymentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PaymentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPaymentSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		11-JUN-2012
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
//					sesInfo.getUserInfo().getUser_id(),
//					sesInfo.getUserInfo().getSelectedZoneID()
//					  };
//		
//		@SuppressWarnings("rawtypes")
//		//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,PaymentEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-JUN-2012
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
	* Date of Creation:		11-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((PaymentAction) actn).getBean();			
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		
		/* Hard Code Start */
		/*bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());*/
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Payment Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);			
		}
		
		((PaymentAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-JUN-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		PaymentEBean ret = (PaymentEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((PaymentAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		11-JUN-2012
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
			bean = ((PaymentAction) actn).getBean();
			/* Hard Code Start */
			//bean.setCreated_by("A0001");
			//bean.setCreated_on(new Date());
			/* Hard Code End */
		}
		PaymentEBean oldBean = (PaymentEBean) objLocalRemote.getByPK(bean.getChrge_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Payment Modified Successfully");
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
	* Date of Creation:		11-JUN-2012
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
					"Payment Deleted Successfully ");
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
	* Date of Creation:		11-JUN-2012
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
	* Date of Creation:		11-JUN-2012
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
						  sesInfo.getUserInfo().getLastLoginDate() };
		
		/* Hard Code Start */
		//"A0001",
		/* Hard Code Start */		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,PaymentEBean.class.getName());
		
		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpIMONumber
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
	
	public String lookUpService(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateServiceLookUp(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, ServiceEBean.class.getName());
		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		11-JUN-2012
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
	* Date of Creation:		11-JUN-2012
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
			bean = ((PaymentAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
						
			
			/* 'Charge Description' Field validation Starts */
			/*if (bean.getChrge_desc() == null || bean.getChrge_desc().length() <= 0) {
				addFieldError("bean.chrge_desc","Charge Description is Required.");
				found = true;
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getChrge_desc(),"Charge Description","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.chrge_desc",chkFldErrMsg);
				found = true;
			}
			/* 'Charge Description' Field validation Ends */	
			
			
			/* ***************************************
			 * Numeric Field Validation Starts 
			 * *************************************** */
			
//			if(bean.getUpper_limit() != null && bean.getLower_limit() != null ){
//				if(Double.parseDouble(bean.getUpper_limit())<=Double.parseDouble(bean.getLower_limit())){
//				addFieldError("bean.upper_limit", "Upper Limit value should be greater than Lower Limit value");
//				found = true;
//				}
//			}
			
			/* 'Charge Base' Decimal field validation starts */			
			/*if( bean.getChrge_base() != null && bean.getChrge_base().trim().length() > 0 )
			{
	        	try {
					Long var = Long.parseLong(bean.getChrge_base());
					if(var < 0)
					{
						addFieldError("bean.chrge_base", "Please Enter positive value for Charge Base");
						found = true;
					}
					else if(bean.getChrge_base().length() > 15)
					{
						//addFieldError("bean.chrge_base", "Please Enter maximum 15 digits for Numeric value");
						addFieldError("bean.chrge_base","Charge Base value should be between 0 to 999999999999999.99999");
						found = true;
					}
	        	}
				catch(Exception e){
		        try {
					Double expDouble = Double.parseDouble(bean.getChrge_base());
					if(expDouble < 0.0)
					{
						addFieldError("bean.chrge_base", "Please Enter positive value for Charge Base");
						found = true;
					}
					else
					{
						String rgString = "^[0-9]{1,15}+(\\.[0-9]{1,5})?$";
						CharSequence inputStr = bean.getChrge_base().toString();				        
				        Pattern pattern = Pattern.compile(rgString);
				        Matcher matcher = null;
				        matcher = pattern.matcher(inputStr);
			        
			        if (matcher.matches()) {
			            System.out.println("Matched");
			        } else {
			            System.out.println("Not Matched");
			            //addFieldError("bean.expected_draft","Please enter maximum 5 digit after Decimal point");
			            //addFieldError("bean.chrge_base","Please enter in \"xxxxxxxxxxxxxxx.xxxxx\" Format for Decimal value");
			            addFieldError("bean.chrge_base","Charge Base value should be between 0 to 999999999999999.99999");
			            found = true;				
			        		}
						}
					}
					catch(NumberFormatException ex)
					{
						addFieldError("bean.chrge_base","Please Enter a Decimal value for Charge Base");
						found = true;
					}
					}	
				}*/
				chkFldErrMsg = ValidateUtil.chkFld(bean.getChrge_base(),"Charge Base","PF#20,5");
				if (chkFldErrMsg != null) {
					addFieldError("bean.chrge_base",chkFldErrMsg);
					found = true;
				}
				/* 'Charge Base' Decimal field validation ends */
			
			/* 'Charge Percentage' Decimal field validation starts */			
			/*if( bean.getChrge_percent() != null && bean.getChrge_percent().trim().length() > 0 )
			{
	        	try {
	        		Integer var = Integer.parseInt(bean.getChrge_percent());
					if(var < 0)
					{
						addFieldError("bean.chrge_percent", "Please Enter positive value for Charge Percentage");
						found = true;
					}
					else if(bean.getChrge_percent().length() > 3)
					{
						//addFieldError("bean.chrge_percent", "Please Enter maximum 3 digits for Numeric value");
						addFieldError("bean.chrge_percent","Charge Percentage value should be between 0 to 999.99");
						found = true;
					}
	        	}
				catch(Exception e){
		        try {
					Double expDouble = Double.parseDouble(bean.getChrge_percent());
					if(expDouble < 0.0)
					{
						addFieldError("bean.chrge_percent", "Please Enter positive value for Charge Percentage");
						found = true;
					}
					else
					{
						String rgString = "^[0-9]{1,3}+(\\.[0-9]{1,2})?$";
						CharSequence inputStr = bean.getChrge_percent().toString();				        
				        Pattern pattern = Pattern.compile(rgString);
				        Matcher matcher = null;
				        matcher = pattern.matcher(inputStr);
			        
			        if (matcher.matches()) {
			            System.out.println("Matched");
			        } else {
			            System.out.println("Not Matched");
			            //addFieldError("bean.expected_draft","Please enter maximum 5 digit after Decimal point");
			            //addFieldError("bean.chrge_percent","Please enter in \"xxx.xx\" Format for Decimal value");
			            addFieldError("bean.chrge_percent","Charge Percentage value should be between 0 to 999.99");
			            found = true;				
			        		}
						}
					}
					catch(NumberFormatException ex)
					{
						addFieldError("bean.chrge_percent","Please Enter a Decimal value for Charge Percentage");
						found = true;
					}
					}	
				}*/
				chkFldErrMsg = ValidateUtil.chkFld(bean.getChrge_percent(),"Charge Percentage","PF#5,2");
				if (chkFldErrMsg != null) {
					addFieldError("bean.chrge_percent",chkFldErrMsg);
					found = true;
				}
				/* 'Charge Percentage' Decimal field validation ends */
			
			/* 'Upper Limit' Decimal field validation starts */						
				/*chkFldErrMsg = ValidateUtil.chkFld(bean.getUpper_limit(),"Upper Limit","PF#14,5");
				if (chkFldErrMsg != null) {
					addFieldError("bean.upper_limit",chkFldErrMsg);
					found = true;
				}*/
				chkFldErrMsg = ValidateUtil.chkFld(bean.getUpper_limit(),"Upper Limit","PF#14,5$G",bean.getLower_limit(),"Lower Limit"); 
				if (chkFldErrMsg != null) { 
						addFieldError("bean.upper_limit",chkFldErrMsg);
						found = true;
						}
			/* 'Upper Limit' Decimal field validation ends */
			
			/* 'Lower Limit' Decimal field validation starts */						
				chkFldErrMsg = ValidateUtil.chkFld(bean.getLower_limit(),"Lower Limit","PF#14,5");
				if (chkFldErrMsg != null) {
					addFieldError("bean.lower_limit",chkFldErrMsg);
					found = true;
				}
			/* 'Lower Limit' Decimal field validation ends */
			
			
			
			
			/* Date field validation starts*/
			/*String s= ModelUtil.dateYYYYToString(new Date());
			
			if (bean.getEffect_from_dt()== null || bean.getEffect_from_dt_s()== null || bean.getEffect_from_dt_s().length() <= 0) {
				addFieldError("bean.effect_from_dt_s","Effect From Date is Required.");
				found = true;
			}
			
			if (bean.getEffect_from_dt()!= null ) {
				if( bean.getEffect_from_dt_s().equals(s)){
					System.out.println(bean.getEffect_from_dt_s());
				}
				else if(bean.getEffect_from_dt().before(new Date())){
				addFieldError("bean.effect_from_dt_s","Effect From Date should not be Before the System Date");
				found = true;
				}
				
			}*/
				chkFldErrMsg = ValidateUtil.chkFld(bean.getEffect_from_dt(),"Effect From Date","MD$GCD",null, null); 
				if (chkFldErrMsg != null) { 
					addFieldError("bean.effect_from_dt_s",chkFldErrMsg);
					found = true;
				}
			/* Date field validation ends*/
			
			/* EDIT Page validation starts for 'Effect To Date' when Delete Flag is 'ON' */
			if(pageName.equals("edit")){
				
				if(bean.getDel_flag().equalsIgnoreCase("N")){
				if (bean.getEffect_to_dt()== null || bean.getEffect_to_dt_s()== null || bean.getEffect_to_dt_s().length() <= 0) {
					addFieldError("bean.effect_to_dt_s","Effect To Date is Required when Active is 'No'");
					found = true;
				}
				}
				
				if(bean.getEffect_to_dt()!= null ){
					if(bean.getDel_flag().equalsIgnoreCase("Y")){
						addFieldError("bean.del_flag","Active should be 'No' when Effect To Date is given");
						found = true;
					}
				}
				
				/*if ( bean.getEffect_from_dt()!= null && bean.getEffect_to_dt()!= null ){ 					
					if(bean.getEffect_from_dt().after(bean.getEffect_to_dt()))
					{
					addFieldError("bean.effect_to_dt_s","Effect To Date should be After the Effect From Date");
					found = true;
					}
				}*/
				chkFldErrMsg = ValidateUtil.chkFld(bean.getEffect_to_dt(),"Effect To Date","D$GEUD",bean.getEffect_from_dt(), "Effect From Date"); 
				if (chkFldErrMsg != null) { 
					addFieldError("bean.effect_to_dt_s",chkFldErrMsg);
					found = true;
				}
				
			}
			/* EDIT Page validation ends for 'Effect To Date' when Delete Flag is 'ON' */
			
			
			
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
		
		String chrgDesc = request.getParameter("chrge_desc_rs");
		String chrgBase = request.getParameter("chrge_base_rs");
		String chrgPrct = request.getParameter("chrge_percent_rs");
		String upperLmt = request.getParameter("upper_limit_rs");
		String lowerLmt = request.getParameter("lower_limit_rs");		
		String effectFrmDt = request.getParameter("effect_from_dt_s_rs");
		String effectToDt = request.getParameter("effect_to_dt_s_rs");
		String servDesc = request.getParameter("service_desc_rs");		
		String glAcnt = request.getParameter("gl_account_rs");
		String fiscalYr = request.getParameter("fiscal_year_rs");
		String costCntr = request.getParameter("cost_center_rs");
		String compCd = request.getParameter("company_code_rs");
		String delFlag = request.getParameter("delFlagDesc_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(chrgDesc == null)
		{
			chrgDesc = "";
		}
		if(chrgBase == null)
		{
			chrgBase = "";
		}
		if(chrgPrct == null)
		{
			chrgPrct = "";
		}
		if(upperLmt == null)
		{
			upperLmt = "";
		}
		if(lowerLmt == null)
		{
			lowerLmt = "";
		}
		if(effectFrmDt == null)
		{
			effectFrmDt = "";
		}		
		if(effectToDt == null)
		{
			effectToDt = "";
		}
		if(servDesc == null)
		{
			servDesc = "";
		}
		if(glAcnt == null)
		{
			glAcnt = "";
		}
		if(fiscalYr == null)
		{
			fiscalYr = "";
		}
		if(costCntr == null)
		{
			costCntr = "";
		}
		if(compCd == null)
		{
			compCd = "";
		}
		if(delFlag == null)
		{
			delFlag = "";
		}		
		
		String[] obArry = {
				chrgDesc,
				chrgBase,
				chrgPrct,
				upperLmt,
				lowerLmt,
				effectFrmDt,
				effectToDt,
				servDesc,
				glAcnt,
				fiscalYr,
				costCntr,
				compCd,
				delFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PaymentEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}

}
