package controller.portOperation.master.cargo;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.agent.master.vesselProfile.GearEBean;
import model.agent.master.vesselProfile.InsurenceEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationConventionalDetailEBean;
import model.portOperation.master.cargo.CargoDetailEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.cargo.ICargoSBeanGeneric;
import model.portOperation.master.posCargoType.GroupDescViewEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingDetailEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.agent.master.vesselProfile.VesselProfileAction;
import controller.common.pageControl.CntCombo;
import controller.portOperation.transaction.igm.IGMAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CargoAction extends CommonActionHandler {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME="Port Operation.Master.Wharfage Cargo Details.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Master.Wharfage Cargo Details.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Master.Wharfage Cargo Details.Show";	
	private static final String VIEW_PAGE_NAME="Port Operation.Master.Wharfage Cargo Details.View";
	
	ICargoSBeanGeneric  objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	private CargoEBean bean;
	private CargoDetailEBean cargo;
	
	public CargoAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-APR-2012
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
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCargoType
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Cargo Type lookup table.
	*
	********************************************************************/
	
	public String lookupCargoType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateCargoTypeLookup(null);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.master.cargo.ICargoSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		CargoEBean bean = new CargoEBean();
		
		return ControllerUtil.multiEntrySetForward(request, "add");
	}
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((CargoAction) actn).getBean();
			
		}
		ArrayList<CargoDetailEBean> all =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);
		bean.setDetailList(all);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();

		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		//bean.setCreated_by("A0001");
		//bean.setCreated_on(new Date());
		/* Hard Code End */
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Added Successfully");
		} else 
		{
			if (((String[])ret)[1].equals("org.hibernate.exception.ConstraintViolationException: Could not execute JDBC batch update"))
				ControllerUtil.setPageErrorMessage(request, "Cargo Code Already Exists");
			else
				ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);			
		}
		
		((CargoAction) actn).setBean(null);
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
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
					sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
