package controller.railwayOperation.transaction.rakeDeparture;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.railwayOperation.transaction.rakeDeparture.GatePassRakeEBean;
import model.railwayOperation.transaction.rakeDeparture.IRakeDepartureSBeanGeneric;
import model.railwayOperation.transaction.rakeDeparture.RakeDepartureDetailEBean;
import model.railwayOperation.transaction.rakeDeparture.RakeDepartureHdrEBean;
import model.railwayOperation.transaction.rakeDeparture.RakeDepartureVesselDetailEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonsReadyForDepartureViewEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;
import model.vessel.common.VesselInfoViewEBean;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import controller.util.ValidateUtil;

public class RakeDepartureAction extends CommonActionHandler
{
	private static final long serialVersionUID = 1L;
	
	IRakeDepartureSBeanGeneric objLocalRemote = null;
	private RakeDepartureHdrEBean bean;
	
	private static final String  ADD_PAGE_NAME="Railway Operation.Transaction.Rake Departure.Add";
	private static final String EDIT_PAGE_NAME="Railway Operation.Transaction.Rake Departure.Edit";
	private static final String VIEW_PAGE_NAME="Railway Operation.Transaction.Rake Departure.View";
	private static final String SHOW_PAGE_NAME="Railway Operation.Transaction.Rake Departure.Show";
	
	private ArrayList<CntCombo> loadEmptyFlagDesc;
	private ArrayList<CntCombo> cargoContainerFlagDesc;
	private ArrayList<CntCombo> container1FlagDesc;
	private ArrayList<CntCombo> container2FlagDesc;
	private ArrayList<CntCombo> impExpFlagDesc;
	private ArrayList<CntCombo> contSize1Desc;
	private ArrayList<CntCombo> contSize2Desc;
	private ArrayList<CntCombo> cont1loadEmpFlagDesc;
	private ArrayList<CntCombo> cont2loadEmpFlagDesc;
	private static int sl_no=0;
	
	public RakeDepartureAction() {
		super();
		populateDropDown();
		objLocalRemote = getSBean();
	}	
	
	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		loadEmptyFlagDesc = new ArrayList<CntCombo>();
		loadEmptyFlagDesc.add(new CntCombo("L", "Load"));
		loadEmptyFlagDesc.add(new CntCombo("E", "Empty"));
		
		cargoContainerFlagDesc = new ArrayList<CntCombo>();
		cargoContainerFlagDesc.add(new CntCombo("C", "Cargo"));
		cargoContainerFlagDesc.add(new CntCombo("T", "Container"));
		
		container1FlagDesc = new ArrayList<CntCombo>();
		container1FlagDesc.add(new CntCombo("L", "Load"));
		container1FlagDesc.add(new CntCombo("E", "Empty"));
		
		container2FlagDesc = new ArrayList<CntCombo>();
		container2FlagDesc.add(new CntCombo("L", "Load"));
		container2FlagDesc.add(new CntCombo("E", "Empty"));
		
		impExpFlagDesc = new ArrayList<CntCombo>();
		impExpFlagDesc.add(new CntCombo("I", "Import"));
		impExpFlagDesc.add(new CntCombo("E", "Export"));
		
		contSize1Desc = new ArrayList<CntCombo>();
		contSize1Desc.add(new CntCombo("T", "20 Feet"));
		contSize1Desc.add(new CntCombo("F","40 Feet")); 
		contSize1Desc.add(new CntCombo("G","Above 40 Feet"));
		
		contSize2Desc = new ArrayList<CntCombo>();
		contSize2Desc.add(new CntCombo("T", "20 Feet"));
		contSize2Desc.add(new CntCombo("F","40 Feet")); 
		contSize2Desc.add(new CntCombo("G","Above 40 Feet")); 
		
		cont1loadEmpFlagDesc = new ArrayList<CntCombo>();
		cont1loadEmpFlagDesc.add(new CntCombo("L", "Load"));
		cont1loadEmpFlagDesc.add(new CntCombo("E","Empty"));
		
