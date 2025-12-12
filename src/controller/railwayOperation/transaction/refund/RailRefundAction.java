package controller.railwayOperation.transaction.refund;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.railwayOperation.transaction.endorsement.EndorsementHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.VesselDetailEBean;
import model.railwayOperation.transaction.refund.IRailRefundSBeanGeneric;
import model.railwayOperation.transaction.refund.RailRefundDtlEBean;
import model.railwayOperation.transaction.refund.RailRefundHdrEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class RailRefundAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;

	IRailRefundSBeanGeneric objLocalRemote = null;
	private RailRefundHdrEBean bean;
	
	
	private static final String  ADD_PAGE_NAME="Railway Operation.Transaction.Refund.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Transaction.Refund.Edit";
	private static final String VIEW_PAGE_NAME="Railway Operation.Transaction.Refund.View";
	private static final String SHOW_PAGE_NAME="Railway Operation.Transaction.Refund.Show";	
	private static final String REFUND_NOREFUND_PAGE_NAME="Railway Operation.Transaction.Refund/No Refund";
	
	private ArrayList<CntCombo> cargoContFlagDesc;
	private ArrayList<CntCombo> refundedDesc;
	private ArrayList<CntCombo> paymentModeDesc;
	
	public RailRefundAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		
		cargoContFlagDesc = new ArrayList<CntCombo>();
		cargoContFlagDesc.add(new CntCombo("C", "Cargo"));
		cargoContFlagDesc.add(new CntCombo("T", "Container")); 
		
		refundedDesc = new ArrayList<CntCombo>();
		refundedDesc.add(new CntCombo("Y", "Yes"));
		refundedDesc.add(new CntCombo("N", "No"));
		
		paymentModeDesc = new ArrayList<CntCombo>();
		paymentModeDesc.add(new CntCombo("P", "PCS"));
		paymentModeDesc.add(new CntCombo("E", "EDI"));
		paymentModeDesc.add(new CntCombo("S", "Counter"));
		
		return null;

	}
	
	

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRailRefundSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RailRefundSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRailRefundSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-MAY-2012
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
	* Date of Creation:		03-MAY-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddDtl")) 
		{
			return validateDtl(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditDtl")) 
		{
			return validateDtl(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateDtl
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			dtlBean = ((RailRefundAction) actn).getDtlBean();
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getAsst_bill_no(),"Assesment Bill No","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("dtlBean.asst_bill_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getCargo_cont_flag(),"Cargo/Container Flag","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("dtlBean.cargo_cont_flag",chkFldErrMsg);
			found = true;
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"REFUND_DTL_GRID"};
				String ebeanClassName[]={RailRefundDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}

	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

		private Object validateAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((RailRefundAction) actn).getBean();
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getRefund_date(),"Refund Date","MD",null, null); 
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.refund_date_s",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getEndr_bill_no(),"Endorsement No","M");
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.endr_bill_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getEndorse_date(),"Endorsement Date","MD",null, null); 
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.endorse_date_s",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_cd(),"Agent","M");
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.agent_cd",chkFldErrMsg);
			found = true;
		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"REFUND_DTL_GRID"};
				String ebeanClassName[]={RailRefundDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				//  Auto-generated catch block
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
	* Method Name:			add
	* Date of Creation:		03-MAY-2012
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
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		03-MAY-2012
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
			bean = ((RailRefundAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		@SuppressWarnings("rawtypes")
		ArrayList dtlList =ControllerUtil.multiEntryCollectAll("REFUND_DTL_GRID",request);// M.E. ************************
		bean.setRefundDtl(dtlList);// M.E. ************************
		
		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Added Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"REFUND_DTL_GRID"};
				String ebeanClassName[]={RailRefundDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((RailRefundAction) actn).setBean(null);
		return show( request,response, actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings( "rawtypes")
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		
		RailRefundHdrEBean ret = (RailRefundHdrEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((RailRefundAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Detail Tab
		ArrayList dtl = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getRefundDtl().toArray(), RailRefundDtlEBean.class.getName());
		ret.setRefundDtl(null);
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "REFUND_DTL_GRID",dtl,RailRefundDtlEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("REFUND_DTL_GRID", request, dtl,actn);
	
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ArrayList dtl =ControllerUtil.multiEntryCollectAll("REFUND_DTL_GRID",request);
		
		if (actn != null) {
			bean = ((RailRefundAction) actn).getBean();
		}
		
		String[] pk = {bean.getRefund_bill_no()};
		RailRefundHdrEBean oldBean = (RailRefundHdrEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		bean.setRefundDtl(dtl);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Modified Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
	
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-MAY-2012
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
	* Date of Creation:		18-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
			String refundBillNo= request.getParameter("refund_bill_no_rs");
			String refundDt_s= request.getParameter("refund_date_s_rs");
			String totRefundAmt= request.getParameter("tot_refund_amt_rs");
			
			
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			
			
			String[] obArry = {
					refundBillNo,
					refundDt_s,
					totRefundAmt,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
			
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,RailRefundHdrEBean.class.getName());
			}
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			return "show"; // Forward name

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
				String strPKs = (String) request.getParameter("pk");

				Object ret =null;
				ret = objLocalRemote.delete(strPKs);
				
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
					al.add("Cannot Deleted Record,Load/Unload Flag is not null for this record");
					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
					
				}
					return show(request,response,actn);
			}

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private RailRefundDtlEBean dtlBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForDtl
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		dtlBean = ((RailRefundAction) actn).getDtlBean();
		
		String Grid[]={"REFUND_DTL_GRID"};
		String Ebean[]={RailRefundDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,dtlBean,"REFUND_DTL_GRID",request,RailRefundDtlEBean .class.getName(),null,Grid,Ebean);// M.E.
		
		((RailRefundAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddDtl
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForDtl(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditDtl
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickDtl
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((RailRefundAction)actn).getDtlBean(), "REFUND_DTL_GRID", "bean", "dtlBean", request);
		ControllerUtil.setActiveTag(request, "1");
		RailRefundDtlEBean dtlEBean = ((RailRefundAction)actn).getDtlBean();
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			if (dtlEBean.getRefunded().equalsIgnoreCase("Y")) 
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDtl
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, VesselDetailEBean.class, "REFUND_DTL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteDtl(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else {
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"REFUND_DTL_GRID"};
		String ebeanClassName[]={VesselDetailEBean.class.getName()};
		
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
	

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//DETAIL ENTRY EMD
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	
	/*********************************************************************
	*
	* Method Name:			lookUpForVslDtl
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpForVslDtl(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		String params=request.getParameter("paramLists");
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpForVslDtl(params);
//		if (ret != null)
//		try {
//			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return "lookup"; // Forward name
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEndorsmentNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupEndorsmentNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupEndorsment(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, EndorsementHdrEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
		
	}

	/*********************************************************************
	*
	* Method Name:			populateEndorsementDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	public String populateEndorsementDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
	
		if (actn != null)
		{
			bean = ((RailRefundAction) actn).getBean();
		}
		String[] params={bean.getEndr_bill_no()};
		
		ArrayList<Object> endorsementDtlList=(ArrayList<Object>)objLocalRemote.populateEndorsementDtl(params);
		
		if (endorsementDtlList != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"REFUND_DTL_GRID",endorsementDtlList,RailRefundDtlEBean.class.getName());
			
		}	
		ControllerUtil.multiEntryArrangeAll("REFUND_DTL_GRID", request, endorsementDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		//calculating detail values and set to hdr fields:Starts //
		
		@SuppressWarnings("rawtypes")
		ArrayList dtlList =ControllerUtil.multiEntryCollectAll("REFUND_DTL_GRID",request);// M.E. ************************
		
//ASSESSED_AMT, ASSESSED_TOT_AMT, ASSESSED_TOT_SER_TAX, ACTUAL_AMT, ACTUAL_TOT_AMT, ACTUAL_TOT_SER_TAX, TOT_REFUND_AMT, TOT_REFUND_SER_TAX, NET_REFUND_AMT, 
		
			DecimalFormat zeroDForm = new DecimalFormat("#");	

			double assAmt=0;
			double assTotalAmt=0;
			double assTotalStAmt=0;
			double actAmt=0;
			double actTotalAmt=0;
			double actTotalStAmt=0;
			double totalRefundAmt=0;
			double totalRefundSTAmt=0;
			double netRefundAmt=0;
			
			
			for(int i=0;i<dtlList.size();i++)
			{
				RailRefundDtlEBean refundDtl=(RailRefundDtlEBean) dtlList.get(i);
				
				if(refundDtl.getAss_amt()!=null)
				{
					double dtlAssAmt=Double.parseDouble(refundDtl.getAss_amt());
					assAmt=assAmt+dtlAssAmt;
					assAmt=Double.valueOf(zeroDForm.format(Math.round(assAmt)));
					
				}
				
				boolean assSt=false;
				boolean ass=false;
				double dtlAssAmt=0;
				double dtlAssStAmt=0;
				if(refundDtl.getAss_st_amt()!= null)
				{
					dtlAssAmt=Double.parseDouble(refundDtl.getAss_amt());
					assSt=true;
						
				}
				if(refundDtl.getAss_amt()!= null )
				{
					dtlAssStAmt=Double.parseDouble(refundDtl.getAss_st_amt());
					ass=true;
				}
				if (assSt && ass) 
				{
					assTotalAmt = assTotalAmt + dtlAssAmt + dtlAssStAmt;
					assTotalAmt=Double.valueOf(zeroDForm.format(Math.round(assTotalAmt)));
				}
				
				if(refundDtl.getAss_st_amt()!=null)
				{
					double dtlAssSTAmt=Double.parseDouble(refundDtl.getAss_st_amt());
					assTotalStAmt=assTotalStAmt+dtlAssSTAmt;
					assTotalStAmt=Math.round(assTotalStAmt);
					
				}
				
				if(refundDtl.getAct_amt()!=null)
				{
					double dtlActTotalAmt=Double.parseDouble(refundDtl.getAct_amt());
					actAmt=actAmt+dtlActTotalAmt;
					actAmt=Double.valueOf(zeroDForm.format(Math.round(actAmt)));
					
				}
				
				boolean actSt=false;
				boolean act=false;
				double dtlActAmt=0;
				double dtlActStAmt=0;
				if(refundDtl.getAct_st_amt()!= null)
				{
					dtlActAmt=Double.parseDouble(refundDtl.getAct_st_amt());
					actSt=true;
						
				}
				if(refundDtl.getAct_amt()!= null )
				{
					dtlActStAmt=Double.parseDouble(refundDtl.getAct_amt());
					act=true;
				}
				if (actSt && act) 
				{
					actTotalAmt=actTotalAmt+dtlActAmt+dtlActStAmt;
					actTotalAmt=Double.valueOf(zeroDForm.format(Math.round(actTotalAmt)));
				}

				
				if(refundDtl.getAct_st_amt()!=null)
				{
					double dtlactTotalStAmt=Double.parseDouble(refundDtl.getAct_st_amt());
					actTotalStAmt=actTotalStAmt+dtlactTotalStAmt;
					actTotalStAmt=Double.valueOf(zeroDForm.format(Math.round(actTotalStAmt)));
					
				}
				
				boolean refSt=false;
				boolean refAmt=false;
				double dtlRefundSTAmt=0;
				double dtlRefundAmt=0;
				
				if(refundDtl.getRefund_amt()!= null)
				{
					dtlRefundAmt=Double.parseDouble(refundDtl.getRefund_amt());
					refAmt=true;
						
				}
				if(refundDtl.getRefund_st_amt()!= null )
				{
					dtlRefundSTAmt=Double.parseDouble(refundDtl.getRefund_st_amt());
					refSt=true;
				}
				if (refAmt && refSt) 
				{
					totalRefundAmt=totalRefundAmt+dtlRefundAmt+dtlRefundSTAmt;
					totalRefundAmt=Double.valueOf(zeroDForm.format(Math.round(totalRefundAmt)));
				}
     //System.out.println("totalRefundAmt :::"+totalRefundAmt);
				
				boolean assStAmt=false;   
				boolean actStAmt=false;
				double dtlAssSTAmt=0;
				double dtlActSTAmt=0;
				
				if(refundDtl.getAss_st_amt()!= null)
				{
					dtlAssSTAmt=Double.parseDouble(refundDtl.getAss_st_amt());
					assStAmt=true;
						
				}
				if(refundDtl.getAct_st_amt()!= null )
				{
					dtlActSTAmt=Double.parseDouble(refundDtl.getAct_st_amt());
					actStAmt=true;
				}
				if (assStAmt && actStAmt) 
				{
					totalRefundSTAmt=totalRefundSTAmt+(dtlAssSTAmt-dtlActSTAmt);
					totalRefundSTAmt=Double.valueOf(zeroDForm.format(Math.round(totalRefundSTAmt)));
				}
				
				
				boolean totAssAmt=false;
				boolean totActAmt=false;
				double dtlTotAssAmt=0;
				double dtlTotalActAmt=0;
				
				if(refundDtl.getTot_ass_amt()!= null)
				{
					dtlTotAssAmt=Double.parseDouble(refundDtl.getTot_ass_amt());
					totAssAmt=true;
						
				}
				if(refundDtl.getTot_act_amt()!= null )
				{
					dtlTotalActAmt=Double.parseDouble(refundDtl.getTot_act_amt());
					totActAmt=true;
				}
				if (totAssAmt && totActAmt) 
				{
					netRefundAmt=netRefundAmt+(dtlTotAssAmt-dtlTotalActAmt);
					netRefundAmt=Double.valueOf(zeroDForm.format(Math.round(netRefundAmt)));
				}
				System.out.println("netRefundAmt :::"+netRefundAmt);
      
				bean.setAssessed_amt(Double.toString(assAmt));
				bean.setAssessed_tot_amt(Double.toString(assTotalAmt));
				bean.setAssessed_tot_ser_tax(Double.toString(assTotalStAmt));
				bean.setActual_amt(Double.toString(actAmt));
				bean.setActual_tot_amt(Double.toString(actTotalAmt));
				bean.setActual_tot_ser_tax(Double.toString(actTotalStAmt));
			//	bean.setTot_refund_amt(Double.toString(totalRefundAmt));
				bean.setTot_refund_amt(Double.toString(Double.valueOf(zeroDForm.format(Math.round(assTotalAmt)))-Double.valueOf(zeroDForm.format(Math.round(actTotalAmt)))));
				
				bean.setTot_refund_ser_tax(Double.toString(totalRefundSTAmt));
				bean.setNet_refund_amt(Double.toString(netRefundAmt));
			}
		
		//calculating detail values and set to hdr fields:Ends //
		return "add";
	}
	
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	public RailRefundHdrEBean getBean() {
		return bean;
	}

	public void setBean(RailRefundHdrEBean bean) {
		this.bean = bean;
	}

	public RailRefundDtlEBean getDtlBean() {
		return dtlBean;
	}

	public void setDtlBean(RailRefundDtlEBean dtlBean) {
		this.dtlBean = dtlBean;
	}

	public ArrayList<CntCombo> getCargoContFlagDesc() {
		return cargoContFlagDesc;
	}

	public void setCargoContFlagDesc(ArrayList<CntCombo> cargoContFlagDesc) {
		this.cargoContFlagDesc = cargoContFlagDesc;
	}

	public ArrayList<CntCombo> getRefundedDesc() {
		return refundedDesc;
	}

	public void setRefundedDesc(ArrayList<CntCombo> refundedDesc) {
		this.refundedDesc = refundedDesc;
	}
	
	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
}