//
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CargoEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		CargoEBean ret = (CargoEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((CargoAction) actn).setBean(ret);			
		}
		ArrayList cargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDetailList().toArray(), CargoDetailEBean.class.getName());
		ret.setDetailList(null);
		if (ret != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"DETAIL_GRID",cargoList,CargoDetailEBean.class.getName());			
		}
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, cargoList,actn);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if(ret.getDel_flag() != null){
			if(ret.getDel_flag().equals("Y"))
			{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}
		}
		return "edit";
		
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		27-APR-2012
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
			bean = ((CargoAction) actn).getBean();
		}
		CargoEBean oldBean = (CargoEBean) objLocalRemote.getByPK(bean.getCargo_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		// Cargo Details
		ArrayList cargoList = ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
		bean.setDetailList(cargoList);
				
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Cargo Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddCargoDet")) 
		{
			return validateCargoDetAddEdit(request, response, actn, "add");
		}
		
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditCargoDet")) 
		{
			return validateCargoDetAddEdit(request, response, actn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Cargo.  
	*
	********************************************************************/
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((CargoAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Cargo Code Description' Field validation Starts */
		/*	if (bean.getCargo_type_cd() == null || bean.getCargo_type_cd().length() <= 0) {
				addFieldError("bean.cargo_type_desc","Cargo Type Code is required.");
				found = true;
			}*/
			/* 'Cargo Code Description' Field validation Ends */
			
			/* 'Cargo Code ' Field validation Starts */
			if (bean.getCargo_cd() == null || bean.getCargo_cd().length() <= 0) {
				addFieldError("bean.cargo_cd","Cargo Code is required.");
				found = true;
			}
			/* 'Cargo Code' Field validation Ends */
			
			/* 'Cargo Code Description' Field validation Starts */
			if (bean.getCargo_cd_desc() == null || bean.getCargo_cd_desc().length() <= 0) {
				addFieldError("bean.cargo_cd_desc","Cargo Code Description is required.");
				found = true;
			}
			/* 'Cargo Code Description' Field validation Ends */
			
			/* 'Load Unload Time' Field validation Ends */
			
			
			/*if(!bean.getLoad_unload_time().equals("")){
				if(bean.getLoad_unload_time()==null || bean.getLoad_unload_time().trim().length() <= 0 )
				{
					addFieldError("bean.load_unload_time", "Load Unload Time in min is required");
					found = true;
				}
				else
				{
					try
					{
						Double line_no = Double.parseDouble(bean.getLoad_unload_time().toString());
						if(line_no > 99999.999)
						{
							addFieldError("bean.load_unload_time", "Load Unload Time is a Numeric Field");
							found = true;
						}
					}
					catch(Exception ex)
					{
						addFieldError("bean.load_unload_time", "Load Unload Time is a Numeric Field");
						found = true;
					}
				}
			}*/
			/* 'Load Unload Time' Field validation Ends */
			
			/* 'Priority Sequence' Field validation Ends */
			/*if(!bean.getCmb_srl_no().equals("")){
				if(bean.getCmb_srl_no() != null || bean.getCmb_srl_no().length() != 0){
					try
					{
						Integer srlNo = Integer.parseInt(bean.getCmb_srl_no().toString());
						if(srlNo < 0)
						{
							addFieldError("bean.cmb_srl_no", "Please Enter a positive Priority Sequence number");
							found = true;
						}
					}
					catch(Exception ex)
					{
						addFieldError("bean.cmb_srl_no", "Priority Sequence is a Numeric Field");
						found = true;
					}
				}
			}*/
			/* 'Priority Sequence' Field validation Ends */
			
			/* 'Norms' Field validation Ends */
			if(!bean.getNorms().equals("")){
				if(bean.getNorms() != null || bean.getNorms().length() != 0){
					try
					{
						Integer norms = Integer.parseInt(bean.getNorms().toString());
						if(norms < 0)
						{
							addFieldError("bean.norms", "Please Enter a positive Norms");
							found = true;
						}
					}
					catch(Exception ex)
					{
						addFieldError("bean.norms", "Norms is a Numeric Field");
						found = true;
					}
				}
			}
			/* 'Norms' Field validation Ends */
			
			/* 'Datum' Field validation Ends */
			if(!bean.getDatum().equals("")){
				if(bean.getDatum() != null || bean.getDatum().length() != 0){
					try
					{
						Integer datum = Integer.parseInt(bean.getDatum().toString());
						if(datum < 0)
						{
							addFieldError("bean.datum", "Please Enter a positive Datum");
							found = true;
						}
					}
					catch(Exception ex)
					{
						addFieldError("bean.datum", "Datum is a Numeric Field");
						found = true;
					}
				}
			}
			/* 'Datum' Field validation Ends */
			
			


			
			// Commneted by Ayan as per instruction of Suman Da @ 08/09/2012 : Start
						/* 'PCS Cargo Code' Field validation Ends */
			//			if (bean.getPcs_cargo_cd() == null || bean.getPcs_cargo_cd().length() <= 0) {
			//				addFieldError("bean.pcs_cargo_code","PCS Cargo Code is required.");
			//				found = true;
			//			}
						/* 'PCS Cargo Code' Field validation Ends */
			// Commneted by Ayan as per instruction of Suman Da @ 08/09/2012 : End
			
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
			//	showForAdd(request, response);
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
	
	
	private Object validateCargoDetAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found=false;
		if (actn != null)
			cargo = ((CargoAction) actn).getCargo();
		
		
			/* 'Cargo Code ' Field validation Starts */
			if (cargo.getCargo_uom() == null || cargo.getCargo_uom().length() <= 0) {
				addFieldError("cargo.cargo_uom","Cargo UOM is required.");
				found = true;
			}
			/* 'Cargo Code' Field validation Ends */
			
			
			/* 'MT Conversion Factor' Field validation Ends */
			if(!cargo.getConv_factor().equals("")){
				if(cargo.getConv_factor() != null || cargo.getConv_factor().length() != 0){
					try
					{
						Double conv_fac = Double.parseDouble(cargo.getConv_factor().toString());
						if(conv_fac < 0)
						{
							addFieldError("cargo.conv_factor", "Please Enter a positive MT Conversion Factor");
							found = true;
						}
					}
					catch(Exception ex)
					{
						addFieldError("cargo.conv_factor", "MT Conversion Factor is a Numeric Field");
						found = true;
					}
				}
			}
			/* 'MT Conversion Factor' Field validation Ends */
			
		
		
			if (found)
			{	
				ControllerUtil.setActiveTag(request, "1");
				try {
					String gridIds[]={"DETAIL_GRID"};
					String ebeanClassName[]={CargoDetailEBean.class.getName()};
					
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
					

				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				//ControllerUtil.setActiveTag(request, "1");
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
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
/*	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String cargo_cd = request.getParameter("cargo_cd_rs");
		String cargo_cd_desc = request.getParameter("cargo_cd_desc_rs");
		String cargo_type_cd = request.getParameter("cargo_type_cd_rs");
		String delFlagDesc = request.getParameter("delFlagDesc_rs");
		
		if(cargo_cd == null)
		{
			cargo_cd = "";
		}
		if(cargo_cd_desc == null)
		{
			cargo_cd_desc = "";
		}
		if(cargo_type_cd == null)
		{
			cargo_type_cd = "";
		}
		if(delFlagDesc == null)
		{
			delFlagDesc = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				cargo_cd,
				cargo_cd_desc,
				cargo_type_cd,
				delFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CargoEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Port Operation.Master.Cargo.Show");
		
		return "show"; // Forward name

	}*/
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpGroupDesc
	* Date of Creation:		14-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpGroupDesc(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpGroupDesc(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GroupDescViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpSubGroupDesc
	* Date of Creation:		14-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpSubGroupDesc(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpSubGroupDesc(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookUpUOMCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOMCargo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	
	//Detail starts
		public String okClickAddCargoDet(HttpServletRequest request , HttpServletResponse response, Object actn) throws Exception{
			ControllerUtil.multiEntrySetForward(request,"add");
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			String ret = okClickForCargoDet(request,response,actn);
			return ret;
		}
	
		private String okClickForCargoDet(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception 
		{

			cargo = ((CargoAction) actn).getCargo();
			
			String otherGrid[]=null;
			String otherEbean[]=null;
			
			ControllerUtil.multiEntryAddEdit(actn,cargo,"DETAIL_GRID",request,
					IGMCargoDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
			
			((CargoAction) actn).setCargo(null);
			ControllerUtil.setActiveTag(request, "1");
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		
		
		/*********************************************************************
		*
		* Method Name:			onGridClickForCargo
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				When data selected from grid on CargoList page
		*
		********************************************************************/
		public String onGridClickCargoDet(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception 
		{
			
			ControllerUtil.multiEntryGet(actn, ((CargoAction)actn).getCargo(), "DETAIL_GRID", "bean", "cargo", request);
			ControllerUtil.setActiveTag(request, "1");
			
			String gridIds[]=null;
			String ebeanClassName[]=null;
			
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);		
			return ControllerUtil.multiEntrySetForward(request, "edit");
				
		}
		
		/*********************************************************************
		*
		* Method Name:			okClickEditCargo
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				OK button clicked on Conventional Edit Page
		*
		********************************************************************/	
		
		public String okClickEditCargoDet(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.multiEntrySetForward(request,"edit");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			String ret = okClickForCargoDet(request,response,actn);
			return ret;
			
		}
		
		/*********************************************************************
		*
		* Method Name:			onGridDeleteCargo
		* Date of Creation:		07-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				OK button clicked on Cargo Edit Page
		*
		********************************************************************/	
		public String onGridDeleteCargoDel(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception 
		{
		ControllerUtil.multiEntryDelete(actn, CargoDetailEBean.class, "DETAIL_GRID", "bean", request);//M.E.
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "CargoDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Cargo Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Cargo Details");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		
		return ControllerUtil.multiEntryGetForward(request);
		}
		
		
	//Detail Ends
	
	public ICargoSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ICargoSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public CargoEBean getBean() {
		return bean;
	}

	public void setBean(CargoEBean bean) {
		this.bean = bean;
	}

	public CargoDetailEBean getCargo() {
		return cargo;
	}

	public void setCargo(CargoDetailEBean cargo) {
		this.cargo = cargo;
	}

	

}
