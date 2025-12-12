package controller.vessel.transaction.berthPlanning;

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
import model.vessel.transaction.berthPlanning.BerthPlanningDtlEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningHdrEBean;
import model.vessel.transaction.berthPlanning.IBerthPlanningSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;



public class BerthPlanningAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	IBerthPlanningSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Manual Berthing Program.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Manual Berthing Program.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Manual Berthing Program.Show";
	
	private ArrayList<CntCombo> movementPurposeFlagDesc;
	private ArrayList<CntCombo> berthTypeFlagDesc;
	private ArrayList<CntCombo> movementTypeDesc;
	private ArrayList<CntCombo> movementTypeFlagDesc;
	
	private BerthPlanningHdrEBean bean;
	
	public BerthPlanningAction() {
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
		//movementPurposeFlagDesc.add(new CntCombo("O", "Outsting"));
		
		berthTypeFlagDesc = new ArrayList<CntCombo>();
		berthTypeFlagDesc.add(new CntCombo("N", "Normal"));
		berthTypeFlagDesc.add(new CntCombo("P", "Priority"));
		berthTypeFlagDesc.add(new CntCombo("O", "Ousting Priority"));
		//berthTypeFlagDesc.add(new CntCombo("C", "Cold Move"));
		
		movementTypeFlagDesc = new ArrayList<CntCombo>();
		movementTypeFlagDesc.add(new CntCombo("H", "Hot Move"));
		movementTypeFlagDesc.add(new CntCombo("C", "Cold Move"));
		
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
	
	private IBerthPlanningSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BerthPlanningSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBerthPlanningSBeanGeneric) obj;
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
		
		if (vTask != null && vTask.equals("onOkClickForBerthPlanningDtlOnAddPage"))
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
		
		if (vTask != null && vTask.equals("onOkClickForBerthPlanningDtlOnEditPage"))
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
			bean = ((BerthPlanningAction) actn).getBean();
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
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDraft_aft_meter(),"Draft Aft(mts)","MPF#4,2");
			if (chkFldErrMsg != null)
			{				
				addFieldError("bean.draft_aft_meter",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getDraft_fwd_meter(),"Draft Fwd (mts)","MPF#4,2");
			if (chkFldErrMsg != null)
			{				
				addFieldError("bean.draft_fwd_meter",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLoa_meter(),"LOA","PF#6,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.loa_meter",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAir_draft(),"Air Draft (mts)","PF#4,2");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.air_draft",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGrt(),"GRT","PF#10,3");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.grt",chkFldErrMsg);
				found = true;
			}
			
//////////////////////Validation For atleast One Detail Starts//////////////////////
			
			if(bean.getVessel_no()!= null)
			{				
				try {
					@SuppressWarnings("rawtypes")
					ArrayList berthDtlList = ControllerUtil.multiEntryCollectAll("berthPlanningDtl_grid_id",request);
					
					if(berthDtlList.size() <= 0)
					{
						if(bean.getVessel_no() == null || bean.getVessel_no().length() <= 0)
						{
							ControllerUtil.setActiveTag(request, "0");
						}
						else
						{
						   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Movement Plan Detail");
											
						   ControllerUtil.setActiveTag(request, "1");
						   found = true;
						}
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
//////////////////////Validation For atleast One Detail Ends//////////////////////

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
			String[] gridIds={"berthPlanningDtl_grid_id"};
			String[] ebeanClassName={BerthPlanningDtlEBean.class.getName()};
			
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
	* Method Name:			validateBerthPlanningDtlForAddEdit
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
	//	boolean nan = false;
		String chkFldErrMsg = null;
		if (actn != null)
		{
			berthPlanningDtlBean = ((BerthPlanningAction) actn).getBerthPlanningDtlBean();
		}
		// validations for Previous Shifting Information can not be modified : starts //
		try {
			int maxShiftSlNo = objLocalRemote.getMaxShiftSrlNo(berthPlanningDtlBean.getVessel_no());
			int maxPlanSlNo = objLocalRemote.getMaxBerthPlanningSrlNo(berthPlanningDtlBean.getVessel_no());
			int slNo=Integer.parseInt(berthPlanningDtlBean.getPlan_sl_no());
			if(maxPlanSlNo!=slNo)
			{
				ControllerUtil.setPageErrorMessage(request, "Previous Shifting Information can not be modified");
				found=false;
				ControllerUtil.setActiveTag(request, "1");
				return null;
				
			}
			else if(maxShiftSlNo==slNo)
			{
				ControllerUtil.setPageErrorMessage(request, "Actual Shifting Information can not be modified");
				found=false;
				ControllerUtil.setActiveTag(request, "1");
				return null;
				
			}
			} catch (Exception e) {
			
			}
		// validations for Previous Shifting Information can not be modified : ends //
		if (berthPlanningDtlBean != null)
		{
			
			chkFldErrMsg = ValidateUtil.chkFld(berthPlanningDtlBean.getLoc_cd_from(),"Berth From","M");
			if (chkFldErrMsg != null) {				
				addFieldError("berthPlanningDtlBean.loc_cd_from",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(berthPlanningDtlBean.getLoc_cd_to(),"Berth To","M");
			if (chkFldErrMsg != null) {				
				addFieldError("berthPlanningDtlBean.loc_cd_to",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(berthPlanningDtlBean.getPlan_time_in(),"Secured Date & Time","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("berthPlanningDtlBean.plan_time_in_s",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(berthPlanningDtlBean.getPlan_time_out(),"Vacated Date & Time","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("berthPlanningDtlBean.plan_time_out_s",chkFldErrMsg);
				found = true;
			}
			
			
//			chkFldErrMsg = ValidateUtil.chkFld(berthPlanningDtlBean.getBollard_from(),"Bollard From","MPI#5");
//			if (chkFldErrMsg != null) {				
//				addFieldError("berthPlanningDtlBean.bollard_from",chkFldErrMsg);
//				found = true;
//			}
//			
//			chkFldErrMsg = ValidateUtil.chkFld(berthPlanningDtlBean.getBollard_to(),"Bollard To","MPI#5");
//			if (chkFldErrMsg != null) {				
//				addFieldError("berthPlanningDtlBean.bollard_to",chkFldErrMsg);
//				found = true;
//			}
			if(berthPlanningDtlBean.getPlan_time_out() != null && berthPlanningDtlBean.getPlan_time_in() != null)
			{
				if (berthPlanningDtlBean.getPlan_time_in().compareTo(berthPlanningDtlBean.getPlan_time_out())<=0) 
				{
					addFieldError("berthPlanningDtlBean.plan_time_in_s","Secured Date & Time should be greater than Vacated Date & Time.");
					found = true;
				}
			}
////////////////////////////////////////////////Vacated Date & Time = Secured Date & Time of prev record:Starts ///////////////////////////////////////////
			
	@SuppressWarnings("rawtypes")
	ArrayList berthPlanList = ControllerUtil.multiEntryCollectAll("berthPlanningDtl_grid_id", request);
	int size = berthPlanList.size();
	String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_berthPlanningDtl_grid_id");
//	if (size >= 1) {
	BerthPlanningDtlEBean berthPlanDtl = new BerthPlanningDtlEBean();
	if(lpk.equals("null"))
	{
	
		if (size > 1) {
			berthPlanDtl = (BerthPlanningDtlEBean) berthPlanList.get(size - 1);
			Date planTimeOut = berthPlanDtl.getPlan_time_out();
			Date planTimeIn = berthPlanDtl.getPlan_time_in();
			if (berthPlanDtl.getPlan_time_out() != null
					&& berthPlanDtl.getPlan_time_in() != null
					&& planTimeOut != null) {
				//if (berthPlanningDtlBean.getPlan_time_out().compareTo(planTimeIn) > 0) {
				if (berthPlanningDtlBean.getPlan_time_out().before(planTimeIn)) {
					addFieldError(
							"berthPlanningDtlBean.plan_time_out_s",
							"Vacated Date & Time should be greater than or equal Previous Secured Date & Time");
					found = true;
				}
			}
		}
	}
	else
	{
		if (size > 1) {
			berthPlanDtl = (BerthPlanningDtlEBean) berthPlanList.get(size - 2);
			Date planTimeOut = berthPlanDtl.getPlan_time_out();
			Date planTimeIn = berthPlanDtl.getPlan_time_in();
			if (berthPlanDtl.getPlan_time_out() != null
					&& berthPlanDtl.getPlan_time_in() != null
					&& planTimeOut != null) {
				//if (berthPlanningDtlBean.getPlan_time_out().compareTo(planTimeIn) > 0) {
				if (berthPlanningDtlBean.getPlan_time_out().before(planTimeIn)) {
					addFieldError(
							"berthPlanningDtlBean.plan_time_out_s",
							"Vacated Date & Time should be greater than or equal Previous Secured Date & Time");
					found = true;
				}
			}
		}
	}
	
	//else if (berthPlanDtl.getPlan_time_in() != null && berthPlanningDtlBean.getPlan_time_in() != null) {
	//if (actualTimeIn.compareTo(berthPlanningDtlBean.getPlan_time_in()) > 0) {
	//addFieldError("berthPlanningDtlBean.plan_time_in_s","Secured Date & Time should be greater than Previous Secured Date & Time");
	//found = true;
	//}
	//}
//	}

////////////////////////////////////////////////Vacated Date & Time = Secured Date & Time of prev record:Ends ///////////////////////////////////////////

//////////////////////validation for "only one movement detail is allowed":starts ////////////////////////
					
		//	if(bean.getVessel_no()!= null)
		//	{				
		//		try {
		//			@SuppressWarnings("rawtypes")
		//			ArrayList berthDtlList = ControllerUtil.multiEntryCollectAll("berthPlanningDtl_grid_id",request);
		//			String dtlid= request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_berthPlanningDtl_grid_id");
		//			if(pageName.equals("add"))
		//			{
		//				if(berthDtlList.size() == 1 && dtlid.equals("null"))
		//					{
		//						ControllerUtil.setPageErrorMessage(request, "Can't Submit, Only One Movement Plan Detail Can be Submitted");
		//						ControllerUtil.setActiveTag(request, "1");
		//						found = true;
		//					}
		//				else
		//					{
		//						if(berthPlanningDtlBean.getVessel_no() == null || berthPlanningDtlBean.getVessel_no().length() <= 0)
		//						{
		//							ControllerUtil.setActiveTag(request, "0");
		//						}
		//					}
		//			}
		//			if(pageName.equals("edit"))
		//			{
		//				if(berthPlanningDtlBean.getPlan_sl_no()==null || berthPlanningDtlBean.getPlan_sl_no().length() <= 0)
		//					{
		//						ControllerUtil.setPageErrorMessage(request, "Can't Submit, Only One Movement Plan Detail Can be Submitted");
		//						ControllerUtil.setActiveTag(request, "1");
		//						found = true;
		//					}
		//				else
		//				{
		//					if(berthPlanningDtlBean.getVessel_no() == null || berthPlanningDtlBean.getVessel_no().length() <= 0)
		//					{
		//						ControllerUtil.setActiveTag(request, "0");
		//					}
		//				}
		//			}
		//		} catch (Exception e) {
		//			// TODO Auto-generated catch block
		//			e.printStackTrace();
		//		}
		//	}
//////////////////////validation for "only one movement detail is allowed":ends ////////////////////////
		
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if (found)
		{		
			String[] gridIds={"berthPlanningDtl_grid_id"};
			String[] ebeanClassName={BerthPlanningDtlEBean.class.getName()};
			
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
	
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselTypeNm= request.getParameter("vesselTypeNm_rs");
		String calinvVcn= request.getParameter("calinv_vcn_rs");
		String mvMtDesc= request.getParameter("mvMtDesc_rs");
		String vesselNm = request.getParameter("vesselNm_rs");
		String agentNm= request.getParameter("agentNm_rs");
		String expectedDateOfArrival_s= request.getParameter("expectedDateOfArrival_s_rs");
		String expectedDateOfDept_s= request.getParameter("expectedDateOfArrival_s_rs");
		String grt= request.getParameter("grt_rs");
		String loa= request.getParameter("loa_meter_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				vesselTypeNm,
				calinvVcn,
				mvMtDesc,
				vesselNm,
				agentNm,
				expectedDateOfArrival_s,
				expectedDateOfDept_s,
				grt,
				loa,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BerthPlanningHdrEBean.class.getName());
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
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((BerthPlanningAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
	//	String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		ControllerUtil.setAuditInfo(request, bean);
		
		// Detail
		
		ArrayList berthPlanningDtlList = ControllerUtil.multiEntryCollectAll("berthPlanningDtl_grid_id",request);// M.E. ************************
		bean.setBerthPlanningDTL(berthPlanningDtlList);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Manual Berthing Program Added Successfully");
			} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((BerthPlanningAction) actn).setBean(null);
		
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
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		BerthPlanningHdrEBean ret = (BerthPlanningHdrEBean) objLocalRemote.getByPK(strPKs);
		
		ArrayList berthPlanningDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getBerthPlanningDTL().toArray(), BerthPlanningDtlEBean.class.getName());
		
		ret.setBerthPlanningDTL(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"berthPlanningDtl_grid_id",berthPlanningDtlList,BerthPlanningDtlEBean.class.getName());
			((BerthPlanningAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("berthPlanningDtl_grid_id", request, berthPlanningDtlList,actn);// M.E. ************************
		
		//////////////////////////////////For Cargo Detail/////////////////////////////////////////////////
		
		ArrayList<BerthPlanningHdrEBean> list = (ArrayList<BerthPlanningHdrEBean>)objLocalRemote.populateCargoDtl(bean.getCalinv_vcn());
		
		if (list != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",list,BerthPlanningHdrEBean.class.getName());
			
		}
		//////////////////////////////////For Cargo Detail/////////////////////////////////////////////////
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
////////////////////////////////////////////////Vacated Date & Time = Secured Date & Time of prev record ///////////////////////////////////////////
		ArrayList planShiftingList = ControllerUtil.multiEntryCollectAll("berthPlanningDtl_grid_id",request);
		int size=planShiftingList.size();
		BerthPlanningDtlEBean planShiftingDtl=new BerthPlanningDtlEBean();
		planShiftingDtl=(BerthPlanningDtlEBean)planShiftingList.get(size-1);
	//	Date planTimeOut=planShiftingDtl.getPlan_time_out();
		Date planTimeIn=planShiftingDtl.getPlan_time_in();
		BerthPlanningDtlEBean berthPlanDtlBean=new BerthPlanningDtlEBean();
		if(planTimeIn!=null)
		{
			berthPlanDtlBean.setPlan_time_out(planTimeIn);
		}
//		else if(planTimeIn!=null)
//		{
//			berthPlanDtlBean.setPlan_time_in(planTimeIn);
//		}
		((BerthPlanningAction) actn).setBerthPlanningDtlBean(berthPlanDtlBean);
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
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		if (actn != null)
		{
			bean = ((BerthPlanningAction) actn).getBean();
		}
		BerthPlanningHdrEBean oldBean = (BerthPlanningHdrEBean) objLocalRemote.getByPK(bean.getVessel_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		// Berth Planning Details
		
		ArrayList berthPlanningDtlList = ControllerUtil.multiEntryCollectAll("berthPlanningDtl_grid_id",request);// M.E. ************************
		bean.setBerthPlanningDTL(berthPlanningDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Manual Berthing Program Modified Successfully");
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
	
	private BerthPlanningDtlEBean berthPlanningDtlBean;
	
	

	public BerthPlanningDtlEBean getBerthPlanningDtlBean() {
		return berthPlanningDtlBean;
	}

	public void setBerthPlanningDtlBean(BerthPlanningDtlEBean berthPlanningDtlBean) {
		this.berthPlanningDtlBean = berthPlanningDtlBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForBerthPlanningDtlOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForBerthPlanningDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForBerthPlanningDtl(request,response,actn);
		return ret;
		
	}
	 
	/*********************************************************************
	*
	* Method Name:			onOkClickForBerthPlanningDtlOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForBerthPlanningDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
//////////////////////////////FOR AMENDMENT/////////////////////////////////
		berthPlanningDtlBean = ((BerthPlanningAction) actn).getBerthPlanningDtlBean();
		String amendNo=berthPlanningDtlBean.getPlan_sl_amd_no();
		
		int amd=0;
		try {
			amd = Integer.parseInt(amendNo);
			amd++;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		berthPlanningDtlBean.setPlan_sl_amd_no(Integer.toString(amd));
//////////////////////////////FOR AMENDMENT/////////////////////////////////
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForBerthPlanningDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForBerthPlanningDtl
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForShipCertificateOnAddPage() and onOkClickForShipCertificateOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	private String onOkClickForBerthPlanningDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		berthPlanningDtlBean = ((BerthPlanningAction) actn).getBerthPlanningDtlBean();
		bean=((BerthPlanningAction) actn).getBean();
		
		try {
			int maxSlNo = objLocalRemote.getMaxBerthPlanningSrlNo(berthPlanningDtlBean.getVessel_no());
			int slNo = Integer.parseInt(berthPlanningDtlBean.getPlan_sl_no());
			
			// validation:Previous Shifting Information can not be modified:starts
			 if(maxSlNo==slNo)
			 {
				 ControllerUtil.multiEntryAddEdit(actn, berthPlanningDtlBean,"berthPlanningDtl_grid_id", request,BerthPlanningDtlEBean.class.getName(), null, null, null);
			
				((BerthPlanningAction) actn).setBerthPlanningDtlBean(null);
			
				ControllerUtil.setActiveTag(request, "1");
			 }
			 else
			 {
			 ControllerUtil.setPageErrorMessage(request, "Previous Shifting Information can not be modified");
			 }
			// validation:Previous Shifting Information can not be modified:ends
		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
		
			try {
				ControllerUtil.multiEntryAddEdit(actn, berthPlanningDtlBean, "berthPlanningDtl_grid_id", request,
						BerthPlanningDtlEBean.class.getName(), null, null, null);
				((BerthPlanningAction) actn).setBerthPlanningDtlBean(null);
				ControllerUtil.setActiveTag(request, "1");
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
	// Vacated Date & Time = Secured Date & Time of prev record
		ArrayList planShiftingList = ControllerUtil.multiEntryCollectAll("berthPlanningDtl_grid_id",request);
		if(planShiftingList.size()>0)
		{
		int size=planShiftingList.size();
		BerthPlanningDtlEBean planShiftingDtl=new BerthPlanningDtlEBean();
		planShiftingDtl=(BerthPlanningDtlEBean)planShiftingList.get(size-1);
		//	Date planTimeOut = planShiftingDtl.getPlan_time_out();
			Date planTimeIn = planShiftingDtl.getPlan_time_in();
			
			BerthPlanningDtlEBean berthPlanDtlBean = new BerthPlanningDtlEBean();
			
			if(planTimeIn!=null)
			{
				berthPlanDtlBean.setPlan_time_out(planTimeIn);
			}
//			else if (planTimeIn != null) {
//			berthPlanDtlBean.setPlan_time_in(planTimeIn);
//			}
			((BerthPlanningAction) actn).setBerthPlanningDtlBean(berthPlanDtlBean);
		}
	// Vacated Date & Time = Secured Date & Time of prev record
		String[] gridIds = { "berthPlanningDtl_grid_id" };
		String[] ebeanClassName = { BerthPlanningDtlEBean.class.getName() };

		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	/////////////////////////////// Data with latest sl no can be modified // only ///////////////////////////////

		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}
		

	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthPlanningDtlOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthPlanningDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForBerthPlanningDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthPlanningDtlOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthPlanningDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForBerthPlanningDtl(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthPlanningDtl
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	@SuppressWarnings("unused")
	public String onGridClickForBerthPlanningDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((BerthPlanningAction)actn).getBerthPlanningDtlBean(), "berthPlanningDtl_grid_id", "bean", "berthPlanningDtlBean", request);

		ControllerUtil.setActiveTag(request, "1");
		
		String vesselNo = ((BerthPlanningAction)actn).getBerthPlanningDtlBean().getVessel_no();
		
		if(vesselNo != null && vesselNo.length() > 0)
		{
			BerthPlanningHdrEBean ret = (BerthPlanningHdrEBean) objLocalRemote.getByPK(vesselNo);
					
			
		}
		
		String[] gridIds={"berthPlanningDtl_grid_id"};
		String[] ebeanClassName={BerthPlanningDtlEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForBerthPlanningDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Ship Certificate Tab
	*
	********************************************************************/
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridDeleteClickForBerthPlanningDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, BerthPlanningDtlEBean.class, "berthPlanningDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "BerthPlanningDtlEBean";
			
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
		
		ControllerUtil.setActiveTag(request, "1");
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
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String populateCargoDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((BerthPlanningAction) actn).getBean();
		}
		
	ArrayList<BerthPlanningHdrEBean> list = (ArrayList<BerthPlanningHdrEBean>)objLocalRemote.populateCargoDtl(bean.getCalinv_vcn());
	
	if (list != null) 
	{
		
		ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",list,BerthPlanningHdrEBean.class.getName());
		
	}	
	
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	return "add";
	}
	
	/*****************************Cargo Detail Ends*************************/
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
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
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
				al.add("Berth Planning Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Berth Planning");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		
		return show(request,response,actn);
	}
	
////////////////////////////Delete For Detail : Starts ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteBerthPlanningDtl
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteBerthPlanningDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, BerthPlanningDtlEBean.class, "berthPlanningDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteBerthPlanningDtl(pkValArry);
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
		
		ControllerUtil.setActiveTag(request, "1");
		
		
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
	
	@SuppressWarnings("unchecked")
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
	
	@SuppressWarnings({ "rawtypes", "unchecked", "unused" })
	public String fromLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//////////////////////////////locto = loc frm/////////////////////////////
		ArrayList planShiftingList = ControllerUtil.multiEntryCollectAll("berthPlanningDtl_grid_id",request);
		
		if(planShiftingList.size()>0)
		{
			int size=planShiftingList.size();
			BerthPlanningDtlEBean planShiftingDtl=new BerthPlanningDtlEBean();
			planShiftingDtl=(BerthPlanningDtlEBean)planShiftingList.get(size-1);
		
		//////////////////////////////locto = loc frm/////////////////////////////
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.fromLocation(planShiftingDtl.getLoc_cd_to());
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else if(planShiftingList.size()==0)
		{
			String params=request.getParameter("paramLists");
			String outerPortCode="LOC/65";
			
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.fromLocation(outerPortCode);
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		else
		{
			String params=request.getParameter("paramLists");
			
			
			ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.fromLocation(params);
			if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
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
	
	@SuppressWarnings("unchecked")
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
	
	public BerthPlanningHdrEBean getBean() {
		return bean;
	}

	public void setBean(BerthPlanningHdrEBean bean) {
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
	public ArrayList<CntCombo> getMovementTypeFlagDesc() {
		return movementTypeFlagDesc;
	}
	public void setMovementTypeFlagDesc(ArrayList<CntCombo> movementTypeFlagDesc) {
		this.movementTypeFlagDesc = movementTypeFlagDesc;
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
	
	@SuppressWarnings("unchecked")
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
	
}



