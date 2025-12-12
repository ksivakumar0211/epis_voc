/*********************************************************************
*
* File Name:				HazardousChargesAction.java
* Date of Creation:		    27-SEP-2012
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

package controller.containerOperations.master.hazardousCharges;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.containerOperations.master.hazardousCharges.HazardousChargesEBean;
import model.containerOperations.master.hazardousCharges.IHazardousChargesSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class HazardousChargesAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	private static final String EDIT_PAGE_NAME="ContainerOperations.Master.Miscellaneous Charges.Edit";

	IHazardousChargesSBeanGeneric objLocalRemote = null;
	
	private boolean flag = false;
	
	private ArrayList<CntCombo> delFlagDesc;
	private HazardousChargesEBean bean;
	
	
	
	public HazardousChargesAction() {
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
		}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-SEP-2012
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
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IOwingRailwaySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IHazardousChargesSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("HazardousChargesSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IHazardousChargesSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		@SuppressWarnings("unchecked")
		ArrayList<HazardousChargesEBean> ret = (ArrayList<HazardousChargesEBean>) objLocalRemote.show("SM");
		HazardousChargesEBean h=(HazardousChargesEBean) ret.get(0);
	
		if (actn != null)
		{
			((HazardousChargesAction) actn).setBean(h);			
		}
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Miscellaneous Charges.Edit");
		return "edit";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		return null;

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
 		showForAdd(request, response);
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Hazardous Charges.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		27-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((HazardousChargesAction) actn).getBean();
		}

       ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Hazardous Charges Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((HazardousChargesAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "ContainerOperations.Master.Hazardous Charges.Add");		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}

	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		27-SEP-2012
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
			bean = ((HazardousChargesAction) actn).getBean();
		}
		
		HazardousChargesEBean oldBean = (HazardousChargesEBean) objLocalRemote.getByPK(bean.getHazardous_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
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
		
		return edit(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-SEP-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,HazardousChargesEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-SEP-2012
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
	* Date of Creation:		27-SEP-2012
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
	* Date of Creation:		27-SEP-2012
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
			bean = ((HazardousChargesAction) actn).getBean();
		}
		
		if (bean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */

	   chkFldErrMsg = ValidateUtil.chkFld(bean.getCharge_for_handling(),"Hazardous Charge(%) For Handling","MPF#7,2");
	   if (chkFldErrMsg != null) {
	   addFieldError("bean.charge_for_handling",chkFldErrMsg);
	   found = true;
	   }
	   
	   chkFldErrMsg = ValidateUtil.chkFld(bean.getCharge_for_rent(),"Hazardous Charge(%) For Rent","MPF#7,2");
	   if (chkFldErrMsg != null) {
	   addFieldError("bean.charge_for_rent",chkFldErrMsg);
	   found = true;
	   }
	  
	}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
				ControllerUtil.setPageName(request, "ContainerOperations.Master.Hazardous Charges.Edit");		
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	
	


	public HazardousChargesEBean getBean() {
		return bean;
	}



	public void setBean(HazardousChargesEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public IHazardousChargesSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IHazardousChargesSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

}
