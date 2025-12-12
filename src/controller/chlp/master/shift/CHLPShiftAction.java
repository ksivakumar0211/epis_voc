/*********************************************************************
*
* File Name:				CHLPShiftAction.java 
* Date of Creation:		    02-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Shift Page's request 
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
package controller.chlp.master.shift;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.util.CommonActionHandler;
import model.chlp.master.shift.CHLPShiftEBean;
import model.chlp.master.shift.ICHLPShiftSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class CHLPShiftAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7974280185145037772L;
	ICHLPShiftSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> actDeactFlagDesc;
	private CHLPShiftEBean bean;
	private final String ADD_PAGE = "CHD-Call Point Operation.Master.Shift.Add";
	private final String EDIT_PAGE = "CHD-Call Point Operation.Master.Shift.Edit";
	
	
	public CHLPShiftAction(){
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {
		actDeactFlagDesc = new ArrayList<CntCombo>();

		actDeactFlagDesc.add(new CntCombo("N", "Yes"));
		actDeactFlagDesc.add(new CntCombo("Y", "No"));

		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.master.shift
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPShiftSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPShiftSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
	 return (ICHLPShiftSBeanGeneric) obj;	
	}
	
	/**
	 * @return the actDeactFlagDesc
	 */
	public ArrayList<CntCombo> getActDeactFlagDesc() {
		return actDeactFlagDesc;
	}

	/**
	 * @param actDeactFlagDesc the actDeactFlagDesc to set
	 */
	public void setActDeactFlagDesc(ArrayList<CntCombo> actDeactFlagDesc) {
		this.actDeactFlagDesc = actDeactFlagDesc;
	}

	/**
	 * @return the bean
	 */
	public CHLPShiftEBean getBean() {
		return bean;
	}

	/**
	 * @param bean the bean to set
	 */
	public void setBean(CHLPShiftEBean bean) {
		this.bean = bean;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		02-MAY-2012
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
		ArrayList<CHLPShiftEBean> ret = (ArrayList<CHLPShiftEBean>) objLocalRemote.show(obArry[0]);
		
		
		for(CHLPShiftEBean eBean : ret){
		String shiftStart = eBean.getShift_start_s().substring(eBean.getShift_start_s().indexOf(" "));
		String shiftEnd = eBean.getShift_end_s().substring(eBean.getShift_end_s().indexOf(" "));		
		eBean.setShowStartTime(shiftStart);
		eBean.setShowEndTime(shiftEnd);
		}
		
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPShiftEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Master.Shift.Show");
		return "show"; // Forward name				
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE);

		return "add";
	}

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {			
		 bean = ((CHLPShiftAction) actn).getBean();			
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id()
				   };				

		ControllerUtil.setAuditInfo(request, bean);

		bean.setCreated_by(obArry[0]);
		bean.setCreated_on(new Date());

		Object ret = objLocalRemote.add(bean);

		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Shift Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		((CHLPShiftAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);

		showForAdd(request, response);

		return "add"; // Forward name
		
	}	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		
		CHLPShiftEBean ret =  (CHLPShiftEBean) objLocalRemote.getByPK(strPK);
		if (actn != null)
		{
			((CHLPShiftAction) actn).setBean(ret);
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		return "edit";
		
	}

	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if(actn != null){
			bean = ((CHLPShiftAction) actn).getBean();
		}
		
		CHLPShiftEBean oldBean = (CHLPShiftEBean) objLocalRemote.getByPK(bean.getShift_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Shift Modified Successfully");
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
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified
	*
	********************************************************************/	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		02-MAY-2012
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
	* Date of Creation:		02-MAY-2012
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
		ArrayList<CHLPShiftEBean> ret = (ArrayList<CHLPShiftEBean>) objLocalRemote.showForAdd(user);
		
		for(CHLPShiftEBean eBean : ret){
		String shiftStart = eBean.getShift_start_s().substring(eBean.getShift_start_s().indexOf(" "));
		String shiftEnd = eBean.getShift_end_s().substring(eBean.getShift_end_s().indexOf(" "));		
		eBean.setShowStartTime(shiftStart);
		eBean.setShowEndTime(shiftEnd);
		}
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPShiftEBean.class.getName());
		
		return "add"; // Forward name
	}	

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		02-MAY-2012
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
		if (actn != null)
		{
			bean = ((CHLPShiftAction) actn).getBean();
		}
		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

			/* 'Shift Name' Field validation Starts */
			if (bean.getShift_name() == null || bean.getShift_name().length() <= 0) {
				addFieldError("bean.shift_name","Shift Name is required.");
				found = true;
			}
			/* 'Shift Name' Field validation Ends */

			/* 'Shift Start' Field validation Starts */
			if (bean.getShift_start() == null || bean.getShift_start_s().equalsIgnoreCase("") || bean.getShift_start_s().length() <= 0) {
				addFieldError("bean.shift_start_s","Shift Start Time is required.");
				found = true;
			}
			/* 'Shift Start' Field validation Ends */

			/* 'Shift End' Field validation Starts */
			if (bean.getShift_end() == null || bean.getShift_end_s().equalsIgnoreCase("") || bean.getShift_end_s().length() <= 0) {
				addFieldError("bean.shift_end_s","Shift End Time is required.");
				found = true;
			}
			/* 'Shift End' Field validation Ends */

			/* 'Shift Start greater than Shift End' Field validation Starts */
			if ((bean.getShift_start() != null || !bean.getShift_start_s().equalsIgnoreCase("") || bean.getShift_start_s().length() > 0)&&(bean.getShift_end() != null || !bean.getShift_end_s().equalsIgnoreCase("") || bean.getShift_end_s().length() > 0)){			
			   if(bean.getShift_start().getTime() > bean.getShift_end().getTime()){
				addFieldError("bean.shift_start_s","Shift Start Time should be before Shift End Time.");
				found = true;
			  }
			}			
			/* 'Shift Start greater than Shift End' Field validation Ends */
			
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
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
			}
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
		
	}
}
