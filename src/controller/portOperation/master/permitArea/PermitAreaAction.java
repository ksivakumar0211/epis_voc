/*********************************************************************
*
* File  Name:				PermitAreaAction.java 
* Date of Creation:		    27-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Permit Area Page's request 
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

package controller.portOperation.master.permitArea;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.permitArea.IPermitAreaSBeanGeneric;
import model.portOperation.master.permitArea.LocationViewEBean;
import model.portOperation.master.permitArea.PermitAreaEBean;
import model.portOperation.master.permitArea.PermitAreaViewEBean;
import model.portOperation.master.permitArea.ZoneViewEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PermitAreaAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IPermitAreaSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> activeFlagDesc;
	private PermitAreaEBean bean;
	
	public PermitAreaAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		activeFlagDesc = new ArrayList<CntCombo>();
		
		activeFlagDesc.add(new CntCombo("Y", "Yes"));
		activeFlagDesc.add(new CntCombo("N", "No")); 
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPermitAreaSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPermitAreaSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PermitAreaSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPermitAreaSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Port Operation.Master.Permit Area.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((PermitAreaAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Permit Area Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((PermitAreaAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Port Operation.Master.Permit Area.Add");		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-JUN-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,PermitAreaEBean.class.getName());
		
		return "add"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-JUN-2012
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
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PermitAreaViewEBean.class.getName());
		}

		
		ControllerUtil.setPageName(request, "Port Operation.Master.Permit Area.Show");

		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		PermitAreaEBean ret = (PermitAreaEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((PermitAreaAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, "Port Operation.Master.Permit Area.Edit");
		
		/* Open Edit Page in View Mode Only when		 * 
		 * Active Flag will be
		 * 
		 * N -> No 
		 * 
		 * */
		if(ret.getActive_flag().equals("N"))
		{
			ControllerUtil.setPageName(request, "Port Operation.Master.Permit Area.View");
			ControllerUtil.enableViewMode(request);				
		}
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		27-JUN-2012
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
			bean = ((PermitAreaAction) actn).getBean();
		}
		
		PermitAreaEBean oldBean = (PermitAreaEBean) objLocalRemote.getByPK(bean.getPermit_area_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Permit Area Modified Successfully");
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
	* Method Name:			lookupZone
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Zone lookup table.
	*
	********************************************************************/
	
	public String lookupZone(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateZoneLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ZoneViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocation
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Location lookup table.
	*
	********************************************************************/
	
	public String lookupLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookup(null);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-JUN-2012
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
	* Date of Creation:		27-JUN-2012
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


	public ArrayList<CntCombo> getActiveFlagDesc() {
		return activeFlagDesc;
	}

	public void setActiveFlagDesc(ArrayList<CntCombo> activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}

	public PermitAreaEBean getBean() {
		return bean;
	}

	public void setBean(PermitAreaEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-JUN-2012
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
			bean = ((PermitAreaAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Permit Area' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getPermit_area(),"Permit Area","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.permit_area",chkFldErrMsg);
				found = true;
			}
			/* 'Permit Area' Field validation Ends */	
			
			/* 'Zone' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getZone_id(),"Zone","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.zone_id",chkFldErrMsg);
				found = true;
			}			
			/* 'Zone' Field validation Ends */
			
			/* 'Location' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLocation_id(),"Location","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.location_id",chkFldErrMsg);
				found = true;
			}			
			/* 'Location' Field validation Ends */
		}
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
				ControllerUtil.setPageName(request, "Port Operation.Master.Permit Area.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Port Operation.Master.Permit Area.Edit");		
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
}// End of Action Class.
