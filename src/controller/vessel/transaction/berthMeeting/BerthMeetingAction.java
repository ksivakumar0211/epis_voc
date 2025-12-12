package controller.vessel.transaction.berthMeeting;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingEmployeeListDtlEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingHdrEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingVoyageListDtlEBean;
import model.vessel.transaction.berthMeeting.IBerthMeetingSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class BerthMeetingAction extends CommonActionHandler  {
	
private static final long serialVersionUID = 1L;
	
	IBerthMeetingSBeanGeneric objLocalRemote = null;
	private static final String ADD_PAGE_NAME="Vessel.Transaction.Berth Meeting.Add";
	private static final String EDIT_PAGE_NAME="Vessel.Transaction.Berth Meeting.View";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Berth Meeting.Show";
	
	
	private ArrayList<CntCombo> movementPurposeFlagDesc;
	private ArrayList<CntCombo> berthTypeFlagDesc;
	private ArrayList<CntCombo> mtMvDesc;
	private ArrayList<CntCombo> movementTypeDesc;
	private ArrayList<CntCombo> movementTypeFlagDesc;
	
	
	private BerthMeetingHdrEBean bean;
	private BerthMeetingVoyageListDtlEBean berthMeetVoyageDtlEBean;
	private BerthMeetingEmployeeListDtlEBean berthMeetEmpDtlEBean;
	
	//Constructor For Action Class
	public BerthMeetingAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	//Getter Setters
	public BerthMeetingHdrEBean getBean() {
		return bean;
	}

	public void setBean(BerthMeetingHdrEBean bean) {
		this.bean = bean;
	}
	public BerthMeetingVoyageListDtlEBean getBerthMeetVoyageDtlEBean() {
		return berthMeetVoyageDtlEBean;
	}

	public void setBerthMeetVoyageDtlEBean(
			BerthMeetingVoyageListDtlEBean berthMeetVoyageDtlEBean) {
		this.berthMeetVoyageDtlEBean = berthMeetVoyageDtlEBean;
	}

	public BerthMeetingEmployeeListDtlEBean getBerthMeetEmpDtlEBean() {
		return berthMeetEmpDtlEBean;
	}

	public void setBerthMeetEmpDtlEBean(
			BerthMeetingEmployeeListDtlEBean berthMeetEmpDtlEBean) {
		this.berthMeetEmpDtlEBean = berthMeetEmpDtlEBean;
	}
	public ArrayList<CntCombo> getMovementPurposeFlagDesc() {
		return movementPurposeFlagDesc;
	}
	public void setMovementPurposeFlagDesc(
			ArrayList<CntCombo> movementPurposeFlagDesc) {
		this.movementPurposeFlagDesc = movementPurposeFlagDesc;
	}
	public ArrayList<CntCombo> getBerthTypeFlagDesc() {
		return berthTypeFlagDesc;
	}
	public void setBerthTypeFlagDesc(ArrayList<CntCombo> berthTypeFlagDesc) {
		this.berthTypeFlagDesc = berthTypeFlagDesc;
	}
	
		
	public ArrayList<CntCombo> getMovementTypeDesc() {
		return movementTypeDesc;
	}

	public void setMovementTypeDesc(ArrayList<CntCombo> movementTypeDesc) {
		this.movementTypeDesc = movementTypeDesc;
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{
		movementPurposeFlagDesc = new ArrayList<CntCombo>();
		movementPurposeFlagDesc.add(new CntCombo("A", "Agent"));
		movementPurposeFlagDesc.add(new CntCombo("P", "Port"));
		//movementPurposeFlagDesc.add(new CntCombo("O", "Ousting"));
		
		berthTypeFlagDesc = new ArrayList<CntCombo>();
		berthTypeFlagDesc.add(new CntCombo("N", "Normal"));
		berthTypeFlagDesc.add(new CntCombo("P", "Priority"));
		berthTypeFlagDesc.add(new CntCombo("O", "Ousting Priority"));
		//berthTypeFlagDesc.add(new CntCombo("C", "Cold Move"));
		
		mtMvDesc = new ArrayList<CntCombo>();
		mtMvDesc.add(new CntCombo("V", "MV"));
		mtMvDesc.add(new CntCombo("T", "MT"));
		
		movementTypeDesc = new ArrayList<CntCombo>();
		movementTypeDesc.add(new CntCombo("S", "Shifting"));
		movementTypeDesc.add(new CntCombo("O", "Outward"));
		movementTypeDesc.add(new CntCombo("I", "Inward"));
//		movementTypeDesc.add(new CntCombo(null, "Inward"));
		
		
		movementTypeFlagDesc = new ArrayList<CntCombo>();
		movementTypeFlagDesc.add(new CntCombo("H", "Hot Move"));
		movementTypeFlagDesc.add(new CntCombo("C", "Cold Move"));
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public String populateBerthPlanDtl(HttpServletRequest request, HttpServletResponse response,Object actn) throws Exception {
	
	if (actn != null)
		{
			bean = ((BerthMeetingAction) actn).getBean();
		}
		String[] params={bean.getSchedule_date_from_s()};//,bean.getSchedule_date_to_s()};
	
		ArrayList<Object> berthPlanDtllist=(ArrayList<Object>)objLocalRemote.populateBerthPlanDtl(params);
	
	
	if (berthPlanDtllist != null) 
	{
		
		ControllerUtil.setShowPageGridData(request,"berthMeetingVoygDtl_grid_id",berthPlanDtllist,BerthMeetingVoyageListDtlEBean.class.getName());
		
	}	
	ControllerUtil.multiEntryArrangeAll("berthMeetingVoygDtl_grid_id", request, berthPlanDtllist,actn);// M.E. ************************
	
	ControllerUtil.setPageName(request, ADD_PAGE_NAME);
	
	return "add";
}
	
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-Jun-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IBerthMeetingSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("BerthMeetingSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IBerthMeetingSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		21-Jun-2012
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
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
		
	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	@SuppressWarnings("static-access")
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);			// M.E. 
		bean=new BerthMeetingHdrEBean();
		ModelUtil modelUtil = new ModelUtil();
		Date newDateTime=new Date();
		String newDate_s=modelUtil.dateToString(newDateTime);
		Date newDate=modelUtil.stringToDate(newDate_s);
		bean.setBerth_meeting_date(newDate);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		

		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E.
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
			bean = ((BerthMeetingAction) actn).getBean();
		
		ControllerUtil.setAuditInfo(request, bean);
		
		//  Voyage Detail
		@SuppressWarnings("rawtypes")
		ArrayList berthMeetVoygDtlList = ControllerUtil.multiEntryCollectAll("berthMeetingVoygDtl_grid_id",request);// M.E. ************************
		bean.setBerthMeetVoyageDtlEBean(berthMeetVoygDtlList);
		
				
		// Emp Detail
		@SuppressWarnings("rawtypes")
		ArrayList berthMeetEmpDtlList = ControllerUtil.multiEntryCollectAll("berthMeetingEmpDtl_grid_id",request); 	//M.E
		bean.setBerthMeetEmpDtlEBean(berthMeetEmpDtlList);
		
		Object ret = objLocalRemote.add(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			((BerthMeetingAction) actn).setBean(null);
			ControllerUtil.setPageSuccessMessage(request,
					"Berth Meeting Added Successfully");
		}
		else
		{
			//ControllerUtil.setPageErrorMessage(request, "Error ");
			ControllerUtil.setPageErrorMessage(request, "Error :"
					+ ((Object[]) ret)[1]);			
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "add");  //M.E
		}

		
		//return "add";
		//ControllerUtil.setPageName(request, "SHOW_PAGE_NAME");
		ControllerUtil.multiEntryClean(request);
		((BerthMeetingAction) actn).setBean(null);
		
		return show(request,response,actn);
	}

	

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		if(pkValArry.length > 0)
		{
			int i = 0;
			while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		}
		ControllerUtil.multiEntryClean(request);		// M.E. ***********
		
		BerthMeetingHdrEBean ret = (BerthMeetingHdrEBean) objLocalRemote.getByPK(pkValArry);
		String amendmentNo=ret.getBerth_meeting_amd_no();
		String amendmentNoForEdit = Integer.toString(Integer.parseInt(amendmentNo)+1);
		ret.setBerth_meeting_amd_no(amendmentNoForEdit);
		
		if (actn != null)
		{
			((BerthMeetingAction) actn).setBean(ret);
		}
		
		ControllerUtil.multiEntryClean(request);
		/* Detail Part - Record Fetching Start. */
		
		@SuppressWarnings("rawtypes")
		ArrayList berthMeetVoygDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getBerthMeetVoyageDtlEBean().toArray(), BerthMeetingVoyageListDtlEBean.class.getName());
		
		@SuppressWarnings("rawtypes")
		ArrayList berthMeetEmpDtlList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getBerthMeetEmpDtlEBean().toArray(), BerthMeetingEmployeeListDtlEBean.class.getName());
		
		ret.setBerthMeetVoyageDtlEBean(null);
		ret.setBerthMeetEmpDtlEBean(null);
		
		if (ret != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"berthMeetingVoygDtl_grid_id",berthMeetVoygDtlList,BerthMeetingVoyageListDtlEBean.class.getName());
			ControllerUtil.setShowPageGridData(request,"berthMeetingEmpDtl_grid_id",berthMeetEmpDtlList,BerthMeetingEmployeeListDtlEBean.class.getName());
			//((BerthMeetingAction) actn).setBean(ret);
		}
		ControllerUtil.multiEntryArrangeAll("berthMeetingVoygDtl_grid_id", request, berthMeetVoygDtlList,actn);// M.E. ************************
		ControllerUtil.multiEntryArrangeAll("berthMeetingEmpDtl_grid_id", request, berthMeetEmpDtlList,actn); // M.E. ************************
		
		/* Detail Part - Record Fetching End. */		
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);

		return ControllerUtil.multiEntrySetForward(request, "edit"); 	// M.E. **************
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		05-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		if (actn != null)
		{
			bean = ((BerthMeetingAction) actn).getBean();
		}	
		
		String amendmentNo=bean.getBerth_meeting_amd_no();
		String amendmentNoForEdit = Integer.toString(Integer.parseInt(amendmentNo)-1);

		//BerthMeetingHdrEBean oldBean = (BerthMeetingHdrEBean) objLocalRemote.getByPK(new String[]{bean.getBerth_meeting_no(),bean.getBerth_meeting_amd_no()});
		BerthMeetingHdrEBean oldBean = (BerthMeetingHdrEBean) objLocalRemote.getByPK(new String[]{bean.getBerth_meeting_no(),amendmentNoForEdit});
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		///Added for ZONE-Id
		ControllerUtil.setAuditInfo(request, bean);
		
		 SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		 //String agentCd = sesInfo.getUserInfo().getAgent_cd();
		 String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		 bean.setZone_id(zoneID);
		///End		
		 
		// Berth Meeting Details
			//Voyage Details
			@SuppressWarnings("rawtypes")
			ArrayList berthMeetVoygDtlList = ControllerUtil.multiEntryCollectAll("berthMeetingVoygDtl_grid_id",request);// M.E. ************************
			bean.setBerthMeetVoyageDtlEBean(berthMeetVoygDtlList);
			
			//Employee Details
			@SuppressWarnings("rawtypes")
			ArrayList berthMeetEmpDtlList = ControllerUtil.multiEntryCollectAll("berthMeetingEmpDtl_grid_id",request);// M.E. ************************
			bean.setBerthMeetEmpDtlEBean(berthMeetEmpDtlList);

		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success"))
		{
			ControllerUtil.setPageSuccessMessage(request,
					"Berth Meeting Modified Successfully");			
		}
		else
		{		
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return edit(request, response, actn);
		}
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request, response, actn);
	}
	

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To delete data from database.
	*
	********************************************************************/	
	
