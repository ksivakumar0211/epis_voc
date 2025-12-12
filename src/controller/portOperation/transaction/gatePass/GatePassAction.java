/*********************************************************************
*
* File Name:				GatePassAction.java 
* Date of Creation:		    03-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Gate Pass 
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


package controller.portOperation.transaction.gatePass;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.gatePass.CheckpostViewEBean;
import model.portOperation.transaction.gatePass.GatePassCatViewEBean;
import model.portOperation.transaction.gatePass.GatePassEBean;
import model.portOperation.transaction.gatePass.IGatePassSBeanGeneric;
import model.portOperation.transaction.gatePass.ValidityPassViewEBean;
import model.portOperation.transaction.gatePass.VehicleViewEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class GatePassAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Port Operation.Transaction.Port Entry Permit.Add";
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Port Entry Permit.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Port Entry Permit.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Port Entry Permit.View";
	
	IGatePassSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusFlagDesc;
	private GatePassEBean bean;
	
	///// commented by Prosenjit.
	//private ArrayList<CntCombo> movementTypeIdDesc;
	private ArrayList<CntCombo> documentDesc;
	private ArrayList<CntCombo> vipDesc;
	private ArrayList<CntCombo> concessionDesc;
	private ArrayList<CntCombo> gatePassAreaDesc;
	
	
	public ArrayList<CntCombo> getDocumentDesc() {
		return documentDesc;
	}
	public void setDocumentDesc(ArrayList<CntCombo> documentDesc) {
		this.documentDesc = documentDesc;
	}
	public ArrayList<CntCombo> getVipDesc() {
		return vipDesc;
	}
	public void setVipDesc(ArrayList<CntCombo> vipDesc) {
		this.vipDesc = vipDesc;
	}
	public ArrayList<CntCombo> getConcessionDesc() {
		return concessionDesc;
	}
	public void setConcessionDesc(ArrayList<CntCombo> concessionDesc) {
		this.concessionDesc = concessionDesc;
	}
	/*public ArrayList<CntCombo> getMovementTypeIdDesc() {
		return movementTypeIdDesc;
	}
	public void setMovementTypeIdDesc(ArrayList<CntCombo> movementTypeIdDesc) {
		this.movementTypeIdDesc = movementTypeIdDesc;
	}*/
	
	
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	public GatePassEBean getBean() {
		return bean;
	}
	public void setBean(GatePassEBean bean) {
		this.bean = bean;
	}
	
	public ArrayList<CntCombo> getGatePassAreaDesc() {
		return gatePassAreaDesc;
	}
	public void setGatePassAreaDesc(ArrayList<CntCombo> gatePassAreaDesc) {
		this.gatePassAreaDesc = gatePassAreaDesc;
	}
	
	// Default Constructor
	public GatePassAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/	
	public String populateDropDown() {
		statusFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		// commented by Prosenjit.
		/*movementTypeIdDesc = new ArrayList<CntCombo>();		
		movementTypeIdDesc.add(new CntCombo("M", "Man"));
		movementTypeIdDesc.add(new CntCombo("V", "Vehicle"));*/
		
		///// Following drop downs have been added by Prosenjit on 28.08.2012.
		documentDesc = new ArrayList<CntCombo>();
		documentDesc.add(new CntCombo("S", "--Select--"));
		documentDesc.add(new CntCombo("M", "Person"));
		documentDesc.add(new CntCombo("V", "Vehicle"));
		
		vipDesc = new ArrayList<CntCombo>();
		
		vipDesc.add(new CntCombo("Y", "Yes"));
		vipDesc.add(new CntCombo("N", "No"));
		
		concessionDesc = new ArrayList<CntCombo>();
		
		concessionDesc.add(new CntCombo("N", "No"));
		concessionDesc.add(new CntCombo("Y", "Yes"));
		
		gatePassAreaDesc = new ArrayList<CntCombo>();
		gatePassAreaDesc.add(new CntCombo("I", "Inside Wall"));
		gatePassAreaDesc.add(new CntCombo("O", "Outside Wall"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-JUL-2012
	
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/	
	private IGatePassSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("GatePassSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IGatePassSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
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
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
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
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((GatePassAction) actn).getBean();			
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		// Added by PROSENJIT on 28.08.2012.
		bean.setZone_id(zoneID);
		// End of Addition.
				
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request, "Port Entry Permit Added Successfully - "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);			
		}
		
		((GatePassAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		29-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	/// Edit method modified by PROSENJIT on 29.08.2012, as instructed by Subhabrata da.
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		GatePassEBean ret = (GatePassEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((GatePassAction) actn).setBean(ret);			
		}
				
		/* Open Edit Page in View Mode Only when
		 * License Application Status will be either any of the following
		 * S ->Submit {view-mode}
		 * D ->Draft  {edit-mode}
		 * */
		
		if( ret.getStatus_flag().equalsIgnoreCase("S") )
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit"); // M.E. ***********
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		03-JUL-2012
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
			bean = ((GatePassAction) actn).getBean();
		}
		GatePassEBean oldBean = (GatePassEBean) objLocalRemote.getByPK(bean.getGate_pass_document_number());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, "Port Entry Permit Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
		
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-JUL-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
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
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,GatePassEBean.class.getName());
		
		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			operationCodeLookup
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To look up
	*
	********************************************************************/
	// Lookup commented by Prosenjit.
	
	/*public String operationCodeLookup(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateOperationCodeLookup(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, ModeOfOperationEBean.class.getName());		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}*/
	/*********************************************************************
	*
	* Method Name:			vehicleTypeLookup
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To look up
	*
	********************************************************************/	
	public String vehicleTypeLookup(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateVehicleTypeLookup(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, VehicleViewEBean.class.getName());		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	/*********************************************************************
	*
	* Method Name:			partyCodeLookup
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To look up.
	*
	********************************************************************/
	// Lookup commented by Prosenjit.
	
	/*public String partyCodeLookup(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populatePartyCodeLookup(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PartyCodeEBean.class.getName());		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}*/
	/*********************************************************************
	*
	* Method Name:			gatePassAreaIdLookup
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To look up
	*
	********************************************************************/
	// Lookup commented by Prosenjit.
	
	/*public String gatePassAreaIdLookup(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateGatePassAreaIdLookup(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PermitAreaVEBean.class.getName());		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}*/
	
	/*********************************************************************
	*
	* Method Name:			gatePassCategoryLookup
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To look up.
	*
	********************************************************************/
	
	public String gatePassCategoryLookup(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateGatePassCategoryLookup(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, GatePassCatViewEBean.class.getName());		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			checkpostLookup
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To look up.
	*
	********************************************************************/	
	///// Lookup has been added by Prosenjit on 28.08.2012, as instructed by Subhabrata da.
	public String checkpostLookup(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateCheckpostLookup(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, CheckpostViewEBean.class.getName());		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	/*********************************************************************
	*
	* Method Name:			checkpostLookup
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To look up.
	*
	********************************************************************/	
	///// Lookup has been added by Prosenjit on 28.08.2012, as instructed by Subhabrata da.
	public String validityPassLookup(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateValidityPassLookup(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, ValidityPassViewEBean.class.getName());		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		03-JUL-2012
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
	* Method Name:			validateAddEdit
	* Date of Creation:		29-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	/// Validation method modified by PROSENJIT on 29.08.2012, as instructed by Subhabrata da.
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((GatePassAction) actn).getBean();
		}
		if (bean != null) {
			
			/* 'Gate Pass Type' validation starts, added by PROSENJIT on 29.08.2012 */
				if(bean.getDocument_type() != null){
					if(bean.getDocument_type().equalsIgnoreCase("S")){
						addFieldError("bean.document_type","Gate Pass Type is required.");
						found = true;
					}
				}				
			/* 'Gate Pass Type' validation ends, added by PROSENJIT on 29.08.2012 */
			/* 'Concession Flag' validation starts, added by PROSENJIT on 29.08.2012 */
				if(bean.getConcession_pct()!=null && bean.getConcession_pct().trim()!= "" && bean.getConcession_pct().length() > 0){
					if(bean.getConcession_flag().equalsIgnoreCase("N")){
						addFieldError("bean.concession_flag","Concession should be \'Yes\'.");
						found = true;
					}						
				}
			/* 'Concession Flag' validation ends, added by PROSENJIT on 29.08.2012 */		
				
			/* MANDATORY validation starts, added by PROSENJIT on 29.08.2012 */
				chkFldErrMsg = ValidateUtil.chkFld(bean.getConcession_flag(),"Concession","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.concession_flag",chkFldErrMsg);
					found = true;
				}
				if(bean.getConcession_flag().equalsIgnoreCase("Y")){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getConcession_pct(),"Concession Percentage","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.concession_pct",chkFldErrMsg);
					found = true;
				}
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getVip_flag(),"VIP","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.vip_flag",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getValid_till(),"Valid Till","MD$GCD",null, null); 
				if (chkFldErrMsg != null) { 
					addFieldError("bean.valid_till_s",chkFldErrMsg);
					found = true;
				}
				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getAmt_to_be_paid(),"Amount to Be Paid","MPF#14,2");
//				if (chkFldErrMsg != null) {
//					addFieldError("bean.amt_to_be_paid",chkFldErrMsg);
//					found = true;
//				}
			/* MANDATORY validation ends, added by PROSENJIT on 29.08.2012 */
				
			/* Date Field validation starts, added by SOUMITA on 24.11.2012 */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDriving_license_validity_date(),"Driving License Id Validity Date","D$GCD",null, null); 
			if (chkFldErrMsg != null) { 
				addFieldError("bean.driving_license_validity_date_s",chkFldErrMsg);
				found = true;
			}
			/* Date Field validation ends, added by SOUMITA on 24.11.2012 */
				
			/* 'concession_pct' Decimal field validation starts,modified by PROSENJIT on 29.08.2012 */			
			if( bean.getConcession_pct() != null && bean.getConcession_pct().trim().length() > 0 )
			{
	        	try {
	        		Integer var = Integer.parseInt(bean.getConcession_pct());
					if(var < 0 || var > 100)
					{
						addFieldError("bean.concession_pct", "Please Enter Concession Percentage between 0 to 100.");
						found = true;
					}
					else if(bean.getConcession_pct().length() > 3)
					{
						addFieldError("bean.concession_pct", "Please Enter Concession Percentage between 0 to 100.");
						found = true;
					}
	        	}
				catch(Exception e){
		        try {
					Double expDouble = Double.parseDouble(bean.getConcession_pct());
					if(expDouble < 0.0 || expDouble > 100.0)
					{
						addFieldError("bean.concession_pct", "Please Enter Concession Percentage between 0 to 100.");
						found = true;
					}
					/*else
					{
						String rgString = "^[0-9]{1,3}+(\\.[0-9]{1,2})?$";
						CharSequence inputStr = bean.getConcession_pct().toString();				        
				        Pattern pattern = Pattern.compile(rgString);
				        Matcher matcher = null;
				        matcher = pattern.matcher(inputStr);
			        
					        if (matcher.matches()) {
					            System.out.println("Matched");
					        } 
					        else {
					            System.out.println("Not Matched");
					            addFieldError("bean.concession_pct","Please enter in \"xxx.xx\" Format for Decimal value");
								found = true;				
					        	}
						}*/
					}
					catch(NumberFormatException ex)
					{
						addFieldError("bean.concession_pct","Please Enter Numeric value.");
						found = true;
					}
					}	
				}
				/* 'concession_pct' Decimal field validation ends,modified by PROSENJIT on 29.08.2012 */
			
			/// Below validations are Commented by PROSENJIT on 29.08.2012.
			
			/* Date field validation starts*/
								
			/*if ( bean.getGate_pass_issue_date()!= null && bean.getAuthorized_on()!= null ){ 					
				if(bean.getAuthorized_on().before(bean.getGate_pass_issue_date()))
				{
				addFieldError("bean.authorized_on_s","Authorization Date should not be Before the Gate Pass Issue Date");
				found = true;
				//System.out.println("111 before Matched");
				}
			}	*/
			
			/*if ( bean.getAuthorized_on()!= null && bean.getGate_pass_assess_date()!= null ){ 					
				if(bean.getGate_pass_assess_date().before(bean.getAuthorized_on()))
				{
				addFieldError("bean.gate_pass_assess_date_s","Gate Pass Assess Date should not be Before the Authorization Date");
				found = true;
				//System.out.println("222 before Matched");
				}
			}*/
			
			/*if ( bean.getGate_pass_assess_date()!= null && bean.getValid_from()!= null ){ 					
				if(bean.getValid_from().before(bean.getGate_pass_assess_date()))
				{
				addFieldError("bean.valid_from_s","Valid From Date should not be Before the Gate Pass Assess Date");
				found = true;
				//System.out.println("333 before Matched");
				}
			}	*/
			
			
//			String s= ModelUtil.dateYYYYToString(new Date());
//			if (bean.getValid_till()!= null ) {
//				if( bean.getValid_till_s().equals(s)){
//					System.out.println(bean.getValid_till_s());
//				}
//				else if(bean.getValid_till().before(new Date())){
//				addFieldError("bean.valid_till_s","Valid Till Date should not be Before the System Date");
//				found = true;
//				}
//				
//			}	
			
			
			/*if ( bean.getValid_from()!= null && bean.getValid_till()!= null ){ 					
				if(bean.getValid_till().before(bean.getValid_from()))
				{
				addFieldError("bean.valid_till_s","Valid Till Date should not be Before the Valid From Date");
				found = true;
				//System.out.println("333 before Matched");
				}
			}	*/
						
			/* Date field validation ends*/
			
			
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
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		29-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	/// filteredShow Modification has been done by PROSENJIT on 29.08.2012,as instructed by Subhabrata da.
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String gatePassDocumentNo =  ControllerUtil.getFieldValueFrmFilteredSearch("documentDesc",request);
		String concession =  ControllerUtil.getFieldValueFrmFilteredSearch("concessionDesc",request);
		String conPct =  ControllerUtil.getFieldValueFrmFilteredSearch("concession_pct",request);
		String vip =  ControllerUtil.getFieldValueFrmFilteredSearch("vipDesc",request);
		String validTill =  ControllerUtil.getFieldValueFrmFilteredSearch("valid_till_s",request);
		String amount =  ControllerUtil.getFieldValueFrmFilteredSearch("amt_to_be_paid",request);
		String statusFlag =  ControllerUtil.getFieldValueFrmFilteredSearch("statusFlagDesc",request);		
			
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
						
		
		String[] obArry = {
				gatePassDocumentNo,
				concession,
				conPct,
				vip,
				validTill,
				amount,
				statusFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret, GatePassEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		03-DECEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String[] pk = strPKs.split(",");
		request.getSession().setAttribute("PARAM", pk[0]);
		return "bill";
	}

}
