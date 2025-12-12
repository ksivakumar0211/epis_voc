package controller.containerOperations.master.wharfageCharges;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.containerOperations.master.wharfageCharges.IWharfageChargesSBeanGeneric;
import model.containerOperations.master.wharfageCharges.WharfageChargesEBean;
import model.containerOperations.util.Container;
import controller.common.pageControl.CntCombo;
import controller.containerOperations.util.SelectOptions;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class WharfageChargesAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IWharfageChargesSBeanGeneric objLocalRemote = null;
	private WharfageChargesEBean bean;
	private boolean flag = false;
	
	
	private ArrayList<CntCombo> delFlagDesc;
	
	private ArrayList<CntCombo> containerLengthList20;
	private ArrayList<CntCombo> vesselTypeList;
	private ArrayList<CntCombo> movementTypeList;
	private ArrayList<CntCombo> loadingStatusList;
	private ArrayList<CntCombo> daySlabList;
	private ArrayList<CntCombo> securityTypeList;
	private ArrayList<CntCombo> currencyList;
	private ArrayList<CntCombo> zoneList;
	
	
	public IWharfageChargesSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IWharfageChargesSBeanGeneric objLocalRemote) {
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



	
	public ArrayList<CntCombo> getContainerLengthList20() {
		return containerLengthList20;
	}
	public void setContainerLengthList20(ArrayList<CntCombo> containerLengthList20) {
		this.containerLengthList20 = containerLengthList20;
	}


	
	public ArrayList<CntCombo> getZoneList() {
		return zoneList;
	}
	public void setZoneList(ArrayList<CntCombo> zoneList) {
		this.zoneList = zoneList;
	}
	public WharfageChargesAction() {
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
		
		containerLengthList20 = SelectOptions.containerLengthList20();
		vesselTypeList = SelectOptions.vesselTypeList();
		movementTypeList = SelectOptions.movementTypeList();
		loadingStatusList = SelectOptions.loadingStatusList();
		daySlabList = SelectOptions.daySlabList();
		securityTypeList = SelectOptions.securityTypeList();
		currencyList = SelectOptions.currencyList();
		zoneList= SelectOptions.zoneList();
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
	
	private IWharfageChargesSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WharfageChargesSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWharfageChargesSBeanGeneric) obj;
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
				ControllerUtil.setShowPageGridData(request,null,ret,WharfageChargesEBean.class.getName());
			}
		}
		else{
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.show("");
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,WharfageChargesEBean.class.getName());
			}
		}
		
		
		ControllerUtil.setPageName(request, "ContainerOperations.Master.WharfageCharges.Show");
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
		ControllerUtil.setPageName(request, "ContainerOperations.Master.WharfageCharges.Add");		

		return "add";
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public WharfageChargesEBean getBean() {
		return bean;
	}
	public void setBean(WharfageChargesEBean bean) {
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
			bean = ((WharfageChargesAction) actn).getBean();
		}

		
		ControllerUtil.setAuditInfo(request, bean);
		bean.setWharfage_id(Container.getWharfage_id(bean));
		
		bean.setGl_value("CONTAINER,IMPORT,WHARFAGE"); //default
				
		Object ret;
		if(bean.getCt_length_in_foot().equals("40")){
		   bean.setWharfage_id(Container.getWharfage_id(bean));
		   ret = objLocalRemote.add(bean);
		   bean.setCt_length_in_foot("45");
		   bean.setWharfage_id(Container.getWharfage_id(bean));
		   ret = objLocalRemote.add(bean);
		   bean.setCt_length_in_foot("48");
		   bean.setWharfage_id(Container.getWharfage_id(bean));
		   ret = objLocalRemote.add(bean);
		   bean.setCt_length_in_foot("53");
		   bean.setWharfage_id(Container.getWharfage_id(bean));
		   ret = objLocalRemote.add(bean);
		   
		}
		else{
			 ret = objLocalRemote.add(bean);	
		}
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"WharfageCharges Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((WharfageChargesAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "ContainerOperations.Master.WharfageCharges.Add");
		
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
		WharfageChargesEBean ret = (WharfageChargesEBean) objLocalRemote.getByPK(pk);
		String loaded=ret.getLoading_status();
		if(loaded.equals("E"))
			ret.setLoading_status("Empty");
		if(loaded.equals("F"))
			ret.setLoading_status("Full");
		if (actn != null)
		{
			((WharfageChargesAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "ContainerOperations.Master.WharfageCharges.Edit");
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
			bean = ((WharfageChargesAction) actn).getBean();
		}
		
		WharfageChargesEBean oldBean = (WharfageChargesEBean) objLocalRemote.getByPK(bean.getWharfage_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		String loaded=bean.getLoading_status();
		if(loaded.equals("Empty"))
			bean.setLoading_status("E");
		if(loaded.equals("Full"))
			bean.setLoading_status("F");
		Object ret;
		int length = Integer.parseInt(bean.getCt_length_in_foot());
		if(length >= 40){
		   bean.setCt_length_in_foot("40");
		   bean.setWharfage_id(Container.getWharfage_id(bean));
		   ret = objLocalRemote.edit(bean);
		   bean.setCt_length_in_foot("45");
		   bean.setWharfage_id(Container.getWharfage_id(bean));
		   ret = objLocalRemote.edit(bean);
		   bean.setCt_length_in_foot("48");
		   bean.setWharfage_id(Container.getWharfage_id(bean));
		   ret = objLocalRemote.edit(bean);
		   bean.setCt_length_in_foot("53");
		   bean.setWharfage_id(Container.getWharfage_id(bean));
		   ret = objLocalRemote.edit(bean);
		}
		else{
			 ret = objLocalRemote.edit(bean);	
		}
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"WharfageCharges Modified Successfully");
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
			ControllerUtil.setShowPageGridData(request,null,ret,WharfageChargesEBean.class.getName());
		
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
			bean = ((WharfageChargesAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			if(this.flag == false){ 
				
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate ","MPF#6,2");
				if (chkFldErrMsg != null) {
				addFieldError("bean.rate",chkFldErrMsg);
				found = true;
				}
						
			}
			
	
			if(!found && pageName.toLowerCase().equals("add") )
			{	
				String pk=Container.getWharfage_id(bean);
				bean.setWharfage_id(pk);
				Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
				if (dupPKYes){					
					addFieldError("bean.ct_length_in_foot","WharfageCharges "+pk+"  Already exists");
					found = true;
				}
			}
			/* Field validation Ends */
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
				
				ControllerUtil.setPageName(request, "ContainerOperations.Master.WharfageCharges.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "ContainerOperations.Master.WharfageCharges.Add");		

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

