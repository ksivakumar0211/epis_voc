package controller.containerOperations.transaction.containerGateOut;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.containerOperations.transaction.containerGateIn.VesselInfoEBean;
import model.containerOperations.transaction.containerGateOut.IContainerGateOutSBeanGeneric;
import model.containerOperations.util.Container;
import model.portOperation.master.cargo.CargoEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.port.PortEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class ContainerGateOutAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME="Container Operation.Transaction.Gate Out - Container.Add";
	private static final String EDIT_PAGE_NAME="Container Operation.Transaction.Gate Out - Container.Edit";
	private static final String SHOW_PAGE_NAME="Container Operation.Transaction.Gate Out - Container.Show";
	private static final String SEARCH_PAGE_NAME="Container Operation.Transaction.Gate Out - Container.Search for Container";
	
	IContainerGateOutSBeanGeneric objLocalRemote = null;
	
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
	private ArrayList<CntCombo> shutOutDesc;
	/*Added by Soumita on 26-06-2014 as instructed by Supratim Da*/
	private ArrayList<CntCombo> terminalOperatorDesc;
	
	
	private ContainerGateInEBean bean;
	
	public ContainerGateOutAction() {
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
		icdCfsFscNoneDesc.add(new CntCombo("C", "CFS"));
		icdCfsFscNoneDesc.add(new CntCombo("I", "ICD"));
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
		loadingStatusDesc.add(new CntCombo("F", "Load"));
		loadingStatusDesc.add(new CntCombo("E", "Empty"));
				
		contSizeDesc = new ArrayList<CntCombo>();
		contSizeDesc.add(new CntCombo("20", "20 Feet"));
		contSizeDesc.add(new CntCombo("40", "40 Feet"));
		contSizeDesc.add(new CntCombo("Above 40", "Above 40 Feet"));	//Flag value changed on 19.03.2013,as instructed by Supratim da.
		
		gateOutThroughDesc = new ArrayList<CntCombo>();
		gateOutThroughDesc.add(new CntCombo("Road", "By Road"));
		gateOutThroughDesc.add(new CntCombo("Rail", "By Rail"));
		
		shutOutDesc = new ArrayList<CntCombo>();
		shutOutDesc.add(new CntCombo("N", "No"));
		shutOutDesc.add(new CntCombo("Y", "Yes"));
		
		/*Added by Soumita on 26-06-2014 as instructed by Supratim Da*/
		terminalOperatorDesc = new ArrayList<CntCombo>();
		terminalOperatorDesc.add(new CntCombo("PSA SICAL","PSA SICAL"));
		terminalOperatorDesc.add(new CntCombo("DBGT","DBGT"));
		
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
	
	private IContainerGateOutSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ContainerGateOutSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IContainerGateOutSBeanGeneric) obj;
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
		bean=new ContainerGateInEBean();
		//bean.setVehicle_no("T");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		if(bean.getEir()==null){
			bean.setEir("0");
		}
		
		String chitNo=(String) objLocalRemote.generateChitNo(null);
		bean.setChit_no(chitNo);
		
		bean.setGate_out_date_time_s(ModelUtil.dateTimeHHMMSSYYYYToString(new java.util.Date()));
		
		bean.setTo_loc_id("LOC/11");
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
			bean = ((ContainerGateOutAction) actn).getBean();
			
		}

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		ControllerUtil.setAuditInfo(request, bean);
		
		bean.setRent_id(Container.getRent_idFromContainerIn(bean));
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			
			
			ControllerUtil.setPageSuccessMessage(request,
					"Container Gate Out Added Successfully-Chit No: <b>"+((String[])ret)[1]+"</b>");			
			
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		
		//bean.setVehicle_no(null); // Commented off By Nivedita
		bean.setContainer_no(null);		
		bean.setGate_out_date_time(new Date());
		String chitNo=(String) objLocalRemote.generateChitNo(null);
		bean.setChit_no(chitNo);
		
		
	//	String loadStatus=bean.getLoading_status();
		
		//Start addition on 22.03.2013. // Commented off By Nivedita
		/*bean.setTo_loc_id(null);
		bean.setToLocationName(null);
		bean.setShipper(null);
		bean.setSecurity_wall(null);
		bean.setSecurityWallDesc(null);
		bean.setForeign_coastal_flag(null);
		bean.setForeignCoastalFlagDesc(null);
		bean.setImp_exp_trns(null);
		bean.setImpExpTrnsDesc(null);
		bean.setFrom_loc_id(null);
		bean.setFromLocationName(null);
		bean.setVessel_no(null);
		bean.setVessel_name(null);
		bean.setTranshipmentPortName(null);
		bean.setTrn_shp_port(null);
		bean.setSical_line_code(null);
		bean.setSical_line_name(null);
		bean.setParty_cd(null);
		bean.setParty_name(null);
		bean.setBags(null);
		bean.setIcd_cfs_fsc_none(null);
		bean.setQuantity(null);
		bean.setCargo_code(null);
		bean.setCargoDesc(null);
		bean.setLoading_status(null);
		bean.setBoe_no(null);*/ // Commented off By Nivedita
		//End addition on 22.03.2013.
		
		//((ContainerGateOutAction) actn).setBean(null);
		
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			searchForContainer
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String searchForContainer(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.setPageName(request, SEARCH_PAGE_NAME);
		return "searchForContainer";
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
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupContainer(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerGateInEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	public String searchResultForContainer(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		if (actn != null) {
			bean = ((ContainerGateOutAction) actn).getBean();
			
		}
		
		String contNo=bean.getContainer_no();
		
		Boolean val = objLocalRemote.chkForExsistingContainerNo(bean);
		if(val){
			ContainerGateInEBean ret = (ContainerGateInEBean) objLocalRemote.getByContainerNo(contNo);
			
			if (actn != null)
			{
				((ContainerGateOutAction) actn).setBean(ret);			
			}
			
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return "edit";
		}
		else{
			if (actn != null)
			{
				bean = new ContainerGateInEBean();
				
				
				String chitNo=(String) objLocalRemote.generateChitNo(null);
				bean.setChit_no(chitNo);
				bean.setTo_loc_id("LOC/61");
				bean.setToLocationName("BLUE GATE IN (ADMISSION)");
				bean.setContainer_no(contNo);
				bean.setIn_port_status("G"); // G for garbage as no input time
				bean.setEir("0");//Added By Ayan
				((ContainerGateOutAction) actn).setBean(bean);			
			}
			showForAdd(request, response);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return "add";
		}
	}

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
				
		ContainerGateInEBean ret = (ContainerGateInEBean) objLocalRemote.getByPK(strPK);
	
		if (actn != null)
		{
			((ContainerGateOutAction) actn).setBean(ret);			
		}
		

//		if(ret.getIn_port_status().equalsIgnoreCase("N"))
//		{
//			ControllerUtil.enableViewMode(request);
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
			bean = ((ContainerGateOutAction) actn).getBean();
		}
		ContainerGateInEBean oldBean = (ContainerGateInEBean) objLocalRemote.getByPK(bean.getChit_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		bean.setRent_id(Container.getRent_idFromContainerIn(bean));
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Container Gate Out Modified Successfully");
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("searchResultForContainer")) 
		{
			return validateAddEditForSearch(request, response, actn, "searchForContainer");
		}
		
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
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerGateInEBean.class.getName());
		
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
			bean = ((ContainerGateOutAction) actn).getBean();
		}

		if (bean != null) {
			
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vehicle_no",chkFldErrMsg);
				found = true;
			}*/
			
			/* 'Vehicle Number' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle No","M"); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.vehicle_no",chkFldErrMsg);
				found = true;
			}
			/* 'Vehicle Number' Field Validation Ends */
			
			/* 'Liner' Field Validation Starts */
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSical_line_name(),"Liner","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.sical_line_name",chkFldErrMsg);
				found = true;
			}
			/* 'Liner' Field Validation Ends */
			

			//#1 :Commented By Nivedita starts as instructed By Supratim da	(1.5.13)	
