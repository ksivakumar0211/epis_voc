package controller.vessel.transaction.endorsement;

import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.ServiceReqViewEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.rate.RateEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.transaction.endorsement.EndorsementDtailEBean;
import model.vessel.transaction.endorsement.EndorsementDtlOfDtlEBean;
import model.vessel.transaction.endorsement.EndorsementHeaderEBean;
import model.vessel.transaction.endorsement.IEndorsementSBeanGeneric;
import model.vessel.transaction.vesselEndorsement.IVesselEndorsementSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class EndorsementAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	//************************************BIRTH HIRE************************************************************
			private static final String SHOW_PAGE_NAME_BERTHHIRE = "Vessel.Transaction.Berth Hire.Endorsement";
			private static final String EDIT_PAGE_NAME_BERTHHIRE = "Vessel.Transaction.Berth Hire Endorsement.Edit";
	//**********************************************************************************************************
	//************************************ANCHORAGE************************************************************
			private static final String SHOW_PAGE_NAME_ANCHORAGE= "Vessel.Transaction.Anchorage Operation.Endorsement";
			private static final String EDIT_PAGE_NAME_ANCHORAGE = "Vessel.Transaction.Anchorage Operation Endorsement.Edit";
	//************************************PILOTAGE************************************************************
			private static final String SHOW_PAGE_NAME_PILOTAGE = "Vessel.Transaction.Pilotage.Endorsement";
			private static final String EDIT_PAGE_NAME_PILOTAGE = "Vessel.Transaction.Pilotage Endorsement.Edit";
		
	//************************************PORT DUES************************************************************
			private static final String SHOW_PAGE_NAME_PORTDUES= "Vessel.Transaction.Port Dues.Endorsement";
			private static final String EDIT_PAGE_NAME_PORTDUES = "Vessel.Transaction.Port Dues Endorsement.Edit";
			
	//************************************TUG HIRE************************************************************
			private static final String SHOW_PAGE_NAME_TUGHIRE= "Vessel.Transaction.Tug Hire.Endorsement";
			private static final String EDIT_PAGE_NAME_TUGHIRE = "Vessel.Transaction.Tug Hire Endorsement.Edit";
	//************************************WATER SUPPLY************************************************************
			private static final String SHOW_PAGE_NAME_WATERSUPPLY= "Vessel.Transaction.Water Supply.Endorsement";
			private static final String EDIT_PAGE_NAME_WATERSUPPLY = "Vessel.Transaction.Water Supply Endorsement.Edit";
	//************************************PILOTAGE************************************************************
			private static final String SHOW_PAGE_NAME_MISCPILOTAGE = "Vessel.Transaction.Miscellaneous Pilotage.Endorsement";
			private static final String EDIT_PAGE_NAME_MISCPILOTAGE = "Vessel.Transaction.Miscellaneous Pilotage Endorsement.Edit";
			
			
//******************************************************
	IEndorsementSBeanGeneric objLocalRemote = null;
	IVesselEndorsementSBeanGeneric objLocalRemote1 = null;

	EndorsementHeaderEBean bean;
	EndorsementDtailEBean dtlBean;
	private ArrayList<CntCombo> vslOppTypeCmb;
	private ArrayList<CntCombo> berthingTypeCmb;
	private ArrayList<CntCombo> berthingInOutCmb;
	private ArrayList<CntCombo> harbourTugCmb;
	private ArrayList<CntCombo> harbourTypeCmb;
	private String uom;
	private boolean lessThanSysdate;
	private boolean lessThanStartDate;
	private boolean startDateRequired;
	private boolean endDateRequired;
	@SuppressWarnings("unused")
	private boolean endDateLessEqETD;
	@SuppressWarnings("unused")
	private boolean startDateGetEqETA;

	public EndorsementAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
		objLocalRemote1 = getSBean1();
	}

	/*********************************************************************
	 * 
	 * Method Name: populateDropDown Date of Creation: 22-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params: N/A Outputs: java.lang.String
	 * Purpose: Populates the drop down list
	 * 
	 ********************************************************************/

	public String populateDropDown() {
		vslOppTypeCmb = new ArrayList<CntCombo>();
		vslOppTypeCmb.add(new CntCombo("G", "General"));
		vslOppTypeCmb.add(new CntCombo("B", "Ballast"));
		vslOppTypeCmb.add(new CntCombo("U", "Reship/Unship/Repair"));

		berthingTypeCmb = new ArrayList<CntCombo>();
		berthingTypeCmb.add(new CntCombo("D", ""));
		berthingTypeCmb.add(new CntCombo("N", "Normal"));
		berthingTypeCmb.add(new CntCombo("P", "Priority"));
		berthingTypeCmb.add(new CntCombo("O", "Ousting Priority"));

		berthingInOutCmb = new ArrayList<CntCombo>();
		berthingInOutCmb.add(new CntCombo("I", "Inside"));
		berthingInOutCmb.add(new CntCombo("O", "Outside"));

		harbourTugCmb = new ArrayList<CntCombo>();
		harbourTugCmb.add(new CntCombo("D", ""));
		harbourTugCmb.add(new CntCombo("Y",
				"Harbour tugs of more than 10 Ton Bollard Pull"));
		harbourTugCmb.add(new CntCombo("N", "Other Tug/Craft"));

		harbourTypeCmb = new ArrayList<CntCombo>();
		harbourTypeCmb.add(new CntCombo("", ""));
		harbourTypeCmb.add(new CntCombo("I", "Inside"));
		harbourTypeCmb.add(new CntCombo("O", "Outside"));

		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: getSBean Date of Creation: 22-JUNE-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params: N/A Outputs:
	 * model.vessel.transaction.servicePlan.IServicePlanSBeanGeneric Purpose: To
	 * get the instance of the session bean
	 * 
	 ********************************************************************/

	private IEndorsementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ActualServiceEndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IEndorsementSBeanGeneric) obj;
	}
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselEndorsementSBeanGeneric getSBean1() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselEndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselEndorsementSBeanGeneric) obj;
	}
	/*********************************************************************
	 * 
	 * Method Name: execute Date of Creation: 22-JUNE-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse Outputs: java.lang.String Purpose:
	 * executes when no task is specified
	 * 
	 ********************************************************************/
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		System.out
				.println("********************IN Execute of EndorsementAction******************************");
		HttpSession session = request.getSession();
		session.setAttribute("HIDDEN", "false");
		// TODO Auto-generated method stub
		return null;
	}
	
	
	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------SHOW START-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	//**********************************************************************************
	//****************************berthHireShow*****************************************
	//**********************************************************************************

	public String berthHireShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		 String msg = request.getParameter("msg");
		 String errmsg = request.getParameter("errmsg");
		 if(msg==null && errmsg==null)
		 {
			 ControllerUtil.setPageSuccessMessage(request,"");
		 }
		 else if(msg!=null && errmsg==null)
		 {
			 ControllerUtil.setPageSuccessMessage(request,msg);
		 }
		 else if(errmsg!=null && msg==null)
		 {
			 ControllerUtil.setPageErrorMessage(request, errmsg);
		 }
		 
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_BERTHHIRE);
		return "berthHireShow";
	}
	
	
		//**********************************************************************************
		//****************************anchorageOperationShow*****************************************
		//**********************************************************************************

		public String anchorageOperationShow(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
            
			String msg = request.getParameter("msg");
			 String errmsg = request.getParameter("errmsg");
			 if(msg==null && errmsg==null)
			 {
				 ControllerUtil.setPageSuccessMessage(request,"");
			 }
			 else if(msg!=null && errmsg==null)
			 {
				 ControllerUtil.setPageSuccessMessage(request,msg);
			 }
			 else if(errmsg!=null && msg==null)
			 {
				 ControllerUtil.setPageErrorMessage(request, errmsg);
			 }
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME_ANCHORAGE);
			return "anchorageOperationShow";
		}
	
	//**********************************************************************************
	//****************************pilotageShow*****************************************
	//**********************************************************************************
	
	public String pilotageShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
        
		String msg = request.getParameter("msg");
		 String errmsg = request.getParameter("errmsg");
		 if(msg==null && errmsg==null)
		 {
			 ControllerUtil.setPageSuccessMessage(request,"");
		 }
		 else if(msg!=null && errmsg==null)
		 {
			 ControllerUtil.setPageSuccessMessage(request,msg);
		 }
		 else if(errmsg!=null && msg==null)
		 {
			 ControllerUtil.setPageErrorMessage(request, errmsg);
		 }
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_PILOTAGE);
		return "pilotageShow";
	}
	
	

	//**********************************************************************************
	//****************************portDuesShow*****************************************
	//**********************************************************************************

	public String portDuesShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
        
		 String msg = request.getParameter("msg");
		 String errmsg = request.getParameter("errmsg");
		 if(msg==null && errmsg==null)
		 {
			 ControllerUtil.setPageSuccessMessage(request,"");
		 }
		 else if(msg!=null && errmsg==null)
		 {
			 ControllerUtil.setPageSuccessMessage(request,msg);
		 }
		 else if(errmsg!=null && msg==null)
		 {
			 ControllerUtil.setPageErrorMessage(request, errmsg);
		 }
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_PORTDUES);
		return "portDuesShow";
	}
		//**********************************************************************************
		//****************************tugHireShow*****************************************
		//**********************************************************************************

		public String tugHireShow(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
             
			 String msg = request.getParameter("msg");
			 String errmsg = request.getParameter("errmsg");
			 if(msg==null && errmsg==null)
			 {
				 ControllerUtil.setPageSuccessMessage(request,"");
			 }
			 else if(msg!=null && errmsg==null)
			 {
				 ControllerUtil.setPageSuccessMessage(request,msg);
			 }
			 else if(errmsg!=null && msg==null)
			 {
				 ControllerUtil.setPageErrorMessage(request, errmsg);
			 }
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME_TUGHIRE);
			return "tugHireShow";
		}
				//**********************************************************************************
				//****************************tugHireShow*****************************************
				//**********************************************************************************

				public String waterSupplyShow(HttpServletRequest request,
						HttpServletResponse response, Object actn) throws Exception {
                    
					String msg = request.getParameter("msg");
					 String errmsg = request.getParameter("errmsg");
					 if(msg==null && errmsg==null)
					 {
						 ControllerUtil.setPageSuccessMessage(request,"");
					 }
					 else if(msg!=null && errmsg==null)
					 {
						 ControllerUtil.setPageSuccessMessage(request,msg);
					 }
					 else if(errmsg!=null && msg==null)
					 {
						 ControllerUtil.setPageErrorMessage(request, errmsg);
					 }
					ControllerUtil.setPageName(request, SHOW_PAGE_NAME_WATERSUPPLY);
					return "waterSupplyShow";
				}
				
				
				//**********************************************************************************
				//****************************miscPilotageShow*****************************************
				//**********************************************************************************
				
				public String miscPilotageShow(HttpServletRequest request,
						HttpServletResponse response, Object actn) throws Exception {
                    
					 String msg = request.getParameter("msg");
					 String errmsg = request.getParameter("errmsg");
					 if(msg==null && errmsg==null)
					 {
						 ControllerUtil.setPageSuccessMessage(request,"");
					 }
					 else if(msg!=null && errmsg==null)
					 {
						 ControllerUtil.setPageSuccessMessage(request,msg);
					 }
					 else if(errmsg!=null && msg==null)
					 {
						 ControllerUtil.setPageErrorMessage(request, errmsg);
					 }
					ControllerUtil.setPageName(request, SHOW_PAGE_NAME_MISCPILOTAGE);
					return "miscPilotageShow";
				}
				
				
	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------SHOW END-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	
	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------EDIT SAVE START-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
							
				
	//**********************************************************************************
	//****************************editSaveBerthHire*****************************************
	//**********************************************************************************
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSaveBerthHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		HttpSession session = request.getSession();

		if (actn != null) {
			bean = (EndorsementHeaderEBean) session
					.getAttribute("EndorsementHeaderEBean");

		}
		boolean isMidified = false;
		ArrayList dtlList = new ArrayList();
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
				"berthHireGrid", request);
		for (int i = 0; i < detailGridRecords.size(); i++) {
			EndorsementDtailEBean dbean = (EndorsementDtailEBean) detailGridRecords
					.get(i);
			if (dbean.getIsModified() != null) {
				if (dbean.getIsModified().equalsIgnoreCase("yes"))
					isMidified = true;

			}

			if (dbean.getEndorsementDtlOfDtlEBeans() != null) {
				for (EndorsementDtlOfDtlEBean dod : dbean
						.getEndorsementDtlOfDtlEBeans()) {
					if (dod.getIsModified() != null) {
						if (dod.getIsModified().equalsIgnoreCase("yes"))
							isMidified = true;
						break;
					}
				}
			}

			if (isMidified) {
				dtlList.add(dbean);
				isMidified = false;
			}
		}

		bean.setEndorsementDtailEBeans(dtlList);
		ControllerUtil.setAuditInfo(request, bean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);

		Object ret = objLocalRemote.edit(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Berth Hire Endorsement Modified Successfully");

		} else {
			ControllerUtil.setPageSuccessMessage(request,
					"Berth Hire Endorsement Added Successfully");

		}
		ControllerUtil.multiEntryClean(request);
		// ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		// return show(request,response,actn);
		String vesselNo = bean.getVessel_no();
		String vcn = bean.getCalinv_vcn();
		String party_cd=bean.getAgentCode();
		String service_cd="vs.serviceType.berthHire";
		// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
		// SUBHO
		 response.sendRedirect(
	   "VesselEndorsementAction?task=populateVesselEndorsementDtlFromActualService&vesselNo="
	 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+""); return null;

//		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_BERTHHIRE);
//		return berthHireShow(request, response, actn);

	}
		//**********************************************************************************
		//****************************editSaveAnchorage*****************************************
		//**********************************************************************************
		
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String editSaveAnchorage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			HttpSession session = request.getSession();

			if (actn != null) {
				bean = (EndorsementHeaderEBean) session
						.getAttribute("EndorsementHeaderEBean");

			}
			boolean isMidified = false;
			ArrayList dtlList = new ArrayList();
			ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
					"anchorageGrid", request);
			for (int i = 0; i < detailGridRecords.size(); i++) {
				EndorsementDtailEBean dbean = (EndorsementDtailEBean) detailGridRecords
						.get(i);
				if (dbean.getIsModified() != null) {
					if (dbean.getIsModified().equalsIgnoreCase("yes"))
						isMidified = true;

				}

				if (dbean.getEndorsementDtlOfDtlEBeans() != null) {
					for (EndorsementDtlOfDtlEBean dod : dbean
							.getEndorsementDtlOfDtlEBeans()) {
						if (dod.getIsModified() != null) {
							if (dod.getIsModified().equalsIgnoreCase("yes"))
								isMidified = true;
							break;
						}
					}
				}

				if (isMidified) {
					dtlList.add(dbean);
					isMidified = false;
				}
			}

			bean.setEndorsementDtailEBeans(dtlList);
			ControllerUtil.setAuditInfo(request, bean);
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			bean.setZone_id(zoneID);

			Object ret = objLocalRemote.edit(bean);

			if (((String[]) ret)[0].equals("success")) {
				ControllerUtil.setPageSuccessMessage(request,
						"Anchorage Endorsement Modified Successfully");

			} else {
				ControllerUtil.setPageSuccessMessage(request,
						"Anchorage Endorsement Added Successfully");

			}
			ControllerUtil.multiEntryClean(request);
			// ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			// return show(request,response,actn);
			String vesselNo = bean.getVessel_no();
			String vcn = bean.getCalinv_vcn();
			String party_cd=bean.getAgentCode();
			String service_cd="vs.serviceType.anchorage";
			// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
			// SUBHO
			 response.sendRedirect(
		   "VesselEndorsementAction?task=populateVesselEndorsementDtlFromActualService&vesselNo="
		 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+""); return null;

//			ControllerUtil.setPageName(request, EDIT_PAGE_NAME_ANCHORAGE);
//			return anchorageOperationShow(request, response, actn);

		}
	//**********************************************************************************
	//****************************editSaveMiscPilotage**************************************
	//**********************************************************************************
		
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String editSaveMiscPilotage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			HttpSession session = request.getSession();

			if (actn != null) {
				bean = (EndorsementHeaderEBean) session
						.getAttribute("EndorsementHeaderEBean");

			}
			boolean isMidified = false;
			ArrayList dtlList = new ArrayList();
			ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
					"miscPilotageGrid", request);
			for (int i = 0; i < detailGridRecords.size(); i++) {
				EndorsementDtailEBean dbean = (EndorsementDtailEBean) detailGridRecords
						.get(i);
				if (dbean.getIsModified() != null) {
					if (dbean.getIsModified().equalsIgnoreCase("yes"))
						isMidified = true;

				}

				if (dbean.getEndorsementDtlOfDtlEBeans() != null) {
					for (EndorsementDtlOfDtlEBean dod : dbean
							.getEndorsementDtlOfDtlEBeans()) {
						if (dod.getIsModified() != null) {
							if (dod.getIsModified().equalsIgnoreCase("yes"))
								isMidified = true;
							break;
						}
					}
				}

				if (isMidified) {
					dtlList.add(dbean);
					isMidified = false;
				}
			}

			bean.setEndorsementDtailEBeans(dtlList);
			ControllerUtil.setAuditInfo(request, bean);
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			bean.setZone_id(zoneID);

			Object ret = objLocalRemote.edit(bean);

			if (((String[]) ret)[0].equals("success")) {
				ControllerUtil.setPageSuccessMessage(request,
						"Misc. Pilotage Endorsement Modified Successfully");

			} else {
				ControllerUtil.setPageSuccessMessage(request,
						"Misc. Pilotage Endorsement Added Successfully");

			}
			ControllerUtil.multiEntryClean(request);
			// ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			// return show(request,response,actn);
			String vesselNo = bean.getVessel_no();
			String vcn = bean.getCalinv_vcn();
			String party_cd=bean.getAgentCode();
			String service_cd="vs.serviceType.MiscPilotage";
			// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
			// SUBHO
			 response.sendRedirect(
		   "VesselEndorsementAction?task=populateVesselEndorsementDtlFromActualService&vesselNo="
		 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+""); return null;

