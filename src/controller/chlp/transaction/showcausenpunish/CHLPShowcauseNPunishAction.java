/*********************************************************************
*
* File  Name:				CHLPShowcauseNPunishAction.java
* Date of Creation:		    26-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Department Page's request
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
package controller.chlp.transaction.showcausenpunish;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.transaction.nextdaypriority.CHLPLongAbsentEBean;
import model.chlp.transaction.showcausenpunish.CHLPShowcauseNPunishEBean;
import model.chlp.transaction.showcausenpunish.ICHLPShowcauseNPunishSBeanGeneric;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CHLPShowcauseNPunishAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3204201221734632015L;
	ICHLPShowcauseNPunishSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> actDeactFlagDesc;
	private CHLPShowcauseNPunishEBean bean;
	private CHLPLongAbsentEBean longAbsentBean;

	/**
	 * 
	 */
	public CHLPShowcauseNPunishAction() {
		// TODO Auto-generated constructor stub
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		26-MAY-2012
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
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.transaction.showcausenpunish.ICHLPShowcauseNPunishSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPShowcauseNPunishSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPShowcauseNPunishSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
      return (ICHLPShowcauseNPunishSBeanGeneric) obj;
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
	public CHLPShowcauseNPunishEBean getBean() {
		return bean;
	}

	/**
	 * @param bean the bean to set
	 */
	public void setBean(CHLPShowcauseNPunishEBean bean) {
		this.bean = bean;
	}
	
	/**
	 * @return the longAbsentBean
	 */
	public CHLPLongAbsentEBean getLongAbsentBean() {
		return longAbsentBean;
	}

	/**
	 * @param longAbsentBean the longAbsentBean to set
	 */
	public void setLongAbsentBean(CHLPLongAbsentEBean longAbsentBean) {
		this.longAbsentBean = longAbsentBean;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-MAY-2012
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
//			ControllerUtil.setShowPageGridData(request,null,ret,CHLPLongAbsentEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Chlp.Transaction.Employee Long Leave Details.Show");
		return "show"; // Forward name				
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String longAbsentId = (String) request.getParameter("pk");
		
		ArrayList<CHLPShowcauseNPunishEBean> showCauseList = objLocalRemote.getShowCauseDetails(longAbsentId);
		
		ArrayList<CHLPLongAbsentEBean> longAbsentList = objLocalRemote.getLongAbsentDetails(longAbsentId);
		
		CHLPShowcauseNPunishEBean retshowCauseEBean = showCauseList.get(0);
		
		CHLPLongAbsentEBean retLongAbsentBean = longAbsentList.get(0);
		
		if (actn != null)
		{
			((CHLPShowcauseNPunishAction) actn).setBean(retshowCauseEBean);
			((CHLPShowcauseNPunishAction) actn).setLongAbsentBean(retLongAbsentBean);
		}
		ControllerUtil.setPageName(request, "Chlp.Transaction.Show Cause and Punishment.Add");
		return "edit";		
	}

	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if(actn != null){
			bean = ((CHLPShowcauseNPunishAction) actn).getBean();
			longAbsentBean = ((CHLPShowcauseNPunishAction) actn).getLongAbsentBean();
		}

		CHLPShowcauseNPunishEBean oldBean = (CHLPShowcauseNPunishEBean) objLocalRemote.getByPK(bean.getShowcause_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		CHLPLongAbsentEBean oldLongAbsentBean = (CHLPLongAbsentEBean) objLocalRemote.getByPKForLongAbsent(longAbsentBean.getLong_absent_id());
		ControllerUtil.refheshAuditInfo(request, longAbsentBean, oldLongAbsentBean);
		
		bean.setLong_absent_id(oldBean.getLong_absent_id());
		bean.setZone_id(oldBean.getZone_id());
		Object ret = objLocalRemote.edit(bean);
		
		longAbsentBean.setAbsent_from_date(oldLongAbsentBean.getAbsent_from_date());
		longAbsentBean.setAbsent_to_date(oldLongAbsentBean.getAbsent_to_date());
		longAbsentBean.setAct_deact_flag(oldLongAbsentBean.getAct_deact_flag());
		
		if(bean.getAction().trim().isEmpty() == false || bean.getAction().trim().length() > 0)
		longAbsentBean.setIs_action_taken("Y");
		else
		longAbsentBean.setIs_action_taken("N");	
		
		longAbsentBean.setZone_id(oldLongAbsentBean.getZone_id());
		Object ret1 = objLocalRemote.updateActionTaken(longAbsentBean);
		
		if (((String[])ret)[0].equals("success") && ((String[])ret1)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Showcause generated Successfully");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		return show(request, response, actn);				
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
	* Date of Creation:		26-MAY-2012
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
	* Date of Creation:		26-MAY-2012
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
			bean = ((CHLPShowcauseNPunishAction) actn).getBean();
		}
		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

			/* 'Reason For Absent' Field validation Starts */
			if(bean.getReason_for_absent().trim().isEmpty() == false && bean.getReason_for_absent().trim().length() > 250){
				addFieldError("bean.reason_for_absent","Please Do Not Enter More than 250 Characters.");
				found = true;
			}
			/* 'Reason For Absent' Field validation Ends */
			
			/* 'Action Taken' Field validation Starts */
			if(bean.getAction().trim().isEmpty() == false && bean.getAction().trim().length() > 250){
				addFieldError("bean.action","Please Do Not Enter More than 250 Characters.");
				found = true;
			}
			/* 'Action Taken' Field validation Ends */
			
			/* ***************************************
			 * Mandatory Field Validation Ends
			 * *************************************** */
		}
		if (found)
		{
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
	* Date of Creation:		11-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String empNumber= request.getParameter("employee_roll_rs");
		String absentFrom= request.getParameter("absent_from_date_s_rs");
		String absentTo= request.getParameter("absent_to_date_s_rs");
		String actionTakenDesc= request.getParameter("isActionTakenDesc_rs");
				
		if(empNumber == null)
		{
			empNumber="";
		}
		if(absentFrom == null)
		{
			absentFrom="";
		}
		if(absentTo == null)
		{
			absentTo="";
		}
		if(actionTakenDesc == null)
		{
			actionTakenDesc="";
		}else{
			if(actionTakenDesc.equalsIgnoreCase("Yes")){
				actionTakenDesc="Y";	
			}else if(actionTakenDesc.equalsIgnoreCase("No")) {
				actionTakenDesc="N";
			}
		}
		
		String[] obArry = {
				empNumber,
				absentFrom,
				absentTo,
				actionTakenDesc
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPLongAbsentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Chlp.Transaction.Employee Long Leave Details.Show");
		
		return "show"; // Forward name

	}
	
}
