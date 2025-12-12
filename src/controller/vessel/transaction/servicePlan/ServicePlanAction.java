package controller.vessel.transaction.servicePlan;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.ServiceReqViewEBean;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.location.LocationCategoryEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.rate.RateEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.transaction.servicePlan.IServicePlanSBeanGeneric;
import model.vessel.transaction.servicePlan.ServicePlanDtlEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlOfDtlEBean;
import model.vessel.transaction.servicePlan.ServicePlanHdrEBean;
import model.vessel.transaction.vesselAssessment.IVesselAssessmentSBeanGeneric;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class ServicePlanAction extends CommonActionHandler {

	private static final long serialVersionUID = 1L;
	// private static final String EDIT_PAGE_NAME
	// ="Vessel.Transaction.Pre-Assessment.Edit";
	private static final String ADD_PAGE_NAME = "Vessel.Transaction.Tug Hire Assessment Approval.Add";
	private static final String EDIT_PAGE_NAME = "Vessel.Transaction.Assessment Approval.Edit";
	private static final String SHOW_PAGE_NAME = "Vessel.Transaction.Assessment Approval.Show";
	private static final String SHOW_PAGE_NAME_TUGHIRE = "Vessel.Transaction.Tug Hire Assessment.Show";
	private static final String EDIT_PAGE_NAME_TUGHIRE = "Vessel.Transaction.Tug Hire Assessment.Edit";
	
	private static final String SHOW_PAGE_NAME_WATERSUPPLY = "Vessel.Transaction.Water Supply Assessment.Show";
	private static final String EDIT_PAGE_NAME_WATERSUPPLY = "Vessel.Transaction.Water Supply Assessment.Edit";

	@SuppressWarnings("unused")
	private static final String VIEW_PAGE_NAME = "Vessel.Transaction.Pre-Assessment.View";

	IServicePlanSBeanGeneric objLocalRemote = null;

	// ------------------- Subhajit
	// added----------------------------------------------------------------------------------------------------
	IVesselAssessmentSBeanGeneric objLocalRemote1 = null;

	/*********************************************************************
	 * 
	 * Method Name: getSBean Date of Creation: 22-JUNE-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params: N/A Outputs:
	 * model.vessel.master.country.ICountrySBeanGeneric Purpose: To get the
	 * instance of the session bean
	 * 
	 ********************************************************************/

	private IVesselAssessmentSBeanGeneric getSBean1() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselAssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselAssessmentSBeanGeneric) obj;
	}

	// --------------------Subhajit
	// ends---------------------------------------------------------------------------------------------------------------------------------------------
	ServicePlanHdrEBean bean;
	ServicePlanDtlEBean dtlBean;
	ServiceReqViewEBean view;
	CALINVEBean calinveBean;

	private ArrayList<CntCombo> vslOppTypeCmb;
	private ArrayList<CntCombo> berthingTypeCmb;
	private ArrayList<CntCombo> berthingInOutCmb;
	private ArrayList<CntCombo> harbourTugCmb;
	private ArrayList<CntCombo> harbourTypeCmb;
	private String uom;

	private boolean lessThanSysdate;
	@SuppressWarnings("unused")
	private boolean lessThanStartDate;
	private boolean startDateRequired;
	private boolean endDateRequired;
	@SuppressWarnings("unused")
	private boolean endDateLessEqETD;
	private boolean startDateGetEqETA;

	public ServicePlanAction() {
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

	private IServicePlanSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("ServicePlanSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IServicePlanSBeanGeneric) obj;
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
				.println("********************IN Execute of ServicePlanAction******************************");
		HttpSession session = request.getSession();
		session.setAttribute("HIDDEN", "false");
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: getAllActiveVesselNumber Date of Creation: 22-JUNE-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To display the Vessel Number.
	 * 
	 ********************************************************************/

	public String getAllActiveVesselNumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("IS_CLICKED", "false");
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.getAllActiveVesselNumber();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret,
						ServicePlanHdrEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		ControllerUtil.multiEntryClean(request);
		return "lookup"; // Forward name NOTE : you must return that string
	}

	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 22-JUNE-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Show records in show page
	 * 
	 ********************************************************************/
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		/*
		 * SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 * 
		 * @SuppressWarnings("rawtypes") ArrayList ret = (ArrayList)
		 * objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		 * 
		 * if (ret != null) {
		 * ControllerUtil.setShowPageGridData(request,null,ret
		 * ,ServicePlanHdrEBean.class.getName()); }
		 */
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}

	public String tugHireShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_TUGHIRE);
		return "tugHireShow";
	}
	public String waterSupplyShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_WATERSUPPLY);
		return "waterSupplyShow";
	}

	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		22-JAN-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Agent lookup table.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookupVesselNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
			String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
			ArrayList<ServicePlanHdrEBean> ret = (ArrayList<ServicePlanHdrEBean>) objLocalRemote.lookupVesselNo(zoneID);

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, ServicePlanHdrEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	 * 
	 * Method Name: add Date of Creation: 22-JUNE-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To display the add page.
	 * 
	 ********************************************************************/


	@SuppressWarnings("unchecked")
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		HttpSession session = request.getSession();
		if(actn != null)
		{
			bean=((ServicePlanAction) actn).getBean();
		}
		
		if(bean==null)
		{
		String right="no";
    	request.getSession().setAttribute("_CALCULATE", right);
    	request.getSession().setAttribute("_PARAM","tugHire");
    	
		session.setAttribute("SERVICE_TYPE_NAME", "false");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		ControllerUtil.multiEntryClean(request);
		}
		else
		{
			request.getSession().setAttribute("_PARAM","tugHire");
			session.setAttribute("SERVICE_TYPE_NAME", "false");
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			ControllerUtil.multiEntryClean(request);
			ArrayList<ServicePlanDtlEBean> ret = (ArrayList<ServicePlanDtlEBean>) objLocalRemote.getTugDetail(bean.getCalinv_vcn());
			ArrayList<ServicePlanDtlEBean> list  = new ArrayList<ServicePlanDtlEBean>();
			
			if(ret == null)
			{
				String right="no";
		    	request.getSession().setAttribute("_CALCULATE", right);
			}
			else if (ret != null) 
			{	
				if(ret.size()==0)
				{
					String right="no";
			    	request.getSession().setAttribute("_CALCULATE", right);
			    	
				}else
				{
						
				    	for(int i=0; ret!=null && i<ret.size();i++)
				    	{
				    		ServicePlanDtlEBean detailbean = (ServicePlanDtlEBean)ret.get(i);
				    		String asst_no=detailbean.getBill_asst_no();
				    		if(asst_no==null ||asst_no.length()<=0)
				    		{ 
				    			String right="yes";
						    	request.getSession().setAttribute("_CALCULATE", right);
				    			detailbean.setIsDeletable("Yes");
				    		}
				    		else
				    		{
				    			String right="no";
						    	request.getSession().setAttribute("_CALCULATE", right);
				    			detailbean.setIsDeletable("No");
				    		}
				    		list.add(detailbean);
				    	}
				}
				ControllerUtil.setShowPageGridData(request,"tugGrid",list,ServicePlanDtlEBean.class.getName());
				
			}	
			ControllerUtil.multiEntryArrangeAll("tugGrid", request, ret,actn);// M.E. ************************
		}
		
