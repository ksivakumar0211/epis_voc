package controller.containerOperations.transaction.advancedContainers;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.transaction.advancedContainers.IAdvancedContainersSBeanGeneric;
import model.containerOperations.transaction.advancedContainers.AdvancedContainersEBean;
import model.containerOperations.util.Container;
import controller.common.pageControl.CntCombo;
import controller.containerOperations.util.SelectOptions;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class AdvancedContainersAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IAdvancedContainersSBeanGeneric objLocalRemote = null;
	private AdvancedContainersEBean bean;
	private boolean flag = false;
	
	
	private ArrayList<CntCombo> delFlagDesc;
	
	private ArrayList<CntCombo> containerLengthList;
	private ArrayList<CntCombo> vesselTypeList;
	private ArrayList<CntCombo> movementTypeList;
	private ArrayList<CntCombo> loadingStatusList;
	private ArrayList<CntCombo> daySlabList;
	private ArrayList<CntCombo> securityTypeList;
	private ArrayList<CntCombo> currencyList;
	
	private ArrayList<CntCombo> yesNoList;
	private ArrayList<CntCombo> entryTypeList;
	private ArrayList<CntCombo> handlingOpeartionTypeList;
	private ArrayList<CntCombo> noYesList;
	

	private ArrayList<CntCombo> icdOrCfsList;
	private ArrayList <CntCombo> zoneList;
	
			
	public ArrayList<CntCombo> getYesNoList() {
		return yesNoList;
	}
	public void setYesNoList(ArrayList<CntCombo> yesNoList) {
		this.yesNoList = yesNoList;
	}
	public ArrayList<CntCombo> getEntryTypeList() {
		return entryTypeList;
	}
	public void setEntryTypeList(ArrayList<CntCombo> entryTypeList) {
		this.entryTypeList = entryTypeList;
	}
	public ArrayList<CntCombo> getHandlingOpeartionTypeList() {
		return handlingOpeartionTypeList;
	}
	public void setHandlingOpeartionTypeList(
			ArrayList<CntCombo> handlingOpeartionTypeList) {
		this.handlingOpeartionTypeList = handlingOpeartionTypeList;
	}


	
	public IAdvancedContainersSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IAdvancedContainersSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}
	public ArrayList<CntCombo> getVesselTypeList() {
		return vesselTypeList;
	}
	public void setVesselTypeList(ArrayList<CntCombo> vesselTypeList) {
		this.vesselTypeList = vesselTypeList;
	}
	public ArrayList<CntCombo> getMovementTypeList() {
		return movementTypeList;
	}
	public void setMovementTypeList(ArrayList<CntCombo> movementTypeList) {
		this.movementTypeList = movementTypeList;
	}
	public ArrayList<CntCombo> getLoadingStatusList() {
		return loadingStatusList;
	}
	public void setLoadingStatusList(ArrayList<CntCombo> loadingStatusList) {
		this.loadingStatusList = loadingStatusList;
	}
	public ArrayList<CntCombo> getDaySlabList() {
		return daySlabList;
	}
	public void setDaySlabList(ArrayList<CntCombo> daySlabList) {
		this.daySlabList = daySlabList;
	}
	public ArrayList<CntCombo> getSecurityTypeList() {
		return securityTypeList;
	}
	public void setSecurityTypeList(ArrayList<CntCombo> securityTypeList) {
		this.securityTypeList = securityTypeList;
	}
	public ArrayList<CntCombo> getCurrencyList() {
		return currencyList;
	}
	public void setCurrencyList(ArrayList<CntCombo> currencyList) {
		this.currencyList = currencyList;
	}



	
	public ArrayList<CntCombo> getContainerLengthList() {
		return containerLengthList;
	}
	public void setContainerLengthList(ArrayList<CntCombo> containerLengthList) {
		this.containerLengthList = containerLengthList;
	}



	public ArrayList<CntCombo> getNoYesList() {
		return noYesList;
	}
	public void setNoYesList(ArrayList<CntCombo> noYesList) {
		this.noYesList = noYesList;
	}
	
	public ArrayList<CntCombo> getIcdOrCfsList() {
		return icdOrCfsList;
	}
	public void setIcdOrCfsList(ArrayList<CntCombo> icdOrCfsList) {
		this.icdOrCfsList = icdOrCfsList;
	}
	
	public ArrayList<CntCombo> getZoneList() {
		return zoneList;
	}
	public void setZoneList(ArrayList<CntCombo> zoneList) {
		this.zoneList = zoneList;
	}
	
	
	public AdvancedContainersAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No")); 
		
		containerLengthList = SelectOptions.containerLengthList();
		vesselTypeList = SelectOptions.vesselTypeList();
		movementTypeList = SelectOptions.movementTypeList();
		loadingStatusList = SelectOptions.loadingStatusList();
		daySlabList = SelectOptions.daySlabList();
		securityTypeList = SelectOptions.securityTypeList();
		currencyList = SelectOptions.currencyList();
		
		yesNoList = SelectOptions.yesNoList();
		entryTypeList = SelectOptions.entryTypeList();
		handlingOpeartionTypeList = SelectOptions.handlingOpeartionTypeList();
		noYesList = SelectOptions.noYesList();
		
		icdOrCfsList=new ArrayList<CntCombo>();
		icdOrCfsList.add(new CntCombo("CFS", "CFS"));
		icdOrCfsList.add(new CntCombo("ICD", "ICD"));
		
		zoneList=new ArrayList<CntCombo>();
		zoneList.add(new CntCombo("A", "A"));
		//zoneList.add(new CntCombo("B", "B"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IAdvancedContainersSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AdvancedContainersSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAdvancedContainersSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//				
