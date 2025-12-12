package controller.vessel.transaction.serviceCancellation;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.SessionInfo;
import model.vessel.common.ServiceReqViewEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.transaction.serviceCancellation.IServiceCancellationSBeanGeneric;
import model.vessel.transaction.servicePlan.ServicePlanDtlEBean;
import model.vessel.transaction.servicePlan.ServicePlanHdrEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class ServiceCancellationAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Vessel.Transaction.Service Cancellation.Add";
	private static final String EDIT_PAGE_NAME ="Vessel.Transaction.Service Cancellation.Edit";	
	private static final String SHOW_PAGE_NAME ="Vessel.Transaction.Service Cancellation.Show";

	IServiceCancellationSBeanGeneric objLocalRemote = null;
	
	
	ServicePlanHdrEBean bean;
	ServicePlanDtlEBean dtlBean;
	ServiceReqViewEBean view;
	CALINVEBean calinveBean;
	
	
	private ArrayList<CntCombo> vslOppTypeCmb; 
	private ArrayList<CntCombo> berthingTypeCmb;
	private ArrayList<CntCombo> berthingInOutCmb;
	private ArrayList<CntCombo> harbourTugCmb;
	private ArrayList<CntCombo> delFlagDesc;
	
	public ServiceCancellationAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		
		vslOppTypeCmb = new ArrayList<CntCombo>();
		vslOppTypeCmb.add(new CntCombo("G", "General"));
		vslOppTypeCmb.add(new CntCombo("B", "Ballast"));
		vslOppTypeCmb.add(new CntCombo("R", "Reship/Unship/Repair"));
		
	
		berthingTypeCmb= new ArrayList<CntCombo>();
		berthingTypeCmb.add(new CntCombo("G", "General"));
		berthingTypeCmb.add(new CntCombo("P", "Priority Berthing"));
		berthingTypeCmb.add(new CntCombo("O", "Ousting Priority Berthing"));
		berthingTypeCmb.add(new CntCombo("D", "Double Banking"));
		
		berthingInOutCmb= new ArrayList<CntCombo>();
		berthingInOutCmb.add(new CntCombo("I", "Inside"));
		berthingInOutCmb.add(new CntCombo("O", "Outside"));
		
		harbourTugCmb= new ArrayList<CntCombo>();
		harbourTugCmb.add(new CntCombo("Y", "Harbour tugs of more than 10 Ton Bollard Pull"));
		harbourTugCmb.add(new CntCombo("N", "Other Tug/Craft"));
		
		delFlagDesc = new ArrayList<CntCombo>();
		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.transaction.servicePlan.IServicePlanSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IServiceCancellationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ServiceCancellationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IServiceCancellationSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		22-JUNE-2012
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
	* Method Name:			getAllActiveVesselNumber
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Vessel Number.
	*
	********************************************************************/	
	
	public String getAllActiveVesselNumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAllActiveVesselNumber();
		

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,ServicePlanHdrEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		ControllerUtil.multiEntryClean(request);
		return "lookup"; // Forward name NOTE : you must return that string
	}

	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception
	{

		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("SERVICE_TYPE_NAME", "false");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.multiEntryClean(request);
		return "add";
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		HttpSession session = request.getSession();
//		bean=(ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean");

		if (actn != null) {
			bean = ((ServiceCancellationAction) actn).getBean();
			
		}
	
		@SuppressWarnings("rawtypes")
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll("detailGrid",request);
		
		ArrayList newdtlList=new ArrayList();
		
		for(int i=0;i<detailGridRecords.size();i++)
		{
			ServicePlanDtlEBean dtlEBean=(ServicePlanDtlEBean)detailGridRecords.get(i);
			Object[] pk = { dtlEBean.getCalinv_vcn(),dtlEBean.getServ_req_id(),dtlEBean.getServ_req_amendment_no() };
			
			ServicePlanDtlEBean oldBean = (ServicePlanDtlEBean) objLocalRemote.getDtlByPK(pk);
	
			oldBean.setCancel_service_cd(dtlEBean.getService_cd());
			oldBean.setServ_req_amendment_no(Integer.toString(Integer.parseInt(dtlEBean.getServ_req_amendment_no())+1));
			oldBean.setDel_flag("N");
			
			newdtlList.add(oldBean);
		
		}
		
		bean.setServicePlanDtlEBeans(newdtlList);
		
		ControllerUtil.setAuditInfo(request, bean);
		Object ret=objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Service Cancellation Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			
		}
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		HttpSession session = request.getSession();
		bean=(ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean");

		if (actn != null) {
			bean = ((ServiceCancellationAction) actn).getBean();
			
		}
		
		@SuppressWarnings("rawtypes")
		ArrayList newdtlList=new ArrayList();
		@SuppressWarnings("rawtypes")
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll("detailGrid",request);
		for(int i=0;i<detailGridRecords.size();i++)
		{
			ServicePlanDtlEBean dtl=(ServicePlanDtlEBean) detailGridRecords.get(i);
			
			
			Object[] pk = { dtl.getCalinv_vcn(),dtl.getServ_req_id(),dtl.getServ_req_amendment_no() };
			
			ServicePlanDtlEBean dtlBean = (ServicePlanDtlEBean) objLocalRemote.getDtlByPK(pk);
	
			//dtlBean.setCancel_service_cd(dtl.getService_cd());
			dtlBean.setServ_req_amendment_no(Integer.toString(Integer.parseInt(dtl.getServ_req_amendment_no())));
			dtlBean.setDel_flag(dtl.getDel_flag());
			
			if(dtl.getDel_flag().equals("Y"))
				dtlBean.setCancel_service_cd("");
			else
				dtlBean.setCancel_service_cd(dtl.getCancel_service_cd());
			
			newdtlList.add(dtlBean);
			
		}
		bean.setServicePlanDtlEBeans(newdtlList);
		
		ControllerUtil.setAuditInfo(request, bean);
		Object ret=objLocalRemote.edit(bean);
		
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Service Cancellation Modified Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			
		}
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			String strPKs = (String) request.getParameter("pk");
			String[] pkValArry=strPKs.split(",");
			ControllerUtil.multiEntryClean(request);
			
			ArrayList retList = (ArrayList)objLocalRemote.getHeaderByPk(pkValArry[0]);
			ServicePlanHdrEBean ret = (ServicePlanHdrEBean) retList.get(0);
			HttpSession session = request.getSession();
			session.setAttribute("ServicePlanHdrEBean", ret);
				
			ArrayList headerGridDataList = (ArrayList) objLocalRemote.getEditViewByVCN(pkValArry[0]);
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,"headerEditGrid",headerGridDataList,ServicePlanDtlEBean.class.getName());
				((ServiceCancellationAction) actn).setBean(ret);
			}
			
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			
			ControllerUtil.multiEntryArrangeAll("headerEditGrid", request, headerGridDataList,actn);
			ControllerUtil.multiEntryArrangeAll("detailGrid", request, headerGridDataList,actn);
			return ControllerUtil.multiEntrySetForward(request, "edit");
			
	}
	
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupService
	 * Date of Creation:        22-JUNE-2012 
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Service.
	 * 
	 ********************************************************************/

