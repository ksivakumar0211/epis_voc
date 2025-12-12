package controller.portOperation.transaction.changeOfCargoOwnership;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.application.agentIndent.ICHLPAgentIndentSBeanGeneric;
import model.portOperation.transaction.cargoChargeAssessmentEntry.CargoChargeAssessmentEntryHeaderEBean;
import model.portOperation.transaction.cargoRelease.CargoReleaseEBean;
import model.portOperation.transaction.changeOfCargoOwnership.ChangeOfCargoOwnershipEBean;
import model.portOperation.transaction.changeOfCargoOwnership.IChangeOfCargoOwnershipSBeanGeneric;
import model.portOperation.transaction.changeOfCargoOwnership.IaEaViewEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;

import controller.portOperation.transaction.cargoRelease.CargoReleaseAction;
import controller.portOperation.transaction.igm.IGMAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ChangeOfCargoOwnershipAction extends CommonActionHandler{

	IChangeOfCargoOwnershipSBeanGeneric objLocalRemote = null;
	private ChangeOfCargoOwnershipEBean bean;

	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Change Of Cargo Ownership.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Change Of Cargo Ownership.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Change Of Cargo Ownership.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Change Of Cargo Ownership.Show";
	
	public ChangeOfCargoOwnershipAction() {
		super();
		objLocalRemote = getSBean();
	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.changeOfCargoOwnership.IChangeOfCargoOwnershipSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IChangeOfCargoOwnershipSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ChangeOfCargoOwnershipSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IChangeOfCargoOwnershipSBeanGeneric) obj;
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
		//String ownership_change_id = request.getParameter("ownership_change_id_rs");
		String ia_ea_no = request.getParameter("ia_ea_no_rs");
		String item_no = request.getParameter("item_no_rs");
		String purpose = request.getParameter("purpose_rs");
		String change_date_s = request.getParameter("change_date_s_rs");
		String from_agent_cd = request.getParameter("from_agent_cd_rs");
		String to_agent_cd = request.getParameter("to_agent_cd_rs");
		
		/*if(ownership_change_id == null)
		{
			ownership_change_id = "";
		}*/
		if(ia_ea_no == null)
		{
			ia_ea_no = "";
		}
		if(item_no == null)
		{
			item_no = "";
		}
		if(purpose == null)
		{
			purpose = "";
		}
		if(change_date_s == null)
		{
			change_date_s = "";
		}
		if(from_agent_cd == null)
		{
			from_agent_cd = "";
		}
		if(to_agent_cd == null)
		{
			to_agent_cd = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				//ownership_change_id,
				ia_ea_no,
				item_no,
				purpose,
				change_date_s,
				from_agent_cd,
				to_agent_cd,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ChangeOfCargoOwnershipEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Transaction.Change Of Cargo Ownership.Show");
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		01-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
	/*	String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
		ControllerUtil.setShowPageGridData(request,null,ret,CargoChargeAssessmentEntryHeaderEBean.class.getName());*/
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
		
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		ChangeOfCargoOwnershipEBean ret = (ChangeOfCargoOwnershipEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((ChangeOfCargoOwnershipAction) actn).setBean(ret);			
		}		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPcpl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpIAEA(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpIAEA(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, IaEaViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpFromAgent
	* Date of Creation:		01-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpFromAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpFromAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpFromAgent
	* Date of Creation:		01-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpToAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpToAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		01-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-JUN-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,ChangeOfCargoOwnershipEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((ChangeOfCargoOwnershipAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		Object ret = objLocalRemote.add(bean);
		
//		if (ret == null)
//		{
//			((ChangeOfCargoOwnershipAction) actn).setBean(null);
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Change of Cargo Ownership Added Successfully - "+((String[])ret)[1]);
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error ");
		}

		((ChangeOfCargoOwnershipAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		02-AUG-2011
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
			bean = ((ChangeOfCargoOwnershipAction) actn).getBean();
		}		
		
		ChangeOfCargoOwnershipEBean oldBean = (ChangeOfCargoOwnershipEBean) objLocalRemote.getByPK(bean.getOwnership_change_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Change Of Cargo Ownership Modified Successfully");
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
	* Method Name:			delete
	* Date of Creation:		03-AUG-2012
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
				al.add("Change Of Cargo Ownership Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Change Of Cargo Ownership");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		
		
		return show(request,response,actn);
		
	}
	
	public IChangeOfCargoOwnershipSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IChangeOfCargoOwnershipSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ChangeOfCargoOwnershipEBean getBean() {
		return bean;
	}

	public void setBean(ChangeOfCargoOwnershipEBean bean) {
		this.bean = bean;
	}
	
	
}
