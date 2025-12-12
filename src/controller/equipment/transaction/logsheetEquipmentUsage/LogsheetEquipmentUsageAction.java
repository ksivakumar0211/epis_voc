package controller.equipment.transaction.logsheetEquipmentUsage;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.transaction.logsheetEquipmentUsage.ILogsheetEquipmentDetailSBeanGeneric;
import model.equipment.transaction.logsheetEquipmentUsage.LogsheetEquipmentDetailEBean;
import model.portOperation.master.reasonMaster.ReasonMasterEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.equipment.application.equipmentRequisition.EquipmentRequisitionAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class LogsheetEquipmentUsageAction extends CommonActionHandler  {
	
	private static final long serialVersionUID = 1L;
	
	ILogsheetEquipmentDetailSBeanGeneric objLocalRemote = null;
	
	private CargoLogSheetHdrEBean bean;
	private LogsheetEquipmentDetailEBean logsheetEquipmentDetailEBean;
	private ArrayList<CntCombo> idleFlagDesc;	
	private final String EDIT_PAGE = "Equipment.Transaction.Equipment Usage.Edit";

	
	public LogsheetEquipmentUsageAction() {
		super();	
		populateDropDown();
		objLocalRemote = getSBean();	
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {	
		idleFlagDesc = new ArrayList<CntCombo>();		
		idleFlagDesc.add(new CntCombo("N", "No"));	
		idleFlagDesc.add(new CntCombo("Y", "Yes"));
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.equipmentRequisition.IResourceRequisitionSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ILogsheetEquipmentDetailSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("LogsheetEquipmentDetailSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ILogsheetEquipmentDetailSBeanGeneric) obj;
	}
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		07-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");			
	
		
		if (vTask != null && vTask.equals("onOkClickForEquipmentUsageOnEditPage"))
		{
			return validateEquipmentUasageForEdit(request, response, atn, "edit");
		}
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateEquipmentUasageForEdit
	* Date of Creation:		07-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Detail of Equipment Usage.  
	*
	********************************************************************/
	
	private Object validateEquipmentUasageForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		boolean notInRange = false;
		
		if (actn != null)
		{
			bean = ((LogsheetEquipmentUsageAction) actn).getBean();
			logsheetEquipmentDetailEBean = ((LogsheetEquipmentUsageAction) actn).getLogsheetEquipmentDetailEBean();
			
		}
		
		ArrayList logsheetEquipmentDetailEBeanList = ControllerUtil.multiEntryCollectAll("equipmentUsage_grid_id",request);// M.E. ************************

		if (logsheetEquipmentDetailEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			
			/* 'Equipment Type' Field validation Starts */
			if (logsheetEquipmentDetailEBean.getEquipTypeDesc() == null || logsheetEquipmentDetailEBean.getEquipTypeDesc().length() <= 0) {
				addFieldError("logsheetEquipmentDetailEBean.equipTypeDesc","Equipment Type is required.");
				found = true;
			}
            /* 'Equipment Type' Field validation Ends */	
			
			/* 'From Time' Field validation Starts */
			if (logsheetEquipmentDetailEBean.getFrom_time() == null ) {
				addFieldError("logsheetEquipmentDetailEBean.from_time_s","From Time is required.");
				found = true;
			}
            /* 'From Time ' Field validation Ends */	
			
			/* 'Quantity' Field validation Starts */
			if (logsheetEquipmentDetailEBean.getQty() == null || logsheetEquipmentDetailEBean.getQty().length() <= 0) {
				addFieldError("logsheetEquipmentDetailEBean.qty","Quantity is required.");
				found = true;
			}
            /* 'Quantity ' Field validation Ends */	
			
			/* 'Uom' Field validation Starts */
			if (logsheetEquipmentDetailEBean.getUomDesc() == null || logsheetEquipmentDetailEBean.getUomDesc().length() <= 0) {
				addFieldError("logsheetEquipmentDetailEBean.uomDesc","Uom is required.");
				found = true;
			}
            /* 'Uom ' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */	
			
			 nan = false; 
			 /* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
		 if( logsheetEquipmentDetailEBean.getQty().isEmpty() == false || logsheetEquipmentDetailEBean.getQty().length() > 0)
			{
				/* 'Quantity' Field validation Starts */
				try
				{				
					/* This field can take (14,5) and +ve */
					if(Double.parseDouble(logsheetEquipmentDetailEBean.getQty()) > 999999999.99999 || Double.parseDouble(logsheetEquipmentDetailEBean.getQty()) < 0)
					{
						notInRange = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}			
				if (nan || notInRange) {
					addFieldError("logsheetEquipmentDetailEBean.qty","Quantity should be between 0 to 999999999.99999");
					found = true;
				}
			}
				/* 'Quantity' Field validation Ends */			
				
			/* ***********************************
			 * Decimal Field Validation Ends 
			 * *********************************** */
			
			/* Date Field validation Starts */
			
			if ((logsheetEquipmentDetailEBean.getFrom_time() != null ) && (logsheetEquipmentDetailEBean.getTo_time() != null )) {
				if (logsheetEquipmentDetailEBean.getTo_time().before(logsheetEquipmentDetailEBean.getFrom_time()) ){
					addFieldError("logsheetEquipmentDetailEBean.end_time_s","To Time should not be before From Time.");
					found = true;
			    }
			}			
			
			/* Date Field validation End */
				
		  }
		
				
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"equipmentUsage_grid_id"};
			String[] ebeanClassName={LogsheetEquipmentDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE);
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
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,CargoLogSheetHdrEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Usage.Show");
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
				
		CargoLogSheetHdrEBean ret = (CargoLogSheetHdrEBean) objLocalRemote.getByPK(strPK);
		
		ArrayList logsheetEquipmentDetailEBeanList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getLogsheetEquipmentDetailEBean().toArray(), LogsheetEquipmentDetailEBean.class.getName());
		
		ret.setLogsheetEquipmentDetailEBean(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"equipmentUsage_grid_id",logsheetEquipmentDetailEBeanList,LogsheetEquipmentDetailEBean.class.getName());
			((LogsheetEquipmentUsageAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("equipmentUsage_grid_id", request, logsheetEquipmentDetailEBeanList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-JUNE-2012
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
			bean = ((LogsheetEquipmentUsageAction) actn).getBean();
		}
	
		
		CargoLogSheetHdrEBean oldBean = (CargoLogSheetHdrEBean) objLocalRemote.getByPK(bean.getLog_sheet_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Allocation DOFD
		
		ArrayList logsheetEquipmentDetailEBeanList = ControllerUtil.multiEntryCollectAll("equipmentUsage_grid_id",request);// M.E. ************************
		bean.setLogsheetEquipmentDetailEBean(logsheetEquipmentDetailEBeanList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Equipment Usage Save Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAllocatedEquipment
	* Date of Creation:		06-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupAllocatedEquipment(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateallocatedEquipmentLookup();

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
	* Method Name:			lookupUOM
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the UOM lookup table.
	*
	********************************************************************/
	
	public String lookupUOM(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateUOMLookup();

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
	* Method Name:			lookupReason
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Reason lookup table.
	*
	********************************************************************/
	
	public String lookupReason(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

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
	* Method Name:			onOkClickForEquipmentUsageOnEditPage
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Usage Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForEquipmentUsageOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForEquipmentUsage(request,response,actn);
		return ret;		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentUsage
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a method for onOkClickForEquipmentUsageOnEditPage() method for Edit page.
	*
	********************************************************************/
	
	private String onOkClickForEquipmentUsage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {		
		
		logsheetEquipmentDetailEBean = ((LogsheetEquipmentUsageAction) actn).getLogsheetEquipmentDetailEBean();
	   
		ControllerUtil.multiEntryAddEdit(actn,logsheetEquipmentDetailEBean,"equipmentUsage_grid_id",request,
				LogsheetEquipmentDetailEBean.class.getName(),null,null,null);// M.E.
		
		((LogsheetEquipmentUsageAction) actn).setLogsheetEquipmentDetailEBean(null);
		
		  
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentUsageOnEditPage
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentUsageOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForEquipmentUsage(request,response,actn);
	
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentAllocation
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a method for onGridClickForEquipmentUsageOnEditPage() method for Edit page.
	*
	********************************************************************/
	
	
	public String onGridClickForEquipmentUsage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((LogsheetEquipmentUsageAction)actn).getLogsheetEquipmentDetailEBean(), "equipmentUsage_grid_id", "bean", "logsheetEquipmentDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");	
		
		String[] gridIds={"equipmentUsage_grid_id"};
		String[] ebeanClassName={LogsheetEquipmentDetailEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForEquipmentUsage
	* Date of Creation:		07-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Equipment Usage Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForEquipmentUsage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, LogsheetEquipmentDetailEBean.class, "equipmentUsage_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "LogsheetEquipmentDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Equipment Usage Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Equipment Usage");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		07-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vcn= request.getParameter("vcn_rs");
		String logsheet_date_s= request.getParameter("logsheet_date_s_rs");
		String location= request.getParameter("location_name_rs");		
		String shift= request.getParameter("shift_rs");
				
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String userId = sesInfo.getUserInfo().getUser_id();
				
		if(vcn == null)
		{
			vcn="";
		}
		if(logsheet_date_s == null)
		{
			logsheet_date_s="";
		}
		
		if(location == null)
		{
			location="";
		}
		
		if(shift == null)
		{
			shift="";
		}
				
		
		String[] obArry = {
				vcn,
				logsheet_date_s,
				location,
				shift				
			//	userId
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CargoLogSheetHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Equipment Usage.Show");
		
		return "show"; // Forward name

	}

	public CargoLogSheetHdrEBean getBean() {
		return bean;
	}

	public void setBean(CargoLogSheetHdrEBean bean) {
		this.bean = bean;
	}

	public LogsheetEquipmentDetailEBean getLogsheetEquipmentDetailEBean() {
		return logsheetEquipmentDetailEBean;
	}

	public void setLogsheetEquipmentDetailEBean(
			LogsheetEquipmentDetailEBean logsheetEquipmentDetailEBean) {
		this.logsheetEquipmentDetailEBean = logsheetEquipmentDetailEBean;
	}
	
	public ArrayList<CntCombo> getIdleFlagDesc() {
		return idleFlagDesc;
	}

	public void setIdleFlagDesc(ArrayList<CntCombo> idleFlagDesc) {
		this.idleFlagDesc = idleFlagDesc;
	}

}
