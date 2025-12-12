/*********************************************************************
*
* File  Name:				LineAction.java 
* Date of Creation:		    23-JUL-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Owing Railway Master's request 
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


package controller.railwayOperation.master.line;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.master.line.ILineSBeanGeneric;
import model.railwayOperation.master.line.LineEBean;
import model.railwayOperation.master.sideType.SideEBean;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class LineAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	ILineSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	
	private LineEBean bean;
	
	public LineAction() {
		super();	
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		23-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		
		delFlagDesc.add(new CntCombo("Y", "No"));
		delFlagDesc.add(new CntCombo("N", "Yes"));		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		23-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.ILineSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILineSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LineSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILineSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Railway Operation.Master.Line.Add");		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		23-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((LineAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Line Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((LineAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Railway Operation.Master.Line.Add");		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String userID = sesInfo.getUserInfo().getUser_id();					  
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(userID);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LineEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, "Railway Operation.Master.Line.Show");		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		23-JUL-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,LineEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		LineEBean ret = (LineEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((LineAction) actn).setBean(ret);			
		}
		
		ControllerUtil.setPageName(request, "Railway Operation.Master.Line.Edit");		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		23-JUL-2012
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
			bean = ((LineAction) actn).getBean();
		}
		
		LineEBean oldBean = (LineEBean) objLocalRemote.getByPK(bean.getLine_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Line Modified Successfully");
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
	* Date of Creation:		23-JUL-2012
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
	* Date of Creation:		23-JUL-2012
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
	* Date of Creation:		23-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Line.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((LineAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Line Number' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLine_no(),"Line Number","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.line_no",chkFldErrMsg);
				found = true;
			}
			/* 'Line Number' Field validation Ends */	
			
			/* 'Line Description' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLine_desc(),"Line Description","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.line_desc",chkFldErrMsg);
				found = true;
			}
			/* 'Line Description' Field validation Ends */
			
			/* 'Side' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSide_cd(),"Side","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.side_cd",chkFldErrMsg);
				found = true;
			}
			/* 'Side' Field validation Ends */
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
				ControllerUtil.setPageName(request, "Railway Operation.Master.Line.Add");		
			}
			else
			{
				ControllerUtil.setPageName(request, "Railway Operation.Master.Line.Edit");		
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
	 * Method Name: 			lookupSide 
	 * Date of Creation:        23-JUL-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Side.
	 * 
	 ********************************************************************/

	public String lookupSide(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("unused")
		String paramLists = (String) request.getParameter("paramLists");
		// this paramLists contains the comma seperated paramLists value

		@SuppressWarnings("rawtypes")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupSide(paramLists);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						SideEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	public LineEBean getBean() {
		return bean;
	}

	public void setBean(LineEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

}
