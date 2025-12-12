/*********************************************************************
*
* File  Name:				VoyageRegApprAction.java
* Date of Creation:		    29-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Levy Page's request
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
**/

package controller.vessel.transaction.voyageRegAppr;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import model.agent.master.registration.AgentRegistrationEBean;
import model.agent.master.vesselProfile.VesselProfileEBean;
import model.portOperation.master.configuration.TabDetPCSEBean;
import model.portOperation.transaction.calinf.CALINFDetailEBean;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;

import model.vessel.master.port.PortEBean;
import model.vessel.master.vesselType.VesselTypeEBean;

import model.vessel.transaction.voyageRegAppr.IVoyageRegApprSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;


public class VoyageRegApprAction extends CommonActionHandler{/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String ADD_PAGE_NAME ="Vessel.Transaction.Voyage Registration Approval.Approval";
	private static final String EDIT_PAGE_NAME ="Vessel.Transaction.Voyage Registration Approval.Edit";	
	private static final String SHOW_PAGE_NAME ="Vessel.Transaction.Voyage Registration Approval.Show";
	private static final String VIEW_PAGE_NAME ="Vessel.Transaction.Voyage Registration Approval.View";
	private static final String MOD_PAGE_NAME ="Vessel.Transaction.Voyage Registration Modification.Show";
	private static final String MODEDIT_PAGE_NAME ="Vessel.Transaction.Voyage Registration Modification.Edit";	
	
	
	
	IVoyageRegApprSBeanGeneric objLocalRemote = null;
	private ArrayList<CntCombo> statusDesc;
	private ArrayList<CntCombo> voyageTypeDesc;
	private ArrayList<CntCombo> voyageStatusDesc;
	private ArrayList<CntCombo> ballastDesc;	
	private ArrayList<CntCombo> oilCessPaidDesc;
	private ArrayList<CntCombo> doubleBankingDesc;
	private ArrayList<CntCombo> dumbVesselDesc;
	private ArrayList<CntCombo> approvalStatus ;  
	private ArrayList<CntCombo> tradeChange ;
	private ArrayList<CntCombo> shipOperationType ;
	private ArrayList<CntCombo> mvMtFlagDesc ;//added by priyanka
	
	
	private CALINVEBean bean;
	private boolean isMod=false;
	
	
	public ArrayList<CntCombo> getOilCessPaidDesc() {
		return oilCessPaidDesc;
	}
	public void setOilCessPaidDesc(ArrayList<CntCombo> oilCessPaidDesc) {
		this.oilCessPaidDesc = oilCessPaidDesc;
	}
	public ArrayList<CntCombo> getDoubleBankingDesc() {
		return doubleBankingDesc;
	}
	public void setDoubleBankingDesc(ArrayList<CntCombo> doubleBankingDesc) {
		this.doubleBankingDesc = doubleBankingDesc;
	}
	public ArrayList<CntCombo> getDumbVesselDesc() {
		return dumbVesselDesc;
	}
	public void setDumbVesselDesc(ArrayList<CntCombo> dumbVesselDesc) {
		this.dumbVesselDesc = dumbVesselDesc;
	}
	public ArrayList<CntCombo> getVoyageTypeDesc() {
		return voyageTypeDesc;
	}
	public void setVoyageTypeDesc(ArrayList<CntCombo> voyageTypeDesc) {
		this.voyageTypeDesc = voyageTypeDesc;
	}
	public ArrayList<CntCombo> getVoyageStatusDesc() {
		return voyageStatusDesc;
	}
	public void setVoyageStatusDesc(ArrayList<CntCombo> voyageStatusDesc) {
		this.voyageStatusDesc = voyageStatusDesc;
	}
	public ArrayList<CntCombo> getBallastDesc() {
		return ballastDesc;
	}
	public void setBallastDesc(ArrayList<CntCombo> ballastDesc) {
		this.ballastDesc = ballastDesc;
	}
	public ArrayList<CntCombo> getStatusDesc() {
		return statusDesc;
	}
	public void setStatusDesc(ArrayList<CntCombo> statusDesc) {
		this.statusDesc = statusDesc;
	}
	
	public CALINVEBean getBean() {
		return bean;
	}
	public void setBean(CALINVEBean bean) {
		this.bean = bean;
	}
	
	
	
