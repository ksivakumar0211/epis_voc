package controller.vessel.transaction.actualShifting;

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
import model.vessel.transaction.actualBerthing.BerthProgrammeDtlEBean;
import model.vessel.transaction.actualShifting.IActualShiftingSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class ActualShiftingAction extends CommonActionHandler{
	
private static final long serialVersionUID = 1L;
	
	IActualShiftingSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Vessel Shifting.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Vessel Shifting.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Shifting.Show";
	private static final String VIEW_PAGE_NAME="Vessel.Transaction.Vessel Shifting.View";
	
	private ArrayList<CntCombo> movementPurposeFlagDesc;
	private ArrayList<CntCombo> berthTypeFlagDesc;
	private ArrayList<CntCombo> movementTypeDesc;
	
	private ActualBerthingHdrEBean bean;
	
	public ActualShiftingAction() {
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
	
	private IActualShiftingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ActualShiftingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IActualShiftingSBeanGeneric) obj;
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
		
		if (vTask != null && vTask.equals("onOkClickForActualShiftingDtlOnEditPage"))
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
			bean = ((ActualShiftingAction) actn).getBean();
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
			
			//Validation For atleast One Detail//
			
			if(bean.getVessel_no()!= null)
			{				
				try {
					@SuppressWarnings("rawtypes")
					ArrayList shiftingList = ControllerUtil.multiEntryCollectAll("actualShiftingDtl_grid_id",request);
					
					if(shiftingList.size() <= 0)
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
			String[] gridIds={"actualShiftingDtl_grid_id"};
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
	* Method Name:			validateActualShiftingDtlForAddEdit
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
			actualShiftingDtlBean = ((ActualShiftingAction) actn).getActualShiftingDtlBean();
		}
		//////////////////Previous Shifting Information can not be modified:starts////////////////////////
		try {
			int maxSlNo = objLocalRemote.getMaxShiftingSrlNo(bean.getVessel_no());
			int maxShiftSlNo=0;
			
			ArrayList detailList =ControllerUtil.multiEntryCollectAll("actualShiftingDtl_grid_id",request);
			for(int i=0;i<detailList.size();i++)
			{
				ActualBerthingDtlEBean detail=(ActualBerthingDtlEBean) detailList.get(i);
				int no=Integer.parseInt(detail.getShifting_sl_no());
				if(no > maxShiftSlNo)
					maxShiftSlNo=no;
				
			}
			int slNo=Integer.parseInt(actualShiftingDtlBean.getShifting_sl_no());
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
			if(!request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_actualShiftingDtl_grid_id").equalsIgnoreCase("null"))
			{
				if(maxShiftSlNo > slNo)
				{
					ControllerUtil.setPageErrorMessage(request, "Previous Shifting Information can not be modified");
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
		if (actualShiftingDtlBean != null)
		{
			
			chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getLoc_cd_from(),"Berth From","M");
			if (chkFldErrMsg != null) {				
				addFieldError("actualShiftingDtlBean.loc_cd_from",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getLoc_cd_to(),"Berth To","M");
			if (chkFldErrMsg != null) {				
				addFieldError("actualShiftingDtlBean.loc_cd_to",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getActual_time_in(),"Secured Date & Time","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("actualShiftingDtlBean.actual_time_in_s",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getActual_time_out(),"Vacated Date & Time","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("actualShiftingDtlBean.actual_time_out_s",chkFldErrMsg);
				found = true;
			}
			
			if (actualShiftingDtlBean.getBerthType().equals("P") || actualShiftingDtlBean.getBerthType().equals("O")) 
			{
				chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getRef_vessel_no(),"Referrence Vessel No","M");
				if (chkFldErrMsg != null) {				
					addFieldError("actualShiftingDtlBean.ref_vessel_no",chkFldErrMsg);
					found = true;
				}
			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getMovement_type_flag(),"Movement Type","M");
//			if (chkFldErrMsg != null) {				
//				addFieldError("actualShiftingDtlBean.movement_type_flag",chkFldErrMsg);
//				found = true;
//			}
	
			chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getBollard_from(),"Bollard From","PI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("actualShiftingDtlBean.bollard_from",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(actualShiftingDtlBean.getBollard_to(),"Bollard To","PI#5");
			if (chkFldErrMsg != null) {				
				addFieldError("actualShiftingDtlBean.bollard_to",chkFldErrMsg);
				found = true;
			}
			
			
			if(actualShiftingDtlBean.getActual_time_out() != null && actualShiftingDtlBean.getActual_time_in() != null)
			{
				if (actualShiftingDtlBean.getActual_time_in().compareTo(actualShiftingDtlBean.getActual_time_out())<=0) 
				{
					addFieldError("actualShiftingDtlBean.actual_time_in_s","Berthed Date & Time should be greater than Vacated Date & Time");
					found = true;
				}
			}
////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record:Starts ///////////////////////////////////////////
			
	@SuppressWarnings("rawtypes")
	ArrayList actualShiftingList = ControllerUtil.multiEntryCollectAll("actualShiftingDtl_grid_id", request);
	int size = actualShiftingList.size();
	String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_actualShiftingDtl_grid_id");
//	if (size > 1) {
		ActualBerthingDtlEBean actualShiftingDtl = new ActualBerthingDtlEBean();
		if(lpk.equals("null"))
		{
		
			if (size >= 1) {
				actualShiftingDtl = (ActualBerthingDtlEBean) actualShiftingList
						.get(size - 1);
				Date actualTimeOut = actualShiftingDtl.getActual_time_out();
				Date actualTimeIn = actualShiftingDtl.getActual_time_in();
				if (actualShiftingDtl.getActual_time_out() != null
						&& actualShiftingDtlBean.getActual_time_in() != null
						&& actualTimeOut != null) {
					//if (actualShiftingDtlBean.getActual_time_out().compareTo(actualTimeIn) > 0) {
					if (actualShiftingDtlBean.getActual_time_out().before(
							actualTimeIn)) {
						addFieldError(
								"actualShiftingDtlBean.actual_time_out_s",
								"Underway Date & Time should be greater than or equal Previous Berthed Date & Time");
						found = true;
					}
				}
			}
		}
	else
	{
		if (size > 1) {
			actualShiftingDtl = (ActualBerthingDtlEBean) actualShiftingList
					.get(size - 2);
			Date actualTimeOut = actualShiftingDtl.getActual_time_out();
			Date actualTimeIn = actualShiftingDtl.getActual_time_in();
			if (actualShiftingDtl.getActual_time_out() != null
					&& actualShiftingDtlBean.getActual_time_in() != null
					&& actualTimeOut != null) {
				//if (actualShiftingDtlBean.getActual_time_out().compareTo(actualTimeIn) > 0) {
				if (actualShiftingDtlBean.getActual_time_out().before(
						actualTimeIn)) {
					addFieldError(
							"actualShiftingDtlBean.actual_time_out_s",
							"Underway Date & Time should be greater than or equal Previous Berthed Date & Time");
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
			String[] gridIds={"actualShiftingDtl_grid_id"};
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
		
		ArrayList ActualBerthingDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getActualBerthingDTL().toArray(), ActualBerthingDtlEBean.class.getName());
		
		ret.setActualBerthingDTL(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"actualShiftingDtl_grid_id",ActualBerthingDtlList,ActualBerthingDtlEBean.class.getName());
			((ActualShiftingAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("actualShiftingDtl_grid_id", request, ActualBerthingDtlList,actn);// M.E. ************************
		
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
		ArrayList shiftingList = ControllerUtil.multiEntryCollectAll("actualShiftingDtl_grid_id",request);
		int size=shiftingList.size();
		
		if (size>0) {
			ActualBerthingDtlEBean shiftingDtl = new ActualBerthingDtlEBean();
			shiftingDtl = (ActualBerthingDtlEBean) shiftingList.get(size - 1);
			Date actualTimeOut = shiftingDtl.getActual_time_out();
			Date actualTimeIn = shiftingDtl.getActual_time_in();
			ActualBerthingDtlEBean actualShiftDtlBean = new ActualBerthingDtlEBean();
			if (actualTimeIn != null) {
				actualShiftDtlBean.setActual_time_out(actualTimeIn);
			}
			//		else if(actualTimeIn!=null)
			//		{
			//			actualShiftDtlBean.setActual_time_in(actualTimeIn);
			//		}
			((ActualShiftingAction) actn)
					.setActualShiftingDtlBean(actualShiftDtlBean);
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
			bean = ((ActualShiftingAction) actn).getBean();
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
			bean = ((ActualShiftingAction) actn).getBean();
		}
		ActualBerthingHdrEBean oldBean = (ActualBerthingHdrEBean) objLocalRemote.getByPK(bean.getVessel_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		// Actual Berthing Details
		
		ArrayList ActualBerthingDtlList = ControllerUtil.multiEntryCollectAll("actualShiftingDtl_grid_id",request);// M.E. ************************
		bean.setActualBerthingDTL(ActualBerthingDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Shifting Added Successfully");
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
	
	private ActualBerthingDtlEBean actualShiftingDtlBean;
	
	

	public ActualBerthingDtlEBean getActualShiftingDtlBean() {
		return actualShiftingDtlBean;
	}

	public void setActualShiftingDtlBean(ActualBerthingDtlEBean actualShiftingDtlBean) {
		this.actualShiftingDtlBean = actualShiftingDtlBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForActualShiftingDtlOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForActualShiftingDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForActualShiftingDtl(request,response,actn);
		return ret;
		
	}
	 
	/*********************************************************************
	*
	* Method Name:			onOkClickForActualShiftingDtlOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForActualShiftingDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForActualShiftingDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForActualShiftingDtl
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForShipCertificateOnAddPage() and onOkClickForShipCertificateOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForActualShiftingDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		actualShiftingDtlBean = ((ActualShiftingAction) actn).getActualShiftingDtlBean();
		bean=((ActualShiftingAction) actn).getBean();
		String pgNm=ControllerUtil.multiEntryGetForward(request);
/////////////////////////////// Data with latest sl no can be modified only ///////////////////////////////
		Date actualTimeOut=actualShiftingDtlBean.getActual_time_out();//For Underway Date & Time = Berthed Date & Time of prev record
		Date actualTimeIn=actualShiftingDtlBean.getActual_time_in();//For Underway Date & Time = Berthed Date & Time of prev record
		
		try {
			int maxSlNo = objLocalRemote.getMaxShiftingSrlNo(bean.getVessel_no());
			int maxShiftSlNo=0;
			
			ArrayList detailList =ControllerUtil.multiEntryCollectAll("actualShiftingDtl_grid_id",request);
			for(int i=0;i<detailList.size();i++)
			{
				ActualBerthingDtlEBean detail=(ActualBerthingDtlEBean) detailList.get(i);
				int no=Integer.parseInt(detail.getShifting_sl_no());
				if(no > maxShiftSlNo)
					maxShiftSlNo=no;
				
			}
			int slNo=Integer.parseInt(actualShiftingDtlBean.getShifting_sl_no());
			if(request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_actualShiftingDtl_grid_id").equalsIgnoreCase("null"))
			{
//				if(maxShiftSlNo != slNo)
//				{
					ControllerUtil.multiEntryAddEdit(actn,actualShiftingDtlBean,"actualShiftingDtl_grid_id",request,ActualBerthingDtlEBean.class.getName(),null,null,null);
			
					((ActualShiftingAction) actn).setActualShiftingDtlBean(null);

					ControllerUtil.setActiveTag(request, "0");
//				}
//				else
//				{
//					ControllerUtil.setPageErrorMessage(request, "Previous Shifting Information can not be modified");
//				}
			}
			else if(!request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_actualShiftingDtl_grid_id").equalsIgnoreCase("null"))
			{
				if(maxShiftSlNo > slNo)
				{

					ControllerUtil.setPageErrorMessage(request, "Previous Shifting Information can not be modified");
				}
				else
				{
					ControllerUtil.multiEntryAddEdit(actn,actualShiftingDtlBean,"actualShiftingDtl_grid_id",request,ActualBerthingDtlEBean.class.getName(),null,null,null);
					
					((ActualShiftingAction) actn).setActualShiftingDtlBean(null);

					ControllerUtil.setActiveTag(request, "0");
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
			
				try {
					ControllerUtil.multiEntryAddEdit(actn,actualShiftingDtlBean,"actualShiftingDtl_grid_id",request,ActualBerthingDtlEBean.class.getName(),null,null,null);
					((ActualShiftingAction) actn).setActualShiftingDtlBean(null);
					ControllerUtil.setActiveTag(request, "0");
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
		}
		////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record ///////////////////////////////////////////
		
			ActualBerthingDtlEBean actualShiftDtlBean=new ActualBerthingDtlEBean();
			if(actualTimeIn!=null)
			{
			actualShiftDtlBean.setActual_time_out(actualTimeIn);
			}
			
//			else if(actualTimeIn!=null)
//			{
//			actualShiftDtlBean.setActual_time_in(actualTimeIn);
//			}
			((ActualShiftingAction) actn).setActualShiftingDtlBean(actualShiftDtlBean);
		////////////////////////////////////////////////Underway Date & Time = Berthed Date & Time of prev record ///////////////////////////////////////////
		
			String[] gridIds={"actualShiftingDtl_grid_id"};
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
	* Method Name:			onGridClickForActualShiftingDtlOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForActualShiftingDtlOnEditPage(HttpServletRequest request,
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
				
		return onGridClickForActualShiftingDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForActualShiftingDtlOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForActualShiftingDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForActualShiftingDtl(request,response,actn);
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForActualShiftingDtl
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForActualShiftingDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((ActualShiftingAction)actn).getActualShiftingDtlBean(), "actualShiftingDtl_grid_id", "bean", "actualShiftingDtlBean", request);

		ControllerUtil.setActiveTag(request, "0");
		
		String vesselNo = ((ActualShiftingAction)actn).getActualShiftingDtlBean().getVessel_no();
		
		if(vesselNo != null && vesselNo.length() > 0)
		{
			ActualBerthingHdrEBean ret = (ActualBerthingHdrEBean) objLocalRemote.getByPK(vesselNo);
		}
		
		String[] gridIds={"actualShiftingDtl_grid_id"};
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
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("actualShiftingDtl_grid_id",request);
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
		try {
			ControllerUtil.setLookupResult(request, response, ret, BerthProgrammeDtlEBean.class.getName());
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


