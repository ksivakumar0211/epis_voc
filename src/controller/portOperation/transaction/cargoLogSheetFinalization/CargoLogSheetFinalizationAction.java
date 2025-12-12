package controller.portOperation.transaction.cargoLogSheetFinalization;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.transaction.cargoLogSheetFinalization.ICargoLogSheetFinalizationSBeanGeneric;
import model.portOperation.transaction.cargologsheet.CargoLogSheetCargoDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetContainerDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetContainerSummaryDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetEmployeeEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetEquipmentDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetGangDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetPassengerDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetStoppageDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetTankerDetailEBean;
import model.util.ModelUtil;
import controller.common.pageControl.CntCombo;
import controller.portOperation.transaction.cargoLogSheet.CargoLogSheetAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class CargoLogSheetFinalizationAction extends CommonActionHandler {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ICargoLogSheetFinalizationSBeanGeneric  objLocalRemote = null;
	private CargoLogSheetHdrEBean bean;
	private CargoLogSheetContainerSummaryDetailEBean containerSummaryBean;

	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet Finalization.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet Finalization.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet Finalization.Show";	
	
	
	private ArrayList<CntCombo> activityDesc;
	private ArrayList<CntCombo> ietFlagDesc;
	private ArrayList<CntCombo> bunkeringDesc;
	private ArrayList<CntCombo> shiftCarneDesc;
	private ArrayList<CntCombo> lighterageDesc;
	private ArrayList<CntCombo> boardOrShoreDesc;
	private ArrayList<CntCombo> stoppageAccountDesc;
	private ArrayList<CntCombo> detentionTypeDesc;
	private ArrayList<CntCombo> exemptionFlagDesc;
	private ArrayList<CntCombo> refferContFlagDesc;
	private ArrayList<CntCombo> contOfOtherPortDesc;
	private ArrayList<CntCombo> hazardousDesc;
	private ArrayList<CntCombo> boardingDismarkDesc;
	private ArrayList<CntCombo> portPrivateDesc;
	private ArrayList<CntCombo> idleFlagDesc;
	private ArrayList<CntCombo> slbDesc;
	private ArrayList<CntCombo> containerLengthList;
	private ArrayList<CntCombo> workStatusList;
	private ArrayList<CntCombo> cargoHatchList;
	private ArrayList<CntCombo> cargoHookList;
	private ArrayList<CntCombo> stoppageTypeList;
	
	public CargoLogSheetFinalizationAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		15-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		activityDesc = new ArrayList<CntCombo>();
		ietFlagDesc = new ArrayList<CntCombo>();
		bunkeringDesc = new ArrayList<CntCombo>();
		shiftCarneDesc = new ArrayList<CntCombo>();
		lighterageDesc = new ArrayList<CntCombo>();
		boardOrShoreDesc = new ArrayList<CntCombo>();
		stoppageAccountDesc = new ArrayList<CntCombo>();
		detentionTypeDesc = new ArrayList<CntCombo>();
		exemptionFlagDesc = new ArrayList<CntCombo>();
		refferContFlagDesc = new ArrayList<CntCombo>();
		contOfOtherPortDesc = new ArrayList<CntCombo>();
		hazardousDesc = new ArrayList<CntCombo>();
		boardingDismarkDesc = new ArrayList<CntCombo>();
		portPrivateDesc = new ArrayList<CntCombo>();
		idleFlagDesc = new ArrayList<CntCombo>();
		slbDesc = new ArrayList<CntCombo>();
		containerLengthList = new ArrayList<CntCombo>();
		workStatusList = new ArrayList<CntCombo>();
		cargoHatchList = new ArrayList<CntCombo>();
		cargoHookList = new ArrayList<CntCombo>();
		stoppageTypeList = new ArrayList<CntCombo>();
		
		ietFlagDesc.add(new CntCombo("I", "Import"));
		ietFlagDesc.add(new CntCombo("E", "Export")); 
		ietFlagDesc.add(new CntCombo("T", "Transhipment")); 
		
		bunkeringDesc.add(new CntCombo("N", "Normal"));
		bunkeringDesc.add(new CntCombo("D", "Double"));
		bunkeringDesc.add(new CntCombo("T", "Triple")); 
		
		lighterageDesc.add(new CntCombo("N", "No")); 
		lighterageDesc.add(new CntCombo("Y", "Yes"));
		
//		shiftCarneDesc.add(new CntCombo("Y", "Yes"));
//		shiftCarneDesc.add(new CntCombo("N", "No")); 
		
		shiftCarneDesc.add(new CntCombo("S", "Ship Derrick"));
		shiftCarneDesc.add(new CntCombo("C", "Crane")); 
		shiftCarneDesc.add(new CntCombo("E", "PortEquipment"));
		shiftCarneDesc.add(new CntCombo("R", "Private Crane")); 
		shiftCarneDesc.add(new CntCombo("L", "Pipeline"));
		shiftCarneDesc.add(new CntCombo("V", "Conveyer")); 

		
		boardOrShoreDesc.add(new CntCombo("B", "Board"));
		boardOrShoreDesc.add(new CntCombo("S", "Shore")); 
		
		stoppageAccountDesc.add(new CntCombo("A", "Agent"));
		stoppageAccountDesc.add(new CntCombo("P", "Port")); 
		
		detentionTypeDesc.add(new CntCombo("W", "Worked"));
		detentionTypeDesc.add(new CntCombo("I", "Idle")); 
		
		refferContFlagDesc.add(new CntCombo("N", "No")); 
		refferContFlagDesc.add(new CntCombo("Y", "Yes"));
		
		contOfOtherPortDesc.add(new CntCombo("N", "No")); 
		contOfOtherPortDesc.add(new CntCombo("Y", "Yes"));
		
		exemptionFlagDesc.add(new CntCombo("N", "No"));
		exemptionFlagDesc.add(new CntCombo("Y", "Yes"));
		
		portPrivateDesc.add(new CntCombo("P", "Port"));
		portPrivateDesc.add(new CntCombo("V", "Private"));
		
		idleFlagDesc.add(new CntCombo("Y", "Yes"));
		idleFlagDesc.add(new CntCombo("N", "No"));
		
		boardingDismarkDesc.add(new CntCombo("B", "Boarding"));
		boardingDismarkDesc.add(new CntCombo("D", "Dismark"));
		
		hazardousDesc.add(new CntCombo("Y", "Yes"));
		hazardousDesc.add(new CntCombo("N", "No"));
		
		activityDesc.add(new CntCombo("Y", "Finalized"));
		activityDesc.add(new CntCombo("N", "Non Finalized")); 
		
		slbDesc.add(new CntCombo("S", "Sling"));
		slbDesc.add(new CntCombo("G", "Grab"));
	//  slbDesc.add(new CntCombo("B", "Bulk"));
		slbDesc.add(new CntCombo("A", "Bags"));
		slbDesc.add(new CntCombo("C", "Conveyor"));
	//  slbDesc.add(new CntCombo("P", "Pipeline"));
		slbDesc.add(new CntCombo("O", "Others"));
		
		containerLengthList.add(new CntCombo("20", "20"));
		containerLengthList.add(new CntCombo("40", "40"));
		containerLengthList.add(new CntCombo("45", "45"));
		containerLengthList.add(new CntCombo("48", "48"));
		containerLengthList.add(new CntCombo("53", "53"));
		
		workStatusList.add(new CntCombo("S", "Start"));
		workStatusList.add(new CntCombo("W", "WIP"));
		workStatusList.add(new CntCombo("C", "Completion"));
		
		cargoHatchList.add(new CntCombo("0", "0"));
		cargoHatchList.add(new CntCombo("1", "1"));
		cargoHatchList.add(new CntCombo("2", "2"));
		cargoHatchList.add(new CntCombo("3", "3"));
		cargoHatchList.add(new CntCombo("4", "4"));
		cargoHatchList.add(new CntCombo("5", "5"));
		cargoHatchList.add(new CntCombo("6", "6"));
		cargoHatchList.add(new CntCombo("7", "7"));
		cargoHatchList.add(new CntCombo("9", "8"));
		
		cargoHookList.add(new CntCombo("0", "0"));
		cargoHookList.add(new CntCombo("1", "1"));
		cargoHookList.add(new CntCombo("2", "2"));
		cargoHookList.add(new CntCombo("3", "3"));
		
		stoppageTypeList.add(new CntCombo("P", "PRE"));
		stoppageTypeList.add(new CntCombo("D", "DURING"));
		stoppageTypeList.add(new CntCombo("O", "POST"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		15-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoLogSheetFinalizationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoLogSheetFinalizationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoLogSheetFinalizationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		15-JUNE-2012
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
	* Date of Creation:		15-JUNE-2012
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
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		15-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate Header Page
	*
	********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((CargoLogSheetFinalizationAction) actn).getBean();
		}
		
		if (bean.getLogsheet_date_s() == null || bean.getLogsheet_date_s().equals("") || bean.getLogsheet_date_s().length() <= 0) 
		{
			addFieldError("bean.logsheet_date_s","Log Sheet Date is required");
			found = true;
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
										CargoLogSheetGangDetailEBean.class.getName(),
										CargoLogSheetContainerDetailEBean.class.getName(),
										CargoLogSheetStoppageDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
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
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes" })
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		CargoLogSheetHdrEBean ret = (CargoLogSheetHdrEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		if (actn != null)
			((CargoLogSheetFinalizationAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Cargo Tab
		ArrayList cargo = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getCargo().toArray(), CargoLogSheetCargoDetailEBean.class.getName());
		ret.setCargo(null);

		// Gang Tab
		ArrayList gang = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getGang().toArray(), CargoLogSheetGangDetailEBean.class.getName());
		ret.setGang(null);

		// Container Tab
		ArrayList container = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getContainer().toArray(), CargoLogSheetContainerDetailEBean.class.getName());
		ret.setContainer(null);
		
		// Stoppage Tab
		ArrayList stoppage = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getStoppage().toArray(), CargoLogSheetStoppageDetailEBean.class.getName());
		ret.setStoppage(null);
		
		// Equipment Tab
		ArrayList equipment = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getEquipment().toArray(), CargoLogSheetEquipmentDetailEBean.class.getName());
		ret.setEquipment(null);
		
		// Passenger Tab
		ArrayList passenger = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getPassenger().toArray(), CargoLogSheetPassengerDetailEBean.class.getName());
		ret.setPassenger(null);

		// Tanker Tab
		ArrayList tanker = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getTanker().toArray(), CargoLogSheetTankerDetailEBean.class.getName());
		ret.setTanker(null);
		
		// Employee Tab
		ArrayList employee = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getEmployee().toArray(), CargoLogSheetEmployeeEBean.class.getName());
		ret.setEmployee(null);
		
		// NEW Container Summary Tab : Starts

		ArrayList containerSummary = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getContainerSummary().toArray(), CargoLogSheetContainerSummaryDetailEBean.class.getName());
		ret.setContainerSummary(null);
		if (actn != null)
		{
			if(containerSummary != null)
				((CargoLogSheetFinalizationAction) actn).setContainerSummaryBean((CargoLogSheetContainerSummaryDetailEBean) containerSummary.get(0));
		}
		// NEW Container Summary Tab : Ends
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "CARGO_GRID",cargo,CargoLogSheetCargoDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "GANG_GRID",gang,CargoLogSheetGangDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "CONTAINER_GRID",container,CargoLogSheetContainerDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "STOPPAGE_GRID",stoppage,CargoLogSheetStoppageDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "EQUIPMENT_GRID",equipment,CargoLogSheetEquipmentDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "PASSENGER_GRID",passenger,CargoLogSheetPassengerDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "TANKER_GRID",tanker,CargoLogSheetTankerDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "EMPLOYEE_GRID",employee,CargoLogSheetEmployeeEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("CARGO_GRID", request, cargo,actn);
		ControllerUtil.multiEntryArrangeAll("GANG_GRID", request, gang,actn);
		ControllerUtil.multiEntryArrangeAll("CONTAINER_GRID", request, container,actn);
		ControllerUtil.multiEntryArrangeAll("STOPPAGE_GRID", request, stoppage,actn);
		ControllerUtil.multiEntryArrangeAll("EQUIPMENT_GRID", request, equipment,actn);
		ControllerUtil.multiEntryArrangeAll("PASSENGER_GRID", request, passenger,actn);
		ControllerUtil.multiEntryArrangeAll("TANKER_GRID", request, tanker,actn);
		ControllerUtil.multiEntryArrangeAll("EMPLOYEE_GRID", request, employee,actn);
		
		if(bean.getLog_sheet_activity() != null && bean.getLog_sheet_activity().equals("Y"))
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			this.enableFinalizationMode(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		// for total idle hours calculation : Start
		
		double totalIdleHours=0;
		for(int i=0;stoppage != null && i<stoppage.size();i++)
		{
			CargoLogSheetStoppageDetailEBean st=(CargoLogSheetStoppageDetailEBean) stoppage.get(i);
			double dtnDuration=Double.parseDouble(st.getDtn_duration());
			
			totalIdleHours = totalIdleHours+dtnDuration;
		}
		totalIdleHours=totalIdleHours/60;
		
		
		bean.setTotal_idle_hours(Double.toString(totalIdleHours));
		
		// for total idle hours calculation : End

		
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null) {
			bean = ((CargoLogSheetFinalizationAction) actn).getBean();
		}
		String pk=bean.getLog_sheet_no();
		CargoLogSheetHdrEBean oldBean = (CargoLogSheetHdrEBean) objLocalRemote.getByPK(pk);
		oldBean.setLog_sheet_activity(bean.getLog_sheet_activity());
		
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		Object ret = objLocalRemote.edit(oldBean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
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
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String logSheetNo=(String) request.getParameter("log_sheet_no_rs");
		String vesselNo=(String) request.getParameter("vessel_no_rs");
		String logSheetDateString=(String) request.getParameter("logsheet_date_s_rs");
		String shift=(String) request.getParameter("shift_name_rs");
		String location=(String) request.getParameter("location_name_rs");
		String activity=(String) request.getParameter("log_sheet_activity_desc_rs");
		String workCommence=(String) request.getParameter("work_commence_time_s_rs");
		String workFinish=(String) request.getParameter("work_finish_time_s_rs");
		
		if(logSheetNo==null)
			logSheetNo="";
		if(vesselNo==null)
			vesselNo="";
		if(logSheetDateString==null)
			logSheetDateString="";
		if(shift==null)
			shift="";
		if(location==null)
			location="";
		if(activity==null)
			activity="";
		if(workCommence==null)
			workCommence="";
		if(workFinish==null)
			workFinish="";
		
		String[] param={logSheetNo,vesselNo,logSheetDateString,shift,location,activity,workCommence,workFinish};
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CargoLogSheetHdrEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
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
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		return show(request,response,actn);
	}
	
	/********************************
	 * Cargo Detail : Start
	 ********************************/
	
	private CargoLogSheetCargoDetailEBean cargoBean;
	
	/*********************************************************************
	*
	* Method Name:			onGridClickCargo
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetFinalizationAction)actn).getCargoBean(), "CARGO_GRID", "bean", "cargoBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGrid[]={"GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		if(bean.getLog_sheet_activity() == null)
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			this.enableFinalizationMode(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}

		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/********************************
	 * Cargo Detail : End
	 ********************************/
	
	/********************************
	 * Gang Detail : Start
	 ********************************/
	private CargoLogSheetGangDetailEBean gangBean;
	
	/*********************************************************************
	*
	* Method Name:			onGridClickGang
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickGang(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetFinalizationAction)actn).getGangBean(), "GANG_GRID", "bean", "gangBean", request);
		ControllerUtil.setActiveTag(request, "3");
		
		String otherGrid[]={"CARGO_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		if(bean.getLog_sheet_activity() == null)
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			this.enableFinalizationMode(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}

		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	/********************************
	 * Gang Detail : End
	 *******************************/
	
	/*******************************
	 * Container Detail : Start
	 *******************************/
	private CargoLogSheetContainerDetailEBean containerBean;
	
	/*********************************************************************
	*
	* Method Name:			onGridClickContainer
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetFinalizationAction)actn).getContainerBean(), "CONTAINER_GRID", "bean", "containerBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		if(bean.getLog_sheet_activity() == null)
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			this.enableFinalizationMode(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}

		
		return ControllerUtil.multiEntryGetForward(request);
	}
	

	
	/*******************************
	 * Container Detail : End
	 *******************************/
	
	/*******************************
	 * Stoppage Detail : Start 
	 *******************************/
	private CargoLogSheetStoppageDetailEBean stoppageBean;
	
	/*********************************************************************
	*
	* Method Name:			onGridClickStoppage
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickStoppage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetFinalizationAction)actn).getStoppageBean(), "STOPPAGE_GRID", "bean", "stoppageBean", request);
		ControllerUtil.setActiveTag(request, "4");
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		if(bean.getLog_sheet_activity() == null)
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			this.enableFinalizationMode(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}

		
		return ControllerUtil.multiEntryGetForward(request);
	}
	

	
	/*******************************
	 * Stoppage Detail : End
	 *******************************/
	
	/*******************************
	 * Equipment Detail : Start 
	 *******************************/
	private CargoLogSheetEquipmentDetailEBean equipmentBean;
	
	/*********************************************************************
	*
	* Method Name:			onGridClickEquipment
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetFinalizationAction)actn).getEquipmentBean(), "EQUIPMENT_GRID", "bean", "equipmentBean", request);
		ControllerUtil.setActiveTag(request, "5");
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		if(bean.getLog_sheet_activity() == null)
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			this.enableFinalizationMode(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*******************************
	 * Equipment Detail : End
	 *******************************/
	
	/*******************************
	 * Passenger Detail : Start 
	 *******************************/
	private CargoLogSheetPassengerDetailEBean passengerBean;
	
	/*********************************************************************
	*
	* Method Name:			onGridClickPassenger
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickPassenger(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetFinalizationAction)actn).getPassengerBean(), "PASSENGER_GRID", "bean", "passengerBean", request);
		ControllerUtil.setActiveTag(request, "6");
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		if(bean.getLog_sheet_activity() == null)
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			this.enableFinalizationMode(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*******************************
	 * Passenger Detail : End
	 *******************************/

	/*******************************
	 * Tanker Detail : Start 
	 *******************************/
	private CargoLogSheetTankerDetailEBean tankerBean;

	
	/*********************************************************************
	*
	* Method Name:			onGridClickTanker
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickTanker(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetFinalizationAction)actn).getTankerBean(), "TANKER_GRID", "bean", "tankerBean", request);
		ControllerUtil.setActiveTag(request, "7");
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		if(bean.getLog_sheet_activity() == null)
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			this.enableFinalizationMode(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
			
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*******************************
	 * Tanker Detail : End
	 *******************************/

	/*******************************
	 * Employee Detail : Start
	 *******************************/
	private CargoLogSheetEmployeeEBean employeeBean;
	
	/*********************************************************************
	*
	* Method Name:			onGridClickEmployee
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickEmployee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetFinalizationAction)actn).getEmployeeBean(), "EMPLOYEE_GRID", "bean", "employeeBean", request);
		//ControllerUtil.setActiveTag(request, "8");
		ControllerUtil.setActiveTag(request, "7");
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		if(bean.getLog_sheet_activity() == null)
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			this.enableFinalizationMode(request);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*******************************
	 * Employee Detail : End
	 *******************************/


	
	public CargoLogSheetHdrEBean getBean() {
		return bean;
	}

	private void enableFinalizationMode(HttpServletRequest request) {
		request.setAttribute("_PAGE_FINALIZATION_MODE_ENABLED", "true");
	}
	
	public void setBean(CargoLogSheetHdrEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getIetFlagDesc() {
		return ietFlagDesc;
	}

	public void setIetFlagDesc(ArrayList<CntCombo> ietFlagDesc) {
		this.ietFlagDesc = ietFlagDesc;
	}

	public CargoLogSheetCargoDetailEBean getCargoBean() {
		return cargoBean;
	}

	public void setCargoBean(CargoLogSheetCargoDetailEBean cargoBean) {
		this.cargoBean = cargoBean;
	}

	public CargoLogSheetGangDetailEBean getGangBean() {
		return gangBean;
	}

	public void setGangBean(CargoLogSheetGangDetailEBean gangBean) {
		this.gangBean = gangBean;
	}

	public CargoLogSheetContainerDetailEBean getContainerBean() {
		return containerBean;
	}

	public void setContainerBean(CargoLogSheetContainerDetailEBean containerBean) {
		this.containerBean = containerBean;
	}

	public CargoLogSheetStoppageDetailEBean getStoppageBean() {
		return stoppageBean;
	}

	public void setStoppageBean(CargoLogSheetStoppageDetailEBean stoppageBean) {
		this.stoppageBean = stoppageBean;
	}

	public ArrayList<CntCombo> getBunkeringDesc() {
		return bunkeringDesc;
	}

	public void setBunkeringDesc(ArrayList<CntCombo> bunkeringDesc) {
		this.bunkeringDesc = bunkeringDesc;
	}

	public ArrayList<CntCombo> getShiftCarneDesc() {
		return shiftCarneDesc;
	}

	public void setShiftCarneDesc(ArrayList<CntCombo> shiftCarneDesc) {
		this.shiftCarneDesc = shiftCarneDesc;
	}

	public ArrayList<CntCombo> getLighterageDesc() {
		return lighterageDesc;
	}

	public void setLighterageDesc(ArrayList<CntCombo> lighterageDesc) {
		this.lighterageDesc = lighterageDesc;
	}

	public ArrayList<CntCombo> getBoardOrShoreDesc() {
		return boardOrShoreDesc;
	}

	public void setBoardOrShoreDesc(ArrayList<CntCombo> boardOrShoreDesc) {
		this.boardOrShoreDesc = boardOrShoreDesc;
	}

	public ArrayList<CntCombo> getStoppageAccountDesc() {
		return stoppageAccountDesc;
	}

	public void setStoppageAccountDesc(ArrayList<CntCombo> stoppageAccountDesc) {
		this.stoppageAccountDesc = stoppageAccountDesc;
	}

	public ArrayList<CntCombo> getDetentionTypeDesc() {
		return detentionTypeDesc;
	}

	public void setDetentionTypeDesc(ArrayList<CntCombo> detentionTypeDesc) {
		this.detentionTypeDesc = detentionTypeDesc;
	}

	public ArrayList<CntCombo> getActivityDesc() {
		return activityDesc;
	}

	public void setActivityDesc(ArrayList<CntCombo> activityDesc) {
		this.activityDesc = activityDesc;
	}

	public CargoLogSheetEquipmentDetailEBean getEquipmentBean() {
		return equipmentBean;
	}

	public void setEquipmentBean(CargoLogSheetEquipmentDetailEBean equipmentBean) {
		this.equipmentBean = equipmentBean;
	}

	public CargoLogSheetPassengerDetailEBean getPassengerBean() {
		return passengerBean;
	}

	public void setPassengerBean(CargoLogSheetPassengerDetailEBean passengerBean) {
		this.passengerBean = passengerBean;
	}

	public CargoLogSheetTankerDetailEBean getTankerBean() {
		return tankerBean;
	}

	public void setTankerBean(CargoLogSheetTankerDetailEBean tankerBean) {
		this.tankerBean = tankerBean;
	}

	public ArrayList<CntCombo> getExemptionFlagDesc() {
		return exemptionFlagDesc;
	}

	public void setExemptionFlagDesc(ArrayList<CntCombo> exemptionFlagDesc) {
		this.exemptionFlagDesc = exemptionFlagDesc;
	}

	public ArrayList<CntCombo> getRefferContFlagDesc() {
		return refferContFlagDesc;
	}

	public void setRefferContFlagDesc(ArrayList<CntCombo> refferContFlagDesc) {
		this.refferContFlagDesc = refferContFlagDesc;
	}

	public ArrayList<CntCombo> getContOfOtherPortDesc() {
		return contOfOtherPortDesc;
	}

	public void setContOfOtherPortDesc(ArrayList<CntCombo> contOfOtherPortDesc) {
		this.contOfOtherPortDesc = contOfOtherPortDesc;
	}

	public ArrayList<CntCombo> getHazardousDesc() {
		return hazardousDesc;
	}

	public void setHazardousDesc(ArrayList<CntCombo> hazardousDesc) {
		this.hazardousDesc = hazardousDesc;
	}

	public ArrayList<CntCombo> getBoardingDismarkDesc() {
		return boardingDismarkDesc;
	}

	public void setBoardingDismarkDesc(ArrayList<CntCombo> boardingDismarkDesc) {
		this.boardingDismarkDesc = boardingDismarkDesc;
	}

	public ArrayList<CntCombo> getPortPrivateDesc() {
		return portPrivateDesc;
	}

	public void setPortPrivateDesc(ArrayList<CntCombo> portPrivateDesc) {
		this.portPrivateDesc = portPrivateDesc;
	}

	public ArrayList<CntCombo> getIdleFlagDesc() {
		return idleFlagDesc;
	}

	public void setIdleFlagDesc(ArrayList<CntCombo> idleFlagDesc) {
		this.idleFlagDesc = idleFlagDesc;
	}

	public ArrayList<CntCombo> getSlbDesc() {
		return slbDesc;
	}

	public void setSlbDesc(ArrayList<CntCombo> slbDesc) {
		this.slbDesc = slbDesc;
	}

	public CargoLogSheetEmployeeEBean getEmployeeBean() {
		return employeeBean;
	}

	public void setEmployeeBean(CargoLogSheetEmployeeEBean employeeBean) {
		this.employeeBean = employeeBean;
	}

	public ArrayList<CntCombo> getContainerLengthList() {
		return containerLengthList;
	}

	public void setContainerLengthList(ArrayList<CntCombo> containerLengthList) {
		this.containerLengthList = containerLengthList;
	}

	public ArrayList<CntCombo> getWorkStatusList() {
		return workStatusList;
	}

	public void setWorkStatusList(ArrayList<CntCombo> workStatusList) {
		this.workStatusList = workStatusList;
	}

	public ArrayList<CntCombo> getCargoHatchList() {
		return cargoHatchList;
	}

	public void setCargoHatchList(ArrayList<CntCombo> cargoHatchList) {
		this.cargoHatchList = cargoHatchList;
	}

	public ArrayList<CntCombo> getCargoHookList() {
		return cargoHookList;
	}

	public void setCargoHookList(ArrayList<CntCombo> cargoHookList) {
		this.cargoHookList = cargoHookList;
	}

	public CargoLogSheetContainerSummaryDetailEBean getContainerSummaryBean() {
		return containerSummaryBean;
	}

	public void setContainerSummaryBean(
			CargoLogSheetContainerSummaryDetailEBean containerSummaryBean) {
		this.containerSummaryBean = containerSummaryBean;
	}

	public ArrayList<CntCombo> getStoppageTypeList() {
		return stoppageTypeList;
	}

	public void setStoppageTypeList(ArrayList<CntCombo> stoppageTypeList) {
		this.stoppageTypeList = stoppageTypeList;
	}
	
}
