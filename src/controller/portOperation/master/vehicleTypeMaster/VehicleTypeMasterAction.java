/*********************************************************************
*
* File Name:				VehicleTypeMasterAction.java 
* Date of Creation:		    25-JUN-2012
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

package controller.portOperation.master.vehicleTypeMaster;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.vehicleTypeMaster.IVehicleTypeMasterSBeanGeneric;
import model.portOperation.master.vehicleTypeMaster.VSMUOMVWEBean;
import model.portOperation.master.vehicleTypeMaster.VehicleTypeMasterEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VehicleTypeMasterAction extends CommonActionHandler 
{
	private static final long serialVersionUID = 1L;
	
	IVehicleTypeMasterSBeanGeneric objLocalRemote = null;
	private VehicleTypeMasterEBean bean;
	
	//Default Constructor
	public VehicleTypeMasterAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	private static final String ADD_PAGE_NAME="Port Operation.Master.Vehicle Type Master.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Master.Vehicle Type Master.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Master.Vehicle Type Master.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Master.Vehicle Type Master.Show";	
	
	private ArrayList<CntCombo> currencyCodeDesc;
	private ArrayList<CntCombo> activeFlagDesc;
	
	/*public IVehicleTypeMasterSBeanGeneric getobjLocalRemote() {
		return objLocalRemote;
	}
	public void setobjLocalRemote(
			IVehicleTypeMasterSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}*/
	
	
	public ArrayList<CntCombo> getCurrencyCodeDesc() {
		return currencyCodeDesc;
	}
	public void setCurrencyCodeDesc(ArrayList<CntCombo> currencyCodeDesc) {
		this.currencyCodeDesc = currencyCodeDesc;
	}
	public ArrayList<CntCombo> getActiveFlagDesc() {
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(ArrayList<CntCombo> activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	
	public VehicleTypeMasterEBean getBean() {
		return bean;
	}
	public void setBean(VehicleTypeMasterEBean bean) {
		this.bean = bean;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		25-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		currencyCodeDesc = new ArrayList<CntCombo>();
		activeFlagDesc = new ArrayList<CntCombo>();
		
		currencyCodeDesc.add(new CntCombo("I","INR"));
		currencyCodeDesc.add(new CntCombo("D","DOLLAR"));
		
		activeFlagDesc.add(new CntCombo("Y", "Yes"));
		activeFlagDesc.add(new CntCombo("N", "No"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.IVehicleTypeMasterSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVehicleTypeMasterSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VehicleTypeMasterSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVehicleTypeMasterSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		25-May-2012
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
	* Method Name:			show
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		//ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VehicleTypeMasterEBean.class.getName());
		}
		ControllerUtil.setPageName(request,SHOW_PAGE_NAME);
		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request,ADD_PAGE_NAME);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((VehicleTypeMasterAction) actn).getBean();			
		}
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();		
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());
		/* Hard Code End */
		
		// Duplicate checking starts for Vehicle Type in the table for Manual Entry 
					Object ret = null;
					Boolean val = objLocalRemote.checkUnique(bean);
					if(val){
						ControllerUtil.setPageErrorMessage(request, "Vehicle Type is already Exist");
						ControllerUtil.setPageName(request, ADD_PAGE_NAME);
						return ControllerUtil.multiEntrySetForward(request, "add");
					}
					else {
						ret = objLocalRemote.add(bean);
					}
					
		// Duplicate checking starts for Vehicle Type in the table for Manual Entry
		
		
		//Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Vehicle Type Master Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error: "
					+ ((Object[]) ret)[1]);			
		}
		
		((VehicleTypeMasterAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request,ADD_PAGE_NAME);
		
		showForAdd(request, response);		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		VehicleTypeMasterEBean ret = (VehicleTypeMasterEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((VehicleTypeMasterAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when
		 * Active Flag will be
		 * N ->No
		*/
		
		if(ret.getActive_flag().equalsIgnoreCase("N") )
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
		/*if( vslHdr.getReqvac_activity() != null){
			if(vslHdr.getReqvac_activity().equalsIgnoreCase("Y"))		
			{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);		
			}
		}*/
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		25-JUN-2012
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
			bean = ((VehicleTypeMasterAction) actn).getBean();
			/* Hard Code Start */
			//bean.setCreated_by("A0001");
			//bean.setCreated_on(new Date());
			/* Hard Code End */
		}
		VehicleTypeMasterEBean oldBean = (VehicleTypeMasterEBean) objLocalRemote.getByPK(bean.getVeh_type_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Vehicle Type Master Modified Successfully");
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
	* Date of Creation:		25-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				delete specified partyFunctionCode 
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
		Object ret = objLocalRemote.delete(ob);       //PartyFunctionCodeSBean delete() is invoked
		if (ret == null) {
			ControllerUtil.setPageSuccessMessage(request,
					"Vehicle Type Master Modified Successfully Deleted Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		//return editEmployee(request, response, actn, pkValArry[0]);
		return show(request,response,actn);

	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		25-Jun-2012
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
				/* Hard Code Start */
				//"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VehicleTypeMasterEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		25-JUN-2012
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
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of POS Cargo Type Master Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		if (actn != null)
		{
			bean = ((VehicleTypeMasterAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'VehicleTypeMaster' Field validation Starts */
			if (bean.getVeh_type_id() == null || bean.getVeh_type_id().length() <= 0) {
				addFieldError("bean.veh_type_id","Vehicle Type Code is Required.");
				found = true;
			}
			if (bean.getVeh_type() == null || bean.getVeh_type().length() <= 0) {
				addFieldError("bean.veh_type","Vehicle Type is Required.");
				found = true;
			}
			if (bean.getCarrying_capacity() == null || bean.getCarrying_capacity().length() <= 0) {
				addFieldError("bean.carrying_capacity","Carrying Capacity is Required.");
				found = true;
			}
			if (bean.getUom_cd() == null || bean.getUom_cd().length() <= 0) {
				addFieldError("bean.uom_cd","UOM CD is Required.");
				found = true;
			}
			/*if (bean.getMonthly_toll_amt() == null || bean.getToll_amt().length() <= 0) {
				addFieldError("bean.toll_amt","Toll Amount is Required.");
				found = true;
			}*/
			
						
		}
		nan=false;
		/* 'Vehicle Type' Decimal Field validation ends */
		//Carrying Capacity Starts
		if( bean.getCarrying_capacity() != null && bean.getCarrying_capacity().trim().length() > 0  )  //|| !bean.getExpected_draft().equals("")
		{
        	try {
				Long var = Long.parseLong(bean.getCarrying_capacity());
				if(var < 0)
				{
					addFieldError("bean.carrying_capacity", "Please Enter positive value for Carrying Capacity");
					found = true;
				}
				else if(bean.getCarrying_capacity().length() > 10)
				{
					addFieldError("bean.carrying_capacity", "Please Enter maximum 10 digits for Numeric value");
					found = true;
				}
        	}
			catch(Exception e){
	        try {
				Double expDouble = Double.parseDouble(bean.getCarrying_capacity());
				if(expDouble < 0.0)
				{
					addFieldError("bean.permit_amt", "Please Enter positive value for Carrying Capacity");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = bean.getCarrying_capacity().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
		        if (matcher.matches()) {
		            System.out.println("Matched");
		        } else {
		            System.out.println("Not Matched");
		            //addFieldError("bean.expected_draft","Please enter maximum 2 digit after Decimal point");
		            addFieldError("bean.carrying_capacity","Please enter in \"xxxxxxxx.xx\" Format for Decimal value");
					found = true;				
		        		}
					}
				}
				catch(NumberFormatException ex)
				{
					addFieldError("bean.carrying_capacity", "Please Enter a Decimal value for Carrying Capacity");
					found = true;
				}
			}	
		}
		//Carrying Capacity Ends
		//Toll Amt Starts
		if( bean.getToll_amt() != null && bean.getToll_amt().trim().length() > 0  )  //|| !bean.getExpected_draft().equals("")
		{
        	try {
				Long var = Long.parseLong(bean.getToll_amt());
				if(var < 0)
				{
					addFieldError("bean.toll_amt", "Please Enter positive value for Toll Amount");
					found = true;
				}
				else if(bean.getToll_amt().length() > 10)
				{
					addFieldError("bean.toll_amt", "Please Enter maximum 10 digits for Numeric value");
					found = true;
				}
        	}
			catch(Exception e){
	        try {
				Double expDouble = Double.parseDouble(bean.getToll_amt());
				if(expDouble < 0.0)
				{
					addFieldError("bean.toll_amt", "Please Enter positive value for Toll Amount");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = bean.getToll_amt().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
		        if (matcher.matches()) {
		            System.out.println("Matched");
		        } else {
		            System.out.println("Not Matched");
		            //addFieldError("bean.expected_draft","Please enter maximum 2 digit after Decimal point");
		            addFieldError("bean.toll_amt","Please enter in \"xxxxxxxx.xx\" Format for Decimal value");
					found = true;				
		        		}
					}
				}
				catch(NumberFormatException ex)
				{
					addFieldError("bean.toll_amt", "Please Enter a Decimal value for Toll Amount");
					found = true;
				}
			}
		}
        	//Toll Amount Ends
        	
        	//Monthly Toll Amount Starts
        	if( bean.getMonthly_toll_amt() != null && bean.getMonthly_toll_amt().trim().length() > 0  )  //|| !bean.getExpected_draft().equals("")
    		{
            	try {
    				Long var = Long.parseLong(bean.getMonthly_toll_amt());
    				if(var < 0)
    				{
    					addFieldError("bean.monthly_toll_amt", "Please Enter positive value for Monthly Toll Amount");
    					found = true;
    				}
    				else if(bean.getMonthly_toll_amt().length() > 10)
    				{
    					addFieldError("bean.monthly_toll_amt", "Please Enter maximum 10 digits for Numeric value");
    					found = true;
    				}
            	}
    			catch(Exception e){
    	        try {
    				Double expDouble = Double.parseDouble(bean.getMonthly_toll_amt());
    				if(expDouble < 0.0)
    				{
    					addFieldError("bean.monthly_toll_amt", "Please Enter positive value for Monthly Toll Amount");
    					found = true;
    				}
    				else
    				{
    					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
    					CharSequence inputStr = bean.getMonthly_toll_amt().toString();
    			        //CharSequence inputStr = "write your input string that need to be validated";
    			        Pattern pattern = Pattern.compile(rgString);
    			        Matcher matcher = null;
    			        matcher = pattern.matcher(inputStr);
    		        
    		        if (matcher.matches()) {
    		            System.out.println("Matched");
    		        } else {
    		            System.out.println("Not Matched");
    		            //addFieldError("bean.expected_draft","Please enter maximum 2 digit after Decimal point");
    		            addFieldError("bean.monthly_toll_amt","Please enter in \"xxxxxxxx.xx\" Format for Decimal value");
    					found = true;				
    		        		}
    					}
    				}
    				catch(NumberFormatException ex)
    				{
    					addFieldError("bean.monthly_toll_amt", "Please Enter a Decimal value for Monthly Toll Amount");
    					found = true;
    				}
    			}
        	//Monthly Toll Amount Ends
		}
        /* 'Vehicle Type' Decimal Field validation ends */
		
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
				ControllerUtil.setPageName(request,ADD_PAGE_NAME);		
			}
			else
			{
				ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	
	}

	
	public String lookUpUomCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUomCd(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VSMUOMVWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}


}
