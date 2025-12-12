package controller.portOperation.application.importExportApplicationApproval;

import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationConventionalDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.application.importExportApplicationApproval.IImportExportApplicationApprovalSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ImportExportApplicationApprovalAction extends CommonActionHandler
{

	private static final long serialVersionUID = 1L;

	IImportExportApplicationApprovalSBeanGeneric objLocalRemote = null;
	private ImportExportApplicationHeaderEBean bean;
	
//	private static final String  ADD_PAGE_NAME="Port Operation.Application.Import Export Application Approval.Add";
	private static final String APPROVAL_PAGE_NAME="Port Operation.Application.Import Export Application Approval.Approval";
	private static final String VIEW_PAGE_NAME="Port Operation.Application.Import Export Application Approval.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Application.Import Export Application Approval.Show";	
	
	private ArrayList<CntCombo> applicationTypeDesc;
	private ArrayList<CntCombo> manifestCargoTypeDesc;
	private ArrayList<CntCombo> exemptedDesc;
	private ArrayList<CntCombo> statusFlagDesc;
	private ArrayList<CntCombo> hazardousCargoDesc;
	private ArrayList<CntCombo> containerTypeDesc;
	private ArrayList<CntCombo> statusOfGoodsDesc;
	private ArrayList<CntCombo> containerStatusDesc;
	private ArrayList<CntCombo> containerCatagoryDesc;
	
	private ArrayList<CntCombo> tradeTypeDesc;
	private ArrayList<CntCombo> cargoCategoryDesc;
	private ArrayList<CntCombo> containerLengthList;
	private ArrayList<CntCombo> shipStoreList;
	
	public ImportExportApplicationApprovalAction() 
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
		applicationTypeDesc = new ArrayList<CntCombo>();
		manifestCargoTypeDesc = new ArrayList<CntCombo>();
		exemptedDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		hazardousCargoDesc = new ArrayList<CntCombo>();
		containerTypeDesc = new ArrayList<CntCombo>();
		statusOfGoodsDesc = new ArrayList<CntCombo>();
		containerStatusDesc = new ArrayList<CntCombo>();
		containerCatagoryDesc = new ArrayList<CntCombo>();
		tradeTypeDesc = new ArrayList<CntCombo>();
		cargoCategoryDesc = new ArrayList<CntCombo>();
		containerLengthList = new ArrayList<CntCombo>();
		shipStoreList = new ArrayList<CntCombo>();
		applicationTypeDesc.add(new CntCombo("I", "Import"));
		applicationTypeDesc.add(new CntCombo("E", "Export")); 
		applicationTypeDesc.add(new CntCombo("T", "Transhipment")); 
		
		manifestCargoTypeDesc.add(new CntCombo("CON", "Conventional"));
		manifestCargoTypeDesc.add(new CntCombo("CNT", "Container")); 
		manifestCargoTypeDesc.add(new CntCombo("COM", "Combi")); 
		
		exemptedDesc.add(new CntCombo("Y", "Yes"));
		exemptedDesc.add(new CntCombo("N", "No")); 
		
		statusFlagDesc.add(new CntCombo("A", "Approve"));
		statusFlagDesc.add(new CntCombo("N", "Reject")); 
		statusFlagDesc.add(new CntCombo("B", "Return"));
		
		hazardousCargoDesc.add(new CntCombo("N", "No")); 
		hazardousCargoDesc.add(new CntCombo("Y", "Yes"));
		
		containerTypeDesc.add(new CntCombo("N", "No"));
		containerTypeDesc.add(new CntCombo("Y", "Yes"));
		
		statusOfGoodsDesc.add(new CntCombo("GP", "GP"));
		statusOfGoodsDesc.add(new CntCombo("DG", "DG")); 
		
		containerStatusDesc.add(new CntCombo("F", "Full"));
		containerStatusDesc.add(new CntCombo("L", "Load")); 
		containerStatusDesc.add(new CntCombo("E", "Empty"));
		
		containerCatagoryDesc.add(new CntCombo("OWC", "OWC"));
		containerCatagoryDesc.add(new CntCombo("SOC", "SOC")); 
		
		tradeTypeDesc.add(new CntCombo("F", "Foreign"));
		tradeTypeDesc.add(new CntCombo("C", "Costal")); 
		
		cargoCategoryDesc.add(new CntCombo("D", "Dry Bulk"));
		cargoCategoryDesc.add(new CntCombo("B", "Break Bulk")); 
		cargoCategoryDesc.add(new CntCombo("L", "Liquid Bulk"));
		
		containerLengthList.add(new CntCombo("20", "20"));
		containerLengthList.add(new CntCombo("40", "40"));
		containerLengthList.add(new CntCombo("45", "45"));
		containerLengthList.add(new CntCombo("48", "48"));
		containerLengthList.add(new CntCombo("53", "53"));
		
		shipStoreList.add(new CntCombo("N", "No")); 
		shipStoreList.add(new CntCombo("Y", "Yes"));
		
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
	
	private IImportExportApplicationApprovalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ImportExportApplicationApprovalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IImportExportApplicationApprovalSBeanGeneric) obj;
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddConventional")) 
		{
			return validateConventional(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditConventional")) 
		{
			return validateConventional(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddContainer")) 
		{
			return validateContainer(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditContainer")) 
		{
			return validateContainer(request, response, actn, "edit");
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateContainer
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		
		if (actn != null)
		{
			contBean = ((ImportExportApplicationApprovalAction) actn).getContBean();
		}
		
		if (contBean.getContainer_no()== null || contBean.getContainer_no().equals("") || contBean.getContainer_no().length() <= 0) 
		{
			addFieldError("contBean.container_no","Container No is required");
			found = true;
		}
		
		if (contBean.getCtr_load_name()== null || contBean.getCtr_load_name().equals("") || contBean.getCtr_load_name().length() <= 0) 
		{
			addFieldError("contBean.ctr_load_name","Loaded container type is required");
			found = true;
		}
		
//		if (contBean.getContainer_name()== null || contBean.getContainer_name().equals("") || contBean.getContainer_name().length() <= 0) 
//		{
//			addFieldError("contBean.container_name","Container Code is required");
//			found = true;
//		}
		
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CONTAINER_GRID","CONVENTIONAL_GRID"};
				String ebeanClassName[]={ImportExportApplicationContainerDetailEBean.class.getName(),
						ImportExportApplicationConventionalDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "2");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}

	}

	/*********************************************************************
	*
	* Method Name:			validateConventional
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateConventional(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			convBean = ((ImportExportApplicationApprovalAction) actn).getConvBean();
		}
		
		if (convBean.getCargo_name()== null || convBean.getCargo_name().equals("") || convBean.getCargo_name().length() <= 0) 
		{
			addFieldError("convBean.cargo_name","Cargo is required");
			found = true;
		}
		
//		if (convBean.getDescription_of_goods()== null || convBean.getDescription_of_goods().equals("") || convBean.getDescription_of_goods().length() <= 0) 
//		{
//			addFieldError("convBean.description_of_goods","Description of Goods is required");
//			found = true;
//		}
		
		if (convBean.getConsignor_name()== null || convBean.getConsignor_name().equals("") || convBean.getConsignor_name().length() <= 0) 
		{
			addFieldError("convBean.consignor_name","Consignor Name is required");
			found = true;
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CONTAINER_GRID","CONVENTIONAL_GRID"};
				String ebeanClassName[]={ImportExportApplicationContainerDetailEBean.class.getName(),
						ImportExportApplicationConventionalDetailEBean.class.getName()};
				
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
		
		if (actn != null)
		{
			bean = ((ImportExportApplicationApprovalAction) actn).getBean();
		}
		
		if (bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().length() <= 0) 
		{
			addFieldError("bean.vessel_no","Vessel No. is required");
			found = true;
		}
		
		if (bean.getApplication_date_s() == null || bean.getApplication_date_s().equals("") || bean.getApplication_date_s().length() <= 0) 
		{
			addFieldError("bean.application_date_s","Application Date is required");
			found = true;
		}
		if(bean.getStatus_flag().equals("N"))
		{
			if(bean.getApproved_reject_remarks().length() < 1){
				addFieldError("bean.approved_reject_remarks","Rejection Reason is required");
				found = true;
			}
		}
		
		ControllerUtil.setPageName(request, APPROVAL_PAGE_NAME);
		
		
		if (found)
		{	
			try {
				
				String gridIds[]={"CONVENTIONAL_GRID","CONTAINER_GRID"};
				String ebeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName(),
						ImportExportApplicationContainerDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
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
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings("rawtypes")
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
		ImportExportApplicationHeaderEBean ret = (ImportExportApplicationHeaderEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((ImportExportApplicationApprovalAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Conventional Tab
		ArrayList conventional = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getConventional().toArray(), ImportExportApplicationConventionalDetailEBean.class.getName());
		ret.setConventional(null);

		// Container Tab
		ArrayList container = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getContainer().toArray(), ImportExportApplicationContainerDetailEBean.class.getName());
		ret.setContainer(null);

/*********************************************************** DOD PART BLOCKED **************************************************************
		// Container DOD Tab
		if(container != null)
		{
			for(int i = 0; i < container.size(); i++)
			{
				ImportExportApplicationContainerDetailEBean cont = (ImportExportApplicationContainerDetailEBean)container.get(i);
				ArrayList contDODList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(cont.getContainerDOD().toArray(), ImportExportApplicationDODEBean.class.getName());
				cont.setContainerDOD(contDODList);
			}
		}
**********************************************************************************************************************************************/		
		
		if(ret != null)
		{
			ControllerUtil.setShowPageGridData(request, "CONVENTIONAL_GRID",conventional,ImportExportApplicationConventionalDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "CONTAINER_GRID",container,ImportExportApplicationContainerDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("CONVENTIONAL_GRID", request, conventional,actn);
		ControllerUtil.multiEntryArrangeAll("CONTAINER_GRID", request, container,actn);
		
		
		
		if(bean.getStatus_flag().equals("S"))
		{
			this.enableApprovalMode(request);
			ControllerUtil.setPageName(request, APPROVAL_PAGE_NAME);
		}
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
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
//		ArrayList conv =ControllerUtil.multiEntryCollectAll("CONVENTIONAL_GRID",request);
//		ArrayList cont =ControllerUtil.multiEntryCollectAll("CONTAINER_GRID",request);

		if (actn != null) {
			bean = ((ImportExportApplicationApprovalAction) actn).getBean();
		}
		
		String[] pk = {bean.getIa_ea_no(),bean.getIa_ea_amend_srl_no()};
		ImportExportApplicationHeaderEBean oldBean = (ImportExportApplicationHeaderEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneId);
		
		
		oldBean.setStatus_flag(bean.getStatus_flag());
		oldBean.setApproved_reject_remarks(bean.getApproved_reject_remarks());
		oldBean.setApproved_reject_on(new Date());
		oldBean.setApproved_reject_by(bean.getModified_by());
		oldBean.setModified_by(bean.getModified_by());
		oldBean.setModified_on(bean.getModified_on());
		oldBean.setZone_id(zoneId);
//		oldBean.setConventional(conv);
//		oldBean.setContainer(cont);
		
//		ControllerUtil.setAuditInfo(request, bean);
		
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
		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,ImportExportApplicationHeaderEBean.class.getName());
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
	
		 String iaEaNumber=(String) request.getParameter("ia_ea_no_rs");
		 String vesselName=(String) request.getParameter("vessel_name_rs");
		 String vesselNo=(String) request.getParameter("vessel_no_rs");
		 String cargoType=(String) request.getParameter("manifest_cargo_type_desc_rs");
		 String appDateString=(String) request.getParameter("application_date_s_rs");
		 String party=(String) request.getParameter("party_name_rs");
		 String status=(String) request.getParameter("status_flag_desc_rs");

		 String[] param={iaEaNumber,vesselName,vesselNo,cargoType,appDateString,party,status};
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,ImportExportApplicationHeaderEBean.class.getName());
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
		
		
		ret = objLocalRemote.delete(pkValArry);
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
		
		return "show";
	}
	

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONVENTIONAL DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private ImportExportApplicationConventionalDetailEBean convBean;
	
	/*********************************************************************
	*
	* Method Name:			onGridClickConventional
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickConventional(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((ImportExportApplicationApprovalAction)actn).getConvBean(), "CONVENTIONAL_GRID", "bean", "convBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGridIds[]={"CONTAINER_GRID"};
		String otherEbeanClassName[]={ImportExportApplicationContainerDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		
		if(bean.getStatus_flag() != null ){
			this.enableApprovalMode(request);
			ControllerUtil.setPageName(request, APPROVAL_PAGE_NAME);
		}
		else{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
//		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//		else
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	

	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONVENTIONAL DETAIL ENTRY EMD
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONTAINER DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	private ImportExportApplicationContainerDetailEBean contBean;
	
	/*********************************************************************
	*
	* Method Name:			onGridClickContainer
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((ImportExportApplicationApprovalAction)actn).getContBean(), "CONTAINER_GRID", "bean", "contBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGridIds[]={"CONVENTIONAL_GRID"};
		String otherEbeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		
		if(bean.getStatus_flag() != null ){
			this.enableApprovalMode(request);
			ControllerUtil.setPageName(request, APPROVAL_PAGE_NAME);
		}
		else{
			ControllerUtil.enableViewMode(request);
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		}
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONTAINER DETAIL ENTRY END
	//////////////////////////////////////////////////////////////////////////////////////////////////////

	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONTAINER DOD DETAIL ENTRY START
	//////////////////////////////////////////////////////////////////////////////////////////////////////

	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Parent settings after coming from child link
	*
	********************************************************************/
/************************************************************* DOD PART BLOCKED ********************************************************************	
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		Object ob=ControllerUtil.multiEntryGatherDofD("CONTAINER_GRID",request);
		
		Object[] obArr=(Object[])ob;
		ArrayList containerList=(ArrayList)obArr[1];
		ImportExportApplicationHeaderEBean  header = ((ImportExportApplicationApprovalAction)obArr[0]).getBean();
		header.setContainer(containerList);
		
		((ImportExportApplicationApprovalAction)actn).setBean(header);
		
		
		
		ControllerUtil.multiEntryArrangeAll("CONTAINER_GRID", request, containerList,actn);
		ControllerUtil.setShowPageGridData(request,"CONTAINER_GRID",containerList,ImportExportApplicationContainerDetailEBean.class.getName());
		
		
		String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
		if(forwdName!=null && forwdName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else if(forwdName!=null && forwdName.equals("edit"))
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		
		String gridIds[]={"CONVENTIONAL_GRID","CONTAINER_GRID"};
		String ebeanClassName[]={ImportExportApplicationConventionalDetailEBean.class.getName(),
				ImportExportApplicationContainerDetailEBean.class.getName()};
		//ControllerUtil.enableViewMode(request);
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setActiveTag(request, "2");
		
		if(bean.getStatus_flag().equals("S"))
			this.enableApprovalMode(request);
		else
			ControllerUtil.enableViewMode(request);

		
		return forwdName;//M.E.
	}
******************************************************************************************************************************************/	
	//////////////////////////////////////////////////////////////////////////////////////////////////////
	//CONTAINER DOD DETAIL ENTRY END
	//////////////////////////////////////////////////////////////////////////////////////////////////////

	
	private void enableApprovalMode(HttpServletRequest request) {
		request.setAttribute("_PAGE_APPROVAL_MODE_ENABLED", "true");
	}
	
	public ImportExportApplicationHeaderEBean getBean() {
		return bean;
	}

	public void setBean(ImportExportApplicationHeaderEBean bean) {
		this.bean = bean;
	}

	public ImportExportApplicationConventionalDetailEBean getConvBean() {
		return convBean;
	}

	public void setConvBean(ImportExportApplicationConventionalDetailEBean convBean) {
		this.convBean = convBean;
	}

	public ImportExportApplicationContainerDetailEBean getContBean() {
		return contBean;
	}

	public void setContBean(ImportExportApplicationContainerDetailEBean contBean) {
		this.contBean = contBean;
	}

	public ArrayList<CntCombo> getApplicationTypeDesc() {
		return applicationTypeDesc;
	}

	public void setApplicationTypeDesc(ArrayList<CntCombo> applicationTypeDesc) {
		this.applicationTypeDesc = applicationTypeDesc;
	}

	public ArrayList<CntCombo> getManifestCargoTypeDesc() {
		return manifestCargoTypeDesc;
	}

	public void setManifestCargoTypeDesc(ArrayList<CntCombo> manifestCargoTypeDesc) {
		this.manifestCargoTypeDesc = manifestCargoTypeDesc;
	}

	public ArrayList<CntCombo> getExemptedDesc() {
		return exemptedDesc;
	}

	public void setExemptedDesc(ArrayList<CntCombo> exemptedDesc) {
		this.exemptedDesc = exemptedDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	public ArrayList<CntCombo> getHazardousCargoDesc() {
		return hazardousCargoDesc;
	}

	public void setHazardousCargoDesc(ArrayList<CntCombo> hazardousCargoDesc) {
		this.hazardousCargoDesc = hazardousCargoDesc;
	}

	public ArrayList<CntCombo> getContainerTypeDesc() {
		return containerTypeDesc;
	}

	public void setContainerTypeDesc(ArrayList<CntCombo> containerTypeDesc) {
		this.containerTypeDesc = containerTypeDesc;
	}

	public ArrayList<CntCombo> getStatusOfGoodsDesc() {
		return statusOfGoodsDesc;
	}

	public void setStatusOfGoodsDesc(ArrayList<CntCombo> statusOfGoodsDesc) {
		this.statusOfGoodsDesc = statusOfGoodsDesc;
	}

	public ArrayList<CntCombo> getContainerStatusDesc() {
		return containerStatusDesc;
	}

	public void setContainerStatusDesc(ArrayList<CntCombo> containerStatusDesc) {
		this.containerStatusDesc = containerStatusDesc;
	}

	public ArrayList<CntCombo> getContainerCatagoryDesc() {
		return containerCatagoryDesc;
	}

	public void setContainerCatagoryDesc(ArrayList<CntCombo> containerCatagoryDesc) {
		this.containerCatagoryDesc = containerCatagoryDesc;
	}

	public ArrayList<CntCombo> getTradeTypeDesc() {
		return tradeTypeDesc;
	}

	public void setTradeTypeDesc(ArrayList<CntCombo> tradeTypeDesc) {
		this.tradeTypeDesc = tradeTypeDesc;
	}

	public ArrayList<CntCombo> getCargoCategoryDesc() {
		return cargoCategoryDesc;
	}

	public void setCargoCategoryDesc(ArrayList<CntCombo> cargoCategoryDesc) {
		this.cargoCategoryDesc = cargoCategoryDesc;
	}

	public ArrayList<CntCombo> getContainerLengthList() {
		return containerLengthList;
	}

	public void setContainerLengthList(ArrayList<CntCombo> containerLengthList) {
		this.containerLengthList = containerLengthList;
	}

	public ArrayList<CntCombo> getShipStoreList() {
		return shipStoreList;
	}

	public void setShipStoreList(ArrayList<CntCombo> shipStoreList) {
		this.shipStoreList = shipStoreList;
	}
	
}