	public ArrayList<CntCombo> getShipOperationType() {
		return shipOperationType;
	}
	public void setShipOperationType(ArrayList<CntCombo> shipOperationType) {
		this.shipOperationType = shipOperationType;
	}
	public ArrayList<CntCombo> getTradeChange() {
		return tradeChange;
	}
	public void setTradeChange(ArrayList<CntCombo> tradeChange) {
		this.tradeChange = tradeChange;
	}
	// Default Constructor
	public VoyageRegApprAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() {
		statusDesc = new ArrayList<CntCombo>();
		voyageTypeDesc = new ArrayList<CntCombo>();
		voyageStatusDesc = new ArrayList<CntCombo>();
		ballastDesc = new ArrayList<CntCombo>(); 
		oilCessPaidDesc = new ArrayList<CntCombo>();
		doubleBankingDesc = new ArrayList<CntCombo>();
		dumbVesselDesc = new ArrayList<CntCombo>();
		tradeChange= new ArrayList<CntCombo>();
		shipOperationType= new ArrayList<CntCombo>();
		mvMtFlagDesc= new ArrayList<CntCombo>(); //Added by priyanka
		
		statusDesc.add(new CntCombo("D", "Draft"));
		statusDesc.add(new CntCombo("S", "Submit"));
		
		voyageTypeDesc.add(new CntCombo("L", "Liner"));
		voyageTypeDesc.add(new CntCombo("C", "Charter"));
		voyageTypeDesc.add(new CntCombo("T", "Tramp"));
		
		voyageStatusDesc.add(new CntCombo("F", "Foreign"));
		voyageStatusDesc.add(new CntCombo("C", "Coastal"));
		
		ballastDesc.add(new CntCombo("B", "Ballast"));
		ballastDesc.add(new CntCombo("C", "Cargo"));
		
		oilCessPaidDesc.add(new CntCombo("N", "No"));
		oilCessPaidDesc.add(new CntCombo("Y", "Yes"));
		
		doubleBankingDesc.add(new CntCombo("N", "No"));
		doubleBankingDesc.add(new CntCombo("Y", "Yes"));
		
		dumbVesselDesc.add(new CntCombo("N", "No"));
		dumbVesselDesc.add(new CntCombo("Y", "Yes"));
		
	
		approvalStatus = new ArrayList<CntCombo>();
//		approvalStatus.add(new CntCombo("S", "--Please Select--")); //commented as per instruction of suvashis da
		approvalStatus.add(new CntCombo("N", "Approve"));
		approvalStatus.add(new CntCombo("Y", "Reject"));
		
		

		tradeChange.add(new CntCombo("N", "No"));
		tradeChange.add(new CntCombo("Y", "Yes"));
		
		
		
		/*shipOperationType.add(new CntCombo("L", "Loading"));
		shipOperationType.add(new CntCombo("U", "Unloading"));
		shipOperationType.add(new CntCombo("LU", "Both"));*/
		
		shipOperationType.add(new CntCombo("L", "Export"));
		shipOperationType.add(new CntCombo("U", "Import"));
		shipOperationType.add(new CntCombo("LU", "Both"));
		
		mvMtFlagDesc.add(new CntCombo("MV", "MV"));//Added by priyanka
		mvMtFlagDesc.add(new CntCombo("MT", "MT"));//Added by priyanka
		
		
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.master.pcscargotype.ICargoTypeSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVoyageRegApprSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VoyageRegApprSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVoyageRegApprSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		29-MAY-2012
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
	* Method Name:			show
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
/*
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
				
		@SuppressWarnings("unused")
		String[] obArry = {
			sesInfo.getUserInfo().getUser_id()
					  };
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.show(sesInfo.getUserInfo().getUser_id());
		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CALINVEBean.class.getName());
		}*/
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
	public String mod(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	

		ControllerUtil.setPageName(request, MOD_PAGE_NAME);
		return "mod"; // Forward name
	}
	public String showGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
//		CALINVEBean ret = (CALINVEBean) objLocalRemote.getCombineRecordsByPk(pkValArry); //Priyanka commented @ 26-06-2014 for voyage registration approval page//
		CALINVEBean ret = (CALINVEBean) objLocalRemote.getCombineRecordsByPkForVoyageApproval(pkValArry);//Priyanka added @ 26-06-2014 for voyage registration approval page//
		String calinv=ret.getCalinv_vcn();
		String amendment=ret.getCalinv_amendment_number();
		
//		ArrayList retList = (ArrayList) objLocalRemote.getPreviousRecordByVcnForShowGrid(calinv);//Priyanka commented @ 26-06-2014 for voyage registration approval page//
		ArrayList retList = (ArrayList) objLocalRemote.getPreviousRecordByVcnForShowGridForVoyageApproval(calinv); //Priyanka added @ 26-06-2014 for voyage registration approval page//
		
		if (actn != null)
		{
			ControllerUtil.setShowPageGridData(request,null,retList,CALINVEBean.class.getName());
			((VoyageRegApprAction) actn).setBean(ret);			
		}
		
		
	
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	public String showModGrid(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
		CALINVEBean ret = (CALINVEBean) objLocalRemote.getCombineRecordsByPk(pkValArry);
		String calinv=ret.getCalinv_vcn();
		String amendment=ret.getCalinv_amendment_number();
		
		ArrayList retList = (ArrayList) objLocalRemote.getPreviousRecordByVcnForShowGrid(calinv);
		
		if (actn != null)
		{
			ControllerUtil.setShowPageGridData(request,null,retList,CALINVEBean.class.getName());
			((VoyageRegApprAction) actn).setBean(ret);			
		}
		
		
	
		ControllerUtil.setPageName(request, MODEDIT_PAGE_NAME);
		return "modEdit";
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request,ADD_PAGE_NAME);		

		return "add";
		
		
	}
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String addSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String status=null;
		
