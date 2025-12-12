package controller.portOperation.master.containerLoad;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.portOperation.master.containerLoad.IContainerLoadSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ContainerLoadAction  extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	IContainerLoadSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	private ContainerLoadEBean bean;
	private boolean flag = false;

	private static final String  ADD_PAGE_NAME="Port Operation.Master.PCS Container Load.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Master.PCS Container Load.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Master.PCS Container Load.Show";
	
	public ContainerLoadAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-APR-2012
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
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.master.containerLoad.IContainerLoadSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IContainerLoadSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ContainerLoadSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IContainerLoadSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
	
		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id()};
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerLoadEBean.class.getName());
		}
		/*
		 * Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		 */
		//ControllerUtil.setPageName(request, "Port Operation.Master.Container Load.Show");
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		/*
		 * Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		 */
		
		
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String ctr_load_cd = request.getParameter("ctr_load_cd_rs");
		String ctr_load_desc = request.getParameter("ctr_load_desc_rs");
		String delFlagDesc = request.getParameter("delFlagDesc_rs");
		
		if(ctr_load_cd == null)
		{
			ctr_load_cd = "";
		}
		if(ctr_load_desc == null)
		{
			ctr_load_desc = "";
		}
		if(delFlagDesc == null)
		{
			delFlagDesc = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				ctr_load_cd,
				ctr_load_desc,
				delFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerLoadEBean.class.getName());
		}
		// Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		 
		//ControllerUtil.setPageName(request, "Port Operation.Master.Container Load.Show");
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
	    // Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
				

		// Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		 
		//ControllerUtil.setPageName(request, "Port Operation.Master.Container Load.Add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
	    // Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		//String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id()};
		//Object[] user ={param,sesInfo.getUserInfo().getLastLoginDate()};

		Object[] user = { //sesInfo.getUserInfo().getUser_id(),
				/* Hard Code Start */
				"A0001",
				/* Hard Code Start */
				
				sesInfo.getUserInfo().getLastLoginDate() };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerLoadEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ContainerLoadAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		//bean.setCreated_by("A0001");
		//bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Container Load Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((ContainerLoadAction) actn).setBean(null);
		
		// Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		 
		//ControllerUtil.setPageName(request, "Port Operation.Master.Container Load.Add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
	    // Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start

		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		ContainerLoadEBean ret = (ContainerLoadEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((ContainerLoadAction) actn).setBean(ret);			
		}
		
		// Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		 
		//ControllerUtil.setPageName(request, "Port Operation.Master.Container Load.Edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
	    // Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start

		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		26-APR-2012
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
			bean = ((ContainerLoadAction) actn).getBean();
		}
		ContainerLoadEBean oldBean = (ContainerLoadEBean) objLocalRemote.getByPK(bean.getCtr_load_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Container Load Modified Successfully");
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
	* Method Name:			formValidate
	* Date of Creation:		26-APR-2012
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
			this.setFlag(true);
			return validateAddEdit(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Container Load.  
	*
	********************************************************************/
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((ContainerLoadAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Container Load Code' Field validation Starts */
			if(this.flag == false){ // Validation Happens only during AddSave
				
				if (bean.getCtr_load_cd() == null || bean.getCtr_load_cd().length() <= 0) {
					addFieldError("bean.ctr_load_cd","Container Load Code is required.");
					found = true;
				}else{				
					Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
					if (dupPKYes){					
						addFieldError("bean.ctr_load_cd","Container Load Code already exists.");
						found = true;
					}
				}
				
			}
			/* 'Container Load Code' Field validation Ends */
			
			/* 'Container Load Type Name' Field validation Starts */
			if (bean.getCtr_load_desc() == null || bean.getCtr_load_desc().length() <= 0) {
				addFieldError("bean.ctr_load_desc","Container Load Type Name is required.");
				found = true;
			}
			/* 'Container Load Type Name' Field validation Ends */
			
			/* 'Priority Sequence' Field validation Ends */
			if(!bean.getCmb_srl_no().equals("")){
			if(bean.getCmb_srl_no() != null || bean.getCmb_srl_no().length() != 0){
				try
				{
					Integer srlNo = Integer.parseInt(bean.getCmb_srl_no().toString());
					if(srlNo < 0)
					{
						addFieldError("bean.cmb_srl_no", "Please Enter a positive Priority Sequence number");
						found = true;
					}
				}
				catch(Exception ex)
				{
					addFieldError("bean.cmb_srl_no", "Priority Sequence is a Numeric Field");
					found = true;
				}
			}
			}
			/* 'Priority Sequence' Field validation Ends */
			
		}
		
		// Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		
//		if(pageName.equals("add"))
//			ControllerUtil.setPageName(request, "Port Operation.Master.Container Load.Add");
//		else
//			ControllerUtil.setPageName(request, "Port Operation.Master.Container Load.Edit");
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
	    // Modified By Ayan As per Instruction of Suman Da @ 09/08/2012 : Start
		
		
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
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
	* Method Name:			delete
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}		
		
		String[] pk = {pkValArry[0]};
		
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				
				ArrayList al = new ArrayList();
				al.add("Container Load Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Container Load");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		
		
		return show(request,response,actn);
		
	}
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		26-APR-2012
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

	//Getter And Setter Methods
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public ContainerLoadEBean getBean() {
		return bean;
	}

	public void setBean(ContainerLoadEBean bean) {
		this.bean = bean;
	}
	
	public boolean isFlag() {
		return flag;
	}
	
	public void setFlag(boolean flag) {
		this.flag = flag;
	}
	
	public IContainerLoadSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IContainerLoadSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}
	//Getter And Setter Methods
}
