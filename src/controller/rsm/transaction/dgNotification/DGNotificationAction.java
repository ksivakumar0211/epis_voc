package controller.rsm.transaction.dgNotification;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import model.rsm.transaction.agentDGDeclaration.AgentDGDeclarationEBean;
import model.rsm.transaction.dgNotification.IDGNotificationSBeanGeneric;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DGNotificationAction extends CommonActionHandler{
	
	/**
	 * constant
	 */
	private static final long serialVersionUID = 1L;

	IDGNotificationSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> activeStatusList;
	private ArrayList<CntCombo> notifyStatusList;
	
	private ArrayList<CntCombo> locationMasterList;
	private ArrayList<CntCombo> importOrexportTypes;
	
	public ArrayList<CntCombo> getImportOrexportTypes() {
		return importOrexportTypes;
	}
	public void setImportOrexportTypes(ArrayList<CntCombo> importOrexportTypes) {
		this.importOrexportTypes = importOrexportTypes;
	}
	public ArrayList<CntCombo> getLocationMasterList() {
		return locationMasterList;
	}
	public void setLocationMasterList(ArrayList<CntCombo> locationMasterList) {
		this.locationMasterList = locationMasterList;
	}
	public ArrayList<CntCombo> getNotifyStatusList() {
		return notifyStatusList;
	}
	public void setNotifyStatusList(ArrayList<CntCombo> notifyStatusList) {
		this.notifyStatusList = notifyStatusList;
	}
	public ArrayList<CntCombo> getActiveStatusList() {
		return activeStatusList;
	}
	public void setActiveStatusList(ArrayList<CntCombo> activeStatusList) {
		this.activeStatusList = activeStatusList;
	}

	private ArrayList<CntCombo> packingList;
	
	private DGShiftingEBean bean;
	
	public ArrayList<CntCombo> getPackingList() {
		return packingList;
	}
	public void setPackingList(ArrayList<CntCombo> packingList) {
		this.packingList = packingList;
	}

	private boolean flag = false;
	

	
	public DGNotificationAction() {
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
		
		notifyStatusList = new ArrayList<CntCombo>();
		notifyStatusList.add(new CntCombo("Yes", "Yes"));
		notifyStatusList.add(new CntCombo("No", "No")); 
		
		activeStatusList = new ArrayList<CntCombo>();
		activeStatusList.add(new CntCombo("Yes", "Yes"));
		activeStatusList.add(new CntCombo("No", "No"));
		
		packingList = new ArrayList<CntCombo>();
		packingList.add(new CntCombo("-", "-"));
		packingList.add(new CntCombo("I", "I"));
		packingList.add(new CntCombo("II", "II"));
		packingList.add(new CntCombo("III", "III"));

		importOrexportTypes = new ArrayList<CntCombo>();
		importOrexportTypes.add(new CntCombo("import", "import"));
		importOrexportTypes.add(new CntCombo("export", "export"));
				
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
	
	private IDGNotificationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DGNotificationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDGNotificationSBeanGeneric) obj;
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
		
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.DG Notification.Show");
			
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
		ControllerUtil.setPageName(request, "Rsm.Transaction.DG Notification.Add");		

		return "add";
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public DGShiftingEBean getBean() {
		return bean;
	}
	public void setBean(DGShiftingEBean bean) {
		this.bean = bean;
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
			bean = ((DGNotificationAction) actn).getBean();
			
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
		
		((DGNotificationAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.DG Notification.Add");
		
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
		
		ControllerUtil.setPageName(request, "Rsm.Transaction.DG Notification.Edit");
		String pk = (String) request.getParameter("pk");
		String[] pks = pk.split(",");
		
		
		DGShiftingEBean dgShiftingEBean = new DGShiftingEBean();
		dgShiftingEBean.setVcn(pks[0]);
		dgShiftingEBean.setImdg_un_no(pks[1]);
		dgShiftingEBean.setCa_code_pcs(pks[2]);
		if(pks.length == 3 )
			dgShiftingEBean.setCa_code_agent("");
		else 
			dgShiftingEBean.setCa_code_agent(pks[3]);
		
		DGShiftingEBean ret = (DGShiftingEBean) objLocalRemote.getByValues(dgShiftingEBean);
		
		if (actn != null)
		{
			((DGNotificationAction) actn).setBean(ret);			
		}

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
			bean = ((DGNotificationAction) actn).getBean();
		}
		
		DGShiftingEBean oldBean = (DGShiftingEBean) objLocalRemote.getByValues(bean);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		
		if((!bean.getActive_notification().equals("Yes")) 
				&& (bean.getNotify_status().equals("Yes"))  
				&& ((String) request.getParameter("task")).equals("editSave")){
			bean.setNotify_status("No");
		}
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			if(bean.getActive_notification().equals("Yes")){
				ControllerUtil.setPageSuccessMessage(request,"Activated Successfully");
			}else{
				ControllerUtil.setPageSuccessMessage(request,"DG Notification Modified Successfully");
			}
			
			if((bean.getActive_notification().equals("Yes")) && (bean.getNotify_status().equals("Yes"))  && ((String) request.getParameter("task")).equals("editSave")){
				String alertMsg = "<b><font color='red'>Dangerous Good Found  and Activated Successfully!</b> </font>" + 
						"<br>VCN - " + bean.getVcn() +
						", UN NO - " + bean.getImdg_un_no() + 
						"<br><b>Alert Mail sent to " + bean.getEmail_ids() + "</b>";
				ControllerUtil.setPageSuccessMessage(request, alertMsg);
			}
		}else{		
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		
		if(bean != null){
			if((bean.getActive_notification().equals("Yes")) && (bean.getNotify_status().equals("Yes"))  && ((String) request.getParameter("task")).equals("editSave")){
				ControllerUtil.setPageName(request, "Rsm.Transaction.DG Notification.Edit");
				ArrayList al = new ArrayList();
				String alertMsg = "<b><font color='red'>Dangerous Good Found  and Activated!</b> </font>" + 
						"<br>VCN - " + bean.getVcn() +
						"<br>UN NO - " + bean.getImdg_un_no() + 
						"<br><b>Alert Mail sent to " + bean.getEmail_ids() + "</b>";
				al.add(alertMsg);
				//ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			}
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
			bean = ((DGNotificationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			if(this.flag == false){ 
						
						if (bean.getImport_or_export().trim().length() == 0) {
								addFieldError("bean.import_or_export","Select import or export type");
								found = true;
						}
						
						if (bean.getApproval_marine_dept()!= null && bean.getApproval_marine_dept().trim().length() > 0) {
							addFieldError("bean.vcn","Already approval status updated!");
							found = true;
					   }
			}
			
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
				
				ControllerUtil.setPageName(request, "Rsm.Transaction.DG Notification.Edit");
				if(pageName.equals("add"))
					ControllerUtil.setPageName(request, "Rsm.Transaction.DG Notification.Add");		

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
	
	public String lookupLocationMaster(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		ArrayList ret = (ArrayList) objLocalRemote.getAllLocationMaster();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup";
	}
	
	public String filteredShow(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception {
		//
		String columns = "vcn,imdg_code_or_page_no,imdg_un_no,ca_code_pcs,ca_code_agent,active_notification,notify_status";
		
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
		ControllerUtil.setPageName(request, "Rsm.Transaction.DG Notification.Show");
		
		return "show"; 

	}
}

