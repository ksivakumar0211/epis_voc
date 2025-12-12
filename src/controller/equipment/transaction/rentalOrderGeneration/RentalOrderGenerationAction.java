package controller.equipment.transaction.rentalOrderGeneration;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.equipment.application.equipmentRentApplication.EquipmentRentApplicationEBean;
import model.equipment.master.equipdetails.EquipmentDetailsDetailEBean;
import model.equipment.transaction.rentalOrderGeneration.IRentOrderSBeanGeneric;
import model.equipment.transaction.rentalOrderGeneration.RentOrderDetailEBean;
import model.equipment.transaction.rentalOrderGeneration.RentOrderHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class RentalOrderGenerationAction extends CommonActionHandler {


	private static final long serialVersionUID = 1L;
	IRentOrderSBeanGeneric objLocalRemote = null;
	private RentOrderHeaderEBean bean;
	private RentOrderDetailEBean rentOrderDetailEBean;
	private ArrayList<CntCombo> statusFlagDesc;     // Generate Combo for Status Flag
	private ArrayList<CntCombo> pvtGovtFlagDesc;     // Generate Combo for Import Export Flag	
	private final String ADD_PAGE = "Equipment.transaction.Rental Order Generation.Add";
	private final String EDIT_PAGE = "Equipment.transaction.Rental Order Generation.Edit";
	private final String SHOW_PAGE = "Equipment.transaction.Rental Order Generation.Show";
	

	public RentalOrderGenerationAction() {
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {
		statusFlagDesc = new ArrayList<CntCombo>();
		statusFlagDesc.add(new CntCombo("D", "DRAFT"));
		statusFlagDesc.add(new CntCombo("S", "SUBMIT"));
		
		pvtGovtFlagDesc = new ArrayList<CntCombo>();
		pvtGovtFlagDesc.add(new CntCombo("P", "Private"));
		pvtGovtFlagDesc.add(new CntCombo("G", "Govt"));
				
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.rentalOrderGeneration.IRentOrderSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRentOrderSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentOrderSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRentOrderSBeanGeneric) obj;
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
	* Date of Creation:		03-JULY-2012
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
		
		if (vTask != null && vTask.equals("onOkClickForRentalOrderGenerationOnAddPage")) 
		{
			return validateRentalOrderGenerationDetailForAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}		
		
		if (vTask != null && vTask.equals("onOkClickForRentalOrderGenerationOnEditPage"))
		{
			return validateRentalOrderGenerationDetailForAddEdit(request, response, atn, "edit");
		}		
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Rental Order Generation.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((RentalOrderGenerationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Rent Application Id' Field validation Starts */
			if (bean.getEquip_rent_appl_id() == null || bean.getEquip_rent_appl_id().length() <= 0) {
				addFieldError("bean.equip_rent_appl_id","Rent Application Id is required.");
				found = true;
			}			
            /* 'Rent Application Id' Field validation Ends */				
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		  }
			
		if (found)
		{		
			String[] gridIds={"rentalOrderGent_grid_id"};
			String[] ebeanClassName={RentOrderDetailEBean.class.getName()};
			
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
	* Method Name:			validateRentalOrderGenerationDetailForAddEdit
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add and Edit Page of Detail of Equipment Details.  
	*
	********************************************************************/
	
	private Object validateRentalOrderGenerationDetailForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		if (actn != null)
		{
			rentOrderDetailEBean = ((RentalOrderGenerationAction) actn).getRentOrderDetailEBean();
		}

		if (rentOrderDetailEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			
			/* 'Equipment Type' Field validation Starts */
			if (rentOrderDetailEBean.getEquipTypeDesc() == null || rentOrderDetailEBean.getEquipTypeDesc().length() <= 0) {
				addFieldError("rentOrderDetailEBean.equipTypeDesc","Equipment Type is required.");
				found = true;
			}
            /* 'Equipment Type' Field validation Ends */	
			
			/* 'Equipment No' Field validation Starts */
			if (rentOrderDetailEBean.getEquip_no() == null || rentOrderDetailEBean.getEquip_no().length() <= 0) {
				addFieldError("rentOrderDetailEBean.equip_no","Equipment No is required.");
				found = true;
			}
            /* 'Equipment No' Field validation Ends */	
			
			/* 'Effective Start Date' Field validation Starts */
			if (rentOrderDetailEBean.getEffective_start_date() == null ) {
				addFieldError("rentOrderDetailEBean.effective_start_date_s","Effective Start Date is required.");
				found = true;
			}
            /* 'Effective Start Date' Field validation Ends */	
			
			/* 'Effective End Date' Field validation Starts */
			if (rentOrderDetailEBean.getEffective_end_date() == null ) {
				addFieldError("rentOrderDetailEBean.effective_end_date_s","Effective End Date is required.");
				found = true;
			}
            /* 'Effective End Date' Field validation Ends */	
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			
			
			
			/* Date Field validation Starts */
			
			if ((rentOrderDetailEBean.getEffective_start_date() != null ) && (rentOrderDetailEBean.getEffective_end_date() != null )) {
				if (rentOrderDetailEBean.getEffective_end_date().before(rentOrderDetailEBean.getEffective_start_date()) ){
					addFieldError("rentOrderDetailEBean.effective_start_date_s","Effective End Date should not be before Effective Start Date.");
					found = true;
			    }
			}
			
			if (rentOrderDetailEBean.getEffective_start_date() != null) {
				if (rentOrderDetailEBean.getEffective_start_date().before(new Date())){
					addFieldError("rentOrderDetailEBean.effective_start_date_s","Effective Start Date must be future date.");
					found = true;
			    }
			}
			
			if (rentOrderDetailEBean.getEffective_end_date() != null) {
				if (rentOrderDetailEBean.getEffective_end_date().before(new Date()) ){
					addFieldError("rentOrderDetailEBean.effective_end_date_s","Effective End Date must be future date.");
					found = true;
			    }
			}
			
			/* Date Field validation End */
				
		  }
		
				
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"rentalOrderGent_grid_id"};
			String[] ebeanClassName={RentOrderDetailEBean.class.getName()};
			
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
	* Date of Creation:		03-JULY-2012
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
//			ControllerUtil.setShowPageGridData(request,null,ret,RentOrderHeaderEBean.class.getName());
//		}		
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; // Forward name

	}	
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-JULY-2012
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
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((RentalOrderGenerationAction) actn).getBean();
		}
		
		// Equipment Detail Detail
		
		ArrayList rentOrderDetaillList = ControllerUtil.multiEntryCollectAll("rentalOrderGent_grid_id",request);// M.E. ************************
		bean.setRentOrderDetail(rentOrderDetaillList);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();	
		bean.setZone_id(zoneID);
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Rental Order Generation Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((RentalOrderGenerationAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		return show( request,
				 response, actn); // Forward name
	}	
	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-JULY-2012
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
		
		RentOrderHeaderEBean ret = (RentOrderHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		ArrayList rentOrderDetaillList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getRentOrderDetail().toArray(), RentOrderDetailEBean.class.getName());
		
		ret.setRentOrderDetail(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"rentalOrderGent_grid_id",rentOrderDetaillList,RentOrderDetailEBean.class.getName());
			((RentalOrderGenerationAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("rentalOrderGent_grid_id", request, rentOrderDetaillList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		03-JULY-2012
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
			bean = ((RentalOrderGenerationAction) actn).getBean();
		}
		
		String[] pkValArry = new String[1];
		pkValArry[0] = bean.getEquip_rent_order_no();
		
		RentOrderHeaderEBean oldBean = (RentOrderHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Indent Detail
		
		ArrayList rentOrderDetaillList = ControllerUtil.multiEntryCollectAll("rentalOrderGent_grid_id",request);// M.E. ************************
		bean.setRentOrderDetail(rentOrderDetaillList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Rental Order Generation Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
		
//	/*********************************************************************
//	*
//	* Method Name:			lookupEquipmentType
//	* Date of Creation:		03-JULY-2012
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
//	* Outputs:				java.lang.String
//	* Purpose:				To display the Equipment Type lookup table.
//	*
//	********************************************************************/
//	
//	public String lookupEquipmentType(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentTypeLookup();
//
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, EquipmentDetailsHeaderEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name
//	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupEquipmentDesc
	* Date of Creation:		04-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupEquipmentDesc(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}

		ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentDetailsLookup(pkValArry[0]);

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
	* Method Name:			lookupRentApplId
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Approved Equipment Rent Application lookup table.
	*
	********************************************************************/
	
	public String lookupRentApplId(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateRentApplIdLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, EquipmentRentApplicationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForRentalOrderGenerationOnAddPage
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Rental Order Generation Detail Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForRentalOrderGenerationOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onOkClickForRentalOrderGeneration(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForRentalOrderGenerationOnEditPage
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Rental Order Generation Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForRentalOrderGenerationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForRentalOrderGeneration(request,response,actn);
		return ret;		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForRentalOrderGeneration
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForRentalOrderGenerationOnAddPage() and onOkClickForRentalOrderGenerationOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForRentalOrderGeneration(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		rentOrderDetailEBean = ((RentalOrderGenerationAction) actn).getRentOrderDetailEBean();
		ControllerUtil.multiEntryAddEdit(actn,rentOrderDetailEBean,"rentalOrderGent_grid_id",request,
				RentOrderDetailEBean.class.getName(),null,null,null);// M.E.
		
		((RentalOrderGenerationAction) actn).setRentOrderDetailEBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForRentalOrderGenerationOnAddPage
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Add Page.
	*
	********************************************************************/
	
	public String onGridClickForRentalOrderGenerationOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onGridClickForRentalOrderGeneration(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForRentalOrderGenerationOnEditPage
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForRentalOrderGenerationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForRentalOrderGeneration(request,response,actn);
		
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForRentalOrderGeneration
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForRentalOrderGenerationOnAddPage() and onGridClickForRentalOrderGenerationOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	
	public String onGridClickForRentalOrderGeneration(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((RentalOrderGenerationAction)actn).getRentOrderDetailEBean(), "rentalOrderGent_grid_id", "bean", "rentOrderDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String equipRentOrderNo = ((RentalOrderGenerationAction)actn).getRentOrderDetailEBean().getEquip_rent_order_no();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = equipRentOrderNo;	
		
		if((equipRentOrderNo != null && equipRentOrderNo.length() > 0))
		 {
			RentOrderHeaderEBean ret = (RentOrderHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"rentalOrderGent_grid_id"};
		String[] ebeanClassName={RentOrderDetailEBean.class.getName()};
		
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
	* Method Name:			delete
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();			
		}		
		
	//	String[] pk = {pkValArry[0],pkValArry[1]};
		String[] pk = {pkValArry[0]};
		
//		if(pkValArry[1].equals("D"))
//		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Rental Order Generation Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Rental Order Generation");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
//		}
//		else
//		{
//			ArrayList al = new ArrayList();
//			al.add("Can't Delete Equipment Requisition Application...");
//			al.add("Application Status is not in Draft Mode");
//			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//		}
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForRentalOrderGeneration
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Equipment Requisition Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForRentalOrderGeneration(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, RentOrderDetailEBean.class, "rentalOrderGent_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "RentOrderDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Rental Order Generation Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Rental Order Generation Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		03-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String equip_rent_order_no= request.getParameter("equip_rent_order_no_rs");
		String equip_rent_appl_id= request.getParameter("equip_rent_appl_id_rs");
		String zone= request.getParameter("zoneDesc_rs");
						
		if(equip_rent_order_no == null)
		{
			equip_rent_order_no="";
		}
		
		if(equip_rent_appl_id == null)
		{
			equip_rent_appl_id="";
		}
		
		if(zone == null)
		{
			zone="";
		}		
				
		String[] obArry = {
				equip_rent_order_no,
				equip_rent_appl_id,				
				zone
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,RentOrderHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return "show"; // Forward name

	}
	

	public IRentOrderSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IRentOrderSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public RentOrderHeaderEBean getBean() {
		return bean;
	}

	public void setBean(RentOrderHeaderEBean bean) {
		this.bean = bean;
	}

	public RentOrderDetailEBean getRentOrderDetailEBean() {
		return rentOrderDetailEBean;
	}

	public void setRentOrderDetailEBean(RentOrderDetailEBean rentOrderDetailEBean) {
		this.rentOrderDetailEBean = rentOrderDetailEBean;
	}

	public ArrayList<CntCombo> getPvtGovtFlagDesc() {
		return pvtGovtFlagDesc;
	}

	public void setPvtGovtFlagDesc(ArrayList<CntCombo> pvtGovtFlagDesc) {
		this.pvtGovtFlagDesc = pvtGovtFlagDesc;
	}
	

	

	
}