//			ControllerUtil.setPageName(request, EDIT_PAGE_NAME_MISCPILOTAGE);
//			return miscPilotageShow(request, response, actn);

		}
		//**********************************************************************************
		//****************************editSavePortDues*****************************************
		//**********************************************************************************
		
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String editSavePortDues(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {

			HttpSession session = request.getSession();

			if (actn != null) {
				bean = (EndorsementHeaderEBean) session
						.getAttribute("EndorsementHeaderEBean");

			}
			boolean isMidified = false;
			ArrayList dtlList = new ArrayList();
			ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
					"portDuesGrid", request);
			for (int i = 0; i < detailGridRecords.size(); i++) {
				EndorsementDtailEBean dbean = (EndorsementDtailEBean) detailGridRecords
						.get(i);
				if (dbean.getIsModified() != null) {
					if (dbean.getIsModified().equalsIgnoreCase("yes"))
						isMidified = true;

				}

				if (dbean.getEndorsementDtlOfDtlEBeans() != null) {
					for (EndorsementDtlOfDtlEBean dod : dbean
							.getEndorsementDtlOfDtlEBeans()) {
						if (dod.getIsModified() != null) {
							if (dod.getIsModified().equalsIgnoreCase("yes"))
								isMidified = true;
							break;
						}
					}
				}

				if (isMidified) {
					dtlList.add(dbean);
					isMidified = false;
				}
			}

			bean.setEndorsementDtailEBeans(dtlList);
			ControllerUtil.setAuditInfo(request, bean);
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			bean.setZone_id(zoneID);

			Object ret = objLocalRemote.edit(bean);

			if (((String[]) ret)[0].equals("success")) {
				ControllerUtil.setPageSuccessMessage(request,
						"Port Dues Endorsement Modified Successfully");

			} else {
				ControllerUtil.setPageSuccessMessage(request,
						"Port Dues Endorsement Added Successfully");

			}
			ControllerUtil.multiEntryClean(request);
			// ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			// return show(request,response,actn);
			String vesselNo = bean.getVessel_no();
			String vcn = bean.getCalinv_vcn();
			String party_cd=bean.getAgentCode();
			String service_cd="vs.serviceType.portDues";
			// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
			// SUBHO
			 response.sendRedirect(
		   "VesselEndorsementAction?task=populateVesselEndorsementDtlFromActualService&vesselNo="
		 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+""); return null;

//			ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PORTDUES);
//			return portDuesShow(request, response, actn);

		}		
		//**********************************************************************************
		//****************************editSavePilotage**************************************
		//**********************************************************************************
			
			@SuppressWarnings({ "rawtypes", "unchecked" })
			public String editSavePilotage(HttpServletRequest request,
					HttpServletResponse response, Object actn) throws Exception {

				HttpSession session = request.getSession();

				if (actn != null) {
					bean = (EndorsementHeaderEBean) session
							.getAttribute("EndorsementHeaderEBean");

				}
				boolean isMidified = false;
				ArrayList dtlList = new ArrayList();
				ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
						"pilotageGrid", request);
				for (int i = 0; i < detailGridRecords.size(); i++) {
					EndorsementDtailEBean dbean = (EndorsementDtailEBean) detailGridRecords
							.get(i);
					if (dbean.getIsModified() != null) {
						if (dbean.getIsModified().equalsIgnoreCase("yes"))
							isMidified = true;

					}

					if (dbean.getEndorsementDtlOfDtlEBeans() != null) {
						for (EndorsementDtlOfDtlEBean dod : dbean
								.getEndorsementDtlOfDtlEBeans()) {
							if (dod.getIsModified() != null) {
								if (dod.getIsModified().equalsIgnoreCase("yes"))
									isMidified = true;
								break;
							}
						}
					}

					if (isMidified) {
						dtlList.add(dbean);
						isMidified = false;
					}
				}

				bean.setEndorsementDtailEBeans(dtlList);
				ControllerUtil.setAuditInfo(request, bean);
				SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
				bean.setZone_id(zoneID);

				Object ret = objLocalRemote.edit(bean);

				if (((String[]) ret)[0].equals("success")) {
					ControllerUtil.setPageSuccessMessage(request,
							"Pilotage Endorsement Modified Successfully");

				} else {
					ControllerUtil.setPageSuccessMessage(request,
							"Pilotage Endorsement Added Successfully");

				}
				ControllerUtil.multiEntryClean(request);
				// ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				// return show(request,response,actn);
				String vesselNo = bean.getVessel_no();
				String vcn = bean.getCalinv_vcn();
				String party_cd=bean.getAgentCode();
				String service_cd="vs.serviceType.pilotage";
				// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
				// SUBHO
				 response.sendRedirect(
			   "VesselEndorsementAction?task=populateVesselEndorsementDtlFromActualService&vesselNo="
			 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+""); return null;

//				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PILOTAGE);
//				return pilotageShow(request, response, actn);

			}
	
			//**********************************************************************************
			//****************************editSaveWaterSupply*****************************************
			//**********************************************************************************
			
			@SuppressWarnings({ "rawtypes", "unchecked" })
			public String editSaveWaterSupply(HttpServletRequest request,
					HttpServletResponse response, Object actn) throws Exception {

				HttpSession session = request.getSession();

				if (actn != null) {
					bean = (EndorsementHeaderEBean) session
							.getAttribute("EndorsementHeaderEBean");

				}
				boolean isMidified = false;
				ArrayList dtlList = new ArrayList();
				ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
						"waterSupplyGrid", request);
				for (int i = 0; i < detailGridRecords.size(); i++) {
					EndorsementDtailEBean dbean = (EndorsementDtailEBean) detailGridRecords
							.get(i);
					if (dbean.getIsModified() != null) {
						if (dbean.getIsModified().equalsIgnoreCase("yes"))
							isMidified = true;

					}

					if (dbean.getEndorsementDtlOfDtlEBeans() != null) {
						for (EndorsementDtlOfDtlEBean dod : dbean
								.getEndorsementDtlOfDtlEBeans()) {
							if (dod.getIsModified() != null) {
								if (dod.getIsModified().equalsIgnoreCase("yes"))
									isMidified = true;
								break;
							}
						}
					}

					if (isMidified) {
						dtlList.add(dbean);
						isMidified = false;
					}
				}

				bean.setEndorsementDtailEBeans(dtlList);
				ControllerUtil.setAuditInfo(request, bean);
				SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
				bean.setZone_id(zoneID);

				Object ret = objLocalRemote.edit(bean);

				if (((String[]) ret)[0].equals("success")) {
					ControllerUtil.setPageSuccessMessage(request,
							"Water Supply Endorsement Modified Successfully");

				} else {
					ControllerUtil.setPageSuccessMessage(request,
							"Water Supply Endorsement Added Successfully");

				}
				ControllerUtil.multiEntryClean(request);
				String vesselNo = bean.getVessel_no();
				String vcn = bean.getCalinv_vcn();
				String party_cd=bean.getAgentCode();
				String service_cd="vs.serviceType.waterSupply";
				// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
				// SUBHO
				 response.sendRedirect(
			   "VesselEndorsementAction?task=populateVesselEndorsementDtlFromActualService&vesselNo="
			 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+""); return null;

//				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);
//				return waterSupplyShow(request, response, actn);

			}
			//**********************************************************************************
			//****************************editSaveTugHire*****************************************
			//**********************************************************************************
			
			@SuppressWarnings({ "rawtypes", "unchecked" })
			public String editSaveTugHire(HttpServletRequest request,
					HttpServletResponse response, Object actn) throws Exception {

				HttpSession session = request.getSession();

				if (actn != null) {
					bean = (EndorsementHeaderEBean) session
							.getAttribute("EndorsementHeaderEBean");

				}
				boolean isMidified = false;
				ArrayList dtlList = new ArrayList();
				ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
						"tugHireGrid", request);
				for (int i = 0; i < detailGridRecords.size(); i++) {
					EndorsementDtailEBean dbean = (EndorsementDtailEBean) detailGridRecords
							.get(i);
					if (dbean.getIsModified() != null) {
						if (dbean.getIsModified().equalsIgnoreCase("yes"))
							isMidified = true;

					}

					if (dbean.getEndorsementDtlOfDtlEBeans() != null) {
						for (EndorsementDtlOfDtlEBean dod : dbean
								.getEndorsementDtlOfDtlEBeans()) {
							if (dod.getIsModified() != null) {
								if (dod.getIsModified().equalsIgnoreCase("yes"))
									isMidified = true;
								break;
							}
						}
					}

					if (isMidified) {
						dtlList.add(dbean);
						isMidified = false;
					}
				}

				bean.setEndorsementDtailEBeans(dtlList);
				ControllerUtil.setAuditInfo(request, bean);
				SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
				bean.setZone_id(zoneID);

				Object ret = objLocalRemote.edit(bean);

				if (((String[]) ret)[0].equals("success")) {
					ControllerUtil.setPageSuccessMessage(request,
							"Tug Hire Endorsement Modified Successfully");

				} else {
					ControllerUtil.setPageSuccessMessage(request,
							"Tug Hire Endorsement Added Successfully");

				}
				ControllerUtil.multiEntryClean(request);
				String vesselNo = bean.getVessel_no();
				String vcn = bean.getCalinv_vcn();
				String party_cd=bean.getAgentCode();
				String service_cd="vs.serviceType.tugHire";
				// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
				// SUBHO
				 response.sendRedirect(
			   "VesselEndorsementAction?task=populateVesselEndorsementDtlFromActualService&vesselNo="
			 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+""); return null;