		try{
		if (actn != null) {
			bean = ((VoyageRegApprAction) actn).getBean();
		}
		CALINVEBean beanForUpdate = (CALINVEBean) objLocalRemote.getByPK(new String[]{bean.getCalinv_vcn()	,"0"});
		
		ControllerUtil.setAuditInfo(request, beanForUpdate);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		beanForUpdate.setZone_id(zoneID);
		
		/*if(bean.getStatus_flag().equalsIgnoreCase("N"))
		{*/
			beanForUpdate.setApproved_reject_by(sesInfo.getUserInfo().getUser_id());
			beanForUpdate.setApproved_reject_on(new Date());
			
	/*	}*/
		status=bean.getStatus_flag();
		beanForUpdate.setRemarks(bean.getRemarks());
		beanForUpdate.setStatus_flag(bean.getStatus_flag());
		beanForUpdate.setVessel_no_created_on(new Date());
		beanForUpdate.setVessel_created_by(sesInfo.getUserInfo().getUser_id());
		beanForUpdate.setBerman_document_number(bean.getBerman_document_number());
		beanForUpdate.setBerman_ammendment_number(bean.getBerman_ammendment_number());
		beanForUpdate.setVespro_document_number(bean.getVespro_document_number());
		beanForUpdate.setVespro_amendment_number(bean.getVespro_amendment_number());
		
		beanForUpdate.setVessel_type(bean.getVessel_type());
		
		beanForUpdate.setGrt_mt(bean.getGrt_mt());
		beanForUpdate.setReduce_grt(bean.getReduce_grt());
		beanForUpdate.setName_of_master(bean.getName_of_master());
		beanForUpdate.setNext_port_of_call(bean.getNext_port_of_call());
		beanForUpdate.setLast_port(bean.getLast_port());
	//	beanForUpdate.setShip_operation_type(bean.getShip_operation_type());
	//	beanForUpdate.setStatus_foreign_coastal(bean.getStatus_foreign_coastal());
		
		// Priyanka added as per instruction of suvashis da @ 18.04.2013: starts //
		if(beanForUpdate.getZone_id().equalsIgnoreCase("ZONE/2"))
		{
				Object ret = objLocalRemote.add(beanForUpdate);
				
				if (((String[])ret)[0].equals("success"))
				{	if(status.equalsIgnoreCase("N"))
					{
					ControllerUtil.setPageSuccessMessage(request,"Voyage Registration Approved and Generated Successful Vessel Number :");//"+((String[])ret)[1]+" 
					ControllerUtil.setPageErrorMessage(request,((String[])ret)[1] + " on " + ModelUtil.dateYYYYToString(new Date()));
					}else
						if(status.equalsIgnoreCase("Y"))
						{
						ControllerUtil.setPageSuccessMessage(request,"Voyage Registration  Rejected  Successfully");
						}
				} else {
					ControllerUtil.setPageErrorMessage(request, "Error:"
							+ ((Object[]) ret)[1]);			
				}
				((VoyageRegApprAction) actn).setBean(null);
		}
		else
		// Priyanka added as per instruction of suvashis da @ 18.04.2013: ends //
		{
			if(bean.getBerman_document_number()==null||bean.getBerman_ammendment_number()==null||bean.getBerman_document_number().length()<1 || bean.getBerman_ammendment_number().length()<1)
				{
					ControllerUtil.setPageErrorMessage(request, "Barman Application is not present for VCN:"+bean.getCalinv_vcn());	
					ControllerUtil.setPageName(request, ADD_PAGE_NAME);
					((VoyageRegApprAction) actn).setBean(null);
					return "add";
				}
				else{
					Object ret = objLocalRemote.add(beanForUpdate);
					
					if (((String[])ret)[0].equals("success"))
					{	if(status.equalsIgnoreCase("N"))
						{
						ControllerUtil.setPageSuccessMessage(request,"Voyage Registration Approved and Generated Successful Vessel Number :");//"+((String[])ret)[1]+" 
						ControllerUtil.setPageErrorMessage(request,((String[])ret)[1] + " on " + ModelUtil.dateYYYYToString(new Date()));
						}else
							if(status.equalsIgnoreCase("Y"))
							{
							ControllerUtil.setPageSuccessMessage(request,"Voyage Registration  Rejected  Successfully");
							}
					} else {
						ControllerUtil.setPageErrorMessage(request, "Error:"
								+ ((Object[]) ret)[1]);			
					}
					((VoyageRegApprAction) actn).setBean(null);
				}
		}
						}catch(Exception e){e.printStackTrace();}
		

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	return "add"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		10-OCTOBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		try{
		if (actn != null) {
			bean = ((VoyageRegApprAction) actn).getBean();
		}
		if(bean.getShip_operation_type()!=null)
		{
			if(bean.getShip_operation_type().equalsIgnoreCase("Loading"))
				bean.setShip_operation_type("L");
			if(bean.getShip_operation_type().equalsIgnoreCase("Unloading"))
				bean.setShip_operation_type("U");
			if(bean.getShip_operation_type().equalsIgnoreCase("Both"))
				bean.setShip_operation_type("LU");
			
		}
		
		if(bean.getStatus_foreign_coastal()!=null)
		{
			if(bean.getStatus_foreign_coastal().equalsIgnoreCase("Foreign"))
				bean.setStatus_foreign_coastal("F");
			
			if(bean.getStatus_foreign_coastal().equalsIgnoreCase("Coastal"))
				bean.setStatus_foreign_coastal("C");
			
		}
		
		if(bean.getTrade_change()!=null)
		{
			if(bean.getTrade_change().equalsIgnoreCase("Yes"))
				bean.setTrade_change("Y");

			if(bean.getTrade_change().equalsIgnoreCase("No"))
				bean.setTrade_change("N");
			
			
		}
		if(bean.getVoyage_type()!=null)
		{
			if(bean.getVoyage_type().equalsIgnoreCase("Liner"))
				bean.setVoyage_type("L");

			if(bean.getVoyage_type().equalsIgnoreCase("Charter"))
				bean.setVoyage_type("C");
			
			if(bean.getVoyage_type().equalsIgnoreCase("Tramp"))
				bean.setVoyage_type("T");
		}
		
		
		if(bean.getBallast_cargo_bc()!=null)
		{
			if(bean.getBallast_cargo_bc().equalsIgnoreCase("Ballast"))
				bean.setBallast_cargo_bc("B");
			if(bean.getBallast_cargo_bc().equalsIgnoreCase("Cargo"))
				bean.setBallast_cargo_bc("C");
			

			
		}
		if(bean.getOil_cess_paid()!=null)
		{
			if(bean.getOil_cess_paid().equalsIgnoreCase("Yes"))
				bean.setOil_cess_paid("Y");

			if(bean.getOil_cess_paid().equalsIgnoreCase("No"))
				bean.setOil_cess_paid("N");
			
			
		}
		if(bean.getDouble_banking()!=null)
		{
			if(bean.getDouble_banking().equalsIgnoreCase("Yes"))
				bean.setDouble_banking("Y");

			if(bean.getDouble_banking().equalsIgnoreCase("No"))
				bean.setDouble_banking("N");
			
			
		}
		if(bean.getDumb_vsl_barge_tug()!=null)
		{
			if(bean.getDumb_vsl_barge_tug().equalsIgnoreCase("Yes"))
				bean.setDumb_vsl_barge_tug("Y");

			if(bean.getDumb_vsl_barge_tug().equalsIgnoreCase("No"))
				bean.setDumb_vsl_barge_tug("N");
			
			
		}
		
		CALINVEBean beanForUpdate = (CALINVEBean) objLocalRemote.getByPK(new String[]{bean.getCalinv_vcn()	,"1"});
		
		ControllerUtil.setAuditInfo(request, beanForUpdate);
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		beanForUpdate.setZone_id(zoneID);
		
		beanForUpdate.setApproved_reject_by(sesInfo.getUserInfo().getUser_id());
		beanForUpdate.setApproved_reject_on(new Date());
		beanForUpdate.setRemarks(bean.getRemarks());
		beanForUpdate.setStatus_flag(bean.getStatus_flag());
		beanForUpdate.setBerman_document_number(bean.getBerman_document_number());
		beanForUpdate.setBerman_ammendment_number(bean.getBerman_ammendment_number());
		beanForUpdate.setVespro_document_number(bean.getVespro_document_number());
		beanForUpdate.setVespro_amendment_number(bean.getVespro_amendment_number());
		beanForUpdate.setGrt_mt(bean.getGrt_mt());
		beanForUpdate.setName_of_master(bean.getName_of_master());
		beanForUpdate.setNext_port_of_call(bean.getNext_port_of_call());
		beanForUpdate.setLast_port(bean.getLast_port());
		beanForUpdate.setStatus_flag("S");
		if(bean.getAgent_code()!=null&&bean.getAgent_code().length()>0)
		beanForUpdate.setAgent_code(bean.getAgent_code());
		
		
		
		
		beanForUpdate.setVessel_type(bean.getVessel_type());
		beanForUpdate.setReduce_grt(bean.getReduce_grt());
		beanForUpdate.setShip_operation_type(bean.getShip_operation_type());
		beanForUpdate.setStatus_foreign_coastal(bean.getStatus_foreign_coastal());
		beanForUpdate.setVslName(bean.getVslName());
		beanForUpdate.setCall_sign(bean.getCall_sign());
		
		
		beanForUpdate.setSpecfic_berth(bean.getSpecfic_berth());
		beanForUpdate.setSpecficBerthName(bean.getSpecficBerthName());
		beanForUpdate.setAgency_code(bean.getAgency_code());
		beanForUpdate.setStevedores_agent_name(bean.getStevedores_agent_name());
		beanForUpdate.setCargo_desc(bean.getCargo_desc());
		beanForUpdate.setCargo_tonnage(bean.getCargo_tonnage());
		beanForUpdate.setCalinv_amendment_number(bean.getCalinv_amendment_number());
		
		//************ Added By Soumita - 07-04-2017 ******************//
		beanForUpdate.setExpected_departure_date_s(bean.getExpected_departure_date_s());
		beanForUpdate.setExpected_draft(bean.getExpected_draft());
		//************ Adding Ends : Soumita **************************//
		
		//====================================
		
		
		
		
		
		
		
		
		
		Object ret = objLocalRemote.edit(beanForUpdate);
	
	if (((String[])ret)[0].equals("success"))
	{	
		ControllerUtil.setPageSuccessMessage(request,"Voyage Registration Modified Successfully");
		
	} else {
		ControllerUtil.setPageErrorMessage(request, "Error:"
				+ ((Object[]) ret)[1]);			
	}
	((VoyageRegApprAction) actn).setBean(null);
	ControllerUtil.setPageName(request, MOD_PAGE_NAME);
		}catch(Exception e){e.printStackTrace();}
				
