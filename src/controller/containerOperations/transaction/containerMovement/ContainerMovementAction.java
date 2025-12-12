package controller.containerOperations.transaction.containerMovement;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.master.sicalLine.SicalLineEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.containerOperations.transaction.containerGateIn.ContainerVesselInfoEBean;
import model.containerOperations.transaction.containerMovement.ContainerMovementEBean;
import model.containerOperations.transaction.containerMovement.IContainerMovementSBeanGeneric;
import model.portOperation.master.cargo.CargoEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.port.PortEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class ContainerMovementAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME="Container Operation.Transaction.Container Movement.Add";
	private static final String EDIT_PAGE_NAME="Container Operation.Transaction.Container Movement.Edit";
	private static final String SHOW_PAGE_NAME="Container Operation.Transaction.Container Movement.Show";
//	private static final String SEARCH_PAGE_NAME="Container Operation.Transaction.Container Movement.Search for Container";
	
	IContainerMovementSBeanGeneric objLocalRemote = null;
	
	private ArrayList<CntCombo> customsExaminationsDesc;
	private ArrayList<CntCombo> hazardousDesc;
	private ArrayList<CntCombo> icdCfsFscNoneDesc;
	private ArrayList<CntCombo> impExpTrnsDesc;
	private ArrayList<CntCombo> inPortStatusDesc;
	private ArrayList<CntCombo> portInThroughDesc;
	private ArrayList<CntCombo> portOutThroughDesc;
	private ArrayList<CntCombo> refferContFlgDesc;
	private ArrayList<CntCombo> securityWallDesc;
	private ArrayList<CntCombo> weighmentFlagDesc;
	private ArrayList<CntCombo> foreignCoastalFlagDesc;
	private ArrayList<CntCombo> loadingStatusDesc;
	private ArrayList<CntCombo> contSizeDesc;
	private ArrayList<CntCombo> gateOutThroughDesc;
	private ArrayList<CntCombo> gateInThroughDesc;
	
	
	private ContainerGateInEBean bean;
	private ContainerMovementEBean bean1;
	
	public ContainerMovementEBean getBean1() {
		return bean1;
	}
	public void setBean1(ContainerMovementEBean bean1) {
		this.bean1 = bean1;
	}
	public ContainerMovementAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		customsExaminationsDesc = new ArrayList<CntCombo>();
		customsExaminationsDesc.add(new CntCombo("Y", "Yes"));
		customsExaminationsDesc.add(new CntCombo("N", "No"));
		
		hazardousDesc = new ArrayList<CntCombo>();
		hazardousDesc.add(new CntCombo("N", "No"));
		hazardousDesc.add(new CntCombo("Y", "Yes"));
		
		
		icdCfsFscNoneDesc = new ArrayList<CntCombo>();
		icdCfsFscNoneDesc.add(new CntCombo("I", "ICD"));
		icdCfsFscNoneDesc.add(new CntCombo("C", "CFS"));
		icdCfsFscNoneDesc.add(new CntCombo("F", "FCS"));
		icdCfsFscNoneDesc.add(new CntCombo("N", "None"));
		
		impExpTrnsDesc = new ArrayList<CntCombo>();
		impExpTrnsDesc.add(new CntCombo("I", "Import"));
		impExpTrnsDesc.add(new CntCombo("E", "Export"));
		impExpTrnsDesc.add(new CntCombo("T", "Transhipment"));
		
		inPortStatusDesc = new ArrayList<CntCombo>();
		inPortStatusDesc.add(new CntCombo("Y", "Yes"));
		inPortStatusDesc.add(new CntCombo("N", "No"));
		
		portInThroughDesc = new ArrayList<CntCombo>();
		portInThroughDesc.add(new CntCombo("G", "Gate"));
		portInThroughDesc.add(new CntCombo("V", "Vessel"));
		portInThroughDesc.add(new CntCombo("S", "Sical"));
		
		portOutThroughDesc = new ArrayList<CntCombo>();
		portOutThroughDesc.add(new CntCombo("G", "Gate"));
		portOutThroughDesc.add(new CntCombo("V", "Vessel"));
		portOutThroughDesc.add(new CntCombo("S", "Sical"));
		
		refferContFlgDesc = new ArrayList<CntCombo>();
		refferContFlgDesc.add(new CntCombo("Y", "Yes"));
		refferContFlgDesc.add(new CntCombo("N", "No"));
		
		securityWallDesc = new ArrayList<CntCombo>();
		securityWallDesc.add(new CntCombo("I", "Inside"));
		securityWallDesc.add(new CntCombo("O", "Outside"));
		
		weighmentFlagDesc = new ArrayList<CntCombo>();
		weighmentFlagDesc.add(new CntCombo("N", "No"));
		weighmentFlagDesc.add(new CntCombo("Y", "Yes"));
		
		foreignCoastalFlagDesc = new ArrayList<CntCombo>();
		foreignCoastalFlagDesc.add(new CntCombo("F", "Foreign"));
		foreignCoastalFlagDesc.add(new CntCombo("C", "Coastal"));
			
		loadingStatusDesc = new ArrayList<CntCombo>();
		loadingStatusDesc.add(new CntCombo("E", "Empty"));
		loadingStatusDesc.add(new CntCombo("F", "Full"));
		
		contSizeDesc = new ArrayList<CntCombo>();
		contSizeDesc.add(new CntCombo("20", "20 Feet"));
		contSizeDesc.add(new CntCombo("40", "40 Feet"));
		contSizeDesc.add(new CntCombo("45", "45 Feet"));
		contSizeDesc.add(new CntCombo("48", "48 Feet"));
		contSizeDesc.add(new CntCombo("53", "53 Feet"));
		
		gateOutThroughDesc = new ArrayList<CntCombo>();
		gateOutThroughDesc.add(new CntCombo("Road", "By Road"));
		gateOutThroughDesc.add(new CntCombo("Rail", "By Rail"));
		
		gateInThroughDesc = new ArrayList<CntCombo>();
		gateInThroughDesc.add(new CntCombo("Road", "By Road"));
		gateInThroughDesc.add(new CntCombo("Rail", "By Rail"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IContainerMovementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ContainerMovementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IContainerMovementSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		String[] obArry = {
					sesInfo.getUserInfo().getUser_id(),
//							sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerGateInEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	/*********************************************************************
	*
	* Method Name:			searchResultForContainer
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	
	
	@SuppressWarnings("unchecked")
	public String lookupContainer(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		//String params=request.getParameter("paramLists");
		ArrayList<ContainerMovementEBean>ret = (ArrayList<ContainerMovementEBean>) objLocalRemote.lookupContainer(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerMovementEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
	//	bean=new ContainerGateInEBean();
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean1 = ((ContainerMovementAction) actn).getBean1();
			
		}

	//	SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
	//	String agentCd = sesInfo.getUserInfo().getAgent_cd();
	//	String portID = sesInfo.getUserInfo().getSelectedZoneID();
		

		ControllerUtil.setAuditInfo(request, bean1);

		Object ret = objLocalRemote.add(bean1);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Container Movement Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		((ContainerMovementAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
//	/*********************************************************************
//	*
//	* Method Name:			searchForContainer
//	* Date of Creation:		28-NOV-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
//	* Outputs:				java.lang.String
//	* Purpose:				To display the edit page.
//	*
//	********************************************************************/
//	
//	public String searchForContainer(HttpServletRequest request, HttpServletResponse response,
//			Object actn) throws Exception {
//       
//		ControllerUtil.setPageName(request, SEARCH_PAGE_NAME);
//		return "searchForContainer";
//	}
//	
//	/*********************************************************************
//	*
//	* Method Name:			searchResultForContainer
//	* Date of Creation:		28-NOV-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
//	* Outputs:				java.lang.String
//	* Purpose:				To display the edit page.
//	*
//	********************************************************************/
//	
//	public String searchResultForContainer(HttpServletRequest request, HttpServletResponse response,
//			Object actn) throws Exception {
//       
//		if (actn != null) {
//			bean = ((ContainerMovementAction) actn).getBean();
//			
//		}
//		
//		String contNo=bean.getContainer_no();
//		
//		Boolean val = objLocalRemote.chkForExsistingContainerNo(bean);
//		if(val){
//			ContainerGateInEBean ret = (ContainerGateInEBean) objLocalRemote.getByContainerNo(contNo);
//			
//			if (actn != null)
//			{
//				((ContainerMovementAction) actn).setBean(ret);			
//			}
//			
//			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//			return "edit";
//		}
//		else{
//			if (actn != null)
//			{
//				bean = new ContainerGateInEBean();
//				bean.setContainer_no(contNo);
//				bean.setIn_port_status("G"); // G for garbage as no input time
//				((ContainerMovementAction) actn).setBean(bean);			
//			}
//			
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//			return "add";
//		}
//	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		ContainerMovementEBean ret = (ContainerMovementEBean) objLocalRemote.getByPK(strPK);
	
		if (actn != null)
		{
			((ContainerMovementAction) actn).setBean1(ret);			
		}
		

//		if(ret.getIn_port_status().equalsIgnoreCase("N"))
//		{
//			ControllerUtil.enableViewMode(request);
//		}
		
		
//		String chitNo=ret.getChit_no();
		
//		if (chitNo!=null) 
//		{
//			if(chitNo.endsWith("GI")) {
//				request.getSession().setAttribute("dtPickerForOutDt", "hide");
//			} else {
//				request.getSession().setAttribute("dtPickerForOutDt", "show");
//			}
//		}
	
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-NOV-2012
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
			bean1 = ((ContainerMovementAction) actn).getBean1();
		}
		ContainerMovementEBean oldBean = (ContainerMovementEBean) objLocalRemote.getByPK(bean1.getContainer_move_id());
		ControllerUtil.refheshAuditInfo(request, bean1, oldBean);		
		
		Object ret = objLocalRemote.edit(bean1);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Container Movement Modified Successfully");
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
	* Date of Creation:		28-NOV-2012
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
	* Date of Creation:		28-NOV-2012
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
		
//		if (vTask != null && vTask.length() > 0 && vTask.equals("searchResultForContainer")) 
//		{
//			return validateAddEditForSearch(request, response, actn, "searchForContainer");
//		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() 
						};
		
	
		ArrayList<ContainerMovementEBean> ret = (ArrayList<ContainerMovementEBean>) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerMovementEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		28-NOV-2012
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
			bean = ((ContainerMovementAction) actn).getBean();
		}

		if (bean != null) {
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle No","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.vehicle_no",chkFldErrMsg);
//				found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEir(),"EIR","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.eir",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getContainer_no(),"Container No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.container_no",chkFldErrMsg);
				found = true;
			}
			else if(bean.getContainer_no()!=null)
			{
				String ret = (String) objLocalRemote.validateContainer(bean.getContainer_no());
				if(ret.equals("0"))
				{
					addFieldError("bean.container_no","Container No. must be in proper format");
					found = true;
				}
			}
			else
			{
			Boolean val = objLocalRemote.chkForExsistingContainerNo(bean);
			if(!val){
				String str = ("Container No ("+bean.getContainer_no()+ ") is not in Port Area");
				System.out.println(str);
				//addFieldError("bean.container_no", str);
				//found = true;
				}
			}
			
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity(),"Quantity","PF#14,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.quantity",chkFldErrMsg);
				found = true;
			}
			if(pageName.equals("add"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_out_date_time_s(),"Out Time","MD",null, null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.gate_out_date_time_s",chkFldErrMsg);
					found = true;
				}
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getParty_cd(),"Agent","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.party_cd",chkFldErrMsg);
				found = true;
			}
			
			
			if (bean.getGate_in_date_time() != null && bean.getGate_out_date_time() != null) 
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_in_date_time(),
						"Gate In Time", "MD$LEUD",
						bean.getGate_out_date_time(), "Gate Out Time");
				if (chkFldErrMsg != null) {
					addFieldError("bean.gate_in_date_time_s", chkFldErrMsg);
					found = true;
				}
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
	
