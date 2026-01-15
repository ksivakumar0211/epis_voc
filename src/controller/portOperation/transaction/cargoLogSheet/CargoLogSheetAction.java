package controller.portOperation.transaction.cargoLogSheet;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.employee.CHLPEmployeeEBean;
import model.chlp.master.shift.CHLPShiftEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.equipment.master.equipdetails.EquipmentDetailsDetailEBean;
import model.equipment.transaction.pvtEquipLicenseGeneration.PvtEquipmentLicenseEBean;
import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.portOperation.master.reasonMaster.ReasonMasterEBean;
import model.portOperation.master.wharfageRateMaster.WharfageRateMasterEBean;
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
import model.portOperation.transaction.cargologsheet.ICargoLodSheetSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.uom.UOMEBean;
import model.view.BergeVCNViewEBean;
import model.view.CargoLogSheetContainerISOCodeViewEBean;
import model.view.CargoLogSheetDesignationViewEBean;
import model.view.CargoLogSheetEmployeeViewEBean;
import model.view.CargoLogSheetGangViewEBean;
import model.view.CargoLogSheetImportExportApplicationContainerViewEBean;
import model.view.CargoLogSheetVcnViewEBean;
import model.view.CargoLogSheetWarfageExemptionViewEBean;
import model.view.GangAllocationViewEBean;
import model.view.ImportExportApplicationViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CargoLogSheetAction  extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	
	ICargoLodSheetSBeanGeneric  objLocalRemote = null;
	private CargoLogSheetHdrEBean bean;
	private CargoLogSheetContainerSummaryDetailEBean containerSummaryBean;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Log Sheet.Show";	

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
	private ArrayList<CntCombo> equipmentNoList;
	private ArrayList<CntCombo> shiftList;
	private ArrayList<CntCombo> gangList;
	
	private Date sysDate=new Date();
	
	public CargoLogSheetAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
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
		equipmentNoList = new ArrayList<CntCombo>();
		shiftList = new ArrayList<CntCombo>();
		gangList = new ArrayList<CntCombo>();
		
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
		shiftCarneDesc.add(new CntCombo("E", "Port Equipment"));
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
		
		idleFlagDesc.add(new CntCombo("N", "No"));
		idleFlagDesc.add(new CntCombo("Y", "Yes"));		
		
		boardingDismarkDesc.add(new CntCombo("B", "Boarding"));
		boardingDismarkDesc.add(new CntCombo("D", "Disembark"));
		
		/* Modified as per mail sent on 16-07-2018 */
		hazardousDesc.add(new CntCombo("", "SELECT"));
		hazardousDesc.add(new CntCombo("N", "No"));
		hazardousDesc.add(new CntCombo("Y", "Yes"));
		hazardousDesc.add(new CntCombo("A", "Hopper1"));
		hazardousDesc.add(new CntCombo("B", "Hopper2"));
		hazardousDesc.add(new CntCombo("C", "Hopper3"));
		hazardousDesc.add(new CntCombo("D", "Hopper4"));
		hazardousDesc.add(new CntCombo("E", "Hopper5"));
		hazardousDesc.add(new CntCombo("F", "Hopper6"));
		hazardousDesc.add(new CntCombo("G", "Hopper7"));
		hazardousDesc.add(new CntCombo("H", "Hopper8"));
		hazardousDesc.add(new CntCombo("I", "Trucks"));
		hazardousDesc.add(new CntCombo("J", "Converyer"));
		hazardousDesc.add(new CntCombo("K", "Wharf Dumping"));
		hazardousDesc.add(new CntCombo("L", "Others"));
		
		
				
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
		
		cargoHatchList.add(new CntCombo("1", "1"));
		cargoHatchList.add(new CntCombo("0", "0"));
		cargoHatchList.add(new CntCombo("2", "2"));
		cargoHatchList.add(new CntCombo("3", "3"));
		cargoHatchList.add(new CntCombo("4", "4"));
		cargoHatchList.add(new CntCombo("5", "5"));
		cargoHatchList.add(new CntCombo("6", "6"));
		cargoHatchList.add(new CntCombo("7", "7"));
		cargoHatchList.add(new CntCombo("9", "8"));
		
		cargoHookList.add(new CntCombo("1", "1"));
		cargoHookList.add(new CntCombo("0", "0"));
		cargoHookList.add(new CntCombo("2", "2"));
		cargoHookList.add(new CntCombo("3", "3"));
		
		stoppageTypeList.add(new CntCombo("PR", "PRE"));
		stoppageTypeList.add(new CntCombo("DU", "DURING"));
		stoppageTypeList.add(new CntCombo("PO", "POST"));
		
		equipmentNoList.add(new CntCombo("", "SELECT"));
		equipmentNoList.add(new CntCombo("CR-10-01", "CR-10-01"));
		equipmentNoList.add(new CntCombo("CR-20-G1", "CR-20-G1"));
		equipmentNoList.add(new CntCombo("CR-20-G2", "CR-20-G2"));
		equipmentNoList.add(new CntCombo("CR-20-G3", "CR-20-G3"));
		equipmentNoList.add(new CntCombo("CR-6-01", "CR-6-01"));
		/* Added By Soumita as per Ticket No - 8000001317 */
		equipmentNoList.add(new CntCombo("HMC-1", "HMC-1"));
		equipmentNoList.add(new CntCombo("HMC-2", "HMC-2"));
		/* Adding Ends : Soumita */
		/* Added by Sumoy : */
		equipmentNoList.add(new CntCombo("HMC-3", "HMC-3"));
		
		equipmentNoList.add(new CntCombo("GPL-1", "GPL-1"));
		equipmentNoList.add(new CntCombo("GPL-2", "GPL-2"));
		
		equipmentNoList.add(new CntCombo("HIQ-1", "HIQ-1"));
		equipmentNoList.add(new CntCombo("HIQ-2", "HIQ-2"));
		
		equipmentNoList.add(new CntCombo("AASIAN-1", "AASIAN-1"));
		equipmentNoList.add(new CntCombo("AASIAN-2", "AASIAN-2"));
		equipmentNoList.add(new CntCombo("Others", "Others"));
		
		
		
		
		shiftList.add(new CntCombo("1", "1-SHIFT"));
		shiftList.add(new CntCombo("2", "2-SHIFT"));
		shiftList.add(new CntCombo("3", "3-SHIFT"));
		
		gangList.add(new CntCombo("0", "0"));
		gangList.add(new CntCombo("1", "1"));
		gangList.add(new CntCombo("2", "2"));
		gangList.add(new CntCombo("3", "3"));
		gangList.add(new CntCombo("4", "4"));
		gangList.add(new CntCombo("5", "5"));
		gangList.add(new CntCombo("6", "6"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				 model.portOperation.transaction.cargologsheet.ICargoLodSheetSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoLodSheetSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoLodSheetSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoLodSheetSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		08-MAY-2012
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
	* Date of Creation:		08-MAY-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddCargo")) 
		{
			return validateCargo(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditCargo")) 
		{
			return validateCargo(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddGang")) 
		{
			return validateGang(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditGang")) 
		{
			return validateGang(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddContainer")) 
		{
			return validateContainer(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditContainer")) 
		{
			return validateContainer(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddStoppage")) 
		{
			return validateStoppage(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditStoppage")) 
		{
			return validateStoppage(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddEquipment")) 
		{
			return validateEquipment(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditEquipment")) 
		{
			return validateEquipment(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddPassenger")) 
		{
			return validatePassenger(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditPassenger")) 
		{
			return validatePassenger(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddTanker")) 
		{
			return validateTanker(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditTanker")) 
		{
			return validateTanker(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddEmployee")) 
		{
			return validateEmployee(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditEmployee")) 
		{
			return validateEmployee(request, response, actn, "edit");
		}
		
		return null;
	}
	
	private Object validateEmployee(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			employeeBean = ((CargoLogSheetAction) actn).getEmployeeBean();
		}
		if(employeeBean != null)
		{
			if (employeeBean.getEmpno() == null || employeeBean.getEmpno().equals("") || employeeBean.getEmpno().length() <= 0) 
			{
				addFieldError("employeeBean.empno","Employee Roll is required");
				addFieldError("employeeBean.emp_name","Employee Name is required");
				addFieldError("employeeBean.job_name","Job is required");
				found = true;
			}
			else
			{
				String currentEmpNo=employeeBean.getEmpno();
				@SuppressWarnings("rawtypes")
				ArrayList employeeList =ControllerUtil.multiEntryCollectAll("EMPLOYEE_GRID",request);
				String currentLpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_EMPLOYEE_GRID");
				
				if(currentLpk.equals("null"))
				{
					for(int i=0;i<employeeList.size();i++)
					{
						CargoLogSheetEmployeeEBean emp=(CargoLogSheetEmployeeEBean) employeeList.get(i);
						if(currentEmpNo.equals(emp.getEmpno()))
						{
							try {
								ControllerUtil.setPageErrorMessage(request,"Same Employee can not be entered multiple times.");
							} catch (Exception e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
							found=true;
							break;
						}
					}
				}
				else
				{
					LinkedHashMap allLpkMap = (LinkedHashMap) request.getSession().getAttribute(
							"_SYS_MULTI_ENTRY_DETAIL_LIST_EMPLOYEE_GRID");
					CargoLogSheetEmployeeEBean existingEmp=(CargoLogSheetEmployeeEBean) allLpkMap.get(currentLpk);
					
					for(int i=0;i<employeeList.size();i++)
					{
						CargoLogSheetEmployeeEBean emp=(CargoLogSheetEmployeeEBean) employeeList.get(i);
						if(!emp.getEmpno().equals(existingEmp.getEmpno()))
						{
							if(currentEmpNo.equals(emp.getEmpno()))
							{
								try {
									ControllerUtil.setPageErrorMessage(request,"Same Employee can not be entered multiple times.");
								} catch (Exception e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
								found=true;
								break;
							}
						}
					}
				}
			}
		}
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//ControllerUtil.setActiveTag(request, "8");
			ControllerUtil.setActiveTag(request, "7");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	private Object validateTanker(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			tankerBean = ((CargoLogSheetAction) actn).getTankerBean();
		}
		
		String chkFldErrMsg=ValidateUtil.chkFld(tankerBean.getIa_ea_no(), "Imp/Exp Application No", "M");
		if (chkFldErrMsg != null) {
			addFieldError("tankerBean.ia_ea_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(tankerBean.getItem_no(), "Item No", "M");
		if (chkFldErrMsg != null) {
			addFieldError("tankerBean.item_no",chkFldErrMsg);
			found = true;
		}
		
		if (tankerBean.getCargo_desc() == null || tankerBean.getCargo_desc().equals("") || tankerBean.getCargo_desc().length() <= 0) 
		{
			addFieldError("tankerBean.cargo_desc","Cargo is required");
			found = true;
		}
		boolean from=false;
		if (tankerBean.getFrom_time_s() == null || tankerBean.getFrom_time_s().equals("") || tankerBean.getFrom_time_s().length() <= 0) 
		{
			addFieldError("tankerBean.from_time_s","From Time is required");
			found = true;
		}
		else
		{
			Date fromTime=tankerBean.getFrom_time();
			if(fromTime.after(sysDate))
			{
				addFieldError("tankerBean.from_time_s","From Time should be less than System Date");
				found = true;
			}
			else
				from=true;
		}
		
		boolean to=true;
		if (tankerBean.getTo_time_s() == null || tankerBean.getTo_time_s().equals("") || tankerBean.getTo_time_s().length() <= 0) 
		{
			addFieldError("tankerBean.to_time_s","To Time is required");
			found = true;
		}
		else
		{
			Date toTime=tankerBean.getTo_time();
			if(toTime.after(sysDate))
			{
				addFieldError("tankerBean.to_time_s","To Time should be less than System Date");
				found = true;
			}
		}
		
		if(from && to)
		{
			Date fromTime=tankerBean.getFrom_time();
			Date toTime=tankerBean.getTo_time();
			if(fromTime.after(toTime))
			{
				addFieldError("tankerBean.to_time_s","To Time should be greater than From Time");
				found = true;
			}
		}
		
		if (tankerBean.getQty() == null || tankerBean.getQty().equals("") || tankerBean.getQty().length() <= 0) 
		{
			addFieldError("tankerBean.qty","Quantity is required");
			found = true;
		}
		else
		{
			try {
				Double d=Double.parseDouble(tankerBean.getQty());
				if(d<=0 || d>=1000000000 )
				{
					addFieldError("tankerBean.qty","Quantity value should be between 0-999999999.99999");
					found = true;
				}
			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				addFieldError("tankerBean.qty","Quantity value should be between 0-999999999.99999");
				found = true;
			}
			
		}
		if (tankerBean.getUom_name() == null || tankerBean.getUom_name().equals("") || tankerBean.getUom_name().length() <= 0) 
		{
			addFieldError("tankerBean.uom_name","UOM is required");
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(tankerBean.getTemparature(), "Temparature", "PI#3");
		if (chkFldErrMsg != null) {
			addFieldError("tankerBean.temparature",chkFldErrMsg);
			found = true;
		}
		if(tankerBean.getTemparature().length() > 0)
		{
			chkFldErrMsg=ValidateUtil.chkFld(tankerBean.getTemp_uom_name(), "Temparature UOM", "M");
			if (chkFldErrMsg != null) {
				addFieldError("tankerBean.temp_uom_name",chkFldErrMsg);
				found = true;
			}
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "7");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	private Object validatePassenger(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			passengerBean = ((CargoLogSheetAction) actn).getPassengerBean();
		}
//		if (passengerBean.getTickit_id() == null || passengerBean.getTickit_id().equals("") || passengerBean.getTickit_id().length() <= 0) 
//		{
//			addFieldError("passengerBean.tickit_id","Ticket is required");
//			found = true;
//		}
//		
//		if (passengerBean.getPassenger_name() == null || passengerBean.getPassenger_name().equals("") || passengerBean.getPassenger_name().length() <= 0) 
//		{
//			addFieldError("passengerBean.passenger_name","Passenger Name is required");
//			found = true;
//		}
//		
//		if (passengerBean.getBoarding_disembark_time_s() == null || passengerBean.getBoarding_disembark_time_s().equals("") || passengerBean.getBoarding_disembark_time_s().length() <= 0) 
//		{
//			addFieldError("passengerBean.boarding_disembark_time_s","Boarding/Disembark Time is required");
//			found = true;
//		}
//		else
//		{
//			Date boardingTime=passengerBean.getBoarding_disembark_time();
//			if(boardingTime.after(sysDate))
//			{
//				addFieldError("passengerBean.boarding_disembark_time_s","Boarding/Dismark Time should be less than System Date");
//				found = true;
//			}
//		}
//		
//		if(passengerBean.getLuggage_qty().length() > 0)
//		{
//			try 
//			{
//				Double d=Double.parseDouble(passengerBean.getLuggage_qty());
//				Double maxVal=Math.pow(10, 12);
//				if(d<=0 || d>=maxVal )
//				{
//					addFieldError("passengerBean.luggage_qty","Luggage value should be between 0-999999999999.99");
//					found = true;
//				}
//			} catch (NumberFormatException e) 
//			{
//				addFieldError("passengerBean.luggage_qty","Luggage value should be between 0-999999999999.99");
//				found = true;
//			}
//		}
		
		String chkFldErrMsg=ValidateUtil.chkFld(passengerBean.getNo_of_psngr_embark(), "No. of Passenger Embark", "MPI#5");
		if (chkFldErrMsg != null) {
			addFieldError("passengerBean.no_of_psngr_embark",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(passengerBean.getNo_of_psngr_disembark(), "No. of Passenger Disembark", "MPI#5");
		if (chkFldErrMsg != null) {
			addFieldError("passengerBean.no_of_psngr_disembark",chkFldErrMsg);
			found = true;
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "6");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	private Object validateEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			equipmentBean = ((CargoLogSheetAction) actn).getEquipmentBean();
		}
//		if (equipmentBean.getPort_pvt_flag().equals("P")) 
//		{
//
//			
//			if (equipmentBean.getEquip_type_name() == null || equipmentBean.getEquip_type_name().equals("") || equipmentBean.getEquip_type_name().length() <= 0) 
//			{
//				addFieldError("equipmentBean.equip_type_name","Equipment Type is required");
//				found = true;
//			}
//		}
//		if (equipmentBean.getPort_pvt_flag().equals("V")) 
//		{
//			if (equipmentBean.getLicense_id() == null || equipmentBean.getLicense_id().equals("") || equipmentBean.getLicense_id().length() <= 0) 
//			{
//				addFieldError("equipmentBean.license_id","Licence Id is required");
//				found = true;
//			}
//		}
		
		
//		String chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getQty(), "Quantity", "MPF#14,5");
//		if (chkFldErrMsg != null) {
//			addFieldError("equipmentBean.qty",chkFldErrMsg);
//			found = true;
//		}
		
//		String chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getUom_name(), "UOM", "M");
//		if (chkFldErrMsg != null) {
//			addFieldError("equipmentBean.uom_name",chkFldErrMsg);
//			found = true;
//		}
		
		String chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getEquip_no(), "Equipment No", "M");
		if (chkFldErrMsg != null) {
			addFieldError("equipmentBean.equip_no",chkFldErrMsg);
			found = true;
		}
		
		
		boolean from = true;
		if (equipmentBean.getFrom_time_s() == null || equipmentBean.getFrom_time_s().equals("") || equipmentBean.getFrom_time_s().length() <= 0) 
		{
			addFieldError("equipmentBean.from_time_s","From Time is required");
			found = true;
			from=false;
		}
		
		
		boolean to=true;
		//if(equipmentBean.getTo_time_s().length() > 0)
		if (equipmentBean.getTo_time_s() == null || equipmentBean.getTo_time_s().equals("") || equipmentBean.getTo_time_s().length() <= 0)
		{
			addFieldError("equipmentBean.to_time_s","To Time is required");
			found = true;
			to=false;
		}
		
		try {
			Date logSheetDate=bean.getLogsheet_date();
			Date shiftStartTime=ModelUtil.stringToDateTimeYYYY(bean.getShift_start_time_s());
			Date shiftEndTime=ModelUtil.stringToDateTimeYYYY(bean.getShift_end_time_s());
//			Date currentShiftStartDate=new Date(logSheetDate.getYear(), logSheetDate.getMonth(), logSheetDate.getDate() ,shiftStartTime.getHours() , shiftStartTime.getMinutes());
//			Date currentShiftEndDate=new Date(logSheetDate.getYear(), logSheetDate.getMonth(), logSheetDate.getDate() ,shiftEndTime.getHours() , shiftEndTime.getMinutes());
		
		
			if(from && to)
			{
				boolean check=equipmentBean.getFrom_time().after(equipmentBean.getTo_time());
				if(check)
				{
					addFieldError("equipmentBean.to_time_s","To Time should be greater than Start Time");
					found = true;
					to = false;
					
				}
				
				boolean shiftStart=shiftStartTime.after(equipmentBean.getFrom_time());
				if(shiftStart)
				{
					addFieldError("equipmentBean.from_time_s","From Time should be greater than Shift Start Time");
					found = true;
					to = false;
				}
				
				boolean shiftEnd=shiftEndTime.before(equipmentBean.getTo_time());
				if(shiftEnd)
				{
					addFieldError("equipmentBean.from_time_s","From Time should be less than Shift End Time");
					found = true;
					to = false;
				}
				
			}
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
//		boolean t=false;
//		String chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getTonnes_per_hoist(), "Tonnes per Hoist", "PF#8,3");
//		if (chkFldErrMsg != null) {
//			addFieldError("equipmentBean.tonnes_per_hoist",chkFldErrMsg);
//			found = true;
//		}
//		if(equipmentBean.getTonnes_per_hoist().length() > 0)
//			t=true;
//		
//		boolean n=false;
//		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_hoist(), "No. of Hoist", "PI#5");
//		if (chkFldErrMsg != null) {
//			addFieldError("equipmentBean.no_of_hoist",chkFldErrMsg);
//			found = true;
//		}
//		if(equipmentBean.getNo_of_hoist().length() > 0)
//			n=true;
//		
//		boolean h=false;
//		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getTons_handled(), "Tons Handeled", "PF#14,3");
//		if (chkFldErrMsg != null) {
//			addFieldError("equipmentBean.tons_handled",chkFldErrMsg);
//			found = true;
//		}
//		if(equipmentBean.getTons_handled().length() > 0)
//			h=true;
//		
//		boolean p=false;
//		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_pack(), "No. of Packs", "PI#5");
//		if (chkFldErrMsg != null) {
//			addFieldError("equipmentBean.no_of_pack",chkFldErrMsg);
//			found = true;
//		}
//		if(equipmentBean.getNo_of_pack().length() > 0)
//			p=true;
//		
//		if(t || n || h || p)
//		{
//			chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getTonnes_per_hoist(), "Tonnes per Hoist", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("equipmentBean.tonnes_per_hoist",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_hoist(), "No. of Hoist", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("equipmentBean.no_of_hoist",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getTons_handled(), "Tons Handeled", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("equipmentBean.tons_handled",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_pack(), "No. of Packs", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("equipmentBean.no_of_pack",chkFldErrMsg);
//				found = true;
//			}
//		}
//		
//		
//		
//		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_shifts(), "No. of Shifts", "PF#5,1");
//		if (chkFldErrMsg != null) {
//			addFieldError("equipmentBean.no_of_shifts",chkFldErrMsg);
//			found = true;
//		}
		
//		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_hrs(), "No. of Hours", "PF#8,2");
//		if (chkFldErrMsg != null) {
//			addFieldError("equipmentBean.no_of_hrs",chkFldErrMsg);
//			found = true;
//		}

		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "5");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	@SuppressWarnings("deprecation")
	private Object validateStoppage(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			stoppageBean = ((CargoLogSheetAction) actn).getStoppageBean();
		}
		
		
		if (stoppageBean.getReason_name() == null || stoppageBean.getReason_name().equals("") || stoppageBean.getReason_name().length() <= 0) 
		{
			addFieldError("stoppageBean.reason_name","Reason is required");
			found = true;
		}
		
		boolean from = true;
		if (stoppageBean.getFrom_time_s() == null || stoppageBean.getFrom_time_s().equals("") || stoppageBean.getFrom_time_s().length() <= 0) 
		{
			addFieldError("stoppageBean.from_time_s","From Time is required");
			found = true;
			from = false;
		}
//		else
//		{
//			Date fromTime=stoppageBean.getFrom_time();
//			if(fromTime.after(sysDate))
//			{
//				addFieldError("stoppageBean.from_time_s","From Time should be less than System Date");
//				found = true;
//				from = false;
//			}
//		}
		boolean upto = true;
		if (stoppageBean.getUpto_time_s() == null || stoppageBean.getUpto_time_s().equals("") || stoppageBean.getUpto_time_s().length() <= 0) 
		{
			addFieldError("stoppageBean.upto_time_s","Upto Time is required");
			found = true;
			upto = false;
		}
//		else
//		{
//			Date toTime=stoppageBean.getUpto_time();
//			if(toTime.after(sysDate))
//			{
//				addFieldError("stoppageBean.upto_time_s","Upto Time should be less than System Date");
//				found = true;
//				upto = false;
//			}
//		}
		
		
		
		Date currentShiftStartDate=null;
		Date currentShiftEndDate=null;
		try {
			Date logSheetDate=bean.getLogsheet_date();
			Date shiftStartTime=ModelUtil.stringToDateTimeYYYY(bean.getShift_start_time_s());
			Date shiftEndTime=ModelUtil.stringToDateTimeYYYY(bean.getShift_end_time_s());
			currentShiftStartDate=new Date(logSheetDate.getYear(), logSheetDate.getMonth(), logSheetDate.getDate() ,shiftStartTime.getHours() , shiftStartTime.getMinutes());
//==============================================================================================================================================================================			
			//if(bean.getShift().equals("3")&& shiftStartTime.after(shiftEndTime))
			//{
			//	currentShiftEndDate=new Date(logSheetDate.getYear(), logSheetDate.getMonth(), logSheetDate.getDate()+1 ,shiftEndTime.getHours() , shiftEndTime.getMinutes());
			//}else
			currentShiftEndDate=new Date(logSheetDate.getYear(), logSheetDate.getMonth(), logSheetDate.getDate() ,shiftEndTime.getHours() , shiftEndTime.getMinutes());
//==============================================================================================================================================================================			
		
		
			if(from && upto)
			{
				boolean check=stoppageBean.getFrom_time().after(stoppageBean.getUpto_time());
				if(check)
				{
					addFieldError("stoppageBean.upto_time_s","Upto Time should be greater than From Time");
					found = true;
					upto = false;
					
				}
				
				boolean shiftStart=shiftStartTime.after(stoppageBean.getFrom_time());
				if(shiftStart)
				{
					addFieldError("stoppageBean.from_time_s","From Time should be greater than Shift Start Time");
					found = true;
					upto = false;
				}
				
				boolean shiftEnd=shiftEndTime.before(stoppageBean.getUpto_time());
				if(shiftEnd)
				{
					addFieldError("stoppageBean.upto_time_s","Upto Time should be less than Shift End Time");
					found = true;
					upto = false;
				}
				
			}
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
//		Commented By Ayan @ 05/12/2012
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> boundaryArray=(ArrayList<Object>) objLocalRemote.getActualBerthingDates(bean.getVcn());
//		if(boundaryArray.size() > 0 || !boundaryArray.isEmpty())
//		{
//			Object[] dates=(Object[]) boundaryArray.get(0);
//			Date startTime=(Date) dates[0];
//			Date endTime=(Date) dates[1];
//			
//			Date latestStartTime=null;
//			if(startTime != null && currentShiftStartDate != null)
//			{
//				if(startTime.after(currentShiftStartDate))
//					latestStartTime=startTime;
//				else
//					latestStartTime=currentShiftStartDate;
//			}
//			
//			Date earliestEndTime=null;
//			if(endTime != null && currentShiftEndDate != null)
//			{
//				if(startTime.after(currentShiftEndDate))
//					earliestEndTime=endTime;
//				else
//					earliestEndTime=currentShiftEndDate;
//			}
//			
//			
//			if(latestStartTime == null)
//				latestStartTime=startTime;
//			if(earliestEndTime == null)
//				earliestEndTime=endTime;
//			
//			String chkFldErrMsg="";
//			
//			if(from && latestStartTime != null)
//			{
//				chkFldErrMsg=ValidateUtil.chkFld(stoppageBean.getFrom_time(), "From Time", "MDT$GUD" ,latestStartTime ,"Actual Time In");
//				if (chkFldErrMsg != null) {
//					addFieldError("stoppageBean.from_time_s",chkFldErrMsg);
//					found = true;
//				}
//			}
//			
//			if(upto && earliestEndTime != null)
//			{
//				chkFldErrMsg=ValidateUtil.chkFld(stoppageBean.getUpto_time(), "Upto Time", "MDT$GUD" ,earliestEndTime ,"Actual Time Out");
//				if (chkFldErrMsg != null) {
//					addFieldError("stoppageBean.upto_time_s",chkFldErrMsg);
//					found = true;
//				}
//			}
//		}
		
		
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			// for total idle hours calculation : Start
			ArrayList stoppageList =ControllerUtil.multiEntryCollectAll("STOPPAGE_GRID",request);
			double totalIdleHours=0;
			for(int i=0;stoppageList != null && i<stoppageList.size();i++)
			{
				CargoLogSheetStoppageDetailEBean st=(CargoLogSheetStoppageDetailEBean) stoppageList.get(i);
				double dtnDuration=0;
				try {
					dtnDuration = Double.parseDouble(st.getDtn_duration()); 
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				totalIdleHours = totalIdleHours+dtnDuration;
			}
//			totalIdleHours=totalIdleHours/60;
			DecimalFormat df = new DecimalFormat("########.##");
			
			bean.setTotal_idle_min(df.format(totalIdleHours));
			
			// for total idle hours calculation : End
			
			ControllerUtil.setActiveTag(request, "4");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	private Object validateContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			containerBean = ((CargoLogSheetAction) actn).getContainerBean();
		}
		
//		if (containerBean.getContainer_no() == null || containerBean.getContainer_no().equals("") || containerBean.getContainer_no().length() <= 0) 
//		{
//			addFieldError("containerBean.container_no","Container No is required");
//			found = true;
//		}
//		else
//		{
//			String ret = (String) objLocalRemote.validateContainer(containerBean.getContainer_no());
//			if(ret.equals("0"))
//			{
//				addFieldError("containerBean.container_no","Please enter Container No in proper format");
//				found = true;
//			}
//		}
		
		
//		if (containerBean.getContainer_type() == null || containerBean.getContainer_type().equals("") || containerBean.getContainer_type().length() <= 0) 
//		{
//			addFieldError("containerBean.container_type","Container Type is required");
//			found = true;
//		}
//		if(containerBean.getExemption_flg().equals("Y"))
//		{
//			if (containerBean.getExemption_reason_name() == null || containerBean.getExemption_reason_name().equals("") || containerBean.getExemption_reason_name().length() <= 0) 
//			{
//				addFieldError("containerBean.exemption_reason_name","Exemption Reason is required");
//				found = true;
//			}
//		}
		String chkFldErrMsg="";
//		String chkFldErrMsg=ValidateUtil.chkFld(containerBean.getIa_ea_no(), "Imp/Exp Application No", "M");
//		if (chkFldErrMsg != null) {
//			addFieldError("containerBean.ia_ea_no",chkFldErrMsg);
//			found = true;
//		}
		
//		chkFldErrMsg=ValidateUtil.chkFld(containerBean.getItem_no(), "Item No", "M");
//		if (chkFldErrMsg != null) {
//			addFieldError("containerBean.item_no",chkFldErrMsg);
//			found = true;
//		}
		
		
//		if(containerBean.getLiterage_flg().equals("Y"))
//		{
//			if (containerBean.getLiterage_loc_name() == null || containerBean.getLiterage_loc_name().equals("") || containerBean.getLiterage_loc_name().length() <= 0) 
//			{
//				addFieldError("containerBean.literage_loc_name","Literage Location is required");
//				found = true;
//			}
////			if (containerBean.getBarge_vcn() == null || containerBean.getBarge_vcn().equals("") || containerBean.getBarge_vcn().length() <= 0) 
////			{
////				addFieldError("containerBean.barge_vcn","VCN is required");
////				found = true;
////			}
//		}
		
		if(containerBean.getContainer_length_in_foot().length() > 0)
		{
			try {
				@SuppressWarnings("unused")
				int i=Integer.parseInt(containerBean.getContainer_length_in_foot());
			} catch (NumberFormatException e) {
				addFieldError("containerBean.container_length_in_foot","Container Length in foot is numaric");
				found = true;
			}
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(containerBean.getNo_of_container(), "No of Container", "MPI#8");
		if (chkFldErrMsg != null) {
			addFieldError("containerBean.no_of_container",chkFldErrMsg);
			found = true;
		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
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

	private Object validateGang(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			gangBean = ((CargoLogSheetAction) actn).getGangBean();
		}
		
//		if (gangBean.getBga_id() == null || gangBean.getBga_id().equals("") || gangBean.getBga_id().length() <= 0) 
//		{
//			addFieldError("gangBean.bga_id","BGA ID is required");
//			found = true;
//		}
//		
//		if (gangBean.getIndent_code() == null || gangBean.getIndent_code().equals("") || gangBean.getIndent_code().length() <= 0) 
//		{
//			addFieldError("gangBean.indent_code","Indent Code is required");
//			found = true;
//		}
		
		if (gangBean.getGang_no() == null || gangBean.getGang_no().equals("") || gangBean.getGang_no().length() <= 0) 
		{
			addFieldError("gangBean.gang_no","Gang No. is required");
			found = true;
		}
		
		boolean start = true;
		if (gangBean.getStart_time_s() == null || gangBean.getStart_time_s().equals("") || gangBean.getStart_time_s().length() <= 0) 
		{
			addFieldError("gangBean.start_time_s","Start Time is required");
			found = true;
			start = false;
		}
		
		boolean end = true;
		if (gangBean.getStart_time_s() == null || gangBean.getStart_time_s().equals("") || gangBean.getStart_time_s().length() <= 0) 
		{
			addFieldError("gangBean.end_time_s","End Time is required");
			found = true;
			end = false;
		}
		
		
		try {
			Date logSheetDate=bean.getLogsheet_date();
			Date shiftStartTime=ModelUtil.stringToDateTimeYYYY(bean.getShift_start_time_s());
			Date shiftEndTime=ModelUtil.stringToDateTimeYYYY(bean.getShift_end_time_s());
//			Date currentShiftStartDate=new Date(logSheetDate.getYear(), logSheetDate.getMonth(), logSheetDate.getDate() ,shiftStartTime.getHours() , shiftStartTime.getMinutes());
//			Date currentShiftEndDate=new Date(logSheetDate.getYear(), logSheetDate.getMonth(), logSheetDate.getDate() ,shiftEndTime.getHours() , shiftEndTime.getMinutes());
		
		
			if(start && end)
			{
				boolean check=gangBean.getStart_time().after(gangBean.getEnd_time());
				if(check)
				{
					addFieldError("gangBean.end_time_s","End Time should be greater than Start Time");
					found = true;
					end = false;
					
				}
				
				boolean shiftStart=shiftStartTime.after(gangBean.getStart_time());
				if(shiftStart)
				{
					addFieldError("gangBean.start_time_s","Start Time should be greater than Shift Start Time");
					found = true;
					end = false;
				}
				
				boolean shiftEnd=shiftEndTime.before(gangBean.getEnd_time());
				if(shiftEnd)
				{
					addFieldError("gangBean.end_time_s","End Time should be less than Shift End Time");
					found = true;
					end = false;
				}
				
			}
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
//		if(gangBean.getDetaintion_type().equals("W"))
//		{
//			String chkFldErrMsg=ValidateUtil.chkFld(gangBean.getQty(), "Quantity", "MPF#14,5");
//			if (chkFldErrMsg != null) {
//				addFieldError("gangBean.qty",chkFldErrMsg);
//				found = true;
//			}
//		}
//		
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "3");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	private Object validateCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		
		if (actn != null)
		{
			cargoBean = ((CargoLogSheetAction) actn).getCargoBean();
		}

		String chkFldErrMsg=ValidateUtil.chkFld(cargoBean.getBags(), "Bags", "PI#10");
		if (chkFldErrMsg != null) {
			addFieldError("cargoBean.bags",chkFldErrMsg);
			found = true;
		}
		

		
		chkFldErrMsg=ValidateUtil.chkFld(cargoBean.getQty_mt(), "Quantity", "MPF#14,5");
		if (chkFldErrMsg != null) {
			addFieldError("cargoBean.qty_mt",chkFldErrMsg);
			found = true;
		}
		

		
		chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getUom_name(),"UOM","M");
		if (chkFldErrMsg != null) {
		addFieldError("cargoBean.uom_name",chkFldErrMsg);
		found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(cargoBean.getCargo_desc(), "Cargo", "M");
		if (chkFldErrMsg != null) {
			addFieldError("cargoBean.cargo_desc",chkFldErrMsg);
			found = true;
		}

// Commented due to new Cargo tab look & feel : code ok		
//		if(cargoBean.getLiterage_flg().equals("Y"))
//		{
//			chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getLiterage_loc_name(),"Literage location","M");
//			if (chkFldErrMsg != null) {
//			addFieldError("cargoBean.literage_loc_name",chkFldErrMsg);
//			found = true;
//			}
//			
//			boolean bergeVcn=false;
//			chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getBarge_vcn(),"VCN","M");
//			if (chkFldErrMsg != null) {
//				bergeVcn=true;
//			}
//			
//			
//			boolean bergeId=false;
//			chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getBarge_equip_id(),"Berge Equipment Id","M");
//			if (chkFldErrMsg != null) {
//				bergeId=true;
//			}
//			
//			if(bergeVcn && bergeId)
//			{
//				addFieldError("cargoBean.barge_vcn","VCN or Berge Equipment Id is required");
//				found = true;
//			}
//		}
		
		String chk=cargoBean.getShift_crane_derrik();
		if (chk != null && chk.equals("E")) {
			
			chkFldErrMsg=ValidateUtil.chkFld(cargoBean.getEquipment_no(), "Equipment No", "M");
			if (chkFldErrMsg != null) {
				addFieldError("cargoBean.equipment_no",chkFldErrMsg);
				found = true;
			}
		}
		
		String ghh="";
		if (cargoBean.getPol_flag() != null && cargoBean.getPol_flag().equals("N")) 
		{
			double prevQuantity=0;
			double existingQuantity=0;
			if(cargoBean.getIa_ea_no() != null && cargoBean.getIa_ea_no().trim().length() > 0 )
			{

				@SuppressWarnings("rawtypes")
				LinkedHashMap allLpkMap = (LinkedHashMap) request.getSession().getAttribute(
						"_SYS_MULTI_ENTRY_DETAIL_LIST_CARGO_GRID");
				String currentLpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_CARGO_GRID");
				if(!currentLpk.equals("null"))
				{
					CargoLogSheetCargoDetailEBean exCargo=(CargoLogSheetCargoDetailEBean) allLpkMap.get(currentLpk);
					existingQuantity=Double.parseDouble(exCargo.getQty());
				}
				if (allLpkMap != null) {
					@SuppressWarnings("rawtypes")
					Iterator iter = allLpkMap.keySet().iterator();
					while (iter.hasNext()) {
						CargoLogSheetCargoDetailEBean car = (CargoLogSheetCargoDetailEBean) allLpkMap
								.get(iter.next());//(CargoLogSheetCargoDetailEBean) cargoList.get(i);

						if (car.getIa_ea_no() != null
								&& car.getIa_ea_no().trim().length() > 0)
							if (car.getIa_ea_no().equals(
									cargoBean.getIa_ea_no())) {

								if(car.getQty()== null || car.getQty().equals(""))
									car.setQty("0");
								prevQuantity = prevQuantity
										+ Double.parseDouble(car.getQty());

							}
						
						ghh+=car.getGang_no()+car.getHook_num()+car.getHatch_num()+"|";
					}
				}
				
				String currentGhh=cargoBean.getGang_no()+cargoBean.getHook_num()+cargoBean.getHatch_num();
				int x=currentGhh.lastIndexOf(ghh);
				if(ghh.length() > 0)
				if(ghh.contains(currentGhh))
				{
					try {
						ControllerUtil.setPageErrorMessage(request,"Same Gang, Hook and Hatch Entry is Restricted.");
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					found = true;
				}
			}
			
			String handledQuantity=cargoBean.getHandled_quantity();
			String iaEaQuantity=cargoBean.getIa_ea_quantity();
			String quantity=cargoBean.getQty();
			if(!iaEaQuantity.equals("") && !quantity.equals(""))
			{
				double iaEaQty=Double.parseDouble(iaEaQuantity);
				double qtyWt=0;
				
				if(pageName.equals("add"))
					qtyWt=Double.parseDouble(quantity)+prevQuantity-existingQuantity+Double.parseDouble(handledQuantity);
				else
					qtyWt=Double.parseDouble(quantity)+prevQuantity-existingQuantity;
				
				if(qtyWt > iaEaQty)
				{
					addFieldError("cargoBean.qty","Quantity should be less or equal to applied quantity.");
					found = true;
				}
			}
		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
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

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false;
		String chkFldErrMsg="";
		if (actn != null)
		{
			bean = ((CargoLogSheetAction) actn).getBean();
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getShift(), "Shift", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.shift",chkFldErrMsg);
			found = true;
		}
		
		Date logSheetDate=null;
		@SuppressWarnings("unused")
		boolean ls=false;
		if (bean.getLogsheet_date_s() == null || bean.getLogsheet_date_s().equals("") || bean.getLogsheet_date_s().length() <= 0) 
		{
			addFieldError("bean.logsheet_date_s","Log Sheet Date is required");
			found = true;
			
		}
		else
		{
			logSheetDate=bean.getLogsheet_date();
			boolean pastCheck=logSheetDate.after(sysDate);
			if(pastCheck)
			{
				addFieldError("bean.logsheet_date_s","Log Sheet Date should be less than System Date");
				found = true;
			}
			else
				ls=true;
		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getVcn(), "Vessel No", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.vessel_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getLocation_name(), "Berth", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.location_name",chkFldErrMsg);
			found = true;
		}
		
		
		
		
		
//		if (bean.getVcn() == null || bean.getVcn().equals("") || bean.getVcn().length() <= 0) 
//		{
//			addFieldError("bean.vcn","VCN is required");
//			found = true;
//		}

		
		
		
		
		
		
		
		
// Commented @ 27/01/2013		
//		boolean wct=false;
//		if (bean.getWork_commence_time_s().length() > 0) 
//		{
//			
//			Date wctDate=bean.getWork_commence_time();
//			boolean pastCheck=wctDate.after(sysDate);
//			if(pastCheck)
//			{
//				addFieldError("bean.work_commence_time_s","Work Commence Time should be less than System Date");
//				found = true;
//			}
//			else
//				wct=true;
//			
//		}
//		
//		boolean wft=false;
//		if (bean.getWork_finish_time_s().length() > 0) 
//		{
//			Date wftDate=bean.getWork_finish_time();
//			boolean pastCheck=wftDate.after(sysDate);
//			if(pastCheck)
//			{
//				addFieldError("bean.work_finish_time_s","Work Finish Time should be less than System Date");
//				found = true;
//			}
//			else
//				wft=true;
//		}
//		
//		if(wct && wft)
//		{
//			chkFldErrMsg=ValidateUtil.chkFld(bean.getWork_commence_time(), "Work Commence Time", "MDT$LUD" ,bean.getWork_finish_time() ,"Work Finish Time");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.work_commence_time_s",chkFldErrMsg);
//				found = true;
//			}
//		}
//		
//		Date currentShiftStartDate=null;
//		Date currentShiftEndDate=null;
//		try {
//			String shiftId=bean.getShift();
//			
//			
//			Date shiftStartTime=ModelUtil.stringToDateTimeYYYY(bean.getShift_start_time_s());
//			Date shiftEndTime=ModelUtil.stringToDateTimeYYYY(bean.getShift_end_time_s());
//			currentShiftStartDate=new Date(sysDate.getYear(), sysDate.getMonth(), sysDate.getDate() ,shiftStartTime.getHours() , shiftStartTime.getMinutes());
//			currentShiftEndDate=new Date(sysDate.getYear(), sysDate.getMonth(), sysDate.getDate() ,shiftEndTime.getHours() , shiftEndTime.getMinutes());
//			if(ls)
//			{
//				currentShiftStartDate=new Date(logSheetDate.getYear(), logSheetDate.getMonth(), logSheetDate.getDate() ,shiftStartTime.getHours() , shiftStartTime.getMinutes());
//				currentShiftEndDate=new Date(logSheetDate.getYear(), logSheetDate.getMonth(), logSheetDate.getDate() ,shiftEndTime.getHours() , shiftEndTime.getMinutes());
//			}
//			
//			if(shiftId.equals("3")){
//			
//			Calendar cal = Calendar.getInstance();
//	        cal.setTime(currentShiftEndDate);
//	        cal.add(Calendar.DATE, 1);
//	        currentShiftEndDate=cal.getTime();
//			}
//			
//			
//		} catch (Exception e1) {
//			e1.printStackTrace();
//		}
// Commented @ 27/01/2013	
		
		
		
		
		
		
		
		
		
		
		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> boundaryArray=(ArrayList<Object>) objLocalRemote.getActualBerthingDates(bean.getVcn());
//		if(boundaryArray.size() > 0 || !boundaryArray.isEmpty())
//		{
//			Object[] dates=(Object[]) boundaryArray.get(0);

		
		
		
		
		
		
		
		
// Commented @ 27/01/2013		
//		Date startTime=bean.getActual_time_in();
//			Date endTime=bean.getActual_time_out();
//			
//			Date latestStartTime=null;
//			if(startTime != null && currentShiftStartDate != null)
//			{
//				if(startTime.after(currentShiftStartDate))
//					latestStartTime=startTime;
//				else
//					latestStartTime=currentShiftStartDate;
//			}
//			
//			Date earliestEndTime=null;
//			if(endTime != null && currentShiftEndDate != null)
//			{
//				if(endTime.before(currentShiftEndDate))
//					earliestEndTime=endTime;
//				else
//					earliestEndTime=currentShiftEndDate;
//			}
//			
//			
//			if(latestStartTime == null)
//				latestStartTime=startTime;
//			if(earliestEndTime == null)
//				earliestEndTime=endTime;
//			
//			
//			
//			if(wct && latestStartTime != null)
//			{
//				chkFldErrMsg=ValidateUtil.chkFld(bean.getWork_commence_time(), "Work Commence Time", "MD$GEUD" ,latestStartTime ,"Actual Time In");
//				if (chkFldErrMsg != null) {
//					addFieldError("bean.work_commence_time_s",chkFldErrMsg);
//					found = true;
//				}
//			}
//			
//			if(wft && earliestEndTime != null)
//			{
//				chkFldErrMsg=ValidateUtil.chkFld(bean.getWork_finish_time(), "Work Finish Time", "MD$LEUD" ,earliestEndTime ,"Actual Time Out");
//				if (chkFldErrMsg != null) {
//					addFieldError("bean.work_finish_time_s",chkFldErrMsg);
//					found = true;
//				}
//			}
// Commented @ 27/01/2013	
			
			
			
			
			
			
			
			
			
			
			
			
			
//		}
		
		
//		if(wct && wft && ls)
//		{
//			Date logSheetDate=bean.getLogsheet_date();
//			Date wctDate=bean.getWork_commence_time();
//			Date wftDate=bean.getWork_finish_time();
//			
//			Date wcDateWithOutTime=ModelUtil.stringToDateYYYY(ModelUtil.dateYYYYToString(wctDate));
//			Date wfDateWithOutTime=ModelUtil.stringToDateYYYY(ModelUtil.dateYYYYToString(wftDate));
//			
//			int wcDiff=wctDate.compareTo(logSheetDate);
//			int wfDiff=wftDate.compareTo(logSheetDate);
//			
//			long wcDiffVal=(wcDateWithOutTime.getTime()-logSheetDate.getTime())/ (1000 * 60 * 60 );
//			long wfDiffVal=(wfDateWithOutTime.getTime()-logSheetDate.getTime())/ (1000 * 60 * 60 );
//			
//			if(wcDiff<0 || wcDiffVal>24)
//			{
//				addFieldError("bean.work_commence_time_s","Work Commence Time should be same or one date more than Log Sheet Date");
//				found = true;
//			}
//			if(wfDiff<0  || wfDiffVal>24)
//			{
//				addFieldError("bean.work_finish_time_s","Work Finish Time should be same or one date more than than Log Sheet Date");
//				found = true;
//			}
//			boolean pastCheck=wctDate.after(wftDate);
//			if(pastCheck)
//			{
//				addFieldError("bean.work_finish_time_s","Work Finish Time should be greater than Work Commence Time");
//				found = true;
//			}
//		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else 
		{
			if(pageName.equals("add"))
			{
				Object[] data = new Object[] { bean.getLogsheet_date(),
						bean.getShift(), bean.getVcn(), bean.getLocation() };
				boolean exist = (Boolean) objLocalRemote
						.checkExistingLogSheet(data);
				if (exist) {
					try {
						ControllerUtil
								.setPageErrorMessage(
										request,
										"A Logsheet with Same Logsheet Date,Shift,Vessel No & Berth Cannot be Recreated.");
						String gridIds[] = { "CARGO_GRID", "GANG_GRID",
								"CONTAINER_GRID", "STOPPAGE_GRID",
								"EQUIPMENT_GRID", "PASSENGER_GRID",
								"TANKER_GRID", "EMPLOYEE_GRID" };
						String ebeanClassName[] = {
								CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class
										.getName(),
								CargoLogSheetStoppageDetailEBean.class
										.getName(),
								CargoLogSheetEquipmentDetailEBean.class
										.getName(),
								CargoLogSheetPassengerDetailEBean.class
										.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName() };

						ControllerUtil.multiEntryRefreshData(request, gridIds,
								ebeanClassName);

					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					return (Object) new Object[] { pageName, getFieldErrors() };
				}
			}
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		request.getSession().setAttribute("invisible",false);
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
			bean = ((CargoLogSheetAction) actn).getBean();
			containerSummaryBean = ((CargoLogSheetAction) actn).getContainerSummaryBean();// New Conatiner Summary 
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		// Detail Part: Collecting detail values from Corresponding Grid
		@SuppressWarnings("rawtypes")
		ArrayList cargoList =ControllerUtil.multiEntryCollectAll("CARGO_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList containerList =ControllerUtil.multiEntryCollectAll("CONTAINER_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList gangList =ControllerUtil.multiEntryCollectAll("GANG_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList stoppageList =ControllerUtil.multiEntryCollectAll("STOPPAGE_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList equipmentList =ControllerUtil.multiEntryCollectAll("EQUIPMENT_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList passengerList =ControllerUtil.multiEntryCollectAll("PASSENGER_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList tankerList =ControllerUtil.multiEntryCollectAll("TANKER_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList employeeList =ControllerUtil.multiEntryCollectAll("EMPLOYEE_GRID",request);// M.E. ************************

		
		// New Conatiner Summary : Start
		ArrayList containerSummaryList=new ArrayList();
		containerSummaryList.add(containerSummaryBean);
		// New Conatiner Summary : End
		
		
		// Detail Part: Setting values in Corresponding ArrayList decleared in header entity bean
		bean.setCargo(cargoList);
		bean.setContainer(containerList);
		bean.setGang(gangList);
		bean.setStoppage(stoppageList);
		bean.setEquipment(equipmentList);
		bean.setPassenger(passengerList);
		bean.setTanker(tankerList);
		bean.setEmployee(employeeList);
		bean.setContainerSummary(containerSummaryList);// New Conatiner Summary 
		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			String id = ((String[])ret)[1];
			ControllerUtil.setPageSuccessMessage(request,"Cargo Log Sheet Added Successfully - <b>"+id+"</b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
				String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
											CargoLogSheetGangDetailEBean.class.getName(),
											CargoLogSheetContainerDetailEBean.class.getName(),
											CargoLogSheetStoppageDetailEBean.class.getName(),
											CargoLogSheetEquipmentDetailEBean.class.getName(),
											CargoLogSheetPassengerDetailEBean.class.getName(),
											CargoLogSheetTankerDetailEBean.class.getName(),
											CargoLogSheetEmployeeEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((CargoLogSheetAction) actn).setBean(null);
		return "add"; // Forward name
		
//		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
//		((CargoLogSheetAction) actn).setBean(null);
//		return show(request,response,actn);//"add"; // Forward name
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
			((CargoLogSheetAction) actn).setBean(ret);
		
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
				((CargoLogSheetAction) actn).setContainerSummaryBean((CargoLogSheetContainerSummaryDetailEBean) containerSummary.get(0));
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
	
		// for total idle hours calculation : Start
		
		double totalIdleHours=0;
		for(int i=0;stoppage != null && i<stoppage.size();i++)
		{
			CargoLogSheetStoppageDetailEBean st=(CargoLogSheetStoppageDetailEBean) stoppage.get(i);
			double dtnDuration=0;
			try {
				dtnDuration = Double.parseDouble(st.getDtn_duration());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			totalIdleHours = totalIdleHours+dtnDuration;
		}
		//totalIdleHours=totalIdleHours/60;
		
		 DecimalFormat df = new DecimalFormat("###########.##");
		bean.setTotal_idle_min(df.format(totalIdleHours));
		//bean.setTotal_idle_hours(df.format(totalIdleHours));
		
		// for total idle hours calculation : End
		
		// Calculate Total Import & Export Cargo Quantity
		@SuppressWarnings("rawtypes")
		ArrayList cargoList =ControllerUtil.multiEntryCollectAll("CARGO_GRID",request);
		
		double totalImportQuantity=0;
		double totalExportQuantity=0;
		for(int i=0;i<cargoList.size();i++)
		{
			CargoLogSheetCargoDetailEBean c=(CargoLogSheetCargoDetailEBean) cargoList.get(i);
			if(c.getImp_exp_trans_flg().equals("I"))
			{
				//totalImportQuantity=0;
				try {
					totalImportQuantity=totalImportQuantity+Double.parseDouble(c.getQty_mt());
				} catch (Exception e) {
					// TODO Auto-generated catch block
					//e.printStackTrace();
				}
			}
			else
			{
				//totalExportQuantity=0;
				try {
					totalExportQuantity=totalExportQuantity+Double.parseDouble(c.getQty_mt());
				} catch (Exception e) {
					// TODO Auto-generated catch block
					//e.printStackTrace();
				}
			}
		}
		
		bean.setImport_total_mt(df.format(totalImportQuantity));
		bean.setExport_total_mt(df.format(totalExportQuantity));
		// Calculate Total Import & Export Cargo Quantity
		
		
		if(bean.getLog_sheet_activity() != null && bean.getLog_sheet_activity().equals("Y"))
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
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
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		if (actn != null) {
			bean = ((CargoLogSheetAction) actn).getBean();
			containerSummaryBean = ((CargoLogSheetAction) actn).getContainerSummaryBean();// New Conatiner Summary 
		}
		
		ArrayList cargoList =ControllerUtil.multiEntryCollectAll("CARGO_GRID",request);
		ArrayList containerList =ControllerUtil.multiEntryCollectAll("CONTAINER_GRID",request);
		ArrayList gangList =ControllerUtil.multiEntryCollectAll("GANG_GRID",request);
		ArrayList stoppageList =ControllerUtil.multiEntryCollectAll("STOPPAGE_GRID",request);
		ArrayList equipmentList =ControllerUtil.multiEntryCollectAll("EQUIPMENT_GRID",request);// M.E. ************************
		ArrayList passengerList =ControllerUtil.multiEntryCollectAll("PASSENGER_GRID",request);// M.E. ************************
		ArrayList tankerList =ControllerUtil.multiEntryCollectAll("TANKER_GRID",request);// M.E. ************************
		ArrayList employeeList =ControllerUtil.multiEntryCollectAll("EMPLOYEE_GRID",request);// M.E. ************************
		
		// New Conatiner Summary : Start
		ArrayList containerSummaryList=new ArrayList();
		containerSummaryList.add(containerSummaryBean);
		// New Conatiner Summary : End
		
		bean.setCargo(cargoList);
		bean.setContainer(containerList);
		bean.setGang(gangList);
		bean.setStoppage(stoppageList);
		bean.setEquipment(equipmentList);
		bean.setPassenger(passengerList);
		bean.setTanker(tankerList);
		bean.setEmployee(employeeList);
		bean.setContainerSummary(containerSummaryList);// New Conatiner Summary 
		
		String pk=bean.getLog_sheet_no();
		CargoLogSheetHdrEBean oldBean = (CargoLogSheetHdrEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		
		Object ret = objLocalRemote.edit(bean);
		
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
		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,CargoLogSheetHdrEBean.class.getName());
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
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId = sesInfo.getUserInfo().getSelectedZoneID();
		
		
//		String logSheetNo=(String) request.getParameter("log_sheet_no_rs");
		String vesselNo=(String) request.getParameter("vessel_no_rs");
		String vesselName=(String) request.getParameter("vessel_name_rs");
		String logSheetDateString=(String) request.getParameter("logsheet_date_s_rs");
		String shift=(String) request.getParameter("shift_name_rs");
		String location=(String) request.getParameter("location_name_rs");
		String activity=(String) request.getParameter("log_sheet_activity_desc_rs");
		String workCommence=(String) request.getParameter("work_commence_time_s_rs");
		String workFinish=(String) request.getParameter("work_finish_time_s_rs");
		
//		if(logSheetNo==null)
//			logSheetNo="";
		if(vesselNo==null)
			vesselNo="";
		
		if(vesselName==null)
			vesselName="";
		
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
		
		//String[] param={logSheetNo,vesselNo,logSheetDateString,shift,location,activity,workCommence,workFinish};
		String[] param={vesselNo,logSheetDateString,shift,location,activity,workCommence,workFinish,zoneId,vesselName};
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow( ControllerUtil.getShowPageRangeParam(param,request) );
		ControllerUtil.setPagination(ret, request);
		
		//ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		
		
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
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		if(pkValArry[1] != null && pkValArry[1].equals("N"))		
			ret = objLocalRemote.delete(pkValArry[0]);
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Only Non Finalized Records can be deleted");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			return show(request,response,actn);
		}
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
	* Method Name:			okClickForCargo
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		request.getSession().setAttribute("invisible",true);
		cargoBean = ((CargoLogSheetAction) actn).getCargoBean();
		
//		if (cargoBean.getQty().equals("")) 
//		{
//			String quantity = cargoBean.getQty();
//			String uom = cargoBean.getUom();
//			String qtyMt = cargoBean.getQty_mt();
//			Object[] param = { uom, quantity, qtyMt, "2" };
//			if (!qtyMt.equalsIgnoreCase("") && !uom.equalsIgnoreCase("")) 
//			{
//				String ret = objLocalRemote.getConvertedQuantity(param).toString();
//				cargoBean.setQty(ret);
//			}
//		}
		String otherGrid[]={"GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,cargoBean,"CARGO_GRID",request,
				CargoLogSheetCargoDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
//		cargoBean.setBags(null);
//		cargoBean.setQty(null);
//		cargoBean.setQty_mt(null);
//		cargoBean.setGang_no(null);
//		cargoBean.setGang_id(null);
		
		String iaEa=cargoBean.getIa_ea_no();
		String cargoCode=cargoBean.getCargo_desc();
		String cargoDescVal=cargoBean.getCargo_desc_value();
		String uomCode=cargoBean.getUom();
		String uomName=cargoBean.getUom_name();
		String polFlag=cargoBean.getPol_flag();
		String handledQuantity=cargoBean.getHandled_quantity();
		String balanceQuantity=cargoBean.getBalance_quantity();
		String iaEaFlag=cargoBean.getImp_exp_trans_flg();
		
		((CargoLogSheetAction) actn).setCargoBean(null);

		cargoBean=new CargoLogSheetCargoDetailEBean();
		cargoBean.setIa_ea_no(iaEa);
		cargoBean.setCargo_desc(cargoCode);
		cargoBean.setCargo_desc_value(cargoDescVal);
		cargoBean.setUom(uomCode);
		cargoBean.setUom_name(uomName);
		cargoBean.setPol_flag(polFlag);
		cargoBean.setHandled_quantity(handledQuantity);
		cargoBean.setBalance_quantity(balanceQuantity);
		cargoBean.setImp_exp_trans_flg(iaEaFlag);
		
		// Calculate Total Import & Export Cargo Quantity
		@SuppressWarnings("rawtypes")
		ArrayList cargoList =ControllerUtil.multiEntryCollectAll("CARGO_GRID",request);
		
		double totalImportQuantity=0;
		double totalExportQuantity=0;
		for(int i=0;i<cargoList.size();i++)
		{
			CargoLogSheetCargoDetailEBean c=(CargoLogSheetCargoDetailEBean) cargoList.get(i);
			if(c.getImp_exp_trans_flg().equals("I"))
			{
				try {
					totalImportQuantity=totalImportQuantity+Double.parseDouble(c.getQty_mt());
				} catch (Exception e) {
					// TODO Auto-generated catch block
					totalImportQuantity=totalImportQuantity+0;
//					e.printStackTrace();
				}
			}
			else
			{
				try {
					totalExportQuantity=totalExportQuantity+Double.parseDouble(c.getQty_mt());
				} catch (Exception e) {
					// TODO Auto-generated catch block
					totalExportQuantity=totalExportQuantity+0;
//					e.printStackTrace();
				}
			}
		}
		
		DecimalFormat df=new DecimalFormat("0.000");
		bean.setImport_total_mt(df.format(totalImportQuantity));
		bean.setExport_total_mt(df.format(totalExportQuantity));
		// Calculate Total Import & Export Cargo Quantity
		
		
		
		
		
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddCargo
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForCargo(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditCargo
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForCargo(request,response,actn);
		return ret;
		
	}
	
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

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetAction)actn).getCargoBean(), "CARGO_GRID", "bean", "cargoBean", request);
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
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			if(bean.getLog_sheet_activity()!= null && bean.getLog_sheet_activity().equals("Y"))
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteCargo
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoLogSheetCargoDetailEBean.class, "CARGO_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteCargo(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
									CargoLogSheetGangDetailEBean.class.getName(),
									CargoLogSheetContainerDetailEBean.class.getName(),
									CargoLogSheetStoppageDetailEBean.class.getName(),
									CargoLogSheetEquipmentDetailEBean.class.getName(),
									CargoLogSheetPassengerDetailEBean.class.getName(),
									CargoLogSheetTankerDetailEBean.class.getName(),
									CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		// Calculate Total Import & Export Cargo Quantity
		@SuppressWarnings("rawtypes")
		ArrayList cargoList =ControllerUtil.multiEntryCollectAll("CARGO_GRID",request);
		
		double totalImportQuantity=0;
		double totalExportQuantity=0;
		for(int i=0;i<cargoList.size();i++)
		{
			CargoLogSheetCargoDetailEBean c=(CargoLogSheetCargoDetailEBean) cargoList.get(i);
			if(c.getImp_exp_trans_flg().equals("I"))
			{
				totalImportQuantity=totalImportQuantity+Double.parseDouble(c.getQty_mt());
			}
			else
			{
				totalExportQuantity=totalExportQuantity+Double.parseDouble(c.getQty_mt());
			}
		}
		
		DecimalFormat df=new DecimalFormat("#################.###");
		bean.setImport_total_mt(df.format(totalImportQuantity));
		bean.setExport_total_mt(df.format(totalExportQuantity));
		// Calculate Total Import & Export Cargo Quantity
		
		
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
	
	
	/********************************
	 * Cargo Detail : End
	 ********************************/
	
	/********************************
	 * Gang Detail : Start
	 ********************************/
	private CargoLogSheetGangDetailEBean gangBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForGang
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForGang(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		request.getSession().setAttribute("invisible",true);
		gangBean = ((CargoLogSheetAction) actn).getGangBean();
		
		String otherGrid[]={"CARGO_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,gangBean,"GANG_GRID",request,
				CargoLogSheetGangDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((CargoLogSheetAction) actn).setGangBean(null);
		ControllerUtil.setActiveTag(request, "3");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddGang
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddGang(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForGang(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditGang
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditGang(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForGang(request,response,actn);
		return ret;
		
	}
	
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

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetAction)actn).getGangBean(), "GANG_GRID", "bean", "gangBean", request);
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
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			//if(bean.getLog_sheet_activity() == null )
			if(bean.getLog_sheet_activity()!= null && bean.getLog_sheet_activity().equals("Y"))
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteGang
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteGang(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoLogSheetGangDetailEBean.class, "GANG_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteGang(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "3");
		
		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
									CargoLogSheetGangDetailEBean.class.getName(),
									CargoLogSheetContainerDetailEBean.class.getName(),
									CargoLogSheetStoppageDetailEBean.class.getName(),
									CargoLogSheetEquipmentDetailEBean.class.getName(),
									CargoLogSheetPassengerDetailEBean.class.getName(),
									CargoLogSheetTankerDetailEBean.class.getName(),
									CargoLogSheetEmployeeEBean.class.getName()};
		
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
	
	/********************************
	 * Gang Detail : End
	 *******************************/
	
	/*******************************
	 * Container Detail : Start
	 *******************************/
	private CargoLogSheetContainerDetailEBean containerBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForContainer
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		request.getSession().setAttribute("invisible",true);
		containerBean = ((CargoLogSheetAction) actn).getContainerBean();
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,containerBean,"CONTAINER_GRID",request,
				CargoLogSheetContainerDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((CargoLogSheetAction) actn).setContainerBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddContainer
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForContainer(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditContainer
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForContainer(request,response,actn);
		return ret;
		
	}
	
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

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetAction)actn).getContainerBean(), "CONTAINER_GRID", "bean", "containerBean", request);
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
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			//if(bean.getLog_sheet_activity() == null )
			if(bean.getLog_sheet_activity()!= null && bean.getLog_sheet_activity().equals("Y"))
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteContainer
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoLogSheetContainerDetailEBean.class, "CONTAINER_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteContainer(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "2");
		
//		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID"};
//		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
//									CargoLogSheetGangDetailEBean.class.getName(),
//									CargoLogSheetContainerDetailEBean.class.getName(),
//									CargoLogSheetStoppageDetailEBean.class.getName()};
		
		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
									CargoLogSheetGangDetailEBean.class.getName(),
									CargoLogSheetContainerDetailEBean.class.getName(),
									CargoLogSheetStoppageDetailEBean.class.getName(),
									CargoLogSheetEquipmentDetailEBean.class.getName(),
									CargoLogSheetPassengerDetailEBean.class.getName(),
									CargoLogSheetTankerDetailEBean.class.getName(),
									CargoLogSheetEmployeeEBean.class.getName()};
		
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
	
	/*******************************
	 * Container Detail : End
	 *******************************/
	
	/*******************************
	 * Stoppage Detail : Start 
	 *******************************/
	private CargoLogSheetStoppageDetailEBean stoppageBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForStoppage
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	@SuppressWarnings("rawtypes")
	private String okClickForStoppage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		request.getSession().setAttribute("invisible",true);
		stoppageBean = ((CargoLogSheetAction) actn).getStoppageBean();
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,stoppageBean,"STOPPAGE_GRID",request,
				CargoLogSheetStoppageDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
		
		// for total idle hours calculation : Start
		ArrayList stoppageList =ControllerUtil.multiEntryCollectAll("STOPPAGE_GRID",request);
		double totalIdleHours=0;
		for(int i=0;stoppageList != null && i<stoppageList.size();i++)
		{
			CargoLogSheetStoppageDetailEBean st=(CargoLogSheetStoppageDetailEBean) stoppageList.get(i);
			double dtnDuration=Double.parseDouble(st.getDtn_duration());
			
			totalIdleHours = totalIdleHours+dtnDuration;
		}
//		totalIdleHours=totalIdleHours/60;
		DecimalFormat df = new DecimalFormat("########.##");
		
//		bean.setTotal_idle_hours(df.format(totalIdleHours));
		
		
		bean.setTotal_idle_min(df.format(totalIdleHours));
		// for total idle hours calculation : End
		
		String stoppageType=stoppageBean.getStoppage_type();
		
		((CargoLogSheetAction) actn).setStoppageBean(null);
		stoppageBean= new CargoLogSheetStoppageDetailEBean();
		stoppageBean.setStoppage_type(stoppageType);
		
		ControllerUtil.setActiveTag(request, "4");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddStoppage
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddStoppage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForStoppage(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditStoppage
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditStoppage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForStoppage(request,response,actn);
		return ret;
		
	}
	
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

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetAction)actn).getStoppageBean(), "STOPPAGE_GRID", "bean", "stoppageBean", request);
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
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			//if(bean.getLog_sheet_activity() == null )
			if(bean.getLog_sheet_activity()!= null && bean.getLog_sheet_activity().equals("Y"))
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteStoppage
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteStoppage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoLogSheetStoppageDetailEBean.class, "STOPPAGE_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteStoppage(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "4");
		
//		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID"};
//		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
//									CargoLogSheetGangDetailEBean.class.getName(),
//									CargoLogSheetContainerDetailEBean.class.getName(),
//									CargoLogSheetStoppageDetailEBean.class.getName()};
		
		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
									CargoLogSheetGangDetailEBean.class.getName(),
									CargoLogSheetContainerDetailEBean.class.getName(),
									CargoLogSheetStoppageDetailEBean.class.getName(),
									CargoLogSheetEquipmentDetailEBean.class.getName(),
									CargoLogSheetPassengerDetailEBean.class.getName(),
									CargoLogSheetTankerDetailEBean.class.getName(),
									CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		// for total idle hours calculation : Start
		ArrayList stoppageList =ControllerUtil.multiEntryCollectAll("STOPPAGE_GRID",request);
		double totalIdleHours=0;
		for(int i=0;stoppageList != null && i<stoppageList.size();i++)
		{
			CargoLogSheetStoppageDetailEBean st=(CargoLogSheetStoppageDetailEBean) stoppageList.get(i);
			double dtnDuration=Double.parseDouble(st.getDtn_duration());
			
			totalIdleHours = totalIdleHours+dtnDuration;
		}
//				totalIdleHours=totalIdleHours/60;
		DecimalFormat df = new DecimalFormat("########.##");
		
//				bean.setTotal_idle_hours(df.format(totalIdleHours));
		
		
		bean.setTotal_idle_min(df.format(totalIdleHours));
		// for total idle hours calculation : End
		
		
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
	* Method Name:			okClickForEquipment
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		request.getSession().setAttribute("invisible",true);
		ControllerUtil.setBeanAttributeInRequest(request, "equipmentBean");
		equipmentBean = ((CargoLogSheetAction) actn).getEquipmentBean();
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,equipmentBean,"EQUIPMENT_GRID",request,
				CargoLogSheetEquipmentDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((CargoLogSheetAction) actn).setEquipmentBean(null);
		ControllerUtil.setActiveTag(request, "5");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddEquipment
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForEquipment(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditEquipment
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForEquipment(request,response,actn);
		return ret;
		
	}
	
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

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetAction)actn).getEquipmentBean(), "EQUIPMENT_GRID", "bean", "equipmentBean", request);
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
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			//if(bean.getLog_sheet_activity().equals("Y") )
			if(bean.getLog_sheet_activity()!= null && bean.getLog_sheet_activity().equals("Y"))
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteEquipment
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoLogSheetEquipmentDetailEBean.class, "EQUIPMENT_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteEquipment(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		
		
		
		
		ControllerUtil.setActiveTag(request, "5");
		
		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
									CargoLogSheetGangDetailEBean.class.getName(),
									CargoLogSheetContainerDetailEBean.class.getName(),
									CargoLogSheetStoppageDetailEBean.class.getName(),
									CargoLogSheetEquipmentDetailEBean.class.getName(),
									CargoLogSheetPassengerDetailEBean.class.getName(),
									CargoLogSheetTankerDetailEBean.class.getName(),
									CargoLogSheetEmployeeEBean.class.getName()};
		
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
	
	/*******************************
	 * Equipment Detail : End
	 *******************************/
	
	/*******************************
	 * Passenger Detail : Start 
	 *******************************/
	private CargoLogSheetPassengerDetailEBean passengerBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForPassenger
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForPassenger(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		request.getSession().setAttribute("invisible",true);
		passengerBean = ((CargoLogSheetAction) actn).getPassengerBean();
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,passengerBean,"PASSENGER_GRID",request,
				CargoLogSheetPassengerDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((CargoLogSheetAction) actn).setPassengerBean(null);
		ControllerUtil.setActiveTag(request, "6");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddPassenger
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddPassenger(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForPassenger(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditPassenger
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditPassenger(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForPassenger(request,response,actn);
		return ret;
		
	}
	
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

		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetAction)actn).getPassengerBean(), "PASSENGER_GRID", "bean", "passengerBean", request);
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
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			//if(bean.getLog_sheet_activity() == null )
			if(bean.getLog_sheet_activity()!= null && bean.getLog_sheet_activity().equals("Y"))
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeletePassenger
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeletePassenger(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoLogSheetPassengerDetailEBean.class, "PASSENGER_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deletePassenger(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		
		
		
		
		ControllerUtil.setActiveTag(request, "6");
		
		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
									CargoLogSheetGangDetailEBean.class.getName(),
									CargoLogSheetContainerDetailEBean.class.getName(),
									CargoLogSheetStoppageDetailEBean.class.getName(),
									CargoLogSheetEquipmentDetailEBean.class.getName(),
									CargoLogSheetPassengerDetailEBean.class.getName(),
									CargoLogSheetTankerDetailEBean.class.getName(),
									CargoLogSheetEmployeeEBean.class.getName()};
		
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
	
	/*******************************
	 * Passenger Detail : End
	 *******************************/
	
	/*******************************
	 * Tanker Detail : Start 
	 *******************************/
	private CargoLogSheetTankerDetailEBean tankerBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForTanker
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForTanker(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		request.getSession().setAttribute("invisible",true);
		tankerBean = ((CargoLogSheetAction) actn).getTankerBean();
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","EMPLOYEE_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetEmployeeEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,tankerBean,"TANKER_GRID",request,
				CargoLogSheetTankerDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((CargoLogSheetAction) actn).setTankerBean(null);
		ControllerUtil.setActiveTag(request, "7");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddTanker
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddTanker(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForTanker(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditPassenger
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditTanker(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForTanker(request,response,actn);
		return ret;
		
	}
	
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
		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetAction)actn).getTankerBean(), "TANKER_GRID", "bean", "tankerBean", request);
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
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			//if(bean.getLog_sheet_activity() == null )
			if(bean.getLog_sheet_activity()!= null && bean.getLog_sheet_activity().equals("Y"))
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteTanker
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteTanker(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoLogSheetTankerDetailEBean.class, "TANKER_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteTanker(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		
		
		
		
		ControllerUtil.setActiveTag(request, "7");
		
		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
									CargoLogSheetGangDetailEBean.class.getName(),
									CargoLogSheetContainerDetailEBean.class.getName(),
									CargoLogSheetStoppageDetailEBean.class.getName(),
									CargoLogSheetEquipmentDetailEBean.class.getName(),
									CargoLogSheetPassengerDetailEBean.class.getName(),
									CargoLogSheetTankerDetailEBean.class.getName(),
									CargoLogSheetEmployeeEBean.class.getName()};
		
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
	
	/*******************************
	 * Tanker Detail : End
	 *******************************/
	
	/*******************************
	 * Employee Detail : Start
	 *******************************/
	private CargoLogSheetEmployeeEBean employeeBean;

	/*********************************************************************
	*
	* Method Name:			okClickForEmployee
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForEmployee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		request.getSession().setAttribute("invisible",true);
		employeeBean = ((CargoLogSheetAction) actn).getEmployeeBean();
		
		String otherGrid[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID"};
		String otherEbean[]={CargoLogSheetCargoDetailEBean.class.getName(),
								CargoLogSheetGangDetailEBean.class.getName(),
								CargoLogSheetContainerDetailEBean.class.getName(),
								CargoLogSheetStoppageDetailEBean.class.getName(),
								CargoLogSheetEquipmentDetailEBean.class.getName(),
								CargoLogSheetPassengerDetailEBean.class.getName(),
								CargoLogSheetTankerDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,employeeBean,"EMPLOYEE_GRID",request,
				CargoLogSheetTankerDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((CargoLogSheetAction) actn).setEmployeeBean(null);
		//ControllerUtil.setActiveTag(request, "8");
		ControllerUtil.setActiveTag(request, "7");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddEmployee
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddEmployee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForEmployee(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditEmployee
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditEmployee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForEmployee(request,response,actn);
		return ret;
		
	}
	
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
		ControllerUtil.multiEntryGet(actn, ((CargoLogSheetAction)actn).getEmployeeBean(), "EMPLOYEE_GRID", "bean", "employeeBean", request);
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
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			//if(bean.getLog_sheet_activity() == null )
			if(bean.getLog_sheet_activity()!= null && bean.getLog_sheet_activity().equals("Y"))
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteEmployee
	* Date of Creation:		09-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteEmployee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoLogSheetEmployeeEBean.class, "EMPLOYEE_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteEmployee(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
//		else if (((String[])ret)[0].equals("success")) 
//		{
//			ArrayList al = new ArrayList();
//			al.add("Record Deleted Successfully");
//			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//			
//		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		
		
		
		
		//ControllerUtil.setActiveTag(request, "8");
		ControllerUtil.setActiveTag(request, "7");
		
		String gridIds[]={"CARGO_GRID","GANG_GRID","CONTAINER_GRID","STOPPAGE_GRID","EQUIPMENT_GRID","PASSENGER_GRID","TANKER_GRID","EMPLOYEE_GRID"};
		String ebeanClassName[]={CargoLogSheetCargoDetailEBean.class.getName(),
									CargoLogSheetGangDetailEBean.class.getName(),
									CargoLogSheetContainerDetailEBean.class.getName(),
									CargoLogSheetStoppageDetailEBean.class.getName(),
									CargoLogSheetEquipmentDetailEBean.class.getName(),
									CargoLogSheetPassengerDetailEBean.class.getName(),
									CargoLogSheetTankerDetailEBean.class.getName(),
									CargoLogSheetEmployeeEBean.class.getName()};
		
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
	/*******************************
	 * Employee Detail : End
	 *******************************/

	
	
	/*********************************************************************
	*
	* Method Name:			lookUpShift
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpShift(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpShift(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPShiftEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocation
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		String params = request.getParameter("paramLists");
		if (zoneID.equals("ZONE/2")) 
		{
			String [] param=(String[]) params.split(",");
			CargoLogSheetHdrEBean loc=new CargoLogSheetHdrEBean();
			loc.setLocation("LOC/69");
			loc.setLocation_name("ZONE B BERTH");
			loc.setBerth_in_time_s(param[1]);
			loc.setBerth_out_time_s(param[2]);
			
			ArrayList<Object> retList=new ArrayList<Object>();
			retList.add(loc);
			try {
				ControllerUtil.setLookupResult(request, response, retList,
						CargoLogSheetHdrEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "lookup"; // Forward name
		}
		else
		{
			
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
					.lookUpLocation(params);
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret,
							CargoLogSheetHdrEBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; // Forward name
		}
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocation
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String getDefautLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		String data = "|||||||||";
		String vcn = request.getParameter("vcn");
		String shiftStart = request.getParameter("shiftStart");
		String shiftEnd = request.getParameter("shiftEnd");
		
		if (zoneID.equals("ZONE/2")) 
		{
			data="ZONE B BERTH"+"|||"+"LOC/69"+"|||"+shiftStart+"|||"+shiftEnd;
			ControllerUtil.setAjaxReturnData(request, response, data);
			return "ajaxReturn";
		}
		else
		{
			
			
			if (!vcn.equalsIgnoreCase("")) {
				ArrayList<CargoLogSheetHdrEBean> ret = (ArrayList<CargoLogSheetHdrEBean>) objLocalRemote
						.lookUpLocation(vcn + "," + shiftStart + "," + shiftEnd);
				if (ret.size() > 0) {
					data = ret.get(0).getLocation_name() + "|||"
							+ ret.get(0).getLocation() + "|||"
							+ ret.get(0).getBerth_in_time_s() + "|||"
							+ ret.get(0).getBerth_out_time_s();
				}

				ControllerUtil.setAjaxReturnData(request, response, data);
				return "ajaxReturn";
			}
			ControllerUtil.setAjaxReturnData(request, response, data);
			return "ajaxReturn";
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupReason
	* Date of Creation:		19-FEB-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Reason lookup table.
	*
	********************************************************************/
	
	public String lookupReasonEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateReasonDescLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ReasonMasterEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocation
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpLiterageLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLiterageLocation(params);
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
	* Method Name:			lookUpVcn
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCalinvVcn(new Object[]{params,zoneID});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoLogSheetVcnViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	@SuppressWarnings("unchecked")
	public String lookupAutoVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();

		String[] params=new String[]{	"vessel_no","%"+request.getParameter("term")+"%",
										"zoneId",zoneId,
										//"logsheetDate",request.getParameter("bean.logsheet_date_s"),
										//"shift",request.getParameter("bean.shift"),
										"shiftStart",request.getParameter("bean.shift_start_time_s"),
										"shiftEnd",request.getParameter("bean.shift_end_time_s")};
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoVcn(params));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpBergeVcn(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpBergeVcn(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, BergeVCNViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUom
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpUom(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUom(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpIaEaNumnber
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpIaEaNumnber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpIaEaNumnber(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ImportExportApplicationViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookupAutoIaEaNumnber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String[] params=new String[]{"iaEa","%"+request.getParameter("term")+"%",
									 "vcn",request.getParameter("bean.vcn"),
									 "iet",request.getParameter("cargoBean.imp_exp_trans_flg")};
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoIaEaNumnber(params));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpIaEaNumnber
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpIaEaNumberContainer(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		
//		String containers=" ";
//		@SuppressWarnings("rawtypes")
//		ArrayList containerList =ControllerUtil.multiEntryCollectAll("CONTAINER_GRID",request);
//		for(int i=0;i<containerList.size();i++)
//		{
//			CargoLogSheetContainerDetailEBean cont=(CargoLogSheetContainerDetailEBean) containerList.get(i);
//			if(containers.equals(" "))
//				containers="'"+cont.getContainer_no()+"'";
//			else
//				containers=containers+",'"+cont.getContainer_no()+"'";
//		}
		
		
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpIaEaNumberContainer(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoLogSheetImportExportApplicationContainerViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpBgaId
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpBgaId(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpBgaId(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GangAllocationViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpReason
	* Date of Creation:		11-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpReason(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpReason(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ReasonMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	@SuppressWarnings("unchecked")
	public String lookupAutoReason(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoReason(new String[]{"reason","%"+request.getParameter("term")+"%","auth",request.getParameter("reasonTypeGang")}));
		return "ajaxReturn";
	}
	
	@SuppressWarnings("unchecked")
	public String lookupAutoReasonEquipment(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoReason(new String[]{"reason","%"+request.getParameter("term")+"%","auth",request.getParameter("reasonTypeEquip")}));
		return "ajaxReturn";
	}
	
	@SuppressWarnings("unchecked")
	public String lookupAutoReasonStoppage(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoReasonStoppage(new String[]{"reason","%"+request.getParameter("term")+"%","auth",request.getParameter("stoppageBean.stoppage_type")}));
		return "ajaxReturn";
	}
	/*********************************************************************
	*
	* Method Name:			lookUpExemptedReason
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpExemptedReason(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpExemptedReason(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoLogSheetWarfageExemptionViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpExemptedReason
	* Date of Creation:		19-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpContainerISOCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpContainerISOCode(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoLogSheetContainerISOCodeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpEquipmentNumber
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpEquipmentNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpEquipmentNumber(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLicence
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings({ "unchecked" })
	public String lookupResourceIndent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>)objLocalRemote.lookupResourceIndent(params);
		//ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.lookupResourceIndent(params);
		if (ret != null)
		try {
			// ControllerUtil.setLookupResult(request, response, ret, ResourceEquipmentAllocationDOFDEBean.class.getName());
		//	ControllerUtil.setLookupResult(request, response, ret, ResourceIndentHeaderEBean.class.getName());
			ControllerUtil.setLookupResult(request, response, ret, ResourceIndentHeaderEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLicence
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpLicence(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLicence(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PvtEquipmentLicenseEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoCode
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCargoCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoCode(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, WharfageRateMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	//############################################ modified by Subhajit ##########################################################//
	public String lookupAutoCargoCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String dummyVesssel=request.getParameter("bean.vessel_no").toString();
		String vcn=request.getParameter("bean.vcn").toString();
		String flag=request.getParameter("cargoBean.imp_exp_trans_flg").toString();
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoCargoCode(new String[]{"cargo","%"+request.getParameter("term")+"%",
																											"vcn",vcn,
																											"iaEaFlag",flag,dummyVesssel}));
		return "ajaxReturn";
	}
	//############################################ modified by Subhajit ##########################################################//
	/*********************************************************************
	*
	* Method Name:			lookUpEmployee
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpEmployee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpEmployee(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoLogSheetEmployeeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	@SuppressWarnings("unchecked")
	public String lookupAutoEmployee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoEmployee(new String[]{"roll","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpDesignation
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpDesignation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpDesignation(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoLogSheetDesignationViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpContainerLoadType
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpContainerLoadType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpContainerLoadType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ContainerLoadEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpGang
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpGang(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		String gangs=" ";
		@SuppressWarnings("rawtypes")
		ArrayList gangList =ControllerUtil.multiEntryCollectAll("GANG_GRID",request);
		for(int i=0;i<gangList.size();i++)
		{
			CargoLogSheetGangDetailEBean gang=(CargoLogSheetGangDetailEBean) gangList.get(i);
			if(gangs.equals(" "))
				gangs="'"+gang.getBga_id()+"'";
			else
				gangs=gangs+"'"+gang.getBga_id()+"'";
		}
		
		Object[] totalParam={params,gangs};
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpGang(totalParam);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoLogSheetGangViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	@SuppressWarnings("unchecked")
	public String lookupAutoGang(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String gangs=" ";
		@SuppressWarnings("rawtypes")
		ArrayList gangList =ControllerUtil.multiEntryCollectAll("GANG_GRID",request);
		for(int i=0;i<gangList.size();i++)
		{
			CargoLogSheetGangDetailEBean gang=(CargoLogSheetGangDetailEBean) gangList.get(i);
			if(gangs.equals(" "))
				gangs="'"+gang.getBga_id()+"'";
			else
				gangs=gangs+"'"+gang.getBga_id()+"'";
		}
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoGang(new String[]{"gang_number","%"+request.getParameter("term")+"%",
																									   "vcn",request.getParameter("bean.vcn"),
																									   "shift",request.getParameter("bean.shift"),
																									   "act",request.getParameter("bean.logsheet_date_s"),
																									   "gangs",gangs}));
		return "ajaxReturn";
	}
	/*********************************************************************
	*
	* Method Name:			lookUpGang
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpGangEmployeeTab(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		String gangs=" ";
		
		
		Object[] totalParam={params,gangs};
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpGang(totalParam);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoLogSheetGangViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupOperator
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupOperator(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupOperator(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CHLPEmployeeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public String lookupAutoOperator(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoOperator(new String[]{"op","%"+request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			reportGenerate
	* Date of Creation:		14-DECEMBER-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String reportGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String[] pk = strPKs.split(",");
		request.getSession().setAttribute("PARAM", pk[0]);
		return "report";
	}
	
	/*********************************************************************
	*
	* Method Name:			getConvertedQuantity
	* Date of Creation:		21-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To get Converted Quantity
	*
	********************************************************************/
	
	public String getConvertedQuantity(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String pageName = (String) request.getParameter("pageName");
		String quantity=request.getParameter("quantity");
		String uom=request.getParameter("uom");
		String qtyMt=request.getParameter("qtyMt");
		String cargoCode=request.getParameter("cargoCode");
		
		Object[] param={uom,quantity,qtyMt,"1",cargoCode};
		
		if (!quantity.equalsIgnoreCase("") && !uom.equalsIgnoreCase("")) {
			String ret = objLocalRemote.getConvertedQuantity(param).toString();
			String data=ret+"|||"+quantity;
			ControllerUtil.setAjaxReturnData(request,response,data);
			return "ajaxReturn";
		}
		ControllerUtil.setAjaxReturnData(request,response,"|||");
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			getConvertedQuantity
	* Date of Creation:		21-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To get Converted Quantity
	*
	********************************************************************/
	
	public String getConvertedQuantityMt(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String pageName = (String) request.getParameter("pageName");
		String quantity=request.getParameter("quantity");
		String uom=request.getParameter("uom");
		String qtyMt=request.getParameter("qtyMt");
		String cargoCode=request.getParameter("cargoCode");
		
		Object[] param={uom,quantity,qtyMt,"2",cargoCode};
		
		if (!qtyMt.equalsIgnoreCase("") && !uom.equalsIgnoreCase("") ) {
			String ret = objLocalRemote.getConvertedQuantity(param).toString();
			String data=qtyMt+"|||"+ret;
			ControllerUtil.setAjaxReturnData(request,response,data);
			return "ajaxReturn";
		}
		ControllerUtil.setAjaxReturnData(request,response,"|||");
		return "ajaxReturn";
	}
	
	public CargoLogSheetHdrEBean getBean() {
		return bean;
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

	public ICargoLodSheetSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ICargoLodSheetSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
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

	public ArrayList<CntCombo> getEquipmentNoList() {
		return equipmentNoList;
	}

	public void setEquipmentNoList(ArrayList<CntCombo> equipmentNoList) {
		this.equipmentNoList = equipmentNoList;
	}

	public ArrayList<CntCombo> getShiftList() {
		return shiftList;
	}

	public void setShiftList(ArrayList<CntCombo> shiftList) {
		this.shiftList = shiftList;
	}

	public ArrayList<CntCombo> getGangList() {
		return gangList;
	}

	public void setGangList(ArrayList<CntCombo> gangList) {
		this.gangList = gangList;
	}
} 
