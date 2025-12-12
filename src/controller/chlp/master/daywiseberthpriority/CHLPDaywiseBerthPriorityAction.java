/*********************************************************************
*
* File Name:				CHLPDaywiseBerthPriorityAction.java
* Date of Creation:		    21-MAY-2012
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
package controller.chlp.master.daywiseberthpriority;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.daywiseberthpriority.CHLPDaywiseBerthPriorityEBean;
import model.chlp.master.daywiseberthpriority.CHLPDaywiseBerthPriorityPK;
import model.chlp.master.daywiseberthpriority.ICHLPDaywiseBerthPrioritySBeanGeneric;

import model.util.SessionInfo;
import model.vessel.master.location.LocationPositionEBean;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHLPDaywiseBerthPriorityAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3285157592296520455L;
	
	ICHLPDaywiseBerthPrioritySBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> actDeactFlagDesc;
	private ArrayList<CntCombo> dayOfTheWeekDesc;
    private CHLPDaywiseBerthPriorityEBean bean;
	private final String ADD_PAGE = "CHD-Call Point Operation.Master.Daywise Berth Priority.Add";
	private final String EDIT_PAGE = "CHD-Call Point Operation.Master.Daywise Berth Priority.Edit";
    


	public CHLPDaywiseBerthPriorityAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();	
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {
		actDeactFlagDesc = new ArrayList<CntCombo>();
		dayOfTheWeekDesc = new ArrayList<CntCombo>();
		
		actDeactFlagDesc.add(new CntCombo("N", "Yes"));
		actDeactFlagDesc.add(new CntCombo("Y", "No"));
		
		dayOfTheWeekDesc.add(new CntCombo("MONDAY", "MONDAY"));
		dayOfTheWeekDesc.add(new CntCombo("TUESDAY", "TUESDAY"));
		dayOfTheWeekDesc.add(new CntCombo("WEDNESDAY", "WEDNESDAY"));
		dayOfTheWeekDesc.add(new CntCombo("THURSDAY", "THURSDAY"));
		dayOfTheWeekDesc.add(new CntCombo("FRIDAY", "FRIDAY"));
		dayOfTheWeekDesc.add(new CntCombo("SATURDAY", "SATURDAY"));
		dayOfTheWeekDesc.add(new CntCombo("SUNDAY", "SUNDAY"));

		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				mmodel.chlp.master.daywiseberthpriority.ICHLPDaywiseBerthPrioritySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPDaywiseBerthPrioritySBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPDaywiseBerthPrioritySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPDaywiseBerthPrioritySBeanGeneric)obj;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-MAY-2012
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
		ArrayList<CHLPDaywiseBerthPriorityEBean> ret = (ArrayList<CHLPDaywiseBerthPriorityEBean>) objLocalRemote.show(obArry[0]);

		if (ret != null) {
			for(CHLPDaywiseBerthPriorityEBean eBean : ret){
				@SuppressWarnings("rawtypes")
				ArrayList<LocationPositionEBean> posList = (ArrayList<LocationPositionEBean>) objLocalRemote.getPositionName(eBean.getPosition_cd());
				if(posList != null){
				  for(LocationPositionEBean posBean : posList){
					 eBean.setPosition_name(posBean.getPosition_name());
				  }
				}
			  }
			   ControllerUtil.setShowPageGridData(request,null,ret,CHLPDaywiseBerthPriorityEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "CHD-Call Point Operation.Master.Daywise Berth Priority.Show");
		return "show"; // Forward name				
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-MAY-2012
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
	 * @return the dayOfTheWeekDesc
	 */
	public ArrayList<CntCombo> getDayOfTheWeekDesc() {
		return dayOfTheWeekDesc;
	}

	/**
	 * @param dayOfTheWeekDesc the dayOfTheWeekDesc to set
	 */
	public void setDayOfTheWeekDesc(ArrayList<CntCombo> dayOfTheWeekDesc) {
		this.dayOfTheWeekDesc = dayOfTheWeekDesc;
	}

	/**
	 * @return the bean
	 */
	public CHLPDaywiseBerthPriorityEBean getBean() {
		return bean;
	}

	/**
	 * @param bean the bean to set
	 */
	public void setBean(CHLPDaywiseBerthPriorityEBean bean) {
		this.bean = bean;
	}

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CHLPDaywiseBerthPriorityAction) actn).getBean();
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {
				 sesInfo.getUserInfo().getUser_id()
				   };		

		ControllerUtil.setAuditInfo(request, bean);

		bean.setCreated_by(obArry[0]);
		bean.setCreated_on(new Date());

		Object ret = objLocalRemote.add(bean);

		if (((String[])ret)[0].equals("duplicate"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"The specified Daywise Berth Priority details already exists with Day Of the Week and Position : "+ ((Object[]) ret)[1]);
		} else if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Daywise Berth Priority details Added Successfully");			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((CHLPDaywiseBerthPriorityAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);

		showForAdd(request, response);

		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		CHLPDaywiseBerthPriorityEBean ret = (CHLPDaywiseBerthPriorityEBean) objLocalRemote.getByPK(new CHLPDaywiseBerthPriorityPK(pkValArry[0],pkValArry[1]));
		
		    if(!ret.equals(null)){
			@SuppressWarnings("rawtypes")
			ArrayList<LocationPositionEBean> posList = (ArrayList<LocationPositionEBean>) objLocalRemote.getPositionName(ret.getPosition_cd());
			if(posList != null){
			  for(LocationPositionEBean posBean : posList){
				 ret.setPosition_name(posBean.getPosition_name());
			  }
			}
		   }
		
		if (actn != null)
		{
			((CHLPDaywiseBerthPriorityAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE);
		return "edit";		
	}

	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if(actn != null){
			bean = ((CHLPDaywiseBerthPriorityAction) actn).getBean();
		}

		CHLPDaywiseBerthPriorityEBean oldBean = (CHLPDaywiseBerthPriorityEBean) objLocalRemote.getByPK(new CHLPDaywiseBerthPriorityPK(bean.getDay_of_the_week(),bean.getPosition_cd()));
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Daywise Berth Priority details Modified Successfully");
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
	 * Method Name: 			lookupPosition
	 * Date of Creation:        23-MAY-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Position.
	 * 
	 ********************************************************************/
	public String lookupPosition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePositionLookup();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						LocationPositionEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		21-MAY-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPDaywiseBerthPriorityEBean.class.getName());
		
		return "add"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		21-MAY-2012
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
	* Date of Creation:		21-MAY-2012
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
	* Date of Creation:		21-MAY-2012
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
			bean = ((CHLPDaywiseBerthPriorityAction) actn).getBean();
		}
		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

			/* 'Position' Field validation Starts */
			if (bean.getPosition_name() == null || bean.getPosition_name().length() <= 0) {
				addFieldError("bean.position_name","Position is required.");
				found = true;
			}
			/* 'Position' Field validation Ends */
			
			/* 'Priority Serial Number' Field validation Starts */
			if (bean.getPriority_srl_no() == null || bean.getPriority_srl_no().length() <= 0) {
				addFieldError("bean.priority_srl_no","Priority Serial Number is required.");
				found = true;
			}			
			nan = false;
			if(bean.getPriority_srl_no().isEmpty()== false || bean.getPriority_srl_no().length() > 0){
			try
			{					
				Integer.parseInt(bean.getPriority_srl_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.priority_srl_no","Priority Serial Number should be Numeric.");
				found = true;			
			}						
		  }
			/* 'Priority Serial Number' Field validation Starts */

			/* ***************************************
			 * Mandatory Field Validation Ends
			 * *************************************** */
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
