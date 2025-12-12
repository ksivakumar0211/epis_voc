/*********************************************************************
*
* File Name:				CHLPNextDayPriorityAction.java
* Date of Creation:		    25-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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
package controller.chlp.transaction.nextdaypriority;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.department.CHLPDepartmentEBean;
//import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.master.shift.CHLPShiftEBean;
//import model.chlp.transaction.nextdaypriority.CHLPLongAbsentEBean;
import model.chlp.transaction.nextdaypriority.CHLPNextDayPriorityBean;
import model.chlp.transaction.nextdaypriority.CHLPNextDayPriorityEBean;
import model.chlp.transaction.nextdaypriority.ICHLPNextDayPrioritySBeanGeneric;

import model.util.ModelUtil;
import model.util.SessionInfo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CHLPNextDayPriorityAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6268167718347304561L;

	ICHLPNextDayPrioritySBeanGeneric objLocalRemote = null;
	private CHLPNextDayPriorityBean bean;
	private final String ADD_PAGE = "CHD-Call Point Operation.Transaction.Next Day Priority Roll Call Process.Process";
	private final String SHOW_PAGE = "CHD-Call Point Operation.Transaction.Next Day Priority Roll Call Process.Show";
	private String shiftId;
	private String shiftName;
	private String departmentId;
	private String departmentName;

	
	/**
	 * @throws Exception 
	 * 
	 */
	public CHLPNextDayPriorityAction() throws Exception {
		// TODO Auto-generated constructor stub
		super();
		objLocalRemote = getSBean();
		
//		String shiftDetail = lookupShift();
//		StringTokenizer st = new StringTokenizer(shiftDetail, "_");
//		shiftId = st.nextToken();
//		shiftName = st.nextToken();
		
		String departDetail = lookupDepartment();
		StringTokenizer stdep = new StringTokenizer(departDetail, "_");
		departmentId = stdep.nextToken();
		departmentName = stdep.nextToken();
		
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.transaction.nextdaypriority.ICHLPNextDayPrioritySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPNextDayPrioritySBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPNextDayPrioritySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPNextDayPrioritySBeanGeneric)obj;
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupShift
	 * Date of Creation:        25-MAY-2012
	 * Date of Modification:    13-AUG-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate Single Value for Shift Id / Name.
	 * 
	 ********************************************************************/
	public String lookupShift(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
//	public String lookupShift() throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateShiftLookup();
//		ArrayList shiftList = (ArrayList) objLocalRemote.populateShiftLookup();
//		String shiftId,shiftName,shiftDetail = "";
        
		if (ret != null)
//		if (shiftList != null)			
//			try {
//			Object obArray[] = (Object[]) shiftList.get(0);	
//			shiftId = obArray[0].toString();	
//		    shiftName = obArray[1].toString();
//		    shiftDetail = shiftId + "_" + shiftName;
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CHLPShiftEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
//		return shiftDetail;
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupDepartment
	 * Date of Creation:        25-MAY-2012
	 * Date of Modification:    13-AUG-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Department Id / Name.
	 * 
	 ********************************************************************/
//	public String lookupDepartment(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
	public String lookupDepartment() throws Exception {
		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateDepartmentLookup();
		ArrayList departList = (ArrayList) objLocalRemote.populateDepartmentLookup();
		String departId,departName,departDetail = "";
//		if (ret != null)
		if(departList != null)
			try {
				  Object obArray[] = (Object[]) departList.get(0);	
				  departId = obArray[0].toString();	
				  departName = obArray[1].toString();
				  departDetail = departId + "_" + departName;
			} catch (Exception e) {
				e.printStackTrace();
			}
		
//			try {
//				ControllerUtil.setLookupResult(request, response, ret,
//						CHLPDepartmentEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name NOTE : you must return that string
		return departDetail;
	}

	/*********************************************************************
	 * 
	 * Method Name: 			lookupDesignation
	 * Date of Creation:        25-MAY-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Desigantion Id / Name.
	 * 
	 ********************************************************************/
//	public String lookupDesignation(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.populateDesignationLookup();
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret,
//						CHLPDesignationEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name NOTE : you must return that string
//	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		22-MAY-2012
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
//		String[] obArry = {
//					sesInfo.getUserInfo().getUser_id()
//					  };
//
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(obArry[0]);
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,CHLPNextDayPriorityEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; // Forward name				
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		return "add";
	}
	
	/**
	 * @return the bean
	 */
	public CHLPNextDayPriorityBean getBean() {
		return bean;
	}
	
	/**
	 * @param bean the bean to set
	 */
	public void setBean(CHLPNextDayPriorityBean bean) {
		this.bean = bean;
	}

	/**
	 * @return the shiftId
	 */