/*			else{
				String result= objLocalRemote.vehicleNoCheck(bean);
				int vehicle = Integer.parseInt(result);
				if(vehicle == 0)
				{
					addFieldError("bean.vehicle_no","Vehicle No. should be alpha-numeric");
					found = true;
				}
			}*/
			//Commented By Nivedita ends as instructed By Supratim da	(1.5.13)
			/* 'Vehicle Number' Field Validation Ends */
			
			
			//#2 :Commented By Nivedita starts as instructed By Supratim da	(1.5.13)
			/* Banned Vehicle Validation starts */
/*			if(!bean.getVehicle_no().equals("") && !bean.getGate_out_date_time_s().equals("")){
				String entryDate = bean.getGate_out_date_time_s().substring(0,10);
				String count=CheckForBannedVehiclesAction.bannedVehicleCount(entryDate,bean.getVehicle_no());
				int c=Integer.parseInt(count);
				if(c>0)
				{
					found = true;
					@SuppressWarnings("rawtypes")
					ArrayList al = new ArrayList();
					al.add("Vehicle is Banned");
					try {
						ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}*/
			//Commented By Nivedita ends as instructed By Supratim da	(1.5.13)
			
			
		/* Banned Vehicle Validation ends */
			
			//#3 :Commented By Nivedita starts as instructed By Supratim da	(1.5.13)
			/* Vehicle with valid Gate Pass License Validation starts */
