package controller.portOperation.transaction.rentalAreaOccupancy;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.master.vehicleTypeMaster.VSMUOMVWEBean;
import model.portOperation.transaction.allotmentOrderGeneration.AllotmentOrderGenerationEBean;
import model.portOperation.transaction.allotmentOrderGeneration.StorePositionVwEBean;
import model.portOperation.transaction.allotmentOrderGeneration.VSUOMVwEBean;
import model.portOperation.transaction.rentRequisition.LocMasterVwEBean;
import model.portOperation.transaction.rentRequisition.Party2VwEBean;
import model.portOperation.transaction.rentRequisition.RentRequisitionEBean;
import model.portOperation.transaction.rentRequisition.VSMCargoMst1VwEBean;
import model.portOperation.transaction.rentRequisition.VSMCargoType1VwEBean;
import model.portOperation.transaction.rentRequisition.VSMServices1VwEBean;
import model.portOperation.transaction.rentalAreaOccupancy.IRentalAreaOccupancySBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class RentalAreaOccupancyAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;
	
	IRentalAreaOccupancySBeanGeneric objLocalRemote = null;
	
	private RentRequisitionEBean bean;
	private AllotmentOrderGenerationEBean detailBean;
	
	private static final String EDIT_PAGE_NAME ="Port Operation.Transaction.Rental Area Occupancy.Edit";	
	private static final String SHOW_PAGE_NAME ="Port Operation.Transaction.Rental Area Occupancy.Show";
	private static final String VIEW_PAGE_NAME ="Port Operation.Transaction.Rental Area Occupancy.View";
	
	private ArrayList<CntCombo> dangerousCategoryTypeDesc;
	private ArrayList<CntCombo> freshAllotmentDesc;
	//private ArrayList<CntCombo> statusFlagDesc;

	public ArrayList<CntCombo> getDangerousCategoryTypeDesc() {
		return dangerousCategoryTypeDesc;
	}
	public void setDangerousCategoryTypeDesc(
			ArrayList<CntCombo> dangerousCategoryTypeDesc) {
		this.dangerousCategoryTypeDesc = dangerousCategoryTypeDesc;
	}
	public ArrayList<CntCombo> getFreshAllotmentDesc() {
		return freshAllotmentDesc;
	}
	public void setFreshAllotmentDesc(ArrayList<CntCombo> freshAllotmentDesc) {
		this.freshAllotmentDesc = freshAllotmentDesc;
	}
	
	/*public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}*/
	
	public RentRequisitionEBean getBean() {
		return bean;
	}
	public void setBean(RentRequisitionEBean bean) {
		this.bean = bean;
	}
	
	public AllotmentOrderGenerationEBean getDetailBean() {
		return detailBean;
	}
	public void setDetailBean(AllotmentOrderGenerationEBean detailBean) {
		this.detailBean = detailBean;
	}
			
	//Default Constructor
	public RentalAreaOccupancyAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
		
	public String populateDropDown() {
		
		dangerousCategoryTypeDesc = new ArrayList<CntCombo>();
		freshAllotmentDesc = new ArrayList<CntCombo>();
		//statusFlagDesc = new ArrayList<CntCombo>();
		
		dangerousCategoryTypeDesc.add(new CntCombo("Y", "Yes"));
		dangerousCategoryTypeDesc.add(new CntCombo("N", "No"));
		
		freshAllotmentDesc.add(new CntCombo("Y", "Yes"));
		freshAllotmentDesc.add(new CntCombo("N", "No"));
		
		
		/*statusFlagDesc.add(new CntCombo("S", "Submit"));  
		statusFlagDesc.add(new CntCombo("A", "Approved"));
		statusFlagDesc.add(new CntCombo("N", "Rejected"));
		statusFlagDesc.add(new CntCombo("T", "Return"));*/
		
		return null;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRentalAreaOccupancySBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RentalAreaOccupancySBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRentalAreaOccupancySBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		07-MAY-2012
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
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);		
		return "show"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			reportGenerate
	* Date of Creation:		17-DEC-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report page.
	*
	********************************************************************/
	
	public String reportGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String str = strPKs.split(",")[0];
		request.getSession().setAttribute("PARAM",str);
		return "report";
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		17-MAY-2012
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
		ControllerUtil.multiEntryClean(request);	// M.E. *************
		
		RentRequisitionEBean ret = (RentRequisitionEBean) objLocalRemote.getByPK(new String[] {pkValArry[0],pkValArry[1]});
		
		@SuppressWarnings("rawtypes")
		ArrayList allotmentOrderGenDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAllotOrderGenEBean().toArray(), AllotmentOrderGenerationEBean.class.getName());
		
		ret.setAllotOrderGenEBean(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"allotmentOrderGeneration_grid_id",allotmentOrderGenDtlList,AllotmentOrderGenerationEBean.class.getName());
			((RentalAreaOccupancyAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("allotmentOrderGeneration_grid_id", request, allotmentOrderGenDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		/* Open Edit Page in View Mode Only when		  
		 * Status Flag will be S -> Submit
		 * */
		
		/*if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}*/
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		if (actn != null)
		{
			bean = ((RentalAreaOccupancyAction) actn).getBean();
		}
		
		RentRequisitionEBean oldBean = (RentRequisitionEBean) objLocalRemote.getByPK(new String[] {bean.getRent_req_document_no(),bean.getRent_req_amend_no()});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Allotment Order Generation Detail
		
		@SuppressWarnings("rawtypes")
		ArrayList allotmentOrderGenDtlList = ControllerUtil.multiEntryCollectAll("allotmentOrderGeneration_grid_id",request);// M.E. ************************
		bean.setAllotOrderGenEBean(allotmentOrderGenDtlList);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Rental Area Occupancy Modified Successfully");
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
	* Method Name:			delete
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		03-july-2012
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
		/*if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}*/
		
		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForAllotmentOrderGenerationOnEditPage"))
		{
			return validateAllotmentOrderGenerationForAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page.  
	*
	********************************************************************/	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		boolean found = false,nan;
		if (actn != null)
		{
			bean = ((RentalAreaOccupancyAction) actn).getBean();
		}
		if (bean != null) {
			
			 /****************************************
			 * Mandatory Field Validation Starts  	 *
			 * ***************************************/ 
			
			 //'Allotment Order Date' Field validation Starts 
//			if (bean.getAllotment_order_date_s() == null || bean.getAllotment_order_date_s().length() <= 0) {
//				addFieldError("bean.allotment_order_date_s","Allotment Order Date is required.");
//				found = true;
//			}
			//'Allotment Order Date' Field validation Ends 
		}
			if (found)
			{		
				/*String[] gridIds={"allotmentOrderGeneration_grid_id"};
				String[] ebeanClassName={AllotmentOrderGenerationEBean.class.getName()};*/
				
				try {
					//ControllerUtil.multiEntryRefreshData(request,gridIds,ebeanClassName);	// M.E.
					//System.out.println(found);
					
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, "");	
				}
				
				else if(pageName.equals("edit"))
				{
				  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
				}
				
				return (Object) new Object[] {pageName,getFieldErrors() };
			} 
			else
			{
				return null;
			}	
		
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAllotmentOrderGenerationForAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Detail.  
	*
	********************************************************************/
	
	private Object validateAllotmentOrderGenerationForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			detailBean = ((RentalAreaOccupancyAction) actn).getDetailBean();
		}
		
		if (detailBean != null) {
			
			 /****************************************
			 * Mandatory Field Validation Starts  	 *
			 * ***************************************/ 
			
			 //'Position Id' Field validation Starts 
			if (detailBean.getPosition_id() == null || detailBean.getPosition_id().length() <= 0) {
				addFieldError("detailBean.position_id","Position Id is required");
				found = true;
			}
			 //'Position Id' Field validation Ends 
			//'Total Area' Field validation Starts
			/*if (detailBean.getTotal_area() == null || detailBean.getTotal_area().length() <= 0) {
				addFieldError("detailBean.total_area","Total Area is Required.");
				found = true;
			}*/
			//'Total Area' Field validation Ends
			//'UOM' Field validation Starts 
			if (detailBean.getUom() == null || detailBean.getUom().length() <= 0) {
				addFieldError("detailBean.uom","UOM is required.");
				found = true;
			}
			 //'UOM' Field validation Ends 
			//'Start Date' Field validation Starts
			if (detailBean.getStart_date_s() == null || detailBean.getStart_date_s().length() <= 0) {
				addFieldError("detailBean.start_date_s","Start Date is required.");
				found = true;
			}
			//'Start Date' Field validation End
			//'End Date' Field validation Starts
			if (detailBean.getEnd_date_s() == null || detailBean.getEnd_date_s().length() <= 0) {
				addFieldError("detailBean.end_date_s","End Date is required.");
				found = true;
			}
			//'End Date' Field validation End
			
			/*Date field Logical validation Starts */
			
			 //'Rent Start Date & Rent End Date' field validation starts 
			
			String s= ModelUtil.dateYYYYToString(new Date());			
						
			/*if(bean.getApplication_date().after(new Date())) {
			addFieldError("bean.application_date_s","Application Date should be before Current Date");
			found = true;
			}*/
			
			if (detailBean.getStart_date()!= null && detailBean.getEnd_date()!= null ){
				if(detailBean.getStart_date().after(detailBean.getEnd_date())) {
					addFieldError("detailBean.start_date_s","Start Date Should Be Before End Date");
					found = true;
				}
			}
			/*Date field Logical validation Ends */
			 /****************************************
			 * Mandatory Field Validation Ends 		 *
			 * **************************************/ 
			
			/****************************************
			 * Numeric Field Validation Ends 		 *
			 * **************************************/ 
			
			//Number Field Validation Starts
			 //'No Of Periods' Field validation Starts
			nan = false;
			/*if(bean.getNo_of_periods() != null && bean.getNo_of_periods().trim().length() >0) {
				try {
					Long var = Long.parseLong(bean.getNo_of_periods());
					if(var < 0)
					{
						addFieldError("bean.no_of_periods", "Please Enter positive value for No Of Periods");
						found = true;
					}
				}
				catch(Exception e) {
					addFieldError("bean.no_of_periods","Enter A Number");
					found = true;
				}
			}*/
			//'No Of Periods' Field validation Ends	
			
			//'Total Area' Field Validation Starts	
	        /*if( detailBean.getTotal_area() != null && detailBean.getTotal_area().trim().length() > 0  )
			{
	        	try {
					Long var = Long.parseLong(detailBean.getTotal_area());
					if(var < 0)
					{
						addFieldError("detailBean.total_area", "Please Enter positive value for Total Area");
						found = true;
					}
					else if(detailBean.getTotal_area().length() > 9)
					{
						addFieldError("detailBean.total_area", "Please Enter maximum 9 digits for Numeric value");
						found = true;
					}
	        	}
				catch(Exception e){	
		        try {
					Double expDouble = Double.parseDouble(detailBean.getTotal_area());
					if(expDouble < 0.0)
					{
						addFieldError("detailBean.total_area", "Please Enter positive value for Total Area");
						found = true;
					}
					else
					{
						String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
						CharSequence inputStr = detailBean.getTotal_area().toString();
				        //CharSequence inputStr = "write your input string that need to be validated";
				        Pattern pattern = Pattern.compile(rgString);
				        Matcher matcher = null;
				        matcher = pattern.matcher(inputStr);
			        
				        if (matcher.matches()) {
			            System.out.println("Matched");
				        } else {
			            System.out.println("Not Matched");
			            
			            addFieldError("detailBean.total_area","Please enter in \"xxxxxxxxx.xxxxx\" Format for Decimal value");
						found = true;				
			        	}
					}
					}catch(NumberFormatException ex)
					{
						addFieldError("detailBean.total_area", "Please Enter a Numeric value for Total Area");
						found = true;
					}
				}	
			}*/
			chkFldErrMsg = ValidateUtil.chkFld(detailBean.getTotal_area(),"Total Area","MPF#14,5");
			if (chkFldErrMsg != null) {
				addFieldError("detailBean.total_area",chkFldErrMsg);
				found = true;
			}
	         //'Quantity' Field validation ends 	  
	        
	        /****************************************
			 * Numeric Field Validation Starts 		 *
			 * **************************************/ 
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"allotmentOrderGeneration_grid_id"};
			String[] ebeanClassName={AllotmentOrderGenerationEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request,gridIds,ebeanClassName);	// M.E.
				System.out.println(found);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, "");	
			}
			
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			
			return (Object) new Object[] {pageName,getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAllotmentOrderGenerationOnEditPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Detail Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForAllotmentOrderGenerationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForAllotmentOrderGeneration(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForAllotmentOrderGeneration
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for OK Click In Grid.
	*
	********************************************************************/
	
	private String onOkClickForAllotmentOrderGeneration(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((RentalAreaOccupancyAction) actn).getDetailBean();
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"allotmentOrderGeneration_grid_id",request,
				AllotmentOrderGenerationEBean.class.getName(),null,null,null);// M.E.
		
		((RentalAreaOccupancyAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAllotmentOrderGenerationOnEditPage
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForAllotmentOrderGenerationOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForAllotmentOrderGeneration(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForAllotmentOrderGeneration
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForAllotmentOrderGeneration(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((RentalAreaOccupancyAction)actn).getDetailBean(), "allotmentOrderGeneration_grid_id", "bean", "detailBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String docNumber = ((RentalAreaOccupancyAction)actn).getDetailBean().getRent_req_document_no();
		String ammendmentNo = ((RentalAreaOccupancyAction)actn).getDetailBean().getRent_req_amend_no();
		
		String[] pkValArry = new String[2];
		pkValArry[0] = docNumber;
		pkValArry[1] = ammendmentNo;
		
		if((docNumber != null && docNumber.length() > 0) && (ammendmentNo != null && ammendmentNo.length() > 0))
		{
			RentRequisitionEBean ret = (RentRequisitionEBean) objLocalRemote.getByPK(new String[]{pkValArry[0],pkValArry[1]});
			
			/* Open Edit Page in View Mode Only when		  
			 * Status Flag will be S -> Submit
			 * */
			
			/*if(ret.getStatus_flag().equals("S"))
			{
				ControllerUtil.setPageName(request,VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}*/
		}
		
		String[] gridIds={"allotmentOrderGeneration_grid_id"};
		String[] ebeanClassName={AllotmentOrderGenerationEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForAllotmentOrderGeneration
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForAllotmentOrderGeneration(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, AllotmentOrderGenerationEBean.class, "allotmentOrderGeneration_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "AllotmentOrderGenerationEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Allotment Order Generation Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Allotment Order Generation");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String applicationNO= request.getParameter("application_no_rs");
		String applicationDate= request.getParameter("application_date_s_rs");
		String applicantName= request.getParameter("applicant_name_rs");
		String partyCode= request.getParameter("party_code");
		String rentStartDate= request.getParameter("rent_start_date_s_rs");
		String rentEndDate= request.getParameter("rent_end_date_s_rs");
		String noOfPeriods= request.getParameter("no_of_periods_rs");
		String statusFlag= request.getParameter("statusFlagDesc_rs");
		String routedTo = request.getParameter("routed_to_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(applicationNO == null)
		{
			applicationNO = "";
		}
		if(applicationDate == null)
		{
			applicationDate = "";
		}		
		if(applicantName == null)
		{
			applicantName = "";
		}
		if(partyCode == null)
		{
			partyCode = "";
		}
		if(rentStartDate == null)
		{
			rentStartDate = "";
		}
		if(rentEndDate == null)
		{
			rentEndDate = "";
		}		
		if(noOfPeriods == null)
		{
			noOfPeriods = "";
		}		
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		if(routedTo == null)
		{
			routedTo = "";
		}
		
		String[] obArry = {
				applicationNO,
				applicationDate,
				applicantName,
				partyCode,
				rentStartDate,
				rentEndDate,
				noOfPeriods,
				statusFlag,
				routedTo,			
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };	
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,RentRequisitionEBean.class.getName());
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	//Rent Requisition Look Up
	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
	
	public String lookUpParty(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpParty(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, Party2VwEBean.class.getName());
		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookUpService(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpService(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, VSMServices1VwEBean.class.getName());
			
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "lookup"; 				// Forward name
		
	}
		
	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
			
	public String lookUpCargoType(HttpServletRequest request,
					HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpCargoType(null);
				
			if (ret != null)
				try {
				ControllerUtil.setLookupResult(request, response, ret, VSMCargoType1VwEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
			return "lookup"; 				// Forward name
			
	}
			
				
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
				
	public String lookUpCargo(HttpServletRequest request,
						HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpCargo(null);
					
			if (ret != null)
				try {
				ControllerUtil.setLookupResult(request, response, ret, VSMCargoMst1VwEBean.class.getName());
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
				
	}
							

	/*********************************************************************
	*
	* Method Name:			lookUpLocMaster
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookUpLocMaster(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpLocMaster(null);
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, LocMasterVwEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
			
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUom
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookUpUom(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpUom(null);
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, VSMUOMVWEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
			
	}
	
	//Allotment Order Generation Look Up
	
	/*********************************************************************
	*
	* Method Name:			lookUpPosition
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookUpPosition(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpPosition(null);
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, StorePositionVwEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
			
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUom
	* Date of Creation:		03-july-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
		
	public String lookUpUomDetail(HttpServletRequest request,
							HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.lookUpUomDetail(null);
						
			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response, ret, VSUOMVwEBean.class.getName());
				
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "lookup"; 				// Forward name
			
	}

}