//	public String getShiftId() {
//		return shiftId;
//	}

	/**
	 * @param shiftId the shiftId to set
	 */
//	public void setShiftId(String shiftId) {
//		this.shiftId = shiftId;
//	}

	/**
	 * @return the shiftName
	 */
//	public String getShiftName() {
//		return shiftName;
//	}

	/**
	 * @param shiftName the shiftName to set
	 */
//	public void setShiftName(String shiftName) {
//		this.shiftName = shiftName;
//	}

	/**
	 * @return the departmentId
	 */
	public String getDepartmentId() {
		return departmentId;
	}

	/**
	 * @param departmentId the departmentId to set
	 */
	public void setDepartmentId(String departmentId) {
		this.departmentId = departmentId;
	}

	/**
	 * @return the departmentName
	 */
	public String getDepartmentName() {
		return departmentName;
	}

	/**
	 * @param departmentName the departmentName to set
	 */
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		25-MAY-2012
	* Date of Modification: 13-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CHLPNextDayPriorityAction) actn).getBean();
//			shiftId = ((CHLPNextDayPriorityAction) actn).getShiftId();
//			shiftName = ((CHLPNextDayPriorityAction) actn).getShiftName();
			departmentId = ((CHLPNextDayPriorityAction) actn).getDepartmentId();
		}
//		bean =  new CHLPNextDayPriorityBean();
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id(),
				 sesInfo.getUserInfo().getSelectedZoneID()
				   };		

		ControllerUtil.setAuditInfo(request, bean);

//		bean.setShiftId(shiftId);
		bean.setDepartmentId(departmentId);
		bean.setCreatedById(obArry[0]);
		bean.setZoneId(obArry[1]);

		Object ret = objLocalRemote.processNextDayPriorityRoster(bean);

        if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Next Day Priority Roster generated Successfully For " + bean.getShiftName());
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((CHLPNextDayPriorityAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);

		return "add"; // Forward name
	}
	
	/* (non-Javadoc)
	 * @see controller.util.CommonActionHandler#execute(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		25-MAY-2012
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
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.
	*
	********************************************************************/
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false,nan;
		if (actn != null)
		{
			bean = ((CHLPNextDayPriorityAction) actn).getBean();
//			shiftName = ((CHLPNextDayPriorityAction) actn).getShiftName();
			departmentName = ((CHLPNextDayPriorityAction) actn).getDepartmentName();
		}
		/* ***************************************
		 * Mandatory Field Validation Starts
		 * *************************************** */
		
		if (bean.getShiftName() != null) {
			/* 'Shift' Field validation Starts */
			if (bean.getShiftName() == null || bean.getShiftName().length() <= 0) {
				addFieldError("bean.shiftName","Shift is required.");
				found = true;
			}
			/* 'Shift' Field validation Ends */			
		}
		
		if (departmentName != null) {
			/* 'Department' Field validation Starts */
			if (departmentName == null || departmentName.length() <= 0) {
				addFieldError("departmentName","Department is required.");
				found = true;
			}
			/* 'Department' Field validation Ends */			
		}
		
		
		
		/************************Priority Generation Date' Field validation starts*******************************/
		
		
		
		
		
		String chkFldErrMsg=ValidateUtil.chkFld(bean.getPriorityGenDate(), "Priority Generation Date","MD",null,null);
		if (chkFldErrMsg != null) {
			addFieldError("bean.priorityGenDate_s",chkFldErrMsg);
			found = true;
		}
		
		/*******************Code block Written and Blocked by Ananya  started*****************************************/
		/*****************As MD is not found in ValidateUtil therefore tried with only M************************/
		
		/*
		String chkFldErrMsg=ValidateUtil.chkFld(bean.getPriorityGenDate(), "Priority Generation Date","M",null,null);
		if (chkFldErrMsg != null) {
			addFieldError("bean.priorityGenDate_s",chkFldErrMsg);
			found = true;
		}
		*/
		/*******************Code block Written and Blocked by Ananya  ended*******************************************/
		
		
		/**************************Code before 15.10.2015*****************************************************/
		/***** 'Priority Generation Future Date' validation closed, again opened by Ananya as per instruction of Ratul Da on 15.10.2015 Solmon ID : 8000001291*****/

