package controller.vessel.transaction.vesselAssessment;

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
import model.vessel.transaction.vesselAssessment.IVesselAssessmentSBeanGeneric;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDODExemptionStageEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDODLevyStageEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDetailEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDetailExemptionEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDetailLevyEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDetailStageEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;






public class VesselAssessmentAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    
	IVesselAssessmentSBeanGeneric objLocalRemote = null;
	private VesselAssessmentEBean bean;
	private VesselAssessmentDetailEBean detailBean;
	
	
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Vessel Assessment.Add";
    private static final String EDIT_PAGE_NAME="Vessel.Transaction.Vessel Assessment.View";
    private static final String RE_EDIT_PAGE_NAME="Vessel.Transaction.Vessel Re-Assessment.Edit";
	private static final String READD_PAGE_NAME="Vessel.Transaction.Vessel Re-Assessment.Add";
	//private static final String VIEW_PAGE_NAME="Vessel.Transaction.Vessel Assessment.View";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Assessment.Show";	
	private static final String TUGHIRE_SHOW_PAGE_NAME="Vessel.Transaction.Tug Hire Assessment.Show";	
	private static final String SHOW_READD_PAGE_NAME="Vessel.Transaction.Vessel Re-Assessment.Show";	
	private ArrayList<CntCombo> billingmodeflaglist,voyagestatusList,berthintypeList;
	
	
	

	public VesselAssessmentAction() {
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
		
	
		
		billingmodeflaglist = new ArrayList<CntCombo>();
		billingmodeflaglist.add(new CntCombo("P", "PCS"));
	//	billingmodeflaglist.add(new CntCombo("E", "EDI"));
	//	billingmodeflaglist.add(new CntCombo("S", "SAP"));
		
//		voyagestatusList = new ArrayList<CntCombo>();
//		voyagestatusList.add(new CntCombo("F", "Foreign"));
//		voyagestatusList.add(new CntCombo("C", "Coastal"));
//		
//		
//		berthintypeList = new ArrayList<CntCombo>();
//		berthintypeList.add(new CntCombo("N", "Normal"));
//		berthintypeList.add(new CntCombo("P", "Priority"));
//		berthintypeList.add(new CntCombo("O", "Ousting"));
//		berthintypeList.add(new CntCombo("C", "Cold Move"));
		
		return null;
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
	
	private IVesselAssessmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselAssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselAssessmentSBeanGeneric) obj;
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
			return validateAddEdit(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("readdSave")) 
		{
			return validateAddEdit(request, response, actn, "readd");
		}
		return null;
	}
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((VesselAssessmentAction) actn).getBean();
		}
		
		if(bean!=null)
		{
			if (bean.getBill_asst_dt_s() == null || bean.getBill_asst_dt_s().equals("") || bean.getBill_asst_dt_s().length() <= 0) 
			{
				addFieldError("bean.bill_asst_dt_s","Assessment Date is required");
				found = true;
			}
			
			if (bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().length() <= 0) 
			{
				addFieldError("bean.vessel_no","Vessel No is required");
				found = true;
			}
//			
//			if (bean.getTerms_condt_Details() == null || bean.getTerms_condt_Details().equals("") || bean.getTerms_condt_Details().length() <= 0) 
//			{
//				addFieldError("bean.terms_condt_Details","Terms & Condition is required");
//				found = true;
//			}
			
		}
		
			
		
		if(bean.getBill_asst_dt_s().isEmpty()== false || bean.getBill_asst_dt_s().length()>0)
		{
			
			Date currentDate =new Date();
			Date beanDate=bean.getBill_asst_dt();
			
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
						"bean.bill_asst_dt_s",
						"Assessment Date should be equal or greater than Current Date");
				found = true;
			}
		}
		
		if (found)
		{	
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, READD_PAGE_NAME);
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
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
		
		
		if(actn != null)
		{
			bean=((VesselAssessmentAction) actn).getBean();
		}
		if(bean==null)
		{
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		
		
		VesselAssessmentEBean vesselAssessmentEBean = new VesselAssessmentEBean();
		Date Currentdate =new Date();
		DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		String cuttentdatetime = datetime.format(Currentdate);
		vesselAssessmentEBean.setBill_asst_dt_s(cuttentdatetime);
		
		((VesselAssessmentAction) actn).setBean(vesselAssessmentEBean);
		((VesselAssessmentAction) actn).setDetailBean(null);
		
		request.getSession().setAttribute("RESHOW", "_DISABLED");
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		}
		else{
			bean.setTotal_bill_due_amt("");
			((VesselAssessmentAction) actn).setBean(bean);
			((VesselAssessmentAction) actn).setDetailBean(null);
			
			request.getSession().setAttribute("RESHOW", "_DISABLED");
			request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		}
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
	}
	
	/*********************************************************************
	*
	* Method Name:			readd
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String readd(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		if(actn != null)
		{
			bean=((VesselAssessmentAction) actn).getBean();
		}
		if(bean==null)
		{
				ControllerUtil.multiEntryClean(request);// M.E. ************************
				ControllerUtil.setPageName(request, READD_PAGE_NAME);		
				
				VesselAssessmentEBean vesselAssessmentEBean = new VesselAssessmentEBean();
				Date Currentdate =new Date();
				DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
				String cuttentdatetime = datetime.format(Currentdate);
				vesselAssessmentEBean.setBill_asst_dt_s(cuttentdatetime);
				
				if(actn != null)
				{
					((VesselAssessmentAction) actn).setBean(vesselAssessmentEBean);
				}
				request.getSession().setAttribute("RESHOW", "_ENABLED");
				request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		}
		else
		{
			 bean.setTotal_bill_due_amt("");
			((VesselAssessmentAction) actn).setBean(bean);
			request.getSession().setAttribute("RESHOW", "_ENABLED");
			request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		}
		return ControllerUtil.multiEntrySetForward(request, "readd"); // M.E. ************************;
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
	/**
	 * @param request
	 * @param response
	 * @param actn
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((VesselAssessmentAction) actn).getBean();
			
		}
		int portDuesYesCount =0;
		//int portDuesNoCount =0;
		int pilotageYesCount=0;
		//int pilotageNoCount=0;
		int berthHireYesCount=0;
		//int berthHireNoCount=0;
		
		String servicePlanId=null;
		
		String portDuesGrid=null;
		String pilotageGrid=null;
		String berthHireGrid=null;
		
//		String service=null;
		Object[] retrn = new Object[4];
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
		
	     String	calinv_vcn = bean.getCalinv_vcn();
	     String	vessel_no= bean.getVessel_no();
	     String agent_cd= bean.getParty_cd();
   	     String pk= calinv_vcn+","+vessel_no+","+agent_cd;
   	     String ServiceKey =null;
   	     
   	  ArrayList VesselAssessmentDetailList = ControllerUtil.multiEntryCollectAll("VesselAssessmentDetail_grid_id",request);// M.E. ************************
   	     //######################################################################################################################################################//
	           //@@@@@@@ Implementation of Agent Locking validation (at the time of Approved/Save) Dated:30/09/2013 Issue Id: VS27SEP13_0034 :starts @@@@@@
	     //######################################################################################################################################################//
	         Object agentLockingParameter[]={bean.getParty_cd(),"ST"};
	         Object agentLockingMessage=objLocalRemote.agentLockingValidationMethod(agentLockingParameter);
	     
	   	     if(!agentLockingMessage.equals(""))
	   	     {
	   	    	ArrayList al = new ArrayList(); 
	   	    	al.add(agentLockingMessage+"..!!!");
				al.add("You cannot save this Vessel Assessment. ");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				if( VesselAssessmentDetailList.size()!=0)
				{
					for(int i=0; i<VesselAssessmentDetailList.size();i++)
					{
						VesselAssessmentDetailEBean vadBean =(VesselAssessmentDetailEBean)VesselAssessmentDetailList.get(i);
						servicePlanId= vadBean.getServ_req_id();
						servicePlanId=servicePlanId.substring(11);
						System.out.println("Service : "+servicePlanId);
						ServiceKey = vadBean.getServicekey();
					}	
				
	   	    	     if(ServiceKey.equals("tugHire"))
				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
				     else if(ServiceKey.equals("waterSupply"))
				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
				     else
			         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
	   	    	     return null;
	   	        }
	   	     }		
	     
	     //######################################################################################################################################################//
             //@@@@@@@ Implementation of Agent Locking validation (at the time of Approved/Save) Dated:30/09/2013 Issue Id: VS27SEP13_0034 :ends @@@@@@
        //######################################################################################################################################################//
		
		Object flag=objLocalRemote.checkFlag(bean.getVessel_no());/// According to Subhasish Da(Done by Subhajit)
		
						
						
						/*
						 * 
						 * ****************************** For Mandatory service **********************************************************
						 * 
						 */
						
	   if(flag.equals("N"))
		 {					
						//Checking Mandatory services against vesseltype :Starts :(instructed by Suvasish da : 7/11/2012)
							
						
												if( VesselAssessmentDetailList.size()!=0)
												{
																//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
																for(int i=0; i<VesselAssessmentDetailList.size();i++)
																{
																			VesselAssessmentDetailEBean vadBean =(VesselAssessmentDetailEBean)VesselAssessmentDetailList.get(i);
																			servicePlanId= vadBean.getServ_req_id();
																			servicePlanId=servicePlanId.substring(11);
																			System.out.println("Service : "+servicePlanId);
																			ServiceKey = vadBean.getServicekey();
																			
																			
																			
																			if(servicePlanId.equals("PDS"))
																			{
																				portDuesYesCount++;
																			}
																													
																			 if(servicePlanId.equals("PLT"))
																			{
																				 pilotageYesCount++;
																			}
																			
																			 
																			if(servicePlanId.equals("BHC"))
																				{
																				    berthHireYesCount++;
																			    }
																			   
																				
																		
																}//end of for loop
																//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
																
																		if(portDuesYesCount>0)// for portDues service
																		{
																			portDuesGrid="Y";
																		}
																		else{
																			portDuesGrid="N";
																		}
																		
																		if(pilotageYesCount>0)// for pilotage service
																		{
																			pilotageGrid="Y";
																		}
																		else{
																			pilotageGrid="N";
																		}
																		
																		if(berthHireYesCount>0)// for berth Hire service
																		{
																			berthHireGrid="Y";
																		}
																		else{
																			berthHireGrid="N";
																		}
																		
																		String vesselno =bean.getVessel_no();
																	//	System.out.println("vesselno : "+vesselno);
																		Object param[]={vesselno,bean.getZone_id(),portDuesGrid,pilotageGrid,berthHireGrid};
																		retrn = (Object[])objLocalRemote.checkMandatorySaveMssg(param);
																		
												} // end if of VesselAssessmentDetailList
												
												
												if(retrn[0].equals("failure"))
												{
													ArrayList al = new ArrayList();
													
													String portDuesDBCheck = retrn[1].toString();
													String pilotageDBCheck = retrn[2].toString();
													String berthHireDBCheck =retrn[3].toString();
													
													if(portDuesDBCheck.equals("Y")&& pilotageDBCheck.equals("Y") && berthHireDBCheck.equals("Y") )
														{
															if(portDuesGrid.equals("Y") && pilotageGrid.equals("Y")&& berthHireGrid.equals("N"))
															{
																al.add(" Berth Hire service is mandatory and missing for this vessel.");
																al.add("You cannot save this Vessel Assessment. ");
																ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																((VesselAssessmentAction) actn).setBean(null);
															     ((VesselAssessmentAction) actn).setDetailBean(null);
															   	
															     
															     if(ServiceKey.equals("tugHire"))
															     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
															     else if(ServiceKey.equals("waterSupply"))
															     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
															     else
														         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
														         return null;
															}
															else
																	if(portDuesGrid.equals("N") && pilotageGrid.equals("Y")&& berthHireGrid.equals("Y"))
																	{
																		al.add(" Port Dues service is mandatory and missing for this vessel.");
																		al.add("You cannot save this Vessel Assessment. ");
																		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																		((VesselAssessmentAction) actn).setBean(null);
																	     ((VesselAssessmentAction) actn).setDetailBean(null);
																	   	
																	     
																	     if(ServiceKey.equals("tugHire"))
																	     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																	     else if(ServiceKey.equals("waterSupply"))
																	     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																	     else
																         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																         return null;
																	}
																		else
																				if(portDuesGrid.equals("Y") && pilotageGrid.equals("N")&& berthHireGrid.equals("Y"))
																				{
																					al.add(" Pilotage service is mandatory and missing for this vessel.");
																					al.add("You cannot save this Vessel Assessment. ");
																					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																					((VesselAssessmentAction) actn).setBean(null);
																				     ((VesselAssessmentAction) actn).setDetailBean(null);
																				   	
																				     
																				     if(ServiceKey.equals("tugHire"))
																				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																				     else if(ServiceKey.equals("waterSupply"))
																				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																				     else
																			         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																			         return null;
																				}
																				else
																					if(portDuesGrid.equals("N") && pilotageGrid.equals("N")&& berthHireGrid.equals("Y"))
																					{
																						al.add(" Port Dues and Pilotage services are mandatory and missing for this vessel.");
																						al.add("You cannot save this Vessel Assessment. ");
																						ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																						((VesselAssessmentAction) actn).setBean(null);
																					     ((VesselAssessmentAction) actn).setDetailBean(null);
																					   	
																					     
																					     if(ServiceKey.equals("tugHire"))
																					     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																					     else if(ServiceKey.equals("waterSupply"))
																					     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																					     else
																				         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																				         return null;
																					}
																					else
																						if(portDuesGrid.equals("Y") && pilotageGrid.equals("N")&& berthHireGrid.equals("N"))
																						{
																							al.add(" Pilotage and Berth Hire services are mandatory and missing for this vessel.");
																							al.add("You cannot save this Vessel Assessment. ");
																							ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																							((VesselAssessmentAction) actn).setBean(null);
																						     ((VesselAssessmentAction) actn).setDetailBean(null);
																						   	
																						     
																						     if(ServiceKey.equals("tugHire"))
																						     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																						     else if(ServiceKey.equals("waterSupply"))
																						     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																						     else
																					         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																					         return null;
																						}
																						else
																							if(portDuesGrid.equals("N") && pilotageGrid.equals("Y")&& berthHireGrid.equals("N"))
																							{
																								al.add(" Port Dues and Berth Hire services are mandatory and missing for this vessel.");
																								al.add("You cannot save this Vessel Assessment. ");
																								ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																								((VesselAssessmentAction) actn).setBean(null);
																							     ((VesselAssessmentAction) actn).setDetailBean(null);
																							   	
																							     
																							     if(ServiceKey.equals("tugHire"))
																							     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																							     else if(ServiceKey.equals("waterSupply"))
																							     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																							     else
																						         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																						         return null;
																							}
																							else{
																									al.add(" Pilotage and Port Dues and Berth Hire services are mandatory and missing for this vessel.");
																									al.add("You cannot save this Vessel Assessment. ");
																									ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																									((VesselAssessmentAction) actn).setBean(null);
																								     ((VesselAssessmentAction) actn).setDetailBean(null);
																								   	
																								     
																								     if(ServiceKey.equals("tugHire"))
																								     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																								     else if(ServiceKey.equals("waterSupply"))
																								     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																								     else
																							         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																							         return null;
																							    }
														}
													else
														if(portDuesDBCheck.equals("Y")&& pilotageDBCheck.equals("Y") && berthHireDBCheck.equals("N") )
														{
															
															
																	if(portDuesGrid.equals("N") && pilotageGrid.equals("Y"))
																	{
																		al.add(" Port Dues service is mandatory and missing for this vessel.");
																		al.add("You cannot save this Vessel Assessment. ");
																		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																		((VesselAssessmentAction) actn).setBean(null);
																	     ((VesselAssessmentAction) actn).setDetailBean(null);
																	   	
																	     
																	     if(ServiceKey.equals("tugHire"))
																	     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																	     else if(ServiceKey.equals("waterSupply"))
																	     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																	     else
																         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																         return null;
																	}
																		else
																				if(portDuesGrid.equals("Y") && pilotageGrid.equals("N"))
																				{
																					al.add(" Pilotage service is mandatory and missing for this vessel.");
																					al.add("You cannot save this Vessel Assessment. ");
																					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																					((VesselAssessmentAction) actn).setBean(null);
																				     ((VesselAssessmentAction) actn).setDetailBean(null);
																				   	
																				     
																				     if(ServiceKey.equals("tugHire"))
																				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																				     else if(ServiceKey.equals("waterSupply"))
																				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																				     else
																			         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																			         return null;
																				}
																				else
																					
																					{
																						al.add(" Port Dues and Pilotage services are mandatory and missing for this vessel.");
																						al.add("You cannot save this Vessel Assessment. ");
																						ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																						((VesselAssessmentAction) actn).setBean(null);
																					     ((VesselAssessmentAction) actn).setDetailBean(null);
																					   	
																					     
																					     if(ServiceKey.equals("tugHire"))
																					     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																					     else if(ServiceKey.equals("waterSupply"))
																					     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																					     else
																				         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																				         return null;
																					}
																					
																						
														}
														else
															if(portDuesDBCheck.equals("Y")&& pilotageDBCheck.equals("N") && berthHireDBCheck.equals("Y") )
															{
																if(portDuesGrid.equals("N") && berthHireGrid.equals("Y"))
																{
																	al.add(" Port Dues service is mandatory and missing for this vessel.");
																	al.add("You cannot save this Vessel Assessment. ");
																	ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																	((VesselAssessmentAction) actn).setBean(null);
																     ((VesselAssessmentAction) actn).setDetailBean(null);
																   	
																     
																     if(ServiceKey.equals("tugHire"))
																     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																     else if(ServiceKey.equals("waterSupply"))
																     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																     else
															         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
															         return null;
																}
																	else
																			if(portDuesGrid.equals("Y") && berthHireGrid.equals("N"))
																			{
																				al.add(" Berth Hire service is mandatory and missing for this vessel.");
																				al.add("You cannot save this Vessel Assessment. ");
																				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																				((VesselAssessmentAction) actn).setBean(null);
																			     ((VesselAssessmentAction) actn).setDetailBean(null);
																			   	
																			     
																			     if(ServiceKey.equals("tugHire"))
																			     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																			     else if(ServiceKey.equals("waterSupply"))
																			     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																			     else
																		         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																		         return null;
																			}
																			else
																				
																				{
																					al.add(" Port Dues and Berth Hire are mandatory and missing for this vessel.");
																					al.add("You cannot save this Vessel Assessment. ");
																					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																					((VesselAssessmentAction) actn).setBean(null);
																				     ((VesselAssessmentAction) actn).setDetailBean(null);
																				   	
																				     
																				     if(ServiceKey.equals("tugHire"))
																				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																				     else if(ServiceKey.equals("waterSupply"))
																				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																				     else
																			         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																			         return null;
																				}
															}
															else
																if(portDuesDBCheck.equals("N")&& pilotageDBCheck.equals("Y") && berthHireDBCheck.equals("Y") )
																{
																	
																	if(pilotageGrid.equals("N") && berthHireGrid.equals("Y"))
																	{
																		al.add(" Pilotage service is mandatory and missing for this vessel.");
																		al.add("You cannot save this Vessel Assessment. ");
																		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																		((VesselAssessmentAction) actn).setBean(null);
																	     ((VesselAssessmentAction) actn).setDetailBean(null);
																	   	
																	     
																	     if(ServiceKey.equals("tugHire"))
																	     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																	     else if(ServiceKey.equals("waterSupply"))
																	     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																	     else
																         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																         return null;
																	}
																		else
																				if(pilotageGrid.equals("Y") && berthHireGrid.equals("N"))
																				{
																					al.add(" Berth Hire service is mandatory and missing for this vessel.");
																					al.add("You cannot save this Vessel Assessment. ");
																					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																					((VesselAssessmentAction) actn).setBean(null);
																				     ((VesselAssessmentAction) actn).setDetailBean(null);
																				   	
																				     
																				     if(ServiceKey.equals("tugHire"))
																				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																				     else if(ServiceKey.equals("waterSupply"))
																				     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																				     else
																			         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																			         return null;
																				}
																				else
																					
																					{
																						al.add(" Pilotage and Berth Hire are mandatory and missing for this vessel.");
																						al.add("You cannot save this Vessel Assessment. ");
																						ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																						((VesselAssessmentAction) actn).setBean(null);
																					     ((VesselAssessmentAction) actn).setDetailBean(null);
																					   	
																					     
																					     if(ServiceKey.equals("tugHire"))
																					     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																					     else if(ServiceKey.equals("waterSupply"))
																					     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																					     else
																				         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																				         return null;
																					}
																}
																else
																	if(portDuesDBCheck.equals("N")&& pilotageDBCheck.equals("N") && berthHireDBCheck.equals("Y") )
																	{
																		if(berthHireGrid.equals("N"))
																		{
																			al.add(" Berth Hire service is mandatory and missing for this vessel.");
																			al.add("You cannot save this Vessel Assessment. ");
																			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																			((VesselAssessmentAction) actn).setBean(null);
																		     ((VesselAssessmentAction) actn).setDetailBean(null);
																		   	
																		     
																		     if(ServiceKey.equals("tugHire"))
																		     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																		     else if(ServiceKey.equals("waterSupply"))
																		     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																		     else
																	         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																	         return null;
																		}
																	}
																	else
																		if(portDuesDBCheck.equals("N")&& pilotageDBCheck.equals("Y") && berthHireDBCheck.equals("N") )
																		{
																			if(pilotageGrid.equals("N"))
																			{
																				al.add(" Pilotage service is mandatory and missing for this vessel.");
																				al.add("You cannot save this Vessel Assessment. ");
																				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																				((VesselAssessmentAction) actn).setBean(null);
																			     ((VesselAssessmentAction) actn).setDetailBean(null);
																			   	
																			     
																			     if(ServiceKey.equals("tugHire"))
																			     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																			     else if(ServiceKey.equals("waterSupply"))
																			     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																			     else
																		         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																		         return null;
																			}
																		}
																		else if(portDuesDBCheck.equals("Y")&& pilotageDBCheck.equals("N") && berthHireDBCheck.equals("N"))
																		{
																			if(portDuesGrid.equals("N"))
																			{
																				al.add(" Port Dues service is mandatory and missing for this vessel.");
																				al.add("You cannot save this Vessel Assessment. ");
																				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
																				((VesselAssessmentAction) actn).setBean(null);
																			    ((VesselAssessmentAction) actn).setDetailBean(null);
																			   	
																			     
																			     if(ServiceKey.equals("tugHire"))
																			     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditTugHire&pk="+pk+" ");
																			     else if(ServiceKey.equals("waterSupply"))
																			     response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEditWaterSupply&pk="+pk+" ");
																			     else
																		         response.sendRedirect("ServicePlanAction.action?task=onGridClickForDetailRecordEdit&pk="+pk+" ");
																		         return null;
																			}
																		}
													
//					
													     
												}
												
						
						//Checking Mandatory services against vesseltype :Ends
												
					    /*
					     * 
					     * ****************************** For Mandatory service **********************************************************
					     * 							
					     */
		}/// change request by subhasish da  // flag if ends
	   
		if(bean.getVoyagestatus().equals("Foreign"))
		 {
			bean.setStatus_foreign_coastal("F");
		 }
		else if(bean.getVoyagestatus().equals("Coastal"))
		{
		   bean.setStatus_foreign_coastal("C");
		}						
		if( VesselAssessmentDetailList.size()!=0)
		{
			for(int i=0; i<VesselAssessmentDetailList.size();i++)
			{
				VesselAssessmentDetailEBean vadBean =(VesselAssessmentDetailEBean)VesselAssessmentDetailList.get(i);
				if(vadBean.getPort_conv_flagDesc().equals("No"))
				{
					vadBean.setPort_conv_flag("N");
				}
				else if(vadBean.getPort_conv_flagDesc().equals("Yes"))
				{
					vadBean.setPort_conv_flag("Y");
				}
				
				if (vadBean.getVesselAssessmentDetailLevyEBean() == null) 
				{
					ArrayList vesselAssessmentDetailLevylist=(ArrayList)request.getSession().getAttribute("DODLIST");
					for(int j=0;vesselAssessmentDetailLevylist!=null && j< vesselAssessmentDetailLevylist.size();j++)
					{
						VesselAssessmentDetailLevyEBean levyBean = (VesselAssessmentDetailLevyEBean)vesselAssessmentDetailLevylist.get(j);
						String serviceReqId = vadBean.getServ_req_id();
						String ratecd= vadBean.getRate_cd();
						if(levyBean.getServ_req_id().equals(serviceReqId) && levyBean.getRate_cd().equals(ratecd) )
						{
							 ArrayList<VesselAssessmentDetailLevyEBean> list = new ArrayList<VesselAssessmentDetailLevyEBean>();
						     list.add(levyBean);
							 vadBean.setVesselAssessmentDetailLevyEBean(list);
					    }
					}
				}
				
				if (vadBean.getVesselAssessmentDetailExemptionEBean() == null) 
				{
					ArrayList vesselAssessmentDetailExemptionlist=(ArrayList)request.getSession().getAttribute("EXEMPDODLIST");
					for(int j=0;vesselAssessmentDetailExemptionlist!=null && j< vesselAssessmentDetailExemptionlist.size();j++)
					{
						VesselAssessmentDetailExemptionEBean exempBean = (VesselAssessmentDetailExemptionEBean)vesselAssessmentDetailExemptionlist.get(j);
						String serviceReqId = vadBean.getServ_req_id();
						String ratecd= vadBean.getRate_cd();
						if(exempBean.getServ_req_id().equals(serviceReqId) && exempBean.getRate_cd().equals(ratecd) )
						{
							 ArrayList<VesselAssessmentDetailExemptionEBean> list = new ArrayList<VesselAssessmentDetailExemptionEBean>();
						     list.add(exempBean);
							 vadBean.setVesselAssessmentDetailExemptionEBean(list);
					    }
					}
				}
				
			}
		}	
		
		bean.setVesselAssessmentDetailEBean(VesselAssessmentDetailList);
		
		
		
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		ControllerUtil.setAuditInfo(request, bean);
			
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,
					"Vessel Assessment Added Successfully");
		
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);		
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		ControllerUtil.multiEntryClean(request);
		((VesselAssessmentAction) actn).setBean(null);
		
				
		return show(request,response,actn); // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			readdSave
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
//	@SuppressWarnings({ "unchecked", "rawtypes" })
//	public String readdSave(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception {
//
//		if (actn != null) {
//			bean = ((VesselAssessmentAction) actn).getBean();
//			
//		}
//		int portDuesYesCount =0;
//		//int portDuesNoCount =0;
//		int pilotageYesCount=0;
//		//int pilotageNoCount=0;
//		int berthHireYesCount=0;
//		//int berthHireNoCount=0;
//		
//		String servicePlanId=null;
//		
//		String portDuesGrid=null;
//		String pilotageGrid=null;
//		String berthHireGrid=null;
//		
////		String service=null;
//		String retrn= null;
//		
//		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
//		bean.setZone_id(zoneID);
//		
//
//		
//		ArrayList VesselAssessmentDetailList = ControllerUtil.multiEntryCollectAll("VesselAssessmentDetail_grid_id",request);// M.E. ************************
//		
//		/*
//		 * 
//		 * ****************************** For Mandatory service **********************************************************
//		 * 
//		 */
//		
//				
//		//Checking Mandatory services against vesseltype :Starts :(instructed by Suvasish da : 7/11/2012)
//			
//		
//								if( VesselAssessmentDetailList.size()!=0)
//								{
//									for(int i=0; i<VesselAssessmentDetailList.size();i++)
//									{
//										VesselAssessmentDetailEBean vadBean =(VesselAssessmentDetailEBean)VesselAssessmentDetailList.get(i);
//										servicePlanId= vadBean.getServ_req_id();
//										servicePlanId=servicePlanId.substring(11);
//										System.out.println("Service : "+servicePlanId);
//										
//										if(servicePlanId.equals("PDS"))
//										{
//											portDuesYesCount++;
//										}
//																				
//										 if(servicePlanId.equals("PLT"))
//										{
//											 pilotageYesCount++;
//										}
//										
//										 
//										if(servicePlanId.equals("BHC"))
//											{
//											    berthHireYesCount++;
//										    }
//										   
//											
//											
//									}//end of for loop
//									if(portDuesYesCount>0)// for portDues service
//									{
//										portDuesGrid="Y";
//									}
//									else{
//										portDuesGrid="N";
//									}
//									
//									if(pilotageYesCount>0)// for pilotage service
//									{
//										pilotageGrid="Y";
//									}
//									else{
//										pilotageGrid="N";
//									}
//									
//									if(berthHireYesCount>0)// for berth Hire service
//									{
//										berthHireGrid="Y";
//									}
//									else{
//										berthHireGrid="N";
//									}
//									
//									String vtype =bean.getVesseltype();
//									System.out.println("vtype : "+vtype);
//									Object param[]={vtype,bean.getZone_id(),portDuesGrid,pilotageGrid,berthHireGrid};
//									retrn = (String)objLocalRemote.checkMandatorySaveMssg(param);
//								}
//								if(retrn.equals("failure"))
//								{
//									ArrayList al = new ArrayList();
//									
//									if(portDuesGrid.equals("Y")&& pilotageGrid.equals("Y") && berthHireGrid.equals("N") )
//									{
//										al.add(" Berth Hire services is mandatory and missing for this vessel.");
//										al.add("You cannot save this Vessel Assessment. ");
//										ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//									}
//									else
//										if(portDuesGrid.equals("Y")&& pilotageGrid.equals("N") && berthHireGrid.equals("Y") )
//										{
//											al.add(" Pilotage service is mandatory and missing for this vessel.");
//											al.add("You cannot save this Vessel Assessment. ");
//											ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//										}
//										else
//											if(portDuesGrid.equals("N")&& pilotageGrid.equals("Y") && berthHireGrid.equals("Y") )
//											{
//												al.add(" PortDues service is mandatory and missing for this vessel.");
//												al.add("You cannot save this Vessel Assessment. ");
//												ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//											}
//											else
//												if(portDuesGrid.equals("N")&& pilotageGrid.equals("N") && berthHireGrid.equals("Y") )
//												{
//													al.add(" PortDues and Pilotage services are mandatory and missing for this vessel.");
//													al.add("You cannot save this Vessel Assessment. ");
//													ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//												}
//												else
//													if(portDuesGrid.equals("Y")&& pilotageGrid.equals("N") && berthHireGrid.equals("N") )
//													{
//														al.add("Pilotage and Berth Hire services are mandatory and missing for this vessel.");
//														al.add("You cannot save this Vessel Assessment. ");
//														ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//													}
//													else
//														if(portDuesGrid.equals("N")&& pilotageGrid.equals("Y") && berthHireGrid.equals("Y") )
//														{
//															al.add(" PortDues and Berth Hire services are mandatory and missing for this vessel.");
//															al.add("You cannot save this Vessel Assessment. ");
//															ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//														}
//														else
//														   {
//																al.add(" PortDues,Pilotage and Berth Hire services are mandatory and missing for this vessel.");
//																al.add("You cannot save this Vessel Assessment. ");
//																ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//															}
//									     ((VesselAssessmentAction) actn).setBean(null);
//									     ((VesselAssessmentAction) actn).setDetailBean(null);
//								          return  add(request,response,actn);
//								}
//		
//		//Checking Mandatory services against vesseltype :Ends
//								
//	    /*
//	     * 
//	     * ****************************** For Mandatory service **********************************************************
//	     * 							
//	     */
//		if( VesselAssessmentDetailList.size()!=0)
//		{
//			for(int i=0; i<VesselAssessmentDetailList.size();i++)
//			{
//				VesselAssessmentDetailEBean vadBean =(VesselAssessmentDetailEBean)VesselAssessmentDetailList.get(i);
//				if(vadBean.getPort_conv_flagDesc().equals("No"))
//				{
//					vadBean.setPort_conv_flag("N");
//				}
//				else if(vadBean.getPort_conv_flagDesc().equals("Yes"))
//				{
//					vadBean.setPort_conv_flag("Y");
//				}
//				
//				if (vadBean.getVesselAssessmentDetailLevyEBean() == null) 
//				{
//					ArrayList vesselAssessmentDetailLevylist=(ArrayList)request.getSession().getAttribute("DODLIST");
//					for(int j=0;vesselAssessmentDetailLevylist!=null && j< vesselAssessmentDetailLevylist.size();j++)
//					{
//						VesselAssessmentDetailLevyEBean levyBean = (VesselAssessmentDetailLevyEBean)vesselAssessmentDetailLevylist.get(j);
//						String serviceReqId = vadBean.getServ_req_id();
//						String ratecd= vadBean.getRate_cd();
//						if(levyBean.getServ_req_id().equals(serviceReqId) && levyBean.getRate_cd().equals(ratecd) )
//						{
//							 ArrayList<VesselAssessmentDetailLevyEBean> list = new ArrayList<VesselAssessmentDetailLevyEBean>();
//						     list.add(levyBean);
//							 vadBean.setVesselAssessmentDetailLevyEBean(list);
//					    }
//					}
//				}
//				
//				if (vadBean.getVesselAssessmentDetailExemptionEBean() == null) 
//				{
//					ArrayList vesselAssessmentDetailExemptionlist=(ArrayList)request.getSession().getAttribute("EXEMPDODLIST");
//					for(int j=0;vesselAssessmentDetailExemptionlist!=null && j< vesselAssessmentDetailExemptionlist.size();j++)
//					{
//						VesselAssessmentDetailExemptionEBean exempBean = (VesselAssessmentDetailExemptionEBean)vesselAssessmentDetailExemptionlist.get(j);
//						String serviceReqId = vadBean.getServ_req_id();
//						String ratecd= vadBean.getRate_cd();
//						if(exempBean.getServ_req_id().equals(serviceReqId) && exempBean.getRate_cd().equals(ratecd) )
//						{
//							 ArrayList<VesselAssessmentDetailExemptionEBean> list = new ArrayList<VesselAssessmentDetailExemptionEBean>();
//						     list.add(exempBean);
//							 vadBean.setVesselAssessmentDetailExemptionEBean(list);
//					    }
//					}
//				}
//				
//			}
//		}	
//		
//		bean.setVesselAssessmentDetailEBean(VesselAssessmentDetailList);
//		
//		
//		
//		
//		/********************************
//		 * MULTI ENTRY END
//		 *********************************/			
//		ControllerUtil.setAuditInfo(request, bean);
//		
//		
//		Object ret = objLocalRemote.readd(bean);
//		
//		if (((String[])ret)[0].equals("success"))
//		{	
//			ControllerUtil.setPageSuccessMessage(request,
//					"Vessel Re-Assessment Added Successfully");
//		
//		} else {
//			ControllerUtil.setPageErrorMessage(request, "Error:"
//					+ ((Object[]) ret)[1]);		
//			ControllerUtil.setPageName(request, READD_PAGE_NAME);
//		}
//		ControllerUtil.multiEntryClean(request);
//		((VesselAssessmentAction) actn).setBean(null);
//		
//		
//		
//	
//		
//		return reshow(request,response,actn); // Forward name
//	}
	
	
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
	
	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
	//	DecimalFormat decim = new DecimalFormat("#0.00");
		String strPK = (String) request.getParameter("pk");
			
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		VesselAssessmentEBean ret = (VesselAssessmentEBean) objLocalRemote.getByPK(strPK);
		
		//Added for GST Implementation 	
		String assessDate = ModelUtil.dateYYYYToString(ret.getBill_asst_dt());
		System.out.println("assessDate********"+assessDate);
		request.getSession().setAttribute("ASSESS_DT", assessDate);
		//GST Implementation 	
		
		String set=(String)request.getSession().getAttribute("RESHOW");
	       if(set.equals("_DISABLED"))
	       { 
	    	  //String  total= ret.getTotal_bill_due_amt();
	    	  
	    	  if(ret.getTotal_bill_due_amt()==null || ret.getTotal_bill_due_amt().equals("null") )
	    	  {
	    		  ret.setTotal_bill_due_amt("0");
	    	  }
	    	  else
	    	  {
	    		  ret.setTotal_bill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(ret.getTotal_bill_due_amt()));
	    	  }
	       }	   
		  else if(set.equals("_ENABLED"))
		  {	  
			  String  total= ret.getTotal_bill_due_amt();
			  if(total==null)
	    	  {
	    		  ret.setTotal_bill_due_amt("0");
	    	  }
	    	  else
	    	  {
	    		  ret.setTotal_bill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(total));
	    	  }
		  }	  
		
		if (actn != null)
		{
			((VesselAssessmentAction) actn).setBean(ret);			
		}
       
		String termcd = ret.getTerms_condt_cd();
		if(termcd==null)
		{
			ret.setTerms_condt_Details("");
		}
		else{
				String termdetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(termcd, 4);
				ret.setTerms_condt_Details(termdetail);
				
		}
		
		String vesselNo = ret.getVessel_no();
		String partycd=ret.getParty_cd();
		
		
		
		if(vesselNo==null)
		{
			ret.setVessel_name("");
			ret.setAgent("");
			ret.setMv_mt_flag("");
			ret.setVesseltype("");
			//ret.setGrt("");
			ret.setNrt("");
			ret.setLoa("");
			ret.setVoyagestatus("");
			
			
			ret.setAnchoragedate("");
			ret.setBerthintype("");
			ret.setConversiontype("");
			ret.setLocation("");
			ret.setExemptioncode("");
			ret.setExchangerate("0");
		}
		else{
			
			
			Object[] retn=(Object[]) objLocalRemote.getHeadervalue(vesselNo);
			
			
			ret.setAnchoragedate(retn[0].toString());
			ret.setBerthintype(retn[1].toString());
			ret.setConversiontype(retn[2].toString());
			ret.setLocation(retn[3].toString());
			ret.setExemptioncode(retn[4].toString());
	//==============================================================================================================================================		
			String rate=retn[5].toString();
			if(rate.trim().equals(""))
				ret.setExchangerate("0");	
			else	
				ret.setExchangerate(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(rate));
	//==============================================================================================================================================		
			
			    ret.setBerthCode(retn[6].toString());
			    String exchngeSl=ret.getExchange_sl_no();
	//==============================================================================================================================================		    
			    if(exchngeSl ==null)
			    {
			      ret.setExchange_sl_no("");
			    }else
			      ret.setExchange_sl_no(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(ret.getExchange_sl_no()));
	//===============================================================================================================================================		    
			    Object[] retnn=(Object[]) objLocalRemote.covertedAgentDatePrevAnchDtStatus(vesselNo,"edit"+","+strPK);
			    for(int i=0;i<retn.length;i++ )
				{
					if(retnn[i]==null)
						retnn[i]= "";
				}
			    
			    Object retnn1=(Object) objLocalRemote.getAgent(partycd); 
		           if(retnn1==null)
		        	   ret.setAgent(" ");
		           else
		        	   ret.setAgent(retnn1.toString());
				
		           ret.setVoyagestatus(retnn[0].toString());
		           ret.setVoyageConvDt(retnn[1].toString());
		           ret.setPrev_party_cd(retnn[2].toString());
		           ret.setPrevAgent(retnn[3].toString());
		           ret.setConvt_party_cd(retnn[4].toString());
		           ret.setConvertAgent(retnn[5].toString());
		           ret.setAgentConvDt(retnn[6].toString());
		           ret.setPrev_anchorage_dt_s(retnn[7].toString());
		           ret.setTripNo(retnn[8].toString());
			
			    ArrayList<Object> list = (ArrayList<Object>)objLocalRemote.getVesselNameAndMTMVFlagAgent(vesselNo);
                for(int i=0;list!=null && i<list.size();i++)
                {
                	Object[] obj =(Object[])list.get(i);
                	if(obj==null)
                	{
                		ret.setVessel_name("");
            			ret.setAgent("");
            			ret.setMv_mt_flag("");
            			ret.setVesseltype("");
            		//	ret.setGrt("");
            			ret.setNrt("");
            			ret.setLoa("");
            		//	ret.setVoyagestatus("");
                	}
                	else
                	{
                		ret.setVessel_name(obj[0].toString());
            			ret.setMv_mt_flag(obj[1].toString());
            			// ########################### for Ref vessel handling shifting case :starts ##################### //
            			
            		//	ret.setAgent(obj[2].toString());
            			
            			// ########################### for Ref vessel handling shifting case :e ##################### //
            			ret.setVesseltype(obj[3].toString());
            		//	ret.setGrt(obj[4].toString());
            			ret.setNrt(obj[4].toString());
            			ret.setLoa(obj[5].toString());
            			//ret.setVoyagestatus(obj[6].toString());
                	}
                	
                }

				
		}
		
		ArrayList vesselAssessmentDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getVesselAssessmentDetailEBean().toArray(), VesselAssessmentDetailEBean.class.getName());
		for(int j=0;vesselAssessmentDetailList!=null && j<vesselAssessmentDetailList.size();j++)
		{
			VesselAssessmentDetailEBean vadEBean = ( VesselAssessmentDetailEBean)vesselAssessmentDetailList.get(j);
			
			String termcddetail = vadEBean.getTerms_condt_cd();
			if(termcddetail==null)
			{
				vadEBean.setTerms_condt_details("");
			}
			else{
					String term_detail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(termcddetail, 4);
					vadEBean.setTerms_condt_details(term_detail);
					
			}
			
			String ratecd = vadEBean.getRate_cd();
			if(ratecd==null)
			{
				vadEBean.setRate_Details("");
			}
			else{
					String ratedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(ratecd, 1);
					vadEBean.setRate_Details(ratedetail);
					
			}
			
			String servicecd = vadEBean.getService_cd();
			if(servicecd==null)
			{
				vadEBean.setService_desc("");
			}
			else{
					String servicedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 3);
					vadEBean.setService_desc(servicedetail);
					
			}
			
			 servicecd = vadEBean.getService_cd();
			if(servicecd==null)
			{
				vadEBean.setServicekey("");
			}
			else{
					String servicekey = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 5);
					vadEBean.setServicekey(servicekey);
					
			}
