package controller.portOperation.transaction.cargoOccupancy;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.employee.CHLPEmployeeEBean;
import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import model.equipment.transaction.pvtEquipLicenseGeneration.PvtEquipmentLicenseEBean;
import model.portOperation.master.reasonMaster.ReasonMasterEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyEquipmentDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;
import model.portOperation.transaction.cargoOccupancy.ICargoOccupancySBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.CargoOccupancyAreaUomViewEBean;
import model.view.CargoOccupancyCurrentPositionViewEBean;
import model.view.CargoOccupancyEquipmentDetailReasonViewEBean;
import model.view.CargoOccupancyEquipmentDetailUomViewEBean;
import model.view.CargoOccupancyLengthUomViewEBean;
import model.view.CargoOccupancyPackageTypeViewEBean;
import model.view.CargoOccupancyPreviousPositionViewEBean;
import model.view.CargoOccupancyShowViewEBean;
import model.view.CargoOccupancyStoreOrderViewEBean;
import model.view.CargoOccupancyUomDetailViewEBean;
import model.view.CargoOccupancyUomViewEBean;
import model.view.CargoOccupancyWareHouseTypeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CargoOccupancyAction  extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ICargoOccupancySBeanGeneric objLocalRemote = null;
	private CargoOccupancyHeaderEBean bean;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Cargo Occupancy.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Cargo Occupancy.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Cargo Occupancy.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Cargo Occupancy.Show";
	
	private ArrayList<CntCombo> operationTypeDesc;
	private ArrayList<CntCombo> idleFlagDesc;
	private ArrayList<CntCombo> workStatusList;
	private ArrayList<CntCombo> portPrivateDesc;
	
	public CargoOccupancyAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
		// TODO Auto-generated constructor stub
	}
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoOccupancySBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoOccupancySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoOccupancySBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() 
	{	
		operationTypeDesc = new ArrayList<CntCombo>();
		idleFlagDesc = new ArrayList<CntCombo>();
		workStatusList = new ArrayList<CntCombo>();
		portPrivateDesc  = new ArrayList<CntCombo>();
		
		operationTypeDesc.add(new CntCombo("CO", "Cargo Occupancy"));
		operationTypeDesc.add(new CntCombo("CM", "Cargo Movement")); 
		operationTypeDesc.add(new CntCombo("CR", "Cargo Release")); 
		
		idleFlagDesc.add(new CntCombo("N", "No")); 
		idleFlagDesc.add(new CntCombo("Y", "Yes"));
				
		workStatusList.add(new CntCombo("S", "Start"));
		workStatusList.add(new CntCombo("W", "WIP"));
		workStatusList.add(new CntCombo("C", "Completion"));
		
		portPrivateDesc.add(new CntCombo("P", "Port"));
		portPrivateDesc.add(new CntCombo("V", "Private"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		11-JULY-2012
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
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) 
	{
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddStorePosition")) 
		{
			return validateStorePosition(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditStorePosition")) 
		{
			return validateStorePosition(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddEquipmentDetail")) 
		{
			return validateEquipment(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditEquipmentDetail")) 
		{
			return validateEquipment(request, response, actn, "edit");
		}
		return null;
	}
	
	private Object validateEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		
		if (actn != null)
		{
			equipmentBean = ((CargoOccupancyAction) actn).getEquipmentBean();
		}
		if (equipmentBean.getEquip_type_name() == null || equipmentBean.getEquip_type_name().equals("") || equipmentBean.getEquip_type_name().length() <= 0) 
		{
			addFieldError("equipmentBean.equip_type_name","Equipment Type is required");
			found = true;
		}
		
		if (equipmentBean.getQty() == null || equipmentBean.getQty().equals("") || equipmentBean.getQty().length() <= 0) 
		{
			addFieldError("equipmentBean.qty","Quantity is required");
			found = true;
		}
		else
		{
			try {
				Double d =Double.parseDouble(equipmentBean.getQty());
				Double max=Math.pow(10,9);
				if(d < 0 || d > max)
				{
					addFieldError("equipmentBean.qty","Quantity value must be between 0-999999999.99999");
					found = true;
				}
			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				addFieldError("equipmentBean.qty","Quantity is a Numaric Field");
				found = true;
			}
		}
		
		if (equipmentBean.getUom_name() == null || equipmentBean.getUom_name().equals("") || equipmentBean.getUom_name().length() <= 0) 
		{
			addFieldError("equipmentBean.uom_name","UOM is required");
			found = true;
		}
		
		boolean from=true;
		if (equipmentBean.getFrom_time_s() == null || equipmentBean.getFrom_time_s().equals("") || equipmentBean.getFrom_time_s().length() <= 0) 
		{
			addFieldError("equipmentBean.from_time_s","From Time is required");
			found = true;
		}
		
		boolean to=true;
		if (equipmentBean.getTo_time_s() == null || equipmentBean.getTo_time_s().equals("") || equipmentBean.getTo_time_s().length() <= 0) 
		{
			addFieldError("equipmentBean.to_time_s","To Time is required");
			found = true;
			to=false;
		}
		
		if(from && to)
		{
			Date fromtime=equipmentBean.getFrom_time();
			Date toTime=equipmentBean.getTo_time();
			int cmp=fromtime.compareTo(toTime);
			if(cmp > 0)
			{
				addFieldError("equipmentBean.to_time_s","To Time should be greater than From Time");
				found = true;
			}
		}
		
//		if (equipmentBean.getUom_name() == null || equipmentBean.getUom_name().equals("") || equipmentBean.getUom_name().length() <= 0) 
//		{
//			addFieldError("equipmentBean.uom_name","UOM is required");
//			found = true;
//		}
		
//		String tonsPerHoist=equipmentBean.getTonnes_per_hoist();
//		String noOfHoist=equipmentBean.getNo_of_hoist();
//		String tonsHandeled=equipmentBean.getTons_handled();
//		String noOfPack=equipmentBean.getNo_of_pack();
		
		boolean t=false;
		String chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getTonnes_per_hoist(), "Tonnes per Hoist", "PF#8,3");
		if (chkFldErrMsg != null) {
			addFieldError("equipmentBean.tonnes_per_hoist",chkFldErrMsg);
			found = true;
		}
		if(equipmentBean.getTonnes_per_hoist().length() > 0)
			t=true;
		
		boolean n=false;
		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_hoist(), "No. of Hoist", "PI#5");
		if (chkFldErrMsg != null) {
			addFieldError("equipmentBean.no_of_hoist",chkFldErrMsg);
			found = true;
		}
		if(equipmentBean.getNo_of_hoist().length() > 0)
			n=true;
		
		boolean h=false;
		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getTons_handled(), "Tons Handeled", "PF#14,3");
		if (chkFldErrMsg != null) {
			addFieldError("equipmentBean.tons_handled",chkFldErrMsg);
			found = true;
		}
		if(equipmentBean.getTons_handled().length() > 0)
			h=true;
		
		boolean p=false;
		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_pack(), "No. of Packs", "PI#5");
		if (chkFldErrMsg != null) {
			addFieldError("equipmentBean.no_of_pack",chkFldErrMsg);
			found = true;
		}
		if(equipmentBean.getNo_of_pack().length() > 0)
			p=true;

		
		if(t || n || h || p)
		{
			chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getTonnes_per_hoist(), "Tonnes per Hoist", "M");
			if (chkFldErrMsg != null) {
				addFieldError("equipmentBean.tonnes_per_hoist",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_hoist(), "No. of Hoist", "M");
			if (chkFldErrMsg != null) {
				addFieldError("equipmentBean.no_of_hoist",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getTons_handled(), "Tons Handeled", "M");
			if (chkFldErrMsg != null) {
				addFieldError("equipmentBean.tons_handled",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_pack(), "No. of Packs", "M");
			if (chkFldErrMsg != null) {
				addFieldError("equipmentBean.no_of_pack",chkFldErrMsg);
				found = true;
			}
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_shifts(), "No. of Shifts", "PF#5,1");
		if (chkFldErrMsg != null) {
			addFieldError("equipmentBean.no_of_shifts",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(equipmentBean.getNo_of_hrs(), "No. of Hours", "PF#8,2");
		if (chkFldErrMsg != null) {
			addFieldError("equipmentBean.no_of_hrs",chkFldErrMsg);
			found = true;
		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		ControllerUtil.setActiveTag(request, "2");
		
		if (found)
		{	
			try {
				
				String gridIds[]={"STORE_POSITION_GRID","EQUIPMENT_GRID"};
				String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName(),CargoOccupancyEquipmentDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}
	private Object validateStorePosition(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		
		if (actn != null)
		{
			storePositionBean = ((CargoOccupancyAction) actn).getStorePositionBean();
		}
		
		if (storePositionBean.getAlloc_quantity() == null || storePositionBean.getAlloc_quantity().equals("") || storePositionBean.getAlloc_quantity().length() <= 0) 
		{
			addFieldError("storePositionBean.alloc_quantity","Allocated Quantity is required");
			found = true;
		}
		else
		{
			try {
				Double d =Double.parseDouble(storePositionBean.getAlloc_quantity());
				Double max=Math.pow(10,11);
				if(d < 0 || d > max)
				{
					addFieldError("storePositionBean.alloc_quantity","Allocated Quantity value must be between 0-99999999999.999");
					found = true;
				}
			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				addFieldError("storePositionBean.alloc_quantity","Allocated Quantity is a Numaric Field");
				found = true;
			}
		}
		
		if (storePositionBean.getUom_name() == null || storePositionBean.getUom_name().equals("") || storePositionBean.getUom_name().length() <= 0) 
		{
			addFieldError("storePositionBean.uom_name","UOM is required");
			found = true;
		}
		
		boolean start=true;
		if (storePositionBean.getStart_date_s() == null || storePositionBean.getStart_date_s().equals("") || storePositionBean.getStart_date_s().length() <= 0) 
		{
			addFieldError("storePositionBean.start_date_s","Start Date is required");
			found = true;
			start=false;
		}
		
		boolean end=true;
		if (storePositionBean.getEnd_date_s() == null || storePositionBean.getEnd_date_s().equals("") || storePositionBean.getEnd_date_s().length() <= 0) 
		{
			addFieldError("storePositionBean.end_date_s","End Date is required");
			found = true;
			end=false;
		}
		
		if(start && end)
		{
			Date startDate=storePositionBean.getStart_date();
			Date endDate=storePositionBean.getEnd_date();
			int cmp=startDate.compareTo(endDate);
			if(cmp > 0)
			{
				addFieldError("storePositionBean.end_date_s","End Date should be greater than Start Date");
				found = true;
			}
		}
		
		if(bean.getOperation_type().equals("CO"))
		{
			if (storePositionBean.getCurr_pos_name() == null || storePositionBean.getCurr_pos_name().equals("") || storePositionBean.getCurr_pos_name().length() <= 0) 
			{
				addFieldError("storePositionBean.curr_pos_name","Current Position is required");
				found = true;
				end=false;
			}	
		}
		
		if(bean.getOperation_type().equals("CM"))
		{
			if (storePositionBean.getCurr_pos_name() == null || storePositionBean.getCurr_pos_name().equals("") || storePositionBean.getCurr_pos_name().length() <= 0) 
			{
				addFieldError("storePositionBean.curr_pos_name","Current Position is required");
				found = true;
				end=false;
			}	
			
			if (storePositionBean.getPrev_pos_name() == null || storePositionBean.getPrev_pos_name().equals("") || storePositionBean.getPrev_pos_name().length() <= 0) 
			{
				addFieldError("storePositionBean.prev_pos_name","Previous Position is required");
				found = true;
				end=false;
			}	
		}
		
		if(bean.getOperation_type().equals("CR"))
		{
			if (storePositionBean.getPrev_pos_name() == null || storePositionBean.getPrev_pos_name().equals("") || storePositionBean.getPrev_pos_name().length() <= 0) 
			{
				addFieldError("storePositionBean.prev_pos_name","Previous Position is required");
				found = true;
				end=false;
			}		
		}
		
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{	
			try {
				
				String gridIds[]={"STORE_POSITION_GRID","EQUIPMENT_GRID"};
				String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName(),CargoOccupancyEquipmentDetailEBean.class.getName()};
				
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
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((CargoOccupancyAction) actn).getBean();
		}
		
		if(pageName.equals("edit"))
			bean.setOperation_type(bean.getOperation());
			
		
		String chkFldErrMsg="";
		if (bean.getTot_area().length() > 0) {
			chkFldErrMsg = ValidateUtil.chkFld(bean.getArea_uom_name(), "UOM",
					"M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.area_uom_name", chkFldErrMsg);
				found = true;
			}
		}
		if (bean.getMax_length().length() > 0) {
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLength_uom_name(),
					"UOM", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.length_uom_name", chkFldErrMsg);
				found = true;
			}
		}
		if (bean.getMax_width().length() > 0) {
			chkFldErrMsg = ValidateUtil.chkFld(bean.getWidth_uom_name(), "UOM",
					"M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.width_uom_name", chkFldErrMsg);
				found = true;
			}
		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getOccupancy_date(), "Occupancy Date", "MD$LCD", null, null);
		if (chkFldErrMsg != null) {
			addFieldError("bean.occupancy_date_s",chkFldErrMsg);
			found = true;
		}
		
//		if (bean.getOccupancy_date_s() == null || bean.getOccupancy_date_s().equals("") || bean.getOccupancy_date_s().length() <= 0) 
//		{
//			addFieldError("bean.occupancy_date_s","Occupancy Date is required");
//			found = true;
//		}
//		else
//		{
//			Date occuDate=bean.getOccupancy_date();
//			Date currentDate=new Date();
//			int cmp=occuDate.compareTo(currentDate);
//			if(cmp > 0)
//			{
//				addFieldError("bean.occupancy_date_s","Occupancy Date should be less than System Date");
//				found = true;
//			}
//		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getStore_order_id(), "Store Order Id", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.store_order_id",chkFldErrMsg);
			found = true;
		}
//		if (bean.getStore_order_id() == null || bean.getStore_order_id().equals("") || bean.getStore_order_id().length() <= 0) 
//		{
//			addFieldError("bean.store_order_id","Store Order Id is required");
//			found = true;
//		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getWarehouse_type_name(), "Warehouse Type", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.warehouse_type_name",chkFldErrMsg);
			found = true;
		}
//		if (bean.getWarehouse_type_name() == null || bean.getWarehouse_type_name().equals("") || bean.getWarehouse_type_name().length() <= 0) 
//		{
//			addFieldError("bean.warehouse_type_name","Warehouse Type is required");
//			found = true;
//		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getQuantity(), "Quantity", "MPF#14,3");
		if (chkFldErrMsg != null) {
			addFieldError("bean.quantity",chkFldErrMsg);
			found = true;
		}
//		if (bean.getQuantity() == null || bean.getQuantity().equals("") || bean.getQuantity().length() <= 0) 
//		{
//			addFieldError("bean.quantity","Quantity is required");
//			found = true;
//		}
//		else
//		{
//			try {
//				Double d =Double.parseDouble(bean.getQuantity());
//				Double max=Math.pow(10,11);
//				if(d < 0 || d > max)
//				{
//					addFieldError("bean.quantity","Quantity value must be between 0-99999999999.999");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				addFieldError("bean.quantity","Quantity is a Numaric Field");
//				found = true;
//			}
//		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getUom_name(), "UOM", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.uom_name",chkFldErrMsg);
			found = true;
		}
//		if (bean.getUom_name() == null || bean.getUom_name().equals("") || bean.getUom_name().length() <= 0) 
//		{
//			addFieldError("bean.uom_name","UOM is required");
//			found = true;
//		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getTot_area(), "Total Area", "PI#10");
		if (chkFldErrMsg != null) {
			addFieldError("bean.tot_area",chkFldErrMsg);
			found = true;
		}
//		if (bean.getTot_area() == null || bean.getTot_area().equals("") || bean.getTot_area().length() <= 0) 
//		{
//			addFieldError("bean.tot_area","Total Area is required");
//			found = true;
//		}
//		else
//		{
//			try {
//				long i=Long.parseLong(bean.getTot_area());
//				if(i < 0)
//				{
//					addFieldError("bean.tot_area","Total Area should be greater than 0");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				addFieldError("bean.tot_area","Total Area is a Numaric Field");
//				found = true;
//			}
//		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getMax_width(), "Max Width", "PF#14,3");
		if (chkFldErrMsg != null) {
			addFieldError("bean.max_width",chkFldErrMsg);
			found = true;
		}
		
//		if (bean.getMax_width() == null || bean.getMax_width().equals("") || bean.getMax_width().length() <= 0) 
//		{
//			addFieldError("bean.max_width","Max Width is required");
//			found = true;
//		}
//		else
//		{
//			try {
//				Double d =Double.parseDouble(bean.getMax_width());
//				Double max=Math.pow(10,11);
//				if(d < 0 || d > max)
//				{
//					addFieldError("bean.max_width","Max Width value must be between 0-99999999999.999");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				addFieldError("bean.max_width","Max Width is a Numaric Field");
//				found = true;
//			}
//		}
// Priyanka Starts //
//		chkFldErrMsg=ValidateUtil.chkFld(bean.getPack_type_name(), "Package Type", "M");
//		if (chkFldErrMsg != null) {
//			addFieldError("bean.pack_type_name",chkFldErrMsg);
//			found = true;
//		}
// Priyanka Ends //		
//		if (bean.getPack_type_name() == null || bean.getPack_type_name().equals("") || bean.getPack_type_name().length() <= 0) 
//		{
//			addFieldError("bean.pack_type_name","Package Type is required");
//			found = true;
//		}
		chkFldErrMsg=ValidateUtil.chkFld(bean.getMax_length(), "Max Length", "PF#14,3");
		if (chkFldErrMsg != null) {
			addFieldError("bean.max_length",chkFldErrMsg);
			found = true;
		}
//		if (bean.getMax_length() == null || bean.getMax_length().equals("") || bean.getMax_length().length() <= 0) 
//		{
//			addFieldError("bean.max_length","Max Length is required");
//			found = true;
//		}
//		else
//		{
//			try {
//				Double d =Double.parseDouble(bean.getMax_length());
//				Double max=Math.pow(10,11);
//				if(d < 0 || d > max)
//				{
//					addFieldError("bean.max_length","Max Length value must be between 0-99999999999.999");
//					found = true;
//				}
//			} catch (NumberFormatException e) {
//				// TODO Auto-generated catch block
//				addFieldError("bean.max_length","Max Length is a Numaric Field");
//				found = true;
//			}
//		}
		
		if(bean.getOperation_type().equals("CO"))
		{
			boolean from = true;
			if (bean.getOccu_from_date_s() == null
					|| bean.getOccu_from_date_s().equals("")
					|| bean.getOccu_from_date_s().length() <= 0) {
				addFieldError("bean.occu_from_date_s", "From Date is required");
				found = true;
				from = false;
			}
			else
			{
				Date fromDate=bean.getOccu_from_date();
				Date sysDate=new Date();
				int pastCheck=fromDate.compareTo(sysDate);
				if(pastCheck >= 0)
				{
					addFieldError("bean.occu_from_date_s","From Date Should Be Less than or Equal To System Date");
					found = true;
				}
			}
			
			
			boolean to = true;
			if (bean.getOccu_to_date_s() == null
					|| bean.getOccu_to_date_s().equals("")
					|| bean.getOccu_to_date_s().length() <= 0) {
//				addFieldError("bean.occu_to_date_s", "To Date is required");
//				found = true;
				to = false;
			}
			if (from && to) {
				Date fromDate = bean.getOccu_from_date();
				Date toDate = bean.getOccu_to_date();
				int cmp = fromDate.compareTo(toDate);
				if (cmp > 0) {
					addFieldError("bean.occu_to_date_s",
							"To Date should be greater than From Date");
					found = true;
				}

			}
		}
		
		try 
		{
			@SuppressWarnings("rawtypes")
			ArrayList storePositionList =ControllerUtil.multiEntryCollectAll("STORE_POSITION_GRID",request);
			
			boolean co=false;
			boolean cm=false;
			boolean cr=false;
			
			for(int i=0;i<storePositionList.size();i++)
			{
				CargoOccupancyDetailEBean detail=(CargoOccupancyDetailEBean) storePositionList.get(i);
				if(bean.getOperation_type().equals("CO"))
				{
					if (detail.getCurr_pos_name() == null || detail.getCurr_pos_name().equals("") || detail.getCurr_pos_name().length() <= 0)
					{
						co=true;
					}
				}
				
				if(bean.getOperation_type().equals("CM"))
				{
					if (detail.getCurr_pos_name() == null || detail.getCurr_pos_name().equals("") || detail.getCurr_pos_name().length() <= 0)
					{
						cm=true;
						//ControllerUtil.setPageErrorMessage(request, "Current Position is required in Record No :"+i+1);
					}
					
					if (detail.getPrev_pos_name() == null || detail.getPrev_pos_name().equals("") || detail.getPrev_pos_name().length() <= 0)
					{
						cm=true;
						//ControllerUtil.setPageErrorMessage(request, "Current Position is required in Record No :"+i+1);
					}
				}
				
				if(bean.getOperation_type().equals("CR"))
				{
					if (detail.getPrev_pos_name() == null || detail.getPrev_pos_name().equals("") || detail.getPrev_pos_name().length() <= 0)
					{
						cr=true;
						//ControllerUtil.setPageErrorMessage(request, "Current Position is required in Record No :"+i+1);
					}
				}
				
			}
			
			if(co)
			{
				ControllerUtil.setPageErrorMessage(request, "Current Position is required in all records");
				if(!found){
					ControllerUtil.setActiveTag(request, "1");
					try {
						
						String gridIds[]={"STORE_POSITION_GRID","EQUIPMENT_GRID"};
						String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName(),CargoOccupancyEquipmentDetailEBean.class.getName()};
						
						ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}	
					return (Object) new Object[] { pageName, getFieldErrors() };
				}
			}
			
			if(cm)
			{
				ControllerUtil.setPageErrorMessage(request, "Both Current & Previous Position is required in all records");
				if(!found){
					ControllerUtil.setActiveTag(request, "1");
					try {
						
						String gridIds[]={"STORE_POSITION_GRID","EQUIPMENT_GRID"};
						String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName(),CargoOccupancyEquipmentDetailEBean.class.getName()};
						
						ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}	
					return (Object) new Object[] { pageName, getFieldErrors() };
				}
			}
			
			if(cr)
			{
				ControllerUtil.setPageErrorMessage(request, "Previous Position is required in all records");
				if(!found){
					ControllerUtil.setActiveTag(request, "1");
					try {
						
						String gridIds[]={"STORE_POSITION_GRID","EQUIPMENT_GRID"};
						String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName(),CargoOccupancyEquipmentDetailEBean.class.getName()};
						
						ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}	
					return (Object) new Object[] { pageName, getFieldErrors() };
				}
			}
			
			
			
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"STORE_POSITION_GRID","EQUIPMENT_GRID"};
				String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName(),CargoOccupancyEquipmentDetailEBean.class.getName()};
				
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
	* Method Name:			show
	* Date of Creation:		11-JULY-2012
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
//			ControllerUtil.setShowPageGridData(request,null,ret,CargoOccupancyShowViewEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		11-JULY-2012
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
			bean = ((CargoOccupancyAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		bean.setZone_id(ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID());
		// Store Detail
		@SuppressWarnings("rawtypes")
		ArrayList storePositionList =ControllerUtil.multiEntryCollectAll("STORE_POSITION_GRID",request);// M.E. ************************
		
		// Equipment Detail
		@SuppressWarnings("rawtypes")
		ArrayList equipmentList =ControllerUtil.multiEntryCollectAll("EQUIPMENT_GRID",request);// M.E. ************************
		
		bean.setOccupancyDetail(storePositionList);// M.E. ************************
		bean.setEquipmentDetail(equipmentList);// M.E. ************************

		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			String id = ((String[])ret)[1];
			ControllerUtil.setPageSuccessMessage(request,"Cargo Occupancy Added Successfully -  <b><font color='navy'>"+id+"</font></b>");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"STORE_POSITION_GRID","EQUIPMENT_GRID"};
				String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName(),
						CargoOccupancyEquipmentDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((CargoOccupancyAction) actn).setBean(null);
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	
	@SuppressWarnings("rawtypes")
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		CargoOccupancyHeaderEBean ret = (CargoOccupancyHeaderEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((CargoOccupancyAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Store Tab
		ArrayList storePositionList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getOccupancyDetail().toArray(), CargoOccupancyDetailEBean.class.getName());
		ret.setOccupancyDetail(null);

		// Equipment Tab
		ArrayList equipmentList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getEquipmentDetail().toArray(), CargoOccupancyEquipmentDetailEBean.class.getName());
		ret.setEquipmentDetail(null);

		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "STORE_POSITION_GRID",storePositionList,CargoOccupancyDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "EQUIPMENT_GRID",equipmentList,CargoOccupancyEquipmentDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("STORE_POSITION_GRID", request, storePositionList,actn);
		ControllerUtil.multiEntryArrangeAll("EQUIPMENT_GRID", request, equipmentList,actn);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList storePositionList =ControllerUtil.multiEntryCollectAll("STORE_POSITION_GRID",request);
		ArrayList equipmentList =ControllerUtil.multiEntryCollectAll("EQUIPMENT_GRID",request);
		
		if (actn != null) {
			bean = ((CargoOccupancyAction) actn).getBean();
		}
		CargoOccupancyHeaderEBean oldBean = (CargoOccupancyHeaderEBean) objLocalRemote.getByPK(bean.getOccupancy_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		bean.setOperation_type(oldBean.getOperation_type());
		bean.setOccupancyDetail(storePositionList);
		bean.setEquipmentDetail(equipmentList);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		String operationType=(String) request.getParameter("operation_type_rs");
		String operationDate=(String) request.getParameter("occupancy_date_rs");
		String fromDate=(String) request.getParameter("occu_from_date_rs");
		String toDate=(String) request.getParameter("occu_to_date_rs");
		String storeOrder=(String) request.getParameter("store_order_id_rs");
		String quantity=(String) request.getParameter("quantity_rs");
		String uom=(String) request.getParameter("uom_rs");
		String activity=(String) request.getParameter("occupancy_activity_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] param={operationType,operationDate,fromDate,toDate,storeOrder,quantity,uom,activity,sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getAgent_cd(),sesInfo.getUserInfo().getSelectedZoneID()};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CargoOccupancyShowViewEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-JULY-2012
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
		
		Object ret = objLocalRemote.delete(strPKs);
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
	
	/*********************************************
	 * Store Position Detail : Start
	 *********************************************/
	
	private CargoOccupancyDetailEBean storePositionBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForStorePosition
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForStorePosition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		storePositionBean = ((CargoOccupancyAction) actn).getStorePositionBean();
		
		String otherGrid[]={"EQUIPMENT_GRID"};
		String otherEbean[]={CargoOccupancyEquipmentDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,storePositionBean,"STORE_POSITION_GRID",request,
				CargoOccupancyDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((CargoOccupancyAction) actn).setStorePositionBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddStorePosition
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddStorePosition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForStorePosition(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditStorePosition
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on C Store Position Tab Edit Page
	*
	********************************************************************/	
	
	public String okClickEditStorePosition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForStorePosition(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickStorePosition
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Store Position Tab
	*
	********************************************************************/
	
	public String onGridClickStorePosition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoOccupancyAction)actn).getStorePositionBean(), "STORE_POSITION_GRID", "bean", "storePositionBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGridIds[]={"EQUIPMENT_GRID"};
		String otherEbeanClassName[]={CargoOccupancyEquipmentDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteStorePosition
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Store Position Tab
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteStorePosition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoOccupancyDetailEBean.class, "STORE_POSITION_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deletePositionDetail(pkValArry);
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
		
		String gridIds[]={"STORE_POSITION_GRID","EQUIPMENT_GRID"};
		String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName(),CargoOccupancyEquipmentDetailEBean.class.getName()};
		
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
	
	/*********************************************
	 * Store Position Detail : End
	 *********************************************/

	/*********************************************
	 * Equipment Detail : Start
	 *********************************************/
	
	private CargoOccupancyEquipmentDetailEBean equipmentBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForEquipment
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		equipmentBean = ((CargoOccupancyAction) actn).getEquipmentBean();
		
		String otherGrid[]={"STORE_POSITION_GRID"};
		String otherEbean[]={CargoOccupancyDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,equipmentBean,"EQUIPMENT_GRID",request,
				CargoOccupancyEquipmentDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((CargoOccupancyAction) actn).setEquipmentBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddEquipmentDetail
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddEquipmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForEquipment(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditEquipmentDetail
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditEquipmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForEquipment(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickEquipmentDetail
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickEquipmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoOccupancyAction)actn).getEquipmentBean(), "EQUIPMENT_GRID", "bean", "equipmentBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGridIds[]={"STORE_POSITION_GRID"};
		String otherEbeanClassName[]={CargoOccupancyDetailEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteEquipmentDetail
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteEquipmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoOccupancyEquipmentDetailEBean.class, "EQUIPMENT_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteEquipmentDetail(pkValArry);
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
		
		String gridIds[]={"STORE_POSITION_GRID","EQUIPMENT_GRID"};
		String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName(),CargoOccupancyEquipmentDetailEBean.class.getName()};
		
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
	
	/*********************************************
	 * Equipment Detail : End
	 *********************************************/
	
	
	/*********************************************************************
	*
	* Method Name:			lookupStorageOrderHeader
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupStorageOrderHeader(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupStorageOrderHeader(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyStoreOrderViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupWareHouseTypeHeader
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupWareHouseTypeHeader(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupWareHouseTypeHeader(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyWareHouseTypeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUomHeader
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupUomHeader(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupUomHeader(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyUomViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPackageTypeHeader
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupPackageTypeHeader(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupPackageTypeHeader(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyPackageTypeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCurrentStorePositionDetail
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupCurrentStorePositionDetail(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupCurrentStorePositionDetail(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyCurrentPositionViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPreviousStorePositionDetail
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupPreviousStorePositionDetail(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		String[] paramArray=params.split(","); 
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupPreviousStorePositionDetail(paramArray);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyPreviousPositionViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUomDetail
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupUomDetail(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupUomDetail(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyUomDetailViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEquipmentType
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupEquipmentType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupEquipmentType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ResourceEquipmentAllocationDOFDEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupReason
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupReason(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupReason(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyEquipmentDetailReasonViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUomEquipmentDetail
	* Date of Creation:		11-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupUomEquipmentDetail(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupUomEquipmentDetail(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyEquipmentDetailUomViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAreaUom
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupAreaUom(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAreaUom(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyAreaUomViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLengthUom
	* Date of Creation:		23-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupLengthUom(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupLengthUom(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyLengthUomViewEBean.class.getName());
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
	
	/*********************************************************************
	*
	* Method Name:			lookupResourceIndent
	* Date of Creation:		30-NOV-2012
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
			ControllerUtil.setLookupResult(request, response, ret, ResourceEquipmentAllocationDOFDEBean.class.getName());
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
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		03-DECEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String[] pk = strPKs.split(",");
		request.getSession().setAttribute("PARAM", pk[0]);
		return "bill";
	}
	
	
	public ArrayList<CntCombo> getOperationTypeDesc() {
		return operationTypeDesc;
	}
	public void setOperationTypeDesc(ArrayList<CntCombo> operationTypeDesc) {
		this.operationTypeDesc = operationTypeDesc;
	}
	public CargoOccupancyHeaderEBean getBean() {
		return bean;
	}
	public void setBean(CargoOccupancyHeaderEBean bean) {
		this.bean = bean;
	}
	public CargoOccupancyDetailEBean getStorePositionBean() {
		return storePositionBean;
	}
	public void setStorePositionBean(CargoOccupancyDetailEBean storePositionBean) {
		this.storePositionBean = storePositionBean;
	}
	public CargoOccupancyEquipmentDetailEBean getEquipmentBean() {
		return equipmentBean;
	}
	public void setEquipmentBean(CargoOccupancyEquipmentDetailEBean equipmentBean) {
		this.equipmentBean = equipmentBean;
	}
	public ArrayList<CntCombo> getIdleFlagDesc() {
		return idleFlagDesc;
	}
	public void setIdleFlagDesc(ArrayList<CntCombo> idleFlagDesc) {
		this.idleFlagDesc = idleFlagDesc;
	}
	public ArrayList<CntCombo> getWorkStatusList() {
		return workStatusList;
	}
	public void setWorkStatusList(ArrayList<CntCombo> workStatusList) {
		this.workStatusList = workStatusList;
	}
	public ArrayList<CntCombo> getPortPrivateDesc() {
		return portPrivateDesc;
	}
	public void setPortPrivateDesc(ArrayList<CntCombo> portPrivateDesc) {
		this.portPrivateDesc = portPrivateDesc;
	}
	
}
