package controller.portOperation.transaction.weighmentAssessment;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.transaction.assessment.PortAssessmentHeaderEBean;
import model.portOperation.transaction.weighmentAssessment.IWeighmentAssessmentSBeanGeneric;
import model.portOperation.transaction.weighmentAssessment.WeighmentAssessmentEBean;
import model.portOperation.transaction.wharfageEndorsement.WharfageEndorsementHeaderEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.view.PortAssessmentApplicationNoViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;
import controller.common.pageControl.CntCombo;
import controller.portOperation.transaction.wharfageEndorsement.WharfageEndorsementAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class WeighmentAssessmentAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Transaction.Weighment Assessment.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Weighment Assessment.Edit";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Weighment Assessment.Show";

	IWeighmentAssessmentSBeanGeneric objLocalRemote = null;
	
	//private ArrayList<CntCombo> doDcFlagDesc;
	
	private WeighmentAssessmentEBean bean;
	private ArrayList<CntCombo> statusFlagDescDesc;
	private ArrayList<CntCombo> ddCashChequeDesc;
	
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

	public WeighmentAssessmentAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		ddCashChequeDesc = new ArrayList<CntCombo>();
		ddCashChequeDesc.add(new CntCombo("D", "DD")); 
		ddCashChequeDesc.add(new CntCombo("C", "Cash"));
		ddCashChequeDesc.add(new CntCombo("Q", "Cheque"));
		
		statusFlagDescDesc = new ArrayList<CntCombo>();
		statusFlagDescDesc.add(new CntCombo("D", "Draft")); 
		statusFlagDescDesc.add(new CntCombo("S", "Submit"));
				
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.util.IGenericSBean.IPermitAreaSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IWeighmentAssessmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("WeighmentAssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IWeighmentAssessmentSBeanGeneric) obj;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		bean = new WeighmentAssessmentEBean();
		bean.setService_code("S/61");
		bean.setService_code_name("WEIGHMENT");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
//		this.getSession(zone);
		
//		bean=new WeighmentEBean();
//		bean.setWeighment_date(new Date());
		return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((WeighmentAssessmentAction) actn).getBean();
			
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			String id = ((String[])ret)[2];
			ControllerUtil.setPageSuccessMessage(request,
					"Weighment Assessment Added Successfully -  <b><font color='navy'>"+id+"</font></b>");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			bean.setRef_assessment_no(((String[])ret)[1]);
			bean.setRef_cfs_no(((String[])ret)[2]);
			((WeighmentAssessmentAction) actn).setBean(bean);
			return edit(request,response,actn);//"add"; // Forward name
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			return show(request,response,actn);//"add"; // Forward name
		}
		
//		ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
		
		
//		showForAdd(request, response);
//		
//		return "add"; // Forward name
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate(),
				sesInfo.getUserInfo().getSelectedZoneID()
						};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,WeighmentAssessmentEBean.class.getName());
		
		return "add"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-JUN-2012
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
	* Method Name:			edit
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zone = sesInfo.getUserInfo().getSelectedZoneID();
		
		//this.getSession(zone);
		
		if (actn != null)
        {
			bean = ((WeighmentAssessmentAction) actn).getBean();
		}
		DecimalFormat decim = new DecimalFormat("#0.00");
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		WeighmentAssessmentEBean ret = new WeighmentAssessmentEBean();
		if(pkValArry.length>0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
			Object[] param={pkValArry[0],pkValArry[1]};
			ret = (WeighmentAssessmentEBean) objLocalRemote.getByPK(param);
		}
		
		else {
			String ref_ass_no=bean.getRef_assessment_no();
			String ref_cfs_no=bean.getRef_cfs_no();
			Object[] param={ref_ass_no,ref_cfs_no};
			ret = (WeighmentAssessmentEBean) objLocalRemote.getByPK(param);
   }
		
		
