package controller.vessel.transaction.vesselEndorsement;

import java.math.BigDecimal;
import java.text.DateFormat;
//import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.transaction.vesselEndorsement.IVesselEndorsementSBeanGeneric;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetaiLevyEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetaiLevyStageEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailDetentionDODEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailDetentionDODStageEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailDetentionEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailDetentionStageEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailExemptionEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailExemptionStageEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailStageEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;



public class VesselEndorsementAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	IVesselEndorsementSBeanGeneric objLocalRemote = null;
	private VesselEndorsementEBean bean;
	private VesselEndorsementDetailEBean detailBean;
	
	
	//private static final String  ADD_PAGE_NAME="Vessel.Transaction.Vessel Endorsement.Add";
	private static final String  LIGHTERAGE_ADD_PAGE_NAME="Vessel.Transaction.Lighterage Operation Endorsement.Add";
//	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Vessel Endorsement.Edit";
	private static final String  LIGHTERAGE_EDIT_PAGE_NAME="Vessel.Transaction.Lighterage Operation Endorsement.View";
	//private static final String VIEW_PAGE_NAME="Vessel.Transaction.Vessel Assessment.View";
//	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Endorsement.Show";
	private static final String LIGHTERAGE_SHOW_PAGE_NAME="Vessel.Transaction.Lighterage Operation Endorsement.Show";	
	private static final String TUGHIRE_SHOW_PAGE_NAME="Vessel.Transaction.Tug Hire Endorsement.Show";
	private static final String BERTHHIRE_SHOW_PAGE_NAME="Vessel.Transaction.Berth Hire Endorsement.Show";
	private static final String PORTDUES_SHOW_PAGE_NAME="Vessel.Transaction.Port Dues Endorsement.Show";
	private static final String ANCHORAGE_SHOW_PAGE_NAME="Vessel.Transaction.Anchorage Endorsement.Show";
	private static final String PILOTAGE_SHOW_PAGE_NAME="Vessel.Transaction.Pilotage Endorsement.Show";
	private static final String MISCPILOTAGE_SHOW_PAGE_NAME="Vessel.Transaction.Misc Pilotage Endorsement.Show";
	private static final String WATERSUPPLY_SHOW_PAGE_NAME="Vessel.Transaction.Water Supply Endorsement.Show";
	
	
	//private static final String COMMON_PAGE_NAME="Endorsement Detail";
	
	private ArrayList<CntCombo> billingmodeflaglist,voyagestatusList,berthintypeList;
	
	
	public VesselEndorsementAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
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


	public VesselEndorsementEBean getBean() {
		return bean;
	}

	public void setBean(VesselEndorsementEBean bean) {
		this.bean = bean;
	}
	
	
	public VesselEndorsementDetailEBean getDetailBean() {
		return detailBean;
	}

	public void setDetailBean(VesselEndorsementDetailEBean detailBean) {
		this.detailBean = detailBean;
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
	
	private IVesselEndorsementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselEndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselEndorsementSBeanGeneric) obj;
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		return null;
	}
	
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		
		if (actn != null)
		{
			bean = ((VesselEndorsementAction) actn).getBean();
		}
		
				
		if(bean!=null)
		{
			
			 
			
			if (bean.getBill_endr_dt_s() == null || bean.getBill_endr_dt_s().equals("") ||bean.getBill_endr_dt_s().length() <= 0 ||  bean.getBill_endr_dt_s().equals(" ")) 
			{
				addFieldError("bean.bill_endr_dt_s","Endorsement Date is required");
				found = true;
			}
			
			if (bean.getAgent() == null || bean.getAgent().equals("") ||bean.getAgent().length() <= 0 ||bean.getAgent().equals(" ")) 
			{
				addFieldError("bean.agent","Paying Agent is required");
				found = true;
			}
			
			if (bean.getVessel_no() == null || bean.getVessel_no().equals("") ||bean.getVessel_no().length() <= 0|| bean.getVessel_no().equals(" ")) 
			{
				addFieldError("bean.vessel_no","Vessel No is required");
				found = true;
			}
			
//			if (bean.getTerms_condt_Details() == null || bean.getTerms_condt_Details().equals("") ||bean.getTerms_condt_Details().length() <= 0) 
//			{
//				addFieldError("bean.terms_condt_Details","Terms & Condition is required");
//				found = true;
//			}
		}
		
		
		if (found)
		{	
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, LIGHTERAGE_EDIT_PAGE_NAME);
			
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
	
	public String lighterageAdd(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		if(actn != null)
		{
			bean=((VesselEndorsementAction) actn).getBean();
		}
		if(bean==null)
		{
				ControllerUtil.multiEntryClean(request);// M.E. ************************
				ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);	
				
				VesselEndorsementEBean Bean = new VesselEndorsementEBean();
				Date Currentdate =new Date();
				DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
				String cuttentdatetime = datetime.format(Currentdate);
				Bean.setBill_endr_dt_s(cuttentdatetime);
				
				((VesselEndorsementAction) actn).setBean(Bean);
				
				request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		}
		else
		{
			 bean.setTotal_bill_due_amt("");
			((VesselEndorsementAction) actn).setBean(bean);
		    request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		}
		
		return ControllerUtil.multiEntrySetForward(request, "lighterageAdd"); // M.E. ************************;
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
			bean=((VesselEndorsementAction) actn).getBean();
		}
		VesselEndorsementDetailEBean dBean = new VesselEndorsementDetailEBean();
		if(bean==null)
		{
				ControllerUtil.multiEntryClean(request);// M.E. ************************
				ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);	
				
				VesselEndorsementEBean Bean = new VesselEndorsementEBean();
				
				Date Currentdate =new Date();
				DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
				String cuttentdatetime = datetime.format(Currentdate);
				Bean.setBill_endr_dt_s(cuttentdatetime);
				Bean.setServicekey("vs.serviceType.lightrage");
				//Bean.setFormat("LGE");
				dBean.setServicekey("vs.serviceType.lightrage");
				Bean.setTotal_assessed_amt("");
				Bean.setRefund_amt("");
				Bean.setAddl_pay_amt("");
				Bean.setTotal_bill_due_amt("");
				
				((VesselEndorsementAction) actn).setBean(Bean);
				((VesselEndorsementAction) actn).setDetailBean(null);				
				request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		}
		else
		{
			// bean.setTotal_bill_due_amt("");
			 bean.setServicekey("vs.serviceType.lightrage");
			 dBean.setServicekey("vs.serviceType.lightrage");
			 bean.setTotal_assessed_amt("");
				bean.setRefund_amt("");
				bean.setAddl_pay_amt("");
				bean.setTotal_bill_due_amt("");
				
				((VesselEndorsementAction) actn).setBean(bean);
				((VesselEndorsementAction) actn).setDetailBean(null);		
		    request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		}
		
		
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************;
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
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		if (actn != null) {
			bean = ((VesselEndorsementAction) actn).getBean();
			detailBean=((VesselEndorsementAction) actn).getDetailBean();
		}
		
		String bill_due_amt= bean.getTotal_bill_due_amt();
		
	     
		 Object flg="";
		 if(bean.getVoyagestatus().equals("Foreign"))
		 {
		    flg = objLocalRemote.exchangeRateCheck(bean.getVessel_no());
		 }
		 if(flg==null)
		 {
			    ArrayList al = new ArrayList();
			    al.add("There is no Exchange rate for this Vessel's Anchorage Date");
				al.add("Do You want to Proceed ?");
				request.getSession().setAttribute("POPUP_CONFIRM_BOX", "_CONFIRM_BOX");
				ArrayList VesselEndorsementDetailList = ControllerUtil.multiEntryCollectAll("VesselEndorsementDetail_grid_id",request);// M.E. ************************
				request.getSession().setAttribute("TASK", "popupAddSave");
				request.getSession().setAttribute("BEAN", bean);
				request.getSession().setAttribute("BILL_DUE_AMT",bill_due_amt);
				request.getSession().setAttribute("DETAIL", VesselEndorsementDetailList);
				request.getSession().setAttribute("SERVICE", detailBean.getServicekey());
				//request.getSession().setAttribute("ACTION", "VesselEndorsementAction");
				//request.getSession().setAttribute("ACT", actn);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
				ArrayList Detaillist = ControllerUtil.multiEntryCollectAll("VesselEndorsementDetail_grid_id",request);// M.E. ************************
				if (Detaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndorsementDetail_grid_id",Detaillist,VesselEndorsementDetailEBean.class.getName());
										
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndorsementDetail_grid_id", request, Detaillist,actn);// M.E. ************************
				return  add(request,response,actn);
			
		 }
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
//		if(bean.getVessel_cancel().equals("true"))
//		{
//			bean.setVessel_cancel("Y");
//		}
//		else if(bean.getVessel_cancel().equals("false"))
//		{
//			bean.setVessel_cancel("N");
//		}
		
		if(bean.getVoyagestatus().equals("Foreign"))
		{
			bean.setStatus_foreign_coastal("F");
		}
		else if(bean.getVoyagestatus().equals("Coastal"))
		{
			bean.setStatus_foreign_coastal("C");
		}
		
		

		//--------------------- Detail Starts-------------------------------------------------------------------------------------------------------------------------------------
		ArrayList VesselEndorsementDetailList = ControllerUtil.multiEntryCollectAll("VesselEndorsementDetail_grid_id",request);// M.E. ************************
		if( VesselEndorsementDetailList.size()!=0)
		{
			for(int i=0; i<VesselEndorsementDetailList.size();i++)
			{
				VesselEndorsementDetailEBean vadBean =(VesselEndorsementDetailEBean)VesselEndorsementDetailList.get(i);
				if(vadBean.getPort_conv_flagDesc().equals("No"))
				{
					vadBean.setPort_conv_flag("N");
				}
				else if(vadBean.getPort_conv_flagDesc().equals("Yes"))
				{
					vadBean.setPort_conv_flag("Y");
				}
				
				
				
				//-------------------- For Levy --------------------------------------------------------------------------------------------
			/*	if (vadBean.getVesselEndorsementDetaiLevyEBean() == null) 
				{
					ArrayList vesselEndorsementDetailLevylist=(ArrayList)request.getSession().getAttribute("DODENDRLIST");
					for(int j=0;vesselEndorsementDetailLevylist!=null && j< vesselEndorsementDetailLevylist.size();j++)
					{
						VesselEndorsementDetaiLevyEBean levyBean = (VesselEndorsementDetaiLevyEBean)vesselEndorsementDetailLevylist.get(j);
						String serviceReqId = vadBean.getActual_serv_id();
						String ratecd= vadBean.getRate_cd();
						if(levyBean.getActual_serv_id().equals(serviceReqId) && levyBean.getRate_cd().equals(ratecd) )
						{
							 ArrayList<VesselEndorsementDetaiLevyEBean> list = new ArrayList<VesselEndorsementDetaiLevyEBean>();
						     list.add(levyBean);
							 vadBean.setVesselEndorsementDetaiLevyEBean(list);
					    }
					}
				}*/
				
			   //------------------ levy ends--------------------------------------------------------------------------------------------------
			   //------------------ Exemption Starts ------------------------------------------------------------------------------------------	
				
			/*	if (vadBean.getVesselEndorsementDetailExemptionEBean() == null) 
				{
					ArrayList vesselEndorsementDetailExemptionlist=(ArrayList)request.getSession().getAttribute("EXEMPDODENDRLIST");
					for(int j=0;vesselEndorsementDetailExemptionlist!=null && j< vesselEndorsementDetailExemptionlist.size();j++)
					{
						VesselEndorsementDetailExemptionEBean exempBean = (VesselEndorsementDetailExemptionEBean)vesselEndorsementDetailExemptionlist.get(j);
						String serviceReqId = vadBean.getActual_serv_id();
						String ratecd= vadBean.getRate_cd();
						if(exempBean.getActual_serv_id().equals(serviceReqId) && exempBean.getRate_cd().equals(ratecd) )
						{
							 ArrayList<VesselEndorsementDetailExemptionEBean> list = new ArrayList<VesselEndorsementDetailExemptionEBean>();
						     list.add(exempBean);
							 vadBean.setVesselEndorsementDetailExemptionEBean(list);
					    }
					}
				}*/
				
			  //---------------------- Exemption Ends ------------------------------------------------------------------------------------------------------------
			  //---------------------- Detention Starts ------------------------------------------------------------------------------------------------------------
			/*	if (vadBean.getVesselEndorsementDetailDetentionEBean() == null) 
				{
					ArrayList vesselEndorsementDetailDetentionlist=(ArrayList)request.getSession().getAttribute("DETENTIONLIST");
					for(int j=0;vesselEndorsementDetailDetentionlist!=null && j< vesselEndorsementDetailDetentionlist.size();j++)
					{
						VesselEndorsementDetailDetentionEBean detenBean = (VesselEndorsementDetailDetentionEBean)vesselEndorsementDetailDetentionlist.get(j);
						String serviceReqId = vadBean.getActual_serv_id();
						String ratecd= vadBean.getRate_cd();
						if(detenBean.getActual_serv_id().equals(serviceReqId) && detenBean.getRate_cd().equals(ratecd) )
						{
							 ArrayList<VesselEndorsementDetailDetentionEBean> list = new ArrayList<VesselEndorsementDetailDetentionEBean>();
						     list.add(detenBean);
							 vadBean.setVesselEndorsementDetailDetentionEBean(list);
					    }
		     
				//--------------------- recurr Detention Starts------------------------------------------------------------------------------------------------------------------- 	
						
						if (detenBean.getVesselEndorsementDetailDetentionDODEBean() == null) 
						{
							ArrayList vesselEndorsementDetailDetentionDODlist=(ArrayList)request.getSession().getAttribute("DETENTIONDODLIST");
							for(int k=0;vesselEndorsementDetailDetentionDODlist!=null && k< vesselEndorsementDetailDetentionDODlist.size();j++)
							{
								VesselEndorsementDetailDetentionDODEBean detenDODBean = (VesselEndorsementDetailDetentionDODEBean)vesselEndorsementDetailDetentionDODlist.get(k);
								String recurrserviceReqId = detenDODBean.getActual_serv_id();
								String detencd= detenDODBean.getDeten_chrg_cd();
								if(detenDODBean.getActual_serv_id().equals(recurrserviceReqId) && detenBean.getDeten_chrg_cd().equals(detencd) )
								{
									 ArrayList<VesselEndorsementDetailDetentionDODEBean> list = new ArrayList<VesselEndorsementDetailDetentionDODEBean>();
								     list.add(detenDODBean);
								     detenBean.setVesselEndorsementDetailDetentionDODEBean(list);
							    }
							}
						}
						
					//--------------------- recurr Detention ends------------------------------------------------------------------------------------------------------------------- 	
					}
				}*/
			//--------------------- Detention ends---------------------------------------------------------------------------------------------------------------------------------- 	
			}
	    }
		//--------------------- Detail ends-------------------------------------------------------------------------------------------------------------------------------------
		
		bean.setVesselEndorsementDetailEBean(VesselEndorsementDetailList);
		
		
		
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		ControllerUtil.setAuditInfo(request, bean);
		
		String servicekey=detailBean.getServicekey();
		//===========================================================================================================================================================
		
		ArrayList VesselAssessedDetailList = ControllerUtil.multiEntryCollectAll("VesselEndr_grid_id",request);// M.E. ************************
		Object[] param={bean,VesselAssessedDetailList};
		
       //============================================================================================================================================================
		
		Object ret = objLocalRemote.add(param);
		String cfs=((String[])ret)[2];
		if (((String[])ret)[0].equals("success"))
		{	
			
			if(servicekey.equals("vs.serviceType.berthHire"))//1
			{
				String msg=((Object[]) ret)[1]+" : Berth Hire Endorsement Added Successfully \n" +cfs;
			     response.sendRedirect(
					   "EndorsementAction?task=berthHireShow&msg="+msg+" "); return null;
			}
			else
				if(servicekey.equals("vs.serviceType.anchorage"))//2
				{	
					String msg=((Object[]) ret)[1]+" :Anchorage Endorsement Added Successfully \n"+cfs;
				 response.sendRedirect(
						   "EndorsementAction?task=anchorageOperationShow&msg="+msg+" "); return null;
				}
				else
					if(servicekey.equals("vs.serviceType.pilotage"))//3
					{
						String msg=((Object[]) ret)[1]+" :Pilotage Endorsement Added Successfully \n"+cfs;
					     response.sendRedirect(
							   "EndorsementAction?task=pilotageShow&msg="+msg+" "); return null;
					}
					else
						if(servicekey.equals("vs.serviceType.portDues"))//4
						{
							String msg=((Object[]) ret)[1]+" :Port Dues Endorsement Added Successfully \n"+cfs;
						 response.sendRedirect(
								   "EndorsementAction?task=portDuesShow&msg="+msg+" "); return null;
						}
						else
							if(servicekey.equals("vs.serviceType.tugHire"))//5
							{	
								String msg=((Object[]) ret)[1]+" :Tug Hire Endorsement Added Successfully \n"+cfs;
							 response.sendRedirect(
									   "EndorsementAction?task=tugHireShow&msg="+msg+" "); return null;
							} 
							else
								if(servicekey.equals("vs.serviceType.waterSupply"))//6
								{
									String msg=((Object[]) ret)[1]+" :Water Supply Endorsement Added Successfully \n"+cfs;
								 response.sendRedirect(
										   "EndorsementAction?task=waterSupplyShow&msg="+msg+" "); return null;
								} 
								else
									if(servicekey.equals("vs.serviceType.MiscPilotage"))//7
									{	
										String msg=((Object[]) ret)[1]+" :Miscelleneous Pilotage Endorsement Added Successfully \n"+cfs;
									 response.sendRedirect(
											   "EndorsementAction?task=miscPilotageShow&msg="+msg+" "); return null;
									}
									else	{
										    ControllerUtil.setPageSuccessMessage(request,
										    		((Object[]) ret)[1]+" : Lighterage Operation Endorsement Added Successfully \n"+cfs);
										    ControllerUtil.multiEntryClean(request);
										   ((VesselEndorsementAction) actn).setBean(null);
											ControllerUtil.setPageName(request, LIGHTERAGE_SHOW_PAGE_NAME);
											return show(request,response,actn); // Forward name
										}
		
		} else {
									
				if(servicekey.equals("vs.serviceType.berthHire"))//1
				{
					String errmsg="Error: "+((Object[]) ret)[1];
				     response.sendRedirect(
						   "EndorsementAction?task=berthHireShow&errmsg="+errmsg+" "); return null;
				}
				else
					if(servicekey.equals("vs.serviceType.anchorage"))//2
					{	
						String errmsg="Error: "+((Object[]) ret)[1];
					 response.sendRedirect(
							   "EndorsementAction?task=anchorageOperationShow&errmsg="+errmsg+" "); return null;
					}
					else
						if(servicekey.equals("vs.serviceType.pilotage"))//3
						{
							String errmsg="Error: "+((Object[]) ret)[1];
						     response.sendRedirect(
								   "EndorsementAction?task=pilotageShow&errmsg="+errmsg+" "); return null;
						}
						else
							if(servicekey.equals("vs.serviceType.portDues"))//4
							{
								String errmsg="Error: "+((Object[]) ret)[1];
							 response.sendRedirect(
									   "EndorsementAction?task=portDuesShow&errmsg="+errmsg+" "); return null;
							}
							else
								if(servicekey.equals("vs.serviceType.tugHire"))//5
								{	
									String errmsg="Error: "+((Object[]) ret)[1];
								 response.sendRedirect(
										   "EndorsementAction?task=tugHireShow&errmsg="+errmsg+" "); return null;
								} 
								else
									if(servicekey.equals("vs.serviceType.waterSupply"))//6
									{
										String errmsg="Error: "+((Object[]) ret)[1];
									 response.sendRedirect(
											   "EndorsementAction?task=waterSupplyShow&errmsg="+errmsg+" "); return null;
									} 
									else
										if(servicekey.equals("vs.serviceType.MiscPilotage"))//7
										{	
											String errmsg="Error: "+((Object[]) ret)[1];
										 response.sendRedirect(
												   "EndorsementAction?task=miscPilotageShow&errmsg="+errmsg+" "); return null;
										}
										else{
											 ControllerUtil.setPageErrorMessage(request, "Error:"
													+ ((Object[]) ret)[1]);
										}
			
		}
		ControllerUtil.multiEntryClean(request);
		((VesselEndorsementAction) actn).setBean(null);
		ControllerUtil.setPageName(request, LIGHTERAGE_SHOW_PAGE_NAME);
		return show(request,response,actn); // Forward name
	
		
	}
	
	/*********************************************************************
	*
	* Method Name:			popupAddSave
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String popupAddSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		VesselEndorsementEBean bean =(VesselEndorsementEBean)request.getSession().getAttribute("BEAN");
		ArrayList VesselEndorsementDetailList=(ArrayList)request.getSession().getAttribute("DETAIL");
		String billdueamt=(String)request.getSession().getAttribute("BILL_DUE_AMT");
		String servicekey=(String)request.getSession().getAttribute("SERVICE");
			
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		bean.setZone_id(zoneID);
		
//		if(bean.getVessel_cancel().equals("true"))
//		{
//			bean.setVessel_cancel("Y");
//		}
//		else if(bean.getVessel_cancel().equals("false"))
//		{
//			bean.setVessel_cancel("N");
//		}
		
		if(bean.getVoyagestatus().equals("Foreign"))
		{
			bean.setStatus_foreign_coastal("F");
		}
		else if(bean.getVoyagestatus().equals("Coastal"))
		{
			bean.setStatus_foreign_coastal("C");
		}
		
		bean.setTotal_bill_due_amt(billdueamt);

		//--------------------- Detail Starts-------------------------------------------------------------------------------------------------------------------------------------
		//ArrayList VesselEndorsementDetailList = ControllerUtil.multiEntryCollectAll("VesselEndorsementDetail_grid_id",request);// M.E. ************************
		if( VesselEndorsementDetailList.size()!=0)
		{
			for(int i=0; i<VesselEndorsementDetailList.size();i++)
			{
				VesselEndorsementDetailEBean vadBean =(VesselEndorsementDetailEBean)VesselEndorsementDetailList.get(i);
				if(vadBean.getPort_conv_flagDesc().equals("No"))
				{
					vadBean.setPort_conv_flag("N");
				}
				else if(vadBean.getPort_conv_flagDesc().equals("Yes"))
				{
					vadBean.setPort_conv_flag("Y");
				}
				
				
				
				//-------------------- For Levy --------------------------------------------------------------------------------------------
	/*			if (vadBean.getVesselEndorsementDetaiLevyEBean() == null) 
				{
					ArrayList vesselEndorsementDetailLevylist=(ArrayList)request.getSession().getAttribute("DODENDRLIST");
					for(int j=0;vesselEndorsementDetailLevylist!=null && j< vesselEndorsementDetailLevylist.size();j++)
					{
						VesselEndorsementDetaiLevyEBean levyBean = (VesselEndorsementDetaiLevyEBean)vesselEndorsementDetailLevylist.get(j);
						String serviceReqId = vadBean.getActual_serv_id();
						String ratecd= vadBean.getRate_cd();
						if(levyBean.getActual_serv_id().equals(serviceReqId) && levyBean.getRate_cd().equals(ratecd) )
						{
							 ArrayList<VesselEndorsementDetaiLevyEBean> list = new ArrayList<VesselEndorsementDetaiLevyEBean>();
						     list.add(levyBean);
							 vadBean.setVesselEndorsementDetaiLevyEBean(list);
					    }
					}
				} */
				
			   //------------------ levy ends--------------------------------------------------------------------------------------------------
			   //------------------ Exemption Starts ------------------------------------------------------------------------------------------	
				
		/*		if (vadBean.getVesselEndorsementDetailExemptionEBean() == null) 
				{
					ArrayList vesselEndorsementDetailExemptionlist=(ArrayList)request.getSession().getAttribute("EXEMPDODENDRLIST");
					for(int j=0;vesselEndorsementDetailExemptionlist!=null && j< vesselEndorsementDetailExemptionlist.size();j++)
					{
						VesselEndorsementDetailExemptionEBean exempBean = (VesselEndorsementDetailExemptionEBean)vesselEndorsementDetailExemptionlist.get(j);
						String serviceReqId = vadBean.getActual_serv_id();
						String ratecd= vadBean.getRate_cd();
						if(exempBean.getActual_serv_id().equals(serviceReqId) && exempBean.getRate_cd().equals(ratecd) )
						{
							 ArrayList<VesselEndorsementDetailExemptionEBean> list = new ArrayList<VesselEndorsementDetailExemptionEBean>();
						     list.add(exempBean);
							 vadBean.setVesselEndorsementDetailExemptionEBean(list);
					    }
					}
				}*/
				
			  //---------------------- Exemption Ends ------------------------------------------------------------------------------------------------------------
			  //---------------------- Detention Starts ------------------------------------------------------------------------------------------------------------
		/*		if (vadBean.getVesselEndorsementDetailDetentionEBean() == null) 
				{
					ArrayList vesselEndorsementDetailDetentionlist=(ArrayList)request.getSession().getAttribute("DETENTIONLIST");
					for(int j=0;vesselEndorsementDetailDetentionlist!=null && j< vesselEndorsementDetailDetentionlist.size();j++)
					{
						VesselEndorsementDetailDetentionEBean detenBean = (VesselEndorsementDetailDetentionEBean)vesselEndorsementDetailDetentionlist.get(j);
						String serviceReqId = vadBean.getActual_serv_id();
						String ratecd= vadBean.getRate_cd();
						if(detenBean.getActual_serv_id().equals(serviceReqId) && detenBean.getRate_cd().equals(ratecd) )
						{
							 ArrayList<VesselEndorsementDetailDetentionEBean> list = new ArrayList<VesselEndorsementDetailDetentionEBean>();
						     list.add(detenBean);
							 vadBean.setVesselEndorsementDetailDetentionEBean(list);
					    }
		     
				//--------------------- recurr Detention Starts------------------------------------------------------------------------------------------------------------------- 	
						
						if (detenBean.getVesselEndorsementDetailDetentionDODEBean() == null) 
						{
							ArrayList vesselEndorsementDetailDetentionDODlist=(ArrayList)request.getSession().getAttribute("DETENTIONDODLIST");
							for(int k=0;vesselEndorsementDetailDetentionDODlist!=null && k< vesselEndorsementDetailDetentionDODlist.size();j++)
							{
								VesselEndorsementDetailDetentionDODEBean detenDODBean = (VesselEndorsementDetailDetentionDODEBean)vesselEndorsementDetailDetentionDODlist.get(k);
								String recurrserviceReqId = detenDODBean.getActual_serv_id();
								String detencd= detenDODBean.getDeten_chrg_cd();
								if(detenDODBean.getActual_serv_id().equals(recurrserviceReqId) && detenBean.getDeten_chrg_cd().equals(detencd) )
								{
									 ArrayList<VesselEndorsementDetailDetentionDODEBean> list = new ArrayList<VesselEndorsementDetailDetentionDODEBean>();
								     list.add(detenDODBean);
								     detenBean.setVesselEndorsementDetailDetentionDODEBean(list);
							    }
							}
						}
						
					//--------------------- recurr Detention ends------------------------------------------------------------------------------------------------------------------- 	
					}
				} */
			//--------------------- Detention ends---------------------------------------------------------------------------------------------------------------------------------- 	
			}
	    }
		//--------------------- Detail ends-------------------------------------------------------------------------------------------------------------------------------------
		
		bean.setVesselEndorsementDetailEBean(VesselEndorsementDetailList);
		
		
		
		
		/********************************
		 * MULTI ENTRY END
		 *********************************/			
		ControllerUtil.setAuditInfo(request, bean);
		
		//===========================================================================================================================================================
			
				ArrayList VesselAssessedDetailList = ControllerUtil.multiEntryCollectAll("VesselEndr_grid_id",request);// M.E. ************************
				Object[] param={bean,VesselAssessedDetailList};
				
		//============================================================================================================================================================
		Object ret = objLocalRemote.add(param);
		String cfs=((String[])ret)[2];
		if (((String[])ret)[0].equals("success"))
		{	
			
			if(servicekey.equals("vs.serviceType.berthHire"))//1
			{
				String msg=((Object[]) ret)[1]+" :Berth Hire Endorsement Added Successfully \n"+cfs;
			     response.sendRedirect(
					   "EndorsementAction?task=berthHireShow&msg="+msg+" "); return null;
			}
			else
				if(servicekey.equals("vs.serviceType.anchorage"))//2
				{	
					String msg=((Object[]) ret)[1]+" :Anchorage Endorsement Added Successfully \n"+cfs;
				 response.sendRedirect(
						   "EndorsementAction?task=anchorageOperationShow&msg="+msg+" "); return null;
				}
				else
					if(servicekey.equals("vs.serviceType.pilotage"))//3
					{
						String msg=((Object[]) ret)[1]+" :Pilotage Endorsement Added Successfully \n"+cfs;
					     response.sendRedirect(
							   "EndorsementAction?task=pilotageShow&msg="+msg+" "); return null;
					}
					else
						if(servicekey.equals("vs.serviceType.portDues"))//4
						{
							String msg=((Object[]) ret)[1]+" :Port Dues Endorsement Added Successfully \n"+cfs;
						 response.sendRedirect(
								   "EndorsementAction?task=portDuesShow&msg="+msg+" "); return null;
						}
						else
							if(servicekey.equals("vs.serviceType.tugHire"))//5
							{	
								String msg=((Object[]) ret)[1]+" :Tug Hire Endorsement Added Successfully \n"+cfs;
							 response.sendRedirect(
									   "EndorsementAction?task=tugHireShow&msg="+msg+" "); return null;
							} 
							else
								if(servicekey.equals("vs.serviceType.waterSupply"))//6
								{
									String msg=((Object[]) ret)[1]+" :Water Supply Endorsement Added Successfully \n"+cfs;
								 response.sendRedirect(
										   "EndorsementAction?task=waterSupplyShow&msg="+msg+" "); return null;
								} 
								else
									if(servicekey.equals("vs.serviceType.MiscPilotage"))//7
									{	
										String msg=((Object[]) ret)[1]+" :Miscelleneous Pilotage Endorsement Added Successfully \n"+cfs;
									 response.sendRedirect(
											   "EndorsementAction?task=miscPilotageShow&msg="+msg+" "); return null;
									}
									else
										{
										   ControllerUtil.setPageSuccessMessage(request,
												   ((Object[]) ret)[1]+" :Lighterage Operation Endorsement Added Successfully \n"+cfs);
										  ControllerUtil.multiEntryClean(request);
										  ((VesselEndorsementAction) actn).setBean(null);
											ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
											return show(request,response,actn); // Forward name
										}
		
		} else {
			
			if(servicekey.equals("vs.serviceType.berthHire"))//1
			{
				String errmsg="Error: "+((Object[]) ret)[1];
			     response.sendRedirect(
					   "EndorsementAction?task=berthHireShow&errmsg="+errmsg+" "); return null;
			}
			else
				if(servicekey.equals("vs.serviceType.anchorage"))//2
				{	
					String errmsg="Error: "+((Object[]) ret)[1];
				 response.sendRedirect(
						   "EndorsementAction?task=anchorageOperationShow&errmsg="+errmsg+" "); return null;
				}
				else
					if(servicekey.equals("vs.serviceType.pilotage"))//3
					{
						String errmsg="Error: "+((Object[]) ret)[1];
					     response.sendRedirect(
							   "EndorsementAction?task=pilotageShow&errmsg="+errmsg+" "); return null;
					}
					else
						if(servicekey.equals("vs.serviceType.portDues"))//4
						{
							String errmsg="Error: "+((Object[]) ret)[1];
						 response.sendRedirect(
								   "EndorsementAction?task=portDuesShow&errmsg="+errmsg+" "); return null;
						}
						else
							if(servicekey.equals("vs.serviceType.tugHire"))//5
							{	
								String errmsg="Error: "+((Object[]) ret)[1];
							 response.sendRedirect(
									   "EndorsementAction?task=tugHireShow&errmsg="+errmsg+" "); return null;
							} 
							else
								if(servicekey.equals("vs.serviceType.waterSupply"))//6
								{
									String errmsg="Error: "+((Object[]) ret)[1];
								 response.sendRedirect(
										   "EndorsementAction?task=waterSupplyShow&errmsg="+errmsg+" "); return null;
								} 
								else
									if(servicekey.equals("vs.serviceType.MiscPilotage"))//7
									{	
										String errmsg="Error: "+((Object[]) ret)[1];
									 response.sendRedirect(
											   "EndorsementAction?task=miscPilotageShow&errmsg="+errmsg+" "); return null;
									}
									else{
										 ControllerUtil.setPageErrorMessage(request, "Error:"
												+ ((Object[]) ret)[1]);
									}
			
			//ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
		}
		ControllerUtil.multiEntryClean(request);
		((VesselEndorsementAction) actn).setBean(null);
		ControllerUtil.setPageName(request, LIGHTERAGE_SHOW_PAGE_NAME);
		return show(request,response,actn); // Forward name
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
	
	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
	//	DecimalFormat decim = new DecimalFormat("#0.00");
		String strPK = (String) request.getParameter("pk");