//		return "editTugHire";
		return ControllerUtil.multiEntrySetForward(request, "editTugHire");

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
		//String params=request.getParameter("paramLists");		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselEndorsementEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	

	/*********************************************************************
	 * 
	 * Method Name: addSave Date of Creation: 22-JUNE-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose: To
	 * add a record in DataBase.
	 * 
	 ********************************************************************/
	@SuppressWarnings({ "unused", "unchecked" })
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		HttpSession session = request.getSession();
		// bean=(ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean");

		if (actn != null) {
			bean = ((ServicePlanAction) actn).getBean();

		}

		@SuppressWarnings("rawtypes")
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
				"detailGrid", request);

		bean.setServicePlanDtlEBeans(detailGridRecords);
		ControllerUtil.setAuditInfo(request, bean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);

		Object ret = objLocalRemote.add(bean);
		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Assessment Approval Added Successfully");

		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			return add(request, response, actn);
		}
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String vesselNo = bean.getVessel_no();
		String vcn = bean.getCalinv_vcn();
		// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
		// response.sendRedirect("VesselAssessmentAction?task=populateVesselAssessmentDtlFrmServicePlan&vesselNo="+vesselNo+"&vcn="+vcn+"");
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return add(request, response, actn);
	}

	/*********************************************************************
	 * 
	 * Method Name: editSave Date of Creation: 22-JUNE-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose: To
	 * edit a record in DataBase.
	 * 
	 ********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ArrayList<String> collectPrtycodes = new ArrayList<String>();
		String partyCode="";
		String pk="";
		String calinv_vcn="";
		String vessel_no="";
		String refvssl_agent_cd="";
		
		HttpSession session = request.getSession();
        int count=0;
		if (actn != null) {
			bean = (ServicePlanHdrEBean) session
					.getAttribute("ServicePlanHdrEBean");

		}
		boolean isMidified = false;
		ArrayList dtlList = new ArrayList();
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
				"detailEditGrid", request);
	
	 //############################################################################################################################//
                          //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // STARTS 	
     //############################################################################################################################//	
		
		for (int i = 0; i < detailGridRecords.size(); i++) {
			ServicePlanDtlEBean dbean = (ServicePlanDtlEBean) detailGridRecords
					.get(i);
		
		if(dbean.getIsDeletable().equalsIgnoreCase("yes"))
		{
			if(dbean.getService_desc().toUpperCase().equals("SHIFTING CHARGE") ||dbean.getService_desc().toUpperCase().equals("SHIFTING (OUTWARD)") ||dbean.getService_desc().toUpperCase().equals("SHIFTING (INWARD)"))
			{
			   if (dbean.getPriority_vessel_no() != null ) 
				{
					if (!dbean.getPriority_vessel_no().equalsIgnoreCase(" ") || dbean.getPriority_vessel_no().length()>0)
						{ 
							  partyCode = objLocalRemote.getRefVesselAgentCode(dbean.getPriority_vessel_no()).toString();
							  collectPrtycodes.add(partyCode);
							  count++;
								 
						}
	
				}
			}
			
		}	
	
		}
	 //#############################################################################################################################//
           //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // ENDS	
    //#############################################################################################################################//			
	//############################################################################################################################//
	      //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // STARTS 	
	//############################################################################################################################//	
	for (int i = 0; i < detailGridRecords.size(); i++)
	{
			ServicePlanDtlEBean dbean = (ServicePlanDtlEBean) detailGridRecords.get(i);
			if (dbean.getIsModified() != null) {
				if (dbean.getIsModified().equalsIgnoreCase("yes"))
					isMidified = true;

			}
			
			if(dbean.getIsDeletable().equalsIgnoreCase("yes"))
			{
									if(dbean.getService_desc().toUpperCase().equals("SHIFTING CHARGE") ||dbean.getService_desc().toUpperCase().equals("SHIFTING (OUTWARD)") ||dbean.getService_desc().toUpperCase().equals("SHIFTING (INWARD)"))
									{
											if(count>0)
											{
											     if(collectPrtycodes.size()>1)
												      {
											   			 for(int j=0;collectPrtycodes!=null && j< collectPrtycodes.size();j++)
															  {
																 for(int k=1;collectPrtycodes!=null && k<collectPrtycodes.size();k++)
																 {
													   				       if(collectPrtycodes.get(j).toString().equals(collectPrtycodes.get(k).toString()))
																		      continue;
																		  else{
																			    calinv_vcn=bean.getCalinv_vcn();
																				vessel_no=bean.getVessel_no();
																				refvssl_agent_cd=bean.getAgentCode();
																				pk=calinv_vcn+","+vessel_no+","+refvssl_agent_cd;  //"+agnt+",
																				//return ControllerUtil.multiEntrySetForward(request, "edit");
																				 String msg="Limitation: Single Assessment for Muliple Agents cant be calculated!!!";
																			     response.sendRedirect("ServicePlanAction?task=onGridClickForDetailRecordEdit&pk="+pk+"&msg="+msg+"");
																			     return null;				
																						
																				
																		      }
																  }
																 
																 }
											   			//dbean.setParty_cd(partyCode);
											         }
//											     else
//											    	   dbean.setParty_cd(partyCode);
											      
											}
									}
									else
									{
										  if(partyCode!=null)
										  {
												  if(partyCode.equals(bean.getAgentCode()))
												  {
													  dbean.setParty_cd(bean.getAgentCode());
												  }
												  else
												  {		
													  if(collectPrtycodes.size()!=0)
													  {
														calinv_vcn=bean.getCalinv_vcn();
														vessel_no=bean.getVessel_no();
														refvssl_agent_cd=bean.getAgentCode();
														pk=calinv_vcn+","+vessel_no+","+refvssl_agent_cd;  //"+agnt+",
														//return ControllerUtil.multiEntrySetForward(request, "edit");
														 String msg="Limitation: Single Assessment for Muliple Agents cant be calculated!!!";
													     response.sendRedirect("ServicePlanAction?task=onGridClickForDetailRecordEdit&pk="+pk+"&msg="+msg+"");
													    return null;
													  }
													  else
													  {
														  dbean.setParty_cd(bean.getAgentCode());
													  }
												  }
										  }		  

									}
									
			}
			else
			{
				
							String agentCode = objLocalRemote.getAgentCode(dbean).toString();
							dbean.setParty_cd(agentCode);
			}
			
			
			if (dbean.getServicePlanDtlOfDtlEBeans() != null) {
				for (ServicePlanDtlOfDtlEBean dod : dbean
						.getServicePlanDtlOfDtlEBeans()) {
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
	//#############################################################################################################################//
	  //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // ENDS	
	//#############################################################################################################################//	
		bean.setServicePlanDtlEBeans(dtlList);
		ControllerUtil.setAuditInfo(request, bean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
	

		Object ret = objLocalRemote.edit(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Assessment Approval Modified Successfully");

		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return show(request, response, actn);
		}
		ControllerUtil.multiEntryClean(request);
	
		// ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		// return show(request,response,actn);
		String vesselNo = bean.getVessel_no();
		String vcn = bean.getCalinv_vcn();
		String party_cd = bean.getAgentCode();
		String service_cd="";
		// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
		// SUBHO
	
	//############################################################################################################################//
	        //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // STARTS 	
	//############################################################################################################################//	
		if(count>0)
		{
			         response.sendRedirect(
					"VesselAssessmentAction?task=populateVesselAssessmentDtlFrmServicePlan&vesselNo="
					 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+"&agent_cd="+partyCode+""); return null;
		}
		else
		{
					response.sendRedirect(
					"VesselAssessmentAction?task=populateVesselAssessmentDtlFrmServicePlan&vesselNo="
					 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+"&agent_cd="+""+""); return null;
		}			 
	//#############################################################################################################################//
		    //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // ENDS	
    //#############################################################################################################################//		

	/*	ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return show(request, response, actn);*/

	}

	@SuppressWarnings({ "rawtypes", "unused" })
	public String editSaveTugHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		HttpSession session = request.getSession();

		if (actn != null) {
			//bean = (ServicePlanHdrEBean) session.getAttribute("ServicePlanHdrEBean");
			bean = ((ServicePlanAction) actn).getBean();
		}
		boolean isMidified = false;
		ArrayList<ServicePlanDtlEBean> dtlList = new ArrayList<ServicePlanDtlEBean>();
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
				"tugGrid", request);
		for (int i = 0; i < detailGridRecords.size(); i++) {
			ServicePlanDtlEBean dbean = (ServicePlanDtlEBean) detailGridRecords
					.get(i);
			if (dbean.getIsModified() != null) {
				if (dbean.getIsModified().equalsIgnoreCase("yes"))
					isMidified = true;

			}

			if (dbean.getServicePlanDtlOfDtlEBeans() != null) {
				for (ServicePlanDtlOfDtlEBean dod : dbean.getServicePlanDtlOfDtlEBeans()) {
					if (dod.getIsModified() != null) {
						if (dod.getIsModified().equalsIgnoreCase("yes"))
							isMidified = true;
						break;
					}
				}
			}
			
			dbean.setParty_cd(bean.getAgentCode());

			if (isMidified) {
				dtlList.add(dbean);
				isMidified = false;
			}
		}

		bean.setServicePlanDtlEBeans(dtlList);
		ControllerUtil.setAuditInfo(request, bean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		

		Object ret = objLocalRemote.edit(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Tug Hire Assessment Modified Successfully");

		} else {
			ControllerUtil.setPageSuccessMessage(request,
					"Tug Hire Assessment Added Successfully");

		}
		ControllerUtil.multiEntryClean(request);
		// ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		// return show(request,response,actn);
		String vesselNo = bean.getVessel_no();
		String vcn = bean.getCalinv_vcn();
		String party_cd=bean.getAgentCode();
		String service_cd="ST/8";
		// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
		// SUBHO
		 response.sendRedirect(
	"VesselAssessmentAction?task=populateVesselAssessmentDtlFrmServicePlan&vesselNo="
	 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+""); return null;
	

		/*ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);
		return tugHireShow(request, response, actn);
*/
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSaveWaterSupply(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		HttpSession session = request.getSession();

		if (actn != null) {
			bean = (ServicePlanHdrEBean) session
					.getAttribute("ServicePlanHdrEBean");

		}
		boolean isMidified = false;
		ArrayList dtlList = new ArrayList();
		ArrayList detailGridRecords = ControllerUtil.multiEntryCollectAll(
				"waterSupplyGrid", request);
		for (int i = 0; i < detailGridRecords.size(); i++) {
			ServicePlanDtlEBean dbean = (ServicePlanDtlEBean) detailGridRecords
					.get(i);
			if (dbean.getIsModified() != null) {
				if (dbean.getIsModified().equalsIgnoreCase("yes"))
					isMidified = true;

			}

			if (dbean.getServicePlanDtlOfDtlEBeans() != null) {
				for (ServicePlanDtlOfDtlEBean dod : dbean
						.getServicePlanDtlOfDtlEBeans()) {
					if (dod.getIsModified() != null) {
						if (dod.getIsModified().equalsIgnoreCase("yes"))
							isMidified = true;
						break;
					}
				}
			}
			dbean.setParty_cd(bean.getAgentCode());
			if (isMidified) {
				dtlList.add(dbean);
				isMidified = false;
			}
		}

		bean.setServicePlanDtlEBeans(dtlList);
		ControllerUtil.setAuditInfo(request, bean);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);

		Object ret = objLocalRemote.edit(bean);

		if (((String[]) ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,
					"Water Supply Assessment Modified Successfully");

		} else {
			ControllerUtil.setPageSuccessMessage(request,
					"Water Supply Assessment Added Successfully");

		}
		ControllerUtil.multiEntryClean(request);
		// ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		// return show(request,response,actn);
		String vesselNo = bean.getVessel_no();
		String vcn = bean.getCalinv_vcn();
		String party_cd=bean.getAgentCode();
		String service_cd="ST/9";
		// populateVesselAssessmentDtl(request,response,vesselNo,vcn);
		// SUBHO
		 response.sendRedirect(
	"VesselAssessmentAction?task=populateVesselAssessmentDtlFrmServicePlan&vesselNo="
	 +vesselNo+"&vcn="+vcn+"&party_cd="+party_cd+"&service_cd="+service_cd+""); return null;
		
/*
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);
		return waterSupplyShow(request, response, actn);*/

	}

	/*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 22-JUNE-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: To display the edit page.
	 * 
	 ********************************************************************/
	@SuppressWarnings("rawtypes")
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
		ControllerUtil.multiEntryClean(request);

		ArrayList retList = (ArrayList) objLocalRemote
				.getHeaderByPk(pkValArry[0]);
		ServicePlanHdrEBean ret = (ServicePlanHdrEBean) retList.get(0);
		 String param2= ret.getVessel_no();
			
			Object[] retn=(Object[]) objLocalRemote.getHeadervalue(param2);
			
			ret.setAnchoragedate(retn[0].toString());
			ret.setGrt_mt(retn[1].toString());
			ret.setMv_mt_flag(retn[2].toString());
			ret.setVoyagestatus(retn[3].toString());
			
		HttpSession session = request.getSession();
		session.setAttribute("ServicePlanHdrEBean", ret);

		ArrayList headerGridDataList = (ArrayList) objLocalRemote
				.getEditViewByVCN(pkValArry[0],pkValArry[3]);
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, "headerGrid",
					headerGridDataList, ServicePlanDtlEBean.class.getName());
			((ServicePlanAction) actn).setBean(ret);
		}

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		ControllerUtil.multiEntryArrangeAll("headerGrid", request,
				headerGridDataList, actn);
		return ControllerUtil.multiEntrySetForward(request, "edit");

	}

	/*********************************************************************
	 * 
	 * Method Name: done Date of Creation: 22-JUNE-2012 Author Name: Data Core
	 * India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,javax
	 * .servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Parent settings after coming from child link
	 * 
	 ********************************************************************/

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		HttpSession session = request.getSession();
		String ss = (String) session.getAttribute("SERVICE_PLAN_EDIT");
		if (ss.equals("true")) {
			Object ob = ControllerUtil.multiEntryGatherDofD("detailEditGrid",
					request);

			Object[] obArr = (Object[]) ob;
			ArrayList dtlList = (ArrayList) obArr[1];
			ServicePlanHdrEBean header = (ServicePlanHdrEBean) obArr[0];

			header.setServicePlanDtlEBeans(dtlList);

			((ServicePlanAction) actn).setBean(header);

			ControllerUtil.multiEntryArrangeAll("detailEditGrid", request,
					dtlList, actn);
			ControllerUtil.setShowPageGridData(request, "detailEditGrid",
					dtlList, ServicePlanDtlEBean.class.getName());

		} else {

			Object ob = ControllerUtil.multiEntryGatherDofD("detailGrid",
					request);
			Object[] obArr = (Object[]) ob;
			ArrayList dtlList = (ArrayList) obArr[1];
			ServicePlanHdrEBean header = (ServicePlanHdrEBean) obArr[0];
			header.setServicePlanDtlEBeans(dtlList);

			((ServicePlanAction) actn).setBean(header);

			ControllerUtil.multiEntryArrangeAll("detailGrid", request, dtlList,
					actn);
			ControllerUtil.setShowPageGridData(request, "detailGrid", dtlList,
					ServicePlanDtlEBean.class.getName());

		}

		String forwdName = ControllerUtil.multiEntryGetForward(request);// AB:ME
		if (forwdName != null && forwdName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else if (forwdName != null && forwdName.equals("edit"))
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		String gridIds[] = { "detailGrid" };
		String ebeanClassName[] = { ServicePlanDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		ControllerUtil.setActiveTag(request, "1");
		return forwdName;// M.E.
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

	/*********************************************************************
	 * 
	 * Method Name: lookupLocationCategory Date of Creation: 22-JUNE-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Generate LOV for Location Category.
	 * 
	 ********************************************************************/

	public String lookupLocationCategory(HttpServletRequest request,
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
		ArrayList<LocationEBean> ret = (ArrayList<LocationEBean>) objLocalRemote.getLocation();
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
	@SuppressWarnings("unchecked")
	public String lookupServiceType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		/*
		 * HttpSession session = request.getSession(); bean
		 * =((ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean"));
		 */
		String paramLists = (String) request.getParameter("paramLists");
		String arr[] = paramLists.split(",");
		ArrayList<ServicePlanDtlEBean> ServiceTypeList=new ArrayList<ServicePlanDtlEBean>();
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
			if(plan.getService_type_cd().equalsIgnoreCase("ST/23")||plan.getService_type_cd().equalsIgnoreCase("ST/24"))
			{
				
			}
			else
			ServiceTypeList.add(plan);
		}

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ServiceTypeList,
						ServicePlanDtlEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name NOTE : you must return that string
	}

	/*********************************************************************
	 * 
	 * Method Name: lookupService Date of Creation: 22-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: Generate LOV for Service.
	 * 
	 ********************************************************************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String lookupService(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		String paramLists = (String) request.getParameter("paramLists");
		String arr[] = paramLists.split(",");

		ArrayList detailGridDataList = ControllerUtil.multiEntryCollectAll(
				"detailGrid", request);

		ArrayList<ServiceEBean> ret = (ArrayList) objLocalRemote
				.getAllVesselServicessByServiceTypeCd(arr[0], arr[1]);
		for (ServiceEBean seb : ret) {
			boolean isExist = false;

			if (seb.getIsExist() != null && seb.getIsExist().equals("Y")) {
				isExist = true;

			}

			String serviceCd = seb.getService_cd();
			for (int i = 0; i < detailGridDataList.size(); i++) {
				ServicePlanDtlEBean detailData = (ServicePlanDtlEBean) detailGridDataList
						.get(i);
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

	/*********************************************************************
	*
	* Method Name:			lookuprefVslNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookuprefVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		String[] parameters={params,zoneID};
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookuprefVslNo(parameters);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
		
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

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridClickForDetailRecord Date of Creation: 22-JUNE-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on DOD page
	 * 
	 ********************************************************************/
	@SuppressWarnings({ "rawtypes", "deprecation" })
	public String onGridClickForDetailRecord(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("SERVICE_TYPE_NAME", "true");

		session.setAttribute("IS_CLICKED", "true");
		bean = (ServicePlanHdrEBean) session
				.getAttribute("ServicePlanHdrEBean");

		String strPKs = (String) request.getParameter("pk");
		String pkArr[] = strPKs.trim().split(",");

		String otherGrid[] = { "headerGrid", "detailGrid" };
		String otherEbean[] = { ServiceReqViewEBean.class.getName(),
				ServicePlanDtlEBean.class.getName() };

		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);

		ArrayList headerGrid = ControllerUtil.multiEntryCollectAll(
				"headerGrid", request);
		ControllerUtil.setShowPageGridData(request, headerGrid);

		ArrayList serviceType = (ArrayList) objLocalRemote
				.getServiceTypeRecords(pkArr);

		if (serviceType.size() > 0) {
			((ServicePlanAction) actn)
					.setDtlBean((ServicePlanDtlEBean) serviceType.get(0));

		}
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);

		return ControllerUtil.multiEntryGetForward(request);// M.E.

	}

	/*********************************************************************
	 * 
	 * Method Name: onGridClickForDetailRecordEdit Date of Creation:
	 * 22-JUNE-2012 Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet
	 * .http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs: java.lang.String Purpose: When data selected from grid on DOD
	 * page at the time of edit
	 * 
	 ********************************************************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridClickForDetailRecordEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
        
		String right="no";
//		ArrayList<Object> resultset=(ArrayList<Object>) ControllerUtil.collectMultiGridSpecificFieldEntry(request, "detailEditGrid", "isDeletable");
//		for(int i = 0; resultset!=null && i < resultset.size(); i++)
//		{
//			String temp =resultset.get(i).toString();
//			if(temp.equals("no"))
//			{
//				right=temp; 
//			    break;
//			}    
//		}
		
		
		
		
		String strPKs = (String) request.getParameter("pk");
		String pkArr[] = strPKs.trim().split(",");
		ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
		ServicePlanHdrEBean ret = (ServicePlanHdrEBean) retList.get(0);
		String param2= ret.getVessel_no();
		Object[] retn=(Object[]) objLocalRemote.getHeadervalue(param2);
		
		ret.setAnchoragedate(retn[0].toString());
		ret.setGrt_mt(retn[1].toString());
		ret.setMv_mt_flag(retn[2].toString());
		ret.setVoyagestatus(retn[3].toString());

		String agentName=(String)objLocalRemote.getAgentnm(pkArr[2]);
		ret.setAgentName(agentName);
		ret.setAgentCode(pkArr[2]);
		HttpSession session = request.getSession();
		session.setAttribute("ServicePlanHdrEBean", ret);
		session.setAttribute("DETAILCLICKED_EDIT", "false");
		if (ret != null) {
			((ServicePlanAction) actn).setBean(ret);
		}

		/*
		 * String otherGrid[]={"detailEditGrid"}; String
		 * otherEbean[]={ServicePlanDtlEBean.class.getName()};
		 * ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		 */

		// ArrayList serviceType = (ArrayList)
		// objLocalRemote.getServiceTypeRecordsForEdit(pkArr);
		ArrayList serviceType = (ArrayList) objLocalRemote.getEditViewByVCN(pkArr[0],pkArr[2]);
		ArrayList detail = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(serviceType.toArray(),
						ServicePlanDtlEBean.class.getName());

		if (detail != null) {
			for (int i = 0; i < detail.size(); i++) {
				ServicePlanDtlEBean dTL = (ServicePlanDtlEBean) detail.get(i);
				ArrayList dODList = (ArrayList) ModelUtil
						.getArrayListFromPersistanceBag(dTL
								.getServicePlanDtlOfDtlEBeans().toArray(),
								ServicePlanDtlOfDtlEBean.class.getName());
				dTL.setServicePlanDtlOfDtlEBeans(dODList);

				if (dODList != null && dODList.size() > 0) {
					ServicePlanDtlOfDtlEBean dod = (ServicePlanDtlOfDtlEBean) dODList
							.get(0);
					dTL.setDod_pilot_cd(dod.getPilot_cd());
					dTL.setDod_pilot_name(dod.getPilot_name());
					dTL.setDod_qty(dod.getQty());
					dTL.setDod_tug_barge_vessel_no(dod.getTug_barge_vessel_no());
					dTL.setDod_tug_nm(dod.getTug_nm());
				}
			}
		}

		// String[] otherGridIds = {"headerGrid"};
		// String[] otherEBeans = {ServicePlanDtlEBean.class.getName()};
		for (int i = 0; i < serviceType.size(); i++) {

			ControllerUtil.multiEntryAddEdit(actn,
					(ServicePlanDtlEBean) serviceType.get(i), "detailEditGrid",
					request, ServicePlanDtlEBean.class.getName(),
					"servicePlanDtlOfDtlEBeans", null, null);// M.E.
			String Grid[] = { "detailEditGrid" };
			String Ebean[] = { ServicePlanDtlEBean.class.getName() };
			ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
		}
		ArrayList<ServicePlanDtlEBean> list = new ArrayList<ServicePlanDtlEBean>();
		for (int i = 0; i < serviceType.size(); i++) {
			ServicePlanDtlEBean detailEBean = (ServicePlanDtlEBean) serviceType
					.get(i);

			if (detailEBean.getOwned_by_port_flag() == null)
				detailEBean.setOwned_by_port_flag("false");
			else
				detailEBean
						.setOwned_by_port_flag(detailEBean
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
				detailEBean.setBerth_type_flag(detailEBean.getBerth_type_flag()
						.equals("Y") ? "true" : "false");
			if (detailEBean.getCold_move_flag() == null)
				detailEBean.setCold_move_flag("false");
			else
				detailEBean.setCold_move_flag(detailEBean.getCold_move_flag()
						.equals("Y") ? "true" : "false");

			if (detailEBean.getTowage_flag() == null)
				detailEBean.setTowage_flag("false");
			else
				detailEBean.setTowage_flag(detailEBean.getTowage_flag().equals(
						"Y") ? "true" : "false");
         
          String temp =detailEBean.getIsDeletable();
          if(temp.equals("yes"))
  			{
  				right=temp; 
  			   
  			}    
			
			list.add(detailEBean);

		}
		request.getSession().setAttribute("_CALCULATE", right);
		ControllerUtil.setShowPageGridData(request, "detailEditGrid", list,
				ServicePlanDtlEBean.class.getName());
		((ServicePlanAction) actn).setDtlBean(null);

		ControllerUtil.multiEntryArrangeAll("detailEditGrid", request,
				serviceType, actn);
		ControllerUtil.setActiveTag(request, "0");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String msg=request.getParameter("msg");
		if(msg!=null)ControllerUtil.setPageErrorMessage(request, msg);
		System.out.println("message: "+msg);
		return ControllerUtil.multiEntrySetForward(request, "edit");

	}

	// *******************************Edit Detail Grid Record Before
	// Save***************************
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridClickForDetailRecordEditTugHire(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		
		String right="no";
		String strPKs = (String) request.getParameter("pk");
		String pkArr[] = strPKs.trim().split(",");

		ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
		ServicePlanHdrEBean ret = (ServicePlanHdrEBean) retList.get(0);
		String agentName=(String)objLocalRemote.getAgentnm(pkArr[2]);
		ret.setAgentName(agentName);
		ret.setAgentCode(pkArr[2]);
		HttpSession session = request.getSession();
		session.setAttribute("ServicePlanHdrEBean", ret);
		session.setAttribute("DETAILCLICKED_EDIT", "false");
		if (ret != null) {
			((ServicePlanAction) actn).setBean(ret);
		}

		/*
		 * String otherGrid[]={"detailEditGrid"}; String
		 * otherEbean[]={ServicePlanDtlEBean.class.getName()};
		 * ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		 */

		// ArrayList serviceType = (ArrayList)
		// objLocalRemote.getServiceTypeRecordsForEdit(pkArr);
		ArrayList serviceType = (ArrayList) objLocalRemote
				.getEditViewByVCN(pkArr[0],pkArr[2]);//MOD
		ArrayList detail = (ArrayList) ModelUtil
				.getArrayListFromPersistanceBag(serviceType.toArray(),
						ServicePlanDtlEBean.class.getName());

		if (detail != null) {
			for (int i = 0; i < detail.size(); i++) {
				ServicePlanDtlEBean dTL = (ServicePlanDtlEBean) detail.get(i);
				ArrayList dODList = (ArrayList) ModelUtil
						.getArrayListFromPersistanceBag(dTL
								.getServicePlanDtlOfDtlEBeans().toArray(),
								ServicePlanDtlOfDtlEBean.class.getName());
				dTL.setServicePlanDtlOfDtlEBeans(dODList);

				if (dODList != null && dODList.size() > 0) {
					ServicePlanDtlOfDtlEBean dod = (ServicePlanDtlOfDtlEBean) dODList
							.get(0);
					dTL.setDod_pilot_cd(dod.getPilot_cd());
					dTL.setDod_pilot_name(dod.getPilot_name());
					dTL.setDod_qty(dod.getQty());
					dTL.setDod_tug_barge_vessel_no(dod.getTug_barge_vessel_no());
					dTL.setDod_tug_nm(dod.getTug_nm());
				}
			}
		}

		// String[] otherGridIds = {"headerGrid"};
		// String[] otherEBeans = {ServicePlanDtlEBean.class.getName()};
		for (int i = 0; i < serviceType.size(); i++) {

			ControllerUtil.multiEntryAddEdit(actn,
					(ServicePlanDtlEBean) serviceType.get(i), "tugGrid",
					request, ServicePlanDtlEBean.class.getName(),
					"servicePlanDtlOfDtlEBeans", null, null);// M.E.
			String Grid[] = { "tugGrid" };
			String Ebean[] = { ServicePlanDtlEBean.class.getName() };
			ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
		}
		ArrayList<ServicePlanDtlEBean> list = new ArrayList<ServicePlanDtlEBean>();
		for (int i = 0; i < serviceType.size(); i++) {
			ServicePlanDtlEBean detailEBean = (ServicePlanDtlEBean) serviceType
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

				String temp =detailEBean.getIsDeletable();
		          if(temp.equals("yes"))
		  			{
		  				right=temp; 
		  			   
		  			}    
				list.add(detailEBean);
			}
		}
		//===============================================================================================
		
		ArrayList<ServicePlanDtlEBean> retn = (ArrayList<ServicePlanDtlEBean>) objLocalRemote.getTugDetail(bean.getCalinv_vcn());
			
		if(retn == null)
		{
			right="no";
	    	request.getSession().setAttribute("_CALCULATE", right);
		}
		else if (retn != null) 
		{	
			if(retn.size()==0)
			{
				right="no";
		    	request.getSession().setAttribute("_CALCULATE", right);
		    	
			}else
			{
					
			    	for(int i=0; retn!=null && i<retn.size();i++)
			    	{
			    		ServicePlanDtlEBean detailbean = (ServicePlanDtlEBean)retn.get(i);
			    		String asst_no=detailbean.getBill_asst_no();
			    		if(asst_no==null ||asst_no.length()<=0)
			    		{ 
			    			right="yes";
					    	request.getSession().setAttribute("_CALCULATE", right);
			    			
			    		}
			    		else
			    		{
			    			right="no";
					    	request.getSession().setAttribute("_CALCULATE", right);
			    			
			    		}
			    		
			    	}
			}
		}
		//===============================================================================================

		ControllerUtil.setShowPageGridData(request, "tugGrid", list,
				ServicePlanDtlEBean.class.getName());
		((ServicePlanAction) actn).setDtlBean(null);

		ControllerUtil.multiEntryArrangeAll("tugGrid", request, list, actn);
		ControllerUtil.setActiveTag(request, "0");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);
		return ControllerUtil.multiEntrySetForward(request, "editTugHire");

	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onGridClickForDetailRecordEditWaterSupply(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String right="no";
		String strPKs = (String) request.getParameter("pk");
		String pkArr[] = strPKs.trim().split(",");

		ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(pkArr[0]);
		ServicePlanHdrEBean ret = (ServicePlanHdrEBean) retList.get(0);
		String agentName=(String)objLocalRemote.getAgentnm(pkArr[2]);
		ret.setAgentName(agentName);
		ret.setAgentCode(pkArr[2]);
		HttpSession session = request.getSession();
		session.setAttribute("ServicePlanHdrEBean", ret);
		session.setAttribute("DETAILCLICKED_EDIT", "false");
		if (ret != null) {
			((ServicePlanAction) actn).setBean(ret);
		}

		
		ArrayList serviceType = (ArrayList) objLocalRemote
				.getEditViewByVCN(pkArr[0],pkArr[2]);
		ArrayList detail = (ArrayList) ModelUtil
				.getArrayListFromPersistanceBag(serviceType.toArray(),
						ServicePlanDtlEBean.class.getName());

		if (detail != null) {
			for (int i = 0; i < detail.size(); i++) {
				ServicePlanDtlEBean dTL = (ServicePlanDtlEBean) detail.get(i);
				ArrayList dODList = (ArrayList) ModelUtil
						.getArrayListFromPersistanceBag(dTL
								.getServicePlanDtlOfDtlEBeans().toArray(),
								ServicePlanDtlOfDtlEBean.class.getName());
				dTL.setServicePlanDtlOfDtlEBeans(dODList);

				if (dODList != null && dODList.size() > 0) {
					ServicePlanDtlOfDtlEBean dod = (ServicePlanDtlOfDtlEBean) dODList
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
					(ServicePlanDtlEBean) serviceType.get(i), "waterSupplyGrid",
					request, ServicePlanDtlEBean.class.getName(),
					"servicePlanDtlOfDtlEBeans", null, null);// M.E.
			String Grid[] = { "waterSupplyGrid" };
			String Ebean[] = { ServicePlanDtlEBean.class.getName() };
			ControllerUtil.multiEntryRefreshData(request, Grid, Ebean);
		}
		ArrayList<ServicePlanDtlEBean> list = new ArrayList<ServicePlanDtlEBean>();
		for (int i = 0; i < serviceType.size(); i++) {
			ServicePlanDtlEBean detailEBean = (ServicePlanDtlEBean) serviceType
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
                
				String temp =detailEBean.getIsDeletable();
		          if(temp.equals("yes"))
		  			{
		  				right=temp; 
		  			   
		  			}    
				list.add(detailEBean);
			}
		}
		request.getSession().setAttribute("_CALCULATE", right);
		ControllerUtil.setShowPageGridData(request, "waterSupplyGrid", list,
				ServicePlanDtlEBean.class.getName());
		((ServicePlanAction) actn).setDtlBean(null);

		ControllerUtil.multiEntryArrangeAll("waterSupplyGrid", request, list, actn);
		ControllerUtil.setActiveTag(request, "0");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);
		return ControllerUtil.multiEntrySetForward(request, "editWaterSupply");

	}

	/*********************************************************************
	 * 
	 * Method Name: editDetailGridDataBeforeSave Date of Creation: 22-JUNE-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on DOD page before add
	 * 
	 ********************************************************************/
	public String editDetailGridDataBeforeSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.multiEntryGet(actn,
				((ServicePlanAction) actn).getDtlBean(), "detailGrid", "bean",
				"dtlBean", request);// AB:ME
		ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		// ControllerUtil.enableViewMode(request);
		String[] gridIds = { "headerGrid" };
		String[] ebeanClassName = { ServiceReqViewEBean.class.getName() };
		try {
			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ControllerUtil.multiEntryGetForward(request);// M.E.

		/*
		 * ControllerUtil.multiEntryGet(actn,
		 * ((ServicePlanAction)actn).getDtlBean(), "detailEditGrid", "bean",
		 * "dtlBean", request);//SB:ME ControllerUtil.setActiveTag(request,
		 * "1"); String strPKs = (String) request.getParameter("pk");
		 * if(strPKs.equals(",")) { ControllerUtil.setPageName(request,
		 * ADD_PAGE_NAME); return
		 * ControllerUtil.multiEntryGetForward(request);//M.E. }
		 * ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		 * 
		 * return ControllerUtil.multiEntryGetForward(request);//M.E.
		 * 
		 * }
		 */
		/*
		 * ControllerUtil.multiEntryGet(actn,
		 * ((ServicePlanAction)actn).getDtlBean(), "detailGrid", "bean",
		 * "dtlBean", request);//SB:ME ControllerUtil.setActiveTag(request,
		 * "1"); String strPKs = (String) request.getParameter("pk");
		 * if(strPKs.equals(",")) { ControllerUtil.setPageName(request,
		 * ADD_PAGE_NAME); return
		 * ControllerUtil.multiEntryGetForward(request);//M.E. }
		 * ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		 * 
		 * return ControllerUtil.multiEntryGetForward(request);//M.E.
		 */
	}

	/*********************************************************************
	 * 
	 * Method Name: editDetailGridDataForEdit Date of Creation: 22-JUNE-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When data selected from grid on DOD page for edit
	 * 
	 ********************************************************************/

	@SuppressWarnings({ "rawtypes" })
	public String editDetailGridDataForEditTugHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("EDIT", "true");
		//===============================================================================================
		
		 ArrayList retn = ControllerUtil.multiEntryCollectAll("tugGrid", request);
			
		if(retn == null)
		{
			String right="no";
	    	request.getSession().setAttribute("_CALCULATE", right);
		}
		else if (retn != null) 
		{	
			if(retn.size()==0)
			{
				String right="no";
		    	request.getSession().setAttribute("_CALCULATE", right);
		    	
			}else
			{
					
			    	for(int i=0; retn!=null && i<retn.size();i++)
			    	{
			    		ServicePlanDtlEBean detailbean = (ServicePlanDtlEBean)retn.get(i);
			    		//String asst_no=detailbean.getBill_asst_no();
			    //		if(asst_no==null ||asst_no.length()<=0)
			    		if(detailbean.getIsDeletable().equals("yes"))
			    		{ 
			    			String right="yes";
					    	request.getSession().setAttribute("_CALCULATE", right);
			    			
			    		}
			    		else
			    		{
			    			String right="no";
					    	request.getSession().setAttribute("_CALCULATE", right);
			    			
			    		}
			    		
			    	}
			}
		}
		//===============================================================================================
		ControllerUtil.multiEntryGet(actn,
				((ServicePlanAction) actn).getDtlBean(), "tugGrid", "bean",
				"dtlBean", request);// AB:ME
		bean = ((ServicePlanAction) actn).getBean();
		if (bean != null) {
			ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean
					.getCalinv_vcn());
			dtlBean = getDtlBean();
			if (retList.size() > 0) {
				ServicePlanHdrEBean ret = (ServicePlanHdrEBean) retList.get(0);
				if (ret != null) {
					dtlBean.setEta_s(ret.getEta_s());
					dtlBean.setEtd_s(ret.getEtd_s());
				}
			}
		}

		//session.setAttribute("DETAILCLICKED_EDIT", "true");
		session.setAttribute("REQVAC_DOCUMENT_NUMBER", dtlBean.getReqvac_document_number());
		session.setAttribute("REQVAC_AMENDMENT_NUMBER", dtlBean.getReqvac_amendment_number());
		session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
		session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
		session.setAttribute("UOMCODE", dtlBean.getUom_cd());
		session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);
		
		return ControllerUtil.multiEntrySetForward(request, "editTugHire");

	}
	@SuppressWarnings("rawtypes")
	public String editDetailGridDataForEditWaterSupply(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("EDIT", "true");
		ControllerUtil.multiEntryGet(actn,((ServicePlanAction) actn).getDtlBean(), "waterSupplyGrid", "bean","dtlBean", request);// AB:ME
		bean = ((ServicePlanAction) actn).getBean();
		if (bean != null) {
			ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean.getCalinv_vcn());
			dtlBean = getDtlBean();
			if (retList.size() > 0) {
				ServicePlanHdrEBean ret = (ServicePlanHdrEBean) retList.get(0);
				if (ret != null) {
					dtlBean.setEta_s(ret.getEta_s());
					dtlBean.setEtd_s(ret.getEtd_s());
				}
			}
		}

		session.setAttribute("DETAILCLICKED_EDIT", "true");
		session.setAttribute("REQVAC_DOCUMENT_NUMBER", dtlBean.getReqvac_document_number());
		session.setAttribute("REQVAC_AMENDMENT_NUMBER", dtlBean.getReqvac_amendment_number());
		session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
		session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
		session.setAttribute("UOMCODE", dtlBean.getUom_cd());
		session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);
		
		return ControllerUtil.multiEntrySetForward(request, "editWaterSupply");

	}
	@SuppressWarnings("rawtypes")
	public String editDetailGridDataForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		session.setAttribute("EDIT", "true");
		ControllerUtil.multiEntryGet(actn,
				((ServicePlanAction) actn).getDtlBean(), "detailEditGrid",
				"bean", "dtlBean", request);// AB:ME
		bean = ((ServicePlanAction) actn).getBean();
		if (bean != null) {
			ArrayList retList = (ArrayList) objLocalRemote.getHeaderByPk(bean
					.getCalinv_vcn());
			dtlBean = getDtlBean();
			if (retList.size() > 0) {
				ServicePlanHdrEBean ret = (ServicePlanHdrEBean) retList.get(0);
				if (ret != null) {
					dtlBean.setEta_s(ret.getEta_s());
					dtlBean.setEtd_s(ret.getEtd_s());
				}
			}
		}
		
