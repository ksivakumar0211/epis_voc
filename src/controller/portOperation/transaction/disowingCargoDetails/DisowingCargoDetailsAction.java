package controller.portOperation.transaction.disowingCargoDetails;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.cargoOperation.transaction.rentalOccupancy.GroundMastVwEBean;
import model.cargoOperation.transaction.rentalOccupancy.RentalOccupancyHdrEBean;
import model.portOperation.transaction.disowingCargoDetails.AllotOrderVwEBean;
import model.portOperation.transaction.disowingCargoDetails.DisowingCargoDetailsEBean;
import model.portOperation.transaction.disowingCargoDetails.IDisowingCargoDetailsSBeanGeneric;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoEndorsementViewEBean;
import model.view.TransitLocationsVwEBean;

import controller.cargoOperation.transaction.rentalOccupancy.RentalOccupancyAction;
import controller.common.pageControl.CntCombo;
import controller.portOperation.transaction.igm.IGMAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class DisowingCargoDetailsAction extends CommonActionHandler{

	private static final long serialVersionUID = 1L;
	private static final String ADD_PAGE_NAME = "Cargo Operation.Transaction.Disowning Cargo Details.Add";
	private static final String EDIT_PAGE_NAME = "Cargo Operation.Transaction.Disowning Cargo Details.Edit";
	private static final String SHOW_PAGE_NAME = "Cargo Operation.Transaction.Disowning Cargo Details.Show";
	
	IDisowingCargoDetailsSBeanGeneric objLocalRemote = null;
	
	private DisowingCargoDetailsEBean bean;
	
	private ArrayList<CntCombo> foreign_coastal_desc;
	private ArrayList<CntCombo> import_export_flag_desc;
	private ArrayList<CntCombo> rental_transit_flag_desc;
	private ArrayList<CntCombo> weekly_monthly_desc;
	
	public DisowingCargoDetailsAction(){
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	public String populateDropDown(){
		try{
			foreign_coastal_desc = new ArrayList<CntCombo>();
			import_export_flag_desc = new ArrayList<CntCombo>();
			rental_transit_flag_desc = new ArrayList<CntCombo>();
			weekly_monthly_desc = new ArrayList<CntCombo>();
					
			foreign_coastal_desc.add(new CntCombo("F", "Foreign"));
			foreign_coastal_desc.add(new CntCombo("C", "Coastal"));
			
			import_export_flag_desc.add(new CntCombo("I", "Import"));
			import_export_flag_desc.add(new CntCombo("E", "Export"));
						
			rental_transit_flag_desc.add(new CntCombo("R", "Rental"));
			rental_transit_flag_desc.add(new CntCombo("T", "Transit"));
			
			weekly_monthly_desc.add(new CntCombo("W", "Weekly"));
			weekly_monthly_desc.add(new CntCombo("M", "Monthly"));
			return null;
			
		}catch(Exception e){
			
		}
		return null;
	}
	
	private IDisowingCargoDetailsSBeanGeneric getSBean(){
		Object obj = null;
		try{
			obj = ControllerUtil.getGenericSessionBean("DisowingCargoDetailSBean");
		}catch(Exception e){
			e.printStackTrace();
		}
		return (IDisowingCargoDetailsSBeanGeneric)obj;
	}
	
	public String show(HttpServletRequest request, HttpServletResponse response,Object actn){
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
	}
	
	public String filteredShow(HttpServletRequest request, HttpServletResponse response,Object actn){
		String unclaim_no = request.getParameter("unclaim_no_rs");
		String allotment_no = request.getParameter("allotment_no_rs");
		String consignee = request.getParameter("consignee_rs");
		String vessel_no = request.getParameter("vessel_no_rs");
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] obArry = {unclaim_no,allotment_no,consignee,vessel_no,sesInfo.getUserInfo().getUser_id()};
		
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);
		if(ret != null){
			ControllerUtil.setShowPageGridData(request, null, ret, DisowingCargoDetailsEBean.class.getName());
		}
		return "show";
	}
	
	
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception{
		if(actn != null)
			bean = ((DisowingCargoDetailsAction)actn).getBean();
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		bean.setZone(sesInfo.getUserInfo().getZoneName());
		
		ControllerUtil.setAuditInfo(request, bean);
		Object ret = objLocalRemote.add(bean);
		
		String[] msg = (String[])ret;
		
		if(msg[0].equalsIgnoreCase("success")){
			this.setBean(null);
			ControllerUtil.setPageSuccessMessage(request,"Disowning Cargo Details Added Successfully");
		}else{
			ControllerUtil.setPageErrorMessage(request, "Error");
		}
		return "add";
	}
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn){
		String pk = request.getParameter("pk");
		DisowingCargoDetailsEBean  disowingCargoDetailsEBean= (DisowingCargoDetailsEBean)objLocalRemote.getByPK(pk);
		if (actn != null)
		{
			((DisowingCargoDetailsAction) actn).setBean(disowingCargoDetailsEBean);
		}
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		return "edit";
	}
	
	public String editSave(HttpServletRequest request , HttpServletResponse response , Object actn) throws Exception{
		if(actn != null){
			bean = ((DisowingCargoDetailsAction) actn).getBean();
		}
		
		DisowingCargoDetailsEBean oldBean = (DisowingCargoDetailsEBean) objLocalRemote.getByPK(bean.getUnclaim_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		Object ret = objLocalRemote.edit(bean);
		String[] msg = (String[])ret;
		
		if(msg[0].equalsIgnoreCase("success")){
			this.setBean(null);
			ControllerUtil.setPageSuccessMessage(request,"Disowning Cargo Details Modified Successfully");
		}else{
			ControllerUtil.setPageErrorMessage(request, "Error");
		}
		
		return "show";
	}
	
	public String delete(HttpServletRequest request , HttpServletResponse response, Object actn) throws Exception{
		String pk = request.getParameter("pk");
		Object ret = objLocalRemote.delete(pk);
		
		String[] msg = (String[])ret;
		
		if(msg[0].equalsIgnoreCase("success")){
			this.setBean(null);
			ControllerUtil.setPageSuccessMessage(request,"Disowning Cargo Details deleted Successfully");
		}else{
			ControllerUtil.setPageErrorMessage(request, "Error");
		}
			
		return "show";
	}
	/*********************************************************************
	*
	* Method Name:			lookupAllotOrder
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupAllotOrder(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAllotOrder(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AllotOrderVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVessel
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVessel(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVessel(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoEndorsementViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookupConsignee
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/

	public String lookupConsignee(HttpServletRequest request, HttpServletResponse response, Object actn){
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupConsignee(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, ConsigneeExporterMasterEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup";
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupWareHouse
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupWareHouseType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupWareHouseType(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GroundMastVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLocation
	* Date of Creation:		21-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/

	public String lookupLocation(HttpServletRequest request, HttpServletResponse response, Object actn){
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupLocation(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, TransitLocationsVwEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup";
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
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateAddEdit(request, response, actn, "add");
		}

		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateAddEdit(request, response, actn, "edit");
		}
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		boolean found = false;
		if (actn != null)
		{
			bean = ((DisowingCargoDetailsAction) actn).getBean();
		}
		
//		if(bean.getUnclaim_date_s() != null && bean.getUnclaim_date().after(new Date()) ) {
//			addFieldError("bean.unclaim_date_s","Unclaim Date should not be After the System Date.");
//			found = true;
//		}
		
		String chkFldErrMsg=ValidateUtil.chkFld(bean.getUnclaim_date(), "Unclaim Date", "MD$LCD",null,null);
		if (chkFldErrMsg != null) {
			addFieldError("bean.unclaim_date_s",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getAllotment_no(), "Allotment Order No", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.allotment_no",chkFldErrMsg);
			found = true;
		}
		
		if (found)
		{	
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	}
	public String add(HttpServletRequest request , HttpServletResponse response, Object actn){
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return ControllerUtil.multiEntrySetForward(request, "add"); 
	}
	
	
	@SuppressWarnings("unchecked")
	public String calculateAmount(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		Object ret = objLocalRemote.calculateAmount(null);
		
		return "add";
	}
	//Getter and Setter methods (starts)
	public IDisowingCargoDetailsSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(IDisowingCargoDetailsSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public DisowingCargoDetailsEBean getBean() {
		return bean;
	}

	public void setBean(DisowingCargoDetailsEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getForeign_coastal_desc() {
		return foreign_coastal_desc;
	}

	public void setForeign_coastal_desc(ArrayList<CntCombo> foreign_coastal_desc) {
		this.foreign_coastal_desc = foreign_coastal_desc;
	}

	public ArrayList<CntCombo> getImport_export_flag_desc() {
		return import_export_flag_desc;
	}

	public void setImport_export_flag_desc(
			ArrayList<CntCombo> import_export_flag_desc) {
		this.import_export_flag_desc = import_export_flag_desc;
	}

	public ArrayList<CntCombo> getRental_transit_flag_desc() {
		return rental_transit_flag_desc;
	}

	public void setRental_transit_flag_desc(
			ArrayList<CntCombo> rental_transit_flag_desc) {
		this.rental_transit_flag_desc = rental_transit_flag_desc;
	}

	public ArrayList<CntCombo> getWeekly_monthly_desc() {
		return weekly_monthly_desc;
	}

	public void setWeekly_monthly_desc(ArrayList<CntCombo> weekly_monthly_desc) {
		this.weekly_monthly_desc = weekly_monthly_desc;
	}
	
	
	
	//Getter and Setter methods (ends)
}
