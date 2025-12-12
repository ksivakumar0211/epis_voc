/*********************************************************************
 *
 * File Name:				BermanAction.java 
 * Date of Creation:		    08-MAY-2012
 * Author Name:				Data Core India Pvt. Ltd.
 * Purpose:					Process Country Page's request 
 * --------------------------------------------------------------------
 * Data Core India Pvt. Ltd.
 * Block DG 
 * Sector II, Plot 4
 * Salt Lake City
 * Calcutta-091
 * --------------------------------------------------------------------
 * Amendment List:
 *
 * Date     Version      Author      CR/Bug        Change Description
 * ----     -------      ------      ------        ------------------
 *
 *********************************************************************/

package controller.portOperation.application.bermanApplication;

import java.math.BigInteger;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.application.bermanApplication.AccidentDetailsDtlEBean;
import model.portOperation.application.bermanApplication.BermanApplicationDODEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.portOperation.application.bermanApplication.BermanVCNViewEBean;
import model.portOperation.application.bermanApplication.BerthDetailsDtlEBean;
import model.portOperation.application.bermanApplication.CargoSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.ConsigneeDetailsDtlEBean;
import model.portOperation.application.bermanApplication.ContainerSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.GrabDetailsDtlEBean;
import model.portOperation.application.bermanApplication.IBermanApplicationSBeanGeneric;
import model.portOperation.application.bermanApplication.PoTabDet7085ViewEbean;
import model.portOperation.application.bermanApplication.PoTabDet8025ViewEbean;
import model.portOperation.application.bermanApplication.VesselRouteDetailsDtlEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.port.PortEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class BermanApplicationAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;

	private static final String ADD_PAGE_NAME = "Port Operation.Application.Berman Application.Add";
	private static final String EDIT_PAGE_NAME = "Port Operation.Application.Berman Application.Edit";
	private static final String VIEW_PAGE_NAME = "Port Operation.Application.Berman Application.View";
	private static final String SHOW_PAGE_NAME = "Port Operation.Application.Berman Application.Show";
	private static final String UPLOAD_PAGE_NAME="Port Operation.Application.Berman Application.Upload";

	IBermanApplicationSBeanGeneric objLocalRemote = null;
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
	
	private ArrayList<CntCombo> modeOfPaymentDesc;		// Drop-down added on 18.10.2012,as instructed by Suvashis da.

	
	public ArrayList<CntCombo> getModeOfPaymentDesc() {
		return modeOfPaymentDesc;
	}

	public void setModeOfPaymentDesc(ArrayList<CntCombo> modeOfPaymentDesc) {
		this.modeOfPaymentDesc = modeOfPaymentDesc;
	}

	public IBermanApplicationSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IBermanApplicationSBeanGeneric objLocalRemote) {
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
	public BermanApplicationAction() {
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
		ispsLevelDesc = new ArrayList<CntCombo>();
		previousPortIspsLevelDesc = new ArrayList<CntCombo>();
		typeOfPropellerDesc = new ArrayList<CntCombo>();
		hazardousCargoOnBoardDesc = new ArrayList<CntCombo>();
		sludgeDisposalDesc = new ArrayList<CntCombo>();
		comingFromYellowFeverAreaDesc = new ArrayList<CntCombo>();
		stowawayOnBoardDesc = new ArrayList<CntCombo>();
		exportCargoReadyDesc = new ArrayList<CntCombo>();
		doubleBankingRequiredDesc = new ArrayList<CntCombo>();
		lighterageOperationRequiredDesc = new ArrayList<CntCombo>();
		floatingCraneRequiredDesc = new ArrayList<CntCombo>();
		shoreCraneRequiredDesc = new ArrayList<CntCombo>();
		freshWaterRequiredDesc = new ArrayList<CntCombo>();
		gasFreeCertAttachedDesc = new ArrayList<CntCombo>();
		portChargesAfterSailingDesc = new ArrayList<CntCombo>();
		radarOperationalDesc = new ArrayList<CntCombo>();
		aisOperationalDesc = new ArrayList<CntCombo>();
		gyroOperationalDesc = new ArrayList<CntCombo>();
		combinationLaddarDesc = new ArrayList<CntCombo>();
		anchorSeaworthyDesc = new ArrayList<CntCombo>();
		healthClearanceDesc = new ArrayList<CntCombo>();
		vesselMetWithAccDesc = new ArrayList<CntCombo>();
		impExpTrnsFlgDesc = new ArrayList<CntCombo>();
		statusFlagDesc = new ArrayList<CntCombo>();
		
		// New drop-down.
		modeOfPaymentDesc = new ArrayList<CntCombo>();

		//commented bt priyanka as per instruction of suvashis da
//		statusFlagDesc.add(new CntCombo("D", "Draft"));
//		statusFlagDesc.add(new CntCombo("S", "Submit"));
		
//		added bt priyanka as per instruction of suvashis da
		
		statusFlagDesc.add(new CntCombo("S", "Submit"));
		statusFlagDesc.add(new CntCombo("D", "Draft"));
		statusFlagDesc.add(new CntCombo("A", "Approved"));
		statusFlagDesc.add(new CntCombo("R", "Rejected"));
		
		anchorageBerthDesc.add(new CntCombo("B", "Berth"));
		anchorageBerthDesc.add(new CntCombo("A", "Anchorage"));
		

		hazardousCargoOnBoardDesc.add(new CntCombo("Y", "Yes"));
		hazardousCargoOnBoardDesc.add(new CntCombo("N", "No"));

		sludgeDisposalDesc.add(new CntCombo("Y", "Yes"));
		sludgeDisposalDesc.add(new CntCombo("N", "No"));

		comingFromYellowFeverAreaDesc.add(new CntCombo("Y", "Yes"));
		comingFromYellowFeverAreaDesc.add(new CntCombo("N", "No"));

		stowawayOnBoardDesc.add(new CntCombo("Y", "Yes"));
		stowawayOnBoardDesc.add(new CntCombo("N", "No"));

		exportCargoReadyDesc.add(new CntCombo("Y", "Yes"));
		exportCargoReadyDesc.add(new CntCombo("N", "No"));

		doubleBankingRequiredDesc.add(new CntCombo("Y", "Yes"));
		doubleBankingRequiredDesc.add(new CntCombo("N", "No"));

		lighterageOperationRequiredDesc.add(new CntCombo("Y", "Yes"));
		lighterageOperationRequiredDesc.add(new CntCombo("N", "No"));

		floatingCraneRequiredDesc.add(new CntCombo("Y", "Yes"));
		floatingCraneRequiredDesc.add(new CntCombo("N", "No"));

		shoreCraneRequiredDesc.add(new CntCombo("Y", "Yes"));
		shoreCraneRequiredDesc.add(new CntCombo("N", "No"));

		freshWaterRequiredDesc.add(new CntCombo("Y", "Yes"));
		freshWaterRequiredDesc.add(new CntCombo("N", "No"));

		gasFreeCertAttachedDesc.add(new CntCombo("Y", "Yes"));
		gasFreeCertAttachedDesc.add(new CntCombo("N", "No"));

		portChargesAfterSailingDesc.add(new CntCombo("Y", "Yes"));
		portChargesAfterSailingDesc.add(new CntCombo("N", "No"));

		radarOperationalDesc.add(new CntCombo("Y", "Yes"));
		radarOperationalDesc.add(new CntCombo("N", "No"));

		aisOperationalDesc.add(new CntCombo("Y", "Yes"));
		aisOperationalDesc.add(new CntCombo("N", "No"));

		gyroOperationalDesc.add(new CntCombo("Y", "Yes"));
		gyroOperationalDesc.add(new CntCombo("N", "No"));

		combinationLaddarDesc.add(new CntCombo("Y", "Yes"));
		combinationLaddarDesc.add(new CntCombo("N", "No"));

		anchorSeaworthyDesc.add(new CntCombo("Y", "Yes"));
		anchorSeaworthyDesc.add(new CntCombo("N", "No"));

		healthClearanceDesc.add(new CntCombo("Y", "Yes"));
		healthClearanceDesc.add(new CntCombo("N", "No"));

		vesselMetWithAccDesc.add(new CntCombo("Y", "Yes"));
		vesselMetWithAccDesc.add(new CntCombo("N", "No"));

		ispsLevelDesc.add(new CntCombo("1", "1"));
		ispsLevelDesc.add(new CntCombo("2", "2"));
		ispsLevelDesc.add(new CntCombo("3", "3"));

		previousPortIspsLevelDesc.add(new CntCombo("1", "1"));
		previousPortIspsLevelDesc.add(new CntCombo("2", "2"));
		previousPortIspsLevelDesc.add(new CntCombo("3", "3"));

		typeOfPropellerDesc.add(new CntCombo("V", "VRP"));
		typeOfPropellerDesc.add(new CntCombo("F", "Fixed"));

		impExpTrnsFlgDesc.add(new CntCombo("I", "Import"));
		impExpTrnsFlgDesc.add(new CntCombo("E", "Export"));
		impExpTrnsFlgDesc.add(new CntCombo("T", "Transshipment"));
		impExpTrnsFlgDesc.add(new CntCombo("S", "Same Bottom"));

		
		modeOfPaymentDesc.add(new CntCombo("P", "PCS"));
		modeOfPaymentDesc.add(new CntCombo("E", "EDI"));
		modeOfPaymentDesc.add(new CntCombo("S", "Counter"));
		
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

	private IBermanApplicationSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil
					.getGenericSessionBean("BermanApplicationSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBermanApplicationSBeanGeneric) obj;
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

		/*String[] param = {
				ControllerUtil.getSessionInfo(request).getUserInfo()
						.getUser_id(),
				ControllerUtil.getSessionInfo(request).getUserInfo()
						.getAgent_cd(),
				ControllerUtil.getSessionInfo(request).getUserInfo()
						.getSelectedZoneID() };
		ArrayList ret = (ArrayList) objLocalRemote.show(param);
		if (ret != null)
			ControllerUtil.setShowPageGridData(request, null, ret,
					BermanApplicationHdrEBean.class.getName());*/
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}

	
	/*******************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,
	* 						javax.servlet.http.HttpServletResponse,
	* 						Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page 
	* 						Filtered Parameters.  
	*
	********************************************************************/
	
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		String bermanVcn= request.getParameter("berman_vcn_rs");
		String vslName= request.getParameter("vesselName_rs");
		String eta= request.getParameter("expected_date_of_arrival_s_rs");
		String etd= request.getParameter("expected_date_of_departure_s_rs");
		String purposeOfVisit= request.getParameter("descriptPurpose_rs");
		String statusFlag= request.getParameter("statusFlagDesc_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		if(bermanVcn == null)
		{
			bermanVcn = "";
		}
		if(vslName == null)
		{
			vslName = "";
		}
		if(eta == null)
		{
			eta = "";
		}
		
		if(etd == null)
		{
			etd = "";
		}
		
		if(purposeOfVisit == null)
		{
			purposeOfVisit = "";
		}
		
		if(statusFlag == null)
		{
			statusFlag = "";
		}
		
		String[] obArry = {
				bermanVcn,
				vslName,
				eta,
				etd,
				purposeOfVisit,
				statusFlag,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BermanApplicationHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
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
		
		// Priyanka Starts For Zone //
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		bean=new BermanApplicationHdrEBean();
		bean.setZone_id(zoneId);
		// Priyanka Ends For Zone //	
		
		request.getSession().setAttribute("_EDITSAVE", null);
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
			bean = ((BermanApplicationAction) actn).getBean();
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
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone_id(sesInfo.getUserInfo().getSelectedZoneID());
		
		bean.setContainerSummeryDetails(containerSummeryList);// M.E.
		
		// Duplicate checking starts of Functional Keys in the table for Manual Entry 
				Object ret = null;
				String rtn = duplicateEntryCheck(bean);
				
				if(rtn.equalsIgnoreCase("Y")){
					ControllerUtil.setPageErrorMessage(request, "Berman Application Record is already Exist");
					ControllerUtil.setPageName(request, ADD_PAGE_NAME);
					return ControllerUtil.multiEntrySetForward(request, "add");
				}
				else if(rtn.equalsIgnoreCase("N")){
					ret = objLocalRemote.add(bean);
				}
		// Duplicate checking ends of Functional Keys in the table for Manual Entry 

		//ret = objLocalRemote.add(bean);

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
		((BermanApplicationAction) actn).setBean(null);
		
		//return "add"; // Forward name
		return show(request,response,actn); // Forward name. added on 30.11.2012 by Prosenjit.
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
		BermanApplicationHdrEBean ret = (BermanApplicationHdrEBean) objLocalRemote
				.getByPK(pkValArry);

		if (actn != null)
			((BermanApplicationAction) actn).setBean(ret);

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
		
		// Approved flag added on 12.10.2012 by Prosenjit,as instructed by Suvashis da.
		if( ret.getStatus_flag().equals("A"))//ret.getStatus_flag().equals("S") ||
		 {
		 ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		 ControllerUtil.enableViewMode(request);
		 request.getSession().setAttribute("_EDITSAVE", "viewMode");
		 return ControllerUtil.multiEntrySetForward(request, "edit");
		 }
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		request.getSession().setAttribute("_EDITSAVE", "editSave");
		return ControllerUtil.multiEntrySetForward(request, "add");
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

		if (actn != null) {
			bean = ((BermanApplicationAction) actn).getBean();
		}

		String[] pk = { bean.getBerman_document_number(),
				bean.getBerman_ammendment_number() };
		BermanApplicationHdrEBean oldBean = (BermanApplicationHdrEBean) objLocalRemote
				.getByPK(pk);

		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		bean.setBerthDetails(berthList);// M.E. ************************
		bean.setGrabDetails(grabList);// M.E. ************************
		bean.setConsigneeDetails(consigneeList);// M.E. ************************
		bean.setAccidentDetails(accidentList);// M.E. ************************
		bean.setVesselRouteDetails(vesselList);// M.E. ************************
		bean.setCargoSummeryDetails(cargoSummeryList);// M.E.
														// ************************
		bean.setContainerSummeryDetails(containerSummeryList);// M.E.

		// ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.edit(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Berman Application Modified Successfully ");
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
			al.add("Berman Application Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Berman Application Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {

			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Record");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);

		}

		return show(request,response,actn);

	}

	/*********************************************************************
	*
	* Method Name:			duplicateXMLCheck
	* Date of Creation:		20-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Function Call To Check duplicate data from Main table.
	*
	********************************************************************/
	private String duplicateEntryCheck (Object ob)
	{
		BermanApplicationHdrEBean obj = (BermanApplicationHdrEBean)ob;
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		Statement stmt1 = null;
		ResultSet rs1 = null;
				
		String sql="SELECT PO_COMMON_UTILITY_PKG.DUP_CHK_IN_TAB_FN('VS_TH_BERMAN_VOYAGE_PCS','"+obj.getBerman_vcn()+"') FROM DUAL";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			stmt1 = conn.createStatement();
			rs1 = pstmt.executeQuery(sql);
			
			while(rs1!=null && rs1.next()){
			query = rs1.getString(1);
			}
			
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
		
		return query;
	}// End of Method.
	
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
		String chkFldErrMsg = null;
		
		if (actn != null) {
			bean = ((BermanApplicationAction) actn).getBean();
		}
		
		/* 'VCN' LOV Field validation Starts */		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getBerman_vcn(),"VCN","M");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.berman_vcn",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg = ValidateUtil.chkFld(bean.getExpected_date_of_departure_s(),"ETD","M");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.expected_date_of_departure_s",chkFldErrMsg);
			found = true;
		}
		/* 'VCN' LOV Field validation Ends */
		
		//This validation has been added on 10.10.2012 by Prosenjit,as instructed by Subhabrata da.
		
		/* Achintya Start - 01022013; blocked the following validation as per mail request from Samya. 
		 * Type of Change: a) 'IGM Number' field should not be mandatory.
                     	   b) 'IGM Date' field should not be mandatory.
         */
		/*chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_dt(),"IGM Date","MD",null, null); 
		if (chkFldErrMsg != null) { 
			addFieldError("bean.igm_dt_s",chkFldErrMsg);
			found = true;
		}*/
		
		/*chkFldErrMsg = ValidateUtil.chkFld(bean.getIgm_no(),"IGM Number","MPI#7");
		if (chkFldErrMsg != null) {
			addFieldError("bean.igm_no",chkFldErrMsg);
			found = true;
		}*/
		/* Achintya End - 01022013 */
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getRot_no(),"Rotation Number","PI#7");
		if (chkFldErrMsg != null) {
			addFieldError("bean.rot_no",chkFldErrMsg);
			found = true;
		}
		//End of Modification.
		
		// Draft field numeric validation start on 16.10.2012.
		chkFldErrMsg = ValidateUtil.chkFld(bean.getDraft_fwd_meter(),"Draft Fwd (mts)","MPF#4,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.draft_fwd_meter",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getDraft_aft_meter(),"Draft Aft (mts)","MPF#4,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.draft_aft_meter",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getFree_board_fw(),"Free Board FWD at This Draft","PF#4,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.free_board_fw",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getFree_board_aft(),"Free Board AFT at This Draft","PF#4,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.free_board_aft",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getPresent_displacement(),"Present Displacement","PF#9,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.present_displacement",chkFldErrMsg);
			found = true;
		}
		// End of Numeric validation.
		
		/*if (bean.getBerman_vcn() == null || bean.getBerman_vcn().equals("") || bean.getBerman_vcn().length() <= 0) 
		{
			addFieldError("bean.berman_vcn","VCN is required.");
			found = true;
		}*/
		
		/*if (bean.getCall_sign() == null || bean.getCall_sign().equals("") || bean.getCall_sign().length() <= 0) 
		{
			addFieldError("bean.call_sign","Call Sign is required");
			found = true;
		}
		if (bean.getImo_no() == null || bean.getImo_no().equals("") || bean.getImo_no().length() <= 0) 
		{
			addFieldError("bean.imo_no","IMO No is required");
			found = true;
		}*/
		if (bean.getAnchorage_berth() == null || bean.getAnchorage_berth().equals("") || bean.getAnchorage_berth().length() <= 0) 
		{
			addFieldError("bean.anchorage_berth","Anchorage Berth is required");
			found = true;
		}
		if (bean.getIsps_level() == null || bean.getIsps_level().equals("") || bean.getIsps_level().length() <= 0) 
		{
			addFieldError("bean.isps_level","Isps level is required");
			found = true;
		}
		if (bean.getPrevious_port_isps_level() == null || bean.getPrevious_port_isps_level().equals("") || bean.getPrevious_port_isps_level().length() <= 0) 
		{
			addFieldError("bean.previous_port_isps_level","previous port isps level is required");
			found = true;
		}
		/*if (bean.getVoyage_no() == null || bean.getVoyage_no().equals("") || bean.getVoyage_no().length() <= 0) 
		{
			addFieldError("bean.voyage_no","Voyage No is required");
			found = true;
		}
		if (bean.getShip_agent_cd() == null || bean.getShip_agent_cd().equals("") || bean.getShip_agent_cd().length() <= 0) 
		{
			addFieldError("bean.ship_agent_cd","Shipping Agent code is required");
			found = true;
		}
		if (bean.getLine_mlo_cd() == null || bean.getLine_mlo_cd().equals("") || bean.getLine_mlo_cd().length() <= 0) 
		{
			addFieldError("bean.line_mlo_cd","Line/MLO Code is required");
			found = true;
		}
		if (bean.getVessel_type() == null || bean.getVessel_type().equals("") || bean.getVessel_type().length() <= 0) 
		{
			addFieldError("bean.vessel_type","Type of Vessel is required");
			found = true;
		}*/
		if (bean.getAnchorage_berth() == null || bean.getAnchorage_berth().equals("") || bean.getAnchorage_berth().length() <= 0) 
		{
			addFieldError("bean.anchorage_berth","Anchorage Berth is required");
			found = true;
		}
		if (bean.getExpected_date_of_arrival_s() == null || bean.getExpected_date_of_arrival_s().equals("") || bean.getExpected_date_of_arrival_s().length() <= 0) 
		{
			//addFieldError("bean.expected_date_of_arrival_s","Expected Time of Arrival is required");
			addFieldError("bean.expected_date_of_arrival_s","ETA is required");
			found = true;
		}
		if (bean.getExpected_date_of_departure_s() == null || bean.getExpected_date_of_departure_s().equals("") || bean.getExpected_date_of_departure_s().length() <= 0) 
		{
			//addFieldError("bean.expected_date_of_departure_s","Expected Time of Departure is required");
			addFieldError("bean.expected_date_of_departure_s","ETD is required");
			found = true;
		}
		if (bean.getName_of_master() == null || bean.getName_of_master().equals("") || bean.getName_of_master().length() <= 0) 
		{
			addFieldError("bean.name_of_master","Name of Master is required");
			found = true;
		}
		/*if (bean.getPurpose_of_visit_docking() == null || bean.getPurpose_of_visit_docking().equals("") || bean.getPurpose_of_visit_docking().length() <= 0) 
		{
			addFieldError("bean.purpose_of_visit_docking","Purpose of Visit/Docking is required"); 
			found = true;
		}*/

		
		if (bean.getNext_port_of_call() == null || bean.getNext_port_of_call().equals("") || bean.getNext_port_of_call().length() <= 0) 
		{
			addFieldError("bean.next_port_of_call","Next Port of Call is required"); 
			found = true;
		}
	
		
		/* Achintya Start - 01022013; blocked the following validation as per mail request from Samya. 
		 * Type of Change: d) 'Destination Port' field should not be mandatory.
         */
		/*if (bean.getDestination_port() == null || bean.getDestination_port().equals("") || bean.getDestination_port().length() <= 0) 
		{
			addFieldError("bean.destination_port","Destination Port is required"); 
			found = true;
		}*/
		/* Achintya End - 01022013 */
		
		/*if (bean.getPresent_displacement() == null || bean.getPresent_displacement().equals("") || bean.getPresent_displacement().length() <= 0) 
		{
			addFieldError("bean.present_displacement","Present Displacement is required"); 
			found = true;
		}
		if (bean.getDraft_fwd_meter() == null || bean.getDraft_fwd_meter().equals("") || bean.getDraft_fwd_meter().length() <= 0) 
		{
			addFieldError("bean.draft_fwd_meter","Draft Fwd(mts) is required"); 
			found = true;
		}
		if (bean.getDraft_aft_meter() == null || bean.getDraft_aft_meter().equals("") || bean.getDraft_aft_meter().length() <= 0) 
		{
			addFieldError("bean.draft_aft_meter","Draft Aft(mts) is required"); 
			found = true;
		}*/
		if (bean.getHazardous_cargo_on_board() == null || bean.getHazardous_cargo_on_board().equals("") || bean.getHazardous_cargo_on_board().length() <= 0) 
		{
			addFieldError("bean.hazardous_cargo_on_board","Hazardous Cargo on Board is required"); 
			found = true;
		}
		if (bean.getSludge_disposal() == null || bean.getSludge_disposal().equals("") || bean.getSludge_disposal().length() <= 0) 
		{
			addFieldError("bean.sludge_disposal","Sludge Disposal is required"); 
			found = true;
		}
		if (bean.getComing_from_yellow_fever_area() == null || bean.getComing_from_yellow_fever_area().equals("") || bean.getComing_from_yellow_fever_area().length() <= 0) 
		{
			addFieldError("bean.coming_from_yellow_fever_area","Coming From Yellow Fever Area is required"); 
			found = true;
		}
		if (bean.getStowaway_on_board() == null || bean.getStowaway_on_board().equals("") || bean.getStowaway_on_board().length() <= 0) 
		{
			addFieldError("bean.stowaway_on_board","Stowaway on Board is required"); 
			found = true;
		}
		if (bean.getExport_cargo_ready() == null || bean.getExport_cargo_ready().equals("") || bean.getExport_cargo_ready().length() <= 0) 
		{
			addFieldError("bean.export_cargo_ready","Export Cargo Ready is required"); 
			found = true;
		}
		if (bean.getDouble_banking_required() == null || bean.getDouble_banking_required().equals("") || bean.getDouble_banking_required().length() <= 0) 
		{
			addFieldError("bean.double_banking_required","Double Banking is required"); 
			found = true;
		}
		if (bean.getLighterage_operation_required() == null || bean.getLighterage_operation_required().equals("") || bean.getLighterage_operation_required().length() <= 0) 
		{
			addFieldError("bean.lighterage_operation_required","Lighterage Operation is required"); 
			found = true;
		}
		if (bean.getFloating_crane_required() == null || bean.getFloating_crane_required().equals("") || bean.getFloating_crane_required().length() <= 0) 
		{
			addFieldError("bean.floating_crane_required","Floating Crane is required"); 
			found = true;
		}
		if (bean.getShore_crane_required() == null || bean.getShore_crane_required().equals("") || bean.getShore_crane_required().length() <= 0) 
		{
			addFieldError("bean.shore_crane_required","Shore Crane is required"); 
			found = true;
		}
		if (bean.getFresh_water_required() == null || bean.getFresh_water_required().equals("") || bean.getFresh_water_required().length() <= 0) 
		{
			addFieldError("bean.fresh_water_required","Fresh Water is required"); 
			found = true;
		}
		if (bean.getGas_free_cert_attached() == null || bean.getGas_free_cert_attached().equals("") || bean.getGas_free_cert_attached().length() <= 0) 
		{
			addFieldError("bean.gas_free_cert_attached","Gas Free Cert attached is required"); 
			found = true;
		}
		if (bean.getMode_of_payment() == null || bean.getMode_of_payment().equals("") || bean.getMode_of_payment().length() <= 0) 
		{
			addFieldError("bean.mode_of_payment","Mode of Payment is required"); 
			found = true;
		}
		if (bean.getPort_charges_after_sailing() == null || bean.getPort_charges_after_sailing().equals("") || bean.getPort_charges_after_sailing().length() <= 0) 
		{
			addFieldError("bean.port_charges_after_sailing","Port Charges After Sailing is required"); 
			found = true;
		}
		if (bean.getIsps_level() == null || bean.getIsps_level().equals("") || bean.getIsps_level().length() <= 0) 
		{
			addFieldError("bean.isps_level","Isps level is required"); 
			found = true;
		}
		if (bean.getPrevious_port_isps_level() == null || bean.getPrevious_port_isps_level().equals("") || bean.getPrevious_port_isps_level().length() <= 0) 
		{
			addFieldError("bean.previous_port_isps_level","Previous Port ISPS Level is required"); 
			found = true;
		}		
		if (bean.getExpected_date_of_arrival() != null
				&& bean.getExpected_date_of_departure() != null) {
			if (bean.getExpected_date_of_arrival().after(
					bean.getExpected_date_of_departure())) {
				addFieldError(
						"bean.expected_date_of_arrival_s",
						"ETA should be before ETD.");
				found = true;
			}
			//else if(bean.getExpected_date_of_arrival().compareTo(bean.getExpected_date_of_departure()) != 0) {
			/*else {
				Date eta = 
				Date etd  = 
				addFieldError("bean.expected_date_of_arrival_s","Expected Date & Time of Arrival can't be equal with Expected Date & Time of Departure.");
				found = true;
			}*/
		}
		
		
		
        
		
		
		nan=false;
		if( bean.getFree_board_at().isEmpty() == false || bean.getFree_board_at().length() > 0)
		{
			 /*Iff 'free_board_at' is not an empty Field...*/ 
			try
			{					
				Integer var = Integer.parseInt(bean.getFree_board_at());
				if(var<0) {
					addFieldError("bean.free_board_at","Please enter a positive value Free Board at Pilot Embarkation");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.free_board_at","Free Board at Pilot Embarkation should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getIndian_crew_on_board().isEmpty() == false || bean.getIndian_crew_on_board().length() > 0)
		{
			/* Iff 'INDIAN_CREW_ON_BOARD' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getIndian_crew_on_board());
				if(var<0) {
					addFieldError("bean.indian_crew_on_board","Please enter a positive value for Indian Crew on Board");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.indian_crew_on_board","Indian Crew on Board should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getNon_indian_crew_on_board().isEmpty() == false || bean.getNon_indian_crew_on_board().length() > 0)
		{
			/* Iff 'NON_INDIAN_CREW_ON_BOARD' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getNon_indian_crew_on_board());
				if(var<0) {
					addFieldError("bean.non_indian_crew_on_board","Please enter a positive value for Non Indian Crew on Board");
					found = true;
				}
				
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.non_indian_crew_on_board","Non-Indian Crew on Board should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getQty_ho().isEmpty() == false || bean.getQty_ho().length() > 0)
		{
			/* Iff 'Qty_ho' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getQty_ho());
				if(var<0) {
					addFieldError("bean.qty_ho","Please enter a positive value for Quantity HO ");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.qty_ho","Quantity HO should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getQty_of_do().isEmpty() == false || bean.getQty_of_do().length() > 0)
		{
			/* Iff 'QTY_OF_DO' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getQty_of_do());
				if(var<0) {
					addFieldError("bean.qty_of_do","Please enter a positive value for Quantity of DO ");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.qty_of_do","Quantity of DO should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getPerson_rescued_from_sea().isEmpty() == false || bean.getPerson_rescued_from_sea().length() > 0)
		{
			/* Iff 'person_rescued_from_sea' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getPerson_rescued_from_sea());
				if(var<0) {
					addFieldError("bean.person_rescued_from_sea","Please enter a positive value for Person Rescued From Sea");
					found = true;
				}
				
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.person_rescued_from_sea","Person Rescued From Sea should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getCargo_rescued_from_sea().isEmpty() == false || bean.getCargo_rescued_from_sea().length() > 0)
		{
			/* Iff 'cargo_rescued_from_sea' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getCargo_rescued_from_sea());
				if(var<0) {
					addFieldError("bean.cargo_rescued_from_sea","Please enter a positive value for Cargo Rescued From Sea");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.cargo_rescued_from_sea","Cargo Rescued From Sea should be numeric.");
				found = true;			
			}
		}
		nan=false;
		//'Free Air Draft' Field Validation Starts
        if( bean.getAir_draft() != null && bean.getAir_draft().trim().length() > 0  ) {
        	try {
				Long var = Long.parseLong(bean.getAir_draft());
				if(var < 0)
				{
					addFieldError("bean.air_draft", "Please enter a positive value for Air Draft");
					found = true;
				}
				else if(bean.getAir_draft().length() > 2)
				{
					addFieldError("bean.air_draft", "Please enter maximum 2 digits for numeric value");
					found = true;
				}
        	}
			catch(Exception e){	
	        try {
				Double expDouble = Double.parseDouble(bean.getAir_draft());
				if(expDouble < 0.0)
				{
					addFieldError("bean.air_draft", "Please enter a positive value for Air Draft");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = bean.getAir_draft().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
			        if (matcher.matches()) {
		            System.out.println("Matched");
			        } else {
		            System.out.println("Not Matched");
		            
		            addFieldError("bean.air_draft","Please enter in \"xx.xx\" Format for Decimal value");
					found = true;				
		        	}
				}
				}catch(NumberFormatException ex)
				{
					addFieldError("bean.air_draft", "Please enter a numeric value for Air Draft");
					found = true;
				}
			}	
		}
		//'Free Air Draft' Field validation ends
        
		//'Free Sailing Draft Fwd' Field Validation Starts
        if( bean.getSailing_draft_fwd() != null && bean.getSailing_draft_fwd().trim().length() > 0  ) {
        	try {
				Long var = Long.parseLong(bean.getSailing_draft_fwd());
				if(var < 0)
				{
					addFieldError("bean.sailing_draft_fwd", "Please enter a positive value for Sailing Draft FWD");
					found = true;
				}
				else if(bean.getSailing_draft_fwd().length() > 2)
				{
					addFieldError("bean.sailing_draft_fwd", "Please enter maximum 2 digits for numeric value");
					found = true;
				}
        	}
			catch(Exception e){	
	        try {
				Double expDouble = Double.parseDouble(bean.getSailing_draft_fwd());
				if(expDouble < 0.0)
				{
					addFieldError("bean.sailing_draft_fwd", "Please enter a positive value for Sailing Draft FWD");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = bean.getSailing_draft_fwd().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
			        if (matcher.matches()) {
		            System.out.println("Matched");
			        } else {
		            System.out.println("Not Matched");
		            
		            addFieldError("bean.sailing_draft_fwd","Please enter in \"xx.xx\" Format for Decimal value");
					found = true;				
		        	}
				}
				}catch(NumberFormatException ex)
				{
					addFieldError("bean.sailing_draft_fwd", "Please enter a numeric value for Sailing Draft FWD");
					found = true;
				}
			}	
		}
		//'Free Sailing Draft Fwd' Field validation ends
        
		nan=false;
		if( bean.getNo_of_manifold().isEmpty() == false || bean.getNo_of_manifold().length() > 0)
		{
			/* Iff 'no_of_manifold' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getNo_of_manifold());
				if(var<0) {
					addFieldError("bean.no_of_manifold","Please enter a positive value for No of Manifold");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.no_of_manifold","No of Manifold should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getSize_of_manifold().isEmpty() == false || bean.getSize_of_manifold().length() > 0)
		{
			/* Iff 'Size_of_manifold' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getSize_of_manifold());
				if(var<0) {
					addFieldError("bean.size_of_manifold","Please enter a positive value for Size of Manifold");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.size_of_manifold","Size of Manifold should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getNo_of_radars().isEmpty() == false || bean.getNo_of_radars().length() > 0)
		{
			/* Iff 'No_of_radars' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getNo_of_radars());
				if(var<0) {
					addFieldError("bean.no_of_radars","Please enter a positive value for No of Radars");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.no_of_radars","No of Radars should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getNo_of_shacklers_ports().isEmpty() == false || bean.getNo_of_shacklers_ports().length() > 0)
		{
			/* Iff 'No_of_shacklers_ports' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getNo_of_shacklers_ports());
				if(var<0) {
					addFieldError("bean.no_of_shacklers_ports","Please enter a positive value for No of Shacklers Port Side Anchor");
					found = true;
				}
				
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.no_of_shacklers_ports","No of Shacklers Port Side Anchor should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getNo_of_shacklers_starboard().isEmpty() == false || bean.getNo_of_shacklers_starboard().length() > 0)
		{
			/* Iff 'No_of_shacklers_starboard' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getNo_of_shacklers_starboard());
				if(var<0) {
					addFieldError("bean.no_of_shacklers_starboard","Please enter a positive value for No of Shacklers Starboard Side Anchor");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.no_of_shacklers_starboard","No of Shacklers Starboard Side Anchor should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getNumber_of_fenders().isEmpty() == false || bean.getNumber_of_fenders().length() > 0)
		{
			/* Iff 'Number_of_fenders' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getNumber_of_fenders());
				if(var<0) {
					addFieldError("bean.number_of_fenders","Please enter a positive value for Number of Fenders");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.number_of_fenders","Number of Fenders should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getNumber_of_grabs().isEmpty() == false || bean.getNumber_of_grabs().length() > 0)
		{
			/* Iff 'Number_of_grabs' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(bean.getNumber_of_grabs());
				if(var<0) {
					addFieldError("bean.number_of_grabs","Please enter a positive value for Number of Grabs");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.number_of_grabs","Number of Grabs should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( bean.getBank_account_number().isEmpty() == false || bean.getBank_account_number().length() > 0)
		{
			/* Iff 'bank_account_number' is not an empty Field... */
			try
			{					
				//Integer.parseInt(bean.getBank_account_number());
				new BigInteger(bean.getBank_account_number());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.bank_account_number","Bank Account Number should be numeric.");
				found = true;			
			}
		}
		nan=false;
		//'Quantity of Sludge/ Dirty Oil' Field Validation Starts
        if( bean.getQty_of_sludge_dirty_oil() != null && bean.getQty_of_sludge_dirty_oil().trim().length() > 0  ) {
        	try {
				Long var = Long.parseLong(bean.getQty_of_sludge_dirty_oil());
				if(var < 0)
				{
					addFieldError("bean.qty_of_sludge_dirty_oil", "Please enter positive value for Quantity of Sludge/ Dirty Oil");
					found = true;
				}
				else if(bean.getQty_of_sludge_dirty_oil().length() > 6)
				{
					addFieldError("bean.qty_of_sludge_dirty_oil", "Please enter maximum 6 digits for numeric value");
					found = true;
				}
        	}
			catch(Exception e){	
	        try {
				Double expDouble = Double.parseDouble(bean.getQty_of_sludge_dirty_oil());
				if(expDouble < 0.0)
				{
					addFieldError("bean.qty_of_sludge_dirty_oil", "Please enter positive value for Quantity of Sludge/ Dirty Oil");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = bean.getQty_of_sludge_dirty_oil().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
			        if (matcher.matches()) {
		            System.out.println("Matched");
			        } else {
		            System.out.println("Not Matched");
		            
		            addFieldError("bean.qty_of_sludge_dirty_oil","Please enter in \"xxxxxx.xx\" Format for Decimal value");
					found = true;				
		        	}
				}
				}catch(NumberFormatException ex)
				{
					addFieldError("bean.qty_of_sludge_dirty_oil", "Please enter a numeric value for Quantity of Sludge/ Dirty Oil");
					found = true;
				}
			}	
		}
		//'Quantity of Sludge/ Dirty Oil' Field validation ends
        
		/*if( bean.getQty_of_sludge_dirty_oil().isEmpty() == false || bean.getQty_of_sludge_dirty_oil().length() > 0)
		{
			 Iff 'qty_of_sludge_dirty_oil' is not an empty Field... 
			try
			{					
				Double.parseDouble(bean.getQty_of_sludge_dirty_oil());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.qty_of_sludge_dirty_oil","Quantity of Sludge/ Dirty Oil should be numeric.");
				found = true;			
			}
		}*/
		nan=false;
		if( bean.getBank_micr_code().isEmpty() == false || bean.getBank_micr_code().length() > 0)
		{
			/* Iff 'bank_micr_code' is not an empty Field... */
			try
			{					
				Integer.parseInt(bean.getBank_micr_code());
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("bean.bank_micr_code","Bank MICR Code should be numeric.");
				found = true;			
			}
		}
		
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Date and time of accident   <= Current Date */
		/* IGM Date Validation Starts*/
		
		Boolean emptyDateField =false, inValidDate = false;// Initialized flag variables to false.
		
		/* Achintya Start - 01022013; blocked the following validation as per mail request from Samya. 
		 * Type of Change: b) 'IGM Date' field should not be mandatory.
		 * 				   c) 'IGM Date' must accept future date.
         */
		
		/*if(bean.getIgm_dt_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getIgm_dt().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		 If 'IGM Date ' is less than or equal to Current Date
		if(inValidDate)
		{
			addFieldError("bean.igm_dt_s","IGM Date should be less than or equal to Current Date.");
			found = true;
		}*/
		
		/* Achintya End - 01022013 */
		
		/* IGM Date Validation Ends */

		emptyDateField = inValidDate = false;// Initialized flag variables to false.
		if(bean.getRot_dt_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getRot_dt().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		 /*If 'Rot Date ' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.rot_dt_s","Rotation Date should be less than or equal to Current Date.");
			found = true;
		}
		 /*Rot Date Validation Ends*/
		emptyDateField = inValidDate = false;// Initialized flag variables to false.		
		if(bean.getExpected_date_of_arrival_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{
					
			/*Date dt = ModelUtil.stringToDateTime(bean.getExpected_date_of_arrival_s());
			String s = ModelUtil.dateYYYYToString(bean.getExpected_date_of_arrival());
			Date d = ModelUtil.stringToDate(s);
			System.out.println("String To Date " + d);
			System.out.println("String To Date Time " + dt);
			System.out.println("Date YYYY To String " + s);*/
			//System.out.println("ETA " + bean.getExpected_date_of_arrival());
			//System.out.println("ETD " + bean.getExpected_date_of_departure());
			System.out.println("ETA " + bean.getExpected_date_of_arrival_s());
			System.out.println("ETD " + bean.getExpected_date_of_departure_s());
			Long etaMilli = bean.getExpected_date_of_arrival().getTime();
			Long etdMilli = bean.getExpected_date_of_departure().getTime();
			System.out.println("ETA Milli " + etaMilli);
			System.out.println("ETD Milli " + etdMilli);
			System.out.println((etaMilli==etdMilli));
			System.out.println(etaMilli.equals(etdMilli));
			if(etaMilli.equals(etdMilli)) {
				System.out.println("ETA and ETD cannot be same");
				addFieldError("bean.expected_date_of_arrival_s","ETA and ETD cannot be same time");
				found = true;
			}
			/*System.out.println("ETD " + bean.getExpected_date_of_departure_s());
			System.out.println(ModelUtil.stringToDateTimeHHMMSSYYYY(bean.getExpected_date_of_arrival_s()));*/
			//String eta1 = ModelUtil.stringToDateTime(bean.getExpected_date_of_arrival_s());
			//String eta2 = ModelUtil.stringToDateTimeHHMMSSYYYY(bean.getExpected_date_of_arrival_s());
			//String eta3 = ModelUtil.stringToDateTimeYYYY(bean.getExpected_date_of_arrival_s());
			//if(dt.compareTo(new Date()) < 0)
/*			 try {  
				
				String str_date="11-June-07";
			 	DateFormat formatter; 
			 	Date eta,etd ; 
			 	formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm");
			 	eta = formatter.parse(bean.getExpected_date_of_arrival_s());
			 	//eta = formatter.pa
			 	etd = formatter.parse(bean.getExpected_date_of_departure_s());
			 	System.out.println("ETA is " + eta );
			 	System.out.println("ETD is " + etd );
			 } catch (Exception e)
			   {e.printStackTrace();  }  */
			 if(bean.getExpected_date_of_arrival().compareTo(new Date()) < 0)
			 {
				inValidDate = true;
			 }
			/*String s= ModelUtil.dateYYYYToString(new Date());
			if (bean.getExpected_date_of_arrival().before(new Date()) ) {
				addFieldError("bean.expected_date_of_arrival_s","Expected Date Of Arrival must be Greater Than or Equal To Current Date Time");
				found = true;
			}*/
				
		}
		 /*If 'Expected Date Of Arrival ' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.expected_date_of_arrival_s","ETA must be greater than or equal to Current Date Time");
			found = true;
		}
		 /*Expected Date Of Arrival Validation Ends*/
		emptyDateField = inValidDate = false;// Initialized flag variables to false.			
		if(bean.getExpected_date_of_berthing_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getExpected_date_of_berthing().compareTo(new Date()) < 0)
			{
				inValidDate = true;
			}
		}
		 /*If 'Expected Date Of Berthing ' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.expected_date_of_berthing_s","EDB must be greater than or equal to Current Date Time");
			found = true;
		}
		 /*Expected Date Of Berthing Validation Ends*/
		emptyDateField = inValidDate = false;// Initialized flag variables to false.					
		if(bean.getExpected_date_of_departure_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(bean.getExpected_date_of_departure().compareTo(new Date()) < 0)
			{
				inValidDate = true;
			}
		}
		 /*If 'Expected Date Of departure ' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("bean.expected_date_of_departure_s","ETD must be greater than or equal to Current Date Time");
			found = true;
		}
		/* Expected Date Of departure Validation Ends*/
		
		@SuppressWarnings("rawtypes")
		ArrayList berthList = ControllerUtil.multiEntryCollectAll("BERTH_GRID",	request);// M.E. ************************
		if(berthList.size()==0)
		{
			try {
				ControllerUtil.setPageErrorMessage(request,"Can't save , atleast one Berth Detail entry in Berth tab is required ");
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		    found = true;
		}
		
		if (found) {
			if(pageName.equals("add"))
			{
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
			}
			else
			{
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}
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

	/*********************************************************************
	 * 
	 * Method Name: lookupBermanVcn Date of Creation: 25-APRIL-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/
	public String lookupBermanVcn(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		//String params = request.getParameter("paramLists");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
																.lookupBermanVcn(sesInfo.getUserInfo().getSelectedZoneID());
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, BermanVCNViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupShipAgentCd Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	/*public String lookupShipAgentCd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupShipAgentCd(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}*/

	/*********************************************************************
	 * 
	 * Method Name: lookupLineMloCd Date of Creation: 25-APRIL-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	/*public String lookupLineMloCd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupLineMloCd(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}*/

	/*********************************************************************
	 * 
	 * Method Name: lookupOwnerProtectingAgent Date of Creation: 25-APRIL-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params: javax.
	 * servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	 * ,Object Outputs: Object Purpose: To open lookup window
	 * 
	 ********************************************************************/

	public String lookupOwnerProtectingAgent(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupOwnerProtectingAgent(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupVesselType Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	/*public String lookupVesselType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		//String params = request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
														.lookupVesselType(null);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						VesselTypeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}*/

	/*********************************************************************
	 * 
	 * Method Name: lookupDetention Date of Creation: 25-APRIL-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/
	/*public String lookupPurposeOfVisitDocking(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupPurposeOfVisitDocking(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PoTabDet8025ViewEbean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}*/

	/*********************************************************************
	 * 
	 * Method Name: lookupNextPortOfCall Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupNextPortOfCall(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupNextPortOfCall(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	public String lookupAutoNextPortOfCall(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoNextPortOfCall(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	// Priyanka Starts as per instruction f suvashis da @ 09.04.2013 : ends//
	public String lookupPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupPort(null));
		return "ajaxReturn";
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupDestinationPort Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupDestinationPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupDestinationPort(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	public String lookupAutoDestinationPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoDestinationPort(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupReasonOfReEnter Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupReasonOfReEnter(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupReasonOfReEnter(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PoTabDet8025ViewEbean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupLocationCd Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/
	/// Lookup modified by Prosenjit on 8.10.2012,as instructed by Suvashis da.
	public String lookupLocationCd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		//String params = request.getParameter("paramLists");
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
													.lookupLocationCd(null);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupChaCode Date of Creation: 25-APRIL-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupChaCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupChaCode(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupIeCode Date of Creation: 25-APRIL-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupIeCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupIeCode(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupPartyNmResForWreckageRemo Date of Creation:
	 * 25-APRIL-2012 Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupPartyNmResForWreckageRemo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupPartyNmResForWreckageRemo(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupPortCodeVesselLastInspect Date of Creation:
	 * 25-APRIL-2012 Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupPortCodeVesselLastInspect(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupPortCodeVesselLastInspect(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupPortCode Date of Creation: 25-APRIL-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupPortCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupPortCode(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupAgentCd Date of Creation: 25-APRIL-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupAgentCd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupAgentCd(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupOriginCountryCd Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/
	public String lookupOriginCountryCd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupOriginCountryCd(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CountryEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupTransPortCd Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupTransPortCd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupTransPortCd(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	// Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : starts//
	
		public String lookupAutoTransPortCd(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			
			ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoTransPortCd(new String[]{"port_nm",request.getParameter("term")+"%"}));
			return "ajaxReturn";
		}
		
	// Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : ends//

	/*********************************************************************
	 * 
	 * Method Name: lookupCargoDest Date of Creation: 25-APRIL-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupCargoDest(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupCargoDest(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	// Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : starts//
	
	public String lookupAutoCargoDest(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.lookupAutoCargoDest(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	// Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : ends//
	
	/*********************************************************************
	 * 
	 * Method Name: lookupCargoType Date of Creation: 25-APRIL-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/
	public String lookupCargoType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupCargoType(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PoTabDet7085ViewEbean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupContAgentCd Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupContAgentCd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupContAgentCd(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupCountryOfOrigin Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupCountryOfOrigin(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupCountryOfOrigin(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						CountryEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupTranshipmentPort Date of Creation: 25-APRIL-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/

	public String lookupTranshipmentPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupTranshipmentPort(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupContDestination Date of Creation: 25-APRIL-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open lookup window
	 * 
	 ********************************************************************/
	public String lookupContDestination(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String params = request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote
				.lookupContDestination(params);
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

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

		berthBean = ((BermanApplicationAction) actn).getBerthBean();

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

		((BermanApplicationAction) actn).setBerthBean(null);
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
				((BermanApplicationAction) actn).getBerthBean(), "BERTH_GRID",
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

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,	otherEbeanClassName);
		
		/*if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}*/
		
		// Added for View-mode by Prosenjit on 18.12.2012.
		BermanApplicationHdrEBean berman = (BermanApplicationHdrEBean)((BermanApplicationAction)actn).getBean();
				
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else if( berman.getStatus_flag()!= null )
		{
			if(berman.getStatus_flag().equalsIgnoreCase("D")){
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);	
			}
			return ControllerUtil.multiEntryGetForward(request);
		}
		else{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
				return ControllerUtil.multiEntrySetForward(request, "edit");
		}		
		// Endof addition by Prosenjit.

		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridDeleteBerth Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data is deleted from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridDeleteBerth(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntryDelete(actn, BerthDetailsDtlEBean.class,
				"BERTH_GRID", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");

		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			ret = objLocalRemote.deleteBerth(pkValArry);
		}
		if (ret == null) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Berth Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Berth Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Berth Details");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}

		ControllerUtil.setActiveTag(request, "1");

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
		ArrayList berthList = ControllerUtil.multiEntryCollectAll("BERTH_GRID",	request);// M.E. ************************
		boolean found = false,nan;

		if (actn != null) {
			berthBean = ((BermanApplicationAction) actn).getBerthBean();
		}
		
		if(berthList.size()<=1)
		{
					if (berthBean.getLocation_cd() == null || berthBean.getLocation_cd().equals("") || berthBean.getLocation_cd().length() <= 0) 
					{
						addFieldError("berthBean.location_cd","Specific Berth is required");
						found = true;
					}
					nan=false;
					/*if( berthBean.getSide().isEmpty() == false || berthBean.getSide().length() > 0)
					{
						 Iff 'Side' is not an empty Field... 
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
					}*/
		}
		else{
			try {
				ControllerUtil.setPageErrorMessage(request, "Only one Berth data entry is allowed");
				ControllerUtil.setActiveTag(request, "0");
				found = true;
			  } catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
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

		grabBean = ((BermanApplicationAction) actn).getGrabBean();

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

		((BermanApplicationAction) actn).setGrabBean(null);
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
				((BermanApplicationAction) actn).getGrabBean(), "GRAB_GRID",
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

		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		
		/*if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}*/
		
		// Added for View-mode by Prosenjit on 18.12.2012.
		BermanApplicationHdrEBean berman = (BermanApplicationHdrEBean)((BermanApplicationAction)actn).getBean();
				
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else if( berman.getStatus_flag()!= null )
		{
			if(berman.getStatus_flag().equalsIgnoreCase("D")){
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);	
			}
			return ControllerUtil.multiEntryGetForward(request);
		}
		else{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
				return ControllerUtil.multiEntrySetForward(request, "edit");
		}
		
		// Endof addition by Prosenjit.

		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridDeleteGrab Date of Creation: 03-MAY-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data is deleted from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridDeleteGrab(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntryDelete(actn, GrabDetailsDtlEBean.class,
				"GRAB_GRID", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");

		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			ret = objLocalRemote.deleteGrab(pkValArry);
		}
		if (ret == null) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Grab Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Grab Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Grab Details");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}

		ControllerUtil.setActiveTag(request, "2");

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
			grabBean = ((BermanApplicationAction) actn).getGrabBean();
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
				Integer var = Integer.parseInt(grabBean.getRecord_number());
				if(var<0) {
					addFieldError("grabBean.record_number","Please enter a positive value for Record Number");
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("grabBean.record_number","Record Number should be numeric.");
				found = true;			
			}
		}
		nan=false;
		//'Grab Capacity' Field Validation Starts
        if( grabBean.getGrab_capacity() != null && grabBean.getGrab_capacity().trim().length() > 0  ) {
        	try {
				Long var = Long.parseLong(grabBean.getGrab_capacity());
				if(var < 0)
				{
					addFieldError("grabBean.grab_capacity", "Please enter positive value for Grab Capacity");
					found = true;
				}
				else if(grabBean.getGrab_capacity().length() > 6)
				{
					addFieldError("grabBean.grab_capacity", "Please Enter maximum 6 digits for numeric value");
					found = true;
				}
        	}
			catch(Exception e){	
	        try {
				Double expDouble = Double.parseDouble(grabBean.getGrab_capacity());
				if(expDouble < 0.0)
				{
					addFieldError("grabBean.grab_capacity", "Please enter positive value for Grab Capacity");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = grabBean.getGrab_capacity().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
			        if (matcher.matches()) {
		            System.out.println("Matched");
			        } else {
		            System.out.println("Not Matched");
		            
		            addFieldError("grabBean.grab_capacity","Please enter in \"xxxxxx.xx\" Format for Decimal value");
					found = true;				
		        	}
				}
				}catch(NumberFormatException ex)
				{
					addFieldError("grabBean.grab_capacity", "Please enter a numeric value for Grab Capacity");
					found = true;
				}
			}	
		}
        //Grab Capacity Field Validation Ends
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

		consigneeBean = ((BermanApplicationAction) actn).getConsigneeBean();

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

		((BermanApplicationAction) actn).setConsigneeBean(null);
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
				((BermanApplicationAction) actn).getConsigneeBean(),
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

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,	otherEbeanClassName);
		
		/*if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}*/
		
		// Added for View-mode by Prosenjit on 18.12.2012.
		BermanApplicationHdrEBean berman = (BermanApplicationHdrEBean)((BermanApplicationAction)actn).getBean();
				
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else if( berman.getStatus_flag()!= null )
		{
			if(berman.getStatus_flag().equalsIgnoreCase("D")){
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);	
			}
			return ControllerUtil.multiEntryGetForward(request);
		}
		else{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
				return ControllerUtil.multiEntrySetForward(request, "edit");
		}
		
		// Endof addition by Prosenjit.
		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridDeleteConsignee Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data is deleted from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridDeleteConsignee(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntryDelete(actn, ConsigneeDetailsDtlEBean.class,
				"CONSIGNEE_GRID", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");

		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			ret = objLocalRemote.deleteConsignee(pkValArry);
		}
		if (ret == null) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Consignee Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Consignee Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Consignee Details");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}

		ControllerUtil.setActiveTag(request, "3");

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
			consigneeBean = ((BermanApplicationAction) actn).getConsigneeBean();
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
				Integer var = Integer.parseInt(consigneeBean.getAdv_charges_amt());
				if(var<0) {
					addFieldError("consigneeBean.adv_charges_amt","Please enter a positive value for Advance Charges Amount");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("consigneeBean.adv_charges_amt","Advance Charges Amount should be numeric.");
				found = true;			
			}
		}
		
		//'Grab Capacity' Field Validation Starts
        if( grabBean.getGrab_capacity() != null && grabBean.getGrab_capacity().trim().length() > 0  ) {
        	try {
				Long var = Long.parseLong(grabBean.getGrab_capacity());
				if(var < 0)
				{
					addFieldError("grabBean.grab_capacity", "Please enter positive value for Grab Capacity");
					found = true;
				}
				else if(grabBean.getGrab_capacity().length() > 6)
				{
					addFieldError("grabBean.grab_capacity", "Please Enter maximum 6 digits for numeric value");
					found = true;
				}
        	}
			catch(Exception e){	
	        try {
				Double expDouble = Double.parseDouble(grabBean.getGrab_capacity());
				if(expDouble < 0.0)
				{
					addFieldError("grabBean.grab_capacity", "Please enter positive value for Grab Capacity");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = grabBean.getGrab_capacity().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
			        if (matcher.matches()) {
		            System.out.println("Matched");
			        } else {
		            System.out.println("Not Matched");
		            
		            addFieldError("grabBean.grab_capacity","Please enter in \"xxxxxx.xx\" Format for Decimal value");
					found = true;				
		        	}
				}
				}catch(NumberFormatException ex)
				{
					addFieldError("grabBean.grab_capacity", "Please enter a numeric value for Grab Capacity");
					found = true;
				}
			}	
		}
        //Grab Capacity Field Validation Ends
        
		/* ***********************************
		 * Date Field Validation Starts 
		 * *********************************** */
		
		/* Validation Logic:: 
		 * Date and time of accident   <= Current Date */
		/* Receipt Date Validation Starts*/
		Boolean emptyDateField =false, inValidDate = false;// Initialized flag variables to false.
				
		if(consigneeBean.getReceipt_date_s().isEmpty())
		{
			emptyDateField = true;
		}
		else
		{				
			if(consigneeBean.getReceipt_date().compareTo(new Date()) > 0)
			{
				inValidDate = true;
			}
		}
		/* If 'Receipt Date ' is less than or equal to Current Date*/
		if(inValidDate)
		{
			addFieldError("consigneeBean.receipt_date_s","Receipt Date should be less than or equal to Current Date.");
			found = true;
		}
		
		/* Receipt Date Validation Ends*/
		/* ***********************************
		 * Date Field Validation Ends 
		 * ************************************/
		if (found) {
			
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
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

		accBean = ((BermanApplicationAction) actn).getAccBean();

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

		((BermanApplicationAction) actn).setAccBean(null);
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
				((BermanApplicationAction) actn).getAccBean(), "ACCIDENT_GRID",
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

		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		
		// Added for View-mode by Prosenjit on 18.12.2012.
		BermanApplicationHdrEBean berman = (BermanApplicationHdrEBean)((BermanApplicationAction)actn).getBean();
				
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else if( berman.getStatus_flag()!= null )
		{
			if(berman.getStatus_flag().equalsIgnoreCase("D")){
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);	
			}
			return ControllerUtil.multiEntryGetForward(request);
		}
		else{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
				return ControllerUtil.multiEntrySetForward(request, "edit");
		}
		
		// Endof addition by Prosenjit.

		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridDeleteAccident Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data is deleted from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridDeleteAccident(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntryDelete(actn, AccidentDetailsDtlEBean.class,
				"ACCIDENT_GRID", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");

		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			ret = objLocalRemote.deleteAccident(pkValArry);
		}
		if (ret == null) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Accident Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Accident Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Accident Details");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}

		ControllerUtil.setActiveTag(request, "4");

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
			accBean = ((BermanApplicationAction) actn).getAccBean();
		}
		if (accBean.getDate_and_time_of_accident_s() == null || accBean.getDate_and_time_of_accident_s().equals("") || ((CharSequence) accBean.getDate_and_time_of_accident_s()).length() <= 0) 
		{
			addFieldError("accBean.date_and_time_of_accident_s","Date & Time of Accident is required"); 
			found = true;
		}
		if (accBean.getDetails_of_accident() == null || accBean.getDetails_of_accident().equals("") || accBean.getDetails_of_accident().length() <= 0) 
		{
			addFieldError("accBean.details_of_accident","Accident Details is required"); 
			found = true;
		}
		if (accBean.getParty_nm_res_for_wreckage_remo() == null || accBean.getParty_nm_res_for_wreckage_remo().equals("") || accBean.getParty_nm_res_for_wreckage_remo().length() <= 0) 
		{
			addFieldError("accBean.party_nm_res_for_wreckage_remo","Wreckage Removal Responsible Party Name is required"); 
			found = true;
		}
		if (accBean.getPort_code_vessel_last_inspect() == null || accBean.getPort_code_vessel_last_inspect().equals("") || accBean.getPort_code_vessel_last_inspect().length() <= 0) 
		{
			addFieldError("accBean.port_code_vessel_last_inspect","Vessel Last Inspected Port Is Required"); 
			found = true;
		}
		nan=false;
		if( accBean.getRec_no().isEmpty() == false || accBean.getRec_no().length() > 0)
		{
			/* Iff 'Rec_no' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(accBean.getRec_no());
				if(var<0) {
					addFieldError("accBean.rec_no","Please enter a positive value for Record Number");
					found = true;
				}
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
			addFieldError("accBean.date_and_time_of_accident_s","Date & time of accident should be less than or equal to Current Date.");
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

		vesselBean = ((BermanApplicationAction) actn).getVesselBean();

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

		((BermanApplicationAction) actn).setVesselBean(null);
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
				((BermanApplicationAction) actn).getVesselBean(),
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

		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
 
		/*if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}*/
		// Added for View-mode by Prosenjit on 18.12.2012.
				BermanApplicationHdrEBean berman = (BermanApplicationHdrEBean)((BermanApplicationAction)actn).getBean();
						
				if(ControllerUtil.multiEntryGetForward(request).equals("add"))
				{
					ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				}
				else if( berman.getStatus_flag()!= null )
				{
					if(berman.getStatus_flag().equalsIgnoreCase("D")){
						ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
						ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);	
					}
					return ControllerUtil.multiEntryGetForward(request);
				}
				else{
						ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
						ControllerUtil.enableViewMode(request);	
						ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
						return ControllerUtil.multiEntrySetForward(request, "edit");
				}
				
		// Endof addition by Prosenjit.
		
		
		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridDeleteVesselRoute Date of Creation: 03-MAY-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data is deleted from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridDeleteVesselRoute(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntryDelete(actn, VesselRouteDetailsDtlEBean.class,
				"VESSEL_GRID", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");

		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			ret = objLocalRemote.deleteVessel(pkValArry);
		}
		if (ret == null) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Vessel Route Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Vessel Route Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Vessel Route Details");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}

		ControllerUtil.setActiveTag(request, "5");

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
			vesselBean = ((BermanApplicationAction) actn).getVesselBean();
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
				Integer var = Integer.parseInt(vesselBean.getAct_visit_seq_no());
				if(var<0) {
					addFieldError("vesselBean.act_visit_seq_no","Please enter a positive value for Actual Visit Sequence No");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("vesselBean.act_visit_seq_no","Actual Visit Sequence No should be numeric.");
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

		cargoSummeryBean = ((BermanApplicationAction) actn)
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

		((BermanApplicationAction) actn).setCargoSummeryBean(null);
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
				((BermanApplicationAction) actn).getCargoSummeryBean(),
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

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,	otherEbeanClassName);
		
		/*if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}*/
		
		// Added for View-mode by Prosenjit on 18.12.2012.
		BermanApplicationHdrEBean berman = (BermanApplicationHdrEBean)((BermanApplicationAction)actn).getBean();
				
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else if( berman.getStatus_flag()!= null )
		{
			if(berman.getStatus_flag().equalsIgnoreCase("D")){
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);	
			}
			return ControllerUtil.multiEntryGetForward(request);
		}
		else{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
				return ControllerUtil.multiEntrySetForward(request, "edit");
		}
		
		// Endof addition by Prosenjit.
		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridDeleteCargoSummery Date of Creation: 03-MAY-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data is deleted from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridDeleteCargoSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntryDelete(actn,
				CargoSummeryDetailsDtlEBean.class, "CARGOSUMMERY_GRID", "bean",
				request);// M.E.
		String strPKs = (String) request.getParameter("pk");

		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			ret = objLocalRemote.deleteCargoSummery(pkValArry);
		}
		if (ret == null) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Cargo Summary Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Cargo Summary Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {
			ArrayList al = new ArrayList();
			//al.add("Cannot Deleted Record");
			al.add("Cannot Delete Cargo Summary Details");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}

		ControllerUtil.setActiveTag(request, "6");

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
			cargoSummeryBean = ((BermanApplicationAction) actn)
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
		//'Cargo Tonnage' Field Validation Starts	
        if( cargoSummeryBean.getTot_car_tonn() != null && cargoSummeryBean.getTot_car_tonn().trim().length() > 0  )  //|| !bean.getExpected_draft().equals("")
		{
        	try {
				Long var = Long.parseLong(cargoSummeryBean.getTot_car_tonn());
				if(var < 0)
				{
					addFieldError("cargoSummeryBean.tot_car_tonn", "Please enter a positive value for Total Cargo Tonnage");
					found = true;
				}
				else if(cargoSummeryBean.getTot_car_tonn().length() > 9)
				{
					addFieldError("cargoSummeryBean.tot_car_tonn", "Please enter maximum 9 digits for numeric value");
					found = true;
				}
        	}
			catch(Exception e){	
	        try {
				Double expDouble = Double.parseDouble(cargoSummeryBean.getTot_car_tonn());
				if(expDouble < 0.0)
				{
					addFieldError("cargoSummeryBean.tot_car_tonn", "Please enter a positive value for Total Cargo Tonnage");
					found = true;
				}
				else
				{
					String rgString = "^[0-9]{1,8}+(\\.[0-9]{1,2})?$";
					CharSequence inputStr = cargoSummeryBean.getTot_car_tonn().toString();
			        //CharSequence inputStr = "write your input string that need to be validated";
			        Pattern pattern = Pattern.compile(rgString);
			        Matcher matcher = null;
			        matcher = pattern.matcher(inputStr);
		        
			        if (matcher.matches()) {
		            System.out.println("Matched");
			        } else {
		            System.out.println("Not Matched");
		            
		            addFieldError("cargoSummeryBean.tot_car_tonn","Please enter in \"xxxxxxxxx.xx\" Format for Decimal value");
					found = true;				
		        	}
				}
				}catch(NumberFormatException ex)
				{
					addFieldError("cargoSummeryBean.tot_car_tonn", "Please enter a numeric value for Total Cargo Tonnage");
					found = true;
				}
			}	
		}
        
         //'Cargo Tonnage' Field validation ends 
		/*if( cargoSummeryBean.getTot_car_tonn().isEmpty() == false || cargoSummeryBean.getTot_car_tonn().length() > 0)
		{
			 Iff 'Tot_car_tonn' is not an empty Field... 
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
				addFieldError("cargoSummeryBean.tot_car_tonn","Total cargo tonnage should be numeric.");
				found = true;			
			}
		}*/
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
	* Method Name:			openDofD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				child settings from parent link 
	* 
	* This code is added for architectural change
	********************************************************************/
	public void openDofD(HttpServletRequest request,
            HttpServletResponse response, Object actn) throws Exception
    {  
       
        Object headerBean = ((BermanApplicationAction) actn).getBean();
        request.getSession().setAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN", headerBean);
        String lpk = request.getParameter("lpk");
        String pk = request.getParameter("pk");
        response.sendRedirect("BermanApplicationDODAction?task=openDofD&lpk="+lpk+"&pk="+pk+"");
    }
	
	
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
		BermanApplicationHdrEBean header = (BermanApplicationHdrEBean) obArr[0]; /*This code is added for architectural change*/
		/*BermanApplicationHdrEBean header = ((BermanApplicationAction) obArr[0]).getBean();*/
		header.setCargoSummeryDetails(cargoSummeryList);

		((BermanApplicationAction) actn).setBean(header);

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
		return forwdName;// M.E.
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

		containerSummeryBean = ((BermanApplicationAction) actn)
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

		((BermanApplicationAction) actn).setContainerSummeryBean(null);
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
				((BermanApplicationAction) actn).getContainerSummeryBean(),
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

		ControllerUtil.multiEntryRefreshData(request, otherGridIds,	otherEbeanClassName);
		
		/*if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}*/
		
		// Added for View-mode by Prosenjit on 18.12.2012.
		BermanApplicationHdrEBean berman = (BermanApplicationHdrEBean)((BermanApplicationAction)actn).getBean();
				
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else if( berman.getStatus_flag()!= null )
		{
			if(berman.getStatus_flag().equalsIgnoreCase("D")){
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);	
			}
			return ControllerUtil.multiEntryGetForward(request);
		}
		else{
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.enableViewMode(request);	
				ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
				return ControllerUtil.multiEntrySetForward(request, "edit");
		}
		
		// Endof addition by Prosenjit.
		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridDeleteContainerSummery Date of Creation: 03-MAY-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data is deleted from grid on Conventional Cargo page
	 * 
	 ********************************************************************/

	public String onGridDeleteContainerSummery(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntryDelete(actn,
				ContainerSummeryDetailsDtlEBean.class, "CONTAINERSUMMERY_GRID",
				"bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");

		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret = null;
		if (pkValArry.length > 0) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			ret = objLocalRemote.deleteContainerSummery(pkValArry);
		}
		if (ret == null) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Container Summary Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);
		} else if (((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			//al.add("Record Deleted Successfully");
			al.add("Container Summary Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Container Summary");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}

		ControllerUtil.setActiveTag(request, "7");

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
			containerSummeryBean = ((BermanApplicationAction) actn)
					.getContainerSummeryBean();
		}
		if (containerSummeryBean.getImp_exp_trns_flg() == null || containerSummeryBean.getImp_exp_trns_flg().equals("") || containerSummeryBean.getImp_exp_trns_flg().length() <= 0) 
		{
			addFieldError("containerSummeryBean.imp_exp_trns_flg","Import/ Export/ Transshipment Flag is required");
			found = true;
		}
		if (containerSummeryBean.getTot_cont_tonn() == null || containerSummeryBean.getTot_cont_tonn().equals("") || containerSummeryBean.getTot_cont_tonn().length() <= 0) 
		{
			addFieldError("containerSummeryBean.tot_cont_tonn","Total Container Tonnage is required");
			found = true;
		}
		nan=false;
		if( containerSummeryBean.getTot_cont_tonn().isEmpty() == false || containerSummeryBean.getTot_cont_tonn().length() > 0)
		{
			/* Iff 'Tot_cont_tonn' is not an empty Field... */
			try
			{					
				//Integer.parseInt(containerSummeryBean.getTot_cont_tonn());
				Long var = Long.parseLong(containerSummeryBean.getTot_cont_tonn());
				if(var<0) {
					addFieldError("containerSummeryBean.tot_cont_tonn","Please enter a positive value for Total Container Tonnage");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.tot_cont_tonn","Total Container Tonnage should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_tues().isEmpty() == false || containerSummeryBean.getNo_of_tues().length() > 0)
		{
			/* Iff 'No_of_tues' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(containerSummeryBean.getNo_of_tues());
				if(var<0) {
					addFieldError("containerSummeryBean.no_of_tues","Please enter a positive value for No of TUES");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_tues","No of TUES should be numeric.");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_20ft_emt().isEmpty() == false || containerSummeryBean.getNo_of_20ft_emt().length() > 0)
		{
			/* Iff 'No_of_20ft_emt' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(containerSummeryBean.getNo_of_20ft_emt());
				if(var<0) {
					addFieldError("containerSummeryBean.no_of_20ft_emt","Please enter a positive value for No of 20ft Empty Container");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_20ft_emt","	No of 20ft Empty Container should be numeric");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_20ft_load().isEmpty() == false || containerSummeryBean.getNo_of_20ft_load().length() > 0)
		{
			/* Iff 'No_of_20ft_load' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(containerSummeryBean.getNo_of_20ft_load());
				if(var<0) {
					addFieldError("containerSummeryBean.no_of_20ft_load","Please enter a positive value for No of 20ft Loaded Container");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_20ft_load","No of 20ft Loaded Container should be numeric");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_40ft_emt().isEmpty() == false || containerSummeryBean.getNo_of_40ft_emt().length() > 0)
		{
			/* Iff 'No_of_40ft_emt' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(containerSummeryBean.getNo_of_40ft_emt());
				if(var<0) {
					addFieldError("containerSummeryBean.no_of_40ft_emt","Please enter a positive value for No of 40ft Empty Container");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_40ft_emt","No of 40ft Empty Container should be numeric");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_40ft_load().isEmpty() == false || containerSummeryBean.getNo_of_40ft_load().length() > 0)
		{
			/* Iff 'No_of_40ft_load' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(containerSummeryBean.getNo_of_40ft_load());
				if(var<0) {
					addFieldError("containerSummeryBean.no_of_40ft_load","Please enter a positive value for No of 40ft Loaded Container");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_40ft_load","No of 40ft Loaded Container should be numeric");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_oth_emt_cont().isEmpty() == false || containerSummeryBean.getNo_of_oth_emt_cont().length() > 0)
		{
			/* Iff 'No_of_oth_emt_cont' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(containerSummeryBean.getNo_of_oth_emt_cont());
				if(var<0) {
					addFieldError("containerSummeryBean.no_of_oth_emt_cont","Please enter a positive value for No of Other Empty Container");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_oth_emt_cont","	No of Other Empty Container should be numeric");
				found = true;			
			}
		}
		nan=false;
		if( containerSummeryBean.getNo_of_oth_load_cont().isEmpty() == false || containerSummeryBean.getNo_of_oth_load_cont().length() > 0)
		{
			/* Iff 'No_of_oth_load_cont' is not an empty Field... */
			try
			{					
				Integer var = Integer.parseInt(containerSummeryBean.getNo_of_oth_load_cont());
				if(var<0) {
					addFieldError("containerSummeryBean.no_of_oth_load_cont","Please enter a positive value for No of Other Loaded Container");
					found = true;
				}
			}
			catch(Exception ne)
			{
				nan = true;
			}
			if(nan)
			{
				addFieldError("containerSummeryBean.no_of_oth_load_cont","No of Other Loaded Container should be numeric");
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
			bean = ((BermanApplicationAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.upload(bean);
		
		if (((String[])ret)[0].equals("success")) {
			//Procedure Call
//			Object ret1 = procCall();		/* procedure is called from SBean on 29.11.2012. */
//			if (((String[])ret)[0].equals("success")) {
				System.out.println("****procedure called successfully****");
				ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully ");
				ControllerUtil.setPageName(request, SHOW_PAGE_NAME); // Priyanka Added
//			}
			//Procedure Call
			//ControllerUtil.setPageSuccessMessage(request,"Uploaded Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME); // Priyanka Added
			return "upload";
		}
		
		((BermanApplicationAction) actn).setBean(null);
		return show(request,response,actn);
	}
	/*********************************************************************
	*
	* Method Name:			procCall
	* Date of Creation:		24-MAY-2012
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
				cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('BERMAN')}");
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
}