//				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);
//				return tugHireShow(request, response, actn);

			}
	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------EDIT SAVE END-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
			public EndorsementHeaderEBean getBean() {
		return bean;
	}

	public void setBean(EndorsementHeaderEBean bean) {
		this.bean = bean;
	}

	public EndorsementDtailEBean getDtlBean() {
		return dtlBean;
	}

	public void setDtlBean(EndorsementDtailEBean dtlBean) {
		this.dtlBean = dtlBean;
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupServiceDetails Date of Creation: 22-JUNE-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Generate LOV for ServiceDetails.
	 * 
	 ********************************************************************/
	public String lookupServiceDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");

		String paramVal[] = paramLists.split(",");

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote
				.getAllServiceDetailsByServiceCode(paramVal[0],
						ModelUtil.stringToDateTimeYYYY(paramVal[1]),
						ModelUtil.stringToDateTimeYYYY(paramVal[2]));
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						RateEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	
/*	public String lookupLocationCategory(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getLocationCategory();
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						LocationCategoryEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
*/
	/*********************************************************************
	 * 
	 * Method Name: lookupLocation Date of Creation: 22-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Generate LOV for Location.
	 * 
	 ********************************************************************/
	@SuppressWarnings("unchecked")
	public String lookupLocation(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		// dtlBean.location_cd1
		String paramLists = (String) request.getParameter("paramLists");
		ArrayList<LocationEBean> ret = (ArrayList<LocationEBean>) objLocalRemote
				.getLocation();
		ArrayList<LocationEBean> locationList = new ArrayList<LocationEBean>();

		for (LocationEBean loc : ret) {

			if (loc.getWharf_crane_avl_flag().equalsIgnoreCase("Y"))
				loc.setWharf_crane_avl_flag("true");
			if (loc.getWharf_crane_avl_flag().equalsIgnoreCase("N"))
				loc.setWharf_crane_avl_flag("false");

		}

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						LocationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}

		if (paramLists != null & paramLists.length() > 0) {
			for (LocationEBean loc : ret) {

				if (loc.getWharf_crane_avl_flag().equalsIgnoreCase("Y"))
					loc.setWharf_crane_avl_flag("true");
				if (loc.getWharf_crane_avl_flag().equalsIgnoreCase("N"))
					loc.setWharf_crane_avl_flag("false");

				if (!loc.getLocation_cd().equalsIgnoreCase(paramLists)) {

					locationList.add(loc);
				}
			}

			if (ret != null)
				try {
					ControllerUtil.setLookupResult(request, response,
							locationList, LocationEBean.class.getName());
				} catch (Exception e) {
					e.printStackTrace();
				}

		}
		return "lookup";
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupServiceType Date of Creation: 22-JUNE-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Generate LOV for Service Type.
	 * 
	 ********************************************************************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
/*	public String lookupServiceType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		 * HttpSession session = request.getSession(); bean
		 * =((ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean"));
		 
		String paramLists = (String) request.getParameter("paramLists");
		String arr[] = paramLists.split(",");

		ArrayList<ServicePlanDtlEBean> ret = (ArrayList<ServicePlanDtlEBean>) objLocalRemote
				.getAllActiveServiceType(arr[0], arr[1]);
		// ArrayList ret = (ArrayList)
		// objLocalRemote.getAllActiveServiceType(bean.getCalinv_vcn());
		for (ServicePlanDtlEBean plan : ret) {
			if (plan.getService_type_cd().equalsIgnoreCase("ST/7")) {
				if (plan.getOwned_by_port_flag() != null)
					plan.setOwned_by_port_flag(plan.getOwned_by_port_flag()
							.equals("P") ? "true" : "false");
				if (plan.getCold_move_flag() != null)
					plan.setCold_move_flag(plan.getCold_move_flag().equals("C") ? "true"
							: "false");
				if (plan.getPort_premisis_flag() == null
						|| plan.getPort_premisis_flag().length() < 1)
					plan.setPort_premisis_flag("D");
				else
					plan.setPort_premisis_flag(plan.getPort_premisis_flag());
			}
		}

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						ServicePlanDtlEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}
*/
	/*********************************************************************
	 * 
	 * Method Name: lookupService Date of Creation: 22-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Generate LOV for Service.
	 * 
	 ********************************************************************/
	public String lookupService(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ArrayList detailGridDataList=null;
		String paramLists = (String) request.getParameter("paramLists");
		String arr[] = paramLists.split(",");
		String serviceType=arr[1];
if(serviceType.equalsIgnoreCase("ST/5")||serviceType.equalsIgnoreCase("ST/23"))
		detailGridDataList = ControllerUtil.multiEntryCollectAll("berthHireGrid", request);
if(serviceType.equalsIgnoreCase("ST/6")||serviceType.equalsIgnoreCase("ST/24"))
	detailGridDataList = ControllerUtil.multiEntryCollectAll("anchorageGrid", request);
if(serviceType.equalsIgnoreCase("ST/4"))
	detailGridDataList = ControllerUtil.multiEntryCollectAll("pilotageGrid", request);
if(serviceType.equalsIgnoreCase("ST/3"))
	detailGridDataList = ControllerUtil.multiEntryCollectAll("portDuesGrid", request);
if(serviceType.equalsIgnoreCase("ST/21"))
	detailGridDataList = ControllerUtil.multiEntryCollectAll("miscPilotageGrid", request);
if(serviceType.equalsIgnoreCase("ST/8"))
	detailGridDataList = ControllerUtil.multiEntryCollectAll("tugHireGrid", request);
if(serviceType.equalsIgnoreCase("ST/9"))
	detailGridDataList = ControllerUtil.multiEntryCollectAll("waterSupplyGrid", request);
HttpSession session = request.getSession();
if (actn != null) {
	bean = (EndorsementHeaderEBean) session
			.getAttribute("EndorsementHeaderEBean");

}
ArrayList<ServiceEBean> ret = (ArrayList) objLocalRemote.getAllVesselServicessByServiceTypeCd(arr[0], arr[1]+"#"+bean.getAgentCode());
		for (ServiceEBean seb : ret) {
			boolean isExist = false;

			if (seb.getIsExist() != null && seb.getIsExist().equals("Y")) {
				isExist = true;

			}

			String serviceCd = seb.getService_cd();
			for (int i = 0; i < detailGridDataList.size(); i++) {
				EndorsementDtailEBean detailData = (EndorsementDtailEBean) detailGridDataList.get(i);
				if (detailData.getService_cd().equals(serviceCd)) {

					isExist = true;
					break;
				}

			}
			if (isExist) {
				seb.setIsExist("Y");

			} else
				seb.setIsExist("N");
		}

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						ServiceEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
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

	
	
	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------onGridClickForDetailRecordEdit START-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	//**********************************************************************************
	//****************************onGridClickForDetailRecordEditBerthHire***************
	//**********************************************************************************
			
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridClickForDetailRecordEditBerthHire(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		String pkArr[] = strPKs.trim().split(",");
		String renn=(String) objLocalRemote1.getValidCertificate(pkArr[1]);
		
		if(renn.equals("T"))
		{
			
						ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
						EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
						//String agentName=pkArr[2];
						String agentName = (String) objLocalRemote.getAgentName(pkArr[2]);
						ret.setAgentName(agentName);
						ret.setAgentCode(pkArr[2]);
						HttpSession session = request.getSession();
						session.setAttribute("EndorsementHeaderEBean", ret);
						session.setAttribute("DETAILCLICKED_EDIT", "false");
						if (ret != null) {
							((EndorsementAction) actn).setBean(ret);
						}
				
						objLocalRemote.agentConvProc(ret.getVessel_no(), "ST/5,ST/23");
						ArrayList serviceType = (ArrayList) objLocalRemote
								.getEditViewByVCN(pkArr[0],pkArr[2]);
						ArrayList detail = (ArrayList) ModelUtil
								.getArrayListFromPersistanceBag(serviceType.toArray(),
										EndorsementDtailEBean.class.getName());
				
						if (detail != null) {
							for (int i = 0; i < detail.size(); i++) {
								EndorsementDtailEBean dTL = (EndorsementDtailEBean) detail.get(i);
								ArrayList dODList = (ArrayList) ModelUtil
										.getArrayListFromPersistanceBag(dTL
												.getEndorsementDtlOfDtlEBeans().toArray(),
												EndorsementDtlOfDtlEBean.class.getName());
								dTL.setEndorsementDtlOfDtlEBeans(dODList);
				
								if (dODList != null && dODList.size() > 0) {
									EndorsementDtlOfDtlEBean dod = (EndorsementDtlOfDtlEBean) dODList
											.get(0);
									dTL.setDod_pilot_cd(dod.getPilot_cd());
									dTL.setDod_pilot_name(dod.getPilot_name());
									dTL.setDod_qty(dod.getQty());
									dTL.setDod_tug_barge_vessel_no(dod.getTug_barge_vessel_no());
									dTL.setDod_tug_nm(dod.getTug_nm());
								}
							}
						}
				
						
						for (int i = 0; i < serviceType.size(); i++) {
				
							ControllerUtil.multiEntryAddEdit(actn,
									(EndorsementDtailEBean) serviceType.get(i), "berthHireGrid",
									request, EndorsementDtailEBean.class.getName(),
									"endorsementDtlOfDtlEBeans", null, null);// M.E.
							String Grid[] = { "berthHireGrid" };
							String Ebean[] = { EndorsementDtailEBean.class.getName() };
							ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
						}
						ArrayList<EndorsementDtailEBean> list = new ArrayList<EndorsementDtailEBean>();
						for (int i = 0; i < serviceType.size(); i++) {
							EndorsementDtailEBean detailEBean = (EndorsementDtailEBean) serviceType
									.get(i);
				
							if (detailEBean.getService_type_cd().equalsIgnoreCase("ST/5")||detailEBean.getService_type_cd().equalsIgnoreCase("ST/23")) {
								if (detailEBean.getOwned_by_port_flag() == null)
									detailEBean.setOwned_by_port_flag("false");
								else
									detailEBean.setOwned_by_port_flag(detailEBean
											.getOwned_by_port_flag().equals("Y") ? "true"
											: "false");
				
								if (detailEBean.getWharf_crane_avl_flag() == null)
									detailEBean.setWharf_crane_avl_flag("false");
								else
									detailEBean.setWharf_crane_avl_flag(detailEBean
											.getWharf_crane_avl_flag().equals("Y") ? "true"
											: "false");
				
								if (detailEBean.getBerth_type_flag() == null)
									detailEBean.setBerth_type_flag("false");
								else
									detailEBean.setBerth_type_flag(detailEBean
											.getBerth_type_flag().equals("Y") ? "true"
											: "false");
								if (detailEBean.getCold_move_flag() == null)
									detailEBean.setCold_move_flag("false");
								else
									detailEBean
											.setCold_move_flag(detailEBean.getCold_move_flag()
													.equals("Y") ? "true" : "false");
				
								if (detailEBean.getTowage_flag() == null)
									detailEBean.setTowage_flag("false");
								else
									detailEBean.setTowage_flag(detailEBean.getTowage_flag()
											.equals("Y") ? "true" : "false");
				
								list.add(detailEBean);
							}
						}
				
						ControllerUtil.setShowPageGridData(request, "berthHireGrid", list,
								EndorsementDtailEBean.class.getName());
						((EndorsementAction) actn).setDtlBean(null);
				
						ControllerUtil.multiEntryArrangeAll("berthHireGrid", request, list, actn);
						ControllerUtil.setActiveTag(request, "0");
						ControllerUtil.setPageName(request, EDIT_PAGE_NAME_BERTHHIRE);
						return ControllerUtil.multiEntrySetForward(request, "editBerthHire");
		}
		else{
						ArrayList al = new ArrayList();
					    al.add(renn);
						try {
							ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
			           return berthHireShow(request,response,actn);
		    }
	}
	
	//**********************************************************************************
		//****************************onGridClickForDetailRecordEditAnchorage***************
		//**********************************************************************************
				
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String onGridClickForDetailRecordEditAnchorage(
				HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {
			String strPKs = (String) request.getParameter("pk");
			String pkArr[] = strPKs.trim().split(",");
			String renn=(String) objLocalRemote1.getValidCertificate(pkArr[1]);
			
			if(renn.equals("T"))
			{
								ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
								EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
								String agentName = (String) objLocalRemote.getAgentName(pkArr[2]);
								ret.setAgentName(agentName);
								ret.setAgentCode(pkArr[2]);
								HttpSession session = request.getSession();
								session.setAttribute("EndorsementHeaderEBean", ret);
					
								session.setAttribute("EDIT", "false");
								session.setAttribute("DETAILCLICKED_EDIT", "false");
								if (ret != null) {
									((EndorsementAction) actn).setBean(ret);
								}
					
								objLocalRemote.agentConvProc(ret.getVessel_no(), "ST/6,ST/24");
								ArrayList serviceType = (ArrayList) objLocalRemote
										.getEditViewByVCN(pkArr[0],pkArr[2]);
								ArrayList detail = (ArrayList) ModelUtil
										.getArrayListFromPersistanceBag(serviceType.toArray(),
												EndorsementDtailEBean.class.getName());
					
								if (detail != null) {
									for (int i = 0; i < detail.size(); i++) {
										EndorsementDtailEBean dTL = (EndorsementDtailEBean) detail.get(i);
										ArrayList dODList = (ArrayList) ModelUtil
												.getArrayListFromPersistanceBag(dTL
														.getEndorsementDtlOfDtlEBeans().toArray(),
														EndorsementDtlOfDtlEBean.class.getName());
										dTL.setEndorsementDtlOfDtlEBeans(dODList);
					
										if (dODList != null && dODList.size() > 0) {
											EndorsementDtlOfDtlEBean dod = (EndorsementDtlOfDtlEBean) dODList
													.get(0);
											dTL.setDod_pilot_cd(dod.getPilot_cd());
											dTL.setDod_pilot_name(dod.getPilot_name());
											dTL.setDod_qty(dod.getQty());
											dTL.setDod_tug_barge_vessel_no(dod.getTug_barge_vessel_no());
											dTL.setDod_tug_nm(dod.getTug_nm());
										}
									}
								}
					
								
								for (int i = 0; i < serviceType.size(); i++) {
					
									ControllerUtil.multiEntryAddEdit(actn,
											(EndorsementDtailEBean) serviceType.get(i), "anchorageGrid",
											request, EndorsementDtailEBean.class.getName(),
											"endorsementDtlOfDtlEBeans", null, null);// M.E.
									String Grid[] = { "anchorageGrid" };
									String Ebean[] = { EndorsementDtailEBean.class.getName() };
									ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
								}
								ArrayList<EndorsementDtailEBean> list = new ArrayList<EndorsementDtailEBean>();
								for (int i = 0; i < serviceType.size(); i++) {
									EndorsementDtailEBean detailEBean = (EndorsementDtailEBean) serviceType
											.get(i);
					
									if (detailEBean.getService_type_cd().equalsIgnoreCase("ST/6")||detailEBean.getService_type_cd().equalsIgnoreCase("ST/24")) {
										if (detailEBean.getOwned_by_port_flag() == null)
											detailEBean.setOwned_by_port_flag("false");
										else
											detailEBean.setOwned_by_port_flag(detailEBean
													.getOwned_by_port_flag().equals("Y") ? "true"
													: "false");
					
										if (detailEBean.getWharf_crane_avl_flag() == null)
											detailEBean.setWharf_crane_avl_flag("false");
										else
											detailEBean.setWharf_crane_avl_flag(detailEBean
													.getWharf_crane_avl_flag().equals("Y") ? "true"
													: "false");
					
										if (detailEBean.getBerth_type_flag() == null)
											detailEBean.setBerth_type_flag("false");
										else
											detailEBean.setBerth_type_flag(detailEBean
													.getBerth_type_flag().equals("Y") ? "true"
													: "false");
										if (detailEBean.getCold_move_flag() == null)
											detailEBean.setCold_move_flag("false");
										else
											detailEBean
													.setCold_move_flag(detailEBean.getCold_move_flag()
															.equals("Y") ? "true" : "false");
					
										if (detailEBean.getTowage_flag() == null)
											detailEBean.setTowage_flag("false");
										else
											detailEBean.setTowage_flag(detailEBean.getTowage_flag()
													.equals("Y") ? "true" : "false");
					
										list.add(detailEBean);
									}
								}
					
								ControllerUtil.setShowPageGridData(request, "anchorageGrid", list,
										EndorsementDtailEBean.class.getName());
								((EndorsementAction) actn).setDtlBean(null);
					
								ControllerUtil.multiEntryArrangeAll("anchorageGrid", request, list, actn);
								ControllerUtil.setActiveTag(request, "0");
								ControllerUtil.setPageName(request, EDIT_PAGE_NAME_ANCHORAGE);
								return ControllerUtil.multiEntrySetForward(request, "editAnchorage");
				}
				else
				{
								ArrayList al = new ArrayList();
							    al.add(renn);
								try {
									ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
								} catch (Exception e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
					           return anchorageOperationShow(request,response,actn);
				 }
		}
	//**********************************************************************************
	//****************************onGridClickForDetailRecordEditPilotage****************
	//**********************************************************************************
			
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridClickForDetailRecordEditPilotage(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String strPKs = (String) request.getParameter("pk");
		String pkArr[] = strPKs.trim().split(",");
		String renn=(String) objLocalRemote1.getValidCertificate(pkArr[1]);
		
		if(renn.equals("T"))
		{
						ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
						EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
						String agentName = (String) objLocalRemote.getAgentName(pkArr[2]);
						ret.setAgentName(agentName);
						ret.setAgentCode(pkArr[2]);
						HttpSession session = request.getSession();
						session.setAttribute("EndorsementHeaderEBean", ret);
						session.setAttribute("DETAILCLICKED_EDIT", "false");
						if (ret != null) {
							((EndorsementAction) actn).setBean(ret);
						}
				
						objLocalRemote.agentConvProc(ret.getVessel_no(), "ST/4,ST/7");
						ArrayList serviceType = (ArrayList) objLocalRemote
								.getEditViewByVCN(pkArr[0],pkArr[2]);
						ArrayList detail = (ArrayList) ModelUtil
								.getArrayListFromPersistanceBag(serviceType.toArray(),
										EndorsementDtailEBean.class.getName());
				
						if (detail != null) {
							for (int i = 0; i < detail.size(); i++) {
								EndorsementDtailEBean dTL = (EndorsementDtailEBean) detail.get(i);
								ArrayList dODList = (ArrayList) ModelUtil
										.getArrayListFromPersistanceBag(dTL
												.getEndorsementDtlOfDtlEBeans().toArray(),
												EndorsementDtlOfDtlEBean.class.getName());
								dTL.setEndorsementDtlOfDtlEBeans(dODList);
				
								if (dODList != null && dODList.size() > 0) {
									EndorsementDtlOfDtlEBean dod = (EndorsementDtlOfDtlEBean) dODList
											.get(0);
									dTL.setDod_pilot_cd(dod.getPilot_cd());
									dTL.setDod_pilot_name(dod.getPilot_name());
									dTL.setDod_qty(dod.getQty());
									dTL.setDod_tug_barge_vessel_no(dod.getTug_barge_vessel_no());
									dTL.setDod_tug_nm(dod.getTug_nm());
								}
							}
						}
				
						
						for (int i = 0; i < serviceType.size(); i++) {
				
							ControllerUtil.multiEntryAddEdit(actn,
									(EndorsementDtailEBean) serviceType.get(i), "pilotageGrid",
									request, EndorsementDtailEBean.class.getName(),
									"endorsementDtlOfDtlEBeans", null, null);// M.E.
							String Grid[] = { "pilotageGrid" };
							String Ebean[] = { EndorsementDtailEBean.class.getName() };
							ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
						}
						ArrayList<EndorsementDtailEBean> list = new ArrayList<EndorsementDtailEBean>();
						for (int i = 0; i < serviceType.size(); i++) {
							EndorsementDtailEBean detailEBean = (EndorsementDtailEBean) serviceType
									.get(i);
				
							if (detailEBean.getService_type_cd().equalsIgnoreCase("ST/4")||detailEBean.getService_type_cd().equalsIgnoreCase("ST/7")) {
								if (detailEBean.getOwned_by_port_flag() == null)
									detailEBean.setOwned_by_port_flag("false");
								else
									detailEBean.setOwned_by_port_flag(detailEBean
											.getOwned_by_port_flag().equals("Y") ? "true"
											: "false");
				
								if (detailEBean.getWharf_crane_avl_flag() == null)
									detailEBean.setWharf_crane_avl_flag("false");
								else
									detailEBean.setWharf_crane_avl_flag(detailEBean
											.getWharf_crane_avl_flag().equals("Y") ? "true"
											: "false");
				
								if (detailEBean.getBerth_type_flag() == null)
									detailEBean.setBerth_type_flag("false");
								else
									detailEBean.setBerth_type_flag(detailEBean
											.getBerth_type_flag().equals("Y") ? "true"
											: "false");
								if (detailEBean.getCold_move_flag() == null)
									detailEBean.setCold_move_flag("false");
								else
									detailEBean
											.setCold_move_flag(detailEBean.getCold_move_flag()
													.equals("Y") ? "true" : "false");
				
								if (detailEBean.getTowage_flag() == null)
									detailEBean.setTowage_flag("false");
								else
									detailEBean.setTowage_flag(detailEBean.getTowage_flag()
											.equals("Y") ? "true" : "false");
				
								list.add(detailEBean);
							}
						}
				
						ControllerUtil.setShowPageGridData(request, "pilotageGrid", list,
								EndorsementDtailEBean.class.getName());
						((EndorsementAction) actn).setDtlBean(null);
				
						ControllerUtil.multiEntryArrangeAll("pilotageGrid", request, list, actn);
						ControllerUtil.setActiveTag(request, "0");
						ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PILOTAGE);
						return ControllerUtil.multiEntrySetForward(request, "editPilotage");
			}
			else
			{
							ArrayList al = new ArrayList();
						    al.add(renn);
							try {
								ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
							} catch (Exception e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
				           return pilotageShow(request,response,actn);
			 }
		
	}
	
	
	
	//**********************************************************************************
		//****************************onGridClickForDetailRecordEditPortDues****************
		//**********************************************************************************
				
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String onGridClickForDetailRecordEditPortDues(
				HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

			String strPKs = (String) request.getParameter("pk");
			String pkArr[] = strPKs.trim().split(",");
			String renn=(String) objLocalRemote1.getValidCertificate(pkArr[1]);
			
			if(renn.equals("T"))
			{
							ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
							EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
							String agentName = (String) objLocalRemote.getAgentName(pkArr[2]);
							ret.setAgentName(agentName);
							ret.setAgentCode(pkArr[2]);
							HttpSession session = request.getSession();
							session.setAttribute("EndorsementHeaderEBean", ret);
							session.setAttribute("DETAILCLICKED_EDIT", "false");
							if (ret != null) {
								((EndorsementAction) actn).setBean(ret);
							}
				
							objLocalRemote.agentConvProc(ret.getVessel_no(), "ST/3");
							ArrayList serviceType = (ArrayList) objLocalRemote
									.getEditViewByVCN(pkArr[0],pkArr[2]);
							ArrayList detail = (ArrayList) ModelUtil
									.getArrayListFromPersistanceBag(serviceType.toArray(),
											EndorsementDtailEBean.class.getName());
				
							if (detail != null) {
								for (int i = 0; i < detail.size(); i++) {
									EndorsementDtailEBean dTL = (EndorsementDtailEBean) detail.get(i);
									ArrayList dODList = (ArrayList) ModelUtil
											.getArrayListFromPersistanceBag(dTL
													.getEndorsementDtlOfDtlEBeans().toArray(),
													EndorsementDtlOfDtlEBean.class.getName());
									dTL.setEndorsementDtlOfDtlEBeans(dODList);
				
									if (dODList != null && dODList.size() > 0) {
										EndorsementDtlOfDtlEBean dod = (EndorsementDtlOfDtlEBean) dODList
												.get(0);
										dTL.setDod_pilot_cd(dod.getPilot_cd());
										dTL.setDod_pilot_name(dod.getPilot_name());
										dTL.setDod_qty(dod.getQty());
										dTL.setDod_tug_barge_vessel_no(dod.getTug_barge_vessel_no());
										dTL.setDod_tug_nm(dod.getTug_nm());
									}
								}
							}
				
							
							for (int i = 0; i < serviceType.size(); i++) {
				
								ControllerUtil.multiEntryAddEdit(actn,
										(EndorsementDtailEBean) serviceType.get(i), "portDuesGrid",
										request, EndorsementDtailEBean.class.getName(),
										"endorsementDtlOfDtlEBeans", null, null);// M.E.
								String Grid[] = { "portDuesGrid" };
								String Ebean[] = { EndorsementDtailEBean.class.getName() };
								ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
							}
							ArrayList<EndorsementDtailEBean> list = new ArrayList<EndorsementDtailEBean>();
							for (int i = 0; i < serviceType.size(); i++) {
								EndorsementDtailEBean detailEBean = (EndorsementDtailEBean) serviceType
										.get(i);
				
								if (detailEBean.getService_type_cd().equalsIgnoreCase("ST/3")) {
									if (detailEBean.getOwned_by_port_flag() == null)
										detailEBean.setOwned_by_port_flag("false");
									else
										detailEBean.setOwned_by_port_flag(detailEBean
												.getOwned_by_port_flag().equals("Y") ? "true"
												: "false");
				
									if (detailEBean.getWharf_crane_avl_flag() == null)
										detailEBean.setWharf_crane_avl_flag("false");
									else
										detailEBean.setWharf_crane_avl_flag(detailEBean
												.getWharf_crane_avl_flag().equals("Y") ? "true"
												: "false");
				
									if (detailEBean.getBerth_type_flag() == null)
										detailEBean.setBerth_type_flag("false");
									else
										detailEBean.setBerth_type_flag(detailEBean
												.getBerth_type_flag().equals("Y") ? "true"
												: "false");
									if (detailEBean.getCold_move_flag() == null)
										detailEBean.setCold_move_flag("false");
									else
										detailEBean
												.setCold_move_flag(detailEBean.getCold_move_flag()
														.equals("Y") ? "true" : "false");
				
									if (detailEBean.getTowage_flag() == null)
										detailEBean.setTowage_flag("false");
									else
										detailEBean.setTowage_flag(detailEBean.getTowage_flag()
												.equals("Y") ? "true" : "false");
				
									list.add(detailEBean);
								}
							}
				
							ControllerUtil.setShowPageGridData(request, "portDuesGrid", list,
									EndorsementDtailEBean.class.getName());
							((EndorsementAction) actn).setDtlBean(null);
				
							ControllerUtil.multiEntryArrangeAll("portDuesGrid", request, list, actn);
							ControllerUtil.setActiveTag(request, "0");
							ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PORTDUES);
							return ControllerUtil.multiEntrySetForward(request, "editPortDues");
				}
				else
				{
								ArrayList al = new ArrayList();
							    al.add(renn);
								try {
									ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
								} catch (Exception e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
					           return portDuesShow(request,response,actn);
				 }

		}
		
		//**********************************************************************************
		//****************************onGridClickForDetailRecordEditMiscPilotage****************
		//**********************************************************************************
				
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String onGridClickForDetailRecordEditMiscPilotage(
				HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {

			String strPKs = (String) request.getParameter("pk");
			String pkArr[] = strPKs.trim().split(",");
            String renn=(String) objLocalRemote1.getValidCertificate(pkArr[1]);
			
			if(renn.equals("T"))
			{
								ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
								EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
								String agentName = (String) objLocalRemote.getAgentName(pkArr[2]);
								ret.setAgentName(agentName);
								ret.setAgentCode(pkArr[2]);
								HttpSession session = request.getSession();
								session.setAttribute("EndorsementHeaderEBean", ret);
								session.setAttribute("DETAILCLICKED_EDIT", "false");
								if (ret != null) {
									((EndorsementAction) actn).setBean(ret);
								}
					
								objLocalRemote.agentConvProc(ret.getVessel_no(), "ST/21");
								ArrayList serviceType = (ArrayList) objLocalRemote
										.getEditViewByVCN(pkArr[0],pkArr[2]);
								ArrayList detail = (ArrayList) ModelUtil
										.getArrayListFromPersistanceBag(serviceType.toArray(),
												EndorsementDtailEBean.class.getName());
					
								if (detail != null) {
									for (int i = 0; i < detail.size(); i++) {
										EndorsementDtailEBean dTL = (EndorsementDtailEBean) detail.get(i);
										ArrayList dODList = (ArrayList) ModelUtil
												.getArrayListFromPersistanceBag(dTL
														.getEndorsementDtlOfDtlEBeans().toArray(),
														EndorsementDtlOfDtlEBean.class.getName());
										dTL.setEndorsementDtlOfDtlEBeans(dODList);
					
										if (dODList != null && dODList.size() > 0) {
											EndorsementDtlOfDtlEBean dod = (EndorsementDtlOfDtlEBean) dODList
													.get(0);
											dTL.setDod_pilot_cd(dod.getPilot_cd());
											dTL.setDod_pilot_name(dod.getPilot_name());
											dTL.setDod_qty(dod.getQty());
											dTL.setDod_tug_barge_vessel_no(dod.getTug_barge_vessel_no());
											dTL.setDod_tug_nm(dod.getTug_nm());
										}
									}
								}
					
								
								for (int i = 0; i < serviceType.size(); i++) {
					
									ControllerUtil.multiEntryAddEdit(actn,
											(EndorsementDtailEBean) serviceType.get(i), "miscPilotageGrid",
											request, EndorsementDtailEBean.class.getName(),
											"endorsementDtlOfDtlEBeans", null, null);// M.E.
									String Grid[] = { "miscPilotageGrid" };
									String Ebean[] = { EndorsementDtailEBean.class.getName() };
									ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
								}
								ArrayList<EndorsementDtailEBean> list = new ArrayList<EndorsementDtailEBean>();
								for (int i = 0; i < serviceType.size(); i++) {
									EndorsementDtailEBean detailEBean = (EndorsementDtailEBean) serviceType
											.get(i);
					
									if (detailEBean.getService_type_cd().equalsIgnoreCase("ST/21")) {
										if (detailEBean.getOwned_by_port_flag() == null)
											detailEBean.setOwned_by_port_flag("false");
										else
											detailEBean.setOwned_by_port_flag(detailEBean
													.getOwned_by_port_flag().equals("Y") ? "true"
													: "false");
					
										if (detailEBean.getWharf_crane_avl_flag() == null)
											detailEBean.setWharf_crane_avl_flag("false");
										else
											detailEBean.setWharf_crane_avl_flag(detailEBean
													.getWharf_crane_avl_flag().equals("Y") ? "true"
													: "false");
					
										if (detailEBean.getBerth_type_flag() == null)
											detailEBean.setBerth_type_flag("false");
										else
											detailEBean.setBerth_type_flag(detailEBean
													.getBerth_type_flag().equals("Y") ? "true"
													: "false");
										if (detailEBean.getCold_move_flag() == null)
											detailEBean.setCold_move_flag("false");
										else
											detailEBean
													.setCold_move_flag(detailEBean.getCold_move_flag()
															.equals("Y") ? "true" : "false");
					
										if (detailEBean.getTowage_flag() == null)
											detailEBean.setTowage_flag("false");
										else
											detailEBean.setTowage_flag(detailEBean.getTowage_flag()
													.equals("Y") ? "true" : "false");
					
										list.add(detailEBean);
									}
								}
					
								ControllerUtil.setShowPageGridData(request, "miscPilotageGrid", list,
										EndorsementDtailEBean.class.getName());
								((EndorsementAction) actn).setDtlBean(null);
					
								ControllerUtil.multiEntryArrangeAll("miscPilotageGrid", request, list, actn);
								ControllerUtil.setActiveTag(request, "0");
								ControllerUtil.setPageName(request, EDIT_PAGE_NAME_MISCPILOTAGE);
								return ControllerUtil.multiEntrySetForward(request, "editMiscPilotage");
				}
				else
				{
								ArrayList al = new ArrayList();
							    al.add(renn);
								try {
									ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
								} catch (Exception e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
					           return miscPilotageShow(request,response,actn);
				 }
		}
		
		
		
				//**********************************************************************************
				//****************************onGridClickForDetailRecordEditTugHire***************
				//**********************************************************************************
						
				@SuppressWarnings({ "rawtypes", "unchecked" })
				public String onGridClickForDetailRecordEditTugHire(
						HttpServletRequest request, HttpServletResponse response,
						Object actn) throws Exception {
					String strPKs = (String) request.getParameter("pk");
					String pkArr[] = strPKs.trim().split(",");
					String renn=(String) objLocalRemote1.getValidCertificate(pkArr[1]);
					
					if(renn.equals("T"))
					{
										ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
										EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
										String agentName = (String) objLocalRemote.getAgentName(pkArr[2]);
										ret.setAgentName(agentName);
										ret.setAgentCode(pkArr[2]);
										HttpSession session = request.getSession();
										session.setAttribute("EndorsementHeaderEBean", ret);
					
										session.setAttribute("EDIT", "false");
										session.setAttribute("DETAILCLICKED_EDIT", "false");
										if (ret != null) {
											((EndorsementAction) actn).setBean(ret);
										}
										objLocalRemote.agentConvProc(ret.getVessel_no(), "ST/8");
										
										ArrayList serviceType = (ArrayList) objLocalRemote
												.getEditViewByVCN(pkArr[0],pkArr[2]);
										ArrayList detail = (ArrayList) ModelUtil
												.getArrayListFromPersistanceBag(serviceType.toArray(),
														EndorsementDtailEBean.class.getName());
					
										if (detail != null) {
											for (int i = 0; i < detail.size(); i++) {
												EndorsementDtailEBean dTL = (EndorsementDtailEBean) detail.get(i);
												ArrayList dODList = (ArrayList) ModelUtil
														.getArrayListFromPersistanceBag(dTL
																.getEndorsementDtlOfDtlEBeans().toArray(),
																EndorsementDtlOfDtlEBean.class.getName());
												dTL.setEndorsementDtlOfDtlEBeans(dODList);
					
												if (dODList != null && dODList.size() > 0) {
													EndorsementDtlOfDtlEBean dod = (EndorsementDtlOfDtlEBean) dODList
															.get(0);
													dTL.setDod_pilot_cd(dod.getPilot_cd());
													dTL.setDod_pilot_name(dod.getPilot_name());
													dTL.setDod_qty(dod.getQty());
													dTL.setDod_tug_barge_vessel_no(dod.getTug_barge_vessel_no());
													dTL.setDod_tug_nm(dod.getTug_nm());
												}
											}
										}
					
										
										for (int i = 0; i < serviceType.size(); i++) {
					
											ControllerUtil.multiEntryAddEdit(actn,
													(EndorsementDtailEBean) serviceType.get(i), "tugHireGrid",
													request, EndorsementDtailEBean.class.getName(),
													"endorsementDtlOfDtlEBeans", null, null);// M.E.
											String Grid[] = { "tugHireGrid" };
											String Ebean[] = { EndorsementDtailEBean.class.getName() };
											ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
										}
										ArrayList<EndorsementDtailEBean> list = new ArrayList<EndorsementDtailEBean>();
										for (int i = 0; i < serviceType.size(); i++) {
											EndorsementDtailEBean detailEBean = (EndorsementDtailEBean) serviceType
													.get(i);
					
											if (detailEBean.getService_type_cd().equalsIgnoreCase("ST/8")) {
												if (detailEBean.getOwned_by_port_flag() == null)
													detailEBean.setOwned_by_port_flag("false");
												else
													detailEBean.setOwned_by_port_flag(detailEBean
															.getOwned_by_port_flag().equals("Y") ? "true"
															: "false");
					
												if (detailEBean.getWharf_crane_avl_flag() == null)
													detailEBean.setWharf_crane_avl_flag("false");
												else
													detailEBean.setWharf_crane_avl_flag(detailEBean
															.getWharf_crane_avl_flag().equals("Y") ? "true"
															: "false");
					
												if (detailEBean.getBerth_type_flag() == null)
													detailEBean.setBerth_type_flag("false");
												else
													detailEBean.setBerth_type_flag(detailEBean
															.getBerth_type_flag().equals("Y") ? "true"
															: "false");
												if (detailEBean.getCold_move_flag() == null)
													detailEBean.setCold_move_flag("false");
												else
													detailEBean
															.setCold_move_flag(detailEBean.getCold_move_flag()
																	.equals("Y") ? "true" : "false");
					
												if (detailEBean.getTowage_flag() == null)
													detailEBean.setTowage_flag("false");
												else
													detailEBean.setTowage_flag(detailEBean.getTowage_flag()
															.equals("Y") ? "true" : "false");
					
												list.add(detailEBean);
											}
										}
					
										ControllerUtil.setShowPageGridData(request, "tugHireGrid", list,
												EndorsementDtailEBean.class.getName());
										((EndorsementAction) actn).setDtlBean(null);
					
										ControllerUtil.multiEntryArrangeAll("tugHireGrid", request, list, actn);
										ControllerUtil.setActiveTag(request, "0");
										ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);
										return ControllerUtil.multiEntrySetForward(request, "editTugHire");
						}
						else
						{
										ArrayList al = new ArrayList();
									    al.add(renn);
										try {
											ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
										} catch (Exception e) {
											// TODO Auto-generated catch block
											e.printStackTrace();
										}
							           return tugHireShow(request,response,actn);
						 }

				}
				//**********************************************************************************
				//****************************onGridClickForDetailRecordEditWaterSupply***************
				//**********************************************************************************
						
				@SuppressWarnings({ "rawtypes", "unchecked" })
				public String onGridClickForDetailRecordEditWaterSupply(
						HttpServletRequest request, HttpServletResponse response,
						Object actn) throws Exception {
					String strPKs = (String) request.getParameter("pk");
					String pkArr[] = strPKs.trim().split(",");
					String renn=(String) objLocalRemote1.getValidCertificate(pkArr[1]);
					
					if(renn.equals("T"))
					{
									ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
									EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
									String agentName = (String) objLocalRemote.getAgentName(pkArr[2]);
									ret.setAgentName(agentName);
									ret.setAgentCode(pkArr[2]);
									HttpSession session = request.getSession();
									session.setAttribute("EndorsementHeaderEBean", ret);
				
									session.setAttribute("EDIT", "false");
									session.setAttribute("DETAILCLICKED_EDIT", "false");
									if (ret != null) {
										((EndorsementAction) actn).setBean(ret);
									}
				
									objLocalRemote.agentConvProc(ret.getVessel_no(), "ST/9");
									ArrayList serviceType = (ArrayList) objLocalRemote
											.getEditViewByVCN(pkArr[0],pkArr[2]);
									ArrayList detail = (ArrayList) ModelUtil
											.getArrayListFromPersistanceBag(serviceType.toArray(),
													EndorsementDtailEBean.class.getName());
				
									if (detail != null) {
										for (int i = 0; i < detail.size(); i++) {
											EndorsementDtailEBean dTL = (EndorsementDtailEBean) detail.get(i);
											ArrayList dODList = (ArrayList) ModelUtil
													.getArrayListFromPersistanceBag(dTL
															.getEndorsementDtlOfDtlEBeans().toArray(),
															EndorsementDtlOfDtlEBean.class.getName());
											dTL.setEndorsementDtlOfDtlEBeans(dODList);
				
											if (dODList != null && dODList.size() > 0) {
												EndorsementDtlOfDtlEBean dod = (EndorsementDtlOfDtlEBean) dODList
														.get(0);
												dTL.setDod_pilot_cd(dod.getPilot_cd());
												dTL.setDod_pilot_name(dod.getPilot_name());
												dTL.setDod_qty(dod.getQty());
												dTL.setDod_tug_barge_vessel_no(dod.getTug_barge_vessel_no());
												dTL.setDod_tug_nm(dod.getTug_nm());
											}
										}
									}
				
									
									for (int i = 0; i < serviceType.size(); i++) {
				
										ControllerUtil.multiEntryAddEdit(actn,(EndorsementDtailEBean) serviceType.get(i), "waterSupplyGrid",request, EndorsementDtailEBean.class.getName(),"endorsementDtlOfDtlEBeans", null, null);// M.E.
										String Grid[] = { "waterSupplyGrid" };
										String Ebean[] = { EndorsementDtailEBean.class.getName() };
										ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
									}
									ArrayList<EndorsementDtailEBean> list = new ArrayList<EndorsementDtailEBean>();
									for (int i = 0; i < serviceType.size(); i++) {
										EndorsementDtailEBean detailEBean = (EndorsementDtailEBean) serviceType
												.get(i);
				
										if (detailEBean.getService_type_cd().equalsIgnoreCase("ST/9")) {
											if (detailEBean.getOwned_by_port_flag() == null)
												detailEBean.setOwned_by_port_flag("false");
											else
												detailEBean.setOwned_by_port_flag(detailEBean
														.getOwned_by_port_flag().equals("Y") ? "true"
														: "false");
				
											if (detailEBean.getWharf_crane_avl_flag() == null)
												detailEBean.setWharf_crane_avl_flag("false");
											else
												detailEBean.setWharf_crane_avl_flag(detailEBean
														.getWharf_crane_avl_flag().equals("Y") ? "true"
														: "false");
				
											if (detailEBean.getBerth_type_flag() == null)
												detailEBean.setBerth_type_flag("false");
											else
												detailEBean.setBerth_type_flag(detailEBean
														.getBerth_type_flag().equals("Y") ? "true"
														: "false");
											if (detailEBean.getCold_move_flag() == null)
												detailEBean.setCold_move_flag("false");
											else
												detailEBean
														.setCold_move_flag(detailEBean.getCold_move_flag()
																.equals("Y") ? "true" : "false");
				
											if (detailEBean.getTowage_flag() == null)
												detailEBean.setTowage_flag("false");
											else
												detailEBean.setTowage_flag(detailEBean.getTowage_flag()
														.equals("Y") ? "true" : "false");
				
											list.add(detailEBean);
										}
									}
				
									ControllerUtil.setShowPageGridData(request, "waterSupplyGrid", list,
											EndorsementDtailEBean.class.getName());
									((EndorsementAction) actn).setDtlBean(null);
				
									ControllerUtil.multiEntryArrangeAll("waterSupplyGrid", request, list, actn);
									ControllerUtil.setActiveTag(request, "0");
									ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);
									return ControllerUtil.multiEntrySetForward(request, "editWaterSupply");
						}
						else
						{
										ArrayList al = new ArrayList();
									    al.add(renn);
										try {
											ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
										} catch (Exception e) {
											// TODO Auto-generated catch block
											e.printStackTrace();
										}
							           return waterSupplyShow(request,response,actn);
						 }
				}
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------onGridClickForDetailRecordEdit END-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	/*********************************************************************
	 * 
	 * Method Name: editDetailGridDataForEdit Date of Creation: 22-JUNE-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on DOD page for edit
	 * 
	 ********************************************************************/

		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------editDetailGridDataForEdit START-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	//**********************************************************************************
	//****************************editDetailGridDataForEditBerthHire****************
	//**********************************************************************************
@SuppressWarnings("rawtypes")
public String editDetailGridDataForEditBerthHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("EDIT", "true");
		ControllerUtil.multiEntryGet(actn,
				((EndorsementAction) actn).getDtlBean(), "berthHireGrid", "bean",
				"dtlBean", request);// AB:ME
		bean = ((EndorsementAction) actn).getBean();
		if (bean != null) {
			ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean
					.getCalinv_vcn());
			dtlBean = getDtlBean();
			if (retList.size() > 0) {
				EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
				if (ret != null) {
					dtlBean.setEta_s(ret.getEta_s());
					dtlBean.setEtd_s(ret.getEtd_s());
				}
			}
		}

		session.setAttribute("DETAILCLICKED_EDIT", "true");
		session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
		session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
		session.setAttribute("UOMCODE", dtlBean.getUom_cd());
		session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_BERTHHIRE);
		
		return ControllerUtil.multiEntrySetForward(request, "editBerthHire");

	}


//**********************************************************************************
//****************************editDetailGridDataForEditAnchorage****************
//**********************************************************************************
@SuppressWarnings("rawtypes")
public String editDetailGridDataForEditAnchorage(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	HttpSession session = request.getSession();
	session.setAttribute("EDIT", "true");
	ControllerUtil.multiEntryGet(actn,
			((EndorsementAction) actn).getDtlBean(), "anchorageGrid", "bean",
			"dtlBean", request);// AB:ME
	bean = ((EndorsementAction) actn).getBean();
	if (bean != null) {
		ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean
				.getCalinv_vcn());
		dtlBean = getDtlBean();
		if (retList.size() > 0) {
			EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
			if (ret != null) {
				dtlBean.setEta_s(ret.getEta_s());
				dtlBean.setEtd_s(ret.getEtd_s());
			}
		}
	}

	session.setAttribute("DETAILCLICKED_EDIT", "true");
	session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
	session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
	session.setAttribute("UOMCODE", dtlBean.getUom_cd());
	session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
	ControllerUtil.setPageName(request, EDIT_PAGE_NAME_ANCHORAGE);
	
	return ControllerUtil.multiEntrySetForward(request, "editAnchorage");

}

	//**********************************************************************************
	//****************************editDetailGridDataForEditPilotage********************
	//**********************************************************************************
@SuppressWarnings("rawtypes")
 public String editDetailGridDataForEditPilotage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("EDIT", "true");
		ControllerUtil.multiEntryGet(actn,
				((EndorsementAction) actn).getDtlBean(), "pilotageGrid", "bean",
				"dtlBean", request);// AB:ME
		bean = ((EndorsementAction) actn).getBean();
		if (bean != null) {
			ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean
					.getCalinv_vcn());
			dtlBean = getDtlBean();
			if (retList.size() > 0) {
				EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
				if (ret != null) {
					dtlBean.setEta_s(ret.getEta_s());
					dtlBean.setEtd_s(ret.getEtd_s());
				}
			}
		}

		session.setAttribute("DETAILCLICKED_EDIT", "true");
		session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
		session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
		session.setAttribute("UOMCODE", dtlBean.getUom_cd());
		session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PILOTAGE);
		
		return ControllerUtil.multiEntrySetForward(request, "editPilotage");

	}
	//**********************************************************************************
	//****************************editDetailGridDataForEditPortDues********************
	//**********************************************************************************