//			DecimalFormat decim1 = new DecimalFormat("#0.0000");
//			 ratecd = vadEBean.getRate_cd();
//				if(ratecd==null)
//				{
//					vadEBean.setRate("");
//				}
//				else{
//						String rate = (String)objLocalRemote.getRate(ratecd, bean.getVoyagestatus(),vadEBean.getServ_req_id(),vadEBean.getServ_req_amendment_no());
//						if(rate==null || rate.trim().equals(""))
//						{
//							 vadEBean.setRate("0.00");
//						}
//						else
//						   vadEBean.setRate(decim1.format(Double.parseDouble(rate)));
//						
//				}
				String coldmove="";
				String berthtype="";
				Object[] param1 ={bean.getVessel_no(),vadEBean.getServ_req_id()};
				ArrayList<Object> resultSet=(ArrayList<Object>) objLocalRemote.getRelatedInfo(param1);
				if(resultSet.size()!=0)
				{
					Object[] rs = (Object[])resultSet.get(0);
					if(rs[0] ==null || rs[0].toString().trim().equals(""))
					{
						coldmove="N";
					}
					
					if(rs[1] ==null || rs[1].toString().trim().equals(""))
					{
						berthtype="";
					}
					else 
						if(rs[1].toString().trim().equals("G"))
							{
							   berthtype="General";
							}
						else 
							if(rs[1].toString().trim().equals("B"))
								{
								   berthtype="Ballast";
								}
							else 
								if(rs[1].toString().trim().equals("U"))
									{
									  berthtype="Unshipment/Reshipment";
									}
				
				}
				if(coldmove.equals("Y"))
				{
					vadEBean.setColdmoveflag("true");
				}
				else
				{
					vadEBean.setColdmoveflag("false");
				}
				vadEBean.setBerthtype(berthtype);
			
		//--------------------------------Only For Exemption Detail in Detail Page------------------:Starts		
				ArrayList vesselAssessmentDODExemplist=(ArrayList)request.getSession().getAttribute("EXEMPDODLIST");
				ArrayList<String[]> exempCdList = new ArrayList<String[]>();
				if(vesselAssessmentDODExemplist!=null )
				{
					if(vesselAssessmentDODExemplist.size()!=0 )
					{
						for(int i=0;vesselAssessmentDODExemplist!=null && i< vesselAssessmentDODExemplist.size();i++)
						{
							VesselAssessmentDetailExemptionEBean vadExempEBean =  (VesselAssessmentDetailExemptionEBean)vesselAssessmentDODExemplist.get(i);
							String exempCd =vadExempEBean.getExem_rate_cd(); 
							String serviceReqId =vadExempEBean.getServ_req_id();
							String Param[]={exempCd,serviceReqId};
							exempCdList.add(Param);
					
						}
					}
				}
				String exempCode ="";
				if(exempCdList.size() !=0)
				{
					for(int l=0;exempCdList!=null && l<exempCdList.size();l++)
					{
						String[] rs=exempCdList.get(l);
						String exempCd =null;
						String servRsReqId=null;
						if(rs[0]==null)
						{
							exempCd="";
						}
						else
						 exempCd = rs[0];
						
						if(rs[1]==null)
						{
							servRsReqId="";
						}else
						 servRsReqId=rs[1];
						
						String serviceReqId = vadEBean.getServ_req_id();
						if(servRsReqId.equals(serviceReqId))
						{
							exempCode=exempCd;
							 
					    }
					}
				}
					
				Object[] objct={vadEBean.getRate_cd(),exempCode};
				ArrayList<Object> dataSet = (ArrayList<Object>)objLocalRemote.ForExemptionQueryResultset(objct);
				if(dataSet.size()!=0)
				{
				  String exempDetail =dataSet.get(0).toString();
				  if(exempDetail==null)
					   exempDetail="";
				  else
					  vadEBean.setExempdetail(exempDetail);
			    
				}
				else{
					vadEBean.setExempdetail("");
				    }
				    vadEBean.setExempcode(exempCode);
				    
		  //--------------------------------Only For Exemption Detail in Detail Page------------------:Ends			    
		}
		
		ret.setVesselAssessmentDetailEBean(null);
		
		
		ArrayList<VesselAssessmentDetailEBean> detaillist = new ArrayList<VesselAssessmentDetailEBean>();
		if(vesselAssessmentDetailList != null)
		{
			for(int i = 0; i < vesselAssessmentDetailList.size(); i++)
			{
				VesselAssessmentDetailEBean vesselAssessmentDetailEBean = (VesselAssessmentDetailEBean)vesselAssessmentDetailList.get(i);
				
				
				
				set=(String)request.getSession().getAttribute("RESHOW");
			       if(set.equals("_DISABLED"))// Assessment
			       { 
			    	   
			    	   String servreqid=vesselAssessmentDetailEBean.getServ_req_id();
		    		   String[] serv=servreqid.split("/");
		    		   Object paramcheck = request.getSession().getAttribute("_PARAM");
		    		   if(serv[2].equals("TUG") && paramcheck.equals("tugHire"))
		    		   {
		    			    String asstNo =vesselAssessmentDetailEBean.getBill_asst_no();
							String asstSlNo=vesselAssessmentDetailEBean.getAsst_sl_no();
					        String basicAmt=     vesselAssessmentDetailEBean.getBasic_amt();
							String exemptionAmt= vesselAssessmentDetailEBean.getExmp_amt();
							String levyAmt=      vesselAssessmentDetailEBean.getLevy_amt();
							String billamt=        vesselAssessmentDetailEBean.getBill_amt();
							String billDueDate= vesselAssessmentDetailEBean.getBill_due_amt();
							String billPaidAmt=vesselAssessmentDetailEBean.getBill_paid_amt();
							String dlevy=vesselAssessmentDetailEBean.getDredging_levy();	
			
//=========================================================================================================================================================================						
						//	String eduCess=vesselAssessmentDetailEBean.getEdu_cess();
						//	String hEduCess=vesselAssessmentDetailEBean.getH_edu_cess();
							Object[] paramtr ={vesselAssessmentDetailEBean.getBill_asst_no(),vesselAssessmentDetailEBean.getAsst_sl_no()};
							Object[] retnnn = (Object[])objLocalRemote.getServiceTax(paramtr);
							String eduCess= retnnn[0].toString();
							String hEduCess=retnnn[1].toString();
							String tds=retnnn[2].toString();
							String serviceTax=retnnn[3].toString();
							String grossAmt=retnnn[4].toString();
							
						//	String serviceTax=vesselAssessmentDetailEBean.getService_tax();
						//	String tds=vesselAssessmentDetailEBean.getTds();
							
//==========================================================================================================================================================================							
							String cancel_amt=vesselAssessmentDetailEBean.getCancel_amt();
							String notUtilizeAmt= vesselAssessmentDetailEBean.getNot_util_amt();
							String dredgingLevy = vesselAssessmentDetailEBean.getDredging_levy();
							String Ousting_prio_chrg = vesselAssessmentDetailEBean.getOusting_prio_chrg();
						//	String grossAmt = vesselAssessmentDetailEBean.getGross_amt();
							String trd_exemption=vesselAssessmentDetailEBean.getTrade_notice_exmp_amt();
							
							String param[]={asstNo,asstSlNo};
							Object[] retnn =(Object[])objLocalRemote.getHourBasicTankarCranageAddlForEdit(param);
							
							vesselAssessmentDetailEBean.setHour(retnn[0].toString());
							vesselAssessmentDetailEBean.setBasic_amount(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(retnn[1].toString()));
							vesselAssessmentDetailEBean.setTanker_charge(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(retnn[2].toString()));
							vesselAssessmentDetailEBean.setCranage_charges(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(retnn[3].toString()));
							vesselAssessmentDetailEBean.setAddl_charges(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(retnn[4].toString()));
							
							if(serviceTax==null && eduCess==null && hEduCess==null )
							{
								vesselAssessmentDetailEBean.setTot_service_tax("0");
							}
							else
							{
								if(serviceTax==null) serviceTax="0";if(eduCess==null) eduCess="0";if(hEduCess==null) hEduCess="0";
								Double totSerTax=Double.parseDouble(serviceTax)+Double.parseDouble(eduCess)+Double.parseDouble(hEduCess);
								vesselAssessmentDetailEBean.setTot_service_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(Double.toString(totSerTax)));
							}
							
							if(trd_exemption==null)
							{
								vesselAssessmentDetailEBean.setTrade_notice_exmp_amt("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setTrade_notice_exmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(trd_exemption));
							}
							if(grossAmt==null)
							{
								vesselAssessmentDetailEBean.setGross_amt("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setGross_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(grossAmt));
							}
					
							if(dredgingLevy==null)
							{
								vesselAssessmentDetailEBean.setDredging_levy("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getDredging_levy()));
							}
							
							if(Ousting_prio_chrg==null)
							{
								vesselAssessmentDetailEBean.setOusting_prio_chrg("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setOusting_prio_chrg(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getOusting_prio_chrg()));
							}
							
							if(notUtilizeAmt==null)
							{
								vesselAssessmentDetailEBean.setNot_util_amt("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setNot_util_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getNot_util_amt()));
							}
							
							if(cancel_amt==null)
							{
								vesselAssessmentDetailEBean.setCancel_amt("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setCancel_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getCancel_amt()));
							}
							
							if(tds==null)
							{
								vesselAssessmentDetailEBean.setTds("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setTds(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getTds()));
							}
							if(serviceTax==null)
							{
								vesselAssessmentDetailEBean.setService_tax("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setService_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getService_tax()));
							}
							
							if(hEduCess==null)
							{
								vesselAssessmentDetailEBean.setH_edu_cess("0");	
							}
							else
							{
								vesselAssessmentDetailEBean.setH_edu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getH_edu_cess()));
							}
							
							if(eduCess==null)
							{
								vesselAssessmentDetailEBean.setEdu_cess("0");
							}
							else
							{
								vesselAssessmentDetailEBean.setEdu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getEdu_cess()));
							}
							
							if(dlevy==null)
							{
								vesselAssessmentDetailEBean.setDredging_levy("0");
							}
							else
							{
								vesselAssessmentDetailEBean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getDredging_levy()));
							}
							
							if(billPaidAmt==null)
							{
								vesselAssessmentDetailEBean.setBill_paid_amt("0");
							}
							else
							{
								vesselAssessmentDetailEBean.setBill_paid_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getBill_paid_amt()));
							}
							
							if(billDueDate==null)
							{
								vesselAssessmentDetailEBean.setBill_due_amt("0");
							}
							else
							{
								vesselAssessmentDetailEBean.setBill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getBill_due_amt()));
							}
							
							
							if(basicAmt==null)
							{
								vesselAssessmentDetailEBean.setBasic_amt("0");
							}
							else
							{
								vesselAssessmentDetailEBean.setBasic_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(basicAmt));
							}
							
							
							 if(exemptionAmt==null)
							{
								vesselAssessmentDetailEBean.setExmp_amt("0");
							}
							 else
								{
							    	vesselAssessmentDetailEBean.setExmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(exemptionAmt));
								} 
							 
							 if(levyAmt==null)
							{
								vesselAssessmentDetailEBean.setLevy_amt("0");
							}
							 else
								{
							    	vesselAssessmentDetailEBean.setLevy_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(levyAmt));
								}
							 
							 if(billamt==null)
							{
								vesselAssessmentDetailEBean.setBill_amt("0");
							}
							 else
								{
								 vesselAssessmentDetailEBean.setBill_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(billamt));
								}
		    		   }
		    		   else{
			    	    String asstNo =vesselAssessmentDetailEBean.getBill_asst_no();
						String asstSlNo=vesselAssessmentDetailEBean.getAsst_sl_no();
				        String basicAmt=     vesselAssessmentDetailEBean.getBasic_amt();
						String exemptionAmt= vesselAssessmentDetailEBean.getExmp_amt();
						String levyAmt=      vesselAssessmentDetailEBean.getLevy_amt();
						String billamt=        vesselAssessmentDetailEBean.getBill_amt();
						String billDueDate= vesselAssessmentDetailEBean.getBill_due_amt();
						String billPaidAmt=vesselAssessmentDetailEBean.getBill_paid_amt();
						String dlevy=vesselAssessmentDetailEBean.getDredging_levy();	
						//=========================================================================================================================================================================						
						//	String eduCess=vesselAssessmentDetailEBean.getEdu_cess();
						//	String hEduCess=vesselAssessmentDetailEBean.getH_edu_cess();
							
							Object[] paramtr ={vesselAssessmentDetailEBean.getBill_asst_no(),vesselAssessmentDetailEBean.getAsst_sl_no()};
							Object[] retnnn = (Object[])objLocalRemote.getServiceTax(paramtr);
							String eduCess= retnnn[0].toString();
							String hEduCess=retnnn[1].toString();
							String tds=retnnn[2].toString();
							String serviceTax=retnnn[3].toString();
							String grossAmt=retnnn[4].toString();
							
						//	String serviceTax=vesselAssessmentDetailEBean.getService_tax();
						//	String tds=vesselAssessmentDetailEBean.getTds();
							
                       //==========================================================================================================================================================================							
						String cancel_amt=vesselAssessmentDetailEBean.getCancel_amt();
						String notUtilizeAmt= vesselAssessmentDetailEBean.getNot_util_amt();
						String dredgingLevy = vesselAssessmentDetailEBean.getDredging_levy();
						String Ousting_prio_chrg = vesselAssessmentDetailEBean.getOusting_prio_chrg();
					//	String grossAmt = vesselAssessmentDetailEBean.getGross_amt();
						String trd_exemption=vesselAssessmentDetailEBean.getTrade_notice_exmp_amt();
						
						String param[]={asstNo,asstSlNo};
						Object[] retnn =(Object[])objLocalRemote.getHourBasicTankarCranageAddlForEdit(param);
						
						vesselAssessmentDetailEBean.setHour(retnn[0].toString());
						vesselAssessmentDetailEBean.setBasic_amount(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(retnn[1].toString()));
						vesselAssessmentDetailEBean.setTanker_charge(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(retnn[2].toString()));
						vesselAssessmentDetailEBean.setCranage_charges(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(retnn[3].toString()));
						vesselAssessmentDetailEBean.setAddl_charges(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(retnn[4].toString()));
						
						if(serviceTax==null && eduCess==null && hEduCess==null )
						{
							vesselAssessmentDetailEBean.setTot_service_tax("0");
						}
						else
						{
							if(serviceTax==null) serviceTax="0";if(eduCess==null) eduCess="0";if(hEduCess==null) hEduCess="0";
							Double totSerTax=Double.parseDouble(serviceTax)+Double.parseDouble(eduCess)+Double.parseDouble(hEduCess);
							vesselAssessmentDetailEBean.setTot_service_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(Double.toString(totSerTax)));
						}
						
						if(trd_exemption==null)
						{
							vesselAssessmentDetailEBean.setTrade_notice_exmp_amt("0");
						}	
						else
						{
							vesselAssessmentDetailEBean.setTrade_notice_exmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(trd_exemption));
						}
						if(grossAmt==null)
						{
							vesselAssessmentDetailEBean.setGross_amt("0");
						}	
						else
						{
							vesselAssessmentDetailEBean.setGross_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(grossAmt));
						}
				
						if(dredgingLevy==null)
						{
							vesselAssessmentDetailEBean.setDredging_levy("0");
						}	
						else
						{
							vesselAssessmentDetailEBean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getDredging_levy()));
						}
						
						if(Ousting_prio_chrg==null)
						{
							vesselAssessmentDetailEBean.setOusting_prio_chrg("0");
						}	
						else
						{
							vesselAssessmentDetailEBean.setOusting_prio_chrg(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getOusting_prio_chrg()));
						}
						
						if(notUtilizeAmt==null)
						{
							vesselAssessmentDetailEBean.setNot_util_amt("0");
						}	
						else
						{
							vesselAssessmentDetailEBean.setNot_util_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getNot_util_amt()));
						}
						
						if(cancel_amt==null)
						{
							vesselAssessmentDetailEBean.setCancel_amt("0");
						}	
						else
						{
							vesselAssessmentDetailEBean.setCancel_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getCancel_amt()));
						}
						
						if(tds==null)
						{
							vesselAssessmentDetailEBean.setTds("0");
						}	
						else
						{
							vesselAssessmentDetailEBean.setTds(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getTds()));
						}
						if(serviceTax==null)
						{
							vesselAssessmentDetailEBean.setService_tax("0");
						}	
						else
						{
							vesselAssessmentDetailEBean.setService_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getService_tax()));
						}
						
						if(hEduCess==null)
						{
							vesselAssessmentDetailEBean.setH_edu_cess("0");	
						}
						else
						{
							vesselAssessmentDetailEBean.setH_edu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getH_edu_cess()));
						}
						
						if(eduCess==null)
						{
							vesselAssessmentDetailEBean.setEdu_cess("0");
						}
						else
						{
							vesselAssessmentDetailEBean.setEdu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getEdu_cess()));
						}
						
						if(dlevy==null)
						{
							vesselAssessmentDetailEBean.setDredging_levy("0");
						}
						else
						{
							vesselAssessmentDetailEBean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getDredging_levy()));
						}
						
						if(billPaidAmt==null)
						{
							vesselAssessmentDetailEBean.setBill_paid_amt("0");
						}
						else
						{
							vesselAssessmentDetailEBean.setBill_paid_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getBill_paid_amt()));
						}
						
						if(billDueDate==null)
						{
							vesselAssessmentDetailEBean.setBill_due_amt("0");
						}
						else
						{
							vesselAssessmentDetailEBean.setBill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getBill_due_amt()));
						}
						
						
						if(basicAmt==null)
						{
							vesselAssessmentDetailEBean.setBasic_amt("0");
						}
						else
						{
							vesselAssessmentDetailEBean.setBasic_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(basicAmt));
						}
						
						
						 if(exemptionAmt==null)
						{
							vesselAssessmentDetailEBean.setExmp_amt("0");
						}
						 else
							{
						    	vesselAssessmentDetailEBean.setExmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(exemptionAmt));
							} 
						 
						 if(levyAmt==null)
						{
							vesselAssessmentDetailEBean.setLevy_amt("0");
						}
						 else
							{
						    	vesselAssessmentDetailEBean.setLevy_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(levyAmt));
							}
						 
						 if(billamt==null)
						{
							vesselAssessmentDetailEBean.setBill_amt("0");
						}
						 else
							{
							 vesselAssessmentDetailEBean.setBill_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(billamt));
							}
		    		   }//end of all vessel assessment checking else if	
			       }
			       else
			    	   if(set.equals("_ENABLED")) 
			    	   {
			    		  
			    		    String basicAmt=      vesselAssessmentDetailEBean.getBasic_amt();
							String exemptionAmt=  vesselAssessmentDetailEBean.getExmp_amt();
							String levyAmt=       vesselAssessmentDetailEBean.getLevy_amt();
							String cancelAmt=     vesselAssessmentDetailEBean.getCancel_amt();
							String billamt=         vesselAssessmentDetailEBean.getBill_amt();
							String paidAmt=       vesselAssessmentDetailEBean.getBill_paid_amt();
							String dueAmt=		  vesselAssessmentDetailEBean.getBill_due_amt();
							String dlevy=vesselAssessmentDetailEBean.getDredging_levy();	
							String eduCess=vesselAssessmentDetailEBean.getEdu_cess();
							String hEduCess=vesselAssessmentDetailEBean.getH_edu_cess();
							String serviceTax=vesselAssessmentDetailEBean.getService_tax();
							String tds=vesselAssessmentDetailEBean.getTds();
							String notUtilizeAmt= vesselAssessmentDetailEBean.getNot_util_amt();
							String dredgingLevy = vesselAssessmentDetailEBean.getDredging_levy();
							String Ousting_prio_chrg = vesselAssessmentDetailEBean.getOusting_prio_chrg();
							String trd_exemption=vesselAssessmentDetailEBean.getTrade_notice_exmp_amt();
							
							
							if(trd_exemption==null)
							{
								vesselAssessmentDetailEBean.setTrade_notice_exmp_amt("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setTrade_notice_exmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(trd_exemption));
							}					
					
							if(dredgingLevy==null)
							{
								vesselAssessmentDetailEBean.setDredging_levy("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getDredging_levy()));
							}
							
							if(Ousting_prio_chrg==null)
							{
								vesselAssessmentDetailEBean.setOusting_prio_chrg("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setOusting_prio_chrg(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getOusting_prio_chrg()));
							}
							
							if(notUtilizeAmt==null)
							{
								vesselAssessmentDetailEBean.setNot_util_amt("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setNot_util_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getNot_util_amt()));
							}
													
							if(tds==null)
							{
								vesselAssessmentDetailEBean.setTds("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setTds(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getTds()));
							}
							if(serviceTax==null)
							{
								vesselAssessmentDetailEBean.setService_tax("0");
							}	
							else
							{
								vesselAssessmentDetailEBean.setService_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getService_tax()));
							}
							
							if(hEduCess==null)
							{
								vesselAssessmentDetailEBean.setH_edu_cess("0");	
							}
							else
							{
								vesselAssessmentDetailEBean.setH_edu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getH_edu_cess()));
							}
							
							if(eduCess==null)
							{
								vesselAssessmentDetailEBean.setEdu_cess("0");
							}
							else
							{
								vesselAssessmentDetailEBean.setEdu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getEdu_cess()));
							}
							
							if(dlevy==null)
							{
								vesselAssessmentDetailEBean.setDredging_levy("0");
							}
							else
							{
								vesselAssessmentDetailEBean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vesselAssessmentDetailEBean.getDredging_levy()));
							}
							
							if(basicAmt==null)
							{
								vesselAssessmentDetailEBean.setBasic_amt("0");
							}
							else
							{
								vesselAssessmentDetailEBean.setBasic_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(basicAmt));
							}
							
							
						    if(exemptionAmt==null)
							{
								vesselAssessmentDetailEBean.setExmp_amt("0");
							}
						    else
							{
						    	vesselAssessmentDetailEBean.setExmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(exemptionAmt));
							}
						    
						    if(levyAmt==null)
							{
								vesselAssessmentDetailEBean.setLevy_amt("0");
							}
						    else
							{
						    	vesselAssessmentDetailEBean.setLevy_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(levyAmt));
							}
						    
							 if(cancelAmt==null)
							{
								vesselAssessmentDetailEBean.setCancel_amt("0");
							}
							 else
								{
								 vesselAssessmentDetailEBean.setCancel_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(cancelAmt));
								} 
							 
							 if(billamt==null)
							{
								vesselAssessmentDetailEBean.setBill_amt("0");
							}
							 else
								{
								 vesselAssessmentDetailEBean.setBill_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(billamt));
								}
							 
							 if(paidAmt==null)
							{
								vesselAssessmentDetailEBean.setBill_paid_amt("0");
							}
							 else
								{
								  vesselAssessmentDetailEBean.setBill_paid_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(paidAmt));
								}
							 
						     if(dueAmt==null)
							{
								vesselAssessmentDetailEBean.setBill_due_amt("0");
							}
						     else
								{
						    	 vesselAssessmentDetailEBean.setBill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(dueAmt));
								}
					
			    	   }//end of all Assessment checking "enabled" else if 
						
			    detaillist.add(vesselAssessmentDetailEBean);		
				ArrayList<VesselAssessmentDetailLevyEBean> list = new ArrayList<VesselAssessmentDetailLevyEBean>();
			
				ArrayList LevyDODList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(vesselAssessmentDetailEBean.getVesselAssessmentDetailLevyEBean().toArray(), VesselAssessmentDetailLevyEBean.class.getName());
				for(int j=0;LevyDODList!=null && j<LevyDODList.size();j++)
				{
					
					VesselAssessmentDetailLevyEBean levyBean = (VesselAssessmentDetailLevyEBean)LevyDODList.get(j);
									
					String serviceReqId = vesselAssessmentDetailEBean.getServ_req_id();
					String ratecode=vesselAssessmentDetailEBean.getRate_cd();
					String levycd = levyBean.getLevy_cd();
					if(levycd==null)
					{
						levyBean.setLevy_detail("");
					}
					else{
							String levydetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(levycd, 2);
							levyBean.setLevy_detail(levydetail);
							
					}
					
					if(levyBean.getServ_req_id().equals(serviceReqId) && levyBean.getRate_cd().equals(ratecode))
					{
						//vesselAssessmentDetailEBean.setVesselAssessmentDetailLevyEBean(LevyDODList);
						
						
					     list.add(levyBean);
					     
				    }
				}// end of for VesselAssessmentDetailLevyEBean
				vesselAssessmentDetailEBean.setVesselAssessmentDetailLevyEBean(list);
			
			}// end of for vesselAssessmentDetailList
		}//end of if vesselAssessmentDetailList detail
       if (ret != null) {
			
			
			ControllerUtil.setShowPageGridData(request,"VesselAssessmentDetail_grid_id",detaillist,VesselAssessmentDetailEBean.class.getName());
			
		}
		ControllerUtil.multiEntryArrangeAll("VesselAssessmentDetail_grid_id", request, detaillist,actn);// M.E. ************************
		
		ArrayList<VesselAssessmentEBean> cargolist= (ArrayList<VesselAssessmentEBean>) objLocalRemote.forCargoList(bean.getCalinv_vcn());
		
		if (cargolist != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselAssessmentEBean.class.getName());
			
		}	
		ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
		
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		
		set=(String)request.getSession().getAttribute("RESHOW");
	       if(set.equals("_DISABLED"))
	           ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		  else if(set.equals("_ENABLED"))
			  ControllerUtil.setPageName(request, RE_EDIT_PAGE_NAME);
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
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
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((VesselAssessmentAction) actn).getBean();
		}
		
		VesselAssessmentEBean oldBean = (VesselAssessmentEBean) objLocalRemote.getByPK(bean.getBill_asst_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		/********************************
		 * MULTI ENTRY START
		 *********************************/
//				
//		@SuppressWarnings("rawtypes")
//		ArrayList vesselAssessmentDetailList = ControllerUtil.multiEntryCollectAll("VesselAssessmentDetail_grid_id",request);// M.E. ************************
//		bean.setVesselAssessmentDetailEBean(vesselAssessmentDetailList);
		
		
		
		ArrayList VesselAssessmentDetailList = ControllerUtil.multiEntryCollectAll("VesselAssessmentDetail_grid_id",request);// M.E. ************************
		if( VesselAssessmentDetailList.size()!=0)
		{
			for(int i=0; i<VesselAssessmentDetailList.size();i++)
			{
				VesselAssessmentDetailEBean vadBean =(VesselAssessmentDetailEBean)VesselAssessmentDetailList.get(i);
				if(vadBean.getPort_conv_flagDesc().equals("No"))
				{
					vadBean.setPort_conv_flag("N");
				}
				else if(vadBean.getPort_conv_flagDesc().equals("Yes"))
				{
					vadBean.setPort_conv_flag("Y");
				}
					if(vadBean.getServicekey().equals("vs.serviceType.tugHire")|| vadBean.getServicekey().equals("vs.serviceType.berthHire")||vadBean.getServicekey().equals("vs.serviceType.pilotage")||vadBean.getServicekey().equals("vs.serviceType.shifting")||vadBean.getServicekey().equals("vs.serviceType.portDues")||vadBean.getServicekey().equals("vs.serviceType.MiscBerthHire")||vadBean.getServicekey().equals("vs.serviceType.MiscPilotage"))
					{
						ArrayList LevyDODList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(vadBean.getVesselAssessmentDetailLevyEBean().toArray(), VesselAssessmentDetailLevyEBean.class.getName());
						for(int j=0;LevyDODList!=null && j<LevyDODList.size();j++)
						{
							VesselAssessmentDetailLevyEBean levyBean = (VesselAssessmentDetailLevyEBean)LevyDODList.get(j);
							String serviceReqId = vadBean.getServ_req_id();
												
							if(levyBean.getServ_req_id().equals(serviceReqId))
							{
								levyBean.setModified_by(bean.getModified_by());
								levyBean.setModified_on(bean.getModified_on());
								levyBean.setTerms_condt_cd(vadBean.getTerms_condt_cd());
								levyBean.setLevy_remarks(vadBean.getDtl_remarks());
								vadBean.setVesselAssessmentDetailLevyEBean(LevyDODList);
						    }
						}
					}		
			}
				
		}
			
	
		bean.setVesselAssessmentDetailEBean(VesselAssessmentDetailList);
	
		//---------------------------------------------------------------------------------
		
		
			
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			String set=(String)request.getSession().getAttribute("RESHOW");
		       if(set.equals("_DISABLED"))
		       {
		           ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		           ControllerUtil.setPageSuccessMessage(request,
							"Vessel Assessment Modified Successfully");
		       }
			  else if(set.equals("_ENABLED"))
			  {  
				  ControllerUtil.setPageName(request, RE_EDIT_PAGE_NAME);
				  ControllerUtil.setPageSuccessMessage(request,
							"Vessel Re-Assessment Modified Successfully");
			  } 
			
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
		String  set=(String)request.getSession().getAttribute("RESHOW");
			if(set.equals("_ENABLED"))
			{
				ControllerUtil.setPageName(request, SHOW_READD_PAGE_NAME);
				return reshow(request, response, actn);
			}		
			else if(set.equals("_DISABLED"))
			{
				ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			}
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselAssessmentDetailOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Vessel Assessment Detail Tab of Add Page.
	*
	********************************************************************/
	
	public String onOkClickForVesselAssessmentDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		
		String ret = onOkClickForVesselAssessmentDetails(request,response,actn);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		return ret;
		
	}	
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselAssessmentDetailOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Vessel Assessment Detail Tab Detail  Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForVesselAssessmentDetailOnReAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"readd");
		
		String ret = onOkClickForVesselAssessmentDetails(request,response,actn);
		ControllerUtil.setPageName(request, READD_PAGE_NAME);
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselAssessmentDetailOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Vessel Assessment Detail Tab Detail  Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForVesselAssessmentDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		
		String ret = onOkClickForVesselAssessmentDetails(request,response,actn);
		String set=(String)request.getSession().getAttribute("RESHOW");
	       if(set.equals("_DISABLED"))
	           ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		  else if(set.equals("_ENABLED"))
			  ControllerUtil.setPageName(request, RE_EDIT_PAGE_NAME);
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		return ret;
		
	}
	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselAssessmentDetails
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForVesselAssessmentDetailOnAddPage() and onOkClickForVesselAssessmentDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	private String onOkClickForVesselAssessmentDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		detailBean = ((VesselAssessmentAction) actn).getDetailBean();
		
		bean = ((VesselAssessmentAction) actn).getBean();
		ArrayList<VesselAssessmentEBean> cargolist= (ArrayList<VesselAssessmentEBean>) objLocalRemote.forCargoList(bean.getCalinv_vcn());
		if (cargolist != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselAssessmentEBean.class.getName());
			
		}	
	    ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
		
			String[] otherGridIds = null;
			String[] otherEBeans = null;
				
			ControllerUtil.multiEntryAddEdit(actn,detailBean,"VesselAssessmentDetail_grid_id",request,
					VesselAssessmentDetailEBean.class.getName(),"vesselAssessmentDetailLevyEBean",otherGridIds,otherEBeans);// M.E.
			
			((VesselAssessmentAction) actn).setDetailBean(null);
			ControllerUtil.setActiveTag(request, "0");
		
		
		
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForVesselAssessmentDetails
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	@SuppressWarnings("unchecked")
	public String onGridClickForVesselAssessmentDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "enable");
		ControllerUtil.multiEntryGet(actn, ((VesselAssessmentAction)actn).getDetailBean(), "VesselAssessmentDetail_grid_id", "bean", "detailBean", request);//SB:ME
		ControllerUtil.setActiveTag(request, "0");
		ArrayList<VesselAssessmentEBean> cargolist= (ArrayList<VesselAssessmentEBean>) objLocalRemote.forCargoList(bean.getCalinv_vcn());
		if (cargolist != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselAssessmentEBean.class.getName());
			
		}	
	    ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
	    
	    
		String strPKs = (String) request.getParameter("pk");
		if(strPKs.equals(","))
		{
			
			String set=(String)request.getSession().getAttribute("RESHOW");
		       if(set.equals("_DISABLED"))
		    	   ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			  else if(set.equals("_ENABLED"))
				  ControllerUtil.setPageName(request, READD_PAGE_NAME);
			
			
			return ControllerUtil.multiEntryGetForward(request);//M.E.
		}
		else{
			  
			  String set=(String)request.getSession().getAttribute("RESHOW");
		       if(set.equals("_DISABLED"))
		    	   ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			  else if(set.equals("_ENABLED"))
				  ControllerUtil.setPageName(request, RE_EDIT_PAGE_NAME);
		    }
		
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateVesselAssessmentDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "static-access", "unused" })
	public String populateVesselAssessmentDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
			{
		        
		        
		         
		      //   DecimalFormat decim = new DecimalFormat("#0.00");
		         Double total =0.00;
		         BigDecimal finalTotal=new BigDecimal(total);
		         BigDecimal totalAmt= new BigDecimal(total);
		         String billamt="";
		         String billDueAmt="";
		         String coldmove = "";
				 String berthtype ="";
				  
		         Object[] ob=null;
		
		            if (actn != null)
						{
							bean = ((VesselAssessmentAction) actn).getBean();
						}
						String param=bean.getVessel_no();//bean.getCalinv_vcn();
						
						
						
						String set=(String)request.getSession().getAttribute("RESHOW");
					       if(set.equals("_DISABLED"))
					       { 
					    	   ob=(Object[]) objLocalRemote.populateVesselAssessmentDtl(param);
					       }	   
						  else if(set.equals("_ENABLED"))
						  {	  
							  ob=(Object[]) objLocalRemote.populateVesselReAssessmentDtl(param);
						  }	  
					
					ArrayList<VesselAssessmentDetailStageEBean>vesselAssessmentDetailStagelist=(ArrayList<VesselAssessmentDetailStageEBean>) ob[0];
					ArrayList<VesselAssessmentDODLevyStageEBean>vesselAssessmentDODLevyStagelist=(ArrayList<VesselAssessmentDODLevyStageEBean>) ob[1];
					ArrayList<VesselAssessmentDODExemptionStageEBean>vesselAssessmentDODExempStagelist=(ArrayList<VesselAssessmentDODExemptionStageEBean>) ob[2];
					String exchangerate=(String)ob[3];
					
					ArrayList<String[]> exempCdList = new ArrayList<String[]>();
					
					ArrayList<VesselAssessmentDetailEBean> Detaillist = new ArrayList<VesselAssessmentDetailEBean>();
					ArrayList<VesselAssessmentDetailLevyEBean> DetailLevylist = new ArrayList<VesselAssessmentDetailLevyEBean>();
					ArrayList<VesselAssessmentDetailExemptionEBean> DetailExemplist = new ArrayList<VesselAssessmentDetailExemptionEBean>();
					
					
					if(vesselAssessmentDODExempStagelist!=null )
					{
						if(vesselAssessmentDODExempStagelist.size()!=0 )
						{
							for(int i=0;vesselAssessmentDODExempStagelist!=null && i< vesselAssessmentDODExempStagelist.size();i++)
							{
								VesselAssessmentDODExemptionStageEBean vadExempStageEBean =  (VesselAssessmentDODExemptionStageEBean)vesselAssessmentDODExempStagelist.get(i);
								VesselAssessmentDetailExemptionEBean vadExempEBean = new VesselAssessmentDetailExemptionEBean();
														
								vadExempEBean.setExem_rate_cd(vadExempStageEBean.getExem_rate_cd());
								vadExempEBean.setExmp_amt(vadExempStageEBean.getExmp_amt());
								vadExempEBean.setExmp_remarks(vadExempStageEBean.getExmp_remarks());
								vadExempEBean.setTerms_condt_cd(vadExempStageEBean.getTerms_condt_cd());
								vadExempEBean.setRate_cd(vadExempStageEBean.getRate_cd());
								vadExempEBean.setServ_req_amendment_no(vadExempStageEBean.getServ_req_amendment_no());
								vadExempEBean.setServ_req_id(vadExempStageEBean.getServ_req_id());
								String exempCd =vadExempStageEBean.getExem_rate_cd(); 
								String serviceReqId =vadExempStageEBean.getServ_req_id();
								String Param[]={exempCd,serviceReqId};
								exempCdList.add(Param);
								
								DetailExemplist.add(vadExempEBean);
							}
						}
					}
					
					request.getSession().setAttribute("EXEMPDODLIST", DetailExemplist);
					
					if(vesselAssessmentDODLevyStagelist!=null )
					{
						if(vesselAssessmentDODLevyStagelist.size()!=0 )
						{
							for(int i=0;vesselAssessmentDODLevyStagelist!=null && i< vesselAssessmentDODLevyStagelist.size();i++)
							{
								VesselAssessmentDODLevyStageEBean vadlevyStageEBean =  (VesselAssessmentDODLevyStageEBean)vesselAssessmentDODLevyStagelist.get(i);
								VesselAssessmentDetailLevyEBean vadlevyEBean = new VesselAssessmentDetailLevyEBean();
								
								if(vadlevyStageEBean.getLevy_amt()==null)
								{
									vadlevyEBean.setLevy_amt("0");
								}
								else
								{
								   vadlevyEBean.setLevy_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadlevyStageEBean.getLevy_amt()));
								}
								vadlevyEBean.setLevy_cd(vadlevyStageEBean.getLevy_cd());
								String Levycd = vadlevyStageEBean.getLevy_cd();
								if(Levycd==null)
								{
									vadlevyEBean.setLevy_detail("");
								}
								else{
										String levydetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(Levycd, 2);
										vadlevyEBean.setLevy_detail(levydetail);
										
								}
								
								vadlevyEBean.setRate_cd(vadlevyStageEBean.getRate_cd());
								vadlevyEBean.setServ_req_amendment_no(vadlevyStageEBean.getServ_req_amendment_no());
								vadlevyEBean.setServ_req_id(vadlevyStageEBean.getServ_req_id());
																
								DetailLevylist.add(vadlevyEBean);
							}
						}
					}
					
					request.getSession().setAttribute("DODLIST", DetailLevylist);
					
					if(set.equals("_DISABLED"))//Assessment
				       { 	
							if (vesselAssessmentDetailStagelist != null) 
							{
								for(int i=0;vesselAssessmentDetailStagelist!=null && i< vesselAssessmentDetailStagelist.size();i++)
									{
									   
									    VesselAssessmentDetailEBean detailbean = new VesselAssessmentDetailEBean();
									    VesselAssessmentDetailStageEBean vadEBean =  (VesselAssessmentDetailStageEBean)vesselAssessmentDetailStagelist.get(i);
									    
									  //===============================================================================================
									    detailbean.setSer_wise_ex_rate(vadEBean.getSer_wise_ex_rate()); // newly added 20 Aug 2013
									  // ================================================================================================
									  
									  //================================================================================================			
										String gross =vadEBean.getGross_amt();
										String penalty=vadEBean.getPenalty_amt();
										Double tol_gross=0.00;
										if(penalty==null || penalty.equals(""))
										{
											penalty="0";
											if(gross==null || gross.equals(""))
											{
												gross="0";
												tol_gross= Double.parseDouble(gross)+Double.parseDouble(penalty);
											}
											else{
												tol_gross= Double.parseDouble(gross)+Double.parseDouble(penalty);
											}
										}
										else{
											if(gross==null || gross.equals(""))
											{
												gross="0";
												tol_gross= Double.parseDouble(gross)+Double.parseDouble(penalty);
											}
											else{
												tol_gross= Double.parseDouble(gross)+Double.parseDouble(penalty);
											}
										}			
										
							 //================================================================================================	
									    
//									    if(vadEBean.getBill_amt()==null)
//									    {
//									    	billamt= "0";
//									    }
//									    else
//									    {
//									    	billamt =vadEBean.getBill_amt();
//									    }
										finalTotal = finalTotal.add(totalAmt.valueOf(tol_gross));
										
										Object[] param1 ={bean.getVessel_no(),vadEBean.getServ_req_id()};
										ArrayList<Object> resultSet=(ArrayList<Object>) objLocalRemote.getRelatedInfo(param1);
										if(resultSet.size()!=0)
										{
											Object[] rs = (Object[])resultSet.get(0);
											if(rs[0] ==null || rs[0].toString().trim().equals(""))
											{
												coldmove="N";
											}
											else
											{
												coldmove=rs[0].toString();
											}
											
											if(rs[1] ==null || rs[1].toString().trim().equals(""))
											{
												berthtype="";
											}
											else 
												if(rs[1].toString().trim().equals("G"))
													{
													   berthtype="General";
													}
												else 
													if(rs[1].toString().trim().equals("B"))
														{
														   berthtype="Ballast";
														}
													else 
														if(rs[1].toString().trim().equals("U"))
															{
															  berthtype="Unshipment/Reshipment";
															}
										
										}
										else // resultSet.size()==0
										{
											coldmove="N";
											berthtype="";
										}
										
										if(coldmove.equals("Y"))
										{
										  detailbean.setColdmoveflagDesc(coldmove);
										}
										else if(coldmove.equals("N"))
										{
											detailbean.setColdmoveflagDesc(coldmove);
										}
										detailbean.setBerthtype(berthtype);
										
										String exempCode ="";
										if(exempCdList.size() !=0)
										{
											for(int j=0;exempCdList!=null && j<exempCdList.size();j++)
											{
												String[] rs=exempCdList.get(j);
												String exempCd =null;
												String servRsReqId=null;
												if(rs[0]==null)
												{
													exempCd="";
												}
												else
												 exempCd = rs[0];
												
												if(rs[1]==null)
												{
													servRsReqId="";
												}else
												 servRsReqId=rs[1];
												
												String serviceReqId = vadEBean.getServ_req_id();
												if(servRsReqId.equals(serviceReqId))
												{
													exempCode=exempCd;
													 
											    }
											}
										}
											
										Object[] objct={vadEBean.getRate_cd(),exempCode};
										ArrayList<Object> dataSet = (ArrayList<Object>)objLocalRemote.ForExemptionQueryResultset(objct);
										if(dataSet.size()!=0)
										{
										  String exempDetail =dataSet.get(0).toString();
										  if(exempDetail==null)
											   exempDetail="";
										  else
											  detailbean.setExempdetail(exempDetail);
									    
										}
										else{
											   detailbean.setExempdetail("");
										    }
								
						//=============================================================================================================		
										if(vadEBean.getPenalty_amt()==null)
											detailbean.setPenalty_amt("0");
										else
										  detailbean.setPenalty_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getPenalty_amt()));	
							//==========================================================================================================			
										if(vadEBean.getBasic_amt()==null)
											detailbean.setBasic_amt("0");
										else
										detailbean.setBasic_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBasic_amt()));
						  //==========================================================================================================
										if(vadEBean.getBill_amt()==null)
											detailbean.setBill_amt("0");
										else
										detailbean.setBill_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBill_amt()));
						//==========================================================================================================
										if(vadEBean.getBill_due_amt()==null)
											detailbean.setBill_due_amt("0");
										else
										detailbean.setBill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBill_due_amt()));
						//==========================================================================================================