//		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length > 0)
//		{
//			int i = 0;
//			while (stPkValues.hasMoreTokens())
//				pkValArry[i++] = stPkValues.nextToken();
//		}
			
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		VesselEndorsementEBean ret = (VesselEndorsementEBean) objLocalRemote.getByPK(strPK);
		
//		if(ret.getVessel_cancel()!=null) //Priyanka added
//		{
//			if(ret.getVessel_cancel().equals("Y"))
//			{
//				ret.setVessel_cancel("true");
//			}
//			else if(ret.getVessel_cancel().equals("N"))
//			{
//				ret.setVessel_cancel("false");
//			}
//		request.getSession().setAttribute(ret.getVessel_cancel(), "Value");
//		}
		
		String  total= ret.getTotal_bill_due_amt();
		String addl =ret.getAddl_pay_amt();
		String refund = ret.getRefund_amt();
		String assessedAmt =ret.getTotal_assessed_amt();
		
		 if(assessedAmt==null)
	  	  {
	  		  ret.setTotal_assessed_amt("0");
	  	  }
	  	  else
	  	  {
	  		  ret.setTotal_assessed_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(assessedAmt));
	  	  }
		 if(addl==null)
	  	  {
	  		  ret.setAddl_pay_amt("0");
	  	  }
	  	  else
	  	  {
	  		  ret.setAddl_pay_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(addl));
	  	  }
			
		 if(refund==null)
	  	  {
	  		  ret.setRefund_amt("0");
	  	  }
	  	  else
	  	  {
	  		  ret.setRefund_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(refund));
	  	  }
		
  	  
  	  if(total==null)
  	  {
  		  ret.setTotal_bill_due_amt("0");
  	  }
  	  else
  	  {
  		  ret.setTotal_bill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(total));
  	  }
		
		if (actn != null)
		{
			((VesselEndorsementAction) actn).setBean(ret);			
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
			ret.setVoyagestatus("C");
			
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
			String rate=retn[5].toString();
				
			if(rate.trim().equals(""))
			{
				 ret.setExchangerate("0");
				// ret.setExchange_sl_no("0.00");
			}	
			else
			{
				ret.setExchangerate(controller.util.ControllerUtil.formatLakh(Double.parseDouble(rate)));
			   // ret.setExchange_sl_no(decim.format(Double.parseDouble(rate)));
			} 
			ret.setExchange_sl_no(controller.util.ControllerUtil.formatLakh(Double.parseDouble(ret.getExchange_sl_no())));
			ret.setBerthCode(retn[6].toString());	
			
           Object[] retnn=(Object[]) objLocalRemote.covertedAgentDatePrevAnchDtStatus(vesselNo);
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
            		//	ret.setAgent("");
            			ret.setMv_mt_flag("");
            			ret.setVesseltype("");
            			//ret.setGrt("");
            			ret.setNrt("");
            			ret.setLoa("");
            			ret.setVoyagestatus("C");
                	}
                	else
                	{
                		ret.setVessel_name(obj[0].toString());
            			ret.setMv_mt_flag(obj[1].toString());
            		//	ret.setAgent(obj[2].toString());
            			ret.setVesseltype(obj[3].toString());
            			//ret.setGrt(obj[4].toString());
            			ret.setNrt(obj[4].toString());
            			ret.setLoa(obj[5].toString());
            			ret.setVoyagestatus(obj[6].toString());
                	}
                	
                }

				
		}
		String extn="";
		ArrayList vesselEndorsementDetailList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getVesselEndorsementDetailEBean().toArray(), VesselEndorsementDetailEBean.class.getName());
		for(int j=0;vesselEndorsementDetailList!=null && j<vesselEndorsementDetailList.size();j++)
		{
			VesselEndorsementDetailEBean vadEBean = ( VesselEndorsementDetailEBean)vesselEndorsementDetailList.get(j);
			
			extn= vadEBean.getBill_endr_no().substring(11);
			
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
//						String rate = (String)objLocalRemote.getRate(ratecd, bean.getVoyagestatus(),vadEBean.getActual_serv_id());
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
				Object[] param1 ={bean.getVessel_no(),vadEBean.getActual_serv_id()};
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
				ArrayList vesselEndorsementDODExemplist=(ArrayList)request.getSession().getAttribute("EXEMPDODENDRLIST");
				ArrayList<String[]> exempCdList = new ArrayList<String[]>();
				if(vesselEndorsementDODExemplist!=null )
				{
					if(vesselEndorsementDODExemplist.size()!=0 )
					{
						for(int i=0;vesselEndorsementDODExemplist!=null && i< vesselEndorsementDODExemplist.size();i++)
						{
							VesselEndorsementDetailExemptionEBean vadExempEBean =  (VesselEndorsementDetailExemptionEBean)vesselEndorsementDODExemplist.get(i);
							String exempCd =vadExempEBean.getExem_rate_cd(); 
							String serviceReqId =vadExempEBean.getActual_serv_id();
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
						
						String serviceReqId = vadEBean.getActual_serv_id();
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
		
		ret.setVesselEndorsementDetailEBean(null);
		
		
		
		ArrayList<VesselEndorsementDetailEBean> detaillist = new ArrayList<VesselEndorsementDetailEBean>();
		if(vesselEndorsementDetailList != null)
		{
			for(int i = 0; i < vesselEndorsementDetailList.size(); i++)
			{
				VesselEndorsementDetailEBean vesselEndorsementDetailEBean = (VesselEndorsementDetailEBean)vesselEndorsementDetailList.get(i);
				String endrNo =vesselEndorsementDetailEBean.getBill_endr_no();
				String endrSlNo=vesselEndorsementDetailEBean.getEndr_sl_no();
			     
				String basicAmt=      vesselEndorsementDetailEBean.getBasic_amt();
				String exemptionAmt=  vesselEndorsementDetailEBean.getExmp_amt();
				String levyAmt=       vesselEndorsementDetailEBean.getLevy_amt();
				String cancelAmt=     vesselEndorsementDetailEBean.getCancel_amt();
				String billamt=         vesselEndorsementDetailEBean.getBill_amt();
				String paidAmt=       vesselEndorsementDetailEBean.getBill_paid_amt();
				String dueAmt=		  vesselEndorsementDetailEBean.getBill_due_amt();
				String dlevy=vesselEndorsementDetailEBean.getDredging_levy();	
				String eduCess=vesselEndorsementDetailEBean.getEdu_cess();
				String hEduCess=vesselEndorsementDetailEBean.getH_edu_cess();
				String serviceTax=vesselEndorsementDetailEBean.getService_tax();
				String tds=vesselEndorsementDetailEBean.getTds();
				String notUtilizeAmt= vesselEndorsementDetailEBean.getNot_util_amt();
				String dredgingLevy = vesselEndorsementDetailEBean.getDredging_levy();
				String Ousting_prio_chrg = vesselEndorsementDetailEBean.getOusting_prio_chrg();
				String trd_exemption=vesselEndorsementDetailEBean.getTrade_notice_exmp_amt();
				String detentionAmt = vesselEndorsementDetailEBean.getDetention_amt();
				
				String param[]={endrNo,endrSlNo};
				Object[] retnn =(Object[])objLocalRemote.getHourBasicTankarCranageAddlForEdit(param);
				
				vesselEndorsementDetailEBean.setHour(retnn[0].toString());
				vesselEndorsementDetailEBean.setBasic_amount(controller.util.ControllerUtil.formatLakh(Double.parseDouble(retnn[1].toString())));
				vesselEndorsementDetailEBean.setTanker_charge(controller.util.ControllerUtil.formatLakh(Double.parseDouble(retnn[2].toString())));
				vesselEndorsementDetailEBean.setCranage_charges(controller.util.ControllerUtil.formatLakh(Double.parseDouble(retnn[3].toString())));
				vesselEndorsementDetailEBean.setAddl_charges(controller.util.ControllerUtil.formatLakh(Double.parseDouble(retnn[4].toString())));
				
				
				if(serviceTax==null && eduCess==null && hEduCess==null )
				{
					vesselEndorsementDetailEBean.setTot_service_tax("0");
				}
				else
				{
					if(serviceTax==null) serviceTax="0";if(eduCess==null) eduCess="0";if(hEduCess==null) hEduCess="0";
					Double totSerTax=Double.parseDouble(serviceTax)+Double.parseDouble(eduCess)+Double.parseDouble(hEduCess);
					vesselEndorsementDetailEBean.setTot_service_tax(controller.util.ControllerUtil.formatLakh(totSerTax));
				}
				
				if(detentionAmt==null)
				{
					vesselEndorsementDetailEBean.setDetention_amt("0");
				}	
				else
				{
					vesselEndorsementDetailEBean.setDetention_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(detentionAmt)));
				}					
		
				
				
				if(trd_exemption==null)
				{
					vesselEndorsementDetailEBean.setTrade_notice_exmp_amt("0");
				}	
				else
				{
					vesselEndorsementDetailEBean.setTrade_notice_exmp_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(trd_exemption)));
				}					
		
				if(dredgingLevy==null)
				{
					vesselEndorsementDetailEBean.setDredging_levy("0");
				}	
				else
				{
					vesselEndorsementDetailEBean.setDredging_levy(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vesselEndorsementDetailEBean.getDredging_levy())));
				}
				
				if(Ousting_prio_chrg==null)
				{
					vesselEndorsementDetailEBean.setOusting_prio_chrg("0");
				}	
				else
				{
					vesselEndorsementDetailEBean.setOusting_prio_chrg(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vesselEndorsementDetailEBean.getOusting_prio_chrg())));
				}
				
				if(notUtilizeAmt==null)
				{
					vesselEndorsementDetailEBean.setNot_util_amt("0");
				}	
				else
				{
					vesselEndorsementDetailEBean.setNot_util_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vesselEndorsementDetailEBean.getNot_util_amt())));
				}
										
				if(tds==null)
				{
					vesselEndorsementDetailEBean.setTds("0");
				}	
				else
				{
					vesselEndorsementDetailEBean.setTds(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vesselEndorsementDetailEBean.getTds())));
				}
				if(serviceTax==null)
				{
					vesselEndorsementDetailEBean.setService_tax("0");
				}	
				else
				{
					vesselEndorsementDetailEBean.setService_tax(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vesselEndorsementDetailEBean.getService_tax())));
				}
				
				if(hEduCess==null)
				{
					vesselEndorsementDetailEBean.setH_edu_cess("0");	
				}
				else
				{
					vesselEndorsementDetailEBean.setH_edu_cess(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vesselEndorsementDetailEBean.getH_edu_cess())));
				}
				
				if(eduCess==null)
				{
					vesselEndorsementDetailEBean.setEdu_cess("0");
				}
				else
				{
					vesselEndorsementDetailEBean.setEdu_cess(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vesselEndorsementDetailEBean.getEdu_cess())));
				}
				
				if(dlevy==null)
				{
					vesselEndorsementDetailEBean.setDredging_levy("0");
				}
				else
				{
					vesselEndorsementDetailEBean.setDredging_levy(vesselEndorsementDetailEBean.getDredging_levy());
				}
				
				if(basicAmt==null)
				{
					vesselEndorsementDetailEBean.setBasic_amt("0");
				}
				else
				{
					vesselEndorsementDetailEBean.setBasic_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(basicAmt)));
				}
				
				
			    if(exemptionAmt==null)
				{
			    	vesselEndorsementDetailEBean.setExmp_amt("0");
				}
			    else
				{
			    	vesselEndorsementDetailEBean.setExmp_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(exemptionAmt)));
				}
			    
			    if(levyAmt==null)
				{
			    	vesselEndorsementDetailEBean.setLevy_amt("0");
				}
			    else
				{
			    	vesselEndorsementDetailEBean.setLevy_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(levyAmt)));
				}
			    
				 if(cancelAmt==null)
				{
					 vesselEndorsementDetailEBean.setCancel_amt("0");
				}
				 else
					{
					 vesselEndorsementDetailEBean.setCancel_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(cancelAmt)));
					} 
				 
				 if(billamt==null)
				{
					 vesselEndorsementDetailEBean.setBill_amt("0");
				}
				 else
					{
					 vesselEndorsementDetailEBean.setBill_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(billamt)));
					}
				 
				 if(paidAmt==null)
				{
					 vesselEndorsementDetailEBean.setBill_paid_amt("0");
				}
				 else
					{
					 vesselEndorsementDetailEBean.setBill_paid_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(paidAmt)));
					}
				 
			     if(dueAmt==null)
				{
			    	 vesselEndorsementDetailEBean.setBill_due_amt("0");
				}
			     else
					{
			    	 vesselEndorsementDetailEBean.setBill_due_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(dueAmt)));
					}
			     
			     
				detaillist.add(vesselEndorsementDetailEBean);
				ArrayList LevyDODList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(vesselEndorsementDetailEBean.getVesselEndorsementDetaiLevyEBean().toArray(), VesselEndorsementDetaiLevyEBean.class.getName());
				for(int j=0;LevyDODList!=null && j<LevyDODList.size();j++)
				{
					VesselEndorsementDetaiLevyEBean levyBean = (VesselEndorsementDetaiLevyEBean)LevyDODList.get(j);
					String serviceReqId = vesselEndorsementDetailEBean.getActual_serv_id();
					String levycd = levyBean.getLevy_cd();
					if(levycd==null)
					{
						levyBean.setLevy_detail("");
					}
					else{
							String levydetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(levycd, 2);
							levyBean.setLevy_detail(levydetail);
							
					}
					
					if(levyBean.getActual_serv_id().equals(serviceReqId))
					{
						vesselEndorsementDetailEBean.setVesselEndorsementDetaiLevyEBean(LevyDODList);
				    }
				}
		
		}
