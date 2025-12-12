package controller.portOperation.transaction.wharfageForUnclaimedCargo;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementActualDetailEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementAssDetailEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementHeaderEBean;
import model.portOperation.transaction.wharfageForUnclaimedCargo.IWharfageForUnclaimedCargoSBeanGeneric;
import model.portOperation.transaction.wharfageForUnclaimedCargo.UnclaimBillApplNoVwEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class WharfageForUnclaimedCargoAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;
	IWharfageForUnclaimedCargoSBeanGeneric objLocalRemote = null;
	private WharfageEndorsementHeaderEBean bean;
	private WharfageEndorsementAssDetailEBean assDetailBean;
	private WharfageEndorsementActualDetailEBean actualDetailBean;
	
	private final String ADD_PAGE = "Port Operation.Transaction.Wharfage For Unclaimed Cargo.Add";
	private final String EDIT_PAGE = "Port Operation.Transaction.Wharfage For Unclaimed Cargo.Edit";
	private final String SHOW_PAGE = "Port Operation.Transaction.Wharfage For Unclaimed Cargo.Show";
	private final String VIEW_PAGE = "Port Operation.Transaction.Wharfage For Unclaimed Cargo.View";
	
	private ArrayList<CntCombo> applicationNameDesc;
	private ArrayList<CntCombo> ddCashChequeDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> tradeTypeDesc;
	private ArrayList<CntCombo> cargoCatagoryDesc;
	private ArrayList<CntCombo> hazardoiusDesc;
	
	public WharfageForUnclaimedCargoAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	public WharfageEndorsementHeaderEBean getBean() {
		return bean;
	}
	public void setBean(WharfageEndorsementHeaderEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/


	public String populateDropDown() {
		applicationNameDesc = new ArrayList<CntCombo>();
		ddCashChequeDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		tradeTypeDesc = new ArrayList<CntCombo>();
		cargoCatagoryDesc = new ArrayList<CntCombo>();
		hazardoiusDesc = new ArrayList<CntCombo>();
		
		applicationNameDesc.add(new CntCombo("IA_EA", "Import/Export Application")); 
		applicationNameDesc.add(new CntCombo("REQCOC", "Wharfage Charges"));
		
		ddCashChequeDesc.add(new CntCombo("D", "DD")); 
		ddCashChequeDesc.add(new CntCombo("C", "Cash"));
		ddCashChequeDesc.add(new CntCombo("Q", "Cheque"));
		
		statusFlagDesc.add(new CntCombo("D", "Draft")); 
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		tradeTypeDesc.add(new CntCombo("F", "Foreign")); 
		tradeTypeDesc.add(new CntCombo("C", "Costal"));
		
		cargoCatagoryDesc.add(new CntCombo("D", "Dry Bulk")); 
		cargoCatagoryDesc.add(new CntCombo("B", "Break Bulk"));
		cargoCatagoryDesc.add(new CntCombo("L", "Liquid Bulk"));
		
		hazardoiusDesc.add(new CntCombo("Y", "Yes")); 
		hazardoiusDesc.add(new CntCombo("N", "No"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentSBean
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/

	private IWharfageForUnclaimedCargoSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WharfageForUnclaimedCargoSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWharfageForUnclaimedCargoSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		ControllerUtil.setPageName(request, SHOW_PAGE);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		bean = new WharfageEndorsementHeaderEBean();
		bean.setService_code("S/26");
		bean.setService_code_name("WHARFAGE");
		ControllerUtil.setPageName(request, ADD_PAGE);
		return ControllerUtil.multiEntrySetForward(request, "add");
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null) {
			bean = ((WharfageForUnclaimedCargoAction) actn).getBean();
		}

		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		
		bean.setZone_id(zoneID);
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, bean);
		
		// Detail Part: Collecting detail values from Corresponding Grid
		
		ArrayList assessDetailList = ControllerUtil.multiEntryCollectAll("ASSESSMENT_DETAIL_GRID",request);// M.E. ************************
		ArrayList actualDetailList = ControllerUtil.multiEntryCollectAll("ACTUAL_DETAIL_GRID",request);// M.E. ************************
		
		// Detail Part: Setting values in Corresponding ArrayList declareed in header entity bean
		bean.setAssessmentDetail(assessDetailList);
		bean.setActualDetail(actualDetailList);

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Wharfage Endorsement Added Successfully - "+((String[])ret)[1]);
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"ASSESSMENT_DETAIL_GRID","ACTUAL_DETAIL_GRID"};
				String ebeanClassName[]={WharfageEndorsementAssDetailEBean.class.getName(),WharfageEndorsementActualDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, SHOW_PAGE);
		((WharfageForUnclaimedCargoAction) actn).setBean(null);
		return show(request,response,actn);//"add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-NOV-2012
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
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
				
		WharfageEndorsementHeaderEBean ret = (WharfageEndorsementHeaderEBean) objLocalRemote.getByPK(pkValArry[0]);		
		ret.setService_code("S/26");
		ret.setService_code_name("WHARFAGE");
		
		if (actn != null)
		{
			((WharfageForUnclaimedCargoAction) actn).setBean(ret);			
		}
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tab
		ArrayList assessDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAssessmentDetail().toArray(), WharfageEndorsementAssDetailEBean.class.getName());
		ret.setAssessmentDetail(null);
		
		ArrayList actualDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getActualDetail().toArray(), WharfageEndorsementActualDetailEBean.class.getName());
		ret.setActualDetail(null);
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "ASSESSMENT_DETAIL_GRID",assessDetailList,WharfageEndorsementAssDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "ACTUAL_DETAIL_GRID",actualDetailList,WharfageEndorsementActualDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("ASSESSMENT_DETAIL_GRID", request, assessDetailList,actn);
		ControllerUtil.multiEntryArrangeAll("ACTUAL_DETAIL_GRID", request, actualDetailList,actn);
		
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE);
			ControllerUtil.enableViewMode(request);
		}
		
		ControllerUtil.setPageName(request, EDIT_PAGE);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ArrayList assessDetailList = ControllerUtil.multiEntryCollectAll("ASSESSMENT_DETAIL_GRID",request);
		if(assessDetailList.isEmpty() == false)
			bean.setAssessmentDetail(assessDetailList);
		ArrayList actualDetailList = ControllerUtil.multiEntryCollectAll("ACTUAL_DETAIL_GRID",request);
		if(actualDetailList.isEmpty() == false)
			bean.setActualDetail(actualDetailList);
		
		if (actn != null){
			bean = ((WharfageForUnclaimedCargoAction) actn).getBean();
		}
		/* Set the Selected Zone ID - Start */
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		String user = ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id();
		
		bean.setZone_id(zoneID);
		/* Set the Selected Zone ID - End */	
		
		ControllerUtil.setAuditInfo(request, bean);
		
		WharfageEndorsementHeaderEBean oldBean = (WharfageEndorsementHeaderEBean) objLocalRemote.getByPK(bean.getRef_endorsement_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,"Wharfage Endorsement Modified Successfully");
		}
		else{		
//			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""
					+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		26-NOV-2012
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
	* Date of Creation:		26-NOV-2012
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
	* Date of Creation:		26-NOV-2012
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
		
		
		if (actn != null)
		{
			bean = ((WharfageForUnclaimedCargoAction) actn).getBean();
		}

		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */	
			
			/* 'Application Number' Field validation Starts */
			if (bean.getAppl_no() == null || bean.getAppl_no().length() <= 0) {
				addFieldError("bean.appl_no","Application Number is required.");
				found = true;
			}				
			/* 'Application Number' Field validation Starts */

			/* 'Application Name' Field validation Starts */
			if (bean.getAppl_name() == null || bean.getAppl_name().length() <= 0) {
				addFieldError("bean.appl_name","Application Name is required.");
				found = true;
			}				
			/* 'Application Name' Field validation Ends */
			
			/* 'Application Type' Field validation Starts */
			if (bean.getAppl_type() == null || bean.getAppl_type().length() <= 0) {
				addFieldError("bean.appl_type","Application Type is required.");
				found = true;
			}				
			/* 'Application Type' Field validation Ends */
			
			/* 'VCN' Field validation Starts */
			if (bean.getVcn() == null || bean.getVcn().length() <= 0) {
				addFieldError("bean.vcn","VCN is required.");
				found = true;
			}				
			/* 'VCN' Field validation Ends */
			
			/* 'Vessel No' Field validation Starts */
			if (bean.getVessel_no() == null || bean.getVessel_no().length() <= 0) {
				addFieldError("bean.vessel_no","Vessel No is required.");
				found = true;
			}				
			/* 'Vessel No' Field validation Ends */
			
			/* 'Vessel Name' Field validation Starts */
			if (bean.getVessel_name() == null || bean.getVessel_name().length() <= 0) {
				addFieldError("bean.vessel_name","Vessel Name is required.");
				found = true;
			}				
			/* 'Vessel Name' Field validation Ends */
			
			/* 'Agent/Customer' Field validation Starts */
			if (bean.getAgent_customer_name() == null || bean.getAgent_customer_name().length() <= 0) {
				addFieldError("bean.agent_customer_name","Agent/Customer is required.");
				found = true;
			}				
			/* 'Agent/Customer' Field validation Ends */
			
			/* 'Location Type' Field validation Starts */
			if (bean.getLocation_type() == null || bean.getLocation_type().length() <= 0) {
				addFieldError("bean.location_type_name","Location Type is required.");
				found = true;
			}				
			/* 'Location Type' Field validation Ends */
			
			/* 'Cargo/Container Type' Field validation Starts */
			if (bean.getCargo_cont_type() == null || bean.getCargo_cont_type().length() <= 0) {
				addFieldError("bean.cargo_cont_type_name","Cargo/Container Type is required.");
				found = true;
			}				
			/* 'Cargo/Container Type' Field validation Ends */
			
			/* 'Payment Mode' Field validation Starts */
			if (bean.getPayment_mode() == null || bean.getPayment_mode().length() <= 0) {
				addFieldError("bean.payment_mode_desc","Payment Mode is required.");
				found = true;
			}				
			/* 'Payment Mode' Field validation Ends */
			
			/* 'Bill To Party' Field validation Starts */
			if (bean.getBill_to_party_id() == null || bean.getBill_to_party_id().length() <= 0) {
				addFieldError("bean.bill_to_party_name","Bill To Party is required.");
				found = true;
			}				
			/* 'Bill To Party' Field validation Ends */
			
			/* ***************************************
			 * Mandatory Field Validation Ends 
			 * *************************************** */
			
			/* ***********************************
			 * Numeric Field Validation Starts 
			 * *********************************** */
			
//			nan = false; // Re-initialized flag variables to false.
			
			/* 'No of Period' Field validation Starts */
//			if( bean.getNo_of_period().isEmpty() == false || bean.getNo_of_period().length() > 0)
//			{
//				/* If 'No of Period' is not an empty Field... */
//				try
//				{					
//					int noOfPeriod = Integer.parseInt(bean.getNo_of_period());
//					if(noOfPeriod <= 0)
//					{
//						addFieldError("bean.no_of_period", "Please Enter a positive 'No of Period'");
//						found = true;
//					}
//				}
//				catch(Exception ne)
//				{
//					nan = true;
//				}
//				if(nan)
//				{
//					addFieldError("bean.no_of_period","No of Period should be numeric.");
//					found = true;			
//				}
//			}// End Of If Block.
			/* 'No of Period' Field validation Ends */	
			
			/* ***********************************
			 * Numeric Field Validation Ends 
			 * *********************************** */
//			nan = false;
			
	}		
		
		
		if (found)
		{	
//			try {
//				showForAdd(request, response);
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
			String[] gridId={"ASSESSMENT_DETAIL_GRID","ACTUAL_DETAIL_GRID"};
			String[] ebeanClassName={WharfageEndorsementAssDetailEBean.class.getName(),WharfageEndorsementActualDetailEBean.class.getName()};
			try {
				ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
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
	* Method Name:			filteredShow
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String refEndorsementNo = request.getParameter("ref_endorsement_no_rs");		
		String refEndorsementDate = request.getParameter("ref_endorsement_date_s_rs");
		String refAssessTotAmt = request.getParameter("ref_assess_tot_amt_rs");
		String refActualTotAmt = request.getParameter("ref_actual_tot_amt_rs");
		String refRefundTotAmt = request.getParameter("ref_refund_tot_amt_rs");
				
		if(refEndorsementNo == null)
		{
			refEndorsementNo = "";
		}		
		if(refEndorsementDate == null)
		{
			refEndorsementDate = "";
		}
		if(refAssessTotAmt == null)
		{
			refAssessTotAmt = "";
		}
		if(refActualTotAmt == null)
		{
			refActualTotAmt = "";
		}
		if(refRefundTotAmt == null)
		{
			refRefundTotAmt = "";
		}
		
		String[] obArry = {
				refEndorsementNo,
				refEndorsementDate,
				refAssessTotAmt,
				refActualTotAmt,
				refRefundTotAmt
		};
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,WharfageEndorsementHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE);
		
		return "show"; // Forward name

	}
		
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		String strPKs = (String) request.getParameter("pk");
		Object ret =null;
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		if(pkValArry[0].equals("S"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Only Draft Records can be Deleted");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else
		{
			ret = objLocalRemote.delete(pkValArry[0]);
			
			if(ret==null){
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Record Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			}
			else if (((String[])ret)[0].equals("success")) {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Record Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Cannot Delete Submitted Record");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			}
		}
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickAssessmentDetail
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid 
	*
	********************************************************************/
	
	public String onGridClickAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((WharfageForUnclaimedCargoAction)actn).getAssDetailBean(), "ASSESSMENT_DETAIL_GRID", "bean", "assDetailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String[] gridId={"ASSESSMENT_DETAIL_GRID","ACTUAL_DETAIL_GRID"};
		String[] ebeanClassName={WharfageEndorsementAssDetailEBean.class.getName(),WharfageEndorsementActualDetailEBean.class.getName()};
		try {
			ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickActualDetail
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid 
	*
	********************************************************************/
	
	public String onGridClickActualDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((WharfageForUnclaimedCargoAction)actn).getActualDetailBean(), "ACTUAL_DETAIL_GRID", "bean", "actualDetailBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String[] gridId={"ASSESSMENT_DETAIL_GRID","ACTUAL_DETAIL_GRID"};
		String[] ebeanClassName={WharfageEndorsementAssDetailEBean.class.getName(),WharfageEndorsementActualDetailEBean.class.getName()};
		try {
			ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteAssessmentDetail
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid 
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, WharfageEndorsementAssDetailEBean.class, "ASSESSMENT_DETAIL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteAssessmentDetail(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"ASSESSMENT_DETAIL_GRID"};
		String ebeanClassName[]={WharfageEndorsementAssDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE);
		}
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteActualDetail
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid 
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteActualDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, WharfageEndorsementActualDetailEBean.class, "ACTUAL_DETAIL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteAssessmentDetail(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"ACTUAL_DETAIL_GRID"};
		String ebeanClassName[]={WharfageEndorsementActualDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE);
		}
		
		return ControllerUtil.multiEntryGetForward(request);
	}

	
	/*********************************************************************
	*
	* Method Name:			lookUpApplicationNo
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpApplicationNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpApplicationNo();
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UnclaimBillApplNoVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocationType
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpLocationType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLocationType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentLocationTypeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoContainerType
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpCargoContainerType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoContainerType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentCargoContainerViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpPaymentMode
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpPaymentMode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPaymentMode(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentPaymentModeViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpBillToPArty
	* Date of Creation:		26-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpBillToParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpBillToParty(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	public ArrayList<CntCombo> getApplicationNameDesc() {
		return applicationNameDesc;
	}

	public void setApplicationNameDesc(ArrayList<CntCombo> applicationNameDesc) {
		this.applicationNameDesc = applicationNameDesc;
	}

	public ArrayList<CntCombo> getDdCashChequeDesc() {
		return ddCashChequeDesc;
	}

	public void setDdCashChequeDesc(ArrayList<CntCombo> ddCashChequeDesc) {
		this.ddCashChequeDesc = ddCashChequeDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getTradeTypeDesc() {
		return tradeTypeDesc;
	}

	public void setTradeTypeDesc(ArrayList<CntCombo> tradeTypeDesc) {
		this.tradeTypeDesc = tradeTypeDesc;
	}

	public ArrayList<CntCombo> getCargoCatagoryDesc() {
		return cargoCatagoryDesc;
	}

	public void setCargoCatagoryDesc(ArrayList<CntCombo> cargoCatagoryDesc) {
		this.cargoCatagoryDesc = cargoCatagoryDesc;
	}

	public ArrayList<CntCombo> getHazardoiusDesc() {
		return hazardoiusDesc;
	}

	public void setHazardoiusDesc(ArrayList<CntCombo> hazardoiusDesc) {
		this.hazardoiusDesc = hazardoiusDesc;
	}

	public WharfageEndorsementAssDetailEBean getAssDetailBean() {
		return assDetailBean;
	}

	public void setAssDetailBean(WharfageEndorsementAssDetailEBean assDetailBean) {
		this.assDetailBean = assDetailBean;
	}

	public WharfageEndorsementActualDetailEBean getActualDetailBean() {
		return actualDetailBean;
	}

	public void setActualDetailBean(
			WharfageEndorsementActualDetailEBean actualDetailBean) {
		this.actualDetailBean = actualDetailBean;
	}
}