//										if(vadEBean.getGross_amt()==null)
//											detailbean.setGross_amt("0.00");
//										else
										detailbean.setGross_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(Double.toString(tol_gross)));
						 //==========================================================================================================
										if(vadEBean.getBill_paid_amt()==null)
											detailbean.setBill_paid_amt("0");
										else
										detailbean.setBill_paid_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBill_paid_amt()));
						//==========================================================================================================
										if(vadEBean.getCancel_amt()==null)
											detailbean.setCancel_amt("0");
										else
										detailbean.setCancel_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getCancel_amt()));
						//==========================================================================================================
										
										detailbean.setTrade_notice_exmp_amt("0");
						//==========================================================================================================		
										if(vadEBean.getDredging_levy()==null)
											detailbean.setDredging_levy("0");
										else
										detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getDredging_levy()));
						//==========================================================================================================	
										if(vadEBean.getEdu_cess()==null)
											detailbean.setEdu_cess("0");
										else
										detailbean.setEdu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getEdu_cess()));
						//==========================================================================================================	
										if(vadEBean.getExempcode()==null)
											detailbean.setExempcode(" ");
										else
										detailbean.setExempcode(exempCode);
										//detailbean.setExempdetail(exempdetail);
						//==========================================================================================================
										if(vadEBean.getHour_calc_st_dt_s()==null)
											detailbean.setHour_calc_st_dt_s(" ");
										else
										detailbean.setHour_calc_st_dt_s(vadEBean.getHour_calc_st_dt_s());
						//==========================================================================================================
										if(vadEBean.getHour_calc_end_dt_s()==null)
											detailbean.setHour_calc_end_dt_s(" ");
										else
										detailbean.setHour_calc_end_dt_s(vadEBean.getHour_calc_end_dt_s());
						//==========================================================================================================
										if(vadEBean.getHour()==null)
											detailbean.setHour(" ");
										else
										detailbean.setHour(vadEBean.getHour());
						//==========================================================================================================
										if(vadEBean.getBasic_amount()==null)
											detailbean.setBasic_amount("0");
										else
										detailbean.setBasic_amount(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBasic_amount()));
						//==========================================================================================================	
										if(vadEBean.getTanker_charge()==null)
											detailbean.setTanker_charge("0");
										else
										detailbean.setTanker_charge(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getTanker_charge()));
						//==========================================================================================================
										if(vadEBean.getCranage_charges()==null)
											detailbean.setCranage_charges("0");
										else
										detailbean.setCranage_charges(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getCranage_charges()));
						//==========================================================================================================	
										if(vadEBean.getAddl_charges()==null)
											detailbean.setAddl_charges("0");
										else
										detailbean.setAddl_charges(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getAddl_charges()));
						//==========================================================================================================	
										if(vadEBean.getExmp_amt()==null)
											detailbean.setExmp_amt("0");
										else
										detailbean.setExmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getExmp_amt()));
						//==========================================================================================================	
										if(vadEBean.getH_edu_cess()==null)
											detailbean.setH_edu_cess("0");
										else
										detailbean.setH_edu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getH_edu_cess()));
						//==========================================================================================================
										if(vadEBean.getLevy_amt()==null)
											detailbean.setLevy_amt("0");
										else
										detailbean.setLevy_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getLevy_amt()));
						//==========================================================================================================
										if(vadEBean.getNot_util_amt()==null)
											detailbean.setNot_util_amt("0");
										else
										detailbean.setNot_util_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getNot_util_amt()));
						//==========================================================================================================				
										detailbean.setPort_conv_flag(vadEBean.getPort_conv_flag());
						//==========================================================================================================				
									//	DecimalFormat decim1 = new DecimalFormat("#0.0000");
										if(vadEBean.getRate()==null)
											detailbean.setRate(" ");
										else
										detailbean.setRate(vadEBean.getRate());
						//==========================================================================================================				
										detailbean.setLoc_cd_to(vadEBean.getLoc_cd_to());
														
	
						//==========================================================================================================				
										detailbean.setRate_cd(vadEBean.getRate_cd());
										String ratecd = vadEBean.getRate_cd();
										if(ratecd==null)
										{
											detailbean.setRate_Details("");
										}
										else{
												String ratedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(ratecd, 1);
												detailbean.setRate_Details(ratedetail);
												
										}
						//==========================================================================================================
										if(vadEBean.getServ_req_amendment_no()==null)
											detailbean.setServ_req_amendment_no(" ");
										else
										detailbean.setServ_req_amendment_no(vadEBean.getServ_req_amendment_no());
						//==========================================================================================================
										if(vadEBean.getServ_req_id()==null)
											detailbean.setServ_req_id(" ");
										else
										detailbean.setServ_req_id(vadEBean.getServ_req_id());
						//==========================================================================================================
										if(vadEBean.getService_cd()==null)
											detailbean.setService_cd(" ");
										else
										detailbean.setService_cd(vadEBean.getService_cd());
						//==========================================================================================================	
										if(vadEBean.getGl_code()==null)
											detailbean.setGl_code(" ");
										else
										detailbean.setGl_code(vadEBean.getGl_code());
						//==========================================================================================================				
										String servicecd = vadEBean.getService_cd();
										if(servicecd==null)
										{
											   detailbean.setService_desc("");
										}
										else{
												String servicedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 3);
												detailbean.setService_desc(servicedetail);
												
										}
						//==========================================================================================================				
										 servicecd = vadEBean.getService_cd();
											if(servicecd==null)
											{
												detailbean.setServicekey("");
											}
											else{
													String servicekey = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 5);
													detailbean.setServicekey(servicekey);
													System.out.println("Service Code:--"+servicecd+"--servicekey :--"+servicekey+"--");
													
											}
											String servTax=vadEBean.getService_tax();
											if(servTax==null || servTax.trim().equals(" "))servTax="0";
											String hedu_Cess=vadEBean.getH_edu_cess();
											if(hedu_Cess==null || hedu_Cess.trim().equals(" "))hedu_Cess="0";
											String edu_Cess=vadEBean.getEdu_cess();
											if(edu_Cess==null || edu_Cess.trim().equals(" "))edu_Cess="0";
											Double totalServiceTax =Double.parseDouble(servTax)+Double.parseDouble(hedu_Cess)+Double.parseDouble(edu_Cess);
						//==========================================================================================================
											if(vadEBean.getService_tax()==null)
												detailbean.setService_tax("0");
											else
											detailbean.setService_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getService_tax()));
						//==========================================================================================================
											
											detailbean.setTot_service_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(Double.toString(totalServiceTax)));
						//==========================================================================================================		
										//detailbean.setService_tax(decim.format(Double.parseDouble(vadEBean.getService_tax())));
										if(vadEBean.getTds()==null)
											detailbean.setTds("0");
										else	
										detailbean.setTds(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getTds()));
						//==========================================================================================================	
										if(vadEBean.getDredging_levy()==null)
											detailbean.setDredging_levy("0");
										else
										detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getDredging_levy()));
						//==========================================================================================================
										if(vadEBean.getOusting_prio_chrg()==null)
											detailbean.setOusting_prio_chrg("0");
										else
										detailbean.setOusting_prio_chrg(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getOusting_prio_chrg()));
						//==========================================================================================================
										if(vadEBean.getBerth_hire_hour()==null)
											detailbean.setBerth_hire_hour(" ");
										else
										detailbean.setBerth_hire_hour(vadEBean.getBerth_hire_hour());
						//==========================================================================================================	
										if(vadEBean.getPort_dues_trip()==null)
											detailbean.setPort_dues_trip(" ");
										else
										detailbean.setPort_dues_trip(vadEBean.getPort_dues_trip());
						//==========================================================================================================	
										detailbean.setDtl_remarks(vadEBean.getDtl_remarks());
										//===============================================================================================
										Detaillist.add(detailbean);
									}
							}	
				       }
					else if(set.equals("_ENABLED"))//Re-Assessment
					{
							if (vesselAssessmentDetailStagelist != null) 
							{
								for(int i=0;vesselAssessmentDetailStagelist!=null && i< vesselAssessmentDetailStagelist.size();i++)
									{
									    VesselAssessmentDetailEBean detailbean = new VesselAssessmentDetailEBean();
									    VesselAssessmentDetailStageEBean vadEBean =  (VesselAssessmentDetailStageEBean)vesselAssessmentDetailStagelist.get(i);
									    if(vadEBean.getBill_due_amt()==null)
									    {
									    	billDueAmt= "0";
									    }
									    else
									    {
									    	billDueAmt =vadEBean.getBill_due_amt();
									    }
										finalTotal = finalTotal.add(totalAmt.valueOf(Double.parseDouble(billDueAmt)));
																				
										Object[] param1 ={bean.getVessel_no(),vadEBean.getServ_req_id()};
										ArrayList<Object> resultSet=(ArrayList<Object>) objLocalRemote.getRelatedInfo(param1);
										if(resultSet.size()!=0)
										{
											Object[] rs = (Object[])resultSet.get(0);
											if(rs[0] ==null || rs[0].toString().trim().equals(""))
											{
												coldmove="N";
											}
											else
											{
												coldmove=rs[0].toString();
											}
											if(coldmove.equals("Y"))
											{
											  detailbean.setColdmoveflagDesc(coldmove);
											}
											else if(coldmove.equals("N"))
											{
												detailbean.setColdmoveflagDesc(coldmove);
											}
											
											if(rs[1] ==null || rs[1].toString().trim().equals(""))
											{
												berthtype="";
											}
											else 
												if(rs[1].toString().trim().equals("G"))
													{
													   berthtype="General";
													}
												else 
													if(rs[1].toString().trim().equals("B"))
														{
														   berthtype="Ballast";
														}
													else 
														if(rs[1].toString().trim().equals("U"))
															{
															  berthtype="Unshipment/Reshipment";
															}
										
										}
										
										detailbean.setBerthtype(berthtype);
																				
										String exempCode ="";
										if(exempCdList.size() !=0)
										{
											for(int j=0;exempCdList!=null && j<exempCdList.size();j++)
											{
												String[] rs=exempCdList.get(j);
												String exempCd =null;
												String servRsReqId=null;
												if(rs[0]==null)
												{
													exempCd="";
												}
												else
												 exempCd = rs[0];
												
												if(rs[1]==null)
												{
													servRsReqId="";
												}else
												 servRsReqId=rs[1];
												
												String serviceReqId = vadEBean.getServ_req_id();
												if(servRsReqId.equals(serviceReqId))
												{
													exempCode=exempCd;
													 
											    }
											}
										}
											
										Object[] objct={vadEBean.getRate_cd(),exempCode};
										ArrayList<Object> dataSet = (ArrayList<Object>)objLocalRemote.ForExemptionQueryResultset(objct);
										if(dataSet.size()!=0)
										{
										  String exempDetail =dataSet.get(0).toString();
										  if(exempDetail==null)
											   exempDetail="";
										  else
											  detailbean.setExempdetail(exempDetail);
									    
										}
										else{
											   detailbean.setExempdetail("");
										    }
										
										detailbean.setBasic_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBasic_amt()));
										detailbean.setBill_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBill_amt()));
										detailbean.setBill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBill_due_amt()));
										detailbean.setGross_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getGross_amt()));
										detailbean.setBill_paid_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBill_paid_amt()));
										detailbean.setCancel_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getCancel_amt()));
										detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getDredging_levy()));
										detailbean.setEdu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getEdu_cess()));
										detailbean.setExempcode(vadEBean.getExempcode());
										detailbean.setTrade_notice_exmp_amt("0");
										detailbean.setExempcode(exempCode);
										//detailbean.setExempdetail(exempdetail);
										detailbean.setExmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getExmp_amt()));
										detailbean.setH_edu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getH_edu_cess()));
										detailbean.setLevy_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getLevy_amt()));
										detailbean.setNot_util_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getNot_util_amt()));
										detailbean.setPort_conv_flag(vadEBean.getPort_conv_flag());
										//	DecimalFormat decim1 = new DecimalFormat("#0.0000");
										detailbean.setRate(vadEBean.getRate());
										detailbean.setLoc_cd_to(vadEBean.getLoc_cd_to());
																			