//	/*********************************************************************
//	*
//	* Method Name:			validateAddEditForSearch
//	* Date of Creation:		28-NOV-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
//	* Outputs:				Object
//	* Purpose:				Validate the Add/Edit Page of Country.  
//	*
//	********************************************************************/
//	
//	private Object validateAddEditForSearch(HttpServletRequest request,
//			HttpServletResponse response, Object actn, String pageName) {
//		// TODO Auto-generated method stub
//		
//		boolean found = false;
//		String chkFldErrMsg = null;
//		
//		if (actn != null)
//		{
//			bean = ((ContainerMovementAction) actn).getBean();
//		}
//
//		if (bean != null) {
//			
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getContainer_no(),"Container No","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.container_no",chkFldErrMsg);
//				found = true;
//			}
//			else
//			{
//			Boolean val = objLocalRemote.chkForExsistingContainerNo(bean);
//			if(!val){
//				String str = ("Container No ("+bean.getContainer_no()+ ") is not in Port Area");
//				System.out.println(str);
//				//addFieldError("bean.container_no", str);
//				//found = true;
//				}
//			}
//			
//			if(pageName.equals("searchForContainer"))
//				ControllerUtil.setPageName(request, SEARCH_PAGE_NAME);
//			}
//		if (found)
//		{	
//			try {
//				showForAdd(request, response);
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			return (Object) new Object[] { pageName, getFieldErrors() };
//		} 
//		else
//		{
//			return null;
//		}
//	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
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

		String chitNo =  ControllerUtil.getFieldValueFrmFilteredSearch("chit_no",request);
		String containerNo =  ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				chitNo,
				containerNo,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		if (obArry[0].length()>2 || obArry[1].length()>2)
		{
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
			
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,ContainerMovementEBean.class.getName());
			}
			
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			
			return "show"; // Forward name
			}
			else {
				ControllerUtil.setPageErrorMessage(request, "Please Enter any one search criteria");	
				ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
				return "show"; // Forward name
			}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupFromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupFromLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupFromLocation(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupToLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupToLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupToLocation(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVslNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerVesselInfoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAgent(params);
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
	* Method Name:			lookupPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupPort(params);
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
	* Method Name:			lookupCargo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupCargo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLine
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupLine(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupLine(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, SicalLineEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

///////////////////////////////////////////////////////////////////
	
	public ArrayList<CntCombo> getCustomsExaminationsDesc() {
		return customsExaminationsDesc;
	}
	public void setCustomsExaminationsDesc(
			ArrayList<CntCombo> customsExaminationsDesc) {
		this.customsExaminationsDesc = customsExaminationsDesc;
	}
	public ArrayList<CntCombo> getHazardousDesc() {
		return hazardousDesc;
	}
	public void setHazardousDesc(ArrayList<CntCombo> hazardousDesc) {
		this.hazardousDesc = hazardousDesc;
	}
	public ArrayList<CntCombo> getIcdCfsFscNoneDesc() {
		return icdCfsFscNoneDesc;
	}
	public void setIcdCfsFscNoneDesc(ArrayList<CntCombo> icdCfsFscNoneDesc) {
		this.icdCfsFscNoneDesc = icdCfsFscNoneDesc;
	}
	public ArrayList<CntCombo> getImpExpTrnsDesc() {
		return impExpTrnsDesc;
	}
	public void setImpExpTrnsDesc(ArrayList<CntCombo> impExpTrnsDesc) {
		this.impExpTrnsDesc = impExpTrnsDesc;
	}
	public ArrayList<CntCombo> getInPortStatusDesc() {
		return inPortStatusDesc;
	}
	public void setInPortStatusDesc(ArrayList<CntCombo> inPortStatusDesc) {
		this.inPortStatusDesc = inPortStatusDesc;
	}
	public ArrayList<CntCombo> getPortInThroughDesc() {
		return portInThroughDesc;
	}
	public void setPortInThroughDesc(ArrayList<CntCombo> portInThroughDesc) {
		this.portInThroughDesc = portInThroughDesc;
	}
	public ArrayList<CntCombo> getPortOutThroughDesc() {
		return portOutThroughDesc;
	}
	public void setPortOutThroughDesc(ArrayList<CntCombo> portOutThroughDesc) {
		this.portOutThroughDesc = portOutThroughDesc;
	}
	public ArrayList<CntCombo> getRefferContFlgDesc() {
		return refferContFlgDesc;
	}
	public void setRefferContFlgDesc(ArrayList<CntCombo> refferContFlgDesc) {
		this.refferContFlgDesc = refferContFlgDesc;
	}
	public ArrayList<CntCombo> getSecurityWallDesc() {
		return securityWallDesc;
	}
	public void setSecurityWallDesc(ArrayList<CntCombo> securityWallDesc) {
		this.securityWallDesc = securityWallDesc;
	}
	public ArrayList<CntCombo> getWeighmentFlagDesc() {
		return weighmentFlagDesc;
	}
	public void setWeighmentFlagDesc(ArrayList<CntCombo> weighmentFlagDesc) {
		this.weighmentFlagDesc = weighmentFlagDesc;
	}
	public ArrayList<CntCombo> getForeignCoastalFlagDesc() {
		return foreignCoastalFlagDesc;
	}
	public void setForeignCoastalFlagDesc(ArrayList<CntCombo> foreignCoastalFlagDesc) {
		this.foreignCoastalFlagDesc = foreignCoastalFlagDesc;
	}
	public ArrayList<CntCombo> getLoadingStatusDesc() {
		return loadingStatusDesc;
	}
	public void setLoadingStatusDesc(ArrayList<CntCombo> loadingStatusDesc) {
		this.loadingStatusDesc = loadingStatusDesc;
	}
	public ArrayList<CntCombo> getContSizeDesc() {
		return contSizeDesc;
	}
	public void setContSizeDesc(ArrayList<CntCombo> contSizeDesc) {
		this.contSizeDesc = contSizeDesc;
	}
	
	public ContainerGateInEBean getBean() {
		return bean;
	}
	public void setBean(ContainerGateInEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getGateOutThroughDesc() {
		return gateOutThroughDesc;
	}
	public void setGateOutThroughDesc(ArrayList<CntCombo> gateOutThroughDesc) {
		this.gateOutThroughDesc = gateOutThroughDesc;
	}
	public ArrayList<CntCombo> getGateInThroughDesc() {
		return gateInThroughDesc;
	}
	public void setGateInThroughDesc(ArrayList<CntCombo> gateInThroughDesc) {
		this.gateInThroughDesc = gateInThroughDesc;
	}
}// End of Class.