/*			if(!bean.getVehicle_no().equals("") && !bean.getGate_out_date_time_s().equals("")){
				String entryDate = bean.getGate_out_date_time_s().substring(0,10);
				String count=ValidGatePassValidationForVehicles.countOfVehiclesWithValidGatePass(entryDate,bean.getVehicle_no());
				int c=Integer.parseInt(count);
				if(c<=0)
				{
					found = true;
					@SuppressWarnings("rawtypes")
					ArrayList al = new ArrayList();
					al.add("Vehicle does not have Valid Gate Pass License");
					try {
						ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}*/
			//Commented By Nivedita ends as instructed By Supratim da (1.5.13)
		/* Vehicle with valid Gate Pass License Validation ends */
			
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
				//added by nivedita
				System.out.println("length : "+bean.getContainer_no().length());
				if(bean.getContainer_no().length() != 11){
					addFieldError("bean.container_no","Length of Container No. must be eleven");
					found = true;
				}//added by nivedita
				String ret = (String) objLocalRemote.validateContainer(bean.getContainer_no());
				if(ret.equals("0"))
				{
					addFieldError("bean.container_no","Container No. must be in proper format");
					found = true;
				}
				//Added By Nivedita on 12-Jul-2013 (start)
				if(pageName.equals("add"))
				{
				Boolean val = objLocalRemote.duplicateContainerNo(bean);
				if(val){
					String str = ("Container No ("+bean.getContainer_no()+ ") already out from Port Area Today");
					addFieldError("bean.container_no", str);
					found = true;
					}
				}
				//Added By Nivedita on 12-Jul-2013 (end)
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
			
			//============================================================================================
			/*   if(bean.getQuantity()!=null)
			   {
				   int measure = Integer.parseInt(bean.getQuantity());
				   if(measure >= 100)
				   {
					   addFieldError("bean.quantity","Quantity must be less than 100 MT ");
						found = true;
				   }
			   }*/
			
			//Included by nivedita to handle the decimal numbers 6/6/2013
			System.out.println("loading status : "+bean.getLoading_status()); //when loading status is Empty , quantity can b null
				if(!bean.getLoading_status().equals("Empty")){
				chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity(),"Quantity","MPF#14,3");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.quantity",chkFldErrMsg);
					found = true;
				}
				else if(bean.getQuantity()!=null || bean.getQuantity() != "")
				   {
						//If part included to handle decimal numbers by Nivedita 06/06/2013
						if(bean.getQuantity().contains(".")){
							String quan = bean.getQuantity();
							String expPart = quan.substring(0,quan.indexOf("."));
							int measure = Integer.parseInt(expPart);
							if(measure > 99)
							   {
								addFieldError("bean.quantity","Quantity must be less than 100 MT ");
								found = true;
							   }
						}else{
							int measure = Integer.parseInt(bean.getQuantity());
							if(measure >= 100)
							{
							 addFieldError("bean.quantity","Quantity must be less than 100 MT ");
							 found = true;
							 }
						}
				   }
				}
			//============================================================================================
			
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
	* Method Name:			validateAddEditForSearch
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEditForSearch(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((ContainerGateOutAction) actn).getBean();
		}

		if (bean != null) {
			
			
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
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getContainer_no(),"Container No","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.container_no",chkFldErrMsg);
//				found = true;
//			}
			
			
			if(pageName.equals("searchForContainer"))
				ControllerUtil.setPageName(request, SEARCH_PAGE_NAME);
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
	
	
	@SuppressWarnings("unchecked")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String gateOutTime =  ControllerUtil.getFieldValueFrmFilteredSearch("gate_out_date_time_s",request);
		String chitNo =  ControllerUtil.getFieldValueFrmFilteredSearch("chit_no",request);
		String eir =  ControllerUtil.getFieldValueFrmFilteredSearch("eir",request);
		String vesselNo =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);
		String agentNm =  ControllerUtil.getFieldValueFrmFilteredSearch("party_name",request);		
		String containerNo =  ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);
		String loadingStatusDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("loading_status",request);
		String containerSize =  ControllerUtil.getFieldValueFrmFilteredSearch("container_size",request);
		String foreignCoastalFlagDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("foreignCoastalFlagDesc",request);
		String vehicleNo =  ControllerUtil.getFieldValueFrmFilteredSearch("vehicle_no",request);
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				chitNo,
				eir,
				vesselNo,
				agentNm,
				containerNo,
				loadingStatusDesc,
				containerSize,
				foreignCoastalFlagDesc,
				gateOutTime,
				vehicleNo,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		
		//Added By Nivedita for Pagintion (start)
		ArrayList<ContainerGateInEBean> ret = (ArrayList<ContainerGateInEBean>) objLocalRemote.filteredShow( ControllerUtil.getShowPageRangeParam(obArry,request) );
		ControllerUtil.setPagination(ret, request);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerGateInEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show";
		//Added By Nivedita for Pagintion (start)
		
		//Commented off By Nivedita (start)
	/*	System.out.println(".............................");
		if (obArry[0].length()>2 || obArry[1].length()>2 || obArry[2].length()>2 || obArry[3].length()>2 || obArry[4].length()>2 || obArry[5].length()>2 || obArry[6].length()>2 || obArry[7].length()>2  || obArry[8].length()>2  || obArry[9].length()>2)
		{
			
			ArrayList<ContainerGateInEBean> ret= (ArrayList<ContainerGateInEBean>) objLocalRemote.filteredShow(obArry);
			
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,ContainerGateInEBean.class.getName());
			}
			
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			
			return "show"; // Forward name
			}
			else {
				ControllerUtil.setPageErrorMessage(request, "Please Enter any one search criteria");	
				ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
				return "show"; // Forward name
			}*/
		//Commented off By Nivedita (end)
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
	
	@SuppressWarnings("unchecked")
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
	public String lookUpFromLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		   String fromlocId=request.getParameter("bean.to_loc_id");
	       ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpFromLocation(new String[]{"location_name",request.getParameter("term")+"%","location_id",fromlocId}));
			
		
		return "ajaxReturn";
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
	
	@SuppressWarnings("unchecked")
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
	
