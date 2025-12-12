package controller.rsm.transaction.dgNonApproval;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.rsm.transaction.agentDGDeclaration.AgentDGDeclarationEBean;
import model.rsm.transaction.dgNonApproval.DGNonApprovalEBean;
import model.rsm.transaction.dgNonApproval.IDGNonApprovalSBeanGeneric;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DGNonApprovalAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IDGNonApprovalSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> activeStatusList;
	
	public ArrayList<CntCombo> getActiveStatusList() {
		return activeStatusList;
	}
	public void setActiveStatusList(ArrayList<CntCombo> activeStatusList) {
		this.activeStatusList = activeStatusList;
	}

	private ArrayList<CntCombo> packingList;
	
	private DGNonApprovalEBean bean;
	
	private ArrayList<CntCombo> mailSentStatusList;
	
	public ArrayList<CntCombo> getMailSentStatusList() {
		return mailSentStatusList;
	}
	public void setMailSentStatusList(ArrayList<CntCombo> mailSentStatusList) {
		this.mailSentStatusList = mailSentStatusList;
	}
	public DGNonApprovalEBean getBean() {
		return bean;
	}
	public void setBean(DGNonApprovalEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getPackingList() {
		return packingList;
	}
	public void setPackingList(ArrayList<CntCombo> packingList) {
		this.packingList = packingList;
	}

	private boolean flag = false;
	

	
	public DGNonApprovalAction() {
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
		
		activeStatusList = new ArrayList<CntCombo>();
		activeStatusList.add(new CntCombo("Yes", "Yes"));
		activeStatusList.add(new CntCombo("No", "No"));
		
		packingList = new ArrayList<CntCombo>();
		packingList.add(new CntCombo("-", "-"));
		packingList.add(new CntCombo("I", "I"));
		packingList.add(new CntCombo("II", "II"));
		packingList.add(new CntCombo("III", "III"));
		
		mailSentStatusList = new ArrayList<CntCombo>();
		mailSentStatusList.add(new CntCombo("No", "No"));
		mailSentStatusList.add(new CntCombo("Yes", "Yes"));

				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IDGNonApprovalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DGNonApprovalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDGNonApprovalSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		04-May-2012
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
//		String[] obArry = {	sesInfo.getUserInfo().getUser_id()};
//		
//		
//		if(obArry.length == 0){
//			@SuppressWarnings("rawtypes")
//			ArrayList ret = (ArrayList) objLocalRemote.show("SM");
//			if (ret != null) {
//				ControllerUtil.setShowPageGridData(request,null,ret,DGShiftingEBean.class.getName());
//			}
//		}
//		else{
//			
//			@SuppressWarnings("rawtypes")
//			ArrayList ret = (ArrayList) objLocalRemote.show("");
//			if (ret != null) {
//				ControllerUtil.setShowPageGridData(request,null,ret,DGShiftingEBean.class.getName());
//			}
//		}
		
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.Non Approval Notice.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
 		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Rsm.Transaction.Non Approval Notice.Add");		

		return "add";
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((DGNonApprovalAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		
		
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((DGNonApprovalAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.Non Approval Notice.Add");
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
        
		String pk = (String) request.getParameter("pk");
		String[] pks = pk.split(",");
		
		
		DGShiftingEBean dgShiftingEBean = new DGShiftingEBean();
		dgShiftingEBean.setVcn(pks[0]);
		dgShiftingEBean.setImdg_un_no(pks[1]);
		dgShiftingEBean.setCa_code_pcs(pks[2]);
		if(pks.length == 3)
			dgShiftingEBean.setCa_code_agent("");
		else 
			dgShiftingEBean.setCa_code_agent(pks[3]);
		
		Object obj = objLocalRemote.getByValuesDGNonApprovalEBean(dgShiftingEBean);
		DGNonApprovalEBean dgNonApprovalEBean;
		if(obj == null){ //new
			DGShiftingEBean ret = (DGShiftingEBean) objLocalRemote.getByValuesDGShiftingEBean(dgShiftingEBean);
		    dgNonApprovalEBean = dgShiftingEBeanToDGNonApprovalEBean(ret);
		}else{
			dgNonApprovalEBean = (DGNonApprovalEBean)obj ;
		}
		
		if (actn != null)
		{
			((DGNonApprovalAction) actn).setBean(dgNonApprovalEBean);			
		}
		ControllerUtil.setPageName(request, "Rsm.Transaction.Non Approval Notice.Edit");
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		04-May-2012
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
			bean = ((DGNonApprovalAction) actn).getBean();
		}
		
		if(request.getParameter("task").equals("editSave")){
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String mailBy = "By " + sesInfo.getUserInfo().getUser_id();
			bean.setMail_sent_history(mailBy);
		}
		
		DGNonApprovalEBean dgNonApprovalEBean = (DGNonApprovalEBean)objLocalRemote.addOrUpdate(bean);
		
		ControllerUtil.setPageSuccessMessage(request,"Non Approval Notice Modified Successfully");
		
		if(dgNonApprovalEBean.getMail_sent_history().length() > 0){
			request.getSession().setAttribute("nonApprovalMailSent", "<tr><td><font color='blue'>Already Mail Sent</font></td><td>" + dgNonApprovalEBean.getMail_sent_history() + "</td></tr>");
		}else{
			request.getSession().setAttribute("nonApprovalMailSent", " ");
		}
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		04-May-2012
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
	* Date of Creation:		20-APR-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		04-May-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,DGShiftingEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((DGNonApprovalAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			if(this.flag == false){ 
				
				if (bean.getAgent_email_id().trim().length() > 0) {
					boolean validEmail = checkEmail(bean.getAgent_email_id());
					if(!validEmail){
						addFieldError("bean.agent_email_id","Provide a valid Email id");
						found = true;
					}
					
				}
				
				if (bean.getFire_n_safety_dept_email_id().trim().length() > 0) {
					boolean validEmail = checkEmail(bean.getFire_n_safety_dept_email_id());
					if(!validEmail){
						addFieldError("bean.fire_n_safety_dept_email_id","Provide a valid Email id");
						found = true;
					}
					
				}
				
				if (bean.getMarine_dept_email_id().trim().length() > 0) {
					boolean validEmail = checkEmail(bean.getMarine_dept_email_id());
					if(!validEmail){
						addFieldError("bean.marine_dept_email_id","Provide a valid Email id");
						found = true;
					}
					
				}
			}
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
				
				ControllerUtil.setPageName(request, "Rsm.Transaction.Non Approval Notice.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "Rsm.Transaction.Non Approval Notice.Add");		
			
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
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String pk = (String) request.getParameter("pk");
		Object ret = objLocalRemote.delete(pk);

		if (((String[]) ret)[0].equals("success")) {

			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {

			ArrayList al = new ArrayList();
			al.add("EMS Load");
			al.add("Error:" + ((String[]) ret)[1]);
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);

		}

		return show(request, response, actn);
		
	}
	
	DGNonApprovalEBean dgShiftingEBeanToDGNonApprovalEBean(DGShiftingEBean dgShiftingEBean){
		DGNonApprovalEBean dgNonApprovalEBean = new DGNonApprovalEBean();
		dgNonApprovalEBean = new DGNonApprovalEBean();
	    dgNonApprovalEBean.setVcn(dgShiftingEBean.getVcn());
	    dgNonApprovalEBean.setImdg_un_no(dgShiftingEBean.getImdg_un_no());
	    dgNonApprovalEBean.setCa_code_pcs(dgShiftingEBean.getCa_code_pcs());
	    dgNonApprovalEBean.setCa_code_agent(dgShiftingEBean.getCa_code_agent());
	    dgNonApprovalEBean.setMail_sent("-");

		return dgNonApprovalEBean;
	}
	
	public String filteredShow(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {
		//
		String columns = "vcn,imdg_code_or_page_no,imdg_un_no,ca_code_pcs,ca_code_agent,approval_marine_dept";
		
		String[] columnsName = columns.split(",");
		String[] columnsValue = new String[columnsName.length];
		
		int size = columnsValue.length;
		for(int i = 0; i < size; i++){
			columnsValue[i] = request.getParameter(columnsName[i]+ "_rs");
			if(columnsValue[i] == null){
				columnsValue[i] = "";
			}
		}
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(columnsName, columnsValue);

		if (ret != null) {
			 //
			ControllerUtil.setShowPageGridData(request,null,ret,DGShiftingEBean.class.getName());
		}
		
		//
		ControllerUtil.setPageName(request, "Rsm.Transaction.Non Approval Notice.Show");
		
		return "show"; 

	}
	
	public boolean checkEmail(String email)
	{
		String regex = "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*(\\.[_A-Za-z0-9-]+)";
		// Set the email pattern string
		Pattern p = Pattern.compile(regex);
		// Match the given string with the pattern
		Matcher m = p.matcher(email);
		// check whether match is found
		boolean matchFound = m.matches();
		if (matchFound)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
}

