package controller.containerOperations.transaction.containerGateIn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;

import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;

import model.containerOperations.transaction.containerGateIn.IContainerGateInSBeanGeneric;
import model.containerOperations.transaction.containerGateIn.VesselInfoEBean;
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



public class ContainerGateInAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME="Container Operation.Transaction.Gate In - Container.Add";
	private static final String EDIT_PAGE_NAME="Container Operation.Transaction.Gate In - Container.Edit";
	private static final String SHOW_PAGE_NAME="Container Operation.Transaction.Gate In - Container.Show";
	
	IContainerGateInSBeanGeneric objLocalRemote = null;
	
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
	private ArrayList<CntCombo> gateInThroughDesc;
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> fromLocDesc;
	private ArrayList<CntCombo> shutOutDesc;
	private ArrayList<CntCombo> containerStatusDesc;
	/*Added by Soumita on 26-06-2014 as instructed by Supratim Da*/
	private ArrayList<CntCombo> terminalOperatorDesc;
	

	private ContainerGateInEBean bean;
	
	public ContainerGateInAction() {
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
		impExpTrnsDesc.add(new CntCombo("E", "Export"));
//		impExpTrnsDesc.add(new CntCombo("I", "Import"));
//		impExpTrnsDesc.add(new CntCombo("T", "Transhipment"));
		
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
//		securityWallDesc.add(new CntCombo("O", "Outside"));
		
		weighmentFlagDesc = new ArrayList<CntCombo>();
		weighmentFlagDesc.add(new CntCombo("N", "No"));
		weighmentFlagDesc.add(new CntCombo("Y", "Yes"));
		
			
		foreignCoastalFlagDesc = new ArrayList<CntCombo>();
		foreignCoastalFlagDesc.add(new CntCombo("F", "Foreign"));
		foreignCoastalFlagDesc.add(new CntCombo("C", "Coastal"));
			
		loadingStatusDesc = new ArrayList<CntCombo>();
		loadingStatusDesc.add(new CntCombo("F", "Load"));
		loadingStatusDesc.add(new CntCombo("E", "Empty"));
		
		containerStatusDesc   = new ArrayList<CntCombo>();
		containerStatusDesc.add(new CntCombo("20,Load","20 Feet Load"));
		containerStatusDesc.add(new CntCombo("20,Empty","20 Feet Empty"));
		containerStatusDesc.add(new CntCombo("40,Load","40 Feet Load"));
		containerStatusDesc.add(new CntCombo("40,Empty","40 Feet Empty"));
		containerStatusDesc.add(new CntCombo("Above 40,Load","Above 40 Feet Load"));
		containerStatusDesc.add(new CntCombo("Above 40,Empty","Above 40 Feet Empty"));
		
		
		
		contSizeDesc = new ArrayList<CntCombo>();
		contSizeDesc.add(new CntCombo("20", "20 Feet"));
		contSizeDesc.add(new CntCombo("40", "40 Feet"));
		contSizeDesc.add(new CntCombo("Above 40", "Above 40 Feet"));	//Flag value changed on 19.03.2013,as instructed by Supratim da.
//		contSizeDesc.add(new CntCombo("45", "45 Feet"));
//		contSizeDesc.add(new CntCombo("48", "48 Feet"));
//		contSizeDesc.add(new CntCombo("53", "53 Feet"));
		
		gateInThroughDesc = new ArrayList<CntCombo>();
		gateInThroughDesc.add(new CntCombo("Road", "By Road"));
		gateInThroughDesc.add(new CntCombo("Rail", "By Rail"));
		
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));
		
		
		fromLocDesc = new ArrayList<CntCombo>();
		fromLocDesc.add(new CntCombo("LOC/61", "Blue Gate In (Admission)"));
		fromLocDesc.add(new CntCombo("LOC/10", "Green Gate In (Admission)"));
		fromLocDesc.add(new CntCombo("LOC/99", "Yellow Gate In (Admission)"));
			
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
	
	private IContainerGateInSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ContainerGateInSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IContainerGateInSBeanGeneric) obj;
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
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String createdBy = sesInfo.getUserInfo().getCreated_by();
		bean=new ContainerGateInEBean();
		//bean.setVehicle_no("T");
		bean.setGate_in_date_time_s(ModelUtil.dateTimeHHMMSSYYYYToString(new Date()));
		
		String chitNo=(String) objLocalRemote.generateChitNo(null);
		bean.setChit_no(chitNo);
		//procCall(bean);
		bean.setAuthorised_by(createdBy);
		bean.setFrom_loc_id("LOC/61");
		bean.setFromLocationName("Blue Gate In (Admission)");			
		if(bean.getEir()==null){
			bean.setEir("0");
			
		}
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return "add";
	}
	
	/**************************************
	 * THIS METHOD WILL NOT BE USED : AYAN
	 **************************************/
	public Object procCall(ContainerGateInEBean lbean) {
		// TODO Auto-generated method stub
		try {
			
			try {
				Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				cs = conn.prepareCall(" select EPISVOC.CT_PROCESS_PKG.GN_CHIT_CODE_GEN_FN "+
						 " ('GI', 'CT_T_CONTAINER_IN_PORT_AREA', "+
						 " 'CHIT_NO',6,sysdate) CHIT_NO from dual " );
				ResultSet result = cs.executeQuery();
				

				result.next();
				lbean.setChit_no(result.getString("CHIT_NO"));
				conn.close();
				
					
				return new String[] { "success",""};
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
				return new String[] { "err", e.getMessage() };
			}
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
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
			bean = ((ContainerGateInAction) actn).getBean();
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
					"Container Gate In Added Successfully-Chit No: <b>"+((String[])ret)[1]+"</b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);			
		}
		
		//bean.setVehicle_no(null); // Commented off By Nivedita
		bean.setContainer_no(null);
		//bean.setGate_in_date_time(new Date());
		bean.setGate_in_date_time_s(ModelUtil.dateTimeYYYYToString(new Date()));
		String chitNo=(String) objLocalRemote.generateChitNo(null);
		bean.setChit_no(chitNo);

		
		
		//((ContainerGateInAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		showForAdd(request, response);
		
		//return add(request,response,actn); // Forward name
		return "add"; // Forward name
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
			((ContainerGateInAction) actn).setBean(ret);			
		}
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
			bean = ((ContainerGateInAction) actn).getBean();
		}
		ContainerGateInEBean oldBean = (ContainerGateInEBean) objLocalRemote.getByPK(bean.getChit_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		bean.setRent_id(Container.getRent_idFromContainerIn(bean));
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Container Gate In Modified Successfully");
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
		
		ArrayList<ContainerGateInEBean> ret = (ArrayList<ContainerGateInEBean>) objLocalRemote.showForAdd(user);
		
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
			bean = ((ContainerGateInAction) actn).getBean();
		}

		if (bean != null) {
				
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
				if(pageName.equals("add"))
				{
				Boolean val = objLocalRemote.duplicateContainerNo(bean);
				if(val){
					String str = ("Container No ("+bean.getContainer_no()+ ") already in Port Area");
					addFieldError("bean.container_no", str);
					found = true;
					}
				}
			}
			
			//============================================================================================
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
			
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getParty_cd(),"Agent","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.party_name",chkFldErrMsg);
				found = true;
			}
			if(pageName.equals("add"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_in_date_time_s(),"In Time","MD",null, null); 
				if (chkFldErrMsg != null) 
				{ 
					addFieldError("bean.gate_in_date_time_s",chkFldErrMsg);
					found = true;
				}
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.vehicle_no",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSical_line_name(),"Liner","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.sical_line_name",chkFldErrMsg);
				found = true;
			}

			//#1 :Commented By Nivedita starts as instructed By Supratim da	(1.5.13)	
			/*		else{
				String result= objLocalRemote.vehicleNoCheck(bean);
				int vehicle = Integer.parseInt(result);
				if(vehicle == 0)
				{
					addFieldError("bean.vehicle_no","Vehicle No. should be alpha-numeric");
					found = true;
				}
			}*/
			
			//===========================================================================================================================================
			//Commented By Nivedita ends as instructed By Supratim da	(1.5.13)	
			/* 'Vehicle Number' Field Validation Ends */
			
			//#2 :Commented By Nivedita starts as instructed By Supratim da	(1.5.13)	
			/* Banned Vehicle Validation starts */
	/*		if(!bean.getVehicle_no().equals("") && !bean.getGate_in_date_time_s().equals("")){
				String entryDate = bean.getGate_in_date_time_s().substring(0,10);
				String count=CheckForBannedVehiclesAction.bannedVehicleCount(entryDate,bean.getVehicle_no());
				int c=Integer.parseInt(count);
				if(c>0)
				{
					found = true;
					@SuppressWarnings("rawtypes")
					ArrayList al = new ArrayList();
					al.add("Vehicle is Banned");
					al.add("Do You want to Proceed ?");
					request.getSession().setAttribute("POPUP_CONFIRM_BOX", "_CONFIRM_BOX");
					request.getSession().setAttribute("_ACTN", actn);
					if(pageName.equals("edit"))
					{
							request.getSession().setAttribute("TASK", "vechicleEditsave");
							try {
								ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
							} catch (Exception e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
					}
					else if(pageName.equals("add"))
					{
						request.getSession().setAttribute("TASK", "vechicleAddsave");
						try {
							ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
					
				}
			}*/
			//Commented By Nivedita ends as instructed By Supratim da	(1.5.13)	
		
		/* Banned Vehicle Validation ends */
			
			//#3 :Commented By Nivedita starts as instructed By Supratim da	(1.5.13)		
			/* Vehicle with valid Gate Pass License Validation starts */
		/*	if(!bean.getVehicle_no().equals("") && !bean.getGate_in_date_time_s().equals("")){
				String entryDate = bean.getGate_in_date_time_s().substring(0,10);
				String count=ValidGatePassValidationForVehicles.countOfVehiclesWithValidGatePass(entryDate,bean.getVehicle_no());
				int c=Integer.parseInt(count);
				if(c<=0)
				{
					found = true;
					@SuppressWarnings("rawtypes")
					ArrayList al = new ArrayList();
					al.add("Vehicle does not have Valid Gate Pass License");
					al.add("Do You want to Proceed ?");
					request.getSession().setAttribute("POPUP_CONFIRM_BOX", "_CONFIRM_BOX");
//					request.getSession().setAttribute("_REQUEST", request);
//					request.getSession().setAttribute("_RESPONSE", response);
					request.getSession().setAttribute("_ACTN", actn);
					if(pageName.equals("edit"))
							{
									request.getSession().setAttribute("TASK", "vechicleEditsave");
									try {
										ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
									} catch (Exception e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
							}
					else if(pageName.equals("add"))
					{
						request.getSession().setAttribute("TASK", "vechicleAddsave");
						try {
							  ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
						    } 
						    catch (Exception e) 
						    {
							// TODO Auto-generated catch block
							e.printStackTrace();
				    }
				 }
				}
			}*/
			//Commented By Nivedita ends as instructed By Supratim da (1.5.13)	
			
			//===========================================================================================================================================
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
	public String vechicleEditsave(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception {
//	    String req=	request.getSession().getAttribute("_REQUEST");
//		request.getSession().getAttribute("_RESPONSE").toString();
        Object actionData=(Object)request.getSession().getAttribute("_ACTN");
		return editSave(request, response, actionData);
		
	}
	public String vechicleAddsave(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception {
		Object actionData=(Object)request.getSession().getAttribute("_ACTN");
		return addSave(request, response, actionData);
		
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

		
		String chitNo =  ControllerUtil.getFieldValueFrmFilteredSearch("chit_no",request);
		String containerNo =  ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);
		String VehicleNo=ControllerUtil.getFieldValueFrmFilteredSearch("vehicle_no",request);
		String gateInTime =  ControllerUtil.getFieldValueFrmFilteredSearch("gate_in_date_time_s",request);
		String agentNm =  ControllerUtil.getFieldValueFrmFilteredSearch("party_name",request);		
		String eir =  ControllerUtil.getFieldValueFrmFilteredSearch("eir",request);
		String vesselNo =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);
		String loadingStatusDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("loading_status",request);
		String containerSize =  ControllerUtil.getFieldValueFrmFilteredSearch("container_size",request);
		String foreignCoastalFlagDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("foreignCoastalFlagDesc",request);
		
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				gateInTime,
				chitNo,
				eir,
				vesselNo,
				agentNm,
				containerNo,
				loadingStatusDesc,
				containerSize,
				foreignCoastalFlagDesc,
				VehicleNo,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		
		ArrayList<ContainerGateInEBean> ret = (ArrayList<ContainerGateInEBean>) objLocalRemote.filteredShow( ControllerUtil.getShowPageRangeParam(obArry,request) );
		ControllerUtil.setPagination(ret, request);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ContainerGateInEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name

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
	
	public String lookUpFromLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		//String params=request.getParameter("paramLists");
		ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpFromLocation(new String[]{" "," "}));
		
		return "ajaxReturn";
	}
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
       return "lookup";
	}
	public String lookUpToLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		

