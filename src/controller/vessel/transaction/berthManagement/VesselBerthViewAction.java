package controller.vessel.transaction.berthManagement;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.vessel.transaction.berthManagement.IVesselBerthManagementSBeanGeneric;
import model.vessel.transaction.berthManagement.VesselBerthManagementHdrEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselBerthViewAction extends CommonActionHandler {
private static final long serialVersionUID = 1L;
	
	IVesselBerthManagementSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Berth Management.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Berth Planning.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Berth Planning.Show";
	
	private ArrayList<CntCombo> movementPurposeFlagDesc;
	private ArrayList<CntCombo> berthTypeFlagDesc;
	
	private VesselBerthManagementHdrEBean bean;
	
	public VesselBerthManagementHdrEBean getBean() {
		return bean;
	}
	public void setBean(VesselBerthManagementHdrEBean bean) {
		this.bean = bean;
	}
	
	public VesselBerthViewAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		movementPurposeFlagDesc = new ArrayList<CntCombo>();
		movementPurposeFlagDesc.add(new CntCombo("A", "Agent"));
		movementPurposeFlagDesc.add(new CntCombo("P", "Port"));
		movementPurposeFlagDesc.add(new CntCombo("O", "Outsting"));
		
		berthTypeFlagDesc = new ArrayList<CntCombo>();
		berthTypeFlagDesc.add(new CntCombo("N", "Normal"));
		berthTypeFlagDesc.add(new CntCombo("P", "Priority"));
		berthTypeFlagDesc.add(new CntCombo("O", "Outsting"));
		berthTypeFlagDesc.add(new CntCombo("C", "Cold Move"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselBerthManagementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselBerthManagementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselBerthManagementSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		3-May-2012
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
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn)
	{
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("update")) {
			return validateAddEdit(request, response, actn, "update");
			}
			
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
		return validateAddEdit(request, response, actn, "add");
		}
		
	
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		/*if (vTask != null && vTask.equals("onOkClickForBerthPlanningDtlOnAddPage"))
		{
		return validateBerthPlanningDtlForAddEdit(request, response, actn, "add");
		}*/
	
		/* ADD PAGE :: DETAIL VALIDATION ENDS */
		
				/* *****************************
				 * EDIT PAGE VALIDATION Starts *
				 * *****************************/
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
		return validateAddEdit(request, response, actn, "edit");
		}
		
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		/*if (vTask != null && vTask.equals("onOkClickForBerthPlanningDtlOnEditPage"))
		{
		return validateBerthPlanningDtlForAddEdit(request, response, actn, "edit");
		}*/
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		
		return null;
		}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		
			return null;
		
	}
	
	public String updateTravel(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
	
	if (actn != null) {
	bean = ((VesselBerthViewAction)actn).getBean();
	}
	return "update";
	}
	
	public String update(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
	
	if (actn != null) {
	bean = ((VesselBerthViewAction)actn).getBean();
	}
	return "update";
	}


}
