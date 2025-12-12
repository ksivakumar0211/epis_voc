/*********************************************************************
*
* File Name:				PortFreeDaysAction.java 
* Date of Creation:		    24-JULY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Port Free Days Page's request 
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
package controller.portOperation.transaction.portFreeDays;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.portFreeDays.IPortFreeDaysSBeanGeneric;
import model.portOperation.transaction.portFreeDays.PortFreeDaysEBean;
import model.portOperation.transaction.portFreeDays.PortFreeDaysView156EBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PortFreeDaysAction extends CommonActionHandler
{
	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Port Free Days.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Port Free Days.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Port Free Days.Show";
	
	private static final long serialVersionUID = 1L;
	IPortFreeDaysSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> categoryDesc;
	
	private PortFreeDaysEBean bean;
	
	public PortFreeDaysAction()  // No Argument Constructor of The Class
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/* Getter and Setter Methods of all Description Variables */
	public ArrayList<CntCombo> getCategoryDesc() {
		return categoryDesc;
	}

	public void setCategoryDesc(ArrayList<CntCombo> categoryDesc) {
		this.categoryDesc = categoryDesc;
	}

	public PortFreeDaysEBean getBean() {
		return bean;
	}

	public void setBean(PortFreeDaysEBean bean) {
		this.bean = bean;
	}
	

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		24-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		categoryDesc = new ArrayList<CntCombo>();
		
		
		categoryDesc.add(new CntCombo("P", "Port Problem"));
		categoryDesc.add(new CntCombo("S", "Special"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		24-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.transaction.berthingApplication.IBerthingApplicationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPortFreeDaysSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PortFreeDaysSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPortFreeDaysSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		24-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		24-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((PortFreeDaysAction) actn).getBean();
			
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
						"Port Free Days Added Successfully - "+((String[])ret)[1]);
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);	
				return "add";
			}
			
			ControllerUtil.multiEntryClean(request);
			((PortFreeDaysAction) actn).setBean(null);
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return show( request, response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		24-JULY-2012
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
		
		PortFreeDaysEBean ret = (PortFreeDaysEBean) objLocalRemote.getByPK(strPKs);
		if (actn != null)
			((PortFreeDaysAction) actn).setBean(ret);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		24-JULY-2012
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
			bean = ((PortFreeDaysAction) actn).getBean();
		}
		PortFreeDaysEBean oldBean = (PortFreeDaysEBean) objLocalRemote.getByPK(bean.getFree_day_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Port Free Days Modified Successfully");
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
	* Method Name:			delete
	* Date of Creation:		24-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		24-JULY-2012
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
	* Date of Creation:		24-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String freeDayId = request.getParameter("free_day_id_rs");
		String category = request.getParameter("category_rs");
		String fromDt = request.getParameter("free_frm_dt_s_rs");
		String toDt = request.getParameter("free_to_dt_s_rs");
		String remarks = request.getParameter("remarks_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(freeDayId == null)
			freeDayId ="";
		if(category == null)
			category ="";
		if(fromDt == null)
			fromDt ="";
		if(toDt == null)
			toDt ="";
		if(remarks == null)
			remarks ="";
		
		
		String[] obArry = {
				freeDayId,
				category,
				fromDt,
				toDt,
				remarks,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PortFreeDaysView156EBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		24-JULY-2012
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
	* Date of Creation:		24-JULY-2012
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
	* Method Name:			validateAddEdit
	* Date of Creation:		24-JULY-2012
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
		
		boolean found = false,inValidate;
		inValidate = false;
		if (actn != null)
		{
			bean = ((PortFreeDaysAction) actn).getBean();
		}

		if (bean != null) 
		{
			if (bean.getFree_day_cat() == null || bean.getFree_day_cat().length() <= 0) {
				addFieldError("bean.free_day_cat","Category is required.");
				found = true;
			}
			if (bean.getFree_frm_dt_s() == null || bean.getFree_frm_dt_s().length() <= 0) {
				addFieldError("bean.free_frm_dt_s","From Date is required.");
				found = true;
			}else{
				Date d = new Date();
				String onlyDateStr = ModelUtil.dateYYYYToString(d);
				Date onlyDate = ModelUtil.stringToDateYYYY(onlyDateStr);
				if(bean.getFree_frm_dt().compareTo(onlyDate) >= 0)
					inValidate = true;
				if(inValidate)
				{
					addFieldError("bean.free_frm_dt_s","From Date should be less than Current Date.");
					found = true;
				}
			}
			if (bean.getFree_to_dt_s() == null || bean.getFree_to_dt_s().length() <= 0) {
				addFieldError("bean.free_to_dt_s","To Date is required.");
				found = true;
			}else{
				Date d = new Date();
				String onlyDateStr = ModelUtil.dateYYYYToString(d);
				Date onlyDate = ModelUtil.stringToDateYYYY(onlyDateStr);
				if((bean.getFree_to_dt().compareTo(onlyDate) >= 0)||(bean.getFree_to_dt().compareTo(bean.getFree_frm_dt()) <= 0 ))
					inValidate = true;
				if(inValidate)
				{
					addFieldError("bean.free_to_dt_s","To Date should be less than Current Date and greater than From Date.");
					found = true;
				}
			}
			if(bean.getRemarks() == null || bean.getRemarks().length() <= 0)
			{
				addFieldError("bean.remarks","Remarks is required.");
				found = true;
			}
		}
				
		if (found)
		{
			if(pageName.equalsIgnoreCase("add"))
				ControllerUtil.setPageName(request,ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
}
