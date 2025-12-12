package controller.equipment.transaction.actualRentInformation;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.equipment.transaction.rentalOrderGeneration.IRentOrderSBeanGeneric;
import model.equipment.transaction.rentalOrderGeneration.RentOrderDetailEBean;
import model.equipment.transaction.rentalOrderGeneration.RentOrderHeaderEBean;
import model.util.ModelUtil;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ActualRentInformationAction extends CommonActionHandler {


	private static final long serialVersionUID = 1L;
	IRentOrderSBeanGeneric objLocalRemote = null;
	private RentOrderHeaderEBean bean;
	private RentOrderDetailEBean rentOrderDetailEBean;	
	private final String EDIT_PAGE = "Equipment.transaction.Actual Rent Information.Edit";
	private final String SHOW_PAGE = "Equipment.transaction.Actual Rent Information.Show";
	

	public ActualRentInformationAction() {
		super();		
		objLocalRemote = getSBean();
		// populateDropDown();
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		05-JULY-2012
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
	* Date of Creation:		06-JULY-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}		
		
		if (vTask != null && vTask.equals("onOkClickForActualRentInformationOnEditPage"))
		{
			return validateActualRentInformationDetailForAddEdit(request, response, atn, "edit");
		}		
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		06-JULY-2012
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
			bean = ((ActualRentInformationAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Rent Application Id' Field validation Starts */
//			if (bean.getEquip_rent_appl_id() == null || bean.getEquip_rent_appl_id().length() <= 0) {
//				addFieldError("bean.equip_rent_appl_id","Rent Application Id is required.");
//				found = true;
//			}			
            /* 'Rent Application Id' Field validation Ends */				
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		  }
			
		if (found)
		{		
			String[] gridIds={"actualRenInfo_grid_id"};
			String[] ebeanClassName={RentOrderDetailEBean.class.getName()};
			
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
	* Method Name:			validateActualRentInformationDetailForAddEdit
	* Date of Creation:		06-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add and Edit Page of Detail of Equipment Details.  
	*
	********************************************************************/
	
	private Object validateActualRentInformationDetailForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		
		if (actn != null)
		{
			rentOrderDetailEBean = ((ActualRentInformationAction) actn).getRentOrderDetailEBean();
		}

		if (rentOrderDetailEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */	
			
			/* 'Equipment Type' Field validation Starts */
			if (rentOrderDetailEBean.getEquipTypeDesc() == null || rentOrderDetailEBean.getEquipTypeDesc().length() <= 0) {
				addFieldError("rentOrderDetailEBean.equipTypeDesc","Addition of New Detail Record Not Permitted");
				found = true;
			}
            /* 'Equipment Type' Field validation Ends */
			
			/* 'Actual Store Out Date' Field validation Starts */
			if (!rentOrderDetailEBean.getEquipTypeDesc().isEmpty() && rentOrderDetailEBean.getActual_start_date() == null ) {
				addFieldError("rentOrderDetailEBean.actual_start_date_s","Actual Store Out Date is required.");
				found = true;
			}
            /* 'Actual Store Out Date' Field validation Ends */			
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			
			
			
			/* Date Field validation Starts */
			
			if ((rentOrderDetailEBean.getActual_start_date() != null ) && (rentOrderDetailEBean.getActual_end_date() != null )) {
				if (rentOrderDetailEBean.getActual_end_date().before(rentOrderDetailEBean.getActual_start_date()) ){
					addFieldError("rentOrderDetailEBean.actual_end_date_s","Actual Store In Date should not be before Actual Store Out Date.");
					found = true;
			    }
			}
			
			/* Date Field validation End */
				
		  }
		
				
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"actualRenInfo_grid_id"};
			String[] ebeanClassName={RentOrderDetailEBean.class.getName()};
			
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
	* Date of Creation:		05-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; 
	}			
	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		05-JULY-2012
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
			
			ControllerUtil.setShowPageGridData(request,"actualRenInfo_grid_id",rentOrderDetaillList,RentOrderDetailEBean.class.getName());
			((ActualRentInformationAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("actualRenInfo_grid_id", request, rentOrderDetaillList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE);		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		06-JULY-2012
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
			bean = ((ActualRentInformationAction) actn).getBean();
		}
		
		String[] pkValArry = new String[1];
		pkValArry[0] = bean.getEquip_rent_order_no();
		
		RentOrderHeaderEBean oldBean = (RentOrderHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Indent Detail
		
		ArrayList rentOrderDetaillList = ControllerUtil.multiEntryCollectAll("actualRenInfo_grid_id",request);// M.E. ************************
		bean.setRentOrderDetail(rentOrderDetaillList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Actual Rent Information Modified Successfully");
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
	* Method Name:			onOkClickForActualRentInformationOnEditPage
	* Date of Creation:		05-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Rental Order Generation Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForActualRentInformationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForActualRentInformation(request,response,actn);
		return ret;		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForActualRentInformation
	* Date of Creation:		05-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForRentalOrderGenerationOnAddPage() and onOkClickForRentalOrderGenerationOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForActualRentInformation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		rentOrderDetailEBean = ((ActualRentInformationAction) actn).getRentOrderDetailEBean();
		ControllerUtil.multiEntryAddEdit(actn,rentOrderDetailEBean,"actualRenInfo_grid_id",request,
				RentOrderDetailEBean.class.getName(),null,null,null);// M.E.
		
		((ActualRentInformationAction) actn).setRentOrderDetailEBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
		
	/*********************************************************************
	*
	* Method Name:			onGridClickForActualRentInformationOnEditPage
	* Date of Creation:		05-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForActualRentInformationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onGridClickForActualRentInformation(request,response,actn);
		
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForActualRentInformation
	* Date of Creation:		05-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a method for onGridClickForActualRentInformationOnEditPage() method for Edit page respectively.
	*
	********************************************************************/
	
	
	public String onGridClickForActualRentInformation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((ActualRentInformationAction)actn).getRentOrderDetailEBean(), "actualRenInfo_grid_id", "bean", "rentOrderDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String equipRentOrderNo = ((ActualRentInformationAction)actn).getRentOrderDetailEBean().getEquip_rent_order_no();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = equipRentOrderNo;	
		
		if((equipRentOrderNo != null && equipRentOrderNo.length() > 0))
		 {
			RentOrderHeaderEBean ret = (RentOrderHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"actualRenInfo_grid_id"};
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
	* Method Name:			filteredShow
	* Date of Creation:		05-JULY-2012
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

	
}