//			
//			for(int i = 0; i < vesselAssessmentDetailList.size(); i++)
//			{
//				VesselAssessmentDetailEBean vesselAssessmentDetailEBean = (VesselAssessmentDetailEBean)vesselAssessmentDetailList.get(i);
//			
//			
//				ArrayList ExemptionDODList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(vesselAssessmentDetailEBean.getVesselAssessmentDetailExemptionEBean().toArray(), VesselAssessmentDetailExemptionEBean.class.getName());
//				vesselAssessmentDetailEBean.setVesselAssessmentDetailExemptionEBean(ExemptionDODList);
//			}
		}
		
		//Added for GST Implementation 	
		String endrDate = ModelUtil.dateYYYYToString(bean.getBill_endr_dt());
		System.out.println("assessDate********"+endrDate);
		request.getSession().setAttribute("ENDR_DT", endrDate);
		//GST Implementation 
		
		if (ret != null) {
					
					
					        ControllerUtil.setShowPageGridData(request,"VesselEndorsementDetail_grid_id",detaillist,VesselEndorsementDetailEBean.class.getName());
					
				         }
		ControllerUtil.multiEntryArrangeAll("VesselEndorsementDetail_grid_id", request, detaillist,actn);// M.E. ************************
		
        ArrayList<VesselEndorsementEBean> cargolist= (ArrayList<VesselEndorsementEBean>) objLocalRemote.forCargoList(bean.getCalinv_vcn());
		
		if (cargolist != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselEndorsementEBean.class.getName());
			
		}	
		ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
		
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		
		//===========================================================================================================================================================			
		 if(extn.equals("BHE")  )
          {	
				String parameters[]={ret.getVessel_no(),ret.getParty_cd(),"%BHC",ret.getBill_endr_no()};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailListView(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
          }
		 else if(extn.equals("ANE")  )
          {	
				String parameters[]={ret.getVessel_no(),ret.getParty_cd(),"%ANC",ret.getBill_endr_no()};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailListView(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
          }
		 else if(extn.equals("PLE")  )
          {	
				String parameters[]={ret.getVessel_no(),ret.getParty_cd(),"%PLT",ret.getBill_endr_no()};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailListView(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
          }
		 else if(extn.equals("PDE")  )
          {	
				String parameters[]={ret.getVessel_no(),ret.getParty_cd(),"%PDS",ret.getBill_endr_no()};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailListView(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
          }
		 else if(extn.equals("TGE")  )
          {	
				String parameters[]={ret.getVessel_no(),ret.getParty_cd(),"%TUG",ret.getBill_endr_no()};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailListView(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
          } 
		 else if(extn.equals("WTE")) 
          {	
				String parameters[]={ret.getVessel_no(),ret.getParty_cd(),"%WTS",ret.getBill_endr_no()};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailListView(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
          }
		 else if(extn.equals("POE"))  
          {	
				String parameters[]={ret.getVessel_no(),ret.getParty_cd(),"%PLO",ret.getBill_endr_no()};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailListView(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
          } 
		 else   
        {	
				String parameters[]={ret.getVessel_no(),ret.getParty_cd(),"%LGT",ret.getBill_endr_no()};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailListView(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
        } 
		
		 if(extn.equals("BHE")  )
         {
				ControllerUtil.setPageName(request, "Vessel.Transaction.Berth Hire Endorsement.View");
         	
         }else if(extn.equals("ANE"))
         {
         	ControllerUtil.setPageName(request, "Vessel.Transaction.Anchorage Endorsement.View");
         	
         }else
         	if(extn.equals("PLE")  )
             {
             	
         		ControllerUtil.setPageName(request, "Vessel.Transaction.Pilotage Endorsement.View");
             }
         	else
	                if(extn.equals("PDE")  )
	                {
	                	ControllerUtil.setPageName(request, "Vessel.Transaction.Port Dues Endorsement.View");
	                	
	                }else
	                	if(extn.equals("TGE")  )
		                {
	                		ControllerUtil.setPageName(request, "Vessel.Transaction.Tug Hire Endorsement.View");
		                	
		                }else
		                	if(extn.equals("WTE")  )
			                {
		                		ControllerUtil.setPageName(request,"Vessel.Transaction.Water Supply Endorsement.View");
			                	
			                }else
			                	if(extn.equals("POE")  )
				                {
			                		ControllerUtil.setPageName(request,"Vessel.Transaction.Miscelleneous Pilotage Endorsement.View");
				                	
				                }else
		 						   ControllerUtil.setPageName(request, LIGHTERAGE_EDIT_PAGE_NAME);
		 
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
			bean = ((VesselEndorsementAction) actn).getBean();
		}
		
		VesselEndorsementEBean oldBean = (VesselEndorsementEBean) objLocalRemote.getByPK(bean.getBill_endr_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);	
		/********************************
		 * MULTI ENTRY START
		 *********************************/
			
//		String vessel_cancel =(String)request.getSession().getAttribute("Value");
//		System.out.println("vessel_cancel :"+vessel_cancel);
//		bean.setVessel_cancel(vessel_cancel);
				
		ArrayList VesselEndorsementDetailList = ControllerUtil.multiEntryCollectAll("VesselEndorsementDetail_grid_id",request);// M.E. ************************
		if( VesselEndorsementDetailList.size()!=0)
		{
			for(int i=0; i<VesselEndorsementDetailList.size();i++)
			{
				VesselEndorsementDetailEBean vadBean =(VesselEndorsementDetailEBean)VesselEndorsementDetailList.get(i);
				if(vadBean.getPort_conv_flagDesc().equals("No"))
				{
					vadBean.setPort_conv_flag("N");
			}
				else if(vadBean.getPort_conv_flagDesc().equals("Yes"))
				{
					vadBean.setPort_conv_flag("Y");
				}
				if(vadBean.getServicekey().equals("vs.serviceType.tugHire")|| vadBean.getServicekey().equals("vs.serviceType.berthHire")||vadBean.getServicekey().equals("vs.serviceType.pilotage")||vadBean.getServicekey().equals("vs.serviceType.shifting")||vadBean.getServicekey().equals("vs.serviceType.portDues"))
				{
						ArrayList LevyDODList= (ArrayList)ModelUtil.getArrayListFromPersistanceBag(vadBean.getVesselEndorsementDetaiLevyEBean().toArray(), VesselEndorsementDetaiLevyEBean.class.getName());
						for(int j=0;LevyDODList!=null && j<LevyDODList.size();j++)
						{
							VesselEndorsementDetaiLevyEBean levyBean = (VesselEndorsementDetaiLevyEBean)LevyDODList.get(j);
							String serviceReqId = vadBean.getActual_serv_id();
							if(levyBean.getActual_serv_id().equals(serviceReqId))
						{
								levyBean.setModified_by(bean.getModified_by());
								levyBean.setModified_on(bean.getModified_on());
								levyBean.setTerms_condt_cd(vadBean.getTerms_condt_cd());
								levyBean.setLevy_remarks(vadBean.getDtl_remarks());
								vadBean.setVesselEndorsementDetaiLevyEBean(LevyDODList);
						    }
						}
					}		
			}
				
		}
			
	
		bean.setVesselEndorsementDetailEBean(VesselEndorsementDetailList);
	
	//---------------------------------------------------------------------------------
		
		
			
		
		/********************************
	       * MULTI ENTRY END
		 *********************************/			
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageName(request, LIGHTERAGE_SHOW_PAGE_NAME);
			 ControllerUtil.setPageSuccessMessage(request,
						"Vessel Endorsement Modified Successfully");
		}
		else
		{		
		ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		ControllerUtil.setPageName(request, LIGHTERAGE_EDIT_PAGE_NAME);
		}
		
		
		return show(request, response, actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselEndorsementDetailOnAddPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Vessel Endorsement Detail Tab of Add Page.
	*
    ********************************************************************/
	
	public String onOkClickForVesselEndorsementDetailOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"add");
		
		detailBean = ((VesselEndorsementAction) actn).getDetailBean();
		String service_cd = detailBean.getServicekey();
		 if(service_cd.equals("vs.serviceType.berthHire")  )
        {
				ControllerUtil.setPageName(request, "Vessel.Transaction.Berth Hire Endorsement.Calculate");
        	
        }else if(service_cd.equals("vs.serviceType.anchorage"))
        {
        	ControllerUtil.setPageName(request, "Vessel.Transaction.Anchorage Endorsement.Calculate");
        	
        }else
        	if(service_cd.equals("vs.serviceType.pilotage")  )
            {
            	
        		ControllerUtil.setPageName(request, "Vessel.Transaction.Pilotage Endorsement.Calculate");
            }
        	else
	                if(service_cd.equals("vs.serviceType.portDues")  )
	                {
	                	ControllerUtil.setPageName(request, "Vessel.Transaction.Port Dues Endorsement.Calculate");
	                	
	                }else
	                	if(service_cd.equals("vs.serviceType.tugHire")  )
		                {
	                		ControllerUtil.setPageName(request, "Vessel.Transaction.Tug Hire Endorsement.Calculate");
		                	
		                }else
		                	if(service_cd.equals("vs.serviceType.waterSupply")  )
			                {
		                		ControllerUtil.setPageName(request,"Vessel.Transaction.Water Supply Endorsement.Calculate");
			                	
			                }else
			                	if(service_cd.equals("vs.serviceType.MiscPilotage")  )
				                {
			                		ControllerUtil.setPageName(request,"Vessel.Transaction.Miscelleneous Pilotage Endorsement.Calculate");
				                	
				                }
			                	else{
		                               ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
			                	    }  
		String ret = onOkClickForVesselEndorsementDetails(request,response,actn);
	//	ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		return ret;
		
	}	

	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselEndorsementDetailOnEditPage
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				On OK button Clicked on Vessel Endorsement Detail Tab Detail  Tab of Edit Page.
	*
	********************************************************************/
	
	public String onOkClickForVesselEndorsementDetailOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		
		detailBean = ((VesselEndorsementAction) actn).getDetailBean();
		String service_cd = detailBean.getServicekey();
		 if(service_cd.equals("vs.serviceType.berthHire")  )
        {
				ControllerUtil.setPageName(request, "Vessel.Transaction.Berth Hire Endorsement.View");
        	
        }else if(service_cd.equals("vs.serviceType.anchorage"))
        {
        	ControllerUtil.setPageName(request, "Vessel.Transaction.Anchorage Endorsement.View");
        	
        }else
        	if(service_cd.equals("vs.serviceType.pilotage")  )
            {
            	
        		ControllerUtil.setPageName(request, "Vessel.Transaction.Pilotage Endorsement.View");
            }
        	else
	                if(service_cd.equals("vs.serviceType.portDues")  )
	                {
	                	ControllerUtil.setPageName(request, "Vessel.Transaction.Port Dues Endorsement.View");
	                	
	                }else
	                	if(service_cd.equals("vs.serviceType.tugHire")  )
		                {
	                		ControllerUtil.setPageName(request, "Vessel.Transaction.Tug Hire Endorsement.View");
		                	
		                }else
		                	if(service_cd.equals("vs.serviceType.waterSupply")  )
			                {
		                		ControllerUtil.setPageName(request,"Vessel.Transaction.Water Supply Endorsement.View");
			                	
			                }else
			                	if(service_cd.equals("vs.serviceType.MiscPilotage")  )
				                {
			                		ControllerUtil.setPageName(request,"Vessel.Transaction.Miscelleneous Pilotage Endorsement.View");
				                	
				                }
			                	else{
		                               ControllerUtil.setPageName(request, LIGHTERAGE_EDIT_PAGE_NAME);
			                	    }  
		 String ret = onOkClickForVesselEndorsementDetails(request,response,actn);
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		return ret;
		
	}
	/*********************************************************************
	*
	* Method Name:			onOkClickForVesselEndorsementDetails
	* Date of Creation:		19-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				It is a common method for onOkClickForVesselEndorsementDetailOnAddPage() and onOkClickForVesselEndorsementDetailOnEditPage() method for Add and Edit page respectively.
	*
	********************************************************************/
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	private String onOkClickForVesselEndorsementDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		
		
		bean = ((VesselEndorsementAction) actn).getBean();
		detailBean = ((VesselEndorsementAction) actn).getDetailBean();
		/*ArrayList<VesselEndorsementDetailEBean> retnn1= ControllerUtil.multiEntryCollectAll("VesselEndorsementDetail_grid_id",request);// M.E. ************************
		for(int i=0;retnn1!=null& i<retnn1.size();i++)
		{	
			VesselEndorsementDetailEBean dbean = retnn1.get(i);
			if(dbean.getActual_serv_id().equals(detailBean.getActual_serv_id()) && dbean.getSrl_no().equals(detailBean.getSrl_no()) )
			{
				detailBean.setHour(dbean.getHour());
				detailBean.setBasic_amount(controller.util.ControllerUtil.formatLakh(Double.parseDouble(dbean.getBasic_amount())));
				detailBean.setTanker_charge(controller.util.ControllerUtil.formatLakh(Double.parseDouble(dbean.getTanker_charge())));
				detailBean.setCranage_charges(controller.util.ControllerUtil.formatLakh(Double.parseDouble(dbean.getCranage_charges())));
				detailBean.setAddl_charges(controller.util.ControllerUtil.formatLakh(Double.parseDouble(dbean.getAddl_charges())));
			}
		}*/
		ArrayList<VesselEndorsementEBean> cargolist= (ArrayList<VesselEndorsementEBean>) objLocalRemote.forCargoList(bean.getCalinv_vcn());
		if (cargolist != null) 
		{		
		
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselEndorsementEBean.class.getName());
			
		}	
		ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
		
        String service_cd = detailBean.getServicekey();
		
		//===========================================================================================================================================================			
		 if(service_cd.equals("vs.serviceType.berthHire")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%BHC"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.anchorage")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%ANC"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.pilotage")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%PLT"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.portDues")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%PDS"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.tugHire")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%TUG"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           } 
		 else if(service_cd.equals("vs.serviceType.waterSupply")) 
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%WTS"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.MiscPilotage"))  
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%PLO"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           } 
		 else   
         {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%LGT"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
         } 
