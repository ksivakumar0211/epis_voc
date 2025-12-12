package controller.finance.transaction.agentEDIActUnlock;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentBankDetailsEBean;
import model.agent.master.registration.AgentRegistrationEBean;
import model.agent.master.registration.AgentSignatoryDetailsEBean;
import model.finance.transaction.agentEDIActUnlock.AgentEDIActUnlockVwEBean;
import model.finance.transaction.agentEDIActUnlock.IAgentEDIActUnlockSBeanGeneric;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;

import controller.agent.master.registration.AgentRegistrationAction;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class AgentEDIActUnlockAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	//private AgentEDIActUnlockVwEBean bean;
	private AgentBankDetailsEBean bean;
	IAgentEDIActUnlockSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> accountLockDesc;
	
	public static String SHOW_PAGE_NAME = "Finance.Transaction.Agent EDI Account Unlock.Show Page";
	public static String EDIT_PAGE_NAME = "Finance.Transaction.Agent EDI Account Unlock.Edit Page";
	public AgentEDIActUnlockAction(){
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		16-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		accountLockDesc = new ArrayList<CntCombo>(); 
		accountLockDesc.add(new CntCombo("U", "Un Locked"));
		accountLockDesc.add(new CntCombo("L", "Locked"));
		
		return null;
	}
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		16-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				finance.transaction.agentEDIActUnlock.IAgentEDIActUnlockSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	public IAgentEDIActUnlockSBeanGeneric getSBean(){
		Object obj = null;
		try{
			obj = ControllerUtil.getGenericSessionBean("AgentEDIActUnlockSBean");
		}catch(Exception e){
			e.printStackTrace();
		}
		return (IAgentEDIActUnlockSBeanGeneric) obj;
	}
	
	public String show(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception{
		return "show";
	}
	
	public String filteredShow(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		String agent_bank_code = (request.getParameter("agent_bank_code_rs") == null)?"" : request.getParameter("agent_bank_code_rs");
		String party_cd = (request.getParameter("party_cd_rs") == null)?"" :request.getParameter("party_cd_rs");
		String agent_nm = (request.getParameter("agent_nm_rs") == null)?"" :request.getParameter("agent_nm_rs");
		String bank_name = (request.getParameter("bank_name_rs") == null)?"" :request.getParameter("bank_name_rs");
		String branch_name = (request.getParameter("branch_name_rs") == null)?"" :request.getParameter("branch_name_rs");
		String account_number = (request.getParameter("account_number_rs") == null)?"" :request.getParameter("account_number_rs");
		String agent_category = (request.getParameter("agent_category_rs") == null)?"" :request.getParameter("agent_category_rs");
		String account_lock = (request.getParameter("account_lock_rs") == null)?"" :request.getParameter("account_lock_rs");
		
		SessionInfo sessionInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry= {
				agent_bank_code,
				party_cd,
				agent_nm,
				bank_name,
				branch_name,
				account_number,
				agent_category,
				account_lock,
				sessionInfo.getUserInfo().getUser_id(),
				sessionInfo.getUserInfo().getSelectedZoneID()
		};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,AgentEDIActUnlockVwEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
		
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
		StringTokenizer stPkValues = new StringTokenizer(strPKs,",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0){
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		//AgentEDIActUnlockVwEBean ret = (AgentEDIActUnlockVwEBean) objLocalRemote.getByPK(strPKs);
		
		
		AgentBankDetailsEBean ret = (AgentBankDetailsEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
		
		if (actn != null)
		{
			((AgentEDIActUnlockAction) actn).setBean(ret);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		if(actn != null)
				{
					bean = ((AgentEDIActUnlockAction)actn).getBean();
				}
		
		AgentBankDetailsEBean oldBean = (AgentBankDetailsEBean) objLocalRemote.getByPK(new String[]{bean.getAgent_bank_code(),bean.getParty_cd()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request, "Agent EDI Account Unlocked Successfully");
		}else{
			ControllerUtil.setPageErrorMessage(request, "Error : " + ((String[])ret)[1]);
		}
		return show(request, response, actn);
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

	

/*	public AgentEDIActUnlockVwEBean getBean() {
		return bean;
	}

	public void setBean(AgentEDIActUnlockVwEBean bean) {
		this.bean = bean;
	}*/
	
	

	public IAgentEDIActUnlockSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public AgentBankDetailsEBean getBean() {
		return bean;
	}

	public void setBean(AgentBankDetailsEBean bean) {
		this.bean = bean;
	}

	public void setObjLocalRemote(IAgentEDIActUnlockSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getAccountLockDesc() {
		return accountLockDesc;
	}

	public void setAccountLockDesc(ArrayList<CntCombo> accountLockDesc) {
		this.accountLockDesc = accountLockDesc;
	}

	
}
