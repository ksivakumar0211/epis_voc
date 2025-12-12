package controller.portOperation.application.cargoChargeAssesment;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentCommDODEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentContDODEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDetailEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentEBean;
import model.portOperation.application.cargoChargeAssesment.ICargoChargeAssesmentSBeanGeneric;
import model.portOperation.master.partyFunctionCode.PartyFunctionCodeEBean;
import model.portOperation.master.pcsPackageType.PCSPackageTypeEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.systemAdministration.master.zone.ZoneEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.serviceType.ServiceTypeEBean;
import model.vessel.master.uom.UOMEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CargoChargeAssesmentAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	
	ICargoChargeAssesmentSBeanGeneric objLocalRemote = null;
	private CargoChargeAssesmentEBean bean;
	private CargoChargeAssesmentDetailEBean detailBean;
	
	

	private static final String  ADD_PAGE_NAME="Port Operation.Application.Cargo Charge Assesment.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Application.Cargo Charge Assesment.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Application.Cargo Charge Assesment.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Application.Cargo Charge Assesment.Show";
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Cargo Charge Assesment.Upload";
	
	private ArrayList<CntCombo> applTypeFlagDesc;
	private ArrayList<CntCombo> serviceCategoryDesc;
	private ArrayList<CntCombo> cargoTradeDesc;
	private ArrayList<CntCombo> tdsToDeductedDesc;
	private ArrayList<CntCombo> stampdutyRecoveryDesc;
	private ArrayList<CntCombo> octroiDesc;
	private ArrayList<CntCombo> paymentModeDesc;
	private ArrayList<CntCombo> statusFlagDesc;	// New field added on 15.01.2013 as instructed by Subhabrata da.
	
	//For Detail 
	private ArrayList<CntCombo> handlingTypeDesc;
	private ArrayList<CntCombo> disposalModeDesc;
	private ArrayList<CntCombo> isCharitableDesc;
	private ArrayList<CntCombo> destinationDesc;
	private ArrayList<CntCombo> modeOfOperationDesc;
	private ArrayList<CntCombo> backToTownDesc;
	
	public CargoChargeAssesmentAction() 
	{
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		applTypeFlagDesc = new ArrayList<CntCombo>();
		serviceCategoryDesc = new ArrayList<CntCombo>();
		cargoTradeDesc = new ArrayList<CntCombo>();
		tdsToDeductedDesc = new ArrayList<CntCombo>();
		stampdutyRecoveryDesc = new ArrayList<CntCombo>();
		octroiDesc = new ArrayList<CntCombo>();
		paymentModeDesc = new ArrayList<CntCombo>();
		
		handlingTypeDesc = new ArrayList<CntCombo>();
		disposalModeDesc = new ArrayList<CntCombo>();
		isCharitableDesc = new ArrayList<CntCombo>();
		destinationDesc = new ArrayList<CntCombo>();
		modeOfOperationDesc = new ArrayList<CntCombo>();
		backToTownDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
		applTypeFlagDesc.add(new CntCombo("S", "Select"));
		applTypeFlagDesc.add(new CntCombo("I", "Import"));
		applTypeFlagDesc.add(new CntCombo("E", "Export")); 
//		applTypeFlagDesc.add(new CntCombo("B", "Both")); 	commented on 14.01.2013 by Prosenjit as instructed by Subhabrata da.
//		applTypeFlagDesc.add(new CntCombo("T", "Transhipment")); 
		
		serviceCategoryDesc.add(new CntCombo("V", "Vessel"));
		serviceCategoryDesc.add(new CntCombo("G", "Cargo")); 
		serviceCategoryDesc.add(new CntCombo("C", "Container")); 
		
		cargoTradeDesc.add(new CntCombo("F", "Foreign"));
		cargoTradeDesc.add(new CntCombo("C", "Costal")); 
		cargoTradeDesc.add(new CntCombo("I", "IWT")); 
		
		tdsToDeductedDesc.add(new CntCombo("Y", "Yes"));
		tdsToDeductedDesc.add(new CntCombo("N", "No")); 
		
		stampdutyRecoveryDesc.add(new CntCombo("Y", "Yes"));
		stampdutyRecoveryDesc.add(new CntCombo("N", "No")); 
		
		octroiDesc.add(new CntCombo("Y", "Yes"));
		octroiDesc.add(new CntCombo("N", "No")); 
		
		paymentModeDesc.add(new CntCombo("E", "E"));
		paymentModeDesc.add(new CntCombo("P", "P")); 
		
		handlingTypeDesc.add(new CntCombo("M","Mechanical"));
		handlingTypeDesc.add(new CntCombo("C","Conventional"));
		
		disposalModeDesc.add(new CntCombo("L","Loose"));
		disposalModeDesc.add(new CntCombo("B","Bag"));
		
		isCharitableDesc.add(new CntCombo("N", "No")); 
		isCharitableDesc.add(new CntCombo("Y", "Yes"));
		
		destinationDesc.add(new CntCombo("N", "No")); 
		destinationDesc.add(new CntCombo("Y", "Yes"));

		modeOfOperationDesc.add(new CntCombo("A", "Mechanical"));
		modeOfOperationDesc.add(new CntCombo("B", "Manual")); 
		
		backToTownDesc.add(new CntCombo("Y", "Yes"));
		backToTownDesc.add(new CntCombo("N", "No")); 
		return null;

	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.application.cargoChargeAssesment.ICargoChargeAssesmentSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ICargoChargeAssesmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CargoChargeAssesmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICargoChargeAssesmentSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,CargoChargeAssesmentEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		16-MAY-2012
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
	
	//Detail Starts
	
	/*********************************************************************
	*
	* Method Name:			okClickForDetail
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		detailBean = ((CargoChargeAssesmentAction) actn).getDetailBean();
		ControllerUtil.multiEntryAddEdit(actn,detailBean,"DETAIL_GRID",request,
				CargoChargeAssesmentDetailEBean .class.getName(),null,null,null);// M.E.
				
		((CargoChargeAssesmentAction) actn).setDetailBean(null);
		ControllerUtil.setActiveTag(request, "1");
		//ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddDetail
	* Date of Creation:		16-MAY-2012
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
	* Date of Creation:		16-MAY-2012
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
	* Date of Creation:		16-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Detail page
	*
	********************************************************************/
	
	public String onGridClickDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CargoChargeAssesmentAction)actn).getDetailBean(), "DETAIL_GRID", "bean", "detailBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGrid[]= null;
		String otherEbean[]= null;
		
		/*ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);*/
		
		// Added for View-mode by Prosenjit on 11.03.2013. 
		CargoChargeAssesmentEBean ret = (CargoChargeAssesmentEBean)((CargoChargeAssesmentAction)actn).getBean();
		
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else if( ret.getStatus_flag()!= null )
		{
			if(ret.getStatus_flag().equalsIgnoreCase("D")){
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);	
			}
			return ControllerUtil.multiEntryGetForward(request);
		}
		else{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
				return ControllerUtil.multiEntrySetForward(request, "edit");
		}
		//End of Addition.
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteDetail
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CargoChargeAssesmentDetailEBean.class, "DETAIL_GRID", "bean", request);//M.E.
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
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"DETAIL_GRID"};
		String ebeanClassName[]={CargoChargeAssesmentDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return ControllerUtil.multiEntryGetForward(request);

	}
	//Detail Ends
	
	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Parent settings after coming from child link
	*
	********************************************************************/
	/** method modified on 15.01.2013 by Prosenjit,as instructed by Subhabrata da. **/
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		Object ob=ControllerUtil.multiEntryGatherDofD("DETAIL_GRID",request);
		
		Object[] obArr=(Object[])ob;
		@SuppressWarnings("unchecked")
		ArrayList<CargoChargeAssesmentDetailEBean> detailList=(ArrayList<CargoChargeAssesmentDetailEBean>)obArr[1];
		
		/// done() method modified by PROSENJIT on 24.08.2012, as instructed by Subhabrata da.
		CargoChargeAssesmentEBean  header = ((CargoChargeAssesmentEBean)obArr[0]);
		header.setDetail(detailList);
		/// End of modification.
			
		((CargoChargeAssesmentAction)actn).setBean(header);
			
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, detailList,actn);
		ControllerUtil.setShowPageGridData(request,"DETAIL_GRID",detailList,CargoChargeAssesmentDetailEBean.class.getName());
		
		//View mode added on 15.01.2013 by Prosenjit.
