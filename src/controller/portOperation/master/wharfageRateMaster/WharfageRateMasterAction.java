/*********************************************************************
*
* File  Name:				WharfageRateMasterAction.java 
* Date of Creation:		    26-JULY-2012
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
package controller.portOperation.master.wharfageRateMaster;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.wharfageRateMaster.IWharfageRateMasterSBeanGeneric;
import model.portOperation.master.wharfageRateMaster.WharfageRateMasterEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class WharfageRateMasterAction extends CommonActionHandler
{
	private static final String ADD_PAGE_NAME="Port Operation.Master.Wharfage Rate Master.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Master.Wharfage Rate Master.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Master.Wharfage Rate Master.Show";
	
	private static final long serialVersionUID = 1L;
	
	IWharfageRateMasterSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> advelorumDesc,foreignCoastalDesc,activeDeactiveDesc;
	private WharfageRateMasterEBean bean;
	
	public WharfageRateMasterAction() 	//No argument Constructor
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	//Getter and Setter Methods
	public ArrayList<CntCombo> getAdvelorumDesc() {
		return advelorumDesc;
	}

	public void setAdvelorumDesc(ArrayList<CntCombo> advelorumDesc) {
		this.advelorumDesc = advelorumDesc;
	}

	public ArrayList<CntCombo> getForeignCoastalDesc() {
		return foreignCoastalDesc;
	}

	public void setForeignCoastalDesc(ArrayList<CntCombo> foreignCoastalDesc) {
		this.foreignCoastalDesc = foreignCoastalDesc;
	}

	public ArrayList<CntCombo> getActiveDeactiveDesc() {
		return activeDeactiveDesc;
	}

	public void setActiveDeactiveDesc(ArrayList<CntCombo> activeDeactiveDesc) {
		this.activeDeactiveDesc = activeDeactiveDesc;
	}

	public WharfageRateMasterEBean getBean() {
		return bean;
	}

	public void setBean(WharfageRateMasterEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		advelorumDesc = new ArrayList<CntCombo>();
		foreignCoastalDesc = new ArrayList<CntCombo>();
		activeDeactiveDesc = new ArrayList<CntCombo>();
		
		advelorumDesc.add(new CntCombo("Y", "Yes"));
		advelorumDesc.add(new CntCombo("N", "No")); 
		
		foreignCoastalDesc.add(new CntCombo("F", "Foreign"));
		foreignCoastalDesc.add(new CntCombo("C", "Coastal"));
		
		activeDeactiveDesc.add(new CntCombo("Y", "Yes"));
		activeDeactiveDesc.add(new CntCombo("N", "No")); 
				
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.master.reasonMaster.IReasonMasterSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IWharfageRateMasterSBeanGeneric getSBean() 
	{
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WharfageRateMasterSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWharfageRateMasterSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,WharfageRateMasterEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JULY-2012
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
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((WharfageRateMasterAction) actn).getBean();
			
			/* Set the Selected Zone ID - Start */