//		WeighmentAssessmentEBean ret = (WeighmentAssessmentEBean) objLocalRemote.getByPK(param);
		
		ret.setService_code("S/61");
		ret.setService_code_name("WEIGHMENT");
		String assess_qty_in_ton =ret.getAssess_qty_in_ton();
		String rate_of_weighment =ret.getRate_of_weighment();
		String ref_assess_amt=ret.getRef_assess_amt();
		String ref_assess_st=ret.getRef_assess_st();
		String ref_assess_edu_cess=ret.getRef_assess_edu_cess();
		String ref_assess_h_edu_cess=ret.getRef_assess_h_edu_cess();
		String ref_assess_tds=ret.getRef_assess_tds();
		String ref_assess_tot_amt=ret.getRef_assess_tot_amt();
		
		ret.setAssess_qty_in_ton(decim.format(Double.parseDouble(assess_qty_in_ton)));
		ret.setRate_of_weighment(decim.format(Double.parseDouble(rate_of_weighment)));
		ret.setRef_assess_amt(decim.format(Double.parseDouble(ref_assess_amt)));
		ret.setRef_assess_st(decim.format(Double.parseDouble(ref_assess_st)));
		ret.setRef_assess_edu_cess(decim.format(Double.parseDouble(ref_assess_edu_cess)));
		ret.setRef_assess_h_edu_cess(decim.format(Double.parseDouble(ref_assess_h_edu_cess)));
		ret.setRef_assess_tds(decim.format(Double.parseDouble(ref_assess_tds)));
		ret.setRef_assess_tot_amt(decim.format(Double.parseDouble(ref_assess_tot_amt)));
		
		if (actn != null)
		{
			((WeighmentAssessmentAction) actn).setBean(ret);			
		}		
		if(ret.getStatus_flag().equals("S"))
			ControllerUtil.enableViewMode(request);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		27-JUN-2012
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
			bean = ((WeighmentAssessmentAction) actn).getBean();
		}
		String param[]={bean.getRef_assessment_no(),bean.getRef_cfs_no()};
		WeighmentAssessmentEBean oldBean = (WeighmentAssessmentEBean) objLocalRemote.getByPK(param);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Weighment Assessment Modified Successfully");
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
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
		bean = ((WeighmentAssessmentAction) actn).getBean();
		
