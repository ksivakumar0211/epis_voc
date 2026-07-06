package controller.cargoOperation.transaction.manualEntryReqcac;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.cargoOperation.transaction.gatepassLicense.GatepassRateViewEBean;
import model.cargoOperation.transaction.manualEntryReqcac.ExportApplViewEBean;
import model.cargoOperation.transaction.manualEntryReqcac.IManEntryReqcacSBeanGeneric;
import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.portOperation.master.partyFunctionCode.PartyFunctionCodeEBean;
import model.portOperation.master.wharfageRateMaster.WharfageRateMasterEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import model.view.AgentValidViewEBean;
import controller.common.pageControl.CntCombo;
import controller.common.sessionZone.SessionZoneFilter;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ManEntryReqcacAction  extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME  ="Cargo Operation.Transaction.Request for Wharfage Charge Assessment.Add";
	private static final String EDIT_PAGE_NAME ="Cargo Operation.Transaction.Request for Wharfage Charge Assessment.Edit";
	private static final String VIEW_PAGE_NAME ="Cargo Operation.Transaction.Request for Wharfage Charge Assessment.View";
	private static final String SHOW_PAGE_NAME ="Cargo Operation.Transaction.Request for Wharfage Charge Assessment.Show";
	
	
	IManEntryReqcacSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> applTypeFlagDesc;
	private ArrayList<CntCombo> cargoTradeDesc;
	//New drop-down has been added as instructed by Suman da,on 09.03.2013.
	private ArrayList<CntCombo> cargoTypeDesc;
	private ArrayList<CntCombo> paymentModeDesc;
	private ArrayList<CntCombo> hazardousFlagDesc;	//new field added on 28.03.2013. ship_store_flg
	private ArrayList<CntCombo> ship_store_flgDesc;
	
	private ArrayList<CntCombo> shutOutDesc;	//added on 25.04.2013.
	private String cleanDocNo;
	
	
	private ManEntryReqcacEBean bean;
	
	public ManEntryReqcacEBean getBean() {
		return bean;
	}
	public void setBean(ManEntryReqcacEBean bean) {
		this.bean = bean;
	}
	
	public ArrayList<CntCombo> getLocationDesc() {
		return applTypeFlagDesc;
	}
	public void setLocationDesc(ArrayList<CntCombo> applTypeFlagDesc) {
		this.applTypeFlagDesc = applTypeFlagDesc;
	}
	public ArrayList<CntCombo> getCargoTradeDesc() {
		return cargoTradeDesc;
	}
	public void setCargoTradeDesc(ArrayList<CntCombo> cargoTradeDesc) {
		this.cargoTradeDesc = cargoTradeDesc;
	}
	
	public ArrayList<CntCombo> getCargoTypeDesc() {
		return cargoTypeDesc;
	}
	public void setCargoTypeDesc(ArrayList<CntCombo> cargoTypeDesc) {
		this.cargoTypeDesc = cargoTypeDesc;
	}
	public ArrayList<CntCombo> getApplTypeFlagDesc() {
		return applTypeFlagDesc;
	}
	public void setApplTypeFlagDesc(ArrayList<CntCombo> applTypeFlagDesc) {
		this.applTypeFlagDesc = applTypeFlagDesc;
	}
	
	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	
	
	public ArrayList<CntCombo> getHazardousFlagDesc() {
		return hazardousFlagDesc;
	}
	public void setHazardousFlagDesc(ArrayList<CntCombo> hazardousFlagDesc) {
		this.hazardousFlagDesc = hazardousFlagDesc;
	}
	public ArrayList<CntCombo> getShip_store_flgDesc() {
		return ship_store_flgDesc;
	}
	public void setShip_store_flgDesc(ArrayList<CntCombo> ship_store_flgDesc) {
		this.ship_store_flgDesc = ship_store_flgDesc;
	}
	public ArrayList<CntCombo> getShutOutDesc() {
		return shutOutDesc;
	}
	public void setShutOutDesc(ArrayList<CntCombo> shutOutDesc) {
		this.shutOutDesc = shutOutDesc;
	}
	// Default Constructor
	public ManEntryReqcacAction() {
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
		applTypeFlagDesc = new ArrayList<CntCombo>();
		applTypeFlagDesc.add(new CntCombo("I", "Import"));
		applTypeFlagDesc.add(new CntCombo("E", "Export"));
		applTypeFlagDesc.add(new CntCombo("T", "Transhipment"));
		
		cargoTradeDesc = new ArrayList<CntCombo>();
		cargoTradeDesc.add(new CntCombo("F", "Foreign"));
		cargoTradeDesc.add(new CntCombo("C", "Coastal"));
		//cargoTradeDesc.add(new CntCombo("I", "IWT"));		//commented on 09.03.2013 as mailed by Suman da.
		
		paymentModeDesc = new ArrayList<CntCombo>();
		paymentModeDesc.add(new CntCombo("I", "Import"));
		paymentModeDesc.add(new CntCombo("E", "Export"));
		
		//New drop-down has been added as instructed by Suman da,on 09.03.2013. 
		cargoTypeDesc = new ArrayList<CntCombo>();
		cargoTypeDesc.add(new CntCombo("B", "Break Bulk"));
		cargoTypeDesc.add(new CntCombo("D", "Dry Bulk"));
		cargoTypeDesc.add(new CntCombo("L", "Liquid Bulk"));
		
		hazardousFlagDesc  = new ArrayList<CntCombo>();
		hazardousFlagDesc.add(new CntCombo("N", "No"));
		hazardousFlagDesc.add(new CntCombo("Y", "Yes"));
		
		ship_store_flgDesc  = new ArrayList<CntCombo>();
		ship_store_flgDesc.add(new CntCombo("N", "No"));
		ship_store_flgDesc.add(new CntCombo("Y", "Yes"));
		
		shutOutDesc  = new ArrayList<CntCombo>();
		shutOutDesc.add(new CntCombo("N", "No"));
		shutOutDesc.add(new CntCombo("Y", "Yes"));
		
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
	
	private IManEntryReqcacSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ManEntryReqcacSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IManEntryReqcacSBeanGeneric) obj;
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
		

