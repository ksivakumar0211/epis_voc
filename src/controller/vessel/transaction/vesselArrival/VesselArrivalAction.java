package controller.vessel.transaction.vesselArrival;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.vesselArrival.IVesselArrivalSBeanGeneric;
import model.vessel.transaction.vesselArrival.VesselArrivalEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class VesselArrivalAction extends CommonActionHandler
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	IVesselArrivalSBeanGeneric objLocalRemote = null;
	private VesselArrivalEBean bean;
	
	private static final String  ADD_PAGE_NAME="Vessel.Transaction.Vessel Anchorage.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Vessel Anchorage.Edit";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Anchorage.Show";
	private static final String VIEW_PAGE_NAME="Vessel.Transaction.Vessel Anchorage.View";
	
	private ArrayList<CntCombo> mvMtFlagDesc; //Priyanka Added as per instruction of suvashis da
	
	public VesselArrivalAction() {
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
		mvMtFlagDesc = new ArrayList<CntCombo>();
		
		mvMtFlagDesc.add(new CntCombo("MT", "MT"));
		mvMtFlagDesc.add(new CntCombo("MV", "MV"));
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
	
	private IVesselArrivalSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselArrivalSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselArrivalSBeanGeneric) obj;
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
			bean = ((VesselArrivalAction) actn).getBean();
		}
		
		if (bean.getVessel_no() == null || bean.getVessel_no().equals("") || bean.getVessel_no().length() <= 0) 
		{
			addFieldError("bean.vessel_no","Vessel No. is required.");
			found = true;
		}
		if (bean.getAgent_name() == null || bean.getAgent_name().equals("") || bean.getAgent_name().length() <= 0) 
		{
			addFieldError("bean.agent_name","Agent Name is required.");
			found = true;
		}
		if (bean.getVessel_speed() == null || bean.getVessel_speed().equals("") || bean.getVessel_speed().length() <= 0) 
		{
			addFieldError("bean.vessel_speed","Vessel Speed is required.");
			found = true;
		}
	///// Priyanka Added : Anchorage Date & Time is mandetory and should take system Date: Starts /////
		if (bean.getAnchorage_dt_s() == null || bean.getAnchorage_dt_s().equals("") || bean.getAnchorage_dt_s().length() <= 0) 
		{
			addFieldError("bean.anchorage_dt_s","Anchorage Date & Time is required.");
			found = true;
		}
		if(bean.getAnchorage_dt_s().trim().length() > 0)
		{
			Date anchorageDt=bean.getAnchorage_dt();
			String anchorageDtTime=ModelUtil.dateYYYYToString(anchorageDt);
			Date anchorageDate=ModelUtil.stringToDateYYYY(anchorageDtTime);
			Date newDate=new Date();
			String currentDt=ModelUtil.dateYYYYToString(newDate);
			Date sysDt=ModelUtil.stringToDateYYYY(currentDt);
			int diff=anchorageDate.compareTo(sysDt);
//				if(diff!=0)
//				{
//					addFieldError("bean.anchorage_dt_s","Anchorage Date should be Equal to System Date but Time can vary.");
//					found = true;	
//				}
			if(diff>0)
				{
					addFieldError("bean.anchorage_dt_s","Anchorage Date should be equal or less than system date.");
					found = true;	
				}
		}
	///// Priyanka Added : Anchorage Date & Time is mandetory and should take system Date : Ends /////