/*	@SuppressWarnings("unchecked")
	public String delete(HttpServletRequest request, HttpServletResponse response,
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
				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("Berth Meeting Deleted Successfully");
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
//				ControllerUtil.setPageSuccessMessage(request,
//						"Berth Meeting Deleted Successfully");
			} else {

				@SuppressWarnings("rawtypes")
				ArrayList al = new ArrayList();
				al.add("IGM");
				al.add("Error:"+((String[])ret)[1]);
				ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
//				ControllerUtil.setPageErrorMessage(request, "Error:"
//						+ ((Object[]) ret)[1]);	
			}
		}
		else
		{
//			ControllerUtil.setPageErrorMessage(request, "Can not Delete this Berth Meeting, Status is not in Draft mode...");
			@SuppressWarnings("rawtypes")
			ArrayList al = new ArrayList();
			al.add("Can't DeBerth Meeting...");
			al.add("Status is not in Draft Mode");
			ControllerUtil.setPopupMessage(request,response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
			
		}
		return show(request,response,actn);
	}*/
	
	/*********************************************************************
	*
	* Method Name:			okClickForBerthMeetingVoygDtlOnAddPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForBerthMeetingVoygDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForBerthMeetingVoygDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForBerthMeetingVoygDtlOnEditPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickForBerthMeetingVoygDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForBerthMeetingVoygDtl(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForBerthMeetingVoygDtl
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForBerthMeetingVoygDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		berthMeetVoyageDtlEBean = ((BerthMeetingAction) actn).getBerthMeetVoyageDtlEBean();
		bean=((BerthMeetingAction) actn).getBean();
		
		ControllerUtil.multiEntryAddEdit(actn,berthMeetVoyageDtlEBean,"berthMeetingVoygDtl_grid_id",request,
				BerthMeetingVoyageListDtlEBean.class.getName(),null,null,null);// M.E.
		
		((BerthMeetingAction) actn).setBerthMeetVoyageDtlEBean(null);
		ControllerUtil.setActiveTag(request, "0");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthMeetingVoygDtlOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthMeetingVoygDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		return onGridClickForBerthMeetingVoygDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthMeetingVoygDtlOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthMeetingVoygDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		return onGridClickForBerthMeetingVoygDtl(request,response,actn);
	}
	
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthMeetingVoygDtl
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthMeetingVoygDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryGet(actn, ((BerthMeetingAction)actn).getBerthMeetVoyageDtlEBean(), "berthMeetingVoygDtl_grid_id", "bean", "berthMeetVoyageDtlEBean", request);

		ControllerUtil.setActiveTag(request, "0");
		
		String otherGrid[]={"berthMeetingEmpDtl_grid_id"};
		String otherEbean[]={BerthMeetingEmployeeListDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			okClickForBerthMeetingEmpDtlOnAddPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForBerthMeetingEmpDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForBerthMeetingEmpDtl(request,response,actn);
		
		String otherGrid[]={"berthMeetingVoygDtl_grid_id"};
		String otherEbean[]={BerthMeetingVoyageListDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForBerthMeetingEmpDtlOnEditPage
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Container Edit Page
	*
	********************************************************************/	
	
	public String okClickForBerthMeetingEmpDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForBerthMeetingEmpDtl(request,response,actn);
		
		String otherGrid[]={"berthMeetingVoygDtl_grid_id"};
		String otherEbean[]={BerthMeetingVoyageListDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForBerthMeetingEmpDtl
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForBerthMeetingEmpDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
			berthMeetEmpDtlEBean = ((BerthMeetingAction) actn).getBerthMeetEmpDtlEBean();
			bean=((BerthMeetingAction) actn).getBean();
			
			ControllerUtil.multiEntryAddEdit(actn,berthMeetEmpDtlEBean,"berthMeetingEmpDtl_grid_id",request,
					BerthMeetingEmployeeListDtlEBean.class.getName(),null,null,null);// M.E.
			
			((BerthMeetingAction) actn).setBerthMeetEmpDtlEBean(null);
			ControllerUtil.setActiveTag(request, "1");
			return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
		
	/*********************************************************************
	*						
	* Method Name:			onGridClickForBerthMeetingEmpDtl
	* Date of Creation:		07-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on ContainerList page
	*
	********************************************************************/
	public String onGridClickForBerthMeetingEmpDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((BerthMeetingAction)actn).getBerthMeetVoyageDtlEBean(), "berthMeetingEmpDtl_grid_id", "bean", "berthMeetEmpDtlEBean", request);//AB:ME
		
		ControllerUtil.setActiveTag(request, "1");
		
		String otherGrid[]={"berthMeetingVoygDtl_grid_id"};
		String otherEbean[]={BerthMeetingVoyageListDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthMeetingEmpDtlOnAddPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Edit Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthMeetingEmpDtlOnAddPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		
		String otherGrid[]={"berthMeetingVoygDtl_grid_id"};
		String otherEbean[]={BerthMeetingVoyageListDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		return onGridClickForBerthMeetingEmpDtl(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForBerthMeetingEmpDtlOnEditPage
	* Date of Creation:		21-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data Selected from Grid on Add Page.
	*
	********************************************************************/
		
	public String onGridClickForBerthMeetingEmpDtlOnEditPage(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String otherGrid[]={"berthMeetingVoygDtl_grid_id"};
		String otherEbean[]={BerthMeetingVoyageListDtlEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGrid, otherEbean);
		
		return onGridClickForBerthMeetingEmpDtl(request,response,actn);
	}		
	
	// Form Validation starts.
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		
		String vTask = (String) request.getParameter("task");
		
		/* ************** Add Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateAddEdit(request, response, actn,"add");
		}
		
		/* ADD PAGE :: DETAIL VALIDATION STARTS */
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForBerthMeetingVoygDtlOnAddPage")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateBerthMeetingVoygForAddEdit(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForBerthMeetingEmpDtlOnAddPage")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateBerthMeetingEmpForAddEdit(request, response, actn,"add");
		}

		/* ************** Edit Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateAddEdit(request, response, actn,"edit");
		}
		
		/* EDIT PAGE :: DETAIL VALIDATION STARTS */
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForBerthMeetingVoygDtlOnEditPage")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateBerthMeetingVoygForAddEdit(request, response, actn,"edit");
		}		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForBerthMeetingEmpDtlOnEditPage")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateBerthMeetingEmpForAddEdit(request, response, actn,"edit");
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
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((BerthMeetingAction) actn).getBean();
		}

		if (bean != null) 
		{
			
			/* ***************************************
			 * Mandatory Field Validation Starts 
			 * *************************************** */
			
			/* 'Vessel No ' Field validation Starts */
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getBerth_meeting_date_s(),"Meeting Date","MD",null, null); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.berth_meeting_date_s",chkFldErrMsg);
//				found = true;
//			}
			
			chkFldErrMsg = ValidateUtil.chkFld(bean.getSchedule_date_from_s(),"From Date","MD",null, null); 
			if (chkFldErrMsg != null) 
			{ 
				addFieldError("bean.schedule_date_from_s",chkFldErrMsg);
				found = true;
			}
			
