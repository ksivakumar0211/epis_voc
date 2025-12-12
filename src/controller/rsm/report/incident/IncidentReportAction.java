package controller.rsm.report.incident;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.TreeSet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.rsm.transaction.agentDGDeclaration.AgentDGDeclarationEBean;
import model.rsm.transaction.incidentEntry.IncidentBean;
import model.rsm.transaction.incidentEntry.IncidentEntryEBean;

import model.rsm.master.emergencyPhoneNo.EmergencyPhoneNoEBean;
import model.rsm.report.incident.IIncidentReportSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class IncidentReportAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IIncidentReportSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> reportStatusList;
	
	public ArrayList<CntCombo> getReportStatusList() {
		return reportStatusList;
	}
	public void setReportStatusList(ArrayList<CntCombo> reportStatusList) {
		this.reportStatusList = reportStatusList;
	}

	private IncidentEntryEBean bean;
	private boolean flag = false;
	
	public IncidentReportAction() {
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
		
		reportStatusList = new ArrayList<CntCombo>();
		reportStatusList.add(new CntCombo("Yes", "Yes"));
		reportStatusList.add(new CntCombo("No", "No")); 
			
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
	
	private IIncidentReportSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("IncidentReportSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IIncidentReportSBeanGeneric) obj;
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
//				ControllerUtil.setShowPageGridData(request,null,ret,IncidentReportEBean.class.getName());
//			}
//		}
//		else{
//			
//			@SuppressWarnings("rawtypes")
//			ArrayList ret = (ArrayList) objLocalRemote.show("");
//			if (ret != null) {
//				ControllerUtil.setShowPageGridData(request,null,ret,IncidentReportEBean.class.getName());
//			}
//		}
		
		
		ControllerUtil.setPageName(request, "Rsm.Report.Incident.Show");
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
		
		ControllerUtil.multiEntryCleanForMultiEntryLookup(request);// M.E.LOV. ************************
// 		showForAdd(request, response);
		ControllerUtil.setPageName(request, "Rsm.Report.Incident.Add");		

//		return "add";
		return ControllerUtil.multiEntrySetForward(request, "edit"); // M.E. ************************
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public IncidentEntryEBean getBean() {
		return bean;
	}
	public void setBean(IncidentEntryEBean bean) {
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
			bean = ((IncidentReportAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
//		String portID = sesInfo.getUserInfo().getSelected_port_cd();

		
		
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Incident Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((IncidentReportAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Rsm.Report.Incident.Add");
		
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
		
		ControllerUtil.multiEntryCleanForMultiEntryLookup(request);// M.E.LOV. ************************
		
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		IncidentEntryEBean ret = (IncidentEntryEBean) objLocalRemote.getByPK(pkValArry);
		IncidentBean ib=(IncidentBean)objLocalRemote.getConsignment(pkValArry[1],pkValArry[0]);
		if(ib!=null)
		{
			ret.setCa_code_agent(ib.getCa_code_agent());
			ret.setCa_code_pcs(ib.getCa_code_pcs());
		}
		if (actn != null)
		{
			((IncidentReportAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, "Rsm.Report.Incident.Edit");
		
		return ControllerUtil.multiEntrySetForward(request, "edit"); // M.E. ************************
//		return "edit";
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
		
		// Log Sheet List
		@SuppressWarnings("rawtypes")
		ArrayList incidentEntryEBeans = ControllerUtil.multiEntryCollectAll("emails_grid_id",request);// M.E. ************************
		
		TreeSet<String> emailIdsSet = new TreeSet<String>();
		for(int i = 0; i < incidentEntryEBeans.size(); i++){
			IncidentEntryEBean incidentEntryEBean = (IncidentEntryEBean)incidentEntryEBeans.get(i);
			if(incidentEntryEBean.getEmail_ids().length() > 0)
				emailIdsSet.add(incidentEntryEBean.getEmail_ids());
		}
		ArrayList<String> emailIds = new ArrayList <String>(emailIdsSet);
		String emails = "";
		for(String emailId:emailIds){
			emails = emails + emailId + ";";
		}
		
		if (actn != null)
		{
			bean = ((IncidentReportAction) actn).getBean();
		}
		
		if(emails.trim().length() > 0){
			bean.setEmail_ids(emails);
		}
		
		String[] pksArray = {bean.getVcn(), bean.getImdg_un_no()};
		
		IncidentEntryEBean oldBean = (IncidentEntryEBean) objLocalRemote.getByPK(pksArray);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request, "Incident Report Modified Successfully");
			if((bean.getIs_reported().equals("Yes")) && (emails.trim().length() > 0)){
				ControllerUtil.setPageSuccessMessage(request, "Incident Reported to " + emails);
			}
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, "Rsm.Report.Incident.Edit");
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
			ControllerUtil.setShowPageGridData(request,null,ret,IncidentEntryEBean.class.getName());
		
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
			bean = ((IncidentReportAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			if(this.flag == false){ 
				
								
				if (bean.getImdg_un_no() == null || bean.getImdg_un_no().trim().length() <= 0) {
					addFieldError("bean.imdg_un_no","UN No is required");
					found = true;
				}
				
				if (bean.getVcn() == null || bean.getVcn().trim().length() <= 0) {
					addFieldError("bean.vcn","VCN is required");
					found = true;
				}
				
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
			
			
			//date
			try{
				 if (bean.getIncident_date_s().trim().length()== 0 ) 
				 {
					addFieldError("bean.incident_date_s","Put Incident Date");
					found = true;
				 }
				 
				 if (bean.getIncident_date_s().trim().length()> 0 ) 
				 {
					 if(bean.getIncident_date().getTime() > System.currentTimeMillis()){
						 addFieldError("bean.incident_date_s","Future Date-Time selected ?");
						 found = true;
					 }
				 }
			}
			catch(Exception ex){
				addFieldError("bean.incident_date_s","Put positive integer value");
				found = true;
			}
			
			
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
				
				ControllerUtil.setPageName(request, "Rsm.Report.Incident.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "Rsm.Report.Incident.Add");		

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
		String columns = "vcn,imdg_code_or_page_no,imdg_un_no,incident_date";
		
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
			ControllerUtil.setShowPageGridData(request,null,ret,IncidentEntryEBean.class.getName());
		}
		
		//
		ControllerUtil.setPageName(request, "Rsm.Report.Incident.Show");
		
		return "show"; 

	}
	
	public String multiLookupEmailIds(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		Object ob = ControllerUtil.adjustMultiEntryLookup("lookup_EmailIds", new String[]{"email_id","person_name","phone_no","dept_name"},
				EmergencyPhoneNoEBean.class, actn, "emails_grid_id", request);
		Object[] obArry = (Object[])ob;
		boolean openLookup = (Boolean)obArry[0];
		
		if(openLookup)
		{
			@SuppressWarnings("rawtypes")
			ArrayList emails = ControllerUtil.multiEntryCollectAll("emails_grid_id",request);// M.E. ************************
			
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.multiLookupEmailIds(emails);
			
			ControllerUtil.setLookupResult(request, response, ret, EmergencyPhoneNoEBean.class.getName());
			return "mlookup";
		} else {
			
			@SuppressWarnings("rawtypes")
			ArrayList resultList = (ArrayList)obArry[1];
			  
			for(int ctr = 0; ctr < resultList.size(); ctr++)
			{
				EmergencyPhoneNoEBean emergencyPhoneNoEBean = (EmergencyPhoneNoEBean)resultList.get(ctr);
				
				IncidentEntryEBean incidentEntryEBean = new IncidentEntryEBean();
				
				incidentEntryEBean.setEmail_ids(emergencyPhoneNoEBean.getEmail_id());
//				incidentEntryEBean.setPerson_name(emergencyPhoneNoEBean.getPerson_name());
				
				
				ControllerUtil.multiEntryAddEdit(actn,incidentEntryEBean,"emails_grid_id",request,
						IncidentEntryEBean.class.getName(),null,null,null);// M.E.
				
				Thread.sleep(50);	
			}// End of For Loop
		}
//		Thread.sleep(1000);	
		String[] gridIds={"emails_grid_id"};
		String[] ebeanClassName={IncidentEntryEBean.class.getName()};
				
			  
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
}

