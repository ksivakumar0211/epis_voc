package controller.railwayOperation.transaction.rakeGeneration;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.railwayOperation.master.owingRailway.OwingRailwayEBean;
import model.railwayOperation.master.railwayStation.RailwayStationEBean;
import model.railwayOperation.master.wagonType.WagonTypeEBean;
import model.railwayOperation.transaction.assesment.AssesmentHdrEBean;
import model.railwayOperation.transaction.locoRequisition.LocoRequisitionEBean;
import model.railwayOperation.transaction.rakeGeneration.IRakeGenerationSBeaneneric;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.VesselDetailEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class RakeGenerationAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;

	IRakeGenerationSBeaneneric objLocalRemote = null;
	private RakeGenerationHdrEBean bean;
	
	
	private static final String  ADD_PAGE_NAME="Railway Operation.Transaction.Rake Generation.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Transaction.Rake Generation.Edit";
	private static final String VIEW_PAGE_NAME="Railway Operation.Transaction.Rake Generation.View";
	private static final String SHOW_PAGE_NAME="Railway Operation.Transaction.Rake Generation.Show";	
	
	private ArrayList<CntCombo> departureFlagDesc;
	private ArrayList<CntCombo> locoFlagDesc;
	private ArrayList<CntCombo> asstDoneFlagDesc;
	private ArrayList<CntCombo> endrDoneFlagDesc;
	private ArrayList<CntCombo> loadEmpFlagDesc;
	private ArrayList<CntCombo> sealFlagDesc;
	private ArrayList<CntCombo> loadUnloadStatusFlagDesc;
	private ArrayList<CntCombo> rrRecvFlagDesc;
	private ArrayList<CntCombo> unhandleFlagDesc;
	private ArrayList<CntCombo> unconntFlagDesc;
	private ArrayList<CntCombo> cargoContFlag;
	private ArrayList<CntCombo> contSize1Desc;
	private ArrayList<CntCombo> contSize2Desc;
	private ArrayList<CntCombo> ImportExportFlagDesc;
	private ArrayList<CntCombo> cont1loadEmpFlagDesc;
	private ArrayList<CntCombo> cont2loadEmpFlagDesc;
	private ArrayList<CntCombo> privateFlagDesc;
	
	private static int slno=0;
	
	public RakeGenerationAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		departureFlagDesc = new ArrayList<CntCombo>();
		asstDoneFlagDesc = new ArrayList<CntCombo>();
		endrDoneFlagDesc = new ArrayList<CntCombo>();
		loadUnloadStatusFlagDesc = new ArrayList<CntCombo>();
		rrRecvFlagDesc = new ArrayList<CntCombo>();
		
		locoFlagDesc = new ArrayList<CntCombo>();
		locoFlagDesc.add(new CntCombo("Y", "With Loco"));
		locoFlagDesc.add(new CntCombo("N","Without Loco"));
		
		cargoContFlag = new ArrayList<CntCombo>();
		cargoContFlag.add(new CntCombo("C", "Cargo"));
		cargoContFlag.add(new CntCombo("T", "Container")); 
		
		contSize1Desc = new ArrayList<CntCombo>();
		contSize1Desc.add(new CntCombo("T", "20 Feet"));
		contSize1Desc.add(new CntCombo("F","40 Feet")); 
		contSize1Desc.add(new CntCombo("G","Greater than 40 Feet"));
		
		contSize2Desc = new ArrayList<CntCombo>();
		contSize2Desc.add(new CntCombo("T", "20 Feet"));
		contSize2Desc.add(new CntCombo("F","40 Feet")); 
		contSize2Desc.add(new CntCombo("G","Greater than 40 Feet"));
		
		loadEmpFlagDesc = new ArrayList<CntCombo>();
		loadEmpFlagDesc.add(new CntCombo("L", "Load"));
		loadEmpFlagDesc.add(new CntCombo("E","Empty")); 
		
		unconntFlagDesc = new ArrayList<CntCombo>();
		unconntFlagDesc.add(new CntCombo("Y", "Yes"));
		unconntFlagDesc.add(new CntCombo("N","No"));
		
		unhandleFlagDesc = new ArrayList<CntCombo>();
		unhandleFlagDesc.add(new CntCombo("Y", "Yes"));
		unhandleFlagDesc.add(new CntCombo("N","No"));
		
		sealFlagDesc = new ArrayList<CntCombo>();
		sealFlagDesc.add(new CntCombo("Y", "Yes"));
		sealFlagDesc.add(new CntCombo("N","No"));
		
		ImportExportFlagDesc = new ArrayList<CntCombo>();
		ImportExportFlagDesc.add(new CntCombo("I", "Import"));
		ImportExportFlagDesc.add(new CntCombo("E","Export"));
		
		cont1loadEmpFlagDesc = new ArrayList<CntCombo>();
		cont1loadEmpFlagDesc.add(new CntCombo("L", "Load"));
		cont1loadEmpFlagDesc.add(new CntCombo("E","Empty"));
		
		cont2loadEmpFlagDesc = new ArrayList<CntCombo>();
		cont2loadEmpFlagDesc.add(new CntCombo("L", "Load"));
		cont2loadEmpFlagDesc.add(new CntCombo("E","Empty"));
		
		privateFlagDesc = new ArrayList<CntCombo>();
		privateFlagDesc.add(new CntCombo("N","Port"));
		privateFlagDesc.add(new CntCombo("Y", "Private"));
		
		
		
		return null;

	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRakeGenerationSBeaneneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RakeGenerationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRakeGenerationSBeaneneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-MAY-2012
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
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddWagon")) 
		{
			return validateWagon(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditWagon")) 
		{
			return validateWagon(request, response, actn, "edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddVessel")) 
		{
			return validateVessel(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditVessel")) 
		{
			return validateVessel(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateWagon
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateWagon(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			wagonBean = ((RakeGenerationAction) actn).getWagonBean();
		}
		
		
		chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getWagon_no(),"Wagon No","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("wagonBean.wagon_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getWagon_type_cd(),"Wagon Type","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("wagonBean.wagon_type_cd",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getOr_cd(),"Owning Railway","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("wagonBean.or_cd",chkFldErrMsg);
			found = true;
		}
		
		// Commented by Soumita //
		
//		chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getCargo_cont_flag(),"Cargo/Container Flag","M");
//		if (chkFldErrMsg != null) 
//		{				
//			addFieldError("wagonBean.cargo_cont_flag",chkFldErrMsg);
//			found = true;
//		}
		
		//Comment Ends//
		
		chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getCons_cd(),"Consignor","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("wagonBean.cons_cd",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getConsig_cd(),"Consignee","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("wagonBean.consig_cd",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getNo_of_bag(),"No of Bag","PI#3");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("wagonBean.no_of_bag",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getTare_wt(),"Tare Weight","PF#10,3");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("wagonBean.tare_wt",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(wagonBean.getCc(),"No of Bag","PF#6,2");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("wagonBean.cc",chkFldErrMsg);
			found = true;
		}

		if (found)
		{	
			try {
				
				String gridIds[]={"WAGON_GRID"};
				String ebeanClassName[]={WagonDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}

	}
	
	/*********************************************************************
	*
	* Method Name:			validateVessel
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			vesselBean = ((RakeGenerationAction) actn).getVesselBean();
		}
		
	
	 // Added on June-11-2013 for port request	
		
		chkFldErrMsg = ValidateUtil.chkFld(vesselBean.getVessel_no(),"Vessel No","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("vesselBean.vessel_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(vesselBean.getVessel_name(),"Vessel Name","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("vesselBean.vessel_name",chkFldErrMsg);
			found = true;
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"VESSEL_GRID","WAGON_GRID"};
				String ebeanClassName[]={VesselDetailEBean.class.getName(),WagonDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "2");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}

	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

		private Object validateAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((RakeGenerationAction) actn).getBean();
		}
		
		/*chkFldErrMsg = ValidateUtil.chkFld(bean.getTrain_name(),"Train name","M");
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.train_name",chkFldErrMsg);
			found = true;
		}*/
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getArrival_dt(),"Arrival Date Time","MD",null, null); 
		if (chkFldErrMsg != null) 
		{ 
			addFieldError("bean.arrival_dt_s",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_cd(),"Agent","M");
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.agent_cd",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getNo_of_wagon(),"Total No of Wagon","M");
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.no_of_wagon",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_qty(),"Total Cargo Quantity","M");
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.cargo_qty",chkFldErrMsg);
			found = true;
		}
		
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"WAGON_GRID"};
				String ebeanClassName[]={WagonDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				//  Auto-generated catch block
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
	* Method Name:			add
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		this.slno=0;
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		if (actn != null) {
			bean = ((RakeGenerationAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
	
		@SuppressWarnings("rawtypes")
		ArrayList vesselList =ControllerUtil.multiEntryCollectAll("VESSEL_GRID",request);// M.E. ************************
		bean.setVessel(vesselList);// M.E. ************************
		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Rake generation is done Successfully. Generated Rake Number is :<b><font size=\"2\" color=\"blue\">"+((Object[]) ret)[1]+"</font></b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"VESSEL_GRID"};
				String ebeanClassName[]={VesselDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((RakeGenerationAction) actn).setBean(null);
		return show( request,response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings( "rawtypes")
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		
		RakeGenerationHdrEBean ret = (RakeGenerationHdrEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((RakeGenerationAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
	
		// Vessel Tab
		
		ArrayList vessel = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getVessel().toArray(), VesselDetailEBean.class.getName());
		ret.setVessel(null);
		
		if(ret != null)
		{
				ControllerUtil.setShowPageGridData(request, "VESSEL_GRID",vessel,VesselDetailEBean.class.getName());
		}
	  ControllerUtil.multiEntryArrangeAll("VESSEL_GRID", request, vessel,actn);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//ArrayList wagon =ControllerUtil.multiEntryCollectAll("WAGON_GRID",request);
		ArrayList vessel =ControllerUtil.multiEntryCollectAll("VESSEL_GRID",request);
		
		if (actn != null) {
			bean = ((RakeGenerationAction) actn).getBean();
		}
		
		String[] pk = {bean.getRake_no()};
		RakeGenerationHdrEBean oldBean = (RakeGenerationHdrEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
	//	bean.setWagon(wagon);
		bean.setVessel(vessel);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Modified Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
	
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-MAY-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
			String rakeNo= request.getParameter("rake_no_rs");
			String arrivalDt_s= request.getParameter("arrival_dt_s_rs");
			String trainNm= request.getParameter("train_name_rs");
			
			String agent_cd= request.getParameter("agent_cd_rs");
			String agentNm= request.getParameter("agentNm_rs");
			String asst_bill_no= request.getParameter("asst_bill_no_rs");
			
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
			
			String[] obArry = {
					rakeNo,
					arrivalDt_s,
					trainNm,
					agent_cd,
					agentNm,
					asst_bill_no,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
			
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,RakeGenerationHdrEBean.class.getName());
			}
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return "show"; // Forward name

		}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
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
				//	slno=slno-1;
					wagonBean.setSrl_no(String.valueOf(slno));
					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
					
				} else {

					@SuppressWarnings("rawtypes")
					ArrayList al = new ArrayList();
					al.add("Cannot Deleted Record,Load/Unload Flag is not null for this record");
					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
					
				}
					return show(request,response,actn);
			}

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//WAGON DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private WagonDetailEBean wagonBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForWagon
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForWagon(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.setBeanAttributeInRequest(request, "wagonBean");

		wagonBean = ((RakeGenerationAction) actn).getWagonBean();
		
		String otherGrid[]={"VESSEL_GRID"};
		String otherEbean[]={VesselDetailEBean.class.getName()};
		
				////making wagon no:starts////
		
				/*String wagonNo=wagonBean.getWagon_no();
				String wagonType=wagonBean.getWagon_type_cd();
				String or=wagonBean.getOr_cd();
				
				String pkWagonNo=wagonNo+"-"+or+"-"+wagonType;
				
				wagonBean.setWagon_no(pkWagonNo);*/
		
				
				////making wagon no:ends////
		
	//	slno=slno+1;
	//	wagonBean.setSrl_no(String.valueOf(slno));
	//	ControllerUtil.multiEntryAddEdit(actn,wagonBean,"WAGON_GRID",request,WagonDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
	//	ControllerUtil.multiEntryAddEdit(actn,wagonBean,"VESSEL_GRID",request,VesselDetailEBean.class.getName());// M.E
		
   	
		((RakeGenerationAction) actn).setWagonBean(null);
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddWagon
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddWagon(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForWagon(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditWagon
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditWagon(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForWagon(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickWagon
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickWagon(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((RakeGenerationAction)actn).getWagonBean(), "WAGON_GRID", "bean", "wagonBean", request);
		ControllerUtil.setActiveTag(request, "1");
		WagonDetailEBean wagonDtl = ((RakeGenerationAction)actn).getWagonBean();
		String otherGridIds[]={"VESSEL_GRID"};
		String otherEbeanClassName[]={VesselDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			if (wagonDtl.getLoad_unload_status_flag() == null) 
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
			else
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
		}
		String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_WAGON_GRID");
		if(lpk != null ){
			this.makeDisablePK(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
	////spliting wagon no:starts////
	
		String wagonNo=wagonDtl.getWagon_no();
		String[] array=wagonNo.split("-");
		wagonDtl.setWagon_no(array[0]);
		
	////spliting wagon no:ends////
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			enableApprovalMode
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/
	
	private void makeDisablePK(HttpServletRequest request) {
		request.setAttribute("_DISABLE_WAGON", "true");
	}
	

	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteWagon
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteWagon(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, WagonDetailEBean.class, "WAGON_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteWagon(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else {
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record,Load/Unload Flag is not null for this record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"WAGON_GRID"};
		String ebeanClassName[]={WagonDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);

	}
	

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//WAGON DETAIL ENTRY EMD
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//VESSEL DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	
	private VesselDetailEBean vesselBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForVessel
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForVessel(HttpServletRequest request,
	HttpServletResponse response, Object actn) throws Exception 
	{
	
	vesselBean = ((RakeGenerationAction) actn).getVesselBean();
	
	String otherGrid[]={"WAGON_GRID"};
	String otherEbean[]={WagonDetailEBean.class.getName()};
	
	ControllerUtil.multiEntryAddEdit(actn,vesselBean,"VESSEL_GRID",request,VesselDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
	
	((RakeGenerationAction) actn).setVesselBean(null);
	ControllerUtil.setActiveTag(request, "2");
	
	return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddVessel
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddVessel(HttpServletRequest request,
	HttpServletResponse response, Object actn) throws Exception 
	{
	ControllerUtil.multiEntrySetForward(request,"add");
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	String ret = okClickForVessel(request,response,actn);
	return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditVessel
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditVessel(HttpServletRequest request,
	HttpServletResponse response, Object actn) throws Exception {
	
	ControllerUtil.multiEntrySetForward(request,"edit");
	ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	String ret = okClickForVessel(request,response,actn);
	return ret;
	
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickVessel
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickVessel(HttpServletRequest request,
	HttpServletResponse response, Object actn) throws Exception 
	{
	
	ControllerUtil.multiEntryGet(actn, ((RakeGenerationAction)actn).getVesselBean(), "VESSEL_GRID", "bean", "vesselBean", request);
	ControllerUtil.setActiveTag(request, "2");

	String otherGridIds[]={"WAGON_GRID"};
	String otherEbeanClassName[]={WagonDetailEBean.class.getName()};
	
	ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
	if(ControllerUtil.multiEntryGetForward(request).equals("add"))
	{
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	}
	else
	{
	ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	}
	return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteVessel
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteVessel(HttpServletRequest request,
	HttpServletResponse response, Object actn) throws Exception 
	{
	ControllerUtil.multiEntryDelete(actn, VesselDetailEBean.class, "VESSEL_GRID", "bean", request);//M.E.
	String strPKs = (String) request.getParameter("pk");
	
	StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
	String[] pkValArry = new String[stPkValues.countTokens()];
	Object ret =null;
	if(pkValArry.length>0){
	int i = 0;
	while (stPkValues.hasMoreTokens())
	pkValArry[i++] = stPkValues.nextToken();
	
	
	ret = objLocalRemote.deleteVessel(pkValArry);
	}
	if(ret==null || ((String[])ret)[0].equals("success"))
	{
	@SuppressWarnings("rawtypes")
	ArrayList al = new ArrayList();
	al.add("Record Deleted Successfully");
	ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
	}
	else {
	ArrayList al = new ArrayList();
	al.add("Cannot Deleted Record");
	ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
	
	}
	
	ControllerUtil.setActiveTag(request, "2");
	
	String gridIds[]={"WAGON_GRID"};
	String ebeanClassName[]={WagonDetailEBean.class.getName()};
	
	ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
	
	if(ControllerUtil.multiEntryGetForward(request).equals("add"))
	{
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	}
	else
	{
	ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	}
	
	return ControllerUtil.multiEntryGetForward(request);
	
	}
	
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//VESSEL DETAIL ENTRY EMD
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgent(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookUPAgent(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
	 {
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPAgent(new String[]{"agent",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpSourceStation
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpSourceStation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpSourceStation(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, RailwayStationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookUPSourceStation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPSourceStation(new String[]{"stn_name",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocoIndentNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpLocoIndentNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLocoIndentNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LocoRequisitionEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpWagonType
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpWagonType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpWagonType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, WagonTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpOwingRailway
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpOwingRailway(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpOwingRailway(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, OwingRailwayEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoType(params);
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
	* Method Name:			lookUpCargo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargo(params);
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
	* Method Name:			lookUpConsignor
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpConsignor(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpConsignor(params);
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
	* Method Name:			lookUpConsignee
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpConsignee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpConsignee(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ConsigneeExporterMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	public String lookUPConsignee(HttpServletRequest request,HttpServletResponse response, Object actn) throws Exception
	 {
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookUPConsignee(new String[]{"rake_consignee_name",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	
	}
	/*********************************************************************
	*
	* Method Name:			lookUpForVslDtl
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpForVslDtl(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpForVslDtl(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, EquipmentVcnIndentVWEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAsstBillNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAsstBillNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAsstBillNo("x");
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AssesmentHdrEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	public RakeGenerationHdrEBean getBean() {
		return bean;
	}

	public void setBean(RakeGenerationHdrEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getDepartureFlagDesc() {
		return departureFlagDesc;
	}

	public void setDepartureFlagDesc(ArrayList<CntCombo> departureFlagDesc) {
		this.departureFlagDesc = departureFlagDesc;
	}

	public ArrayList<CntCombo> getLocoFlagDesc() {
		return locoFlagDesc;
	}

	public void setLocoFlagDesc(ArrayList<CntCombo> locoFlagDesc) {
		this.locoFlagDesc = locoFlagDesc;
	}

	public ArrayList<CntCombo> getAsstDoneFlagDesc() {
		return asstDoneFlagDesc;
	}

	public void setAsstDoneFlagDesc(ArrayList<CntCombo> asstDoneFlagDesc) {
		this.asstDoneFlagDesc = asstDoneFlagDesc;
	}

	public ArrayList<CntCombo> getEndrDoneFlagDesc() {
		return endrDoneFlagDesc;
	}

	public void setEndrDoneFlagDesc(ArrayList<CntCombo> endrDoneFlagDesc) {
		this.endrDoneFlagDesc = endrDoneFlagDesc;
	}

	public ArrayList<CntCombo> getLoadEmpFlagDesc() {
		return loadEmpFlagDesc;
	}

	public void setLoadEmpFlagDesc(ArrayList<CntCombo> loadEmpFlagDesc) {
		this.loadEmpFlagDesc = loadEmpFlagDesc;
	}

	public ArrayList<CntCombo> getSealFlagDesc() {
		return sealFlagDesc;
	}

	public void setSealFlagDesc(ArrayList<CntCombo> sealFlagDesc) {
		this.sealFlagDesc = sealFlagDesc;
	}

	public ArrayList<CntCombo> getLoadUnloadStatusFlagDesc() {
		return loadUnloadStatusFlagDesc;
	}

	public void setLoadUnloadStatusFlagDesc(
			ArrayList<CntCombo> loadUnloadStatusFlagDesc) {
		this.loadUnloadStatusFlagDesc = loadUnloadStatusFlagDesc;
	}

	public ArrayList<CntCombo> getRrRecvFlagDesc() {
		return rrRecvFlagDesc;
	}

	public void setRrRecvFlagDesc(ArrayList<CntCombo> rrRecvFlagDesc) {
		this.rrRecvFlagDesc = rrRecvFlagDesc;
	}

	public ArrayList<CntCombo> getUnhandleFlagDesc() {
		return unhandleFlagDesc;
	}

	public void setUnhandleFlagDesc(ArrayList<CntCombo> unhandleFlagDesc) {
		this.unhandleFlagDesc = unhandleFlagDesc;
	}

	public ArrayList<CntCombo> getUnconntFlagDesc() {
		return unconntFlagDesc;
	}

	public void setUnconntFlagDesc(ArrayList<CntCombo> unconntFlagDesc) {
		this.unconntFlagDesc = unconntFlagDesc;
	}

	public ArrayList<CntCombo> getCargoContFlag() {
		return cargoContFlag;
	}

	public void setCargoContFlag(ArrayList<CntCombo> cargoContFlag) {
		this.cargoContFlag = cargoContFlag;
	}

	public ArrayList<CntCombo> getContSize1Desc() {
		return contSize1Desc;
	}

	public void setContSize1Desc(ArrayList<CntCombo> contSize1Desc) {
		this.contSize1Desc = contSize1Desc;
	}

	public ArrayList<CntCombo> getContSize2Desc() {
		return contSize2Desc;
	}

	public void setContSize2Desc(ArrayList<CntCombo> contSize2Desc) {
		this.contSize2Desc = contSize2Desc;
	}

	public ArrayList<CntCombo> getImportExportFlagDesc() {
		return ImportExportFlagDesc;
	}

	public void setImportExportFlagDesc(ArrayList<CntCombo> importExportFlagDesc) {
		ImportExportFlagDesc = importExportFlagDesc;
	}

	public WagonDetailEBean getWagonBean() {
		return wagonBean;
	}

	public void setWagonBean(WagonDetailEBean wagonBean) {
		this.wagonBean = wagonBean;
	}

	public VesselDetailEBean getVesselBean() {
		return vesselBean;
	}

	public void setVesselBean(VesselDetailEBean vesselBean) {
		this.vesselBean = vesselBean;
	}

	public ArrayList<CntCombo> getCont1loadEmpFlagDesc() {
		return cont1loadEmpFlagDesc;
	}

	public void setCont1loadEmpFlagDesc(ArrayList<CntCombo> cont1loadEmpFlagDesc) {
		this.cont1loadEmpFlagDesc = cont1loadEmpFlagDesc;
	}

	public ArrayList<CntCombo> getCont2loadEmpFlagDesc() {
		return cont2loadEmpFlagDesc;
	}

	public void setCont2loadEmpFlagDesc(ArrayList<CntCombo> cont2loadEmpFlagDesc) {
		this.cont2loadEmpFlagDesc = cont2loadEmpFlagDesc;
	}

	public ArrayList<CntCombo> getPrivateFlagDesc() {
		return privateFlagDesc;
	}

	public void setPrivateFlagDesc(ArrayList<CntCombo> privateFlagDesc) {
		this.privateFlagDesc = privateFlagDesc;
	}

	public static int getSlno() {
		return slno;
	}

	public static void setSlno(int slno) {
		RakeGenerationAction.slno = slno;
	}
	
}
	
	