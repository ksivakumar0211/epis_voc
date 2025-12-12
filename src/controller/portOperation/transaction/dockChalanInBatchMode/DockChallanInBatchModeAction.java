package controller.portOperation.transaction.dockChalanInBatchMode;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.cargoChargeAssessmentEntry.PartyViewEBean;
import model.portOperation.transaction.dockChalanInBatchMode.IDockChallanInBatchModeSBeanGeneric;
import model.portOperation.transaction.dockChallan.CargoAdmissionView150EBean;
import model.portOperation.transaction.dockChallan.DockChallanEBean;
import model.portOperation.transaction.dockChallan.DockChallanShowView151EBean;
import model.portOperation.transaction.dockChallan.GatePassView181EBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class DockChallanInBatchModeAction extends CommonActionHandler {
	
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Dock Chit In Batch Mode.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Dock Chit In Batch Mode.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Dock Chit In Batch Mode.Show";
	
	private static final long serialVersionUID = 1L;
	IDockChallanInBatchModeSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> status;
	
	private DockChallanEBean bean;
	
	public DockChallanInBatchModeAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/* Getter and Setter Methods of all Description Variables */
	
	public ArrayList<CntCombo> getStatus() {
		return status;
	}
	public void setStatus(ArrayList<CntCombo> status) {
		this.status = status;
	}
	public DockChallanEBean getBean() {
		return bean;
	}
	public void setBean(DockChallanEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		status = new ArrayList<CntCombo>();
		
		
		status.add(new CntCombo("Y", "Gate In"));
		status.add(new CntCombo("N", "Not Gate in"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IDockChallanInBatchModeSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DockChallanInBatchModeSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDockChallanInBatchModeSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		bean= new DockChallanEBean();
		bean.setDc_time(new Date());
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((DockChallanInBatchModeAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			
			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
			ControllerUtil.setAuditInfo(request, bean);
			
			Object ret = objLocalRemote.add(bean);
			
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Dock Chit Added Successfully - "+((String[])ret)[1]);
			} else {
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);	
				ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
				return "add";
			}
			
			ControllerUtil.multiEntryClean(request);
			((DockChallanInBatchModeAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		DockChallanEBean ret = (DockChallanEBean) objLocalRemote.getByPK(strPKs);
		if (actn != null)
			((DockChallanInBatchModeAction) actn).setBean(ret);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-JULY-2012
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
			bean = ((DockChallanInBatchModeAction) actn).getBean();
		}
		DockChallanEBean oldBean = (DockChallanEBean) objLocalRemote.getByPK(bean.getDc_doc_number());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Dock Chit Modified Successfully");
		}
		else
		{		
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		String pk = (String) request.getParameter("pk");
		Object ret =null;
		ret = objLocalRemote.delete(pk);
		if (((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Dock Chit Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Dock Chit Order");
			al.add("Error:"+((String[])ret)[1]);
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-JULY-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		//String dockChitNo = request.getParameter("dc_doc_number_rs");
		String cargoAdmNo = request.getParameter("cargo_admision_doc_no_rs");
		String dcTime = request.getParameter("dc_time_rs");
		String dcIssued = request.getParameter("dc_issued_to_rs");
		String contact = request.getParameter("contact_no_rs");
		String party = request.getParameter("party_name_rs");
		String vehicle = request.getParameter("vechile_no_rs");
		String cargo = request.getParameter("cargo_desc_rs");
		String dcQty = request.getParameter("dc_qty_rs");
		String uom = request.getParameter("uom_desc_rs");
		String packDesc = request.getParameter("package_desc_rs");
		String status = request.getParameter("status_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
//		if(dockChitNo == null)
//			dockChitNo ="";
		if(cargoAdmNo == null)
			cargoAdmNo ="";
		if(dcTime == null)
			dcTime ="";
		if(dcIssued == null)
			dcIssued ="";
		if(contact == null)
			contact ="";
		if(party == null)
			party ="";
		if(vehicle == null)
			vehicle ="";
		if(cargo == null)
			cargo ="";
		if(dcQty == null)
			dcQty ="";
		if(uom == null)
			uom ="";
		if(packDesc == null)
			packDesc ="";
		if(status == null)
			status ="";
		
		String[] obArry = {
				//dockChitNo,
				cargoAdmNo,
				dcTime,
				dcIssued,
				contact,
				party,
				vehicle,
				cargo,
				dcQty,
				uom,
				packDesc,
				status,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,DockChallanShowView151EBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		20-JULY-2012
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
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, atn, "add");
		}
		
		/* *****************************
		 * EDIT PAGE VALIDATION Starts *
		 * *****************************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add Page of Permit Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange , nan, wrongFormat;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((DockChallanInBatchModeAction) actn).getBean();
		}

		if (bean != null) 
		{
			nan = false;
			notInRange = false; 
			wrongFormat = false;
			inValidDate = false;// Re-initialized flag variables to false.	
			/* ***************************************
			 * Mandatory & Duplicate Field Validation Starts 
			 * *************************************** */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_admision_doc_no(),"Cargo Admission Dcument Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cargo_admision_doc_no",chkFldErrMsg);
				found = true;
			}	
			/*if (bean.getCargo_admision_doc_no() == null || bean.getCargo_admision_doc_no().length() <= 0) {
					addFieldError("bean.cargo_admision_doc_no","Cargo Admission Dcument Number is required.");
					addFieldError("bean.admission_date_s","Admission Date is required.");
					addFieldError("bean.ea_no","Export Application Number is required.");
					addFieldError("bean.item_no","Item Number is required.");
					addFieldError("bean.uom","UOM is required.");
					addFieldError("bean.package_cd","Package is required.");
					addFieldError("bean.cargo_code","Cargo is required.");
					addFieldError("bean.sb_no","SB Number is required.");
					addFieldError("bean.sb_date_s","SB Date is required.");
					found = true;				
				}*/
			
				if (bean.getDc_time_s() == null || bean.getDc_time_s().length() <= 0) {
					addFieldError("bean.dc_time_s","DC Time is required.");
					found = true;
				}else{
					if(bean.getDc_time().compareTo(new Date()) > 0 )
						inValidDate = true;
					if(inValidDate)
					{
						addFieldError("bean.dc_time_s","DC Time should be less than or equal to Current Date.");
						found = true;
					}
				}
				
				/*if (bean.getDc_issued_to() == null || bean.getDc_issued_to().length() <= 0) {
					addFieldError("bean.dc_issued_to","DC Issued To is required.");
					found = true;
				}*/
				chkFldErrMsg = ValidateUtil.chkFld(bean.getDc_issued_to(),"DC Issued To","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.dc_issued_to",chkFldErrMsg);
					found = true;
				}
				
				/*if (bean.getParty_code() == null || bean.getParty_code().length() <= 0) {
					addFieldError("bean.party_code","Party is required.");
					found = true;
				}*/
				chkFldErrMsg = ValidateUtil.chkFld(bean.getParty_code(),"Party","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.party_code",chkFldErrMsg);
					found = true;
				}
				
				/*if (bean.getVechile_no() == null || bean.getVechile_no().length() <= 0) {
					addFieldError("bean.vechile_no","Vehicle Number is required.");
					found = true;
				}*/	
				chkFldErrMsg = ValidateUtil.chkFld(bean.getVechile_no(),"Vehicle Number","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.vechile_no",chkFldErrMsg);
					found = true;
				}
				
				if (bean.getDc_qty() == null || bean.getDc_qty().length() <= 0) {
					addFieldError("bean.dc_qty","DC Quantity is required.");
					found = true;
				}else{
					try
					{			
						BigDecimal av1 = new BigDecimal(bean.getDc_qty());
						BigDecimal av2 = new BigDecimal("1000000000");
					
						if (av1.doubleValue() <= 0
								|| av1.doubleValue() >= av2.doubleValue()) {
							notInRange = true;
						}
						//Check Format
						int size = bean.getDc_qty().length();
					    int indexOfDecimalPt = bean.getDc_qty().indexOf('.');
				    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) || bean.getDc_qty().startsWith("0"))
					    {
						    wrongFormat = true;
					    }
					}
					catch(Exception ne)
					{
						nan = true;
					}
					if(nan || notInRange || wrongFormat)
					{
						ControllerUtil.setActiveTag(request, "0");
						addFieldError("bean.dc_qty","DC Quantity should be numeric and must be between 1 to 999999999.99999");
						found = true;
					}
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_pass_number(),"Gate Pass","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.gate_pass_number",chkFldErrMsg);
					found = true;
				}
				
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
				
				if(pageName.equals("add")){
					if(bean.getNo_of_dc() == null || bean.getNo_of_dc().length() <= 0 || bean.getNo_of_dc() == ""){
						chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_dc(),"Number of Dock Chit","M");
						if (chkFldErrMsg != null) {				
							addFieldError("bean.no_of_dc",chkFldErrMsg);
							found = true;
						}
					}
					else if(bean.getNo_of_dc() != null && bean.getNo_of_dc().length() > 0){
						try{
						int no = Integer.parseInt(bean.getNo_of_dc());
						if(no<=0 || no>1000){
							addFieldError("bean.no_of_dc","Number of Dock Chit is numeric between (1-1000).");
							found = true;
							}
						}catch(Exception ex){
							addFieldError("bean.no_of_dc","Number of Dock Chit is numeric between (1-1000).");
							found = true;
						}
					  }
					}
				
				
			}
			inValidDate = false;
			if(bean.getDc_qty().isEmpty()== false || bean.getDc_qty().length() >0 )
			{
				try{
					if(Double.parseDouble(bean.getDc_qty()) > Double.parseDouble(bean.getAdmission_qty()))
						inValidDate = true;
					Double admissionQty = (Double)objLocalRemote.GetAdmissionQuantity(bean);
					Double totDCQty = (Double)objLocalRemote.GetTotalDCQTy(bean);
					totDCQty += Double.parseDouble(bean.getDc_qty());
					
					if(totDCQty > admissionQty) 
						inValidDate = true;
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
				if(inValidDate)
				{
					ControllerUtil.setActiveTag(request, "0");
					addFieldError("bean.dc_qty","DC Quantity can't be greater than Admission Quantity.");
					found = true;
				}
			}
				
		if (found)
		{
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request,ADD_PAGE_NAME);
			else if(pageName.equals("edit"))
				ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Permit Application.  
	*
	********************************************************************/
	
//	private Object validateEdit(HttpServletRequest request,
//			HttpServletResponse response, Object actn, String pageName) 
//	{
//		// TODO Auto-generated method stub
//		
//		boolean found = false, emptyDateField, inValidDate, notInRange , nan, wrongFormat;
//		
//		if (actn != null)
//		{
//			bean = ((DockChallanInBatchModeAction) actn).getBean();
//		}
//
//		if (bean != null) 
//		{
//			nan = false;
//			notInRange = false; 
//			wrongFormat = false;
//			inValidDate = false;// Re-initialized flag variables to false.	
//			/* ***************************************
//			 * Mandatory & Duplicate Field Validation Starts 
//			 * *************************************** */
//				if (bean.getCargo_admision_doc_no() == null || bean.getCargo_admision_doc_no().length() <= 0) {
//					addFieldError("bean.cargo_admision_doc_no","Cargo Admission Dcument Number is required.");
//					addFieldError("bean.admission_date_s","Admission Date is required.");
//					addFieldError("bean.ea_no","Export Application Number is required.");
//					addFieldError("bean.item_no","Item Number is required.");
//					addFieldError("bean.uom","UOM is required.");
//					addFieldError("bean.package_cd","Package is required.");
//					addFieldError("bean.cargo_code","Cargo is required.");
//					addFieldError("bean.sb_no","SB Number is required.");
//					addFieldError("bean.sb_date_s","SB Date is required.");
//					found = true;
//				}
//				if (bean.getDc_time_s() == null || bean.getDc_time_s().length() <= 0) {
//					addFieldError("bean.dc_time_s","DC Time is required.");
//					found = true;
//				}else{
//					if(bean.getDc_time().compareTo(new Date()) > 0 )
//						inValidDate = true;
//					if(inValidDate)
//					{
//						addFieldError("bean.dc_time_s","DC Time should be less than or equal to Current Date.");
//						found = true;
//					}
//				}
//				if (bean.getDc_issued_to() == null || bean.getDc_issued_to().length() <= 0) {
//					addFieldError("bean.dc_issued_to","DC Issued To is required.");
//					found = true;
//				}
//				if (bean.getParty_code() == null || bean.getParty_code().length() <= 0) {
//					addFieldError("bean.party_code","Party is required.");
//					found = true;
//				}
//				if (bean.getVechile_no() == null || bean.getVechile_no().length() <= 0) {
//					addFieldError("bean.vechile_no","Vehicle Number is required.");
//					found = true;
//				}			
//				if (bean.getDc_qty() == null || bean.getDc_qty().length() <= 0) {
//					addFieldError("bean.dc_qty","DC Quantity is required.");
//					found = true;
//				}else{
//					try
//					{			
//						BigDecimal av1 = new BigDecimal(bean.getDc_qty());
//						BigDecimal av2 = new BigDecimal("1000000000");
//					
//						if (av1.doubleValue() <= 0
//								|| av1.doubleValue() >= av2.doubleValue()) {
//							notInRange = true;
//						}
//						//Check Format
//						int size = bean.getDc_qty().length();
//					    int indexOfDecimalPt = bean.getDc_qty().indexOf('.');
//				    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 5 < size - 1) || bean.getDc_qty().startsWith("0"))
//					    {
//						    wrongFormat = true;
//					    }
//					}
//					catch(Exception ne)
//					{
//						nan = true;
//					}
//					if(nan || notInRange || wrongFormat)
//					{
//						ControllerUtil.setActiveTag(request, "0");
//						addFieldError("bean.dc_qty","DC Quantity should be numeric and must be between 1 to 999999999.99999");
//						found = true;
//					}
//				}
//				if (bean.getGate_pass_number() == null || bean.getGate_pass_number().length() <= 0) {
//					addFieldError("bean.gate_pass_number","Gate Pass is required.");
//					found = true;
//				}
//			/* ***************************************
//			 * Mandatory Field Validation Ends 
//			 * *************************************** */
//			}
//			inValidDate = false;
//			if(bean.getDc_qty().isEmpty()== false || bean.getDc_qty().length() >0 )
//			{
//				try{
//					Double admissionQty = objLocalRemote.GetAdmissionQuantity(bean);
//					Double totDCQty = objLocalRemote.GetTotalDCQTy(bean);
//					if(totDCQty > admissionQty)
//						inValidDate = true;
//				}
//				catch(Exception e)
//				{
//					e.printStackTrace();
//				}
//				if(inValidDate)
//				{
//					ControllerUtil.setActiveTag(request, "0");
//					addFieldError("bean.dc_qty","DC Quantity can't be greater than Admission Quantity.");
//					found = true;
//				}
//			}
//				
//		if (found)
//		{
//			ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
//			return (Object) new Object[] { pageName, getFieldErrors() };
//		} 
//		else
//		{
//			return null;
//		}
//	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCargoAdmission
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupCargoAdmission(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCargoAdmissionLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoAdmissionView150EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupParty
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populatePartyLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PartyViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupGatePass
	* Date of Creation:		17-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupGatePass(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateGatePassLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GatePassView181EBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

}
