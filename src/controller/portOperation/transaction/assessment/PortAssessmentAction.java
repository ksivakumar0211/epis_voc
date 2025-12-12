package controller.portOperation.transaction.assessment;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.assessment.IPortAssessmentSBeanGeneric;
import model.portOperation.transaction.assessment.PortAssessmentDetailEBean;
import model.portOperation.transaction.assessment.PortAssessmentHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.PortAssessmentApplicationNoViewEBean;
import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class PortAssessmentAction extends CommonActionHandler{
	

	private static final long serialVersionUID = 1L;
	IPortAssessmentSBeanGeneric  objLocalRemote = null;
	private PortAssessmentHeaderEBean bean;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Assessment.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Assessment.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Assessment.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Assessment.Show";
	
	private ArrayList<CntCombo> applicationNameDesc;
	private ArrayList<CntCombo> ddCashChequeDesc;
	private ArrayList<CntCombo> statusFlagDescDesc;
	private ArrayList<CntCombo> tradeTypeDesc;
	private ArrayList<CntCombo> cargoCatagoryDesc;
	private ArrayList<CntCombo> hazardoiusDesc;
	
	public PortAssessmentAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		applicationNameDesc = new ArrayList<CntCombo>();
		ddCashChequeDesc = new ArrayList<CntCombo>();
		statusFlagDescDesc = new ArrayList<CntCombo>();
		tradeTypeDesc = new ArrayList<CntCombo>();
		cargoCatagoryDesc = new ArrayList<CntCombo>();
		hazardoiusDesc = new ArrayList<CntCombo>();
		
		applicationNameDesc.add(new CntCombo("IA_EA", "Import/Export Application")); 
		applicationNameDesc.add(new CntCombo("REQCOC", "Wharfage Charges"));
		
		ddCashChequeDesc.add(new CntCombo("D", "DD")); 
		ddCashChequeDesc.add(new CntCombo("C", "Cash"));
		ddCashChequeDesc.add(new CntCombo("Q", "Cheque"));
		
		statusFlagDescDesc.add(new CntCombo("D", "Draft")); 
		statusFlagDescDesc.add(new CntCombo("S", "Submit"));
		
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
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				 model.portOperation.transaction.cargologsheet.ICargoLodSheetSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IPortAssessmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("PortAssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IPortAssessmentSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		28-SEP-2012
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
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		if (vTask.equals("addSave")) 
		{
			if (actn != null) {
				bean = ((PortAssessmentAction) actn).getBean();
			}
			boolean found = false;
			String chkFldErrMsg = ValidateUtil.chkFld(bean.getAppl_no(),
					"Application No.", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.appl_no", chkFldErrMsg);
				addFieldError("bean.vessel_no", "Vessel No is required.");
				addFieldError("bean.vcn", "VCN is required.");
				addFieldError("bean.vessel_name", "Vessel Name is required.");
				addFieldError("bean.appl_type", "Application Type is required.");
				addFieldError("bean.agent_customer_name", "Agent/Customer No is required.");
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getCargo_cont_type(),
					"Cargo/Container Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.cargo_cont_type_name", chkFldErrMsg);
				found = true;
			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_no(), "Bill No",
//					"M");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.bill_no", chkFldErrMsg);
//				found = true;
//			}
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getPayment_mode_desc(),
//					"Payment Mode", "M");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.payment_mode_desc", chkFldErrMsg);
//				found = true;
//			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_to_party_name(),
					"Bill TO Party", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.bill_to_party_name", chkFldErrMsg);
				found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(bean.getLocation_type_name(),"Location Type", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.location_type_name", chkFldErrMsg);
				found = true;
			}
			
//			if(bean.getRef_assess_dd_cash_chq_flg().equals("Q"))
//			{
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_no(),"CHeque No", "M");
//				if (chkFldErrMsg != null) {
//					addFieldError("bean.ref_assess_inst_no", chkFldErrMsg);
//					found = true;
//				}
//				
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_date(),"Cheque Date", "M", null,null);
//				if (chkFldErrMsg != null) {
//					addFieldError("bean.ref_assess_inst_date_s", chkFldErrMsg);
//					found = true;
//				}
//			}
			
			if (found)
			{	
				return (Object) new Object[] { "add", getFieldErrors() };
			} 
			else
			{
				return null;
			}

		}
		return null;
	}	

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		bean = new PortAssessmentHeaderEBean();
		bean.setService_code("S/26");
		bean.setService_code_name("WHARFAGE");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	

	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		if (actn != null) {
			bean = ((PortAssessmentAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		// Detail Part: Collecting detail values from Corresponding Grid
		@SuppressWarnings("rawtypes")
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("ASSESSMENT_DETAIL_GRID",request);// M.E. ************************
		
		// Detail Part: Setting values in Corresponding ArrayList decleared in header entity bean
		bean.setAssessmentDetail(detailList);
		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Wharfage Assessment Added Successfully - <b>"+((String[])ret)[1]+"</b>");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"ASSESSMENT_DETAIL_GRID"};
				String ebeanClassName[]={PortAssessmentDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		((PortAssessmentAction) actn).setBean(null);
		return show(request,response,actn);//"add"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,PortAssessmentHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		String ref_assessment_no=(String) request.getParameter("ref_assessment_no_rs");
		String ref_cfs_no=(String) request.getParameter("ref_cfs_no_rs");
		String appl_no=(String) request.getParameter("appl_no_rs");
		String carCon=(String) request.getParameter("cargo_cont_type_name_rs");
		String vesselNo=(String) request.getParameter("vessel_no_rs");
		String vesselName=(String) request.getParameter("vessel_name_rs");
		String agent=(String) request.getParameter("agent_customer_name_rs");
		String billToParty=(String) request.getParameter("bill_to_party_name_rs");
		String paymentMode=(String) request.getParameter("payment_mode_desc_rs");
		String status=(String) request.getParameter("status_flag_desc_rs");
		
		
		if(ref_assessment_no==null)
			ref_assessment_no="";
		if(ref_cfs_no==null)
			ref_cfs_no="";
		if(appl_no==null)
			appl_no="";
		if(carCon==null)
			carCon="";
		if(vesselNo==null)
			vesselNo="";
		if(vesselName==null)
			vesselName="";
		if(agent==null)
			agent="";
		if(billToParty==null)
			billToParty="";
		if(paymentMode==null)
			paymentMode="";
		if(status==null)
			status="";
		
		String[] param={ref_assessment_no,ref_cfs_no,appl_no,carCon,vesselNo,vesselName,agent,billToParty,paymentMode,status};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,PortAssessmentHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	


	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes" })
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		
		PortAssessmentHeaderEBean ret = (PortAssessmentHeaderEBean) objLocalRemote.getByPK(new Object[]{pkValArry[0],pkValArry[1]});
		ret.setService_code("S/26");
		ret.setService_code_name("WHARFAGE");
		if (actn != null)
			((PortAssessmentAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tab
		ArrayList detailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getAssessmentDetail().toArray(), PortAssessmentDetailEBean.class.getName());
		ret.setAssessmentDetail(null);
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "ASSESSMENT_DETAIL_GRID",detailList,PortAssessmentDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("ASSESSMENT_DETAIL_GRID", request, detailList,actn);
		
		if(ret.getStatus_flag().equals("S"))
			ControllerUtil.enableViewMode(request);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("ASSESSMENT_DETAIL_GRID",request);
		bean.setAssessmentDetail(detailList);
		
		if (actn != null) {
			bean = ((PortAssessmentAction) actn).getBean();
		}
		Object[] pk={bean.getRef_assessment_no(),bean.getRef_cfs_no()};
		PortAssessmentHeaderEBean oldBean = (PortAssessmentHeaderEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		oldBean.setStatus_flag(bean.getStatus_flag());
		oldBean.setModified_by(bean.getModified_by());
		oldBean.setModified_on(bean.getModified_on());
		
		
		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		bean.setZone_id(zoneID);
		
		
		Object ret = objLocalRemote.edit(oldBean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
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
		if(pkValArry[2].equals("S"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Only Draft Records can be Deleted");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else
		{
			ret = objLocalRemote.delete(pkValArry);
			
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
				al.add("Cannot Deleted Record");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		}
		
		return show(request,response,actn);
	}

	/********************************
	 * Assessment Detail : Start
	 ********************************/
	
	private PortAssessmentDetailEBean detailBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		detailBean = ((PortAssessmentAction) actn).getDetailBean();
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"ASSESSMENT_DETAIL_GRID",request,
				PortAssessmentDetailEBean.class.getName(),null,null,null);// M.E.
		
				
		((PortAssessmentAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForAssessmentDetail(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForAssessmentDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((PortAssessmentAction)actn).getDetailBean(), "ASSESSMENT_DETAIL_GRID", "bean", "detailBean", request);
		
		
		if (actn != null) {
			bean = ((PortAssessmentAction) actn).getBean();
		}
		
		Object[] pk={bean.getRef_assessment_no(),bean.getRef_cfs_no()};
		PortAssessmentHeaderEBean header = (PortAssessmentHeaderEBean) objLocalRemote.getByPK(pk);
		if(header.getStatus_flag().equals("S")){
			ControllerUtil.enableViewMode(request);
			bean.setStatus_flag(header.getStatus_flag());
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteAssessmentDetail
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteAssessmentDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, PortAssessmentDetailEBean.class, "ASSESSMENT_DETAIL_GRID", "bean", request);//M.E.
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
		String ebeanClassName[]={PortAssessmentDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		return ControllerUtil.multiEntryGetForward(request);

	}

	
	/********************************
	 * Cargo Detail : End
	 ********************************/
	
	/*********************************************************************
	*
	* Method Name:			lookUpApplicationNo
	* Date of Creation:		28-SEP-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpApplicationNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpApplicationNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PortAssessmentApplicationNoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocationType
	* Date of Creation:		28-SEP-2012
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
	* Date of Creation:		28-SEP-2012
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
	* Date of Creation:		28-SEP-2012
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
	* Date of Creation:		28-SEP-2012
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
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		04-DECEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the report bill page.
	*
	********************************************************************/
	
	public String billGenerate(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		String strPKs1[] = strPKs.split(",");
		request.getSession().setAttribute("PARAM", strPKs1[0]);
		return "bill";
	}
	
	public PortAssessmentDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(PortAssessmentDetailEBean detailBean) {
		this.detailBean = detailBean;
	}
	
	public PortAssessmentHeaderEBean getBean() {
		return bean;
	}

	public void setBean(PortAssessmentHeaderEBean bean) {
		this.bean = bean;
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

	public ArrayList<CntCombo> getStatusFlagDescDesc() {
		return statusFlagDescDesc;
	}

	public void setStatusFlagDescDesc(ArrayList<CntCombo> statusFlagDescDesc) {
		this.statusFlagDescDesc = statusFlagDescDesc;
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
	
	
}