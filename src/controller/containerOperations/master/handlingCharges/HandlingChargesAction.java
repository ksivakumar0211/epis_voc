package controller.containerOperations.master.handlingCharges;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.master.handlingCharges.HandlingChargesEBean;
import model.containerOperations.master.handlingCharges.IHandlingChargesSBeanGeneric;
import model.containerOperations.util.Container;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.containerOperations.util.SelectOptions;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class HandlingChargesAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IHandlingChargesSBeanGeneric objLocalRemote = null;
	private HandlingChargesEBean bean;
	private boolean flag = false;
	
	
	private ArrayList<CntCombo> delFlagDesc;
	
	private ArrayList<CntCombo> containerLengthList204045;
	private ArrayList<CntCombo> vesselTypeList;
	private ArrayList<CntCombo> movementTypeList;
	private ArrayList<CntCombo> loadingStatusList;
	private ArrayList<CntCombo> daySlabList;
	private ArrayList<CntCombo> securityTypeList;
	private ArrayList<CntCombo> currencyList;
	private ArrayList<CntCombo> handlingOpeartionTypeList;
	private ArrayList<CntCombo> yesNoList;
	
	
	public IHandlingChargesSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IHandlingChargesSBeanGeneric objLocalRemote) {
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



	
	public ArrayList<CntCombo> getHandlingOpeartionTypeList() {
		return handlingOpeartionTypeList;
	}
	public void setHandlingOpeartionTypeList(
			ArrayList<CntCombo> handlingOpeartionTypeList) {
		this.handlingOpeartionTypeList = handlingOpeartionTypeList;
	}
	public ArrayList<CntCombo> getYesNoList() {
		return yesNoList;
	}
	public void setYesNoList(ArrayList<CntCombo> yesNoList) {
		this.yesNoList = yesNoList;
	}
	public ArrayList<CntCombo> getContainerLengthList204045() {
		return containerLengthList204045;
	}
	public void setContainerLengthList204045(ArrayList<CntCombo> containerLengthList204045) {
		this.containerLengthList204045 = containerLengthList204045;
	}


	
	public HandlingChargesAction() {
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
		yesNoList=SelectOptions.yesNoList();
		handlingOpeartionTypeList=SelectOptions.handlingOpeartionTypeList();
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
	
	private IHandlingChargesSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("HandlingChargesSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IHandlingChargesSBeanGeneric) obj;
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
				ControllerUtil.setShowPageGridData(request,null,ret,HandlingChargesEBean.class.getName());
			}
		}
		else{
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.show("");
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,HandlingChargesEBean.class.getName());
			}
		}
		
		
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Handling Charges With Equipment.Show");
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
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Handling Charges With Equipment.Add");		

		return "add";
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public HandlingChargesEBean getBean() {
		return bean;
	}
	public void setBean(HandlingChargesEBean bean) {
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
			bean = ((HandlingChargesAction) actn).getBean();
		}

		ControllerUtil.setAuditInfo(request, bean);
		bean.setHandling_id(Container.getHandling_id(bean));
		bean.setGl_value("CONTAINER,HANDLING");
		Object ret;
		if(bean.getCt_length_in_foot().equals("45")){
			bean.setHandling_id(Container.getHandling_id(bean));
		   ret = objLocalRemote.add(bean);
		   bean.setCt_length_in_foot("48");
		   bean.setHandling_id(Container.getHandling_id(bean));
		   ret = objLocalRemote.add(bean);
		   bean.setCt_length_in_foot("53");
		   bean.setHandling_id(Container.getHandling_id(bean));
		   ret = objLocalRemote.add(bean);
		   
		}
		else{
			ret = objLocalRemote.add(bean);
		}
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Handling Charges Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((HandlingChargesAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Handling Charges With Equipment.Add");
		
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
		HandlingChargesEBean ret = (HandlingChargesEBean) objLocalRemote.getByPK(pk);
		String opration=ret.getOperations();
		if(opration.equals("LDG"))
			ret.setOperations("Loading");
		if(opration.equals("ULD"))
			ret.setOperations("Unloading");
		if(opration.equals("TtB"))
			ret.setOperations("Trailer to Berth");
		if(opration.equals("BtT"))
			ret.setOperations("Berth to Trailer");
		
		String origin=ret.getOrigin();
		if(origin.equals("C"))
			ret.setOrigin("Coastal");
		if(origin.equals("F"))
			ret.setOrigin("Foreign");
		
		String loaded=ret.getLoading_status();
		if(loaded.equals("E"))
			ret.setLoading_status("Empty");
		if(loaded.equals("F"))
			ret.setLoading_status("Full");
	
		if (actn != null)
		{
			((HandlingChargesAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Handling Charges With Equipment.Edit");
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
			bean = ((HandlingChargesAction) actn).getBean();
		}
		
		HandlingChargesEBean oldBean = (HandlingChargesEBean) objLocalRemote.getByPK(bean.getHandling_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		
		
		String opration=bean.getOperations();
		if(opration.equals("Loading"))
			bean.setOperations("LDG");
		if(opration.equals("Unloading"))
			bean.setOperations("ULD");
		if(opration.equals("Trailer to Berth"))
			bean.setOperations("TtB");
		if(opration.equals("Berth to Trailer"))
			bean.setOperations("BtT");
		
		String origin=bean.getOrigin();
		if(origin.equals("Coastal"))
			bean.setOrigin("C");
		if(origin.equals("Foreign"))
			bean.setOrigin("F");
		
		String loaded=bean.getLoading_status();
		if(loaded.equals("Empty"))
			bean.setLoading_status("E");
		if(loaded.equals("Full"))
			bean.setLoading_status("F");
		
		
		Object ret;
		int length = Integer.parseInt(bean.getCt_length_in_foot());
		if(length >= 45){
		   bean.setCt_length_in_foot("45");
		   bean.setHandling_id(Container.getHandling_id(bean));
		   ret = objLocalRemote.edit(bean);
		   bean.setCt_length_in_foot("48");
		   bean.setHandling_id(Container.getHandling_id(bean));
		   ret = objLocalRemote.edit(bean);
		   bean.setCt_length_in_foot("53");
		   bean.setHandling_id(Container.getHandling_id(bean));
		   ret = objLocalRemote.edit(bean);
		}
		else{
			ret = objLocalRemote.edit(bean);
		}
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Handling Charges Modified Successfully");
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
			ControllerUtil.setShowPageGridData(request,null,ret,HandlingChargesEBean.class.getName());
		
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
		String chkFldErrMsg=null;
		if (actn != null)
		{
			bean = ((HandlingChargesAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			if(this.flag == false){ 
				

				chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate for 4 hours","MPF#6,2");
				if (chkFldErrMsg != null) {
				addFieldError("bean.rate",chkFldErrMsg);
				found = true;
				}
				
			}
			
	

			if(!found && pageName.toLowerCase().equals("add") )
			{	
				String pk=Container.getHandling_id(bean);
				bean.setHandling_id(pk);
				Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
				if (dupPKYes){					
					addFieldError("bean.ct_length_in_foot","Handling Charges "+pk+" Already exists");
					found = true;
				}
			}
			/* Field validation Ends */
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
				
				ControllerUtil.setPageName(request, "ContainerOperations.Master.Handling Charges With Equipment.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "ContainerOperations.Master.Handling Charges With Equipment.Add");		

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
	
	

	
}

