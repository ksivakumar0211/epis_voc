package controller.vessel.transaction.vesselVacating;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.vesselNo.VesselNoEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingDtlEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingHdrEBean;
import model.vessel.transaction.actualBerthing.BerthProgForZoneBEBean;
import model.vessel.transaction.actualBerthing.BerthProgrammeDtlEBean;
import model.vessel.transaction.vesselVacating.IVesselVacatingSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;



public class VesselVacatingAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
	IVesselVacatingSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Vessel Vacating.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Vessel Vacating.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Vacating.Show";
	private static final String VIEW_PAGE_NAME="Vessel.Transaction.Vessel Vacating.View";
	
	private ArrayList<CntCombo> movementPurposeFlagDesc;
	private ArrayList<CntCombo> berthTypeFlagDesc;
	private ArrayList<CntCombo> movementTypeDesc;
	
	private ActualBerthingHdrEBean bean;
	private ActualBerthingDtlEBean vesselVacatingDtlBean;
	
	public VesselVacatingAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		movementPurposeFlagDesc = new ArrayList<CntCombo>();
		movementPurposeFlagDesc.add(new CntCombo("A", "Agent"));
		movementPurposeFlagDesc.add(new CntCombo("P", "Port"));
//		movementPurposeFlagDesc.add(new CntCombo("O", "Outsting"));
		
		berthTypeFlagDesc = new ArrayList<CntCombo>();
		berthTypeFlagDesc.add(new CntCombo("N", "Normal"));
		berthTypeFlagDesc.add(new CntCombo("P", "Priority"));
		berthTypeFlagDesc.add(new CntCombo("O", "Ousting Priority"));