//	public String lookUpToLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
//	{
//		
//	   String params=request.getParameter("term");
//
//       ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpFromLocation(new String[]{params," "}));
//		
//		return "ajaxReturn";
//	}
	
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
	
	@SuppressWarnings("unchecked")
	public String lookupVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVslNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	public String lookUpVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		  ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpVslNo(new String[]{"vessel_name","%"+request.getParameter("term")+"%"}));
			
			return "ajaxReturn";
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
	
	@SuppressWarnings("unchecked")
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
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpAgent(new String[]{"1",request.getParameter("term")+"%"}));
		
		return "ajaxReturn";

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
	
	@SuppressWarnings("unchecked")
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
	public String lookUpPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpPort(new String[]{"1",request.getParameter("term")+"%"}));
		
		    return "ajaxReturn";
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
	
	@SuppressWarnings("unchecked")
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
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpCargo(new String[]{"1",request.getParameter("term")+"%"}));
		
	    return "ajaxReturn";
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
	
	@SuppressWarnings("unchecked")
	public String lookupLine(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<ContainerGateInEBean> ret = (ArrayList<ContainerGateInEBean>) objLocalRemote.lookupLine(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerGateInEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	public String lookUpLine(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
        ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpLine(new String[]{"1",request.getParameter("term")+"%"}));
		
	    return "ajaxReturn";
	}

	/*********************************************************************
	*
	* Method Name:			lookUpShipper
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupShipper(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupShipper(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ConsigneeExporterMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
	    return "lookup";
	}
	
	
	public String lookUpShipper(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
        ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpShipper(new String[]{"1",request.getParameter("term")+"%"}));
	    return "ajaxReturn";
	}
	
	
	
	public String addMod(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
		return "addMod";
	}
	
///////////////////////////////////////////////////////////////////
	public IContainerGateOutSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IContainerGateOutSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}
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
	public ArrayList<CntCombo> getShutOutDesc() {
		return shutOutDesc;
	}
	public void setShutOutDesc(ArrayList<CntCombo> shutOutDesc) {
		this.shutOutDesc = shutOutDesc;
	}
	public ArrayList<CntCombo> getTerminalOperatorDesc() {
		return terminalOperatorDesc;
	}
	public void setTerminalOperatorDesc(ArrayList<CntCombo> terminalOperatorDesc) {
		this.terminalOperatorDesc = terminalOperatorDesc;
	}
	
	
}// End of Class.

