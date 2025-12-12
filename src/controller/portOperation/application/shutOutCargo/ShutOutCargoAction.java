package controller.portOperation.application.shutOutCargo;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.shutOutCargo.IShutOutCargoSBeanGeneric;
import model.portOperation.application.shutOutCargo.ShutOutCargoDetailEBean;
import model.portOperation.application.shutOutCargo.ShutOutCargoHeaderEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class ShutOutCargoAction  extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	IShutOutCargoSBeanGeneric objLocalRemote = null;
	private ShutOutCargoHeaderEBean bean;
	
	private static final String  ADD_PAGE_NAME="Port Operation.Application.Shut Out Cargo.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Application.Shut Out Cargo.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Application.Shut Out Cargo.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Application.Shut Out Cargo.Show";
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Shut Out Cargo.Upload";
	
	private ArrayList<CntCombo> cargoBackToTownDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	
	public ShutOutCargoAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		cargoBackToTownDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		
		cargoBackToTownDesc.add(new CntCombo("Y", "Yes"));
		cargoBackToTownDesc.add(new CntCombo("N", "No")); 
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IShutOutCargoSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ShutOutCargoSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IShutOutCargoSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		22-MAY-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddDetail")) 
		{
			return validateDetail(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditDetail")) 
		{
			return validateDetail(request, response, actn, "edit");
		}
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateDetail
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		
		
		if (actn != null)
		{
			detailBean = ((ShutOutCargoAction) actn).getDetailBean();
		}
		
		if (detailBean.getContainer_no() == null || detailBean.getContainer_no().equals("") || detailBean.getContainer_no().length() <= 0) 
		{
			addFieldError("detailBean.container_no","Container No. is required");
			found = true;
		}
		
		if (detailBean.getPkg_no() == null || detailBean.getPkg_no().equals("") || detailBean.getPkg_no().length() <= 0) 
		{
			addFieldError("detailBean.pkg_no","Package No. is required");
			found = true;
		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"DETAIL_GRID"};
				String ebeanClassName[]={ShutOutCargoDetailEBean.class.getName()};
				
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
	* Method Name:			validateDetail
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		// Added by PROSENJIT on 22.08.2012
		String chkFldErrMsg = null;
		// End.
		
		if (actn != null)
		{
			bean = ((ShutOutCargoAction) actn).getBean();
		}
		
		// Validation added by PROSENJIT on 22.08.2012 , after discussion with Subhabrata da.
		chkFldErrMsg = ValidateUtil.chkFld(bean.getUnit_qty(),"UOM","M");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.uomCode",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg = ValidateUtil.chkFld(bean.getQty_shut_out(),"Quantity Shutout","PF#12,3");
		if (chkFldErrMsg != null) {
			addFieldError("bean.qty_shut_out",chkFldErrMsg);
			found = true;
		}
		// End of addition.
		
		if (bean.getSite_id() == null || bean.getSite_id().equals("") || bean.getSite_id().length() <= 0) 
		{
			addFieldError("bean.site_id","Site ID is required");
			found = true;
		}
		
		if (bean.getSb_no() == null || bean.getSb_no().equals("") || bean.getSb_no().length() <= 0) 
		{
			addFieldError("bean.sb_no","SB No. is required");
			found = true;
		}
		else if(bean.getSb_no().length() > 0)
		{
			try
			{
				Integer.parseInt(bean.getSb_no());			
			}catch (Exception e) {
				addFieldError("bean.sb_no","SB No. is a Numeric Field");
				found = true;
			}
		}
		
		if (bean.getSb_date_s() == null || bean.getSb_date_s().equals("") || bean.getSb_no().length() <= 0) 
		{
			addFieldError("bean.sb_date_s","SB Date is required");
			found = true;
		}
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"DETAIL_GRID"};
				String ebeanClassName[]={ShutOutCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			/*if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}*/
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
	}

	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		31-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			uploadSave
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				view as String
	* Purpose:				print various error messages on the screen.
	*
	********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((ShutOutCargoAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			// Xml upload message modified by PROSENJIT on 22.08.2012.
			ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully ");
			// End.
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			return "upload";
		}
		
		((ShutOutCargoAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		22-MAY-2012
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
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{
		if (actn != null) {
			bean = ((ShutOutCargoAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);

		@SuppressWarnings("rawtypes")
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
		bean.setShutOutDetail(detailList);// M.E. ************************

		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			// Add message modified by PROSENJIT on 22.08.2012.
			ControllerUtil.setPageSuccessMessage(request,"Shut Out Cargo Added Successfully "+((String[])ret)[1]);
			//End.
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"DETAIL_GRID"};
				String ebeanClassName[]={ShutOutCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		((ShutOutCargoAction) actn).setBean(null);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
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
		ShutOutCargoHeaderEBean ret = (ShutOutCargoHeaderEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((ShutOutCargoAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Shut Out Cargo Tab
		@SuppressWarnings("rawtypes")
		ArrayList shutOutCargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getShutOutDetail().toArray(), ShutOutCargoDetailEBean.class.getName());
		ret.setShutOutCargoDetails(null);
				
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "DETAIL_GRID",shutOutCargoList,ShutOutCargoDetailEBean.class.getName());
			
		}
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, shutOutCargoList,actn);
		
		if(bean.getStatus_flag().equals("D") || bean.getStatus_flag().equals("B"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		else
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		@SuppressWarnings("rawtypes")
		ArrayList shutOutCargoList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);
		
		
		if (actn != null) {
			bean = ((ShutOutCargoAction) actn).getBean();
		}
		
		String[] pk = {bean.getChpoe09_document_number(),bean.getChpoe09_amendment_number()};
		ShutOutCargoHeaderEBean oldBean = (ShutOutCargoHeaderEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		bean.setShutOutDetail(shutOutCargoList);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			// Edit message modified by PROSENJIT on 22.08.2012.
			ControllerUtil.setPageSuccessMessage(request,"Shut Out Cargo Modified Successfully");
			// End.
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		/*String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ShutOutCargoHeaderEBean.class.getName());*/
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		19-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String docNumber=(String) request.getParameter("chpoe09_document_number_rs");
		String siteId=(String) request.getParameter("site_id_rs");
		String sbNo=(String) request.getParameter("sb_no_rs");
		String sbDateString=(String) request.getParameter("sb_date_s_rs");
		String status=(String) request.getParameter("status_flag_desc_rs");
		
		
		if(docNumber==null)
			docNumber="";
		if(siteId==null)
			siteId="";
		if(sbNo==null)
			sbNo="";
		if(sbDateString==null)
			sbDateString="";
		if(status==null)
			status="";
		
		
		String[] param={docNumber,siteId,sbNo,sbDateString,status};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ShutOutCargoHeaderEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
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
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
			
			
			if(pkValArry[2].equals("D"))
				ret = objLocalRemote.delete(pkValArry);
			else
			{
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Only Draft Records can be deleted");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				return show(request,response,actn);
			}
		}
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

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	// DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private ShutOutCargoDetailEBean detailBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForDetail
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		detailBean = ((ShutOutCargoAction) actn).getDetailBean();
		
		
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"DETAIL_GRID",request,
				ShutOutCargoDetailEBean.class.getName(),null,null,null);// M.E.
		
				
		((ShutOutCargoAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddDetail
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForDetail(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditDetail
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForDetail(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickDetail
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((ShutOutCargoAction)actn).getDetailBean(), "DETAIL_GRID", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		if(bean.getStatus_flag().equals("D") || bean.getStatus_flag().equals("B"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		else
		{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDetail
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String onGridDeleteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, ShutOutCargoDetailEBean.class, "DETAIL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteDetail(pkValArry);
		}
		if(ret==null)
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else if (((String[])ret)[0].equals("success")) 
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else 
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridId[]={"DETAIL_GRID"};
		String ebeanClassName[]={ShutOutCargoDetailEBean.class.getName()};
		ControllerUtil.multiEntryRefreshData(request, gridId, ebeanClassName);
		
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
	// DETAIL ENTRY END
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	

	public ShutOutCargoHeaderEBean getBean() {
		return bean;
	}

	public void setBean(ShutOutCargoHeaderEBean bean) {
		this.bean = bean;
	}

	public ShutOutCargoDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(ShutOutCargoDetailEBean detailBean) {
		this.detailBean = detailBean;
	}

	public ArrayList<CntCombo> getCargoBackToTownDesc() {
		return cargoBackToTownDesc;
	}

	public void setCargoBackToTownDesc(ArrayList<CntCombo> cargoBackToTownDesc) {
		this.cargoBackToTownDesc = cargoBackToTownDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	/*********************************************************************
	*
	* Method Name:			lookUpUom
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
	public String lookUpUom(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populateUomLookup(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
}
