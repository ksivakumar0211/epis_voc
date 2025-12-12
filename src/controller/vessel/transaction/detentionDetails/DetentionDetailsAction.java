package controller.vessel.transaction.detentionDetails;


import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.detention.DetentionEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsDtlEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsHdrEBean;
import model.vessel.transaction.detentionDetails.IDetentionDetailsSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;




public class DetentionDetailsAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	IDetentionDetailsSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Detention Details.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Detention Details.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Detention Details.Show";
	
	private ArrayList<CntCombo> serviceType;
	
	//private ArrayList<CntCombo> delFlagDesc;
	private DetentionDetailsHdrEBean bean;
	
	public DetentionDetailsAction() {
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
	
	public String populateDropDown() {
		
		serviceType = new ArrayList<CntCombo>();
		
		serviceType.add(new CntCombo("ST/4", "Pilotage"));
		serviceType.add(new CntCombo("ST/8", "Tug Hire"));	
	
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
	
	private IDetentionDetailsSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DetentionDetailsSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDetentionDetailsSBeanGeneric) obj;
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
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		/* ****************************
		 * ADD PAGE VALIDATION Starts *
		 * ****************************/

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
		return validateAddEdit(request, response, actn, "add");
		}
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		
		if (vTask != null && vTask.equals("onOkClickForDetentionDetailsOnAddPage")) 
		{
		return validateDetentionDetailsDtlForAddEdit(request, response, actn, "add");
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
		
		if (vTask != null && vTask.equals("onOkClickForDetentionDetailsOnEditPage"))
		{
		return validateDetentionDetailsDtlForAddEdit(request, response, actn, "edit");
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
		
		if (actn != null)
		{
			bean = ((DetentionDetailsAction) actn).getBean();
		}

		if (bean != null) 
		{
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Vessel No ' Field validation Starts */
			
			if (bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().trim().length() <= 0) {
				addFieldError("bean.vessel_no","Vessel No is required.");
				found = true;
			}
			
			//Validation For atleast One Detail : Location and Location Position Required //
			
			if(bean.getVessel_no()!= null)
			{				
				try {
					@SuppressWarnings("rawtypes")
					ArrayList detDtlList = ControllerUtil.multiEntryCollectAll("detentionDtl_grid_id",request);
					
					if(detDtlList.size() <= 0)
					{
						if(bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().trim().length() <= 0)
						{
							ControllerUtil.setActiveTag(request, "0");
						}
						else
						{
						   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Detention Detail");
											
						   ControllerUtil.setActiveTag(request, "0");
						   found = true;
						}
					}
				}catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
					
					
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
			String[] gridIds={"detentionDtl_grid_id"};
			String[] ebeanClassName={DetentionDetailsDtlEBean.class.getName()};
			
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
	* Method Name:			validateDetentionDetailsDtlForAddEdit
	* Date of Creation:		09-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateDetentionDetailsDtlForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
boolean found = false;
		
		if (actn != null)
		{
			selectedDtlDetentionBean = ((DetentionDetailsAction) actn).getSelectedDtlDetentionBean();
		}

		if (selectedDtlDetentionBean != null)
		{
			
			if (selectedDtlDetentionBean.getDetention_desc() == null || selectedDtlDetentionBean.getDetention_desc().equals("") || selectedDtlDetentionBean.getDetention_desc().trim().length() <= 0) 
			{
				addFieldError("selectedDtlDetentionBean.detention_desc","Detention Description is required.");
				found = true;
			}
			
			if (selectedDtlDetentionBean.getStart_time_s() == null || selectedDtlDetentionBean.getStart_time_s().equals("") || selectedDtlDetentionBean.getStart_time_s().trim().length() <= 0) 
			{
				addFieldError("selectedDtlDetentionBean.start_time_s","From Time is required.");
				found = true;
			}
			
			if (selectedDtlDetentionBean.getEnd_time_s() == null || selectedDtlDetentionBean.getEnd_time_s().equals("") || selectedDtlDetentionBean.getEnd_time_s().trim().length() <= 0)
			{
				addFieldError("selectedDtlDetentionBean.end_time_s","To Time is required.");
				found = true;
			}
			
			if(selectedDtlDetentionBean.getEnd_time() != null && selectedDtlDetentionBean.getStart_time() != null)
			{
				if (selectedDtlDetentionBean.getEnd_time().compareTo(selectedDtlDetentionBean.getStart_time())<0) 
				{
					addFieldError("selectedDtlDetentionBean.end_time_s","To Time should be greater than From Time.");
					found = true;
				}
			}
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		ControllerUtil.setActiveTag(request, "0");
		
		if (found)
		{		
			String[] gridIds={"preBerthingDtn_grid_id"};	
			String[] ebeanClassName={DetentionDetailsDtlEBean.class.getName()};
			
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
		

		String vslNo= request.getParameter("vessel_no_rs");
		String vslNm= request.getParameter("vessel_name_rs");
		String agCd= request.getParameter("agent_nm_rs");
		String totalDtnTime= request.getParameter("total_dtn_time_rs");
		
		if(vslNo ==null)
			vslNo="";
		if(vslNm ==null)
			vslNm="";
		if(agCd ==null)
			agCd="";
		if(totalDtnTime ==null)
			totalDtnTime="";
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vslNo,
				vslNm,
				agCd,
				totalDtnTime,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,DetentionDetailsHdrEBean.class.getName());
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
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String addSave(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

		if (actn != null) {
			bean = ((DetentionDetailsAction) actn).getBean();
		}
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String agentCd = sesInfo.getUserInfo().getAgent_cd();
		String portID = sesInfo.getUserInfo().getSelectedZoneID();
		
		ControllerUtil.setAuditInfo(request, bean);
		
		// Detention Detail Dtl
		
		@SuppressWarnings("rawtypes")
		ArrayList detentionDtlList = ControllerUtil.multiEntryCollectAll("detentionDtl_grid_id",request);// M.E. ************************
		bean.setDetentionDTL(detentionDtlList);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Detention Details Added Successfully");
			} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
			return "add";
		}
		
		ControllerUtil.multiEntryClean(request);
		((DetentionDetailsAction) actn).setBean(null);
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return show( request, response, actn); // Forward name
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
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length > 0)
//		{
//			int i = 0;
//			while (stPkValues.hasMoreTokens())
//				pkValArry[i++] = stPkValues.nextToken();
//		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		DetentionDetailsHdrEBean ret = (DetentionDetailsHdrEBean) objLocalRemote.getByPK(strPKs);
		
		@SuppressWarnings("rawtypes")
		ArrayList detentionDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getDetentionDTL().toArray(), DetentionDetailsDtlEBean.class.getName());
		
		ret.setDetentionDTL(null);
		
		if (ret != null) {
			
			ControllerUtil.setShowPageGridData(request,"detentionDtl_grid_id",detentionDtlList,DetentionDetailsDtlEBean.class.getName());
			((DetentionDetailsAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryArrangeAll("detentionDtl_grid_id", request, detentionDtlList,actn);// M.E. ************************
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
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
			bean = ((DetentionDetailsAction) actn).getBean();
		}
		DetentionDetailsHdrEBean oldBean = (DetentionDetailsHdrEBean) objLocalRemote.getByPK(bean.getDtn_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		
		// Detention Details
		
		@SuppressWarnings("rawtypes")
		ArrayList detentionDtlList = ControllerUtil.multiEntryCollectAll("detentionDtl_grid_id",request);// M.E. ************************
		bean.setDetentionDTL(detentionDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Detention Details Modified Successfully");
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
	/***************************** Detail Starts *************************/
	private DetentionDetailsDtlEBean selectedDtlDetentionBean;
	
	

	public DetentionDetailsDtlEBean getSelectedDtlDetentionBean() {
		return selectedDtlDetentionBean;
	}

	public void setSelectedDtlDetentionBean(DetentionDetailsDtlEBean selectedDtlDetentionBean) {
		this.selectedDtlDetentionBean = selectedDtlDetentionBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDetentionDetailsOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForDetentionDetailsOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForDetentionDetails(request,response,actn);
		return ret;
		
	}
	 
	/*********************************************************************
	*
	* Method Name:			onOkClickForDetentionDetailsOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Ship Certificate Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForDetentionDetailsOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = onOkClickForDetentionDetails(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDetentionDetails
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForShipCertificateOnAddPage() and onOkClickForShipCertificateOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	private String onOkClickForDetentionDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		selectedDtlDetentionBean = ((DetentionDetailsAction) actn).getSelectedDtlDetentionBean();
		bean=((DetentionDetailsAction) actn).getBean();
		
		////////////////////////For Toltal Time Duration:Validation Starts////////////////////
		
//		Date startTime=selectedDtlDetentionBean.getStart_time();
//		Date endTime=selectedDtlDetentionBean.getEnd_time();
//		int diff=endTime.compareTo(startTime);
//		int prev=0;
//		try{
//			prev=Integer.parseInt(selectedDtlDetentionBean.getTotal_dtn_time());
//			}catch(Exception ex){}
//		bean.setTotal_dtn_time(Integer.toString(diff+prev));
		
		///////////////////////For Toltal Time Duration:Validation Ends///////////////////////
		
		ControllerUtil.multiEntryAddEdit(actn,selectedDtlDetentionBean,"detentionDtl_grid_id",request,
				DetentionDetailsDtlEBean.class.getName(),null,null,null);// M.E.
		
		((DetentionDetailsAction) actn).setSelectedDtlDetentionBean(null);
		ControllerUtil.setActiveTag(request, "0");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetentionDetailsOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForDetentionDetailsOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForDetentionDetails(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetentionDetailsOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForDetentionDetailsOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForDetentionDetails(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetentionDetails
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	@SuppressWarnings("unused")
	public String onGridClickForDetentionDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((DetentionDetailsAction)actn).getSelectedDtlDetentionBean(), "detentionDtl_grid_id", "bean", "selectedDtlDetentionBean", request);//AB:ME

		ControllerUtil.setActiveTag(request, "0");
		
		String dtnId = ((DetentionDetailsAction)actn).getSelectedDtlDetentionBean().getDtn_id();
		
		if(dtnId != null && dtnId.length() > 0)
		{
			DetentionDetailsHdrEBean ret = (DetentionDetailsHdrEBean) objLocalRemote.getByPK(dtnId);
					
			
		}
		
		String[] gridIds={"detentionDtl_grid_id"};
		String[] ebeanClassName={DetentionDetailsDtlEBean.class.getName()};
		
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
	* Method Name:			onGridDeleteClickForDetentionDetails
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Ship Certificate Tab
	*
	********************************************************************/
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridDeleteClickForDetentionDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, DetentionDetailsDtlEBean.class, "detentionDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "DetentionDetailsDtlEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Detention Details Dtl Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Detention Details Detail");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "0");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	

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
				al.add("Detention Details Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				
			} else {

				ArrayList al = new ArrayList();
				al.add("Detention Details");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				
			}
		
		return show(request,response,actn);
	}
	
////////////////////////////Delete For Detail : Starts ///////////////////////
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridDeleteDetentionDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, DetentionDetailsDtlEBean.class, "detentionDtl_grid_id", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteDetentionDetail(pkValArry);
		}
		if(ret==null)
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) 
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
		
		ControllerUtil.setActiveTag(request, "0");
		
		
		return ControllerUtil.multiEntryGetForward(request);

	}
	
////////////////////////////Delete For Detail : Ends ///////////////////////
	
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
		String param=null;
		ArrayList ret = (ArrayList) objLocalRemote.lookupVslNo(param);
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
	* Method Name:			lookupService
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupService(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupService(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, DetentionDetailsDtlEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupDetention
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupDetention(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupDetention(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, DetentionEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public DetentionDetailsHdrEBean getBean() {
		return bean;
	}

	public void setBean(DetentionDetailsHdrEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getServiceType() {
		return serviceType;
	}

	public void setServiceType(ArrayList<CntCombo> serviceType) {
		this.serviceType = serviceType;
	}
	
}
