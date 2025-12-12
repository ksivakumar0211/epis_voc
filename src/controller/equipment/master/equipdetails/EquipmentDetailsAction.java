package controller.equipment.master.equipdetails;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.master.equipdetails.EquipmentDetailsDetailEBean;
import model.equipment.master.equipdetails.EquipmentDetailsHeaderEBean;
import model.equipment.master.equipdetails.IEquipmentDetailsSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class EquipmentDetailsAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	IEquipmentDetailsSBeanGeneric objLocalRemote = null;
	private EquipmentDetailsHeaderEBean bean;
	private EquipmentDetailsDetailEBean selectedEquipmentDetailsDetailEBean;
	private ArrayList<CntCombo> delFlagDesc;     // Generate Combo for Active Flag
	private final String ADD_PAGE = "Equipment.Master.Equipment Details.Add";
	private final String EDIT_PAGE = "Equipment.Master.Equipment Details.Edit";
	
	
	public EquipmentDetailsAction() {
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		14-MAY-2012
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
		
				
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		11-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.master.equipdetails.IEquipmentDetailsSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IEquipmentDetailsSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EquipmentDetailsSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEquipmentDetailsSBeanGeneric) obj;
	}
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

/*	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}*/
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		15-MAY-2012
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

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.equals("onOkClickForEquipmentDetailsOnAddPage")) 
		{
			return validateEquipmentDetailsDetailForAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}		
		
		if (vTask != null && vTask.equals("onOkClickForEquipmentDetailsOnEditPage"))
		{
			return validateEquipmentDetailsDetailForAddEdit(request, response, atn, "edit");
		}		
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Equipment Details.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false, emptyDateField, inValidDate, notInRange , nan;
		
		if (actn != null)
		{
			bean = ((EquipmentDetailsAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Equipment Type Description' Field validation Starts */
			if (bean.getEquip_type_desc() == null || bean.getEquip_type_desc().length() <= 0) {
				addFieldError("bean.equip_type_desc","Description is required.");
				found = true;
			}
			/* 'Equipment Type Description' Field validation Ends */
			
			/* 'Equipment Type Code' Field validation Starts */
			if (bean.getEquip_type_cd() == null || bean.getEquip_type_cd().length() <= 0) {
				addFieldError("bean.equip_type_cd","Equipment Type Code is required.");
				found = true;
			}
			/* 'Equipment Type Code' Field validation Ends */
			
             
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		  }
			
			
			
		if (found)
		{		
			String[] gridIds={"equipmentDetails_grid_id"};
			String[] ebeanClassName={EquipmentDetailsDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			validateEquipmentDetailsDetailForAddEdit
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add and Edit Page of Detail of Equipment Details.  
	*
	********************************************************************/
	
	private Object validateEquipmentDetailsDetailForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		if (actn != null)
		{
			selectedEquipmentDetailsDetailEBean = ((EquipmentDetailsAction) actn).getSelectedEquipmentDetailsDetailEBean();
			bean = ((EquipmentDetailsAction) actn).getBean();
		}

		if (selectedEquipmentDetailsDetailEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			/* 'Equipment No' Field validation Starts */
			if (selectedEquipmentDetailsDetailEBean.getEquip_no() == null || selectedEquipmentDetailsDetailEBean.getEquip_no().length() <= 0) {
				addFieldError("selectedEquipmentDetailsDetailEBean.equip_no","Equipment No is required.");
				found = true;
			}
            /* 'Equipment No' Field validation Ends */	
			
//			/* 'Equipment Sub Type' Field validation Starts */
//			if (selectedEquipmentDetailsDetailEBean.getSub_type_cd() == null || selectedEquipmentDetailsDetailEBean.getSub_type_cd().length() <= 0) {
//				addFieldError("selectedEquipmentDetailsDetailEBean.sub_type_cd","Equipment Sub Type is required.");
//				found = true;
//			}
//            /* 'Equipment Sub Type' Field validation Ends */	
			
			/* 'Equipment Name' Field validation Starts */
			if (selectedEquipmentDetailsDetailEBean.getEquipment_name() == null || selectedEquipmentDetailsDetailEBean.getEquipment_name().length() <= 0) {
				addFieldError("selectedEquipmentDetailsDetailEBean.equipment_name","Equipment Name is required.");
				found = true;
			}
            /* 'Equipment Name' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
			nan = false; // Re-initialized flag variables to false.
			
			/* 'Capacity' Field validation Starts */
			if( selectedEquipmentDetailsDetailEBean.getHauling_capacity().isEmpty() == false || selectedEquipmentDetailsDetailEBean.getHauling_capacity().length() > 0)
			{
				/* If 'Capacity' is not an empty Field... */
				try
				{					
					int haulCap = Integer.parseInt(selectedEquipmentDetailsDetailEBean.getHauling_capacity());
					if(haulCap <= 0)
					{
						addFieldError("selectedEquipmentDetailsDetailEBean.hauling_capacity", "Please Enter a positive 'Capacity'");
						found = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("selectedEquipmentDetailsDetailEBean.hauling_capacity","Capacity should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'Capacity' Field validation Ends */	
			
			/* 'Cost' Field validation Starts */
			if( selectedEquipmentDetailsDetailEBean.getEquip_cost().isEmpty() == false || selectedEquipmentDetailsDetailEBean.getEquip_cost().length() > 0)
			{
				/* If 'Cost' is not an empty Field... */
				try
				{					
					int cost = Integer.parseInt(selectedEquipmentDetailsDetailEBean.getEquip_cost());
					if(cost <= 0)
					{
						addFieldError("selectedEquipmentDetailsDetailEBean.equip_cost", "Please Enter a positive 'Cost'");
						found = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}
				if(nan)
				{
					addFieldError("selectedEquipmentDetailsDetailEBean.equip_cost","Cost should be numeric.");
					found = true;			
				}
			}// End Of If Block.
			/* 'Cost' Field validation Ends */
			
			/* ***********************************
			 * Numeric Field Validation Ends 
			 * *********************************** */
			
			
			
			/* Date Field validation Starts */
			
			if ((selectedEquipmentDetailsDetailEBean.getManufacture_date() != null ) &&
					(selectedEquipmentDetailsDetailEBean.getPurchase_date() != null )) {
				if (selectedEquipmentDetailsDetailEBean.getPurchase_date().before(selectedEquipmentDetailsDetailEBean.getManufacture_date()) ){
					addFieldError("selectedEquipmentDetailsDetailEBean.purchase_date_s","Date Of Purchase should not be before Manufacture Date.");
					found = true;
			    }
			}
				
			if ((selectedEquipmentDetailsDetailEBean.getManufacture_date() != null ) &&	(selectedEquipmentDetailsDetailEBean.getWarranty_valid_date() != null )) {
				if (selectedEquipmentDetailsDetailEBean.getWarranty_valid_date().before(selectedEquipmentDetailsDetailEBean.getManufacture_date()) ){
					addFieldError("selectedEquipmentDetailsDetailEBean.warranty_valid_date_s","Date Of Warranty should not be before Manufacture Date.");
					found = true;
			     }
			}
			
			if ((selectedEquipmentDetailsDetailEBean.getPurchase_date() != null ) && (selectedEquipmentDetailsDetailEBean.getWarranty_valid_date() != null)) {
				if (selectedEquipmentDetailsDetailEBean.getWarranty_valid_date().before(selectedEquipmentDetailsDetailEBean.getPurchase_date())){
					addFieldError("selectedEquipmentDetailsDetailEBean.warranty_valid_date_s","Date Of Warranty should not be before Purchase Date.");
					found = true;
			     }
			}
					
			if ((selectedEquipmentDetailsDetailEBean.getManufacture_date() != null) && (selectedEquipmentDetailsDetailEBean.getWrite_off_date() != null)) {
				if (selectedEquipmentDetailsDetailEBean.getWrite_off_date().before(selectedEquipmentDetailsDetailEBean.getManufacture_date()) ){
					addFieldError("selectedEquipmentDetailsDetailEBean.write_off_date_s","Write Off Date should not be before Manufacture Date.");
					found = true;
			    }
			}
			
			if ((selectedEquipmentDetailsDetailEBean.getPurchase_date() != null ) && (selectedEquipmentDetailsDetailEBean.getWrite_off_date() != null)) {
				if (selectedEquipmentDetailsDetailEBean.getWrite_off_date().before(selectedEquipmentDetailsDetailEBean.getPurchase_date()) ){
					addFieldError("selectedEquipmentDetailsDetailEBean.write_off_date_s","Write Off Date should not be before Purchase Date.");
					found = true;
			    }
			}
			
			if (selectedEquipmentDetailsDetailEBean.getLast_check_date() != null) {
				if (selectedEquipmentDetailsDetailEBean.getLast_check_date().after(new Date())){
					addFieldError("selectedEquipmentDetailsDetailEBean.last_check_date_s","Last Check Date can not be future date.");
					found = true;
			    }
			}
			
			if (selectedEquipmentDetailsDetailEBean.getManufacture_date() != null) {
				if (selectedEquipmentDetailsDetailEBean.getManufacture_date().after(new Date())){
					addFieldError("selectedEquipmentDetailsDetailEBean.manufacture_date_s","Manufacture Date can not be future date.");
					found = true;
			    }
			}
				
		  }
		
		/* Date Field validation End */	
		
		/* 'Active' Field validation Starts */
		if(bean.getDel_flag() !=null && selectedEquipmentDetailsDetailEBean.getDel_flag() != null)
		{
			if (bean.getDel_flag().equals("Y") && selectedEquipmentDetailsDetailEBean.getDel_flag().equals("N")) {
				addFieldError("selectedEquipmentDetailsDetailEBean.del_flag","First Change Active Field to Yes of Equipment Type");
				found = true;
			}
		}
        /* 'Active' Field validation Ends */
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"equipmentDetails_grid_id"};
			String[] ebeanClassName={EquipmentDetailsDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			show
	* Date of Creation:		12-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show("A0001");

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,EquipmentDetailsHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, "Equipment.Master.Equipment Details.Show");
		return "show"; // Forward name

	}	
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		12-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((EquipmentDetailsAction) actn).getBean();
		}
		
		// Equipment Detail Detail
		
		ArrayList equipmentDetailList = ControllerUtil.multiEntryCollectAll("equipmentDetails_grid_id",request);// M.E. ************************
		bean.setEquipmentDeatil(equipmentDetailList);

		/* Hard Code Start */
		bean.setCreated_by("A0001");
		bean.setCreated_on(new Date());
		/* Hard Code End */
		
//		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Equipment Details Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((EquipmentDetailsAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		return show( request,
				 response, actn); // Forward name
	}	
	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		14-May-2012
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
		
		EquipmentDetailsHeaderEBean ret = (EquipmentDetailsHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		ArrayList equipmentDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getEquipmentDeatil().toArray(), EquipmentDetailsDetailEBean.class.getName());
		
		ret.setEquipmentDeatil(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"equipmentDetails_grid_id",equipmentDetailList,EquipmentDetailsDetailEBean.class.getName());
			((EquipmentDetailsAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("equipmentDetails_grid_id", request, equipmentDetailList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		ControllerUtil.enableViewMode(request);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		14-May-2012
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
			bean = ((EquipmentDetailsAction) actn).getBean();
		}
		
		String[] pkValArry = new String[1];
		pkValArry[0] = bean.getEquip_type_cd();
		
		EquipmentDetailsHeaderEBean oldBean = (EquipmentDetailsHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Equipment Details
		
		ArrayList equipmentDetailList = ControllerUtil.multiEntryCollectAll("equipmentDetails_grid_id",request);// M.E. ************************
		bean.setEquipmentDeatil(equipmentDetailList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Equipment Details Modified Successfully");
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
	* Method Name:			lookupUOM
	* Date of Creation:		11-MAY-2012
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
	* Method Name:			onOkClickForEquipmentDetailsOnAddPage
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForEquipmentDetailsOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onOkClickForEquipmentDetails(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentDetailsOnEditPage
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Agent Delivery Order Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForEquipmentDetailsOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForEquipmentDetails(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentDetails
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForAgentDeliveryOrderDetailOnAddPage() and onOkClickForAgentDeliveryOrderDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForEquipmentDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		selectedEquipmentDetailsDetailEBean = ((EquipmentDetailsAction) actn).getSelectedEquipmentDetailsDetailEBean();
		ControllerUtil.multiEntryAddEdit(actn,selectedEquipmentDetailsDetailEBean,"equipmentDetails_grid_id",request,
				EquipmentDetailsDetailEBean.class.getName(),null,null,null);// M.E.
		
		((EquipmentDetailsAction) actn).setSelectedEquipmentDetailsDetailEBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentDetailsOnAddPage
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on EquipmentDetails Tab of Add Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentDetailsOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onGridClickForEquipmentDetails(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentDetailsOnEditPage
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on EquipmentDetails Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentDetailsOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForEquipmentDetails(request,response,actn);
		ControllerUtil.enableViewMode(request);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentDetails
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForEquipmentDetailsOnAddPage() and onGridClickForEquipmentDetailsOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	
	public String onGridClickForEquipmentDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((EquipmentDetailsAction)actn).getSelectedEquipmentDetailsDetailEBean(), "equipmentDetails_grid_id", "bean", "selectedEquipmentDetailsDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String eqTypeCd = ((EquipmentDetailsAction)actn).getSelectedEquipmentDetailsDetailEBean().getEquip_type_cd();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = eqTypeCd;	
		
		if((eqTypeCd != null && eqTypeCd.length() > 0))
		 {
		  EquipmentDetailsHeaderEBean ret = (EquipmentDetailsHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"equipmentDetails_grid_id"};
		String[] ebeanClassName={EquipmentDetailsDetailEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	public EquipmentDetailsHeaderEBean getBean() {
		return bean;
	}


	public void setBean(EquipmentDetailsHeaderEBean bean) {
		this.bean = bean;
	}


	public EquipmentDetailsDetailEBean getSelectedEquipmentDetailsDetailEBean() {
		return selectedEquipmentDetailsDetailEBean;
	}


	public void setSelectedEquipmentDetailsDetailEBean(
			EquipmentDetailsDetailEBean selectedEquipmentDetailsDetailEBean) {
		this.selectedEquipmentDetailsDetailEBean = selectedEquipmentDetailsDetailEBean;
	}


	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}


	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

}
