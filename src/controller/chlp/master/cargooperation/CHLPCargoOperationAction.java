/*********************************************************************
*
* File Name:				CHLPCargoOperationAction.java
* Date of Creation:		    23-AUG-2012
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

package controller.chlp.master.cargooperation;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.cargooperation.CHLPCargoOperationEBean;
import model.chlp.master.cargooperation.CHLPCargoOperationPK;
import model.chlp.master.cargooperation.ICHLPCargoOperationSBeanGeneric;
import model.portOperation.master.cargo.CargoEBean;
import model.util.SessionInfo;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class CHLPCargoOperationAction extends CommonActionHandler {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8396418757849089574L;
	
	ICHLPCargoOperationSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> actDeactFlagDesc;
    private CHLPCargoOperationEBean bean;
    
	private final String ADD_PAGE = "CHD-Call Point Operation.Master.Cargo Operation For Manning Scale.Add";
	private final String EDIT_PAGE = "CHD-Call Point Operation.Master.Cargo Operation For Manning Scale.Edit";
	private final String SHOW_PAGE = "CHD-Call Point Operation.Master.Cargo Operation For Manning Scale.Show";
    


	public CHLPCargoOperationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();	
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {
		actDeactFlagDesc = new ArrayList<CntCombo>();
		
		actDeactFlagDesc.add(new CntCombo("N", "Yes"));
		actDeactFlagDesc.add(new CntCombo("Y", "No"));
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.master.cargooperation.ICHLPCargoOperationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICHLPCargoOperationSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CHLPCargoOperationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICHLPCargoOperationSBeanGeneric)obj;
	}

	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-AUG-2012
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
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry[0]);

		if (ret != null) {
			   ControllerUtil.setShowPageGridData(request,null,ret,CHLPCargoOperationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; // Forward name				
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-AUG-2012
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
	 * @return the bean
	 */
	public CHLPCargoOperationEBean getBean() {
		return bean;
	}

	/**
	 * @param bean the bean to set
	 */
	public void setBean(CHLPCargoOperationEBean bean) {
		this.bean = bean;
	}

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CHLPCargoOperationAction) actn).getBean();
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
			ControllerUtil.setPageErrorMessage(request,
					"The specified Cargo Operation for Manning Scale already exists with Operation : "+ ((Object[]) ret)[1]);
		} else if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Operation for Manning Scale Added Successfully");			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		((CHLPCargoOperationAction) actn).setBean(null);

		ControllerUtil.setPageName(request, ADD_PAGE);

		showForAdd(request, response);

		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		
		CHLPCargoOperationEBean ret = (CHLPCargoOperationEBean) objLocalRemote.getByPK(strPK);
				
		if (actn != null)
		{
			String dustIndicator=ret.getDust_ind();
			if(dustIndicator == null || dustIndicator.length() < 0) ret.setDust_ind("false");else{ if(dustIndicator.equalsIgnoreCase("Y"))	ret.setDust_ind("true");else ret.setDust_ind("false");}
			
			((CHLPCargoOperationAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE);
		return "edit";		
	}

	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if(actn != null){
			bean = ((CHLPCargoOperationAction) actn).getBean();
		}

		CHLPCargoOperationEBean oldBean = (CHLPCargoOperationEBean) objLocalRemote.getByPK(bean.getOperation_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Operation for Manning Scale Modified Successfully");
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
	 * Method Name: 			lookupCargoType
	 * Date of Creation:        23-AUG-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Cargo Code Description.
	 * 
	 ********************************************************************/
	public String lookupCargoType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateCargoTypeLookup();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CargoEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		23-AUG-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPCargoOperationEBean.class.getName());
		
		return "add"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		23-AUG-2012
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
	* Date of Creation:		23-AUG-2012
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
	* Date of Creation:		23-AUG-2012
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
		String chkFldErrMsg;
		if (actn != null)
		{
			bean = ((CHLPCargoOperationAction) actn).getBean();
		}
		if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			
			/* 'Type of Cargo' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargoDesc(),"Type of Cargo","M");			
			if (chkFldErrMsg != null) {
				addFieldError("bean.cargoDesc",chkFldErrMsg);
				found = true;
			}						
			/* 'Type of Cargo' Field validation Ends */
			
			/* 'Type of Operation' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getOperation_desc(),"Type of Operation","M");			
			if (chkFldErrMsg != null) {
				addFieldError("bean.operation_desc",chkFldErrMsg);
				found = true;
			}						
			/* 'Type of Operation' Field validation Starts */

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
