package controller.containerOperations.transaction.containerModification;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.master.sicalLine.SicalLineEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.containerOperations.transaction.containerGateIn.ContainerVesselInfoEBean;
import model.containerOperations.transaction.containerModification.IContainerModificationSBeanGeneric;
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

public class ContainerModificationAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME="Container Operation.Transaction.Container Modification.Add";
	private static final String EDIT_PAGE_NAME="Container Operation.Transaction.Container Modification.Edit";
	private static final String SHOW_PAGE_NAME="Container Operation.Transaction.Container Modification.Show";
	
	IContainerModificationSBeanGeneric objLocalRemote = null;
	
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
	private ArrayList<CntCombo> gateOutThroughDesc;
	
	private ArrayList<CntCombo> selioDesc;
	
	private String seltio;
	
	
	private ContainerGateInEBean bean;
	
	public ContainerModificationAction() {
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
		
		gateOutThroughDesc = new ArrayList<CntCombo>();
		gateOutThroughDesc.add(new CntCombo("Road", "By Road"));
		gateOutThroughDesc.add(new CntCombo("Rail", "By Rail"));
		
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));
		
		selioDesc = new ArrayList<CntCombo>();
		selioDesc.add(new CntCombo("IN", "Terminal IN"));
		selioDesc.add(new CntCombo("OUT", "Terminal OUT"));
		
		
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
	
	private IContainerModificationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ContainerModificationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IContainerModificationSBeanGeneric) obj;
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
		bean.setGate_in_date_time(new Date());
		String chitNo=(String) objLocalRemote.generateChitNo(null);
		request.getSession().setAttribute("ChitNo", chitNo);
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
			bean = ((ContainerModificationAction) actn).getBean();
			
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
		
		((ContainerModificationAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		showForAdd(request, response);
		
		return add(request,response,actn); // Forward name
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
       
		System.out.println("edit Called");
		
		String strPK = (String) request.getParameter("pk");
				
		ContainerGateInEBean ret = (ContainerGateInEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((ContainerModificationAction) actn).setBean(ret);			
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
		
		System.out.println("editSaved Called");
		
		if (actn != null)
		{
			bean = ((ContainerModificationAction) actn).getBean();
		}
		ContainerGateInEBean oldBean = (ContainerGateInEBean) objLocalRemote.getByPK(bean.getChit_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		//code added for rent_id while edit by Nivedita (9th April 2014)
		bean.setRent_id(Container.getRent_idFromContainerIn(bean));
		//code added for rent_id while edit by Nivedita (9th April 2014)
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Container Modified Successfully");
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
		
		System.out.println("Validation......0");
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((ContainerModificationAction) actn).getBean();
		}
		
		

		System.out.println("Validation......1 .. " + ((ContainerModificationAction) actn).getSeltio() );

		if (bean != null) {
			
			System.out.println("Validation......2");

			chkFldErrMsg = ValidateUtil.chkFld(bean.getEir(),"EIR","M");
			if (chkFldErrMsg != null) {				
				System.out.println("Validation.....bean.eir");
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
				if(pageName.equals("add"))
				{
				Boolean val = objLocalRemote.duplicateContainerNo(bean);
				if(val){
					System.out.println("Validation.....bean.cont..");

					String str = ("Container No ("+bean.getContainer_no()+ ") already in Port Area");
					addFieldError("bean.container_no", str);
					found = true;
					}
				}
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getParty_cd(),"Agent","M");
			if (chkFldErrMsg != null) {				
				System.out.println("Validation.....bean.partycd");
				addFieldError("bean.party_cd",chkFldErrMsg);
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
				
				chkFldErrMsg = ValidateUtil.chkFld(bean.getQuantity(),"Quantity","MPF#14,3");
				if (chkFldErrMsg != null) {				
					addFieldError("bean.quantity",chkFldErrMsg);
					found = true;
				}

				chkFldErrMsg = ValidateUtil.chkFld(bean.getVehicle_no(),"Vehicle No","M");
				if (chkFldErrMsg != null) {
					addFieldError("bean.vehicle_no",chkFldErrMsg);
					found = true;
				}
			}
		
			System.out.println("Validation......3" + found + ":" + pageName);
	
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
		String gateInTime =  ControllerUtil.getFieldValueFrmFilteredSearch("gate_in_date_time_s",request);
		String gateOutTime =  ControllerUtil.getFieldValueFrmFilteredSearch("gate_out_date_time_s",request);
		String sicalInTime =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_in_date_time_s",request);
		String sicalOutTime =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_out_date_time_s",request);
		String sicalLandingTime =  ControllerUtil.getFieldValueFrmFilteredSearch("sical_landing_date_time_s",request);
		String eir =  ControllerUtil.getFieldValueFrmFilteredSearch("eir",request);
		String vesselNo =  ControllerUtil.getFieldValueFrmFilteredSearch("vessel_no",request);
		String agentNm =  ControllerUtil.getFieldValueFrmFilteredSearch("agentNm",request);		
		String containerNo =  ControllerUtil.getFieldValueFrmFilteredSearch("container_no",request);
		String loadingStatusDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("loading_status",request);
		String containerSize =  ControllerUtil.getFieldValueFrmFilteredSearch("container_size",request);
		String foreignCoastalFlagDesc =  ControllerUtil.getFieldValueFrmFilteredSearch("foreignCoastalFlagDesc",request);
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				chitNo,
				gateInTime,
				gateOutTime,
				sicalInTime,
				sicalOutTime,
				sicalLandingTime,
				eir,
				vesselNo,
				agentNm,
				containerNo,
				loadingStatusDesc,
				containerSize,
				foreignCoastalFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
		if (obArry[0].length()>2 || obArry[1].length()>2 || obArry[2].length()>2 || obArry[3].length()>2 || obArry[4].length()>2 || obArry[5].length()>2 || obArry[6].length()>2 || obArry[7].length()>2 || obArry[8].length()>2 || obArry[9].length()>2 || obArry[10].length()>2 || obArry[11].length()>2 || obArry[12].length()>2)
		{
			@SuppressWarnings("rawtypes")
			ArrayList<ContainerGateInEBean>  ret = ( ArrayList<ContainerGateInEBean> ) objLocalRemote.filteredShow(obArry);
	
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
			//ControllerUtil.setLookupResult(request, response, ret, SicalLineEBean.class.getName());
			ControllerUtil.setLookupResult(request, response, ret, ContainerGateInEBean.class.getName());
			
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
	public String getSeltio() {
		return seltio;
	}
	public void setSeltio(String seltio) {
		this.seltio = seltio;
	}
	public ArrayList<CntCombo> getSelioDesc() {
		return selioDesc;
	}
	public void setSelioDesc(ArrayList<CntCombo> selioDesc) {
		this.selioDesc = selioDesc;
	}
	public ArrayList<CntCombo> getGateOutThroughDesc() {
		return gateOutThroughDesc;
	}
	public void setGateOutThroughDesc(ArrayList<CntCombo> gateOutThroughDesc) {
		this.gateOutThroughDesc = gateOutThroughDesc;
	}
}