//		if (actn != null) {
//			bean = ((ContainerGateInAction) actn).getBean();
//			
//		}
		
       String fromlocId=request.getParameter("bean.from_loc_id");
       System.out.println("");
       ControllerUtil.setAjaxReturnData(request, response, objLocalRemote.lookUpToLocation(new String[]{"location_name",request.getParameter("term")+"%","location_id",fromlocId}));
		
		return "ajaxReturn";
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
		 
			
		  return "lookup";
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
	
		return "lookup";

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
			return "lookup";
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
		
	    return "lookup";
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
	    return "lookup";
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
	public IContainerGateInSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}
	public void setObjLocalRemote(IContainerGateInSBeanGeneric objLocalRemote) {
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
	public ArrayList<CntCombo> getGateInThroughDesc() {
		return gateInThroughDesc;
	}
	public void setGateInThroughDesc(ArrayList<CntCombo> gateInThroughDesc) {
		this.gateInThroughDesc = gateInThroughDesc;
	}
	public ContainerGateInEBean getBean() {
		return bean;
	}
	public void setBean(ContainerGateInEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public ArrayList<CntCombo> getFromLocDesc() {
		return fromLocDesc;
	}
	public void setFromLocDesc(ArrayList<CntCombo> fromLocDesc) {
		this.fromLocDesc = fromLocDesc;
	}
	public ArrayList<CntCombo> getShutOutDesc() {
		return shutOutDesc;
	}
	public void setShutOutDesc(ArrayList<CntCombo> shutOutDesc) {
		this.shutOutDesc = shutOutDesc;
	}
	public ArrayList<CntCombo> getContainerStatusDesc() {
		return containerStatusDesc;
	}
	public void setContainerStatusDesc(ArrayList<CntCombo> containerStatusDesc) {
		this.containerStatusDesc = containerStatusDesc;
	}
	public ArrayList<CntCombo> getTerminalOperatorDesc() {
		return terminalOperatorDesc;
	}
	public void setTerminalOperatorDesc(ArrayList<CntCombo> terminalOperatorDesc) {
		this.terminalOperatorDesc = terminalOperatorDesc;
	}

	
	
	
}// End of Class.