		return "mod";
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String edit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
//		CALINVEBean ret = (CALINVEBean) objLocalRemote.getCombineRecordsByPk(pkValArry);//Priyanka commented @ 26-06-2014 for voyage registration approval page//
		CALINVEBean ret = (CALINVEBean) objLocalRemote.getCombineRecordsByPkForVoyageApproval(pkValArry);//Priyanka added @ 26-06-2014 for voyage registration approval page//
		String calinv=ret.getCalinv_vcn();
		String amendment=ret.getCalinv_amendment_number();
		
//		ArrayList retList = (ArrayList) objLocalRemote.getPreviousRecordByVcnAndAmendment(calinv,amendment);//Priyanka commented @ 26-06-2014 for voyage registration approval page//
		ArrayList retList = (ArrayList) objLocalRemote.getPreviousRecordByVcnAndAmendmentForVoyageApproval(calinv,amendment);//Priyanka added @ 26-06-2014 for voyage registration approval page//
		if (actn != null)
		{
			ControllerUtil.setShowPageGridData(request,null,retList,CALINVEBean.class.getName());
			((VoyageRegApprAction) actn).setBean(ret);			
		}
		
		String params=pkValArry[0];
		ArrayList<CALINVEBean> cargolist=(ArrayList<CALINVEBean>) objLocalRemote.populateCargoDtl(params);
		
		
		
		
		if (cargolist != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,CALINVEBean.class.getName());
			
		}	
		ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);
	
		//ControllerUtil.setPageName(request,EDIT_PAGE_NAME);
		//return "edit";
		
		ControllerUtil.enableViewMode(request);
		ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
		return "edit";
	
	}
	
	public String modEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String strPKs = (String) request.getParameter("pk");
		String[] pkValArry = strPKs.split(",");
		CALINVEBean ret = (CALINVEBean) objLocalRemote.getCombineRecordsByPk(pkValArry);
		String calinv=ret.getCalinv_vcn();
		String amendment=ret.getCalinv_amendment_number();
		
		ArrayList retList = (ArrayList) objLocalRemote.getPreviousRecordByVcnAndAmendment(calinv,amendment);
		
		if (actn != null)
		{
			ControllerUtil.setShowPageGridData(request,null,retList,CALINVEBean.class.getName());
			((VoyageRegApprAction) actn).setBean(ret);			
		}
		String params=pkValArry[0];
		ArrayList<CALINVEBean> cargolist=(ArrayList<CALINVEBean>) objLocalRemote.populateCargoDtl(params);
		
		if (cargolist != null) 
		{
			
			ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,CALINVEBean.class.getName());
			
		}	
		ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);
	
		ControllerUtil.setPageName(request,MODEDIT_PAGE_NAME);
		return "modEdit";
		
		
		
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteClickForCalinfDetail
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When DELETE icon clicked from Grid on Cfs Application Detail Tab
	*
	********************************************************************/	
	/*@SuppressWarnings("unchecked")
	public String onGridDeleteClickForCalinfDetail(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryDelete(actn, CALINFDetailEBean.class, "CalinfDetail_grid_id", "bean", request);	//M.E.
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens() + 1];
		Object ret = null;
		
		if(pkValArry.length > 1)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
				pkValArry[i++] = stPkValues.nextToken();
						
			pkValArry[i] = "CALINFDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("CALINF Application Deleted Successfully");
			//ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			ControllerUtil.setPageSuccessMessage(request,
					"CALINF Application Detail Deleted Successfully");
		} 
		else
		{
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted CALINF Application Detail");
			//ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);	
		}
		
		ControllerUtil.setActiveTag(request, "1");				
		
		String gridIds[]={"CalinfDetail_grid_id"};
		String ebeanClassName[]={CALINFDetailEBean.class.getName()};

				
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);

		return ControllerUtil.multiEntryGetForward(request);
	}*/
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	

	/*public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
       
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length > 0)
			{
				int i = 0;
				while (stPkValues.hasMoreTokens())
				 pkValArry[i++] = stPkValues.nextToken();			
			}		
			
		String[] pk = {pkValArry[0],pkValArry[1]};
		
		if(pkValArry[2].equals("D"))
		{
			ret = objLocalRemote.delete(pk);
			
			if (((String[])ret)[0].equals("success"))
			{
//				@SuppressWarnings("rawtypes")
//				ArrayList al = new ArrayList();
//				al.add("CALINF Application Deleted Successfully");
//				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
				ControllerUtil.setPageSuccessMessage(request,
								"CALINF Application Deleted Successfully");
			} 
			else {
//				@SuppressWarnings("rawtypes")
//				ArrayList al = new ArrayList();
//				al.add("CALINF Application");
//				al.add("Error:"+((String[])ret)[1]);
//				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
				ControllerUtil.setPageErrorMessage(request, "Error:"
						+ ((Object[]) ret)[1]);	
			}
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Can not Delete this CALINF, the Application Status is not in Draft mode...");
//			@SuppressWarnings("rawtypes")
//			ArrayList al = new ArrayList();
//			al.add("Can't Delete CALINF Application...");
//			al.add("Application Status is not in Draft Mode");
//			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
			
			
		return show(request,response,actn);
	}
	*/
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpIMONumber
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Voyage lookup table.
	*
	********************************************************************/
	
	public String lookUpIMONumber(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes") 
		ArrayList ret = (ArrayList) objLocalRemote.populateIMONumberLookUp(null);
		
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, VesselProfileEBean.class.getName());
		
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; 				// Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselType
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Container lookup table.
	*
	********************************************************************/	
	public String lookUpVesselType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
