package controller.containerOperations.master.linerPartyMapping;

import java.util.ArrayList;
import java.util.Hashtable;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.master.linerPartyMapping.ILinerPartyMappingSBeanGeneric;
import model.containerOperations.master.linerPartyMapping.LinerPartyMappingEBean;
import model.util.SessionInfo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class LinerPartyMappingAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;

	private static final String  ADD_PAGE_NAME="Container Operation.Master.Liner Party Mapping.Add";
	private static final String  SHOW_PAGE_NAME="Container Operation.Master.Liner Party Mapping.Show";
	private static final String  EDIT_PAGE_NAME="Container Operation.Master.Liner Party Mapping.Edit";
	
	ILinerPartyMappingSBeanGeneric objLocalRemote = null;
	private LinerPartyMappingEBean bean;
	
	public LinerPartyMappingAction(){
		super();
		objLocalRemote = getSBean();
	}
	
	private ILinerPartyMappingSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LinerPartyMappingSBean");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return (ILinerPartyMappingSBeanGeneric) obj;
	}
	
	
	public String add(HttpServletRequest request, HttpServletResponse response, Object actn){
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return ControllerUtil.multiEntrySetForward(request, "add"); 
	}
	
	
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		if (actn != null)
			bean = ((LinerPartyMappingAction) actn).getBean();
		bean.setSical_line_name(bean.getSap_line_name());
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = null;
		ret = objLocalRemote.add(bean);
		
		if (ret == null)
		{
			((LinerPartyMappingAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,"Liner Party Mapping Added Successfully");
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error ");
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		08-MAY-2012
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
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		
		LinerPartyMappingEBean obj = (LinerPartyMappingEBean) objLocalRemote.getByPK(strPKs);
		
		if (actn != null)
		{
			((LinerPartyMappingAction) actn).setBean(obj);
		}
	    return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-AUG-2011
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
			bean = ((LinerPartyMappingAction) actn).getBean();
		}		
		bean.setSical_line_name(bean.getSap_line_name());
		LinerPartyMappingEBean oldBean = (LinerPartyMappingEBean) objLocalRemote.getByPK(bean.getSical_line_code());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Liner Party Mapping Modified Successfully");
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
	* Method Name:			filteredShow
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String sical_line_code = request.getParameter("sical_line_code_rs");
		String party_cd = request.getParameter("party_cd_rs");
		String sap_line_cd = request.getParameter("sap_line_cd_rs");
		String sap_paying_party_cd = request.getParameter("sap_paying_party_cd_rs");
		String sap_line_name = request.getParameter("sap_line_name_rs");
		String sap_paying_party_name = request.getParameter("sap_paying_party_name_rs");
		
		if(sical_line_code == null)
		{
			sical_line_code = "";
		}
		if(party_cd == null)
		{
			party_cd = "";
		}
		if(sap_line_cd == null)
		{
			sap_line_cd = "";
		}
		if(sap_paying_party_cd == null)
		{
			sap_paying_party_cd = "";
		}
		if(sap_line_name == null)
		{
			sap_line_name = "";
		}
		if(sap_paying_party_name == null)
		{
			sap_paying_party_name = "";
		}

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				sical_line_code,
				party_cd,
				sap_line_cd,
				sap_paying_party_cd,
				sap_line_name,
				sap_paying_party_name,
				
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,LinerPartyMappingEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name

	}
	
	public String lookUpLine(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLine(null);
		
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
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
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {

		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((LinerPartyMappingAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSical_line_code(),"Old Line Code","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.sical_line_code",chkFldErrMsg);
				found = true;
			}
			else
			{
				if(pageName.equals("add"))
				{
				Boolean val = objLocalRemote.duplicateSicalLineCd(bean);
				if(val){
//					String str = ("Sical Line Code ("+bean.getSical_line_code()+ ") should be Unique");
					//String str = ValidateUtil.getValidateErrorMessage(bean.getSical_line_code(), "Old Line Code", "UNIQUE");
					addFieldError("bean.sical_line_code", "Old Line Code already exists.");
					found = true;
					}else{
						String ln = bean.getSical_line_code().substring(0, 2);
						if(!ln.equalsIgnoreCase("LN") && ln != "LN"){
							addFieldError("bean.sical_line_code", "Old Line Code must begin with LN");
							found = true;
						}
					}
				}
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSap_paying_party_cd(),"New Paying Party Code","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.sap_paying_party_cd",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSap_line_cd(),"New Line Code","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.sap_line_cd",chkFldErrMsg);
				found = true;
			}
			
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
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
			// End.
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}


	public LinerPartyMappingEBean getBean() {
		return bean;
	}

	public void setBean(LinerPartyMappingEBean bean) {
		this.bean = bean;
	}

	public ILinerPartyMappingSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ILinerPartyMappingSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	
	
}
