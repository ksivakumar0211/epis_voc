package controller.containerOperations.master.sicalSAPPartyMapping;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.master.sicalSAPPartyMapping.ISicalSAPPartyMappingSBeanGeneric;
import model.containerOperations.master.sicalSAPPartyMapping.SicalSAPPartyMappingEBean;
import model.util.SessionInfo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class SicalSAPPartyMappingAction extends CommonActionHandler{
	
	private static final String  ADD_PAGE_NAME="Container Operation.Master.Sical SAP Party Mapping.Add";
	private static final String  SHOW_PAGE_NAME="Container Operation.Master.Sical SAP Party Mapping.Show";
	private static final String  EDIT_PAGE_NAME="Container Operation.Master.Sical SAP Party Mapping.Edit";

	ISicalSAPPartyMappingSBeanGeneric objLocalRemote = null;
	private SicalSAPPartyMappingEBean bean;
	
	public SicalSAPPartyMappingAction(){
		super();
		objLocalRemote = getSBean();
	}
	
	private ISicalSAPPartyMappingSBeanGeneric getSBean(){
		Object obj = null;
		try{
			obj = ControllerUtil.getGenericSessionBean("SicalSAPPartyMappingSBean");
		}catch(Exception e){
			e.printStackTrace();
		}
		return (ISicalSAPPartyMappingSBeanGeneric)obj;
	}
	
	public String add(HttpServletRequest request, HttpServletResponse response, Object actn){
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return ControllerUtil.multiEntrySetForward(request, "add"); 
	}
	
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		if (actn != null)
			bean = ((SicalSAPPartyMappingAction) actn).getBean();
		
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = null;
		ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			((SicalSAPPartyMappingAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,"Sical SAP Party Mapping Added Successfully");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error : "+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		12-SEPT-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String sical_party_cd = request.getParameter("sical_party_cd_rs");
		String sical_party_name = request.getParameter("sical_party_name_rs");
		String sical_sap_party_cd = request.getParameter("sical_sap_party_cd_rs");
		String remarks = request.getParameter("remarks_rs");
		
		
		if(sical_party_cd == null)
		{
			sical_party_cd = "";
		}
		if(sical_party_name == null)
		{
			sical_party_name = "";
		}
		if(sical_sap_party_cd == null)
		{
			sical_sap_party_cd = "";
		}
		if(remarks == null)
		{
			remarks = "";
		}
		

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				sical_party_cd,
				sical_party_name,
				sical_sap_party_cd,
				remarks,
				
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,SicalSAPPartyMappingEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		12-SEPT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		
		SicalSAPPartyMappingEBean obj = (SicalSAPPartyMappingEBean) objLocalRemote.getByPK(strPKs);
		
		if (actn != null)
		{
			((SicalSAPPartyMappingAction) actn).setBean(obj);
		}
	    return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		12-SEPT-2011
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
			bean = ((SicalSAPPartyMappingAction) actn).getBean();
		}		
		
		SicalSAPPartyMappingEBean oldBean = (SicalSAPPartyMappingEBean) objLocalRemote.getByPK(bean.getSical_party_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Sical SAP Party Mapping Modified Successfully");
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
	* Method Name:			show
	* Date of Creation:		12-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
		
	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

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
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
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
			bean = ((SicalSAPPartyMappingAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			
			/* 'Sical Party Code' Field validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSical_party_cd(),"Sical Party Code","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.sical_party_cd",chkFldErrMsg);
				found = true;
			}
			/* 'Sical Party Code' Field validation Ends */
			
			/* 'Description' Field validation Starts */
		}	
		
		if (found)
		{	
		
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	public String lookUpParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpParty(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	public ISicalSAPPartyMappingSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ISicalSAPPartyMappingSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public SicalSAPPartyMappingEBean getBean() {
		return bean;
	}

	public void setBean(SicalSAPPartyMappingEBean bean) {
		this.bean = bean;
	}

	
}