		cont2loadEmpFlagDesc = new ArrayList<CntCombo>();
		cont2loadEmpFlagDesc.add(new CntCombo("L", "Load"));
		cont2loadEmpFlagDesc.add(new CntCombo("E","Empty"));
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IRakeDepartureSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("RakeDepartureSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IRakeDepartureSBeanGeneric) obj;
	}

	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-MAY-2012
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
	* Method Name:			formValidate
	* Date of Creation:		03-MAY-2012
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
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("addSave")) 
		{
			return validateAddEdit(request, response, actn, "add");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("editSave")) 
		{
			return validateAddEdit(request, response, actn, "edit");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddRakeDeparture")) 
		{
			return validateRakeDtl(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditRakeDeparture")) 
		{
			return validateRakeDtl(request, response, actn, "edit");
		}
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickAddVessel")) 
		{
			return validateVesselDtl(request, response, actn, "add");
		}
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickEditVessel")) 
		{
			return validateVesselDtl(request, response, actn, "edit");
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateRakeDtl
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateRakeDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			rakeDepartureBean = ((RakeDepartureAction) actn).getRakeDepartureBean();
		}
		
		
		chkFldErrMsg = ValidateUtil.chkFld(rakeDepartureBean.getWagon_no(),"Wagon No","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("rakeDepartureBean.wagon_no",chkFldErrMsg);
			found = true;
		}
		
//		chkFldErrMsg = ValidateUtil.chkFld(rakeDepartureBean.getLoad_empty_flag(),"Load/Empty","M");
//		if (chkFldErrMsg != null) 
//		{				
//			addFieldError("rakeDepartureBean.load_empty_flag",chkFldErrMsg);
//			found = true;
//		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"RAKE_DETAIL_GRID","VESSEL_DETAIL_GRID"};
				String ebeanClassName[]={RakeDepartureDetailEBean.class.getName(),RakeDepartureVesselDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}

	}
	
	/*********************************************************************
	*
	* Method Name:			validateVesselDtl
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	private Object validateVesselDtl(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			vesselDetailBean = ((RakeDepartureAction) actn).getVesselDetailBean();
		}
		
		
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getVessel_no(),"Vessel No","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("vesselDetailBean.vessel_no",chkFldErrMsg);
			found = true;
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(vesselDetailBean.getVessel_name(),"Vessel Name","M");
		if (chkFldErrMsg != null) 
		{				
			addFieldError("vesselDetailBean.vessel_name",chkFldErrMsg);
			found = true;
		}
		
		if (found)
		{	
			try {
				
				String gridIds[]={"RAKE_DETAIL_GRID","VESSEL_DETAIL_GRID"};
				String ebeanClassName[]={RakeDepartureDetailEBean.class.getName(),RakeDepartureVesselDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "2");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}

	}
	
	/*********************************************************************
	*
	* Method Name:			validateAddEdit
	* Date of Creation:		09-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

		private Object validateAddEdit(HttpServletRequest request,
				HttpServletResponse response, Object actn, String pageName) {
		
		boolean found = false;
		String chkFldErrMsg = null;
		
		if (actn != null)
		{
			bean = ((RakeDepartureAction) actn).getBean();
		}
		
		chkFldErrMsg = ValidateUtil.chkFld(bean.getRake_no(),"Arrival Rake No","M");
		if (chkFldErrMsg != null)
		{				
			addFieldError("bean.rake_no",chkFldErrMsg);
			found = true;
		}
		
		/*chkFldErrMsg = ValidateUtil.chkFld(bean.getGate_pass_no(),"Gate Pass No","M"); 
		if (chkFldErrMsg != null) 
		{ 
			addFieldError("bean.gate_pass_no",chkFldErrMsg);
			found = true;
		}*/
		chkFldErrMsg = ValidateUtil.chkFld(bean.getDeparture_date(),"Departure Date Time","MD",null,null); 
		if (chkFldErrMsg != null) 
		{ 
			addFieldError("bean.departure_date_s",chkFldErrMsg);
			found = true;
		}
		chkFldErrMsg = ValidateUtil.chkFld(bean.getAgent_cd(),"Agent","M"); 
		if (chkFldErrMsg != null) 
		{ 
			addFieldError("bean.agent_cd",chkFldErrMsg);
			found = true;
		}
		
		
		if(pageName.equals("add"))
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		else
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		if (found)
		{	
			try {
				
				String gridIds[]={"WAGON_GRID"};
				String ebeanClassName[]={WagonDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				//  Auto-generated catch block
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
	* Method Name:			add
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Add link clicked on menu
	*
	********************************************************************/
	
	public String add(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		this.sl_no=0;
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "add"); // M.E. ************************
	}	
	
	/*********************************************************************
	*
	* Method Name:			addSave
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				When finally add page is submitted
	*
	********************************************************************/

	@SuppressWarnings("unchecked")
	public String addSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {


		if (actn != null) {
			bean = ((RakeDepartureAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);
		
		@SuppressWarnings("rawtypes")
		ArrayList rakeDetailList =ControllerUtil.multiEntryCollectAll("RAKE_DETAIL_GRID",request);// M.E. ************************
		@SuppressWarnings("rawtypes")
		ArrayList vesselDetilList =ControllerUtil.multiEntryCollectAll("VESSEL_DETAIL_GRID",request);// M.E. ************************
		bean.setRakeDepartureDetail(rakeDetailList);
		bean.setVesselDetail(vesselDetilList);

		
		Object ret = objLocalRemote.add(bean);
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Rake Departure for Rake No "+((Object[]) ret)[1]+" done Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
			try {
				
				String gridIds[]={"RAKE_DETAIL_GRID","VESSEL_DETAIL_GRID"};
				String ebeanClassName[]={RakeDepartureDetailEBean.class.getName(),
						RakeDepartureVesselDetailEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		ControllerUtil.multiEntryClean(request);// M.E. ************************
		
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		((RakeDepartureAction) actn).setBean(null);
		return show(request,response,actn);//"show"; // Forward name
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-AUG-2012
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
	* Method Name:			edit
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings( "rawtypes")
	public String edit(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String strPK = (String) request.getParameter("pk");
		
//		StringTokenizer stPkValues = new StringTokenizer(strPK, ",");
//		String[] pkValArry = new String[stPkValues.countTokens()];
//		if(pkValArry.length>0){
//		int i = 0;
//		while (stPkValues.hasMoreTokens())
//			pkValArry[i++] = stPkValues.nextToken();
//		}
		RakeDepartureHdrEBean ret = (RakeDepartureHdrEBean) objLocalRemote.getByPK(strPK);
		
		if (actn != null)
			((RakeDepartureAction) actn).setBean(ret);
		
		ControllerUtil.multiEntryClean(request);
		
		// Rake Departure Detail
		ArrayList<RakeDepartureDetailEBean> rakeDepartureList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getRakeDepartureDetail().toArray(), RakeDepartureDetailEBean.class.getName());
		ret.setRakeDepartureDetail(null);

		// Vessel Detail
		ArrayList vesselDetail = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(ret.getVesselDetail().toArray(), RakeDepartureVesselDetailEBean.class.getName());
		ret.setVesselDetail(null);

		
		if(ret != null)
		{
			int count=0;
			for(RakeDepartureDetailEBean rddeb:rakeDepartureList)
			{
				rddeb.setSl_no(String.valueOf(++count));
				
			}
			
			ControllerUtil.setShowPageGridData(request, "RAKE_DETAIL_GRID",rakeDepartureList,RakeDepartureDetailEBean.class.getName());
			ControllerUtil.setShowPageGridData(request, "VESSEL_DETAIL_GRID",vesselDetail,RakeDepartureVesselDetailEBean.class.getName());
		}
		ControllerUtil.multiEntryArrangeAll("RAKE_DETAIL_GRID", request, rakeDepartureList,actn);
		ControllerUtil.multiEntryArrangeAll("VESSEL_DETAIL_GRID", request, vesselDetail,actn);
		
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
			
		return ControllerUtil.multiEntrySetForward(request, "edit");
	}
	
	/*********************************************************************
	*
	* Method Name:			editSave
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the edit page.
	*
	********************************************************************/	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		ArrayList rakeDetartureList =ControllerUtil.multiEntryCollectAll("RAKE_DETAIL_GRID",request);
		ArrayList vesselList =ControllerUtil.multiEntryCollectAll("VESSEL_DETAIL_GRID",request);
		
		if (actn != null) {
			bean = ((RakeDepartureAction) actn).getBean();
		}
		
		RakeDepartureHdrEBean oldBean = (RakeDepartureHdrEBean) objLocalRemote.getByPK(bean.getDeparture_rake_no());
		ControllerUtil.refheshAuditInfo(request, bean, oldBean);
		
		bean.setRakeDepartureDetail(rakeDetartureList);
		bean.setVesselDetail(vesselList);
		
		Object ret = objLocalRemote.edit(bean);
		
		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageSuccessMessage(request,"Modified Successfully ");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}
		
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return show(request,response,actn);
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
	
		String deptRakeNo= request.getParameter("departure_rake_no_rs");
		String rakeNo= request.getParameter("rake_no_rs");
		String deptDt= request.getParameter("departure_date_s_rs");
		String gatePassNo= request.getParameter("gate_pass_no_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		
		String[] obArry = {
				deptRakeNo,
				rakeNo,
				deptDt,
				gatePassNo,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,RakeDepartureHdrEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name

	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		21-AUG-2012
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
	
	
	/*****************************************************
	 * Rake Departure Detail : Start
	 *****************************************************/
	private RakeDepartureDetailEBean rakeDepartureBean;
	
	/*********************************************************************
	*
	* Method Name:			okClickForRakeDeparture
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForRakeDeparture(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		rakeDepartureBean = ((RakeDepartureAction) actn).getRakeDepartureBean();
		
		String otherGrid[]={"VESSEL_DETAIL_GRID"};
		String otherEbean[]={RakeDepartureVesselDetailEBean.class.getName()};
		this.sl_no=this.sl_no+1;
		rakeDepartureBean.setSl_no(String.valueOf(this.sl_no));
		ControllerUtil.multiEntryAddEdit(actn,rakeDepartureBean,"RAKE_DETAIL_GRID",request,
				RakeDepartureDetailEBean.class.getName(),null,otherGrid,otherEbean);// M.E.
		
				
		((RakeDepartureAction) actn).setRakeDepartureBean(null);
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);//M.E.
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddRakeDeparture
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddRakeDeparture(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForRakeDeparture(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditRakeDeparture
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Edit Page
	*
	********************************************************************/	
	
	public String okClickEditRakeDeparture(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		
		String ret = okClickForRakeDeparture(request,response,actn);
		return ret;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickRakeDeparture
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on page
	*
	********************************************************************/
	
	public String onGridClickRakeDeparture(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((RakeDepartureAction)actn).getRakeDepartureBean(), "RAKE_DETAIL_GRID", "bean", "rakeDepartureBean", request);
		RakeDepartureDetailEBean dtlEBean = ((RakeDepartureAction)actn).getRakeDepartureBean();
		ControllerUtil.setActiveTag(request, "1");
		String otherGridIds[]={"VESSEL_DETAIL_GRID"};
		String otherEbeanClassName[]={RakeDepartureVesselDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		if(ControllerUtil.multiEntryGetForward(request).equals("add"))
		{
			ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		}
		else
		{
			ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		}
		
//		dtlEBean.setLoadEmptyDesc(dtlEBean.getLoad_empty_flag());
//		dtlEBean.setCont1LoadEmptyDesc(dtlEBean.getCont1_load_empty_flag());
//		dtlEBean.setCont2LoadEmptyDesc(dtlEBean.getCont2_load_empty_flag());
//		dtlEBean.setContSize1Desc(dtlEBean.getCont_size1());
//		dtlEBean.setContSize2Desc(dtlEBean.getCont_size2());
//		dtlEBean.setCargoContFlagDesc(dtlEBean.getCargo_cont_flag());
		
		return ControllerUtil.multiEntryGetForward(request);
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridDeleteRakeDeparture
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data is deleted from grid on Conventional Cargo page
	*
	********************************************************************/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public String onGridDeleteRakeDeparture(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryDelete(actn, RakeDepartureDetailEBean.class, "RAKE_DETAIL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteRakeDeparture(pkValArry);
		}
		if(ret==null || ((String[])ret)[0].equals("success"))
		{
			ArrayList al = new ArrayList();
			al.add("Record Deleted Successfully");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_SUCCESS);
		}
		else 
		{
			ArrayList al = new ArrayList();
			al.add("Cannot Deleted Record");
			ControllerUtil.setPopupMessage(request, response,al,ControllerUtil.POPUP_MESSAGE_ERROR);
		}
		
		ControllerUtil.setActiveTag(request, "1");
		
		String gridIds[]={"RAKE_DETAIL_GRID","VESSEL_DETAIL_GRID"};
		String ebeanClassName[]={RakeDepartureDetailEBean.class.getName(),
				RakeDepartureVesselDetailEBean.class.getName()};
		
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
	
	/*****************************************************
	 * Rake Departure Detail : End
	 *****************************************************/

	/*****************************************************
	 * Vessel Detail : Start
	 *****************************************************/
	private RakeDepartureVesselDetailEBean vesselDetailBean;

	/*********************************************************************
	*
	* Method Name:			okClickForVessel
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				
	*
	********************************************************************/	
	
	private String okClickForVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{

		vesselDetailBean = ((RakeDepartureAction) actn).getVesselDetailBean();
		
		String otherGridIds[]={"RAKE_DETAIL_GRID"};
		String otherEbeanClassName[]={RakeDepartureDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryAddEdit(actn,vesselDetailBean,"VESSEL_DETAIL_GRID",request,
				RakeDepartureVesselDetailEBean.class.getName(),"containerDOD",otherGridIds,otherEbeanClassName);// M.E.
		
			
		((RakeDepartureAction) actn).setVesselDetailBean(null);
		ControllerUtil.setActiveTag(request, "2");
		return ControllerUtil.multiEntryGetForward(request);//M.E.		
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickAddVessel
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickAddVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntrySetForward(request,"add");
		ControllerUtil.setPageName(request, ADD_PAGE_NAME);
		String ret = okClickForVessel(request,response,actn);
		ControllerUtil.setActiveTag(request, "2");
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickEditVessel
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				OK button clicked on Conventional Edit Page
	*
	********************************************************************/	
	
	public String okClickEditVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntrySetForward(request,"edit");
		ControllerUtil.setPageName(request, EDIT_PAGE_NAME);
		String ret = okClickForVessel(request,response,actn);
		return ret;
	}
	
	/*********************************************************************
	*
	* Method Name:			onGridClickVessel
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/
	
	public String onGridClickVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		ControllerUtil.multiEntryGet(actn, ((RakeDepartureAction)actn).getVesselDetailBean(), "VESSEL_DETAIL_GRID", "bean", "vesselDetailBean", request);
		ControllerUtil.setActiveTag(request, "2");
		
		String otherGridIds[]={"RAKE_DETAIL_GRID"};
		String otherEbeanClassName[]={RakeDepartureDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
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
	* Method Name:			onGridDeleteVessel
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Conventional Cargo page
	*
	********************************************************************/

	
	@SuppressWarnings("unchecked")
	public String onGridDeleteVessel(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.multiEntryDelete(actn, RakeDepartureVesselDetailEBean.class, "VESSEL_DETAIL_GRID", "bean", request);//M.E.
		String strPKs = (String) request.getParameter("pk");
		StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
		String[] pkValArry = new String[stPkValues.countTokens()];
		Object ret =null;
		if(pkValArry.length>0){
		int i = 0;
		while (stPkValues.hasMoreTokens())
			pkValArry[i++] = stPkValues.nextToken();
		
		
		ret = objLocalRemote.deleteVessel(pkValArry);
		}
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
		
		ControllerUtil.setActiveTag(request, "2");
		
		String gridIds[]={"RAKE_DETAIL_GRID","VESSEL_DETAIL_GRID"};
		String ebeanClassName[]={RakeDepartureDetailEBean.class.getName(),
				RakeDepartureVesselDetailEBean.class.getName()};
		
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
	
	/*****************************************************
	 * Vessel Detail : End
	 *****************************************************/

	/*********************************************************************
	*
	* Method Name:			lookUpConsignor
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpConsignor(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lokupConsignor(params);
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
	* Method Name:			lookUpConsignee
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpConsignee(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupConsignee(params);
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
	* Method Name:			lookUpConsignee
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpAgent(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupAgent(params);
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
	* Method Name:			lookUpCargoType
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargoType(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupCargoType(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, POScargoTypeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpCargo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupCargo(params);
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
	* Method Name:			lookUpRakeNo
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpRakeNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupRakeNo(params);
		if (ret != null)
		try {
			 ControllerUtil.setLookupResult(request, response, ret, RakeGenerationHdrEBean.class.getName());
			//ControllerUtil.setLookupResult(request, response, ret, GatePassRakeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpGatePassNo
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpGatePassNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params=request.getParameter("paramLists");
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookUpGatePassNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, GatePassRakeEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpWagonNo
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpWagonNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		
		
		String params=request.getParameter("paramLists");
		String wagon=" ";
		
		Object ob = ControllerUtil.adjustMultiEntryLookup("lookUpWagonNo", new String[]{"rake_no","wagon_no","cargodesc","cargo_category","cargo_quantity","cont_no1","cont_size1","cont_no2","cont_size2","consignornm","consigneenm","load_empty_flag","cargo_cont_flag","cons_cd","consig_cd","cargo_type","cargotypedesc","cargo_cd","cont1_load_empty_flag","cont2_load_empty_flag"},
				WagonsReadyForDepartureViewEBean.class, actn, "RAKE_DETAIL_GRID", request);

		Object[] obArry = (Object[])ob;
		boolean openLookup = (Boolean)obArry[0];
		System.out.println(" openLookup-------> "+openLookup);
		
		if(openLookup)
		{
			@SuppressWarnings("rawtypes")
			ArrayList wagonList = ControllerUtil.multiEntryCollectAll("RAKE_DETAIL_GRID",request);// M.E. ************************
			
		
			for(int i=0;i<wagonList.size();i++)
			{
				RakeDepartureDetailEBean detail=(RakeDepartureDetailEBean) wagonList.get(i);
				if(wagon.equals(" "))
					wagon="'"+detail.getWagon_no()+"'";
				else
					wagon=wagon+",'"+detail.getWagon_no()+"'";
			}
			
			@SuppressWarnings("rawtypes")
			//ArrayList ret = (ArrayList) objLocalRemote.lookupWagonNo(wagonList);
			ArrayList ret = (ArrayList) objLocalRemote.lookupWagonNo(params+"#"+wagon);
			
			
			ControllerUtil.setLookupResult(request, response, ret, WagonsReadyForDepartureViewEBean.class.getName());
			return "mlookup";
		}else {
			
			@SuppressWarnings("rawtypes")
			ArrayList resultList = (ArrayList)obArry[1];
			  
			for(int ctr = 0; ctr < resultList.size(); ctr++)
			{
				WagonsReadyForDepartureViewEBean wagonViewEBean = (WagonsReadyForDepartureViewEBean)resultList.get(ctr);
				
				RakeDepartureDetailEBean rakeDepartureBean = new RakeDepartureDetailEBean();
				
				
				rakeDepartureBean.setSl_no(String.valueOf(ctr+1));
				rakeDepartureBean.setDeparture_rake_no(wagonViewEBean.getRake_no());
				rakeDepartureBean.setWagon_no(wagonViewEBean.getWagon_no());
				rakeDepartureBean.setCargo_category(wagonViewEBean.getCargo_category());
				rakeDepartureBean.setCons_cd(wagonViewEBean.getCons_cd());
				rakeDepartureBean.setConsig_cd(wagonViewEBean.getConsig_cd());
				rakeDepartureBean.setConsigName(wagonViewEBean.getConsigneenm());
				rakeDepartureBean.setConsName(wagonViewEBean.getConsignornm());
				rakeDepartureBean.setCargo_cont_flag(wagonViewEBean.getCargo_cont_flag());
				rakeDepartureBean.setCont_no1(wagonViewEBean.getCont_no1());
				rakeDepartureBean.setCont_no2(wagonViewEBean.getCont_no2());
				rakeDepartureBean.setCont_size1(wagonViewEBean.getCont_size1());
				rakeDepartureBean.setCont_size2(wagonViewEBean.getCont_size2());
				rakeDepartureBean.setLoad_empty_flag(wagonViewEBean.getLoad_empty_flag());
				rakeDepartureBean.setCargo_cd(wagonViewEBean.getCargo_cd());
				rakeDepartureBean.setCargoName(wagonViewEBean.getCargodesc());
				rakeDepartureBean.setCargo_quantity(wagonViewEBean.getCargo_quantity());
				
				ControllerUtil.multiEntryAddEdit(actn,rakeDepartureBean,"RAKE_DETAIL_GRID",request,
						RakeDepartureDetailEBean.class.getName(),null,null,null);// M.E.
				
				Thread.sleep(50);	
			}// End of For Loop
		}
//		Thread.sleep(1000);	
		String[] gridIds={"RAKE_DETAIL_GRID"};
		String[] ebeanClassName={RakeDepartureDetailEBean.class.getName()};
				
			  
		ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);// M.E.
		
		String otherGridIds[]={"VESSEL_DETAIL_GRID"};
		String otherEbeanClassName[]={RakeDepartureVesselDetailEBean.class.getName()};
		
		ControllerUtil.multiEntryRefreshData(request, otherGridIds, otherEbeanClassName);
		
		
		ControllerUtil.setActiveTag(request, "1");
		return ControllerUtil.multiEntryGetForward(request);
	}


	
	/*********************************************************************
	*
	* Method Name:			lookUpVesselNo
	* Date of Creation:		21-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open lookup window
	*
	********************************************************************/
	
	public String lookUpVesselNo(HttpServletRequest request, HttpServletResponse response, Object actn) throws Exception
	{
		String params="";//request.getParameter("paramLists");
		@SuppressWarnings("rawtypes")
		ArrayList vesselDetilList =ControllerUtil.multiEntryCollectAll("VESSEL_DETAIL_GRID",request);
		for(int i=0;i<vesselDetilList.size();i++)
		{
			RakeDepartureVesselDetailEBean vessel=(RakeDepartureVesselDetailEBean) vesselDetilList.get(i);
			if(params.equals(""))
				params="'"+vessel.getVessel_no()+"'";
			else
				params=params+",'"+vessel.getVessel_no()+"'";
		}
		
		@SuppressWarnings("unchecked")
		ArrayList<Hashtable<String, String>> ret = (ArrayList<Hashtable<String, String>>) objLocalRemote.lookupVesselNo(params);
		if (ret != null)
		try {
			ControllerUtil.setLookupResult(request, response, ret, VesselInfoViewEBean.class.getName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "lookup"; // Forward name
	}
	
	public RakeDepartureHdrEBean getBean() {
		return bean;
	}

	public void setBean(RakeDepartureHdrEBean bean) {
		this.bean = bean;
	}

	public RakeDepartureDetailEBean getRakeDepartureBean() {
		return rakeDepartureBean;
	}

	public void setRakeDepartureBean(RakeDepartureDetailEBean rakeDepartureBean) {
		this.rakeDepartureBean = rakeDepartureBean;
	}

	public RakeDepartureVesselDetailEBean getVesselDetailBean() {
		return vesselDetailBean;
	}

	public void setVesselDetailBean(RakeDepartureVesselDetailEBean vesselDetailBean) {
		this.vesselDetailBean = vesselDetailBean;
	}

	public ArrayList<CntCombo> getLoadEmptyFlagDesc() {
		return loadEmptyFlagDesc;
	}

	public void setLoadEmptyFlagDesc(ArrayList<CntCombo> loadEmptyFlagDesc) {
		this.loadEmptyFlagDesc = loadEmptyFlagDesc;
	}

	public ArrayList<CntCombo> getCargoContainerFlagDesc() {
		return cargoContainerFlagDesc;
	}

	public void setCargoContainerFlagDesc(ArrayList<CntCombo> cargoContainerFlagDesc) {
		this.cargoContainerFlagDesc = cargoContainerFlagDesc;
	}

	public ArrayList<CntCombo> getContainer1FlagDesc() {
		return container1FlagDesc;
	}

	public void setContainer1FlagDesc(ArrayList<CntCombo> container1FlagDesc) {
		this.container1FlagDesc = container1FlagDesc;
	}

	public ArrayList<CntCombo> getContainer2FlagDesc() {
		return container2FlagDesc;
	}

	public void setContainer2FlagDesc(ArrayList<CntCombo> container2FlagDesc) {
		this.container2FlagDesc = container2FlagDesc;
	}

	public ArrayList<CntCombo> getImpExpFlagDesc() {
		return impExpFlagDesc;
	}

	public void setImpExpFlagDesc(ArrayList<CntCombo> impExpFlagDesc) {
		this.impExpFlagDesc = impExpFlagDesc;
	}

	public ArrayList<CntCombo> getContSize1Desc() {
		return contSize1Desc;
	}

	public void setContSize1Desc(ArrayList<CntCombo> contSize1Desc) {
		this.contSize1Desc = contSize1Desc;
	}

	public ArrayList<CntCombo> getContSize2Desc() {
		return contSize2Desc;
	}

	public void setContSize2Desc(ArrayList<CntCombo> contSize2Desc) {
		this.contSize2Desc = contSize2Desc;
	}

	public ArrayList<CntCombo> getCont1loadEmpFlagDesc() {
		return cont1loadEmpFlagDesc;
	}

	public void setCont1loadEmpFlagDesc(ArrayList<CntCombo> cont1loadEmpFlagDesc) {
		this.cont1loadEmpFlagDesc = cont1loadEmpFlagDesc;
	}

	public ArrayList<CntCombo> getCont2loadEmpFlagDesc() {
		return cont2loadEmpFlagDesc;
	}

	public void setCont2loadEmpFlagDesc(ArrayList<CntCombo> cont2loadEmpFlagDesc) {
		this.cont2loadEmpFlagDesc = cont2loadEmpFlagDesc;
	}

	public static int getSl_no() {
		return sl_no;
	}

	public static void setSl_no(int sl_no) {
		RakeDepartureAction.sl_no = sl_no;
	}

	
	
}
