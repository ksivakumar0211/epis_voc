package controller.equipment.master.equipmentRentRate;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.master.equipmentRentRate.EquipmentRentRateEBean;
import model.equipment.master.equipmentRentRate.EquipmentRentRateSBean;
import model.equipment.master.equipmentRentRate.IEquipmentRentRateSBeanGeneric;
import model.equipment.master.licenseRate.VehicleTypeEBean;

import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class EquipmentRentRateAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;

	IEquipmentRentRateSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;     // Generate Combo for Active Flag
	private ArrayList<CntCombo> equipmentVehicleFlag; 
	private ArrayList<CntCombo> privateGovtFlag; 
	private EquipmentRentRateEBean bean;
	private final String ADD_PAGE = "Equipment.Master.Equipment Rent Rate.Add";
	private final String EDIT_PAGE = "Equipment.Master.Equipment Rent Rate.Edit";
	
	public EquipmentRentRateAction() {
		super();
		objLocalRemote = getSBean();
		populateDropDown();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));	
		
		equipmentVehicleFlag = new ArrayList<CntCombo>();
		equipmentVehicleFlag.add(new CntCombo("E", "EQUIPMENT"));
		equipmentVehicleFlag.add(new CntCombo("V", "VEHICLE"));
		
		privateGovtFlag = new ArrayList<CntCombo>();
		privateGovtFlag.add(new CntCombo("P", "PRIVATE"));
		privateGovtFlag.add(new CntCombo("G", "GOVT"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.levy.ILevySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IEquipmentRentRateSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EquipmentRentRateSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEquipmentRentRateSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		@SuppressWarnings("unused")
		String[] obArry = {sesInfo.getUserInfo().getUser_id()};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,EquipmentRentRateEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Master.Equipment Rent Rate.Show");
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE);		

		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((EquipmentRentRateAction) actn).getBean();			
		}
		
		ControllerUtil.setAuditInfo(request, bean);		
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Equipment Rent Rate Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);			
		}
		
		((EquipmentRentRateAction) actn).setBean(null);
		
		 ControllerUtil.setPageName(request, ADD_PAGE);
		
		showForAdd(request, response);
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPK = (String) request.getParameter("pk");
						EquipmentRentRateEBean ret = (EquipmentRentRateEBean) objLocalRemote.getByPK(strPK);
		
        String refTypeDesc =  objLocalRemote.populateRefTypeLookup(ret.getEquip_vehicle_flag(),ret.getRef_type_cd());
		
		ret.setRefTypeDesc(refTypeDesc);
		
		if (actn != null)
		{
			((EquipmentRentRateAction) actn).setBean(ret);			
		}
		ControllerUtil.setPageName(request, EDIT_PAGE);
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		01-JUNE-2012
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
			bean = ((EquipmentRentRateAction) actn).getBean();
		}
		EquipmentRentRateEBean oldBean = (EquipmentRentRateEBean) objLocalRemote.getByPK(bean.getRate_cd());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,"Equipment Rent Rate Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		01-JUNE-2012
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
				sesInfo.getUserInfo().getLastLoginDate() };
		

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,EquipmentRentRateEBean.class.getName());
		
		return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		01-JUNE-2012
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
	* Date of Creation:		01-JUNE-2012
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
	* Method Name:			validateAddEdit
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Equipment Usage Rate.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		boolean notInRange = false;
		
		
		if (actn != null)
		{
			bean = ((EquipmentRentRateAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			
			
			
			/* 'Rate Deatils' Field validation Starts */
			if (bean.getRate_details() == null || bean.getRate_details().length() <= 0) {
				addFieldError("bean.rate_details","Rate Deatils is required.");
				found = true;
			}
			/* 'Rate Deatils' Field validation Ends */
			
			/* 'Rate' Field validation Starts */
			if (bean.getRate_value() == null || bean.getRate_value().length() <= 0) {
				addFieldError("bean.rate_value","Rate is required.");
				found = true;
			}
			/* 'Rate' Field validation Ends */
			
			/* 'Valid From date' Field validation Starts */
			if (bean.getValid_from_s() == null || bean.getValid_from_s().length() <= 0) {
				addFieldError("bean.valid_from_s","Valid From Date is required.");
				found = true;
			}
			/* 'Valid From date' Field validation Ends */	
			
			/* 'Ref Type Desc' Field validation Starts */
			if (bean.getRefTypeDesc() == null || bean.getRefTypeDesc().length() <= 0) {
				addFieldError("bean.refTypeDesc","Ref Type Desc is required.");
				found = true;
			}
			/* 'Ref Type Desc' Field validation Ends */
			
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
			nan = false; // Re-initialized flag variables to false.
			
			/* 'Capacity From' Field validation Starts */
			if( bean.getCapacity_from().isEmpty() == false || bean.getCapacity_from().length() > 0)
			{
				/* If 'Capacity From' is not an empty Field... */
				try
				{					
					int capacityFrom = Integer.parseInt(bean.getCapacity_from());
					if(capacityFrom <= 0)
					{
						addFieldError("bean.capacity_from", "Please Enter a positive 'Capacity From'");
						found = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.capacity_from","Capacity From should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'Capacity From' Field validation Ends */	
			nan = false;
			
			/* 'Capacity To' Field validation Starts */
			if( bean.getCapacity_to().isEmpty() == false || bean.getCapacity_to().length() > 0)
			{
				/* If 'Capacity To' is not an empty Field... */
				try
				{					
					int capacityTo = Integer.parseInt(bean.getCapacity_to());
					if(capacityTo <= 0)
					{
						addFieldError("bean.capacity_to", "Please Enter a positive 'Capacity To'");
						found = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.capacity_to","Capacity To should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'Capacity To' Field validation Ends */
			nan = false;
			/* 'Unit value' Field validation Starts */
			if( bean.getUnit_value().isEmpty() == false || bean.getUnit_value().length() > 0)
			{
				/* If 'Unit value' is not an empty Field... */
				try
				{					
					int unitValue = Integer.parseInt(bean.getUnit_value());
					if(unitValue <= 0)
					{
						addFieldError("bean.unit_value", "Please Enter a positive 'Unit Value'");
						found = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("bean.unit_value","Unit Value should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'Unit value' Field validation Ends */
			
			nan = false;
			/* ***********************************
			 * Numeric Field Validation Ends 
			 * *********************************** */
			
			/* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
			
			/* 'Rate value' Field validation Starts */
			try
			{				
				/* This field can take (12,2) and +ve */
				if(Double.parseDouble(bean.getRate_value()) > 9999999999.99 || Double.parseDouble(bean.getRate_value()) < 0)
				{
					notInRange = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}			
			if (nan || notInRange) {
				addFieldError("bean.rate_value","Rate value should be between 0 to 9999999999.99");
				found = true;
			}
			/* 'Rate value' Field validation Ends */			
			
			/* ***********************************
			 * Decimal Field Validation Ends 
			 * *********************************** */
			
	         /* Date Field validation Starts */
			
				if ((bean.getValid_from() != null ) &&	(bean.getValid_upto() != null )) {
					if (bean.getValid_upto().before(bean.getValid_from()) ){
						addFieldError("bean.valid_upto_s","'Valid To Date'  should not be before 'Valid from Date'.");
						found = true;
				    }
				}
	          /* Date Field validation End */	
			
	}		
		
		
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE);
			}
			else if(pageName.equals("edit"))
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
	* Method Name:			lookupUOM
	* Date of Creation:		01-JUNE-2012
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
	* Method Name:			lookupRefType
	* Date of Creation:		01-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type Cd OR Vehicle Type Cd lookup table.
	*
	********************************************************************/
	
	public String lookupRefType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((EquipmentRentRateAction) actn).getBean();			
		}
		String paramLists = (String) request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		 
		ArrayList ret = (ArrayList) objLocalRemote.populateRefTypeLookup(pkValArry[0]);

		if (ret != null)
			try {
				if(pkValArry[0].equalsIgnoreCase("E"))
				{
				 ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsHeaderEBean.class.getName());
				}else{				
				 ControllerUtil.setLookupResult(request, response, ret, VehicleTypeEBean.class.getName());
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	
	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}


	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	
	public ArrayList<CntCombo> getEquipmentVehicleFlag() {
		return equipmentVehicleFlag;
	}

	public void setEquipmentVehicleFlag(ArrayList<CntCombo> equipmentVehicleFlag) {
		this.equipmentVehicleFlag = equipmentVehicleFlag;
	}

	public ArrayList<CntCombo> getPrivateGovtFlag() {
		return privateGovtFlag;
	}

	public void setPrivateGovtFlag(ArrayList<CntCombo> privateGovtFlag) {
		this.privateGovtFlag = privateGovtFlag;
	}

	public EquipmentRentRateEBean getBean() {
		return bean;
	}

	public void setBean(EquipmentRentRateEBean bean) {
		this.bean = bean;
	}

	
}
