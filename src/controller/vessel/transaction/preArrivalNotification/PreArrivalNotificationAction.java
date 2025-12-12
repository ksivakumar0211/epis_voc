/*********************************************************************
*
* File Name:				BowTypeAction.java 
* Date of Creation:		    23-APR-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Country Page's request 
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package controller.vessel.transaction.preArrivalNotification;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;

import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.preArrivalNotification.IPreArrivalNotificationSBeanGeneric;
import model.vessel.transaction.preArrivalNotification.PreArrivalNotificationEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PreArrivalNotificationAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 1L;
	private static final String ADD_PAGE_NAME="Vessel.Master.Pre-Arrival Notification.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Master.Pre-Arrival Notification.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Master.Pre-Arrival Notification.Show";
	
	IPreArrivalNotificationSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> preArrivalNotiFlagDesc;
	private ArrayList<CntCombo> insuranceDocRcvFlagDesc;
	private ArrayList<CntCombo> mvMtFlagDesc;
	
	private PreArrivalNotificationEBean bean;
	
	public PreArrivalNotificationAction() {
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
		
		preArrivalNotiFlagDesc = new ArrayList<CntCombo>();
		
		preArrivalNotiFlagDesc.add(new CntCombo("Y", "Yes"));
		preArrivalNotiFlagDesc.add(new CntCombo("N", "No"));
		
		
		insuranceDocRcvFlagDesc = new ArrayList<CntCombo>();
		
		insuranceDocRcvFlagDesc.add(new CntCombo("Y", "Yes"));
		insuranceDocRcvFlagDesc.add(new CntCombo("N", "No"));
				
		mvMtFlagDesc = new ArrayList<CntCombo>();
		
		mvMtFlagDesc.add(new CntCombo("T", "MT"));
		mvMtFlagDesc.add(new CntCombo("V", "MV"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPreArrivalNotificationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PreArrivalNotificationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPreArrivalNotificationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vesselNo= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no", request);
		String preArrivalNoti= ControllerUtil.getFieldValueFrmFilteredSearch("preArrivalNotiFlagDesc",request);
		String preArrivalNotiDt= ControllerUtil.getFieldValueFrmFilteredSearch("pre_arrival_notf_date_s",request);
		String insuranceDocRcv= ControllerUtil.getFieldValueFrmFilteredSearch("insuranceDocRcvFlagDesc",request);
		String insuranceDocRcvDt = ControllerUtil.getFieldValueFrmFilteredSearch("insurance_doc_receive_date_s",request);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				preArrivalNoti,
				preArrivalNotiDt,
				insuranceDocRcv,
				insuranceDocRcvDt,
				sesInfo.getUserInfo().getSelectedZoneID() // Priyanka added as per instruction of suvashish da @ 03.04.2013 //
			 };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PreArrivalNotificationEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-APR-2012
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
	* Method Name:			addSave
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((PreArrivalNotificationAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Pre-Arrival Notification Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((PreArrivalNotificationAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		PreArrivalNotificationEBean ret = (PreArrivalNotificationEBean) objLocalRemote.getByPK(strPK);
		
		String vsslclssfcd=ret.getClassf_cd();
		String picd=ret.getPi_cd();
		
		Object param[]={vsslclssfcd,picd};
		Object retn[]=(Object[]) objLocalRemote.getValue(param);
		
		ret.setClassf_detail(retn[0].toString());
		ret.setPi_detail(retn[1].toString());
		
		
		if (actn != null)
		{
			((PreArrivalNotificationAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-APR-2012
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
			bean = ((PreArrivalNotificationAction) actn).getBean();
		}
		PreArrivalNotificationEBean oldBean = (PreArrivalNotificationEBean) objLocalRemote.getByPK(bean.getVessel_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Pre-Arrival Notification Modified Successfully");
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
	* Date of Creation:		20-APR-2012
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
	* Date of Creation:		20-APR-2012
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
			ControllerUtil.setShowPageGridData(request,null,ret,PreArrivalNotificationEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		20-APR-2012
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
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((PreArrivalNotificationAction) actn).getBean();
		}

		if (bean != null) {
			
			if(bean.getPre_arrival_notf_flag()!=null)
			{
				if(bean.getPre_arrival_notf_flag().equalsIgnoreCase("Y"))
				{
					chkFldErrMsg = ValidateUtil.chkFld(bean.getPre_arrival_notf_date_s(),"Pre arrival Notification Date","MD");
					if (chkFldErrMsg != null) 
					{
						addFieldError("bean.pre_arrival_notf_date_s",chkFldErrMsg);
						found = true;
					}
				}
			}
			
			if(bean.getInsurance_doc_receive_flag()!=null)
			{
				if(bean.getInsurance_doc_receive_flag().equalsIgnoreCase("Y"))
				{
					chkFldErrMsg = ValidateUtil.chkFld(bean.getInsurance_doc_receive_date_s(),"Insurance Document Received Date","MD");
					if (chkFldErrMsg != null) 
					{
						addFieldError("bean.insurance_doc_receive_date_s",chkFldErrMsg);
						found = true;
					}
				}
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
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
	* Method Name:			lookupVslNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		
		// Priyanka added as per instruction of suvashish da @ 03.04.2013 :starts //
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVslNo(new Object[]{params,zoneId});
		
		// Priyanka added as per instruction of suvashish da @ 03.04.2013 :ends //
		
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVslClassification
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupVslClassification(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<PreArrivalNotificationEBean> ret = (ArrayList<PreArrivalNotificationEBean>) objLocalRemote.lookupVslClassification(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PreArrivalNotificationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPIDoc
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPIDoc(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupPIDoc(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PreArrivalNotificationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public ArrayList<CntCombo> getPreArrivalNotiFlagDesc() {
		return preArrivalNotiFlagDesc;
	}
	public void setPreArrivalNotiFlagDesc(ArrayList<CntCombo> preArrivalNotiFlagDesc) {
		this.preArrivalNotiFlagDesc = preArrivalNotiFlagDesc;
	}
	public ArrayList<CntCombo> getInsuranceDocRcvFlagDesc() {
		return insuranceDocRcvFlagDesc;
	}
	public void setInsuranceDocRcvFlagDesc(
			ArrayList<CntCombo> insuranceDocRcvFlagDesc) {
		this.insuranceDocRcvFlagDesc = insuranceDocRcvFlagDesc;
	}
	public PreArrivalNotificationEBean getBean() {
		return bean;
	}
	public void setBean(PreArrivalNotificationEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getMvMtFlagDesc() {
		return mvMtFlagDesc;
	}
	public void setMvMtFlagDesc(ArrayList<CntCombo> mvMtFlagDesc) {
		this.mvMtFlagDesc = mvMtFlagDesc;
	}
	
}// End of Class.


