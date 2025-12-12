package controller.agent.application.etaAmmend;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.application.etaAmmend.ETAAmmendDetailEBean;
import model.agent.application.etaAmmend.ETAAmmendEBean;
import model.agent.application.etaAmmend.IETAAmmendSBeanGeneric;
import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.transaction.banningOfVehicle.BanningOfVehicleEBean;
import model.portOperation.master.configuration.TabDetPCSEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.railwayOperation.master.sideType.SideEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingEmployeeListDtlEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingHdrEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingVoyageListDtlEBean;
import model.vessel.transaction.outPilotageCrt.IwPilotageCertifDetailEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;
import controller.vessel.transaction.berthMeeting.BerthMeetingAction;
import controller.vessel.transaction.changeETA.ChangeETAAction;

public class ETAAmendmentAction extends CommonActionHandler  {
	
private static final long serialVersionUID = 1L;
	
    IETAAmmendSBeanGeneric objLocalRemote = null;
    
	private static final String ADD_PAGE_NAME ="Agent.Application.ETA Amendment.Add";
	private static final String EDIT_PAGE_NAME="Agent.Application.ETA Amendment.Edit";
	private static final String SHOW_PAGE_NAME="Agent.Application.ETA Amendment.Show";
	
	
	private ETAAmmendEBean bean;
	private ETAAmmendDetailEBean dtlEBean;

	//Constructor For Action Class
	public ETAAmendmentAction() {
		super();
		objLocalRemote = getSBean();
	}
	
	//Getter Setters
	
	public ETAAmmendEBean getBean() {
		return bean;
	}

	public void setBean(ETAAmmendEBean bean) {
		this.bean = bean;
	}

	public ETAAmmendDetailEBean getDtlEBean() {
		return dtlEBean;
	}

