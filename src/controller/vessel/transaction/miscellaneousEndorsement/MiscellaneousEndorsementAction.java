package controller.vessel.transaction.miscellaneousEndorsement;


import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.transaction.miscellaneousEndorsement.IMiscellaneousEndorsementSBeanGeneric;
import model.vessel.transaction.miscellaneousEndorsement.MiscellaneousEndorsementDetailEBean;
import model.vessel.transaction.miscellaneousEndorsement.MiscellaneousEndorsementEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;






public class MiscellaneousEndorsementAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	IMiscellaneousEndorsementSBeanGeneric objLocalRemote = null;
	
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Miscellaneous Endorsement.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Miscellaneous Endorsement.View";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Miscellaneous Endorsement.Show";
	
	private ArrayList<CntCombo> billingModeFlagDesc;
	private ArrayList<CntCombo> stAppliFlagDesc;
	private ArrayList<CntCombo> tdsAppliFlagDesc;
	private ArrayList<CntCombo> marineTrafficFlagDesc;
	
	private MiscellaneousEndorsementEBean bean;
	private MiscellaneousEndorsementDetailEBean miscEndorsementDtlBean;
	
	public MiscellaneousEndorsementAction() {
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
		marineTrafficFlagDesc = new ArrayList<CntCombo>();
		
		marineTrafficFlagDesc.add(new CntCombo("M", "Marine"));
		marineTrafficFlagDesc.add(new CntCombo("T", "Traffic"));
		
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
	
	private IMiscellaneousEndorsementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("MiscellaneousEndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IMiscellaneousEndorsementSBeanGeneric) obj;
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
		
		if (vTask != null && vTask.equals("onOkClickForMiscEndorsementDtlOnAddPage"))
		{
		return validateMiscEndorsementDtlForAddEdit(request, response, actn, "add");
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
		
		if (vTask != null && vTask.equals("onOkClickForMiscEndorsementDtlOnEditPage"))
		{
		return validateMiscEndorsementDtlForAddEdit(request, response, actn, "edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION ENDS */
		
		if (vTask != null && vTask.equals("populateCalculateDtl"))
		{
		return validateCalculate(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.equals("populateCalculateDtl"))
		{
		return validateCalculate(request, response, actn, "edit");
		}
		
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
	
	private Object validateCalculate(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;	
  
		
		if (actn != null)
		{
			miscEndorsementDtlBean = ((MiscellaneousEndorsementAction) actn).getMiscEndorsementDtlBean();
		}

		if (bean != null) {
			
			chkFldErrMsg = ValidateUtil.chkFld(miscEndorsementDtlBean.getService_amt(),"Service Amount","MPF#10,2");
			if (chkFldErrMsg != null) {
			addFieldError("miscEndorsementDtlBean.amt",chkFldErrMsg);
			found = true;
			}
		}
		if (found)
		{	
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			  return (Object) new Object[] { pageName, getFieldErrors() };
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				return (Object) new Object[] { pageName, getFieldErrors() };
			}
			
		} 
		else
		{
			return null;
		}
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
		boolean found = false;
		//boolean nan = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((MiscellaneousEndorsementAction) actn).getBean();
		}
		
		if(bean!=null)
		{
			chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent(),"Agent","M");
			if (chkFldErrMsg != null) {				
				addFieldError("bean.agent",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getEndorse_date_s(),"Endorsement Date","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.endorse_date_s",chkFldErrMsg);
				found = true;
			}
			
			
			if(bean.getMarine_trafic_flag().equalsIgnoreCase("M"))
			{
				chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
				if (chkFldErrMsg != null) 
				{
					addFieldError("bean.vessel_no",chkFldErrMsg);
					found = true;
				}
			}
		}
		
		if(bean.getEndorse_date_s().isEmpty()== false || bean.getEndorse_date_s().length()>0)
		{
			
			Date currentDate =new Date();
			Date beanDate=bean.getEndorse_date();
			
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
			
			if (currentDate.after(
					beanDate)) {
    			addFieldError(
						"bean.endorse_date_s",
						"Endorsement Date should be equal or greater than Current Date");
				found = true;
			}
		}
// priyanka starts:atleast one detail should be added //		
		if(bean.getVessel_no()!= null)
		{				
			try {
				@SuppressWarnings("rawtypes")
				ArrayList dtlList = ControllerUtil.multiEntryCollectAll("miscEndorsementDtl_grid_id",request);
				
				if(dtlList.size() <= 0)
				{
					if(bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().trim().length() <= 0)
					{
						ControllerUtil.setActiveTag(request, "0");
					}
					else
					{
					   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Detail");
										
					   ControllerUtil.setActiveTag(request, "0");
					   found = true;
					}
				}
			}catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
// priyanka ends:atleast one detail should be added //				
		if (found)
		{	
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				return (Object) new Object[] { "add", getFieldErrors() };
			}	
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				return (Object) new Object[] { "edit", getFieldErrors() };
			}
			
		} 
		else
		{
			return null;
		}
	}
	/*********************************************************************
	*
	* Method Name:			validateMiscEndorsementDtlForAddEdit
	* Date of Creation:		09-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateMiscEndorsementDtlForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg = null;	
  
		
		if (actn != null)
		{
			miscEndorsementDtlBean = ((MiscellaneousEndorsementAction) actn).getMiscEndorsementDtlBean();
		}

		if (bean != null) {
			
			chkFldErrMsg = ValidateUtil.chkFld(miscEndorsementDtlBean.getService_amt(),"Service Amount","PF#10,2");
			if (chkFldErrMsg != null) {
			addFieldError("miscEndorsementDtlBean.amt",chkFldErrMsg);
			found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(miscEndorsementDtlBean.getSt_amt(),"Service Tax","PF#8,2");
			if (chkFldErrMsg != null) {
			addFieldError("miscEndorsementDtlBean.st_amt",chkFldErrMsg);
			found = true;
			}
			chkFldErrMsg = ValidateUtil.chkFld(miscEndorsementDtlBean.getTot_amt(),"Total Amount","PF#10,2");
			if (chkFldErrMsg != null) {
			addFieldError("miscEndorsementDtlBean.tot_amt",chkFldErrMsg);
			found = true;
			}
// Priyanka Starts //
//////////////////////validation for "only one detail is allowed":starts ////////////////////////
			
//	String lpk=request.getParameter("_SYS_MULTI_ENTRY_HIDDEN_miscEndorsementDtl_grid_id");
//	
//	if(bean.getVessel_no()!= null)
//	{				
//	try {
//	@SuppressWarnings("rawtypes")
//	ArrayList dtlList = ControllerUtil.multiEntryCollectAll("miscEndorsementDtl_grid_id",request);
//	
//	if(pageName.equals("add"))
//	{
//		if(lpk.equalsIgnoreCase("null"))
//		{
//			if(dtlList.size()>0)
//			{
//				ControllerUtil.setPageErrorMessage(request,"Can't Submit, Only One Detail Can be Submitted");
//				ControllerUtil.setActiveTag(request, "0");
//				found = true;
//			}
//		}
//		
//	}
//	if(pageName.equals("edit"))
//	{
//		if(dtlList.size()==0 || dtlList.size()>1)
//			{
//				ControllerUtil.setPageErrorMessage(request, "Can't Submit, Only One Detail Can be Submitted");
//				ControllerUtil.setActiveTag(request, "0");
//				found = true;
//			}
//		else
//			{
//				if(miscEndorsementDtlBean.getMisc_cfs_no() == null || miscEndorsementDtlBean.getMisc_cfs_no().length() <= 0)
//				{
//					ControllerUtil.setActiveTag(request, "0");
//				}
//			}
//	}
//	} catch (Exception e) {
//	// TODO Auto-generated catch block
//	e.printStackTrace();
//	}
//	}
//////////////////////validation for "only one detail is allowed":ends ////////////////////////	
//Priyanka Ends //			

		}
			
			ControllerUtil.setActiveTag(request, "0");
			
			if (found)
			{		
				String[] gridId={"miscEndorsementDtl_grid_id"};
				String[] ebeanClassName={MiscellaneousEndorsementDetailEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);// M.E.
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}			
				if(pageName.equals("add"))
				{
				  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
				}
				else if(pageName.equals("edit"))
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
		
		String endrNo= request.getParameter("endr_no_rs");
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselNm= request.getParameter("vessel_name_rs");
		String agent=request.getParameter("agent_rs");
		String endrDt=request.getParameter("endorse_date_s_rs");
		String billingFlag= request.getParameter("billingModeFlagDesc_rs");
		String totAmt= request.getParameter("tot_amt_rs");
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				endrNo,
				vesselNo,
				vesselNm,
				agent,
				endrDt,
				billingFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),
				totAmt
						  };
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,MiscellaneousEndorsementEBean.class.getName());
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
       
		if(actn != null)
		{
			bean=((MiscellaneousEndorsementAction) actn).getBean();
		}
		if(bean==null)
		{
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		
		MiscellaneousEndorsementEBean mscEndEBean = new MiscellaneousEndorsementEBean();
		Date Currentdate =new Date();
		DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		String cuttentdatetime = datetime.format(Currentdate);
		mscEndEBean.setEndorse_date_s(cuttentdatetime);
		
		((MiscellaneousEndorsementAction) actn).setBean(mscEndEBean);
		
		MiscellaneousEndorsementDetailEBean mcdBean = new MiscellaneousEndorsementDetailEBean();
		
		mcdBean.setService_amt("0");
		mcdBean.setTot_amt("0");
		mcdBean.setTds("0");
		mcdBean.setSt_amt("0");
		mcdBean.setEdu_cess("0");
		mcdBean.setH_edu_cess("0");
		
		mcdBean.setAsst_amt("0");
		mcdBean.setAsst_edu_cess("0");
		mcdBean.setAsst_h_edu_cess("0");
		mcdBean.setAsst_st_amt("0");
		mcdBean.setAsst_tds("0");
		mcdBean.setAsst_tot_amt("0");
	
		
		((MiscellaneousEndorsementAction) actn).setMiscEndorsementDtlBean(mcdBean);
		}
		
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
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
	
	@SuppressWarnings({ "unchecked", "rawtypes", "static-access" })
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((MiscellaneousEndorsementAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
	        
		ControllerUtil.setAuditInfo(request, bean);
		
		// Detail
		
		ArrayList miscEndorsementDtlList = ControllerUtil.multiEntryCollectAll("miscEndorsementDtl_grid_id",request);// M.E. ************************
		bean.setMiscEndorsementDtlEBean(miscEndorsementDtlList);
	
		String[] ret = (String[]) objLocalRemote.add(bean);
		if(ret.length==3)
		{
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Miscellaneous Endorsement Program Added Successfully with Endorsement No : <b>"+((String[])ret)[1]+"</b> And Additional CFS No : <b>"+((String[])ret)[2]+"</b>" );
				} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);	
				return "add";
			}
		}
		else if(ret.length==2)
		{
			if (((String[])ret)[0].equals("success"))
			{	
				ControllerUtil.setPageSuccessMessage(request,
						"Miscellaneous Endorsement Program Added Successfully with Endorsement No : <b>"+((String[])ret)[1]+"</b>" );
				} else {
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);	
				return "add";
			}
		}
		
		ControllerUtil.multiEntryClean(request);
		((MiscellaneousEndorsementAction) actn).setBean(null);
		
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
      
		ControllerUtil.enableViewMode(request);
		String strPKs = (String) request.getParameter("pk");
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		MiscellaneousEndorsementEBean ret = (MiscellaneousEndorsementEBean) objLocalRemote.getByPK(strPKs);
		
		ArrayList miscEndorsementDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getMiscEndorsementDtlEBean().toArray(), MiscellaneousEndorsementDetailEBean.class.getName());
		
		ret.setMiscEndorsementDtlEBean(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"miscEndorsementDtl_grid_id",miscEndorsementDtlList,MiscellaneousEndorsementDetailEBean.class.getName());
			((MiscellaneousEndorsementAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("miscEndorsementDtl_grid_id", request, miscEndorsementDtlList,actn);// M.E. ************************
	
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		((MiscellaneousEndorsementAction) actn).setMiscEndorsementDtlBean(miscEndorsementDtlBean);
		ControllerUtil.enableViewMode(request);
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
			bean = ((MiscellaneousEndorsementAction) actn).getBean();
		}
		MiscellaneousEndorsementEBean oldBean = (MiscellaneousEndorsementEBean) objLocalRemote.getByPK(bean.getEndr_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		// Details
		
		ArrayList miscEndorsementDtlList = ControllerUtil.multiEntryCollectAll("miscEndorsementDtl_grid_id",request);// M.E. ************************
		bean.setMiscEndorsementDtlEBean(miscEndorsementDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Miscellaneous Endorsement Modified Successfully");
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
	/*****************************Detail Starts*************************/
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForMiscEndorsementDtlOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	@SuppressWarnings({ "static-access", "rawtypes" })
	public String onOkClickForMiscEndorsementDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForMiscEndorsementDtl(request,response,actn);
	//================================================================================================================================
	//	          Subhajit: total actual amount  and refund amount calculation : Starts
	//================================================================================================================================	
		Double total =0.00;
        BigDecimal finalTotal=new BigDecimal(total);
        BigDecimal totalAmt= new BigDecimal(total);
        
        Double refund =0.00;
        BigDecimal finalrefund=new BigDecimal(refund);
        BigDecimal refundAmt= new BigDecimal(refund);

		
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("miscEndorsementDtl_grid_id", request);
		
		for(int i=0;i<detailList.size();i++)
		{
			MiscellaneousEndorsementDetailEBean detail=(MiscellaneousEndorsementDetailEBean) detailList.get(i);
			if(detail.getService_amt()!=null)
			{				
				finalTotal = finalTotal.add(totalAmt.valueOf(Double.parseDouble(detail.getTot_amt())));
			}
			
			if(detail.getRefund_tot_amt()!=null)
			{
				finalrefund = finalrefund.add(refundAmt.valueOf(Double.parseDouble(detail.getRefund_tot_amt())));
			}
			
		}
		
		String gtot=finalTotal.toString();
		String grftot=finalrefund.toString();
		
		String gtotarray[]=gtot.replace('.', '#').split("#");
		String gfftotarray[]=grftot.replace('.', '#').split("#");
		
		bean.setActual_gtot_amt(gtotarray[0]);
		bean.setRefund_gtot_amt(gfftotarray[0]);
		
		//================================================================================================================================
		//	          Subhajit: total actual amount  and refund amount calculation : Ends
		//================================================================================================================================		
		
		return ret;

	}
	 
	/*********************************************************************
	*
	* Method Name:			onOkClickForMiscEndorsementDtlOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForMiscEndorsementDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		ControllerUtil.enableViewMode(request);
		String ret = onOkClickForMiscEndorsementDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForMiscEndorsementDtl
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForShipCertificateOnAddPage() and onOkClickForShipCertificateOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	private String onOkClickForMiscEndorsementDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		miscEndorsementDtlBean = ((MiscellaneousEndorsementAction) actn).getMiscEndorsementDtlBean();
		bean=((MiscellaneousEndorsementAction) actn).getBean();
	
		try {
				ControllerUtil.multiEntryAddEdit(actn, miscEndorsementDtlBean, "miscEndorsementDtl_grid_id", request,
						MiscellaneousEndorsementDetailEBean.class.getName(), null, null, null);
				((MiscellaneousEndorsementAction) actn).setMiscEndorsementDtlBean(null);
				ControllerUtil.setActiveTag(request, "0");
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
	
		String[] gridIds = { "miscEndorsementDtl_grid_id" };
		String[] ebeanClassName = { MiscellaneousEndorsementDetailEBean.class.getName() };

		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}
		

//=================================================================================================================	
//#######################################  Modified by Subhajit ###################################################
//=================================================================================================================	
	/*********************************************************************
	*
	* Method Name:			onGridClickForMiscEndorsementDtlOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForMiscEndorsementDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.enableViewMode(request);
		
		ControllerUtil.multiEntryGet(actn, ((MiscellaneousEndorsementAction)actn).getMiscEndorsementDtlBean(), "miscEndorsementDtl_grid_id", "bean", "miscEndorsementDtlBean", request);
		
		/*if(miscEndorsementDtlBean.getSt_appli_flag().equalsIgnoreCase("Y"))
		{
//			miscEndorsementDtlBean.setSt_appli_flag("True");
			miscEndorsementDtlBean.setStAppliFlagDesc("True");
		}
	if(miscEndorsementDtlBean.getSt_appli_flag().equalsIgnoreCase("N"))
		{
//			miscEndorsementDtlBean.setSt_appli_flag("False");
			miscEndorsementDtlBean.setStAppliFlagDesc("False");
		}
		
		if(miscEndorsementDtlBean.getTds_appli_flag().equalsIgnoreCase("Y"))
			{
				miscEndorsementDtlBean.setTds_appli_flag("True");
			}
		if(miscEndorsementDtlBean.getTds_appli_flag().equalsIgnoreCase("N"))
			{
				miscEndorsementDtlBean.setTds_appli_flag("False");
			}*/
		
		if(miscEndorsementDtlBean.getSt_appli_flag().equalsIgnoreCase("Y"))
		{
//			miscEndorsementDtlBean.setSt_appli_flag("True");
			miscEndorsementDtlBean.setStAppliFlagDesc("True");
		}
	if(miscEndorsementDtlBean.getSt_appli_flag().equalsIgnoreCase("N"))
		{
//			miscEndorsementDtlBean.setSt_appli_flag("False");
			miscEndorsementDtlBean.setStAppliFlagDesc("False");
		}
				
		String flag = request.getParameter("flag").toString();
		bean.setMarine_trafic_flag(flag);
		return onGridClickForMiscEndorsementDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForMiscEndorsementDtlOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForMiscEndorsementDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((MiscellaneousEndorsementAction)actn).getMiscEndorsementDtlBean(), "miscEndorsementDtl_grid_id", "bean", "miscEndorsementDtlBean", request);
		
		if(miscEndorsementDtlBean.getSt_appli_flag().equalsIgnoreCase("Y"))
			{
//				miscEndorsementDtlBean.setSt_appli_flag("True");
				miscEndorsementDtlBean.setStAppliFlagDesc("True");
			}
		if(miscEndorsementDtlBean.getSt_appli_flag().equalsIgnoreCase("N"))
			{
//				miscEndorsementDtlBean.setSt_appli_flag("False");
				miscEndorsementDtlBean.setStAppliFlagDesc("False");
			}
		