//		session = request.getSession();
//		session.setAttribute("IS_CLICKED", "false");
//		// bean=(ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean");
//		session.setAttribute("SERVICE_TYPE_NAME", "false");

		session.setAttribute("DETAILCLICKED_EDIT", "true");
		session.setAttribute("REQVAC_DOCUMENT_NUMBER", dtlBean.getReqvac_document_number());
		session.setAttribute("REQVAC_AMENDMENT_NUMBER", dtlBean.getReqvac_amendment_number());
		session.setAttribute("STARTDATE", dtlBean.getStart_date_s());
		session.setAttribute("ENDDATE", dtlBean.getEnd_date_s());
		session.setAttribute("UOMCODE", dtlBean.getUom_cd());
		session.setAttribute("TOTALQUANTITY", dtlBean.getTotal_qty());
		// ControllerUtil.setActiveTag(request, "1");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		/*
		 * String[] gridIds={"headerGrid"}; String[]
		 * ebeanClassName={ServicePlanDtlEBean.class.getName()}; try {
		 * ControllerUtil.multiEntryRefreshData(request, gridIds,
		 * ebeanClassName); } catch (Exception e) { // TODO Auto-generated catch
		 * block e.printStackTrace(); }
		 */
		return ControllerUtil.multiEntryGetForward(request);// M.E.

	}

	/*********************************************************************
	 * 
	 * Method Name: onOkClickForDetailGrid Date of Creation: 22-JUNE-2012 Author
	 * Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When OK button clicked on Add Page data populates in
	 * corresponding grid.
	 * 
	 ********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes", "unused" })
	public String onOkClickForDetailGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		boolean isExist = false;
		if (startDateRequired)
			ControllerUtil.setPageErrorMessage(request,
					"Start date is required.");
		else if (endDateRequired)
			ControllerUtil
					.setPageErrorMessage(request, "End date is required.");
		else if (lessThanSysdate)
			ControllerUtil.setPageErrorMessage(request,
					"Start Date should not be Before the System Date");
		/*	else if (!startDateGetEqETA)
			ControllerUtil.setPageErrorMessage(request,
					"Start Date should not be Before than ETA.");*/
		else if (lessThanStartDate) 
			ControllerUtil.setPageErrorMessage(request,
					"End date should not be before than Start Date.");
	/*	else if (!endDateLessEqETD)
			ControllerUtil.setPageErrorMessage(request,
					"End date should  be before or equal to ETD.");*/

		// ****************************************************************
		// Code has been temporary Blocked for test END
		// ****************************************************************
		else {
			HttpSession session = request.getSession();
			session.setAttribute("IS_CLICKED", "false");
			// bean=(ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean");
			session.setAttribute("SERVICE_TYPE_NAME", "false");
			/*
			 * String otherDtlGrid[]={"headerGrid","detailGrid"}; String
			 * otherDtlEbean[]={ ServiceReqViewEBean.class.getName(),
			 * ServicePlanDtlEBean.class.getName()};
			 * 
			 * ControllerUtil.multiEntryRefreshData(request, otherDtlGrid,
			 * otherDtlEbean);
			 */

			String otherGrid[] = { "headerGrid" };
			String otherEbean[] = { ServiceReqViewEBean.class.getName() };

			ControllerUtil.multiEntrySetForward(request, "add");
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);

			dtlBean = ((ServicePlanAction) actn).getDtlBean();
			String serviceCd = dtlBean.getService_cd();

			ArrayList detailGridDataList = ControllerUtil.multiEntryCollectAll(
					"detailGrid", request);
			for (int i = 0; i < detailGridDataList.size(); i++) {
				ServicePlanDtlEBean detailData = (ServicePlanDtlEBean) detailGridDataList
						.get(i);
				if (dtlBean.getService_cd().equals(serviceCd)) {

					isExist = true;
					break;
				}

			}

			System.out.println("isExist====" + isExist);

			if (dtlBean.getService_type_cd().equalsIgnoreCase("ST/3")
					|| dtlBean.getService_type_cd().equalsIgnoreCase("ST/4")
					|| dtlBean.getService_type_cd().equalsIgnoreCase("ST/21")) {
				dtlBean.setUom_cd("U/126");
				dtlBean.setUom_desc("GRT");
				dtlBean.setTotal_qty((String) session
						.getAttribute("TOTALQUANTITY"));
				session.setAttribute("TOTALQUANTITY", null);
			}

			// *******************removed record from header
			// grid************************
			ArrayList headerGrid = ControllerUtil.multiEntryCollectAll(
					"headerGrid", request);
			ArrayList list = new ArrayList();
			for (int i = 0; i < headerGrid.size(); i++) {
				ServiceReqViewEBean recview = (ServiceReqViewEBean) headerGrid
						.get(i);
				if (!dtlBean.getService_cd().equals(recview.getService_cd())) {
					list.add(headerGrid.get(i));

				}

			}
			// ControllerUtil.setShowPageGridData(request, list);

			ControllerUtil.multiEntryArrangeAll("headerGrid", request, list,
					actn);

			// *************************************************************************************

			ControllerUtil.multiEntryAddEdit(actn, dtlBean, "detailGrid",
					request, ServicePlanDtlEBean.class.getName(), null,
					otherGrid, otherEbean);
			if (actn != null) {
				((ServicePlanAction) actn).setDtlBean(null);
				// ((ServicePlanAction)
				// actn).setBean((ServicePlanHdrEBean)session.getAttribute("ServicePlanHdrEBean"));
				((ServicePlanAction) actn).setBean(((ServicePlanAction) actn)
						.getBean());
			}

		}

		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);// M.E.

	}

	/*********************************************************************
	 * 
	 * Method Name: onOkClickForDetailGridEdit Date of Creation: 22-JUNE-2012
	 * Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: java.lang.String
	 * Purpose: When OK button clicked on Add Page data populates in
	 * corresponding grid.
	 * 
	 ********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onOkClickForDetailGridEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		
		String right="yes";
//		ArrayList<Object> resultset=(ArrayList<Object>) ControllerUtil.collectMultiGridSpecificFieldEntry(request, "detailEditGrid", "isDeletable");
//		for(int i = 0; resultset!=null && i < resultset.size(); i++)
//		{
//			String temp =resultset.get(i).toString();
//			if(temp.equals("no"))
//			{
//				right=temp; 
//			    break;
//			}    
//		}
		
		request.getSession().setAttribute("_CALCULATE", right);
		HttpSession session = request.getSession();
		/*
		 * String isHidden=(String)session.getAttribute("HIDDEN");
		 * if(isHidden!=null&&isHidden.equalsIgnoreCase("true")) {
		 */

		String isDetailClicked = (String) session
				.getAttribute("DETAILCLICKED_EDIT");
		System.out.println("is Clicked========" + isDetailClicked);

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
			/*		else if (!endDateLessEqETD)
				ControllerUtil.setPageErrorMessage(request,
						"End date should  be before or equal to ETD.");*/
			else {

				session.setAttribute("HIDDEN", "false");
				ControllerUtil.multiEntrySetForward(request, "edit");
				session.setAttribute("DETAILCLICKED_EDIT", "false");
				dtlBean = ((ServicePlanAction) actn).getDtlBean();
				if (dtlBean.getServ_req_id() != null
						&& dtlBean.getServ_req_id().length() > 0) {
					if (dtlBean.getService_type_cd().equalsIgnoreCase("ST/3")
							|| dtlBean.getService_type_cd().equalsIgnoreCase(
									"ST/4")
							|| dtlBean.getService_type_cd().equalsIgnoreCase(
									"ST/21")) {
						dtlBean.setReqvac_document_number((String) session
								.getAttribute("REQVAC_DOCUMENT_NUMBER"));
						dtlBean.setReqvac_amendment_number((String) session
								.getAttribute("REQVAC_AMENDMENT_NUMBER"));
						dtlBean.setStart_date_s((String) session
								.getAttribute("STARTDATE"));
						dtlBean.setEnd_date_s((String) session
								.getAttribute("ENDDATE"));
						dtlBean.setTotal_qty((String) session
								.getAttribute("TOTALQUANTITY"));
						dtlBean.setUom_cd((String) session
								.getAttribute("UOMCODE"));
						session.setAttribute("STARTDATE", null);
						session.setAttribute("ENDDATE", null);
						session.setAttribute("UOMCODE", null);
						session.setAttribute("TOTALQUANTITY", null);
						session.setAttribute("REQVAC_DOCUMENT_NUMBER",null);
						session.setAttribute("REQVAC_AMENDMENT_NUMBER",null);
					}
				} else {

					if (dtlBean.getService_type_cd().equalsIgnoreCase("ST/3")
							|| dtlBean.getService_type_cd().equalsIgnoreCase(
									"ST/4")
							|| dtlBean.getService_type_cd().equalsIgnoreCase(
									"ST/21")) {
						dtlBean.setUom_cd("U/126");
						dtlBean.setUom_desc("GRT");
					}

				}

				dtlBean.setIsModified("yes");
				// String[] otherGridIds = {"headerGrid"};
				// String[] otherEBeans = {ServicePlanDtlEBean.class.getName()};
				ControllerUtil.multiEntryAddEdit(actn, dtlBean,
						"detailEditGrid", request,
						ServicePlanDtlEBean.class.getName(),
						"servicePlanDtlOfDtlEBeans", null, null);// M.E.
				dtlBean = ((ServicePlanAction) actn).getDtlBean();
				((ServicePlanAction) actn).setDtlBean(null);

				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
				ControllerUtil.setActiveTag(request, "1");

			}

			String gridIds[] = { "detailEditGrid" };
			String ebeanClassName[] = { ServicePlanDtlEBean.class.getName() };

			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);

		} else {

			session.setAttribute("HIDDEN", "false");
			ControllerUtil.multiEntrySetForward(request, "edit");
			session.setAttribute("DETAILCLICKED_EDIT", "false");
			dtlBean = ((ServicePlanAction) actn).getDtlBean();
			if (dtlBean.getServ_req_id() != null
					&& dtlBean.getServ_req_id().length() > 0) {
				if (dtlBean.getService_type_cd().equalsIgnoreCase("ST/3")
						|| dtlBean.getService_type_cd()
								.equalsIgnoreCase("ST/4")
						|| dtlBean.getService_type_cd().equalsIgnoreCase(
								"ST/21")) {
					dtlBean.setReqvac_document_number((String) session
							.getAttribute("REQVAC_DOCUMENT_NUMBER"));
					dtlBean.setReqvac_amendment_number((String) session
							.getAttribute("REQVAC_AMENDMENT_NUMBER"));
					dtlBean.setStart_date_s((String) session
							.getAttribute("STARTDATE"));
					dtlBean.setEnd_date_s((String) session
							.getAttribute("ENDDATE"));
					dtlBean.setTotal_qty((String) session
							.getAttribute("TOTALQUANTITY"));
					dtlBean.setUom_cd((String) session.getAttribute("UOMCODE"));
					session.setAttribute("REQVAC_DOCUMENT_NUMBER",null);
					session.setAttribute("REQVAC_AMENDMENT_NUMBER",null);
					session.setAttribute("STARTDATE", null);
					session.setAttribute("ENDDATE", null);
					session.setAttribute("UOMCODE", null);
					session.setAttribute("TOTALQUANTITY", null);
				}
			} else {

				if (dtlBean.getService_type_cd().equalsIgnoreCase("ST/3")
						|| dtlBean.getService_type_cd()
								.equalsIgnoreCase("ST/4")
						|| dtlBean.getService_type_cd().equalsIgnoreCase(
								"ST/21")) {
					dtlBean.setUom_cd("U/126");
					dtlBean.setUom_desc("GRT");
				}

			}
			if (dtlBean.getBill_asst_no() != null
					&& dtlBean.getBill_asst_no().length() > 0) {

				System.out.println("Bill Asst No.     :"
						+ dtlBean.getBill_asst_no());

				ArrayList al = new ArrayList();
				al.add("Already assessed");
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_ERROR);
				dtlBean.setIsModified("no");
			} else {

				dtlBean.setIsModified("yes");

			}
			// String[] otherGridIds = {"headerGrid"};

			// String[] otherEBeans = {ServicePlanDtlEBean.class.getName()};
			ControllerUtil.multiEntryAddEdit(actn, dtlBean, "detailEditGrid",
					request, ServicePlanDtlEBean.class.getName(),
					"servicePlanDtlOfDtlEBeans", null, null);// M.E.
			dtlBean = ((ServicePlanAction) actn).getDtlBean();
			((ServicePlanAction) actn).setDtlBean(null);

			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		}

		return ControllerUtil.multiEntryGetForward(request);// M.E.

		/*
		 * } else {
		 * 
		 * if(startDateRequired)
		 * ControllerUtil.setPageErrorMessage(request,"Start date is required."
		 * ); else if(endDateRequired)
		 * ControllerUtil.setPageErrorMessage(request,"End date is required.");
		 * else if(lessThanStartDate)
		 * ControllerUtil.setPageErrorMessage(request,
		 * "End date should not be before than Start Date."); else {
		 * ControllerUtil.multiEntrySetForward(request,"edit");
		 * 
		 * 
		 * dtlBean = ((ServicePlanAction) actn).getDtlBean();
		 * dtlBean.setIsModified("yes"); String[] otherGridIds = {"headerGrid"};
		 * 
		 * String[] otherEBeans = {ServicePlanDtlEBean.class.getName()};
		 * ControllerUtil
		 * .multiEntryAddEdit(actn,dtlBean,"detailEditGrid",request
		 * ,ServicePlanDtlEBean
		 * .class.getName(),"servicePlanDtlOfDtlEBeans",otherGridIds
		 * ,otherEBeans);// M.E. dtlBean = ((ServicePlanAction)
		 * actn).getDtlBean(); ((ServicePlanAction) actn).setDtlBean(null); }
		 * ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
		 * ControllerUtil.setActiveTag(request, "1");
		 * 
		 * return ControllerUtil.multiEntryGetForward(request);//M.E. }
		 */
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onOkClickForDetailGridEditTugHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		    String right="no";
		
		HttpSession session = request.getSession();
		String isDetailClicked = (String) session.getAttribute("DETAILCLICKED_EDIT");
		if (isDetailClicked==null ||isDetailClicked.equals("false")) 
		{
			if (startDateRequired)
				ControllerUtil.setPageErrorMessage(request,
						"Start date is required.");
			else if (endDateRequired)
				ControllerUtil.setPageErrorMessage(request,
						"End date is required.");
			else if (lessThanSysdate)
				ControllerUtil.setPageErrorMessage(request,
						"Start Date should not be Before the System Date");
				else {

				session.setAttribute("HIDDEN", "false");
				ControllerUtil.multiEntrySetForward(request, "edit");
				session.setAttribute("DETAILCLICKED_EDIT", "false");
				dtlBean = ((ServicePlanAction) actn).getDtlBean();
               
				dtlBean.setIsModified("yes");
				// String[] otherGridIds = {"headerGrid"};
				// String[] otherEBeans = {ServicePlanDtlEBean.class.getName()};
				ControllerUtil.multiEntryAddEdit(actn, dtlBean, "tugGrid",
						request, ServicePlanDtlEBean.class.getName(),
						"servicePlanDtlOfDtlEBeans", null, null);// M.E.
				dtlBean = ((ServicePlanAction) actn).getDtlBean();
				 if(dtlBean.getIsDeletable().equals("Yes"))
	             {
	             	    right="yes";
				    	request.getSession().setAttribute("_CALCULATE", right);
	             }
	             else
	             {
	        	
	             	//===============================================================================================
	 		        right="no";
	 		        ArrayList retn = ControllerUtil.multiEntryCollectAll("tugGrid", request);
	 					
	 				if(retn == null)
	 				{
	 					right="no";
	 			    	request.getSession().setAttribute("_CALCULATE", right);
	 				}
	 				else if (retn != null) 
	 				{	
	 					if(retn.size()==0)
	 					{
	 						right="no";
	 				    	request.getSession().setAttribute("_CALCULATE", right);
	 				    	
	 					}else
	 					{
	 							
	 					    	for(int i=0; retn!=null && i<retn.size();i++)
	 					    	{
	 					    		ServicePlanDtlEBean detailbean = (ServicePlanDtlEBean)retn.get(i);
	 					    		//String asst_no=detailbean.getBill_asst_no();
	 					    		//if(asst_no==null ||asst_no.length()<=0)
	 					    		if(detailbean.getIsDeletable().equals("yes"))
	 					    		{ 
	 					    			right="yes";
	 							    	request.getSession().setAttribute("_CALCULATE", right);
	 					    			
	 					    		}
	 					    		else
	 					    		{
	 					    			right="no";
	 							    	request.getSession().setAttribute("_CALCULATE", right);
	 					    			
	 					    		}
	 					    		
	 					    	}
	 					}
	 				}
	 				//===============================================================================================
	 		
	             }
				((ServicePlanAction) actn).setDtlBean(null);
				ControllerUtil.multiEntrySetForward(request, "editTugHire");
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);

			}

			String gridIds[] = { "tugGrid" };
			String ebeanClassName[] = { ServicePlanDtlEBean.class.getName() };

			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);

		} else {

			session.setAttribute("HIDDEN", "false");
			ControllerUtil.multiEntrySetForward(request, "editTugHire");
			session.setAttribute("DETAILCLICKED_EDIT", "false");
			dtlBean = ((ServicePlanAction) actn).getDtlBean();
						
			if (dtlBean.getBill_asst_no() != null
					&& dtlBean.getBill_asst_no().length() > 0) {

				System.out.println("Bill Asst No.     :"
						+ dtlBean.getBill_asst_no());

				ArrayList al = new ArrayList();
				al.add("Already assessed");
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_ERROR);
				dtlBean.setIsModified("no");
			} else {

				dtlBean.setIsModified("yes");

			}
			
			ControllerUtil.multiEntryAddEdit(actn, dtlBean, "tugGrid", request,
					ServicePlanDtlEBean.class.getName(),
					"servicePlanDtlOfDtlEBeans", null, null);// M.E.
			dtlBean = ((ServicePlanAction) actn).getDtlBean();
			 if(dtlBean.getIsDeletable().equals("Yes"))
             {
             	right="yes";
			    	request.getSession().setAttribute("_CALCULATE", right);
             }
             else
             {
             	
             	//===============================================================================================
 		        right="no";
 		       
 		        ArrayList retn = ControllerUtil.multiEntryCollectAll("tugGrid", request);
 					
 				if(retn == null)
 				{
 					right="no";
 			    	request.getSession().setAttribute("_CALCULATE", right);
 				}
 				else if (retn != null) 
 				{	
 					if(retn.size()==0)
 					{
 						right="no";
 				    	request.getSession().setAttribute("_CALCULATE", right);
 				    	
 					}else
 					{
 							
 					    	for(int i=0; retn!=null && i<retn.size();i++)
 					    	{
 					    		ServicePlanDtlEBean detailbean = (ServicePlanDtlEBean)retn.get(i);
 					    		if(detailbean.getIsDeletable().equals("yes"))
 					    		{ 
 					    			right="yes";
 							    	request.getSession().setAttribute("_CALCULATE", right);
 					    			
 					    		}
 					    		else
 					    		{
 					    			right="no";
 							    	request.getSession().setAttribute("_CALCULATE", right);
 					    			
 					    		}
 					    		
 					    	}
 					}
 				}
 				//===============================================================================================
 		
             }
			((ServicePlanAction) actn).setDtlBean(null);

			ControllerUtil.multiEntrySetForward(request, "editTugHire");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME_TUGHIRE);

		}

		return ControllerUtil.multiEntryGetForward(request);// M.E.

	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String onOkClickForDetailGridEditWaterSupply(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String right="yes";
    	request.getSession().setAttribute("_CALCULATE", right);
    	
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
			/*		else if (!endDateLessEqETD)
				ControllerUtil.setPageErrorMessage(request,
						"End date should  be before or equal to ETD.");*/
			else {

				session.setAttribute("HIDDEN", "false");
				ControllerUtil.multiEntrySetForward(request, "edit");
				session.setAttribute("DETAILCLICKED_EDIT", "false");
				dtlBean = ((ServicePlanAction) actn).getDtlBean();

				dtlBean.setIsModified("yes");
				// String[] otherGridIds = {"headerGrid"};
				// String[] otherEBeans = {ServicePlanDtlEBean.class.getName()};
				ControllerUtil.multiEntryAddEdit(actn, dtlBean, "waterSupplyGrid",
						request, ServicePlanDtlEBean.class.getName(),
						"servicePlanDtlOfDtlEBeans", null, null);// M.E.
				dtlBean = ((ServicePlanAction) actn).getDtlBean();
				((ServicePlanAction) actn).setDtlBean(null);
				ControllerUtil.multiEntrySetForward(request, "editWaterSupply");
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);

			}

			String gridIds[] = { "waterSupplyGrid" };
			String ebeanClassName[] = { ServicePlanDtlEBean.class.getName() };

			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);

		} else {

			session.setAttribute("HIDDEN", "false");
			ControllerUtil.multiEntrySetForward(request, "editWaterSupply");
			session.setAttribute("DETAILCLICKED_EDIT", "false");
			dtlBean = ((ServicePlanAction) actn).getDtlBean();

			if (dtlBean.getBill_asst_no() != null
					&& dtlBean.getBill_asst_no().length() > 0) {

				System.out.println("Bill Asst No.     :"
						+ dtlBean.getBill_asst_no());

				ArrayList al = new ArrayList();
				al.add("Already assessed");
				ControllerUtil.setPopupMessage(request, response, al,
						ControllerUtil.POPUP_MESSAGE_ERROR);
				dtlBean.setIsModified("no");
			} else {

				dtlBean.setIsModified("yes");

			}
			// String[] otherGridIds = {"headerGrid"};

			// String[] otherEBeans = {ServicePlanDtlEBean.class.getName()};
			ControllerUtil.multiEntryAddEdit(actn, dtlBean, "waterSupplyGrid", request,
					ServicePlanDtlEBean.class.getName(),
					"servicePlanDtlOfDtlEBeans", null, null);// M.E.
			dtlBean = ((ServicePlanAction) actn).getDtlBean();
			((ServicePlanAction) actn).setDtlBean(null);

			ControllerUtil.multiEntrySetForward(request, "editWaterSupply");
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME_WATERSUPPLY);

		}

		return ControllerUtil.multiEntryGetForward(request);// M.E.

	}
	// *******************************************HEADER********************************************************
	public String onOkClickForServicesPopulateToHeaderGrid(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = onOkClickForServicesPopulateToHeaderGridCommon(request,
				response, actn);
		// ControllerUtil.multiEntryClean(request);
		return ret;

	}

	/*********************************************************************
	 * 
	 * Method Name: onOkClickForServicesPopulateToHeaderGridCommon Date of
	 * Creation: 22-JUNE-2012 Author Name: Data Core India Pvt. Ltd. Inputs
	 * Params: javax.servlet.http.HttpServletRequest,javax.servlet.http.
	 * HttpServletResponse,Object Outputs: java.lang.String Purpose: When OK
	 * button clicked on Add Page data populates in corresponding grid.
	 * 
	 ********************************************************************/
	@SuppressWarnings("rawtypes")
	private String onOkClickForServicesPopulateToHeaderGridCommon(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		String vessel_no = request.getParameter("vessel_no");
		String vslName = request.getParameter("vslName");
		String mv_mt_flag = request.getParameter("flag");  // added by Subhajit date: 03/10/2013
		String calinv_vcn = request.getParameter("calinv_vcn");
		String imo_number = request.getParameter("imo_number");
		String vsl_type_cd = request.getParameter("vsl_type_cd");
		String vessel_type = request.getParameter("vessel_type");
		String agentName = request.getParameter("agentName");
		String agentCode = request.getParameter("agentCode");
		String voyageNumber = request.getParameter("voyageNumber");
		String expected_arrival_date_s = request
				.getParameter("expected_arrival_date_s");

		ServicePlanHdrEBean bean = new ServicePlanHdrEBean();
		bean.setVessel_no(vessel_no);
		bean.setVslName(vslName);
		bean.setMv_mt_flag(mv_mt_flag);// added by Subhajit date: 03/10/2013
		bean.setCalinv_vcn(calinv_vcn);
		bean.setImo_number(imo_number);
		bean.setVsl_type_cd(vsl_type_cd);
		bean.setVessel_type(vessel_type);
		bean.setAgentName(agentName);
		bean.setAgentCode(agentCode);
		bean.setExpected_arrival_date_s(expected_arrival_date_s);
		bean.setVoyageNo(voyageNumber);

		HttpSession session = request.getSession();
		session.setAttribute("ServicePlanHdrEBean", bean);

		ArrayList headerGridList = (ArrayList) objLocalRemote
				.getViewByVCN(calinv_vcn);

		if (bean != null) {

			ControllerUtil.setShowPageGridData(request, "headerGrid",
					headerGridList, ServiceReqViewEBean.class.getName());
			((ServicePlanAction) actn).setBean(bean);
		}
		ControllerUtil.multiEntryArrangeAll("headerGrid", request,
				headerGridList, actn);

		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String refereshDetailForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		ControllerUtil.multiEntrySetForward(request, "edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		// ControllerUtil.setActiveTag(request, "1");

		String vessel_no = request.getParameter("vessel_no");
		String vslName = request.getParameter("vslName");
		String mv_mt_flag = request.getParameter("flag");  // added by Subhajit date: 03/10/2013
		String calinv_vcn = request.getParameter("calinv_vcn");
		String imo_number = request.getParameter("imo_number");
		String vsl_type_cd = request.getParameter("vsl_type_cd");
		String vessel_type = request.getParameter("vessel_type");
		String agentCode = request.getParameter("agentCode");
		String agentName = request.getParameter("agentName");
		String expected_arrival_date_s = request
				.getParameter("expected_arrival_date_s");
		String service_type = request.getParameter("service_type");
		String service_type_cd = request.getParameter("service_type_cd");
		String voyageNumber = request.getParameter("voyageNumber");
		String etd = request.getParameter("etd2");
		String eta = request.getParameter("eta2");

		ServicePlanHdrEBean bean = new ServicePlanHdrEBean();

		bean.setVessel_no(vessel_no);
		bean.setVslName(vslName);
		bean.setMv_mt_flag(mv_mt_flag);// added by Subhajit date: 03/10/2013
		bean.setCalinv_vcn(calinv_vcn);
		bean.setImo_number(imo_number);
		bean.setVsl_type_cd(vsl_type_cd);
		bean.setVessel_type(vessel_type);
		bean.setAgentName(agentName);
		bean.setAgentCode(agentCode);
		bean.setVoyageNo(voyageNumber);
		bean.setExpected_arrival_date_s(expected_arrival_date_s);

		ServicePlanDtlEBean dBean = new ServicePlanDtlEBean();

		dBean.setService_type(service_type);
		dBean.setService_type_cd(service_type_cd);
		dBean.setEtd_s(etd);
		dBean.setEta_s(eta);

		ArrayList<ServicePlanDtlEBean> dtlList = (ArrayList<ServicePlanDtlEBean>) objLocalRemote
				.getServicePlanDetailByServiceTypeAndVCN(service_type_cd,
						calinv_vcn, vessel_no);
		if (dtlList != null && dtlList.size() > 0) {
			ServicePlanDtlEBean dtl = dtlList.get(0);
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

				/*
				 * if(dtl.getStart_date_s()!=null)
				 * session.setAttribute("STARTDATE", dtl.getStart_date_s());
				 * if(dtl.getEnd_date_s()!=null) session.setAttribute("ENDDATE",
				 * dtl.getEnd_date_s());
				 */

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
			String gridIds[] = { "detailEditGrid" };
			String ebeanClassName[] = { ServicePlanDtlEBean.class.getName() };

			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);

		}

		session.setAttribute("ServicePlanHdrEBean", bean);

		ArrayList headerGridList = (ArrayList) objLocalRemote
				.getViewByVCN(calinv_vcn);

		if (bean != null) {

			ControllerUtil.setShowPageGridData(request, "headerGrid",
					headerGridList, ServiceReqViewEBean.class.getName());
			((ServicePlanAction) actn).setBean(bean);
			((ServicePlanAction) actn).setDtlBean(dBean);
		}
		ControllerUtil.multiEntryArrangeAll("headerGrid", request,
				headerGridList, actn);

		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String refereshDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		HttpSession session = request.getSession();
		ControllerUtil.multiEntrySetForward(request, "add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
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

		ServicePlanHdrEBean bean = new ServicePlanHdrEBean();

		bean.setVessel_no(vessel_no);
		bean.setVslName(vslName);
		bean.setCalinv_vcn(calinv_vcn);
		bean.setImo_number(imo_number);
		bean.setVsl_type_cd(vsl_type_cd);
		bean.setVessel_type(vessel_type);
		bean.setAgentName(agentName);
		bean.setVoyageNo(voyageNumber);
		bean.setExpected_arrival_date_s(expected_arrival_date_s);

		ServicePlanDtlEBean dBean = new ServicePlanDtlEBean();

		dBean.setService_type(service_type);
		dBean.setService_type_cd(service_type_cd);
		dBean.setEtd_s(etd);
		dBean.setEta_s(eta);

		ArrayList<ServicePlanDtlEBean> dtlList = (ArrayList<ServicePlanDtlEBean>) objLocalRemote
				.getServicePlanDetailByServiceTypeAndVCN(service_type_cd,
						calinv_vcn, vessel_no);
		if (dtlList != null && dtlList.size() > 0) {
			ServicePlanDtlEBean dtl = dtlList.get(0);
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

				/*
				 * if(dtl.getStart_date_s()!=null)
				 * session.setAttribute("STARTDATE", dtl.getStart_date_s());
				 * if(dtl.getEnd_date_s()!=null) session.setAttribute("ENDDATE",
				 * dtl.getEnd_date_s());
				 */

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
			String gridIds[] = { "detailGrid" };
			String ebeanClassName[] = { ServicePlanDtlEBean.class.getName() };

			ControllerUtil.multiEntryRefreshData(request, gridIds,
					ebeanClassName);

		}

		session.setAttribute("ServicePlanHdrEBean", bean);

		ArrayList headerGridList = (ArrayList) objLocalRemote
				.getViewByVCN(calinv_vcn);

		if (bean != null) {

			ControllerUtil.setShowPageGridData(request, "headerGrid",
					headerGridList, ServiceReqViewEBean.class.getName());
			((ServicePlanAction) actn).setBean(bean);
			((ServicePlanAction) actn).setDtlBean(dBean);
		}
		ControllerUtil.multiEntryArrangeAll("headerGrid", request,
				headerGridList, actn);

		return ControllerUtil.multiEntryGetForward(request);// M.E.
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridDeleteClickForServicePlan Date of Creation:
	 * 18-MAY-2012 Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet
	 * .http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs: java.lang.String Purpose: When DELETE icon clicked from Grid on
	 * Equipment Requisition Detail Tab
	 * 
	 ********************************************************************/

	@SuppressWarnings({ "rawtypes", "unchecked", "deprecation" })
	public String onGridDeleteClickForServicePlan(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ServicePlanDtlEBean.class,
				"detailGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "ServicePlanDtlEBean";
			if (pkValArry.length > 3)// when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}

			else// when data is not saved in the DB
			{

				ret = null;
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
		}

		if (ret == null || ((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Assessment Approval Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

			HttpSession session = request.getSession();
			session.setAttribute("ServicePlanHdrEBean", bean);
			String vcn = bean.getCalinv_vcn();

			ArrayList headerGridList = (ArrayList) objLocalRemote
					.getViewByVCN(vcn);

			ArrayList detailGrid = ControllerUtil.multiEntryCollectAll(
					"detailGrid", request);
			ArrayList list = new ArrayList();
			boolean b = false;
			for (int i = 0; i < headerGridList.size(); i++) {
				ServiceReqViewEBean recview = (ServiceReqViewEBean) headerGridList
						.get(i);

				for (int j = 0; j < detailGrid.size(); j++) {
					b = true;
					ServicePlanDtlEBean dtlBean = (ServicePlanDtlEBean) detailGrid
							.get(j);

					if (!dtlBean.getService_cd()
							.equals(recview.getService_cd())) {
						list.add(headerGridList.get(i));

					}

				}
			}

			if (b) {

				ControllerUtil.setShowPageGridData(request, list);
				ControllerUtil.multiEntryArrangeAll("headerGrid", request,
						list, actn);
			} else {
				ControllerUtil.setShowPageGridData(request, headerGridList);
				ControllerUtil.multiEntryArrangeAll("headerGrid", request,
						headerGridList, actn);
			}

			String otherGrid[] = { "headerGrid", "detailGrid" };
			String otherEbean[] = { ServiceReqViewEBean.class.getName(),
					ServicePlanDtlEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Assessment Approval Detail");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((ServicePlanAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}

	/*********************************************************************
	 * 
	 * Method Name: onGridDeleteClickForServicePlanEdit Date of Creation:
	 * 18-MAY-2012 Author Name: Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet
	 * .http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs: java.lang.String Purpose: When DELETE icon clicked from Grid on
	 * Equipment Requisition Detail Tab
	 * 
	 ********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForServicePlanEdit(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ServicePlanDtlEBean.class,
				"detailEditGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "ServicePlanDtlEBean";
			if (pkValArry.length > 3)// when data is present in DB
			{

				ret = objLocalRemote.delete(pkValArry);
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			}

			else// when data is not saved in the DB
			{

				ret = null;
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			}
		}

		if (ret == null || ((String[]) ret)[0].equals("success")) {
			ArrayList al = new ArrayList();
			al.add("Assessment Approval Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_SUCCESS);

			String otherGrid[] = { "detailGrid" };
			String otherEbean[] = { ServicePlanDtlEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Assessment Approval Detail");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((ServicePlanAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForServicePlanEditTugHire(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ServicePlanDtlEBean.class,
				"tugGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "ServicePlanDtlEBean";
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

			String otherGrid[] = { "tugGrid" };
			String otherEbean[] = { ServicePlanDtlEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Tug Hire");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((ServicePlanAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);		
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteClickForServicePlanEditWaterSupply(
			HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, ServicePlanDtlEBean.class,
				"waterSupplyGrid", "bean", request);// M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;

		if (pkValArry.length > 1) {
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();

			pkValArry[i] = "ServicePlanDtlEBean";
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
			String otherEbean[] = { ServicePlanDtlEBean.class.getName() };

			ControllerUtil
					.multiEntryRefreshData(request, otherGrid, otherEbean);

		} else {
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Water Supply");
			ControllerUtil.setPopupMessage(request, response, al,
					ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		((ServicePlanAction) actn).setDtlBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}
	/*********************************************************************
	 * 
	 * Method Name: formValidate Date of Creation: 22-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {

		String vTask = (String) request.getParameter("task");

		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			return validateAddEdit(request, response, actn, "add");
		}
		/*
		 * if (vTask != null && vTask.length() > 0 && vTask.equals("editSave"))
		 * { return validateAddEdit(request, response, actn, "edit"); }
		 */

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("onOkClickForDetailGrid")) {
			return validateDetail(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0
				&& vTask.equals("onOkClickForDetailGridEdit")) {
			return validateDetail(request, response, actn, "edit");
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

	/*********************************************************************
	 * 
	 * Method Name: validateDetail Date of Creation: 22-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To validate the input forms
	 * 
	 ********************************************************************/

	@SuppressWarnings({ "rawtypes", "null" })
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

			dtlBean = ((ServicePlanAction) actn).getDtlBean();
			
			//===============================================================================================================
			//      Manditory validation done on dated: 22/08/2013 : Issue Id: VS21AUG13_0017 :Starts
			//===============================================================================================================
			 String serviceDesc=dtlBean.getService_desc();
			 String ServiceType=dtlBean.getService_type();
			 
			 if(serviceDesc.toUpperCase().equals("SHIFTING CHARGE") || serviceDesc.toUpperCase().equals("SHIFTING (OUTWARD)") ||serviceDesc.toUpperCase().equals("SHIFTING (INWARD)"))
			 {
				 
				 if(dtlBean.getLocation_desc1() == null || dtlBean.getLocation_desc1().length() < 1)
				 {
					addFieldError("dtlBean.location_cd1",
							"Berth From is required");
					found = true;
				 }
				 
				 if(dtlBean.getLocation_desc2() == null || dtlBean.getLocation_desc2().length() < 1)
				 {
					addFieldError("dtlBean.location_cd2",
							"Berth To is required");
					found = true;
				 }
				//===============================================================================================================
					      //      Manditory validation done on dated: 30/09/2013 : Issue Id:  :Starts
			    //===============================================================================================================
				 
				 if(dtlBean.getPriority_vessel_no() == null || dtlBean.getPriority_vessel_no().length() < 1)
				 {
					addFieldError("dtlBean.priority_vessel_no",
							"Ref. Vessel No is required");
					found = true;
				 }
				//===============================================================================================================
					    //      Manditory validation done on dated: 30/09/2013 : Issue Id:  :Ends
			    //===============================================================================================================
			 }
			
			if(ServiceType.toUpperCase().equals("BERTH HIRE") || ServiceType.toUpperCase().equals("MISCELLANEOUS BERTH HIRE"))
			{
				 if(dtlBean.getLocation_desc2() == null || dtlBean.getLocation_desc2().length() < 1)
				 {
					addFieldError("dtlBean.location_cd2",
							"Berth is required");
					found = true;
				 }
			}
			//===============================================================================================================
			//      Manditory validation done on dated: 22/08/2013 : Issue Id: VS21AUG13_0017 :Ends
			//===============================================================================================================

			if (dtlBean.getEta_s() == null || dtlBean.getEta_s().length() < 1
					|| dtlBean.getEtd_s() == null
					|| dtlBean.getEtd_s().length() < 1) {
				bean = ((ServicePlanAction) actn).getBean();
				String etaEtd = objLocalRemote.getEtaEtdByVesselNumber(bean
						.getCalinv_vcn());
				String et[] = etaEtd.split("#");

				dtlBean.setEta_s(et[0]);
				dtlBean.setEtd_s(et[1]);

			}

			System.out.println("ETA====" + dtlBean.getEta_s() + " ETD========="
					+ dtlBean.getEtd_s());

			serviceType = dtlBean.getService_type();
			serviceType = serviceType.toUpperCase();
			if(dtlBean.getUom_desc() != null)
				uom = dtlBean.getUom_desc();
		}
		if (dtlBean != null) {
			if (dtlBean.getService_type() == null
					|| dtlBean.getService_type().equals("")
					|| dtlBean.getService_type().length() <= 0) {
				addFieldError("dtlBean.service_type",
						"Service Type is required");
				found = true;
			}
			if (dtlBean.getService_cd() == null
					|| dtlBean.getService_cd().equals("")
					|| dtlBean.getService_cd().length() <= 0) {
				addFieldError("dtlBean.service_cd",
						"Service Description is required");
				found = true;
			}

			if (dtlBean.getStart_date_s() == null
					|| dtlBean.getStart_date_s().length() <= 0) {
				// addFieldError("dtlBean.start_date_s","Start date is required.");
				startDateRequired = true;
				// found = true;
			} else if (dtlBean.getEta() != null
					&& dtlBean.getStart_date() != null) {

				if (dtlBean.getEta().before(dtlBean.getStart_date())
						|| dtlBean.getStart_date().equals(dtlBean.getEta())) {
					startDateGetEqETA = true;

				}

			}
			/*
			 * else if(dtlBean.getStart_date().before(new Date())){
			 * //addFieldError("dtlBean.start_date_s",
			 * "Start Date should not be Before the System Date");
			 * lessThanSysdate=true; // found = true; }
			 */

			if (dtlBean.getEnd_date_s() == null
					|| dtlBean.getEnd_date_s().length() <= 0) {
				// addFieldError("dtlBean.end_date_s","End date is required.");
				// found = true;
				endDateRequired = true;
			}

			if ((dtlBean.getStart_date() != null)
					&& (dtlBean.getEnd_date() != null)) {
				if (dtlBean.getEnd_date().before(dtlBean.getStart_date())) {
					// addFieldError("dtlBean.end_date_s","End date should not be before than Start Date.");
					lessThanStartDate = true;
					// found = true;
				}
				if (dtlBean.getEtd() != null) {
					if (dtlBean.getEnd_date().before(dtlBean.getEtd())
							|| dtlBean.getEnd_date().equals(dtlBean.getEtd())) {

						endDateLessEqETD = true;

					}
				}
			}

			/*
			 * if (dtlBean.getRate_details()== null ||
			 * dtlBean.getRate_details().equals("")
			 * ||dtlBean.getRate_details().length() <= 0) {
			 * addFieldError("dtlBean.rate_details"
			 * ,"Service Detail is required"); found = true; }
			 */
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
			
			if ((serviceType.equalsIgnoreCase("TUG HIRE"))||(serviceType.equalsIgnoreCase("LIGHTERAGE")) 
					|| (serviceType.equalsIgnoreCase("ANCHORAGE"))|| (serviceType.equalsIgnoreCase("BERTH HIRE"))
					|| (serviceType.equalsIgnoreCase("WATER SUPPLY"))) {

					if (dtlBean.getEnd_date_s() == null || dtlBean.getEnd_date_s().length() < 1)
					{
						addFieldError("dtlBean.end_date_s", "End Date is required");
						found = true;
					}
					if (dtlBean.getStart_date_s() == null || dtlBean.getStart_date_s().length() < 1)
					{
						addFieldError("dtlBean.start_date_s", "Start Date is required");
						found = true;
					}
			}
			
			if((serviceType.equalsIgnoreCase("WATER SUPPLY")))
			{
				if (dtlBean.getNo_of_tug_barge() == null || dtlBean.getNo_of_tug_barge().length() < 1)
				{
					addFieldError("dtlBean.no_of_tug_barge", "No. of Tugs/Barges is required");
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
						.getTotal_qty().length() <= 0)) // ||(dtlBean.getUom_desc()==
														// null ||
														// dtlBean.getUom_desc().equals("")
														// ||
														// dtlBean.getUom_desc().length()
														// <= 0 )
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

			//Commented off by nivedita
/*			if ((serviceType.equalsIgnoreCase("TUG HIRE"))
					|| (serviceType.equalsIgnoreCase("WATER SUPPLY"))) {

				if ((dtlBean.getNo_of_tug_barge() == null
						|| dtlBean.getNo_of_tug_barge().equals("") || dtlBean
						.getNo_of_tug_barge().length() <= 0)) // ||(dtlBean.getUom_desc()==
																// null ||
																// dtlBean.getUom_desc().equals("")
																// ||
																// dtlBean.getUom_desc().length()
																// <= 0 )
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

			}*/ //Commented off by nivedita

			/*
			 * if(serviceType.equalsIgnoreCase("PORT DUES")) {
			 * if(!(uom.equalsIgnoreCase("GRT"))) {
			 * addFieldError("dtlBean.total_qty"
			 * ,"Unit of the  Quantity should be GRT"); found = true; }
			 * 
			 * }
			 */
			/*
			 * if(serviceType.equalsIgnoreCase("PILOTAGE")) {
			 * if(!(uom.equalsIgnoreCase("GRT"))) {
			 * addFieldError("dtlBean.total_qty"
			 * ,"Unit of the  Quantity should be GRT"); found = true; }
			 * 
			 * }
			 */
			if (serviceType.equalsIgnoreCase("SHIFTING")) {
				if (!(uom.equalsIgnoreCase("GRT"))) {
					addFieldError("dtlBean.total_qty",
							"Unit of the  Quantity should be GRT");
					found = true;
				}

			}
			/*
			 * if(serviceType.equalsIgnoreCase("BERTH HIRE")) {
			 * if(uom.equalsIgnoreCase("GRT")||(uom.equalsIgnoreCase("HOURS")))
			 * { } else{ addFieldError("dtlBean.total_qty",
			 * "Unit of the  Quantity should be GRT or HOURS"); found = true;}
			 * 
			 * }
			 */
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
			
			/********************* License/BG Date Validation : Soumita ******************************/
			bean = ((ServicePlanAction) actn).getBean();
			if (bean.getAgentCode() != null && bean.getAgentCode().length() > 0) {				
				String isPresent = objLocalRemote.isLicenseOrBGDateAvailable(bean.getAgentCode());
				if (isPresent != null || isPresent.length()>0 ) {
					if(!isPresent.equals("Y")){
						if(isPresent.equals("N")){
							addFieldError("bean.vessel_no",
								"Licence Date or BG Date or both are expired");
							found = true;
						}
						else{
							addFieldError("bean.vessel_no",isPresent);
							found = true;
						}
					}	
				}
			}
			/********************* License/BG Date Validation : Soumita ******************************/
			
			//Validation commented out -- Nivedita 
/*			if (dtlBean.getNo_of_tug_barge() != null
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

			}*///Validation commented out -- Nivedita 

			if (pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else{
				 request.getSession().setAttribute("_CALCULATE", "yes");
				 ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			    }
		}
		if (found) {
			try {

				session.setAttribute("IS_CLICKED", "true");
				 ArrayList detailGridDataList = ControllerUtil.multiEntryCollectAll("detailEditGrid", request);
				if (detailGridDataList != null) 
				{
					
				 ControllerUtil.setShowPageGridData(request,"detailEditGrid",detailGridDataList,ServicePlanDtlEBean.class.getName());
					
				}	
			    ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, detailGridDataList,actn);// M.E. ************************

//				String otherGrid[] = {"detailGrid" };
//				String otherEbean[] = {ServicePlanDtlEBean.class.getName()};
//
//				ControllerUtil.multiEntryRefreshData(request, otherGrid,
//						otherEbean);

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

	@SuppressWarnings("rawtypes")
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {

		boolean found = false;

		if (actn != null) {
			bean = ((ServicePlanAction) actn).getBean();
		}
		if (bean != null) {
			if (bean.getVessel_no() == null || bean.getVessel_no().equals("")
					|| bean.getVessel_no().length() <= 0) {
				addFieldError("bean.vessel_no", "Vessel Number is required");
				found = true;
			}

			// Validation For atleast One Detail //

			if (bean.getServicePlanDtlEBeans() == null) {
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
							ServicePlanDtlEBean detail = (ServicePlanDtlEBean) detailList
									.get(i);
							ArrayList dodList = (ArrayList) detail
									.getServicePlanDtlOfDtlEBeans();
							if (dodList == null || dodList.size() <= 0) {
								if (bean.getVessel_no() == null
										|| bean.getVessel_no().length() <= 0) {
									ControllerUtil.setActiveTag(request, "0");
								}
								/*
								 * else {
								 * ControllerUtil.setPageErrorMessage(request,
								 * "Can't Submit, Please Enter Atleast One Detail Of Detail for "
								 * +detail.getService_type());
								 * 
								 * ControllerUtil.setActiveTag(request, "1");
								 * found = true; }
								 */
							}
						}
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			// if detail bean is empty
			/*
			 * else {
			 * 
			 * 
			 * if(bean.getVessel_no() == null || bean.getVessel_no().length() <=
			 * 0) { ControllerUtil.setActiveTag(request, "0"); } else { try {
			 * ControllerUtil.setPageErrorMessage(request,
			 * "Can't Submit, Please Enter Atleast One Detail for "
			 * +bean.getVslName()); } catch (Exception e) { // TODO
			 * Auto-generated catch block e.printStackTrace(); }
			 * 
			 * ControllerUtil.setActiveTag(request, "1"); found = true; } }
			 */

			// Validation For atleast One Detail : Location and Location
			// Position Required //
			if (pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		if (found) {
			try {

				String gridIds[] = { "detailGrid" };
				String ebeanClassName[] = { ServicePlanDtlEBean.class.getName() };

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

	/*********************************************************************
	 * 
	 * Method Name: filteredShow Date of Creation: 12-May-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest,
	 * javax.servlet.http.HttpServletResponse,Object,String Outputs: Object
	 * Purpose: To display the records based on Show Page Filtered Parameters.
	 * 
	 ********************************************************************/

	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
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
				sesInfo.getUserInfo().getSelectedZoneID() };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					ServicePlanHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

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
				sesInfo.getUserInfo().getSelectedZoneID() };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					ServicePlanHdrEBean.class.getName());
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
				sesInfo.getUserInfo().getSelectedZoneID() };

		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request, null, ret,
					ServicePlanHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME_WATERSUPPLY);
		return "waterSupplyShow"; // Forward name

	}

	/*********************************************************************
	 * 
	 * Method Name: openDofDForEdit Date of Creation: 25-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open DOD page For Edit
	 * 
	 ********************************************************************/

	public void openDofDForEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		Object headerBean = ((ServicePlanAction) actn).getBean();
		request.getSession().setAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN",
				headerBean);
		String lpk = request.getParameter("lpk");
		String pk = request.getParameter("pk");

		response.sendRedirect("ServicePlanDODAction?task=openDofDForEdit&lpk="
				+ lpk + "&pk=" + pk + "");

	}

	/*********************************************************************
	 * 
	 * Method Name: openDofDForAdd Date of Creation: 25-JUNE-2012 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params:
	 * javax.servlet.http.HttpServletRequest
	 * ,javax.servlet.http.HttpServletResponse,Object Outputs: Object Purpose:
	 * To open DOD page for Add
	 * 
	 ********************************************************************/

	public void openDofDForAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		Object headerBean = ((ServicePlanAction) actn).getBean();
		request.getSession().setAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN",
				headerBean);
		String lpk = request.getParameter("lpk");
		String pk = request.getParameter("pk");

		response.sendRedirect("ServicePlanDODAction?task=openDofDForAdd&lpk="
				+ lpk + "&pk=" + pk + "");
	}

	public ArrayList<CntCombo> getHarbourTypeCmb() {
		return harbourTypeCmb;
	}

	public void setHarbourTypeCmb(ArrayList<CntCombo> harbourTypeCmb) {
		this.harbourTypeCmb = harbourTypeCmb;
	}
	
	/*********************************************************************
	*
	* Method Name:			getHeadervalue
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				setting field value.
	*
	********************************************************************/
	
	public String getHeadervalue(HttpServletRequest request,
			HttpServletResponse response, Object actn)
	{
		/// DecimalFormat decim = new DecimalFormat("#0.00");
		
		 if (actn != null)
			{
				bean = ((ServicePlanAction) actn).getBean();
			}
		 
		    String param2= bean.getVessel_no();
			
			Object[] ret=(Object[]) objLocalRemote.getHeadervalue(param2);
			
			bean.setAnchoragedate(ret[0].toString());
			bean.setGrt_mt(ret[1].toString());
			bean.setMv_mt_flag(ret[2].toString());
			bean.setVoyagestatus(ret[3].toString());
			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			 return "add";
	}
	/*********************************************************************
	*
	* Method Name:			setStartdate
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				setting field value.
	*
	********************************************************************/
	@SuppressWarnings("rawtypes")
	public String setStartdate(HttpServletRequest request,HttpServletResponse response, Object actn)
	{
		 if (actn != null)
			{
				bean = ((ServicePlanAction) actn).getBean();
				dtlBean =((ServicePlanAction) actn).getDtlBean();
			}
		 ArrayList detailGridDataList = ControllerUtil.multiEntryCollectAll("detailEditGrid", request);
		 for (int i = 0; i < detailGridDataList.size(); i++)
		 {
				ServicePlanDtlEBean detailData = (ServicePlanDtlEBean) detailGridDataList.get(i);
				if(dtlBean.getService_type_cd().equals("ST/5"))
				{
					if (dtlBean.getService_cd().equals(detailData.getService_cd()) && dtlBean.getService_type_cd().equals(detailData.getService_type_cd())) // berthire
					{
						String[] date =detailData.getEnd_date_s().split(":");
						int minute = Integer.parseInt(date[1])+1;
						String enddate =date[0]+":"+Integer.toString(minute);
						dtlBean.setStart_date_s(enddate);
					}
				}
		}
		 if (detailGridDataList != null) 
			{
				
			 ControllerUtil.setShowPageGridData(request,"detailEditGrid",detailGridDataList,ServicePlanDtlEBean.class.getName());
				
			}	
		    ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, detailGridDataList,actn);// M.E. ************************
		
		 
		 ((ServicePlanAction) actn).setBean(bean);
		 ((ServicePlanAction) actn).setDtlBean(dtlBean);
		 request.getSession().setAttribute("_CALCULATE", "yes");
			 return "edit";
   }
}
