package controller.cargoOperation.transaction.cargoOccupancyRentalArea;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.transaction.cargoOccupancyRentalArea.CargoOccupancyRentalAreaAllotOrderVwEBean;
import model.cargoOperation.transaction.cargoOccupancyRentalArea.ICargoOccupancyRentalAreaSBeanGeneric;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyDetailEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.CargoOccupancyAreaUomViewEBean;
import model.view.CargoOccupancyCurrentPositionViewEBean;
import model.view.CargoOccupancyLengthUomViewEBean;
import model.view.CargoOccupancyPackageTypeViewEBean;
import model.view.CargoOccupancyPreviousPositionViewEBean;
import model.view.CargoOccupancyShowViewEBean;
import model.view.CargoOccupancyUomViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CargoOccupancyRentalAreaAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	ICargoOccupancyRentalAreaSBeanGeneric objLocalRemote = null;
	private CargoOccupancyHeaderEBean bean;
	
	private static final String  ADD_PAGE_NAME="Cargo Operation.Transaction.Cargo Occupancy Rental Area.Add";
	private static final String EDIT_PAGE_NAME="Cargo Operation.Transaction.Cargo Occupancy Rental Area.Edit";
//	private static final String VIEW_PAGE_NAME="Cargo Operation.Transaction.Cargo Occupancy Rental Area.View";
	private static final String SHOW_PAGE_NAME="Cargo Operation.Transaction.Cargo Occupancy Rental Area.Show";
	
	private ArrayList<CntCombo> operationTypeDesc;
	
	public CargoOccupancyRentalAreaAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
		// TODO Auto-generated constructor stub
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		19-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoOccupancyRentalAreaSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoOccupancyRentalAreaSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoOccupancyRentalAreaSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		19-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() 
	{	
		operationTypeDesc = new ArrayList<CntCombo>();
		
		operationTypeDesc.add(new CntCombo("CO", "Cargo Occupancy"));
		operationTypeDesc.add(new CntCombo("CM", "Cargo Movement")); 
		operationTypeDesc.add(new CntCombo("CR", "Cargo Release")); 

		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		19-FEB-2013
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
	* Date of Creation:		19-FEB-2013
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
		
		return null;
	}
	
	private Object validateStorePosition(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		
		if (actn != null)
		{
			storePositionBean = ((CargoOccupancyRentalAreaAction) actn).getStorePositionBean();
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
		
		if (storePositionBean.getUom() == null || storePositionBean.getUom().equals("") || storePositionBean.getUom().length() <= 0) 
		{
			addFieldError("storePositionBean.uom","UOM is required");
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
		
		if(bean.getOperation().equals("CO"))
		{
			if (storePositionBean.getCurr_pos_name() == null || storePositionBean.getCurr_pos_name().equals("") || storePositionBean.getCurr_pos_name().length() <= 0) 
			{
				addFieldError("storePositionBean.curr_pos_name","Current Position is required");
				found = true;
				end=false;
			}	
		}
		
		if(bean.getOperation().equals("CM"))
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
		
		if(bean.getOperation().equals("CR"))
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
				
				
				ControllerUtil.multiEntryRefreshData(request, null, null);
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
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((CargoOccupancyRentalAreaAction) actn).getBean();
		}
		
		if(pageName.equals("edit"))
			bean.setOperation_type(bean.getOperation());
			
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getOccupancy_date(), "Occupancy Date", "MD$LCD", null, null);
		if (chkFldErrMsg != null) {
			addFieldError("bean.occupancy_date_s",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getStore_order_id(), "Allotment Order Id", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.store_order_id",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getCargo_desc(), "Cargo", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.cargo_desc",chkFldErrMsg);
			found = true;
		}
		
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getWarehouse_type_name(), "Warehouse Type", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.warehouse_type_name",chkFldErrMsg);
			found = true;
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
	
					}
					
					if (detail.getPrev_pos_name() == null || detail.getPrev_pos_name().equals("") || detail.getPrev_pos_name().length() <= 0)
					{
						cm=true;
						
					}
				}
				
				if(bean.getOperation_type().equals("CR"))
				{
					if (detail.getPrev_pos_name() == null || detail.getPrev_pos_name().equals("") || detail.getPrev_pos_name().length() <= 0)
					{
						cr=true;
						
					}
				}
				
			}
			
			if(co)
			{
				ControllerUtil.setPageErrorMessage(request, "Current Position is required in all records");
				if(!found){
					ControllerUtil.setActiveTag(request, "1");
					try {
											
						ControllerUtil.multiEntryRefreshData(request, null, null);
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
						
						String gridIds[]={"STORE_POSITION_GRID"};
						String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName()};
						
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
						
						String gridIds[]={"STORE_POSITION_GRID"};
						String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName()};
						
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
				
				String gridIds[]={"STORE_POSITION_GRID"};
				String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName()};
				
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
	* Date of Creation:		19-FEB-2013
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
	* Date of Creation:		19-FEB-2013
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
	* Date of Creation:		19-FEB-2013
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
			bean = ((CargoOccupancyRentalAreaAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		bean.setZone_id(ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID());
		// Store Detail
		@SuppressWarnings("rawtypes")
		ArrayList storePositionList =ControllerUtil.multiEntryCollectAll("STORE_POSITION_GRID",request);// M.E. ************************
		
		
		bean.setOccupancyDetail(storePositionList);// M.E. ************************
		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			String id = ((String[])ret)[1];
			ControllerUtil.setPageSuccessMessage(request,"Cargo Occupancy Rental Area Added Successfully -  <b><font color='navy'>"+id+"</font></b>");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"STORE_POSITION_GRID"};
				String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((CargoOccupancyRentalAreaAction) actn).setBean(null);
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		19-FEB-2013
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
			((CargoOccupancyRentalAreaAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Store Tab
		ArrayList storePositionList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getOccupancyDetail().toArray(), CargoOccupancyDetailEBean.class.getName());
		ret.setOccupancyDetail(null);

		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "STORE_POSITION_GRID",storePositionList,CargoOccupancyDetailEBean.class.getName());

		}
		ControllerUtil.multiEntryArrangeAll("STORE_POSITION_GRID", request, storePositionList,actn);

		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		19-FEB-2013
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

		
		if (actn != null) {
			bean = ((CargoOccupancyRentalAreaAction) actn).getBean();
		}
		CargoOccupancyHeaderEBean oldBean = (CargoOccupancyHeaderEBean) objLocalRemote.getByPK(bean.getOccupancy_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		bean.setOperation_type(oldBean.getOperation_type());
		bean.setOccupancyDetail(storePositionList);

		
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
	* Date of Creation:		19-FEB-2013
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
		String storeOrder=(String) request.getParameter("store_order_id_rs");
		String area=(String) request.getParameter("area_rs");
		String area_uom=(String) request.getParameter("area_uom_rs");
		String activity=(String) request.getParameter("occupancy_activity_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] param={operationType,operationDate,storeOrder,area,area_uom,activity,sesInfo.getUserInfo().getUser_id(),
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
	* Date of Creation:		19-FEB-2013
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
	* Date of Creation:		19-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForStorePosition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		storePositionBean = ((CargoOccupancyRentalAreaAction) actn).getStorePositionBean();
		
		
		ControllerUtil.multiEntryAddEdit(actn,storePositionBean,"STORE_POSITION_GRID",request,
				CargoOccupancyDetailEBean .class.getName(),null,null,null);// M.E.
		
				
		((CargoOccupancyRentalAreaAction) actn).setStorePositionBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddStorePosition
	* Date of Creation:		19-FEB-2013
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
	* Date of Creation:		19-FEB-2013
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
	* Date of Creation:		19-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Store Position Tab
	*
	********************************************************************/
	
	public String onGridClickStorePosition(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoOccupancyRentalAreaAction)actn).getStorePositionBean(), "STORE_POSITION_GRID", "bean", "storePositionBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		
		ControllerUtil.multiEntryRefreshData(request, null, null);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteStorePosition
	* Date of Creation:		19-FEB-2013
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

		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"STORE_POSITION_GRID"};
		String ebeanClassName[]={CargoOccupancyDetailEBean.class.getName()};
		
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

	/*********************************************************************
	*
	* Method Name:			lookupStorageOrderHeader
	* Date of Creation:		19-FEB-2013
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
		String zoneId=ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID();
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupStorageOrderHeader(zoneId);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoOccupancyRentalAreaAllotOrderVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupUomHeader
	* Date of Creation:		19-FEB-2013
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
	* Date of Creation:		19-FEB-2013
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
	* Method Name:			lookupPreviousStorePositionDetail
	* Date of Creation:		19-FEB-2013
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
	* Method Name:			lookupCurrentStorePositionDetail
	* Date of Creation:		19-FEB-2013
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
	* Method Name:			lookupAreaUom
	* Date of Creation:		19-FEB-2013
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
	* Date of Creation:		19-FEB-2013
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

	public ArrayList<CntCombo> getOperationTypeDesc() {
		return operationTypeDesc;
	}

	public void setOperationTypeDesc(ArrayList<CntCombo> operationTypeDesc) {
		this.operationTypeDesc = operationTypeDesc;
	}

	public CargoOccupancyDetailEBean getStorePositionBean() {
		return storePositionBean;
	}

	public void setStorePositionBean(CargoOccupancyDetailEBean storePositionBean) {
		this.storePositionBean = storePositionBean;
	}

	public CargoOccupancyHeaderEBean getBean() {
		return bean;
	}

	public void setBean(CargoOccupancyHeaderEBean bean) {
		this.bean = bean;
	}
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		22-FEB-2013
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
	
}