//		if(miscEndorsementDtlBean.getTds_appli_flag().equalsIgnoreCase("Y"))
//			{
//				miscEndorsementDtlBean.setTds_appli_flag("True");
//			}
//		if(miscEndorsementDtlBean.getTds_appli_flag().equalsIgnoreCase("N"))
//			{
//				miscEndorsementDtlBean.setTds_appli_flag("False");
//			}
		
	//	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return onGridClickForMiscEndorsementDtl(request,response,actn);
	}
	
	//=================================================================================================================	
	//#######################################  Modified by Subhajit ###################################################
	//=================================================================================================================	
	/*********************************************************************
	*
	* Method Name:			onGridClickForMiscEndorsementDtl
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForMiscEndorsementDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((MiscellaneousEndorsementAction)actn).getMiscEndorsementDtlBean(), "miscEndorsementDtl_grid_id", "bean", "miscEndorsementDtlBean", request);

		ControllerUtil.setActiveTag(request, "0");
		
		String[] gridIds={"miscEndorsementDtl_grid_id"};
		String[] ebeanClassName={MiscellaneousEndorsementDetailEBean.class.getName()};
		
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	//=================================================================================================================	
	//#######################################  Modified by Subhajit ###################################################
	//=================================================================================================================	
		if(ControllerUtil.multiEntryGetForward(request).equals("edit"))
			{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		else ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	//=================================================================================================================	
	//#######################################  Modified by Subhajit ###################################################
	//=================================================================================================================		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*****************************Detail Ens*************************/
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String lookUpVesselNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVesselNumber(new Object[]{params,zoneId});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, MiscellaneousEndorsementEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.setAttribute(ControllerUtil.Lookup_Disable_Value,"10###Bank A/C not Found");
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		String[] param=params.split(",");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList ret = (ArrayList) objLocalRemote.lookUpAgent(new Object[]{params,zoneId});
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, MiscellaneousEndorsementEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.setAttribute(ControllerUtil.Lookup_Disable_Value,"10###Bank A/C not Found");
		
		if (param[1]!=null) 
		{
			if (param[1].equals("M")) {
				request.setAttribute(ControllerUtil.Lookup_Disable_Value,"3###Bank A/C not Found");
			} else if (param[1].equals("T")) {
				request.setAttribute(ControllerUtil.Lookup_Disable_Value,"10###Bank A/C not Found");
			}
		}
		return "lookup"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookUpIncomeCd
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	public String lookUpIncomeCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		String miscCfsNo=" ";
		@SuppressWarnings("rawtypes")
		ArrayList gangList =ControllerUtil.multiEntryCollectAll("miscEndorsementDtl_grid_id",request);
		for(int i=0;i<gangList.size();i++)
		{
			MiscellaneousEndorsementDetailEBean miscDtl=(MiscellaneousEndorsementDetailEBean) gangList.get(i);
			if(miscDtl.equals(" "))
				miscCfsNo="'"+miscDtl.getMisc_cfs_no()+"'";
			else
				miscCfsNo=miscCfsNo+"'"+miscDtl.getMisc_cfs_no()+"'";
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		
		Object[] totalParam={params,miscCfsNo,zoneId};

		ArrayList ret = (ArrayList) objLocalRemote.lookUpIncomeCd(totalParam);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, MiscellaneousEndorsementDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
		

//		Object ob = ControllerUtil.adjustMultiEntryLookup("lookupIncomeCode", new String[]{"misc_cfs_no","gl_code","incomeDesc","service_amt","service_dt_s","st_appli_flag","tds_appli_flag","st_amt","edu_cess","h_edu_cess","tds","tot_amt","remarks"},
//				MiscellaneousEndorsementDetailEBean.class, actn, "miscEndorsementDtl_grid_id", request);
//		Object[] obArry = (Object[])ob;
//		boolean openLookup = (Boolean)obArry[0];
//		
//		if(openLookup)
//		{
//			String misses=" ";
//			ArrayList cfsList =ControllerUtil.multiEntryCollectAll("miscEndorsementDtl_grid_id",request);
//			for(int i=0;i<cfsList.size();i++)
//			{
//				MiscellaneousEndorsementDetailEBean mis=(MiscellaneousEndorsementDetailEBean) cfsList.get(i);
//				if(misses.equals(" "))
//					misses="'"+mis.getMisc_cfs_no()+"'";
//				else
//					misses=misses+"'"+mis.getMisc_cfs_no()+"'";
//			}
//			ArrayList ret = (ArrayList) objLocalRemote.lookUpIncomeCd(new Object[]{params,misses});
//			if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret, MiscellaneousEndorsementDetailEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			return "mlookup";
//		}
//		else {
//			
//			@SuppressWarnings("rawtypes")
//			ArrayList resultList = (ArrayList)obArry[1];
//			  
//			for(int ctr = 0; ctr < resultList.size(); ctr++)
//			{
//				MiscellaneousEndorsementDetailEBean mis = (MiscellaneousEndorsementDetailEBean)resultList.get(ctr);
//				
//				ControllerUtil.multiEntryAddEdit(actn,mis,"miscEndorsementDtl_grid_id",request,
//						MiscellaneousEndorsementDetailEBean.class.getName(),null,null,null);// M.E.
//				
//				Thread.sleep(50);	
//			}// End of For Loop
//			
//		}
//		
//		String[] gridIds={"miscEndorsementDtl_grid_id"};
//		String[] ebeanClassName={MiscellaneousEndorsementDetailEBean.class.getName()};
//				
//			  
//		try {
//			ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		return ControllerUtil.multiEntryGetForward(request);
		
	}	
	
	/*********************************************************************
	*
	* Method Name:			populateCalculateDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	public String populateCalculateDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
	
//		miscEndorsementDtlBean = ((MiscellaneousEndorsementAction) actn).getMiscEndorsementDtlBean();
//		bean=((MiscellaneousEndorsementAction) actn).getBean();
//		String billamt=miscEndorsementDtlBean.getService_amt();
//		String serviceflag=miscEndorsementDtlBean.getSt_appli_flag();
//		String voyagestatus=bean.getVoyagestatus();
		
//	//	String tds=miscEndorsementDtlBean.getTds_appli_flag();
		
//		String tds=miscEndorsementDtlBean.getSt_appli_flag();
		
//		Object param[]={billamt,serviceflag,voyagestatus,tds};
//		ArrayList ret = (ArrayList) objLocalRemote.getserviceTax(param);
//		Object[] ob=(Object[]) ret.get(0);
//		
//		if(ob.length==5)
//		{
//			miscEndorsementDtlBean.setSt_amt(ob[0].toString());
//			miscEndorsementDtlBean.setEdu_cess(ob[1].toString());
//			miscEndorsementDtlBean.setH_edu_cess(ob[2].toString());
//			miscEndorsementDtlBean.setTds(ob[3].toString());
//			miscEndorsementDtlBean.setTot_amt(ob[4].toString());
//		}
//		else
//		{
//			miscEndorsementDtlBean.setSt_amt(ob[0].toString());
//			miscEndorsementDtlBean.setEdu_cess(ob[1].toString());
//			miscEndorsementDtlBean.setH_edu_cess(ob[2].toString());
//			miscEndorsementDtlBean.setTds(ob[3].toString());
//		}
		
		String servAmt=request.getParameter("amt"); 
		String serviceFlag=request.getParameter("stAppli"); 
		String voyageStatus=request.getParameter("voyage"); 
		String tds=request.getParameter("tds");
		
		String data="";
	
			Object param[]={servAmt,serviceFlag,voyageStatus,tds};
		
		if(servAmt!="")
		{
			ArrayList ret = (ArrayList) objLocalRemote.getserviceTax(param);
			Object[] ob=(Object[]) ret.get(0);
			
			if(ob.length==5)
				data=ob[0].toString()+"|||"+ob[1].toString()+"|||"+ob[2].toString()+"|||"+ob[3].toString()+"|||"+ob[4].toString();
			if(ob.length==4)
				data=ob[0].toString()+"|||"+ob[1].toString()+"|||"+ob[2].toString()+"|||"+"0"+"|||"+ob[3].toString();
		}	
				
		ControllerUtil.setAjaxReturnData(request,response,data);
		return "ajaxReturn";		

//		String pageName = (String) request.getParameter("pageName");
//		if(pageName.equalsIgnoreCase("add"))
//			{
//			return "add";
//			}
//		else
//			{
//			return "edit";
//			}
	}
	
	/*********************************************************************
	*
	* Method Name:			populateCalculateDtlForChkBox
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				populate cargo detail according to vcn
	*
	********************************************************************/
	
	public String populateCalculateDtlForChkBox(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
	
		miscEndorsementDtlBean = ((MiscellaneousEndorsementAction) actn).getMiscEndorsementDtlBean();
		bean=((MiscellaneousEndorsementAction) actn).getBean();
		
		String servAmt=miscEndorsementDtlBean.getService_amt();
		String serviceFlag=miscEndorsementDtlBean.getSt_appli_flag();
		String voyageStatus=bean.getVoyagestatus();
		
//		String tds=miscEndorsementDtlBean.getTds_appli_flag();
		
		String tds=miscEndorsementDtlBean.getSt_appli_flag();
		
		Object param[]={servAmt,serviceFlag,voyageStatus,tds};
		
		if(!param[0].equals(""))
			{
				ArrayList ret = (ArrayList) objLocalRemote.getserviceTax(param);
				Object[] ob=(Object[]) ret.get(0);
				
				if(ob.length==5)
				{
					miscEndorsementDtlBean.setSt_amt(ob[0].toString());
					miscEndorsementDtlBean.setEdu_cess(ob[1].toString());
					miscEndorsementDtlBean.setH_edu_cess(ob[2].toString());
					miscEndorsementDtlBean.setTds(ob[3].toString());
					miscEndorsementDtlBean.setTot_amt(ob[4].toString());
				}
				
				if(ob.length==4)
				{
					miscEndorsementDtlBean.setSt_amt(ob[0].toString());
					miscEndorsementDtlBean.setEdu_cess(ob[1].toString());
					miscEndorsementDtlBean.setH_edu_cess(ob[2].toString());
//					miscEndorsementDtlBean.setTds(ob[3].toString());
					miscEndorsementDtlBean.setTds("0");
					miscEndorsementDtlBean.setTot_amt(ob[3].toString());	
				}
			}
		
		String pageName = (String) request.getParameter("pageName");
		if(pageName.equalsIgnoreCase("add"))
			{
			return "add";
			}
		else
			{
			return "edit";
			}
	}
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	public ArrayList<CntCombo> getBillingModeFlagDesc() {
		return billingModeFlagDesc;
	}
	public void setBillingModeFlagDesc(ArrayList<CntCombo> billingModeFlagDesc) {
		this.billingModeFlagDesc = billingModeFlagDesc;
	}
	public ArrayList<CntCombo> getStAppliFlagDesc() {
		return stAppliFlagDesc;
	}
	public void setStAppliFlagDesc(ArrayList<CntCombo> stAppliFlagDesc) {
		this.stAppliFlagDesc = stAppliFlagDesc;
	}
	public ArrayList<CntCombo> getTdsAppliFlagDesc() {
		return tdsAppliFlagDesc;
	}
	public void setTdsAppliFlagDesc(ArrayList<CntCombo> tdsAppliFlagDesc) {
		this.tdsAppliFlagDesc = tdsAppliFlagDesc;
	}
	public void setBean(MiscellaneousEndorsementEBean bean) {
		this.bean = bean;
	}
	public MiscellaneousEndorsementDetailEBean getMiscEndorsementDtlBean() {
		return miscEndorsementDtlBean;
	}
	public void setMiscEndorsementDtlBean(
			MiscellaneousEndorsementDetailEBean miscEndorsementDtlBean) {
		this.miscEndorsementDtlBean = miscEndorsementDtlBean;
	}
	public MiscellaneousEndorsementEBean getBean() {
		return bean;
	}
	public ArrayList<CntCombo> getMarineTrafficFlagDesc() {
		return marineTrafficFlagDesc;
	}
	public void setMarineTrafficFlagDesc(ArrayList<CntCombo> marineTrafficFlagDesc) {
		this.marineTrafficFlagDesc = marineTrafficFlagDesc;
	}
	
}