//		String chkFldErrMsg=ValidateUtil.chkFld(bean.getLattitude(), "Latitude", "PF#5,2");
//		if (chkFldErrMsg != null) {
//			addFieldError("bean.lattitude",chkFldErrMsg);
//			found = true;
//		}
//		if(bean.getLattitude().length() > 0){
//			String lati=bean.getLattitude();
//
//			try {
//				Double d;
//				d = Double.parseDouble(lati);
//				
//				if(d<0 || d >= 1000)
//				{
//					addFieldError("bean.lattitude", "Latitude Value must be between 0-999.99");
//					found = true;
//				}
//				
//			} catch (NumberFormatException e) {
//				addFieldError("bean.lattitude", "Latitude Value should be Numaric");
//				found = true;
//			}
//			
//		}
				
		String chkFldErrMsg=ValidateUtil.chkFld(bean.getDist_from_lthouse(), "Distance from Lighthouse", "PF#5,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.dist_from_lthouse",chkFldErrMsg);
			found = true;
		}
		

		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getVessel_speed(), "Vessel Speed", "PF#5,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.vessel_speed",chkFldErrMsg);
			found = true;
		}
		

		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getBearing_from_lthouse(), "Bearing from Lighthouse", "PF#5,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.bearing_from_lthouse",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getDist_from_lthouse_nb(), "Distance from North Break Lighthouse", "PF#5,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.dist_from_lthouse_nb",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getBearing_from_lthouse_nb(), "Bearing from North Break Lighthouse", "PF#5,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.bearing_from_lthouse_nb",chkFldErrMsg);
			found = true;
		}

		chkFldErrMsg=ValidateUtil.chkFld(bean.getFairway_buoy(), "Fairway Buoy", "PF#5,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.fairway_buoy",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getDepth_water(), "Depth of the water", "PF#5,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.depth_water",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getWind_speed(), "Wind Speed", "PF#5,2");
		if (chkFldErrMsg != null) {
			addFieldError("bean.wind_speed",chkFldErrMsg);
			found = true;
		}
		
		String latitudePattern="^(?:[0-8][0-9]|[0-9]):([0-5][0-9]|[0-9]):([0-9][0-9][0-9][0-9]|[0-9][0-9][0-9]|[0-9][0-9]|[0-9])[NS]$";
		chkFldErrMsg=ValidateUtil.chkFld(bean.getLattitude(), "Latitude", "M");
		if (chkFldErrMsg == null) 
		{
			String latitude=bean.getLattitude();
			if(!latitude.matches(latitudePattern))
			{
				addFieldError("bean.lattitude","Latitude should be in 89:59:9999N format");
				found = true;
			}
		}
		
		String longitudePattern="^(?:1[0-7][0-9]|[0-9][0-9]|[0-9]):([0-5][0-9]|[0-9]):([0-9][0-9][0-9][0-9]|[0-9][0-9][0-9]|[0-9][0-9]|[0-9])[EW]$";
		chkFldErrMsg=ValidateUtil.chkFld(bean.getLongitude(), "Longitude", "M");
		if (chkFldErrMsg == null) 
		{
			String longitude=bean.getLongitude();
			if(!longitude.matches(longitudePattern))
			{
				addFieldError("bean.longitude","Longitude should be in 179:59:9999E format");
				found = true;
			}
		}
		
		//Priyanka Starts://
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getDraught_fwd(),"Draught Forward (Mtr)","MPF#5,2");
		if (chkFldErrMsg != null) 
		{
			addFieldError("bean.draught_fwd",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getDraught_aft(),"Draught Aft (Mtr)","MPF#5,2");
		if (chkFldErrMsg != null) 
		{
			addFieldError("bean.draught_aft",chkFldErrMsg);
			found = true;
		}
		
		
		chkFldErrMsg=ValidateUtil.chkFld(bean.getDist_from_lthouse(), "Distance from Lighthouse", "M");
		if (chkFldErrMsg != null) {
			addFieldError("bean.dist_from_lthouse",chkFldErrMsg);
			found = true;
		}
		
		//Priyanka Ends: //
		if (found)
		{	
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in add page in this session by this User
	*
	********************************************************************/
	
	private String showForAdd(HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		Object[] user = {
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getLastLoginDate() 
						};
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.showForAdd(user);
		
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselArrivalEBean.class.getName());
		
		return "add"; // Forward name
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
			Object actn) throws Exception 
	{	
		
		showForAdd(request, response);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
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

		if (actn != null){ 
			bean = ((VesselArrivalAction) actn).getBean();
		}
		
		ControllerUtil.setAuditInfo(request, bean);
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:starts//
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		
		bean.setZone_id(zoneID);
		//Priyanka added as per instruction of suvashish da @ 03.04.2013:ends//
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{	
			ControllerUtil.setPageSuccessMessage(request,"Added Successfully ");
		} 
		else 
		{
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		((VesselArrivalAction) actn).setBean(null);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		showForAdd(request, response);
		
		return "add"; // Forward name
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
	
	public String edit(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception 
	{
       
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
				
		VesselArrivalEBean ret = (VesselArrivalEBean) objLocalRemote.getByPK(pkValArry[0]);
		
		if (actn != null)
		{
			((VesselArrivalAction) actn).setBean(ret);			
		}
	///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////

			int count=Integer.parseInt(objLocalRemote.readOnlyDtl(pkValArry[0]).toString());
			if(count>0)
				{
				ControllerUtil.enableViewMode(request);
				ControllerUtil.setPageName(request, VIEW_PAGE_NAME);
				ControllerUtil.setPageErrorMessage(request,"Vessel is Already Endorsed");
				}
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
  ///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
			
		return "edit";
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
		
		if (actn != null)
		{
			bean = ((VesselArrivalAction) actn).getBean();
		}
		VesselArrivalEBean oldBean = (VesselArrivalEBean) objLocalRemote.getByPK(bean.getVessel_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);		
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		return show(request, response, actn);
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
//		
//		String[] param = {ControllerUtil.getSessionInfo(request).getUserInfo().getUser_id(),ControllerUtil.getSessionInfo(request).getUserInfo().getAgent_cd(),
//				ControllerUtil.getSessionInfo(request).getUserInfo().getSelectedZoneID()};
//		ArrayList ret = (ArrayList) objLocalRemote.show(param);
//		if (ret != null)
//			ControllerUtil.setShowPageGridData(request,null,ret,VesselArrivalEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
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
	
	@SuppressWarnings("unchecked")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		
		String vesselNo=(String) request.getParameter("vessel_no_rs");
		String vessel_name=(String) request.getParameter("vessel_name_rs");
		String ancDate=(String) request.getParameter("anchorage_dt_s_rs");
		String lattitude=(String) request.getParameter("lattitude_rs");
		String longitude=(String) request.getParameter("longitude_rs");
		String bearingFromLightHouse=(String) request.getParameter("bearing_from_lthouse_rs");
		String vesselSpeed=(String) request.getParameter("vessel_speed_rs");
//Priyanka commented as per instruction of suvashish da @ 03.04.2013//
//		String[] param={vesselNo,vessel_name,ancDate,lattitude,longitude,bearingFromLightHouse,vesselSpeed}; 
//Priyanka added as per instruction of suvashish da @ 03.04.2013//
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String[] param={vesselNo,vessel_name,ancDate,lattitude,longitude,bearingFromLightHouse,vesselSpeed,sesInfo.getUserInfo().getSelectedZoneID()};
		
		ArrayList<VesselArrivalEBean> ret = (ArrayList<VesselArrivalEBean>) objLocalRemote.filteredShow(param);
	
		if (ret != null)
			ControllerUtil.setShowPageGridData(request,null,ret,VesselArrivalEBean.class.getName());
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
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
	
	@SuppressWarnings("unchecked")
	public String lookUpVesselNumber(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
//		Priyanka commented as per instruction of suvashish da @ 03.04.2013//
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNumber(params);
//		Priyanka added as per instruction of suvashish da @ 03.04.2013:starts//
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneId=sesInfo.getUserInfo().getSelectedZoneID();
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVesselNumber(new Object[]{params,zoneId});
//		Priyanka added as per instruction of suvashish da @ 03.04.2013:ends//
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String lookUpParty(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpParty(params);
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
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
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
		Object ret = objLocalRemote.delete(strPKs);
		
		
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
		
		return show(request,response,actn);
	}
	
	public VesselArrivalEBean getBean() {
		return bean;
	}

	public void setBean(VesselArrivalEBean bean) {
		this.bean = bean;
	}

	public ArrayList<CntCombo> getMvMtFlagDesc() {
		return mvMtFlagDesc;
	}

	public void setMvMtFlagDesc(ArrayList<CntCombo> mvMtFlagDesc) {
		this.mvMtFlagDesc = mvMtFlagDesc;
	}

}
