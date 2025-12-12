package controller.agent.master.registration;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentBankDetailsEBean;
import model.agent.master.registration.AgentSignatoryDetailsEBean;
import model.agent.master.registration.IAgentRegistrationSBeanGeneric;
import controller.common.pageControl.CntCombo;

import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;
import model.agent.master.registration.AgentRegistrationEBean;
import model.agent.master.vesselProfile.VesselProfileEBean;

import model.portOperation.master.configuration.TabDetPCSEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.vesselType.VesselTypeEBean;

public class AgentRegistrationAction extends CommonActionHandler{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IAgentRegistrationSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> accountLockCmb;
	private ArrayList<CntCombo> ediPaymentCmb;
	
	
	private AgentRegistrationEBean bean;
	private AgentBankDetailsEBean agentBankDetailsEBean;
	private AgentSignatoryDetailsEBean agentSignatoryDetailsEBean;
	
	
	public AgentRegistrationAction() {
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
		accountLockCmb = new ArrayList<CntCombo>(); 
		accountLockCmb.add(new CntCombo("U", "Un Locked"));
		accountLockCmb.add(new CntCombo("L", "Locked"));
		
		
		statusFlagDesc = new ArrayList<CntCombo>();
		statusFlagDesc.add(new CntCombo("N", "Yes"));
		statusFlagDesc.add(new CntCombo("Y", "No"));
		
		ediPaymentCmb = new ArrayList<CntCombo>();
		ediPaymentCmb.add(new CntCombo("Y", "Yes"));
		ediPaymentCmb.add(new CntCombo("N", "No"));
		
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IAgentRegistrationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AgentRegistrationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAgentRegistrationSBeanGeneric) obj;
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
		

		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,AgentRegistrationEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, "Agent.Master.Registration.Show Page");
		
		return "show"; // Forward name
	}
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		

		String agent_nm=(request.getParameter("agent_nm_rs") == null)?"" : request.getParameter("agent_nm_rs");
		String place=(request.getParameter("place_rs") == null)?"" : request.getParameter("place_rs");
		String city=(request.getParameter("city_rs") == null)?"" : request.getParameter("city_rs");
		String tel_no1=(request.getParameter("tel_no1_rs") == null)?"" : request.getParameter("tel_no1_rs");
		String mail_id=(request.getParameter("mail_id_rs") == null)?"" : request.getParameter("mail_id_rs");
		String statusFlagDesc=(request.getParameter("statusFlagDesc_rs") == null)?"" : request.getParameter("statusFlagDesc_rs");
		String cont_person_nm=(request.getParameter("cont_person_nm_rs") == null)?"" : request.getParameter("cont_person_nm_rs");
		
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				agent_nm,
				place,
				city,
				tel_no1,
				mail_id,
				statusFlagDesc,
				cont_person_nm,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,AgentRegistrationEBean.class.getName());
		ControllerUtil.setPageName(request, "Agent.Master.Registration.Show Page");
		return "show";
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
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, "Agent.Master.Registration.Add Page");
		
		AgentRegistrationEBean agentRegistrationEBean = new AgentRegistrationEBean();
		
		return ControllerUtil.multiEntrySetForward(request, "add");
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
			bean = ((AgentRegistrationAction) actn).getBean();			
		}
		
		/********************************
		 * MULTI ENTRY START
		 ********************************/
		//Container
		ArrayList agentBankDtlList = ControllerUtil.multiEntryCollectAll("agentBankDtl_grid_id",request);// M.E. ************************
		bean.setAgentBankDetailsEBean(agentBankDtlList);
		
		//Conventional
		ArrayList agentSignatoryDtlList = ControllerUtil.multiEntryCollectAll("agentSignatoryDtl_grid_id",request);// M.E. ************************
		bean.setAgentSignatoryDetailsEBean(agentSignatoryDtlList);

		/********************************
		 * MULTI ENTRY END
		 ********************************/
		

		/*SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelected_port_cd();	*/	
		
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());
		/* Hard Code End */
		
        Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Agent Added Successfully");
			
			ControllerUtil.multiEntryClean(request);
			((AgentRegistrationAction) actn).setBean(null);
			
			return show(request,response,actn);			
		} 
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);

			ControllerUtil.setPageName(request, "Agent.Master.Registration.Add Page");
			return "add"; // Forward name
		}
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
		
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		AgentRegistrationEBean ret = (AgentRegistrationEBean) objLocalRemote.getByPK(new String[]{pkValArry[0]});
			
		if (actn != null)
		{
			((AgentRegistrationAction) actn).setBean(ret);
			
			
		}
		
		/* Detail Part - Record Fetching Start. */
		
		ArrayList agentBankDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAgentBankDetailsEBean().toArray(), AgentBankDetailsEBean.class.getName());
		ArrayList agentSignatoryDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAgentSignatoryDetailsEBean().toArray(), AgentSignatoryDetailsEBean.class.getName());
		
		
		
		ret.setAgentBankDetailsEBean(null);
		ret.setAgentSignatoryDetailsEBean(null);
		
		if (ret != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"agentBankDtl_grid_id",agentBankDtlList,AgentBankDetailsEBean.class.getName());			
			ControllerUtil.setShowPageGridData(request,"agentSignatoryDtl_grid_id",agentSignatoryDtlList,AgentSignatoryDetailsEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("agentBankDtl_grid_id", request, agentBankDtlList,actn);// M.E. ************************
		ControllerUtil.multiEntryArrangeAll("agentSignatoryDtl_grid_id", request, agentSignatoryDtlList,actn);// M.E. ************************
		
		
		ControllerUtil.setPageName(request, "Agent.Master.Registration.Edit Page");
		
		/* Open Edit Page in View Mode Only when		 * 
		 * Status will be either any of the following
		 * 
		 * P -> Pending
		 * A -> Approved
		 * R -> Rejected
		 * 
		 * 
		if(ret.getStatus().equals("P") || ret.getStatus().equals("A") || ret.getStatus().equals("R"))
		{*/
			//ControllerUtil.setPageName(request, "Transaction.Shipping Note Application.View");
			//ControllerUtil.enableViewMode(request);				
			/*}*/
		return ControllerUtil.multiEntrySetForward(request, "edit");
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
		
		
		
		if (actn != null)
		{
			bean = ((AgentRegistrationAction) actn).getBean();
		}		
		
		objLocalRemote.getByPK(new String[]{bean.getParty_cd()});
		
		AgentRegistrationEBean oldBean = (AgentRegistrationEBean) objLocalRemote.getByPK(new String[]{bean.getParty_cd()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		/********************************
		 * MULTI ENTRY START
		 *********************************/
		
		
		ArrayList agentBankDetailsEBean = ControllerUtil.multiEntryCollectAll("agentBankDtl_grid_id",request);// M.E. ************************
		bean.setAgentBankDetailsEBean(agentBankDetailsEBean);

		
		ArrayList agentSignatoryDetailsEBean = ControllerUtil.multiEntryCollectAll("agentSignatoryDtl_grid_id",request);// M.E. ************************
		bean.setAgentSignatoryDetailsEBean(agentSignatoryDetailsEBean);

		/********************************
		 * MULTI ENTRY END
		 *********************************/			

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Agent Modified Successfully");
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
	********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
//	/*********************************************************************
//	*
//	* Method Name:			showForAdd
//	* Date of Creation:		02-MAY-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
//	* Outputs:				java.lang.String
//	* Purpose:				Show records in add page in this session by this User
//	*
//	********************************************************************/
//	private String showForAdd(HttpServletRequest request,
//			HttpServletResponse response) throws Exception {
//
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		Object[] user = { //sesInfo.getUserInfo().getId(),
//				/* Hard Code Start */
//				"A0001",
//				/* Hard Code Start */
//				
//				sesInfo.getUserInfo().getLastLoginDate() };
//		
//
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
//		
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,AgentRegistrationEBean.class.getName());
//		
//		return "add"; // Forward name
//	}
	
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
		if (vTask != null && vTask.equals("onOkClickForAgentBankDtlOnAddPage"))
		{
			ControllerUtil.setPageName(request, "Agent.Master.Registration.Add Page");
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.equals("onOkClickForAgentSignatoryDtlOnAddPage"))
		{
			ControllerUtil.setPageName(request, "Agent.Master.Registration.Add Page");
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
	* Date of Creation:		02-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Agent.   
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		String chkFldErrMsg=null;
		boolean found = false;
		if (actn != null)
		{
			bean = ((AgentRegistrationAction) actn).getBean();
			agentBankDetailsEBean=((AgentRegistrationAction) actn).getAgentBankDetailsEBean();
		}
		if (bean != null&&agentBankDetailsEBean!=null) {/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Agent Name' Field validation Starts */
			if (bean.getAgent_nm() == null || bean.getAgent_nm().length() <= 0) {
				addFieldError("bean.agent_nm","Agent Name is required.");
				found = true;
			}
			if(agentBankDetailsEBean.getLicense_from_s()!=null && agentBankDetailsEBean.getLicense_to_s()!=null)
			{
			chkFldErrMsg = ValidateUtil.chkFld(agentBankDetailsEBean.getLicense_from(),"License Valid From"," DT$LUD",agentBankDetailsEBean.getLicense_to(),"License Valid To"); 
			if (chkFldErrMsg != null) { addFieldError("agentBankDetailsEBean.license_from_s",chkFldErrMsg);
			ControllerUtil.setActiveTag(request, "1");
			
					found = true;
			}
			
			}
			if(agentBankDetailsEBean.getBg_valid_from_s()!=null && agentBankDetailsEBean.getBg_valid_to_s()!=null)
			{
		
			chkFldErrMsg = ValidateUtil.chkFld(agentBankDetailsEBean.getBg_valid_from(),"BG Valid From"," DT$LUD",agentBankDetailsEBean.getBg_valid_to(),"BG Valid To"); 
			if (chkFldErrMsg != null) { addFieldError("agentBankDetailsEBean.bg_valid_from_s",chkFldErrMsg);
			ControllerUtil.setActiveTag(request, "1");
					found = true;
					}
			
			}
			
			
		}
		
		
		if (found)
		{	
			try {
//				showForAdd(request, response);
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
	
	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	public AgentRegistrationEBean getBean() {
		return bean;
	}
	public void setBean(AgentRegistrationEBean bean) {
		this.bean = bean;
	}
	public AgentBankDetailsEBean getAgentBankDetailsEBean() {
		return agentBankDetailsEBean;
	}
	public void setAgentBankDetailsEBean(AgentBankDetailsEBean agentBankDetailsEBean) {
		this.agentBankDetailsEBean = agentBankDetailsEBean;
	}
	public AgentSignatoryDetailsEBean getAgentSignatoryDetailsEBean() {
		return agentSignatoryDetailsEBean;
	}
	public void setAgentSignatoryDetailsEBean(
			AgentSignatoryDetailsEBean agentSignatoryDetailsEBean) {
		this.agentSignatoryDetailsEBean = agentSignatoryDetailsEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAgentBankDtlOnAddPage
	* Date of Creation:		07-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Bank Detail Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForAgentBankDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "Agent.Master.Registration.Add Page");
		String ret = onOkClickForAgentBankDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAgentBankDtlOnEditPage
	* Date of Creation:		07-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Bank Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForAgentBankDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "Agent.Master.Registration.Edit Page");
		String ret = onOkClickForAgentBankDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForAgentBankDtl
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Agent Bank Details Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForAgentBankDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
	ControllerUtil.multiEntryDelete(actn, AgentBankDetailsEBean.class, "agentBankDtl_grid_id", "bean", request);//M.E.
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "agentBankDetailsEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Agent Bank Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Agent Bank Details");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		
		
		return ControllerUtil.multiEntryGetForward(request);
		
		
	}
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForAgentSignatoryDtl
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Agent Signatory Details Tab
	*
	********************************************************************/
	public String onGridDeleteClickForAgentSignatoryDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntryDelete(actn, AgentSignatoryDetailsEBean.class, "agentSignatoryDtl_grid_id", "bean", request);//M.E.
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "agentSignatoryDetailsEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Agent Signatory Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Agent Signatory Details");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "2");
		
		
		
		return ControllerUtil.multiEntryGetForward(request);
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAgentBankDtl
	* Date of Creation:		07-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForAgentBankDtlOnAddPage() and onOkClickForAgentBankDtlOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForAgentBankDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		agentBankDetailsEBean = ((AgentRegistrationAction) actn).getAgentBankDetailsEBean();
		
		String[] otherGridIds = {"agentSignatoryDtl_grid_id",};
		
		String[] otherEBeans = {AgentSignatoryDetailsEBean.class.getName()};
		
		
		
		/**
		 * Object actn, Object dep,
			String gridID, HttpServletRequest request,
			String detailPartBeanClassName, String dOFdFieldName,String[] otherGridIds,String[] otherEbeanClassName	
		 */
		ControllerUtil.multiEntryAddEdit(actn,agentBankDetailsEBean,"agentBankDtl_grid_id",request,
				AgentBankDetailsEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
		
		((AgentRegistrationAction) actn).setAgentBankDetailsEBean(null);
		
		ControllerUtil.setActiveTag(request, "1");
		
		/* Achintya Start - 22032012 */
		//request.setAttribute("READONLY_CONTAINER_NO", "false");
		/*Achintya End - 22032012 */
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
		
		
		
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAgentSignatoryDtlOnAddPage
	* Date of Creation:		07-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Bank Detail Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForAgentSignatoryDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, "Agent.Master.Registration.Add Page");
		String ret = onOkClickForAgentSingnatoryDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAgentSignatoryDtlOnEditPage
	* Date of Creation:		07-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Bank Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForAgentSignatoryDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, "Agent.Master.Registration.Edit Page");
		String ret = onOkClickForAgentSingnatoryDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAgentBankDtl
	* Date of Creation:		07-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for () and onOkClickForAgentBankDtlOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForAgentSingnatoryDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		agentSignatoryDetailsEBean = ((AgentRegistrationAction) actn).getAgentSignatoryDetailsEBean();
		
		String[] otherGridIds = {"agentBankDtl_grid_id",};
		String[] otherEBeans = {AgentBankDetailsEBean.class.getName()};
			
		ControllerUtil.multiEntryAddEdit(actn,agentSignatoryDetailsEBean,"agentSignatoryDtl_grid_id",request,
				AgentSignatoryDetailsEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
		
		((AgentRegistrationAction) actn).setAgentSignatoryDetailsEBean(null);
		
		ControllerUtil.setActiveTag(request, "2");
		
		/* Achintya Start - 22032012 */
		//request.setAttribute("READONLY_CONTAINER_NO", "false");
		/*Achintya End - 22032012 */
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAgentBankDtlOnAddPage
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForAgentBankDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "Agent.Master.Registration.Add Page");
		
		return onGridClickForAgentBankDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAgentBankDtlOnEditPage
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForAgentBankDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "Agent.Master.Registration.Edit Page");
		
		return onGridClickForAgentBankDtl(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAgentBankDtl
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForAgentBankDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((AgentRegistrationAction)actn).getAgentBankDetailsEBean(), "agentBankDtl_grid_id", "bean", "agentBankDetailsEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
	
		ControllerUtil.setPageName(request, "Agent.Master.Registration.View");
		//ControllerUtil.enableViewMode(request);
	
		
		String[] gridIds={"agentSignatoryDtl_grid_id"};
		String[] ebeanClassName={AgentSignatoryDetailsEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForAgentSignatoryDtlOnAddPage
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForAgentSignatoryDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "Agent.Master.Registration.Add Page");
		
		return onGridClickForAgentSignatoryDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAgentSignatoryDtlOnEditPage
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForAgentSignatoryDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, "Agent.Master.Registration.Edit Page");
		
		return onGridClickForAgentSignatoryDtl(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAgentSignatoryDtl
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForAgentSignatoryDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((AgentRegistrationAction)actn).getAgentSignatoryDetailsEBean(), "agentSignatoryDtl_grid_id", "bean", "agentSignatoryDetailsEBean", request);

		ControllerUtil.setActiveTag(request, "2");
		
	
		ControllerUtil.setPageName(request, "Agent.Master.Registration.View");
		//ControllerUtil.enableViewMode(request);
	
		
		String[] gridIds={"agentBankDtl_grid_id"};
		String[] ebeanClassName={AgentBankDetailsEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		08-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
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
		//if(pkValArry[1].equals("N"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				
				ArrayList al = new ArrayList();
				al.add("Agent Master Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Agent Master Application");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		}
		//else
		/*{
			ArrayList al = new ArrayList();
			al.add("Can't Delete Agent Master...");
//			al.add("Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}*/
		
		return show(request,response,actn);
	}
	/*********************************************************************
	 * 
	 * Method Name: 			lookupAgentCategory
	 * Date of Creation:        24-SEPTEMBER-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Vessel Type.
	 * 
	 ********************************************************************/

	public String lookupAgentCategory(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("unused")
		String paramLists = (String) request.getParameter("paramLists");
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAgentCategory();
		if (ret != null)
			try {
				// ControllerUtil.setLookupResult(request, response, ret);
				ControllerUtil.setLookupResult(request, response, ret,
						TabDetPCSEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	public ArrayList<CntCombo> getAccountLockCmb() {
		return accountLockCmb;
	}

	public void setAccountLockCmb(ArrayList<CntCombo> accountLockCmb) {
		this.accountLockCmb = accountLockCmb;
	}

	public IAgentRegistrationSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IAgentRegistrationSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getEdiPaymentCmb() {
		return ediPaymentCmb;
	}

	public void setEdiPaymentCmb(ArrayList<CntCombo> ediPaymentCmb) {
		this.ediPaymentCmb = ediPaymentCmb;
	}
	
	
}
