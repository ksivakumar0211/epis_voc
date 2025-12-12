package controller.containerOperations.master.rentalCharges;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.master.rentalCharges.IRentalChargesSBeanGeneric;
import model.containerOperations.master.rentalCharges.RentalChargesEBean;
import model.containerOperations.util.Container;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.containerOperations.util.SelectOptions;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class RentalChargesAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IRentalChargesSBeanGeneric objLocalRemote = null;
	private RentalChargesEBean bean;
	private boolean flag = false;
	
	
	private ArrayList<CntCombo> delFlagDesc;
	
	private ArrayList<CntCombo> containerLengthList204045;
	private ArrayList<CntCombo> vesselTypeList;
	private ArrayList<CntCombo> movementTypeList;
	private ArrayList<CntCombo> loadingStatusList;
	private ArrayList<CntCombo> daySlabList;
	private ArrayList<CntCombo> securityTypeList;
	private ArrayList<CntCombo> currencyList;
	private ArrayList<CntCombo> terminalOperatorDesc;
	
	
	public IRentalChargesSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IRentalChargesSBeanGeneric objLocalRemote) {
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



	
	public ArrayList<CntCombo> getContainerLengthList204045() {
		return containerLengthList204045;
	}
	public void setContainerLengthList204045(ArrayList<CntCombo> containerLengthList204045) {
		this.containerLengthList204045 = containerLengthList204045;
	}


	
	public RentalChargesAction() {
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
		
		containerLengthList204045 = SelectOptions.containerLengthList204045();
		vesselTypeList = SelectOptions.vesselTypeList();
		movementTypeList = SelectOptions.movementTypeList();
		loadingStatusList = SelectOptions.loadingStatusList();
		daySlabList = SelectOptions.daySlabList();
		securityTypeList = SelectOptions.securityTypeList();
		currencyList = SelectOptions.currencyList();
		
		terminalOperatorDesc = new ArrayList<CntCombo>();
		terminalOperatorDesc.add(new CntCombo("PSA SICAL", "TCT(PSA SICAL)"));
		terminalOperatorDesc.add(new CntCombo("DBGT", "DBGT"));
				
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
	
	private IRentalChargesSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentalChargesSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRentalChargesSBeanGeneric) obj;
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
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {	sesInfo.getUserInfo().getUser_id()};
		
		
		if(obArry.length == 0){
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.show("SM");
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,RentalChargesEBean.class.getName());
			}
		}
		else{
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.show("");
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,RentalChargesEBean.class.getName());
			}
		}
		
		
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Rental Charges.Show");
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
	public RentalChargesEBean getBean() {
		return bean;
	}
	public void setBean(RentalChargesEBean bean) {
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
			bean = ((RentalChargesAction) actn).getBean();
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();
		
		
		ControllerUtil.setAuditInfo(request, bean);
		bean.setRent_id(Container.getRent_id(bean));
		
		/*if(bean.getMovement().equals("E")){
			bean.setMovement("I");
		}*/
		
		if(bean.getSecurity_wall().equals("I")){
			bean.setGl_value("CONTAINER,INSIDE,RENTAL");
		}
		if(bean.getSecurity_wall().equals("O")){
			bean.setGl_value("CONTAINER,OUTSIDE,RENTAL");
		}
		
		Object ret;
		if(bean.getCt_length_in_foot().equals("45")){
		   bean.setRent_id(Container.getRent_id(bean));
		   ret = objLocalRemote.add(bean);
		   bean.setCt_length_in_foot("48");
		   bean.setRent_id(Container.getRent_id(bean));
		   ret = objLocalRemote.add(bean);
		   bean.setCt_length_in_foot("53");
		   bean.setRent_id(Container.getRent_id(bean));
		   ret = objLocalRemote.add(bean);
		   
		}
		else{
			ret = objLocalRemote.add(bean);
		}
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((RentalChargesAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Rental Charges.Add");
		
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
		RentalChargesEBean ret = (RentalChargesEBean) objLocalRemote.getByPK(pk);
		
		if (actn != null)
		{
			((RentalChargesAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Rental Charges.Edit");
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
			bean = ((RentalChargesAction) actn).getBean();
		}
		
		RentalChargesEBean oldBean = (RentalChargesEBean) objLocalRemote.getByPK(bean.getCt_length_in_foot());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret;
		int length = Integer.parseInt(bean.getCt_length_in_foot());
		if(length >= 45){
		   bean.setCt_length_in_foot("45");
		   ret = objLocalRemote.edit(bean);
		   bean.setRent_id(Container.getRent_id(bean));
		   ret = objLocalRemote.edit(bean);
		   bean.setCt_length_in_foot("48");
		   bean.setRent_id(Container.getRent_id(bean));
		   ret = objLocalRemote.edit(bean);
		   bean.setCt_length_in_foot("53");
		   bean.setRent_id(Container.getRent_id(bean));
		   ret = objLocalRemote.edit(bean);
		   
		}
		else{
			ret = objLocalRemote.edit(bean);
		}
		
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
			ControllerUtil.setShowPageGridData(request,null,ret,RentalChargesEBean.class.getName());
		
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
		
		if (actn != null)
		{
			bean = ((RentalChargesAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			if(this.flag == false){ 
				
				if (bean.getCt_length_in_foot() == null ) {
					addFieldError("bean.ct_length_in_foot","Length* is required");
					found = true;
				}
				
				if (bean.getCt_length_in_foot().trim().length() == 0 ) {
					addFieldError("bean.ct_length_in_foot","Length* is required");
					found = true;
				}
				
			}
			
	
/*			if(!found && pageName.toLowerCase().equals("add") )
			{		
				String pk=Container.getRent_id(bean);
				bean.setRent_id(pk);
				Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
				if (dupPKYes){					
					addFieldError("bean.ct_length_in_foot","Rental "+pk+" Already exists");
					found = true;
				}
			}*/
			
			
			/* Field validation Ends */
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
				
				ControllerUtil.setPageName(request, "ContainerOperations.Master.Rental Charges.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "ContainerOperations.Master.Rental Charges.Add");		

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
	@SuppressWarnings({ "rawtypes", "unchecked" })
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
	public ArrayList<CntCombo> getTerminalOperatorDesc() {
		return terminalOperatorDesc;
	}
	public void setTerminalOperatorDesc(ArrayList<CntCombo> terminalOperatorDesc) {
		this.terminalOperatorDesc = terminalOperatorDesc;
	}
	
	

	
}