//			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//			
//			bean.setZone_id(zoneID);
			/* Set the Selected Zone ID - End */
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Wharfage Rate Master Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((WharfageRateMasterAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		WharfageRateMasterEBean ret = (WharfageRateMasterEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((WharfageRateMasterAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		26-JULY-2012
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
			bean = ((WharfageRateMasterAction) actn).getBean();
		}
		WharfageRateMasterEBean oldBean = (WharfageRateMasterEBean) objLocalRemote.getByPK(bean.getSor_slab_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Wharfage Rate Modified Successfully");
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
	* Date of Creation:		26-JULY-2012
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
	* Date of Creation:		26-JULY-2012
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
			return validateAdd(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateEdit(request, response, actn, "edit");
		}
				
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		26-JULY-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,WharfageRateMasterEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean nan,notInRange,wrongFormat,inValidDate;
		String chkFldErrMsg = null;
		
		
		if (actn != null){
			bean = ((WharfageRateMasterAction) actn).getBean();
		}

		if (bean != null){
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Zone Id' Field validation Starts added on 17.10.2012 as instructed by Subhabrata da */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getZoneDesc(),"Zone","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.zone_id",chkFldErrMsg);
				found = true;
			}
			/* 'Zone Id' Field validation Ends */
			
			
			/* 'Cargo Code' Field validation Starts */
			if (bean.getCargo_cd() == null || bean.getCargo_cd().length() <= 0) {
				addFieldError("bean.cargo_cd","Cargo is required.");
				found = true;
			}
			/* 'Cargo Code' Field validation Ends */
			
			/* 'Advelorum Flag' Field validation Starts */
			if (bean.getAdvelorum_flag() == null || bean.getAdvelorum_flag().length() <= 0) {
				addFieldError("bean.advelorum_flag","Advelorum Flag is required.");
				found = true;
			}
			/* 'Advelorum Flag' Field validation Ends */
			
			/* 'Foreign Coastal Flag' Field validation Starts */
			if (bean.getForeign_coastal_flag() == null || bean.getForeign_coastal_flag().length() <= 0) {
				addFieldError("bean.foreign_coastal_flag","Foreign Coastal Flag is required.");
				found = true;
			}
			/* 'Foreign Coastal Flag' Field validation Ends */	
			
			/* 'Uom Code' Field validation Starts */
			if (bean.getUom_cd() == null || bean.getUom_cd().length() <= 0) {
				addFieldError("bean.uom_cd","Uom is required.");
				found = true;
			}
			/* 'Uom Code' Field validation Ends */
			
			/* 'Rate' Field validation Starts */
			/*if (bean.getRate() == null || bean.getRate().length() <= 0) {
				addFieldError("bean.rate","Rate is required.");
				found = true;
			}else{
				nan = false;
				notInRange = false; 
				wrongFormat = false;// Re-initialized flag variables to false.
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getRate());
					BigDecimal av2 = new BigDecimal("10000000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getRate().length();
				    int indexOfDecimalPt = bean.getRate().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getRate().startsWith("0"))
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
					addFieldError("bean.rate","Rate should be numeric and must be between 1 to 9999999999.99");
					found = true;
				}
			}*/
			/** Rate field validation modified as instructed by Subhabrata da on 17.10.2012. **/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate","MPF#12,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.rate",chkFldErrMsg);
				found = true;
			}
			/* 'Rate' Field validation Ends */
			
			/* 'Effective From' Field validation Starts */
			if (bean.getEffective_from_s() == null || bean.getEffective_from_s().length() <= 0) {
				addFieldError("bean.effective_from_s","Effective From is required.");
				found = true;
			}
			/* 'Effective From' Field validation Ends */
			inValidDate = false;
			/* 'Effective To' Field validation Starts */
			if(bean.getEffective_from_s().isEmpty() == false || bean.getEffective_from_s().length() > 0)
			{
				Object date = objLocalRemote.checkValidFromDtAdd(bean);
				if(date != null)
				{
					Date toDate = (Date)date;
					if(bean.getEffective_from().compareTo(toDate) <= 0)
						inValidDate = true;
				}
			}
			if(inValidDate)
			{
				addFieldError("bean.effective_from_s","Effective From should be Greater than Effective From of Last Record of the combination of this Cargo , Foreign/Coastal , Zone.");
				found = true;
			}
			/* 'Effective To' Field validation Ends */
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		}
		if (found){	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add")){
				ControllerUtil.setPageName(request,ADD_PAGE_NAME);
			}
			else{
				ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		26-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean nan,notInRange,wrongFormat,inValidDate;
		String chkFldErrMsg = null;
		
		if (actn != null){
			bean = ((WharfageRateMasterAction) actn).getBean();
		}

		if (bean != null){
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Zone Id' Field validation Starts added on 17.10.2012 as instructed by Subhabrata da */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getZoneDesc(),"Zone","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.zone_id",chkFldErrMsg);
				found = true;
			}
			/* 'Zone Id' Field validation Ends */
			
			
			/* 'Cargo Code' Field validation Starts */
			/*if (bean.getCargo_cd() == null || bean.getCargo_cd().length() <= 0) {
				addFieldError("bean.cargo_cd","Cargo Code is required.");
				found = true;
			}*/
			/* 'Cargo Code' Field validation Ends */
			
			/* 'Advelorum Flag' Field validation Starts */
			/*if (bean.getAdvelorum_flag() == null || bean.getAdvelorum_flag().length() <= 0) {
				addFieldError("bean.advelorum_flag","Advelorum Flag is required.");
				found = true;
			}*/
			/* 'Advelorum Flag' Field validation Ends */
			
			/* 'Foreign Coastal Flag' Field validation Starts */
			/*if (bean.getForeign_coastal_flag() == null || bean.getForeign_coastal_flag().length() <= 0) {
				addFieldError("bean.foreign_coastal_flag","Foreign Coastal Flag is required.");
				found = true;
			}*/
			/* 'Foreign Coastal Flag' Field validation Ends */	
			
			/* 'Uom Code' Field validation Starts */
			if (bean.getUom_cd() == null || bean.getUom_cd().length() <= 0) {
				addFieldError("bean.uom_cd","Uom is required.");
				found = true;
			}
			/* 'Uom Code' Field validation Ends */
			
			/* 'Rate' Field validation Starts */
			/*if (bean.getRate() == null || bean.getRate().length() <= 0) {
				addFieldError("bean.rate","Rate is required.");
				found = true;
			}else{
				nan = false;
				notInRange = false; 
				wrongFormat = false;// Re-initialized flag variables to false.
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getRate());
					BigDecimal av2 = new BigDecimal("10000000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getRate().length();
				    int indexOfDecimalPt = bean.getRate().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getRate().startsWith("0"))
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
					addFieldError("bean.rate","Rate should be numeric and must be between 1 to 9999999999.99");
					found = true;
				}
			}*/
			
			/** Rate field validation modified as instructed by Subhabrata da on 17.10.2012. **/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getRate(),"Rate","MPF#12,2");
			if (chkFldErrMsg != null) {
				addFieldError("bean.rate",chkFldErrMsg);
				found = true;
			}
			/* 'Rate' Field validation Ends */
			
			/* 'Effective From' Field validation Starts */
			if (bean.getEffective_from_s() == null || bean.getEffective_from_s().length() <= 0) {
				addFieldError("bean.effective_from_s","Effective From is required.");
				found = true;
			}
			/* 'Effective From' Field validation Ends */
			inValidDate = false;
			/* 'Effective To' Field validation Starts */
			if((bean.getEffective_from_s().isEmpty() == false || bean.getEffective_from_s().length() > 0) 
					&&(bean.getEffective_to_s().isEmpty() == true || bean.getEffective_to_s().length() <= 0))
			{
				try{
					@SuppressWarnings("rawtypes")
					ArrayList date = (ArrayList)objLocalRemote.checkValidFromDtEdit(bean);
					if(date != null)
					{
						Object[] ob=(Object[])date.get(0);
						Date fromDate = (Date)ob[0];
						Date toDate = (Date)ob[1];
						
						if(toDate == null){
							if(bean.getEffective_from().compareTo(fromDate) <= 0)
								inValidDate = true;
						}else if(toDate != null && fromDate != null){
							if(bean.getEffective_from().compareTo(toDate) <= 0) 
								inValidDate = true;
						}
				}
				}catch(Exception e){
					e.printStackTrace();
				}
			}
			if(inValidDate)
			{
				addFieldError("bean.effective_from_s","Effective From should not between Effective From and Effective To of Last Record of this Cargo.");
				found = true;
			}
			/* 'Effective To' Field validation Ends */
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		}
		if (found){	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add")){
				ControllerUtil.setPageName(request,ADD_PAGE_NAME);
			}
			else{
				ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCargo
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateCargoLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUOM
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupUOM(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateUOMLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookupUOM
	* Date of Creation:		30-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpZone(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateZoneLookUp(null);	
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ZoneEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
}