@SuppressWarnings("rawtypes")
public String editDetailGridDataForEditPortDues(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("EDIT", "true");
		ControllerUtil.multiEntryGet(actn,
				((EndorsementAction) actn).getDtlBean(), "portDuesGrid", "bean",
				"dtlBean", request);// AB:ME
		bean = ((EndorsementAction) actn).getBean();
		if (bean != null) {
			ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean
					.getCalinv_vcn());
			dtlBean = getDtlBean();
			if (retList.size() > 0) {
				EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
				if (ret != null) {
					dtlBean.setEta_s(ret.getEta_s());
					dtlBean.setEtd_s(ret.getEtd_s());
				}
			}
		}

		session.setAttribute("DETAILCLICKED_EDIT", "true");
		session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
		session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
		session.setAttribute("UOMCODE", dtlBean.getUom_cd());
		session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PORTDUES);
		
		return ControllerUtil.multiEntrySetForward(request, "editPortDues");

	}


	//**********************************************************************************
	//****************************editDetailGridDataForEditMiscPilotage********************
	//**********************************************************************************
@SuppressWarnings("rawtypes")
public String editDetailGridDataForEditMiscPilotage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("EDIT", "true");
		ControllerUtil.multiEntryGet(actn,
				((EndorsementAction) actn).getDtlBean(), "miscPilotageGrid", "bean",
				"dtlBean", request);// AB:ME
		bean = ((EndorsementAction) actn).getBean();
		if (bean != null) {
			ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean
					.getCalinv_vcn());
			dtlBean = getDtlBean();
			if (retList.size() > 0) {
				EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
				if (ret != null) {
					dtlBean.setEta_s(ret.getEta_s());
					dtlBean.setEtd_s(ret.getEtd_s());
				}
			}
		}

		session.setAttribute("DETAILCLICKED_EDIT", "true");
		session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
		session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
		session.setAttribute("UOMCODE", dtlBean.getUom_cd());
		session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_MISCPILOTAGE);
		
		return ControllerUtil.multiEntrySetForward(request, "editMiscPilotage");

	}