	public void setDtlEBean(ETAAmmendDetailEBean dtlEBean) {
		this.dtlEBean = dtlEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IETAAmmendSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ETAAmmendSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IETAAmmendSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		20-JUL-2015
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
	* Method Name:			show
	* Date of Creation:		20-JUL-2015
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
	* Method Name:			add
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
			bean = ((ETAAmendmentAction) actn).getBean();
		
		ControllerUtil.setAuditInfo(request, bean);
		
		
		@SuppressWarnings("rawtypes")
		ArrayList etaDtlList = ControllerUtil.multiEntryCollectAll("etaAmmend_grid_id",request);// M.E. ************************
		bean.setEtaAmmendDetailEBean(etaDtlList);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);

		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			((ETAAmendmentAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,
					"ETA Ammendment Added Successfully");
		}
		else
		{
			//ControllerUtil.setPageErrorMessage(request, "Error ");
			ControllerUtil.setPageErrorMessage(request, "Error :"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}

		
		//return "add";
		//ControllerUtil.setPageName(request, "SHOW_PAGE_NAME");
		ControllerUtil.multiEntryClean(request);
		((ETAAmendmentAction) actn).setBean(null);
		
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupVslNo
	 * Date of Creation:        20-JUL-2015 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Vessel Number.
	 * 
	 ********************************************************************/

	public String lookupVslNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		String userID = sesInfo.getUserInfo().getUser_id();
		//String userID = "100115";
		ArrayList ret = (ArrayList) objLocalRemote.lookupVslNo(new Object[]{params,zoneId,userID});
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						ETAAmmendEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}


	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((ETAAmendmentAction) actn).getBean();
		}

		if (bean != null) 
		{
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}
			
		}
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			ControllerUtil.setActiveTag(request, "0");
			if (found)
			{		
				String[] gridIds={"etaAmmend_grid_id"};
				String[] ebeanClassName={ETAAmmendDetailEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		
		return show(request,response,actn);
	}

	/*********************************************************************
	*
	* Method Name:			okClickOKOnAddPage
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickOKOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForETADtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForBerthMeetingVoygDtl
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForETADtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		dtlEBean = ((ETAAmendmentAction) actn).getDtlEBean();
		bean=((ETAAmendmentAction) actn).getBean();
		dtlEBean.setVessel_no(bean.getVessel_no());
		ControllerUtil.multiEntryAddEdit(actn,dtlEBean,"etaAmmend_grid_id",request,
				ETAAmmendDetailEBean.class.getName(),null,null,null);// M.E.
		
		((ETAAmendmentAction) actn).setDtlEBean(null);
		ControllerUtil.setActiveTag(request, "0");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForBerthMeetingVoygDtl
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForEDITETADtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		dtlEBean = ((ETAAmendmentAction) actn).getDtlEBean();
		bean=((ETAAmendmentAction) actn).getBean();
		/*dtlEBean.setVessel_no(bean.getVessel_no());
		dtlEBean.setEta_amd_s(bean.getAmended_eta_s());
		dtlEBean.setEtd_amd_s(bean.getAmended_etd_s());*/
		ControllerUtil.multiEntryAddEdit(actn,dtlEBean,"etaAmmend_grid_id",request,
				ETAAmmendDetailEBean.class.getName(),null,null,null);// M.E.
		
		((ETAAmendmentAction) actn).setDtlEBean(null);
		ControllerUtil.setActiveTag(request, "0");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		20-JUL-2015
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickOKOnAddPage")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateETAForAddEdit(request, response, actn,"add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateAddEdit(request, response, actn,"add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateAddEdit(request, response, actn,"edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickOKOnEditPage")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateETAForAddEdit(request, response, actn,"edit");
		}	

		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateBerthMeetingVoygForAddEdit
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateETAForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;

		if (actn != null)
		{
			dtlEBean = ((ETAAmendmentAction) actn).getDtlEBean();
		}

		if (dtlEBean != null)
		{

			chkFldErrMsg = ValidateUtil.chkFld(dtlEBean.getEta_amd(),"Amended ETA","MD$GCDT",null,null);
			if (chkFldErrMsg != null) {
			addFieldError("dtlEBean.eta_amd_s",chkFldErrMsg);
			found = true;
			}

			
			chkFldErrMsg = ValidateUtil.chkFld(dtlEBean.getEtd_amd(),"Amended ETD","MD$GUD",dtlEBean.getEta_amd(),"Amended ETA");
			if (chkFldErrMsg != null) {
			addFieldError("dtlEBean.etd_amd_s",chkFldErrMsg);
			found = true;
			}
			
		
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridId={"etaAmmend_edit_grid_id"};
			String[] ebeanClassName={ETAAmmendDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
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
	* Method Name:			filteredShow
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		// String eta_amd_no =  ControllerUtil.getFieldValueFrmFilteredSearch("eta_amd_no",request);
		String vessel_no =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);
		String vessel_name =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
		String vessel_typenm =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_typenm",request);	
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userID = sesInfo.getUserInfo().getUser_id();
		//String userID = "100115";	
		String zoneId = sesInfo.getUserInfo().getSelectedZoneID();


		String[] obArry = {
				//eta_amd_no,
				vessel_no,
				vessel_name,
				vessel_typenm,
				userID,
				//sesInfo.getUserInfo().getUser_id(),
				zoneId
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ETAAmmendEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthMeetingEmpDtlOnAddPage
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		String otherGrid[]={"etaAmmend_grid_id"};
		String otherEbean[]={ETAAmmendDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		return onGridClickDtl(request,response,actn);
	}
	
	/*********************************************************************
	*						
	* Method Name:			onGridClickForBerthMeetingEmpDtl
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on ContainerList page
	*
	********************************************************************/
	public String onGridClickDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((ETAAmendmentAction)actn).getDtlEBean(), "etaAmmend_grid_id", "bean", "dtlEBean", request);//AB:ME
		
		ControllerUtil.setActiveTag(request, "0");
		
		String otherGrid[]={"etaAmmend_grid_id"};
		String otherEbean[]={ETAAmmendDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		//System.out.println(ControllerUtil.multiEntryGetForward(request));
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		/*StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}*/
		ControllerUtil.multiEntryClean(request);		// M.E. ***********
		
		ETAAmmendEBean ret = (ETAAmmendEBean) objLocalRemote.getByPK(strPK);
		
		ArrayList dtlList=(ArrayList) ModelUtil.getArrayListFromPersistanceBag(ret.getEtaAmmendDetailEBean().toArray(),ETAAmmendDetailEBean.class.getName());
		
		if (actn != null)
		{
			ControllerUtil.setShowPageGridData(request,"etaAmmend_grid_id",dtlList,ETAAmmendDetailEBean.class.getName());
			((ETAAmendmentAction) actn).setBean(ret);			
		}
		
		ControllerUtil.multiEntryArrangeAll("etaAmmend_grid_id", request, dtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");	// M.E. **************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((ETAAmendmentAction) actn).getBean();
		}	
		
		String pkVal= (String) bean.getVessel_no();
		
		ETAAmmendEBean oldBean = (ETAAmmendEBean) objLocalRemote.getByPK(pkVal);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		

		// Details
			@SuppressWarnings("rawtypes")
			ArrayList dtlList = ControllerUtil.multiEntryCollectAll("etaAmmend_grid_id",request);// M.E. ************************
			bean.setEtaAmmendDetailEBean(dtlList);


		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"ETA Ammendment Modified Successfully");			
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return edit(request, response, actn);
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request, response, actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			okClickForBerthMeetingVoygDtlOnEditPage
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickOKOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForEDITETADtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickOnEditPage
	* Date of Creation:		20-JUL-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickDtl(request,response,actn);
	}
	
	

}
	

