package controller.equipment.transaction.equipmentHireCharges;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.equipment.transaction.equipmentHireCharges.EquipmentHireAssessmentDetailEBean;
import model.equipment.transaction.equipmentHireCharges.EquipmentHireAssessmentHeaderEBean;
import model.equipment.transaction.equipmentHireCharges.IEquipmentHireAssessmentSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class EquipmentHireChargesAction extends CommonActionHandler {


	private static final long serialVersionUID = 1L;
	IEquipmentHireAssessmentSBeanGeneric objLocalRemote = null;
	private EquipmentHireAssessmentHeaderEBean bean;
	private EquipmentHireAssessmentDetailEBean hireAssessmentDetailEBean;
	private ArrayList<CntCombo> equipVehicleFlagDesc;     
	private ArrayList<CntCombo> impExpTransFlagDesc;  
	private ArrayList<CntCombo> foreignCostalFlagDesc;  
	private ArrayList<CntCombo> outsidePortFlagFlagDesc;  
	private final String SHOW_PAGE = "Equipment.Transaction.Equipment Hire Charges.Show";
	private final String ADD_PAGE = "Equipment.Transaction.Equipment Hire Charges.Add";
	private final String EDIT_PAGE = "Equipment.Transaction.Equipment Hire Charges.Edit";
	
	/* Achintya Start - 28092012; for EDI */
	private ArrayList<CntCombo> paymentModeDesc;
	/* Achintya End - 28092012; */
	
	/* Achintya Start - 18102012; for View Page */
	private final String VIEW_PAGE = "Equipment.Transaction.Equipment Hire Charges.View";
	/* Achintya Start - 18102012; for View Page */	
	
	public EquipmentHireChargesAction() {
		super();		
		objLocalRemote = getSBean();
		populateDropDown();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateDropDown() {
		equipVehicleFlagDesc = new ArrayList<CntCombo>();
		equipVehicleFlagDesc.add(new CntCombo("E", "Equipment"));
	//	equipVehicleFlagDesc.add(new CntCombo("V", "Vehicle"));
		
		impExpTransFlagDesc = new ArrayList<CntCombo>();
		impExpTransFlagDesc.add(new CntCombo("I", "Import"));
		impExpTransFlagDesc.add(new CntCombo("E", "Export"));
		impExpTransFlagDesc.add(new CntCombo("T", "Transhipment"));
		
		foreignCostalFlagDesc = new ArrayList<CntCombo>();
		foreignCostalFlagDesc.add(new CntCombo("F", "Foreign"));
		foreignCostalFlagDesc.add(new CntCombo("C", "Costal"));
		
		outsidePortFlagFlagDesc = new ArrayList<CntCombo>();		
		outsidePortFlagFlagDesc.add(new CntCombo("N", "No"));
		outsidePortFlagFlagDesc.add(new CntCombo("Y", "Yes"));
				
		/* Achintya Start - 28092012; for EDI */
				
		paymentModeDesc = new ArrayList<CntCombo>();
	//	paymentModeDesc.add(new CntCombo("P", "PCS"));
		paymentModeDesc.add(new CntCombo("E", "EDI"));
	//	paymentModeDesc.add(new CntCombo("S", "Counter"));
		
		/* Achintya End - 28092012 */
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.application.equipmentRequisition.IResourceRequisitionSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IEquipmentHireAssessmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("EquipmentHireAssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEquipmentHireAssessmentSBeanGeneric) obj;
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
	* Date of Creation:		20-JULY-2012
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
		
		if (vTask != null && vTask.equals("onOkClickForEquipmentHireChargesDetailOnAddPage")) 
		{
			return validateEquipmentHireChargesForAddEdit(request, response, atn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
			return validateAddEdit(request, response, atn, "edit");
		}		
		
		if (vTask != null && vTask.equals("onOkClickForEquipmentHireChargeDetailOnEditPage"))
		{
			return validateEquipmentHireChargesForAddEdit(request, response, atn, "edit");
		}		
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		23-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Equipment Hire Charges.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean notInRange = false;
		boolean nan = false;
		String bankStatus = "Y";
		
		if (actn != null)
		{
			bean = ((EquipmentHireChargesAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */			
			
			/* 'Resource Indent Id' Field validation Starts */
			if (bean.getResource_indent_id() == null || bean.getResource_indent_id().length() <= 0) {
				addFieldError("bean.resource_indent_id","Resource Indent Id is required.");
				found = true;
			}			
            /* 'Resource Indent Id' Field validation Ends */	
			
			/* 'Grand Amount' Field validation Starts */
			if (bean.getGrand_amt() == null || bean.getGrand_amt().length() <= 0) {
				addFieldError("bean.grand_amt","Grand Amount is required.");
				found = true;
			}			
            /* 'Grand Amount' Field validation Ends */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			/* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
			
			
			/* 'Grand amount' Field validation Starts */
			if( bean.getGrand_amt().isEmpty() == false || bean.getGrand_amt().length() > 0)				
			{
				try
				{				
					/* This field can take (12,2) and +ve */
					if(Double.parseDouble(bean.getGrand_amt()) > 999999999.99 || Double.parseDouble(bean.getGrand_amt()) < 0)
					{
						notInRange = true;
					}
				}
				catch(Exception ne)
				{
					nan = true;
				}			
				if (nan || notInRange) {
					addFieldError("bean.grand_amt","Grand amount should be between 0 to 999999999.99");
					found = true;
				}
			}	
		/* 'Grand amount' Field validation Ends */	
			
			/* 'Agent Bank Information Checking'  validation Starts */	
	try {	
			if( bean.getAgent_cd().isEmpty() == false || bean.getAgent_cd().length() > 0)		
			{
			  bankStatus = objLocalRemote.getAccountCheck(bean.getAgent_cd(),bean.getAgent_category());
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
			/* 'Agent Bank Information Checking'  validation Ends */	
			
			
			/* ***********************************
			 * Decimal Field Validation Starts 
			 * *********************************** */
			
		  }
			
		if (found)
		{		
			String[] gridIds={"equipmentHireCharges_grid_id"};
			String[] ebeanClassName={EquipmentHireAssessmentDetailEBean.class.getName()};
			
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
		} else if (!bankStatus.equals("Y")){
			
			String[] gridIds={"equipmentHireCharges_grid_id"};
			String[] ebeanClassName={EquipmentHireAssessmentDetailEBean.class.getName()};
			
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
			
			try {
				
				ControllerUtil.setPageErrorMessage(request, "Error:Can Not Save Equipment Hire Charges Due to Non-Availability of Agent Bank Information");
				
//				ArrayList al = new ArrayList();
//				al.add("Can Not Save Equipment Hire Charges Due to Non-Availability of Agent Bank Information");
//				
//				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
				
				ControllerUtil.setActiveTag(request, "1");
				return (Object) new Object[] { pageName, getFieldErrors() };		
			
		}else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			validateEquipmentHireChargesForAddEdit
	* Date of Creation:		23-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add and Edit Page of Detail of Equipment Details.  
	*
	********************************************************************/
	
	private Object validateEquipmentHireChargesForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false,nan;
		boolean notInRange = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			hireAssessmentDetailEBean = ((EquipmentHireChargesAction) actn).getHireAssessmentDetailEBean();
		}

		if (hireAssessmentDetailEBean != null) {
			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */
			
			/* 'Equipment Type' Field validation Starts */
			if (hireAssessmentDetailEBean.getEquipTypeDesc() == null || hireAssessmentDetailEBean.getEquipTypeDesc().length() <= 0) {
				addFieldError("hireAssessmentDetailEBean.equipTypeDesc","Equipment Type is required.");
				found = true;
			}
            /* 'Equipment Type' Field validation Ends */
			
			/* 'Amount' Field validation Starts */
			if (hireAssessmentDetailEBean.getAmt() == null || hireAssessmentDetailEBean.getAmt().length() <= 0) {
				addFieldError("hireAssessmentDetailEBean.amt","Amount is required.");
				found = true;
			}
            /* 'Amount' Field validation Ends */
			
			/** below validation is added on 14.05.2014,as discussed with nirmalendu da **/
			if(hireAssessmentDetailEBean.getTonnes_per_hoist()!=null&&hireAssessmentDetailEBean.getTonnes_per_hoist().length()>0){
				chkFldErrMsg = ValidateUtil.chkFld(hireAssessmentDetailEBean.getNo_of_hoist(),"No. of Hoist","M");
				if (chkFldErrMsg != null) {				
					addFieldError("hireAssessmentDetailEBean.no_of_hoist",chkFldErrMsg);
					found = true;
				}
				
				chkFldErrMsg = ValidateUtil.chkFld(hireAssessmentDetailEBean.getPackages(),"Packages","M");
				if (chkFldErrMsg != null) {				
					addFieldError("hireAssessmentDetailEBean.packages",chkFldErrMsg);
					found = true; 
				}
			}
			/** End of validation **/
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			
			
//			/* ***********************************
//			 * Numeric Field Validation Starts 
//			 * *********************************** */
//			
//			nan = false; // Re-initialized flag variables to false.
//			
//			
//			/* 'No. of Hoist' Field validation Starts */
//			if( hireAssessmentDetailEBean.getNo_of_hoist().isEmpty() == false || hireAssessmentDetailEBean.getNo_of_hoist().length() > 0)
//			{
//				/* If 'No. of Hoist' is not an empty Field... */
//				try
//				{					
//					int noOfHoist = Integer.parseInt(hireAssessmentDetailEBean.getNo_of_hoist());
//					if(noOfHoist <= 0)
//					{
//						addFieldError("hireAssessmentDetailEBean.no_of_hoist", "Please Enter a positive 'No. of Hoist'");
//						found = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(nan)
//				{
//					addFieldError("hireAssessmentDetailEBean.no_of_hoist","No. of Hoist should be numeric.");
//					found = true;			
//				}
//			}// End Of If Block.
//			/* 'No. of Hoist' Field validation Ends */				
//			
//			
//			/* 'Packages' Field validation Starts */
//			if( hireAssessmentDetailEBean.getPackages().isEmpty() == false || hireAssessmentDetailEBean.getPackages().length() > 0)
//			{
//				/* If 'Packages' is not an empty Field... */
//				try
//				{					
//					int packages = Integer.parseInt(hireAssessmentDetailEBean.getPackages());
//					if(packages <= 0)
//					{
//						addFieldError("hireAssessmentDetailEBean.packages", "Please Enter a positive 'Packages'");
//						found = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(nan)
//				{
//					addFieldError("hireAssessmentDetailEBean.packages","Packages should be numeric.");
//					found = true;			
//				}
//			}// End Of If Block.
//			/* 'Packages' Field validation Ends */
//			
//			/* 'No. of Hours' Field validation Starts */
//			if( hireAssessmentDetailEBean.getNo_of_hours().isEmpty() == false || hireAssessmentDetailEBean.getNo_of_hours().length() > 0)
//			{
//				/* If 'No. of Hours' is not an empty Field... */
//				try
//				{					
//					int noOfHours = Integer.parseInt(hireAssessmentDetailEBean.getNo_of_hours());
//					if(noOfHours <= 0)
//					{
//						addFieldError("hireAssessmentDetailEBean.no_of_hours", "Please Enter a positive 'No. of Hours'");
//						found = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(nan)
//				{
//					addFieldError("hireAssessmentDetailEBean.no_of_hours","No. of Hours should be numeric.");
//					found = true;			
//				}
//			}// End Of If Block.
//			/* 'No. of Hours' Field validation Ends */
//			
//			
//			/* 'No. of Shift' Field validation Starts */
//			if( hireAssessmentDetailEBean.getNo_of_shift().isEmpty() == false || hireAssessmentDetailEBean.getNo_of_shift().length() > 0)
//			{
//				/* If 'No. of Shift' is not an empty Field... */
//				try
//				{					
//					int noOfShift = Integer.parseInt(hireAssessmentDetailEBean.getNo_of_shift());
//					if(noOfShift <= 0)
//					{
//						addFieldError("hireAssessmentDetailEBean.no_of_shift", "Please Enter a positive 'No. of Shift'");
//						found = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(nan)
//				{
//					addFieldError("hireAssessmentDetailEBean.no_of_shift","No. of Shift should be numeric.");
//					found = true;			
//				}
//			}// End Of If Block.
//			/* 'No. of Shift' Field validation Ends */
//			
//			/* ***********************************
//			 * Numeric Field Validation Ends 
//			 * *********************************** */	
//			
//			/* ***********************************
//			 * Decimal Field Validation Starts 
//			 * *********************************** */
//			
//			
//				/* 'Per Penalty' Field validation Starts */
//			if( hireAssessmentDetailEBean.getPer_penalty().isEmpty() == false || hireAssessmentDetailEBean.getPer_penalty().length() > 0)
//			{
//				try
//				{				
//					/* This field can take (5,2) and +ve */
//					if(Double.parseDouble(hireAssessmentDetailEBean.getPer_penalty()) > 99.99 || Double.parseDouble(hireAssessmentDetailEBean.getPer_penalty()) < 0)
//					{
//						notInRange = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}			
//				if (nan || notInRange) {
//					addFieldError("hireAssessmentDetailEBean.per_penalty","Per Penalty should be between 0 to 99.99");
//					found = true;
//				}
//			}
//		/* 'Per Penalty' Field validation Ends */	
//			
//			
//			
//			/* 'Penalty Amount' Field validation Starts */
//			if( hireAssessmentDetailEBean.getPenalty_amt().isEmpty() == false || hireAssessmentDetailEBean.getPenalty_amt().length() > 0)
//			{
//				try
//				{				
//					/* This field can take (10,2) and +ve */
//					if(Double.parseDouble(hireAssessmentDetailEBean.getPenalty_amt()) > 9999999.99 || Double.parseDouble(hireAssessmentDetailEBean.getPenalty_amt()) < 0)
//					{
//						notInRange = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}			
//				if (nan || notInRange) {
//					addFieldError("hireAssessmentDetailEBean.penalty_amt","Penalty Amount should be between 0 to 9999999.99");
//					found = true;
//				}
//			}
//			/* 'Penalty Amount' Field validation Ends */
//			
//			
//			/* 'Amount' Field validation Starts */
//			if( hireAssessmentDetailEBean.getAmt().isEmpty() == false || hireAssessmentDetailEBean.getAmt().length() > 0)
//			{
//				try
//				{				
//					/* This field can take (10,2) and +ve */
//					if(Double.parseDouble(hireAssessmentDetailEBean.getAmt()) > 999999999.99 || Double.parseDouble(hireAssessmentDetailEBean.getAmt()) < 0)
//					{
//						notInRange = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}			
//				if (nan || notInRange) {
//					addFieldError("hireAssessmentDetailEBean.amt","Amount should be between 0 to 999999999.99");
//					found = true;
//				}
//			}
//			/* 'Amount' Field validation Ends */
//			
//			/* ***********************************
//			 * Decimal Field Validation Ends 
//			 * *********************************** */
				
		  }
		
				
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"equipmentRequisition_grid_id"};
			String[] ebeanClassName={ResourceIndentEquipmentDetailEBean.class.getName()};
			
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
	* Date of Creation:		20-JULY-2012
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
//			ControllerUtil.setShowPageGridData(request,null,ret,ResourceIndentHeaderEBean.class.getName());
//		}
		ControllerUtil.setPageName(request, SHOW_PAGE);		
		return "show"; // Forward name

	}	
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		11-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		request.getSession().setAttribute("PARAM", strPKs);
		return "bill";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		20-JULY-2012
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
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((EquipmentHireChargesAction) actn).getBean();
		}
		
		// Equipment Detail Detail
		
		ArrayList hireAssessmentDetaillList = ControllerUtil.multiEntryCollectAll("equipmentHireCharges_grid_id",request);// M.E. ************************
		bean.setHireAssessmentDetail(hireAssessmentDetaillList);
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		bean.setResource_indent_date(new Date());
		bean.setZone_id(zoneID);	
		bean.setAuthorized_by(user);
		
		ControllerUtil.setAuditInfo(request, bean);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{				
			ControllerUtil.setPageSuccessMessage(request,"Equipment Hire Charges (<font color=blue><b> CFS No. : "+((String[])ret)[1]+"</b></font>) Added Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);	
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((EquipmentHireChargesAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE);
		return show( request,
				 response, actn); // Forward name
	}	
	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		20-JULY-2012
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
		
		EquipmentHireAssessmentHeaderEBean ret = (EquipmentHireAssessmentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		ArrayList hireAssessmentDetaillList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getHireAssessmentDetail().toArray(), EquipmentHireAssessmentDetailEBean.class.getName());
		
		ret.setHireAssessmentDetail(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"equipmentHireCharges_grid_id",hireAssessmentDetaillList,EquipmentHireAssessmentDetailEBean.class.getName());
			((EquipmentHireChargesAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("equipmentHireCharges_grid_id", request, hireAssessmentDetaillList,actn);// M.E. ************************
		
//		ControllerUtil.setPageName(request, EDIT_PAGE);	
		
		/* Achintya Start - 18102012; for View Page */		
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE);	
		/* Achintya End - 18102012; for View Page */	
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-JULY-2012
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
			bean = ((EquipmentHireChargesAction) actn).getBean();
		}
		
		String[] pkValArry = new String[1];
		pkValArry[0] = bean.getEq_hire_assm_id();
		
		EquipmentHireAssessmentHeaderEBean oldBean = (EquipmentHireAssessmentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Resource Indent Detail
		
		ArrayList hireAssessmentDetaillList = ControllerUtil.multiEntryCollectAll("equipmentHireCharges_grid_id",request);// M.E. ************************
		bean.setHireAssessmentDetail(hireAssessmentDetaillList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Equipment Hire Charges Modified Successfully");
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
	* Method Name:			lookupVCN
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the VCN lookup table.
	*
	********************************************************************/
	
	public String lookupResourceIndent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateResourceIndentLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ResourceIndentHeaderEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	public String lookupAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateAgentLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEquipmentType
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Equipment Type lookup table.
	*
	********************************************************************/
	
	public String lookupEquipmentType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String paramLists = (String) request.getParameter("paramLists");
		StringTokenizer stPkValues = new StringTokenizer(paramLists, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		String selectedEqType = "'xxxx'";
		
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		ArrayList hireAssessmentDetaillList = ControllerUtil.multiEntryCollectAll("equipmentHireCharges_grid_id",request);
		
		for(int srl = 0;hireAssessmentDetaillList != null && srl < hireAssessmentDetaillList.size();srl++)
		{
			EquipmentHireAssessmentDetailEBean hireAssessmentDetailEBean = (EquipmentHireAssessmentDetailEBean)hireAssessmentDetaillList.get(srl);	
			
			if(srl == 0)
			{
			 selectedEqType = "'" + hireAssessmentDetailEBean.getEquip_type_cd() + "'";
			}else{
			 selectedEqType = selectedEqType + "," + "'" + hireAssessmentDetailEBean.getEquip_type_cd()+ "'";
			}
		}

		ArrayList ret = (ArrayList) objLocalRemote.populateEquipmentTypeLookup(pkValArry[0],selectedEqType,pkValArry[1]);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ResourceIndentEquipmentDetailEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentHireChargesDetailOnAddPage
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForEquipmentHireChargesDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onOkClickForEquipmentHireChargesDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentHireChargeDetailOnEditPage
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForEquipmentHireChargeDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE);
		String ret = onOkClickForEquipmentHireChargesDetail(request,response,actn);
		return ret;		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForEquipmentHireChargesDetail
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForEquipmentHireChargesDetailOnAddPage() and onOkClickForEquipmentHireChargeDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForEquipmentHireChargesDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		float grandAmount = 0;
		DecimalFormat df = new DecimalFormat("########0.00"); 
		hireAssessmentDetailEBean = ((EquipmentHireChargesAction) actn).getHireAssessmentDetailEBean();
		ControllerUtil.multiEntryAddEdit(actn,hireAssessmentDetailEBean,"equipmentHireCharges_grid_id",request,
				EquipmentHireAssessmentDetailEBean.class.getName(),null,null,null);// M.E.
		
		((EquipmentHireChargesAction) actn).setHireAssessmentDetailEBean(null);
		
        ArrayList hireAssessmentDetaillList = ControllerUtil.multiEntryCollectAll("equipmentHireCharges_grid_id",request);
		
		for(int srl = 0;hireAssessmentDetaillList != null && srl < hireAssessmentDetaillList.size();srl++)
		{
			EquipmentHireAssessmentDetailEBean hireAssessmentDetailEBean = (EquipmentHireAssessmentDetailEBean)hireAssessmentDetaillList.get(srl);	
			
			grandAmount = grandAmount + Float.parseFloat(hireAssessmentDetailEBean.getTotal_amt());			
		}
		
		
		bean.setGrand_amt(df.format(grandAmount));
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentHireChargeOnAddPage
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Add Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentHireChargeOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE);
		String ret = onGridClickForEquipmentHireCharge(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentHireChargeOnEditPage
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Equipment Tab of Edit Page.
	*
	********************************************************************/
	
	public String onGridClickForEquipmentHireChargeOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
//		ControllerUtil.setPageName(request, EDIT_PAGE);
		
		/* Achintya Start - 18102012; for View Page */		
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE);	
		/* Achintya End - 18102012; for View Page */	
		
		String ret = onGridClickForEquipmentHireCharge(request,response,actn);
		
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForEquipmentHireCharge
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onGridClickForEquipmentHireChargeOnAddPage() and onGridClickForEquipmentHireChargeOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	
	public String onGridClickForEquipmentHireCharge(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((EquipmentHireChargesAction)actn).getHireAssessmentDetailEBean(), "equipmentHireCharges_grid_id", "bean", "hireAssessmentDetailEBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		String eqHireAssmId = ((EquipmentHireChargesAction)actn).getHireAssessmentDetailEBean().getEq_hire_assm_id();
			
		String[] pkValArry = new String[1];
		pkValArry[0] = eqHireAssmId;	
		
		if((eqHireAssmId != null && eqHireAssmId.length() > 0))
		 {
			EquipmentHireAssessmentHeaderEBean ret = (EquipmentHireAssessmentHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);
		 }
		
		String[] gridIds={"equipmentHireCharges_grid_id"};
		String[] ebeanClassName={EquipmentHireAssessmentDetailEBean.class.getName()};
		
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
	* Date of Creation:		20-JULY-2012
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
		
		
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				ArrayList al = new ArrayList();
				al.add("Equipment Hire Charges Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Equipment Hire Charges");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForEquipmentHireCharge
	* Date of Creation:		20-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Equipment Requisition Detail Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForEquipmentHireCharge(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ResourceIndentEquipmentDetailEBean.class, "equipmentHireCharges_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "EquipmentHireAssessmentDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Equipment Hire Charges Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Equipment Hire Charges Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		23-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String eq_hire_assm_id= request.getParameter("eq_hire_assm_id_rs");
		String resource_indent_id= request.getParameter("resource_indent_id_rs");		
		String vesselName= request.getParameter("vessel_name_rs");		
		String agentName= request.getParameter("agentName_rs");
		
		/* Achintya Start - 25102012
		 * Reason: CFS No is not in Show Page Grid, as instructed by Subhajit Da (Subhajit Saha) */
//		String cfs_no= request.getParameter("cfs_no_rs");		
		/* Achintya End - 25102012 */
		
		String grand_amt= request.getParameter("grand_amt_rs");
		String cfs_date= request.getParameter("cfs_date_s_rs");
		String vessel_no= request.getParameter("vessel_no_rs");
		
		//SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		//String userId = sesInfo.getUserInfo().getUser_id();
		
		if(eq_hire_assm_id == null)
		{
			eq_hire_assm_id="";
		}
		
		if(resource_indent_id == null)
		{
			resource_indent_id="";
		}		
		
		if(vesselName == null)
		{
			vesselName="";
		}
		
		if(agentName == null)
		{
			agentName="";
		}
		
		/* Achintya Start - 25102012
		 * Reason: CFS No is not in Show Page Grid, as instructed by Subhajit Da (Subhajit Saha) */
//		if(cfs_no == null)
//		{
//			cfs_no="";
//		}
		/* Achintya End - 25102012 */
		
		if(grand_amt == null)
		{
			grand_amt="";
		}
		
		if(cfs_date == null)
		{
			cfs_date="";
		}
		
		if(vessel_no == null)
		{
			vessel_no="";
		}
		
		String[] obArry = {
				resource_indent_id,
				eq_hire_assm_id,			
				vesselName,
				agentName,
				
				/* Achintya Start - 25102012
				 * Reason: CFS No is not in Show Page Grid, as instructed by Subhajit Da (Subhajit Saha) */
//				cfs_no,
				/* Achintya End - 25102012 */
				grand_amt,
				cfs_date,
				vessel_no
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,EquipmentHireAssessmentHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);	
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			ajaxCall
	* Date of Creation:		25-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Get records through ajax call
	*
	********************************************************************/
	
	public Object ajaxCall(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		// your code should goes here
		String equip_type_cd=request.getParameter("equip_type_cd");
		String tonnes_per_hoist=request.getParameter("tonnes_per_hoist");
		String total_tonnes=request.getParameter("total_tonnes");
		String no_of_hoist=request.getParameter("no_of_hoist");
		String packages=request.getParameter("packages");
		String foreign_costal=request.getParameter("foreign_costal");
		String no_of_hours=request.getParameter("no_of_hours");
		String no_of_shift=request.getParameter("no_of_shift");
		String no_of_equip_req=request.getParameter("no_of_equip_req");
		String rate_cd=request.getParameter("rate_cd");
	//	String per_penalty=request.getParameter("per_penalty");
	//	String penalty_amt=request.getParameter("penalty_amt");		
		String resource_indent_id=request.getParameter("resource_indent_id");
		String outside_port_Flag=request.getParameter("outside_port_Flag");
		String start_time_s=request.getParameter("start_time_s");
		
		int penPeriod = 0;
		float penaltyAmt = 0;
		double penaltyAmountGST = 0;
		
		DecimalFormat df = new DecimalFormat("########0.00"); 
		
		
		float amount = 0;
		if((!equip_type_cd.equals("") && !tonnes_per_hoist.equals("") && !total_tonnes.equals("") && !no_of_hoist.equals("") && !packages.equals("") ) || (!no_of_hours.equals("")) || (!no_of_shift.equals("")))
		{ 
		 amount = (Float) objLocalRemote.populateAssmAmount(equip_type_cd,tonnes_per_hoist,total_tonnes,no_of_hoist,packages,foreign_costal,no_of_shift,no_of_hours,no_of_equip_req,rate_cd);
		 
		 if(outside_port_Flag.equals("Y") && !no_of_hours.equals(""))
		 {
			 amount = amount + (amount *  Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.ass.outsidePort"))/100);
		 }
		 amount = (float) Math.ceil(amount);
		}
		
	//	penPeriod =  (Integer) objLocalRemote.getPenaltyPer(resource_indent_id);
		if(start_time_s != null && start_time_s.length()>0)
		{
		  penPeriod =  (Integer) objLocalRemote.getPenaltyPer(start_time_s);
		  
		  if(penPeriod < 0)
		  {
			  penPeriod = 0; 
		  }
		}
	//	String serviceTaxPercent = ModelUtil.getSystemParamValue("eq.ass.servicetax");
		
		//float serviceTax = (amount * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.ass.servicetax")))/100;
		
		float serviceTax = Math.round((amount * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.ass.onlyservicetax")))/100);
		
		float eduCessTax = Math.round(serviceTax * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.ass.edu_cess_on_st"))/100);
				
		float higherEduCessTax	= Math.round(serviceTax * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.ass.higher_edu_cess_on_st"))/100);
		
		serviceTax = serviceTax + eduCessTax + higherEduCessTax;
		
		// Commented by SUMOY on 09.07.2014	as instructed
		// float tds = Math.round(((amount +  serviceTax ) * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.tdsVal")))/100);
		
		// Added By Sumoy
		
		float tds = Math.round(((amount) * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.tdsVal")))/100);
		
		if(penPeriod !=0)
		{
		// penaltyAmt = (((amount +  serviceTax ) * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.penalty.percentage")))/100)*penPeriod/365;
		 Float gnPenaltyRate = (Float) objLocalRemote.getGenPenaltyRate(start_time_s);	
		 //penaltyAmt = ((amount * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.penalty.percentage")))/100)*penPeriod/365; // customise with New Gen Penalty Fn.
		 penaltyAmt = ((amount * gnPenaltyRate)/100)*penPeriod/365;
	//	 penaltyAmt = (float) Math.ceil(penaltyAmt); Change on 17/06/2013
		 penaltyAmt = (float) Math.round(penaltyAmt);
		 penaltyAmountGST = objLocalRemote.getPenaltyAmount(penaltyAmt,start_time_s);
		}
				
		// float totalAmount =  (float) Math.ceil((amount + serviceTax + penaltyAmt) - tds);
		
	//	float totalAmount =  (float) ((amount + serviceTax) - tds);
	//	float totalAmount =  (float) (amount + serviceTax);
	//	float totalAmount =  (float) (amount + serviceTax + penaltyAmt);// Commented by Soumita on 19-04-2018 for GST
		
		//Added by Soumita on 19-04-2018 for GST
		float totalAmount =  (float) (amount + serviceTax + penaltyAmountGST);
		
		//String returnData= "111|||222|||333";
		//String returnData= df.format(amount) + "|||" + df.format(serviceTax) + "|||" + df.format(tds) + "|||" + df.format(totalAmount)+ "|||" + df.format(penaltyAmt);// Commented by Soumita on 19-04-2018 for GST
		
		//Added by Soumita on 19-04-2018 for GST
		String returnData= df.format(amount) + "|||" + df.format(serviceTax) + "|||" + df.format(tds) + "|||" + df.format(totalAmount)+ "|||" + df.format(penaltyAmountGST);
		
		ControllerUtil.setAjaxReturnData(request,response,returnData);
		return "ajaxReturn";
	}
	
	/*********************************************************************
	*
	* Method Name:			ajaxCall
	* Date of Creation:		25-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Get records through ajax call
	*
	********************************************************************/
	
	public Object ajaxPenaltyCall(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		// your code should goes here
		String amt=request.getParameter("amt");
		String service_tax_amt=request.getParameter("service_tax_amt");
		String per_penalty=request.getParameter("per_penalty");
		String penalty_amt=request.getParameter("penalty_amt");
		String total_amt=request.getParameter("total_amt");		
		String less_tds_amt=request.getParameter("less_tds_amt");	
		
		DecimalFormat df = new DecimalFormat("########0.00"); 
		float penaltyAmt = 0;
		float totAmount = 0;
		
		if(!penalty_amt.equals("") && !penalty_amt.equals("."))
		{
			penaltyAmt = Float.parseFloat(penalty_amt);
			totAmount = (Float.parseFloat(amt) + Float.parseFloat(service_tax_amt) + penaltyAmt) - Float.parseFloat(less_tds_amt) ;
		}else if(!per_penalty.equals("") && !per_penalty.equals(".")){
			penaltyAmt = ((Float.parseFloat(amt) + Float.parseFloat(service_tax_amt)) * Float.parseFloat(per_penalty))/100;
			totAmount = (Float.parseFloat(amt) + Float.parseFloat(service_tax_amt) + penaltyAmt) - Float.parseFloat(less_tds_amt);
		}else{
			totAmount = (Float.parseFloat(amt) + Float.parseFloat(service_tax_amt)) - Float.parseFloat(less_tds_amt);
		}
		
		
		
		String returnData= df.format(totAmount) + "";
		
		ControllerUtil.setAjaxReturnData(request,response,returnData);
		return "ajaxReturn";
	}
	
	

	public IEquipmentHireAssessmentSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(
			IEquipmentHireAssessmentSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public EquipmentHireAssessmentHeaderEBean getBean() {
		return bean;
	}

	public void setBean(EquipmentHireAssessmentHeaderEBean bean) {
		this.bean = bean;
	}

	public EquipmentHireAssessmentDetailEBean getHireAssessmentDetailEBean() {
		return hireAssessmentDetailEBean;
	}

	public void setHireAssessmentDetailEBean(
			EquipmentHireAssessmentDetailEBean hireAssessmentDetailEBean) {
		this.hireAssessmentDetailEBean = hireAssessmentDetailEBean;
	}

	public ArrayList<CntCombo> getEquipVehicleFlagDesc() {
		return equipVehicleFlagDesc;
	}

	public void setEquipVehicleFlagDesc(ArrayList<CntCombo> equipVehicleFlagDesc) {
		this.equipVehicleFlagDesc = equipVehicleFlagDesc;
	}

	public ArrayList<CntCombo> getImpExpTransFlagDesc() {
		return impExpTransFlagDesc;
	}

	public void setImpExpTransFlagDesc(ArrayList<CntCombo> impExpTransFlagDesc) {
		this.impExpTransFlagDesc = impExpTransFlagDesc;
	}

	public ArrayList<CntCombo> getForeignCostalFlagDesc() {
		return foreignCostalFlagDesc;
	}

	public void setForeignCostalFlagDesc(ArrayList<CntCombo> foreignCostalFlagDesc) {
		this.foreignCostalFlagDesc = foreignCostalFlagDesc;
	}

	public ArrayList<CntCombo> getOutsidePortFlagFlagDesc() {
		return outsidePortFlagFlagDesc;
	}

	public void setOutsidePortFlagFlagDesc(
			ArrayList<CntCombo> outsidePortFlagFlagDesc) {
		this.outsidePortFlagFlagDesc = outsidePortFlagFlagDesc;
	}

	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}

	

}