//**********************************************************************************
//****************************editDetailGridDataForEditTugHire****************
//**********************************************************************************
@SuppressWarnings("rawtypes")
public String editDetailGridDataForEditTugHire(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	HttpSession session = request.getSession();
	session.setAttribute("EDIT", "true");
	ControllerUtil.multiEntryGet(actn,
			((EndorsementAction) actn).getDtlBean(), "tugHireGrid", "bean",
			"dtlBean", request);// AB:ME
	bean = ((EndorsementAction) actn).getBean();
	if (bean != null) {
		ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean
				.getCalinv_vcn());
		dtlBean = getDtlBean();
		if (retList.size() > 0) {
			EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
			if (ret != null) {
				dtlBean.setEta_s(ret.getEta_s());
				dtlBean.setEtd_s(ret.getEtd_s());
			}
		}
	}

	session.setAttribute("DETAILCLICKED_EDIT", "true");
	session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
	session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
	session.setAttribute("UOMCODE", dtlBean.getUom_cd());
	session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
	ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);
	
	return ControllerUtil.multiEntrySetForward(request, "editTugHire");

}
//**********************************************************************************
//****************************editDetailGridDataForEditWaterSupply****************
//**********************************************************************************
@SuppressWarnings("rawtypes")
public String editDetailGridDataForEditWaterSupply(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	HttpSession session = request.getSession();
	session.setAttribute("EDIT", "true");
	ControllerUtil.multiEntryGet(actn,
			((EndorsementAction) actn).getDtlBean(), "waterSupplyGrid", "bean",
			"dtlBean", request);// AB:ME
	bean = ((EndorsementAction) actn).getBean();
	if (bean != null) {
		ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean
				.getCalinv_vcn());
		dtlBean = getDtlBean();
		if (retList.size() > 0) {
			EndorsementHeaderEBean ret = (EndorsementHeaderEBean) retList.get(0);
			if (ret != null) {
				dtlBean.setEta_s(ret.getEta_s());
				dtlBean.setEtd_s(ret.getEtd_s());
			}
		}
	}

	session.setAttribute("DETAILCLICKED_EDIT", "true");
	session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
	session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
	session.setAttribute("UOMCODE", dtlBean.getUom_cd());
	session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
	ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);
	
	return ControllerUtil.multiEntrySetForward(request, "editWaterSupply");

}
//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------editDetailGridDataForEdit END-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------onOkClickForDetailGridEdit START-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
		//**********************************************************************************
		//****************************onOkClickForDetailGridEditBerthHire********************
		//**********************************************************************************
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onOkClickForDetailGridEditBerthHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		String isDetailClicked = (String) session
				.getAttribute("DETAILCLICKED_EDIT");
		if (isDetailClicked.equals("false")) {
			if (startDateRequired)
				ControllerUtil.setPageErrorMessage(request,
						"Start date is required.");
			else if (endDateRequired)
				ControllerUtil.setPageErrorMessage(request,
						"End date is required.");
			else if (lessThanSysdate)
				ControllerUtil.setPageErrorMessage(request,
						"Start Date should not be Before the System Date");
//			else if (!startDateGetEqETA)
//				ControllerUtil.setPageErrorMessage(request,
//						"Start Date should not be Before than ETA.");
			else if (lessThanStartDate)
				ControllerUtil.setPageErrorMessage(request,
						"End date should not be before than Start Date.");
//			else if (!endDateLessEqETD)
//				ControllerUtil.setPageErrorMessage(request,
//						"End date should be before or equal to ETD.");
			else {

				session.setAttribute("HIDDEN", "false");
				ControllerUtil.multiEntrySetForward(request, "edit");
				session.setAttribute("DETAILCLICKED_EDIT", "false");
				dtlBean = ((EndorsementAction) actn).getDtlBean();

				dtlBean.setIsModified("yes");
				if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
					dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
				if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
					dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
				// String[] otherGridIds = {"headerGrid"};
				// String[] otherEBeans = {EndorsementDtailEBean.class.getName()};
				ControllerUtil.multiEntryAddEdit(actn, dtlBean, "berthHireGrid",
						request, EndorsementDtailEBean.class.getName(),
						"servicePlanDtlOfDtlEBeans", null, null);// M.E.
				dtlBean = ((EndorsementAction) actn).getDtlBean();
				((EndorsementAction) actn).setDtlBean(null);
				ControllerUtil.multiEntrySetForward(request, "editBerthHire");
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_BERTHHIRE);

			}

			String gridIds[] = { "berthHireGrid" };
			String ebeanClassName[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);

		} else {

			session.setAttribute("HIDDEN", "false");
			ControllerUtil.multiEntrySetForward(request, "editBerthHire");
			session.setAttribute("DETAILCLICKED_EDIT", "false");
			dtlBean = ((EndorsementAction) actn).getDtlBean();

			if (dtlBean.getBill_endr_no() != null
					&& dtlBean.getBill_endr_no().length() > 0) {

				System.out.println("Bill Asst No.     :"
						+ dtlBean.getBill_endr_no());

				ArrayList al = new ArrayList();
				al.add("Already Endorsed..");
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_ERROR);
				dtlBean.setIsModified("no");
			} else {

				dtlBean.setIsModified("yes");

			}
			if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
				dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
			if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
				dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
			// String[] otherGridIds = {"headerGrid"};

			// String[] otherEBeans = {EndorsementDtailEBean.class.getName()};
			ControllerUtil.multiEntryAddEdit(actn, dtlBean, "berthHireGrid", request,
					EndorsementDtailEBean.class.getName(),
					"endorsementDtlOfDtlEBeans", null, null);// M.E.
			dtlBean = ((EndorsementAction) actn).getDtlBean();
			((EndorsementAction) actn).setDtlBean(null);

			ControllerUtil.multiEntrySetForward(request, "editBerthHire");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME_BERTHHIRE);

		}

		return ControllerUtil.multiEntryGetForward(request);// M.E.

	}
	
	
				//**********************************************************************************
				//****************************onOkClickForDetailGridEditAnchorage*******************
				//**********************************************************************************
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onOkClickForDetailGridEditAnchorage(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	HttpSession session = request.getSession();

	session.setAttribute("EDIT", "false");
	String isDetailClicked = (String) session
			.getAttribute("DETAILCLICKED_EDIT");
	if (isDetailClicked.equals("false")) {
		if (startDateRequired)
			ControllerUtil.setPageErrorMessage(request,
					"Start date is required.");
		else if (endDateRequired)
			ControllerUtil.setPageErrorMessage(request,
					"End date is required.");
		else if (lessThanSysdate)
			ControllerUtil.setPageErrorMessage(request,
					"Start Date should not be Before the System Date");
//		else if (!startDateGetEqETA)
//			ControllerUtil.setPageErrorMessage(request,
//					"Start Date should not be Before than ETA.");
		else if (lessThanStartDate)
			ControllerUtil.setPageErrorMessage(request,
					"End date should not be before than Start Date.");
//		else if (!endDateLessEqETD)
//			ControllerUtil.setPageErrorMessage(request,
//					"End date should  be before or equal to ETD.");
		else {

			session.setAttribute("HIDDEN", "false");
			ControllerUtil.multiEntrySetForward(request, "edit");
			session.setAttribute("DETAILCLICKED_EDIT", "false");
			dtlBean = ((EndorsementAction) actn).getDtlBean();

			dtlBean.setIsModified("yes");
			if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
				dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
			if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
				dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
			// String[] otherGridIds = {"headerGrid"};
			// String[] otherEBeans = {EndorsementDtailEBean.class.getName()};
			ControllerUtil.multiEntryAddEdit(actn, dtlBean, "anchorageGrid",
					request, EndorsementDtailEBean.class.getName(),
					"servicePlanDtlOfDtlEBeans", null, null);// M.E.
			dtlBean = ((EndorsementAction) actn).getDtlBean();
			((EndorsementAction) actn).setDtlBean(null);
			ControllerUtil.multiEntrySetForward(request, "editAnchorage");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME_ANCHORAGE);

		}

		String gridIds[] = { "anchorageGrid" };
		String ebeanClassName[] = { EndorsementDtailEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, gridIds,
				ebeanClassName);

	} else {

		session.setAttribute("HIDDEN", "false");
		ControllerUtil.multiEntrySetForward(request, "editAnchorage");
		session.setAttribute("DETAILCLICKED_EDIT", "false");
		dtlBean = ((EndorsementAction) actn).getDtlBean();

		if (dtlBean.getBill_endr_no() != null
				&& dtlBean.getBill_endr_no().length() > 0) {

			System.out.println("Bill Asst No.     :"
					+ dtlBean.getBill_endr_no());

			ArrayList al = new ArrayList();
			al.add("Already Endorsed..");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
			dtlBean.setIsModified("no");
		} else {

			dtlBean.setIsModified("yes");

		}
		if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
			dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
		if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
			dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
		// String[] otherGridIds = {"headerGrid"};

		// String[] otherEBeans = {EndorsementDtailEBean.class.getName()};
		ControllerUtil.multiEntryAddEdit(actn, dtlBean, "anchorageGrid", request,
				EndorsementDtailEBean.class.getName(),
				"endorsementDtlOfDtlEBeans", null, null);// M.E.
		dtlBean = ((EndorsementAction) actn).getDtlBean();
		((EndorsementAction) actn).setDtlBean(null);

		ControllerUtil.multiEntrySetForward(request, "editAnchorage");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_ANCHORAGE);

	}

	return ControllerUtil.multiEntryGetForward(request);// M.E.

}
				//**********************************************************************************
				//****************************onOkClickForDetailGridEditPilotage********************
				//**********************************************************************************
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String onOkClickForDetailGridEditPilotage(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
			HttpSession session = request.getSession();
			String isDetailClicked = (String) session
					.getAttribute("DETAILCLICKED_EDIT");
			if (isDetailClicked.equals("false")) {
				if (startDateRequired)
					ControllerUtil.setPageErrorMessage(request,
							"Start date is required.");
				else if (endDateRequired)
					ControllerUtil.setPageErrorMessage(request,
							"End date is required.");
				else if (lessThanSysdate)
					ControllerUtil.setPageErrorMessage(request,
							"Start Date should not be Before the System Date");
//				else if (!startDateGetEqETA)
//					ControllerUtil.setPageErrorMessage(request,
//							"Start Date should not be Before than ETA.");
				else if (lessThanStartDate)
					ControllerUtil.setPageErrorMessage(request,
							"End date should not be before than Start Date.");
//				else if (!endDateLessEqETD)
//					ControllerUtil.setPageErrorMessage(request,
//							"End date should  be before or equal to ETD.");
				else {

					session.setAttribute("HIDDEN", "false");
					ControllerUtil.multiEntrySetForward(request, "edit");
					session.setAttribute("DETAILCLICKED_EDIT", "false");
					dtlBean.setIsModified("yes");
					dtlBean = ((EndorsementAction) actn).getDtlBean();
					dtlBean.setUom_cd("U/126");
					dtlBean.setUom_desc("GRT");
					dtlBean.setIsModified("yes");
					
					
					if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
						dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
					if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
						dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
					if(dtlBean.getTotal_qty()==null||dtlBean.getTotal_qty().length()<1)
						dtlBean.setTotal_qty((String)session.getAttribute("TOTALQUANTITY"));
					
					ControllerUtil.multiEntryAddEdit(actn, dtlBean, "pilotageGrid",request, EndorsementDtailEBean.class.getName(),"servicePlanDtlOfDtlEBeans", null, null);// M.E.
					dtlBean = ((EndorsementAction) actn).getDtlBean();
					((EndorsementAction) actn).setDtlBean(null);
					ControllerUtil.multiEntrySetForward(request, "editPilotage");
					ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PILOTAGE);

				}

				String gridIds[] = { "pilotageGrid" };
				String ebeanClassName[] = { EndorsementDtailEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);

			} else {

				session.setAttribute("HIDDEN", "false");
				ControllerUtil.multiEntrySetForward(request, "editPilotage");
				session.setAttribute("DETAILCLICKED_EDIT", "false");
				dtlBean = ((EndorsementAction) actn).getDtlBean();
				
				if (dtlBean.getBill_endr_no() != null
						&& dtlBean.getBill_endr_no().length() > 0) {

					System.out.println("Bill Asst No.     :"
							+ dtlBean.getBill_endr_no());

					ArrayList al = new ArrayList();
					al.add("Already Endorsed..");
					ControllerUtil.setPopupMessage(request, response, al,
							ControllerUtil.POPUP_MESSAGE_ERROR);
					dtlBean.setIsModified("no");
				} else {

					dtlBean.setIsModified("yes");

				}
				dtlBean.setUom_cd("U/126");
				dtlBean.setUom_desc("GRT");
				dtlBean.setIsModified("yes");
				if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
					dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
				if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
					dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
				if(dtlBean.getTotal_qty()==null||dtlBean.getTotal_qty().length()<1)
					dtlBean.setTotal_qty((String)session.getAttribute("TOTALQUANTITY"));
				ControllerUtil.multiEntryAddEdit(actn, dtlBean, "pilotageGrid", request,
						EndorsementDtailEBean.class.getName(),
						"endorsementDtlOfDtlEBeans", null, null);// M.E.
				dtlBean = ((EndorsementAction) actn).getDtlBean();
				((EndorsementAction) actn).setDtlBean(null);

				ControllerUtil.multiEntrySetForward(request, "editPilotage");
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PILOTAGE);

			}

			return ControllerUtil.multiEntryGetForward(request);// M.E.

		}
		
				//**********************************************************************************
				//****************************onOkClickForDetailGridEditPortDues********************
				//**********************************************************************************
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onOkClickForDetailGridEditPortDues(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		String isDetailClicked = (String) session
				.getAttribute("DETAILCLICKED_EDIT");
		if (isDetailClicked.equals("false")) {
			if (startDateRequired)
				ControllerUtil.setPageErrorMessage(request,
						"Start date is required.");
			else if (endDateRequired)
				ControllerUtil.setPageErrorMessage(request,
						"End date is required.");
			else if (lessThanSysdate)
				ControllerUtil.setPageErrorMessage(request,
						"Start Date should not be Before the System Date");
//			else if (!startDateGetEqETA)
//				ControllerUtil.setPageErrorMessage(request,
//						"Start Date should not be Before than ETA.");
			else if (lessThanStartDate)
				ControllerUtil.setPageErrorMessage(request,
						"End date should not be before than Start Date.");
//			else if (!endDateLessEqETD)
//				ControllerUtil.setPageErrorMessage(request,
//						"End date should  be before or equal to ETD.");
			else {

				session.setAttribute("HIDDEN", "false");
				ControllerUtil.multiEntrySetForward(request, "edit");
				session.setAttribute("DETAILCLICKED_EDIT", "false");
				dtlBean.setIsModified("yes");
				dtlBean = ((EndorsementAction) actn).getDtlBean();
				dtlBean.setUom_cd("U/126");
				dtlBean.setUom_desc("GRT");
				dtlBean.setIsModified("yes");
				if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
					dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
				if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
					dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
				if(dtlBean.getTotal_qty()==null||dtlBean.getTotal_qty().length()<1)
					dtlBean.setTotal_qty((String)session.getAttribute("TOTALQUANTITY"));
				ControllerUtil.multiEntryAddEdit(actn, dtlBean, "portDuesGrid",request, EndorsementDtailEBean.class.getName(),"servicePlanDtlOfDtlEBeans", null, null);// M.E.
				dtlBean = ((EndorsementAction) actn).getDtlBean();
				((EndorsementAction) actn).setDtlBean(null);
				ControllerUtil.multiEntrySetForward(request, "editPortDues");
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PORTDUES);

			}

			String gridIds[] = { "portDuesGrid" };
			String ebeanClassName[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);

		} else {

			session.setAttribute("HIDDEN", "false");
			ControllerUtil.multiEntrySetForward(request, "editPortDues");
			session.setAttribute("DETAILCLICKED_EDIT", "false");
			dtlBean = ((EndorsementAction) actn).getDtlBean();
			
			if (dtlBean.getBill_endr_no() != null
					&& dtlBean.getBill_endr_no().length() > 0) {

				System.out.println("Bill Asst No.     :"
						+ dtlBean.getBill_endr_no());

				ArrayList al = new ArrayList();
				al.add("Already Endorsed..");
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_ERROR);
				dtlBean.setIsModified("no");
			} else {

				dtlBean.setIsModified("yes");

			}
			dtlBean.setUom_cd("U/126");
			dtlBean.setUom_desc("GRT");
			dtlBean.setIsModified("yes");
			if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
				dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
			if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
				dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
			if(dtlBean.getTotal_qty()==null||dtlBean.getTotal_qty().length()<1)
				dtlBean.setTotal_qty((String)session.getAttribute("TOTALQUANTITY"));
			ControllerUtil.multiEntryAddEdit(actn, dtlBean, "portDuesGrid", request,
					EndorsementDtailEBean.class.getName(),
					"endorsementDtlOfDtlEBeans", null, null);// M.E.
			dtlBean = ((EndorsementAction) actn).getDtlBean();
			((EndorsementAction) actn).setDtlBean(null);

			ControllerUtil.multiEntrySetForward(request, "editPortDues");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PORTDUES);

		}

		return ControllerUtil.multiEntryGetForward(request);// M.E.

	}
	
	
				//**********************************************************************************
				//****************************onOkClickForDetailGridEditMiscPilotage****************
				//**********************************************************************************
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String onOkClickForDetailGridEditMiscPilotage(HttpServletRequest request,
		HttpServletResponse response, Object actn) throws Exception {
	HttpSession session = request.getSession();
	String isDetailClicked = (String) session
			.getAttribute("DETAILCLICKED_EDIT");
	if (isDetailClicked.equals("false")) {
		if (startDateRequired)
			ControllerUtil.setPageErrorMessage(request,
					"Start date is required.");
		else if (endDateRequired)
			ControllerUtil.setPageErrorMessage(request,
					"End date is required.");
		else if (lessThanSysdate)
			ControllerUtil.setPageErrorMessage(request,
					"Start Date should not be Before the System Date");
//		else if (!startDateGetEqETA)
//			ControllerUtil.setPageErrorMessage(request,
//					"Start Date should not be Before than ETA.");
		else if (lessThanStartDate)
			ControllerUtil.setPageErrorMessage(request,
					"End date should not be before than Start Date.");
//		else if (!endDateLessEqETD)
//			ControllerUtil.setPageErrorMessage(request,
//					"End date should  be before or equal to ETD.");
		else {

			session.setAttribute("HIDDEN", "false");
			ControllerUtil.multiEntrySetForward(request, "edit");
			session.setAttribute("DETAILCLICKED_EDIT", "false");
			dtlBean.setIsModified("yes");
			dtlBean = ((EndorsementAction) actn).getDtlBean();
			if(dtlBean.getService_cd().equalsIgnoreCase("S/13"))
			{
				dtlBean.setUom_cd("U/7");
				dtlBean.setUom_desc("MINUTES");
			}
			else{dtlBean.setUom_cd("U/126");
			dtlBean.setUom_desc("GRT");}
			dtlBean.setIsModified("yes");
			if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
				dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
			if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
				dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
			if(dtlBean.getTotal_qty()==null||dtlBean.getTotal_qty().length()<1)
				dtlBean.setTotal_qty((String)session.getAttribute("TOTALQUANTITY"));
			ControllerUtil.multiEntryAddEdit(actn, dtlBean, "miscPilotageGrid",request, EndorsementDtailEBean.class.getName(),"servicePlanDtlOfDtlEBeans", null, null);// M.E.
			dtlBean = ((EndorsementAction) actn).getDtlBean();
			((EndorsementAction) actn).setDtlBean(null);
			ControllerUtil.multiEntrySetForward(request, "editMiscPilotage");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME_MISCPILOTAGE);

		}

		String gridIds[] = { "miscPilotageGrid" };
		String ebeanClassName[] = { EndorsementDtailEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, gridIds,
				ebeanClassName);

	} else {

		session.setAttribute("HIDDEN", "false");
		ControllerUtil.multiEntrySetForward(request, "editMiscPilotage");
		session.setAttribute("DETAILCLICKED_EDIT", "false");
		dtlBean = ((EndorsementAction) actn).getDtlBean();
		
		if (dtlBean.getBill_endr_no() != null
				&& dtlBean.getBill_endr_no().length() > 0) {

			System.out.println("Bill Asst No.     :"
					+ dtlBean.getBill_endr_no());

			ArrayList al = new ArrayList();
			al.add("Already Endorsed..");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
			dtlBean.setIsModified("no");
		} else {

			dtlBean.setIsModified("yes");

		}
		if(dtlBean.getService_cd().equalsIgnoreCase("S/13"))
		{
			dtlBean.setUom_cd("U/7");
			dtlBean.setUom_desc("MINUTES");
		}
		else{dtlBean.setUom_cd("U/126");
		dtlBean.setUom_desc("GRT");}
		dtlBean.setIsModified("yes");
		if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
			dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
		if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
			dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
		if(dtlBean.getTotal_qty()==null||dtlBean.getTotal_qty().length()<1)
			dtlBean.setTotal_qty((String)session.getAttribute("TOTALQUANTITY"));
		ControllerUtil.multiEntryAddEdit(actn, dtlBean, "miscPilotageGrid", request,
				EndorsementDtailEBean.class.getName(),
				"endorsementDtlOfDtlEBeans", null, null);// M.E.
		dtlBean = ((EndorsementAction) actn).getDtlBean();
		((EndorsementAction) actn).setDtlBean(null);

		ControllerUtil.multiEntrySetForward(request, "editMiscPilotage");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_MISCPILOTAGE);

	}

	return ControllerUtil.multiEntryGetForward(request);// M.E.

}

	
	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------onOkClickForDetailGridEdit END-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@	
	
	

		//**********************************************************************************
		//****************************onOkClickForDetailGridEditTugHire*******************
		//**********************************************************************************
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String onOkClickForDetailGridEditTugHire(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
				HttpSession session = request.getSession();
				
				session.setAttribute("EDIT", "false");
				String isDetailClicked = (String) session
					.getAttribute("DETAILCLICKED_EDIT");
				if (isDetailClicked.equals("false")) {
				if (startDateRequired)
					ControllerUtil.setPageErrorMessage(request,
							"Start date is required.");
				else if (endDateRequired)
					ControllerUtil.setPageErrorMessage(request,
							"End date is required.");
				else if (lessThanSysdate)
					ControllerUtil.setPageErrorMessage(request,
							"Start Date should not be Before the System Date");
//				else if (!startDateGetEqETA)
//					ControllerUtil.setPageErrorMessage(request,
//							"Start Date should not be Before than ETA.");
				else if (lessThanStartDate)
					ControllerUtil.setPageErrorMessage(request,
							"End date should not be before than Start Date.");
//				else if (!endDateLessEqETD)
//					ControllerUtil.setPageErrorMessage(request,
//							"End date should  be before or equal to ETD.");
				else {
				
					session.setAttribute("HIDDEN", "false");
					ControllerUtil.multiEntrySetForward(request, "edit");
					session.setAttribute("DETAILCLICKED_EDIT", "false");
					dtlBean = ((EndorsementAction) actn).getDtlBean();
				
					dtlBean.setIsModified("yes");
					if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
						dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
					if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
						dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
					// String[] otherGridIds = {"headerGrid"};
					// String[] otherEBeans = {EndorsementDtailEBean.class.getName()};
					ControllerUtil.multiEntryAddEdit(actn, dtlBean, "tugHireGrid",
							request, EndorsementDtailEBean.class.getName(),
							"servicePlanDtlOfDtlEBeans", null, null);// M.E.
					dtlBean = ((EndorsementAction) actn).getDtlBean();
					((EndorsementAction) actn).setDtlBean(null);
					ControllerUtil.multiEntrySetForward(request, "editTugHire");
					ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);
				
				}
				
				String gridIds[] = { "tugHireGrid" };
				String ebeanClassName[] = { EndorsementDtailEBean.class.getName() };
				
				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);
				
				} else {
				
				session.setAttribute("HIDDEN", "false");
				ControllerUtil.multiEntrySetForward(request, "editTugHire");
				session.setAttribute("DETAILCLICKED_EDIT", "false");
				dtlBean = ((EndorsementAction) actn).getDtlBean();
				
				if (dtlBean.getBill_endr_no() != null
						&& dtlBean.getBill_endr_no().length() > 0) {
				
					System.out.println("Bill Asst No.     :"
							+ dtlBean.getBill_endr_no());
				
					ArrayList al = new ArrayList();
					al.add("Already Endorsed..");
					ControllerUtil.setPopupMessage(request, response, al,
							ControllerUtil.POPUP_MESSAGE_ERROR);
					dtlBean.setIsModified("no");
				} else {
				
					dtlBean.setIsModified("yes");
				
				}
				if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
					dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
				if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
					dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
				// String[] otherGridIds = {"headerGrid"};
				
				// String[] otherEBeans = {EndorsementDtailEBean.class.getName()};
				ControllerUtil.multiEntryAddEdit(actn, dtlBean, "tugHireGrid", request,
						EndorsementDtailEBean.class.getName(),
						"endorsementDtlOfDtlEBeans", null, null);// M.E.
				dtlBean = ((EndorsementAction) actn).getDtlBean();
				((EndorsementAction) actn).setDtlBean(null);
				
				ControllerUtil.multiEntrySetForward(request, "editTugHire");
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);
				
				}
				
				return ControllerUtil.multiEntryGetForward(request);// M.E.
				
		}
		

		//**********************************************************************************
		//****************************onOkClickForDetailGridEditWaterSupply*******************
		//**********************************************************************************
		@SuppressWarnings({ "rawtypes", "unchecked" })
		public String onOkClickForDetailGridEditWaterSupply(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
				HttpSession session = request.getSession();
				
				session.setAttribute("EDIT", "false");
				String isDetailClicked = (String) session
					.getAttribute("DETAILCLICKED_EDIT");
				if (isDetailClicked.equals("false")) {
				if (startDateRequired)
					ControllerUtil.setPageErrorMessage(request,
							"Start date is required.");
				else if (endDateRequired)
					ControllerUtil.setPageErrorMessage(request,
							"End date is required.");
				else if (lessThanSysdate)
					ControllerUtil.setPageErrorMessage(request,
							"Start Date should not be Before the System Date");
//				else if (!startDateGetEqETA)
//					ControllerUtil.setPageErrorMessage(request,
//							"Start Date should not be Before than ETA.");
				else if (lessThanStartDate)
					ControllerUtil.setPageErrorMessage(request,
							"End date should not be before than Start Date.");
//				else if (!endDateLessEqETD)
//					ControllerUtil.setPageErrorMessage(request,
//							"End date should  be before or equal to ETD.");
				else {
				
					session.setAttribute("HIDDEN", "false");
					ControllerUtil.multiEntrySetForward(request, "edit");
					session.setAttribute("DETAILCLICKED_EDIT", "false");
					dtlBean = ((EndorsementAction) actn).getDtlBean();
				
					dtlBean.setIsModified("yes");
					if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
						dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
					if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
						dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
					// String[] otherGridIds = {"headerGrid"};
					// String[] otherEBeans = {EndorsementDtailEBean.class.getName()};
					ControllerUtil.multiEntryAddEdit(actn, dtlBean, "waterSupplyGrid",
							request, EndorsementDtailEBean.class.getName(),
							"servicePlanDtlOfDtlEBeans", null, null);// M.E.
					dtlBean = ((EndorsementAction) actn).getDtlBean();
					((EndorsementAction) actn).setDtlBean(null);
					ControllerUtil.multiEntrySetForward(request, "editWaterSupply");
					ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);
				
				}
				
				String gridIds[] = { "waterSupplyGrid" };
				String ebeanClassName[] = { EndorsementDtailEBean.class.getName() };
				
				ControllerUtil.multiEntryRefreshData(request, gridIds,
						ebeanClassName);
				
				} else {
				
				session.setAttribute("HIDDEN", "false");
				ControllerUtil.multiEntrySetForward(request, "waterSupplyGrid");
				session.setAttribute("DETAILCLICKED_EDIT", "false");
				dtlBean = ((EndorsementAction) actn).getDtlBean();
				
				if (dtlBean.getBill_endr_no() != null
						&& dtlBean.getBill_endr_no().length() > 0) {
				
					System.out.println("Bill Asst No.     :"
							+ dtlBean.getBill_endr_no());
				
					ArrayList al = new ArrayList();
					al.add("Already Endorsed..");
					ControllerUtil.setPopupMessage(request, response, al,
							ControllerUtil.POPUP_MESSAGE_ERROR);
					dtlBean.setIsModified("no");
				} else {
				
					dtlBean.setIsModified("yes");
				
				}
				if(dtlBean.getStart_date_s()==null||dtlBean.getStart_date_s().length()<1)
					dtlBean.setStart_date_s((String)session.getAttribute("STARTDATE"));
				if(dtlBean.getEnd_date_s()==null||dtlBean.getEnd_date_s().length()<1)
					dtlBean.setEnd_date_s((String)session.getAttribute("ENDDATE"));
				// String[] otherGridIds = {"headerGrid"};
				
				// String[] otherEBeans = {EndorsementDtailEBean.class.getName()};
				ControllerUtil.multiEntryAddEdit(actn, dtlBean, "waterSupplyGrid", request,
						EndorsementDtailEBean.class.getName(),
						"endorsementDtlOfDtlEBeans", null, null);// M.E.
				dtlBean = ((EndorsementAction) actn).getDtlBean();
				((EndorsementAction) actn).setDtlBean(null);
				
				ControllerUtil.multiEntrySetForward(request, "editWaterSupply");
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);
				
				}
				
				return ControllerUtil.multiEntryGetForward(request);// M.E.
				
}
		
		
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------onGridDeleteClickForEndorsementEdit START-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	/*********************************************************************
	 * 
	 * Method Name: formValidate Date of Creation: 22-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForEndorsementEditBerthHire(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EndorsementDtailEBean.class,
				"berthHireGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "EndorsementDtailEBean";
			if (pkValArry.length > 3)// when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_BERTHHIRE);
			}

			
		}

		if (ret == null || ((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Berth Hire Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

			String otherGrid[] = { "berthHireGrid" };
			String otherEbean[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Berth Hire");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((EndorsementAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForEndorsementEditAnchorage(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EndorsementDtailEBean.class,
				"anchorageGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "EndorsementDtailEBean";
			if (pkValArry.length > 3)// when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_ANCHORAGE);
			}

			
		}

		if (ret == null || ((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Anchorage Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

			String otherGrid[] = { "anchorageGrid" };
			String otherEbean[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Anchorage");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((EndorsementAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForEndorsementPilotage(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EndorsementDtailEBean.class,
				"pilotageGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "EndorsementDtailEBean";
			if (pkValArry.length > 3)// when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PILOTAGE);
			}

			
		}

		if (ret == null || ((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Pilotage Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

			String otherGrid[] = { "pilotageGrid" };
			String otherEbean[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Pilotage");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((EndorsementAction) actn).setDtlBean(null);
		return ControllerUtil.multiEntryGetForward(request);
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForEndorsementPortDues(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EndorsementDtailEBean.class,
				"portDuesGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "EndorsementDtailEBean";
			if (pkValArry.length > 3)// when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_PORTDUES);
			}

			
		}

		if (ret == null || ((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Port Dues Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

			String otherGrid[] = { "portDuesGrid" };
			String otherEbean[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Port Dues");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((EndorsementAction) actn).setDtlBean(null);
		return ControllerUtil.multiEntryGetForward(request);
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForEndorsementMiscPilotage(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EndorsementDtailEBean.class,
				"miscPilotageGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "EndorsementDtailEBean";
			if (pkValArry.length > 3)// when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_MISCPILOTAGE);
			}

			
		}

		if (ret == null || ((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Misc. Pilotage Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

			String otherGrid[] = { "miscPilotageGrid" };
			String otherEbean[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Misc. Pilotage");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((EndorsementAction) actn).setDtlBean(null);
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------onGridDeleteClickForEndorsementEdit END-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	
	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------filteredShow START-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
	@SuppressWarnings("rawtypes")	
	public String filteredShowBerthHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String vesselNo = request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vslName_rs");
		String calinvVcn = request.getParameter("calinv_vcn_rs");
		String vesselTypeNm = request.getParameter("vessel_type_rs");
		String imo = request.getParameter("imo_number_rs");
		String agentNm = request.getParameter("agentName_rs");
		String agentCode = request.getParameter("agentCode_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = { vesselNo, vesselNm, calinvVcn, vesselTypeNm, imo,
				agentNm,agentCode, sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),"BHE" };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					EndorsementHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_BERTHHIRE);
		return "berthHireShow"; // Forward name

	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForEndorsementEditTugHire(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EndorsementDtailEBean.class,
				"tugHireGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "EndorsementDtailEBean";
			if (pkValArry.length > 3)// when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);
			}

			
		}

		if (ret == null || ((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Tug Hire Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

			String otherGrid[] = { "tugHireGrid" };
			String otherEbean[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Tug Hire");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((EndorsementAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForEndorsementEditWaterSupply(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, EndorsementDtailEBean.class,
				"waterSupplyGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "EndorsementDtailEBean";
			if (pkValArry.length > 3)// when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);
			}

			
		}

		if (ret == null || ((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Water Supply Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

			String otherGrid[] = { "waterSupplyGrid" };
			String otherEbean[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Water Supply");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((EndorsementAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	@SuppressWarnings("rawtypes")
	public String filteredShowAnchorage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String vesselNo = request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vslName_rs");
		String calinvVcn = request.getParameter("calinv_vcn_rs");
		String vesselTypeNm = request.getParameter("vessel_type_rs");
		String imo = request.getParameter("imo_number_rs");
		String agentNm = request.getParameter("agentName_rs");
		String agentCode = request.getParameter("agentCode_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = { vesselNo, vesselNm, calinvVcn, vesselTypeNm, imo,
				agentNm,agentCode, sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),"ANE" };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					EndorsementHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_ANCHORAGE);
		return "anchorageOperationShow"; // Forward name

	}
	@SuppressWarnings("rawtypes")
	public String filteredShowPilotage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String vesselNo = request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vslName_rs");
		String calinvVcn = request.getParameter("calinv_vcn_rs");
		String vesselTypeNm = request.getParameter("vessel_type_rs");
		String imo = request.getParameter("imo_number_rs");
		String agentNm = request.getParameter("agentName_rs");
		String agentCode = request.getParameter("agentCode_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = { vesselNo, vesselNm, calinvVcn, vesselTypeNm, imo,
				agentNm,agentCode, sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),"PLE" };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					EndorsementHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_PILOTAGE);
		return "pilotageShow"; // Forward name

	}
	@SuppressWarnings("rawtypes")
	public String filteredShowPortDues(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String vesselNo = request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vslName_rs");
		String calinvVcn = request.getParameter("calinv_vcn_rs");
		String vesselTypeNm = request.getParameter("vessel_type_rs");
		String imo = request.getParameter("imo_number_rs");
		String agentNm = request.getParameter("agentName_rs");
		String agentCode = request.getParameter("agentCode_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = { vesselNo, vesselNm, calinvVcn, vesselTypeNm, imo,
				agentNm,agentCode, sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),"PDE"};

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					EndorsementHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_PORTDUES);
		return "portDuesShow"; // Forward name

	}
	@SuppressWarnings("rawtypes")
	public String filteredShowMiscPilotage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String vesselNo = request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vslName_rs");
		String calinvVcn = request.getParameter("calinv_vcn_rs");
		String vesselTypeNm = request.getParameter("vessel_type_rs");
		String imo = request.getParameter("imo_number_rs");
		String agentNm = request.getParameter("agentName_rs");
		String agentCode = request.getParameter("agentCode_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = { vesselNo, vesselNm, calinvVcn, vesselTypeNm, imo,
				agentNm,agentCode, sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),"POE" };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					EndorsementHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_MISCPILOTAGE);
		return "miscPilotageShow"; // Forward name

	}
	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@--------filteredShow END-------@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@	
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		String vTask = (String) request.getParameter("task");
		
		
		if (vTask != null && vTask.length() > 0
				&& vTask.equals("onOkClickForDetailGridEditPilotage")) {
			return validateDetail(request, response, actn, "editPilotage");
		}
		if (vTask != null && vTask.length() > 0
				&& vTask.equals("onOkClickForDetailGridEditBerthHire")) {
			return validateDetail(request, response, actn, "editBerthHire");
		}
		if (vTask != null && vTask.length() > 0
				&& vTask.equals("onOkClickForDetailGridEditAnchorage")) {
			return validateDetail(request, response, actn, "editAnchorage");
		}
		if (vTask != null && vTask.length() > 0
				&& vTask.equals("onOkClickForDetailGridEditPortDues")) {
			return validateDetail(request, response, actn, "editPortDues");
		}
		if (vTask != null && vTask.length() > 0
				&& vTask.equals("onOkClickForDetailGridEditMiscPilotage")) {
			return validateDetail(request, response, actn, "editMiscPilotage");
		}
		if (vTask != null && vTask.length() > 0
				&& vTask.equals("onOkClickForDetailGridEditTugHire")) {
			return validateDetail(request, response, actn, "editTugHire");
		}
		if (vTask != null && vTask.length() > 0
				&& vTask.equals("onOkClickForDetailGridEditWaterSupply")) {
			return validateDetail(request, response, actn, "editWaterSupply");
		}
		return null;
	}
	@SuppressWarnings("rawtypes")
	public String filteredShowTugHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String vesselNo = request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vslName_rs");
		String calinvVcn = request.getParameter("calinv_vcn_rs");
		String vesselTypeNm = request.getParameter("vessel_type_rs");
		String imo = request.getParameter("imo_number_rs");
		String agentNm = request.getParameter("agentName_rs");
		String agentCode = request.getParameter("agentCode_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = { vesselNo, vesselNm, calinvVcn, vesselTypeNm, imo,
				agentNm,agentCode, sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),"TGE"  };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					EndorsementHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_TUGHIRE);
		return "tugHireShow"; // Forward name

	}
	@SuppressWarnings("rawtypes")
	public String filteredShowWaterSupply(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String vesselNo = request.getParameter("vessel_no_rs");
		String vesselNm = request.getParameter("vslName_rs");
		String calinvVcn = request.getParameter("calinv_vcn_rs");
		String vesselTypeNm = request.getParameter("vessel_type_rs");
		String imo = request.getParameter("imo_number_rs");
		String agentNm = request.getParameter("agentName_rs");
		String agentCode = request.getParameter("agentCode_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = { vesselNo, vesselNm, calinvVcn, vesselTypeNm, imo,
				agentNm,agentCode, sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),"TGE" };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					EndorsementHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_WATERSUPPLY);
		return "waterSupplyShow"; // Forward name

	}
	/*********************************************************************
	 * 
	 * Method Name: validateDetail Date of Creation: 22-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	private Object validateDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		boolean found = false;
		lessThanSysdate = false;
		lessThanStartDate = false;
		startDateRequired = false;
		endDateRequired = false;
		endDateLessEqETD = false;
		startDateGetEqETA = false;
		HttpSession session = request.getSession();
		String serviceType = null;
		String uom = null;
		if (actn != null) {

			dtlBean = ((EndorsementAction) actn).getDtlBean();

			if (dtlBean.getEta_s() == null || dtlBean.getEta_s().length() < 1 || dtlBean.getEtd_s() == null	|| dtlBean.getEtd_s().length() < 1) 
			{
				bean = ((EndorsementAction) actn).getBean();
				String etaEtd = objLocalRemote.getEtaEtdByVesselNumber(bean.getCalinv_vcn());
				String et[] = etaEtd.split("#");
				dtlBean.setEta_s(et[0]);
				dtlBean.setEtd_s(et[1]);

			}

			System.out.println("ETA====" + dtlBean.getEta_s() + " ETD========="	+ dtlBean.getEtd_s());
			serviceType = dtlBean.getService_type().toUpperCase();
			uom = dtlBean.getUom_desc();
		}
		if (dtlBean != null)
		{
									if(serviceType.equalsIgnoreCase("PORT DUES")||serviceType.equalsIgnoreCase("PILOTAGE"))
									{
										if (dtlBean.getService_cd() == null	|| dtlBean.getService_cd().equals("")|| dtlBean.getService_cd().length() <= 0) 
										{
											addFieldError("dtlBean.service_cd",	"Service Description is required");
											found = true;
										}
										endDateLessEqETD = true;
										startDateGetEqETA = true;
									}
			
			else
			{
				
				if(serviceType.equalsIgnoreCase("MISCELLANEOUS PILOTAGE"))
				{
					if(dtlBean.getService_cd().equalsIgnoreCase("S/13"))
					{
						if (dtlBean.getService_cd() == null	|| dtlBean.getService_cd().equals("")|| dtlBean.getService_cd().length() <= 0) 
						{
							addFieldError("dtlBean.service_cd",	"Service Description is required");
							found = true;
						}
						endDateLessEqETD = true;
						startDateGetEqETA = true;

						startDateRequired = false;
						endDateRequired = false;
						
					}
					else
					{

						

						if (dtlBean.getService_type() == null || dtlBean.getService_type().equals("")|| dtlBean.getService_type().length() <= 0) 
						{
							addFieldError("dtlBean.service_type","Service Type is required");
							found = true;
						}
						if (dtlBean.getService_cd() == null	|| dtlBean.getService_cd().equals("")|| dtlBean.getService_cd().length() <= 0)
						{
							addFieldError("dtlBean.service_cd","Service Description is required");
							found = true;
						}

						if (dtlBean.getStart_date_s() == null|| dtlBean.getStart_date_s().length() <= 0) 
						{
							startDateRequired = true;
						} 
						else if (dtlBean.getEta() != null && dtlBean.getStart_date() != null) 
						{
							if (dtlBean.getEta().before(dtlBean.getStart_date())|| dtlBean.getStart_date().equals(dtlBean.getEta()))
							{
								startDateGetEqETA = true;
							}
						}
					

						if (dtlBean.getEnd_date_s() == null	|| dtlBean.getEnd_date_s().length() <= 0) 
						{
							endDateRequired = true;
						}

					if ((dtlBean.getStart_date() != null)&& (dtlBean.getEnd_date() != null))
					{
						if (dtlBean.getEnd_date().before(dtlBean.getStart_date())) 
						{
							lessThanStartDate = true;
						}
						if (dtlBean.getEtd() != null) {
							if (dtlBean.getEnd_date().before(dtlBean.getEtd())|| dtlBean.getEnd_date().equals(dtlBean.getEtd()))
							{
								endDateLessEqETD = true;
							}
						}
					}

					
					if (dtlBean.getDeck_cargo_tonnage() != null
							&& dtlBean.getDeck_cargo_tonnage().length() > 0) {
						String str = dtlBean.getDeck_cargo_tonnage().trim();
						if ((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
								&& (!str.startsWith("e")) && (!str.startsWith("0"))) {
							if (str.length() <= 13 && (!str.startsWith("-"))) {
								if (str.contains(".")) {
									int dotLoc = str.indexOf('.');
									if (dotLoc <= 0) {
										addFieldError("bean.beam",
												"Deck Cargo should be numeric and must be between 1 to 999999999.999");
										found = true;
									} else {

										if (dotLoc <= 9) {
											String dot[] = str.split("\\.");

											if (dot[1].length() <= 3) {
												// System.out.println("valid number");
											} else {
												addFieldError(
														"dtlBean.deck_cargo_tonnage",
														"Deck Cargo should be numeric and must be between 1 to 999999999.999");
												found = true;
											}
										} else {
											addFieldError("dtlBean.deck_cargo_tonnage",
													"Deck Cargo should be numeric and must be between 1 to 999999999.999");
											found = true;
										}
									}

								} else if (str.length() <= 9) {

								} else {
									addFieldError("dtlBean.deck_cargo_tonnage",
											"Deck Cargo should be numeric and must be between 1 to 999999999.999");
									found = true;
								}
							} else {
								addFieldError("dtlBean.deck_cargo_tonnage",
										"Deck Cargo should be numeric and must be between 1 to 999999999.999");
								found = true;
							}

						} else {
							addFieldError("dtlBean.deck_cargo_tonnage",
									"Deck Cargo should be numeric and must be between 1 to 999999999.999");
							found = true;

						}

					}
					if ((serviceType.equalsIgnoreCase("SHIFTING"))
							|| (serviceType.equalsIgnoreCase("ANCHORAGE"))
							|| (serviceType.equalsIgnoreCase("TUG HIRE"))
							|| (serviceType.equalsIgnoreCase("WATER SUPPLY"))
							|| (serviceType.equalsIgnoreCase("BERTH HIRE"))) {

						if ((dtlBean.getTotal_qty() == null
								|| dtlBean.getTotal_qty().equals("") || dtlBean
								.getTotal_qty().length() <= 0)) 
						{
							addFieldError("dtlBean.total_qty", "Quantity is required");
							found = true;
						}
						if (dtlBean.getTotal_qty() != null
								&& dtlBean.getTotal_qty().length() > 0) {
							String str = dtlBean.getTotal_qty().trim();
							if ((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
									&& (!str.startsWith("e")) && (!str.startsWith("0"))) {
								if (str.length() <= 13 && (!str.startsWith("-"))) {
									if (str.contains(".")) {
										int dotLoc = str.indexOf('.');
										if (dotLoc <= 0) {
											addFieldError("dtlBean.total_qty",
													"Quantity should be numeric and must be between 1 to 999999999.999");
											found = true;
										} else {

											if (dotLoc <= 9) {
												String dot[] = str.split("\\.");

												if (dot[1].length() <= 3) {
													// System.out.println("valid number");
												} else {
													addFieldError("dtlBean.total_qty",
															"Quantity should be numeric and must be between 1 to 999999999.999");
													found = true;
												}
											} else {
												addFieldError("dtlBean.total_qty",
														"Quantity should be numeric and must be between 1 to 999999999.999");
												found = true;
											}
										}

									} else if (str.length() <= 9) {

									} else {
										addFieldError("dtlBean.total_qty",
												"Quantity should be numeric and must be between 1 to 999999999.999");
										found = true;
									}
								} else {
									addFieldError("dtlBean.total_qty",
											"Quantity should be numeric and must be between 1 to 999999999.999");
									found = true;
								}

							} else {
								addFieldError("dtlBean.total_qty",
										"Quantity should be numeric and must be between 1 to 999999999.999");
								found = true;

							}

						}

					}

					if ((serviceType.equalsIgnoreCase("TUG HIRE"))
							|| (serviceType.equalsIgnoreCase("WATER SUPPLY"))) {

						if ((dtlBean.getNo_of_tug_barge() == null
								|| dtlBean.getNo_of_tug_barge().equals("") || dtlBean
								.getNo_of_tug_barge().length() <= 0)) 
						{
							addFieldError("dtlBean.no_of_tug_barge",
									"No. of Tugs/Barges is required");
							found = true;
						} else if (!isInteger(dtlBean.getNo_of_tug_barge())) {
							addFieldError("dtlBean.no_of_tug_barge",
									"No. of Tugs/Barges should be Integer and must be between 1 to 999");
							found = true;
						} else {

							int no_of_tug_barge = Integer.parseInt(dtlBean
									.getNo_of_tug_barge());
							if (no_of_tug_barge <= 0 || no_of_tug_barge > 999) {
								addFieldError("dtlBean.no_of_tug_barge",
										"No. of Tugs/Barges should be Integer and must be between 1 to 999");
								found = true;

							}

						}

					}

					
					if (serviceType.equalsIgnoreCase("SHIFTING")) {
						if (!(uom.equalsIgnoreCase("GRT"))) {
							addFieldError("dtlBean.total_qty",
									"Unit of the  Quantity should be GRT");
							found = true;
						}

					}
					
					if (serviceType.equalsIgnoreCase("ANCHORAGE")) {
						if ((uom.equalsIgnoreCase("GRT"))
								|| (uom.equalsIgnoreCase("HOURS"))) {

						} else {

							addFieldError("dtlBean.total_qty",
									"Unit of the  Quantity should be GRT or HOURS");
							found = true;
						}

					}
					if (serviceType.equalsIgnoreCase("TUG HIRE")) {
						if (!(uom.equalsIgnoreCase("HOURS"))) {
							addFieldError("dtlBean.total_qty",
									"Unit of the  Quantity should be HOURS");
							found = true;
						}

					}

					if (serviceType.equalsIgnoreCase("WATER SUPPLY")) {
						if ((uom.equalsIgnoreCase("LITRE"))
								|| (uom.equalsIgnoreCase("TRIP"))) {

						} else {
							addFieldError("dtlBean.total_qty",
									"Unit of the  Quantity should be TRIP or LITRE");
							found = true;
						}

					}

					if (dtlBean.getNo_of_tug_barge() != null
							&& dtlBean.getNo_of_tug_barge().length() > 0) {
						String str = dtlBean.getNo_of_tug_barge().trim();
						if ((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
								&& (!str.startsWith("e")) && (!str.startsWith("0"))) {
							if (str.length() <= 3 && (!str.startsWith("-"))) {
							} else {
								addFieldError("dtlBean.no_of_tug_barge",
										"No. of Tugs/Barges should be numeric and must be between 1 to 999");
								found = true;
							}

						} else {
							addFieldError("dtlBean.no_of_tug_barge",
									"No. of Tugs/Barges should be numeric and must be between 1 to 999");
							found = true;

						}

					}
						
					
					}
					
				}
				
				else
				{
					

					if (dtlBean.getService_type() == null || dtlBean.getService_type().equals("")|| dtlBean.getService_type().length() <= 0) 
					{
						addFieldError("dtlBean.service_type","Service Type is required");
						found = true;
					}
					if (dtlBean.getService_cd() == null	|| dtlBean.getService_cd().equals("")|| dtlBean.getService_cd().length() <= 0)
					{
						addFieldError("dtlBean.service_cd","Service Description is required");
						found = true;
					}

					if (dtlBean.getStart_date_s() == null|| dtlBean.getStart_date_s().length() <= 0) 
					{
						startDateRequired = true;
					} 
					else if (dtlBean.getEta() != null && dtlBean.getStart_date() != null) 
					{
						if (dtlBean.getEta().before(dtlBean.getStart_date())|| dtlBean.getStart_date().equals(dtlBean.getEta()))
						{
							startDateGetEqETA = true;
						}
					}
				

					if (dtlBean.getEnd_date_s() == null	|| dtlBean.getEnd_date_s().length() <= 0) 
					{
						endDateRequired = true;
					}

				if ((dtlBean.getStart_date() != null)&& (dtlBean.getEnd_date() != null))
				{
					if (dtlBean.getEnd_date().before(dtlBean.getStart_date())) 
					{
						lessThanStartDate = true;
					}
					if (dtlBean.getEtd() != null) {
						if (dtlBean.getEnd_date().before(dtlBean.getEtd())|| dtlBean.getEnd_date().equals(dtlBean.getEtd()))
						{
							endDateLessEqETD = true;
						}
					}
				}

				
				if (dtlBean.getDeck_cargo_tonnage() != null
						&& dtlBean.getDeck_cargo_tonnage().length() > 0) {
					String str = dtlBean.getDeck_cargo_tonnage().trim();
					if ((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
							&& (!str.startsWith("e")) && (!str.startsWith("0"))) {
						if (str.length() <= 13 && (!str.startsWith("-"))) {
							if (str.contains(".")) {
								int dotLoc = str.indexOf('.');
								if (dotLoc <= 0) {
									addFieldError("bean.beam",
											"Deck Cargo should be numeric and must be between 1 to 999999999.999");
									found = true;
								} else {

									if (dotLoc <= 9) {
										String dot[] = str.split("\\.");

										if (dot[1].length() <= 3) {
											// System.out.println("valid number");
										} else {
											addFieldError(
													"dtlBean.deck_cargo_tonnage",
													"Deck Cargo should be numeric and must be between 1 to 999999999.999");
											found = true;
										}
									} else {
										addFieldError("dtlBean.deck_cargo_tonnage",
												"Deck Cargo should be numeric and must be between 1 to 999999999.999");
										found = true;
									}
								}

							} else if (str.length() <= 9) {

							} else {
								addFieldError("dtlBean.deck_cargo_tonnage",
										"Deck Cargo should be numeric and must be between 1 to 999999999.999");
								found = true;
							}
						} else {
							addFieldError("dtlBean.deck_cargo_tonnage",
									"Deck Cargo should be numeric and must be between 1 to 999999999.999");
							found = true;
						}

					} else {
						addFieldError("dtlBean.deck_cargo_tonnage",
								"Deck Cargo should be numeric and must be between 1 to 999999999.999");
						found = true;

					}

				}
				if ((serviceType.equalsIgnoreCase("SHIFTING"))
						|| (serviceType.equalsIgnoreCase("ANCHORAGE"))
						|| (serviceType.equalsIgnoreCase("TUG HIRE"))
						|| (serviceType.equalsIgnoreCase("WATER SUPPLY"))
						|| (serviceType.equalsIgnoreCase("BERTH HIRE"))) {

					if ((dtlBean.getTotal_qty() == null
							|| dtlBean.getTotal_qty().equals("") || dtlBean
							.getTotal_qty().length() <= 0)) 
					{
						addFieldError("dtlBean.total_qty", "Quantity is required");
						found = true;
					}
					if (dtlBean.getTotal_qty() != null
							&& dtlBean.getTotal_qty().length() > 0) {
						String str = dtlBean.getTotal_qty().trim();
						if ((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
								&& (!str.startsWith("e")) && (!str.startsWith("0"))) {
							if (str.length() <= 13 && (!str.startsWith("-"))) {
								if (str.contains(".")) {
									int dotLoc = str.indexOf('.');
									if (dotLoc <= 0) {
										addFieldError("dtlBean.total_qty",
												"Quantity should be numeric and must be between 1 to 999999999.999");
										found = true;
									} else {

										if (dotLoc <= 9) {
											String dot[] = str.split("\\.");

											if (dot[1].length() <= 3) {
												// System.out.println("valid number");
											} else {
												addFieldError("dtlBean.total_qty",
														"Quantity should be numeric and must be between 1 to 999999999.999");
												found = true;
											}
										} else {
											addFieldError("dtlBean.total_qty",
													"Quantity should be numeric and must be between 1 to 999999999.999");
											found = true;
										}
									}

								} else if (str.length() <= 9) {

								} else {
									addFieldError("dtlBean.total_qty",
											"Quantity should be numeric and must be between 1 to 999999999.999");
									found = true;
								}
							} else {
								addFieldError("dtlBean.total_qty",
										"Quantity should be numeric and must be between 1 to 999999999.999");
								found = true;
							}

						} else {
							addFieldError("dtlBean.total_qty",
									"Quantity should be numeric and must be between 1 to 999999999.999");
							found = true;

						}

					}

				}

				if ( (serviceType.equalsIgnoreCase("WATER SUPPLY"))) //(serviceType.equalsIgnoreCase("TUG HIRE")) ||
				{

									if ((dtlBean.getNo_of_tug_barge() == null
											|| dtlBean.getNo_of_tug_barge().equals("") || dtlBean
											.getNo_of_tug_barge().length() <= 0)) 
									{
										addFieldError("dtlBean.no_of_tug_barge",
												"No. of Tugs/Barges is required");
										found = true;
									} else if (!isInteger(dtlBean.getNo_of_tug_barge())) {
										addFieldError("dtlBean.no_of_tug_barge",
												"No. of Tugs/Barges should be Integer and must be between 1 to 999");
										found = true;
									} else {
				
										int no_of_tug_barge = Integer.parseInt(dtlBean
												.getNo_of_tug_barge());
										if (no_of_tug_barge <= 0 || no_of_tug_barge > 999) {
											addFieldError("dtlBean.no_of_tug_barge",
													"No. of Tugs/Barges should be Integer and must be between 1 to 999");
											found = true;
				
										}
				
									}

				}

				
				if (serviceType.equalsIgnoreCase("SHIFTING")) {
					if (!(uom.equalsIgnoreCase("GRT"))) {
						addFieldError("dtlBean.total_qty",
								"Unit of the  Quantity should be GRT");
						found = true;
					}

				}
				
				if (serviceType.equalsIgnoreCase("ANCHORAGE")) {
					if ((uom.equalsIgnoreCase("GRT"))
							|| (uom.equalsIgnoreCase("HOURS"))) {

					} else {

						addFieldError("dtlBean.total_qty",
								"Unit of the  Quantity should be GRT or HOURS");
						found = true;
					}

				}
				if (serviceType.equalsIgnoreCase("TUG HIRE")) {
					if (!(uom.equalsIgnoreCase("HOURS"))) {
						addFieldError("dtlBean.total_qty",
								"Unit of the  Quantity should be HOURS");
						found = true;
					}

				}

				if (serviceType.equalsIgnoreCase("WATER SUPPLY")) {
					if ((uom.equalsIgnoreCase("LITRE"))
							|| (uom.equalsIgnoreCase("TRIP"))) {

					} else {
						addFieldError("dtlBean.total_qty",
								"Unit of the  Quantity should be TRIP or LITRE");
						found = true;
					}

				}

				if (dtlBean.getNo_of_tug_barge() != null
						&& dtlBean.getNo_of_tug_barge().length() > 0) {
					String str = dtlBean.getNo_of_tug_barge().trim();
					if ((str.matches("^[-+]?[0-9]*\\.?[0-9]*([eE][-+]?[0-9]+)?$"))
							&& (!str.startsWith("e")) && (!str.startsWith("0"))) {
						if (str.length() <= 3 && (!str.startsWith("-"))) {
						} else {
							addFieldError("dtlBean.no_of_tug_barge",
									"No. of Tugs/Barges should be numeric and must be between 1 to 999");
							found = true;
						}

					} else {
						addFieldError("dtlBean.no_of_tug_barge",
								"No. of Tugs/Barges should be numeric and must be between 1 to 999");
						found = true;

					}

				}
					
				}
				
				
				
			}

			/*if (pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);*/
		}
		if (found) {
			try {

				session.setAttribute("IS_CLICKED", "true");

				String otherGrid[] = { "headerGrid", "detailGrid" };
				String otherEbean[] = { ServiceReqViewEBean.class.getName(),
						EndorsementDtailEBean.class.getName() };

				ControllerUtil.multiEntryRefreshData(request, otherGrid,
						otherEbean);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} else {
			session.setAttribute("IS_CLICKED", "true");
			return null;
		}
	}

	public boolean isInteger(String input) {
		try {
			Integer.parseInt(input);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	/*********************************************************************
	 * 
	 * Method Name: validateAddEdit Date of Creation: 22-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	@SuppressWarnings({ "rawtypes", "unused" })
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {

		boolean found = false;

		if (actn != null) {
			bean = ((EndorsementAction) actn).getBean();
		}
		if (bean != null) {
			if (bean.getVessel_no() == null || bean.getVessel_no().equals("")
					|| bean.getVessel_no().length() <= 0) {
				addFieldError("bean.vessel_no", "Vessel Number is required");
				found = true;
			}

			// Validation For atleast One Detail //

			if (bean.getEndorsementDtailEBeans() == null) {
				try {
					ArrayList detailList = ControllerUtil.multiEntryCollectAll(
							"detailGrid", request);

					if (detailList.size() <= 0) {
						if (bean.getVessel_no() == null
								|| bean.getVessel_no().length() <= 0) {
							ControllerUtil.setActiveTag(request, "0");
						} else {
							ControllerUtil.setPageErrorMessage(request,
									"Can't Submit, Please Enter Atleast One Detail for "
											+ bean.getVslName());

							ControllerUtil.setActiveTag(request, "1");
							found = true;
						}
					} else {
						for (int i = 0; i < detailList.size(); i++) {
							EndorsementDtailEBean detail = (EndorsementDtailEBean) detailList
									.get(i);
							ArrayList dodList = (ArrayList) detail
									.getEndorsementDtlOfDtlEBeans();
							if (dodList == null || dodList.size() <= 0) {
								if (bean.getVessel_no() == null
										|| bean.getVessel_no().length() <= 0) {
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
			
			/*if (pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);*/
		}
		if (found) {
			try {

				String gridIds[] = { "detailGrid" };
				String ebeanClassName[] = { EndorsementDtailEBean.class.getName() };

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

	


	
	


	public ArrayList<CntCombo> getHarbourTypeCmb() {
		return harbourTypeCmb;
	}

	public void setHarbourTypeCmb(ArrayList<CntCombo> harbourTypeCmb) {
		this.harbourTypeCmb = harbourTypeCmb;
	}

	@SuppressWarnings({ "unchecked"})
	public String refereshDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		ControllerUtil.multiEntrySetForward(request, "editPilotage");
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_PILOTAGE);
		ControllerUtil.setActiveTag(request, "1");

		String vessel_no = request.getParameter("vessel_no");
		String vslName = request.getParameter("vslName");
		String calinv_vcn = request.getParameter("calinv_vcn");
		String imo_number = request.getParameter("imo_number");
		String vsl_type_cd = request.getParameter("vsl_type_cd");
		String vessel_type = request.getParameter("vessel_type");
		String agentName = request.getParameter("agentName");
		String expected_arrival_date_s = request
				.getParameter("expected_arrival_date_s");
		String service_type = request.getParameter("service_type");
		String service_type_cd = request.getParameter("service_type_cd");
		String voyageNumber = request.getParameter("voyageNumber");
		String etd = request.getParameter("etd2");
		String eta = request.getParameter("eta2");
		
		
		String serviceCd=request.getParameter("service_description");
		String serviceDesc=request.getParameter("service_description_text");

		EndorsementHeaderEBean bean = new EndorsementHeaderEBean();

		bean.setVessel_no(vessel_no);
		bean.setVslName(vslName);
		bean.setCalinv_vcn(calinv_vcn);
		bean.setImo_number(imo_number);
		bean.setVsl_type_cd(vsl_type_cd);
		bean.setVessel_type(vessel_type);
		bean.setAgentName(agentName);
		bean.setVoyageNo(voyageNumber);
		bean.setExpected_arrival_date_s(expected_arrival_date_s);

		EndorsementDtailEBean dBean = new EndorsementDtailEBean();

		dBean.setService_type(service_type);
		dBean.setService_type_cd(service_type_cd);
		dBean.setEtd_s(etd);
		dBean.setEta_s(eta);
		dBean.setService_cd(serviceCd);
		dBean.setService_desc(serviceDesc);
		ArrayList<EndorsementDtailEBean> dtlList = (ArrayList<EndorsementDtailEBean>) objLocalRemote
				.getServicePlanDetailByServiceTypeAndVCN(service_type_cd,
						calinv_vcn, vessel_no);
		if (dtlList != null && dtlList.size() > 0) {
			EndorsementDtailEBean dtl = dtlList.get(0);
			if (dtl.getStart_date_s() != null && dtl.getEnd_date_s() != null) {
				dBean.setStart_date_s(dtl.getStart_date_s());
				dBean.setEnd_date_s(dtl.getEnd_date_s());
			}
			if (dtl.getService_type_cd().equalsIgnoreCase("ST/3")) {
				if (dtl.getLast_visit_dt_s() != null)
					dBean.setLast_visit_dt_s(dtl.getLast_visit_dt_s());

			}
			if (dtl.getService_type_cd().equalsIgnoreCase("ST/3")
					|| dtl.getService_type_cd().equalsIgnoreCase("ST/4")
					|| dtl.getService_type_cd().equalsIgnoreCase("ST/21")) {

			

				if (dtl.getTotal_qty() != null)
					dBean.setTotal_qty(dtl.getTotal_qty());
				session.setAttribute("TOTALQUANTITY", dtl.getTotal_qty());
			}

			if (service_type_cd.equalsIgnoreCase("ST/7")) {
				if (dtl.getLocation_cd1() != null)
					dBean.setLocation_cd1(dtl.getLocation_cd1());
				if (dtl.getLocation_desc1() != null)
					dBean.setLocation_desc1(dtl.getLocation_desc1());
				if (dtl.getLocation_cd2() != null)
					dBean.setLocation_cd2(dtl.getLocation_cd2());
				if (dtl.getLocation_desc2() != null)
					dBean.setLocation_desc2(dtl.getLocation_desc2());
				if (dtl.getTotal_qty() != null)
					dBean.setTotal_qty(dtl.getTotal_qty());
				if (dtl.getOwned_by_port_flag() != null)
					dBean.setOwned_by_port_flag(dtl.getOwned_by_port_flag()
							.equals("P") ? "true" : "false");
				if (dtl.getCold_move_flag() != null)
					dBean.setCold_move_flag(dtl.getCold_move_flag().equals("C") ? "true"
							: "false");
				if (dtl.getPort_premisis_flag() == null
						|| dtl.getPort_premisis_flag().length() < 1)
					dBean.setPort_premisis_flag("D");
				else
					dBean.setPort_premisis_flag(dtl.getPort_premisis_flag());
			}
			String gridIds[] = { "pilotageGrid" };
			String ebeanClassName[] = { EndorsementDtailEBean.class.getName() };

			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);

		}

		session.setAttribute("EndorsementHeaderEBean", bean);

	/*	ArrayList headerGridList = (ArrayList) objLocalRemote
				.getViewByVCN(calinv_vcn);

		if (bean != null) {

			ControllerUtil.setShowPageGridData(request, "headerGrid",
					headerGridList, ServiceReqViewEBean.class.getName());
			
		}
		ControllerUtil.multiEntryArrangeAll("headerGrid", request,
				headerGridList, actn);*/
		((EndorsementAction) actn).setBean(bean);
		((EndorsementAction) actn).setDtlBean(dBean);
		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}
}
