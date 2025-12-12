package controller.portOperation.transaction.weighmentEndorsement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationEBean;
import model.portOperation.transaction.weighmentAssessment.WeighmentAssessmentEBean;
import model.portOperation.transaction.weighmentEndorsement.IWeighmentEndorsementSBeanGeneric;
import model.portOperation.transaction.weighmentEndorsement.WeighmentEndorsementEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.PortAssessmentApplicationNoViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.portOperation.transaction.wharfageEndorsement.WharfageEndorsementAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class WeighmentEndorsementAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	IWeighmentEndorsementSBeanGeneric  objLocalRemote = null;
	private WeighmentEndorsementEBean bean;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Weighment Endorsement.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Weighment Endorsement.Edit";
//	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Weighment Endorsement.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Weighment Endorsement.Show";
	
	private ArrayList<CntCombo> appl_name_desc;
	private ArrayList<CntCombo> status_flag_desc;
	private ArrayList<CntCombo> ref_assess_dd_cash_chq_flg_desc;
	private ArrayList<CntCombo> ref_actual_dd_cash_chq_flg_desc;
	private ArrayList<CntCombo> ref_refund_dd_cash_chq_flg_desc;
	
	
	public ArrayList<CntCombo> getRef_assess_dd_cash_chq_flg_desc() {
		return ref_assess_dd_cash_chq_flg_desc;
	}

	public void setRef_assess_dd_cash_chq_flg_desc(
			ArrayList<CntCombo> ref_assess_dd_cash_chq_flg_desc) {
		this.ref_assess_dd_cash_chq_flg_desc = ref_assess_dd_cash_chq_flg_desc;
	}

	public WeighmentEndorsementAction(){
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		30-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		appl_name_desc = new ArrayList<CntCombo>();
		status_flag_desc = new ArrayList<CntCombo>();
		ref_assess_dd_cash_chq_flg_desc = new ArrayList<CntCombo>();
		ref_actual_dd_cash_chq_flg_desc = new ArrayList<CntCombo>();
		ref_refund_dd_cash_chq_flg_desc = new ArrayList<CntCombo>();
		
		appl_name_desc.add(new CntCombo("IA_EA", "Import/Export Application")); 
	
		status_flag_desc.add(new CntCombo("D", "Draft")); 
		status_flag_desc.add(new CntCombo("S", "Submit"));
		
		ref_assess_dd_cash_chq_flg_desc.add(new CntCombo("C", "Cash"));
		ref_assess_dd_cash_chq_flg_desc.add(new CntCombo("D", "DD")); 		
		ref_assess_dd_cash_chq_flg_desc.add(new CntCombo("Q", "Cheque"));
		
		ref_actual_dd_cash_chq_flg_desc.add(new CntCombo("C", "Cash"));
		ref_actual_dd_cash_chq_flg_desc.add(new CntCombo("D", "DD")); 
		ref_actual_dd_cash_chq_flg_desc.add(new CntCombo("Q", "Cheque"));
		
		ref_refund_dd_cash_chq_flg_desc.add(new CntCombo("C", "Cash"));
		ref_refund_dd_cash_chq_flg_desc.add(new CntCombo("D", "DD")); 
		ref_refund_dd_cash_chq_flg_desc.add(new CntCombo("Q", "Cheque"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		30-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.weighmentEndorsement.IWeighmentEndorsementSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IWeighmentEndorsementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WeighmentEndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWeighmentEndorsementSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		08-MAY-2012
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
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateAddEdit(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateAddEdit(request, response, actn,"edit");
		}
	
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean = ((WeighmentEndorsementAction) actn).getBean();
			
		}
		if(bean.getAppl_no()==null || bean.getAppl_no().length() <= 0)
		{
			addFieldError("bean.appl_no", "Application Number is required");
			found = true;
		}
// BLOCKED BY AYAN @ 16/01/2013
//		if(bean.getPayment_mode()==null || bean.getPayment_mode().length() <= 0)
//		{
//			addFieldError("bean.payment_mode", "Payment Mode is required");
//			found = true;
//		}
		
		if (found)
		{	
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			// End.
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
	* Date of Creation:		30-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		30-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String ref_assessment_no=(String) request.getParameter("ref_endorsement_no_rs");
		String appl_name_desc=(String) request.getParameter("appl_name_desc_rs");
		String vcn=(String) request.getParameter("vcn_rs");
		String vessel_no=(String) request.getParameter("vessel_no_rs");
		String vessel_name=(String) request.getParameter("vessel_name_rs");
		String status=(String) request.getParameter("statusDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(ref_assessment_no==null)
			ref_assessment_no="";
		if(appl_name_desc==null)
			appl_name_desc="";
		if(vcn==null)
			vcn="";
		if(vessel_no==null)
			vessel_no="";
		if(vessel_name==null)
			vessel_name="";
		if(status==null)
			status="";
		
		String[] param={ref_assessment_no,
						appl_name_desc,
						vcn,
						vessel_no,
						vessel_name,
						status,
						sesInfo.getUserInfo().getUser_id(),
						sesInfo.getUserInfo().getSelectedZoneID()
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,WeighmentEndorsementEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		30-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
//		this.getSession(zone);
		
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		bean = new WeighmentEndorsementEBean();
		bean.setService_code("S/61");
		bean.setService_code_name("WEIGHMENT");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		30-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		if (actn != null) {
			bean = ((WeighmentEndorsementAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		this.deleteDraft();
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			//ControllerUtil.setPageSuccessMessage(request,"Added Successfully");
			//ControllerUtil.setPageSuccessMessage(request, "Weighment Endorsement Added Successfully - <b>" + ((String[])ret)[1]+"</b>");
			ControllerUtil.multiEntryClean(request);// M.E. ************************
			
//			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			bean.setRef_endorsement_no(((String[])ret)[1]);
			((WeighmentEndorsementAction) actn).setBean(bean);
//			return show(request,response,actn);//"add"; // Forward name
			return edit(request,response,actn);//"add"; // Forward name
		} else {
			//ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
			return show(request,response,actn);//"add"; // Forward name
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			deleteDraft
	* Date of Creation:		05-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get the Query.
	*
	********************************************************************/
	
	private void deleteDraft()
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		/*String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";*/
		//bean = (LicenseRentDemandNoteGenerationEBean) obj;
		String sql="delete from PO_TH_WEIGHMENT_ENDORSE where status_flag='D'" ;
		
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			Statement stmt1 = conn.createStatement();

			pstmt.executeQuery(sql);
			/*while(rs1!=null && rs1.next()){
				party_cd = rs1.getString(1);
			}
			rs1.close();*/
			stmt1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
//		return party_cd;
	}// End of Method.
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
	//	this.getSession(zone);
		
		if (actn != null)
        {
			bean = ((WeighmentEndorsementAction) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		WeighmentEndorsementEBean ret = new WeighmentEndorsementEBean();
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
			ret = (WeighmentEndorsementEBean) objLocalRemote.getByPK(pkValArry[0]);
		}
		
		if(strPKs=="") {
			String pk_endr=bean.getRef_endorsement_no();
			ret = (WeighmentEndorsementEBean) objLocalRemote.getByPK(pk_endr);
   }
		
		ret.setService_code("S/61");
		ret.setService_code_name("WEIGHMENT");
		if (actn != null)
			((WeighmentEndorsementAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
	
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
	
	
	@SuppressWarnings("null")
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		if (actn != null) {
			bean = ((WeighmentEndorsementAction) actn).getBean();
		}
		String pk=bean.getRef_endorsement_no();
		WeighmentEndorsementEBean oldBean = (WeighmentEndorsementEBean) objLocalRemote.getByPK(pk);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		oldBean.setStatus_flag(bean.getStatus_flag());
		oldBean.setModified_by(bean.getModified_by());
		oldBean.setModified_on(bean.getModified_on());
		
		Object ret = objLocalRemote.edit(oldBean);
		if(ret == null){
			//objLocalRemote.ediPCSGeneration(bean);
			
			Object ret1 = objLocalRemote.ediPCSGeneration(oldBean);
			
			if (((String[])ret1)[0].equals("success")) {
				ControllerUtil.setPageSuccessMessage(request,"Weighment Endorsement Updated Successfully ");
			} else {
				//ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
//				ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
				ControllerUtil.setPageErrorMessage(request, ""
						+ ((Object[]) ret)[1]);
			}
		}else{
			//ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);	
//			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""
					+ ((Object[]) ret)[1]);
		}
		
	/*	Object ret1 = objLocalRemote.ediGeneration(bean);
		
		if (((String[])ret1)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}*/
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	

	/*********************************************************************
	*
	* Method Name:			confirm
	* Date of Creation:		27-FEB-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	public String confirm(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		bean = ((WeighmentEndorsementAction) actn).getBean();
		
		String pk=bean.getRef_endorsement_no();
		WeighmentEndorsementEBean oldBean = (WeighmentEndorsementEBean) objLocalRemote.getByPK(pk);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		bean.setStatus_flag("S");
		Object ret = objLocalRemote.confirm(oldBean);
		if (((String[])ret)[0].equals("success")) {
			//ControllerUtil.setPageSuccessMessage(request,"Weighment Endorsement Updated Successfully ");
			ControllerUtil.setPageSuccessMessage(request, "Weighment Endorsement Added Successfully - <b>" + pk+"</b>");
		} else {

			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
		
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		31-OCT-2012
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
		if (actn != null)
        {
			bean = ((WeighmentEndorsementAction) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		if(strPKs=="") {
			strPKs=bean.getRef_endorsement_no()+",D";
		}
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
				al.add("Cannot Deleted Record");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		}
		
		return show(request,response,actn);
	}
	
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
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		String params=request.getParameter("paramLists");
		
		String[] st=new String[]{params,zoneID};
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpApplicationNo(st);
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
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}


	public IWeighmentEndorsementSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IWeighmentEndorsementSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public WeighmentEndorsementEBean getBean() {
		return bean;
	}

	public void setBean(WeighmentEndorsementEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getAppl_name_desc() {
		return appl_name_desc;
	}

	public void setAppl_name_desc(ArrayList<CntCombo> appl_name_desc) {
		this.appl_name_desc = appl_name_desc;
	}

	
	public ArrayList<CntCombo> getStatus_flag_desc() {
		return status_flag_desc;
	}

	public void setStatus_flag_desc(ArrayList<CntCombo> status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}

	public ArrayList<CntCombo> getRef_actual_dd_cash_chq_flg_desc() {
		return ref_actual_dd_cash_chq_flg_desc;
	}

	public void setRef_actual_dd_cash_chq_flg_desc(
			ArrayList<CntCombo> ref_actual_dd_cash_chq_flg_desc) {
		this.ref_actual_dd_cash_chq_flg_desc = ref_actual_dd_cash_chq_flg_desc;
	}

	public ArrayList<CntCombo> getRef_refund_dd_cash_chq_flg_desc() {
		return ref_refund_dd_cash_chq_flg_desc;
	}

	public void setRef_refund_dd_cash_chq_flg_desc(
			ArrayList<CntCombo> ref_refund_dd_cash_chq_flg_desc) {
		this.ref_refund_dd_cash_chq_flg_desc = ref_refund_dd_cash_chq_flg_desc;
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
		String[] pk = strPKs.split(",");
		request.getSession().setAttribute("PARAM", pk[0]);
		return "bill";
	}
	
	public void getSession(String zone_id) {
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
		
		String sql1=" DELETE FROM GN_ACTIVE_SESSION ";
		
		try 
		{
			pstmt = conn.prepareStatement(sql1);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql1);
					
			rs1.close();
			stmt1.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		Connection conn1 = ModelUtil.getDSConnection();
		PreparedStatement pstmt2 = null;
		Statement stmt2 = null;
		ResultSet rs2 = null;
		
		String sql=" INSERT INTO GN_ACTIVE_SESSION VALUES ('"+zone_id+"')";
		
		try 
		{
			pstmt2 = conn1.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{ 
			e1.printStackTrace();
		}
		try 
		{
			stmt2 = conn1.createStatement();
			rs2 = pstmt2.executeQuery(sql);
		
			rs2.close();
			stmt2.close();
			
			} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}		
		try 
		{
			conn1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

}