//===========================================================================================================================================================
		 String vTask = (String) request.getParameter("task");
		 if(vTask.equals("onOkClickForVesselEndorsementDetailOnEditPage"))
		 {
		   ArrayList Detaillist = ControllerUtil.multiEntryCollectAll("VesselEndorsementDetail_grid_id",request);// M.E. ************************
			if (Detaillist != null) 
			{
				
				ControllerUtil.setShowPageGridData(request,"VesselEndorsementDetail_grid_id",Detaillist,VesselEndorsementDetailEBean.class.getName());
									
			}	
			ControllerUtil.multiEntryArrangeAll("VesselEndorsementDetail_grid_id", request, Detaillist,actn);// M.E. ************************
		
		 }else{	 
		    String[] otherGridIds = null;
			String[] otherEBeans = null;
				
			ControllerUtil.multiEntryAddEdit(actn,detailBean,"VesselEndorsementDetail_grid_id",request,
					VesselEndorsementDetailEBean.class.getName(),null,otherGridIds,otherEBeans);// M.E.
		 }
                  
		    ((VesselEndorsementAction) actn).setDetailBean(null);
			VesselEndorsementDetailEBean dtlBean = new VesselEndorsementDetailEBean();
			dtlBean.setServicekey(service_cd);
			((VesselEndorsementAction) actn).setDetailBean(dtlBean);
			ControllerUtil.setActiveTag(request, "0");
		
		
		
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForVesselEndorsementDetailsEdit
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
	public String onGridClickForVesselEndorsementDetailsEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	ControllerUtil.multiEntrySetForward(request,"edit");
		
		
		 String ret = onGridClickForVesselEndorsementDetails(request,response,actn);
		 detailBean = ((VesselEndorsementAction) actn).getDetailBean();
			String service_cd = detailBean.getServicekey();
			System.out.println("service_cd :" +service_cd);
			 if(service_cd.equals("vs.serviceType.berthHire")  )
	        {
					ControllerUtil.setPageName(request, "Vessel.Transaction.Berth Hire Endorsement.View");
	        	
	        }else if(service_cd.equals("vs.serviceType.anchorage"))
	        {
	        	ControllerUtil.setPageName(request, "Vessel.Transaction.Anchorage Endorsement.View");
	        	
	        }else
	        	if(service_cd.equals("vs.serviceType.pilotage")  )
	            {
	            	
	        		ControllerUtil.setPageName(request, "Vessel.Transaction.Pilotage Endorsement.View");
	            }
	        	else
		                if(service_cd.equals("vs.serviceType.portDues")  )
		                {
		                	ControllerUtil.setPageName(request, "Vessel.Transaction.Port Dues Endorsement.View");
		                	
		                }else
		                	if(service_cd.equals("vs.serviceType.tugHire")  )
			                {
		                		ControllerUtil.setPageName(request, "Vessel.Transaction.Tug Hire Endorsement.View");
			                	
			                }else
			                	if(service_cd.equals("vs.serviceType.waterSupply")  )
				                {
			                		ControllerUtil.setPageName(request,"Vessel.Transaction.Water Supply Endorsement.View");
				                	
				                }else
				                	if(service_cd.equals("vs.serviceType.MiscPilotage")  )
					                {
				                		ControllerUtil.setPageName(request,"Vessel.Transaction.Miscelleneous Pilotage Endorsement.View");
					                	
					                }
				                	else{
			                               ControllerUtil.setPageName(request, LIGHTERAGE_EDIT_PAGE_NAME);
				                	    }  
		 return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForVesselEndorsementDetailsAdd
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
	public String onGridClickForVesselEndorsementDetailsAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	ControllerUtil.multiEntrySetForward(request,"add");
	
	detailBean = ((VesselEndorsementAction) actn).getDetailBean();
	String service_cd = detailBean.getServicekey();
	 if(service_cd.equals("vs.serviceType.berthHire")  )
    {
			ControllerUtil.setPageName(request, "Vessel.Transaction.Berth Hire Endorsement.Calculate");
    	
    }else if(service_cd.equals("vs.serviceType.anchorage"))
    {
    	ControllerUtil.setPageName(request, "Vessel.Transaction.Anchorage Endorsement.Calculate");
    	
    }else
    	if(service_cd.equals("vs.serviceType.pilotage")  )
        {
        	
    		ControllerUtil.setPageName(request, "Vessel.Transaction.Pilotage Endorsement.Calculate");
        }
    	else
                if(service_cd.equals("vs.serviceType.portDues")  )
                {
                	ControllerUtil.setPageName(request, "Vessel.Transaction.Port Dues Endorsement.Calculate");
                	
                }else
                	if(service_cd.equals("vs.serviceType.tugHire")  )
	                {
                		ControllerUtil.setPageName(request, "Vessel.Transaction.Tug Hire Endorsement.Calculate");
	                	
	                }else
	                	if(service_cd.equals("vs.serviceType.waterSupply")  )
		                {
	                		ControllerUtil.setPageName(request,"Vessel.Transaction.Water Supply Endorsement.Calculate");
		                	
		                }else
		                	if(service_cd.equals("vs.serviceType.MiscPilotage")  )
			                {
		                		ControllerUtil.setPageName(request,"Vessel.Transaction.Miscelleneous Pilotage Endorsement.Calculate");
			                	
			                }
		                	else{
	                               ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
		                	    }  
	String ret = onGridClickForVesselEndorsementDetails(request,response,actn);
	return ret;
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForVesselEndorsementDetails
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	@SuppressWarnings("unchecked")
	public String onGridClickForVesselEndorsementDetails(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "enable");