//		String[] obArry = {	sesInfo.getUserInfo().getUser_id()};
//		
//		
//		if(obArry.length == 0){
//			@SuppressWarnings("rawtypes")
//			ArrayList ret = (ArrayList) objLocalRemote.show("SM");
//			if (ret != null) {
//				ControllerUtil.setShowPageGridData(request,null,ret,AdvancedContainersEBean.class.getName());
//			}
//		}
//		else{
//			
//			@SuppressWarnings("rawtypes")
//			ArrayList ret = (ArrayList) objLocalRemote.show("");
//			if (ret != null) {
//				ControllerUtil.setShowPageGridData(request,null,ret,AdvancedContainersEBean.class.getName());
//			}
//		}
//		
		
		ControllerUtil.setPageName(request, "ContainerOperations.Transaction.Advanced Containers.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
 		showForAdd(request, response);
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Rental Charges.Add");		

		return "add";
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public AdvancedContainersEBean getBean() {
		return bean;
	}
	public void setBean(AdvancedContainersEBean bean) {
		this.bean = bean;
	}
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((AdvancedContainersAction) actn).getBean();
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();
		
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((AdvancedContainersAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "ContainerOperations.Transaction.Advanced Containers.Add");
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String pk = (String) request.getParameter("pk");
		AdvancedContainersEBean ret = (AdvancedContainersEBean) objLocalRemote.getByPK(pk);
		
		if (actn != null)
		{
			((AdvancedContainersAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "ContainerOperations.Transaction.Advanced Containers.Edit");
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		04-May-2012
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
			bean = ((AdvancedContainersAction) actn).getBean();
		}
		String pks = bean.getCont_log_srlno() + "," + bean.getLog_sheet_no() + "," + bean.getContainer_no();
		AdvancedContainersEBean oldBean = (AdvancedContainersEBean) objLocalRemote.getByPK(pks);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		04-May-2012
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
	* Date of Creation:		20-APR-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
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
			ControllerUtil.setShowPageGridData(request,null,ret,AdvancedContainersEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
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
			bean = ((AdvancedContainersAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Container Log Srl No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCont_log_srlno(),"Container Log Srl No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.cont_log_srlno",chkFldErrMsg);
				found = true;
			}
			/* 'Container Log Srl No' Field validation Ends */
			
			/* 'Log Sheet No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLog_sheet_no(),"Log Sheet No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.log_sheet_no",chkFldErrMsg);
				found = true;
			}
			/* 'Log Sheet No' Field validation Ends */
			
			/* 'Container No' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getContainer_no(),"Container No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.container_no",chkFldErrMsg);
				found = true;
			}
			/* 'Container No' Field validation Ends */
			
			/* 'Container size in foot' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getContainer_length_in_foot(),"Container size in foot","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.container_length_in_foot",chkFldErrMsg);
				found = true;
			}
			/* 'Container size in foot' Field validation Ends */
			
			/* 'SICAL or NOT' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPsa_sical(),"SICAL or NOT","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.psa_sical",chkFldErrMsg);
				found = true;
			}
			/* 'SICAL or NOT' Field validation Ends */
			
			
			/* 'ADO Available' Field validation Starts */
			
			
		
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAdo_available(),"ADO Available","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.ado_available",chkFldErrMsg);
				found = true;
			}
			/* 'ADO Available' Field validation Ends */
			
			/* 'Vcn number' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVcn(),"VCN Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vcn",chkFldErrMsg);
				found = true;
			}
			/* 'Vcn number' Field validation Ends */
			
			/* 'Agent Name' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_name(),"Agent Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.agent_name",chkFldErrMsg);
				found = true;
			}
			/* 'Agent Name' Field validation Ends */
			
			/* 'Port in through' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPort_in_through(),"Port in through","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.port_in_through",chkFldErrMsg);
				found = true;
			}
			/* 'Port in through' Field validation Ends */
			
			/* 'Port out through' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPort_out_through(),"Port out through","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.port_out_through",chkFldErrMsg);
				found = true;
			}
			/* 'Port out through' Field validation Ends */
			
			/* 'Origin (vessel)' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOrigin(),"Origin (vessel)","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.port_out_through",chkFldErrMsg);
				found = true;
			}
			/* 'Origin (vessel)' Field validation Ends */
			

			/* 'Loading status' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLoading_status(),"Loading status","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.port_out_through",chkFldErrMsg);
				found = true;
			}
			/* 'Loading status' Field validation Ends */
			
			/* 'Hazardous' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getHazardous(),"Hazardous","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.hazardous",chkFldErrMsg);
				found = true;
			}
			/* 'Hazardous' Field validation Ends */
			
			/* 'Movement' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getMovement(),"Movement","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.movement",chkFldErrMsg);
				found = true;
			}
			/* 'Movement' Field validation Ends */
			
			/* 'Active' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getActive(),"Active","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.active",chkFldErrMsg);
				found = true;
			}
			/* 'Active' Field validation Ends */
			
			
			/* 'Bill of entry' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_of_entry(),"Bill of entry","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.bill_of_entry",chkFldErrMsg);
				found = true;
			}
			/* 'Bill of entry' Field validation End */
			
			/* ***************************************
			 * Date Field Validation Starts 
			 * *************************************** */
			 if(bean.getActive().equalsIgnoreCase("Yes")|| bean.getActive().equalsIgnoreCase("Y")){
					/* 'Actual Date In' Field validation Starts */			
					chkFldErrMsg = ValidateUtil.chkFld(bean.getIn_date_time_s(),"Actual Date In","MD$LCD",null,null);
					if (chkFldErrMsg != null) {				
						addFieldError("bean.in_date_time_s",chkFldErrMsg);
						found = true;
					}		
					/* 'Actual Date In' Field validation Ends */	
					
				
//					/* 'Actual Date Out' Field validation Starts */			
//					chkFldErrMsg = ValidateUtil.chkFld(bean.getOut_date_time_s(),"Actual Date Out","MD$LCD",null,null);
//					if (chkFldErrMsg != null) {				
//						addFieldError("bean.out_date_time_s",chkFldErrMsg);
//						found = true;
//					}		
//					/* 'Actual Date Out' Field validation Ends */ 	
				
					
					if ( bean.getIn_date_time()!= null && bean.getOut_date_time()!= null ){ 
						
						if(bean.getIn_date_time().after(bean.getOut_date_time()))
						{
						addFieldError("bean.in_date_time_s","Actual Out Date should not be Before the Actual In");
						found = true;
					
						}
					}
			}
			

			 
//			/* 'Expected Date In' Field validation Starts */			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getExpected_in_date_time_s(),"Expected Date In","MD$LCD",null,null);
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.expected_in_date_time_s",chkFldErrMsg);
//				found = true;
//			}		
//			/* 'Expected Date In' Field validation Ends */	
//			
//			/* 'Expected Date Out' Field validation Starts */			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getExpected_out_date_time_s(),"Expected Date Out","MD$LCD",null,null);
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.expected_out_date_time_s",chkFldErrMsg);
//				found = true;
//			}		
//			/* 'Expected Date Out' Field validation Ends */	
			 

			
			if ( bean.getExpected_in_date_time()!= null && bean.getExpected_out_date_time()!= null ){ 
				
				if(bean.getExpected_in_date_time().after(bean.getExpected_out_date_time()))
				{
				addFieldError("bean.expected_in_date_time_s","Expected Out Date should not be Before the Expected In");
				found = true;
			
				}
			}
			
			/* ***************************************
			 * Date Field Validation Ends 
			 * *************************************** */
			
			/*if(this.flag == false){ 
				
				
				
			}
			
	
			if(!found && pageName.toLowerCase().equals("add") )
			{				
				Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
				if (dupPKYes){					
					addFieldError("bean.ct_length_in_foot","Already exists");
					found = true;
				}
			}
			 Field validation Ends */
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
				
				ControllerUtil.setPageName(request, "ContainerOperations.Transaction.Advanced Containers.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "ContainerOperations.Transaction.Advanced Containers.Add");		

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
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
	* Method Name:			delete
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String pk = (String) request.getParameter("pk");
		Object ret = objLocalRemote.delete(pk);

		if (((String[]) ret)[0].equals("success")) {

			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {

			ArrayList al = new ArrayList();
			al.add("EMS Load");
			al.add("Error:" + ((String[]) ret)[1]);
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);

		}

		return show(request, response, actn);
		
	}
	
	

	
	
	 public String filteredShow(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {
			//
			String columns = "container_no,container_length_in_foot,vcn,active,movement,origin,in_date_time,out_date_time";
			
			String[] columnsName = columns.split(",");
			String[] columnsValue = new String[columnsName.length];
			
			int size = columnsValue.length;
			for(int i = 0; i < size; i++){
				columnsValue[i] = request.getParameter(columnsName[i]+ "_rs");
				if(columnsValue[i] == null){
					columnsValue[i] = "";
				}
			}
		
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(columnsName, columnsValue);

			if (ret != null) {
				 //
				ControllerUtil.setShowPageGridData(request,null,ret,AdvancedContainersEBean.class.getName());
			}
			
			//
			ControllerUtil.setPageName(request, "Container Operations.Transaction.Advanced Containers.Show");
			
			return "show"; 

		}
	 
	
	 
	 /*********************************************************************
		*
		* Method Name:			lookupAgent
		* Date of Creation:		26-SEP-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To open lookup window
		*
		********************************************************************/
		
		@SuppressWarnings("unchecked")
		public String lookupAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
		{

			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAgent(null);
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
		* Method Name:			lookupLocationMaster
		* Date of Creation:		27-SEP-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				Object
		* Purpose:				To open lookup window
		*
		********************************************************************/
		@SuppressWarnings("rawtypes")
		public String lookupLocationMaster(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			
			ArrayList ret = (ArrayList) objLocalRemote.getAllLocationMaster();

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup";
		}
		
		
}

