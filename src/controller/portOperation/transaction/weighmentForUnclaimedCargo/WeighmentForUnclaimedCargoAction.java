package controller.portOperation.transaction.weighmentForUnclaimedCargo;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.weighmentEndorsement.WeighmentEndorsementEBean;
import model.portOperation.transaction.weighmentForUnclaimedCargo.IWeighmentForUnclaimedCargoSBeanGeneric;
import model.portOperation.transaction.wharfageForUnclaimedCargo.UnclaimBillApplNoVwEBean;
import model.util.SessionInfo;
import model.view.PortAssessmentPaymentModeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class WeighmentForUnclaimedCargoAction extends CommonActionHandler{
	private static final long serialVersionUID = 1L;

	IWeighmentForUnclaimedCargoSBeanGeneric  objLocalRemote = null;
	private WeighmentEndorsementEBean bean;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Weighment For Unclaimed Cargo.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Weighment For Unclaimed Cargo.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Weighment For Unclaimed Cargo.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Weighment For Unclaimed Cargo.Show";
	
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

	public WeighmentForUnclaimedCargoAction(){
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
	
	private IWeighmentForUnclaimedCargoSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WeighmentForUnclaimedCargoSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWeighmentForUnclaimedCargoSBeanGeneric) obj;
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
			bean = ((WeighmentForUnclaimedCargoAction) actn).getBean();
			
		}
		if(bean.getAppl_no()==null || bean.getAppl_no().length() <= 0)
		{
			addFieldError("bean.appl_no", "Application Number is required");
			found = true;
		}
		if(bean.getPayment_mode()==null || bean.getPayment_mode().length() <= 0)
		{
			addFieldError("bean.payment_mode", "Payment Mode is required");
			found = true;
		}
		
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
		
		String ref_assessment_no=(String) request.getParameter("ref_assessment_no_rs");
		String appl_name_desc=(String) request.getParameter("appl_name_desc_rs");
		String vcn=(String) request.getParameter("vcn_rs");
		String vessel_no=(String) request.getParameter("vessel_no_rs");
		String vessel_name=(String) request.getParameter("vessel_name_rs");
		
		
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
		
		String[] param={ref_assessment_no,appl_name_desc,vcn,vessel_no,vessel_name};
		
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
			bean = ((WeighmentForUnclaimedCargoAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			//ControllerUtil.setPageSuccessMessage(request,"Added Successfully");
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		} else {
			//ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		((WeighmentForUnclaimedCargoAction) actn).setBean(null);
		return show(request,response,actn);//"add"; // Forward name
	}
	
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
	
	@SuppressWarnings({ })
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
		
		WeighmentEndorsementEBean ret = (WeighmentEndorsementEBean) objLocalRemote.getByPK(pkValArry[0]);
		ret.setService_code("S/61");
		ret.setService_code_name("WEIGHMENT");
		if (actn != null)
			((WeighmentForUnclaimedCargoAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
	
		if(ret.getStatus_flag().equals("S"))
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);
		}
		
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
			bean = ((WeighmentForUnclaimedCargoAction) actn).getBean();
		}
		String pk=bean.getRef_endorsement_no();
		WeighmentEndorsementEBean oldBean = (WeighmentEndorsementEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		oldBean.setStatus_flag(bean.getStatus_flag());
		oldBean.setModified_by(bean.getModified_by());
		oldBean.setModified_on(bean.getModified_on());
		
		Object ret = objLocalRemote.edit(oldBean);
		if(ret == null){
			//objLocalRemote.ediPCSGeneration(bean);
			
			Object ret1 = objLocalRemote.ediPCSGeneration(oldBean);
			
			if (((String[])ret1)[0].equals("success")) {
				ControllerUtil.setPageSuccessMessage(request,"Weighment For Unclaimed Cargo Updated Successfully ");
			} else {
				//ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, "" + ((Object[]) ret)[1]);
			}
		}else{
			//ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);	
			ControllerUtil.setPageErrorMessage(request, "Error:" + ((Object[]) ret)[1]);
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
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpApplicationNo(params);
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

}