//		ControllerUtil.multiEntryGet(actn, ((VesselEndorsementAction)actn).getDetailBean(), "VesselEndorsementDetail_grid_id", "bean", "detailBean", request);//SB:ME
		ControllerUtil.multiEntryGet(actn, ((VesselEndorsementAction)actn).getDetailBean(), "VesselEndorsementDetail_grid_id", "bean", "detailBean", request);//SB:ME
		ControllerUtil.setActiveTag(request, "0");
		@SuppressWarnings("unused")
		String strPKs = (String) request.getParameter("pk");
		ArrayList<VesselEndorsementEBean> cargolist= (ArrayList<VesselEndorsementEBean>) objLocalRemote.forCargoList(bean.getCalinv_vcn());
		if (cargolist != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselEndorsementEBean.class.getName());
			
		}	
		ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
		String service_cd = detailBean.getServicekey();
		
		//===========================================================================================================================================================			
		 if(service_cd.equals("vs.serviceType.berthHire")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%BHC"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.anchorage")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%ANC"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.pilotage")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%PLT"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.portDues")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%PDS"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.tugHire")  )
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%TUG"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           } 
		 else if(service_cd.equals("vs.serviceType.waterSupply")) 
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%WTS"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           }
		 else if(service_cd.equals("vs.serviceType.MiscPilotage"))  
           {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%PLO"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
           } 
		 else   
         {	
				String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%LGT"};
				Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
				ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
				if (assessedDetaillist != null) 
				{
					
					ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
					
				}	
				ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
         } 

		return ControllerUtil.multiEntryGetForward(request);//M.E.
		
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populateVesselEndorsementDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "static-access" })
	public String populateVesselEndorsementDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
			{
		       
				
		
		      //   DecimalFormat decim = new DecimalFormat("#0.00");
		         Double total =0.00;
		         BigDecimal finalTotal=new BigDecimal(total);
		         BigDecimal totalAmt= new BigDecimal(total);
		         String billDueAmt="";
		         String coldmove = "";
				 String berthtype ="";
				  
		         Object[] ob=null;
		
		            if (actn != null)
						{
							bean = ((VesselEndorsementAction) actn).getBean();
						}
		            
		            if (bean.getAgent() == null || bean.getAgent().equals("") ||bean.getAgent().length() <= 0 || bean.getAgent().equals(" ")) 
					{
						addFieldError("bean.agent","Paying Agent is required");
						return "add";
					}
		            
		            
		           String[] param={bean.getVessel_no(),bean.getParty_cd(),bean.getServicekey()};//bean.getCalinv_vcn();
						
						
					ob=(Object[]) objLocalRemote.populateVesselEndorsementDtl(param);
		//Priyanka Added
		 ArrayList<VesselEndorsementDetailStageEBean>vesselEndorsementDetaillist=null;	
		 ArrayList<VesselEndorsementDetaiLevyStageEBean>vesselEndorsementDetailLevylist=null;
		 ArrayList<VesselEndorsementDetailExemptionStageEBean>vesselEndorsementDetailExmpStageStagelist=null;
		 ArrayList<VesselEndorsementDetailDetentionStageEBean>vesselEndorsementDetailDntStageStagelist=null;
		 ArrayList<VesselEndorsementDetailDetentionDODStageEBean>vesselEndorsementDetailRecurrDntStageStagelist=null;
		
		 if(ob[0]!=null)
			 vesselEndorsementDetaillist=(ArrayList<VesselEndorsementDetailStageEBean>) ob[0];
		 
		 if(ob[1]!=null)
			 vesselEndorsementDetailLevylist=(ArrayList<VesselEndorsementDetaiLevyStageEBean>) ob[1];
		 
		 if(ob[2]!=null)
			 vesselEndorsementDetailExmpStageStagelist=(ArrayList<VesselEndorsementDetailExemptionStageEBean>) ob[2];
		 
		 if(ob[3]!=null)
			 vesselEndorsementDetailDntStageStagelist=(ArrayList<VesselEndorsementDetailDetentionStageEBean>) ob[3];
		 
		 if(ob[4]!=null)
			 vesselEndorsementDetailRecurrDntStageStagelist=(ArrayList<VesselEndorsementDetailDetentionDODStageEBean>) ob[4];
		 
		 String exchangerate=(String)ob[5];
		 
//Priyanka Commented				 
//					ArrayList<VesselEndorsementDetailStageEBean>vesselEndorsementDetaillist=(ArrayList<VesselEndorsementDetailStageEBean>) ob[0];
//					ArrayList<VesselEndorsementDetaiLevyStageEBean>vesselEndorsementDetailLevylist=(ArrayList<VesselEndorsementDetaiLevyStageEBean>) ob[1];
//					ArrayList<VesselEndorsementDetailExemptionStageEBean>vesselEndorsementDetailExmpStageStagelist=(ArrayList<VesselEndorsementDetailExemptionStageEBean>) ob[2];
//					ArrayList<VesselEndorsementDetailDetentionStageEBean>vesselEndorsementDetailDntStageStagelist=(ArrayList<VesselEndorsementDetailDetentionStageEBean>) ob[3];
//					ArrayList<VesselEndorsementDetailDetentionDODStageEBean>vesselEndorsementDetailRecurrDntStageStagelist=(ArrayList<VesselEndorsementDetailDetentionDODStageEBean>) ob[4];
					
					ArrayList<String[]> exempCdList = new ArrayList<String[]>();
					
					ArrayList<VesselEndorsementDetailEBean> Detaillist = new ArrayList<VesselEndorsementDetailEBean>();
					ArrayList<VesselEndorsementDetaiLevyEBean> DetailLevylist = new ArrayList<VesselEndorsementDetaiLevyEBean>();
					ArrayList<VesselEndorsementDetailExemptionEBean> DetailExemplist = new ArrayList<VesselEndorsementDetailExemptionEBean>();
					ArrayList<VesselEndorsementDetailDetentionEBean>DetailDetentionList=new ArrayList<VesselEndorsementDetailDetentionEBean>();
					ArrayList<VesselEndorsementDetailDetentionDODEBean>DetailRecurrList =new ArrayList<VesselEndorsementDetailDetentionDODEBean>();

					if(vesselEndorsementDetailExmpStageStagelist!=null )
					{
						if(vesselEndorsementDetailExmpStageStagelist.size()!=0 )
						{
							for(int i=0;vesselEndorsementDetailExmpStageStagelist!=null && i< vesselEndorsementDetailExmpStageStagelist.size();i++)
							{
								VesselEndorsementDetailExemptionStageEBean vedExempStageEBean =  (VesselEndorsementDetailExemptionStageEBean)vesselEndorsementDetailExmpStageStagelist.get(i);
								VesselEndorsementDetailExemptionEBean vedExempEBean = new VesselEndorsementDetailExemptionEBean();
														
								vedExempEBean.setExem_rate_cd(vedExempStageEBean.getExem_rate_cd());
								vedExempEBean.setExmp_amt(vedExempStageEBean.getExmp_amt());
								vedExempEBean.setExmp_remarks(vedExempStageEBean.getExmp_remarks());
								vedExempEBean.setTerms_condt_cd(vedExempStageEBean.getTerms_condt_cd());
								vedExempEBean.setRate_cd(vedExempStageEBean.getRate_cd());
								vedExempEBean.setActual_serv_id(vedExempStageEBean.getActual_serv_id());
								String exempCd =vedExempStageEBean.getExem_rate_cd(); 
								String serviceReqId =vedExempStageEBean.getActual_serv_id();
								String Param[]={exempCd,serviceReqId};
								exempCdList.add(Param);
								
								DetailExemplist.add(vedExempEBean);
							}
						}
					}
					
					request.getSession().setAttribute("EXEMPDODENDRLIST", DetailExemplist);
					
					if(vesselEndorsementDetailDntStageStagelist!=null )
					{
						if(vesselEndorsementDetailDntStageStagelist.size()!=0 )
						{
							for(int i=0;vesselEndorsementDetailDntStageStagelist!=null && i< vesselEndorsementDetailDntStageStagelist.size();i++)
							{
								VesselEndorsementDetailDetentionStageEBean vedDetenStageEBean =  (VesselEndorsementDetailDetentionStageEBean)vesselEndorsementDetailDntStageStagelist.get(i);
								VesselEndorsementDetailDetentionEBean vedDetentionEBean = new VesselEndorsementDetailDetentionEBean();
														
								vedDetentionEBean.setDeten_chrg_cd(vedDetenStageEBean.getDeten_chrg_cd());
								vedDetentionEBean.setDeten_amt(vedDetenStageEBean.getDeten_amt());
								vedDetentionEBean.setDeten_remarks(vedDetenStageEBean.getDeten_remarks());
								vedDetentionEBean.setTerms_condt_cd(vedDetenStageEBean.getTerms_condt_cd());
								vedDetentionEBean.setRate_cd(vedDetenStageEBean.getRate_cd());
								vedDetentionEBean.setActual_serv_id(vedDetenStageEBean.getActual_serv_id());
								String detenCd =vedDetenStageEBean.getDeten_chrg_cd(); 
								String serviceReqId =vedDetenStageEBean.getActual_serv_id();
								String Param[]={detenCd,serviceReqId};
								exempCdList.add(Param);
								
								DetailDetentionList.add(vedDetentionEBean);
							}
						}
					}
					
					request.getSession().setAttribute("DETENTIONLIST", DetailDetentionList);
					
					if(vesselEndorsementDetailRecurrDntStageStagelist!=null )
					{
						if(vesselEndorsementDetailRecurrDntStageStagelist.size()!=0 )
						{
							for(int i=0;vesselEndorsementDetailRecurrDntStageStagelist!=null && i< vesselEndorsementDetailRecurrDntStageStagelist.size();i++)
							{
								VesselEndorsementDetailDetentionDODStageEBean vedDetenDODStageEBean =  (VesselEndorsementDetailDetentionDODStageEBean)vesselEndorsementDetailRecurrDntStageStagelist.get(i);
								VesselEndorsementDetailDetentionDODEBean vedDetentionDODEBean = new VesselEndorsementDetailDetentionDODEBean();
														
								vedDetentionDODEBean.setDeten_chrg_cd(vedDetenDODStageEBean.getDeten_chrg_cd());
								vedDetentionDODEBean.setRec_deten_amt(vedDetenDODStageEBean.getRec_deten_amt());
								vedDetentionDODEBean.setRec_deten_remarks(vedDetenDODStageEBean.getRec_deten_remarks());
								vedDetentionDODEBean.setRecur_deten_chrg_cd(vedDetenDODStageEBean.getDeten_chrg_cd());
								vedDetentionDODEBean.setTerms_condt_cd(vedDetenDODStageEBean.getTerms_condt_cd());
								vedDetentionDODEBean.setActual_serv_id(vedDetenDODStageEBean.getActual_serv_id());
								String detenCd =vedDetenDODStageEBean.getDeten_chrg_cd(); 
								String serviceReqId =vedDetenDODStageEBean.getActual_serv_id();
								String Param[]={detenCd,serviceReqId};
								exempCdList.add(Param);
								
								DetailRecurrList.add(vedDetentionDODEBean);
							}
						}
					}
					
					request.getSession().setAttribute("DETENTIONDODLIST", DetailRecurrList);
					
					
					
					if(vesselEndorsementDetailLevylist!=null )
					{
						if(vesselEndorsementDetailLevylist.size()!=0 )
						{
							for(int i=0;vesselEndorsementDetailLevylist!=null && i< vesselEndorsementDetailLevylist.size();i++)
							{
								VesselEndorsementDetaiLevyStageEBean vedlevyStageEBean =  (VesselEndorsementDetaiLevyStageEBean)vesselEndorsementDetailLevylist.get(i);
								VesselEndorsementDetaiLevyEBean vedlevyEBean = new VesselEndorsementDetaiLevyEBean();
								
								if(vedlevyStageEBean.getLevy_amt()==null)
								{
									vedlevyEBean.setLevy_amt("0");
								}
								else
								{
									vedlevyEBean.setLevy_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedlevyStageEBean.getLevy_amt())));
								}
								vedlevyEBean.setLevy_cd(vedlevyStageEBean.getLevy_cd());
								String Levycd = vedlevyStageEBean.getLevy_cd();
								if(Levycd==null)
								{
									vedlevyEBean.setLevy_detail("");
								}
								else{
										String levydetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(Levycd, 2);
										vedlevyEBean.setLevy_detail(levydetail);
										
								}
								
								vedlevyEBean.setRate_cd(vedlevyStageEBean.getRate_cd());
								vedlevyEBean.setActual_serv_id(vedlevyStageEBean.getActual_serv_id());
																
								DetailLevylist.add(vedlevyEBean);
							}
						}
					}
					
					request.getSession().setAttribute("DODENDRLIST", DetailLevylist);
					
					
					if (vesselEndorsementDetaillist != null) 
					{
						for(int i=0;vesselEndorsementDetaillist!=null && i< vesselEndorsementDetaillist.size();i++)
							{
							    VesselEndorsementDetailEBean detailbean = new VesselEndorsementDetailEBean();
							    VesselEndorsementDetailStageEBean vedEBean =  (VesselEndorsementDetailStageEBean)vesselEndorsementDetaillist.get(i);
							    
							    //===================================================================================================================
							              detailbean.setSer_wise_ex_rate(vedEBean.getSer_wise_ex_rate()); //newly added 20 Aug 2013
							    //===================================================================================================================
							    
							    
							 //   detailbean.setSrl_no(Integer.toString(i+1));
								 if(vedEBean.getBill_due_amt()==null)
								    {
								    	billDueAmt= "0";
								    }
								    else
								    {
								    	billDueAmt =vedEBean.getBill_due_amt();
								    }
								finalTotal = finalTotal.add(totalAmt.valueOf(Double.parseDouble(billDueAmt)));
								
								Object[] param1 ={bean.getVessel_no(),vedEBean.getActual_serv_id()};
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
										
										String serviceReqId = vedEBean.getActual_serv_id();
										if(servRsReqId.equals(serviceReqId))
										{
											exempCode=exempCd;
											 
									    }
									}
								}
									
								Object[] objct={vedEBean.getRate_cd(),exempCode};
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
								
								detailbean.setBasic_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBasic_amt())));
								detailbean.setBill_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBill_amt())));
								detailbean.setBill_due_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBill_due_amt())));
								detailbean.setGross_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getGross_amt())));
								detailbean.setBill_paid_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBill_paid_amt())));
								detailbean.setCancel_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getCancel_amt())));
								detailbean.setTrade_notice_exmp_amt("0");
								detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getDredging_levy())));
								detailbean.setEdu_cess(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getEdu_cess())));
								detailbean.setExempcode(exempCode);
								detailbean.setFc_flag(vedEBean.getFc_flag());
								
								detailbean.setHour_calc_st_dt_s(vedEBean.getHour_calc_st_dt_s());
								detailbean.setHour_calc_end_dt_s(vedEBean.getHour_calc_end_dt_s());
								
								//detailbean.setExempdetail(exempdetail);
								detailbean.setExmp_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getExmp_amt())));
								detailbean.setH_edu_cess(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getH_edu_cess())));
								detailbean.setLevy_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getLevy_amt())));
								detailbean.setNot_util_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getNot_util_amt())));
								detailbean.setHour(vedEBean.getHour());
								detailbean.setBasic_amount(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBasic_amount())));
								detailbean.setTanker_charge(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getTanker_charge())));
								detailbean.setCranage_charges(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getCranage_charges())));
								detailbean.setAddl_charges(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getAddl_charges())));
								detailbean.setPort_conv_flag(vedEBean.getPort_conv_flag());
								detailbean.setActual_party_cd(vedEBean.getActual_party_cd());
							//	DecimalFormat decim1 = new DecimalFormat("#0.0000");
								detailbean.setRate(vedEBean.getRate());
								detailbean.setLoc_cd_to(vedEBean.getLoc_cd_to());
								detailbean.setDtl_remarks(vedEBean.getDtl_remarks());
								//===============================================================================================
								
//								String rate = (String)objLocalRemote.getRate(vedEBean.getRate_cd(), bean.getVoyagestatus(),vedEBean.getActual_serv_id());
//								DecimalFormat decim1 = new DecimalFormat("#0.0000");
//								if(rate==null || rate.trim().equals(""))
//								{
//									detailbean.setRate("0.0000");
//								}
//								else
//									detailbean.setRate(decim1.format(Double.parseDouble(rate)));
								
								
								detailbean.setRate_cd(vedEBean.getRate_cd());
								String ratecd = vedEBean.getRate_cd();
								if(ratecd==null)
								{
									detailbean.setRate_Details("");
								}
								else{
										String ratedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(ratecd, 1);
										detailbean.setRate_Details(ratedetail);
										
								}
								
								detailbean.setActual_serv_id(vedEBean.getActual_serv_id());
								detailbean.setService_cd(vedEBean.getService_cd());
								String servicecd = vedEBean.getService_cd();
								detailbean.setGl_code(vedEBean.getGl_code());
								if(servicecd==null)
								{
									   detailbean.setService_desc("");
								}
								else{
										String servicedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 3);
										detailbean.setService_desc(servicedetail);
										
								}
								 servicecd = vedEBean.getService_cd();
									if(servicecd==null)
									{
										detailbean.setServicekey("");
									}
									else{
											String servicekey = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 5);
											detailbean.setServicekey(servicekey);
											System.out.println("Service Code:--"+servicecd+"--servicekey :--"+servicekey+"--");
											
									}
								
								Double totalServiceTax =Double.parseDouble(vedEBean.getService_tax())+Double.parseDouble(vedEBean.getH_edu_cess())+Double.parseDouble(vedEBean.getEdu_cess());
								detailbean.setTot_service_tax(controller.util.ControllerUtil.formatLakh(totalServiceTax));	
									
								detailbean.setService_tax(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getService_tax())));
								detailbean.setTds(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getTds())));
								detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getDredging_levy())));
								detailbean.setOusting_prio_chrg(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getOusting_prio_chrg())));
								detailbean.setBerth_hire_hour(vedEBean.getBerth_hire_hour());
								detailbean.setPort_dues_trip(vedEBean.getPort_dues_trip());
								detailbean.setDetention_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getDetention_amt())));
																							
								Detaillist.add(detailbean);
								
								
							}
						
						
					}	
					       bean.setTotal_bill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(finalTotal.toString())); 
					       bean.setExchange_sl_no(controller.util.ControllerUtil.formatLakh(Double.parseDouble(exchangerate)));
					       
					      
					       
