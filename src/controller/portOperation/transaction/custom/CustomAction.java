package controller.portOperation.transaction.custom;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.StringTokenizer;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.transaction.cargoOccupancy.CargoOccupancyHeaderEBean;
import model.portOperation.transaction.custom.CustomCargoDetailEBean;
import model.portOperation.transaction.custom.CustomContDetailEBean;
import model.portOperation.transaction.custom.CustomHeaderEBean;
import model.portOperation.transaction.custom.ICustomSBeanGeneric;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;

import model.portOperation.transaction.igm.IgmVCNViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;

import controller.common.pageControl.CntCombo;

import controller.portOperation.transaction.cargoOccupancy.CargoOccupancyAction;
import controller.portOperation.transaction.igm.IGMAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class CustomAction extends CommonActionHandler{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	ICustomSBeanGeneric objLocalRemote = null;
	private CustomHeaderEBean bean;
	private CustomCargoDetailEBean cargoBean;
	private CustomContDetailEBean containerBean;
	
	private ArrayList<CntCombo> purposeDesc;
	private ArrayList<CntCombo> modeOfTransportDesc;
	private ArrayList<CntCombo> containerStatusDesc;
	private ArrayList<CntCombo> socFlagDesc;
	
	

	private static final String ADD_PAGE_NAME="Port Operation.Transaction.Custom declaration document entry.Add";
	private static final String EDIT_PAGE_NAME="Port Operation.Transaction.Custom declaration document entry.Edit";
	private static final String VIEW_PAGE_NAME="Port Operation.Transaction.Custom declaration document entry.View";
	private static final String SHOW_PAGE_NAME="Port Operation.Transaction.Custom declaration document entry.Show";
	
	
	public CustomAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.portOperation.transaction.custom.ICustomSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private ICustomSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("CustomSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ICustomSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		19-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	public String populateDropDown() {
		purposeDesc = new ArrayList<CntCombo>();
		modeOfTransportDesc = new ArrayList<CntCombo>();
		containerStatusDesc = new ArrayList<CntCombo>();
		socFlagDesc = new ArrayList<CntCombo>();
		
		purposeDesc.add(new CntCombo("E", "Export"));
		purposeDesc.add(new CntCombo("I", "Import")); 
		
		modeOfTransportDesc.add(new CntCombo("R", "Rail"));
		modeOfTransportDesc.add(new CntCombo("D", "Road"));
		
		containerStatusDesc.add(new CntCombo("NOR", "Normal"));
		containerStatusDesc.add(new CntCombo("REF", "Reffer"));
		
		socFlagDesc.add(new CntCombo("N", "No"));
		socFlagDesc.add(new CntCombo("Y", "Yes"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-SEPTEMBER-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String custom_doc_id = request.getParameter("custom_doc_id_rs");
		String custom_doc_no = request.getParameter("custom_doc_no_rs");
		String custom_doc_app_dt_s = request.getParameter("custom_doc_app_dt_s_rs");
		String custom_house_id = request.getParameter("custom_house_id_rs");
		String purposeDesc = request.getParameter("purposeDesc_rs");
		String vcn_no = request.getParameter("vcn_no_rs");
		
		if(custom_doc_id == null)
		{
			custom_doc_id = "";
		}
		if(custom_doc_no == null)
		{
			custom_doc_no = "";
		}
		if(custom_doc_app_dt_s == null)
		{
			custom_doc_app_dt_s = "";
		}
		if(custom_house_id == null)
		{
			custom_house_id = "";
		}
		if(purposeDesc == null)
		{
			purposeDesc = "";
		}
		if(vcn_no == null)
		{
			vcn_no = "";
		}
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				custom_doc_id,
				custom_doc_no,
				custom_doc_app_dt_s,
				custom_house_id,
				purposeDesc,
				vcn_no,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CustomHeaderEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {	
		
		ControllerUtil.multiEntryClean(request);
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);		
		return ControllerUtil.multiEntrySetForward(request, "add"); 
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
		CustomHeaderEBean custom = (CustomHeaderEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
		{
			((CustomAction) actn).setBean(custom);
		}
		
		/* Detail Part - Record Fetching Start. */
		ArrayList cargoList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(custom.getCustomCargo().toArray(), CustomCargoDetailEBean.class.getName());
		ArrayList containerList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(custom.getCustomContainer().toArray(), CustomContDetailEBean.class.getName());
		
		custom.setCustomCargo(null);
		custom.setCustomContainer(null);
		
		if (custom != null) 
		{			
			ControllerUtil.setShowPageGridData(request,"cargoGrid",cargoList,CustomCargoDetailEBean.class.getName());			
			ControllerUtil.setShowPageGridData(request,"containerGrid",containerList,CustomContDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("cargoGrid", request, cargoList,actn);// M.E. ************************
		ControllerUtil.multiEntryArrangeAll("containerGrid", request, containerList,actn);// M.E. ************************
		
		/* Detail Part - Record Fetching End. */
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		
		return ControllerUtil.multiEntrySetForward(request, "edit");// M.E. ************************
	}
	//For Cargo starts
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/
	public String editSave(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ArrayList cargoDetail =ControllerUtil.multiEntryCollectAll("cargoGrid",request);
		ArrayList containerDetail =ControllerUtil.multiEntryCollectAll("containerGrid",request);
		
		if (actn != null) {
			bean = ((CustomAction) actn).getBean();
		}
		CustomHeaderEBean oldBean = (CustomHeaderEBean) objLocalRemote.getByPK(bean.getCustom_doc_id());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);

		bean.setCustomCargo(cargoDetail);
		bean.setCustomContainer(containerDetail);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Updated Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddCargo
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForCargo(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForCargo
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		cargoBean = ((CustomAction) actn).getCargoBean();
		
		String otherGrid[]={"containerGrid"};
		String otherEbean[]={CustomContDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,cargoBean,"cargoGrid",request,
				IGMCargoDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		
		((CustomAction) actn).setCargoBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForCargo
	* Date of Creation:		21-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on CargoList page
	*
	********************************************************************/
	public String onGridClickForCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((CustomAction)actn).getCargoBean(), "cargoGrid", "bean", "cargoBean", request);
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"containerGrid"};
		String ebeanClassName[]={CustomContDetailEBean.class.getName()};
	
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditCargo
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForCargo(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteCargo
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Cargo Edit Page
	*
	********************************************************************/	
	public String onGridDeleteCargo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, CustomCargoDetailEBean.class, "cargoGrid", "bean", request);//M.E.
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
						
			pkValArry[i] = "CustomCargoDetailEBean";
			
			ret = objLocalRemote.delete(pkValArry);
		}
		
		if (ret == null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Cargo Details Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
			
		} 
		else
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Delete Cargo Details");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		//added
		String gridIds[]={"containerGrid","cargoGrid"};
		String ebeanClassName[]={CustomContDetailEBean.class.getName(),
				CustomCargoDetailEBean.class.getName()};
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
		//added
		
		return ControllerUtil.multiEntryGetForward(request);
		
		
	}
	//For Cargo ends
	
	//For Container starts
	/*********************************************************************
	*
	* Method Name:			okClickAddContainer
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForContainer(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForContainer
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		containerBean = ((CustomAction) actn).getContainerBean();
		
		String otherGrid[]={"cargoGrid"};
		String otherEbean[]={CustomCargoDetailEBean.class.getName()};
		ControllerUtil.multiEntryAddEdit(actn,containerBean,"containerGrid",request,
				CustomContDetailEBean .class.getName(),null,otherGrid,otherEbean);// M.E.
		((CustomAction) actn).setContainerBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickForContainer
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on ContainerList page
	*
	********************************************************************/
	public String onGridClickForContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		ControllerUtil.multiEntryGet(actn, ((CustomAction)actn).getContainerBean(), "containerGrid", "bean", "containerBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String gridIds[]={"cargoGrid"};
		String ebeanClassName[]={CustomCargoDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);		
		return ControllerUtil.multiEntryGetForward(request);
					
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditContainer
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Container Edit Page
	*
	********************************************************************/	
	
	public String okClickEditContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForContainer(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteContainer
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Container Edit Page
	*
	********************************************************************/	
	public String onGridDeleteContainer(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
	ControllerUtil.multiEntryDelete(actn, CustomContDetailEBean.class, "containerGrid", "bean", request);//M.E.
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
					
		pkValArry[i] = "CustomContDetailEBean";
		
		ret = objLocalRemote.delete(pkValArry);
	}
	
	if (ret == null || ((String[])ret)[0].equals("success"))
	{
		ArrayList al = new ArrayList();
		al.add("Container Details Deleted Successfully");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		
	} 
	else
	{
		ArrayList al = new ArrayList();
		al.add("Cannot Delete Container Details");
		ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);			
	}
	
	ControllerUtil.setActiveTag(request, "2");
	
	//added
	String gridIds[]={"containerGrid","cargoGrid"};
	String ebeanClassName[]={CustomContDetailEBean.class.getName(),
			CustomCargoDetailEBean.class.getName()};
	ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
	//added
	
	return ControllerUtil.multiEntryGetForward(request);
	}
	//For Container ends
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		22-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	
	public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		if (actn != null)
			bean = ((CustomAction) actn).getBean();
		ControllerUtil.setAuditInfo(request, bean);

		/* Hard Code Start */
		//bean.setCreated_by("A0001");
		//bean.setCreated_on(new Date());
		/* Hard Code End */
		
		ArrayList all =ControllerUtil.multiEntryCollectAll("cargoGrid",request);
		bean.setCustomCargo(all);
		ArrayList cont =ControllerUtil.multiEntryCollectAll("containerGrid",request);
		bean.setCustomContainer(cont);
		Object ret = null;
		ret = objLocalRemote.add(bean);
		
//		if (ret == null)
//		{
//			((CustomAction) actn).setBean(null);
			if (((String[])ret)[0].equals("success"))
			{
			// Add message modified by PROSENJIT on 24.08.2012.
			ControllerUtil.setPageSuccessMessage(request,"Custom Added Successfully - "+((String[])ret)[1]);
			// End.
		}
		else
		{
			ControllerUtil.setPageErrorMessage(request, "Error ");
		}

		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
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
	
	public String delete(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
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
	
	//Look ups starts 
	
	//For Header starts
	/*********************************************************************
	*
	* Method Name:			lookUpPortOfArrival
	* Date of Creation:		19-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPortOfArrival(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPortOfArrival(null);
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
	* Method Name:			lookUpLastPortCalled
	* Date of Creation:		19-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpLastPortCalled(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLastPortCalled(null);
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
	* Method Name:			lookUpPcpl
	* Date of Creation:		19-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpPcpl(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpPcpl(null);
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
	* Method Name:			lookUpVCN
	* Date of Creation:		19-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	public String lookUpVCN(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpVCN(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, IgmVCNViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	//For Header ends
	
	//For Cargo Detail starts
	/*********************************************************************
	*
	* Method Name:			lookUpLoadPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpLoadPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpLoadPort(null);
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
	* Method Name:			lookUpDestPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpDestPort(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpDestPort(params);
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
	* Method Name:			lookUpUOMWt
	* Date of Creation:		21-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOMWt(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOMWt(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpUOMVol
	* Date of Creation:		21-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpUOMVol(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpUOMVol(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, UOMEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		21-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCargo(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, CargoEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			lookUpCarrierAgencyCd
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCarrierAgencyCd(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpCarrierAgencyCd(null);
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
	* Method Name:			lookUpMLO
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpMLO(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpMLO(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	//For Cargo Detail ends

	//For Container Detail starts
	/*********************************************************************
	*
	* Method Name:			lookUpMLO
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpContainerAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		//String params=request.getParameter("paramLists");
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpContainerAgent(null);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	//For Container Detail ends
	
	//Look ups ends 
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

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
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateAddEdit(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddCargo")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateCargoAdd(request, response, actn,"add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddContainer")) {
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
			return validateContainerAdd(request, response, actn,"add");
		}
		
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateAddEdit(request, response, actn,"edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditCargo")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateCargoAdd(request, response, actn,"edit");
		}		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditContainer")) {
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			return validateContainerAdd(request, response, actn,"edit");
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
			bean = ((CustomAction) actn).getBean();
			
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getCustom_doc_no(),"Custom Document Number","M");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.custom_doc_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getCustom_doc_app_dt_s(),"Custom Doc App Date","M");
		if (chkFldErrMsg != null) {				
			addFieldError("bean.custom_doc_app_dt_s",chkFldErrMsg);
			found = true;
		}
		
	/*	if(bean.getCustom_doc_app_dt_s()==null || bean.getCustom_doc_app_dt_s().length()<=0)
		{
			addFieldError("bean.custom_doc_app_dt_s", "Custom Doc App Date is required");
			found = true;
		}else if(bean.getCustom_doc_app_dt_s() != null && bean.getCustom_doc_app_dt().after(new Date()) ) {
			addFieldError("bean.custom_doc_app_dt_s","Custom Doc App Date should not be After the System Date.");
			found = true;
		}*/
		if (found)
		{	
			try {
				String gridIds[]={"containerGrid","cargoGrid"};
				String ebeanClassName[]={CustomContDetailEBean.class.getName(),
						CustomCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if(pageName.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			
			else if(pageName.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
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
	* Method Name:			validateCargoAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateCargoAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn,String page) 
	{
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean=((CustomAction) actn).getBean();
			cargoBean = ((CustomAction) actn).getCargoBean();
		}
		chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getLine_no(),"Line Number","PI#4");
		if (chkFldErrMsg != null) {
			addFieldError("cargoBean.line_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getSub_line_no(),"Sub Line Number","PI#4");
		if (chkFldErrMsg != null) {
			addFieldError("cargoBean.sub_line_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getFob_cif_value(),"CIF Value","PF#14,2");
		if (chkFldErrMsg != null) {
			addFieldError("cargoBean.fob_cif_value",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getNumber_of_packages(),"Sub Line Number","PI#8");
		if (chkFldErrMsg != null) {
			addFieldError("cargoBean.number_of_packages",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getGross_weight(),"Gross Weight","PF#12,3");
		if (chkFldErrMsg != null) {
			addFieldError("cargoBean.gross_weight",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(cargoBean.getGross_volume(),"Gross Volume","PF#12,3");
		if (chkFldErrMsg != null) {
			addFieldError("cargoBean.gross_volume",chkFldErrMsg);
			found = true;
		}
		
		if (found)
		{	
			ControllerUtil.setActiveTag(request, "1");
			
			try {
				String gridIds[]={"containerGrid","cargoGrid"};
				String ebeanClassName[]={CustomContDetailEBean.class.getName(),
						CustomCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			// Added by PROSENJIT on 23.08.2012.
			if(page.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			
			else if(page.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			// End.
			return (Object) new Object[] { page, getFieldErrors() };
		}
		else
		{
			return null;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			validateContainerAdd
	* Date of Creation:		08-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/
	
	private Object validateContainerAdd(HttpServletRequest request,
			HttpServletResponse response, Object actn,String page) 
	{
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean=((CustomAction) actn).getBean();
			containerBean = ((CustomAction) actn).getContainerBean();
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(containerBean.getLine_no(),"Line Number","PI#4");
		if (chkFldErrMsg != null) {
			addFieldError("containerBean.line_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(containerBean.getSub_line_no(),"Sub Line Number","PI#4");
		if (chkFldErrMsg != null) {
			addFieldError("containerBean.sub_line_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(containerBean.getTotal_no_of_packages_in_cont(),"Tot no. of Pack in Container","PI#8");
		if (chkFldErrMsg != null) {
			addFieldError("containerBean.total_no_of_packages_in_cont",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(containerBean.getContainer_weight(),"Container weight","PF#14,2");
		if (chkFldErrMsg != null) {
			addFieldError("containerBean.container_weight",chkFldErrMsg);
			found = true;
		}
		
		if (found)
		{	
			ControllerUtil.setActiveTag(request, "2");
			
			try {
				String gridIds[]={"containerGrid","cargoGrid"};
				String ebeanClassName[]={CustomContDetailEBean.class.getName(),
						CustomCargoDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			// Added by PROSENJIT on 23.08.2012.
			if(page.equals("add"))
			{
			  ControllerUtil.setPageName(request, ADD_PAGE_NAME);	
			}
			
			else if(page.equals("edit"))
			{
			  ControllerUtil.setPageName(request, EDIT_PAGE_NAME);	
			}
			// End.
			return (Object) new Object[] { page, getFieldErrors() };
		}
		else
		{
			return null;
		}
		
		
	}
	public ICustomSBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ICustomSBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

	public CustomHeaderEBean getBean() {
		return bean;
	}

	public void setBean(CustomHeaderEBean bean) {
		this.bean = bean;
	}

	public CustomCargoDetailEBean getCargoBean() {
		return cargoBean;
	}

	public void setCargoBean(CustomCargoDetailEBean cargoBean) {
		this.cargoBean = cargoBean;
	}

	public CustomContDetailEBean getContainerBean() {
		return containerBean;
	}

	public void setContainerBean(CustomContDetailEBean containerBean) {
		this.containerBean = containerBean;
	}

	public ArrayList<CntCombo> getPurposeDesc() {
		return purposeDesc;
	}

	public void setPurposeDesc(ArrayList<CntCombo> purposeDesc) {
		this.purposeDesc = purposeDesc;
	}

	public ArrayList<CntCombo> getModeOfTransportDesc() {
		return modeOfTransportDesc;
	}

	public void setModeOfTransportDesc(ArrayList<CntCombo> modeOfTransportDesc) {
		this.modeOfTransportDesc = modeOfTransportDesc;
	}

	
	public ArrayList<CntCombo> getContainerStatusDesc() {
		return containerStatusDesc;
	}

	public void setContainerStatusDesc(ArrayList<CntCombo> containerStatusDesc) {
		this.containerStatusDesc = containerStatusDesc;
	}

	public ArrayList<CntCombo> getSocFlagDesc() {
		return socFlagDesc;
	}

	public void setSocFlagDesc(ArrayList<CntCombo> socFlagDesc) {
		this.socFlagDesc = socFlagDesc;
	}
	

}