//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//				
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,VesselCargoCompletionEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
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
		
//		GatepassLicenseEBean gateBean = new GatepassLicenseEBean();
//		
//		Date currentDate = new Date();
//		
//		String cfs_date_s = ModelUtil.dateTimeYYYYToString(currentDate);
//		gateBean.setCfs_date_s(cfs_date_s);
//		gateBean.setCfs_date(ModelUtil.stringToDateTimeYYYY(cfs_date_s));
		
//		///Added for ZONE-Id on 06.05.2013.
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 String user =sesInfo.getUserInfo().getUser_id();
			
		 this.getSession(zoneID);
		 /**zone-user filtration added on 04.06.2013 **/
		 SessionZoneFilter.setSessionUserZoneFilter(zoneID,user);
		 
//		 bean.setZone_id(zoneID);
//		 ///End
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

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
	@SuppressWarnings("deprecation")
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		System.out.println("addSave Method Start");
		if (actn != null) {
			bean = ((ManEntryReqcacAction) actn).getBean();			
		}

		ControllerUtil.setAuditInfo(request, bean);

		///Added for ZONE-Id
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		 ///End
		 try {
			    if (bean.getBl_date_s() != null && !bean.getBl_date_s().trim().isEmpty()) {

			        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			        sdf.setLenient(false);

			        Date blDate = sdf.parse(bean.getBl_date_s());
			        bean.setBl_date(blDate);
			    }
			} catch (ParseException e) {
			    e.printStackTrace();
			}
		 //newly added
		String val = bean.getTranshp_cargo_value_cif();
		if(!val.isEmpty()){
			bean.setCargo_value_fob(bean.getTranshp_cargo_value_cif());
		}
		//
		System.out.println("addSave Method Start-3");
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request, "Request for Wharfage Charge Assessment Added Successfully - <b><font color='navy'>"+((String[])ret)[1]+"</font></b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: " + ((Object[]) ret)[1]);			
		}
		System.out.println("addSave Method Start-4");
		((ManEntryReqcacAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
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
       
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		String user =sesInfo.getUserInfo().getUser_id();
		
		this.getSession(zoneID);
		/**zone-user filtration added on 04.06.2013 **/
		SessionZoneFilter.setSessionUserZoneFilter(zoneID,user);
		
		String strPK = (String) request.getParameter("pk");
				
		ManEntryReqcacEBean ret = (ManEntryReqcacEBean) objLocalRemote.getByPK(strPK);
		System.out.println("BL DATE -------------------->>"+ret.getBl_no() + ret.getBl_date());
		if(ret.getBl_date() != null) {
			ret.setBl_date_s(ret.getBl_date().toString());
		}
		//newly added.
		if(ret.getAppl_type_flag().equals("T")){
			if(!ret.getCargo_value_fob().equals(null)){
				ret.setTranshp_cargo_value_cif(ret.getCargo_value_fob());
			}
		}
		//
				
		if (actn != null)
		{
			((ManEntryReqcacAction) actn).setBean(ret);			
		}
		String key = ret.getReqcoc_document_number();
		if (key != null) {
			key = key.replace("-", "").replace("/", "");
		} else {
			key = "";
		}
		setCleanDocNo(key);
		System.out.println("key------------>>"+key + ret.getIgmsbdDoc() + ret.getIgmsbd());
		if(ret.getIgmsbdDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getIgmsbdDoc(),
											ret.getIgmsbd(),
											key,request);
		}
		else
		{
			ret.setIgmsbdDoc_msg("No File Found");
		}
		//-------------------------------------------------------------
		System.out.println("key------------>>"+key + ret.getBoeleodDoc() + ret.getBoeleod());
		if(ret.getBoeleodDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getBoeleodDoc(),
											ret.getBoeleod(),
											key,request);
		}
		else
		{
			ret.setBoeleodDoc_msg("No File Found");
		}
		//-------------------------------------------------------------
		System.out.println("key------------>>"+key + ret.getInvodDoc() + ret.getInvod());
		if(ret.getInvodDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getInvodDoc(),
											ret.getInvod(),
											key,request);
		}
		else
		{
			ret.setInvodDoc_msg("No File Found");
		}
		//-------------------------------------------------------------
		System.out.println("key------------>>"+key + ret.getPldDoc() + ret.getPld());
		if(ret.getPldDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getPldDoc(),
											ret.getPld(),
											key,request);
		}
		else
		{
			ret.setPldDoc_msg("No File Found");
		}
		//-------------------------------------------------------------
		System.out.println("key------------>>"+key + ret.getAodDoc() + ret.getAod());
		if(ret.getAodDoc()!=null){
			ControllerUtil.setFileToDownload(ret.getAodDoc(),
											ret.getAod(),
											key,request);
		}
		else
		{
			ret.setAodDoc_msg("No File Found");
		}
		//calculating rate.
		String s = calculateRateEdit(request,response,actn,"edit");
		
		
		
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		ControllerUtil.enableViewMode(request);	
		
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
			bean = ((ManEntryReqcacAction) actn).getBean();
		}
		ManEntryReqcacEBean oldBean = (ManEntryReqcacEBean) objLocalRemote.getByPK(bean.getReqcoc_document_number());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, "Request for Wharfage Charge Assessment Modified Successfully");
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
		
		Object ob = (Object) strPK;
		Object ret = objLocalRemote.delete(ob);       
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Request for Wharfage Charge Assessment Deleted Successfully ");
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
				sesInfo.getUserInfo().getLastLoginDate(),
				sesInfo.getUserInfo().getSelectedZoneID()
		  };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		System.out.println("ArrayList Size------>>>"+ret.size());
		
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ManEntryReqcacEBean.class.getName());
		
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
		/* ************** Calculate Amount Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("calculateAmount")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		/* ************** Calculate Rate Page 02.05.2013 ************** */
		/*if (vTask != null && vTask.length() > 0 && vTask.equals("calculateRate")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}*/
		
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
	
	@SuppressWarnings("null")
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		String vTask = (String) request.getParameter("task");
		if (actn != null)
		{
			bean = ((ManEntryReqcacAction) actn).getBean();
		}
		if (bean != null) {
			
			
			/** MANDATORY FIELD VALIDATION START. **/
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_name(),"Vessel No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vcn",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgentNameDesc(),"CHA Agent","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.agency_code",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getHsCommDesc(),"Cargo Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.comm_code",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getConsigneeExporterName(),"Consignee","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.consigneeExporterName",chkFldErrMsg);
				found = true;
			}
			
			//end of addition.
			
			//New validation added on 09.06.2026.
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOrgDesPortName(),"Origin/Destination","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.orgDesPortName",chkFldErrMsg);
				found = true;
			}
			
			if(bean.getShut_out().equalsIgnoreCase("Y")){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getOld_ia_ea_no(),"Old Export Appl. No.","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.old_ia_ea_no",chkFldErrMsg);
					found = true;
				}
			}
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getUom2Desc(),"UOM for Quantity 2","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.uom_2",chkFldErrMsg);
				found = true;
			}*/
			/** MANDATORY FIELD VALIDATION END. **/
			
			/** NUMERIC FIELD VALIDATION START. **/
			if(bean.getAppl_type_flag().equalsIgnoreCase("I") || bean.getAppl_type_flag().equalsIgnoreCase("T") )
			{
				//New validation added on 02.04.2013.
				chkFldErrMsg = ValidateUtil.chkFld(bean.getBl_no(),"BL No","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.bl_no",chkFldErrMsg);
					found = true;
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getBl_date_s(),"BL Date","M");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.bl_date_s",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_no(),"IGM No","MPI#7");
				if (chkFldErrMsg != null) {
					addFieldError("bean.igm_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSb_number(),"SB/BOE Number","PI#10");
				if (chkFldErrMsg != null) {
					addFieldError("bean.sb_number",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getLine_no(),"IGM Line No","MPI#7");
				if (chkFldErrMsg != null) {
					addFieldError("bean.line_no",chkFldErrMsg);
					found = true;
				}
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSub_line_no(),"IGM Sub Line No","MPI#7");
				if (chkFldErrMsg != null) {
					addFieldError("bean.sub_line_no",chkFldErrMsg);
					found = true;
				}
				
				
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLine_no(),"IGM Line No","PI#7");
			if (chkFldErrMsg != null) {
				addFieldError("bean.line_no",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSub_line_no(),"IGM Sub Line No","PI#7");
			if (chkFldErrMsg != null) {
				addFieldError("bean.sub_line_no",chkFldErrMsg);
				found = true;
			}
			
			
			
			if(bean.getAppl_type_flag().equalsIgnoreCase("E") )
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSb_number(),"SB/BOE Number","MPI#10");
				if (chkFldErrMsg != null) {
					addFieldError("bean.sb_number",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_no(),"IGM No","PI#7");
				if (chkFldErrMsg != null) {
					addFieldError("bean.igm_no",chkFldErrMsg);
					found = true;
				}
			}
			//New validation added on 14.03.2013.
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_pkg(),"No of Packages","PF#10,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.no_of_pkg",chkFldErrMsg);
				found = true;
			}
			//End of addition.
			chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity_1(),"Quantity (MT)","MPF#15,3");
			if (chkFldErrMsg != null) {
				addFieldError("bean.quantity_1",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity_2(),"Quantity (UOM)","MPF#15,3");
			if (chkFldErrMsg != null) {
				addFieldError("bean.quantity_2",chkFldErrMsg);
				found = true;
			}
			
			
			/** NUMERIC FIELD VALIDATION END. **/
			/** DATE FIELD VALIDATION START. **/
			if(bean.getAppl_type_flag().equalsIgnoreCase("I") || bean.getAppl_type_flag().equalsIgnoreCase("T") )
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_date(),"IGM Date","MD$LECD",null, null); 
				if (chkFldErrMsg != null) { 
					addFieldError("bean.igm_no",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSb_date(),"SB Date","DT$LECDT",null, null); 
				if (chkFldErrMsg != null) { 
					addFieldError("bean.sb_date_s",chkFldErrMsg);
					found = true;
				}
			}
			
			if(bean.getAppl_type_flag().equalsIgnoreCase("E"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getSb_date(),"SB Date","MDT$LECDT",null, null); 
				if (chkFldErrMsg != null) { 
					addFieldError("bean.sb_date_s",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_date(),"IGM Date","D$LECD",null, null); 
				if (chkFldErrMsg != null) { 
					addFieldError("bean.igm_no",chkFldErrMsg);
					found = true;
				}
			}
			/** DATE FIELD VALIDATION END. **/
			
			/** new FOB/CIF Validation added on 29.03.2013.  **/
			if(bean.getAppl_type_flag().equalsIgnoreCase("I")){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_value_cif(),"Cargo CIF Value","MPF#15,3");
				if (chkFldErrMsg != null) {
					addFieldError("bean.cargo_value_cif",chkFldErrMsg);
					found = true;
				}
			}else if(bean.getAppl_type_flag().equalsIgnoreCase("E")){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_value_fob(),"Cargo FOB Value","MPF#15,3");
				if (chkFldErrMsg != null) {
					addFieldError("bean.cargo_value_fob",chkFldErrMsg);
					found = true;
				}
			}else if(bean.getAppl_type_flag().equalsIgnoreCase("T")){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getTranshp_cargo_value_cif(),"Cargo FOB Value","MPF#15,3");
				if (chkFldErrMsg != null) {
					addFieldError("bean.transhp_cargo_value_cif",chkFldErrMsg);
					found = true;
				}
			}
			/** end of addition on 29.03.2013. **/
			
			/** Solman no is :8000001503. **/
			
			if(bean.getAppl_type_flag().equalsIgnoreCase("E"))
			{
				if(bean.getSb_number()!="" && bean.getSb_date_s()!="")
				{
				Object[] sbValues=(Object[]) objLocalRemote.validateSbNoDtCheck(new Object[]{bean.getSb_number(),bean.getSb_date_s()});
				String val = (String)sbValues[0];
				
				if (val.equals("N")) {
					System.out.println("validateSbNoDtCheck - " + "bean.sb_number - " + "Requested SB/BOE Number Allready exists for SB/BOE Date");
					addFieldError("bean.sb_number",
							"Requested SB/BOE Number Allready exists for SB/BOE Date ");
				
					found = true;
				}
				}
				
			}
			/** Solman no is :8000001503. **/
			
			/********************* License/BG Date Validation : Soumita ******************************/
			if (bean.getAgency_code() != null && bean.getAgency_code().length() > 0) {				
				String isPresent = objLocalRemote.isLicenseOrBGDateAvailable(bean.getAgency_code(),bean.getAgentCategory());
				if (isPresent != null || isPresent.length()>0 ) {
					if(!isPresent.equals("Y")){
						if(isPresent.equals("N")){
							System.out.println("isLicenseOrBGDateAvailable - " + "bean.agency_code - " + "Licence Date or BG Date or both are expired");
							addFieldError("bean.agency_code",
								"Licence Date or BG Date or both are expired");
							found = true;
						}
						else{
							System.out.println("isLicenseOrBGDateAvailable - " + "bean.agency_code - " + isPresent);
							addFieldError("bean.agency_code",isPresent);
							found = true;
						}
					}	
				}
			}
			
			if (vTask != null && vTask.length() > 0 && !vTask.equals("calculateAmount")) 
			{
				if (bean.getIgmsbdDoc() == null) {
				    addFieldError("bean.igmsbdDoc", "IGM / Shipping Bill Document is required");
				    found = true;
				}
			}
			
			/********************* License/BG Date Validation : Soumita ******************************/
						
		}
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
		System.out.println("validateAddEdit"+found);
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
			double requestedQuantity=0;
			try {
				requestedQuantity = Double.parseDouble(bean.getQuantity_1());
			} catch (NumberFormatException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
			int requestedPkgs=0;
			try {
				String pkgStr = bean.getNo_of_pkg();
				if(pkgStr != null && !pkgStr.trim().isEmpty()) {
				    requestedPkgs = Integer.parseInt(pkgStr.trim());
				}
			} catch (NumberFormatException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			double rfob=0;
			try {
				String cargoValueStr = bean.getCargo_value_fob();
				if(cargoValueStr != null && !cargoValueStr.trim().isEmpty()) {
				    rfob = Double.parseDouble(cargoValueStr.trim());
				}
			} catch (NumberFormatException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
				if (bean.getAppl_type_flag().equals("I") || bean.getAppl_type_flag().endsWith("T")) 
				{
					boolean iflag = false;
					Object[] igmValues = (Object[]) objLocalRemote
							.validateIgm(new Object[] {
									bean.getAppl_type_flag(), bean.getIgm_no(),
									bean.getIgm_date_s(), bean.getLine_no(),
									bean.getSub_line_no() });
					double igmQuantity = (Double) igmValues[0];
					int pkgs = (Integer) igmValues[1];
					
					if (requestedQuantity > igmQuantity) {
							System.out.println("validateIgm - "+"bean.quantity_1 - " + "Requested Quantity is Greater than IGM/Shipping Bill Quantity");
							addFieldError("bean.quantity_1",
									"Requested Quantity is Greater than IGM/Shipping Bill Quantity");
						
						iflag = true;
					}
					if (requestedPkgs > pkgs) {
							System.out.println("validateIgm - "+"bean.no_of_pkg - " + "Error: Requested No. of Packages is Greater than IGM/Shipping Bill Quantity");
							addFieldError("bean.no_of_pkg",
									"Error: Requested No. of Packages is Greater than IGM/Shipping Bill Quantity");
						
						iflag = true;
					}
					if (iflag) {
						try {
							showForAdd(request, response);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						if (pageName.equals("add")) {
							ControllerUtil.setPageName(request, ADD_PAGE_NAME);
						}

						else if (pageName.equals("edit")) {
							ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
						}
						return (Object) new Object[] { pageName,
								getFieldErrors() };
					} else {
						return null;
					}
				}
				else
				{
					boolean sflag = false;
					Object[] sbValues=(Object[]) objLocalRemote.validateShippingBill(new Object[]{bean.getSb_number(),bean.getSb_date_s()});
					double sbQuantity = (Double) sbValues[0];
					double fob=(Double) sbValues[1];
					int pkgs = (Integer) sbValues[2];

					
					if (requestedQuantity > sbQuantity) {
							System.out.println("validateShippingBill - "+"bean.quantity_1 - " + "Requested Quantity is Greater than IGM/Shipping Bill Quantity");
							addFieldError("bean.quantity_1",
									"Requested Quantity is Greater than IGM/Shipping Bill Quantity");
						
							sflag = true;
					}
					
					if (requestedPkgs > pkgs) {
						
							addFieldError("validateShippingBill - "+"bean.no_of_pkg - ",
									"Requested No. of Packages is Greater than IGM/Shipping Bill Quantity");
						
							sflag = true;
					}
					
					if (rfob > fob) {
						
							addFieldError("bean.cargo_value_fob",
									"Requested FOB is Greater than IGM/Shipping Bill FOB");
						
							sflag = true;
					}
					
					if (sflag) {
						try {
							showForAdd(request, response);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						if (pageName.equals("add")) {
							ControllerUtil.setPageName(request, ADD_PAGE_NAME);
						}

						else if (pageName.equals("edit")) {
							ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
						}
						return (Object) new Object[] { pageName,
								getFieldErrors() };
					} else {
						return null;
					}
				}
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
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		String user =sesInfo.getUserInfo().getUser_id();
		
		this.getSession(zoneID);
		/**zone-user filtration added on 04.06.2013 **/
		SessionZoneFilter.setSessionUserZoneFilter(zoneID,user);
		
		/*String vessel =  ControllerUtil.getFieldValueFrmFilteredSearch("reqcoc_document_number",request);
		String igm =  ControllerUtil.getFieldValueFrmFilteredSearch("created_on_s",request);
		String igmDt =  ControllerUtil.getFieldValueFrmFilteredSearch("ref_cfs_no",request);
		String impExp =  ControllerUtil.getFieldValueFrmFilteredSearch("ref_assessment_date_s",request);
		String agent =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_number",request);
		String vessel =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
		String igm =  ControllerUtil.getFieldValueFrmFilteredSearch("agentNameDesc",request);
		String igmDt =  ControllerUtil.getFieldValueFrmFilteredSearch("hsCommDesc",request);
		String impExp =  ControllerUtil.getFieldValueFrmFilteredSearch("quantity_2",request);
		String agent =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_fob_cif",request);
		String impExp =  ControllerUtil.getFieldValueFrmFilteredSearch("total_amount",request);
		String agent =  ControllerUtil.getFieldValueFrmFilteredSearch("cargo_fob_cif",request);
		
		//SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vessel,
				igm,
				igmDt,
				impExp,
				agent,
				
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	*/
		
		
		
		/** filterdShow modified on 30.03.2013,as instructed by Suman da. **/

// Commenting Old Code Block to implement pagination		
//		Object[] value= {(Object[]) ControllerUtil.getFieldValueFrmFilteredSearchMultiple("reqcoc_document_number,created_on_s,ref_cfs_no,ref_assessment_date_s,vessel_number,vessel_name,agentNameDesc,hsCommDesc,quantity_2,cargo_fob_cif,total_amount", request)
//							,zoneID};		 
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(value);

		Object value= ControllerUtil.getFieldValueFrmFilteredSearchMultiple("reqcoc_document_number,created_on_s,ref_cfs_no,ref_assessment_date_s,vessel_number,vessel_name,agentNameDesc,hsCommDesc,quantity_2,cargo_fob_cif,total_amount", request);
		
		String[] newValue=new String[((String[]) value).length+1];
		for(int i=0;i<newValue.length-1;i++)
		{
			newValue[i]=((String[]) value)[i];
		}
		newValue[newValue.length-1]=zoneID;
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow( ControllerUtil.getShowPageRangeParam(newValue,request) );
		ControllerUtil.setPagination(ret, request);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ManEntryReqcacEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	
	@SuppressWarnings("unchecked")
	public String lookUpAgentCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgentCd(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	@SuppressWarnings("unchecked")
	public String lookUpRateCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpRateCd(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GatepassRateViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	public String lookUpVCN(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		/** added 05.06.2013 **/
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone =sesInfo.getUserInfo().getSelectedZoneID();
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVCN(new Object[]{null,zone});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ManEntryReqcacEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	// Added By Ayan@20-05-2013
	public String lookUpAutoVCN(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId = sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoVCN(new String[]{"vesselNo","%"+request.getParameter("term")+"%",
																										"zoneId",zoneId}));
		return "ajaxReturn";
	}
	
	public String lookUpAgencyTypeQualifier(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgencyTypeQualifier(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PartyFunctionCodeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	public String lookUpAgency(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgency(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentValidViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		if(params.equals("N"))
			request.setAttribute(ControllerUtil.Lookup_Disable_Value,"3###Bank A/C not Found"); //added by Sumoy
			//added by soumita for 15 character a/c no. validation
			//request.setAttribute(ControllerUtil.Lookup_Disable_Value_For_Length,"3###Bank A/C No. should not be higher than 15 Characters.");
		
		return "lookup"; // Forward name
	}
	
	public String lookUpAutoAgency(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoAgency(new String[]{"agent","%"+request.getParameter("term")+"%",request.getParameter("bean.ship_store_flg")}));
		return "ajaxReturn";
	}
	
	public String lookUpBillPartyCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpBillPartyCode(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/* CargoType query has been commented on 09.03.2013,as instructed by Suman da. */
	/* Query has been modified on 08.03.0213,as instructed by Subhabrata da. */
	/*public String lookUpCargoType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoType(null);
		if (ret != null)
		try {
			//ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
			ControllerUtil.setLookupResult(request, response, ret, WharfageRateMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}*/
	
	/*public String lookUpUOM2(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOM2(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; 
	}*/
	@SuppressWarnings("unchecked")
	public String lookUpCommodityCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCommodityCode(null);
		if (ret != null)
		try {
			//ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
			ControllerUtil.setLookupResult(request, response, ret, WharfageRateMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; 
	}
	
	public String lookUpAutoCommodityCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoCommodityCode(new String[]{"commodity","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	/** New LOV added on 14.03.2013, as instructed by Suman da. **/
	@SuppressWarnings("unchecked")
	public String lookUpConsignee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpConsignee(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ConsigneeExporterMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup";
	}
	
	public String lookUpAutoConsignee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoConsignee(new String[]{"consignee","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	@SuppressWarnings("unchecked")
	public String lookUpPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPort(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup";
	}
	
	/* new Lookup method added on 26.04.2013. **/
	@SuppressWarnings("unchecked")
	public String lookUpExportAppl(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpExportAppl(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ExportApplViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; 
	}
	
	@SuppressWarnings("unchecked")
	public String lookUpAutoExportAppl(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUpAutoExportAppl(new String[]{"exportNo","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	@SuppressWarnings("unchecked")
	public String calculateAmount(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		System.out.println("Calling calculateAmount");
//		String strPK = (String) request.getParameter("pk");
//		
//		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length>0){
//		int i = 0;
//		while (stPkValues.hasMoreTokens())
//			pkValArry[i++] = stPkValues.nextToken();
//		}
		
		if (actn != null) {
			bean = ((ManEntryReqcacAction) actn).getBean();
		}
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		String val = bean.getTranshp_cargo_value_cif();
		if(!val.isEmpty()){
			bean.setCargo_value_cif(bean.getTranshp_cargo_value_cif());
		}
		
		Object ret = (Object) objLocalRemote.calculateAmount(bean);
		if (ret != null) 
		{
			String[] rates = (String[]) ret.toString().split("<P>");
			
//			@SuppressWarnings("rawtypes")
//			ArrayList popupMsg = new ArrayList();
//			popupMsg.add("<font size=\"3\" face=\"verdana\">Assessed Amount is :</font>");
//			popupMsg.add("");
//			popupMsg.add("<font size=\"2\" face=\"verdana\"><b>" + rates[1]
//					+ "</b></font>");
//			popupMsg.add("<font size=\"2\" face=\"verdana\"><b>" + rates[2]
//					+ "</b></font>");
//			popupMsg.add("<font size=\"2\" face=\"verdana\"><b>" + rates[3]
//					+ "</b></font>");
//			popupMsg.add("<font size=\"2\" face=\"verdana\"><b>" + rates[4]
//					+ "</b></font>");
//			ControllerUtil.setPopupMessage(request, response, popupMsg, ControllerUtil.POPUP_MESSAGE_INFO_LEFT_ALIGN);
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			
			DecimalFormat amtFormat = new DecimalFormat("0");	//added on 13.05.2013,by prosenjit.
			/*bean.setAssessed_amount(amtFormat.format(rates[5].toString().trim()));
			bean.setService_tax(amtFormat.format(rates[6].toString().trim()));
			bean.setTotal_amount(amtFormat.format(rates[8].toString().trim()));*/
			double ass_amt_d = Double.parseDouble(rates[5].toString().trim());
			double st_d = Double.parseDouble(rates[6].toString().trim());
			double tot_amt_d = Double.parseDouble(rates[8].toString().trim());
			
			if(ass_amt_d>0.0){
				bean.setAssessed_amount(amtFormat.format(ass_amt_d));
			}else{
				bean.setAssessed_amount("0");
			}
			if(st_d>0.0){
				bean.setService_tax(amtFormat.format(st_d));
			}else{
				bean.setService_tax("0");
			}
			if(tot_amt_d>0.0){
				bean.setTotal_amount(amtFormat.format(tot_amt_d));
			}else{
				bean.setTotal_amount("0");
			}
			
			// Penalty Calculation
			
			/*Date serviceDate=bean.getService_date();
			Date sysDate=new Date();
			double penaltyAmount=0;
			long diff=(sysDate.getTime()-serviceDate.getTime())/(1000*24*3600);
			if(diff > 0)
			{
				penaltyAmount=(Double.parseDouble(rates[8].toString().trim())*(16.25)*diff) /(365*100);
			}
			DecimalFormat df=new DecimalFormat("###############.##");
			bean.setPenality_amt(df.format(penaltyAmount));
			
			double totalAmount=Double.parseDouble(rates[8].toString().trim())+penaltyAmount;
			
			bean.setTotal_payable_amount(df.format(totalAmount));*/
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			//return "add";
			return add(request,response,actn);
		}
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList errMsg = new ArrayList();
			errMsg.add("<font size=\"3\" face=\"verdana\">Cannot Calculate Amount</font>");
			ControllerUtil.setPopupMessage(request, response, errMsg,ControllerUtil.POPUP_MESSAGE_INFO_LEFT_ALIGN);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			//return "add";
			return add(request,response,actn);
		}
	}
	@SuppressWarnings("unchecked")
	public String calculateWharfageAmount(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		System.out.println("Calling calculateWharfageAmount");
		
		if (actn != null) {
			bean = ((ManEntryReqcacAction) actn).getBean();
		}
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		String val = bean.getTranshp_cargo_value_cif();
		if(!val.isEmpty()){
			bean.setCargo_value_cif(bean.getTranshp_cargo_value_cif());
		}
		
		Object ret = (Object) objLocalRemote.calculateAmount(bean);
		if (ret != null) 
		{
			String[] rates = (String[]) ret.toString().split("<P>");
			DecimalFormat amtFormat = new DecimalFormat("#0");	//added on 13.05.2013,by prosenjit.
			
			double ass_amt_d = Double.parseDouble(rates[5].toString().trim());
			double st_d = Double.parseDouble(rates[6].toString().trim());
			double tot_amt_d = Double.parseDouble(rates[8].toString().trim());
			
			if(ass_amt_d>0.0){
				bean.setAssessed_amount(amtFormat.format(ass_amt_d));
			}else{
				bean.setAssessed_amount("0");
			}
			if(st_d>0.0){
				bean.setService_tax(amtFormat.format(st_d));
			}else{
				bean.setService_tax("0");
			}
			if(tot_amt_d>0.0){
				bean.setTotal_amount(amtFormat.format(tot_amt_d));
			}else{
				bean.setTotal_amount("0");
			}
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			//return "add";
			return add(request,response,actn);
		}
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList errMsg = new ArrayList();
			errMsg.add("<font size=\"3\" face=\"verdana\">Cannot Calculate Amount</font>");
			ControllerUtil.setPopupMessage(request, response, errMsg,ControllerUtil.POPUP_MESSAGE_INFO_LEFT_ALIGN);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			//return "add";
			return add(request,response,actn);
		}
	}
	
	public String getConvertedQuantity(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String pageName = (String) request.getParameter("pageName");
		String quantity=request.getParameter("quantity");
		String uom=request.getParameter("uom");
		String comm=request.getParameter("comm");		//New param added on 19.06.2013
		
//		if (actn != null)
//		{
//			cargoBean = ((CargoLogSheetAction) actn).getCargoBean();
//		}
		Object[] param={uom,quantity,comm};
		
		if (!quantity.equalsIgnoreCase("") && !uom.equalsIgnoreCase("")) {
			String ret =  objLocalRemote.getConvertedQuantity(param).toString();
			//String ret = ret_arr[1];
			//String ret2 = 
			ControllerUtil.setAjaxReturnData(request,response,ret);
			return "ajaxReturn";
		}
		ControllerUtil.setAjaxReturnData(request,response,"");
		return "ajaxReturn";
		
		
		
//		try {
//			
//			String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
//			String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
//										CargoLogSheetGangDetailEBean.class.getName(),
//										CargoLogSheetContainerDetailEBean.class.getName(),
//										CargoLogSheetStoppageDetailEBean.class.getName(),
//										CargoLogSheetEquipmentDetailEBean.class.getName(),
//										CargoLogSheetPassengerDetailEBean.class.getName(),
//										CargoLogSheetTankerDetailEBean.class.getName(),
//										CargoLogSheetEmployeeEBean.class.getName()};
//			
//			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
//			
//			
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		
//		ControllerUtil.setActiveTag(request, "1");
//		if(pageName.equals("add"))
//			return "add";
//		else
//			return "edit";
	}
	
	/*public String getConvertFact(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String pageName = (String) request.getParameter("pageName");
		String quantity=request.getParameter("quantity");
		String uom=request.getParameter("uom");
		
		Object[] param={uom,quantity};
		
		if (!quantity.equalsIgnoreCase("") && !uom.equalsIgnoreCase("")) {
			String ret =  objLocalRemote.getConvertedQuantity(param).toString();
			ControllerUtil.setAjaxReturnData(request,response,ret);
			return "ajaxReturn";
		}
		ControllerUtil.setAjaxReturnData(request,response,"");
		return "ajaxReturn";
		
	}*/
	
	
	public String calculateRate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((ManEntryReqcacAction) actn).getBean();
		}
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		Object ret = (Object) objLocalRemote.calculateRate(bean);
		double ret_d = Double.parseDouble(ret.toString());
		//if (ret != null) 
		if(ret_d>0.0)
		{
			//bean.setRate(ret.toString());
			DecimalFormat amtFormat = new DecimalFormat("0.00");	//added on 13.05.2013,by prosenjit.
			bean.setRate(amtFormat.format(ret_d));
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			//return "add";
			return add(request,response,actn);
		}
		else
		{
			bean.setRate("0");
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			//return "add";
			return add(request,response,actn);
		}
	}
	
	/** New method added on 08.05.2013. by Prosenjit. **/
	public String calculateRateAmtOnCargoTrade(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((ManEntryReqcacAction) actn).getBean();
		}
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		Object ret = (Object) objLocalRemote.calculateRate(bean);
		double ret_d = Double.parseDouble(ret.toString());
		//if (ret != null) 
		if(ret_d>0.0)
		{
			//bean.setRate(ret.toString());
			DecimalFormat amtFormat = new DecimalFormat("0.00");	//added on 13.05.2013,by prosenjit.
			bean.setRate(amtFormat.format(ret_d));
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			//return "add";
			//return add(request,response,actn);
			return calculateWharfageAmount(request,response,actn);
		}
		else
		{
			bean.setRate("0");
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			//return "add";
			//return add(request,response,actn);
			return calculateWharfageAmount(request,response,actn);
		}
	}
	
	public String calculateRateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) throws Exception {
		
		if (actn != null) {
			bean = ((ManEntryReqcacAction) actn).getBean();
		}
		//bean=(ManEntryReqcacEBean)actn;
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		Object ret = (Object) objLocalRemote.calculateRate(bean);
		double ret_d = Double.parseDouble(ret.toString());
		//if (ret != null) 
		if(ret_d>0.0)
		{
			DecimalFormat amtFormat = new DecimalFormat("#0");	//added on 13.05.2013,by prosenjit.
			bean.setRate(amtFormat.format(ret_d));
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			//return "add";
			/*if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			  return "add";
			}
			else
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			  return "edit";
			}*/
		}
		else
		{
			bean.setRate("0");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			//return "add";
			/*if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			  return "add";
			}
			else
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			  return "edit";
			}*/
		}
		return "cal";
	}
	
	public String lookupPortNm(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupPortNm(null));
		return "ajaxReturn";
	}
	
	public String lookupAutoPortNm(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoPortNm(new String[]{"port","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	public void getSession(String zone_id) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_SESSION ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
			rs1.close();
			stmt1.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		String sql=" INSERT INTO GN_ACTIVE_SESSION VALUES ('"+zone_id+"')";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	/** Solman no is :8000001503. **/
	public String validateSBNoDate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((ManEntryReqcacAction) actn).getBean();
		}
		
		boolean found = false;
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		
		if (bean != null) {
					
			if(bean.getAppl_type_flag().equalsIgnoreCase("E"))
			{
				if(bean.getSb_number()!="" && bean.getSb_date_s()!="")
				{
				Object[] sbValues=(Object[]) objLocalRemote.validateSbNoDtCheck(new Object[]{bean.getSb_number(),bean.getSb_date_s()});
				String val = (String)sbValues[0];
				
				if (val.equals("N")) {
					
					addFieldError("bean.sb_number","Requested SB/BOE Number Allready exists for SB/BOE Date");
					found = true;
				}
				}
			}
		}
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
		return null;

	}
	
	public String getCleanDocNo() {
		return cleanDocNo;
	}
	public void setCleanDocNo(String cleanDocNo) {
		this.cleanDocNo = cleanDocNo;
	}
	
	/** Solman no is :8000001503. **/
	
}
