package controller.vessel.transaction.vesselEntryCertificate;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.transaction.preArrivalNotification.PreArrivalNotificationEBean;
import model.vessel.transaction.vesselEntryCertificate.EntryCertificateVesselVwEBean;
import model.vessel.transaction.vesselEntryCertificate.IVesselEntryCertificateSBeanGeneric;
import model.vessel.transaction.vesselEntryCertificate.VesselEntryCertificateEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class VesselEntryCertificateAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;

	IVesselEntryCertificateSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Vessel Entry Certificate.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Vessel Entry Certificate.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Entry Certificate.Show";
	
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> mvMtFlagDesc;
	private ArrayList<CntCombo> assessmentDuesFlagDesc;
	private ArrayList<CntCombo> preArrivalNotiFlagDesc;
	private ArrayList<CntCombo> insuranceCertFlagDesc;
	private ArrayList<CntCombo> cargoBallastFlagDesc;
	
	
	private VesselEntryCertificateEBean bean;
	
	public VesselEntryCertificateAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-MAY-2012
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
		
		mvMtFlagDesc = new ArrayList<CntCombo>();
		
		mvMtFlagDesc.add(new CntCombo("MT", "MT"));
		mvMtFlagDesc.add(new CntCombo("MV", "MV"));
		
		assessmentDuesFlagDesc = new ArrayList<CntCombo>();
		
		assessmentDuesFlagDesc.add(new CntCombo("N", "No"));
		assessmentDuesFlagDesc.add(new CntCombo("Y", "Yes"));
		
		preArrivalNotiFlagDesc = new ArrayList<CntCombo>();
		
		preArrivalNotiFlagDesc.add(new CntCombo("N", "No"));
		preArrivalNotiFlagDesc.add(new CntCombo("Y", "Yes"));
		
		insuranceCertFlagDesc = new ArrayList<CntCombo>();
		
		insuranceCertFlagDesc.add(new CntCombo("N", "No"));
		insuranceCertFlagDesc.add(new CntCombo("Y", "Yes"));
		
		cargoBallastFlagDesc = new ArrayList<CntCombo>();
		
		cargoBallastFlagDesc.add(new CntCombo("C", "Cargo"));
		cargoBallastFlagDesc.add(new CntCombo("B", "Ballast"));
		
		/* Achintya Start - 23092013 
		 * Type of Change: Add One more option in Cargo/Ballast Dropdown
		 * Reason for Change: As per request (refer to Issue ID: VS23SEP13_0030)*/
		cargoBallastFlagDesc.add(new CntCombo("S", "Same Bottom Cargo"));
		/* Achintya End - 23092013 */
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselEntryCertificateSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselEntryCertificateSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselEntryCertificateSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-MAY-2012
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
		bean=new VesselEntryCertificateEBean();
		bean.setEntry_certf_dt(new Date());
		return "add";
	}
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public ArrayList<CntCombo> getMvMtFlagDesc() {
		return mvMtFlagDesc;
	}
	public void setMvMtFlagDesc(ArrayList<CntCombo> mvMtFlagDesc) {
		this.mvMtFlagDesc = mvMtFlagDesc;
	}
	public VesselEntryCertificateEBean getBean() {
		return bean;
	}
	public void setBean(VesselEntryCertificateEBean bean) {
		this.bean = bean;
	}
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");
		
		if (actn != null) {
			bean = ((VesselEntryCertificateAction) actn).getBean();
			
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
					"Vessel Entry Certificate Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((VesselEntryCertificateAction) actn).setBean(null);
			
		String[] ob=(String[]) ret;
		bean=new VesselEntryCertificateEBean();
		bean.setEntry_certf_dt_s(ob[2].toString());	

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		VesselEntryCertificateEBean ret = (VesselEntryCertificateEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((VesselEntryCertificateAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		21-MAY-2012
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
			bean = ((VesselEntryCertificateAction) actn).getBean();
		}
		VesselEntryCertificateEBean oldBean = (VesselEntryCertificateEBean) objLocalRemote.getByPK(bean.getEntry_certf_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Entry Certificate Modified Successfully");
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
	* Date of Creation:		21-MAY-2012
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
	* Method Name:			showForAdd
	* Date of Creation:		21-MAY-2012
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
				sesInfo.getUserInfo().getLastLoginDate(),
				sesInfo.getUserInfo().getSelectedZoneID()
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselEntryCertificateEBean.class.getName());
		
		return "add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		21-MAY-2012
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
	* Method Name:			validateAddEdit
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean nan = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((VesselEntryCertificateAction) actn).getBean();
		}

		if (bean != null) 
		{
			
			/* 'Vessel Entry Certificate' Mandatory validation Starts */
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getArrival_dt_s(),"Anchorage Date","MD",null, null); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.arrival_dt_s",chkFldErrMsg);
//				found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEntry_certf_dt_s(),"Certificate Issue Date","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.entry_certf_dt_s",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent(),"Agent","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.agent",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNrt(),"NRT","PF#10,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.nrt",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGrt(),"GRT","PF#10,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.grt",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_crew(),"No of Crew","MPI#3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.no_of_crew",chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCaptain_name(),"Captain Name","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.captain_name",chkFldErrMsg);
				found = true;
			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getEntry_dt_s(),"Entry Date","MD",null, null); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.entry_dt_s",chkFldErrMsg);
//				found = true;
//			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getBerthing_dt_s(),"Berthing date Expected","MD",null, null); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.berthing_dt_s",chkFldErrMsg);
//				found = true;
//			}
			
//			if(bean.getBerthing_dt() != null && bean.getArrival_dt() != null)
//			{
//				if (bean.getBerthing_dt().compareTo(bean.getArrival_dt())<=0) 
//				{
//					addFieldError("bean.berthing_dt_s","Berthing date should be greater than Anchorage date.");
//					found = true;
//				}
//			}
// Commented by suvasis @ 29/08/2013			
//			if(bean.getPre_arrival_notf_flag()!=null && bean.getInsurance_certf_flag()!=null && bean.getAssessment_dues_flag()!=null)
//			{
//				if(bean.getPre_arrival_notf_flag().equalsIgnoreCase("N") || bean.getInsurance_certf_flag().equalsIgnoreCase("N") || bean.getAssessment_dues_flag().equalsIgnoreCase("Y"))
//				{
//					found = true;
//					try {
//						ControllerUtil.setPageErrorMessage(request, "Can not Submit : Pre arrival Notification is 'No' or Insurance Certificate is 'No' or Assessment Due is 'Yes'");
//					} catch (Exception e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}	
//				}
//			}
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
			/* 'Vessel Entry Certificate' Mandatory validation Ends */
			
			/* 'Vessel Entry Certificate' Date validation Starts */
			
				// Anchorage Date : Start
			
//						boolean arr = false;
						boolean brth=false;
//						if(bean.getEntry_certf_dt() != null && bean.getArrival_dt() != null)
//						{
//							if (bean.getArrival_dt().compareTo(bean.getEntry_certf_dt())<=0)
//							{
//								arr = true;
//							}
//						}
//						
//						if(arr)
//						{
//							addFieldError("bean.arrival_dt_s","Certificate Date should be lesser than Anchorage Date.");
//							found=true;
//						}
						
						
//						if(bean.getArrival_dt() != null && bean.getEntry_certf_dt() != null && bean.getBerthing_dt() != null)
//						{
//							if (bean.getBerthing_dt().compareTo(bean.getArrival_dt())<=0)
//							{
//								brth = true;
//							}
//						}
//						if(brth)
//						{
//							addFieldError("bean.arrival_dt_s","Berthing Date should be greater than Anchorage Date.");
//							found=true;
//						}
						// Anchorage Date : End
						
						
			/* 'Vessel Entry Certificate' Date validation Ends */	
			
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
}// End of Class.
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		String strPKs = (String) request.getParameter("pk");
		Object ret =null;
		ret = objLocalRemote.delete(strPKs);
		if(ret==null){
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVslNo(params);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVslNo(new Object[]{params,zoneId});
		if (ret != null)
		try {
			//ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
			ControllerUtil.setLookupResult(request, response, ret, EntryCertificateVesselVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupFromPort
	* Date of Creation:		21-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	public String lookupAutoFromPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoFromPort(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//
	
	public String lookupFromPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
	String params=request.getParameter("paramLists");
	ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupFromPort(params);
	if (ret != null)
	try {
		ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
	} catch (Exception e) {
		e.printStackTrace();
	}
	return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			populateCaptNm
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String populateCaptNm(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		showForAdd(request, response);
		if (actn != null)
		{
			bean = ((VesselEntryCertificateAction) actn).getBean();
		}
		
		ArrayList<Object> dtllistForPreArrival=(ArrayList<Object>) objLocalRemote.populatePreArrivalDtl(bean.getVessel_no());
	
		if (dtllistForPreArrival.size() > 0) 
		{
			
			PreArrivalNotificationEBean obj=(PreArrivalNotificationEBean) dtllistForPreArrival.get(0);
					
			bean.setPre_arrival_notf_flag(obj.getPre_arrival_notf_flag());
			bean.setInsurance_certf_flag(obj.getInsurance_doc_receive_flag());
		}	
		
//		ArrayList<Object> dtllist=(ArrayList<Object>) objLocalRemote.populateCaptNm(bean.getCalinv_vcn());
		
		ArrayList<Object> dtllist=(ArrayList<Object>) objLocalRemote.populateCaptNm(bean.getVessel_no());
		
		if (dtllist.size() > 0) 
		{
			
			VesselInfoViewEBean obj=(VesselInfoViewEBean) dtllist.get(0);
				
			bean.setCaptain_name(obj.getCapt());
		}	
		
		String realised=bean.getRealised();
		
		if (realised!=null || realised!="") 
		{
		if(realised.equalsIgnoreCase("Yes"))
			{
				bean.setAssessment_dues_flag("N");
			} 
		else
			{
				bean.setAssessment_dues_flag("Y");
			}
		}
		
		return populateBerthHireAndCargoList(request,response,actn);
//		String pageNm = (String) request.getParameter("pageName");
//		
//		if(pageNm.equalsIgnoreCase("add"))
//		{
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//			return "add";
//		}
//		else
//		{
//			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//			return "edit";
//		}
		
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
		
		String vslNo= request.getParameter("vessel_no_rs");
		//String calinvVcn= request.getParameter("calinv_vcn_rs");
		String vesselName= request.getParameter("vesselName_rs");
		String agent= request.getParameter("agent_rs");
		String entryCertfNo= request.getParameter("entry_certf_no_rs");
		String entryCertfDt_s = request.getParameter("entry_certf_dt_s_rs");
		String delFlagDesc= "%";//request.getParameter("delFlagDesc_rs");
		String mvMt = request.getParameter("mvMtFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(vslNo ==null)
			vslNo="";
//		if(calinvVcn ==null)
//			calinvVcn="";
		if(vesselName ==null)
			vesselName="";
		if(agent ==null)
			agent="";
		if(entryCertfNo ==null)
			entryCertfNo="";
		if(entryCertfDt_s ==null)
			entryCertfDt_s="";
		if(delFlagDesc ==null)
			delFlagDesc="";
		if(mvMt ==null)
			mvMt="";
		
		
		String[] obArry = {
				vslNo,
//				calinvVcn,
				vesselName,
				agent,
				entryCertfNo,
				entryCertfDt_s,
				delFlagDesc,
				mvMt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselEntryCertificateEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			populateBerthHireAndCargoList
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String populateBerthHireAndCargoList(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		showForAdd(request, response);
		if (actn != null)
		{
			bean = ((VesselEntryCertificateAction) actn).getBean();
		}
		String cargoList=" ";

		ArrayList<Object> dtllistForCargo=(ArrayList<Object>) objLocalRemote.populateCargoList(bean.getVessel_no());

		for(int i=0;dtllistForCargo != null && i<dtllistForCargo.size();i++)
			{
				Object detail=(Object) dtllistForCargo.get(i);
				
				if (detail!=null) 
				{
					/* Achintya Start - 10072013
					 * Type of Change: Block the following Block of code & re-write it as per requirement.
					 * Reason for change: Remove Single Quotes(') from CargoList */
//					if (cargoList.equals(" "))
//						cargoList = "'" + detail.toString() + "'";
//					else
//						cargoList = cargoList + ",'" + detail.toString() + "'";
					
					if (cargoList.equals(" ")) cargoList = detail.toString();else cargoList +=  ", " + detail.toString();
					
					/* Achintya End - 10072013 */
				}
			}

		bean.setCargoList(cargoList);
		
		String pageNm = (String) request.getParameter("pageName");
		
		if(pageNm.equalsIgnoreCase("add"))
		{
			ControllerUtil.setPageName(request,ADD_PAGE_NAME);
			return "add";
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return "edit";
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			openReport
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the licesnse Generation1 page.
	*
	********************************************************************/
	
	public String openReport(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		request.getSession().setAttribute("PARAM", strPKs.split(",")[0]);
		return "report";
	}
	
///////////////////////////////////////////////////////////////
	
	public ArrayList<CntCombo> getAssessmentDuesFlagDesc() {
		return assessmentDuesFlagDesc;
	}
	public void setAssessmentDuesFlagDesc(ArrayList<CntCombo> assessmentDuesFlagDesc) {
		this.assessmentDuesFlagDesc = assessmentDuesFlagDesc;
	}
	public ArrayList<CntCombo> getPreArrivalNotiFlagDesc() {
		return preArrivalNotiFlagDesc;
	}
	public void setPreArrivalNotiFlagDesc(ArrayList<CntCombo> preArrivalNotiFlagDesc) {
		this.preArrivalNotiFlagDesc = preArrivalNotiFlagDesc;
	}
	public ArrayList<CntCombo> getInsuranceCertFlagDesc() {
		return insuranceCertFlagDesc;
	}
	public void setInsuranceCertFlagDesc(ArrayList<CntCombo> insuranceCertFlagDesc) {
		this.insuranceCertFlagDesc = insuranceCertFlagDesc;
	}
	public ArrayList<CntCombo> getCargoBallastFlagDesc() {
		return cargoBallastFlagDesc;
	}
	public void setCargoBallastFlagDesc(ArrayList<CntCombo> cargoBallastFlagDesc) {
		this.cargoBallastFlagDesc = cargoBallastFlagDesc;
	}
}