//			chkFldErrMsg = ValidateUtil.chkFld(bean.getSchedule_date_to_s(),"To Date","MD",null, null); 
//			if (chkFldErrMsg != null) 
//			{ 
//				addFieldError("bean.schedule_date_to_s",chkFldErrMsg);
//				found = true;
//			}
			
	/////////// Berth Meeting Date should be Greater than or Equal to System Date : Starts ///////////
//			ModelUtil modelUtil = new ModelUtil();
//			if(bean.getBerth_meeting_date() != null)
//					{
//						Date meetingDateTime=bean.getBerth_meeting_date();
//						String meetingDate_s=modelUtil.dateToString(meetingDateTime);
//						Date meetingDate=modelUtil.stringToDate(meetingDate_s);
//						Date newDateTime=new Date();
//						String newDate_s=modelUtil.dateToString(newDateTime);
//						Date newDate=modelUtil.stringToDate(newDate_s);
//						int diff=newDate.compareTo(meetingDate);
//							if(diff>0)
//							{
//								addFieldError("bean.berth_meeting_date_s","Berth Meeting Date should be Equal with System Date but Time can vary");
//								found = true;	
//							}
//					}
	/////////// Berth Meeting Date should be Greater than or Equal to System Date : Ends ///////////
			if(bean.getBerth_meeting_date() != null && bean.getSchedule_date_from() != null)
			{
				if (bean.getSchedule_date_from().compareTo(bean.getBerth_meeting_date())<0) 
				{
					addFieldError("bean.schedule_date_from_s","From Date should be greater than Meeting Date.");
					found = true;
				}
			}
			
			if(bean.getSchedule_date_from() != null && bean.getSchedule_date_to() != null)
			{
				if (bean.getSchedule_date_to().compareTo(bean.getSchedule_date_from())<0) 
				{
					addFieldError("bean.schedule_date_to_s","To Date should be greater than From Date.");
					found = true;
				}
			}
		}
			if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			ControllerUtil.setActiveTag(request, "0");
			if (found)
			{		
				String[] gridIds={"berthMeetingVoygDtl_grid_id","berthMeetingEmpDtl_grid_id"};
				String[] ebeanClassName={BerthMeetingVoyageListDtlEBean.class.getName(),BerthMeetingEmployeeListDtlEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			validateBerthMeetingVoygForAddEdit
	* Date of Creation:		09-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Service Booking Tab of Berthing Application.  
	*
	********************************************************************/
	
	private Object validateBerthMeetingVoygForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) 
	{
		// TODO Auto-generated method stub
		
		boolean found = false;
		boolean nan = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			berthMeetVoyageDtlEBean = ((BerthMeetingAction) actn).getBerthMeetVoyageDtlEBean();
		}

		if (berthMeetVoyageDtlEBean != null)
		{
			
			chkFldErrMsg = ValidateUtil.chkFld(berthMeetVoyageDtlEBean.getVessel_no(),"Vessel No","M");
			if (chkFldErrMsg != null) {				
				addFieldError("berthMeetVoyageDtlEBean.vessel_no",chkFldErrMsg);
				found = true;
			}
			
			if (berthMeetVoyageDtlEBean.getBerth_type_flag().equals("O")) 
			{
				
				chkFldErrMsg = ValidateUtil.chkFld(berthMeetVoyageDtlEBean.getRef_vessel_no(),"Reference Vessel No","M");
					if (chkFldErrMsg != null) {				
						addFieldError("berthMeetVoyageDtlEBean.ref_vessel_no",chkFldErrMsg);
						found = true;
					}
			}
			
				chkFldErrMsg = ValidateUtil.chkFld(berthMeetVoyageDtlEBean.getVesselName(),"Vessel Name","M");
				if (chkFldErrMsg != null) {				
					addFieldError("berthMeetVoyageDtlEBean.vesselName",chkFldErrMsg);
					found = true;
				}
			
		} 
		String vrtDt = berthMeetVoyageDtlEBean.getPlan_time_out_s();
		if(vrtDt!=null && vrtDt.trim().length()>10){
			//vrtDt = vrtDt.substring(0,10);
			System.out.println("VRT||"+vrtDt+"||");
			boolean isVRTValid = objLocalRemote.validateVRTInput(vrtDt);
			if (!isVRTValid) {				
				addFieldError("berthMeetVoyageDtlEBean.plan_time_out_s","VRT Date should be future Date");
				found = true;
			}
		}
		
		
		if(pageName.equals("add"))
				ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			else
				ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		ControllerUtil.setActiveTag(request, "0");
			if (found)
			{		
				String[] gridIds={"berthMeetingVoygDtl_grid_id","berthMeetingEmpDtl_grid_id"};
				String[] ebeanClassName={BerthMeetingVoyageListDtlEBean.class.getName(),BerthMeetingEmployeeListDtlEBean.class.getName()};
				
				try {
					ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			validateBerthMeetingEmpForAddEdit
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateBerthMeetingEmpForAddEdit(HttpServletRequest request,
			HttpServletResponse response, Object actn,String pageName) 
	{
		boolean found = false;
		String chkFldErrMsg = null;
		
		
		if (actn != null)
		{
			berthMeetEmpDtlEBean = ((BerthMeetingAction) actn).getBerthMeetEmpDtlEBean();
		}

		if (berthMeetEmpDtlEBean != null)
		{
			chkFldErrMsg = ValidateUtil.chkFld(berthMeetEmpDtlEBean.getEmp_id(),"Employee Name","M");
			if (chkFldErrMsg != null) {				
				addFieldError("berthMeetEmpDtlEBean.emp_id",chkFldErrMsg);
				found = true;
			}
		}
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		ControllerUtil.setActiveTag(request, "1");
		if (found)
		{		
			String[] gridIds={"berthMeetingVoygDtl_grid_id","berthMeetingEmpDtl_grid_id"};
			String[] ebeanClassName={BerthMeetingVoyageListDtlEBean.class.getName(),BerthMeetingEmployeeListDtlEBean.class.getName()};
			
			try {
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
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
	* Method Name:			filteredShow
	* Date of Creation:		21-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
	//	String berthMeeting_s= request.getParameter("berth_meeting_date_s_rs");
		String vessel_no= request.getParameter("vessel_no_rs");
		String scheduleDtFrm_s= request.getParameter("schedule_date_from_s_rs");
		String berth_meeting_amd_no= request.getParameter("berth_meeting_amd_no_rs");
	//	String scheduleDtTo_s= request.getParameter("schedule_date_to_s_rs");

		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
		//		berthMeeting_s,
				vessel_no,
				scheduleDtFrm_s,
				berth_meeting_amd_no,
		//		scheduleDtTo_s,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,BerthMeetingHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			lookupEmployee
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String lookupEmployee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=" ";//request.getParameter("paramLists");
		ArrayList detailList =ControllerUtil.multiEntryCollectAll("berthMeetingEmpDtl_grid_id",request);
		for(int i=0;i<detailList.size();i++)
		{
			BerthMeetingEmployeeListDtlEBean detail=(BerthMeetingEmployeeListDtlEBean) detailList.get(i);
			if(params.equals(" "))
				params="'"+detail.getEmp_id()+"'";
			else
				params=params+",'"+detail.getEmp_id()+"'";
		}
		
		Object[] ob={params};
		//ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.
		ArrayList ret = (ArrayList) objLocalRemote.lookupEmployee(ob);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, BerthMeetingEmployeeListDtlEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	
	}
		
//		String params=request.getParameter("paramLists");
//		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupEmployee(params);
//		if (ret != null)
//		try {
//			ControllerUtil.setLookupResult(request, response, ret, VsEmpInfoVwEBean.class.getName());
//			} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return "lookup"; // Forward name
//	}
	
	/*********************************************************************
	*
	* Method Name:			fromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String fromLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.fromLocation(params);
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
	* Method Name:			toLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	public String toLocation(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.toLocation(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, LocationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	public ArrayList<CntCombo> getMtMvDesc() {
		return mtMvDesc;
	}

	public void setMtMvDesc(ArrayList<CntCombo> mtMvDesc) {
		this.mtMvDesc = mtMvDesc;
	}

	
/*****************************Movement Plan Detail Starts*************************/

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
	
	@SuppressWarnings("unchecked")
	public String lookuprefVslNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookuprefVslNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
		
	}

	public ArrayList<CntCombo> getMovementTypeFlagDesc() {
		return movementTypeFlagDesc;
	}

	public void setMovementTypeFlagDesc(ArrayList<CntCombo> movementTypeFlagDesc) {
		this.movementTypeFlagDesc = movementTypeFlagDesc;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		31-JAN-2018
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookupVesselNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		request.setAttribute("AjaxData_NoPrint", "Y");
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String zoneID = sesInfo.getUserInfo().getSelectedZoneID();
		return ControllerUtil.setAjaxReturnData(request, response,
				objLocalRemote.lookupVesselNo(new Object[]{request.getParameterMap(),zoneID}));
	}
}