//		berthTypeFlagDesc.add(new CntCombo("C", "Cold Move"));
		
		movementTypeDesc = new ArrayList<CntCombo>();
		movementTypeDesc.add(new CntCombo("", "--Select--"));
		movementTypeDesc.add(new CntCombo("H", "Normal"));
		movementTypeDesc.add(new CntCombo("C", "Cold Move"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselVacatingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselVacatingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselVacatingSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		3-May-2012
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
	* Date of Creation:		3-May-2012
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
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

//		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
//		return validateAddEdit(request, response, actn, "add");
//		}
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
//		if (vTask != null && vTask.equals("onOkClickForActualBerthingDtlOnAddPage"))
//		{
//		return validateBerthPlanningDtlForAddEdit(request, response, actn, "add");
//		}
	
		/* ADD PAGE :: DETAIL VALIDATION ENDS */
		
				/* *****************************
				 * EDIT PAGE VALIDATION Starts *
				 * *****************************/
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
		return validateAddEdit(request, response, actn, "edit");
		}
		
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForVesselVacatingDtlOnEditPage"))
		{
		return validateVesselVacatingDtlForAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		
		return null;
		}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		28-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((VesselVacatingAction) actn).getBean();
		}

		if (bean != null) 
		{
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Vessel No ' Field validation Starts */
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
			if (chkFldErrMsg != null)
			{				
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getDraft_aft_meter(),"Draft Aft(mts)","MPF#4,2");
//			if (chkFldErrMsg != null)
//			{				
//				addFieldError("bean.draft_aft_meter",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getDraft_fwd_meter(),"Draft Fwd (mts)","MPF#4,2");
//			if (chkFldErrMsg != null)
//			{				
//				addFieldError("bean.draft_fwd_meter",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getLoa_meter(),"LOA","PF#6,2");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.loa_meter",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getAir_draft(),"Air Draft (mts)","PF#4,2");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.air_draft",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getGrt(),"GRT","PF#10,3");
//			if (chkFldErrMsg != null) {				
//				addFieldError("bean.grt",chkFldErrMsg);
//				found = true;
//			}
			
			//Validation For atleast One Detail//
			
			if(bean.getVessel_no()!= null)
			{				
				try {
					@SuppressWarnings("rawtypes")
					ArrayList vacatingList = ControllerUtil.multiEntryCollectAll("vesselVacatingDtl_grid_id",request);
					
					if(vacatingList.size() <= 0)
					{
						if(bean.getVessel_no() == null || bean.getVessel_no().length() <= 0)
						{
							ControllerUtil.setActiveTag(request, "0");
						}
						else
						{
						   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Movement Plan Detail ");
											
						   ControllerUtil.setActiveTag(request, "0");
						   found = true;
						}
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
			//Validation For atleast One Detail//
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
			/* 'Vessel No ' Field validation Ends */
			
			//************************************************
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
		
		if (found)
		{		
			String[] gridIds={"vesselVacatingDtl_grid_id"};
			String[] ebeanClassName={ActualBerthingDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			validateVesselVacatingDtlForAddEdit
	* Date of Creation:		09-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateVesselVacatingDtlForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean nan = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			vesselVacatingDtlBean = ((VesselVacatingAction) actn).getVesselVacatingDtlBean();
		}
		//////////////////Previous Shifting Information can not be modified:starts////////////////////////
		try {
			int maxSlNo = objLocalRemote.getMaxShiftingSrlNo(bean.getVessel_no());
			int maxShiftSlNo=0;
			
			ArrayList detailList =ControllerUtil.multiEntryCollectAll("vesselVacatingDtl_grid_id",request);
			for(int i=0;i<detailList.size();i++)
			{
				ActualBerthingDtlEBean detail=(ActualBerthingDtlEBean) detailList.get(i);
				int no=Integer.parseInt(detail.getShifting_sl_no());
				if(no > maxShiftSlNo)
					maxShiftSlNo=no;
				
			}
			int slNo=Integer.parseInt(vesselVacatingDtlBean.getShifting_sl_no());
//			if(request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_actualShiftingDtl_grid_id").equalsIgnoreCase("null"))
//			{
//				if(maxShiftSlNo<=slNo)
//				{
//					ControllerUtil.setPageErrorMessage(request, "Previous Shifting Information can not be modified");
//					found=false;
//					ControllerUtil.setActiveTag(request, "0");
//					return null;		
//				}
//			}
			if(!request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_vesselVacatingDtl_grid_id").equalsIgnoreCase("null"))
			{
				if(maxShiftSlNo > slNo)
				{
					ControllerUtil.setPageErrorMessage(request, "Previous Vacating Information can not be modified");
					found=false;
					ControllerUtil.setActiveTag(request, "0");
					return null;		
				}
			}
		} catch (Exception e) {
//		 TODO Auto-generated catch block
//		e.printStackTrace();
		
		}
		//////////////////Previous Shifting Information can not be modified:ends////////////////////////
		if (vesselVacatingDtlBean != null)
		{
			
			chkFldErrMsg = ValidateUtil.chkFld(vesselVacatingDtlBean.getLoc_cd_from(),"Berth From","M");
			if (chkFldErrMsg != null) {				
				addFieldError("vesselVacatingDtlBean.loc_cd_from",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(vesselVacatingDtlBean.getLoc_cd_to(),"Berth To","M");
			if (chkFldErrMsg != null) {				
				addFieldError("vesselVacatingDtlBean.loc_cd_to",chkFldErrMsg);
				found = true;
			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(vesselVacatingDtlBean.getActual_time_in(),"Berthed Date & Time","MD",null, null); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("vesselVacatingDtlBean.actual_time_in_s",chkFldErrMsg);
//				found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(vesselVacatingDtlBean.getActual_time_out(),"Vacated Date & Time","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("vesselVacatingDtlBean.actual_time_out_s",chkFldErrMsg);
				found = true;
			}
			
			if(vesselVacatingDtlBean.getActual_time_out_s().isEmpty()== false || vesselVacatingDtlBean.getActual_time_out_s().length()>0)
			{
				
				Date currentDate =new Date();
				Date beanDate=vesselVacatingDtlBean.getActual_time_out();
				
				DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy");
				String currentdate = datetime.format(currentDate);
				String beandate = datetime.format(beanDate);
				
				try {
					currentDate=(Date) datetime.parse(currentdate);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					beanDate =(Date) datetime.parse(beandate);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				if (beanDate.after(
						currentDate)) {
	    			addFieldError(
							"vesselVacatingDtlBean.actual_time_out_s",
							"Vacated Date & Time should be equal or lesser than Current Date");
					found = true;
				}
			}
			
			if (vesselVacatingDtlBean.getBerthType().equals("P") || vesselVacatingDtlBean.getBerthType().equals("O")) 
			{
				chkFldErrMsg = ValidateUtil.chkFld(vesselVacatingDtlBean.getRef_vessel_no(),"Referrence Vessel No","M");
				if (chkFldErrMsg != null) {				
					addFieldError("vesselVacatingDtlBean.ref_vessel_no",chkFldErrMsg);
					found = true;
				}
			}
			
			/* Achintya Start - 04032013 
			 * Type of Change: Blocked following validation.
			 * Reason: Corresponding field is hidden, as per mail from Suvasis Da */
			
			/*chkFldErrMsg = ValidateUtil.chkFld(vesselVacatingDtlBean.getMovement_type_flag(),"Movement Type","M");
			if (chkFldErrMsg != null) {				
				addFieldError("vesselVacatingDtlBean.movement_type_flag",chkFldErrMsg);
				found = true;
			}*/
			
			/* Achintya End - 04032013 */
			
//			chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getBollard_from(),"Bollard From","MPI#5");
//			if (chkFldErrMsg != null) {				
//				addFieldError("actualShiftingDtlBean.bollard_from",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getBollard_to(),"Bollard To","MPI#5");
//			if (chkFldErrMsg != null) {				
//				addFieldError("actualShiftingDtlBean.bollard_to",chkFldErrMsg);
//				found = true;
//			}
			
			
			if(vesselVacatingDtlBean.getActual_time_out() != null && vesselVacatingDtlBean.getActual_time_in() != null)
			{
				if (vesselVacatingDtlBean.getActual_time_in().compareTo(vesselVacatingDtlBean.getActual_time_out())<=0) 
				{
					addFieldError("vesselVacatingDtlBean.actual_time_in_s","Berthed Date & Time should be greater than Underway Date & Time.");
					found = true;
				}
			}
////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record:Starts ///////////////////////////////////////////
			
	@SuppressWarnings("rawtypes")
	ArrayList vesselVacatingList = ControllerUtil.multiEntryCollectAll("vesselVacatingDtl_grid_id", request);
	int size = vesselVacatingList.size();
	String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_vesselVacatingDtl_grid_id");
//	if (size > 1) {
		ActualBerthingDtlEBean vesselVacatingDtl = new ActualBerthingDtlEBean();
		if(lpk.equals("null"))
		{
		
			if (size >= 1) {
				vesselVacatingDtl = (ActualBerthingDtlEBean) vesselVacatingList.get(size - 1);
				Date actualTimeOut = vesselVacatingDtl.getActual_time_out();
				Date actualTimeIn = vesselVacatingDtl.getActual_time_in();
				if (vesselVacatingDtl.getActual_time_out() != null && vesselVacatingDtlBean.getActual_time_in() != null && actualTimeOut != null) {
					//if (actualShiftingDtlBean.getActual_time_out().compareTo(actualTimeIn) > 0) {
					if (vesselVacatingDtlBean.getActual_time_out().before(actualTimeIn)) 
					{
						addFieldError("vesselVacatingDtlBean.actual_time_out_s","Underway Date & Time should be greater than or equal Previous Berthed Date & Time");
						found = true;
					}
				}
			}
		}
	else
	{
		if (size > 1) {
			vesselVacatingDtl = (ActualBerthingDtlEBean) vesselVacatingList.get(size - 2);
			Date actualTimeOut = vesselVacatingDtl.getActual_time_out();
			Date actualTimeIn = vesselVacatingDtl.getActual_time_in();
			if (vesselVacatingDtl.getActual_time_out() != null
					&& vesselVacatingDtlBean.getActual_time_in() != null
					&& actualTimeOut != null) {
				//if (actualShiftingDtlBean.getActual_time_out().compareTo(actualTimeIn) > 0) {
				if (vesselVacatingDtlBean.getActual_time_out().before(actualTimeIn)) 
				{
					addFieldError("vesselVacatingDtlBean.actual_time_out_s","Underway Date & Time should be greater than or equal Previous Berthed Date & Time");
					found = true;
				}
			}
		}
	}
	
	//else if (actualShiftingDtl.getActual_time_in() != null && actualShiftingDtlBean.getActual_time_in() != null) {
	//if (actualTimeIn.compareTo(actualShiftingDtlBean.getActual_time_in()) > 0) {
	//addFieldError("actualShiftingDtlBean.actual_time_in_s","Berthed Date & Time should be greater than Previous Berthed Date & Time");
	//found = true;
	//}
	//}
//	}

////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record:Ends ///////////////////////////////////////////
	
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		ControllerUtil.setActiveTag(request, "0");
		
		if (found)
		{		
			String[] gridIds={"vesselVacatingDtl_grid_id"};
			String[] ebeanClassName={ActualBerthingDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Date of Creation:		3-May-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vesselNm_rs");
		String agentNm= request.getParameter("agentNm_rs");
		String vesselTypeNm= request.getParameter("vesselTypeNm_rs");
//		String calinvVcn= request.getParameter("calinv_vcn_rs");
	//	String mvMtDesc= request.getParameter("mvMtDesc_rs");
	//	String expectedDateOfArrival_s= request.getParameter("expectedDateOfArrival_s_rs");
//		String expectedDateOfDept_s= request.getParameter("expectedDateOfDeparture_s_rs");
//		String grt= request.getParameter("grt_rs");
//		String loa= request.getParameter("loa_meter_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				vesselNm,
				agentNm,
				vesselTypeNm,
//				calinvVcn,
				//mvMtDesc,
				//expectedDateOfArrival_s,
//				expectedDateOfDept_s,
//				grt,
//				loa,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ActualBerthingHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
//		ControllerUtil.multiEntryClean(request);// M.E. ************************
//		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

//		if (actn != null) {
//			bean = ((ActualShiftingAction) actn).getBean();
//		}
//		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String agentCd = sesInfo.getUserInfo().getAgent_cd();
//		String portID = sesInfo.getUserInfo().getSelectedZoneID();
//		
//		ControllerUtil.setAuditInfo(request, bean);
//		
//		// Detail
//		
//		ArrayList ActualBerthingDtlList = ControllerUtil.multiEntryCollectAll("actualShiftingDtl_grid_id",request);// M.E. ************************
//		bean.setActualBerthingDTL(ActualBerthingDtlList);
//		
//		Object ret = objLocalRemote.add(bean);
//		
//		if (((String[])ret)[0].equals("success"))
//		{	
//			ControllerUtil.setPageSuccessMessage(request,
//					"Actual Shifting Added Successfully");
//			} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);	
//			return "add";
//		}
//		
//		ControllerUtil.multiEntryClean(request);
//		((ActualShiftingAction) actn).setBean(null);
//		
//		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//		return show( request,
//				 response, actn); // Forward name
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ActualBerthingHdrEBean ret = (ActualBerthingHdrEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		ArrayList VesselVacatingDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getActualBerthingDTL().toArray(), ActualBerthingDtlEBean.class.getName());
		
		ret.setActualBerthingDTL(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"vesselVacatingDtl_grid_id",VesselVacatingDtlList,ActualBerthingDtlEBean.class.getName());
			((VesselVacatingAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("vesselVacatingDtl_grid_id", request, VesselVacatingDtlList,actn);// M.E. ************************
		
		@SuppressWarnings("unchecked")
		ArrayList<VesselNoEBean> list = (ArrayList<VesselNoEBean>)objLocalRemote.populateCargoDtl(ret.getCalinv_vcn());
		
		if (list != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",list,VesselNoEBean.class.getName());
			
		}	
		
		//////////////////////////////////For Movement Plan and Cargo Detail/////////////////////////////////////////////////
		
//		Object[] obList=(Object[]) objLocalRemote.populateMovementPlanandCargoDtl(pkValArry);
//		
//		ArrayList<Object> cargolist=(ArrayList<Object>) obList[1];
//		
//		if (cargolist != null) 
//		{
//			
//			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,BermanCargoTypeViewEBean.class.getName());
//			
//		}	
//		ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
//		
//		//////////////////////////////////For Movement Plan and Cargo Detail/////////////////////////////////////////////////
//		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record ///////////////////////////////////////////
		ArrayList shiftingList = ControllerUtil.multiEntryCollectAll("vesselVacatingDtl_grid_id",request);
		int size=shiftingList.size();
		if (size>0) {
			ActualBerthingDtlEBean shiftingDtl=new ActualBerthingDtlEBean();
			shiftingDtl=(ActualBerthingDtlEBean)shiftingList.get(size-1);
			Date actualTimeOut=shiftingDtl.getActual_time_out();
			Date actualTimeIn=shiftingDtl.getActual_time_in();
			ActualBerthingDtlEBean vesselVacatingDtlBean=new ActualBerthingDtlEBean();
			if(actualTimeIn!=null)
			{
				vesselVacatingDtlBean.setActual_time_out(actualTimeIn);
			}
	//		else if(actualTimeIn!=null)
	//		{
	//			actualShiftDtlBean.setActual_time_in(actualTimeIn);
	//		}
			((VesselVacatingAction) actn).setVesselVacatingDtlBean(vesselVacatingDtlBean);
		}
		
	///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////

//			int count=Integer.parseInt(objLocalRemote.readOnlyDtl(pkValArry[0]).toString());
//			if(count>0)
//				{
//				ControllerUtil.enableViewMode(request);
//				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//				ControllerUtil.setPageErrorMessage(request,"Vessel is Already Endorsed");
//				}
//			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
	///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
			
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	
	/*********************************************************************
	*
	* Method Name:			populateCargoDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo according to VCN
	*
	********************************************************************/
	
	public String populateCargoDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((VesselVacatingAction) actn).getBean();
		}
		
	@SuppressWarnings("unchecked")
	ArrayList<VesselNoEBean> list = (ArrayList<VesselNoEBean>)objLocalRemote.populateCargoDtl(bean.getCalinv_vcn());
	
	if (list != null) 
	{
		
		ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",list,VesselNoEBean.class.getName());
		
	}	
	
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	return "add";
	}

	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		20-APR-2012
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
			bean = ((VesselVacatingAction) actn).getBean();
		}
		ActualBerthingHdrEBean oldBean = (ActualBerthingHdrEBean) objLocalRemote.getByPK(bean.getVessel_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		// Actual Berthing Details
		
		ArrayList ActualBerthingDtlList = ControllerUtil.multiEntryCollectAll("vesselVacatingDtl_grid_id",request);// M.E. ************************
		bean.setActualBerthingDTL(ActualBerthingDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Vacating Added Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return "edit";
		}
		
		return show(request, response, actn);
	}
	
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/*****************************Movement Plan Detail Starts*************************/
	
	
		
	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselVacatingDtlOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForVesselVacatingDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForVesselVacatingDtl(request,response,actn);
		return ret;
		
	}
	 
	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselVacatingDtlOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForVesselVacatingDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForVesselVacatingDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselVacatingDtl
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForShipCertificateOnAddPage() and onOkClickForShipCertificateOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForVesselVacatingDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		vesselVacatingDtlBean = ((VesselVacatingAction) actn).getVesselVacatingDtlBean();
		bean=((VesselVacatingAction) actn).getBean();
		String pgNm=ControllerUtil.multiEntryGetForward(request);
/////////////////////////////// Data with latest sl no can be modified only ///////////////////////////////
		Date actualTimeOut=vesselVacatingDtlBean.getActual_time_out();//For Underway Date & Time = Berthed Date & Time of prev record
		Date actualTimeIn=vesselVacatingDtlBean.getActual_time_in();//For Underway Date & Time = Berthed Date & Time of prev record
		
		try {
			int maxSlNo = objLocalRemote.getMaxShiftingSrlNo(bean.getVessel_no());
			int maxShiftSlNo=0;
			
			ArrayList detailList =ControllerUtil.multiEntryCollectAll("vesselVacatingDtl_grid_id",request);
			for(int i=0;i<detailList.size();i++)
			{
				ActualBerthingDtlEBean detail=(ActualBerthingDtlEBean) detailList.get(i);
				int no=Integer.parseInt(detail.getShifting_sl_no());
				if(no > maxShiftSlNo)
					maxShiftSlNo=no;
				
			}
			int slNo=Integer.parseInt(vesselVacatingDtlBean.getShifting_sl_no());
			if(request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_vesselVacatingDtl_grid_id").equalsIgnoreCase("null"))
			{
//				if(maxShiftSlNo != slNo)
//				{
					ControllerUtil.multiEntryAddEdit(actn,vesselVacatingDtlBean,"vesselVacatingDtl_grid_id",request,ActualBerthingDtlEBean.class.getName(),null,null,null);
			
					((VesselVacatingAction) actn).setVesselVacatingDtlBean(null);

					ControllerUtil.setActiveTag(request, "0");
//				}
//				else
//				{
//					ControllerUtil.setPageErrorMessage(request, "Previous Shifting Information can not be modified");
//				}
			}
			else if(!request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_vesselVacatingDtl_grid_id").equalsIgnoreCase("null"))
			{
				if(maxShiftSlNo > slNo)
				{

					ControllerUtil.setPageErrorMessage(request, "Previous Vacating Information can not be modified");
				}
				else
				{
					ControllerUtil.multiEntryAddEdit(actn,vesselVacatingDtlBean,"vesselVacatingDtl_grid_id",request,ActualBerthingDtlEBean.class.getName(),null,null,null);
					
					((VesselVacatingAction) actn).setVesselVacatingDtlBean(null);

					ControllerUtil.setActiveTag(request, "0");
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
			
				try {
					ControllerUtil.multiEntryAddEdit(actn,vesselVacatingDtlBean,"vesselVacatingDtl_grid_id",request,ActualBerthingDtlEBean.class.getName(),null,null,null);
					((VesselVacatingAction) actn).setVesselVacatingDtlBean(null);
					ControllerUtil.setActiveTag(request, "0");
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
		}
		////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record ///////////////////////////////////////////
		
			ActualBerthingDtlEBean vesselVacatingDtlBean=new ActualBerthingDtlEBean();
			if(actualTimeIn!=null)
			{
				vesselVacatingDtlBean.setActual_time_out(actualTimeIn);
			}
			
//			else if(actualTimeIn!=null)
//			{
//			actualShiftDtlBean.setActual_time_in(actualTimeIn);
//			}
			((VesselVacatingAction) actn).setVesselVacatingDtlBean(vesselVacatingDtlBean);
		////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record ///////////////////////////////////////////
		
			String[] gridIds={"vesselVacatingDtl_grid_id"};
			String[] ebeanClassName={ActualBerthingDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
		
/////////////////////////////// Data with latest sl no can be modified only ///////////////////////////////

		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForVesselVacatingDtlOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForVesselVacatingDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
	///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////
				int count=Integer.parseInt(objLocalRemote.readOnlyDtl(bean.getVessel_no()).toString());
					if(count>0)
						{
						ControllerUtil.enableViewMode(request);
						ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
						ControllerUtil.setPageErrorMessage(request,"Vessel is Already Endorsed");
						}
					else
						ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
					
  ///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
				
		return onGridClickForVesselVacatingDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForVesselVacatingDtlOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForVesselVacatingDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForVesselVacatingDtl(request,response,actn);
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForVesselVacatingDtl
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForVesselVacatingDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((VesselVacatingAction)actn).getVesselVacatingDtlBean(), "vesselVacatingDtl_grid_id", "bean", "vesselVacatingDtlBean", request);

		ControllerUtil.setActiveTag(request, "0");
		
		String vesselNo = ((VesselVacatingAction)actn).getVesselVacatingDtlBean().getVessel_no();
		
		if(vesselNo != null && vesselNo.length() > 0)
		{
			ActualBerthingHdrEBean ret = (ActualBerthingHdrEBean) objLocalRemote.getByPK(vesselNo);
		}
		
		String[] gridIds={"vesselVacatingDtl_grid_id"};
		String[] ebeanClassName={ActualBerthingDtlEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForActualBerthingDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Ship Certificate Tab
	*
	********************************************************************/
	
	public String onGridDeleteClickForActualBerthingDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ActualBerthingDtlEBean.class, "actualShiftingDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "ActualBerthingDtlEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Movement Plan Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Movement Plan Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "0");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*****************************Movement Plan Detail Ens*************************/
	
	/*****************************Cargo Detail Starts*************************/
	
	/*********************************************************************
	*
	* Method Name:			populateCargoDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo according to VCN
	*
	********************************************************************/
	
//	public String populateCargoDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
//		
//		if (actn != null)
//		{
//			bean = ((ActualBerthingAction) actn).getBean();
//		}
//		
//	ArrayList<Object> list = (ArrayList<Object>)objLocalRemote.populateCargoDtl(bean.getCalinv_vcn());
//	
//	if (list != null) 
//	{
//		
//		ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",list,BermanCargoTypeViewEBean.class.getName());
//		
//	}	
//	
//	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//	
//	return "add";
//	}
	
	/*****************************Cargo Detail Ends*************************/
	
/*****************************populateMovementPlanDtl Starts*************************/
	
	/*********************************************************************
	*
	* Method Name:			populateMovementPlanandCargoDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
//	public String populateMovementPlanandCargoDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
//		
//		if (actn != null)
//		{
//			bean = ((ActualShiftingAction) actn).getBean();
//		}
//		String[] params={bean.getVessel_no(),bean.getCalinv_vcn()};
//	Object[] obList=(Object[]) objLocalRemote.populateMovementPlanandCargoDtl(params);
//	ArrayList<Object> movementlist=(ArrayList<Object>) obList[0];
//	ArrayList<Object> cargolist=(ArrayList<Object>) obList[1];
//	if (movementlist != null) 
//	{
//		
//		ControllerUtil.setShowPageGridData(request,"actualShiftingDtl_grid_id",movementlist,ActualBerthingDtlEBean.class.getName());
//		
//	}	
//	ControllerUtil.multiEntryArrangeAll("actualShiftingDtl_grid_id", request, movementlist,actn);// M.E. ************************
//	
//	
//	if (cargolist != null) 
//	{
//		
//		ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,BermanCargoTypeViewEBean.class.getName());
//		
//	}	
//	ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
//	
//	
//	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//	
//	return "add";
//	}
	
	/*****************************populateMovementPlanDtl Ends*************************/
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-JUL-2011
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
		
		String[] pk = {pkValArry[0]};
		ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
				
				ArrayList al = new ArrayList();
				al.add("ActualShifting Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Actual Shifting");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		
		return show(request,response,actn);
	}
	
////////////////////////////Delete For Detail : Starts ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteActualShiftingDtl
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	
	public String onGridDeleteBerthPlanningDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, ActualBerthingDtlEBean.class, "actualShiftingDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteActualShiftingDtl(pkValArry);
		}
		if(ret==null)
		{
			ArrayList al = new ArrayList();
			al.add("Movement Plan Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) 
		{
			ArrayList al = new ArrayList();
			al.add("Movement Plan Detail Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Movement Plan Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "0");
		
		
		return ControllerUtil.multiEntryGetForward(request);

	}
	
////////////////////////////Delete For Detail : Ends ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVslNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
			} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			fromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String fromLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//////////////////////////////locto = loc frm/////////////////////////////
		ArrayList shiftingList = ControllerUtil.multiEntryCollectAll("actualShiftingDtl_grid_id",request);
		int size=shiftingList.size();
		ActualBerthingDtlEBean shiftingDtl=new ActualBerthingDtlEBean();
		shiftingDtl=(ActualBerthingDtlEBean)shiftingList.get(size-1);
//////////////////////////////locto = loc frm/////////////////////////////
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.fromLocation(shiftingDtl.getLoc_cd_to());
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
	* Method Name:			shiftingDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String shiftingDtl(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		ActualBerthingHdrEBean act=new ActualBerthingHdrEBean();
		String vslNo=request.getParameter("paramLists");
	
		String params=" ";
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("vesselVacatingDtl_grid_id",request);
		for(int i=0;i<detailList.size();i++)
		{
			ActualBerthingDtlEBean detail=(ActualBerthingDtlEBean) detailList.get(i);
			if(params.equals(" "))
				params="'"+detail.getShifting_sl_no()+"'";
			else
				params=params+",'"+detail.getShifting_sl_no()+"'";
		}
		
		String lastLocationTo="";
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		Object[] ob={params,vslNo,lastLocationTo};
		
		if(detailList != null && detailList.size() > 0)
		{
			ActualBerthingDtlEBean berthDetail=(ActualBerthingDtlEBean) detailList.get(detailList.size() - 1);
			lastLocationTo=berthDetail.getLoc_cd_to();
			
		}
		else
		{
			lastLocationTo=objLocalRemote.getLastLocation(ob).toString();
		}
		
		Object[] obnew={params,vslNo,lastLocationTo,zoneId};
		
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.shiftingDtl(obnew);
		if (ret != null)
			if(zoneId!=null)
			{
				if(zoneId.equalsIgnoreCase("ZONE/1"))
				{
					try {
						ControllerUtil.setLookupResult(request, response, ret, BerthProgrammeDtlEBean.class.getName());
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				else
				{
					try {
						ControllerUtil.setLookupResult(request, response, ret, BerthProgForZoneBEBean.class.getName());
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
					
			}
		
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			toLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String toLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.toLocation(params);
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
	* Method Name:			lookuprefVslNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookuprefVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookuprefVslNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
		
	}
	
	public ActualBerthingHdrEBean getBean() {
		return bean;
	}

	public void setBean(ActualBerthingHdrEBean bean) {
		this.bean = bean;
	}
	public ArrayList<CntCombo> getMovementPurposeFlagDesc() {
		return movementPurposeFlagDesc;
	}
	public void setMovementPurposeFlagDesc(
			ArrayList<CntCombo> movementPurposeFlagDesc) {
		this.movementPurposeFlagDesc = movementPurposeFlagDesc;
	}
	public ArrayList<CntCombo> getBerthTypeFlagDesc() {
		return berthTypeFlagDesc;
	}
	public void setBerthTypeFlagDesc(ArrayList<CntCombo> berthTypeFlagDesc) {
		this.berthTypeFlagDesc = berthTypeFlagDesc;
	}

	public ArrayList<CntCombo> getMovementTypeDesc() {
		return movementTypeDesc;
	}

	public void setMovementTypeDesc(ArrayList<CntCombo> movementTypeDesc) {
		this.movementTypeDesc = movementTypeDesc;
	}

	public ActualBerthingDtlEBean getVesselVacatingDtlBean() {
		return vesselVacatingDtlBean;
	}

	public void setVesselVacatingDtlBean(
			ActualBerthingDtlEBean vesselVacatingDtlBean) {
		this.vesselVacatingDtlBean = vesselVacatingDtlBean;
	}
	
}