//		Boolean viewMode = (Boolean)request.getSession().getAttribute("IE_VIEW_MODE");
//		if(viewMode != null || viewMode)
//		
//		{
//			ControllerUtil.enableViewMode(request);
//			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
//		}
		//End of addition.
		
		String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
		if(forwdName!=null && forwdName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else if(forwdName!=null && forwdName.equals("edit"))
		{
			if(bean.getStatus_flag().equals("S")){
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			}
			else{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
		}
		
		String gridIds[]={"DETAIL_GRID"};
		String ebeanClassName[]={CargoChargeAssesmentDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setActiveTag(request, "1");
		
		////////////////For Approval //////////////////	
			/*if(bean.getStatus_flag().equals("S"))
				this.enableApprovalMode(request);
			else
				ControllerUtil.enableViewMode(request);*/
		////////////////For Approval //////////////////
		return forwdName;//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		17-MAY-2012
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
			bean = ((CargoChargeAssesmentAction) actn).getBean();
		}
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		// Zone_id has benn blocked internally by PROSENJIT on 27.08.2012,as instrusted by Subhabrata da. 
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		//End of blocking.
		
		ControllerUtil.setAuditInfo(request, bean);
		
		ArrayList<CargoChargeAssesmentDetailEBean> detailList =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);// M.E. ************************
		
		bean.setDetail(detailList);// M.E. ************************
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			/// Message modified by PROSENJIT on 24.08.2012/25.02.2013, as discussed by Subhabrata da.
			ControllerUtil.setPageSuccessMessage(request,"Cargo Charge Assesment Added Successfully - <b><font color='navy'>"+((String[])ret)[1]+"</font></b>");
			/// End.
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				String gridIds[]={"DETAIL_GRID"};
				String ebeanClassName[]={CargoChargeAssesmentDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((CargoChargeAssesmentAction) actn).setBean(null);
		return show(request,response,actn);// Forward name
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
		CargoChargeAssesmentEBean cargoChargeAssesment = (CargoChargeAssesmentEBean) objLocalRemote.getByPK(pkValArry);
		
		if (actn != null)
			((CargoChargeAssesmentAction) actn).setBean(cargoChargeAssesment);
		
		ControllerUtil.multiEntryClean(request);
		
		// Container Tab
		@SuppressWarnings("unchecked")
		ArrayList<CargoChargeAssesmentDetailEBean> detailList = (ArrayList<CargoChargeAssesmentDetailEBean>)ModelUtil.getArrayListFromPersistanceBag(cargoChargeAssesment.getDetail().toArray(), CargoChargeAssesmentDetailEBean.class.getName());
		cargoChargeAssesment.setDetail(null);

		// Container DOD Tab
		if(detailList != null)
		{
			for(int i = 0; i < detailList.size(); i++)
			{
				CargoChargeAssesmentDetailEBean detailObj = (CargoChargeAssesmentDetailEBean)detailList.get(i);
				ArrayList<CargoChargeAssesmentContDODEBean> contDODList= (ArrayList<CargoChargeAssesmentContDODEBean>)ModelUtil.getArrayListFromPersistanceBag(detailObj.getContDOD().toArray(), CargoChargeAssesmentContDODEBean.class.getName());
				detailObj.setContDOD(contDODList);
				
				ArrayList<CargoChargeAssesmentCommDODEBean> commDODList = (ArrayList<CargoChargeAssesmentCommDODEBean>)ModelUtil.getArrayListFromPersistanceBag(detailObj.getCommDOD().toArray(), CargoChargeAssesmentCommDODEBean.class.getName());
				detailObj.setCommDOD(commDODList);
			}
		}
		
		
		if(cargoChargeAssesment != null)
		{
			ControllerUtil.setShowPageGridData(request, "DETAIL_GRID",detailList,CargoChargeAssesmentDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("DETAIL_GRID", request, detailList,actn);
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		//If req Activity = Y , Page will open in View mode(starts)
		if(cargoChargeAssesment.getReqcoc_activity() != null){
			if(cargoChargeAssesment.getReqcoc_activity().equals("Y"))
			{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);				
			}
		}
		//If req Activity = Y , Page will open in View mode(ends)
		
		/* Open Edit Page in View Mode Only when
		 * REQCOC Submit Status will be either any of the following
		 * S ->Submit
		 * D ->Draft
		 * 
		 * Field added on 14-01-2013 by Prosenjit as said by Subhabrata da. */		
		if( cargoChargeAssesment.getStatus_flag().equals("S") )
		{
			ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
			ControllerUtil.enableViewMode(request);				
		}
		/*	End of Addition	*/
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
	
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ArrayList detail =ControllerUtil.multiEntryCollectAll("DETAIL_GRID",request);
		
		
		if (actn != null) {
			bean = ((CargoChargeAssesmentAction) actn).getBean();
		}
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		String[] pk = {bean.getReqcoc_document_number(),bean.getReqcoc_amendment_number()};
		CargoChargeAssesmentEBean oldBean = (CargoChargeAssesmentEBean) objLocalRemote.getByPK(pk);
		
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		bean.setDetail(detail);
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			/// Message modified by PROSENJIT on 24.08.2012, as discussed by Subhabrata da.
			ControllerUtil.setPageSuccessMessage(request,"Cargo Charge Assesment Modified Successfully ");
			/// End.
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		22-MAY-2012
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
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			ControllerUtil.setPageName(request, "Port Operation.Application.Cargo Charge Assesment.Add");
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			ControllerUtil.setPageName(request, "Port Operation.Application.Cargo Charge Assesment.Edit");
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddDetail")) 
		{
			ControllerUtil.setPageName(request, "Port Operation.Application.Cargo Charge Assesment.Add");
			return validateDetail(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditDetail")) 
		{
			ControllerUtil.setPageName(request, "Port Operation.Application.Cargo Charge Assesment.Edit");
			return validateDetail(request, response, actn, "edit");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateDetail
	* Date of Creation:		22-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			detailBean = ((CargoChargeAssesmentAction) actn).getDetailBean();
		}
		
		/*if (detailBean.getRecord_number() == null || detailBean.getRecord_number().equals("") || detailBean.getRecord_number().length() <= 0) 
		{
			addFieldError("detailBean.record_number","Record number is required");
			found = true;
		}else{
			if(detailBean.getRecord_number() != null || detailBean.getRecord_number().length() != 0){
				try{
					Integer recordNo = Integer.parseInt(detailBean.getRecord_number().toString());
					if(recordNo < 0)
					{
						addFieldError("detailBean.record_number", "Please Enter a positive Record Number");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.record_number", "Record Number is a Numeric Field");
					found = true;
				}
			}
		}*/
		/** validation modified by Prosenjit. **/
		chkFldErrMsg = ValidateUtil.chkFld(detailBean.getRecord_number(),"Record Number","MPI#6");
		if (chkFldErrMsg != null) {
			addFieldError("detailBean.record_number",chkFldErrMsg);
			found = true;
		}
		
		/*if (detailBean.getService_type() == null || detailBean.getService_type().equals("") || detailBean.getService_type().length() <= 0) 
		{
			addFieldError("detailBean.service_type","Service type is required");
			found = true;
		}*/
		chkFldErrMsg = ValidateUtil.chkFld(detailBean.getService_type(),"Service Type","M");
		if (chkFldErrMsg != null) {				
			addFieldError("detailBean.service_type",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(detailBean.getQuantity_weight1(),"Quantity 1","PF#15,3");
		if (chkFldErrMsg != null) {
			addFieldError("detailBean.quantity_weight1",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg = ValidateUtil.chkFld(detailBean.getQuantity_weight2(),"Quantity 2","PF#15,3");
		if (chkFldErrMsg != null) {
			addFieldError("detailBean.quantity_weight2",chkFldErrMsg);
			found = true;
		}
		/*if(!detailBean.getQuantity_weight1().equals("")){
			if(detailBean.getQuantity_weight1() != null || detailBean.getQuantity_weight1().length() != 0){
				try{
					Integer quanWt1 = Integer.parseInt(detailBean.getQuantity_weight1().toString());
					if(quanWt1 < 0)
					{
						addFieldError("detailBean.quantity_weight1", "Please Enter a positive Quantity 1");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.quantity_weight1", "Quantity 1 is a Numeric Field");
					found = true;
				}
			}
		}
		if(!detailBean.getQuantity_weight2().equals("")){
			if(detailBean.getQuantity_weight2() != null || detailBean.getQuantity_weight2().length() != 0){
				try{
					Integer quanWt2 = Integer.parseInt(detailBean.getQuantity_weight2().toString());
					if(quanWt2 < 0)
					{
						addFieldError("detailBean.quantity_weight2", "Please Enter a positive Quantity 2");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.quantity_weight2", "Quantity 2 is a Numeric Field");
					found = true;
				}
			}
		}*/
		chkFldErrMsg = ValidateUtil.chkFld(detailBean.getVolume(),"Volume","PF#10,2");
		if (chkFldErrMsg != null) {
			addFieldError("detailBean.volume",chkFldErrMsg);
			found = true;
		}
		/*if(!detailBean.getVolume().equals("")){
			if(detailBean.getVolume() != null || detailBean.getVolume().length() != 0){
				try{
					Integer vol = Integer.parseInt(detailBean.getVolume().toString());
					if(vol < 0)
					{
						addFieldError("detailBean.volume", "Please Enter a positive Volume");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.volume", "Volume is a Numeric Field");
					found = true;
				}
			}
		}*/
		
		if(!detailBean.getCargo_value_cif().equals("")){
			if(detailBean.getCargo_value_cif() != null || detailBean.getCargo_value_cif().length() != 0){
				try{
					Integer cif = Integer.parseInt(detailBean.getCargo_value_cif().toString());
					if(cif < 0)
					{
						addFieldError("detailBean.cargo_value_cif", "Please Enter a positive Cargo CIF Value");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.cargo_value_cif", "Cargo CIF Value is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!detailBean.getCargo_value_fob().equals("")){
			if(detailBean.getCargo_value_fob() != null || detailBean.getCargo_value_fob().length() != 0){
				try{
					Integer fob = Integer.parseInt(detailBean.getCargo_value_fob().toString());
					if(fob < 0)
					{
						addFieldError("detailBean.cargo_value_fob", "Please Enter a positive Cargo FOB Value");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.cargo_value_fob", "Cargo FOB Value is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!detailBean.getNo_of_package().equals("")){
			if(detailBean.getNo_of_package() != null || detailBean.getNo_of_package().length() != 0){
				try{
					Integer nop = Integer.parseInt(detailBean.getNo_of_package().toString());
					if(nop < 0)
					{
						addFieldError("detailBean.no_of_package", "Please Enter a positive Number Of Package Value");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.no_of_package", "Number Of Package Value is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!detailBean.getWeight_demurrage().equals("")){
			if(detailBean.getWeight_demurrage() != null || detailBean.getWeight_demurrage().length() != 0){
				try{
					Integer wd = Integer.parseInt(detailBean.getWeight_demurrage().toString());
					if(wd < 0)
					{
						addFieldError("detailBean.weight_demurrage", "Please Enter a positive Weight of Cargo for Demurrage Value");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.weight_demurrage", "Weight of Cargo for Demurrage Value is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!detailBean.getNo_of_do().equals("")){
			if(detailBean.getNo_of_do() != null || detailBean.getNo_of_do().length() != 0){
				try{
					Integer wd = Integer.parseInt(detailBean.getNo_of_do().toString());
					if(wd < 0)
					{
						addFieldError("detailBean.no_of_do", "Please Enter a positive No of DO Value");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.no_of_do", "No of DO Value is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!detailBean.getArea_occupied().equals("")){
			if(detailBean.getArea_occupied() != null || detailBean.getArea_occupied().length() != 0){
				try{
					Integer ao = Integer.parseInt(detailBean.getArea_occupied().toString());
					if(ao < 0)
					{
						addFieldError("detailBean.area_occupied", "Please Enter a positive Area Occupied Value");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("detailBean.area_occupied", "Area Occupied Value is a Numeric Field");
					found = true;
				}
			}
		}
		if(!detailBean.getLanding_date_s().equals("")){
			if (detailBean.getLanding_date() != null && detailBean.getLanding_date().after(new Date())) {
				addFieldError("detailBean.landing_date_s","General landing Date should not be After the System Date.");
				found = true;
			}
		}
		if (found)
		{
			ControllerUtil.setActiveTag(request, "1");
			try {
				
				String gridIds[]={"DETAIL_GRID"};
				String ebeanClassName[]={CargoChargeAssesmentDetailEBean.class.getName()};
				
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
	* Method Name:			validateAddEdit
	* Date of Creation:		22-MAY-2012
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
			bean = ((CargoChargeAssesmentAction) actn).getBean();
		}
		
		/* Validation has been added by PROSENJIT on 27.08.2012,as instructed by Subhabrata da. */		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getZone_id(),"Zone","M");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.zone_id",chkFldErrMsg);
			found = true;
		}
		/* End of Addition */
		
		if (bean.getVcn() == null || bean.getVcn().equals("") || bean.getVcn().length() <= 0) 
		{
			addFieldError("bean.vcn","Vessel Name is required.");
			found = true;
		}
		
		if (bean.getAppl_type_flag().equals("S")) 
		{
			addFieldError("bean.appl_type_flag", "Import/Export is required.");
			found = true;
		}
// Priyanka Starts //
//		if (bean.getIgm_no() == null || bean.getIgm_no().equals("") || bean.getIgm_no().length() <= 0) 
//		{
//			addFieldError("bean.igm_no","IGM No is required");
//			found = true;
//		}else{
		if(bean.getIgm_no().length() > 0)
// Priyanka Ends //
			try{
				Integer srlNo = Integer.parseInt(bean.getIgm_no().toString());
				if(srlNo < 0)
				{
					addFieldError("bean.igm_no", "Please Enter a positive IGM No");
					found = true;
				}
			}
			catch(Exception ex)
			{
				addFieldError("bean.igm_no", "IGM No is a Numeric Field");
				found = true;
			}
//		} // Priyanka Commented

// Priyanka Starts //
//		if (bean.getIgm_date_s() == null || bean.getIgm_date_s().equals("") || bean.getIgm_date_s().length() <= 0) 
//		{
//			addFieldError("bean.igm_date_s","IGM Date is required");
//			found = true;
//		}
// Priyanka Ends //
		
		if(!bean.getIgm_date_s().equals("")){
			if (bean.getIgm_date() != null && bean.getIgm_date().after(new Date())) {
				addFieldError("bean.igm_date_s","IGM Date should not be After the System Date.");
				found = true;
			}	
		}
		
		if (bean.getAgency_qualifier_code() == null || bean.getAgency_qualifier_code().equals("") || bean.getAgency_qualifier_code().length() <= 0) 
		{
			addFieldError("bean.agency_qualifier_code","Agency type qualifier is required.");
			found = true;
		}
		if (bean.getAgency_code() == null || bean.getAgency_code().equals("") || bean.getAgency_code().length() <= 0) 
		{
			addFieldError("bean.agency_code","Agency is required.");
			found = true;
		}
		if (bean.getBill_party_code() == null || bean.getBill_party_code().equals("") || bean.getBill_party_code().length() <= 0) 
		{
			addFieldError("bean.bill_party_code","Bill To Party is required.");
			found = true;
		}
		
		if(!bean.getRotation_number().equals("")){
			if(bean.getRotation_number() != null || bean.getRotation_number().length() != 0){
				try{
					Integer rotationNo = Integer.parseInt(bean.getRotation_number().toString());
					if(rotationNo < 0)
					{
						addFieldError("bean.rotation_number", "Please Enter a positive Rotation Number");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.rotation_number", "Rotation Number is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!bean.getSb_number().equals("")){
			if(bean.getSb_number() != null || bean.getSb_number().length() != 0){
				try{
					Integer sbNum = Integer.parseInt(bean.getSb_number().toString());
					if(sbNum < 0)
					{
						addFieldError("bean.sb_number", "Please Enter a positive SB Number");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.sb_number", "SB Number is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!bean.getRotation_date_s().equals("")){
			if (bean.getRotation_date() != null && bean.getRotation_date().after(new Date())) {
				addFieldError("bean.rotation_date_s","Rotation Date should not be After the System Date.");
				found = true;
			}
		}
		
		if(!bean.getSb_date_s().equals("")){	
			if (bean.getSb_date() != null && bean.getSb_date().after(new Date())) {
				addFieldError("bean.sb_date_s","SB Date should not be After the System Date.");
				found = true;
			}
		}
		
		if(!bean.getLine_no().equals("")){
			if(bean.getLine_no() != null || bean.getLine_no().length() != 0){
				try{
					Integer lineNo = Integer.parseInt(bean.getLine_no().toString());
					if(lineNo < 0)
					{
						addFieldError("bean.line_no", "Please Enter a positive Line Number");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.line_no", "Line Number is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!bean.getSub_line_no().equals("")){
			if(bean.getSub_line_no() != null || bean.getSub_line_no().length() != 0){
				try{
					Integer SubLineNo = Integer.parseInt(bean.getSub_line_no().toString());
					if(SubLineNo < 0)
					{
						addFieldError("bean.sub_line_no", "Please Enter a positive Sub Line Number");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.sub_line_no", "Sub Line Number is a Numeric Field");
					found = true;
				}
			}
		}
		
		if(!bean.getTonnage_deck().equals("")){
			if(bean.getTonnage_deck() != null || bean.getTonnage_deck().length() != 0){
				try{
					Integer tonnageDeck = Integer.parseInt(bean.getTonnage_deck().toString());
					if(tonnageDeck < 0)
					{
						addFieldError("bean.tonnage_deck", "Please Enter a positive Tonnage Deck");
						found = true;
					}
				}catch(Exception ex)
				{
					addFieldError("bean.tonnage_deck", "Tonnage Deck is a Numeric Field");
					found = true;
				}
			}
		}
	
		if (found)
		{	
			try {
				
				String gridIds[]={"DETAIL_GRID"};
				String ebeanClassName[]={CargoChargeAssesmentDetailEBean.class.getName()};
				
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
	
	//Look Up Starts
	
	/*********************************************************************
	*
	* Method Name:			lookUpVCN
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpVCN(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVCN(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoChargeAssesmentEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgencyTypeQualifier
	* Date of Creation:		24-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAgencyTypeQualifier(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgencyTypeQualifier(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PartyFunctionCodeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgency
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAgency(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpAgency(null);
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
	* Method Name:			lookUpBillPartyCode
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpBillPartyCode(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpBillPartyCode(null);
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
	* Method Name:			lookUpCargoType
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargoType(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOM1
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOM1(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOM1(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOM2
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOM2(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOM2(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOMVol
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOMVol(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOMVol(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpUOMDem
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOMDem(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOMDem(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpTypeOfPackage
	* Date of Creation:		25-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpTypeOfPackage(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpTypeOfPackage(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, PCSPackageTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpService
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpService(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpService(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ServiceTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpSubService
	* Date of Creation:		08-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpSubService(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpSubService(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ServiceEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookupZone
	* Date of Creation:		27-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	// Zone_id LOV has been added by PROSENJIT on 27.08.2012, as instructed by Subhabrata da.
	public String lookupZone(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateZoneLookup(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ZoneEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	// End of LOV Addition by PROSENJIT.
	//Look Up Ends
	
	//XML Upload starts
		/*********************************************************************
		*
		* Method Name:			upload
		* Date of Creation:		05-JUNE-2012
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
			ControllerUtil.setPageName(request, "Port Operation.Application.Cargo Charge Assesment.Upload");
			return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
		}	
		
		/*********************************************************************
		*
		* Method Name:			uploadSave
		* Date of Creation:		05-JUNE-2012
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
				bean = ((CargoChargeAssesmentAction) actn).getBean();
			}
			ControllerUtil.setAuditInfo(request, bean);
			
			//Zone_id added on 23.02.2013 by Prosenjit.
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);		 
			 String agentCd = sesInfo.getUserInfo().getAgent_cd();
			 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();		 
			 bean.setZone_id(zoneID);
			 
			 
			Object ret = objLocalRemote.upload(bean);
			
			if (((String[])ret)[0].equals("success")) {
				
				//Procedure Call
				Object ret1 = procCall();
				if (((String[])ret1)[0].equals("success")) {
					System.out.println("****procedure called successfully****");
					/// Message modified by PROSENJIT on 24.08.2012, as discussed by Subhabrata da.
					ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully");
				}else {
					ControllerUtil.setPageErrorMessage(request, "Error: "+ ((Object[]) ret1)[1]);
					ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
					return "upload";
				}
				//Procedure Call
				
				
				/// End.
			} else {
				ControllerUtil.setPageErrorMessage(request, "Error: "+ ((Object[]) ret)[1]);
				ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
				return "upload";
			}
			
			((CargoChargeAssesmentAction) actn).setBean(null);
			return show(request,response,actn);
			//return ControllerUtil.multiEntrySetForward(request, "add");
		}
		
		
		/*********************************************************************
		*
		* Method Name:			procCall
		* Date of Creation:		07-JUNE-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				Procedure Call To Insert data from ST to LT table.
		*
		********************************************************************/
		
		public Object procCall() {
			// TODO Auto-generated method stub
			try {
				
				try {
					Connection conn = ModelUtil.getDSConnection();
					CallableStatement cs = null;
					cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('REQCOC')}");
					cs.execute();
					conn.close();
					
						
					return new String[] { "success",""};
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					
					return new String[] { "err", e.getMessage() };
				}
			} catch (IllegalStateException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			} catch (SecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
		}// End of Method.
	//XML Upload ends
	
	/** method modified on 15.01.2013 by Prosenjit,as instructed by Subhabrata da. **/
	public void openDofD(HttpServletRequest request,
	            HttpServletResponse response, Object actn) throws Exception 
	{   
	   Object headerBean = ((CargoChargeAssesmentAction) actn).getBean(); 
	   String s = bean.getStatus_flag();
	   if(s==null||s.equalsIgnoreCase("S")){
		   bean.setStatus_flag("S");
	   }
//	   if(bean.getStatus_flag().equals("S"))
//			this.enableApprovalMode(request);
//		else
//			ControllerUtil.enableViewMode(request);
	   
	   request.getSession().setAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN", headerBean);
	   
	   String lpk = request.getParameter("lpk");
	   String pk = request.getParameter("pk");
	   response.sendRedirect("CargoChargeAssesmentDODAction?task=openDofD&lpk="+lpk+"&pk="+pk+"&status="+bean.getStatus_flag());
	}
	
	
	//Getter and Setter Methods
	public ICargoChargeAssesmentSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ICargoChargeAssesmentSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public CargoChargeAssesmentEBean getBean() {
		return bean;
	}

	public void setBean(CargoChargeAssesmentEBean bean) {
		this.bean = bean;
	}

	public CargoChargeAssesmentDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(CargoChargeAssesmentDetailEBean detailBean) {
		this.detailBean = detailBean;
	}

	public ArrayList<CntCombo> getApplTypeFlagDesc() {
		return applTypeFlagDesc;
	}

	public void setApplTypeFlagDesc(ArrayList<CntCombo> applTypeFlagDesc) {
		this.applTypeFlagDesc = applTypeFlagDesc;
	}

	public ArrayList<CntCombo> getServiceCategoryDesc() {
		return serviceCategoryDesc;
	}

	public void setServiceCategoryDesc(ArrayList<CntCombo> serviceCategoryDesc) {
		this.serviceCategoryDesc = serviceCategoryDesc;
	}

	public ArrayList<CntCombo> getCargoTradeDesc() {
		return cargoTradeDesc;
	}

	public void setCargoTradeDesc(ArrayList<CntCombo> cargoTradeDesc) {
		this.cargoTradeDesc = cargoTradeDesc;
	}

	public ArrayList<CntCombo> getTdsToDeductedDesc() {
		return tdsToDeductedDesc;
	}

	public void setTdsToDeductedDesc(ArrayList<CntCombo> tdsToDeductedDesc) {
		this.tdsToDeductedDesc = tdsToDeductedDesc;
	}

	public ArrayList<CntCombo> getStampdutyRecoveryDesc() {
		return stampdutyRecoveryDesc;
	}

	public void setStampdutyRecoveryDesc(ArrayList<CntCombo> stampdutyRecoveryDesc) {
		this.stampdutyRecoveryDesc = stampdutyRecoveryDesc;
	}

	public ArrayList<CntCombo> getOctroiDesc() {
		return octroiDesc;
	}

	public void setOctroiDesc(ArrayList<CntCombo> octroiDesc) {
		this.octroiDesc = octroiDesc;
	}

	public ArrayList<CntCombo> getPaymentModeDesc() {
		return paymentModeDesc;
	}

	public void setPaymentModeDesc(ArrayList<CntCombo> paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}

	public ArrayList<CntCombo> getHandlingTypeDesc() {
		return handlingTypeDesc;
	}

	public void setHandlingTypeDesc(ArrayList<CntCombo> handlingTypeDesc) {
		this.handlingTypeDesc = handlingTypeDesc;
	}

	public ArrayList<CntCombo> getDisposalModeDesc() {
		return disposalModeDesc;
	}

	public void setDisposalModeDesc(ArrayList<CntCombo> disposalModeDesc) {
		this.disposalModeDesc = disposalModeDesc;
	}

	public ArrayList<CntCombo> getIsCharitableDesc() {
		return isCharitableDesc;
	}

	public void setIsCharitableDesc(ArrayList<CntCombo> isCharitableDesc) {
		this.isCharitableDesc = isCharitableDesc;
	}

	public ArrayList<CntCombo> getDestinationDesc() {
		return destinationDesc;
	}

	public void setDestinationDesc(ArrayList<CntCombo> destinationDesc) {
		this.destinationDesc = destinationDesc;
	}

	public ArrayList<CntCombo> getModeOfOperationDesc() {
		return modeOfOperationDesc;
	}

	public void setModeOfOperationDesc(ArrayList<CntCombo> modeOfOperationDesc) {
		this.modeOfOperationDesc = modeOfOperationDesc;
	}

	public ArrayList<CntCombo> getBackToTownDesc() {
		return backToTownDesc;
	}

	public void setBackToTownDesc(ArrayList<CntCombo> backToTownDesc) {
		this.backToTownDesc = backToTownDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	
	//Getter and Setter Methods
}
