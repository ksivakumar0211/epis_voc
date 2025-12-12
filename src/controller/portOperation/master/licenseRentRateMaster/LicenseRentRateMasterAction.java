/*********************************************************************
*
* File  Name:				LicenseRentRateMasterAction.java 
* Date of Creation:		    02-August-2012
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
package controller.portOperation.master.licenseRentRateMaster;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.generalMaster.GeneralMasterDtlEBean;
import model.portOperation.master.licenseRentRateMaster.ILicenseRentRateMasterSBeanGeneric;
import model.portOperation.master.licenseRentRateMaster.LicenseRentRateMasterEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class LicenseRentRateMasterAction extends CommonActionHandler
{
	private static final String ADD_PAGE_NAME="Port Operation.Master.Plot Rent Rate Master.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Master.Plot Rent Rate Master.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Master.Plot Rent Rate Master.Show";
	
	private static final long serialVersionUID = 1L;
	
	ILicenseRentRateMasterSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> activeDeactiveDesc;
	private LicenseRentRateMasterEBean bean;
	
	public LicenseRentRateMasterAction() 	//No argument Constructor
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	//Getter and Setter Methods
	public ArrayList<CntCombo> getActiveDeactiveDesc() {
		return activeDeactiveDesc;
	}

	public void setActiveDeactiveDesc(ArrayList<CntCombo> activeDeactiveDesc) {
		this.activeDeactiveDesc = activeDeactiveDesc;
	}

	public LicenseRentRateMasterEBean getBean() {
		return bean;
	}

	public void setBean(LicenseRentRateMasterEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		activeDeactiveDesc = new ArrayList<CntCombo>();
				
		activeDeactiveDesc.add(new CntCombo("Y", "Yes"));
		activeDeactiveDesc.add(new CntCombo("N", "No")); 
				
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.master.reasonMaster.IReasonMasterSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILicenseRentRateMasterSBeanGeneric getSBean() 
	{
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LicenseRentRateMasterSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILicenseRentRateMasterSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		02-August-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,LicenseRentRateMasterEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		02-August-2012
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
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((LicenseRentRateMasterAction) actn).getBean();
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Plot Rent Rate Master Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((LicenseRentRateMasterAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		LicenseRentRateMasterEBean ret = (LicenseRentRateMasterEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((LicenseRentRateMasterAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		02-August-2012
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
			bean = ((LicenseRentRateMasterAction) actn).getBean();
		}
		LicenseRentRateMasterEBean oldBean = (LicenseRentRateMasterEBean) objLocalRemote.getByPK(bean.getSor_slab_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Plot Rent Rate Master Modified Successfully");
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
	* Date of Creation:		02-August-2012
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
	* Date of Creation:		02-August-2012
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
	* Date of Creation:		02-August-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,LicenseRentRateMasterEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAdd
	* Date of Creation:		02-August-2012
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
		if (actn != null){
			bean = ((LicenseRentRateMasterAction) actn).getBean();
		}

		if (bean != null){
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Low Limit' Field validation Starts */
			if (bean.getLow_limit() == null || bean.getLow_limit().length() <= 0) {
				addFieldError("bean.low_limit","Low Limit is required.");
				found = true;
			}else{
				nan = false;
				notInRange = false; 
				wrongFormat = false;// Re-initialized flag variables to false.
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getLow_limit());
					BigDecimal av2 = new BigDecimal("100000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getLow_limit().length();
				    int indexOfDecimalPt = bean.getLow_limit().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getLow_limit().startsWith("0"))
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
					addFieldError("bean.low_limit","Low Limit should be numeric and must be between 1 to 99999999.99");
					found = true;
				}
		}
		/* 'Low Limit' Field validation Ends */	
		
		/* 'High Limit' Field validation Starts */
		if (bean.getHigh_limit() == null || bean.getHigh_limit().length() <= 0) {
			addFieldError("bean.high_limit","High Limit is required.");
			found = true;
		}else{
			nan = false;
			notInRange = false; 
			wrongFormat = false;// Re-initialized flag variables to false.
			
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getHigh_limit());
					BigDecimal av2 = new BigDecimal("100000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getHigh_limit().length();
				    int indexOfDecimalPt = bean.getHigh_limit().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getHigh_limit().startsWith("0"))
				    {
					    wrongFormat = true;
				    }
				}catch(Exception ne)
				{
					nan = true;
				}
				if(nan || notInRange || wrongFormat)
				{
					ControllerUtil.setActiveTag(request, "0");
					addFieldError("bean.high_limit","High Limit should be numeric and must be between 1 to 99999999.99");
					found = true;
				}
		}
		/* 'High Limit' Field validation Ends */
				
		/* Low Limit should be less than High Limit */	
		if((bean.getHigh_limit().isEmpty() == false && bean.getLow_limit().isEmpty() == false) 
				|| (bean.getHigh_limit().length() > 0 && bean.getLow_limit().length() > 0))
		{
			nan = false;
			notInRange = false; 
			wrongFormat = false;
			try
			{					
				BigDecimal av1 = new BigDecimal(bean.getLow_limit());
				BigDecimal av2 = new BigDecimal("100000000");
			
				if (av1.doubleValue() <= 0
						|| av1.doubleValue() >= av2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = bean.getLow_limit().length();
			    int indexOfDecimalPt = bean.getLow_limit().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getLow_limit().startsWith("0"))
			    {
				    wrongFormat = true;
			    }
			}
			catch(Exception ne)
			{
				nan = true;
			}
			try
			{					
				BigDecimal av1 = new BigDecimal(bean.getHigh_limit());
				BigDecimal av2 = new BigDecimal("100000000");
			
				if (av1.doubleValue() <= 0
						|| av1.doubleValue() >= av2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = bean.getHigh_limit().length();
			    int indexOfDecimalPt = bean.getHigh_limit().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getHigh_limit().startsWith("0"))
			    {
				    wrongFormat = true;
			    }
			}catch(Exception ne)
			{
				nan = true;
			}
			if(nan != true && notInRange != true && wrongFormat != true){
				Double high = Double.valueOf(bean.getHigh_limit());
				Double low = Double.valueOf(bean.getLow_limit());
				
				if((high-low) < 0)
				{
					addFieldError("bean.low_limit","Low Limit must be less than High Limit.");
					found = true;
				}
			}
		}	
		/* Low Limit should be less than High Limit */
						
		/* 'Location' Field validation Starts */
		if (bean.getLocation_code() == null || bean.getLocation_code().length() <= 0) {
			addFieldError("bean.location_code","Location is required.");
			found = true;
		}
		/* 'Locations' Field validation Ends */	
			
		/* 'Unit Quantity' Field validation Starts */
		if (bean.getUnit_qty() == null || bean.getUnit_qty().length() <= 0) {
			addFieldError("bean.unit_qty","Unit Quantity is required.");
			found = true;
		}else{
			nan = false;
			notInRange = false; 
			wrongFormat = false;// Re-initialized flag variables to false.
			try
			{					
				BigDecimal av1 = new BigDecimal(bean.getUnit_qty());
				BigDecimal av2 = new BigDecimal("100000000");
			
				if (av1.doubleValue() <= 0
						|| av1.doubleValue() >= av2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = bean.getUnit_qty().length();
			    int indexOfDecimalPt = bean.getUnit_qty().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getUnit_qty().startsWith("0"))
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
				addFieldError("bean.unit_qty","Unit Quantity should be numeric and must be between 1 to 99999999.99");
				found = true;
			}
		}
		/* 'Unit Quantity' Field validation Ends */
			
		/* 'UOM Of Quantity' Field validation Starts */
		if (bean.getUnit_qty_uom_cd() == null || bean.getUnit_qty_uom_cd().length() <= 0) {
			addFieldError("bean.unit_qty_uom_cd","UOM Of Quantity is required.");
			found = true;
		}
		/* 'UOM Of Quantity' Field validation Ends */	
			
		/* 'Unit Time' Field validation Starts */
		if (bean.getUnit_time() == null || bean.getUnit_time().length() <= 0) {
			addFieldError("bean.unit_time","Unit Time is required.");
			found = true;
		}else{
			nan = false;
			notInRange = false; 
			wrongFormat = false;// Re-initialized flag variables to false.
			try
			{					
				BigDecimal av1 = new BigDecimal(bean.getUnit_time());
				BigDecimal av2 = new BigDecimal("100000000");
			
				if (av1.doubleValue() <= 0
						|| av1.doubleValue() >= av2.doubleValue()) {
					notInRange = true;
				}
				//Check Format
				int size = bean.getUnit_time().length();
			    int indexOfDecimalPt = bean.getUnit_time().indexOf('.');
		    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getUnit_time().startsWith("0"))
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
				addFieldError("bean.unit_time","Unit Time should be numeric and must be between 1 to 99999999.99");
				found = true;
			}
		}
		/* 'Unit Time' Field validation Ends */
			
		/* 'UOM Of Time' Field validation Starts */
		if (bean.getUnit_time_uom_cd() == null || bean.getUnit_time_uom_cd().length() <= 0) {
			addFieldError("bean.unit_time_uom_cd","UOM Of Time is required.");
			found = true;
		}
		/* 'UOM Of Time' Field validation Ends */	
			
		/* 'Zone' Field validation Starts */
		if (bean.getZone_id() == null || bean.getZone_id().length() <= 0) {
			addFieldError("bean.zone_id","Zone is required.");
			found = true;
		}
		/* 'Zone' Field validation Ends */	
			
		/* 'Rate' Field validation Starts */
		if (bean.getRate() == null || bean.getRate().length() <= 0) {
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
			addFieldError("bean.effective_from_s","Effective From should be Greater than Effective From of Last Record.");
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
			ControllerUtil.setPageName(request,ADD_PAGE_NAME);
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateEdit
	* Date of Creation:		02-August-2012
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
		if (actn != null){
			bean = ((LicenseRentRateMasterAction) actn).getBean();
		}

		if (bean != null){
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Low Limit' Field validation Starts */
			if (bean.getLow_limit() == null || bean.getLow_limit().length() <= 0) {
				addFieldError("bean.low_limit","Low Limit is required.");
				found = true;
			}else{
				nan = false;
				notInRange = false; 
				wrongFormat = false;// Re-initialized flag variables to false.
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getLow_limit());
					BigDecimal av2 = new BigDecimal("100000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getLow_limit().length();
				    int indexOfDecimalPt = bean.getLow_limit().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getLow_limit().startsWith("0"))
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
					addFieldError("bean.low_limit","Low Limit should be numeric and must be between 1 to 99999999.99");
					found = true;
				}
			}
			/* 'Low Limit' Field validation Ends */
			
			/* 'High Limit' Field validation Starts */
			if (bean.getHigh_limit() == null || bean.getHigh_limit().length() <= 0) {
				addFieldError("bean.high_limit","High Limit is required.");
				found = true;
			}else{
				nan = false;
				notInRange = false; 
				wrongFormat = false;// Re-initialized flag variables to false.
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getHigh_limit());
					BigDecimal av2 = new BigDecimal("100000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getHigh_limit().length();
				    int indexOfDecimalPt = bean.getHigh_limit().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getHigh_limit().startsWith("0"))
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
					addFieldError("bean.high_limit","High Limit should be numeric and must be between 1 to 99999999.99");
					found = true;
				}
			}
			/* 'High Limit' Field validation Ends */
			
			/* Low Limit should be less than High Limit */	
			if((bean.getHigh_limit().isEmpty() == false && bean.getLow_limit().isEmpty() == false) 
					|| (bean.getHigh_limit().length() > 0 && bean.getLow_limit().length() > 0))
			{
				nan = false;
				notInRange = false; 
				wrongFormat = false;
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getLow_limit());
					BigDecimal av2 = new BigDecimal("100000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getLow_limit().length();
				    int indexOfDecimalPt = bean.getLow_limit().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getLow_limit().startsWith("0"))
				    {
					    wrongFormat = true;
				    }
				}
				catch(Exception ne)
				{
					nan = true;
				}
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getHigh_limit());
					BigDecimal av2 = new BigDecimal("100000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getHigh_limit().length();
				    int indexOfDecimalPt = bean.getHigh_limit().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getHigh_limit().startsWith("0"))
				    {
					    wrongFormat = true;
				    }
				}catch(Exception ne)
				{
					nan = true;
				}
				if(nan != true && notInRange != true && wrongFormat != true){
					Double high = Double.valueOf(bean.getHigh_limit());
					Double low = Double.valueOf(bean.getLow_limit());
					
					if((high-low) < 0)
					{
						addFieldError("bean.low_limit","Low Limit must be less than High Limit.");
						found = true;
					}
				}
			}	
			/* Low Limit should be less than High Limit */
			
			/* 'Location' Field validation Starts */
			if (bean.getLocation_code() == null || bean.getLocation_code().length() <= 0) {
				addFieldError("bean.location_code","Location is required.");
				found = true;
			}
			/* 'Locations' Field validation Ends */	
			
			/* 'Unit Quantity' Field validation Starts */
			if (bean.getUnit_qty() == null || bean.getUnit_qty().length() <= 0) {
				addFieldError("bean.unit_qty","Unit Quantity is required.");
				found = true;
			}else{
				nan = false;
				notInRange = false; 
				wrongFormat = false;// Re-initialized flag variables to false.
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getUnit_qty());
					BigDecimal av2 = new BigDecimal("100000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getUnit_qty().length();
				    int indexOfDecimalPt = bean.getUnit_qty().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getUnit_qty().startsWith("0"))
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
					addFieldError("bean.unit_qty","Unit Quantity should be numeric and must be between 1 to 99999999.99");
					found = true;
				}
			}
			/* 'Unit Quantity' Field validation Ends */
			
			/* 'UOM Of Quantity' Field validation Starts */
			if (bean.getUnit_qty_uom_cd() == null || bean.getUnit_qty_uom_cd().length() <= 0) {
				addFieldError("bean.unit_qty_uom_cd","UOM Of Quantity is required.");
				found = true;
			}
			/* 'UOM Of Quantity' Field validation Ends */	
			
			/* 'Unit Time' Field validation Starts */
			if (bean.getUnit_time() == null || bean.getUnit_time().length() <= 0) {
				addFieldError("bean.unit_time","Unit Time is required.");
				found = true;
			}else{
				nan = false;
				notInRange = false; 
				wrongFormat = false;// Re-initialized flag variables to false.
				try
				{					
					BigDecimal av1 = new BigDecimal(bean.getUnit_time());
					BigDecimal av2 = new BigDecimal("100000000");
				
					if (av1.doubleValue() <= 0
							|| av1.doubleValue() >= av2.doubleValue()) {
						notInRange = true;
					}
					//Check Format
					int size = bean.getUnit_time().length();
				    int indexOfDecimalPt = bean.getUnit_time().indexOf('.');
			    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) || bean.getUnit_time().startsWith("0"))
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
					addFieldError("bean.unit_time","Unit Time should be numeric and must be between 1 to 99999999.99");
					found = true;
				}
			}
			/* 'Unit Time' Field validation Ends */
			
			/* 'UOM Of Time' Field validation Starts */
			if (bean.getUnit_time_uom_cd() == null || bean.getUnit_time_uom_cd().length() <= 0) {
				addFieldError("bean.unit_time_uom_cd","UOM Of Time is required.");
				found = true;
			}
			/* 'UOM Of Time' Field validation Ends */	
			
			/* 'Zone' Field validation Starts */
			if (bean.getZone_id() == null || bean.getZone_id().length() <= 0) {
				addFieldError("bean.zone_id","Zone is required.");
				found = true;
			}
			/* 'Zone' Field validation Ends */	
			
			/* 'Rate' Field validation Starts */
			if (bean.getRate() == null || bean.getRate().length() <= 0) {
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
				addFieldError("bean.effective_from_s","Effective From should not between Effective From and Effective To of Last Record.");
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
			ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocation
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateLocationLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GeneralMasterDtlEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUOM
	* Date of Creation:		02-August-2012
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
	* Method Name:			lookupUOMTime
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupUOMTime(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateUOMTimeLookup(params);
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
	* Method Name:			lookupZone
	* Date of Creation:		02-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupZone(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateZoneLookup(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ZoneEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
}