//					       String param2= bean.getVessel_no();
//							
//							Object[] ret=(Object[]) objLocalRemote.getHeadervalue(param2);
//							
//							bean.setAnchoragedate(ret[0].toString());
//							bean.setBerthintype(ret[1].toString());
//							bean.setConversiontype(ret[2].toString());
//							bean.setLocation(ret[3].toString());
//							bean.setExemptioncode(ret[4].toString());
//							String rate=ret[5].toString();
//							if(rate.trim().equals(""))
//							bean.setExchangerate("0.00");	
//							else	
//							bean.setExchangerate(decim.format(Double.parseDouble(rate)));
							
							ArrayList<VesselEndorsementEBean> cargolist= (ArrayList<VesselEndorsementEBean>) objLocalRemote.forCargoList(bean.getCalinv_vcn());
							
							
							if (vesselEndorsementDetaillist != null) 
							{
								
								ControllerUtil.setShowPageGridData(request,"VesselEndorsementDetail_grid_id",Detaillist,VesselEndorsementDetailEBean.class.getName());
													
							}	
							ControllerUtil.multiEntryArrangeAll("VesselEndorsementDetail_grid_id", request, Detaillist,actn);// M.E. ************************
							if (cargolist != null) 
							{
								
								ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselEndorsementEBean.class.getName());
								
							}	
							ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
							
							//===========================================================================================================================================================			
							        Double totalAssessedAmt=0.00;
							        Double refundAmt=0.00;
							        BigDecimal totassAmt=new BigDecimal(totalAssessedAmt);
									String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%LGT"};
									Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
									ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
									ArrayList<String> totalAssessedAmtlist=(ArrayList<String>)retnn[1];
									for(int i=0;totalAssessedAmtlist!=null && i<totalAssessedAmtlist.size();i++)
									{
										String assessAmt=totalAssessedAmtlist.get(i).toString();
										assessAmt=ControllerUtil.unformatLakhIntegerLongDoubleBigDecimal(assessAmt);
										totassAmt = totassAmt.add(totassAmt.valueOf(Double.parseDouble(assessAmt)));
										
									}
									if (assessedDetaillist != null) 
									{
										
										ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
										
									}	
									ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
				              
							 
				          //===========================================================================================================================================================
									 bean.setTotal_assessed_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(totassAmt.toString()));
									 BigDecimal refamt=new BigDecimal(refundAmt);
									// refamt=finalTotal.subtract(totassAmt);
									 refamt=totassAmt.subtract(finalTotal); 
									 bean.setRefund_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(refamt.toString()));
									 ((VesselEndorsementAction)actn).setBean(bean);
				    	   ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
				    	   
				    	   return "add";
				      
			}
	
	
	/*********************************************************************
	*
	* Method Name:			populateVesselEndorsementDtl
	* Date of Creation:		23-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "static-access"})
	public String populateVesselEndorsementDtlFromActualService(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
			{
		        String vesselNo = request.getParameter("vesselNo");
	            String vcn = request.getParameter("vcn");
	     
	            
		     //    DecimalFormat decim = new DecimalFormat("#0.00");
		         Double total =0.00;
		         BigDecimal finalTotal=new BigDecimal(total);
		         BigDecimal totalAmt= new BigDecimal(total);
		         String billDueAmt="";
		         String coldmove = "";
				 String berthtype ="";
				 
				 
				 Object[] ob=null;
				 VesselEndorsementEBean veBean = new VesselEndorsementEBean();  
				 VesselEndorsementDetailEBean vedBean = new VesselEndorsementDetailEBean(); 
					
					//	String param=bean.getVessel_no();//bean.getCalinv_vcn();
		         
		         String grt=(String)objLocalRemote.getGRT(vesselNo,1);
		         veBean.setGrt_mt(grt);
		         String reducedGrt=(String)objLocalRemote.getGRT(vesselNo,2);
		         veBean.setReduced_grt_mt(reducedGrt);
						
		         ArrayList<Object> list = (ArrayList<Object>)objLocalRemote.getVesselNameAndMTMVFlagAgent(vesselNo);
	                for(int i=0;list!=null && i<list.size();i++)
	                {
	                	Object[] obj =(Object[])list.get(i);
	                	if(obj==null)
	                	{
	                		veBean.setVessel_name("");
	                		veBean.setAgent("");
	                		veBean.setMv_mt_flag("");
	                		veBean.setVesseltype("");
	                	//	veBean.setGrt("");
	                		veBean.setNrt("");
	                		veBean.setLoa("");
	                		veBean.setVoyagestatus("");
	                	}
	                	else
	                	{
	                		veBean.setVessel_name(obj[0].toString());
	                		veBean.setMv_mt_flag(obj[1].toString());
	                		veBean.setAgent(obj[2].toString());
	                		veBean.setVesseltype(obj[3].toString());
	                	//	vaBean.setGrt(obj[4].toString());
	                		veBean.setNrt(obj[4].toString());
	                		veBean.setLoa(obj[5].toString());
	                		veBean.setVoyagestatus(obj[6].toString());
	                		veBean.setVessel_no(vesselNo);
	                		veBean.setCalinv_vcn(vcn);
	                		
	                	}
	                	
	                }
		 			
	                String party_cd=request.getParameter("party_cd");
	                String service_cd=request.getParameter("service_cd");
	                veBean.setParty_cd(party_cd);
	                Object retnn1=(Object) objLocalRemote.getAgent(party_cd); 
	                if(retnn1==null)
	                	veBean.setAgent(" ");
	                else
	                	veBean.setAgent(retnn1.toString());
	                
	                //Object param[]={vesselNo,party_cd,service_cd};
				                 
	                if(service_cd.equals("vs.serviceType.berthHire")  )
	                {
	                	Object param[]={vesselNo,party_cd,service_cd};
	                	vedBean.setServicekey("vs.serviceType.berthHire");
	                	veBean.setFormat("BHE");
	                	((VesselEndorsementAction) actn).setDetailBean(vedBean);
	                	ob=(Object[]) objLocalRemote.populateVesselEndorsementDtl(param);
	                	
	                }else if(service_cd.equals("vs.serviceType.anchorage"))
	                {
	                	 Object param[]={vesselNo,party_cd,service_cd};
	                	 vedBean.setServicekey("vs.serviceType.anchorage");
	                	 veBean.setFormat("ANE");
	                	((VesselEndorsementAction) actn).setDetailBean(vedBean);
	                	ob=(Object[]) objLocalRemote.populateVesselEndorsementDtl(param);
	                }else
	                	if(service_cd.equals("vs.serviceType.pilotage")  )
		                {
		                	Object param[]={vesselNo,party_cd,service_cd};
		                	vedBean.setServicekey("vs.serviceType.pilotage");
		                	veBean.setFormat("PLE");
		                	((VesselEndorsementAction) actn).setDetailBean(vedBean);
		                	ob=(Object[]) objLocalRemote.populateVesselEndorsementDtl(param);
		                	
		                }
	                	else
			                if(service_cd.equals("vs.serviceType.portDues")  )
			                {
			                	Object param[]={vesselNo,party_cd,service_cd};
			                	vedBean.setServicekey("vs.serviceType.portDues");
			                	veBean.setFormat("PDE");
			                	((VesselEndorsementAction) actn).setDetailBean(vedBean);
			                	ob=(Object[]) objLocalRemote.populateVesselEndorsementDtl(param);
			                	
			                }else
			                	if(service_cd.equals("vs.serviceType.tugHire")  )
				                {
				                	Object param[]={vesselNo,party_cd,service_cd};
				                	vedBean.setServicekey("vs.serviceType.tugHire");
				                	veBean.setFormat("TGE");
				                	((VesselEndorsementAction) actn).setDetailBean(vedBean);
				                	ob=(Object[]) objLocalRemote.populateVesselEndorsementDtl(param);
				                	
				                }else
				                	if(service_cd.equals("vs.serviceType.waterSupply")  )
					                {
					                	Object param[]={vesselNo,party_cd,service_cd};
					                	vedBean.setServicekey("vs.serviceType.waterSupply");
					                	veBean.setFormat("WTE");
					                	((VesselEndorsementAction) actn).setDetailBean(vedBean);
					                	ob=(Object[]) objLocalRemote.populateVesselEndorsementDtl(param);
					                	
					                }else
					                	if(service_cd.equals("vs.serviceType.MiscPilotage")  )
						                {
						                	Object param[]={vesselNo,party_cd,service_cd};
						                	vedBean.setServicekey("vs.serviceType.MiscPilotage");
						                	veBean.setFormat("POE");
						                	((VesselEndorsementAction) actn).setDetailBean(vedBean);
						                	ob=(Object[]) objLocalRemote.populateVesselEndorsementDtl(param);
						                	
						                }
				
					ArrayList<VesselEndorsementDetailStageEBean>vesselEndorsementDetaillist=(ArrayList<VesselEndorsementDetailStageEBean>) ob[0];
					ArrayList<VesselEndorsementDetaiLevyStageEBean>vesselEndorsementDetailLevylist=(ArrayList<VesselEndorsementDetaiLevyStageEBean>) ob[1];
					ArrayList<VesselEndorsementDetailExemptionStageEBean>vesselEndorsementDetailExmpStageStagelist=(ArrayList<VesselEndorsementDetailExemptionStageEBean>) ob[2];
					ArrayList<VesselEndorsementDetailDetentionStageEBean>vesselEndorsementDetailDntStageStagelist=(ArrayList<VesselEndorsementDetailDetentionStageEBean>) ob[3];
					ArrayList<VesselEndorsementDetailDetentionDODStageEBean>vesselEndorsementDetailRecurrDntStageStagelist=(ArrayList<VesselEndorsementDetailDetentionDODStageEBean>) ob[4];
					String exchangerate=(String)ob[5];
					
					ArrayList<String[]> exempCdList = new ArrayList<String[]>();
					
					ArrayList<VesselEndorsementDetailEBean> Detaillist = new ArrayList<VesselEndorsementDetailEBean>();
					ArrayList<VesselEndorsementDetaiLevyEBean> DetailLevylist = new ArrayList<VesselEndorsementDetaiLevyEBean>();
					ArrayList<VesselEndorsementDetailExemptionEBean> DetailExemplist = new ArrayList<VesselEndorsementDetailExemptionEBean>();
					ArrayList<VesselEndorsementDetailDetentionEBean>DetailDetentionList=new ArrayList<VesselEndorsementDetailDetentionEBean>();
					ArrayList<VesselEndorsementDetailDetentionDODEBean>DetailRecurrList =new ArrayList<VesselEndorsementDetailDetentionDODEBean>();

					if(vesselEndorsementDetailExmpStageStagelist!=null )
					{
						if(vesselEndorsementDetailExmpStageStagelist.size()!=0 )
						{
							for(int i=0;vesselEndorsementDetailExmpStageStagelist!=null && i< vesselEndorsementDetailExmpStageStagelist.size();i++)
							{
								VesselEndorsementDetailExemptionStageEBean vedExempStageEBean =  (VesselEndorsementDetailExemptionStageEBean)vesselEndorsementDetailExmpStageStagelist.get(i);
								VesselEndorsementDetailExemptionEBean vedExempEBean = new VesselEndorsementDetailExemptionEBean();
														
								vedExempEBean.setExem_rate_cd(vedExempStageEBean.getExem_rate_cd());
								vedExempEBean.setExmp_amt(vedExempStageEBean.getExmp_amt());
								vedExempEBean.setExmp_remarks(vedExempStageEBean.getExmp_remarks());
								vedExempEBean.setTerms_condt_cd(vedExempStageEBean.getTerms_condt_cd());
								vedExempEBean.setRate_cd(vedExempStageEBean.getRate_cd());
								vedExempEBean.setActual_serv_id(vedExempStageEBean.getActual_serv_id());
								String exempCd =vedExempStageEBean.getExem_rate_cd(); 
								String serviceReqId =vedExempStageEBean.getActual_serv_id();
								String Param[]={exempCd,serviceReqId};
								exempCdList.add(Param);
								
								DetailExemplist.add(vedExempEBean);
							}
						}
					}
					
					request.getSession().setAttribute("EXEMPDODENDRLIST", DetailExemplist);
					
					if(vesselEndorsementDetailDntStageStagelist!=null )
					{
						if(vesselEndorsementDetailDntStageStagelist.size()!=0 )
						{
							for(int i=0;vesselEndorsementDetailDntStageStagelist!=null && i< vesselEndorsementDetailDntStageStagelist.size();i++)
							{
								VesselEndorsementDetailDetentionStageEBean vedDetenStageEBean =  (VesselEndorsementDetailDetentionStageEBean)vesselEndorsementDetailDntStageStagelist.get(i);
								VesselEndorsementDetailDetentionEBean vedDetentionEBean = new VesselEndorsementDetailDetentionEBean();
														
								vedDetentionEBean.setDeten_chrg_cd(vedDetenStageEBean.getDeten_chrg_cd());
								vedDetentionEBean.setDeten_amt(vedDetenStageEBean.getDeten_amt());
								vedDetentionEBean.setDeten_remarks(vedDetenStageEBean.getDeten_remarks());
								vedDetentionEBean.setTerms_condt_cd(vedDetenStageEBean.getTerms_condt_cd());
								vedDetentionEBean.setRate_cd(vedDetenStageEBean.getRate_cd());
								vedDetentionEBean.setActual_serv_id(vedDetenStageEBean.getActual_serv_id());
								String detenCd =vedDetenStageEBean.getDeten_chrg_cd(); 
								String serviceReqId =vedDetenStageEBean.getActual_serv_id();
								String Param[]={detenCd,serviceReqId};
								exempCdList.add(Param);
								
								DetailDetentionList.add(vedDetentionEBean);
							}
						}
					}
					
					request.getSession().setAttribute("DETENTIONLIST", DetailDetentionList);
					
					if(vesselEndorsementDetailRecurrDntStageStagelist!=null )
					{
						if(vesselEndorsementDetailRecurrDntStageStagelist.size()!=0 )
						{
							for(int i=0;vesselEndorsementDetailRecurrDntStageStagelist!=null && i< vesselEndorsementDetailRecurrDntStageStagelist.size();i++)
							{
								VesselEndorsementDetailDetentionDODStageEBean vedDetenDODStageEBean =  (VesselEndorsementDetailDetentionDODStageEBean)vesselEndorsementDetailRecurrDntStageStagelist.get(i);
								VesselEndorsementDetailDetentionDODEBean vedDetentionDODEBean = new VesselEndorsementDetailDetentionDODEBean();
														
								vedDetentionDODEBean.setDeten_chrg_cd(vedDetenDODStageEBean.getDeten_chrg_cd());
								vedDetentionDODEBean.setRec_deten_amt(vedDetenDODStageEBean.getRec_deten_amt());
								vedDetentionDODEBean.setRec_deten_remarks(vedDetenDODStageEBean.getRec_deten_remarks());
								vedDetentionDODEBean.setRecur_deten_chrg_cd(vedDetenDODStageEBean.getDeten_chrg_cd());
								vedDetentionDODEBean.setTerms_condt_cd(vedDetenDODStageEBean.getTerms_condt_cd());
								vedDetentionDODEBean.setActual_serv_id(vedDetenDODStageEBean.getActual_serv_id());
								String detenCd =vedDetenDODStageEBean.getDeten_chrg_cd(); 
								String serviceReqId =vedDetenDODStageEBean.getActual_serv_id();
								String Param[]={detenCd,serviceReqId};
								exempCdList.add(Param);
								
								DetailRecurrList.add(vedDetentionDODEBean);
							}
						}
					}
					
					request.getSession().setAttribute("DETENTIONDODLIST", DetailRecurrList);
					
					
					
					if(vesselEndorsementDetailLevylist!=null )
					{
						if(vesselEndorsementDetailLevylist.size()!=0 )
						{
							for(int i=0;vesselEndorsementDetailLevylist!=null && i< vesselEndorsementDetailLevylist.size();i++)
							{
								VesselEndorsementDetaiLevyStageEBean vedlevyStageEBean =  (VesselEndorsementDetaiLevyStageEBean)vesselEndorsementDetailLevylist.get(i);
								VesselEndorsementDetaiLevyEBean vedlevyEBean = new VesselEndorsementDetaiLevyEBean();
								
								if(vedlevyStageEBean.getLevy_amt()==null)
								{
									vedlevyEBean.setLevy_amt("0");
								}
								else
								{
									vedlevyEBean.setLevy_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedlevyStageEBean.getLevy_amt())));
								}
								vedlevyEBean.setLevy_cd(vedlevyStageEBean.getLevy_cd());
								String Levycd = vedlevyStageEBean.getLevy_cd();
								if(Levycd==null)
								{
									vedlevyEBean.setLevy_detail("");
								}
								else{
										String levydetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(Levycd, 2);
										vedlevyEBean.setLevy_detail(levydetail);
										
								}
								
								vedlevyEBean.setRate_cd(vedlevyStageEBean.getRate_cd());
								vedlevyEBean.setActual_serv_id(vedlevyStageEBean.getActual_serv_id());
																
								DetailLevylist.add(vedlevyEBean);
							}
						}
					}
					
					request.getSession().setAttribute("DODENDRLIST", DetailLevylist);
					
					
					if (vesselEndorsementDetaillist != null) 
					{
						for(int i=0;vesselEndorsementDetaillist!=null && i< vesselEndorsementDetaillist.size();i++)
							{
							    VesselEndorsementDetailEBean detailbean = new VesselEndorsementDetailEBean();
							    VesselEndorsementDetailStageEBean vedEBean =  (VesselEndorsementDetailStageEBean)vesselEndorsementDetaillist.get(i);
							    
							    //===================================================================================================================
					              detailbean.setSer_wise_ex_rate(vedEBean.getSer_wise_ex_rate()); //newly added 20 Aug 2013
					            //===================================================================================================================
					              
							  //  detailbean.setSrl_no(Integer.toString(i+1));				    
								 if(vedEBean.getBill_due_amt()==null)
								    {
								    	billDueAmt= "0";
								    }
								    else
								    {
								    	billDueAmt =vedEBean.getBill_due_amt();
								    }
								finalTotal = finalTotal.add(totalAmt.valueOf(Double.parseDouble(billDueAmt)));
								
								Object[] param1 ={vesselNo,vedEBean.getActual_serv_id()};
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
										
										String serviceReqId = vedEBean.getActual_serv_id();
										if(servRsReqId.equals(serviceReqId))
										{
											exempCode=exempCd;
											 
									    }
									}
								}
									
								Object[] objct={vedEBean.getRate_cd(),exempCode};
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
								if(vedEBean.getBasic_amt()!=null) //Priyanka Added
								detailbean.setBasic_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBasic_amt())));
								
								if(vedEBean.getBill_amt()!=null) //Priyanka Added
								detailbean.setBill_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBill_amt())));
								
								if(vedEBean.getBill_due_amt()!=null) //Priyanka Added
								detailbean.setBill_due_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBill_due_amt())));
								
								if(vedEBean.getGross_amt()!=null) //Priyanka Added
								detailbean.setGross_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getGross_amt())));
								
								if(vedEBean.getBill_paid_amt()!=null) //Priyanka Added
								detailbean.setBill_paid_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBill_paid_amt())));
								
								if(vedEBean.getCancel_amt()!=null) //Priyanka Added
								detailbean.setCancel_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getCancel_amt())));
								
								
								detailbean.setTrade_notice_exmp_amt("0");
								
								if(vedEBean.getDredging_levy()!=null) //Priyanka Added
								detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getDredging_levy())));
								
								if(vedEBean.getEdu_cess()!=null) //Priyanka Added
								detailbean.setEdu_cess(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getEdu_cess())));
								
								if(exempCode!=null) //Priyanka Added
								detailbean.setExempcode(exempCode);
								
								detailbean.setHour_calc_st_dt_s(vedEBean.getHour_calc_st_dt_s());
								detailbean.setHour_calc_end_dt_s(vedEBean.getHour_calc_end_dt_s());
								
								//detailbean.setExempdetail(exempdetail);
								
								if(vedEBean.getExmp_amt()!=null) //Priyanka Added
								detailbean.setExmp_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getExmp_amt())));
								
								if(vedEBean.getH_edu_cess()!=null) //Priyanka Added
								detailbean.setH_edu_cess(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getH_edu_cess())));
								
								if(vedEBean.getLevy_amt()!=null) //Priyanka Added
								detailbean.setLevy_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getLevy_amt())));
								
								if(vedEBean.getNot_util_amt()!=null) //Priyanka Added
								detailbean.setNot_util_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getNot_util_amt())));
								detailbean.setFc_flag(vedEBean.getFc_flag());
								detailbean.setHour(vedEBean.getHour());
								detailbean.setBasic_amount(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getBasic_amount())));
								detailbean.setTanker_charge(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getTanker_charge())));
								detailbean.setCranage_charges(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getCranage_charges())));
								detailbean.setAddl_charges(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getAddl_charges())));
								detailbean.setDtl_remarks(vedEBean.getDtl_remarks());
								
								if(vedEBean.getPort_conv_flag()!=null) //Priyanka Added
								detailbean.setPort_conv_flag(vedEBean.getPort_conv_flag());
								
								if(vedEBean.getActual_party_cd()!=null) //Priyanka Added
								detailbean.setActual_party_cd(vedEBean.getActual_party_cd());
							//	DecimalFormat decim1 = new DecimalFormat("#0.0000");
								
								if(vedEBean.getRate()!=null) //Priyanka Added
								detailbean.setRate(vedEBean.getRate());
								
								if(vedEBean.getLoc_cd_to()!=null) //Priyanka Added
								detailbean.setLoc_cd_to(vedEBean.getLoc_cd_to());
								
								
//								String rate = (String)objLocalRemote.getRate(vedEBean.getRate_cd(), bean.getVoyagestatus(),vedEBean.getActual_serv_id());
//								DecimalFormat decim1 = new DecimalFormat("#0.0000");
//								if(rate==null || rate.trim().equals(""))
//								{
//									detailbean.setRate("0.0000");
//								}
//								else
//									detailbean.setRate(decim1.format(Double.parseDouble(rate)));
								
								if(vedEBean.getRate_cd()!=null) //Priyanka Added
								detailbean.setRate_cd(vedEBean.getRate_cd());
								String ratecd = vedEBean.getRate_cd();
								if(ratecd==null)
								{
									detailbean.setRate_Details("");
								}
								else{
										String ratedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(ratecd, 1);
										detailbean.setRate_Details(ratedetail);
										
								}
								if(vedEBean.getActual_serv_id()!=null) //Priyanka Added
								detailbean.setActual_serv_id(vedEBean.getActual_serv_id());
								
								if(vedEBean.getService_cd()!=null) //Priyanka Added
								detailbean.setService_cd(vedEBean.getService_cd());
								
								String servicecd = null; //Priyanka Added
								if(vedEBean.getService_cd()!=null) //Priyanka Added
								servicecd = vedEBean.getService_cd();
								
								if(vedEBean.getGl_code()!=null) //Priyanka Added
								detailbean.setGl_code(vedEBean.getGl_code());
								
								if(servicecd==null)
								{
									   detailbean.setService_desc("");
								}
								else{
										String servicedetail = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 3);
										detailbean.setService_desc(servicedetail);
										
								}
								 servicecd = vedEBean.getService_cd();
									if(servicecd==null)
									{
										detailbean.setServicekey("");
									}
									else{
											String servicekey = (String)objLocalRemote.getRateLevyServiceDetailAndTermCondnAndServiceKey(servicecd, 5);
											detailbean.setServicekey(servicekey);
											System.out.println("Service Code:--"+servicecd+"--servicekey :--"+servicekey+"--");
											
									}
									
								Double totalServiceTax =Double.parseDouble(vedEBean.getService_tax())+Double.parseDouble(vedEBean.getH_edu_cess())+Double.parseDouble(vedEBean.getEdu_cess());
								detailbean.setTot_service_tax(controller.util.ControllerUtil.formatLakh(totalServiceTax));
								
								if(vedEBean.getService_tax()!=null) //Priyanka Added
								detailbean.setService_tax(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getService_tax())));
								
								if(vedEBean.getTds()!=null) //Priyanka Added
								detailbean.setTds(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getTds())));
								
								if(vedEBean.getDredging_levy()!=null) //Priyanka Added
								detailbean.setDredging_levy(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getDredging_levy())));
								
								if(vedEBean.getOusting_prio_chrg()!=null) //Priyanka Added
								detailbean.setOusting_prio_chrg(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getOusting_prio_chrg())));
								
								if(vedEBean.getOusting_prio_chrg()!=null) //Priyanka Added
								detailbean.setBerth_hire_hour(vedEBean.getBerth_hire_hour());
								
								if(vedEBean.getPort_dues_trip()!=null) //Priyanka Added
								detailbean.setPort_dues_trip(vedEBean.getPort_dues_trip());
								
								if(vedEBean.getDetention_amt()!=null) //Priyanka Added
								detailbean.setDetention_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(vedEBean.getDetention_amt())));
																							
								Detaillist.add(detailbean);
								
								
							}
						
						
					}	
					    veBean.setTotal_bill_due_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(finalTotal.toString()));
					       
					       String param2= vesselNo;
							
							Object[] ret=(Object[]) objLocalRemote.getHeadervalue(param2);
							
							veBean.setAnchoragedate(ret[0].toString());
							veBean.setBerthintype(ret[1].toString());
							veBean.setConversiontype(ret[2].toString());
							veBean.setLocation(ret[3].toString());
							veBean.setExemptioncode(ret[4].toString());
							String rate=ret[5].toString();
							if(rate.trim().equals(""))
							{
								veBean.setExchangerate("0");
							//	veBean.setExchange_sl_no("0.00");
							}	
							else	
							{
								veBean.setExchangerate(controller.util.ControllerUtil.formatLakh(Double.parseDouble(rate)));
							//	veBean.setExchange_sl_no(decim.format(Double.parseDouble(rate)));
							}
							veBean.setExchange_sl_no(controller.util.ControllerUtil.formatLakh(Double.parseDouble(exchangerate)));
							veBean.setBerthCode(ret[6].toString());
							
							Object[] retn=(Object[]) objLocalRemote.covertedAgentDatePrevAnchDtStatus(param2);
							for(int i=0;i<retn.length;i++ )
							{
								if(retn[i]==null)
									retn[i]= "";
							}
							veBean.setVoyagestatus(retn[0].toString());
							veBean.setVoyageConvDt(retn[1].toString());
							veBean.setPrev_party_cd(retn[2].toString());
							veBean.setPrevAgent(retn[3].toString());
							veBean.setConvt_party_cd(retn[4].toString());
							veBean.setConvertAgent(retn[5].toString());
							veBean.setAgentConvDt(retn[6].toString());
							veBean.setPrev_anchorage_dt_s(retn[7].toString());
							veBean.setTripNo(retn[8].toString());
							
							
							ArrayList<VesselEndorsementEBean> cargolist= (ArrayList<VesselEndorsementEBean>) objLocalRemote.forCargoList(vcn);
							
							
							if (vesselEndorsementDetaillist != null) 
							{
								
								ControllerUtil.setShowPageGridData(request,"VesselEndorsementDetail_grid_id",Detaillist,VesselEndorsementDetailEBean.class.getName());
													
							}	
							ControllerUtil.multiEntryArrangeAll("VesselEndorsementDetail_grid_id", request, Detaillist,actn);// M.E. ************************
							if (cargolist != null) 
							{
								
								ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselEndorsementEBean.class.getName());
								
							}	
							ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
							
							
				//===========================================================================================================================================================	
							    Double totalAssessedAmt=0.00;
						        Double refundAmt=0.00;
						        BigDecimal totassAmt=new BigDecimal(totalAssessedAmt);
							 if(service_cd.equals("vs.serviceType.berthHire")  )
				                {	
									String parameters[]={vesselNo,party_cd,"%BHC"};
									Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
									ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
									ArrayList<String> totalAssessedAmtlist=(ArrayList<String>)retnn[1];
									for(int i=0;totalAssessedAmtlist!=null && i<totalAssessedAmtlist.size();i++)
									{
										String assessAmt=totalAssessedAmtlist.get(i).toString();
										assessAmt=ControllerUtil.unformatLakhIntegerLongDoubleBigDecimal(assessAmt);
										totassAmt = totassAmt.add(totassAmt.valueOf(Double.parseDouble(assessAmt)));
										
									}
									if (assessedDetaillist != null) 
									{
										
										ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
										
									}	
									ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
				                }
							 else if(service_cd.equals("vs.serviceType.anchorage")  )
				                {	
									String parameters[]={vesselNo,party_cd,"%ANC"};
									Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
									ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
									ArrayList<String> totalAssessedAmtlist=(ArrayList<String>)retnn[1];
									for(int i=0;totalAssessedAmtlist!=null && i<totalAssessedAmtlist.size();i++)
									{
										String assessAmt=totalAssessedAmtlist.get(i).toString();
										assessAmt=ControllerUtil.unformatLakhIntegerLongDoubleBigDecimal(assessAmt);
										totassAmt = totassAmt.add(totassAmt.valueOf(Double.parseDouble(assessAmt)));
										
									}
									if (assessedDetaillist != null) 
									{
										
										ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
										
									}	
									ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
				                }
							 else if(service_cd.equals("vs.serviceType.pilotage")  )
				                {	
									String parameters[]={vesselNo,party_cd,"%PLT"};
									Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
									ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
									ArrayList<String> totalAssessedAmtlist=(ArrayList<String>)retnn[1];
									for(int i=0;totalAssessedAmtlist!=null && i<totalAssessedAmtlist.size();i++)
									{
										String assessAmt=totalAssessedAmtlist.get(i).toString();
										assessAmt=ControllerUtil.unformatLakhIntegerLongDoubleBigDecimal(assessAmt);
										totassAmt = totassAmt.add(totassAmt.valueOf(Double.parseDouble(assessAmt)));
										
									}
									if (assessedDetaillist != null) 
									{
										
										ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
										
									}	
									ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
				                }
							 else if(service_cd.equals("vs.serviceType.portDues")  )
				                {	
									String parameters[]={vesselNo,party_cd,"%PDS"};
									Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
									ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
									ArrayList<String> totalAssessedAmtlist=(ArrayList<String>)retnn[1];
									for(int i=0;totalAssessedAmtlist!=null && i<totalAssessedAmtlist.size();i++)
									{
										String assessAmt=totalAssessedAmtlist.get(i).toString();
										assessAmt=ControllerUtil.unformatLakhIntegerLongDoubleBigDecimal(assessAmt);
										totassAmt = totassAmt.add(totassAmt.valueOf(Double.parseDouble(assessAmt)));
										
									}
									if (assessedDetaillist != null) 
									{
										
										ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
										
									}	
									ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
				                }
							 else if(service_cd.equals("vs.serviceType.tugHire")  )
				                {	
									String parameters[]={vesselNo,party_cd,"%TUG"};
									Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
									ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
									ArrayList<String> totalAssessedAmtlist=(ArrayList<String>)retnn[1];
									for(int i=0;totalAssessedAmtlist!=null && i<totalAssessedAmtlist.size();i++)
									{
										String assessAmt=totalAssessedAmtlist.get(i).toString();
										assessAmt=ControllerUtil.unformatLakhIntegerLongDoubleBigDecimal(assessAmt);
										totassAmt = totassAmt.add(totassAmt.valueOf(Double.parseDouble(assessAmt)));
										
									}
									if (assessedDetaillist != null) 
									{
										
										ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
										
									}	
									ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
				                } 
							 else if(service_cd.equals("vs.serviceType.waterSupply")) 
				                {	
									String parameters[]={vesselNo,party_cd,"%WTS"};
									Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
									ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
									ArrayList<String> totalAssessedAmtlist=(ArrayList<String>)retnn[1];
									for(int i=0;totalAssessedAmtlist!=null && i<totalAssessedAmtlist.size();i++)
									{
										String assessAmt=totalAssessedAmtlist.get(i).toString();
										assessAmt=ControllerUtil.unformatLakhIntegerLongDoubleBigDecimal(assessAmt);
										totassAmt = totassAmt.add(totassAmt.valueOf(Double.parseDouble(assessAmt)));
										
									}
									if (assessedDetaillist != null) 
									{
										
										ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
										
									}	
									ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
				                }
							 else if(service_cd.equals("vs.serviceType.MiscPilotage"))  
				                {	
									String parameters[]={vesselNo,party_cd,"%PLO"};
									Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
									ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
									ArrayList<String> totalAssessedAmtlist=(ArrayList<String>)retnn[1];
									for(int i=0;totalAssessedAmtlist!=null && i<totalAssessedAmtlist.size();i++)
									{
										String assessAmt=totalAssessedAmtlist.get(i).toString();
										assessAmt=ControllerUtil.unformatLakhIntegerLongDoubleBigDecimal(assessAmt);
										totassAmt = totassAmt.add(totassAmt.valueOf(Double.parseDouble(assessAmt)));
										
									}
									if (assessedDetaillist != null) 
									{
										
										ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
										
									}	
									ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
				                } 
				//===========================================================================================================================================================
							Date Currentdate =new Date();
							DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
							String cuttentdatetime = datetime.format(Currentdate);
							veBean.setBill_endr_dt_s(cuttentdatetime);
							veBean.setTotal_assessed_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(totassAmt.toString()));
							 BigDecimal refamt=new BigDecimal(refundAmt);
							 refamt=totassAmt.subtract(finalTotal); 
							 veBean.setRefund_amt(controller.util.ControllerUtil.formatLakhIntegerLongDoubleBigDecimal(refamt.toString()));
							
							
							((VesselEndorsementAction) actn).setBean(veBean);
							 request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
							
							
							 if(service_cd.equals("vs.serviceType.berthHire")  )
				                {
									ControllerUtil.setPageName(request, "Vessel.Transaction.Berth Hire Endorsement.Calculate");
				                	
				                }else if(service_cd.equals("vs.serviceType.anchorage"))
				                {
				                	ControllerUtil.setPageName(request, "Vessel.Transaction.Anchorage Endorsement.Calculate");
				                	
				                }else
				                	if(service_cd.equals("vs.serviceType.pilotage")  )
					                {
					                	
				                		ControllerUtil.setPageName(request, "Vessel.Transaction.Pilotage Endorsement.Calculate");
					                }
				                	else
						                if(service_cd.equals("vs.serviceType.portDues")  )
						                {
						                	ControllerUtil.setPageName(request, "Vessel.Transaction.Port Dues Endorsement.Calculate");
						                	
						                }else
						                	if(service_cd.equals("vs.serviceType.tugHire")  )
							                {
						                		ControllerUtil.setPageName(request, "Vessel.Transaction.Tug Hire Endorsement.Calculate");
							                	
							                }else
							                	if(service_cd.equals("vs.serviceType.waterSupply")  )
								                {
							                		ControllerUtil.setPageName(request,"Vessel.Transaction.Water Supply Endorsement.Calculate");
								                	
								                }else
								                	if(service_cd.equals("vs.serviceType.MiscPilotage")  )
									                {
								                		ControllerUtil.setPageName(request,"Vessel.Transaction.Miscelleneous Pilotage Endorsement.Calculate");
									                	
									                }
							
						
				    	   
//				    	   return "add"; //Priyanka Commented
							 
						return ControllerUtil.multiEntrySetForward(request, "add");//priyanka Added
				      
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
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String getHeadervalue(HttpServletRequest request,
			HttpServletResponse response, Object actn)
	{
		// DecimalFormat decim = new DecimalFormat("#0.00");
		
		 if (actn != null)
			{
				bean = ((VesselEndorsementAction) actn).getBean();
				//detailBean=((VesselEndorsementAction)actn).getDetailBean();
			}
		 
		    String param2= bean.getVessel_no();
			
		    String retnn=(String) objLocalRemote.getValidCertificate(param2);
		    if(retnn.equals("T"))
		    {
		    		    
					Object[] ret=(Object[]) objLocalRemote.getHeadervalue(param2);
					
					bean.setAnchoragedate(ret[0].toString());
					bean.setBerthintype(ret[1].toString());
					bean.setConversiontype(ret[2].toString());
					bean.setLocation(ret[3].toString());
					bean.setExemptioncode(ret[4].toString());
					bean.setFormat("LGE");
					String rate=ret[5].toString();
					if(rate.trim().equals(""))
					{
					 bean.setExchangerate("0");
					 //bean.setExchange_sl_no("0.00");
					}
					else
					{
					bean.setExchangerate(controller.util.ControllerUtil.formatLakh(Double.parseDouble(rate)));
					//bean.setExchange_sl_no(decim.format(Double.parseDouble(rate)));
					}
					bean.setBerthCode(ret[6].toString());
					
					Object[] retn=(Object[]) objLocalRemote.covertedAgentDatePrevAnchDtStatus(param2);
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
					if(retn[5].toString().equals("") || retn[5].toString().equals(" "))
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
					
					
					bean.setTotal_assessed_amt("");
					bean.setRefund_amt("");
					bean.setAddl_pay_amt("");
					bean.setTotal_bill_due_amt("");
					((VesselEndorsementAction)actn).setDetailBean(null);
					
					request.getSession().setAttribute("_OK_ENABLED_DISABLED","disable");	
					
					ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
					return "add";
		    }
		    else{
		    	  ((VesselEndorsementAction)actn).setDetailBean(null);
		    	  ((VesselEndorsementAction)actn).setBean(null);
		    	   request.getSession().setAttribute("_OK_ENABLED_DISABLED","disable");	
					
					ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
					
					ArrayList al = new ArrayList();
				    al.add(retnn);
					try {
						ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_INFO);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					return "add";
		        }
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
								detailBean = ((VesselEndorsementAction) actn).getDetailBean();
								bean =((VesselEndorsementAction) actn).getBean();
							}
		                 
			                 
			         		 ArrayList detailList = ControllerUtil.multiEntryCollectAll("VesselEndorsementDetail_grid_id",request);// M.E. ************************
		                 
		                    
		                    // DecimalFormat decim = new DecimalFormat("#0.00");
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
							detailBean.setService_tax(controller.util.ControllerUtil.formatLakh(Double.parseDouble(service_tax)));
							detailBean.setEdu_cess(controller.util.ControllerUtil.formatLakh(Double.parseDouble(edu_cess)));
							detailBean.setH_edu_cess(controller.util.ControllerUtil.formatLakh(Double.parseDouble(hedu_cess)));
							detailBean.setTds(controller.util.ControllerUtil.formatLakh(Double.parseDouble(tds)));
							detailBean.setTrade_notice_exmp_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(exempAmt)));
							detailBean.setBill_due_amt(controller.util.ControllerUtil.formatLakh(Double.parseDouble(total_amt)));
							
													
							((VesselEndorsementAction) actn).setBean(bean);
							((VesselEndorsementAction) actn).setDetailBean(detailBean);
							 if (bean != null) {
									
									
									ControllerUtil.setShowPageGridData(request,"VesselEndorsementDetail_grid_id",detailList,VesselEndorsementDetailEBean.class.getName());
									
								}
							 ControllerUtil.setActiveTag(request, "0");
		
							
							 ArrayList<VesselEndorsementEBean> cargolist= (ArrayList<VesselEndorsementEBean>) objLocalRemote.forCargoList(bean.getCalinv_vcn());
								if (cargolist != null) 
								{
									
									ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,VesselEndorsementEBean.class.getName());
									
								}	
								ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
							    String service_cd = detailBean.getServicekey();
								
								//===========================================================================================================================================================			
								 if(service_cd.equals("vs.serviceType.berthHire")  )
						           {	
										String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%BHC"};
										Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
										ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
										if (assessedDetaillist != null) 
										{
											
											ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
											
										}	
										ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
						           }
								 else if(service_cd.equals("vs.serviceType.anchorage")  )
						           {	
										String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%ANC"};
										Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
										ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
										if (assessedDetaillist != null) 
										{
											
											ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
											
										}	
										ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
						           }
								 else if(service_cd.equals("vs.serviceType.pilotage")  )
						           {	
										String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%PLT"};
										Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
										ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
										if (assessedDetaillist != null) 
										{
											
											ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
											
										}	
										ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
						           }
								 else if(service_cd.equals("vs.serviceType.portDues")  )
						           {	
										String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%PDS"};
										Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
										ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
										if (assessedDetaillist != null) 
										{
											
											ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
											
										}	
										ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
						           }
								 else if(service_cd.equals("vs.serviceType.tugHire")  )
						           {	
										String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%TUG"};
										Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
										ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
										if (assessedDetaillist != null) 
										{
											
											ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
											
										}	
										ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
						           } 
								 else if(service_cd.equals("vs.serviceType.waterSupply")) 
						           {	
										String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%WTS"};
										Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
										ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
										if (assessedDetaillist != null) 
										{
											
											ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
											
										}	
										ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
						           }
								 else if(service_cd.equals("vs.serviceType.MiscPilotage"))  
						           {	
										String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%PLO"};
										Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
										ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
										if (assessedDetaillist != null) 
										{
											
											ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
											
										}	
										ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
						           } 
								 else   
						         {	
										String parameters[]={bean.getVessel_no(),bean.getParty_cd(),"%LGT"};
										Object[] retnn=(Object[]) objLocalRemote.forassessedDetailList(parameters);
										ArrayList<VesselEndorsementEBean> assessedDetaillist= (ArrayList<VesselEndorsementEBean>)retnn[0];
										if (assessedDetaillist != null) 
										{
											
											ControllerUtil.setShowPageGridData(request,"VesselEndr_grid_id",assessedDetaillist,VesselEndorsementEBean.class.getName());
											
										}	
										ControllerUtil.multiEntryArrangeAll("VesselEndr_grid_id", request, assessedDetaillist,actn);// M.E. ************************
						         } 
						//===========================================================================================================================================================
								
								 if(service_cd.equals("vs.serviceType.berthHire")  )
						         {
										ControllerUtil.setPageName(request, "Vessel.Transaction.Berth Hire Endorsement.Calculate");
						         	
						         }else if(service_cd.equals("vs.serviceType.anchorage"))
						         {
						         	ControllerUtil.setPageName(request, "Vessel.Transaction.Anchorage Endorsement.Calculate");
						         	
						         }else
						         	if(service_cd.equals("vs.serviceType.pilotage")  )
						             {
						             	
						         		ControllerUtil.setPageName(request, "Vessel.Transaction.Pilotage Endorsement.Calculate");
						             }
						         	else
							                if(service_cd.equals("vs.serviceType.portDues")  )
							                {
							                	ControllerUtil.setPageName(request, "Vessel.Transaction.Port Dues Endorsement.Calculate");
							                	
							                }else
							                	if(service_cd.equals("vs.serviceType.tugHire")  )
								                {
							                		ControllerUtil.setPageName(request, "Vessel.Transaction.Tug Hire Endorsement.Calculate");
								                	
								                }else
								                	if(service_cd.equals("vs.serviceType.waterSupply")  )
									                {
								                		ControllerUtil.setPageName(request,"Vessel.Transaction.Water Supply Endorsement.Calculate");
									                	
									                }else
									                	if(service_cd.equals("vs.serviceType.MiscPilotage")  )
										                {
									                		ControllerUtil.setPageName(request,"Vessel.Transaction.Miscelleneous Pilotage Endorsement.Calculate");
										                	
										                }
									                	else{
																
																ControllerUtil.setPageName(request, LIGHTERAGE_EDIT_PAGE_NAME);
									                	     }
								return ControllerUtil.multiEntryGetForward(request);//M.E.
			}
	
	
	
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
			       
			        Object headerBean = ((VesselEndorsementAction) actn).getBean();
			        request.getSession().setAttribute("_CHANGE_STATE_ACTION_HEADER_BEAN", headerBean);
			        String lpk = request.getParameter("lpk");
			        String pk = request.getParameter("pk");
			        response.sendRedirect("VesselEndorsementDetailLevyAction?task=openDofD&lpk="+lpk+"&pk="+pk+"");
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
					
				
				Object ob=ControllerUtil.multiEntryGatherDofD("VesselEndorsementDetail_grid_id",request);
				
				Object[] obArr=(Object[])ob;
				ArrayList VesselEndorsementDetailList=(ArrayList)obArr[1];
				VesselEndorsementEBean  vesselEndorsementEBean = (VesselEndorsementEBean)obArr[0];
				
				vesselEndorsementEBean.setVesselEndorsementDetailEBean(VesselEndorsementDetailList);
				
			    ((VesselEndorsementAction)actn).setBean(vesselEndorsementEBean);
				
				ControllerUtil.multiEntryArrangeAll("VesselEndorsementDetail_grid_id", request, VesselEndorsementDetailList,actn);
				ControllerUtil.setShowPageGridData(request,"VesselEndorsementDetail_grid_id",VesselEndorsementDetailList,VesselEndorsementDetailEBean.class.getName());
				
				String forwdName = ControllerUtil.multiEntryGetForward(request);//AB:ME
				if(forwdName!=null && forwdName.equals("add"))
				ControllerUtil.setPageName(request, LIGHTERAGE_ADD_PAGE_NAME);
			else if(forwdName!=null && forwdName.equals("edit"))
				ControllerUtil.setPageName(request, LIGHTERAGE_EDIT_PAGE_NAME);
				
				String gridIds[]=null;
				String ebeanClassName[]=null;
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				ControllerUtil.setActiveTag(request, "1");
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
					al.add("So,there is no Levy Endorsement Detail break up");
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
		ControllerUtil.setPageName(request, LIGHTERAGE_SHOW_PAGE_NAME);
	    request.getSession().setAttribute("EXTENTION", "LGE");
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
	
		String vesselNo= request.getParameter("vessel_no_rs");
		String vesselTypeNm= request.getParameter("vessel_name_rs");
		String agent=request.getParameter("agent_rs");
		String bill_endr_no =request.getParameter("bill_endr_no_rs");
		String bill_endr_dt_s= request.getParameter("bill_endr_dt_s_rs");
		String billing_mode_flag_desc= request.getParameter("billing_mode_flag_desc_rs");
		String total_bill_due_amt= request.getParameter("total_bill_due_amt_rs");
		
		String serivceTypeExtn =request.getSession().getAttribute("EXTENTION").toString();
				
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				vesselTypeNm,
				agent,
				bill_endr_no,
				bill_endr_dt_s,
				billing_mode_flag_desc,
				total_bill_due_amt,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID(),
				serivceTypeExtn
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,VesselEndorsementEBean.class.getName());
		}
		
		if(serivceTypeExtn.equals("LGE"))
		   ControllerUtil.setPageName(request, LIGHTERAGE_SHOW_PAGE_NAME);
		else if(serivceTypeExtn.equals("TGE"))
			   ControllerUtil.setPageName(request, TUGHIRE_SHOW_PAGE_NAME);
			else if(serivceTypeExtn.equals("BHE"))
			   ControllerUtil.setPageName(request, BERTHHIRE_SHOW_PAGE_NAME);
				else if(serivceTypeExtn.equals("PDE"))
				   ControllerUtil.setPageName(request, PORTDUES_SHOW_PAGE_NAME);
					else if(serivceTypeExtn.equals("ANE"))
					   ControllerUtil.setPageName(request, ANCHORAGE_SHOW_PAGE_NAME);
					  else if(serivceTypeExtn.equals("PLE"))
						   ControllerUtil.setPageName(request, PILOTAGE_SHOW_PAGE_NAME);
					  	else if(serivceTypeExtn.equals("POE"))
						   ControllerUtil.setPageName(request, MISCPILOTAGE_SHOW_PAGE_NAME);
					  	 else if(serivceTypeExtn.equals("WTE"))
							   ControllerUtil.setPageName(request, WATERSUPPLY_SHOW_PAGE_NAME);
		
		
		return "show"; // Forward name
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			showTugHire
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	

	public String showTugHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, TUGHIRE_SHOW_PAGE_NAME);
		request.getSession().setAttribute("EXTENTION", "TGE");
		return "show";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			showBerthHire
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	

	public String showBerthHire(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, BERTHHIRE_SHOW_PAGE_NAME);
		request.getSession().setAttribute("EXTENTION", "BHE");
		return "show";
	}
	

	/*********************************************************************
	*
	* Method Name:			showPortDues
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	

	public String showPortDues(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, PORTDUES_SHOW_PAGE_NAME);
		request.getSession().setAttribute("EXTENTION", "PDE");
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			showAnchorage
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	

	public String showAnchorage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, ANCHORAGE_SHOW_PAGE_NAME);
		request.getSession().setAttribute("EXTENTION", "ANE");
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			showPilotage
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	

	public String showPilotage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, PILOTAGE_SHOW_PAGE_NAME);
		request.getSession().setAttribute("EXTENTION", "PLE");
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			showMiscPilotage
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	

	public String showMiscPilotage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, MISCPILOTAGE_SHOW_PAGE_NAME);
		request.getSession().setAttribute("EXTENTION", "POE");
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			showWaterSupply
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	

	public String showWaterSupply(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, WATERSUPPLY_SHOW_PAGE_NAME);
		request.getSession().setAttribute("EXTENTION", "WTE");
		return "show";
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
	//	String param=request.getParameter("paramLists");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpVesselNumber(zoneID);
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
			ControllerUtil.setLookupResult(request, response, ret, VesselEndorsementDetailEBean.class.getName());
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
			ControllerUtil.setLookupResult(request, response, ret, VesselEndorsementEBean.class.getName());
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
			ControllerUtil.setLookupResult(request, response, ret, VesselEndorsementDetailEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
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
		String params=request.getParameter("paramLists");		
		ArrayList ret = (ArrayList) objLocalRemote.lookUpAgent(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselEndorsementEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}	


}