//	public String lookupService(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		@SuppressWarnings("unused")
//		String paramLists = (String) request.getParameter("paramLists");
//		// this paramLists contains the comma seperated paramLists value
//
//		@SuppressWarnings("rawtypes")
//		ArrayList ret = (ArrayList) objLocalRemote.getAllVesselServicessByServiceTypeCd(paramLists);
//		if (ret != null)
//			try {
//				ControllerUtil.setLookupResult(request, response, ret,
//				ServiceEBean.class.getName());
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		return "lookup"; // Forward name NOTE : you must return that string
//	}
	
	/*********************************************************************
	 * 
	 * Method Name: 			lookupServiceType
	 * Date of Creation:        22-JUNE-2012
	 * Author Name: 			Data Core India Pvt. Ltd. 
	 * Inputs Params:			javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object 
	 * Outputs: 				java.lang.String  
	 * Purpose:				 	Generate LOV for Service Type.
	 * 
	 ********************************************************************/
	public String lookupServiceType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAllActiveServiceType();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,ServiceEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetailRecord
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on  DOD page
	*
	********************************************************************/
public String onGridClickForDetailRecord(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	HttpSession session = request.getSession();
	session.setAttribute("SERVICE_TYPE_NAME", "true");
	bean=(ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean");
	
	String strPKs = (String) request.getParameter("pk");
	String pkArr[]=strPKs.trim().split(",");
	
//	String forwdName = ControllerUtil.multiEntryGetForward(request);
	
//	if(forwdName!=null && forwdName.equals("add"))
//		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//	else if(forwdName!=null && forwdName.equals("edit"))
//		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	String otherGrid[]={"headerGrid","detailGrid"};
	String otherEbean[]={
			ServiceReqViewEBean.class.getName(),
			ServicePlanDtlEBean.class.getName()};
	
	ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);	
	
	
	@SuppressWarnings("rawtypes")
	ArrayList headerGrid = ControllerUtil.multiEntryCollectAll("headerGrid",request);
	ControllerUtil.setShowPageGridData(request, headerGrid);

	ArrayList serviceType = (ArrayList) objLocalRemote.getServiceTypeRecords(pkArr);
	
				if(serviceType.size()>0)
				{
					((ServiceCancellationAction) actn).setDtlBean((ServicePlanDtlEBean)serviceType.get(0));
					
				}
				ControllerUtil.setActiveTag(request, "1");
	
	return "add";//ControllerUtil.multiEntryGetForward(request);//M.E.
	
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForDetailRecordEdit
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on  DOD page at the time of edit
	*
	********************************************************************/
	public String onGridClickForDetailRecordEdit(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	

		String otherGrid[]={"headerEditGrid","detailGrid"};
		String otherEbean[]={
				ServicePlanDtlEBean.class.getName(),
				ServicePlanDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		HttpSession session = request.getSession();
		bean=(ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean");
		
		String strPKs = (String) request.getParameter("pk");
		String pkArr[]=strPKs.trim().split(",");
		ArrayList serviceType = (ArrayList) objLocalRemote.getServiceTypeRecordsForEdit(pkArr);
		
		ControllerUtil.setShowPageGridData(request,"detailGrid",serviceType,ServicePlanDtlEBean.class.getName());
		
		ControllerUtil.multiEntryArrangeAll("detailGrid", request, serviceType,actn);
		ControllerUtil.setActiveTag(request, "1");
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");
		
		}
//*******************************Edit Detail Grid Record Before Save***************************

	/*********************************************************************
	*
	* Method Name:			editDetailGridDataBeforeSave
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on  DOD page before add
	*
	********************************************************************/
	public String editDetailGridDataBeforeSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntryGet(actn, ((ServiceCancellationAction)actn).getDtlBean(), "detailGrid", "bean", "dtlBean", request);//SB:ME
		ControllerUtil.setActiveTag(request, "1");
		String strPKs = (String) request.getParameter("pk");
		if(strPKs.equals(","))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		String otherGrid[]={"headerGrid","detailGrid"};
		String otherEbean[]={
				ServiceReqViewEBean.class.getName(),
				ServicePlanDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		//		return ControllerUtil.multiEntryGetForward(request);//M.E.
		return "add";
		}
	
	/*********************************************************************
	*
	* Method Name:			editDetailGridDataForEdit
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on  DOD page for edit
	*
	********************************************************************/
	
	public String editDetailGridDataForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		ControllerUtil.multiEntryGet(actn, ((ServiceCancellationAction)actn).getDtlBean(), "detailGrid", "bean", "dtlBean", request);//SB:ME

		ControllerUtil.setActiveTag(request, "1");
		
		
		String otherGrid[]={"headerEditGrid","detailGrid"};
		String otherEbean[]={
				ServicePlanDtlEBean.class.getName(),
				ServicePlanDtlEBean.class.getName()};
		
		String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
//		if(forwdName!=null && forwdName.equals("add"))
//			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//		else if(forwdName!=null && forwdName.equals("edit"))
//			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		try {
			ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
	
	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDetailGrid
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String onOkClickForDetailGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		HttpSession session = request.getSession();
		session.setAttribute("SERVICE_TYPE_NAME", "false");
		String otherDtlGrid[]={"headerEditGrid","detailGrid"};
		String otherDtlEbean[]={
				ServiceReqViewEBean.class.getName(),
				ServicePlanDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
		String otherGrid[]={"headerGrid"};
		String otherEbean[]={
				ServiceReqViewEBean.class.getName()};
		
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		dtlBean = ((ServiceCancellationAction) actn).getDtlBean();
		
		
		//*******************removed record from header grid************************
		ArrayList headerGrid = ControllerUtil.multiEntryCollectAll("headerGrid",request);
		ArrayList list=new ArrayList();
		for(int i=0;i<headerGrid.size();i++)
		{
			ServiceReqViewEBean recview=(ServiceReqViewEBean) headerGrid.get(i);
			if(!dtlBean.getService_cd().equals(recview.getService_cd()))
			{
				list.add(headerGrid.get(i));
				
			}
			
		}
	
		
		ControllerUtil.multiEntryArrangeAll("headerGrid", request, list,actn);
		//*************************************************************************************
		
	ControllerUtil.setActiveTag(request, "1");
	ControllerUtil.multiEntryAddEdit(actn,dtlBean,"detailGrid",request,ServicePlanDtlEBean.class.getName(),null,otherGrid,otherEbean);
	if (actn != null) {
		((ServiceCancellationAction) actn).setDtlBean(null);
//		((ServiceCancellationAction) actn).setBean((ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean"));
		}
//	return ControllerUtil.multiEntryGetForward(request);//M.E.
	return "add";
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForDetailGridEdit
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String onOkClickForDetailGridEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		dtlBean = ((ServiceCancellationAction) actn).getDtlBean();
		bean=((ServiceCancellationAction) actn).getBean();
		
		ControllerUtil.multiEntryAddEdit(actn,dtlBean,"detailGrid",request,
				ServicePlanDtlEBean.class.getName(),null,null,null);// M.E.
		
		((ServiceCancellationAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		String otherDtlGrid[]={"headerEditGrid","detailGrid"};
		String otherDtlEbean[]={
				ServicePlanDtlEBean.class.getName(),
				ServicePlanDtlEBean.class.getName()};

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
		return ControllerUtil.multiEntryGetForward(request);//M.E.
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForServicesPopulateToHeaderGrid
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To Populate Services ToHeader Grid.
	*
	********************************************************************/	
	
	//*******************************************HEADER********************************************************
	public String onOkClickForServicesPopulateToHeaderGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
		if(forwdName!=null && forwdName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else if(forwdName!=null && forwdName.equals("edit"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = onOkClickForServicesPopulateToHeaderGridCommon(request,response,actn);
		String otherDtlGrid[]={"headerEditGrid","detailGrid"};
		String otherDtlEbean[]={
				ServiceReqViewEBean.class.getName(),
				ServicePlanDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForServicesPopulateToHeaderGridCommon
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	private String onOkClickForServicesPopulateToHeaderGridCommon(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("ServicePlanHdrEBean", bean);
			String vcn=bean.getCalinv_vcn();
			
			ArrayList headerGridList = (ArrayList) objLocalRemote.getViewByVCN(vcn);
	
			if (bean != null) {
				
				ControllerUtil.setShowPageGridData(request,"headerGrid",headerGridList,ServiceReqViewEBean.class.getName());
				((ServiceCancellationAction) actn).setBean(bean);
			}
			ControllerUtil.multiEntryArrangeAll("headerGrid", request, headerGridList,actn);
			String otherDtlGrid[]={"headerEditGrid","detailGrid"};
			String otherDtlEbean[]={
					ServiceReqViewEBean.class.getName(),
					ServicePlanDtlEBean.class.getName()};
			
//			String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
//			if(forwdName!=null && forwdName.equals("add"))
//				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//			else if(forwdName!=null && forwdName.equals("edit"))
//				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			
			ControllerUtil.multiEntryRefreshData(request, otherDtlGrid, otherDtlEbean);
		return "add";//ControllerUtil.multiEntryGetForward(request);//M.E.
	}

	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		22-JUNE-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForServicesPopulateToHeaderGrid")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForServicesPopulateToHeaderGrid")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateForAtleastOneDtl(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateForAtleastOneDtl(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForDetailGrid")) 
		{
			return validateDetail(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("onOkClickForDetailGridEdit")) 
		{
			return validateDetail(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateDetail
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			dtlBean = ((ServiceCancellationAction) actn).getDtlBean();
		}
		if (dtlBean != null)
		{
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getService_type_cd(),"Service Type","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("dtlBean.service_type",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getService_cd(),"Service Description","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("dtlBean.service_cd",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getCancel_service_cd(),"Service Plan Id","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("dtlBean.cancel_service_cd",chkFldErrMsg);
				found = true;
			}
			
			chkFldErrMsg = ValidateUtil.chkFld(dtlBean.getCancelServDesc(),"Service Description","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("dtlBean.cancelServDesc",chkFldErrMsg);
				found = true;
			}
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);			
		}
		if (found)
		{	
			try {
	
				String otherGrid[]={"headerGrid","detailGrid"};
				String otherEbean[]={
						ServiceReqViewEBean.class.getName(),
						ServicePlanDtlEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
				
				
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
	* Date of Creation:		22-JUNE-2012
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
			bean = ((ServiceCancellationAction) actn).getBean();
		}
		if (bean != null) 
		{
			chkFldErrMsg = ValidateUtil.chkFld(bean.getVessel_no(),"Vessel No","M");
			if (chkFldErrMsg != null) 
			{
				addFieldError("bean.vessel_no",chkFldErrMsg);
				found = true;
			}
		

		if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		if (found)
		{	
			try {
				
				String gridIds[]={"detailGrid"};
				String ebeanClassName[]={ServicePlanDtlEBean.class.getName()};
				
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
	* Method Name:			validateAddSave
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateForAtleastOneDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName)
	
	{
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((ServiceCancellationAction) actn).getBean();
		}
		if (bean != null) 
		{
		
		//Validation For atleast One Detail:Starts//
		
		if(bean.getServicePlanDtlEBeans()== null)
		{				
			try {
				@SuppressWarnings("rawtypes")
				ArrayList detailList = ControllerUtil.multiEntryCollectAll("detailGrid",request);
				
				if(detailList.size() <= 0)
				{
					if(bean.getVessel_no() == null || bean.getVessel_no().length() <= 0)
					{
						ControllerUtil.setActiveTag(request, "0");
					}
					else
					{
//					   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Detail for "+bean.getVslName());
					   ControllerUtil.setPageErrorMessage(request, "Can't Submit, Please Enter Atleast One Detail");
										
					   ControllerUtil.setActiveTag(request, "1");
					   found = true;
					}
				}
				else
				{
					for(int i=0;i<detailList.size();i++)
					{
						ServicePlanDtlEBean detail=(ServicePlanDtlEBean) detailList.get(i);
						ArrayList dodList=(ArrayList) detail.getServicePlanDtlOfDtlEBeans();
						if(dodList==null || dodList.size() <= 0)
						{
							if(bean.getVessel_no() == null || bean.getVessel_no().length() <= 0)
							{
								ControllerUtil.setActiveTag(request, "0");
							}
						}
					}
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		//Validation For atleast One Detail:Ends //
		
	
	if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
	}
	if (found)
	{	
		try {
			
			String gridIds[]={"detailGrid"};
			String ebeanClassName[]={ServicePlanDtlEBean.class.getName()};
			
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

	
	public ServicePlanHdrEBean getBean() {
		return bean;
	}
	public void setBean(ServicePlanHdrEBean bean) {
		this.bean = bean;
	}
	public ServicePlanDtlEBean getDtlBean() {
		return dtlBean;
	}
	public void setDtlBean(ServicePlanDtlEBean dtlBean) {
		this.dtlBean = dtlBean;
	}
	public ArrayList<CntCombo> getVslOppTypeCmb() {
		return vslOppTypeCmb;
	}
	public void setVslOppTypeCmb(ArrayList<CntCombo> vslOppTypeCmb) {
		this.vslOppTypeCmb = vslOppTypeCmb;
	}
	public ArrayList<CntCombo> getBerthingTypeCmb() {
		return berthingTypeCmb;
	}
	public void setBerthingTypeCmb(ArrayList<CntCombo> berthingTypeCmb) {
		this.berthingTypeCmb = berthingTypeCmb;
	}
	public ArrayList<CntCombo> getBerthingInOutCmb() {
		return berthingInOutCmb;
	}
	public void setBerthingInOutCmb(ArrayList<CntCombo> berthingInOutCmb) {
		this.berthingInOutCmb = berthingInOutCmb;
	}
	public ArrayList<CntCombo> getHarbourTugCmb() {
		return harbourTugCmb;
	}
	public void setHarbourTugCmb(ArrayList<CntCombo> harbourTugCmb) {
		this.harbourTugCmb = harbourTugCmb;
	}
	public ServiceReqViewEBean getView() {
		return view;
	}
	public void setView(ServiceReqViewEBean view) {
		this.view = view;
	}
	public CALINVEBean getCalinveBean() {
		return calinveBean;
	}
	public void setCalinveBean(CALINVEBean calinveBean) {
		this.calinveBean = calinveBean;
	}

		
	/*********************************************************************
	*
	* Method Name:			lookupCancelServiceReqId
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve  all active vessel service 
	*
	********************************************************************/

	public Object lookupCancelServiceReqId(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
	
		String addedIds=" ";//request.getParameter("paramLists");
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("detailGrid",request);
		for(int i=0;i<detailList.size();i++)
		{
			ServicePlanDtlEBean detail=(ServicePlanDtlEBean) detailList.get(i);
			if(addedIds.equals(" "))
				addedIds="'"+detail.getServ_req_id()+"'";
			else
				addedIds=addedIds+",'"+detail.getServ_req_id()+"'";
		}
		
		Object[] ob={params,addedIds};
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupCancelServiceReqId(ob);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ServicePlanDtlEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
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
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vslName_rs");
		String calinvVcn= request.getParameter("calinv_vcn_rs");
		String vesselTypeNm= request.getParameter("vessel_type_rs");
		String imo= request.getParameter("imo_number_rs");
		String agentNm= request.getParameter("agentName_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				vesselNm,
				calinvVcn,
				vesselTypeNm,
				imo,
				agentNm,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,ServicePlanHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
}
	



