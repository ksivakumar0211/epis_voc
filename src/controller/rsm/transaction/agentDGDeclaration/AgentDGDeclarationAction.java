package controller.rsm.transaction.agentDGDeclaration;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.rsm.transaction.agentDGDeclaration.AgentDGDeclarationEBean;
import model.rsm.transaction.agentDGDeclaration.IAgentDGDeclarationSBeanGeneric;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class AgentDGDeclarationAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IAgentDGDeclarationSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> pollutantFlagsList;
	private ArrayList<CntCombo> dgDeclarationFlagsList;
	private ArrayList<CntCombo> packingList;
	private AgentDGDeclarationEBean bean;
	private boolean flag = false;
	
	public ArrayList<CntCombo> getDgDeclarationFlagsList() {
		return dgDeclarationFlagsList;
	}
	public void setDgDeclarationFlagsList(ArrayList<CntCombo> dgDeclarationFlagsList) {
		this.dgDeclarationFlagsList = dgDeclarationFlagsList;
	}

	
	
	
	public ArrayList<CntCombo> getPackingList() {
		return packingList;
	}
	public void setPackingList(ArrayList<CntCombo> packingList) {
		this.packingList = packingList;
	}
	
	
	public ArrayList<CntCombo> getPollutantFlagsList() {
		return pollutantFlagsList;
	}
	public void setPollutantFlagsList(ArrayList<CntCombo> pollutantFlagsList) {
		this.pollutantFlagsList = pollutantFlagsList;
	}


	
	public AgentDGDeclarationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		14-May-2012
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
		
		pollutantFlagsList = new ArrayList<CntCombo>();
		pollutantFlagsList.add(new CntCombo("-", "-"));
		pollutantFlagsList.add(new CntCombo("Y", "Yes"));
		pollutantFlagsList.add(new CntCombo("N", "No"));
		
		packingList = new ArrayList<CntCombo>();
		packingList.add(new CntCombo("-", "-"));
		packingList.add(new CntCombo("I", "I"));
		packingList.add(new CntCombo("II", "II"));
		packingList.add(new CntCombo("III", "III"));
		
		dgDeclarationFlagsList = new ArrayList<CntCombo>();
		dgDeclarationFlagsList.add(new CntCombo("Y", "Yes"));
		dgDeclarationFlagsList.add(new CntCombo("N", "No"));
			
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IAgentDGDeclarationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("AgentDGDeclarationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IAgentDGDeclarationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		14-May-2012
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
//				ControllerUtil.setShowPageGridData(request,null,ret,AgentDGDeclarationEBean.class.getName());
//			}
//		}
//		else{
//			
//			@SuppressWarnings("rawtypes")
//			ArrayList ret = (ArrayList) objLocalRemote.show("");
//			if (ret != null) {
//				ControllerUtil.setShowPageGridData(request,null,ret,AgentDGDeclarationEBean.class.getName());
//			}
//		}
		
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.Agent DG Document.Show");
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
		ControllerUtil.setPageName(request, "Rsm.Transaction.Agent DG Document.Add");		

		return "add";
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public AgentDGDeclarationEBean getBean() {
		return bean;
	}
	public void setBean(AgentDGDeclarationEBean bean) {
		this.bean = bean;
	}
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((AgentDGDeclarationAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
//		String portID = sesInfo.getUserInfo().getSelected_port_cd();

		
		
		ControllerUtil.setAuditInfo(request, bean);
	
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Agent DG Document Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((AgentDGDeclarationAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.Agent DG Document.Add");
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-May-2012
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
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		AgentDGDeclarationEBean ret = (AgentDGDeclarationEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
		{
			((AgentDGDeclarationAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Rsm.Transaction.Agent DG Document.Edit");
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		14-May-2012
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
			bean = ((AgentDGDeclarationAction) actn).getBean();
		}
		String[] pksArray = {bean.getVcn(), bean.getImdg_code_or_page_no(), bean.getImdg_un_no()};
		
		AgentDGDeclarationEBean oldBean = (AgentDGDeclarationEBean) objLocalRemote.getByPK(pksArray);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Agent DG Document Modified Successfully");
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
	* Date of Creation:		14-May-2012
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
	* Date of Creation:		14-May-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,AgentDGDeclarationEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		14-May-2012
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
			bean = ((AgentDGDeclarationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			if(this.flag == false){ 
				
				if (bean.getImdg_code_or_page_no() == null || bean.getImdg_code_or_page_no().trim().length() <= 0) {
					addFieldError("bean.imdg_code_or_page_no","IMDG Code or Page No is required");
					found = true;
				}
				
				if (bean.getImdg_un_no() == null || bean.getImdg_un_no().trim().length() <= 0) {
					addFieldError("bean.imdg_un_no","UN No is required");
					found = true;
				}
				
				if (bean.getVcn() == null || bean.getVcn().trim().length() <= 0) {
					addFieldError("bean.vcn","VCN is required");
					found = true;
				}
				
				if (bean.getCa_code() == null || bean.getCa_code().trim().length() == 0) {
					addFieldError("bean.ca_code","Consignment (substance) is required");
					found = true;
				}
				
			}
			
			//integer validation imdg_code_or_page_no
			try{
				if (bean.getImdg_code_or_page_no().trim().length() > 0 && Integer.parseInt(bean.getImdg_code_or_page_no()) <= 0)
				{
					addFieldError("bean.imdg_code_or_page_no","Put positive integer value ");
					found = true;
				}
			}
			catch(Exception ex){
				addFieldError("bean.imdg_code_or_page_no","Put positive integer value");
				found = true;
			}
			
			//integer validation imdg_un_no
			try{
				 if (bean.getImdg_un_no().trim().length() > 0 && Integer.parseInt(bean.getImdg_un_no()) <= 0 ) 
				 {
					addFieldError("bean.imdg_un_no","Put positive integer value ");
					found = true;
				 }
			}
			catch(Exception ex){
				addFieldError("bean.imdg_un_no","Put positive integer value");
				found = true;
			}
			
					
			if(!found && pageName.toLowerCase().equals("add") )
			{				
				Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
				if (dupPKYes){					
					addFieldError("bean.imdg_code_or_page_no","IMDG Code - " + bean.getImdg_code_or_page_no() + " with UN No - " + bean.getImdg_un_no() + "  already exists");
					found = true;
				}
			}
			/* Field validation Ends */
			
			
			if(!found && pageName.toLowerCase().equals("add") )
			{				
				Boolean dupPKYes = objLocalRemote.duplicatePK(bean);
				if (dupPKYes){					
					addFieldError("bean.imdg_code_or_page_no","VCN - " + bean.getVcn() + ", IMDG Code - " + bean.getImdg_code_or_page_no() + " with UN No - " + bean.getImdg_un_no() + "  already exists");
					found = true;
				}
			}
			/* Field validation Ends */
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
				
				ControllerUtil.setPageName(request, "Rsm.Transaction.Agent DG Document.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "Rsm.Transaction.Agent DG Document.Add");		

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
	* Date of Creation:		14-May-2012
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
		if(pkValArry.length > 0)
		{
			int i = 0;
			while(stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}		
		
		Object ret = objLocalRemote.delete(pkValArry);

		if (((String[]) ret)[0].equals("success")) {

			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {

			ArrayList al = new ArrayList();
			al.add("Phone Load");
			al.add("Error:" + ((String[]) ret)[1]);
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);

		}

		return show(request, response, actn);
		
	}
	
	public String filteredShow(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {
		//
		String columns = "vcn,imdg_code_or_page_no,imdg_un_no,class_value,packing_group,risk_label,ems_no,mfag_table_no";
		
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
			ControllerUtil.setShowPageGridData(request,null,ret,AgentDGDeclarationEBean.class.getName());
		}
		
		//
		ControllerUtil.setPageName(request, "Rsm.Transaction.Agent DG Document.Show");
		
		return "show"; 

	}
	
	public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateVCNLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentVcnIndentVWEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}