//		ControllerUtil.multiEntryAddEdit(actn,assDetailBean,"ASSESSMENT_DETAIL_GRID",request,
//				DemurrageEndorsementAssessDtlEBean.class.getName(),null,null,null);// M.E.
		
				
//		((DemurrageEndorsementAction) actn).setAssDetailBean(null);
//		ControllerUtil.setActiveTag(request, "1");
		String param[]={bean.getRef_assessment_no(),bean.getRef_cfs_no()};
		WeighmentAssessmentEBean oldBean = (WeighmentAssessmentEBean) objLocalRemote.getByPK(param);
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		bean.setStatus_flag("S");
		Object ret = objLocalRemote.confirm(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Weighment Assessment Updated Successfully ");
		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageErrorMessage(request, ""+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		27-JUN-2012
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
	* Date of Creation:		27-JUN-2012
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
//		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
//		{
//			return validateAddEdit(request, response, actn, "edit");
//		}
		
		return null;
	}

	public WeighmentAssessmentEBean getBean() {
		return bean;
	}

	public void setBean(WeighmentAssessmentEBean bean) {
		this.bean = bean;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		27-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName)
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
	//	String chkFldErrMsg = null;
		if (actn != null)
		{
			bean = ((WeighmentAssessmentAction) actn).getBean();
		}

		if (bean != null) 
		{
		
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
			/*chkFldErrMsg = ValidateUtil.chkFld(bean.getBill_to_party_name(),
					"Bill TO Party", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.bill_to_party_name", chkFldErrMsg);
				found = true;
			}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAssess_qty_in_ton(),
					"Assess Qty In Ton", "M");
			if (chkFldErrMsg != null) {
				addFieldError("bean.assess_qty_in_ton", chkFldErrMsg);
				found = true;
			}
			
			boolean notInRange=false;
			boolean  nan =false;
			boolean  wrongFormat =false;
			 
			 if( bean.getAssess_qty_in_ton().isEmpty() == false || bean.getAssess_qty_in_ton().length() > 0)
				{
					
					try
					{					
						BigDecimal av1 = new BigDecimal(bean.getAssess_qty_in_ton());
						BigDecimal av2 = new BigDecimal("1000000000000");
						if (av1.doubleValue() < 0 || av1.doubleValue() >= av2.doubleValue()) {

							notInRange = true;
						}
						//Check Format
						int size = bean.getAssess_qty_in_ton().length();
					    int indexOfDecimalPt = bean.getAssess_qty_in_ton().indexOf('.');
				    	if((indexOfDecimalPt >= 0 && indexOfDecimalPt + 2 < size - 1) )
					    {
				    		wrongFormat = true;
					    }
						
					}
					catch(Exception ne)
					{
						nan = true;
					}
					if(nan)
					{
						ControllerUtil.setActiveTag(request, "0");
						addFieldError("bean.assess_qty_in_ton","Assess Qty In Ton should be numeric.");
						found = true;
					}
					if(notInRange || wrongFormat)
					{
						ControllerUtil.setActiveTag(request, "0");
						addFieldError("bean.assess_qty_in_ton","Assess Qty In Ton must be between 0 to 999999999999.99");
						found = true;			
					}
				}// End of If Block.
			
			
//			if(bean.getRef_assess_dd_cash_chq_flg().equals("Q"))
//			{
//				chkFldErrMsg = ValidateUtil.chkFld(bean.getRef_assess_inst_no(),"Cheque No.", "M");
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
			
		}
		if (found)
		{	
			try {
				showForAdd(request, response);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);		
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
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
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
		/*String strPKs = (String) request.getParameter("pk");
		Object ret =null;*/
		/** below field added by prosenjit on 28.01.2013 **/
		
		if (actn != null)
        {
			bean = ((WeighmentAssessmentAction) actn).getBean();
		}
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		String assess_no = "";
		String cfs_no ="";
		Object ret =null;
		if(pkValArry.length > 0)
			{
				int i = 0;
				while (stPkValues.hasMoreTokens())
				 pkValArry[i++] = stPkValues.nextToken();
				 assess_no = pkValArry[0];
				 cfs_no = pkValArry[0];
			}		
		else{
//			strPKs=bean.getRef_assessment_no()+","+bean.getRef_cfs_no()+",D";
			assess_no= bean.getRef_assessment_no();
			cfs_no= bean.getRef_cfs_no();
		}	
		String[] pk = {assess_no,cfs_no};
		
		ret = objLocalRemote.delete(pk);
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
		
		return show(request,response,actn);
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
		
		String ref_assessment_no=request.getParameter("ref_assessment_no_rs");
		String ref_assessment_date=request.getParameter("ref_assessment_date_s_rs");
		String ref_cfs_no=request.getParameter("ref_cfs_no_rs");
		String ref_cfs_amend_no=request.getParameter("ref_cfs_amend_no_rs");
		String appl_no=request.getParameter("appl_no_rs");
		String assess_qty_in_ton=request.getParameter("assess_qty_in_ton_rs");
		String rate_of_weighment=request.getParameter("rate_of_weighment_rs");
		String ref_assess_amt=request.getParameter("ref_assess_amt_rs");
		String ref_assess_tot_amt=request.getParameter("ref_assess_tot_amt_rs");
		String bill_to_party_name=request.getParameter("bill_to_party_name_rs");
		String status=request.getParameter("statusDesc_rs");
		if(status==null){
			status="";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		
		String[] obArry = {
				ref_assessment_no,
				ref_assessment_date,
				ref_cfs_no,
				ref_cfs_amend_no,
				appl_no,
				assess_qty_in_ton,
				rate_of_weighment,
				ref_assess_amt,
				ref_assess_tot_amt,
				bill_to_party_name,
				status,			
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,WeighmentAssessmentEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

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
	public String lookupApplicationLOV1(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpApplicationNo(zoneId);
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
	
	/*********************************************************************
	*
	* Method Name:			billGenerate
	* Date of Creation:		03-DECEMBER-2012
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