//		Calendar cal = Calendar.getInstance();
//        int day = cal.get(Calendar.DATE);
//        int day2 = day + 2
	  
//	    String next2Date_s = String.valueOf(day2) + currDate_s.substring(2, 10);
		
		/******************Priority Generation Future Date' validation closed on 10.05.2016 as per Solmon ID : 8000001291*************************************************************/
		
		/*
		String currDate_s = ModelUtil.dateYYYYToString(new Date());
	    Date nextDate = ModelUtil.stringToDateYYYY(currDate_s);
	    if(this.bean.getPriorityGenDate_s().length() > 0){
	    if (this.bean.getPriorityGenDate().compareTo(nextDate) > 0) {
	        addFieldError("bean.priorityGenDate_s", "Priority Generation Date should not be Future Date.");
	        found = true;
	    } 
	    }
	    
	    */
		/******************Priority Generation Future Date' validation closed on 10.05.2016 as per Solmon ID : 8000001291*************************************************************/
	    
	    /**** 'Priority Generation Future Date' validation closed, again opened by Ananya as per instruction of Ratul Da on 15.10.2015 ****/
	   
		/************************Priority Generation Date' Field validation ends*******************************/
		
		
		
		
		/* ***************************************
		 * Mandatory Field Validation Ends
		 * *************************************** */
		
		if (found)
		{
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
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
	* Date of Creation:		13-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String rollCallDate= request.getParameter("roll_call_date_s_rs");
		String empNumber= request.getParameter("roll_no_rs");
		String designation= request.getParameter("designation_name_rs");
		String shift= request.getParameter("shift_name_rs");
//		String priorityType= request.getParameter("priorityType_rs");
		String prioritySerial= request.getParameter("priority_srl_rs");
		String workingDays= request.getParameter("no_of_working_days_rs");
				
		if(rollCallDate == null)
		{
			rollCallDate="";
		}
		if(empNumber == null)
		{
			empNumber="";
		}		
		if(designation == null)
		{
			designation="";
		}
		if(shift == null)
		{
			shift="";
		}
		if(prioritySerial == null)
		{
			prioritySerial="";
		}
		if(workingDays == null)
		{
			workingDays="";
		}
//		if(priorityType == null)
//		{
//			priorityType="";
//		}else{
//			if(priorityType.equalsIgnoreCase("FIRST")){
//				priorityType="F";	
//			}else if(priorityType.equalsIgnoreCase("SECOND")) {
//				priorityType="S";
//			}else if(priorityType.equalsIgnoreCase("THIRD")) {
//				priorityType="T";
//			}
//		}
		if(prioritySerial == null)
		{
			prioritySerial="";
		}		
		
		String[] obArry = {
				rollCallDate,
				empNumber,
				designation,
				shift,
//				priorityType,
				prioritySerial,
				workingDays
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPNextDayPriorityEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Transaction.Next Day Priority Roster.Show");
		
		return "show"; // Forward name

	}
	
	

}
