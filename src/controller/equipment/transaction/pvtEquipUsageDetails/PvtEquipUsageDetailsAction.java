package controller.equipment.transaction.pvtEquipUsageDetails;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.application.equipmentAllocation.IResourceEquipmentAllocationSBeanGeneric;
import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.master.equipdetails.EquipmentDetailsDetailEBean;
import model.equipment.transaction.pvtEquipUsageDetails.EquipmentInOutActivityEBean;
import model.equipment.transaction.pvtEquipUsageDetails.IEquipmentInOutActivitySBeanGeneric;
import model.equipment.transaction.pvtEquipmentGateIn.PvtEquipmentInOutEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;
import controller.common.pageControl.CntCombo;
import controller.equipment.application.equipmentRequisition.EquipmentRequisitionAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class PvtEquipUsageDetailsAction extends CommonActionHandler  {
	
	private static final long serialVersionUID = 1L;
	IEquipmentInOutActivitySBeanGeneric objLocalRemote = null;
	private PvtEquipmentInOutEBean bean;
	private EquipmentInOutActivityEBean equipmentInOutActivityEBean;
	private final String EDIT_PAGE = "Equipment.Transaction.Pvt Equip Usage Details.Edit";
	private ArrayList<CntCombo> workingFlagDesc; 
	

	public PvtEquipUsageDetailsAction() {
		super();	
		populateDropDown();
		objLocalRemote = getSBean();	
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {
		workingFlagDesc = new ArrayList<CntCombo>();
		workingFlagDesc.add(new CntCombo("Y", "Yes"));
		workingFlagDesc.add(new CntCombo("N", "No"));
		
		return null;
	}		
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.equipmentAllocation.IResourceEquipmentAllocationSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IEquipmentInOutActivitySBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EquipmentInOutActivitySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEquipmentInOutActivitySBeanGeneric) obj;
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
	* Date of Creation:		25-JUNE-2012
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
	
		
		if (vTask != null && vTask.equals("onOkClickForPvtEquipUsageOnEditPage"))
		{
			return validatePvtEquipUsageForEdit(request, response, atn, "edit");
		}
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validatePvtEquipUsageForEdit
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Edit Page of Pvt Equip Usage Details.  
	*
	********************************************************************/
	
	private Object validatePvtEquipUsageForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		if (actn != null)
		{
			bean = ((PvtEquipUsageDetailsAction) actn).getBean();
			equipmentInOutActivityEBean = ((PvtEquipUsageDetailsAction) actn).getEquipmentInOutActivityEBean();
			
		}
		
		ArrayList resourceEquipmentAllocationDOFDList = ControllerUtil.multiEntryCollectAll("pvtEquipUsage_grid_id",request);// M.E. ************************

		if (equipmentInOutActivityEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			
			/* 'Location Name' Field validation Starts */
			if (equipmentInOutActivityEBean.getLocationName() == null || equipmentInOutActivityEBean.getLocationName().length() <= 0) {
				addFieldError("equipmentInOutActivityEBean.locationName","Location Name is required.");
				found = true;
			}
            /* 'Location Name' Field validation Ends */	
			
			/* 'From Date' Field validation Starts */
			if (equipmentInOutActivityEBean.getFrom_date() == null ) {
				addFieldError("equipmentInOutActivityEBean.from_date_s","From Date is required.");
				found = true;
			}
            /* 'From Date' Field validation Ends */	
			
			/* 'To Date' Field validation Starts */
			if (equipmentInOutActivityEBean.getTo_date()== null ) {
				addFieldError("equipmentInOutActivityEBean.to_date_s","To Date is required.");
				found = true;
			}
            /* 'To Date' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */	
			
			/* Date Field validation Starts */
			
			if ((equipmentInOutActivityEBean.getFrom_date() != null ) && (equipmentInOutActivityEBean.getTo_date() != null )) {
				if (equipmentInOutActivityEBean.getTo_date().before(equipmentInOutActivityEBean.getFrom_date()) ){
					addFieldError("equipmentInOutActivityEBean.to_date_s","To Date should not be before From Date.");
					found = true;
			    }
			}
			
			/* Date Field validation End */
				
		  }
		
				
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"pvtEquipUsage_grid_id"};
			String[] ebeanClassName={EquipmentInOutActivityEBean.class.getName()};
			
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
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");
//
//		if (ret != null) {
//			ControllerUtil.setShowPageGridData(request,null,ret,PvtEquipmentInOutEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt Equip Usage Details.Show");
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String priv_equip_in_out_id= request.getParameter("priv_equip_in_out_id_rs");
		String license_id= request.getParameter("license_id_rs");
		String equip_id_no= request.getParameter("equip_id_no_rs");
		String equipTypeDesc= request.getParameter("equipTypeDesc_rs");
		String agentName= request.getParameter("agentName_rs");
		String in_date_s= request.getParameter("in_date_s_rs");
		String out_date_s= request.getParameter("out_date_s_rs");
				
		if(license_id == null)
		{
			license_id="";
		}
		
		if(priv_equip_in_out_id == null)
		{
			priv_equip_in_out_id="";
		}
		
		if(equip_id_no == null)
		{
			equip_id_no="";
		}
		
		if(equipTypeDesc == null)
		{
			equipTypeDesc="";
		}
		
		if(agentName == null)
		{
			agentName="";
		}
		
		if(in_date_s == null)
		{
			in_date_s="";
		}
		
		if(out_date_s == null)
		{
			out_date_s="";
		}
		
		String[] obArry = {
				priv_equip_in_out_id,
				license_id,				
				equip_id_no,
				equipTypeDesc,
				agentName,
				in_date_s,
				out_date_s
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,PvtEquipmentInOutEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Transaction.Pvt Equip Usage Details.Show");
		
		return "show"; // Forward name

	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		PvtEquipmentInOutEBean ret = (PvtEquipmentInOutEBean) objLocalRemote.getByPK(pkValArry[0]);	
		
		ArrayList activityDetailsList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getEquipmentInOutActivityDetails().toArray(), EquipmentInOutActivityEBean.class.getName());
		
		ret.setEquipmentInOutActivityDetails(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"pvtEquipUsage_grid_id",activityDetailsList,EquipmentInOutActivityEBean.class.getName());
			((PvtEquipUsageDetailsAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("pvtEquipUsage_grid_id", request, activityDetailsList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		if(bean.getOut_date() != null)			
		{
			ControllerUtil.enableViewMode(request);
		}
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		25-JUNE-2012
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
			bean = ((PvtEquipUsageDetailsAction) actn).getBean();
		}
	
		
		PvtEquipmentInOutEBean oldBean = (PvtEquipmentInOutEBean) objLocalRemote.getByPK(bean.getPriv_equip_in_out_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Allocation DOFD
		
		ArrayList activityDetailsList = ControllerUtil.multiEntryCollectAll("pvtEquipUsage_grid_id",request);// M.E. ************************
		bean.setEquipmentInOutActivityDetails(activityDetailsList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Pvt Equip Usage Details Modified Successfully");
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
	* Method Name:			lookupLocation
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Location lookup table.
	*
	********************************************************************/
	
	public String lookupLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateLocationLookup();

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
	* Method Name:			onOkClickForPvtEquipUsageOnEditPage
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForPvtEquipUsageOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForPvtEquipUsage(request,response,actn);
		return ret;		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForPvtEquipUsage
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForPvtEquipUsageOnEditPage() method for Edit page.
	*
	********************************************************************/
	
	private String onOkClickForPvtEquipUsage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		equipmentInOutActivityEBean = ((PvtEquipUsageDetailsAction) actn).getEquipmentInOutActivityEBean();
		ControllerUtil.multiEntryAddEdit(actn,equipmentInOutActivityEBean,"pvtEquipUsage_grid_id",request,
				EquipmentInOutActivityEBean.class.getName(),null,null,null);// M.E.
		
		((PvtEquipUsageDetailsAction) actn).setEquipmentInOutActivityEBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForPvtEquipUsageOnEditPage
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForPvtEquipUsageOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForPvtEquipUsage(request,response,actn);
		
		if(bean.getOut_date() != null)			
		{
			ControllerUtil.enableViewMode(request);
		}
	
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForPvtEquipUsage
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForPvtEquipUsageOnEditPage() method for Edit page.
	*
	********************************************************************/
	
	
	public String onGridClickForPvtEquipUsage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((PvtEquipUsageDetailsAction)actn).getEquipmentInOutActivityEBean(), "pvtEquipUsage_grid_id", "bean", "equipmentInOutActivityEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");	
		
		String[] gridIds={"pvtEquipUsage_grid_id"};
		String[] ebeanClassName={EquipmentInOutActivityEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForPvtEquipUsage
	* Date of Creation:		25-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Pvt Equip Usage Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForPvtEquipUsage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EquipmentInOutActivityEBean.class, "pvtEquipUsage_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "EquipmentInOutActivityEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Pvt Equip Usage Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Pvt Equip Usage Details");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}

	public PvtEquipmentInOutEBean getBean() {
		return bean;
	}

	public void setBean(PvtEquipmentInOutEBean bean) {
		this.bean = bean;
	}

	public EquipmentInOutActivityEBean getEquipmentInOutActivityEBean() {
		return equipmentInOutActivityEBean;
	}

	public void setEquipmentInOutActivityEBean(
			EquipmentInOutActivityEBean equipmentInOutActivityEBean) {
		this.equipmentInOutActivityEBean = equipmentInOutActivityEBean;
	}

	public ArrayList<CntCombo> getWorkingFlagDesc() {
		return workingFlagDesc;
	}

	public void setWorkingFlagDesc(ArrayList<CntCombo> workingFlagDesc) {
		this.workingFlagDesc = workingFlagDesc;
	}
		
    
}
