package controller.portOperation.application.bermanApplicationApproval;


import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.portOperation.application.bermanApplication.AccidentDetailsDtlEBean;
import model.portOperation.application.bermanApplication.BermanApplicationDODEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.portOperation.application.bermanApplication.BerthDetailsDtlEBean;
import model.portOperation.application.bermanApplication.CargoSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.ConsigneeDetailsDtlEBean;
import model.portOperation.application.bermanApplication.ContainerSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.GrabDetailsDtlEBean;
import model.portOperation.application.bermanApplication.VesselRouteDetailsDtlEBean;
import model.portOperation.application.bermanApplicationApproval.IBermanApplicationApprovalSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class BermanApplicationApprovalAction extends CommonActionHandler {
	
	private static final long serialVersionUID = 1L;

	private static final String ADD_PAGE_NAME = "Vessel.Transaction.Berman Application Approval.Add";
	private static final String EDIT_PAGE_NAME = "Vessel.Transaction.Berman Application Approval.Edit";
	private static final String SHOW_PAGE_NAME = "Vessel.Transaction.Berman Application Approval.Show";
	private static final String APPROVAL_PAGE_NAME = "Vessel.Transaction.Berman Application Approval";
	private static final String VIEW_PAGE_NAME = "Vessel.Transaction.Berman Application Approval.View";
	

	IBermanApplicationApprovalSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> delFlagDesc;
	private ArrayList<CntCombo> statusFlagDesc;

	private ArrayList<CntCombo> anchorageBerthDesc;
	private ArrayList<CntCombo> ispsLevelDesc;
	private ArrayList<CntCombo> previousPortIspsLevelDesc;
	private ArrayList<CntCombo> typeOfPropellerDesc;
	private ArrayList<CntCombo> hazardousCargoOnBoardDesc;
	private ArrayList<CntCombo> sludgeDisposalDesc;
	private ArrayList<CntCombo> comingFromYellowFeverAreaDesc;
	private ArrayList<CntCombo> stowawayOnBoardDesc;
	private ArrayList<CntCombo> exportCargoReadyDesc;
	private ArrayList<CntCombo> doubleBankingRequiredDesc;
	private ArrayList<CntCombo> lighterageOperationRequiredDesc;
	private ArrayList<CntCombo> floatingCraneRequiredDesc;
	private ArrayList<CntCombo> shoreCraneRequiredDesc;
	private ArrayList<CntCombo> freshWaterRequiredDesc;
	private ArrayList<CntCombo> gasFreeCertAttachedDesc;
	private ArrayList<CntCombo> portChargesAfterSailingDesc;
	private ArrayList<CntCombo> radarOperationalDesc;
	private ArrayList<CntCombo> aisOperationalDesc;
	private ArrayList<CntCombo> gyroOperationalDesc;
	private ArrayList<CntCombo> combinationLaddarDesc;
	private ArrayList<CntCombo> anchorSeaworthyDesc;
	private ArrayList<CntCombo> healthClearanceDesc;
	private ArrayList<CntCombo> vesselMetWithAccDesc;
	private ArrayList<CntCombo> impExpTrnsFlgDesc;

	public IBermanApplicationApprovalSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IBermanApplicationApprovalSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	private BermanApplicationHdrEBean bean;

	public ArrayList<CntCombo> getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(ArrayList<CntCombo> delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public BermanApplicationHdrEBean getBean() {
		return bean;
	}

	public void setBean(BermanApplicationHdrEBean bean) {
		this.bean = bean;
	}

	// Default Constructor
	public BermanApplicationApprovalAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	 * 
	 * Method Name: populateDropDown Date of Creation: 27-APR-2012 Author Name:
	 * Ranjan Ghosh Inputs Params: N/A Outputs: java.lang.String Purpose:
	 * Populates the drop down list
	 * 
	 ********************************************************************/

	public String populateDropDown() {
		
		delFlagDesc = new ArrayList<CntCombo>();

		delFlagDesc.add(new CntCombo("N", "Yes"));
		delFlagDesc.add(new CntCombo("Y", "No"));

		anchorageBerthDesc = new ArrayList<CntCombo>();
		
		anchorageBerthDesc.add(new CntCombo("A", "Anchorage"));
		anchorageBerthDesc.add(new CntCombo("B", "Berth"));
		
		ispsLevelDesc = new ArrayList<CntCombo>();
		
		ispsLevelDesc.add(new CntCombo("1", "1"));
		ispsLevelDesc.add(new CntCombo("2", "2"));
		ispsLevelDesc.add(new CntCombo("3", "3"));
		
		previousPortIspsLevelDesc = new ArrayList<CntCombo>();
		
		previousPortIspsLevelDesc.add(new CntCombo("1", "1"));
		previousPortIspsLevelDesc.add(new CntCombo("2", "2"));
		previousPortIspsLevelDesc.add(new CntCombo("3", "3"));
		
		typeOfPropellerDesc = new ArrayList<CntCombo>();
		
		typeOfPropellerDesc.add(new CntCombo("V", "VRP"));
		typeOfPropellerDesc.add(new CntCombo("F", "Fixed"));
		
		hazardousCargoOnBoardDesc = new ArrayList<CntCombo>();
		
		hazardousCargoOnBoardDesc.add(new CntCombo("Y", "Yes"));
		hazardousCargoOnBoardDesc.add(new CntCombo("N", "No"));
		
		sludgeDisposalDesc = new ArrayList<CntCombo>();
		
		sludgeDisposalDesc.add(new CntCombo("Y", "Yes"));
		sludgeDisposalDesc.add(new CntCombo("N", "No"));
		
		comingFromYellowFeverAreaDesc = new ArrayList<CntCombo>();
		
		comingFromYellowFeverAreaDesc.add(new CntCombo("Y", "Yes"));
		comingFromYellowFeverAreaDesc.add(new CntCombo("N", "No"));
		
		stowawayOnBoardDesc = new ArrayList<CntCombo>();
		
		stowawayOnBoardDesc.add(new CntCombo("Y", "Yes"));
		stowawayOnBoardDesc.add(new CntCombo("N", "No"));

		exportCargoReadyDesc = new ArrayList<CntCombo>();
		
		exportCargoReadyDesc.add(new CntCombo("Y", "Yes"));
		exportCargoReadyDesc.add(new CntCombo("N", "No"));
		
		doubleBankingRequiredDesc = new ArrayList<CntCombo>();
		
		doubleBankingRequiredDesc.add(new CntCombo("Y", "Yes"));
		doubleBankingRequiredDesc.add(new CntCombo("N", "No"));
		
		lighterageOperationRequiredDesc = new ArrayList<CntCombo>();
		
		lighterageOperationRequiredDesc.add(new CntCombo("Y", "Yes"));
		lighterageOperationRequiredDesc.add(new CntCombo("N", "No"));
		
		floatingCraneRequiredDesc = new ArrayList<CntCombo>();
		
		floatingCraneRequiredDesc.add(new CntCombo("Y", "Yes"));
		floatingCraneRequiredDesc.add(new CntCombo("N", "No"));
		
		shoreCraneRequiredDesc = new ArrayList<CntCombo>();
		
		shoreCraneRequiredDesc.add(new CntCombo("Y", "Yes"));
		shoreCraneRequiredDesc.add(new CntCombo("N", "No"));
		
		freshWaterRequiredDesc = new ArrayList<CntCombo>();
		
		freshWaterRequiredDesc.add(new CntCombo("Y", "Yes"));
		freshWaterRequiredDesc.add(new CntCombo("N", "No"));
		
		gasFreeCertAttachedDesc = new ArrayList<CntCombo>();
		
		gasFreeCertAttachedDesc.add(new CntCombo("Y", "Yes"));
		gasFreeCertAttachedDesc.add(new CntCombo("N", "No"));
		
		portChargesAfterSailingDesc = new ArrayList<CntCombo>();
		
		portChargesAfterSailingDesc.add(new CntCombo("Y", "Yes"));
		portChargesAfterSailingDesc.add(new CntCombo("N", "No"));
		
		radarOperationalDesc = new ArrayList<CntCombo>();
		
		radarOperationalDesc.add(new CntCombo("Y", "Yes"));
		radarOperationalDesc.add(new CntCombo("N", "No"));
		
		aisOperationalDesc = new ArrayList<CntCombo>();
		
		aisOperationalDesc.add(new CntCombo("Y", "Yes"));
		aisOperationalDesc.add(new CntCombo("N", "No"));
		
		gyroOperationalDesc = new ArrayList<CntCombo>();
		
		gyroOperationalDesc.add(new CntCombo("Y", "Yes"));
		gyroOperationalDesc.add(new CntCombo("N", "No"));
		
		combinationLaddarDesc = new ArrayList<CntCombo>();
		
		combinationLaddarDesc.add(new CntCombo("Y", "Yes"));
		combinationLaddarDesc.add(new CntCombo("N", "No"));
		
		anchorSeaworthyDesc = new ArrayList<CntCombo>();
		
		anchorSeaworthyDesc.add(new CntCombo("Y", "Yes"));
		anchorSeaworthyDesc.add(new CntCombo("N", "No"));
		
		healthClearanceDesc = new ArrayList<CntCombo>();
		
		healthClearanceDesc.add(new CntCombo("Y", "Yes"));
		healthClearanceDesc.add(new CntCombo("N", "No"));
		
		vesselMetWithAccDesc = new ArrayList<CntCombo>();
		
		vesselMetWithAccDesc.add(new CntCombo("Y", "Yes"));
		vesselMetWithAccDesc.add(new CntCombo("N", "No"));
		
		impExpTrnsFlgDesc = new ArrayList<CntCombo>();
		
		impExpTrnsFlgDesc.add(new CntCombo("I", "Import"));
		impExpTrnsFlgDesc.add(new CntCombo("E", "Export"));
		impExpTrnsFlgDesc.add(new CntCombo("T", "Transshipment"));
		impExpTrnsFlgDesc.add(new CntCombo("S", "Same Bottom"));
		
/////////////////////////////////// For Approval /////////////////////////////////// 
		
		statusFlagDesc = new ArrayList<CntCombo>();
		
//		statusFlagDesc.add(new CntCombo("", "Select"));
		statusFlagDesc.add(new CntCombo("A", "Approve"));
		statusFlagDesc.add(new CntCombo("N", "Reject"));
		
		
/////////////////////////////////// For Approval /////////////////////////////////// 		
		
		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: getSBean Date of Creation: 27-APR-2012 Author Name: Ranjan
	 * Ghosh Inputs Params: N/A Outputs:
	 * model.master.pcscargotype.ICargoTypeSBeanGeneric Purpose: To get the
	 * instance of the session bean
	 * 
	 ********************************************************************/

	private IBermanApplicationApprovalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil
					.getGenericSessionBean("BermanApplicationApprovalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBermanApplicationApprovalSBeanGeneric) obj;
	}

	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 27-APR-2012 Author Name: Ranjan Ghosh
	 * Inputs Params: javax.servlet.http.HttpServletRequest,javax.servlet.http.
	 * HttpServletResponse,Object Outputs: java.lang.String Purpose: Show
	 * records in show page
	 * 
	 ********************************************************************/

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	/*********************************************************************
	 * 
	 * Method Name: add Date of Creation: 27-APR-2012 Author Name: Ranjan Ghosh
	 * Inputs Params: javax.servlet.http.HttpServletRequest,javax.servlet.http.
	 * HttpServletResponse,Object Outputs: java.lang.String Purpose: To display
	 * the add page.
	 * 
	 ********************************************************************/

	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		// showForAdd(request, response);
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return "add";
	}

	/*********************************************************************
	 * 
	 * Method Name: addSave Date of Creation: 25-APR-2012 Author Name: Ranjan
	 * Ghosh Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax.servlet.http
	 * .HttpServletResponse,Object Outputs: Object Purpose: To add a record in
	 * DataBase.
	 * 
	 ********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((BermanApplicationApprovalAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);

		ArrayList berthList = ControllerUtil.multiEntryCollectAll("BERTH_GRID",
				request);// M.E. ************************
		ArrayList grabList = ControllerUtil.multiEntryCollectAll("GRAB_GRID",
				request);// M.E. ************************
		ArrayList consigneeList = ControllerUtil.multiEntryCollectAll(
				"CONSIGNEE_GRID", request);// M.E. ************************
		ArrayList accidentList = ControllerUtil.multiEntryCollectAll(
				"ACCIDENT_GRID", request);// M.E. ************************
		ArrayList vesselList = ControllerUtil.multiEntryCollectAll(
				"VESSEL_GRID", request);// M.E. ************************
		ArrayList cargoSummeryList = ControllerUtil.multiEntryCollectAll(
				"CARGOSUMMERY_GRID", request);// M.E. ************************
		ArrayList containerSummeryList = ControllerUtil.multiEntryCollectAll(
				"CONTAINERSUMMERY_GRID", request);// M.E.

		bean.setBerthDetails(berthList);// M.E. ************************
		bean.setGrabDetails(grabList);// M.E. ************************
		bean.setConsigneeDetails(consigneeList);// M.E. ************************
		bean.setAccidentDetails(accidentList);// M.E. ************************
		bean.setVesselRouteDetails(vesselList);// M.E. ************************
		bean.setCargoSummeryDetails(cargoSummeryList);// M.E.
														// ************************
		bean.setContainerSummeryDetails(containerSummeryList);// M.E.

		Object ret = objLocalRemote.add(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil
					.setPageSuccessMessage(request, "Added Successfully "+((String[])ret)[1]);
			try {

				String gridIds[] = { "BERTH_GRID", "GRAB_GRID",
						"CONSIGNEE_GRID", "ACCIDENT_GRID", "VESSEL_GRID",
						"CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
				String ebeanClassName[] = {
						BerthDetailsDtlEBean.class.getName(),
						GrabDetailsDtlEBean.class.getName(),
						ConsigneeDetailsDtlEBean.class.getName(),
						AccidentDetailsDtlEBean.class.getName(),
						VesselRouteDetailsDtlEBean.class.getName(),
						CargoSummeryDetailsDtlEBean.class.getName(),
						ContainerSummeryDetailsDtlEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((BermanApplicationApprovalAction) actn).setBean(null);
		return "add"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 27-APR-2012 Author Name: Ranjan Ghosh
	 * Inputs Params: javax.servlet.http.HttpServletRequest,javax.servlet.http.
	 * HttpServletResponse,Object Outputs: java.lang.String Purpose: To display
	 * the edit page.
	 * 
	 ********************************************************************/

	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPK = (String) request.getParameter("pk");

		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
		}
		BermanApplicationHdrEBean ret = (BermanApplicationHdrEBean) objLocalRemote.getByPK(pkValArry);

		if (actn != null)
			((BermanApplicationApprovalAction) actn).setBean(ret);

		ControllerUtil.multiEntryClean(request);

		// Berth Tab
		ArrayList berth = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(
				ret.getBerthDetails().toArray(),
				BerthDetailsDtlEBean.class.getName());
		ret.setBerthDetails(null);

		// Grab Tab
		ArrayList grab = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(
				ret.getGrabDetails().toArray(),
				GrabDetailsDtlEBean.class.getName());
		ret.setGrabDetails(null);

		// Accident Tab
		ArrayList accident = (ArrayList) ModelUtil
				.getArrayListFromPersistanceBag(ret.getAccidentDetails()
						.toArray(), AccidentDetailsDtlEBean.class.getName());
		ret.setAccidentDetails(null);

		// VesselRoute Tab
		ArrayList vessel = (ArrayList) ModelUtil
				.getArrayListFromPersistanceBag(ret.getVesselRouteDetails()
						.toArray(), VesselRouteDetailsDtlEBean.class.getName());
		ret.setVesselRouteDetails(null);

		// Consignee Tab
		ArrayList consignee = (ArrayList) ModelUtil
				.getArrayListFromPersistanceBag(ret.getConsigneeDetails()
						.toArray(), ConsigneeDetailsDtlEBean.class.getName());
		ret.setConsigneeDetails(null);

		// CargoSummery Tab
		ArrayList cargoSummery = (ArrayList) ModelUtil
				.getArrayListFromPersistanceBag(ret.getCargoSummeryDetails()
						.toArray(), CargoSummeryDetailsDtlEBean.class.getName());
		ret.setCargoSummeryDetails(null);

		// ContainerSummer Tab
		ArrayList containerSummery = (ArrayList) ModelUtil
				.getArrayListFromPersistanceBag(ret
						.getContainerSummeryDetails().toArray(),
						ContainerSummeryDetailsDtlEBean.class.getName());
		ret.setContainerSummeryDetails(null);

		// Cargo DOD Tab
		if (cargoSummery != null) {
			for (int i = 0; i < cargoSummery.size(); i++) {
				CargoSummeryDetailsDtlEBean carg = (CargoSummeryDetailsDtlEBean) cargoSummery
						.get(i);
				ArrayList cargoDODList = (ArrayList) ModelUtil
						.getArrayListFromPersistanceBag(carg.getCargoDOD()
								.toArray(), BermanApplicationDODEBean.class
								.getName());
				carg.setCargoDOD(cargoDODList);
			}
		}

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, "BERTH_GRID", berth,
					BerthDetailsDtlEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "GRAB_GRID", grab,
					GrabDetailsDtlEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "CONSIGNEE_GRID",
					consignee, ConsigneeDetailsDtlEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "ACCIDENT_GRID",
					accident, AccidentDetailsDtlEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "VESSEL_GRID", vessel,
					VesselRouteDetailsDtlEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "CARGOSUMMERY_GRID",
					cargoSummery, CargoSummeryDetailsDtlEBean.class.getName());
			ControllerUtil.setShowPageGridData(request,
					"CONTAINERSUMMERY_GRID", containerSummery,
					ContainerSummeryDetailsDtlEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("BERTH_GRID", request, berth, actn);
		ControllerUtil.multiEntryArrangeAll("GRAB_GRID", request, grab, actn);
		ControllerUtil.multiEntryArrangeAll("CONSIGNEE_GRID", request,
				consignee, actn);
		ControllerUtil.multiEntryArrangeAll("ACCIDENT_GRID", request, accident,
				actn);
		ControllerUtil.multiEntryArrangeAll("VESSEL_GRID", request, vessel,
				actn);
		ControllerUtil.multiEntryArrangeAll("CARGOSUMMERY_GRID", request,
				cargoSummery, actn);
		ControllerUtil.multiEntryArrangeAll("CONTAINERSUMMERY_GRID", request,
				containerSummery, actn);
		
//		 if(ret.getStatus_flag().equals("S"))
//		 {
//		 ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//		 ControllerUtil.enableViewMode(request);
//		 }
//
//		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//////////////////////////// For Approval ////////////////////////////		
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
////////////////////////////For Approval ////////////////////////////		
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
		

	/*********************************************************************
	 * 
	 * Method Name: editSave Date of Creation: 25-APR-2012 Author Name: Ranjan
	 * Ghosh Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax.servlet.http
	 * .HttpServletResponse,Object Outputs: Object Purpose: To edit a record in
	 * DataBase.
	 * 
	 ********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((BermanApplicationApprovalAction) actn).getBean();
		}

		String[] pk = { bean.getBerman_document_number(),
				bean.getBerman_ammendment_number() };
		BermanApplicationHdrEBean oldBean = (BermanApplicationHdrEBean) objLocalRemote
				.getByPK(pk);

		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		oldBean.setStatus_flag(bean.getStatus_flag());
		oldBean.setRejection_reason(bean.getRejection_reason());
		oldBean.setCreated_by(bean.getCreated_by());
		oldBean.setCreated_on(bean.getCreated_on());
		oldBean.setModified_by(bean.getModified_by());
		oldBean.setModified_on(bean.getModified_on());

		Object ret = objLocalRemote.edit(oldBean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}

		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);

		return show(request, response, actn);
	}

	/*********************************************************************
	 * 
	 * Method Name: delete Date of Creation: 30-APR-2012 Author Name: Ranjan
	 * Ghosh Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax.servlet.http
	 * .HttpServletResponse Outputs: java.lang.String Purpose: delete specified
	 * partyFunctionCode
	 * 
	 ********************************************************************/
	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		if (pkValArry.length > 0) {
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
		if (ret == null) {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);

		}

		return show(request,response,actn);

	}

	/*********************************************************************
	 * 
	 * Method Name: execute Date of Creation: 27-APR-2012 Author Name: Ranjan
	 * Ghosh Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax.servlet.http
	 * .HttpServletResponse Outputs: java.lang.String Purpose: executes when no
	 * task is specified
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
	 * Method Name: showForAdd Date of Creation: 27-APR-2012 Author Name: Ranjan
	 * Ghosh Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax.servlet.http
	 * .HttpServletResponse,Object Outputs: java.lang.String Purpose: Show
	 * records in add page in this session by this User
	 * 
	 ********************************************************************/
	/*
	 * private String showForAdd(HttpServletRequest request, HttpServletResponse
	 * response) throws Exception {
	 * 
	 * SessionInfo sesInfo = ControllerUtil.getSessionInfo(request); Object[]
	 * user = { sesInfo.getUserInfo().getId(), // Hard Code Start "A0001", //
	 * Hard Code Start
	 * 
	 * sesInfo.getUserInfo().getLastLoginDate() };
	 * 
	 * @SuppressWarnings("rawtypes") ArrayList ret = (ArrayList)
	 * objLocalRemote.showForAdd(user);
	 * 
	 * if (ret != null) ControllerUtil.setShowPageGridData(request, null, ret,
	 * BermanApplicationHdrEBean.class.getName());
	 * 
	 * return "add"; // Forward name }
	 */

	/*********************************************************************
	 * 
	 * Method Name: formValidate Date of Creation: 27-APR-2012 Author Name:
	 * Ranjan Ghosh Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax.servlet
	 * .http.HttpServletResponse,Object Outputs: Object Purpose: To validate the
	 * input forms
	 * 
	 ********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		String vTask = (String) request.getParameter("task");

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			return validateAddEdit(request, response, actn, "edit");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickAddBerth")) {
			return validateBerth(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickEditBerth")) {
			return validateBerth(request, response, actn, "edit");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickAddGrab")) {
			return validateGrab(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickEditGrab")) {
			return validateGrab(request, response, actn, "edit");
		}
		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickAddConsignee")) {
			return validateConsignee(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickEditConsignee")) {
			return validateConsignee(request, response, actn, "edit");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickAddAccident")) {
			return validateAccident(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickEditAccident")) {
			return validateAccident(request, response, actn, "edit");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickAddVesselRoute")) {
			return validateVesselRoute(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickEditVesselRoute")) {
			return validateVesselRoute(request, response, actn, "edit");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickAddCargoSummery")) {
			return validateCargoSummery(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickEditCargoSummery")) {
			return validateCargoSummery(request, response, actn, "edit");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickAddContainerSummery")) {
			return validateContainerSummery(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("okClickEditContainerSummery")) {
			return validateContainerSummery(request, response, actn, "edit");
		}
		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: validateAddEdit Date of Creation: 27-APR-2012 Author Name:
	 * Ranjan Ghosh Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax.servlet
	 * .http.HttpServletResponse,Object,String Outputs: Object Purpose: Validate
	 * the Add/Edit Page of Country.
	 * 
	 ********************************************************************/

	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false,nan;

		if (actn != null) {
			bean = ((BermanApplicationApprovalAction) actn).getBean();
		}

		if (bean.getStatus_flag() == null || bean.getStatus_flag().equals("") || bean.getStatus_flag().length() <= 0) 
		{
			addFieldError("bean.status_flag","Status Flag is required"); 
			found = true;
		}
		if(bean.getStatus_flag().equals("N"))
		{
			if(bean.getRejection_reason().length() < 1){
				addFieldError("bean.rejection_reason","Rejection Reason is required");
				found = true;
			}
		}
		
		ControllerUtil.setPageName(request, APPROVAL_PAGE_NAME);
		if (found) {
//			if(pageName.equals("add"))
//			{
//				ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
//			}
//			else
//			{
//				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
//				this.enableApprovalMode(request);
//			}
			try {

				String gridIds[] = { "BERTH_GRID", "GRAB_GRID",
						"CONSIGNEE_GRID", "ACCIDENT_GRID", "VESSEL_GRID",
						"CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
				String ebeanClassName[] = {
						BerthDetailsDtlEBean.class.getName(),
						GrabDetailsDtlEBean.class.getName(),
						ConsigneeDetailsDtlEBean.class.getName(),
						AccidentDetailsDtlEBean.class.getName(),
						VesselRouteDetailsDtlEBean.class.getName(),
						CargoSummeryDetailsDtlEBean.class.getName(),
						ContainerSummeryDetailsDtlEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			return null;
		}
	}

	/* Getter Setters for the combo tabs start */

	public ArrayList<CntCombo> getAnchorageBerthDesc() {
		return anchorageBerthDesc;
	}

	public void setAnchorageBerthDesc(ArrayList<CntCombo> anchorageBerthDesc) {
		this.anchorageBerthDesc = anchorageBerthDesc;
	}

	public ArrayList<CntCombo> getIspsLevelDesc() {
		return ispsLevelDesc;
	}

	public void setIspsLevelDesc(ArrayList<CntCombo> ispsLevelDesc) {
		this.ispsLevelDesc = ispsLevelDesc;
	}

	public ArrayList<CntCombo> getPreviousPortIspsLevelDesc() {
		return previousPortIspsLevelDesc;
	}

	public void setPreviousPortIspsLevelDesc(
			ArrayList<CntCombo> previousPortIspsLevelDesc) {
		this.previousPortIspsLevelDesc = previousPortIspsLevelDesc;
	}

	public ArrayList<CntCombo> getTypeOfPropellerDesc() {
		return typeOfPropellerDesc;
	}

	public void setTypeOfPropellerDesc(ArrayList<CntCombo> typeOfPropellerDesc) {
		this.typeOfPropellerDesc = typeOfPropellerDesc;
	}

	public ArrayList<CntCombo> getHazardousCargoOnBoardDesc() {
		return hazardousCargoOnBoardDesc;
	}

	public void setHazardousCargoOnBoardDesc(
			ArrayList<CntCombo> hazardousCargoOnBoardDesc) {
		this.hazardousCargoOnBoardDesc = hazardousCargoOnBoardDesc;
	}

	public ArrayList<CntCombo> getSludgeDisposalDesc() {
		return sludgeDisposalDesc;
	}

	public void setSludgeDisposalDesc(ArrayList<CntCombo> sludgeDisposalDesc) {
		this.sludgeDisposalDesc = sludgeDisposalDesc;
	}

	public ArrayList<CntCombo> getComingFromYellowFeverAreaDesc() {
		return comingFromYellowFeverAreaDesc;
	}

	public void setComingFromYellowFeverAreaDesc(
			ArrayList<CntCombo> comingFromYellowFeverAreaDesc) {
		this.comingFromYellowFeverAreaDesc = comingFromYellowFeverAreaDesc;
	}

	public ArrayList<CntCombo> getStowawayOnBoardDesc() {
		return stowawayOnBoardDesc;
	}

	public void setStowawayOnBoardDesc(ArrayList<CntCombo> stowawayOnBoardDesc) {
		this.stowawayOnBoardDesc = stowawayOnBoardDesc;
	}

	public ArrayList<CntCombo> getExportCargoReadyDesc() {
		return exportCargoReadyDesc;
	}

	public void setExportCargoReadyDesc(ArrayList<CntCombo> exportCargoReadyDesc) {
		this.exportCargoReadyDesc = exportCargoReadyDesc;
	}

	public ArrayList<CntCombo> getDoubleBankingRequiredDesc() {
		return doubleBankingRequiredDesc;
	}

	public void setDoubleBankingRequiredDesc(
			ArrayList<CntCombo> doubleBankingRequiredDesc) {
		this.doubleBankingRequiredDesc = doubleBankingRequiredDesc;
	}

	public ArrayList<CntCombo> getLighterageOperationRequiredDesc() {
		return lighterageOperationRequiredDesc;
	}

	public void setLighterageOperationRequiredDesc(
			ArrayList<CntCombo> lighterageOperationRequiredDesc) {
		this.lighterageOperationRequiredDesc = lighterageOperationRequiredDesc;
	}

	public ArrayList<CntCombo> getFloatingCraneRequiredDesc() {
		return floatingCraneRequiredDesc;
	}

	public void setFloatingCraneRequiredDesc(
			ArrayList<CntCombo> floatingCraneRequiredDesc) {
		this.floatingCraneRequiredDesc = floatingCraneRequiredDesc;
	}

	public ArrayList<CntCombo> getShoreCraneRequiredDesc() {
		return shoreCraneRequiredDesc;
	}

	public void setShoreCraneRequiredDesc(
			ArrayList<CntCombo> shoreCraneRequiredDesc) {
		this.shoreCraneRequiredDesc = shoreCraneRequiredDesc;
	}

	public ArrayList<CntCombo> getFreshWaterRequiredDesc() {
		return freshWaterRequiredDesc;
	}

	public void setFreshWaterRequiredDesc(
			ArrayList<CntCombo> freshWaterRequiredDesc) {
		this.freshWaterRequiredDesc = freshWaterRequiredDesc;
	}

	public ArrayList<CntCombo> getGasFreeCertAttachedDesc() {
		return gasFreeCertAttachedDesc;
	}

	public void setGasFreeCertAttachedDesc(
			ArrayList<CntCombo> gasFreeCertAttachedDesc) {
		this.gasFreeCertAttachedDesc = gasFreeCertAttachedDesc;
	}

	public ArrayList<CntCombo> getPortChargesAfterSailingDesc() {
		return portChargesAfterSailingDesc;
	}

	public void setPortChargesAfterSailingDesc(
			ArrayList<CntCombo> portChargesAfterSailingDesc) {
		this.portChargesAfterSailingDesc = portChargesAfterSailingDesc;
	}

	public ArrayList<CntCombo> getRadarOperationalDesc() {
		return radarOperationalDesc;
	}

	public void setRadarOperationalDesc(ArrayList<CntCombo> radarOperationalDesc) {
		this.radarOperationalDesc = radarOperationalDesc;
	}

	public ArrayList<CntCombo> getAisOperationalDesc() {
		return aisOperationalDesc;
	}

	public void setAisOperationalDesc(ArrayList<CntCombo> aisOperationalDesc) {
		this.aisOperationalDesc = aisOperationalDesc;
	}

	public ArrayList<CntCombo> getGyroOperationalDesc() {
		return gyroOperationalDesc;
	}

	public void setGyroOperationalDesc(ArrayList<CntCombo> gyroOperationalDesc) {
		this.gyroOperationalDesc = gyroOperationalDesc;
	}

	public ArrayList<CntCombo> getCombinationLaddarDesc() {
		return combinationLaddarDesc;
	}

	public void setCombinationLaddarDesc(
			ArrayList<CntCombo> combinationLaddarDesc) {
		this.combinationLaddarDesc = combinationLaddarDesc;
	}

	public ArrayList<CntCombo> getAnchorSeaworthyDesc() {
		return anchorSeaworthyDesc;
	}

	public void setAnchorSeaworthyDesc(ArrayList<CntCombo> anchorSeaworthyDesc) {
		this.anchorSeaworthyDesc = anchorSeaworthyDesc;
	}

	public ArrayList<CntCombo> getHealthClearanceDesc() {
		return healthClearanceDesc;
	}

	public void setHealthClearanceDesc(ArrayList<CntCombo> healthClearanceDesc) {
		this.healthClearanceDesc = healthClearanceDesc;
	}

	public ArrayList<CntCombo> getVesselMetWithAccDesc() {
		return vesselMetWithAccDesc;
	}

	public void setVesselMetWithAccDesc(ArrayList<CntCombo> vesselMetWithAccDesc) {
		this.vesselMetWithAccDesc = vesselMetWithAccDesc;
	}

	public ArrayList<CntCombo> getImpExpTrnsFlgDesc() {
		return impExpTrnsFlgDesc;
	}

	public void setImpExpTrnsFlgDesc(ArrayList<CntCombo> impExpTrnsFlgDesc) {
		this.impExpTrnsFlgDesc = impExpTrnsFlgDesc;
	}

	public ArrayList<CntCombo> getStatusFlagDesc() {
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(ArrayList<CntCombo> statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}

	/* Getter Setters for the combo tabs end */


	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// BERTH DETAIL ENTRY START
	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	private BerthDetailsDtlEBean berthBean;

	public BerthDetailsDtlEBean getBerthBean() {
		return berthBean;
	}

	public void setBerthBean(BerthDetailsDtlEBean berthBean) {
		this.berthBean = berthBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickForBerth Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose:
	 * 
	 ********************************************************************/

	private String okClickForBerth(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		berthBean = ((BermanApplicationApprovalAction) actn).getBerthBean();

		String otherGrid[] = { "GRAB_GRID", "CONSIGNEE_GRID", "ACCIDENT_GRID",
				"VESSEL_GRID", "CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbean[] = { GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryAddEdit(actn, berthBean, "BERTH_GRID",
				request, BerthDetailsDtlEBean.class.getName(), null, otherGrid,
				otherEbean);// M.E.

		((BermanApplicationApprovalAction) actn).setBerthBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickAddBerth Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When OK button clicked on Add Page data populates in
	 * corresponding grid.
	 * 
	 ********************************************************************/

	public String okClickAddBerth(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForBerth(request, response, actn);
		return ret;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickEditBerth Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: OK button clicked on Conventional Edit Page
	 * 
	 ********************************************************************/

	public String okClickEditBerth(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request, "edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String ret = okClickForBerth(request, response, actn);
		return ret;

	}

	/*********************************************************************
	 * 
	 * Method Name: onGridClickBerth Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridClickBerth(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn,
				((BermanApplicationApprovalAction) actn).getBerthBean(), "BERTH_GRID",
				"bean", "berthBean", request);
		ControllerUtil.setActiveTag(request, "1");

		String otherGridIds[] = { "GRAB_GRID", "CONSIGNEE_GRID",
				"ACCIDENT_GRID", "VESSEL_GRID", "CARGOSUMMERY_GRID",
				"CONTAINERSUMMERY_GRID" };
		String otherEbeanClassName[] = { GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,
				otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}

		////////////////////////////For Approval ////////////////////////////		
		if(bean.getStatus_flag()!=null)
		{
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
		}
		////////////////////////////For Approval ////////////////////////////	
		return ControllerUtil.multiEntryGetForward(request);
}

	
	/*********************************************************************
	 * 
	 * Method Name: validateBerth Date of Creation: 09-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	private Object validateBerth(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false,nan;

		if (actn != null) {
			berthBean = ((BermanApplicationApprovalAction) actn).getBerthBean();
		}
		if (berthBean.getLocation_cd() == null || berthBean.getLocation_cd().equals("") || berthBean.getLocation_cd().length() <= 0) 
		{
			addFieldError("berthBean.location_cd","Specific Berth is required");
			found = true;
		}
		nan=false;
		if( berthBean.getSide().isEmpty() == false || berthBean.getSide().length() > 0)
		{
			/* Iff 'Side' is not an empty Field... */
			try
			{					
				Integer.parseInt(berthBean.getSide());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("berthBean.side","Specific Side should be numeric.");
				found = true;			
			}
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found) {
			try {

				String gridIds[] = { "BERTH_GRID", "GRAB_GRID",
						"CONSIGNEE_GRID", "ACCIDENT_GRID", "VESSEL_GRID",
						"CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
				String ebeanClassName[] = {
						BerthDetailsDtlEBean.class.getName(),
						GrabDetailsDtlEBean.class.getName(),
						ConsigneeDetailsDtlEBean.class.getName(),
						AccidentDetailsDtlEBean.class.getName(),
						VesselRouteDetailsDtlEBean.class.getName(),
						CargoSummeryDetailsDtlEBean.class.getName(),
						ContainerSummeryDetailsDtlEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			return null;
		}

	}

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// BERTH DETAIL ENTRY END
	// ////////////////////////////////////////////////////////////////////////////////////////////////////

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// GRAB DETAIL ENTRY START
	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	private GrabDetailsDtlEBean grabBean;

	public GrabDetailsDtlEBean getGrabBean() {
		return grabBean;
	}

	public void setGrabBean(GrabDetailsDtlEBean grabBean) {
		this.grabBean = grabBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickForAccident Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose:
	 * 
	 ********************************************************************/

	private String okClickForGrab(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		grabBean = ((BermanApplicationApprovalAction) actn).getGrabBean();

		String otherGrid[] = { "BERTH_GRID", "CONSIGNEE_GRID", "ACCIDENT_GRID",
				"VESSEL_GRID", "CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbean[] = { BerthDetailsDtlEBean.class.getName(),

		ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryAddEdit(actn, grabBean, "GRAB_GRID", request,
				GrabDetailsDtlEBean.class.getName(), null, otherGrid,
				otherEbean);// M.E.

		((BermanApplicationApprovalAction) actn).setGrabBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickAddGrab Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When OK button clicked on Add Page data populates in
	 * corresponding grid.
	 * 
	 ********************************************************************/

	public String okClickAddGrab(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForGrab(request, response, actn);
		return ret;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickEditGrab Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: OK button clicked on Conventional Edit Page
	 * 
	 ********************************************************************/

	public String okClickEditGrab(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request, "edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String ret = okClickForGrab(request, response, actn);
		return ret;

	}

	/*********************************************************************
	 * 
	 * Method Name: onGridClickGrab Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridClickGrab(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn,
				((BermanApplicationApprovalAction) actn).getGrabBean(), "GRAB_GRID",
				"bean", "grabBean", request);
		ControllerUtil.setActiveTag(request, "2");

		String otherGridIds[] = { "BERTH_GRID", "CONSIGNEE_GRID",
				"ACCIDENT_GRID", "VESSEL_GRID", "CARGOSUMMERY_GRID",
				"CONTAINERSUMMERY_GRID" };
		String otherEbeanClassName[] = { BerthDetailsDtlEBean.class.getName(),

		ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,
				otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
////////////////////////////For Approval ////////////////////////////		
if(bean.getStatus_flag()!=null)
{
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
}
////////////////////////////For Approval ////////////////////////////	

		return ControllerUtil.multiEntryGetForward(request);
	}

	
	/*********************************************************************
	 * 
	 * Method Name: validateBerth Date of Creation: 09-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	private Object validateGrab(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false,nan;

		if (actn != null) {
			grabBean = ((BermanApplicationApprovalAction) actn).getGrabBean();
		}
		if (grabBean.getGrab_capacity() == null || grabBean.getGrab_capacity().equals("") || grabBean.getGrab_capacity().length() <= 0) 
		{
			addFieldError("grabBean.grab_capacity","Grab Capacity is required");
			found = true;
		}
		nan=false;
		if( grabBean.getRecord_number().isEmpty() == false || grabBean.getRecord_number().length() > 0)
		{
			/* Iff 'Record_number' is not an empty Field... */
			try
			{					
				Integer.parseInt(grabBean.getRecord_number());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("grabBean.record_number","Record number should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( grabBean.getGrab_capacity().isEmpty() == false || grabBean.getGrab_capacity().length() > 0)
		{
			/* Iff 'Grab_capacity' is not an empty Field... */
			try
			{					
				Double.parseDouble(grabBean.getGrab_capacity());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("grabBean.grab_capacity","Grab capacity should be numeric.");
				found = true;			
			}
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		if (found) {
			try {

				String gridIds[] = { "BERTH_GRID", "GRAB_GRID",
						"CONSIGNEE_GRID", "ACCIDENT_GRID", "VESSEL_GRID",
						"CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
				String ebeanClassName[] = {
						BerthDetailsDtlEBean.class.getName(),
						GrabDetailsDtlEBean.class.getName(),
						ConsigneeDetailsDtlEBean.class.getName(),
						AccidentDetailsDtlEBean.class.getName(),
						VesselRouteDetailsDtlEBean.class.getName(),
						CargoSummeryDetailsDtlEBean.class.getName(),
						ContainerSummeryDetailsDtlEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "2");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			return null;
		}

	}

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// GRAB DETAIL ENTRY END
	// ////////////////////////////////////////////////////////////////////////////////////////////////////

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// CONSIGNEE DETAIL ENTRY START
	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	private ConsigneeDetailsDtlEBean consigneeBean;

	public ConsigneeDetailsDtlEBean getConsigneeBean() {
		return consigneeBean;
	}

	public void setConsigneeBean(ConsigneeDetailsDtlEBean consigneeBean) {
		this.consigneeBean = consigneeBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickForConsignee Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose:
	 * 
	 ********************************************************************/

	private String okClickForConsignee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		consigneeBean = ((BermanApplicationApprovalAction) actn).getConsigneeBean();

		String otherGrid[] = { "BERTH_GRID", "GRAB_GRID", "ACCIDENT_GRID",
				"VESSEL_GRID", "CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbean[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryAddEdit(actn, consigneeBean, "CONSIGNEE_GRID",
				request, ConsigneeDetailsDtlEBean.class.getName(), null,
				otherGrid, otherEbean);// M.E.

		((BermanApplicationApprovalAction) actn).setConsigneeBean(null);
		ControllerUtil.setActiveTag(request, "3");
		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickAddConsignee Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When OK button clicked on Add Page data populates in
	 * corresponding grid.
	 * 
	 ********************************************************************/

	public String okClickAddConsignee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForConsignee(request, response, actn);
		return ret;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickEditConsignee Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: OK button clicked on Conventional Edit Page
	 * 
	 ********************************************************************/

	public String okClickEditConsignee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request, "edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String ret = okClickForConsignee(request, response, actn);
		return ret;

	}

	/*********************************************************************
	 * 
	 * Method Name: onGridClickConsignee Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridClickConsignee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn,
				((BermanApplicationApprovalAction) actn).getConsigneeBean(),
				"CONSIGNEE_GRID", "bean", "consigneeBean", request);
		ControllerUtil.setActiveTag(request, "3");

		String otherGridIds[] = { "BERTH_GRID", "GRAB_GRID", "ACCIDENT_GRID",
				"VESSEL_GRID", "CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbeanClassName[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,
				otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
////////////////////////////For Approval ////////////////////////////		
if(bean.getStatus_flag()!=null)
{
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
}
////////////////////////////For Approval ////////////////////////////	
		return ControllerUtil.multiEntryGetForward(request);
	}

	
	/*********************************************************************
	 * 
	 * Method Name: validateConsignee Date of Creation: 09-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	private Object validateConsignee(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false,nan;

		if (actn != null) {
			consigneeBean = ((BermanApplicationApprovalAction) actn).getConsigneeBean();
		}
		if ((consigneeBean.getCha_code() == null || consigneeBean.getCha_code().equals("") || consigneeBean.getCha_code().length() <= 0)&&(consigneeBean.getIe_code() == null || consigneeBean.getIe_code().equals("") || consigneeBean.getIe_code().length() <= 0)) 
		{
			addFieldError("consigneeBean.cha_code","Either CHA or IE Code is required");
			found = true;
		}
		if (consigneeBean.getReceipt_no() == null || consigneeBean.getReceipt_no().equals("") || consigneeBean.getReceipt_no().length() <= 0) 
		{
			addFieldError("consigneeBean.receipt_no","Receipt No is required");
			found = true;
		}
		nan=false;
		if( consigneeBean.getAdv_charges_amt().isEmpty() == false || consigneeBean.getAdv_charges_amt().length() > 0)
		{
			/* Iff 'adv_charges_amt' is not an empty Field... */
			try
			{					
				Integer.parseInt(consigneeBean.getAdv_charges_amt());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("consigneeBean.adv_charges_amt","Adv charges amt should be numeric.");
				found = true;			
			}
		}

		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found) {
			try {

				String gridIds[] = { "BERTH_GRID", "GRAB_GRID",
						"CONSIGNEE_GRID", "ACCIDENT_GRID", "VESSEL_GRID",
						"CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
				String ebeanClassName[] = {
						BerthDetailsDtlEBean.class.getName(),
						GrabDetailsDtlEBean.class.getName(),
						ConsigneeDetailsDtlEBean.class.getName(),
						AccidentDetailsDtlEBean.class.getName(),
						VesselRouteDetailsDtlEBean.class.getName(),
						CargoSummeryDetailsDtlEBean.class.getName(),
						ContainerSummeryDetailsDtlEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "3");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			return null;
		}

	}

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// CONSIGNEE DETAIL ENTRY END
	// ////////////////////////////////////////////////////////////////////////////////////////////////////

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// ACCIDENT DETAIL ENTRY START
	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	private AccidentDetailsDtlEBean accBean;

	public AccidentDetailsDtlEBean getAccBean() {
		return accBean;
	}

	public void setAccBean(AccidentDetailsDtlEBean accBean) {
		this.accBean = accBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickForAccident Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose:
	 * 
	 ********************************************************************/

	private String okClickForAccident(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		accBean = ((BermanApplicationApprovalAction) actn).getAccBean();

		String otherGrid[] = { "BERTH_GRID", "GRAB_GRID", "CONSIGNEE_GRID",
				"VESSEL_GRID", "CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbean[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryAddEdit(actn, accBean, "ACCIDENT_GRID",
				request, AccidentDetailsDtlEBean.class.getName(), null,
				otherGrid, otherEbean);// M.E.

		((BermanApplicationApprovalAction) actn).setAccBean(null);
		ControllerUtil.setActiveTag(request, "4");
		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickAddAccident Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When OK button clicked on Add Page data populates in
	 * corresponding grid.
	 * 
	 ********************************************************************/

	public String okClickAddAccident(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForAccident(request, response, actn);
		return ret;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickEditAccident Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: OK button clicked on Conventional Edit Page
	 * 
	 ********************************************************************/

	public String okClickEditAccident(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request, "edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String ret = okClickForAccident(request, response, actn);
		return ret;

	}

	/*********************************************************************
	 * 
	 * Method Name: onGridClickAccident Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridClickAccident(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn,
				((BermanApplicationApprovalAction) actn).getAccBean(), "ACCIDENT_GRID",
				"bean", "accBean", request);
		ControllerUtil.setActiveTag(request, "4");

		String otherGridIds[] = { "BERTH_GRID", "GRAB_GRID", "CONSIGNEE_GRID",
				"VESSEL_GRID", "CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbeanClassName[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,
				otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
////////////////////////////For Approval ////////////////////////////		
if(bean.getStatus_flag()!=null)
{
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
}
////////////////////////////For Approval ////////////////////////////	
		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	 * 
	 * Method Name: validateAccident Date of Creation: 09-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	private Object validateAccident(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false,nan,emptyDateField , inValidDate;

		if (actn != null) {
			accBean = ((BermanApplicationApprovalAction) actn).getAccBean();
		}
		if (accBean.getDate_and_time_of_accident_s() == null || accBean.getDate_and_time_of_accident_s().equals("") || ((CharSequence) accBean.getDate_and_time_of_accident_s()).length() <= 0) 
		{
			addFieldError("accBean.date_and_time_of_accident_s","Date and time of accident is required"); 
			found = true;
		}
		if (accBean.getDetails_of_accident() == null || accBean.getDetails_of_accident().equals("") || accBean.getDetails_of_accident().length() <= 0) 
		{
			addFieldError("accBean.details_of_accident","Details of accident is required"); 
			found = true;
		}
		if (accBean.getParty_nm_res_for_wreckage_remo() == null || accBean.getParty_nm_res_for_wreckage_remo().equals("") || accBean.getParty_nm_res_for_wreckage_remo().length() <= 0) 
		{
			addFieldError("accBean.party_nm_res_for_wreckage_remo","Wreckage removal responsible party name is required"); 
			found = true;
		}
		if (accBean.getPort_code_vessel_last_inspect() == null || accBean.getPort_code_vessel_last_inspect().equals("") || accBean.getPort_code_vessel_last_inspect().length() <= 0) 
		{
			addFieldError("accBean.port_code_vessel_last_inspect","Vessel last inspected port is required"); 
			found = true;
		}
		nan=false;
		if( accBean.getRec_no().isEmpty() == false || accBean.getRec_no().length() > 0)
		{
			/* Iff 'Rec_no' is not an empty Field... */
			try
			{					
				Integer.parseInt(accBean.getRec_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("accBean.rec_no","Record Number should be numeric.");
				found = true;			
			}
		}
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Date and time of accident   <= Current Date */
		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		
		if(accBean.getDate_and_time_of_accident_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(accBean.getDate_and_time_of_accident().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Date and time of accident ' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("accBean.date_and_time_of_accident_s","Date and time of accident should be less than or equal to Current Date.");
			found = true;
		}
		/* Date and time of accident Validation Ends*/
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found) {
			try {

				String gridIds[] = { "BERTH_GRID", "GRAB_GRID",
						"CONSIGNEE_GRID", "ACCIDENT_GRID", "VESSEL_GRID",
						"CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
				String ebeanClassName[] = {
						BerthDetailsDtlEBean.class.getName(),
						GrabDetailsDtlEBean.class.getName(),
						ConsigneeDetailsDtlEBean.class.getName(),
						AccidentDetailsDtlEBean.class.getName(),
						VesselRouteDetailsDtlEBean.class.getName(),
						CargoSummeryDetailsDtlEBean.class.getName(),
						ContainerSummeryDetailsDtlEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "4");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			return null;
		}

	}

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// ACCIDENT DETAIL ENTRY END
	// ////////////////////////////////////////////////////////////////////////////////////////////////////

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// VESSELROUTE DETAIL ENTRY START
	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	private VesselRouteDetailsDtlEBean vesselBean;

	public VesselRouteDetailsDtlEBean getVesselBean() {
		return vesselBean;
	}

	public void setVesselBean(VesselRouteDetailsDtlEBean vesselBean) {
		this.vesselBean = vesselBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickForVesselRoute Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose:
	 * 
	 ********************************************************************/

	private String okClickForVesselRoute(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		vesselBean = ((BermanApplicationApprovalAction) actn).getVesselBean();

		String otherGrid[] = { "BERTH_GRID", "GRAB_GRID", "CONSIGNEE_GRID",
				"ACCIDENT_GRID", "CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbean[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),

				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryAddEdit(actn, vesselBean, "VESSEL_GRID",
				request, VesselRouteDetailsDtlEBean.class.getName(), null,
				otherGrid, otherEbean);// M.E.

		((BermanApplicationApprovalAction) actn).setVesselBean(null);
		ControllerUtil.setActiveTag(request, "5");
		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickAddVesselRoute Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When OK button clicked on Add Page data populates in
	 * corresponding grid.
	 * 
	 ********************************************************************/

	public String okClickAddVesselRoute(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForVesselRoute(request, response, actn);
		return ret;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickEditVesselRoute Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: OK button clicked on Conventional Edit Page
	 * 
	 ********************************************************************/

	public String okClickEditVesselRoute(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request, "edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String ret = okClickForVesselRoute(request, response, actn);
		return ret;

	}

	/*********************************************************************
	 * 
	 * Method Name: onGridClickVesselRoute Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridClickVesselRoute(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn,
				((BermanApplicationApprovalAction) actn).getVesselBean(),
				"VESSEL_GRID", "bean", "vesselBean", request);
		ControllerUtil.setActiveTag(request, "5");

		String otherGridIds[] = { "BERTH_GRID", "GRAB_GRID", "CONSIGNEE_GRID","ACCIDENT_GRID",
				 "CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbeanClassName[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),

				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,
				otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}

////////////////////////////For Approval ////////////////////////////		
if(bean.getStatus_flag()!=null)
{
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
}
////////////////////////////For Approval ////////////////////////////	
		return ControllerUtil.multiEntryGetForward(request);
	}

	
	/*********************************************************************
	 * 
	 * Method Name: validateVesselRoute Date of Creation: 09-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	private Object validateVesselRoute(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false,nan;

		if (actn != null) {
			vesselBean = ((BermanApplicationApprovalAction) actn).getVesselBean();
		}
		
		if (vesselBean.getPort_code() == null || vesselBean.getPort_code().equals("") || vesselBean.getPort_code().length() <= 0) 
		{
			addFieldError("vesselBean.port_code","Port Code is required");
			found = true;
		}
		nan=false;
		if( vesselBean.getAct_visit_seq_no().isEmpty() == false || vesselBean.getAct_visit_seq_no().length() > 0)
		{
			/* Iff 'ACT_VISIT_SEQ_NO' is not an empty Field... */
			try
			{					
				Integer.parseInt(vesselBean.getAct_visit_seq_no());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("vesselBean.act_visit_seq_no","Act visit seq no should be numeric.");
				found = true;			
			}
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found) {
			try {

				String gridIds[] = { "BERTH_GRID", "GRAB_GRID",
						"CONSIGNEE_GRID", "ACCIDENT_GRID", "VESSEL_GRID",
						"CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
				String ebeanClassName[] = {
						BerthDetailsDtlEBean.class.getName(),
						GrabDetailsDtlEBean.class.getName(),
						ConsigneeDetailsDtlEBean.class.getName(),
						AccidentDetailsDtlEBean.class.getName(),
						VesselRouteDetailsDtlEBean.class.getName(),
						CargoSummeryDetailsDtlEBean.class.getName(),
						ContainerSummeryDetailsDtlEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "5");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			return null;
		}

	}

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// VESSELROUTE DETAIL ENTRY END
	// ////////////////////////////////////////////////////////////////////////////////////////////////////

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// CARGOSUMMERY DETAIL ENTRY START
	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	private CargoSummeryDetailsDtlEBean cargoSummeryBean;

	public CargoSummeryDetailsDtlEBean getCargoSummeryBean() {
		return cargoSummeryBean;
	}

	public void setCargoSummeryBean(CargoSummeryDetailsDtlEBean cargoSummeryBean) {
		this.cargoSummeryBean = cargoSummeryBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickForCargoSummery Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose:
	 * 
	 ********************************************************************/

	private String okClickForCargoSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		cargoSummeryBean = ((BermanApplicationApprovalAction) actn)
				.getCargoSummeryBean();

		String otherGrid[] = { "BERTH_GRID", "GRAB_GRID", "CONSIGNEE_GRID",
				"ACCIDENT_GRID", "VESSEL_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbean[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),

				VesselRouteDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryAddEdit(actn, cargoSummeryBean,
				"CARGOSUMMERY_GRID", request,
				CargoSummeryDetailsDtlEBean.class.getName(), null, otherGrid,
				otherEbean);// M.E.

		((BermanApplicationApprovalAction) actn).setCargoSummeryBean(null);
		ControllerUtil.setActiveTag(request, "6");
		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickAddCargoSummery Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When OK button clicked on Add Page data populates in
	 * corresponding grid.
	 * 
	 ********************************************************************/

	public String okClickAddCargoSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForCargoSummery(request, response, actn);
		return ret;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickEditCargoSummery Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: OK button clicked on Conventional Edit Page
	 * 
	 ********************************************************************/

	public String okClickEditCargoSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request, "edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String ret = okClickForCargoSummery(request, response, actn);
		return ret;

	}

	/*********************************************************************
	 * 
	 * Method Name: onGridClickCargoSummery Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridClickCargoSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn,
				((BermanApplicationApprovalAction) actn).getCargoSummeryBean(),
				"CARGOSUMMERY_GRID", "bean", "cargoSummeryBean", request);
		ControllerUtil.setActiveTag(request, "6");

		String otherGridIds[] = { "BERTH_GRID", "GRAB_GRID", "CONSIGNEE_GRID",
				"ACCIDENT_GRID", "VESSEL_GRID", "CONTAINERSUMMERY_GRID" };
		String otherEbeanClassName[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,
				otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
////////////////////////////For Approval ////////////////////////////		
if(bean.getStatus_flag()!=null)
{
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
}
////////////////////////////For Approval ////////////////////////////	
		return ControllerUtil.multiEntryGetForward(request);
	}

	

	/*********************************************************************
	 * 
	 * Method Name: validateCargoSummery Date of Creation: 09-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	private Object validateCargoSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false,nan;

		if (actn != null) {
			cargoSummeryBean = ((BermanApplicationApprovalAction) actn)
					.getCargoSummeryBean();
		}
		if (cargoSummeryBean.getImp_exp_trns_flg() == null || cargoSummeryBean.getImp_exp_trns_flg().equals("") || cargoSummeryBean.getImp_exp_trns_flg().length() <= 0) 
		{
			addFieldError("cargoSummeryBean.imp_exp_trns_flg","Import/ Export/ Transshipment Flag is required");
			found = true;
		}
		if (cargoSummeryBean.getAgent_cd() == null || cargoSummeryBean.getAgent_cd().equals("") || cargoSummeryBean.getAgent_cd().length() <= 0) 
		{
			addFieldError("cargoSummeryBean.agent_cd","Agent Code is required");
			found = true;
		}
		if (cargoSummeryBean.getCargo_desc() == null || cargoSummeryBean.getCargo_desc().equals("") || cargoSummeryBean.getCargo_desc().length() <= 0) 
		{
			addFieldError("cargoSummeryBean.cargo_desc","Cargo Description is required");
			found = true;
		}
		
		nan=false;
		if( cargoSummeryBean.getTot_car_tonn().isEmpty() == false || cargoSummeryBean.getTot_car_tonn().length() > 0)
		{
			/* Iff 'Tot_car_tonn' is not an empty Field... */
			try
			{					
				Double.parseDouble(cargoSummeryBean.getTot_car_tonn());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("cargoSummeryBean.tot_car_tonn","Tot car tonn should be numeric.");
				found = true;			
			}
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found) {
			try {

				String gridIds[] = { "BERTH_GRID", "GRAB_GRID",
						"CONSIGNEE_GRID", "ACCIDENT_GRID", "VESSEL_GRID",
						"CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
				String ebeanClassName[] = {
						BerthDetailsDtlEBean.class.getName(),
						GrabDetailsDtlEBean.class.getName(),
						ConsigneeDetailsDtlEBean.class.getName(),
						AccidentDetailsDtlEBean.class.getName(),
						VesselRouteDetailsDtlEBean.class.getName(),
						CargoSummeryDetailsDtlEBean.class.getName(),
						ContainerSummeryDetailsDtlEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "6");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			return null;
		}

	}

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// CARGOSUMMERY DETAIL ENTRY END
	// ////////////////////////////////////////////////////////////////////////////////////////////////////

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// CARGO DOD DETAIL ENTRY START
	// ////////////////////////////////////////////////////////////////////////////////////////////////////

	/*********************************************************************
	 * 
	 * Method Name: done Date of Creation: 04-MAY-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Parent settings after coming from child link
	 * 
	 ********************************************************************/

	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		Object ob = ControllerUtil.multiEntryGatherDofD("CARGOSUMMERY_GRID",
				request);

		Object[] obArr = (Object[]) ob;
		ArrayList cargoSummeryList = (ArrayList) obArr[1];
		BermanApplicationHdrEBean header = ((BermanApplicationApprovalAction) obArr[0])
				.getBean();
		header.setCargoSummeryDetails(cargoSummeryList);

		((BermanApplicationApprovalAction) actn).setBean(header);

		ControllerUtil.multiEntryArrangeAll("CARGOSUMMERY_GRID", request,
				cargoSummeryList, actn);
		ControllerUtil.setShowPageGridData(request, "CARGOSUMMERY_GRID",
				cargoSummeryList, CargoSummeryDetailsDtlEBean.class.getName());

		String forwdName = ControllerUtil.multiEntryGetForward(request);// AB:ME
		if (forwdName != null && forwdName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else if (forwdName != null && forwdName.equals("edit"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String gridIds[] = { "BERTH_GRID", "GRAB_GRID", "CONSIGNEE_GRID",
				"ACCIDENT_GRID", "VESSEL_GRID", "CARGOSUMMERY_GRID",
				"CONTAINERSUMMERY_GRID" };
		String ebeanClassName[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),
				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName(),
				ContainerSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setActiveTag(request, "6");
//////////////// For Approval //////////////////	
		if(bean.getStatus_flag().equals("S"))
			this.enableApprovalMode(request);
		else
			ControllerUtil.enableViewMode(request);
////////////////For Approval //////////////////
		return forwdName;
	}

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// CARGO DOD DETAIL ENTRY END
	// ////////////////////////////////////////////////////////////////////////////////////////////////////

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// CONTAINERSUMMERY DETAIL ENTRY START
	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	private ContainerSummeryDetailsDtlEBean containerSummeryBean;

	public ContainerSummeryDetailsDtlEBean getContainerSummeryBean() {
		return containerSummeryBean;
	}

	public void setContainerSummeryBean(
			ContainerSummeryDetailsDtlEBean containerSummeryBean) {
		this.containerSummeryBean = containerSummeryBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickForContainerSummery Date of Creation: 03-MAY-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose:
	 * 
	 ********************************************************************/

	private String okClickForContainerSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		containerSummeryBean = ((BermanApplicationApprovalAction) actn)
				.getContainerSummeryBean();

		String otherGrid[] = { "BERTH_GRID", "GRAB_GRID", "CONSIGNEE_GRID",
				"ACCIDENT_GRID", "VESSEL_GRID", "CARGOSUMMERY_GRID" };
		String otherEbean[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),

				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryAddEdit(actn, containerSummeryBean,
				"CONTAINERSUMMERY_GRID", request,
				ContainerSummeryDetailsDtlEBean.class.getName(), null,
				otherGrid, otherEbean);// M.E.

		((BermanApplicationApprovalAction) actn).setContainerSummeryBean(null);
		ControllerUtil.setActiveTag(request, "7");
		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickAddContainerSummery Date of Creation: 03-MAY-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When OK button clicked on Add Page data populates in
	 * corresponding grid.
	 * 
	 ********************************************************************/

	public String okClickAddContainerSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForContainerSummery(request, response, actn);
		return ret;
	}

	/*********************************************************************
	 * 
	 * Method Name: okClickEditContainerSummery Date of Creation: 03-MAY-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: OK button clicked on Conventional Edit Page
	 * 
	 ********************************************************************/

	public String okClickEditContainerSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request, "edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String ret = okClickForContainerSummery(request, response, actn);
		return ret;

	}

	/*********************************************************************
	 * 
	 * Method Name: onGridClickContainerSummery Date of Creation: 03-MAY-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridClickContainerSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn,
				((BermanApplicationApprovalAction) actn).getContainerSummeryBean(),
				"CONTAINERSUMMERY_GRID", "bean", "containerSummeryBean",
				request);
		ControllerUtil.setActiveTag(request, "7");

		String otherGridIds[] = { "BERTH_GRID", "GRAB_GRID", "CONSIGNEE_GRID",
				"ACCIDENT_GRID", "VESSEL_GRID", "CARGOSUMMERY_GRID" };
		String otherEbeanClassName[] = { BerthDetailsDtlEBean.class.getName(),
				GrabDetailsDtlEBean.class.getName(),
				ConsigneeDetailsDtlEBean.class.getName(),
				AccidentDetailsDtlEBean.class.getName(),

				VesselRouteDetailsDtlEBean.class.getName(),
				CargoSummeryDetailsDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,
				otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
////////////////////////////For Approval ////////////////////////////		
if(bean.getStatus_flag()!=null)
{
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
}
////////////////////////////For Approval ////////////////////////////	
		return ControllerUtil.multiEntryGetForward(request);
	}

	

	/*********************************************************************
	 * 
	 * Method Name: validateContainerSummery Date of Creation: 09-MAY-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	private Object validateContainerSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false,nan;

		if (actn != null) {
			containerSummeryBean = ((BermanApplicationApprovalAction) actn)
					.getContainerSummeryBean();
		}
		if (containerSummeryBean.getImp_exp_trns_flg() == null || containerSummeryBean.getImp_exp_trns_flg().equals("") || containerSummeryBean.getImp_exp_trns_flg().length() <= 0) 
		{
			addFieldError("containerSummeryBean.imp_exp_trns_flg","Import/ Export/ Transshipment Flag is required");
			found = true;
		}
		if (containerSummeryBean.getTot_cont_tonn() == null || containerSummeryBean.getTot_cont_tonn().equals("") || containerSummeryBean.getTot_cont_tonn().length() <= 0) 
		{
			addFieldError("containerSummeryBean.tot_cont_tonn","Total container tonnage is required");
			found = true;
		}
		nan=false;
		if( containerSummeryBean.getTot_cont_tonn().isEmpty() == false || containerSummeryBean.getTot_cont_tonn().length() > 0)
		{
			/* Iff 'Tot_cont_tonn' is not an empty Field... */
			try
			{					
				Integer.parseInt(containerSummeryBean.getTot_cont_tonn());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.tot_cont_tonn","Tot cont tonn should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_tues().isEmpty() == false || containerSummeryBean.getNo_of_tues().length() > 0)
		{
			/* Iff 'No_of_tues' is not an empty Field... */
			try
			{					
				Integer.parseInt(containerSummeryBean.getNo_of_tues());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_tues","No of tues should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_20ft_emt().isEmpty() == false || containerSummeryBean.getNo_of_20ft_emt().length() > 0)
		{
			/* Iff 'No_of_20ft_emt' is not an empty Field... */
			try
			{					
				Integer.parseInt(containerSummeryBean.getNo_of_20ft_emt());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_20ft_emt","	No of 20ft empty container");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_20ft_load().isEmpty() == false || containerSummeryBean.getNo_of_20ft_load().length() > 0)
		{
			/* Iff 'No_of_20ft_load' is not an empty Field... */
			try
			{					
				Integer.parseInt(containerSummeryBean.getNo_of_20ft_load());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_20ft_load","No of 20ft Loaded container");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_40ft_emt().isEmpty() == false || containerSummeryBean.getNo_of_40ft_emt().length() > 0)
		{
			/* Iff 'No_of_40ft_emt' is not an empty Field... */
			try
			{					
				Integer.parseInt(containerSummeryBean.getNo_of_40ft_emt());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_40ft_emt","No of 40ft empty container");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_40ft_load().isEmpty() == false || containerSummeryBean.getNo_of_40ft_load().length() > 0)
		{
			/* Iff 'No_of_40ft_load' is not an empty Field... */
			try
			{					
				Integer.parseInt(containerSummeryBean.getNo_of_40ft_load());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_40ft_load","No of 40ft Loaded container");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_oth_emt_cont().isEmpty() == false || containerSummeryBean.getNo_of_oth_emt_cont().length() > 0)
		{
			/* Iff 'No_of_oth_emt_cont' is not an empty Field... */
			try
			{					
				Integer.parseInt(containerSummeryBean.getNo_of_oth_emt_cont());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_oth_emt_cont","	No of other empty container");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_oth_load_cont().isEmpty() == false || containerSummeryBean.getNo_of_oth_load_cont().length() > 0)
		{
			/* Iff 'No_of_oth_load_cont' is not an empty Field... */
			try
			{					
				Integer.parseInt(containerSummeryBean.getNo_of_oth_load_cont());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_oth_load_cont","No of other Loaded container");
				found = true;			
			}
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		if (found) {
			try {

				String gridIds[] = { "BERTH_GRID", "GRAB_GRID",
						"CONSIGNEE_GRID", "ACCIDENT_GRID", "VESSEL_GRID",
						"CARGOSUMMERY_GRID", "CONTAINERSUMMERY_GRID" };
				String ebeanClassName[] = {
						BerthDetailsDtlEBean.class.getName(),
						GrabDetailsDtlEBean.class.getName(),
						ConsigneeDetailsDtlEBean.class.getName(),
						AccidentDetailsDtlEBean.class.getName(),
						VesselRouteDetailsDtlEBean.class.getName(),
						CargoSummeryDetailsDtlEBean.class.getName(),
						ContainerSummeryDetailsDtlEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "7");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			return null;
		}

	}

	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	// CONTAINERSUMMERY DETAIL ENTRY END
	// ////////////////////////////////////////////////////////////////////////////////////////////////////
	
/////////////////////////////// For Approval ///////////////////////////////
	private void enableApprovalMode(HttpServletRequest request) {
		request.setAttribute("_PAGE_APPROVAL_MODE_ENABLED_BERMAN", "true");
	}
/////////////////////////////// For Approval ///////////////////////////////	
	
	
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
	
		String vcn= request.getParameter("berman_vcn_rs");
		String expectedDateOfArrival_s= request.getParameter("expected_date_of_arrival_s_rs");
		String expectedDateOfDept_s= request.getParameter("expected_date_of_departure_s_rs");
		String descriptPurpose= request.getParameter("descriptPurpose_rs");
		String statusFlag = request.getParameter("statusFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vcn,
				expectedDateOfArrival_s,
				expectedDateOfDept_s,
				descriptPurpose,
				statusFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BermanApplicationHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
}