//										String rate = (String)objLocalRemote.getRate(vadEBean.getRate_cd(), bean.getVoyagestatus(),vadEBean.getServ_req_id(),vadEBean.getServ_req_amendment_no());
//										DecimalFormat decim1 = new DecimalFormat("#0.0000");
//										if(rate==null || rate.trim().equals(""))
//										{
//											detailbean.setRate("0.0000");
//										}
//										else
//											detailbean.setRate(decim1.format(Double.parseDouble(rate)));
										
										detailbean.setRate_cd(vadEBean.getRate_cd());
										String ratecd = vadEBean.getRate_cd();
										if(ratecd==null)
										{
											detailbean.setRate_Details("");
										}
										else{
												String ratedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(ratecd, 1);
												detailbean.setRate_Details(ratedetail);
												
										}
										detailbean.setServ_req_amendment_no(vadEBean.getServ_req_amendment_no());
										detailbean.setServ_req_id(vadEBean.getServ_req_id());
										detailbean.setService_cd(vadEBean.getService_cd());
										String servicecd = vadEBean.getService_cd();
										detailbean.setGl_code(vadEBean.getGl_code());
										if(servicecd==null)
										{
											   detailbean.setService_desc("");
										}
										else{
												String servicedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 3);
												detailbean.setService_desc(servicedetail);
												
										}
										 servicecd = vadEBean.getService_cd();
											if(servicecd==null)
											{
												detailbean.setServicekey("");
											}
											else{
													String servicekey = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 5);
													detailbean.setServicekey(servicekey);
													
											}
										detailbean.setService_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getService_tax()));
										detailbean.setTds(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getTds()));
										detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getDredging_levy()));
										detailbean.setOusting_prio_chrg(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getOusting_prio_chrg()));
																									
										Detaillist.add(detailbean);
									}
							}	
						
					}
					
					
					bean.setTotal_bill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(finalTotal.toString()));
					String param2= bean.getVessel_no();
					
					Object[] ret=(Object[]) objLocalRemote.getHeadervalue(param2);
					
					bean.setAnchoragedate(ret[0].toString());
					bean.setBerthintype(ret[1].toString());
					bean.setConversiontype(ret[2].toString());
					bean.setLocation(ret[3].toString());
					bean.setExemptioncode(ret[4].toString());
					String rate=ret[5].toString();
					if(rate.trim().equals(""))
					{ bean.setExchangerate("0");
					//  bean.setExchange_sl_no("0.00");
					}
					else
					{
						bean.setExchangerate(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(rate));
					//	bean.setExchange_sl_no(decim.format(Double.parseDouble(rate)));
					}
					bean.setBerthCode(ret[6].toString());
					bean.setExchange_sl_no(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(exchangerate));
					
					Object[] retn=(Object[]) objLocalRemote.covertedAgentDatePrevAnchDtStatus(param2,"add");
					for(int i=0;i<retn.length;i++ )
					{
						if(retn[i]==null)
							retn[i]= "";
					}
					
					bean.setVoyagestatus(retn[0].toString());
					bean.setVoyageConvDt(retn[1].toString());
					bean.setPrev_party_cd(retn[2].toString());
					bean.setPrevAgent(retn[3].toString());
					bean.setConvt_party_cd(retn[4].toString());
					bean.setConvertAgent(retn[5].toString());
					if(retn[5].toString().equals("") )
					{
						bean.setParty_cd(retn[2].toString());
						bean.setAgent(retn[3].toString());
					}
					else
					{
						bean.setParty_cd(retn[4].toString());
						bean.setAgent(retn[5].toString());
				    }
					bean.setAgentConvDt(retn[6].toString());
					bean.setPrev_anchorage_dt_s(retn[7].toString());
					bean.setTripNo(retn[8].toString());
					
					ArrayList<VesselAssessmentEBean> cargolist= (ArrayList<VesselAssessmentEBean>) objLocalRemote.forCargoList(bean.getCalinv_vcn());
					
					if (vesselAssessmentDetailStagelist != null) 
					{
						
						ControllerUtil.setShowPageGridData(request,"VesselAssessmentDetail_grid_id",Detaillist,VesselAssessmentDetailEBean.class.getName());
											
					}	
					ControllerUtil.multiEntryArrangeAll("VesselAssessmentDetail_grid_id", request, Detaillist,actn);// M.E. ************************
					if (cargolist != null) 
					{
						
						ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselAssessmentEBean.class.getName());
						
					}	
					ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
					
				
				       if(set.equals("_DISABLED"))
				       {
				    	   ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				    	   ((VesselAssessmentAction) actn).setDetailBean(null);
				    	   return "add";
				       }
					  else if(set.equals("_ENABLED"))
					  {
						  ControllerUtil.setPageName(request, READD_PAGE_NAME);
						  ((VesselAssessmentAction) actn).setDetailBean(null);
						  return "readd";
					  }
					return null;
			}
	
	
	/*********************************************************************
	*
	* Method Name:			populateTradeNoticeExemptionAmountCalc
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String populateTradeNoticeExemptionAmountCalc(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
			{
		                  
		                 if (actn != null)
							{
								detailBean = ((VesselAssessmentAction) actn).getDetailBean();
								bean =((VesselAssessmentAction) actn).getBean();
							}
		                 
			                 
			         		 ArrayList detailList = ControllerUtil.multiEntryCollectAll("VesselAssessmentDetail_grid_id",request);// M.E. ************************
		                 
		                     String set=(String)request.getSession().getAttribute("RESHOW");
		                  //   DecimalFormat decim = new DecimalFormat("#0.00");
			                 String service_tax="0";
			                 String edu_cess="0";
			                 String hedu_cess="0";
			                 String tds="0";
			                 String exempAmt="0";
			                 String total_amt="0";
		                 
							String param[]={detailBean.getBill_amt(),detailBean.getExmpRate()};
							ArrayList<Object> resultSet=(ArrayList<Object>) objLocalRemote.populateTradeNoticeExemptionAmountCalc(param);
						   	
							if(resultSet.size()!=0)
							{
								Object[] rs = (Object[]) resultSet.get(0);
								if(rs[0]==null || rs[0].toString().trim().equals(""))
								{
									service_tax="0";
								}else
								    service_tax= rs[0].toString();
								
								if(rs[1]==null || rs[1].toString().trim().equals(""))
								{
									edu_cess="0";
								}else
								    edu_cess=rs[1].toString();
								
								if(rs[2]==null || rs[2].toString().trim().equals(""))
								{
									hedu_cess="0";
								}else
								    hedu_cess=rs[2].toString();
								
								if(rs[3]==null || rs[3].toString().trim().equals("") )
								{
									tds="0";
								}else
								    tds=rs[3].toString();
								
								if(rs[4]==null || rs[4].toString().trim().equals(""))
								{
									exempAmt="0";
								}else
									exempAmt=rs[4].toString();
								
								if(rs[5]==null || rs[5].toString().trim().equals(""))
								{
									total_amt="0";
								}else
								    total_amt=rs[5].toString();
							}
							detailBean.setService_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(service_tax));
							detailBean.setEdu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(edu_cess));
							detailBean.setH_edu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(hedu_cess));
							detailBean.setTds(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(tds));
							detailBean.setTrade_notice_exmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(exempAmt));
							
							 if(set.equals("_DISABLED"))
						       {
								 detailBean.setGross_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(total_amt));
						       }
							  else if(set.equals("_ENABLED"))
							  {
								  detailBean.setBill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(total_amt));
							  }
													
							((VesselAssessmentAction) actn).setBean(bean);
							((VesselAssessmentAction) actn).setDetailBean(detailBean);
							 if (bean != null) {
									
									
									ControllerUtil.setShowPageGridData(request,"VesselAssessmentDetail_grid_id",detailList,VesselAssessmentDetailEBean.class.getName());
									
								}
							 ControllerUtil.setActiveTag(request, "0");
		
							 if(set.equals("_DISABLED"))
						       {
						    	   ControllerUtil.setPageName(request, ADD_PAGE_NAME);
						    	   return "add";
						       }
							  else if(set.equals("_ENABLED"))
							  {
								  ControllerUtil.setPageName(request, READD_PAGE_NAME);
								  return "readd";
							  }
							 return null;	 
			}
	
//	/*********************************************************************
//	*
//	* Method Name:			populateVesselAssessmentDtl
//	* Date of Creation:		23-AUG-2011
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
//	* Outputs:				java.lang.String
//	* Purpose:				When data Selected from Grid on Page.
//	*
//	********************************************************************/
//	@SuppressWarnings({ "unchecked", "static-access" })
//	public String populateVesselAssessmentDtl(HttpServletRequest request,
//			HttpServletResponse response, Object actn) throws Exception 
//			{
//		        
//		        
//		         
//		         DecimalFormat decim = new DecimalFormat("#0.00");
//		         Double total =0.00;
//		         BigDecimal finalTotal=new BigDecimal(total);
//		         BigDecimal totalAmt= new BigDecimal(total);
//		         Object[] ob=null;
//		
//		            if (actn != null)
//						{
//							bean = ((VesselAssessmentAction) actn).getBean();
//						}
//						String param=bean.getCalinv_vcn();
//						
//						
//						
//						String set=(String)request.getSession().getAttribute("RESHOW");
//					       if(set.equals("_DISABLED"))
//					       { 
//					    	   ob=(Object[]) objLocalRemote.populateVesselAssessmentDtl(param);
//					       }	   
//						  else if(set.equals("_ENABLED"))
//						  {	  
//							  ob=(Object[]) objLocalRemote.populateVesselReAssessmentDtl(param);
//						  }	  
//					
//					ArrayList<Object>vesselAssessmentDetaillist=(ArrayList<Object>) ob[0];
//					ArrayList<Object>vesselAssessmentDetailLevylist=(ArrayList<Object>) ob[1];
//					
//					if (vesselAssessmentDetaillist != null) 
//					{
//						
//						ControllerUtil.setShowPageGridData(request,"VesselAssessmentDetail_grid_id",vesselAssessmentDetaillist,VesselAssessmentDetailEBean.class.getName());
//											
//					}	
//					ControllerUtil.multiEntryArrangeAll("VesselAssessmentDetail_grid_id", request, vesselAssessmentDetaillist,actn);// M.E. ************************
//				    
//		      					
//					request.getSession().setAttribute("DODLIST", vesselAssessmentDetailLevylist);
//					
//					if(set.equals("_DISABLED"))
//				       { 	
//							if (vesselAssessmentDetaillist != null) 
//							{
//								for(int i=0;vesselAssessmentDetaillist!=null && i< vesselAssessmentDetaillist.size();i++)
//									{
//										VesselAssessmentDetailEBean vadEBean =  (VesselAssessmentDetailEBean)vesselAssessmentDetaillist.get(i);
//										finalTotal = finalTotal.add(totalAmt.valueOf(Double.parseDouble(vadEBean.getBill_amt())));
//										
//									}
//							}	
//				       }
//					else if(set.equals("_ENABLED"))
//					{
//							if (vesselAssessmentDetaillist != null) 
//							{
//								for(int i=0;vesselAssessmentDetaillist!=null && i< vesselAssessmentDetaillist.size();i++)
//									{
//										VesselAssessmentDetailEBean vadEBean =  (VesselAssessmentDetailEBean)vesselAssessmentDetaillist.get(i);
//										finalTotal = finalTotal.add(totalAmt.valueOf(Double.parseDouble(vadEBean.getBill_due_amt())));
//										
//									}
//							}	
//						
//					}
//					bean.setTotal_bill_due_amt(decim.format(finalTotal));
//					String param2= bean.getVessel_no();
//					
//					Object[] ret=(Object[]) objLocalRemote.getHeadervalue(param2);
//					
//					bean.setAnchoragedate(ret[0].toString());
//					bean.setBerthintype(ret[1].toString());
//					bean.setConversiontype(ret[2].toString());
//					bean.setLocation(ret[3].toString());
//					bean.setExemptioncode(ret[4].toString());
//					String rate=ret[5].toString();
//					if(rate.trim().equals(""))
//					bean.setExchangerate("0.00");	
//					else	
//					bean.setExchangerate(decim.format(Double.parseDouble(rate)));
//					
//					ArrayList<Object> cargolist= (ArrayList<Object>) objLocalRemote.forCargoList(param);
//					
//					
//					if (cargolist != null) 
//					{
//						
//						ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,BermanCargoTypeViewEBean.class.getName());
//						
//					}	
//					ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
//					
//				
//				       if(set.equals("_DISABLED"))
//				       {
//				    	   ControllerUtil.setPageName(request, ADD_PAGE_NAME);
//				    	   return "add";
//				       }
//					  else if(set.equals("_ENABLED"))
//					  {
//						  ControllerUtil.setPageName(request, READD_PAGE_NAME);
//						  return "readd";
//					  }
//					return null;
//			}
	
	
	
				//////////////////////////////////////////////////////////////////////////////////////////////////////
				//VesselAssessmentDetail DOD DETAIL ENTRY START
				//////////////////////////////////////////////////////////////////////////////////////////////////////
	
				/*********************************************************************
				*
				* Method Name:			openDofD
				* Date of Creation:		04-MAY-2012
				* Author Name:			Data Core India Pvt. Ltd.
				* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
				* Outputs:				java.lang.String
				* Purpose:				child settings from parent link 
				*
				********************************************************************/
				public void openDofD(HttpServletRequest request,
			            HttpServletResponse response, Object actn) throws Exception
			    {  
			       
			        Object headerBean = ((VesselAssessmentAction) actn).getBean();
			        request.getSession().setAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN", headerBean);
			        String lpk = request.getParameter("lpk");
			        String pk = request.getParameter("pk");
			        response.sendRedirect("VesselAssessmentDetailLevyAction?task=openDofD&lpk="+lpk+"&pk="+pk+"");
			    }
	
	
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
				
				@SuppressWarnings({ "rawtypes", "unchecked" })
				public String done(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
					
				
				Object ob=ControllerUtil.multiEntryGatherDofD("VesselAssessmentDetail_grid_id",request);
				
				Object[] obArr=(Object[])ob;
				ArrayList VesselAssessmentDetailList=(ArrayList)obArr[1];
				VesselAssessmentEBean  vesselAssessmentEBean = (VesselAssessmentEBean)obArr[0];
				
				vesselAssessmentEBean.setVesselAssessmentDetailEBean(VesselAssessmentDetailList);
				
			    ((VesselAssessmentAction)actn).setBean(vesselAssessmentEBean);
				
				ControllerUtil.multiEntryArrangeAll("VesselAssessmentDetail_grid_id", request, VesselAssessmentDetailList,actn);
				ControllerUtil.setShowPageGridData(request,"VesselAssessmentDetail_grid_id",VesselAssessmentDetailList,VesselAssessmentDetailEBean.class.getName());
				
				String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
				if(forwdName!=null && forwdName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				else if(forwdName!=null && forwdName.equals("readd"))
				ControllerUtil.setPageName(request, READD_PAGE_NAME);
				else if(forwdName!=null && forwdName.equals("edit"))
				{
					String set=(String)request.getSession().getAttribute("RESHOW");
				       if(set.equals("_DISABLED"))
				           ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
					  else if(set.equals("_ENABLED"))
						  ControllerUtil.setPageName(request, RE_EDIT_PAGE_NAME);
				}
				
				String gridIds[]=null;
				String ebeanClassName[]=null;
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				ControllerUtil.setActiveTag(request, "0");
				return forwdName;//M.E.
				}
				
				//////////////////////////////////////////////////////////////////////////////////////////////////////
				//CONTAINER DOD DETAIL ENTRY END
				//////////////////////////////////////////////////////////////////////////////////////////////////////

			
				
				
				/*********************************************************************
				*
				* Method Name:			openDofDParent
				* Date of Creation:		04-MAY-2012
				* Author Name:			Data Core India Pvt. Ltd.
				* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
				* Outputs:				java.lang.String
				* Purpose:				Parent settings after coming from child link
				*
				********************************************************************/
				
				
				@SuppressWarnings({ "unchecked", "rawtypes" })
				public String openDofDParent(HttpServletRequest request,
				HttpServletResponse response, Object actn) throws Exception {
									
					String ret=done( request,response, actn);
					ArrayList al = new ArrayList();
					al.add("Port Convienece Flag is active");
					al.add("So,there is no Levy Assesment Detail break up");
					ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
					return ret;
					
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
		Object param =request.getParameter("param");
		if(param==null)
		{
			param=request.getSession().getAttribute("_PARAM").toString();
		}
		if(param.toString().equals("all"))
		 ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		else if(param.toString().equals("tugHire"))
		 ControllerUtil.setPageName(request, TUGHIRE_SHOW_PAGE_NAME); 
		
		request.getSession().setAttribute("_PARAM",param);
		
		request.getSession().setAttribute("RESHOW", "_DISABLED");
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			reshow
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records for Re - Assessment show
	*
	********************************************************************/
	

	public String reshow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_READD_PAGE_NAME);
		request.getSession().setAttribute("RESHOW", "_ENABLED");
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
	
		
		String filterparam =null; 
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselTypeNm= request.getParameter("vessel_name_rs");
		String agent=request.getParameter("agent_rs");
		String bill_asst_no =request.getParameter("bill_asst_no_rs");
		String bill_asst_dt_s= request.getParameter("bill_asst_dt_s_rs");
		String billing_mode_flag_desc= request.getParameter("billing_mode_flag_desc_rs");
		String total_bill_due_amt= request.getParameter("total_bill_due_amt_rs");
		String Assessflag="A";	
		String Reassessflag="R";
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String set=(String)request.getSession().getAttribute("RESHOW");
		if(set.equals("_ENABLED"))	
		{
		String[] obArry = {
				vesselNo,
				vesselTypeNm,
				agent,
				bill_asst_no,
				bill_asst_dt_s,
				billing_mode_flag_desc,
				total_bill_due_amt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),
				Reassessflag
				  };
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselAssessmentEBean.class.getName());
		}
	
		}
		else if(set.equals("_DISABLED"))
		{
			filterparam = request.getSession().getAttribute("_PARAM").toString();
			String[] obArry = {
					vesselNo,
					vesselTypeNm,
					agent,
					bill_asst_no,
					bill_asst_dt_s,
					billing_mode_flag_desc,
					total_bill_due_amt,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID(),
					Assessflag,
					filterparam
					  };
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,VesselAssessmentEBean.class.getName());
			}
		}
		

		
		 set=(String)request.getSession().getAttribute("RESHOW");
		if(set.equals("_ENABLED"))
			ControllerUtil.setPageName(request, SHOW_READD_PAGE_NAME);
		else if(set.equals("_DISABLED"))
		{
			if(filterparam.equals("tugHire")){
				 ControllerUtil.setPageName(request, TUGHIRE_SHOW_PAGE_NAME);
			}else if(filterparam.equals("all"))
			 ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		}
		return "show"; // Forward name
	}
	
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
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
		String param=null;
		Object[] prm ={param,zoneFiltr};
		String  set=(String)request.getSession().getAttribute("RESHOW");
		if(set.equals("_ENABLED"))
			param="_ENABLED";	
		else if(set.equals("_DISABLED"))
			param="_DISABLED";   
		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVesselNumber(prm);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselAssessmentEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookUpTradeNoticeExemptionAmount
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String lookUpTradeNoticeExemptionAmount(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String param=null;
		ArrayList ret = (ArrayList) objLocalRemote.lookUpTradeNoticeExemptionAmount(param);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselAssessmentDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookUpTermAndCondition
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("rawtypes")
	public String lookUpTermAndCondition(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpTermAndCondition("header");
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselAssessmentEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	
	
	/*********************************************************************
	*
	* Method Name:			lookUpTermAndConditionDetail
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	

	@SuppressWarnings("rawtypes")
	public String lookUpTermAndConditionDetail(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpTermAndCondition("detail");
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselAssessmentDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	
		
	public VesselAssessmentEBean getBean() {
		return bean;
	}

	public void setBean(VesselAssessmentEBean bean) {
		this.bean = bean;
	}
	
	public VesselAssessmentDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(VesselAssessmentDetailEBean detailBean) {
		this.detailBean = detailBean;
	}
	
	public ArrayList<CntCombo> getBillingmodeflaglist() {
		return billingmodeflaglist;
	}

	public void setBillingmodeflaglist(ArrayList<CntCombo> billingmodeflaglist) {
		this.billingmodeflaglist = billingmodeflaglist;
	}
	
	public ArrayList<CntCombo> getVoyagestatusList() {
		return voyagestatusList;
	}

	public void setVoyagestatusList(ArrayList<CntCombo> voyagestatusList) {
		this.voyagestatusList = voyagestatusList;
	}

	public ArrayList<CntCombo> getBerthintypeList() {
		return berthintypeList;
	}

	public void setBerthintypeList(ArrayList<CntCombo> berthintypeList) {
		this.berthintypeList = berthintypeList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateVesselAssessmentDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "static-access", "unused" })
   public String populateVesselAssessmentDtlFrmServicePlan(HttpServletRequest request,
			HttpServletResponse response,Object actn) throws Exception 
			{
		        
		    String vesselNo = request.getParameter("vesselNo");
		    String vcn = request.getParameter("vcn");
		    String ref_vessel_agentcode = request.getParameter("agent_cd");//IMPLEMENTATION OF REFERENCE VESSEL		         
		        // DecimalFormat decim = new DecimalFormat("#0.00");
		         Double total =0.00;
		         BigDecimal finalTotal=new BigDecimal(total);
		         BigDecimal totalAmt= new BigDecimal(total);
		         String billamt="";
		//         String billDueAmt="";
		         String coldmove = "";
				 String berthtype ="";
				  
		         Object[] ob=null;
		         VesselAssessmentEBean vaBean = new VesselAssessmentEBean();  
		         VesselAssessmentDetailEBean vadBean = new VesselAssessmentDetailEBean(); 
					
					//	String param=bean.getVessel_no();//bean.getCalinv_vcn();
		         
		         String grt=(String)objLocalRemote.getGRT(vesselNo,1);
		         vaBean.setGrt_mt(grt);
		         String reducedGrt=(String)objLocalRemote.getGRT(vesselNo,2);
		         vaBean.setReduced_grt_mt(reducedGrt);
						
		         ArrayList<Object> list = (ArrayList<Object>)objLocalRemote.getVesselNameAndMTMVFlagAgent(vesselNo);
	                for(int i=0;list!=null && i<list.size();i++)
	                {
	                	Object[] obj =(Object[])list.get(i);
	                	if(obj==null)
	                	{
	                		vaBean.setVessel_name("");
	                		vaBean.setAgent("");
	                		vaBean.setMv_mt_flag("");
	                		vaBean.setVesseltype("");
	                	//	vaBean.setGrt("");
	                		vaBean.setNrt("");
	                		vaBean.setLoa("");
	                		vaBean.setVoyagestatus("");
	                	}
	                	else
	                	{
	                		vaBean.setVessel_name(obj[0].toString());
	                		vaBean.setMv_mt_flag(obj[1].toString());
	                		vaBean.setAgent(obj[2].toString());
	                		vaBean.setVesseltype(obj[3].toString());
	                	//	vaBean.setGrt(obj[4].toString());
	                		vaBean.setNrt(obj[4].toString());
	                		vaBean.setLoa(obj[5].toString());
	                		vaBean.setVoyagestatus(obj[6].toString());
	                		vaBean.setVessel_no(vesselNo);
	                		vaBean.setCalinv_vcn(vcn);
	                		
	                	}
	                	
	                }
		 			
	                String party_cd=request.getParameter("party_cd");
	                String service_cd=request.getParameter("service_cd");
	                if(service_cd.equals("ST/8")  )
	                {
	                	Object param2[]={vesselNo,party_cd,service_cd};
	                	vaBean.setParty_cd(party_cd);
	                	 Object retnn1=(Object) objLocalRemote.getAgent(party_cd); 
			                if(retnn1==null)
			                	vaBean.setAgent(" ");
			                else
			                	vaBean.setAgent(retnn1.toString());
	                	vadBean.setServiceflag("tugHire");
	                	((VesselAssessmentAction) actn).setDetailBean(vadBean);
	                	ob=(Object[]) objLocalRemote.populateVesselAssessmentDtl(param2);
	                	
	                }else if(service_cd.equals("ST/9"))
	                {
	                	 Object param3[]={vesselNo,party_cd,service_cd};
	                	 vaBean.setParty_cd(party_cd);
	                	 Object retnn1=(Object) objLocalRemote.getAgent(party_cd); 
			                if(retnn1==null)
			                	vaBean.setAgent(" ");
			                else
			                	vaBean.setAgent(retnn1.toString());
	                	 vadBean.setServiceflag("waterSupply");
	                	((VesselAssessmentAction) actn).setDetailBean(vadBean);
	                	ob=(Object[]) objLocalRemote.populateVesselAssessmentDtl(param3);
	                }else
	                {
			                  //############################################################################################################################//
				    	        //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // STARTS 	
				    	      //############################################################################################################################//	
									                if(ref_vessel_agentcode.equals(""))
									                {
									                  vaBean.setParty_cd(party_cd);
									                  Object retnn1=(Object) objLocalRemote.getAgent(party_cd); 
										                if(retnn1==null)
										                	vaBean.setAgent(" ");
										                else
										                	vaBean.setAgent(retnn1.toString());
										                Object param[]={vesselNo,party_cd,""};
										                ob=(Object[]) objLocalRemote.populateVesselAssessmentDtl(param);
									                }
									                else
									                {
									                	vaBean.setParty_cd(ref_vessel_agentcode);
									                	vaBean.setRef_vssl_party_cd(party_cd);
									                	 Object retnn1=(Object) objLocalRemote.getAgent(ref_vessel_agentcode); 
									 	                if(retnn1==null)
									 	                	vaBean.setAgent(" ");
									 	                else
									 	                	vaBean.setAgent(retnn1.toString());
									 	               Object param[]={vesselNo,party_cd,""};
									 	               ob=(Object[]) objLocalRemote.populateVesselAssessmentDtl(param);
									                }
				              //#############################################################################################################################//
				    		    //IMPLEMENTATION OF REFERENCE VESSEL// Subhajit Basak // ENDS	
				              //#############################################################################################################################//	 
	                	
	                }     	   
						
					
					ArrayList<VesselAssessmentDetailStageEBean>vesselAssessmentDetailStagelist=(ArrayList<VesselAssessmentDetailStageEBean>) ob[0];
					ArrayList<VesselAssessmentDODLevyStageEBean>vesselAssessmentDODLevyStagelist=(ArrayList<VesselAssessmentDODLevyStageEBean>) ob[1];
					ArrayList<VesselAssessmentDODExemptionStageEBean>vesselAssessmentDODExempStagelist=(ArrayList<VesselAssessmentDODExemptionStageEBean>) ob[2];
					String exchangerate=(String)ob[3];
					ArrayList<String[]> exempCdList = new ArrayList<String[]>();
					
					ArrayList<VesselAssessmentDetailEBean> Detaillist = new ArrayList<VesselAssessmentDetailEBean>();
					ArrayList<VesselAssessmentDetailLevyEBean> DetailLevylist = new ArrayList<VesselAssessmentDetailLevyEBean>();
					ArrayList<VesselAssessmentDetailExemptionEBean> DetailExemplist = new ArrayList<VesselAssessmentDetailExemptionEBean>();
					
					
					if(vesselAssessmentDODExempStagelist!=null )
					{
						if(vesselAssessmentDODExempStagelist.size()!=0 )
						{
							for(int i=0;vesselAssessmentDODExempStagelist!=null && i< vesselAssessmentDODExempStagelist.size();i++)
							{
								VesselAssessmentDODExemptionStageEBean vadExempStageEBean =  (VesselAssessmentDODExemptionStageEBean)vesselAssessmentDODExempStagelist.get(i);
								VesselAssessmentDetailExemptionEBean vadExempEBean = new VesselAssessmentDetailExemptionEBean();
														
								vadExempEBean.setExem_rate_cd(vadExempStageEBean.getExem_rate_cd());
								vadExempEBean.setExmp_amt(vadExempStageEBean.getExmp_amt());
								vadExempEBean.setExmp_remarks(vadExempStageEBean.getExmp_remarks());
								vadExempEBean.setTerms_condt_cd(vadExempStageEBean.getTerms_condt_cd());
								vadExempEBean.setRate_cd(vadExempStageEBean.getRate_cd());
								vadExempEBean.setServ_req_amendment_no(vadExempStageEBean.getServ_req_amendment_no());
								vadExempEBean.setServ_req_id(vadExempStageEBean.getServ_req_id());
								String exempCd =vadExempStageEBean.getExem_rate_cd(); 
								String serviceReqId =vadExempStageEBean.getServ_req_id();
								String Param[]={exempCd,serviceReqId};
								exempCdList.add(Param);
								
								DetailExemplist.add(vadExempEBean);
							}
						}
					}
					
					request.getSession().setAttribute("EXEMPDODLIST", DetailExemplist);
					
					if(vesselAssessmentDODLevyStagelist!=null )
					{
						if(vesselAssessmentDODLevyStagelist.size()!=0 )
						{
							for(int i=0;vesselAssessmentDODLevyStagelist!=null && i< vesselAssessmentDODLevyStagelist.size();i++)
							{
								VesselAssessmentDODLevyStageEBean vadlevyStageEBean =  (VesselAssessmentDODLevyStageEBean)vesselAssessmentDODLevyStagelist.get(i);
								VesselAssessmentDetailLevyEBean vadlevyEBean = new VesselAssessmentDetailLevyEBean();
								
								if(vadlevyStageEBean.getLevy_amt()==null)
								{
									vadlevyEBean.setLevy_amt("0");
								}
								else
								{
								   vadlevyEBean.setLevy_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadlevyStageEBean.getLevy_amt()));
								}
								vadlevyEBean.setLevy_cd(vadlevyStageEBean.getLevy_cd());
								String Levycd = vadlevyStageEBean.getLevy_cd();
								if(Levycd==null)
								{
									vadlevyEBean.setLevy_detail("");
								}
								else{
										String levydetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(Levycd, 2);
										vadlevyEBean.setLevy_detail(levydetail);
										
								}
								
								vadlevyEBean.setRate_cd(vadlevyStageEBean.getRate_cd());
								vadlevyEBean.setServ_req_amendment_no(vadlevyStageEBean.getServ_req_amendment_no());
								vadlevyEBean.setServ_req_id(vadlevyStageEBean.getServ_req_id());
																
								DetailLevylist.add(vadlevyEBean);
							}
						}
					}
					
					request.getSession().setAttribute("DODLIST", DetailLevylist);
					
					
							if (vesselAssessmentDetailStagelist != null) 
							{
								for(int i=0;vesselAssessmentDetailStagelist!=null && i< vesselAssessmentDetailStagelist.size();i++)
									{
									   
									    VesselAssessmentDetailEBean detailbean = new VesselAssessmentDetailEBean();
									    VesselAssessmentDetailStageEBean vadEBean =  (VesselAssessmentDetailStageEBean)vesselAssessmentDetailStagelist.get(i);
							
									    //===============================================================================================
									    detailbean.setSer_wise_ex_rate(vadEBean.getSer_wise_ex_rate()); // newly added 20 Aug 2013
									    // ================================================================================================
										//================================================================================================			
										String gross =vadEBean.getGross_amt();
										String penalty=vadEBean.getPenalty_amt();
										Double tol_gross=0.00;
										if(penalty==null || penalty.equals(""))
										{
											penalty="0";
											if(gross==null || gross.equals(""))
											{
												gross="0";
												tol_gross= Double.parseDouble(gross)+Double.parseDouble(penalty);
											}
											else{
												tol_gross= Double.parseDouble(gross)+Double.parseDouble(penalty);
											}
										}
										else{
											if(gross==null || gross.equals(""))
											{
												gross="0";
												tol_gross= Double.parseDouble(gross)+Double.parseDouble(penalty);
											}
											else{
												tol_gross= Double.parseDouble(gross)+Double.parseDouble(penalty);
											}
											
										}
										//billamt = tol_gross+"";									
										//finalTotal = finalTotal.add(totalAmt.valueOf(Double.parseDouble(billamt)));
									//================================================================================================	
//									    if(vadEBean.getGross_amt()==null)
//									    {
//									    	billamt= "0";
//									    }
//									    else
//									    {
//									    	billamt =vadEBean.getGross_amt();
//									    }
										finalTotal = finalTotal.add(totalAmt.valueOf(tol_gross));
										
										Object[] param1 ={vesselNo,vadEBean.getServ_req_id()};
										ArrayList<Object> resultSet=(ArrayList<Object>) objLocalRemote.getRelatedInfo(param1);
										if(resultSet.size()!=0)
										{
											Object[] rs = (Object[])resultSet.get(0);
											if(rs[0] ==null || rs[0].toString().trim().equals(""))
											{
												coldmove="N";
											}
											else
											{
												coldmove=rs[0].toString();
											}
											
											if(rs[1] ==null || rs[1].toString().trim().equals(""))
											{
												berthtype="";
											}
											else 
												if(rs[1].toString().trim().equals("G"))
													{
													   berthtype="General";
													}
												else 
													if(rs[1].toString().trim().equals("B"))
														{
														   berthtype="Ballast";
														}
													else 
														if(rs[1].toString().trim().equals("U"))
															{
															  berthtype="Unshipment/Reshipment";
															}
										
										}
										else // resultSet.size()==0
										{
											coldmove="N";
											berthtype="";
										}
										
										
										if(coldmove.equals("Y"))
										{
										  detailbean.setColdmoveflagDesc(coldmove);
										}
										else if(coldmove.equals("N"))
										{
											detailbean.setColdmoveflagDesc(coldmove);
										}
										detailbean.setBerthtype(berthtype);
										
										String exempCode ="";
										if(exempCdList.size() !=0)
										{
											for(int j=0;exempCdList!=null && j<exempCdList.size();j++)
											{
												String[] rs=exempCdList.get(j);
												String exempCd =null;
												String servRsReqId=null;
												if(rs[0]==null)
												{
													exempCd="";
												}
												else
												 exempCd = rs[0];
												
												if(rs[1]==null)
												{
													servRsReqId="";
												}else
												 servRsReqId=rs[1];
												
												String serviceReqId = vadEBean.getServ_req_id();
												if(servRsReqId.equals(serviceReqId))
												{
													exempCode=exempCd;
													 
											    }
											}
										}
											
										Object[] objct={vadEBean.getRate_cd(),exempCode};
										ArrayList<Object> dataSet = (ArrayList<Object>)objLocalRemote.ForExemptionQueryResultset(objct);
										if(dataSet.size()!=0)
										{
										  String exempDetail =dataSet.get(0).toString();
										  if(exempDetail==null)
											   exempDetail="";
										  else
											  detailbean.setExempdetail(exempDetail);
									    
										}
										else{
											   detailbean.setExempdetail("");
										    }
										
						     //========================================================================================================
										if(vadEBean.getPenalty_amt()==null)
											detailbean.setPenalty_amt("0");
										else
										  detailbean.setPenalty_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getPenalty_amt()));		
								//================================================================================================	
										if(vadEBean.getBasic_amt()==null)
											detailbean.setBasic_amt("0");
										else
										detailbean.setBasic_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBasic_amt()));
								//===============================================================================================		
										if(vadEBean.getBill_amt()==null)
											detailbean.setBill_amt("0");
										else
										detailbean.setBill_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBill_amt()));
								//===============================================================================================		
										if(vadEBean.getBill_due_amt()==null)
											detailbean.setBill_due_amt("0");
										else
										detailbean.setBill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBill_due_amt()));
								//===============================================================================================
//										if(vadEBean.getGross_amt()==null)
//											detailbean.setGross_amt("0.00");
//										else
										detailbean.setGross_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(tol_gross.toString()));
								//===============================================================================================	
										if(vadEBean.getBill_paid_amt()==null)
											detailbean.setBill_paid_amt("0");
										else
										detailbean.setBill_paid_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBill_paid_amt()));
								//===============================================================================================	
										if(vadEBean.getCancel_amt()==null)
											detailbean.setCancel_amt("0");
										else
										detailbean.setCancel_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getCancel_amt()));
								//===============================================================================================
										
										detailbean.setTrade_notice_exmp_amt("0");
								//===============================================================================================		
										if(vadEBean.getDredging_levy()==null)
											detailbean.setDredging_levy("0");
										else
										detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getDredging_levy()));
								//===============================================================================================			
										if(vadEBean.getEdu_cess()==null)
											detailbean.setEdu_cess("0");
										else
										detailbean.setEdu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getEdu_cess()));
								//===============================================================================================		
										if(vadEBean.getExempcode()==null)
											detailbean.setExempcode(" ");
										else
										detailbean.setExempcode(exempCode);
								//===============================================================================================
										if(vadEBean.getHour_calc_st_dt_s()==null)
											detailbean.setHour_calc_st_dt_s(" ");
										else
										detailbean.setHour_calc_st_dt_s(vadEBean.getHour_calc_st_dt_s());
								////===============================================================================================
										if(vadEBean.getHour_calc_end_dt_s()==null)
											detailbean.setHour_calc_end_dt_s(" ");
										else
										detailbean.setHour_calc_end_dt_s(vadEBean.getHour_calc_end_dt_s());
								//===============================================================================================			
										//detailbean.setExempdetail(exempdetail);
										if(vadEBean.getExmp_amt()==null)
											detailbean.setExmp_amt("0");
										else
										detailbean.setExmp_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getExmp_amt()));
								//===============================================================================================
										if(vadEBean.getH_edu_cess()==null)
											detailbean.setH_edu_cess("0");
										else
										detailbean.setH_edu_cess(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getH_edu_cess()));
								//===============================================================================================
										if(vadEBean.getLevy_amt()==null)
											detailbean.setLevy_amt("0");
										else
										detailbean.setLevy_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getLevy_amt()));
								//===============================================================================================			
										detailbean.setNot_util_amt("0");
								//===============================================================================================	
										detailbean.setPort_conv_flag(vadEBean.getPort_conv_flag());
									//	DecimalFormat decim1 = new DecimalFormat("#0.0000");
								//===============================================================================================		
										if(vadEBean.getHour()==null)
											detailbean.setHour(" ");
										else
										detailbean.setHour(vadEBean.getHour());
								//===============================================================================================			
										if(vadEBean.getBasic_amount()==null)
											detailbean.setBasic_amount("0");
										else
										detailbean.setBasic_amount(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getBasic_amount()));
								//===============================================================================================	
										if(vadEBean.getTanker_charge()==null)
											detailbean.setTanker_charge("0");
										else
										detailbean.setTanker_charge(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getTanker_charge()));
								//===============================================================================================	
										if(vadEBean.getCranage_charges()==null)
											detailbean.setCranage_charges("0");
										else
										detailbean.setCranage_charges(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getCranage_charges()));
								//===============================================================================================
										if(vadEBean.getAddl_charges()==null)
											detailbean.setAddl_charges("0");
										else
										detailbean.setAddl_charges(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getAddl_charges()));
								//===============================================================================================
										if(vadEBean.getRate()==null)
											detailbean.setRate("0");
										else
										detailbean.setRate(vadEBean.getRate());
								//===============================================================================================	
										if(vadEBean.getLoc_cd_to()==null)
											detailbean.setLoc_cd_to(" ");
										else
										detailbean.setLoc_cd_to(vadEBean.getLoc_cd_to());
								//===============================================================================================			
										
//										String rate = (String)objLocalRemote.getRate(vadEBean.getRate_cd(), bean.getVoyagestatus(),vadEBean.getServ_req_id(),vadEBean.getServ_req_amendment_no());
//										DecimalFormat decim1 = new DecimalFormat("#0.0000");
//										if(rate==null || rate.trim().equals(""))
//										{
//											detailbean.setRate("0.0000");
//										}
//										else
//											detailbean.setRate(decim1.format(Double.parseDouble(rate)));
//										
										if(vadEBean.getRate_cd()==null)
											detailbean.setRate_cd(" ");
										else
										detailbean.setRate_cd(vadEBean.getRate_cd());
								//===============================================================================================				
										String ratecd = vadEBean.getRate_cd();
										if(ratecd==null)
										{
											detailbean.setRate_Details("");
										}
										else{
												String ratedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(ratecd, 1);
												detailbean.setRate_Details(ratedetail);
												
										}
										if(vadEBean.getServ_req_amendment_no()==null)
											detailbean.setServ_req_amendment_no(" ");
										else
										detailbean.setServ_req_amendment_no(vadEBean.getServ_req_amendment_no());
								//===============================================================================================
										if(vadEBean.getServ_req_id()==null)
											detailbean.setServ_req_id(" ");
										else
										detailbean.setServ_req_id(vadEBean.getServ_req_id());
								//===============================================================================================	
										if(vadEBean.getService_cd()==null)
											detailbean.setService_cd(" ");
										else
										detailbean.setService_cd(vadEBean.getService_cd());
								//===============================================================================================	
										if(vadEBean.getGl_code()==null)
											detailbean.setGl_code(" ");
										else
										detailbean.setGl_code(vadEBean.getGl_code());
								//===============================================================================================			
										String servicecd = vadEBean.getService_cd();
										if(servicecd==null)
										{
											   detailbean.setService_desc("");
										}
										else{
												String servicedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 3);
												detailbean.setService_desc(servicedetail);
												
										}
										 servicecd = vadEBean.getService_cd();
											if(servicecd==null)
											{
												detailbean.setServicekey("");
											}
											else{
													String servicekey = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 5);
													detailbean.setServicekey(servicekey);
													System.out.println("Service Code:--"+servicecd+"--servicekey :--"+servicekey+"--");
													
											}
											
											
										String servTax=vadEBean.getService_tax();
										if(servTax==null || servTax.trim().equals(" "))servTax="0";
										String hedu_Cess=vadEBean.getH_edu_cess();
										if(hedu_Cess==null || hedu_Cess.trim().equals(" "))hedu_Cess="0";
										String edu_Cess=vadEBean.getEdu_cess();
										if(edu_Cess==null || edu_Cess.trim().equals(" "))edu_Cess="0";
										Double totalServiceTax =Double.parseDouble(servTax)+Double.parseDouble(hedu_Cess)+Double.parseDouble(edu_Cess);
									//===============================================================================================
										if(vadEBean.getService_tax()==null)
											detailbean.setService_tax("0");
										else
										detailbean.setService_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getService_tax()));
									//===============================================================================================
										detailbean.setTot_service_tax(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(totalServiceTax.toString()));
									//===============================================================================================
										if(vadEBean.getTds()==null)
											detailbean.setTds("0");
										else
										detailbean.setTds(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getTds()));
									//===============================================================================================	
										if(vadEBean.getDredging_levy()==null)
											detailbean.setDredging_levy("0");
										else
										detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getDredging_levy()));
									//===============================================================================================		
										if(vadEBean.getOusting_prio_chrg()==null)
											detailbean.setOusting_prio_chrg("0");
										else
										detailbean.setOusting_prio_chrg(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(vadEBean.getOusting_prio_chrg()));
									//===============================================================================================		
										if(vadEBean.getBerth_hire_hour()==null)
											 detailbean.setBerth_hire_hour(" ");
										else
										detailbean.setBerth_hire_hour(vadEBean.getBerth_hire_hour());
									//===============================================================================================		
										detailbean.setPort_dues_trip(vadEBean.getPort_dues_trip());
									//===============================================================================================
										detailbean.setDtl_remarks(vadEBean.getDtl_remarks());
									//===============================================================================================	
										
										 if(service_cd.equals("ST/8")  )
							                {		                	
											 detailbean.setServiceflag("tugHire");
							                 }else if(service_cd.equals("ST/9"))
							                {
							                	 detailbean.setServiceflag("waterSupply");
							                 }else
							                	 detailbean.setServiceflag("");
																									
										Detaillist.add(detailbean);
									}
							}	
				     
					
					
					
					vaBean.setTotal_bill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(finalTotal.toString()));
					String param2= vesselNo;
					
					Object[] ret=(Object[]) objLocalRemote.getHeadervalue(param2);
					
					vaBean.setAnchoragedate(ret[0].toString());
					vaBean.setBerthintype(ret[1].toString());
					vaBean.setConversiontype(ret[2].toString());
					vaBean.setLocation(ret[3].toString());
					vaBean.setExemptioncode(ret[4].toString());
					String rate=ret[5].toString();
					if(rate.trim().equals(""))
					{ vaBean.setExchangerate("0");
					 // vaBean.setExchange_sl_no("0.00");
					}
					else
					{
					 vaBean.setExchangerate(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(rate));
					// vaBean.setExchange_sl_no(decim.format(Double.parseDouble(rate)));
					}
					vaBean.setBerthCode(ret[6].toString());
					vaBean.setExchange_sl_no(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(exchangerate));
					Object[] retn=(Object[]) objLocalRemote.covertedAgentDatePrevAnchDtStatus(param2,"add");
					for(int i=0;i<retn.length;i++ )
					{
						if(retn[i]==null)
							retn[i]= "";
					}
					
					vaBean.setVoyagestatus(retn[0].toString());
					vaBean.setVoyageConvDt(retn[1].toString());
					vaBean.setPrev_party_cd(retn[2].toString());
					vaBean.setPrevAgent(retn[3].toString());
					vaBean.setConvt_party_cd(retn[4].toString());
					vaBean.setConvertAgent(retn[5].toString());
					vaBean.setAgentConvDt(retn[6].toString());
					vaBean.setPrev_anchorage_dt_s(retn[7].toString());
					vaBean.setTripNo(retn[8].toString());
					
					ArrayList<VesselAssessmentEBean> cargolist= (ArrayList<VesselAssessmentEBean>) objLocalRemote.forCargoList(vcn);
					
					if (vesselAssessmentDetailStagelist != null) 
					{
						
						ControllerUtil.setShowPageGridData(request,"VesselAssessmentDetail_grid_id",Detaillist,VesselAssessmentDetailEBean.class.getName());
											
					}	
				  ControllerUtil.multiEntryArrangeAll("VesselAssessmentDetail_grid_id", request, Detaillist,actn);// M.E. ************************
					if (cargolist != null) 
					{
						
						ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselAssessmentEBean.class.getName());
						
					}	
				 ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
					
						Date Currentdate =new Date();
						DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
						String cuttentdatetime = datetime.format(Currentdate);
						vaBean.setBill_asst_dt_s(cuttentdatetime);
						
						((VesselAssessmentAction) actn).setBean(vaBean);
						
						
						
						request.getSession().setAttribute("RESHOW", "_DISABLED");
						request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
						
				      
				    	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
				    	 
				     
				    	return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
			}
	
		/*********************************************************************
		*
		* Method Name:			billGenerate
		* Date of Creation:		03-DECEMBER-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
		* Outputs:				java.lang.String
		* Purpose:				To display the report bill page.
		*
		********************************************************************/
		
		public String billGenerate(HttpServletRequest request, HttpServletResponse response,
				Object actn) throws Exception {
	       
			String strPKs = (String) request.getParameter("pk");
			String[] pk = strPKs.split(",");
			request.getSession().setAttribute("PARAM", pk[0]);
			return "bill";
		}


}
