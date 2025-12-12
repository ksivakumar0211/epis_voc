package controller.vessel.transaction.actualBerthing;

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
import model.vessel.transaction.actualBerthing.ActualBerthingDtlEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingHdrEBean;
import model.vessel.transaction.actualBerthing.IActualBerthingSBeanGeneric;
import model.vessel.transaction.berthPlanning.BerthPlanningDtlEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;



public class ActualBerthingAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
	IActualBerthingSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Vessel Berthing.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Vessel Berthing.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Berthing.Show";
	private static final String VIEW_PAGE_NAME="Vessel.Transaction.Vessel Berthing.View";
	
	
	private ArrayList<CntCombo> movementPurposeFlagDesc;
	private ArrayList<CntCombo> berthTypeFlagDesc;
	private ArrayList<CntCombo> movementTypeDesc;

	private ActualBerthingHdrEBean bean;
	
	public ActualBerthingAction() {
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
		berthTypeFlagDesc.add(new CntCombo("O", "Outsting Priority"));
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
	
	private IActualBerthingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ActualBerthingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IActualBerthingSBeanGeneric) obj;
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

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
		return validateAddEdit(request, response, actn, "add");
		}
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForActualBerthingDtlOnAddPage"))
		{
		return validateBerthPlanningDtlForAddEdit(request, response, actn, "add");
		}
	
		/* ADD PAGE :: DETAIL VALIDATION ENDS */
		
				/* *****************************
				 * EDIT PAGE VALIDATION Starts *
				 * *****************************/
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		{
		return validateAddEdit(request, response, actn, "edit");
		}
		
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForActualBerthingDtlOnEditPage"))
		{
		return validateBerthPlanningDtlForAddEdit(request, response, actn, "edit");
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
			bean = ((ActualBerthingAction) actn).getBean();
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
			
			ArrayList actualBerthingDtlList = ControllerUtil.multiEntryCollectAll("actualBerthingDtl_grid_id",request);
			if(actualBerthingDtlList.size() > 0)
			{
				for(int i=0;i<actualBerthingDtlList.size();i++)
				{
					ActualBerthingDtlEBean actualBerthingDtl =(ActualBerthingDtlEBean) actualBerthingDtlList.get(i);

					if (actualBerthingDtl!=null) {
						chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtl.getActual_time_in(),"Berthed Date & Time", "MD", null, null);
						if (chkFldErrMsg != null) {
							//addFieldError("actualBerthingDtlBean.actual_time_in_s",chkFldErrMsg);
							try {
								ControllerUtil.setPageErrorMessage(request,"Berthed Date & Time is mandetory for detail : "+ Integer.toString((i+1)));
							} catch (Exception e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
							found = true;
						}
//						chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtl.getActual_time_out(),"Underway Date & Time", "MD", null, null);
//						if (chkFldErrMsg != null) {
//							//	addFieldError("actualBerthingDtlBean.actual_time_out_s",chkFldErrMsg);
//							try {
//								ControllerUtil.setPageErrorMessage(request,"Underway Date & Time is mandetory for detail : "+ Integer.toString((i+1)));
//							} catch (Exception e) {
//								// TODO Auto-generated catch block
//								e.printStackTrace();
//							}
//							found = true;
//						}
					}
				}
			}
			//Validation For atleast One Detail//
			
			if(bean.getVessel_no()!= null)
			{				
				try {
					@SuppressWarnings("rawtypes")
					ArrayList locationList = ControllerUtil.multiEntryCollectAll("actualBerthingDtl_grid_id",request);
					
					if(locationList.size() <= 0)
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
			String[] gridIds={"actualBerthingDtl_grid_id"};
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
	* Method Name:			validateActualBerthingDtlForAddEdit
	* Date of Creation:		09-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateBerthPlanningDtlForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean nan = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			actualBerthingDtlBean = ((ActualBerthingAction) actn).getActualBerthingDtlBean();
		}

		if (actualBerthingDtlBean != null)
		{
			
			chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtlBean.getLoc_cd_from(),"Berth From","M");
			if (chkFldErrMsg != null) {				
				addFieldError("actualBerthingDtlBean.loc_cd_from",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtlBean.getLoc_cd_to(),"Berth To","M");
			if (chkFldErrMsg != null) {				
				addFieldError("actualBerthingDtlBean.loc_cd_to",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtlBean.getActual_time_in(),"Berthed Date & Time","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("actualBerthingDtlBean.actual_time_in_s",chkFldErrMsg);
				found = true;
			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtlBean.getMovement_type_flag(),"Movement Type","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("actualBerthingDtlBean.movement_type_flag",chkFldErrMsg);
//				found = true;
//			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtlBean.getActual_time_out(),"Underway Date & Time","MD",null, null); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("actualBerthingDtlBean.actual_time_out_s",chkFldErrMsg);
//				found = true;
//			}
			
//			if (actualBerthingDtlBean.getBerth_type_flag().equals("P") || actualBerthingDtlBean.getBerth_type_flag().equals("O")) 
//			{
//				chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtlBean.getRef_vessel_no(),"Referrence Vessel No","M");
//				if (chkFldErrMsg != null) {				
//					addFieldError("actualBerthingDtlBean.ref_vessel_no",chkFldErrMsg);
//					found = true;
//				}
//			}
	
			chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtlBean.getBollard_from(),"Bollard From","PI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("actualBerthingDtlBean.bollard_from",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(actualBerthingDtlBean.getBollard_to(),"Bollard To","PI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("actualBerthingDtlBean.bollard_to",chkFldErrMsg);
				found = true;
			}
			
//			if(actualBerthingDtlBean.getActual_time_out() != null && actualBerthingDtlBean.getActual_time_in() != null)
//			{
//				if (actualBerthingDtlBean.getActual_time_in().compareTo(actualBerthingDtlBean.getActual_time_out())<=0) 
//				{
//					addFieldError("actualBerthingDtlBean.actual_time_in_s","Berthed Date & Time should be greater than Underway Date & Time.");
//					found = true;
//				}
//			}
			
////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record:Starts ///////////////////////////////////////////
					
		@SuppressWarnings("rawtypes")
		ArrayList actualBerthingList = ControllerUtil.multiEntryCollectAll("actualBerthingDtl_grid_id", request);
		int size = actualBerthingList.size();
		String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_actualBerthingDtl_grid_id");
//		if (size >= 1) {
			ActualBerthingDtlEBean actualBerthingDtl = new ActualBerthingDtlEBean();
			if(lpk.equals("null"))
			{
			
				if (size >= 1)  {
					actualBerthingDtl = (ActualBerthingDtlEBean) actualBerthingList
							.get(size - 1);
					Date actualTimeOut = actualBerthingDtl.getActual_time_out();
					Date actualTimeIn = actualBerthingDtl.getActual_time_in();
					if (actualBerthingDtl.getActual_time_out() != null
							&& actualBerthingDtlBean.getActual_time_in() != null
							&& actualTimeOut != null) {
						//if (actualBerthingDtlBean.getActual_time_out().compareTo(actualTimeIn) > 0) {
						if (actualBerthingDtlBean.getActual_time_out().before(
								actualTimeIn)) {
							addFieldError(
									"actualBerthingDtlBean.actual_time_out_s",
									"Underway Date & Time should be greater than or equal Previous Berthed Date & Time");
							found = true;
						}
					}
				}
			}
			else
			{
				if (size > 1)  {
					actualBerthingDtl = (ActualBerthingDtlEBean) actualBerthingList
							.get(size - 2);
					Date actualTimeOut = actualBerthingDtl.getActual_time_out();
					Date actualTimeIn = actualBerthingDtl.getActual_time_in();
					if (actualBerthingDtl.getActual_time_out() != null
							&& actualBerthingDtlBean.getActual_time_in() != null
							&& actualTimeOut != null) {
						//if (actualBerthingDtlBean.getActual_time_out().compareTo(actualTimeIn) > 0) {
						if (actualBerthingDtlBean.getActual_time_out().before(
								actualTimeIn)) {
							addFieldError(
									"actualBerthingDtlBean.actual_time_out_s",
									"Underway Date & Time should be greater than or equal Previous Berthed Date & Time");
							found = true;
						}
					}
				}
		}
		
		//else if (actualBerthingDtl.getActual_time_in() != null && actualBerthingDtlBean.getActual_time_in() != null) {
		//if (actualTimeIn.compareTo(actualBerthingDtlBean.getActual_time_in()) > 0) {
		//addFieldError("actualBerthingDtlBean.actual_time_in_s","Berthed Date & Time should be greater than Previous Berthed Date & Time");
		//found = true;
		//}
		//}
//		}
		
////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record:Ends ///////////////////////////////////////////
//////////////////////validation for "only one movement detail is allowed":starts ////////////////////////
	
//	String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_actualBerthingDtl_grid_id");
//	
//	if(bean.getVessel_no()!= null)
//	{				
//	try {
//		@SuppressWarnings("rawtypes")
//		ArrayList berthDtlList = ControllerUtil.multiEntryCollectAll("actualBerthingDtl_grid_id",request);
//		
//		if(pageName.equals("add"))
//		{
//			if(lpk.equalsIgnoreCase("null"))
//			{
//				ControllerUtil.setPageErrorMessage(request, "Can't Submit, Only One Movement Plan Detail Can be Submitted");
//				ControllerUtil.setActiveTag(request, "1");
//				found = true;
//			}
//			
//			else
//				{
//					if(actualBerthingDtlBean.getVessel_no() == null || actualBerthingDtlBean.getVessel_no().length() <= 0)
//					{
//						ControllerUtil.setActiveTag(request, "0");
//					}
//				}
//		}
//		if(pageName.equals("edit"))
//		{
//			if(actualBerthingDtlBean.getShifting_sl_no()==null || actualBerthingDtlBean.getShifting_sl_no().length() <= 0)
//				{
//					ControllerUtil.setPageErrorMessage(request, "Can't Submit, Only One Movement Plan Detail Can be Submitted");
//					ControllerUtil.setActiveTag(request, "0");
//					found = true;
//				}
//			else
//				{
//					if(actualBerthingDtlBean.getVessel_no() == null || actualBerthingDtlBean.getVessel_no().length() <= 0)
//					{
//						ControllerUtil.setActiveTag(request, "0");
//					}
//				}
//		}
//	} catch (Exception e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
//	}
//////////////////////validation for "only one movement detail is allowed":ends ////////////////////////	
		if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		ControllerUtil.setActiveTag(request, "0");
		
		if (found)
		{		
			String[] gridIds={"actualBerthingDtl_grid_id"};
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
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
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

		if (actn != null) {
			bean = ((ActualBerthingAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		ControllerUtil.setAuditInfo(request, bean);
		
		// Detail
		
		ArrayList ActualBerthingDtlList = ControllerUtil.multiEntryCollectAll("actualBerthingDtl_grid_id",request);// M.E. ************************
		bean.setActualBerthingDTL(ActualBerthingDtlList);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Actual Berthing Added Successfully");
			} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((ActualBerthingAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return show( request,
				 response, actn); // Forward name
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
	
	@SuppressWarnings("unchecked")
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
		
		ArrayList ActualBerthingDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getActualBerthingDTL().toArray(), ActualBerthingDtlEBean.class.getName());
		
		ret.setActualBerthingDTL(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"actualBerthingDtl_grid_id",ActualBerthingDtlList,ActualBerthingDtlEBean.class.getName());
			((ActualBerthingAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("actualBerthingDtl_grid_id", request, ActualBerthingDtlList,actn);// M.E. ************************
		
		//////////////////////////////////For Movement Plan and Cargo Detail/////////////////////////////////////////////////
		
		Object obList=objLocalRemote.populateCargoDtl(pkValArry[1]);
		
		//ArrayList<Object> movementlist=(ArrayList<Object>) obList[0];
		ArrayList<ActualBerthingHdrEBean> cargolist=(ArrayList<ActualBerthingHdrEBean>) obList;
		
//		if (movementlist != null) 
//		{
//			
//			ControllerUtil.setShowPageGridData(request,"actualBerthingDtl_grid_id",movementlist,ActualBerthingDtlEBean.class.getName());
//			
//		}	
//		ControllerUtil.multiEntryArrangeAll("actualBerthingDtl_grid_id", request, movementlist,actn);// M.E. ************************
		
		
		if (cargolist != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,ActualBerthingHdrEBean.class.getName());
			
		}	
		ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
		
		//////////////////////////////////For Movement Plan and Cargo Detail/////////////////////////////////////////////////
				
		///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////

//		int count=Integer.parseInt(objLocalRemote.readOnlyDtl(pkValArry[0]).toString());
//		if(count>0)
//			{
//			ControllerUtil.enableViewMode(request);
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//			ControllerUtil.setPageErrorMessage(request,"Vessel is Already Endorsed");
//			}
//		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	
	///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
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
			bean = ((ActualBerthingAction) actn).getBean();
		}
		ActualBerthingHdrEBean oldBean = (ActualBerthingHdrEBean) objLocalRemote.getByPK(bean.getVessel_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		// Actual Berthing Details
		
		ArrayList ActualBerthingDtlList = ControllerUtil.multiEntryCollectAll("actualBerthingDtl_grid_id",request);// M.E. ************************
		bean.setActualBerthingDTL(ActualBerthingDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Berthing Added Successfully");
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
	
	private ActualBerthingDtlEBean actualBerthingDtlBean;
	
	

	public ActualBerthingDtlEBean getActualBerthingDtlBean() {
		return actualBerthingDtlBean;
	}

	public void setActualBerthingDtlBean(ActualBerthingDtlEBean actualBerthingDtlBean) {
		this.actualBerthingDtlBean = actualBerthingDtlBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForActualBerthingDtlOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForActualBerthingDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForActualBerthingDtl(request,response,actn);
		return ret;
		
	}
	 
	/*********************************************************************
	*
	* Method Name:			onOkClickForActualBerthingDtlOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForActualBerthingDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForActualBerthingDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForActualBerthingDtl
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForShipCertificateOnAddPage() and onOkClickForShipCertificateOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForActualBerthingDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		actualBerthingDtlBean = ((ActualBerthingAction) actn).getActualBerthingDtlBean();
		bean=((ActualBerthingAction) actn).getBean();
		
/////////////////////////////// Data with latest sl no can be modified only ///////////////////////////////
		
		int maxSlNo = objLocalRemote.getMaxShiftingSrlNo(actualBerthingDtlBean.getVessel_no());
		
		try {
			int slNo=Integer.parseInt(actualBerthingDtlBean.getShifting_sl_no());
//			if(maxSlNo==slNo)
//			{
				ControllerUtil.multiEntryAddEdit(actn,actualBerthingDtlBean,"actualBerthingDtl_grid_id",request,ActualBerthingDtlEBean.class.getName(),null,null,null);// M.E.
				((ActualBerthingAction) actn).setActualBerthingDtlBean(null);
				ControllerUtil.setActiveTag(request, "0");
//			}
//			else
//			{
//				ControllerUtil.setPageErrorMessage(request, "Previous Berthing Information can not be modified");
//			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			
			ControllerUtil.multiEntryAddEdit(actn,actualBerthingDtlBean,"actualBerthingDtl_grid_id",request,ActualBerthingDtlEBean.class.getName(),null,null,null);// M.E.
			((ActualBerthingAction) actn).setActualBerthingDtlBean(null);
			ControllerUtil.setActiveTag(request, "0");
		}
		
		
		String gridIds[]={"actualBerthingDtl_grid_id"};
		String ebeanClassName[]={ActualBerthingDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
/////////////////////////////// Data with latest sl no can be modified only ///////////////////////////////
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForActualBerthingDtlOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForActualBerthingDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////

			int count=Integer.parseInt(objLocalRemote.readOnlyDtl(bean.getVessel_no()).toString());
			if(count>0)
				{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				}
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
		
		return onGridClickForActualBerthingDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForActualBerthingDtlOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForActualBerthingDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForActualBerthingDtl(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForActualBerthingDtl
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForActualBerthingDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((ActualBerthingAction)actn).getActualBerthingDtlBean(), "actualBerthingDtl_grid_id", "bean", "actualBerthingDtlBean", request);

		ControllerUtil.setActiveTag(request, "0");
		
//		String vesselNo = ((ActualBerthingAction)actn).getActualBerthingDtlBean().getVessel_no();
		
//		if(vesselNo != null && vesselNo.length() > 0)
//		{
//			ActualBerthingHdrEBean ret = (ActualBerthingHdrEBean) objLocalRemote.getByPK(vesselNo);
//		}
		
		String[] gridIds={"actualBerthingDtl_grid_id"};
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

		ControllerUtil.multiEntryDelete(actn, ActualBerthingDtlEBean.class, "actualBerthingDtl_grid_id", "bean", request);//M.E.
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
	
	@SuppressWarnings("unchecked")
	public String populateMovementPlanandCargoDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((ActualBerthingAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		String[] params={bean.getVessel_no(),bean.getCalinv_vcn(),bean.getMeetingDt_s(),bean.getMeetingAmendNo(),bean.getPlanSlNo(),zoneId};
		
		Object[] obList=(Object[]) objLocalRemote.populateMovementPlanandCargoDtl(params);
	
	//ArrayList<Object> list = (ArrayList<Object>)objLocalRemote.populateMovementPlanDtl(bean.getVessel_no());
	
	ArrayList<Object> movementlist=(ArrayList<Object>) obList[0];
	ArrayList<ActualBerthingHdrEBean> cargolist=(ArrayList<ActualBerthingHdrEBean>) obList[1];
	
	if (movementlist != null) 
	{
		
		ControllerUtil.setShowPageGridData(request,"actualBerthingDtl_grid_id",movementlist,ActualBerthingDtlEBean.class.getName());
		
	}	
	ControllerUtil.multiEntryArrangeAll("actualBerthingDtl_grid_id", request, movementlist,actn);// M.E. ************************
	
	
	if (cargolist != null) 
	{
		
		ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,ActualBerthingHdrEBean.class.getName());
		
	}	
	ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
	
	
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	return "add";
	}
	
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
				al.add("ActualBerthing Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Actual Berthing");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		
		return show(request,response,actn);
	}
	
////////////////////////////Delete For Detail : Starts ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteActualBerthingDtl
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
		ControllerUtil.multiEntryDelete(actn, BerthPlanningDtlEBean.class, "actualBerthingDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteActualBerthingDtl(pkValArry);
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
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVslNo(new Object[]{params,zoneId});
		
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
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.fromLocation(params);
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
	
}