//		String paramLists = (String) request.getParameter("paramLists");

		 @SuppressWarnings("rawtypes")
		 ArrayList ret = (ArrayList) objLocalRemote.populateVesselTypeLookup(null);
		
		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, VesselTypeEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpAgentCode
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpAgentCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		//String params=request.getParameter("paramLists");
		
		@SuppressWarnings(value = "rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateAgentCodeLookUp(null);
		//ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.populateAgentCodeLookUp(params);
		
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
	* Method Name:			lookUpMLOCode
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpMLOCode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateMLOCodeLookUp(null);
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
	* Method Name:			lookUpPort
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	public String lookUpAutoPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		

		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateAutoPortLookUp(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	public String lookUpPort(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		String params=request.getParameter("paramLists");
		ArrayList ret = (ArrayList) objLocalRemote.populatePortLookUp(params);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	
	public String lookupPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		ControllerUtil.setAjaxReturnData(request,response,objLocalRemote.lookupPort(null));
		return "ajaxReturn";
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpPortDept
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	public String lookUpPortDept(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePortDeptLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpPortDept
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	
	public String lookUpAutoPortLast(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setAjaxReturnData(request,response,  objLocalRemote.populateAutoPortLastLookUp(new String[]{"port_nm",request.getParameter("term")+"%"}));
		return "ajaxReturn";
	}
	
	// Priyanka Starts as per instruction f suvashis da @ 09.04.2013 : ends//
	
	public String lookUpPortLast(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		@SuppressWarnings("rawtypes")
		String params=request.getParameter("paramLists");
		ArrayList ret = (ArrayList) objLocalRemote.populatePortLastLookUp(params);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	/*********************************************************************
	*
	* Method Name:			lookUpVisitPurpose
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpVisitPurpose(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateVisitPurposeLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, TabDetPCSEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	/*********************************************************************
	*
	* Method Name:			lookUpBerthingType
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpBerthingType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateBerthingTypeLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, TabDetPCSEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpBerthingType
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpPortOilCess(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populatePortOilCessLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, PortEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpCargoType(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateCargoTypeLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, TabDetPCSEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpIECode
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the unit lookup table.
	*
	********************************************************************/	
	public String lookUpIECode(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.populateIETypeLookUp(null);
		if (ret != null)
			try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	
	
	public String lookupVCN(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		@SuppressWarnings("rawtypes")
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList<CALINVEBean> ret = (ArrayList) objLocalRemote.getAllVCN(zoneID);
		
//		for(CALINVEBean cb:ret)
//		{
//		if(cb.getShip_operation_type()!=null)
//		{
//			if(cb.getShip_operation_type().equalsIgnoreCase("L"))
//				cb.setShip_operation_type("Loading");
//			if(cb.getShip_operation_type().equalsIgnoreCase("U"))
//				cb.setShip_operation_type("Unloading");
//			if(cb.getShip_operation_type().equalsIgnoreCase("LU"))
//				cb.setShip_operation_type("Both");
//			
//		}
//		
//		if(cb.getStatus_foreign_coastal()!=null)
//		{
//			if(cb.getStatus_foreign_coastal().equalsIgnoreCase("F"))
//				cb.setStatus_foreign_coastal("Foreign");
//			
//			if(cb.getStatus_foreign_coastal().equalsIgnoreCase("C"))
//				cb.setStatus_foreign_coastal("Coastal");
//			
//		}
		
//		if(cb.getTrade_change()!=null)
//		{
//			if(cb.getTrade_change().equalsIgnoreCase("Y"))
//				cb.setTrade_change("Yes");
//
//			if(cb.getTrade_change().equalsIgnoreCase("N"))
//				cb.setTrade_change("No");
//			
//			
//		}
//		if(cb.getVoyage_type()!=null)
//		{
//			if(cb.getVoyage_type().equalsIgnoreCase("L"))
//				cb.setVoyage_type("Liner");
//
//			if(cb.getVoyage_type().equalsIgnoreCase("C"))
//				cb.setVoyage_type("Charter");
//			
//			if(cb.getVoyage_type().equalsIgnoreCase("T"))
//				cb.setVoyage_type("Tramp");
//		}
		
		// Priyanka commented as per instruction of suvashish da
//		if(cb.getBallast_cargo_bc()!=null)
//		{
//			if(cb.getBallast_cargo_bc().equalsIgnoreCase("B"))
//				cb.setBallast_cargo_bc("Ballast");
//			if(cb.getBallast_cargo_bc().equalsIgnoreCase("C"))
//				cb.setBallast_cargo_bc("Cargo");
//		}
		
		// Priyanka added as per instruction of suvashish da
		
//		if(cb.getBallast_cargo_bc()!=null)
//		{
//			if(cb.getBallast_cargo_bc().equalsIgnoreCase("B"))
//				cb.setBallast_cargo_bc("B");
//			if(cb.getBallast_cargo_bc().equalsIgnoreCase("C"))
//				cb.setBallast_cargo_bc("C");
//		}
		
//		if(cb.getOil_cess_paid()!=null)
//		{
//			if(cb.getOil_cess_paid().equalsIgnoreCase("Y"))
//				cb.setOil_cess_paid("Yes");
//
//			if(cb.getOil_cess_paid().equalsIgnoreCase("N"))
//				cb.setOil_cess_paid("No");
//		}
//		if(cb.getDouble_banking()!=null)
//		{
//			if(cb.getDouble_banking().equalsIgnoreCase("Y"))
//				cb.setDouble_banking("Yes");
//
//			if(cb.getDouble_banking().equalsIgnoreCase("N"))
//				cb.setDouble_banking("No");
//			
//			
//		}
//		if(cb.getDumb_vsl_barge_tug()!=null)
//		{
//			if(cb.getDumb_vsl_barge_tug().equalsIgnoreCase("Y"))
//				cb.setDumb_vsl_barge_tug("Yes");
//
//			if(cb.getDumb_vsl_barge_tug().equalsIgnoreCase("N"))
//				cb.setDumb_vsl_barge_tug("No");
//		}
//		}

		if (ret != null)
			try {
				// ControllerUtil.setLookupResult(request, response, ret);
				ControllerUtil.setLookupResult(request, response, ret,
						CALINVEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		
		
		return "lookup"; // Forward name NOTE : you must return that string
	}

	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		29-MAY-2012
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
		
		 /************** Add Page **************/
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			isMod=false;
			return validateAddEdit(request, response, actn, "add");
		}
		
		 //ADD PAGE :: DETAIL VALIDATION STARTS 
		
		
		
		// ************** Edit Page ************** 
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			isMod=true;
			return validateAddEdit(request, response, actn, "modEdit");
		}
		
		
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.  
	*
	********************************************************************/	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub
		
		boolean found = false;
		String chkFldErrMsg=null;
		if (actn != null)
		{
			bean = ((VoyageRegApprAction) actn).getBean();
		}
		if (bean != null) {
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			if (bean.getCalinv_vcn() == null || bean.getCalinv_vcn().length() <= 0) {
				addFieldError("bean.calinv_vcn","VCN is Required.");
				found = true;
			}
			
			if (bean.getStatus_flag().equalsIgnoreCase("S")) {
				addFieldError("bean.status_flag","Please Select Status");
				found = true;
			}
			
			if(isMod)
			{
			if (bean.getVessel_type() == null ||bean.getVessel_type().length() <= 0) {
			addFieldError("bean.vessel_type","Vessel Type is Required.");
			found = true;
			}
			if (bean.getName_of_master() == null ||bean.getName_of_master().length() <= 0) {
				addFieldError("bean.name_of_master","Name Of Master is Required.");
				found = true;
				}
			if (bean.getNext_port_of_call_name() == null ||bean.getNext_port_of_call_name().length() <= 0) {
				addFieldError("bean.next_port_of_call_name","Next Port Of Call is Required.");
				found = true;
				}
		/*	if (bean.getGrt_mt() == null ||bean.getGrt_mt().length() <= 0) {
				addFieldError("bean.grt_mt","GRT is Required.");
				found = true;
				}*/
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getGrt_mt(),"GRT","MPF#10,3");
			if (chkFldErrMsg != null) {
				addFieldError("bean.grt_mt",chkFldErrMsg);
				found = true;
			}
			
			/*if (bean.getReduce_grt() == null ||bean.getReduce_grt().length() <= 0) {
				addFieldError("bean.reduce_grt","Reduced GRT is Required.");
				found = true;
				}*/
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getReduce_grt(),"Reduced GRT","MPF#8,1");
//			if (chkFldErrMsg != null) {
//				addFieldError("bean.reduce_grt",chkFldErrMsg);
//				found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getReduce_grt(),"Reduced GRT","PF#8,1");
			if (chkFldErrMsg != null) {
				addFieldError("bean.reduce_grt",chkFldErrMsg);
				found = true;
			}
			
			
			if (bean.getLast_port() == null ||bean.getLast_port().length() <= 0) {
				addFieldError("bean.last_port","Last port of Call is Required.");
				found = true;
				}
			}
			
			
			
		}
		
		if (found)
		{		
			String[] gridId={"CalinfDetail_grid_id"};
			String[] ebeanClassName={CALINFDetailEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request,gridId,ebeanClassName);	// M.E.
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}			
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			else
			if(pageName.equals("modEdit"))
			{
					
					ControllerUtil.setPageName(request,MODEDIT_PAGE_NAME);
			}
			return (Object) new Object[] {pageName,getFieldErrors() };
		} 
		else
		{
			return null;
		}
		
	}
	
	
	public ArrayList<CntCombo> getApprovalStatus() {
		return approvalStatus;
	}
	public void setApprovalStatus(ArrayList<CntCombo> approvalStatus) {
		this.approvalStatus = approvalStatus;
	}
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		13-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/


	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String vesselNo= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_number",request);
		String allotedDt= ControllerUtil.getFieldValueFrmFilteredSearch("allotedDt_s",request);
		String vesselNm =ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
		String calinvVcn=ControllerUtil.getFieldValueFrmFilteredSearch("calinv_vcn",request);
		String vesselTypeNm= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_type",request);
		String imo= ControllerUtil.getFieldValueFrmFilteredSearch("imo_number",request);
		String agentNm= ControllerUtil.getFieldValueFrmFilteredSearch("shippingAgNm",request);
		String ead= ControllerUtil.getFieldValueFrmFilteredSearch("expected_arrival_date_s",request);
		String edd= ControllerUtil.getFieldValueFrmFilteredSearch("expected_departure_date_s",request);
		String approvalStatus=null;
		String str=ControllerUtil.getFieldValueFrmFilteredSearch("approvalStatus",request);
		if(str.equals("%Y%")||str.equals("%E%")||str.equals("%S%")||str.equals("%YE%")||str.equals("%YES%"))
		{
			approvalStatus="%S%";
		}
		else
			approvalStatus=ControllerUtil.getFieldValueFrmFilteredSearch("approvalStatus",request);

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				allotedDt,
				vesselNm,
				calinvVcn,
				vesselTypeNm,
				imo,
				agentNm,
				ead,
				edd,
				approvalStatus,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CALINVEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	public String filteredShowMod(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		String vesselNo= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_number",request);
		String allotedDt= ControllerUtil.getFieldValueFrmFilteredSearch("allotedDt_s",request);
		String vesselNm =ControllerUtil.getFieldValueFrmFilteredSearch("vessel_name",request);
		String calinvVcn=ControllerUtil.getFieldValueFrmFilteredSearch("calinv_vcn",request);
		String vesselTypeNm= ControllerUtil.getFieldValueFrmFilteredSearch("vessel_type",request);
		String imo= ControllerUtil.getFieldValueFrmFilteredSearch("imo_number",request);
		String agentNm= ControllerUtil.getFieldValueFrmFilteredSearch("agentName",request);
		String ead= ControllerUtil.getFieldValueFrmFilteredSearch("expected_arrival_date_s",request);
		String edd= ControllerUtil.getFieldValueFrmFilteredSearch("expected_departure_date_s",request);
		String approvalStatus=null;
		String str=ControllerUtil.getFieldValueFrmFilteredSearch("approvalStatus",request);
		if(str.equals("%Y%")||str.equals("%E%")||str.equals("%S%")||str.equals("%YE%")||str.equals("%YES%"))
		{
			approvalStatus="%S%";
		}
		else
			approvalStatus=ControllerUtil.getFieldValueFrmFilteredSearch("approvalStatus",request);

		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				vesselNo,
				allotedDt,
				vesselNm,
				calinvVcn,
				vesselTypeNm,
				imo,
				agentNm,
				ead,
				edd,
				approvalStatus,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };

		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CALINVEBean.class.getName());
		}
		ControllerUtil.setPageName(request, MOD_PAGE_NAME);
		return "mod"; // Forward name

	}
	
	
@SuppressWarnings("unchecked")
public String populateMovementPlanandCargoDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((VoyageRegApprAction) actn).getBean();
		}
		String params=bean.getCalinv_vcn();
		
		ArrayList<CALINVEBean> cargolist=(ArrayList<CALINVEBean>) objLocalRemote.populateCargoDtl(params);
	
	
	
	
	if (cargolist != null) 
	{
		
		ControllerUtil.setShowPageGridData(request,"CargoDtl_grid_id",cargolist,CALINVEBean.class.getName());
		
	}	
	ControllerUtil.multiEntryArrangeAll("CargoDtl_grid_id", request, cargolist,actn);// M.E. ************************
	
	
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	String balastCargo=request.getParameter("ballastOrCargo"); //Priyanka added as per instruction of suvashis da
	bean.setBallast_cargo_bc(balastCargo); //Priyanka added as per instruction of suvashis da
	
	return "add";
	}
public ArrayList<CntCombo> getMvMtFlagDesc() {
	return mvMtFlagDesc;
}
public void setMvMtFlagDesc(ArrayList<CntCombo> mvMtFlagDesc) {
	this.mvMtFlagDesc = mvMtFlagDesc;
}
	
}